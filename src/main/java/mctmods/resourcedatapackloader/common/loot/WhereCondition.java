package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class WhereCondition implements LootCondition {
    private final WhereRule where;

    public WhereCondition(WhereRule where) { this.where = where; }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) { return where.met(context.getWorld(), position(context)); }

    @Nullable private static BlockPos position(LootContext context) {
        Entity at = context.getLootedEntity();
        if (at == null) { at = context.getKillerPlayer(); }
        return at == null ? null : at.getPosition();
    }

    public static JsonObject asCondition(WhereRule where) {
        JsonObject condition = new JsonObject();
        condition.addProperty("condition", "rdpl:where");
        for (Map.Entry<String, JsonElement> each : where.source().entrySet()) { condition.add(each.getKey(), each.getValue()); }
        return condition;
    }

    public static class Serializer extends LootCondition.Serializer<WhereCondition> {
        public Serializer() { super(ResourceDataPackLoader.rdpl("where"), WhereCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull WhereCondition value, @Nonnull JsonSerializationContext context) {
            for (Map.Entry<String, JsonElement> each : value.where.source().entrySet()) { json.add(each.getKey(), each.getValue()); }
        }

        @Override @Nonnull public WhereCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) { return new WhereCondition(WhereRule.parse(json)); }
    }
}
