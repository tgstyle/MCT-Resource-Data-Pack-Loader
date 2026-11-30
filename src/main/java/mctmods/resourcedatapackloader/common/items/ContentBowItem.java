package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.blocks.ContentSetup;
import mctmods.resourcedatapackloader.common.entities.orders.OrderItems;
import mctmods.resourcedatapackloader.common.pack.definitions.items.BowDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.util.ContentMaterials;

import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemArrow;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.oredict.OreDictionary;

@SuppressWarnings("deprecation") public class ContentBowItem extends ItemBow implements IContentItem {
    private final ItemDef def;
    private final BowDef bow;

    public ContentBowItem(ItemDef def, BowDef bow) {
        this.def = def;
        this.bow = bow;
        setRegistryName(def.registryName);
        setTranslationKey(def.registryName.toString());
        setMaxDamage(bow.durability);
        addPropertyOverride(new ResourceLocation("pull"), (stack, world, holder) -> holder == null || !(holder.getActiveItemStack().getItem() instanceof ItemBow) ? 0.0F : pulled(stack.getMaxItemUseDuration() - holder.getItemInUseCount()));
        ContentSetup.apply(this, def.creativeTab);
    }

    public float pulled(int heldTicks) { return heldTicks / (20.0F * bow.drawTime); }

    @Override protected boolean isArrow(@Nonnull ItemStack stack) {
        if (bow.ammo.isEmpty()) { return super.isArrow(stack); }
        return !stack.isEmpty() && bow.ammo.contains(String.valueOf(stack.getItem().getRegistryName()));
    }

    @Override public boolean getIsRepairable(@Nonnull ItemStack toRepair, @Nonnull ItemStack repair) {
        ItemStack mended = bow.getRepair();
        return !mended.isEmpty() && OreDictionary.itemMatches(mended, repair, false) || ContentMaterials.hasOre(bow.repairOre, repair) || super.getIsRepairable(toRepair, repair);
    }

    @Override public void onPlayerStoppedUsing(@Nonnull ItemStack stack, @Nonnull World world, @Nonnull EntityLivingBase holder, int timeLeft) {
        if (!(holder instanceof EntityPlayer)) { return; }
        EntityPlayer player = (EntityPlayer) holder;
        boolean unlimited = player.capabilities.isCreativeMode || OrderItems.level(Enchantments.INFINITY, stack) > 0;
        ItemStack ammo = findAmmo(player);
        int held = ForgeEventFactory.onArrowLoose(stack, world, player, getMaxItemUseDuration(stack) - timeLeft, !ammo.isEmpty() || unlimited);
        if (held < 0 || ammo.isEmpty() && !unlimited) { return; }
        if (ammo.isEmpty()) { ammo = new ItemStack(Items.ARROW); }
        float power = getArrowVelocity(Math.round(held / bow.drawTime));
        if (power < 0.1F) { return; }
        boolean spared = player.capabilities.isCreativeMode || ammo.getItem() instanceof ItemArrow && ((ItemArrow) ammo.getItem()).isInfinite(ammo, stack, player);
        if (!world.isRemote) { loose(stack, world, player, ammo, power, spared); }
        world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_ARROW_SHOOT, SoundCategory.PLAYERS, 1.0F, 1.0F / (itemRand.nextFloat() * 0.4F + 1.2F) + power * 0.5F);
        if (!spared) {
            ammo.shrink(1);
            if (ammo.isEmpty()) { player.inventory.deleteStack(ammo); }
        }
        StatBase used = StatList.getObjectUseStats(this);
        if (used != null) { player.addStat(used); }
    }

    private void loose(ItemStack stack, World world, EntityPlayer player, ItemStack ammo, float power, boolean spared) {
        ItemArrow type = ammo.getItem() instanceof ItemArrow ? (ItemArrow) ammo.getItem() : (ItemArrow) Items.ARROW;
        EntityArrow arrow = customizeArrow(type.createArrow(world, ammo, player));
        arrow.shoot(player, player.rotationPitch, player.rotationYaw, 0.0F, power * 3.0F * bow.velocity, bow.inaccuracy);
        if (power == 1.0F) { arrow.setIsCritical(true); }
        arrow.setDamage(arrow.getDamage() * bow.damage);
        int strength = OrderItems.level(Enchantments.POWER, stack);
        if (strength > 0) { arrow.setDamage(arrow.getDamage() + strength * 0.5 + 0.5); }
        int punch = OrderItems.level(Enchantments.PUNCH, stack);
        if (punch > 0) { arrow.setKnockbackStrength(punch); }
        if (OrderItems.level(Enchantments.FLAME, stack) > 0) { arrow.setFire(100); }
        stack.damageItem(1, player);
        if (spared) { arrow.pickupStatus = EntityArrow.PickupStatus.CREATIVE_ONLY; }
        world.spawnEntity(arrow);
    }

    @Override @Nonnull public String getTranslationKey(@Nonnull ItemStack stack) { return ItemVariants.singleKey(this, def); }

    @Override @Nonnull public EnumRarity getRarity(@Nonnull ItemStack stack) { return ItemVariants.singleRarity(def); }
}
