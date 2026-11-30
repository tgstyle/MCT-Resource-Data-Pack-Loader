package mctmods.resourcedatapackloader.common.enchantments;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.EnchantmentDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.EnchantmentEffectDef;
import mctmods.resourcedatapackloader.common.stacks.StackModifiers;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.entity.ItemPull;
import mctmods.resourcedatapackloader.common.util.world.DayPhase;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class EnchantmentEvents {
    private static final float MAX_PROTECTION = 20.0F;
    private static final Map<String, TagKey<DamageType>> PROTECTIONS = Map.of("fire", DamageTypeTags.IS_FIRE, "fall", DamageTypeTags.IS_FALL, "explosion", DamageTypeTags.IS_EXPLOSION, "projectile", DamageTypeTags.IS_PROJECTILE);
    private static final Map<String, TagKey<EntityType<?>>> MOBS = Map.of("undead", EntityTypeTags.UNDEAD, "arthropod", EntityTypeTags.ARTHROPOD, "illager", EntityTypeTags.ILLAGER);

    private EnchantmentEvents() {}

    public static void hurt(LivingIncomingDamageEvent event) {
        LivingEntity victim = event.getEntity();
        DamageSource source = event.getSource();
        float amount = event.getAmount();
        float share = armorShare(victim, source);
        if (share > 0.0F) { amount *= 1.0F - share; }
        Entity cause = source.getEntity();
        if (cause instanceof Player attacker && source.getDirectEntity() == cause) {
            for (Map.Entry<EnchantmentDef, Integer> held : wornEnchantments(attacker).entrySet()) {
                amount += bonus(held.getKey(), held.getValue(), victim);
                give(held.getKey(), "attack", victim, held.getValue());
            }
        }
        if (victim instanceof Player wearer) {
            float points = 0.0F;
            for (Map.Entry<EnchantmentDef, Integer> held : wornEnchantments(wearer).entrySet()) {
                points += protection(held.getKey(), held.getValue(), source, wearer.level());
                give(held.getKey(), "hurt", cause, held.getValue());
            }
            if (points > 0 && !source.is(DamageTypeTags.BYPASSES_EFFECTS)) { amount *= 1.0F - Mth.clamp(points, 0.0F, MAX_PROTECTION) / 25.0F; }
        }
        event.setAmount(amount);
    }

    public static void playerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) { return; }
        for (EnchantmentDef def : ContentEnchantments.actives()) {
            for (EnchantmentEffectDef effect : def.effects()) {
                if (effect.type().equals("attract_items")) { pull(player, def, effect); }
            }
        }
    }

    private static void pull(Player player, EnchantmentDef def, EnchantmentEffectDef effect) {
        if (!DayPhase.holds(effect.when(), player.level())) { return; }
        Holder<Enchantment> holder = player.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(ResourceKey.create(Registries.ENCHANTMENT, def.key())).orElse(null);
        if (holder == null) { return; }
        int level = EnchantmentHelper.getEnchantmentLevel(holder, player);
        if (level > 0) { ItemPull.pull(player, effect.radius(), effect.amount(level)); }
    }

    private static float armorShare(LivingEntity wearer, DamageSource source) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || source.is(DamageTypeTags.BYPASSES_EFFECTS)) { return 0.0F; }
        float total = 0.0F;
        for (EquipmentSlot slot : EquipmentSlot.VALUES) {
            if (slot.getType() != EquipmentSlot.Type.HUMANOID_ARMOR) { continue; }
            for (Map.Entry<EnchantmentDef, Integer> held : enchantmentsOf(wearer.getItemBySlot(slot)).entrySet()) {
                total += Mth.clamp(sum(held.getKey(), "protection", held.getValue(), wearer.level(), effect -> effect.fraction() && protects(effect, source)), 0.0F, 1.0F);
            }
        }
        return Math.min(1.0F, total);
    }

    private static Map<EnchantmentDef, Integer> wornEnchantments(Player player) {
        Map<EnchantmentDef, Integer> found = new LinkedHashMap<>();
        for (ItemStack stack : ContentCurios.worn(player, held -> !held.isEmpty())) {
            for (Map.Entry<EnchantmentDef, Integer> held : enchantmentsOf(stack).entrySet()) {
                if (held.getKey().slots().contains(StackModifiers.WORN)) { found.merge(held.getKey(), held.getValue(), Integer::sum); }
            }
        }
        return found;
    }

    private static Map<EnchantmentDef, Integer> enchantmentsOf(ItemStack stack) {
        Map<EnchantmentDef, Integer> found = new LinkedHashMap<>();
        ItemEnchantments held = stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);
        for (Object2IntMap.Entry<Holder<Enchantment>> entry : held.entrySet()) {
            Identifier key = entry.getKey().unwrapKey().map(ResourceKey::identifier).orElse(null);
            EnchantmentDef def = key == null ? null : ContentEnchantments.active(key);
            if (def != null) { found.merge(def, entry.getIntValue(), Integer::sum); }
        }
        return found;
    }

    private static float sum(EnchantmentDef def, String type, int level, @Nullable Level world, Predicate<EnchantmentEffectDef> applies) {
        float total = 0.0F;
        for (EnchantmentEffectDef effect : def.effects()) {
            if (effect.type().equals(type) && DayPhase.holds(effect.when(), world) && applies.test(effect)) { total += (float) effect.amount(level); }
        }
        return total;
    }

    private static int protection(EnchantmentDef def, int level, DamageSource source, Level world) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) { return 0; }
        return (int) sum(def, "protection", level, world, effect -> !effect.fraction() && protects(effect, source));
    }

    private static float bonus(EnchantmentDef def, int level, LivingEntity victim) { return sum(def, "damage", level, victim.level(), effect -> hits(effect.mob(), victim)); }

    private static boolean protects(EnchantmentEffectDef effect, DamageSource source) {
        for (String kind : effect.from()) {
            if (kind.equals("all")) { return true; }
            TagKey<DamageType> tag = PROTECTIONS.get(kind);
            if (tag != null && source.is(tag)) { return true; }
        }
        return false;
    }

    private static boolean hits(String mob, LivingEntity victim) {
        TagKey<EntityType<?>> wanted = MOBS.get(mob);
        return wanted == null || victim.typeHolder().is(wanted);
    }

    private static void give(EnchantmentDef def, String trigger, @Nullable Entity affected, int level) {
        if (!(affected instanceof LivingEntity living)) { return; }
        for (EnchantmentEffectDef effect : def.effects()) {
            if (!effect.type().equals("apply_effect") || !effect.on().equals(trigger) || !DayPhase.holds(effect.when(), living.level())) { continue; }
            Holder<MobEffect> mobEffect = ContentEffects.find(effect.potion());
            if (mobEffect != null) { living.addEffect(new MobEffectInstance(mobEffect, effect.duration(level), effect.amplifier())); }
        }
    }
}
