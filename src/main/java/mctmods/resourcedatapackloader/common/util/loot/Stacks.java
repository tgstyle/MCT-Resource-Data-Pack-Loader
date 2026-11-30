package mctmods.resourcedatapackloader.common.util.loot;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;

public final class Stacks {
    private Stacks() {}

    @Nullable public static String namespace(ItemStack stack) {
        if (stack.isEmpty()) { return null; }
        ResourceLocation name = stack.getItem().getRegistryName();
        return name == null ? null : name.getNamespace().toLowerCase(Locale.ROOT);
    }

    public static List<ItemStack> held(EntityPlayer player) {
        List<ItemStack> all = new ArrayList<>();
        for (List<ItemStack> part : Arrays.asList(player.inventory.mainInventory, player.inventory.armorInventory, player.inventory.offHandInventory)) {
            for (ItemStack stack : part) {
                if (!stack.isEmpty()) { all.add(stack); }
            }
        }
        all.addAll(Worn.baubles(player));
        return all;
    }

    public static boolean lacks(EntityPlayer player, ItemStack wanted) {
        int found = 0;
        for (ItemStack stack : carried(player)) {
            if (matches(wanted, stack)) { found += stack.getCount(); }
        }
        return found < wanted.getCount();
    }

    public static void take(EntityPlayer player, ItemStack wanted) {
        int owed = wanted.getCount();
        for (ItemStack stack : carried(player)) {
            if (owed <= 0) { return; }
            if (!matches(wanted, stack)) { continue; }
            int taken = Math.min(owed, stack.getCount());
            stack.shrink(taken);
            owed -= taken;
        }
    }

    private static List<ItemStack> carried(EntityPlayer player) {
        List<ItemStack> all = new ArrayList<>(player.inventory.mainInventory);
        all.addAll(player.inventory.offHandInventory);
        return all;
    }

    public static void dropAt(World world, double x, double y, double z, ItemStack stack, int delay) {
        EntityItem item = new EntityItem(world, x, y, z, stack);
        item.setPickupDelay(delay);
        world.spawnEntity(item);
    }

    public static boolean matches(ItemStack wanted, ItemStack found) {
        if (wanted.isEmpty() || found.isEmpty() || wanted.getItem() != found.getItem()) { return false; }
        NBTTagCompound tag = wanted.getTagCompound();
        NBTTagCompound have = found.getTagCompound();
        if (tag != null && (have == null || !NBTUtil.areNBTEquals(tag, have, true))) { return false; }
        return found.getItemDamage() == OreDictionary.WILDCARD_VALUE || ContentStacks.matches(found, wanted.getItem(), wanted.getItemDamage());
    }
}
