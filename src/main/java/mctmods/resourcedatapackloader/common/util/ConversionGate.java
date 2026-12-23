package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.common.scripts.call.ScriptCall;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class ConversionGate {
    public static final List<String> KEYS = Lists.plus(ScriptRef.KEYS, Collections.singletonList("when"));
    @Nullable private final CardWhen when;
    @Nullable private final ScriptRef script;

    private ConversionGate(@Nullable CardWhen when, @Nullable ScriptRef script) {
        this.when = when;
        this.script = script;
    }

    @Nullable public static ConversionGate read(ResourceLocation key, JsonObject json, String kind) {
        CardWhen when = json.has("when") ? CardParser.when(Json.getJsonObject(json, "when"), key, kind) : null;
        ScriptRef script = ScriptRef.read(key, json);
        return when == null && script == null ? null : new ConversionGate(when, script);
    }

    public static boolean blocks(@Nullable ConversionGate gate, World world, BlockPos pos, Map<String, Object> bindings) { return gate != null && gate.blocks(world, pos, bindings); }

    private boolean blocks(World world, BlockPos pos, Map<String, Object> bindings) {
        if (when != null && when.failsAt(world, pos)) { return true; }
        return script != null && ScriptCall.holdsBack(script, world, null, pos, bindings);
    }
}
