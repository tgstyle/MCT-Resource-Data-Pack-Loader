package mctmods.resourcedatapackloader.common.scripts;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

public final class ScriptHarvest {
    private static final int MAX_ADDS = 32;
    private final List<ItemStack> added = new ArrayList<>();
    private boolean cleared;

    public void clear() { cleared = true; }

    public void add(String item, int count) {
        ResourceLocation id = item == null ? null : ResourceLocation.tryParse(item);
        Item found = id == null ? null : ForgeRegistries.ITEMS.getValue(id);
        if (found == null || !ForgeRegistries.ITEMS.containsKey(id) || count < 1) { throw new IllegalArgumentException("Unknown item: " + item); }
        if (added.size() >= MAX_ADDS) { throw new IllegalArgumentException("A block_break script can add at most 32 stacks"); }
        added.add(new ItemStack(found, count));
    }

    boolean touched() { return cleared || !added.isEmpty(); }

    void apply(List<ItemStack> drops) {
        if (cleared) { drops.clear(); }
        drops.addAll(added);
    }
}
