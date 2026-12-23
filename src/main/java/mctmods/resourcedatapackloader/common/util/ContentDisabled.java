package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public final class ContentDisabled {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("requires", "hideOnly", "untag", "hideCategories", "fluids", "names", "namespaces", "oreDict", "dimensions", "bridges", "withPlacedForm"));
    private static final ItemSelection SELECTION = new ItemSelection("Disabled", "disables");
    private static final List<Scoped> SCOPED = new ArrayList<>();
    private static final ItemSelection HIDDEN = new ItemSelection("Hidden", "hides");
    private static final ItemSelection UNTAGGED = new ItemSelection("Untagged", "untags");
    private static final Set<String> HIDDEN_CATEGORIES = new LinkedHashSet<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static boolean bridges;

    private ContentDisabled() {}

    public static boolean bridges() { return bridges; }

    public static void load() {
        if (!GENERATION.stale()) { return; }
        bridges = false;
        SELECTION.clear();
        SCOPED.clear();
        HIDDEN.clear();
        UNTAGGED.clear();
        HIDDEN_CATEGORIES.clear();
        if (!Config.content.disabled) { return; }
        Json.eachFile(PackManager.DISABLED, "disabled file", ContentDisabled::read);
        resolveHidden();
        resolveUntagged();
        if (SELECTION.unnamed() && SCOPED.isEmpty()) { return; }
        SELECTION.resolve();
        for (Scoped scoped : SCOPED) { scoped.selection.resolve(); }
        if (!any()) { return; }
        int items = SELECTION.itemCount();
        int variants = SELECTION.variantCount();
        int blocks = SELECTION.blockCount();
        for (Scoped scoped : SCOPED) {
            items += scoped.selection.itemCount();
            variants += scoped.selection.variantCount();
            blocks += scoped.selection.blockCount();
        }
        Summary.info("disabled", "Disabled " + items + " item(s), " + variants + " item variant(s) and " + blocks + " block(s)");
    }

    private static void resolveHidden() {
        if (HIDDEN.unnamed()) { return; }
        HIDDEN.resolve();
        Summary.info("hidden", "Hid " + HIDDEN.itemCount() + " item(s) and " + HIDDEN.variantCount() + " item variant(s) in JEI");
    }

    private static void resolveUntagged() {
        if (UNTAGGED.unnamed()) { return; }
        UNTAGGED.resolve();
    }

    public static Set<String> hiddenCategories() { return Collections.unmodifiableSet(HIDDEN_CATEGORIES); }

    public static boolean any() {
        if (SELECTION.any()) { return true; }
        for (Scoped scoped : SCOPED) {
            if (scoped.selection.any()) { return true; }
        }
        return false;
    }

    public static boolean anyHidden() { return HIDDEN.any(); }

    public static boolean anyUntagged() { return UNTAGGED.any(); }

    public static boolean untagged(ItemStack stack) { return UNTAGGED.matches(stack); }

    public static void eachHidden(Consumer<ItemStack> sink) { HIDDEN.eachStack(sink); }

    public static Set<String> oreNames() {
        if (SCOPED.isEmpty()) { return SELECTION.oreNames(); }
        Set<String> names = new LinkedHashSet<>(SELECTION.oreNames());
        for (Scoped scoped : SCOPED) { names.addAll(scoped.selection.oreNames()); }
        return names;
    }

    public static boolean disabled(ItemStack stack) {
        if (SELECTION.matches(stack)) { return true; }
        for (Scoped scoped : SCOPED) {
            if (scoped.selection.matches(stack)) { return true; }
        }
        return false;
    }

    public static boolean disabled(Block block) {
        if (SELECTION.matches(block)) { return true; }
        for (Scoped scoped : SCOPED) {
            if (scoped.selection.matches(block)) { return true; }
        }
        return false;
    }

    public static boolean disabled(ItemStack stack, World world) {
        if (SELECTION.matches(stack)) { return true; }
        for (Scoped scoped : SCOPED) {
            if (scoped.in(world) && scoped.selection.matches(stack)) { return true; }
        }
        return false;
    }

    public static boolean disabled(Block block, World world) {
        if (SELECTION.matches(block)) { return true; }
        for (Scoped scoped : SCOPED) {
            if (scoped.in(world) && scoped.selection.matches(block)) { return true; }
        }
        return false;
    }

    public static void eachStack(Consumer<ItemStack> sink) {
        SELECTION.eachStack(sink);
        for (Scoped scoped : SCOPED) { scoped.selection.eachStack(sink); }
    }

    private static void read(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "disabled file");
        if (json == null) { return; }
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        if (Json.getBoolean(json, "bridges", false)) { bridges = true; }
        selection(key, json).read(json, key);
        UNTAGGED.readNames(Json.strings(json, "untag"), key);
        HIDDEN_CATEGORIES.addAll(Json.strings(json, "hideCategories"));
    }

    private static ItemSelection selection(ResourceLocation key, JsonObject json) {
        if (Json.getBoolean(json, "hideOnly", false)) {
            VanillaClients.clientDrawn("Disabled file " + key, "hideOnly");
            return HIDDEN;
        }
        List<String> dimensions = Json.strings(json, "dimensions");
        if (dimensions.isEmpty()) { return SELECTION; }
        Scoped scoped = new Scoped(dimensions);
        SCOPED.add(scoped);
        return scoped.selection;
    }

    private static final class Scoped {
        private final ItemSelection selection = new ItemSelection("Disabled", "disables");
        private final List<String> dimensions;

        private Scoped(List<String> dimensions) { this.dimensions = dimensions; }

        private boolean in(World world) { return WorldWhere.inDimensions(world, dimensions); }
    }
}
