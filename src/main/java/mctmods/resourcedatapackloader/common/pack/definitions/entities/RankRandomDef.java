package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import java.util.List;

public record RankRandomDef(float armor, float armorPiece, float weapon, float offhand, float enchant, int enchantMin, int enchantMax, boolean treasure, List<String> exclude) {
    public static final RankRandomDef NONE = new RankRandomDef(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 5, 29, true, List.of());
}
