package mctmods.resourcedatapackloader.common.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class LootConditions {
    public static final DeferredRegister<LootItemConditionType> REGISTER = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, LootFunctions.NAMESPACE);
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> STANDING = REGISTER.register("standing", () -> new LootItemConditionType(StandingCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> WHERE = REGISTER.register("where", () -> new LootItemConditionType(WhereCondition.CODEC));
    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> SCRIPT = REGISTER.register("script", () -> new LootItemConditionType(ScriptCondition.CODEC));

    private LootConditions() {}
}
