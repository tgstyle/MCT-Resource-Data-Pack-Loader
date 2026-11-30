package mctmods.resourcedatapackloader.common.enchantments;

import javax.annotation.Nullable;
import net.minecraft.world.World;

final class EnchantmentWorld {
    private static final ThreadLocal<World> CURRENT = new ThreadLocal<>();

    private EnchantmentWorld() {}

    static void set(World world) { CURRENT.set(world); }

    @Nullable static World current() { return CURRENT.get(); }

    static void clear() { CURRENT.remove(); }
}
