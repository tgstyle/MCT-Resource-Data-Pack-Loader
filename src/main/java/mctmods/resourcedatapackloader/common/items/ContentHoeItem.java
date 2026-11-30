package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;

import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;

@SuppressWarnings("deprecation") public class ContentHoeItem extends ItemHoe implements IContentItem {
    private final ItemDef def;

    public ContentHoeItem(ItemDef def, Item.ToolMaterial material) {
        super(material);
        this.def = def;
        setRegistryName(def.registryName);
        setTranslationKey(def.registryName.toString());
        ContentSetup.apply(this, def.creativeTab);
    }

    @Override public boolean getIsRepairable(@Nonnull ItemStack toRepair, @Nonnull ItemStack repair) {
        ItemStack mended = toolMaterial.getRepairItemStack();
        return ContentMaterials.repairsByOre(getMaterialName(), repair) || !mended.isEmpty() && OreDictionary.itemMatches(mended, repair, false) || super.getIsRepairable(toRepair, repair);
    }

    @Override @Nonnull public String getTranslationKey(@Nonnull ItemStack stack) { return ItemVariants.singleKey(this, def); }

    @Override @Nonnull public EnumRarity getRarity(@Nonnull ItemStack stack) { return ItemVariants.singleRarity(def); }

    @Override @Nonnull public ActionResult<ItemStack> onItemRightClick(@Nonnull World world, @Nonnull EntityPlayer player, @Nonnull EnumHand hand) { return ChargeLeap.start(this, player, hand, super.onItemRightClick(world, player, hand)); }

    @Override public int getMaxItemUseDuration(@Nonnull ItemStack stack) { return ChargeLeap.duration(stack, super.getMaxItemUseDuration(stack)); }

    @Override @Nonnull public EnumAction getItemUseAction(@Nonnull ItemStack stack) { return ChargeLeap.action(stack, super.getItemUseAction(stack)); }

    @Override public void onPlayerStoppedUsing(@Nonnull ItemStack stack, @Nonnull World world, @Nonnull EntityLivingBase entity, int timeLeft) { ChargeLeap.release(stack, world, entity, timeLeft); }
}
