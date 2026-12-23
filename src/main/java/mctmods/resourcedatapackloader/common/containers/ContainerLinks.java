package mctmods.resourcedatapackloader.common.containers;

import mctmods.resourcedatapackloader.common.blocks.container.ContentContainerBlock;
import mctmods.resourcedatapackloader.common.items.ContentContainerItem;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class ContainerLinks {
    private static final Map<Item, ContentContainerBlock> PLACES = new HashMap<>();
    private static final Map<Block, Item> BACK = new HashMap<>();
    private static final Set<String> TOLD = new HashSet<>();
    private static boolean built;

    private ContainerLinks() {}

    private static boolean otherShape(ContainerDef a, ContainerDef b) { return a.rows() != b.rows() || a.columns() != b.columns() || a.ender() != b.ender(); }

    private static void told(String text, String problem) {
        if (TOLD.add(text + problem)) { ContentLog.LOGGER.error("The washesTo {} {}, so nothing is washed", text, problem); }
    }

    public static synchronized void reset() {
        built = false;
        PLACES.clear();
        BACK.clear();
        TOLD.clear();
    }

    private static synchronized void build() {
        if (built) { return; }
        built = true;
        for (Item item : BuiltInRegistries.ITEM) {
            if (!(item instanceof ContentContainerItem pouch)) { continue; }
            ItemDef def = ContentRegistry.itemDef(BuiltInRegistries.ITEM.getKey(item));
            if (def != null && def.derived() != null) {
                ContentLog.LOGGER.warn("The derived container item {} is a copy, so the container link stays with its base", BuiltInRegistries.ITEM.getKey(item));
                continue;
            }
            if (pouch.holds().carry().placesAs().isEmpty()) { continue; }
            String text = pouch.holds().carry().placesAs();
            ResourceLocation id = ResourceLocation.tryParse(text);
            Block block = Registered.find(BuiltInRegistries.BLOCK, id);
            if (!(block instanceof ContentContainerBlock pack)) {
                ContentLog.LOGGER.error("The container item {} names placesAs {}, which is no container block, so it cannot be placed", BuiltInRegistries.ITEM.getKey(item), text);
                continue;
            }
            ContainerDef there = pack.container();
            if (otherShape(pouch.holds(), there) || !(there.keepContents() || there.ender())) {
                ContentLog.LOGGER.error("The container item {} names placesAs {}, which needs the same rows, columns and ender, and keepContents (or ender) on the block, so it cannot be placed", BuiltInRegistries.ITEM.getKey(item), text);
                continue;
            }
            PLACES.put(item, pack);
            BACK.put(block, item);
        }
    }

    public static ItemStack washed(ItemStack stack) {
        if (!(stack.getItem() instanceof ContentContainerItem pouch)) { return ItemStack.EMPTY; }
        String text = pouch.holds().carry().washesTo();
        if (text.isEmpty()) { return ItemStack.EMPTY; }
        ResourceLocation id = ResourceLocation.tryParse(text);
        Item to = Registered.find(BuiltInRegistries.ITEM, id);
        if (!(to instanceof ContentContainerItem washed)) {
            told(text, "names no container item");
            return ItemStack.EMPTY;
        }
        if (otherShape(pouch.holds(), washed.holds())) {
            told(text, "names a container item of other rows, columns or ender");
            return ItemStack.EMPTY;
        }
        ItemStack result = new ItemStack(to);
        result.applyComponents(stack.getComponentsPatch());
        return result;
    }

    @Nullable public static Block placedAs(Item item) {
        build();
        return PLACES.get(item);
    }

    public static Set<ResourceLocation> placedForms(Set<ResourceLocation> items) {
        build();
        Set<ResourceLocation> blocks = new LinkedHashSet<>();
        for (ResourceLocation id : items) {
            ContentContainerBlock block = PLACES.get(BuiltInRegistries.ITEM.get(id));
            if (block != null) { blocks.add(BuiltInRegistries.BLOCK.getKey(block)); }
        }
        return blocks;
    }

    @Nullable public static Item source(Block block) {
        build();
        return BACK.get(block);
    }

    public static ItemStack dropFor(ContentContainerBlock block) {
        build();
        Item item = BACK.get(block);
        return new ItemStack(item == null ? block.asItem() : item);
    }

    @Nullable public static ContainerDef wears(ContentContainerBlock block) { return dropFor(block).getItem() instanceof ContentContainerItem item ? item.holds() : null; }

    public static InteractionResult place(ContentContainerItem item, UseOnContext use) {
        build();
        Player player = use.getPlayer();
        ContentContainerBlock block = player != null && player.isShiftKeyDown() ? PLACES.get(item) : null;
        if (block == null) { return InteractionResult.PASS; }
        ItemStack held = use.getItemInHand();
        BlockPlaceContext context = new BlockPlaceContext(use);
        BlockPos at = context.getClickedPos();
        Level level = use.getLevel();
        if (!context.canPlace() || !player.mayUseItemAt(at, use.getClickedFace(), held)) { return InteractionResult.FAIL; }
        BlockState state = block.getStateForPlacement(context);
        if (!fits(level, at, state, player)) { return InteractionResult.FAIL; }
        if (level.isClientSide()) { return InteractionResult.SUCCESS; }
        if (!level.setBlock(at, state, Block.UPDATE_ALL_IMMEDIATE) || !level.getBlockState(at).is(block)) { return InteractionResult.FAIL; }
        BlockItem.updateCustomBlockEntityTag(level, player, at, held);
        BlockEntity placed = level.getBlockEntity(at);
        if (placed != null) {
            placed.applyComponentsFromItemStack(held);
            placed.setChanged();
        }
        block.setPlacedBy(level, at, state, player, held);
        block.placedOn(level, at, use.getClickedFace());
        SoundType sound = state.getSoundType(level, at, player);
        level.playSound(null, at, sound.getPlaceSound(), SoundSource.BLOCKS, (sound.getVolume() + 1.0F) / 2.0F, sound.getPitch() * 0.8F);
        level.gameEvent(GameEvent.BLOCK_PLACE, at, GameEvent.Context.of(player, state));
        if (!player.getAbilities().instabuild) { held.shrink(1); }
        return InteractionResult.SUCCESS;
    }

    private static boolean fits(Level level, BlockPos at, @Nullable BlockState state, Player player) {
        return state != null && state.canSurvive(level, at) && level.isUnobstructed(state, at, CollisionContext.of(player));
    }
}
