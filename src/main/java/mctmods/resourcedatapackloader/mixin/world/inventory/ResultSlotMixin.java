package mctmods.resourcedatapackloader.mixin.world.inventory;

import mctmods.resourcedatapackloader.common.recipes.RecipeRemainders;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import java.util.Optional;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ResultSlot.class) public abstract class ResultSlotMixin {
    @WrapMethod(method = "getRemainingItems(Lnet/minecraft/world/item/crafting/CraftingInput;Lnet/minecraft/world/level/Level;)Lnet/minecraft/core/NonNullList;") private NonNullList<ItemStack> rdpl$leaveReturns(CraftingInput input, Level level, Operation<NonNullList<ItemStack>> original) {
        Optional<RecipeHolder<CraftingRecipe>> used = level instanceof ServerLevel server && !RecipeRemainders.noneMarked() ? server.recipeAccess().getRecipeFor(RecipeType.CRAFTING, input, server) : Optional.empty();
        NonNullList<ItemStack> left = original.call(input, level);
        used.ifPresent(holder -> RecipeRemainders.leaveReturns(holder.id().identifier(), input, left));
        return left;
    }
}
