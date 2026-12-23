package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.io.port.IPackPort;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.FileMoves;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraftforge.fml.ModList;

final class PackVersions {
    static final String FOLDER = "versions";
    private static final String STAMP = "port.stamp";

    private PackVersions() {}

    static String prefix() { return FOLDER + "/" + SharedConstants.getCurrentVersion().getName() + "/"; }

    @Nullable static Path home(Path root) {
        Path home = root.resolve(FOLDER).resolve(SharedConstants.getCurrentVersion().getName());
        return Files.isDirectory(home) && current(home.resolve(STAMP)) ? home : null;
    }

    private static boolean current(Path stamp) {
        String version = modVersion();
        if (version.isEmpty() || !Files.isRegularFile(stamp)) { return true; }
        try { return Files.readString(stamp, StandardCharsets.UTF_8).trim().equals(version); }
        catch (IOException unreadable) { return true; }
    }

    private static String modVersion() { return ModList.get().getModContainerById(ResourceDataPackLoader.MOD_ID).map(held -> held.getModInfo().getVersion().toString()).orElse(""); }

    @Nullable static Path write(Path zip, IPackPort ported) {
        Path written = null;
        String prefix = prefix();
        try {
            written = Files.createTempFile(zip.getParent(), zip.getFileName().toString(), ".converting");
            try (ZipFile original = new ZipFile(zip.toFile()); ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(written)))) {
                for (ZipEntry held : Collections.list(original.entries())) {
                    if (held.getName().startsWith(prefix)) {
                        if (!held.isDirectory() && !held.getName().equals(prefix + STAMP)) { ContentLog.LOGGER.info("Pack '{}': the port replaces {}, which another version of RDPL wrote", zip.getFileName(), held.getName()); }
                        continue;
                    }
                    ZipEntry copy = new ZipEntry(held.getName());
                    copy.setTime(held.getTime());
                    out.putNextEntry(copy);
                    try (InputStream in = original.getInputStream(held)) { in.transferTo(out); }
                    out.closeEntry();
                }
                ported.writeVersion(out, prefix);
                out.putNextEntry(new ZipEntry(prefix + STAMP));
                out.write(modVersion().getBytes(StandardCharsets.UTF_8));
                out.closeEntry();
            }
            return written;
        }
        catch (IOException | RuntimeException ex) {
            ContentLog.LOGGER.error("Pack '{}': the port could not be written into the zip, so the pack is read through the port in memory this time and the zip is left as it was", zip.getFileName(), ex);
            FileMoves.deleteQuietly(written);
            return null;
        }
    }

    static boolean swapFailed(Path written, Path zip) {
        try {
            FileMoves.replace(written, zip);
            return false;
        }
        catch (IOException ex) {
            ContentLog.LOGGER.error("Pack '{}': the ported zip could not replace the original, which is left as it was", zip.getFileName(), ex);
            FileMoves.deleteQuietly(written);
            return true;
        }
    }
}
