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

public final class ContentCurios {
    public static final String MOD_ID = "curios";
    private static Boolean absent;
    @Nullable private static Api api;
    private static boolean broken;

    private ContentCurios() {}

    private record Api(Method inventoryOf, Method findCurios, Method stackOf, Method equippedCurios, Method slots, Method stackIn, Method putIn) {}

    public record Worn(Object handler, Method slots, Method stackIn, Method putIn) {
        public int size() {
            try { return (int) slots.invoke(handler); }
            catch (ReflectiveOperationException | RuntimeException ex) { return failed(ex, 0); }
        }

        public ItemStack get(int slot) {
            try { return (ItemStack) stackIn.invoke(handler, slot); }
            catch (ReflectiveOperationException | RuntimeException ex) { return failed(ex, ItemStack.EMPTY); }
        }

        public void set(int slot, ItemStack stack) {
            try { putIn.invoke(handler, slot, stack); }
            catch (ReflectiveOperationException | RuntimeException ex) { failed(ex, null); }
        }
    }

    private static <T> T failed(Exception ex, T fallback) {
        broken = true;
        ContentLog.LOGGER.error("Curios is installed but its API did not answer as expected, so worn items cannot be read", ex);
        return fallback;
    }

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

    @Nullable public static Worn equipped(LivingEntity wearer) {
        if (missing()) { return null; }
        Api held = bound();
        if (held == null) { return null; }
        try {
            Object handler = ((Optional<?>) held.inventoryOf().invoke(null, wearer)).orElse(null);
            return handler == null ? null : new Worn(held.equippedCurios().invoke(handler), held.slots(), held.stackIn(), held.putIn());
        }
        catch (ReflectiveOperationException | RuntimeException ex) { return failed(ex, null); }
    }

    @Nullable private static Api bound() {
        if (api != null) { return api; }
        if (broken) { return null; }
        try {
            Class<?> hooks = Class.forName("top.theillusivec4.curios.api.CuriosApi");
            Class<?> handler = Class.forName("top.theillusivec4.curios.api.type.capability.ICuriosItemHandler");
            Method equipped = handler.getMethod("getEquippedCurios");
            Class<?> items = equipped.getReturnType();
            api = new Api(hooks.getMethod("getCuriosInventory", LivingEntity.class),
                    handler.getMethod("findCurios", Predicate.class),
                    Class.forName("top.theillusivec4.curios.api.SlotResult").getMethod("stack"),
                    equipped, items.getMethod("getSlots"), items.getMethod("getStackInSlot", int.class), items.getMethod("setStackInSlot", int.class, ItemStack.class));
            return api;
        }
        catch (ReflectiveOperationException ex) {
            broken = true;
            ContentLog.LOGGER.error("Curios is installed but its API is not the shape this mod expects, so worn items cannot be read", ex);
            return null;
        }
    }
}
