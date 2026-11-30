package mctmods.resourcedatapackloader.mixin.world;

import mctmods.resourcedatapackloader.common.dimension.ContentDimensionRules;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.rubic.lighting.LightingManager;
import mctmods.resourcedatapackloader.common.rubic.world.cube.BlankCube;
import mctmods.resourcedatapackloader.common.rubic.world.cube.Cube;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.IColumn;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.ICube;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.ICubeProviderInternal;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.IRubicWorld;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.IRubicWorldInternal;
import mctmods.resourcedatapackloader.common.rubic.world.interfaces.IRubicWorldSettings;
import static mctmods.resourcedatapackloader.common.util.world.Coords.blockToCube;
import static mctmods.resourcedatapackloader.common.util.world.Coords.cubeToMinBlock;
import mctmods.resourcedatapackloader.common.util.world.CubePos;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.layout.PredictedChunk;
import mctmods.resourcedatapackloader.core.integration.CompatHandler;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.NotRubicWorldException;
import mctmods.resourcedatapackloader.core.util.math.IntRange;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.profiler.Profiler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.GameRules;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.storage.WorldInfo;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.GetCollisionBoxesEvent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings({"ConstantConditions", "DataFlowIssue"}) @Mixin(World.class) public abstract class MixinWorld implements IRubicWorldInternal, IRubicWorld {
    @Shadow protected IChunkProvider chunkProvider;
    @Shadow protected boolean scheduledUpdatesAreImmediate;
    @Shadow @Final @Mutable public WorldProvider provider;
    @Shadow @Final public Random rand;
    @Shadow @Final public boolean isRemote;
    @Shadow protected WorldInfo worldInfo;
    @Shadow @Final public Profiler profiler;
    @Shadow protected int updateLCG;
    @Unique private ChunkPos rdpl$during;
    @Unique private int rdpl$lastX = Integer.MIN_VALUE;
    @Unique @Nullable private Chunk rdpl$lastChunk;
    @Unique private int rdpl$lastZ = Integer.MIN_VALUE;
    @Unique @Nullable protected LightingManager rdpl$lightingManager;
    @Unique protected boolean rdpl$isRubicWorld;
    @Unique protected int rdpl$minHeight = 0;
    @Unique protected int rdpl$maxHeight = CompatHandler.VANILLA_HEIGHT;
    @Unique protected int rdpl$fakedMaxHeight = 0;
    @Unique private int rdpl$maxGenerationHeight = CompatHandler.VANILLA_HEIGHT;
    @Unique private int rdpl$updateEntity_entityPosY;
    @Unique private int rdpl$updateEntity_entityPosX;
    @Unique private int rdpl$updateEntity_entityPosZ;
    @Unique private int rdpl$updateEntities_entityChunkBlockY;

    @Unique private Chunk rdpl$leaveLandAlone(World self, BlockPos pos) {
        if (isRemote) { return self.getChunk(pos); }
        ChunkPos populating = Chunk.populating;
        if (populating == null) { return self.getChunk(pos); }
        if (blockToCube(pos.getX()) == populating.x && blockToCube(pos.getZ()) == populating.z) { return self.getChunk(pos); }
        return rdpl$predictInstead(self, pos, populating);
    }

    @Unique private Chunk rdpl$predictInstead(World self, BlockPos pos, ChunkPos populating) {
        if (populating != rdpl$during) {
            rdpl$during = populating;
            rdpl$lastX = Integer.MIN_VALUE;
            rdpl$lastZ = Integer.MIN_VALUE;
            rdpl$lastChunk = null;
        }
        int chunkX = blockToCube(pos.getX());
        int chunkZ = blockToCube(pos.getZ());
        if (chunkX == populating.x && chunkZ == populating.z) { return self.getChunk(pos); }
        if (chunkX == rdpl$lastX && chunkZ == rdpl$lastZ && rdpl$lastChunk != null) { return rdpl$lastChunk; }
        Chunk loaded = self.getChunkProvider().getLoadedChunk(chunkX, chunkZ);
        if (loaded != null) {
            rdpl$lastX = chunkX;
            rdpl$lastZ = chunkZ;
            rdpl$lastChunk = loaded;
            return loaded;
        }
        ContentLog.LOGGER.once("Something read land that has not been made yet while another chunk was being filled in. Making it there and then would have made everything around it in turn, so it is answered from the shape the land will take instead");
        return PredictedChunk.of(self);
    }

    @Shadow public abstract GameRules getGameRules();

    @Shadow public abstract boolean isRaining();

    @Shadow public abstract boolean isThundering();

    @Shadow public abstract boolean isRainingAt(BlockPos position);

    @Shadow public abstract DifficultyInstance getDifficultyForLocation(BlockPos pos);

    @Shadow public abstract boolean isAreaLoaded(BlockPos center, int radius);

    @Shadow public abstract boolean canBlockFreezeNoWater(BlockPos pos);

    @Shadow public abstract boolean canSnowAt(BlockPos pos, boolean checkLight);

    @Shadow protected abstract boolean isChunkLoaded(int i, int i1, boolean allowEmpty);

    @SuppressWarnings("BooleanMethodIsAlwaysInverted") @Shadow public abstract boolean isValid(BlockPos pos);

    @Shadow public abstract BlockPos getPrecipitationHeight(BlockPos pos);

    @Shadow public abstract boolean setBlockState(BlockPos pos, IBlockState state);

    @Shadow public abstract boolean isBlockLoaded(BlockPos pos);

    @Shadow public abstract Biome getBiome(BlockPos pos);

    @Shadow public abstract Chunk getChunk(BlockPos pos);

    @Shadow public abstract IBlockState getBlockState(BlockPos pos);

    @Unique protected void rdpl$initRubicWorld(IntRange heightRange, IntRange generationRange) {
        ((IRubicWorldSettings) worldInfo).rdpl$setRubic(true);
        this.rdpl$minHeight = heightRange.getMin();
        this.rdpl$maxHeight = heightRange.getMax();
        this.rdpl$fakedMaxHeight = this.rdpl$maxHeight;
        this.rdpl$maxGenerationHeight = generationRange.getMax();
    }

    @Override public boolean rdpl$isRubicWorld() { return this.rdpl$isRubicWorld; }

    @Override public int rdpl$getMinHeight() { return this.rdpl$minHeight; }

    @Override public int rdpl$getMaxHeight() { return this.rdpl$maxHeight; }

    @Override public int rdpl$getMaxGenerationHeight() { return this.rdpl$maxGenerationHeight; }

    @Override @Nonnull public ICubeProviderInternal rdpl$getCubeCache() {
        if (!this.rdpl$isRubicWorld()) { throw new NotRubicWorldException(); }
        return (ICubeProviderInternal) this.chunkProvider;
    }

    @Override @Nonnull public LightingManager rdpl$getLightingManager() {
        if (!this.rdpl$isRubicWorld()) { throw new NotRubicWorldException(); }
        assert this.rdpl$lightingManager != null;
        return this.rdpl$lightingManager;
    }

    @Override public boolean rdpl$testForCubes(@Nonnull CubePos start, @Nonnull CubePos end, @Nonnull Predicate<? super ICube> cubeAllowed) {
        int minCubeX = start.getX();
        int minCubeY = start.getY();
        int minCubeZ = start.getZ();
        int maxCubeX = end.getX();
        int maxCubeY = end.getY();
        int maxCubeZ = end.getZ();
        for (int cubeX = minCubeX; cubeX <= maxCubeX; cubeX++) {
            for (int cubeY = minCubeY; cubeY <= maxCubeY; cubeY++) {
                for (int cubeZ = minCubeZ; cubeZ <= maxCubeZ; cubeZ++) {
                    Cube cube = this.rdpl$getCubeCache().getLoadedCube(cubeX, cubeY, cubeZ);
                    if (!cubeAllowed.test(cube)) { return false; }
                }
            }
        }
        return true;
    }

    @Override @Nonnull public Cube rdpl$getCubeFromCubeCoords(int cubeX, int cubeY, int cubeZ) { return this.rdpl$getCubeCache().getCube(cubeX, cubeY, cubeZ); }

    @Override @Nonnull public Cube rdpl$getCubeFromBlockCoords(@Nonnull BlockPos pos) { return this.rdpl$getCubeFromCubeCoords(blockToCube(pos.getX()), blockToCube(pos.getY()), blockToCube(pos.getZ())); }

    @Override public void rdpl$tickRubicWorld() { throw new NoSuchMethodError("World.rdpl$tickRubicWorld: Classes extending World need to implement rdpl$tickRubicWorld in Rubic"); }

    @Override public void rdpl$fakeWorldHeight(int height) { this.rdpl$fakedMaxHeight = height; }

    /**
     * @author tgstyle
     * @reason Answer the faked compatibility height when one is active, else the provider height.
     */
    @Overwrite public int getHeight() {
        if (rdpl$fakedMaxHeight != 0) { return rdpl$fakedMaxHeight; }
        return this.provider.getHeight();
    }

    @Inject(method = "markChunkDirty", at = @At("HEAD"), cancellable = true) private void rdpl$onMarkChunkDirty(BlockPos pos, TileEntity unusedTileEntity, CallbackInfo ci) {
        if (this.rdpl$isRubicWorld()) {
            Cube cube = this.rdpl$getCubeCache().getLoadedCube(CubePos.fromBlockCoords(pos));
            if (cube != null) { cube.markDirty(); }
            ci.cancel();
        }
    }

    @Inject(method = "getBlockState", at = @At("HEAD"), cancellable = true) private void rdpl$blockState(BlockPos pos, CallbackInfoReturnable<IBlockState> cir) {
        if (rdpl$outsideBuildHeight(pos)) { cir.setReturnValue(Objects.requireNonNull(Blocks.AIR).getDefaultState()); }
        else if (this.rdpl$isRubicWorld()) {
            ICube cube = this.rdpl$getCubeFromBlockCoords(pos);
            cir.setReturnValue(cube.getBlockState(pos));
        }
        else { cir.setReturnValue(rdpl$leaveLandAlone((World) (Object) this, pos).getBlockState(pos)); }
    }

    @Inject(method = "getTopSolidOrLiquidBlock", at = @At("HEAD"), cancellable = true) private void rdpl$getTopSolidOrLiquidBlockRubic(BlockPos pos, CallbackInfoReturnable<BlockPos> cir) {
        if (!rdpl$isRubicWorld()) { return; }
        Chunk chunk = this.getChunk(pos);
        BlockPos currentPos = getPrecipitationHeight(pos);
        int minY = currentPos.getY() - 64;
        while (currentPos.getY() >= minY) {
            BlockPos nextPos = currentPos.down();
            IBlockState state = chunk.getBlockState(nextPos);
            if (state.getMaterial().blocksMovement() && !state.getBlock().isLeaves(state, (IBlockAccess) this, nextPos) && !state.getBlock().isFoliage((IBlockAccess) this, nextPos)) { break; }
            currentPos = nextPos;
        }
        cir.setReturnValue(currentPos);
    }

    @Override public boolean rdpl$isBlockColumnLoaded(@Nonnull BlockPos pos) { return this.isChunkLoaded(blockToCube(pos.getX()), blockToCube(pos.getZ()), true); }

    @Shadow private boolean isAreaLoaded(int xStart, int yStart, int zStart, int xEnd, int yEnd, int zEnd, boolean allowEmpty) { throw new Error(); }

    @Group(name = "updateEntity", max = 2, min = 2) @Redirect(method = "updateEntityWithOptionalForce", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;isAreaLoaded(IIIIIIZ)Z"), require = 1) private boolean rdpl$canUpdateEntity(World _this, int xStart, int yStart, int zStart, int xEnd, int yEnd, int zEnd, boolean allowEmpty) {
        if (!this.rdpl$isRubicWorld()) { return isAreaLoaded(xStart, yStart, zStart, xEnd, yEnd, zEnd, allowEmpty); }
        BlockPos entityPos = new BlockPos(rdpl$updateEntity_entityPosX, rdpl$updateEntity_entityPosY, rdpl$updateEntity_entityPosZ);
        if (!isValid(entityPos)) { return true; }
        int r = (xEnd - xStart) >> 1;
        return isAreaLoaded(rdpl$updateEntity_entityPosX - r, rdpl$updateEntity_entityPosY - r, rdpl$updateEntity_entityPosZ - r, rdpl$updateEntity_entityPosX + r, rdpl$updateEntity_entityPosY + r, rdpl$updateEntity_entityPosZ + r, true);
    }

    @Group(name = "updateEntity") @Inject(method = "updateEntityWithOptionalForce", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;getPersistentChunks()Lcom/google/common/collect/ImmutableSetMultimap;", remap = false), require = 1) private void rdpl$onIsAreaLoadedForUpdateEntityWithOptionalForce(Entity entityIn, boolean forceUpdate, CallbackInfo ci) {
        rdpl$updateEntity_entityPosY = MathHelper.floor(entityIn.posY);
        rdpl$updateEntity_entityPosX = MathHelper.floor(entityIn.posX);
        rdpl$updateEntity_entityPosZ = MathHelper.floor(entityIn.posZ);
    }

    @Inject(method = "isOutsideBuildHeight", at = @At("HEAD"), cancellable = true) private void rdpl$buildHeight(BlockPos pos, CallbackInfoReturnable<Boolean> cir) { cir.setReturnValue(rdpl$outsideBuildHeight(pos)); }

    @Unique private boolean rdpl$outsideBuildHeight(BlockPos pos) { return pos.getY() >= rdpl$getMaxHeight() || pos.getY() < rdpl$getMinHeight(); }

    /**
     * @author tgstyle
     * @reason Clamp light lookups to the rubic height range before asking the chunk.
     */
    @Overwrite public int getLight(BlockPos pos) {
        if (pos.getY() < this.rdpl$getMinHeight()) { return 0; }
        BlockPos at = pos.getY() >= this.rdpl$getMaxHeight() ? new BlockPos(pos.getX(), this.rdpl$getMaxHeight() - 1, pos.getZ()) : pos;
        return this.getChunk(at).getLightSubtracted(at, 0);
    }

    @Inject(method = "getLightFor", at = @At("HEAD"), cancellable = true) private void rdpl$lightFor(EnumSkyBlock type, BlockPos pos, CallbackInfoReturnable<Integer> cir) {
        if (!this.rdpl$isRubicWorld()) { return; }
        BlockPos at = pos.getY() < rdpl$getMinHeight() ? new BlockPos(pos.getX(), rdpl$getMinHeight(), pos.getZ()) : pos;
        if (!isValid(at) || !isBlockLoaded(at)) { cir.setReturnValue(type.defaultLightValue); }
        else { cir.setReturnValue(getChunk(at).getLightFor(type, at)); }
    }

    @Group(name = "isLoaded", max = 1) @Inject(method = "isAreaLoaded(IIIIIIZ)Z", at = @At(value = "HEAD"), cancellable = true, require = 1) private void rdpl$isAreaLoadedInject(int xStart, int yStart, int zStart, int xEnd, int yEnd, int zEnd, boolean allowEmpty, @Nonnull CallbackInfoReturnable<Boolean> cbi) {
        if (!this.rdpl$isRubicWorld()) { return; }
        boolean ret = (this.isRemote && allowEmpty) || this.rdpl$testForCubes(xStart, yStart, zStart, xEnd, yEnd, zEnd, Objects::nonNull);
        cbi.setReturnValue(ret);
    }

    @Inject(method = "isBlockLoaded(Lnet/minecraft/util/math/BlockPos;Z)Z", cancellable = true, at = @At(value = "HEAD")) private void rdpl$isBlockLoaded(BlockPos pos, boolean allowEmpty, CallbackInfoReturnable<Boolean> cbi) {
        if (!rdpl$isRubicWorld()) { return; }
        ICube cube = this.rdpl$getCubeCache().getLoadedCube(blockToCube(pos.getX()), blockToCube(pos.getY()), blockToCube(pos.getZ()));
        cbi.setReturnValue(BlankCube.loaded(cube, allowEmpty));
    }

    @Unique private boolean rdpl$columnOrCubeLoaded(int chunkX, int blockY, int chunkZ, boolean allowEmpty) {
        if (!rdpl$isRubicWorld()) { return this.isChunkLoaded(chunkX, chunkZ, allowEmpty); }
        ICube cube = this.rdpl$getCubeCache().getLoadedCube(chunkX, blockToCube(blockY), chunkZ);
        return BlankCube.loaded(cube, allowEmpty);
    }

    @Redirect(method = "updateEntityWithOptionalForce", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;isChunkLoaded(IIZ)Z", ordinal = 0)) private boolean rdpl$updateEntityWithOptionalForce_isChunkLoaded0(World world, int chunkX, int chunkZ, boolean allowEmpty, Entity entityIn, boolean forceUpdate) {
        assert this == (Object) world;
        return rdpl$columnOrCubeLoaded(chunkX, cubeToMinBlock(entityIn.chunkCoordY), chunkZ, allowEmpty);
    }

    @Redirect(method = "updateEntityWithOptionalForce", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;isChunkLoaded(IIZ)Z", ordinal = 1)) private boolean rdpl$updateEntityWithOptionalForce_isChunkLoaded1(World world, int chunkX, int chunkZ, boolean allowEmpty, Entity entityIn, boolean forceUpdate) {
        assert this == (Object) world;
        return rdpl$columnOrCubeLoaded(chunkX, MathHelper.floor(entityIn.posY), chunkZ, allowEmpty);
    }

    @Inject(method = "updateEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;isChunkLoaded(IIZ)Z", ordinal = 1), require = 1) private void rdpl$updateEntities_isChunkLoaded1_getLocals(CallbackInfo cbi, @Local(name = "entity2") Entity entity2) { rdpl$updateEntities_entityChunkBlockY = cubeToMinBlock(entity2.chunkCoordY); }

    @Redirect(method = "updateEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;isChunkLoaded(IIZ)Z", ordinal = 1)) private boolean rdpl$updateEntities_isChunkLoaded(World world, int chunkX, int chunkZ, boolean allowEmpty) {
        assert this == (Object) world;
        return rdpl$columnOrCubeLoaded(chunkX, rdpl$updateEntities_entityChunkBlockY, chunkZ, allowEmpty);
    }

    @Inject(method = "getBiome", at = @At("HEAD"), cancellable = true) private void rdpl$getBiome(BlockPos pos, CallbackInfoReturnable<Biome> ci) {
        if (!this.rdpl$isRubicWorld()) { return; }
        ICube cube = this.rdpl$getCubeCache().getLoadedCube(blockToCube(pos.getX()), blockToCube(pos.getY()), blockToCube(pos.getZ()));
        if (cube == null) { return; }
        Biome biome = cube.getBiome(pos);
        ci.setReturnValue(biome);
    }

    @ModifyConstant(method = {"canSnowAtBody", "canBlockFreezeBody"}, constant = @Constant(intValue = 256), remap = false) private int rdpl$canSnowAt_getMaxHeight(int _256) { return rdpl$getMaxHeight(); }

    @SuppressWarnings("DisallowedTargetInsn") @ModifyConstant(method = {"canSnowAtBody", "canBlockFreezeBody"}, constant = @Constant(expandZeroConditions = Constant.Condition.GREATER_THAN_OR_EQUAL_TO_ZERO), remap = false) private int rdpl$canSnowAt_getMinHeight(int zero) { return rdpl$getMinHeight(); }

    @WrapOperation(method = "canSnowAtBody(Lnet/minecraft/util/math/BlockPos;Z)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/biome/Biome;getTemperature(Lnet/minecraft/util/math/BlockPos;)F", remap = true), remap = false) private float rdpl$snowWhereAny(Biome biome, BlockPos pos, Operation<Float> original) { return ContentDimensionRules.snowTemperature((World) (Object) this, pos, original.call(biome, pos)); }

    @WrapOperation(method = "canBlockFreezeBody(Lnet/minecraft/util/math/BlockPos;Z)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/biome/Biome;getTemperature(Lnet/minecraft/util/math/BlockPos;)F", remap = true), remap = false) private float rdpl$freezeWhereAny(Biome biome, BlockPos pos, Operation<Float> original) { return ContentDimensionRules.freezeTemperature((World) (Object) this, pos, original.call(biome, pos)); }

    @WrapOperation(method = "calculateSkylightSubtracted", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/WorldProvider;getSunBrightnessFactor(F)F", remap = false)) private float rdpl$daylight(WorldProvider provider, float par1, Operation<Float> original) { return ContentRuleSwitch.daylight((World) (Object) this, original.call(provider, par1)); }

    @Redirect(method = "spawnEntity", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;isChunkLoaded(IIZ)Z")) private boolean rdpl$spawnEntity_isChunkLoaded(World world, int chunkX, int chunkZ, boolean allowEmpty, Entity entityIn) {
        assert this == (Object) world;
        return rdpl$columnOrCubeLoaded(chunkX, MathHelper.floor(entityIn.posY), chunkZ, allowEmpty);
    }

    @Shadow public abstract WorldBorder getWorldBorder();

    @Shadow public abstract boolean isInsideWorldBorder(Entity entityToCheck);

    @Redirect(method = "markAndNotifyBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/chunk/Chunk;isPopulated()Z")) private boolean rdpl$markNotifyBlock_CubeCheck(Chunk _this, BlockPos pos, Chunk chunk, IBlockState iblockstate, IBlockState newState, int flags) {
        if (!this.rdpl$isRubicWorld()) { return chunk.isPopulated(); }
        IColumn column = (IColumn) chunk;
        ICube cube = column.getCube(blockToCube(pos.getY()));
        return cube.isFullyPopulated();
    }

    /**
     * @author tgstyle
     * @reason Rebuild collision gathering around column-loaded checks so it works across the rubic height range.
     */
    @Overwrite private boolean getCollisionBoxes(@Nullable Entity entity, AxisAlignedBB aabb, boolean flagArg, List<AxisAlignedBB> aabbList) {
        int minX = MathHelper.floor(aabb.minX) - 1;
        int maxX = MathHelper.ceil(aabb.maxX) + 1;
        int minY = MathHelper.floor(aabb.minY) - 1;
        int maxY = MathHelper.ceil(aabb.maxY) + 1;
        int minZ = MathHelper.floor(aabb.minZ) - 1;
        int maxZ = MathHelper.ceil(aabb.maxZ) + 1;
        WorldBorder worldborder = this.getWorldBorder();
        boolean entityOutsideOfBorder = entity != null && entity.isOutsideBorder();
        boolean entityInsideOfBorder = entity != null && this.isInsideWorldBorder(entity);
        IBlockState iblockstate = Objects.requireNonNull(Blocks.STONE).getDefaultState();
        BlockPos.PooledMutableBlockPos pos = BlockPos.PooledMutableBlockPos.retain();
        try {
            for (int x = minX; x < maxX; ++x) {
                for (int z = minZ; z < maxZ; ++z) {
                    boolean isXboundary = x == minX || x == maxX - 1;
                    boolean isZBoundary = z == minZ || z == maxZ - 1;
                    if ((!isXboundary || !isZBoundary) && this.rdpl$isBlockColumnLoaded(pos.setPos(x, 64, z))) {
                        for (int y = minY; y < maxY; ++y) {
                            if ((!isXboundary && !isZBoundary || y != maxY - 1) && isBlockLoaded(pos.setPos(x, y, z))) {
                                if (flagArg) {
                                    if (x < -30000000 || x >= 30000000 || z < -30000000 || z >= 30000000) { return true; }
                                }
                                else if (entity != null && entityOutsideOfBorder == entityInsideOfBorder) { entity.setOutsideBorder(!entityInsideOfBorder); }
                                pos.setPos(x, y, z);
                                IBlockState iblockstate1;
                                if (!flagArg && !worldborder.contains(pos) && entityInsideOfBorder) { iblockstate1 = iblockstate; }
                                else { iblockstate1 = this.getBlockState(pos); }
                                iblockstate1.addCollisionBoxToList((World) (Object) this, pos, aabb, aabbList, entity, false);
                                MinecraftForge.EVENT_BUS.post(new GetCollisionBoxesEvent((World) (Object) this, null, aabb, aabbList));
                                if (flagArg && !aabbList.isEmpty()) { return true; }
                            }
                        }
                    }
                }
            }
        }
        finally { pos.release(); }
        return !aabbList.isEmpty();
    }
}
