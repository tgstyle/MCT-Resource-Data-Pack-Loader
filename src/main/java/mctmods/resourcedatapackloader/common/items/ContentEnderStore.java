package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.EnderOwner;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.world.SavedTypes;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;

public final class ContentEnderStore extends SavedData {
    private static final String NAME = "rdpl_ender";
    private static final String STORES = "Stores";
    private static final SavedDataType<ContentEnderStore> TYPE = SavedTypes.of(NAME, ContentEnderStore::new, ContentEnderStore::read, ContentEnderStore::write);
    private final Map<String, NonNullList<ItemStack>> stores = new HashMap<>();
    private final Map<String, Integer> versions = new HashMap<>();
    private CompoundTag saved = new CompoundTag();
    @Nullable private HolderLookup.Provider registries;

    static ContentEnderStore get(MinecraftServer server) {
        ContentEnderStore data = server.overworld().getDataStorage().computeIfAbsent(TYPE);
        data.registries = server.registryAccess();
        return data;
    }

    private static ContentEnderStore read(CompoundTag tag) {
        ContentEnderStore data = new ContentEnderStore();
        data.saved = tag.getCompoundOrEmpty(STORES).copy();
        return data;
    }

    private static String player(UUID id) { return id.toString(); }

    public static String keyFor(Level level, EnderOwner mode, UUID opener, @Nullable UUID placer) {
        if (mode == EnderOwner.TEAM) {
            String team = Standing.teamOf(level, opener);
            return team.isEmpty() ? player(opener) : "team:" + team;
        }
        if (mode == EnderOwner.PLACER && placer != null) { return "placer:" + placer; }
        return player(opener);
    }

    NonNullList<ItemStack> items(String owner) {
        return stores.computeIfAbsent(owner, key -> {
            NonNullList<ItemStack> items = NonNullList.withSize(ContentEnderInventory.STORE, ItemStack.EMPTY);
            ContainerHelper.loadAllItems(TagValueInput.create(ProblemReporter.DISCARDING, Objects.requireNonNull(registries), saved.getCompoundOrEmpty(key)), items);
            return items;
        });
    }

    NonNullList<ItemStack> swept(String owner) {
        NonNullList<ItemStack> items = items(owner);
        if (ContentDisabled.none()) { return items; }
        boolean cleared = false;
        for (int slot = 0; slot < items.size(); slot++) {
            if (!ContentDisabled.disabled(items.get(slot))) { continue; }
            items.set(slot, ItemStack.EMPTY);
            cleared = true;
        }
        if (cleared) { changed(owner); }
        return items;
    }

    public static void sweep(ServerPlayer player) { get(player.level().getServer()).swept(player(player.getUUID())); }

    public static List<ItemStack> stacks(Level level, UUID owner) {
        MinecraftServer server = level.getServer();
        return server == null ? Collections.emptyList() : get(server).swept(player(owner));
    }

    public static void touch(Level level, UUID owner) {
        MinecraftServer server = level.getServer();
        if (server != null) { get(server).changed(player(owner)); }
    }

    int version(String owner) { return versions.getOrDefault(owner, 0); }

    void changed(String owner) {
        versions.merge(owner, 1, Integer::sum);
        setDirty();
    }

    private CompoundTag write() {
        if (registries != null) {
            stores.forEach((owner, items) -> {
                TagValueOutput held = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, Objects.requireNonNull(registries));
                ContainerHelper.saveAllItems(held, items, true);
                saved.put(owner, held.buildResult());
            });
        }
        CompoundTag tag = new CompoundTag();
        tag.put(STORES, saved.copy());
        return tag;
    }
}
