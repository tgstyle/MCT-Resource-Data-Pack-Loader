package mctmods.resourcedatapackloader.client.renderer.sky;

import mctmods.resourcedatapackloader.client.util.ClientCompat;
import mctmods.resourcedatapackloader.common.dimension.ContentEnvironments;
import mctmods.resourcedatapackloader.common.pack.definitions.sky.SkyLookDef;
import mctmods.resourcedatapackloader.common.pack.definitions.worlds.DimensionDef;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.ColorResolver;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSpecialEffects;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

public final class ContentSeasonTint {
    private static final int WHITE = 0xFFFFFF;
    private static final int GRASS = 0;
    private static final int FOLIAGE = 1;
    private static final int BIRCH_TINT = 2;
    private static final int MODE = 3;
    private static final int[] NONE = {WHITE, WHITE, WHITE, SkyLookDef.MULTIPLY};
    private static final Map<Identifier, Map<Biome, int[]>> CACHE = new ConcurrentHashMap<>();
    private static final ColorResolver EVERGREEN = (biome, _, _) -> blend(FoliageColor.FOLIAGE_EVERGREEN, tints(biome), FOLIAGE);
    private static final ColorResolver BIRCH = (biome, _, _) -> blend(FoliageColor.FOLIAGE_BIRCH, tints(biome), BIRCH_TINT);
    @Nullable private static volatile Boolean found;
    private static volatile boolean dirty;
    @Nullable private static List<Object> last;

    private ContentSeasonTint() {}

    static boolean wanted() {
        Boolean known = found;
        if (known == null) {
            known = compute();
            found = known;
        }
        return known;
    }

    private static boolean compute() {
        return ContentEnvironments.anyLook(SkyLookDef::tintsPlants);
    }

    public static void changed() { dirty = true; }

    public static int grassBase(Biome biome, int color) { return swamp(biome) ? color : tinted(biome, GRASS, color); }

    public static int grass(Biome biome, int color) { return swamp(biome) ? tinted(biome, GRASS, color) : color; }

    private static boolean swamp(Biome biome) { return biome.getSpecialEffects().grassColorModifier() == BiomeSpecialEffects.GrassColorModifier.SWAMP; }

    public static int foliage(Biome biome, int color) { return tinted(biome, FOLIAGE, color); }

    public static void resolvers(RegisterColorHandlersEvent.ColorResolvers event) {
        if (wanted()) {
            event.register(EVERGREEN);
            event.register(BIRCH);
        }
    }

    public static void sources(RegisterColorHandlersEvent.BlockTintSources event) {
        if (!wanted()) { return; }
        event.register(List.of(source(FoliageColor.FOLIAGE_EVERGREEN, EVERGREEN)), Blocks.SPRUCE_LEAVES);
        event.register(List.of(source(FoliageColor.FOLIAGE_BIRCH, BIRCH)), Blocks.BIRCH_LEAVES);
    }

    private static BlockTintSource source(int constant, ColorResolver resolver) {
        return new BlockTintSource() {
            @Override public int color(@Nonnull BlockState state) { return constant; }

            @Override public int colorInWorld(@Nonnull BlockState state, @Nonnull BlockAndTintGetter level, @Nonnull BlockPos pos) { return ARGB.opaque(level.getBlockTint(pos, resolver)); }
        };
    }

    public static void tick() {
        if (!dirty) { return; }
        dirty = false;
        Minecraft client = Minecraft.getInstance();
        ClientLevel level = client.level;
        if (level == null) { return; }
        CACHE.clear();
        if (!wanted() && !ContentSnowTint.wanted()) { return; }
        Identifier dimension = level.dimension().identifier();
        List<Object> now = new ArrayList<>();
        now.add(dimension);
        now.addAll(ContentEnvironments.tints(dimension));
        List<Object> before = last == null ? List.of(dimension) : last;
        last = now;
        if (!now.equals(before)) { ClientCompat.allChanged(client); }
    }

    public static void forget() {
        CACHE.clear();
        last = null;
        dirty = false;
    }

    private static int tinted(Biome biome, int which, int color) {
        if (!wanted()) { return color; }
        return blend(color, tints(biome), which);
    }

    private static int blend(int color, int[] tints, int which) {
        int tint = tints[which];
        if (tint == SkyLookDef.UNSET || tint == WHITE && tints[MODE] == SkyLookDef.MULTIPLY) { return color; }
        if (tints[MODE] == SkyLookDef.ABSOLUTE) { return color & 0xFF000000 | tint; }
        return tints[MODE] == SkyLookDef.OVERLAY ? overlay(color, tint) : multiply(color, tint);
    }

    private static int overlay(int color, int tint) {
        int red = overlayChannel(ARGB.red(color), ARGB.red(tint));
        int green = overlayChannel(ARGB.green(color), ARGB.green(tint));
        int blue = overlayChannel(ARGB.blue(color), ARGB.blue(tint));
        return color & 0xFF000000 | red << 16 | green << 8 | blue;
    }

    private static int overlayChannel(int base, int tint) { return base < 128 ? 2 * base * tint / 255 : 255 - 2 * (255 - base) * (255 - tint) / 255; }

    private static int multiply(int color, int tint) {
        int red = ARGB.red(color) * ARGB.red(tint) / 255;
        int green = ARGB.green(color) * ARGB.green(tint) / 255;
        int blue = ARGB.blue(color) * ARGB.blue(tint) / 255;
        return color & 0xFF000000 | red << 16 | green << 8 | blue;
    }

    private static int[] tints(Biome biome) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) { return NONE; }
        Identifier dimension = level.dimension().identifier();
        return CACHE.computeIfAbsent(dimension, _ -> new ConcurrentHashMap<>()).computeIfAbsent(biome, key -> look(level, dimension, key));
    }

    private static int[] look(ClientLevel level, Identifier dimension, Biome biome) {
        Holder<Biome> holder = level.registryAccess().lookupOrThrow(Registries.BIOME).wrapAsHolder(biome);
        DimensionDef def = ContentEnvironments.plainLook(dimension, holder);
        SkyLookDef look = def == null ? null : def.look();
        if (look == null) { return NONE; }
        int keep = look.tintMode() == SkyLookDef.MULTIPLY ? WHITE : SkyLookDef.UNSET;
        int foliage = look.foliageTint() == SkyLookDef.UNSET ? keep : look.foliageTint();
        return new int[] {look.grassTint() == SkyLookDef.UNSET ? keep : look.grassTint(), foliage, look.birchTint() == SkyLookDef.UNSET ? foliage : look.birchTint(), look.tintMode()};
    }
}
