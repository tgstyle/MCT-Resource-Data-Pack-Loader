package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;

public class ScriptFunction extends LootFunction {
    private static final Object FAILED = new Object();
    private final JsonObject source;
    private final ScriptRef script;

    public ScriptFunction(LootCondition[] conditions, JsonObject source, ScriptRef script) {
        super(conditions);
        this.source = source;
        this.script = script;
    }

    @Override @Nonnull public ItemStack apply(@Nonnull ItemStack stack, @Nonnull Random rand, @Nonnull LootContext context) {
        Entity looted = context.getLootedEntity();
        Entity killer = context.getKillerPlayer();
        EntityPlayer player = killer instanceof EntityPlayer ? (EntityPlayer) killer : null;
        BlockPos pos = looted != null ? looted.getPosition() : player != null ? player.getPosition() : BlockPos.ORIGIN;
        Map<String, Object> bindings = ScriptEvents.bind(context.getWorld(), player);
        bindings.put(ScriptEvents.ITEM, stack);
        bindings.put(ScriptEvents.ENTITY, looted);
        bindings.put(ScriptEvents.PLAYER, player);
        bindings.put(ScriptEvents.POS, pos);
        Object result = ScriptEngine.result(script, bindings, FAILED);
        if (result instanceof Wrapper) { result = ((Wrapper) result).unwrap(); }
        return result instanceof ItemStack ? (ItemStack) result : stack;
    }

    public static class Serializer extends LootFunction.Serializer<ScriptFunction> {
        public Serializer() { super(ResourceDataPackLoader.rdpl("script"), ScriptFunction.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull ScriptFunction value, @Nonnull JsonSerializationContext context) {
            for (Map.Entry<String, JsonElement> each : value.source.entrySet()) { json.add(each.getKey(), each.getValue()); }
        }

        @Override @Nonnull public ScriptFunction deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context, @Nonnull LootCondition[] conditions) {
            JsonObject members = new JsonObject();
            for (String key : ScriptRef.KEYS) {
                if (json.has(key)) { members.add(key, json.get(key)); }
            }
            ScriptRef script = ScriptRef.read(ResourceDataPackLoader.rdpl("script"), members);
            if (script == null) { throw new JsonSyntaxException("rdpl:script function needs a script or scriptFile"); }
            return new ScriptFunction(conditions, members, script);
        }
    }
}
