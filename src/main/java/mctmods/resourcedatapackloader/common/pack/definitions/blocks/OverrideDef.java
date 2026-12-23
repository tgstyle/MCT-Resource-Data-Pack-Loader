package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemModifiersDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemTraitsDef;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public final class OverrideDef {
    public final ResourceLocation target;
    public final ResourceLocation source;
    @Nullable public final Float hardness;
    @Nullable public final Float resistance;
    @Nullable public final Float slipperiness;
    @Nullable public final Integer light;
    @Nullable public final Integer lightOpacity;
    @Nullable public final String soundType;
    @Nullable public final String harvestTool;
    public final int harvestToolLevel;
    @Nullable public final Integer flammability;
    public final int fireSpread;
    @Nullable public final Integer maxStackSize;
    @Nullable public final Integer maxDamage;
    @Nullable public final String containerItem;
    @Nullable public final List<PotionEffectDef> effects;
    @Nullable public final FoodDef food;
    public final List<String> requires;
    public final int weight;
    @Nullable public final SpawnShieldDef blocksSpawns;
    @Nullable public final WeatherShieldDef blocksWeather;
    @Nullable public final List<String> items;
    @Nullable public final List<String> blocks;
    @Nullable public final ItemTraitsDef traits;
    @Nullable public final ItemModifiersDef modifiers;
    @Nullable public final RandomBecomesDef randomTick;
    @Nullable public final BlockMovementDef movement;
    @Nullable public final String creativeTab;
    public final Map<String, Integer> harvestLevels;
    @Nullable public final List<String> fluids;
    @Nullable public final FluidOverrideDef fluid;

    public OverrideDef(ResourceLocation target, ResourceLocation source, @Nullable Float hardness, @Nullable Float resistance, @Nullable Float slipperiness, @Nullable Integer light, @Nullable Integer lightOpacity, @Nullable String soundType, @Nullable String harvestTool, int harvestToolLevel, @Nullable Integer flammability, int fireSpread, @Nullable Integer maxStackSize, @Nullable Integer maxDamage, @Nullable String containerItem, @Nullable List<PotionEffectDef> effects, @Nullable FoodDef food, List<String> requires, int weight, @Nullable SpawnShieldDef blocksSpawns, @Nullable WeatherShieldDef blocksWeather, @Nullable List<String> items, @Nullable List<String> blocks, @Nullable ItemTraitsDef traits, @Nullable ItemModifiersDef modifiers, @Nullable RandomBecomesDef randomTick, @Nullable BlockMovementDef movement, @Nullable String creativeTab, Map<String, Integer> harvestLevels, @Nullable List<String> fluids, @Nullable FluidOverrideDef fluid) {
        this.target = target;
        this.source = source;
        this.hardness = hardness;
        this.resistance = resistance;
        this.slipperiness = slipperiness;
        this.light = light;
        this.lightOpacity = lightOpacity;
        this.soundType = soundType;
        this.harvestTool = harvestTool;
        this.harvestToolLevel = harvestToolLevel;
        this.flammability = flammability;
        this.fireSpread = fireSpread;
        this.maxStackSize = maxStackSize;
        this.maxDamage = maxDamage;
        this.containerItem = containerItem;
        this.effects = effects;
        this.food = food;
        this.requires = requires;
        this.weight = weight;
        this.blocksSpawns = blocksSpawns;
        this.blocksWeather = blocksWeather;
        this.items = items;
        this.blocks = blocks;
        this.traits = traits;
        this.modifiers = modifiers;
        this.randomTick = randomTick;
        this.movement = movement;
        this.creativeTab = creativeTab;
        this.harvestLevels = Collections.unmodifiableMap(harvestLevels);
        this.fluids = fluids;
        this.fluid = fluid;
    }

    public boolean touchesBlock() { return hardness != null || resistance != null || slipperiness != null || light != null || lightOpacity != null || soundType != null || harvestTool != null || flammability != null || blocksSpawns != null || blocksWeather != null || randomTick != null || movement != null || creativeTab != null; }

    public boolean touchesItem() { return maxStackSize != null || maxDamage != null || containerItem != null || food != null || weight >= 0 || traits != null || modifiers != null || creativeTab != null || !harvestLevels.isEmpty(); }

    public boolean touchesFluid() { return fluids != null && fluid != null && fluid.touchesAnything(); }

    public boolean selects() { return items != null || blocks != null || fluids != null; }

    public boolean touchesPotionType() { return effects != null; }

    public static final class FoodDef {
        public final int heal;
        public final float saturation;
        public final boolean alwaysEdible;
        public final List<PotionEffectDef> effects;

        public FoodDef(int heal, float saturation, boolean alwaysEdible, List<PotionEffectDef> effects) {
            this.heal = heal;
            this.saturation = saturation;
            this.alwaysEdible = alwaysEdible;
            this.effects = effects;
        }
    }
}
