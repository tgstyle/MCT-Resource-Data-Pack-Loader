package mctmods.resourcedatapackloader.core.util;

import mctmods.resourcedatapackloader.common.util.entity.SwoopMoveControl;
import mctmods.resourcedatapackloader.core.config.Settings;
import mctmods.resourcedatapackloader.core.util.concurrent.Registered;

import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.behavior.TryFindWater;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.TryFindWaterGoal;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.monster.zombie.ZombieVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.chunk.ProtoChunk;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.RandomState;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.blending.Blender;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.scores.PlayerTeam;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

public final class Compat {
    private Compat() {}

    public static String conditionKey() { return "condition"; }

    public static String entityTypeKey() { return "type"; }

    public static String damageTagId(String id) { return id; }

    @Nullable public static EntityType<?> entityType(@Nullable Identifier id) { return Registered.find(BuiltInRegistries.ENTITY_TYPE, id); }

    @Nullable public static EntityType<?> entityType(String name) { return Registered.find(BuiltInRegistries.ENTITY_TYPE, Identifier.tryParse(name)); }

    public static EntityType<Player> player() { return EntityType.PLAYER; }

    public static EntityType<Villager> villager() { return EntityType.VILLAGER; }

    public static EntityType<ZombieVillager> zombieVillager() { return EntityType.ZOMBIE_VILLAGER; }

    public static EntityType<ItemEntity> item() { return EntityType.ITEM; }

    public static EntityType<ArmorStand> armorStand() { return EntityType.ARMOR_STAND; }

    public static boolean flies(Mob mob) { return mob instanceof FlyingAnimal; }

    public static void refuseSpecificInteract(Predicate<Player> refused) {
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGH, (PlayerInteractEvent.EntityInteractSpecific event) -> { if (refused.test(event.getEntity())) { event.setCanceled(true); } });
    }

    public static void refuseSpecificInteractWith(BiPredicate<Player, Entity> refused) {
        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.EntityInteractSpecific event) -> { if (refused.test(event.getEntity(), event.getTarget())) { event.setCanceled(true); } });
    }

    public static void refuseSpecificInteractUsing(BiPredicate<Player, ItemStack> refused) {
        NeoForge.EVENT_BUS.addListener((PlayerInteractEvent.EntityInteractSpecific event) -> { if (refused.test(event.getEntity(), event.getItemStack())) { event.setCanceled(true); } });
    }

    public static boolean isSlime(Mob mob) { return mob instanceof Slime; }

    public static Optional<Class<? extends Goal>> tryFindWaterType() { return Optional.of(TryFindWaterGoal.class); }

    public static Goal tryFindWater(PathfinderMob mob) { return new TryFindWaterGoal(mob); }

    public static Optional<BehaviorControl<PathfinderMob>> tryFindWaterBehavior(int range, float speed) { return Optional.of(TryFindWater.create(range, speed)); }

    public static MoveControl moveControl(Mob mob) { return new MoveControl(mob); }

    public static MoveControl swoopMoveControl(Mob mob) { return new SwoopMoveControl(mob); }

    public static int arrowLoose(ItemStack stack, Level level, Player player, int charge) { return EventHooks.onArrowLoose(stack, level, player, charge, true); }

    @SuppressWarnings("unused") public static void knockback(LivingEntity target, double power, double x, double z, DamageSource source, float damage) { target.knockback(power, x, z); }

    @Nullable public static ChatFormatting teamColor(String name) {
        ChatFormatting color = ChatFormatting.getByName(Settings.lower(name));
        return color != null && color.isColor() ? color : null;
    }

    public static void setTeamColor(PlayerTeam team, ChatFormatting color) { team.setColor(color); }

    public static Block orangeTerracotta() { return Blocks.ORANGE_TERRACOTTA; }

    public static TagKey<Block> saplings() { return BlockTags.SAPLINGS; }

    @SuppressWarnings("deprecation") public static LakeFeature.Configuration lake(Block fluid, Block barrier) { return new LakeFeature.Configuration(BlockStateProvider.simple(fluid), BlockStateProvider.simple(barrier)); }

    public static boolean explodes(BedRule rule) { return rule.explodes(); }

    public static void markPostProcessing(ChunkAccess chunk, BlockPos pos) { chunk.markPosForPostprocessing(pos); }

    public static void generate(ServerLevel world, ProtoChunk chunk) {
        ChunkGenerator generator = world.getChunkSource().getGenerator();
        RandomState random = world.getChunkSource().randomState();
        ScratchRegion region = new ScratchRegion(world, chunk);
        StructureManager structures = world.structureManager().forWorldGenRegion(region);
        generator.createBiomes(random, Blender.empty(), structures, chunk).join();
        generator.fillFromNoise(Blender.empty(), random, structures, chunk).join();
        if (generator instanceof NoiseBasedChunkGenerator noise) {
            noise.buildSurface(chunk, new WorldGenerationContext(noise, world), random, structures, region.getBiomeManager(), world.registryAccess().lookupOrThrow(Registries.BIOME), Blender.empty());
            noise.applyCarvers(region, world.getSeed(), random, region.getBiomeManager(), structures, chunk);
        }
    }
}
