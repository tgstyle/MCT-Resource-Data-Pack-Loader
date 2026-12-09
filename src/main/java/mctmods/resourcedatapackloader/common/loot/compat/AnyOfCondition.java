package mctmods.resourcedatapackloader.common.loot.compat;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.conditions.LootCondition;

public class AnyOfCondition implements LootCondition {
    private final LootCondition[] terms;

    public AnyOfCondition(LootCondition[] terms) { this.terms = terms; }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) {
        for (LootCondition each : terms) {
            if (each.testCondition(rand, context)) { return true; }
        }
        return false;
    }

    public static class Serializer extends LootCondition.Serializer<AnyOfCondition> {
        public Serializer() { super(new ResourceLocation("any_of"), AnyOfCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull AnyOfCondition value, @Nonnull JsonSerializationContext context) { json.add("terms", context.serialize(value.terms)); }

        @Override @Nonnull public AnyOfCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            return new AnyOfCondition(JsonUtils.deserializeClass(json, "terms", context, LootCondition[].class));
        }
    }
}
