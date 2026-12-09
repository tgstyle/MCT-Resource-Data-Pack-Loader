package mctmods.resourcedatapackloader.mixin.world.storage.loot;

import mctmods.resourcedatapackloader.common.loot.compat.CompositeEntry;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import java.lang.reflect.Type;
import net.minecraft.world.storage.loot.LootEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LootEntry.Serializer.class) public abstract class MixinLootEntrySerializer {
    @Inject(method = "deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/minecraft/world/storage/loot/LootEntry;", at = @At("HEAD"), cancellable = true) private void rdpl$readContainers(JsonElement p_deserialize_1_, Type p_deserialize_2_, JsonDeserializationContext p_deserialize_3_, CallbackInfoReturnable<LootEntry> cir) {
        LootEntry entry = CompositeEntry.read(p_deserialize_1_, p_deserialize_3_);
        if (entry != null) { cir.setReturnValue(entry); }
    }
}
