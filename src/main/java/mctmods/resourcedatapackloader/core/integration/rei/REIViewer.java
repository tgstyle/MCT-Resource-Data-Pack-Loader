package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.client.util.ClientViewerHides;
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
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import me.shedaniel.rei.api.common.plugins.PluginManager;
import me.shedaniel.rei.api.common.registry.ReloadStage;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;
import me.shedaniel.rei.impl.client.registry.display.DisplayRegistryImpl;
import me.shedaniel.rei.plugin.common.BuiltinPlugin;
import me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;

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

    private static void addCatalysts(ViewerDef def) {
        CategoryRegistry registry = CategoryRegistry.getInstance();
        for (ViewerDef.Catalyst catalyst : def.catalysts()) {
            Identifier uid = Identifier.tryParse(catalyst.category());
            if (uid == null) {
                ContentLog.LOGGER.error("Viewer file {} names the catalyst category '{}', which is not an identifier, skipping it", def.key(), catalyst.category());
                continue;
            }
            Identifier id = categoryId(uid);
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
            Set<Identifier> fluids = ViewerResolve.fluids(def);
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
            hideCategories(def);
            hideAnyCategory(registry, def);
            REIViewerExtras.hideInfo(registry, def);
        }
        registry.registerVisibilityPredicate((category, display) -> hidden(registry, display) ? EventResult.interruptFalse() : EventResult.pass());
        if (ViewerFiles.all().stream().anyMatch(def -> def.extras().drops())) { addDropPages(registry); }
    }

    private static void addDropPages(DisplayRegistry registry) {
        for (Map.Entry<ItemStack, List<String>> page : ViewerDrops.pages().entrySet()) {
            ItemStack stack = page.getKey();
            registry.add(DefaultInformationDisplay.createFromEntries(EntryIngredients.of(stack), stack.getHoverName()).lines(page.getValue().stream().<Component>map(Component::literal).toList()));
        }
    }

    private static void hideCategories(ViewerDef def) {
        Set<Identifier> hidden = hiddenIds(def);
        if (hidden.isEmpty()) { return; }
        boolean every = ViewerResolve.everyType(def);
        CategoryRegistry.getInstance().registerVisibilityPredicate(category -> every || hidden.contains(category.getCategoryIdentifier().getIdentifier()) ? EventResult.interruptFalse() : EventResult.pass());
    }

    private static void hideAnyCategory(DisplayRegistry registry, ViewerDef def) {
        RecipeSelector selector = def.recipes();
        if (selector == null || !def.extras().anyCategory()) { return; }
        registry.registerVisibilityPredicate((category, display) -> !BuiltinPlugin.CRAFTING.equals(category.getCategoryIdentifier()) && selector.selectsAnyEntry(items(display.getInputEntries()), items(display.getOutputEntries())) ? EventResult.interruptFalse() : EventResult.pass());
    }

    private static List<ItemStack> items(List<EntryIngredient> entries) {
        return entries.stream().flatMap(List::stream).filter(stack -> stack.getType() == VanillaEntryTypes.ITEM).<ItemStack>map(EntryStack::castValue).toList();
    }

    private static boolean hidden(DisplayRegistry registry, Display display) {
        Object origin = registry.getDisplayOrigin(display);
        if (origin instanceof DisplayRegistryImpl.ClientFallbackOrigin(RecipeDisplayId id)) { return ClientViewerHides.hidesLocal(id.index()); }
        if (origin instanceof RecipeDisplayEntry entry) { return ClientViewerHides.hidesDisplay(entry.id().index()); }
        return display.getDisplayLocation().filter(ClientViewerHides::hidesRecipe).isPresent();
    }

    private static Set<Identifier> hiddenIds(ViewerDef def) { return ViewerResolve.types(def).stream().map(REIViewer::reiId).collect(Collectors.toSet()); }

    private static Identifier reiId(Identifier id) {
        return BuiltInRegistries.RECIPE_TYPE.containsKey(id) ? id : categoryId(id);
    }

    static Identifier categoryId(Identifier id) {
        if (CategoryRegistry.getInstance().tryGet(CategoryIdentifier.of(id)).isPresent()) { return id; }
        Identifier plugin = id.withPath("plugins/" + id.getPath());
        return CategoryRegistry.getInstance().tryGet(CategoryIdentifier.of(plugin)).isPresent() ? plugin : id;
    }

    @Override public void postStage(PluginManager<REIClientPlugin> manager, ReloadStage stage) {
        if (stage == ReloadStage.END) { REIViewerExtras.order(); }
        if (stage != ReloadStage.END || checked) { return; }
        checked = true;
        for (ViewerDef def : ViewerFiles.all()) {
            if (ViewerResolve.everyType(def)) { continue; }
            for (Identifier id : hiddenIds(def)) {
                if (!BuiltInRegistries.RECIPE_TYPE.containsKey(id) && CategoryRegistry.getInstance().tryGet(CategoryIdentifier.of(id)).isEmpty()) { ContentLog.LOGGER.error("Viewer file {} hides '{}', which is neither a recipe type nor an REI category with recipes, so it is shown as it was", def.key(), id); }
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

    static boolean isItem(EntryStack<?> stack, ItemSelection selection) { return stack.getType() == VanillaEntryTypes.ITEM && selection.matches(stack.<ItemStack>castValue()); }

    static boolean isFluid(EntryStack<?> stack, Set<Identifier> names) { return stack.getType() == VanillaEntryTypes.FLUID && names.contains(BuiltInRegistries.FLUID.getKey(stack.<FluidStack>castValue().getFluid())); }

    private static List<ItemStack> stacks(Identifier key, List<String> texts) { return ViewerResolve.stacks(key, texts); }
}
