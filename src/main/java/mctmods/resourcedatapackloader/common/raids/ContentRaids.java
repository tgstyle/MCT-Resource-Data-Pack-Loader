package mctmods.resourcedatapackloader.common.raids;

import mctmods.resourcedatapackloader.common.blocks.bell.ContentBellBlock;
import mctmods.resourcedatapackloader.common.blocks.bell.logic.ContentBellBlockEntity;
import mctmods.resourcedatapackloader.common.entities.ai.RaidBreakDoorGoal;
import mctmods.resourcedatapackloader.common.entities.ai.RaidMarchGoal;
import mctmods.resourcedatapackloader.common.entities.ai.RaidTargetGoal;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.BaseDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.RaidDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserGames;
import mctmods.resourcedatapackloader.common.raids.base.BaseLedger;
import mctmods.resourcedatapackloader.common.raids.base.BaseSignals;
import mctmods.resourcedatapackloader.common.rules.ContentRaidSwitch;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.world.PosTags;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.raid.Raider;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingChangeTargetEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ContentRaids {
    private static final int LOOK_EVERY = 20;
    private static final int GLOW_TICKS = 60;
    private static final Set<Block> BELLS = new HashSet<>();
    private static final Map<Identifier, RaidDef> DEFS = new LinkedHashMap<>();
    private static final Map<String, Optional<Holder<MobEffect>>> OMENS = new HashMap<>();

    private ContentRaids() {}

    public static void load() {
        DEFS.clear();
        BELLS.clear();
        OMENS.clear();
        Json.eachFile(PackManager.RAIDS, "raid file", (key, contents) -> {
            RaidDef def = ContentParserGames.raidFile(key, contents);
            if (def != null) { LastWins.put(DEFS, "Raid file", key, def); }
        });
        int largest = 0;
        for (RaidDef def : DEFS.values()) {
            if (def.base() != null) { largest = Math.max(largest, def.base().cellCap()); }
        }
        BaseLedger.setCellCap(largest > 0 ? largest : BaseDef.DEFAULT_CELL_CAP);
        BaseSignals.arm(DEFS.values());
        if (DEFS.isEmpty()) { return; }
        for (RaidDef def : DEFS.values()) {
            for (String name : def.bells()) {
                Block bell = Registered.block(name);
                if (bell == null || bell == Blocks.AIR) { ContentLog.LOGGER.error("Raid {} names the bell {}, which nothing registers, so no block rings for it", def.key(), name); }
                else if (!(bell instanceof ContentBellBlock)) { BELLS.add(bell); }
            }
        }
        Summary.info("raids", "Loaded " + DEFS.size() + " raid(s): " + DEFS.keySet());
    }

    @Nullable public static RaidDef def(@Nullable Identifier key) { return key == null ? null : DEFS.get(key); }

    public static List<String> keys() { return DEFS.keySet().stream().map(Object::toString).toList(); }

    public static boolean begin(ServerLevel level, RaidDef def, BlockPos at) {
        if (RaidStorage.get(level).raided(at, def.reach())) { return false; }
        ActiveRaid.start(level, def, at, true);
        return true;
    }

    public static boolean isBell(BlockState state) { return state.getBlock() instanceof ContentBellBlock || BELLS.contains(state.getBlock()); }

    public static boolean answersBell(LivingEntity living) { return living.getPersistentData().contains(ActiveRaid.RAIDER) || living instanceof Raider; }

    public static void glow(LivingEntity raider) { raider.addEffect(new MobEffectInstance(MobEffects.GLOWING, GLOW_TICKS)); }

    public static void hear(Villager villager, long now) { villager.getBrain().setMemory(MemoryModuleType.HEARD_BELL_TIME, now); }

    public static int hide(ServerLevel level, BlockPos center, int reach) {
        long now = level.getGameTime();
        List<Villager> villagers = level.getEntitiesOfClass(Villager.class, new AABB(center).inflate(reach));
        for (Villager villager : villagers) {
            if (ContentLog.LOGGER.debugEnabled() && !villager.getBrain().hasMemoryValue(MemoryModuleType.HEARD_BELL_TIME)) { ContentLog.LOGGER.debug("{} at {}, {}, {} hides indoors", villager.getName().getString(), villager.getBlockX(), villager.getBlockY(), villager.getBlockZ()); }
            hear(villager, now);
        }
        return villagers.size();
    }

    public static void ring(ServerLevel level, BlockPos bell) {
        Block block = level.getBlockState(bell).getBlock();
        if (block instanceof ContentBellBlock pack) {
            pack.ring(level, bell, null, null);
            return;
        }
        level.playSound(null, bell, SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.BLOCKS, 2.0F, 1.0F);
        int hiding = hide(level, bell, ContentBellBlockEntity.GLOW_RADIUS);
        int glowing = 0;
        for (LivingEntity raider : level.getEntitiesOfClass(LivingEntity.class, new AABB(bell).inflate(ContentBellBlockEntity.GLOW_RADIUS))) {
            if (!answersBell(raider)) { continue; }
            glow(raider);
            glowing++;
        }
        ContentLog.LOGGER.debug("The bell at {}, {}, {} rings: {} villager(s) hide and {} raider(s) glow", bell.getX(), bell.getY(), bell.getZ(), hiding, glowing);
    }

    public static void onRing(PlayerInteractEvent.RightClickBlock event) {
        if (BELLS.isEmpty() || !(event.getLevel() instanceof ServerLevel level) || !BELLS.contains(level.getBlockState(event.getPos()).getBlock())) { return; }
        ring(level, event.getPos());
    }

    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level) || DEFS.isEmpty()) { return; }
        RaidStorage.get(level).tick(level);
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % LOOK_EVERY != 0 || DEFS.isEmpty() || player.isSpectator()) { return; }
        ServerLevel level = player.level();
        BaseSignals.sample(player);
        RaidDef due = ContentRaidSwitch.due(level, player, LOOK_EVERY);
        if (due != null && rolled(level, player, due)) { around(level, player, due, "carries the raid clock"); }
        for (RaidDef def : DEFS.values()) {
            Holder<MobEffect> omen = OMENS.computeIfAbsent(def.omen(), name -> Optional.ofNullable(ContentEffects.find(name))).orElse(null);
            if (omen == null || !player.hasEffect(omen)) { continue; }
            if (around(level, player, def, "carries " + def.omen())) { player.removeEffect(omen); }
            return;
        }
    }

    private static boolean rolled(ServerLevel level, ServerPlayer player, RaidDef def) {
        BaseDef base = def.base();
        if (base == null || base.chance() >= 1.0D || !def.target().contains(RaidTarget.Kind.BASE) && !def.target().contains(RaidTarget.Kind.PLAYER)) { return true; }
        return ContentRaidSwitch.roll(level, player, def);
    }

    private static boolean around(ServerLevel level, ServerPlayer player, RaidDef def, String cause) {
        RaidTarget target = RaidTargets.resolve(level, player, def);
        if (target == null || !RaidTargets.launch(level, player, def, target)) { return false; }
        BlockPos center = target.center();
        if (target.kind() == RaidTarget.Kind.FREE) {
            ContentLog.LOGGER.info("{} {} with no village near, so raid {} begins around them", player.getGameProfile().name(), cause, def.key());
            return true;
        }
        if (target.kind() == RaidTarget.Kind.VILLAGE) { ContentLog.LOGGER.info("{} {} into the village at {}, {}, {}, so raid {} begins", player.getGameProfile().name(), cause, center.getX(), center.getY(), center.getZ(), def.key()); }
        else if (target.kind() == RaidTarget.Kind.BASE) { ContentLog.LOGGER.info("{} {} at their base at {}, {}, {}, so raid {} begins", player.getGameProfile().name(), cause, center.getX(), center.getY(), center.getZ(), def.key()); }
        else { ContentLog.LOGGER.info("{} {}, so raid {} hunts them", player.getGameProfile().name(), cause, def.key()); }
        return true;
    }

    public static void onRaiderHit(LivingIncomingDamageEvent event) { if (raider(event.getEntity()) && raider(event.getSource().getEntity())) { event.setCanceled(true); } }

    public static void onRaiderTarget(LivingChangeTargetEvent event) {
        if (!raider(event.getNewAboutToBeSetTarget()) || !raider(event.getEntity())) { return; }
        event.getEntity().setLastHurtByMob(null);
        event.setNewAboutToBeSetTarget(null);
    }

    private static boolean raider(@Nullable Entity entity) { return entity != null && !entity.level().isClientSide() && entity.getPersistentData().contains(ActiveRaid.RAIDER); }

    public static void onJoin(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        if (event.getLevel().isClientSide() || DEFS.isEmpty() || !entity.getPersistentData().contains(ActiveRaid.RAIDER)) { return; }
        if (!(entity instanceof PathfinderMob raider)) {
            ContentLog.LOGGER.error("Raid mob {} is not a walking creature, so it cannot march or fight with the raid and is dropped from it", EntityType.getKey(entity.getType()));
            entity.getPersistentData().remove(ActiveRaid.RAIDER);
            return;
        }
        CompoundTag tag = raider.getPersistentData();
        ActiveRaid raid = RaidStorage.get((ServerLevel) event.getLevel()).raidOf(PosTags.read(tag.getCompoundOrEmpty(ActiveRaid.RAIDER)));
        if (raid == null) {
            tag.remove(ActiveRaid.RAIDER);
            return;
        }
        raider.goalSelector.addGoal(1, new RaidBreakDoorGoal(raider));
        raider.goalSelector.addGoal(4, new RaidMarchGoal(raider));
        boolean guarded = raid.kind() == RaidTarget.Kind.BASE || raid.kind() == RaidTarget.Kind.PLAYER;
        raider.targetSelector.addGoal(3, guarded ? new RaidTargetGoal(raider) : new NearestAttackableTargetGoal<>(raider, Player.class, true));
        raider.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(raider, Villager.class, false));
        raider.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(raider, IronGolem.class, true));
    }
}
