package mctmods.resourcedatapackloader.core.integration.essentialcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class EssentialCraftMagicianTable extends EssentialCraftRecipeList {
    private static final String RECIPE = "essentialcraft.api.MagicianTableRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("inputs", "output", "mru"));

    EssentialCraftMagicianTable() { super("essentialcraft.api.MagicianTableRecipes", "requiredItems", 5); }

    @Override public void add(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        Ingredient[] inputs = ingredients(entry, where);
        ItemStack output = AdapterJson.item(entry, "output", where);
        Integer mru = AdapterJson.whole(entry, "mru", where, 1, Integer.MAX_VALUE);
        if (inputs == null || output == null || mru == null) { return; }
        append(AdapterReflect.createExact(AdapterReflect.type(RECIPE), new Class<?>[] {Ingredient[].class, ItemStack.class, int.class}, inputs, output, mru));
    }
}
