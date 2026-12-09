package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.event.entity.EntityInvulnerabilityCheckEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

public final class ItemWorldConversions {
    private static final String FLUID_KIND = "item in fluid file";
    private static final String BURN_KIND = "burn conversions file";
    private static final String FIREPROOF = "rdplFireproof";
    private static final String FLUID_TICKS = "rdplFluidTicks";
    private static final List<String> FLUID_KEYS = List.of("item", "fluid", "becomes", "ticks", "requires");
    private static final List<String> BURN_KEYS = List.of("item", "becomes", "requires");
    private static final List<String> BECOMES_KEYS = List.of("item", "count");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, List<Conversion>> IN_FLUID = new IdentityHashMap<>();
    private static final Map<Item, List<Conversion>> BURN = new IdentityHashMap<>();

    private ItemWorldConversions() {}

    private record Conversion(ItemStack input, @Nullable Fluid fluid, ItemStack becomes, int ticks) {
        boolean matches(ItemStack stack, @Nullable Fluid in) { return ContentStacks.matches(stack, input) && (fluid == null || fluid == in); }
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        IN_FLUID.clear();
        BURN.clear();
        Json.eachObject(PackManager.ITEM_IN_FLUID, FLUID_KIND, ItemWorldConversions::readFluid);
        Json.eachObject(PackManager.BURN_CONVERSIONS, BURN_KIND, ItemWorldConversions::readBurn);
        int fluids = count(IN_FLUID);
        int burns = count(BURN);
        if (fluids > 0) { Summary.info("content.iteminfluid", "Loaded " + fluids + " item in fluid conversion(s)"); }
        if (burns > 0) { Summary.info("content.burnconversions", "Loaded " + burns + " burn conversion(s)"); }
    }

    public static void onEntityTick(EntityTickEvent.Pre event) {
        if (IN_FLUID.isEmpty() || !(event.getEntity() instanceof ItemEntity item) || item.level().isClientSide()) { return; }
        int counted = item.getPersistentData().getInt(FLUID_TICKS);
        int next = fluidTicks(item, counted);
        if (next == counted) { return; }
        if (next == 0) { item.getPersistentData().remove(FLUID_TICKS); }
        else { item.getPersistentData().putInt(FLUID_TICKS, next); }
    }

    private static int fluidTicks(ItemEntity entity, int counted) {
        ItemStack stack = entity.getItem();
        List<Conversion> rules = IN_FLUID.get(stack.getItem());
        if (rules == null) { return 0; }
        Fluid fluid = FluidTouch.fluidOf(entity.level().getBlockState(entity.blockPosition()).getBlock());
        Conversion rule = fluid == null ? null : first(rules, stack, fluid);
        if (rule == null) { return 0; }
        if (counted + 1 < rule.ticks()) { return counted + 1; }
        convert(entity.level(), entity, stack, rule.becomes(), false);
        return 0;
    }

    public static void onInvulnerability(EntityInvulnerabilityCheckEvent event) {
        if (event.isInvulnerable() || !(event.getEntity() instanceof ItemEntity item) || !event.getSource().is(DamageTypeTags.IS_FIRE) || item.level().isClientSide() || !item.isAlive()) { return; }
        if (item.getPersistentData().getBoolean(FIREPROOF) || fireSpared(item)) { event.setInvulnerable(true); }
    }

    private static boolean fireSpared(ItemEntity entity) {
        if (BURN.isEmpty()) { return false; }
        ItemStack stack = entity.getItem();
        List<Conversion> rules = BURN.get(stack.getItem());
        Conversion rule = rules == null ? null : first(rules, stack, null);
        if (rule == null) { return false; }
        convert(entity.level(), entity, stack, rule.becomes(), true);
        entity.clearFire();
        return true;
    }

    private static void readFluid(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FLUID_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String name = Json.text(json, "fluid", "");
        Fluid fluid = name.isEmpty() ? null : FluidTouch.named(name);
        if (fluid == null) {
            ContentLog.LOGGER.error("Item in fluid file {} names the fluid '{}', which is no placeable fluid, skipping it", key, name);
            return;
        }
        Conversion conversion = parse(key, json, fluid, Json.atLeast(json, "ticks", 20, 1));
        if (conversion != null) { IN_FLUID.computeIfAbsent(conversion.input().getItem(), item -> new ArrayList<>()).add(conversion); }
    }

    private static void readBurn(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", BURN_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        Conversion conversion = parse(key, json, null, 0);
        if (conversion != null) { BURN.computeIfAbsent(conversion.input().getItem(), item -> new ArrayList<>()).add(conversion); }
    }

    @Nullable private static Conversion parse(ResourceLocation key, JsonObject json, @Nullable Fluid fluid, int ticks) {
        String id = Json.text(json, "item", "");
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        if (id.isEmpty() || becomes == null) {
            ContentLog.LOGGER.error("Item conversion file {} needs an item and a becomes object, skipping it", key);
            return null;
        }
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        ItemStack input = ContentStacks.parse(key, id, 1);
        ItemStack result = ContentStacks.parse(key, Json.text(becomes, "item", ""), Json.atLeast(becomes, "count", 1, 1));
        return input.isEmpty() || result.isEmpty() ? null : new Conversion(input, fluid, result, ticks);
    }

    @Nullable private static Conversion first(List<Conversion> rules, ItemStack stack, @Nullable Fluid fluid) {
        for (Conversion rule : rules) {
            if (rule.matches(stack, fluid)) { return rule; }
        }
        return null;
    }

    public static void convert(Level level, ItemEntity entity, ItemStack input, ItemStack becomes, boolean fireproof) {
        int max = becomes.getMaxStackSize();
        int total = input.getCount() * becomes.getCount();
        entity.setItem(becomes.copyWithCount(Math.min(total, max)));
        if (fireproof) { entity.getPersistentData().putBoolean(FIREPROOF, true); }
        for (int left = total - max; left > 0; left -= max) { spill(level, entity, becomes.copyWithCount(Math.min(left, max)), fireproof); }
    }

    private static void spill(Level level, ItemEntity from, ItemStack stack, boolean fireproof) {
        ItemEntity extra = new ItemEntity(level, from.getX(), from.getY(), from.getZ(), stack);
        extra.setDefaultPickUpDelay();
        if (fireproof) { extra.getPersistentData().putBoolean(FIREPROOF, true); }
        level.addFreshEntity(extra);
    }

    private static int count(Map<Item, List<Conversion>> rules) { return rules.values().stream().mapToInt(List::size).sum(); }
}
