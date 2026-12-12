package mctmods.resourcedatapackloader.common.scripts.call;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Context;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public final class ScriptCall {
    private static final Object FAILED = new Object();

    private ScriptCall() {}

    public static boolean holdsBack(ScriptRef script, World world, @Nullable EntityPlayer player, BlockPos pos, Map<String, Object> placeValues) { return holdsBack(script, null, world, player, pos, placeValues); }

    public static boolean holdsBack(ScriptRef script, @Nullable String entry, World world, @Nullable EntityPlayer player, BlockPos pos, Map<String, Object> placeValues) {
        if (!(world instanceof WorldServer)) { return false; }
        Object result = ScriptEngine.result(script, bindings((WorldServer) world, player, pos, placeValues), FAILED);
        if (result == FAILED) {
            ScriptEngine.logHeldBack(script, entry);
            return true;
        }
        return !Context.toBoolean(result);
    }

    public static boolean cancels(ScriptRef script, World world, @Nullable EntityPlayer player, BlockPos pos, Map<String, Object> triggerValues) {
        if (!(world instanceof WorldServer)) { return false; }
        return ScriptEngine.CANCEL.equals(ScriptEngine.run(script, bindings((WorldServer) world, player, pos, triggerValues)));
    }

    private static Map<String, Object> bindings(WorldServer world, @Nullable EntityPlayer player, BlockPos pos, Map<String, Object> values) {
        Map<String, Object> bindings = ScriptEvents.bind(world, player);
        bindings.put(ScriptEvents.PLAYER, player);
        bindings.put(ScriptEvents.POS, pos);
        bindings.putAll(values);
        return bindings;
    }
}
