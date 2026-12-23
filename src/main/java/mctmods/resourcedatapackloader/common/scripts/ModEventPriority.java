package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.EventPriority;

public final class ModEventPriority {
    public static final String KEY = "priority";

    private ModEventPriority() {}

    @Nullable public static EventPriority read(ResourceLocation owner, JsonObject json) {
        String text = Json.getLowerString(json, KEY, "low");
        for (EventPriority each : EventPriority.values()) {
            if (each.name().toLowerCase(Locale.ROOT).equals(text)) { return each; }
        }
        ContentLog.LOGGER.error("{}: priority must be one of {}, not '{}', ignoring the entry", owner, Arrays.toString(EventPriority.values()), text);
        return null;
    }
}
