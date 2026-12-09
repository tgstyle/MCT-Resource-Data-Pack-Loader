package mctmods.resourcedatapackloader.common.pack.loading.parsers;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockMovementDef;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ContentParserMovement {
    private static final String COLLISION = "collision";
    private static final String SPEED_FACTOR = "speedFactor";
    private static final String JUMP_FACTOR = "jumpFactor";

    private ContentParserMovement() {}

    @Nullable public static BlockMovementDef movement(JsonObject json, String owner) {
        VoxelShape collision = collision(json, owner);
        Float speedFactor = factor(json, SPEED_FACTOR, owner);
        Float jumpFactor = factor(json, JUMP_FACTOR, owner);
        return collision == null && speedFactor == null && jumpFactor == null ? null : new BlockMovementDef(collision, speedFactor, jumpFactor);
    }

    @Nullable private static VoxelShape collision(JsonObject json, String owner) {
        if (!json.has(COLLISION)) { return null; }
        JsonElement value = json.get(COLLISION);
        if (Json.isBoolean(value) && !value.getAsBoolean()) { return Shapes.empty(); }
        VoxelShape box = box(value);
        if (box == null) { Json.bad(owner, COLLISION, value, "false or six numbers from 0 to 1, [x1, y1, z1, x2, y2, z2], each first corner below the second"); }
        return box;
    }

    @Nullable private static VoxelShape box(JsonElement value) {
        if (!value.isJsonArray()) { return null; }
        JsonArray array = value.getAsJsonArray();
        if (array.size() != 6) { return null; }
        double[] v = new double[6];
        for (int i = 0; i < 6; i++) {
            JsonElement held = array.get(i);
            if (!held.isJsonPrimitive() || !held.getAsJsonPrimitive().isNumber()) { return null; }
            v[i] = held.getAsDouble();
            if (v[i] < 0.0D || v[i] > 1.0D) { return null; }
        }
        return v[0] < v[3] && v[1] < v[4] && v[2] < v[5] ? Shapes.box(v[0], v[1], v[2], v[3], v[4], v[5]) : null;
    }

    @Nullable private static Float factor(JsonObject json, String key, String owner) { return json.has(key) ? Json.number(owner, key, json.get(key), false) : null; }
}
