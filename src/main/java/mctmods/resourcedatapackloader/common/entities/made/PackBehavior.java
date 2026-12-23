package mctmods.resourcedatapackloader.common.entities.made;

import mctmods.resourcedatapackloader.common.entities.ContentEntities;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityTypeDef;
import mctmods.resourcedatapackloader.common.pack.definitions.entities.EntityVariantDef;
import mctmods.resourcedatapackloader.common.util.ContentAttributes;
import mctmods.resourcedatapackloader.core.util.ContentLog;
import mctmods.resourcedatapackloader.core.util.Registries;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AbstractAttributeMap;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class PackBehavior {
    private static final Map<String, Item> ITEMS = new ConcurrentHashMap<>();

    private PackBehavior() {}

    @Nullable private static EntityVariantDef def(Entity entity) { return ContentEntities.BY_CLASS.get(entity.getClass()); }

    public static EntityTypeDef type(Entity entity) {
        EntityVariantDef def = def(entity);
        return def == null || def.type == null ? EntityTypeDef.NONE : def.type;
    }

    public static float width(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.width > 0.0F ? def.width : type(entity).defaultWidth();
    }

    public static float height(Entity entity) {
        EntityVariantDef def = def(entity);
        return def != null && def.height > 0.0F ? def.height : type(entity).defaultHeight();
    }

    public static void attributes(EntityLivingBase living) {
        EntityVariantDef def = def(living);
        if (def == null) { return; }
        AbstractAttributeMap map = living.getAttributeMap();
        ContentAttributes.instance(map, SharedMonsterAttributes.ATTACK_DAMAGE.getName());
        for (String name : def.combat.attributes.keySet()) { ContentAttributes.instance(map, name, def.registryName); }
    }

    public static boolean isCreatureType(EntityLiving mob, EnumCreatureType asked, boolean forSpawnCount, boolean vanilla) {
        EnumCreatureType own = type(mob).creatureType;
        if (own == null) { return vanilla; }
        return own == asked && !(forSpawnCount && mob.isNoDespawnRequired());
    }

    public static boolean canSpawn(EntityLiving mob, boolean vanilla) {
        EntityTypeDef type = type(mob);
        int light = mob.world.getLight(new BlockPos(mob));
        if ((type.minLight >= 0 && light < type.minLight) || (type.maxLight >= 0 && light > type.maxLight)) { return false; }
        if (type.spawnPlacement.isEmpty()) { return vanilla; }
        AxisAlignedBB box = mob.getEntityBoundingBox();
        return placed(mob, type.spawnPlacement) && mob.world.getCollisionBoxes(mob, box).isEmpty() && mob.world.checkNoEntityCollision(box, mob);
    }

    private static boolean placed(EntityLiving mob, String placement) {
        World world = mob.world;
        BlockPos pos = new BlockPos(mob);
        BlockPos below = pos.down();
        AxisAlignedBB box = mob.getEntityBoundingBox();
        switch (placement) {
            case EntityTypeDef.GROUND: return world.getBlockState(below).getBlock().canCreatureSpawn(world.getBlockState(below), world, below, EntityLiving.SpawnPlacementType.ON_GROUND) && !world.containsAnyLiquid(box);
            case EntityTypeDef.AIR: return world.isAirBlock(pos) && !world.containsAnyLiquid(box);
            case EntityTypeDef.WATER: return world.getBlockState(pos).getMaterial() == Material.WATER;
            case EntityTypeDef.LAVA: return world.getBlockState(pos).getMaterial() == Material.LAVA;
            default: return true;
        }
    }

    public static Item item(String name) {
        if (name.isEmpty()) { return Items.AIR; }
        Item known = ITEMS.get(name);
        if (known != null) { return known; }
        Item found = Registries.itemNamed(name);
        if (found == null) { ContentLog.LOGGER.error("An entity type names item {}, which nothing registers", name); }
        Item kept = found == null ? Items.AIR : found;
        ITEMS.put(name, kept);
        return kept;
    }

    public static ItemStack stack(String name) {
        Item item = item(name);
        return item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
    }

    public static boolean holds(List<String> names, ItemStack stack) {
        if (stack.isEmpty()) { return false; }
        for (String name : names) {
            if (stack.getItem() == item(name)) { return true; }
        }
        return false;
    }

    @Nullable public static EntityAgeable child(EntityAgeable parent) {
        EntityTypeDef type = type(parent);
        ResourceLocation id = type.breedingChild.isEmpty() ? EntityList.getKey(parent) : new ResourceLocation(type.breedingChild);
        Entity made = id == null ? null : EntityList.createEntityByIDFromName(id, parent.world);
        if (!(made instanceof EntityAgeable)) {
            ContentLog.LOGGER.error("Entity type {} breeds into {}, which is not an animal, so no child is born", EntityList.getKey(parent), id);
            return null;
        }
        EntityAgeable baby = (EntityAgeable) made;
        baby.setGrowingAge(-24000);
        return baby;
    }

    public static boolean expired(Entity entity, int life) {
        int span = type(entity).lifespan;
        return span > 0 && life >= span;
    }
}
