package mctmods.resourcedatapackloader.common.items;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.world.item.Item;

public final class ItemEnchantability {
    private static final Map<Item, Integer> SET = new ConcurrentHashMap<>();

    private ItemEnchantability() {}

    public static void clear() { SET.clear(); }

    public static void put(Item item, @Nullable Integer value) {
        if (value != null) { SET.put(item, value); }
    }

    @Nullable public static Integer of(Item item) { return SET.get(item); }
}
