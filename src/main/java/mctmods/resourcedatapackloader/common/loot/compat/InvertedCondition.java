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

public class InvertedCondition implements LootCondition {
    private final LootCondition term;

    public InvertedCondition(LootCondition term) { this.term = term; }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) { return !term.testCondition(rand, context); }

    public static class Serializer extends LootCondition.Serializer<InvertedCondition> {
        public Serializer() { super(new ResourceLocation("inverted"), InvertedCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull InvertedCondition value, @Nonnull JsonSerializationContext context) { json.add("term", context.serialize(value.term, LootCondition.class)); }

        @Override @Nonnull public InvertedCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            return new InvertedCondition(JsonUtils.deserializeClass(json, "term", context, LootCondition.class));
        }
    }
}
