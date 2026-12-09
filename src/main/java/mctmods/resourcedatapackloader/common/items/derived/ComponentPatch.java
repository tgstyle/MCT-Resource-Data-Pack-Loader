package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import java.util.Map;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ComponentPatch {
    private static final String REMOVE = "!";
    private static final String DERIVED = "Derived item";
    private static final String OVERRIDE = "Override";

    private ComponentPatch() {}

    static void apply(DataComponentMap.Builder builder, HolderLookup.Provider context, JsonObject patch, Identifier owner) { apply(builder, context, patch, DERIVED, owner); }

    public static void decode(DataComponentMap.Builder builder, Identifier owner, JsonObject patch) { apply(builder, ContentStacks.registries(), patch, OVERRIDE, owner); }

    private static void apply(DataComponentMap.Builder builder, HolderLookup.Provider context, JsonObject patch, String noun, Identifier owner) {
        for (Map.Entry<String, JsonElement> entry : patch.entrySet()) {
            String name = entry.getKey();
            boolean remove = name.startsWith(REMOVE) || entry.getValue().isJsonNull();
            String text = name.startsWith(REMOVE) ? name.substring(REMOVE.length()) : name;
            Identifier id = Identifier.tryParse(text);
            DataComponentType<?> type = id == null ? null : BuiltInRegistries.DATA_COMPONENT_TYPE.getOptional(id).orElse(null);
            if (type == null || type.isTransient()) {
                ContentLog.LOGGER.error("{} {} sets component {}, which is not a persistent component, leaving it out", noun, owner, text);
                continue;
            }
            if (remove) { builder.set(type, null); }
            else { put(builder, type, entry.getValue(), context, noun, owner); }
        }
    }

    private static <T> void put(DataComponentMap.Builder builder, DataComponentType<T> type, JsonElement json, HolderLookup.Provider context, String noun, Identifier owner) {
        type.codecOrThrow().parse(context.createSerializationContext(JsonOps.INSTANCE), json)
            .ifSuccess(value -> builder.set(type, value))
            .ifError(error -> ContentLog.LOGGER.error("{} {} sets component {} to {}, which is not valid: {}, leaving it out", noun, owner, BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(type), json, error.message()));
    }
}
