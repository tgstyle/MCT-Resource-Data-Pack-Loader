package mctmods.resourcedatapackloader.common.fireworks;

import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.items.ContentContainerUpgradeItem;
import mctmods.resourcedatapackloader.common.items.ContentDrinkItem;
import mctmods.resourcedatapackloader.common.items.ContentItemRuns;
import mctmods.resourcedatapackloader.common.items.ContentLocatorItem;
import mctmods.resourcedatapackloader.common.items.ContentPortwayItem;
import mctmods.resourcedatapackloader.common.items.ContentRollItem;
import mctmods.resourcedatapackloader.common.items.ContentSleepingBagItem;
import mctmods.resourcedatapackloader.common.pack.definitions.items.FireworkDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class ContentFireworks {
    private static final double AIR_REACH = 2.0D;
    private static final double FACE_OFFSET = 0.15D;
    private static final Map<Item, Entry> ENTRIES = new LinkedHashMap<>();
    private static final Set<Identifier> TEXTURES = new LinkedHashSet<>();

    private ContentFireworks() {}

    private record Entry(FireworkDef def, ItemDef itemDef, int cooldown) {}

    public static void index(Item item, ItemDef itemDef) {
        FireworkDef def = itemDef.firework();
        if (def == null) { return; }
        ENTRIES.put(item, new Entry(def, itemDef, itemDef.cooldown()));
        for (FireworkDef.Burst burst : def.bursts()) {
            if (burst.texture() != null) { TEXTURES.add(burst.texture()); }
        }
    }

    public static Set<Identifier> textures() { return Collections.unmodifiableSet(TEXTURES); }

    @Nullable public static FireworkDef def(Item item) {
        Entry entry = ENTRIES.get(item);
        return entry == null ? null : entry.def();
    }

    public static Map<Item, FireworkDef> dispensing() {
        Map<Item, FireworkDef> result = new LinkedHashMap<>();
        for (Map.Entry<Item, Entry> each : ENTRIES.entrySet()) {
            if (each.getValue().def().dispense()) { result.put(each.getKey(), each.getValue().def()); }
        }
        return Collections.unmodifiableMap(result);
    }

    private static boolean hasOwnUse(Item item, ItemDef def) {
        if (item.components().has(DataComponents.FOOD) || item.components().has(DataComponents.TOOL) || swaps(item) || item instanceof PotionItem || item instanceof BlockItem) { return true; }
        if (item instanceof ContentDrinkItem || item instanceof ContentContainerItem || item instanceof ContentContainerUpgradeItem || item instanceof ContentPortwayItem) { return true; }
        if (item instanceof ContentRollItem || item instanceof ContentLocatorItem || item instanceof ContentSleepingBagItem) { return true; }
        return def.weapon() != null;
    }

    private static boolean swaps(Item item) {
        Equippable equippable = item.components().get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.swappable();
    }

    public static void onUseBlock(PlayerInteractEvent.RightClickBlock event) {
        Entry entry = fires(event.getEntity(), event.getItemStack());
        if (entry == null || !entry.def().onBlock()) { return; }
        Player player = event.getEntity();
        Level level = event.getLevel();
        if (!player.isShiftKeyDown() && !level.isClientSide()) {
            InteractionResult used = blockUse(event, level, player);
            if (used.consumesAction()) {
                event.setCanceled(true);
                event.setCancellationResult(used);
                return;
            }
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        launch(entry, player, event.getItemStack(), event.getHand(), blockPoint(event.getHitVec().getLocation(), event.getHitVec().getDirection()));
    }

    private static InteractionResult blockUse(PlayerInteractEvent.RightClickBlock event, Level level, Player player) {
        BlockState state = level.getBlockState(event.getPos());
        InteractionResult result = state.useItemOn(event.getItemStack(), level, player, event.getHand(), event.getHitVec());
        if (result == InteractionResult.TRY_WITH_EMPTY_HAND) { return state.useWithoutItem(level, player, event.getHitVec()); }
        return result;
    }

    public static void onUseAir(PlayerInteractEvent.RightClickItem event) {
        Player player = event.getEntity();
        Entry entry = fires(player, event.getItemStack());
        if (entry == null || !entry.def().onAir()) { return; }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        Vec3 eye = player.getEyePosition();
        Vec3 end = eye.add(player.getLookAngle().scale(AIR_REACH));
        BlockHitResult hit = player.level().clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        Vec3 at = hit.getType() == HitResult.Type.BLOCK ? blockPoint(hit.getLocation(), hit.getDirection()) : end;
        launch(entry, player, event.getItemStack(), event.getHand(), at);
    }

    @Nullable private static Entry fires(Player player, ItemStack held) {
        if (held.isEmpty()) { return null; }
        Entry entry = ENTRIES.get(held.getItem());
        if (entry == null || player.getCooldowns().isOnCooldown(held)) { return null; }
        if (hasOwnUse(held.getItem(), entry.itemDef()) && !entry.def().replaceUse() && !player.isShiftKeyDown()) { return null; }
        return entry;
    }

    private static Vec3 blockPoint(Vec3 hit, Direction face) {
        return hit.add(face.getStepX() * FACE_OFFSET, face.getStepY() * FACE_OFFSET, face.getStepZ() * FACE_OFFSET);
    }

    private static void launch(Entry entry, Player player, ItemStack held, InteractionHand hand, Vec3 at) {
        if (player.level().isClientSide()) { return; }
        boolean cools = ContentItemRuns.allowed(player.level(), player, held, hand, entry.itemDef(), player.blockPosition(), player.getDirection());
        FireworkRockets.spawn(player.level(), at.x, at.y, at.z, FireworkRockets.stack(held, entry.def()), entry.def().burstMode());
        if (cools && entry.cooldown() > 0) { player.getCooldowns().addCooldown(held, entry.cooldown()); }
        if (entry.def().consume() && !player.getAbilities().instabuild) { held.shrink(1); }
    }
}
