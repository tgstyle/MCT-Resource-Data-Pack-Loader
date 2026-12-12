package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.entities.behavior.MobStats;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.HurtRuleDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.SpawnGateDef;
import mctmods.resourcedatapackloader.common.pack.loading.PackManager;
import mctmods.resourcedatapackloader.common.pack.definitions.scripts.ScriptRef;
import mctmods.resourcedatapackloader.common.scripts.call.RunSpec;
import mctmods.resourcedatapackloader.common.util.Lists;
import mctmods.resourcedatapackloader.common.util.entity.Functions;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Summary;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.passive.AbstractHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class HurtRules {
    private static final List<String> FILE_KEYS = Lists.plus(SpawnGateDef.worldKeys("attacker", "victim", "cancel", "owner", "unlessSneaking", "runs"), ScriptRef.KEYS);
    private static final Map<String, List<HurtRuleDef>> BY_VICTIM = new HashMap<>();
    private static final List<HurtRuleDef> BY_KIND = new ArrayList<>();
    private static final List<HurtRuleDef> BY_OWNER = new ArrayList<>();

    private HurtRules() {}

    public static void load() {
        BY_VICTIM.clear();
        BY_KIND.clear();
        BY_OWNER.clear();
        Json.eachObject(PackManager.HURT_RULES, "hurt rule file", HurtRules::read);
        int count = BY_KIND.size() + BY_OWNER.size();
        for (List<HurtRuleDef> rules : BY_VICTIM.values()) { count += rules.size(); }
        if (count > 0) { Summary.info("entities.hurt", "Loaded " + count + " hurt rule entr(ies)"); }
    }

    @SubscribeEvent public static void onAttack(LivingAttackEvent event) {
        if (BY_VICTIM.isEmpty() && BY_KIND.isEmpty() && BY_OWNER.isEmpty()) { return; }
        EntityLivingBase victim = event.getEntityLiving();
        Entity attacker = event.getSource().getTrueSource();
        if (victim.world.isRemote || attacker == null || victim instanceof EntityPlayer) { return; }
        if (attacker instanceof EntityPlayer) {
            if (owns((EntityPlayer) attacker, victim)) { apply(BY_OWNER, event, victim, attacker); }
            return;
        }
        ResourceLocation key = EntityList.getKey(victim);
        List<HurtRuleDef> byId = key == null ? null : BY_VICTIM.get(key.toString());
        if (byId != null) { apply(byId, event, victim, attacker); }
        if (!BY_KIND.isEmpty()) { apply(BY_KIND, event, victim, attacker); }
    }

    private static boolean owns(EntityPlayer player, EntityLivingBase victim) {
        UUID owner = victim instanceof IEntityOwnable ? ((IEntityOwnable) victim).getOwnerId() : victim instanceof AbstractHorse ? ((AbstractHorse) victim).getOwnerUniqueId() : null;
        return player.getUniqueID().equals(owner);
    }

    private static void apply(List<HurtRuleDef> rules, LivingAttackEvent event, EntityLivingBase victim, Entity attacker) {
        for (HurtRuleDef rule : rules) {
            if (!MobStats.targets(rule.victims, victim) || !rule.owner && !MobStats.targets(rule.attackers, attacker)) { continue; }
            if (rule.unlessSneaking && attacker.isSneaking()) { continue; }
            if (rule.gate != SpawnGateDef.NONE && !rule.gate.holds(victim.world)) { continue; }
            if (rule.cancel) { event.setCanceled(true); }
            if (rule.runs == RunSpec.empty()) { continue; }
            Map<String, Object> bindings = new HashMap<>();
            bindings.put("victim", victim);
            bindings.put("attacker", attacker);
            if (victim.isEntityAlive()) {
                if (rule.runs.runAs(victim, "A hurt rule", bindings)) { event.setCanceled(true); }
            } else if (rule.runs.runs != null) {
                Functions.runAs(victim, rule.runs.runs, "A hurt rule");
            }
        }
    }

    @Nullable private static List<String> kinds(ResourceLocation key, JsonObject json, String member) {
        JsonElement value = json.get(member);
        if (value == null) { return null; }
        List<String> found = MobStats.list("Hurt rule file " + key, member, value);
        return found == null || found.isEmpty() ? null : found;
    }

    private static void read(ResourceLocation key, JsonObject json) {
        Json.unknownKeys(json, "the top level", FILE_KEYS);
        boolean owner = Json.getBoolean(json, "owner", false);
        if (owner && json.has("attacker")) {
            ContentLog.LOGGER.error("Hurt rule file {} gives owner and attacker, which cannot be used together, ignoring it", key);
            return;
        }
        boolean unlessSneaking = Json.getBoolean(json, "unlessSneaking", false);
        if (unlessSneaking && !owner) {
            ContentLog.LOGGER.error("Hurt rule file {} gives unlessSneaking without owner, which it needs, ignoring it", key);
            return;
        }
        List<String> attackers = owner ? null : kinds(key, json, "attacker");
        List<String> victims = kinds(key, json, "victim");
        if ((attackers == null && !owner) || victims == null) {
            ContentLog.LOGGER.error("Hurt rule file {} needs both an attacker and a victim, or owner and a victim, ignoring it", key);
            return;
        }
        boolean cancel = Json.getBoolean(json, "cancel", false);
        RunSpec runs = RunSpec.of(Json.getString(json, Json.RUNS, ""), ScriptRef.read(key, json));
        if (!cancel && runs == RunSpec.empty()) {
            ContentLog.LOGGER.error("Hurt rule file {} neither cancels nor runs a function or script, ignoring it", key);
            return;
        }
        HurtRuleDef rule = new HurtRuleDef(attackers == null ? Collections.emptyList() : attackers, victims, cancel, owner, unlessSneaking, runs, SpawnGateDef.read(key, json, "Hurt rule file"));
        if (owner) {
            BY_OWNER.add(rule);
            return;
        }
        if (victims.stream().anyMatch(victim -> victim.startsWith("#") || MobStats.selector(victim))) {
            BY_KIND.add(rule);
            return;
        }
        for (String victim : victims) { BY_VICTIM.computeIfAbsent(victim, id -> new ArrayList<>()).add(rule); }
    }
}
