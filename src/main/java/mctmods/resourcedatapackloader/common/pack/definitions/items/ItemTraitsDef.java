package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import net.minecraftforge.common.IRarity;

public final class ItemTraitsDef {
    @Nullable public final Boolean fireResistant;
    @Nullable public final IRarity rarity;
    public final List<RarityRule> rarityWhen;
    @Nullable public final Boolean glint;
    @Nullable public final Integer enchantability;
    @Nullable public final Boolean full3d;

    public ItemTraitsDef(@Nullable Boolean fireResistant, @Nullable IRarity rarity, List<RarityRule> rarityWhen, @Nullable Boolean glint, @Nullable Integer enchantability, @Nullable Boolean full3d) {
        this.fireResistant = fireResistant;
        this.rarity = rarity;
        this.rarityWhen = Collections.unmodifiableList(rarityWhen);
        this.glint = glint;
        this.enchantability = enchantability;
        this.full3d = full3d;
    }

    public static final class RarityRule {
        @Nullable private final NBTTagCompound nbt;
        @Nullable private final Integer damage;
        public final IRarity rarity;

        public RarityRule(@Nullable NBTTagCompound nbt, @Nullable Integer damage, IRarity rarity) {
            this.nbt = nbt;
            this.damage = damage;
            this.rarity = rarity;
        }

        public boolean matches(ItemStack stack) {
            if (damage != null && stack.getMetadata() != damage) { return false; }
            if (nbt == null) { return true; }
            NBTTagCompound held = stack.getTagCompound();
            return held != null && NBTUtil.areNBTEquals(nbt, held, true);
        }
    }
}
