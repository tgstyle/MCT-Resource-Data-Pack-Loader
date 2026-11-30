package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;

import com.google.common.collect.Multimap;
import javax.annotation.Nonnull;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

@SuppressWarnings("deprecation") public class ContentArmorItem extends ItemArmor implements IContentItem {
    private final ItemDef def;
    private final Multimap<String, AttributeModifier> worn;

    public ContentArmorItem(ItemDef def, ArmorMaterial material, EntityEquipmentSlot slot) {
        super(material, 0, slot);
        this.def = def;
        this.worn = ContentWorn.armorModifiers(def);
        setRegistryName(def.registryName);
        setTranslationKey(def.registryName.toString());
        ContentSetup.apply(this, def.creativeTab);
    }

    @Override public boolean getIsRepairable(@Nonnull ItemStack toRepair, @Nonnull ItemStack repair) { return ContentMaterials.repairsByOre(getArmorMaterial().name(), repair) || super.getIsRepairable(toRepair, repair); }

    @Override @Nonnull public String getTranslationKey(@Nonnull ItemStack stack) { return ItemVariants.singleKey(this, def); }

    @Override @Nonnull public EnumRarity getRarity(@Nonnull ItemStack stack) { return ItemVariants.singleRarity(def); }

    @Override @Nonnull public Multimap<String, AttributeModifier> getAttributeModifiers(@Nonnull EntityEquipmentSlot slot, @Nonnull ItemStack stack) {
        Multimap<String, AttributeModifier> modifiers = super.getAttributeModifiers(slot, stack);
        if (slot == armorType) { modifiers.putAll(worn); }
        return modifiers;
    }
}
