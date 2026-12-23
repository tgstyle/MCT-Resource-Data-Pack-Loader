package mctmods.resourcedatapackloader.common.loot;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class LootConditions {
    public static final DeferredRegister<MapCodec<? extends LootItemCondition>> REGISTER = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, LootFunctions.NAMESPACE);

    static {
        REGISTER.register("standing", () -> StandingCondition.CODEC);
        REGISTER.register("where", () -> WhereCondition.CODEC);
        REGISTER.register("script", () -> ScriptCondition.CODEC);
    }

    private LootConditions() {}
}
