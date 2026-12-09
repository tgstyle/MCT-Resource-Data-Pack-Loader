package mctmods.resourcedatapackloader.common.loot.compat;

import mctmods.resourcedatapackloader.common.util.loot.LootOrigins;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import java.util.Random;
import javax.annotation.Nonnull;
import net.minecraft.advancements.critereon.DistancePredicate;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.properties.EntityProperty;

public class DistanceProperty implements EntityProperty {
    private final DistancePredicate predicate;
    private final JsonElement source;

    public DistanceProperty(DistancePredicate predicate, JsonElement source) {
        this.predicate = predicate;
        this.source = source;
    }

    @Override public boolean testProperty(@Nonnull Random random, @Nonnull Entity entity) {
        Entity origin = LootOrigins.looted();
        if (origin == null) { return false; }
        return predicate.test(origin.posX, origin.posY, origin.posZ, entity.posX, entity.posY, entity.posZ);
    }

    public static class Serializer extends EntityProperty.Serializer<DistanceProperty> {
        public Serializer() { super(new ResourceLocation("distance"), DistanceProperty.class); }

        @Override @Nonnull public JsonElement serialize(@Nonnull DistanceProperty property, @Nonnull JsonSerializationContext context) { return property.source; }

        @Override @Nonnull public DistanceProperty deserialize(@Nonnull JsonElement element, @Nonnull JsonDeserializationContext context) { return new DistanceProperty(DistancePredicate.deserialize(element), element); }
    }
}
