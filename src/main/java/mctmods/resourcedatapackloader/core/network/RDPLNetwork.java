package mctmods.resourcedatapackloader.core.network;

import mctmods.resourcedatapackloader.client.gui.SleepScreen;
import mctmods.resourcedatapackloader.client.gui.TalkScreen;
import mctmods.resourcedatapackloader.client.gui.hud.BossBackgrounds;
import mctmods.resourcedatapackloader.client.gui.hud.CardOverlay;
import mctmods.resourcedatapackloader.client.gui.hud.HeartsHud;
import mctmods.resourcedatapackloader.client.gui.hud.HoldView;
import mctmods.resourcedatapackloader.client.gui.hud.ShadowHandOverlay;
import mctmods.resourcedatapackloader.client.gui.intro.IntroLandMadeHandler;
import mctmods.resourcedatapackloader.client.gui.intro.IntroPlayHandler;
import mctmods.resourcedatapackloader.client.renderer.FireworkBurstParticle;
import mctmods.resourcedatapackloader.client.renderer.sky.ContentSkyGates;
import mctmods.resourcedatapackloader.client.util.ClientClaims;
import mctmods.resourcedatapackloader.client.util.ClientDiet;
import mctmods.resourcedatapackloader.client.util.ClientItemLocks;
import mctmods.resourcedatapackloader.client.util.ClientRecipeLocks;
import mctmods.resourcedatapackloader.client.util.ClientReload;
import mctmods.resourcedatapackloader.client.util.ClientStages;
import mctmods.resourcedatapackloader.client.util.ClientStructureEnvironments;
import mctmods.resourcedatapackloader.client.util.ClientSyncData;
import mctmods.resourcedatapackloader.client.util.ClientWeights;
import mctmods.resourcedatapackloader.common.anvils.AnvilCosts;
import mctmods.resourcedatapackloader.common.diet.DietSnapshot;
import mctmods.resourcedatapackloader.common.hearts.ContentHearts;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.BossBackgroundDef;
import mctmods.resourcedatapackloader.common.pregen.ContentPregen;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.config.Config;
import mctmods.resourcedatapackloader.core.network.handler.AbstractClientMessageHandler;
import mctmods.resourcedatapackloader.core.network.handler.IdleHandler;
import mctmods.resourcedatapackloader.core.network.world.ColumnMessage;
import mctmods.resourcedatapackloader.core.network.world.CubeBlockChangeMessage;
import mctmods.resourcedatapackloader.core.network.world.CubesMessage;
import mctmods.resourcedatapackloader.core.network.world.HeightMapUpdateMessage;
import mctmods.resourcedatapackloader.core.network.world.MultipartDescMessage;
import mctmods.resourcedatapackloader.core.network.world.RubicWorldDataMessage;
import mctmods.resourcedatapackloader.core.network.world.UnloadColumnMessage;
import mctmods.resourcedatapackloader.core.network.world.UnloadCubeMessage;
import mctmods.resourcedatapackloader.core.util.SideUtils;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public final class RDPLNetwork {
    public static final String CHANNEL = "rdpl";
    private static final double NEAR_SQ = 1024.0;
    private static SimpleNetworkWrapper channel;
    private static byte packetId;

    private RDPLNetwork() {}

    public static void register() {
        if (channel != null) { return; }
        channel = NetworkRegistry.INSTANCE.newSimpleChannel(CHANNEL);
        registerClient(() -> IntroPlayHandler.class, IntroPlayMessage.class);
        registerClient(() -> IntroLandMadeHandler.class, IntroLandMadeMessage.class);
        registerMessage(IntroDoneMessage.Handler.class, IntroDoneMessage.class);
        registerMessage(PouchKeyMessage.Handler.class, PouchKeyMessage.class);
        registerClient(() -> CardOverlay.Handler.class, CardMessage.class);
        registerMessage(HardnessSaltMessage.Handler.class, HardnessSaltMessage.class);
        registerClient(() -> HoldView.Handler.class, HoldMessage.class);
        registerClient(() -> HoldView.NoteHandler.class, NoteMessage.class);
        registerMessage(CubesMessage.Handler.class, CubesMessage.class);
        registerMessage(ColumnMessage.Handler.class, ColumnMessage.class);
        registerMessage(UnloadColumnMessage.Handler.class, UnloadColumnMessage.class);
        registerMessage(UnloadCubeMessage.Handler.class, UnloadCubeMessage.class);
        registerMessage(CubeBlockChangeMessage.Handler.class, CubeBlockChangeMessage.class);
        registerMessage(RubicWorldDataMessage.Handler.class, RubicWorldDataMessage.class);
        registerMessage(HeightMapUpdateMessage.Handler.class, HeightMapUpdateMessage.class);
        registerMessage(ToastsMessage.Handler.class, ToastsMessage.class);
        registerMessage(EnvironmentsMessage.Handler.class, EnvironmentsMessage.class);
        registerClient(() -> BossBackgrounds.Handler.class, BossBackgroundMessage.class);
        registerMessage(MultipartDescMessage.Handler.class, MultipartDescMessage.class);
        registerMessage(AnvilCostsMessage.Handler.class, AnvilCostsMessage.class);
        registerMessage(PortwayFilterMessage.Handler.class, PortwayFilterMessage.class);
        registerClient(() -> TalkScreen.Handler.class, TalkMessage.class);
        registerMessage(TalkPickMessage.Handler.class, TalkPickMessage.class);
        registerClient(() -> HeartsHud.Handler.class, HeartColorsMessage.class);
        registerClient(() -> ContentSkyGates.Handler.class, GatesMessage.class);
        registerClient(() -> ClientItemLocks.Handler.class, UnlocksMessage.class);
        registerClient(() -> ClientWeights.Handler.class, WeightMessage.class);
        registerClient(() -> SleepScreen.Handler.class, BedStateMessage.class);
        registerMessage(SetSpawnMessage.Handler.class, SetSpawnMessage.class);
        registerClient(() -> ClientDiet.Handler.class, EatenMessage.class);
        registerClient(() -> FireworkBurstParticle.Handler.class, FireworkBurstMessage.class);
        registerMessage(SeasonClockMessage.Handler.class, SeasonClockMessage.class);
        registerClient(() -> ClientSyncData.Handler.class, SyncDataMessage.class);
        registerClient(() -> ClientRecipeLocks.Handler.class, RecipeLocksMessage.class);
        registerMessage(PouchRenameMessage.Handler.class, PouchRenameMessage.class);
        registerClient(() -> ShadowHandOverlay.Handler.class, ShadowHandMessage.class);
        registerMessage(ClaimAskMessage.Handler.class, ClaimAskMessage.class);
        registerClient(() -> ClientClaims.Handler.class, ClaimMessage.class);
        registerClient(() -> HoldView.BarHandler.class, BarMessage.class);
        registerMessage(PickBlockMessage.Handler.class, PickBlockMessage.class);
        registerMessage(KeyPressMessage.Handler.class, KeyPressMessage.class);
        registerClient(() -> ClientStages.Handler.class, StageTagsMessage.class);
        registerClient(() -> ClientStructureEnvironments.Handler.class, StructureHereMessage.class);
        registerMessage(ScriptSendMessage.Handler.class, ScriptSendMessage.class);
        registerClient(() -> ClientReload.Handler.class, ReloadMessage.class);
    }

    private static <REQ extends IMessage> void registerClient(Supplier<Class<? extends IMessageHandler<REQ, IMessage>>> client, Class<REQ> messageClass) {
        Class<? extends IMessageHandler<REQ, IMessage>> handlerClass = SideUtils.isClient() ? client.get() : idle();
        channel.registerMessage(handlerClass, messageClass, packetId++, Side.CLIENT);
    }

    @SuppressWarnings("unchecked") private static <REQ extends IMessage> Class<? extends IMessageHandler<REQ, IMessage>> idle() {
        Class<?> idle = IdleHandler.class;
        return (Class<? extends IMessageHandler<REQ, IMessage>>) idle;
    }

    private static <REQ extends IMessage, REPLY extends IMessage> void registerMessage(Class<? extends IMessageHandler<REQ, REPLY>> handlerClass, Class<REQ> messageClass) {
        Side side = AbstractClientMessageHandler.class.isAssignableFrom(handlerClass) ? Side.CLIENT : Side.SERVER;
        channel.registerMessage(handlerClass, messageClass, packetId++, side);
    }

    public static boolean vanilla(EntityPlayerMP player) { return vanilla(player.connection); }

    public static boolean vanilla(@Nullable NetHandlerPlayServer connection) {
        if (connection == null) { return true; }
        Boolean marked = connection.netManager.channel().attr(NetworkRegistry.FML_MARKER).get();
        return marked == null || !marked;
    }

    private static boolean reached(EntityPlayerMP player, IMessage message) {
        if (channel == null || vanilla(player)) { return false; }
        channel.sendTo(message, player);
        return true;
    }

    private static void toServer(IMessage message) { if (channel != null) { channel.sendToServer(message); } }

    public static void sendTo(IMessage message, EntityPlayerMP player) { reached(player, message); }

    public static boolean sendSyncData(EntityPlayerMP player, SyncDataMessage message) { return !Config.content.vanillaClients && reached(player, message); }

    public static void playIntro(EntityPlayerMP player, List<ResourceLocation> keys) { sendTo(new IntroPlayMessage(ContentPregen.busy(), keys), player); }

    public static void introLandMade(EntityPlayerMP player) { sendTo(new IntroLandMadeMessage(), player); }

    public static boolean sendNote(EntityPlayerMP player, String said) { return reached(player, new NoteMessage(said, Says.panel(), Says.font())); }

    public static void sendBar(EntityPlayerMP player, String said) { sendTo(new BarMessage(said), player); }

    public static void sendHold(EntityPlayerMP player, boolean held, String warning, boolean fog) { sendTo(new HoldMessage(held, warning, fog, Says.panel(), Says.font()), player); }

    public static void sendHardnessSalt(EntityPlayerMP player, long salt) { sendTo(new HardnessSaltMessage(salt), player); }

    public static void sendBossBackground(EntityPlayerMP player, UUID bar, @Nullable BossBackgroundDef background) {
        if (background == null) { sendTo(new BossBackgroundMessage(bar, "", 0, 0, 0, 0), player); }
        else { sendTo(new BossBackgroundMessage(bar, background.texture, background.width, background.height, background.x, background.y), player); }
    }

    public static void sendToasts(EntityPlayerMP player, int kinds) { sendTo(new ToastsMessage(kinds), player); }

    public static void sendAnvilCosts(EntityPlayerMP player) { sendTo(new AnvilCostsMessage(AnvilCosts.servedCap(), AnvilCosts.servedPaid(), AnvilCosts.servedLapis(), AnvilCosts.servedOpening()), player); }

    public static void sendHeartColors(EntityPlayerMP player) { sendTo(new HeartColorsMessage(ContentHearts.colors()), player); }

    public static void sendBedState(EntityPlayerMP player, int state) { sendTo(new BedStateMessage(state), player); }

    public static void sendShadowHand(EntityPlayerMP player, String texture, int ticks) { sendTo(new ShadowHandMessage(texture, ticks), player); }

    public static void sendGates(EntityPlayerMP player, Collection<String> gates) { sendTo(new GatesMessage(gates), player); }

    public static void sendFireworkBurst(WorldServer world, double x, double y, double z, int itemId, String texture, float[] velocities) {
        FireworkBurstMessage message = new FireworkBurstMessage(itemId, x, y, z, texture, velocities);
        for (EntityPlayer player : world.playerEntities) {
            if (player.getPosition().distanceSq(x, y, z) <= NEAR_SQ) { sendTo(message, (EntityPlayerMP) player); }
        }
    }

    public static void sendSeasonClock(EntityPlayerMP player, long ticks, long total, Map<Integer, Long> days) { sendTo(new SeasonClockMessage(ticks, total, days), player); }

    public static void sendEaten(EntityPlayerMP player, DietSnapshot diet) { sendTo(new EatenMessage(diet.eaten, diet.recent), player); }

    public static boolean sendUnlocks(EntityPlayerMP player, Collection<String> open) {
        List<List<String>> parts = AbstractStringListMessage.chunks(open);
        boolean sent = false;
        for (int i = 0; i < parts.size(); i++) { sent = reached(player, new UnlocksMessage(parts.get(i), i < parts.size() - 1)); }
        return sent;
    }

    public static boolean sendRecipeLocks(EntityPlayerMP player, Collection<String> barred) {
        List<List<String>> parts = AbstractStringListMessage.chunks(barred);
        boolean sent = false;
        for (int i = 0; i < parts.size(); i++) { sent = reached(player, new RecipeLocksMessage(parts.get(i), i < parts.size() - 1)); }
        return sent;
    }

    public static boolean sendWeight(EntityPlayerMP player, int total, int limit, int tier, boolean exempt) { return reached(player, new WeightMessage(total, limit, tier, exempt)); }

    public static void sendReload(MinecraftServer server) {
        if (Config.content.vanillaClients) { return; }
        for (EntityPlayerMP player : server.getPlayerList().getPlayers()) {
            if (server.isDedicatedServer() || !player.getName().equals(server.getServerOwner())) { reached(player, new ReloadMessage()); }
        }
    }

    public static void introDone() { toServer(new IntroDoneMessage()); }

    public static void openWornPouch() { channel.sendToServer(new PouchKeyMessage()); }

    public static void renamePouch(String name) { channel.sendToServer(new PouchRenameMessage(name)); }

    public static void portwayFilter(String text) { channel.sendToServer(new PortwayFilterMessage(text)); }

    public static void sendTalkPick(int index) { toServer(new TalkPickMessage(index)); }

    public static void setSpawnHere() { toServer(new SetSpawnMessage()); }

    public static void sendClaim(EntityPlayerMP player, BlockPos pos, String owner) { sendTo(new ClaimMessage(pos, owner), player); }

    public static void askClaim(BlockPos pos) { toServer(new ClaimAskMessage(pos)); }

    public static void pickBlock(BlockPos pos) { toServer(new PickBlockMessage(pos)); }

    public static void pressKey(String id) { toServer(new KeyPressMessage(id)); }

    public static void sendScript(String name, String json) { toServer(new ScriptSendMessage(name, json)); }

    public static void sendStructureHere(EntityPlayerMP player, Collection<String> names) { reached(player, new StructureHereMessage(names)); }

    public static boolean sendStages(EntityPlayerMP player, Collection<String> tags) { return reached(player, new StageTagsMessage(tags)); }
}
