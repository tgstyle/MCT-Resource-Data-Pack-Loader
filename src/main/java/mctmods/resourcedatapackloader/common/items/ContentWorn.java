package mctmods.resourcedatapackloader.common.items;

import mctmods.resourcedatapackloader.common.affixes.ContentAffixes;
import mctmods.resourcedatapackloader.common.pack.definitions.effects.PotionEffectDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.AttributeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.items.ItemDef;
import mctmods.resourcedatapackloader.common.pack.loading.ContentRegistry;
import mctmods.resourcedatapackloader.common.pack.loading.Registered;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.common.util.entity.PotionEffects;
import mctmods.resourcedatapackloader.common.util.entity.Worn;
import mctmods.resourcedatapackloader.core.integration.baubles.BaublesSlots;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public final class ContentWorn {
    private static final int POLL = 20;
    private static final int LENGTH = 40;
    private static final String SLOT_NAME = "rdpl:worn:";
    private static final String ARMOR_NAME = "rdpl:wornarmor:";
    private static final String KNOCKBACK_NAME = "rdpl:wornknockback:";
    private static final EntityEquipmentSlot[] ARMOR = {EntityEquipmentSlot.FEET, EntityEquipmentSlot.LEGS, EntityEquipmentSlot.CHEST, EntityEquipmentSlot.HEAD};
    private static final Set<UUID> shrunk = new HashSet<>();
    private static Map<Item, Held> worn;
    private static List<Entry> everything;

    private ContentWorn() {}

    private static final class Entry {
        final IAttribute attribute;
        final UUID id;
        final AttributeModifier modifier;

        Entry(IAttribute attribute, UUID id, AttributeModifier modifier) {
            this.attribute = attribute;
            this.id = id;
            this.modifier = modifier;
        }
    }

    private static final class Effect {
        final Potion potion;
        final PotionEffectDef def;

        Effect(Potion potion, PotionEffectDef def) {
            this.potion = potion;
            this.def = def;
        }
    }

    private static final class Held {
        final boolean slotted;
        final boolean health;
        final List<Effect> effects = new ArrayList<>();
        final List<Entry> entries = new ArrayList<>();

        Held(boolean slotted, boolean health) {
            this.slotted = slotted;
            this.health = health;
        }
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.register(ContentWorn.class);
        if (ContentContainerItem.baubled()) {
            BaublesSlots.register();
            return;
        }
        for (Registered<Item, ItemDef> entry : ContentRegistry.definedItems()) {
            ItemDef def = entry.def;
            if (def.worn() && !(entry.getValue() instanceof ItemArmor)) { ContentLog.LOGGER.info("Baubles is not installed, so the worn effects and attributes on {} are ignored", entry.getKey()); }
        }
    }

    public static Multimap<String, AttributeModifier> armorModifiers(ItemDef def) {
        Multimap<String, AttributeModifier> made = HashMultimap.create();
        for (Entry entry : entries(def.registryName, def, ARMOR_NAME)) { made.put(entry.attribute.getName(), entry.modifier); }
        if (def.wear != null && def.wear.knockbackResistance > 0.0F) {
            String name = KNOCKBACK_NAME + def.registryName;
            IAttribute attribute = ContentAttributes.lookup("knockbackResistance");
            if (attribute != null) { made.put(attribute.getName(), new AttributeModifier(UUID.nameUUIDFromBytes(name.getBytes(StandardCharsets.UTF_8)), name, def.wear.knockbackResistance, 0).setSaved(false)); }
        }
        return made;
    }

    @SubscribeEvent public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        EntityLivingBase living = event.getEntityLiving();
        if (!(living instanceof EntityPlayer) || living.world.isRemote || event.getSlot().getSlotType() != EntityEquipmentSlot.Type.ARMOR) { return; }
        Held held = table().get(event.getFrom().getItem());
        if (held != null && held.health) { shrunk.add(living.getUniqueID()); }
    }

    @SubscribeEvent public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        EntityPlayer player = event.player;
        if (event.phase != TickEvent.Phase.END || player == null || player.world == null || player.world.isRemote) { return; }
        if (shrunk.remove(player.getUniqueID()) && player.getHealth() > player.getMaxHealth()) { player.setHealth(player.getMaxHealth()); }
        if (player.ticksExisted % POLL != 0) { return; }
        List<ItemStack> baubles = Worn.baubles(player);
        ContentAffixes.syncWorn(player, baubles);
        if (table().isEmpty()) { return; }
        Set<UUID> wanted = new HashSet<>();
        for (ItemStack stack : baubles) { hold(player, stack, true, wanted); }
        for (EntityEquipmentSlot slot : ARMOR) {
            ItemStack stack = player.getItemStackFromSlot(slot);
            if (!stack.isEmpty() && stack.getItem().isValidArmor(stack, slot, player)) { hold(player, stack, false, wanted); }
        }
        for (Entry entry : everything) {
            if (wanted.contains(entry.id)) { continue; }
            IAttributeInstance instance = player.getEntityAttribute(entry.attribute);
            if (instance.getModifier(entry.id) == null) { continue; }
            instance.removeModifier(entry.id);
            if (entry.attribute == SharedMonsterAttributes.MAX_HEALTH && player.getHealth() > player.getMaxHealth()) { player.setHealth(player.getMaxHealth()); }
        }
    }

    private static void hold(EntityPlayer player, ItemStack stack, boolean baubled, Set<UUID> wanted) {
        Held held = table().get(stack.getItem());
        if (held == null || baubled && !held.slotted) { return; }
        for (Effect effect : held.effects) { refresh(player, effect); }
        if (!baubled && stack.getItem() instanceof ContentArmorItem) { return; }
        for (Entry entry : held.entries) {
            wanted.add(entry.id);
            IAttributeInstance instance = player.getEntityAttribute(entry.attribute);
            if (instance.getModifier(entry.id) == null) { instance.applyModifier(entry.modifier); }
        }
    }

    private static void refresh(EntityPlayer player, Effect effect) {
        PotionEffect active = player.getActivePotionEffect(effect.potion);
        if (active != null && active.getDuration() > POLL) { return; }
        player.addPotionEffect(PotionEffects.build(effect.potion, effect.def, LENGTH, effect.def.showParticles));
    }

    private static Map<Item, Held> table() {
        if (worn == null) { build(); }
        return worn;
    }

    private static boolean shrinks(ItemDef def) {
        for (AttributeDef modifier : def.wornAttributes) {
            if (ContentAttributes.lookup(modifier.attribute) == SharedMonsterAttributes.MAX_HEALTH) { return true; }
        }
        return false;
    }

    private static List<Entry> entries(ResourceLocation key, ItemDef def, String prefix) {
        List<Entry> made = new ArrayList<>();
        for (int index = 0; index < def.wornAttributes.size(); index++) {
            AttributeDef modifier = def.wornAttributes.get(index);
            IAttribute attribute = ContentAttributes.find(modifier.attribute, key);
            if (attribute == null) { continue; }
            String name = prefix + key + "/" + index;
            UUID id = UUID.nameUUIDFromBytes(name.getBytes(StandardCharsets.UTF_8));
            made.add(new Entry(attribute, id, new AttributeModifier(id, name, modifier.amount, modifier.operation).setSaved(false)));
        }
        return made;
    }

    private static void build() {
        worn = new HashMap<>();
        everything = new ArrayList<>();
        for (Registered<Item, ItemDef> entry : ContentRegistry.definedItems()) {
            ItemDef def = entry.def;
            if (!def.hasWornEffects()) { continue; }
            Item item = entry.getValue();
            if (!def.worn() && !(item instanceof ItemArmor)) {
                ContentLog.LOGGER.info("{} has worn effects or attributes but no bauble slot and is not armor, so they are ignored", entry.getKey());
                continue;
            }
            Held held = new Held(def.worn(), shrinks(def));
            for (PotionEffectDef effect : def.wornEffects) {
                Potion potion = Potion.getPotionFromResourceLocation(effect.potion);
                if (potion == null) { ContentLog.LOGGER.error("Worn effect '{}' on {} is not a potion, skipping it", effect.potion, entry.getKey()); }
                else { held.effects.add(new Effect(potion, effect)); }
            }
            if (def.worn() || !(item instanceof ContentArmorItem)) {
                held.entries.addAll(entries(entry.getKey(), def, SLOT_NAME));
                everything.addAll(held.entries);
            }
            worn.put(item, held);
        }
    }
}
