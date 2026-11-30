package mctmods.resourcedatapackloader.common.exposures;

import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ExposureLevelDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.dimension.ExposurePlaces;
import mctmods.resourcedatapackloader.common.util.dimension.ExposureSpread;
import mctmods.resourcedatapackloader.common.util.entity.Players;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.common.util.worldgen.GenHeights;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.integration.CompatHandler;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentExposures {
    private static final Map<ExposureDef, Map<Block, Integer>> BLOCK_LEVELS = new IdentityHashMap<>();
    private static final Map<ExposureDef, Map<ItemMatch, Integer>> ITEM_LEVELS = new IdentityHashMap<>();
    private static final Map<ExposureDef, DamageSource> SOURCES = new IdentityHashMap<>();
    private static final Map<ExposureDef, Potion[]> MARKERS = new IdentityHashMap<>();
    private static final Map<PotionEffectDef, Potion> EXTRAS = new IdentityHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private ContentExposures() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        ContentRegistry.reloadExposures();
        BLOCK_LEVELS.clear();
        ITEM_LEVELS.clear();
        SOURCES.clear();
        MARKERS.clear();
        EXTRAS.clear();
    }

    public static boolean enabled() { return !ContentRegistry.exposures().isEmpty(); }

    public static boolean spreads() {
        for (ExposureDef def : ContentRegistry.exposures()) {
            if (def.spreads()) { return true; }
        }
        return false;
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player == null || player.world == null || player.world.isRemote) { return; }
        for (ExposureDef def : ContentRegistry.exposures()) { tick(def, player); }
    }

    private static void tick(ExposureDef def, EntityPlayer player) {
        EntityPlayerMP server = Players.serverPlayer(player);
        if (def.skipsCreative && (player.isCreative() || player.isSpectator())) {
            applyLevel(def, player, 0);
            if (server != null) { CardEvents.exposureLevel(server, def, 0); }
            return;
        }
        if (player.ticksExisted % def.scanInterval == 0) {
            int level = scan(def, player);
            applyLevel(def, player, level);
            if (server != null) { CardEvents.exposureLevel(server, def, level); }
            spreadFrom(def, player, level);
        }
        damageTick(def, player);
    }

    private static void tickMob(ExposureDef def, EntityLivingBase mob) {
        boolean catches = ExposureSpread.catches(def, mob);
        if (!catches && ExposureSpread.carrierLevel(def, mob) <= 0) { return; }
        if (mob.ticksExisted % def.scanInterval == 0) {
            int level = catches && !def.immunity.covers(mob) ? capped(def, ExposureSpread.caughtLevel(def, mob)) : 0;
            if (catches) { applyLevel(def, mob, level); }
            spreadFrom(def, mob, level);
        }
        if (catches) { damageTick(def, mob); }
    }

    private static void spreadFrom(ExposureDef def, EntityLivingBase entity, int level) {
        if (!def.spreads()) { return; }
        int spreading = Math.max(ExposureSpread.carrierLevel(def, entity), def.contagious ? level : 0);
        ExposureSpread.spread(def, entity, capped(def, spreading));
    }

    private static int capped(ExposureDef def, int level) { return Math.min(def.levels.size(), level); }

    private static int scan(ExposureDef def, EntityPlayer player) {
        if (!def.inDimensions.isEmpty() && !def.inDimensions.contains(player.dimension)) { return 0; }
        if (def.immunity.covers(player)) { return 0; }
        int most = def.levels.size();
        int level = Math.max(def.dimensions.getOrDefault(player.dimension, 0), scanItems(def, player, most));
        level = Math.max(level, Math.max(ExposureSpread.weatherLevel(def, player), ExposureSpread.caughtLevel(def, player)));
        level = Math.max(level, ExposurePlaces.level(def, player));
        if (level >= most) { return most; }
        return Math.max(level, scanWorld(def, player, most));
    }

    private static int scanItems(ExposureDef def, EntityPlayer player, int most) {
        Map<ItemMatch, Integer> levels = itemLevels(def);
        if (levels.isEmpty()) { return 0; }
        int level = scanList(levels, player.inventory.mainInventory, 0, most);
        if (level >= most) { return level; }
        level = scanList(levels, player.inventory.offHandInventory, level, most);
        if (level >= most) { return level; }
        level = scanList(levels, player.inventory.armorInventory, level, most);
        if (level >= most) { return level; }
        return scanList(levels, Worn.baubles(player), level, most);
    }

    private static int scanList(Map<ItemMatch, Integer> levels, List<ItemStack> list, int level, int most) {
        for (ItemStack stack : list) {
            if (stack.isEmpty()) { continue; }
            for (Map.Entry<ItemMatch, Integer> entry : levels.entrySet()) {
                if (entry.getValue() > level && entry.getKey().matches(stack)) { level = entry.getValue(); }
            }
            if (level >= most) { return level; }
        }
        return level;
    }

    private static int scanWorld(ExposureDef def, EntityPlayer player, int most) {
        Map<Block, Integer> levels = blockLevels(def);
        int radius = def.range;
        if (levels.isEmpty() || radius <= 0) { return 0; }
        World world = player.world;
        int radiusSq = radius * radius;
        int centerX = MathHelper.floor(player.posX);
        int centerY = MathHelper.floor(player.posY);
        int centerZ = MathHelper.floor(player.posZ);
        int lowest = Math.max(GenHeights.floor(world, 0), centerY - radius);
        int highest = Math.min(GenHeights.ceiling(world, CompatHandler.VANILLA_HEIGHT) - 1, centerY + radius);
        int level = 0;
        int sources = 0;
        for (int chunkX = centerX - radius >> 4; chunkX <= centerX + radius >> 4; chunkX++) {
            for (int chunkZ = centerZ - radius >> 4; chunkZ <= centerZ + radius >> 4; chunkZ++) {
                Chunk chunk = world.getChunkProvider().getLoadedChunk(chunkX, chunkZ);
                if (chunk == null) { continue; }
                int fromX = Math.max(centerX - radius, chunkX << 4);
                int toX = Math.min(centerX + radius, (chunkX << 4) + 15);
                int fromZ = Math.max(centerZ - radius, chunkZ << 4);
                int toZ = Math.min(centerZ + radius, (chunkZ << 4) + 15);
                for (int y = lowest; y <= highest; y++) {
                    int offY = (y - centerY) * (y - centerY);
                    for (int x = fromX; x <= toX; x++) {
                        int offX = (x - centerX) * (x - centerX);
                        for (int z = fromZ; z <= toZ; z++) {
                            int offZ = (z - centerZ) * (z - centerZ);
                            if (offX + offY + offZ > radiusSq) { continue; }
                            Integer found = levels.get(chunk.getBlockState(x & 15, y, z & 15).getBlock());
                            if (found == null || found <= 0) { continue; }
                            if (found > level) { level = found; }
                            if (level >= most) { return most; }
                            sources++;
                        }
                    }
                }
            }
        }
        if (level > 0 && level < most && def.sourcesForNextLevel > 0 && sources >= def.sourcesForNextLevel) { return level + 1; }
        return level;
    }

    private static void applyLevel(ExposureDef def, EntityLivingBase living, int level) {
        int duration = def.scanInterval * 2 + 20;
        Potion[] markers = markers(def);
        for (int index = 0; index < markers.length; index++) {
            if (index + 1 == level) { continue; }
            if (markers[index] != null) { removeMarker(def, living, markers[index], duration); }
        }
        if (level <= 0) { return; }
        ExposureLevelDef entry = def.levels.get(level - 1);
        Potion marker = markers[level - 1];
        if (marker == null) { return; }
        living.addPotionEffect(new PotionEffect(marker, duration, 0, false, true));
        for (PotionEffectDef extra : entry.extras) {
            Potion potion = extraPotion(extra);
            if (potion == null) { continue; }
            living.addPotionEffect(PotionEffects.build(potion, extra, extra.duration > 0 ? extra.duration : duration, extra.showParticles));
        }
    }

    private static void removeMarker(ExposureDef def, EntityLivingBase living, Potion marker, int bound) {
        PotionEffect held = living.getActivePotionEffect(marker);
        if (held == null || held.getAmplifier() != 0 || held.getIsAmbient() || !held.doesShowParticles() || held.getDuration() > bound || sharedByOther(def, marker)) { return; }
        living.removePotionEffect(marker);
    }

    private static boolean sharedByOther(ExposureDef def, Potion marker) {
        for (ExposureDef other : ContentRegistry.exposures()) {
            if (other != def && Arrays.asList(markers(other)).contains(marker)) { return true; }
        }
        return false;
    }

    public static int levelOf(ExposureDef def, EntityLivingBase living) {
        Potion[] markers = markers(def);
        int level = 0;
        for (int index = 0; index < markers.length; index++) {
            if (markers[index] != null && living.isPotionActive(markers[index])) { level = index + 1; }
        }
        return level;
    }

    public static void reset(EntityLivingBase living) {
        for (ExposureDef def : ContentRegistry.exposures()) {
            applyLevel(def, living, 0);
            String tag = "RDPLExposure" + def.name;
            if (living.getEntityData().hasKey(tag)) { living.getEntityData().setInteger(tag, 0); }
        }
    }

    private static void damageTick(ExposureDef def, EntityLivingBase living) {
        int level = levelOf(def, living);
        ExposureLevelDef active = level > 0 ? def.levels.get(level - 1) : null;
        NBTTagCompound data = living.getEntityData();
        String tag = "RDPLExposure" + def.name;
        if (active != null && active.damage > 0.0F && active.damageInterval > 0) {
            int timer = data.getInteger(tag) + 1;
            if (timer >= active.damageInterval) {
                timer = 0;
                living.attackEntityFrom(source(def), active.damage);
            }
            data.setInteger(tag, timer);
        }
        else if (data.hasKey(tag)) { data.setInteger(tag, 0); }
    }

    private static Potion[] markers(ExposureDef def) {
        return MARKERS.computeIfAbsent(def, held -> {
            Potion[] markers = new Potion[held.levels.size()];
            for (int index = 0; index < markers.length; index++) { markers[index] = Potion.getPotionFromResourceLocation(held.levels.get(index).effect); }
            return markers;
        });
    }

    @Nullable private static Potion extraPotion(PotionEffectDef extra) { return EXTRAS.computeIfAbsent(extra, held -> Potion.getPotionFromResourceLocation(held.potion)); }

    private static DamageSource source(ExposureDef def) { return SOURCES.computeIfAbsent(def, held -> new DamageSource("rdpl." + held.name).setDamageBypassesArmor().setDamageIsAbsolute()); }

    private static Map<Block, Integer> blockLevels(ExposureDef def) {
        return BLOCK_LEVELS.computeIfAbsent(def, held -> {
            Map<Block, Integer> levels = new IdentityHashMap<>();
            for (Map.Entry<ResourceLocation, Integer> entry : held.blocks.entrySet()) {
                Block block = resolve(held, entry.getKey());
                if (block != null) { levels.put(block, entry.getValue()); }
            }
            return levels;
        });
    }

    private static Map<ItemMatch, Integer> itemLevels(ExposureDef def) {
        return ITEM_LEVELS.computeIfAbsent(def, held -> {
            Map<ItemMatch, Integer> levels = new IdentityHashMap<>();
            for (Map.Entry<String, Integer> entry : held.items.entrySet()) {
                ItemMatch match = ItemMatch.parse(held.registryName, entry.getKey());
                if (match != null) { levels.put(match, entry.getValue()); }
            }
            return levels;
        });
    }

    @Nullable private static Block resolve(ExposureDef def, ResourceLocation name) {
        Block found = Registries.find(ForgeRegistries.BLOCKS, name);
        if (found == null) { ContentLog.LOGGER.error("Exposure {} names block {}, which is not registered, so it is ignored", def.registryName, name); }
        return found;
    }

    public static final class Mobs {
        private Mobs() {}

        @SubscribeEvent public static void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
            EntityLivingBase living = event.getEntityLiving();
            if (living instanceof EntityPlayer || living.world.isRemote) { return; }
            for (ExposureDef def : ContentRegistry.exposures()) {
                if (def.spreads()) { tickMob(def, living); }
            }
        }
    }
}
