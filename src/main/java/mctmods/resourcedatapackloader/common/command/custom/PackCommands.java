package mctmods.resourcedatapackloader.common.command.custom;

import mctmods.resourcedatapackloader.common.keybinds.KeybindDef;
import mctmods.resourcedatapackloader.common.keybinds.Keybinds;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.VanillaClients;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import net.minecraft.command.CommandHandler;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;

public final class PackCommands {
    public static final Pattern NAME = Pattern.compile("[a-z0-9_]+");
    private static final List<String> COMMAND_KEYS = Collections.unmodifiableList(Arrays.asList("requires", "runs", "script", "scriptFile", "name", "permission", "args", "include", "side", "show", "hide", "sound", "volume", "pitch"));
    private static final String SERVER = "server";
    private static final String CLIENT = "client";
    private static final List<String> ARG_KEYS = Collections.unmodifiableList(Arrays.asList("name", "optional", "type", "default"));
    private static final List<String> TYPES = Arrays.asList(CommandArg.PLAYER, CommandArg.INT, CommandArg.NUMBER, CommandArg.STRING, CommandArg.TEXT);

    private static final Map<String, CommandDef> DEFS = new HashMap<>();
    private static final Map<String, PackCommand> INSTANCES = new HashMap<>();

    private PackCommands() {}

    public static void register(FMLServerStartingEvent event) {
        INSTANCES.clear();
        DEFS.clear();
        reload(event.getServer());
    }

    public static void reload(MinecraftServer server) {
        CommandHandler handler = (CommandHandler) server.getCommandManager();
        Map<String, CommandDef> found = new LinkedHashMap<>();
        Json.eachObject(PackManager.COMMANDS, "command file", (key, json) -> read(handler, found, key, json, false));
        for (KeybindDef def : Keybinds.commands()) { add(handler, found, def); }
        for (Map.Entry<String, PackCommand> entry : INSTANCES.entrySet()) {
            if (!found.containsKey(entry.getKey()) && handler.getCommands().get(entry.getKey()) == entry.getValue()) { handler.getCommands().remove(entry.getKey()); }
        }
        DEFS.clear();
        DEFS.putAll(found);
        for (String name : found.keySet()) {
            PackCommand command = INSTANCES.get(name);
            if (command == null) {
                command = new PackCommand(name);
                INSTANCES.put(name, command);
                handler.registerCommand(command);
            }
            else if (handler.getCommands().get(name) != command) { handler.getCommands().put(name, command); }
        }
    }

    @Nullable static CommandDef def(String name) { return DEFS.get(name); }

    public static Map<String, CommandDef> clientDefs() {
        Map<String, CommandDef> found = new LinkedHashMap<>();
        Json.eachObject(PackManager.COMMANDS, "command file", (key, json) -> read(null, found, key, json, true));
        return found;
    }

    private static void read(@Nullable CommandHandler handler, Map<String, CommandDef> found, ResourceLocation key, JsonObject json, boolean client) {
        if (!client) { Json.unknownKeys(json, "the top level", COMMAND_KEYS); }
        if (!ContentRegistry.available(json, key)) { return; }
        String side = Json.getLowerString(json, "side", SERVER);
        if (!SERVER.equals(side) && !CLIENT.equals(side)) {
            if (!client) { ContentLog.LOGGER.error("Command file {} has the side '{}', which is not server or client, ignoring it", key, side); }
            return;
        }
        if (CLIENT.equals(side) != client) {
            if (!client) { VanillaClients.clientDrawn(key, "side"); }
            return;
        }
        if (client && Config.content.vanillaClients) { return; }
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
        String name = Json.getLowerString(json, "name", key.getPath());
        if (!NAME.matcher(name).matches()) {
            ContentLog.LOGGER.error("Command file {} has the name '{}', which is not lowercase letters, digits and underscores, ignoring it", key, name);
            return;
        }
        if (taken(handler, found, name)) {
            ContentLog.LOGGER.error("Command file {} names the command /{}, which another command already uses, ignoring it", key, name);
            return;
        }
        List<CommandArg> args = arguments(key, json, hasScript);
        if (!hasScript) { warnPlaceholders(key, runs, args); }
        found.put(name, new CommandDef(name, permission(key, json), args, hasScript ? null : runs, script, null, actions));
    }

    private static boolean taken(@Nullable CommandHandler handler, Map<String, CommandDef> found, String name) { return found.containsKey(name) || handler != null && handler.getCommands().containsKey(name) && handler.getCommands().get(name) != INSTANCES.get(name); }

    private static void add(CommandHandler handler, Map<String, CommandDef> found, KeybindDef def) {
        if (taken(handler, found, def.command)) {
            ContentLog.LOGGER.error("Keybind file {} names the command /{}, which another command already uses, ignoring the command", def.id, def.command);
            return;
        }
        found.put(def.command, new CommandDef(def.command, 0, Collections.emptyList(), null, null, def.id));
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
        String type = Json.getLowerString(object, "type", CommandArg.STRING);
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
        ResourceLocation function = new ResourceLocation(runs);
        String text = PackManager.get().read(function.getNamespace(), function.getPath(), PackManager.FUNCTIONS, PackManager.MCFUNCTION);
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
