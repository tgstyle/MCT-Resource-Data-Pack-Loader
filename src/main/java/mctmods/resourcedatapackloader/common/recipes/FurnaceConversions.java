package mctmods.resourcedatapackloader.common.recipes;

import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public final class FurnaceConversions {
    private static final List<Rule> RULES = new ArrayList<>();

    private FurnaceConversions() {}

    public static void clear() { RULES.clear(); }

    public static void add(ResourceLocation key, String smelted, String fuel, ItemStack leaves) {
        ItemMatch smeltedMatch = ItemMatch.parse(key, smelted);
        ItemMatch fuelMatch = ItemMatch.parse(key, fuel);
        if (smeltedMatch == null || fuelMatch == null || leaves.isEmpty()) {
            ContentLog.LOGGER.error("A fuel conversion in {} needs a smelted item, a fuel and a leaves item that all name something, skipping it", key);
            return;
        }
        RULES.add(new Rule(smeltedMatch, fuelMatch, leaves));
    }

    public static int size() { return RULES.size(); }

    @Nullable public static ItemStack leaves(ItemStack smelted, ItemStack fuel) {
        for (int index = RULES.size() - 1; index >= 0; index--) {
            Rule rule = RULES.get(index);
            if (rule.smelted.matches(smelted) && rule.fuel.matches(fuel)) { return rule.leaves.copy(); }
        }
        return null;
    }

    private static final class Rule {
        private final ItemMatch smelted;
        private final ItemMatch fuel;
        private final ItemStack leaves;

        private Rule(ItemMatch smelted, ItemMatch fuel, ItemStack leaves) {
            this.smelted = smelted;
            this.fuel = fuel;
            this.leaves = leaves;
        }
    }
}
