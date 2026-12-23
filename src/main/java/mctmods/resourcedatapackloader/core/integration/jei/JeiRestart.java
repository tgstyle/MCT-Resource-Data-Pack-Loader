package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.core.util.ContentLog;

public final class JeiRestart {
    private JeiRestart() {}

    public static void restart() {
        try {
            Class.forName("mezz.jei.common.Internal").getMethod("restartJei").invoke(null);
            ContentLog.LOGGER.info("Restarted JEI after a pack reload");
        }
        catch (ReflectiveOperationException failed) { ContentLog.LOGGER.warn("JEI could not be restarted after a pack reload: {}", String.valueOf(failed.getCause() == null ? failed : failed.getCause())); }
    }
}
