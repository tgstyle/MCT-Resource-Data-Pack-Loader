package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;

final class GeneratorDumpCommand {
    static final String FOLDER = "rdpl_generated";

    private GeneratorDumpCommand() {}

    static int run(CommandSourceStack source) {
        Path folder = source.getServer().getServerDirectory().resolve(FOLDER).toAbsolutePath().normalize();
        Map<String, String> files = GeneratorStore.files();
        int written = 0;
        try {
            clear(folder);
            for (Map.Entry<String, String> file : files.entrySet()) {
                Path target = folder.resolve(file.getKey()).normalize();
                if (!target.startsWith(folder)) {
                    ContentLog.LOGGER.error("Generated file {} is outside the dump folder, not written", file.getKey());
                    continue;
                }
                Files.createDirectories(target.getParent());
                Files.writeString(target, file.getValue());
                written++;
            }
        }
        catch (IOException e) { return CommandShared.refuse(source, CommandShared.tr("rdpl.command.dumpfailed", folder.toString(), String.valueOf(e.getMessage()))); }
        CommandShared.send(source, ChatFormatting.GREEN, CommandShared.tr("rdpl.command.dumpgenerated", written, folder.toString()));
        return 1;
    }

    private static void clear(Path folder) throws IOException {
        if (!Files.isDirectory(folder)) { return; }
        try (Stream<Path> found = Files.walk(folder)) {
            for (Path path : (Iterable<Path>) found.sorted(Comparator.reverseOrder())::iterator) { Files.delete(path); }
        }
    }
}
