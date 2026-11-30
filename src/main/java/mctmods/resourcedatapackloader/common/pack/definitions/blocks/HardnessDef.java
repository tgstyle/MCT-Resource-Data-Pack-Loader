package mctmods.resourcedatapackloader.common.pack.definitions.blocks;

import mctmods.resourcedatapackloader.common.cards.CardPlace;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.util.dimension.PlaceScope;
import mctmods.resourcedatapackloader.common.util.dimension.WorldWhere;
import mctmods.resourcedatapackloader.common.util.entity.Standing;
import mctmods.resourcedatapackloader.common.worldgen.feature.shape.ContentField;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;

public record HardnessDef(ResourceLocation key, List<BlockMatchDef> blocks, List<BlockMatchDef> except, float leastMining, float mostMining, float leastBlast, float mostBlast, int buckets, int minHeight, int maxHeight, List<String> requires, ContentField field,
                          boolean keeps, boolean adventure, List<String> tools, List<String> teams, List<String> players, List<String> entities, String advancement, String becomesOn, String becomes,
                          Standing standing, PlaceScope scope, boolean dimensionsAreBlacklist, boolean unbreakable) {
    public boolean open() { return advancement.isEmpty() && !standing.any(); }

    public boolean swaps() { return !becomesOn.isEmpty() && !becomes.isEmpty(); }

    public boolean rolls() { return buckets > 1 && (leastMining != mostMining || leastBlast != mostBlast); }

    public boolean outside(@Nullable Level level, @Nullable BlockPos pos) {
        if (!dimensionsAreBlacklist || scope.dimensions.isEmpty()) { return !scope.met(level, pos); }
        if (level == null) { return false; }
        if (CardPlace.inAny(scope.dimensions, level)) { return true; }
        if (scope.environments.isEmpty()) { return false; }
        if (pos != null) { return WorldWhere.outsideEnvironments(level, pos, scope.environments); }
        return Collections.disjoint(scope.environments, ContentEnvironments.active(level.dimension().location()));
    }

    public float mining(int bucket) { return at(leastMining, mostMining, bucket); }

    public float blast(int bucket) { return at(leastBlast, mostBlast, bucket); }

    private float at(float least, float most, int bucket) {
        if (buckets <= 1 || least == most) { return most; }
        float along = Mth.clamp(bucket, 0, buckets - 1) / (float) (buckets - 1);
        return most - along * (most - least);
    }
}
