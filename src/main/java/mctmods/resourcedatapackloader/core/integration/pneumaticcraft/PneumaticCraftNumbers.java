package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import javax.annotation.Nullable;

final class PneumaticCraftNumbers {
    private PneumaticCraftNumbers() {}

    @Nullable static Float signed(String where, String member, @Nullable JsonElement value) {
        if (value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isNumber()) {
            float number = value.getAsFloat();
            if (!Float.isNaN(number) && !Float.isInfinite(number)) { return number; }
        }
        Json.bad(where, member, value, "a number");
        return null;
    }
}
