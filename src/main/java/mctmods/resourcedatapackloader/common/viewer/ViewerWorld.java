package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ExplosionConversions;
import mctmods.resourcedatapackloader.common.blocks.PistonConversions;
import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ViewerWorld {
    private ViewerWorld() {}

    public record Category(ResourceLocation uid, Component title, ItemStack icon, List<ViewerRecipe> recipes, List<ItemStack> catalysts) {}

    public static List<Category> categories() {
        if (Config.content.vanillaClients()) { return List.of(); }
        Map<ResourceLocation, Category> found = new LinkedHashMap<>();
        builtIn(found, "item_in_fluid", new ItemStack(Items.WATER_BUCKET), ItemWorldConversions.viewedInFluid(), List.of());
        builtIn(found, "burn", new ItemStack(Items.FLINT_AND_STEEL), ItemWorldConversions.viewedBurn(), List.of(new ItemStack(Items.FLINT_AND_STEEL)));
        builtIn(found, "explosion", new ItemStack(Items.TNT), ExplosionConversions.viewed(), List.of(new ItemStack(Items.TNT)));
        builtIn(found, "piston", new ItemStack(Items.PISTON), PistonConversions.viewed(), List.of(new ItemStack(Items.PISTON)));
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Custom custom : def.extras().custom()) { custom(found, def.key(), custom); }
        }
        return List.copyOf(found.values());
    }

    private static void builtIn(Map<ResourceLocation, Category> found, String name, ItemStack icon, List<ViewerRecipe> recipes, List<ItemStack> catalysts) {
        if (recipes.isEmpty()) { return; }
        ResourceLocation uid = ResourceDataPackLoader.id(name);
        found.put(uid, new Category(uid, Component.translatable("rdpl.jei.world." + name), icon, recipes, catalysts));
    }

    private static void custom(Map<ResourceLocation, Category> found, ResourceLocation key, ViewerDef.Custom custom) {
        ResourceLocation uid = ResourceLocation.tryBuild(ResourceDataPackLoader.MOD_ID, "viewer_" + custom.id());
        if (uid == null) {
            ContentLog.LOGGER.error("Viewer file {} category id '{}' may hold only a-z, 0-9, '/', '.', '_' and '-', skipping it", key, custom.id());
            return;
        }
        if (found.containsKey(uid)) {
            ContentLog.LOGGER.error("Viewer file {} repeats the category id '{}', skipping the repeat", key, custom.id());
            return;
        }
        List<ViewerRecipe> recipes = new ArrayList<>();
        for (ViewerDef.Row row : custom.rows()) {
            ViewerRecipe recipe = row(key, row);
            if (!recipe.empty()) { recipes.add(recipe); }
        }
        if (recipes.isEmpty()) {
            ContentLog.LOGGER.error("Viewer file {} category '{}' has no row with usable items, skipping it", key, custom.id());
            return;
        }
        ItemStack icon = custom.icon().isEmpty() ? ItemStack.EMPTY : ContentStacks.parse(key, custom.icon(), 1);
        found.put(uid, new Category(uid, Component.translatable(custom.title()), icon, recipes, ViewerResolve.stacks(key, custom.catalysts())));
    }

    private static ViewerRecipe row(ResourceLocation key, ViewerDef.Row row) {
        ViewerRecipe recipe = new ViewerRecipe();
        for (String input : row.inputs()) { recipe.input(ViewerResolve.stacks(key, List.of(input))); }
        for (String output : row.outputs()) { ViewerResolve.stacks(key, List.of(output)).stream().findFirst().ifPresent(recipe::output); }
        recipe.text = row.text();
        return recipe;
    }
}
