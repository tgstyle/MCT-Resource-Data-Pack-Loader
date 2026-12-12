package mctmods.resourcedatapackloader.mixin.client.gui.components;

import mctmods.resourcedatapackloader.client.events.DebugLines;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(DebugScreenOverlay.class) public abstract class DebugScreenOverlayMixin {
    @ModifyArg(method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/DebugScreenOverlay;extractLines(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/util/List;ZI)V", ordinal = 0), index = 1) private List<String> rdpl$leftLines(List<String> lines, @Local(name = "visibleEntries") Collection<Identifier> visibleEntries) { return DebugLines.column(lines, true, visibleEntries); }

    @ModifyArg(method = "extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/DebugScreenOverlay;extractLines(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Ljava/util/List;ZI)V", ordinal = 1), index = 1) private List<String> rdpl$rightLines(List<String> lines, @Local(name = "visibleEntries") Collection<Identifier> visibleEntries) { return DebugLines.column(lines, false, visibleEntries); }
}
