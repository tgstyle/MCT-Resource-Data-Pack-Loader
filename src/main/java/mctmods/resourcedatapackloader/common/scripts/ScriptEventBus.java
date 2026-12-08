package mctmods.resourcedatapackloader.common.scripts;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.BiomeEvent;
import net.minecraftforge.event.terraingen.ChunkGeneratorEvent;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.terraingen.InitNoiseGensEvent;
import net.minecraftforge.event.terraingen.OreGenEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.terraingen.SaplingGrowTreeEvent;
import net.minecraftforge.event.terraingen.WorldTypeEvent;
import net.minecraftforge.fml.common.eventhandler.EventBus;

public enum ScriptEventBus {
    FORGE("forge", MinecraftForge.EVENT_BUS),
    TERRAIN_GEN("terrain_gen", MinecraftForge.TERRAIN_GEN_BUS),
    ORE_GEN("ore_gen", MinecraftForge.ORE_GEN_BUS);

    public static final String ACCEPTED = Arrays.stream(values()).map(bus -> bus.id).collect(Collectors.joining(", "));
    private static final Map<Class<?>, ScriptEventBus> POSTED = new HashMap<>();

    static {
        mark(FORGE, BiomeEvent.GetWaterColor.class, BiomeEvent.GetGrassColor.class, BiomeEvent.GetFoliageColor.class, ChunkGeneratorEvent.InitNoiseField.class,
            ChunkGeneratorEvent.ReplaceBiomeBlocks.class, PopulateChunkEvent.Pre.class, PopulateChunkEvent.Post.class, DecorateBiomeEvent.Pre.class, DecorateBiomeEvent.Post.class);
        mark(TERRAIN_GEN, InitNoiseGensEvent.class, InitMapGenEvent.class, PopulateChunkEvent.Populate.class, DecorateBiomeEvent.Decorate.class, SaplingGrowTreeEvent.class,
            WorldTypeEvent.BiomeSize.class, WorldTypeEvent.InitBiomeGens.class, BiomeEvent.GetVillageBlockID.class, BiomeEvent.CreateDecorator.class);
        mark(ORE_GEN, OreGenEvent.Pre.class, OreGenEvent.Post.class, OreGenEvent.GenerateMinable.class);
    }

    public final String id;
    public final EventBus bus;

    ScriptEventBus(String id, EventBus bus) {
        this.id = id;
        this.bus = bus;
    }

    @Nullable public static ScriptEventBus parse(String id) {
        for (ScriptEventBus candidate : values()) {
            if (candidate.id.equals(id)) { return candidate; }
        }
        return null;
    }

    @Nullable public static ScriptEventBus postedOn(Class<?> event) { return POSTED.get(event); }

    private static void mark(ScriptEventBus bus, Class<?>... events) {
        for (Class<?> event : events) { POSTED.put(event, bus); }
    }
}
