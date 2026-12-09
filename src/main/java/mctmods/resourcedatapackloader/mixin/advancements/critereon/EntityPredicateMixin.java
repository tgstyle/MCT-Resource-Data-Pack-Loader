package mctmods.resourcedatapackloader.mixin.advancements.critereon;

import mctmods.resourcedatapackloader.common.loot.compat.SlotsCarrier;
import mctmods.resourcedatapackloader.common.loot.compat.SlotsProperty;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import javax.annotation.Nullable;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityPredicate.class) public abstract class EntityPredicateMixin implements SlotsCarrier {
    @Unique @Nullable private SlotsProperty rdpl$slots;

    @Override public void rdpl$setSlots(@Nullable SlotsProperty slots) { rdpl$slots = slots; }

    @Inject(method = "fromJson(Lcom/google/gson/JsonElement;)Lnet/minecraft/advancements/critereon/EntityPredicate;", at = @At("RETURN")) private static void rdpl$readSlots(@Nullable JsonElement json, CallbackInfoReturnable<EntityPredicate> cir) {
        EntityPredicate predicate = cir.getReturnValue();
        if (predicate == EntityPredicate.ANY || json == null || !json.isJsonObject()) { return; }
        JsonObject object = json.getAsJsonObject();
        if (!object.has("slots")) { return; }
        ((SlotsCarrier) predicate).rdpl$setSlots(SlotsProperty.parse(object.get("slots")));
    }

    @Inject(method = "matches(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true) private void rdpl$matchSlots(ServerLevel level, @Nullable Vec3 position, @Nullable Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (rdpl$slots != null && entity != null && !rdpl$slots.test(entity)) { cir.setReturnValue(false); }
    }

    @Inject(method = "serializeToJson()Lcom/google/gson/JsonElement;", at = @At("RETURN")) private void rdpl$writeSlots(CallbackInfoReturnable<JsonElement> cir) {
        if (rdpl$slots != null && cir.getReturnValue() instanceof JsonObject object) { object.add("slots", rdpl$slots.source().deepCopy()); }
    }
}
