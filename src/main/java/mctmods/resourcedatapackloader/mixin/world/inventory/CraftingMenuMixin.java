package mctmods.resourcedatapackloader.mixin.world.inventory;

import mctmods.resourcedatapackloader.common.recipes.CraftRules;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;

import javax.annotation.Nullable;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CraftingMenu.class) public abstract class CraftingMenuMixin {
    @Inject(method = "slotChangedCraftingGrid", at = @At("RETURN")) private static void rdpl$lockRecipes(AbstractContainerMenu menu, ServerLevel level, Player player, CraftingContainer container, ResultContainer resultSlots, @Nullable RecipeHolder<CraftingRecipe> recipeHint, CallbackInfo ci) {
        if (!(player instanceof ServerPlayer serverPlayer)) { return; }
        ItemStack output = resultSlots.getItem(0);
        if (output.isEmpty()) { return; }
        RecipeHolder<?> used = resultSlots.getRecipeUsed();
        if (used == null) { return; }
        ItemStack shown = RecipeLocks.refused(serverPlayer, used, output) ? ItemStack.EMPTY : CraftRules.settle(serverPlayer, used, container.asCraftInput(), output);
        if (shown != output || CraftRules.ruled(used)) {
            resultSlots.setItem(0, shown);
            menu.setRemoteSlot(0, shown);
            serverPlayer.connection.send(new ClientboundContainerSetSlotPacket(menu.containerId, menu.incrementStateId(), 0, shown));
        }
    }
}
