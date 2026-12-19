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
import net.minecraftforge.common.crafting.CraftingHelper.ShapedPrimer;

final class ThaumcraftArcaneShaped extends ThaumcraftArcane {
    private static final String RECIPE = "thaumcraft.api.crafting.ShapedArcaneRecipe";
    private static final List<String> KEYS = Collections.unmodifiableList(Arrays.asList("name", "research", "vis", "crystals", "output", "pattern", "key", "mirrored", "replace"));

    ThaumcraftArcaneShaped() { super(RECIPE, "arcane_shaped_"); }

    @Override List<String> keys() { return KEYS; }

    @Override Object build(String research, int vis, Object crystals, TableRecipe recipe, NonNullList<Ingredient> inputs) throws ReflectiveOperationException {
        ShapedPrimer primer = new ShapedPrimer();
        primer.width = recipe.width;
        primer.height = recipe.height;
        primer.mirrored = recipe.mirrored;
        primer.input = inputs;
        Class<?>[] params = {ResourceLocation.class, String.class, int.class, AdapterReflect.type("thaumcraft.api.aspects.AspectList"), ItemStack.class, ShapedPrimer.class};
        return AdapterReflect.createExact(AdapterReflect.type(RECIPE), params, new ResourceLocation(""), research, vis, crystals, recipe.output.copy(), primer);
    }
}
