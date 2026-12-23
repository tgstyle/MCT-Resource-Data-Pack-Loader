package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public class StandingCondition implements LootItemCondition {
    private final JsonObject source;
    private final String advancement;
    private final Standing standing;

    public StandingCondition(JsonObject source, String advancement, Standing standing) {
        this.source = source;
        this.advancement = advancement;
        this.standing = standing;
    }

    @Override @Nonnull public LootItemConditionType getType() { return LootConditions.STANDING.get(); }

    @Override public boolean test(LootContext context) {
        ServerPlayer player = player(context);
        if (player == null) { return false; }
        if (!advancement.isEmpty() && !Advancements.has(player, advancement)) { return false; }
        return !standing.any() || standing.met(player);
    }

    @Nullable private static ServerPlayer player(LootContext context) {
        if (context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER) instanceof ServerPlayer killer) { return killer; }
        Entity by = context.getParamOrNull(LootContextParams.KILLER_ENTITY);
        if (by instanceof ServerPlayer player) { return player; }
        Entity looted = context.getParamOrNull(LootContextParams.THIS_ENTITY);
        return looted instanceof ServerPlayer self && !context.hasParam(LootContextParams.DAMAGE_SOURCE) ? self : null;
    }

    public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<StandingCondition> {
        @Override public void serialize(@Nonnull JsonObject json, @Nonnull StandingCondition value, @Nonnull JsonSerializationContext context) {
            for (Map.Entry<String, JsonElement> each : value.source.entrySet()) { json.add(each.getKey(), each.getValue()); }
        }

        @Override @Nonnull public StandingCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            Standing standing = Standing.parse(json);
            if (standing.halfScore()) {
                ContentLog.LOGGER.error("A rdpl:standing loot condition sets only one of objective and scoreAtLeast, so it leaves the score condition out");
                standing = standing.withoutScore();
            }
            return new StandingCondition(json, Json.getString(json, "advancement", "").trim(), standing);
        }
    }
}
