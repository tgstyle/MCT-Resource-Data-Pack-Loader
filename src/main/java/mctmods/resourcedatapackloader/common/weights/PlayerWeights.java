package mctmods.resourcedatapackloader.common.weights;

import mctmods.resourcedatapackloader.common.pack.definitions.weights.WeightDef;
import mctmods.resourcedatapackloader.common.syncdata.DataCheck;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;
import mctmods.resourcedatapackloader.common.util.ItemSelection;
import mctmods.resourcedatapackloader.common.util.PlayerLogout;
import mctmods.resourcedatapackloader.common.util.entity.Advancements;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent.Clone;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class PlayerWeights {
    private static final int SCAN = 10;
    private static final long REPORT = 60_000_000_000L;
    private static final Map<UUID, Entry> CACHE = PlayerLogout.track(new HashMap<>());
    private static long scans;
    private static long nanos;
    private static long reported = System.nanoTime();

    private PlayerWeights() {}

    public static final class Entry {
        public int total;
        public int limit;
        public int tier = -1;
        boolean dirty = true;
        int generation = -1;
        boolean stop;
        boolean heavy;
        long refused;
        double exhaustion;

        boolean stale() { return dirty || generation != ContentWeights.generation(); }

        public long room(double hardLimit) { return (long) (hardLimit * limit) - total; }
    }

    private static boolean ignored(Entity entity) { return !(entity instanceof EntityPlayer) || entity.world.isRemote || !ContentWeights.any(); }

    private static Entry entryOf(EntityPlayer player) { return CACHE.computeIfAbsent(player.getUniqueID(), id -> new Entry()); }

    public static Entry current(EntityPlayer player) {
        Entry entry = entryOf(player);
        if (entry.stale()) { refresh(player, entry); }
        return entry;
    }

    static void mark(Entity entity) {
        if (ignored(entity)) { return; }
        entryOf((EntityPlayer) entity).dirty = true;
    }

    public static String thousandths(int value) { return value / 1000 + "." + String.format("%03d", value % 1000); }

    static boolean counted(EntityPlayer player, WeightDef settings) { return !player.isSpectator() && (!player.isCreative() || settings.creative); }

    private static int limitOf(EntityPlayer player, WeightDef settings, List<ItemStack> worn) {
        if (!settings.limited()) { return 0; }
        long limit = settings.limit;
        for (WeightDef.Bonus bonus : settings.bonuses) {
            if (earned(player, worn, bonus)) { limit += bonus.add; }
        }
        return (int) Math.max(1L, Math.min(Integer.MAX_VALUE, limit));
    }

    private static boolean earned(EntityPlayer player, List<ItemStack> worn, WeightDef.Bonus bonus) {
        boolean triggered = !bonus.triggered() || bonus.advancement != null && Advancements.has(player, bonus.advancement) || wearing(player, worn, bonus.worn);
        return triggered && bonus.standing.met(player) && DataCheck.met(bonus.data, DataReader.server(player));
    }

    private static boolean wearing(EntityPlayer player, List<ItemStack> worn, @Nullable ItemSelection selection) {
        if (selection == null) { return false; }
        for (ItemStack stack : worn) {
            if (selection.matches(stack)) { return true; }
        }
        return selection.matches(player.getHeldItemOffhand());
    }

    private static void refresh(EntityPlayer player, Entry entry) {
        long started = System.nanoTime();
        WeightDef settings = ContentWeights.settings();
        entry.dirty = false;
        entry.generation = ContentWeights.generation();
        if (counted(player, settings)) {
            List<ItemStack> worn = Worn.worn(player);
            entry.total = (int) Math.min(Integer.MAX_VALUE, CarriedWeight.total(player, settings, worn));
            entry.limit = limitOf(player, settings, worn);
        }
        else {
            entry.total = 0;
            entry.limit = settings.limit;
        }
        WeightTiers.sync(player, entry, settings, WeightTiers.pick(settings, entry.total, entry.limit));
        record(System.nanoTime() - started);
    }

    private static void record(long spent) {
        scans++;
        nanos += spent;
        long now = System.nanoTime();
        if (now - reported < REPORT) { return; }
        ContentLog.LOGGER.debug("Weights: {} scans, {} ns in the last {} s", scans, nanos, (now - reported) / 1_000_000_000L);
        scans = 0L;
        nanos = 0L;
        reported = now;
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player.world.isRemote) { return; }
        if (!ContentWeights.any()) {
            if (!CACHE.isEmpty() && CACHE.remove(player.getUniqueID()) != null) { WeightTiers.clear(player); }
            return;
        }
        Entry entry = entryOf(player);
        if (entry.stale() || (player.ticksExisted + player.getEntityId()) % SCAN == 0) { refresh(player, entry); }
        if (entry.heavy) { WeightTiers.hold(player, entry); }
    }

    @SubscribeEvent public static void onJump(LivingEvent.LivingJumpEvent event) {
        Entity entity = event.getEntity();
        if (ignored(entity)) { return; }
        Entry entry = CACHE.get(entity.getUniqueID());
        if (entry != null && !WeightTiers.jumps(ContentWeights.settings(), entry.tier)) { entity.motionY = 0.0D; }
    }

    @SubscribeEvent public static void onPickup(EntityItemPickupEvent event) { mark(event.getEntityPlayer()); }

    @SubscribeEvent public static void onToss(ItemTossEvent event) { mark(event.getPlayer()); }

    @SubscribeEvent public static void onOpen(PlayerContainerEvent.Open event) { mark(event.getEntityPlayer()); }

    @SubscribeEvent public static void onClose(PlayerContainerEvent.Close event) { mark(event.getEntityPlayer()); }

    @SubscribeEvent public static void onCrafted(PlayerEvent.ItemCraftedEvent event) { mark(event.player); }

    @SubscribeEvent public static void onSmelted(PlayerEvent.ItemSmeltedEvent event) { mark(event.player); }

    @SubscribeEvent public static void onUsed(LivingEntityUseItemEvent.Finish event) { mark(event.getEntityLiving()); }

    @SubscribeEvent public static void onPlace(BlockEvent.EntityPlaceEvent event) { mark(event.getEntity()); }

    @SubscribeEvent public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) { mark(event.player); }

    @SubscribeEvent public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) { mark(event.player); }

    @SubscribeEvent public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) { mark(event.player); }

    @SubscribeEvent public static void onClone(Clone event) { mark(event.getEntityPlayer()); }

    @SubscribeEvent public static void onAdvancement(AdvancementEvent event) { mark(event.getEntityPlayer()); }
}
