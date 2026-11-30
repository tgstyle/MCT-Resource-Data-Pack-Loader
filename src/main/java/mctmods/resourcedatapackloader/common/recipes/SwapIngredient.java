package mctmods.resourcedatapackloader.common.recipes;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.Arrays;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.util.RecipeItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraftforge.oredict.OreIngredient;

final class SwapIngredient extends Ingredient {
    private final Ingredient kept;
    private final Ingredient target;
    private final ItemStack tagged;
    private final boolean mixed;

    SwapIngredient(ItemStack[] kept, ItemStack tagged, @Nullable String ore) {
        super(0);
        this.kept = Ingredient.fromStacks(kept);
        this.tagged = tagged;
        mixed = kept.length > 0;
        target = ore == null ? Ingredient.fromStacks(tagged) : new OreIngredient(ore);
    }

    @Override public boolean apply(@Nullable ItemStack stack) {
        if (stack == null || stack.isEmpty()) { return false; }
        if (mixed && kept.apply(stack)) { return true; }
        if (!target.apply(stack)) { return false; }
        NBTTagCompound wanted = tagged.isEmpty() ? null : tagged.getTagCompound();
        if (wanted == null) { return true; }
        NBTTagCompound held = stack.getTagCompound();
        return held != null && NBTUtil.areNBTEquals(wanted, held, true);
    }

    @Override @Nonnull public ItemStack[] getMatchingStacks() {
        ItemStack[] wanted = target.getMatchingStacks();
        if (!mixed) { return wanted; }
        ItemStack[] held = kept.getMatchingStacks();
        ItemStack[] all = Arrays.copyOf(held, held.length + wanted.length);
        System.arraycopy(wanted, 0, all, held.length, wanted.length);
        return all;
    }

    @Override @Nonnull public IntList getValidItemStacksPacked() {
        IntList packed = new IntArrayList();
        for (ItemStack stack : getMatchingStacks()) { packed.add(RecipeItemHelper.pack(stack)); }
        packed.sort(null);
        return packed;
    }

    @Override public boolean isSimple() { return tagged.isEmpty() && target.isSimple() && (!mixed || kept.isSimple()); }
}
