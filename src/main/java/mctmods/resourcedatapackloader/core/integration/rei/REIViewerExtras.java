package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import dev.architectury.event.EventResult;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import me.shedaniel.rei.api.client.config.ConfigObject;
import me.shedaniel.rei.api.client.entry.filtering.base.BasicFilteringRule;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.entry.EntryRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.ForgeRegistries;

@SuppressWarnings("UnstableApiUsage") final class REIViewerExtras {
    private REIViewerExtras() {}

    static void hideInfo(DisplayRegistry registry, ViewerDef def) {
        List<String> names = def.extras().hideInfo();
        if (names.isEmpty()) { return; }
        ItemSelection selection = new ItemSelection("Viewer hide_info", "hides");
        selection.readNames(names, def.key());
        selection.unknown();
        registry.registerVisibilityPredicate((category, display) -> display instanceof DefaultInformationDisplay && display.getInputEntries().stream().flatMap(List::stream).anyMatch(stack -> REIViewer.isItem(stack, selection)) ? EventResult.interruptFalse() : EventResult.pass());
    }

    static void addFluids(EntryRegistry registry, ViewerDef def) {
        for (String name : def.extras().addFluids()) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            Fluid fluid = id == null ? null : ForgeRegistries.FLUIDS.getValue(id);
            if (fluid == null || !ForgeRegistries.FLUIDS.containsKey(id)) { ContentLog.LOGGER.error("Viewer file {} adds fluid '{}', which is not a registered fluid, skipping it", def.key(), name); }
            else { registry.addEntry(EntryStacks.of(fluid)); }
        }
    }

    static void filter(BasicFilteringRule<?> rule, ViewerDef def) {
        for (ViewerDef.Typed typed : def.extras().hideIngredients()) {
            Predicate<EntryStack<?>> test = test(typed);
            rule.hide(() -> EntryRegistry.getInstance().getEntryStacks().filter(test).collect(Collectors.toList()));
        }
        for (ViewerDef.Typed typed : def.extras().addIngredients()) {
            Predicate<EntryStack<?>> test = test(typed);
            rule.show(() -> EntryRegistry.getInstance().getEntryStacks().filter(test).collect(Collectors.toList()));
        }
        Set<ResourceLocation> fluids = ViewerResolve.fluids(def.extras().addFluids(), def.key());
        if (!fluids.isEmpty()) { rule.show(() -> EntryRegistry.getInstance().getEntryStacks().filter(stack -> REIViewer.isFluid(stack, fluids)).collect(Collectors.toList())); }
    }

    static void order() {
        List<String> names = ViewerFiles.categoryOrder();
        if (names.isEmpty()) { return; }
        List<CategoryIdentifier<?>> listed = new ArrayList<>();
        for (String name : names) {
            ResourceLocation named = ResourceLocation.tryParse(name);
            CategoryIdentifier<?> id = named == null ? null : CategoryIdentifier.of(REIViewer.categoryId(named));
            if (id == null || CategoryRegistry.getInstance().tryGet(id).isEmpty()) { ContentLog.LOGGER.error("Viewer category_order names '{}', which matches no REI category, skipping it", name); }
            else { listed.add(id); }
        }
        List<CategoryIdentifier<?>> ordering = ConfigObject.getInstance().getCategoryOrdering();
        ordering.removeAll(listed);
        ordering.addAll(0, listed);
    }

    private static Predicate<EntryStack<?>> test(ViewerDef.Typed typed) {
        Predicate<String> ids = ViewerResolve.matcher(typed.entries());
        return switch (ViewerResolve.kind(typed.type())) {
            case ITEM -> stack -> stack.getType() == VanillaEntryTypes.ITEM && named(ids, stack);
            case FLUID -> stack -> stack.getType() == VanillaEntryTypes.FLUID && named(ids, stack);
            case OTHER -> stack -> stack.getType().getId().toString().equals(typed.type()) && named(ids, stack);
        };
    }

    private static boolean named(Predicate<String> ids, EntryStack<?> stack) {
        ResourceLocation id = stack.getIdentifier();
        return id != null && ids.test(id.toString());
    }
}
