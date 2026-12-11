package mctmods.resourcedatapackloader.common.entities.behavior;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.entities.ai.ClimbLadderGoal;
import mctmods.resourcedatapackloader.common.entities.ai.RankBreakDoorGoal;
import mctmods.resourcedatapackloader.common.entities.ai.RideBoatGoal;
import mctmods.resourcedatapackloader.common.entities.ai.ShootGoal;
import mctmods.resourcedatapackloader.common.entities.ai.VillagerTargetGoal;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.ShootDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.TaskDef;
import mctmods.resourcedatapackloader.common.pack.loading.parsers.ContentParser;
import mctmods.resourcedatapackloader.common.stacks.ContentStacks;
import mctmods.resourcedatapackloader.common.util.entity.Goals;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.Compat;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.json.Json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.BegGoal;
import net.minecraft.world.entity.ai.goal.BreakDoorGoal;
import net.minecraft.world.entity.ai.goal.BreathAirGoal;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.CatSitOnBlockGoal;
import net.minecraft.world.entity.ai.goal.ClimbOnTopOfPowderSnowGoal;
import net.minecraft.world.entity.ai.goal.EatBlockGoal;
import net.minecraft.world.entity.ai.goal.FleeSunGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowMobGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.GolemRandomStrollInVillageGoal;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.InteractGoal;
import net.minecraft.world.entity.ai.goal.LandOnOwnersShoulderGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.ai.goal.LlamaFollowCaravanGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.LookAtTradingPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.MoveBackToVillageGoal;
import net.minecraft.world.entity.ai.goal.MoveThroughVillageGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsRestrictionGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsTargetGoal;
import net.minecraft.world.entity.ai.goal.OcelotAttackGoal;
import net.minecraft.world.entity.ai.goal.OfferFlowerGoal;
import net.minecraft.world.entity.ai.goal.OpenDoorGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.ai.goal.RemoveBlockGoal;
import net.minecraft.world.entity.ai.goal.RestrictSunGoal;
import net.minecraft.world.entity.ai.goal.RunAroundLikeCrazyGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.SwellGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.TradeWithPlayerGoal;
import net.minecraft.world.entity.ai.goal.UseItemGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.goal.ZombieAttackGoal;
import net.minecraft.world.entity.ai.goal.target.DefendVillageTargetGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NonTameRandomTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.animal.equine.SkeletonTrapGoal;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.parrot.ShoulderRidingEntity;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public final class ContentTasks {
    private static final Map<String, Kind> KINDS = new LinkedHashMap<>();
    private static final Map<EntityType<?>, Class<? extends LivingEntity>> CLASSES = new LinkedHashMap<>();
    private static final Map<Goal, Kind> MADE = new WeakHashMap<>();
    private static final String WALKER = "a walking creature";
    private static final String TAME = "a tameable base, like a wolf, cat or parrot";
    private static final String ANY_NAME = "any living entity";
    private static final double RANGED_SPEED = 1.0D;
    private static final int RANGED_COOLDOWN = 20;
    private static final float RANGED_DISTANCE = 15.0F;
    private static final int NEAREST_CHANCE = 10;
    private static final String UNUSED_SHOOTS = "{} has shoots but no attackRanged task to fire it, so it never shoots; add {\"task\": \"attackRanged\", \"priority\": 1}";
    private static final List<String> TASK_KEYS = List.of("task", "priority", "speed", "nearSpeed", "distance", "near", "chance", "leap", "cooldown", "entity", "items", "sight", "nearby", "help", "memory", "close", "nocturnal", "scared");
    private static final String CLEAR = "*";

    private ContentTasks() {}

    @FunctionalInterface private interface IMaker { @Nullable Goal make(Mob mob, TaskDef task, String owner); }

    private record Kind(String name, Class<?> needs, String needsName, boolean targeting, @Nullable Class<? extends Goal> type, IMaker maker) {}

    private static void task(String name, Class<?> needs, String needsName, Class<? extends Goal> type, IMaker maker) { KINDS.put(name.toLowerCase(Locale.ROOT), new Kind(name, needs, needsName, false, type, maker)); }

    private static void target(String name, Class<?> needs, String needsName, Class<? extends Goal> type, IMaker maker) { KINDS.put(name.toLowerCase(Locale.ROOT), new Kind(name, needs, needsName, true, type, maker)); }

    private static void gone(String name, String why) {
        KINDS.put(name.toLowerCase(Locale.ROOT), new Kind(name, Mob.class, ANY_NAME, false, null, (_, _, d) -> {
            ContentLog.LOGGER.error("{} asks for the task {}, which this line does not have: {}", d, name, why);
            return null;
        }));
    }

    static {
        task("attackMelee", PathfinderMob.class, WALKER, MeleeAttackGoal.class, (m, t, _) -> new MeleeAttackGoal((PathfinderMob) m, t.speed(1.0D), t.memory()));
        task("attackRanged", RangedAttackMob.class, "a base that shoots, like a skeleton, witch, snow golem or blaze", RangedAttackGoal.class, (m, t, _) -> t.shoots() == null ? new RangedAttackGoal((RangedAttackMob) m, t.speed(RANGED_SPEED), t.cooldown(RANGED_COOLDOWN), t.distance(RANGED_DISTANCE)) : new ShootGoal(m, t.shoots(), t.speed(RANGED_SPEED)));
        task("attackRangedBow", Monster.class, "a monster that shoots, like a skeleton", RangedBowAttackGoal.class, ContentTasks::bow);
        task("avoidEntity", PathfinderMob.class, WALKER, AvoidEntityGoal.class, (m, t, d) -> {
            Class<? extends LivingEntity> avoided = selected(t, d, m.level());
            if (avoided == null) { return null; }
            Predicate<LivingEntity> only = chosen(t);
            return only == null ? new AvoidEntityGoal<>((PathfinderMob) m, avoided, t.distance(6.0F), t.speed(1.0D), t.nearSpeed(1.2D))
                    : new AvoidEntityGoal<>((PathfinderMob) m, avoided, only, t.distance(6.0F), t.speed(1.0D), t.nearSpeed(1.2D), EntitySelector.NO_CREATIVE_OR_SPECTATOR);
        });
        task("beg", Wolf.class, "a wolf", BegGoal.class, (m, t, _) -> new BegGoal((Wolf) m, t.distance(8.0F)));
        task("breakDoor", Mob.class, ANY_NAME, BreakDoorGoal.class, (m, _, _) -> MobAbilities.breakDoor(m));
        task("breathAir", PathfinderMob.class, WALKER, BreathAirGoal.class, (m, _, _) -> new BreathAirGoal((PathfinderMob) m));
        task("climbLadder", PathfinderMob.class, WALKER, ClimbLadderGoal.class, (m, t, _) -> new ClimbLadderGoal((PathfinderMob) m, t.speed(1.0D), t.distance(8.0F)));
        task("climbOnPowderedSnow", Mob.class, ANY_NAME, ClimbOnTopOfPowderSnowGoal.class, (m, _, _) -> new ClimbOnTopOfPowderSnowGoal(m, m.level()));
        task("creeperSwell", Creeper.class, "a creeper", SwellGoal.class, (m, _, _) -> new SwellGoal((Creeper) m));
        target("defendVillage", IronGolem.class, "an iron golem", DefendVillageTargetGoal.class, (m, _, _) -> new DefendVillageTargetGoal((IronGolem) m));
        task("eatGrass", Mob.class, ANY_NAME, EatBlockGoal.class, (m, _, _) -> new EatBlockGoal(m));
        target("findEntityNearest", Mob.class, ANY_NAME, NearestAttackableTargetGoal.class, (m, t, d) -> {
            Class<? extends LivingEntity> sought = entity(t, d, m.level());
            return sought == null ? null : new NearestAttackableTargetGoal<>(m, sought, 0, true, false, fairGame(picked(t)));
        });
        target("findEntityNearestPlayer", Mob.class, ANY_NAME, NearestAttackableTargetGoal.class, (m, _, _) -> new NearestAttackableTargetGoal<>(m, Player.class, 0, true, false, ContentEntities::fairGame));
        task("fleeSun", PathfinderMob.class, WALKER, FleeSunGoal.class, (m, t, _) -> new FleeSunGoal((PathfinderMob) m, t.speed(1.0D)));
        task("follow", Mob.class, ANY_NAME, FollowMobGoal.class, (m, t, _) -> new FollowMobGoal(m, t.speed(1.0D), t.near(3.0F), t.distance(7.0F)));
        task("followOwner", TamableAnimal.class, TAME, FollowOwnerGoal.class, (m, t, _) -> new FollowOwnerGoal((TamableAnimal) m, t.speed(1.0D), t.near(10.0F), t.distance(2.0F)));
        task("followOwnerFlying", TamableAnimal.class, TAME, FollowOwnerGoal.class, (m, t, _) -> new FollowOwnerGoal((TamableAnimal) m, t.speed(1.0D), t.near(5.0F), t.distance(1.0F)));
        task("followParent", Animal.class, "an animal", FollowParentGoal.class, (m, t, _) -> new FollowParentGoal((Animal) m, t.speed(1.1D)));
        target("hurtByTarget", PathfinderMob.class, WALKER, HurtByTargetGoal.class, (m, t, _) -> {
            HurtByTargetGoal goal = new HurtByTargetGoal((PathfinderMob) m);
            return t.help() ? goal.setAlertOthers() : goal;
        });
        task("landOnOwnersShoulder", ShoulderRidingEntity.class, "a parrot", LandOnOwnersShoulderGoal.class, (m, _, _) -> new LandOnOwnersShoulderGoal((ShoulderRidingEntity) m));
        task("leapAtTarget", Mob.class, ANY_NAME, LeapAtTargetGoal.class, (m, t, _) -> new LeapAtTargetGoal(m, t.leap(0.4F)));
        task("llamaFollowCaravan", Llama.class, "a llama", LlamaFollowCaravanGoal.class, (m, t, _) -> new LlamaFollowCaravanGoal((Llama) m, t.speed(2.1D)));
        task("lookAtTradePlayer", AbstractVillager.class, "a villager", LookAtTradingPlayerGoal.class, (m, _, _) -> new LookAtTradingPlayerGoal((AbstractVillager) m));
        task("lookAtVillager", IronGolem.class, "an iron golem", OfferFlowerGoal.class, (m, _, _) -> new OfferFlowerGoal((IronGolem) m));
        task("lookIdle", Mob.class, ANY_NAME, RandomLookAroundGoal.class, (m, _, _) -> new RandomLookAroundGoal(m));
        task("mate", Animal.class, "an animal", BreedGoal.class, (m, t, d) -> {
            if (t.entity().isEmpty()) { return new BreedGoal((Animal) m, t.speed(1.0D)); }
            Class<? extends LivingEntity> partner = entity(t, d, m.level());
            if (partner == null) { return null; }
            if (!Animal.class.isAssignableFrom(partner)) {
                ContentLog.LOGGER.error("{} asks for the task {} on '{}', which is not {}", d, t.name(), t.entity().getFirst(), Animal.class.getSimpleName());
                return null;
            }
            return new BreedGoal((Animal) m, t.speed(1.0D), partner.asSubclass(Animal.class));
        });
        task("moveBackToVillage", PathfinderMob.class, WALKER, MoveBackToVillageGoal.class, (m, t, _) -> new MoveBackToVillageGoal((PathfinderMob) m, t.speed(0.6D), false));
        task("moveThroughVillage", PathfinderMob.class, WALKER, MoveThroughVillageGoal.class, (m, t, _) -> new MoveThroughVillageGoal((PathfinderMob) m, t.speed(1.0D), t.nocturnal(), 4, () -> false));
        task("moveTowardsRestriction", PathfinderMob.class, WALKER, MoveTowardsRestrictionGoal.class, (m, t, _) -> new MoveTowardsRestrictionGoal((PathfinderMob) m, t.speed(1.0D)));
        task("moveTowardsTarget", PathfinderMob.class, WALKER, MoveTowardsTargetGoal.class, (m, t, _) -> new MoveTowardsTargetGoal((PathfinderMob) m, t.speed(0.9D), t.distance(32.0F)));
        target("nearestAttackableTarget", Mob.class, ANY_NAME, NearestAttackableTargetGoal.class, (m, t, d) -> {
            Class<? extends LivingEntity> sought = selected(t, d, m.level());
            return sought == null ? null : new NearestAttackableTargetGoal<>(m, sought, NEAREST_CHANCE, t.sight(), t.nearby(), fairGame(picked(t)));
        });
        task("ocelotAttack", Mob.class, ANY_NAME, OcelotAttackGoal.class, (m, _, _) -> new OcelotAttackGoal(m));
        task("ocelotSit", Cat.class, "a cat", CatSitOnBlockGoal.class, (m, t, _) -> new CatSitOnBlockGoal((Cat) m, t.speed(0.8D)));
        task("openDoor", Mob.class, ANY_NAME, OpenDoorGoal.class, (m, t, _) -> new OpenDoorGoal(m, t.close()));
        target("ownerHurtByTarget", TamableAnimal.class, TAME, OwnerHurtByTargetGoal.class, (m, _, _) -> new OwnerHurtByTargetGoal((TamableAnimal) m));
        target("ownerHurtTarget", TamableAnimal.class, TAME, OwnerHurtTargetGoal.class, (m, _, _) -> new OwnerHurtTargetGoal((TamableAnimal) m));
        task("panic", PathfinderMob.class, WALKER, PanicGoal.class, (m, t, _) -> new PanicGoal((PathfinderMob) m, t.speed(1.4D)));
        task("randomSwimming", PathfinderMob.class, WALKER, RandomSwimmingGoal.class, (m, t, _) -> new RandomSwimmingGoal((PathfinderMob) m, t.speed(1.0D), t.chance() == null ? 10 : Math.max(1, Math.round(t.chance()))));
        task("removeBlock", PathfinderMob.class, WALKER, RemoveBlockGoal.class, (m, t, _) -> new RemoveBlockGoal(Blocks.TURTLE_EGG, (PathfinderMob) m, t.speed(1.0D), Math.max(1, Math.round(t.distance(3.0F)))));
        target("resetUniversalAnger", NeutralMob.class, "a mob that can be angered, like a wolf, bee or iron golem", ResetUniversalAngerTargetGoal.class, (m, t, _) -> angerReset(m, t.help()));
        task("restrictSun", PathfinderMob.class, WALKER, RestrictSunGoal.class, (m, _, _) -> new RestrictSunGoal((PathfinderMob) m));
        task("rideBoat", PathfinderMob.class, WALKER, RideBoatGoal.class, (m, t, _) -> new RideBoatGoal((PathfinderMob) m, t.speed(1.0D), t.distance(12.0F)));
        task("runAroundLikeCrazy", AbstractHorse.class, "a horse, donkey, mule or llama", RunAroundLikeCrazyGoal.class, (m, t, _) -> new RunAroundLikeCrazyGoal((AbstractHorse) m, t.speed(1.2D)));
        task("sit", TamableAnimal.class, TAME, SitWhenOrderedToGoal.class, (m, _, _) -> new SitWhenOrderedToGoal((TamableAnimal) m));
        task("skeletonRiders", SkeletonHorse.class, "a skeleton horse", SkeletonTrapGoal.class, (m, _, _) -> new SkeletonTrapGoal((SkeletonHorse) m));
        task("strollThroughVillage", PathfinderMob.class, WALKER, GolemRandomStrollInVillageGoal.class, (m, t, _) -> new GolemRandomStrollInVillageGoal((PathfinderMob) m, t.speed(0.6D)));
        task("swimming", Mob.class, ANY_NAME, FloatGoal.class, (m, _, _) -> new FloatGoal(m));
        target("targetNonTamed", TamableAnimal.class, TAME, NonTameRandomTargetGoal.class, (m, t, d) -> {
            Class<? extends LivingEntity> sought = selected(t, d, m.level());
            return sought == null ? null : new NonTameRandomTargetGoal<>((TamableAnimal) m, sought, t.sight(), picked(t));
        });
        target("targetVillagers", PathfinderMob.class, WALKER, VillagerTargetGoal.class, (m, t, _) -> new VillagerTargetGoal((PathfinderMob) m, sees(m, t)));
        task("tempt", PathfinderMob.class, WALKER, TemptGoal.class, (m, t, d) -> {
            Set<Item> wanted = items(t, d);
            return wanted == null ? null : new TemptGoal((PathfinderMob) m, t.speed(1.2D), stack -> wanted.contains(stack.getItem()), t.scared());
        });
        task("tradePlayer", AbstractVillager.class, "a villager", TradeWithPlayerGoal.class, (m, _, _) -> new TradeWithPlayerGoal((AbstractVillager) m));
        Compat.tryFindWaterType().ifPresentOrElse(water -> task("tryFindWater", PathfinderMob.class, WALKER, water, (m, _, _) -> Compat.tryFindWater((PathfinderMob) m)), () -> gone("tryFindWater", "this version has no such goal"));
        task("useItem", Mob.class, ANY_NAME, UseItemGoal.class, ContentTasks::useItem);
        task("wander", PathfinderMob.class, WALKER, RandomStrollGoal.class, (m, t, _) -> t.chance() == null ? new RandomStrollGoal((PathfinderMob) m, t.speed(1.0D)) : new RandomStrollGoal((PathfinderMob) m, t.speed(1.0D), Math.max(1, Math.round(t.chance()))));
        task("wanderAvoidWater", PathfinderMob.class, WALKER, WaterAvoidingRandomStrollGoal.class, (m, t, _) -> t.chance() == null ? new WaterAvoidingRandomStrollGoal((PathfinderMob) m, t.speed(1.0D)) : new WaterAvoidingRandomStrollGoal((PathfinderMob) m, t.speed(1.0D), t.chance()));
        task("wanderAvoidWaterFlying", PathfinderMob.class, WALKER, WaterAvoidingRandomFlyingGoal.class, (m, t, _) -> new WaterAvoidingRandomFlyingGoal((PathfinderMob) m, t.speed(1.0D)));
        task("watchClosest", Mob.class, ANY_NAME, LookAtPlayerGoal.class, (m, t, d) -> {
            Class<? extends LivingEntity> watched = t.entity().isEmpty() ? Player.class : selected(t, d, m.level());
            if (watched == null) { return null; }
            return watching(t.chance() == null ? new LookAtPlayerGoal(m, watched, t.distance(8.0F)) : new LookAtPlayerGoal(m, watched, t.distance(8.0F), t.chance()), t);
        });
        task("watchClosest2", Mob.class, ANY_NAME, InteractGoal.class, (m, t, d) -> {
            Class<? extends LivingEntity> watched = t.entity().isEmpty() ? Player.class : selected(t, d, m.level());
            return watched == null ? null : watching(new InteractGoal(m, watched, t.distance(8.0F), t.chance() == null ? 0.02F : t.chance()), t);
        });
        task("zombieAttack", Zombie.class, "a zombie", ZombieAttackGoal.class, (m, t, _) -> new ZombieAttackGoal((Zombie) m, t.speed(1.0D), t.memory()));
        String brains = "villagers think with brains now, not task lists";
        gone("followBoat", "this version has no such goal");
        gone("followGolem", brains + ", and no brain behavior follows a golem");
        gone("harvestFarmland", brains + "; use harvestFarmland in the work activity of the brain key");
        gone("moveIndoors", brains + "; use setClosestHomeAsWalkTarget in the rest activity of the brain key");
        gone("play", brains + "; use playTagWithOtherKids in the play activity of the brain key");
        gone("restrictOpenDoor", brains + ", and no brain behavior keeps a villager indoors");
        gone("villagerInteract", brains + "; use tradeWithVillager in the meet or idle activity of the brain key");
        gone("villagerMate", brains + "; use villagerMakeLove in the idle activity of the brain key");
    }

    @SuppressWarnings({"unchecked", "rawtypes"}) @Nullable private static Goal bow(Mob mob, TaskDef task, String owner) {
        if (!(mob instanceof Monster && mob instanceof RangedAttackMob)) {
            ContentLog.LOGGER.error("{} asks for the task attackRangedBow, which needs a monster that shoots, like a skeleton; {} does not", owner, EntityType.getKey(mob.getType()));
            return null;
        }
        return new RangedBowAttackGoal((Monster) mob, task.speed(RANGED_SPEED), task.cooldown(RANGED_COOLDOWN), task.distance(RANGED_DISTANCE));
    }

    @SuppressWarnings("unchecked") private static <T extends Mob & NeutralMob> Goal angerReset(Mob mob, boolean alertOthers) { return new ResetUniversalAngerTargetGoal<>((T) mob, alertOthers); }

    @Nullable private static Goal useItem(Mob mob, TaskDef task, String owner) {
        if (task.items().isEmpty()) {
            ContentLog.LOGGER.error("{} asks to use an item without saying which, add \"items\"", owner);
            return null;
        }
        Item item = ContentStacks.item(ContentParser.location(task.items().getFirst()));
        if (item == null) {
            ContentLog.LOGGER.error("{} would use '{}', which is not a registered item", owner, task.items().getFirst());
            return null;
        }
        ItemStack stack = new ItemStack(item);
        return new UseItemGoal<>(mob, stack, null, task.nocturnal() ? found -> found.level().isDarkOutside() : found -> found.level().isBrightOutside());
    }

    public static String names() {
        List<String> names = new ArrayList<>();
        for (Kind kind : KINDS.values()) { if (kind.type() != null) { names.add(kind.name()); } }
        return String.join(", ", names);
    }

    private static boolean sees(Mob mob, TaskDef task) { return task.chance() == null ? task.sight() : RandomSource.create(mob.getUUID().getLeastSignificantBits()).nextFloat() < task.chance(); }

    public static List<TaskDef> parse(Identifier key, JsonObject json) { return parse("Entity variant " + key, json, null); }

    public static List<TaskDef> parse(Identifier key, JsonObject json, @Nullable ShootDef shoots) { return parse("Entity variant " + key, json, shoots); }

    public static List<TaskDef> parse(String owner, JsonObject json) { return parse(owner, json, null); }

    public static List<TaskDef> parse(String owner, JsonObject json, @Nullable ShootDef shoots) {
        if (!json.has("tasks")) {
            if (shoots != null) { ContentLog.LOGGER.error(UNUSED_SHOOTS, owner); }
            return List.of();
        }
        List<TaskDef> tasks = entries(owner, Json.getJsonArray(json, "tasks"), TASK_KEYS, name -> {
            if (ContentBehaviors.SCRIPT.equals(Settings.lower(name))) {
                ContentLog.LOGGER.error(ContentBehaviors.SCRIPT_REFUSED, owner, "tasks", ContentBehaviors.SCRIPT);
                return null;
            }
            Kind kind = known(owner, name);
            return kind == null ? null : kind.name();
        }, shoots);
        if (shoots != null && tasks.stream().noneMatch(task -> task.shoots() != null)) { ContentLog.LOGGER.error(UNUSED_SHOOTS, owner); }
        return tasks;
    }

    static List<TaskDef> entries(String owner, JsonArray list, List<String> keys, Function<String, String> named, @Nullable ShootDef shoots) {
        List<TaskDef> tasks = new ArrayList<>();
        for (JsonElement element : list) {
            if (element.isJsonPrimitive()) {
                String text = element.getAsString().trim();
                if (!text.startsWith("-")) {
                    ContentLog.LOGGER.error("{} lists the task '{}' as a bare name; a task to add is an object with \"task\" and \"priority\", a task to drop is its name after a '-'", owner, text);
                    continue;
                }
                String removed = text.substring(1);
                if (CLEAR.equals(removed)) {
                    tasks.addFirst(TaskDef.removal(CLEAR));
                    continue;
                }
                String name = named.apply(removed);
                if (name != null) { tasks.add(TaskDef.removal(name)); }
                continue;
            }
            if (!element.isJsonObject()) {
                ContentLog.LOGGER.error("{} has a tasks entry that is neither an object nor a name, ignoring it", owner);
                continue;
            }
            JsonObject entry = element.getAsJsonObject();
            Json.unknownKeys(entry, "tasks", keys);
            String name = named.apply(Json.getString(entry, "task", ""));
            if (name == null) { continue; }
            if (!entry.has("priority")) {
                ContentLog.LOGGER.error("{} adds the task {} without a priority, so it is dropped; vanilla runs 0 first and its own tasks sit between 1 and 8", owner, name);
                continue;
            }
            if (shoots != null && name.equals("attackRanged") && (entry.has("cooldown") || entry.has("distance"))) { ContentLog.LOGGER.warn("{} gives attackRanged a cooldown or distance next to shoots, which has its own cooldown and range, ignoring them", owner); }
            tasks.add(new TaskDef(name, false, Math.max(0, Json.getInt(entry, "priority")),
                    number(entry, "speed"), number(entry, "nearSpeed"),
                    decimal(entry, "distance"), decimal(entry, "near"), decimal(entry, "chance"), decimal(entry, "leap"),
                    entry.has("cooldown") ? Math.max(1, Json.getInt(entry, "cooldown")) : null,
                    entities(owner, entry), Json.strings(entry, "items"),
                    Json.getBoolean(entry, "sight", true), Json.getBoolean(entry, "nearby", false), Json.getBoolean(entry, "help", false),
                    Json.getBoolean(entry, "memory", false), Json.getBoolean(entry, "close", false), Json.getBoolean(entry, "nocturnal", false),
                    Json.getBoolean(entry, "scared", false), name.equals("attackRanged") ? shoots : null));
        }
        return tasks;
    }

    private static List<String> entities(String owner, JsonObject entry) {
        List<String> found = entry.has("entity") ? MobStats.list(owner, "entity", entry.get("entity")) : null;
        return found == null ? List.of() : found;
    }

    @Nullable private static Kind known(String owner, String name) {
        Kind kind = KINDS.get(Settings.lower(name));
        if (kind == null) { ContentLog.LOGGER.error("{} names the task '{}', which is not one of {}", owner, name, names()); }
        return kind;
    }

    @Nullable private static Double number(JsonObject json, String name) { return json.has(name) ? (double) Json.getFloat(json, name) : null; }

    @Nullable private static Float decimal(JsonObject json, String name) { return json.has(name) ? Json.getFloat(json, name) : null; }

    public static void apply(Mob mob, EntityVariantDef def) { apply(mob, def, def.tasks()); }

    static void apply(Mob mob, EntityVariantDef def, List<TaskDef> asked) { apply(mob, "Entity variant " + def.key(), asked); }

    public static void apply(Mob mob, String owner, List<TaskDef> asked) {
        if (asked.isEmpty()) { return; }
        ContentBrains.besideBrain(mob, owner);
        StringBuilder taken = new StringBuilder();
        for (TaskDef task : asked) {
            if (task.remove() && CLEAR.equals(task.name())) {
                Goals.remove(mob.goalSelector, _ -> true);
                Goals.remove(mob.targetSelector, _ -> true);
                taken.append(" -").append(CLEAR);
            }
        }
        for (TaskDef task : asked) {
            Kind kind = KINDS.get(task.name().toLowerCase(Locale.ROOT));
            if (kind == null) { continue; }
            if (task.remove()) {
                if (kind.type() != null) {
                    strip(mob, mob.goalSelector, kind);
                    strip(mob, mob.targetSelector, kind);
                }
                taken.append(" -").append(kind.name());
                continue;
            }
            if (task.shoots() == null && !kind.needs().isInstance(mob)) {
                ContentLog.LOGGER.error("{} asks for the task {}, which needs {}; {} is not one", owner, kind.name(), kind.needsName(), EntityType.getKey(mob.getType()));
                continue;
            }
            Goal made = kind.maker().make(mob, task, owner);
            if (made == null) { continue; }
            (kind.targeting() ? mob.targetSelector : mob.goalSelector).addGoal(task.priority(), made);
            MADE.put(made, kind);
            taken.append(' ').append(kind.name()).append('@').append(task.priority());
        }
        ContentLog.LOGGER.debug("{} at {}, {}, {} takes its tasks:{}", owner, mob.getBlockX(), mob.getBlockY(), mob.getBlockZ(), taken);
    }

    public static void drop(GoalSelector selector, Class<? extends Goal> type) { Goals.remove(selector, goal -> goal.getClass() == type); }

    public static boolean landsOnLeaves(TamableAnimal tamable, boolean flies) {
        for (WrappedGoal wrapped : tamable.goalSelector.getAvailableGoals()) {
            Kind kind = wrapped.isRunning() ? MADE.get(wrapped.getGoal()) : null;
            if (kind != null && kind.type() == FollowOwnerGoal.class) { return kind == KINDS.get("followownerflying"); }
        }
        return flies;
    }

    private static void strip(Mob mob, GoalSelector selector, Kind kind) { Goals.remove(selector, goal -> kindOf(mob, goal) == kind); }

    @Nullable private static Kind kindOf(Mob mob, Goal goal) {
        Kind made = MADE.get(goal);
        if (made != null) { return made; }
        Class<?> type = goal.getClass();
        if (type == FollowOwnerGoal.class) { return KINDS.get(Compat.flies(mob) ? "followownerflying" : "followowner"); }
        if (type == NearestAttackableTargetGoal.class) {
            if (mob instanceof Ghast) { return KINDS.get("findentitynearestplayer"); }
            if (Compat.isSlime(mob)) { return KINDS.get(((NearestAttackableTargetGoal<?>) goal).targetType == Player.class ? "findentitynearestplayer" : "findentitynearest"); }
            return KINDS.get("nearestattackabletarget");
        }
        if (type == LookAtPlayerGoal.class) { return KINDS.get("watchclosest"); }
        if (type == RankBreakDoorGoal.class) { return KINDS.get("breakdoor"); }
        for (Kind kind : KINDS.values()) { if (kind.type() == type) { return kind; } }
        return null;
    }

    @Nullable private static Class<? extends LivingEntity> entity(TaskDef task, String owner, Level level) {
        if (task.entity().isEmpty()) {
            ContentLog.LOGGER.error("{} asks for the task {} without saying which entity, add \"entity\"", owner, task.name());
            return null;
        }
        if (!exact(task)) {
            ContentLog.LOGGER.error("{} asks for the task {} on several entities, kinds, teams or tags, which it takes one entity id only", owner, task.name());
            return null;
        }
        return living(task.entity().getFirst(), owner, level);
    }

    @Nullable private static Class<? extends LivingEntity> selected(TaskDef task, String owner, Level level) { return !task.entity().isEmpty() && !exact(task) ? LivingEntity.class : entity(task, owner, level); }

    private static boolean exact(TaskDef task) { return task.entity().size() == 1 && !task.entity().getFirst().startsWith("#") && !MobStats.selector(task.entity().getFirst()); }

    @Nullable private static Predicate<LivingEntity> chosen(TaskDef task) {
        if (task.entity().isEmpty()) { return null; }
        return exact(task) ? only(task.entity().getFirst()) : found -> MobStats.targets(task.entity(), found, true);
    }

    @Nullable private static TargetingConditions.Selector picked(TaskDef task) {
        if (task.entity().isEmpty()) { return null; }
        return exact(task) ? picks(task.entity().getFirst()) : (found, _) -> MobStats.targets(task.entity(), found, true);
    }

    @Nullable public static Class<? extends LivingEntity> living(String name, Identifier owner, Level level) { return living(name, "Entity variant " + owner, level); }

    @Nullable public static Class<? extends LivingEntity> living(String name, String owner, Level level) {
        Identifier location = ContentParser.location(name);
        if (location != null && "minecraft".equals(location.getNamespace()) && "player".equals(location.getPath())) { return Player.class; }
        EntityType<?> type = Compat.entityType(location);
        Class<? extends LivingEntity> found = type == null ? null : held(type, level);
        if (found == null) {
            ContentLog.LOGGER.error("{} names '{}', which is not a living entity that is registered", owner, name);
            return null;
        }
        return found;
    }

    @Nullable static Class<? extends LivingEntity> held(EntityType<?> type, Level level) {
        if (CLASSES.containsKey(type)) { return CLASSES.get(type); }
        Class<? extends LivingEntity> found = null;
        Entity made = null;
        try { made = type.create(level, EntitySpawnReason.LOAD); }
        catch (RuntimeException refused) { ContentLog.LOGGER.debug("{} could not be made to read its class off, so nothing can be set to attack it: {}", EntityType.getKey(type), refused.toString()); }
        if (made instanceof LivingEntity) { found = made.getClass().asSubclass(LivingEntity.class); }
        if (made != null) { made.discard(); }
        CLASSES.put(type, found);
        return found;
    }

    @Nullable private static EntityType<?> variant(String name) {
        EntityType<?> type = Compat.entityType(ContentParser.location(name));
        return type != null && ContentEntities.def(type) != null ? type : null;
    }

    @Nullable private static Predicate<LivingEntity> only(String name) {
        EntityType<?> variant = variant(name);
        return variant == null ? null : found -> found.getType() == variant;
    }

    @Nullable private static TargetingConditions.Selector picks(String name) {
        Predicate<LivingEntity> only = only(name);
        return only == null ? null : (found, _) -> only.test(found);
    }

    static TargetingConditions.Selector fairGame(String name) { return fairGame(picks(name)); }

    private static TargetingConditions.Selector fairGame(@Nullable TargetingConditions.Selector only) {
        return only == null ? ContentEntities::fairGame : (found, level) -> only.test(found, level) && ContentEntities.fairGame(found, level);
    }

    private static Goal watching(LookAtPlayerGoal goal, TaskDef task) {
        TargetingConditions.Selector only = picked(task);
        if (only != null) { goal.lookAtContext.selector(only); }
        return goal;
    }

    public static boolean mates(Animal animal, Animal partner) { return animal.getType() == partner.getType() || ContentEntities.def(animal) == null && ContentEntities.def(partner) == null; }

    @Nullable private static Set<Item> items(TaskDef task, String owner) {
        if (task.items().isEmpty()) {
            ContentLog.LOGGER.error("{} asks to be tempted without saying by what, add \"items\"", owner);
            return null;
        }
        Set<Item> wanted = new HashSet<>();
        for (String name : task.items()) {
            Item item = ContentStacks.item(ContentParser.location(name));
            if (item == null) { ContentLog.LOGGER.error("{} would be tempted by '{}', which is not a registered item", owner, name); }
            else { wanted.add(item); }
        }
        return wanted.isEmpty() ? null : wanted;
    }
}
