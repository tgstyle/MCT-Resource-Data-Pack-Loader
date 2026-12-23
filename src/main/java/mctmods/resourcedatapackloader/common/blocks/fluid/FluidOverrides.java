package mctmods.resourcedatapackloader.common.blocks.fluid;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.FluidOverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.OverrideDef;
import mctmods.resourcedatapackloader.common.tints.TintFactory;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fluids.BlockFluidBase;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;

public final class FluidOverrides {
    private static final Map<Fluid, Snapshot> SNAPSHOTS = new IdentityHashMap<>();
    @Nullable private static final Field TICK_RATE = ReflectionUtil.fieldOrNull(BlockFluidBase.class, "tickRate");
    @Nullable private static final Field MAX_LIGHT = ReflectionUtil.fieldOrNull(BlockFluidBase.class, "maxScaledLight");

    private FluidOverrides() {}

    public static boolean apply(OverrideDef def) {
        FluidOverrideDef values = def.fluid;
        if (def.fluids == null || values == null) { return false; }
        List<Fluid> selected = select(def.fluids);
        for (Fluid fluid : selected) {
            SNAPSHOTS.computeIfAbsent(fluid, Snapshot::of);
            set(fluid, values);
        }
        return !selected.isEmpty();
    }

    public static void restoreAll() {
        for (Map.Entry<Fluid, Snapshot> entry : SNAPSHOTS.entrySet()) { entry.getValue().restore(entry.getKey()); }
        SNAPSHOTS.clear();
    }

    private static List<Fluid> select(List<String> names) {
        List<Fluid> found = new ArrayList<>();
        for (Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
            if (names.contains("*") || names.contains(fluid.getName())) { found.add(fluid); }
        }
        return found;
    }

    private static void set(Fluid fluid, FluidOverrideDef values) {
        if (values.temperature != null) { fluid.setTemperature(values.temperature); }
        if (values.density != null) { fluid.setDensity(values.density); }
        if (values.viscosity != null) { fluid.setViscosity(values.viscosity); }
        if (values.luminosity != null) { fluid.setLuminosity(values.luminosity); }
        if (values.gaseous != null) { fluid.setGaseous(values.gaseous); }
        if (values.color != null) { fluid.setColor(TintFactory.opaque(values.color)); }
        if (values.rarity != null) { fluid.setRarity(values.rarity); }
        if (values.unlocalizedName != null) { fluid.setUnlocalizedName(values.unlocalizedName); }
        Block block = fluid.getBlock();
        if (!(block instanceof BlockFluidBase)) { return; }
        BlockFluidBase base = (BlockFluidBase) block;
        if (values.density != null) { base.setDensity(values.density); }
        if (values.temperature != null) { base.setTemperature(values.temperature); }
        if (values.luminosity != null) { base.setMaxScaledLight(values.luminosity); }
        if (values.viscosity != null && !(block instanceof ContentFluidBlock)) { base.setTickRate(Math.max(1, values.viscosity / 200)); }
    }

    private static int read(@Nullable Field field, BlockFluidBase block) {
        if (field == null) { return 0; }
        try { return field.getInt(block); }
        catch (IllegalAccessException ex) { return 0; }
    }

    private static String rawName(Fluid fluid) {
        String shown = fluid.getUnlocalizedName();
        return shown.startsWith("fluid.") ? shown.substring(6) : shown;
    }

    private static final class Snapshot {
        private final int temperature;
        private final int density;
        private final int viscosity;
        private final int luminosity;
        private final boolean gaseous;
        private final int color;
        private final EnumRarity rarity;
        private final String unlocalizedName;
        private final int tickRate;
        private final int maxLight;

        private Snapshot(Fluid fluid) {
            temperature = fluid.getTemperature();
            density = fluid.getDensity();
            viscosity = fluid.getViscosity();
            luminosity = fluid.getLuminosity();
            gaseous = fluid.isGaseous();
            color = fluid.getColor();
            rarity = fluid.getRarity();
            unlocalizedName = rawName(fluid);
            Block block = fluid.getBlock();
            tickRate = block instanceof BlockFluidBase ? read(TICK_RATE, (BlockFluidBase) block) : 0;
            maxLight = block instanceof BlockFluidBase ? read(MAX_LIGHT, (BlockFluidBase) block) : 0;
        }

        static Snapshot of(Fluid fluid) { return new Snapshot(fluid); }

        void restore(Fluid fluid) {
            fluid.setTemperature(temperature);
            fluid.setDensity(density);
            fluid.setViscosity(viscosity);
            fluid.setLuminosity(luminosity);
            fluid.setGaseous(gaseous);
            fluid.setColor(color);
            fluid.setRarity(rarity);
            fluid.setUnlocalizedName(unlocalizedName);
            Block block = fluid.getBlock();
            if (!(block instanceof BlockFluidBase)) { return; }
            BlockFluidBase base = (BlockFluidBase) block;
            base.setDensity(density);
            base.setTemperature(temperature);
            base.setMaxScaledLight(maxLight);
            if (!(block instanceof ContentFluidBlock) && tickRate > 0) { base.setTickRate(tickRate); }
        }
    }
}
