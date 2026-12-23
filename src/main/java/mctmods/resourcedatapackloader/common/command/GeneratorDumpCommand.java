package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.generators.GeneratorFile;
import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonParser;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

final class GeneratorDumpCommand {
    static final String FOLDER = "rdpl_generated";

    private GeneratorDumpCommand() {}

    static LiteralArgumentBuilder<CommandSourceStack> dump(String name) {
        return Commands.literal("dump").requires(source -> source.hasPermission(CommandShared.OPERATOR))
                .then(Commands.literal("generated").executes(context -> run(context, name)));
    }

    private static int run(CommandContext<CommandSourceStack> context, String name) {
        CommandSourceStack source = context.getSource();
        CommandShared.ran(source, name, "dump generated");
        File folder = new File(source.getServer().getServerDirectory(), FOLDER);
        Map<String, String> files = GeneratorStore.files();
        try {
            clear(folder.toPath());
            for (Map.Entry<String, String> file : files.entrySet()) {
                Path target = folder.toPath().resolve(file.getKey());
                Files.createDirectories(target.getParent());
                Files.writeString(target, GeneratorFile.raw(file.getKey()) ? file.getValue() : Json.PRETTY.toJson(JsonParser.parseString(file.getValue())));
            }
        }
        catch (IOException e) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.dumpfailed", folder.getAbsolutePath(), String.valueOf(e.getMessage()))); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.dumpgenerated", files.size(), folder.getAbsolutePath()));
        return 1;
    }

    private static void clear(Path folder) throws IOException {
        if (!Files.isDirectory(folder)) { return; }
        try (Stream<Path> found = Files.walk(folder)) {
            for (Path path : (Iterable<Path>) found.sorted(Comparator.reverseOrder())::iterator) { Files.delete(path); }
        }
    }
}
