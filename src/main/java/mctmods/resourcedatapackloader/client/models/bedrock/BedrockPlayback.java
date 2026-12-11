package mctmods.resourcedatapackloader.client.models.bedrock;

import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockAnimation;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockChannel;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockStates;
import mctmods.resourcedatapackloader.common.pack.definitions.bedrock.BedrockTracks;
import mctmods.resourcedatapackloader.common.pack.io.bedrock.Molang;

import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT) final class BedrockPlayback implements Molang.Context {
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

    @Nullable static String pick(EntityLivingBase entity, float swingProgress, float limbSwingAmount, Set<String> mapped) {
        if (entity.deathTime > 0 && mapped.contains(BedrockStates.DEATH)) { return BedrockStates.DEATH; }
        if (entity.hurtTime > 0 && mapped.contains(BedrockStates.HURT)) { return BedrockStates.HURT; }
        if (swingProgress > 0.0F && mapped.contains(BedrockStates.ATTACK)) { return BedrockStates.ATTACK; }
        if (limbSwingAmount > WALKING && mapped.contains(BedrockStates.WALK)) { return BedrockStates.WALK; }
        return mapped.contains(BedrockStates.IDLE) ? BedrockStates.IDLE : null;
    }

    void apply(BedrockModel model, Entity entity, float limbSwingAmount, float ageInTicks, float headYaw, float headPitch) {
        for (BedrockBone3d bone : model.bones()) { bone.reset(); }
        if (!(entity instanceof EntityLivingBase)) { return; }
        EntityLivingBase living = (EntityLivingBase) entity;
        String state = pick(living, model.swingProgress, limbSwingAmount, model.states().keySet());
        if (state == null) { return; }
        BedrockAnimation animation = model.states().get(state);
        lifeTime = ageInTicks / 20.0F;
        groundSpeed = Math.hypot(entity.posX - entity.prevPosX, entity.posZ - entity.prevPosZ) * 20.0;
        headX = headPitch;
        headY = headYaw;
        animTime = time(state, living, model.swingProgress, ageInTicks, animation);
        for (Map.Entry<String, BedrockTracks> entry : animation.bones.entrySet()) {
            BedrockBone3d bone = model.bone(entry.getKey());
            if (bone != null) { pose(bone, entry.getValue()); }
        }
    }

    private void pose(BedrockBone3d bone, BedrockTracks tracks) {
        if (tracks.rotation != null) {
            tracks.rotation.sample((float) animTime, this, sampled);
            bone.addRotation(BedrockAxes.rotation(sampled));
        }
        if (tracks.position != null) {
            tracks.position.sample((float) animTime, this, sampled);
            bone.addPosition(BedrockAxes.position(sampled));
        }
        if (tracks.scale != null) {
            tracks.scale.sample((float) animTime, this, sampled);
            bone.scaleBy(sampled);
        }
    }

    private static float time(String state, EntityLivingBase entity, float swingProgress, float ageInTicks, BedrockAnimation animation) {
        float partial = ageInTicks - entity.ticksExisted;
        float raw;
        switch (state) {
            case BedrockStates.DEATH:
                raw = MathHelper.clamp((entity.deathTime + partial) / DEATH_TICKS, 0.0F, 1.0F) * animation.length;
                break;
            case BedrockStates.HURT:
                raw = entity.maxHurtTime > 0 ? (1.0F - (entity.hurtTime - partial) / entity.maxHurtTime) * animation.length : 0.0F;
                break;
            case BedrockStates.ATTACK:
                raw = swingProgress * animation.length;
                break;
            default:
                raw = ageInTicks / 20.0F;
        }
        if (animation.length <= 0.0F) { return 0.0F; }
        if (animation.loop == BedrockAnimation.Loop.LOOP) { return raw - animation.length * (float) Math.floor(raw / animation.length); }
        return MathHelper.clamp(raw, 0.0F, animation.length);
    }
}
