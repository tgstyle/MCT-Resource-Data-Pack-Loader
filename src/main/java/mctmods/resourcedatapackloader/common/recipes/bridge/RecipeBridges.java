package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.recipes.BridgeRewrites;
import mctmods.resourcedatapackloader.common.recipes.BridgeSwaps;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;

public final class RecipeBridges {
    private static final String SHIPPED_NAMESPACE = "rdplbridges";
    private static final String SHIPPED_FOLDER = "assets/" + SHIPPED_NAMESPACE + "/" + PackManager.RECIPE_BRIDGES;
    private static final String JSON_END = ".json";
    private static final Map<String, RecipeBridge> BRIDGES = new LinkedHashMap<>();
    private static final Set<String> SHIPPED = new HashSet<>();
    private static final Map<String, String> UNMET = new HashMap<>();
    private static final List<MachineRecipeFile> FILES = new ArrayList<>();
    private static final Map<RecipeBridge, BridgeStore> STORES = new HashMap<>();
    private static final Set<RecipeBridge> UNOPENABLE = new HashSet<>();
    private static final Map<RecipeBridge, BridgeLedger> LEDGERS = new LinkedHashMap<>();

    private RecipeBridges() {}

    public static void load() {
        BRIDGES.clear();
        SHIPPED.clear();
        UNMET.clear();
        FILES.clear();
        STORES.clear();
        UNOPENABLE.clear();
        loadShipped();
        Json.eachObject(PackManager.RECIPE_BRIDGES, "recipe bridge file", (key, json) -> define(key, json, false));
        Json.eachObject(PackManager.MACHINE_RECIPES, "machine recipes file", RecipeBridges::readMachineFile);
    }

    public static void apply() {
        boolean swapping = BridgeSwaps.any();
        for (RecipeBridge bridge : BRIDGES.values()) { applyOne(bridge, swapping); }
    }

    public static void reapplyFor(String modId) {
        boolean swapping = BridgeSwaps.any();
        String prefix = modId + ":";
        for (RecipeBridge bridge : BRIDGES.values()) {
            if (!bridge.id().startsWith(prefix)) { continue; }
            BridgeLedger held = LEDGERS.get(bridge);
            if (held != null) { held.clear(); }
            applyOne(bridge, swapping);
            for (RecipeSelector selector : RecipeRemovals.selectors()) { removedBy(bridge, selector); }
        }
    }

    private static void applyOne(RecipeBridge bridge, boolean swapping) {
        if (bridge.handler() != null) {
            List<MachineRecipeFile> adapterFiles = filesOf(bridge);
            if (!adapterFiles.isEmpty()) { AdapterRun.apply(bridge, ledger(bridge), adapterFiles); }
            return;
        }
        if (bridge.list() == null) { return; }
        List<MachineRecipeFile> files = filesOf(bridge);
        boolean editing = BridgeRewrites.any(bridge);
        if (files.isEmpty() && !swapping && !editing) { return; }
        BridgeStore store = store(bridge);
        if (store == null) { return; }
        BridgeLedger ledger = ledger(bridge);
        for (MachineRecipeFile file : files) { removeEntries(bridge, store, ledger, file); }
        if (swapping) { BridgeSwaps.apply(bridge, store, ledger); }
        for (MachineRecipeFile file : files) { addEntries(bridge, store, ledger, file); }
        if (editing) { BridgeRewrites.apply(bridge, store, ledger); }
        BridgeSort.apply(bridge, store, ledger);
        BridgeCall.callRefresh(bridge);
        store.rebind();
    }

    public static void restore() {
        List<RecipeBridge> order = new ArrayList<>(LEDGERS.keySet());
        Collections.reverse(order);
        for (RecipeBridge bridge : order) {
            BridgeLedger ledger = LEDGERS.get(bridge);
            if (bridge.handler() != null) {
                AdapterRun.undo(bridge, ledger.journal());
                ledger.clear();
                continue;
            }
            BridgeStore store = STORES.get(bridge);
            rebind(store);
            List<BridgeLedger.Record> journal = ledger.journal();
            for (int i = journal.size() - 1; i >= 0; i--) { undo(store, journal.get(i)); }
            BridgeCall.callRefresh(bridge);
            rebind(store);
            ledger.clear();
        }
        LEDGERS.clear();
    }

    public static void reload() {
        restore();
        load();
        RecipeRemovals.readSelectors();
        apply();
        for (RecipeSelector selector : RecipeRemovals.selectors()) { removedBy(selector); }
        ContentDisabled.load();
        if (ContentDisabled.bridges()) { removeDisabled(); }
    }

    public static int removeDisabled() {
        int total = 0;
        for (RecipeBridge bridge : BRIDGES.values()) { total += removeDisabled(bridge); }
        return total;
    }

    private static int removeDisabled(RecipeBridge bridge) {
        if (bridge.handler() != null || bridge.list() == null) { return 0; }
        BridgeStore store = store(bridge);
        if (store == null) { return 0; }
        List<Object> hits = new ArrayList<>();
        for (Object entry : store.entries()) {
            if (entry != null && BridgeMatch.uses(bridge, entry, ContentDisabled::disabled)) { hits.add(entry); }
        }
        int dropped = drop(store, ledger(bridge), hits);
        if (dropped > 0) {
            BridgeCall.callRefresh(bridge);
            store.rebind();
        }
        return dropped;
    }

    public static int removedBy(RecipeSelector selector) {
        int total = 0;
        for (RecipeBridge bridge : BRIDGES.values()) { total += removedBy(bridge, selector); }
        return total;
    }

    private static int removedBy(RecipeBridge bridge, RecipeSelector selector) {
        if (!selector.selectsType(bridge.id())) { return 0; }
        if (bridge.handler() != null) { return AdapterRun.removedBy(bridge, selector, ledger(bridge)); }
        if (bridge.list() == null) { return 0; }
        BridgeStore store = store(bridge);
        if (store == null) { return 0; }
        List<Object> hits = new ArrayList<>();
        for (Object entry : store.entries()) {
            if (entry != null && BridgeMatch.matches(bridge, entry, selector)) { hits.add(entry); }
        }
        int dropped = drop(store, ledger(bridge), hits);
        if (dropped > 0) {
            BridgeCall.callRefresh(bridge);
            store.rebind();
        }
        return dropped;
    }

    @Nullable public static RecipeBridge find(String id) { return BRIDGES.get(id); }

    public static Set<String> ids() { return Collections.unmodifiableSet(BRIDGES.keySet()); }

    private static void loadShipped() {
        ModContainer mod = Loader.instance().getIndexedModList().get(ResourceDataPackLoader.MOD_ID);
        if (mod == null) { return; }
        File source = mod.getSource();
        try {
            if (source.isFile()) {
                try (FileSystem zip = FileSystems.newFileSystem(source.toPath(), null)) { readShipped(zip.getPath("/" + SHIPPED_FOLDER)); }
            }
            else { readShipped(source.toPath().resolve(SHIPPED_FOLDER)); }
        }
        catch (IOException | RuntimeException ex) { ContentLog.LOGGER.error("Could not read the recipe bridges shipped with RDPL: {}", ex.toString()); }
    }

    private static void readShipped(Path folder) throws IOException {
        if (!Files.isDirectory(folder)) { return; }
        List<Path> files;
        try (Stream<Path> listing = Files.list(folder)) {
            files = listing.filter(file -> file.getFileName().toString().endsWith(JSON_END)).sorted().collect(Collectors.toList());
        }
        for (Path file : files) {
            String name = file.getFileName().toString();
            ResourceLocation key = new ResourceLocation(SHIPPED_NAMESPACE, name.substring(0, name.length() - JSON_END.length()));
            try {
                JsonObject json = Json.GSON.fromJson(Json.readText(file), JsonObject.class);
                if (json != null) { define(key, json, true); }
            }
            catch (JsonParseException ex) { ContentLog.LOGGER.error("Parsing error in shipped recipe bridge {}, ignoring it: {}", key, ex.getMessage()); }
        }
    }

    private static void define(ResourceLocation key, JsonObject json, boolean shipped) {
        RecipeBridge bridge = RecipeBridge.read(key, json);
        if (bridge == null) {
            noteUnmet(key, json);
            return;
        }
        String id = bridge.id();
        RecipeBridge held = BRIDGES.get(id);
        if (held != null && !shipped && !SHIPPED.contains(id)) {
            ContentLog.LOGGER.error("Recipe bridge {} in {} is already defined by {}, ignoring it", id, key, held.key());
            return;
        }
        BRIDGES.put(id, bridge);
        if (shipped) { SHIPPED.add(id); }
        else { SHIPPED.remove(id); }
    }

    private static void noteUnmet(ResourceLocation key, JsonObject json) {
        String id = Json.text(json.get("id"));
        if (id == null) { return; }
        for (String mod : Json.strings(json, ContentRegistry.REQUIRES)) {
            if (!ContentRegistry.holds(Collections.singletonList(mod), key)) {
                UNMET.putIfAbsent(id.trim(), mod);
                return;
            }
        }
    }

    private static void readMachineFile(ResourceLocation key, JsonObject json) {
        MachineRecipeFile file = MachineRecipeFile.read(key, json);
        if (file == null) { return; }
        String id = file.bridge();
        if (BRIDGES.containsKey(id)) { FILES.add(file); }
        else if (UNMET.containsKey(id)) { ContentLog.LOGGER.info("Machine recipes {} skipped, bridge {} needs {}", key, id, UNMET.get(id)); }
        else { ContentLog.LOGGER.error("Machine recipes {} name the bridge {}, which no pack or loaded mod provides, ignoring it", key, id); }
    }

    private static List<MachineRecipeFile> filesOf(RecipeBridge bridge) {
        List<MachineRecipeFile> found = new ArrayList<>();
        for (MachineRecipeFile file : FILES) {
            if (file.bridge().equals(bridge.id())) { found.add(file); }
        }
        return found;
    }

    @Nullable private static BridgeStore store(RecipeBridge bridge) {
        BridgeStore held = STORES.get(bridge);
        if (held != null) {
            held.rebind();
            return held;
        }
        if (UNOPENABLE.contains(bridge)) { return null; }
        BridgeStore opened = BridgeStore.open(bridge);
        if (opened == null) { UNOPENABLE.add(bridge); }
        else { STORES.put(bridge, opened); }
        return opened;
    }

    @Nullable static BridgeStore storeOf(String id) {
        RecipeBridge bridge = BRIDGES.get(id);
        return bridge == null || bridge.list() == null ? null : store(bridge);
    }

    @Nullable static BridgeLedger ledgerOf(String id) {
        RecipeBridge bridge = BRIDGES.get(id);
        return bridge == null || bridge.list() == null ? null : ledger(bridge);
    }

    private static void rebind(@Nullable BridgeStore store) {
        if (store != null) { store.rebind(); }
    }

    private static BridgeLedger ledger(RecipeBridge bridge) { return LEDGERS.computeIfAbsent(bridge, ignored -> new BridgeLedger()); }

    private static void removeEntries(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger, MachineRecipeFile file) {
        String where = "Machine recipes " + file.key();
        if (file.removeAll()) {
            List<Object> everything = new ArrayList<>();
            for (Object entry : store.entries()) {
                if (entry != null) { everything.add(entry); }
            }
            drop(store, ledger, everything);
        }
        for (JsonObject json : file.remove()) {
            BridgeMatch.Remove remove = BridgeMatch.Remove.read(json, where);
            if (remove == null) { continue; }
            List<Object> hits = new ArrayList<>();
            for (Object entry : store.entries()) {
                if (entry != null && BridgeMatch.matches(bridge, entry, remove)) { hits.add(entry); }
            }
            drop(store, ledger, hits);
        }
    }

    private static int drop(BridgeStore store, BridgeLedger ledger, List<Object> hits) {
        if (hits.isEmpty()) { return 0; }
        List<BridgeLedger.Removed> removed = store.removeAll(hits);
        for (BridgeLedger.Removed each : removed) { ledger.record(each); }
        return removed.size();
    }

    private static void addEntries(RecipeBridge bridge, BridgeStore store, BridgeLedger ledger, MachineRecipeFile file) {
        if (bridge.add() == null) {
            if (!file.add().isEmpty()) { ContentLog.LOGGER.error("Recipe bridge {} has no add, ignoring the add entry of {}", bridge.id(), file.key()); }
            return;
        }
        int index = 0;
        for (JsonObject entry : file.add()) {
            index++;
            for (JsonObject one : BridgeOres.expand(bridge.add(), entry)) { BridgeCall.add(bridge, store, ledger, one, file.key(), index); }
        }
    }

    private static void undo(BridgeStore store, BridgeLedger.Record record) {
        if (record instanceof BridgeLedger.Added) { store.remove(((BridgeLedger.Added) record).entry()); }
        else if (record instanceof BridgeLedger.Removed) { store.putBack((BridgeLedger.Removed) record); }
        else if (record instanceof BridgeSort.Sorted) { BridgeSort.undo(store, (BridgeSort.Sorted) record); }
        else if (record instanceof BridgeLedger.Swapped) {
            BridgeLedger.Swapped swapped = (BridgeLedger.Swapped) record;
            if (swapped.newKey() != null) { BridgeSwaps.undoRekey(store, swapped); }
            else { swapped.slot().set(swapped.before()); }
        }
    }
}
