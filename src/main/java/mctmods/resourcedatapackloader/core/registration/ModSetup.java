package mctmods.resourcedatapackloader.core.registration;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.ClientProxy;
import mctmods.resourcedatapackloader.common.affixes.ContentAffixes;
import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.anvils.ContentAnvils;
import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.blocks.ContentSpawners;
import mctmods.resourcedatapackloader.common.blocks.ContentColumns;
import mctmods.resourcedatapackloader.common.blocks.ContentDispenseBehaviors;
import mctmods.resourcedatapackloader.common.blocks.ContentGrassSeeds;
import mctmods.resourcedatapackloader.common.blocks.ContentPairedDoors;
import mctmods.resourcedatapackloader.common.blocks.ContentVeins;
import mctmods.resourcedatapackloader.common.blocks.ExplosionConversions;
import mctmods.resourcedatapackloader.common.blocks.PistonConversions;
import mctmods.resourcedatapackloader.common.blocks.compress.ContentCompressables;
import mctmods.resourcedatapackloader.common.blocks.bell.ContentBellBlock;
import mctmods.resourcedatapackloader.common.blocks.plant.ContentBoneMealFlowers;
import mctmods.resourcedatapackloader.common.blocks.bell.logic.TileEntityPackBell;
import mctmods.resourcedatapackloader.common.blocks.container.logic.TileEntityPackContainer;
import mctmods.resourcedatapackloader.common.blocks.fluid.FluidReactionQueue;
import mctmods.resourcedatapackloader.common.blocks.fluid.VanillaFluidRules;
import mctmods.resourcedatapackloader.common.blocks.portal.logic.TileEntityPortway;
import mctmods.resourcedatapackloader.common.board.ContentBoards;
import mctmods.resourcedatapackloader.common.board.ContentDice;
import mctmods.resourcedatapackloader.common.cards.CardEvents;
import mctmods.resourcedatapackloader.common.cards.CardRules;
import mctmods.resourcedatapackloader.common.cards.CardScan;
import mctmods.resourcedatapackloader.common.carry.ContentCarry;
import mctmods.resourcedatapackloader.common.command.ServerCommands;
import mctmods.resourcedatapackloader.common.command.custom.CommandGuards;
import mctmods.resourcedatapackloader.common.containers.ContainerWashing;
import mctmods.resourcedatapackloader.common.containers.ContentStorageSwap;
import mctmods.resourcedatapackloader.common.dialogs.ContentDialogs;
import mctmods.resourcedatapackloader.common.dialogs.DialogEvents;
import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.dimension.ContentWorldTemplates;
import mctmods.resourcedatapackloader.common.enchantments.ContentEnchanting;
import mctmods.resourcedatapackloader.common.enchantments.TableLapis;
import mctmods.resourcedatapackloader.common.entities.ContentBreeding;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.ContentEntityOverrides;
import mctmods.resourcedatapackloader.common.entities.ContentEntityTypes;
import mctmods.resourcedatapackloader.common.entities.EntityStorage;
import mctmods.resourcedatapackloader.common.entities.HurtRules;
import mctmods.resourcedatapackloader.common.entities.ProjectileLaunchers;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityTicks;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentBlink;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentMobExperience;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentRanks;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentThreat;
import mctmods.resourcedatapackloader.common.entities.behavior.RankSteal;
import mctmods.resourcedatapackloader.common.entities.orders.ContentOrders;
import mctmods.resourcedatapackloader.common.entities.spawning.SpawnLocks;
import mctmods.resourcedatapackloader.common.entities.spawning.SpawnSwaps;
import mctmods.resourcedatapackloader.common.environment.ContentCelestial;
import mctmods.resourcedatapackloader.common.environment.ContentDarkDamage;
import mctmods.resourcedatapackloader.common.environment.ContentPhysics;
import mctmods.resourcedatapackloader.common.environment.ContentSkyEvents;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.blocks.BlockContactEvents;
import mctmods.resourcedatapackloader.common.blocks.BlockMovement;
import mctmods.resourcedatapackloader.common.blocks.shield.ShieldEvents;
import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndexes;
import mctmods.resourcedatapackloader.common.respawn.RespawnEvents;
import mctmods.resourcedatapackloader.common.environment.ContentSeasonSnow;
import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.common.exposures.ContentExposures;
import mctmods.resourcedatapackloader.common.fireworks.FireworkDispensing;
import mctmods.resourcedatapackloader.common.fuels.ContentFuels;
import mctmods.resourcedatapackloader.common.functions.FunctionOverrides;
import mctmods.resourcedatapackloader.common.gates.ContentGates;
import mctmods.resourcedatapackloader.common.gates.GateEvents;
import mctmods.resourcedatapackloader.common.gates.GateLoot;
import mctmods.resourcedatapackloader.common.gates.GateSync;
import mctmods.resourcedatapackloader.common.stages.StageSync;
import mctmods.resourcedatapackloader.common.syncdata.SyncData;
import mctmods.resourcedatapackloader.common.syncdata.SyncDataEvents;
import mctmods.resourcedatapackloader.common.gates.VanillaPortalLink;
import mctmods.resourcedatapackloader.common.gui.PackGuiHandler;
import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.common.hardness.ContentHarvests;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.intro.ContentWorldIntro;
import mctmods.resourcedatapackloader.common.itemlocks.ContentItemLocks;
import mctmods.resourcedatapackloader.common.itemlocks.ItemLockSync;
import mctmods.resourcedatapackloader.common.items.ContentWeapons;
import mctmods.resourcedatapackloader.common.items.ContentWorn;
import mctmods.resourcedatapackloader.common.items.ItemModifiers;
import mctmods.resourcedatapackloader.common.items.ItemTraits;
import mctmods.resourcedatapackloader.common.items.ItemWorldConversions;
import mctmods.resourcedatapackloader.common.leafdecay.ContentLeafDecay;
import mctmods.resourcedatapackloader.common.leafdecay.LeafDecays;
import mctmods.resourcedatapackloader.common.locate.ContentProspect;
import mctmods.resourcedatapackloader.common.locate.ContentStructureSearch;
import mctmods.resourcedatapackloader.common.loot.BlockDrops;
import mctmods.resourcedatapackloader.common.loot.KilledName;
import mctmods.resourcedatapackloader.common.loot.LootInjections;
import mctmods.resourcedatapackloader.common.loot.LootRemovals;
import mctmods.resourcedatapackloader.common.loot.LootTableNames;
import mctmods.resourcedatapackloader.common.loot.MobDrops;
import mctmods.resourcedatapackloader.common.loot.PlayerLoot;
import mctmods.resourcedatapackloader.common.loot.StandingCondition;
import mctmods.resourcedatapackloader.common.loot.ScriptCondition;
import mctmods.resourcedatapackloader.common.loot.ScriptFunction;
import mctmods.resourcedatapackloader.common.loot.WhereCondition;
import mctmods.resourcedatapackloader.common.loot.compat.LootCompat;
import mctmods.resourcedatapackloader.common.soulbound.SoulboundDeath;
import mctmods.resourcedatapackloader.common.ownership.ContentOwnership;
import mctmods.resourcedatapackloader.common.ownership.DissolvePass;
import mctmods.resourcedatapackloader.common.ownership.OwnedBlocksProvider;
import mctmods.resourcedatapackloader.common.ownership.OwnershipSettings;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimMessages;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimProtection;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimTools;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimWorldProtection;
import mctmods.resourcedatapackloader.common.ownership.claims.ContentClaims;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimSettings;
import mctmods.resourcedatapackloader.common.pack.definitions.LangGates;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.ContentServer;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.loading.RestartWatch;
import mctmods.resourcedatapackloader.common.portals.ContentPortalFrames;
import mctmods.resourcedatapackloader.common.portals.ContentPortals;
import mctmods.resourcedatapackloader.common.potions.BrewingRecipes;
import mctmods.resourcedatapackloader.common.potions.ContentPotions;
import mctmods.resourcedatapackloader.common.potions.PotionBehaviors;
import mctmods.resourcedatapackloader.common.pregen.ContentChunkSaves;
import mctmods.resourcedatapackloader.common.pregen.ContentChunkWatch;
import mctmods.resourcedatapackloader.common.pregen.ContentPristine;
import mctmods.resourcedatapackloader.common.raids.ContentRaids;
import mctmods.resourcedatapackloader.common.raids.base.BaseSignals;
import mctmods.resourcedatapackloader.common.recipes.CraftRules;
import mctmods.resourcedatapackloader.common.recipes.FurnaceBlocking;
import mctmods.resourcedatapackloader.common.recipes.FurnaceRecipes;
import mctmods.resourcedatapackloader.common.recipes.FurnaceSwaps;
import mctmods.resourcedatapackloader.common.recipes.RecipeDisabled;
import mctmods.resourcedatapackloader.common.recipes.RecipeLate;
import mctmods.resourcedatapackloader.common.recipes.RecipeLocks;
import mctmods.resourcedatapackloader.common.recipes.RecipeRemovals;
import mctmods.resourcedatapackloader.common.recipes.RecipeSwaps;
import mctmods.resourcedatapackloader.common.recipes.bridge.RecipeBridges;
import mctmods.resourcedatapackloader.common.rubic.Rubic;
import mctmods.resourcedatapackloader.common.rubic.server.chunkio.CubicChunksWorld;
import mctmods.resourcedatapackloader.common.rules.ContentGameRules;
import mctmods.resourcedatapackloader.common.rules.ContentGrowSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentGrowWater;
import mctmods.resourcedatapackloader.common.rules.ContentLootSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentMobSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentSneakGrow;
import mctmods.resourcedatapackloader.common.rules.ContentSpawnChunks;
import mctmods.resourcedatapackloader.common.rules.ContentSpawnSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentSpawning;
import mctmods.resourcedatapackloader.common.rules.ContentTradeSwitch;
import mctmods.resourcedatapackloader.common.command.custom.PackCommands;
import mctmods.resourcedatapackloader.common.schedules.PackSchedules;
import mctmods.resourcedatapackloader.common.scoring.ContentScoring;
import mctmods.resourcedatapackloader.common.scoring.ContentTeams;
import mctmods.resourcedatapackloader.common.scoring.ScoringState;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptData;
import mctmods.resourcedatapackloader.common.scripts.ScriptHooks;
import mctmods.resourcedatapackloader.common.scripts.ScriptInputEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptModEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptPlayerEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptRegistries;
import mctmods.resourcedatapackloader.common.scripts.ScriptScheduler;
import mctmods.resourcedatapackloader.common.scripts.ScriptEntityEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;
import mctmods.resourcedatapackloader.common.sleeping.ContentSleep;
import mctmods.resourcedatapackloader.common.sleeping.ContentSleepingBags;
import mctmods.resourcedatapackloader.common.trades.ContentTradeGate;
import mctmods.resourcedatapackloader.common.trades.ContentVillagers;
import mctmods.resourcedatapackloader.common.util.ContentDisabled;
import mctmods.resourcedatapackloader.common.util.ContentDisabledEvents;
import mctmods.resourcedatapackloader.common.util.ContentOreDict;
import mctmods.resourcedatapackloader.common.util.PackErrors;
import mctmods.resourcedatapackloader.common.util.messages.Toasts;
import mctmods.resourcedatapackloader.common.villages.ContentPierCargo;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.common.weights.PlayerWeights;
import mctmods.resourcedatapackloader.common.weights.WeightEnforce;
import mctmods.resourcedatapackloader.common.weights.WeightSync;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeClock;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeEvents;
import mctmods.resourcedatapackloader.common.worldgen.feature.tree.ContentTreeStore;
import mctmods.resourcedatapackloader.common.zones.ZoneDamage;
import mctmods.resourcedatapackloader.common.zones.ZoneFly;
import mctmods.resourcedatapackloader.common.zones.ZoneGuard;
import mctmods.resourcedatapackloader.common.zones.ZoneRules;
import mctmods.resourcedatapackloader.common.zones.ZoneScreens;
import mctmods.resourcedatapackloader.common.zones.ZoneTools;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.integration.blastplaster.ContentBlastPlaster;
import mctmods.resourcedatapackloader.core.integration.forgemultipartcbe.CbmpRubicParts;
import mctmods.resourcedatapackloader.core.integration.ftblib.ContentFtbLib;
import mctmods.resourcedatapackloader.core.integration.ftbutilities.ContentFtbUtilities;
import mctmods.resourcedatapackloader.core.integration.gamestages.ContentGameStages;
import mctmods.resourcedatapackloader.core.integration.mekanism.ContentInfusionTypes;
import mctmods.resourcedatapackloader.core.integration.streams.StreamsRubicValleys;
import mctmods.resourcedatapackloader.core.integration.tconstruct.ContentTinkerMaterials;
import mctmods.resourcedatapackloader.core.integration.top.ClaimProbeTop;
import mctmods.resourcedatapackloader.core.integration.thuttech.ThutRubicLifts;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.SideUtils;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ModSetup {
    private static final Set<Class<?>> REGISTERED = new HashSet<>();
    private static final List<Late> LATE = new ArrayList<>();

    public static void buckets() {
        Generators.registry();
        try {
            if (ContentRegistry.wantsBuckets()) { FluidRegistry.enableUniversalBucket(); }
        }
        catch (RuntimeException ex) {
            ContentLog.LOGGER.error("Could not work out whether any pack wants a bucket, so the universal bucket stays off. Fluids and their blocks still load", ex);
        }
    }

    public static void preInit() {
        ContentWorldTemplates.load();
        Rubic.preInit();
        if (Loader.isModLoaded("theoneprobe")) { ClaimProbeTop.register(); }
    }

    public static void init() {
        Rubic.init();
        if (Loader.isModLoaded("tconstruct")) { ContentTinkerMaterials.register(); }
        if (Loader.isModLoaded("mekanism")) { ContentInfusionTypes.register(); }
        FireworkDispensing.register();
        MinecraftForge.EVENT_BUS.register(RegistryRemaps.class);
        MinecraftForge.EVENT_BUS.register(PackEntityMappings.class);
        MinecraftForge.EVENT_BUS.register(LootInjections.class);
        MinecraftForge.EVENT_BUS.register(LootRemovals.class);
        MinecraftForge.EVENT_BUS.register(BlockDrops.class);
        MinecraftForge.EVENT_BUS.register(ContentHarvests.class);
        MinecraftForge.EVENT_BUS.register(ContentVeins.class);
        MinecraftForge.EVENT_BUS.register(ContentColumns.class);
        MinecraftForge.EVENT_BUS.register(ContentGrassSeeds.class);
        ContentGrassSeeds.load();
        MinecraftForge.EVENT_BUS.register(ContentDispenseBehaviors.class);
        ContentDispenseBehaviors.load();
        MinecraftForge.EVENT_BUS.register(ItemWorldConversions.class);
        ItemWorldConversions.load();
        PistonConversions.load();
        MinecraftForge.EVENT_BUS.register(ExplosionConversions.class);
        ExplosionConversions.load();
        MinecraftForge.EVENT_BUS.register(ContentPairedDoors.class);
        registerWhen(ContentLeafDecay::load, LeafDecays.class);
        MinecraftForge.EVENT_BUS.register(ContainerWashing.class);
        MinecraftForge.EVENT_BUS.register(ContentTreeStore.class);
        MinecraftForge.EVENT_BUS.register(ContentTreeClock.class);
        MinecraftForge.EVENT_BUS.register(ContentTreeEvents.class);
        MinecraftForge.TERRAIN_GEN_BUS.register(ContentTreeEvents.class);
        MinecraftForge.EVENT_BUS.register(ContentBoneMealFlowers.class);
        MinecraftForge.EVENT_BUS.register(ContentCarry.class);
        MinecraftForge.EVENT_BUS.register(PlayerWeights.class);
        MinecraftForge.EVENT_BUS.register(WeightEnforce.class);
        MinecraftForge.EVENT_BUS.register(WeightSync.class);
        MinecraftForge.EVENT_BUS.register(ContentStorageSwap.class);
        MinecraftForge.EVENT_BUS.register(PlayerLoot.class);
        MinecraftForge.EVENT_BUS.register(LootTableNames.class);
        MinecraftForge.EVENT_BUS.register(SoulboundDeath.class);
        MinecraftForge.EVENT_BUS.register(PotionBehaviors.class);
        MinecraftForge.EVENT_BUS.register(BlockMovement.class);
        LootFunctionManager.registerFunction(new KilledName.Serializer());
        LootConditionManager.registerCondition(new StandingCondition.Serializer());
        LootConditionManager.registerCondition(new WhereCondition.Serializer());
        LootConditionManager.registerCondition(new ScriptCondition.Serializer());
        LootFunctionManager.registerFunction(new ScriptFunction.Serializer());
        LootCompat.register();
        LootTableList.register(ContentPierCargo.LOOT_TABLE);
        RegistryRemaps.reload();
        FurnaceRecipes.reload(false);
        registerWhen(ContentFuels::load, ContentFuels.class);
        registerWhen(ContentBreeding::load, ContentBreeding.class);
        StructureSetup.villagePieces();
        GameRegistry.registerTileEntity(TileEntityPackContainer.class, ResourceDataPackLoader.id("container"));
        GameRegistry.registerTileEntity(TileEntityPackBell.class, ResourceDataPackLoader.id("bell"));
        GameRegistry.registerTileEntity(TileEntityPortway.class, ResourceDataPackLoader.id("portway"));
        NetworkRegistry.INSTANCE.registerGuiHandler(ResourceDataPackLoader.INSTANCE, new PackGuiHandler());
        ContentPotions.registerContainers();
        BrewingRecipes.apply();
        ContentRegistry.resolveItemPotions();
        WorldgenSetup.applyPlacement();
        StructureSetup.loadMaps();
        ContentPortalFrames.load();
        ContentWorldIntro.load();
        RDPLNetwork.register();
        MinecraftForge.EVENT_BUS.register(Toasts.class);
        MinecraftForge.EVENT_BUS.register(ContentEnvironments.class);
        MinecraftForge.EVENT_BUS.register(SeasonClock.class);
        MinecraftForge.EVENT_BUS.register(ContentSeasonSnow.class);
        MinecraftForge.EVENT_BUS.register(ContentGrowSwitch.class);
        MinecraftForge.EVENT_BUS.register(ContentGrowWater.class);
        MinecraftForge.EVENT_BUS.register(ContentSneakGrow.class);
        MinecraftForge.EVENT_BUS.register(ContentRuleSwitch.class);
        MinecraftForge.EVENT_BUS.register(ContentMobSwitch.class);
        MinecraftForge.EVENT_BUS.register(ContentTradeSwitch.class);
        MinecraftForge.EVENT_BUS.register(AnvilCosts.class);
        MinecraftForge.EVENT_BUS.register(ContentIntroPlay.class);
        WorldgenSetup.applyBiomeControl();
        ContentSetup.applyFire();
        WorldgenSetup.terrainListeners();
        StructureSetup.terrainListeners();
        ContentSpawning.applyCaps();
        if (ContentSpawning.rateControlled()) {
            MinecraftForge.EVENT_BUS.register(ContentSpawning.class);
            MinecraftForge.EVENT_BUS.register(ContentThreat.class);
            MinecraftForge.EVENT_BUS.register(ContentSpawnSwitch.class);
        }
        MinecraftForge.EVENT_BUS.register(ShieldEvents.class);
        registerIf(MinecraftForge.EVENT_BUS, BlockContactEvents.enabled(), BlockContactEvents.class);
        MinecraftForge.EVENT_BUS.register(RespawnEvents.class);
        registerWhen(ContentPhysics::enabled, ContentPhysics.class);
        registerWhen(ContentDarkDamage::enabled, ContentDarkDamage.class);
        registerWhen(ContentSkyEvents::enabled, ContentSkyEvents.class);
        VanillaFluidRules.load();
        registerWhen(() -> VanillaFluidRules.wanted() || VanillaFluidRules.sourcesWanted(), VanillaFluidRules.class);
        registerWhen(FluidReactionQueue::wanted, FluidReactionQueue.class);
        WorldgenSetup.caveAmbience();
        MinecraftForge.EVENT_BUS.register(ContentProspect.class);
        WorldgenSetup.seams();
        registerWhen(ContentExposures::enabled, ContentExposures.class);
        registerWhen(ContentExposures::spreads, ContentExposures.Mobs.class);
        WorldgenSetup.biomeListeners();
        WorldgenSetup.worldTypeListeners();
        ContentDimensions.load();
        ContentGameRules.load();
        ContentTeams.load();
        ContentScoring.load();
        ContentDice.load();
        ContentBoards.load();
        registerWhen(ContentRaids::load, ContentRaids.class);
        MinecraftForge.EVENT_BUS.register(BaseSignals.class);
        registerWhen(ContentRaids::belled, ContentBellBlock.class);
        SpawnLocks.load();
        SpawnSwaps.load();
        MinecraftForge.EVENT_BUS.register(SpawnSwaps.class);
        HurtRules.load();
        MinecraftForge.EVENT_BUS.register(HurtRules.class);
        PackSchedules.load();
        MinecraftForge.EVENT_BUS.register(PackSchedules.class);
        CommandGuards.load();
        MinecraftForge.EVENT_BUS.register(CommandGuards.class);
        ScriptEvents.load();
        MinecraftForge.EVENT_BUS.register(ScriptEventHandlers.class);
        ScriptModEvents.register();
        MinecraftForge.EVENT_BUS.register(ScriptInputEvents.class);
        MinecraftForge.EVENT_BUS.register(ScriptWorldEvents.class);
        MinecraftForge.EVENT_BUS.register(ScriptEntityEvents.class);
        MinecraftForge.EVENT_BUS.register(ScriptPlayerEvents.class);
        MinecraftForge.EVENT_BUS.register(ScriptScheduler.class);
        MinecraftForge.EVENT_BUS.register(ZoneGuard.class);
        MinecraftForge.EVENT_BUS.register(ZoneFly.class);
        MinecraftForge.EVENT_BUS.register(ZoneTools.class);
        MinecraftForge.EVENT_BUS.register(ZoneDamage.class);
        MinecraftForge.EVENT_BUS.register(ZoneScreens.class);
        MobDrops.load();
        MinecraftForge.EVENT_BUS.register(MobDrops.class);
        ContentDiet.load();
        MinecraftForge.EVENT_BUS.register(ContentDiet.class);
        MinecraftForge.EVENT_BUS.register(ContentEntities.class);
        if (ContentEntities.load()) {
            MinecraftForge.EVENT_BUS.register(ContentMobExperience.class);
            MinecraftForge.EVENT_BUS.register(ContentBlink.class);
            MinecraftForge.EVENT_BUS.register(EntityStorage.class);
        }
        registerWhen(() -> ContentEntities.load() && ContentOrders.load(), ContentOrders.class);
        registerWhen(ProjectileLaunchers::any, ProjectileLaunchers.class);
        registerWhen(ContentRanks::load, ContentRanks.class);
        registerWhen(ContentRanks::stealing, RankSteal.class);
        ContentHearts.load();
        MinecraftForge.EVENT_BUS.register(ContentHearts.class);
        StructureSetup.villages();
        ContentBlastPlaster.install();
        ContentFtbLib.install();
        ContentGameStages.install();
        ContentFtbUtilities.install();
        ContentGates.load();
        registerWhen(ContentGates::enabled, GateEvents.class);
        registerWhen(ContentGates::looting, GateLoot.class);
        MinecraftForge.EVENT_BUS.register(GateSync.class);
        MinecraftForge.EVENT_BUS.register(SyncDataEvents.class);
        MinecraftForge.EVENT_BUS.register(StageSync.class);
        MinecraftForge.EVENT_BUS.register(ItemLockSync.class);
        MinecraftForge.EVENT_BUS.register(ContentSleepingBags.class);
        MinecraftForge.EVENT_BUS.register(ContentSleep.class);
        CardRules.load();
        CraftRules.checkCards();
        RecipeLocks.checkCards();
        ContentDialogs.load();
        ScriptEvents.checkRuns();
        MinecraftForge.EVENT_BUS.register(DialogEvents.class);
        MinecraftForge.EVENT_BUS.register(CardEvents.class);
        MinecraftForge.EVENT_BUS.register(CardScan.class);
        registerIf(MinecraftForge.EVENT_BUS, !Loader.isModLoaded("universaltweaks"), VanillaPortalLink.class);
        CbmpRubicParts.register();
        StreamsRubicValleys.register();
        WorldgenSetup.planets();
        ThutRubicLifts.register();
        StructureSetup.pathListeners();
        WorldgenSetup.generators();
        registerWhen(ContentAffixes::load, ContentAffixes.class);
        registerWhen(() -> ContentAnvils.load() || ContentAffixes.sockets() || ItemModifiers.repairs(), ContentAnvils.class);
        ContentEnchanting.load();
        ContentSleep.load();
        MinecraftForge.EVENT_BUS.register(TableLapis.class);
        if (ContentHardness.load()) {
            ContentHardness.resolve();
            if (ContentHardness.anySwaps()) { GameRegistry.registerWorldGenerator(new ContentHardness.Swaps(), 100); }
        }
        registerWhen(ContentHardness::load, ContentHardness.class);
        ContentOverrides.reload();
        ContentEntityOverrides.reload();
        registerIf(MinecraftForge.EVENT_BUS, ItemModifiers.repairs(), ContentAnvils.class);
        MinecraftForge.EVENT_BUS.register(ItemTraits.class);
        WorldgenSetup.replacements();
        MinecraftForge.EVENT_BUS.register(ContentChunkSaves.class);
        WorldgenSetup.pregenListeners();
        StructureSetup.cityGrid();
        ContentWorn.register();
        OwnedBlocksProvider.register();
        MinecraftForge.EVENT_BUS.register(OwnedBlocksProvider.class);
        MinecraftForge.EVENT_BUS.register(ContentOwnership.class);
        MinecraftForge.EVENT_BUS.register(ClaimProtection.class);
        MinecraftForge.EVENT_BUS.register(ClaimMessages.class);
        MinecraftForge.EVENT_BUS.register(ClaimWorldProtection.class);
        MinecraftForge.EVENT_BUS.register(ClaimTools.class);
        MinecraftForge.EVENT_BUS.register(ContentClaims.class);
        if (Config.worldgen.worldgenDebug) {
            MinecraftForge.EVENT_BUS.register(ContentEntityTicks.class);
            MinecraftForge.EVENT_BUS.register(ContentChunkWatch.class);
        }
        if (SideUtils.isClient()) {
            ClientProxy.init();
            ScriptHooks.clientThread(ClientProxy::onClientThread);
        }
    }

    public static void interModComms() {
        ContentDimensions.settle();
        ContentCelestial.register();
    }

    public static void postInit() {
        ContentEntityTypes.registerLate();
        WorldgenSetup.resolveSpawns();
    }

    public static void loadComplete() {
        ContentVillagers.applyTrades();
        registerWhen(ContentTradeGate::active, ContentTradeGate.class);
        ContentOreDict.copyMatching();
        if (SideUtils.isClient()) { Generators.assets(); }
        if (!SideUtils.isClient()) { Generators.validateAssets(); }
        ContentItemLocks.load();
        RecipeSwaps.apply();
        RecipeBridges.load();
        RecipeBridges.apply();
        RecipeRemovals.applyLate();
        RecipeLate.apply();
        RecipeDisabled.apply();
        if (ContentDisabled.any()) { GameRegistry.registerWorldGenerator(new ContentDisabledEvents.Populated(), 100); }
        ContentHardness.reportDisabled();
        FurnaceBlocking.apply();
        FurnaceSwaps.apply();
        BrewingRecipes.swapSelected();
        ContentAnvils.swapSelected();
        ContentSpawners.apply();
        ContentPortals.bind();
        ContentCelestial.loadComplete();
        ScriptRegistries.report();
        ContentRanks.verify();
        ContentRegistry.resolveFluidReactions();
        VanillaFluidRules.resolve();
        ShieldIndexes.resolve();
        ZoneRules.load();
        if (Loader.isModLoaded("tconstruct")) { ContentTinkerMaterials.applyLate(); }
    }

    public static void beforeServerStart(MinecraftServer server) {
        ContentPristine.beforeWorldsLoad(server);
        loadPackContent();
        ContentServer.dedicatedStarting(server);
        CubicChunksWorld.offer(server);
    }

    private static void loadPackContent() {
        Path root = PackManager.get().getRoot();
        if (root == null) { return; }
        PackErrors.install();
        PackManager.get().scan(root);
        RestartWatch.snapshot();
        PackManager.get().report();
        LangGates.logActive();
        RegistryRemaps.reload();
        FurnaceRecipes.reload(false);
        FurnaceBlocking.apply();
        FurnaceSwaps.apply();
        RecipeDisabled.furnace();
        BrewingRecipes.reload();
        ContentOverrides.reload();
        ContentEntityOverrides.reload();
        OwnershipSettings.reload();
        ClaimSettings.reload();
        ContentWeights.load();
        ContentItemLocks.load();
        WorldgenSetup.reloadReplacements();
        WorldgenSetup.reloadVeins();
        StructureSetup.reloadPlacement();
        ContentEntityTicks.reload();
        StructureSetup.reloadVillages();
        ContentChunkSaves.reload();
        ContentSpawnChunks.reload();
        if (SideUtils.isClient()) { ClientProxy.reload(); }
        CardRules.load();
        ContentDialogs.load();
        CommandGuards.load();
        ContentHearts.load();
        StructureSetup.villages();
    }

    public static void serverCommands(FMLServerStartingEvent event) {
        event.registerServerCommand(new ServerCommands());
        PackCommands.register(event);
        ContentFtbLib.serverStarting();
        ClaimSettings.announceForeign();
    }

    public static void onServerStarted() {
        MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        ScriptData.preload();
        PackSchedules.restart();
        ContentCelestial.serverStarted();
        ContentBoards.rebuild(server);
        ContentEnvironments.serverStarted(server);
        ContentMobSwitch.serverStarted(server);
        ContentLootSwitch.serverStarted(server);
        ContentTradeSwitch.serverStarted();
        ContentItemLocks.report(server);
        RecipeLocks.report(server);
        ContentWeights.report(server);
        FunctionOverrides.serverStarted(server);
        ScriptWorldEvents.serverStarted(server);
        ScriptHooks.started();
    }

    public static void onServerStopping() {
        ScriptWorldEvents.serverStopping(FMLCommonHandler.instance().getMinecraftServerInstance());
        WorldgenSetup.serverStopping();
    }

    public static void onIdMapping() { ContentCompressables.mapOrphanMetas(); }

    public static void onServerStopped() {
        ScriptHooks.stopped();
        ContentStructureSearch.forget();
        ContentWeapons.clear();
        ContentEnvironments.serverStopped();
        ContentSpawnSwitch.serverStopped();
        ContentGrowSwitch.serverStopped();
        ContentSneakGrow.forget();
        ContentMobSwitch.serverStopped();
        ContentTradeSwitch.serverStopped();
        FunctionOverrides.serverStopped();
        GateEvents.serverStopped();
        SyncData.stopped();
        DissolvePass.clear();
        ScoringState.stopped();
        if (SideUtils.isClient()) { return; }
        PackManager.get().close();
    }

    static void registerIf(EventBus bus, boolean when, Class<?> listener) {
        if (when && REGISTERED.add(listener)) { bus.register(listener); }
    }

    static void registerWhen(BooleanSupplier when, Class<?> listener) {
        LATE.add(new Late(when, listener));
        registerIf(MinecraftForge.EVENT_BUS, when.getAsBoolean(), listener);
    }

    public static void registerLate() {
        for (Late late : LATE) { registerIf(MinecraftForge.EVENT_BUS, late.when.getAsBoolean(), late.listener); }
    }

    private static final class Late {
        private final BooleanSupplier when;
        private final Class<?> listener;

        private Late(BooleanSupplier when, Class<?> listener) {
            this.when = when;
            this.listener = listener;
        }
    }
}
