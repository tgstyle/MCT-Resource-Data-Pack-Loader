package mctmods.resourcedatapackloader.common.pack.definitions.containers;

import mctmods.resourcedatapackloader.common.util.ItemSelection;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;

public final class ContainerDef {
    public static final int MOST_ROWS = 9;
    public static final int MOST_COLUMNS = 12;
    public final int rows;
    public final int columns;
    public final String lootTable;
    public final boolean chestModel;
    public final boolean shulkerModel;
    @Nullable public final ResourceLocation modelTexture;
    @Nullable public final ResourceLocation guiTexture;
    public final int guiWidth;
    public final int guiHeight;
    public final boolean keepContents;
    public final boolean ender;
    public final boolean enderAutomation;
    public final EnderOwner enderOwner;
    public final boolean contentsLine;
    public final int uses;
    public final boolean breaks;
    @Nullable private final List<String> denied;
    @Nullable private final ResourceLocation owner;
    public final ContainerCarryDef carry;
    public final boolean facing;
    public final boolean tooltip;
    public final String bauble;
    @Nullable private ItemSelection blacklist;

    public static ContainerDef plain(int rows) { return new ContainerDef(rows, 9, "", false, false, null, null, 0, 0, false); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, false, false); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, false, 0, false, null, null, ContainerCarryDef.NONE); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation, boolean contentsLine, int uses, boolean breaks, @Nullable List<String> denied, @Nullable ResourceLocation owner, ContainerCarryDef carry) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, contentsLine, uses, breaks, denied, owner, carry, false, EnderOwner.PLAYER); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation, boolean contentsLine, int uses, boolean breaks, @Nullable List<String> denied, @Nullable ResourceLocation owner, ContainerCarryDef carry, boolean facing, EnderOwner enderOwner) { this(rows, columns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, contentsLine, uses, breaks, denied, owner, carry, facing, enderOwner, false, ""); }

    public ContainerDef(int rows, int columns, String lootTable, boolean chestModel, boolean shulkerModel, @Nullable ResourceLocation modelTexture, @Nullable ResourceLocation guiTexture, int guiWidth, int guiHeight, boolean keepContents, boolean ender, boolean enderAutomation, boolean contentsLine, int uses, boolean breaks, @Nullable List<String> denied, @Nullable ResourceLocation owner, ContainerCarryDef carry, boolean facing, EnderOwner enderOwner, boolean tooltip, String bauble) {
        this.bauble = bauble;
        this.tooltip = tooltip;
        this.facing = facing;
        this.enderOwner = enderOwner;
        this.contentsLine = contentsLine;
        this.rows = rows;
        this.columns = columns;
        this.lootTable = lootTable;
        this.chestModel = chestModel;
        this.shulkerModel = shulkerModel;
        this.modelTexture = modelTexture;
        this.guiTexture = guiTexture;
        this.guiWidth = guiWidth;
        this.guiHeight = guiHeight;
        this.keepContents = keepContents;
        this.ender = ender;
        this.enderAutomation = enderAutomation;
        this.uses = uses;
        this.breaks = breaks;
        this.denied = denied;
        this.owner = owner;
        this.carry = carry;
    }

    public ContainerDef sized(int newRows, int newColumns) { return rows == newRows && columns == newColumns ? this : new ContainerDef(newRows, newColumns, lootTable, chestModel, shulkerModel, modelTexture, guiTexture, guiWidth, guiHeight, keepContents, ender, enderAutomation, contentsLine, uses, breaks, denied, owner, carry, facing, enderOwner, tooltip, bauble); }

    public int size() { return rows * columns; }

    public boolean drawn() { return chestModel || shulkerModel; }

    public boolean allows(ItemStack stack) {
        if (denied == null) { return true; }
        if (blacklist == null) { blacklist = ItemSelection.fromText("Container blacklist", owner, denied); }
        return !blacklist.matches(stack);
    }
}
