package mctmods.resourcedatapackloader.core.util;

import java.util.List;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.Weapon;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.Block;

public final class LineEquipment {
    private LineEquipment() {}

    public static Item.Properties humanoidArmor(Item.Properties properties, ArmorMaterial material, ArmorType type) {
        return properties.durability(type.getDurability(material.durability()))
                .attributes(material.createAttributes(type))
                .enchantable(material.enchantmentValue())
                .component(DataComponents.EQUIPPABLE, Equippable.builder(type.getSlot()).setEquipSound(material.equipSound()).setAsset(material.assetId()).build())
                .dispensed(DispenseBehaviorIds.EQUIPMENT);
    }

    public static Item.Properties keepVanillaRepair(Item.Properties properties, ArmorMaterial material) { return properties.repairable(material.repairIngredient()); }

    public static Item.Properties pickaxe(Item.Properties properties, ToolMaterial material, float damage, float speed) { return tool(properties, material, BlockTags.MINEABLE_WITH_PICKAXE, damage, speed, 0.0F); }

    public static Item.Properties axe(Item.Properties properties, ToolMaterial material, float damage, float speed) {
        return tool(properties, material, BlockTags.MINEABLE_WITH_AXE, damage, speed, 5.0F).delayedComponent(DataComponents.BLOCK_TRANSFORMER, context -> context.getOrThrow(BlockTransformers.AXE));
    }

    public static Item.Properties hoe(Item.Properties properties, ToolMaterial material, float damage, float speed) {
        return tool(properties, material, BlockTags.MINEABLE_WITH_HOE, damage, speed, 0.0F).delayedComponent(DataComponents.BLOCK_TRANSFORMER, context -> context.getOrThrow(BlockTransformers.HOE));
    }

    public static Item.Properties shovel(Item.Properties properties, ToolMaterial material, float damage, float speed) {
        return tool(properties, material, BlockTags.MINEABLE_WITH_SHOVEL, damage, speed, 0.0F).delayedComponent(DataComponents.BLOCK_TRANSFORMER, context -> context.getOrThrow(BlockTransformers.SHOVEL));
    }

    public static Item.Properties sword(Item.Properties properties, ToolMaterial material, float damage, float speed) {
        return common(properties, material).delayedComponent(DataComponents.TOOL, context -> new Tool(List.of(
                        Tool.Rule.minesAndDrops(HolderSet.direct(context.getOrThrow(BlockItemIds.COBWEB.block())), 15.0F),
                        Tool.Rule.overrideSpeed(context.getOrThrow(BlockTags.SWORD_INSTANTLY_MINES), Float.MAX_VALUE),
                        Tool.Rule.overrideSpeed(context.getOrThrow(BlockTags.SWORD_EFFICIENT), 1.5F)), 1.0F, 2, false))
                .attributes(attributes(material, damage, speed))
                .component(DataComponents.WEAPON, new Weapon(1));
    }

    private static Item.Properties tool(Item.Properties properties, ToolMaterial material, TagKey<Block> mines, float damage, float speed, float disableBlockingSeconds) {
        return common(properties, material).delayedComponent(DataComponents.TOOL, context -> new Tool(List.of(
                        Tool.Rule.deniesDrops(context.getOrThrow(material.incorrectBlocksForDrops())),
                        Tool.Rule.minesAndDrops(context.getOrThrow(mines), material.speed())), 1.0F, 1, true))
                .attributes(attributes(material, damage, speed))
                .component(DataComponents.WEAPON, new Weapon(2, disableBlockingSeconds));
    }

    private static Item.Properties common(Item.Properties properties, ToolMaterial material) { return properties.durability(material.durability()).enchantable(material.enchantmentValue()); }

    private static ItemAttributeModifiers attributes(ToolMaterial material, float damage, float speed) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damage + material.attackDamageBonus(), AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, speed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
                .build();
    }
}
