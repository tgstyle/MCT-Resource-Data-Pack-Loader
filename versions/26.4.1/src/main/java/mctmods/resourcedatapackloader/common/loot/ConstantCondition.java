package mctmods.resourcedatapackloader.common.loot;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public interface ConstantCondition extends LootItemCondition {
    @Override @Nullable default Boolean constantValue(@Nonnull LootItemCondition.ConstantConditionEvaluationContext context) { return null; }

    @Override default void validate(@Nonnull ValidationContext context) {}
}
