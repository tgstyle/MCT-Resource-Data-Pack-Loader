package mctmods.resourcedatapackloader.common.loot;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.cards.CardWhen;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.CardParser;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class ScriptCondition implements LootCondition {
    private final JsonObject source;
    private final CardWhen when;

    public ScriptCondition(JsonObject source, CardWhen when) {
        this.source = source;
        this.when = when;
    }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) {
        try {
            Entity looted = context.getLootedEntity();
            Entity killer = context.getKillerPlayer();
            BlockPos pos = looted != null ? looted.getPosition() : killer != null ? killer.getPosition() : BlockPos.ORIGIN;
            if (killer instanceof EntityPlayerMP) { return !when.fails((EntityPlayerMP) killer, pos); }
            if (looted != null) { return !when.failsForMob(looted); }
            return !when.failsAt(context.getWorld(), pos);
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("The rdpl:script loot condition failed ({}), so it is false", ex.getMessage());
            return false;
        }
    }

    public static class Serializer extends LootCondition.Serializer<ScriptCondition> {
        public Serializer() { super(ResourceDataPackLoader.rdpl("script"), ScriptCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull ScriptCondition value, @Nonnull JsonSerializationContext context) {
            for (Map.Entry<String, JsonElement> each : value.source.entrySet()) { json.add(each.getKey(), each.getValue()); }
        }

        @Override @Nonnull public ScriptCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            JsonObject members = new JsonObject();
            for (Map.Entry<String, JsonElement> each : json.entrySet()) {
                if (!"condition".equals(each.getKey())) { members.add(each.getKey(), each.getValue()); }
            }
            return new ScriptCondition(members, CardParser.when(members, ResourceDataPackLoader.rdpl("script"), "Loot condition"));
        }
    }
}
