package mctmods.resourcedatapackloader.core.integration.galacticraftcore;

import mctmods.resourcedatapackloader.common.entities.EntityStorage;
import mctmods.resourcedatapackloader.common.items.ContentRocketItem;
import mctmods.resourcedatapackloader.common.items.RocketCargo;
import mctmods.resourcedatapackloader.common.ownership.claims.ClaimProtection;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.RocketDef;
import mctmods.resourcedatapackloader.core.integration.extraplanets.EpRockets;
import mctmods.resourcedatapackloader.core.integration.galacticraft.IPackRocket;
import mctmods.resourcedatapackloader.core.util.ContentLog;

import java.util.List;
import java.util.function.ToIntFunction;
import javax.annotation.Nullable;
import micdoodle8.mods.galacticraft.api.entity.IRocketType.EnumRocketType;
import micdoodle8.mods.galacticraft.api.prefab.entity.EntitySpaceshipBase;
import micdoodle8.mods.galacticraft.core.GCBlocks;
import micdoodle8.mods.galacticraft.core.GCFluids;
import micdoodle8.mods.galacticraft.core.entities.player.GCPlayerStats;
import micdoodle8.mods.galacticraft.core.tile.TileEntityLandingPad;
import micdoodle8.mods.galacticraft.core.util.PlayerUtil;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;

public final class GcRockets {
    private static final String CARGO = "Items";
    private static final String FUEL = "RocketFuel";
    private static final int CARGO_LIST = 9;
    private static final float ON_PAD = 0.4F;

    private GcRockets() {}

    public static int tier(Entity rocket, int base) { return orBase(rocket, def -> def.tier, base); }

    public static int fuelTank(Entity rocket, int base) { return orBase(rocket, def -> def.fuelTank, base); }

    private static int orBase(Entity rocket, ToIntFunction<RocketDef> field, int base) {
        RocketDef def = RocketCargo.def(rocket);
        if (def == null) { return base; }
        int value = field.applyAsInt(def);
        return value < 0 ? base : value;
    }

    public static ItemStack picked(Entity rocket) {
        Item item = item(rocket);
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }

    public static List<ItemStack> dropped(Entity rocket, List<ItemStack> drops) {
        if (rocket instanceof IInventory) {
            IInventory flown = (IInventory) rocket;
            for (int slot = 0; slot < flown.getSizeInventory(); slot++) {
                ItemStack stack = flown.getStackInSlot(slot);
                if (!stack.isEmpty()) { drops.add(stack); }
            }
        }
        drops.addAll(EntityStorage.taken(rocket));
        Item item = item(rocket);
        if (item == null) { return drops; }
        ItemStack packed = carrying(item, NonNullList.create());
        NBTTagCompound tag = packed.getTagCompound();
        if (tag != null) { tag.setInteger(FUEL, rocket instanceof EntitySpaceshipBase ? ((EntitySpaceshipBase) rocket).fuelTank.getFluidAmount() : EpRockets.charge(rocket)); }
        drops.add(packed);
        return drops;
    }

    @SuppressWarnings("unused") public static void teleported(Entity rocket, EntityPlayerMP player) {
        Item item = item(rocket);
        EntityPlayerMP rider = PlayerUtil.getPlayerBaseServerFromPlayer(player, false);
        if (item == null || rider == null) { return; }
        GCPlayerStats stats = GCPlayerStats.get(rider);
        NonNullList<ItemStack> held = stats.getRocketStacks();
        if (held == null || held.isEmpty()) { return; }
        held.set(held.size() - 1, carrying(item, NonNullList.create()));
        stats.setRocketItem(item);
        stats.setRocketType(0);
    }

    public static EnumActionResult place(EntityPlayer player, ItemStack stack, World world, BlockPos pos, boolean keeps, ResourceLocation variant) {
        Class<? extends Entity> type = EntityList.getClass(variant);
        boolean electric = electric(type);
        for (int x = -1; x < 2; x++) {
            for (int z = -1; z < 2; z++) {
                BlockPos pad = pos.add(x, 0, z);
                if (!pad(world.getBlockState(pad), electric)) { continue; }
                if (ClaimProtection.refusesPlacing(player, pad) || !placed(stack, world, pad, variant, electric)) { return EnumActionResult.FAIL; }
                if (!keeps) { stack.shrink(1); }
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }

    private static boolean electric(@Nullable Class<?> type) { return type != null && IPackRocket.class.isAssignableFrom(type) && !EntitySpaceshipBase.class.isAssignableFrom(type); }

    private static boolean pad(IBlockState state, boolean electric) {
        if (electric) { return EpRockets.pad(state); }
        return state.getBlock() == GCBlocks.landingPadFull && state.getBlock().getMetaFromState(state) == 0;
    }

    private static boolean free(@Nullable TileEntity tile, boolean electric) {
        if (electric) { return EpRockets.free(tile); }
        return tile instanceof TileEntityLandingPad && ((TileEntityLandingPad) tile).getDockedEntity() == null;
    }

    private static boolean placed(ItemStack stack, World world, BlockPos pad, ResourceLocation variant, boolean electric) {
        if (!free(world.getTileEntity(pad), electric)) { return false; }
        Entity made = EntityList.createEntityByIDFromName(variant, world);
        RocketDef def = made == null ? null : RocketCargo.def(made);
        if (def == null || !(made instanceof IPackRocket)) {
            ContentLog.LOGGER.error("Rocket item {} places {}, which is not an entity variant of a Galacticraft or ExtraPlanets rocket with a galacticraft block", stack.getItem().getRegistryName(), variant);
            return false;
        }
        IPackRocket rocket = (IPackRocket) made;
        rocket.packType(def.cargoSlots == 27 ? EnumRocketType.INVENTORY27 : def.cargoSlots == 36 ? EnumRocketType.INVENTORY36 : def.cargoSlots == 54 ? EnumRocketType.INVENTORY54 : EnumRocketType.DEFAULT);
        NonNullList<ItemStack> cargo = NonNullList.withSize(made instanceof IInventory ? ((IInventory) made).getSizeInventory() : 0, ItemStack.EMPTY);
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && tag.hasKey(CARGO, CARGO_LIST)) { ItemStackHelper.loadAllItems(tag, cargo); }
        else { RocketCargo.preload(def, cargo); }
        rocket.packCargo(cargo);
        made.setPosition(pad.getX() + 0.5D, pad.getY() + ON_PAD + (electric ? EpRockets.offset(made) : ((EntitySpaceshipBase) made).getOnPadYOffset()), pad.getZ() + 0.5D);
        made.prevPosX = made.posX;
        made.prevPosY = made.posY;
        made.prevPosZ = made.posZ;
        world.spawnEntity(made);
        if (tag == null || !tag.hasKey(FUEL)) { return true; }
        if (electric) { EpRockets.charge(made, tag.getInteger(FUEL)); }
        else { ((EntitySpaceshipBase) made).fuelTank.fill(new FluidStack(GCFluids.fluidFuel, tag.getInteger(FUEL)), true); }
        return true;
    }

    private static ItemStack carrying(Item item, NonNullList<ItemStack> cargo) {
        ItemStack packed = new ItemStack(item);
        packed.setTagCompound(ItemStackHelper.saveAllItems(new NBTTagCompound(), cargo));
        return packed;
    }

    @Nullable private static Item item(Entity rocket) {
        ResourceLocation variant = EntityList.getKey(rocket);
        return variant == null ? null : ContentRocketItem.placing(variant);
    }
}
