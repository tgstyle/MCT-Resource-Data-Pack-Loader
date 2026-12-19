package mctmods.resourcedatapackloader.mixin.world.level.levelgen.structure;

import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentPopulateControl;
import mctmods.resourcedatapackloader.common.worldgen.structure.ContentStructureMost;
import mctmods.resourcedatapackloader.common.worldgen.structure.StructureMaking;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCityClaim;
import mctmods.resourcedatapackloader.common.worldgen.structure.map.ContentStructureMaps;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentRoughGround;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentVoidWorld;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(StructureSet.class) public abstract class StructureSetMixin {
    @Inject(method = "tryGenerateStructure", at = @At("HEAD"), cancellable = true) private static void rdpl$structureMost(CallbackInfoReturnable<StructureStart> cir, @Local(argsOnly = true) Holder<Structure> structure, @Local(argsOnly = true) ChunkGenerator generator, @Local(argsOnly = true) ChunkPos chunkPos) {
        ContentPregen.worldgenMoved();
        StructureManager manager = StructureMaking.manager();
        if (manager == null) { return; }
        Structure value = structure.value();
        if (ContentPopulateControl.refusesStructure(generator, value) || ContentStructureMost.refuses(value, manager, manager.registryAccess(), chunkPos) || ContentVoidWorld.voidRefuses(manager.level, value) || ContentStructureMaps.refuses(manager.level, value)) { cir.setReturnValue(null); }
    }

    @ModifyReturnValue(method = "tryGenerateStructure", at = @At("RETURN")) private static StructureStart rdpl$cityGroundFounded(@Nullable StructureStart start, @Local(argsOnly = true) Holder<Structure> structure, @Local(argsOnly = true) ChunkGenerator generator, @Local(argsOnly = true) RandomState randomState, @Local(argsOnly = true) long seed, @Local(argsOnly = true) ChunkPos chunkPos) {
        ContentPregen.worldgenMoved();
        StructureManager manager = StructureMaking.manager();
        if (start == null || manager == null) { return start; }
        RegistryAccess registries = manager.registryAccess();
        if (ContentCityClaim.overrides(start, seed, generator, randomState, registries) || ContentRoughGround.refuses(start, seed, generator, randomState, registries)) { return null; }
        ContentStructureMost.founded(structure.value(), manager, registries, chunkPos);
        return start;
    }
}
