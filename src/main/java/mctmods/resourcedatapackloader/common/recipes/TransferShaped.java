package mctmods.resourcedatapackloader.common.recipes;

import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;

final class TransferShaped extends ShapedRecipe {
    private final List<Transfer> transfers;

    TransferShaped(ShapedRecipe inner, List<Transfer> transfers) {
        super(inner.getId(), inner.getGroup(), inner.category(), inner.getWidth(), inner.getHeight(), inner.getIngredients(), inner.getResultItem(RegistryAccess.EMPTY), inner.showNotification());
        this.transfers = transfers;
    }

    @Override public boolean matches(@Nonnull CraftingContainer container, @Nonnull Level level) { return super.matches(container, level) && CraftRules.accepts(getId(), container); }

    @Override @Nonnull public NonNullList<ItemStack> getRemainingItems(@Nonnull CraftingContainer container) {
        CraftRules.take(getId(), container);
        return super.getRemainingItems(container);
    }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingContainer container, @Nonnull RegistryAccess access) {
        ItemStack result = super.assemble(container, access);
        Transfer.carryAll(transfers, container, result);
        CraftRules.shape(getId(), container, result);
        return result;
    }
}
