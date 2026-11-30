package mctmods.resourcedatapackloader.common.worldgen.structure.city.plot;

import mctmods.resourcedatapackloader.common.pack.definitions.villages.VillageDef;
import mctmods.resourcedatapackloader.common.respawn.RespawnInstance;
import mctmods.resourcedatapackloader.common.respawn.RespawnRecorder;
import mctmods.resourcedatapackloader.common.util.loot.StructureLoot;
import mctmods.resourcedatapackloader.common.villages.ContentVillages;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCity;
import mctmods.resourcedatapackloader.common.worldgen.structure.city.ContentCityBlocks;
import mctmods.resourcedatapackloader.core.util.LineCompat;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.FrontAndTop;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.JigsawBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

public final class ContentPlotPoolElement extends SinglePoolElement {
    public static final MapCodec<ContentPlotPoolElement> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(templateCodec(), processorsCodec(), projectionCodec(), overrideLiquidSettingsCodec(), Codec.STRING.fieldOf("plot").forGetter(held -> held.plot)).apply(instance, (template, processors, projection, liquids, plot) -> new ContentPlotPoolElement(template, processors, projection, liquids.orElse(null), plot)));
    public static final StructurePoolElementType<ContentPlotPoolElement> TYPE = () -> CODEC;
    public static final String ENTRANCE = "minecraft:building_entrance";
    private final String plot;

    private ContentPlotPoolElement(Either<Identifier, StructureTemplate> template, Holder<StructureProcessorList> processors, StructureTemplatePool.Projection projection, @Nullable LiquidSettings liquids, String plot) {
        super(template, processors, projection, Optional.ofNullable(liquids));
        this.plot = plot;
    }

    public static ContentPlotPoolElement of(VillageDef def) {
        StructureProcessorList processors = new StructureProcessorList(List.of());
        return new ContentPlotPoolElement(Either.left(Identifier.tryParse(def.structure())), Holder.direct(processors), StructureTemplatePool.Projection.RIGID, null, def.key().toString());
    }

    @Override @Nonnull public List<StructureTemplate.JigsawBlockInfo> getShuffledJigsawBlocks(@Nonnull StructureTemplateManager manager, @Nonnull BlockPos pos, @Nonnull Rotation rotation, @Nonnull RandomSource random) {
        List<StructureTemplate.JigsawBlockInfo> found = new ArrayList<>(super.getShuffledJigsawBlocks(manager, pos, rotation, random));
        Vec3i size = manager.getOrCreate(template.left().orElseThrow()).getSize();
        BlockPos at = pos.offset(StructureTemplate.calculateRelativePosition(new StructurePlaceSettings().setRotation(rotation), new BlockPos(size.getX() / 2, 0, 0)));
        CompoundTag tag = new CompoundTag();
        tag.putString("name", ENTRANCE);
        tag.putString("target", ENTRANCE);
        tag.putString("pool", "minecraft:empty");
        tag.putString("joint", "aligned");
        tag.putString("final_state", "minecraft:air");
        found.addFirst(LineCompat.jigsaw(new StructureTemplate.StructureBlockInfo(at, Blocks.JIGSAW.defaultBlockState().setValue(JigsawBlock.ORIENTATION, FrontAndTop.fromFrontAndTop(rotation.rotate(Direction.NORTH), Direction.UP)), tag)));
        return found;
    }

    @Override public boolean place(@Nonnull StructureTemplateManager manager, @Nonnull WorldGenLevel level, @Nonnull StructureManager structures, @Nonnull ChunkGenerator generator, @Nonnull BlockPos offset, @Nonnull BlockPos pos, @Nonnull Rotation rotation, @Nonnull BoundingBox box, @Nonnull RandomSource random, @Nonnull LiquidSettings liquids, boolean keepJigsaws) {
        if (!super.place(manager, level, structures, generator, offset, pos, rotation, box, random, liquids, keepJigsaws)) { return false; }
        VillageDef def = ContentVillages.byKey(plot);
        if (def == null) { return true; }
        StructurePlaceSettings settings = new StructurePlaceSettings().setRotation(rotation);
        BoundingBox held = getBoundingBox(manager, offset, rotation);
        ContentCity.placed(level, def, held, box);
        Identifier table = def.lootTable().isEmpty() ? null : Identifier.tryParse(def.lootTable());
        if (table != null) {
            for (BlockPos spot : level.getChunk(box.minX() >> 4, box.minZ() >> 4).getBlockEntitiesPos()) {
                if (!held.isInside(spot) || !box.isInside(spot)) { continue; }
                BlockEntity entity = level.getBlockEntity(spot);
                StructureLoot.stock(entity, table, level.getSeed() ^ spot.asLong());
            }
        }
        RespawnRecorder.record(level.getLevel(), def.respawn(), new RespawnInstance(RespawnInstance.PLOT, def.key().toString(), template.left().orElseThrow().toString(), offset, rotation, Mirror.NONE, def.integrity(), level.getSeed(), held), box, level);
        ContentCity.residents(level, def, box, index -> offset.offset(StructureTemplate.calculateRelativePosition(settings, new BlockPos(def.villagerX() + index, def.villagerY(), def.villagerZ()))));
        ContentPlotSign.stand(level, def, box, offset, settings);
        return true;
    }

    @Override @Nonnull protected StructurePlaceSettings getSettings(@Nonnull Rotation rotation, @Nonnull BoundingBox box, @Nonnull LiquidSettings liquids, boolean offset) {
        StructurePlaceSettings settings = super.getSettings(rotation, box, liquids, offset);
        VillageDef def = ContentVillages.byKey(plot);
        if (def != null) { settings.addProcessor(new ContentCityBlocks(def.integrity(), false)); }
        return settings;
    }

    @Override @Nonnull public StructurePoolElementType<?> getType() { return TYPE; }
}
