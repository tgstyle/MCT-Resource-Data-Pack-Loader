package mctmods.resourcedatapackloader.common.soulbound;

import mctmods.resourcedatapackloader.common.loot.PlayerLoot;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class SoulboundDeath {
    private static final String STASH = "rdpl_soulbound";
    private static final int BAUBLES = 1000;
    private static final String SLOT = "Slot";
    private static final String STACK = "Stack";
    private static final Map<UUID, List<Held>> RECORDS = new HashMap<>();

    private SoulboundDeath() {}

    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        player.getPersistentData().remove(STASH);
        RECORDS.remove(player.getUUID());
        if (PlayerLoot.keeping(player)) { return; }
        HolderLookup.Provider access = player.registryAccess();
        ListTag stash = new ListTag();
        List<Held> recorded = new ArrayList<>();
        for (int slot : slotsOf(player)) {
            ItemStack stack = stackAt(player, slot);
            List<SoulboundMark> marks = marksAt(player, slot, stack);
            if (marks.isEmpty()) { continue; }
            if (graveOnly(marks) && !ContentSoulbound.vanishing(stack)) {
                recorded.add(new Held(slot, stack.copy()));
                continue;
            }
            clear(player, slot);
            stash.add(entry(access, slot, stack));
        }
        if (!stash.isEmpty()) { player.getPersistentData().put(STASH, stash); }
        if (!recorded.isEmpty()) { RECORDS.put(player.getUUID(), recorded); }
    }

    public static void onDeathCanceled(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        if (event.isCanceled()) {
            RECORDS.remove(player.getUUID());
            restore(player, player);
        }
        else if (PlayerLoot.keeping(player)) { rollKept(player); }
        else { rollStashed(player); }
    }

    private static void rollKept(ServerPlayer player) {
        HolderLookup.Provider access = player.registryAccess();
        for (int slot : slotsOf(player)) {
            ItemStack stack = stackAt(player, slot);
            ContentSoulbound.roll(access, marksAt(player, slot, stack), mark -> mark.rollOnKeepInventory, stack, player.getRandom());
        }
    }

    private static void rollStashed(ServerPlayer player) {
        HolderLookup.Provider access = player.registryAccess();
        ListTag stash = stash(player);
        ListTag kept = new ListTag();
        for (int at = 0; at < stash.size(); at++) {
            CompoundTag saved = stash.getCompoundOrEmpty(at);
            ItemStack stack = stack(access, saved);
            if (stack.isEmpty()) {
                kept.add(saved);
                continue;
            }
            int slot = saved.getIntOr(SLOT, -1);
            ContentSoulbound.roll(access, marksAt(player, slot, stack), mark -> mark.loseFirst, stack, player.getRandom());
            List<SoulboundMark> marks = marksAt(player, slot, stack);
            if (marks.isEmpty()) {
                give(player, slot, stack);
                continue;
            }
            ContentSoulbound.roll(access, marks, mark -> !mark.loseFirst, stack, player.getRandom());
            kept.add(entry(access, slot, stack));
        }
        if (!kept.isEmpty()) { player.getPersistentData().put(STASH, kept); }
        else { player.getPersistentData().remove(STASH); }
    }

    public static void onDrops(LivingDropsEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        List<Held> recorded = RECORDS.remove(player.getUUID());
        if (recorded == null || event.isCanceled()) { return; }
        HolderLookup.Provider access = player.registryAccess();
        ListTag stash = stash(player);
        Iterator<ItemEntity> drops = event.getDrops().iterator();
        while (drops.hasNext()) {
            ItemEntity drop = drops.next();
            ItemStack stack = drop.getItem();
            Held held = take(recorded, stack);
            if (held == null || drop.isRemoved()) { continue; }
            List<SoulboundMark> marks = marksAt(player, held.slot, stack);
            ContentSoulbound.roll(access, marks, mark -> mark.loseFirst, stack, player.getRandom());
            marks = marksAt(player, held.slot, stack);
            if (marks.isEmpty()) { continue; }
            drops.remove();
            ContentSoulbound.roll(access, marks, mark -> !mark.loseFirst, stack, player.getRandom());
            stash.add(entry(access, held.slot, stack));
        }
        if (!stash.isEmpty()) { player.getPersistentData().put(STASH, stash); }
    }

    public static void onClone(PlayerEvent.Clone event) {
        if (event.isWasDeath() && !event.getEntity().level().isClientSide()) { restore(event.getOriginal(), event.getEntity()); }
    }

    private static boolean graveOnly(List<SoulboundMark> marks) {
        for (SoulboundMark mark : marks) {
            if (!mark.grave) { return false; }
        }
        return true;
    }

    @Nullable private static Held take(List<Held> recorded, ItemStack stack) {
        for (Iterator<Held> held = recorded.iterator(); held.hasNext(); ) {
            Held next = held.next();
            if (ItemStack.matches(next.stack, stack)) {
                held.remove();
                return next;
            }
        }
        return null;
    }

    private static CompoundTag entry(HolderLookup.Provider access, int slot, ItemStack stack) {
        CompoundTag entry = new CompoundTag();
        entry.putInt(SLOT, slot);
        entry.store(STACK, ItemStack.OPTIONAL_CODEC, access.createSerializationContext(NbtOps.INSTANCE), stack);
        return entry;
    }

    private static ItemStack stack(HolderLookup.Provider access, CompoundTag entry) { return entry.read(STACK, ItemStack.OPTIONAL_CODEC, access.createSerializationContext(NbtOps.INSTANCE)).orElse(ItemStack.EMPTY); }

    private static ListTag stash(Player player) { return player.getPersistentData().getListOrEmpty(STASH); }

    private static ItemStack loaded(HolderLookup.Provider access, CompoundTag entry, Player player) {
        ItemStack stack = stack(access, entry);
        if (stack.isEmpty()) { ContentLog.LOGGER.error("A soulbound stack of {} no longer loads, skipping it", player.getName().getString()); }
        return stack;
    }

    private static void restore(Player from, Player to) {
        HolderLookup.Provider access = to.registryAccess();
        ListTag stash = stash(from);
        for (int at = 0; at < stash.size(); at++) {
            CompoundTag entry = stash.getCompoundOrEmpty(at);
            ItemStack stack = loaded(access, entry, to);
            if (stack.isEmpty()) { continue; }
            ItemStack kept = stack.copy();
            give(to, entry.getIntOr(SLOT, -1), stack);
            ScriptTriggers.soulboundKept(to, stack.isEmpty() ? kept : stack, entry.getIntOr(SLOT, -1));
        }
        from.getPersistentData().remove(STASH);
        to.getPersistentData().remove(STASH);
    }

    private static List<Integer> slotsOf(Player player) {
        List<Integer> slots = new ArrayList<>();
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) { slots.add(slot); }
        ContentCurios.Worn curios = ContentCurios.equipped(player);
        if (curios != null) {
            for (int slot = 0; slot < curios.size(); slot++) { slots.add(BAUBLES + slot); }
        }
        return slots;
    }

    private static ItemStack stackAt(Player player, int slot) {
        if (slot < BAUBLES) { return player.getInventory().getItem(slot); }
        ContentCurios.Worn curios = ContentCurios.equipped(player);
        return curios != null && slot - BAUBLES < curios.size() ? curios.get(slot - BAUBLES) : ItemStack.EMPTY;
    }

    private static void clear(Player player, int slot) {
        if (slot < BAUBLES) {
            player.getInventory().setItem(slot, ItemStack.EMPTY);
            return;
        }
        ContentCurios.Worn curios = ContentCurios.equipped(player);
        if (curios != null && slot - BAUBLES < curios.size()) { curios.set(slot - BAUBLES, ItemStack.EMPTY); }
    }

    private static List<SoulboundMark> marksAt(Player player, int slot, ItemStack stack) {
        List<SoulboundMark> marks = new ArrayList<>(ContentSoulbound.matching(player.registryAccess(), stack, player));
        if (slot >= BAUBLES) { marks.removeIf(mark -> !mark.baubles); }
        return marks;
    }

    private static void give(Player player, int slot, ItemStack stack) {
        if (slot >= BAUBLES) {
            ContentCurios.Worn curios = ContentCurios.equipped(player);
            if (curios != null && slot - BAUBLES < curios.size() && curios.get(slot - BAUBLES).isEmpty()) {
                curios.set(slot - BAUBLES, stack);
                return;
            }
        }
        Inventory inventory = player.getInventory();
        if (slot >= 0 && slot < inventory.getContainerSize() && inventory.getItem(slot).isEmpty()) { inventory.setItem(slot, stack); }
        else if (!inventory.add(stack)) { LineCompat.drop(player, stack); }
    }

    private record Held(int slot, ItemStack stack) {}
}
