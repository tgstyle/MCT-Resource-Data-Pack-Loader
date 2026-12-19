package mctmods.resourcedatapackloader.core.integration.pneumaticcraft;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterIngredients;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class PneumaticCraftAssembly extends PneumaticCraftListTarget {
    private static final String TYPE = "me.desht.pneumaticcraft.common.recipes.AssemblyRecipe";
    private static final String ITEMS = "me.desht.pneumaticcraft.common.item.Itemss";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("input", "output"));
    private final int program;

    PneumaticCraftAssembly(boolean laser) {
        super(TYPE, laser ? "laserRecipes" : "drillRecipes");
        program = laser ? 1 : 0;
    }

    @Override protected void changed() throws ReflectiveOperationException {
        List<Object> chain = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(TYPE), "drillLaserRecipes")));
        chain.clear();
        AdapterReflect.invoke(null, AdapterReflect.type(TYPE), "calculateAssemblyChain");
    }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        Json.unknownKeys(entry, where, KEYS);
        String text = Json.text(entry.get("input"));
        ItemStack output = AdapterJson.item(entry, "output", where);
        Ingredient input = text == null ? AdapterJson.fail(where, "input must be an item or an #ore name") : AdapterIngredients.ingredient(text, where);
        if (input == null || output == null) { return null; }
        ItemStack programStack = new ItemStack((Item) AdapterReflect.field(AdapterReflect.type(ITEMS), "ASSEMBLY_PROGRAM"), 1, program);
        List<Object> found = new ArrayList<>();
        for (ItemStack stack : input.getMatchingStacks()) { found.add(AdapterReflect.create(AdapterReflect.type(TYPE), stack.copy(), output.copy(), programStack.copy())); }
        return found;
    }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return stacks((ItemStack) AdapterReflect.call(entry, "getInput")); }

    @Override public List<Object> outputs(Object entry) throws ReflectiveOperationException { return stacks((ItemStack) AdapterReflect.call(entry, "getOutput")); }
}
