package mctmods.resourcedatapackloader.core.integration.forestry;

import net.minecraft.item.ItemStack;

final class ForestryBeeProduct {
    final Object species;
    final String uid;
    final ItemStack stack;
    final float chance;

    ForestryBeeProduct(Object species, String uid, ItemStack stack, float chance) {
        this.species = species;
        this.uid = uid;
        this.stack = stack;
        this.chance = chance;
    }
}
