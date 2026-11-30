package mctmods.resourcedatapackloader.common.recipes;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class FireworkRocketRecipe extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe {
    private final Ingredient paper;
    private final Ingredient powder;
    private final Ingredient star;
    private final ItemStack result;
    private final int maxPowder;

    public FireworkRocketRecipe(Ingredient paper, Ingredient powder, Ingredient star, ItemStack result, int maxPowder) {
        this.paper = paper;
        this.powder = powder;
        this.star = star;
        this.result = result;
        this.maxPowder = maxPowder;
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
        int papers = 0;
        int powders = 0;
        boolean stars = false;
        NBTTagList explosions = new NBTTagList();
        for (int i = 0; i < inv.getSizeInventory(); i++) {
            ItemStack slot = inv.getStackInSlot(i);
            if (slot.isEmpty()) { continue; }
            if (paper.apply(slot)) {
                papers++;
            } else if (powder.apply(slot)) {
                powders++;
            } else if (star.apply(slot)) {
                stars = true;
                NBTTagCompound found = slot.getSubCompound("Explosion");
                if (found != null) {
                    explosions.appendTag(found.copy());
                }
            } else {
                return null;
            }
        }
        if (papers != 1 || powders < 1 || powders > maxPowder) { return null; }
        NBTTagCompound fireworks = new NBTTagCompound();
        if (stars) { fireworks.setTag("Explosions", explosions); }
        fireworks.setByte("Flight", (byte) powders);
        NBTTagCompound root = new NBTTagCompound();
        root.setTag("Fireworks", fireworks);
        ItemStack out = result.copy();
        out.setTagCompound(root);
        return out;
    }
}
