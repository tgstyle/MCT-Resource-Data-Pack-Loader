package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.IdNames;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;

public final class ItemMatch {
    public static final String ANY = "*";
    private static final int ANY_RANK = 0;
    private static final int TAG_RANK = 1;
    private static final int ITEM_RANK = 2;
    private final ItemStack item;
    private final String ore;
    private final int rank;
    private final boolean foodOnly;

    private ItemMatch(ItemStack item, String ore, int rank) { this(item, ore, rank, false); }

    private ItemMatch(ItemStack item, String ore, int rank, boolean foodOnly) {
        this.item = item;
        this.ore = ore;
        this.rank = rank;
        this.foodOnly = foodOnly;
    }

    @Nullable public static ItemMatch parseFood(ResourceLocation key, String text, boolean food) {
        if (!food) { return parse(key, text); }
        if (text.trim().isEmpty()) { return new ItemMatch(ItemStack.EMPTY, "", TAG_RANK, true); }
        ItemMatch base = parse(key, text);
        return base == null ? null : new ItemMatch(base.item, base.ore, base.rank, true);
    }

    private static boolean isFood(ItemStack stack) { return stack.getItem() instanceof ItemFood || ContentOverrides.edible(stack.getItem()) != null; }

    public static ItemMatch parseOrThrow(ResourceLocation key, String text, String what) {
        ItemMatch match = parse(key, text);
        if (match == null) { throw new IllegalArgumentException(what + " '" + text + "' matches nothing"); }
        return match;
    }

    @Nullable public static ItemMatch parse(ResourceLocation key, String text) {
        String held = text.trim();
        if (held.isEmpty()) {
            ContentLog.LOGGER.error("{} names no item, ore name or {} to match, ignoring it", key, ANY);
            return null;
        }
        if (ANY.equals(held)) { return new ItemMatch(ItemStack.EMPTY, "", ANY_RANK); }
        String ore = IdNames.tag(held);
        if (ore != null) {
            if (ore.isEmpty()) {
                ContentLog.LOGGER.error("{} names an empty ore name, ignoring it", key);
                return null;
            }
            return new ItemMatch(ItemStack.EMPTY, ore, TAG_RANK);
        }
        ItemStack stack = ContentStacks.parse(key, held, 1);
        return stack.isEmpty() ? null : new ItemMatch(stack, "", ITEM_RANK);
    }

    public static ItemMatch of(ItemStack stack) { return new ItemMatch(stack, "", ITEM_RANK); }

    public static ItemMatch ofOre(String ore) { return new ItemMatch(ItemStack.EMPTY, ore, TAG_RANK); }

    public boolean isItem() { return rank == ITEM_RANK; }

    public boolean matches(ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        if (foodOnly && !isFood(stack)) { return false; }
        if (rank == ANY_RANK || foodOnly && rank == TAG_RANK && ore.isEmpty()) { return true; }
        if (rank == TAG_RANK) { return ContentStacks.inOres(OreDictionary.getOres(ore, false), stack); }
        return ContentStacks.matches(stack, item.getItem(), item.getMetadata());
    }

    public List<ItemStack> stacks() {
        if (rank == TAG_RANK) { return OreDictionary.getOres(ore, false); }
        return rank == ITEM_RANK ? Collections.singletonList(item) : Collections.emptyList();
    }

    @Nullable public static <T> T pick(List<T> rules, Function<T, ItemMatch> match, ItemStack stack) {
        T best = null;
        int bestRank = -1;
        for (T rule : rules) {
            ItemMatch each = match.apply(rule);
            if (each.rank >= bestRank && each.matches(stack)) {
                best = rule;
                bestRank = each.rank;
            }
        }
        return best;
    }
}
