package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Unit;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CustomData;

public record ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable Rarity rarity, @Nullable TextColor color, @Nullable Boolean glint, @Nullable Integer enchantability, @Nullable Boolean full3d, List<RarityRule> rarityWhen) {
    public void on(Item.Properties properties) {
        if (rarity != null) { properties.rarity(rarity); }
        if (Boolean.TRUE.equals(fireResistant)) { properties.fireResistant(); }
    }

    public void on(DataComponentMap.Builder builder) {
        if (rarity != null) { builder.set(DataComponents.RARITY, rarity); }
        if (glint != null) { builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, glint); }
        if (fireResistant != null) { builder.set(DataComponents.FIRE_RESISTANT, fireResistant ? Unit.INSTANCE : null); }
    }

    public record RarityRule(@Nullable CompoundTag nbt, @Nullable Integer damage, Rarity rarity, @Nullable TextColor color) {
        public boolean matches(ItemStack stack) {
            if (damage != null && stack.getDamageValue() != damage) { return false; }
            if (nbt == null) { return true; }
            CustomData held = stack.get(DataComponents.CUSTOM_DATA);
            return held != null && held.matchedBy(nbt);
        }
    }
}
