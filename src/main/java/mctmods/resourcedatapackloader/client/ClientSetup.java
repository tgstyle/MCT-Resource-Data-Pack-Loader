package mctmods.resourcedatapackloader.client;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.client.events.ClientEventRunner;
import mctmods.resourcedatapackloader.client.gui.ContentWorldScreen;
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
import mctmods.resourcedatapackloader.client.gui.hud.ProspectTooltip;
import mctmods.resourcedatapackloader.client.gui.hud.ShadowHandOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.WeightHud;
import mctmods.resourcedatapackloader.client.integration.adastra.AdAstraSystemMap;
import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.client.integration.betterf3.DebugTextModule;
import mctmods.resourcedatapackloader.client.keybinds.ClientKeybinds;
import mctmods.resourcedatapackloader.client.scripts.ClientModEvents;
import mctmods.resourcedatapackloader.client.scripts.ClientScriptEvents;
import mctmods.resourcedatapackloader.client.renderer.WornContainers;
import mctmods.resourcedatapackloader.client.renderer.particle.FireworkBurstParticle;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentDimensionAmbience;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentFogSampler;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentHeatShimmer;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSeasonTint;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSkyGates;
import mctmods.resourcedatapackloader.client.renderer.sky.SeamSkyRenderer;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.ChatHistoryKeeper;
import mctmods.resourcedatapackloader.client.util.ClientCommands;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientPotionSprint;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.ClientSyncData;
import mctmods.resourcedatapackloader.client.util.ClientWeights;
import mctmods.resourcedatapackloader.client.util.ContentClient;
import mctmods.resourcedatapackloader.client.util.ContentHardnessCheck;
import mctmods.resourcedatapackloader.client.util.FaceCacheReset;
import mctmods.resourcedatapackloader.client.util.HeldSounds;
import mctmods.resourcedatapackloader.client.util.ModNames;
import mctmods.resourcedatapackloader.client.util.PickBlockKey;
import mctmods.resourcedatapackloader.client.util.PouchKey;
import mctmods.resourcedatapackloader.client.util.ToastFilter;
import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.common.fireworks.FireworkParticles;
import mctmods.resourcedatapackloader.common.scripts.ScriptHooks;
import mctmods.resourcedatapackloader.common.util.messages.Toasts;
import mctmods.resourcedatapackloader.common.weights.ContentWeights;
import mctmods.resourcedatapackloader.core.integration.adastra.ContentAdAstra;
import mctmods.resourcedatapackloader.core.config.Config;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TagsUpdatedEvent;

public class ClientSetup {
    public static void pouchKey() {
        NeoForge.EVENT_BUS.addListener(PouchKey::tick);
        NeoForge.EVENT_BUS.addListener(PouchKey::screen);
    }

    public static void register(IEventBus modBus) {
        ScriptHooks.clientThread(() -> Minecraft.getInstance().isSameThread());
        if (ModList.get().isLoaded("betterf3")) { DebugTextModule.register(); }
        modBus.addListener((RegisterParticleProvidersEvent held) -> held.registerSpecial(FireworkParticles.BURST.get(), new FireworkBurstParticle.Provider()));
        modBus.addListener((RegisterClientReloadListenersEvent held) -> held.registerReloadListener(FaceCacheReset.INSTANCE));
        modBus.addListener((RegisterClientReloadListenersEvent held) -> held.registerReloadListener((ResourceManagerReloadListener) manager -> BedrockModels.reload()));
        ClientScripts.listen();
        ClientModEvents.register();
        modBus.addListener((RegisterClientReloadListenersEvent held) -> held.registerReloadListener((ResourceManagerReloadListener) manager -> ClientScripts.reload()));
        modBus.addListener(WornContainers::onLayers);
        modBus.addListener(ClientKeybinds::onRegister);
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAboveAll(ResourceDataPackLoader.id("pack_hud"), PackHud::onLayer));
        NeoForge.EVENT_BUS.addListener(ClientKeybinds::onTick);
        NeoForge.EVENT_BUS.addListener(ModNames::onTick);
        NeoForge.EVENT_BUS.addListener(ClientEventRunner::onTick);
        NeoForge.EVENT_BUS.addListener(ClientEventRunner::onLogout);
        NeoForge.EVENT_BUS.addListener(ClientEventRunner::onText);
        NeoForge.EVENT_BUS.addListener(ClientEventRunner::onHighlight);
        NeoForge.EVENT_BUS.addListener(ShadowHandOverlay::onClientTick);
        NeoForge.EVENT_BUS.addListener(ShadowHandOverlay::onHud);
        NeoForge.EVENT_BUS.addListener(ClientPotionSprint::onInput);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, PickBlockKey::onPick);
        NeoForge.EVENT_BUS.addListener(ClientCommands::register);
        NeoForge.EVENT_BUS.addListener(ToastFilter::onToastAdd);
        NeoForge.EVENT_BUS.addListener(ContentDimensionAmbience::onSelectMusic);
        NeoForge.EVENT_BUS.addListener(ContentWorldScreen::onScreenInit);
        NeoForge.EVENT_BUS.addListener(BossBackgrounds::onBar);
        NeoForge.EVENT_BUS.addListener(CardOverlay::onClientTick);
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerBelow(VanillaGuiLayers.CHAT, ResourceDataPackLoader.id("pregen_bar"), HoldView::onBarLayer));
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAboveAll(ResourceDataPackLoader.id("cards"), CardOverlay::onLayer));
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAboveAll(ResourceDataPackLoader.id("center_cards"), CenterCard::onLayer));
        NeoForge.EVENT_BUS.addListener(HeartsHud::onLayer);
        NeoForge.EVENT_BUS.addListener(CenterCard::onClientTick);
        NeoForge.EVENT_BUS.addListener(CenterCard::onLevelUnload);
        NeoForge.EVENT_BUS.addListener(CardOverlay::onScreen);
        NeoForge.EVENT_BUS.addListener(PackOptionsButton::onInit);
        NeoForge.EVENT_BUS.addListener(PackOptionsButton::onRenderPre);
        NeoForge.EVENT_BUS.addListener(PackOptionsButton::onRenderPost);
        NeoForge.EVENT_BUS.addListener(HideRecipeBook::onInitPre);
        NeoForge.EVENT_BUS.addListener(HideRecipeBook::onInitPost);
        NeoForge.EVENT_BUS.addListener(SleepScreen::onInit);
        NeoForge.EVENT_BUS.addListener(SleepScreen::onRender);
        NeoForge.EVENT_BUS.addListener(GammaLock::onInit);
        NeoForge.EVENT_BUS.addListener(GammaLock::onClosing);
        NeoForge.EVENT_BUS.addListener(ChatHistoryKeeper::onOpening);
        NeoForge.EVENT_BUS.addListener(SeamSkyRenderer::onRenderStage);
        NeoForge.EVENT_BUS.addListener(ContentFogSampler::onFog);
        NeoForge.EVENT_BUS.addListener(ContentFogSampler::onFogColor);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> ContentFogSampler.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> ContentHeatShimmer.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> ContentSeasonTint.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> SeasonClock.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> HeldSounds.tick());
        if (ContentAdAstra.active()) { AdAstraSystemMap.register(); }
        NeoForge.EVENT_BUS.addListener(ContentHeatShimmer::onStage);
        NeoForge.EVENT_BUS.addListener(EventPriority.NORMAL, true, HoldView::onFog);
        NeoForge.EVENT_BUS.addListener(HoldView::onHud);
        NeoForge.EVENT_BUS.addListener(ProspectTooltip::onTooltip);
        NeoForge.EVENT_BUS.addListener(PackTooltips::onTooltip);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, PackTooltips::onTooltipLast);
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, ClientScriptEvents::onTooltip);
        NeoForge.EVENT_BUS.addListener(ClientScriptEvents::onOpen);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> HoldView.tick());
        NeoForge.EVENT_BUS.addListener(ClientItemLocks::onTags);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> ClientWeights.tick());
        NeoForge.EVENT_BUS.addListener(WeightHud::onHud);
        NeoForge.EVENT_BUS.addListener(WeightHud::onScreen);
        NeoForge.EVENT_BUS.addListener(TagsUpdatedEvent.class, event -> {
            if (event.getUpdateCause() == TagsUpdatedEvent.UpdateCause.CLIENT_PACKET_RECEIVED && Minecraft.getInstance().getSingleplayerServer() == null) {
                ContentWeights.load();
                ContentDiet.load();
            }
        });
        NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingOut.class, event -> {
            HoldView.reset();
            CenterCard.reset();
            BossBackgrounds.reset();
            Toasts.leave();
            ContentEnvironments.clear();
            ContentSeasonTint.forget();
            SeasonClock.received(0L, 0L, Map.of());
            ClientRecipeLocks.clear();
            AnvilCosts.leave();
            ContentSkyGates.clear();
            ClientItemLocks.clear();
            ClientDiet.clear();
            ClientWeights.clear();
            ClientSyncData.clear();
            ClientStages.clear();
            SleepScreen.clear();
            ClientScripts.clearSession();
        });
        ContentClient.register(modBus);
        if (Config.worldgen.worldgenDebug()) {
            NeoForge.EVENT_BUS.addListener(ContentHardnessCheck::onLevelLoad);
            ContentHardnessCheck.watching();
        }
    }
}
