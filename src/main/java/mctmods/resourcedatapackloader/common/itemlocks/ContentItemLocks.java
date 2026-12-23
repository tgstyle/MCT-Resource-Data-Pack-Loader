package mctmods.resourcedatapackloader.common.itemlocks;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagManager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.server.ServerStartedEvent;

public final class ContentItemLocks {
    private static final String ITEM_TAGS = TagManager.getTagDir(Registries.ITEM);
    private static final String LOCKED = "locked/";
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<String> LOCK_KEYS = LockCondition.keys("requires", "names", "namespaces", "tags", "fluids", "advancement", "recipes", "tooltip", "message", "withPlacedForm");
    private static volatile List<Group> groups = Collections.emptyList();

    private ContentItemLocks() {}

    public static <T> void strip(String directory, Map<ResourceLocation, Collection<T>> built, Function<ResourceLocation, Optional<? extends T>> lookup) {
        if (!ITEM_TAGS.equals(directory)) { return; }
        reload();
        for (Group group : groups) {
            Set<ResourceLocation> ids = group.selection.items();
            group.selection.tagged(built, ids, tag -> ContentLog.LOGGER.error("Item lock tag {} in {} is no item tag, so it locks nothing", tag, group.id));
            group.selection.unknown();
            ids.addAll(group.selection.placed(built));
            List<T> values = new ArrayList<>();
            for (ResourceLocation id : ids) { lookup.apply(id).ifPresent(values::add); }
            built.put(group.tag, ImmutableSet.copyOf(values));
        }
    }

    @Nullable public static String group(ResourceLocation tag) {
        String path = tag.getPath();
        if (!ResourceDataPackLoader.MOD_ID.equals(tag.getNamespace()) || !path.startsWith(LOCKED)) { return null; }
        int slash = path.indexOf('/', LOCKED.length());
        return slash < 0 ? null : path.substring(LOCKED.length(), slash) + ":" + path.substring(slash + 1);
    }

    public static void onServerStarted(ServerStartedEvent event) { report(event.getServer()); }

    public static void report(MinecraftServer server) {
        for (Group group : groups) {
            if (group.advancement.isEmpty()) {
                if (!group.condition.any()) { ContentLog.LOGGER.error("Item lock file {} names no advancement, so it stays locked for everyone", group.id); }
            }
            else if (!Advancements.defined(server, group.advancement)) { ContentLog.LOGGER.error("Item lock file {} names the advancement {}, which no pack defines, so it stays locked for everyone", group.id, group.advancement); }
        }
    }

    public static boolean any() { return !groups.isEmpty(); }

    public static int count() { return groups.size(); }

    public static Set<String> open(Player player) {
        Set<String> open = new HashSet<>();
        for (Group group : groups) {
            if (group.opens(player)) { open.add(group.id); }
        }
        return open;
    }

    public static boolean recipeClosed(Player player, ItemStack result) { return closing(player, result) != null; }

    public static boolean recipeRefused(Player player, ItemStack result) {
        Group group = closing(player, result);
        if (group == null) { return false; }
        if (player instanceof ServerPlayer served) { Denials.show(served, group.id, group.message); }
        ScriptTriggers.itemLockHit(player, group.id, result);
        return true;
    }

    @Nullable private static Group closing(Player player, ItemStack result) {
        for (Group group : groups) {
            if (group.recipes && group.covers(result) && !group.opens(player)) { return group; }
        }
        return null;
    }

    public static void checkCards() {
        for (Group group : groups) { Denials.checkCard("Item lock", group.id, group.message); }
    }

    public static List<String> tooltips(ItemStack stack, Player player) {
        List<String> lines = new ArrayList<>();
        for (Group group : groups) {
            if (!group.tooltip.isEmpty() && group.covers(stack) && group.condition.standingFails(player)) { lines.add(group.tooltip); }
        }
        return lines;
    }

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        List<Group> read = new ArrayList<>();
        if (Config.content.itemLocks()) { Json.eachObject(PackManager.ITEM_LOCKS, "item lock file", (key, json) -> read(read, key, json)); }
        groups = read;
        if (!read.isEmpty()) { Summary.info("items.locks", "Loaded " + read.size() + " item lock(s)"); }
    }

    private static void read(List<Group> into, ResourceLocation key, JsonObject json) {
        if (!ContentRegistry.available(json, key)) { return; }
        Json.unknownKeys(json, "the top level", LOCK_KEYS);
        ItemSelection selection = new ItemSelection("Item lock", "locks");
        selection.read(json, key);
        if (selection.unnamed()) {
            ContentLog.LOGGER.error("Item lock file {} selects no items, ignoring it", key);
            return;
        }
        VanillaClients.clientDrawn("Item lock file " + key, "locked item hiding");
        into.add(new Group(key.toString(), ResourceDataPackLoader.id(LOCKED + key.getNamespace() + "/" + key.getPath()), Json.getString(json, "advancement", "").trim(), selection, LockCondition.parse(json, key, "Item lock"), Json.getBoolean(json, "recipes", false), Json.getString(json, "tooltip", "").trim(), Json.getString(json, "message", "").trim()));
    }

    private record Group(String id, ResourceLocation tag, String advancement, ItemSelection selection, LockCondition condition, boolean recipes, String tooltip, String message) {
        boolean opens(Player player) { return (advancement.isEmpty() ? condition.any() : Advancements.has(player, advancement)) && (!(player instanceof ServerPlayer served) || condition.met(served)); }

        boolean covers(ItemStack stack) { return stack.is(TagKey.create(Registries.ITEM, tag)); }
    }
}
