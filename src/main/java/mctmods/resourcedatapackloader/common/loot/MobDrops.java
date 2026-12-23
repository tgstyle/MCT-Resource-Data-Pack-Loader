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
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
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
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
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

    public static synchronized void reload() {
        if (!GENERATION.stale()) { return; }
        GENERATION.load(!Config.data.mobDropsOff(), DEFS::clear, PackManager.MOB_DROPS, "mob drops file", MobDrops::read, () -> {
            if (!DEFS.isEmpty()) { Summary.info("loot.mobdrops", "Loaded " + DEFS.size() + " mob drop file(s)"); }
        });
    }

    public static List<MobDropsDef> rules() {
        if (Config.data.mobDropsOff()) { return List.of(); }
        reload();
        return Collections.unmodifiableList(DEFS);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String owner = "Mob drops file " + key;
        List<String> entities = json.has("entities") ? MobStats.entities(owner, "entities", json.get("entities")) : null;
        if (entities == null || entities.isEmpty()) {
            ContentLog.LOGGER.error("{} names no entities, ignoring it", owner);
            return;
        }
        List<String> except = MobStats.except(owner, json, "file");
        if (except == null) { return; }
        List<MobDropsDef.Add> adds = new ArrayList<>();
        if (GsonHelper.isArrayNode(json, "adds")) {
            for (JsonElement element : json.getAsJsonArray("adds")) {
                if (!element.isJsonObject()) {
                    ContentLog.LOGGER.error("{} has an add that is not an object, ignoring it", owner);
                    continue;
                }
                MobDropsDef.Add add = add(key, element.getAsJsonObject());
                if (add != null) { adds.add(add); }
            }
        }
        List<ItemMatch> strip = matches(key, json, "strip");
        Map<ItemMatch, Item> replace = replacements(key, json);
        ScriptRef script = ScriptRef.read(key, json);
        if (strip.isEmpty() && adds.isEmpty() && replace.isEmpty() && script == null) {
            ContentLog.LOGGER.error("{} strips, replaces and adds nothing, ignoring it", owner);
            return;
        }
        DEFS.add(new MobDropsDef(key, entities, except, strip, Json.flag(json, "stripTagged"), replace, adds, Json.strings(json, "ranks"), WhereRule.parseMember(json, WHERE), Json.flag(json, "includeVariants"), script, json.has(WHEN) ? CardParser.when(Json.object(json, WHEN), key, LABEL) : null));
    }

    private static MobDropsDef.Add add(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "adds", ADD_KEYS);
        boolean experienced = json.has(EXPERIENCE);
        Item item = experienced && !json.has("item") ? null : ContentStacks.find(key, Json.text(json, "item", ""));
        if (item == null && !experienced) { return null; }
        AmountDef experience = experienced ? Experience.amount(key, json, EXPERIENCE) : null;
        if (experienced && experience == null) { return null; }
        int min = 1;
        int max = 1;
        if (json.has("count")) {
            JsonElement count = json.get("count");
            if (count.isJsonObject()) {
                min = Math.max(1, Json.getInt(count.getAsJsonObject(), "min", 1));
                max = Math.max(min, Json.getInt(count.getAsJsonObject(), "max", min));
            }
            else {
                min = Math.max(1, Json.asInt(count, "count", 1));
                max = min;
            }
        }
        List<String> types = new ArrayList<>();
        for (String type : Json.names(json, "damageTypes")) { types.add(IdNames.namespaced(Settings.lower(type))); }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("An add in mob drop file {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        return new MobDropsDef.Add(item, min, max, Mth.clamp(Json.getFloat(json, "chance", 1.0F), 0.0F, 1.0F), matches(key, json, "killerHolds"), types, Json.flag(json, "requireAll"), matches(key, json, "unlessDropped"),
                matches(key, json, "ifDropped"), matches(key, json, "killerWears"), Json.text(json, "advancement", ""), standing, RunSpec.of(Json.text(json, Json.RUNS, ""), ScriptRef.read(key, json)), Math.max(0, Json.getInt(json, "looting", 0)), Json.flag(json, "playerOnly"), WhereRule.parseMember(json, WHERE), experience);
    }

    private static Map<ItemMatch, Item> replacements(ResourceLocation key, JsonObject json) {
        Map<ItemMatch, Item> found = new LinkedHashMap<>();
        for (Map.Entry<String, String> pair : Json.map(json, "replace").entrySet()) {
            ItemMatch match = ItemMatch.parse(key, pair.getKey());
            Item target = ContentStacks.find(key, pair.getValue());
            if (match != null && target != null) { found.put(match, target); }
        }
        return found;
    }

    private static List<ItemMatch> matches(ResourceLocation key, JsonObject json, String member) {
        List<ItemMatch> found = new ArrayList<>();
        for (String name : Json.names(json, member)) {
            ItemMatch match = ItemMatch.parse(key, name);
            if (match != null) { found.add(match); }
        }
        return found;
    }

    public static void onDrops(LivingDropsEvent event) {
        if (Config.data.mobDropsOff() || !(event.getEntity().level() instanceof ServerLevel level)) { return; }
        if (GENERATION.stale()) { reload(); }
        if (DEFS.isEmpty()) { return; }
        LivingEntity mob = event.getEntity();
        List<MobDropsDef> applying = new ArrayList<>();
        for (MobDropsDef def : DEFS) {
            if (MobStats.targets(def.entities(), mob, def.includeVariants()) && !MobStats.targets(def.except(), mob, def.includeVariants()) && (def.ranks().isEmpty() || def.ranks().contains(ContentRanks.rankOf(mob))) && def.where().met(level, mob.blockPosition()) && !skipped(def, mob)) { applying.add(def); }
        }
        if (applying.isEmpty()) { return; }
        Collection<ItemEntity> drops = event.getDrops();
        for (MobDropsDef def : applying) {
            for (ItemMatch strip : def.strip()) { drops.removeIf(drop -> strip.matches(drop.getItem()) && (def.stripTagged() || !tagged(drop.getItem()))); }
            if (!def.replace().isEmpty()) { replace(def, drops); }
        }
        DamageSource source = event.getSource();
        ItemStack held = source.getEntity() instanceof LivingEntity killer ? killer.getMainHandItem() : ItemStack.EMPTY;
        String type = source.typeHolder().unwrapKey().map(ResourceKey::location).map(ResourceLocation::toString).orElse("");
        int lootingLevel = source.getEntity() instanceof LivingEntity killer ? BlockDrops.level(level, killer.getMainHandItem(), Enchantments.LOOTING) : 0;
        for (MobDropsDef def : applying) {
            for (MobDropsDef.Add add : def.adds()) {
                if (!applies(add, source, held, type, drops, mob, level)) { continue; }
                if (add.experience() != null) { Experience.spawn(level, mob.getX(), mob.getY(), mob.getZ(), add.experience().pick(mob.getRandom())); }
                if (add.item() != null) {
                    int count = (add.min() >= add.max() ? add.min() : add.min() + mob.getRandom().nextInt(add.max() - add.min() + 1)) + add.looting() * lootingLevel;
                    if (count <= 0) { continue; }
                    ItemEntity drop = new ItemEntity(level, mob.getX(), mob.getY(), mob.getZ(), new ItemStack(add.item(), Math.min(count, add.item().getDefaultMaxStackSize())));
                    drop.setDefaultPickUpDelay();
                    drops.add(drop);
                }
                if (add.runs().runCancels(level, killer(source), mob.blockPosition(), LABEL, values(source, mob, drops))) { drops.clear(); }
            }
            if (def.script() != null && ScriptCall.cancels(def.script(), level, killer(source), mob.blockPosition(), values(source, mob, drops))) { drops.clear(); }
        }
    }

    private static Map<String, Object> values(DamageSource source, LivingEntity mob, Collection<ItemEntity> drops) {
        Map<String, Object> values = new HashMap<>();
        values.put(ScriptEvents.DROPS, new ScriptDrops(drops, mob));
        values.put(ScriptEvents.ENTITY, mob);
        values.put(ScriptEvents.ATTACKER, source.getEntity());
        values.put(ScriptEvents.DAMAGE_TYPE, source.getMsgId());
        return values;
    }

    @Nullable private static Player killer(DamageSource source) { return source.getEntity() instanceof Player player ? player : null; }

    private static boolean skipped(MobDropsDef def, LivingEntity mob) { return def.when() != null && def.when().failsForMob(mob); }

    private static void replace(MobDropsDef def, Collection<ItemEntity> drops) {
        for (ItemEntity drop : drops) {
            ItemStack old = drop.getItem();
            for (Map.Entry<ItemMatch, Item> pair : def.replace().entrySet()) {
                if (!pair.getKey().matches(old)) { continue; }
                drop.setItem(new ItemStack(pair.getValue(), old.getCount()));
                break;
            }
        }
    }

    private static boolean applies(MobDropsDef.Add add, DamageSource source, ItemStack held, String type, Collection<ItemEntity> drops, LivingEntity mob, ServerLevel level) {
        if (dropped(drops, add.unlessDropped()) || !add.ifDropped().isEmpty() && !dropped(drops, add.ifDropped()) || !add.where().met(level, mob.blockPosition()) || !killerMet(add, source)) { return false; }
        boolean holds = false;
        for (ItemMatch match : add.killerHolds()) { holds |= match.matches(held); }
        boolean typed = add.damageTypes().contains(type);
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

    private static boolean dropped(Collection<ItemEntity> drops, List<ItemMatch> unless) {
        for (ItemEntity drop : drops) {
            for (ItemMatch match : unless) {
                if (match.matches(drop.getItem())) { return true; }
            }
        }
        return false;
    }

    private static boolean tagged(ItemStack stack) {
        for (Map.Entry<DataComponentType<?>, ?> entry : stack.getComponentsPatch().entrySet()) {
            if (entry.getKey() != DataComponents.DAMAGE) { return true; }
        }
        return false;
    }
}
