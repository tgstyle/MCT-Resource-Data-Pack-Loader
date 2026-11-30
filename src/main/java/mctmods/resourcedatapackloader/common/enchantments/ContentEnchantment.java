package mctmods.resourcedatapackloader.common.enchantments;

import mctmods.resourcedatapackloader.common.pack.definitions.effects.EnchantmentDef;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.EnchantmentEffectDef;
import mctmods.resourcedatapackloader.common.stacks.StackModifiers;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.common.util.ItemMatch;
import mctmods.resourcedatapackloader.common.util.entity.ItemPull;
import mctmods.resourcedatapackloader.common.util.world.DayPhase;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.registries.ForgeRegistries;

public final class ContentEnchantment extends Enchantment {
    static final Map<String, Rarity> RARITIES = new LinkedHashMap<>();
    static final Map<String, EnchantmentCategory> CATEGORIES = new LinkedHashMap<>();
    static final Map<String, Predicate<DamageSource>> PROTECTIONS = new LinkedHashMap<>();
    static final Map<String, MobType> MOBS = new LinkedHashMap<>();
    private static final String ALL = "all";
    private static final List<ContentEnchantment> ATTRACTORS = new ArrayList<>();
    static {
        RARITIES.put("common", Rarity.COMMON);
        RARITIES.put("uncommon", Rarity.UNCOMMON);
        RARITIES.put("rare", Rarity.RARE);
        RARITIES.put("very_rare", Rarity.VERY_RARE);
        CATEGORIES.put(ALL, EnchantmentCategory.BREAKABLE);
        CATEGORIES.put("armor", EnchantmentCategory.ARMOR);
        CATEGORIES.put("armor_head", EnchantmentCategory.ARMOR_HEAD);
        CATEGORIES.put("armor_chest", EnchantmentCategory.ARMOR_CHEST);
        CATEGORIES.put("armor_legs", EnchantmentCategory.ARMOR_LEGS);
        CATEGORIES.put("armor_feet", EnchantmentCategory.ARMOR_FEET);
        CATEGORIES.put("weapon", EnchantmentCategory.WEAPON);
        CATEGORIES.put("digger", EnchantmentCategory.DIGGER);
        CATEGORIES.put("fishing_rod", EnchantmentCategory.FISHING_ROD);
        CATEGORIES.put("breakable", EnchantmentCategory.BREAKABLE);
        CATEGORIES.put("bow", EnchantmentCategory.BOW);
        CATEGORIES.put("wearable", EnchantmentCategory.WEARABLE);
        PROTECTIONS.put("all", source -> true);
        PROTECTIONS.put("fire", source -> source.is(DamageTypeTags.IS_FIRE));
        PROTECTIONS.put("fall", source -> source.is(DamageTypeTags.IS_FALL));
        PROTECTIONS.put("explosion", source -> source.is(DamageTypeTags.IS_EXPLOSION));
        PROTECTIONS.put("projectile", source -> source.is(DamageTypeTags.IS_PROJECTILE));
        MOBS.put("any", null);
        MOBS.put("undead", MobType.UNDEAD);
        MOBS.put("arthropod", MobType.ARTHROPOD);
        MOBS.put("illager", MobType.ILLAGER);
    }

    private final EnchantmentDef def;
    private final List<EnchantmentEffectDef> effects;
    @Nullable private final EnchantmentCategory named;
    private final List<ItemMatch> tagged = new ArrayList<>();

    public ContentEnchantment(EnchantmentDef def, List<EnchantmentEffectDef> effects) {
        super(rarity(def.rarity()), category(def.category()), slots(def.slots()));
        this.def = def;
        this.effects = effects;
        this.named = def.category().isEmpty() ? null : category(def.category());
        for (String entry : def.items()) {
            ItemMatch match = entry.startsWith("#") ? ItemMatch.parse(def.key(), entry) : null;
            if (match != null) { tagged.add(match); }
        }
        if (attracts()) { ATTRACTORS.add(this); }
    }

    private static Rarity rarity(String name) { return RARITIES.getOrDefault(name, Rarity.COMMON); }

    private static EnchantmentCategory category(String name) { return CATEGORIES.getOrDefault(name, EnchantmentCategory.BREAKABLE); }

    private static EquipmentSlot[] slots(List<String> names) {
        List<EquipmentSlot> slots = new ArrayList<>();
        for (String name : names) {
            if (!name.equals(StackModifiers.WORN)) { slots.add(EquipmentSlot.byName(name)); }
        }
        return slots.toArray(new EquipmentSlot[0]);
    }

    @Override @Nonnull public String getDescriptionId() { return def.name(); }

    @Override public int getMaxLevel() { return def.maxLevel(); }

    @Override public int getMinCost(int level) { return def.minBase() + def.minPerLevel() * (level - 1); }

    @Override public int getMaxCost(int level) { return def.maxBase() + def.maxPerLevel() * (level - 1); }

    @Override public boolean isTreasureOnly() { return def.treasure(); }

    @Override public boolean canApplyAtEnchantingTable(@Nonnull ItemStack stack) {
        Item item = stack.getItem();
        if (def.category().equals(ALL)) { return true; }
        if (named != null && named.canEnchant(item) && !(named == EnchantmentCategory.DIGGER && item instanceof HoeItem)) { return true; }
        if (def.items().contains(String.valueOf(ForgeRegistries.ITEMS.getKey(item)))) { return true; }
        for (ItemMatch each : tagged) {
            if (each.matches(stack)) { return true; }
        }
        return false;
    }

    @Override public boolean canEnchant(@Nonnull ItemStack stack) { return canApplyAtEnchantingTable(stack); }

    boolean worn() { return def.slots().contains(StackModifiers.WORN); }

    void wornApply(String trigger, @Nullable Entity affected, int level) { give(trigger, affected, level); }

    @Override public int getDamageProtection(int level, @Nonnull DamageSource source) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) { return 0; }
        return (int) sum("protection", effect -> !effect.fraction() && protects(effect, source), level);
    }

    private float sum(String type, Predicate<EnchantmentEffectDef> applies, int level) {
        float total = 0.0F;
        for (EnchantmentEffectDef effect : effects) {
            if (effect.type().equals(type) && DayPhase.holds(effect.when(), EnchantmentWorld.current()) && applies.test(effect)) { total += (float) effect.amount(level); }
        }
        return total;
    }

    private static boolean protects(EnchantmentEffectDef effect, DamageSource source) {
        for (String kind : effect.from()) {
            Predicate<DamageSource> covers = PROTECTIONS.get(kind);
            if (covers != null && covers.test(source)) { return true; }
        }
        return false;
    }

    @Override public float getDamageBonus(int level, @Nonnull MobType type, @Nonnull ItemStack stack) {
        return sum("damage", effect -> hits(effect.mob(), type), level);
    }

    private static boolean hits(String mob, MobType type) {
        MobType wanted = MOBS.get(mob);
        return wanted == null || type == wanted;
    }

    @Override protected boolean checkCompatibility(@Nonnull Enchantment other) {
        ResourceLocation key = ForgeRegistries.ENCHANTMENTS.getKey(other);
        return super.checkCompatibility(other) && (key == null || !def.incompatible().contains(key.toString()));
    }

    private float share(int level, DamageSource source) {
        return Mth.clamp(sum("protection", effect -> effect.fraction() && protects(effect, source), level), 0.0F, 1.0F);
    }

    static float armorShare(LivingEntity wearer, DamageSource source) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || source.is(DamageTypeTags.BYPASSES_EFFECTS)) { return 0.0F; }
        float total = 0.0F;
        for (ItemStack stack : wearer.getArmorSlots()) {
            for (Map.Entry<Enchantment, Integer> held : EnchantmentHelper.getEnchantments(stack).entrySet()) {
                if (held.getKey() instanceof ContentEnchantment content) { total += content.share(held.getValue(), source); }
            }
        }
        return Math.min(1.0F, total);
    }

    private boolean attracts() {
        for (EnchantmentEffectDef effect : effects) {
            if (effect.type().equals("attract_items")) { return true; }
        }
        return false;
    }

    static void pullFor(Player player) {
        for (ContentEnchantment each : ATTRACTORS) { each.pull(player); }
    }

    private void pull(LivingEntity holder) {
        int level = EnchantmentHelper.getEnchantmentLevel(this, holder);
        if (level <= 0) { return; }
        for (EnchantmentEffectDef effect : effects) {
            if (effect.type().equals("attract_items") && DayPhase.holds(effect.when(), holder.level())) { ItemPull.pull(holder, effect.radius(), effect.amount(level)); }
        }
    }

    @Override public void doPostAttack(@Nonnull LivingEntity attacker, @Nonnull Entity target, int level) { apply("attack", attacker, target, level); }

    @Override public void doPostHurt(@Nonnull LivingEntity victim, @Nonnull Entity attacker, int level) { apply("hurt", victim, attacker, level); }

    private void apply(String trigger, LivingEntity user, Entity affected, int level) {
        if (EnchantmentHelper.getEnchantmentLevel(this, user) > 0) { give(trigger, affected, level); }
    }

    private void give(String trigger, @Nullable Entity affected, int level) {
        if (!(affected instanceof LivingEntity living)) { return; }
        for (EnchantmentEffectDef effect : effects) {
            if (!effect.type().equals("apply_effect") || !effect.on().equals(trigger)) { continue; }
            MobEffect mobEffect = ContentEffects.find(effect.potion());
            if (mobEffect != null) { living.addEffect(new MobEffectInstance(mobEffect, effect.duration(level), effect.amplifier())); }
        }
    }
}
