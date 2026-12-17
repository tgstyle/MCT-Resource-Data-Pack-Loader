package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.SideUtils;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.awt.Point;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

final class AstralPerkTree {
    static final String PERK = "hellfirepvp.astralsorcery.common.constellation.perk.AbstractPerk";
    private static final String TREE = "hellfirepvp.astralsorcery.common.constellation.perk.tree.PerkTree";

    interface Edit {
        void run() throws ReflectiveOperationException;
    }

    private AstralPerkTree() {}

    static Object tree() throws ReflectiveOperationException { return Objects.requireNonNull(AdapterReflect.field(AdapterReflect.type(TREE), "PERK_TREE")); }

    static List<Object> perks() throws ReflectiveOperationException {
        List<Object> out = new ArrayList<>();
        Collection<Object> points = ReflectionUtil.cast(Objects.requireNonNull(AdapterReflect.call(tree(), "getPerkPoints")));
        for (Object point : points) { out.add(AdapterReflect.call(point, "getPerk")); }
        return out;
    }

    @Nullable static Object perk(String id) throws ReflectiveOperationException { return AdapterReflect.call(tree(), "getPerk", new ResourceLocation(id.trim())); }

    static String id(Object perk) throws ReflectiveOperationException { return String.valueOf(AdapterReflect.call(perk, "getRegistryName")); }

    static Point offset(Object perk) throws ReflectiveOperationException { return (Point) Objects.requireNonNull(AdapterReflect.call(perk, "getOffset")); }

    @Nullable static Object occupant(Point at, @Nullable Object ignoring) throws ReflectiveOperationException {
        for (Object perk : perks()) {
            if (perk != ignoring && offset(perk).equals(at)) { return perk; }
        }
        return null;
    }

    static <T> T held(String name) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(TREE), name).get(tree())); }

    static void connect(Object from, Object to) throws ReflectiveOperationException {
        Object connector = AdapterReflect.call(tree(), "tryGetConnector", from);
        if (connector == null || AdapterReflect.call(tree(), "tryGetConnector", to) == null) { throw new IllegalStateException(id(from) + " and " + id(to) + " must both be in the tree"); }
        AdapterReflect.call(connector, "connect", to);
    }

    static void disconnect(Object one, Object other) throws ReflectiveOperationException {
        cut(one, other);
        cut(other, one);
    }

    static void register(Object perk) throws ReflectiveOperationException {
        Object holder = occupant(offset(perk), perk);
        if (holder != null) { throw new IllegalStateException("point " + offset(perk).x + "," + offset(perk).y + " is taken by " + id(holder)); }
        unfrozen(() -> AdapterReflect.call(tree(), "registerPerk", perk));
    }

    static void unregister(Object perk) throws ReflectiveOperationException {
        unfrozen(() -> {
            Map<Object, Collection<Object>> links = held("doubleConnections");
            links.computeIfAbsent(perk, added -> new LinkedList<>());
            for (Object other : new ArrayList<>(links.keySet())) {
                if (!other.equals(perk)) { cut(other, perk); }
            }
            AdapterReflect.call(tree(), "removePerk", perk);
            links.remove(perk);
        });
    }

    static void refresh(Object perk) throws ReflectiveOperationException {
        if (SideUtils.isClient()) { AdapterReflect.call(perk, "clearClientCaches"); }
    }

    private static void cut(Object from, Object to) throws ReflectiveOperationException {
        Object connector = AdapterReflect.call(tree(), "tryGetConnector", from);
        if (connector != null) { AdapterReflect.call(connector, "disconnect", to); }
    }

    private static void unfrozen(Edit edit) throws ReflectiveOperationException {
        Field frozen = AdapterReflect.access(AdapterReflect.type(TREE), "frozen");
        Object tree = tree();
        boolean was = frozen.getBoolean(tree);
        frozen.setBoolean(tree, false);
        try { edit.run(); }
        finally { frozen.setBoolean(tree, was); }
    }
}
