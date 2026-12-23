package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.oredict.OreDictionary;

public final class ViewerRecipe {
    public static final int SLOTS = 9;
    public final List<List<ItemStack>> inputs = new ArrayList<>();
    public final List<ItemStack> outputs = new ArrayList<>();
    @Nullable public Fluid catalystFluid;
    @Nullable public Fluid outputFluid;
    public float chance = 1.0F;
    public int ticks;
    public int maxPerPush;
    public int minHarvest = Integer.MIN_VALUE;
    public boolean conditional;
    public String text = "";

    public ViewerRecipe input(ItemStack stack) {
        if (!stack.isEmpty() && inputs.size() < SLOTS) { inputs.add(Collections.singletonList(stack)); }
        return this;
    }

    public ViewerRecipe input(List<ItemStack> stacks) {
        if (!stacks.isEmpty() && inputs.size() < SLOTS) { inputs.add(stacks); }
        return this;
    }

    public ViewerRecipe output(ItemStack stack) {
        if (!stack.isEmpty() && outputs.size() < SLOTS) { outputs.add(stack); }
        return this;
    }

    public ViewerRecipe outputBlock(IBlockState state, @Nullable Fluid fluid) {
        if (fluid != null) { outputFluid = fluid; }
        else { output(blockStack(state)); }
        return this;
    }

    public ViewerRecipe inputBlock(Block block, @Nullable IBlockState state, @Nullable Fluid fluid) {
        if (fluid != null) { catalystFluid = fluid; }
        else if (state != null) { input(blockStack(state)); }
        else { input(wholeStack(block)); }
        return this;
    }

    public static ViewerRecipe ofBlock(Block block, @Nullable IBlockState state, IBlockState becomes) {
        ViewerRecipe view = new ViewerRecipe().inputBlock(block, state, FluidTouch.fluidOf(block));
        return view.outputBlock(becomes, FluidTouch.fluidOf(becomes.getBlock()));
    }

    public static ViewerRecipe ofItem(ItemStack input, ItemStack becomes) { return new ViewerRecipe().input(input).output(becomes); }

    public boolean empty() { return inputs.isEmpty() && catalystFluid == null || outputs.isEmpty() && outputFluid == null; }

    public static ItemStack blockStack(IBlockState state) {
        Block block = state.getBlock();
        return new ItemStack(Item.getItemFromBlock(block), 1, block.damageDropped(state));
    }

    private static ItemStack wholeStack(Block block) { return new ItemStack(Item.getItemFromBlock(block), 1, OreDictionary.WILDCARD_VALUE); }
}
