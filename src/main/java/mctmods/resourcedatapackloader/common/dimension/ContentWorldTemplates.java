package mctmods.resourcedatapackloader.common.dimension;

import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldTemplateDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentDimensionParser;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.dimension.DimensionValues;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public final class ContentWorldTemplates {
    private static final String AUTO = "auto";
    private static final String BUILT_IN = "rdpl";
    public static final List<String> ROLE_ORDER = List.of("ocean", "river", "beach", "mushroom", "swamp", "hills", "mountain", "jungle", "forest", "savanna", "sandy", "mesa", "snowy", "wasteland", "plains", "water");
    private static final List<String> ROLES = List.of("ocean", "river", "water", "beach", "mushroom", "swamp", "hills", "mountain", "jungle", "forest", "savanna", "sandy", "mesa", "snowy", "wasteland", "plains", "nether", "end");
    private static final List<String> TEMPLATE_KEYS = List.of("name", "default", "fallback", "roles", "structures", "settings", "dimensions", "requires", "gameRules");
    private static final Map<ResourceLocation, WorldTemplateDef> DEFS = new LinkedHashMap<>();
    @Nullable private static WorldTemplateDef active;

    private ContentWorldTemplates() {}

    public static List<WorldTemplateDef> defs() { return List.copyOf(DEFS.values()); }

    public static void load() {
        DEFS.clear();
        active = null;
        if (Config.content.loadOff()) { return; }
        for (WorldTemplateDef def : builtins()) { DEFS.put(def.key(), def); }
        Json.eachFile(PackManager.WORLDTEMPLATES, "world template", (key, contents) -> {
            WorldTemplateDef def = parse(key, contents);
            if (def != null) { LastWins.put(DEFS, "World template", key, def); }
        });
        active = select();
        for (WorldTemplateDef def : DEFS.values()) { ContentControl.check(def); }
        if (active != null) { Summary.info("worldtemplate", "Using world template " + active.key() + " (" + active.name() + ") for its settings"); }
    }

    @Nullable public static WorldTemplateDef active() { return active; }

    @Nullable private static WorldTemplateDef parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "world template");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", TEMPLATE_KEYS);
        JsonObject settings = json.has("settings") ? Json.getJsonObject(json, "settings") : null;
        Map<ResourceLocation, Map<String, String>> rules = json.has("gameRules") ? ContentDimensionParser.gameRuleMap("World template", key, Json.getJsonObject(json, "gameRules")) : Map.of();
        return new WorldTemplateDef(key, Json.getString(json, "name", key.getPath()), settings, Json.strings(json, "requires"), Json.getString(json, "fallback", Json.getString(json, "default", WorldTemplateDef.VOID)).trim(), roles(key, json), switches(json), Json.strings(json, "dimensions"), rules);
    }

    public static Map<ResourceLocation, Map<String, String>> gameRules() {
        Map<ResourceLocation, Map<String, String>> found = new LinkedHashMap<>();
        if (active == null) { return found; }
        for (Map.Entry<ResourceLocation, Map<String, String>> entry : active.gameRules().entrySet()) {
            if (DimensionValues.listed(entry.getKey().toString(), active.dimensions(), false)) { found.put(entry.getKey(), entry.getValue()); }
        }
        return found;
    }

    private static Map<String, String> roles(ResourceLocation key, JsonObject json) {
        Map<String, String> out = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> role : Json.getJsonObject(json, "roles", new JsonObject()).entrySet()) {
            String name = Settings.lower(role.getKey());
            if (!ROLES.contains(name)) {
                ContentLog.LOGGER.error("World template {} names role '{}', which is not one of {}, ignoring it", key, role.getKey(), String.join(", ", ROLES));
                continue;
            }
            if (!role.getValue().isJsonPrimitive()) {
                ContentLog.LOGGER.error("World template {} sets role '{}' to something that is not a biome name, ignoring it", key, role.getKey());
                continue;
            }
            out.put(name, role.getValue().getAsString().trim());
        }
        return Collections.unmodifiableMap(out);
    }

    private static Map<String, Boolean> switches(JsonObject json) {
        if (!json.has("structures")) { return Map.of(); }
        Map<String, Boolean> out = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> entry : Json.getJsonObject(json, "structures").entrySet()) {
            if (entry.getValue().isJsonPrimitive()) { out.put(Settings.lower(entry.getKey()),entry.getValue().getAsBoolean()); }
        }
        return Map.copyOf(out);
    }

    @Nullable private static WorldTemplateDef select() {
        String wanted = Config.worldgen.worldTemplate().trim();
        if (wanted.isEmpty()) { return null; }
        List<WorldTemplateDef> usable = new ArrayList<>();
        for (Map.Entry<ResourceLocation, WorldTemplateDef> entry : DEFS.entrySet()) {
            if (ContentRegistry.available(entry.getValue().requires(), entry.getKey())) { usable.add(entry.getValue()); }
        }
        for (WorldTemplateDef def : usable) {
            if (def.key().toString().equalsIgnoreCase(wanted) || def.key().getPath().equalsIgnoreCase(wanted)) { return def; }
        }
        if (AUTO.equalsIgnoreCase(wanted)) {
            WorldTemplateDef chosen = null;
            List<ResourceLocation> fromPacks = new ArrayList<>();
            for (WorldTemplateDef def : usable) {
                if (BUILT_IN.equals(def.key().getNamespace())) { continue; }
                fromPacks.add(def.key());
                chosen = def;
            }
            if (fromPacks.size() > 1) { ContentLog.LOGGER.error("{} world templates are loaded and only one can be active: {}. '{}' is the one in force and the rest do nothing, settings and all. Put every setting in ONE template, and use its 'dimensions' list to say which dimensions it fills", fromPacks.size(), fromPacks, chosen.key()); }
            return chosen;
        }
        ContentLog.LOGGER.error("worldTemplate is '{}' but nothing defines it. Known templates: {}", wanted, DEFS.keySet());
        return null;
    }

    private static List<WorldTemplateDef> builtins() {
        Map<String, String> vanilla = new LinkedHashMap<>();
        vanilla.put("ocean", "minecraft:ocean");
        vanilla.put("river", "minecraft:river");
        vanilla.put("beach", "minecraft:beach");
        vanilla.put("mushroom", "minecraft:mushroom_fields");
        vanilla.put("swamp", "minecraft:swamp");
        vanilla.put("hills", "minecraft:windswept_hills");
        vanilla.put("mountain", "minecraft:windswept_hills");
        Map<String, String> water = new LinkedHashMap<>();
        water.put("river", "minecraft:river");
        water.put("beach", "minecraft:beach");
        return List.of(built("void", "Void", WorldTemplateDef.VOID, Map.of()), built("vanilla", "Vanilla shoreline", "minecraft:plains", vanilla), built("ocean", "Ocean world", "minecraft:ocean", water),
                built("plains", "Plains world", "minecraft:plains", Map.of()), built("desert", "Desert world", "minecraft:desert", Map.of()));
    }

    private static WorldTemplateDef built(String path, String name, String fallback, Map<String, String> roles) { return new WorldTemplateDef(ResourceLocation.fromNamespaceAndPath(BUILT_IN, path), name, null, List.of(), fallback, Collections.unmodifiableMap(roles), Map.of(), List.of(), Map.of()); }
}
