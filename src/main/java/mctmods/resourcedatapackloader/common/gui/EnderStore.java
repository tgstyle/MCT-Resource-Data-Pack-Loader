package mctmods.resourcedatapackloader.common.gui;

import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.world.SavedData;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;

public final class EnderStore extends WorldSavedData {
    private static final String NAME = "rdpl_ender";
    private static final String STORES = "Stores";
    private final Map<UUID, NonNullList<ItemStack>> stores = new HashMap<>();
    private final Map<UUID, Integer> versions = new HashMap<>();
    private NBTTagCompound saved = new NBTTagCompound();

    public EnderStore(String name) { super(name); }

    @Nullable static EnderStore get(World world) {
        return SavedData.of(world.getMapStorage(), EnderStore.class, NAME, EnderStore::new);
    }

    public static List<ItemStack> stacks(World world, UUID owner) {
        EnderStore store = get(world);
        return store == null ? Collections.emptyList() : store.items(owner);
    }

    public static void touch(World world, UUID owner) {
        EnderStore store = get(world);
        if (store != null) { store.changed(owner); }
    }

    NonNullList<ItemStack> items(UUID owner) {
        return stores.computeIfAbsent(owner, key -> {
            NonNullList<ItemStack> items = NonNullList.withSize(EnderInventory.STORE, ItemStack.EMPTY);
            ItemStackHelper.loadAllItems(saved.getCompoundTag(key.toString()), items);
            return items;
        });
    }

    NonNullList<ItemStack> swept(UUID owner, World world) {
        NonNullList<ItemStack> items = items(owner);
        if (!ContentDisabled.any()) { return items; }
        boolean cleared = false;
        for (int slot = 0; slot < items.size(); slot++) {
            if (!ContentDisabled.disabled(items.get(slot), world)) { continue; }
            items.set(slot, ItemStack.EMPTY);
            cleared = true;
        }
        if (cleared) { changed(owner); }
        return items;
    }

    public static void sweep(EntityPlayer player) {
        EnderStore store = player.world.isRemote ? null : get(player.world);
        if (store != null) { store.swept(player.getUniqueID(), player.world); }
    }

    int version(UUID owner) { return versions.getOrDefault(owner, 0); }

    void changed(UUID owner) {
        versions.merge(owner, 1, Integer::sum);
        markDirty();
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound compound) {
        saved = compound.getCompoundTag(STORES);
        stores.clear();
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound compound) {
        stores.forEach((owner, items) -> saved.setTag(owner.toString(), ItemStackHelper.saveAllItems(new NBTTagCompound(), items, true)));
        compound.setTag(STORES, saved);
        return compound;
    }
}
