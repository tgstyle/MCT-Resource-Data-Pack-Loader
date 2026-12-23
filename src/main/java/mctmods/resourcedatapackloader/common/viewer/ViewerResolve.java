package mctmods.resourcedatapackloader.common.viewer;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

public final class ViewerResolve {
    private static final String EVERY = "*";

    private ViewerResolve() {}

    public static List<ItemStack> stacks(ResourceLocation key, List<String> texts) {
        List<ItemStack> stacks = new ArrayList<>();
        for (String text : texts) {
            if (text.startsWith("#") || EVERY.equals(text)) {
                ItemSelection selection = new ItemSelection("Viewer item", "matches");
                selection.readNames(List.of(text), key);
                for (Item item : BuiltInRegistries.ITEM) {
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

    public static boolean everyType(ViewerDef def) { return def.categories().contains(EVERY); }

    public static Set<ResourceLocation> types(ViewerDef def) {
        Set<ResourceLocation> ids = new HashSet<>();
        for (String name : def.categories()) {
            if (EVERY.equals(name)) {
                ids.addAll(BuiltInRegistries.RECIPE_TYPE.keySet());
                continue;
            }
            ResourceLocation uid = ResourceLocation.tryParse(name);
            if (uid == null) { ContentLog.LOGGER.error("Viewer file {} hides '{}', which is not an identifier, skipping it", def.key(), name); }
            else { ids.add(uid); }
        }
        return ids;
    }

    public static Set<ResourceLocation> fluids(ViewerDef def) { return fluids(def.hideFluids(), def.key()); }

    public static Set<ResourceLocation> fluids(List<String> texts, ResourceLocation key) {
        Set<ResourceLocation> names = new HashSet<>();
        for (String name : texts) {
            ResourceLocation id = ResourceLocation.tryParse(name);
            if (id == null || !BuiltInRegistries.FLUID.containsKey(id)) { ContentLog.LOGGER.error("Viewer file {} names fluid '{}', which is not a registered fluid, skipping it", key, name); }
            else { names.add(id); }
        }
        return names;
    }

    @Nullable public static CompoundTag picked(ItemStack stack, List<String> keys) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) { return null; }
        CompoundTag held = data.copyTag();
        CompoundTag picked = new CompoundTag();
        for (String name : keys) {
            Tag value = held.get(name);
            if (value != null) { picked.put(name, value); }
        }
        return picked.isEmpty() ? null : picked;
    }

    public enum Kind { ITEM, FLUID, OTHER }

    public static Kind kind(String type) {
        if (type.endsWith(".ITEM_STACK") || type.endsWith(".ITEM") || type.equals("minecraft:item")) { return Kind.ITEM; }
        if (type.endsWith(".FLUID_STACK") || type.endsWith(".FLUID") || type.equals("minecraft:fluid")) { return Kind.FLUID; }
        return Kind.OTHER;
    }

    public static String regex(String glob) { return Arrays.stream(glob.split("\\*", -1)).map(Pattern::quote).collect(Collectors.joining(".*")); }

    public static Predicate<String> matcher(List<String> entries) {
        Set<String> exact = new HashSet<>();
        List<Pattern> globs = new ArrayList<>();
        for (String entry : entries) {
            if (entry.indexOf('*') >= 0) { globs.add(Pattern.compile(regex(entry))); }
            else {
                exact.add(entry);
                ResourceLocation parsed = ResourceLocation.tryParse(entry);
                if (parsed != null) { exact.add(parsed.toString()); }
            }
        }
        return id -> exact.contains(id) || globs.stream().anyMatch(glob -> glob.matcher(id).matches());
    }
}
