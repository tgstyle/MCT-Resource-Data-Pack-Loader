package mctmods.resourcedatapackloader.common.util;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;

public record ItemMatch(@Nullable Item item, @Nullable TagKey<Item> tag, int rank, boolean foodOnly) {
    public static final String ANY = "*";
    private static final int ANY_RANK = 0;
    private static final int TAG_RANK = 1;
    private static final int ITEM_RANK = 2;

    public static ItemMatch of(Item item) { return new ItemMatch(item, null, ITEM_RANK, false); }

    public static ItemMatch of(TagKey<Item> tag) { return new ItemMatch(null, tag, TAG_RANK, false); }

    @Nullable public static ItemMatch parseFood(ResourceLocation key, String text, boolean food) {
        if (!food) { return parse(key, text); }
        if (text.trim().isEmpty()) { return new ItemMatch(null, null, TAG_RANK, true); }
        ItemMatch base = parse(key, text);
        return base == null ? null : new ItemMatch(base.item, base.tag, base.rank, true);
    }

    public static ItemMatch parseOrThrow(ResourceLocation key, String text, String what) {
        ItemMatch match = parse(key, text);
        if (match == null) { throw new IllegalArgumentException(what + " '" + text + "' matches nothing"); }
        return match;
    }

    @Nullable public static ItemMatch parse(ResourceLocation key, String text) {
        String held = text.trim();
        if (held.isEmpty()) {
            ContentLog.LOGGER.error("{} names no item, item tag or {} to match, ignoring it", key, ANY);
            return null;
        }
        if (ANY.equals(held)) { return new ItemMatch(null, null, ANY_RANK, false); }
        if (held.startsWith("#")) {
            ResourceLocation name = ResourceLocation.tryParse(held.substring(1).trim());
            if (name == null) {
                ContentLog.LOGGER.error("{} names the tag '{}', which is not a valid tag id, ignoring it", key, held);
                return null;
            }
            return new ItemMatch(null, TagKey.create(Registries.ITEM, name), TAG_RANK, false);
        }
        Item item = ContentStacks.find(key, held);
        return item == null ? null : new ItemMatch(item, null, ITEM_RANK, false);
    }

    public boolean matches(ItemStack stack) {
        if (stack.isEmpty() || foodOnly && stack.getFoodProperties(null) == null) { return false; }
        if (tag != null) { return stack.is(tag); }
        return item == null || stack.is(item);
    }

    public List<ItemStack> stacks() {
        if (tag != null) {
            List<ItemStack> tagged = new ArrayList<>();
            ITagManager<Item> manager = ForgeRegistries.ITEMS.tags();
            if (manager == null) { return tagged; }
            for (Item each : manager.getTag(tag)) { tagged.add(new ItemStack(each)); }
            return tagged;
        }
        return item == null ? List.of() : List.of(new ItemStack(item));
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
