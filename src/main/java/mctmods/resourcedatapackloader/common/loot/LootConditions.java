package mctmods.resourcedatapackloader.common.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class LootConditions {
    public static final DeferredRegister<LootItemConditionType> REGISTER = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, LootFunctions.NAMESPACE);
    public static final RegistryObject<LootItemConditionType> STANDING = REGISTER.register("standing", () -> new LootItemConditionType(new StandingCondition.Serializer()));
    public static final RegistryObject<LootItemConditionType> WHERE = REGISTER.register("where", () -> new LootItemConditionType(new WhereCondition.Serializer()));
    public static final RegistryObject<LootItemConditionType> SCRIPT = REGISTER.register("script", () -> new LootItemConditionType(new ScriptCondition.Serializer()));

    private LootConditions() {}
}
