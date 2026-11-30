package mctmods.resourcedatapackloader.common.entities.ai;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;

public final class PathReach {
    private static final float CLOSE = 4.0F;

    private PathReach() {}

    public static boolean reaches(Mob mob, Entity aim) {
        Path path = mob.getNavigation().createPath(aim, 0);
        if (path == null) { return false; }
        Node end = path.getEndNode();
        return end != null && end.distanceToSqr(new Node(Mth.floor(aim.getX()), Mth.floor(aim.getY()), Mth.floor(aim.getZ()))) <= CLOSE;
    }
}
