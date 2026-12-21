package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.blocks.container.logic.TileEntityPackContainer;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public final class ScriptPlayerEvents {
    private ScriptPlayerEvents() {}

    @SubscribeEvent public static void onAdvancement(AdvancementEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(ScriptEventDef.ADVANCEMENT) || player.world.isRemote) { return; }
        String id = event.getAdvancement().getId().toString();
        ScriptEventHandlers.fireWith(ScriptEventDef.ADVANCEMENT, player.world, player.getPosition(), null, player, ScriptEventHandlers.held(player), player, "id", id, "advancement", id, ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent public static void onContainerClose(PlayerContainerEvent.Close event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!ScriptEvents.has(ScriptEventDef.CONTAINER_CLOSE) || player.world.isRemote) { return; }
        TileEntityPackContainer tile = packContainer(event);
        if (tile == null) { return; }
        BlockPos pos = tile.getPos();
        ScriptEventHandlers.fireWith(ScriptEventDef.CONTAINER_CLOSE, player.world, pos, player.world.getBlockState(pos), player, ScriptEventHandlers.held(player), player, ScriptEvents.POS, pos, "container", String.valueOf(tile.getBlockType().getRegistryName()), ScriptEvents.PLAYER, player);
    }

    @SuppressWarnings("deprecation") public static void picked(EntityPlayerMP player, BlockPos pos) {
        if (!ScriptEvents.has(ScriptEventDef.BLOCK_PICK)) { return; }
        World world = player.world;
        IBlockState state = world.getBlockState(pos);
        ItemStack item = state.getBlock().getItem(world, pos, state);
        ScriptEventHandlers.fireWith(ScriptEventDef.BLOCK_PICK, world, pos, state, player, item, player, ScriptEvents.POS, pos, ScriptEvents.STATE, state, ScriptEvents.ITEM, item, ScriptEvents.PLAYER, player);
    }

    public static void keyPressed(EntityPlayerMP player, String id) {
        if (!ScriptEvents.has(ScriptEventDef.KEY_PRESS)) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.KEY_PRESS, player.world, player.getPosition(), null, player, ScriptEventHandlers.held(player), player, "keybind", id, ScriptEvents.PLAYER, player);
    }

    public static void stageChanged(EntityPlayerMP player, String stage, boolean added) {
        if (!ScriptEvents.has(ScriptEventDef.STAGE_CHANGE)) { return; }
        ScriptEventHandlers.fireWith(ScriptEventDef.STAGE_CHANGE, player.world, player.getPosition(), null, player, ScriptEventHandlers.held(player), player, "stage", stage, "change", added ? "added" : "removed", "added", added, ScriptEvents.PLAYER, player);
    }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) { attach(event.player); }

    @SubscribeEvent public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) { attach(event.player); }

    @Nullable private static TileEntityPackContainer packContainer(PlayerContainerEvent.Close event) {
        for (Slot slot : event.getContainer().inventorySlots) {
            if (slot.inventory instanceof TileEntityPackContainer) { return (TileEntityPackContainer) slot.inventory; }
        }
        return null;
    }

    private static void attach(EntityPlayer player) {
        if (!(player instanceof EntityPlayerMP)) { return; }
        player.inventoryContainer.addListener(new ScriptInventoryListener((EntityPlayerMP) player));
    }
}
