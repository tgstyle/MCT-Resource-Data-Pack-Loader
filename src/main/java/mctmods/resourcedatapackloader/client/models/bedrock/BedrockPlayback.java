package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.client.renderer.RenderPackLiving;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockChannel;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockTracks;
import mctmods.resourcedatapackloader.common.pack.io.bedrock.Molang;

import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.Mth;

final class BedrockPlayback implements Molang.Context {
    private static final float WALKING = 0.05F;
    private static final float DEATH_TICKS = 20.0F;
    private final float[] sampled = new float[BedrockChannel.AXES];
    private double animTime;
    private double lifeTime;
    private double groundSpeed;
    private double headX;
    private double headY;

    @Override public double animTime() { return animTime; }

    @Override public double lifeTime() { return lifeTime; }

    @Override public double groundSpeed() { return groundSpeed; }

    @Override public double headX() { return headX; }

    @Override public double headY() { return headY; }

    @Nullable static String pick(RenderPackLiving.State source, Set<String> mapped) {
        if (source.deathTime > 0.0F && mapped.contains(BedrockStates.DEATH)) { return BedrockStates.DEATH; }
        if (source.hurtTime > 0 && mapped.contains(BedrockStates.HURT)) { return BedrockStates.HURT; }
        if (source.swing > 0.0F && mapped.contains(BedrockStates.ATTACK)) { return BedrockStates.ATTACK; }
        if (source.walkAnimationSpeed > WALKING && mapped.contains(BedrockStates.WALK)) { return BedrockStates.WALK; }
        return mapped.contains(BedrockStates.IDLE) ? BedrockStates.IDLE : null;
    }

    void apply(BedrockModel model, RenderPackLiving.State source) {
        for (BedrockBone3d bone : model.bones()) { bone.reset(); }
        String state = pick(source, model.states().keySet());
        if (state == null) { return; }
        BedrockAnimation animation = model.states().get(state);
        lifeTime = source.ageInTicks / 20.0F;
        groundSpeed = source.groundSpeed;
        headX = source.xRot;
        headY = source.yRot;
        animTime = time(state, source, animation);
        for (Map.Entry<String, BedrockTracks> entry : animation.bones().entrySet()) {
            BedrockBone3d bone = model.bone(entry.getKey());
            if (bone != null) { pose(bone, entry.getValue()); }
        }
    }

    private void pose(BedrockBone3d bone, BedrockTracks tracks) {
        if (tracks.rotation() != null) {
            tracks.rotation().sample((float) animTime, this, sampled);
            bone.addRotation(BedrockAxes.rotation(sampled));
        }
        if (tracks.position() != null) {
            tracks.position().sample((float) animTime, this, sampled);
            bone.addPosition(BedrockAxes.position(sampled));
        }
        if (tracks.scale() != null) {
            tracks.scale().sample((float) animTime, this, sampled);
            bone.scaleBy(sampled);
        }
    }

    private static float time(String state, RenderPackLiving.State source, BedrockAnimation animation) {
        float raw = switch (state) {
            case BedrockStates.DEATH -> Mth.clamp(source.deathTime / DEATH_TICKS, 0.0F, 1.0F) * animation.length();
            case BedrockStates.HURT -> source.hurtDuration > 0 ? (1.0F - (source.hurtTime - source.partialTick) / source.hurtDuration) * animation.length() : 0.0F;
            case BedrockStates.ATTACK -> source.swing * animation.length();
            default -> source.ageInTicks / 20.0F;
        };
        if (animation.length() <= 0.0F) { return 0.0F; }
        if (animation.loop() == BedrockAnimation.Loop.LOOP) { return raw - animation.length() * (float) Math.floor(raw / animation.length()); }
        return Mth.clamp(raw, 0.0F, animation.length());
    }
}
