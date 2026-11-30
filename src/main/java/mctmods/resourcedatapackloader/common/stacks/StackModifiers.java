package mctmods.resourcedatapackloader.common.stacks;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public final class StackModifiers {
    public static final String ANY = "any";
    public static final String WORN = "worn";
    private static final List<EquipmentSlot> CONCRETE = Arrays.stream(EquipmentSlot.values()).filter(slot -> slot != EquipmentSlot.BODY).toList();

    private StackModifiers() {}

    @Nullable public static List<EquipmentSlot> slots(ResourceLocation key, String text) {
        String named = text.trim();
        if (named.isEmpty() || ANY.equalsIgnoreCase(named)) { return CONCRETE; }
        if (WORN.equalsIgnoreCase(named)) { return List.of(); }
        for (EquipmentSlot slot : CONCRETE) {
            if (slot.getName().equalsIgnoreCase(named)) { return List.of(slot); }
        }
        ContentLog.LOGGER.error("Unknown slot '{}' in {}, which takes mainhand, offhand, head, chest, legs, feet, {} or {}", text, key, WORN, ANY);
        return null;
    }

    public static int operation(ResourceLocation key, JsonObject json, String file, String skipped) {
        int operation = Json.getInt(json, "operation", 0);
        if (operation < 0 || operation > 2) {
            ContentLog.LOGGER.error("{} file {} sets operation to {}, which is not 0, 1 or 2, skipping {}", file, key, operation, skipped);
            return -1;
        }
        return operation;
    }

    public static void add(ItemStack stack, Holder<Attribute> attribute, double amount, int operation, List<EquipmentSlot> slots, String idSeed) {
        if (slots.isEmpty()) { return; }
        ItemAttributeModifiers held = stack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        for (EquipmentSlot slot : slots) {
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath("rdpl", idSeed + "/" + slot.getName());
            held = held.withModifierAdded(attribute, new AttributeModifier(id, amount, AttributeModifier.Operation.BY_ID.apply(operation)), EquipmentSlotGroup.bySlot(slot));
        }
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, held);
    }
}
