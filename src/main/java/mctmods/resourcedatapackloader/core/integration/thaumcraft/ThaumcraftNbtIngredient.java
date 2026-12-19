package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraftforge.oredict.OreDictionary;

final class ThaumcraftNbtIngredient extends Ingredient {
    private final ItemStack wanted;
    private final NBTTagCompound required;

    ThaumcraftNbtIngredient(ItemStack wanted, NBTTagCompound required) {
        super(tagged(wanted, required));
        this.wanted = wanted.copy();
        this.required = required.copy();
    }

    private static ItemStack tagged(ItemStack stack, NBTTagCompound required) {
        ItemStack copy = stack.copy();
        copy.setTagCompound(required.copy());
        return copy;
    }

    @Override public boolean apply(@Nullable ItemStack other) {
        if (other == null || other.isEmpty() || other.getItem() != wanted.getItem()) { return false; }
        if (wanted.getMetadata() != OreDictionary.WILDCARD_VALUE && wanted.getMetadata() != other.getMetadata()) { return false; }
        NBTTagCompound held = other.getTagCompound();
        return NBTUtil.areNBTEquals(required, held == null ? new NBTTagCompound() : held, true);
    }

    @Override public boolean isSimple() { return false; }
}
