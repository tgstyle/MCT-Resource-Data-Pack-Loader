package mctmods.resourcedatapackloader.common.util.worldgen;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.material.rule.BlockRule;
import net.minecraft.world.level.levelgen.material.rule.ConditionRule;
import net.minecraft.world.level.levelgen.material.rule.MaterialRule;
import net.minecraft.world.level.levelgen.material.rule.SequenceRule;

public final class LineWorldStone {
    private static final Map<Holder<MaterialRule>, BlockState> FOUND = new ConcurrentHashMap<>();

    private LineWorldStone() {}

    public static BlockState of(NoiseBasedChunkGenerator noise) { return FOUND.computeIfAbsent(noise.generatorSettings().value().materialRule(), rule -> trailing(rule.value())); }

    private static BlockState trailing(MaterialRule rule) {
        return switch (rule) {
            case BlockRule block -> block.resultState();
            case SequenceRule sequence -> sequence.sequence().isEmpty() ? Blocks.STONE.defaultBlockState() : trailing(sequence.sequence().getLast());
            case ConditionRule condition -> trailing(condition.thenRun());
            case MaterialRule.HolderHolder held -> trailing(held.holder().value());
            default -> Blocks.STONE.defaultBlockState();
        };
    }
}
