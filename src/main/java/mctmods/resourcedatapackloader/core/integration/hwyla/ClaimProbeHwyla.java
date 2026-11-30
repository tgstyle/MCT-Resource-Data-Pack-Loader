package mctmods.resourcedatapackloader.core.integration.hwyla;

import mctmods.resourcedatapackloader.core.integration.ClaimProbe;

import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;
import mcp.mobius.waila.api.IWailaPlugin;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import net.minecraft.block.Block;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import javax.annotation.Nonnull;

@WailaPlugin
@SuppressWarnings("unused")
public class ClaimProbeHwyla implements IWailaPlugin, IWailaDataProvider {
    private static final String ACTIVE = "rdplClaimsActive";
    private static final String CLAIMED = "rdplClaimed";
    private static final String OWNER = "rdplClaimOwner";

    @Override public void register(IWailaRegistrar registrar) {
        registrar.registerBodyProvider(this, Block.class);
        registrar.registerNBTProvider(this, Block.class);
    }

    @Nonnull @Override public List<String> getWailaBody(ItemStack stack, List<String> tooltip, IWailaDataAccessor accessor, IWailaConfigHandler config) {
        NBTTagCompound data = accessor.getNBTData();
        if (data.getBoolean(ACTIVE)) {
            String owner = data.getString(OWNER);
            tooltip.add(data.getBoolean(CLAIMED) ? I18n.format(ClaimProbe.CLAIMED) + " " + owner : I18n.format(ClaimProbe.UNCLAIMED));
        }
        if (ClaimProbe.hardnessActive()) {
            float hardness = ClaimProbe.hardness(accessor.getWorld(), accessor.getPosition(), accessor.getBlockState(), accessor.getPlayer());
            tooltip.add(hardness < 0.0F ? I18n.format(ClaimProbe.UNBREAKABLE) : I18n.format(ClaimProbe.HARDNESS) + " " + ClaimProbe.number(hardness));
        }
        return tooltip;
    }

    @Nonnull @Override public NBTTagCompound getNBTData(EntityPlayerMP player, TileEntity tile, NBTTagCompound tag, World world, BlockPos pos) {
        if (!ClaimProbe.claimsActive()) { return tag; }
        tag.setBoolean(ACTIVE, true);
        tag.setBoolean(CLAIMED, ClaimProbe.isClaimed(world, pos));
        tag.setString(OWNER, ClaimProbe.ownerLabel(world, pos));
        return tag;
    }
}
