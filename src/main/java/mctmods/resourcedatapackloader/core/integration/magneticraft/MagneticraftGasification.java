package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;

import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

final class MagneticraftGasification extends MagneticraftItemMachine {
    MagneticraftGasification() { super("GasificationUnit", "recipes", names("input", "output", "fluidOutput", "duration", "minTemperature"), names("getInput"), names("getItemOutput", "getFluidOutput")); }

    @Override @Nullable Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException {
        if (!entry.has("output") && !entry.has("fluidOutput")) { return AdapterJson.fail(where, "output or fluidOutput is required"); }
        ItemStack output = entry.has("output") ? AdapterJson.item(entry, "output", where) : ItemStack.EMPTY;
        FluidStack fluid = entry.has("fluidOutput") ? AdapterJson.fluidText(entry, "fluidOutput", where) : null;
        Float duration = MagneticraftJson.decimal(entry, "duration", where);
        Float temperature = MagneticraftJson.signed(entry, "minTemperature", where);
        if (output == null || duration == null || temperature == null || entry.has("fluidOutput") && fluid == null) { return null; }
        return create(input, output, fluid, duration, temperature, ore);
    }
}
