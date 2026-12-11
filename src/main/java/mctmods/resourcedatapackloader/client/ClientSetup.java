package mctmods.resourcedatapackloader.client;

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
import mctmods.resourcedatapackloader.client.gui.hud.ShadowHandOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.ProspectTooltip;
import mctmods.resourcedatapackloader.client.gui.hud.WeightHud;
import mctmods.resourcedatapackloader.client.integration.adastra.AdAstraSystemMap;
import mctmods.resourcedatapackloader.client.models.bedrock.BedrockModels;
import mctmods.resourcedatapackloader.client.renderer.WornContainers;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentFogSampler;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentHeatShimmer;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSeasonTint;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSkyGates;
import mctmods.resourcedatapackloader.client.renderer.sky.SeamSkyRenderer;
import mctmods.resourcedatapackloader.client.util.ChatHistoryKeeper;
import mctmods.resourcedatapackloader.client.util.ClientBlockPick;
import mctmods.resourcedatapackloader.client.util.ClientCommands;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientPotionSprint;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.client.util.ClientSyncData;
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
import mctmods.resourcedatapackloader.common.enchantments.EnchantmentEvents;
import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.common.generators.Generators;
import mctmods.resourcedatapackloader.common.scripts.ScriptHooks;
import mctmods.resourcedatapackloader.common.util.messages.Toasts;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.integration.adastra.ContentAdAstra;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TagsUpdatedEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;

public class ClientSetup {
    public static void pouchKeys() {
        MinecraftForge.EVENT_BUS.addListener(PouchKey::tick);
        MinecraftForge.EVENT_BUS.addListener(PouchKey::screen);
    }

    public static void clientHooks(IEventBus modBus) {
        Generators.assets();
        ScriptHooks.clientThread(() -> Minecraft.getInstance().isSameThread());
        modBus.addListener((RegisterClientReloadListenersEvent held) -> held.registerReloadListener(FaceCacheReset.INSTANCE));
        modBus.addListener((RegisterClientReloadListenersEvent held) -> held.registerReloadListener((ResourceManagerReloadListener) manager -> BedrockModels.reload()));
        modBus.addListener(WornContainers::onLayers);
        modBus.addListener((RegisterGuiOverlaysEvent event) -> event.registerBelow(VanillaGuiOverlay.CHAT_PANEL.id(), "pregen_bar", HoldView::drawBar));
        MinecraftForge.EVENT_BUS.addListener(ShadowHandOverlay::onClientTick);
        MinecraftForge.EVENT_BUS.addListener(ShadowHandOverlay::onHud);
        MinecraftForge.EVENT_BUS.addListener(ClientPotionSprint::onInput);
        MinecraftForge.EVENT_BUS.addListener(ClientBlockPick::onInput);
        MinecraftForge.EVENT_BUS.addListener(EnchantmentEvents::clientTick);
        MinecraftForge.EVENT_BUS.addListener(ClientCommands::register);
        MinecraftForge.EVENT_BUS.addListener(ContentWorldScreen::onScreenInit);
        MinecraftForge.EVENT_BUS.addListener(ToastFilter::onToastAdd);
        MinecraftForge.EVENT_BUS.addListener(BossBackgrounds::onBar);
        MinecraftForge.EVENT_BUS.addListener(CardOverlay::onClientTick);
        MinecraftForge.EVENT_BUS.addListener(CardOverlay::onHud);
        MinecraftForge.EVENT_BUS.addListener(CardOverlay::onScreen);
        MinecraftForge.EVENT_BUS.addListener(HeartsHud::onHealth);
        MinecraftForge.EVENT_BUS.addListener(CenterCard::onClientTick);
        MinecraftForge.EVENT_BUS.addListener(CenterCard::onLevelUnload);
        MinecraftForge.EVENT_BUS.addListener(CenterCard::onHud);
        MinecraftForge.EVENT_BUS.addListener(PackOptionsButton::onInit);
        MinecraftForge.EVENT_BUS.addListener(PackOptionsButton::onRenderPre);
        MinecraftForge.EVENT_BUS.addListener(PackOptionsButton::onRenderPost);
        MinecraftForge.EVENT_BUS.addListener(HideRecipeBook::onInitPre);
        MinecraftForge.EVENT_BUS.addListener(HideRecipeBook::onInitPost);
        MinecraftForge.EVENT_BUS.addListener(SleepScreen::onInit);
        MinecraftForge.EVENT_BUS.addListener(SleepScreen::onRenderPost);
        MinecraftForge.EVENT_BUS.addListener(GammaLock::onInit);
        MinecraftForge.EVENT_BUS.addListener(ChatHistoryKeeper::onOpening);
        MinecraftForge.EVENT_BUS.addListener(SeamSkyRenderer::onRenderStage);
        MinecraftForge.EVENT_BUS.addListener(ContentFogSampler::onFog);
        MinecraftForge.EVENT_BUS.addListener(ContentFogSampler::onTick);
        MinecraftForge.EVENT_BUS.addListener(ContentFogSampler::onFogColor);
        MinecraftForge.EVENT_BUS.addListener(ContentSeasonTint::onTick);
        MinecraftForge.EVENT_BUS.addListener(SeasonClock::onClientTick);
        if (ContentAdAstra.active()) { AdAstraSystemMap.register(); }
        MinecraftForge.EVENT_BUS.addListener(HeldSounds::onTick);
        MinecraftForge.EVENT_BUS.addListener(ContentHeatShimmer::onTick);
        MinecraftForge.EVENT_BUS.addListener(ContentHeatShimmer::onStage);
        MinecraftForge.EVENT_BUS.addListener(EventPriority.NORMAL, true, HoldView::onFog);
        MinecraftForge.EVENT_BUS.addListener(HoldView::onHud);
        MinecraftForge.EVENT_BUS.addListener(ProspectTooltip::onTooltip);
        MinecraftForge.EVENT_BUS.addListener(PackTooltips::onTooltip);
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, PackTooltips::onTooltipLast);
        MinecraftForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent event) -> { if (event.phase == TickEvent.Phase.END) { HoldView.tick(); } });
        MinecraftForge.EVENT_BUS.addListener(ClientItemLocks::onTags);
        MinecraftForge.EVENT_BUS.addListener(ClientWeights::onTick);
        MinecraftForge.EVENT_BUS.addListener(ClientWeights::onJump);
        MinecraftForge.EVENT_BUS.addListener(WeightHud::onHud);
        MinecraftForge.EVENT_BUS.addListener(WeightHud::onScreen);
        MinecraftForge.EVENT_BUS.addListener((TagsUpdatedEvent event) -> { if (event.getUpdateCause() == TagsUpdatedEvent.UpdateCause.CLIENT_PACKET_RECEIVED && Minecraft.getInstance().getSingleplayerServer() == null) { ContentDiet.load(); } });
        MinecraftForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> {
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
            SleepScreen.clear();
        });
        ContentClient.register(modBus);
        if (Config.worldgen.worldgenDebug()) {
            MinecraftForge.EVENT_BUS.addListener(ContentHardnessCheck::onLevelLoad);
            ContentHardnessCheck.watching();
        }
    }
}
