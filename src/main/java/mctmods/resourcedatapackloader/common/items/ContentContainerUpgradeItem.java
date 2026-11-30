package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.containers.ContentContainerItemUpgrades;
import mctmods.resourcedatapackloader.common.containers.ContentContainerUpgrades;
import mctmods.resourcedatapackloader.common.pack.definitions.containers.ContainerUpgradeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ContentContainerUpgradeItem extends ContentItem {
    private final ContainerUpgradeDef upgrade;
    private final int cooldown;

    public ContentContainerUpgradeItem(ItemDef def) {
        super(def);
        this.upgrade = def.upgrade == null ? ContainerUpgradeDef.PLAIN : def.upgrade;
        this.cooldown = def.cooldown;
    }

    @Override @Nonnull public EnumActionResult onItemUseFirst(@Nonnull EntityPlayer player, @Nonnull World world, @Nonnull BlockPos pos, @Nonnull EnumFacing side, float hitX, float hitY, float hitZ, @Nonnull EnumHand hand) {
        EnumActionResult result = ContentContainerUpgrades.use(upgrade, this, player, hand, world, pos, side);
        finish(player, hand, result);
        return result;
    }

    @Override @Nonnull public ActionResult<ItemStack> onItemRightClick(@Nonnull World world, @Nonnull EntityPlayer player, @Nonnull EnumHand hand) {
        EnumActionResult result = ContentContainerItemUpgrades.use(upgrade, this, player, hand);
        if (result == EnumActionResult.PASS) { return super.onItemRightClick(world, player, hand); }
        finish(player, hand, result);
        return new ActionResult<>(result, player.getHeldItem(hand));
    }

    private void finish(EntityPlayer player, EnumHand hand, EnumActionResult result) {
        if (result != EnumActionResult.SUCCESS || player.world.isRemote) { return; }
        if (upgrade.consume && !player.capabilities.isCreativeMode) { player.getHeldItem(hand).shrink(1); }
        ItemVariants.cooldown(player, this, cooldown);
    }
}
