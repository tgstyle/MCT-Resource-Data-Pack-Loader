package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobDropsDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptDrops;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.common.util.loot.Experience;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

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
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.neoforge.event.entity.living.LivingDropsEvent;

public final class MobDrops {
    private static final String WHERE = "where";
    private static final String EXPERIENCE = "experience";
    private static final String WHEN = "when";
    private static final String LABEL = "Mob drops";
    private static final List<String> FILE_KEYS = Lists.plus(List.of("requires", "entities", "except", "adds", "strip", "stripTagged", "ranks", "includeVariants", "replace", WHERE, WHEN), ScriptRef.KEYS);
    private static final List<String> ADD_KEYS = Lists.plus(List.of("item", "count", "chance", "killerHolds", "damageTypes", "requireAll", "unlessDropped", "ifDropped", "killerWears", "advancement", Json.RUNS, "looting", "playerOnly", WHERE, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount", "luckAtLeast", "luckAtMost", EXPERIENCE), ScriptRef.KEYS);
    private static final List<MobDropsDef> DEFS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private MobDrops() {}

    public static synchronized void reload() { if (GENERATION.stale()) { load(); } }

    public static void load() {
        GENERATION.load(!Config.data.mobDropsOff(), DEFS::clear, PackManager.MOB_DROPS, "mob drop file", MobDrops::read, () -> {
            if (!DEFS.isEmpty()) { Summary.info("loot.mobdrops", "Loaded " + DEFS.size() + " mob drop file(s)"); }
        });
    }

    public static List<MobDropsDef> rules() {
        if (Config.data.mobDropsOff()) { return List.of(); }
        reload();
        return Collections.unmodifiableList(DEFS);
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String owner = "Mob drop file " + key;
        List<Identifier> ids = new ArrayList<>();
        List<String> kinds = new ArrayList<>();
        if (!json.has("entities") || !MobStats.entities(owner, "entities", json.get("entities"), ids, kinds) || ids.isEmpty() && kinds.isEmpty()) {
            ContentLog.LOGGER.error("{} names no entities, ignoring it", owner);
            return;
        }
        List<String> except = MobStats.except(owner, json, "file");
        if (except == null) { return; }
        ItemSelection strip = new ItemSelection("Mob drop file", "strips");
        strip.readNames(Json.strings(json, "strip"), key);
        List<MobDropsDef.Add> adds = new ArrayList<>();
        if (json.has("adds")) {
            for (JsonElement element : Json.getJsonArray(json, "adds")) {
                if (!element.isJsonObject()) { ContentLog.LOGGER.error("{} has an adds entry that is not an object, skipping it", owner); }
                else { add(key, owner, element.getAsJsonObject(), adds); }
            }
        }
        Map<ItemSelection, MobDropsDef.Swap> replace = new LinkedHashMap<>();
        for (Map.Entry<String, String> pair : Json.map(json, "replace").entrySet()) {
            ItemSelection from = new ItemSelection("Mob drop file", "replaces");
            from.readNames(List.of(pair.getKey()), key);
            if (from.unnamed()) { continue; }
            replace.put(from, new MobDropsDef.Swap(key, pair.getValue()));
        }
        ScriptRef script = ScriptRef.read(key, json);
        if (strip.unnamed() && adds.isEmpty() && replace.isEmpty() && script == null) {
            ContentLog.LOGGER.error("{} strips, replaces and adds nothing, ignoring it", owner);
            return;
        }
        DEFS.add(new MobDropsDef(key, ids, kinds, except, strip, Json.getBoolean(json, "stripTagged", false), replace, List.copyOf(adds), Json.strings(json, "ranks"), WhereRule.parseMember(json, WHERE), Json.getBoolean(json, "includeVariants", false), script, json.has(WHEN) ? CardParser.when(Json.getJsonObject(json, WHEN), key, owner) : null));
    }

    private static void add(Identifier key, String owner, JsonObject json, List<MobDropsDef.Add> adds) {
        Json.unknownKeys(json, "adds", ADD_KEYS);
        String item = Json.getString(json, "item", "");
        if (item.isEmpty() && !json.has(EXPERIENCE)) {
            ContentLog.LOGGER.error("{} has an adds entry with no item and no experience, skipping it", owner);
            return;
        }
        AmountDef experience = json.has(EXPERIENCE) ? Experience.amount(key, json, EXPERIENCE) : null;
        if (json.has(EXPERIENCE) && experience == null) { return; }
        ItemSelection ifDropped = new ItemSelection("Mob drop file", "matches");
        ifDropped.readNames(Json.strings(json, "ifDropped"), key);
        ItemSelection holds = new ItemSelection("Mob drop file", "matches");
        holds.readNames(Json.strings(json, "killerHolds"), key);
        ItemSelection unless = new ItemSelection("Mob drop file", "matches");
        unless.readNames(Json.strings(json, "unlessDropped"), key);
        List<Identifier> types = new ArrayList<>();
        for (String name : Json.strings(json, "damageTypes")) {
            Identifier type = Identifier.tryParse(Settings.lower(name));
            if (type == null) { ContentLog.LOGGER.error("{} names the damage type '{}', which is not a valid id, skipping it", owner, name); }
            else { types.add(type); }
        }
        AmountDef count = ContentParser.amount(json, "count", 1, 1);
        ItemSelection wears = new ItemSelection("Mob drop file", "matches");
        wears.readNames(Json.strings(json, "killerWears"), key);
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("An add in {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", owner);
            standing = standing.withoutScore();
        }
        adds.add(new MobDropsDef.Add(key, item, count, Json.ranged(json, "chance", 1.0F, 0.0F, 1.0F, owner), holds, List.copyOf(types), Json.getBoolean(json, "requireAll", false), unless, ifDropped,
                wears, Json.getString(json, "advancement", "").trim(), standing, RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(key, json)), Math.max(0, Json.getInt(json, "looting", 0)), Json.getBoolean(json, "playerOnly", false), WhereRule.parseMember(json, WHERE), experience));
    }

    public static void onDrops(LivingDropsEvent event) {
        if (Config.data.mobDropsOff()) { return; }
        reload();
        if (DEFS.isEmpty() || !(event.getEntity().level() instanceof ServerLevel level)) { return; }
        LivingEntity mob = event.getEntity();
        List<MobDropsDef> matching = new ArrayList<>();
        for (MobDropsDef def : DEFS) {
            if (targeted(def, mob) && !MobStats.targets(def.except(), mob, def.includeVariants()) && (def.ranks().isEmpty() || def.ranks().contains(ContentRanks.rankOf(mob))) && def.where().met(level, mob.blockPosition()) && !skipped(def, mob)) { matching.add(def); }
        }
        if (matching.isEmpty()) { return; }
        Collection<ItemEntity> drops = event.getDrops();
        for (MobDropsDef def : matching) {
            if (!def.strip().unnamed()) { drops.removeIf(drop -> def.strip().matches(drop.getItem()) && (def.stripTagged() || plain(drop.getItem()))); }
            replace(def, drops);
        }
        DamageSource source = event.getSource();
        ItemStack held = source.getEntity() instanceof LivingEntity killer ? killer.getMainHandItem() : ItemStack.EMPTY;
        Identifier type = source.typeHolder().unwrapKey().map(ResourceKey::identifier).orElse(null);
        int lootingLevel = source.getEntity() instanceof LivingEntity killer ? BlockDrops.level(level, killer.getMainHandItem(), Enchantments.LOOTING) : 0;
        for (MobDropsDef def : matching) {
            for (MobDropsDef.Add add : def.adds()) {
                if (!applies(add, source, held, type, drops, mob, level)) { continue; }
                if (add.experience() != null) { Experience.spawn(level, mob.getX(), mob.getY(), mob.getZ(), add.experience().pick(level.getRandom())); }
                if (add.hasItem() && !give(level, mob, drops, add, lootingLevel)) { continue; }
                run(add, source, mob, level, drops);
            }
            if (def.script() != null && ScriptCall.cancels(def.script(), level, killer(source), mob.blockPosition(), values(source, mob, drops))) { drops.clear(); }
        }
    }

    private static boolean targeted(MobDropsDef def, LivingEntity mob) {
        if (MobStats.targets(def.ids(), def.kinds(), mob)) { return true; }
        if (!def.includeVariants()) { return false; }
        for (EntityType<?> type = ContentEntities.base(mob.getType()); type != null; type = ContentEntities.base(type)) {
            if (def.ids().contains(BuiltInRegistries.ENTITY_TYPE.getKey(type))) { return true; }
        }
        return false;
    }

    private static void run(MobDropsDef.Add add, DamageSource source, LivingEntity mob, ServerLevel level, Collection<ItemEntity> drops) {
        if (add.runs().runCancels(level, killer(source), mob.blockPosition(), LABEL, values(source, mob, drops))) { drops.clear(); }
    }

    private static Map<String, Object> values(DamageSource source, LivingEntity mob, Collection<ItemEntity> drops) {
        Map<String, Object> values = new HashMap<>();
        values.put(ScriptEvents.DROPS, new ScriptDrops(drops, mob));
        values.put(ScriptEvents.ENTITY, mob);
        values.put(ScriptEvents.ATTACKER, source.getEntity());
        values.put(ScriptEvents.DAMAGE_TYPE, source.getMsgId());
        return values;
    }

    @Nullable private static Player killer(DamageSource source) { return source.getEntity() instanceof Player by ? by : null; }

    private static boolean skipped(MobDropsDef def, LivingEntity mob) { return def.when() != null && def.when().failsForMob(mob); }

    private static boolean applies(MobDropsDef.Add add, DamageSource source, ItemStack held, @Nullable Identifier type, Collection<ItemEntity> drops, LivingEntity mob, ServerLevel level) {
        if (dropped(drops, add) || !present(drops, add) || !add.where().met(level, mob.blockPosition()) || !killerMet(add, source) || !add.holds(held, type)) { return false; }
        return add.chance() >= 1.0F || mob.getRandom().nextFloat() < add.chance();
    }

    private static boolean killerMet(MobDropsDef.Add add, DamageSource source) {
        boolean judged = !add.advancement().isEmpty() || add.standing().any() || !add.killerWears().unnamed();
        if (!(source.getEntity() instanceof ServerPlayer player)) { return !add.playerOnly() && !judged; }
        if (!add.advancement().isEmpty() && !Advancements.has(player, add.advancement())) { return false; }
        if (add.standing().any() && !add.standing().met(player)) { return false; }
        if (add.killerWears().unnamed()) { return true; }
        for (ItemStack worn : Worn.worn(player)) {
            if (add.killerWears().matches(worn)) { return true; }
        }
        return false;
    }

    private static boolean plain(ItemStack stack) {
        return stack.getComponentsPatch().forget(type -> type == DataComponents.DAMAGE).isEmpty();
    }

    private static boolean dropped(Collection<ItemEntity> drops, MobDropsDef.Add add) {
        if (add.unlessDropped().unnamed()) { return false; }
        for (ItemEntity drop : drops) {
            if (add.unlessDropped().matches(drop.getItem())) { return true; }
        }
        return false;
    }

    private static boolean present(Collection<ItemEntity> drops, MobDropsDef.Add add) {
        if (add.ifDropped().unnamed()) { return true; }
        for (ItemEntity drop : drops) {
            if (add.ifDropped().matches(drop.getItem())) { return true; }
        }
        return false;
    }

    private static void replace(MobDropsDef def, Collection<ItemEntity> drops) {
        if (def.replace().isEmpty()) { return; }
        for (ItemEntity drop : drops) {
            ItemStack stack = drop.getItem();
            for (Map.Entry<ItemSelection, MobDropsDef.Swap> pair : def.replace().entrySet()) {
                if (!pair.getKey().matches(stack)) { continue; }
                Item target = pair.getValue().item();
                if (target != null) { drop.setItem(new ItemStack(target, stack.getCount())); }
                break;
            }
        }
    }

    private static boolean give(ServerLevel level, LivingEntity mob, Collection<ItemEntity> drops, MobDropsDef.Add add, int lootingLevel) {
        Item item = add.item();
        int count = add.count().pick(level.getRandom()) + add.looting() * lootingLevel;
        if (item == null || count <= 0) { return false; }
        ItemEntity drop = new ItemEntity(level, mob.getX(), mob.getY(), mob.getZ(), new ItemStack(item, Math.min(count, item.getDefaultMaxStackSize())));
        drop.setDefaultPickUpDelay();
        drops.add(drop);
        return true;
    }
}
