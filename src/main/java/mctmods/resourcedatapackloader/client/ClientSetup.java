package mctmods.resourcedatapackloader.client;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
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
import mctmods.resourcedatapackloader.client.gui.hud.PackTooltips;
import mctmods.resourcedatapackloader.client.gui.hud.ProspectTooltip;
import mctmods.resourcedatapackloader.client.gui.hud.ShadowHandOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.WeightHud;
import mctmods.resourcedatapackloader.client.renderer.WornContainers;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentFogSampler;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentHeatShimmer;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSeasonTint;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSkyGates;
import mctmods.resourcedatapackloader.client.renderer.sky.SeamSkyRenderer;
import mctmods.resourcedatapackloader.client.particle.FireworkBurstParticle;
import mctmods.resourcedatapackloader.client.util.ChatHistoryKeeper;
import mctmods.resourcedatapackloader.client.util.ClientCommands;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientPotionSprint;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.client.util.ClientSyncData;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientWeights;
import mctmods.resourcedatapackloader.client.util.ContentClient;
import mctmods.resourcedatapackloader.client.util.ContentHardnessCheck;
import mctmods.resourcedatapackloader.client.util.FaceCacheReset;
import mctmods.resourcedatapackloader.client.util.HeldSounds;
import mctmods.resourcedatapackloader.client.util.PouchKey;
import mctmods.resourcedatapackloader.client.util.ToastFilter;
import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.diet.ContentDiet;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.common.fireworks.FireworkParticles;
import mctmods.resourcedatapackloader.common.sleeping.ContentSleep;
import mctmods.resourcedatapackloader.common.util.messages.Toasts;
import mctmods.resourcedatapackloader.core.config.Config;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.TagsUpdatedEvent;

public class ClientSetup {
    public static void registerPouchKeys() {
        NeoForge.EVENT_BUS.addListener(PouchKey::tick);
        NeoForge.EVENT_BUS.addListener(PouchKey::screen);
    }

    public static void registerClient(IEventBus modBus) {
        modBus.addListener((AddClientReloadListenersEvent held) -> held.addListener(ResourceDataPackLoader.id("face_cache_reset"), FaceCacheReset.INSTANCE));
        modBus.addListener((RegisterParticleProvidersEvent held) -> held.registerSpecial(FireworkParticles.BURST_ITEM.get(), new FireworkBurstParticle.Provider()));
        modBus.addListener((RegisterParticleProvidersEvent held) -> held.registerSpecial(FireworkParticles.BURST_TEXTURE.get(), new FireworkBurstParticle.TextureProvider()));
        modBus.addListener(WornContainers::onLayers);
        modBus.addListener(WornContainers::register);
        NeoForge.EVENT_BUS.addListener(ShadowHandOverlay::onClientTick);
        NeoForge.EVENT_BUS.addListener(ShadowHandOverlay::onHud);
        NeoForge.EVENT_BUS.addListener(ClientPotionSprint::onInput);
        NeoForge.EVENT_BUS.addListener(ClientCommands::register);
        NeoForge.EVENT_BUS.addListener(ToastFilter::onToastAdd);
        NeoForge.EVENT_BUS.addListener(ContentWorldScreen::onScreenInit);
        NeoForge.EVENT_BUS.addListener(BossBackgrounds::onBar);
        NeoForge.EVENT_BUS.addListener(CardOverlay::onClientTick);
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAbove(VanillaGuiLayers.PLAYER_HEALTH, ResourceDataPackLoader.id("hearts"), HeartsHud::onLayer));
        NeoForge.EVENT_BUS.addListener(HeartsHud::onPre);
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAbove(VanillaGuiLayers.HOTBAR, ResourceDataPackLoader.id("weight"), WeightHud::onLayer));
        NeoForge.EVENT_BUS.addListener(WeightHud::onScreen);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> ClientWeights.tick());
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAboveAll(ResourceDataPackLoader.id("cards"), CardOverlay::onLayer));
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerAboveAll(ResourceDataPackLoader.id("center_cards"), CenterCard::onLayer));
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
        NeoForge.EVENT_BUS.addListener(ChatHistoryKeeper::onOpening);
        NeoForge.EVENT_BUS.addListener(SeamSkyRenderer::onRenderStage);
        NeoForge.EVENT_BUS.addListener(ContentFogSampler::onFog);
        NeoForge.EVENT_BUS.addListener(ContentFogSampler::onFogColor);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> ContentFogSampler.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> ContentHeatShimmer.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> ContentSeasonTint.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> SeasonClock.tick());
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> HeldSounds.tick());
        NeoForge.EVENT_BUS.addListener(ContentHeatShimmer::onAfterLevel);
        NeoForge.EVENT_BUS.addListener(HoldView::onFog);
        NeoForge.EVENT_BUS.addListener(HoldView::onHud);
        modBus.addListener((RegisterGuiLayersEvent held) -> held.registerBelow(VanillaGuiLayers.CHAT, ResourceDataPackLoader.id("pregen_bar"), HoldView::onBar));
        NeoForge.EVENT_BUS.addListener(ProspectTooltip::onTooltip);
        NeoForge.EVENT_BUS.addListener(PackTooltips::onTooltip);
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, _ -> HoldView.tick());
        NeoForge.EVENT_BUS.addListener(ClientItemLocks::onTags);
        NeoForge.EVENT_BUS.addListener(TagsUpdatedEvent.ClientPacketReceived.class, _ -> { if (Minecraft.getInstance().getSingleplayerServer() == null) { ContentDiet.load(); } });
        NeoForge.EVENT_BUS.addListener(ClientPlayerNetworkEvent.LoggingOut.class, _ -> {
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
            ClientSyncData.clear();
            ClientWeights.clear();
            SleepScreen.receive(ContentSleep.HIDDEN);
        });
        ContentClient.register(modBus);
        if (Config.worldgen.worldgenDebug()) {
            NeoForge.EVENT_BUS.addListener(ContentHardnessCheck::onLevelLoad);
            ContentHardnessCheck.watching();
        }
    }
}
