package mctmods.resourcedatapackloader.core.integration.emi;

import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mojang.serialization.JsonOps;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

public final class EMIFiles {
    private static final String NAMESPACE = "emi";
    private static final String NAME = "rdpl_viewer";

    private EMIFiles() {}

    public static void generate() {
        if (!ModList.get().isLoaded(NAMESPACE)) { return; }
        List<ViewerDef> defs = ViewerFiles.all();
        Set<String> categories = new LinkedHashSet<>();
        List<Pending> infos = new ArrayList<>();
        boolean indexed = false;
        for (ViewerDef def : defs) {
            if (!def.groups().isEmpty()) { ContentLog.LOGGER.error("Viewer file {} lists groups, which EMI has no API for, so they are not shown", def.key()); }
            categories.addAll(def.categories());
            for (ViewerDef.Info info : def.info()) { infos.add(new Pending(def.key(), info)); }
            indexed |= !def.addItems().isEmpty() || !def.hideItems().isEmpty() || !def.hideFluids().isEmpty() || !def.extras().hideIngredients().isEmpty() || !def.extras().addIngredients().isEmpty() || !def.extras().addFluids().isEmpty();
        }
        List<String> order = ViewerFiles.categoryOrder();
        if (!order.isEmpty()) { GeneratedResources.put(PackType.CLIENT_RESOURCES, NAMESPACE, "category/properties/" + NAME + ".json", Json.GSON.toJson(categoryOrder(order))); }
        if (indexed) { GeneratedResources.putLazy(PackType.CLIENT_RESOURCES, NAMESPACE, "index/stacks/" + NAME + ".json", EMIFiles::indexStacks); }
        if (!categories.isEmpty()) { GeneratedResources.put(PackType.CLIENT_RESOURCES, NAMESPACE, "recipe/filters/" + NAME + ".json", Json.GSON.toJson(recipeFilters(categories))); }
        for (int i = 0; i < infos.size(); i++) {
            Pending pending = infos.get(i);
            GeneratedResources.putLazy(PackType.CLIENT_RESOURCES, NAMESPACE, "recipe/additions/" + NAME + "_" + i + ".json", () -> bytes(infoRecipe(pending)));
        }
    }

    private record Pending(ResourceLocation key, ViewerDef.Info info) {}

    private static JsonObject recipeFilters(Set<String> categories) {
        JsonArray filters = new JsonArray();
        for (String category : categories) { filters.add(Json.obj("category", "*".equals(category) ? "/.*/" : category)); }
        return Json.obj("filters", filters);
    }

    private static JsonObject categoryOrder(List<String> order) {
        JsonObject json = new JsonObject();
        for (int i = 0; i < order.size(); i++) {
            JsonObject properties = new JsonObject();
            properties.addProperty("order", i - 100000);
            json.add(order.get(i), properties);
        }
        return json;
    }

    private static byte[] indexStacks() {
        JsonArray added = new JsonArray();
        EMIIndex index = new EMIIndex();
        for (ViewerDef def : ViewerFiles.all()) {
            for (String text : def.addItems()) {
                JsonElement stack = stack(def.key(), text);
                if (stack != null) { added.add(Json.obj("stack", stack)); }
            }
            hideItems(def, index);
            for (ResourceLocation fluid : ViewerResolve.fluids(def)) { index.hide(ViewerResolve.Kind.FLUID, fluid.toString(), false, "fluid:" + fluid); }
            typed(def, def.extras().hideIngredients(), true, index);
            index.restore(ViewerResolve.Kind.FLUID, def.extras().addFluids());
            typed(def, def.extras().addIngredients(), false, index);
        }
        return bytes(Json.obj("added", added, "removed", index.removed(), "filters", index.filters()));
    }

    private static void typed(ViewerDef def, List<ViewerDef.Typed> list, boolean hide, EMIIndex index) {
        for (ViewerDef.Typed each : list) {
            ViewerResolve.Kind kind = ViewerResolve.kind(each.type());
            if (kind == ViewerResolve.Kind.OTHER) { ContentLog.LOGGER.error("Viewer file {} names the ingredient type '{}', which EMI has no ingredient list for, skipping it", def.key(), each.type()); }
            else if (hide) { index.hideEntries(kind, each.entries()); }
            else { index.restore(kind, each.entries()); }
        }
    }

    private static void hideItems(ViewerDef def, EMIIndex index) {
        if (def.hideItems().isEmpty()) { return; }
        ItemSelection selection = new ItemSelection("Viewer hide_items", "hides");
        selection.readNames(def.hideItems(), def.key());
        selection.placing(def.withPlacedForm());
        selection.unknown();
        Set<ResourceLocation> ids = selection.items();
        ids.addAll(selection.placed(Map.of()));
        for (ResourceLocation id : ids) { index.hide(ViewerResolve.Kind.ITEM, id.toString(), true, id.toString()); }
        for (ResourceLocation tag : selection.tags()) { index.hide(ViewerResolve.Kind.ITEM, "#" + tag, false, "#item:" + tag); }
    }

    private static JsonObject infoRecipe(Pending pending) {
        JsonArray stacks = new JsonArray();
        for (String text : pending.info().items()) {
            if (text.startsWith("#")) {
                ItemSelection selection = new ItemSelection("Viewer item", "matches");
                selection.readNames(List.of(text), pending.key());
                for (ResourceLocation tag : selection.tags()) { stacks.add("#item:" + tag); }
                continue;
            }
            JsonElement stack = stack(pending.key(), text);
            if (stack != null) { stacks.add(stack); }
        }
        if (stacks.isEmpty()) { return new JsonObject(); }
        return Json.obj("type", "emi:info", "stacks", stacks, "text", Json.arr(pending.info().text()));
    }

    @Nullable private static JsonElement stack(ResourceLocation key, String text) {
        ItemStack stack = ContentStacks.parse(key, text, 1);
        if (stack.isEmpty()) { return null; }
        String id = ContentStacks.id(stack.getItem());
        DataComponentPatch patch = stack.getComponentsPatch();
        if (patch.isEmpty()) { return new JsonPrimitive("item:" + id); }
        JsonElement changes = DataComponentPatch.CODEC.encodeStart(ContentStacks.registries().createSerializationContext(JsonOps.INSTANCE), patch).resultOrPartial(message -> ContentLog.LOGGER.error("Viewer file {} item '{}' did not convert for EMI: {}", key, text, message)).orElse(null);
        return changes == null ? new JsonPrimitive("item:" + id) : Json.obj("type", "item", "id", id, "componentChanges", changes);
    }

    private static byte[] bytes(JsonObject json) { return Json.GSON.toJson(json).getBytes(StandardCharsets.UTF_8); }
}
