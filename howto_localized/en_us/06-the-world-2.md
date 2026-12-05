[Contents](../../HOWTO.md#english) · [← Previous](06-the-world-1.md) · [Next →](07-generating-the-world.md)

## Cave regions

*the world*

`<namespace>/caveregions/*.json`

The file's path is the region's name, which a worldgen entry then names in `caveRegions`. A bare name there takes that entry's own namespace.

Paints named regions over the underground, the pack counterpart of the game's cave biomes. The underground is divided into rounded cells, `caveRegionCells` blocks wide and `caveRegionCellsY` tall, both `terrain` keys, and each cell rolls one region, or none, by weight. Everything a region does comes deterministically from the seed, so chunks agree with each other without ever writing across a border.

### Region files

*cave regions*

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Key                 | Value                              | Default                                                                                       | What it does                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------- | ---------------------------------- | --------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | int                                | `1`                                                                                           | Share of cells this region wins. `0` switches it off                                                                                                                                                                                                                                                                                                                                               |
| `minHeight`         | int                                | the world floor                                                                               | Bottom of the band the region exists in                                                                                                                                                                                                                                                                                                                                                            |
| `maxHeight`         | int                                | `48`                                                                                          | Top of that band. A cell whose center sits outside the band never picks the region                                                                                                                                                                                                                                                                                                                 |
| `waterLevel`        | int                                | none                                                                                          | Pins the water table inside the region at this height, in place of the aquifers there. It stays below sea level and at least two blocks above the deep lava                                                                                                                                                                                                                                        |
| `skyStone`          | block                              | none                                                                                          | The block of the sky land inside the region, in place of the biome's and the world's `skyStone`                                                                                                                                                                                                                                                                                                    |
| `skyIslands`        | -1.0 to 1.0                        | the biome's                                                                                   | How readily the sky land inside the region gathers into islands, over the biome's and the world's `skyIslands`                                                                                                                                                                                                                                                                                     |
| `skyThickness`      | 0.0 to 8.0                         | the biome's                                                                                   | How solid the sky islands inside the region are, over the biome's and the world's `skyThickness`                                                                                                                                                                                                                                                                                                   |
| `dimensions`        | list of dimension ids              | all                                                                                           | Which dimensions the region appears in, a pack's own included. A region with a `biome` shows it only where biomes are placed by climate: the overworld, the nether and a pack dimension that inherits the overworld's biomes                                                                                                                                                                       |
| `floorCover`        | block                              | none                                                                                          | Replaces the top block of cave floors inside the region                                                                                                                                                                                                                                                                                                                                            |
| `floorChance`       | 0.0 to 1.0                         | `1.0`                                                                                         | How much of the floor gets covered                                                                                                                                                                                                                                                                                                                                                                 |
| `ceilingCover`      | block                              | none                                                                                          | Replaces cave ceiling blocks inside the region                                                                                                                                                                                                                                                                                                                                                     |
| `ceilingChance`     | 0.0 to 1.0                         | `1.0`                                                                                         | How much of the ceiling                                                                                                                                                                                                                                                                                                                                                                            |
| `coverReplace`      | list of blocks                     | the game's base stone, ore, cobblestone, sandstone, terracotta, end stone and obsidian blocks | What the covers may replace. A listed block matches only itself: `minecraft:stone` does not also cover andesite, deepslate or tuff, so list every stone the floor can be                                                                                                                                                                                                                           |
| `spawns`            | list                               | none                                                                                          | Mobs that spawn inside the region, the same entries a biome's `spawns` takes: `entity`, `type` (monster, creature, ambient or water), `weight` (`8`), `min` (`1`) and `max` (`4`) for the group size. A spot that can see the sky is left to the biome, like the covers are                                                                                                                        |
| `keepDefaultSpawns` | boolean                            | `false`                                                                                       | `true`: keep the biome's own spawn list alongside the region's. `false`: the region's list replaces it entirely inside the region                                                                                                                                                                                                                                                                  |
| `structures`        | list                               | none                                                                                          | A structure placed once per region cell, at the cell's heart, snapped to a cave floor, the way the game gives a cave biome its landmark. Entries are `namespace:name` templates, or `{ "structure": "...", "weight": 3 }` to choose between several                                                                                                                                                |
| `structureChance`   | 0.0 to 1.0                         | `1.0`                                                                                         | The chance each cell of the region actually gets its structure                                                                                                                                                                                                                                                                                                                                     |
| `structureLoot`     | `namespace:path`                   | none                                                                                          | The loot table every chest inside a placed structure is filled from the first time it is opened                                                                                                                                                                                                                                                                                                    |
| `respawn`           | object                             | none                                                                                          | Brings the placed structure back after players clear it. [Respawning structures](07-generating-the-world.md#respawning-structures)                                                                                                                                                                                                                                                                 |
| `biome`             | biome name                         | none                                                                                          | The biome the region reports inside its volume, written as a 3D biome. Gives the region its own foliage, grass and water colors, music and ambient sounds, and lets vanilla spawn weighting read it. The surface above is untouched, since only the cells the region occupies are written. Left out, the region keeps whatever biome surrounds it and still lays its covers, structures and spawns |
| `requires`          | list of mod ids or pack namespaces | none                                                                                          | The region is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                       |
| `ambientSound`      | sound name                         | none                                                                                          | A sound played now and then to a player standing inside the region, the way the game's biomes add their own cave sounds. Sent by the server to that player alone                                                                                                                                                                                                                                   |
| `soundChance`       | 0.0 to 1.0                         | `0.0111`                                                                                      | The chance each tick that `ambientSound` plays                                                                                                                                                                                                                                                                                                                                                     |
| `particle`          | particle name                      | none                                                                                          | A particle shown around a player inside the region, one of the game's particles that take no settings of their own, such as `minecraft:dripping_water`, `minecraft:happy_villager` or `minecraft:underwater`. A 1.12.2 name such as `dripWater` is converted with its pack. Only air inside the region shows it                                                                                    |
| `particleChance`    | 0.0 to 1.0                         | `0.00625`                                                                                     | Modern biomes' particle density: about 667 spots within 16 blocks per tick, counted over each 10 tick step, with this share of them showing the particle. The count is capped at 200 spots per 10 ticks, so values above about 0.03 make no difference                                                                                                                                             |

### Cells

*cave regions*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Setting                 | Type        | Default | What it does                                                                                                                                                                                    |
| ----------------------- | ----------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | int, blocks | `128`   | How wide a region cell is                                                                                                                                                                       |
| `caveRegionCellsY`      | int, blocks | `64`    | How tall a region cell is                                                                                                                                                                       |
| `caveRegionPlainWeight` | int         | `4`     | The weight of plain, region-less underground in each cell's roll. Higher leaves more of the underground without any region: with a single region of weight 1, about a fifth of the cells get it |

How much of the underground stays plain is the `caveRegionPlainWeight` `terrain` key, default `4`: with a single region of weight 1, about a fifth of the cells get the region. Covers apply under a roof, so a region reaching above ground never shows on the surface. Covers work in every cave, whichever generator carved it.

### Features in a region

*cave regions*

Features tie in through two keys on ordinary [worldgen entries](07-generating-the-world.md#worldgen-entries). `caveRegions` lists the regions an entry may generate in, checked at the placed position, so mushrooms, crystals or anything else appear only inside their region. `snap` first moves each attempt vertically to the nearest cave surface: `floor` for things that stand, `ceiling` for things that hang. A dripstone-like region needs no new shapes:

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

The `replace` of `minecraft:air` matters: what a placed shape writes over is checked against `replace`, whose default is stone, so anything built into open cave space needs air listed. The same entry with `"snap": "floor"` and no `hanging` grows the stalagmites to match. The region filter works with every placed shape; `belt` and `field` place by their own rules and ignore it.

---

[Contents](../../HOWTO.md#english) · [← Previous](06-the-world-1.md) · [Next →](07-generating-the-world.md)
