package mctmods.resourcedatapackloader.common.loot;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public final class JsonMembersCodec<T> extends MapCodec<T> {
    private final Function<JsonObject, T> reader;
    private final Function<T, JsonObject> writer;

    public JsonMembersCodec(Function<JsonObject, T> reader, Function<T, JsonObject> writer) {
        this.reader = reader;
        this.writer = writer;
    }

    @Override public <O> Stream<O> keys(DynamicOps<O> ops) { return Stream.empty(); }

    @Override public <O> DataResult<T> decode(DynamicOps<O> ops, MapLike<O> input) {
        JsonObject json = new JsonObject();
        input.entries().forEach(pair -> ops.getStringValue(pair.getFirst()).result().ifPresent(key -> json.add(key, ops.convertTo(JsonOps.INSTANCE, pair.getSecond()))));
        return DataResult.success(reader.apply(json));
    }

    @Override public <O> RecordBuilder<O> encode(T input, DynamicOps<O> ops, RecordBuilder<O> prefix) {
        for (Map.Entry<String, JsonElement> each : writer.apply(input).entrySet()) { prefix.add(each.getKey(), JsonOps.INSTANCE.convertTo(ops, each.getValue())); }
        return prefix;
    }
}
