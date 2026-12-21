package mctmods.resourcedatapackloader.client;

import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.client.gui.CreateWorldPack;
import mctmods.resourcedatapackloader.client.gui.GammaLock;
import mctmods.resourcedatapackloader.client.gui.HideRecipeBook;
import mctmods.resourcedatapackloader.client.gui.PackOptionsButton;
import mctmods.resourcedatapackloader.client.gui.SleepScreen;
import mctmods.resourcedatapackloader.client.gui.hud.BossBackgrounds;
import mctmods.resourcedatapackloader.client.gui.hud.CardOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.CenterCard;
import mctmods.resourcedatapackloader.client.gui.hud.HeartsHud;
import mctmods.resourcedatapackloader.client.gui.hud.HoldView;
import mctmods.resourcedatapackloader.client.gui.hud.PackHud;
import mctmods.resourcedatapackloader.client.gui.hud.PackTooltips;
import mctmods.resourcedatapackloader.client.gui.hud.ShadowHandOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.WeightHud;
import mctmods.resourcedatapackloader.client.gui.hud.ProspectTooltip;
import mctmods.resourcedatapackloader.client.gui.packlist.PackListEntries;
import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.client.keybinds.ClientKeybinds;
import mctmods.resourcedatapackloader.client.renderer.WornContainers;
import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
import mctmods.resourcedatapackloader.client.scripts.ClientModEvents;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentDimensionAmbience;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentFogSampler;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentHeatShimmer;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSkyRenderers;
import mctmods.resourcedatapackloader.client.util.ClientCommands;
import mctmods.resourcedatapackloader.client.util.ContentHardnessCheck;
import mctmods.resourcedatapackloader.client.util.HeldSounds;
import mctmods.resourcedatapackloader.client.util.ModNames;
import mctmods.resourcedatapackloader.client.util.PackListClient;
import mctmods.resourcedatapackloader.client.util.PouchKey;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.integration.jei.JeiRestart;

import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Loader;

public class ClientProxy {
    public static void init() {
        ClientCommands.register();
        ContentSkyRenderers.listen();
        BedrockModels.listen();
        ClientScripts.listen();
        ClientModEvents.register();
        if (Config.worldgen.worldgenDebug) {
            MinecraftForge.EVENT_BUS.register(ContentHardnessCheck.class);
            ContentHardnessCheck.watching();
        }
        MinecraftForge.EVENT_BUS.register(PackOptionsButton.Handler.class);
        MinecraftForge.EVENT_BUS.register(SleepScreen.class);
        MinecraftForge.EVENT_BUS.register(GammaLock.class);
        MinecraftForge.EVENT_BUS.register(BossBackgrounds.class);
        MinecraftForge.EVENT_BUS.register(CreateWorldPack.class);
        MinecraftForge.EVENT_BUS.register(HideRecipeBook.class);
        MinecraftForge.EVENT_BUS.register(CardOverlay.class);
        MinecraftForge.EVENT_BUS.register(HeartsHud.class);
        MinecraftForge.EVENT_BUS.register(CenterCard.class);
        MinecraftForge.EVENT_BUS.register(HoldView.class);
        MinecraftForge.EVENT_BUS.register(ContentFogSampler.class);
        MinecraftForge.EVENT_BUS.register(ContentHeatShimmer.class);
        MinecraftForge.EVENT_BUS.register(ContentDimensionAmbience.class);
        MinecraftForge.EVENT_BUS.register(HeldSounds.class);
        MinecraftForge.EVENT_BUS.register(ProspectTooltip.class);
        MinecraftForge.EVENT_BUS.register(PackTooltips.class);
        MinecraftForge.EVENT_BUS.register(ModNames.class);
        MinecraftForge.EVENT_BUS.register(ClientScriptEvents.class);
        MinecraftForge.EVENT_BUS.register(PackListEntries.Handler.class);
        MinecraftForge.EVENT_BUS.register(PackListClient.class);
        MinecraftForge.EVENT_BUS.register(WeightHud.class);
        MinecraftForge.EVENT_BUS.register(ShadowHandOverlay.class);
        MinecraftForge.EVENT_BUS.register(ClientKeybinds.class);
        MinecraftForge.EVENT_BUS.register(PackHud.class);
        MinecraftForge.EVENT_BUS.register(ClientEventRunner.class);
        ClientKeybinds.sync();
        if (ContentContainerItem.baubled()) {
            PouchKey.register();
            MinecraftForge.EVENT_BUS.register(WornContainers.class);
        }
    }

    public static void reload() {
        ContentSkyRenderers.reload();
        BedrockModels.reload();
    }

    public static void restartViewer() { if (Loader.isModLoaded("jei")) { Minecraft.getMinecraft().addScheduledTask(JeiRestart::restart); } }

    public static boolean onClientThread() { return Minecraft.getMinecraft().isCallingFromMinecraftThread(); }
}
