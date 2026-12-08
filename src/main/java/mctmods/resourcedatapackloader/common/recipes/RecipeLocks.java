package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.LockCondition;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class RecipeLocks {
    private static final List<String> LOCK_KEYS = Stream.concat(LockCondition.keys("requires", "advancement", "message", "tooltip").stream(), RecipeSelector.KEYS.stream()).collect(Collectors.toList());
    private static final List<Lock> LOCKS = new ArrayList<>();
    private static final int TOLD_EVERY = 40;
    private static final TellThrottle TOLD = new TellThrottle(TOLD_EVERY);

    private RecipeLocks() {}

    public static void reload() {
        LOCKS.clear();
        Json.eachObject(PackManager.RECIPE_LOCKS, "recipe lock file", RecipeLocks::read);
        if (!LOCKS.isEmpty()) { Summary.info("recipes.locks", "Loaded " + LOCKS.size() + " recipe lock(s)"); }
    }

    public static void report(MinecraftServer server) {
        for (Lock lock : LOCKS) {
            if (!lock.advancement.isEmpty() && server.getAdvancementManager().getAdvancement(new ResourceLocation(lock.advancement)) == null) { ContentLog.LOGGER.error("Recipe lock file {} names the advancement {}, which no pack defines, so it bars everyone", lock.id, lock.advancement); }
        }
    }

    public static boolean refused(EntityPlayer player, IRecipe recipe, ItemStack crafted) {
        ResourceLocation id = recipe.getRegistryName();
        if (id == null) { return false; }
        boolean refused = false;
        for (Lock lock : LOCKS) {
            if (!lock.selector.selectsCrafted(id, recipe, crafted) || !lock.bars(player)) { continue; }
            if (lock.message.isEmpty()) {
                refused = true;
                continue;
            }
            tell(player, lock);
            return true;
        }
        return refused || ContentItemLocks.recipeClosed(player, crafted);
    }

    public static boolean any() { return !LOCKS.isEmpty() || ContentItemLocks.any(); }

    public static Set<String> barred(EntityPlayer player) {
        List<Lock> bars = new ArrayList<>();
        for (Lock lock : LOCKS) {
            if (lock.bars(player)) { bars.add(lock); }
        }
        Set<String> ids = new HashSet<>();
        boolean items = ContentItemLocks.any();
        if (bars.isEmpty() && !items) { return ids; }
        for (IRecipe recipe : ForgeRegistries.RECIPES) {
            ResourceLocation id = recipe.getRegistryName();
            if (id == null) { continue; }
            ItemStack output = recipe.getRecipeOutput();
            if (barredBy(bars, id, recipe) || items && ContentItemLocks.recipeClosed(player, output)) { ids.add(id.toString()); }
        }
        return ids;
    }

    private static boolean barredBy(List<Lock> bars, ResourceLocation id, IRecipe recipe) {
        for (Lock lock : bars) {
            if (lock.selector.selects(id, recipe)) { return true; }
        }
        return false;
    }

    public static List<String> tooltips(ItemStack stack, EntityPlayer player) {
        List<String> lines = new ArrayList<>();
        for (Lock lock : LOCKS) {
            if (!lock.tooltip.isEmpty() && lock.selector.selectsResultOf(stack) && lock.condition.standingFails(player)) { lines.add(lock.tooltip); }
        }
        return lines;
    }

    private static void tell(EntityPlayer player, Lock lock) {
        long now = player.world.getTotalWorldTime();
        String who = player.getName() + "|" + lock.id;
        if (!TOLD.ready(who, now)) { return; }
        TOLD.mark(who, now);
        Says.bar(player, "", TextFormatting.RED, lock.message);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", LOCK_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String advancement = Json.getString(json, "advancement", "").trim();
        LockCondition condition = LockCondition.parse(json, key, "Recipe lock");
        if (advancement.isEmpty() && !condition.any()) {
            ContentLog.LOGGER.error("Recipe lock file {} names no advancement or standing, ignoring it", key);
            return;
        }
        RecipeSelector selector = RecipeSelector.scopeOf("Recipe lock", key, json);
        if (selector != null) { LOCKS.add(new Lock(key.toString(), selector, advancement, condition, Json.getString(json, "message", "").trim(), Json.getString(json, "tooltip", "").trim())); }
    }

    private static final class Lock {
        final String id;
        final RecipeSelector selector;
        final String advancement;
        final LockCondition condition;
        final String message;
        final String tooltip;

        Lock(String id, RecipeSelector selector, String advancement, LockCondition condition, String message, String tooltip) {
            this.id = id;
            this.selector = selector;
            this.advancement = advancement;
            this.condition = condition;
            this.message = message;
            this.tooltip = tooltip;
        }

        boolean bars(EntityPlayer player) { return !advancement.isEmpty() && !Advancements.has(player, advancement) || !condition.met(player); }
    }
}
