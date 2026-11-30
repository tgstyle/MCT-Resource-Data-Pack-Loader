package mctmods.resourcedatapackloader.common.pack.definitions.portals;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;

public final class PortalEntities {
    public static final String PLAYERS = "players";
    public static final String ALL = "all";
    public static final PortalEntities PLAYERS_ONLY = new PortalEntities(false, Collections.emptyList());
    private static final PortalEntities EVERYTHING = new PortalEntities(true, Collections.emptyList());
    private final boolean everything;
    private final List<ResourceLocation> listed;

    private PortalEntities(boolean everything, List<ResourceLocation> listed) {
        this.everything = everything;
        this.listed = listed;
    }

    public static PortalEntities parse(JsonObject entry, Object owner) {
        if (!entry.has("entities")) { return PLAYERS_ONLY; }
        if (entry.get("entities").isJsonArray()) {
            List<ResourceLocation> ids = new ArrayList<>();
            for (String name : Json.strings(entry, "entities")) { ids.add(ResourceLocation.parse(name.trim())); }
            return ids.isEmpty() ? PLAYERS_ONLY : new PortalEntities(false, Collections.unmodifiableList(ids));
        }
        return ALL.equals(Json.choice(entry, "entities", PLAYERS, owner, List.of(PLAYERS, ALL))) ? EVERYTHING : PLAYERS_ONLY;
    }

    public boolean admits(Entity entity) { return entity instanceof Player || everything || listed.contains(EntityType.getKey(entity.getType())); }

    public JsonElement toJson() {
        if (everything) { return new JsonPrimitive(ALL); }
        if (listed.isEmpty()) { return new JsonPrimitive(PLAYERS); }
        JsonArray array = new JsonArray();
        for (ResourceLocation id : listed) { array.add(id.toString()); }
        return array;
    }
}
