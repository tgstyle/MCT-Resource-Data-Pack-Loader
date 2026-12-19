package mctmods.resourcedatapackloader.core.util;

import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public final class LineSounds {
    public record Sounds(Optional<ResourceKey<BlockSoundSet>> key) {}

    public static final Sounds NONE = new Sounds(Optional.empty());
    public static final Sounds STONE = of(BlockSoundSets.STONE);
    public static final Sounds WOOD = of(BlockSoundSets.WOOD);
    public static final Sounds GRASS = of(BlockSoundSets.GRASS);
    private static final Map<String, Sounds> NAMED = Map.ofEntries(Map.entry("wood", WOOD), Map.entry("ground", of(BlockSoundSets.GRAVEL)), Map.entry("plant", GRASS), Map.entry("stone", STONE), Map.entry("metal", of(BlockSoundSets.METAL)), Map.entry("glass", of(BlockSoundSets.GLASS)), Map.entry("cloth", of(BlockSoundSets.WOOL)), Map.entry("sand", of(BlockSoundSets.SAND)), Map.entry("snow", of(BlockSoundSets.SNOW)), Map.entry("ladder", of(BlockSoundSets.LADDER)), Map.entry("anvil", of(BlockSoundSets.ANVIL)), Map.entry("slime", of(BlockSoundSets.SLIME_BLOCK)));

    private LineSounds() {}

    private static Sounds of(ResourceKey<BlockSoundSet> key) { return new Sounds(Optional.of(key)); }

    @Nullable public static Sounds named(String name) { return NAMED.get(name); }

    public static String nameOf(Sounds sounds) {
        for (Map.Entry<String, Sounds> entry : NAMED.entrySet()) {
            if (entry.getValue().equals(sounds)) { return entry.getKey(); }
        }
        return "";
    }

    @SuppressWarnings("deprecation") public static Sounds of(BlockState state) { return new Sounds(state.getSounds()); }

    public static Sounds of(Block block) { return new Sounds(block.blockSoundSet); }

    public static void set(Block block, Sounds sounds) { block.blockSoundSet = sounds.key(); }

    public static BlockBehaviour.Properties apply(BlockBehaviour.Properties properties, Sounds sounds) { return sounds.key().isPresent() ? properties.sound(sounds.key().get()) : properties.noSound(); }

    public static BlockSetType setType(String name, BlockSetType base, Sounds sounds) { return new BlockSetType(base.canOpenByHand(), base.canOpenByWindCharge(), base.canButtonBeActivatedByArrows(), base.pressurePlateSensitivity(), sounds.key().orElse(BlockSoundSets.STONE), base.doorClose(), base.doorOpen(), base.trapdoorClose(), base.trapdoorOpen(), base.pressurePlateClickOff(), base.pressurePlateClickOn(), base.buttonClickOff(), base.buttonClickOn()); }

    public static Optional<SoundEvent> breakSound(BlockState state, LevelReader level, BlockPos pos, @Nullable Entity entity) { return state.getSounds(level, pos, entity).breakSound().map(Holder::value); }

    public static void playPlace(Level level, BlockPos pos, BlockState state, @Nullable Entity entity) {
        BlockSoundSet sound = state.getSounds(level, pos, entity);
        sound.placeSound().ifPresent(place -> level.playSound(null, pos, place.value(), SoundSource.BLOCKS, (sound.volume() + 1.0F) / 2.0F, sound.pitch() * 0.8F));
    }
}
