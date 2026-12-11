package mctmods.resourcedatapackloader.common.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.entities.BrainDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef.Combat;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef.Flags;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef.Physics;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef.Sounds;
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
        List<TaskDef> all = new ArrayList<>(a.tasks());
        if (present.contains("tasks")) { all.addAll(b.tasks()); }
        return all;
    }

    private Sounds sounds() {
        Sounds x = a.sounds();
        Sounds y = b.sounds();
        float varies = present.contains("sounds") && y.targetVaries() > 0.0F ? y.targetVaries() : x.targetVaries();
        return new Sounds(sound(x.ambient(), y.ambient()), sound(x.hurt(), y.hurt()), sound(x.death(), y.death()), sound(x.target(), y.target()), sound(x.explode(), y.explode()), sound(x.throwSound(), y.throwSound()), varies, x.volume(), x.pitch());
    }

    private Physics physics() {
        Physics x = a.physics();
        Physics y = b.physics();
        return new Physics(pick("jumpMultiplier", x.jumpMultiplier(), y.jumpMultiplier()), pick("fallDamage", x.fallDamage(), y.fallDamage()), x.maxFallHeight(), x.waterSlowdown(), x.breathesUnderwater(), x.swims(), x.amphibious(),
                pick("stepHeight", x.stepHeight(), y.stepHeight()), pick("climbs", x.climbs(), y.climbs()), pick("teleports", x.teleports(), y.teleports()), pick("hurtResistance", x.hurtResistance(), y.hurtResistance()), x.walks());
    }

    private Flags flags() {
        Flags x = a.flags();
        Flags y = b.flags();
        return new Flags(pick("noAI", x.noAI(), y.noAI()), pick("leftHanded", x.leftHanded(), y.leftHanded()), pick("fireproof", x.fireproof(), y.fireproof()), pick("invulnerable", x.invulnerable(), y.invulnerable()), pick("glowing", x.glowing(), y.glowing()),
                pick("invisible", x.invisible(), y.invisible()), pick("persistent", x.persistent(), y.persistent()), pick("silent", x.silent(), y.silent()), x.picksUpLoot(), x.hideArmor(), x.hideHeld(),
                pick("leashable", x.leashable(), y.leashable()), pick("steerable", x.steerable(), y.steerable()), x.ignoresSpawnRules(), x.bright(), x.keepsBaseBaby(), x.collectsExperience());
    }

    private Combat combat() {
        Combat x = a.combat();
        Combat y = b.combat();
        return new Combat(x.explodes(), x.explosionPower(), x.explosionFuse(), x.explosionFire(), x.throwsItems(), x.throwReload(), x.throwRetreat(), x.throwAmmo(), x.throwPower(), x.throwArc(), x.throwReturns(), x.charges(), x.pounces(), x.sniffs(),
                x.sleepsByDay(), x.home(), x.fleesWhenHurt(), x.patrols(), x.swoops(), x.gusts(), x.gustPower(), x.attackReach(), pick("knockback", x.knockback(), y.knockback()), x.hitEffects(), pick("hitFire", x.hitFire(), y.hitFire()), x.digs(), x.ownBlast());
    }

    private EntityVariantDef build() {
        return new EntityVariantDef(a.key(), a.base(), pick("name", a.name(), b.name()), pick("showName", a.showName(), b.showName()), a.texture(), a.lootTable(), a.profession(), a.career(), a.baby(),
                a.becomes(), sounds(), pick("immuneTo", a.immuneTo(), b.immuneTo()), pick("ignoresEffects", a.ignoresEffects(), b.ignoresEffects()), physics(), pick("experience", a.experience(), b.experience()), pick("absorption", a.absorption(), b.absorption()), a.creatureAttribute(), joined("effects", a.effects(), b.effects()),
                pick("despawns", a.despawns(), b.despawns()), pick("despawnAfter", a.despawnTicks(), b.despawnTicks()), a.despawnDropsLead(), flags(), a.dropChance(), pick("scale", a.scale(), b.scale()), pick("scale", a.angryScale(), b.angryScale()), a.width(), a.height(), joined("pathPriorities", a.pathPriorities(), b.pathPriorities()),
                a.egg(), a.tracking(), joined("attributes", a.attributes(), b.attributes()), a.hostile(), a.passive(), a.targets(), a.tint(), a.tintParts(),
                combat(), a.stalk(), a.threatLeast(), a.threatHostile(), joined("equipment", a.equipment(), b.equipment()), a.spawns(), a.biomes(), a.biomeTypes(),
                a.requires(), tasks(), a.storage(), a.shadowHand(), a.rocket(), a.gate(), a.bossBar(), a.phases(), a.dialog(), a.noGravity(), a.type(), present.contains("brain") ? BrainDef.joined(a.brain(), b.brain()) : a.brain());
    }
}
