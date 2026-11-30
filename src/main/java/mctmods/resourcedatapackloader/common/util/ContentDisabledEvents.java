package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.gui.EnderStore;
import mctmods.resourcedatapackloader.common.util.world.BlockFlags;
import mctmods.resourcedatapackloader.common.worldgen.placement.ContentReplacements;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.IntStream;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityLockableLoot;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.BlockStateContainer;
import net.minecraft.world.chunk.BlockStatePaletteHashMap;
import net.minecraft.world.chunk.BlockStatePaletteLinear;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IBlockStatePalette;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.SlotItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

@Mod.EventBusSubscriber(modid = ResourceDataPackLoader.MOD_ID) public final class ContentDisabledEvents {
    private static final int SWEEP_EVERY = 20;
    private static final int SECTION = 16;
    private static final EntityEquipmentSlot[] SLOTS = EntityEquipmentSlot.values();
    private static final Queue<Placed> PLACED = new ConcurrentLinkedQueue<>();

    private ContentDisabledEvents() {}

    @SubscribeEvent public static void onUse(PlayerInteractEvent.RightClickItem event) { ItemUseGate.cancel(event, held(event.getEntityPlayer(), event.getHand())); }

    @SubscribeEvent public static void onUseOn(PlayerInteractEvent.RightClickBlock event) { ItemUseGate.denyUse(event, held(event.getEntityPlayer(), event.getHand())); }

    @SubscribeEvent public static void onDig(PlayerInteractEvent.LeftClickBlock event) { ItemUseGate.cancel(event, held(event.getEntityPlayer(), event.getHand())); }

    @SubscribeEvent public static void onAttack(AttackEntityEvent event) { ItemUseGate.cancel(event, held(event.getEntityPlayer(), EnumHand.MAIN_HAND)); }

    @SubscribeEvent public static void onPlace(BlockEvent.EntityPlaceEvent event) { if (ContentDisabled.disabled(event.getPlacedBlock().getBlock(), event.getWorld())) { event.setCanceled(true); } }

    @SubscribeEvent public static void onPickup(EntityItemPickupEvent event) {
        if (!ContentDisabled.disabled(event.getItem().getItem(), event.getEntityPlayer().world)) { return; }
        event.setCanceled(true);
        event.getItem().setDead();
    }

    @SubscribeEvent public static void onJoin(EntityJoinWorldEvent event) {
        Entity entity = event.getEntity();
        World world = event.getWorld();
        if (entity instanceof EntityItem) {
            if (ContentDisabled.disabled(((EntityItem) entity).getItem(), world)) { event.setCanceled(true); }
            return;
        }
        if (world.isRemote || entity instanceof EntityPlayer || !ContentDisabled.any()) { return; }
        try { sweep(entity, world); }
        catch (RuntimeException ex) { ContentLog.LOGGER.debug("Could not clear disabled items out of {}: {}", entity.getClass().getName(), ex.getMessage()); }
    }

    @SubscribeEvent public static void onHarvest(BlockEvent.HarvestDropsEvent event) { event.getDrops().removeIf(ContentDisabled::disabled); }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        sweep(event.player.inventory, event.player.world);
        sweep(event.player.getInventoryEnderChest(), event.player.world);
        EnderStore.sweep(event.player);
    }

    @SubscribeEvent public static void onOpen(PlayerContainerEvent.Open event) {
        if (!ContentDisabled.any()) { return; }
        Container container = event.getContainer();
        World world = event.getEntityPlayer().world;
        boolean changed = false;
        for (Slot slot : container.inventorySlots) {
            ItemStack stack = slot.getStack();
            if (!ContentDisabled.disabled(stack, world)) { continue; }
            if (slot instanceof SlotItemHandler && !(((SlotItemHandler) slot).getItemHandler() instanceof IItemHandlerModifiable)) { slot.decrStackSize(stack.getCount()); }
            else { slot.putStack(ItemStack.EMPTY); }
            changed = true;
        }
        if (changed) { container.detectAndSendChanges(); }
    }

    @SubscribeEvent public static void onTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.world.isRemote || event.player.ticksExisted % SWEEP_EVERY != 0) { return; }
        sweep(event.player.inventory, event.player.world);
    }

    @SubscribeEvent public static void onChunk(ChunkEvent.Load event) {
        if (!ContentDisabled.any() || event.getWorld().isRemote) { return; }
        int[] placed = placed(event.getChunk());
        if (placed.length > 0) { PLACED.add(new Placed(event.getChunk(), placed)); }
        for (TileEntity tile : event.getChunk().getTileEntityMap().values()) {
            try { sweep(tile, event.getWorld()); }
            catch (RuntimeException ex) { ContentLog.LOGGER.debug("Could not clear disabled items out of {} at {}: {}", tile.getClass().getName(), tile.getPos(), ex.getMessage()); }
        }
    }

    @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        for (Placed next = PLACED.poll(); next != null; next = PLACED.poll()) { removePlaced(next.chunk, next.sections == null ? placed(next.chunk) : next.sections); }
    }

    private static int[] placed(Chunk chunk) {
        ExtendedBlockStorage[] sections = chunk.getBlockStorageArray();
        return IntStream.range(0, sections.length).filter(index -> sections[index] != Chunk.NULL_BLOCK_STORAGE && !sections[index].isEmpty() && holds(sections[index].getData())).toArray();
    }

    private static boolean holds(BlockStateContainer states) {
        IBlockStatePalette palette = states.palette;
        if (palette instanceof BlockStatePaletteLinear) {
            BlockStatePaletteLinear linear = (BlockStatePaletteLinear) palette;
            IBlockState[] held = linear.states;
            for (int index = 0; index < linear.arraySize; index++) {
                if (held[index] != null && ContentDisabled.disabled(held[index].getBlock())) { return true; }
            }
            return false;
        }
        if (palette instanceof BlockStatePaletteHashMap) {
            for (IBlockState state : ((BlockStatePaletteHashMap) palette).statePaletteMap) {
                if (state != null && ContentDisabled.disabled(state.getBlock())) { return true; }
            }
            return false;
        }
        return true;
    }

    private static void removePlaced(Chunk chunk, int[] sections) {
        World world = chunk.getWorld();
        if (!chunk.isLoaded() || world.getChunkProvider().getLoadedChunk(chunk.x, chunk.z) != chunk) { return; }
        int removed = 0;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        for (int index : sections) {
            ExtendedBlockStorage section = chunk.getBlockStorageArray()[index];
            if (section == Chunk.NULL_BLOCK_STORAGE) { continue; }
            int bottom = section.getYLocation();
            for (int y = 0; y < SECTION; y++) {
                for (int z = 0; z < SECTION; z++) {
                    for (int x = 0; x < SECTION; x++) {
                        IBlockState state = section.get(x, y, z);
                        if (!ContentDisabled.disabled(state.getBlock(), world) || ContentReplacements.replaces(world, state, bottom + y)) { continue; }
                        pos.setPos((chunk.x << 4) + x, bottom + y, (chunk.z << 4) + z);
                        world.removeTileEntity(pos);
                        world.setBlockState(pos, Blocks.AIR.getDefaultState(), BlockFlags.UPDATE_CLIENTS);
                        removed++;
                    }
                }
            }
        }
        if (removed > 0) { ContentLog.LOGGER.debug("Removed {} disabled block(s) from chunk {}, {} of dimension {}", removed, chunk.x, chunk.z, world.provider.getDimension()); }
    }

    private static boolean held(EntityPlayer player, EnumHand hand) {
        if (!ContentDisabled.disabled(player.getHeldItem(hand), player.world)) { return false; }
        if (!player.world.isRemote) { player.setHeldItem(hand, ItemStack.EMPTY); }
        return true;
    }

    private static void sweep(IInventory inventory, World world) { sweep(new InvWrapper(inventory), world); }

    private static void sweep(TileEntity tile, World world) {
        if (tile instanceof TileEntityLockableLoot && ((TileEntityLockableLoot) tile).lootTable != null) { return; }
        if (tile instanceof IInventory) {
            sweep((IInventory) tile, world);
            return;
        }
        sweepCapability(tile, world);
    }

    private static void sweep(Entity entity, World world) {
        if (entity instanceof EntityItemFrame) {
            EntityItemFrame frame = (EntityItemFrame) entity;
            if (ContentDisabled.disabled(frame.getDisplayedItem(), world)) { frame.setDisplayedItem(ItemStack.EMPTY); }
            return;
        }
        if (entity instanceof EntityLivingBase) {
            EntityLivingBase living = (EntityLivingBase) entity;
            for (EntityEquipmentSlot slot : SLOTS) {
                if (ContentDisabled.disabled(living.getItemStackFromSlot(slot), world)) { living.setItemStackToSlot(slot, ItemStack.EMPTY); }
            }
        }
        if (entity instanceof EntityVillager) { sweep(((EntityVillager) entity).getVillagerInventory(), world); }
        if (entity instanceof IInventory) { sweep((IInventory) entity, world); }
        sweepCapability(entity, world);
    }

    private static void sweepCapability(ICapabilityProvider holder, World world) {
        if (!holder.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null)) { return; }
        IItemHandler handler = holder.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null);
        if (handler != null) { sweep(handler, world); }
    }

    private static void sweep(IItemHandler handler, World world) {
        if (!ContentDisabled.any()) { return; }
        for (int slot = 0; slot < handler.getSlots(); slot++) {
            ItemStack stack = handler.getStackInSlot(slot);
            if (!ContentDisabled.disabled(stack, world)) { continue; }
            if (handler instanceof IItemHandlerModifiable) { ((IItemHandlerModifiable) handler).setStackInSlot(slot, ItemStack.EMPTY); }
            else { handler.extractItem(slot, stack.getCount(), false); }
        }
    }

    public static final class Populated implements IWorldGenerator {
        @Override public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator generator, IChunkProvider provider) {
            if (world.isRemote || !ContentDisabled.any()) { return; }
            for (int dx = 0; dx <= 1; dx++) {
                for (int dz = 0; dz <= 1; dz++) {
                    Chunk chunk = world.getChunkProvider().getLoadedChunk(chunkX + dx, chunkZ + dz);
                    if (chunk != null) { PLACED.add(new Placed(chunk, null)); }
                }
            }
        }
    }

    private static final class Placed {
        private final Chunk chunk;
        @Nullable private final int[] sections;

        private Placed(Chunk chunk, @Nullable int[] sections) {
            this.chunk = chunk;
            this.sections = sections;
        }
    }
}
