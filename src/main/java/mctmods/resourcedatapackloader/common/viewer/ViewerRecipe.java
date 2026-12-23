package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;

public final class ViewerRecipe {
    public static final long BUCKET = 1000;
    public static final int SLOTS = 9;
    public static final int WIDTH = 144;
    public static final int HEIGHT = 74;
    public static final int ARROW_X = 60;
    public static final int ARROW_Y = 28;
    public static final int CATALYST_X = 64;
    public static final int CATALYST_Y = 1;
    public static final int TEXT_TOP = 58;
    public static final int TEXT_COLOR = 0xFF808080;
    private static final int SLOT = 18;
    private static final int COLUMNS = 3;
    private static final int OUTPUT_X = 90;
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
        if (!stack.isEmpty()) { input(List.of(stack)); }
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

    public ViewerRecipe outputBlock(BlockState state, @Nullable Fluid fluid) {
        if (fluid != null) { outputFluid = fluid; }
        else { output(new ItemStack(state.getBlock().asItem())); }
        return this;
    }

    public static ViewerRecipe ofBlock(Block block, BlockState becomes) {
        ViewerRecipe view = new ViewerRecipe();
        view.catalystFluid = FluidTouch.fluidOf(block);
        if (view.catalystFluid == null) { view.input(new ItemStack(block.asItem())); }
        return view.outputBlock(becomes, FluidTouch.fluidOf(becomes.getBlock()));
    }

    public static ViewerRecipe ofItem(ItemStack input, ItemStack becomes) { return new ViewerRecipe().input(input).output(becomes); }

    public boolean empty() { return inputs.isEmpty() && catalystFluid == null || outputs.isEmpty() && outputFluid == null; }

    public static int inputX(int index) { return 1 + index % COLUMNS * SLOT; }

    public static int outputX(int index) { return OUTPUT_X + inputX(index); }

    public static int slotY(int index) { return 1 + index / COLUMNS * SLOT; }

    public int outputFluidSlot() { return Math.min(outputs.size(), SLOTS - 1); }

    public Component line() {
        List<Component> parts = new ArrayList<>();
        if (!text.isEmpty()) { parts.add(Component.translatable(text)); }
        if (chance < 1.0F) { parts.add(Component.translatable("rdpl.jei.world.chance", Math.round(chance * 100.0F))); }
        if (ticks > 0) { parts.add(Component.translatable("rdpl.jei.world.ticks", ticks)); }
        if (maxPerPush > 0) { parts.add(Component.translatable("rdpl.jei.world.max_per_push", maxPerPush)); }
        if (minHarvest != Integer.MIN_VALUE) { parts.add(Component.translatable("rdpl.jei.world.harvest", minHarvest)); }
        if (conditional) { parts.add(Component.translatable("rdpl.jei.world.conditional")); }
        return ComponentUtils.formatList(parts, Component.literal(", "));
    }
}
