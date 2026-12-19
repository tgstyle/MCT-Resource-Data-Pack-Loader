package mctmods.resourcedatapackloader.common.worldgen.structure.city.plot;

import com.mojang.datafixers.util.Either;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

abstract class LineSinglePoolElement extends SinglePoolElement {
    protected LineSinglePoolElement(Either<Identifier, StructureTemplate> template, Holder<StructureProcessorList> processors, StructureTemplatePool.Projection projection, @Nullable LiquidSettings liquids) { super(template, processors, projection, Optional.ofNullable(liquids), Optional.empty()); }

    protected static StructureTemplate templateOf(StructureTemplateManager manager, Identifier id) { return manager.getOrEmpty(id); }
}
