package mctmods.resourcedatapackloader.common.worldgen.structure.city.piece;

import net.neoforged.neoforge.common.world.PieceBeardifierModifier;

public interface CityBeardifier extends PieceBeardifierModifier {
    int groundLevelDelta();

    @SuppressWarnings("removal") @Override default int getGroundLevelDelta() { return groundLevelDelta(); }
}
