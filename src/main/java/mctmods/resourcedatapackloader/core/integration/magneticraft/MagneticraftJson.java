package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

final class MagneticraftJson {
    private static final float LARGEST = 1.0E9F;

    private MagneticraftJson() {}

    @Nullable static Float decimal(JsonObject entry, String member, String where) {
        JsonElement value = entry.get(member);
        if (value == null) { return AdapterJson.fail(where, member + " is required"); }
        Float number = Json.within(where, member, value, false, Math.ulp(0.0F), LARGEST);
        return number == null ? AdapterJson.<Float>fail(where, member + " must be a number above 0 and up to " + LARGEST) : number;
    }

    @Nullable static Float signed(JsonObject entry, String member, String where) {
        JsonElement value = entry.get(member);
        if (value == null) { return 0.0F; }
        if (value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
            float number = value.getAsFloat();
            if (Math.abs(number) <= LARGEST) { return number; }
        }
        return AdapterJson.fail(where, member + " must be a number from -" + LARGEST + " to " + LARGEST);
    }

    @Nullable static Float chance(JsonObject entry, String where, float low, float fallback) {
        JsonElement value = entry.get("chance");
        if (value == null) { return fallback; }
        Float number = Json.within(where, "chance", value, false, low, 1.0F);
        return number == null ? AdapterJson.<Float>fail(where, "chance must be a number from " + low + " to 1") : number;
    }

    @Nullable static IBlockState state(JsonObject entry, String where) {
        String text = Json.text(entry.get("state"));
        IBlockState state = text == null ? null : ContentStates.parse(text.trim(), where);
        return state == null ? AdapterJson.fail(where, "state must be a block like modid:name or modid:name:meta") : state;
    }

    @Nullable static List<AdapterEntry> outputs(JsonObject entry, String where, int most) {
        JsonElement held = entry.get("outputs");
        JsonArray array = held != null && held.isJsonArray() ? held.getAsJsonArray() : null;
        if (array == null || array.size() == 0 || array.size() > most) { return AdapterJson.fail(where, "outputs must be a list of " + (most == Integer.MAX_VALUE ? "1 or more" : "1 to " + most) + " entries of item and optional chance"); }
        List<AdapterEntry> found = new ArrayList<>();
        for (JsonElement each : array) {
            if (!each.isJsonObject()) { return AdapterJson.fail(where, "each output must be an object of item and chance"); }
            JsonObject output = each.getAsJsonObject();
            Json.unknownKeys(output, where, Arrays.asList("item", "chance"));
            ItemStack stack = AdapterJson.item(output, "item", where);
            Float chance = chance(output, where, Math.ulp(0.0F), 1.0F);
            if (stack == null || chance == null) { return null; }
            found.add(new AdapterEntry(stack, chance));
        }
        return found;
    }
}
