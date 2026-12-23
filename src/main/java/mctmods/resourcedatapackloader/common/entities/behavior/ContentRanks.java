package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.entities.ai.BlockRestore;
import mctmods.resourcedatapackloader.common.entities.ai.StealContainerGoal;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankBehaviorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankRandomDef;
import mctmods.resourcedatapackloader.common.entities.spawning.ContentSpawnGate;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankScalingDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.MapMaker;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.InventoryCarrier;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentRanks {
    public static final String ANY_KILL = "*";
    private static final List<Pending> PENDING = new ArrayList<>();
    private static final String RANK = "rdplRank";
    private static final String STEPS = "rdplRankSteps";
    private static final String GEAR_PENDING = "rdplRankGear";
    private static final String LAYERS = "rdplRankLayers";
    private static final int RESTORE = 20;
    private static final String NAME = "RDPL rank";
    private static final UUID HEALTH = UUID.fromString("6f1a3c52-9b0e-4d7a-8a41-2e5c0d9b7a21");
    private static final UUID DAMAGE = UUID.fromString("6f1a3c52-9b0e-4d7a-8a41-2e5c0d9b7a22");
    private static final Map<String, Attribute> ATTRIBUTES = Map.of("armor", Attributes.ARMOR, "followRange", Attributes.FOLLOW_RANGE, "knockbackResistance", Attributes.KNOCKBACK_RESISTANCE, "speed", Attributes.MOVEMENT_SPEED);
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, RankDef> DEFS = new LinkedHashMap<>();
    private static final Map<Entity, List<ItemStack>> GEAR = new MapMaker().weakKeys().makeMap();
    private static final Map<String, DigRules> RULES = new HashMap<>();

    private ContentRanks() {}

    public static boolean load() {
        if (!GENERATION.stale()) { return !DEFS.isEmpty(); }
        DEFS.clear();
        RULES.clear();
        MobGearPool.clear();
        Json.eachFile(PackManager.RANKS, "rank definition", ContentRanks::read);
        DEFS.values().removeIf(ContentRanks::unregistered);
        if (!DEFS.isEmpty()) { Summary.info("ranks", "Loaded " + DEFS.size() + " mob rank(s)"); }
        return !DEFS.isEmpty();
    }

    public static boolean stealing() {
        for (RankDef def : DEFS.values()) {
            if (def.steals()) { return true; }
        }
        return false;
    }

    public static String rankOf(Entity entity) { return entity.getPersistentData().getString(RANK); }

    public static String killKey(String namespace, String entry) {
        if (entry.equals(ANY_KILL)) { return entry; }
        if (entry.startsWith("#")) { return entry.toLowerCase(Locale.ROOT); }
        int at = entry.indexOf('@');
        return at < 0 ? entry : entry.substring(0, at) + "@" + key(namespace, entry.substring(at + 1).trim());
    }

    @Nullable public static Integer killWorth(Map<String, Integer> points, Entity died, String killed) {
        String rank = rankOf(died);
        Integer worth = rank.isEmpty() ? null : points.get(killed + "@" + rank);
        if (worth == null) { worth = points.get(killed); }
        if (worth == null) {
            for (Map.Entry<String, Integer> entry : points.entrySet()) {
                if (entry.getKey().startsWith("#") && MobStats.targets(Collections.singletonList(entry.getKey()), died)) { return entry.getValue(); }
            }
            worth = points.get(ANY_KILL);
        }
        return worth;
    }

    public static String key(String namespace, String rank) { return rank.isEmpty() || rank.indexOf(':') >= 0 ? rank : namespace + ":" + rank; }

    private static void read(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "rank definition");
        if (json == null) { return; }
        RankDef def = ContentRankParser.parse(key, json);
        if (def != null) { LastWins.put(DEFS, "Rank definition", key.toString(), def); }
    }

    private static boolean unregistered(RankDef def) {
        boolean missing = false;
        List<String> items = new ArrayList<>(def.equipment().values());
        if (def.digs() && !def.digItem().isEmpty()) { items.add(def.digItem()); }
        for (String exclude : def.random().exclude()) {
            if (exclude.indexOf(':') >= 0) { items.add(exclude); }
        }
        for (String item : items) {
            if (ContentStacks.item(ResourceLocation.tryParse(item)) == null) {
                ContentLog.LOGGER.error("Rank {} names item '{}', which nothing registers, ignoring the rank", def.key(), item);
                missing = true;
            }
        }
        for (String id : def.entities()) {
            if (id.startsWith("#") || MobStats.selector(id)) { continue; }
            ResourceLocation entity = ResourceLocation.tryParse(id);
            if (entity == null || !ForgeRegistries.ENTITY_TYPES.containsKey(entity)) {
                ContentLog.LOGGER.error("Rank {} names entity '{}', which is not an entity, ignoring the rank", def.key(), id);
                missing = true;
            }
        }
        for (String potion : def.effects().keySet()) {
            if (ContentEffects.find(potion) == null) {
                ContentLog.LOGGER.error("Rank {} wants effect '{}', which nothing registers, ignoring the rank", def.key(), potion);
                missing = true;
            }
        }
        if (def.digs()) {
            RankBehaviorDef behavior = def.behavior();
            DigRules rules = DigRules.compile(def.key(), behavior.digBlocks(), behavior.digTileEntities(), behavior.digWhenBlocked(), behavior.digRepair(), behavior.digOffhand());
            if (rules == null) { missing = true; }
            else { RULES.put(def.key().toString(), rules); }
        }
        if (RankBehavior.unusable(def)) { missing = true; }
        return missing;
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide() || DEFS.isEmpty() || !(event.getEntity() instanceof Mob mob)) { return; }
        CompoundTag data = mob.getPersistentData();
        if (data.contains(RANK) || data.contains(LAYERS)) {
            arm(mob, applied(data));
            return;
        }
        List<RankDef> matches = new ArrayList<>();
        List<RankDef> layers = new ArrayList<>();
        for (RankDef each : DEFS.values()) {
            if (!rolls(each, mob)) { continue; }
            if (each.layer()) { layers.add(each); }
            else { matches.add(each); }
        }
        RankDef def = WeightedPicks.pick(matches, RankDef::weight, mob.getRandom());
        if (def == null && layers.isEmpty()) { return; }
        boolean named = mob.hasCustomName();
        boolean geared = false;
        if (def != null) {
            data.putString(RANK, def.key().toString());
            RankBehavior.roll(mob, def);
            float steps = RankScaling.steps(mob, def.scaling());
            if (def.scaling() != null) { data.putFloat(STEPS, steps); }
            impose(mob, def, steps, named);
            geared = givesGear(def);
            queue(mob, def);
        }
        if (!layers.isEmpty()) {
            CompoundTag held = new CompoundTag();
            for (RankDef layer : layers) {
                float steps = RankScaling.steps(mob, layer.scaling());
                held.putFloat(layer.key().toString(), steps);
                impose(mob, layer, steps, named);
                geared |= givesGear(layer);
                queue(mob, layer);
            }
            data.put(LAYERS, held);
        }
        if (geared) { data.putBoolean(GEAR_PENDING, true); }
        arm(mob, applied(data));
        if (ContentLog.LOGGER.debugEnabled()) { ContentLog.LOGGER.debug("Rank {} and {} layer(s) rolled for {} at {}", def == null ? "none" : def.key(), layers.size(), ForgeRegistries.ENTITY_TYPES.getKey(mob.getType()), mob.blockPosition()); }
    }

    private static boolean rolls(RankDef def, Mob mob) { return MobStats.targets(def.entities(), mob) && !MobStats.targets(def.except(), mob) && (def.dimensions().isEmpty() || CardPlace.inAny(def.dimensions(), mob.level())) && (def.gate() == SpawnGateDef.NONE || ContentSpawnGate.holds(def.gate(), mob)); }

    private static void impose(Mob mob, RankDef def, float steps, boolean named) {
        RankScalingDef scaling = RankScaling.of(def);
        float health = Math.max(0.1F, RankScaling.add(def.health(), scaling.health(), steps));
        if (MobStats.scale(mob, Attributes.MAX_HEALTH, modifier(def, HEALTH, "health"), health, NAME)) { mob.setHealth(mob.getHealth() * health); }
        MobStats.scale(mob, Attributes.ATTACK_DAMAGE, modifier(def, DAMAGE, "damage"), Math.max(0.0F, RankScaling.add(def.damage(), scaling.damage(), steps)), NAME);
        for (Map.Entry<String, Float> entry : def.attributes().entrySet()) { MobStats.scale(mob, ATTRIBUTES.get(entry.getKey()), modifier(def, UUID.nameUUIDFromBytes((NAME + " " + entry.getKey()).getBytes(StandardCharsets.UTF_8)), "attribute " + entry.getKey()), entry.getValue(), NAME); }
        ContentEntityApply.effects(mob, def.effects(), def.key());
        if (!named && !def.label().isEmpty()) { mob.setCustomName(named(def.label(), mob)); }
    }

    private static UUID modifier(RankDef def, UUID primary, String stat) { return def.layer() ? UUID.nameUUIDFromBytes(("rdplRankLayer|" + stat + "|" + def.key()).getBytes(StandardCharsets.UTF_8)) : primary; }

    private static List<RankDef> applied(CompoundTag data) {
        List<RankDef> found = new ArrayList<>();
        RankDef primary = DEFS.get(data.getString(RANK));
        if (primary != null) { found.add(primary); }
        CompoundTag layers = data.getCompound(LAYERS);
        for (RankDef def : DEFS.values()) {
            if (def.layer() && layers.contains(def.key().toString())) { found.add(def); }
        }
        return found;
    }

    private static float stepsOf(CompoundTag data, RankDef def) { return def.layer() ? data.getCompound(LAYERS).getFloat(def.key().toString()) : data.getFloat(STEPS); }

    private static boolean givesGear(RankDef def) { return !def.equipment().isEmpty() || def.random() != RankRandomDef.NONE || scalesGear(def.scaling()) || !def.digItem().isEmpty() || !def.behavior().uses().isEmpty() || def.picksUpLoot() != null; }

    private static boolean scalesGear(@Nullable RankScalingDef scaling) { return scaling != null && (scaling.armor() > 0.0F || scaling.weapon() > 0.0F || scaling.enchant() > 0.0F); }

    private static void arm(Mob mob, List<RankDef> defs) {
        boolean digs = false;
        boolean doors = false;
        boolean steals = false;
        for (RankDef def : defs) {
            if (def.digs() && !digs) {
                digs = true;
                if (mob instanceof PathfinderMob creature) { MobAbilities.dig(creature, true, RULES.getOrDefault(def.key().toString(), DigRules.ANY)); }
                else if (ContentLog.LOGGER.debugEnabled()) { ContentLog.LOGGER.debug("Rank {} digs, but {} is not a walking creature, skipping it", def.key(), ForgeRegistries.ENTITY_TYPES.getKey(mob.getType())); }
            }
            if (def.breaksDoors() && !doors) {
                doors = true;
                Goal task = MobAbilities.breakDoor(mob);
                if (task != null) { mob.goalSelector.addGoal(1, task); }
            }
            if (def.steals() && !steals && mob instanceof PathfinderMob creature) {
                steals = true;
                mob.goalSelector.addGoal(5, new StealContainerGoal(creature));
            }
            RankBehavior.arm(mob, def);
        }
    }

    public static void onTick(LivingEvent.LivingTickEvent event) {
        if (!(event.getEntity() instanceof Mob mob) || mob.level().isClientSide()) { return; }
        CompoundTag data = mob.getPersistentData();
        if (!data.contains(GEAR_PENDING)) { return; }
        data.remove(GEAR_PENDING);
        List<RankDef> defs = applied(data);
        boolean digging = false;
        for (RankDef def : defs) { digging |= def.digs() && !def.behavior().digOffhand(); }
        for (RankDef def : defs) { gear(mob, def, stepsOf(data, def), digging); }
    }

    private static void gear(Mob mob, RankDef def, float steps, boolean digging) {
        RankScalingDef scaling = RankScaling.of(def);
        RankRandomDef random = def.random();
        MobGear.fixed(mob, def.equipment(), def.dropChance(), def.key().toString());
        if (def.digs() && def.behavior().digOffhand()) { MobAbilities.armPick(mob, def.digItem(), def.dropChance(), def.key().toString(), true); }
        RankBehavior.give(mob, def);
        MobGear.random(mob, RankScaling.chance(random.armor(), scaling.armor(), steps), RankScaling.chance(random.armorPiece(), scaling.armor(), steps), RankScaling.chance(random.weapon(), scaling.weapon(), steps), RankScaling.chance(random.offhand(), scaling.weapon(), steps), RankScaling.chance(random.enchant(), scaling.enchant(), steps), random, digging, def.dropChance());
        if (def.picksUpLoot() != null) { mob.setCanPickUpLoot(def.picksUpLoot()); }
        if (def.digs() && !def.behavior().digOffhand()) { MobAbilities.armPick(mob, def.digItem(), def.dropChance(), def.key().toString(), false); }
    }

    private static Component named(String label, Mob mob) {
        MutableComponent name = Component.empty();
        String[] parts = label.split("%s", -1);
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) { name.append(mob.getType().getDescription()); }
            name.append(Component.literal(parts[i]));
        }
        return name;
    }

    private static float lootOf(Entity entity) {
        if (!(entity instanceof Mob) || entity instanceof InventoryCarrier || entity instanceof AbstractChestedHorse) { return 1.0F; }
        float loot = 1.0F;
        for (RankDef def : applied(entity.getPersistentData())) { loot *= def.loot(); }
        return loot;
    }

    public static void onDeath(LivingDeathEvent event) {
        Entity entity = event.getEntity();
        if (lootOf(entity) == 1.0F) { return; }
        List<ItemStack> held = new ArrayList<>();
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack stack = ((Mob) entity).getItemBySlot(slot);
            if (!stack.isEmpty()) { held.add(stack.copy()); }
        }
        GEAR.put(entity, held);
    }

    public static void onDrops(LivingDropsEvent event) {
        Entity entity = event.getEntity();
        List<ItemStack> held = GEAR.remove(entity);
        float loot = lootOf(entity);
        if (loot == 1.0F) { return; }
        List<ItemEntity> more = new ArrayList<>();
        for (ItemEntity drop : event.getDrops()) {
            ItemStack stack = drop.getItem();
            if (stack.getMaxStackSize() <= 1 || held != null && carried(held, stack)) { continue; }
            float wanted = stack.getCount() * loot;
            int count = (int) wanted;
            if (entity.level().random.nextFloat() < wanted - count) { count++; }
            int most = stack.getMaxStackSize();
            ItemStack first = stack.copy();
            first.setCount(Math.min(count, most));
            drop.setItem(first);
            for (int left = count - most; left > 0; left -= most) {
                ItemStack rest = stack.copy();
                rest.setCount(Math.min(left, most));
                ItemEntity item = new ItemEntity(entity.level(), drop.getX(), drop.getY(), drop.getZ(), rest);
                item.setDeltaMovement(drop.getDeltaMovement());
                item.setDefaultPickUpDelay();
                more.add(item);
            }
        }
        event.getDrops().addAll(more);
    }

    private static boolean carried(List<ItemStack> held, ItemStack stack) {
        for (Iterator<ItemStack> each = held.iterator(); each.hasNext(); ) {
            if (ItemStack.matches(each.next(), stack)) {
                each.remove();
                return true;
            }
        }
        return false;
    }

    public static void onLevelTick(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.level instanceof ServerLevel level)) { return; }
        if (level.getGameTime() % RESTORE == 0) { BlockRestore.get(level).tick(level); }
        if (!PENDING.isEmpty()) { drain(level); }
    }

    private static void queue(Mob mob, RankDef def) {
        if (def.runs() != RunSpec.empty()) { PENDING.add(new Pending(mob, def)); }
    }

    private static void drain(ServerLevel level) {
        List<Pending> due = new ArrayList<>();
        for (Pending each : PENDING) {
            if (each.mob().level() == level) { due.add(each); }
        }
        PENDING.removeAll(due);
        for (Pending each : due) {
            if (each.mob().isAlive() && each.mob().isAddedToWorld()) { each.def().runs().runAs(each.mob(), "Rank " + each.def().key(), Map.of("entity", each.mob())); }
        }
    }

    private record Pending(Mob mob, RankDef def) {}
}
