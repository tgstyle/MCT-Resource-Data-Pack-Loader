package mctmods.resourcedatapackloader.core.integration.rei;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.viewer.ViewerDef;
import mctmods.resourcedatapackloader.common.viewer.ViewerFiles;
import mctmods.resourcedatapackloader.common.viewer.ViewerResolve;

import java.util.List;
import java.util.Map;
import me.shedaniel.rei.api.common.entry.comparison.EntryComparator;
import me.shedaniel.rei.api.common.entry.comparison.ItemComparatorRegistry;
import me.shedaniel.rei.api.common.plugins.REICommonPlugin;
import me.shedaniel.rei.forge.REIPluginCommon;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

@SuppressWarnings("unused") @REIPluginCommon public final class REIViewerSubtypes implements REICommonPlugin {
    @Override public void registerItemComparators(ItemComparatorRegistry registry) {
        for (ViewerDef def : ViewerFiles.all()) {
            for (Map.Entry<String, List<String>> entry : def.subtypes().entrySet()) {
                Item item = ContentStacks.find(def.key(), entry.getKey());
                if (item != null) { registry.register(dataKeys(entry.getValue()), item); }
            }
        }
    }

    private static EntryComparator<ItemStack> dataKeys(List<String> keys) {
        return (context, stack) -> {
            CompoundTag picked = ViewerResolve.picked(stack, keys);
            return picked == null ? 0L : picked.hashCode();
        };
    }
}
