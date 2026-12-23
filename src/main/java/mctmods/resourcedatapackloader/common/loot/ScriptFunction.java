package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.core.rhino.Wrapper;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public final class ScriptFunction extends LootItemConditionalFunction {
    private static final Object FAILED = new Object();
    public static final MapCodec<ScriptFunction> CODEC = RecordCodecBuilder.<ScriptFunction>mapCodec(instance -> commonFields(instance)
            .and(new JsonMembersCodec<>(ScriptFunction::members, Function.identity()).forGetter((ScriptFunction function) -> function.source))
            .apply(instance, ScriptFunction::new))
            .validate(function -> function.script == null ? DataResult.error(() -> "rdpl:script function needs a script or scriptFile") : DataResult.success(function));
    private final JsonObject source;
    @Nullable private final ScriptRef script;

    private ScriptFunction(List<LootItemCondition> conditions, JsonObject source) {
        super(conditions);
        this.source = source;
        this.script = ScriptRef.read(ScriptCondition.ID, source);
    }

    private static JsonObject members(JsonObject json) {
        JsonObject members = new JsonObject();
        for (Map.Entry<String, JsonElement> each : json.entrySet()) {
            if (ScriptRef.KEYS.contains(each.getKey())) { members.add(each.getKey(), each.getValue()); }
        }
        return members;
    }

    @Override @Nonnull public LootItemFunctionType<ScriptFunction> getType() { return LootFunctions.SCRIPT.get(); }

    @Override @Nonnull protected ItemStack run(@Nonnull ItemStack stack, @Nonnull LootContext context) {
        if (script == null) { return stack; }
        ScriptCondition.Subject subject = ScriptCondition.Subject.of(context);
        Map<String, Object> bindings = ScriptEvents.bind(context.getLevel(), subject.player());
        bindings.put("item", stack);
        bindings.put(ScriptEvents.ENTITY, subject.looted());
        bindings.put(ScriptEvents.PLAYER, subject.player());
        bindings.put(ScriptEvents.POS, subject.pos());
        Object result = ScriptEngine.result(script, bindings, FAILED);
        if (result instanceof Wrapper wrapper) { result = wrapper.unwrap(); }
        return result instanceof ItemStack made ? made : stack;
    }
}
