package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.items.ContentEnderStore;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentReplacements;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.stream.IntStream;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.TriState;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.ItemEntityPickupEvent;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public final class ContentDisabledEvents {
    private static final int SWEEP_EVERY = 20;
    private static final EquipmentSlot[] SLOTS = EquipmentSlot.values();

    private ContentDisabledEvents() {}

    public static void onUse(PlayerInteractEvent.RightClickItem event) { ItemUseGate.cancel(event, held(event.getEntity(), event.getHand())); }

    public static void onUseOn(PlayerInteractEvent.RightClickBlock event) { ItemUseGate.denyUse(event, held(event.getEntity(), event.getHand())); }

    public static void onDig(PlayerInteractEvent.LeftClickBlock event) { ItemUseGate.cancel(event, held(event.getEntity(), event.getHand())); }

    public static void onAttack(AttackEntityEvent event) { ItemUseGate.cancel(event, held(event.getEntity(), InteractionHand.MAIN_HAND)); }

    public static void onPlace(BlockEvent.EntityPlaceEvent event) { if (event.getLevel() instanceof Level level && ContentDisabled.disabled(event.getPlacedBlock(), level)) { event.setCanceled(true); } }

    public static void onPickup(ItemEntityPickupEvent.Pre event) {
        if (!ContentDisabled.disabled(event.getItemEntity().getItem(), event.getPlayer().level())) { return; }
        event.setCanPickup(TriState.FALSE);
        event.getItemEntity().discard();
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        Level level = event.getLevel();
        if (entity instanceof ItemEntity item) {
            if (ContentDisabled.disabled(item.getItem(), level)) { event.setCanceled(true); }
            return;
        }
        if (level.isClientSide() || entity instanceof Player || ContentDisabled.none()) { return; }
        try { sweep(entity, level); }
        catch (RuntimeException ex) { ContentLog.LOGGER.debug("Could not clear disabled items out of {}: {}", entity.getClass().getName(), ex.getMessage()); }
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        sweep(player.getInventory(), player.level());
        sweep(player.getEnderChestInventory(), player.level());
        if (player instanceof ServerPlayer server) { ContentEnderStore.sweep(server); }
    }

    public static void onOpen(PlayerContainerEvent.Open event) {
        if (ContentDisabled.none()) { return; }
        AbstractContainerMenu menu = event.getContainer();
        Level level = event.getEntity().level();
        boolean changed = false;
        for (Slot slot : menu.slots) {
            ItemStack stack = slot.getItem();
            if (!ContentDisabled.disabled(stack, level)) { continue; }
            try { slot.set(ItemStack.EMPTY); }
            catch (ClassCastException unsettable) { slot.remove(stack.getCount()); }
            changed = true;
        }
        if (changed) { menu.broadcastChanges(); }
    }

    public static void onTick(PlayerTickEvent.Post event) {
        if (event.getEntity().level().isClientSide() || event.getEntity().tickCount % SWEEP_EVERY != 0) { return; }
        sweep(event.getEntity().getInventory(), event.getEntity().level());
    }

    public static void onChunk(ChunkEvent.Load event) {
        if (ContentDisabled.none() || !(event.getLevel() instanceof ServerLevel level)) { return; }
        LevelChunk chunk = event.getChunk();
        int[] placed = placed(chunk);
        if (placed.length == 0 && chunk.getBlockEntities().isEmpty()) { return; }
        List<BlockEntity> entities = List.copyOf(chunk.getBlockEntities().values());
        MinecraftServer server = level.getServer();
        server.schedule(new TickTask(server.getTickCount(), () -> {
            removePlaced(level, chunk, placed);
            sweepLoaded(entities, level);
        }));
    }

    private static int[] placed(LevelChunk chunk) {
        LevelChunkSection[] sections = chunk.getSections();
        return IntStream.range(0, sections.length).filter(index -> !sections[index].hasOnlyAir() && sections[index].getStates().maybeHas(ContentDisabled::disabled)).toArray();
    }

    private static void removePlaced(ServerLevel level, LevelChunk chunk, int[] placed) {
        ChunkPos at = chunk.getPos();
        if (placed.length == 0 || level.getChunkSource().getChunkNow(at.x(), at.z()) != chunk) { return; }
        int removed = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int index : placed) {
            LevelChunkSection section = chunk.getSections()[index];
            int bottom = SectionPos.sectionToBlockCoord(chunk.getSectionYFromSectionIndex(index));
            for (int y = 0; y < SectionPos.SECTION_SIZE; y++) {
                for (int z = 0; z < SectionPos.SECTION_SIZE; z++) {
                    for (int x = 0; x < SectionPos.SECTION_SIZE; x++) {
                        BlockState state = section.getBlockState(x, y, z);
                        if (!ContentDisabled.disabled(state, level) || ContentReplacements.replaces(level, state, bottom + y)) { continue; }
                        pos.set(at.getBlockX(x), bottom + y, at.getBlockZ(z));
                        level.removeBlockEntity(pos);
                        level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS);
                        removed++;
                    }
                }
            }
        }
        if (removed > 0) { ContentLog.LOGGER.debug("Removed {} disabled block(s) from chunk {} of {}", removed, at, level.dimension().identifier()); }
    }

    private static void sweepLoaded(List<BlockEntity> entities, Level level) {
        for (BlockEntity entity : entities) {
            if (entity.isRemoved()) { continue; }
            try { sweep(entity, level); }
            catch (RuntimeException ex) { ContentLog.LOGGER.debug("Could not clear disabled items out of {} at {}: {}", entity.getClass().getName(), entity.getBlockPos(), ex.getMessage()); }
        }
    }

    private static boolean held(Player player, InteractionHand hand) {
        if (!ContentDisabled.disabled(player.getItemInHand(hand), player.level())) { return false; }
        if (!player.level().isClientSide()) { player.setItemInHand(hand, ItemStack.EMPTY); }
        return true;
    }

    private static void sweep(Container container, Level level) {
        if (ContentDisabled.none()) { return; }
        for (int slot = 0; slot < container.getContainerSize(); slot++) {
            if (ContentDisabled.disabled(container.getItem(slot), level)) { container.setItem(slot, ItemStack.EMPTY); }
        }
    }

    private static void sweep(BlockEntity entity, Level level) {
        if (entity instanceof RandomizableContainer loot && loot.getLootTable() != null) { return; }
        if (entity instanceof Container container) {
            sweep(container, level);
            return;
        }
        ResourceHandler<ItemResource> handler = entity.getLevel() == null ? null : entity.getLevel().getCapability(Capabilities.Item.BLOCK, entity.getBlockPos(), entity.getBlockState(), entity, null);
        if (handler != null) { sweep(handler, level); }
    }

    private static void sweep(Entity entity, Level level) {
        if (entity instanceof ItemFrame frame) {
            if (ContentDisabled.disabled(frame.getItem(), level)) { frame.setItem(ItemStack.EMPTY); }
            return;
        }
        if (entity instanceof LivingEntity living) {
            for (EquipmentSlot slot : SLOTS) {
                if (ContentDisabled.disabled(living.getItemBySlot(slot), level)) { living.setItemSlot(slot, ItemStack.EMPTY); }
            }
        }
        if (entity instanceof AbstractVillager villager) { sweep(villager.getInventory(), level); }
        if (entity instanceof Container container) { sweep(container, level); }
        ResourceHandler<ItemResource> handler = entity.getCapability(Capabilities.Item.ENTITY);
        if (handler != null) { sweep(handler, level); }
    }

    private static void sweep(ResourceHandler<ItemResource> handler, Level level) {
        for (int slot = 0; slot < handler.size(); slot++) {
            ItemResource resource = handler.getResource(slot);
            if (resource.isEmpty() || !ContentDisabled.disabled(resource.toStack(), level)) { continue; }
            try (Transaction transaction = Transaction.openRoot()) {
                handler.extract(slot, resource, handler.getAmountAsInt(slot), transaction);
                transaction.commit();
            }
        }
    }
}
