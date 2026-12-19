package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;

import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class MagneticraftCrushing extends MagneticraftItemMachine {
    MagneticraftCrushing() { super("CrushingTable", "recipes", names("input", "output"), names("getInput"), names("getOutput")); }

    @Override @Nullable Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException {
        ItemStack output = AdapterJson.item(entry, "output", where);
        return output == null ? null : create(input, output, ore);
    }
}
