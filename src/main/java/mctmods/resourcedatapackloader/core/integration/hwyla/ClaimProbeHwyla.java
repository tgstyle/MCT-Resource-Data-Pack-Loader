package mctmods.resourcedatapackloader.core.integration.hwyla;

import mctmods.resourcedatapackloader.client.util.ClientClaims;
import mctmods.resourcedatapackloader.core.integration.ClaimProbe;

import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import mcp.mobius.waila.api.IWailaDataProvider;
import mcp.mobius.waila.api.IWailaPlugin;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import net.minecraft.block.Block;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nonnull;

@WailaPlugin
@SuppressWarnings("unused")
public class ClaimProbeHwyla implements IWailaPlugin, IWailaDataProvider {
    @Override public void register(IWailaRegistrar registrar) { registrar.registerBodyProvider(this, Block.class); }

    @Nonnull @Override public List<String> getWailaBody(ItemStack stack, List<String> tooltip, IWailaDataAccessor accessor, IWailaConfigHandler config) {
        String owner = ClientClaims.ownerAt(accessor.getWorld(), accessor.getPosition());
        if (owner != null) { tooltip.add(owner.isEmpty() ? I18n.format(ClaimProbe.UNCLAIMED) : I18n.format(ClaimProbe.CLAIMED) + " " + owner); }
        if (ClaimProbe.hardnessActive()) {
            float hardness = ClaimProbe.hardness(accessor.getWorld(), accessor.getPosition(), accessor.getBlockState(), accessor.getPlayer());
            tooltip.add(hardness < 0.0F ? I18n.format(ClaimProbe.UNBREAKABLE) : I18n.format(ClaimProbe.HARDNESS) + " " + ClaimProbe.number(hardness));
        }
        return tooltip;
    }

}
