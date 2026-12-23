package mctmods.resourcedatapackloader.common.command;

import mctmods.resourcedatapackloader.common.generators.GeneratorStore;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.core.util.json.Json;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.text.TextFormatting;

final class GeneratorDumpCommand {
    static final String FOLDER = "rdpl_generated";

    private GeneratorDumpCommand() {}

    static void run(MinecraftServer server, ICommandSender sender, String[] args, String usage) throws CommandException {
        if (args.length != 2 || !"generated".equals(args[1])) { throw new WrongUsageException(usage); }
        File folder = new File(server.getDataDirectory(), FOLDER);
        Map<String, String> files = GeneratorStore.files();
        try {
            clear(folder.toPath());
            for (Map.Entry<String, String> file : files.entrySet()) {
                Path target = folder.toPath().resolve(file.getKey());
                Files.createDirectories(target.getParent());
                Files.write(target, (file.getKey().toLowerCase(Locale.ROOT).endsWith(PackManager.JSON_SUFFIX) ? Json.PRETTY.toJson(Json.parse(file.getValue())) : file.getValue()).getBytes(StandardCharsets.UTF_8));
            }
        }
        catch (IOException e) { throw new CommandException(Lang.tr(sender, "rdpl.command.dumpfailed", folder.getAbsolutePath(), String.valueOf(e.getMessage()))); }
        CommandShared.send(sender, TextFormatting.GREEN, Lang.tr(sender, "rdpl.command.dumpgenerated", files.size(), folder.getAbsolutePath()));
    }

    private static void clear(Path folder) throws IOException {
        if (!Files.isDirectory(folder)) { return; }
        try (Stream<Path> found = Files.walk(folder)) {
            for (Path path : (Iterable<Path>) found.sorted(Comparator.reverseOrder())::iterator) { Files.delete(path); }
        }
    }
}
