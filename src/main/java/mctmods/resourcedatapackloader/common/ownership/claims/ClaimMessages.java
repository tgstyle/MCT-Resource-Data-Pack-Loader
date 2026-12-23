package mctmods.resourcedatapackloader.common.ownership.claims;

import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptEventDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEvents;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.TellThrottle;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ClaimMessages {
    private static final int DENY_EVERY = 40;
    private static final int WATCH_EVERY = 5;
    private static final TellThrottle DENIED = new TellThrottle(DENY_EVERY);
    private static final Map<UUID, Seen> SEEN = PlayerLogout.track(new HashMap<>());

    private record Seen(ResourceKey<Level> dimension, int chunkX, int chunkZ, int owner) {}

    private ClaimMessages() {}

    public static void deny(ServerPlayer player, int claimHandle, BlockPos at) {
        ScriptTriggers.claimDenied(player, ClaimOwners.labelOf(player.server, claimHandle), at);
        if (!ClaimSettings.denyMessage()) { return; }
        long now = player.level().getGameTime();
        String name = player.getGameProfile().getName();
        if (!DENIED.ready(name, now)) { return; }
        DENIED.mark(name, now);
        String label = ClaimOwners.labelOf(player.server, claimHandle);
        player.displayClientMessage(labelled(label, "rdpl.claim.protected.orphan", "rdpl.claim.protected"), true);
    }

    private static MutableComponent labelled(String label, String orphanKey, String key) {
        return label.isEmpty() ? Component.translatable(orphanKey) : Component.translatable(key, label);
    }

    @SubscribeEvent public static void onTick(PlayerTickEvent.Post event) {
        boolean scripted = ScriptEvents.has(ScriptEventDef.CLAIM_ENTER) || ScriptEvents.has(ScriptEventDef.CLAIM_LEAVE);
        if (!(event.getEntity() instanceof ServerPlayer player) || player.tickCount % WATCH_EVERY != 0 || !ClaimSettings.any() || !ClaimSettings.message() && !scripted) { return; }
        ClaimIndex index = ClaimIndex.obtain(player.level());
        if (index == null) { return; }
        int chunkX = player.blockPosition().getX() >> 4;
        int chunkZ = player.blockPosition().getZ() >> 4;
        int owner = ClaimSettings.yieldsToForeign() ? ClaimGuard.covers(player.level(), player.blockPosition()) : index.ownerAt(chunkX, chunkZ);
        ResourceKey<Level> dimension = player.level().dimension();
        Seen last = SEEN.put(player.getUUID(), new Seen(dimension, chunkX, chunkZ, owner));
        if (last == null || last.owner == owner || (last.dimension.equals(dimension) && last.chunkX == chunkX && last.chunkZ == chunkZ)) { return; }
        boolean told = ClaimSettings.message();
        if (last.owner != 0) { ScriptTriggers.claimLeft(player, ClaimOwners.labelOf(player.server, last.owner), new BlockPos(SectionPos.sectionToBlockCoord(last.chunkX, 8), player.getBlockY(), SectionPos.sectionToBlockCoord(last.chunkZ, 8))); }
        if (owner != 0) {
            ScriptTriggers.claimEntered(player, ClaimOwners.labelOf(player.server, owner));
            if (told) { enter(player, owner); }
        }
        else if (told && ClaimSettings.messageWilderness()) { leave(player, last.owner); }
    }

    private static void enter(ServerPlayer player, int owner) {
        String label = ClaimOwners.labelOf(player.server, owner);
        MutableComponent line = labelled(label, "rdpl.claim.enter.orphan", "rdpl.claim.enter");
        ChatFormatting color = ClaimOwners.isMember(player, owner) ? ChatFormatting.GREEN : label.isEmpty() ? ChatFormatting.YELLOW : ChatFormatting.RED;
        player.displayClientMessage(line.withStyle(color), true);
    }

    private static void leave(ServerPlayer player, int owner) {
        String label = ClaimOwners.labelOf(player.server, owner);
        MutableComponent line = labelled(label, "rdpl.claim.leave.orphan", "rdpl.claim.leave");
        player.displayClientMessage(line.append(" - ").append(Component.translatable("rdpl.claim.wilderness")), true);
    }
}
