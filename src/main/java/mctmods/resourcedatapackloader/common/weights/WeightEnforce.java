package mctmods.resourcedatapackloader.common.weights;

import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.items.ContentPouchInventory;
import mctmods.resourcedatapackloader.common.pack.definitions.weights.WeightDef;

import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.util.TriState;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.item.ItemTossEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;

public final class WeightEnforce {
    private static final String TOO_HEAVY = "rdpl.weight.too_heavy";
    private static final long MESSAGE_GAP = 1_000_000_000L;
    @Nullable private static ContainerInput clicked;
    private static int button;

    private WeightEnforce() {}

    private static boolean exempt(WeightDef settings, String mode) { return !(settings.hardLimit > 0.0D && (WeightDef.HARD_BOTH.equals(settings.hardLimitMode) || mode.equals(settings.hardLimitMode))); }

    public static void onPickup(ItemEntityPickupEvent.Pre event) {
        Player player = event.getPlayer();
        if (player.level().isClientSide() || !ContentWeights.any()) { return; }
        WeightDef settings = ContentWeights.settings();
        if (exempt(settings, WeightDef.HARD_PICKUP) || !PlayerWeights.counted(player, settings)) { return; }
        PlayerWeights.Entry entry = PlayerWeights.current(player);
        if (entry.limit <= 0) { return; }
        ItemEntity ground = event.getItemEntity();
        if (ground.hasPickUpDelay() || ground.getTarget() != null && !ground.getTarget().equals(player.getUUID())) { return; }
        ItemStack stack = ground.getItem();
        long unit = CarriedWeight.single(stack, settings, player.registryAccess());
        if (unit <= 0L) { return; }
        long room = entry.room(settings.hardLimit);
        if (unit * stack.getCount() <= room) { return; }
        event.setCanPickup(TriState.FALSE);
        int fit = Math.clamp(room / unit, 0, stack.getCount());
        if (fit <= 0) {
            refuse(player, entry);
            return;
        }
        ItemStack part = stack.copyWithCount(fit);
        player.getInventory().add(part);
        int taken = fit - part.getCount();
        if (taken <= 0) {
            refuse(player, entry);
            return;
        }
        ItemStack picked = stack.copyWithCount(taken);
        stack.shrink(taken);
        EventHooks.fireItemPickupPost(ground, player, picked);
        player.awardStat(Stats.ITEM_PICKED_UP.get(picked.getItem()), taken);
        PlayerWeights.mark(player);
    }

    public static void beginClick(Player player, ContainerInput input, int pressed) {
        if (!(player instanceof ServerPlayer)) { return; }
        clicked = input == ContainerInput.QUICK_CRAFT ? ContainerInput.PICKUP : input;
        button = pressed;
    }

    public static void endClick(Player player) {
        if (!(player instanceof ServerPlayer)) { return; }
        clicked = null;
    }

    public static void refuseToss(ItemTossEvent event) {
        Player player = event.getPlayer();
        event.setCanceled(true);
        ItemStack stack = event.getEntity().getItem();
        player.getInventory().add(stack);
        if (!stack.isEmpty() && !player.level().isClientSide()) { player.level().addFreshEntity(event.getEntity()); }
        if (!(player instanceof ServerPlayer) || player instanceof FakePlayer || clicked != null) { return; }
        player.containerMenu.sendAllDataToRemote();
    }

    public static boolean refusesTake(Slot slot, Player player) {
        if (clicked == null || !(player instanceof ServerPlayer) || player instanceof FakePlayer || slot.container == player.getInventory() || !ContentWeights.any()) { return false; }
        WeightDef settings = ContentWeights.settings();
        if (exempt(settings, WeightDef.HARD_TAKE) || !PlayerWeights.counted(player, settings)) { return false; }
        ItemStack stack = slot.getItem();
        ItemStack cursor = player.containerMenu.getCarried();
        ItemStack given = given(slot, cursor, player);
        double gain = (CarriedWeight.single(stack, settings, player.registryAccess()) * taken(slot, stack, cursor) - CarriedWeight.single(given, settings, player.registryAccess()) * Math.min(given.getCount(), slot.getMaxStackSize(given))) * (1.0D - kept(slot, player, settings));
        if (gain <= 0.0D) { return false; }
        PlayerWeights.Entry entry = PlayerWeights.current(player);
        if (entry.limit <= 0) { return false; }
        if (gain <= entry.room(settings.hardLimit)) {
            PlayerWeights.mark(player);
            return false;
        }
        refuse(player, entry);
        return true;
    }

    private static int taken(Slot slot, ItemStack stack, ItemStack cursor) {
        int count = stack.getCount();
        if (clicked == ContainerInput.QUICK_MOVE || clicked == ContainerInput.SWAP) { return count; }
        if (clicked == ContainerInput.PICKUP_ALL) { return Math.min(count, cursor.getMaxStackSize() - cursor.getCount()); }
        if (clicked != ContainerInput.PICKUP) { return 0; }
        if (cursor.isEmpty()) { return button == 0 ? count : (count + 1) / 2; }
        return slot.mayPlace(cursor) && ItemStack.isSameItemSameComponents(stack, cursor) ? 0 : count;
    }

    private static ItemStack given(Slot slot, ItemStack cursor, Player player) {
        if (clicked == ContainerInput.SWAP) { return player.getInventory().getItem(button); }
        return clicked == ContainerInput.PICKUP && slot.mayPlace(cursor) ? cursor : ItemStack.EMPTY;
    }

    private static double kept(Slot slot, Player player, WeightDef settings) {
        if (!(slot.container instanceof ContentPouchInventory) || WeightDef.CONTENTS_NONE.equals(settings.countContents)) { return 0.0D; }
        return player.containerMenu instanceof ContentContainerMenu menu && menu.worn() >= 0 ? settings.containerFactor * settings.wornFactor : settings.containerFactor;
    }

    private static void refuse(Player player, PlayerWeights.Entry entry) {
        long now = System.nanoTime();
        if (now - entry.refused < MESSAGE_GAP) { return; }
        entry.refused = now;
        player.sendOverlayMessage(Component.translatable(TOO_HEAVY));
    }
}
