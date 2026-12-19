package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.hardness.ContentHardness;
import mctmods.resourcedatapackloader.core.network.SaltMessage;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.BiomeManager;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public final class LineSalt {
    private static volatile long received;

    private LineSalt() {}

    public static long of(Level level) { return level instanceof ServerLevel server ? ContentHardness.derive(BiomeManager.obfuscateSeed(server.getSeed())) : received; }

    public static void register(PayloadRegistrar registrar) {
        registrar.playToClient(SaltMessage.TYPE, SaltMessage.CODEC, (message, _) -> { if (FMLEnvironment.getDist() == Dist.CLIENT) { receive(message.salt()); } });
        NeoForge.EVENT_BUS.addListener(LineSalt::onLogin);
        NeoForge.EVENT_BUS.addListener(LineSalt::onDimension);
    }

    private static void receive(long salt) {
        received = salt;
        ContentHardness.setSalt(salt);
    }

    private static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) { send(player); }
    }

    private static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) { send(player); }
    }

    private static void send(ServerPlayer player) {
        SaltMessage message = new SaltMessage(of(player.level()));
        if (player.connection.hasChannel(message.type())) { PacketDistributor.sendToPlayer(player, message); }
    }
}
