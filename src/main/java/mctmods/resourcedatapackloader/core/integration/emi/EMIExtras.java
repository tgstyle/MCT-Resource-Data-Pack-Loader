package mctmods.resourcedatapackloader.core.integration.emi;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.registry.EmiRecipes;
import dev.emi.emi.registry.EmiStackList;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.ForgeRegistries;

final class EMIExtras {
    private EMIExtras() {}

    static void register(EmiRegistry registry, ViewerDef def) {
        hideInfo(registry, def);
        for (String name : def.extras().addFluids()) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            Fluid fluid = id == null ? null : ForgeRegistries.FLUIDS.getValue(id);
            if (fluid == null || !ForgeRegistries.FLUIDS.containsKey(id)) { ContentLog.LOGGER.error("Viewer file {} adds fluid '{}', which is not a registered fluid, skipping it", def.key(), name); }
            else {
                EmiStack stack = EmiStack.of(fluid);
                if (EmiStackList.stacks.stream().noneMatch(each -> each.isEqual(stack))) { registry.addEmiStack(stack); }
            }
        }
    }

    private static void hideInfo(EmiRegistry registry, ViewerDef def) {
        if (def.extras().hideInfo().isEmpty()) { return; }
        ItemSelection selection = new ItemSelection("Viewer hide_info", "hides");
        selection.readNames(def.extras().hideInfo(), def.key());
        selection.unknown();
        registry.removeRecipes(recipe -> recipe instanceof EmiInfoRecipe && recipe.getInputs().stream().anyMatch(input -> input.getEmiStacks().stream().anyMatch(stack -> selection.matches(stack.getItemStack()))));
    }

    static void removeWorkstations(EmiRegistry registry) {
        registry.addDeferredRecipes(ignored -> {
            for (ViewerDef def : ViewerFiles.all()) {
                for (ViewerDef.Catalyst catalyst : def.extras().removeCatalysts()) { removeWorkstations(def, catalyst); }
            }
        });
    }

    @SuppressWarnings("unchecked")
    private static void removeWorkstations(ViewerDef def, ViewerDef.Catalyst catalyst) {
        ResourceLocation uid = ResourceLocation.tryParse(catalyst.category());
        EmiRecipeCategory category = uid == null ? null : EMIViewer.category(uid);
        if (category == null) {
            ContentLog.LOGGER.error("Viewer file {} names the remove_catalysts category '{}', which no loaded EMI plugin registers, skipping it", def.key(), catalyst.category());
            return;
        }
        Set<Item> items = new HashSet<>();
        for (ItemStack stack : ViewerResolve.stacks(def.key(), catalyst.items())) { items.add(stack.getItem()); }
        try {
            Field field = EmiRecipes.class.getDeclaredField("workstations");
            field.setAccessible(true);
            List<EmiIngredient> listed = ((Map<EmiRecipeCategory, List<EmiIngredient>>) field.get(null)).get(category);
            if (listed != null) { listed.removeIf(ingredient -> ingredient.getEmiStacks().stream().anyMatch(stack -> items.contains(stack.getItemStack().getItem()))); }
        } catch (ReflectiveOperationException | RuntimeException e) {
            ContentLog.LOGGER.error("Viewer file {} remove_catalysts could not reach the EMI workstation list: {}", def.key(), e.toString());
        }
    }
}
