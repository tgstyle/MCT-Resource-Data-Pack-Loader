package mctmods.resourcedatapackloader.core.integration.jei;

import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.mixin.integration.jei.IProxyCommonClient;

import mezz.jei.JustEnoughItems;
import mezz.jei.gui.textures.Textures;
import mezz.jei.startup.JeiStarter;

public final class JeiRestart {
    private JeiRestart() {}

    public static void restart() {
        IProxyCommonClient proxy = (IProxyCommonClient) JustEnoughItems.getProxy();
        JeiStarter starter = proxy.getStarter();
        Textures textures = proxy.getTextures();
        if (!starter.hasStarted() || textures == null) { return; }
        starter.start(proxy.getPlugins(), textures);
        ContentLog.LOGGER.info("Restarted JEI after a pack reload");
    }
}
