package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class RecipeBridge {
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("id", "requires", "class", "add", "list", "refresh", "refresh_with", "adapter", "machine", "inherit"));
    private static final List<String> LIST_KEYS = Collections.unmodifiableList(Arrays.asList("field", "get", "input", "output", "key", "by", "kind", "sort", "entries", "roles"));
    private static final String FIELD_KEY = "field:";
    private static final String BY_KEY = "key";
    private static final String FORGE_REGISTRY = "forge_registry";
    private final String id;
    private final ResourceLocation key;
    @Nullable private final String className;
    @Nullable private final CallSpec add;
    @Nullable private final ListSpec list;
    private final List<CallSpec> refresh;
    private final JsonObject refreshWith;
    @Nullable private final String adapter;
    @Nullable private final String machine;
    @Nullable private final BridgeAdapters.BridgeAdapter handler;
    private final List<BridgeInherit.Step> inherit;
    private Class<?> owner;
    private boolean resolved;

    private RecipeBridge(String id, ResourceLocation key, @Nullable String className, @Nullable CallSpec add, @Nullable ListSpec list, List<CallSpec> refresh, JsonObject refreshWith, @Nullable String adapter, @Nullable String machine, @Nullable BridgeAdapters.BridgeAdapter handler, List<BridgeInherit.Step> inherit) {
        this.inherit = inherit;
        this.id = id;
        this.key = key;
        this.className = className;
        this.add = add;
        this.list = list;
        this.refresh = refresh;
        this.refreshWith = refreshWith;
        this.adapter = adapter;
        this.machine = machine;
        this.handler = handler;
    }

    @Nullable public static RecipeBridge read(ResourceLocation key, JsonObject json) {
        String id = Json.text(json.get("id"));
        id = id == null ? "" : id.trim();
        int colon = id.indexOf(':');
        if (colon <= 0 || colon >= id.length() - 1) {
            ContentLog.LOGGER.error("Recipe bridge {} needs an id like ie:crusher, ignoring it", key);
            return null;
        }
        if (!ContentRegistry.available(json, key)) { return null; }
        Json.unknownKeys(json, "the top level", KEYS);
        String owner = "Recipe bridge " + id;
        String adapter = Json.text(json.get("adapter"));
        if (json.has("adapter") && adapter == null) {
            Json.bad(owner, "adapter", json.get("adapter"), "a name");
            return null;
        }
        if (adapter != null) { return adapterBridge(id, key, json, adapter.trim()); }
        if (json.has("machine")) {
            ContentLog.LOGGER.error("{} sets machine without an adapter, ignoring it", owner);
            return null;
        }
        String className = Json.text(json.get("class"));
        if (className == null || !json.has("list")) {
            ContentLog.LOGGER.error("{} needs class and list, ignoring it", owner);
            return null;
        }
        boolean adds = json.has("add");
        JsonObject addJson = adds ? Json.object(owner, "add", json.get("add"), "an object") : null;
        JsonObject listJson = Json.object(owner, "list", json.get("list"), "an object");
        if (adds && addJson == null || listJson == null) { return null; }
        CallSpec add = adds ? CallSpec.read(owner, "add", addJson) : null;
        ListSpec list = ListSpec.read(owner, listJson);
        if (adds && add == null || list == null) { return null; }
        List<CallSpec> refresh = readRefresh(owner, json);
        if (refresh == null) { return null; }
        JsonObject refreshWith = new JsonObject();
        if (json.has("refresh_with")) {
            if (refresh.isEmpty()) {
                ContentLog.LOGGER.error("{} sets refresh_with without refresh, ignoring it", owner);
                return null;
            }
            refreshWith = Json.object(owner, "refresh_with", json.get("refresh_with"), "an object");
            if (refreshWith == null) { return null; }
        }
        List<BridgeInherit.Step> inherit = readInherit(owner, json);
        if (inherit == null) { return null; }
        return new RecipeBridge(id, key, className.trim(), add, list, refresh, refreshWith, null, null, null, inherit);
    }

    @Nullable private static List<BridgeInherit.Step> readInherit(String owner, JsonObject json) {
        if (!json.has("inherit")) { return Collections.emptyList(); }
        JsonElement element = json.get("inherit");
        if (!element.isJsonArray()) {
            Json.bad(owner, "inherit", element, "a list of step objects");
            return null;
        }
        List<BridgeInherit.Step> steps = new ArrayList<>();
        for (JsonElement part : element.getAsJsonArray()) {
            JsonObject stepJson = Json.object(owner, "inherit", part, "an object");
            BridgeInherit.Step step = stepJson == null ? null : BridgeInherit.Step.read(owner, steps.size() + 1, stepJson);
            if (step == null) { return null; }
            steps.add(step);
        }
        return steps;
    }

    @Nullable private static List<CallSpec> readRefresh(String owner, JsonObject json) {
        if (!json.has("refresh")) { return Collections.emptyList(); }
        JsonElement element = json.get("refresh");
        List<JsonElement> parts = new ArrayList<>();
        if (element.isJsonArray()) {
            for (JsonElement part : element.getAsJsonArray()) { parts.add(part); }
        }
        else { parts.add(element); }
        List<CallSpec> calls = new ArrayList<>();
        for (JsonElement part : parts) {
            JsonObject refreshJson = Json.object(owner, "refresh", part, "an object or a list of objects");
            CallSpec call = refreshJson == null ? null : CallSpec.read(owner, "refresh", refreshJson);
            if (call == null) { return null; }
            calls.add(call);
        }
        return calls;
    }

    @Nullable private static RecipeBridge adapterBridge(String id, ResourceLocation key, JsonObject json, String adapter) {
        String owner = "Recipe bridge " + id;
        if (json.has("class") || json.has("add") || json.has("list") || json.has("refresh") || json.has("inherit")) {
            ContentLog.LOGGER.error("{} sets adapter with class, add, list, refresh or inherit, ignoring it", owner);
            return null;
        }
        if (!BridgeAdapters.known(adapter)) {
            ContentLog.LOGGER.error("{} names the adapter {}, which this RDPL does not have or whose mod is not loaded, ignoring it", owner, adapter);
            return null;
        }
        String machine = Json.text(json.get("machine"));
        machine = machine == null ? "" : machine.trim();
        if (machine.isEmpty()) {
            ContentLog.LOGGER.error("{} names an adapter and needs machine, ignoring it", owner);
            return null;
        }
        BridgeAdapters.BridgeAdapter handler = BridgeAdapters.open(adapter, machine);
        if (handler == null) { return null; }
        return new RecipeBridge(id, key, null, null, null, Collections.emptyList(), new JsonObject(), adapter, machine, handler, Collections.emptyList());
    }

    public String id() { return id; }

    public ResourceLocation key() { return key; }

    @Nullable public String className() { return className; }

    @Nullable public CallSpec add() { return add; }

    @Nullable public ListSpec list() { return list; }

    public List<CallSpec> refresh() { return refresh; }

    public JsonObject refreshWith() { return refreshWith; }

    public List<BridgeInherit.Step> inherit() { return inherit; }

    @Nullable public String adapter() { return adapter; }

    @Nullable public String machine() { return machine; }

    @Nullable public BridgeAdapters.BridgeAdapter handler() { return handler; }

    @Nullable public synchronized Class<?> owner() {
        if (resolved || className == null) { return owner; }
        resolved = true;
        try { owner = Class.forName(className, true, RecipeBridge.class.getClassLoader()); }
        catch (ClassNotFoundException e) { ContentLog.LOGGER.error("Recipe bridge {}: the class {} was not found, ignoring it", id, className); }
        catch (LinkageError e) {
            String missing = e.getMessage() == null ? e.getClass().getName() : e.getMessage().replace('/', '.');
            ContentLog.LOGGER.error("Recipe bridge {}: the class {} cannot be used on this side, it needs {}", id, className, missing);
        }
        return owner;
    }

    public static final class ListSpec {
        private final String field;
        @Nullable private final String get;
        private final List<String> input;
        private final List<String> output;
        @Nullable private final String key;
        private final boolean keyed;
        private final boolean registry;
        @Nullable private final String sort;
        @Nullable private final String entries;
        private final Map<String, List<String>> roles;
        @Nullable private Class<?> entryType;
        private boolean entryTypeResolved;

        private ListSpec(String field, @Nullable String get, List<String> input, List<String> output, @Nullable String key, boolean keyed, boolean registry, @Nullable String sort, @Nullable String entries, Map<String, List<String>> roles) {
            this.roles = roles;
            this.entries = entries;
            this.field = field;
            this.get = get;
            this.input = input;
            this.output = output;
            this.key = key;
            this.keyed = keyed;
            this.registry = registry;
            this.sort = sort;
        }

        @Nullable static ListSpec read(String owner, JsonObject json) {
            String field = Json.text(json.get("field"));
            if (field == null || field.trim().isEmpty()) {
                ContentLog.LOGGER.error("{} needs list.field, ignoring it", owner);
                return null;
            }
            String key = json.has("key") ? Json.text(json.get("key")) : null;
            if (json.has("key") && !validKey(key)) {
                Json.bad(owner, "list.key", json.get("key"), "input or field:<name>");
                return null;
            }
            Json.unknownKeys(json, "list", LIST_KEYS);
            String get = json.has("get") ? Json.text(json.get("get")) : null;
            boolean keyed = json.has("by");
            if (keyed && !BY_KEY.equals(Json.text(json.get("by")))) {
                Json.bad(owner, "list.by", json.get("by"), BY_KEY);
                return null;
            }
            boolean registry = json.has("kind");
            if (registry && !FORGE_REGISTRY.equals(Json.text(json.get("kind")))) {
                Json.bad(owner, "list.kind", json.get("kind"), FORGE_REGISTRY);
                return null;
            }
            if (keyed && registry) {
                ContentLog.LOGGER.error("{} sets list.by with list.kind, ignoring it", owner);
                return null;
            }
            String sort = json.has("sort") ? Json.text(json.get("sort")) : null;
            if (json.has("sort") && (sort == null || sort.trim().replaceFirst("^-", "").trim().isEmpty())) {
                Json.bad(owner, "list.sort", json.get("sort"), "a field path, with - in front for descending");
                return null;
            }
            String entries = json.has("entries") ? Json.text(json.get("entries")) : null;
            if (json.has("entries") && (entries == null || entries.trim().isEmpty())) {
                Json.bad(owner, "list.entries", json.get("entries"), "a class name");
                return null;
            }
            Map<String, List<String>> roles = BridgeRoles.read(owner, json);
            if (roles == null) { return null; }
            return new ListSpec(field.trim(), get == null ? null : get.trim(), names(json, "input"), names(json, "output"), key == null ? null : key.trim(), keyed, registry, sort == null ? null : sort.trim(), entries == null ? null : entries.trim(), roles);
        }

        synchronized boolean lacks(Object entry) {
            if (entries == null) { return false; }
            if (!entryTypeResolved) {
                entryTypeResolved = true;
                entryType = BridgeArgs.load(entries);
                if (entryType == null) { ContentLog.LOGGER.error("Recipe bridge list.entries class {} was not found, reading every entry", entries); }
            }
            return entryType != null && !entryType.isInstance(entry);
        }

        private static boolean validKey(@Nullable String key) {
            if (key == null) { return false; }
            String text = key.trim();
            return "input".equals(text) || text.startsWith(FIELD_KEY) && !text.substring(FIELD_KEY.length()).trim().isEmpty();
        }

        private static List<String> names(JsonObject json, String member) {
            if (json.has(member) && Json.isString(json.get(member))) { return Collections.singletonList(json.get(member).getAsString()); }
            return Json.strings(json, member);
        }

        public String field() { return field; }

        @Nullable public String get() { return get; }

        public List<String> input() { return input; }

        public List<String> output() { return output; }

        @Nullable public String key() { return key; }

        public Map<String, List<String>> roles() { return roles; }

        public boolean keyed() { return keyed; }

        public boolean registry() { return registry; }

        @Nullable public String sort() { return sort; }
    }
}
