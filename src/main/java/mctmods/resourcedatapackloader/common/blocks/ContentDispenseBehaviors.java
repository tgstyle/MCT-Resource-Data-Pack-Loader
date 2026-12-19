package mctmods.resourcedatapackloader.common.blocks;

import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.worldgen.PackGeneration;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentDispenseBehaviors {
    private static final String KIND = "dispenser behaviors file";
    private static final List<String> KEYS = List.of("item", "action", "requires", "block", "entity", "speed", "inaccuracy");
    private static final List<String> ACTIONS = List.of("drop", "place", "shoot", "fluid", "none");
    private static final PackGeneration GENERATION = new PackGeneration();
    private static final Map<Item, DispenseSpec> CHOSEN = new LinkedHashMap<>();

    private ContentDispenseBehaviors() {}

    public static void load() {
        if (!GENERATION.stale()) { return; }
        LineDispense.restore();
        CHOSEN.clear();
        Json.eachEntry(PackManager.DISPENSER_BEHAVIORS, KIND, ContentDispenseBehaviors::entry);
        for (Map.Entry<Item, DispenseSpec> chosen : CHOSEN.entrySet()) { LineDispense.install(chosen.getKey(), chosen.getValue()); }
        if (!CHOSEN.isEmpty()) { Summary.info("content.dispensebehaviors", "Loaded " + CHOSEN.size() + " dispenser behavior(s)"); }
    }

    private static void entry(Identifier key, JsonObject json) {
        Json.unknownKeys(json, "the top level", KEYS);
        if (!ContentRegistry.available(json, key)) { return; }
        String action = Json.text(json, "action", "");
        if (!ACTIONS.contains(action)) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} has an unknown action '{}', skipping the entry", key, action);
            return;
        }
        ItemStack stack = ContentStacks.parse(key, Json.text(json, "item", ""), 1);
        if (stack.isEmpty()) { return; }
        DispenseSpec spec = spec(key, json, action, stack.getItem());
        if (spec != null) { CHOSEN.put(stack.getItem(), spec); }
    }

    @Nullable private static DispenseSpec spec(Identifier key, JsonObject json, String action, Item item) {
        return switch (action) {
            case "place" -> place(key, json, item);
            case "shoot" -> shoot(key, json);
            default -> DispenseSpec.of(action);
        };
    }

    @Nullable private static DispenseSpec place(Identifier key, JsonObject json, Item item) {
        String named = Json.text(json, "block", "");
        if (named.isEmpty()) {
            if (item instanceof BlockItem) { return DispenseSpec.place(null); }
            ContentLog.LOGGER.error("Dispenser behaviors file {} places {}, which is not a block item and names no block, skipping the entry", key, BuiltInRegistries.ITEM.getKey(item));
            return null;
        }
        BlockState state = ContentStates.parse(named, key);
        return state == null ? null : DispenseSpec.place(state);
    }

    @Nullable private static DispenseSpec shoot(Identifier key, JsonObject json) {
        String named = Json.text(json, "entity", "");
        if (named.isEmpty()) {
            ContentLog.LOGGER.error("Dispenser behaviors file {} shoots without an entity, skipping the entry", key);
            return null;
        }
        Identifier id = Identifier.tryParse(named);
        EntityType<?> type = id == null ? null : BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null);
        if (type == null) {
            ContentLog.LOGGER.error("Unknown entity {} in {}, skipping the entry", named, key);
            return null;
        }
        return DispenseSpec.shoot(type, Json.getFloat(json, "speed", 1.1F), Json.getFloat(json, "inaccuracy", 6.0F));
    }
}
