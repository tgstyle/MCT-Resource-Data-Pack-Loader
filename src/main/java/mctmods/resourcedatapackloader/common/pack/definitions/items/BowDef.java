package mctmods.resourcedatapackloader.common.pack.definitions.items;

import java.util.List;

public record BowDef(int durability, float damage, float velocity, float drawTime, float inaccuracy, List<String> ammo, String repairItem, String repairOre) {}
