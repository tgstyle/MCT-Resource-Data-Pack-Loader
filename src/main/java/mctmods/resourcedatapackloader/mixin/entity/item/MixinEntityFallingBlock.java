package mctmods.resourcedatapackloader.mixin.entity.item;

import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityFallingBlock.class) public abstract class MixinEntityFallingBlock extends Entity {
    public MixinEntityFallingBlock(World worldIn) { super(worldIn); }

    @Group(name = "onUpdateGetMinHeight", min = 1, max = 1) @ModifyConstant(method = "onUpdate", constant = @Constant(intValue = 1), slice = @Slice(from = @At(value = "CONSTANT:ONE", args = "intValue=100"), to = @At(value = "CONSTANT:FIRST", args = "stringValue=doEntityDrops"))) private int rdpl$onUpdateGetMinHeight(int orig) { return GenHeights.floor(world, 0); }

    @Group(name = "onUpdateGetMaxHeight", min = 1, max = 1) @ModifyConstant(method = "onUpdate", constant = @Constant(intValue = 256), slice = @Slice(from = @At(value = "CONSTANT:ONE", args = "intValue=100"), to = @At(value = "CONSTANT:LAST", args = "stringValue=doEntityDrops"))) private int rdpl$onUpdateGetMaxHeight(int orig) { return GenHeights.ceiling(world, orig); }

    @Inject(method = "onUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/item/EntityFallingBlock;setDead()V", ordinal = 0), slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/init/Blocks;PISTON_EXTENSION:Lnet/minecraft/block/BlockPistonMoving;", opcode = Opcodes.GETSTATIC))) private void rdpl$fallEnded(CallbackInfo ci, @Local(ordinal = 0) BlockPos landing) { ScriptWorldEvents.fallEnded((EntityFallingBlock) (Object) this, landing); }
}
