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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

final class ScriptActions {
    static final String REPLACED = "replaced";

    private ScriptActions() {}

    static boolean apply(ScriptEventDef entry, ServerLevel level, BlockPos pos, Map<String, Object> bindings, boolean disable) {
        Player player = bindings.get(ScriptEvents.PLAYER) instanceof Player given ? given : null;
        Entity entity = bindings.get(ScriptEvents.ENTITY) instanceof Entity actor ? actor : null;
        if (entry.when() != null && failsWhen(entry, entry.when(), level, pos, player, entity)) { return entry.denyCancels(); }
        if (entry.runs() != null) { entry.runs().start(player, entity, level, pos); }
        boolean cancelled = entry.cancel();
        if (entry.script() != null && scriptVerdict(entry, bindings, disable)) { cancelled = true; }
        return cancelled;
    }

    private static boolean failsWhen(ScriptEventDef entry, CardWhen when, ServerLevel level, BlockPos pos, @Nullable Player player, @Nullable Entity entity) {
        boolean fails;
        if (player instanceof ServerPlayer served) { fails = when.fails(served); }
        else if (entity != null && !(entity instanceof Player)) { fails = when.failsForMob(entity); }
        else { fails = when.failsAt(level, pos); }
        if (fails && player instanceof ServerPlayer served && entry.deny() != null) { Denials.show(served, entry.id(), entry.deny()); }
        return fails;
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
