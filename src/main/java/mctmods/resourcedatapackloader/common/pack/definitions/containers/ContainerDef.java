package mctmods.resourcedatapackloader.common.pack.definitions.containers;

import mctmods.resourcedatapackloader.common.util.ItemSelection;

import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public record ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture,
                           @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation, EnderOwner enderOwner,
                           boolean contentsLine, int uses, boolean breaks, @Nullable ItemSelection blacklist, ContainerCarryDef carry, boolean facing, boolean tooltip, String curioSlot) {
    public static final int MOST_ROWS = 9;
    public static final int MOST_COLUMNS = 12;
    public static final String ANY_SLOT = "curio";
    public static final String RING_SLOT = "ring";

    public static ContainerDef plain(int rows) { return new ContainerDef(rows, 9, "", false, false, null, null, 0, 0, false); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, false, false); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, false, 0, false, null, ContainerCarryDef.NONE); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation, boolean contentsLine, int uses, boolean breaks, @Nullable ItemSelection blacklist, ContainerCarryDef carry) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, EnderOwner.PLAYER, contentsLine, uses, breaks, blacklist, carry, false, false, ""); }

    public int size() { return rows * columns; }

    public boolean drawn() { return chestModel || shulkerModel; }

    public boolean allows(ItemStack stack) { return blacklist == null || !blacklist.matches(stack); }

    public ContainerDef sized(int rows, int columns) { return new ContainerDef(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, enderOwner, contentsLine, uses, breaks, blacklist, carry, facing, tooltip, curioSlot); }

    public ContainerDef slotted(String slot) { return new ContainerDef(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, enderOwner, contentsLine, uses, breaks, blacklist, carry, facing, tooltip, slot); }
}
