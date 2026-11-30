package mctmods.resourcedatapackloader.common.scripts;

import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ScriptHarvest {
    private static final int MAX_ADDS = 32;
    private final List<ItemStack> added = new ArrayList<>();
    private boolean cleared;

    public void clear() { cleared = true; }

    public void add(String item, int count) {
        ResourceLocation id = item == null ? null : ResourceLocation.tryParse(item);
        Item found = Registered.find(BuiltInRegistries.ITEM, id);
        if (found == null || count < 1) { throw new IllegalArgumentException("Unknown item: " + item); }
        if (added.size() >= MAX_ADDS) { throw new IllegalArgumentException("A block_break script can add at most 32 stacks"); }
        added.add(new ItemStack(found, count));
    }

    boolean touched() { return cleared || !added.isEmpty(); }

    void apply(List<ItemStack> drops) {
        if (cleared) { drops.clear(); }
        drops.addAll(added);
    }
}
