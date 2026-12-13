package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeInherit;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class PyrotechChoppingSawmill implements BridgeInherit.NativeStep {
    public static final String NAME = "pyrotech_chopping_sawmill";
    private static final String MACHINE = "com.codetaylor.mc.pyrotech.modules.tech.machine.ModuleTechMachine$Registries";
    private static final String CONFIG = "com.codetaylor.mc.pyrotech.modules.tech.machine.ModuleTechMachineConfig";
    private static final String ADD = "com.codetaylor.mc.pyrotech.modules.tech.machine.init.recipe.StoneSawmillRecipesAdd";
    private static final String PREFIX = "chopping_block/";

    @Override public List<Object> apply(Object added, List<Object> previous) {
        try { return register(added); }
        catch (ReflectiveOperationException ex) { throw new IllegalStateException(ex); }
    }

    private List<Object> register(Object added) throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(MACHINE), "STONE_SAWMILL_RECIPES");
        if (registry == null) {
            ContentLog.LOGGER.debug("Pyrotech chopping block inherit skipped, the machine module has no stone sawmill registry");
            return Collections.emptyList();
        }
        ResourceLocation name = ((IForgeRegistryEntry<?>) added).getRegistryName();
        if (name == null) { return Collections.emptyList(); }
        Object sawmill = AdapterReflect.field(AdapterReflect.type(CONFIG), "STONE_SAWMILL");
        double modifier = AdapterReflect.access(AdapterReflect.type(CONFIG + "$StoneSawmill"), "INHERITED_CHOPPING_BLOCK_RECIPE_DURATION_MODIFIER").getDouble(sawmill);
        Object output = AdapterReflect.call(added, "getOutput");
        Object input = AdapterReflect.call(added, "getInput");
        Class<?> add = AdapterReflect.type(ADD);
        for (Method method : add.getMethods()) {
            if (!method.getName().equals("registerSawmillRecipeWood") || method.getParameterCount() != 5) { continue; }
            return new ArrayList<>(ReflectionUtil.<List<Object>>cast(method.invoke(null, registry, PREFIX + name.getPath(), output, input, modifier)));
        }
        throw new NoSuchMethodException(add.getName() + ".registerSawmillRecipeWood");
    }
}
