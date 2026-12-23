package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.gui.ContentContainerMenu;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.util.ExtraMenuProvider;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import java.util.function.Supplier;
import javax.annotation.Nonnull;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class ContentContainerItem extends Item {
    public static final String USES = "RdplUses";
    private final ContainerDef container;

    public ContentContainerItem(ContainerDef container, Properties properties) {
        super(properties.stacksTo(1));
        this.container = container;
    }

    public ContainerDef holds() { return container; }

    public static boolean listsContents(ItemStack stack) { return stack.getItem() instanceof ContentContainerItem item && item.container.contentsLine(); }

    public static int used(ItemStack stack) { return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getIntOr(USES, 0); }

    public static ItemStack worn(ItemStack stack, int used) {
        if (used > 0 && stack.getItem() instanceof ContentContainerItem) { CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt(USES, used)); }
        return stack;
    }

    public static boolean spend(ServerPlayer player, ItemStack stack, ContainerDef def) {
        if (def.uses() <= 0) { return true; }
        int used = used(stack);
        if (used >= def.uses()) { return false; }
        worn(stack, used + 1);
        if (def.breaks() && used + 1 >= def.uses()) {
            if (!def.ender()) {
                for (ItemStack kept : ContentPouchInventory.held(stack)) { LineCompat.drop(player, kept); }
            }
            stack.shrink(1);
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        return true;
    }

    @Override public boolean isBarVisible(@Nonnull ItemStack stack) { return container.uses() > 0 && used(stack) > 0; }

    @Override public int getBarWidth(@Nonnull ItemStack stack) { return Math.round(13.0F - used(stack) * 13.0F / container.uses()); }

    @Override public int getBarColor(@Nonnull ItemStack stack) { return Mth.hsvToRgb(Math.max(0.0F, 1.0F - used(stack) / (float) container.uses()) / 3.0F, 1.0F, 1.0F); }

    @Override @Nonnull public InteractionResult useOn(@Nonnull UseOnContext context) {
        InteractionResult result = ContainerLinks.place(this, context);
        return result == InteractionResult.PASS ? super.useOn(context) : result;
    }

    @Override @Nonnull public InteractionResult use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (level.isClientSide() || !(player instanceof ServerPlayer server)) { return InteractionResult.SUCCESS; }
        open(server, held, () -> server.getItemInHand(hand), -1);
        return InteractionResult.CONSUME;
    }

    public void open(ServerPlayer player, ItemStack held, Supplier<ItemStack> source, int worn) {
        if (!spend(player, held, container)) {
            player.sendOverlayMessage(Component.translatable("rdpl.container.worn_out"));
            return;
        }
        reopen(player, held, source, worn);
    }

    public void reopen(ServerPlayer player, ItemStack held, Supplier<ItemStack> source, int worn) {
        Container inventory = container.ender() ? new ContentEnderInventory(player.level(), player.getUUID(), null, container, null) : new ContentPouchInventory(held, container);
        MenuProvider provider = new MenuProvider() {
            @Override @Nonnull public Component getDisplayName() { return held.getHoverName(); }

            @Override @Nonnull public AbstractContainerMenu createMenu(int id, @Nonnull Inventory bag, @Nonnull Player opening) { return new ContentContainerMenu(id, bag, inventory, container, held, source, worn); }
        };
        player.openMenu(new ExtraMenuProvider(provider, extra -> ContentContainerMenu.write(extra, container, worn, held)));
    }
}
