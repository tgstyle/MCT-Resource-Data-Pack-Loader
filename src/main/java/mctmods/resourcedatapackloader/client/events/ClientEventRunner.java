package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.util.ClientResets;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) public final class ClientEventRunner {
    private static final double GROW = 0.002D;
    private static boolean started;
    private static boolean joined;
    private static long ticks;

    private ClientEventRunner() {}

    @SubscribeEvent public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        Minecraft game = Minecraft.getMinecraft();
        if (!started) {
            started = true;
            fire(ClientEventDef.CLIENT_START, game.player);
        }
        if (game.player == null) {
            joined = false;
            return;
        }
        ticks++;
        if (!joined) {
            joined = true;
            fire(ClientEventDef.CLIENT_LOGIN, game.player);
        }
        fire(ClientEventDef.CLIENT_TICK, game.player);
    }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) { ClientResets.onDisconnect(() -> fire(ClientEventDef.CLIENT_LOGOUT, null)); }

    @SubscribeEvent public static void onText(RenderGameOverlayEvent.Text event) {
        if (!Minecraft.getMinecraft().gameSettings.showDebugInfo) { return; }
        event.getLeft().addAll(debugLines(false));
        event.getRight().addAll(debugLines(true));
    }

    public static List<String> debugLines(boolean right) {
        List<String> lines = new ArrayList<>();
        Minecraft game = Minecraft.getMinecraft();
        if (game.player == null) { return lines; }
        for (ClientEventDef def : ClientEvents.of(ClientEventDef.DEBUG_TEXT)) {
            if (def.right == right && passes(def, game.player, game.player.getPosition(), null)) { lines.add(def.lineValue.text(DataReader.client())); }
        }
        return lines;
    }

    @SubscribeEvent public static void onHighlight(DrawBlockHighlightEvent event) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.BLOCK_HIGHLIGHT);
        RayTraceResult target = event.getTarget();
        if (defs.isEmpty() || event.getSubID() != 0 || target.typeOfHit != RayTraceResult.Type.BLOCK) { return; }
        EntityPlayer player = event.getPlayer();
        World world = player.world;
        BlockPos pos = target.getBlockPos();
        IBlockState state = world.getBlockState(pos);
        if (state.getMaterial() == Material.AIR || !world.getWorldBorder().contains(pos)) { return; }
        for (ClientEventDef def : defs) {
            if (!passes(def, player, pos, state)) { continue; }
            event.setCanceled(true);
            box(def, player, world, pos, state, event.getPartialTicks());
            return;
        }
    }

    private static void fire(String kind, EntityPlayer player) {
        for (ClientEventDef def : ClientEvents.of(kind)) {
            if (def.due(ticks) && (player == null ? def.when == null : passes(def, player, player.getPosition(), null))) { ClientActions.run(def); }
        }
    }

    private static boolean passes(ClientEventDef def, EntityPlayer player, BlockPos pos, IBlockState state) {
        World world = player.world;
        if (!def.filter.matches(world, pos, world.provider.getDimension(), state, player, player.getHeldItemMainhand())) { return false; }
        return def.when == null || ClientWhen.met(def.when, player);
    }

    private static void box(ClientEventDef def, EntityPlayer player, World world, BlockPos pos, IBlockState state, float partial) {
        GlStateManager.enableBlend();
        GlStateManager.tryBlendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.glLineWidth(2.0F);
        GlStateManager.disableTexture2D();
        GlStateManager.depthMask(false);
        double x = player.lastTickPosX + (player.posX - player.lastTickPosX) * partial;
        double y = player.lastTickPosY + (player.posY - player.lastTickPosY) * partial;
        double z = player.lastTickPosZ + (player.posZ - player.lastTickPosZ) * partial;
        RenderGlobal.drawSelectionBoundingBox(state.getSelectedBoundingBox(world, pos).grow(GROW).offset(-x, -y, -z), def.red, def.green, def.blue, def.alpha);
        GlStateManager.depthMask(true);
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }
}
