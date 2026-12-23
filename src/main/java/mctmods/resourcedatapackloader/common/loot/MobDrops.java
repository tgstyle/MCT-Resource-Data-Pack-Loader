package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.FilterDef;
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
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.common.util.loot.Experience;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class MobDrops {
    private static final String WHERE = "where";
    private static final String EXPERIENCE = "experience";
    private static final String WHEN = "when";
    private static final String LABEL = "Mob drops";
    private static final List<String> FILE_KEYS = Lists.plus(Arrays.asList("requires", "entities", "except", "adds", "strip", "stripTagged", "ranks", "includeVariants", "replace", WHERE, WHEN), ScriptRef.KEYS);
    private static final List<String> ADD_KEYS = Lists.plus(Arrays.asList("item", "count", "chance", "killerHolds", "damageTypes", "requireAll", "unlessDropped", "ifDropped", "killerWears", "advancement", Json.RUNS, "looting", "playerOnly", WHERE, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount", "luckAtLeast", "luckAtMost", EXPERIENCE), ScriptRef.KEYS);
    private static final List<MobDropsDef> RULES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private MobDrops() {}

    public static void load() {
        GENERATION.load(Config.data.mobDrops, RULES::clear, PackManager.MOB_DROPS, "mob drop file", MobDrops::read, () -> {
            if (!RULES.isEmpty()) { Summary.info("loot.mobdrops", "Loaded " + RULES.size() + " mob drop file(s)"); }
        });
    }

    public static List<MobDropsDef> rules() {
        if (!Config.data.mobDrops) { return Collections.emptyList(); }
        if (GENERATION.stale()) { load(); }
        return Collections.unmodifiableList(RULES);
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String owner = "Mob drop file " + key;
        List<String> entities = MobStats.required(owner, json, "entities", "entities");
        if (entities == null) {
            ContentLog.LOGGER.error("Mob drop file {} names no entities, ignoring it", key);
            return;
        }
        List<String> except = MobStats.except(owner, json, "file");
        if (except == null) { return; }
        List<MobDropsDef.Add> adds = new ArrayList<>();
        if (json.has("adds")) {
            for (JsonElement element : Json.getJsonArray(json, "adds")) {
                MobDropsDef.Add add = element.isJsonObject() ? add(key, element.getAsJsonObject()) : null;
                if (add == null) { ContentLog.LOGGER.error("An add in mob drop file {} is not an object with a known item, skipping it", key); }
                else { adds.add(add); }
            }
        }
        List<FilterDef.Entry> strip = matchers(key, json, "strip", false);
        Map<FilterDef.Entry, ItemStack> replace = replacements(key, json);
        ScriptRef script = ScriptRef.read(key, json);
        if (strip.isEmpty() && adds.isEmpty() && replace.isEmpty() && script == null) {
            ContentLog.LOGGER.error("Mob drop file {} strips, replaces and adds nothing, ignoring it", key);
            return;
        }
        RULES.add(new MobDropsDef(entities, except, strip, Json.getBoolean(json, "stripTagged", false), replace, adds, Json.strings(json, "ranks"), WhereRule.parseMember(json, WHERE), Json.getBoolean(json, "includeVariants", false), script, json.has(WHEN) ? CardParser.when(Json.object(json, WHEN), key, owner) : null));
    }

    private static MobDropsDef.Add add(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "adds", ADD_KEYS);
        boolean experienced = json.has(EXPERIENCE);
        ItemStack item = experienced && !json.has("item") ? ItemStack.EMPTY : ContentStacks.parse(key, Json.getString(json, "item", ""), 1);
        if (item.isEmpty() && !experienced) { return null; }
        AmountDef experience = experienced ? Experience.amount(key, json, EXPERIENCE) : null;
        if (experienced && experience == null) { return null; }
        AmountDef count = ContentParser.amount(json, "count", 1, 1);
        float chance = Json.chance(json, "chance", 1.0F);
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("An add in mob drop file {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        return new MobDropsDef.Add(item, count, chance, matchers(key, json, "killerHolds", false), Json.strings(json, "damageTypes"), Json.getBoolean(json, "requireAll", false), matchers(key, json, "unlessDropped", true), matchers(key, json, "ifDropped", true), matchers(key, json, "killerWears", false), Json.getString(json, "advancement", "").trim(), standing, RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(key, json)), Math.max(0, Json.getInt(json, "looting", 0)), Json.getBoolean(json, "playerOnly", false), WhereRule.parseMember(json, WHERE), experience);
    }

    private static Map<FilterDef.Entry, ItemStack> replacements(ResourceLocation key, JsonObject json) {
        Map<FilterDef.Entry, ItemStack> found = new LinkedHashMap<>();
        for (Map.Entry<String, String> pair : Json.map(json, "replace").entrySet()) {
            ItemStack target = ContentStacks.parse(key, pair.getValue(), 1);
            if (target.isEmpty()) { ContentLog.LOGGER.error("The replace of {} in mob drop file {} names no known item, skipping it", pair.getKey(), key); }
            else { found.put(new FilterDef.Entry(key, pair.getKey().split(":").length < 3 ? pair.getKey() + ":*" : pair.getKey(), "", "", 0), target); }
        }
        return found;
    }

    private static List<FilterDef.Entry> matchers(ResourceLocation key, JsonObject json, String member, boolean anyMeta) {
        List<FilterDef.Entry> found = new ArrayList<>();
        for (String value : Json.strings(json, member)) {
            if (IdNames.isTag(value)) { found.add(new FilterDef.Entry(key, "", IdNames.tagPath(value), "", 0)); }
            else { found.add(new FilterDef.Entry(key, anyMeta && value.split(":").length < 3 ? value + ":*" : value, "", "", 0)); }
        }
        return found;
    }

    @SubscribeEvent(priority = EventPriority.NORMAL) public static void onDrops(LivingDropsEvent event) {
        if (!Config.data.mobDrops || event.getEntityLiving().world.isRemote) { return; }
        if (GENERATION.stale()) { load(); }
        if (RULES.isEmpty()) { return; }
        EntityLivingBase mob = event.getEntityLiving();
        List<EntityItem> drops = event.getDrops();
        for (MobDropsDef rule : RULES) {
            if (!MobStats.targets(rule.entities, mob, rule.includeVariants) || MobStats.targets(rule.except, mob, rule.includeVariants) || !rule.ranks.isEmpty() && !rule.ranks.contains(ContentRanks.rankOf(mob)) || !rule.where.met(mob.world, mob.getPosition()) || skipped(rule, mob)) { continue; }
            if (!rule.strip.isEmpty()) { strip(rule, drops); }
            if (!rule.replace.isEmpty()) { replace(rule, drops); }
            for (MobDropsDef.Add add : rule.adds) {
                if (!applies(add, event.getSource(), drops, mob)) { continue; }
                if (add.experience != null) { Experience.spawn(mob.world, mob.posX, mob.posY, mob.posZ, add.experience.pick(mob.getRNG())); }
                if (!add.item.isEmpty()) {
                    ItemStack stack = add.item.copy();
                    stack.setCount(add.count.pick(mob.getRNG()) + add.looting * event.getLootingLevel());
                    if (stack.getCount() <= 0) { continue; }
                    EntityItem drop = new EntityItem(mob.world, mob.posX, mob.posY, mob.posZ, stack);
                    drop.setDefaultPickupDelay();
                    drops.add(drop);
                }
                run(add, event.getSource(), mob, drops);
            }
            if (rule.script != null && ScriptCall.cancels(rule.script, mob.world, killer(event.getSource()), mob.getPosition(), values(event.getSource(), mob, drops))) { drops.clear(); }
        }
    }

    private static void run(MobDropsDef.Add add, DamageSource source, EntityLivingBase mob, List<EntityItem> drops) {
        if (add.runs.runCancels(mob.world, killer(source), mob.getPosition(), LABEL, values(source, mob, drops))) { drops.clear(); }
    }

    private static Map<String, Object> values(DamageSource source, EntityLivingBase mob, List<EntityItem> drops) {
        Map<String, Object> values = new HashMap<>();
        values.put(ScriptEvents.DROPS, new ScriptDrops(drops, mob));
        values.put(ScriptEvents.ENTITY, mob);
        values.put(ScriptEvents.ATTACKER, source.getTrueSource());
        values.put(ScriptEvents.DAMAGE_TYPE, source.getDamageType());
        return values;
    }

    @Nullable private static EntityPlayer killer(DamageSource source) {
        Entity by = source.getTrueSource();
        return by instanceof EntityPlayer ? (EntityPlayer) by : null;
    }

    private static boolean skipped(MobDropsDef rule, EntityLivingBase mob) {
        return rule.when != null && rule.when.failsForMob(mob);
    }

    private static void strip(MobDropsDef rule, List<EntityItem> drops) {
        for (Iterator<EntityItem> each = drops.iterator(); each.hasNext(); ) {
            ItemStack stack = each.next().getItem();
            if ((rule.stripTagged || !tagged(stack)) && any(rule.strip, stack)) { each.remove(); }
        }
    }

    private static void replace(MobDropsDef rule, List<EntityItem> drops) {
        for (EntityItem drop : drops) {
            ItemStack stack = drop.getItem();
            for (Map.Entry<FilterDef.Entry, ItemStack> pair : rule.replace.entrySet()) {
                if (!pair.getKey().matches(stack)) { continue; }
                ItemStack swapped = pair.getValue().copy();
                swapped.setCount(stack.getCount());
                if (swapped.getHasSubtypes()) { swapped.setItemDamage(stack.getItemDamage()); }
                drop.setItem(swapped);
                break;
            }
        }
    }

    private static boolean tagged(ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        return tag != null && (tag.getSize() > 1 || tag.getSize() == 1 && !tag.hasKey("Damage"));
    }

    private static boolean applies(MobDropsDef.Add add, DamageSource source, List<EntityItem> drops, EntityLivingBase mob) {
        boolean found = add.ifDropped.isEmpty();
        for (EntityItem drop : drops) {
            if (any(add.unlessDropped, drop.getItem())) { return false; }
            if (any(add.ifDropped, drop.getItem())) { found = true; }
        }
        if (!found) { return false; }
        if (!add.where.met(mob.world, mob.getPosition()) || !killerMet(add, source)) { return false; }
        boolean holds = add.killerHolds.isEmpty() || any(add.killerHolds, killerHand(source));
        boolean typed = add.damageTypes.isEmpty() || add.damageTypes.contains(source.getDamageType());
        boolean met = add.killerHolds.isEmpty() || add.damageTypes.isEmpty() ? holds && typed : add.requireAll ? holds && typed : holds || typed;
        return met && (add.chance >= 1.0F || mob.getRNG().nextFloat() < add.chance);
    }

    private static boolean killerMet(MobDropsDef.Add add, DamageSource source) {
        Entity by = source.getTrueSource();
        EntityPlayer player = by instanceof EntityPlayer ? (EntityPlayer) by : null;
        boolean judged = !add.advancement.isEmpty() || add.standing.any() || !add.killerWears.isEmpty();
        if (player == null) { return !add.playerOnly && !judged; }
        if (!add.advancement.isEmpty() && !Advancements.has(player, add.advancement)) { return false; }
        if (add.standing.any() && !add.standing.met(player)) { return false; }
        if (add.killerWears.isEmpty()) { return true; }
        for (ItemStack worn : Worn.worn(player)) {
            if (any(add.killerWears, worn)) { return true; }
        }
        return false;
    }

    private static ItemStack killerHand(DamageSource source) {
        Entity by = source.getTrueSource();
        return by instanceof EntityLivingBase ? ((EntityLivingBase) by).getHeldItemMainhand() : ItemStack.EMPTY;
    }

    private static boolean any(List<FilterDef.Entry> entries, ItemStack stack) {
        for (FilterDef.Entry entry : entries) {
            if (entry.matches(stack)) { return true; }
        }
        return false;
    }
}
