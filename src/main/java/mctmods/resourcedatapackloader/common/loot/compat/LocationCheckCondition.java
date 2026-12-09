package mctmods.resourcedatapackloader.common.loot.compat;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidTouch;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import net.minecraft.entity.Entity;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraftforge.fluids.Fluid;

public class LocationCheckCondition implements LootCondition {
    private final int offsetX;
    private final int offsetY;
    private final int offsetZ;
    @Nullable private final RandomValueRange light;
    private final List<String> fluids;

    public LocationCheckCondition(int offsetX, int offsetY, int offsetZ, @Nullable RandomValueRange light, List<String> fluids) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
        this.light = light;
        this.fluids = fluids;
    }

    @Override public boolean testCondition(@Nonnull Random rand, @Nonnull LootContext context) {
        Entity entity = context.getLootedEntity();
        if (entity == null) { entity = context.getKiller(); }
        if (entity == null) { return false; }
        World world = context.getWorld();
        BlockPos pos = new BlockPos(entity).add(offsetX, offsetY, offsetZ);
        if (light != null && !light.isInRange(world.getLightFromNeighbors(pos))) { return false; }
        if (fluids.isEmpty()) { return true; }
        Fluid here = FluidTouch.fluidOf(world.getBlockState(pos).getBlock());
        if (here == null) { return false; }
        for (String name : fluids) {
            Fluid wanted = FluidTouch.named(name);
            if (wanted != null && wanted.getName().equals(here.getName())) { return true; }
        }
        return false;
    }

    private static void addFluids(JsonElement element, List<String> into) {
        if (element.isJsonArray()) {
            for (JsonElement entry : element.getAsJsonArray()) { into.add(JsonUtils.getString(entry, "fluid")); }
        } else {
            into.add(JsonUtils.getString(element, "fluid"));
        }
    }

    public static class Serializer extends LootCondition.Serializer<LocationCheckCondition> {
        public Serializer() { super(new ResourceLocation("location_check"), LocationCheckCondition.class); }

        @Override public void serialize(@Nonnull JsonObject json, @Nonnull LocationCheckCondition value, @Nonnull JsonSerializationContext context) {
            if (value.offsetX != 0) { json.addProperty("offsetX", value.offsetX); }
            if (value.offsetY != 0) { json.addProperty("offsetY", value.offsetY); }
            if (value.offsetZ != 0) { json.addProperty("offsetZ", value.offsetZ); }
            JsonObject predicate = new JsonObject();
            if (value.light != null) {
                JsonObject lightJson = new JsonObject();
                lightJson.add("light", context.serialize(value.light));
                predicate.add("light", lightJson);
            }
            if (!value.fluids.isEmpty()) {
                JsonArray names = new JsonArray();
                for (String name : value.fluids) { names.add(name); }
                JsonObject fluidJson = new JsonObject();
                fluidJson.add("fluids", names);
                predicate.add("fluid", fluidJson);
            }
            json.add("predicate", predicate);
        }

        @Override @Nonnull public LocationCheckCondition deserialize(@Nonnull JsonObject json, @Nonnull JsonDeserializationContext context) {
            int offsetX = JsonUtils.getInt(json, "offsetX", 0);
            int offsetY = JsonUtils.getInt(json, "offsetY", 0);
            int offsetZ = JsonUtils.getInt(json, "offsetZ", 0);
            RandomValueRange light = null;
            List<String> fluids = new ArrayList<>();
            if (json.has("predicate")) {
                for (Map.Entry<String, JsonElement> member : JsonUtils.getJsonObject(json, "predicate").entrySet()) {
                    String key = member.getKey();
                    if (key.equals("light")) {
                        light = context.deserialize(JsonUtils.getJsonObject(member.getValue(), "light").get("light"), RandomValueRange.class);
                    } else if (key.equals("fluid")) {
                        readFluid(JsonUtils.getJsonObject(member.getValue(), "fluid"), fluids);
                    } else {
                        ContentLog.LOGGER.warn("location_check predicate member '{}' is not supported on this version, ignoring it", key);
                    }
                }
            }
            return new LocationCheckCondition(offsetX, offsetY, offsetZ, light, fluids);
        }

        private static void readFluid(JsonObject fluid, List<String> fluids) {
            for (Map.Entry<String, JsonElement> member : fluid.entrySet()) {
                String key = member.getKey();
                if (key.equals("fluids") || key.equals("fluid")) {
                    addFluids(member.getValue(), fluids);
                } else {
                    ContentLog.LOGGER.warn("location_check predicate.fluid member '{}' is not supported on this version, ignoring it", key);
                }
            }
        }
    }
}
