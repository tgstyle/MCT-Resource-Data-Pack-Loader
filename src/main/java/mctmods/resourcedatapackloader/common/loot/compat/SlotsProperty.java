package mctmods.resourcedatapackloader.common.loot.compat;

import mctmods.resourcedatapackloader.common.util.entity.SlotStacks;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.Entity;

public final class SlotsProperty {
    private final List<int[]> ids;
    private final List<ItemPredicate> predicates;
    private final JsonObject source;

    private SlotsProperty(List<int[]> ids, List<ItemPredicate> predicates, JsonObject source) {
        this.ids = ids;
        this.predicates = predicates;
        this.source = source;
    }

    public static SlotsProperty parse(JsonElement element) {
        JsonObject json = GsonHelper.convertToJsonObject(element, "slots");
        List<int[]> ids = new ArrayList<>();
        List<ItemPredicate> predicates = new ArrayList<>();
        for (Map.Entry<String, JsonElement> member : json.entrySet()) {
            int[] slotIds = SlotStacks.ids(member.getKey());
            if (slotIds == null) { throw new JsonSyntaxException("Slot range '" + member.getKey() + "' is unknown or not supported on this version"); }
            ids.add(slotIds);
            predicates.add(ItemPredicate.fromJson(member.getValue()));
        }
        return new SlotsProperty(ids, predicates, json);
    }

    public boolean test(Entity entity) {
        for (int i = 0; i < ids.size(); i++) {
            if (!anyMatches(entity, predicates.get(i), ids.get(i))) { return false; }
        }
        return true;
    }

    public JsonObject source() { return source; }

    private static boolean anyMatches(Entity entity, ItemPredicate predicate, int[] slotIds) {
        for (int id : slotIds) {
            if (predicate.matches(SlotStacks.stack(entity, id))) { return true; }
        }
        return false;
    }
}
