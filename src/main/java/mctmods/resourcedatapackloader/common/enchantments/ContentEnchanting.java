package mctmods.resourcedatapackloader.common.enchantments;

import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemNeed;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserItemNeeds;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.TableMath;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantable;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;

public final class ContentEnchanting {
    private static final String ENCHANTMENT = "enchantment";
    private static final String MATCH = "match";
    private static final String ENCHANTABLE = "enchantable";
    private static final String ENCHANTABILITY = "enchantability";
    private static final String ENCHANTMENTS = "enchantments";
    private static final String SHELF_CAP = "shelfCap";
    private static final String SHELF_POWER = "shelfPower";
    private static final String KEEP_LAPIS = "keepLapis";
    private static final List<String> SHAPE_KEYS = List.of("requires", ENCHANTMENT, "minLevel", "maxLevel", "off", "weight");
    private static final List<String> FIT_KEYS = List.of("requires", MATCH, ENCHANTABLE, ENCHANTMENTS, ENCHANTABILITY);
    private static final List<String> TABLE_KEYS = tableKeys();
    private static final float MOST_SHELF_POWER = 16.0F;
    private static final Map<Identifier, TableMath.Shape> SHAPES = new HashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<Fit> FITS = new ArrayList<>();
    private static final List<ItemNeed> GATES = new ArrayList<>();
    private static final Map<Identifier, Identifier> NAMED = new HashMap<>();
    private static int shelfCap = TableMath.VANILLA_SHELF_CAP;
    private static float shelfPower = 1.0F;
    private static boolean keepLapis;
    private static volatile boolean checked;

    private ContentEnchanting() {}

    private static List<String> tableKeys() {
        List<String> keys = new ArrayList<>(List.of("requires", "enchantLevels", "enchantCosts", "lapisCosts", SHELF_CAP, SHELF_POWER, KEEP_LAPIS));
        keys.addAll(ContentParserItemNeeds.GATE_KEYS);
        return List.copyOf(keys);
    }

    private record Fit(ItemMatch match, @Nullable Boolean enchantable, int enchantability, @Nullable Set<Identifier> allowed) {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        SHAPES.clear();
        FITS.clear();
        GATES.clear();
        NAMED.clear();
        checked = false;
        shelfCap = TableMath.VANILLA_SHELF_CAP;
        shelfPower = 1.0F;
        keepLapis = false;
        AnvilCosts.resetTable();
        if (Config.data.enchantingOff()) { return; }
        Json.eachFile(PackManager.ENCHANTING, "enchanting file", (key, contents) -> {
            JsonObject json = Json.object(key, contents, "enchanting file");
            if (json == null || !ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
            if (json.has(ENCHANTMENT)) { shape(key, json); }
            else if (json.has(MATCH)) { fit(key, json); }
            else { table(key, json); }
        });
        boolean opening = false;
        for (Fit fit : FITS) { opening |= Boolean.TRUE.equals(fit.enchantable); }
        AnvilCosts.serveOpening(opening);
        if (!SHAPES.isEmpty()) { Summary.info("enchanting", "Loaded table settings for " + SHAPES.size() + " enchantment(s)"); }
        if (!FITS.isEmpty()) { Summary.info("enchanting", "Loaded " + FITS.size() + " enchanting table item rule(s)"); }
        if (AnvilCosts.levels().length > 0) { Summary.info("enchanting", "The enchanting table asks for levels " + Arrays.toString(AnvilCosts.levels())); }
        if (AnvilCosts.servedPaid().length > 0) { Summary.info("enchanting", "The enchanting table takes levels " + Arrays.toString(AnvilCosts.servedPaid())); }
        if (AnvilCosts.servedLapis().length > 0) { Summary.info("enchanting", "The enchanting table takes lapis " + Arrays.toString(AnvilCosts.servedLapis())); }
        if (shelfCap != TableMath.VANILLA_SHELF_CAP || shelfPower != 1.0F) { Summary.info("enchanting", "Bookshelves count up to " + shelfCap + " power at " + shelfPower + " each"); }
        if (keepLapis) { Summary.info("enchanting", "Lapis placed in the enchanting table stays there when the screen closes"); }
    }

    @Nullable private static Identifier named(Identifier key, String named) {
        Identifier id = named.isEmpty() ? null : Identifier.tryParse(named);
        if (id == null) { ContentLog.LOGGER.error("Enchanting file {} names the enchantment '{}', which is not a valid name, ignoring it", key, named); }
        else { NAMED.putIfAbsent(id, key); }
        return id;
    }

    private static void shape(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", SHAPE_KEYS);
        Identifier enchantment = named(key, Json.text(json, ENCHANTMENT, ""));
        if (enchantment == null) { return; }
        int least = whole(key, json, "minLevel", 1);
        int most = whole(key, json, "maxLevel", 1);
        if (most > 0 && least > most) {
            ContentLog.LOGGER.error("Enchanting file {} sets minLevel {} above maxLevel {}, so the vanilla levels are used", key, least, most);
            least = 0;
            most = 0;
        }
        SHAPES.put(enchantment, new TableMath.Shape(Json.getBoolean(json, "off", false), whole(key, json, "weight", 1), least, most));
    }

    private static void fit(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FIT_KEYS);
        ItemMatch match = ItemMatch.parse(key, Json.text(json, MATCH, ""));
        if (match == null) { return; }
        Boolean enchantable = json.has(ENCHANTABLE) ? Json.getBoolean(json, ENCHANTABLE, true) : null;
        Set<Identifier> allowed = null;
        if (json.has(ENCHANTMENTS)) {
            allowed = new LinkedHashSet<>();
            for (String each : Json.strings(json, ENCHANTMENTS)) {
                Identifier enchantment = named(key, each);
                if (enchantment != null) { allowed.add(enchantment); }
            }
        }
        FITS.add(new Fit(match, enchantable, whole(key, json, ENCHANTABILITY, 1), allowed));
    }

    private static void table(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", TABLE_KEYS);
        ItemNeed need = ContentParserItemNeeds.gate("Enchanting file " + key, json);
        if (need != null) { GATES.add(need); }
        int[] levels = perSlot(key, json, "enchantLevels", 1);
        if (levels != null) { AnvilCosts.serveLevels(levels); }
        int[] paid = perSlot(key, json, "enchantCosts", 0);
        if (paid != null) {
            AnvilCosts.servePaid(paid);
            VanillaClients.clientDrawn("Enchanting file " + key, "enchantCosts");
        }
        int[] lapis = perSlot(key, json, "lapisCosts", 1);
        if (lapis != null) {
            AnvilCosts.serveLapis(lapis);
            VanillaClients.clientDrawn("Enchanting file " + key, "lapisCosts");
        }
        int cap = whole(key, json, SHELF_CAP, 0);
        if (cap >= 0) { shelfCap = cap; }
        if (json.has(SHELF_POWER)) { shelfPower = Json.ranged(json, SHELF_POWER, 1.0F, 0.0F, MOST_SHELF_POWER, key); }
        if (json.has(KEEP_LAPIS)) { keepLapis = Json.getBoolean(json, KEEP_LAPIS, false); }
    }

    private static int whole(Identifier key, JsonObject json, String name, int least) {
        if (!json.has(name)) { return -1; }
        JsonElement held = json.get(name);
        Integer value = Json.whole(held, least, AnvilCosts.HIGHEST);
        if (value != null) { return value; }
        ContentLog.LOGGER.error("Enchanting file {} gives {} the value {}, which is not a whole number from {} to {}, ignoring it", key, name, held, least, AnvilCosts.HIGHEST);
        return -1;
    }

    @Nullable private static int[] perSlot(Identifier key, JsonObject json, String name, int least) {
        if (!json.has(name)) { return null; }
        JsonElement held = json.get(name);
        if (!held.isJsonArray() || held.getAsJsonArray().size() != AnvilCosts.SLOTS) {
            ContentLog.LOGGER.error("Enchanting file {} gives {} something other than a list of {} numbers, one for each enchanting table slot, ignoring it", key, name, AnvilCosts.SLOTS);
            return null;
        }
        int[] values = new int[AnvilCosts.SLOTS];
        for (int slot = 0; slot < AnvilCosts.SLOTS; slot++) {
            JsonElement each = held.getAsJsonArray().get(slot);
            if (!each.isJsonPrimitive() || !each.getAsJsonPrimitive().isNumber() || each.getAsInt() < least || each.getAsInt() > AnvilCosts.HIGHEST) {
                ContentLog.LOGGER.error("Enchanting file {} gives {} the value {} for slot {}, which is not a whole number from {} to {}, ignoring it", key, name, each, slot + 1, least, AnvilCosts.HIGHEST);
                return null;
            }
            values[slot] = each.getAsInt();
        }
        return values;
    }

    private static void check(HolderGetter<Enchantment> registry) {
        if (checked) { return; }
        checked = true;
        NAMED.entrySet().stream().filter(entry -> registry.get(ResourceKey.create(Registries.ENCHANTMENT, entry.getKey())).isEmpty()).forEach(entry -> ContentLog.LOGGER.error("Enchanting file {} names the enchantment '{}', which this world does not have, so nothing uses it", entry.getValue(), entry.getKey()));
    }

    @Nullable private static Fit fitOf(ItemStack stack) { return FITS.isEmpty() ? null : ItemMatch.pick(FITS, Fit::match, stack); }

    public static boolean enchantable(ItemStack stack, boolean vanilla) {
        Fit fit = fitOf(stack);
        return fit == null || fit.enchantable == null ? vanilla : fit.enchantable;
    }

    public static boolean keepLapis() { return keepLapis; }

    public static boolean usableBy(ServerPlayer player) {
        for (ItemNeed need : GATES) {
            if (!need.met(player)) { return false; }
        }
        return true;
    }

    private static int enchantability(ItemStack stack, @Nullable Fit fit) {
        if (fit != null && fit.enchantability >= 0) { return fit.enchantability; }
        Enchantable held = stack.get(DataComponents.ENCHANTABLE);
        return held == null ? 0 : held.value();
    }

    @Nullable public static Integer level(RandomSource rand, int slot, int power, ItemStack stack) {
        Fit fit = fitOf(stack);
        boolean shelves = shelfCap != TableMath.VANILLA_SHELF_CAP || shelfPower != 1.0F;
        if (!shelves && (fit == null || fit.enchantability < 0)) { return null; }
        int counted = shelfPower == 1.0F ? power : Math.round(power * shelfPower);
        return TableMath.level(rand, slot, counted, enchantability(stack, fit), shelfCap);
    }

    @Nullable public static List<EnchantmentInstance> rolled(HolderGetter.Provider access, RandomSource rand, int seed, int slot, ItemStack stack, int level) {
        Fit fit = fitOf(stack);
        if (SHAPES.isEmpty() && (fit == null || fit.enchantability < 0 && fit.allowed == null)) { return null; }
        HolderGetter<Enchantment> registry = access.lookupOrThrow(Registries.ENCHANTMENT);
        check(registry);
        List<Holder<Enchantment>> held = registry.get(EnchantmentTags.IN_ENCHANTING_TABLE).map(tag -> tag.stream().toList()).orElse(List.of());
        return TableMath.forSlot(rand, seed, slot, stack, level, enchantability(stack, fit), held, fit == null ? null : fit.allowed, SHAPES);
    }
}
