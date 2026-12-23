package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.client.scripts.ClientScheduler;
import mctmods.resourcedatapackloader.client.scripts.ClientScripts;
import mctmods.resourcedatapackloader.client.util.ClientPackCommands;
import mctmods.resourcedatapackloader.client.util.ClientResets;
import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;
import mctmods.resourcedatapackloader.common.scripts.engine.ScriptEngine;
import mctmods.resourcedatapackloader.common.syncdata.DataReader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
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
    private static long shownTicks = -1L;
    private static float shownPartial;
    private static List<String> shownLeft = new ArrayList<>();
    private static List<String> shownRight = new ArrayList<>();

    private ClientEventRunner() {}

    @SubscribeEvent public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) { return; }
        Minecraft game = Minecraft.getMinecraft();
        if (!started) {
            started = true;
            ClientPackCommands.refresh();
            fire(ClientEventDef.CLIENT_START, game.player);
        }
        if (game.player == null) {
            joined = false;
            return;
        }
        ticks++;
        ClientScripts.refresh();
        if (!joined) {
            joined = true;
            fire(ClientEventDef.CLIENT_LOGIN, game.player);
        }
        fire(ClientEventDef.CLIENT_TICK, game.player);
        ClientScheduler.tick();
    }

    public static boolean started() { return started; }

    @SubscribeEvent public static void onDisconnect(FMLNetworkEvent.ClientDisconnectionFromServerEvent event) {
        ClientResets.onDisconnect(() -> {
            fire(ClientEventDef.CLIENT_LOGOUT, null);
            ClientScripts.clearSession();
        });
    }

    @SubscribeEvent public static void onText(RenderGameOverlayEvent.Text event) {
        if (!Minecraft.getMinecraft().gameSettings.showDebugInfo) { return; }
        event.getLeft().addAll(debugLines(false));
        event.getRight().addAll(debugLines(true));
    }

    public static List<String> debugLines(boolean right) {
        Minecraft game = Minecraft.getMinecraft();
        if (game.player == null) { return new ArrayList<>(); }
        float partial = game.getRenderPartialTicks();
        if (shownTicks != ticks || shownPartial != partial) { buildDebug(game.player, partial); }
        return new ArrayList<>(right ? shownRight : shownLeft);
    }

    private static void buildDebug(EntityPlayer player, float partial) {
        List<String> left = new ArrayList<>();
        List<String> right = new ArrayList<>();
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.DEBUG_TEXT);
        for (ClientEventDef def : defs) {
            if (!def.line.isEmpty() && passes(def, player, player.getPosition(), null)) { (def.right ? right : left).add(def.lineValue.text(DataReader.client())); }
        }
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("left", left);
        bindings.put("right", right);
        for (ClientEventDef def : defs) {
            if (def.script != null && passes(def, player, player.getPosition(), null)) { ClientScripts.run(def, player, bindings); }
        }
        shownLeft = left;
        shownRight = right;
        shownTicks = ticks;
        shownPartial = partial;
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
            if (def.script == null || !ScriptEngine.CANCEL.equals(ClientScripts.run(def, player, shape(pos, state)))) { box(def, player, world, pos, state, event.getPartialTicks()); }
            return;
        }
    }

    private static Map<String, Object> shape(BlockPos pos, IBlockState state) {
        Map<String, Object> bindings = new HashMap<>();
        bindings.put("pos", pos);
        bindings.put("state", state);
        return bindings;
    }

    private static void fire(String kind, EntityPlayer player) {
        for (ClientEventDef def : ClientEvents.of(kind)) {
            if (def.due(ticks) && (player == null ? def.when == null : passes(def, player, player.getPosition(), null))) { run(def, player); }
        }
    }

    private static void run(ClientEventDef def, EntityPlayer player) {
        if (!ScriptEngine.CANCEL.equals(ClientScripts.run(def, player))) { ClientActions.run(def); }
    }

    private static boolean passes(ClientEventDef def, EntityPlayer player, BlockPos pos, IBlockState state) { return passes(def, player, pos, state, player.getHeldItemMainhand()); }

    public static boolean passes(ClientEventDef def, EntityPlayer player, BlockPos pos, @Nullable IBlockState state, ItemStack stack) {
        World world = player.world;
        if (!def.filter.matches(world, pos, world.provider.getDimension(), state, player, stack)) { return false; }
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
