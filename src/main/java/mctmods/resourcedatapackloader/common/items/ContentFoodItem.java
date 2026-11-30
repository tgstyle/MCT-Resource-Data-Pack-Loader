package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.ContentEffects;

import java.util.function.Consumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;

public final class ContentFoodItem extends Item {
    private final ItemDef def;
    @Nullable private final MobEffectInstance effect;

    public ContentFoodItem(ItemDef def, @Nullable MobEffectInstance effect, Properties properties) {
        super(properties);
        this.def = def;
        this.effect = effect;
    }

    @Override @Nonnull public ItemStack finishUsingItem(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity) {
        ItemStack copy = stack.copy();
        ItemStack left = super.finishUsingItem(stack, level, entity);
        ContentItemRuns.used(this, def, level, entity, copy);
        if (entity instanceof Player player && player.getAbilities().instabuild) { return left; }
        return ContentItemRuns.withContainer(def.container().isEmpty() ? null : ContentStacks.find(def.key(), def.container()), left, entity);
    }

    @SuppressWarnings("deprecation") @Override public void appendHoverText(@Nonnull ItemStack stack, @Nonnull Item.TooltipContext context, @Nonnull TooltipDisplay display, @Nonnull Consumer<Component> tooltip, @Nonnull TooltipFlag flag) { ContentEffects.tooltip(effect, tooltip); }
}
