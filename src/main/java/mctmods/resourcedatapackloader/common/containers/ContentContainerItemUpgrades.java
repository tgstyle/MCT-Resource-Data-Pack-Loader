package mctmods.resourcedatapackloader.common.containers;

import mctmods.resourcedatapackloader.common.gui.ContainerPouch;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerUpgradeDef;
import mctmods.resourcedatapackloader.core.integration.baubles.BaublesPouch;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;

public final class ContentContainerItemUpgrades {
    private ContentContainerItemUpgrades() {}

    private static final class Target {
        private final ItemStack stack;
        private final int slot;
        private final ContainerUpgradeDef.Path path;

        private Target(ItemStack stack, int slot, ContainerUpgradeDef.Path path) {
            this.stack = stack;
            this.slot = slot;
            this.path = path;
        }
    }

    public static EnumActionResult use(ContainerUpgradeDef upgrade, Item kit, EntityPlayer player, EnumHand hand) {
        Target target = find(upgrade, player, hand);
        if (target == null) { return EnumActionResult.PASS; }
        if (player.getCooldownTracker().hasCooldown(kit)) { return EnumActionResult.FAIL; }
        if (player.world.isRemote) { return EnumActionResult.SUCCESS; }
        if (player.openContainer instanceof ContainerPouch && ((ContainerPouch) player.openContainer).opened() == target.stack) { return ContentContainerUpgrades.open(player); }
        ItemStack made = stackOf(target.path.toItem);
        if (!(made.getItem() instanceof ContentContainerItem)) { return ContentContainerUpgrades.unavailable(player); }
        if (((ContentContainerItem) made.getItem()).holds(made).size() < ((ContentContainerItem) target.stack.getItem()).holds(target.stack).size()) { return ContentContainerUpgrades.smaller(player); }
        NBTTagCompound tag = target.stack.getTagCompound();
        if (tag != null) { made.setTagCompound(tag.copy()); }
        if (target.slot < 0) { player.setHeldItem(EnumHand.OFF_HAND, made); }
        else { BaublesPouch.setWorn(player, target.slot, made); }
        return EnumActionResult.SUCCESS;
    }

    @Nullable private static Target find(ContainerUpgradeDef upgrade, EntityPlayer player, EnumHand hand) {
        if (hand == EnumHand.MAIN_HAND) {
            Target off = match(upgrade, player.getHeldItemOffhand(), -1);
            if (off != null) { return off; }
        }
        if (!ContentContainerItem.baubled()) { return null; }
        for (int slot = 0; slot < BaublesPouch.slots(player); slot++) {
            Target worn = match(upgrade, BaublesPouch.worn(player, slot), slot);
            if (worn != null) { return worn; }
        }
        return null;
    }

    @Nullable private static Target match(ContainerUpgradeDef upgrade, ItemStack stack, int slot) {
        if (!(stack.getItem() instanceof ContentContainerItem)) { return null; }
        for (ContainerUpgradeDef.Path path : upgrade.paths) {
            if (path.item() && matches(path.fromItem, stack)) { return new Target(stack, slot, path); }
        }
        return null;
    }

    static boolean matches(String named, ItemStack stack) {
        String[] parts = named.split(":");
        Item item = parts.length < 2 ? null : Item.getByNameOrId(parts[0] + ":" + parts[1]);
        if (item == null || item != stack.getItem()) { return false; }
        return parts.length < 3 || metaOf(parts[2]) == stack.getMetadata();
    }

    static ItemStack stackOf(String named) {
        String[] parts = named.split(":");
        Item item = parts.length < 2 ? null : Item.getByNameOrId(parts[0] + ":" + parts[1]);
        int meta = parts.length < 3 ? 0 : metaOf(parts[2]);
        return item == null || meta < 0 ? ItemStack.EMPTY : new ItemStack(item, 1, meta);
    }

    private static int metaOf(String text) {
        try { return Integer.parseInt(text.trim()); }
        catch (NumberFormatException bad) { return -1; }
    }
}
