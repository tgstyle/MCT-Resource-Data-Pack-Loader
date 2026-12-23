package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Map;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraft.world.phys.Vec3;

public class ScriptCondition implements LootItemCondition {
    static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(LootFunctions.NAMESPACE, "script");
    private final JsonObject source;
    private final CardWhen when;

    private ScriptCondition(JsonObject source, CardWhen when) {
        this.source = source;
        this.when = when;
    }

    @Override @Nonnull public LootItemConditionType getType() { return LootConditions.SCRIPT.get(); }

    @Override public boolean test(LootContext context) {
        try {
            Subject subject = Subject.of(context);
            if (subject.player() instanceof ServerPlayer player) { return !when.fails(player, subject.pos()); }
            if (subject.looted() != null) { return !when.failsForMob(subject.looted()); }
            return !when.failsAt(context.getLevel(), subject.pos());
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("The rdpl:script loot condition failed ({}), so it is false", ex.getMessage());
            return false;
        }
    }

    record Subject(@Nullable Entity looted, @Nullable Player player, BlockPos pos) {
        static Subject of(LootContext context) {
            Entity looted = context.getParamOrNull(LootContextParams.THIS_ENTITY);
            Player player = context.getParamOrNull(LootContextParams.LAST_DAMAGE_PLAYER);
            if (player == null && looted instanceof Player self && !context.hasParam(LootContextParams.DAMAGE_SOURCE)) { player = self; }
            if (looted == player || looted instanceof FishingHook || context.hasParam(LootContextParams.BLOCK_STATE)) { looted = null; }
            Vec3 origin = context.getParamOrNull(LootContextParams.ORIGIN);
            BlockPos pos = looted != null ? looted.blockPosition() : player != null ? player.blockPosition() : origin != null ? BlockPos.containing(origin) : BlockPos.ZERO;
            return new Subject(looted, player, pos);
        }
    }

    public static class Serializer implements net.minecraft.world.level.storage.loot.Serializer<ScriptCondition> {
        @Override public void serialize(@Nonnull JsonObject json, @Nonnull ScriptCondition value, @Nonnull JsonSerializationContext context) {
            for (Map.Entry<String, JsonElement> each : value.source.entrySet()) { json.add(each.getKey(), each.getValue()); }
        }

        @Override @Nonnull public ScriptCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            JsonObject members = json.deepCopy();
            members.remove("condition");
            return new ScriptCondition(members, CardParser.when(members, ID, "Loot condition"));
        }
    }
}
