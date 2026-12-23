package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class FurnaceConversions {
    private static final List<Rule> RULES = new ArrayList<>();

    private FurnaceConversions() {}

    public static void clear() { RULES.clear(); }

    public static void add(ResourceLocation key, String smelted, String fuel, String leaves) {
        ItemMatch smeltedMatch = ItemMatch.parse(key, smelted);
        ItemMatch fuelMatch = ItemMatch.parse(key, fuel);
        int brace = leaves.indexOf('{');
        Item left = ContentStacks.find(key, brace < 0 ? leaves : leaves.substring(0, brace).trim());
        if (smeltedMatch == null || fuelMatch == null || left == null || left == Items.AIR) {
            ContentLog.LOGGER.error("A fuel conversion in {} needs a smelted item, a fuel and a leaves item that all name something, skipping it", key);
            return;
        }
        RULES.add(new Rule(key, smeltedMatch, fuelMatch, leaves));
    }

    public static int size() { return RULES.size(); }

    @Nullable public static ItemStack leaves(ItemStack smelted, ItemStack fuel) {
        for (int index = RULES.size() - 1; index >= 0; index--) {
            Rule rule = RULES.get(index);
            if (rule.smelted().matches(smelted) && rule.fuel().matches(fuel)) { return ContentStacks.parse(rule.key(), rule.leaves(), 1); }
        }
        return null;
    }

    private record Rule(ResourceLocation key, ItemMatch smelted, ItemMatch fuel, String leaves) {}
}
