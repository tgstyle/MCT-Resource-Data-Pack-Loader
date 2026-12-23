package mctmods.resourcedatapackloader.common.pack.loading;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.common.pack.io.port.Ported;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.FileMoves;
import mctmods.resourcedatapackloader.core.util.json.Json;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import javax.annotation.Nullable;
import net.minecraftforge.common.ForgeVersion;
import org.apache.commons.io.IOUtils;

final class PackVersions {
    static final String FOLDER = "versions";
    static final String PREFIX = FOLDER + "/" + ForgeVersion.mcVersion + "/";
    private static final String STAMP = "port.stamp";
    private static final String VERSION = modVersion();

    private PackVersions() {}

    @Nullable static Path home(Path root) {
        Path home = root.resolve(FOLDER).resolve(ForgeVersion.mcVersion);
        return Files.isDirectory(home) && current(home.resolve(STAMP)) ? home : null;
    }

    private static boolean current(Path stamp) {
        if (VERSION.isEmpty() || !Files.isRegularFile(stamp)) { return true; }
        try { return Json.readText(stamp).trim().equals(VERSION); }
        catch (IOException unreadable) { return true; }
    }

    private static String modVersion() {
        try {
            for (URL held : Collections.list(PackVersions.class.getClassLoader().getResources("version.properties"))) {
                Properties read = new Properties();
                try (InputStream in = held.openStream()) { read.load(in); }
                String version = read.getProperty(ResourceDataPackLoader.MOD_ID + ".version");
                if (version != null) { return version; }
            }
        }
        catch (IOException | IllegalArgumentException ex) { ContentLog.LOGGER.error("Could not read the mod version from version.properties, so a port written by another version of RDPL is not replaced", ex); }
        return "";
    }

    @Nullable static Path write(Path zip, Ported ported) {
        Path written = null;
        try {
            written = Files.createTempFile(zip.getParent(), zip.getFileName().toString(), ".converting");
            try (ZipFile original = new ZipFile(zip.toFile()); ZipOutputStream out = new ZipOutputStream(new BufferedOutputStream(Files.newOutputStream(written)))) {
                for (ZipEntry held : Collections.list(original.entries())) {
                    if (held.getName().startsWith(PREFIX)) {
                        if (!held.isDirectory() && !held.getName().equals(PREFIX + STAMP)) { ContentLog.LOGGER.info("Pack '{}': the port replaces {}, which another version of RDPL wrote", zip.getFileName(), held.getName()); }
                        continue;
                    }
                    ZipEntry copy = new ZipEntry(held.getName());
                    copy.setTime(held.getTime());
                    out.putNextEntry(copy);
                    try (InputStream in = original.getInputStream(held)) { IOUtils.copy(in, out); }
                    out.closeEntry();
                }
                ported.writeVersion(out, PREFIX);
                out.putNextEntry(new ZipEntry(PREFIX + STAMP));
                out.write(VERSION.getBytes(StandardCharsets.UTF_8));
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
