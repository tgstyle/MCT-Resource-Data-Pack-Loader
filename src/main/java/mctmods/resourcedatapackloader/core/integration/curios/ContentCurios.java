package mctmods.resourcedatapackloader.core.integration.curios;

import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.items.IItemHandlerModifiable;

public final class ContentCurios {
    public static final String MOD_ID = "curios";
    private static Boolean absent;
    @Nullable private static Api api;
    private static boolean broken;

    private ContentCurios() {}

    private record Api(Method inventoryOf, Method findCurios, Method stackOf, Method equippedCurios) {}

    public static boolean missing() {
        if (absent == null) { absent = ModList.get() == null || !ModList.get().isLoaded(MOD_ID); }
        return absent;
    }

    public static List<ItemStack> worn(LivingEntity wearer, Predicate<ItemStack> ours) {
        List<ItemStack> found = new ArrayList<>();
        if (missing()) { return found; }
        Api held = bound();
        if (held == null) { return found; }
        try {
            Object handler = ((Optional<?>) held.inventoryOf().invoke(null, wearer)).orElse(null);
            if (handler == null) { return found; }
            for (Object result : (List<?>) held.findCurios().invoke(handler, ours)) { found.add((ItemStack) held.stackOf().invoke(result)); }
        }
        catch (ReflectiveOperationException | RuntimeException ex) {
            broken = true;
            ContentLog.LOGGER.error("Curios is installed but its API did not answer as expected, so worn items cannot be read", ex);
        }
        return found;
    }

    @Nullable public static IItemHandlerModifiable equipped(LivingEntity wearer) {
        if (missing()) { return null; }
        Api held = bound();
        if (held == null) { return null; }
        try {
            Object handler = ((Optional<?>) held.inventoryOf().invoke(null, wearer)).orElse(null);
            return handler == null ? null : (IItemHandlerModifiable) held.equippedCurios().invoke(handler);
        }
        catch (ReflectiveOperationException | RuntimeException ex) {
            broken = true;
            ContentLog.LOGGER.error("Curios is installed but its API did not answer as expected, so worn items cannot be read", ex);
            return null;
        }
    }

    @Nullable private static Api bound() {
        if (api != null) { return api; }
        if (broken) { return null; }
        try {
            Class<?> hooks = Class.forName("top.theillusivec4.curios.api.CuriosApi");
            Class<?> handler = Class.forName("top.theillusivec4.curios.api.type.capability.ICuriosItemHandler");
            api = new Api(hooks.getMethod("getCuriosInventory", LivingEntity.class),
                    handler.getMethod("findCurios", Predicate.class),
                    Class.forName("top.theillusivec4.curios.api.SlotResult").getMethod("stack"),
                    handler.getMethod("getEquippedCurios"));
            return api;
        }
        catch (ReflectiveOperationException ex) {
            broken = true;
            ContentLog.LOGGER.error("Curios is installed but its API is not the shape this mod expects, so worn items cannot be read", ex);
            return null;
        }
    }
}
