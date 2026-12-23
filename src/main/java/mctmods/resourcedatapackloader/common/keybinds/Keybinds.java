package mctmods.resourcedatapackloader.common.keybinds;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.clientevents.WhenReach;
import mctmods.resourcedatapackloader.common.command.custom.PackCommands;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;
import mctmods.resourcedatapackloader.common.util.PressCooldown;
import mctmods.resourcedatapackloader.common.util.entity.RunTarget;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public final class Keybinds {
    private static final String MAIN = "main";
    private static final List<String> KEYS = List.of("requires", "key", "name", "category", "runs", "cooldown", "command", "when");
    private static final List<KeybindDef> DEFS = new ArrayList<>();
    private static final PackGeneration GENERATION = new PackGeneration();

    private Keybinds() {}

    public static synchronized List<KeybindDef> all() {
        if (GENERATION.stale()) { PackGeneration.reload(DEFS, PackManager.KEYBINDS, "keybind file", "keybinds", "keybind(s)", Keybinds::read); }
        return DEFS;
    }

    @Nullable public static KeybindDef find(String id) {
        for (KeybindDef def : all()) {
            if (def.id.equals(id)) { return def; }
        }
        return null;
    }

    public static List<KeybindDef> commands() {
        List<KeybindDef> named = new ArrayList<>();
        for (KeybindDef def : all()) {
            if (def.command != null) { named.add(def); }
        }
        return named;
    }

    public static boolean anyWhen(Predicate<CardWhen> test) {
        for (KeybindDef def : all()) {
            if (def.when != null && test.test(def.when)) { return true; }
        }
        return false;
    }

    public static boolean needsStages() { return anyWhen(when -> !when.tag.isEmpty() || !when.noTag.isEmpty()); }

    public static String categoryPath(String text) {
        String clean = text.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_.-]", "_");
        return clean.isEmpty() ? MAIN : clean;
    }

    public static void generateLang() {
        for (KeybindDef def : all()) {
            String path = categoryPath(def.category);
            if (MAIN.equals(path) && !ContentCurios.missing()) { continue; }
            GeneratedResources.putLang(ResourceDataPackLoader.MOD_ID, "key.category." + ResourceDataPackLoader.MOD_ID + "." + path, def.category.isBlank() ? "RDPL" : def.category);
        }
    }

    public static void press(ServerPlayer player, String id) {
        KeybindDef def = find(id);
        if (def == null || PressCooldown.cooling(player, id, def.cooldown)) { return; }
        if (def.runs != null) { def.runs.start(player, player.level(), player.blockPosition()); }
        ScriptPlayerEvents.keyPressed(player, id);
    }

    private static void read(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String code = Json.text(json, "key", "");
        String name = Json.text(json, "name", "");
        if (code.isEmpty() || name.isEmpty() || name.indexOf(':') >= 0) {
            ContentLog.LOGGER.error("Keybind file {} needs a key and a name without a colon, ignoring it", key);
            return;
        }
        for (KeybindDef other : DEFS) {
            if (other.name.equals(name)) {
                ContentLog.LOGGER.error("Keybind file {} has the name '{}', which {} already uses, ignoring it", key, name, other.id);
                return;
            }
        }
        RunTarget runs = json.has("runs") ? RunTarget.parse(Json.text(json, "runs", ""), key) : null;
        String command = Json.getLowerString(json, "command", "");
        if (!command.isEmpty() && (!PackCommands.NAME.matcher(command).matches() || runs == null || runs.function() == null)) {
            ContentLog.LOGGER.error("Keybind file {} has the command '{}', which needs lowercase letters, digits and underscores and a runs that is a function, ignoring the command", key, command);
            command = "";
        }
        int cooldown = Math.max(0, Json.getInt(json, "cooldown", 0));
        CardWhen when = json.has("when") ? CardParser.when(Json.object(json, "when"), key, "Keybind file") : null;
        List<String> unreadable = when == null ? List.of() : WhenReach.serverOnly(when);
        if (!unreadable.isEmpty()) {
            ContentLog.LOGGER.error("Keybind file {} has when keys {}, which are only testable on the server, ignoring the file", key, unreadable);
            return;
        }
        DEFS.add(new KeybindDef(key.toString(), code, name, Json.getString(json, "category", "RDPL"), runs, cooldown, command.isEmpty() ? null : command, when));
    }
}
