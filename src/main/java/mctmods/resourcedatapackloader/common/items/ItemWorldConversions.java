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
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.items.ItemHandlerHelper;

public final class ItemWorldConversions {
    private static final String FLUID_KIND = "item in fluid file";
    private static final String BURN_KIND = "burn conversions file";
    private static final List<String> FLUID_KEYS = Collections.unmodifiableList(Arrays.asList("item", "fluid", "becomes", "ticks", "requires"));
    private static final List<String> BURN_KEYS = Collections.unmodifiableList(Arrays.asList("item", "becomes", "requires"));
    private static final List<String> BECOMES_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count"));
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, List<Conversion>> IN_FLUID = new IdentityHashMap<>();
    private static final Map<Item, List<Conversion>> BURN = new IdentityHashMap<>();

    private ItemWorldConversions() {}

    private static final class Conversion {
        final ItemStack input;
        @Nullable final Fluid fluid;
        final ItemStack becomes;
        final int ticks;

        Conversion(ItemStack input, @Nullable Fluid fluid, ItemStack becomes, int ticks) {
            this.input = input;
            this.fluid = fluid;
            this.becomes = becomes;
            this.ticks = ticks;
        }

        boolean matches(ItemStack stack, @Nullable Fluid in) { return ContentStacks.matches(stack, input.getItem(), input.getItemDamage()) && (fluid == null || in != null && fluid.getName().equals(in.getName())); }
    }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        IN_FLUID.clear();
        BURN.clear();
        Json.eachObject(PackManager.ITEM_IN_FLUID, FLUID_KIND, ItemWorldConversions::readFluid);
        Json.eachObject(PackManager.BURN_CONVERSIONS, BURN_KIND, ItemWorldConversions::readBurn);
        Summary.loaded("content.iteminfluid", count(IN_FLUID), "item in fluid conversion(s)");
        Summary.loaded("content.burnconversions", count(BURN), "burn conversion(s)");
    }

    @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) { load(); }
    }

    public static int fluidTicks(EntityItem entity, int counted) {
        if (IN_FLUID.isEmpty() || entity.world.isRemote) { return 0; }
        ItemStack stack = entity.getItem();
        List<Conversion> rules = IN_FLUID.get(stack.getItem());
        if (rules == null) { return 0; }
        Fluid fluid = FluidTouch.fluidOf(entity.world.getBlockState(new BlockPos(entity)).getBlock());
        Conversion rule = fluid == null ? null : first(rules, stack, fluid);
        if (rule == null) { return 0; }
        if (counted + 1 < rule.ticks) { return counted + 1; }
        convert(entity, stack, rule.becomes, false);
        return 0;
    }

    public static boolean fireSpared(EntityItem entity, DamageSource source) {
        if (BURN.isEmpty() || !source.isFireDamage() || entity.world.isRemote || entity.isDead) { return false; }
        ItemStack stack = entity.getItem();
        List<Conversion> rules = BURN.get(stack.getItem());
        Conversion rule = rules == null ? null : first(rules, stack, null);
        if (rule == null) { return false; }
        convert(entity, stack, rule.becomes, true);
        entity.isImmuneToFire = true;
        entity.extinguish();
        return true;
    }

    private static void readFluid(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FLUID_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String name = Json.getString(json, "fluid", "").trim();
        Fluid fluid = name.isEmpty() ? null : FluidTouch.named(name);
        if (fluid == null) {
            ContentLog.LOGGER.error("Item in fluid file {} names the fluid '{}', which is no placeable fluid, skipping it", key, name);
            return;
        }
        Conversion conversion = parse(key, json, fluid, Json.atLeast(json, "ticks", 20, 1));
        if (conversion != null) { IN_FLUID.computeIfAbsent(conversion.input.getItem(), item -> new ArrayList<>()).add(conversion); }
    }

    private static void readBurn(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", BURN_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        Conversion conversion = parse(key, json, null, 0);
        if (conversion != null) { BURN.computeIfAbsent(conversion.input.getItem(), item -> new ArrayList<>()).add(conversion); }
    }

    @Nullable private static Conversion parse(ResourceLocation key, JsonObject json, @Nullable Fluid fluid, int ticks) {
        String id = Json.getString(json, "item", "").trim();
        JsonObject becomes = Json.objectOrNull(json, "becomes");
        if (id.isEmpty() || becomes == null) {
            ContentLog.LOGGER.error("Item conversion file {} needs an item and a becomes object, skipping it", key);
            return null;
        }
        Json.unknownKeys(becomes, "becomes", BECOMES_KEYS);
        ItemStack input = ContentStacks.parse(key, id, 1);
        ItemStack result = ContentStacks.parse(key, Json.getString(becomes, "item", "").trim(), Json.atLeast(becomes, "count", 1, 1));
        return input.isEmpty() || result.isEmpty() ? null : new Conversion(input, fluid, result, ticks);
    }

    @Nullable private static Conversion first(List<Conversion> rules, ItemStack stack, @Nullable Fluid fluid) {
        for (Conversion rule : rules) {
            if (rule.matches(stack, fluid)) { return rule; }
        }
        return null;
    }

    public static void convert(EntityItem entity, ItemStack input, ItemStack becomes, boolean fireproof) {
        int max = becomes.getMaxStackSize();
        int total = input.getCount() * becomes.getCount();
        entity.setItem(ItemHandlerHelper.copyStackWithSize(becomes, Math.min(total, max)));
        for (int left = total - max; left > 0; left -= max) { spill(entity, ItemHandlerHelper.copyStackWithSize(becomes, Math.min(left, max)), fireproof); }
    }

    private static void spill(EntityItem from, ItemStack stack, boolean fireproof) {
        EntityItem extra = new EntityItem(from.world, from.posX, from.posY, from.posZ, stack);
        extra.setDefaultPickupDelay();
        extra.isImmuneToFire = fireproof;
        from.world.spawnEntity(extra);
    }

    private static int count(Map<Item, List<Conversion>> rules) { return rules.values().stream().mapToInt(List::size).sum(); }
}
