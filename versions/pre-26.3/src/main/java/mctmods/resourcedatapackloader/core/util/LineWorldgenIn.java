package mctmods.resourcedatapackloader.core.util;

import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;

public final class LineWorldgenIn {
    private LineWorldgenIn() {}

    @Nullable public static JsonObject worldgenIn(String path) { return worldgenIn(Identifier.withDefaultNamespace(path)); }

    @Nullable public static JsonObject worldgenIn(Identifier at) { return GameData.json(at); }
}
