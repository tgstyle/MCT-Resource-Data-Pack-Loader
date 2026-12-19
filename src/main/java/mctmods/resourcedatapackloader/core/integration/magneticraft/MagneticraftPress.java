package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class MagneticraftPress extends MagneticraftItemMachine {
    private static final String MODE = "com.cout970.magneticraft.api.registries.machines.hydraulicpress.HydraulicPressMode";

    MagneticraftPress() { super("HydraulicPress", "recipes", names("input", "output", "ticks", "mode"), names("getInput"), names("getOutput")); }

    @Nullable private static Object mode(JsonObject entry, String where) throws ReflectiveOperationException {
        String text = entry.has("mode") ? Json.text(entry.get("mode")) : "light";
        if (text == null) { return AdapterJson.fail(where, "mode must be a text"); }
        for (Object constant : AdapterReflect.type(MODE).getEnumConstants()) {
            if (((Enum<?>) constant).name().equals(text.trim().toUpperCase(Locale.ROOT))) { return constant; }
        }
        return AdapterJson.fail(where, "mode " + text + " is not a hydraulic press mode");
    }

    @Override List<Object> tokens(Object entry) throws ReflectiveOperationException { return Collections.singletonList("mode:" + ((Enum<?>) Objects.requireNonNull(AdapterReflect.call(entry, "getMode"))).name().toLowerCase(Locale.ROOT)); }

    @Override @Nullable Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException {
        ItemStack output = AdapterJson.item(entry, "output", where);
        Float ticks = MagneticraftJson.decimal(entry, "ticks", where);
        Object mode = mode(entry, where);
        if (output == null || ticks == null || mode == null) { return null; }
        return create(input, output, ticks, mode, ore);
    }
}
