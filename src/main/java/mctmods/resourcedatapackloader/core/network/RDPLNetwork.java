package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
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
import mctmods.resourcedatapackloader.client.util.BlastHush;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.client.util.ClientReload;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.ClientStructureEnvironments;
import mctmods.resourcedatapackloader.client.util.ClientSyncData;
import mctmods.resourcedatapackloader.client.util.ClientWeights;
import mctmods.resourcedatapackloader.client.util.ContentRuleClient;
import mctmods.resourcedatapackloader.client.util.ToastFilter;
import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.dialogs.DialogTalk;
import mctmods.resourcedatapackloader.common.diet.DietSnapshot;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.environment.SeasonClock;
import mctmods.resourcedatapackloader.common.gui.ContentPortwayMenu;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.intro.ContentIntroPlay;
import mctmods.resourcedatapackloader.common.items.ContentWornContainers;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBackgroundDef;
import mctmods.resourcedatapackloader.common.scripts.ClientMessages;
import mctmods.resourcedatapackloader.common.sleeping.ContentSleep;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.config.Config;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiFunction;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class RDPLNetwork {
    private static final ResourceLocation NAME = ResourceDataPackLoader.id("main");
    private static final String VERSION = "6";
    @Nullable private static SimpleChannel channel;

    private RDPLNetwork() {}

    public static void register() {
        if (channel != null) { return; }
        channel = NetworkRegistry.newSimpleChannel(NAME, () -> VERSION, NetworkRegistry.acceptMissingOr(VERSION), NetworkRegistry.acceptMissingOr(VERSION));
        channel.messageBuilder(CardMessage.class, 0, NetworkDirection.PLAY_TO_CLIENT).encoder(CardMessage::write).decoder(CardMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { CardOverlay.show(message); } }).add();
        channel.messageBuilder(HoldMessage.class, 1, NetworkDirection.PLAY_TO_CLIENT).encoder(HoldMessage::write).decoder(HoldMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { HoldView.set(message.held(), message.warning(), message.fog(), message.backdrop(), message.font()); } }).add();
        channel.messageBuilder(NoteMessage.class, 5, NetworkDirection.PLAY_TO_CLIENT).encoder(NoteMessage::write).decoder(NoteMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { HoldView.note(message.said(), message.backdrop(), message.font()); } }).add();
        channel.messageBuilder(HushMessage.class, 6, NetworkDirection.PLAY_TO_CLIENT).encoder(HushMessage::write).decoder(HushMessage::read).consumerNetworkThread((message, context) -> {
            if (FMLEnvironment.dist == Dist.CLIENT) { BlastHush.mark(message); }
            return true;
        }).add();
        channel.messageBuilder(BossBackgroundMessage.class, 11, NetworkDirection.PLAY_TO_CLIENT).encoder(BossBackgroundMessage::write).decoder(BossBackgroundMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { BossBackgrounds.set(message); } }).add();
        channel.messageBuilder(ToastsMessage.class, 7, NetworkDirection.PLAY_TO_CLIENT).encoder(ToastsMessage::write).decoder(ToastsMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ToastFilter.receive(message.kinds(), message.hidden()); } }).add();
        channel.messageBuilder(AnvilCostsMessage.class, 10, NetworkDirection.PLAY_TO_CLIENT).encoder(AnvilCostsMessage::write).decoder(AnvilCostsMessage::read).consumerMainThread((message, context) -> AnvilCosts.show(message.cap(), message.paid(), message.lapis(), message.opening())).add();
        channel.messageBuilder(IntroPlayMessage.class, 2, NetworkDirection.PLAY_TO_CLIENT).encoder(IntroPlayMessage::write).decoder(IntroPlayMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { WorldIntroScreen.open(message.landBeingMade(), message.keys()); } }).add();
        channel.messageBuilder(IntroLandMadeMessage.class, 8, NetworkDirection.PLAY_TO_CLIENT).encoder((message, buf) -> {}).decoder(buf -> new IntroLandMadeMessage()).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { WorldIntroScreen.landMade(); } }).add();
        channel.messageBuilder(EnvironmentsMessage.class, 9, NetworkDirection.PLAY_TO_CLIENT).encoder(EnvironmentsMessage::write).decoder(EnvironmentsMessage::read).consumerMainThread((message, context) -> {
            ContentEnvironments.receive(message.active(), message.whole());
            if (FMLEnvironment.dist == Dist.CLIENT) {
                ContentRuleClient.settle();
                ContentSeasonTint.changed();
                HardnessSeeds.environmentsChanged();
            }
        }).add();
        channel.messageBuilder(IntroDoneMessage.class, 3, NetworkDirection.PLAY_TO_SERVER).encoder((message, buf) -> {}).decoder(buf -> new IntroDoneMessage()).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { ContentIntroPlay.finished(player); }
        }).add();
        channel.messageBuilder(OpenWornMessage.class, 4, NetworkDirection.PLAY_TO_SERVER).encoder((message, buf) -> {}).decoder(buf -> new OpenWornMessage()).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { ContentWornContainers.open(player); }
        }).add();
        channel.messageBuilder(PortwayFilterMessage.class, 12, NetworkDirection.PLAY_TO_SERVER).encoder(PortwayFilterMessage::write).decoder(PortwayFilterMessage::read).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null && player.containerMenu instanceof ContentPortwayMenu menu) { menu.filter(message.text()); }
        }).add();
        channel.messageBuilder(TalkMessage.class, 13, NetworkDirection.PLAY_TO_CLIENT).encoder(TalkMessage::write).decoder(TalkMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { TalkScreen.receive(message); } }).add();
        channel.messageBuilder(TalkPickMessage.class, 14, NetworkDirection.PLAY_TO_SERVER).encoder(TalkPickMessage::write).decoder(TalkPickMessage::read).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { DialogTalk.pick(player, message.index()); }
        }).add();
        channel.messageBuilder(HeartColorsMessage.class, 15, NetworkDirection.PLAY_TO_CLIENT).encoder(HeartColorsMessage::write).decoder(HeartColorsMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { HeartsHud.show(message.colors()); } }).add();
        channel.messageBuilder(GatesMessage.class, 16, NetworkDirection.PLAY_TO_CLIENT).encoder(GatesMessage::write).decoder(GatesMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ContentSkyGates.receive(message.ids()); } }).add();
        channel.messageBuilder(UnlocksMessage.class, 17, NetworkDirection.PLAY_TO_CLIENT).encoder(UnlocksMessage::write).decoder(UnlocksMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientItemLocks.receive(message.open(), message.more()); } }).add();
        channel.messageBuilder(WeightMessage.class, 18, NetworkDirection.PLAY_TO_CLIENT).encoder(WeightMessage::write).decoder(WeightMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientWeights.receive(message); } }).add();
        channel.messageBuilder(BedStateMessage.class, 19, NetworkDirection.PLAY_TO_CLIENT).encoder(BedStateMessage::write).decoder(BedStateMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { SleepScreen.receive(message.state()); } }).add();
        channel.messageBuilder(SetSpawnMessage.class, 20, NetworkDirection.PLAY_TO_SERVER).encoder((message, buf) -> {}).decoder(buf -> new SetSpawnMessage()).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { ContentSleep.setSpawnHere(player); }
        }).add();
        channel.messageBuilder(EatenMessage.class, 21, NetworkDirection.PLAY_TO_CLIENT).encoder(EatenMessage::write).decoder(EatenMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientDiet.receive(message.eaten(), message.recent()); } }).add();
        channel.messageBuilder(StructureHereMessage.class, 33, NetworkDirection.PLAY_TO_CLIENT).encoder(StructureHereMessage::write).decoder(StructureHereMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientStructureEnvironments.receive(message.names()); } }).add();
        channel.messageBuilder(SeasonClockMessage.class, 22, NetworkDirection.PLAY_TO_CLIENT).encoder(SeasonClockMessage::write).decoder(SeasonClockMessage::read).consumerMainThread((message, context) -> SeasonClock.received(message.ticks(), message.total(), message.days())).add();
        channel.messageBuilder(SyncDataMessage.class, 23, NetworkDirection.PLAY_TO_CLIENT).encoder(SyncDataMessage::write).decoder(SyncDataMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientSyncData.receive(message); } }).add();
        channel.messageBuilder(RecipeLocksMessage.class, 24, NetworkDirection.PLAY_TO_CLIENT).encoder(RecipeLocksMessage::write).decoder(RecipeLocksMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientRecipeLocks.receive(message.barred(), message.more()); } }).add();
        channel.messageBuilder(PouchRenameMessage.class, 25, NetworkDirection.PLAY_TO_SERVER).encoder(PouchRenameMessage::write).decoder(PouchRenameMessage::read).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { PouchRenameMessage.apply(player, message.name()); }
        }).add();
        channel.messageBuilder(ShadowHandMessage.class, 26, NetworkDirection.PLAY_TO_CLIENT).encoder(ShadowHandMessage::write).decoder(ShadowHandMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ShadowHandOverlay.show(message.texture(), message.ticks()); } }).add();
        channel.messageBuilder(BarMessage.class, 27, NetworkDirection.PLAY_TO_CLIENT).encoder(BarMessage::write).decoder(BarMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { HoldView.bar(message.said()); } }).add();
        channel.messageBuilder(PickBlockMessage.class, 28, NetworkDirection.PLAY_TO_SERVER).encoder(PickBlockMessage::write).decoder(PickBlockMessage::read).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { PickBlockMessage.apply(player, message.pos()); }
        }).add();
        channel.messageBuilder(KeyPressMessage.class, 29, NetworkDirection.PLAY_TO_SERVER).encoder(KeyPressMessage::write).decoder(KeyPressMessage::read).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { KeyPressMessage.receive(player, message.id()); }
        }).add();
        channel.messageBuilder(ScriptSendMessage.class, 31, NetworkDirection.PLAY_TO_SERVER).encoder(ScriptSendMessage::write).decoder(ScriptSendMessage::read).consumerMainThread((message, context) -> {
            ServerPlayer player = context.get().getSender();
            if (player != null) { ClientMessages.receive(player, message.name(), message.json()); }
        }).add();
        channel.messageBuilder(StageTagsMessage.class, 30, NetworkDirection.PLAY_TO_CLIENT).encoder(StageTagsMessage::write).decoder(StageTagsMessage::read).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientStages.receive(message.tags()); } }).add();
        channel.messageBuilder(ReloadMessage.class, 32, NetworkDirection.PLAY_TO_CLIENT).encoder((message, buf) -> {}).decoder(buf -> new ReloadMessage()).consumerMainThread((message, context) -> { if (FMLEnvironment.dist == Dist.CLIENT) { ClientReload.run(); } }).add();
    }

    public static void sendReload(MinecraftServer server) {
        if (Config.content.vanillaClients()) { return; }
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            if (server.isDedicatedServer() || !server.isSingleplayerOwner(player.getGameProfile())) { toPlayer(player, new ReloadMessage()); }
        }
    }

    public static boolean sendSyncData(ServerPlayer player, SyncDataMessage message) { return !Config.content.vanillaClients() && toPlayer(player, message); }

    public static void sendSeasonClock(ServerPlayer player, long ticks, long total, Map<ResourceLocation, Long> days) { toPlayer(player, new SeasonClockMessage(ticks, total, days)); }

    public static void setSpawnHere() { if (channel != null) { channel.sendToServer(new SetSpawnMessage()); } }

    public static void sendBedState(ServerPlayer player, byte state) { toPlayer(player, new BedStateMessage(state)); }

    public static void openWorn() { if (channel != null) { channel.sendToServer(new OpenWornMessage()); } }

    public static void portwayFilter(String text) { if (channel != null) { channel.sendToServer(new PortwayFilterMessage(text)); } }

    public static void renamePouch(String name) { if (channel != null) { channel.sendToServer(new PouchRenameMessage(name)); } }

    public static void pickBlock(BlockPos pos) { if (channel != null) { channel.sendToServer(new PickBlockMessage(pos)); } }

    public static void pressKey(String id) { if (channel != null) { channel.sendToServer(new KeyPressMessage(id)); } }

    public static void sendScript(String name, String json) { if (channel != null) { channel.sendToServer(new ScriptSendMessage(name, json)); } }

    public static boolean sendStages(ServerPlayer player, Collection<String> tags) { return toPlayer(player, new StageTagsMessage(List.copyOf(tags))); }

    private static <MSG> boolean toPlayer(ServerPlayer player, MSG message) {
        if (channel == null || !reaches(player)) { return false; }
        channel.send(PacketDistributor.PLAYER.with(() -> player), message);
        return true;
    }

    public static void sendHold(ServerPlayer player, boolean held, String warning, boolean fog) { toPlayer(player, new HoldMessage(held, warning, fog, Says.panel(), Says.font())); }

    public static boolean sendBar(ServerPlayer player, String said) { return toPlayer(player, new BarMessage(said)); }

    public static boolean sendNote(ServerPlayer player, String said) { return toPlayer(player, new NoteMessage(said, Says.panel(), Says.font())); }

    public static boolean hush(ServerPlayer player, double x, double y, double z) { return toPlayer(player, new HushMessage(x, y, z)); }

    public static void playIntro(ServerPlayer player, boolean landBeingMade, List<ResourceLocation> keys) { toPlayer(player, new IntroPlayMessage(landBeingMade, keys)); }

    public static void introLandMade(ServerPlayer player) { toPlayer(player, new IntroLandMadeMessage()); }

    public static void sendBossBackground(ServerPlayer player, UUID bar, @Nullable BossBackgroundDef background) {
        if (background == null) { toPlayer(player, new BossBackgroundMessage(bar, "", 0, 0, 0, 0)); }
        else { toPlayer(player, new BossBackgroundMessage(bar, background.texture(), background.width(), background.height(), background.x(), background.y())); }
    }

    public static void sendToasts(ServerPlayer player, int kinds, List<String> hidden) { toPlayer(player, new ToastsMessage(kinds, hidden)); }

    public static void sendAnvilCosts(ServerPlayer player) { toPlayer(player, new AnvilCostsMessage(AnvilCosts.servedCap(), AnvilCosts.servedPaid(), AnvilCosts.servedLapis(), AnvilCosts.servedOpening())); }

    public static void introDone() { if (channel != null) { channel.sendToServer(new IntroDoneMessage()); } }

    public static boolean reaches(ServerPlayer player) { return channel != null && !NetworkHooks.isVanillaConnection(player.connection.connection) && channel.isRemotePresent(player.connection.connection); }

    public static void sendCard(ServerPlayer player, CardMessage card) { toPlayer(player, card); }

    public static void sendTalk(ServerPlayer player, TalkMessage talk) { toPlayer(player, talk); }

    public static void sendTalkPick(int index) { if (channel != null) { channel.sendToServer(new TalkPickMessage(index)); } }

    public static void sendHeartColors(ServerPlayer player) { toPlayer(player, new HeartColorsMessage(ContentHearts.colors())); }

    public static void sendGates(ServerPlayer player, Set<String> open) { toPlayer(player, new GatesMessage(List.copyOf(open))); }

    public static boolean sendUnlocks(ServerPlayer player, Set<String> open) { return sendChunks(player, open, UnlocksMessage::new); }

    public static boolean sendRecipeLocks(ServerPlayer player, Set<String> barred) { return sendChunks(player, barred, RecipeLocksMessage::new); }

    private static <M> boolean sendChunks(ServerPlayer player, Set<String> all, BiFunction<List<String>, Boolean, M> message) {
        List<List<String>> parts = StringListCodec.chunks(all);
        boolean sent = false;
        for (int i = 0; i < parts.size(); i++) { sent = toPlayer(player, message.apply(parts.get(i), i < parts.size() - 1)); }
        return sent;
    }

    public static void sendShadowHand(ServerPlayer player, String texture, int ticks) { toPlayer(player, new ShadowHandMessage(texture, ticks)); }

    public static void sendEaten(ServerPlayer player, DietSnapshot diet) { toPlayer(player, new EatenMessage(List.copyOf(diet.eaten()), diet.recent())); }

    public static void sendStructureHere(ServerPlayer player, Collection<String> names) { toPlayer(player, new StructureHereMessage(List.copyOf(names))); }

    public static boolean sendWeight(ServerPlayer player, int total, int limit, int tier, boolean exempt) { return toPlayer(player, new WeightMessage(total, limit, tier, exempt)); }

    public static void sendEnvironments(ServerPlayer player, EnvironmentsMessage environments) { toPlayer(player, environments); }
}
