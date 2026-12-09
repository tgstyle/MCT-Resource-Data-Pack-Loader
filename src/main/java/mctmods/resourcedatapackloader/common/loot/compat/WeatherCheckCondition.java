package mctmods.resourcedatapackloader.common.loot.compat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class WeatherCheckCondition implements LootCondition {
    private final Boolean raining;
    private final Boolean thundering;

    public WeatherCheckCondition(@Nullable Boolean raining, @Nullable Boolean thundering) {
        this.raining = raining;
        this.thundering = thundering;
    }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) {
        World world = context.getWorld();
        if (raining != null && raining != world.isRaining()) { return false; }
        return thundering == null || thundering == world.isThundering();
    }

    public static class Serializer extends LootCondition.Serializer<WeatherCheckCondition> {
        public Serializer() { super(new ResourceLocation("weather_check"), WeatherCheckCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull WeatherCheckCondition value, @Nonnull JsonSerializationContext context) {
            if (value.raining != null) { json.addProperty("raining", value.raining); }
            if (value.thundering != null) { json.addProperty("thundering", value.thundering); }
        }

        @Override @Nonnull public WeatherCheckCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            Boolean raining = json.has("raining") ? JsonUtils.getBoolean(json, "raining") : null;
            Boolean thundering = json.has("thundering") ? JsonUtils.getBoolean(json, "thundering") : null;
            return new WeatherCheckCondition(raining, thundering);
        }
    }
}
