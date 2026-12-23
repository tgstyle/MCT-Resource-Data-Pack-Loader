package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public record ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable Rarity rarity, List<RarityRule> rarityWhen, @Nullable Boolean glint, @Nullable Integer enchantability, @Nullable Boolean full3d) {
    public void on(Item.Properties properties) {
        if (rarity != null) { properties.rarity(rarity); }
        if (Boolean.TRUE.equals(fireResistant)) { properties.fireResistant(); }
    }

    public record RarityRule(@Nullable CompoundTag nbt, @Nullable Integer damage, Rarity rarity) {
        public boolean matches(ItemStack stack) {
            if (damage != null && stack.getDamageValue() != damage) { return false; }
            return nbt == null || stack.getTag() != null && NbtUtils.compareNbt(nbt, stack.getTag(), true);
        }
    }
}
