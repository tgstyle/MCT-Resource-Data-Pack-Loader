package mctmods.resourcedatapackloader.core.util;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public final class LineEquipment {
    private LineEquipment() {}

    public static Item.Properties humanoidArmor(Item.Properties properties, ArmorMaterial material, ArmorType type) { return properties.humanoidArmor(material, type); }

    public static Item.Properties keepVanillaRepair(Item.Properties properties, ArmorMaterial material) { return properties.repairable(material.repairIngredient()); }

    public static Item.Properties pickaxe(Item.Properties properties, ToolMaterial material, float damage, float speed) { return properties.pickaxe(material, damage, speed); }

    public static Item.Properties sword(Item.Properties properties, ToolMaterial material, float damage, float speed) { return properties.sword(material, damage, speed); }
}
