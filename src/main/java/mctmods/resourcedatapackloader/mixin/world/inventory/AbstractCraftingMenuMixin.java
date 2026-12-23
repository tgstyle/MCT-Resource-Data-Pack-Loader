package mctmods.resourcedatapackloader.mixin.world.inventory;

import mctmods.resourcedatapackloader.common.recipes.CraftRules;

import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.RecipeBookMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractCraftingMenu.class) public abstract class AbstractCraftingMenuMixin {
    @Inject(method = "handlePlacement", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/AbstractCraftingMenu;finishPlacingRecipe(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/crafting/RecipeHolder;)V"), require = 1) private void rdpl$judgePlaced(CallbackInfoReturnable<RecipeBookMenu.PostPlaceAction> cir) {
        AbstractCraftingMenu menu = (AbstractCraftingMenu) (Object) this;
        if (CraftRules.judgesInputs() && (menu instanceof CraftingMenu || menu instanceof InventoryMenu)) { menu.getInputGridSlots().getFirst().setChanged(); }
    }
}
