package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

final class StarLights {
    private static final int EVERY = 10;
    private static final Map<Identifier, Map<BlockPos, Block>> LIT = new HashMap<>();
    private static final Set<String> WARNED = new HashSet<>();

    private StarLights() {}

    static void forget() {
        LIT.clear();
        WARNED.clear();
    }

    static boolean wanted(SkyEventDef sky) { return sky.item() != null && sky.lightBlock() != null; }

    static void tick(ServerLevel level, List<SkyEventDef> events) {
        if (level.getGameTime() % EVERY != 0 || events.stream().noneMatch(StarLights::wanted)) { return; }
        Map<BlockPos, Block> now = new HashMap<>();
        for (Entity entity : copy(level)) {
            if (entity instanceof ItemEntity star && !star.isRemoved()) { light(level, star, events, now); }
        }
        Map<BlockPos, Block> before = LIT.put(level.dimension().identifier(), now);
        if (before == null) { return; }
        for (Map.Entry<BlockPos, Block> old : before.entrySet()) {
            if (!now.containsKey(old.getKey()) && level.isLoaded(old.getKey()) && level.getBlockState(old.getKey()).getBlock() == old.getValue()) { level.setBlockAndUpdate(old.getKey(), Blocks.AIR.defaultBlockState()); }
        }
    }

    private static List<Entity> copy(ServerLevel level) {
        List<Entity> all = new ArrayList<>();
        for (Entity entity : level.getAllEntities()) { all.add(entity); }
        return all;
    }

    private static void light(ServerLevel level, ItemEntity star, List<SkyEventDef> events, Map<BlockPos, Block> now) {
        for (SkyEventDef sky : events) {
            Identifier named = sky.item();
            Identifier lightName = sky.lightBlock();
            if (named == null || lightName == null || !named.equals(BuiltInRegistries.ITEM.getKey(star.getItem().getItem()))) { continue; }
            Block lamp = Registered.find(BuiltInRegistries.BLOCK, lightName);
            if (lamp == null || lamp == Blocks.AIR) {
                if (WARNED.add(lightName.toString())) { ContentLog.LOGGER.error("A skyEvents star names the lightBlock '{}', which is no block, so it gives no light", lightName); }
                continue;
            }
            BlockPos at = star.blockPosition();
            if (!level.isLoaded(at)) { continue; }
            if (level.getBlockState(at).isAir()) { level.setBlockAndUpdate(at, lamp.defaultBlockState()); }
            if (level.getBlockState(at).getBlock() == lamp) { now.put(at, lamp); }
        }
    }
}
