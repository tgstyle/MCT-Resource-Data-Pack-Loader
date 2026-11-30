package mctmods.resourcedatapackloader.core.integration.top;

import mctmods.resourcedatapackloader.ResourceDataPackLoader;
import mctmods.resourcedatapackloader.core.integration.ClaimProbe;

import mcjty.theoneprobe.api.IProbeHitData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.ITheOneProbe;
import mcjty.theoneprobe.api.ProbeMode;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.util.function.Function;
import javax.annotation.Nullable;

public class ClaimProbeTop implements Function<ITheOneProbe, Void>, IProbeInfoProvider {
    public static void register() { FMLInterModComms.sendFunctionMessage("theoneprobe", "getTheOneProbe", ClaimProbeTop.class.getName()); }

    @Override @Nullable public Void apply(@Nullable ITheOneProbe probe) {
        if (probe != null) { probe.registerProvider(this); }
        return null;
    }

    @Override public String getID() { return ResourceDataPackLoader.MOD_ID + ":claims"; }

    @Override public void addProbeInfo(ProbeMode mode, IProbeInfo info, EntityPlayer player, World world, IBlockState state, IProbeHitData data) {
        BlockPos pos = data.getPos();
        if (ClaimProbe.claimsActive()) {
            String owner = ClaimProbe.ownerLabel(world, pos);
            info.text(TextFormatting.GRAY + (owner.isEmpty() ? "{*" + ClaimProbe.UNCLAIMED + "*}" : "{*" + ClaimProbe.CLAIMED + "*} " + owner));
        }
        if (ClaimProbe.hardnessActive()) {
            float hardness = ClaimProbe.hardness(world, pos, state, player);
            info.text(TextFormatting.GRAY + (hardness < 0.0F ? "{*" + ClaimProbe.UNBREAKABLE + "*}" : "{*" + ClaimProbe.HARDNESS + "*} " + ClaimProbe.number(hardness)));
        }
    }
}
