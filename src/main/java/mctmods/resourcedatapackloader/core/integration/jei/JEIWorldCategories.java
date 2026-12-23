package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.blocks.ExplosionConversions;
import mctmods.resourcedatapackloader.common.blocks.PistonConversions;
import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

final class JEIWorldCategories {
    private static final String PREFIX = ResourceDataPackLoader.MOD_ID + ":";
    private static final Map<String, List<JEIWorldView>> VIEWS = new LinkedHashMap<>();
    private static final Map<String, List<ItemStack>> CATALYSTS = new LinkedHashMap<>();

    private JEIWorldCategories() {}

    static void registerCategories(IRecipeCategoryRegistration registry) {
        VIEWS.clear();
        CATALYSTS.clear();
        IGuiHelper helper = registry.getJeiHelpers().getGuiHelper();
        if (Config.content.vanillaClients) { return; }
        builtIn(registry, helper, "item_in_fluid", new ItemStack(Items.WATER_BUCKET), ItemWorldConversions::viewedInFluid, ItemStack.EMPTY);
        builtIn(registry, helper, "burn", new ItemStack(Items.FLINT_AND_STEEL), ItemWorldConversions::viewedBurn, new ItemStack(Items.FLINT_AND_STEEL));
        builtIn(registry, helper, "explosion", new ItemStack(Blocks.TNT), ExplosionConversions::viewed, new ItemStack(Blocks.TNT));
        builtIn(registry, helper, "piston", new ItemStack(Blocks.PISTON), PistonConversions::viewed, new ItemStack(Blocks.PISTON));
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Custom custom : def.extras.custom) { custom(registry, helper, def.key, custom); }
        }
    }

    static void register(IModRegistry registry) {
        VIEWS.forEach((uid, views) -> registry.addRecipes(views, uid));
        CATALYSTS.forEach((uid, stacks) -> stacks.forEach(stack -> registry.addRecipeCatalyst(stack, uid)));
    }

    private static void builtIn(IRecipeCategoryRegistration registry, IGuiHelper helper, String name, ItemStack icon, Supplier<List<ViewerRecipe>> source, ItemStack catalyst) {
        List<JEIWorldView> views = usable(JEIWorldView.of(source.get()));
        if (views.isEmpty()) { return; }
        String uid = PREFIX + name;
        registry.addRecipeCategories(new JEIWorldCategory(helper, uid, "rdpl.jei.world." + name, icon));
        VIEWS.put(uid, views);
        List<ItemStack> catalysts = new ArrayList<>();
        if (!catalyst.isEmpty()) { catalysts.add(catalyst); }
        CATALYSTS.put(uid, catalysts);
    }

    private static void custom(IRecipeCategoryRegistration registry, IGuiHelper helper, ResourceLocation key, ViewerDef.Custom custom) {
        String uid = PREFIX + "viewer_" + custom.id;
        if (VIEWS.containsKey(uid)) {
            ContentLog.LOGGER.error("Viewer file {} repeats the category id '{}', skipping the repeat", key, custom.id);
            return;
        }
        List<JEIWorldView> views = new ArrayList<>();
        for (ViewerDef.Row row : custom.rows) { views.add(JEIWorldView.row(key, row)); }
        views = usable(views);
        if (views.isEmpty()) {
            ContentLog.LOGGER.error("Viewer file {} category '{}' has no row with usable items, skipping it", key, custom.id);
            return;
        }
        ItemStack icon = custom.icon.isEmpty() ? ItemStack.EMPTY : ContentStacks.parse(key, custom.icon, 1);
        registry.addRecipeCategories(new JEIWorldCategory(helper, uid, custom.title, icon));
        VIEWS.put(uid, views);
        CATALYSTS.put(uid, JEIViewer.stacks(key, custom.catalysts));
    }

    private static List<JEIWorldView> usable(List<JEIWorldView> views) {
        List<JEIWorldView> kept = new ArrayList<>();
        for (JEIWorldView view : views) {
            if (view.usable()) { kept.add(view); }
        }
        return kept;
    }
}
