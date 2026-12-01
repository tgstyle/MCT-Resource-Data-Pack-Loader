package mctmods.resourcedatapackloader.common.rules;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.entities.ai.EnvironmentTarget;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobSwitchDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.entity.Goals;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.Identifier;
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
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;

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
    private static final double MAX_AMPLIFIER = 255.0D;
    private static final List<String> KEYS = List.of(ENTITIES_KEY, EXCEPT_KEY, HEALTH_KEY, DAMAGE_KEY, SPEED_KEY, EQUIPMENT_KEY, FIRE_KEY, EFFECTS_KEY, POOL_KEY, VANISH_KEY, TARGETS_KEY);
    private static final List<String> SLOTS = List.of("mainhand", "offhand", "head", "chest", "legs", "feet");
    private static final String RECORD = "rdplMobSwitch";
    private static final String SET = "set";
    private static final String GEAR = "gear";
    private static final String ITEM = "item";
    private static final String CHANCE = "chance";
    private static final float VANILLA_CHANCE = 0.085F;
    private static final Identifier HEALTH = ResourceDataPackLoader.id("environment_health");
    private static final Identifier DAMAGE = ResourceDataPackLoader.id("environment_damage");
    private static final Identifier SPEED = ResourceDataPackLoader.id("environment_speed");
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
        MobSwitchDef def = new MobSwitchDef(owner, name);
        boolean named = false;
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            if (!KEYS.contains(key)) {
                ContentLog.LOGGER.error("{} gives mobs.{}, which is not a mobs key, ignoring it", owner, key);
                continue;
            }
            switch (key) {
                case ENTITIES_KEY -> named = MobStats.entities(owner, "mobs.entities", value, def.ids, def.kinds);
                case EXCEPT_KEY -> MobStats.entities(owner, "mobs.except", value, def.exceptIds, def.exceptKinds);
                case EQUIPMENT_KEY -> equipment(owner, def, value);
                case FIRE_KEY -> def.fireImmune = flag(owner, "mobs.fireImmune", value);
                case EFFECTS_KEY -> effects(owner, value, def.effects);
                case POOL_KEY -> def.pool = pool(owner, value);
                case VANISH_KEY -> def.vanish = flag(owner, "mobs.vanish", value);
                case TARGETS_KEY -> targets(owner, value, def.targets);
                case HEALTH_KEY -> {
                    Double number = ContentSpawnSwitch.number(value);
                    if (number == null || number <= 0.0D) { ContentLog.LOGGER.error("{} gives mobs.health that is not a number above 0, ignoring it", owner); }
                    else { def.health = number.floatValue(); }
                }
                case DAMAGE_KEY -> {
                    Double number = ContentSpawnSwitch.number(value);
                    if (number == null || number < 0.0D) { ContentLog.LOGGER.error("{} gives mobs.damage that is not a number of 0 or more, ignoring it", owner); }
                    else { def.damage = number.floatValue(); }
                }
                default -> {
                    Double number = ContentSpawnSwitch.number(value);
                    if (number == null || number < 0.0D) { ContentLog.LOGGER.error("{} gives mobs.speed that is not a number of 0 or more, ignoring it", owner); }
                    else { def.speed = number.floatValue(); }
                }
            }
        }
        if (!named) { def.kinds.add(MobStats.MONSTER); }
        return def;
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
                JsonElement given = field.getValue();
                if (POTION.equals(field.getKey())) { potion = given.isJsonPrimitive() && given.getAsJsonPrimitive().isString() ? given.getAsString() : null; }
                else if (AMPLIFIER.equals(field.getKey())) {
                    Double number = ContentSpawnSwitch.number(given);
                    if (number == null || number < 0.0D) { ContentLog.LOGGER.error("{} gives mobs.effects.amplifier that is not a number of 0 or more, ignoring it", owner); }
                    else if (number > MAX_AMPLIFIER) { ContentLog.LOGGER.error("{} gives mobs.effects.amplifier as {}, which is above 255, ignoring it", owner, number); }
                    else { amplifier = number.intValue(); }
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
                switch (field.getKey()) {
                    case POTION -> potion = Json.text(field.getValue());
                    case AMPLIFIER -> {
                        Float number = Json.within(owner, "mobs.effectPool.effects.amplifier", field.getValue(), true, 0.0F, 255.0F);
                        if (number != null) { amplifier = number.intValue(); }
                    }
                    case WEIGHT -> {
                        Float number = Json.within(owner, "mobs.effectPool.effects.weight", field.getValue(), true, 1.0F, 10000.0F);
                        if (number != null) { weight = number.intValue(); }
                    }
                    default -> ContentLog.LOGGER.error("{} gives mobs.effectPool.effects.{}, which is not an effects key, ignoring it", owner, field.getKey());
                }
            }
            if (potion == null || potion.isBlank()) { ContentLog.LOGGER.error("{} gives mobs.effectPool.effects an entry without a potion id, ignoring it", owner); }
            else { into.add(new MobSwitchDef.Pick(Settings.lower(potion.trim()), amplifier, weight)); }
        }
    }

    private static void targets(String owner, JsonElement value, Collection<String> into) {
        List<String> listed = MobStats.entities(owner, "mobs.targets", value);
        if (listed == null) { return; }
        for (String id : listed) {
            if (id.startsWith("#")) { ContentLog.LOGGER.error("{} gives mobs.targets the kind '{}', but targets takes entity ids only, ignoring it", owner, id); }
            else { into.add(id); }
        }
    }

    private static void equipment(String owner, MobSwitchDef def, JsonElement element) {
        if (!element.isJsonObject()) {
            ContentLog.LOGGER.error("{} gives mobs.equipment that is not an object of slot to item, ignoring it", owner);
            return;
        }
        for (Map.Entry<String, JsonElement> entry : element.getAsJsonObject().entrySet()) {
            String slot = entry.getKey();
            EquipmentSlot found = SLOTS.contains(slot) ? Enums.byName(EquipmentSlot.class, slot) : null;
            if (found == null) {
                ContentLog.LOGGER.error("{} gives mobs.equipment.{}, which is not one of mainhand, offhand, head, chest, legs or feet, ignoring it", owner, entry.getKey());
                continue;
            }
            if (!entry.getValue().isJsonObject()) {
                ContentLog.LOGGER.error("{} gives mobs.equipment.{} that is not an object with an item, ignoring it", owner, slot);
                continue;
            }
            JsonObject gear = entry.getValue().getAsJsonObject();
            for (String key : gear.keySet()) {
                if (!ITEM.equals(key) && !"dropChance".equals(key)) { ContentLog.LOGGER.error("{} gives mobs.equipment.{}.{}, which is not an equipment key, ignoring it", owner, slot, key); }
            }
            JsonElement item = gear.get(ITEM);
            Identifier id = item == null || !item.isJsonPrimitive() ? null : Identifier.tryParse(Settings.lower(item.getAsString()));
            if (id == null) {
                ContentLog.LOGGER.error("{} gives mobs.equipment.{} without an item id, ignoring it", owner, slot);
                continue;
            }
            float chance = VANILLA_CHANCE;
            if (gear.has("dropChance")) {
                Double number = ContentSpawnSwitch.number(gear.get("dropChance"));
                if (number == null || number < 0.0D || number > 1.0D) {
                    ContentLog.LOGGER.error("{} gives mobs.equipment.{}.dropChance that is not a number from 0 to 1, ignoring it", owner, slot);
                    continue;
                }
                chance = number.floatValue();
            }
            def.equipment.put(found, new MobSwitchDef.Gear(id, chance));
        }
    }

    public static void onJoin(EntityJoinLevelEvent event) {
        if (ready && event.getLevel() instanceof ServerLevel level && event.getEntity() instanceof Mob mob) { settle(mob, level); }
    }

    private static void settle(Mob mob, ServerLevel level) {
        if (!mob.isAlive()) { return; }
        MobSwitchDef def = ContentEnvironments.mobs(level, mob.blockPosition(), mob);
        String wanted = def != MobSwitchDef.NONE ? level.dimension().identifier() + "/" + def.name : "";
        CompoundTag record = mob.getPersistentData().getCompoundOrEmpty(RECORD);
        String held = record.getStringOr(SET, "");
        if (held.equals(wanted)) {
            if (!wanted.isEmpty()) { aim(mob, def); }
            return;
        }
        if (!held.isEmpty()) {
            if (record.getBooleanOr(VANISH_KEY, false) && !mob.isPersistenceRequired()) {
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
        if (MobStats.scale(mob, Attributes.MAX_HEALTH, HEALTH, def.health)) { mob.setHealth(mob.getHealth() * def.health); }
        MobStats.scale(mob, Attributes.ATTACK_DAMAGE, DAMAGE, def.damage);
        MobStats.scale(mob, Attributes.MOVEMENT_SPEED, SPEED, def.speed);
        CompoundTag gear = new CompoundTag();
        for (Map.Entry<EquipmentSlot, MobSwitchDef.Gear> entry : def.equipment.entrySet()) {
            EquipmentSlot slot = entry.getKey();
            Item item = ContentStacks.item(entry.getValue().item());
            if (item == null || !mob.getItemBySlot(slot).isEmpty()) { continue; }
            CompoundTag given = new CompoundTag();
            given.putString(ITEM, entry.getValue().item().toString());
            given.putFloat(CHANCE, mob.getDropChances().byEquipment(slot));
            gear.put(slot.getName(), given);
            mob.setItemSlot(slot, new ItemStack(item));
            mob.setDropChance(slot, entry.getValue().chance());
        }
        ListTag effects = new ListTag();
        for (Map.Entry<String, Integer> entry : def.effects.entrySet()) { give(mob, effects, entry.getKey(), entry.getValue()); }
        MobSwitchDef.Pick picked = roll(mob, def.pool);
        if (picked != null) { give(mob, effects, picked.potion(), picked.amplifier()); }
        aim(mob, def);
        record.put(GEAR, gear);
        if (!effects.isEmpty()) { record.put(EFFECTS_KEY, effects); }
        if (def.vanish) { record.putBoolean(VANISH_KEY, true); }
        mob.getPersistentData().put(RECORD, record);
    }

    private static void give(Mob mob, ListTag record, String id, int amplifier) {
        Holder<MobEffect> effect = ContentEffects.find(id);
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
        AttributeModifier held = health == null ? null : health.getModifier(HEALTH);
        float before = mob.getHealth();
        if (health != null) { health.removeModifier(HEALTH); }
        AttributeInstance damage = mob.getAttribute(Attributes.ATTACK_DAMAGE);
        if (damage != null) { damage.removeModifier(DAMAGE); }
        AttributeInstance speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speed != null) { speed.removeModifier(SPEED); }
        if (held != null) { mob.setHealth(before / (1.0F + (float) held.amount())); }
        CompoundTag gear = record.getCompoundOrEmpty(GEAR);
        for (String name : gear.keySet()) {
            EquipmentSlot slot = Enums.byName(EquipmentSlot.class, name);
            CompoundTag given = gear.getCompoundOrEmpty(name);
            Item item = ContentStacks.item(Identifier.tryParse(given.getStringOr(ITEM, "")));
            if (slot == null || item == null || !mob.getItemBySlot(slot).is(item)) { continue; }
            mob.setItemSlot(slot, ItemStack.EMPTY);
            mob.setDropChance(slot, given.getFloatOr(CHANCE, VANILLA_CHANCE));
        }
        ListTag effects = record.getListOrEmpty(EFFECTS_KEY);
        for (int index = 0; index < effects.size(); index++) {
            CompoundTag given = effects.getCompoundOrEmpty(index);
            Holder<MobEffect> effect = ContentEffects.find(given.getStringOr(POTION, ""));
            MobEffectInstance active = effect == null ? null : mob.getEffect(effect);
            if (active != null && active.getDuration() > LASTING && (byte) active.getAmplifier() == given.getByteOr(AMPLIFIER, (byte) 0)) { mob.removeEffect(effect); }
        }
        Goals.remove(mob.targetSelector, goal -> goal instanceof EnvironmentTarget);
        mob.getPersistentData().remove(RECORD);
    }

    private static void aim(Mob mob, MobSwitchDef def) {
        if (def.targets.isEmpty() || !(mob instanceof PathfinderMob creature) || Goals.first(mob.targetSelector, EnvironmentTarget.class) != null) { return; }
        for (String id : def.targets) {
            Class<? extends LivingEntity> sought = MobStats.livingClass(id);
            if (sought != null) { mob.targetSelector.addGoal(TARGET_PRIORITY, new EnvironmentTarget<>(creature, sought)); }
        }
    }

    public static boolean covers(MobSwitchDef def, Entity mob) { return MobStats.targets(def.ids, def.kinds, mob) && !MobStats.targets(def.exceptIds, def.exceptKinds, mob); }

    public static boolean fireImmune(Entity entity) {
        return fireImmuneAny && ready && entity instanceof Mob && entity.level() instanceof ServerLevel level && ContentEnvironments.mobs(level, entity.blockPosition(), entity).fireImmune;
    }

    public static void settleAll(ServerLevel level) {
        if (!ready) { return; }
        List<Entity> loaded = new ArrayList<>();
        level.getAllEntities().forEach(loaded::add);
        for (Entity entity : loaded) {
            if (entity instanceof Mob mob) { settle(mob, level); }
        }
    }

    public static void start(MinecraftServer server, Collection<MobSwitchDef> defs) {
        fireImmuneAny = false;
        for (MobSwitchDef def : defs) {
            for (Identifier id : def.ids) {
                if (!BuiltInRegistries.ENTITY_TYPE.containsKey(id)) { ContentLog.LOGGER.error("{} changes the entity '{}', which does not exist", def.owner, id); }
            }
            for (Identifier id : def.exceptIds) {
                if (!BuiltInRegistries.ENTITY_TYPE.containsKey(id)) { ContentLog.LOGGER.error("{} gives mobs.except for '{}', which is not an entity id, so it excludes nothing", def.owner, id); }
            }
            if (def.fireImmune) { fireImmuneAny = true; }
            for (String potion : def.effects.keySet()) {
                if (ContentEffects.find(potion) == null) { ContentLog.LOGGER.error("{} gives mobs.effects for '{}', which nothing registers, so it gives nothing", def.owner, potion); }
            }
            for (MobSwitchDef.Pick pick : def.pool.picks()) {
                if (ContentEffects.find(pick.potion()) == null) { ContentLog.LOGGER.error("{} gives mobs.effectPool for '{}', which nothing registers, so it gives nothing", def.owner, pick.potion()); }
            }
            for (String id : def.targets) {
                if (MobStats.livingClass(id) == null) { ContentLog.LOGGER.error("{} gives mobs.targets for '{}', which is not a living entity, so it targets nothing", def.owner, id); }
            }
            for (MobSwitchDef.Gear gear : def.equipment.values()) {
                if (!ContentStacks.registered(gear.item())) { ContentLog.LOGGER.error("{} gives the item '{}', which does not exist", def.owner, gear.item()); }
            }
        }
        ready = true;
        for (ServerLevel level : server.getAllLevels()) { settleAll(level); }
    }

    public static void forget() {
        ready = false;
        fireImmuneAny = false;
    }
}
