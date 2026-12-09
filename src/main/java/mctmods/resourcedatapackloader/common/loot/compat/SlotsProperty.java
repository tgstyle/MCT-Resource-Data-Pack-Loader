package mctmods.resourcedatapackloader.common.loot.compat;

import mctmods.resourcedatapackloader.common.util.entity.SlotStacks;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSyntaxException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.entity.Entity;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.properties.EntityProperty;

public class SlotsProperty implements EntityProperty {
    private final Map<int[], ItemPredicate> slots;
    private final JsonElement source;

    public SlotsProperty(Map<int[], ItemPredicate> slots, JsonElement source) {
        this.slots = slots;
        this.source = source;
    }

    @Override public boolean testProperty(@Nonnull Random random, @Nonnull Entity entity) {
        for (Map.Entry<int[], ItemPredicate> entry : slots.entrySet()) {
            if (!anyMatches(entity, entry.getValue(), entry.getKey())) { return false; }
        }
        return true;
    }

    private static boolean anyMatches(Entity entity, ItemPredicate predicate, int[] ids) {
        for (int id : ids) {
            if (predicate.test(SlotStacks.stack(entity, id))) { return true; }
        }
        return false;
    }

    public static class Serializer extends EntityProperty.Serializer<SlotsProperty> {
        public Serializer() { super(new ResourceLocation("slots"), SlotsProperty.class); }

        @Override @Nonnull public JsonElement serialize(@Nonnull SlotsProperty property, @Nonnull JsonSerializationContext context) { return property.source; }

        @Override @Nonnull public SlotsProperty deserialize(@Nonnull JsonElement element, @Nonnull JsonDeserializationContext context) {
            JsonObject json = JsonUtils.getJsonObject(element, "slots");
            Map<int[], ItemPredicate> slots = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> member : json.entrySet()) {
                int[] ids = SlotStacks.ids(member.getKey());
                if (ids == null) { throw new JsonSyntaxException("Slot range '" + member.getKey() + "' is unknown or not supported on this version"); }
                slots.put(ids, ItemPredicate.deserialize(member.getValue()));
            }
            return new SlotsProperty(slots, element);
        }
    }
}
