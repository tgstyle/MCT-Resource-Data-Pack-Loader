package mctmods.resourcedatapackloader.common.blocks.dispense;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.fireworks.LaunchDispense;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class DispenseTypes {
    public static final DeferredRegister<MapCodec<? extends DispenseBehavior>> REGISTER = DeferredRegister.create(Registries.DISPENSE_BEHAVIOR_TYPE, ResourceDataPackLoader.MOD_ID);

    private DispenseTypes() {}

    static {
        REGISTER.register("place", () -> PlaceDispense.MAP_CODEC);
        REGISTER.register("shoot", () -> ShootDispense.MAP_CODEC);
        REGISTER.register("fluid", () -> FluidDispense.MAP_CODEC);
        REGISTER.register("none", () -> NoneDispense.MAP_CODEC);
        REGISTER.register("launch", () -> LaunchDispense.MAP_CODEC);
    }
}
