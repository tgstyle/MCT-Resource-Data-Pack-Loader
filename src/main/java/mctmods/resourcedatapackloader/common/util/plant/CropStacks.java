package mctmods.resourcedatapackloader.common.util.plant;

import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;

import java.util.Random;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public final class CropStacks {
    private ItemStack seed = new ItemStack(Items.WHEAT_SEEDS);
    private ItemStack crop = new ItemStack(Items.WHEAT);

    public void resolve(ItemStack seedStack, ItemStack cropStack) {
        if (!seedStack.isEmpty()) { this.seed = seedStack.copy(); }
        if (!cropStack.isEmpty()) { this.crop = cropStack.copy(); }
    }

    public ItemStack seed() { return seed.copy(); }

    public void addCrop(NonNullList<ItemStack> drops, AmountDef count, Random rand) {
        int picked = count.pick(rand);
        if (picked <= 0) { return; }
        ItemStack stack = crop.copy();
        stack.setCount(picked);
        drops.add(stack);
    }

    public Item seedItem() { return seed.getItem(); }

    public Item cropItem() { return crop.getItem(); }
}
