package mctmods.resourcedatapackloader.core.util.bridge;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeText;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public final class AdapterJson {
    private AdapterJson() {}

    @Nullable public static ItemStack item(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        if (text == null) { return fail(where, member + " must be an item"); }
        return itemText(text, where);
    }

    @Nullable public static ItemStack itemText(String text, String where) {
        try {
            ItemStack stack = BridgeText.stack(text);
            return stack.isEmpty() ? fail(where, "item " + text + " is unknown") : stack;
        }
        catch (NumberFormatException ex) { return fail(where, "item " + text + " has a meta or count that is not a number"); }
    }

    @Nullable public static Integer whole(JsonObject entry, String member, String where, int least, int most) {
        JsonElement value = entry.get(member);
        Integer number = value == null ? null : Json.whole(value, least, most);
        return number == null ? fail(where, member + " must be a whole number from " + least + " to " + most) : number;
    }

    @Nullable public static Integer wholeOr(JsonObject entry, String member, String where, int least, int most, int fallback) { return entry.has(member) ? whole(entry, member, where, least, most) : Integer.valueOf(fallback); }

    @Nullable public static <T> T fail(String where, String why) {
        ContentLog.LOGGER.error("{}: {}, skipping it", where, why);
        return null;
    }
}
