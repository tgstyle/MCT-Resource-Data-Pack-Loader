package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.ownership.OwnershipCommand;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimCommand;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.core.network.RDPLNetwork;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.ToIntFunction;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;

public final class ServerCommands {
    private static final String NAME = "rdplserver";

    private ServerCommands() {}

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        CommandLocateLock.apply(dispatcher);
        CommandLocateDungeons.apply(dispatcher);
        dispatcher.register(CommandShared.tree(NAME, ServerCommands::reload, "rdpl.command.serverunusednote", "rdpl.command.config.servernote", true)
                .then(Commands.literal("pregen").requires(source -> source.hasPermission(CommandLevels.named("pregen")))
                        .then(Commands.literal("status").executes(context -> {
                            CommandShared.ran(context.getSource(), NAME, "pregen status");
                            CommandShared.send(context.getSource(), ChatFormatting.GREEN, Component.literal(ContentPregen.state(context.getSource().getPlayer())));
                            return 1;
                        }))
                        .then(Commands.literal("stop").executes(context -> {
                            CommandShared.ran(context.getSource(), NAME, "pregen stop");
                            CommandShared.send(context.getSource(), ChatFormatting.YELLOW, CommandShared.tr(ContentPregen.stop() ? "rdpl.command.pregenstopping" : "rdpl.command.pregennothing"));
                            return 1;
                        }))
                        .then(Commands.argument("radius", IntegerArgumentType.integer(0, 8192)).executes(context -> {
                            CommandSourceStack source = context.getSource();
                            int radius = IntegerArgumentType.getInteger(context, "radius");
                            CommandShared.ran(source, NAME, "pregen " + radius);
                            if (ContentPregen.busy()) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.pregenbusy")); }
                            BlockPos at = BlockPos.containing(source.getPosition());
                            long total = ContentPregen.start(source, source.getServer(), source.getLevel().dimension(), at.getX() >> 4, at.getZ() >> 4, radius);
                            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.pregenmaking", total, at.getX() >> 4, at.getZ() >> 4, source.getLevel().dimension().location().toString()));
                            return 1;
                        })))
                .then(Commands.literal("dumpregistry").requires(source -> source.hasPermission(CommandShared.OPERATOR)).executes(context -> {
                    CommandShared.ran(context.getSource(), NAME, "dumpregistry");
                    return RegistryDumpCommand.run(context.getSource());
                }))
                .then(Commands.literal("dump").requires(source -> source.hasPermission(CommandShared.OPERATOR)).then(Commands.literal("generated").executes(context -> {
                    CommandShared.ran(context.getSource(), NAME, "dump generated");
                    return GeneratorDumpCommand.run(context.getSource());
                })))
                .then(CommandIntro.intro(NAME))
                .then(CommandRaids.raid(NAME))
                .then(CommandCards.card(NAME))
                .then(CommandData.data(NAME))
                .then(CommandTalk.talk(NAME))
                .then(CommandWeight.weight(NAME))
                .then(SneakCommand.sneak(NAME))
                .then(TreeCommand.tree(NAME))
                .then(OwnershipCommand.ownership(NAME))
                .then(ClaimCommand.claim(NAME))
                .then(ClaimCommand.unclaim(NAME))
                .then(ClaimCommand.claims(NAME))
                .then(CommandEnvironments.environment(NAME))
                .then(CommandEnvironments.season(NAME))
                .then(CommandEnder.ender(NAME))
                .then(CommandLocks.locks(NAME))
                .then(CommandNodes.portal(NAME))
                .then(CommandNodes.scriptdata(NAME))
                .then(CommandNodes.schedule(NAME))
                .then(CommandState.diet(NAME))
                .then(CommandState.hearts(NAME))
                .then(CommandState.exposure(NAME))
                .then(CommandGames.game(NAME)));
    }

    static int lowest(Iterable<String> keys, ToIntFunction<String> level) {
        int lowest = CommandShared.OPERATOR;
        for (String key : keys) { lowest = Math.min(lowest, level.applyAsInt(key)); }
        return lowest;
    }

    private static int reload(CommandContext<CommandSourceStack> context) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, NAME, "reload");
        long start = System.currentTimeMillis();
        if (CommandShared.rescanFailed(source)) { return 0; }
        MinecraftServer server = source.getServer();
        CommandShared.reloadServer(server).thenRun(() -> server.execute(() -> {
            RDPLNetwork.sendReload(server);
            CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.serverreloaded", PackManager.get().getPacks().size(), CommandShared.elapsed(start)));
        }));
        return 1;
    }
}
