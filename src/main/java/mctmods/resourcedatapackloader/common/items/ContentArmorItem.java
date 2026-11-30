package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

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

    @Nonnull public static Properties wear(ItemDef def, ArmorMaterial material, ArmorType slot, Properties properties) {
        return properties.humanoidArmor(material, slot).delayedComponent(DataComponents.ATTRIBUTE_MODIFIERS, _ -> {
            List<ItemAttributeModifiers.Entry> all = new ArrayList<>(material.createAttributes(slot).modifiers());
            all.addAll(ContentWorn.armorModifiers(def, EquipmentSlotGroup.bySlot(slot.getSlot())));
            return new ItemAttributeModifiers(all);
        });
    }
}
