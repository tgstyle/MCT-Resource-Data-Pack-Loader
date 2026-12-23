package mctmods.resourcedatapackloader.common.intro;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.IntroPageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.WorldIntroDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParserWorlds;
import mctmods.resourcedatapackloader.common.util.LastWins;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ResourceLocation;

public final class ContentWorldIntro {
    private static final Map<ResourceLocation, WorldIntroDef> DEFS = new LinkedHashMap<>();
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final List<String> INTRO_KEYS = Collections.unmodifiableList(Arrays.asList("pages", "music", "once", "requires", "when"));
    private static final Map<ResourceLocation, CardWhen> WHEN = new LinkedHashMap<>();

    private ContentWorldIntro() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        DEFS.clear();
        WHEN.clear();
        if (!Config.content.load) { return; }
        Json.eachFile(PackManager.WORLDINTRO, "world intro", (key, contents) -> {
            JsonObject json = Json.GSON.fromJson(contents, JsonObject.class);
            if (json != null) { Json.unknownKeys(json, "the top level", INTRO_KEYS); }
            WorldIntroDef def = ContentParserWorlds.worldIntro(key, contents);
            if (def == null) { return; }
            LastWins.put(DEFS, "World intro", key, def);
            if (json != null && json.has("when")) { WHEN.put(key, CardParser.when(Json.getJsonObject(json, "when"), key, "World intro")); }
        });
        int pages = pages().size();
        if (pages > 0) { Summary.info("worldintro", "Showing an intro of " + pages + " page(s) when a player enters the world"); }
    }

    private static List<WorldIntroDef> usable(Collection<ResourceLocation> keys) {
        List<WorldIntroDef> usable = new ArrayList<>();
        for (Map.Entry<ResourceLocation, WorldIntroDef> entry : DEFS.entrySet()) {
            if ((keys.isEmpty() || keys.contains(entry.getKey())) && ContentRegistry.available(entry.getValue().requires, entry.getKey())) { usable.add(entry.getValue()); }
        }
        return usable;
    }

    public static List<ResourceLocation> keysFor(EntityPlayerMP player) {
        List<ResourceLocation> keys = new ArrayList<>();
        for (Map.Entry<ResourceLocation, WorldIntroDef> entry : DEFS.entrySet()) {
            CardWhen when = WHEN.get(entry.getKey());
            if (ContentRegistry.available(entry.getValue().requires, entry.getKey()) && (when == null || !when.fails(player))) { keys.add(entry.getKey()); }
        }
        return keys;
    }

    public static List<IntroPageDef> pages() { return pages(Collections.emptyList()); }

    public static List<IntroPageDef> pages(Collection<ResourceLocation> keys) {
        List<IntroPageDef> pages = new ArrayList<>();
        for (WorldIntroDef def : usable(keys)) { pages.addAll(def.pages); }
        return Collections.unmodifiableList(pages);
    }

    public static boolean once(Collection<ResourceLocation> keys) {
        for (WorldIntroDef def : usable(keys)) {
            if (def.once) { return true; }
        }
        return false;
    }

    @Nullable public static ResourceLocation music(Collection<ResourceLocation> keys) {
        for (WorldIntroDef def : usable(keys)) {
            if (def.music != null) { return def.music; }
        }
        return null;
    }
}
