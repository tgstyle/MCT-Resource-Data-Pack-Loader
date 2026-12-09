package mctmods.resourcedatapackloader.common.util.loot;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.world.storage.loot.LootContext;

public final class LootOrigins {
    private static final ThreadLocal<LootContext> CONTEXT = new ThreadLocal<>();

    private LootOrigins() {}

    public static void enter(LootContext context) { CONTEXT.set(context); }

    public static void leave() { CONTEXT.remove(); }

    @Nullable public static Entity looted() {
        LootContext context = CONTEXT.get();
        return context == null ? null : context.getLootedEntity();
    }
}
