package mctmods.resourcedatapackloader.common.scripts.call;

import com.google.gson.JsonElement;
import mctmods.resourcedatapackloader.common.cards.CardFire;
import mctmods.resourcedatapackloader.common.cards.CardRule;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.dialogs.ContentDialogs;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.GateDef;
import mctmods.resourcedatapackloader.common.pack.definitions.villages.DialogDef;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scripts.RdplGateApi;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.common.util.loot.Rewards;
import mctmods.resourcedatapackloader.common.zones.ZoneRules;
import mctmods.resourcedatapackloader.common.zones.ZoneWatch;
import mctmods.resourcedatapackloader.core.rhino.Context;
import mctmods.resourcedatapackloader.core.rhino.Function;
import mctmods.resourcedatapackloader.core.rhino.Scriptable;
import mctmods.resourcedatapackloader.core.rhino.ScriptableObject;
import mctmods.resourcedatapackloader.core.rhino.Undefined;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldServer;

public final class ScriptDrive {
    private static final Map<String, String> FOLDERS = folders();

    private ScriptDrive() {}

    private static Map<String, String> folders() {
        Map<String, String> found = new HashMap<>();
        found.put("block_drops", PackManager.BLOCK_DROPS);
        found.put("mob_drops", PackManager.MOB_DROPS);
        found.put("player_loot", PackManager.PLAYER_LOOT);
        found.put("craft_rules", PackManager.CRAFT_RULES);
        found.put("recipe_swaps", PackManager.RECIPE_SWAPS);
        found.put("recipe_locks", PackManager.RECIPE_LOCKS);
        found.put("recipe_removals", PackManager.RECIPE_REMOVALS);
        found.put("gates", PackManager.GATES);
        found.put("cards", PackManager.CARDS);
        found.put("dialogs", PackManager.DIALOGS);
        found.put("zones", PackManager.ZONES);
        found.put("ranks", PackManager.RANKS);
        found.put("hurt_rules", PackManager.HURT_RULES);
        found.put("spawn_swaps", PackManager.SPAWN_SWAPS);
        found.put("spawn_locks", PackManager.SPAWN_LOCKS);
        found.put("schedules", PackManager.SCHEDULES);
        found.put("commands", PackManager.COMMANDS);
        found.put("command_guards", PackManager.COMMAND_GUARDS);
        found.put("diets", PackManager.DIETS);
        found.put("entities", PackManager.ENTITIES);
        found.put("entity_overrides", PackManager.ENTITY_OVERRIDES);
        found.put("overrides", PackManager.OVERRIDES);
        found.put("scoring", PackManager.SCORING);
        found.put("raids", PackManager.RAIDS);
        found.put("teams", PackManager.TEAMS);
        found.put("games", PackManager.GAMES);
        found.put("dice", PackManager.DICE);
        found.put("hearts", PackManager.HEARTS);
        found.put("orders", PackManager.ORDERS);
        found.put("weights", PackManager.WEIGHTS);
        found.put("fuels", PackManager.FUELS);
        found.put("breeding", PackManager.BREEDING);
        found.put("scripts", PackManager.SCRIPTS);
        found.put("worldintro", PackManager.WORLDINTRO);
        return found;
    }

    public static boolean run(String kind, String id, @Nullable Object args, WorldServer world, @Nullable EntityPlayer player) {
        switch (kind) {
            case "card": return card(id, args, player);
            case "dialog": return dialog(id, player);
            case "gate": return gate(id, player);
            case "command": return Functions.command(world, player, id);
            case "round": return round(id, world);
            case "zone": return zone(id, player);
            default:
                ContentLog.LOGGER.error("A script runs the kind {}, which is not card, dialog, gate, command, round or zone, so nothing is started", kind);
                return false;
        }
    }

    private static boolean card(String id, @Nullable Object args, @Nullable EntityPlayer player) {
        CardRule rule = CardRules.find(id);
        if (rule == null) { return failed("card", id, "is not a card this pack keeps"); }
        if (!(player instanceof EntityPlayerMP)) { return failed("card", id, "needs a player"); }
        Map<String, String> given = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : plain(args).entrySet()) { given.put(entry.getKey(), text(entry.getValue())); }
        CardFire.show(rule, (EntityPlayerMP) player, given);
        return true;
    }

    private static boolean dialog(String id, @Nullable EntityPlayer player) {
        DialogDef def = ContentDialogs.find(id);
        if (def == null) { return failed("dialog", id, "is not a dialog this pack keeps"); }
        if (!(player instanceof EntityPlayerMP)) { return failed("dialog", id, "needs a player"); }
        DialogTalk.open((EntityPlayerMP) player, def);
        return true;
    }

    private static boolean gate(String id, @Nullable EntityPlayer player) {
        GateDef def = ContentGates.find(id);
        if (def == null) { return failed("gate", id, "is not a gate this pack keeps"); }
        if (player == null) { return failed("gate", id, "needs a player"); }
        return new RdplGateApi(def, player).open();
    }

    private static boolean round(String id, WorldServer world) {
        MinecraftServer server = world.getMinecraftServer();
        if (!ContentScoring.all().containsKey(id)) { return failed("round", id, "is not a score file this pack keeps"); }
        if (ContentScoring.roundRunning()) { return failed("round", id, "cannot start while a round is going"); }
        if (server == null) { return failed("round", id, "needs a server"); }
        ContentScoring.starting(server);
        return true;
    }

    private static boolean zone(String id, @Nullable EntityPlayer player) {
        ZoneDef zone = ZoneRules.find(id);
        if (zone == null || zone.hooks == null || zone.hooks.enter == null) { return failed("zone", id, "is not a zone with an enter hook"); }
        if (player == null) { return failed("zone", id, "needs a player"); }
        ZoneWatch.fire(zone.hooks.enter, zone, player);
        return true;
    }

    private static boolean failed(String kind, String id, String why) {
        ContentLog.LOGGER.error("A script runs the {} {}, which {}, so nothing is started", kind, id, why);
        return false;
    }

    public static List<ItemStack> loot(WorldServer world, @Nullable EntityPlayer player, String table) {
        return Rewards.roll(world, player == null ? world.getSpawnPoint() : player.getPosition(), player, table);
    }

    public static Object def(String kind, String id) {
        String folder = FOLDERS.get(kind);
        if (folder == null) {
            ContentLog.LOGGER.error("A script reads the definition kind {}, which this pack does not keep, so it gets undefined", kind);
            return Undefined.instance;
        }
        ResourceLocation key = new ResourceLocation(id);
        String text = PackManager.get().read(key.getNamespace(), key.getPath(), folder, PackManager.JSON);
        Scriptable scope = ScriptEngine.scope();
        Context cx = Context.getCurrentContext();
        if (text == null || scope == null || cx == null) {
            ContentLog.LOGGER.error("A script reads the {} definition {}, which no pack provides or no script is running, so it gets undefined", kind, id);
            return Undefined.instance;
        }
        JsonElement json;
        try { json = Json.parse(text); }
        catch (RuntimeException bad) {
            ContentLog.LOGGER.error("A script reads the {} definition {}, which is not valid JSON ({}), so it gets undefined", kind, id, bad.getMessage());
            return Undefined.instance;
        }
        return build(json, cx, scope);
    }

    @Nullable private static Object build(JsonElement json, Context cx, Scriptable scope) {
        if (json.isJsonObject()) {
            Scriptable object = cx.newObject(scope);
            for (Map.Entry<String, JsonElement> entry : json.getAsJsonObject().entrySet()) { ScriptableObject.putProperty(object, entry.getKey(), build(entry.getValue(), cx, scope)); }
            return frozen(object, cx, scope);
        }
        if (json.isJsonArray()) {
            List<Object> items = new ArrayList<>();
            for (JsonElement item : json.getAsJsonArray()) { items.add(build(item, cx, scope)); }
            return frozen(cx.newArray(scope, items.toArray()), cx, scope);
        }
        if (json.isJsonNull()) { return null; }
        if (json.getAsJsonPrimitive().isBoolean()) { return json.getAsBoolean(); }
        return json.getAsJsonPrimitive().isNumber() ? (Object) json.getAsDouble() : json.getAsString();
    }

    private static Scriptable frozen(Scriptable made, Context cx, Scriptable scope) {
        Scriptable object = (Scriptable) ScriptableObject.getProperty(scope, "Object");
        ((Function) ScriptableObject.getProperty(object, "freeze")).call(cx, scope, object, new Object[] {made});
        return made;
    }

    public static Map<String, Object> plain(@Nullable Object given) {
        Object value = given instanceof Wrapper ? ((Wrapper) given).unwrap() : given;
        Map<String, Object> found = new LinkedHashMap<>();
        if (!(value instanceof Map)) { return found; }
        for (Map.Entry<?, ?> entry : ((Map<?, ?>) value).entrySet()) {
            Object member = entry.getValue() instanceof Wrapper ? ((Wrapper) entry.getValue()).unwrap() : entry.getValue();
            if (member != null && !Undefined.isUndefined(member)) { found.put(String.valueOf(entry.getKey()), member); }
        }
        return found;
    }

    private static String text(Object value) {
        if (value instanceof Number && ((Number) value).doubleValue() == Math.rint(((Number) value).doubleValue())) { return Long.toString(((Number) value).longValue()); }
        return String.valueOf(value);
    }
}
