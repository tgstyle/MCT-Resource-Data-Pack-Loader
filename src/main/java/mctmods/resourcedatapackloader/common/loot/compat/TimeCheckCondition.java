package mctmods.resourcedatapackloader.common.loot.compat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class TimeCheckCondition implements LootCondition {
    private final RandomValueRange range;
    private final long period;

    public TimeCheckCondition(RandomValueRange range, long period) {
        this.range = range;
        this.period = period;
    }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) {
        long time = context.getWorld().getWorldTime();
        if (period > 0L) { time %= period; }
        return range.isInRange((int) time);
    }

    public static class Serializer extends LootCondition.Serializer<TimeCheckCondition> {
        public Serializer() { super(new ResourceLocation("time_check"), TimeCheckCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull TimeCheckCondition value, @Nonnull JsonSerializationContext context) {
            json.add("value", context.serialize(value.range));
            if (value.period > 0L) { json.addProperty("period", value.period); }
        }

        @Override @Nonnull public TimeCheckCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            RandomValueRange range = JsonUtils.deserializeClass(json, "value", context, RandomValueRange.class);
            long period = json.has("period") ? json.get("period").getAsLong() : 0L;
            return new TimeCheckCondition(range, period);
        }
    }
}
