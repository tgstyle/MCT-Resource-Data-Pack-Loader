package mctmods.resourcedatapackloader.common.zones;

import mctmods.resourcedatapackloader.common.blocks.portal.ContentPortwayBlock;
import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.EntityStorage;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimProtection;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneDef;
import mctmods.resourcedatapackloader.common.pack.definitions.zones.ZoneListDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptTriggers;
import mctmods.resourcedatapackloader.common.util.ItemUseGate;
import mctmods.resourcedatapackloader.common.util.TellThrottle;
import mctmods.resourcedatapackloader.common.util.world.PlacePositions;

import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

public final class ZoneGuard {
    private static final int TELL_EVERY = 40;
    private static final TellThrottle TOLD = new TellThrottle(TELL_EVERY);

    private ZoneGuard() {}

    @SubscribeEvent public static void onBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (ZoneRules.none(player.level())) { return; }
        ZoneDef zone = refusing(player, event.getPos(), ZoneDef::breaks, list -> list.refuses(event.getState()));
        if (zone != null) {
            event.setCanceled(true);
            tell(player, zone);
        }
    }

    @SubscribeEvent public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getEntity() instanceof Player player) || ZoneRules.none(event.getLevel())) { return; }
        BlockState placed = event.getPlacedBlock();
        ZoneDef zone = refusing(player, event.getPos(), ZoneDef::places, list -> list.refuses(placed) || sitsOff(list, event));
        if (zone != null) {
            event.setCanceled(true);
            tell(player, zone);
        }
    }

    @SubscribeEvent public static void onUseItem(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        ItemStack held = event.getItemStack();
        if (held.isEmpty() || ZoneRules.none(player.level())) { return; }
        ZoneDef zone = refusing(player, player.blockPosition(), ZoneDef::uses, list -> list.refuses(held));
        if (zone != null) {
            event.setCanceled(true);
            tell(player, zone);
        }
    }

    @SubscribeEvent public static void onClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        if (ZoneRules.none(player.level())) { return; }
        ItemStack held = event.getItemStack();
        ZoneDef used = held.isEmpty() ? null : refusing(player, event.getPos(), ZoneDef::uses, list -> list.refuses(held));
        if (used != null) {
            ItemUseGate.denyUse(event, true);
            tell(player, used);
        }
        BlockState state = player.level().getBlockState(event.getPos());
        if (holdsNothing(player.level(), event.getPos(), state)) { return; }
        ZoneDef opened = refusing(player, event.getPos(), ZoneDef::opens, list -> list.refuses(state));
        if (opened != null) {
            ClaimProtection.deny(event);
            tell(player, opened);
        }
    }

    @SubscribeEvent public static void onInteractEntity(PlayerInteractEvent.EntityInteract event) {
        if (refusesOpening(event.getEntity(), event.getTarget())) { event.setCanceled(true); }
    }

    @SubscribeEvent public static void onAttackEntity(AttackEntityEvent event) {
        Player player = event.getEntity();
        ResourceLocation id = ZoneRules.none(player.level()) ? null : BuiltInRegistries.ENTITY_TYPE.getKey(event.getTarget().getType());
        if (id == null) { return; }
        ZoneDef zone = refusing(player, event.getTarget().blockPosition(), ZoneDef::breaks, list -> list.refusesEntity(id));
        if (zone != null) {
            event.setCanceled(true);
            tell(player, zone);
        }
    }

    public static boolean refusesOpening(Player player, Entity target) {
        if (ZoneRules.none(player.level()) || holdsNothing(target)) { return false; }
        ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(target.getType());
        ZoneDef zone = refusing(player, target.blockPosition(), ZoneDef::opens, list -> list.refusesEntity(id));
        if (zone == null) { return false; }
        tell(player, zone);
        return true;
    }

    static void tell(Player player, ZoneDef zone) {
        ScriptTriggers.zoneDenied(player, zone.id());
        long now = player.level().getGameTime();
        String name = player.getGameProfile().getName();
        if (!TOLD.ready(name, now)) { return; }
        TOLD.mark(name, now);
        player.displayClientMessage(Component.translatable(zone.message()), true);
    }

    private static <T> ZoneDef refusing(Player player, BlockPos pos, Function<ZoneDef, ZoneListDef<T>> part, Predicate<ZoneListDef<T>> refuses) {
        return ZoneRules.covering(player, pos, zone -> {
            ZoneListDef<T> list = part.apply(zone);
            return list != null && refuses.test(list);
        });
    }

    private static boolean sitsOff(ZoneListDef<BlockState> list, BlockEvent.EntityPlaceEvent event) {
        for (BlockPos pos : PlacePositions.of(event)) {
            if (list.sitsOff(event.getLevel().getBlockState(pos.below()))) { return true; }
        }
        return false;
    }

    private static boolean holdsNothing(Entity entity) { return EntityStorage.of(entity) == null && ContentEntities.rocket(entity) == null && !(entity instanceof Container) && entity.getCapability(Capabilities.ItemHandler.ENTITY) == null; }

    static boolean holdsNothing(Level level, BlockPos pos, BlockState state) {
        if (state.getBlock() instanceof ContentPortwayBlock) { return false; }
        return state.getMenuProvider(level, pos) == null && !(level.getBlockEntity(pos) instanceof MenuProvider);
    }
}
