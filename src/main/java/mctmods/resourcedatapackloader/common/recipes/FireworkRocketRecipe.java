package mctmods.resourcedatapackloader.common.recipes;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public final class FireworkRocketRecipe extends CustomRecipe {
    final Ingredient paper;
    final Ingredient powder;
    final Ingredient star;
    final ItemStack result;
    final int maxPowder;

    public FireworkRocketRecipe(ResourceLocation id, CraftingBookCategory category, Ingredient paper, Ingredient powder, Ingredient star, ItemStack result, int maxPowder) {
        super(id, category);
        this.paper = paper;
        this.powder = powder;
        this.star = star;
        this.result = result;
        this.maxPowder = maxPowder;
    }

    @Override public boolean matches(@Nonnull CraftingContainer container, @Nonnull Level level) { return craft(container) != null; }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingContainer container, @Nonnull RegistryAccess access) {
        ItemStack stack = craft(container);
        return stack == null ? ItemStack.EMPTY : stack;
    }

    @Override @Nonnull public ItemStack getResultItem(@Nonnull RegistryAccess access) { return result; }

    @Override public boolean canCraftInDimensions(int width, int height) { return width * height >= 1; }

    @Override @Nonnull public RecipeSerializer<?> getSerializer() { return FireworkRecipeFactories.ROCKET; }

    @Nullable private ItemStack craft(CraftingContainer container) {
        int papers = 0;
        int powders = 0;
        boolean stars = false;
        ListTag explosions = new ListTag();
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack slot = container.getItem(i);
            if (slot.isEmpty()) { continue; }
            if (paper.test(slot)) {
                papers++;
            } else if (powder.test(slot)) {
                powders++;
            } else if (star.test(slot)) {
                stars = true;
                CompoundTag found = slot.getTagElement("Explosion");
                if (found != null) { explosions.add(found.copy()); }
            } else {
                return null;
            }
        }
        if (papers != 1 || powders < 1 || powders > maxPowder) { return null; }
        CompoundTag fireworks = new CompoundTag();
        if (stars) { fireworks.put("Explosions", explosions); }
        fireworks.putByte("Flight", (byte) powders);
        CompoundTag root = new CompoundTag();
        root.put("Fireworks", fireworks);
        ItemStack out = result.copy();
        out.setTag(root);
        return out;
    }
}
