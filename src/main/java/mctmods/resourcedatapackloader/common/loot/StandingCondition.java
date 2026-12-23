package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import com.mojang.serialization.MapCodec;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

public class StandingCondition implements ConstantCondition {
    public static final MapCodec<StandingCondition> CODEC = new JsonMembersCodec<>(StandingCondition::read, condition -> condition.source);
    private final JsonObject source;
    private final String advancement;
    private final Standing standing;

    public StandingCondition(JsonObject source, String advancement, Standing standing) {
        this.source = source;
        this.advancement = advancement;
        this.standing = standing;
    }

    @Override @Nonnull public MapCodec<StandingCondition> codec() { return CODEC; }

    @Override public boolean test(LootContext context) {
        ServerPlayer player = player(context);
        if (player == null) { return false; }
        if (!advancement.isEmpty() && !Advancements.has(player, advancement)) { return false; }
        return !standing.any() || standing.met(player);
    }

    @Nullable private static ServerPlayer player(LootContext context) {
        if (LineCompat.param(context, LootContextParams.LAST_DAMAGE_PLAYER) instanceof ServerPlayer killer) { return killer; }
        Entity by = LineCompat.param(context, LootContextParams.ATTACKING_ENTITY);
        if (by instanceof ServerPlayer player) { return player; }
        Entity looted = LineCompat.param(context, LootContextParams.THIS_ENTITY);
        return looted instanceof ServerPlayer self && !context.hasParameter(LootContextParams.DAMAGE_SOURCE) ? self : null;
    }

    private static StandingCondition read(JsonObject json) {
        Standing standing = Standing.parse(json);
        if (standing.halfScore()) {
            ContentLog.LOGGER.error("A rdpl:standing loot condition sets only one of objective and scoreAtLeast, so it leaves the score condition out");
            standing = standing.withoutScore();
        }
        return new StandingCondition(json, Json.getString(json, "advancement", "").trim(), standing);
    }
}
