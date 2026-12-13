package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.util.bridge.TableJson;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;
import mctmods.resourcedatapackloader.core.util.bridge.TableVanilla;

import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistry;

final class BridgeRefs {
    private static final int TABLE_SIZE = 3;

    private BridgeRefs() {}

    @Nullable static Object block(ArgSpec spec, JsonElement value, String where) {
        if (!BridgeArgs.isText(value)) { return BridgeArgs.bad(where, spec, value, "block", null); }
        ResourceLocation id = new ResourceLocation(value.getAsString().trim());
        Block found = ForgeRegistries.BLOCKS.containsKey(id) ? ForgeRegistries.BLOCKS.getValue(id) : null;
        return found == null ? BridgeArgs.bad(where, spec, value, "block", null) : found;
    }

    @Nullable static Object crafting(ArgSpec spec, JsonElement value, String where) {
        if (!value.isJsonObject()) { return BridgeArgs.bad(where, spec, value, "crafting", null); }
        TableRecipe recipe = TableJson.read(value.getAsJsonObject(), where + ": " + spec.name(), TABLE_SIZE, false);
        return recipe == null ? null : TableVanilla.build(recipe);
    }

    @Nullable static Object registered(ArgSpec spec, JsonElement value, String where) {
        String target = spec.lookup();
        Class<?> type = target == null ? null : BridgeArgs.load(target);
        IForgeRegistry<?> registry = type == null ? null : registryOf(type);
        if (!BridgeArgs.isText(value) || registry == null) { return BridgeArgs.bad(where, spec, value, "registry", null); }
        Object found = registry.getValue(new ResourceLocation(value.getAsString().trim()));
        return found == null ? BridgeArgs.bad(where, spec, value, "registry", null) : found;
    }

    @Nullable @SuppressWarnings({"unchecked", "rawtypes"}) private static IForgeRegistry<?> registryOf(Class<?> type) { return GameRegistry.findRegistry((Class) type); }
}
