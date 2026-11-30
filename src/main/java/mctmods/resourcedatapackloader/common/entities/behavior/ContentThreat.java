package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardIds;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.worldgen.TemplateMemo;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;
import net.neoforged.neoforge.transfer.item.ItemUtil;

public final class ContentThreat {
    private static final int SAMPLE = 100;
    private static final double REACH = 128.0D * 128.0D;
    private static final Identifier KEY = ResourceDataPackLoader.id("threatitems");
    private static final Map<UUID, Integer> BANDS = PlayerLogout.track(new HashMap<>());
    private static final Map<Level, List<Carrier>> CARRIERS = new HashMap<>();
    private static final Map<Level, Integer> OTHERS = new HashMap<>();
    private static volatile Map<Level, List<Spot>> spots = Map.of();
    private static final List<Entry> ENTRIES = new ArrayList<>();
    private static final Map<Integer, String> SAYS = new HashMap<>();
    private static final TemplateMemo<Boolean> LIVE = new TemplateMemo<>();
    private static int[] scratch = new int[0];
    private static int[] levels = new int[0];
    private static int most;
    private static float spawnRate;
    private static float notice;

    private ContentThreat() {}

    private record Entry(Item item, int level, int count, boolean batch) {
        boolean matches(ItemStack stack) { return stack.getItem() == item; }
    }

    private record Carrier(Entity entity, int band) {}

    private record Spot(double x, double y, double z, int band) {}

    private static boolean disabled() { return !LIVE.get(ContentThreat::read); }

    private static boolean read() {
        ENTRIES.clear();
        SAYS.clear();
        IntList bands = new IntArrayList();
        for (String entry : ContentControl.list(ContentControl.SPAWNING, "threatLevels", Config.worldgen.threatLevels())) {
            try { bands.add(Integer.parseInt(entry.trim())); }
            catch (NumberFormatException wrong) { ContentLog.LOGGER.error("threatLevels names '{}', which is not a number, skipping it", entry); }
        }
        levels = bands.toIntArray();
        most = ContentControl.number(ContentControl.SPAWNING, "threatMost", Config.worldgen.threatMost());
        spawnRate = Math.max(0.0F, ContentControl.decimal(ContentControl.SPAWNING, "threatSpawnRate", Config.worldgen.threatSpawnRate()));
        notice = Math.max(0.0F, ContentControl.decimal(ContentControl.SPAWNING, "threatNotice", Config.worldgen.threatNotice()));
        for (int i = 1; i < levels.length; i++) {
            if (levels[i] <= levels[i - 1]) {
                ContentLog.LOGGER.error("threatLevels must rise from one band to the next, {} after {} does not, so the threat level is off", levels[i], levels[i - 1]);
                levels = new int[0];
                break;
            }
        }
        for (String entry : ContentControl.list(ContentControl.SPAWNING, "threatItems", Config.worldgen.threatItems())) { parse(entry); }
        for (String entry : ContentControl.list(ContentControl.SPAWNING, "threatSays", Config.worldgen.threatSays())) {
            String[] parts = Settings.split(entry);
            if (parts == null) {
                ContentLog.LOGGER.error("threatSays entry '{}' needs the form band=message, skipping it", entry);
                continue;
            }
            try { SAYS.put(Integer.parseInt(parts[0]), parts[1]); }
            catch (NumberFormatException wrong) { ContentLog.LOGGER.error("threatSays entry '{}' names band '{}', which is not a number, skipping it", entry, parts[0]); }
        }
        scratch = new int[ENTRIES.size()];
        boolean on = levels.length > 0 && !ENTRIES.isEmpty();
        if (on) { ContentLog.LOGGER.debug("The threat level watches {} item entry/entries over {} band(s), scaling hostile spawns by {} and noticing {} block(s) farther at the top", ENTRIES.size(), levels.length, spawnRate, notice); }
        return on;
    }

    private static void parse(String entry) {
        String[] sides = Settings.split(entry);
        if (sides == null) {
            ContentLog.LOGGER.error("threatItems entry '{}' needs the form item=level,count[,each|batch], skipping it", entry);
            return;
        }
        String[] parts = sides[1].split(",");
        if (parts.length < 2 || parts.length > 3) {
            ContentLog.LOGGER.error("threatItems entry '{}' needs a level and a count after the =, skipping it", entry);
            return;
        }
        int level;
        int count;
        try {
            level = Integer.parseInt(parts[0].trim());
            count = Integer.parseInt(parts[1].trim());
        }
        catch (NumberFormatException wrong) {
            ContentLog.LOGGER.error("threatItems entry '{}' has a level or count that is not a number, skipping it", entry);
            return;
        }
        if (level <= 0 || count <= 0) {
            ContentLog.LOGGER.error("threatItems entry '{}' needs a level and a count above 0, skipping it", entry);
            return;
        }
        boolean batch = false;
        if (parts.length == 3) {
            String mode = Settings.lower(parts[2]);
            if ("batch".equals(mode)) { batch = true; }
            else if (!"each".equals(mode)) {
                ContentLog.LOGGER.error("threatItems entry '{}' ends in '{}', which is neither each nor batch, skipping it", entry, parts[2].trim());
                return;
            }
        }
        ItemStack stack = ContentStacks.parse(KEY, sides[0], 1);
        if (stack.isEmpty()) { return; }
        ENTRIES.add(new Entry(stack.getItem(), level, Math.min(count, stack.getMaxStackSize()), batch));
    }

    public static void onServerTick(ServerTickEvent.Post event) {
        MinecraftServer server = event.getServer();
        if (server.getTickCount() % SAMPLE != 0) { return; }
        if (disabled()) {
            spots = Map.of();
            return;
        }
        Map<Level, List<Spot>> found = new HashMap<>();
        for (ServerLevel level : server.getAllLevels()) { found.put(level, sample(level)); }
        spots = Map.copyOf(found);
    }

    public static void onLevelUnload(LevelEvent.Unload event) {
        if (!(event.getLevel() instanceof Level level)) { return; }
        CARRIERS.remove(level);
        OTHERS.remove(level);
    }

    private static List<Spot> sample(ServerLevel level) {
        List<Carrier> carriers = new ArrayList<>();
        List<Spot> placed = new ArrayList<>();
        int others = 0;
        int highest = 0;
        for (Entity entity : level.getAllEntities()) {
            if (entity.isRemoved()) { continue; }
            int score = score(entity);
            int band = 0;
            while (band < levels.length && score >= levels[band]) { band++; }
            if (entity instanceof ServerPlayer player) { noteBand(player, score, band); }
            if (band == 0) { continue; }
            carriers.add(new Carrier(entity, band));
            placed.add(new Spot(entity.getX(), entity.getY(), entity.getZ(), band));
            if (entity instanceof Player) { continue; }
            others++;
            highest = Math.max(highest, band);
        }
        CARRIERS.put(level, carriers.isEmpty() ? Collections.emptyList() : carriers);
        Integer before = OTHERS.put(level, others);
        if (before == null ? others > 0 : before != others) { ContentLog.LOGGER.debug("Dimension {} holds {} threat carrier(s) beyond the players, the highest in band {} of {}", level.dimension().identifier(), others, highest, levels.length); }
        return List.copyOf(placed);
    }

    private static void noteBand(ServerPlayer player, int score, int band) {
        Integer before = BANDS.put(player.getUUID(), band);
        if (before != null && before == band) { return; }
        ContentLog.LOGGER.debug("Player {} carries a threat score of {} and stands in band {} of {}", player.getName().getString(), score, band, levels.length);
        if (before == null) { return; }
        String said = SAYS.get(band);
        if (said != null && !said.isEmpty()) { Says.tell(player, CardIds.THREAT, ChatFormatting.YELLOW, said); }
    }

    private static int score(Entity entity) {
        int[] held = scratch;
        Arrays.fill(held, 0);
        if (entity instanceof Player player) {
            if (player.isCreative() || player.isSpectator()) { return 0; }
            tally(held, player.getInventory().getNonEquipmentItems());
            for (EquipmentSlot slot : EquipmentSlot.VALUES) {
                if (slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR || slot == EquipmentSlot.OFFHAND) { tally(held, player.getItemBySlot(slot)); }
            }
            tally(held, ContentCurios.worn(player, stack -> !stack.isEmpty()));
        }
        else if (entity instanceof ItemEntity item) { tally(held, item.getItem()); }
        else {
            ResourceHandler<ItemResource> handler = entity.getCapability(Capabilities.Item.ENTITY);
            if (handler != null) {
                for (int slot = 0; slot < handler.size(); slot++) { tally(held, ItemUtil.getStack(handler, slot)); }
            }
            else if (entity instanceof LivingEntity living) {
                for (EquipmentSlot slot : EquipmentSlot.VALUES) {
                    if (slot.getType() == EquipmentSlot.Type.HAND || slot.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) { tally(held, living.getItemBySlot(slot)); }
                }
            }
            else { return 0; }
        }
        int score = 0;
        for (int i = 0; i < held.length; i++) {
            if (held[i] <= 0) { continue; }
            Entry entry = ENTRIES.get(i);
            score += entry.batch() ? entry.level() * (held[i] / entry.count()) : entry.level() * Math.min(held[i], entry.count());
        }
        return most >= 0 ? Math.min(score, most) : score;
    }

    private static void tally(int[] held, Iterable<ItemStack> stacks) { for (ItemStack stack : stacks) { tally(held, stack); } }

    private static void tally(int[] held, ItemStack stack) {
        if (stack.isEmpty()) { return; }
        for (int i = 0; i < held.length; i++) {
            if (ENTRIES.get(i).matches(stack)) { held[i] += stack.getCount(); }
        }
    }

    private static int bandNear(Level level, double x, double y, double z, double reachSq) {
        List<Carrier> carriers = CARRIERS.get(level);
        if (carriers == null) { return 0; }
        int found = 0;
        for (Carrier carrier : carriers) {
            if (carrier.band() <= found || carrier.entity().isRemoved() || carrier.entity().distanceToSqr(x, y, z) > reachSq) { continue; }
            found = carrier.band();
        }
        return found;
    }

    public static float spawnRate(Level level, BlockPos pos) {
        if (disabled() || spawnRate == 1.0F) { return 1.0F; }
        int band = bandNear(level, pos.getX() + 0.5D, pos.getY(), pos.getZ() + 0.5D, REACH);
        if (band == 0) { return 1.0F; }
        return 1.0F + (spawnRate - 1.0F) * band / levels.length;
    }

    public static boolean barred(Entity entity) {
        int least = least(entity);
        if (least <= 0) { return false; }
        if (disabled()) { return true; }
        return bandNear(entity.level(), entity.getX(), entity.getY(), entity.getZ(), REACH) < least;
    }

    public static boolean deniedAtGeneration(Entity entity) {
        int least = least(entity);
        if (least <= 0) { return false; }
        List<Spot> near = spots.get(entity.level());
        if (near == null) { return true; }
        for (Spot spot : near) {
            if (spot.band() >= least && entity.distanceToSqr(spot.x(), spot.y(), spot.z()) <= REACH) { return false; }
        }
        return true;
    }

    private static int least(Entity entity) {
        EntityVariantDef def = ContentEntities.def(entity);
        return def == null ? 0 : def.threatLeast();
    }

    public static boolean docile(@Nullable LivingEntity target, Entity mob) { return target instanceof Player player && calm(player, mob); }

    public static boolean plainNearestTarget(Object goal) { return goal.getClass() == NearestAttackableTargetGoal.class; }

    private static boolean calm(Player player, Entity mob) {
        EntityVariantDef def = ContentEntities.def(mob);
        int least = def == null ? 0 : def.threatHostile();
        if (least <= 0) { return false; }
        if (disabled()) { return true; }
        Integer band = BANDS.get(player.getUUID());
        return band == null || band < least;
    }

    public static double notice(Entity owner, double base) {
        if (disabled() || notice <= 0.0F) { return base; }
        double reach = base + notice;
        int band = bandNear(owner.level(), owner.getX(), owner.getY(), owner.getZ(), reach * reach);
        if (band == 0) { return base; }
        return base + notice * band / levels.length;
    }
}
