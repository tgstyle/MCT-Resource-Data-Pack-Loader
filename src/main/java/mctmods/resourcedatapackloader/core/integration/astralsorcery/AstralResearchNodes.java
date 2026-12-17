package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.Enums;
import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterEntry;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

final class AstralResearchNodes {
    static final String NODE = "hellfirepvp.astralsorcery.common.data.research.ResearchNode";
    static final String PROGRESSION = "hellfirepvp.astralsorcery.common.data.research.ResearchProgression";
    private static final String POS_X = "renderPosX";
    private static final String POS_Z = "renderPosZ";

    private AstralResearchNodes() {}

    static Object[] progressions() throws ReflectiveOperationException { return AdapterReflect.type(PROGRESSION).getEnumConstants(); }

    static List<Object> nodes(Object progression) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(progression, "getResearchNodes"))); }

    static List<Object> links(Object node) throws ReflectiveOperationException { return ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(node, "getConnectionsTo"))); }

    static String nameOf(Object node) throws ReflectiveOperationException { return (String) AdapterReflect.call(node, "getSimpleName"); }

    @Nullable static Object constant(String type, String name) throws ReflectiveOperationException { return Enums.byName(Arrays.asList(AdapterReflect.type(type).getEnumConstants()), each -> ((Enum<?>) each).name(), name); }

    @Nullable static Object find(String name) throws ReflectiveOperationException { return AdapterReflect.invoke(null, AdapterReflect.type(PROGRESSION), "findNode", name); }

    static Object progressionOf(Object node) throws ReflectiveOperationException {
        for (Object progression : progressions()) {
            if (nodes(progression).contains(node)) { return progression; }
        }
        throw new IllegalStateException("research node " + nameOf(node) + " is in no tab");
    }

    static int xOf(Object node) throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(NODE), POS_X).getInt(node); }

    static int zOf(Object node) throws ReflectiveOperationException { return AdapterReflect.access(AdapterReflect.type(NODE), POS_Z).getInt(node); }

    static void place(Object node, int x, int z) throws ReflectiveOperationException {
        AdapterReflect.access(AdapterReflect.type(NODE), POS_X).setInt(node, x);
        AdapterReflect.access(AdapterReflect.type(NODE), POS_Z).setInt(node, z);
    }

    @Nullable static Object occupant(Object progression, int x, int z, @Nullable Object except) throws ReflectiveOperationException {
        for (Object node : nodes(progression)) {
            if (node != except && xOf(node) == x && zOf(node) == z) { return node; }
        }
        return null;
    }

    static boolean linked(Object first, Object second) throws ReflectiveOperationException { return links(first).contains(second) || links(second).contains(first); }

    static void register(AdapterEntry made) throws ReflectiveOperationException { AdapterReflect.call(AdapterReflect.call(made.values[0], "getRegistry"), "register", made.key); }
}
