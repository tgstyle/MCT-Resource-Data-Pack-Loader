package mctmods.resourcedatapackloader.core.integration.forestry;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterJson;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;

final class ForestryBees {
    private static final String ALLELE_MANAGER = "forestry.api.genetics.AlleleManager";
    private static final String BEE_MANAGER = "forestry.api.apiculture.BeeManager";
    private static final String SPECIES = "forestry.api.apiculture.IAlleleBeeSpecies";

    private ForestryBees() {}

    static Object root() throws ReflectiveOperationException {
        Object root = AdapterReflect.field(AdapterReflect.type(BEE_MANAGER), "beeRoot");
        if (root == null) { throw new IllegalStateException("Forestry has no bee root, so its apiculture module is off"); }
        return root;
    }

    static List<Object> allSpecies() throws ReflectiveOperationException {
        Object registry = registry();
        Class<?> type = AdapterReflect.type(SPECIES);
        Map<String, Object> alleles = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(registry, "getRegisteredAlleles")));
        List<Object> found = new ArrayList<>();
        for (Object allele : alleles.values()) {
            if (type.isInstance(allele)) { found.add(allele); }
        }
        return found;
    }

    @Nullable static Object species(JsonObject entry, String member, String where) throws ReflectiveOperationException {
        String uid = Json.text(entry.get(member));
        if (uid == null) { return AdapterJson.fail(where, member + " must be the uid of a bee species, such as forestry.speciesForest"); }
        Object allele = AdapterReflect.call(registry(), "getAllele", uid);
        if (allele == null || !AdapterReflect.type(SPECIES).isInstance(allele)) { return AdapterJson.fail(where, member + " " + uid + " is not a registered bee species"); }
        return allele;
    }

    static String uid(Object allele) throws ReflectiveOperationException { return (String) AdapterReflect.call(allele, "getUID"); }

    private static Object registry() throws ReflectiveOperationException {
        Object registry = AdapterReflect.field(AdapterReflect.type(ALLELE_MANAGER), "alleleRegistry");
        if (registry == null) { throw new IllegalStateException("Forestry has no allele registry yet"); }
        return registry;
    }
}
