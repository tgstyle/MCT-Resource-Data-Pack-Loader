package mctmods.resourcedatapackloader.core.integration.mekanism;

import java.lang.reflect.Method;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

@SuppressWarnings("unused") public final class MekanismGasRecipes {
    private static final String HANDLER = "mekanism.common.recipe.RecipeHandler";
    private static final String MACHINES = "mekanism.common.recipe.machines.";
    private static final String COMPRESSOR = "OsmiumCompressorRecipe";
    private static final String PURIFICATION = "PurificationRecipe";
    @Nullable public static final Object OSMIUM_COMPRESSOR = recipeType("OSMIUM_COMPRESSOR");
    @Nullable public static final Object PURIFICATION_CHAMBER = recipeType("PURIFICATION_CHAMBER");

    private MekanismGasRecipes() {}

    @Nullable private static Object recipeType(String name) {
        try { return Class.forName(HANDLER + "$Recipe").getField(name).get(null); }
        catch (ReflectiveOperationException | LinkageError ex) { return null; }
    }

    public static void addOsmiumCompressorRecipe(ItemStack input, ItemStack output) throws ReflectiveOperationException { call("addOsmiumCompressorRecipe", input, output); }

    public static void addOsmiumCompressorRecipe(ItemStack input, Object gas, ItemStack output) throws ReflectiveOperationException { addWithGas(OSMIUM_COMPRESSOR, COMPRESSOR, input, gas, output); }

    public static void addPurificationChamberRecipe(ItemStack input, ItemStack output) throws ReflectiveOperationException { call("addPurificationChamberRecipe", input, output); }

    public static void addPurificationChamberRecipe(ItemStack input, Object gas, ItemStack output) throws ReflectiveOperationException { addWithGas(PURIFICATION_CHAMBER, PURIFICATION, input, gas, output); }

    private static void addWithGas(@Nullable Object type, String recipe, ItemStack input, Object gas, ItemStack output) throws ReflectiveOperationException {
        if (type == null) { throw new ClassNotFoundException(HANDLER); }
        Object machineInput = Class.forName("mekanism.common.recipe.inputs.AdvancedMachineInput").getConstructor(ItemStack.class, Class.forName("mekanism.api.gas.Gas")).newInstance(input, gas);
        Object machineOutput = Class.forName("mekanism.common.recipe.outputs.ItemStackOutput").getConstructor(ItemStack.class).newInstance(output);
        Object built = Class.forName(MACHINES + recipe).getConstructor(machineInput.getClass(), machineOutput.getClass()).newInstance(machineInput, machineOutput);
        call("addRecipe", type, built);
    }

    private static void call(String name, Object... args) throws ReflectiveOperationException {
        for (Method method : Class.forName(HANDLER).getMethods()) {
            if (method.getName().equals(name) && method.getParameterCount() == args.length) {
                method.invoke(null, args);
                return;
            }
        }
        throw new NoSuchMethodException(HANDLER + "." + name);
    }
}
