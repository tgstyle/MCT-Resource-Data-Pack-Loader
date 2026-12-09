package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.ResourceLocation;

public final class ItemModifiersDef {
    public final ResourceLocation source;
    @Nullable public final List<Bonus> attributes;
    @Nullable public final Boolean repairable;
    public final String repairWith;

    public ItemModifiersDef(ResourceLocation source, @Nullable List<Bonus> attributes, @Nullable Boolean repairable, String repairWith) {
        this.source = source;
        this.attributes = attributes;
        this.repairable = repairable;
        this.repairWith = repairWith;
    }

    public static final class Bonus {
        public final String attribute;
        public final double amount;
        public final int operation;
        @Nullable public final EntityEquipmentSlot slot;
        private final UUID[] ids = new UUID[EntityEquipmentSlot.values().length];

        public Bonus(ResourceLocation source, String attribute, int index, double amount, int operation, @Nullable EntityEquipmentSlot slot) {
            this.attribute = attribute;
            this.amount = amount;
            this.operation = operation;
            this.slot = slot;
            for (EntityEquipmentSlot each : EntityEquipmentSlot.values()) { ids[each.ordinal()] = UUID.nameUUIDFromBytes((source + "/" + attribute + "/" + index + "/" + each.getName()).getBytes(StandardCharsets.UTF_8)); }
        }

        public UUID id(EntityEquipmentSlot at) { return ids[at.ordinal()]; }
    }
}
