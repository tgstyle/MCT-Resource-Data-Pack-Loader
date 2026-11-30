package mctmods.resourcedatapackloader.common.entities.orders;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.OrderDef;
import mctmods.resourcedatapackloader.common.util.entity.Scores;
import mctmods.resourcedatapackloader.common.util.world.SavedTypes;
import mctmods.resourcedatapackloader.core.util.Compat;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;
import net.minecraft.SharedConstants;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.scores.PlayerTeam;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.item.ItemResource;

public final class OrderBoard extends SavedData {
    private static final String NAME = "rdpl_orders";
    private static final String ORDERS = "Orders";
    private static final String NEXT = "NextId";
    static final String ORDER = "rdplOrder";
    private static final String REFUSED = "rdpl.order.refused";
    private static final String PAUSED = "rdplOrderPaused";
    private static final int PAUSE = SharedConstants.TICKS_PER_MINUTE;
    private static final int BUDGET = 2048;
    private static final int LEASE_TICKS = 200;
    private static final int CHECK = 20;
    private static final int SPAWN_EVERY = 100;
    private static final int SPAWN_WAIT = 200;
    private static final int SEEK = 32;
    private static final SavedDataType<OrderBoard> TYPE = SavedTypes.of(NAME, OrderBoard::new, OrderBoard::read, OrderBoard::write);
    private final List<WorkOrder> orders = new ArrayList<>();
    private int nextId = 1;
    private int turn;

    public static OrderBoard of(ServerLevel level) { return level.getDataStorage().computeIfAbsent(TYPE); }

    private static OrderBoard of(Mob mob) { return of((ServerLevel) mob.level()); }

    private static OrderBoard read(CompoundTag compound) {
        OrderBoard board = new OrderBoard();
        board.nextId = Math.max(1, compound.getIntOr(NEXT, 1));
        ListTag list = compound.getListOrEmpty(ORDERS);
        for (int i = 0; i < list.size(); i++) {
            WorkOrder order = WorkOrder.load(list.getCompoundOrEmpty(i));
            if (order != null) { board.orders.add(order); }
        }
        return board;
    }

    private CompoundTag write() {
        CompoundTag compound = new CompoundTag();
        ListTag list = new ListTag();
        for (WorkOrder order : orders) { list.add(order.save()); }
        compound.put(ORDERS, list);
        compound.putInt(NEXT, nextId);
        return compound;
    }

    @Nullable public WorkOrder open(ServerLevel level, OrderDef def, BlockPos chest, @Nullable BlockPos sign, @Nullable Player by, boolean stock) {
        for (WorkOrder order : orders) {
            if (order.def == def && order.chest.equals(chest) && order.stock == stock) { return order; }
        }
        String job = def.job().name().toLowerCase(Locale.ROOT);
        if (by instanceof ServerPlayer player && !def.gate().holds(player)) {
            player.sendOverlayMessage(Component.translatable(REFUSED));
            ContentLog.LOGGER.info("{} may not open the {} order {} yet, so it stays closed", player.getName().getString(), job, def.name());
            return null;
        }
        PlayerTeam side = by == null ? null : ContentOrders.teamOf(by);
        WorkOrder order = new WorkOrder(nextId++, def, chest.immutable(), sign == null ? null : sign.immutable(), side == null ? "" : side.getName(), by == null ? null : by.getUUID(), stock, def.limit());
        order.idleSince = level.getGameTime();
        orders.add(order);
        setDirty();
        ContentLog.LOGGER.info("{} opened the {} order {} at the chest at {}, {}, {}{}", by == null ? "A village plot" : by.getName().getString(), job, def.name(), chest.getX(), chest.getY(), chest.getZ(), side == null ? "" : " for team " + side.getName());
        refresh(level, order, level.getGameTime());
        return order;
    }

    @Nullable WorkOrder byId(int id) {
        for (WorkOrder order : orders) {
            if (order.id == id) { return order; }
        }
        return null;
    }

    boolean hasChest(BlockPos pos) {
        for (WorkOrder order : orders) {
            if (order.chest.equals(pos)) { return true; }
        }
        return false;
    }

    void cancelAt(BlockPos pos) {
        for (WorkOrder order : new ArrayList<>(orders)) {
            if (pos.equals(order.chest) || order.sign != null && order.sign.equals(pos)) { close(order, "its sign or chest is gone"); }
        }
    }

    private void close(WorkOrder order, String why) {
        orders.remove(order);
        setDirty();
        ContentLog.LOGGER.info("The {} order {} at {}, {}, {} closes: {}", order.def.job().name().toLowerCase(Locale.ROOT), order.def.name(), order.chest.getX(), order.chest.getY(), order.chest.getZ(), why);
    }

    public void tick(ServerLevel level) {
        if (orders.isEmpty()) { return; }
        int budget = BUDGET;
        int size = orders.size();
        for (int i = 0; i < size && budget > 0; i++) { budget -= orders.get((turn + i) % size).fill(level, budget); }
        turn = (turn + 1) % size;
        long now = level.getGameTime();
        if (now % CHECK != 0) { return; }
        for (WorkOrder order : new ArrayList<>(orders)) { refresh(level, order, now); }
    }

    private void refresh(ServerLevel level, WorkOrder order, long now) {
        if (!level.isLoaded(order.chest)) { return; }
        ResourceHandler<ItemResource> items = OrderItems.handler(level, order.chest);
        if (items == null) {
            close(order, "its chest is gone");
            return;
        }
        if (order.sign != null && level.isLoaded(order.sign) && !(level.getBlockEntity(order.sign) instanceof SignBlockEntity)) {
            close(order, "its sign is gone");
            return;
        }
        int count = order.shownCount(items);
        order.wanting = count > 0;
        if (count != order.shown) {
            order.shown = count;
            show(level, order, count);
        }
        if (order.done()) {
            if (orders.contains(order)) {
                close(order, "it is filled");
                OrderRewards.give(level, order);
            }
            return;
        }
        if (order.working(now) > 0) { order.idleSince = now; }
        else if (order.wanting() && now - order.idleSince >= SPAWN_WAIT && now % SPAWN_EVERY == 0) { spawn(level, order); }
    }

    public static void counted(Mob mob, WorkOrder order, int count) {
        if (count <= 0) { return; }
        OrderBoard board = of(mob);
        order.delivered(count);
        board.setDirty();
        board.refresh((ServerLevel) mob.level(), order, mob.level().getGameTime());
    }

    public static List<ItemStack> stockWants(WorkOrder order, ResourceHandler<ItemResource> chest) { return order.stockWants(chest); }

    public static void pause(Mob mob) { mob.getPersistentData().putLong(PAUSED, mob.level().getGameTime() + PAUSE); }

    @Nullable public static WorkOrder claim(Mob mob) {
        long now = mob.level().getGameTime();
        if (mob.getPersistentData().getLongOr(PAUSED, 0L) > now) { return null; }
        OrderBoard board = of(mob);
        WorkOrder found = board.resume(mob, now);
        if (found == null) { found = board.best(mob, now); }
        if (found != null) { board.lease(mob, found, now); }
        return found;
    }

    public static void renew(Mob mob, WorkOrder order) { of(mob).lease(mob, order, mob.level().getGameTime()); }

    public static boolean holds(Mob mob, WorkOrder order) {
        Long until = order.leases.get(mob.getUUID());
        return of(mob).orders.contains(order) && until != null && until >= mob.level().getGameTime();
    }

    private static void show(ServerLevel level, WorkOrder order, int count) {
        if (order.sign == null || !level.isLoaded(order.sign)) { return; }
        if (!(level.getBlockEntity(order.sign) instanceof SignBlockEntity sign)) { return; }
        LineCompat.signCount(sign, count);
    }

    @Nullable WorkOrder best(Mob mob, long now) {
        WorkOrder best = null;
        double bestDistance = 0.0D;
        for (WorkOrder order : orders) {
            if (!order.wanting() || order.working(now) >= order.def.workers() || !ContentOrders.serves(mob, order)) { continue; }
            double distance = mob.distanceToSqr(order.chest.getX(), order.chest.getY(), order.chest.getZ());
            int seek = order.def.widest() + SEEK;
            if (distance > (double) seek * seek) { continue; }
            if (best == null || order.def.priority() > best.def.priority() || order.def.priority() == best.def.priority() && distance < bestDistance) {
                best = order;
                bestDistance = distance;
            }
        }
        return best;
    }

    @Nullable WorkOrder resume(Mob mob, long now) {
        CompoundTag kept = mob.getPersistentData();
        if (!kept.contains(ORDER)) { return null; }
        WorkOrder order = byId(kept.getIntOr(ORDER, 0));
        boolean held = order != null && order.leases.containsKey(mob.getUUID());
        if (order != null && order.wanting() && ContentOrders.serves(mob, order) && (held || order.working(now) < order.def.workers())) { return order; }
        release(mob, order);
        return null;
    }

    void lease(Mob mob, WorkOrder order, long now) {
        order.leases.put(mob.getUUID(), now + LEASE_TICKS);
        order.idleSince = now;
        CompoundTag kept = mob.getPersistentData();
        kept.putInt(ORDER, order.id);
        if (order.team.isEmpty() && order.owner != null && ContentOrders.boss(mob) == null) { ContentOrders.bind(mob, order.owner); }
    }

    public static void release(Mob mob, @Nullable WorkOrder order) {
        if (order != null) { order.leases.remove(mob.getUUID()); }
        if (order != null && mob.getPersistentData().getIntOr(ORDER, 0) != order.id) { return; }
        mob.getPersistentData().remove(ORDER);
    }

    private void spawn(ServerLevel level, WorkOrder order) {
        if (order.spawned >= ContentOrders.spawnCap()) { return; }
        BlockPos at = standing(level, order.chest);
        if (at == null) { return; }
        for (String taker : order.def.takers()) {
            if (ContentOrders.grouped(taker)) { continue; }
            EntityType<?> type = Compat.entityType(taker);
            Entity made = type == null ? null : type.create(level, EntitySpawnReason.EVENT);
            if (!(made instanceof Mob living)) { continue; }
            living.snapTo(at.getX() + 0.5D, at.getY(), at.getZ() + 0.5D, level.getRandom().nextFloat() * 360.0F, 0.0F);
            EventHooks.finalizeMobSpawn(living, level, level.getCurrentDifficultyAt(at), EntitySpawnReason.EVENT, null);
            living.setPersistenceRequired();
            PlayerTeam team = order.team.isEmpty() ? null : level.getScoreboard().getPlayerTeam(order.team);
            if (team != null) { Scores.join(living, team); }
            else if (order.owner != null) { ContentOrders.bind(living, order.owner); }
            level.addFreshEntity(living);
            order.spawned++;
            setDirty();
            ContentLog.LOGGER.info("No worker came for the order {} at {}, {}, {}, so a {} is spawned at its chest ({} of {})", order.def.name(), order.chest.getX(), order.chest.getY(), order.chest.getZ(), taker, order.spawned, ContentOrders.spawnCap());
            return;
        }
    }

    @Nullable private static BlockPos standing(ServerLevel level, BlockPos chest) {
        if (clear(level, chest.above()) && clear(level, chest.above(2))) { return chest.above(); }
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockPos pos = chest.relative(side);
            if (clear(level, pos) && clear(level, pos.above()) && level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), Direction.UP)) { return pos; }
        }
        return null;
    }

    private static boolean clear(ServerLevel level, BlockPos pos) { return level.getBlockState(pos).canBeReplaced() && level.getFluidState(pos).isEmpty(); }
}
