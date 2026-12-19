package mctmods.resourcedatapackloader.core.integration.randomthings;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.BridgeExpand;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class RandomThingsStacks {
    private RandomThingsStacks() {}

    @Nullable static List<ItemStack> stacks(String text, String where) { return BridgeExpand.stacks(text, where, text + " matches no item"); }

    @Nullable static List<ItemStack> stacks(JsonObject entry, String member, String where) {
        String text = Json.text(entry.get(member));
        return text == null ? AdapterJson.fail(where, member + " must be an item or an #ore name") : stacks(text, where);
    }

    static List<List<ItemStack>> product(List<List<ItemStack>> slots) {
        List<List<ItemStack>> found = new ArrayList<>();
        found.add(new ArrayList<>());
        for (List<ItemStack> slot : slots) {
            List<List<ItemStack>> next = new ArrayList<>();
            for (List<ItemStack> head : found) {
                for (ItemStack stack : slot) {
                    List<ItemStack> row = new ArrayList<>(head);
                    row.add(stack.copy());
                    next.add(row);
                }
            }
            found = next;
        }
        return found;
    }
}
