package mctmods.resourcedatapackloader.common.scripts.call;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class RunSpec {
    private static final RunSpec EMPTY = new RunSpec(null, null);
    private static final List<String> KEYS = keys();

    @Nullable public final String runs;
    @Nullable public final ScriptRef script;

    private RunSpec(@Nullable String runs, @Nullable ScriptRef script) {
        this.runs = runs;
        this.script = script;
    }

    private static List<String> keys() { return Lists.plus(ScriptRef.KEYS, Collections.singletonList(Json.RUNS)); }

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
        ScriptRef script = hasScript ? ScriptRef.read(new ResourceLocation(owner), object) : null;
        if (hasScript && script == null) { return EMPTY; }
        return of(Json.text(object, Json.RUNS, ""), script);
    }

    public boolean scriptCancels(Entity entity, Map<String, Object> bindings) {
        return script != null && ScriptCall.cancels(script, entity.world, entity instanceof EntityPlayer ? (EntityPlayer) entity : null, entity.getPosition(), bindings);
    }

    public void runFunction(Entity entity, String label) {
        if (runs != null) { Functions.runAs(entity, runs, label); }
    }

    public boolean runAs(Entity entity, String label, Map<String, Object> bindings) {
        runFunction(entity, label);
        return scriptCancels(entity, bindings);
    }

    public void runAt(World world, BlockPos pos, String label, Map<String, Object> bindings) { runCancels(world, null, pos, label, bindings); }

    public boolean runCancels(World world, @Nullable EntityPlayer by, BlockPos pos, String label, Map<String, Object> bindings) {
        if (runs != null) {
            if (by != null) { Functions.runAs(by, runs, label); }
            else { Functions.runAt(world, pos, runs, label); }
        }
        return script != null && ScriptCall.cancels(script, world, by, pos, bindings);
    }

    public void run(MinecraftServer server, String label, Map<String, Object> bindings) {
        if (runs != null) { Functions.run(server, runs, label); }
        if (script != null) { ScriptCall.cancels(script, server.getWorld(0), null, BlockPos.ORIGIN, bindings); }
    }
}
