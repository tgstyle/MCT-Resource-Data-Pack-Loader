package mctmods.resourcedatapackloader.common.containers;

import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerUpgradeDef;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;

import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentContainerItemUpgrades {
    private static final int OFF_HAND = -1;

    private ContentContainerItemUpgrades() {}

    private record Target(ItemStack stack, int slot, ContainerUpgradeDef.Path path) {}

    public static InteractionResult use(ContainerUpgradeDef upgrade, Item kit, Player player, InteractionHand hand) {
        Target target = find(upgrade, player, hand);
        if (target == null) { return InteractionResult.PASS; }
        if (player.getCooldowns().isOnCooldown(kit)) { return InteractionResult.FAIL; }
        if (player.level().isClientSide()) { return InteractionResult.SUCCESS; }
        if (player.containerMenu instanceof ContentContainerMenu menu && menu.opened() == target.stack()) { return ContentContainerUpgrades.open(player); }
        ItemStack made = stackOf(target.path().toItem());
        if (!(made.getItem() instanceof ContentContainerItem to) || !(target.stack().getItem() instanceof ContentContainerItem from)) { return ContentContainerUpgrades.unavailable(player); }
        if (to.holds().size() < from.holds().size()) { return ContentContainerUpgrades.smaller(player); }
        CompoundTag tag = target.stack().getTag();
        if (tag != null) { made.setTag(tag.copy()); }
        if (target.slot() == OFF_HAND) {
            player.setItemInHand(InteractionHand.OFF_HAND, made);
            return InteractionResult.SUCCESS;
        }
        IItemHandlerModifiable worn = ContentCurios.equipped(player);
        if (worn == null || target.slot() >= worn.getSlots()) { return ContentContainerUpgrades.unavailable(player); }
        worn.setStackInSlot(target.slot(), made);
        return InteractionResult.SUCCESS;
    }

    @Nullable private static Target find(ContainerUpgradeDef upgrade, Player player, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) {
            Target off = match(upgrade, player.getOffhandItem(), OFF_HAND);
            if (off != null) { return off; }
        }
        IItemHandlerModifiable worn = ContentCurios.equipped(player);
        if (worn == null) { return null; }
        for (int slot = 0; slot < worn.getSlots(); slot++) {
            Target found = match(upgrade, worn.getStackInSlot(slot), slot);
            if (found != null) { return found; }
        }
        return null;
    }

    @Nullable private static Target match(ContainerUpgradeDef upgrade, ItemStack stack, int slot) {
        if (!(stack.getItem() instanceof ContentContainerItem)) { return null; }
        for (ContainerUpgradeDef.Path path : upgrade.paths()) {
            if (path.item() && itemOf(path.fromItem()) == stack.getItem()) { return new Target(stack, slot, path); }
        }
        return null;
    }

    @Nullable private static Item itemOf(String named) {
        ResourceLocation id = ResourceLocation.tryParse(named);
        return id == null || !ForgeRegistries.ITEMS.containsKey(id) ? null : ForgeRegistries.ITEMS.getValue(id);
    }

    private static ItemStack stackOf(String named) {
        Item item = itemOf(named);
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }
}
