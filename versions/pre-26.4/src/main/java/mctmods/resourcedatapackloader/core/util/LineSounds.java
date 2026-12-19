package mctmods.resourcedatapackloader.core.util;

import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public final class LineSounds {
    public record Sounds(SoundType type) {}

    public static final Sounds NONE = new Sounds(SoundType.EMPTY);
    public static final Sounds STONE = new Sounds(SoundType.STONE);
    public static final Sounds WOOD = new Sounds(SoundType.WOOD);
    public static final Sounds GRASS = new Sounds(SoundType.GRASS);
    private static final Map<String, Sounds> NAMED = Map.ofEntries(Map.entry("wood", WOOD), Map.entry("ground", new Sounds(SoundType.GRAVEL)), Map.entry("plant", GRASS), Map.entry("stone", STONE), Map.entry("metal", new Sounds(SoundType.METAL)), Map.entry("glass", new Sounds(SoundType.GLASS)), Map.entry("cloth", new Sounds(SoundType.WOOL)), Map.entry("sand", new Sounds(SoundType.SAND)), Map.entry("snow", new Sounds(SoundType.SNOW)), Map.entry("ladder", new Sounds(SoundType.LADDER)), Map.entry("anvil", new Sounds(SoundType.ANVIL)), Map.entry("slime", new Sounds(SoundType.SLIME_BLOCK)));

    private LineSounds() {}

    @Nullable public static Sounds named(String name) { return NAMED.get(name); }

    public static String nameOf(Sounds sounds) {
        for (Map.Entry<String, Sounds> entry : NAMED.entrySet()) {
            if (entry.getValue().equals(sounds)) { return entry.getKey(); }
        }
        return "";
    }

    @SuppressWarnings("deprecation") public static Sounds of(BlockState state) { return new Sounds(state.getSoundType()); }

    public static Sounds of(Block block) { return new Sounds(block.soundType); }

    public static void set(Block block, Sounds sounds) { block.soundType = sounds.type(); }

    public static BlockBehaviour.Properties apply(BlockBehaviour.Properties properties, Sounds sounds) { return properties.sound(sounds.type()); }

    public static BlockSetType setType(String name, BlockSetType base, Sounds sounds) { return new BlockSetType(name, base.canOpenByHand(), base.canOpenByWindCharge(), base.canButtonBeActivatedByArrows(), base.pressurePlateSensitivity(), sounds.type(), base.doorClose(), base.doorOpen(), base.trapdoorClose(), base.trapdoorOpen(), base.pressurePlateClickOff(), base.pressurePlateClickOn(), base.buttonClickOff(), base.buttonClickOn()); }

    public static Optional<SoundEvent> breakSound(BlockState state, LevelReader level, BlockPos pos, @Nullable Entity entity) { return Optional.of(state.getSoundType(level, pos, entity).getBreakSound()); }

    public static void playPlace(Level level, BlockPos pos, BlockState state, @Nullable Entity entity) {
        SoundType sound = state.getSoundType(level, pos, entity);
        level.playSound(null, pos, sound.getPlaceSound(), SoundSource.BLOCKS, (sound.getVolume() + 1.0F) / 2.0F, sound.getPitch() * 0.8F);
    }
}
