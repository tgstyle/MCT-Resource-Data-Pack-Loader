package mctmods.resourcedatapackloader.common.util.entity;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public final class SlotStacks {
    private static final Map<String, int[]> NAMES = new HashMap<>();
    private static final int HAND_BASE = 98;
    private static final int ARMOR_BASE = 100;
    private static final int ENDER_BASE = 200;
    private static final int ENDER_SIZE = 27;
    private static final int VILLAGER_BASE = 300;
    private static final int VILLAGER_SIZE = 8;
    private static final int SADDLE = 400;
    private static final int HORSE_BASE = 500;
    private static final int HORSE_SIZE = 15;

    static {
        single("weapon", HAND_BASE);
        single("weapon.mainhand", HAND_BASE);
        single("weapon.offhand", HAND_BASE + 1);
        NAMES.put("weapon.*", new int[] {HAND_BASE, HAND_BASE + 1});
        single("armor.head", armorId(EquipmentSlot.HEAD));
        single("armor.chest", armorId(EquipmentSlot.CHEST));
        single("armor.legs", armorId(EquipmentSlot.LEGS));
        single("armor.feet", armorId(EquipmentSlot.FEET));
        NAMES.put("armor.*", new int[] {armorId(EquipmentSlot.FEET), armorId(EquipmentSlot.LEGS), armorId(EquipmentSlot.CHEST), armorId(EquipmentSlot.HEAD)});
        range("hotbar.", 0, 9);
        range("inventory.", 9, 27);
        range("enderchest.", ENDER_BASE, ENDER_SIZE);
        range("villager.", VILLAGER_BASE, VILLAGER_SIZE);
        single("horse.saddle", SADDLE);
        range("horse.", HORSE_BASE, HORSE_SIZE);
    }

    private SlotStacks() {}

    @Nullable public static int[] ids(String name) { return NAMES.get(name); }

    public static ItemStack stack(Entity entity, int id) { return entity.getSlot(id).get(); }

    private static int armorId(EquipmentSlot slot) { return ARMOR_BASE + slot.getIndex(); }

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
