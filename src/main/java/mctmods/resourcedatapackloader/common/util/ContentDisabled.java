package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentDisabled {
    public static final Identifier TAG = ResourceDataPackLoader.id("disabled");
    public static final TagKey<Item> ITEMS = TagKey.create(Registries.ITEM, TAG);
    public static final TagKey<Block> BLOCKS = TagKey.create(Registries.BLOCK, TAG);
    public static final TagKey<Item> HIDDEN = TagKey.create(Registries.ITEM, ResourceDataPackLoader.id("hidden"));
    private static final String ITEM_TAGS = Registries.tagsDirPath(Registries.ITEM);
    private static final String BLOCK_TAGS = Registries.tagsDirPath(Registries.BLOCK);
    private static final String FLUID_TAGS = Registries.tagsDirPath(Registries.FLUID);
    private static final List<String> KEYS = List.of("requires", "hideOnly", "untag", "hideCategories", "fluids", "names", "namespaces", "tags", "dimensions", "bridges", "withPlacedForm");
    private static final ItemSelection SELECTION = new ItemSelection("Disabled", "disables");
    private static final List<Scoped> SCOPED = new CopyOnWriteArrayList<>();
    private static volatile List<Scoped> applied = List.of();
    private static final ItemSelection HIDE = new ItemSelection("Hidden", "hides");
    private static final ItemSelection UNTAG_ITEMS = new ItemSelection("Untagged", "untags");
    private static final ItemSelection UNTAG_FLUIDS = new ItemSelection("Untagged fluid", "untags");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final String EMPTY_TAG = "Empty Tag: ";
    private static final Set<Identifier> EMPTIED = ConcurrentHashMap.newKeySet();
    private static final Set<String> CATEGORIES = ConcurrentHashMap.newKeySet();
    private static volatile boolean active;
    private static volatile boolean bridges;
    private static volatile Set<Identifier> globalItems = Set.of();
    private static volatile Set<Identifier> globalBlocks = Set.of();
    private static volatile Set<Identifier> globalPlaced = Set.of();
    private static volatile Set<Identifier> allPlaced = Set.of();

    private ContentDisabled() {}

    public static boolean disabled(ItemStack stack) { return !stack.isEmpty() && stack.is(ITEMS); }

    public static boolean disabled(BlockState state) { return state.is(BLOCKS) || !allPlaced.isEmpty() && allPlaced.contains(BuiltInRegistries.BLOCK.getKey(state.getBlock())); }

    public static boolean disabled(ItemStack stack, Level level) { return disabled(stack) && applies(BuiltInRegistries.ITEM.getKey(stack.getItem()), level, true); }

    public static boolean disabled(BlockState state, Level level) { return disabled(state) && applies(BuiltInRegistries.BLOCK.getKey(state.getBlock()), level, false); }

    private static boolean applies(Identifier id, Level level, boolean items) {
        if (applied.isEmpty() || (items ? globalItems : globalBlocks).contains(id) || !items && globalPlaced.contains(id)) { return true; }
        boolean scoped = false;
        for (Scoped each : applied) {
            if (!each.ids(items).contains(id) && (items || !each.placed.contains(id))) { continue; }
            if (each.in(level)) { return true; }
            scoped = true;
        }
        return !scoped;
    }

    private static boolean allUnnamed() {
        if (!SELECTION.unnamed()) { return false; }
        for (Scoped each : SCOPED) {
            if (!each.selection.unnamed()) { return false; }
        }
        return true;
    }

    private static boolean tagged(Identifier tag) {
        if (SELECTION.tags().contains(tag)) { return true; }
        for (Scoped each : SCOPED) {
            if (each.selection.tags().contains(tag)) { return true; }
        }
        return false;
    }

    private static <T> Set<Identifier> resolve(ItemSelection selection, Map<Identifier, List<T>> built, boolean items) {
        Set<Identifier> ids = items ? selection.items() : selection.blocks();
        selection.tagged(built, ids, tag -> ContentLog.LOGGER.debug("Disabled tag {} is no {} tag", tag, items ? "item" : "block"));
        if (items) { selection.unknown(); }
        ids.addAll(selection.placed(items ? built : Map.of()));
        return ids;
    }

    private static <T> void placeForms(Map<Identifier, List<T>> itemTags) {
        globalPlaced = SELECTION.placed(itemTags);
        Set<Identifier> all = new LinkedHashSet<>(globalPlaced);
        for (Scoped each : SCOPED) {
            each.placed = each.selection.placed(itemTags);
            all.addAll(each.placed);
        }
        allPlaced = all;
    }

    public static boolean hidden(ItemStack stack) { return !stack.isEmpty() && stack.is(HIDDEN); }

    public static boolean none() { return !active; }

    public static Set<String> hiddenCategories() {
        reload();
        return Set.copyOf(CATEGORIES);
    }

    public static boolean bridges() { return bridges; }

    public static boolean emptied(Identifier tag) { return EMPTIED.contains(tag); }

    public static boolean emptiedTag(ItemStack stack) {
        if (!stack.is(Items.BARRIER)) { return false; }
        String name = stack.getHoverName().getString();
        if (!name.startsWith(EMPTY_TAG)) { return false; }
        Identifier tag = Identifier.tryParse(name.substring(EMPTY_TAG.length()));
        return tag != null && EMPTIED.contains(tag);
    }

    public static <T> void strip(String directory, Map<Identifier, List<T>> built, Function<Identifier, Optional<? extends T>> lookup) {
        boolean items = ITEM_TAGS.equals(directory);
        boolean fluids = FLUID_TAGS.equals(directory);
        if (!items && !fluids && !BLOCK_TAGS.equals(directory)) { return; }
        if (items) {
            EMPTIED.clear();
            active = false;
        }
        reload();
        if (fluids) {
            untag(built, UNTAG_FLUIDS, UNTAG_FLUIDS.fluids(), "fluid");
            return;
        }
        if (items) {
            untag(built, UNTAG_ITEMS, UNTAG_ITEMS.items(), "item");
            hide(built, lookup);
            placeForms(built);
        }
        if (allUnnamed()) { return; }
        Set<Identifier> global = resolve(SELECTION, built, items);
        Set<Identifier> ids = new LinkedHashSet<>(global);
        for (Scoped each : SCOPED) {
            Set<Identifier> own = resolve(each.selection, built, items);
            each.set(items, own);
            ids.addAll(own);
        }
        applied = List.copyOf(SCOPED);
        if (items) { globalItems = global; }
        else { globalBlocks = global; }
        List<T> values = new ArrayList<>();
        for (Identifier id : ids) { lookup.apply(id).ifPresent(values::add); }
        rebuild(built, ids, items);
        built.put(TAG, ImmutableSet.copyOf(values).asList());
        if (items) { active = true; }
        Summary.info(items ? "disabled.items" : "disabled.blocks", "Disabled " + values.size() + (items ? " item(s)" : " block(s)"));
    }

    private static <T> void untag(Map<Identifier, List<T>> built, ItemSelection selection, Set<Identifier> ids, String kind) {
        if (selection.unnamed()) { return; }
        selection.tagged(built, ids, tag -> ContentLog.LOGGER.debug("Untagged tag {} is no {} tag", tag, kind));
        int removed = 0;
        for (Map.Entry<Identifier, List<T>> entry : built.entrySet()) {
            List<T> kept = entry.getValue().stream().filter(value -> !ids.contains(ItemSelection.id(value))).toList();
            removed += entry.getValue().size() - kept.size();
            entry.setValue(kept);
        }
        Summary.info("untagged." + kind + "s", "Removed " + removed + " tag entry/entries for untagged " + kind + "s");
    }

    private static <T> void hide(Map<Identifier, List<T>> built, Function<Identifier, Optional<? extends T>> lookup) {
        if (HIDE.unnamed()) { return; }
        Set<Identifier> ids = HIDE.items();
        HIDE.tagged(built, ids, tag -> ContentLog.LOGGER.debug("Hidden tag {} is no item tag", tag));
        HIDE.unknown();
        ids.addAll(HIDE.placed(built));
        List<T> values = new ArrayList<>();
        for (Identifier id : ids) { lookup.apply(id).ifPresent(values::add); }
        built.put(HIDDEN.location(), ImmutableSet.copyOf(values).asList());
        Summary.info("hidden", "Hid " + values.size() + " item(s) in JEI");
    }

    private static <T> void rebuild(Map<Identifier, List<T>> built, Set<Identifier> ids, boolean items) {
        for (Map.Entry<Identifier, List<T>> entry : built.entrySet()) {
            ImmutableSet.Builder<T> kept = ImmutableSet.builder();
            if (!tagged(entry.getKey())) {
                for (T value : entry.getValue()) {
                    if (!ids.contains(ItemSelection.id(value))) { kept.add(value); }
                }
            }
            ImmutableSet<T> left = kept.build();
            if (items && left.isEmpty() && !entry.getValue().isEmpty()) { EMPTIED.add(entry.getKey()); }
            entry.setValue(left.asList());
        }
    }

    public static synchronized void reload() {
        if (!GENERATION.stale()) { return; }
        SELECTION.clear();
        SCOPED.clear();
        HIDE.clear();
        UNTAG_ITEMS.clear();
        UNTAG_FLUIDS.clear();
        CATEGORIES.clear();
        bridges = false;
        if (!Config.content.disabled()) { return; }
        Json.eachFile(PackManager.DISABLED, "disabled file", ContentDisabled::read);
    }

    private static void read(Identifier key, String contents) {
        JsonObject json = Json.object(key, contents, "disabled file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
        selection(key, json).read(json, key);
        UNTAG_ITEMS.readNames(Json.strings(json, "untag"), key);
        UNTAG_FLUIDS.readNames(Json.strings(json, "fluids"), key);
        CATEGORIES.addAll(Json.strings(json, "hideCategories"));
        if (Json.getBoolean(json, "bridges", false)) { bridges = true; }
    }

    private static ItemSelection selection(Identifier key, JsonObject json) {
        if (Json.getBoolean(json, "hideOnly", false)) {
            VanillaClients.clientDrawn("Disabled file " + key, "hideOnly");
            return HIDE;
        }
        List<String> dimensions = CardPlace.dimensionIds(Json.strings(json, "dimensions"));
        if (dimensions.isEmpty()) { return SELECTION; }
        Scoped scoped = new Scoped(dimensions);
        SCOPED.add(scoped);
        return scoped.selection;
    }

    private static final class Scoped {
        private final ItemSelection selection = new ItemSelection("Disabled", "disables");
        private final List<String> dimensions;
        private volatile Set<Identifier> items = Set.of();
        private volatile Set<Identifier> blocks = Set.of();
        private volatile Set<Identifier> placed = Set.of();

        private Scoped(List<String> dimensions) { this.dimensions = dimensions; }

        private boolean in(Level level) { return !WorldWhere.outsideDimensions(level, dimensions); }

        private Set<Identifier> ids(boolean forItems) { return forItems ? items : blocks; }

        private void set(boolean forItems, Set<Identifier> ids) {
            if (forItems) { items = ids; }
            else { blocks = ids; }
        }
    }
}
