package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public final class ContentArmorItem extends ArmorItem {
    private final ItemDef def;
    private ItemAttributeModifiers worn;

    public ContentArmorItem(ItemDef def, Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties);
        this.def = def;
    }

    @Override @Nonnull public ItemAttributeModifiers getDefaultAttributeModifiers() {
        if (worn == null) {
            ItemAttributeModifiers base = super.getDefaultAttributeModifiers();
            List<ItemAttributeModifiers.Entry> all = new ArrayList<>(base.modifiers());
            all.addAll(ContentWorn.armorModifiers(def, EquipmentSlotGroup.bySlot(type.getSlot())));
            worn = new ItemAttributeModifiers(all, base.showInTooltip());
        }
        return worn;
    }
}
