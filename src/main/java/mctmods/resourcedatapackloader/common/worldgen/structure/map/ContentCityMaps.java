package mctmods.resourcedatapackloader.common.worldgen.structure.map;

import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.CityMapDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentControl;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.SeededRandom;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.Mth;

public final class ContentCityMaps {
    private static final Map<String, CityMapDef> DEFS = new LinkedHashMap<>();
    private static final List<String> CITY_MAP_KEYS = List.of("map", "palette", "cell", "settings", "name");
    private static final int CELL_LEAST = 8;
    private static final int CELL_MOST = 128;
    private static final int CELL_USUAL = 48;
    private static final int LIFT_LEAST = 2;
    private static final int LIFT_MOST = 64;
    private static final long PICK_SALT = 0x4C41594F5554L;
    private static final Set<String> MISSING = ConcurrentHashMap.newKeySet();
    private static volatile Listed listed = new Listed("", List.of());
    private static boolean loaded;

    private ContentCityMaps() {}

    public static void reload() {
        loaded = false;
        listed = new Listed("", List.of());
        DEFS.clear();
        load();
    }

    public static void load() {
        if (loaded) { return; }
        loaded = true;
        if (Config.definitionsOff()) { return; }
        Json.eachFile(PackManager.CITYMAPS, "city map", (key, contents) -> {
            CityMapDef def = parse(key, contents);
            if (def != null) { LastWins.put(DEFS, "city map", key.toString(), def); }
        });
        if (!DEFS.isEmpty()) { Summary.info("citymaps", "Loaded " + DEFS.size() + " city map(s) from packs"); }
    }

    @Nullable public static JsonElement setting(String key) {
        if (DEFS.isEmpty()) { return null; }
        CityMapDef def = layout();
        if (def == null || def.settings() == null || !def.settings().has(key)) { return null; }
        return def.settings().get(key);
    }

    private record Listed(String text, List<PickDef> picks) {}

    private static List<PickDef> entries() {
        String text = ContentControl.text(ContentControl.VILLAGES, ContentControl.LAYOUT, "").trim();
        Listed held = listed;
        if (text.equals(held.text())) { return held.picks(); }
        if (DEFS.isEmpty()) { return List.of(); }
        List<PickDef> found = new ArrayList<>();
        for (String part : text.split(",")) {
            Settings.Weighted entry = Settings.weighted(part, 1);
            if (entry.name().isEmpty()) { continue; }
            if (entry.unreadable()) { ContentLog.LOGGER.error("villageLayout entry '{}' gives a weight that is not a whole number, so it weighs 1", part.trim()); }
            if (byName(entry.name()) == null) {
                ContentLog.LOGGER.errorOnce(MISSING, entry.name(), "villageLayout names city map '{}', which no pack provides, so it is never chosen", entry.name());
                continue;
            }
            found.add(new PickDef(entry.name(), entry.weight()));
        }
        listed = new Listed(text, List.copyOf(found));
        return listed.picks();
    }

    @Nullable public static CityMapDef layout() {
        List<PickDef> picks = entries();
        return picks.isEmpty() ? null : byName(picks.getFirst().name());
    }

    @Nullable public static CityMapDef at(long seed, int cityX, int cityZ) {
        List<PickDef> picks = entries();
        if (picks.isEmpty()) { return null; }
        return byName(PickDef.pick(picks, SeededRandom.at(seed ^ PICK_SALT, cityX, cityZ)));
    }

    public static List<CityMapDef> listed() {
        List<CityMapDef> maps = new ArrayList<>();
        for (PickDef pick : entries()) {
            CityMapDef def = byName(pick.name());
            if (def != null && !maps.contains(def)) { maps.add(def); }
        }
        return maps;
    }

    public static int blocksWide() {
        int most = 0;
        for (CityMapDef def : listed()) { most = Math.max(most, def.blocksWide()); }
        return most;
    }

    public static int blocksDeep() {
        int most = 0;
        for (CityMapDef def : listed()) { most = Math.max(most, def.blocksDeep()); }
        return most;
    }

    @Nullable public static CityMapDef byName(String named) { return named == null || named.isEmpty() ? null : DEFS.get(Settings.lower(named)); }

    @Nullable private static CityMapDef parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "city map");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", CITY_MAP_KEYS);
        List<String> rows = Json.strings(json, "map");
        if (rows.isEmpty() || rows.size() > CityMapDef.LIMIT) {
            ContentLog.LOGGER.error("City map {} holds {} map row(s), the most being {}, so it is dropped", key, rows.size(), CityMapDef.LIMIT);
            return null;
        }
        Map<Character, CityMapDef.Cell> palette = new LinkedHashMap<>();
        if (json.has("palette")) {
            for (Map.Entry<String, JsonElement> mark : Json.getJsonObject(json, "palette").entrySet()) {
                String symbol = mark.getKey().trim();
                if (symbol.length() != 1 || symbol.charAt(0) == CityMapDef.OPEN_MARK) {
                    ContentLog.LOGGER.error("City map {} palette symbol '{}' must be a single character other than '{}', so the map is dropped", key, mark.getKey(), CityMapDef.OPEN_MARK);
                    return null;
                }
                palette.put(symbol.charAt(0), cell(key, symbol, mark.getValue()));
            }
        }
        for (String row : rows) {
            if (row.length() > CityMapDef.LIMIT) {
                ContentLog.LOGGER.error("City map {} row '{}' is {} cell(s) long, the most being {}, so the map is dropped", key, row, row.length(), CityMapDef.LIMIT);
                return null;
            }
            for (char mark : row.toCharArray()) {
                if (mark != CityMapDef.OPEN_MARK && !palette.containsKey(mark)) {
                    ContentLog.LOGGER.error("City map {} uses '{}', which is not in its palette, so the map is dropped", key, mark);
                    return null;
                }
            }
        }
        int cell = Mth.clamp(Json.getInt(json, "cell", CELL_USUAL), CELL_LEAST, CELL_MOST);
        JsonObject settings = null;
        if (json.has("settings")) {
            if (json.get("settings").isJsonObject()) {
                settings = json.getAsJsonObject("settings");
                for (String named : settings.keySet()) {
                    if (ContentControl.ignores(named)) { ContentLog.LOGGER.error("City map {} sets '{}', which is not a setting anything reads, so it does nothing", key, named); }
                }
            }
            else { ContentLog.LOGGER.error("City map {} has settings that are not an object of setting names, so it keeps the world template's", key); }
        }
        return CityMapDef.of(key, cell, palette, rows, settings);
    }

    private static CityMapDef.Cell cell(ResourceLocation key, String symbol, JsonElement value) {
        List<String> names = new ArrayList<>();
        int height = CityMapDef.LIFT;
        JsonObject roadKeys = null;
        if (value.isJsonArray()) {
            for (String choice : Json.texts(value.getAsJsonArray(), symbol)) { names.add(choice.trim()); }
        }
        else if (value.isJsonObject()) {
            JsonObject described = value.getAsJsonObject();
            names.add(Json.getString(described, "kind", "").trim());
            height = Mth.clamp(Json.getInt(described, "height", CityMapDef.LIFT), LIFT_LEAST, LIFT_MOST);
            if (GsonHelper.isObjectNode(described, "settings")) {
                roadKeys = described.getAsJsonObject("settings");
                for (String named : roadKeys.keySet()) {
                    if (ContentControl.ignores(named)) { ContentLog.LOGGER.error("City map {} mark '{}' sets '{}', which is not a setting anything reads, so it does nothing", key, symbol, named); }
                }
            }
        }
        else { names.add(value.getAsString().trim()); }
        if (names.size() == 1) {
            CityMapDef.Kind kind = kind(names.getFirst());
            if (kind != null) { return new CityMapDef.Cell(kind, List.of(), height, roadKeys); }
        }
        List<PickDef> picks = new ArrayList<>();
        for (String name : names) { picks.add(ContentStructureMaps.weighted(name)); }
        return new CityMapDef.Cell(CityMapDef.Kind.PLOT, picks, height, roadKeys);
    }

    @Nullable private static CityMapDef.Kind kind(String named) {
        return switch (named.toLowerCase(Locale.ROOT)) {
            case "street" -> CityMapDef.Kind.STREET;
            case "plaza" -> CityMapDef.Kind.PLAZA;
            case "alley" -> CityMapDef.Kind.ALLEY;
            case "open" -> CityMapDef.Kind.OPEN;
            case "grow" -> CityMapDef.Kind.GROW;
            case "junction" -> CityMapDef.Kind.JUNCTION;
            case "bulb" -> CityMapDef.Kind.BULB;
            case "elevated" -> CityMapDef.Kind.ELEVATED;
            default -> null;
        };
    }
}
