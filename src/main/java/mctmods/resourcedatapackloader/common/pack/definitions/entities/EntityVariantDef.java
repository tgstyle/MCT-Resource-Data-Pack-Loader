package mctmods.resourcedatapackloader.common.pack.definitions.entities;

import mctmods.resourcedatapackloader.common.pack.definitions.containers.StorageDef;
import mctmods.resourcedatapackloader.common.pack.definitions.games.PickDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RocketDef;

import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public record EntityVariantDef(ResourceLocation key, ResourceLocation base, String name, boolean showName, String texture, String lootTable, String profession, int career, float baby,
                               List<PickDef> becomes, Sounds sounds, List<String> immuneTo, List<String> ignoresEffects, Physics physics, int experience, float absorption, String creatureAttribute, Map<String, Integer> effects,
                               boolean despawns, int despawnTicks, boolean despawnDropsLead, Flags flags, float dropChance, float scale, float angryScale, float width, float height, Map<String, Float> pathPriorities,
                               Egg egg, Tracking tracking, Map<String, Double> attributes, boolean hostile, boolean passive, List<String> targets, int tint, List<String> tintParts,
                               Combat combat, Stalk stalk, int threatLeast, int threatHostile, Map<String, String> equipment, List<SpawnEntryDef> spawns, List<String> biomes, List<String> biomeTypes,
                               List<String> requires, List<TaskDef> tasks, @Nullable StorageDef storage, @Nullable ShadowHandDef shadowHand, @Nullable RocketDef rocket, SpawnGateDef gate, @Nullable BossBarDef bossBar, List<PhaseDef> phases, String dialog, boolean noGravity, @Nullable EntityTypeDef type, @Nullable BrainDef brain) {
    public static final String BODY = "body";
    public static final String ARMOR = "armor";
    public static final String HELD = "held";
    public static final List<String> PARTS = List.of(BODY, ARMOR, HELD);

    public record Sounds(String ambient, String hurt, String death, String target, String explode, String throwSound, float targetVaries, float volume, float pitch) {}

    public record Physics(float jumpMultiplier, float fallDamage, int maxFallHeight, float waterSlowdown, boolean breathesUnderwater, boolean swims, boolean amphibious, float stepHeight, @Nullable Boolean climbs, boolean teleports, int hurtResistance, boolean walks) {}

    public record Flags(boolean noAI, boolean leftHanded, boolean fireproof, boolean invulnerable, boolean glowing, boolean invisible, boolean persistent, boolean silent, boolean picksUpLoot,
                        boolean hideArmor, boolean hideHeld, boolean leashable, boolean steerable, boolean ignoresSpawnRules, boolean bright, boolean keepsBaseBaby, boolean collectsExperience) {}

    public record Egg(boolean wanted, int primary, int secondary) {}

    public record Tracking(int range, int frequency, boolean velocity) {}

    public record Combat(boolean explodes, float explosionPower, int explosionFuse, boolean explosionFire, boolean throwsItems, int throwReload, int throwRetreat, int throwAmmo, float throwPower,
                         float throwArc, boolean throwReturns, boolean charges, boolean pounces, int sniffs, boolean sleepsByDay, int home, float fleesWhenHurt, boolean patrols, boolean swoops, boolean gusts, float gustPower, float attackReach, float knockback, boolean hitEffects, boolean hitFire, boolean digs, boolean ownBlast) {
        public boolean any() { return explodes || throwsItems || charges || pounces || sniffs > 0 || fleesWhenHurt > 0.0F || patrols || swoops || gusts; }
    }

    public record Stalk(int fleesLight, int followsPlayers, int teleportsWhenHit, boolean pulls, int pullReload, float pullPower, String pullItem) {
        public boolean walks() { return fleesLight > 0 || followsPlayers > 0 || pulls; }

        public boolean any() { return walks() || teleportsWhenHit > 0; }
    }

    public boolean throwsHands() { return stalk.pulls() || shadowHand != null; }

    public boolean keepsSize() { return scale == 1.0F && angryScale == scale; }

    public boolean neverSprints() { return keepsSize() && baby <= 0.0F && !physics.amphibious() && despawnTicks <= 0 && sounds.target().isEmpty(); }
}
