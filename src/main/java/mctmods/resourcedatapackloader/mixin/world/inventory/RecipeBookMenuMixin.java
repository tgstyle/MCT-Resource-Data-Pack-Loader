package mctmods.resourcedatapackloader.mixin.world.inventory;

import mctmods.resourcedatapackloader.common.recipes.CraftRules;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.RecipeBookMenu;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RecipeBookMenu.class) public abstract class RecipeBookMenuMixin {
    @Inject(method = "handlePlacement", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/RecipeBookMenu;finishPlacingRecipe(Lnet/minecraft/world/item/crafting/RecipeHolder;)V"), require = 1) private void rdpl$judgePlaced(boolean placeAll, RecipeHolder<?> recipe, ServerPlayer player, CallbackInfo ci) {
        RecipeBookMenu<?, ?> menu = (RecipeBookMenu<?, ?>) (Object) this;
        if (CraftRules.judgesInputs() && (menu instanceof CraftingMenu || menu instanceof InventoryMenu)) { menu.getSlot(1).setChanged(); }
    }
}
