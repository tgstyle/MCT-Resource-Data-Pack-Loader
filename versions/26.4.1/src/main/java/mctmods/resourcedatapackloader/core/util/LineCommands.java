package mctmods.resourcedatapackloader.core.util;

import com.mojang.brigadier.context.CommandContextBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.FunctionInstantiationException;
import net.minecraft.commands.functions.CommandFunction;
import net.minecraft.commands.functions.InstantiatedFunction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.ServerFunctionManager;
import net.neoforged.neoforge.event.CommandEvent;

public final class LineCommands {
    private LineCommands() {}

    public static CommandContextBuilder<?> context(CommandEvent event) { return event.getParseResults().getParseResults().getContext(); }

    public static CommandSourceStack source(CommandEvent event) { return event.getExecutionContext(); }

    public static String text(CommandEvent event) { return event.getParseResults().commandString(); }

    public static InstantiatedFunction<CommandSourceStack> instantiate(@SuppressWarnings("unused") MinecraftServer server, CommandFunction<CommandSourceStack> held, CompoundTag arguments) throws FunctionInstantiationException {
        return held.instantiate(arguments);
    }

    public static void execute(@SuppressWarnings("unused") MinecraftServer server, CommandFunction<CommandSourceStack> held, CommandSourceStack source) { ServerFunctionManager.execute(held, source); }
}
