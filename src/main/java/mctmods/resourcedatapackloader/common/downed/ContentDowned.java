package mctmods.resourcedatapackloader.common.downed;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.DownDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;

public final class ContentDowned {
    private static final Map<UUID, State> DOWNED = new HashMap<>();
    private static final int EFFECT_EVERY = 20;
    private static final int EFFECT_TICKS = 60;
    private static final double REACH_SQUARED = 4.0D;
    private static final double MOVE_SQUARED = 1.0E-4D;
    private static final double MOVE_TOLERANCE = 0.01D;
    private static boolean armed;
    private static boolean bleeding;

    private ContentDowned() {}

    private static final class State {
        final DownDef down;
        final String side;
        final UUID by;
        final DamageSource cause;
        int left;
        int reviving;
        Level level;
        double x;
        double y;
        double z;

        State(DownDef down, String side, UUID by, DamageSource cause, ServerPlayer player) {
            this.down = down;
            this.side = side;
            this.by = by;
            this.cause = cause;
            this.left = down.seconds() * SharedConstants.TICKS_PER_SECOND;
            pin(player);
        }

        void pin(ServerPlayer player) {
            this.level = player.level();
            this.x = player.getX();
            this.y = player.getY();
            this.z = player.getZ();
        }
    }

    public static void load() {
        if (armed) { return; }
        for (TeamDef def : ContentTeams.all().values()) {
            if (def.down() == null) { continue; }
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onDeath);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onAttack);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onStrike);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onDig);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onUse);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onItem);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onTouch);
            MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGH, ContentDowned::onTouchAt);
            MinecraftForge.EVENT_BUS.addListener(ContentDowned::onLogout);
            MinecraftForge.EVENT_BUS.addListener(ContentDowned::onRespawn);
            MinecraftForge.EVENT_BUS.addListener(ContentDowned::onTick);
            armed = true;
            return;
        }
    }

    private static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) { return; }
        if (DOWNED.remove(player.getUUID()) != null || event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) { return; }
        TeamDef def = ContentTeams.defOf(player);
        if (def == null || def.down() == null) { return; }
        event.setCanceled(true);
        player.setHealth(1.0F);
        player.stopRiding();
        Entity by = event.getSource().getEntity();
        DOWNED.put(player.getUUID(), new State(def.down(), def.name(), by == null ? null : by.getUUID(), event.getSource(), player));
        effects(player);
        ContentLog.LOGGER.info("{} is downed and bleeds out in {} seconds", player.getGameProfile().getName(), def.down().seconds());
        Says.tell(player, CardIds.DOWNED, def.color(), def.down().says().replace("{seconds}", String.valueOf(def.down().seconds())));
        CardEvents.downed(player);
        ScriptEventHandlers.playerDowned(player, by);
    }

    private static void onAttack(LivingAttackEvent event) {
        if (bleeding || DOWNED.isEmpty() || event.getEntity().level().isClientSide()) { return; }
        Entity by = event.getSource().getEntity();
        if (downed(by)) { event.setCanceled(true); }
        else if (!event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY) && downed(event.getEntity())) { event.setCanceled(true); }
    }

    private static void onStrike(AttackEntityEvent event) { refuse(event, event.getEntity()); }

    private static void onDig(PlayerInteractEvent.LeftClickBlock event) { refuse(event, event.getEntity()); }

    private static void onUse(PlayerInteractEvent.RightClickBlock event) { refuse(event, event.getEntity()); }

    private static void onItem(PlayerInteractEvent.RightClickItem event) { refuse(event, event.getEntity()); }

    private static void onTouch(PlayerInteractEvent.EntityInteract event) { refuse(event, event.getEntity()); }

    private static void onTouchAt(PlayerInteractEvent.EntityInteractSpecific event) { refuse(event, event.getEntity()); }

    private static void refuse(Event event, Player player) { if (downed(player)) { event.setCanceled(true); } }

    private static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && downed(player)) { kill(player); }
    }

    private static boolean downed(@Nullable Entity entity) { return entity != null && DOWNED.containsKey(entity.getUUID()); }

    private static void onRespawn(PlayerEvent.PlayerRespawnEvent event) { DOWNED.remove(event.getEntity().getUUID()); }

    private static void onTick(TickEvent.ServerTickEvent event) {
        if (DOWNED.isEmpty() || event.phase != TickEvent.Phase.END) { return; }
        MinecraftServer server = event.getServer();
        for (Map.Entry<UUID, State> one : new ArrayList<>(DOWNED.entrySet())) { step(server, one.getKey(), one.getValue()); }
    }

    private static void step(MinecraftServer server, UUID id, State state) {
        ServerPlayer player = server.getPlayerList().getPlayer(id);
        if (player == null || !player.isAlive() || player.getHealth() <= 0.0F) {
            DOWNED.remove(id);
            return;
        }
        if (state.left <= 0) {
            kill(player);
            return;
        }
        state.left--;
        if (player.getHealth() > 1.0F) { player.setHealth(1.0F); }
        hold(player, state);
        if (state.left % EFFECT_EVERY == 0) { effects(player); }
        ServerPlayer reviver = reviver(server, player, state);
        if (reviver == null) {
            state.reviving = 0;
            return;
        }
        state.reviving++;
        if (state.reviving >= state.down.reviveSeconds() * SharedConstants.TICKS_PER_SECOND) { revive(player, state, reviver); }
    }

    public static void clear(MinecraftServer server) {
        if (DOWNED.isEmpty()) { return; }
        for (UUID id : new ArrayList<>(DOWNED.keySet())) {
            DOWNED.remove(id);
            ServerPlayer player = server.getPlayerList().getPlayer(id);
            if (player == null) { continue; }
            player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            player.removeEffect(MobEffects.GLOWING);
            player.setHealth(player.getMaxHealth());
        }
    }

    @Nullable private static ServerPlayer reviver(MinecraftServer server, ServerPlayer down, State state) {
        for (ServerPlayer near : server.getPlayerList().getPlayers()) {
            if (near == down || !near.isShiftKeyDown() || near.isSpectator() || near.level() != down.level() || downed(near) || near.distanceToSqr(down) > REACH_SQUARED) { continue; }
            TeamDef def = ContentTeams.defOf(near);
            if (def != null && def.name().equals(state.side)) { return near; }
        }
        return null;
    }

    private static void revive(ServerPlayer player, State state, ServerPlayer reviver) {
        DOWNED.remove(player.getUUID());
        player.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
        player.removeEffect(MobEffects.GLOWING);
        player.setHealth(player.getMaxHealth() / 2.0F);
        ContentLog.LOGGER.info("{} is revived", player.getGameProfile().getName());
        TeamDef def = ContentTeams.named(state.side);
        Says.tell(player, CardIds.REVIVED, def == null ? ChatFormatting.WHITE : def.color(), state.down.revivedSays());
        ContentScoring.revived(reviver);
        CardEvents.revived(player);
        ScriptEventHandlers.playerRevived(player, reviver);
    }

    private static void kill(ServerPlayer player) {
        State state = DOWNED.get(player.getUUID());
        if (state != null && state.down.bleedAsCause()) {
            bleedAs(player, state.cause);
            return;
        }
        Entity by = state == null || state.by == null ? null : attacker(player.serverLevel().getServer(), state.by);
        bleeding = true;
        try { player.hurt(new DamageSource(player.damageSources().fellOutOfWorld().typeHolder(), by), Float.MAX_VALUE); }
        finally { bleeding = false; }
    }

    private static void bleedAs(ServerPlayer player, DamageSource source) {
        bleeding = true;
        try {
            player.hurt(source, Float.MAX_VALUE);
            if (player.isAlive() && player.getHealth() > 0.0F) {
                player.setHealth(0.0F);
                player.die(source);
            }
        }
        finally { bleeding = false; }
    }

    private static Entity attacker(MinecraftServer server, UUID id) {
        for (ServerLevel level : server.getAllLevels()) {
            Entity found = level.getEntity(id);
            if (found != null) { return found; }
        }
        return null;
    }

    private static void hold(ServerPlayer player, State state) {
        player.stopRiding();
        player.stopFallFlying();
        if (player.level() != state.level) {
            state.pin(player);
            return;
        }
        if (player.getY() < state.y) { state.y = player.getY(); }
        double dx = player.getX() - state.x;
        double dz = player.getZ() - state.z;
        if (dx * dx + dz * dz <= MOVE_SQUARED && player.getY() <= state.y + MOVE_TOLERANCE) { return; }
        player.connection.teleport(state.x, state.y, state.z, player.getYRot(), player.getXRot());
        player.setDeltaMovement(0.0D, Math.min(player.getDeltaMovement().y, 0.0D), 0.0D);
    }

    private static void effects(ServerPlayer player) {
        hold(player, MobEffects.MOVEMENT_SLOWDOWN, 6);
        hold(player, MobEffects.GLOWING, 0);
    }

    private static void hold(ServerPlayer player, MobEffect effect, int amplifier) { player.addEffect(new MobEffectInstance(effect, EFFECT_TICKS, amplifier, false, false)); }
}
