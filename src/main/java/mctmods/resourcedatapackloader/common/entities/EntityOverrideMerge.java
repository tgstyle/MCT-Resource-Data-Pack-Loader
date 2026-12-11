package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class EntityOverrideMerge {
    private final EntityVariantDef a;
    private final EntityVariantDef b;
    private final Set<String> present;

    private EntityOverrideMerge(EntityVariantDef a, EntityVariantDef b, Set<String> present) {
        this.a = a;
        this.b = b;
        this.present = present;
    }

    static EntityVariantDef merge(EntityVariantDef before, EntityVariantDef later, Set<String> present) { return new EntityOverrideMerge(before, later, present).build(); }

    private <T> T pick(String key, T earlier, T newer) { return present.contains(key) ? newer : earlier; }

    private String sound(String earlier, String newer) { return present.contains("sounds") && !newer.isEmpty() ? newer : earlier; }

    private <T> Map<String, T> joined(String key, Map<String, T> earlier, Map<String, T> newer) {
        Map<String, T> all = new LinkedHashMap<>(earlier);
        if (present.contains(key)) { all.putAll(newer); }
        return all;
    }

    private List<TaskDef> tasks() {
        List<TaskDef> all = new ArrayList<>(a.combat.tasks);
        if (present.contains("tasks")) { all.addAll(b.combat.tasks); }
        return all;
    }

    private EntityVariantDef build() {
        return new EntityVariantDef(a.registryName, a.base, pick("name", a.name, b.name), a.texture, a.lootTable, a.profession, a.career, a.baby, a.keepsBaseBaby, a.becomes,
                sound(a.ambientSound, b.ambientSound), sound(a.hurtSound, b.hurtSound), sound(a.deathSound, b.deathSound), pick("immuneTo", a.immuneTo, b.immuneTo), pick("jumpMultiplier", a.jumpMultiplier, b.jumpMultiplier), pick("fallDamage", a.fallDamage, b.fallDamage), a.hitEffects, pick("ignoresEffects", a.ignoresEffects, b.ignoresEffects), a.soundVolume, a.soundPitch, a.waterSlowdown,
                pick("experience", a.experience, b.experience), a.maxFallHeight, pick("absorption", a.absorption, b.absorption), a.creatureAttribute, a.breathesUnderwater, a.swims, a.amphibious, pick("despawns", a.despawns, b.despawns), pick("despawnAfter", a.despawnTicks, b.despawnTicks), a.despawnDropsLead,
                pick("noAI", a.noAI, b.noAI), pick("leftHanded", a.leftHanded, b.leftHanded), pick("fireproof", a.fireproof, b.fireproof), pick("invulnerable", a.invulnerable, b.invulnerable), pick("glowing", a.glowing, b.glowing), pick("invisible", a.invisible, b.invisible), a.dropChance,
                pick("scale", a.scale, b.scale), pick("scale", a.angryScale, b.angryScale), pick("leashable", a.leashable, b.leashable), pick("steerable", a.steerable, b.steerable), a.width, a.height, joined("effects", a.effects, b.effects), joined("pathPriorities", a.pathPriorities, b.pathPriorities), a.egg, a.eggPrimary, a.eggSecondary,
                a.trackingRange, a.trackingFrequency, a.trackVelocity, joined("attributes", a.combat.attributes, b.combat.attributes),
                a.hostile, a.passive, a.ignoresSpawnRules, a.targets, pick("persistent", a.persistent, b.persistent), pick("silent", a.silent, b.silent),
                a.picksUpLoot, a.hideArmor, a.hideHeld, a.tint, a.tintParts, pick("showName", a.showName, b.showName),
                a.explodes, a.throwsItems, a.throwReload, a.throwRetreat, a.throwAmmo, a.throwPower, a.throwArc, a.explosionPower, a.explosionFuse, a.explosionFire, joined("equipment", a.equipment, b.equipment), a.spawns,
                a.biomes, a.biomeTypes, a.requires, a.combat.charges, a.combat.pounces, a.sniffs, a.sleepsByDay, a.home, a.fleesWhenHurt, a.patrols, a.swoops, a.combat.gusts, a.combat.gustPower, a.threatLeast, a.threatHostile, tasks(),
                a.attackReach, pick("hurtResistance", a.hurtResistance, b.hurtResistance), pick("stepHeight", a.stepHeight, b.stepHeight), pick("hitFire", a.hitFire, b.hitFire), pick("climbs", a.climbs, b.climbs), pick("teleports", a.teleports, b.teleports), pick("knockback", a.knockback, b.knockback), a.ownBlast, a.digs, sound(a.targetSound, b.targetSound), sound(a.explodeSound, b.explodeSound),
                present.contains("sounds") && b.targetVaries > 0.0F ? b.targetVaries : a.targetVaries, a.bright, a.collectsExperience, a.walks, a.throwReturns, sound(a.throwSound, b.throwSound), a.fleesLight, a.followsPlayers, a.teleportsWhenHit, a.pulls, a.pullReload, a.pullPower, a.pullItem, a.shadowHand, a.rocket, a.storage, a.gate, a.combat.bossBar, a.phases, a.dialog, a.noGravity, a.type);
    }
}
