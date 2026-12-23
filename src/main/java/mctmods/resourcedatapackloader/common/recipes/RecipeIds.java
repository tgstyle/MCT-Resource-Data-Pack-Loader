package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.mixin.integration.forge.IForgeRegistryIds;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistry;

public final class RecipeIds {
    private static final Map<ResourceLocation, Integer> FREED = new HashMap<>();

    private RecipeIds() {}

    public static int of(IForgeRegistry<IRecipe> registry, @Nullable IRecipe recipe) { return recipe == null || !(registry instanceof ForgeRegistry) ? -1 : ((ForgeRegistry<IRecipe>) registry).getID(recipe); }

    static void free(ResourceLocation key, int id) {
        if (id >= 0) { FREED.put(key, id); }
    }

    @Nullable static Integer freed(ResourceLocation key) { return FREED.remove(key); }

    static void clearFreed() { FREED.clear(); }

    static void restore(ForgeRegistry<IRecipe> forge, int id, IRecipe recipe, String owner) {
        ((IForgeRegistryIds) forge).rdpl$availability().clear(id);
        ((IForgeRegistryIds) forge).rdpl$add(id, recipe, owner);
    }

    public static void reregister(ForgeRegistry<IRecipe> forge, int id, IRecipe recipe) {
        ResourceLocation name = recipe.getRegistryName();
        if (id >= 0 && name != null && forge instanceof IForgeRegistryIds) { restore(forge, id, recipe, name.getNamespace()); }
        else { forge.register(recipe); }
    }
}
