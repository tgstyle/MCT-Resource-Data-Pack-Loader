package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.messages.Denials;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

final class ScriptActions {
    static final String REPLACED = "replaced";

    private ScriptActions() {}

    static boolean apply(ScriptEventDef entry, ServerLevel level, BlockPos pos, Map<String, Object> bindings, boolean disable) {
        Player player = bindings.get(ScriptEvents.PLAYER) instanceof Player given ? given : null;
        if (entry.when() != null && failsWhen(entry.when(), entry, player)) { return false; }
        if (entry.runs() != null) { entry.runs().start(player, level, pos); }
        boolean cancelled = entry.cancel();
        if (entry.script() != null && scriptVerdict(entry, bindings, disable)) { cancelled = true; }
        return cancelled;
    }

    private static boolean failsWhen(CardWhen when, ScriptEventDef entry, @Nullable Player player) {
        if (!(player instanceof ServerPlayer served)) { return true; }
        if (!when.fails(served)) { return false; }
        if (entry.deny() != null) { Denials.show(served, entry.id(), entry.deny()); }
        return true;
    }

    private static boolean scriptVerdict(ScriptEventDef entry, Map<String, Object> bindings, boolean disable) {
        if (ScriptEventDef.CHAT.equals(entry.kind())) {
            String text = ScriptEngine.text(entry.script(), bindings);
            if (ScriptEngine.CANCEL.equals(text)) { return true; }
            if (text != null) {
                bindings.put(REPLACED, text);
                bindings.put("message", text);
            }
            return false;
        }
        return ScriptEngine.CANCEL.equals(ScriptEngine.run(entry.script(), bindings, disable, entry.id()));
    }
}
