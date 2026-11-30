package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import javax.annotation.Nonnull;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

public final class ContentArmorItem extends ArmorItem {
    private final ItemDef def;
    private Multimap<Attribute, AttributeModifier> worn;

    public ContentArmorItem(ItemDef def, ArmorMaterial material, Type type, Properties properties) {
        super(material, type, properties);
        this.def = def;
    }

    @Override @Nonnull public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(@Nonnull EquipmentSlot slot) {
        Multimap<Attribute, AttributeModifier> base = super.getDefaultAttributeModifiers(slot);
        if (slot != type.getSlot()) { return base; }
        if (worn == null) { worn = ImmutableMultimap.<Attribute, AttributeModifier>builder().putAll(base).putAll(ContentWorn.armorModifiers(def)).build(); }
        return worn;
    }
}
