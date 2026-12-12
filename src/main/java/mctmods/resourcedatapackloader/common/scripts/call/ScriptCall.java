package mctmods.resourcedatapackloader.common.scripts.call;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Context;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class ScriptCall {
    private static final Object FAILED = new Object();

    private ScriptCall() {}

    public static boolean holdsBack(ScriptRef script, Level level, @Nullable Player player, BlockPos pos, Map<String, Object> placeValues) {
        return holdsBack(script, null, level, player, pos, placeValues);
    }

    public static boolean holdsBack(ScriptRef script, @Nullable String entry, Level level, @Nullable Player player, BlockPos pos, Map<String, Object> placeValues) {
        if (!(level instanceof ServerLevel server)) { return false; }
        Object result = ScriptEngine.result(script, bindings(server, player, pos, placeValues), FAILED);
        if (result == FAILED) {
            ScriptEngine.logHeldBack(script, entry);
            return true;
        }
        return !Context.toBoolean(result);
    }

    public static boolean cancels(ScriptRef script, Level level, @Nullable Player player, BlockPos pos, Map<String, Object> triggerValues) {
        if (!(level instanceof ServerLevel server)) { return false; }
        return ScriptEngine.CANCEL.equals(ScriptEngine.run(script, bindings(server, player, pos, triggerValues)));
    }

    private static Map<String, Object> bindings(ServerLevel level, @Nullable Player player, BlockPos pos, Map<String, Object> values) {
        Map<String, Object> bindings = ScriptEvents.bind(level, player);
        bindings.put(ScriptEvents.PLAYER, player);
        bindings.put(ScriptEvents.POS, pos);
        bindings.putAll(values);
        return bindings;
    }
}
