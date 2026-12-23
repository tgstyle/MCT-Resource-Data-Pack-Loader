package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.client.gui.SleepScreen;
import mctmods.resourcedatapackloader.client.gui.TalkScreen;
import mctmods.resourcedatapackloader.client.gui.hud.BossBackgrounds;
import mctmods.resourcedatapackloader.client.gui.hud.CardOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.HeartsHud;
import mctmods.resourcedatapackloader.client.gui.hud.HoldView;
import mctmods.resourcedatapackloader.client.gui.hud.ShadowHandOverlay;
import mctmods.resourcedatapackloader.client.gui.intro.WorldIntroScreen;
import mctmods.resourcedatapackloader.client.renderer.HardnessSeeds;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSeasonTint;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSkyGates;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.client.util.ClientReload;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.ClientStructureEnvironments;
import mctmods.resourcedatapackloader.client.util.ClientSyncData;
import mctmods.resourcedatapackloader.client.util.ClientViewerHides;
import mctmods.resourcedatapackloader.client.util.ClientWeights;
import mctmods.resourcedatapackloader.client.util.ToastFilter;
import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.diet.DietSnapshot;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.common.gui.ContentPortwayMenu;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.items.ContentWornContainers;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBackgroundDef;
import mctmods.resourcedatapackloader.common.rules.ContentRuleSwitch;
import mctmods.resourcedatapackloader.common.scripts.ClientMessages;
import mctmods.resourcedatapackloader.common.sleeping.ContentSleep;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.weights.WeightStacks;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.util.LineSalt;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class RDPLNetwork {
    private static final String VERSION = "3";

    private RDPLNetwork() {}

    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(VERSION).optional();
        registrar.playToClient(CardMessage.TYPE, CardMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { CardOverlay.show(message); } });
        registrar.playToClient(HoldMessage.TYPE, HoldMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { HoldView.set(message.held(), message.warning(), message.fog(), message.backdrop(), message.font()); } });
        registrar.playToClient(NoteMessage.TYPE, NoteMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { HoldView.note(message.said(), message.backdrop(), message.font()); } });
        registrar.playToClient(BarMessage.TYPE, BarMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { HoldView.bar(message.said()); } });
        registrar.playToClient(BossBackgroundMessage.TYPE, BossBackgroundMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { BossBackgrounds.set(message); } });
        registrar.playToClient(ToastsMessage.TYPE, ToastsMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ToastFilter.receive(message.kinds(), message.hidden()); } });
        registrar.playToClient(AnvilCostsMessage.TYPE, AnvilCostsMessage.CODEC, (message, _) -> AnvilCosts.show(message.cap(), ints(message.paid()), ints(message.lapis()), message.opening()));
        registrar.playToClient(HeartColorsMessage.TYPE, HeartColorsMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { HeartsHud.show(ints(message.colors())); } });
        registrar.playToClient(GatesMessage.TYPE, GatesMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ContentSkyGates.receive(message.open()); } });
        registrar.playToClient(IntroPlayMessage.TYPE, IntroPlayMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { WorldIntroScreen.open(message.landBeingMade(), message.keys()); } });
        registrar.playToClient(IntroLandMadeMessage.TYPE, IntroLandMadeMessage.CODEC, (_, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { WorldIntroScreen.landMade(); } });
        registrar.playToClient(EnvironmentsMessage.TYPE, EnvironmentsMessage.CODEC, (message, context) -> {
            ContentEnvironments.receive(message.active(), message.whole());
            ContentRuleSwitch.settle(context.player().level());
            if (FMLEnvironment.getDist() == Dist.CLIENT) {
                ContentSeasonTint.changed();
                HardnessSeeds.environmentsChanged();
            }
        });
        registrar.playToClient(SeasonClockMessage.TYPE, SeasonClockMessage.CODEC, (message, _) -> SeasonClock.received(message.ticks(), message.total(), message.days()));
        registrar.playToServer(IntroDoneMessage.TYPE, IntroDoneMessage.CODEC, (_, context) -> { if (context.player() instanceof ServerPlayer player) { ContentIntroPlay.finished(player); } });
        registrar.playToServer(OpenWornMessage.TYPE, OpenWornMessage.CODEC, (_, context) -> { if (context.player() instanceof ServerPlayer player) { ContentWornContainers.open(player); } });
        registrar.playToServer(PortwayFilterMessage.TYPE, PortwayFilterMessage.CODEC, (message, context) -> { if (context.player() instanceof ServerPlayer player && player.containerMenu instanceof ContentPortwayMenu menu) { menu.filter(message.text()); } });
        registrar.playToClient(TalkMessage.TYPE, TalkMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { TalkScreen.receive(message); } });
        registrar.playToServer(TalkPickMessage.TYPE, TalkPickMessage.CODEC, (message, context) -> { if (context.player() instanceof ServerPlayer player) { DialogTalk.pick(player, message.index()); } });
        registrar.playToClient(UnlocksMessage.TYPE, UnlocksMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientItemLocks.receive(message.open(), message.more()); } });
        registrar.playToClient(EatenMessage.TYPE, EatenMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientDiet.receive(message.eaten(), message.recent()); } });
        registrar.playToClient(StructureHereMessage.TYPE, StructureHereMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientStructureEnvironments.receive(message.names()); } });
        registrar.playToClient(WeightMessage.TYPE, WeightMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientWeights.receive(message); } });
        registrar.playToClient(WeightFloorsMessage.TYPE, WeightFloorsMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { WeightStacks.receiveFloors(message.floors()); } });
        registrar.playToClient(BedStateMessage.TYPE, BedStateMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { SleepScreen.receive(message.state()); } });
        registrar.playToServer(SetSpawnMessage.TYPE, SetSpawnMessage.CODEC, (_, context) -> { if (context.player() instanceof ServerPlayer player) { ContentSleep.setSpawnHere(player); } });
        registrar.playToClient(SyncDataMessage.TYPE, SyncDataMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientSyncData.receive(message); } });
        registrar.playToClient(RecipeLocksMessage.TYPE, RecipeLocksMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientRecipeLocks.receive(message.barred(), message.more()); } });
        registrar.playToClient(ViewerHidesMessage.TYPE, ViewerHidesMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientViewerHides.receive(message.recipes(), message.displays()); } });
        registrar.playToServer(PouchRenameMessage.TYPE, PouchRenameMessage.CODEC, (message, context) -> { if (context.player() instanceof ServerPlayer player) { PouchRenameMessage.apply(player, message.name()); } });
        registrar.playToClient(ShadowHandMessage.TYPE, ShadowHandMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ShadowHandOverlay.show(message.texture(), message.ticks()); } });
        registrar.playToServer(KeyPressMessage.TYPE, KeyPressMessage.CODEC, (message, context) -> { if (context.player() instanceof ServerPlayer player) { KeyPressMessage.receive(player, message.id()); } });
        registrar.playToServer(ScriptSendMessage.TYPE, ScriptSendMessage.CODEC, (message, context) -> { if (context.player() instanceof ServerPlayer player) { ClientMessages.receive(player, message.name(), message.json()); } });
        registrar.playToClient(StageTagsMessage.TYPE, StageTagsMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientStages.receive(message.tags()); } });
        registrar.playToClient(ReloadMessage.TYPE, ReloadMessage.CODEC, (_, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { ClientReload.run(); } });
        LineSalt.register(registrar);
    }

    public static void sendReload(MinecraftServer server) {
        if (Config.content.vanillaClients()) { return; }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (server.isDedicatedServer() || !server.isSingleplayerOwner(player.nameAndId())) { send(player, new ReloadMessage()); }
        }
    }

    public static boolean sendSyncData(ServerPlayer player, SyncDataMessage message) { return !Config.content.vanillaClients() && send(player, message); }

    public static void setSpawnHere() { ClientPacketDistributor.sendToServer(new SetSpawnMessage()); }

    public static void sendBedState(ServerPlayer player, int state) { send(player, new BedStateMessage(state)); }

    public static void openWorn() { ClientPacketDistributor.sendToServer(new OpenWornMessage()); }

    public static void portwayFilter(String text) { ClientPacketDistributor.sendToServer(new PortwayFilterMessage(text)); }

    public static void renamePouch(String name) { ClientPacketDistributor.sendToServer(new PouchRenameMessage(name)); }

    public static void pressKey(String id) { ClientPacketDistributor.sendToServer(new KeyPressMessage(id)); }

    public static void sendScript(String name, String json) { ClientPacketDistributor.sendToServer(new ScriptSendMessage(name, json)); }

    public static boolean sendStages(ServerPlayer player, Collection<String> tags) { return send(player, new StageTagsMessage(StringListCodec.capped(tags))); }

    private static boolean send(ServerPlayer player, CustomPacketPayload payload) {
        if (!player.connection.hasChannel(payload.type())) { return false; }
        PacketDistributor.sendToPlayer(player, payload);
        return true;
    }

    public static void sendHold(ServerPlayer player, boolean held, String warning, boolean fog) { send(player, new HoldMessage(held, warning, fog, Says.panel(), Says.font())); }

    public static boolean sendNote(ServerPlayer player, String said) { return send(player, new NoteMessage(said, Says.panel(), Says.font())); }

    public static boolean sendBar(ServerPlayer player, String said) { return send(player, new BarMessage(said)); }

    public static void playIntro(ServerPlayer player, boolean landBeingMade, List<Identifier> keys) { send(player, new IntroPlayMessage(landBeingMade, keys)); }

    public static void introLandMade(ServerPlayer player) { send(player, new IntroLandMadeMessage()); }

    public static void sendBossBackground(ServerPlayer player, UUID bar, @Nullable BossBackgroundDef background) {
        if (background == null) { send(player, new BossBackgroundMessage(bar, "", 0, 0, 0, 0)); }
        else { send(player, new BossBackgroundMessage(bar, background.texture(), background.width(), background.height(), background.x(), background.y())); }
    }

    public static void sendToasts(ServerPlayer player, int kinds, List<String> hidden) { send(player, new ToastsMessage(kinds, StringListCodec.capped(hidden))); }

    public static void sendAnvilCosts(ServerPlayer player) { send(player, new AnvilCostsMessage(AnvilCosts.servedCap(), boxed(AnvilCosts.servedPaid()), boxed(AnvilCosts.servedLapis()), AnvilCosts.servedOpening())); }

    public static void sendHeartColors(ServerPlayer player) { send(player, new HeartColorsMessage(boxed(ContentHearts.colors()))); }

    public static void sendGates(ServerPlayer player, Set<String> open) { send(player, new GatesMessage(StringListCodec.capped(open))); }

    public static boolean sendUnlocks(ServerPlayer player, Set<String> open) { return sendChunks(player, open, UnlocksMessage::new); }

    public static boolean sendRecipeLocks(ServerPlayer player, Set<String> barred) { return sendChunks(player, barred, RecipeLocksMessage::new); }

    private static boolean sendChunks(ServerPlayer player, Set<String> all, BiFunction<List<String>, Boolean, CustomPacketPayload> message) {
        List<List<String>> parts = StringListCodec.chunks(all);
        boolean sent = false;
        for (int i = 0; i < parts.size(); i++) { sent = send(player, message.apply(parts.get(i), i < parts.size() - 1)); }
        return sent;
    }

    public static void sendViewerHides(ServerPlayer player, ViewerHidesMessage hides) { send(player, hides); }

    public static void sendShadowHand(ServerPlayer player, String texture, int ticks) { send(player, new ShadowHandMessage(texture, ticks)); }

    public static void sendEaten(ServerPlayer player, DietSnapshot diet) { send(player, new EatenMessage(StringListCodec.capped(diet.eaten()), diet.recent())); }

    public static void sendStructureHere(ServerPlayer player, Collection<String> names) { send(player, new StructureHereMessage(StringListCodec.capped(names))); }

    public static boolean sendWeight(ServerPlayer player, int total, int limit, int tier, boolean exempt) { return send(player, new WeightMessage(total, limit, tier, exempt)); }

    public static void sendWeightFloors(ServerPlayer player, Map<Item, Integer> floors) { send(player, new WeightFloorsMessage(floors)); }

    private static List<Integer> boxed(int[] values) { return Arrays.stream(values).boxed().toList(); }

    private static int[] ints(List<Integer> values) { return values.stream().mapToInt(Integer::intValue).toArray(); }

    public static void introDone() { ClientPacketDistributor.sendToServer(new IntroDoneMessage()); }

    public static boolean reaches(ServerPlayer player) { return player.connection.hasChannel(CardMessage.TYPE); }

    public static void sendCard(ServerPlayer player, CardMessage card) { send(player, card); }

    public static void sendTalk(ServerPlayer player, TalkMessage talk) { send(player, talk); }

    public static void sendTalkPick(int index) { ClientPacketDistributor.sendToServer(new TalkPickMessage(index)); }

    public static void sendSeasonClock(ServerPlayer player, long ticks, long total, Map<Identifier, Long> days) { send(player, new SeasonClockMessage(ticks, total, days)); }

    public static void sendEnvironments(ServerPlayer player, EnvironmentsMessage environments) { send(player, environments); }
}
