package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMatchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AmountDef;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptLootRoll;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.util.loot.Experience;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.WebBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class BlockDrops extends LootModifier {
    private static final String DROPS = "drops";
    private static final String REPLACE = "replace";
    private static final String ITEM = "item";
    private static final String COUNT = "count";
    private static final String CHANCE = "chance";
    private static final String FORTUNE = "fortune";
    private static final String SILK_TOUCH = "silkTouch";
    private static final String EXPERIENCE = "experience";
    private static final String ADVANCEMENT = "advancement";
    private static final String EITHER = "either";
    private static final String ONLY = "only";
    private static final String NEVER = "never";
    private static final String ONCE = "once";
    private static final String PER = "per";
    private static final String GRANT = "grant";
    private static final String PLAYER = "player";
    private static final String WHERE = "where";
    private static final String WHEN = "when";
    private static final String LABEL = "Block drops";
    private static final List<String> RULE_KEYS = Lists.plus(List.of("requires", "block", "meta", "properties", REPLACE, DROPS, ONCE, ADVANCEMENT, Json.RUNS, "team", "notTeam", "anyTeam", "tag", "objective", "scoreAtLeast", "scoreOf", "dietAtLeast", "dietCount", "luckAtLeast", "luckAtMost", WHERE, WHEN), ScriptRef.KEYS);
    private static final List<String> DROP_KEYS = List.of(ITEM, EXPERIENCE, COUNT, CHANCE, FORTUNE, SILK_TOUCH);
    private static final List<String> ONCE_KEYS = List.of(PER, GRANT);
    public static final MapCodec<BlockDrops> CODEC = RecordCodecBuilder.mapCodec(instance -> codecStart(instance).apply(instance, BlockDrops::new));
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> REGISTER = DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, ResourceDataPackLoader.MOD_ID);
    private static final Map<Block, List<Rule>> BY_BLOCK = new HashMap<>();
    private static final List<TagRule> BY_TAG = new ArrayList<>();
    private static final Set<ResourceLocation> MISSING = new HashSet<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    static { REGISTER.register("block_drops", () -> CODEC); }

    public BlockDrops(LootItemCondition[] conditions) { super(conditions); }

    @Override @Nonnull public MapCodec<? extends IGlobalLootModifier> codec() { return CODEC; }

    private record Rule(ResourceLocation key, @Nullable List<BlockState> states, boolean replace, String advancement, Standing standing, String grant, RunSpec runs, List<Drop> drops, WhereRule where, @Nullable CardWhen when) {}

    private record TagRule(TagKey<Block> tag, Map<String, String> properties, Rule rule) {}

    private record Drop(ItemStack item, boolean experience, AmountDef count, float chance, int fortune, String silkTouch) {}

    public interface DropSink {
        void accept(ItemStack item, String block, float chance);
    }

    public static void eachDrop(DropSink sink) {
        if (Config.data.blockDropsOff()) { return; }
        if (GENERATION.stale()) { reload(); }
        for (Map.Entry<Block, List<Rule>> entry : BY_BLOCK.entrySet()) {
            String block = BuiltInRegistries.BLOCK.getKey(entry.getKey()).toString();
            for (Rule rule : entry.getValue()) { eachDrop(rule, block, sink); }
        }
        for (TagRule tag : BY_TAG) { eachDrop(tag.rule(), "a tagged block", sink); }
    }

    private static void eachDrop(Rule rule, String block, DropSink sink) {
        for (Drop drop : rule.drops()) {
            if (!drop.experience() && !drop.item().isEmpty()) { sink.accept(drop.item(), block, drop.chance()); }
        }
    }

    private static void reload() {
        int[] count = new int[1];
        GENERATION.load(!Config.data.blockDropsOff(), () -> {
            BY_BLOCK.clear();
            BY_TAG.clear();
            MISSING.clear();
        }, PackManager.BLOCK_DROPS, "block drops", (key, json) -> read(key, json, count), () -> {
            if (count[0] > 0) { Summary.info("loot.blockdrops", "Loaded " + count[0] + " block drop rule(s) across " + BY_BLOCK.size() + " block(s)" + (BY_TAG.isEmpty() ? "" : " and " + BY_TAG.size() + " tag rule(s)")); }
        });
    }

    private static void read(ResourceLocation key, JsonObject json, int[] count) {
        Json.unknownKeys(json, "the top level", RULE_KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String name = Json.required(json, "block", key, "Block drops {} names no block, ignoring it");
        if (name.isEmpty()) { return; }
        if (name.startsWith("#")) {
            ResourceLocation id = ResourceLocation.tryParse(name.substring(1).trim());
            if (id == null) {
                ContentLog.LOGGER.error("Block drops {} names tag '{}', which is not a valid tag id, ignoring it", key, name);
                return;
            }
            Rule rule = rule(key, json, null);
            if (rule == null) { return; }
            BY_TAG.add(new TagRule(TagKey.create(Registries.BLOCK, id), Json.map(json, "properties"), rule));
            count[0]++;
            return;
        }
        BlockMatchDef match = ContentParser.matchOf(key, json);
        if (match == null) { return; }
        Block block = Registered.find(BuiltInRegistries.BLOCK, match.block());
        if (block == null) {
            ContentLog.LOGGER.error("Block drops {} names block '{}', which nothing registers, ignoring it", key, match.block());
            return;
        }
        Rule rule = rule(key, json, match.properties().isEmpty() ? null : ContentStates.matching(block, match.properties(), key));
        if (rule == null) { return; }
        BY_BLOCK.computeIfAbsent(block, k -> new ArrayList<>()).add(rule);
        count[0]++;
    }

    @Nullable private static Rule rule(ResourceLocation key, JsonObject json, @Nullable List<BlockState> states) {
        ScriptRef script = ScriptRef.read(key, json);
        if (script == null && Json.missing(json, DROPS, key, "Block drops {} has no drops, ignoring it")) { return null; }
        List<Drop> drops = new ArrayList<>();
        if (json.has(DROPS)) {
            for (JsonObject element : Json.objectsOrSkip(Json.getJsonArray(json, DROPS), "A drop in {} is not an object, skipping it", key)) {
                Drop drop = drop(key, element);
                if (drop != null) { drops.add(drop); }
            }
        }
        if (drops.isEmpty() && script == null) {
            ContentLog.LOGGER.error("Block drops {} has no usable drop, ignoring it", key);
            return null;
        }
        String grant = grant(key, json);
        if (grant == null) { return null; }
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("Block drops {} sets only one of objective and scoreAtLeast, so it leaves the score condition out", key);
            standing = standing.withoutScore();
        }
        return new Rule(key, states, Json.getBoolean(json, REPLACE, false), Json.getString(json, ADVANCEMENT, "").trim(), standing, grant, RunSpec.of(Json.getString(json, Json.RUNS, ""), script), drops, WhereRule.parseMember(json, WHERE), json.has(WHEN) ? CardParser.when(Json.object(json, WHEN), key, LABEL) : null);
    }

    @Nullable private static String grant(ResourceLocation key, JsonObject json) {
        if (!json.has(ONCE)) { return ""; }
        if (!json.get(ONCE).isJsonObject()) {
            ContentLog.LOGGER.error("Block drops {} has a 'once' that is not an object, ignoring it", key);
            return null;
        }
        JsonObject once = json.getAsJsonObject(ONCE);
        Json.unknownKeys(once, ONCE, ONCE_KEYS);
        String grant = Json.getString(once, GRANT, "").trim();
        if (!PLAYER.equals(Settings.lower(Json.getString(once, PER, ""))) || grant.isEmpty()) {
            ContentLog.LOGGER.error("Block drops {} 'once' needs per \"player\" and a grant, ignoring it", key);
            return null;
        }
        return grant;
    }

    @Nullable private static Drop drop(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, DROPS, DROP_KEYS);
        boolean experience = json.has(EXPERIENCE);
        ItemStack item = experience ? ItemStack.EMPTY : ContentStacks.parse(key, Json.getString(json, ITEM, ""), 1);
        if (!experience && item.isEmpty()) { return null; }
        AmountDef count = Experience.amount(key, json, experience ? EXPERIENCE : COUNT);
        if (count == null) { return null; }
        String silkTouch = Settings.lower(Json.getString(json, SILK_TOUCH, EITHER));
        if (!EITHER.equals(silkTouch) && !ONLY.equals(silkTouch) && !NEVER.equals(silkTouch)) {
            ContentLog.LOGGER.error("Drop silkTouch '{}' in {} is not either, only or never, skipping the drop", silkTouch, key);
            return null;
        }
        return new Drop(item, experience, count, Json.clamped(json, CHANCE, 1.0F, 0.0F, 1.0F), Math.max(0, Json.getInt(json, FORTUNE, 0)), silkTouch);
    }

    @Override @Nonnull protected ObjectArrayList<ItemStack> doApply(@Nonnull ObjectArrayList<ItemStack> generatedLoot, @Nonnull LootContext context) {
        ObjectArrayList<ItemStack> loot = rolled(generatedLoot, context);
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (origin != null && context.hasParam(LootContextParams.BLOCK_STATE)) { ScriptEventHandlers.harvestDrops(context.getLevel(), BlockPos.containing(origin), loot); }
        loot.removeIf(ContentDisabled::disabled);
        return loot;
    }

    private static ObjectArrayList<ItemStack> rolled(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
        if (Config.data.blockDropsOff()) { return generatedLoot; }
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (state == null || origin == null) { return generatedLoot; }
        if (GENERATION.stale()) { reload(); }
        List<Rule> rules = rulesFor(state);
        if (rules == null) { return generatedLoot; }
        Player player = context.getParamOrNull(LootContextParams.THIS_ENTITY) instanceof Player held ? held : null;
        roll(rules, generatedLoot, state, context.getLevel(), BlockPos.containing(origin), player, context.getParamOrNull(LootContextParams.TOOL), context.getParamOrNull(LootContextParams.EXPLOSION_RADIUS), context.getRandom(), false);
        return generatedLoot;
    }

    public static List<ItemStack> prospected(BlockState state, ServerLevel level, BlockPos pos, Player player, ItemStack tool) {
        ObjectArrayList<ItemStack> dropped = new ObjectArrayList<>();
        if (Config.data.blockDropsOff()) { return dropped; }
        if (GENERATION.stale()) { reload(); }
        List<Rule> rules = rulesFor(state);
        if (rules == null) { return dropped; }
        roll(rules, dropped, state, level, pos, player, tool, null, level.getRandom(), true);
        return dropped;
    }

    @Nullable private static List<Rule> rulesFor(BlockState state) {
        List<Rule> direct = BY_BLOCK.get(state.getBlock());
        if (BY_TAG.isEmpty()) { return direct; }
        List<Rule> found = null;
        for (TagRule tag : BY_TAG) {
            if (!state.is(tag.tag()) || !fits(state, tag.properties())) { continue; }
            if (found == null) { found = direct == null ? new ArrayList<>() : new ArrayList<>(direct); }
            found.add(tag.rule());
        }
        return found == null ? direct : found;
    }

    private static boolean fits(BlockState state, Map<String, String> properties) {
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            Property<?> property = state.getBlock().getStateDefinition().getProperty(entry.getKey());
            if (property == null || !property.getValue(entry.getValue()).map(value -> value.equals(state.getValue(property))).orElse(false)) { return false; }
        }
        return true;
    }

    private static boolean open(@Nullable Player player, Rule rule) {
        if (!(player instanceof ServerPlayer earner) || player instanceof FakePlayer) { return false; }
        if (!Advancements.defined(earner.server, rule.grant())) {
            if (MISSING.add(rule.key())) { ContentLog.LOGGER.error("Block drops {} grants the advancement {}, which no pack provides, so the rule is skipped", rule.key(), rule.grant()); }
            return false;
        }
        return !Advancements.has(earner, rule.grant());
    }

    private static void run(Rule rule, ServerLevel level, BlockPos pos, BlockState state, @Nullable Player player, ObjectArrayList<ItemStack> generatedLoot) {
        Map<String, Object> bindings = new HashMap<>();
        bindings.put(ScriptEvents.DROPS, ScriptLootRoll.over(generatedLoot));
        bindings.put(ScriptEvents.STATE, state);
        bindings.put(ScriptEvents.POS, pos);
        if (rule.runs().runCancels(level, player, pos, LABEL, bindings)) { generatedLoot.clear(); }
    }

    private static boolean skipped(Rule rule, ServerLevel level, BlockPos pos, @Nullable Player player) {
        if (rule.when() == null) { return false; }
        return player instanceof ServerPlayer judged ? rule.when().fails(judged, pos) : rule.when().failsAt(level, pos);
    }

    private static void roll(List<Rule> rules, ObjectArrayList<ItemStack> generatedLoot, BlockState state, ServerLevel level, BlockPos pos, @Nullable Player player, @Nullable ItemStack tool, @Nullable Float radius, RandomSource random, boolean prospecting) {
        boolean silk = silk(state, level, pos, player, tool);
        int fortuneLevel = silk || tool == null ? 0 : level(level, tool, Enchantments.FORTUNE);
        Set<String> grants = null;
        for (Rule rule : rules) {
            if (rule.states() != null && !rule.states().contains(state) || !rule.where().met(level, pos)) { continue; }
            if (!rule.advancement().isEmpty() && !Advancements.has(player, rule.advancement())) { continue; }
            if (rule.standing().any() && !(player instanceof ServerPlayer standingPlayer && rule.standing().met(standingPlayer))) { continue; }
            if (!rule.grant().isEmpty() && !open(player, rule)) { continue; }
            if (skipped(rule, level, pos, player)) { continue; }
            if (rule.replace()) { generatedLoot.clear(); }
            for (Drop drop : rule.drops()) {
                if (ONLY.equals(drop.silkTouch()) && !silk) { continue; }
                if (NEVER.equals(drop.silkTouch()) && silk) { continue; }
                if (drop.chance() < 1.0F && random.nextFloat() >= drop.chance()) { continue; }
                int count = drop.count().pick(random);
                if (drop.fortune() > 0 && fortuneLevel > 0) { count += random.nextInt(drop.fortune() * fortuneLevel + 1); }
                if (count <= 0) { continue; }
                if (drop.experience()) {
                    if (!prospecting) { Experience.spawn(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, count); }
                    continue;
                }
                if (prospecting || radius != null && random.nextFloat() > 1.0F / radius) { continue; }
                generatedLoot.add(drop.item().copyWithCount(count));
            }
            run(rule, level, pos, state, player, generatedLoot);
            if (rule.grant().isEmpty()) { continue; }
            if (grants == null) { grants = new LinkedHashSet<>(); }
            grants.add(rule.grant());
        }
        if (grants != null && player instanceof ServerPlayer earner) {
            for (String grant : grants) { Advancements.grant(earner, grant, "Block drops"); }
        }
    }

    private static boolean silk(BlockState state, ServerLevel level, BlockPos pos, @Nullable Player player, @Nullable ItemStack tool) { return player != null && tool != null && level(level, tool, Enchantments.SILK_TOUCH) > 0 && silkHarvests(state, level, pos); }

    private static boolean silkHarvests(BlockState state, ServerLevel level, BlockPos pos) {
        Block block = state.getBlock();
        if (block instanceof IronBarsBlock || block instanceof WebBlock || block instanceof EnderChestBlock) { return true; }
        return !state.hasBlockEntity() && Block.isShapeFullBlock(block.defaultBlockState().getShape(level, pos));
    }

    static int level(ServerLevel level, ItemStack tool, ResourceKey<Enchantment> enchantment) { return level.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolder(enchantment).map(tool::getEnchantmentLevel).orElse(0); }
}
