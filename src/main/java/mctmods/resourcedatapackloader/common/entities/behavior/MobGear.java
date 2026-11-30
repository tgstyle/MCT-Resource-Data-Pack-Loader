package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.RankRandomDef;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Enums;

import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

public final class MobGear {
    private static final EquipmentSlot[] ARMOR = { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };

    private static final float VANILLA_DROP_CHANCE = 0.085F;

    private MobGear() {}

    public static void fixed(Mob mob, Map<String, String> equipment, float dropChance, String owner) {
        for (Map.Entry<String, String> entry : equipment.entrySet()) {
            EquipmentSlot slot = slot(entry.getKey());
            if (slot == null) {
                ContentLog.LOGGER.error("Entity variant {} names equipment slot '{}', which is not one of mainhand, offhand, head, chest, legs or feet", owner, entry.getKey());
                continue;
            }
            Item item = ContentStacks.item(ResourceLocation.tryParse(entry.getValue()));
            if (item == null) {
                ContentLog.LOGGER.error("Entity variant {} gives {}, which nothing registers", owner, entry.getValue());
                continue;
            }
            mob.setItemSlot(slot, new ItemStack(item));
            mob.setDropChance(slot, dropChance);
        }
    }

    public static void replace(Mob mob, Map<String, String> equipment, String owner) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            mob.setItemSlot(slot, ItemStack.EMPTY);
            mob.setDropChance(slot, VANILLA_DROP_CHANCE);
        }
        fixed(mob, equipment, VANILLA_DROP_CHANCE, owner);
    }

    public static void place(Mob mob, EquipmentSlot slot, ItemStack stack, float dropChance) {
        if (!mob.getItemBySlot(slot).isEmpty()) { return; }
        mob.setItemSlot(slot, stack);
        mob.setDropChance(slot, dropChance);
    }

    public static void random(Mob mob, float armor, float armorPiece, float weapon, float offhand, float enchant, RankRandomDef random, boolean digs, float dropChance) {
        RandomSource rand = mob.getRandom();
        if (rand.nextFloat() < armor) {
            for (EquipmentSlot slot : ARMOR) {
                if (slot != EquipmentSlot.HEAD && rand.nextFloat() >= armorPiece) { continue; }
                give(mob, slot, enchant, random, dropChance);
            }
        }
        if (!digs && !(mob instanceof RangedAttackMob) && rand.nextFloat() < weapon) { give(mob, EquipmentSlot.MAINHAND, enchant, random, dropChance); }
        if (rand.nextFloat() < offhand) { give(mob, EquipmentSlot.OFFHAND, enchant, random, dropChance); }
    }

    private static void give(Mob mob, EquipmentSlot slot, float enchant, RankRandomDef random, float dropChance) {
        if (!mob.getItemBySlot(slot).isEmpty()) { return; }
        List<Item> pool = MobGearPool.pool(slot, random.exclude());
        if (pool.isEmpty()) { return; }
        RandomSource rand = mob.getRandom();
        ItemStack stack = new ItemStack(pool.get(rand.nextInt(pool.size())));
        if (rand.nextFloat() < enchant) { stack = EnchantmentHelper.enchantItem(rand, stack, random.enchantMin() + rand.nextInt(random.enchantMax() - random.enchantMin() + 1), enchantable(mob, random.treasure())); }
        mob.setItemSlot(slot, stack);
        mob.setDropChance(slot, dropChance);
    }

    private static Stream<Holder<Enchantment>> enchantable(Mob mob, boolean treasure) {
        return mob.level().registryAccess().registryOrThrow(Registries.ENCHANTMENT).holders().filter(held -> treasure || !held.is(EnchantmentTags.TREASURE)).map(held -> held);
    }

    @Nullable static EquipmentSlot slot(String name) { return Enums.byName(EquipmentSlot.class, name); }
}
