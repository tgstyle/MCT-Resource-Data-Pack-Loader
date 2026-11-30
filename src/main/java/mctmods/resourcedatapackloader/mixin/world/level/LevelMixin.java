package mctmods.resourcedatapackloader.mixin.world.level;

import mctmods.resourcedatapackloader.common.blocks.shield.IShieldHolder;
import mctmods.resourcedatapackloader.common.blocks.shield.ShieldIndex;
import mctmods.resourcedatapackloader.common.environment.ContentWeather;
import mctmods.resourcedatapackloader.common.pack.loading.ContentServer;
import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.rules.ContentGameRules;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.util.dimension.IDayLength;
import mctmods.resourcedatapackloader.common.worldgen.surface.ContentTerrain;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import javax.annotation.Nonnull;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.entity.TickingBlockEntity;
import org.spongepowered.asm.mixin.Implements;
import org.spongepowered.asm.mixin.Interface;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Level.class) @Implements(@Interface(iface = LevelAccessor.class, prefix = "level$")) public abstract class LevelMixin implements IShieldHolder {
    @Unique private ShieldIndex rdpl$shields;

    @Override public ShieldIndex rdpl$shields() { return rdpl$shields; }

    @Override public void rdpl$setShields(ShieldIndex index) { rdpl$shields = index; }

    @Inject(method = "isRainingAt(Lnet/minecraft/core/BlockPos;)Z", at = @At("HEAD"), cancellable = true) private void rdpl$rainBelowCeiling(BlockPos pos, CallbackInfoReturnable<Boolean> cir) { if (ContentWeather.shut((Level) (Object) this, pos)) { cir.setReturnValue(false); } }

    @WrapOperation(method = "isRainingAt(Lnet/minecraft/core/BlockPos;)Z", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;getPrecipitationAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/biome/Biome$Precipitation;")) private Biome.Precipitation rdpl$rainWhereSnowIsOff(Biome biome, BlockPos pos, Operation<Biome.Precipitation> original) {
        Level self = (Level) (Object) this;
        return ContentWeather.rained(self, pos, ContentWeather.fallsAs(self, biome, ContentWeather.chilled(self, pos, biome, original.call(biome, pos))));
    }

    @Nonnull public Difficulty level$getDifficulty() {
        Level self = (Level) (Object) this;
        Difficulty ruled = ContentRuleSwitch.difficulty(self);
        if (ruled != null) { return ruled; }
        Difficulty asked = ContentServer.difficultyFor(self.dimension().location().toString());
        return asked != null ? asked : self.getLevelData().getDifficulty();
    }

    public long level$dayTime() { return ((Level) (Object) this).getDayTime(); }

    @Inject(method = "getDayTime", at = @At("HEAD"), cancellable = true) private void rdpl$lockedTime(CallbackInfoReturnable<Long> cir) {
        long locked = ContentTerrain.lockedTime((Level) (Object) this);
        if (locked >= 0) { cir.setReturnValue(locked); }
    }

    @Inject(method = "<init>(Lnet/minecraft/world/level/storage/WritableLevelData;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/core/RegistryAccess;Lnet/minecraft/core/Holder;Ljava/util/function/Supplier;ZZJI)V", at = @At("RETURN")) private void rdpl$dayLength(CallbackInfo ci) {
        Level self = (Level) (Object) this;
        IDayLength.class.cast(self.dimensionType()).rdpl$dayLength(ContentWeather.traits(self).dayLength());
        ContentRuleSwitch.settle(self);
    }

    @Inject(method = "getCurrentDifficultyAt(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/DifficultyInstance;", at = @At("RETURN"), cancellable = true) private void rdpl$ruledDifficulty(BlockPos pos, CallbackInfoReturnable<DifficultyInstance> cir) { if ((Object) this instanceof ServerLevel level) { cir.setReturnValue(ContentRuleSwitch.local(level, pos, cir.getReturnValue())); } }

    @Inject(method = "getGameRules", at = @At("HEAD"), cancellable = true) private void rdpl$dimensionRules(CallbackInfoReturnable<GameRules> cir) {
        GameRules held = ContentGameRules.forLevel((Level) (Object) this);
        if (held != null) { cir.setReturnValue(held); }
    }

    @Redirect(method = "tickBlockEntities", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/TickingBlockEntity;tick()V")) private void rdpl$standStillWhileLandIsMade(TickingBlockEntity ticker) { if (((Level) (Object) this).isClientSide() || !ContentPregen.busy()) { ticker.tick(); } }

    @ModifyVariable(method = "updateSkyBrightness", at = @At("STORE"), ordinal = 2) @SuppressWarnings("ModifyVariableMayUseName") private double rdpl$daylight(double d2) { return d2 * ContentRuleSwitch.daylight((Level) (Object) this, 1.0F); }
}
