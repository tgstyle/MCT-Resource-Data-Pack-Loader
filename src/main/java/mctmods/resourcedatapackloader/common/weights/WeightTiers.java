package mctmods.resourcedatapackloader.common.weights;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.weights.WeightDef;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.core.util.text.Lang;

import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;

final class WeightTiers {
    private static final UUID HEAVY = UUID.fromString("b7c2e914-5d38-4a6f-8e01-3f9a7d2c6b58");
    private static final int REFRESH = 40;
    private static final int LENGTH = 60;

    private WeightTiers() {}

    static int pick(WeightDef settings, int total, int limit) {
        if (limit <= 0) { return -1; }
        int reached = -1;
        List<WeightDef.Tier> tiers = settings.tiers;
        for (int index = 0; index < tiers.size(); index++) {
            if (total > tiers.get(index).above * limit) { reached = index; }
        }
        return reached;
    }

    static void sync(EntityPlayer player, PlayerWeights.Entry entry, WeightDef settings, int tier) {
        WeightDef.Tier now = tier < 0 ? null : settings.tiers.get(tier);
        entry.stop = now != null && !now.sprint;
        entry.exhaustion = now == null ? 0.0D : now.exhaustion / 20.0D;
        entry.heavy = now != null && (entry.stop || entry.exhaustion > 0.0D || !now.effects.isEmpty());
        speed(player, now == null ? 0.0D : now.speed);
        if (tier != entry.tier && now != null && !now.message.isEmpty()) { player.sendStatusMessage(new TextComponentTranslation(now.message), true); }
        int before = entry.tier;
        entry.tier = tier;
        if (tier == before) { return; }
        ScriptEventHandlers.weightTier(player, before, tier);
        if (settings.hudActionBar) { announce(player, entry); }
    }

    private static void announce(EntityPlayer player, PlayerWeights.Entry entry) {
        String speed = String.format(Locale.ROOT, "%.4f", player.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).getAttributeValue());
        Says.bar(player, "", TextFormatting.GREEN, Lang.tr(player, "rdpl.weight.bar", player.getName(), PlayerWeights.thousandths(entry.total), PlayerWeights.thousandths(entry.limit), entry.tier + 1, speed));
    }

    static void clear(EntityPlayer player) { speed(player, 0.0D); }

    static void hold(EntityPlayer player, PlayerWeights.Entry entry) {
        if (entry.stop) { player.setSprinting(false); }
        if (entry.exhaustion > 0.0D) { player.addExhaustion((float) entry.exhaustion); }
        if (player.ticksExisted % REFRESH != 0) { return; }
        for (PotionEffectDef effect : ContentWeights.settings().tiers.get(entry.tier).effects) {
            PotionEffect built = PotionEffects.resolve(effect, LENGTH, false);
            if (built != null) { player.addPotionEffect(built); }
        }
    }

    static boolean jumps(WeightDef settings, int tier) { return tier < 0 || settings.tiers.get(tier).jump; }

    private static void speed(EntityPlayer player, double change) {
        IAttributeInstance attribute = player.getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED);
        AttributeModifier held = attribute.getModifier(HEAVY);
        if (held != null && held.getAmount() == change) { return; }
        if (held != null) { attribute.removeModifier(HEAVY); }
        if (change != 0.0D) { attribute.applyModifier(new AttributeModifier(HEAVY, "rdpl weight", change, 2).setSaved(false)); }
    }
}
