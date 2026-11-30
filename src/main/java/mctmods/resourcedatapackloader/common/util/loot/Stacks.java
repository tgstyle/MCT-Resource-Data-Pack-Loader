package mctmods.resourcedatapackloader.common.util.loot;

import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.Container;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import java.util.ArrayList;
import java.util.List;

public final class Stacks {
    private Stacks() {}

    public static List<ItemStack> held(Player player) {
        List<ItemStack> all = new ArrayList<>();
        Container inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (!stack.isEmpty()) { all.add(stack); }
        }
        all.addAll(ContentCurios.worn(player, stack -> !stack.isEmpty()));
        return all;
    }

    public static boolean lacks(Player player, ItemStack wanted) {
        int found = 0;
        for (ItemStack stack : carried(player)) {
            if (matches(player.registryAccess(), wanted, stack)) { found += stack.getCount(); }
        }
        return found < wanted.getCount();
    }

    public static void take(Player player, ItemStack wanted) {
        int owed = wanted.getCount();
        for (ItemStack stack : carried(player)) {
            if (owed <= 0) { return; }
            if (!matches(player.registryAccess(), wanted, stack)) { continue; }
            int taken = Math.min(owed, stack.getCount());
            stack.shrink(taken);
            owed -= taken;
        }
    }

    private static List<ItemStack> carried(Player player) {
        List<ItemStack> all = new ArrayList<>(player.getInventory().getNonEquipmentItems());
        all.add(player.getItemBySlot(EquipmentSlot.OFFHAND));
        return all;
    }

    public static boolean matches(HolderLookup.Provider provider, ItemStack wanted, ItemStack found) {
        if (wanted.isEmpty() || found.isEmpty() || wanted.getItem() != found.getItem()) { return false; }
        if (wanted.getComponentsPatch().isEmpty()) { return true; }
        RegistryOps<Tag> ops = RegistryOps.create(NbtOps.INSTANCE, provider);
        Tag tag = DataComponentPatch.CODEC.encodeStart(ops, wanted.getComponentsPatch()).result().orElse(null);
        Tag have = DataComponentPatch.CODEC.encodeStart(ops, found.getComponentsPatch()).result().orElse(null);
        return tag == null || have != null && NbtUtils.compareNbt(tag, have, true);
    }

    public static void dropAt(Level level, double x, double y, double z, ItemStack stack, int delay) {
        ItemEntity item = new ItemEntity(level, x, y, z, stack);
        item.setPickUpDelay(delay);
        level.addFreshEntity(item);
    }
}
