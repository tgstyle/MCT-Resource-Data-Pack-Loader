package mctmods.resourcedatapackloader.client.events;

import mctmods.resourcedatapackloader.common.clientevents.ClientEventDef;
import mctmods.resourcedatapackloader.common.clientevents.ClientEvents;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;

public final class BlockHighlight {
    private static final double GROW = 0.002D;

    private BlockHighlight() {}

    public static void onExtract(ExtractBlockOutlineRenderStateEvent event) {
        List<ClientEventDef> defs = ClientEvents.of(ClientEventDef.BLOCK_HIGHLIGHT);
        Minecraft game = Minecraft.getInstance();
        ClientLevel level = event.getLevel();
        BlockPos pos = event.getBlockPos();
        BlockState state = event.getBlockState();
        if (defs.isEmpty() || game.player == null || state.isAir() || !level.getWorldBorder().isWithinBounds(pos)) { return; }
        for (ClientEventDef def : defs) {
            if (!ClientEventRunner.passes(def, game.player, pos, state)) { continue; }
            if (ClientEventRunner.scriptCancels(def, game.player, pos, state)) {
                event.setCanceled(true);
                return;
            }
            VoxelShape shape = Shapes.create(state.getShape(level, pos, event.getCollisionContext()).bounds().inflate(GROW));
            int argb = ARGB.colorFromFloat(def.alpha, def.red, def.green, def.blue);
            event.addCustomRenderer((renderState, collector, poseStack, levelRenderState) -> {
                Vec3 camera = levelRenderState.cameraRenderState.pos;
                float width = game.gameRenderer.gameRenderState().windowRenderState.appropriateLineWidth;
                poseStack.pushPose();
                poseStack.translate(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z);
                collector.submitShapeOutline(poseStack, shape, RenderTypes.lines(), argb, width, renderState.isTranslucent());
                poseStack.popPose();
                return true;
            });
            return;
        }
    }
}
