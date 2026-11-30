package mctmods.resourcedatapackloader.common.recipes;

import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import mctmods.resourcedatapackloader.common.fireworks.FireworkRockets;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.oredict.DyeUtils;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class FireworkStarRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe {
    private final Ingredient powder;
    private final List<Shape> shapes;
    private final Ingredient flicker;
    private final Ingredient trail;
    private final ItemStack result;

    public FireworkStarRecipe(Ingredient powder, List<Shape> shapes, Ingredient flicker, Ingredient trail, ItemStack result) {
        this.powder = powder;
        this.shapes = shapes;
        this.flicker = flicker;
        this.trail = trail;
        this.result = result;
    }

    @Override
    public boolean matches(@Nonnull InventoryCrafting inv, @Nonnull World world) {
        return craft(inv) != null;
    }

    @Override
    @Nonnull public ItemStack getCraftingResult(@Nonnull InventoryCrafting inv) {
        ItemStack stack = craft(inv);
        return stack == null ? ItemStack.EMPTY : stack;
    }

    @Override
    @Nonnull public ItemStack getRecipeOutput() {
        return result;
    }

    @Override
    @Nonnull public NonNullList<ItemStack> getRemainingItems(@Nonnull InventoryCrafting inv) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(inv.getSizeInventory(), ItemStack.EMPTY);
        for (int i = 0; i < remaining.size(); i++) {
            remaining.set(i, ForgeHooks.getContainerItem(inv.getStackInSlot(i)));
        }
        return remaining;
    }

    @Override
    public boolean isDynamic() {
        return true;
    }

    @Override
    public boolean canFit(int width, int height) {
        return width * height >= 1;
    }

    @Nullable private ItemStack craft(InventoryCrafting inv) {
        int powders = 0;
        for (int i = 0; i < inv.getSizeInventory(); i++) {
            ItemStack slot = inv.getStackInSlot(i);
            if (!slot.isEmpty() && powder.apply(slot)) { powders++; }
        }
        if (powders == 0) { return fade(inv); }
        if (powders != 1) { return null; }
        return create(inv);
    }

    @Nullable private ItemStack create(InventoryCrafting inv) {
        List<Integer> colors = new ArrayList<>();
        int type = 0;
        int shapeCount = 0;
        int flickers = 0;
        int trails = 0;
        for (int i = 0; i < inv.getSizeInventory(); i++) {
            ItemStack slot = inv.getStackInSlot(i);
            if (slot.isEmpty() || powder.apply(slot)) { continue; }
            Shape shape = shapeOf(slot);
            if (shape != null) {
                shapeCount++;
                type = shape.type;
            } else if (flicker.apply(slot)) {
                flickers++;
            } else if (trail.apply(slot)) {
                trails++;
            } else if (DyeUtils.isDye(slot)) {
                colors.add(ItemDye.DYE_COLORS[DyeUtils.rawDyeDamageFromStack(slot) & 15]);
            } else {
                return null;
            }
        }
        if (colors.isEmpty() || shapeCount > 1 || flickers > 1 || trails > 1) { return null; }
        NBTTagCompound explosion = new NBTTagCompound();
        explosion.setIntArray("Colors", Ints.toArray(colors));
        explosion.setByte("Type", (byte) type);
        if (flickers > 0) { explosion.setBoolean("Flicker", true); }
        if (trails > 0) { explosion.setBoolean("Trail", true); }
        NBTTagCompound root = new NBTTagCompound();
        root.setTag("Explosion", explosion);
        ItemStack out = result.copy();
        out.setTagCompound(root);
        return out;
    }

    @Nullable private ItemStack fade(InventoryCrafting inv) {
        List<Integer> colors = new ArrayList<>();
        NBTTagCompound explosion = null;
        int stars = 0;
        for (int i = 0; i < inv.getSizeInventory(); i++) {
            ItemStack slot = inv.getStackInSlot(i);
            if (slot.isEmpty()) { continue; }
            NBTTagCompound found = slot.getItem() == result.getItem() ? slot.getSubCompound("Explosion") : null;
            if (found != null) {
                stars++;
                explosion = found.copy();
            } else if (DyeUtils.isDye(slot)) {
                colors.add(ItemDye.DYE_COLORS[DyeUtils.rawDyeDamageFromStack(slot) & 15]);
            } else {
                return null;
            }
        }
        if (explosion == null || stars != 1 || colors.isEmpty()) { return null; }
        explosion.setIntArray("FadeColors", Ints.toArray(colors));
        NBTTagCompound root = new NBTTagCompound();
        root.setTag("Explosion", explosion);
        ItemStack out = result.copy();
        out.setTagCompound(root);
        return out;
    }

    @Nullable private Shape shapeOf(ItemStack slot) {
        for (Shape shape : shapes) {
            if (shape.ingredient.apply(slot)) { return shape; }
        }
        return null;
    }

    public static final class Shape {
        final Ingredient ingredient;
        final int type;

        public Shape(Ingredient ingredient, String shape) {
            this.ingredient = ingredient;
            this.type = FireworkRockets.shapeType(shape);
        }
    }
}
