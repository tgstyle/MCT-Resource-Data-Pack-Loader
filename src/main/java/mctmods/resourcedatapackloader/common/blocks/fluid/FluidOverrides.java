package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidOverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.OverrideDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.types.ContentTypes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.ForgeRegistries;

public final class FluidOverrides {
    private static final List<String> OWN_KEYS = List.of("temperature", "density", "viscosity", "luminosity", "gaseous", "color", "unlocalizedName");
    private static final Map<Object, Runnable> HELD = new IdentityHashMap<>();
    private static volatile Map<ResourceLocation, Integer> colors = Collections.emptyMap();

    private FluidOverrides() {}

    @Nullable public static FluidOverrideDef read(ResourceLocation source, JsonObject json) {
        if (!json.has("fluids")) {
            for (String key : OWN_KEYS) {
                if (json.has(key)) { ContentLog.LOGGER.error("Override file {} has {}, which only a file with a fluids list takes, so it is ignored", source, key); }
            }
            return null;
        }
        return new FluidOverrideDef(number(json, "temperature"), number(json, "density"), number(json, "viscosity"), number(json, "luminosity"),
                json.has("gaseous") ? Json.getBoolean(json, "gaseous", false) : null, json.has("color") ? ContentParser.color(Json.getString(json, "color", ""), source) : null,
                json.has("rarity") ? ContentTypes.rarityColor(Json.getString(json, "rarity", ""), source) : null, json.has("unlocalizedName") ? Json.getString(json, "unlocalizedName") : null);
    }

    @Nullable private static Integer number(JsonObject json, String key) { return json.has(key) ? Json.getInt(json, key) : null; }

    public static boolean apply(OverrideDef def, Consumer<Block> touched) {
        List<String> names = def.fluids();
        FluidOverrideDef values = def.fluid();
        if (names == null || values == null) { return false; }
        List<Fluid> selected = select(names);
        for (Fluid fluid : selected) {
            HELD.computeIfAbsent(FluidValues.owner(fluid), owner -> FluidValues.held(fluid));
            FluidValues.set(fluid, values);
            if (values.luminosity() != null && fluid instanceof ForgeFlowingFluid) { light(fluid, Mth.clamp(values.luminosity(), 0, 15), touched); }
            if (values.color() != null) { paint(fluid, values.color()); }
        }
        return !selected.isEmpty();
    }

    public static void restoreAll() {
        HELD.values().forEach(Runnable::run);
        HELD.clear();
        colors = Collections.emptyMap();
    }

    public static int color(FluidDef def) {
        Map<ResourceLocation, Integer> held = colors;
        Integer color = held.isEmpty() ? null : held.get(def.id());
        return color == null ? def.color() : color;
    }

    public static int tint(FluidDef def) { return def.tint(color(def)); }

    private static void paint(Fluid fluid, int color) {
        for (ContentFluids.Made made : ContentFluids.made()) {
            if (made.still != fluid) { continue; }
            Map<ResourceLocation, Integer> next = new HashMap<>(colors);
            next.put(made.def.id(), color);
            colors = next;
            return;
        }
        FluidValues.tint(fluid, color);
    }

    private static void light(Fluid fluid, int level, Consumer<Block> touched) {
        Block block = fluid.defaultFluidState().createLegacyBlock().getBlock();
        if (!(block instanceof LiquidBlock)) { return; }
        touched.accept(block);
        for (BlockState state : block.getStateDefinition().getPossibleStates()) { state.lightEmission = level; }
    }

    private static List<Fluid> select(List<String> names) {
        List<Fluid> found = new ArrayList<>();
        for (Fluid fluid : ForgeRegistries.FLUIDS) {
            if (fluid == Fluids.EMPTY || FluidTouch.sourceOf(fluid) != fluid) { continue; }
            ResourceLocation id = ForgeRegistries.FLUIDS.getKey(fluid);
            if (id != null && (names.contains("*") || names.contains(id.toString()) || names.contains(id.getPath()))) { found.add(fluid); }
        }
        return found;
    }
}
