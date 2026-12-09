package mctmods.resourcedatapackloader.common.items.derived;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

public final class ComponentPatch {
    private static final String DERIVED = "Derived item";
    private static final String OVERRIDE = "Override";
    private static final List<Pending> PENDING = new ArrayList<>();

    private ComponentPatch() {}

    private record Pending(Item item, ResourceLocation key, JsonObject json, String name, boolean lasting) {}

    static void remember(Item item, ResourceLocation key, JsonObject json, String name, boolean lasting) {
        if (!json.isEmpty() || !name.isEmpty() || lasting) { PENDING.add(new Pending(item, key, json, name, lasting)); }
    }

    public static void onModify(ModifyDefaultComponentsEvent event) {
        if (PENDING.isEmpty()) { return; }
        RegistryOps<JsonElement> ops = ops();
        for (Pending each : PENDING) {
            try {
                event.modify(each.item, patch -> {
                    if (!each.name.isEmpty()) { patch.set(DataComponents.ITEM_NAME, Component.literal(each.name)); }
                    if (each.lasting) { patch.set(DataComponents.UNBREAKABLE, new Unbreakable(false)); }
                    for (Map.Entry<String, JsonElement> entry : each.json.entrySet()) { entry(patch, ops, DERIVED, each.key, entry.getKey(), entry.getValue()); }
                });
            }
            catch (RuntimeException e) { ContentLog.LOGGER.error("Derived item {} could not take its components, the base components stay: {}", each.key, e.toString()); }
        }
    }

    public static DataComponentPatch decode(ResourceLocation owner, JsonObject json) {
        RegistryOps<JsonElement> ops = ops();
        DataComponentPatch.Builder patch = DataComponentPatch.builder();
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) { entry(patch, ops, OVERRIDE, owner, entry.getKey(), entry.getValue()); }
        return patch.build();
    }

    private static RegistryOps<JsonElement> ops() { return RegistryOps.create(JsonOps.INSTANCE, RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY)); }

    private static void entry(DataComponentPatch.Builder patch, RegistryOps<JsonElement> ops, String noun, ResourceLocation owner, String id, JsonElement value) {
        ResourceLocation named = ResourceLocation.tryParse(id);
        DataComponentType<?> type = named == null ? null : BuiltInRegistries.DATA_COMPONENT_TYPE.get(named);
        if (type == null || type.codec() == null) {
            ContentLog.LOGGER.error("{} {} sets the component {}, which is no component with a codec, leaving it out", noun, owner, id);
            return;
        }
        apply(patch, ops, noun, owner, id, type, value);
    }

    private static <T> void apply(DataComponentPatch.Builder patch, RegistryOps<JsonElement> ops, String noun, ResourceLocation owner, String id, DataComponentType<T> type, JsonElement value) {
        if (value.isJsonNull()) {
            patch.remove(type);
            return;
        }
        Codec<T> codec = Objects.requireNonNull(type.codec());
        DataResult<T> parsed = codec.parse(ops, value);
        if (parsed.result().isPresent()) { patch.set(type, parsed.result().get()); }
        else { ContentLog.LOGGER.error("{} {} sets the component {} to {}, which is {}, leaving it out", noun, owner, id, value, parsed.error().map(DataResult.Error::message).orElse("not a valid value")); }
    }
}
