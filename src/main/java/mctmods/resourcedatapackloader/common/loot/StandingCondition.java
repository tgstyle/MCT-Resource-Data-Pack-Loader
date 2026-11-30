package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class StandingCondition implements LootCondition {
    private final JsonObject source;
    private final String advancement;
    private final Standing standing;

    public StandingCondition(JsonObject source, String advancement, Standing standing) {
        this.source = source;
        this.advancement = advancement;
        this.standing = standing;
    }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) {
        EntityPlayer player = player(context);
        if (player == null) { return false; }
        if (!advancement.isEmpty() && !Advancements.has(player, advancement)) { return false; }
        return !standing.any() || standing.met(player);
    }

    @Nullable private static EntityPlayer player(LootContext context) {
        Entity killer = context.getKillerPlayer();
        if (killer instanceof EntityPlayer) { return (EntityPlayer) killer; }
        Entity by = context.getKiller();
        return by instanceof EntityPlayer ? (EntityPlayer) by : null;
    }

    public static class Serializer extends LootCondition.Serializer<StandingCondition> {
        public Serializer() { super(ResourceDataPackLoader.rdpl("standing"), StandingCondition.class); }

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
