package mctmods.resourcedatapackloader.mixin.client.commands;

import mctmods.resourcedatapackloader.client.util.ChatHistoryKeeper;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.ParseBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class) public abstract class CommandsKeptMixin {
    @Inject(method = "performCommand(Lnet/minecraft/commands/CommandSourceStack;Lnet/minecraft/commands/ParseBox$Result;Ljava/lang/String;)V", at = @At("HEAD")) private static void rdpl$watchTypedCommand(CommandSourceStack executionContext, ParseBox.Result command, String commandString, CallbackInfo ci) { ChatHistoryKeeper.watch(executionContext); }

    @Inject(method = "performCommand(Lnet/minecraft/commands/CommandSourceStack;Lnet/minecraft/commands/ParseBox$Result;Ljava/lang/String;)V", at = @At("RETURN")) private static void rdpl$keepRanCommand(CommandSourceStack executionContext, ParseBox.Result command, String commandString, CallbackInfo ci) { ChatHistoryKeeper.finished(commandString); }
}
