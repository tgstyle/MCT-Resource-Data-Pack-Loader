package mctmods.resourcedatapackloader.common.environment;

import mctmods.resourcedatapackloader.common.locate.ContentLocate;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.MeteorDef;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyEventDef;
import mctmods.resourcedatapackloader.common.util.entity.Spawns;
import mctmods.resourcedatapackloader.common.util.messages.Says;
import mctmods.resourcedatapackloader.common.util.world.WorldFx;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraftforge.common.util.Constants;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

final class ContentMeteors {
    private static final String TAG = "RdplMeteor";
    private static final String TEMPLATE = "Template";
    private static final String POWER = "Power";
    private static final String SUMMONS = "Summons";
    private static final String ID = "Id";
    private static final String COUNT = "Count";
    private static final String MESSAGE = "Message";
    private static final String SOUND = "Sound";
    private static final String LOCATE = "LocateAs";
    private static final String TRAIL = "Trail";
    private static final long DAY = 24000L;
    private static final int CHECK = 20;
    private static final double FALL = -0.5D;
    private static final Map<Entity, EnumParticleTypes> FLYING = new LinkedHashMap<>();
    private static final Set<String> WARNED = new HashSet<>();

    private ContentMeteors() {}

    static void forget() {
        FLYING.clear();
        WARNED.clear();
    }

    static void roll(EntityPlayer player, SkyEventDef sky, MeteorDef def) {
        World world = player.world;
        long now = world.getTotalWorldTime();
        if (now < def.graceDays * DAY) { return; }
        IBlockState body = body(def.block);
        if (body == null) { return; }
        double angle = world.rand.nextDouble() * Math.PI * 2.0D;
        double reach = def.radius * Math.sqrt(world.rand.nextDouble());
        int x = MathHelper.floor(player.posX + Math.cos(angle) * reach);
        int z = MathHelper.floor(player.posZ + Math.sin(angle) * reach);
        MeteorSites sites = MeteorSites.of(world);
        if (sites.keptOff(x, z, now)) { return; }
        if (def.keepChunks > 0 && def.keepTicks > 0) { sites.keep(x, z, def.keepChunks, now + def.keepTicks); }
        NBTTagCompound meteor = impact(world, sky, def);
        BlockPos column = new BlockPos(x, 0, z);
        if (ready(world, column)) {
            launch(world, sky, body, column, meteor);
            return;
        }
        if (!def.locateAs.isEmpty()) { ContentLocate.record(world, def.locateAs, new BlockPos(x, world.getSeaLevel(), z)); }
        meteor.removeTag(LOCATE);
        sites.hold(x, z, meteor);
    }

    static void joined(Entity entity) {
        if (!(entity instanceof EntityFallingBlock) || !entity.getEntityData().hasKey(TAG, Constants.NBT.TAG_COMPOUND)) { return; }
        String trail = entity.getEntityData().getCompoundTag(TAG).getString(TRAIL);
        FLYING.put(entity, trail.isEmpty() ? null : EnumParticleTypes.getByName(trail));
    }

    static void tick(World world) {
        if (!FLYING.isEmpty()) { fly(world); }
        if (world.getTotalWorldTime() % CHECK != 0) { return; }
        for (NBTTagCompound waiting : MeteorSites.of(world).landable(world)) { land(world, world.getTopSolidOrLiquidBlock(MeteorSites.column(waiting)), MeteorSites.meteor(waiting)); }
    }

    static boolean ready(World world, BlockPos column) { return world.isBlockLoaded(column) && world.getChunk(column).isPopulated(); }

    private static NBTTagCompound impact(World world, SkyEventDef sky, MeteorDef def) {
        NBTTagCompound meteor = new NBTTagCompound();
        MeteorDef.Structure picked = WeightedPicks.pick(def.structures, structure -> structure.weight, world.rand);
        meteor.setString(TEMPLATE, picked == null ? "" : picked.template.toString());
        meteor.setFloat(POWER, def.explosion);
        NBTTagList summons = new NBTTagList();
        for (MeteorDef.Summon summon : def.summons) {
            int count = summon.min + world.rand.nextInt(summon.max - summon.min + 1);
            if (count == 0) { continue; }
            NBTTagCompound one = new NBTTagCompound();
            one.setString(ID, summon.entity.toString());
            one.setInteger(COUNT, count);
            summons.appendTag(one);
        }
        meteor.setTag(SUMMONS, summons);
        meteor.setString(MESSAGE, def.message);
        meteor.setString(SOUND, sky.sound);
        meteor.setString(LOCATE, def.locateAs);
        meteor.setString(TRAIL, sky.trail == null ? "" : sky.trail.getParticleName());
        return meteor;
    }

    private static void launch(World world, SkyEventDef sky, IBlockState body, BlockPos column, NBTTagCompound meteor) {
        int top = world.getHeight(column).getY();
        double y = Math.min(top + sky.minHeight + world.rand.nextInt(sky.maxHeight - sky.minHeight + 1), world.getHeight() - 1);
        EntityFallingBlock falling = new EntityFallingBlock(world, column.getX() + 0.5D, y, column.getZ() + 0.5D, body);
        falling.fallTime = 1;
        falling.shouldDropItem = false;
        falling.motionY = FALL;
        falling.getEntityData().setTag(TAG, meteor);
        world.spawnEntity(falling);
    }

    private static void fly(World world) {
        List<EntityFallingBlock> down = new ArrayList<>();
        Iterator<Map.Entry<Entity, EnumParticleTypes>> each = FLYING.entrySet().iterator();
        while (each.hasNext()) {
            Map.Entry<Entity, EnumParticleTypes> held = each.next();
            Entity body = held.getKey();
            if (body.world != world) { continue; }
            if (body.isDead || !body.isAddedToWorld()) {
                each.remove();
                if (body.isDead && body.onGround) { down.add((EntityFallingBlock) body); }
            }
            else if (held.getValue() != null) { WorldFx.particles(world, body.posX, body.posY, body.posZ, held.getValue(), 3, 0.1D, 0.1D); }
        }
        for (EntityFallingBlock body : down) { landed(world, body); }
    }

    private static void landed(World world, EntityFallingBlock body) {
        BlockPos at = new BlockPos(body);
        if (world.getBlockState(at) == body.getBlock()) { world.setBlockToAir(at); }
        land(world, at, body.getEntityData().getCompoundTag(TAG));
    }

    private static void land(World world, BlockPos at, NBTTagCompound meteor) {
        float power = meteor.getFloat(POWER);
        if (power > 0.0F) { world.newExplosion(null, at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, power, false, true); }
        place(world, at, meteor.getString(TEMPLATE));
        summon(world, world.getTopSolidOrLiquidBlock(at), meteor.getTagList(SUMMONS, Constants.NBT.TAG_COMPOUND));
        WorldFx.play(world, at.getX() + 0.5D, at.getY() + 0.5D, at.getZ() + 0.5D, meteor.getString(SOUND), SoundCategory.AMBIENT);
        String message = meteor.getString(MESSAGE);
        for (EntityPlayer player : world.playerEntities) { Says.chat(player, TextFormatting.GOLD, message); }
        String name = meteor.getString(LOCATE);
        if (!name.isEmpty()) { ContentLocate.record(world, name, at); }
    }

    private static void place(World world, BlockPos at, String named) {
        if (named.isEmpty() || !(world instanceof WorldServer)) { return; }
        WorldServer server = (WorldServer) world;
        Template template = server.getStructureTemplateManager().get(server.getMinecraftServer(), new ResourceLocation(named));
        if (template == null) {
            warn(named, "A skyEvents meteor names the structure '{}', which is no template, so none is placed");
            return;
        }
        BlockPos size = template.getSize();
        template.addBlocksToWorld(world, at.add(-size.getX() / 2, -size.getY() / 2, -size.getZ() / 2), new PlacementSettings());
    }

    private static void summon(World world, BlockPos top, NBTTagList summons) {
        for (int i = 0; i < summons.tagCount(); i++) {
            NBTTagCompound one = summons.getCompoundTagAt(i);
            ResourceLocation id = new ResourceLocation(one.getString(ID));
            for (int n = 0; n < one.getInteger(COUNT); n++) {
                Entity made = Spawns.placed(world, id, top.getX() + 0.5D, top.getY(), top.getZ() + 0.5D, world.rand.nextFloat() * 360.0F, 0.0F, true);
                if (made == null) {
                    warn(id.toString(), "A skyEvents meteor summons '{}', which is no entity, so it is skipped");
                    break;
                }
                world.spawnEntity(made);
            }
        }
    }

    @Nullable private static IBlockState body(ResourceLocation named) {
        Block block = ForgeRegistries.BLOCKS.getValue(named);
        if (block != null && block != Blocks.AIR) { return block.getDefaultState(); }
        warn(named.toString(), "A skyEvents meteor names the block '{}', which is no block, so it never falls");
        return null;
    }

    private static void warn(String what, String message) { if (WARNED.add(what)) { ContentLog.LOGGER.error(message, what); } }
}
