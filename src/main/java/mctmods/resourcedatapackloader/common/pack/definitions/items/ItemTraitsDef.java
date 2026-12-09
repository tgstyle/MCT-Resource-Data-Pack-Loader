package mctmods.resourcedatapackloader.common.pack.definitions.items;

import javax.annotation.Nullable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public record ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable Rarity rarity) {
    public void on(Item.Properties properties) {
        if (rarity != null) { properties.rarity(rarity); }
        if (Boolean.TRUE.equals(fireResistant)) { properties.fireResistant(); }
    }
}
