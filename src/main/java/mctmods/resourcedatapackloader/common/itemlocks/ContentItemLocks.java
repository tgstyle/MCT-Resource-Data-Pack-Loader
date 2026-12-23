package mctmods.resourcedatapackloader.common.itemlocks;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;

public final class ContentItemLocks {
    private static final List<String> LOCK_KEYS = LockCondition.keys("requires", "names", "namespaces", "oreDict", "fluids", "advancement", "recipes", "tooltip", "message", "withPlacedForm");
    private static volatile List<Group> groups = Collections.emptyList();

    private ContentItemLocks() {}

    public static void load() {
        List<Group> read = new ArrayList<>();
        if (Config.content.itemLocks) { Json.eachObject(PackManager.ITEM_LOCKS, "item lock file", (key, json) -> read(read, key, json)); }
        groups = read;
        if (!read.isEmpty()) { Summary.info("items.locks", "Loaded " + read.size() + " item lock(s)"); }
    }

    public static void report(MinecraftServer server) {
        for (Group group : groups) {
            if (group.advancement.isEmpty()) {
                if (!group.condition.any()) { ContentLog.LOGGER.error("Item lock file {} names no advancement, so it stays locked for everyone", group.id); }
            }
            else if (server.getAdvancementManager().getAdvancement(new ResourceLocation(group.advancement)) == null) { ContentLog.LOGGER.error("Item lock file {} names the advancement {}, which no pack defines, so it stays locked for everyone", group.id, group.advancement); }
        }
    }

    public static boolean any() { return !groups.isEmpty(); }

    public static int count() { return groups.size(); }

    public static Set<String> open(EntityPlayer player) {
        Set<String> open = new HashSet<>();
        for (Group group : groups) {
            if (group.opens(player)) { open.add(group.id); }
        }
        return open;
    }

    public static boolean closed(ItemStack stack, Set<String> open) {
        for (Group group : groups) {
            if (!open.contains(group.id) && group.selection.matches(stack)) { return true; }
        }
        return false;
    }

    @Nullable public static String recipeLock(EntityPlayer player, ItemStack result) {
        for (Group group : groups) {
            if (group.recipes && group.selection.matches(result) && !group.opens(player)) { return group.id; }
        }
        return null;
    }

    public static boolean recipeRefused(EntityPlayer player, ItemStack result) {
        for (Group group : groups) {
            if (!group.recipes || !group.selection.matches(result) || group.opens(player)) { continue; }
            Denials.show(player, group.id, group.message);
            ScriptTriggers.itemLockHit(player, group.id, result);
            return true;
        }
        return false;
    }

    public static void checkCards() {
        for (Group group : groups) { Denials.checkCard("Item lock", group.id, group.message); }
    }

    public static boolean recipeClosed(EntityPlayer player, ItemStack result) { return recipeLock(player, result) != null; }

    public static List<String> tooltips(ItemStack stack, EntityPlayer player) {
        List<String> lines = new ArrayList<>();
        for (Group group : groups) {
            if (!group.tooltip.isEmpty() && group.selection.matches(stack) && group.condition.standingFails(player)) { lines.add(group.tooltip); }
        }
        return lines;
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
        selection.resolve();
        VanillaClients.clientDrawn("Item lock file " + key, "locked item hiding");
        into.add(new Group(key.toString(), Json.getString(json, "advancement", "").trim(), selection, LockCondition.parse(json, key, "Item lock"), Json.getBoolean(json, "recipes", false), Json.getString(json, "tooltip", "").trim(), Json.getString(json, "message", "").trim()));
    }

    private static final class Group {
        final String id;
        final String advancement;
        final ItemSelection selection;
        final LockCondition condition;
        final boolean recipes;
        final String tooltip;
        final String message;

        Group(String id, String advancement, ItemSelection selection, LockCondition condition, boolean recipes, String tooltip, String message) {
            this.message = message;
            this.id = id;
            this.advancement = advancement;
            this.selection = selection;
            this.condition = condition;
            this.recipes = recipes;
            this.tooltip = tooltip;
        }

        boolean opens(EntityPlayer player) { return (advancement.isEmpty() ? condition.any() : Advancements.has(player, advancement)) && condition.met(player); }
    }
}
