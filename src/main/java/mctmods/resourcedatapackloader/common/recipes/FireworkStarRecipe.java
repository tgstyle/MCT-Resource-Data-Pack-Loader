package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.fireworks.FireworkRockets;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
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

    public FireworkStarRecipe(ResourceLocation id, CraftingBookCategory category, Ingredient powder, List<Shape> shapes, Ingredient flicker, Ingredient trail, ItemStack result) {
        super(id, category);
        this.powder = powder;
        this.shapes = shapes;
        this.flicker = flicker;
        this.trail = trail;
        this.result = result;
    }

    @Override public boolean matches(@Nonnull CraftingContainer container, @Nonnull Level level) { return craft(container) != null; }

    @Override @Nonnull public ItemStack assemble(@Nonnull CraftingContainer container, @Nonnull RegistryAccess access) {
        ItemStack stack = craft(container);
        return stack == null ? ItemStack.EMPTY : stack;
    }

    @Override @Nonnull public ItemStack getResultItem(@Nonnull RegistryAccess access) { return result; }

    @Override public boolean canCraftInDimensions(int width, int height) { return width * height >= 1; }

    @Override @Nonnull public RecipeSerializer<?> getSerializer() { return FireworkRecipeFactories.STAR; }

    @Nullable private ItemStack craft(CraftingContainer container) {
        int powders = 0;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack slot = container.getItem(i);
            if (!slot.isEmpty() && powder.test(slot)) { powders++; }
        }
        if (powders == 0) { return fade(container); }
        if (powders != 1) { return null; }
        return create(container);
    }

    @Nullable private ItemStack create(CraftingContainer container) {
        List<Integer> colors = new ArrayList<>();
        int type = 0;
        int shapeCount = 0;
        int flickers = 0;
        int trails = 0;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack slot = container.getItem(i);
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
        CompoundTag explosion = new CompoundTag();
        explosion.putIntArray("Colors", colors);
        explosion.putByte("Type", (byte) type);
        if (flickers > 0) { explosion.putBoolean("Flicker", true); }
        if (trails > 0) { explosion.putBoolean("Trail", true); }
        return tagged(explosion);
    }

    @Nullable private ItemStack fade(CraftingContainer container) {
        List<Integer> colors = new ArrayList<>();
        CompoundTag explosion = null;
        int stars = 0;
        for (int i = 0; i < container.getContainerSize(); i++) {
            ItemStack slot = container.getItem(i);
            if (slot.isEmpty()) { continue; }
            CompoundTag found = slot.getItem() == result.getItem() ? slot.getTagElement("Explosion") : null;
            if (found != null) {
                stars++;
                explosion = found.copy();
            } else if (slot.getItem() instanceof DyeItem dye) {
                colors.add(dye.getDyeColor().getFireworkColor());
            } else {
                return null;
            }
        }
        if (explosion == null || stars != 1 || colors.isEmpty()) { return null; }
        explosion.putIntArray("FadeColors", colors);
        return tagged(explosion);
    }

    private ItemStack tagged(CompoundTag explosion) {
        CompoundTag root = new CompoundTag();
        root.put("Explosion", explosion);
        ItemStack out = result.copy();
        out.setTag(root);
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
