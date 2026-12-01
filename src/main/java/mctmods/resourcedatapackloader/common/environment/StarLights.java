package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class StarLights {
    private static final int EVERY = 10;
    private static final Map<Integer, Map<BlockPos, Block>> LIT = new HashMap<>();
    private static final Set<String> WARNED = new HashSet<>();

    private StarLights() {}

    static void forget() {
        LIT.clear();
        WARNED.clear();
    }

    static boolean wanted(SkyEventDef sky) { return sky.item != null && sky.lightBlock != null; }

    static void tick(World world, List<SkyEventDef> events) {
        if (world.getTotalWorldTime() % EVERY != 0 || events.stream().noneMatch(StarLights::wanted)) { return; }
        Map<BlockPos, Block> now = new HashMap<>();
        for (Entity entity : new ArrayList<>(world.loadedEntityList)) {
            if (entity instanceof EntityItem && !entity.isDead) { light(world, (EntityItem) entity, events, now); }
        }
        Map<BlockPos, Block> before = LIT.put(world.provider.getDimension(), now);
        if (before == null) { return; }
        for (Map.Entry<BlockPos, Block> old : before.entrySet()) {
            if (!now.containsKey(old.getKey()) && world.isBlockLoaded(old.getKey()) && world.getBlockState(old.getKey()).getBlock() == old.getValue()) { world.setBlockToAir(old.getKey()); }
        }
    }

    private static void light(World world, EntityItem star, List<SkyEventDef> events, Map<BlockPos, Block> now) {
        for (SkyEventDef sky : events) {
            ResourceLocation named = sky.item;
            ResourceLocation lightName = sky.lightBlock;
            if (named == null || lightName == null || !named.equals(star.getItem().getItem().getRegistryName())) { continue; }
            Block lamp = Registries.find(ForgeRegistries.BLOCKS, lightName);
            if (lamp == null || lamp == Blocks.AIR) {
                if (WARNED.add(lightName.toString())) { ContentLog.LOGGER.error("A skyEvents star names the lightBlock '{}', which is no block, so it gives no light", lightName); }
                continue;
            }
            BlockPos at = new BlockPos(star);
            if (!world.isBlockLoaded(at)) { continue; }
            if (world.isAirBlock(at)) { world.setBlockState(at, lamp.getDefaultState()); }
            if (world.getBlockState(at).getBlock() == lamp) { now.put(at, lamp); }
        }
    }
}
