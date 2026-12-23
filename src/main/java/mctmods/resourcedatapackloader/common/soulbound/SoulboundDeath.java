package mctmods.resourcedatapackloader.common.soulbound;

import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.loot.PlayerLoot;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.core.integration.baubles.BaublesPouch;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class SoulboundDeath {
    private static final String STASH = "rdpl_soulbound";
    private static final int BAUBLES = 1000;
    private static final String SLOT = "Slot";
    private static final String STACK = "Stack";
    private static final Map<UUID, List<Held>> RECORDS = new HashMap<>();

    private SoulboundDeath() {}

    @SubscribeEvent(priority = EventPriority.HIGHEST) public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        player.getEntityData().removeTag(STASH);
        RECORDS.remove(player.getUniqueID());
        if (PlayerLoot.keeping(player)) { return; }
        NBTTagList stash = new NBTTagList();
        List<Held> recorded = new ArrayList<>();
        for (int slot : slotsOf(player)) {
            ItemStack stack = stackAt(player, slot);
            List<SoulboundMark> marks = marksAt(player, slot, stack);
            if (marks.isEmpty()) { continue; }
            if (graveOnly(marks) && !EnchantmentHelper.hasVanishingCurse(stack)) {
                recorded.add(new Held(slot, stack.copy()));
                continue;
            }
            clear(player, slot);
            stash.appendTag(entry(slot, stack));
        }
        if (stash.tagCount() > 0) { player.getEntityData().setTag(STASH, stash); }
        if (!recorded.isEmpty()) { RECORDS.put(player.getUniqueID(), recorded); }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true) public static void onDeathCanceled(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayerMP)) { return; }
        EntityPlayerMP player = (EntityPlayerMP) event.getEntityLiving();
        if (event.isCanceled()) {
            RECORDS.remove(player.getUniqueID());
            restore(player, player);
        }
        else if (PlayerLoot.keeping(player)) { rollKept(player); }
        else { rollStashed(player); }
    }

    private static void rollKept(EntityPlayerMP player) {
        for (int slot : slotsOf(player)) {
            ItemStack stack = stackAt(player, slot);
            ContentSoulbound.roll(marksAt(player, slot, stack), mark -> mark.rollOnKeepInventory, stack, player.getRNG());
        }
    }

    private static void rollStashed(EntityPlayerMP player) {
        NBTTagList stash = stash(player);
        NBTTagList kept = new NBTTagList();
        for (int at = 0; at < stash.tagCount(); at++) {
            NBTTagCompound saved = stash.getCompoundTagAt(at);
            ItemStack stack = stackOf(saved);
            if (stack.isEmpty()) {
                kept.appendTag(saved);
                continue;
            }
            int slot = saved.getInteger(SLOT);
            ContentSoulbound.roll(marksAt(player, slot, stack), mark -> mark.loseFirst, stack, player.getRNG());
            List<SoulboundMark> marks = marksAt(player, slot, stack);
            if (marks.isEmpty()) {
                give(player, slot, stack);
                continue;
            }
            ContentSoulbound.roll(marks, mark -> !mark.loseFirst, stack, player.getRNG());
            kept.appendTag(entry(slot, stack));
        }
        if (kept.tagCount() > 0) { player.getEntityData().setTag(STASH, kept); }
        else { player.getEntityData().removeTag(STASH); }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST, receiveCanceled = true) public static void onDrops(PlayerDropsEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        List<Held> recorded = RECORDS.remove(player.getUniqueID());
        if (recorded == null || event.isCanceled()) { return; }
        NBTTagList stash = stash(player);
        Iterator<EntityItem> drops = event.getDrops().iterator();
        while (drops.hasNext()) {
            EntityItem drop = drops.next();
            ItemStack stack = drop.getItem();
            Held held = take(recorded, stack);
            if (held == null || drop.isDead) { continue; }
            List<SoulboundMark> marks = marksAt(player, held.slot, stack);
            ContentSoulbound.roll(marks, mark -> mark.loseFirst, stack, player.getRNG());
            marks = marksAt(player, held.slot, stack);
            if (marks.isEmpty()) { continue; }
            drops.remove();
            ContentSoulbound.roll(marks, mark -> !mark.loseFirst, stack, player.getRNG());
            stash.appendTag(entry(held.slot, stack));
        }
        if (stash.tagCount() > 0) { player.getEntityData().setTag(STASH, stash); }
    }

    @SubscribeEvent public static void onClone(PlayerEvent.Clone event) {
        if (event.isWasDeath() && !event.getEntityPlayer().world.isRemote) { restore(event.getOriginal(), event.getEntityPlayer()); }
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
            if (ItemStack.areItemStacksEqual(next.stack, stack)) {
                held.remove();
                return next;
            }
        }
        return null;
    }

    private static NBTTagList stash(EntityPlayer player) { return player.getEntityData().getTagList(STASH, Constants.NBT.TAG_COMPOUND); }

    private static ItemStack stackOf(NBTTagCompound entry) { return new ItemStack(entry.getCompoundTag(STACK)); }

    private static NBTTagCompound entry(int slot, ItemStack stack) {
        NBTTagCompound entry = new NBTTagCompound();
        entry.setInteger(SLOT, slot);
        entry.setTag(STACK, stack.writeToNBT(new NBTTagCompound()));
        return entry;
    }

    private static void restore(EntityPlayer from, EntityPlayer to) {
        NBTTagList stash = stash(from);
        for (int at = 0; at < stash.tagCount(); at++) {
            NBTTagCompound entry = stash.getCompoundTagAt(at);
            ItemStack stack = loaded(entry, to);
            if (stack.isEmpty()) { continue; }
            ItemStack kept = stack.copy();
            give(to, entry.getInteger(SLOT), stack);
            ScriptTriggers.soulboundKept(to, stack.isEmpty() ? kept : stack, entry.getInteger(SLOT));
        }
        from.getEntityData().removeTag(STASH);
        to.getEntityData().removeTag(STASH);
    }

    private static ItemStack loaded(NBTTagCompound entry, EntityPlayer player) {
        ItemStack stack = stackOf(entry);
        if (stack.isEmpty()) { ContentLog.LOGGER.error("A soulbound stack of {} no longer loads, skipping it", player.getName()); }
        return stack;
    }

    private static List<Integer> slotsOf(EntityPlayer player) {
        List<Integer> slots = new ArrayList<>();
        for (int slot = 0; slot < player.inventory.getSizeInventory(); slot++) { slots.add(slot); }
        if (ContentContainerItem.baubled()) {
            for (int slot = 0; slot < BaublesPouch.slots(player); slot++) { slots.add(BAUBLES + slot); }
        }
        return slots;
    }

    private static ItemStack stackAt(EntityPlayer player, int slot) { return slot >= BAUBLES ? BaublesPouch.worn(player, slot - BAUBLES) : player.inventory.getStackInSlot(slot); }

    private static void clear(EntityPlayer player, int slot) {
        if (slot >= BAUBLES) { BaublesPouch.setWorn(player, slot - BAUBLES, ItemStack.EMPTY); }
        else { player.inventory.setInventorySlotContents(slot, ItemStack.EMPTY); }
    }

    private static List<SoulboundMark> marksAt(EntityPlayer player, int slot, ItemStack stack) {
        List<SoulboundMark> marks = ContentSoulbound.matching(stack, player);
        if (slot >= BAUBLES) { marks.removeIf(mark -> !mark.baubles); }
        return marks;
    }

    private static void give(EntityPlayer player, int slot, ItemStack stack) {
        if (slot >= BAUBLES && ContentContainerItem.baubled() && slot - BAUBLES < BaublesPouch.slots(player) && BaublesPouch.worn(player, slot - BAUBLES).isEmpty()) {
            BaublesPouch.setWorn(player, slot - BAUBLES, stack);
            return;
        }
        InventoryPlayer inventory = player.inventory;
        if (slot >= 0 && slot < inventory.getSizeInventory() && inventory.getStackInSlot(slot).isEmpty()) { inventory.setInventorySlotContents(slot, stack); }
        else if (!inventory.addItemStackToInventory(stack)) { player.dropItem(stack, false); }
    }

    private static final class Held {
        final int slot;
        final ItemStack stack;

        Held(int slot, ItemStack stack) {
            this.slot = slot;
            this.stack = stack;
        }
    }
}
