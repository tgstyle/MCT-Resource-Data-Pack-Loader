package mctmods.resourcedatapackloader.mixin.item;

import mctmods.resourcedatapackloader.common.blocks.ContentOverrides;
import mctmods.resourcedatapackloader.common.items.ItemTraits;
import mctmods.resourcedatapackloader.common.pack.definitions.blocks.OverrideDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraftforge.common.IRarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class) public abstract class MixinItem {
    @Inject(method = "getMaxItemUseDuration", at = @At("HEAD"), cancellable = true) private void rdpl$edibleDuration(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        if (ContentOverrides.edible((Item) (Object) this) != null) { cir.setReturnValue(32); }
    }

    @Inject(method = "getItemUseAction", at = @At("HEAD"), cancellable = true) private void rdpl$edibleAction(ItemStack stack, CallbackInfoReturnable<EnumAction> cir) {
        if (ContentOverrides.edible((Item) (Object) this) != null) { cir.setReturnValue(EnumAction.EAT); }
    }

    @Inject(method = "onItemRightClick", at = @At("HEAD"), cancellable = true) private void rdpl$edibleRightClick(World worldIn, EntityPlayer playerIn, EnumHand handIn, CallbackInfoReturnable<ActionResult<ItemStack>> cir) {
        OverrideDef.FoodDef food = ContentOverrides.edible((Item) (Object) this);
        if (food == null) { return; }
        ItemStack held = playerIn.getHeldItem(handIn);
        if (playerIn.canEat(food.alwaysEdible)) {
            playerIn.setActiveHand(handIn);
            cir.setReturnValue(new ActionResult<>(EnumActionResult.SUCCESS, held));
        }
        else { cir.setReturnValue(new ActionResult<>(EnumActionResult.FAIL, held)); }
    }

    @Inject(method = "onItemUseFinish", at = @At("HEAD"), cancellable = true) private void rdpl$edibleFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving, CallbackInfoReturnable<ItemStack> cir) {
        OverrideDef.FoodDef food = ContentOverrides.edible((Item) (Object) this);
        if (food == null || !(entityLiving instanceof EntityPlayer)) { return; }
        EntityPlayer player = (EntityPlayer) entityLiving;
        player.getFoodStats().addStats(food.heal, food.saturation);
        worldIn.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_PLAYER_BURP, SoundCategory.PLAYERS, 0.5F, worldIn.rand.nextFloat() * 0.1F + 0.9F);
        if (!worldIn.isRemote) {
            for (PotionEffectDef effect : food.effects) {
                PotionEffect built = PotionEffects.resolve(effect, effect.duration, effect.showParticles);
                if (built != null) { player.addPotionEffect(built); }
            }
        }
        StatBase used = StatList.getObjectUseStats(stack.getItem());
        if (used != null) { player.addStat(used); }
        if (player instanceof EntityPlayerMP) { CriteriaTriggers.CONSUME_ITEM.trigger((EntityPlayerMP) player, stack); }
        stack.shrink(1);
        cir.setReturnValue(stack);
    }

    @Inject(method = "getForgeRarity", at = @At("HEAD"), cancellable = true, remap = false) private void rdpl$rarity(ItemStack stack, CallbackInfoReturnable<IRarity> cir) {
        IRarity rarity = ItemTraits.rarity((Item) (Object) this, stack);
        if (rarity != null) { cir.setReturnValue(rarity); }
    }

    @Inject(method = "getItemEnchantability(Lnet/minecraft/item/ItemStack;)I", at = @At("HEAD"), cancellable = true, remap = false) private void rdpl$enchantability(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        Integer enchantability = ItemTraits.enchantability((Item) (Object) this);
        if (enchantability != null) { cir.setReturnValue(enchantability); }
    }
}
