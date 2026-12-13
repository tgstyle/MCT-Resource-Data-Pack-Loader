package mctmods.resourcedatapackloader.core.integration.pyrotech;

import mctmods.resourcedatapackloader.common.recipes.bridge.BridgeInherit;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class PyrotechBloomAnvil implements BridgeInherit.NativeStep {
    public static final String NAME = "pyrotech_bloom_anvil";
    private static final String BASIC = "com.codetaylor.mc.pyrotech.modules.tech.basic.ModuleTechBasic$Registries";
    private static final String ADD = "com.codetaylor.mc.pyrotech.modules.tech.bloomery.init.recipe.BloomeryRecipesAdd";

    @Override public List<Object> apply(Object added, List<Object> previous) {
        try { return register(previous); }
        catch (ReflectiveOperationException ex) { throw new IllegalStateException(ex); }
    }

    private List<Object> register(List<Object> previous) throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(BASIC), "ANVIL_RECIPE");
        if (registry == null) {
            ContentLog.LOGGER.debug("Pyrotech bloom anvil inherit skipped, the basic tech module has no anvil registry");
            return Collections.emptyList();
        }
        Class<?> add = AdapterReflect.type(ADD);
        List<Object> made = new ArrayList<>();
        for (Object recipe : previous) {
            ResourceLocation name = ((IForgeRegistryEntry<?>) recipe).getRegistryName();
            if (name == null) { continue; }
            AdapterReflect.invoke(null, add, "registerBloomAnvilRecipe", registry, recipe);
            Object anvil = ((IForgeRegistry<?>) registry).getValue(name);
            if (anvil != null) { made.add(anvil); }
        }
        return made;
    }
}
