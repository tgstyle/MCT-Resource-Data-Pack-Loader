package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.ChatFormatting;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;

public final class RecipeLocks {
    private static final List<String> LOCK_KEYS = LockCondition.keys("requires", "advancement", "names", "namespaces", "outputs", "regex", "types", "message", "tooltip");
    private static final List<Lock> LOCKS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final int TOLD_EVERY = 40;
    private static final TellThrottle TOLD = new TellThrottle(TOLD_EVERY);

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

    public static boolean refused(Player player, RecipeHolder<?> holder, ItemStack result) {
        boolean refused = false;
        for (Lock lock : LOCKS) {
            if (!covers(lock.selector, holder, result) || !lock.bars(player)) { continue; }
            if (lock.message.isEmpty()) {
                refused = true;
                continue;
            }
            tell(player, lock);
            return true;
        }
        return refused || ContentItemLocks.recipeClosed(player, result);
    }

    public static boolean any() { return !LOCKS.isEmpty() || ContentItemLocks.any(); }

    public static Set<String> barred(ServerPlayer player) {
        List<Lock> bars = new ArrayList<>();
        for (Lock lock : LOCKS) {
            if (lock.bars(player)) { bars.add(lock); }
        }
        Set<String> ids = new HashSet<>();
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
            if (!lock.tooltip.isEmpty() && lock.selector.matchesOutput(stack) && lock.condition.standingFails(player)) { lines.add(lock.tooltip); }
        }
        return lines;
    }

    private static boolean barredBy(List<Lock> bars, RecipeHolder<?> holder, ItemStack output) {
        for (Lock lock : bars) {
            if (covers(lock.selector, holder, output)) { return true; }
        }
        return false;
    }

    private static boolean covers(RecipeSelector selector, RecipeHolder<?> holder, ItemStack output) { return selector.matchesName(holder.id().identifier()) || selector.matchesOutput(output) || selector.matchesType(holder.value()); }

    private static void tell(Player player, Lock lock) {
        if (!(player instanceof ServerPlayer served)) { return; }
        long now = player.level().getGameTime();
        String who = player.getGameProfile().name() + "|" + lock.id;
        if (!TOLD.ready(who, now)) { return; }
        TOLD.mark(who, now);
        Says.bar(served, "", ChatFormatting.RED, lock.message);
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", LOCK_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String advancement = Json.getString(json, "advancement", "").trim();
        LockCondition condition = LockCondition.parse(json, key, "Recipe lock");
        if (advancement.isEmpty() && !condition.any()) {
            ContentLog.LOGGER.error("Recipe lock file {} names no advancement or standing, ignoring it", key);
            return;
        }
        RecipeSelector selector = RecipeSelector.scopeOf("Recipe lock", key, json, false);
        if (selector != null) { LOCKS.add(new Lock(key.toString(), selector, advancement, condition, Json.getString(json, "message", "").trim(), Json.getString(json, "tooltip", "").trim())); }
    }

    private record Lock(String id, RecipeSelector selector, String advancement, LockCondition condition, String message, String tooltip) {
        boolean bars(Player player) {
            if (!advancement.isEmpty() && !Advancements.has(player, advancement)) { return true; }
            return player instanceof ServerPlayer served && !condition.met(served);
        }
    }
}
