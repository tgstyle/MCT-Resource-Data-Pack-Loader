package mctmods.resourcedatapackloader.common.pack.definitions.worlds;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record WorldTemplateDef(ResourceLocation key, String name, @Nullable JsonObject settings, List<String> requires, String fallback, Map<String, String> roles, Map<String, Boolean> structures, List<String> dimensions, Map<ResourceLocation, Map<String, String>> gameRules) {
    public static final String VOID = "void";

    public boolean voidOnly() { return (fallback.isEmpty() || VOID.equalsIgnoreCase(fallback)) && roles.isEmpty(); }
}
