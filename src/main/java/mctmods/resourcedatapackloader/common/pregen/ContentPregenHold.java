package mctmods.resourcedatapackloader.common.pregen;

import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.ContentServer;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.welcome.ContentWelcome;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentTerrain;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundClearTitlesPacket;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.clock.ClockNetworkState;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.EntityTeleportEvent;
import net.neoforged.neoforge.event.entity.EntityTravelToDimensionEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

public final class ContentPregenHold {
    private static final String HELD_MODE = "rdplPregenHeldMode";
    private static final Map<UUID, Held> HELD = new ConcurrentHashMap<>();
    @Nullable private static ScheduledExecutorService flasher;
    static volatile String progress = "";
    private static volatile String lastSaid = "";
    private static final AtomicLong BEATS = new AtomicLong();
    static long heldDayTime = -1L;

    private ContentPregenHold() {}

    private static final class Held {
        private final ServerPlayer player;
        private final GameType before;
        private final String warning;
        private ResourceKey<Level> dimension;
        private double x;
        private double y;
        private double z;
        private float yaw;
        private float pitch;

        private Held(ServerPlayer player, GameType before) {
            this.player = player;
            this.before = before;
            this.warning = ContentPregenProgress.defaulted("pregenSpectatingSays", Config.chunks.pregenSpectatingSays(), Config.PREGEN_SPECTATING, "rdpl.pregen.spectating", player);
            rebase(player);
        }

        private void rebase(ServerPlayer player) {
            this.dimension = player.level().dimension();
            this.x = player.getX();
            this.y = player.getY();
            this.z = player.getZ();
            this.yaw = player.getYRot();
            this.pitch = player.getXRot();
        }

        private boolean strayed(ServerPlayer player) {
            double dx = player.getX() - x;
            double dy = player.getY() - y;
            double dz = player.getZ() - z;
            return dx * dx + dy * dy + dz * dz > 1.0E-4D;
        }
    }

    public static void tellBar(MinecraftServer server, String said) {
        if (said.isEmpty()) { return; }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) { sendBar(player, said); }
    }

    private static void sendBar(ServerPlayer player, String said) {
        if (!RDPLNetwork.sendBar(player, said)) { player.connection.send(new ClientboundSetActionBarTextPacket(Component.literal(said).withStyle(ChatFormatting.YELLOW))); }
    }

    static Holder<WorldClock> overworldClock(MinecraftServer server) { return server.registryAccess().lookupOrThrow(Registries.WORLD_CLOCK).getOrThrow(WorldClocks.OVERWORLD); }

    private static ClientboundSetTimePacket stillSky(MinecraftServer server) { return new ClientboundSetTimePacket(server.overworld().getGameTime(), Map.of(overworldClock(server), new ClockNetworkState(heldDayTime, 0.0F, 0.0F))); }

    static void freezeSky(MinecraftServer server) {
        ClientboundSetTimePacket still = stillSky(server);
        for (Held held : HELD.values()) { held.player.connection.send(still); }
    }

    public static void anchored(ServerPlayer player) {
        Held held = HELD.get(player.getUUID());
        if (held != null) { held.rebase(player); }
    }

    public static void holdEveryone(MinecraftServer server, boolean fog) { for (ServerPlayer player : server.getPlayerList().getPlayers()) { hold(player, fog); } }

    private static void hold(ServerPlayer player, boolean fog) {
        if (HELD.containsKey(player.getUUID())) { return; }
        CompoundTag data = player.getPersistentData();
        GameType before = data.contains(HELD_MODE) ? GameType.byId(data.getIntOr(HELD_MODE, 0)) : player.gameMode.getGameModeForPlayer();
        data.putInt(HELD_MODE, before.getId());
        Held held = new Held(player, before);
        HELD.put(player.getUUID(), held);
        player.setGameMode(GameType.SPECTATOR);
        RDPLNetwork.sendHold(player, true, held.warning, fog);
        if (!RDPLNetwork.reaches(player)) { flash(player, held); }
        player.connection.send(stillSky(player.level().getServer()));
        startFlashing();
    }

    private static synchronized void startFlashing() {
        if (flasher != null) { return; }
        BEATS.set(0L);
        lastSaid = "";
        flasher = Executors.newSingleThreadScheduledExecutor(run -> {
            Thread beat = new Thread(run, "RDPL pregen spectator titles");
            beat.setDaemon(true);
            return beat;
        });
        flasher.scheduleAtFixedRate(ContentPregenHold::flashHeld, 250L, 250L, TimeUnit.MILLISECONDS);
    }

    private static synchronized void stopFlashing() {
        if (flasher == null) { return; }
        flasher.shutdown();
        flasher = null;
    }

    private static void flashHeld() {
        String said = progress;
        long beat = BEATS.getAndIncrement();
        boolean titles = beat % 6L == 0L;
        boolean keepAlive = beat % 6L == 0L;
        boolean changed = !said.isEmpty() && !said.equals(lastSaid);
        if (changed) { lastSaid = said; }
        for (Held held : HELD.values()) {
            if (titles && !RDPLNetwork.reaches(held.player)) { flash(held.player, held); }
            if (changed || (keepAlive && !said.isEmpty())) { sendBar(held.player, said); }
        }
    }

    static void holdTick(MinecraftServer server) {
        if (HELD.isEmpty()) { return; }
        if (!ContentPregen.busy()) {
            int stranded = 0;
            for (UUID id : HELD.keySet()) {
                if (!ContentIntroPlay.reading(id) && server.getPlayerList().getPlayer(id) != null) { stranded++; }
            }
            if (stranded > 0) {
                ContentLog.LOGGER.warn("{} player(s) were still held as spectators with no land being made, so they are released now; the release at the end of the run was missed", stranded);
                releaseEveryone(server, true);
                return;
            }
        }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            Held held = HELD.get(player.getUUID());
            if (held == null) { continue; }
            if (!player.level().dimension().equals(held.dimension)) { held.rebase(player); }
            else if (held.strayed(player)) { player.connection.teleport(held.x, held.y, held.z, held.yaw, held.pitch); }
        }
    }

    private static void flash(ServerPlayer player, Held held) {
        if (held.warning.isEmpty()) { return; }
        Says.title(player, 0, 15, 10, "", held.warning, ChatFormatting.RED);
    }

    public static void tell(MinecraftServer server, ChatFormatting color, String said, boolean finished) {
        Says.tellAll(server, CardIds.PREGEN_ENDED, color, said);
        if (!finished) { return; }
        ContentControl.runSpec(ContentControl.CHUNKS, ContentControl.PREGEN_RUNS, "").run(server, "The pregeneration", Collections.emptyMap());
        ScriptEventHandlers.pregenDone(server);
    }

    public static void releaseEveryone(MinecraftServer server, boolean welcomed) {
        if (HELD.isEmpty()) { return; }
        stopFlashing();
        int released = 0;
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            Held held = HELD.get(player.getUUID());
            if (held == null) { continue; }
            if (ContentIntroPlay.reading(player.getUUID())) {
                RDPLNetwork.introLandMade(player);
                continue;
            }
            HELD.remove(player.getUUID());
            release(player, held);
            if (welcomed) { ContentWelcome.welcome(player); }
            released++;
        }
        HELD.keySet().removeIf(id -> server.getPlayerList().getPlayer(id) == null);
        if (released > 0) { ContentLog.LOGGER.info("Released {} player(s) held while the land was made, back to {}", released, ContentServer.worldGameMode().isEmpty() ? "the mode they had" : ContentServer.worldGameMode()); }
    }

    public static boolean releaseAfterIntro(ServerPlayer player) {
        if (ContentPregen.landBeingMade()) { return false; }
        Held held = HELD.remove(player.getUUID());
        if (held == null) { return false; }
        release(player, held);
        ContentWelcome.welcome(player);
        return true;
    }

    private static void release(ServerPlayer player, Held held) {
        String mode = Settings.lower(ContentServer.worldGameMode());
        GameType asked = ContentTerrain.HARDCORE.equals(mode) ? GameType.SURVIVAL : GameType.byName(mode, null);
        player.setGameMode(asked == null ? held.before : asked);
        player.getPersistentData().remove(HELD_MODE);
        player.setPortalCooldown(100);
        player.connection.send(player.level().getServer().clockManager().createFullSyncPacket());
        RDPLNetwork.sendHold(player, false, "", false);
        player.connection.send(new ClientboundClearTitlesPacket(true));
    }

    static void forgetHeld() {
        HELD.clear();
        stopFlashing();
    }

    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        ContentPregenDimensions.startWhenEntered(player.level().getServer(), player.level().dimension());
        if (ContentPregen.pendingStart != null) {
            if (ContentPregen.startTick < 0) { ContentPregen.startTick = player.level().getServer().getTickCount() + 60; }
            heldDayTime = player.level().getServer().overworld().getOverworldClockTime();
            hold(player, true);
            return;
        }
        if (ContentPregen.running == null) { return; }
        hold(player, true);
        String said = progress;
        if (!said.isEmpty()) { Says.tell(player, CardIds.PREGEN_RUNNING, ChatFormatting.YELLOW, said); }
    }

    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        Held held = HELD.remove(player.getUUID());
        if (HELD.isEmpty()) { stopFlashing(); }
        if (held != null) { release(player, held); }
    }

    public static void onTravel(EntityTravelToDimensionEvent event) { if (ContentPregen.busy()) { event.setCanceled(true); } }

    public static void onTeleport(EntityTeleportEvent event) { if (ContentPregen.busy() && (event instanceof EntityTeleportEvent.EnderPearl || event instanceof EntityTeleportEvent.EnderEntity || event instanceof EntityTeleportEvent.ItemConsumption)) { event.setCanceled(true); } }

    public static boolean welcomesNow(ServerPlayer player) { return !ContentPregen.busy() && !HELD.containsKey(player.getUUID()); }

    public static void fallInstantly(ServerLevel level, BlockPos pos, BlockState state) {
        int floor = level.getMinY();
        if (!FallingBlock.isFree(level.getBlockState(pos.below())) || pos.getY() < floor) { return; }
        level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
        BlockPos below = pos.below();
        while (FallingBlock.isFree(level.getBlockState(below)) && below.getY() > floor) { below = below.below(); }
        if (below.getY() > floor) { level.setBlockAndUpdate(below.above(), state); }
    }
}
