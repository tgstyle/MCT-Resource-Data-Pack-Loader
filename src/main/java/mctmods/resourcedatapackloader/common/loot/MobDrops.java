package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.FilterDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.MobDropsDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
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
import java.util.Iterator;
import java.util.List;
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
    private static final List<String> FILE_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "entities", "except", "adds", "strip", "stripTagged", "ranks", "includeVariants", WHERE));
    private static final List<String> ADD_KEYS = Collections.unmodifiableList(Arrays.asList("item", "count", "chance", "killerHolds", "damageTypes", "requireAll", "unlessDropped", "killerWears", "advancement", Json.RUNS, "looting", "playerOnly", WHERE, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount"));
    private static final List<MobDropsDef> RULES = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private MobDrops() {}

    public static void load() {
        GENERATION.load(Config.data.mobDrops, RULES::clear, PackManager.MOB_DROPS, "mob drop file", MobDrops::read, () -> {
            if (!RULES.isEmpty()) { Summary.info("loot.mobdrops", "Loaded " + RULES.size() + " mob drop file(s)"); }
        });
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
        if (strip.isEmpty() && adds.isEmpty()) {
            ContentLog.LOGGER.error("Mob drop file {} strips and adds nothing, ignoring it", key);
            return;
        }
        RULES.add(new MobDropsDef(entities, except, strip, Json.getBoolean(json, "stripTagged", false), adds, Json.strings(json, "ranks"), WhereRule.parseMember(json, WHERE), Json.getBoolean(json, "includeVariants", false)));
    }

    private static MobDropsDef.Add add(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "adds", ADD_KEYS);
        ItemStack item = ContentStacks.parse(key, Json.getString(json, "item", ""), 1);
        if (item.isEmpty()) { return null; }
        AmountDef count = ContentParser.amount(json, "count", 1, 1);
        float chance = Json.chance(json, "chance", 1.0F);
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("An add in mob drop file {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        return new MobDropsDef.Add(item, count, chance, matchers(key, json, "killerHolds", false), Json.strings(json, "damageTypes"), Json.getBoolean(json, "requireAll", false), matchers(key, json, "unlessDropped", true), matchers(key, json, "killerWears", false), Json.getString(json, "advancement", "").trim(), standing, Json.getString(json, Json.RUNS, "").trim(), Math.max(0, Json.getInt(json, "looting", 0)), Json.getBoolean(json, "playerOnly", false), WhereRule.parseMember(json, WHERE));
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
            if (!MobStats.targets(rule.entities, mob, rule.includeVariants) || MobStats.targets(rule.except, mob, rule.includeVariants) || !rule.ranks.isEmpty() && !rule.ranks.contains(ContentRanks.rankOf(mob)) || !rule.where.met(mob.world, mob.getPosition())) { continue; }
            if (!rule.strip.isEmpty()) { strip(rule, drops); }
            for (MobDropsDef.Add add : rule.adds) {
                if (!applies(add, event.getSource(), drops, mob)) { continue; }
                ItemStack stack = add.item.copy();
                stack.setCount(add.count.pick(mob.getRNG()) + add.looting * event.getLootingLevel());
                if (stack.getCount() <= 0) { continue; }
                EntityItem drop = new EntityItem(mob.world, mob.posX, mob.posY, mob.posZ, stack);
                drop.setDefaultPickupDelay();
                drops.add(drop);
                run(add, event.getSource(), mob);
            }
        }
    }

    private static void run(MobDropsDef.Add add, DamageSource source, EntityLivingBase mob) {
        if (add.runs.isEmpty()) { return; }
        Entity by = source.getTrueSource();
        if (by instanceof EntityPlayer) { Functions.runAs(by, add.runs, "Mob drops"); }
        else { Functions.runAt(mob.world, mob.getPosition(), add.runs, "Mob drops"); }
    }

    private static void strip(MobDropsDef rule, List<EntityItem> drops) {
        for (Iterator<EntityItem> each = drops.iterator(); each.hasNext(); ) {
            ItemStack stack = each.next().getItem();
            if ((rule.stripTagged || !tagged(stack)) && any(rule.strip, stack)) { each.remove(); }
        }
    }

    private static boolean tagged(ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        return tag != null && (tag.getSize() > 1 || tag.getSize() == 1 && !tag.hasKey("Damage"));
    }

    private static boolean applies(MobDropsDef.Add add, DamageSource source, List<EntityItem> drops, EntityLivingBase mob) {
        for (EntityItem drop : drops) {
            if (any(add.unlessDropped, drop.getItem())) { return false; }
        }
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
