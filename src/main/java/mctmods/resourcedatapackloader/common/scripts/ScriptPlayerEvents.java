package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.blocks.container.logic.ContentContainerBlockEntity;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ScriptPlayerEvents {
    private ScriptPlayerEvents() {}

    @SubscribeEvent public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.ADVANCEMENT) || !(player.level() instanceof ServerLevel level)) { return; }
        String id = event.getAdvancement().getId().toString();
        ScriptEventHandlers.fireWith(ScriptEventDef.ADVANCEMENT, level, player.blockPosition(), null, player, ScriptEventHandlers.held(player), player, "id", id, "advancement", id, ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent public static void onContainerClose(PlayerContainerEvent.Close event) {
        Player player = event.getEntity();
        if (!ScriptEvents.has(ScriptEventDef.CONTAINER_CLOSE) || !(player.level() instanceof ServerLevel level)) { return; }
        ContentContainerBlockEntity tile = packContainer(event);
        if (tile == null) { return; }
        BlockPos pos = tile.getBlockPos();
        ScriptEventHandlers.fireWith(ScriptEventDef.CONTAINER_CLOSE, level, pos, level.getBlockState(pos), player, ScriptEventHandlers.held(player), player, ScriptEvents.POS, pos, "container", String.valueOf(ForgeRegistries.BLOCKS.getKey(tile.getBlockState().getBlock())), ScriptEvents.PLAYER, player);
    }

    public static void picked(ServerPlayer player, BlockPos pos) {
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_PICK)) { return; }
        ServerLevel level = player.serverLevel();
        BlockState state = level.getBlockState(pos);
        ItemStack item = state.getCloneItemStack(new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false), level, pos, player);
        ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_PICK, level, pos, state, player, item, player, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.ITEM, item, ScriptEvents.PLAYER, player);
    }

    public static void keyPressed(ServerPlayer player, String id) {
        if (!ScriptEvents.has(ScriptEventDef.KEY_PRESS)) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.KEY_PRESS, player.serverLevel(), player.blockPosition(), null, player, ScriptEventHandlers.held(player), player, "keybind", id, ScriptEvents.PLAYER, player);
    }

    public static void stageChanged(ServerPlayer player, String stage, boolean added) {
        if (!ScriptEvents.has(ScriptEventDef.STAGE_CHANGE)) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.STAGE_CHANGE, player.serverLevel(), player.blockPosition(), null, player, ScriptEventHandlers.held(player), player, "stage", stage, "change", added ? "added" : "removed", "added", added, ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) { attach(event.getEntity()); }

    @SubscribeEvent public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) { attach(event.getEntity()); }

    @Nullable private static ContentContainerBlockEntity packContainer(PlayerContainerEvent.Close event) {
        for (Slot slot : event.getContainer().slots) {
            if (slot.container instanceof ContentContainerBlockEntity tile) { return tile; }
        }
        return null;
    }

    private static void attach(Player player) {
        if (player instanceof ServerPlayer served) { served.inventoryMenu.addSlotListener(new ScriptInventoryListener(served)); }
    }
}
