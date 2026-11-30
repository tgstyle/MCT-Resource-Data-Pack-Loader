package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.MeteorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.world.WorldFx;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.Compat;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

final class ContentMeteors {
    private static final String TAG = "RdplMeteor";
    private static final String TEMPLATE = "Template";
    private static final String POWER = "Power";
    private static final String SUMMONS = "Summons";
    private static final String ID = "Id";
    private static final String COUNT = "Count";
    private static final String MESSAGE = "Message";
    private static final String SOUND = "Sound";
    private static final String LOCATE = "LocateAs";
    private static final String TRAIL = "Trail";
    private static final long DAY = 24000L;
    private static final int CHECK = 20;
    private static final int PLACE_FLAGS = 2;
    private static final double FALL = -0.5D;
    private static final Map<FallingBlockEntity, SimpleParticleType> FLYING = new LinkedHashMap<>();
    private static final Set<String> WARNED = new HashSet<>();

    private ContentMeteors() {}

    static void forget() {
        FLYING.clear();
        WARNED.clear();
    }

    static void roll(ServerPlayer player, SkyEventDef sky, MeteorDef def) {
        ServerLevel level = player.level();
        long now = level.getGameTime();
        if (now < def.graceDays() * DAY) { return; }
        BlockState body = body(def.block());
        if (body == null) { return; }
        double angle = level.getRandom().nextDouble() * Math.PI * 2.0D;
        double reach = def.radius() * Math.sqrt(level.getRandom().nextDouble());
        int x = Mth.floor(player.getX() + Math.cos(angle) * reach);
        int z = Mth.floor(player.getZ() + Math.sin(angle) * reach);
        MeteorSites sites = MeteorSites.of(level);
        if (sites.keptOff(x, z, now)) { return; }
        if (def.keepChunks() > 0 && def.keepTicks() > 0) { sites.keep(x, z, def.keepChunks(), now + def.keepTicks()); }
        CompoundTag meteor = impact(level, sky, def);
        BlockPos column = new BlockPos(x, 0, z);
        if (ready(level, column)) {
            launch(level, sky, body, column, meteor);
            return;
        }
        if (!def.locateAs().isEmpty()) { ContentLocate.record(level, def.locateAs(), new BlockPos(x, level.getSeaLevel(), z)); }
        meteor.remove(LOCATE);
        sites.hold(x, z, meteor);
    }

    static void joined(Entity entity) {
        if (!(entity instanceof FallingBlockEntity body) || body.getPersistentData().getCompound(TAG).isEmpty()) { return; }
        FLYING.put(body, trail(body.getPersistentData().getCompoundOrEmpty(TAG).getStringOr(TRAIL, "")));
    }

    static void tick(ServerLevel level) {
        if (!FLYING.isEmpty()) { fly(level); }
        if (level.getGameTime() % CHECK != 0) { return; }
        for (CompoundTag waiting : MeteorSites.of(level).landable(level)) { land(level, ContentDimensions.top(level, MeteorSites.column(waiting), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES), MeteorSites.meteor(waiting)); }
    }

    static boolean ready(ServerLevel level, BlockPos column) { return level.isLoaded(column); }

    @Nullable private static SimpleParticleType trail(String named) {
        return named.isEmpty() ? null : Registered.find(BuiltInRegistries.PARTICLE_TYPE, Identifier.tryParse(named)) instanceof SimpleParticleType simple ? simple : null;
    }

    private static CompoundTag impact(ServerLevel level, SkyEventDef sky, MeteorDef def) {
        CompoundTag meteor = new CompoundTag();
        MeteorDef.Structure picked = WeightedPicks.pick(def.structures(), MeteorDef.Structure::weight, level.getRandom());
        meteor.putString(TEMPLATE, picked == null ? "" : picked.template().toString());
        meteor.putFloat(POWER, def.explosion());
        ListTag summons = new ListTag();
        for (MeteorDef.Summon summon : def.summons()) {
            int count = summon.min() + level.getRandom().nextInt(summon.max() - summon.min() + 1);
            if (count == 0) { continue; }
            CompoundTag one = new CompoundTag();
            one.putString(ID, summon.entity().toString());
            one.putInt(COUNT, count);
            summons.add(one);
        }
        meteor.put(SUMMONS, summons);
        meteor.putString(MESSAGE, def.message());
        meteor.putString(SOUND, sky.sound());
        meteor.putString(LOCATE, def.locateAs());
        Identifier trail = sky.trail() == null ? null : BuiltInRegistries.PARTICLE_TYPE.getKey(sky.trail());
        meteor.putString(TRAIL, trail == null ? "" : trail.toString());
        return meteor;
    }

    private static void launch(ServerLevel level, SkyEventDef sky, BlockState body, BlockPos column, CompoundTag meteor) {
        int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, column.getX(), column.getZ());
        int y = Math.min(top + sky.minHeight() + level.getRandom().nextInt(sky.maxHeight() - sky.minHeight() + 1), level.getMaxY());
        FallingBlockEntity falling = FallingBlockEntity.fall(level, new BlockPos(column.getX(), y, column.getZ()), body);
        falling.disableDrop();
        falling.setDeltaMovement(0.0D, FALL, 0.0D);
        falling.getPersistentData().put(TAG, meteor);
        FLYING.put(falling, sky.trail());
    }

    private static void fly(ServerLevel level) {
        List<FallingBlockEntity> down = new ArrayList<>();
        Iterator<Map.Entry<FallingBlockEntity, SimpleParticleType>> each = FLYING.entrySet().iterator();
        while (each.hasNext()) {
            Map.Entry<FallingBlockEntity, SimpleParticleType> held = each.next();
            FallingBlockEntity body = held.getKey();
            if (body.level() != level) { continue; }
            if (body.isRemoved()) {
                each.remove();
                if (body.getRemovalReason() == Entity.RemovalReason.DISCARDED && body.onGround()) { down.add(body); }
            }
            else if (held.getValue() != null) { WorldFx.particles(level, body.getX(), body.getY(), body.getZ(), held.getValue(), 3, 0.1D, 0.1D); }
        }
        for (FallingBlockEntity body : down) { land(level, body.blockPosition(), body.getPersistentData().getCompoundOrEmpty(TAG)); }
    }

    private static void land(ServerLevel level, BlockPos at, CompoundTag meteor) {
        float power = meteor.getFloatOr(POWER, 0.0F);
        if (power > 0.0F) { level.explode(null, at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, power, Level.ExplosionInteraction.BLOCK); }
        place(level, at, meteor.getStringOr(TEMPLATE, ""));
        summon(level, ContentDimensions.top(level, at, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES), meteor.getListOrEmpty(SUMMONS));
        WorldFx.play(level, at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, meteor.getStringOr(SOUND, ""), SoundSource.AMBIENT);
        String message = meteor.getStringOr(MESSAGE, "");
        for (ServerPlayer player : level.players()) { Says.tell(player, ChatFormatting.GOLD, message); }
        String name = meteor.getStringOr(LOCATE, "");
        if (!name.isEmpty()) { ContentLocate.record(level, name, at); }
    }

    private static void place(ServerLevel level, BlockPos at, String named) {
        if (named.isEmpty()) { return; }
        Identifier id = Identifier.tryParse(named);
        StructureTemplate template = id == null ? null : LineCompat.templates(level.getServer()).get(id).orElse(null);
        if (template == null) {
            warn(named, "A skyEvents meteor names the structure '{}', which is no template, so none is placed");
            return;
        }
        BlockPos origin = at.offset(-template.getSize().getX() / 2, -template.getSize().getY() / 2, -template.getSize().getZ() / 2);
        template.placeInWorld(level, origin, origin, new StructurePlaceSettings(), level.getRandom(), PLACE_FLAGS);
    }

    private static void summon(ServerLevel level, BlockPos top, ListTag summons) {
        for (int i = 0; i < summons.size(); i++) {
            CompoundTag one = summons.getCompoundOrEmpty(i);
            String id = one.getStringOr(ID, "");
            EntityType<?> type = Compat.entityType(id);
            for (int n = 0; n < one.getIntOr(COUNT, 0); n++) {
                if (type == null || type.spawn(level, top, EntitySpawnReason.EVENT) == null) {
                    warn(id, "A skyEvents meteor summons '{}', which is no entity, so it is skipped");
                    break;
                }
            }
        }
    }

    @Nullable private static BlockState body(Identifier named) {
        Block found = Registered.find(BuiltInRegistries.BLOCK, named);
        BlockState block = found == null || found.defaultBlockState().isAir() ? null : found.defaultBlockState();
        if (block == null) { warn(named.toString(), "A skyEvents meteor names the block '{}', which is no block, so it never falls"); }
        return block;
    }

    private static void warn(String what, String message) { if (WARNED.add(what)) { ContentLog.LOGGER.error(message, what); } }
}
