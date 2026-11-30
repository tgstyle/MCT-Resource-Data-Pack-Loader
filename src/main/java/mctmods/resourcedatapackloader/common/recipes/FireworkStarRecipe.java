package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.fireworks.FireworkRockets;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public final class FireworkStarRecipe extends CustomRecipe {
    final Ingredient powder;
    final List<Shape> shapes;
    final Ingredient flicker;
    final Ingredient trail;
    final ItemStack result;

    public FireworkStarRecipe(CraftingBookCategory category, Ingredient powder, List<Shape> shapes, Ingredient flicker, Ingredient trail, ItemStack result) {
        super(category);
        this.powder = powder;
        this.shapes = shapes;
        this.flicker = flicker;
        this.trail = trail;
        this.result = result;
    }

    @Override public boolean matches(@Nonnull CraftingInput input, @Nonnull Level level) { return craft(input) != null; }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingInput input, @Nonnull HolderLookup.Provider registries) {
        ItemStack stack = craft(input);
        return stack == null ? ItemStack.EMPTY : stack;
    }

    @Override @Nonnull public ItemStack getResultItem(@Nonnull HolderLookup.Provider registries) { return result; }

    @Override public boolean canCraftInDimensions(int width, int height) { return width * height >= 1; }

    @Override @Nonnull public RecipeSerializer<?> getSerializer() { return FireworkRecipeFactories.STAR; }

    @Nullable private ItemStack craft(CraftingInput input) {
        int powders = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack slot = input.getItem(i);
            if (!slot.isEmpty() && powder.test(slot)) { powders++; }
        }
        if (powders == 0) { return fade(input); }
        if (powders != 1) { return null; }
        return create(input);
    }

    @Nullable private ItemStack create(CraftingInput input) {
        IntList colors = new IntArrayList();
        int type = 0;
        int shapeCount = 0;
        int flickers = 0;
        int trails = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack slot = input.getItem(i);
            if (slot.isEmpty() || powder.test(slot)) { continue; }
            Shape shape = shapeOf(slot);
            if (shape != null) {
                shapeCount++;
                type = shape.type;
            } else if (flicker.test(slot)) {
                flickers++;
            } else if (trail.test(slot)) {
                trails++;
            } else if (slot.getItem() instanceof DyeItem dye) {
                colors.add(dye.getDyeColor().getFireworkColor());
            } else {
                return null;
            }
        }
        if (colors.isEmpty() || shapeCount > 1 || flickers > 1 || trails > 1) { return null; }
        return tagged(new FireworkExplosion(FireworkExplosion.Shape.byId(type), colors, IntList.of(), trails > 0, flickers > 0));
    }

    @Nullable private ItemStack fade(CraftingInput input) {
        IntList colors = new IntArrayList();
        FireworkExplosion explosion = null;
        int stars = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack slot = input.getItem(i);
            if (slot.isEmpty()) { continue; }
            FireworkExplosion found = slot.getItem() == result.getItem() ? slot.get(DataComponents.FIREWORK_EXPLOSION) : null;
            if (found != null) {
                stars++;
                explosion = found;
            } else if (slot.getItem() instanceof DyeItem dye) {
                colors.add(dye.getDyeColor().getFireworkColor());
            } else {
                return null;
            }
        }
        if (explosion == null || stars != 1 || colors.isEmpty()) { return null; }
        return tagged(explosion.withFadeColors(colors));
    }

    private ItemStack tagged(FireworkExplosion explosion) {
        ItemStack out = result.copy();
        out.set(DataComponents.FIREWORK_EXPLOSION, explosion);
        return out;
    }

    @Nullable private Shape shapeOf(ItemStack slot) {
        for (Shape shape : shapes) {
            if (shape.ingredient.test(slot)) { return shape; }
        }
        return null;
    }

    public static final class Shape {
        final Ingredient ingredient;
        final String name;
        final int type;

        public Shape(Ingredient ingredient, String name) {
            this.ingredient = ingredient;
            this.name = name;
            this.type = FireworkRockets.shapeType(name);
        }
    }
}
