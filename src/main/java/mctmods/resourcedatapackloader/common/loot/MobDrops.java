package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobDropsDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptDrops;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.common.util.loot.Experience;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingDropsEvent;

public final class MobDrops {
    private static final String ENTITIES = "entities";
    private static final String DAMAGE = "Damage";
    private static final String WHERE = "where";
    private static final String EXPERIENCE = "experience";
    private static final String WHEN = "when";
    private static final String LABEL = "Mob drops";
    private static final List<String> FILE_KEYS = Lists.plus(List.of("requires", ENTITIES, "except", "adds", "strip", "stripTagged", "ranks", "includeVariants", "replace", WHERE, WHEN), ScriptRef.KEYS);
    private static final List<String> ADD_KEYS = Lists.plus(List.of("item", "count", "chance", "killerHolds", "damageTypes", "requireAll", "unlessDropped", "ifDropped", "killerWears", "advancement", Json.RUNS, "looting", "playerOnly", WHERE, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount", "luckAtLeast", "luckAtMost", EXPERIENCE), ScriptRef.KEYS);
    private static final List<MobDropsDef> DEFS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private MobDrops() {}

    public static void reload() {
        GENERATION.load(!Config.data.mobDropsOff(), DEFS::clear, PackManager.MOB_DROPS, "mob drop file", MobDrops::read, () -> {
            if (!DEFS.isEmpty()) { Summary.info("loot.mobDrops", "Loaded " + DEFS.size() + " mob drop file(s)"); }
        });
    }

    public static List<MobDropsDef> rules() {
        if (Config.data.mobDropsOff()) { return List.of(); }
        reload();
        return Collections.unmodifiableList(DEFS);
    }

    private static List<ItemMatch> matches(ResourceLocation key, JsonObject json, String member) {
        List<ItemMatch> found = new ArrayList<>();
        for (String text : Json.strings(json, member)) {
            ItemMatch match = ItemMatch.parse(key, text);
            if (match != null) { found.add(match); }
        }
        return found;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String owner = "Mob drop file " + key;
        List<String> entities = json.has(ENTITIES) ? MobStats.entities(owner, ENTITIES, json.get(ENTITIES)) : null;
        if (entities == null || entities.isEmpty()) {
            ContentLog.LOGGER.error("{} names no entities, ignoring it", owner);
            return;
        }
        List<String> except = MobStats.except(owner, json, "file");
        if (except == null) { return; }
        ScriptRef script = ScriptRef.read(key, json);
        List<MobDropsDef.Add> adds = new ArrayList<>();
        JsonArray listed = Json.getJsonArray(json, "adds", new JsonArray());
        for (JsonElement element : listed) {
            MobDropsDef.Add add = element.isJsonObject() ? add(key, element.getAsJsonObject()) : null;
            if (add == null) { ContentLog.LOGGER.error("{} has an adds entry that is not an object with a valid item, skipping it", owner); }
            else { adds.add(add); }
        }
        DEFS.add(new MobDropsDef(key, entities, except, matches(key, json, "strip"), Json.getBoolean(json, "stripTagged", false), replacements(key, json), adds, Json.strings(json, "ranks"), WhereRule.parseMember(json, WHERE), Json.getBoolean(json, "includeVariants", false), script, json.has(WHEN) ? CardParser.when(Json.object(json, WHEN), key, owner) : null));
    }

    private static Map<ItemMatch, Item> replacements(ResourceLocation key, JsonObject json) {
        Map<ItemMatch, Item> found = new LinkedHashMap<>();
        for (Map.Entry<String, String> pair : Json.map(json, "replace").entrySet()) {
            ItemMatch match = ItemMatch.parse(key, pair.getKey());
            Item target = ContentStacks.find(key, pair.getValue());
            if (match != null && target != null) { found.put(match, target); }
            else { ContentLog.LOGGER.error("The replace of {} in mob drop file {} names no known item, skipping it", pair.getKey(), key); }
        }
        return found;
    }

    @Nullable private static MobDropsDef.Add add(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "adds", ADD_KEYS);
        boolean experienced = json.has(EXPERIENCE);
        Item item = experienced && !json.has("item") ? null : ContentStacks.find(key, Json.getString(json, "item", ""));
        if (item == null && !experienced) { return null; }
        AmountDef experience = experienced ? Experience.amount(key, json, EXPERIENCE) : null;
        if (experienced && experience == null) { return null; }
        int min = 1;
        int max = 1;
        if (json.has("count") && json.get("count").isJsonObject()) {
            JsonObject range = json.getAsJsonObject("count");
            min = Math.max(1, Json.getInt(range, "min", 1));
            max = Math.max(min, Json.getInt(range, "max", min));
        } else if (json.has("count")) {
            min = Math.max(1, Json.getInt(json, "count", 1));
            max = min;
        }
        List<String> types = new ArrayList<>();
        for (String type : Json.strings(json, "damageTypes")) { types.add(type.indexOf(':') < 0 ? "minecraft:" + type : type); }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("An add in mob drop file {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        return new MobDropsDef.Add(item, min, max, Json.ranged(json, "chance", 1.0F, 0.0F, 1.0F, "Mob drop file " + key), matches(key, json, "killerHolds"), types,
                Json.getBoolean(json, "requireAll", false), matches(key, json, "unlessDropped"), matches(key, json, "ifDropped"), matches(key, json, "killerWears"), Json.getString(json, "advancement", "").trim(), standing,
                RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(key, json)), Math.max(0, Json.getInt(json, "looting", 0)), Json.getBoolean(json, "playerOnly", false), WhereRule.parseMember(json, WHERE), experience);
    }

    public static void onDrops(LivingDropsEvent event) {
        if (Config.data.mobDropsOff()) { return; }
        if (GENERATION.stale()) { reload(); }
        if (DEFS.isEmpty()) { return; }
        LivingEntity mob = event.getEntity();
        List<MobDropsDef> hits = new ArrayList<>();
        for (MobDropsDef def : DEFS) {
            if (MobStats.targets(def.entities(), mob, def.includeVariants()) && !MobStats.targets(def.except(), mob, def.includeVariants()) && (def.ranks().isEmpty() || def.ranks().contains(ContentRanks.rankOf(mob))) && def.where().met(mob.level(), mob.blockPosition()) && !skipped(def, mob)) { hits.add(def); }
        }
        if (hits.isEmpty()) { return; }
        Collection<ItemEntity> drops = event.getDrops();
        for (MobDropsDef def : hits) {
            drops.removeIf(drop -> strips(def, drop.getItem()));
            replace(def, drops);
        }
        DamageSource source = event.getSource();
        ItemStack held = source.getEntity() instanceof LivingEntity killer ? killer.getMainHandItem() : ItemStack.EMPTY;
        for (MobDropsDef def : hits) {
            for (MobDropsDef.Add add : def.adds()) {
                if (!applies(add, source, held, drops, mob)) { continue; }
                if (add.experience() != null && mob.level() instanceof ServerLevel level) { Experience.spawn(level, mob.getX(), mob.getY(), mob.getZ(), add.experience().pick(mob.getRandom())); }
                if (add.item() != null) {
                    int count = add.min() + (add.max() > add.min() ? mob.getRandom().nextInt(add.max() - add.min() + 1) : 0) + add.looting() * event.getLootingLevel();
                    if (count <= 0) { continue; }
                    ItemEntity drop = new ItemEntity(mob.level(), mob.getX(), mob.getY(), mob.getZ(), new ItemStack(add.item(), count));
                    drop.setDefaultPickUpDelay();
                    drops.add(drop);
                }
                if (add.runs().runCancels(mob.level(), killer(source), mob.blockPosition(), LABEL, values(source, mob, drops))) { drops.clear(); }
            }
            if (def.script() != null && ScriptCall.cancels(def.script(), mob.level(), killer(source), mob.blockPosition(), values(source, mob, drops))) { drops.clear(); }
        }
    }

    private static Map<String, Object> values(DamageSource source, LivingEntity mob, Collection<ItemEntity> drops) {
        Map<String, Object> values = new HashMap<>();
        values.put(ScriptEvents.DROPS, new ScriptDrops(drops, mob));
        values.put(ScriptEvents.ENTITY, mob);
        values.put(ScriptEvents.ATTACKER, source.getEntity());
        values.put(ScriptEvents.DAMAGE_TYPE, damageType(source));
        return values;
    }

    @Nullable private static ServerPlayer killer(DamageSource source) { return source.getEntity() instanceof ServerPlayer player ? player : null; }

    private static boolean skipped(MobDropsDef def, LivingEntity mob) { return def.when() != null && def.when().failsForMob(mob); }

    private static String damageType(DamageSource source) { return source.typeHolder().unwrapKey().map(ResourceKey::location).map(ResourceLocation::toString).orElse(""); }

    private static void replace(MobDropsDef def, Collection<ItemEntity> drops) {
        if (def.replace().isEmpty()) { return; }
        for (ItemEntity drop : drops) {
            ItemStack stack = drop.getItem();
            for (Map.Entry<ItemMatch, Item> pair : def.replace().entrySet()) {
                if (!pair.getKey().matches(stack)) { continue; }
                drop.setItem(new ItemStack(pair.getValue(), stack.getCount()));
                break;
            }
        }
    }

    private static boolean strips(MobDropsDef def, ItemStack stack) {
        if (!def.stripTagged() && tagged(stack)) { return false; }
        for (ItemMatch match : def.strip()) {
            if (match.matches(stack)) { return true; }
        }
        return false;
    }

    private static boolean tagged(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag != null && !tag.getAllKeys().stream().allMatch(DAMAGE::equals);
    }

    private static boolean applies(MobDropsDef.Add add, DamageSource source, ItemStack held, Collection<ItemEntity> drops, LivingEntity mob) {
        boolean found = add.ifDropped().isEmpty();
        for (ItemEntity drop : drops) {
            for (ItemMatch match : add.unlessDropped()) {
                if (match.matches(drop.getItem())) { return false; }
            }
            for (ItemMatch match : add.ifDropped()) { found |= match.matches(drop.getItem()); }
        }
        if (!found) { return false; }
        if (!add.where().met(mob.level(), mob.blockPosition()) || !killerMet(add, source)) { return false; }
        boolean holds = false;
        for (ItemMatch match : add.killerHolds()) { holds |= match.matches(held); }
        boolean typed = add.damageTypes().contains(damageType(source));
        boolean heldAsked = !add.killerHolds().isEmpty();
        boolean typeAsked = !add.damageTypes().isEmpty();
        boolean passes = !heldAsked && !typeAsked || (add.requireAll() ? (!heldAsked || holds) && (!typeAsked || typed) : holds || typed);
        return passes && (add.chance() >= 1.0F || mob.getRandom().nextFloat() < add.chance());
    }

    private static boolean killerMet(MobDropsDef.Add add, DamageSource source) {
        boolean judged = !add.advancement().isEmpty() || add.standing().any() || !add.killerWears().isEmpty();
        if (!(source.getEntity() instanceof ServerPlayer player)) { return !add.playerOnly() && !judged; }
        if (!add.advancement().isEmpty() && !Advancements.has(player, add.advancement())) { return false; }
        if (add.standing().any() && !add.standing().met(player)) { return false; }
        if (add.killerWears().isEmpty()) { return true; }
        for (ItemStack worn : Worn.worn(player)) {
            for (ItemMatch match : add.killerWears()) {
                if (match.matches(worn)) { return true; }
            }
        }
        return false;
    }
}
