package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.integration.advancedmortars.AdvancedMortarsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.advancedrocketry.AdvancedRocketryNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.alchemistry.AlchemistryNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.appliedenergistics2.AppliedEnergisticsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.armorplus.ArmorPlusNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.astralsorcery.AstralNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.avaritia.AvaritiaNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.betterwithmods.BetterWithModsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.botania.BotaniaNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.chisel.ChiselNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.draconic.DraconicNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.enderio.EnderIoXmlAdapter;
import mctmods.resourcedatapackloader.core.integration.extendedcrafting.ExtendedCraftingNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.extrautils2.ExtraUtilitiesNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.foregoing.ForegoingNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.ic2classic.Ic2ClassicNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechBloomAnvil;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechChoppingSawmill;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.quarryplus.QuarryPlusNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.thermal.ThermalNativeAdapter;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.Loader;

public final class BridgeAdapters {
    private static final String ENDERIO_XML = "enderio_xml";
    private static final String THERMAL_NATIVE = "thermalexpansion_native";
    private static final String CHISEL_NATIVE = "chisel_native";
    private static final String DRACONIC_NATIVE = "draconicevolution_native";
    private static final String FOREGOING_NATIVE = "industrialforegoing_native";
    private static final String AE2_NATIVE = "appliedenergistics2_native";
    private static final String EXU2_NATIVE = "extrautils2_native";
    private static final String IC2_CLASSIC_NATIVE = "ic2classic_native";
    private static final String ASTRAL_NATIVE = "astralsorcery_native";
    private static final String BOTANIA_NATIVE = "botania_native";
    private static final String ARMORPLUS_NATIVE = "armorplus_native";
    private static final String AVARITIA_NATIVE = "avaritia_native";
    private static final String EXTENDEDCRAFTING_NATIVE = "extendedcrafting_native";
    private static final String BWM_NATIVE = "betterwithmods_native";
    private static final String PYROTECH_NATIVE = "pyrotech_native";
    private static final String QUARRYPLUS_NATIVE = "quarryplus_native";
    private static final String MORTARS_NATIVE = "advancedmortars_native";
    private static final String ROCKETRY_NATIVE = "advancedrocketry_native";
    private static final String ALCHEMISTRY_NATIVE = "alchemistry_native";
    private static final Map<String, Function<String, BridgeAdapter>> FACTORIES = new HashMap<>();

    static {
        if (Loader.isModLoaded("enderio")) { FACTORIES.put(ENDERIO_XML, EnderIoXmlAdapter::open); }
        if (Loader.isModLoaded("thermalexpansion")) { FACTORIES.put(THERMAL_NATIVE, ThermalNativeAdapter::open); }
        if (Loader.isModLoaded("chisel")) { FACTORIES.put(CHISEL_NATIVE, ChiselNativeAdapter::open); }
        if (Loader.isModLoaded("draconicevolution")) { FACTORIES.put(DRACONIC_NATIVE, DraconicNativeAdapter::open); }
        if (Loader.isModLoaded("industrialforegoing")) { FACTORIES.put(FOREGOING_NATIVE, ForegoingNativeAdapter::open); }
        if (Loader.isModLoaded("appliedenergistics2")) { FACTORIES.put(AE2_NATIVE, AppliedEnergisticsNativeAdapter::open); }
        if (Loader.isModLoaded("extrautils2")) { FACTORIES.put(EXU2_NATIVE, ExtraUtilitiesNativeAdapter::open); }
        if (Loader.isModLoaded("ic2") && Ic2ClassicNativeAdapter.present()) { FACTORIES.put(IC2_CLASSIC_NATIVE, Ic2ClassicNativeAdapter::open); }
        if (Loader.isModLoaded("astralsorcery")) { FACTORIES.put(ASTRAL_NATIVE, AstralNativeAdapter::open); }
        if (Loader.isModLoaded("botania")) { FACTORIES.put(BOTANIA_NATIVE, BotaniaNativeAdapter::open); }
        if (Loader.isModLoaded("armorplus")) { FACTORIES.put(ARMORPLUS_NATIVE, ArmorPlusNativeAdapter::open); }
        if (Loader.isModLoaded("avaritia")) { FACTORIES.put(AVARITIA_NATIVE, AvaritiaNativeAdapter::open); }
        if (Loader.isModLoaded("extendedcrafting")) { FACTORIES.put(EXTENDEDCRAFTING_NATIVE, ExtendedCraftingNativeAdapter::open); }
        if (Loader.isModLoaded("betterwithmods")) { FACTORIES.put(BWM_NATIVE, BetterWithModsNativeAdapter::open); }
        if (Loader.isModLoaded("quarryplus")) { FACTORIES.put(QUARRYPLUS_NATIVE, QuarryPlusNativeAdapter::open); }
        if (Loader.isModLoaded("advancedmortars")) { FACTORIES.put(MORTARS_NATIVE, AdvancedMortarsNativeAdapter::open); }
        if (Loader.isModLoaded("advancedrocketry") && Loader.isModLoaded("libvulpes")) { FACTORIES.put(ROCKETRY_NATIVE, AdvancedRocketryNativeAdapter::open); }
        if (Loader.isModLoaded("alchemistry")) { FACTORIES.put(ALCHEMISTRY_NATIVE, AlchemistryNativeAdapter::open); }
        if (Loader.isModLoaded("pyrotech")) {
            FACTORIES.put(PYROTECH_NATIVE, PyrotechNativeAdapter::open);
            BridgeInherit.registerNative(PyrotechChoppingSawmill.NAME, new PyrotechChoppingSawmill());
            BridgeInherit.registerNative(PyrotechBloomAnvil.NAME, new PyrotechBloomAnvil());
        }
    }

    private BridgeAdapters() {}

    public interface BridgeAdapter {
        List<Object> entries();

        List<Object> inputs(Object entry);

        List<Object> outputs(Object entry);

        int remove(Object entry);

        void restore(Object entry, int index);

        void add(JsonObject entry, String where);
    }

    public static boolean known(String id) { return FACTORIES.containsKey(id); }

    @Nullable public static BridgeAdapter open(String id, String machine) {
        Function<String, BridgeAdapter> factory = FACTORIES.get(id);
        return factory == null ? null : factory.apply(machine);
    }
}
