package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.MaterialDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;
import mctmods.resourcedatapackloader.core.util.LineEquipment;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public final class ContentArmorItem extends Item {
    @SuppressWarnings("unused") public ContentArmorItem(ItemDef def, ArmorType slot, Properties properties) { super(properties); }

    @Nonnull public static Properties wear(ItemDef def, MaterialDef worn, ArmorType slot, Properties properties) {
        ArmorMaterial material = ContentMaterials.armor(worn);
        Properties armored = LineEquipment.humanoidArmor(properties, material, slot);
        return (ContentMaterials.customArmor(worn) ? armored : LineEquipment.keepVanillaRepair(armored, material)).delayedComponent(DataComponents.ATTRIBUTE_MODIFIERS, _ -> {
            List<ItemAttributeModifiers.Entry> all = new ArrayList<>(material.createAttributes(slot).modifiers());
            all.addAll(ContentWorn.armorModifiers(def, EquipmentSlotGroup.bySlot(slot.getSlot())));
            return new ItemAttributeModifiers(all);
        });
    }
}
