package mctmods.resourcedatapackloader.common.enchantments;

import javax.annotation.Nullable;
import net.minecraft.world.level.Level;

final class EnchantmentWorld {
    private static final ThreadLocal<Level> CURRENT = new ThreadLocal<>();

    private EnchantmentWorld() {}

    static void set(Level level) { CURRENT.set(level); }

    @Nullable static Level current() { return CURRENT.get(); }

    static void clear() { CURRENT.remove(); }
}
