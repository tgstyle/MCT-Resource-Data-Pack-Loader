[Contents](../../HOWTO.md#english) · [← Previous](09-control-1.md) · [Next →](10-other-mods.md)

## What each group does

*control*

### Ores

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Setting                          | Type                   | Default         | What it does                                                                                                                                                                                                                                                                         |
| -------------------------------- | ---------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockOres`                      | boolean                | `false`         | `true`: stops every mod and Minecraft generating ore, except the mods named in `oreWhitelist`. Only generation that goes through Forge's ore generation event can be reached, which is Minecraft and most mods but not all. `false`: ore generates as normal, and nothing is blocked |
| `oreWhitelist`                   | list of mod ids        | `["minecraft"]` | The mods still allowed to generate ore while `blockOres` is `true`                                                                                                                                                                                                                   |
| `oreTypes`                       | list of ore types      | none            | Which ore types the blocking applies to, written as Forge names, `COAL`, `IRON`. Empty means every type                                                                                                                                                                              |
| `oreTypesAreBlacklist`           | boolean                | `true`          | `true`: the types in `oreTypes` are the ones blocked. `false`: only those types generate                                                                                                                                                                                             |
| `blockOreDimensions`             | list of ints           | none            | The dimensions ore blocking applies to, empty meaning every one. A dimension outside the scope is not touched at all, so another mod's ores generate there while the overworld stays blocked                                                                                         |
| `blockOreDimensionsAreBlacklist` | boolean                | `false`         | `true`: the dimensions listed are the ones left alone. `false`: only the dimensions listed are affected                                                                                                                                                                              |
| `prospectItems`                  | list of `item=entries` | none            | Items that prospect for `vein` shaped worldgen entries when a sneaking player breaks a block with one in hand. The form is in the paragraph below                                                                                                                                    |
| `prospectItemsAreBlacklist`      | boolean                | `false`         | `true`: each item's list is the entries it does not read. `false`: each item's list is the entries it reads                                                                                                                                                                          |
| `prospectWear`                   | int                    | `2`             | How many times the normal wear a prospecting break costs the tool. `2`, double, is the least allowed, and an item with no durability pays nothing                                                                                                                                    |
| `prospectSlow`                   | int                    | `2`             | How many times longer a sneaking player with a tagged item takes to break a block. `1` is normal speed                                                                                                                                                                               |
| `prospectDrops`                  | boolean                | `false`         | `true`: a block broken in prospecting mode still drops and gives experience. `false`: the sample is spent                                                                                                                                                                            |

**The reading.** A `prospectItems` entry is written `item=entry|entry[,radius in chunks]`, or `item=*[,radius]` for every vein entry, the radius defaulting to 8. A sneaking player breaking a block with such an item in hand is told, for each entry it reads, `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` — one of eight compass points from the broken block to the nearest seeded vein, and never a position; `at this location` when the block already lies within the vein's reach, and `No sign of anything here` when nothing is seeded in the radius. The ore is named by the entry's `prospectAs`, else by its file name. The reading replays the same rolls generation makes, so it is right about land not yet made, and a tagged item says what it prospects for in its tooltip.

### Biomes

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Setting                            | Type                | Default            | What it does                                                                                                                                                                                                                                                                                                                           |
| ---------------------------------- | ------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockBiomes`                      | boolean             | `false`            | `true`: stops every biome generating except those of the mods in `biomeWhitelist`. Blocked biomes are replaced on the finished biome map, the only way to reach oceans, mushroom islands, mesa variants, jungle, hills and shores. Block every one and the overworld becomes a void world by itself. `false`: biomes generate as usual |
| `biomeWhitelist`                   | list of mod ids     | `minecraft`        | The mods whose biomes still generate while `blockBiomes` is `true`. A pack biome uses the pack's namespace                                                                                                                                                                                                                             |
| `biomeNames`                       | list of biome names | none               | Biomes this applies to by name, whoever owns them and whatever the whitelist says. A friendly name such as `Birch Forest`, a full registry name, a bare path such as `mesa`, or a `#` biome dictionary type, in any letter case                                                                                                        |
| `biomeNamesAreBlacklist`           | boolean             | `true`             | `true`: the names in `biomeNames` are blocked. `false`: only those names generate                                                                                                                                                                                                                                                      |
| `blockBiomeDimensions`             | list of ints        | `0`, the overworld | The dimensions biome blocking applies to. Empty means every one                                                                                                                                                                                                                                                                        |
| `blockBiomeDimensionsAreBlacklist` | boolean             | `false`            | `true`: blocking skips the dimensions listed. `false`: it applies only to them                                                                                                                                                                                                                                                         |

`blockBiomes` and `biomeWhitelist` work by mod, and `biomeNames` with `biomeNamesAreBlacklist` by name. Blocked biomes are replaced on the finished biome map, which is the only way to reach oceans, mushroom islands, mesa variants, jungle, hills and shores, those are chosen outside the lists a mod can edit. Block every biome and the overworld becomes a void world by itself. `blockBiomeDimensions` limits all of it to certain dimensions, empty meaning every one, and `blockBiomeDimensionsAreBlacklist` turns that list into an exclusion.

`biomeNames`, `biomeWhitelist` and `flatBedrockBiomes` also take pattern and combined entries beside plain names. This blocks the mesa, every biome whose name ends in `ocean`, and every biome with `ocean` in its name that is either cold or the deep ocean:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Entry                    | Matches                                                                                                                                                   |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | Biomes whose full registry name, such as `minecraft:deep_ocean`, matches the whole pattern. In `biomeWhitelist` the entry tests the biome, not its mod id |
| `{"and": [<entries>]}`   | Biomes that every entry inside matches                                                                                                                    |
| `{"or": [<entries>]}`    | Biomes that at least one entry inside matches                                                                                                             |

An entry inside `and` or `or` is a plain name, in the forms above, or another object. A pattern that is not valid regex is logged with the file, the list and the pattern, and its entry is ignored. A pattern that matches no registered biome is logged too. See the reference page for the whole table.

#### Features and lakes by biome

*what each group does*

**A biome entry can drop world features and add a lake.** The `biomes` object inside `settings` takes an entry per biome, named by its id, a bare path such as `plains`, a friendly name, or a `#` biome type such as `#SANDY`. `remove_features` lists features that stop generating in the biomes the entry names. `lakes` adds a lake of a chosen block in them.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Key               | Type         | Default | What it does                                                                                                                                                                                         |
| ----------------- | ------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | list of ids  | none    | Features whose generation is cancelled in the biomes the entry names. An id that is not in the table below is logged once with the known ids and ignored                                             |
| `lakes`           | object       | none    | Adds a lake of `block` in the biomes the entry names, placed by the vanilla lake generator when the chunk's population finishes. A chunk with a village in it gets none, as with vanilla water lakes |
| `lakes.block`     | block id     | none    | The block the lake is filled with, `minecraft:water`, `minecraft:lava` or any other block. Required                                                                                                  |
| `lakes.chance`    | whole number | `4`     | One chunk in this many gets a lake, like vanilla's `waterLakeChance`. `1` is every chunk. Each lake is one try at a random spot, and a try that finds no room for a lake places nothing              |

| Feature id                    | What stops generating          |
| ----------------------------- | ------------------------------ |
| `minecraft:tree`              | Trees                          |
| `minecraft:flower`            | Flowers                        |
| `minecraft:grass`             | Tall grass and ferns           |
| `minecraft:dead_bush`         | Dead bushes                    |
| `minecraft:mushroom`          | Mushrooms                      |
| `minecraft:big_mushroom`      | Huge mushrooms                 |
| `minecraft:reed`              | Sugar cane                     |
| `minecraft:cactus`            | Cacti                          |
| `minecraft:sand`              | Sand patches                   |
| `minecraft:gravel`            | Gravel patches                 |
| `minecraft:clay`              | Clay patches                   |
| `minecraft:lily_pad`          | Lily pads                      |
| `minecraft:pumpkin`           | Pumpkin patches                |
| `minecraft:desert_well`       | Desert wells                   |
| `minecraft:ice_spike`         | Ice spikes                     |
| `minecraft:fossil`            | Fossils                        |
| `minecraft:forest_rock`       | Mossy boulders                 |
| `minecraft:lake_water`        | Water lakes                    |
| `minecraft:lake_lava`         | Lava lakes                     |
| `minecraft:dungeon`           | Dungeons                       |
| `minecraft:animals`           | Animals spawned with the chunk |
| `minecraft:freeze`            | Surface ice and snow layers    |
| `minecraft:nether_fire`       | Nether fire                    |
| `minecraft:nether_glowstone`  | Nether glowstone clusters      |
| `minecraft:nether_lava`       | Nether lava                    |
| `minecraft:nether_lava_small` | Small nether lava pockets      |
| `minecraft:nether_magma`      | Nether magma                   |

A feature is judged by the biome at one point of the chunk being populated, so a chunk on a biome border follows that one biome as a whole. `minecraft:lake_water` and `minecraft:lake_lava` stop the lakes the world generator makes by itself and leave the ones `lakes` adds.

### Generators

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Setting                                | Type                                | Default            | What it does                                                                                                                                                                                                                                                                |
| -------------------------------------- | ----------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                             | `false`            | `true`: stops other mods generating through their own world generators, which is how mods add what Forge's events never see: slime islands, cave crystals and the like. This mod's own pack generation is never blocked. `false`: other mods' world generators run as usual |
| `generatorWhitelist`                   | list of mod ids                     | `minecraft`        | The mods still allowed to run their own generators                                                                                                                                                                                                                          |
| `blockedGenerators`                    | list of mod ids or class-name parts | none               | Individual generators blocked outright, whatever the whitelist says                                                                                                                                                                                                         |
| `blockGeneratorDimensions`             | list of ints                        | `0`, the overworld | The dimensions this applies to. Empty means every one                                                                                                                                                                                                                       |
| `blockGeneratorDimensionsAreBlacklist` | boolean                             | `false`            | `true`: blocking skips the dimensions listed. `false`: it applies only to them                                                                                                                                                                                              |
| `generatorTypes`                       | list of types                       | none               | Blocks by what a generator makes instead of by who owns it: `ores`, `structures`, `flora`, `lakes`, `terrain`, or `unknown` for the ones nothing matched                                                                                                                    |
| `generatorTypesAreBlacklist`           | boolean                             | `true`             | `true`: the types in `generatorTypes` are the ones blocked. `false`: only those types generate                                                                                                                                                                              |
| `generatorTypeMap`                     | list of `pattern=type`              | none               | Types for generators the class name does not describe, the pattern being a mod id or part of a generator class name. Mapped entries are checked before the built-in words, so they also correct one the words read the wrong way                                            |
| `logBlockedGenerators`                 | boolean                             | `true`             | `true`: logs each generator with the type it was given the first time it is blocked. `/rdplserver generators` shows the running totals by mod and type. `false`: nothing is logged                                                                                          |

`blockWorldGenerators` stops other mods generating through their own world generators, which is how mods add what Forge's events never see, slime islands, cave crystals and the like. `generatorWhitelist` keeps named mods, `blockedGenerators` names individual ones, and this mod's own pack generation is never blocked. `blockGeneratorDimensions` limits it to certain dimensions, with `blockGeneratorDimensionsAreBlacklist` to invert the list.

`generatorTypes` blocks by what a generator makes instead of by which mod owns it: `ores`, `structures`, `flora`, `lakes`, `terrain`, or `unknown` for the ones nothing matched. `generatorTypesAreBlacklist` decides the direction: `true`, the listed types are blocked; `false`, only the listed types generate. A type blocks whatever the whitelist says, the same way `oreTypes` does, so you can stop every mod adding ore while leaving its dungeons and trees alone.

The type comes from the generator's class name, matched against a built in list of words per type. That reads most mods correctly, `NetherOreGenerator` is ores, `SlimeIslandGenerator` is structures, but a generator named after nothing in particular, such as ProjectRed's `SimpleGenHandler` or Draconic Evolution's `DEWorldGenHandler`, comes out as `unknown`. `generatorTypeMap` fixes those by hand, one `pattern=type` per line, where the pattern is a mod id or part of a generator class name:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Mapped entries are checked before the built in words, so they also correct a generator the words read the wrong way. Set `logBlockedGenerators` to `true` and each generator is logged with the type it was given the first time it is blocked, and `/rdplserver generators` shows the running totals by mod and type.

### Replacements

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Setting                                  | Type                  | Default | What it does                                                                                                                                                                     |
| ---------------------------------------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | list of `block=block` | none    | Blocks swapped out of chunks that already exist, with an optional meta on either side. Each chunk is done once as it loads and marked in its own data, so it is never done twice |
| `blockReplacementDimensions`             | list of ints          | none    | The dimensions this applies to. Empty means every one                                                                                                                            |
| `blockReplacementDimensionsAreBlacklist` | boolean               | `false` | `true`: replacement skips the dimensions listed. `false`: it applies only to them                                                                                                |
| `blockReplacementMinHeight`              | int                   | `0`     | The lowest y it looks at                                                                                                                                                         |
| `blockReplacementMaxHeight`              | int                   | `255`   | The highest y it looks at                                                                                                                                                        |
| `blockReplacementKey`                    | string                | `0000`  | Change it and every chunk goes through replacement again                                                                                                                         |

`blockReplacements` swaps blocks out of chunks that already exist, one `block=block` per line, with an optional meta on either side:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Each chunk is done once, as it loads from disk, and marked in the chunk's own data so it is never done twice. A chunk being generated for the first time is cleaned the next time it loads rather than straight away, because neighboring chunks are still writing into it while it generates. A chunk on the edge of explored land is cleaned but not marked, so it is cleaned again once the land around it exists. `blockReplacementDimensions` and `blockReplacementDimensionsAreBlacklist` choose where, `blockReplacementMinHeight` and `blockReplacementMaxHeight` choose the band of the world to look at, and `blockReplacementKey` is a string you change to make every chunk go through it again. It runs whether or not `retrogen` is `true`, since a world that needs cleaning up is usually one you do not want new veins added to. It only swaps blocks: something a mod generated as a structure cannot be taken back out this way, because the terrain it replaced was never recorded.

### Villages

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Setting                     | Type                           | Default | What it does                                                                                                                                                                                                                                                                                                               |
| --------------------------- | ------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | list of `original=replacement` | none    | The blocks village pieces are built from, applied after every other mod has had its say. A pair may carry a chance and a condition, and is then a rule; the fields are in the table below                                                                                                                                  |
| `villagePieces`             | list of piece names            | none    | Vanilla village pieces named one per line: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. A pack plot is named by its own template, and so are pieces other mods add                                                                                                       |
| `villagePiecesAreBlacklist` | boolean                        | `true`  | `true`: the pieces listed are blocked. `false`: only those pieces generate, and a whitelist only ever removes vanilla's own pieces                                                                                                                                                                                         |
| `villagePlotsLeast`         | int                            | `0`     | The fewest built plots a village settles for, counting houses, farms and pack plots but never roads, torches or the well. A village that lays out smaller is regrown a few times and the largest layout wins. `0` keeps vanilla                                                                                            |
| `villagePlotsBackRow`       | boolean                        | `true`  | `true`: once the village has grown, a second pass seats a plot directly behind every plot that fronts a street, turned to face it, with the same roll and the same room test, so the inside of a block between two streets is built rather than left bare. `false`: the inside of a block between two streets is left bare |
| `villagePlotsMost`          | int                            | `0`     | The most it may have; at the maximum it stops growing outright, no more buildings and no more roads. `0` keeps vanilla                                                                                                                                                                                                     |
| `villageTieStreets`         | boolean                        | `true`  | `true`: a district that cannot grow its streets to the standing village gets a straight tie street laid to the nearest street it lines up with. `false`: such a district is taken back down                                                                                                                                |
| `villageCitySpacing`        | int, 0 to 256                  | `0`     | `1`, with `terrainAdaptation` `true`, makes every district of the world a town, the continuous city. On 1.12.2 only `1` changes anything: `0` and every other number keep villages seeded by `structureSpacing`                                                                                                            |
| `villageBlockSizes`         | list of `size=weight`          | none    | How deep the blocks between a city's parallel streets are, rolled once per district from its plaza position. Empty sizes every block to the largest plot the pack ships                                                                                                                                                    |
| `villageLayout`             | string                         | empty   | Names a [city layout map](07-generating-the-world.md#city-layout-maps), or a weighted list of them, that lays the village out from a drawn street plan instead of growing it                                                                                                                                               |

Villages use the same `structure=value` lists as every other structure, under the name `villages`, so `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` and `structureBiomesAreBlacklist` all reach them. A `structureBiomes` list that is not a blacklist also adds any named biome the structure's own list never held, so villages can be sent into the mountains, name them by registry name for that, since only registry names can add. Their spacing has a floor of 9, because vanilla subtracts 8 from it. `villagePieces` belongs to the same group, so one switch covers everything about where villages go and what they are built from, while the `villages` group covers only the plots a pack adds.

`villageBlocks` replaces the blocks a village is built from, as `original=replacement` pairs: `minecraft:cobblestone=mypack:ruby_brick`. It is applied after every other mod has had its say, so a pack always wins, even against mods that swap village materials per biome. Both sides accept a plain block name or a name with states. Roads are named separately by `villagePathBlock` and its siblings.

A pair may carry a chance and a condition after it, written as fields separated by commas, and then it is a rule rather than a plain swap. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` weathers a fifth of the cobble a village lays; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` changes the floor only where a house stands on sand. The fields after the pair may be given in any order, and an entry naming a field it cannot read is refused whole rather than half applied.

| Field    | Value         | Default | What it does                                                    |
| -------- | ------------- | ------- | --------------------------------------------------------------- |
| chance   | int, 1 to 100 | `100`   | How often the rule takes, out of a hundred                      |
| `at=`    | block name    | none    | Only where this block already stands in the spot being built on |
| `under=` | block name    | none    | Only where this block lies directly beneath the spot            |

A plain pair is answered where a piece asks the game what it should build from, so it changes every wall of that block at once. A rule is weighed where the block is actually laid, one spot at a time, which is what lets a chance and a condition mean anything, and it sees the block as it is about to be placed, after any plain pair has had its say. Which spots a chance falls on is worked out from the world seed and the spot itself, so the same world always weathers the same blocks, however many times it is generated.

Roads are never ruled, so the grades, bridges and junction designs still read the road they laid. A template plot lays its own `.nbt` file rather than building the game's way, so rules do not reach inside one; its blocks are the file's own. Plain pairs and rules both work whether or not `terrainAdaptation` is `true`.

`villagePieces` names vanilla village pieces, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` and `field2`, and `villagePiecesAreBlacklist` decides the direction, so you can drop vanilla's wheat fields and leave the houses, or list the only pieces you want. A pack plot is named by its own template: either the full name, `mypack:big_house`, or just `big_house`, or the plot's own name if you prefer. So a pack can ship ten plots and a world template can drop one of them without touching the other nine. So are pieces other mods add, Tektopia's houses or Recurrent Complex's plots among them: a whitelist only ever removes vanilla's own pieces, so listing the vanilla ones you want will not quietly delete somebody else's. To drop a modded piece, use a blacklist and name it, `tekhouse2` and the like.

`villagePlotsLeast` and `villagePlotsMost` bound how many plots a village is built with, counting houses, farms and pack plots, never roads, torches or the well. A village that lays out under the minimum is regrown at a larger size, a few tries, and the largest layout wins, so cramped terrain can still fall short of the ask. At the maximum the village stops growing outright: no more buildings and no more roads. `0` on either end keeps vanilla behavior there.

`villageTieStreets`, `true` unless set, lays a tie street for a district that cannot grow its streets to the standing village: a straight street of full width from one of the district's street ends to the nearest standing street it lines up with, when that line is longer than a road is wide, no longer than 112 rows, free of every piece, not beside a parallel street, not through a tunnel, and level enough to walk. Without it such a district is taken back down, which is what keeps a city on broken ground to its plaza and four streets; with it the district joins and grows on. A city on flat ground rarely needs it, and it is `true` by default so a pack that asks for a large city gets one; set it to `false` to keep a city on broken ground small.

`villageBlockSizes` sets how deep the blocks between a city's parallel streets are, as weighted `size=weight` entries: `32=3` and `64=1` lay three districts in four with 32 deep blocks and the rest with 64. Each district rolls its size once from its plaza position, so the same world always gets the same mix. Its streets branch side streets along their length at every two blocks plus a road width, so a 16 district is a fine grid and a 64 district a coarse one, and two parallel streets keep that many blocks plus the neighboring district's between them, so a 32 district beside a 64 district leaves 96 between them. Only plots that fit the depth are built along a district's streets, and among those that fit, a plot's chance is its weight times its width, so deep blocks favor the buildings that fill them and a 64 wide plot never fronts a 32 deep block. Street length and plaza spacing still follow the largest plot the pack ships, which is what lets every district reach the city. Empty sizes every block to that largest plot and branches streets only at their ends, as before.

`villageLayout` names a [city layout map](07-generating-the-world.md#city-layout-maps) that lays the village out from a drawn street plan instead of growing it; empty grows as usual. A weighted list such as `mypack:downtown=3,mypack:harbor` picks one map per village, an entry without a weight weighing 1, rolled from the village's position and the world seed so the same world always gets the same map in the same place.

#### Village roads

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Everything below only does anything while `terrainAdaptation` is `true`. Every one of them is empty or zero by default, which leaves vanilla's roads exactly as they were.

**Mixing blocks.** Some block settings take a mix instead of one block: blocks separated by commas, each followed by a space and a weight, as in `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. A block with no weight counts once. Each block placed rolls the mix from the world seed and its spot, so the same world always builds the same pattern. The settings that take a mix are `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` and `villageSewerMossBlock`. Every other block setting uses the first block of a mix throughout.

| Setting                      | Type                     | Default             | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------- | ------------------------ | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | block                    | empty               | The road surface. Empty keeps the block the biome would use, sandstone over sand, hardened clay over mesa, grass path over earth                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathVergeBlock`      | block                    | empty               | The block the ground beside a road and under a plot is filled with where the village has to make land. Empty follows the terrain, laying the biome's own filler with grass on top where it would be dirt                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathVergeWaterBlock` | block                    | `minecraft:planks`  | What that fill becomes where it stands over water, so a verge carried out onto a lake is not a column of dirt. It dresses a stone doorstep left over water too                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathCenterBlock`     | block                    | empty               | A center line down the middle of the road. Empty draws none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathCenterDash`      | number                   | `0`                 | Dashes that line: N blocks of line, then one of road. Anchored to world coordinates, so the dashes of one road piece continue into the next. `0` keeps it solid                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLineBlock`       | block                    | empty               | Edge lines between road and sidewalk. Empty draws none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathSidewalkBlock`   | block                    | empty               | Sidewalks, laid level with the road outside the edge lines. Empty lays none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathSidewalkWidth`   | number                   | `2`                 | How wide each sidewalk is, once `villagePathSidewalkBlock` is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathExtraWidth`      | number                   | `0`                 | Extra blocks of road on each side beyond vanilla's 3. Widens the road pieces themselves, so houses stand back from a wide street                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathMinimumWidth`    | number                   | `0`                 | The narrowest road worth laying. A segment that cannot fit its full dress drops to a bare 3 wide alley; below this width it is not laid at all and the village lays out around it. `0` never refuses                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathAlleyBlock`      | block                    | empty               | The surface of an alley, a road too narrow to carry lines and sidewalks. An alley runs between the sidewalks of the streets it meets and carries none of its own, and no crossing is painted where it meets a street. Empty lays alleys with the road block                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathAlleyChance`     | number                   | `0`                 | The percent chance a road is laid as an alley instead of widening to a full street. `0` lays an alley only where a full street will not fit, which in practice is only the crowded first district. Raising it changes which roads are laid and so reshapes the whole street graph; measured at 50 it cost seven more split junctions, so raise it and check the result                                                                                                                                                                                                                                                |
| `villagePathFlatRun`         | number                   | `6`                 | How many blocks a road holds one height before it steps. Anchored to world coordinates so neighboring pieces agree. `0` steps every block, as vanilla slopes do                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathIntersects`      | list                     | none                | Designs painted at junctions, named by registry key from a pack's `<namespace>/pathintersects/`. One entry paints every junction alike; several are picked per junction by weight                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathDeadEnds`        | list                     | none                | How a road that dead ends is closed off, when it did not grow a cul-de-sac, listed below. One entry closes every dead end alike; several roll one per end from the world seed. Empty leaves dead ends open                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathLampBlock`       | block or block with data | `minecraft:fence`   | The block a lamp post along a road is built from, stacked on the curb. Empty stands no lamp posts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampHeight`      | number                   | `3`                 | How many blocks tall the post stands before its head                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampTopBlock`    | block or block with data | `minecraft:wool:15` | The head on top of the post. Empty leaves it bare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampSideBlock`   | block or block with data | `minecraft:torch`   | The light hung on each side of the head, facing outward. Empty hangs none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampStructure`   | text                     | empty               | A structure file placed as the whole lamp instead of stacking the three lamp blocks, named `mypack:street_lamp` and read from that pack's `structures` folder. It is centered on the lamp spot with its lowest layer on the curb, and the blocks it lays are held so nothing else overwrites them. Empty stacks the blocks                                                                                                                                                                                                                                                                                            |
| `villageWellStructure`       | list                     | none                | Structure files placed as the plaza centerpiece instead of the well, as weighted `name=weight` entries like `mypack:plaza_spire=3`, read from that pack's `structures` folder and rolled once per well from its position, so the same well always gets the same one. An `empty=weight` entry keeps the well for that share. The chosen one is centered on the well's six by six footprint with its lowest layer on the plaza floor, that floor is paved under it, and the blocks it lays are held so the plaza dress leaves them alone. A wider structure spreads out over the plaza ring. No entries builds the well |

A road is dressed from the middle out: center line, then road, then edge lines, then sidewalks. Widths that do not fit fall back rather than overrun, so a narrow segment quietly loses its sidewalk before it loses its road.

`villagePathBlock` and its siblings win over `villageBlocks`. A named road block is used as it stands, while the map only touches what the road would otherwise have chosen for itself. Leave them empty and the map decides, which is how a pack keeps the biome accurate surfacing and still recolors it.

**Lamp blocks carry data.** The three lamp blocks take a plain name, a name with metadata, or a name with block entity data in braces, `minecraft:skull:1{SkullType:3}`. The braces are read as NBT and applied to the block entity after the block is placed, which is how a lamp from another mod keeps the settings it needs. Bad NBT is reported and ignored rather than stopping the lamp being built.

**Dead ends.** A road that dead ends without growing a cul-de-sac is closed off by `villagePathDeadEnds`, one style rolled per end from the world seed. A style whose block is not set drops out of the roll, so `barrier` closes nothing until `villagePathBridgeBarrierBlock` names a block, and an alley end never takes `sidewalk`.

| Value      | What it does                                                                      |
| ---------- | --------------------------------------------------------------------------------- |
| `sidewalk` | Paves the end row with the sidewalk block                                         |
| `barrier`  | Stands the barrier block along the end row, `villagePathBridgeBarrierHeight` tall |

**Junction designs.** `villagePathIntersects` names files a pack ships, each one a small picture of what to paint where two roads meet, drawn as rows of single characters, one character to a block.

`<namespace>/pathintersects/*.json`

The file's path is the design's registry key, which `villagePathIntersects` then names.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Key      | Value                              | Default       | What it does                                                                                                                                                                                                                                     |
| -------- | ---------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`   | string                             | the file name | The name used in the log                                                                                                                                                                                                                         |
| `weight` | int, 1 and up                      | `1`           | Share of junctions this design wins when several are listed                                                                                                                                                                                      |
| `legend` | object of one character to a block | none          | The characters the rows may use beyond the roles below. A character that is already a role is refused with a log line                                                                                                                            |
| `mouth`  | list of strings                    | none          | Rows painted on each approach, outside the crossing road. The first row is the one nearest the junction and the rest work outward. Characters run across the road and repeat where a row is shorter than the road is wide                        |
| `corner` | list of strings                    | none          | Rows painted inside the junction itself. The first row is the one nearest the crossing road's edge, and within a row the first character is the one nearest the road's own edge, working inward. A cell the picture does not reach is left alone |

Five characters are roles rather than blocks, so they follow whatever the road is already dressed in: `r` is the road surface, `l` the edge line, `s` the sidewalk, `.` leaves the block exactly as it was, and `c` is reserved and paints the road surface. A role whose block the pack never set falls back to the road surface, and any other character is looked up in the `legend`, falling back to the road surface as well.

Which design a junction gets is worked out from the world seed and the junction's own position, so the same world always paints the same junctions. A design is painted only where three or more streets meet, at a junction or at a well's plaza; two streets meeting render as a plain elbow.

#### Village bridges and piers

*villages*

| Setting                          | Type   | Default                                    | What it does                                                                                                                                                                                                                                                               |
| -------------------------------- | ------ | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | block  | empty                                      | The surface itself where the ground is bare rock, and the piers and legs under a road over water. Empty keeps vanilla gravel, sandstone in desert villages                                                                                                                 |
| `villagePathBridgeBlock`         | block  | empty                                      | What a road crosses water with. Empty keeps vanilla planks                                                                                                                                                                                                                 |
| `villagePathBridgeBarrierBlock`  | block  | empty                                      | Barriers stacked along both edges of a bridge deck. Empty builds none                                                                                                                                                                                                      |
| `villagePathBridgeBarrierHeight` | number | `1`                                        | How many blocks tall those barriers stand                                                                                                                                                                                                                                  |
| `villagePathBridgeSidewalkBlock` | block  | empty                                      | Decks the sidewalk where a road crosses water. Empty carries the normal sidewalk block across                                                                                                                                                                              |
| `villagePathBridgeDrop`          | number | `0`                                        | How far a road's grade must stand clear of the ground before the drop under it is bridged rather than filled solid. `0` keeps roads on the ground: they bridge water and nothing else. `3` is the rule a railway trestle follows. This moves the grade, not only the dress |
| `villagePathBridgeFrameBlock`    | block  | empty                                      | An overhead frame over a long bridge: a post up each side of the deck and a beam across the top. Each frame carries a pier down to the ground under the deck, and no lamp post is raised on the row it stands on. Empty builds none                                        |
| `villagePathBridgeFrameTopBlock` | block  | empty                                      | The beam across the top of that frame. Empty uses `villagePathBridgeFrameBlock`                                                                                                                                                                                            |
| `villagePathBridgeFrameHeight`   | number | `4`                                        | How many blocks of clear headroom the frame leaves over the deck, the beam lying one block above that                                                                                                                                                                      |
| `villagePathBridgeFrameRun`      | number | `24`                                       | How many rows apart the frames stand when a bridge is long enough for several                                                                                                                                                                                              |
| `villagePathBridgeFrameLeast`    | number | `24`                                       | The shortest bridged run that gets a frame at all. A shorter bridge is left plain                                                                                                                                                                                          |
| `villagePathPiers`               | list   | none                                       | Pier styles for a road that dead-ends over water, listed below. The bridged tail becomes a pier; several entries roll one style per pier. Empty leaves such a bridge a plain bridge                                                                                        |
| `villagePathPierCargo`           | list   | none                                       | Cargo stood along the inside of a pier's rails, as weighted entries listed below. Every other row of every pier rolls the list on each side, so the weights decide how crowded a pier reads. Empty leaves piers bare                                                       |
| `villagePathPierLoot`            | text   | `resourcedatapackloader:chests/pier_cargo` | The loot table cargo with an inventory is filled from, rolled the first time it is opened. Empty leaves such cargo empty                                                                                                                                                   |

**A level deck.** Every bridge lies at one height from end to end, however its two banks stand; the road either side ramps to meet it.

**A dry drop.** A road fills a dip solid and bridges water only, unless `villagePathBridgeDrop` names a height: a row whose grade stands more than that many blocks clear of the ground is then decked on legs instead, the way a railway trestle crosses a gully. It changes the grade rather than the dress, so a village laid with it does not match one laid without.

**Overhead frames.** A bridged run of `villagePathBridgeFrameLeast` rows or more carries frames over the deck once `villagePathBridgeFrameBlock` names a block: a post up each side and a beam across the top, `villagePathBridgeFrameHeight` blocks of headroom under it. Several stand on a long bridge, `villagePathBridgeFrameRun` rows apart and spread symmetrically about the middle of the run, so the same bridge always carries the same frames. A row where another road crosses the bridge is left open, and a pier carries no frame at all — a jetty is not a bridge.

**Piers.** A road that runs out over water and ends on nothing becomes a pier rather than a bridge to nowhere, once `villagePathPiers` names at least one style. Several entries roll one style per pier, from the world seed and the pier's end, so the same world always builds the same pier. Every pier stands on pilings of the support block, driven to the bed below at both edges of the deck every fourth row, whatever its style. The deck is the bridge block, rails and posts the barrier block, and pilings the support block.

| Value       | What it does                                                                                             |
| ----------- | -------------------------------------------------------------------------------------------------------- |
| `railed`    | Keeps the full deck, plain with no lines or sidewalk band, and closes the far end with the barrier block |
| `pilings`   | Opens the side barriers into posts every fourth row, standing over those same supports                   |
| `boardwalk` | Narrows the deck to the road's core width                                                                |

**Pier cargo.** `villagePathPierCargo` stands cargo on a pier. Every other row rolls the list once on each side, one column in from the rails, which leaves the middle of the deck clear to walk, never crowds the railed end row, and keeps two pieces of cargo from ever standing side by side, since two chests set touching would pair into one double chest. A stack is laid only where every block of it fits, and naming the same block twice at different heights is how a pier gets piles of mixed size.

| Value                       | What it does                                         |
| --------------------------- | ---------------------------------------------------- |
| `<block>=<weight>`          | A block and its share of the spots, stood one high   |
| `<block>=<weight>,<height>` | The same, stacked that many blocks high, from 1 to 8 |
| `empty=<weight>`            | The share of deck left clear                         |

A block that carries a loot inventory, a chest among them, is filled from `villagePathPierLoot`, rolled the first time a player opens it the way a vanilla chest is. The built-in table is easily gathered sea salvage. A pack replaces it by shipping its own `loot_tables/chests/pier_cargo.json` under the `resourcedatapackloader` namespace, or by naming a table of its own.

#### Village tunnels

*villages*

| Setting                       | Type   | Default | What it does                                                                                                                                                                                                                                                                                               |
| ----------------------------- | ------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | block  | empty   | Lines a road where it bores through a hill instead of cutting it open: the walls either side of the bore and the roof over it. Empty bores no tunnels, and a road cuts through a hill as before                                                                                                            |
| `villagePathTunnelDepth`      | number | `10`    | How much ground has to stand over the road surface before a stretch is bored rather than cut. A rise buried that deep for twelve rows or more is held level and bored through, its shallower approaches cut open; a shorter bump is cut as before. Only counts once `villagePathTunnelBlock` names a block |
| `villagePathTunnelLightBlock` | block  | empty   | A light set into the tunnel roof down its center line. Empty lights none                                                                                                                                                                                                                                   |
| `villagePathTunnelLightRun`   | number | `8`     | How many blocks apart those lights sit. Anchored to world coordinates, so the lights of one road piece continue into the next; a tunnel too short to reach one of those spots is lit once, in its middle                                                                                                   |

**Tunnels.** Without a tunnel block a road that meets a hill climbs it, one block a row at most, and cuts no deeper than two blocks into a short rise. Once `villagePathTunnelBlock` names a block, a rise that stands `villagePathTunnelDepth` or more over the road for at least twelve rows is bored instead: the road holds the level of the higher side through the whole rise, every row with that much ground over it gets a bore four blocks high with the lining block for walls and roof, and the shallower rows before the portals are cut open as the approach. A road that meets a mountain face rather than a hill it can see over is not climbed either: it holds the level it arrives at and looks for the far side, up to 98 rows beyond where the piece would have ended. Found within that reach, with the ground between free of other pieces, the piece is lengthened to come out at the far portal, so a tunnel always runs through. Not found, the road stops at the foot of the mountain and never enters it. The whole street runs through, lanes, lines and sidewalks alike, lit from the roof by `villagePathTunnelLightBlock` every `villagePathTunnelLightRun` blocks, while lamp posts and verge decoration stop at the portals. A junction is never bored, so a crossing street always meets the road in the open. No plot is seated along a stretch the road will bore and no street branches off it, so a house never fronts a tunnel and no junction is cut into one; a district that finds no room for its plots elsewhere lays fewer streets there.

#### Village sewers

*villages*

| Setting                    | Type       | Default           | What it does                                                                                                                                                                                                                                                                                                                                                 |
| -------------------------- | ---------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSewerBlock`        | block name | none              | The block a sewer is lined with under a village's streets and alleys: its floor, its two walls and its roof. Empty digs no sewers                                                                                                                                                                                                                            |
| `villageSewerDepth`        | number     | `8`               | How far under a street's own surface the sewer floor sits. The sewer follows the street it runs under, so a climbing street carries a climbing sewer                                                                                                                                                                                                         |
| `villageSewerHeight`       | number     | `3`               | How many blocks of headroom stand over the walkway                                                                                                                                                                                                                                                                                                           |
| `villageSewerWidth`        | number     | `5`               | How wide the sewer runs, counted across including its two walls. An even number is rounded up so the channel keeps the middle                                                                                                                                                                                                                                |
| `villageSewerWaterBlock`   | block name | `minecraft:water` | What fills the channel down the middle. Empty leaves the channel dry                                                                                                                                                                                                                                                                                         |
| `villageSewerWalkBlock`    | block name | none              | What the walkways either side of the channel are surfaced with. Empty walks on the lining block                                                                                                                                                                                                                                                              |
| `villageSewerLightBlock`   | block name | none              | The block set into the roof over the channel as a light. Empty lights none                                                                                                                                                                                                                                                                                   |
| `villageSewerLightRun`     | number     | `8`               | How many blocks apart those lights sit. Anchored to world coordinates, so the lights of one road piece continue into the next                                                                                                                                                                                                                                |
| `villageSewerLadderBlock`  | block name | none              | The block a manhole shaft is climbed by, set down the shaft from the street to the sewer walkway. Empty leaves the shaft open                                                                                                                                                                                                                                |
| `villageSewerCoverBlock`   | block name | none              | The block covering a manhole, set flush in an east-west street wherever a street or alley meets it, and on the plaza where that street crosses the sewer loop. A wooden trapdoor is the usual choice: an iron one takes a redstone signal and no player can open it by hand, which shuts the sewer to them. Empty leaves the shaft mouth open                |
| `villageSewerMossBlock`    | block name | none              | A second block mixed into the lining here and there, mossy stone among plain for instance. Empty lines the sewer with one block throughout                                                                                                                                                                                                                   |
| `villageSewerMossChance`   | 0 to 100   | `25`              | What percentage of lining blocks come out as that second block. Rolled per block position from the world seed, so the same sewer always comes out the same                                                                                                                                                                                                   |
| `villageSewerVineBlock`    | block name | none              | A block hung on the inside of the sewer walls here and there, vines for instance. It is clung to whichever wall it stands against. Empty hangs nothing                                                                                                                                                                                                       |
| `villageSewerVineChance`   | 0 to 100   | `20`              | What percentage of the cells beside a wall carry it. Rolled per block position from the world seed, so the same sewer always hangs the same                                                                                                                                                                                                                  |
| `villageSewerWellEntrance` | boolean    | `true`            | `true`: a loop of sewer under the plaza ring around the well, every street's sewer running through it, and a manhole on the plaza down onto the loop on each side where an east-west street crosses it, so the sewers are one connected system with a way in at the town center. `false`: each street's sewer ends at the well and the plaza has no way down |

**Sewers.** Naming `villageSewerBlock` digs a sewer under every street and alley, `villageSewerDepth` blocks beneath that street's own surface. It is not a network of its own: it follows the roads, so wherever the streets go the sewer goes, it turns where they turn, it climbs where they climb, and two sewers meet under a crossroads because the streets above them meet; where a street or alley ends against another road, its sewer runs on under that road to join the other's. A cul-de-sac bulb and a row carried on a bridge carry none. The section is a lined floor, a channel down the middle filled with `villageSewerWaterBlock`, a walkway either side surfaced with `villageSewerWalkBlock`, `villageSewerHeight` blocks of headroom and a lined roof, `villageSewerWidth` wide across including its two walls. `villageSewerLightBlock` sets a light into the roof over the channel every `villageSewerLightRun` blocks. A sewer never rises far enough to disturb the street over it, and a stretch with no room between the road and the world floor is skipped rather than squeezed.

#### Village railways

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

A railway line is a straight run of track that crosses the whole village on one axis and runs on past its last piece at either end. It is laid before the first street, so the town grows around it: no house stands on the line, a street may only cross it straight through, and nothing branches from it. Like the roads it needs `terrainAdaptation`. `villageRailLines` is `0` by default, which lays none and leaves a village exactly as it was.

| Setting                          | Type                 | Default | What it does                                                                                                                                                                                                                                                                                                                                                |
| -------------------------------- | -------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | number               | `0`     | How many lines run through each village. `0` lays none                                                                                                                                                                                                                                                                                                      |
| `villageRailSpacing`             | number               | `48`    | The fewest blocks of clear ground between one line's bed and the next of the same village. `1` lays them a block apart, which is how a pack builds a yard of parallel lines                                                                                                                                                                                 |
| `villageRailDirection`           | text                 | `any`   | Which way the lines run: `ew` east to west, `ns` north to south, `any` rolls it per village. `e`, `w`, `n` and `s` are read the same way                                                                                                                                                                                                                    |
| `villageRailWidth`               | number               | `3`     | The least the railbed is. `3` carries one track down the middle and `5` carries two; a bed asked for more tracks than that fits widens to hold them                                                                                                                                                                                                         |
| `villageRailTracks`              | number               | `0`     | How many tracks the one bed carries, side by side and `villageRailTrackGap` apart. **The bed widens to hold them all**, so three tracks share one railbed rather than becoming three lines. `0` lays one track on a bed under five wide and two on a wider one                                                                                              |
| `villageRailTrackGap`            | number               | `2`     | How many blocks apart the tracks on a bed sit, center to center. `2`, the least allowed, leaves one block of bed between them, which is what keeps them from curving into one another the way touching rails do                                                                                                                                             |
| `villageRailBlock`               | block                | empty   | The track. Empty lays vanilla rails, which minecarts ride; any other block is laid as it stands                                                                                                                                                                                                                                                             |
| `villageRailTrackSeat`           | `auto`, `on` or `in` | `auto`  | Where the track sits. `auto` seats a rail block on the bed and sets any other block flush into the bed surface; `on` always lays it on the bed; `in` always sets it into the bed. A track set into the bed is how a pack lays a rail look out of iron blocks or slabs rather than minecart rails, and a level crossing then runs flush through the pavement |
| `villageRailBedBlock`            | block                | empty   | The bed under the track. Empty lays gravel                                                                                                                                                                                                                                                                                                                  |
| `villageRailTieBlock`            | block                | empty   | The sleeper laid across the bed every `villageRailTieRun` rows. Empty lays planks                                                                                                                                                                                                                                                                           |
| `villageRailTieRun`              | number               | `2`     | How many rows apart the sleepers lie                                                                                                                                                                                                                                                                                                                        |
| `villageRailShoulderBlock`       | block                | empty   | Dresses the outermost columns of the bed, a maintenance path beside the track and the railway's answer to a road sidewalk. Empty lays none                                                                                                                                                                                                                  |
| `villageRailShoulderWidth`       | number               | `1`     | How many columns wide that shoulder is on each side, added outside `villageRailWidth`                                                                                                                                                                                                                                                                       |
| `villageRailPowerBlock`          | block                | empty   | The powered track set into the line every `villageRailPowerRun` rows. Empty uses a vanilla powered rail; a block that is not a rail is simply laid there                                                                                                                                                                                                    |
| `villageRailPowerBase`           | block                | empty   | What sits under a powered track to feed it. Empty uses a redstone block                                                                                                                                                                                                                                                                                     |
| `villageRailPowerRun`            | number               | `0`     | Every so many rows a powered rail over a redstone block is set into a vanilla rail track, so a cart keeps rolling. `0` powers none, and any track but vanilla rails ignores it                                                                                                                                                                              |
| `villageRailSupportBlock`        | block                | empty   | The posts under a trestle. Empty uses logs                                                                                                                                                                                                                                                                                                                  |
| `villageRailDeckBlock`           | block                | empty   | The deck a trestle carries the bed on. Empty uses planks                                                                                                                                                                                                                                                                                                    |
| `villageRailBarrierBlock`        | block                | empty   | Barriers along both edges of a trestle deck. Empty stands none                                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameBlock`    | block                | empty   | An overhead frame over a long trestle: a post up each side of the deck and a beam across the top. Every row that carries one also carries its support posts down to the bed. Empty builds none                                                                                                                                                              |
| `villageRailBridgeFrameTopBlock` | block                | empty   | The beam across the top of that frame. Empty uses `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                             |
| `villageRailBridgeFrameHeight`   | number               | `4`     | How many blocks of clear headroom the frame leaves over the deck, the beam lying one block above that                                                                                                                                                                                                                                                       |
| `villageRailBridgeFrameRun`      | number               | `24`    | How many rows apart the frames stand when a trestle is long enough for several                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameLeast`    | number               | `24`    | The shortest trestle that gets a frame at all. A shorter trestle is left plain                                                                                                                                                                                                                                                                              |
| `villageRailTunnelBlock`         | block                | empty   | Lines the walls and roof where the line bores through a hill. Empty bores no tunnels and cuts every hill open                                                                                                                                                                                                                                               |
| `villageRailTunnelDepth`         | number               | `6`     | How much ground must stand over the bed before a stretch is bored rather than cut. Needs `villageRailTunnelBlock`                                                                                                                                                                                                                                           |
| `villageRailTunnelLightBlock`    | block                | empty   | A light set into a railway tunnel's roof down its center line. Empty lights none                                                                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | number               | `8`     | How many blocks apart those tunnel lights sit, anchored to world coordinates so pieces agree                                                                                                                                                                                                                                                                |
| `villageRailClimb`               | number               | `8`     | How many rows the line runs level for every block it climbs or falls. `1` grades it as steep as a road                                                                                                                                                                                                                                                      |
| `villageRailTail`                | number               | `48`    | How far the line runs on past the last piece of the village at either end                                                                                                                                                                                                                                                                                   |

**Where a line goes.** The lines run parallel, on the axis `villageRailDirection` names, and are spaced out from the well plaza in turn, first one side then the other, each keeping at least `villageRailSpacing` blocks of ground between its bed and the next line's. A line never passes through the plaza or a plot: it is laid before the first street, so every street and house of the village is placed around it, and it is trimmed to the grown village plus `villageRailTail` at either end once the village is laid out.

**Grade.** A railway does not climb like a road. Its bed follows the ground smoothed out over a long run and changes level by one block at most every `villageRailClimb` rows. Where the ground drops away by more than three blocks the line runs on a trestle, `villageRailDeckBlock` on `villageRailSupportBlock` posts every four rows, over water as much as over a gully. Where the ground rises the line is cut open, or bored through with `villageRailTunnelBlock` once the ground over the bed stands `villageRailTunnelDepth` deep for twelve rows or more. Four blocks are kept clear over the bed along the whole line. A trestle lies at one height from end to end, and the bed either side of it ramps to meet that height; where holding a trestle level and the climb rate disagree, the level wins and the ramp beside it may step sooner than `villageRailClimb` says. A trestle of `villageRailBridgeFrameLeast` rows or more carries overhead frames once `villageRailBridgeFrameBlock` names a block, `villageRailBridgeFrameRun` rows apart and spread symmetrically about the middle of the trestle, and every row that carries one carries its support posts down to the bed with it. A row where a road crosses the line is left open.

**Crossings.** A street crosses a line straight through and runs clear past both edges of the bed by seven blocks or more. A street that would end on the line or within those seven blocks is carried on across it when its grade allows, and otherwise stopped seven blocks short of the bed; a street that would start on the line or run along it is refused. At a crossing the street is graded to the line, never the other way around, and ramps to that level at its own walkable slope on either side. The pavement keeps the surface and the track runs across it one block up, so a cart crosses the road and a villager crosses the track. A line bored through a hill is not crossed at all: the street passes over the tunnel.

**Doorsteps.** With `terrainAdaptation` `true`, no village building lays a stair block outside its own box: the doorstep stairs vanilla sets before a door are left out, since the road frontage and the plot apron carry the ground to the door themselves.

**Track.** With `villageRailBlock` empty the track is vanilla rail turned along the line, and `villageRailPowerRun` sets a powered rail over a redstone block every so many rows so a cart rides the whole line. A pack that wants iron blocks, bars or anything else names them instead, and the line is dressed with that block as it is.

#### Village subways

*villages*

| Setting                         | Type   | Default | What it does                                                                                                                                                                                                            |
| ------------------------------- | ------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | number | `0`     | How many underground railway lines a village digs. 0 digs none and rolls nothing, so the village is laid exactly as it would be without them                                                                            |
| `villageSubwayDepth`            | number | `24`    | How far under the surface the bed sits. The line is graded from the ground above it, so it follows the land at that depth rather than running level                                                                     |
| `villageSubwaySpacing`          | number | `64`    | How far apart a village's subway lines are kept from one another                                                                                                                                                        |
| `villageSubwayDirection`        | string | `any`   | Which way subway lines run: `ew` east to west, `ns` north to south, or `any` to roll per village                                                                                                                        |
| `villageSubwayWidth`            | number | `3`     | How wide the bed is, before shoulders                                                                                                                                                                                   |
| `villageSubwayTracks`           | number | `0`     | How many parallel tracks the bed carries. 0 takes as many as the width allows                                                                                                                                           |
| `villageSubwayTrackGap`         | number | `2`     | How far apart parallel tracks sit                                                                                                                                                                                       |
| `villageSubwayBlock`            | block  | empty   | The track block. Empty lays vanilla rail                                                                                                                                                                                |
| `villageSubwayTrackSeat`        | string | `auto`  | Whether the track sits on the bed, in it, or `auto` to let the block decide                                                                                                                                             |
| `villageSubwayBedBlock`         | block  | empty   | The block the bed is made of. Empty uses gravel                                                                                                                                                                         |
| `villageSubwayTieBlock`         | block  | empty   | The block laid across the bed as sleepers. Empty uses planks                                                                                                                                                            |
| `villageSubwayTieRun`           | number | `2`     | How many blocks apart the sleepers sit                                                                                                                                                                                  |
| `villageSubwayShoulderBlock`    | block  | empty   | The block either side of the bed. Empty leaves no shoulder                                                                                                                                                              |
| `villageSubwayShoulderWidth`    | number | `1`     | How wide that shoulder is                                                                                                                                                                                               |
| `villageSubwayPowerBlock`       | block  | empty   | The powered track block. Empty uses vanilla powered rail                                                                                                                                                                |
| `villageSubwayPowerBase`        | block  | empty   | The block set under a powered track to drive it. Empty uses a redstone block                                                                                                                                            |
| `villageSubwayPowerRun`         | number | `0`     | How many blocks apart the powered tracks sit. 0 lays none                                                                                                                                                               |
| `villageSubwayTunnelBlock`      | block  | empty   | The block the bore is lined with: the walls either side and the roof over it. Empty digs the bore and its stations unlined                                                                                              |
| `villageSubwayTunnelLightBlock` | block  | empty   | The block set into the tunnel roof as a light. Empty lights none                                                                                                                                                        |
| `villageSubwayTunnelLightRun`   | number | `8`     | How many blocks apart those lights sit, anchored to world coordinates so pieces agree                                                                                                                                   |
| `villageSubwayClimb`            | number | `8`     | How many blocks a line runs before it may step one block up or down                                                                                                                                                     |
| `villageSubwayTail`             | number | `48`    | How far past the village's own pieces a line runs before it stops                                                                                                                                                       |
| `villageSubwaySurfaces`         | number | `25`    | The chance in a hundred that a subway line climbs to the surface at one end and carries on from there as an ordinary railway, tunnel behind it and open track ahead. `0` keeps every subway buried for its whole length |

**Climbing out.** `villageSubwaySurfaces` is the chance in a hundred that a line, instead of staying buried end to end, climbs to the surface at one end and carries on from there as an ordinary railway — tunnel behind it, open track ahead. The climb obeys `villageSubwayClimb`, one block per that many rows, so a line `villageSubwayDepth` deep spends depth times climb rows on the ramp alone and needs a good stretch beyond it to be worth the name; a line with no room for both simply stays underground. On a short line carrying a station, raising `villageSubwayClimb` is what makes room for both.

#### Subway stations

*villages*

| Setting                      | Type   | Default                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | ------ | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | number | `0`                    | How many blocks long a station chamber is, centered on the row where the line passes nearest the well. 0 builds no stations at all                                                                                                                                                                                                                                                                                                           |
| `villageSubwayStationRun`    | number | `0`                    | How many blocks apart further stations sit along the line, past the one at the well. Each one slides a little way along to find ground that will take it and is left out where none does. 0 builds only that one                                                                                                                                                                                                                             |
| `villageSubwayStationRepeat` | number | `12`                   | How many layers of a station build repeat, so one build serves any depth: the shaft grows by whole copies of this band and the corridor absorbs what is left over. It must be a whole turn of the stairs or the flights will not join. `0` never grows the build                                                                                                                                                                             |
| `villageSubwayStationFoot`   | number | `4`                    | How many layers at the foot of a station build are laid once, before the part that repeats. The floor and the doorway out to the platform live here                                                                                                                                                                                                                                                                                          |
| `villageSubwayPlatformWidth` | number | `3`                    | How far the chamber is opened out either side of the bed to make a platform                                                                                                                                                                                                                                                                                                                                                                  |
| `villageSubwayPlatformBlock` | block  | empty                  | The block the platform is floored with. Empty floors it with the tunnel lining                                                                                                                                                                                                                                                                                                                                                               |
| `villageSubwayStation`       | text   | empty                  | The structure file every station is built from, named `mypack:subway_station` and read from that pack's `structures` folder. Its blocks are laid as built, with sponge standing for the tunnel lining, and its air cells are carved, so what stands underground is the build rather than a description of it. A line gets stations only when this names a build that loads: empty, or a name that cannot be loaded, builds no station at all |
| `villageSubwayRailingBlock`  | block  | `minecraft:iron_bars`  | The block railed around the head of a station's stairs where they open on the street, so nobody walks into the well. Empty leaves the head unrailed                                                                                                                                                                                                                                                                                          |
| `villageSubwayBenchBlock`    | block  | `minecraft:oak_stairs` | The seat of the benches set on a station's platform and beside its stair head. A stairs block is turned to face away from the line and reads as a bench; any block works. Empty leaves the benches out                                                                                                                                                                                                                                       |
| `villageSubwayBenchEndBlock` | block  | `minecraft:log`        | The arms at each end of a station bench. Empty leaves the seat bare at both ends                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayBenchLength`   | number | `5`                    | How long a station bench is, arms included. `0` leaves the benches out                                                                                                                                                                                                                                                                                                                                                                       |

**Stations.** A subway line gets a station where it passes nearest the well once `villageSubwayStationLength` is set and `villageSubwayStation` names a build that loads, and further ones every `villageSubwayStationRun` blocks along it. Each of those slides a few blocks either way to find a spot the ground will take, keeps clear of the stations already claimed, and is simply left out where nothing viable is near, so a line never carries a chamber with no way into it. The chamber is the bed opened out `villageSubwayPlatformWidth` either side, floored with `villageSubwayPlatformBlock`, walled and roofed in the tunnel lining, and lit from the tunnel's own `villageSubwayTunnelLightBlock` and `villageSubwayTunnelLightRun`. From the platform a corridor runs to a stairwell that climbs to the street beside the road, never under it, and never through the well plaza or a house; where the climb is too long to go straight the corridor turns back along the chamber first. A railing of `villageSubwayRailingBlock` rings the stair head at street level with the near end left open as the way in, and a bench of `villageSubwayBenchBlock` with `villageSubwayBenchEndBlock` arms, `villageSubwayBenchLength` long, stands on the platform and again beside the stair head.

**Building the station by hand.** `villageSubwayStation` names the structure file every station is built from, and without it no station is built. It is how a pack ships a shape somebody built rather than one described in settings. Build it in a world, mark the structure in any block, export it, and place it with the pack: its blocks are laid as built, with sponge standing for the tunnel lining, and its air cells are carved out. One build serves any depth because the middle of it repeats — `villageSubwayStationFoot` layers are laid once at the bottom, carrying the floor and the doorway to the platform, then whole copies of the next `villageSubwayStationRepeat` layers stack up until the build reaches the street. That band must be a whole turn of the stairs or the flights will not meet where two copies join. The build carries its own opening onto the street.

#### Railway links

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

Railway links join neighboring villages into one network. Villages are founded one to a cell of the village grid (`structureSpacing`), and a link runs along the seam between two cells: each village's first line carries on past its tail as a spur, straight out to the seam, and meets a trunk laid along the seam at right angles. The trunk runs from one spur to the other and never past either. It needs `villageRailLines`, or `villageSubwayLines` on a pack with no surface lines, and `villageRailLinks` defaults to `false`.

| Setting                        | Type       | Default | What it does                                                                                                                                                                             |
| ------------------------------ | ---------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false | `false` | `true`: links neighboring villages whose first lines face each other across a seam. `false`: neighboring villages are not linked by rail                                                 |
| `villageRailLinkLeast`         | number     | `128`   | The shortest link laid, spur plus trunk plus spur, in blocks                                                                                                                             |
| `villageRailLinkMost`          | number     | `1024`  | The longest link laid, spur plus trunk plus spur, in blocks                                                                                                                              |
| `villageRailLinkBridgeMost`    | number     | `96`    | The longest bridge a link may need. A link over wider water or a deeper drop is not laid                                                                                                 |
| `villageRailLinkTunnelMost`    | number     | `192`   | The longest tunnel a link may need where `villageRailTunnelBlock` bores tunnels. A link that would bore further is not laid                                                              |
| `villageRailLinkStation`       | text       | `both`  | The station on each spur just before the trunk: `both` lays a platform either side of the line, `one` a single platform on the left of a train arriving at the trunk, `none` builds none |
| `villageRailLinkStationLength` | number     | `16`    | How many rows long the station platforms are. `0` builds no stations                                                                                                                     |
| `villageRailLinkPlatformWidth` | number     | `3`     | How many blocks wide each platform is                                                                                                                                                    |
| `villageRailLinkPlatformBlock` | block      | empty   | The block the platforms are built of. Empty uses stone bricks                                                                                                                            |

**Which villages link.** Two villages link only when they stand in neighboring cells, their first lines run on the axis that crosses the seam between them, and the whole link, measured from well to well along the track, is between `villageRailLinkLeast` and `villageRailLinkMost` blocks. Every part of the decision is worked out from the seed and the two village sites, so it comes out the same whichever village or chunk is made first. A link that cannot be built whole is not laid at all, never half built: one that would need a longer bridge or tunnel than the settings allow, reach past the world border, run into a woodland mansion, stand two villages closer than `structureSeparation` allows, or bring a join too close to a corner of the cells. A trunk is only laid toward a village that was actually founded: when a cap such as `structureMost` stops the neighbor, or it grows too small to keep, neither half of the trunk nor the spur past the village's own tail is built. Pinned villages link the same way, one per cell; a cell holding two pins links neither. Other villages keep clear of a link's spur and trunk as they grow, the way they keep clear of each other.

**Grade.** Spurs and trunks are railway lines and are graded, bridged, tunneled and crossed exactly like a village line, with the `villageRailClimb` and the trestle and tunnel settings above. Where a spur meets the trunk both lie level, and so does the station beside it.

**The junction.** A spur joins only the trunk's near track. That track is broken where the spur's middle meets it, the spur's left track curves left into it and its right track curves right, and the far track runs straight through. With two tracks, the trunk along the top and the spur coming up from below:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` is railbed and `o` is track. Where the two spurs would arrive within a few blocks of each other, the second village's first line moves over to line up with the first, and the two meet in a crossroad instead: each spur merges only into its own near track exactly as above, both trunk tracks are broken at the spur center, and no rail crosses another:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

A single-track trunk has no second track to give the other spur, so a link whose spurs would meet head on over a single track is not laid. With a single track the spur's track curves into the trunk track toward the left, and the trunk track beyond that curve ends against it. The curves are set with their shapes fixed, so vanilla rail turns where the junction is drawn and nowhere else.

**Stations.** The last rows of a spur before the junction are a station: platforms of `villageRailLinkPlatformBlock` level with the rail, railed along the outer edge with `villageSubwayRailingBlock`, with a bench of `villageSubwayBenchBlock` halfway along each platform.

**Subways.** On a pack with subway lines only, the link carries a village's first subway line. The line climbs out of the ground toward the trunk, with the ramp `villageSubwayDepth` times `villageSubwayClimb` rows long, and reaches the station and the junction at the surface; a village of this kind links on one side only, the one with the shorter link, and the trunk is a surface railway built from the `villageRail` settings. Where a spur has no room for that ramp and its station, the trunk goes down to the subway instead: the whole link, spurs and trunk, stays underground at `villageSubwayDepth`, is built from the `villageSubway` settings, and meets in the same junction with no station.

#### Village decoration

*villages*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Setting               | Type                  | Default | What it does                                                                                                                                                                                                |
| --------------------- | --------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | list of `name=weight` | none    | Scatters this pack's own worldgen along the verges of village roads. The name is a worldgen registry key, the weight is that entry's share of the spots, and `empty=weight` is the share of spots left bare |
| `villageDecorSpacing` | int, 1 to 16          | `3`     | The step between decoration spots along each side of a village road, in blocks. Clamped to 1 through 16. A template wider than the spacing can crowd its neighbor                                           |

`villageDecor` scatters a pack's own worldgen along the verges of village roads, which is what stops a village reading as houses standing in bare grass. Each entry is `name=weight`: the name is a worldgen registry key, `mypack:street_flowers`, and the weight is that entry's share of the spots. The name `empty` is the share of spots left bare, and it is the one to get right, because a list without it fills every spot on every verge and the village comes out a nursery rather than a street.

Spots lie along each side of a road at a step of `villageDecorSpacing` blocks, three by default, counted from world coordinates so the spacing carries from one road piece into the next. A template wider than the spacing can crowd its neighbor. A spot is passed over where it falls inside any piece of the village, on the road itself, in front of a door, or where the ground is not open air standing on something solid. What grows at a spot is worked out from the world seed and the spot itself, so the same world always scatters the same way.

The name points at an ordinary worldgen entry from `<namespace>/worldgen/*.json`, so a `decoration`, a `tree` or an `imprint` all serve, and each keeps its own blocks, sizes and scatter. Only the shape of that entry is used here: its biomes, dimensions, heights and rarity are how it sows itself across the world at large, and the village does not consult them, so an entry meant for the verge is best written for nothing else. A verge is open air standing on ground, so such an entry wants `replace` set to `minecraft:air`; one that never names `replace` is given the usual default of `minecraft:stone` and quietly stands nothing here.

While `terrainAdaptation` is `true`, whatever a spot grows is held against the village's own tidying, so a tree standing on a verge is not felled again as the next chunk is dressed. With it off there is no tidying to hold it against, and the scatter is the same.

#### Village settings by biome

*villages*

**One biome can build differently.** A `biomes` object inside `settings` holds village settings of its own for a named biome, so a desert village lays sandstone streets where a plains one lays concrete without either being a separate pack. Name a biome by its id, `minecraft:desert`, or by a Forge biome type, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` and the rest; an exact id is looked at before the types, so a general rule can be overridden for one biome. Everything not named inside a section falls back to the plain setting above it.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Every block setting a road, a bridge, a railway, a subway, a station or a sewer takes answers to this, and the weighted-mix syntax works inside a section as it does outside. The biome is read as a piece is built, and the blocks are taken again wherever the ground changes biome, so a road or a railway crossing out of a desert changes material at the border itself. A log line on world load says how many sections a pack shipped and names them, and with debug on each biome says which section it took, or that it took none and what it would have answered to.

### Blast Plaster

*what each group does*

What happens after an explosion, from `<namespace>/blastplaster/*.json`. `default` lets packs decide, `global` ignores pack files and leaves this mod's own defaults over Blast Plaster's config, and `off` hands Blast Plaster back to its own config entirely.

### Structures

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Setting                         | Type                                          | Default | What it does                                                                                                                                                                                                         |
| ------------------------------- | --------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | list of `structure=chunks`                    | vanilla | How far apart a structure is seeded. Reaches temples, monuments, mansions, end cities and strongholds; for `mineshafts` the number means one chunk in that many, since that is how vanilla places them               |
| `structureSeparation`           | list of `structure=chunks`                    | vanilla | The closest two of a structure may be. Reaches monuments, mansions, end cities, strongholds and villages, for which it is the fewest chunks between one village and the next whatever the grid would allow           |
| `structureMinDistanceFromSpawn` | list of `structure=blocks`                    | vanilla | How far from world spawn a structure starts generating                                                                                                                                                               |
| `structureBiomes`               | list of `structure=biome,biome`               | vanilla | Which biomes a structure generates in, by registry name or biome dictionary type. Reaches every structure except end cities, since the End is one biome in this version                                              |
| `structureBiomesAreBlacklist`   | list of `structure=true` or `structure=false` | `false` | The direction of each structure's biome list                                                                                                                                                                         |
| `structureSpawns`               | list of `structure=entity:weight:least:most`  | vanilla | The mobs a structure spawns whatever the biome around it says. Only temples, monuments and nether fortresses keep such a list; an empty line after the equals sign stops that structure spawning anything of its own |
| `structureSpawners`             | list of `structure=entity`                    | vanilla | What the mob spawner inside a vanilla structure spawns, comma separated for a random pick per spawner. The four that place one are dungeons, mineshafts, nether fortresses and strongholds                           |
| `structureAt`                   | list of `structure=x,z`                       | none    | Pins a structure to an exact spot. See [Structures at exact places](07-generating-the-world.md#structures-at-exact-places)                                                                                           |
| `structureMost`                 | list of `structure=count`                     | none    | The most of a structure a dimension may hold. Only villages read it, and one pinned with `structureAt` is founded regardless                                                                                         |

You can switch off vanilla structures by name, per dimension. Placement is controlled with four lists written as `structure=value`, one per line: `structureSpacing` for how far apart they are seeded, `structureSeparation` for the closest two may be, `structureMinDistanceFromSpawn` for how far out they start, and `structureBiomes` with `structureBiomesAreBlacklist` for where they are allowed.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Not every structure understands every setting. Spacing reaches temples, monuments, mansions, end cities and strongholds; for `mineshafts` the number means one chunk in that many rather than a grid, since that is how vanilla places them. Separation reaches monuments, mansions, end cities and strongholds, and villages, for which it is the fewest chunks between one village and the next whatever the grid would allow. `structureMost` caps how many of a structure a dimension may hold, `villages=100`: once that many have been founded no further one is, wherever the grid would put it, while a village pinned with `structureAt` is founded regardless. Only villages read it. Biomes reach every structure except end cities, because the End is one biome in this version and there is nothing to choose between. End cities still pick their own spot within the grid: they only sit on an outer island whose surface reaches y60, so raising their spacing thins them out but cannot put one over the void. Nether fortresses sit on a fixed grid vanilla does not expose, so only the biome and spawn distance lists reach them. Villages keep their own `villageSpacing`, `villageBiomes` and the rest.

`structureSpawns` replaces the mobs a structure spawns whatever the biome around it says, written as `structure=namespace:entity:weight:least:most`, comma separated:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Only temples, monuments and nether fortresses keep such a list in this version; villages place their villagers from the pieces themselves, and mineshafts, strongholds and end cities use spawners and placed mobs instead. Leaving the line empty after the equals sign, as with monuments above, stops that structure spawning anything of its own.

`structureSpawners` says what the mob spawner inside a vanilla structure spawns, written as `structure=namespace:entity`, comma separated for a random pick per spawner:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Four vanilla structures place a spawner: the dungeon room, the mineshaft corridor, the nether fortress throne and the stronghold portal room. Each is reached on its own, so spawners placed by other mods are never touched. Dungeons normally pick from the list mods add to through Forge, so naming them here takes that choice over as well.

Spacing decides where a structure is seeded, so changing it in a world that already exists leaves what is there and puts new ones on a different grid.

### Spawning

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Setting                       | Type                       | Default | What it does                                                                                                                                                                                           |
| ----------------------------- | -------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | float                      | `1.0`   | Multiplier on hostile spawning on the surface by day, `1.0` being vanilla, so daylight surface spawning can be turned off without touching the caves                                                   |
| `surfaceNightMonsterRate`     | float                      | `1.0`   | The same for the surface at night                                                                                                                                                                      |
| `undergroundDayMonsterRate`   | float                      | `1.0`   | The same underground by day                                                                                                                                                                            |
| `undergroundNightMonsterRate` | float                      | `1.0`   | The same underground at night                                                                                                                                                                          |
| `monsterCap`                  | int                        | `-1`    | How many hostiles may be loaded at once. Vanilla is 70, and `-1` leaves it alone                                                                                                                       |
| `creatureCap`                 | int                        | `-1`    | The same for passive animals. Vanilla is 10                                                                                                                                                            |
| `ambientCap`                  | int                        | `-1`    | The same for bats and the like. Vanilla is 15                                                                                                                                                          |
| `waterCreatureCap`            | int                        | `-1`    | The same for squid. Vanilla is 5                                                                                                                                                                       |
| `monsterSpawnLight`           | int                        | `-1`    | The most block light a hostile spawn tolerates, on top of the vanilla checks. `0` is the modern rule, where a torch fully protects a cave; `-1` keeps vanilla's dice                                   |
| `skyAnimals`                  | boolean                    | `true`  | `true`: passive mobs settle on the land a rubic world generates above its terrain window, the sky islands above all. `false`: animals and bats stay on the ground below. Spawners ignore both          |
| `threatItems`                 | list of `item=level,count` | none    | The items that raise a carrier's threat score, with an optional `,each` or `,batch`: `each`, the default, adds the level for every one held up to `count`; `batch` adds it once per whole `count` held |
| `threatLevels`                | list of ints               | none    | The scores that enter each band, rising, so `10, 25, 50` makes three bands. Empty turns the threat level off                                                                                           |
| `threatMost`                  | int                        | `-1`    | Caps the score. `-1` leaves it uncapped                                                                                                                                                                |
| `threatSpawnRate`             | float                      | `1.0`   | Scales hostile spawning within 128 blocks of a carrier in the top band, on top of the other rates, with lower bands taking a proportional share                                                        |
| `threatNotice`                | float, blocks              | `0.0`   | How many blocks farther hostile mobs, vanilla ones included, see a carrier in the top band, again shared out over the lower bands                                                                      |
| `threatSays`                  | list of `band=message`     | none    | The lines shown in yellow when a player's own band changes, band `0` being the line for dropping back below the first band                                                                             |

Mob spawn rates and caps, per biome. Hostile spawning is scaled by `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` and `undergroundNightMonsterRate`, each a multiplier where `1.0` is vanilla, so daylight surface spawning can be turned off without touching the caves. The caps are `monsterCap`, `creatureCap` for passive animals, `ambientCap` for bats and the like, and `waterCreatureCap` for squid; vanilla's are 70, 10, 15 and 5, and `-1` leaves one alone. `monsterSpawnLight` caps the block light a hostile spawn tolerates on top of the vanilla checks: `0` is the modern rule, where a torch fully protects a cave, and `-1`, the default, keeps vanilla's dice. `skyAnimals` decides whether passive mobs settle on the land a rubic world generates above its terrain window, the sky islands above all: `true`, the default, leaves vanilla's herds wherever the top block is, and `false` keeps animals and bats on the ground below. Spawners ignore both.

The threat level scores what each player carries and lets the world answer. `threatItems` lists the items that count, as `item=level,count` entries with an optional `,each` or `,batch` at the end: `each`, the default, adds the level for every one held, counting no more than `count` of them, and `batch` adds the level once for every `count` held, whole batches only. A count above the item's stack size is cut to the stack size, so a full stack is the most one entry can count, and the item may carry metadata as `minecraft:dye:4`. Every loaded entity that holds items is a carrier, not only players: a player's main inventory, armor and off hand and, with Baubles installed, the slots Baubles wears, a dropped stack, anything with an item inventory such as a chest mule or a chest minecart, and the held items and armor of any other mob, so an area stays dangerous around what lies, rides or walks there. Creative and spectator players score nothing. `threatLevels` are the scores that enter each band, rising, so `[10, 25, 50]` makes three bands, and `threatMost` caps the score, `-1` leaving it uncapped. The score is taken every five seconds. `threatSpawnRate` scales hostile spawning within 128 blocks of a carrier in the top band, on top of the other rates, and lower bands take a proportional share of the change: `2.0` doubles it at the top and adds a third at band one of three. `threatNotice` is how many blocks farther hostile mobs, vanilla ones included, see a carrier in the top band, again shared out proportionally over the lower bands. `threatSays` are the lines shown in yellow when a player's own band changes, as `band=message` entries, band `0` being the line for dropping back below the first band. An entity variant can set `threatLeast` to spawn naturally only while a carrier within 128 blocks stands in that band or above. Either list left empty turns the threat level off.

### Seating structures

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Setting               | Type                     | Default                                             | What it does                                                                                                                                                                              |
| --------------------- | ------------------------ | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | list of `structure=mode` | villages and mansions `beard_thin`, the rest `none` | Which structures the terrain adapts to and how, over villages, strongholds, mineshafts, monuments and mansions. The modes are `none`, `bury`, `beard_thin`, `beard_box` and `encapsulate` |

`structureAdaptation` decides which structures the terrain adapts to and how, as `structure=mode` entries, `"mansions=bury"`, `"monuments=none"`, over villages, strongholds, mineshafts, monuments and mansions, with the five modes modern versions use: `none`, `bury`, `beard_thin`, `beard_box` and `encapsulate`. Villages and mansions are `beard_thin` unless overridden and everything else is `none` unless named. Temples cannot be named yet, because they place themselves only as they are built, so there is nothing for terrain to adapt to in time.

### Seating villages

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Setting             | Type    | Default | What it does                                                                                                                                                                                                                                          |
| ------------------- | ------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | boolean | `false` | `true`: reworks how villages choose their ground and sit on it: graded roads, seated buildings, banked rings and everything else this section describes. What it lays down is permanent. `false`: villages choose their ground and sit on it as usual |

**What it lays down is permanent.** It reshapes the terrain as the world is made, so whatever it puts in a save stays there. A village laid down by an older build is never revisited or repaired by a newer one, so two worlds made from the same seed on two different versions of the mod will not match, and the villages in a world are a snapshot of the day those chunks generated.

`terrainAdaptation` reworks how villages choose their ground and sit on it, ported in spirit from how modern versions seat their structures, then taken further. A village only founds on a chunk whose ground varies by no more than ten blocks, and never within eight chunks of another village; regions offering no such chunk found nothing at all. The well seats to the lowest ground its own footprint touches, and the whole village shifts with it, so everything else levels from there.

Roads are graded as they are laid: the surface follows the lowest natural ground across the road's width, bumps are cut, dips are filled, the slope never exceeds one block per step, and short chasms are bridged with planks. The road surface follows the ground it crosses: grass paths on earth, sandstone on sand, hardened clay on mesa, gravel on stone and on gravel, planks over water, so a desert village gets sandstone streets rather than a dirt track and roads no longer vanish where the ground is not grass. Where two roads cross they meet at the lower of the two grades, since a level both can reach is the only one that leaves no step between them.

Each building seats one block above the road it fronts, read from the laid road or predicted from the ground the road will grade onto when the road has not been built yet, so its doorstep stairs rest on the road surface and its door sits behind them. A building whose footprint would need more than two blocks of made ground under any part of it is not built there: it slides up to twelve blocks along its road looking for the shallowest seat, and is dropped entirely if it finds none, so villages on broken ground come out sparser rather than perched. The ring around a building is banked up on the downhill side and cut back on the uphill side, one block shallower again a ring further out.

Farms keep vanilla's own ground level. Lamp posts stand at the grade of the road they light rather than the shoulder beside it, with ground filled under them where the road rides above the verge, and vanilla's own torch posts are left out of the layout since these replace them. Ground is filled beneath each building down to the nearest resting surface in the same material it rests on, walls and doorways are opened out of hillsides, dirt is lifted off roofs, and any tree standing in a structure is felled whole, its leaves going with its wood while every leaf a standing branch still owns is left alone. Mansions and the scattered features (temples, huts, igloos) are held to the same flat-ground standard before they may place.

It reshapes the terrain itself as it is made, so a world generated with it `true` differs from one generated with it `false`, the same warning modern versions carry, and it is `false` unless a pack asks.

### Bedrock

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Setting                             | Type                      | Default                     | What it does                                                                                                                                                                                                                           |
| ----------------------------------- | ------------------------- | --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                   | `false`                     | `true`: replaces the jagged bedrock at the bottom of the world with flat layers. New chunks only, unless `flatBedrockRetrogen` is `true`. `false`: the bedrock stays jagged                                                            |
| `flatBedrockRetrogen`               | boolean                   | `false`                     | `true`: flattens the bedrock in chunks that already exist too. Each chunk is done once and remembers it, and it cannot be undone: the original pattern is not recorded anywhere. `false`: chunks that already exist keep their bedrock |
| `flatBedrockRetrogenKey`            | text                      | `0000`                      | Change it to make every chunk eligible for flattening again. Chunks that already exist are only touched with `flatBedrockRetrogen` set to `true`                                                                                       |
| `bedrockLayers`                     | int                       | `1`                         | How many layers of bedrock are left                                                                                                                                                                                                    |
| `flatBedrockRoof`                   | boolean                   | `false`                     | `true`: flattens the bedrock ceiling too, where a dimension has one, such as the Nether roof. `false`: the ceiling is left as it is                                                                                                    |
| `flatBedrockFiller`                 | block                     | empty                       | What replaces the bedrock that is taken away. Empty picks per dimension: stone, netherrack, end stone                                                                                                                                  |
| `flatBedrockFillers`                | list of `dimension=block` | the nether and end defaults | A filler per dimension, which overrides `flatBedrockFiller` for the dimensions named                                                                                                                                                   |
| `flatBedrockDimensions`             | list of ints              | `0`, the overworld          | The dimensions to flatten in. Empty means every one                                                                                                                                                                                    |
| `flatBedrockDimensionsAreBlacklist` | boolean                   | `false`                     | `true`: flattening skips the dimensions listed. `false`: it applies only to them                                                                                                                                                       |
| `flatBedrockBiomes`                 | list of biome names       | none                        | The biomes to flatten in, by friendly name, full registry name, bare path or `#` biome dictionary type, in any letter case. Empty means every biome                                                                                    |
| `flatBedrockBiomeTypes`             | list of dictionary types  | none                        | Biome dictionary types to flatten in, alongside `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` and the rest                                                                                                                         |
| `flatBedrockBiomesAreBlacklist`     | boolean                   | `false`                     | `true`: flattening skips the biomes listed. `false`: it applies only to them                                                                                                                                                           |

`flatBedrock` replaces the jagged layer with flat ones, per dimension and per biome, with a filler block you choose. `flatBedrockRetrogen` does it to chunks that already exist. It cannot be undone, the original pattern is not recorded anywhere. `bedrockLayers` sets how many layers are left, `flatBedrockRoof` does the ceiling too where a dimension has one, and `flatBedrockFiller` is what replaces the bedrock taken away, left empty to pick per dimension, with `flatBedrockFillers` naming one per dimension instead. Which dimensions and biomes it reaches is `flatBedrockDimensions`, `flatBedrockBiomes` and `flatBedrockBiomeTypes`, with `flatBedrockDimensionsAreBlacklist` and `flatBedrockBiomesAreBlacklist` turning those lists into exclusions.

### Slow ticking far away

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

Entities cost a server more than anything else, and most of them are nowhere near a player. `slowDistantEntities` gives a chunk with no player within `slowDistance` blocks one tick in `slowRate`, so what is in it still moves, floats, burns and despawns, only at a slower pace. Nothing is ever left unticked.

| Key                   | Required | Value                                        | Default               | What it does                                                                                                                                  |
| --------------------- | -------- | -------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | no       | boolean                                      | `true`                | `true`: anything is slowed at all. `false`: nothing is slowed                                                                                 |
| `slowedKinds`         | no       | list of `items`, `experience`, `projectiles` | `{items, experience}` | Which kinds are given fewer ticks. Anything that thinks for itself is always slowed instead, and is not named here. Machines are never slowed |
| `slowDistance`        | no       | int, 64 and up                               | `192`                 | How far from the nearest player before a chunk is slowed                                                                                      |
| `slowRate`            | no       | int, 1 to 20                                 | `4`                   | One tick in this many is given to a slowed chunk. `1` slows nothing                                                                           |
| `neverSlowed`         | no       | list of entity names                         | none                  | Left alone however far away they are                                                                                                          |
| `slowRecheck`         | no       | int, 1 to 100                                | `20`                  | How often the distance to the nearest player is worked out again                                                                              |

Anything that thinks for itself, every mob, animal, villager and golem, whatever mod it came from, is treated differently from the rest, and is not named in `slowedKinds` at all. It is never given fewer ticks, because a player can watch it walk. Instead it is left ticking every tick and made to think less often: the part of its mind that decides what to do next, which is also the expensive part of it, is asked one time in `slowRate` rather than every third tick. It keeps moving, falling, drowning, burning and pathing exactly as it would, and simply changes its mind less often while nobody is near it. There is nothing to see, no stepping and no catching up, and one a player walks up on is back to its ordinary self before it is in view. Because it cannot be noticed, it is not a choice: it happens wherever slowing is on at all.

What is given fewer ticks still ages at the ordinary pace. A dropped item and an experience orb each carry their own counter that decides when it disappears, and on a tick a slowed chunk does not take, that counter is moved on anyway. So an item still lies on the ground for five minutes rather than twenty. Only what it does each tick is reduced, never how long it lasts.

A chunk something is deliberately holding loaded is never slowed, however far away it is. Those are the chunks a chunk loader keeps, and the whole point of keeping one is that what is in it carries on running, so a farm left working while its owner is elsewhere works at the pace it was built for. The chunks around a world's spawn are not these, since nothing asked for them, so they are slowed like anywhere else.

A whole chunk is slowed or not slowed together, so what is inside it still behaves as it should: items land in the same pile, a mob still follows the one beside it. Every player counts for themselves, so someone off on their own still has quiet space around them wherever they are. Something ridden, named, tamed, leashed, glowing, kept from despawning, under an effect, or already chasing a player is left alone however far away it is, as are all machines. It applies to every world, including ones a mod adds.

### Watching chunk work

*what each group does*

With `worldgenDebug` set to `true`, a line every hundred rounds says how the world is spending its chunk work: how many chunks were made fresh, how many had to be fetched back after being let go, how many of those came off the disk rather than out of the queue still waiting to be written, how many region files were opened and how often they were all closed at once, and the most chunks held and writes outstanding at any point. It is written for working out whether generating land is costing time in generation or in fetching the same ground back, so it is worth turning on before a large pregeneration and off afterward.

Three more lines follow it: one for writing chunks back to storage, one for lighting them, and one splitting the making of the land itself into the ground, the dressing the game puts on it, and the dressing each mod puts on it, worst five named. A slow world can then be read as four separate costs rather than one, and the mod responsible named rather than guessed at.

### Making land ahead of time

*what each group does*

Large enough to have a section of its own, see [Pregeneration](07-generating-the-world.md#pregeneration).

### Blocks waiting their turn

*what each group does*

Water spreading, lava cooling and crops growing are all blocks waiting a while before they do something, and the game keeps every one of them in a single heap. Each time a chunk is written it walks that whole heap from end to end looking for the few that belong to it, so the more of them a world has the slower every write becomes, whether or not the chunk being written has any at all. They are sorted by which chunk they sit in and the sorting is thrown away and done again the moment the heap changes or the round moves on, so writing a chunk looks only at the handful about it.

### Growing room for the blocks in a chunk

*what each group does*

A chunk is kept in slices, and each slice holds a list of the kinds of block in it, starting with room for sixteen. Passing sixteen means making a bigger list and copying every one of the four thousand blocks in the slice across, and then again at thirty two, and again at sixty four. Ground with a few sorts of stone and ore in it passes all of those, so it is done four times over for the sake of a little room. It now goes straight to the largest of those sizes the first time it runs out, which is one copying instead of four and costs a few kilobytes a slice that is being used within moments anyway.

### Getting chunks ready to write

*what each group does*

Before a chunk can be written it is turned into the form that goes on the disk, which walks every one of its blocks and looks each one up in a table by name. Ground comes in long runs of the same thing, so the same lookup is done thousands of times over for the same stone, and the answer to the last one is simply kept and used again when the next block is the same. It is not something that can be turned off, since there is nothing to weigh up: the answer is the same either way.

### Writing chunks out

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Setting            | Type        | Default | What it does                                                                                                                                                                                                     |
| ------------------ | ----------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | int, chunks | `100`   | How many finished chunks may be waiting to be written before the writer stops resting a hundredth of a second after each one and simply writes as fast as it can. `0` leaves it resting always, as the game does |

The game writes finished chunks on a thread of its own, one at a time, resting a hundredth of a second after each. That holds it to about a hundred chunks a second no matter how quick the disk is, which is plenty while somebody plays and nowhere near enough while land is being made in bulk, so the unwritten chunks pile up in memory instead. `hurryWritesAbove` says how many may be waiting before it stops resting and simply writes as fast as it can. `100` is the default and matches the point at which the game itself starts holding generation back; `0` leaves it resting always, as the game does. Nothing changes while the number waiting is small, which is every ordinary moment of play.

Each time the tidying runs a line is written for it as it happens, naming which sweeper ran, how long it took, what was held before and after, and how much room the game had at the time. If that room changes it is said so, because the room growing is itself what causes the longest of these pauses: a game started with less room than it ends up needing will stop to grow it, repeatedly, at moments that have nothing to do with what it is doing. Starting it with as much room as it is allowed avoids that entirely.

A last line says how much working scrap was thrown away since the last look, how long the tidying up of it took and how many sweeps that was, and how much of the room it is allowed the game is currently holding. Making land throws away a great deal by its nature, since every chunk is turned into fresh arrays before it is written, and that tidying happens between rounds rather than during them, so it shows up as a hitch rather than as time in any of the counts above.

### Spawn chunks

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Setting            | Type                       | Default | What it does                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | -------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | int, blocks                | `128`   | How far from a world's spawn point, in blocks, chunks are held loaded whether or not anyone is there. B blocks hold `r = (B + 8) / 16` chunks each way from the spawn chunk, `(2r+1)²` in all, and the world prepares `(2r+9)²` chunks around it as it starts. `128` is what the game does, with 289 held and 625 prepared, and `0` holds and prepares none |
| `spawnChunkRadii`  | list of `dimension=blocks` | none    | A radius for one dimension at a time, which overrides `spawnChunkRadius` for the dimensions named                                                                                                                                                                                                                                                           |

The game holds the chunks around a world's spawn point loaded whether or not anyone is there, so mods have somewhere that always ticks. It is 128 blocks in every direction, about 289 chunks, and it is not adjustable in the game. `spawnChunkRadius` sets that distance. `128` is what the game does and is the default, a smaller number keeps a smaller anchor, and `0` holds none at all, so the spawn area unloads like anywhere else. `spawnChunkRadii` sets a radius for one dimension at a time, written as `dimension=blocks`, one per line, and overrides `spawnChunkRadius` for the dimensions named.

Only a dimension that was registered to hold its spawn keeps one, which in the game itself is the overworld alone, the nether and the end never held one, so setting this for them changes nothing. A dimension a mod adds holds one only if that mod asked for it, and a mod that did is often carrying a second 289 chunks a pack never wanted. Whether a world stays loaded at all is a separate thing that this does not touch: a dimension a mod marked as staying loaded still stays loaded at `0`, it simply stops holding chunks. Most mods that use spawn as an anchor want something there rather than 289 chunks of it, so a small number usually keeps them working while a `0` does not.

### Void world

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Setting                           | Type         | Default            | What it does                                                                                                                                                                                        |
| --------------------------------- | ------------ | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean      | `false`            | `true`: generates an empty world with a platform at the spawn point, and stops mobs, animals, structures and everything a mod would otherwise generate there. `false`: the world generates as usual |
| `voidPlatformBlock`               | block        | `minecraft:stone`  | What the platform is made of                                                                                                                                                                        |
| `voidPlatformSize`                | int, blocks  | `9`                | How wide the platform is, rounded down to an odd number so it sits centered on spawn                                                                                                                |
| `voidPlatformHeight`              | int          | `64`               | How high above the bottom of the world the platform sits                                                                                                                                            |
| `voidWorldDimensions`             | list of ints | `0`, the overworld | Which dimensions are emptied. Only the overworld is given a platform                                                                                                                                |
| `voidWorldDimensionsAreBlacklist` | boolean      | `false`            | `true`: the dimensions listed are the ones left alone. `false`: only the dimensions listed are affected                                                                                             |

`voidWorld` generates an empty world with a platform at the spawn point, and stops mobs, animals, structures and everything a mod would otherwise generate there. The platform's block, size and height are `voidPlatformBlock`, `voidPlatformSize` and `voidPlatformHeight`; the size is rounded down to an odd number of blocks so the platform sits centered on spawn. `voidWorldDimensions` chooses which worlds are emptied, the overworld alone by default, and `voidWorldDimensionsAreBlacklist` turns that list into the ones to leave alone. The nether and the end are emptied the same way the overworld is, whether they are the ones this version builds or ones a mod has replaced them with. Only the overworld is given a platform, so a way into an emptied nether or end is something a pack provides itself. An emptied end has no dragon, no crystals and no bedrock fountain either, since the fight that builds them is left unstarted.

### The dragon

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Setting       | Type    | Default | What it does                                                                                                                                                                                                                 |
| ------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`  | `true`: the whole thing happens at all: the dragon, its bar, the crystals, the fountain it stands on, and the respawn a player would start with end crystals. Belongs to the `structures` group. `false`: none of it happens |

`dragonFight` belongs to the `structures` group and decides whether the whole thing happens at all: the dragon, its bar, the crystals, the fountain it stands on, and the respawn a player would start with end crystals. An emptied end leaves it out unless a pack asks for it, and an ordinary end has it unless a pack says otherwise, so `dragonFight` is worth setting either way round.

### Terrain

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Setting                         | Type                | Default                          | What it does                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------------------- | ------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | string              | empty                            | The world type every new world is made with, whatever was chosen on the screen where it was made: `default`, `largebiomes`, `amplified`, `customized`, or one a mod adds. A dedicated server writes it into `server.properties` as `level-type` before the worlds load, unless `level-type` already names one of the `worldTypeExceptions`. Empty leaves the choice to whoever makes the world |
| `worldTypeExceptions`           | list of world types | `flat`, `debug_all_block_states` | The choices `worldType` leaves standing                                                                                                                                                                                                                                                                                                                                                        |
| `worldSeed`                     | string              | empty                            | The seed every new world is made with, written the way it would be typed: a number is used as it is, and anything else is turned into one the way the game does. A dedicated server writes it into `server.properties` as `level-seed` before the worlds load                                                                                                                                  |
| `terrainWorldTypes`             | list of world types | none                             | Which world types the terrain settings are given to at all. Empty means every one                                                                                                                                                                                                                                                                                                              |
| `terrainWorldTypesAreBlacklist` | boolean             | `false`                          | `true`: the world types listed are the ones left alone. `false`: it applies only to the world types listed                                                                                                                                                                                                                                                                                     |

`worldType` decides what kind of world a new world is, whatever was chosen on the screen where it was made, `default`, `largebiomes`, `amplified`, `customized`, or one a mod adds such as `biomesop` or `realistic`. A pack that is built around one world type names it here and every new world is made that way. Empty, the default, leaves the choice to whoever is making the world. A world that already exists keeps the type it was made with, and a name nothing provides is logged and ignored. `worldTypeExceptions` names the choices that are left to stand, flat and the debug world to begin with, since a pack that wants one world type rarely means to take superflat away from someone testing, and whoever makes a world is told in chat, once they are in it, that the pack chose its type. That message is the config file's to decide with `tellWorldType`, not a pack's, so someone playing can turn it off for themselves and no pack can turn it back on. Settings the world was made with are dropped when the type is changed, since they were written for the type that was chosen.

`worldSeed` decides the seed every new world is made with, whatever was typed on the screen where it was made. It is written the same way it would be typed: a number is used as it is, and anything else is turned into a number the way the game turns a word into one, so `Hollow Ridge` and `-4172144997902289642` are both allowed and both always give the same world. Empty, the default, leaves the choice to whoever is making the world. A world that already exists keeps the seed it was made with, so this only ever decides what a new one gets. A pack built around one map names its seed here and every world made with that pack is that map.

`generatorOptions` shapes the overworld itself, sea level, lava oceans and every terrain noise, in the same format the customized world type writes. It is applied to a world as it is created and never afterward, so a world that already exists is left exactly as it was. A world that already carries options of its own keeps them, and the log names the string it used. A dedicated server writes them into `server.properties` as `generator-settings` before the worlds load.

A world type that carries its own settings and never looks at the world's, as Quark's realistic one does, is given the pack's settings merged into its own, so the shape it was built for stays unless a pack asks for something else.

`terrainWorldTypes` names the world types the settings are given to at all, `default`, `customized`, `biomesop`, `realistic` and so on, and `terrainWorldTypesAreBlacklist` turns that into the list to leave alone. Empty, the default, means every world type. A pack that shapes the ordinary world but wants a mod's world type left exactly as that mod made it names it here and is done: nothing is merged, nothing is handed over, and the mod's own customize screen stays open. The names are matched against whatever world type a world was made with, so naming one that nothing here provides simply never matches and costs nothing.

Everything below about Biomes O' Plenty only happens when that mod is installed, since the work is done by compatibility that is only loaded when it is present. Without it there is no `biomesop` world type to pick, and a pack that names one is left with whatever world type the world was actually made with.

On a Biomes O' Plenty world the same settings are turned into the words that mod reads, so a pack does not need a second copy of them. `biomeSize` becomes one of its five sizes, the noise and scale settings pass through as they are, and anything it never reads is left out with a line in the log saying so. That mod reads far less than the customized world type does, and never reads sea level, caves, lakes or the structure switches from its settings at all, so those are handed to it directly instead, and a pack sets them the same way it would for any other world.

Two things it decides for itself. Rivers come out of its own layers and have no setting, so `riverSize` means nothing there. And where oceans, mountains and regions actually sit is its layers too, reachable only through `landScheme`, `tempScheme`, `rainScheme` and `biomeSize`, so a pack shapes that world in that mod's terms rather than the customized world type's. A world of a single biome is still a pack's to make: block every biome and name the one you want as the template's `default`, which works the same on its world type as on any other.

Everything else a pack does, blocking biomes and ores, replacing blocks, flat bedrock, structure placement, its own worldgen, never went through that string at all, and works the same on any world type.

#### The generatorOptions keys

*every key and its default*

`generatorOptions` for the overworld is a JSON object written as an escaped string. A key it leaves out keeps the default listed here. It applies to the `overworld` terrain type of a dimension and to the `customized` world type, and a superflat preset keeps its own format, which this table does not cover.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

The same keys written out as plain JSON, each with its default:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Key                       | Type    | Default   | What it does                                                                                                                                                                                                                                                                                                                                          |
| ------------------------- | ------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | float   | `684.412` | Horizontal scale of the main terrain noise                                                                                                                                                                                                                                                                                                            |
| `heightScale`             | float   | `684.412` | Vertical scale of the main terrain noise                                                                                                                                                                                                                                                                                                              |
| `upperLimitScale`         | float   | `512.0`   | Scale of the noise that caps the terrain from above                                                                                                                                                                                                                                                                                                   |
| `lowerLimitScale`         | float   | `512.0`   | Scale of the noise that floors the terrain from below                                                                                                                                                                                                                                                                                                 |
| `depthNoiseScaleX`        | float   | `200.0`   | Scale of the depth noise along x                                                                                                                                                                                                                                                                                                                      |
| `depthNoiseScaleZ`        | float   | `200.0`   | Scale of the depth noise along z                                                                                                                                                                                                                                                                                                                      |
| `depthNoiseScaleExponent` | float   | `0.5`     | Has no effect: the game's depth noise ignores it, so changing it changes nothing. Kept so a customized world string that carries it is read as written                                                                                                                                                                                                |
| `mainNoiseScaleX`         | float   | `80.0`    | How far the main noise is stretched along x                                                                                                                                                                                                                                                                                                           |
| `mainNoiseScaleY`         | float   | `160.0`   | How far the main noise is stretched along y                                                                                                                                                                                                                                                                                                           |
| `mainNoiseScaleZ`         | float   | `80.0`    | How far the main noise is stretched along z                                                                                                                                                                                                                                                                                                           |
| `baseSize`                | float   | `8.5`     | Base height of the terrain                                                                                                                                                                                                                                                                                                                            |
| `stretchY`                | float   | `12.0`    | How far the terrain is stretched vertically                                                                                                                                                                                                                                                                                                           |
| `seaLevel`                | int     | `63`      | The y level the oceans fill up to                                                                                                                                                                                                                                                                                                                     |
| `useLavaOceans`           | boolean | `false`   | `true`: fills the oceans with lava instead of water. `false`: the oceans fill with water                                                                                                                                                                                                                                                              |
| `oceanFluid`              | string  | empty     | The fluid the oceans, rivers and the fill below sea level are made of: any fluid id, such as `minecraft:lava` or a pack fluid like `mypack:molten_ruby`; it needs a fluid block. Empty uses water, or lava when `useLavaOceans` is true; this key wins over `useLavaOceans`. A fluid that is not loaded is logged and `useLavaOceans` decides instead |
| `useWaterLakes`           | boolean | `true`    | `true`: water lakes generate. `false`: they do not generate                                                                                                                                                                                                                                                                                           |
| `waterLakeChance`         | int     | `4`       | Water lake odds, one in this many; higher is rarer                                                                                                                                                                                                                                                                                                    |
| `useLavaLakes`            | boolean | `true`    | `true`: lava lakes generate. `false`: they do not generate                                                                                                                                                                                                                                                                                            |
| `lavaLakeChance`          | int     | `80`      | Lava lake odds, one in this many; higher is rarer                                                                                                                                                                                                                                                                                                     |
| `useCaves`                | boolean | `true`    | `true`: caves generate. `false`: they do not generate                                                                                                                                                                                                                                                                                                 |
| `useRavines`              | boolean | `true`    | `true`: ravines generate. `false`: they do not generate                                                                                                                                                                                                                                                                                               |
| `useDungeons`             | boolean | `true`    | `true`: dungeons generate. `false`: they do not generate                                                                                                                                                                                                                                                                                              |
| `dungeonChance`           | int     | `8`       | Dungeon attempts per chunk                                                                                                                                                                                                                                                                                                                            |
| `useStrongholds`          | boolean | `true`    | `true`: strongholds generate. `false`: they do not generate                                                                                                                                                                                                                                                                                           |
| `useVillages`             | boolean | `true`    | `true`: villages generate. `false`: they do not generate                                                                                                                                                                                                                                                                                              |
| `useMineShafts`           | boolean | `true`    | `true`: mineshafts generate. `false`: they do not generate                                                                                                                                                                                                                                                                                            |
| `useTemples`              | boolean | `true`    | `true`: temples, igloos and witch huts generate. `false`: they do not generate                                                                                                                                                                                                                                                                        |
| `useMonuments`            | boolean | `true`    | `true`: ocean monuments generate. `false`: they do not generate                                                                                                                                                                                                                                                                                       |
| `useMansions`             | boolean | `true`    | `true`: woodland mansions generate. `false`: they do not generate                                                                                                                                                                                                                                                                                     |
| `biomeDepthWeight`        | float   | `1.0`     | Weight of each biome's own base height                                                                                                                                                                                                                                                                                                                |
| `biomeDepthOffset`        | float   | `0.0`     | Offset added to every biome's base height                                                                                                                                                                                                                                                                                                             |
| `biomeScaleWeight`        | float   | `1.0`     | Weight of each biome's own height variation                                                                                                                                                                                                                                                                                                           |
| `biomeScaleOffset`        | float   | `0.0`     | Offset added to every biome's height variation                                                                                                                                                                                                                                                                                                        |
| `fixedBiome`              | int     | `-1`      | The numeric biome id every column gets; -1 means none                                                                                                                                                                                                                                                                                                 |
| `biomeSize`               | int     | `4`       | Biome size in zoom steps, 4 normally and 6 for large biomes                                                                                                                                                                                                                                                                                           |
| `riverSize`               | int     | `4`       | River size in zoom steps                                                                                                                                                                                                                                                                                                                              |
| `dirtSize`                | int     | `33`      | Dirt: vein size in blocks                                                                                                                                                                                                                                                                                                                             |
| `dirtCount`               | int     | `10`      | Dirt: veins per chunk                                                                                                                                                                                                                                                                                                                                 |
| `dirtMinHeight`           | int     | `0`       | Dirt: lowest y level                                                                                                                                                                                                                                                                                                                                  |
| `dirtMaxHeight`           | int     | `256`     | Dirt: highest y level                                                                                                                                                                                                                                                                                                                                 |
| `gravelSize`              | int     | `33`      | Gravel: vein size in blocks                                                                                                                                                                                                                                                                                                                           |
| `gravelCount`             | int     | `8`       | Gravel: veins per chunk                                                                                                                                                                                                                                                                                                                               |
| `gravelMinHeight`         | int     | `0`       | Gravel: lowest y level                                                                                                                                                                                                                                                                                                                                |
| `gravelMaxHeight`         | int     | `256`     | Gravel: highest y level                                                                                                                                                                                                                                                                                                                               |
| `graniteSize`             | int     | `33`      | Granite: vein size in blocks                                                                                                                                                                                                                                                                                                                          |
| `graniteCount`            | int     | `10`      | Granite: veins per chunk                                                                                                                                                                                                                                                                                                                              |
| `graniteMinHeight`        | int     | `0`       | Granite: lowest y level                                                                                                                                                                                                                                                                                                                               |
| `graniteMaxHeight`        | int     | `80`      | Granite: highest y level                                                                                                                                                                                                                                                                                                                              |
| `dioriteSize`             | int     | `33`      | Diorite: vein size in blocks                                                                                                                                                                                                                                                                                                                          |
| `dioriteCount`            | int     | `10`      | Diorite: veins per chunk                                                                                                                                                                                                                                                                                                                              |
| `dioriteMinHeight`        | int     | `0`       | Diorite: lowest y level                                                                                                                                                                                                                                                                                                                               |
| `dioriteMaxHeight`        | int     | `80`      | Diorite: highest y level                                                                                                                                                                                                                                                                                                                              |
| `andesiteSize`            | int     | `33`      | Andesite: vein size in blocks                                                                                                                                                                                                                                                                                                                         |
| `andesiteCount`           | int     | `10`      | Andesite: veins per chunk                                                                                                                                                                                                                                                                                                                             |
| `andesiteMinHeight`       | int     | `0`       | Andesite: lowest y level                                                                                                                                                                                                                                                                                                                              |
| `andesiteMaxHeight`       | int     | `80`      | Andesite: highest y level                                                                                                                                                                                                                                                                                                                             |
| `coalSize`                | int     | `17`      | Coal: vein size in blocks                                                                                                                                                                                                                                                                                                                             |
| `coalCount`               | int     | `20`      | Coal: veins per chunk                                                                                                                                                                                                                                                                                                                                 |
| `coalMinHeight`           | int     | `0`       | Coal: lowest y level                                                                                                                                                                                                                                                                                                                                  |
| `coalMaxHeight`           | int     | `128`     | Coal: highest y level                                                                                                                                                                                                                                                                                                                                 |
| `ironSize`                | int     | `9`       | Iron: vein size in blocks                                                                                                                                                                                                                                                                                                                             |
| `ironCount`               | int     | `20`      | Iron: veins per chunk                                                                                                                                                                                                                                                                                                                                 |
| `ironMinHeight`           | int     | `0`       | Iron: lowest y level                                                                                                                                                                                                                                                                                                                                  |
| `ironMaxHeight`           | int     | `64`      | Iron: highest y level                                                                                                                                                                                                                                                                                                                                 |
| `goldSize`                | int     | `9`       | Gold: vein size in blocks                                                                                                                                                                                                                                                                                                                             |
| `goldCount`               | int     | `2`       | Gold: veins per chunk                                                                                                                                                                                                                                                                                                                                 |
| `goldMinHeight`           | int     | `0`       | Gold: lowest y level                                                                                                                                                                                                                                                                                                                                  |
| `goldMaxHeight`           | int     | `32`      | Gold: highest y level                                                                                                                                                                                                                                                                                                                                 |
| `redstoneSize`            | int     | `8`       | Redstone: vein size in blocks                                                                                                                                                                                                                                                                                                                         |
| `redstoneCount`           | int     | `8`       | Redstone: veins per chunk                                                                                                                                                                                                                                                                                                                             |
| `redstoneMinHeight`       | int     | `0`       | Redstone: lowest y level                                                                                                                                                                                                                                                                                                                              |
| `redstoneMaxHeight`       | int     | `16`      | Redstone: highest y level                                                                                                                                                                                                                                                                                                                             |
| `diamondSize`             | int     | `8`       | Diamond: vein size in blocks                                                                                                                                                                                                                                                                                                                          |
| `diamondCount`            | int     | `1`       | Diamond: veins per chunk                                                                                                                                                                                                                                                                                                                              |
| `diamondMinHeight`        | int     | `0`       | Diamond: lowest y level                                                                                                                                                                                                                                                                                                                               |
| `diamondMaxHeight`        | int     | `16`      | Diamond: highest y level                                                                                                                                                                                                                                                                                                                              |
| `lapisSize`               | int     | `7`       | Lapis: vein size in blocks                                                                                                                                                                                                                                                                                                                            |
| `lapisCount`              | int     | `1`       | Lapis: veins per chunk                                                                                                                                                                                                                                                                                                                                |
| `lapisCenterHeight`       | int     | `16`      | The y level lapis veins center on                                                                                                                                                                                                                                                                                                                     |
| `lapisSpread`             | int     | `16`      | How far above and below the center lapis veins spread                                                                                                                                                                                                                                                                                                 |

### Server

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` decides this group: the lines of `server.properties` a pack may set, with the game mode, the difficulty and commands on a world opened to LAN. On a dedicated server every value a pack sets here is written into `server.properties` as the server starts, so the file names what is in force, and the ones the server has already read are set on it as well. A single player world takes what an integrated server has, as each row says. Empty, or `-1` for a number, leaves the server's own value, and with `control.server` at `off` every line stays as the server has it.

| Setting                | Type                                                           | Default | What it does                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------- | -------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` or `spectator` | empty   | The mode every new world is started in, applied at creation only in single player. A dedicated server sets every world to its `server.properties` mode at each start, so there the pack's mode is written into `server.properties` (`gamemode` and `hardcore`) before the worlds load. `hardcore` is survival plus the save-wide hardcore flag, and `creative` also enables cheats |
| `worldLanCommands`     | boolean                                                        | `true`  | `true`: a player opening a single player world to LAN may let commands be used by everyone who joins. `false`: grays out the Open to LAN screen's Allow Cheats button and holds it at `false`, and the world is opened without commands however it is asked for, `/publish` included                                                                                               |
| `worldDifficulty`      | list                                                           | none    | Locks the difficulty to `peaceful`, `easy`, `normal` or `hard`. A bare difficulty covers every dimension, and a `dimension=difficulty` line overrides it for that one. A dedicated server writes the overworld's difficulty into `server.properties` as `difficulty`                                                                                                               |
| `worldForceGameMode`   | boolean                                                        | empty   | `true`: a player who joins is put back in the server's game mode every time, the `force-gamemode` line. A single player world opened to LAN takes it too. `false`: a joining player is not put back in the server's game mode                                                                                                                                                      |
| `worldPvp`             | boolean                                                        | empty   | `true`: players can hurt each other, the `pvp` line. A single player world takes it too. `false`: they cannot                                                                                                                                                                                                                                                                      |
| `worldFlight`          | boolean                                                        | empty   | `true`: a player flying in survival is left alone instead of kicked, the `allow-flight` line. A single player world takes it too. `false`: a player flying in survival is kicked                                                                                                                                                                                                   |
| `worldSpawnProtection` | int, -1 or more                                                | `-1`    | How many blocks around the spawn point only operators may build in, the `spawn-protection` line, 0 for none. Only a dedicated server protects its spawn                                                                                                                                                                                                                            |
| `worldNether`          | boolean                                                        | empty   | `true`: the Nether can be entered, the `allow-nether` line. `false`: closes it in a single player world too                                                                                                                                                                                                                                                                        |
| `worldCommandBlocks`   | boolean                                                        | empty   | `true`: command blocks run, the `enable-command-block` line. A single player world runs them already, and `false` stops them there too                                                                                                                                                                                                                                             |
| `worldIdleTimeout`     | int, -1 or more                                                | `-1`    | How many minutes a player may stand idle before being kicked, the `player-idle-timeout` line, 0 for never. A single player world takes it too                                                                                                                                                                                                                                      |
| `worldMotd`            | text                                                           | empty   | The line shown under the server's name in the server list, the `motd` line. A single player world opened to LAN shows it in place of the owner and world name                                                                                                                                                                                                                      |
| `worldMaxSize`         | int, -1 to 29999984                                            | `-1`    | The farthest out, in blocks from the middle, a world border may ever reach, the `max-world-size` line. A single player world takes it too                                                                                                                                                                                                                                          |
| `worldStructures`      | boolean                                                        | empty   | `true`: a new world generates structures, the `generate-structures` line and the Generate Structures choice on the world screen. Only applied to a world as it is created. `false`: a new world generates no structures                                                                                                                                                            |
| `worldSpawnMonsters`   | boolean                                                        | empty   | `true`: hostile mobs spawn, the `spawn-monsters` line. `false`: stops them in a single player world too                                                                                                                                                                                                                                                                            |
| `worldSpawnAnimals`    | boolean                                                        | empty   | `true`: animals spawn, the `spawn-animals` line. `false`: stops them in a single player world too                                                                                                                                                                                                                                                                                  |
| `worldSpawnNpcs`       | boolean                                                        | empty   | `true`: villagers spawn, the `spawn-npcs` line. `false`: stops them in a single player world too                                                                                                                                                                                                                                                                                   |
| `worldViewDistance`    | int, -1 to 32                                                  | `-1`    | How many chunks out a dedicated server sends the world to each player, the `view-distance` line. A single player world follows the render distance instead                                                                                                                                                                                                                         |
| `worldBuildHeight`     | int, -1 to 256                                                 | `-1`    | The highest y a block may be placed at, the `max-build-height` line, rounded to a multiple of 16 between 64 and 256. A single player world takes it too                                                                                                                                                                                                                            |

**`worldGameMode`** (`server` group): `survival`, `hardcore`, `creative`, `adventure` or `spectator`. Applied at world creation only; existing worlds are untouched, and changing mode later is left alone. `hardcore` is survival plus the vanilla save-wide hardcore flag; `creative` also enables cheats, as the create screen's checkbox would. The create screen opens with the mode (and the pack's seed) pre-selected; a player may change it there, but the pack sets it back at creation. `adventure` and `spectator` are not offered on that screen and are applied as the world is made.

**`worldLanCommands`** (`server` group): `true` (default) leaves the Open to LAN screen as vanilla has it. `false` grays out its Allow Cheats button and holds it at off, so a player opening the world to LAN cannot hand commands to everyone who joins. The world is opened without commands on the server side too, whatever asks for them, `/publish` included. It only governs opening to LAN; a dedicated server is not affected.

**`worldDifficulty`** (`server` group): `peaceful`, `easy`, `normal` or `hard`. A bare value covers every dimension; `dimension=difficulty` lines (`-1=hard`) override per dimension. The lock holds against the pause menu. Empty (default) leaves difficulty to the player.

### Logging

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Setting                | Type    | Default | What it does                                                                                                          |
| ---------------------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | boolean | `true`  | `true`: logs the first time each mod and ore type is turned away. `false`: nothing is logged                          |
| `logBlockedBiomes`     | boolean | `true`  | `true`: logs a per-mod count of which biomes were blocked. `false`: nothing is logged                                 |
| `logBlockedGenerators` | boolean | `true`  | `true`: logs the first time each mod and generator is blocked. `false`: nothing is logged                             |
| `logBlockedRecipes`    | boolean | `true`  | `true`: logs a per-mod count of what was blocked. `false`: nothing is logged                                          |
| `logBlockReplacements` | boolean | `true`  | `true`: logs the first time each replacement is made, and a total when a world catches up. `false`: nothing is logged |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` and `logBlockReplacements` each log the first time something is turned away, so you can see what a blocking rule actually caught rather than guessing from what is missing. They are the first thing to turn on when a rule seems to be doing nothing, or too much.

Operators are told in chat when a pack logs errors. The mod config can have them told about warnings as well:

| Option            | Category | Default | What it does                                                                                                                                                     |
| ----------------- | -------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`  | `false` | `true`: operators are also told, once, which packs logged warnings, when they join or as soon as the warning is logged. `false`: they are told about errors only |

### Recipes

*what each group does*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Setting               | Type                         | Default     | What it does                                                                                                                                                                                                                                                                                                                                       |
| --------------------- | ---------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | boolean                      | `false`     | `true`: removes every crafting recipe except those of the mods in `recipeWhitelist`. The whitelist holds only `minecraft` by default, so vanilla recipes stay and every other mod's go; list your own pack's namespace to keep its recipes. CraftTweaker and GroovyScript additions always survive. `false`: crafting recipes are left as they are |
| `recipeWhitelist`     | list of mod ids              | `minecraft` | The mods whose crafting recipes survive                                                                                                                                                                                                                                                                                                            |
| `blockedRecipeMods`   | list of mod ids              | none        | Mods whose crafting recipes are removed outright, whatever the whitelist says                                                                                                                                                                                                                                                                      |
| `blockFurnaceRecipes` | boolean                      | `false`     | `true`: the same for furnace recipes, the mod being read from the item produced. `false`: no furnace recipe is removed                                                                                                                                                                                                                             |
| `furnaceWhitelist`    | list of mod ids              | `minecraft` | The mods whose furnace recipes survive                                                                                                                                                                                                                                                                                                             |
| `blockedFurnaceMods`  | list of mod ids              | none        | Mods whose furnace recipes are removed outright                                                                                                                                                                                                                                                                                                    |
| `recipeMatch`         | `recipe`, `output` or `both` | `recipe`    | Where the mod id is read from when crafting recipes are blocked: the recipe's own name, the item it makes, or either, which blocks when either matches and spares when either is whitelisted                                                                                                                                                       |

`blockRecipes` and `blockFurnaceRecipes` remove everything except the mods in their whitelists. Both whitelists hold only `minecraft` by default, so vanilla recipes stay and every other mod's go; list your own pack's namespace to keep its recipes. CraftTweaker and GroovyScript additions always survive, whatever the whitelist says. The whitelists are `recipeWhitelist` and `furnaceWhitelist`; `blockedRecipeMods` and `blockedFurnaceMods` go the other way and remove a named mod's recipes whatever the whitelist says. `recipeMatch` decides where the mod id is read from when crafting recipes are blocked: `recipe`, the default, uses the recipe's own name, `output` uses the item it makes, and `both` blocks when either matches and spares when either is whitelisted.

#### Reloading recipes

*what each group does*

Recipes are normally read once, at startup. One setting in the mod config lets `/rdplserver reload` run them again:

| Option    | Category | Default | What it does                                                                                                                                                                                             |
| --------- | -------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload` | `false` | `true`: `/rdplserver reload` also reruns crafting recipe, furnace and ore dictionary changes. Recipes another mod or script added are not touched. `false`: a restart is needed for any of these changes |

A file that replaces a whole recipe still needs a restart, and the log names it. Players should relog to see changed recipes in the recipe book and JEI.

A few other things also wait for a restart: an entity type with a `kind`, and a block or item definition with a `container`. The log names each one that was added, changed or removed. Generators run again right after the packs are scanned, and players on a server who have the mod refresh their own side by themselves. With `vanillaClients` on, they do not.

---

[Contents](../../HOWTO.md#english) · [← Previous](09-control-1.md) · [Next →](10-other-mods.md)
