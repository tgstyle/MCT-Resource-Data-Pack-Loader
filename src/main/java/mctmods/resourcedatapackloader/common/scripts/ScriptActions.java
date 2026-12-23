package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.util.messages.Denials;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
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
        Object actor = bindings.get(ScriptEvents.ENTITY);
        Entity entity = actor instanceof Entity ? (Entity) actor : null;
        if (entry.when != null && failsWhen(entry, entry.when, world, pos, player, entity)) { return entry.denyCancels; }
        if (entry.runs != null) { entry.runs.start(player, entity, world, pos); }
        boolean cancelled = entry.cancel;
        if (entry.script != null && scriptVerdict(entry, bindings, disable)) { cancelled = true; }
        return cancelled;
    }

    private static boolean failsWhen(ScriptEventDef entry, CardWhen when, World world, BlockPos pos, @Nullable EntityPlayer player, @Nullable Entity entity) {
        boolean fails;
        if (player instanceof EntityPlayerMP) { fails = when.fails((EntityPlayerMP) player); }
        else if (entity != null && !(entity instanceof EntityPlayer)) { fails = when.failsForMob(entity); }
        else { fails = when.failsAt(world, pos); }
        if (fails && player != null && entry.deny != null) { Denials.show(player, entry.id, entry.deny); }
        return fails;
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
