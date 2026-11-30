package mctmods.resourcedatapackloader.common.gui;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.common.util.Constants;

public class PouchInventory extends StackListInventory {
    public static final String HELD = "RdplHeld";
    private final ItemStack pouch;
    private final String named;

    public PouchInventory(ItemStack pouch, ContainerDef def, String named) {
        super(NonNullList.withSize(def.size(), ItemStack.EMPTY), def);
        this.pouch = pouch;
        this.named = named;
        load(pouch, items);
    }

    public static void load(ItemStack stack, NonNullList<ItemStack> items) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.hasKey(HELD)) { ItemStackHelper.loadAllItems(tag.getCompoundTag(HELD), items); }
    }

    public static List<ItemStack> held(ItemStack stack) {
        List<ItemStack> held = new ArrayList<>();
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null || !tag.hasKey(HELD)) { return held; }
        NBTTagList items = tag.getCompoundTag(HELD).getTagList("Items", Constants.NBT.TAG_COMPOUND);
        for (int index = 0; index < items.tagCount(); index++) { held.add(new ItemStack(items.getCompoundTagAt(index))); }
        return held;
    }

    public static void store(ItemStack stack, NonNullList<ItemStack> items) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) {
            tag = new NBTTagCompound();
            stack.setTagCompound(tag);
        }
        NBTTagCompound held = new NBTTagCompound();
        ItemStackHelper.saveAllItems(held, items, true);
        keepBeyond(tag.getCompoundTag(HELD), held, items.size());
        tag.setTag(HELD, held);
    }

    private static void keepBeyond(NBTTagCompound saved, NBTTagCompound held, int size) {
        NBTTagList old = saved.getTagList("Items", Constants.NBT.TAG_COMPOUND);
        NBTTagList now = held.getTagList("Items", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < old.tagCount(); i++) {
            NBTTagCompound entry = old.getCompoundTagAt(i);
            if (entry.getByte("Slot") >= size) { now.appendTag(entry.copy()); }
        }
    }

    public void save() { store(pouch, items); }

    public ItemStack pouch() { return pouch; }

    @Override public int getSizeInventory() { return items.size(); }

    @Override @Nonnull public ItemStack removeStackFromSlot(int slot) { return ItemStackHelper.getAndRemove(items, slot); }

    @Override public void clear() { items.clear(); }

    @Override public void markDirty() { save(); }

    @Override public boolean isUsableByPlayer(@Nonnull EntityPlayer player) { return true; }

    @Override public void openInventory(@Nonnull EntityPlayer player) {}

    @Override public void closeInventory(@Nonnull EntityPlayer player) { save(); }

    @Override @Nonnull public String getName() { return named; }

    @Override public boolean hasCustomName() { return pouch.hasDisplayName(); }

    public static ITextComponent title(ItemStack pouch, String named) { return pouch.hasDisplayName() ? new TextComponentString(pouch.getDisplayName()) : new TextComponentTranslation(named); }

    @Override @Nonnull public ITextComponent getDisplayName() { return title(pouch, named); }
}
