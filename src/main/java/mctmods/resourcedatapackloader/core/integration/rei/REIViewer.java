package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.common.recipes.RecipeSelector;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerDrops;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerRecipe;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.common.viewer.ViewerWorld;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import dev.architectury.event.EventResult;
import dev.architectury.fluid.FluidStack;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import me.shedaniel.rei.api.client.entry.filtering.base.BasicFilteringRule;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.comparison.EntryComparator;
import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import me.shedaniel.rei.api.common.plugins.PluginManager;
import me.shedaniel.rei.api.common.registry.ReloadStage;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;
import me.shedaniel.rei.plugin.common.BuiltinPlugin;
import me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;

@SuppressWarnings({"unused", "UnstableApiUsage"}) @REIPluginClient public final class REIViewer implements REIClientPlugin {
    private static boolean checked;
    private List<ViewerWorld.Category> world = List.of();

    @Override public void registerCategories(CategoryRegistry registry) {
        world = ViewerWorld.categories();
        for (ViewerWorld.Category category : world) {
            REIWorldCategory shown = new REIWorldCategory(category);
            registry.add(shown);
            registry.addWorkstations(shown.getCategoryIdentifier(), category.catalysts().stream().map(EntryStacks::of).toArray(EntryStack[]::new));
        }
    }

    private void addWorldDisplays(DisplayRegistry registry) {
        for (ViewerWorld.Category category : world) {
            for (ViewerRecipe recipe : category.recipes()) { registry.add(new REIWorldDisplay(CategoryIdentifier.of(category.uid()), recipe)); }
        }
    }

    @Override public void registerItemComparators(ItemComparatorRegistry registry) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (Map.Entry<String, List<String>> entry : def.subtypes().entrySet()) {
                Item item = ContentStacks.find(def.key(), entry.getKey());
                if (item != null) { registry.register(dataKeys(entry.getValue()), item); }
            }
        }
    }

    private static void addCatalysts(ViewerDef def) {
        CategoryRegistry registry = CategoryRegistry.getInstance();
        for (ViewerDef.Catalyst catalyst : def.catalysts()) {
            ResourceLocation uid = ResourceLocation.tryParse(catalyst.category());
            if (uid == null) {
                ContentLog.LOGGER.error("Viewer file {} names the catalyst category '{}', which is not an identifier, skipping it", def.key(), catalyst.category());
                continue;
            }
            ResourceLocation id = categoryId(uid);
            if (registry.tryGet(CategoryIdentifier.of(id)).isEmpty()) {
                ContentLog.LOGGER.error("Viewer file {} names the catalyst category '{}', which matches no REI category, skipping it", def.key(), catalyst.category());
                continue;
            }
            registry.addWorkstations(CategoryIdentifier.of(id), stacks(def.key(), catalyst.items()).stream().map(EntryStacks::of).toArray(EntryStack[]::new));
        }
    }

    @Override public void registerEntries(EntryRegistry registry) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (String text : def.addItems()) {
                ItemStack stack = ContentStacks.parse(def.key(), text, 1);
                if (!stack.isEmpty()) { registry.addEntry(EntryStacks.of(stack)); }
            }
            REIViewerExtras.addFluids(registry, def);
        }
    }

    @Override public void registerBasicEntryFiltering(BasicFilteringRule<?> rule) {
        for (ViewerDef def : ViewerFiles.all()) {
            ItemSelection items = hiddenItems(def);
            if (items != null) { rule.hide(() -> EntryRegistry.getInstance().getEntryStacks().filter(stack -> isItem(stack, items)).collect(Collectors.toList())); }
            Set<ResourceLocation> fluids = hiddenFluids(def);
            if (!fluids.isEmpty()) { rule.hide(() -> EntryRegistry.getInstance().getEntryStacks().filter(stack -> isFluid(stack, fluids)).collect(Collectors.toList())); }
            REIViewerExtras.filter(rule, def);
        }
    }

    @Override public void registerCollapsibleEntries(CollapsibleEntryRegistry registry) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Group group : def.groups()) {
                ItemSelection items = new ItemSelection("Viewer group", "groups");
                items.readNames(group.items(), def.key());
                items.unknown();
                registry.group(group.id(), Component.translatable(group.name()), (EntryStack<?> stack) -> isItem(stack, items));
            }
        }
    }

    @Override public void registerDisplays(DisplayRegistry registry) {
        addWorldDisplays(registry);
        for (ViewerDef def : ViewerFiles.all()) {
            for (ViewerDef.Info info : def.info()) {
                List<ItemStack> stacks = stacks(def.key(), info.items());
                if (stacks.isEmpty()) { continue; }
                registry.add(DefaultInformationDisplay.createFromEntries(EntryIngredients.ofItemStacks(stacks), stacks.getFirst().getHoverName()).line(Component.translatable(info.text())));
            }
            addCatalysts(def);
            hideRecipes(registry, def);
            REIViewerExtras.hideInfo(registry, def);
        }
        if (ViewerFiles.all().stream().anyMatch(def -> def.extras().drops())) { addDropPages(registry); }
    }

    private static void addDropPages(DisplayRegistry registry) {
        for (Map.Entry<ItemStack, List<String>> page : ViewerDrops.pages().entrySet()) {
            ItemStack stack = page.getKey();
            registry.add(DefaultInformationDisplay.createFromEntries(EntryIngredients.of(stack), stack.getHoverName()).lines(page.getValue().stream().<Component>map(Component::literal).toList()));
        }
    }

    private static List<ItemStack> items(List<EntryIngredient> entries) {
        return entries.stream().flatMap(List::stream).filter(stack -> stack.getType() == VanillaEntryTypes.ITEM).<ItemStack>map(EntryStack::castValue).toList();
    }

    private static void hideRecipes(DisplayRegistry registry, ViewerDef def) {
        Set<ResourceLocation> hidden = hiddenIds(def);
        RecipeSelector selector = def.recipes();
        if (hidden.isEmpty() && selector == null) { return; }
        boolean every = ViewerResolve.everyType(def);
        RecipeSelector anywhere = def.extras().anyCategory() ? selector : null;
        CategoryRegistry.getInstance().registerVisibilityPredicate(category -> every || hidden.contains(category.getCategoryIdentifier().getIdentifier()) ? EventResult.interruptFalse() : EventResult.pass());
        registry.registerVisibilityPredicate((category, display) -> {
            if (anywhere != null && !BuiltinPlugin.CRAFTING.equals(category.getCategoryIdentifier()) && anywhere.selectsAnyEntry(items(display.getInputEntries()), items(display.getOutputEntries()))) { return EventResult.interruptFalse(); }
            if (!(registry.getDisplayOrigin(display) instanceof RecipeHolder<?> holder)) { return EventResult.pass(); }
            if (hidden.contains(BuiltInRegistries.RECIPE_TYPE.getKey(holder.value().getType()))) { return EventResult.interruptFalse(); }
            Level level = Minecraft.getInstance().level;
            return selector != null && level != null && selector.selects(holder, level.registryAccess()) ? EventResult.interruptFalse() : EventResult.pass();
        });
    }

    private static Set<ResourceLocation> hiddenIds(ViewerDef def) { return ViewerResolve.types(def).stream().map(REIViewer::reiId).collect(Collectors.toSet()); }

    private static ResourceLocation reiId(ResourceLocation id) {
        return BuiltInRegistries.RECIPE_TYPE.containsKey(id) ? id : categoryId(id);
    }

    static ResourceLocation categoryId(ResourceLocation id) {
        if (CategoryRegistry.getInstance().tryGet(CategoryIdentifier.of(id)).isPresent()) { return id; }
        ResourceLocation plugin = id.withPath("plugins/" + id.getPath());
        return CategoryRegistry.getInstance().tryGet(CategoryIdentifier.of(plugin)).isPresent() ? plugin : id;
    }

    @Override public void postStage(PluginManager<REIClientPlugin> manager, ReloadStage stage) {
        if (stage == ReloadStage.END) { REIViewerExtras.order(); }
        if (stage != ReloadStage.END || checked) { return; }
        checked = true;
        Set<ResourceLocation> seen = new HashSet<>();
        DisplayRegistry.getInstance().getAll().forEach((category, displays) -> {
            seen.add(category.getIdentifier());
            for (Display display : displays) {
                if (DisplayRegistry.getInstance().getDisplayOrigin(display) instanceof RecipeHolder<?> holder) { seen.add(BuiltInRegistries.RECIPE_TYPE.getKey(holder.value().getType())); }
            }
        });
        for (ViewerDef def : ViewerFiles.all()) {
            if (ViewerResolve.everyType(def)) { continue; }
            for (ResourceLocation id : hiddenIds(def)) {
                if (!seen.contains(id) && CategoryRegistry.getInstance().tryGet(CategoryIdentifier.of(id)).isEmpty()) { ContentLog.LOGGER.error("Viewer file {} hides '{}', which is neither a recipe type nor an REI category with recipes, so it is shown as it was", def.key(), id); }
            }
        }
    }

    @Nullable private static ItemSelection hiddenItems(ViewerDef def) {
        if (def.hideItems().isEmpty()) { return null; }
        ItemSelection selection = new ItemSelection("Viewer hide_items", "hides");
        selection.readNames(def.hideItems(), def.key());
        selection.placing(def.withPlacedForm());
        selection.unknown();
        return selection;
    }

    private static Set<ResourceLocation> hiddenFluids(ViewerDef def) { return ViewerResolve.fluids(def); }

    static boolean isItem(EntryStack<?> stack, ItemSelection selection) { return stack.getType() == VanillaEntryTypes.ITEM && selection.matches(stack.castValue()); }

    static boolean isFluid(EntryStack<?> stack, Set<ResourceLocation> names) { return stack.getType() == VanillaEntryTypes.FLUID && names.contains(BuiltInRegistries.FLUID.getKey(stack.<FluidStack>castValue().getFluid())); }

    private static List<ItemStack> stacks(ResourceLocation key, List<String> texts) { return ViewerResolve.stacks(key, texts); }

    private static EntryComparator<ItemStack> dataKeys(List<String> keys) {
        return (context, stack) -> {
            CompoundTag picked = ViewerResolve.picked(stack, keys);
            return picked == null ? 0L : picked.hashCode();
        };
    }
}
