package mctmods.resourcedatapackloader.common.gui;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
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
    private final Map<String, NonNullList<ItemStack>> stores = new HashMap<>();
    private final Map<String, Integer> versions = new HashMap<>();
    private NBTTagCompound saved = new NBTTagCompound();

    public EnderStore(String name) { super(name); }

    @Nullable static EnderStore get(World world) {
        return SavedData.of(world.getMapStorage(), EnderStore.class, NAME, EnderStore::new);
    }

    public static String player(UUID id) { return id.toString(); }

    public static String team(String name) { return "team:" + name; }

    public static String placer(UUID id) { return "placer:" + id; }

    public static String keyFor(World world, EnderOwner mode, UUID opener, @Nullable UUID placer) {
        if (mode == EnderOwner.TEAM) {
            String team = Standing.teamOf(world, opener);
            return team.isEmpty() ? player(opener) : team(team);
        }
        if (mode == EnderOwner.PLACER && placer != null) { return placer(placer); }
        return player(opener);
    }

    public static List<ItemStack> stacks(World world, UUID owner) {
        EnderStore store = get(world);
        return store == null ? Collections.emptyList() : store.items(player(owner));
    }

    public static void touch(World world, UUID owner) {
        EnderStore store = get(world);
        if (store != null) { store.changed(player(owner)); }
    }

    NonNullList<ItemStack> items(String key) {
        return stores.computeIfAbsent(key, k -> {
            NonNullList<ItemStack> items = NonNullList.withSize(EnderInventory.STORE, ItemStack.EMPTY);
            ItemStackHelper.loadAllItems(saved.getCompoundTag(k), items);
            return items;
        });
    }

    NonNullList<ItemStack> swept(String key, World world) {
        NonNullList<ItemStack> items = items(key);
        if (!ContentDisabled.any()) { return items; }
        boolean cleared = false;
        for (int slot = 0; slot < items.size(); slot++) {
            if (!ContentDisabled.disabled(items.get(slot), world)) { continue; }
            items.set(slot, ItemStack.EMPTY);
            cleared = true;
        }
        if (cleared) { changed(key); }
        return items;
    }

    public static void sweep(EntityPlayer player) {
        EnderStore store = player.world.isRemote ? null : get(player.world);
        if (store != null) { store.swept(player(player.getUniqueID()), player.world); }
    }

    int version(String key) { return versions.getOrDefault(key, 0); }

    void changed(String key) {
        versions.merge(key, 1, Integer::sum);
        markDirty();
    }

    @Override public void readFromNBT(@Nonnull NBTTagCompound compound) {
        saved = compound.getCompoundTag(STORES);
        stores.clear();
    }

    @Override @Nonnull public NBTTagCompound writeToNBT(@Nonnull NBTTagCompound compound) {
        stores.forEach((key, items) -> saved.setTag(key, ItemStackHelper.saveAllItems(new NBTTagCompound(), items, true)));
        compound.setTag(STORES, saved);
        return compound;
    }
}
