package mctmods.resourcedatapackloader.common.command.custom;

import mctmods.resourcedatapackloader.common.keybinds.KeybindDef;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.CommandDispatcher;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.ResourceLocation;

public final class PackCommands {
    public static final Pattern NAME = Pattern.compile("[a-z0-9_]+");
    private static final List<String> COMMAND_KEYS = List.of("requires", "runs", "script", "scriptFile", "name", "permission", "args", "include", "side", "show", "hide", "sound", "volume", "pitch");
    private static final String SERVER = "server";
    private static final String CLIENT = "client";
    private static final List<String> ARG_KEYS = List.of("name", "optional", "type", "default");
    private static final List<String> TYPES = List.of(CommandArg.PLAYER, CommandArg.INT, CommandArg.NUMBER, CommandArg.STRING, CommandArg.TEXT);

    private PackCommands() {}

    public interface ClientBody {
        void run(String name, @Nullable ScriptRef script, ClientCommandActions actions, Map<String, Object> bindings);
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        Json.eachObject(PackManager.COMMANDS, "command file", (key, json) -> read(dispatcher, key, json, null, Set.of()));
        for (KeybindDef def : Keybinds.commands()) { add(dispatcher, def); }
    }

    public static void registerClient(CommandDispatcher<CommandSourceStack> dispatcher, Set<String> registered, ClientBody body) { Json.eachObject(PackManager.COMMANDS, "command file", (key, json) -> read(dispatcher, key, json, body, registered)); }

    private static void read(CommandDispatcher<CommandSourceStack> dispatcher, ResourceLocation key, JsonObject json, @Nullable ClientBody body, Set<String> registered) {
        boolean client = body != null;
        if (!client) { Json.unknownKeys(json, "the top level", COMMAND_KEYS); }
        if (!ContentRegistry.available(Json.strings(json, "requires"), key)) { return; }
        String side = Json.getLowerString(json, "side", SERVER);
        if (!SERVER.equals(side) && !CLIENT.equals(side)) {
            if (!client) { ContentLog.LOGGER.error("Command file {} has the side '{}', which is not server or client, ignoring it", key, side); }
            return;
        }
        if (CLIENT.equals(side) != client) {
            if (!client) { VanillaClients.clientDrawn(key, "side"); }
            return;
        }
        if (client && Config.content.vanillaClients()) { return; }
        String runs = Json.getString(json, Json.RUNS, "").trim();
        if (client && !runs.isEmpty()) {
            ContentLog.LOGGER.error("Command file {} is a client command and uses runs, which only runs on the server, ignoring it", key);
            return;
        }
        boolean inline = !Json.getString(json, "script", "").trim().isEmpty();
        boolean file = !Json.getString(json, "scriptFile", "").trim().isEmpty();
        boolean hasScript = inline || file;
        if (!client && ClientCommandActions.present(json)) {
            ContentLog.LOGGER.error("Command file {} uses {}, which only a command with the side client has, ignoring it", key, ClientCommandActions.KEYS);
            return;
        }
        ClientCommandActions actions = client ? ClientCommandActions.read(json) : null;
        int bodies = (runs.isEmpty() ? 0 : 1) + (inline ? 1 : 0) + (file ? 1 : 0);
        if (bodies == 0 && actions != null && !actions.idle()) { bodies = 1; }
        if (bodies == 0) {
            ContentLog.LOGGER.error("Command file {} names no function to run, ignoring it", key);
            return;
        }
        if (bodies > 1) {
            ContentLog.LOGGER.error("Command file {} has more than one of runs, script and scriptFile, ignoring it", key);
            return;
        }
        ScriptRef script = hasScript ? ScriptRef.readCommand(key, json) : null;
        if (hasScript && script == null) { return; }
        String name = Json.getString(json, "name", key.getPath()).trim().toLowerCase(Locale.ROOT);
        if (!NAME.matcher(name).matches()) {
            ContentLog.LOGGER.error("Command file {} has the name '{}', which is not lowercase letters, digits and underscores, ignoring it", key, name);
            return;
        }
        if (taken(dispatcher, name)) {
            if (client && !registered.contains(name)) { ContentLog.LOGGER.error("Client command /{} is already used by another client command, ignoring it", name); }
            else { ContentLog.LOGGER.error("Command file {} names the command /{}, which another command already uses, ignoring it", key, name); }
            return;
        }
        int permission = permission(key, json);
        List<CommandArg> args = arguments(key, json, hasScript);
        Consumer<Map<String, Object>> local = null;
        if (client) {
            registered.add(name);
            local = bindings -> body.run(name, script, actions, bindings);
        }
        else if (!hasScript) { warnPlaceholders(key, runs, args); }
        dispatcher.register(new PackCommand(name, client ? 0 : permission, args, hasScript || client ? null : runs, script, null, local).build());
    }

    private static boolean taken(CommandDispatcher<CommandSourceStack> dispatcher, String name) { return dispatcher.getRoot().getChild(name) != null; }

    private static void add(CommandDispatcher<CommandSourceStack> dispatcher, KeybindDef def) {
        if (taken(dispatcher, def.command)) {
            ContentLog.LOGGER.error("Keybind file {} names the command /{}, which another command already uses, ignoring the command", def.id, def.command);
            return;
        }
        dispatcher.register(new PackCommand(def.command, 0, List.of(), null, null, def.id, null).build());
    }

    private static int permission(ResourceLocation key, JsonObject json) {
        int level = Json.getInt(json, "permission", 2);
        if (level >= 0 && level <= 4) { return level; }
        ContentLog.LOGGER.error("Command file {} has permission {}, which is not 0 to 4, using 2", key, level);
        return 2;
    }

    private static List<CommandArg> arguments(ResourceLocation key, JsonObject json, boolean script) {
        List<CommandArg> args = new ArrayList<>();
        Set<String> names = new HashSet<>();
        JsonArray array = Json.getJsonArray(json, "args", new JsonArray());
        boolean optionalSeen = false;
        for (int i = 0; i < array.size(); i++) {
            JsonElement element = array.get(i);
            JsonObject object = element.isJsonObject() ? element.getAsJsonObject() : new JsonObject();
            Json.unknownKeys(object, "args", ARG_KEYS);
            String name = Json.getString(object, "name", "").trim();
            if (!NAME.matcher(name).matches()) {
                ContentLog.LOGGER.error("Command file {} has an argument with no usable name, ignoring that argument", key);
                continue;
            }
            if (script && (ScriptEvents.RDPL.equals(name) || ScriptEvents.SENDER.equals(name))) {
                ContentLog.LOGGER.error("Command file {} has an argument named {}, which a script command uses itself, ignoring that argument", key, name);
                continue;
            }
            if (!names.add(name)) {
                ContentLog.LOGGER.error("Command file {} has two arguments named {}, ignoring the second", key, name);
                continue;
            }
            boolean optional = Json.getBoolean(object, "optional", false);
            if (!optional && optionalSeen) {
                ContentLog.LOGGER.error("Command file {} has the required argument {} after an optional one, making it optional", key, name);
                optional = true;
            }
            optionalSeen |= optional;
            args.add(new CommandArg(name, type(key, object, i == array.size() - 1, name), optional, Json.getString(object, "default", "")));
        }
        return args;
    }

    private static String type(ResourceLocation key, JsonObject object, boolean last, String name) {
        String type = Json.getString(object, "type", CommandArg.STRING).trim().toLowerCase(Locale.ROOT);
        if (!TYPES.contains(type)) {
            ContentLog.LOGGER.error("Command file {} has the argument type '{}', which is not one of player, int, number, string and text, using string", key, type);
            return CommandArg.STRING;
        }
        if (CommandArg.TEXT.equals(type) && !last) {
            ContentLog.LOGGER.error("Command file {} has the text argument {} before the last one, using string", key, name);
            return CommandArg.STRING;
        }
        return type;
    }

    private static void warnPlaceholders(ResourceLocation key, String runs, List<CommandArg> args) {
        ResourceLocation function = ResourceLocation.tryParse(runs);
        String text = function == null ? null : PackManager.get().read(function.getNamespace(), function.getPath(), PackManager.FUNCTIONS, PackManager.MCFUNCTION);
        if (text == null) { return; }
        Set<String> known = new HashSet<>();
        for (CommandArg arg : args) { known.add(arg.name); }
        Set<String> warned = new HashSet<>();
        Matcher matcher = Functions.PLACEHOLDER.matcher(text);
        while (matcher.find()) {
            String used = matcher.group(1);
            if (!known.contains(used) && warned.add(used)) {
                ContentLog.LOGGER.error("Command file {} runs the function {}, which uses $({}) but the command has no argument by that name, so it is left as written", key, runs, used);
            }
        }
    }
}
