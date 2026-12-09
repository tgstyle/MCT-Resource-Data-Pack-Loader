package mctmods.resourcedatapackloader.mixin.server.level;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.blocks.ContentPairedDoors;
import mctmods.resourcedatapackloader.common.blocks.fluid.VanillaFluidRules;
import mctmods.resourcedatapackloader.common.dimension.ContentDimensions;
import mctmods.resourcedatapackloader.common.entities.behavior.ContentEntityTicks;
import mctmods.resourcedatapackloader.common.environment.ContentSeasonSnow;
import mctmods.resourcedatapackloader.common.environment.ContentTimeWindows;
import mctmods.resourcedatapackloader.common.environment.ContentWeather;
import mctmods.resourcedatapackloader.common.environment.ContentWeatherCycle;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RuleSwitchDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.TimeWindowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionTraitsDef;
import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.rules.ContentSpawnChunks;
import mctmods.resourcedatapackloader.common.scripts.ScriptWorldEvents;
import mctmods.resourcedatapackloader.common.sleeping.ContentSleep;
import mctmods.resourcedatapackloader.common.util.ticks.IOwnTick;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentTerrain;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.SleepStatus;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.ServerLevelData;
import net.minecraft.world.level.storage.WritableLevelData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class) public abstract class ServerLevelMixin {
    @Shadow @Final private ServerLevelData serverLevelData;
    @Unique private final ContentWeatherCycle rdpl$weatherCycle = new ContentWeatherCycle();

    @WrapOperation(method = "advanceWeatherCycle()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/dimension/DimensionType;hasSkyLight()Z")) private boolean rdpl$ownWeather(DimensionType type, Operation<Boolean> original) {
        ServerLevel level = (ServerLevel) (Object) this;
        int forced = ContentRuleSwitch.weather(level);
        if (forced != RuleSwitchDef.UNSET) {
            ContentWeatherCycle.force(level, forced);
            return false;
        }
        DimensionTraitsDef traits = ContentWeather.traits(level);
        DimensionTraitsDef.Cycle cycle = traits.cycle();
        TimeWindowDef window = ContentTimeWindows.active(level, ContentDimensions.def(level));
        if (!traits.precipitation()) {
            ContentWeatherCycle.clear(level);
            return false;
        }
        if (window != null && window.holdsDry()) {
            ContentWeatherCycle.dry(level);
            return false;
        }
        if (window != null && window.gives(TimeWindowDef.ALWAYS_RAIN) ? window.alwaysRain() : traits.alwaysRain()) { return ContentWeatherCycle.pour(level, serverLevelData, original.call(type)); }
        int steps = ContentRuleSwitch.speed(level);
        int calm = ContentRuleSwitch.calmSpeed(level, steps);
        if (cycle != null) {
            rdpl$weatherCycle.tick(level, cycle, steps, calm);
            return false;
        }
        ContentWeatherCycle.hurry(level, serverLevelData, steps, calm);
        return original.call(type);
    }

    @WrapOperation(method = "tickChunk(Lnet/minecraft/world/level/chunk/LevelChunk;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;isThundering()Z")) private boolean rdpl$lightningWhereAllowed(ServerLevel level, Operation<Boolean> original) {
        DimensionTraitsDef traits = ContentWeather.traits(level);
        return traits.precipitation() && traits.lightning() && original.call(level);
    }

    @WrapOperation(method = "tickChunk(Lnet/minecraft/world/level/chunk/LevelChunk;I)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;randomTick(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/util/RandomSource;)V")) private void rdpl$scriptRandomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, Operation<Void> original) {
        ScriptWorldEvents.randomTicked(level, pos, state);
        if (IOwnTick.ticksOnItsOwn(state)) { original.call(state, level, pos, random); }
        ContentOverrides.randomTick(level, pos, state.getBlock(), random);
    }

    @Inject(method = "tickPrecipitation(Lnet/minecraft/core/BlockPos;)V", at = @At("HEAD"), cancellable = true) private void rdpl$noPrecipitation(BlockPos blockPos, CallbackInfo ci) { if (!ContentWeather.traits((ServerLevel) (Object) this).precipitation()) { ci.cancel(); } }

    @Redirect(method = "tickPrecipitation(Lnet/minecraft/core/BlockPos;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;handlePrecipitation(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/biome/Biome$Precipitation;)V")) private void rdpl$rainFillBelowCeiling(Block block, BlockState state, Level level, BlockPos pos, Biome.Precipitation precipitation) {
        if (ContentWeather.shut(level, pos)) { return; }
        Biome.Precipitation falls = ContentWeather.fallsAs(level, level.getBiome(pos.above()).value(), precipitation);
        if (falls == Biome.Precipitation.SNOW && ContentSeasonSnow.snowStopped(level, pos)) { return; }
        if (falls == Biome.Precipitation.RAIN) { VanillaFluidRules.rained(level, pos, state); }
        block.handlePrecipitation(state, level, pos, falls);
    }

    @WrapOperation(method = "tickPrecipitation(Lnet/minecraft/core/BlockPos;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;")) private Biome.Precipitation rdpl$rainWhereRuled(Biome biome, BlockPos pos, Operation<Biome.Precipitation> original) { return ContentWeather.rained((ServerLevel) (Object) this, pos, original.call(biome, pos)); }

    @Inject(method = "tickNonPassenger", at = @At("HEAD"), cancellable = true) private void rdpl$standStillWhileLandIsMade(Entity p_entity, CallbackInfo ci) { if (ContentPregen.busy() || ContentEntityTicks.frozen(p_entity)) { ci.cancel(); } }

    @Redirect(method = "tickNonPassenger", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;tick()V")) private void rdpl$slowDistantProjectile(Entity entity) {
        if (entity instanceof Projectile && ContentEntityTicks.slowedNow(entity)) { return; }
        entity.tick();
    }

    @Inject(method = "advanceWeatherCycle", at = @At("HEAD"), cancellable = true) private void rdpl$holdWeatherWhileLandIsMade(CallbackInfo ci) { if (ContentPregen.busyIn((ServerLevel) (Object) this)) { ci.cancel(); } }

    @Redirect(method = {"tickTime()V", "tick(Ljava/util/function/BooleanSupplier;)V"}, require = 2, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/WritableLevelData;getDayTime()J")) private long rdpl$advanceFromLockedTime(WritableLevelData data) {
        long locked = ContentTerrain.lockedTime((ServerLevel) (Object) this);
        return locked >= 0 ? locked : data.getDayTime();
    }

    @ModifyExpressionValue(method = "tickTime()V", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/storage/WritableLevelData;getGameRules()Lnet/minecraft/world/level/GameRules;")) private GameRules rdpl$levelDaylightRules(GameRules original) { return ((ServerLevel) (Object) this).getGameRules(); }

    @WrapOperation(method = "tick(Ljava/util/function/BooleanSupplier;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/SleepStatus;areEnoughSleeping(I)Z")) private boolean rdpl$enoughAsleep(SleepStatus status, int requiredSleepPercentage, Operation<Boolean> original) { return ContentSleep.leavesOut() ? ContentSleep.enoughAsleep((ServerLevel) (Object) this, requiredSleepPercentage) : original.call(status, requiredSleepPercentage); }

    @WrapOperation(method = "tick(Ljava/util/function/BooleanSupplier;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/SleepStatus;areEnoughDeepSleeping(ILjava/util/List;)Z")) private boolean rdpl$enoughDeepAsleep(SleepStatus status, int requiredSleepPercentage, List<ServerPlayer> sleepingPlayers, Operation<Boolean> original) { return ContentSleep.leavesOut() || original.call(status, requiredSleepPercentage, sleepingPlayers); }

    @Redirect(method = "setDefaultSpawnPos", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/GameRules;getInt(Lnet/minecraft/world/level/GameRules$Key;)I")) private int rdpl$spawnRuleTicket(GameRules rules, GameRules.Key<GameRules.IntegerValue> key) { return ContentSpawnChunks.leftToTheGame() ? rules.getInt(key) : 0; }

    @Inject(method = "setDefaultSpawnPos", at = @At("TAIL")) private void rdpl$spawnHeld(BlockPos pos, float angle, CallbackInfo ci) {
        ServerLevel level = (ServerLevel) (Object) this;
        if (!ContentSpawnChunks.leftToTheGame() && level.dimension() == Level.OVERWORLD) { ContentSpawnChunks.hold(level, new ChunkPos(pos)); }
    }

    @Inject(method = "sendBlockUpdated(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/block/state/BlockState;I)V", at = @At("TAIL")) private void rdpl$pairedDoors(BlockPos pos, BlockState oldState, BlockState newState, int flags, CallbackInfo ci) { ContentPairedDoors.onBlockChanged((ServerLevel) (Object) this, pos, oldState, newState); }
}
