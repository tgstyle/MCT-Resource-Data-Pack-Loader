package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.util.dimension.WhereRule;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.MapCodec;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.phys.Vec3;

public class WhereCondition implements LootItemCondition {
    public static final MapCodec<WhereCondition> CODEC = new JsonMembersCodec<>(json -> new WhereCondition(WhereRule.parse(json)), condition -> condition.where.source());
    private final WhereRule where;

    public WhereCondition(WhereRule where) { this.where = where; }

    @Override @Nonnull public LootItemConditionType getType() { return LootConditions.WHERE.get(); }

    @Override public boolean test(LootContext context) { return where.met(context.getLevel(), position(context)); }

    @Nullable private static BlockPos position(LootContext context) {
        Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
        if (origin != null) { return BlockPos.containing(origin); }
        Entity at = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        if (at == null) { at = context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER); }
        return at == null ? null : at.blockPosition();
    }

    public static JsonObject asCondition(WhereRule where) {
        JsonObject condition = new JsonObject();
        condition.addProperty("condition", "rdpl:where");
        for (Map.Entry<String, JsonElement> each : where.source().entrySet()) { condition.add(each.getKey(), each.getValue()); }
        return condition;
    }
}
