package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.core.MCTMixin;

import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.Level;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.zip.GZIPOutputStream;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;

public final class ContentLog {
    public static final ContentLog LOGGER = new ContentLog();
    private static final String PATH = "logs/rdpl.log";
    private static final String DEBUG = "DEBUG";
    private static final String INFO = "INFO";
    private static final String WARN = "WARN";
    private static final String ERROR = "ERROR";
    private static final String FATAL = "FATAL";
    private static final int KEPT_AT_MOST = 1000;
    private final SimpleDateFormat time = new SimpleDateFormat("HH:mm:ss");
    private final Set<String> told = ConcurrentHashMap.newKeySet();
    @Nullable private PrintWriter writer;
    private boolean failed;
    private boolean debug;
    @Nullable private volatile Consumer<Object[]> errorHook;
    @Nullable private volatile Consumer<Object[]> warnHook;

    private ContentLog() {}

    public void setDebug(boolean enabled) { debug = enabled; }

    public boolean debugEnabled() { return debug; }

    public void info(String message, Object... args) { write(INFO, message, args); }

    public void warn(String message, Object... args) {
        write(WARN, message, args);
        Consumer<Object[]> hook = warnHook;
        if (hook != null) { hook.accept(args); }
    }

    public void once(String message, Object... args) { if (told.add(message + Arrays.toString(args))) { info(message, args); } }

    public void onceWarn(String message, Object... args) { if (told.add(message + Arrays.toString(args))) { warn(message, args); } }

    public void onError(Consumer<Object[]> hook) { errorHook = hook; }

    public void onWarn(Consumer<Object[]> hook) { warnHook = hook; }

    public void error(String message, Object... args) {
        write(ERROR, message, args);
        raised(args);
    }

    public void errorOnce(String message, Object... args) { if (told.add(message + Arrays.toString(args))) { error(message, args); } }

    public <T> void errorOnce(Set<T> seen, T key, String message, Object... args) {
        boolean first;
        synchronized (this) { first = seen.add(key); }
        if (first) { error(message, args); }
    }

    public <T> void warnOnce(Set<T> seen, T key, String message, Object... args) {
        boolean first;
        synchronized (this) { first = seen.add(key); }
        if (first) { warn(message, args); }
    }

    public void debug(String message, Object... args) { write(DEBUG, message, args); }

    public void fatal(String message, Object... args) {
        write(FATAL, message, args);
        raised(args);
    }

    private void raised(Object[] args) {
        Consumer<Object[]> hook = errorHook;
        if (hook != null) { hook.accept(args); }
    }

    public void catching(Throwable thrown) { write(ERROR, "Caught {}", thrown.toString(), thrown); }

    private synchronized void write(String level, String message, Object... args) {
        if (DEBUG.equals(level) && !debug) { return; }
        PrintWriter out = open();
        if (out == null) {
            Throwable fallen = thrownOf(args);
            MCTMixin.LOGGER.log(levelOf(level), format(message, args, fallen != null), fallen);
            return;
        }
        Throwable thrown = thrownOf(args);
        out.println("[" + time.format(new Date()) + "] [" + Thread.currentThread().getName() + "/" + level + "]: " + format(message, args, thrown != null));
        if (thrown != null) { thrown.printStackTrace(out); }
        out.flush();
    }

    public static String at(Entity entity) { return (int) entity.posX + ", " + (int) entity.posY + ", " + (int) entity.posZ; }

    @Nullable private static Throwable thrownOf(Object[] args) { return args.length > 0 && args[args.length - 1] instanceof Throwable ? (Throwable) args[args.length - 1] : null; }

    private static Level levelOf(String level) {
        if (WARN.equals(level)) { return Level.WARN; }
        if (ERROR.equals(level)) { return Level.ERROR; }
        if (FATAL.equals(level)) { return Level.FATAL; }
        return Level.INFO;
    }

    @Nullable private PrintWriter open() {
        if (writer != null || failed) { return writer; }
        try {
            File file = new File(PATH);
            File parent = file.getParentFile();
            if (parent != null && !parent.isDirectory() && !parent.mkdirs()) { throw new IOException("could not create " + parent); }
            roll(file);
            writer = new PrintWriter(new FileWriter(file, false));
            writer.println("---- MCT Resource Data Pack Loader ----");
            writer.flush();
        }
        catch (IOException | RuntimeException ex) {
            failed = true;
            MCTMixin.LOGGER.error("Could not open {}, so pack logging goes to the main log instead: {}", PATH, ex.getMessage());
        }
        return writer;
    }

    private static void roll(File file) {
        if (!file.isFile() || file.length() == 0L) { return; }
        String day = new SimpleDateFormat("yyyy-MM-dd").format(new Date(file.lastModified()));
        File kept = null;
        for (int index = 1; index <= KEPT_AT_MOST && kept == null; index++) {
            File candidate = new File(file.getParentFile(), "rdpl-" + day + "-" + index + ".log.gz");
            if (!candidate.exists()) { kept = candidate; }
        }
        if (kept == null) { return; }
        try (InputStream in = Files.newInputStream(file.toPath()); OutputStream out = new GZIPOutputStream(Files.newOutputStream(kept.toPath()))) {
            out.write(IOUtils.toByteArray(in));
        }
        catch (IOException | RuntimeException ex) {
            MCTMixin.LOGGER.error("Could not roll {} into {}, so the old one is lost: {}", PATH, kept.getName(), ex.getMessage());
        }
    }

    private static String format(String message, Object[] args, boolean skipLast) {
        int supplied = skipLast ? args.length - 1 : args.length;
        StringBuilder text = new StringBuilder(message.length() + 32);
        int used = 0;
        int from = 0;
        while (used < supplied) {
            int at = message.indexOf("{}", from);
            if (at < 0) { break; }
            text.append(message, from, at).append(args[used++]);
            from = at + 2;
        }
        return text.append(message, from, message.length()).toString();
    }
}
