package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.environment.ContentCelestial;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.dimension.Travel;
import mctmods.resourcedatapackloader.common.util.entity.Players;
import mctmods.resourcedatapackloader.common.util.entity.SpawnPoints;
import mctmods.resourcedatapackloader.common.util.entity.Walking;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;
import mctmods.resourcedatapackloader.common.util.worldgen.GroundLevel;
import mctmods.resourcedatapackloader.core.integration.galacticraftcore.GcCamera;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.items.ItemHandlerHelper;

public final class GateEvents {
    private static final long QUIET_MILLIS = 2000L;
    private static final Map<UUID, Long> SPOKEN = PlayerLogout.track(new HashMap<>());
    private static final int TURN_BACK_TICKS = 60;
    private static final int TIMED_EVERY = 20;
    private static int ticks;
    private static final Map<UUID, TurnBack> TURNING = new HashMap<>();

    private GateEvents() {}

    public static void serverStopped() { TURNING.clear(); }

    @SubscribeEvent public static void onArrive(PlayerEvent.PlayerChangedDimensionEvent event) {
        EntityPlayerMP player = Players.serverPlayer(event.player);
        if (player == null) { return; }
        for (GateDef def : ContentGates.forDimension(event.toDim)) {
            if (ContentGates.admits(player, def)) { continue; }
            ContentGates.refuse(player, def);
            TURNING.put(player.getUniqueID(), new TurnBack(def, event.fromDim, event.toDim));
            return;
        }
    }

    @SubscribeEvent public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        if (ContentGates.timed() && ++ticks % TIMED_EVERY == 0) { timed(); }
        if (TURNING.isEmpty()) { return; }
        MinecraftServer server = Players.server();
        for (EntityPlayerMP player : Players.online(server)) {
            UUID id = player.getUniqueID();
            TurnBack back = TURNING.get(id);
            if (back == null) { continue; }
            if (player.dimension != back.to) {
                TURNING.remove(id);
                continue;
            }
            if (admitsAll(player, back.to)) {
                TURNING.remove(id);
                continue;
            }
            if (--back.ticks > 0) { continue; }
            TURNING.remove(id);
            turnBack(server, player, back);
        }
    }

    private static void timed() {
        MinecraftServer server = Players.server();
        GateStay.tick(server, TIMED_EVERY);
        GateLoot.track(server);
    }

    private static void turnBack(MinecraftServer server, EntityPlayerMP player, TurnBack back) {
        if (sendOut(server, player, back.from, back.to)) { ContentLog.LOGGER.warn("Gate {} could not send {} back from dimension {}", back.def.getKey(), player.getName(), back.to); }
        else { ContentLog.LOGGER.info("Gate {} sent {} back to dimension {}, reached without passing the gate", back.def.getKey(), player.getName(), player.dimension); }
    }

    static boolean sendOut(MinecraftServer server, EntityPlayerMP player, int fromDimension, int gated) {
        World from = worldOf(fromDimension);
        BlockPos spot = from == null ? null : landing(player, from, fromDimension);
        List<ItemStack> returned = new ArrayList<>();
        Entity vehicle = player.getRidingEntity();
        if (vehicle instanceof IInventory) {
            IInventory inventory = (IInventory) vehicle;
            for (int slot = 0; slot < inventory.getSizeInventory(); slot++) {
                ItemStack stack = inventory.getStackInSlot(slot);
                if (!stack.isEmpty() && !GateLoot.stays(player, stack)) { returned.add(inventory.removeStackFromSlot(slot)); }
            }
        }
        if (ContentCelestial.present()) { returned.addAll(GcCamera.chestCargo(player)); }
        player.dismountRidingEntity();
        boolean sent = spot != null && GenHeights.within(spot.getY(), GenHeights.floor(from, 1), GenHeights.ceiling(from, GenHeights.WORLD_TOP + 1)) && Travel.to(player, fromDimension, spot, player.rotationYaw, player.rotationPitch);
        if (!sent) {
            World overworld = server.getWorld(0);
            BlockPos home = ground(overworld, overworld.getSpawnPoint());
            Travel.to(player, 0, home, player.rotationYaw, player.rotationPitch);
        }
        if (vehicle != null && ContentCelestial.present()) { GcCamera.restore(player, vehicle); }
        for (ItemStack stack : returned) { ItemHandlerHelper.giveItemToPlayer(player, stack); }
        return player.dimension == gated;
    }

    @Nullable private static World worldOf(int dimension) { return DimensionManager.getWorld(dimension); }

    private static boolean admitsAll(EntityPlayerMP player, int dimension) {
        for (GateDef def : ContentGates.forDimension(dimension)) {
            if (!ContentGates.admits(player, def)) { return false; }
        }
        return true;
    }

    private static final class TurnBack {
        private final GateDef def;
        private final int from;
        private final int to;
        private int ticks = TURN_BACK_TICKS;

        private TurnBack(GateDef def, int from, int to) {
            this.def = def;
            this.from = from;
            this.to = to;
        }
    }

    @SubscribeEvent public static void onTravel(EntityTravelToDimensionEvent event) {
        EntityPlayerMP player = Players.serverPlayer(event.getEntity());
        if (player == null) { return; }
        List<GateDef> defs = ContentGates.forDimension(event.getDimension());
        for (GateDef def : defs) {
            if (ContentGates.admits(player, def)) { continue; }
            event.setCanceled(true);
            if (quiet(player)) { return; }
            ContentGates.refuse(player, def);
            if (def.safeReturn) { retreat(player); }
            return;
        }
    }

    @SubscribeEvent public static void onKill(LivingDeathEvent event) {
        EntityPlayerMP player = Players.serverPlayer(event.getSource().getTrueSource());
        if (player == null) { return; }
        ResourceLocation fallen = EntityList.getKey(event.getEntity());
        if (fallen == null) { return; }
        for (GateDef def : ContentGates.all().values()) {
            if (def.killed.isEmpty() && def.killedRank.isEmpty() || ContentGates.unlocked(player, def)) { continue; }
            if (!def.killed.isEmpty() && !MobStats.targets(Collections.singletonList(def.killed), event.getEntity())) { continue; }
            if (!def.killedRank.isEmpty() && !def.killedRank.equals(ContentRanks.rankOf(event.getEntity()))) { continue; }
            int slain = GateStorage.tally(player, def);
            if (slain < def.killedCount) { continue; }
            if (def.killedDrops.isEmpty()) {
                ContentGates.unlock(player, def, true);
                continue;
            }
            GateStorage.clearTally(player, def);
            reward(player, def);
        }
    }

    private static void reward(EntityPlayerMP player, GateDef def) {
        ItemStack key = ContentStacks.parse(def.registryName, def.killedDrops, 1);
        if (key.isEmpty()) { return; }
        Stacks.dropAt(player.world, player.posX, player.posY, player.posZ, key, 10);
    }

    private static void unlockOnItem(EntityPlayer player, ItemStack stack, Function<GateDef, String> key) {
        if (!(player instanceof EntityPlayerMP) || stack.isEmpty()) { return; }
        for (GateDef def : ContentGates.all().values()) {
            String wanted = key.apply(def);
            if (wanted.isEmpty() || ContentGates.unlocked(player, def)) { continue; }
            if (!Stacks.matches(ContentGates.stack(wanted), stack)) { continue; }
            ContentGates.unlock(player, def, true);
        }
    }

    @SubscribeEvent public static void onCraft(PlayerEvent.ItemCraftedEvent event) { unlockOnItem(event.player, event.crafting, def -> def.craft); }

    @SubscribeEvent public static void onSmelt(PlayerEvent.ItemSmeltedEvent event) { unlockOnItem(event.player, event.smelting, def -> def.smelt); }

    @SubscribeEvent public static void onPickup(EntityItemPickupEvent event) { unlockOnItem(event.getEntityPlayer(), event.getItem().getItem(), def -> def.pickup); }

    @SubscribeEvent public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!event.getWorld().isRemote) { unlockOnItem(event.getEntityPlayer(), event.getItemStack(), def -> def.use); }
    }

    @SubscribeEvent public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        if (event.getWorld().isRemote || !(player instanceof EntityPlayerMP)) { return; }
        ItemStack held = event.getItemStack();
        if (held.isEmpty()) { return; }
        unlockOnItem(player, held, def -> def.use);
        BlockPos pos = event.getPos();
        Block clicked = event.getWorld().getBlockState(pos).getBlock();
        ResourceLocation name = clicked.getRegistryName();
        if (name == null) { return; }
        for (GateDef def : ContentGates.all().values()) {
            if (def.consume.isEmpty() || ContentGates.unlocked(player, def)) { continue; }
            if (!def.portalBlocks.isEmpty() && !def.portalBlocks.contains(name.toString())) { continue; }
            if (!Stacks.matches(ContentGates.stack(def.consume), held)) { continue; }
            if (held.getCount() < def.consumeCount) { continue; }
            if (!player.capabilities.isCreativeMode) { held.shrink(def.consumeCount); }
            ContentGates.unlock(player, def, true);
            event.setCanceled(true);
            return;
        }
    }

    @SubscribeEvent public static void onAdvancement(AdvancementEvent event) {
        EntityPlayer player = event.getEntityPlayer();
        if (!(player instanceof EntityPlayerMP)) { return; }
        ResourceLocation earned = event.getAdvancement().getId();
        for (GateDef def : ContentGates.all().values()) {
            if (def.advancement.isEmpty() || def.perPlayer()) { continue; }
            if (!def.advancement.equals(earned.toString())) { continue; }
            ContentGates.unlock(player, def, true);
        }
    }

    private static void retreat(EntityPlayerMP player) {
        BlockPos target = landing(player, player.world, player.dimension);
        Vec3d feet = Walking.feet(target);
        player.setPositionAndUpdate(feet.x, feet.y, feet.z);
    }

    private static BlockPos landing(EntityPlayerMP player, World world, int dimension) {
        BlockPos bed = SpawnPoints.working(player, world, player.getBedLocation(dimension), dimension);
        return ground(world, bed == null ? world.getSpawnPoint() : bed);
    }

    private static BlockPos ground(World world, BlockPos target) { return new BlockPos(target.getX(), GroundLevel.inWindow(world, target).getY(), target.getZ()); }

    private static boolean quiet(EntityPlayerMP player) {
        long now = System.currentTimeMillis();
        Long last = SPOKEN.get(player.getUniqueID());
        if (last != null && now - last < QUIET_MILLIS) { return true; }
        SPOKEN.put(player.getUniqueID(), now);
        return false;
    }
}
