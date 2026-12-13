package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.messages.Denials;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

final class ScriptActions {
    static final String REPLACED = "replaced";

    private ScriptActions() {}

    static boolean apply(ScriptEventDef entry, World world, BlockPos pos, Map<String, Object> bindings, boolean disable) {
        Object given = bindings.get(ScriptEvents.PLAYER);
        EntityPlayer player = given instanceof EntityPlayer ? (EntityPlayer) given : null;
        if (entry.when != null && failsWhen(entry.when, entry, player)) { return false; }
        if (entry.runs != null) { entry.runs.start(player, world, pos); }
        boolean cancelled = entry.cancel;
        if (entry.script != null && scriptVerdict(entry, bindings, disable)) { cancelled = true; }
        return cancelled;
    }

    private static boolean failsWhen(CardWhen when, ScriptEventDef entry, @Nullable EntityPlayer player) {
        if (!(player instanceof EntityPlayerMP)) { return true; }
        if (!when.fails((EntityPlayerMP) player)) { return false; }
        if (entry.deny != null) { Denials.show(player, entry.id, entry.deny); }
        return true;
    }

    private static boolean scriptVerdict(ScriptEventDef entry, Map<String, Object> bindings, boolean disable) {
        if (ScriptEventDef.CHAT.equals(entry.kind)) {
            String text = ScriptEngine.text(entry.script, bindings);
            if (ScriptEngine.CANCEL.equals(text)) { return true; }
            if (text != null) {
                bindings.put(REPLACED, text);
                bindings.put("message", text);
            }
            return false;
        }
        return ScriptEngine.CANCEL.equals(ScriptEngine.run(entry.script, bindings, disable, entry.id));
    }
}
