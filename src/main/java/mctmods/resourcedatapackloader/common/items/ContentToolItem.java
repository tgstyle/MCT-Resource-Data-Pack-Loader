package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;

import java.util.Collections;
import java.util.Set;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;

@SuppressWarnings("deprecation") public class ContentToolItem extends ItemTool implements IContentItem {
    private final ItemDef def;

    public ContentToolItem(ItemDef def, Item.ToolMaterial material, float damage, float speed, Set<Block> effective) {
        super(damage, speed, material, effective == null ? Collections.emptySet() : effective);
        this.def = def;
        setRegistryName(def.registryName);
        setTranslationKey(def.registryName.toString());
        ContentSetup.apply(this, def.creativeTab);
    }

    @Override public boolean getIsRepairable(@Nonnull ItemStack toRepair, @Nonnull ItemStack repair) { return ContentMaterials.repairsByOre(getToolMaterialName(), repair) || super.getIsRepairable(toRepair, repair); }

    @Override @Nonnull public String getTranslationKey(@Nonnull ItemStack stack) { return ItemVariants.singleKey(this, def); }

    @Override @Nonnull public EnumRarity getRarity(@Nonnull ItemStack stack) { return ItemVariants.singleRarity(def); }

    @Override @Nonnull public ActionResult<ItemStack> onItemRightClick(@Nonnull World world, @Nonnull EntityPlayer player, @Nonnull EnumHand hand) { return ChargeLeap.start(this, player, hand, super.onItemRightClick(world, player, hand)); }

    @Override public int getMaxItemUseDuration(@Nonnull ItemStack stack) { return ChargeLeap.duration(stack, super.getMaxItemUseDuration(stack)); }

    @Override @Nonnull public EnumAction getItemUseAction(@Nonnull ItemStack stack) { return ChargeLeap.action(stack, super.getItemUseAction(stack)); }

    @Override public void onPlayerStoppedUsing(@Nonnull ItemStack stack, @Nonnull World world, @Nonnull EntityLivingBase entity, int timeLeft) { ChargeLeap.release(stack, world, entity, timeLeft); }
}
