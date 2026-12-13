package mctmods.resourcedatapackloader.mixin.integration.jei;

import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.gui.textures.Textures;
import mezz.jei.startup.JeiStarter;
import mezz.jei.startup.ProxyCommonClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = ProxyCommonClient.class, remap = false) public interface IProxyCommonClient {
    @Accessor List<IModPlugin> getPlugins();

    @Accessor JeiStarter getStarter();

    @Accessor Textures getTextures();
}
