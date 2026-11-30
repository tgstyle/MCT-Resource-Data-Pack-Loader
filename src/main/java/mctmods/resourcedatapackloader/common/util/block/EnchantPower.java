package mctmods.resourcedatapackloader.common.util.block;

import mctmods.resourcedatapackloader.common.pack.definitions.blocks.BlockDef;

public final class EnchantPower {
    private EnchantPower() {}

    public static float of(BlockDef def) { return def.enchantPower(); }
}
