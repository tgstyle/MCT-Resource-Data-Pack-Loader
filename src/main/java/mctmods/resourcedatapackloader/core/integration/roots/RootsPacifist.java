package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

final class RootsPacifist extends RootsMapTarget {
    private static final String ENTRY = "epicsquid.roots.recipe.PacifistEntry";

    RootsPacifist() { super("pacifistEntities", "pacifist", "name", "entity"); }

    @Override public List<Object> inputs(Object entry) throws ReflectiveOperationException { return classInputs(entry, "getEntityClass"); }

    @Override public List<Object> outputs(Object entry) { return Collections.emptyList(); }

    @Override void changed() throws ReflectiveOperationException {
        Map<Object, Object> classes = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.field(RootsNames.recipes(), "pacifistClasses")));
        classes.clear();
        for (Object entry : RootsNames.recipeMap("pacifistEntities").values()) { classes.put(AdapterReflect.call(entry, "getEntityClass"), entry); }
    }

    @Override @Nullable Object build(JsonObject entry, ResourceLocation name, String where) throws ReflectiveOperationException {
        Class<? extends Entity> type = RootsNames.entityOf(entry, where);
        if (type == null) { return null; }
        Class<?> held = AdapterReflect.type(ENTRY);
        Object pacifist = AdapterReflect.create(held, type, name.getPath());
        AdapterReflect.access(held, "name").set(pacifist, name);
        return pacifist;
    }
}
