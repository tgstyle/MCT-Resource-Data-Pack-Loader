package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public record ItemModifiersDef(ResourceLocation source, @Nullable List<Bonus> attributes, @Nullable Boolean repairable, String repairWith) {
    public record Bonus(Attribute attribute, String base, double amount, AttributeModifier.Operation operation, @Nullable EquipmentSlot slot) {
        public UUID id(EquipmentSlot at) { return UUID.nameUUIDFromBytes((base + "/" + at.getName()).getBytes(StandardCharsets.UTF_8)); }
    }
}
