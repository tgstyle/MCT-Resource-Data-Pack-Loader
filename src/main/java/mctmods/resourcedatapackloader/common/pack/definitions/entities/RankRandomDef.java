package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.Collections;
import java.util.List;

public final class RankRandomDef {
    public static final RankRandomDef NONE = new RankRandomDef(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5, 29, true, Collections.emptyList());

    public final float armor;
    public final float armorPiece;
    public final float weapon;
    public final float offhand;
    public final float enchant;
    public final int enchantMin;
    public final int enchantMax;
    public final boolean treasure;
    public final List<String> exclude;

    public RankRandomDef(float armor, float armorPiece, float weapon, float offhand, float enchant, int enchantMin, int enchantMax, boolean treasure, List<String> exclude) {
        this.armor = armor;
        this.armorPiece = armorPiece;
        this.weapon = weapon;
        this.offhand = offhand;
        this.enchant = enchant;
        this.enchantMin = enchantMin;
        this.enchantMax = enchantMax;
        this.treasure = treasure;
        this.exclude = Collections.unmodifiableList(exclude);
    }
}
