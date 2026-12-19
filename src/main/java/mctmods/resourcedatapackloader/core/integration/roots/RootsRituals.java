package mctmods.resourcedatapackloader.core.integration.roots;

import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;

final class RootsRituals extends RootsInPlace {
    private static final String BASE = "epicsquid.roots.ritual.RitualBase";
    private static final String REGISTRY = "epicsquid.roots.ritual.RitualRegistry";
    private static final int SLOTS = 5;

    RootsRituals() { super("ritual", "ritual", "recipe", "disabled", "properties", DISABLE_ALL); }

    @Override @Nullable Object find(String name) throws ReflectiveOperationException { return AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "getRitual", name); }

    @Override Collection<?> all() throws ReflectiveOperationException { return registered(REGISTRY, "getRituals"); }

    @Override void silence(Object subject, String id, List<String> touched) throws ReflectiveOperationException { setField(subject, "recipe", AdapterReflect.field(AdapterReflect.type(BASE + "$RitualRecipe"), "EMPTY"), id, touched); }

    @Override String baseType() { return BASE; }

    @Override Object recipe(Object subject, Object[] ingredients) throws ReflectiveOperationException {
        return AdapterReflect.createExact(AdapterReflect.type(BASE + "$RitualRecipe"), new Class<?>[] {AdapterReflect.type(BASE), Object[].class}, subject, ingredients);
    }

    @Override int least() { return SLOTS; }

    @Override int most() { return SLOTS; }
}
