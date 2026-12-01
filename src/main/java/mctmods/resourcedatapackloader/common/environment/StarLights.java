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
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.registries.ForgeRegistries;

final class StarLights {
    private static final int EVERY = 10;
    private static final Map<ResourceLocation, Map<BlockPos, Block>> LIT = new HashMap<>();
    private static final Set<String> WARNED = new HashSet<>();

    private StarLights() {}

    static void forget() {
        LIT.clear();
        WARNED.clear();
    }

    static boolean wanted(SkyEventDef sky) { return sky.item() != null && sky.lightBlock() != null; }

    static void tick(ServerLevel level, List<SkyEventDef> events) {
        if (level.getGameTime() % EVERY != 0 || events.stream().noneMatch(StarLights::wanted)) { return; }
        List<ItemEntity> stars = new ArrayList<>();
        for (Entity entity : level.getAllEntities()) {
            if (entity instanceof ItemEntity star && !star.isRemoved()) { stars.add(star); }
        }
        Map<BlockPos, Block> now = new HashMap<>();
        for (ItemEntity star : stars) { light(level, star, events, now); }
        Map<BlockPos, Block> before = LIT.put(level.dimension().location(), now);
        if (before == null) { return; }
        for (Map.Entry<BlockPos, Block> old : before.entrySet()) {
            if (!now.containsKey(old.getKey()) && level.isLoaded(old.getKey()) && level.getBlockState(old.getKey()).is(old.getValue())) { level.setBlockAndUpdate(old.getKey(), Blocks.AIR.defaultBlockState()); }
        }
    }

    private static void light(ServerLevel level, ItemEntity star, List<SkyEventDef> events, Map<BlockPos, Block> now) {
        for (SkyEventDef sky : events) {
            ResourceLocation named = sky.item();
            ResourceLocation lightName = sky.lightBlock();
            if (named == null || lightName == null || !named.equals(ForgeRegistries.ITEMS.getKey(star.getItem().getItem()))) { continue; }
            Block lamp = Registered.find(ForgeRegistries.BLOCKS, lightName);
            if (lamp == null || lamp == Blocks.AIR) {
                if (WARNED.add(lightName.toString())) { ContentLog.LOGGER.error("A skyEvents star names the lightBlock '{}', which is no block, so it gives no light", lightName); }
                continue;
            }
            BlockPos at = star.blockPosition();
            if (!level.isLoaded(at)) { continue; }
            if (level.isEmptyBlock(at)) { level.setBlockAndUpdate(at, lamp.defaultBlockState()); }
            if (level.getBlockState(at).is(lamp)) { now.put(at, lamp); }
        }
    }
}
