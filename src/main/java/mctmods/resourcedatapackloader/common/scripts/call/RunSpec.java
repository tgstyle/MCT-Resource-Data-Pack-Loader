package mctmods.resourcedatapackloader.common.scripts.call;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class RunSpec {
    private static final RunSpec EMPTY = new RunSpec(null, null);
    private static final List<String> KEYS = Lists.plus(ScriptRef.KEYS, List.of(Json.RUNS));

    @Nullable public final String runs;
    @Nullable public final ScriptRef script;

    private RunSpec(@Nullable String runs, @Nullable ScriptRef script) {
        this.runs = runs;
        this.script = script;
    }

    public static RunSpec of(String runs, @Nullable ScriptRef script) {
        String named = runs.trim();
        return named.isEmpty() && script == null ? EMPTY : new RunSpec(named.isEmpty() ? null : named, script);
    }

    public static RunSpec empty() { return EMPTY; }

    public static RunSpec read(JsonObject json, String key, String owner) {
        if (!json.has(key)) { return EMPTY; }
        JsonElement value = json.get(key);
        if (Json.isString(value)) { return of(value.getAsString(), null); }
        if (!value.isJsonObject()) {
            ContentLog.LOGGER.error("{}: {} must be a function name or an object with runs, script, scriptFile, args and include, ignoring it", owner, key);
            return EMPTY;
        }
        JsonObject object = value.getAsJsonObject();
        Json.unknownKeys(object, owner + " " + key, KEYS);
        boolean hasScript = object.has("script") || object.has("scriptFile");
        ScriptRef script = hasScript ? ScriptRef.read(ownerId(owner), object) : null;
        if (hasScript && script == null) { return EMPTY; }
        return of(Json.text(object, Json.RUNS, ""), script);
    }

    private static Identifier ownerId(String owner) {
        Identifier parsed = Identifier.tryParse(owner);
        return parsed != null ? parsed : Identifier.fromNamespaceAndPath("rdpl", "unnamed");
    }

    public boolean scriptCancels(Entity entity, Map<String, Object> bindings) {
        return script != null && ScriptCall.cancels(script, entity.level(), entity instanceof Player player ? player : null, entity.blockPosition(), bindings);
    }

    public void runFunction(Entity entity, String label) {
        if (runs != null) { Functions.runAs(entity, runs, label); }
    }

    public boolean runAs(Entity entity, String label, Map<String, Object> bindings) {
        runFunction(entity, label);
        return scriptCancels(entity, bindings);
    }

    public void runAt(Level level, BlockPos pos, String label, Map<String, Object> bindings) { runCancels(level, null, pos, label, bindings); }

    public boolean runCancels(Level level, @Nullable Player by, BlockPos pos, String label, Map<String, Object> bindings) {
        if (runs != null) {
            if (by != null) { Functions.runAs(by, runs, label); }
            else if (level instanceof ServerLevel server) { Functions.runAt(server, pos, runs, label); }
        }
        return script != null && ScriptCall.cancels(script, level, by, pos, bindings);
    }

    public void run(MinecraftServer server, String label, Map<String, Object> bindings) {
        if (runs != null) { Functions.run(server, runs, label); }
        if (script != null) { ScriptCall.cancels(script, server.overworld(), null, BlockPos.ZERO, bindings); }
    }
}
