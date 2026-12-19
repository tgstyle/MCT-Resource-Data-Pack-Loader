package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;

import com.google.gson.JsonObject;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class MagneticraftSieve extends MagneticraftItemMachine {
    private static final int OUTPUTS = 3;

    MagneticraftSieve() { super("Sieve", null, names("input", "outputs", "duration"), names("getInput"), names("getPrimary", "getSecondary", "getTertiary")); }

    private static ItemStack stack(List<AdapterEntry> outputs, int index) { return index < outputs.size() ? (ItemStack) outputs.get(index).key : ItemStack.EMPTY; }

    private static Float chance(List<AdapterEntry> outputs, int index) { return index < outputs.size() ? (Float) outputs.get(index).values[0] : Float.valueOf(0.0F); }

    @Override @Nullable Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException {
        List<AdapterEntry> outputs = MagneticraftJson.outputs(entry, where, OUTPUTS);
        Float duration = MagneticraftJson.decimal(entry, "duration", where);
        if (outputs == null || duration == null) { return null; }
        return create(input, stack(outputs, 0), chance(outputs, 0), stack(outputs, 1), chance(outputs, 1), stack(outputs, 2), chance(outputs, 2), duration, ore);
    }
}
