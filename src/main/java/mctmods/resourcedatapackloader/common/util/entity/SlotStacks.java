package mctmods.resourcedatapackloader.common.util.entity;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

public final class SlotStacks {
    private static final Map<String, int[]> NAMES = new HashMap<>();
    private static final int HAND_BASE = 98;
    private static final int ARMOR_BASE = 100;
    private static final int PLAYER_SLOTS = 36;
    private static final int ENDER_BASE = 200;
    private static final int ENDER_SIZE = 27;
    private static final int VILLAGER_BASE = 300;
    private static final int VILLAGER_SIZE = 8;
    private static final int SADDLE = 400;
    private static final int HORSE_BASE = 500;
    private static final int HORSE_SIZE = 15;
    private static final int HORSE_CHEST_OFFSET = 2;

    static {
        single("weapon", HAND_BASE);
        single("weapon.mainhand", HAND_BASE);
        single("weapon.offhand", HAND_BASE + 1);
        NAMES.put("weapon.*", new int[] {HAND_BASE, HAND_BASE + 1});
        single("armor.head", armorId(EntityEquipmentSlot.HEAD));
        single("armor.chest", armorId(EntityEquipmentSlot.CHEST));
        single("armor.legs", armorId(EntityEquipmentSlot.LEGS));
        single("armor.feet", armorId(EntityEquipmentSlot.FEET));
        NAMES.put("armor.*", new int[] {ARMOR_BASE, ARMOR_BASE + 1, ARMOR_BASE + 2, ARMOR_BASE + 3});
        range("hotbar.", 0, 9);
        range("inventory.", 9, 27);
        range("enderchest.", ENDER_BASE, ENDER_SIZE);
        range("villager.", VILLAGER_BASE, VILLAGER_SIZE);
        single("horse.saddle", SADDLE);
        range("horse.", HORSE_BASE, HORSE_SIZE);
    }

    private SlotStacks() {}

    @Nullable public static int[] ids(String name) { return NAMES.get(name); }

    public static ItemStack stack(Entity entity, int id) {
        if (id >= 0 && id < PLAYER_SLOTS) { return entity instanceof EntityPlayer ? ((EntityPlayer) entity).inventory.mainInventory.get(id) : ItemStack.EMPTY; }
        if (id >= ENDER_BASE && id < ENDER_BASE + ENDER_SIZE) { return entity instanceof EntityPlayer ? ((EntityPlayer) entity).getInventoryEnderChest().getStackInSlot(id - ENDER_BASE) : ItemStack.EMPTY; }
        if (id >= VILLAGER_BASE && id < VILLAGER_BASE + VILLAGER_SIZE) { return entity instanceof EntityVillager ? ((EntityVillager) entity).getVillagerInventory().getStackInSlot(id - VILLAGER_BASE) : ItemStack.EMPTY; }
        if (id == SADDLE) { return horse(entity, 0); }
        if (id >= HORSE_BASE && id < HORSE_BASE + HORSE_SIZE) { return horse(entity, id - HORSE_BASE + HORSE_CHEST_OFFSET); }
        if (entity instanceof EntityLivingBase) {
            for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
                if (equipmentId(slot) == id) { return ((EntityLivingBase) entity).getItemStackFromSlot(slot); }
            }
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack horse(Entity entity, int index) {
        if (!(entity instanceof AbstractHorse)) { return ItemStack.EMPTY; }
        IItemHandler handler = entity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        return handler == null || index >= handler.getSlots() ? ItemStack.EMPTY : handler.getStackInSlot(index);
    }

    private static int equipmentId(EntityEquipmentSlot slot) { return slot.getSlotType() == EntityEquipmentSlot.Type.HAND ? HAND_BASE + slot.getIndex() : armorId(slot); }

    private static int armorId(EntityEquipmentSlot slot) { return ARMOR_BASE + slot.getIndex(); }

    private static void single(String name, int id) { NAMES.put(name, new int[] {id}); }

    private static void range(String prefix, int start, int size) {
        int[] all = new int[size];
        for (int i = 0; i < size; i++) {
            all[i] = start + i;
            single(prefix + i, start + i);
        }
        NAMES.put(prefix + "*", all);
    }
}
