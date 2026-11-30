package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.containers.ContainerLinks;
import mctmods.resourcedatapackloader.common.gui.PackGuiHandler;
import mctmods.resourcedatapackloader.common.gui.PouchInventory;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemVariant;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.util.Constants;

public class ContentContainerItem extends ContentItem {
    public static final String USES = "RdplUses";
    private static Boolean baubles;
    private final ContainerDef holds;

    public ContentContainerItem(ItemDef def) {
        super(def);
        this.holds = def.holds == null ? ContainerDef.plain(1) : def.holds;
        setMaxStackSize(1);
    }

    public ContainerDef holds(ItemStack stack) {
        ItemVariant found = variant(stack);
        return found != null && found.holds != null ? found.holds : holds;
    }

    public static int used(ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        return tag == null ? 0 : tag.getInteger(USES);
    }

    public static ItemStack worn(ItemStack stack, int used) {
        if (used <= 0 || !(stack.getItem() instanceof ContentContainerItem)) { return stack; }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null) { tag = new NBTTagCompound(); }
        tag.setInteger(USES, used);
        stack.setTagCompound(tag);
        return stack;
    }

    public static boolean spend(EntityPlayer player, ItemStack stack, ContainerDef def) {
        if (def.uses <= 0) { return true; }
        int used = used(stack);
        if (used >= def.uses) { return false; }
        worn(stack, used + 1);
        if (def.breaks && used + 1 >= def.uses) {
            if (!def.ender) { dropHeld(player, stack); }
            stack.shrink(1);
            player.world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_ITEM_BREAK, SoundCategory.PLAYERS, 1.0F, 1.0F);
        }
        return true;
    }

    private static void dropHeld(EntityPlayer player, ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        if (tag == null || !tag.hasKey(PouchInventory.HELD)) { return; }
        NBTTagList list = tag.getCompoundTag(PouchInventory.HELD).getTagList("Items", Constants.NBT.TAG_COMPOUND);
        for (int i = 0; i < list.tagCount(); i++) {
            ItemStack held = new ItemStack(list.getCompoundTagAt(i));
            if (!held.isEmpty()) { player.dropItem(held, false); }
        }
    }

    @Override public boolean showDurabilityBar(@Nonnull ItemStack stack) { return holds(stack).uses > 0 && used(stack) > 0; }

    @Override public double getDurabilityForDisplay(@Nonnull ItemStack stack) { return used(stack) / (double) holds(stack).uses; }

    @Override @Nonnull public EnumActionResult onItemUse(@Nonnull EntityPlayer player, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull EnumHand hand, @Nonnull EnumFacing facing, float hitX, float hitY, float hitZ) {
        EnumActionResult result = ContainerLinks.place(this, player, world, pos, hand, facing, hitX, hitY, hitZ);
        return result == EnumActionResult.PASS ? super.onItemUse(player, world, pos, hand, facing, hitX, hitY, hitZ) : result;
    }

    public static boolean listsContents(ItemStack stack) { return stack.getItem() instanceof ContentContainerItem && ((ContentContainerItem) stack.getItem()).holds.contentsLine; }

    public static boolean baubled() {
        if (baubles == null) { baubles = net.minecraftforge.fml.common.Loader.isModLoaded("baubles"); }
        return baubles;
    }

    @Override @Nonnull public ActionResult<ItemStack> onItemRightClick(@Nonnull World world, @Nonnull EntityPlayer player, @Nonnull EnumHand hand) {
        ItemStack held = player.getHeldItem(hand);
        if (world.isRemote) { return new ActionResult<>(EnumActionResult.SUCCESS, held); }
        PackGuiHandler.openHand(player, world, hand, PackGuiHandler.POUCH_MAIN, PackGuiHandler.POUCH_OFF);
        return new ActionResult<>(EnumActionResult.SUCCESS, held);
    }
}
