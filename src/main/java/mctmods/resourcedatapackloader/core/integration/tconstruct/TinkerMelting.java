package mctmods.resourcedatapackloader.core.integration.tconstruct;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;

import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;

public final class TinkerMelting {
    @SuppressWarnings("unused") public static final TinkerMelting TINKER = new TinkerMelting();
    private static final Field MELTING = ReflectionUtil.fieldOrNull(TinkerRegistry.class, "meltingRegistry");

    private TinkerMelting() {}

    @SuppressWarnings("unused") public List<Object> melting() throws ReflectiveOperationException {
        if (MELTING == null) { return Collections.emptyList(); }
        return ReflectionUtil.cast(MELTING.get(null));
    }

    @SuppressWarnings("unused") public static void registerMelting(ItemStack stack, Fluid fluid, int amount) {
        TinkerRegistry.registerMelting(stack, fluid, amount);
    }

    @SuppressWarnings("unused") public static void registerMelting(String ore, Fluid fluid, int amount) {
        TinkerRegistry.registerMelting(ore, fluid, amount);
    }

    @SuppressWarnings("unused") public static void registerMelting(ItemStack stack, Fluid fluid, int amount, int temperature) {
        TinkerRegistry.registerMelting(new MeltingRecipe(new RecipeMatch.ItemCombination(amount, stack), fluid, temperature));
    }

    @SuppressWarnings("unused") public static void registerMelting(String ore, Fluid fluid, int amount, int temperature) {
        TinkerRegistry.registerMelting(new MeltingRecipe(new RecipeMatch.Oredict(ore, 1, amount), fluid, temperature));
    }
}
