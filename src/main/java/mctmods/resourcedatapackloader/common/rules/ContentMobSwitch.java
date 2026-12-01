package mctmods.resourcedatapackloader.common.rules;

import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.ai.EnvironmentTarget;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobSwitchDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.Goals;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.registries.ForgeRegistries;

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
    private static final int TARGET_PRIORITY = 2;
    private static final int LASTING = Integer.MAX_VALUE / 2;
    private static final float MAX_AMPLIFIER = 255.0F;
    private static final int MAX_WEIGHT = 10000;
    private static final List<String> KEYS = List.of(ENTITIES_KEY, EXCEPT_KEY, HEALTH_KEY, DAMAGE_KEY, SPEED_KEY, EQUIPMENT_KEY, FIRE_KEY, EFFECTS_KEY, POOL_KEY, VANISH_KEY, TARGETS_KEY);
    private static final List<String> SLOTS = List.of("mainhand", "offhand", "head", "chest", "legs", "feet");
    private static final String ITEM = "item";
    private static final String DROP_CHANCE = "dropChance";
    private static final String RECORD = "rdplMobSwitch";
    private static final String SET = "set";
    private static final String GEAR = "gear";
    private static final String CHANCE = "chance";
    private static final float VANILLA_DROP = 0.085F;
    private static final String NAME = "RDPL environment";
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
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives mobs that is not an object, or a list of objects, ignoring it", owner);
            return null;
        }
        List<String> entities = List.of(MobStats.MONSTER);
        List<String> except = List.of();
        boolean fireImmune = false;
        Map<String, Integer> effects = new LinkedHashMap<>();
        MobSwitchDef.Pool pool = MobSwitchDef.Pool.NONE;
        boolean vanish = false;
        List<String> targets = List.of();
        float health = 1.0F;
        float damage = 1.0F;
        float speed = 1.0F;
        Map<String, MobSwitchDef.Gear> equipment = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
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
            else if (FIRE_KEY.equals(key)) { fireImmune = flag(owner, "mobs.fireImmune", entry.getValue()); }
            else if (EQUIPMENT_KEY.equals(key)) { equipment(owner, entry.getValue(), equipment); }
            else if (EFFECTS_KEY.equals(key)) { effects(owner, entry.getValue(), effects); }
            else if (POOL_KEY.equals(key)) { pool = pool(owner, entry.getValue()); }
            else if (VANISH_KEY.equals(key)) { vanish = flag(owner, "mobs.vanish", entry.getValue()); }
            else if (TARGETS_KEY.equals(key)) {
                List<String> listed = MobStats.entities(owner, "mobs.targets", entry.getValue());
                if (listed != null) { targets = ids(owner, listed); }
            }
            else {
                float amount = ContentSpawnSwitch.amount(owner, "mobs." + key, entry.getValue());
                if (amount == 0.0F && HEALTH_KEY.equals(key)) { ContentLog.LOGGER.error("{} gives mobs.health as 0, which is not above 0, ignoring it", owner); }
                else if (amount >= 0.0F) {
                    if (HEALTH_KEY.equals(key)) { health = amount; }
                    else if (DAMAGE_KEY.equals(key)) { damage = amount; }
                    else { speed = amount; }
                }
            }
        }
        return new MobSwitchDef(owner, name, List.copyOf(entities), List.copyOf(except), health, damage, speed, equipment, fireImmune, effects, pool, vanish, List.copyOf(targets));
    }

    private static MobSwitchDef.Pool pool(String owner, JsonElement value) {
        if (!value.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives mobs.effectPool that is not an object of chance and effects keys, ignoring it", owner);
            return MobSwitchDef.Pool.NONE;
        }
        float chance = 1.0F;
        List<MobSwitchDef.Pick> picks = new ArrayList<>();
        for (Map.Entry<String, JsonElement> field : value.getAsJsonObject().entrySet()) {
            if (CHANCE.equals(field.getKey())) {
                float number = ContentSpawnSwitch.amount(owner, "mobs.effectPool.chance", field.getValue());
                if (number > 1.0F) { ContentLog.LOGGER.error("{} gives mobs.effectPool.chance as {}, which is above 1, ignoring it", owner, number); }
                else if (number >= 0.0F) { chance = number; }
            }
            else if (EFFECTS_KEY.equals(field.getKey())) { picks(owner, field.getValue(), picks); }
            else { ContentLog.LOGGER.error("{} gives mobs.effectPool.{}, which is not an effectPool key, ignoring it", owner, field.getKey()); }
        }
        if (picks.isEmpty()) { ContentLog.LOGGER.error("{} gives mobs.effectPool without any effects, so it gives nothing", owner); }
        return picks.isEmpty() ? MobSwitchDef.Pool.NONE : new MobSwitchDef.Pool(chance, List.copyOf(picks));
    }

    private static void picks(String owner, JsonElement value, List<MobSwitchDef.Pick> into) {
        if (!value.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives mobs.effectPool.effects that is not a list of objects of potion, amplifier and weight, ignoring it", owner);
            return;
        }
        for (JsonElement element : value.getAsJsonArray()) {
            if (!element.isJsonObject()) {
                ContentLog.LOGGER.error("{} gives mobs.effectPool.effects an entry that is not an object of potion, amplifier and weight keys, ignoring it", owner);
                continue;
            }
            String potion = null;
            int amplifier = 0;
            int weight = 1;
            for (Map.Entry<String, JsonElement> field : element.getAsJsonObject().entrySet()) {
                if (POTION.equals(field.getKey())) { potion = Json.isString(field.getValue()) ? field.getValue().getAsString() : null; }
                else if (AMPLIFIER.equals(field.getKey())) {
                    Integer number = Json.whole(field.getValue(), 0, (int) MAX_AMPLIFIER);
                    if (number == null) { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects.amplifier that is not a whole number of 0 to 255, ignoring it", owner); }
                    else { amplifier = number; }
                }
                else if (WEIGHT.equals(field.getKey())) {
                    Integer number = Json.whole(field.getValue(), 1, MAX_WEIGHT);
                    if (number == null) { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects.weight that is not a whole number of 1 to {}, ignoring it", owner, MAX_WEIGHT); }
                    else { weight = number; }
                }
                else { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects.{}, which is not an effects key, ignoring it", owner, field.getKey()); }
            }
            if (potion == null || potion.isBlank()) { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects an entry without a potion id, ignoring it", owner); }
            else { into.add(new MobSwitchDef.Pick(Settings.lower(potion.trim()), amplifier, weight)); }
        }
    }

    private static boolean flag(String owner, String where, JsonElement value) {
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isBoolean()) { return value.getAsBoolean(); }
        ContentLog.LOGGER.error("{} gives {} that is not true or false, ignoring it", owner, where);
        return false;
    }

    private static void effects(String owner, JsonElement value, Map<String, Integer> into) {
        if (!value.isJsonArray()) {
            ContentLog.LOGGER.error("{} gives mobs.effects that is not a list of objects of potion and amplifier, ignoring it", owner);
            return;
        }
        for (JsonElement element : value.getAsJsonArray()) {
            if (!element.isJsonObject()) {
                ContentLog.LOGGER.error("{} gives mobs.effects an entry that is not an object of potion and amplifier keys, ignoring it", owner);
                continue;
            }
            String potion = null;
            int amplifier = 0;
            for (Map.Entry<String, JsonElement> field : element.getAsJsonObject().entrySet()) {
                if (POTION.equals(field.getKey())) { potion = Json.isString(field.getValue()) ? field.getValue().getAsString() : null; }
                else if (AMPLIFIER.equals(field.getKey())) {
                    float number = ContentSpawnSwitch.amount(owner, "mobs.effects.amplifier", field.getValue());
                    if (number > MAX_AMPLIFIER) { ContentLog.LOGGER.error("{} gives mobs.effects.amplifier as {}, which is above 255, ignoring it", owner, number); }
                    else if (number >= 0.0F) { amplifier = (int) number; }
                }
                else { ContentLog.LOGGER.error("{} gives mobs.effects.{}, which is not an effects key, ignoring it", owner, field.getKey()); }
            }
            if (potion == null || potion.isBlank()) {
                ContentLog.LOGGER.error("{} gives mobs.effects an entry without a potion id, ignoring it", owner);
                continue;
            }
            into.put(Settings.lower(potion.trim()), amplifier);
        }
    }

    private static List<String> ids(String owner, List<String> found) {
        List<String> ids = new ArrayList<>();
        for (String id : found) {
            if (id.startsWith("#")) { ContentLog.LOGGER.error("{} gives mobs.targets the kind '{}', but targets takes entity ids only, ignoring it", owner, id); }
            else { ids.add(id); }
        }
        return ids;
    }

    private static void equipment(String owner, JsonElement element, Map<String, MobSwitchDef.Gear> into) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives mobs.equipment that is not an object of slots, ignoring it", owner);
            return;
        }
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            String slot = entry.getKey();
            String where = "mobs.equipment." + entry.getKey();
            if (!SLOTS.contains(slot)) {
                ContentLog.LOGGER.error("{} gives {}, which is not a slot, ignoring it", owner, where);
                continue;
            }
            if (!entry.getValue().isJsonObject()) {
                ContentLog.LOGGER.error("{} gives {} that is not an object, ignoring it", owner, where);
                continue;
            }
            MobSwitchDef.Gear gear = gear(owner, where, entry.getValue().getAsJsonObject());
            if (gear != null) { into.put(slot, gear); }
        }
    }

    @Nullable private static MobSwitchDef.Gear gear(String owner, String where, JsonObject json) {
        String item = null;
        float chance = VANILLA_DROP;
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            if (ITEM.equals(entry.getKey())) {
                JsonElement value = entry.getValue();
                String id = Json.isString(value) ? Settings.lower(value.getAsString()) : "";
                if (id.isEmpty()) { ContentLog.LOGGER.error("{} gives {}.item that is not an item id, ignoring it", owner, where); }
                else { item = id.indexOf(':') < 0 ? "minecraft:" + id : id; }
            }
            else if (DROP_CHANCE.equals(entry.getKey())) {
                float amount = ContentSpawnSwitch.amount(owner, where + "." + DROP_CHANCE, entry.getValue());
                if (amount > 1.0F) {
                    ContentLog.LOGGER.error("{} gives {}.{} as {}, which is above 1, ignoring it", owner, where, DROP_CHANCE, amount);
                    return null;
                }
                else if (amount >= 0.0F) { chance = amount; }
                else { return null; }
            }
            else { ContentLog.LOGGER.error("{} gives {}.{}, which is not an equipment key, ignoring it", owner, where, entry.getKey()); }
        }
        if (item == null) {
            ContentLog.LOGGER.error("{} gives {} with no item, ignoring it", owner, where);
            return null;
        }
        return new MobSwitchDef.Gear(item, chance);
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (ready && event.getLevel() instanceof ServerLevel level && event.getEntity() instanceof Mob mob) { settle(mob, level); }
    }

    private static void settle(Mob mob, ServerLevel level) {
        if (!mob.isAlive()) { return; }
        MobSwitchDef def = ContentEnvironments.mobs(level, mob.blockPosition(), mob);
        String wanted = def != MobSwitchDef.NONE ? level.dimension().location() + "/" + def.name() : "";
        CompoundTag record = mob.getPersistentData().getCompound(RECORD);
        String held = record.getString(SET);
        if (held.equals(wanted)) {
            if (!wanted.isEmpty()) { aim(mob, def); }
            return;
        }
        if (!held.isEmpty()) {
            if (record.getBoolean(VANISH_KEY) && !mob.isPersistenceRequired()) {
                mob.discard();
                return;
            }
            strip(mob, record);
        }
        if (!wanted.isEmpty()) { apply(mob, def, wanted); }
    }

    private static void apply(Mob mob, MobSwitchDef def, String wanted) {
        CompoundTag record = new CompoundTag();
        record.putString(SET, wanted);
        if (MobStats.scale(mob, Attributes.MAX_HEALTH, HEALTH, def.health(), NAME)) { mob.setHealth(mob.getHealth() * def.health()); }
        MobStats.scale(mob, Attributes.ATTACK_DAMAGE, DAMAGE, def.damage(), NAME);
        MobStats.scale(mob, Attributes.MOVEMENT_SPEED, SPEED, def.speed(), NAME);
        CompoundTag gear = new CompoundTag();
        for (Map.Entry<String, MobSwitchDef.Gear> entry : def.equipment().entrySet()) {
            EquipmentSlot slot = Enums.byName(EquipmentSlot.class, entry.getKey());
            Item item = ContentStacks.item(ResourceLocation.tryParse(entry.getValue().item()));
            if (slot == null || item == null || !mob.getItemBySlot(slot).isEmpty()) { continue; }
            CompoundTag given = new CompoundTag();
            given.putString(ITEM, entry.getValue().item());
            given.putFloat(CHANCE, mob.getEquipmentDropChance(slot));
            gear.put(entry.getKey(), given);
            mob.setItemSlot(slot, new ItemStack(item));
            mob.setDropChance(slot, entry.getValue().chance());
        }
        ListTag effects = new ListTag();
        for (Map.Entry<String, Integer> entry : def.effects().entrySet()) { give(mob, effects, entry.getKey(), entry.getValue()); }
        MobSwitchDef.Pick picked = roll(mob, def.pool());
        if (picked != null) { give(mob, effects, picked.potion(), picked.amplifier()); }
        aim(mob, def);
        record.put(GEAR, gear);
        if (!effects.isEmpty()) { record.put(EFFECTS_KEY, effects); }
        if (def.vanish()) { record.putBoolean(VANISH_KEY, true); }
        mob.getPersistentData().put(RECORD, record);
    }

    private static void give(Mob mob, ListTag record, String id, int amplifier) {
        MobEffect effect = Registered.find(ForgeRegistries.MOB_EFFECTS, ResourceLocation.tryParse(id));
        if (effect == null || mob.hasEffect(effect)) { return; }
        mob.addEffect(new MobEffectInstance(effect, Integer.MAX_VALUE, amplifier, false, false));
        CompoundTag given = new CompoundTag();
        given.putString(POTION, id);
        given.putByte(AMPLIFIER, (byte) amplifier);
        record.add(given);
    }

    @Nullable private static MobSwitchDef.Pick roll(Mob mob, MobSwitchDef.Pool pool) {
        if (pool.picks().isEmpty() || mob.getRandom().nextFloat() >= pool.chance()) { return null; }
        int at = mob.getRandom().nextInt(pool.total());
        for (MobSwitchDef.Pick pick : pool.picks()) {
            at -= pick.weight();
            if (at < 0) { return pick; }
        }
        return null;
    }

    private static void strip(Mob mob, CompoundTag record) {
        AttributeInstance health = mob.getAttribute(Attributes.MAX_HEALTH);
        AttributeModifier scaled = health == null ? null : health.getModifier(HEALTH);
        float before = mob.getHealth();
        if (health != null) { health.removeModifier(HEALTH); }
        AttributeInstance damage = mob.getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage != null) { damage.removeModifier(DAMAGE); }
        AttributeInstance speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) { speed.removeModifier(SPEED); }
        if (scaled != null) { mob.setHealth((float) (before / (1.0D + scaled.getAmount()))); }
        CompoundTag gear = record.getCompound(GEAR);
        for (String key : gear.getAllKeys()) {
            CompoundTag given = gear.getCompound(key);
            EquipmentSlot slot = Enums.byName(EquipmentSlot.class, key);
            Item item = ContentStacks.item(ResourceLocation.tryParse(given.getString(ITEM)));
            if (slot == null || item == null || !mob.getItemBySlot(slot).is(item)) { continue; }
            mob.setItemSlot(slot, ItemStack.EMPTY);
            mob.setDropChance(slot, given.getFloat(CHANCE));
        }
        ListTag effects = record.getList(EFFECTS_KEY, Tag.TAG_COMPOUND);
        for (int index = 0; index < effects.size(); index++) {
            CompoundTag given = effects.getCompound(index);
            MobEffect effect = Registered.find(ForgeRegistries.MOB_EFFECTS, ResourceLocation.tryParse(given.getString(POTION)));
            MobEffectInstance active = effect == null ? null : mob.getEffect(effect);
            if (active != null && active.getDuration() > LASTING && (byte) active.getAmplifier() == given.getByte(AMPLIFIER)) { mob.removeEffect(effect); }
        }
        Goals.remove(mob.targetSelector, goal -> goal instanceof EnvironmentTarget);
        mob.getPersistentData().remove(RECORD);
    }

    private static void aim(Mob mob, MobSwitchDef def) {
        if (def.targets().isEmpty() || !(mob instanceof PathfinderMob creature) || Goals.first(mob.targetSelector, EnvironmentTarget.class) != null) { return; }
        for (String id : def.targets()) {
            Class<? extends LivingEntity> sought = MobStats.livingClass(id);
            if (sought != null) { mob.targetSelector.addGoal(TARGET_PRIORITY, new EnvironmentTarget<>(creature, sought)); }
        }
    }

    public static boolean covers(MobSwitchDef def, Entity mob) { return MobStats.targets(def.entities(), mob) && !MobStats.targets(def.except(), mob); }

    public static boolean fireImmune(Entity entity) {
        return fireImmuneAny && ready && entity instanceof Mob && entity.level() instanceof ServerLevel level && ContentEnvironments.mobs(level, entity.blockPosition(), entity).fireImmune();
    }

    public static void settleAll(ServerLevel level) {
        if (!ready) { return; }
        List<Entity> loaded = new ArrayList<>();
        for (Entity entity : level.getAllEntities()) { loaded.add(entity); }
        for (Entity entity : loaded) {
            if (entity instanceof Mob mob) { settle(mob, level); }
        }
    }

    public static void start(MinecraftServer server, Collection<MobSwitchDef> defs) {
        fireImmuneAny = false;
        for (MobSwitchDef def : defs) {
            for (String id : def.entities()) {
                if (unknownEntity(server, id)) { ContentLog.LOGGER.error("{} gives mobs.entities for '{}', which is not an entity id, so it does nothing", def.owner(), id); }
            }
            for (String id : def.except()) {
                if (unknownEntity(server, id)) { ContentLog.LOGGER.error("{} gives mobs.except for '{}', which is not an entity id, so it excludes nothing", def.owner(), id); }
            }
            if (def.fireImmune()) { fireImmuneAny = true; }
            for (String potion : def.effects().keySet()) {
                ResourceLocation effect = ResourceLocation.tryParse(potion);
                if (effect == null || !ForgeRegistries.MOB_EFFECTS.containsKey(effect)) { ContentLog.LOGGER.error("{} gives mobs.effects for '{}', which nothing registers, so it gives nothing", def.owner(), potion); }
            }
            for (MobSwitchDef.Pick pick : def.pool().picks()) {
                ResourceLocation effect = ResourceLocation.tryParse(pick.potion());
                if (effect == null || !ForgeRegistries.MOB_EFFECTS.containsKey(effect)) { ContentLog.LOGGER.error("{} gives mobs.effectPool for '{}', which nothing registers, so it gives nothing", def.owner(), pick.potion()); }
            }
            for (String id : def.targets()) {
                if (MobStats.livingClass(id) == null) { ContentLog.LOGGER.error("{} gives mobs.targets for '{}', which is not a living entity, so it targets nothing", def.owner(), id); }
            }
            for (MobSwitchDef.Gear gear : def.equipment().values()) {
                if (ContentStacks.item(ResourceLocation.tryParse(gear.item())) == null) { ContentLog.LOGGER.error("{} gives mobs.equipment for '{}', which is not an item id, so it does nothing", def.owner(), gear.item()); }
            }
        }
        ready = true;
        for (ServerLevel level : server.getAllLevels()) { settleAll(level); }
    }

    private static boolean unknownEntity(MinecraftServer server, String id) {
        if (id.startsWith("#")) { return false; }
        ResourceLocation entity = ResourceLocation.tryParse(id);
        return entity == null || !server.registryAccess().registryOrThrow(Registries.ENTITY_TYPE).containsKey(entity);
    }

    public static void forget() {
        ready = false;
        fireImmuneAny = false;
    }
}
