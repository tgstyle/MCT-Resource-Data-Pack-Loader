package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public record ItemModifiersDef(ResourceLocation source, @Nullable List<Bonus> attributes, @Nullable Boolean repairable, String repairWith) {
    public record Bonus(Holder<Attribute> attribute, ResourceLocation base, double amount, AttributeModifier.Operation operation, @Nullable EquipmentSlotGroup slot) {
        public ResourceLocation id(EquipmentSlotGroup at) { return base.withSuffix("/" + at.getSerializedName()); }
    }
}
