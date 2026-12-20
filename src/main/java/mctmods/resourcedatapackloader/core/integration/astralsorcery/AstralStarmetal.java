package mctmods.resourcedatapackloader.core.integration.astralsorcery;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;

public final class AstralStarmetal {
    public static final List<IBlockState> STATES = new ArrayList<>();

    private AstralStarmetal() {
    }

    public static IBlockState set(IBlockState state) {
        STATES.add(state);
        return state;
    }

    @Nullable public static IBlockState state() {
        return STATES.isEmpty() ? null : STATES.get(STATES.size() - 1);
    }
}
