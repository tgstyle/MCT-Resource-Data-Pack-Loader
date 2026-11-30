package mctmods.resourcedatapackloader.common.worldgen.structure.map;

import mctmods.resourcedatapackloader.common.pack.definitions.worlds.StructureMapDef;
import mctmods.resourcedatapackloader.common.respawn.RespawnRecorder;
import mctmods.resourcedatapackloader.common.scripts.ScriptEventHandlers;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TemplateStructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public final class ContentMapPiece extends TemplateStructurePiece {
    public static final StructurePieceType TYPE = (StructurePieceType.StructureTemplateType) ContentMapPiece::new;
    private static final String ROTATION = "Rot";
    private static final String MAP = "Map";
    private static final String SEED = "Seed";
    private final String map;
    private final long seed;
    private static final String ANNOUNCE = "Announce";
    @Nullable private final ContentMapSite site;
    @Nullable private final BlockPos announce;

    public ContentMapPiece(StructureTemplateManager manager, ResourceLocation template, Rotation rotation, BlockPos corner, ResourceLocation map, long seed, @Nullable ContentMapSite site, @Nullable BlockPos announce) {
        super(TYPE, 0, manager, template, template.toString(), settings(rotation, map.toString(), seed), corner);
        this.map = map.toString();
        this.seed = seed;
        this.site = site;
        this.announce = announce;
    }

    public ContentMapPiece(StructureTemplateManager manager, CompoundTag tag) {
        super(TYPE, tag, manager, held -> settings(Rotation.valueOf(tag.getString(ROTATION)), tag.getString(MAP), tag.getLong(SEED)));
        this.map = tag.getString(MAP);
        this.seed = tag.getLong(SEED);
        this.site = ContentMapSite.read(tag);
        int[] at = tag.getIntArray(ANNOUNCE);
        this.announce = at.length == 3 ? new BlockPos(at[0], at[1], at[2]) : null;
    }

    private static StructurePlaceSettings settings(Rotation rotation, String map, long seed) {
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation).setMirror(Mirror.NONE);
        ResourceLocation key = map.isEmpty() ? null : ResourceLocation.tryParse(map);
        StructureMapDef def = key == null ? null : ContentStructureMaps.def(key);
        if (def != null && def.fills()) { settings.addProcessor(new ContentMapFillProcessor(def, seed)); }
        return settings;
    }

    @Override protected void addAdditionalSaveData(@Nonnull StructurePieceSerializationContext context, @Nonnull CompoundTag tag) {
        super.addAdditionalSaveData(context, tag);
        tag.putString(ROTATION, placeSettings.getRotation().name());
        tag.putString(MAP, map);
        tag.putLong(SEED, seed);
        if (site != null) { site.write(tag); }
        if (announce != null) { tag.putIntArray(ANNOUNCE, new int[] {announce.getX(), announce.getY(), announce.getZ()}); }
    }

    @Override public void postProcess(@Nonnull WorldGenLevel level, @Nonnull StructureManager manager, @Nonnull ChunkGenerator generator, @Nonnull RandomSource random, @Nonnull BoundingBox box, @Nonnull ChunkPos chunk, @Nonnull BlockPos pos) {
        super.postProcess(level, manager, generator, random, box, chunk, pos);
        BoundingBox own = getBoundingBox();
        if (announce != null && box.isInside(own.minX(), own.minY(), own.minZ())) { ScriptEventHandlers.structurePlaced(level.getLevel(), map, announce); }
        if (site == null || !own.intersects(box)) { return; }
        BoundingBox window = new BoundingBox(Math.max(own.minX(), box.minX()), Math.max(own.minY(), box.minY()), Math.max(own.minZ(), box.minZ()), Math.min(own.maxX(), box.maxX()), Math.min(own.maxY(), box.maxY()), Math.min(own.maxZ(), box.maxZ()));
        RespawnRecorder.record(level, RespawnRecorder.resolve(site.kind(), site.key()), site.instance(placeSettings.getRotation()), window);
    }

    @Override protected void handleDataMarker(@Nonnull String name, @Nonnull BlockPos pos, @Nonnull ServerLevelAccessor level, @Nonnull RandomSource random, @Nonnull BoundingBox box) {}
}
