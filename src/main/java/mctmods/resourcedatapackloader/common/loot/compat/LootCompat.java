package mctmods.resourcedatapackloader.common.loot.compat;

import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import net.minecraft.world.storage.loot.properties.EntityPropertyManager;

public final class LootCompat {
    private LootCompat() {}

    public static void register() {
        LootConditionManager.registerCondition(new AnyOfCondition.Serializer());
        LootConditionManager.registerCondition(new AllOfCondition.Serializer());
        LootConditionManager.registerCondition(new InvertedCondition.Serializer());
        LootConditionManager.registerCondition(new WeatherCheckCondition.Serializer());
        LootConditionManager.registerCondition(new TimeCheckCondition.Serializer());
        LootConditionManager.registerCondition(new LocationCheckCondition.Serializer());
        LootFunctionManager.registerFunction(new ToggleTooltipsFunction.Serializer());
        EntityPropertyManager.registerProperty(new DistanceProperty.Serializer());
        EntityPropertyManager.registerProperty(new SlotsProperty.Serializer());
    }
}
