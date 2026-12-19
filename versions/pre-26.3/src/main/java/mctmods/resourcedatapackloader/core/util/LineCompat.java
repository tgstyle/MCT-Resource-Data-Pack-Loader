package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.blocks.compress.CompressedFuel;
import mctmods.resourcedatapackloader.common.fuels.ContentFuels;
import mctmods.resourcedatapackloader.common.pack.io.GeneratedResources;
import mctmods.resourcedatapackloader.common.pack.loading.WorldgenFiles;
import mctmods.resourcedatapackloader.common.potions.BrewingTable;
import mctmods.resourcedatapackloader.common.potions.ContentPotions;
import mctmods.resourcedatapackloader.common.util.loot.LootOps;
import mctmods.resourcedatapackloader.common.util.worldgen.LegacyTerrainShape;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentCraters;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.Products;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.SectionPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.VanillaPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.ProblemReporter;
import net.minecraft.util.RandomSource;
import net.minecraft.util.context.ContextKey;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.NaturalSpawner;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeManager;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.VegetationBlock;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.FlatLevelSource;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.Noises;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.IConfigSpec;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.extensions.IBlockExtension;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.MobSpawnSettingsBuilder;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;
import net.neoforged.neoforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

public final class LineCompat {
    public static final PushReaction PUSH_NORMAL = PushReaction.NORMAL;
    public static final PushReaction PUSH_DESTROY = PushReaction.DESTROY;
    public static final PushReaction PUSH_BLOCK = PushReaction.BLOCK;
    public static final String FEATURES = "worldgen/configured_feature";
    public static final String DENSITY_GRADIENT = "minecraft:y_clamped_gradient";
    public static final String GRADIENT_FROM = "from_y";
    public static final String GRADIENT_TO = "to_y";
    public static final String DENSITY_INPUT = "argument";

    private LineCompat() {}

    public static boolean bonemeal(ServerLevel level, BlockPos pos, BlockState state) {
        if (!(state.getBlock() instanceof BonemealableBlock block) || !block.isValidBonemealTarget(level, pos, state) || !block.isBonemealSuccess(level, level.getRandom(), pos, state)) { return false; }
        performBonemeal(block, level, level.getRandom(), pos, state);
        return true;
    }

    public static void performBonemeal(BonemealableBlock block, ServerLevel level, RandomSource random, BlockPos pos, BlockState state) { block.performBonemeal(level, random, pos, state); }

    public static JsonObject densityPair(String type, JsonElement first, JsonElement second) {
        JsonObject out = new JsonObject();
        out.addProperty("type", type);
        out.add("argument1", first);
        out.add("argument2", second);
        return out;
    }

    public static JsonObject densityOf(String type, JsonElement input) {
        JsonObject out = new JsonObject();
        out.addProperty("type", type);
        out.add(DENSITY_INPUT, input);
        return out;
    }

    public static String densitySeed(Identifier id) {
        JsonObject noise = new JsonObject();
        noise.addProperty("firstOctave", 1 - LegacyTerrainShape.DEPTH_OCTAVES);
        JsonArray amplitudes = new JsonArray();
        for (int octave = 0; octave < LegacyTerrainShape.DEPTH_OCTAVES; octave++) { amplitudes.add(1.0D); }
        noise.add("amplitudes", amplitudes);
        GeneratedResources.put(PackType.SERVER_DATA, id.getNamespace(), WorldgenFiles.file("worldgen/noise", id.getPath()), noise.toString());
        return id.toString();
    }

    public static JsonObject densityInterpolated(JsonElement input) { return densityOf("minecraft:interpolated", input); }

    public static Stream<ItemStack> bundled(BundleContents bundle) { return bundle.itemCopyStream(); }

    public static void skyPlace(WorldGenLevel level, ChunkGenerator generator, RandomSource random, PlacedFeature placed, BlockPos origin) {
        PlacementContext context = new PlacementContext(level, generator, Optional.of(placed));
        Stream<BlockPos> spots = Stream.of(origin);
        for (PlacementModifier modifier : placed.placement()) { spots = spots.flatMap(spot -> modifier.getPositions(context, random, spot)); }
        ConfiguredFeature<?, ?> feature = placed.feature().value();
        int bottom = origin.getY();
        spots.filter(spot -> spot.getY() > bottom && spot.getY() <= bottom + SectionPos.SECTION_SIZE).forEach(spot -> feature.place(level, generator, random, spot));
    }

    public static void herds(WorldGenLevel level, Holder<Biome> biome, @SuppressWarnings("unused") BlockPos at, ChunkPos chunk, RandomSource random) { NaturalSpawner.spawnMobsForChunkGeneration(level, biome, chunk, random); }

    public static void registerConfig(ModContainer container, IConfigSpec spec) { container.registerConfig(ModConfig.Type.COMMON, spec); }

    public static void recipeRegistries(@SuppressWarnings("unused") AddServerReloadListenersEvent event) {}

    public static void rebuildBrewing() { BrewingTable.rebuild(); }

    public static void listen(@SuppressWarnings("unused") IEventBus modBus) {
        NeoForge.EVENT_BUS.addListener(RegisterBrewingRecipesEvent.class, event -> {
            ContentPotions.registerContainers(event.getBuilder()::addContainer);
            BrewingTable.apply(event.getBuilder());
        });
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, FurnaceFuelBurnTimeEvent.class, LineCompat::burnTime);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, FurnaceFuelBurnTimeEvent.class, LineCompat::compressedBurnTime);
        NeoForge.EVENT_BUS.addListener(ServerStartedEvent.class, _ -> ContentFuels.load());
    }

    private static void burnTime(FurnaceFuelBurnTimeEvent event) {
        ItemStack fuel = event.getItemStack();
        if (fuel.isEmpty()) { return; }
        int time = ContentFuels.burnTime(fuel.getItem(), fuel::is);
        if (time > 0) { event.setBurnTime(time); }
    }

    private static void compressedBurnTime(FurnaceFuelBurnTimeEvent event) {
        int time = CompressedFuel.burnTime(event.getItemStack(), base -> base.getBurnTime(event.getRecipeType(), event.getFuelValues()));
        if (time >= 0) { event.setBurnTime(time); }
    }

    @Nullable public static <T> T param(LootContext context, ContextKey<T> key) { return context.getOptionalParameter(key); }

    public static RegistryOps<JsonElement> lootOps(LootTableLoadEvent event) { return RegistryOps.create(JsonOps.INSTANCE, event.getRegistries()); }

    public static RegistryOps<JsonElement> lootEncodeOps(LootTableLoadEvent event) { return RegistryOps.create(JsonOps.INSTANCE, LootOps.direct(event.getRegistries())); }

    public static RegistryOps<JsonElement> worldgenOps() { return RegistryOps.create(JsonOps.INSTANCE, VanillaRegistries.createLookup()); }

    public static ContextMap displayContext(HolderLookup.Provider registries) { return new ContextMap.Builder().withParameter(SlotDisplayContext.REGISTRIES, registries).create(SlotDisplayContext.CONTEXT); }

    public static void swing(LivingEntity mob) { mob.swing(InteractionHand.MAIN_HAND); }

    public static void swing(LivingEntity mob, InteractionHand hand) { mob.swing(hand); }

    public static void markVelocity(Entity entity) { entity.hurtMarked = true; }

    public static boolean randomTeleport(LivingEntity mob, double x, double y, double z) { return mob.randomTeleport(x, y, z, true); }

    public static void clearDamageCooldown(LivingEntity entity) { entity.invulnerableTime = 0; }

    public static void makeInvulnerable(Entity entity) { entity.setInvulnerable(true); }

    public static void drop(Player player, ItemStack stack) { player.drop(stack, false); }

    public static String signWord(SignBlockEntity sign) { return sign.getFrontText().getMessage(0, false).getString().trim(); }

    public static void loadSignWord(SignBlockEntity sign, RegistryAccess registries, String word) {
        CompoundTag tag = new CompoundTag();
        SignText.DIRECT_CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), new SignText().setMessage(0, Component.literal(word))).result().ifPresent(text -> tag.put("front_text", text));
        sign.loadWithComponents(TagValueInput.create(ProblemReporter.DISCARDING, registries, tag));
    }

    public static void signCount(SignBlockEntity sign, int count) { sign.updateText(text -> text.setMessage(1, Component.literal(String.valueOf(count))), true); }

    @SuppressWarnings("deprecation") public static boolean passable(BlockState state) { return !state.blocksMotion(); }

    @SuppressWarnings("unused") public static void fluidTags(BlockState state, Consumer<String> tag) {}

    public static BlockBehaviour.Properties notViewBlocking(BlockBehaviour.Properties properties) { return properties.isViewBlocking((_, _, _) -> false); }

    public static Item axe(Item.Properties properties, ToolMaterial tool, float damage, float speed) { return new AxeItem(tool, damage, speed, properties); }

    public static Item shovel(Item.Properties properties, ToolMaterial tool, float damage, float speed) { return new ShovelItem(tool, damage, speed, properties); }

    public static TreeGrower treeGrower(Identifier id, Identifier tree) {
        ResourceKey<ConfiguredFeature<?, ?>> feature = ResourceKey.create(Registries.CONFIGURED_FEATURE, tree);
        return new TreeGrower(id.toString(), Optional.empty(), Optional.of(feature), Optional.empty());
    }

    public static Component title(DisplayInfo shown) { return shown.getTitle(); }

    @Nullable public static IoSupplier<InputStream> vanillaResource(VanillaPackResources vanilla, PackType type, Identifier at) { return vanilla.getResource(type, at); }

    public static Pack.ResourcesSupplier packSupplier(Function<PackLocationInfo, PackResources> open) {
        return new Pack.ResourcesSupplier() {
            @Override @Nonnull public PackResources openPrimary(@Nonnull PackLocationInfo location) { return open.apply(location); }

            @Override @Nonnull public PackResources openFull(@Nonnull PackLocationInfo location, @Nonnull Pack.Metadata metadata) { return open.apply(location); }
        };
    }

    public static MobSpawnSettings.SpawnerData spawner(EntityType<?> type, int min, int max) { return new MobSpawnSettings.SpawnerData(type, min, max); }

    public static void addSpawn(MobSpawnSettings.Builder spawns, MobCategory category, EntityType<?> type, int weight, int min, int max) { spawns.addSpawn(category, weight, spawner(type, min, max)); }

    public static void removeSpawns(MobSpawnSettingsBuilder spawns, Predicate<EntityType<?>> doomed) {
        for (MobCategory category : spawns.getSpawnerTypes()) { spawns.getSpawner(category).removeIf(data -> doomed.test(data.value().type())); }
    }

    public static StructureTemplateManager templates(MinecraftServer server) { return server.getStructureManager(); }

    @SuppressWarnings("deprecation") public static boolean blocksMotion(BlockState state) { return state.blocksMotion(); }

    public static Structure.GenerationContext generationContext(ServerLevel level, ChunkGenerator generator, RandomState random, ChunkPos pos) {
        return new Structure.GenerationContext(level.registryAccess(), generator, generator.getBiomeSource(), random, templates(level.getServer()), level.getSeed(), pos, level, _ -> true);
    }

    public static Holder<Biome> biomeAt(Structure.GenerationContext context, int quartX, int quartY, int quartZ) { return context.biomeSource().getNoiseBiome(quartX, quartY, quartZ, context.randomState().sampler()); }

    public static StructureStart pieceAt(StructureManager structures, BlockPos at, Structure structure) { return structures.getStructureWithPieceAt(at, structure); }

    public static List<StructureStart> starts(StructureManager structures, ChunkPos chunk, Predicate<Structure> matcher) { return structures.startsForStructure(chunk, matcher); }

    public static INoiseBiomes noiseBiomes(BiomeSource source, RandomState random) {
        Climate.Sampler sampler = random.sampler();
        return (x, y, z) -> source.getNoiseBiome(x, y, z, sampler);
    }

    public static StructureStart founded(Holder<Structure> structure, ServerLevel level, ChunkGenerator generator, RandomState random, long seed, ChunkPos pos) { return structure.value().generate(structure, level.dimension(), level.registryAccess(), generator, generator.getBiomeSource(), random, templates(level.getServer()), seed, pos, 0, level, structure.value().biomes()::contains); }

    public static BiomeManager withBiomes(BiomeManager manager, INoiseBiomes biomes) { return manager.withDifferentSource(biomes::at); }

    public static IBergNoise bergNoise(RandomState random) {
        NormalNoise surface = random.getOrCreateNoise(Noises.ICEBERG_SURFACE);
        NormalNoise pillar = random.getOrCreateNoise(Noises.ICEBERG_PILLAR);
        NormalNoise roof = random.getOrCreateNoise(Noises.ICEBERG_PILLAR_ROOF);
        return new IBergNoise() {
            @Override public double rise(int x, int z) { return Math.min(Math.abs(surface.getValue(x, 0.0, z) * 8.25), pillar.getValue(x * 1.28, 0.0, z * 1.28) * 15.0); }

            @Override public double roof(int x, int z) { return Math.abs(roof.getValue(x * 1.17, 0.0, z * 1.17) * 1.5); }
        };
    }

    public static double surfaceNoise(RandomState random, int x, int z) { return random.surfaceSystem().surfaceNoise.getValue(x, 0.0, z); }

    public static float temperatureNoise(BlockPos pos) { return (float) (Biome.TEMPERATURE_NOISE.getValue(pos.getX() / 8.0F, pos.getZ() / 8.0F, false) * 8.0D); }

    public static RandomState randomState(NoiseGeneratorSettings settings, RegistryAccess registries, long seed) { return RandomState.create(settings, registries.lookupOrThrow(Registries.NOISE), seed); }

    public static Registry<?> carvers(RegistryAccess registries) { return registries.lookupOrThrow(Registries.CONFIGURED_CARVER); }

    public static float vanillaOffset(@SuppressWarnings("unused") float original, @SuppressWarnings("unused") int packPoints) { return 0.001F; }

    public static void separatePack(@SuppressWarnings("unused") JsonArray entries) {}

    public static JsonObject worldgenOut(@SuppressWarnings("unused") String path, JsonObject json) { return json; }

    public static JsonObject lootOut(JsonObject json) { return json; }

    public static String stateName(CompoundTag state) { return state.getStringOr("Name", ""); }

    public static StructureTemplate.JigsawBlockInfo jigsaw(StructureTemplate.StructureBlockInfo info) { return StructureTemplate.JigsawBlockInfo.of(info); }

    public static boolean flattens(ItemStack held) { return held.canPerformAction(ItemAbilities.SHOVEL_FLATTEN); }

    public static boolean tills(ItemStack held) { return held.canPerformAction(ItemAbilities.HOE_TILL); }

    public static SoundEvent flattenSound() { return SoundEvents.SHOVEL_FLATTEN; }

    public static SoundEvent tillSound() { return SoundEvents.HOE_TILL; }

    public static boolean lake(WorldGenLevel level, ChunkGenerator generator, RandomSource random, Block fluid, Block barrier, BlockPos at) { return Feature.LAKE.place(Compat.lake(fluid, barrier), level, generator, random, at); }

    public interface INoiseBiomes {
        Holder<Biome> at(int x, int y, int z);
    }

    public interface IBergNoise {
        double rise(int x, int z);

        double roof(int x, int z);
    }

    public abstract static class FlatBase extends NoiseBasedChunkGenerator {
        protected FlatBase(BiomeSource source, Holder<NoiseGeneratorSettings> noise) { super(source, noise); }

        protected abstract FlatLevelSource flat();

        protected abstract Stream<Holder<StructureSet>> structureSets(HolderLookup<StructureSet> lookup);

        @Override public int getBaseHeight(int x, int z, @Nonnull Heightmap.Types type, @Nonnull LevelHeightAccessor level, @Nonnull RandomState random) { return flat().getBaseHeight(x, z, type, level, random); }

        @Override @Nonnull public NoiseColumn getBaseColumn(int x, int z, @Nonnull LevelHeightAccessor level, @Nonnull RandomState random) { return flat().getBaseColumn(x, z, level, random); }

        @Override @Nonnull public ChunkGeneratorStructureState createState(@Nonnull HolderLookup<StructureSet> lookup, @Nonnull RandomState random, long seed) { return ChunkGeneratorStructureState.createForFlat(random, seed, biomeSource, structureSets(lookup)); }

        @Override public void buildSurface(@Nonnull WorldGenRegion level, @Nonnull StructureManager structures, @Nonnull RandomState random, @Nonnull ChunkAccess chunk) { ContentCraters.carveFlat(level, chunk); }

        @Override @Nonnull public CompletableFuture<ChunkAccess> fillFromNoise(@Nonnull Blender blender, @Nonnull RandomState random, @Nonnull StructureManager structures, @Nonnull ChunkAccess chunk) { return flat().fillFromNoise(blender, random, structures, chunk); }

        @Override public void applyCarvers(@Nonnull WorldGenRegion level, long seed, @Nonnull RandomState random, @Nonnull BiomeManager biomes, @Nonnull StructureManager structures, @Nonnull ChunkAccess chunk) {}
    }

    public abstract static class ListSourceBase extends BiomeSource {
        protected abstract Holder<Biome> biomeAt(int quartX, int quartZ);

        @Override @Nonnull public Holder<Biome> getNoiseBiome(int quartX, int quartY, int quartZ, @Nonnull Climate.Sampler sampler) { return biomeAt(quartX, quartZ); }
    }

    public interface IBiomeEdit extends BiomeModifier {
        void edit(Holder<Biome> biome, Phase phase, ModifiableBiomeInfo.BiomeInfo.Builder builder);

        @Override default void modify(@Nonnull Holder<Biome> biome, @Nonnull Phase phase, @Nonnull ModifiableBiomeInfo.BiomeInfo.Builder builder) { edit(biome, phase, builder); }
    }

    public interface ITreeSoil extends IBlockExtension {
        boolean keepsUnderTree();

        @Override default boolean onTreeGrow(@Nonnull BlockState state, @Nonnull WorldGenLevel level, @Nonnull BiConsumer<BlockPos, BlockState> placeFunction, @Nonnull RandomSource randomSource, @Nonnull BlockPos pos, @Nonnull TreeConfiguration config) { return keepsUnderTree(); }
    }

    public record Conditions(List<LootItemCondition> list) { private static final MapCodec<Conditions> CODEC = LootItemCondition.DIRECT_CODEC.listOf().optionalFieldOf("conditions", List.of()).xmap(Conditions::new, Conditions::list); }

    public abstract static class LootFunction extends LootItemConditionalFunction {
        protected LootFunction(Conditions conditions) { super(conditions.list()); }

        protected static <T extends LootFunction> Products.P1<RecordCodecBuilder.Mu<T>, Conditions> fields(RecordCodecBuilder.Instance<T> instance) { return instance.group(Conditions.CODEC.forGetter(LootFunction::conditions)); }

        private Conditions conditions() { return new Conditions(predicates); }
    }

    public record ModifierStart(LootItemCondition[] conditions, int priority) {
        private static final MapCodec<ModifierStart> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                IGlobalLootModifier.LOOT_CONDITIONS_CODEC.fieldOf("conditions").forGetter(ModifierStart::conditions),
                Codec.INT.optionalFieldOf("priority", IGlobalLootModifier.DEFAULT_PRIORITY).forGetter(ModifierStart::priority))
                .apply(instance, ModifierStart::new));
    }

    public abstract static class Modifier extends LootModifier {
        protected Modifier(ModifierStart start) { super(start.conditions(), start.priority()); }

        protected static <T extends Modifier> Products.P1<RecordCodecBuilder.Mu<T>, ModifierStart> start(RecordCodecBuilder.Instance<T> instance) { return instance.group(ModifierStart.CODEC.forGetter(Modifier::start)); }

        private ModifierStart start() { return new ModifierStart(conditions, priority); }
    }

    public abstract static class FallingBase extends FallingBlock {
        protected FallingBase(Properties properties) { super(properties); }

        @Override @Nonnull protected MapCodec<? extends FallingBlock> codec() { return MapCodec.unit(this); }
    }

    public abstract static class ContainerBase extends BaseEntityBlock {
        protected ContainerBase(Properties properties) { super(properties); }

        @Override @Nonnull protected MapCodec<? extends BaseEntityBlock> codec() { return MapCodec.unit(this); }
    }

    public abstract static class VegetationBase extends VegetationBlock {
        protected VegetationBase(Properties properties) { super(properties); }

        @Override @Nonnull protected MapCodec<? extends VegetationBlock> codec() { return MapCodec.unit(this); }
    }

    public abstract static class CropBase extends CropBlock {
        protected CropBase(Properties properties) { super(properties); }

        protected boolean bonemealAllowed(LevelReader level, BlockPos pos, BlockState state) { return true; }

        protected boolean bonemealGrown(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) { return false; }

        @Override public boolean isValidBonemealTarget(@Nonnull LevelReader level, @Nonnull BlockPos pos, @Nonnull BlockState state) { return super.isValidBonemealTarget(level, pos, state) && bonemealAllowed(level, pos, state); }

        @Override public void performBonemeal(@Nonnull ServerLevel level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) { if (!bonemealGrown(level, random, pos, state)) { super.performBonemeal(level, random, pos, state); } }
    }

    public abstract static class SaplingBase extends VegetationBase implements BonemealableBlock {
        protected SaplingBase(Properties properties) { super(properties); }

        protected abstract void grow(ServerLevel level, BlockPos pos, BlockState state, RandomSource random);

        @Override public boolean isValidBonemealTarget(@Nonnull LevelReader level, @Nonnull BlockPos pos, @Nonnull BlockState state) { return true; }

        @Override public boolean isBonemealSuccess(@Nonnull Level level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) { return true; }

        @Override public void performBonemeal(@Nonnull ServerLevel level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) { grow(level, pos, state, random); }
    }

    public abstract static class PartBase extends Block implements BonemealableBlock {
        protected PartBase(Properties properties) { super(properties); }

        @Nullable protected abstract BlockPos growBase(LevelReader level, BlockPos pos);

        @Override public boolean isValidBonemealTarget(@Nonnull LevelReader level, @Nonnull BlockPos pos, @Nonnull BlockState state) {
            BlockPos base = growBase(level, pos);
            return base != null && ((BonemealableBlock) level.getBlockState(base).getBlock()).isValidBonemealTarget(level, base, level.getBlockState(base));
        }

        @Override public boolean isBonemealSuccess(@Nonnull Level level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) {
            BlockPos base = growBase(level, pos);
            return base != null && ((BonemealableBlock) level.getBlockState(base).getBlock()).isBonemealSuccess(level, random, base, level.getBlockState(base));
        }

        @Override public void performBonemeal(@Nonnull ServerLevel level, @Nonnull RandomSource random, @Nonnull BlockPos pos, @Nonnull BlockState state) {
            BlockPos base = growBase(level, pos);
            if (base != null) { ((BonemealableBlock) level.getBlockState(base).getBlock()).performBonemeal(level, random, base, level.getBlockState(base)); }
        }
    }

    public abstract static class LeavesBase extends LeavesBlock {
        protected LeavesBase(Properties properties) { super(0.0F, properties); }

        @Override @Nonnull public MapCodec<? extends LeavesBlock> codec() { return MapCodec.unit(this); }

        @Override protected void spawnFallingLeavesParticle(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull RandomSource random) {}
    }

    public abstract static class BellBase extends BellBlock {
        protected BellBase(Properties properties) { super(properties); }

        @Override @Nonnull public MapCodec<BellBlock> codec() { return MapCodec.unit(this); }
    }
}
