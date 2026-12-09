package mctmods.resourcedatapackloader.common.types;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.items.ContentArmorItem;
import mctmods.resourcedatapackloader.common.items.ContentAxeItem;
import mctmods.resourcedatapackloader.common.items.ContentBowItem;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.items.ContentContainerUpgradeItem;
import mctmods.resourcedatapackloader.common.items.ContentDrinkItem;
import mctmods.resourcedatapackloader.common.items.ContentFoodItem;
import mctmods.resourcedatapackloader.common.items.ContentHoeItem;
import mctmods.resourcedatapackloader.common.items.ContentLocatorItem;
import mctmods.resourcedatapackloader.common.items.ContentPickaxeItem;
import mctmods.resourcedatapackloader.common.items.ContentPortwayItem;
import mctmods.resourcedatapackloader.common.items.ContentPotionItem;
import mctmods.resourcedatapackloader.common.items.ContentRollItem;
import mctmods.resourcedatapackloader.common.items.ContentRunItem;
import mctmods.resourcedatapackloader.common.items.ContentSeasonClockItem;
import mctmods.resourcedatapackloader.common.items.ContentShovelItem;
import mctmods.resourcedatapackloader.common.items.ContentSleepingBagItem;
import mctmods.resourcedatapackloader.common.items.ContentSwordItem;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerCarryDef;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.BowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemVariant;
import mctmods.resourcedatapackloader.common.pack.definitions.portals.PortwayItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;

public final class ContentItemTypes {
    public static final String BASIC = "basic";
    public static final String FOOD = "food";
    public static final String DRINK = "drink";
    public static final String TOOL = "tool";
    public static final String ARMOR = "armor";
    public static final String SEED = "seed";
    public static final String POTION = "potion";
    public static final String POTION_BOTTLE = "potion_bottle";
    public static final String CONTAINER = "container";
    public static final String CONTAINER_UPGRADE = "container_upgrade";
    public static final String PORTWAY = "portway";
    public static final String RECORD = "record";
    public static final String BOW = "bow";
    private static final Set<String> KNOWN = Set.of(BASIC, FOOD, DRINK, TOOL, ARMOR, SEED, POTION, POTION_BOTTLE, CONTAINER, CONTAINER_UPGRADE, PORTWAY, RECORD, BOW);
    private static final ContainerDef POUCH = new ContainerDef(1, 9, "", false, false, null, null, 0, 0, false, false, false, false, 0, false, null, ContainerCarryDef.NONE);
    private static final Map<String, ArmorType> SLOTS = Map.of("helmet", ArmorType.HELMET, "head", ArmorType.HELMET, "chestplate", ArmorType.CHESTPLATE, "chest", ArmorType.CHESTPLATE,
            "leggings", ArmorType.LEGGINGS, "legs", ArmorType.LEGGINGS, "boots", ArmorType.BOOTS, "feet", ArmorType.BOOTS);

    private ContentItemTypes() {}

    @Nullable public static Item create(ItemDef def, ItemVariant variant) {
        String type = def.type();
        if (!KNOWN.contains(type)) {
            ContentLog.LOGGER.error("Unknown item type '{}' in {}, treating it as '{}'. Known types are {}", type, def.key(), BASIC, KNOWN);
            type = BASIC;
        }
        Item.Properties properties = new Item.Properties().setId(ResourceKey.create(Registries.ITEM, variant.id())).stacksTo(variant.maxSize()).rarity(ContentTypes.rarity(variant.rarity(), variant.id()));
        if (def.traits() != null) { def.traits().on(properties); }
        return switch (type) {
            case FOOD -> {
                MobEffectInstance effect = ContentEffects.parse(variant.id(), variant.potion());
                yield new ContentFoodItem(def, effect, properties.food(food(def, variant), consumable(variant, effect)));
            }
            case DRINK, POTION -> new ContentDrinkItem(def, variant, properties);
            case POTION_BOTTLE -> new ContentPotionItem(def, variant.id(), properties.stacksTo(1).component(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).component(DataComponents.CONSUMABLE, Consumables.DEFAULT_DRINK).usingConvertsTo(Items.GLASS_BOTTLE));
            case TOOL -> tool(def, variant, properties.stacksTo(1));
            case ARMOR -> armor(def, variant, properties.stacksTo(1));
            case SEED -> seed(def, variant, properties);
            case CONTAINER -> new ContentContainerItem(variant.holds() != null ? variant.holds() : def.holds() == null ? POUCH : def.holds(), properties);
            case CONTAINER_UPGRADE -> new ContentContainerUpgradeItem(def, properties);
            case PORTWAY -> portway(def, properties);
            case RECORD -> def.record() == null ? null : new Item(properties.stacksTo(1).jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, variant.id())));
            case BOW -> def.bow() == null ? null : bow(def, variant, properties);
            default -> def.locates().isEmpty() ? def.rolls().isEmpty() && !def.passesTurn() ? def.sleepingBag() ? new ContentSleepingBagItem(def, properties.stacksTo(1)) : def.seasonClock() != null ? new ContentSeasonClockItem(def, properties) : !def.acts() ? new Item(properties) : new ContentRunItem(def, properties) : new ContentRollItem(def, properties) : new ContentLocatorItem(def, properties.stacksTo(1));
        };
    }

    private static Item bow(ItemDef def, ItemVariant variant, Item.Properties properties) {
        BowDef stats = Objects.requireNonNull(def.bow());
        Item made = new ContentBowItem(def, stats, lasting(properties, unbreakable(def) ? 0 : stats.durability()).durability(stats.durability()));
        ContentMaterials.repairWith(ResourceKey.create(Registries.ITEM, variant.id()), variant.id(), stats.repairItem(), stats.repairOre());
        return made;
    }

    private static Item portway(ItemDef def, Item.Properties properties) {
        PortwayItemDef held = def.portway() == null ? PortwayItemDef.PLAIN : def.portway();
        return new ContentPortwayItem(held, held.bind() ? properties.stacksTo(1) : properties);
    }

    private static FoodProperties food(ItemDef def, ItemVariant variant) {
        FoodProperties.Builder builder = new FoodProperties.Builder().nutrition(variant.healAmount()).saturationModifier(variant.saturation());
        if (def.alwaysEdible()) { builder = builder.alwaysEdible(); }
        return builder.build();
    }

    private static Consumable consumable(ItemVariant variant, @Nullable MobEffectInstance effect) {
        Consumable.Builder builder = Consumables.defaultFood();
        if (effect != null) { builder = builder.onConsume(new ApplyStatusEffectsConsumeEffect(effect, 1.0F)); }
        for (var each : variant.potions()) {
            MobEffectInstance extra = ContentEffects.parse(variant.id(), each.potion() + "," + each.duration() + "," + each.amplifier());
            if (extra != null) { builder = builder.onConsume(new ApplyStatusEffectsConsumeEffect(extra, each.chance() / 100F)); }
        }
        return builder.build();
    }

    @Nullable private static Item tool(ItemDef def, ItemVariant variant, Item.Properties properties) {
        MaterialDef material = ContentRegistry.material(def.material(), variant.id());
        if (material == null) { return null; }
        ToolMaterial tool = ContentMaterials.tool(material);
        Item.Properties lasting = lasting(properties, unbreakable(def) ? 0 : tool.durability());
        Item made = switch (def.toolClass()) {
            case "pickaxe" -> new ContentPickaxeItem(def, tool, speed(def), lasting);
            case "axe" -> new ContentAxeItem(def, tool, speed(def), lasting);
            case "shovel" -> new ContentShovelItem(def, tool, speed(def), lasting);
            case ContentToolTypes.SWORD -> new ContentSwordItem(def, tool, speed(def), lasting);
            case ContentToolTypes.HOE -> new ContentHoeItem(def, tool, lasting);
            default -> {
                ContentLog.LOGGER.error("Unknown toolClass '{}' in {}, the item is skipped. Known classes are pickaxe, axe, shovel, hoe and sword", def.toolClass(), variant.id());
                yield null;
            }
        };
        if (made != null) { ContentMaterials.repairWith(ResourceKey.create(Registries.ITEM, variant.id()), material); }
        return made;
    }

    public static boolean feet(String slot) { return SLOTS.get(slot) == ArmorType.BOOTS; }

    public static boolean unbreakable(ItemDef def) { return def.weapon() != null && def.weapon().unbreakable(); }

    private static float speed(ItemDef def) { return Float.isNaN(def.attackSpeed()) ? -2.4F : def.attackSpeed(); }

    @Nullable private static Item armor(ItemDef def, ItemVariant variant, Item.Properties properties) {
        MaterialDef material = ContentRegistry.material(def.material(), variant.id());
        ArmorType slot = SLOTS.get(def.slot());
        if (material == null) { return null; }
        if (slot == null) {
            ContentLog.LOGGER.error("Unknown armor slot '{}' in {}, the item is skipped. Known slots are {}", def.slot(), variant.id(), SLOTS.keySet());
            return null;
        }
        int uses = unbreakable(def) ? 0 : slot.getDurability(material.durability() / 10);
        Item made = new ContentArmorItem(def, slot, lasting(ContentArmorItem.wear(def, ContentMaterials.armor(material), slot, properties), uses));
        if (ContentMaterials.customArmor(material)) { ContentMaterials.repairWith(ResourceKey.create(Registries.ITEM, variant.id()), material); }
        return made;
    }

    private static Item.Properties lasting(Item.Properties properties, int uses) { return uses > 0 ? properties : properties.component(DataComponents.UNBREAKABLE, Unit.INSTANCE).component(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT.withHidden(DataComponents.UNBREAKABLE, true)); }

    @Nullable private static Item seed(ItemDef def, ItemVariant variant, Item.Properties properties) {
        Block crop = ContentStates.registered(def.crop());
        if (crop == null) {
            ContentLog.LOGGER.error("Seed {} plants '{}', which is not a registered block, the item is skipped", variant.id(), def.crop());
            return null;
        }
        return new BlockItem(crop, properties.useItemDescriptionPrefix());
    }
}
