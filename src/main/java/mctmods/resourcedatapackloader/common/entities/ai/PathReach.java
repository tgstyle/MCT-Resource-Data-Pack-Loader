package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.math.MathHelper;

public final class PathReach {
    private static final float CLOSE = 4.0F;

    private PathReach() {}

    public static boolean reaches(EntityLiving mob, Entity aim) {
        Path path = mob.getNavigator().getPathToEntityLiving(aim);
        if (path == null) { return false; }
        PathPoint end = path.getFinalPathPoint();
        return end != null && end.distanceToSquared(new PathPoint(MathHelper.floor(aim.posX), MathHelper.floor(aim.posY), MathHelper.floor(aim.posZ))) <= CLOSE;
    }
}
