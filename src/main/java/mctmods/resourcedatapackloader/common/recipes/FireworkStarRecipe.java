package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.fireworks.FireworkRockets;
import mctmods.resourcedatapackloader.core.util.LineVanilla;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class FireworkStarRecipe extends CustomRecipe {
    final CraftingBookCategory category;
    final Ingredient powder;
    final List<Shape> shapes;
    final Ingredient flicker;
    final Ingredient trail;
    final ItemStackTemplate result;

    public FireworkStarRecipe(CraftingBookCategory category, Ingredient powder, List<Shape> shapes, Ingredient flicker, Ingredient trail, ItemStackTemplate result) {
        this.category = category;
        this.powder = powder;
        this.shapes = shapes;
        this.flicker = flicker;
        this.trail = trail;
        this.result = result;
    }

    @Override public boolean matches(CraftingInput input, Level level) { return craft(input) != null; }

    @Override public ItemStack assemble(CraftingInput input) {
        ItemStack stack = craft(input);
        return stack == null ? ItemStack.EMPTY : stack;
    }

    @Override public CraftingBookCategory category() { return category; }

    @Override public RecipeSerializer<FireworkStarRecipe> getSerializer() { return FireworkRecipeFactories.STAR; }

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
        FireworkExplosion.Shape type = FireworkExplosion.Shape.SMALL_BALL;
        int shapeCount = 0;
        int flickers = 0;
        int trails = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack slot = input.getItem(i);
            if (slot.isEmpty() || powder.test(slot)) { continue; }
            Shape shape = shapeOf(slot);
            DyeColor dye = slot.get(DataComponents.DYE);
            if (shape != null) {
                shapeCount++;
                type = shape.type;
            } else if (flicker.test(slot)) {
                flickers++;
            } else if (trail.test(slot)) {
                trails++;
            } else if (dye != null) {
                colors.add(LineVanilla.fireworkColor(dye));
            } else {
                return null;
            }
        }
        if (colors.isEmpty() || shapeCount > 1 || flickers > 1 || trails > 1) { return null; }
        return tagged(new FireworkExplosion(type, colors, IntList.of(), trails > 0, flickers > 0));
    }

    @Nullable private ItemStack fade(CraftingInput input) {
        IntList colors = new IntArrayList();
        FireworkExplosion explosion = null;
        int stars = 0;
        for (int i = 0; i < input.size(); i++) {
            ItemStack slot = input.getItem(i);
            if (slot.isEmpty()) { continue; }
            FireworkExplosion found = slot.is(result.item()) ? slot.get(DataComponents.FIREWORK_EXPLOSION) : null;
            DyeColor dye = slot.get(DataComponents.DYE);
            if (found != null) {
                stars++;
                explosion = found;
            } else if (dye != null) {
                colors.add(LineVanilla.fireworkColor(dye));
            } else {
                return null;
            }
        }
        if (explosion == null || stars != 1 || colors.isEmpty()) { return null; }
        return tagged(explosion.withFadeColors(colors));
    }

    private ItemStack tagged(FireworkExplosion explosion) {
        ItemStack out = result.create();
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
        final FireworkExplosion.Shape type;

        public Shape(Ingredient ingredient, String name) {
            this.ingredient = ingredient;
            this.name = name;
            this.type = FireworkRockets.shape(name);
        }
    }
}
