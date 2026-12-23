package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Denials;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.TagParser;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;

public final class RecipeLocks {
    private static final List<String> LOCK_KEYS = Stream.concat(LockCondition.keys("requires", "advancement", "message", "tooltip").stream(), RecipeSelector.KEYS.stream()).toList();
    private static final List<Lock> LOCKS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final String OUTPUT_MARK = "!";

    private RecipeLocks() {}

    public static void reload() {
        if (!GENERATION.stale()) { return; }
        LOCKS.clear();
        Json.eachObject(PackManager.RECIPE_LOCKS, "recipe lock file", RecipeLocks::read);
        if (!LOCKS.isEmpty()) { Summary.info("recipes.locks", "Loaded " + LOCKS.size() + " recipe lock(s)"); }
    }

    public static void report(MinecraftServer server) {
        for (Lock lock : LOCKS) {
            if (!lock.advancement.isEmpty() && !Advancements.defined(server, lock.advancement)) { ContentLog.LOGGER.error("Recipe lock file {} names the advancement {}, which no pack defines, so it bars everyone", lock.id, lock.advancement); }
        }
    }

    public static boolean refused(ServerPlayer player, RecipeHolder<?> holder, ItemStack result) {
        boolean refused = false;
        for (Lock lock : LOCKS) {
            if (!lock.selector.selects(RecipeSubject.of(holder.id().identifier(), holder.value()), result) || !lock.bars(player)) { continue; }
            if (lock.message.isEmpty()) {
                refused = true;
                continue;
            }
            tell(player, lock);
            return true;
        }
        return refused || ContentItemLocks.recipeRefused(player, result);
    }

    public static boolean any() { return !LOCKS.isEmpty() || ContentItemLocks.any() || CraftRules.listsAny(); }

    static Optional<String> outputMark(ItemStack output, HolderLookup.Provider registries) { return ItemStack.CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), output).result().map(tag -> OUTPUT_MARK + tag); }

    public static boolean marksOutput(String entry) { return entry.startsWith(OUTPUT_MARK); }

    public static Optional<ItemStack> markedOutput(String entry, HolderLookup.Provider registries) {
        try { return ItemStack.CODEC.parse(registries.createSerializationContext(NbtOps.INSTANCE), TagParser.parseCompoundFully(entry.substring(OUTPUT_MARK.length()))).result(); }
        catch (CommandSyntaxException wrong) {
            ContentLog.LOGGER.error("The hidden craft output '{}' could not be read: {}", entry, wrong.getMessage());
            return Optional.empty();
        }
    }

    public static Set<String> barred(ServerPlayer player) {
        List<Lock> bars = new ArrayList<>();
        for (Lock lock : LOCKS) {
            if (lock.bars(player)) { bars.add(lock); }
        }
        Set<String> ids = CraftRules.barredIds(player);
        boolean items = ContentItemLocks.any();
        if (bars.isEmpty() && !items) { return ids; }
        for (RecipeHolder<?> holder : player.level().getServer().getRecipeManager().getRecipes()) {
            ItemStack output = RecipeLoading.result(holder.value(), SlotDisplayContext.fromLevel(player.level()), player.level().registryAccess());
            if (barredBy(bars, holder, output) || items && ContentItemLocks.recipeClosed(player, output)) { ids.add(holder.id().identifier().toString()); }
        }
        return ids;
    }

    public static List<String> tooltips(ItemStack stack, Player player) {
        List<String> lines = new ArrayList<>();
        for (Lock lock : LOCKS) {
            if (!lock.tooltip.isEmpty() && lock.selector.selectsResultOf(stack) && lock.condition.standingFails(player)) { lines.add(lock.tooltip); }
        }
        lines.addAll(CraftRules.tooltips(stack, player));
        return lines;
    }

    private static boolean barredBy(List<Lock> bars, RecipeHolder<?> holder, ItemStack output) {
        for (Lock lock : bars) {
            if (lock.selector.selects(RecipeSubject.of(holder.id().identifier(), holder.value()), output)) { return true; }
        }
        return false;
    }

    private static void tell(ServerPlayer player, Lock lock) { Denials.show(player, lock.id, lock.message); }

    public static void checkCards() {
        for (Lock lock : LOCKS) { Denials.checkCard("Recipe lock", lock.id, lock.message); }
        ContentItemLocks.checkCards();
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", LOCK_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (json.has("tooltip")) { VanillaClients.clientDrawn("Recipe lock file " + key, "tooltip"); }
        String advancement = Json.getString(json, "advancement", "").trim();
        LockCondition condition = LockCondition.parse(json, key, "Recipe lock");
        if (advancement.isEmpty() && !condition.any()) {
            ContentLog.LOGGER.error("Recipe lock file {} names no advancement or standing, ignoring it", key);
            return;
        }
        RecipeSelector selector = RecipeSelector.scopeOf("Recipe lock", key, json);
        if (selector != null) { LOCKS.add(new Lock(key.toString(), selector, advancement, condition, Json.getString(json, "message", "").trim(), Json.getString(json, "tooltip", "").trim())); }
    }

    private record Lock(String id, RecipeSelector selector, String advancement, LockCondition condition, String message, String tooltip) {
        boolean bars(ServerPlayer player) { return condition.bars(player, advancement); }
    }
}
