package mctmods.resourcedatapackloader.common.recipes.bridge;

import mctmods.resourcedatapackloader.core.integration.advancedmortars.AdvancedMortarsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.advancedrocketry.AdvancedRocketryNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.alchemistry.AlchemistryNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.appliedenergistics2.AppliedEnergisticsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.arcanearchives.ArcaneArchivesNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.armorplus.ArmorPlusNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.astralsorcery.AstralNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.avaritia.AvaritiaNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.betterwithmods.BetterWithModsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.bewitchment.BewitchmentNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.botania.BotaniaNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.calculator.CalculatorNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.chisel.ChiselNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.compactmachines.CompactMachinesNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.draconic.DraconicNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.enderio.EnderIoXmlAdapter;
import mctmods.resourcedatapackloader.core.integration.erebus.ErebusNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.essentialcraft.EssentialCraftNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.evilcraft.EvilCraftNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.extendedcrafting.ExtendedCraftingNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.extrautils2.ExtraUtilitiesNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.factorytech.FactoryTechNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.foregoing.ForegoingNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.forestry.ForestryNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.ic2.Ic2NativeAdapter;
import mctmods.resourcedatapackloader.core.integration.ic2classic.Ic2ClassicNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.inspirations.InspirationsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.integrateddynamics.IntegratedDynamicsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.lazyae2.LazyAE2NativeAdapter;
import mctmods.resourcedatapackloader.core.integration.lightningcraft.LightningCraftNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.magneticraft.MagneticraftNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.mysticalagriculture.MysticalAgricultureNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.naturesaura.NaturesAuraNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.pneumaticcraft.PneumaticCraftNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.primaltech.PrimalTechNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.prodigytech.ProdigyTechNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechBloomAnvil;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechChoppingSawmill;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.pyrotech.PyrotechSawmillTiers;
import mctmods.resourcedatapackloader.core.integration.quarryplus.QuarryPlusNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.randomthings.RandomThingsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.roots.RootsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.rustic.RusticNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.silentgems.SilentGemsNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.tcomplement.TComplementNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.techreborn.TechRebornNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.thaumcraft.ThaumcraftNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.theaurorian.TheAurorianNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.thermal.ThermalNativeAdapter;
import mctmods.resourcedatapackloader.core.integration.woot.WootNativeAdapter;

import com.google.gson.JsonObject;
import java.util.Collections;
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
    private static final String FORESTRY_NATIVE = "forestry_native";
    private static final String AE2_NATIVE = "appliedenergistics2_native";
    private static final String ARCANEARCHIVES_NATIVE = "arcanearchives_native";
    private static final String EXU2_NATIVE = "extrautils2_native";
    private static final String IC2_NATIVE = "ic2_native";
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
    private static final String BEWITCHMENT_NATIVE = "bewitchment_native";
    private static final String CALCULATOR_NATIVE = "calculator_native";
    private static final String COMPACTMACHINES_NATIVE = "compactmachines_native";
    private static final String EREBUS_NATIVE = "erebus_native";
    private static final String ESSENTIALCRAFT_NATIVE = "essentialcraft_native";
    private static final String EVILCRAFT_NATIVE = "evilcraft_native";
    private static final String FACTORYTECH_NATIVE = "factorytech_native";
    private static final String INSPIRATIONS_NATIVE = "inspirations_native";
    private static final String INTEGRATEDDYNAMICS_NATIVE = "integrateddynamics_native";
    private static final String LAZYAE2_NATIVE = "lazyae2_native";
    private static final String LIGHTNINGCRAFT_NATIVE = "lightningcraft_native";
    private static final String MAGNETICRAFT_NATIVE = "magneticraft_native";
    private static final String MYSTICALAGRICULTURE_NATIVE = "mysticalagriculture_native";
    private static final String NATURESAURA_NATIVE = "naturesaura_native";
    private static final String PNEUMATICCRAFT_NATIVE = "pneumaticcraft_native";
    private static final String PRIMALTECH_NATIVE = "primaltech_native";
    private static final String PRODIGYTECH_NATIVE = "prodigytech_native";
    private static final String RANDOMTHINGS_NATIVE = "randomthings_native";
    private static final String ROOTS_NATIVE = "roots_native";
    private static final String RUSTIC_NATIVE = "rustic_native";
    private static final String SILENTGEMS_NATIVE = "silentgems_native";
    private static final String TCOMPLEMENT_NATIVE = "tcomplement_native";
    private static final String TECHREBORN_NATIVE = "techreborn_native";
    private static final String THAUMCRAFT_NATIVE = "thaumcraft_native";
    private static final String THEAURORIAN_NATIVE = "theaurorian_native";
    private static final String WOOT_NATIVE = "woot_native";
    private static final Map<String, Function<String, BridgeAdapter>> FACTORIES = new HashMap<>();

    static {
        if (Loader.isModLoaded("enderio")) { FACTORIES.put(ENDERIO_XML, EnderIoXmlAdapter::open); }
        if (Loader.isModLoaded("thermalexpansion")) { FACTORIES.put(THERMAL_NATIVE, ThermalNativeAdapter::open); }
        if (Loader.isModLoaded("chisel")) { FACTORIES.put(CHISEL_NATIVE, ChiselNativeAdapter::open); }
        if (Loader.isModLoaded("draconicevolution")) { FACTORIES.put(DRACONIC_NATIVE, DraconicNativeAdapter::open); }
        if (Loader.isModLoaded("industrialforegoing")) { FACTORIES.put(FOREGOING_NATIVE, ForegoingNativeAdapter::open); }
        if (Loader.isModLoaded("forestry")) { FACTORIES.put(FORESTRY_NATIVE, ForestryNativeAdapter::open); }
        if (Loader.isModLoaded("appliedenergistics2")) { FACTORIES.put(AE2_NATIVE, AppliedEnergisticsNativeAdapter::open); }
        if (Loader.isModLoaded("arcanearchives")) { FACTORIES.put(ARCANEARCHIVES_NATIVE, ArcaneArchivesNativeAdapter::open); }
        if (Loader.isModLoaded("extrautils2")) { FACTORIES.put(EXU2_NATIVE, ExtraUtilitiesNativeAdapter::open); }
        if (Loader.isModLoaded("ic2") && Ic2NativeAdapter.present()) { FACTORIES.put(IC2_NATIVE, Ic2NativeAdapter::open); }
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
        if (Loader.isModLoaded("bewitchment")) { FACTORIES.put(BEWITCHMENT_NATIVE, BewitchmentNativeAdapter::open); }
        if (Loader.isModLoaded("calculator")) { FACTORIES.put(CALCULATOR_NATIVE, CalculatorNativeAdapter::open); }
        if (Loader.isModLoaded("compactmachines3")) { FACTORIES.put(COMPACTMACHINES_NATIVE, CompactMachinesNativeAdapter::open); }
        if (Loader.isModLoaded("erebus")) { FACTORIES.put(EREBUS_NATIVE, ErebusNativeAdapter::open); }
        if (Loader.isModLoaded("essentialcraft")) { FACTORIES.put(ESSENTIALCRAFT_NATIVE, EssentialCraftNativeAdapter::open); }
        if (Loader.isModLoaded("evilcraft")) { FACTORIES.put(EVILCRAFT_NATIVE, EvilCraftNativeAdapter::open); }
        if (Loader.isModLoaded("factorytech")) { FACTORIES.put(FACTORYTECH_NATIVE, FactoryTechNativeAdapter::open); }
        if (Loader.isModLoaded("inspirations")) { FACTORIES.put(INSPIRATIONS_NATIVE, InspirationsNativeAdapter::open); }
        if (Loader.isModLoaded("integrateddynamics")) { FACTORIES.put(INTEGRATEDDYNAMICS_NATIVE, IntegratedDynamicsNativeAdapter::open); }
        if (Loader.isModLoaded("threng")) { FACTORIES.put(LAZYAE2_NATIVE, LazyAE2NativeAdapter::open); }
        if (Loader.isModLoaded("lightningcraft")) { FACTORIES.put(LIGHTNINGCRAFT_NATIVE, LightningCraftNativeAdapter::open); }
        if (Loader.isModLoaded("magneticraft")) { FACTORIES.put(MAGNETICRAFT_NATIVE, MagneticraftNativeAdapter::open); }
        if (Loader.isModLoaded("mysticalagriculture")) { FACTORIES.put(MYSTICALAGRICULTURE_NATIVE, MysticalAgricultureNativeAdapter::open); }
        if (Loader.isModLoaded("naturesaura")) { FACTORIES.put(NATURESAURA_NATIVE, NaturesAuraNativeAdapter::open); }
        if (Loader.isModLoaded("pneumaticcraft")) { FACTORIES.put(PNEUMATICCRAFT_NATIVE, PneumaticCraftNativeAdapter::open); }
        if (Loader.isModLoaded("primal_tech")) { FACTORIES.put(PRIMALTECH_NATIVE, PrimalTechNativeAdapter::open); }
        if (Loader.isModLoaded("prodigytech")) { FACTORIES.put(PRODIGYTECH_NATIVE, ProdigyTechNativeAdapter::open); }
        if (Loader.isModLoaded("randomthings")) { FACTORIES.put(RANDOMTHINGS_NATIVE, RandomThingsNativeAdapter::open); }
        if (Loader.isModLoaded("roots")) { FACTORIES.put(ROOTS_NATIVE, RootsNativeAdapter::open); }
        if (Loader.isModLoaded("rustic")) { FACTORIES.put(RUSTIC_NATIVE, RusticNativeAdapter::open); }
        if (Loader.isModLoaded("silentgems")) { FACTORIES.put(SILENTGEMS_NATIVE, SilentGemsNativeAdapter::open); }
        if (Loader.isModLoaded("tcomplement")) { FACTORIES.put(TCOMPLEMENT_NATIVE, TComplementNativeAdapter::open); }
        if (Loader.isModLoaded("techreborn")) { FACTORIES.put(TECHREBORN_NATIVE, TechRebornNativeAdapter::open); }
        if (Loader.isModLoaded("thaumcraft")) { FACTORIES.put(THAUMCRAFT_NATIVE, ThaumcraftNativeAdapter::open); }
        if (Loader.isModLoaded("theaurorian")) { FACTORIES.put(THEAURORIAN_NATIVE, TheAurorianNativeAdapter::open); }
        if (Loader.isModLoaded("woot")) { FACTORIES.put(WOOT_NATIVE, WootNativeAdapter::open); }
        if (Loader.isModLoaded("pyrotech")) {
            FACTORIES.put(PYROTECH_NATIVE, PyrotechNativeAdapter::open);
            BridgeInherit.registerNative(PyrotechChoppingSawmill.NAME, new PyrotechChoppingSawmill());
            BridgeInherit.registerNative(PyrotechBloomAnvil.NAME, new PyrotechBloomAnvil());
            BridgeInherit.registerNative(PyrotechSawmillTiers.STONE, PyrotechSawmillTiers.stone());
            BridgeInherit.registerNative(PyrotechSawmillTiers.BRICK, PyrotechSawmillTiers.brick());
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

        default List<String> removeKeys() { return Collections.emptyList(); }

        default boolean removeMatches(Object entry, JsonObject remove) { return true; }
    }

    public static boolean known(String id) { return FACTORIES.containsKey(id); }

    @Nullable public static BridgeAdapter open(String id, String machine) {
        Function<String, BridgeAdapter> factory = FACTORIES.get(id);
        return factory == null ? null : factory.apply(machine);
    }
}
