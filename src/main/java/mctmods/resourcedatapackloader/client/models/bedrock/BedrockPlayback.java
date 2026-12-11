package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockChannel;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockTracks;
import mctmods.resourcedatapackloader.common.pack.io.bedrock.Molang;

import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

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

    @Nullable static String pick(LivingEntity entity, float attackTime, float limbSwingAmount, Set<String> mapped) {
        if (entity.deathTime > 0 && mapped.contains(BedrockStates.DEATH)) { return BedrockStates.DEATH; }
        if (entity.hurtTime > 0 && mapped.contains(BedrockStates.HURT)) { return BedrockStates.HURT; }
        if (attackTime > 0.0F && mapped.contains(BedrockStates.ATTACK)) { return BedrockStates.ATTACK; }
        if (limbSwingAmount > WALKING && mapped.contains(BedrockStates.WALK)) { return BedrockStates.WALK; }
        return mapped.contains(BedrockStates.IDLE) ? BedrockStates.IDLE : null;
    }

    void apply(BedrockModel model, Mob entity, float limbSwingAmount, float ageInTicks, float headYaw, float headPitch) {
        for (BedrockBone3d bone : model.bones()) { bone.reset(); }
        String state = pick(entity, model.attackTime, limbSwingAmount, model.states().keySet());
        if (state == null) { return; }
        BedrockAnimation animation = model.states().get(state);
        lifeTime = ageInTicks / 20.0F;
        groundSpeed = Math.hypot(entity.getX() - entity.xo, entity.getZ() - entity.zo) * 20.0;
        headX = headPitch;
        headY = headYaw;
        animTime = time(state, entity, model.attackTime, ageInTicks, animation);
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

    private static float time(String state, LivingEntity entity, float attackTime, float ageInTicks, BedrockAnimation animation) {
        float partial = ageInTicks - entity.tickCount;
        float raw = switch (state) {
            case BedrockStates.DEATH -> Mth.clamp((entity.deathTime + partial) / DEATH_TICKS, 0.0F, 1.0F) * animation.length();
            case BedrockStates.HURT -> entity.hurtDuration > 0 ? (1.0F - (entity.hurtTime - partial) / entity.hurtDuration) * animation.length() : 0.0F;
            case BedrockStates.ATTACK -> attackTime * animation.length();
            default -> ageInTicks / 20.0F;
        };
        if (animation.length() <= 0.0F) { return 0.0F; }
        if (animation.loop() == BedrockAnimation.Loop.LOOP) { return raw - animation.length() * (float) Math.floor(raw / animation.length()); }
        return Mth.clamp(raw, 0.0F, animation.length());
    }
}
