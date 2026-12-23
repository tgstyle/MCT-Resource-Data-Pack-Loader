package mctmods.resourcedatapackloader.mixin.world.item.crafting;

import mctmods.resourcedatapackloader.common.recipes.IGridPlaced;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CraftingInput.class) public abstract class CraftingInputMixin implements IGridPlaced {
    @Unique @Nullable private IGridPlaced.Grid rdpl$placed;

    @Inject(method = "ofPositioned(IILjava/util/List;)Lnet/minecraft/world/item/crafting/CraftingInput$Positioned;", at = @At("RETURN")) private static void rdpl$placeOnGrid(int width, int height, List<ItemStack> items, CallbackInfoReturnable<CraftingInput.Positioned> cir) {
        CraftingInput.Positioned placed = cir.getReturnValue();
        if (placed != CraftingInput.Positioned.EMPTY) { ((IGridPlaced) placed.input()).rdpl$place(new IGridPlaced.Grid(placed.left(), placed.top(), width, width * height)); }
    }

    @Override public void rdpl$place(IGridPlaced.Grid grid) { rdpl$placed = grid; }

    @Override @Nullable public IGridPlaced.Grid rdpl$grid() { return rdpl$placed; }
}
