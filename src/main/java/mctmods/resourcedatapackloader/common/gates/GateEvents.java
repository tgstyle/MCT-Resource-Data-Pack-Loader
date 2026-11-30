package mctmods.resourcedatapackloader.common.gates;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.dimension.Travel;
import mctmods.resourcedatapackloader.common.util.loot.Stacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.registries.ForgeRegistries;

public final class GateEvents {
    private static final long QUIET_MILLIS = 2000L;
    private static final Map<UUID, Long> SPOKEN = PlayerLogout.track(new HashMap<>());
    private static final int TIMED_EVERY = 20;
    private static final int DROP_DELAY = 10;
    private static final int TURN_BACK_TICKS = 60;
    private static final Map<UUID, TurnBack> TURNING = new HashMap<>();
    private static int ticks;

    private GateEvents() {}

    public static void serverStopped() { TURNING.clear(); }

    public static void onArrive(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        for (GateDef def : ContentGates.forDimension(event.getTo().location())) {
            if (ContentGates.admits(player, def)) { continue; }
            ContentGates.refuse(player, def);
            TURNING.put(player.getUUID(), new TurnBack(def, event.getFrom(), event.getTo()));
            return;
        }
    }

    private static boolean admitsAll(ServerPlayer player, ResourceKey<Level> dimension) {
        for (GateDef def : ContentGates.forDimension(dimension.location())) {
            if (!ContentGates.admits(player, def)) { return false; }
        }
        return true;
    }

    private static void turnBack(MinecraftServer server, ServerPlayer player, TurnBack back) {
        ServerLevel from = server.getLevel(back.from);
        sendOut(server, player, from == null ? server.overworld() : from);
        if (player.level().dimension().equals(back.to)) { ContentLog.LOGGER.warn("Gate {} could not send {} back from dimension {}", back.def.key(), player.getName().getString(), back.to.location()); }
        else { ContentLog.LOGGER.info("Gate {} sent {} back to dimension {}, reached without passing the gate", back.def.key(), player.getName().getString(), player.level().dimension().location()); }
    }

    private static final class TurnBack {
        private final GateDef def;
        private final ResourceKey<Level> from;
        private final ResourceKey<Level> to;
        private int ticks = TURN_BACK_TICKS;

        private TurnBack(GateDef def, ResourceKey<Level> from, ResourceKey<Level> to) {
            this.def = def;
            this.from = from;
            this.to = to;
        }
    }

    public static void onTravel(EntityTravelToDimensionEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        for (GateDef def : ContentGates.forDimension(event.getDimension().location())) {
            if (ContentGates.admits(player, def)) { continue; }
            event.setCanceled(true);
            ContentLog.LOGGER.debug("Gate {} turned {} back from {}", def.key(), player.getName().getString(), def.dimension());
            if (quiet(player)) { return; }
            ContentGates.refuse(player, def);
            if (def.safeReturn()) { retreat(player); }
            return;
        }
    }

    public static void onKill(LivingDeathEvent event) {
        if (!(event.getSource().getEntity() instanceof ServerPlayer player)) { return; }
        for (GateDef def : ContentGates.all()) {
            if (def.killed().isEmpty() && def.killedRank().isEmpty() || ContentGates.unlocked(player, def)) { continue; }
            if (!def.killed().isEmpty() && !MobStats.targets(List.of(def.killed()), event.getEntity())) { continue; }
            if (!def.killedRank().isEmpty() && !def.killedRank().equals(ContentRanks.rankOf(event.getEntity()))) { continue; }
            int slain = GateStorage.tally(player, def);
            if (slain < def.killedCount()) { continue; }
            if (def.killedDrops().isEmpty()) {
                ContentGates.unlock(player, def, true);
                continue;
            }
            GateStorage.clearTally(player, def);
            reward(player, def);
        }
    }

    private static void reward(ServerPlayer player, GateDef def) {
        ItemStack key = ContentStacks.parse(def.key(), def.killedDrops(), 1);
        if (key.isEmpty()) { return; }
        Stacks.dropAt(player.level(), player.getX(), player.getY(), player.getZ(), key, DROP_DELAY);
    }

    private static void unlockOnItem(Player player, ItemStack stack, Function<GateDef, String> key) {
        if (!(player instanceof ServerPlayer server) || stack.isEmpty()) { return; }
        for (GateDef def : ContentGates.all()) {
            String wanted = key.apply(def);
            if (wanted.isEmpty() || ContentGates.unlocked(server, def)) { continue; }
            if (!ContentStacks.matches(stack, ContentGates.stack(wanted))) { continue; }
            ContentGates.unlock(server, def, true);
        }
    }

    public static void onCraft(PlayerEvent.ItemCraftedEvent event) { unlockOnItem(event.getEntity(), event.getCrafting(), GateDef::craft); }

    public static void onSmelt(PlayerEvent.ItemSmeltedEvent event) { unlockOnItem(event.getEntity(), event.getSmelting(), GateDef::smelt); }

    public static void onPickup(EntityItemPickupEvent event) { unlockOnItem(event.getEntity(), event.getItem().getItem(), GateDef::pickup); }

    public static void onUse(PlayerInteractEvent.RightClickItem event) {
        if (!event.getLevel().isClientSide()) { unlockOnItem(event.getEntity(), event.getItemStack(), GateDef::use); }
    }

    public static void onRightClick(PlayerInteractEvent.RightClickBlock event) {
        if (event.getLevel().isClientSide() || !(event.getEntity() instanceof ServerPlayer player)) { return; }
        ItemStack held = event.getItemStack();
        if (held.isEmpty()) { return; }
        unlockOnItem(player, held, GateDef::use);
        Block clicked = event.getLevel().getBlockState(event.getPos()).getBlock();
        String name = String.valueOf(ForgeRegistries.BLOCKS.getKey(clicked));
        for (GateDef def : ContentGates.all()) {
            if (def.consume().isEmpty() || ContentGates.unlocked(player, def)) { continue; }
            if (!def.portalBlocks().isEmpty() && !def.portalBlocks().contains(name)) { continue; }
            if (!ContentStacks.matches(held, ContentGates.stack(def.consume()))) { continue; }
            if (held.getCount() < def.consumeCount()) { continue; }
            if (!player.isCreative()) { held.shrink(def.consumeCount()); }
            ContentGates.unlock(player, def, true);
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.SUCCESS);
            return;
        }
    }

    public static void onAdvancement(AdvancementEvent.AdvancementEarnEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        String earned = event.getAdvancement().getId().toString();
        for (GateDef def : ContentGates.all()) {
            if (def.advancement().isEmpty() || def.perPlayer() || !def.advancement().equals(earned)) { continue; }
            ContentGates.unlock(player, def, true);
        }
    }

    public static void onTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        if (ContentGates.timed() && ++ticks % TIMED_EVERY == 0) {
            GateStay.tick(event.getServer(), TIMED_EVERY);
            GateLoot.track(event.getServer());
        }
        if (TURNING.isEmpty()) { return; }
        MinecraftServer server = event.getServer();
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            TurnBack back = TURNING.get(player.getUUID());
            if (back == null) { continue; }
            if (!player.level().dimension().equals(back.to) || admitsAll(player, back.to)) {
                TURNING.remove(player.getUUID());
                continue;
            }
            if (--back.ticks > 0) { continue; }
            TURNING.remove(player.getUUID());
            turnBack(server, player, back);
        }
    }

    static void sendOut(MinecraftServer server, ServerPlayer player, ServerLevel level) {
        BlockPos spot = landing(player, level);
        List<ItemStack> returned = new ArrayList<>();
        if (player.getVehicle() instanceof Container inventory) {
            for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
                ItemStack stack = inventory.getItem(slot);
                if (!stack.isEmpty() && !GateLoot.stays(player, stack)) { returned.add(inventory.removeItemNoUpdate(slot)); }
            }
        }
        player.stopRiding();
        if (!Travel.to(player, level, spot, player.getYRot(), player.getXRot())) {
            ServerLevel overworld = server.overworld();
            BlockPos home = ContentDimensions.landing(overworld, overworld.getSharedSpawnPos(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES);
            Travel.to(player, overworld, home, player.getYRot(), player.getXRot());
        }
        for (ItemStack stack : returned) { ItemHandlerHelper.giveItemToPlayer(player, stack); }
    }

    private static BlockPos landing(ServerPlayer player, ServerLevel level) {
        BlockPos bed = safeBed(player, level);
        return ContentDimensions.landing(level, bed == null ? level.getSharedSpawnPos() : bed, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES);
    }

    private static void retreat(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        BlockPos feet = landing(player, level);
        Vec3 stand = Vec3.atBottomCenterOf(feet);
        player.teleportTo(level, stand.x, stand.y, stand.z, player.getYRot(), player.getXRot());
    }

    @Nullable private static BlockPos safeBed(ServerPlayer player, ServerLevel level) {
        BlockPos bed = player.getRespawnPosition();
        if (bed == null || !player.getRespawnDimension().equals(level.dimension())) { return null; }
        BlockState state = level.getBlockState(bed);
        if (state.getBlock() instanceof BedBlock) { return BedBlock.findStandUpPosition(EntityType.PLAYER, level, bed, state.getValue(BedBlock.FACING), player.getRespawnAngle()).map(BlockPos::containing).orElse(null); }
        if (state.getBlock() instanceof RespawnAnchorBlock && state.getValue(RespawnAnchorBlock.CHARGE) > 0) { return RespawnAnchorBlock.findStandUpPosition(EntityType.PLAYER, level, bed).map(BlockPos::containing).orElse(null); }
        if (!player.isRespawnForced()) { return null; }
        BlockState above = level.getBlockState(bed.above());
        return state.getBlock().isPossibleToRespawnInThis(state) && above.getBlock().isPossibleToRespawnInThis(above) ? bed : null;
    }

    private static boolean quiet(ServerPlayer player) {
        long now = System.currentTimeMillis();
        Long last = SPOKEN.get(player.getUUID());
        if (last != null && now - last < QUIET_MILLIS) { return true; }
        SPOKEN.put(player.getUUID(), now);
        return false;
    }
}
