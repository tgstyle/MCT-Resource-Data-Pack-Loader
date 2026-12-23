package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public record OverrideDef(Identifier target, Identifier source, @Nullable Float hardness, @Nullable Float resistance, @Nullable Float slipperiness, @Nullable Integer light, @Nullable Integer lightOpacity, @Nullable String soundType,
                          @Nullable String harvestTool, int harvestToolLevel, @Nullable Integer flammability, int fireSpread, @Nullable Integer maxStackSize, @Nullable Integer maxDamage, @Nullable String containerItem,
                          @Nullable List<PotionEffectDef> effects, @Nullable FoodDef food, @Nullable ToolDef tool, List<String> requires, int weight,
                          @Nullable SpawnShieldDef blocksSpawns, @Nullable WeatherShieldDef blocksWeather,
                          @Nullable List<String> items, @Nullable List<String> blocks, @Nullable ItemTraitsDef traits, @Nullable JsonObject components, @Nullable ItemModifiersDef modifiers,
                          @Nullable RandomBecomesDef randomTick, @Nullable BlockMovementDef movement, @Nullable String creativeTab, Map<String, Integer> harvestLevels,
                          @Nullable List<String> fluids, @Nullable FluidOverrideDef fluid) {
    public boolean touchesBlock() { return hardness != null || resistance != null || slipperiness != null || light != null || lightOpacity != null || soundType != null || harvestTool != null || flammability != null || blocksSpawns != null || blocksWeather != null || randomTick != null || movement != null || creativeTab != null; }

    public boolean touchesItem() { return maxStackSize != null || maxDamage != null || containerItem != null || food != null || tool != null || weight >= 0 || traits != null || components != null || modifiers != null || creativeTab != null || !harvestLevels.isEmpty(); }

    public boolean touchesFluid() { return fluids != null && fluid != null && fluid.touchesAnything(); }

    public boolean selects() { return items != null || blocks != null || fluids != null; }

    public boolean touchesPotionType() { return effects != null; }

    public record ToolDef(float speed, TagKey<Block> minesWith) {}

    public record FoodDef(int heal, float saturation, boolean alwaysEdible, List<PotionEffectDef> effects) {}
}
