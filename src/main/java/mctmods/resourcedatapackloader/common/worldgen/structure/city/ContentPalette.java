package mctmods.resourcedatapackloader.common.worldgen.structure.city;

import mctmods.resourcedatapackloader.common.blocks.BlockGroup;
import mctmods.resourcedatapackloader.common.blocks.ContentStates;
import mctmods.resourcedatapackloader.common.util.worldgen.WeightedPicks;

import java.util.List;
import java.util.Set;
import java.util.stream.IntStream;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentPalette {
    private final List<BlockState> states;
    private final int[] stepWeights;
    private final List<Integer> indices;
    private final Set<Block> targets;
    private final Set<BlockState> exact;
    private final Set<Block> nearby;
    private final Set<BlockState> nearbyExact;
    private final BlockGroup surface;
    private final boolean wantsNearby;

    public ContentPalette(List<BlockState> states, List<Integer> weights, Set<Block> targets, Set<BlockState> exact, Set<Block> nearby, Set<BlockState> nearbyExact, BlockGroup surface) {
        this.states = List.copyOf(states);
        this.targets = Set.copyOf(targets);
        this.exact = Set.copyOf(exact);
        this.nearby = Set.copyOf(nearby);
        this.nearbyExact = Set.copyOf(nearbyExact);
        this.surface = surface;
        this.wantsNearby = !nearby.isEmpty() || !nearbyExact.isEmpty();
        this.stepWeights = new int[this.states.size()];
        for (int index = 0; index < stepWeights.length; index++) { stepWeights[index] = Math.max(1, weights.get(index)); }
        this.indices = IntStream.range(0, stepWeights.length).boxed().toList();
    }

    public BlockState choose(RandomSource random) {
        if (states.size() < 2) { return states.getFirst(); }
        Integer picked = WeightedPicks.pick(indices, index -> stepWeights[index], random);
        return picked == null ? states.getLast() : states.get(picked);
    }

    public boolean places(BlockState state) { return states.contains(state); }

    public boolean offers(BlockState found) { return states.stream().anyMatch(state -> ContentStates.alike(state, found)); }

    public boolean replaceable(BlockState state) { return targets.contains(state.getBlock()) || exact.contains(state); }

    public boolean wantsNearby() { return wantsNearby; }

    public boolean isNearby(BlockState state) { return nearby.contains(state.getBlock()) || nearbyExact.contains(state); }

    public BlockGroup surface() { return surface; }
}
