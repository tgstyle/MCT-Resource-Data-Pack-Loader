package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.affixes.ContentAffixes;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.ContentEffects;
import mctmods.resourcedatapackloader.core.integration.curios.ContentCurios;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.equipment.Equippable;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class ContentWorn {
    private static final int POLL = 20;
    private static final int LENGTH = 40;
    private static final String SLOT_NAME = "worn";
    private static final String ARMOR_NAME = "wornarmor";
    private static final String KNOCKBACK_NAME = "wornknockback";
    private static final EquipmentSlot[] ARMOR = {EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD};
    private static final Set<UUID> SHRUNK = new HashSet<>();
    private static Map<Item, Held> worn;
    private static List<Entry> everything;

    private ContentWorn() {}

    private record Entry(Holder<Attribute> attribute, Identifier id, AttributeModifier modifier) {}

    private record Effect(Holder<MobEffect> effect, PotionEffectDef def) {}

    private record Held(boolean slotted, boolean health, List<Effect> effects, List<Entry> entries) {}

    public static List<ItemAttributeModifiers.Entry> armorModifiers(ItemDef def, EquipmentSlotGroup group) {
        List<ItemAttributeModifiers.Entry> made = new ArrayList<>();
        for (Entry entry : entries(def.key(), def, ARMOR_NAME)) { made.add(new ItemAttributeModifiers.Entry(entry.attribute(), entry.modifier(), group)); }
        if (def.wear() != null && def.wear().knockbackResistance() > 0.0F) {
            Identifier id = Identifier.tryBuild(def.key().getNamespace(), def.key().getPath() + "/" + KNOCKBACK_NAME);
            if (id != null) { made.add(new ItemAttributeModifiers.Entry(Attributes.KNOCKBACK_RESISTANCE, new AttributeModifier(id, def.wear().knockbackResistance(), AttributeModifier.Operation.ADD_VALUE), group)); }
        }
        return made;
    }

    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide() || event.getSlot().getType() != EquipmentSlot.Type.HUMANOID_ARMOR) { return; }
        Held held = table().get(event.getFrom().getItem());
        if (held != null && held.health()) { SHRUNK.add(player.getUUID()); }
    }

    public static void onPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        if (player.level().isClientSide()) { return; }
        if (SHRUNK.remove(player.getUUID()) && player.getHealth() > player.getMaxHealth()) { player.setHealth(player.getMaxHealth()); }
        if (player.tickCount % POLL != 0) { return; }
        List<ItemStack> curios = ContentCurios.worn(player, held -> !held.isEmpty());
        ContentAffixes.syncWorn(player, curios);
        if (table().isEmpty()) { return; }
        Set<Identifier> wanted = new HashSet<>();
        for (ItemStack stack : curios) { hold(player, stack, true, wanted); }
        for (EquipmentSlot slot : ARMOR) {
            ItemStack stack = player.getItemBySlot(slot);
            if (!stack.isEmpty() && stack.canEquip(slot, player)) { hold(player, stack, false, wanted); }
        }
        for (Entry entry : everything) {
            if (wanted.contains(entry.id())) { continue; }
            AttributeInstance instance = player.getAttribute(entry.attribute());
            if (instance == null || instance.getModifier(entry.id()) == null) { continue; }
            instance.removeModifier(entry.id());
            if (entry.attribute().value() == Attributes.MAX_HEALTH.value() && player.getHealth() > player.getMaxHealth()) { player.setHealth(player.getMaxHealth()); }
        }
    }

    private static void hold(Player player, ItemStack stack, boolean curio, Set<Identifier> wanted) {
        Held held = table().get(stack.getItem());
        if (held == null || curio && !held.slotted()) { return; }
        for (Effect effect : held.effects()) { refresh(player, effect); }
        if (!curio && stack.getItem() instanceof ContentArmorItem) { return; }
        for (Entry entry : held.entries()) {
            wanted.add(entry.id());
            AttributeInstance instance = player.getAttribute(entry.attribute());
            if (instance != null && instance.getModifier(entry.id()) == null) { instance.addTransientModifier(entry.modifier()); }
        }
    }

    private static Map<Item, Held> table() {
        if (worn == null) { build(); }
        return worn;
    }

    private static boolean shrinks(ItemDef def) {
        for (AttributeDef asked : def.wornAttributes()) {
            Holder<Attribute> attribute = ContentAttributes.lookup(asked.attribute());
            if (attribute != null && attribute.value() == Attributes.MAX_HEALTH.value()) { return true; }
        }
        return false;
    }

    private static List<Entry> entries(Identifier key, ItemDef def, String prefix) {
        List<Entry> made = new ArrayList<>();
        for (int index = 0; index < def.wornAttributes().size(); index++) {
            AttributeDef asked = def.wornAttributes().get(index);
            Holder<Attribute> attribute = ContentAttributes.find(asked.attribute(), key);
            Identifier id = Identifier.tryBuild(key.getNamespace(), key.getPath() + "/" + prefix + "/" + index);
            if (attribute == null || id == null) { continue; }
            made.add(new Entry(attribute, id, new AttributeModifier(id, asked.amount(), AttributeModifier.Operation.BY_ID.apply(asked.operation()))));
        }
        return made;
    }

    private static void refresh(Player player, Effect effect) {
        MobEffectInstance active = player.getEffect(effect.effect());
        if (active != null && active.getDuration() > POLL) { return; }
        player.addEffect(new MobEffectInstance(effect.effect(), LENGTH, effect.def().amplifier(), effect.def().ambient(), effect.def().showParticles()));
    }

    private static void build() {
        worn = new HashMap<>();
        everything = new ArrayList<>();
        Set<String> told = new HashSet<>();
        for (ContentRegistry.ItemEntry entry : ContentRegistry.items()) {
            ItemDef def = entry.def();
            if (def == null || !def.hasWornEffects()) { continue; }
            Equippable equippable = entry.item().components().get(DataComponents.EQUIPPABLE);
            boolean armored = entry.item() instanceof ContentArmorItem || equippable != null && equippable.slot().getType() == EquipmentSlot.Type.HUMANOID_ARMOR;
            if (!def.slotted() && !armored) {
                if (told.add(def.key().toString())) { ContentLog.LOGGER.info("{} has worn effects or attributes but no curioSlot and is not armor, so they are ignored", def.key()); }
                continue;
            }
            List<Effect> effects = new ArrayList<>();
            List<Entry> entries = new ArrayList<>();
            for (PotionEffectDef asked : def.wornEffects()) {
                Holder<MobEffect> effect = ContentEffects.find(asked.potion());
                if (effect == null) { ContentLog.LOGGER.error("Worn effect '{}' on {} is not a potion effect, skipping it", asked.potion(), entry.id()); }
                else { effects.add(new Effect(effect, asked)); }
            }
            if (def.slotted() || !(entry.item() instanceof ContentArmorItem)) {
                entries.addAll(entries(entry.id(), def, SLOT_NAME));
                everything.addAll(entries);
            }
            worn.put(entry.item(), new Held(def.slotted(), shrinks(def), effects, entries));
        }
    }
}
