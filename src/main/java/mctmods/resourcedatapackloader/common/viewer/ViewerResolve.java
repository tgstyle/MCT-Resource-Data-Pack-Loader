package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

public final class ViewerResolve {
    private ViewerResolve() {}

    public static List<ItemStack> stacks(ResourceLocation key, List<String> texts) {
        List<ItemStack> stacks = new ArrayList<>();
        for (String text : texts) {
            if (text.startsWith("#")) {
                ItemSelection selection = new ItemSelection("Viewer item", "matches");
                selection.readNames(List.of(text), key);
                for (Item item : ForgeRegistries.ITEMS) {
                    ItemStack stack = new ItemStack(item);
                    if (selection.matches(stack)) { stacks.add(stack); }
                }
                continue;
            }
            ItemStack stack = ContentStacks.parse(key, text, 1);
            if (!stack.isEmpty()) { stacks.add(stack); }
        }
        return stacks;
    }

    public static Set<ResourceLocation> types(ViewerDef def) {
        Set<ResourceLocation> ids = new HashSet<>();
        for (String name : def.categories()) {
            ResourceLocation uid = ResourceLocation.tryParse(name);
            if (uid == null) { ContentLog.LOGGER.error("Viewer file {} hides '{}', which is not an identifier, skipping it", def.key(), name); }
            else { ids.add(uid); }
        }
        return ids;
    }

    public static Set<ResourceLocation> fluids(ViewerDef def) {
        Set<ResourceLocation> names = new HashSet<>();
        for (String name : def.hideFluids()) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            if (id == null || !ForgeRegistries.FLUIDS.containsKey(id)) { ContentLog.LOGGER.error("Viewer file {} hides fluid '{}', which is not a registered fluid, skipping it", def.key(), name); }
            else { names.add(id); }
        }
        return names;
    }

    @Nullable public static CompoundTag picked(ItemStack stack, List<String> keys) {
        CompoundTag held = stack.getTag();
        if (held == null) { return null; }
        CompoundTag picked = new CompoundTag();
        for (String name : keys) {
            Tag value = held.get(name);
            if (value != null) { picked.put(name, value); }
        }
        return picked.isEmpty() ? null : picked;
    }
}
