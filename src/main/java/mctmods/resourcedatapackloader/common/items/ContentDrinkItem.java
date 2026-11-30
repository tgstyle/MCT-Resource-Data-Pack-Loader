package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemVariant;
import mctmods.resourcedatapackloader.common.util.ContentEffects;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

public final class ContentDrinkItem extends Item {
    private final ItemDef def;
    @Nullable private final MobEffectInstance effect;
    private final List<Chance> chances = new ArrayList<>();
    private final int healAmount;
    private final float saturation;
    @Nullable private Item container;

    private record Chance(MobEffectInstance effect, int chance) {}

    public ContentDrinkItem(ItemDef def, ItemVariant variant, Properties properties) {
        super(properties);
        this.def = def;
        this.effect = ContentEffects.parse(variant.id(), variant.potion());
        this.healAmount = variant.healAmount();
        this.saturation = variant.saturation();
        for (var each : variant.potions()) {
            MobEffectInstance parsed = ContentEffects.parse(variant.id(), each.potion() + "," + each.duration() + "," + each.amplifier());
            if (parsed != null) { chances.add(new Chance(parsed, each.chance())); }
        }
    }

    public void resolveContainer(@Nullable Item item) { container = item; }

    @Override public int getUseDuration(@Nonnull ItemStack stack, @Nonnull LivingEntity entity) { return def.useDuration(); }

    @Override @Nonnull public UseAnim getUseAnimation(@Nonnull ItemStack stack) { return def.eat() ? UseAnim.EAT : UseAnim.DRINK; }

    @Override @Nonnull public InteractionResultHolder<ItemStack> use(@Nonnull Level level, @Nonnull Player player, @Nonnull InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(player.getItemInHand(hand));
    }

    @Override @Nonnull public ItemStack finishUsingItem(@Nonnull ItemStack stack, @Nonnull Level level, @Nonnull LivingEntity entity) {
        if (!level.isClientSide()) {
            if (effect != null) { entity.addEffect(ContentEffects.copy(effect)); }
            for (Chance each : chances) { if (level.random.nextInt(100) < each.chance()) { entity.addEffect(ContentEffects.copy(each.effect())); } }
            if (entity instanceof Player fed) { fed.getFoodData().eat(healAmount, saturation); }
        }
        ContentItemRuns.used(this, def, level, entity, stack);
        if (entity instanceof Player player && player.getAbilities().instabuild) { return stack; }
        stack.shrink(1);
        return ContentItemRuns.withContainer(container, stack, entity);
    }

    @Override public void appendHoverText(@Nonnull ItemStack stack, @Nonnull Item.TooltipContext context, @Nonnull List<Component> tooltip, @Nonnull TooltipFlag flag) { ContentEffects.tooltip(effect, tooltip); }
}
