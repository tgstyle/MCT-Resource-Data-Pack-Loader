package mctmods.resourcedatapackloader.core.util.bridge;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;

public final class AdapterTokens {
    private AdapterTokens() {}

    public static List<Object> stack(String role, ItemStack stack) {
        List<Object> found = new ArrayList<>();
        if (stack.isEmpty()) { return found; }
        ResourceLocation name = stack.getItem().getRegistryName();
        if (name == null) { return found; }
        found.add(role + ':' + name);
        if (stack.getMetadata() != OreDictionary.WILDCARD_VALUE) { found.add(role + ':' + name + ':' + stack.getMetadata()); }
        return found;
    }
}
