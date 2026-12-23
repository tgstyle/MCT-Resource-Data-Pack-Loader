package mctmods.resourcedatapackloader.common.pack.definitions.items;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.DamageResistant;
import net.minecraft.world.item.enchantment.Enchantable;

public record ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable Rarity rarity, @Nullable TextColor color, @Nullable Boolean glint, @Nullable Integer enchantability, @Nullable Boolean full3d, List<RarityRule> rarityWhen) {
    public void on(Item.Properties properties) {
        if (rarity != null) { properties.rarity(rarity); }
        if (Boolean.TRUE.equals(fireResistant)) { properties.fireResistant(); }
    }

    public boolean late() { return glint != null || enchantability != null; }

    public void on(DataComponentMap.Builder builder, Identifier source) {
        if (rarity != null) { builder.set(DataComponents.RARITY, rarity); }
        if (glint != null) { builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, glint); }
        if (enchantability != null) { builder.set(DataComponents.ENCHANTABLE, enchantability > 0 ? new Enchantable(enchantability) : null); }
        if (fireResistant == null) { return; }
        if (!fireResistant) {
            builder.set(DataComponents.DAMAGE_RESISTANT, null);
            return;
        }
        Optional<HolderSet.Named<DamageType>> fire = ContentStacks.registries().lookup(Registries.DAMAGE_TYPE).flatMap(types -> types.get(DamageTypeTags.IS_FIRE));
        if (fire.isPresent()) { builder.set(DataComponents.DAMAGE_RESISTANT, new DamageResistant(fire.get())); }
        else { ContentLog.LOGGER.error("Override {} sets fireResistant, but the fire damage type tag is not loaded here, leaving it out", source); }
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
