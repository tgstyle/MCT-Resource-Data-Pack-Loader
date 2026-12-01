package mctmods.resourcedatapackloader.common.rules;

import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.ai.EnvironmentTarget;
import mctmods.resourcedatapackloader.common.entities.behavior.MobGear;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobSwitchDef;
import mctmods.resourcedatapackloader.common.util.entity.AiTasks;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Registries;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class ContentMobSwitch {
    private static final String ENTITIES_KEY = "entities";
    private static final String HEALTH_KEY = "health";
    private static final String DAMAGE_KEY = "damage";
    private static final String SPEED_KEY = "speed";
    private static final String EQUIPMENT_KEY = "equipment";
    private static final String EXCEPT_KEY = "except";
    private static final String FIRE_KEY = "fireImmune";
    private static final String EFFECTS_KEY = "effects";
    private static final String POOL_KEY = "effectPool";
    private static final String WEIGHT = "weight";
    private static final String VANISH_KEY = "vanish";
    private static final String TARGETS_KEY = "targets";
    private static final String POTION = "potion";
    private static final String AMPLIFIER = "amplifier";
    private static final List<String> KEYS = Arrays.asList(ENTITIES_KEY, EXCEPT_KEY, HEALTH_KEY, DAMAGE_KEY, SPEED_KEY, EQUIPMENT_KEY, FIRE_KEY, EFFECTS_KEY, POOL_KEY, VANISH_KEY, TARGETS_KEY);
    private static final List<String> SLOTS = Arrays.asList("mainhand", "offhand", "head", "chest", "legs", "feet");
    private static final String RECORD = "rdplMobSwitch";
    private static final String SET = "set";
    private static final String GEAR = "gear";
    private static final String ITEM = "item";
    private static final String CHANCE = "chance";
    private static final String NAME = "RDPL environment";
    private static final float VANILLA_CHANCE = 0.085F;
    private static final int TARGET_PRIORITY = 2;
    private static final int LASTING = Integer.MAX_VALUE / 2;
    private static final UUID HEALTH = UUID.fromString("6f1a3c52-9b0e-4d7a-8a41-2e5c0d9b7a11");
    private static final UUID DAMAGE = UUID.fromString("6f1a3c52-9b0e-4d7a-8a41-2e5c0d9b7a12");
    private static final UUID SPEED = UUID.fromString("6f1a3c52-9b0e-4d7a-8a41-2e5c0d9b7a13");
    private static boolean ready;
    private static boolean fireImmuneAny;

    private ContentMobSwitch() {}

    @Nullable public static List<MobSwitchDef> parse(String owner, String name, @Nullable JsonElement element) {
        if (element == null) { return null; }
        List<MobSwitchDef> found = new ArrayList<>();
        if (element.isJsonArray()) {
            int index = 0;
            for (JsonElement entry : element.getAsJsonArray()) {
                MobSwitchDef def = parseOne(owner, name + "#" + index, entry);
                if (def != null) { found.add(def); }
                index++;
            }
        }
        else {
            MobSwitchDef def = parseOne(owner, name, element);
            if (def != null) { found.add(def); }
        }
        return found.isEmpty() ? null : found;
    }

    @Nullable private static MobSwitchDef parseOne(String owner, String name, JsonElement element) {
        JsonObject json = Json.object(owner, "mobs", element, "an object, or a list of objects, of entities, except, health, damage, speed, equipment, fireImmune, effects, effectPool, vanish and targets keys");
        if (json == null) { return null; }
        List<String> entities = Collections.singletonList(MobStats.MONSTER);
        List<String> except = new ArrayList<>();
        boolean fireImmune = false;
        Map<String, Integer> effects = new LinkedHashMap<>();
        MobSwitchDef.Pool pool = MobSwitchDef.Pool.NONE;
        boolean vanish = false;
        List<String> targets = new ArrayList<>();
        float health = 1.0F;
        float damage = 1.0F;
        float speed = 1.0F;
        Map<EntityEquipmentSlot, MobSwitchDef.Gear> equipment = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            String key = entry.getKey();
            if (!KEYS.contains(key)) {
                ContentLog.LOGGER.error("{} gives mobs.{}, which is not a mobs key, ignoring it", owner, key);
                continue;
            }
            if (ENTITIES_KEY.equals(key)) {
                List<String> listed = MobStats.entities(owner, "mobs.entities", entry.getValue());
                if (listed != null) { entities = listed; }
            }
            else if (EXCEPT_KEY.equals(key)) {
                List<String> listed = MobStats.entities(owner, "mobs.except", entry.getValue());
                if (listed != null) { except = listed; }
            }
            else if (FIRE_KEY.equals(key)) { fireImmune = Json.flag(owner, "mobs.fireImmune", entry.getValue(), false); }
            else if (EQUIPMENT_KEY.equals(key)) { equip(owner, entry.getValue(), equipment); }
            else if (EFFECTS_KEY.equals(key)) { effects(owner, entry.getValue(), effects); }
            else if (POOL_KEY.equals(key)) { pool = pool(owner, entry.getValue()); }
            else if (VANISH_KEY.equals(key)) { vanish = Json.flag(owner, "mobs.vanish", entry.getValue(), false); }
            else if (TARGETS_KEY.equals(key)) {
                List<String> listed = MobStats.entities(owner, "mobs.targets", entry.getValue());
                if (listed != null) { targets = ids(owner, listed); }
            }
            else {
                Float value = Json.number(owner, "mobs." + key, entry.getValue(), false);
                if (value == null) { continue; }
                if (HEALTH_KEY.equals(key)) {
                    if (value > 0.0F) { health = value; }
                    else { ContentLog.LOGGER.error("{} gives mobs.health as {}, which is not above 0, ignoring it", owner, value); }
                }
                else if (DAMAGE_KEY.equals(key)) { damage = value; }
                else { speed = value; }
            }
        }
        return new MobSwitchDef(owner, name, entities, except, health, damage, speed, equipment, fireImmune, effects, pool, vanish, targets);
    }

    private static MobSwitchDef.Pool pool(String owner, JsonElement value) {
        JsonObject json = Json.object(owner, "mobs.effectPool", value, "an object of chance and effects keys");
        if (json == null) { return MobSwitchDef.Pool.NONE; }
        float chance = 1.0F;
        List<MobSwitchDef.Pick> picks = new ArrayList<>();
        for (Map.Entry<String, JsonElement> field : json.entrySet()) {
            if (CHANCE.equals(field.getKey())) {
                Float number = Json.within(owner, "mobs.effectPool.chance", field.getValue(), false, 0.0F, 1.0F);
                if (number != null) { chance = number; }
            }
            else if (EFFECTS_KEY.equals(field.getKey())) { picks(owner, field.getValue(), picks); }
            else { ContentLog.LOGGER.error("{} gives mobs.effectPool.{}, which is not an effectPool key, ignoring it", owner, field.getKey()); }
        }
        if (picks.isEmpty()) { ContentLog.LOGGER.error("{} gives mobs.effectPool without any effects, so it gives nothing", owner); }
        return picks.isEmpty() ? MobSwitchDef.Pool.NONE : new MobSwitchDef.Pool(chance, picks);
    }

    private static void picks(String owner, JsonElement value, List<MobSwitchDef.Pick> into) {
        if (!value.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives mobs.effectPool.effects that is not a list of objects of potion, amplifier and weight, ignoring it", owner);
            return;
        }
        for (JsonElement element : value.getAsJsonArray()) {
            JsonObject json = Json.object(owner, "mobs.effectPool.effects", element, "an object of potion, amplifier and weight keys");
            if (json == null) { continue; }
            String potion = null;
            int amplifier = 0;
            int weight = 1;
            for (Map.Entry<String, JsonElement> field : json.entrySet()) {
                if (POTION.equals(field.getKey())) { potion = Json.text(field.getValue()); }
                else if (AMPLIFIER.equals(field.getKey())) {
                    Float number = Json.within(owner, "mobs.effectPool.effects.amplifier", field.getValue(), true, 0.0F, 255.0F);
                    if (number != null) { amplifier = number.intValue(); }
                }
                else if (WEIGHT.equals(field.getKey())) {
                    Float number = Json.within(owner, "mobs.effectPool.effects.weight", field.getValue(), true, 1.0F, 10000.0F);
                    if (number != null) { weight = number.intValue(); }
                }
                else { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects.{}, which is not an effects key, ignoring it", owner, field.getKey()); }
            }
            if (potion == null || potion.trim().isEmpty()) { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects an entry without a potion id, ignoring it", owner); }
            else { into.add(new MobSwitchDef.Pick(Settings.lower(potion.trim()), amplifier, weight)); }
        }
    }

    private static void equip(String owner, JsonElement value, Map<EntityEquipmentSlot, MobSwitchDef.Gear> into) {
        JsonObject json = Json.object(owner, "mobs.equipment", value, "an object of slot to item");
        if (json == null) { return; }
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            String slot = entry.getKey();
            if (!SLOTS.contains(slot)) {
                ContentLog.LOGGER.error("{} gives mobs.equipment.{}, which is not one of mainhand, offhand, head, chest, legs or feet, ignoring it", owner, slot);
                continue;
            }
            EntityEquipmentSlot resolved = EntityEquipmentSlot.fromString(slot);
            JsonObject gear = entry.getValue().isJsonObject() ? entry.getValue().getAsJsonObject() : null;
            if (gear != null) {
                for (Map.Entry<String, JsonElement> field : gear.entrySet()) {
                    if (!ITEM.equals(field.getKey()) && !"dropChance".equals(field.getKey())) { ContentLog.LOGGER.error("{} gives mobs.equipment.{}.{}, which is not an equipment key, ignoring it", owner, slot, field.getKey()); }
                }
            }
            String item = gear == null || !gear.has(ITEM) ? null : Json.text(gear.get(ITEM));
            if (item == null) {
                ContentLog.LOGGER.error("{} gives mobs.equipment.{} without an item id, ignoring it", owner, slot);
                continue;
            }
            float chance = VANILLA_CHANCE;
            JsonElement given = gear.get("dropChance");
            if (given != null) {
                Float number = Json.number(owner, "mobs.equipment." + slot + ".dropChance", given, false);
                if (number == null) { continue; }
                if (number > 1.0F) {
                    ContentLog.LOGGER.error("{} gives mobs.equipment.{}.dropChance as {}, which is above 1, ignoring it", owner, slot, number);
                    continue;
                }
                chance = number;
            }
            into.put(resolved, new MobSwitchDef.Gear(Settings.lower(item), chance));
        }
    }

    private static void effects(String owner, JsonElement value, Map<String, Integer> into) {
        if (!value.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives mobs.effects that is not a list of objects of potion and amplifier, ignoring it", owner);
            return;
        }
        for (JsonElement element : value.getAsJsonArray()) {
            JsonObject json = Json.object(owner, "mobs.effects", element, "an object of potion and amplifier keys");
            if (json == null) { continue; }
            String potion = null;
            int amplifier = 0;
            for (Map.Entry<String, JsonElement> field : json.entrySet()) {
                if (POTION.equals(field.getKey())) { potion = Json.text(field.getValue()); }
                else if (AMPLIFIER.equals(field.getKey())) {
                    Float number = Json.within(owner, "mobs.effects.amplifier", field.getValue(), true, 0.0F, 255.0F);
                    if (number != null) { amplifier = number.intValue(); }
                }
                else { ContentLog.LOGGER.error("{} gives mobs.effects.{}, which is not an effects key, ignoring it", owner, field.getKey()); }
            }
            if (potion == null || potion.trim().isEmpty()) {
                ContentLog.LOGGER.error("{} gives mobs.effects an entry without a potion id, ignoring it", owner);
                continue;
            }
            into.put(Settings.lower(potion.trim()), amplifier);
        }
    }

    private static List<String> ids(String owner, List<String> found) {
        List<String> ids = new ArrayList<>();
        for (String id : found) {
            if (IdNames.isTag(id)) { ContentLog.LOGGER.error("{} gives mobs.targets the kind '{}', but targets takes entity ids only, ignoring it", owner, id); }
            else { ids.add(id); }
        }
        return ids;
    }

    @SubscribeEvent(priority = EventPriority.LOW) public static void onJoin(EntityJoinWorldEvent event) {
        if (ready && !event.getWorld().isRemote && event.getEntity() instanceof EntityLiving) { settle((EntityLiving) event.getEntity()); }
    }

    private static void settle(EntityLiving mob) {
        if (!mob.isEntityAlive()) { return; }
        MobSwitchDef def = ContentEnvironments.mobs(mob.world, mob.getPosition(), mob);
        String wanted = def != MobSwitchDef.NONE ? mob.world.provider.getDimension() + "/" + def.name : "";
        NBTTagCompound data = mob.getEntityData();
        NBTTagCompound record = data.getCompoundTag(RECORD);
        String held = record.getString(SET);
        if (held.equals(wanted)) {
            if (!wanted.isEmpty()) { aim(mob, def); }
            return;
        }
        if (!held.isEmpty()) {
            if (record.getBoolean(VANISH_KEY) && !mob.isNoDespawnRequired()) {
                mob.setDead();
                return;
            }
            strip(mob, data);
        }
        if (!wanted.isEmpty()) { apply(mob, data, def, wanted); }
    }

    private static void apply(EntityLiving mob, NBTTagCompound data, MobSwitchDef def, String wanted) {
        if (def.health != 1.0F) {
            MobStats.scale(mob, SharedMonsterAttributes.MAX_HEALTH, HEALTH, def.health, NAME);
            mob.setHealth(mob.getHealth() * def.health);
        }
        MobStats.scale(mob, SharedMonsterAttributes.ATTACK_DAMAGE, DAMAGE, def.damage, NAME);
        MobStats.scale(mob, SharedMonsterAttributes.MOVEMENT_SPEED, SPEED, def.speed, NAME);
        NBTTagCompound gear = new NBTTagCompound();
        for (Map.Entry<EntityEquipmentSlot, MobSwitchDef.Gear> entry : def.equipment.entrySet()) {
            Item item = Registries.itemNamed(entry.getValue().item);
            EntityEquipmentSlot slot = entry.getKey();
            if (item == null || !mob.getItemStackFromSlot(slot).isEmpty()) { continue; }
            NBTTagCompound held = new NBTTagCompound();
            held.setString(ITEM, entry.getValue().item);
            held.setFloat(CHANCE, MobGear.chances(mob, slot)[slot.getIndex()]);
            gear.setTag(slot.getName(), held);
            mob.setItemStackToSlot(slot, new ItemStack(item));
            MobGear.chances(mob, slot)[slot.getIndex()] = entry.getValue().chance;
        }
        NBTTagList effects = new NBTTagList();
        for (Map.Entry<String, Integer> entry : def.effects.entrySet()) { give(mob, effects, entry.getKey(), entry.getValue()); }
        MobSwitchDef.Pick picked = roll(mob, def.pool);
        if (picked != null) { give(mob, effects, picked.potion, picked.amplifier); }
        aim(mob, def);
        NBTTagCompound record = new NBTTagCompound();
        record.setTag(GEAR, gear);
        if (!effects.isEmpty()) { record.setTag(EFFECTS_KEY, effects); }
        if (def.vanish) { record.setBoolean(VANISH_KEY, true); }
        record.setString(SET, wanted);
        data.setTag(RECORD, record);
    }

    private static void give(EntityLiving mob, NBTTagList record, String id, int amplifier) {
        Potion potion = Registries.find(ForgeRegistries.POTIONS, id);
        if (potion == null || mob.isPotionActive(potion)) { return; }
        mob.addPotionEffect(new PotionEffect(potion, Integer.MAX_VALUE, amplifier, false, false));
        NBTTagCompound given = new NBTTagCompound();
        given.setString(POTION, id);
        given.setByte(AMPLIFIER, (byte) amplifier);
        record.appendTag(given);
    }

    @Nullable private static MobSwitchDef.Pick roll(EntityLiving mob, MobSwitchDef.Pool pool) {
        if (pool.picks.isEmpty() || mob.getRNG().nextFloat() >= pool.chance) { return null; }
        int at = mob.getRNG().nextInt(pool.total);
        for (MobSwitchDef.Pick pick : pool.picks) {
            at -= pick.weight;
            if (at < 0) { return pick; }
        }
        return null;
    }

    private static void strip(EntityLiving mob, NBTTagCompound data) {
        IAttributeInstance health = MobStats.attribute(mob, SharedMonsterAttributes.MAX_HEALTH);
        AttributeModifier held = health == null ? null : health.getModifier(HEALTH);
        float current = mob.getHealth();
        unscale(mob, SharedMonsterAttributes.MAX_HEALTH, HEALTH);
        unscale(mob, SharedMonsterAttributes.ATTACK_DAMAGE, DAMAGE);
        unscale(mob, SharedMonsterAttributes.MOVEMENT_SPEED, SPEED);
        if (held != null) { mob.setHealth((float) (current / (1.0D + held.getAmount()))); }
        NBTTagCompound gear = data.getCompoundTag(RECORD).getCompoundTag(GEAR);
        for (String name : gear.getKeySet()) {
            NBTTagCompound recorded = gear.getCompoundTag(name);
            Item item = Registries.itemNamed(recorded.getString(ITEM));
            EntityEquipmentSlot slot = EntityEquipmentSlot.fromString(name);
            if (item == null || mob.getItemStackFromSlot(slot).getItem() != item) { continue; }
            mob.setItemStackToSlot(slot, ItemStack.EMPTY);
            MobGear.chances(mob, slot)[slot.getIndex()] = recorded.getFloat(CHANCE);
        }
        NBTTagList effects = data.getCompoundTag(RECORD).getTagList(EFFECTS_KEY, Constants.NBT.TAG_COMPOUND);
        for (int index = 0; index < effects.tagCount(); index++) {
            NBTTagCompound given = effects.getCompoundTagAt(index);
            Potion potion = Registries.find(ForgeRegistries.POTIONS, given.getString(POTION));
            PotionEffect active = potion == null ? null : mob.getActivePotionEffect(potion);
            if (active != null && active.getDuration() > LASTING && (byte) active.getAmplifier() == given.getByte(AMPLIFIER)) { mob.removePotionEffect(potion); }
        }
        AiTasks.remove(mob.targetTasks, action -> action instanceof EnvironmentTarget);
        data.removeTag(RECORD);
    }

    private static void unscale(EntityLiving mob, IAttribute attribute, UUID id) {
        IAttributeInstance instance = MobStats.attribute(mob, attribute);
        if (instance != null) { instance.removeModifier(id); }
    }

    private static void aim(EntityLiving mob, MobSwitchDef def) {
        if (def.targets.isEmpty() || !(mob instanceof EntityCreature) || AiTasks.first(mob.targetTasks, EnvironmentTarget.class) != null) { return; }
        for (String id : def.targets) {
            Class<? extends EntityLivingBase> sought = MobStats.livingClass(id);
            if (sought != null) { mob.targetTasks.addTask(TARGET_PRIORITY, new EnvironmentTarget<>((EntityCreature) mob, sought)); }
        }
    }

    public static boolean covers(MobSwitchDef def, Entity mob) { return MobStats.targets(def.entities, mob) && !MobStats.targets(def.except, mob); }

    public static boolean fireImmune(Entity entity) {
        return fireImmuneAny && ready && !entity.world.isRemote && entity instanceof EntityLiving && ContentEnvironments.mobs(entity.world, entity.getPosition(), entity).fireImmune;
    }

    public static void settleAll(World world) {
        for (Object entity : new ArrayList<>(world.loadedEntityList)) {
            if (entity instanceof EntityLiving) { settle((EntityLiving) entity); }
        }
    }

    public static void serverStarted(MinecraftServer server) {
        fireImmuneAny = false;
        for (MobSwitchDef def : ContentEnvironments.allMobs()) {
            for (String id : def.except) {
                if (MobStats.unknownEntity(id)) { ContentLog.LOGGER.error("{} gives mobs.except for '{}', which is not an entity, so it excludes nothing", def.owner, id); }
            }
            if (def.fireImmune) { fireImmuneAny = true; }
            for (String potion : def.effects.keySet()) {
                if (Registries.find(ForgeRegistries.POTIONS, potion) == null) { ContentLog.LOGGER.error("{} gives mobs.effects for '{}', which nothing registers, so it gives nothing", def.owner, potion); }
            }
            for (MobSwitchDef.Pick pick : def.pool.picks) {
                if (Registries.find(ForgeRegistries.POTIONS, pick.potion) == null) { ContentLog.LOGGER.error("{} gives mobs.effectPool for '{}', which nothing registers, so it gives nothing", def.owner, pick.potion); }
            }
            for (String id : def.targets) {
                if (MobStats.livingClass(id) == null) { ContentLog.LOGGER.error("{} gives mobs.targets for '{}', which is not a living entity, so it targets nothing", def.owner, id); }
            }
            for (String id : def.entities) {
                if (MobStats.unknownEntity(id)) { ContentLog.LOGGER.error("{} gives mobs.entities for '{}', which is not an entity, so it changes nothing", def.owner, id); }
            }
            for (MobSwitchDef.Gear gear : def.equipment.values()) {
                if (Registries.itemNamed(gear.item) == null) { ContentLog.LOGGER.error("{} gives mobs.equipment for '{}', which is not an item, so it gives nothing", def.owner, gear.item); }
            }
        }
        ready = true;
        for (WorldServer world : server.worlds) { settleAll(world); }
    }

    public static void serverStopped() { ready = false; fireImmuneAny = false; }
}
