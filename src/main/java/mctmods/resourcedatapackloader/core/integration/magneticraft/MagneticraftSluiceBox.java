package mctmods.resourcedatapackloader.core.integration.magneticraft;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

final class MagneticraftSluiceBox extends MagneticraftItemMachine {
    private static final int OUTPUTS = Integer.MAX_VALUE;
    private static final String PAIR = "kotlin.Pair";

    MagneticraftSluiceBox() { super("SluiceBox", null, names("input", "outputs"), names("getInput"), names("getOutputs")); }

    @Override @Nullable Object make(ItemStack input, boolean ore, JsonObject entry, String where) throws ReflectiveOperationException {
        List<AdapterEntry> outputs = MagneticraftJson.outputs(entry, where, OUTPUTS);
        if (outputs == null) { return null; }
        Class<?> pair = AdapterReflect.type(PAIR);
        List<Object> pairs = new ArrayList<>();
        for (AdapterEntry output : outputs) { pairs.add(AdapterReflect.create(pair, output.key, output.values[0])); }
        return create(input, pairs, ore);
    }
}
