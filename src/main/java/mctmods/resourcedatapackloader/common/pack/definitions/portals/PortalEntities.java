package mctmods.resourcedatapackloader.common.pack.definitions.portals;

import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;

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
            for (String name : Json.strings(entry, "entities")) { ids.add(new ResourceLocation(name.trim())); }
            return ids.isEmpty() ? PLAYERS_ONLY : new PortalEntities(false, Collections.unmodifiableList(ids));
        }
        return ALL.equals(Json.choice(entry, "entities", PLAYERS, owner, Arrays.asList(PLAYERS, ALL))) ? EVERYTHING : PLAYERS_ONLY;
    }

    public boolean admits(Entity entity) {
        if (entity instanceof EntityPlayer || everything) { return true; }
        ResourceLocation id = EntityList.getKey(entity);
        return id != null && listed.contains(id);
    }

    public JsonElement toJson() {
        if (everything) { return new JsonPrimitive(ALL); }
        if (listed.isEmpty()) { return new JsonPrimitive(PLAYERS); }
        JsonArray array = new JsonArray();
        for (ResourceLocation id : listed) { array.add(id.toString()); }
        return array;
    }
}
