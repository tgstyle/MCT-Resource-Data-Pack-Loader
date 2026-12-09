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
import net.minecraft.world.storage.loot.conditions.LootConditionManager;

public class AllOfCondition implements LootCondition {
    private final LootCondition[] terms;

    public AllOfCondition(LootCondition[] terms) { this.terms = terms; }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) { return LootConditionManager.testAllConditions(terms, rand, context); }

    public static class Serializer extends LootCondition.Serializer<AllOfCondition> {
        public Serializer() { super(new ResourceLocation("all_of"), AllOfCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull AllOfCondition value, @Nonnull JsonSerializationContext context) { json.add("terms", context.serialize(value.terms)); }

        @Override @Nonnull public AllOfCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            return new AllOfCondition(JsonUtils.deserializeClass(json, "terms", context, LootCondition[].class));
        }
    }
}
