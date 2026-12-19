package mctmods.resourcedatapackloader.core.integration.thaumcraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.bridge.TableRecipe;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;

final class ThaumcraftArcaneShapeless extends ThaumcraftArcane {
    private static final String RECIPE = "thaumcraft.api.crafting.ShapelessArcaneRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "research", "vis", "crystals", "output", "inputs", "replace"));

    ThaumcraftArcaneShapeless() { super(RECIPE, "arcane_shapeless_"); }

    @Override List<String> keys() { return KEYS; }

    @Override Object build(String research, int vis, Object crystals, TableRecipe recipe, NonNullList<Ingredient> inputs) throws ReflectiveOperationException {
        Class<?>[] params = {ResourceLocation.class, String.class, int.class, AdapterReflect.type("thaumcraft.api.aspects.AspectList"), NonNullList.class, ItemStack.class};
        return AdapterReflect.createExact(AdapterReflect.type(RECIPE), params, new ResourceLocation(""), research, vis, crystals, inputs, recipe.output.copy());
    }
}
