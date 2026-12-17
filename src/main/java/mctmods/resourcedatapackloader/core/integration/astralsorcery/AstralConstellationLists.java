package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import mctmods.resourcedatapackloader.core.util.ReflectionUtil;
import mctmods.resourcedatapackloader.core.util.bridge.AdapterReflect;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;

final class AstralConstellationLists {
    static final String REGISTRY = "hellfirepvp.astralsorcery.common.constellation.ConstellationRegistry";
    static final String BASE = "hellfirepvp.astralsorcery.common.constellation.ConstellationBase";
    private static final String SKY = "hellfirepvp.astralsorcery.common.constellation.distribution.ConstellationSkyHandler";
    private static final List<String> FIELDS = Collections.unmodifiableList(Arrays.asList("generalConstellationList", "majorConstellations", "weakConstellations", "minorConstellations", "specialShowupConstellations"));

    private AstralConstellationLists() {}

    private static List<Object> held(int field) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.field(AdapterReflect.type(REGISTRY), FIELDS.get(field))); }

    static List<Object> all() throws ReflectiveOperationException { return held(0); }

    static Object byName(String name) throws ReflectiveOperationException { return AdapterReflect.invoke(null, AdapterReflect.type(REGISTRY), "getConstellationByName", name); }

    static List<Object> signature(Object constellation) throws ReflectiveOperationException { return ReflectionUtil.cast(AdapterReflect.access(AdapterReflect.type(BASE), "signatureItems").get(constellation)); }

    static int[] take(Object constellation) throws ReflectiveOperationException {
        int[] at = new int[FIELDS.size()];
        for (int i = 0; i < at.length; i++) {
            List<Object> list = held(i);
            at[i] = list.indexOf(constellation);
            if (at[i] >= 0) { list.remove(at[i]); }
        }
        return at;
    }

    static void put(Object constellation, int[] at) throws ReflectiveOperationException {
        for (int i = 0; i < at.length; i++) {
            if (at[i] < 0) { continue; }
            List<Object> list = held(i);
            list.add(Math.min(at[i], list.size()), constellation);
        }
    }

    static void resetSky() throws ReflectiveOperationException {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null) { return; }
        Object sky = AdapterReflect.invoke(null, AdapterReflect.type(SKY), "getInstance");
        for (WorldServer world : server.worlds) {
            if (world != null) { AdapterReflect.call(sky, "informWorldUnload", world); }
        }
    }
}
