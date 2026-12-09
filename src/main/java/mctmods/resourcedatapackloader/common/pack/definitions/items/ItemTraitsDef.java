package mctmods.resourcedatapackloader.common.pack.definitions.items;

import javax.annotation.Nullable;
import net.minecraft.item.EnumRarity;

public final class ItemTraitsDef {
    @Nullable public final Boolean fireResistant;
    @Nullable public final EnumRarity rarity;

    public ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable EnumRarity rarity) {
        this.fireResistant = fireResistant;
        this.rarity = rarity;
    }
}
