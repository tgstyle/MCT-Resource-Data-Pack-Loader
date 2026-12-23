package mctmods.resourcedatapackloader.common.loot;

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
import javax.annotation.Nonnull;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public final class ScriptFunction extends LootItemConditionalFunction {
    private static final Object FAILED = new Object();
    private final JsonObject source;
    private final ScriptRef script;

    private ScriptFunction(LootItemCondition[] conditions, JsonObject source, ScriptRef script) {
        super(conditions);
        this.source = source;
        this.script = script;
    }

    @Override @Nonnull public LootItemFunctionType getType() { return LootFunctions.SCRIPT.get(); }

    @Override @Nonnull protected ItemStack run(@Nonnull ItemStack stack, @Nonnull LootContext context) {
        ScriptCondition.Subject subject = ScriptCondition.Subject.of(context);
        Map<String, Object> bindings = ScriptEvents.bind(context.getLevel(), subject.player());
        bindings.put(ScriptEvents.ITEM, stack);
        bindings.put(ScriptEvents.ENTITY, subject.looted());
        bindings.put(ScriptEvents.PLAYER, subject.player());
        bindings.put(ScriptEvents.POS, subject.pos());
        Object result = ScriptEngine.result(script, bindings, FAILED);
        if (result instanceof Wrapper wrapper) { result = wrapper.unwrap(); }
        return result instanceof ItemStack made ? made : stack;
    }

    public static final class Serializer extends LootItemConditionalFunction.Serializer<ScriptFunction> {
        @Override public void serialize(@Nonnull JsonObject json, @Nonnull ScriptFunction value, @Nonnull JsonSerializationContext context) {
            super.serialize(json, value, context);
            for (Map.Entry<String, JsonElement> each : value.source.entrySet()) { json.add(each.getKey(), each.getValue()); }
        }

        @Override @Nonnull public ScriptFunction deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context, @Nonnull LootItemCondition[] conditions) {
            JsonObject members = new JsonObject();
            for (String key : ScriptRef.KEYS) {
                if (json.has(key)) { members.add(key, json.get(key)); }
            }
            ScriptRef script = ScriptRef.read(ScriptCondition.ID, members);
            if (script == null) { throw new JsonSyntaxException("rdpl:script function needs a script or scriptFile"); }
            return new ScriptFunction(conditions, members, script);
        }
    }
}
