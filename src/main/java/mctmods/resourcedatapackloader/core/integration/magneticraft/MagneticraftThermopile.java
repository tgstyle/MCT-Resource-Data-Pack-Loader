package mctmods.resourcedatapackloader.core.integration.magneticraft;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;

final class MagneticraftThermopile extends MagneticraftTarget {
    MagneticraftThermopile() { super("Thermopile", "recipeList", names("state", "temperature", "conductivity"), names("getBlockState"), Collections.emptyList()); }

    @Override @Nullable List<Object> build(JsonObject entry, String where) throws ReflectiveOperationException {
        IBlockState state = MagneticraftJson.state(entry, where);
        Float temperature = MagneticraftJson.signed(entry, "temperature", where);
        Float conductivity = MagneticraftJson.signed(entry, "conductivity", where);
        if (state == null || temperature == null || conductivity == null) { return null; }
        return Collections.singletonList(create(state, temperature, conductivity));
    }
}
