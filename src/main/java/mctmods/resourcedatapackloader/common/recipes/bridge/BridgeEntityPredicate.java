package mctmods.resourcedatapackloader.common.recipes.bridge;

import com.google.gson.JsonElement;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public final class BridgeEntityPredicate {
    private BridgeEntityPredicate() {}

    @Nullable public static Class<?> entityClass(String id) { return EntityList.getClass(new ResourceLocation(id.trim())); }

    @Nullable static Object build(ArgSpec spec, JsonElement value, String where) {
        if (!BridgeArgs.isText(value)) { return BridgeArgs.bad(where, spec, value, "entity_predicate", null); }
        Class<?> found = entityClass(value.getAsString());
        if (found == null) { return BridgeArgs.bad(where, spec, value, "entity_predicate", null); }
        return (Predicate<EntityLivingBase>) entity -> found.equals(entity.getClass());
    }
}
