package mctmods.resourcedatapackloader.common.util.loot;

import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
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
        for (List<ItemStack> part : List.of(player.getInventory().items, player.getInventory().armor, player.getInventory().offhand)) {
            for (ItemStack stack : part) {
                if (!stack.isEmpty()) { all.add(stack); }
            }
        }
        all.addAll(ContentCurios.worn(player, stack -> !stack.isEmpty()));
        return all;
    }

    public static boolean lacks(Player player, ItemStack wanted) {
        int found = 0;
        for (ItemStack stack : carried(player)) {
            if (matches(wanted, stack)) { found += stack.getCount(); }
        }
        return found < wanted.getCount();
    }

    public static void take(Player player, ItemStack wanted) {
        int owed = wanted.getCount();
        for (ItemStack stack : carried(player)) {
            if (owed <= 0) { return; }
            if (!matches(wanted, stack)) { continue; }
            int taken = Math.min(owed, stack.getCount());
            stack.shrink(taken);
            owed -= taken;
        }
    }

    private static List<ItemStack> carried(Player player) {
        List<ItemStack> all = new ArrayList<>(player.getInventory().items);
        all.addAll(player.getInventory().offhand);
        return all;
    }

    public static boolean matches(ItemStack wanted, ItemStack found) {
        if (wanted.isEmpty() || found.isEmpty() || wanted.getItem() != found.getItem()) { return false; }
        CompoundTag tag = wanted.getTag();
        CompoundTag have = found.getTag();
        return tag == null || have != null && NbtUtils.compareNbt(tag, have, true);
    }

    public static void dropAt(Level level, double x, double y, double z, ItemStack stack, int delay) {
        ItemEntity item = new ItemEntity(level, x, y, z, stack);
        item.setPickUpDelay(delay);
        level.addFreshEntity(item);
    }
}
