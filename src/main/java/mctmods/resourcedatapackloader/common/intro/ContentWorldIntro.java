package mctmods.resourcedatapackloader.common.intro;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.IntroPageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldIntroDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;

public final class ContentWorldIntro {
    private static final Map<ResourceLocation, WorldIntroDef> DEFS = new LinkedHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<String> INTRO_KEYS = List.of("pages", "music", "once", "requires", "when");
    private static final Map<ResourceLocation, CardWhen> WHEN = new LinkedHashMap<>();

    private ContentWorldIntro() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        WHEN.clear();
        if (Config.definitionsOff()) { return; }
        Json.eachFile(PackManager.WORLDINTRO, "world intro", (key, contents) -> {
            WorldIntroDef def = parse(key, contents);
            if (def != null) { LastWins.put(DEFS, "World intro", key, def); }
        });
        int pages = pages().size();
        if (pages > 0) { Summary.info("worldintro", "Showing an intro of " + pages + " page(s) when a player enters the world"); }
    }

    @Nullable private static WorldIntroDef parse(ResourceLocation key, String contents) {
        JsonObject json = Json.object(key, contents, "world intro file");
        if (json == null) { return null; }
        Json.unknownKeys(json, "the top level", INTRO_KEYS);
        List<IntroPageDef> pages = new ArrayList<>();
        for (JsonElement element : Json.getJsonArray(json, "pages", new com.google.gson.JsonArray())) {
            if (!element.isJsonObject()) { continue; }
            IntroPageDef page = page(key, element.getAsJsonObject());
            if (page != null) { pages.add(page); }
        }
        if (pages.isEmpty()) {
            ContentLog.LOGGER.error("World intro {} names no pages, ignoring it", key);
            return null;
        }
        String music = Json.getString(json, "music", "").trim();
        ResourceLocation track = music.isEmpty() ? null : ContentParser.location(music);
        if (!music.isEmpty() && track == null) { ContentLog.LOGGER.error("World intro {} names music '{}', which is not a sound id, so it plays silently", key, music); }
        if (json.has("when")) { WHEN.put(key, CardParser.when(Json.getJsonObject(json, "when"), key, "World intro")); }
        return new WorldIntroDef(key, Json.getBoolean(json, "once", false), track, List.copyOf(pages), Json.strings(json, "requires"));
    }

    @Nullable private static IntroPageDef page(ResourceLocation key, JsonObject json) {
        List<ResourceLocation> backgrounds = new ArrayList<>();
        String single = Json.getString(json, "background", "").trim();
        if (!single.isEmpty()) { location(key, single, backgrounds); }
        for (String name : Json.strings(json, "backgrounds")) { location(key, name, backgrounds); }
        String mode = Settings.lower(Json.getString(json, "mode", IntroPageDef.SCROLL));
        if (!IntroPageDef.SCROLL.equals(mode) && !IntroPageDef.STATIC.equals(mode)) {
            ContentLog.LOGGER.error("World intro {} has a page with mode '{}', which is neither '{}' nor '{}', ignoring the page", key, mode, IntroPageDef.SCROLL, IntroPageDef.STATIC);
            return null;
        }
        String direction = Settings.lower(Json.getString(json, "direction", IntroPageDef.UP));
        if (!IntroPageDef.UP.equals(direction) && !IntroPageDef.DOWN.equals(direction)) {
            ContentLog.LOGGER.error("World intro {} has a page with direction '{}', which is neither '{}' nor '{}', taking '{}'", key, direction, IntroPageDef.UP, IntroPageDef.DOWN, IntroPageDef.UP);
            direction = IntroPageDef.UP;
        }
        String text = Json.getString(json, "text", "").trim();
        ResourceLocation textAt = text.isEmpty() ? null : ContentParser.location(text);
        if (!text.isEmpty() && textAt == null) { ContentLog.LOGGER.error("World intro {} names text '{}', which is not a resource id, so the page shows none", key, text); }
        return new IntroPageDef(List.copyOf(backgrounds), Json.getFloat(json, "interval", 5.0F), textAt, mode, Json.getFloat(json, "time", IntroPageDef.DERIVE), direction,
                Json.getFloat(json, "textScale", 1.0F), Json.getBoolean(json, "settle", false));
    }

    private static void location(ResourceLocation key, String name, List<ResourceLocation> out) {
        ResourceLocation found = ContentParser.location(name);
        if (found == null) { ContentLog.LOGGER.error("World intro {} names background '{}', which is not a resource id, leaving it out", key, name); }
        else { out.add(found); }
    }

    private static List<WorldIntroDef> usable(Collection<ResourceLocation> keys) {
        List<WorldIntroDef> usable = new ArrayList<>();
        for (WorldIntroDef def : DEFS.values()) {
            if ((keys.isEmpty() || keys.contains(def.key())) && ContentRegistry.available(def.requires(), def.key())) { usable.add(def); }
        }
        return usable;
    }

    public static List<ResourceLocation> keysFor(ServerPlayer player) {
        List<ResourceLocation> keys = new ArrayList<>();
        for (WorldIntroDef def : DEFS.values()) {
            CardWhen when = WHEN.get(def.key());
            if (ContentRegistry.available(def.requires(), def.key()) && (when == null || !when.fails(player))) { keys.add(def.key()); }
        }
        return keys;
    }

    public static List<IntroPageDef> pages() { return pages(Collections.emptyList()); }

    public static List<IntroPageDef> pages(Collection<ResourceLocation> keys) {
        List<IntroPageDef> pages = new ArrayList<>();
        for (WorldIntroDef def : usable(keys)) { pages.addAll(def.pages()); }
        return Collections.unmodifiableList(pages);
    }

    public static boolean once(Collection<ResourceLocation> keys) {
        for (WorldIntroDef def : usable(keys)) {
            if (def.once()) { return true; }
        }
        return false;
    }

    @Nullable public static ResourceLocation music(Collection<ResourceLocation> keys) {
        for (WorldIntroDef def : usable(keys)) {
            if (def.music() != null) { return def.music(); }
        }
        return null;
    }
}
