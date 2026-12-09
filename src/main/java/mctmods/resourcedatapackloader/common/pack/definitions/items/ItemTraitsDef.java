package mctmods.resourcedatapackloader.common.pack.definitions.items;

import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.DamageResistant;

public record ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable Rarity rarity) {
    public void on(Item.Properties properties) {
        if (rarity != null) { properties.rarity(rarity); }
        if (Boolean.TRUE.equals(fireResistant)) { properties.fireResistant(); }
    }

    public void on(DataComponentMap.Builder builder, Identifier source) {
        if (rarity != null) { builder.set(DataComponents.RARITY, rarity); }
        if (fireResistant == null) { return; }
        if (!fireResistant) {
            builder.set(DataComponents.DAMAGE_RESISTANT, null);
            return;
        }
        Optional<HolderSet.Named<DamageType>> fire = ContentStacks.registries().lookup(Registries.DAMAGE_TYPE).flatMap(types -> types.get(DamageTypeTags.IS_FIRE));
        if (fire.isPresent()) { builder.set(DataComponents.DAMAGE_RESISTANT, new DamageResistant(fire.get())); }
        else { ContentLog.LOGGER.error("Override {} sets fireResistant, but the fire damage type tag is not loaded here, leaving it out", source); }
    }
}
