package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTokens;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;

final class BridgeRoles {
    private BridgeRoles() {}

    @Nullable static Map<String, List<String>> read(String owner, JsonObject json) {
        if (!json.has("roles")) { return Collections.emptyMap(); }
        JsonObject roles = Json.object(owner, "list.roles", json.get("roles"), "an object of role to path list");
        if (roles == null) { return null; }
        Map<String, List<String>> found = new LinkedHashMap<>();
        for (Map.Entry<String, JsonElement> role : roles.entrySet()) {
            String name = role.getKey().trim();
            List<String> paths = paths(role.getValue());
            if (name.isEmpty() || name.indexOf(':') >= 0 || paths.isEmpty()) {
                Json.bad(owner, "list.roles", roles, "role names without a colon, each with a path or a list of paths");
                return null;
            }
            found.put(name, paths);
        }
        return found;
    }

    private static List<String> paths(JsonElement element) {
        List<String> paths = new ArrayList<>();
        List<JsonElement> parts = new ArrayList<>();
        if (element.isJsonArray()) {
            for (JsonElement part : element.getAsJsonArray()) { parts.add(part); }
        }
        else { parts.add(element); }
        for (JsonElement part : parts) {
            String text = Json.text(part);
            if (text == null || text.trim().isEmpty()) { return Collections.emptyList(); }
            paths.add(text.trim());
        }
        return paths;
    }

    static List<String> tokens(RecipeBridge bridge, Object entry) {
        RecipeBridge.ListSpec list = bridge.list();
        if (list == null || list.roles().isEmpty() || list.lacks(entry)) { return Collections.emptyList(); }
        List<String> found = new ArrayList<>();
        for (Map.Entry<String, List<String>> role : list.roles().entrySet()) {
            for (String path : role.getValue()) {
                Object value = BridgePath.walk(entry, path);
                if (value == BridgePath.MISSING) { ContentLog.LOGGER.errorOnce("Recipe bridge {}: role {} path {} does not resolve on {}, so its tokens are never matched", bridge.id(), role.getKey(), path, entry.getClass().getName()); }
                else { leaf(bridge, role.getKey(), path, value, found); }
            }
        }
        return found;
    }

    private static void leaf(RecipeBridge bridge, String role, String path, @Nullable Object value, List<String> into) {
        if (value == null) { return; }
        if (value instanceof ItemStack) {
            for (Object token : AdapterTokens.stack(role, (ItemStack) value)) { into.add(String.valueOf(token)); }
        }
        else if (value instanceof Ingredient) {
            for (ItemStack stack : ((Ingredient) value).getMatchingStacks()) { leaf(bridge, role, path, stack, into); }
        }
        else if (value instanceof IBlockState) { state(role, (IBlockState) value, into); }
        else if (value instanceof IForgeRegistryEntry) { named(role, ((IForgeRegistryEntry<?>) value).getRegistryName(), into); }
        else if (value instanceof String) { into.add(role + ':' + value); }
        else if (value instanceof Collection) {
            for (Object each : (Collection<?>) value) { leaf(bridge, role, path, each, into); }
        }
        else if (value.getClass().isArray() && !value.getClass().getComponentType().isPrimitive()) {
            int length = Array.getLength(value);
            for (int i = 0; i < length; i++) { leaf(bridge, role, path, Array.get(value, i), into); }
        }
        else { ContentLog.LOGGER.errorOnce("Recipe bridge {}: role {} cannot read {} at {}, so it is never matched", bridge.id(), role, value.getClass().getName(), path); }
    }

    private static void state(String role, IBlockState state, List<String> into) {
        Block block = state.getBlock();
        ResourceLocation name = block.getRegistryName();
        if (name == null) { return; }
        into.add(role + ':' + name);
        into.add(role + ':' + name + ':' + block.getMetaFromState(state));
    }

    private static void named(String role, @Nullable ResourceLocation name, List<String> into) {
        if (name != null) { into.add(role + ':' + name); }
    }
}
