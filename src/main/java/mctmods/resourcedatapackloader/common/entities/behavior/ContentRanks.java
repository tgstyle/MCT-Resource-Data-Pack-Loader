package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.entities.ai.BlockRestore;
import mctmods.resourcedatapackloader.common.entities.ai.StealContainerGoal;
import mctmods.resourcedatapackloader.common.entities.spawning.ContentSpawnGate;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankRandomDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankScalingDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserRanks;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.math.MathUtil;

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
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.AbstractChestHorse;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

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
    private static final Map<String, IAttribute> ATTRIBUTES = attributes();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<String, RankDef> DEFS = new LinkedHashMap<>();
    private static final Map<Entity, List<ItemStack>> GEAR = new MapMaker().weakKeys().makeMap();
    private static final Map<String, DigRules> RULES = new HashMap<>();

    private ContentRanks() {}

    private static Map<String, IAttribute> attributes() {
        Map<String, IAttribute> found = new LinkedHashMap<>();
        found.put("armor", SharedMonsterAttributes.ARMOR);
        found.put("followRange", SharedMonsterAttributes.FOLLOW_RANGE);
        found.put("knockbackResistance", SharedMonsterAttributes.KNOCKBACK_RESISTANCE);
        found.put("speed", SharedMonsterAttributes.MOVEMENT_SPEED);
        return found;
    }

    public static boolean load() {
        if (!GENERATION.stale()) { return !DEFS.isEmpty(); }
        DEFS.clear();
        Json.eachObject(PackManager.RANKS, "rank definition", ContentRanks::read);
        return !DEFS.isEmpty();
    }

    public static String rankOf(Entity entity) { return entity.getEntityData().getString(RANK); }

    public static String killKey(String namespace, String entry) {
        if (entry.equals(ANY_KILL)) { return entry; }
        if (IdNames.isTag(entry)) { return entry.toLowerCase(Locale.ROOT); }
        int at = entry.indexOf('@');
        return at < 0 ? entry : entry.substring(0, at) + "@" + IdNames.namespaced(entry.substring(at + 1).trim(), namespace);
    }

    @Nullable public static Integer killWorth(Map<String, Integer> points, Entity died, String killed) {
        String rank = rankOf(died);
        Integer worth = rank.isEmpty() ? null : points.get(killed + "@" + rank);
        if (worth == null) { worth = points.get(killed); }
        if (worth == null) {
            for (Map.Entry<String, Integer> entry : points.entrySet()) {
                if (IdNames.isTag(entry.getKey()) && MobStats.targets(Collections.singletonList(entry.getKey()), died)) { return entry.getValue(); }
            }
            worth = points.get(ANY_KILL);
        }
        return worth;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        RankDef def = ContentParserRanks.parse(key, json);
        if (def != null) { LastWins.put(DEFS, "Rank definition", key.toString(), def); }
    }

    public static void verify() {
        RULES.clear();
        MobGearPool.clear();
        DEFS.values().removeIf(ContentRanks::unregistered);
        Summary.loaded("ranks", DEFS.size(), "mob rank(s)");
    }

    public static boolean stealing() {
        for (RankDef def : DEFS.values()) {
            if (def.steals) { return true; }
        }
        return false;
    }

    private static boolean unregistered(RankDef def) {
        boolean missing = false;
        List<String> items = new ArrayList<>(def.equipment.values());
        if (def.digs && !def.digItem.isEmpty()) { items.add(def.digItem); }
        for (String exclude : def.random.exclude) {
            if (exclude.indexOf(':') >= 0) { items.add(exclude); }
        }
        for (String item : items) {
            if (Registries.itemNamed(item) == null) {
                ContentLog.LOGGER.error("Rank {} names item '{}', which nothing registers, ignoring the rank", def.key, item);
                missing = true;
            }
        }
        for (String id : def.entities) {
            if (MobStats.unknownEntity(id)) {
                ContentLog.LOGGER.error("Rank {} names entity '{}', which is not an entity, ignoring the rank", def.key, id);
                missing = true;
            }
        }
        for (String potion : def.effects.keySet()) {
            if (Registries.find(ForgeRegistries.POTIONS, potion) == null) {
                ContentLog.LOGGER.error("Rank {} wants effect '{}', which nothing registers, ignoring the rank", def.key, potion);
                missing = true;
            }
        }
        if (def.digs) {
            DigRules rules = DigRules.compile(def.key, def.behavior);
            if (rules == null) { missing = true; }
            else { RULES.put(def.key.toString(), rules); }
        }
        if (RankBehavior.unusable(def)) { missing = true; }
        return missing;
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote || DEFS.isEmpty() || !(event.getEntity() instanceof EntityLiving)) { return; }
        EntityLiving mob = (EntityLiving) event.getEntity();
        NBTTagCompound data = mob.getEntityData();
        if (data.hasKey(RANK) || data.hasKey(LAYERS)) {
            arm(mob, applied(data));
            return;
        }
        List<RankDef> matches = new ArrayList<>();
        List<RankDef> layers = new ArrayList<>();
        for (RankDef each : DEFS.values()) {
            if (!rolls(each, mob)) { continue; }
            if (each.layer) { layers.add(each); }
            else { matches.add(each); }
        }
        RankDef def = WeightedPicks.pick(matches, rank -> rank.weight, mob.world.rand);
        if (def == null && layers.isEmpty()) { return; }
        boolean named = mob.hasCustomName();
        boolean geared = false;
        if (def != null) {
            data.setString(RANK, def.key.toString());
            RankBehavior.roll(mob, def);
            float steps = RankScaling.steps(mob, def.scaling);
            if (def.scaling != null) { data.setFloat(STEPS, steps); }
            impose(mob, def, steps, named);
            geared = givesGear(def);
            queue(mob, def);
        }
        if (!layers.isEmpty()) {
            NBTTagCompound held = new NBTTagCompound();
            for (RankDef layer : layers) {
                float steps = RankScaling.steps(mob, layer.scaling);
                held.setFloat(layer.key.toString(), steps);
                impose(mob, layer, steps, named);
                geared |= givesGear(layer);
                queue(mob, layer);
            }
            data.setTag(LAYERS, held);
        }
        if (geared) { data.setBoolean(GEAR_PENDING, true); }
        arm(mob, applied(data));
        if (ContentLog.LOGGER.debugEnabled()) { ContentLog.LOGGER.debug("Rank {} and {} layer(s) rolled for {} at {}", def == null ? "none" : def.key, layers.size(), EntityList.getKey(mob), mob.getPosition()); }
    }

    private static void queue(EntityLiving mob, RankDef def) {
        if (def.runs != RunSpec.empty()) { PENDING.add(new Pending(mob, def)); }
    }

    @SubscribeEvent public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || PENDING.isEmpty()) { return; }
        List<Pending> due = new ArrayList<>(PENDING);
        PENDING.clear();
        for (Pending each : due) {
            if (each.mob.isEntityAlive() && each.mob.isAddedToWorld() && each.mob.world instanceof WorldServer) { each.def.runs.runAs(each.mob, "Rank " + each.def.key, Collections.singletonMap("entity", each.mob)); }
        }
    }

    private static boolean rolls(RankDef def, EntityLiving mob) { return MobStats.targets(def.entities, mob) && !MobStats.targets(def.except, mob) && (def.dimensions.isEmpty() || CardPlace.inAny(def.dimensions, mob.world.provider.getDimension())) && (def.gate == SpawnGateDef.NONE || ContentSpawnGate.holds(def.gate, mob)); }

    private static void impose(EntityLiving mob, RankDef def, float steps, boolean named) {
        RankScalingDef scaling = RankScaling.of(def);
        float health = Math.max(0.1F, RankScaling.add(def.health, scaling.health, steps));
        MobStats.scale(mob, SharedMonsterAttributes.MAX_HEALTH, modifier(def, HEALTH, "health"), health, NAME);
        if (health != 1.0F) { mob.setHealth(mob.getHealth() * health); }
        MobStats.scale(mob, SharedMonsterAttributes.ATTACK_DAMAGE, modifier(def, DAMAGE, "damage"), Math.max(0.0F, RankScaling.add(def.damage, scaling.damage, steps)), NAME);
        for (Map.Entry<String, Float> entry : def.attributes.entrySet()) { MobStats.scale(mob, ATTRIBUTES.get(entry.getKey()), modifier(def, UUID.nameUUIDFromBytes((NAME + " " + entry.getKey()).getBytes(StandardCharsets.UTF_8)), "attribute " + entry.getKey()), entry.getValue(), NAME); }
        ContentEntityApply.effects(mob, def.effects, def.key);
        if (!named && !def.label.isEmpty()) { mob.setCustomNameTag(def.label.replace("%s", mob.getName())); }
    }

    private static UUID modifier(RankDef def, UUID primary, String stat) { return def.layer ? UUID.nameUUIDFromBytes(("rdplRankLayer|" + stat + "|" + def.key).getBytes(StandardCharsets.UTF_8)) : primary; }

    private static List<RankDef> applied(NBTTagCompound data) {
        List<RankDef> found = new ArrayList<>();
        RankDef primary = DEFS.get(data.getString(RANK));
        if (primary != null) { found.add(primary); }
        NBTTagCompound layers = data.getCompoundTag(LAYERS);
        for (RankDef def : DEFS.values()) {
            if (def.layer && layers.hasKey(def.key.toString())) { found.add(def); }
        }
        return found;
    }

    private static float stepsOf(NBTTagCompound data, RankDef def) { return def.layer ? data.getCompoundTag(LAYERS).getFloat(def.key.toString()) : data.getFloat(STEPS); }

    private static boolean givesGear(RankDef def) { return !def.equipment.isEmpty() || def.random != RankRandomDef.NONE || scalesGear(def.scaling) || !def.digItem.isEmpty() || !def.behavior.uses.isEmpty() || def.picksUpLoot != null; }

    private static boolean scalesGear(@Nullable RankScalingDef scaling) { return scaling != null && (scaling.armor > 0.0F || scaling.weapon > 0.0F || scaling.enchant > 0.0F); }

    private static void arm(EntityLiving mob, List<RankDef> defs) {
        boolean digs = false;
        boolean doors = false;
        boolean steals = false;
        for (RankDef def : defs) {
            if (def.digs && !digs) {
                digs = true;
                if (mob instanceof EntityCreature) { MobAbilities.dig((EntityCreature) mob, true, RULES.getOrDefault(def.key.toString(), DigRules.ANY)); }
                else if (ContentLog.LOGGER.debugEnabled()) { ContentLog.LOGGER.debug("Rank {} digs, but {} is not a walking creature, skipping it", def.key, EntityList.getKey(mob)); }
            }
            if (def.breaksDoors && !doors) {
                doors = true;
                EntityAIBase task = MobAbilities.breakDoor(mob);
                if (task != null) { mob.tasks.addTask(1, task); }
            }
            if (def.steals && !steals && mob instanceof EntityCreature) {
                steals = true;
                mob.tasks.addTask(5, new StealContainerGoal((EntityCreature) mob));
            }
            RankBehavior.arm(mob, def);
        }
    }

    @SubscribeEvent public static void onUpdate(LivingEvent.LivingUpdateEvent event) {
        if (!(event.getEntity() instanceof EntityLiving) || event.getEntity().world.isRemote) { return; }
        EntityLiving mob = (EntityLiving) event.getEntity();
        NBTTagCompound data = mob.getEntityData();
        if (!data.hasKey(GEAR_PENDING)) { return; }
        data.removeTag(GEAR_PENDING);
        List<RankDef> defs = applied(data);
        boolean digging = false;
        for (RankDef def : defs) { digging |= def.digs && !def.behavior.digOffhand; }
        for (RankDef def : defs) { gear(mob, def, stepsOf(data, def), digging); }
    }

    private static void gear(EntityLiving mob, RankDef def, float steps, boolean digging) {
        RankScalingDef scaling = RankScaling.of(def);
        RankRandomDef random = def.random;
        MobGear.fixed(mob, def.equipment, def.dropChance, "Mob rank " + def.key);
        if (def.digs && def.behavior.digOffhand) { MobAbilities.armPick(mob, def.digItem, def.dropChance, "Mob rank " + def.key, true); }
        RankBehavior.give(mob, def);
        MobGear.random(mob, RankScaling.chance(random.armor, scaling.armor, steps), RankScaling.chance(random.armorPiece, scaling.armor, steps), RankScaling.chance(random.weapon, scaling.weapon, steps), RankScaling.chance(random.offhand, scaling.weapon, steps), RankScaling.chance(random.enchant, scaling.enchant, steps), random, digging, def.dropChance);
        if (def.picksUpLoot != null) { mob.setCanPickUpLoot(def.picksUpLoot); }
        if (def.digs && !def.behavior.digOffhand) { MobAbilities.armPick(mob, def.digItem, def.dropChance, "Mob rank " + def.key, false); }
    }

    private static float lootOf(Entity entity) {
        if (!(entity instanceof EntityLiving) || entity instanceof AbstractChestHorse) { return 1.0F; }
        float loot = 1.0F;
        for (RankDef def : applied(entity.getEntityData())) { loot *= def.loot; }
        return loot;
    }

    @SubscribeEvent public static void onDeath(LivingDeathEvent event) {
        Entity entity = event.getEntity();
        if (lootOf(entity) == 1.0F) { return; }
        List<ItemStack> held = new ArrayList<>();
        for (EntityEquipmentSlot slot : EntityEquipmentSlot.values()) {
            ItemStack stack = ((EntityLiving) entity).getItemStackFromSlot(slot);
            if (!stack.isEmpty()) { held.add(stack.copy()); }
        }
        GEAR.put(entity, held);
    }

    @SubscribeEvent(priority = EventPriority.HIGH) public static void onDrops(LivingDropsEvent event) {
        Entity entity = event.getEntity();
        List<ItemStack> held = GEAR.remove(entity);
        float loot = lootOf(entity);
        if (loot == 1.0F) { return; }
        List<EntityItem> more = new ArrayList<>();
        for (EntityItem drop : event.getDrops()) {
            ItemStack stack = drop.getItem();
            if (stack.getMaxStackSize() <= 1 || held != null && carried(held, stack)) { continue; }
            float wanted = stack.getCount() * loot;
            int count = MathUtil.roundRandom(wanted, entity.world.rand);
            int most = stack.getMaxStackSize();
            ItemStack first = stack.copy();
            first.setCount(Math.min(count, most));
            drop.setItem(first);
            for (int left = count - most; left > 0; left -= most) {
                ItemStack rest = stack.copy();
                rest.setCount(Math.min(left, most));
                EntityItem item = new EntityItem(entity.world, drop.posX, drop.posY, drop.posZ, rest);
                item.motionX = drop.motionX;
                item.motionY = drop.motionY;
                item.motionZ = drop.motionZ;
                item.setDefaultPickupDelay();
                more.add(item);
            }
        }
        event.getDrops().addAll(more);
    }

    private static boolean carried(List<ItemStack> held, ItemStack stack) {
        for (Iterator<ItemStack> each = held.iterator(); each.hasNext(); ) {
            if (ItemStack.areItemStacksEqual(each.next(), stack)) {
                each.remove();
                return true;
            }
        }
        return false;
    }

    @SubscribeEvent public static void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase == TickEvent.Phase.END && event.world instanceof WorldServer && event.world.getTotalWorldTime() % RESTORE == 0) { BlockRestore.get((WorldServer) event.world).tick((WorldServer) event.world); }
    }

    private static final class Pending {
        private final EntityLiving mob;
        private final RankDef def;

        private Pending(EntityLiving mob, RankDef def) {
            this.mob = mob;
            this.def = def;
        }
    }
}
