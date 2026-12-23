package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.anvils.ContentAnvils;
import mctmods.resourcedatapackloader.common.blocks.IContentTnt;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityApply;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityBars;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityBehavior;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityParser;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityPhases;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityWatch;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentMobExperience;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.entities.spawning.EntitySwap;
import mctmods.resourcedatapackloader.common.entities.spawning.SpawnSwaps;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.TeamDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.sounds.ContentSounds;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.entity.Goals;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.Compat;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.EntityTeleportEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.neoforge.event.entity.living.LivingExperienceDropEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingKnockBackEvent;
import net.neoforged.neoforge.event.entity.living.MobDespawnEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

public final class ContentEntities {
    static final Map<Identifier, EntityVariantDef> DEFS = new LinkedHashMap<>();
    public static final Map<EntityType<?>, EntityVariantDef> BY_TYPE = new IdentityHashMap<>();
    static final Map<EntityType<?>, EntityType<?>> BASES = new IdentityHashMap<>();
    static final Map<Identifier, EntityType<?>> TYPES = new LinkedHashMap<>();
    @Nullable static EntityType<ReturningThrow> returningThrow;
    @Nullable static EntityType<PullingHand> pullingHand;
    private static final Map<String, Identifier> TEXTURES = new LinkedHashMap<>();
    private static final String BORN = "rdplBorn";
    private static final String CALM = "rdplCalmAt";
    private static final String CRIED = "rdplCried";
    private static final int ROUSED = 60;
    private static final long CALM_STEP = 10L;
    private static final ThreadLocal<Boolean> SPAWNER = ThreadLocal.withInitial(() -> Boolean.FALSE);
    public static final int AMBIENT = 0;
    public static final int HURT = 1;
    public static final int DEATH = 2;
    public static final int TARGET = 3;
    public static final int EXPLODE = 4;
    public static final int THROW = 5;
    private static final Map<String, SoundEvent> SOUNDS = new HashMap<>();
    private static final Map<String, List<String>> IMMUNITIES = Map.ofEntries(
            Map.entry("fall", List.of("minecraft:fall")), Map.entry("drown", List.of("minecraft:drown")), Map.entry("explosion", List.of("minecraft:explosion", "minecraft:bad_respawn_point")),
            Map.entry("explosion.player", List.of("minecraft:player_explosion")), Map.entry("magic", List.of("minecraft:magic")), Map.entry("indirectmagic", List.of("minecraft:indirect_magic")),
            Map.entry("cactus", List.of("minecraft:cactus")), Map.entry("lava", List.of("minecraft:lava")), Map.entry("wither", List.of("minecraft:wither")),
            Map.entry("starve", List.of("minecraft:starve")), Map.entry("anvil", List.of("minecraft:falling_anvil")), Map.entry("inwall", List.of("minecraft:in_wall", "minecraft:outside_border")),
            Map.entry("fire", List.of("minecraft:in_fire", "minecraft:on_fire", "minecraft:campfire")), Map.entry("infire", List.of("minecraft:in_fire", "minecraft:campfire")), Map.entry("onfire", List.of("minecraft:on_fire", "minecraft:unattributed_fireball")),
            Map.entry("fireball", List.of("minecraft:fireball")), Map.entry("lightning", List.of("minecraft:lightning_bolt")), Map.entry("lightningbolt", List.of("minecraft:lightning_bolt")),
            Map.entry("cramming", List.of("minecraft:cramming")), Map.entry("freeze", List.of("minecraft:freeze")), Map.entry("dryout", List.of("minecraft:dry_out")),
            Map.entry("sweetberry", List.of("minecraft:sweet_berry_bush")), Map.entry("hotfloor", List.of("minecraft:hot_floor")), Map.entry("fallingblock", List.of("minecraft:falling_block")),
            Map.entry("outofworld", List.of("minecraft:out_of_world", "minecraft:generic_kill")), Map.entry("void", List.of("minecraft:out_of_world")), Map.entry("dragonbreath", List.of("minecraft:dragon_breath")),
            Map.entry("thorns", List.of("minecraft:thorns")), Map.entry("arrow", List.of("minecraft:arrow")), Map.entry("thrown", List.of("minecraft:thrown")),
            Map.entry("flyintowall", List.of("minecraft:fly_into_wall")), Map.entry("fireworks", List.of("minecraft:fireworks")), Map.entry("mob", List.of("minecraft:mob_attack", "minecraft:mob_attack_no_aggro", "minecraft:mob_projectile", "minecraft:wither_skull", "minecraft:spit")),
            Map.entry("player", List.of("minecraft:player_attack")), Map.entry("generic", List.of("minecraft:generic")));
    private static final int ENGAGE_EVERY = 100;
    private static int engageWatch;
    public static final Map<String, Integer> FELL_TO = new LinkedHashMap<>();
    @Nullable private static LivingEntity struck;
    private static long struckAt;
    @Nullable private static EntityVariantDef struckBy;
    private static final Set<Identifier> PACED = new LinkedHashSet<>();

    private ContentEntities() {}

    public static void load() {
        DEFS.clear();
        if (!Config.content.entities()) { return; }
        Json.eachFile(PackManager.ENTITIES, "entity file", (key, contents) -> {
            EntityVariantDef def = ContentEntityParser.parse(key, contents);
            if (def == null) { return; }
            if (!ContentRegistry.available(def.requires(), key)) {
                ContentLog.LOGGER.debug("Entity variant {} needs {}, which is not here, so it is left out", key, def.requires());
                return;
            }
            LastWins.put(DEFS, "Entity variant", key, def);
        });
        if (!DEFS.isEmpty()) {
            long types = DEFS.values().stream().filter(def -> def.type() != null).count();
            Summary.info("entities", "Loaded " + DEFS.size() + " entity variant(s) from packs" + (types > 0 ? ", " + types + " of them new entity type(s)" : ""));
        }
    }

    public static boolean undefined(Identifier id) { return !DEFS.containsKey(id); }

    public static Collection<EntityVariantDef> variants() { return DEFS.values(); }

    public static Map<Identifier, EntityType<?>> types() { return Collections.unmodifiableMap(TYPES); }

    @Nullable public static EntityVariantDef def(Entity entity) {
        EntityVariantDef variant = def(entity.getType());
        return variant != null ? ContentEntityOverrides.overPack(entity, variant) : ContentEntityOverrides.of(entity);
    }

    public static boolean isVariant(Entity entity) { return def(entity.getType()) != null; }

    public static float waterSlowdown(Entity entity, float original) {
        EntityVariantDef def = def(entity);
        return def == null || !ContentEntityOverrides.sets(def, "waterSlowdown") ? original : def.physics().waterSlowdown();
    }

    @Nullable public static EntityVariantDef def(EntityType<?> type) { return BY_TYPE.get(type); }

    @Nullable public static EntityType<?> base(EntityType<?> variant) { return BASES.get(variant); }

    @Nullable public static EntityType<ReturningThrow> returningThrow() { return returningThrow; }

    @Nullable public static EntityType<PullingHand> pullingHand() { return pullingHand; }

    @Nullable public static Identifier texture(Entity entity) {
        EntityVariantDef def = def(entity);
        if (def == null || def.texture().isEmpty()) { return null; }
        return TEXTURES.computeIfAbsent(def.texture(), Identifier::tryParse);
    }

    public static void onPositionCheck(MobSpawnEvent.PositionCheck event) {
        EntityVariantDef def = def(event.getEntity());
        if (def == null || !def.flags().ignoresSpawnRules() || event.getResult() != MobSpawnEvent.PositionCheck.Result.DEFAULT) { return; }
        event.setResult(event.getEntity().checkSpawnObstruction(event.getLevel()) ? MobSpawnEvent.PositionCheck.Result.SUCCEED : MobSpawnEvent.PositionCheck.Result.FAIL);
    }

    public static void onDespawnCheck(MobDespawnEvent event) {
        EntityVariantDef def = def(event.getEntity());
        if (def != null && !def.despawns()) { event.setResult(MobDespawnEvent.Result.DENY); }
    }

    public static void onEnderTeleport(EntityTeleportEvent.EnderEntity event) { if (staysPut(event.getEntity())) { event.setCanceled(true); } }

    public static void onJump(LivingEvent.LivingJumpEvent event) {
        EntityVariantDef def = def(event.getEntity());
        if (def == null || def.physics().jumpMultiplier() == 1.0F) { return; }
        Vec3 motion = event.getEntity().getDeltaMovement();
        event.getEntity().setDeltaMovement(motion.x, motion.y * def.physics().jumpMultiplier(), motion.z);
    }

    public static void onLeave(EntityLeaveLevelEvent event) {
        if (!event.getLevel().isClientSide()) {
            ContentEntityBars.drop(event.getEntity());
            ContentEntityPhases.drop(event.getEntity());
        }
        if (!(event.getLevel() instanceof ServerLevel level) || !(event.getEntity() instanceof Mob mob) || mob.getRemovalReason() == null || !mob.getRemovalReason().shouldDestroy()) { return; }
        level.getServer().schedule(new TickTask(level.getServer().getTickCount(), () -> {
            release(mob.goalSelector);
            release(mob.targetSelector);
        }));
        mob.setTarget(null);
        mob.setLastHurtByMob(null);
        mob.lastHurtMob = null;
        mob.lastDamageSource = null;
        mob.getCombatTracker().recheckStatus();
    }

    private static void release(GoalSelector selector) { Goals.remove(selector, _ -> true); }

    public static void onShot(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || event.loadedFromDisk() || !(event.getEntity() instanceof AbstractArrow arrow) || !(arrow.getOwner() instanceof LivingEntity shooter)) { return; }
        EntityVariantDef def = def(shooter);
        if (def == null || !ContentEntityBehavior.declaresAttackDamage(def)) { return; }
        AttributeInstance damage = shooter.getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage == null) { return; }
        arrow.setBaseDamage(arrow.baseDamage - 2.0D + damage.getValue());
    }

    public static void onFinalize(FinalizeSpawnEvent event) { SpawnSwaps.mark(event); }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel() instanceof ServerLevel placed && SpawnSwaps.replaced(placed, event.getEntity())) {
            event.setCanceled(true);
            return;
        }
        EntityVariantDef def = def(event.getEntity());
        if (def == null || !(event.getLevel() instanceof ServerLevel level)) { return; }
        if (swapped(level, event.getEntity(), def)) {
            event.setCanceled(true);
            return;
        }
        ContentEntityApply.dress(event.getEntity(), def);
        if (!def.phases().isEmpty()) { ContentEntityPhases.join(event.getEntity()); }
    }

    private static boolean swapped(ServerLevel level, Entity was, EntityVariantDef def) {
        if (def.becomes().isEmpty() || EntitySwap.active() || was.getPersistentData().getBooleanOr(ContentEntityApply.DRESSED, false)) { return false; }
        List<PickDef> choices = SPAWNER.get() == Boolean.TRUE ? kin(def) : def.becomes();
        String chosen = PickDef.pick(choices, level.getRandom());
        if (chosen == null || chosen.equals(def.key().toString())) { return false; }
        EntityType<?> wanted = Compat.entityType(chosen);
        if (wanted == null) {
            ContentLog.LOGGER.error("Entity variant {} can become {}, which nothing registers, so it stays as it is", def.key(), chosen);
            return false;
        }
        return EntitySwap.place(level, wanted, was, false, null);
    }

    public static void tick(LivingEntity living) {
        if (!(living instanceof Mob mob) || living.level().isClientSide()) { return; }
        EntityVariantDef def = def(mob);
        if (def == null) { return; }
        if (!def.phases().isEmpty()) { ContentEntityPhases.tick(mob, def); }
        if (def.bossBar() != null) { ContentEntityBars.tick(mob, def); }
        if (def.flags().collectsExperience() && mob.isAlive()) {
            ContentMobExperience.collect(mob);
            ContentAnvils.gather(mob);
        }
        if (def.despawnTicks() > 0 && timeIsUp(mob, def)) {
            if (def.flags().dropsLeadOnDespawn()) { mob.dropLeash(); } else { mob.removeLeash(); }
            if (ScriptEventHandlers.despawnVetoed(mob)) {
                mob.getPersistentData().putLong(BORN, mob.level().getGameTime());
                return;
            }
            mob.discard();
            return;
        }
        if (def.physics().amphibious()) { ContentEntityApply.amphibious(mob); }
        if (def.baby() > 0.0F && mob.getPersistentData().getBooleanOr(ContentEntityApply.YOUNG, false) && mob instanceof AgeableMob ageable && ageable.getAge() >= 0) { ageable.setAge(AgeableMob.BABY_START_AGE); }
        boolean angry = stillRoused(mob);
        CompoundTag heard = mob.getPersistentData();
        if (angry != heard.getBooleanOr(CRIED, false)) {
            if (angry) { cry(mob); }
            heard.putBoolean(CRIED, angry);
        }
        if (def.neverSprints()) { return; }
        if (angry != mob.isSprinting()) { mob.setSprinting(angry); }
        AttributeInstance size = mob.getAttribute(Attributes.SCALE);
        if (size != null) {
            double wanted = angry ? def.angryScale() : def.scale();
            if (size.getBaseValue() != wanted) { size.setBaseValue(wanted); }
        }
    }

    private static boolean stillRoused(Mob mob) {
        long now = mob.level().getGameTime();
        CompoundTag held = mob.getPersistentData();
        if (mob.getTarget() != null) {
            if (held.getLongOr(CALM, 0L) + CALM_STEP < now + ROUSED) { held.putLong(CALM, now + ROUSED); }
            return true;
        }
        return held.getLongOr(CALM, 0L) > now;
    }

    @Nullable public static Class<? extends LivingEntity> living(String name, String owner) {
        Class<? extends LivingEntity> found = MobStats.livingClass(name);
        if (found == null) { ContentLog.LOGGER.error("{} wants to attack '{}', which is not a living entity that is registered", owner, name); }
        return found;
    }

    private static boolean timeIsUp(Mob mob, EntityVariantDef def) {
        CompoundTag held = mob.getPersistentData();
        long now = mob.level().getGameTime();
        if (!held.contains(BORN)) {
            held.putLong(BORN, now);
            return false;
        }
        return now - held.getLongOr(BORN, 0L) >= def.despawnTicks();
    }

    @Nullable public static SoundEvent sound(Entity entity, int which) { return sound(entity.getType(), which); }

    @Nullable private static SoundEvent sound(@Nullable EntityType<?> type, int which) {
        EntityVariantDef def = def(type);
        if (def == null) { return null; }
        String name = switch (which) {
            case HURT -> def.sounds().hurt();
            case DEATH -> def.sounds().death();
            case TARGET -> def.sounds().target();
            case EXPLODE -> def.sounds().explode();
            case THROW -> def.sounds().throwSound();
            default -> def.sounds().ambient();
        };
        if (name.isEmpty()) { return null; }
        if (SOUNDS.containsKey(name)) { return SOUNDS.get(name); }
        SoundEvent event = ContentSounds.find(name);
        if (event == null) { ContentLog.LOGGER.error("Entity variant {} names sound {}, which nothing registers", def.key(), name); }
        SOUNDS.put(name, event);
        return event;
    }

    public static SoundEvent sound(Entity entity, int which, Supplier<SoundEvent> vanilla) {
        SoundEvent own = sound(entity, which);
        return own != null ? own : vanilla.get();
    }

    private static void cry(Mob mob) {
        SoundEvent cry = sound(mob, TARGET);
        if (cry == null) { return; }
        EntityVariantDef def = def(mob);
        float carries = (float) Math.max(1.0D, mob.getAttributeValue(Attributes.FOLLOW_RANGE) / 16.0D);
        float varies = def == null ? 0.0F : def.sounds().targetVaries();
        float pitch = varies <= 0.0F ? 1.0F : (float) Math.pow(2.0D, (mob.getRandom().nextFloat() * 2.0F - 1.0F) * varies / 12.0D);
        mob.level().playSound(null, mob.getX(), mob.getY(), mob.getZ(), cry, mob.getSoundSource(), carries, pitch);
    }

    public static boolean packExplodeSound(SoundEvent event) {
        String name = event.location().toString();
        for (EntityVariantDef def : BY_TYPE.values()) {
            if (def.sounds().explode().equals(name)) { return true; }
        }
        return false;
    }

    @Nullable public static SoundEvent explodeSound(@Nullable Entity exploder) { return sound(lighter(exploder), EXPLODE); }

    @Nullable public static EntityType<?> lighter(@Nullable Entity exploder) {
        if (exploder instanceof IContentTnt tnt && tnt.rdpl$lighter() != null) { return tnt.rdpl$lighter(); }
        if (exploder instanceof PrimedTnt tnt) { exploder = tnt.getOwner(); }
        return exploder == null ? null : exploder.getType();
    }

    public static int tint(Entity entity, String part) {
        EntityVariantDef def = def(entity);
        if (def == null || def.tint() == 0 || !def.tintParts().contains(part)) { return 0; }
        return def.tint();
    }

    public static void onEngagement(ServerTickEvent.Post event) {
        if (BY_TYPE.isEmpty() || !ContentLog.LOGGER.debugEnabled()) { return; }
        if (++engageWatch % ENGAGE_EVERY != 0) { return; }
        ContentEntityWatch.tally(event.getServer());
    }

    public static void onDeathWatch(LivingDeathEvent event) {
        if (!ContentLog.LOGGER.debugEnabled() || def(event.getEntity()) == null) { return; }
        String by = event.getSource().getMsgId();
        FELL_TO.merge(by, 1, Integer::sum);
    }

    public static boolean lyingAsleep(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.combat().sleepsByDay() && entity.isShiftKeyDown();
    }

    public static boolean walks(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.physics().walks();
    }

    public static boolean bright(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.flags().bright();
    }

    public static void fromSpawner(boolean adding) { SPAWNER.set(adding); }

    private static List<PickDef> kin(EntityVariantDef def) {
        List<PickDef> kept = new ArrayList<>();
        List<TeamDef> sides = ContentTeams.claiming(def.key().toString());
        for (PickDef choice : def.becomes()) {
            Identifier id = Identifier.tryParse(choice.name());
            EntityVariantDef other = id == null ? null : DEFS.get(id);
            if (other == null || !other.base().equals(def.base()) || def.type() != null && !def.key().equals(other.key()) && (other.type() == null || !def.type().sharesModelBase(other.type()))) { continue; }
            List<TeamDef> theirs = ContentTeams.claiming(other.key().toString());
            if (sides.isEmpty() ? theirs.isEmpty() : sides.stream().anyMatch(theirs::contains)) { kept.add(choice); }
        }
        return kept;
    }

    public static boolean ignoresExperience(Entity entity) {
        EntityVariantDef def = def(entity);
        return def == null || !def.flags().collectsExperience();
    }

    public static boolean staysPut(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && !def.physics().teleports();
    }

    @Nullable public static Boolean climbs(Entity entity) {
        EntityVariantDef def = def(entity);
        return def == null ? null : def.physics().climbs();
    }

    public static boolean sinks(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.physics().breathesUnderwater() && !def.physics().swims();
    }

    public static float baseBabyChance(Entity entity, float chance) {
        EntityVariantDef def = def(entity);
        return def == null || !isVariant(entity) || def.flags().keepsBaseBaby() ? chance : 0.0F;
    }

    public static int hurtResistance(Entity entity, int vanilla) {
        EntityVariantDef def = def(entity);
        return def == null || def.physics().hurtResistance() < 0 ? vanilla : def.physics().hurtResistance();
    }

    public static boolean struckFireless(Entity entity) { return struckBy != null && !struckBy.combat().hitFire() && entity == struck && entity.level().getGameTime() == struckAt; }

    public static void onStruck(LivingIncomingDamageEvent event) {
        if (event.getEntity().level().isClientSide()) { return; }
        int smarts = hurtResistance(event.getEntity(), -1);
        if (smarts >= 0) { event.getContainer().setPostAttackInvulnerabilityTicks(smarts); }
        Entity by = event.getSource().getEntity();
        EntityVariantDef def = by == null ? null : def(by);
        if (def == null) { return; }
        struck = event.getEntity();
        struckAt = struck.level().getGameTime();
        struckBy = def;
    }

    public static void onKnockBack(LivingKnockBackEvent event) {
        if (struckBy == null || event.getEntity() != struck || event.getEntity().level().getGameTime() != struckAt) { return; }
        if (struckBy.combat().knockback() >= 0.0F) { event.setStrength(struckBy.combat().knockback()); }
    }

    public static void onEffect(MobEffectEvent.Applicable event) {
        if (struckBy != null && !struckBy.combat().hitEffects() && event.getEntity() == struck && event.getEntity().level().getGameTime() == struckAt) {
            event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
            return;
        }
        EntityVariantDef def = def(event.getEntity());
        if (def == null || def.ignoresEffects().isEmpty()) { return; }
        Identifier named = event.getEffectInstance().getEffect().unwrapKey().map(ResourceKey::identifier).orElse(null);
        String id = named == null ? "" : named.toString();
        if (def.effects().containsKey(id)) { return; }
        for (String ignored : def.ignoresEffects()) {
            if (ignored.equalsIgnoreCase("all") || ignored.equalsIgnoreCase(id)) {
                event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
                return;
            }
        }
    }

    public static boolean fairGame(LivingEntity target, ServerLevel level) { return !target.isInvulnerableTo(level, level.damageSources().generic()); }

    public static double attackReachSqr(LivingEntity attacker, LivingEntity target, double vanilla) {
        EntityVariantDef def = def(attacker);
        if (def == null || def.combat().attackReach() <= 0.0F) { return vanilla; }
        return (double) def.combat().attackReach() * def.combat().attackReach() + target.getBbWidth();
    }

    public static int attackInterval(LivingEntity attacker) {
        AttributeInstance speed = attacker.getAttribute(Attributes.ATTACK_SPEED);
        if (speed == null || speed.getValue() <= 0.0D) { return SharedConstants.TICKS_PER_SECOND; }
        int every = Math.max(1, (int) Math.round(SharedConstants.TICKS_PER_SECOND / speed.getValue()));
        EntityVariantDef def = def(attacker);
        if (def != null && PACED.add(def.key())) { ContentLog.LOGGER.debug("Entity variant {} strikes {} time(s) a second, so its blows are paced every {} tick(s) in place of the game's 20", def.key(), speed.getValue(), every); }
        return every;
    }

    public static boolean steerable(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.flags().steerable();
    }

    public static void onInteract(PlayerInteractEvent.EntityInteract event) {
        if (!(event.getTarget() instanceof Mob mob) || !steerable(mob)) { return; }
        Player player = event.getEntity();
        if (!event.getItemStack().isEmpty() || player.isSecondaryUseActive() || mob.isVehicle() || player.isPassenger()) { return; }
        if (!event.getLevel().isClientSide()) { player.startRiding(mob); }
        event.setCancellationResult(InteractionResult.SUCCESS);
        event.setCanceled(true);
    }

    public static boolean hidesArmor(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.flags().hideArmor();
    }

    public static boolean hidesHeld(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.flags().hideHeld();
    }

    public static void onFall(LivingFallEvent event) {
        EntityVariantDef def = def(event.getEntity());
        if (def == null) { return; }
        float factor = def.combat().swoops() ? 0.0F : def.physics().fallDamage();
        if (factor != 1.0F) { event.setDamageMultiplier(event.getDamageMultiplier() * factor); }
    }

    public static void onExperience(LivingExperienceDropEvent event) {
        EntityVariantDef def = def(event.getEntity());
        if (def != null && def.experience() >= 0) { event.setDroppedExperience(def.experience()); }
    }

    public static void onBreathe(LivingBreatheEvent event) {
        EntityVariantDef def = def(event.getEntity());
        if (def != null && (def.physics().breathesUnderwater() || def.physics().swims() || def.physics().amphibious())) { event.setCanBreathe(true); }
    }

    public static void onHurt(LivingIncomingDamageEvent event) {
        EntityVariantDef def = def(event.getEntity());
        if (def == null || def.immuneTo().isEmpty()) { return; }
        String type = event.getSource().typeHolder().unwrapKey().map(key -> key.identifier().toString()).orElse("");
        for (String wanted : def.immuneTo()) {
            List<String> ids = IMMUNITIES.getOrDefault(wanted.replace("_", ""), List.of(wanted.contains(":") ? wanted : "minecraft:" + wanted));
            if (ids.contains(type)) {
                event.setCanceled(true);
                return;
            }
        }
    }
}
