package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIssued;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterTarget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

abstract class ThaumcraftCatalog implements AdapterTarget {
    private static final String CONFIG = "thaumcraft.common.config.ConfigRecipes";
    private final AdapterIssued issued = new AdapterIssued();
    private final String recipeType;

    ThaumcraftCatalog(String recipeType) { this.recipeType = recipeType; }

    static Map<ResourceLocation, Object> catalog() throws ReflectiveOperationException { return ThaumcraftAspects.internal("craftingRecipeCatalog"); }

    static ResourceLocation freeName(@Nullable String given, ItemStack output) throws ReflectiveOperationException {
        Map<ResourceLocation, Object> catalog = catalog();
        if (given != null && !given.trim().isEmpty()) { return new ResourceLocation(given.trim().contains(":") ? given.trim() : "rdpl:" + given.trim()); }
        ResourceLocation item = output.getItem().getRegistryName();
        String base = item == null ? "output" : item.getNamespace() + "_" + item.getPath();
        ResourceLocation name = new ResourceLocation("rdpl", base);
        for (int i = 2; catalog.containsKey(name); i++) { name = new ResourceLocation("rdpl", base + "_" + i); }
        return name;
    }

    static void regroup() {
        try {
            Class<?> config = AdapterReflect.type(CONFIG);
            Map<?, ?> groups = ReflectionUtil.cast(AdapterReflect.field(config, "recipeGroups"));
            if (groups != null) { groups.clear(); }
            AdapterReflect.invoke(null, config, "compileGroups");
        }
        catch (ReflectiveOperationException | RuntimeException ex) { ContentLog.LOGGER.error("Could not rebuild the Thaumcraft recipe groups after a recipe change: {}", ex.toString()); }
    }

    void changed() { regroup(); }

    @Override public List<Object> entries() throws ReflectiveOperationException {
        Class<?> type = AdapterReflect.type(recipeType);
        List<AdapterEntry> fresh = new ArrayList<>();
        for (Map.Entry<ResourceLocation, Object> each : catalog().entrySet()) {
            if (type.isInstance(each.getValue())) { fresh.add(new AdapterEntry(each.getKey(), each.getValue())); }
        }
        return issued.stable(fresh);
    }

    static List<Object> stackOf(@Nullable Object output) { return output instanceof ItemStack ? Collections.singletonList(output) : Collections.emptyList(); }

    static Object recipe(Object entry) { return ((AdapterEntry) entry).values[0]; }

    @Override public int remove(Object entry) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        catalog().remove((ResourceLocation) held.key, held.values[0]);
        changed();
        return 0;
    }

    @Override public void restore(Object entry, int index) throws ReflectiveOperationException {
        AdapterEntry held = (AdapterEntry) entry;
        catalog().put((ResourceLocation) held.key, held.values[0]);
        changed();
    }

    void put(ResourceLocation name, Object recipe, String where) throws ReflectiveOperationException {
        Object existing = catalog().get(name);
        if (existing != null && !AdapterReflect.type(recipeType).isInstance(existing)) {
            AdapterJson.fail(where, "recipe name " + name + " is already used by a recipe of another kind");
            return;
        }
        catalog().put(name, recipe);
        changed();
    }
}
