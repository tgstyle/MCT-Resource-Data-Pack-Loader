[Contents](../../HOWTO.md#english) · [← Previous](02-how-packs-work.md) · [Next →](03-blocks-and-items-2.md)

# Blocks and items

## Blocks

*blocks and items*

`<namespace>/blocks/*.json`

Each key inside `variants` is a block, registered under the pack's namespace: a file holding `ruby_ore` and `deep_ruby_ore` registers `mypack:ruby_ore` and `mypack:deep_ruby_ore`, sharing every setting the file writes outside `variants`. The file's own name is only a grouping.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Types

*blocks*

| Type         | What you get                                                                                                                                                                                                                                          |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | A plain block. Used when `type` is missing                                                                                                                                                                                                            |
| `ore`        | Drops something other than itself, with fortune and silk touch                                                                                                                                                                                        |
| `falling`    | Falls like sand or gravel                                                                                                                                                                                                                             |
| `slab`       | Bottom, top and double, and two of them merge in hand                                                                                                                                                                                                 |
| `stairs`     | Corners and slopes handled for you                                                                                                                                                                                                                    |
| `fence`      | Connects to its neighbors, and to fences from other mods                                                                                                                                                                                              |
| `pane`       | Connects like glass panes                                                                                                                                                                                                                             |
| `wall`       | Connects like cobblestone walls, with the post shape                                                                                                                                                                                                  |
| `door`       | Two blocks tall, opens by hand and answers to redstone                                                                                                                                                                                                |
| `trapdoor`   | A hinged flap on the top or bottom of a block, opened by hand or by redstone                                                                                                                                                                          |
| `fence_gate` | A gate in a fence line, opened by hand or by redstone, and lowered where it meets a wall                                                                                                                                                              |
| `banner`     | A banner on a post or against a wall, sixteen standing rotations, carrying your own design                                                                                                                                                            |
| `ladder`     | Climbable, placed against a wall                                                                                                                                                                                                                      |
| `torch`      | Wall and floor placement, with a particle. Gives off the variant's `light` as written, so a torch at `0` gives none                                                                                                                                   |
| `portway`    | Adds itself to the list of stops of whoever uses it and opens a menu to travel to any of them, with optional limits, costs and gates. One or two blocks high, and it can face the player. Has a block entity                                          |
| `bell`       | A bell like the one the game's villages have: rings when used on its side, by redstone or when a projectile strikes it, swings in its frame, and makes nearby raiders glow. Its blockstate carries the facing and how it hangs                        |
| `log`        | Rotates to the face you place it against, and carries the `minecraft:logs` tag so tree felling and Blast Plaster treat it as a trunk                                                                                                                  |
| `pillar`     | Rotates to the face you place it against like `log`, but does not carry the `minecraft:logs` tag, so tree felling and Blast Plaster leave it alone                                                                                                    |
| `carpet`     | A thin layer one sixteenth of a block tall, like vanilla carpet. It cannot be placed over air, and breaks and drops when the block under it goes                                                                                                      |
| `leaves`     | Decays, shears, tints and drops a sapling, and carries the `minecraft:leaves` tag. Left `opaque`, they draw solid, like fast leaves; set `"opaque": false` to see through them                                                                        |
| `sapling`    | Grows into a tree or into one of your structures                                                                                                                                                                                                      |
| `crop`       | Grows through stages, drops a seed and a produce item, wheat seeds and wheat for whichever the file leaves out; with `tall`, several blocks tall                                                                                                      |
| `flower`     | A one-block plant standing on soil; with `tall`, several blocks tall, placed whole                                                                                                                                                                    |
| `cane`       | Grows upward in a column, like reeds or cactus                                                                                                                                                                                                        |
| `vine`       | Climbs and hangs on the sides of blocks. With `growth` it grows down to `maxHeight` and, with `spread`, reaches sideways onto neighboring walls; without it, it stays as placed                                                                       |
| `portal`     | Sends whatever walks in to another dimension                                                                                                                                                                                                          |
| `container`  | Holds an inventory a player can open, of any size, and can fill itself from a loot table the first time it is opened. Draws as an ordinary block or as a chest, whichever the pack asks for. Without a `container` object it holds three rows of nine |

### File keys

*blocks*

| Key                             | Required                              | Value                                                     | Default                                                                                                      | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | ------------------------------------- | --------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | yes, unless `compressable` names `of` | object of variant name to variant                         |                                                                                                              | One block per entry. The key is its registry name, and names its blockstate, its models, its textures and its lang key                                                                                                                                                                                                                                                                                                                                    |
| `type`                          | no                                    | one of the types above                                    | `basic`                                                                                                      | Which shape the block takes                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `material`                      | no                                    | one of the [block materials](11-reference.md#value-lists) | `rock`; `banner`: `wood`                                                                                     | The block does what that material did on 1.12.2: whether it drops anything when broken by hand, how pistons treat it, whether lava sets it alight, whether flowing liquid washes it away and whether a placed block replaces it. A `log` is always `wood`, `leaves` always `leaves`, a `vine` `vine`, a `torch` or `ladder` `circuits`, a `crop` `plants`, and `stairs` and a `wall` behave as their `modelBlock`                                         |
| `soundType`                     | no                                    | one of the [sound types](11-reference.md#value-lists)     | `stone`; `wood` for a `log`, `plant` for `leaves` and a `crop`, the `modelBlock`'s for `stairs` and a `wall` | Footsteps, breaking and placing                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `mapColor`                      | no                                    | one of the [map colors](11-reference.md#value-lists)      | from the material                                                                                            | How it looks on a map                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `harvestTool`                   | no                                    | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                | `pickaxe`                                                                                                    | Which tool harvests it, written into the game's `mineable` tags for you; `sword` goes into `resourcedatapackloader:mineable/sword`, which a pack's own `sword` tools mine. For drops it matters only on a material that needs a tool. As on 1.12.2, a pickaxe also mines `rock`, `iron` and `anvil` at full speed, and an axe `wood`, `plants` and `vine`. Any other name, such as `shears`, is logged and left out                                       |
| `harvestToolLevel`              | no                                    | 0 to 4                                                    | `0`                                                                                                          | 0 wood, 1 stone, 2 iron, 3 diamond, 4 netherite, written into the `needs_*_tool` tags for you. A `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` or `wall` block ignores it and takes the variant's `harvestLevel`, as on 1.12.2                                                                                                                                                                                         |
| `silkHarvest`                   | no                                    | boolean                                                   | `true`                                                                                                       | Whether silk touch returns the block itself. `true`: it does. `false`: it does not, and the block drops as it does without silk touch                                                                                                                                                                                                                                                                                                                     |
| `opensWith`                     | no                                    | item id                                                   | none                                                                                                         | Makes the block a lockbox: breaking it drops the block itself, and right-clicking with the named item consumes one, plays the block's break sound, pays out the variant's `drops` list and removes the block. Any other click shows the action-bar line `block.<pack>.<block>.locked` from the lang files                                                                                                                                                 |
| `openSound`                     | no                                    | sound name                                                | the break sound                                                                                              | What a lockbox plays when opened instead of its break sound. A 1.12.2 name still reads, see [sound names](11-reference.md#value-lists)                                                                                                                                                                                                                                                                                                                    |
| `expDrop`                       | no                                    | object with `min` and `max`                               | none                                                                                                         | Experience dropped when a player breaks the block, or a pack mob that collects experience digs it; pistons, water and explosions drop none. Silk Touch takes it away only when `silkHarvest` is `true`                                                                                                                                                                                                                                                    |
| `creativeTab`                   | no                                    | tab name                                                  | none                                                                                                         | The tab it appears in, see [Creative tabs](03-blocks-and-items-2.md#creative-tabs)                                                                                                                                                                                                                                                                                                                                                                        |
| `renderLayer`                   | no                                    | `solid`, `cutout`, `cutout_mipped`, `translucent`         | to suit the type                                                                                             | How it is drawn. By default `cutout_mipped` for `pane` and `leaves`, `cutout` for `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` and `bell`, `translucent` for `portal`, otherwise `solid` (or `cutout` when `opaque` is false). This also applies to a model you supply yourself; a value you set wins                                                                                                               |
| `opaque`                        | no                                    | boolean                                                   | `true`                                                                                                       | `true`: it blocks sight and light entirely. `false`: it does not. The default is `false` for a container with a chest model; also for `sapling`, `flower`, `crop`, `cane` and `vine`                                                                                                                                                                                                                                                                      |
| `fullCube`                      | no                                    | boolean                                                   | same as `opaque`                                                                                             | `true`: it fills its whole space. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                    |
| `lightOpacity`                  | no                                    | 0 to 255                                                  | `255` when opaque, else `0`                                                                                  | How much light it absorbs: 15 or more stops all of it, and `0` lets sunlight straight through. A `slab` keeps the game's own, and a chest-model container lets light through                                                                                                                                                                                                                                                                              |
| `slipperiness`                  | no                                    | float                                                     | `0.6`                                                                                                        | Ice is `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `flammability`                  | no                                    | int                                                       | `0`                                                                                                          | How readily fire consumes it                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `fireSpread`                    | no                                    | int                                                       | `0`                                                                                                          | How readily fire spreads from it                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `enchantPower`                  | no                                    | number, 0 to 15                                           | `0`                                                                                                          | How much this block adds to an enchanting table's power when it stands in the ring around the table, as bookshelves do. A bookshelf is `1`; the table reads at most 15 power in all                                                                                                                                                                                                                                                                       |
| `explosionResistanceDivisor`    | no                                    | float                                                     | `1.0`                                                                                                        | Divides each variant's `resistance` against explosions                                                                                                                                                                                                                                                                                                                                                                                                    |
| `modelBlock`                    | no                                    | block name                                                | `minecraft:stone`                                                                                            | Block whose model is borrowed when yours ships no texture and no model of its own                                                                                                                                                                                                                                                                                                                                                                         |
| `itemModel`                     | no                                    | `state`, `item`                                           | `state`                                                                                                      | `state` follows the blockstate, `item` looks for its own file, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                  |
| `tint`                          | no                                    | `biome`, `none`, or a hex color                           | none                                                                                                         | Needs a `tintindex` in the model to show                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `plantTypes`                    | no                                    | list of [plant types](11-reference.md#value-lists)        | none                                                                                                         | What can be planted on it                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `needsOxygen`                   | no                                    | `true`, `false`                                           | `true`                                                                                                       | true by default; false keeps the block alive on Ad Astra planets with no oxygen                                                                                                                                                                                                                                                                                                                                                                           |
| `behavesAs`                     | no                                    | list of `till`, `path`, `bush`, `animals`                 | none                                                                                                         | Vanilla behaviors to take on                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `blocksSpawns`                  | no                                    | object with `radius`, `mobs`, `entities`                  | none                                                                                                         | Natural mob spawns within `radius` of this block are stopped. See [Spawn and weather shields](#spawn-and-weather-shields)                                                                                                                                                                                                                                                                                                                                 |
| `blocksWeather`                 | no                                    | object with `radius`                                      | none                                                                                                         | Rain and snow stop in the columns within `radius` of this block. See [Spawn and weather shields](#spawn-and-weather-shields)                                                                                                                                                                                                                                                                                                                              |
| `bounds`                        | no                                    | list of six numbers, 0 to 1                               | full block                                                                                                   | The outline you aim at, as `[x1, y1, z1, x2, y2, z2]`, and the collision box too unless `collision` sets its own                                                                                                                                                                                                                                                                                                                                          |
| `collision`                     | no                                    | `false`, or a list of six numbers, 0 to 1                 | the block's own                                                                                              | What entities bump into and stand on, as `[x1, y1, z1, x2, y2, z2]`. `false`: they pass straight through. A box or value that is not valid is logged and ignored                                                                                                                                                                                                                                                                                          |
| `speedFactor`                   | no                                    | number, 0 or more                                         | `1`                                                                                                          | Each tick an entity spends on the block, its speed is multiplied by this. Below `1` slows it, above `1` speeds it up                                                                                                                                                                                                                                                                                                                                      |
| `jumpFactor`                    | no                                    | number, 0 or more                                         | `1`                                                                                                          | Multiplies the jump of a mob or player jumping off the block. `0` stops jumping                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`                      | no                                    | list of mod ids or pack namespaces                        | none                                                                                                         | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                |
| `particle`                      | torch only                            | `none`, `flame`, `colored`                                | `flame`                                                                                                      | The particle above a torch                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `particleColor`                 | torch only                            | hex color                                                 | `FFFFFF`                                                                                                     | Used when `particle` is `colored`                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `smoke`                         | torch only                            | boolean                                                   | `true`                                                                                                       | `true`: it smokes. `false`: it does not                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `leafSapling`                   | leaves only                           | block name                                                | none                                                                                                         | The sapling they drop                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `leafSaplingChance`             | leaves only                           | int                                                       | `5`                                                                                                          | Percent chance, 0 to 100, that a broken leaf drops the sapling. Higher drops it more often, and each Fortune level adds 2.                                                                                                                                                                                                                                                                                                                                |
| `seed`                          | crop only                             | item name                                                 | `minecraft:wheat_seeds`                                                                                      | The item that plants it, and what an unripe crop drops                                                                                                                                                                                                                                                                                                                                                                                                    |
| `produce`                       | crop only                             | item name                                                 | `minecraft:wheat`                                                                                            | What harvesting yields                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `maxAge`                        | crop only                             | int                                                       | `7`                                                                                                          | How many growth stages                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `growth`                        | plants only                           | object                                                    | none                                                                                                         | See [Growth](#growth)                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tall`                          | crop, flower                          | object                                                    | none                                                                                                         | Several blocks tall. See [Tall plants](#tall-plants)                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sapling`                       | sapling only                          | object                                                    | none                                                                                                         | See [Saplings](#saplings)                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `portal`                        | portal only                           | object                                                    | none                                                                                                         | See [Portals and gates](06-the-world-1.md#portals-and-gates)                                                                                                                                                                                                                                                                                                                                                                                              |
| `container`                     | container only                        | object                                                    | none                                                                                                         | See [Containers](#containers)                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`                       | portway only                          | object                                                    | none                                                                                                         | See [Portways](#portways)                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `bell`                          | bell only                             | object                                                    | none                                                                                                         | See [Bells](#bells)                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tagged`                        | no                                    | `true` or `false`                                         | `true`                                                                                                       | Only for `log`: `false` leaves the block out of the `minecraft:logs` tag, which is what `pillar` does                                                                                                                                                                                                                                                                                                                                                     |
| `weight`                        | no                                    | number from 0 up                                          | none                                                                                                         | Carried weight of the block's item, in the weights files' unit. Beats every weights file entry. See [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                                                                                                                                                                                                                            |
| `contactDamage`                 | no                                    | object                                                    | none                                                                                                         | Hurts living creatures that stand on the block, like vanilla magma does: `amount` damage (`1.0`, 0 and up) of `damageType` (`hot_floor`) every `every` ticks (`20`, at least 1). Fluids use their `creatures` keys instead                                                                                                                                                                                                                                |
| `contactDamage.skipsFireImmune` | no                                    | boolean                                                   | `true`                                                                                                       | `true` spares a fire-immune creature the damage. `false` hurts it too                                                                                                                                                                                                                                                                                                                                                                                     |
| `contactDamage.sneakSafe`       | no                                    | boolean                                                   | `false`                                                                                                      | `true` spares a sneaking player the damage. `false` hurts them too                                                                                                                                                                                                                                                                                                                                                                                        |
| `randomTick`                    | no                                    | object                                                    | none                                                                                                         | The block turns into another block on its own random tick. `becomes` is the block state it turns into (required), `chance` is the odds per random tick (`0` to `1`, default `1`), `sound` is a sound played at the block when it turns (default none). Needs the world's `randomTickSpeed` above 0. Plain blocks and the types built on them, not plants, fluids or other types with their own tick. A block with `spreadsOnto` keeps spreading as before |
| `detector`                      | no                                    | name, such as `gate_sensor`                               | none                                                                                                         | Makes the block report redstone changes. It gets a `powered` block state, which turns on and off as redstone power reaches and leaves it, and fires a `detector_change` event. Works on `basic`, `ore` and `container` blocks only. Otherwise RDPL logs an error and ignores `detector`                                                                                                                                                                   |
| `detectorOnPlace`               | no                                    | boolean                                                   | `false`                                                                                                      | Only with `detector`. `true`: placing the block also fires `detector_change`, whether it is powered or not. `false`: it fires only when its power changes later                                                                                                                                                                                                                                                                                           |

A block with `detector` reports redstone changes to scripts, as a [`detector_change` event](09-control-1.md#script-events). Its `powered` state is saved with the world, so a restart loses nothing. Both states draw with the variant the blockstate file already names, and the model is the same for each, so the blockstate needs no `powered` variants. A detector placed beside power records it as powered without firing, unless `detectorOnPlace` is `true`. Adding `detector` to blocks already placed loads them unpowered, and they report at their next neighbor update. Removing `detector` from a pack loads every detector as the plain block, without its `powered` state.

### Compressed layers

*blocks*

`compressable` stacks layers on the first variant of a block file. That variant is layer 0, and only one set of layers is made per file. Layer n is its own block `<name>_compressed_<n>`, with n from 1 to 20. Hardness and resistance grow with each layer, each layer drops itself, and tool and sound come from the base.

Each layer also gets the item and block tag `c:compressed/<name>/<n>x`, and a texture that is darker than the one below with a growing frame. A base that burns gives each layer ten times the burn time of the layer below. Burn time stops at 2147483647.

A `container` block or a block with a `detector` cannot be the base, since the layers are plain blocks without either. RDPL logs an error and makes no layers for it.

A file with no block of its own can compress an item instead, with `item`. Layer 0 is then a block RDPL makes, `<name>_compressed_0`: nine of the item craft it, and it crafts back into nine. Its texture is the item's own on a backdrop of the item's color, darkened. As in Additional Compression, layer 0 has hardness 6 and burns ten times as long as one item, and the tags start at `1x` for layer 0.

To draw the layers yourself, ship a PNG where RDPL would draw one: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, where `<namespace>` is the file's namespace and `<n>` is the layer number. RDPL draws only the layers your packs don't ship, so you can replace one layer or all of them. To keep RDPL's darkening and frame but start from a different picture, give the file a `texture` instead, and every layer is built from it.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| Key       | Required                           | Value                              | Default          | What it does                                                                                                                                                                                                                                                          |
| --------- | ---------------------------------- | ---------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | yes                                | 1 to 20                            |                  | How many layers to build on top of layer 0. Lowering it later keeps placed blocks; the ids of removed layers are read as the highest layer left                                                                                                                       |
| `of`      | only without `variants` and `item` | `id`, e.g. `minecraft:cobblestone` | none             | The block to compress in a file with no `variants`: another mod's block, a vanilla one or a block a pack defines                                                                                                                                                      |
| `item`    | only without `variants` and `of`   | `id`, e.g. `minecraft:flint`       | none             | The item to compress in a file with no `variants`: another mod's item or a vanilla one. Layer 0 is a block RDPL makes from nine of it                                                                                                                                 |
| `texture` | no                                 | texture path                       | the base's model | The base texture the layers are built from, used in place of the one RDPL reads from the base's or the item's model                                                                                                                                                   |
| `recipes` | no                                 | boolean                            | `true`           | `true` adds the recipes `<name>_compress_<n>` and `<name>_decompress_<n>`: nine of layer n-1 shaped 3x3 into one of layer n, and one back into nine. For an `item`, `_compress_0` and `_decompress_0` turn nine items into layer 0 and back. `false` adds neither set |

### Variant keys

*blocks*

| Key             | Required    | Value                                | Default      | What it does                                                                                                                                                                                       |
| --------------- | ----------- | ------------------------------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | no          | float                                | `1.0`        | How long it takes to break. Obsidian is `50`, `-1` is unbreakable                                                                                                                                  |
| `resistance`    | no          | float                                | `5.0`        | Blast resistance as 1.12.2 reads it: the block keeps three fifths of the figure, so `10` gives stone's `6`                                                                                         |
| `light`         | no          | 0 to 15                              | `0`          | Light emitted                                                                                                                                                                                      |
| `harvestLevel`  | no          | 0 to 4                               | `0`          | The tool tier of a `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` or `wall` block, in place of the file's `harvestToolLevel`. Other types go by the file's value |
| `rarity`        | no          | `common`, `uncommon`, `rare`, `epic` | `common`     | Name color in the tooltip                                                                                                                                                                          |
| `maxSize`       | no          | 1 to 64                              | `64`         | Stack size                                                                                                                                                                                         |
| `tags`          | no          | list of tag ids                      | none         | Block and item tags this variant is written into, such as `forge:ores/ruby` on 1.20.1 or `c:ores/ruby` on 1.21.1. The tag files are generated for you                                              |
| `drops`         | no          | list of drops                        | drops itself | What breaking it yields                                                                                                                                                                            |
| `contactDamage` | no          | object                               | the file's   | Replaces the file's `contactDamage` for this variant; `{ "amount": 0 }` turns it off                                                                                                               |
| `container`     | no          | object with `rows` and `columns`     | the file's   | On a container block, this variant's own size. See [Containers](#containers)                                                                                                                       |
| `portal`        | portal only | object                               | the file's   | This variant's own portal in place of the file's, written as in [Portals and gates](06-the-world-1.md#portals-and-gates). The file still needs one of its own                                      |

**Names are permanent.** A variant's key is written into every saved world that contains it. Renaming one later turns placed blocks into air, unless a [registry rename](02-how-packs-work.md#registry-renames) maps the old name to the new. A file may hold as many variants as it likes; each is a block of its own, and a `meta` key from a 1.12.2 pack is ignored with a note in the log.

### Drops

*blocks*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Key           | Required       | Value              | Default                                    | What it does                                                                                                                                                                                                                                                                 |
| ------------- | -------------- | ------------------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | one of the two | block or item name |                                            | What is dropped                                                                                                                                                                                                                                                              |
| `entity`      | one of the two | entity name        |                                            | An entity let out when the block breaks, instead of an item                                                                                                                                                                                                                  |
| `amount`      | no             | int or range       | `1`                                        | How many                                                                                                                                                                                                                                                                     |
| `chance`      | no             | 0 to 100           | `100`, or `0` when `guaranteed` is `false` | How often the drop happens at all                                                                                                                                                                                                                                            |
| `weight`      | no             | int                | `0`                                        | Above zero, the entry joins a pool that yields exactly one drop. See below                                                                                                                                                                                                   |
| `bonusChance` | no             | list of ints       | none                                       | List of percent chances, one per Fortune level starting with no Fortune. Each is the chance the drop comes out once more, the same amount again, rolled on the same dice as `chance`, so it never adds more than one extra. The last entry also covers higher Fortune levels |
| `guaranteed`  | no             | boolean            | `true`                                     | Legacy shorthand for `chance`. `true` is `100`, `false` is `0`                                                                                                                                                                                                               |

Every entry with no `weight` is decided on its own, so a block with three of them can drop all three, or none. Give entries a `weight` and they stop being independent: they form one pool, exactly one of which is chosen each time the block breaks, the odds in proportion to the weights. Above, diamond and emerald share a pool at one to four, so one of the two always comes out and it is emerald four times in five, while the ruby and the coal are decided separately and the silverfish is its own thing again. Items and entities pool separately, so a weighted item and a weighted entity do not compete.

An entry naming an `entity` lets one out where the block stood, facing a random way, and a mob is given its usual spawn treatment for the local difficulty, so it arrives with the equipment and the effects it would have had. `amount` decides how many, `chance` how often, `weight` puts it in the entity pool. It happens as the block breaks, however it broke, so an explosion or a piston sets them loose the same as a pickaxe does. `bonusChance` and fortune mean nothing to an entity and are ignored.

A drop naming both a `block` and an `entity` uses the entity and says so in the log.

The drops are written into a generated loot table, `loot_tables/blocks/<name>.json` under the pack's namespace, unless the pack ships one of its own at that path, in which case the pack's file is what the block uses and `drops` is not read.

### Growth

*blocks*

For `crop`, `flower`, `cane` and `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Key               | Required | Value                            | Default          | What it does                                                                                                                                                                                                                                                                                                         |
| ----------------- | -------- | -------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | no       | int, or `{ "min": 0, "max": 2 }` | `1`              | Crop only. How many crop items a fully grown crop drops, rolled on each harvest. A `min` of 0 can drop nothing. Seeds are unchanged. With `tall` and `produceFrom: all`, each ripe part rolls it too                                                                                                                 |
| `stages`          | no       | int                              | `16`             | Growth stages before it is done. A vine tries to grow on one random tick in this many                                                                                                                                                                                                                                |
| `spread`          | no       | int                              | `0`              | Vine only. `0` or `1` turns sideways spreading off. Above that, a vine spreads one block sideways only while fewer than this many of the same vine, itself included, stand within two blocks sideways and one up or down of it, so a higher number lets it grow denser. It never reaches further than the next block |
| `maxHeight`       | no       | int                              | `3`              | Cane and vine. How tall the column grows, or how far a vine hangs down; a vine at `1` neither grows nor spreads                                                                                                                                                                                                      |
| `soil`            | no       | list of block names              | the type's usual | What it stands on                                                                                                                                                                                                                                                                                                    |
| `drop`            | no       | item name                        | none             | Cane and vine. What it drops when broken; a flower drops itself                                                                                                                                                                                                                                                      |
| `dropCount`       | no       | int                              | `1`              | Cane and vine. How many                                                                                                                                                                                                                                                                                              |
| `needsSky`        | no       | boolean                          | `false`          | `true`: only grows where the sky is visible. `false`: the sky is not needed                                                                                                                                                                                                                                          |
| `needsWater`      | no       | boolean                          | `false`          | `true`: only grows near water. `false`: water is not needed                                                                                                                                                                                                                                                          |
| `waterRange`      | no       | int                              | `1`              | How far that water may be                                                                                                                                                                                                                                                                                            |
| `damage`          | no       | boolean                          | `false`          | `true`: hurts whatever touches it. `false`: it does not                                                                                                                                                                                                                                                              |
| `damageAmount`    | no       | float, half hearts               | `1.0`            | How much it hurts                                                                                                                                                                                                                                                                                                    |
| `breaksNeighbors` | no       | boolean                          | `false`          | `true`: breaks blocks placed beside it, like cactus. `false`: it does not                                                                                                                                                                                                                                            |

### Tall plants

*blocks*

A `tall` object makes a crop or a flower several blocks tall. A crop grows up through its parts as it ages, and a flower is placed whole, like a vanilla double plant.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Key           | Required | Value                                                               | Default                                 | What it does                                                                                                                                                                                                                                                                                |
| ------------- | -------- | ------------------------------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | no       | object                                                              | none                                    | Present: the plant is `parts` blocks tall when grown. Absent: it is one block                                                                                                                                                                                                               |
| `parts`       | no       | int `2` to `4`                                                      | `3`                                     | Blocks tall. Registers `<name>_part1` up to `<name>_part<parts - 1>` beside the base. A value outside the range is cut to it                                                                                                                                                                |
| `rise`        | no       | list of `parts - 1` ints, each `1` to `maxAge`, strictly increasing | `ceil(maxAge * n / parts)` for part `n` | Crop only. The base age at which part `n` appears. A bad list is an error in the log and the default is used                                                                                                                                                                                |
| `produceFrom` | no       | `base` or `all`                                                     | `base`                                  | Crop only. `base`: only the base drops produce and seeds, and the parts drop nothing. `all`: every part that is fully grown also drops one produce                                                                                                                                          |
| `regrow`      | no       | boolean                                                             | `false`                                 | Crop only. `false`: breaking any part destroys the whole plant. `true`: breaking part `n` above the base removes parts `n` and up and sets the base age to `rise[n-1] - 1`, so they grow again. A cut never breaks the base, so pair it with `produceFrom: all` or the cut gives no produce |

`opaque: false` is required, since a content crop without it pops off on its own, and the parts read the same block file. `seed` and `produce` keep their meaning, and `growth.soil` and the seed item's `soil` still decide what the base stands on. The parts need no soil and no light.

**Each type reacts to `tall` in its own way.**

| Type                      | With `tall`                                                                                                                                                                                                                  |
| ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | The parts rise with the base's age, at the ages in `rise`                                                                                                                                                                    |
| `flower`                  | Every part is placed at once, and `rise`, `regrow` and `produceFrom` are ignored with a warning in the log. Placing needs free blocks above, as for a vanilla double plant, or the placing fails. The base's item drops once |
| `cane`, `vine`, `sapling` | Not supported: `tall` is ignored with a warning. A cane and a vine already grow a column to `growth.maxHeight`, and a sapling grows into its tree                                                                            |

**How a crop grows.** Only the base ticks and takes light, soil and growth from the environment as it does without `tall`. When its age changes, from a tick or from bone meal, it stops below the first part whose block above is taken, and tries again on later ticks. Each part is then set or placed with the base's age once the base reaches its `rise` age. A part lost to a chunk edge or a command returns on the base's next tick. A base placed by worldgen or a command at a grown age gets its parts the same way.

**How it breaks.** A part stands only on the base or on the part below it. Breaking anything under a part drops it, for any cause, and each part drops by its own rule once. With `regrow` `false`, a player breaking a part also breaks the base; a part lost any other way is grown back by the base. Creative breaking drops nothing. Bone meal used on any part works the base.

**Box and look.** No part has collision. The base keeps vanilla's crop box by age until its first `rise` age, then it is a full block, and a part is a full block inset by two pixels each side. Pick block on a part gives the seed, or the base's item on a flower. The parts are blocks of their own, and their blockstates and models are generated from the textures named in [Models, blockstates and textures](#models-blockstates-and-textures): `<name>_part<n>_stage<age>` for a crop, drawn by `age`, and `<name>_part<n>` for a flower, each falling back to the base's texture. Draw the stalk on the base and the middle parts and the ear on the top.

### Spreading

*blocks*

For `basic` and `ore` blocks. A block that names the blocks it spreads onto behaves like grass spreading onto dirt.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Key           | Required | Value               | Default | What it does                                                     |
| ------------- | -------- | ------------------- | ------- | ---------------------------------------------------------------- |
| `spreadsOnto` | no       | list of block names | none    | Blocks it spreads onto. The first one is what it turns back into |

The block takes random ticks and follows vanilla grass. Where the light above it is 9 or more, it makes four tries per tick at a random spot up to one block to each side and from three blocks below to one above. The spot turns into this block if it is a listed block, the light above the spot is 4 or more and the block above it blocks no more than 2 light. Where the light above it is under 4 and the block above it blocks more than 2 light, it turns back into the first listed block. `minecraft:dirt` is plain dirt only, and `minecraft:coarse_dirt` is coarse dirt.

### Saplings

*blocks*

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
    "structure": "mypack:ruby_tree"
  }
}
```

A `structure` replaces the generated tree with one of your templates, which is the way to build something a generator cannot, and nothing else in the block needs writing. Name several under `structures` instead and the sapling picks one every time it grows, so a wood is not the same tree over and over:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| Key          | Required | Value               | Default                | What it does                                                                                                                                                                        |
| ------------ | -------- | ------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | no       | list of block names | none                   | What it will grow on                                                                                                                                                                |
| `stages`     | no       | int                 | `2`                    | Growth stages before it becomes a tree                                                                                                                                              |
| `chance`     | no       | int                 | `7`                    | One in N per random tick                                                                                                                                                            |
| `light`      | no       | 0 to 15             | `9`                    | Light level needed                                                                                                                                                                  |
| `log`        | no       | block name          | `minecraft:oak_log`    | Trunk block                                                                                                                                                                         |
| `leaves`     | no       | block name          | `minecraft:oak_leaves` | Leaf block                                                                                                                                                                          |
| `height`     | no       | int                 | `4`                    | Trunk height                                                                                                                                                                        |
| `vines`      | no       | boolean             | `false`                | `true`: hang vines from the leaves. `false`: no vines hang                                                                                                                          |
| `structure`  | no       | `namespace:name`    | none                   | Grow into this template instead of a generated tree                                                                                                                                 |
| `structures` | no       | list                | none                   | Several templates to grow into, one chosen each time it grows. Each entry is `{ "structure": "namespace:name", "weight": 3 }`, or a bare name for equal odds. Overrides `structure` |

**Growing trees.** Give the sapling a `trees` list and it no longer drops its tree in one piece. After its own stages it starts a tree that grows a few blocks at a time, up to the final shape you list. Every key below is optional, and without `trees` none of them is read, so the sapling works as above. With `trees` present, `structure` and `structures` are ignored and the load logs one warning.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Key              | Required             | Value                   | Default                                                    | What it does                                                                                                                                                                                                                                                                                                 |
| ---------------- | -------------------- | ----------------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | no                   | list of tree entries    | none                                                       | The final shapes the sapling can grow into, each with an optional `weight` (a whole number, 1 or more, default 1). One is picked when the tree starts. See Tree entries below                                                                                                                                |
| `steps`          | no                   | `0`, or 4 to 64         | `0`                                                        | How many steps the tree takes from start to full size. `0` works it out from the picked shape's height and width, within 4 to 64. Another value outside 4 to 64 is clamped and logs one warning. `stages` are the sapling's own stages before the tree starts; `steps` are the growth of the tree after that |
| `blocked`        | no                   | `wait`, `reset`, `drop` | `wait`                                                     | What happens when a step has no room for its logs. `wait` tries again at the next chance. `reset` takes away everything the tree placed and sets the sapling back to stage 0. `drop` takes everything away and drops the sapling as an item                                                                  |
| `growBy`         | no                   | `chance`, `time`        | `chance`                                                   | `chance` makes one step each time a growth tick passes `chance` and the conditions. `time` makes a step every `stepTicks` ticks of game time while the conditions hold                                                                                                                                       |
| `stepTicks`      | with `growBy` `time` | int, 1 or more          | none                                                       | Ticks per step in timed mode. The sapling's own stages count too, so planting to full tree takes `stepTicks` times the stages plus `steps`. Missing with `growBy` `time`, the sapling grows by chance and the load logs one error                                                                            |
| `catchUp`        | no                   | `world`, `pause`        | `world`                                                    | Timed mode while the chunk is unloaded. `world` credits that time when the chunk loads again, judged by the conditions as they are at load time. `pause` does not                                                                                                                                            |
| `catchUpLimit`   | no                   | int, 0 or more          | `0` (no limit)                                             | The most steps one chunk load may catch up. The rest of the earned time is dropped                                                                                                                                                                                                                           |
| `bonemeal`       | no                   | `step`, `time`, `off`   | sapling: one stage per use as before; growing tree: `step` | `step` gives one step per use, a sapling stage or a growth step, with no chance roll. `time` adds `bonemealTicks` to the clock; in chance mode it acts as `step`. `off` makes bone meal do nothing and not be used up, on the sapling and on the tree. Sneak grow's bone meal mode follows this key          |
| `bonemealTicks`  | no                   | int, 0 or more          | `0`                                                        | Ticks one use adds with `bonemeal` `time`                                                                                                                                                                                                                                                                    |
| `bonemealChecks` | no                   | boolean                 | `false`                                                    | Whether a bone meal step also needs the conditions. `true`: it does, and room is always checked too. `false`: it does not, and only room is checked                                                                                                                                                          |
| `biomes`         | no                   | list of biome ids       | any biome                                                  | The tree grows only in these biomes                                                                                                                                                                                                                                                                          |
| `needsSky`       | no                   | boolean                 | `false`                                                    | As for plants. `true`: the growing tip must see the sky. `false`: it need not                                                                                                                                                                                                                                |
| `needsWater`     | no                   | boolean                 | `false`                                                    | As for plants. `true`: water must be near the base. `false`: it need not be                                                                                                                                                                                                                                  |
| `waterRange`     | no                   | int                     | `1`                                                        | How far from the base to look for water                                                                                                                                                                                                                                                                      |

`light`, `biomes`, `needsSky` and `needsWater` are the conditions, in both modes. `chance` is read only when `growBy` is `chance`; on a sapling it keeps its one in N meaning, and each growth step passes at the same one in N odds as a stage. Water and biome are checked at the base of the tree. Light and sky are read at the growing tip, so the tree's own canopy never shades it. The water rules a sapling block already has still apply while it is a sapling.

In timed mode a tree that has been unloaded is credited with the time it missed when its chunk loads, judged by the conditions as they are at that moment. A night or a dry spell that fell in the unloaded time is not subtracted separately. A tree that grew in `time` mode keeps growing at randomTickSpeed 0, but a sapling that worldgen or a structure placed starts only from a random tick, so at randomTickSpeed 0 it waits.

The trunk of a `structure` template must stand on its center column, which is the middle of the template's width and depth, rounded down. The tree turns and mirrors about that column, so the trunk stays where the sapling was at every turn. A template with no log within one block of the column is placed whole at once, and so is one with no logs at all.

Bone meal works on any log of the trunk, on every column of a 2x2 trunk and every log up it, not only the base. It follows `bonemeal`, and the tree grows a step.

A 2x2 of timed saplings makes one tree: the first sapling of the square to reach its time grows the mega tree, and the other three are used up by it.

If you edit a template or the `trees` list, or remove the sapling, the trees already growing from it stop growing; the blocks stay where they are and the log says why. A block of the tree's own kind that a command such as `/setblock` puts in a tree's place between two checks counts as part of the tree.

A shape over 4096 blocks, or outside a box 48 blocks wide, 64 high and 48 deep around the start, grows whole at once with one log line. That box reaches 24 blocks each way sideways, 16 below and 47 above.

Each tree entry is one of `structure`, `vanilla` or `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Field              | Value                                            | Default                                                                                                               | What it does                                                                                                                                                                    |
| ------------------ | ------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` of a template                   | none                                                                                                                  | The final shape is the template, centered on the sapling like a `structure` above, then mirrored and turned about its center column. The trunk must stand on that column        |
| `turns`, `mirrors` | lists, as for an imprint's `turns` and `mirrors` | `none` only                                                                                                           | Picked once when the tree starts. Only a `structure` entry reads them; elsewhere they log one warning                                                                           |
| `vanilla`          | `minecraft:<name>_sapling`                       | none                                                                                                                  | The final shape is the tree that vanilla sapling would grow at this spot, with vanilla's own odds and its 2x2 rule. An id from another mod is an error and the entry is dropped |
| `own`              | `true`                                           | none                                                                                                                  | The final shape is the tree the matched sapling grows itself. A block of yours uses its generated tree; a vanilla sapling uses its own, as with `vanilla`                       |
| `inSteps`          | boolean                                          | `true` for `structure`, `vanilla`, and `own` on a vanilla or RDPL sapling; `false` for `own` on another mod's sapling | `true` grows the tree in steps. `false` places the shape whole when the tree starts, so a modded tree grows as its mod drew it unless you opt in                                |
| `weight`           | int, 1 or more                                   | `1`                                                                                                                   | Its share in the pick                                                                                                                                                           |

## Containers

*blocks and items*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Setting           | Type            | Default  | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------- | --------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rows`            | int             | `3`      | How many rows of slots, 1 to 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `columns`         | int             | `9`      | How many slots in a row, 1 to 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `lootTable`       | text            | empty    | A loot table rolled into the block the first time anything reaches its contents, a player opening it, a hopper, a comparator or breaking it, exactly as a dungeon chest fills. A container a player places never rolls it. Empty leaves it starting empty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `chestModel`      | boolean or text | `false`  | `true` draws it as a chest with a lid that opens, with the vanilla chest artwork; a texture name such as `mypack:entity/chest/strongbox` uses your own chest sheet instead, for the placed block and for the item alike. `false` draws it as an ordinary block from your own texture. A chest-model block also defaults `opaque` to `false`, the way a vanilla chest is, so light is not cut off at the block and the chest is not drawn dark                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `facing`          | boolean         | `false`  | `true`: the placed block turns its front, the model's north side, toward the player. On 1.12.2 your blockstate file must name the variants, such as `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; on later versions the generated blockstate turns the model, and your own blockstate file may name `facing` too. Structures turn it as well. Block only, and an error is logged if it is set on an item or together with `chestModel` or `shulkerModel`                                                                                                                                                                                                                                                                                                                                                                        |
| `shulkerModel`    | boolean or text | `false`  | `true` draws it as a shulker box whose lid lifts and turns as it opens, with the vanilla shulker box's opening and closing sounds and the purple vanilla artwork; a texture name such as `minecraft:entity/shulker/shulker_red`, or your own sheet laid out like the vanilla one, draws that instead, for the placed block and for the item alike. The box faces the side of the block it was placed against, as a vanilla shulker box does, so it stands up on a floor, hangs from a ceiling and lies on its side against a wall. It defaults `opaque` to `false`, as `chestModel` does. Setting both draws a chest and ignores `shulkerModel`, with an error line saying so. `false` draws as set by `chestModel`                                                                                                                                                      |
| `guiTexture`      | text            | empty    | Your own background image for the screen. Empty draws one from the vanilla chest screen at whatever size the rows and columns need                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `guiWidth`        | int             | none     | How wide the screen is, drawn from the top left of that image read as a 256 by 256 sheet, required with `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `guiHeight`       | int             | none     | How tall the screen is, required with `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `keepContents`    | boolean         | `false`  | `true`: breaking the block drops it as one item that still holds everything inside, the way a shulker box does, and placing that item puts it all back. It drops as itself in place of any `drops` list, whatever the tool and in an explosion, keeps its anvil name and does not stack; a creative player breaking an empty one gets nothing. The item's tooltip says how many stacks it holds. It cannot go into another pack container or a carried one, and a hopper cannot feed it into a `keepContents` block, so nothing nests; a container item already inside falls out when the block breaks. A block only. `false`: the contents spill as before                                                                                                                                                                                                              |
| `ender`           | boolean         | `false`  | `true` opens the player's own store in place of the container's own slots, the way an ender chest does. Every container with `ender` set, block or item, held or worn in a Curios slot, opens that same store, and what each player puts in is theirs alone, unless `enderOwner` picks another store. The store is saved with the world, one per player across every dimension, and kept through death; it holds up to 108 slots, and a container shows the first `rows` × `columns` of them, so a smaller one leaves the rest out of sight without losing them. `lootTable` and `keepContents` are ignored on it, with an error line saying so. A hopper or pipe cannot put items into it unless `enderAutomation` is `true`. `false`: the container keeps its own slots                                                                                                |
| `enderAutomation` | boolean         | `false`  | A block with `ender` only. `true`: hoppers, pipes and comparators then work on the store of the player who placed the block, whether that player is online or not: they put items in, take them out and read how full it is, over the first `rows` × `columns` slots. Anyone who opens the block still sees their own store. A block placed by anything but a player, or placed before this was set to `true` in an older version, has no owner and stays closed to automation until it is broken and placed again. Set without `ender`, it is ignored with an error line. `false`: hoppers, pipes and comparators cannot reach the store                                                                                                                                                                                                                                |
| `contentsLine`    | boolean         | `false`  | An item only: `true` adds a tooltip line to the item, `Holds 3 stacks`, counting the stacks it holds, the way a block with `keepContents` already does. `false` shows no such line on the item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `enderChest`      | boolean         | `false`  | `true`, on an `ender` container with at most 27 slots, `enderOwner` `player` and no `enderAutomation`: opens the owner's vanilla ender chest in place of the player's own store, while the owner is online. On any other container it is logged and ignored. `false`: opens the player's own store                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `enderOwner`      | text            | `player` | On an `ender` container, whose store opens. `player`: the one of whoever opens it. `team`: one store shared by the opener's team. `placer`: the store of the player who placed the block, for everyone. With no team, or no placer such as a carried item, the opener's own store opens. On a container without `ender` it is logged and ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `tooltip`         | boolean         | `false`  | `true`: the item gets gray tooltip lines about the container: whose ender store it opens, what it places as or washes to, the uses left and the Curios slot, each only where it applies. With `vanillaClients` on, none are shown. `false`: no such lines                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `blacklist`       | list of text    | none     | Items that cannot be put in, as item ids, or `#` item tags. Clicks, shift clicks and hoppers refuse them. Container items and shulker style boxes that keep their contents are always refused already                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `uses`            | int             | `0`      | On a carried container item, how many times it can be opened. Each open uses one; at the limit it stays in the inventory and refuses to open. A bar shows what is left. `0` is unlimited. A block ignores it, with an error line saying so                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `wornOut`         | text            | `keep`   | What a carried container does when its `uses` run out: `keep` stays and refuses to open, `break` is used up on its last open. The ender store's contents are never lost                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `washesTo`        | text            | empty    | Right-click a cauldron that holds water with this item and it turns into the item named here, `modid:item`, keeping its contents, name and everything else saved on it. The cauldron's water drops by one level, as it does for a leather armor, in creative too. Both items need the same `rows`, `columns` and `ender`, else an error line says so and nothing is washed. Sneaking skips it. Empty: a cauldron does nothing                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `placesAs`        | text            | empty    | Sneak and right-click a block with this item and it is set down as the container block named here, `modid:block`, with everything inside and its name, and the item is used up. The stack's own meta picks the block variant of the same number. The block needs `keepContents` (or `ender`, then the item needs `ender` too) and the same `rows` and `columns`, else an error line says so and the item is not placed. Breaking that block drops this item again with the contents, in place of the block's own item. The item's wear (`uses`) stays with the placed block and returns with the dropped item: each opening of the block spends one use, none in creative, and at the limit `wornOut` applies, where `break` removes the block and drops no item, only the contents it held. Without sneaking the item opens as before. Empty: the item cannot be placed |
| `rename`          | boolean         | `false`  | `true`: the item's screen gets a small `Aa` button in the title bar. It opens a text screen; Done names the item (up to 35 characters, as an anvil does) and reopens the screen with the new name in the title, and an empty name clears it. Works for an item held, worn in a Curios slot or `ender`. Needs this mod on the client; a client without it never sees a button. `false`: no button                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `wornModel`       | boolean         | `false`  | `true`, with `curioSlot` set: while the item is worn in a Curios slot it is drawn on the wearer's back with its own item model, for every player, yourself in third person included. Only the first such item worn is drawn, and nothing is drawn while the wearer is invisible. Needs this mod on the client; a client without it sees nothing on the back and nothing else changes. `false`: nothing is drawn                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `curioSlot`       | text            | empty    | An item only: the Curios slot it can be worn in, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` or any slot another mod adds. A backpack usually takes `back`. Ignored, with everything else about the item still working, when Curios is not installed. The 1.12.2 key `bauble` is read as this one and takes the Baubles names: `amulet` becomes `necklace`, `ring` gives two ring slots, `belt`, `head`, `body` and `charm` keep their names, and `trinket` fits every one of those slots. Any other name leaves the item unworn with an error line                                                                                                                                                                                                                                                                                                      |

A placed container block can change size by its variant. Here the block is 3 by 9, the `big` variant is 6 by 9 and the `wide` variant is 3 by 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Key       | Type | Default     | What it does                                                                 |
| --------- | ---- | ----------- | ---------------------------------------------------------------------------- |
| `rows`    | int  | the block's | Rows of this variant when placed, 1 to 9, cut to that with an error line     |
| `columns` | int  | the block's | Columns of this variant when placed, 1 to 12, cut to that with an error line |

Only the size can change on a block variant; any other key in it is reported as unknown. A variant with no `container` keeps the block's size, and a block with no `container` ignores it with an error line. The size is read when the container is placed, opened, upgraded or set down from a carried item, so a carried container's `placesAs` needs the same size as at least one variant of the block, and a variant is placed with that item only when its size matches. An upgrade to a variant refuses when it is smaller than the container being upgraded.

**Nine rows by twelve is the ceiling**, the most a screen can carry. A pack asking for more is cut to it with an error line saying so. One warning about the tallest: a nine-row screen is 276 pixels, and a 1080 display at GUI scale `auto` gives 270, so the top and bottom clip by three pixels each; scale 3 shows it whole.

**The screen is drawn, not shipped.** A container of nine columns or fewer and six rows or fewer uses the vanilla chest screen as it stands, so it looks exactly like a chest of that size. Anything larger is assembled from the same image at draw time, the top edge, a row of slots repeated to fit, and the bottom with the player's own inventory, so a pack can ask for sizes no vanilla screen covers without shipping an image of its own. `guiTexture` overrides all of that where a pack wants its own look, and then `guiWidth` and `guiHeight` must say how big it is or the drawn one is used and an error line says so.

**What the block does.** It keeps its contents through a save and a reload, drops them when broken, answers a comparator by how full it is, and keeps the rows and columns it was made with, so changing them in the pack later leaves the containers already in a world as they were. A container item or a container block cannot be put inside a container. `chestModel` also gives it the chest's opening sound and the lid animation; left off, the block draws from its own texture like any other block, so a crate, a barrel or a cabinet all work.

**An ender container is one store per player.** Setting `ender` to `true` for a container that already holds things leaves those things where they were: an item keeps them out of sight, and they show again if `ender` is `false`, and a block drops them when broken. Nothing in the store rides in the item, so an ender backpack can be dropped, lost or traded without its contents going with it. Without `enderAutomation`, a hopper can still pull out what the block held before `ender` was set to `true`, and a comparator reads those leftovers, not the store. With it, the block remembers who placed it, and everything a hopper or pipe moves goes in or out of that player's store, the same store their pouches and other ender blocks open.

**Coloring a chest.** The chest sheet is an ordinary texture, so a pixel map can recolor the vanilla one without drawing a pixel: `extends` it and give it a `tint`, then name that map in `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**A container item is a pouch**, an item of type `container` carrying the same `container` block with `rows` and `columns`; open it with a right-click, and it keeps its contents as it changes hands. Without the `container` object it holds a single row of nine. Give it `curioSlot` and, where Curios is installed, it goes in that slot and a key opens it without taking it off, `V` by default, rebindable under Resource Data Pack Loader in the controls. Pressing it again, with a worn container already open, moves to the next one you are wearing and wraps around, so several worn at once are all reachable. The key only appears when Curios is there, and everything else about the item, the right-click and its inventory, works whether it is or not. The pouch's wearability is written into the Curios tag for that slot for you.

**The loot table fills on first use**, not when the block is placed, which is what makes it useful in a structure: whoever opens it first gets the roll, and a hopper or a comparator reaching it first rolls it just the same. The same table can be used by `lootTable` on an imprint shape or a village plot, so a pack can place these through worldgen and stock them the same way.

**Any item can be worn.** `curioSlot` is an item key as well as a container one, so a ring, a necklace or a charm needs no container. The item goes in that Curios slot, and while it is there `wornEffects` and `wornAttributes` apply to whoever wears it. The 1.12.2 key `bauble` is read as `curioSlot`.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

An entry in `wornEffects` takes `potion`, `amplifier`, `ambient` and `showParticles`, which is `false` here. It has no `duration`: the effect is kept up for as long as the item is worn and fades one to two seconds after it comes off. An entry in `wornAttributes` takes `attribute`, `amount` and `operation`, where `0` adds, `1` multiplies the base and `2` multiplies the total, and the change is taken off with the item. There is no `uuid`: the change is named after the item, so two of the same item worn at once share one change and do not stack. Both are read once a second and are never saved with the player.

### Upgrading a container

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Setting        | Type            | Default  | What it does                                                                                                                                                                                         |
| -------------- | --------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | list of objects | none     | The changes this item can make, each one a `fromBlock` and a `toBlock`. The first entry whose `fromBlock` matches is used                                                                            |
| `fromBlock`    | text            | none     | The container block the item works on                                                                                                                                                                |
| `fromItem`     | text            | none     | The carried container item the path works on, as an item id such as `mypack:backpack`. Use it with `toItem`, instead of `fromBlock` and `toBlock`                                                    |
| `toItem`       | text            | none     | The container item it becomes, written the same way. It must hold at least as many slots                                                                                                             |
| `toBlock`      | text            | none     | The container block it becomes. It must have at least as many slots                                                                                                                                  |
| `consume`      | boolean         | `true`   | `true`: uses one item per upgrade. A player in creative mode never uses one up. `false`: an upgrade uses no item                                                                                     |
| `unopenedLoot` | text            | `refuse` | What to do with a container whose loot has not rolled. `refuse` asks the player to open it first; `carry` moves the waiting loot table across, so it rolls the first time the larger container opens |

Each entry of `paths` can also set these, which decide how the contents move.

| Path setting  | Type      | Default     | What it does                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | --------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`    | text      | `container` | What the path moves. `container` is the change between two containers of this loader; `slots` moves the items through the inventory, so it works with any storage block of any mod; `nbt` keeps the block entity's saved data whole, for two blocks that save alike. The slot rule of `toBlock` holds on `container`, and on `slots` unless `fewerSlots` is `fit`    |
| `linked`      | text      | `refuse`    | On a `slots` path, what to do with a double chest or any block that shares its storage with another. `refuse` turns it away; `half` upgrades only the block that was clicked. An `nbt` path always refuses it                                                                                                                                                        |
| `fewerSlots`  | text      | `refuse`    | On a `slots` path, whether a target with fewer slots than the old block shows is allowed. `refuse` turns it away; `fit` packs the items into the slots there are, and still refuses when they do not all fit                                                                                                                                                         |
| `strict`      | boolean   | `true`      | `true`: on a `slots` path, it refuses what it cannot move exactly: a fluid, fuel a block keeps only in its saved data included, and a block whose slots show other items than it saves. `false` moves whatever the slots show                                                                                                                                        |
| `state`       | text      | `carry`     | On a `slots` or `nbt` path, the state of the new block. `carry` keeps the facing, axis, rotation and waterlogging of the old one where the new block has them; `named` gives it the state written in `toBlock`, where the brackets after the name hold its properties, as in `mypack:iron_chest[facing=north]`. A `toBlock` with brackets is always taken as written |
| `advancement` | text      | empty       | An advancement the player must have earned to use this path. Without it the action bar says so and the item is kept                                                                                                                                                                                                                                                  |
| `gate`        | gate name | empty       | A [gate](06-the-world-1.md#gates) that must be open for the player to use this path. A closed gate turns it away and keeps the item                                                                                                                                                                                                                                  |

**What moves.** Every item stays in its slot number, along with the facing, the custom name and the lock. A target with more columns shows the same items in a different arrangement, because slots count left to right and top to bottom. A loot table set on the target is ignored for a container that already has contents. A path matches on the block id alone, with no metadata. The target takes its default state, with the facing copied.

**Holding it.** Hold the item in your main hand and right-click the container. An item in the off hand only works when sneaking with an empty main hand. In adventure mode the container screen opens, the kit is kept, and there is no swap.

**When it refuses.** The item is kept and the action bar says why: the wrong container, a smaller target, someone else has it open, loot not rolled yet, or ground the player may not change. Vanilla chests and other mods' storage open as usual.

**Other storage.** A `slots` path takes the items out through the inventory and puts them into the new block, so the old block can be a vanilla chest, a barrel or storage from another mod, and the new one can be too. An `nbt` path carries the saved data across as it is. That is only safe between two blocks that save alike, so the upgrade first tries the new block and refuses when it would not keep what it was given. Keys that do nothing on a path are named in the log: `linked`, `fewerSlots`, `strict` and `state` on a `container` path, `linked` and `fewerSlots` on an `nbt` path.

**What the player sees.** A refusal shows on the action bar and the item is kept: "Someone has that container open", "Two blocks share this storage" for a double chest without `linked: half`, and "Something in there cannot be moved". The last one covers a strict path meeting a fluid, a block whose contents cannot all be taken out or put back, and a target that cannot hold what was in it. A container whose loot has not rolled is refused on every path unless `unopenedLoot` is `carry`. Carrying a waiting table over needs a target that keeps a loot table too, and on a `slots` path a block that holds no items yet.

**What the log says.** When the items load, a path that can never work is named in the log: a `fromBlock` or `toBlock` that is not a container (on a `container` path), a block that changes into itself, a `toBlock` with fewer slots (between this loader's containers), a block that holds nothing, a block that is two blocks and so never works, and an unknown block, which skips the entry. A path with no `fromBlock` or no `toBlock` is skipped.

## Curios slot types

*items*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

A file here adds a Curios slot type, or reshapes one Curios already has, and an item names it in `curioSlot`. The file name is the slot's id, so `gem.json` is the `gem` slot. Players see its name from the lang key `curios.identifier.gem`, and its empty-square icon is the texture at `assets/<namespace>/textures/slot/<name>.png`. The 1.12.2 version has no such folder, because the Baubles slots are fixed.

| Key            | Required | Value                                              | Default            | What it does                                                                                  |
| -------------- | -------- | -------------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------- |
| `size`         | no       | int                                                | `1`                | How many squares the slot has                                                                 |
| `order`        | no       | int                                                | Curios' own        | Where the slot sits on the Curios screen, lowest first                                        |
| `icon`         | no       | `namespace:name`                                   | none               | The empty-square icon, from `textures/slot/<name>.png` in that namespace                      |
| `cosmetic`     | no       | boolean                                            | `false`            | `true`: adds a cosmetic square for each square of the slot. `false`: it adds none             |
| `dropRule`     | no       | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | Curios' own        | What happens to the items in it when the wearer dies                                          |
| `renderToggle` | no       | boolean                                            | Curios' own        | `true`: the slot has the button that hides what is worn in it. `false`: it has no such button |
| `entities`     | no       | list of entity ids                                 | `minecraft:player` | Which entities get the slot                                                                   |

## Bells

*blocks*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

And its blockstate, `assets/mypack/blockstates/village_bell.json`, keyed on `attachment` and `facing`:

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Setting         | Type       | Default                            | What it does                                                                                                                                                                     |
| --------------- | ---------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | boolean    | `true`                             | `true`: draws the swinging part from a model file of its own and swings it when the bell rings. `false` draws the whole bell from the blockstate's models, with nothing animated |
| `sound`         | sound name | `minecraft:block.note_block.bell`  | Played when the bell rings. Empty rings silently                                                                                                                                 |
| `resonateSound` | sound name | `minecraft:block.note_block.chime` | Played when the bell resonates because raiders are near. Empty resonates silently                                                                                                |

**It hangs the way the game's own bell does.** Placed on top of a block it stands on the floor, turned the way you face; under a block it hangs from the ceiling; against a wall it hangs from that wall, and between two walls when the far side is solid too. It drops when whatever holds it is gone, and a bell between two walls becomes a single-wall bell when one of them goes. Its hit box follows vanilla's for each of the four, so `bounds` is not read.

**What rings it.** Using the side of the body, below the beam: a floor bell on the two faces its beam runs across, a wall bell on the two faces beside the wall, a ceiling bell on any side. The top, the bottom and anything above the body do nothing. A redstone signal rings it once as it switches on, and an arrow, a snowball or any other projectile rings it when it strikes a side that a hand could. The body swings away from the side it was struck on for two and a half seconds; redstone swings it along the way the bell faces.

**What a ring does.** Villagers within 32 blocks hear it and run home to hide for fifteen seconds, the way the game's own bell sends them. When a raider is within 32 blocks, the bell resonates a quarter second after the ring, and two seconds later every raider within 48 blocks glows for three seconds, with colored particles beside the bell on the side each one stands. A raider is anything a [raid](08-game-modes.md#raids) sent, and the game's own illagers and witches. A bell of this type is a village bell to every raid: it rings as each wave arrives without being named in the raid's `bell`.

**The models.** A bell is keyed by `attachment` and `facing`, sixteen states in all, and `powered` is left out of the keys. With `swing` `true` those models draw the frame only, and the swinging part is a model file of its own, `<namespace>:block/<name>_body`: the mod loads it by that path and the renderer draws it, so the name is not yours to choose and it never appears in the blockstate. It is modeled in block space where the body rests, and tilts around the point half a block in and three quarters of a block up, as vanilla's does. With `swing` set to `false` there is no body model, and the sixteen frame models draw the bell whole. The item model written for the hand draws the frame and the body together, so the bell shows whole in hand; ship `models/item/<name>.json` to draw it any other way.

**The swing is drawn by the client.** A ring reaches players as a block event, so a dedicated server swings the bell for everyone who has this mod, and a player without it only hears the bell. Sounds, resonance and glowing all happen on the server.

## Portways

*blocks*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Northgate", "Old Mill", "Fern Hollow"],
    "allow": [],
    "deny": ["minecraft:the_nether"],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Setting            | Type                  | Default                           | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | --------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | sound name            | `minecraft:block.beacon.activate` | Played at the portway when a player adds it to their list. Empty plays nothing                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `travelSound`      | sound name            | `minecraft:block.portal.travel`   | Played at both ends when a player travels. Empty plays nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `names`            | list of text          | empty                             | Names for placed portways. Each one takes a name from the list by its position, the same one every time, unless it was named another way. A list of one names them all                                                                                                                                                                                                                                                                                                                                              |
| `allow`            | list of dimension ids | empty                             | The only dimensions where this portway works and whose portways it lists. Empty allows every dimension                                                                                                                                                                                                                                                                                                                                                                                                              |
| `deny`             | list of dimension ids | empty                             | Dimensions where this portway does not work and whose portways it does not list. Beats `allow`                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `crossDimension`   | true or false         | `true`                            | `true`: the menu lists portways in every dimension. `false`: the menu lists only portways in the same dimension                                                                                                                                                                                                                                                                                                                                                                                                     |
| `gate`             | gate name             | empty                             | A [gate](06-the-world-1.md#gates) the player must have opened to activate this portway, open its menu and travel to it. Without it the stop shows as locked. Name the same gate on every portway of a network to lock the whole network. Empty asks for none                                                                                                                                                                                                                                                        |
| `network`          | text                  | empty                             | The group this portway belongs to. A portway lists and travels to portways of its own network only, and the menu leaves out the rest. Empty is the shared default network                                                                                                                                                                                                                                                                                                                                           |
| `global`           | true, false or text   | `false`                           | With `true` every player sees this portway in the menu without activating it. With `"toggle"` it keeps its own `scope` and its placer or an operator can switch it to global and back from the menu, see Switching the scope. Otherwise a player sees only the ones they activated                                                                                                                                                                                                                                  |
| `scope`            | text                  | `player`                          | Who shares the stops: `player` keeps a list per player, `team` shares what any member activates with the whole team (a team is a side from the pack's `<namespace>/teams` folder; players join it by being listed in its `players`, with `/rdplserver team join <name>` unless it sets `joinable` to false, with `/rdplserver team join` alone onto the smallest `balance` side, or by its `picks` draw, see [Teams](08-game-modes.md#who-joins)), `global` as above. Without a team a player keeps a personal list |
| `tall`             | true or false         | `false`                           | `true`: two blocks high, like a door. `false`: one block high. See [Tall and facing](#tall-and-facing)                                                                                                                                                                                                                                                                                                                                                                                                              |
| `facing`           | true or false         | `false`                           | `true`: faces the player who places it, and travelers arrive on that side. `false`: it is not turned to the placer, and travelers do not arrive on a side it faces. See [Tall and facing](#tall-and-facing)                                                                                                                                                                                                                                                                                                         |
| `activateParticle` | particle name         | empty                             | Particles shown at the portway when a player adds it to their list, such as `minecraft:portal`. Empty shows none                                                                                                                                                                                                                                                                                                                                                                                                    |
| `travelParticle`   | particle name         | empty                             | Particles shown where the player leaves and where they arrive. Empty shows none                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `carry`            | object                | none                              | What goes along with the player. See [Carrying](#carrying)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `cost`             | object                | free                              | What a trip costs, see the tables below                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `menu`             | object                | see [Menu](#menu)                 | The travel menu's starting order and its button icons, see the menu table below                                                                                                                                                                                                                                                                                                                                                                                                                                     |

### Costs

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "cooldown": 30
  }
}
```

The `cost` object holds one entry per kind of price, each optional. Leave them all out and a trip is free.

| Part       | Takes                                               | When the player is short                      |
| ---------- | --------------------------------------------------- | --------------------------------------------- |
| `xp`       | Experience levels, or points with `points`          | The trip is refused                           |
| `item`     | Items named by `id`, from the main inventory        | The trip is refused                           |
| `health`   | Half hearts, never taking the player below one      | Takes what is left, never refuses             |
| `hunger`   | Food points                                         | Takes what is left, never refuses             |
| `cooldown` | A plain number of seconds between trips, per player | The trip is refused until the time has passed |

| Key         | Type          | Default | What it does                                                                                                                      |
| ----------- | ------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | whole number  | `0`     | Flat price of every trip                                                                                                          |
| `perBlocks` | whole number  | `0`     | Adds one for every started `perBlocks` blocks of distance. `0` adds nothing. A trip between dimensions counts its distance as `0` |
| `dimension` | whole number  | `0`     | Added when the trip crosses dimensions                                                                                            |
| `max`       | whole number  | `0`     | Highest price of the part. `0` means no limit                                                                                     |
| `points`    | true or false | `false` | `xp` only. `true`: prices in experience points. `false`: prices in levels                                                         |
| `id`        | item name     | empty   | `item` only. Registry name of the item to pay with                                                                                |

**Cooldown.** The wait starts when the player arrives. It is saved on the player as the game time at which the next trip is allowed, so it survives a restart, and each stop's tooltip shows the seconds left. `/rdplserver portway cooldown` sets or clears it.

### Using a portway

**Using it.** Right-clicking a portway adds the stop, its dimension and position, to that player's own list, which is saved on the player. A stop already in the list says so. Then the travel menu opens. A player who has not opened the portway's `gate`, or stands in a dimension the portway bars, is told so and the menu stays shut.

**Switching the scope.** On a portway with `"global": "toggle"` the scope button at the bottom of the menu switches that one portway between its own `scope` (`player` or `team`) and global. Only the player who placed it and operators see the button; a portway no player placed, such as one from world generation, a structure template or `/setblock`, answers to operators alone. The server checks every click. The switch is free and has no cooldown. Lists keep what they have learned and are neither copied nor cleared, and switching back removes the portway from the global list. The `allow`, `deny` and `crossDimension` limits, the `network`, the gate and the cost apply to the stop as before. The choice is saved with the portway's block entity and is not carried by its dropped item. `"toggle"` is ignored with a warning on a portway item and on a portway whose `scope` is already `global`.

### Stop names

**Names.** A portway shows the first of these that it has: a name of its own, a name from `names`, or its dimension and position. It has a name of its own when the item was named in an anvil before it was placed, or when a structure template or `/setblock` gives its block entity the string `Name`. A name taken from `names` is never saved, so editing the list renames portways that are already placed. There is no rename screen.

**Tokens and twins.** A name from `names` may hold `{biome}`, which becomes the name of the biome the portway stands in, such as `Dark Forest`. When two stops in a player's menu share a name, each shows its position after it, as in `Northgate (12, 64, -30)`, and its dimension too when they are in different dimensions.

### Menu

**The menu.** It lists the player's stops, the player's own, the global and the team stops as one list, in the order the player picked with the sort button: nearest (the current dimension first, nearest first, then the other dimensions by id), name A to Z (unnamed stops last, by position) or newest found (stops found before this version last). Stops that `allow`, `deny` or `crossDimension` bar are left out, and so are stops of another `network`. A stop whose `gate`, or whose dimension's [gate](06-the-world-1.md#gates), the player has not opened shows as a barrier marked locked, and choosing it gives the refusal. Each stop's tooltip lists what the trip would cost that player and the cooldown seconds left.

**Pages and forgetting.** Each page shows 45 stops. The bottom row holds the previous page arrow, the sort button, the page number, the next page arrow and, on a portway with `"global": "toggle"`, the scope button, in the columns `slots` gives them. Clicking the sort button switches to the next order; its tooltip shows the current order and the one a click picks. The player's choice is saved on the player and kept through relogging, death and dimension changes; until they pick one, the menu's `order` decides. Shift-clicking one of the player's own stops makes them forget it. Global stops and the portway the player stands at ignore it. There is no limit on the number of stops; the menu adds pages as needed.

**Search.** The box at the top right of the menu filters the list as the player types, by the stop's name or, for an unnamed stop, its dimension and position, ignoring case. An empty box shows every stop. A new search goes back to the first page and keeps the chosen order. Right-clicking the box clears it. The search is not saved.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Setting  | Type    | Default               | What it does                                                                                                                                 |
| -------- | ------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | text    | `nearest`             | The order a player sees until they pick one: `nearest`, `name` or `newest`                                                                   |
| previous | item id | `minecraft:arrow`     | Icon of the previous page button                                                                                                             |
| next     | item id | `minecraft:arrow`     | Icon of the next page button                                                                                                                 |
| page     | item id | `minecraft:paper`     | Icon of the page number                                                                                                                      |
| sort     | item id | `minecraft:compass`   | Icon of the sort button                                                                                                                      |
| locked   | item id | `minecraft:barrier`   | Icon of a stop the player has not unlocked                                                                                                   |
| scope    | item id | `minecraft:ender_eye` | Icon of the scope button, shown only on a portway with `"global": "toggle"`                                                                  |
| slots    | object  | see below             | The bottom row column, 0 to 8, of each button, by the keys `previous`, `sort`, `page`, `next` and `scope`. The defaults are 0, 2, 4, 8 and 6 |

Any item works, the pack's own included. An id that is no item is logged once and the default is shown. The menu takes these from the portway or travel item that opened it.

**Slots.** Each button keeps its column on every page, and one that is unusable at the moment, such as the previous arrow on the first page, leaves its column empty. A column that is not a whole number from 0 to 8 is logged and the button's default is used. Buttons claim columns in the order previous, sort, page, next, scope. When a button's column is already taken, it moves to its own default column if that is free, otherwise to the first free column from the left, and the move is logged. The scope button counts only on a portway with `"global": "toggle"`.

**Traveling.** Choosing a stop teleports the player to a free two-high space beside the target portway: the side it faces first when it has `facing`, then the other sides, then on top (two blocks above for a `tall` one), then the nearest open spot. A rider is dismounted, and the player arrives with no fall distance or momentum. The travel sound and `travelParticle` play at both ends. The price is checked before the trip and taken only once the player has arrived. Players in creative or spectator mode pay nothing and wait for nothing. If the target block is gone or is no longer a portway, or its dimension no longer exists, the stop is removed from the list and the player is told.

**In structures.** A portway has a block entity that holds its name and, for a `"toggle"` portway, its switched scope (`Global`) and its placer (`Placer`), so one saved inside a structure `.nbt` template (structure maps, village pieces, placed structures) works the same as one a player places. One placed from a template keeps its saved scope but not its placer, so only operators can switch it. A global portway joins the shared list when it loads or is activated and leaves it when it is broken.

### Carrying

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Key              | Type          | Default | What it does                                                                                                                   |
| ---------------- | ------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `mount`          | true or false | `false` | `true`: the mount the player controls goes along, and the player is put back on it. `false`: the mount stays behind            |
| `leashed`        | true or false | `false` | `true`: mobs within 10 blocks that are leashed to the player go along and are leashed again. `false`: leashed mobs stay behind |
| `pets`           | true or false | `false` | `true`: the player's tamed pets that are not sitting or leashed go along. `false`: pets stay behind                            |
| `crossDimension` | true or false | `true`  | `true`: the carried things follow the player into another dimension. `false`: nothing is carried between dimensions            |

A trip always dismounts the player, and anything else riding them stays behind.

### Tall and facing

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` makes the portway two blocks high, like a door. Placing it needs room above, it places both halves, and breaking either one removes both and drops a single portway. The stop is the lower half, and using the upper half is the same as using the lower. `facing` turns it to face the player who places it, rotates and mirrors it with a structure template, and makes travelers arrive on the side it faces, looking the way it faces.

The blockstate is keyed by `facing` (`north`, `east`, `south`, `west`) where the portway faces and `half` (`lower`, `upper`) where it is tall, joined in that order, as in `facing=north,half=lower`. RDPL writes that blockstate for you when the pack has none. A structure template holds both halves of a tall portway, just as it does for a door. A pack that ships its own blockstate for a tall portway also ships `models/item/<name>.json` for the item, since RDPL derives no item model from a pack blockstate.

### Travel items

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Key       | Type          | Default | What it does                                                                                                |
| --------- | ------------- | ------- | ----------------------------------------------------------------------------------------------------------- |
| `consume` | true or false | `false` | `true`: one item is used up after the player has arrived. Creative mode keeps it. `false`: the item is kept |
| `bind`    | true or false | `false` | `true`: the item is bound to one portway instead of opening the menu. `false`: the item opens the menu      |

The `portway` object also takes the keys of a portway block that apply to a trip: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` and `travelParticle`. Without `bind`, using the item opens the menu with every stop of its network. There is no portway to stand at, so nothing shows as here, and distances count from the player. The menu closes if the item leaves that hand. With `bind`, sneak-using the item on a portway of its network that the player knows, or a global one, and whose `gate` they have opened, binds it, and the tooltip shows its name. Using the item in the air then travels to the bound portway with every check the menu makes. An unbound item says so. If the bound portway is gone, the binding is cleared and the stop is forgotten.

## Models, blockstates and textures

*blocks and items*

Defining a block or item registers it. What it *looks* like is a set of asset files in the same folders and the same format the game uses, under your own namespace, and on this version most of them are written for you.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Ship a texture and the rest is generated.** For every block whose blockstate the pack does not ship, the mod writes the blockstate and the models the type needs, pointing at `textures/block/<name>.png` where `<name>` is the variant's key, and for every item that has no `models/item/<name>.json`, an item model pointing at `textures/item/<name>.png`. A block with neither a texture nor a model of its own borrows the look of `modelBlock`, stone by default, so nothing ever renders as the purple and black square. Ship a `blockstates/<name>.json` of your own and the mod generates nothing for that block and uses yours; the same for `models/item/<name>.json`.

| Type                                                               | Texture files it looks for                                                                             | Generated from                                                                                                                                                                                                                |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                               | `<name>`, with `<name>_top` and `<name>_bottom` for the top and bottom faces where the pack ships them | `cube_all`, or `cube_bottom_top` when a top or bottom texture is there                                                                                                                                                        |
| `flower`, `sapling`, `cane`, `leaves`, `container` without a chest | `<name>`                                                                                               | `cube_all`, `cross` or `leaves`                                                                                                                                                                                               |
| `log`, `pillar`                                                    | `<name>` for the side, `<name>_top` for the ends                                                       | `cube_column`                                                                                                                                                                                                                 |
| `carpet`                                                           | `<name>`                                                                                               | the game's `carpet`, with the texture as `wool`, never a full cube                                                                                                                                                            |
| `slab`                                                             | `<name>`                                                                                               | `slab`, `slab_top` and a `cube_all` double                                                                                                                                                                                    |
| `stairs`                                                           | `<name>`                                                                                               | `stairs`, `inner_stairs`, `outer_stairs`, all forty states written out                                                                                                                                                        |
| `fence`                                                            | `<name>`                                                                                               | `fence_post` and `fence_side` as a multipart, and `fence_inventory` for the hand                                                                                                                                              |
| `wall`                                                             | `<name>`                                                                                               | the wall post and side templates as a multipart, and `wall_inventory` for the hand                                                                                                                                            |
| `pane`                                                             | `<name>` for the pane, `<name>_top` for the edge                                                       | the five glass pane templates as a multipart                                                                                                                                                                                  |
| `door`                                                             | `<name>_top` and `<name>_bottom`, or `<name>` for both                                                 | the eight door models and their thirty-two states                                                                                                                                                                             |
| `trapdoor`                                                         | `<name>`                                                                                               | the three orientable trapdoor models                                                                                                                                                                                          |
| `fence_gate`                                                       | `<name>`                                                                                               | the four gate models, closed and open, in a wall and out                                                                                                                                                                      |
| `ladder`, `vine`, `torch`                                          | `<name>`                                                                                               | the game's own template for each                                                                                                                                                                                              |
| `bell`                                                             | `<name>`                                                                                               | the game's own bell frames as `<name>_floor`, `<name>_ceiling`, `<name>_wall` and `<name>_between_walls`, the mod's `pack_bell_body` as `<name>_body`, and a blockstate of sixteen `attachment` and `facing` states over them |
| `crop`                                                             | `<name>_stage0` up to `<name>_stage<maxAge>`, or `<name>` for all                                      | one `crop` model per stage, `age=0` to `7` mapped onto them                                                                                                                                                                   |
| `crop` with `tall`                                                 | for each part `<name>_part<n>_stage0` up to `<name>_part<n>_stage7`, or the base's textures            | one `crop` model per age on every part block, `age=0` to `7` mapped onto them                                                                                                                                                 |
| `flower` with `tall`                                               | `<name>_part<n>`, or the base's texture                                                                | one `cross` model on every part block                                                                                                                                                                                         |
| `portal`                                                           | `<name>`, or the nether portal's                                                                       | `cube_all` for a `fullCube` block, as a portal block is on 1.12.2; three portal slabs, one per axis, for one that is not, such as a dimension's frame portal                                                                  |
| `banner`                                                           | its own sheet, see [Banners](#banners)                                                                 | the game's banner model                                                                                                                                                                                                       |
| `container` with `chestModel`                                      | the chest sheet named in `chestModel`                                                                  | the mod's `pack_chest` model                                                                                                                                                                                                  |

Every texture is looked for under `textures/block/`, and the name is the variant's key, so a block registered as `ruby_ore` wants `textures/block/ruby_ore.png` and nothing else needs writing. A block whose item is drawn flat, a door, a ladder, a torch, a sapling, a flower, a cane, a vine or a pane, takes `textures/item/<name>.png` for the hand when it exists and its block texture when it does not.

**Items** take `textures/item/<name>.png` and a generated `item/generated` model, or `item/handheld` for a tool. Ship `models/item/<name>.json` to draw it any other way.

**Fluids** need no model at all; one is generated from the `still` and `flow` textures.

**A block with several variants is several blocks.** Each key under `variants` is registered on its own, so each has its own blockstate, its own models and its own textures, named after the key. There is no shared blockstate carrying a `blocks` property, and nothing in a blockstate needs to say which variant it is: `blockstates/ruby_ore.json` is ruby ore's, and `blockstates/deep_ruby_ore.json` is the deep one's.

### Writing your own

*models, blockstates and textures*

Everything generated can be replaced. A blockstate the pack ships is used as it is, in the game's own format: the vanilla `variants` keyed on the block's properties, or `multipart`. The properties are the game's own for each type: `axis` on a log, `type` on a slab, `facing`, `half` and `shape` on stairs, `facing`, `half`, `hinge` and `open` on a door, `facing`, `half` and `open` on a trapdoor, `facing`, `in_wall` and `open` on a gate, `age` on a crop and a cane, `stage` on a sapling, `north`, `east`, `south`, `west` on a fence or a pane with `up` added on a wall and a vine, `rotation` on a standing banner and `facing` on a wall one, `axis` on a portal, `facing` on a portway that sets `facing` and `half` on one that sets `tall`, `attachment` and `facing` on a bell with its `powered` left out of the keys. A `basic`, `ore`, `falling`, `leaves`, `flower` or `container` block, or a portway that sets neither, has one state, keyed `""`.

Point the models at the parents that take textures, not at the finished vanilla ones: `cube_all` takes an `all`; `cube_column` an `end` and a `side`; `cross` a `cross`; the stairs parents `bottom`, `top` and `side`; `fence_post` and `fence_side` a `texture`; `template_wall_post` and `template_wall_side` a `wall`; the glass pane templates a `pane` and an `edge`; the door parents a `top` and a `bottom`; `template_orientable_trapdoor_*` and `template_fence_gate*` a `texture`; `template_torch` a `torch`; `crop` a `crop`; `vine` and `ladder` their own name. A model naming a finished vanilla model such as `oak_door_bottom_left` inherits vanilla's textures with it, whatever the blockstate says.

### Banners

*models, blockstates and textures*

A banner is the one type where the shape of the block and the shape of the model part ways, so it is worth setting out in full.

**It registers two blocks.** One definition gives you the standing banner under your own name and a second block named `<name>_wall` for the hanging one. Both need a blockstate; only the standing one gets an item, and that item decides which of the two it places, standing when you click the top of a block and wall when you click a side. You never place the wall block directly and it needs no item of its own.

**The standing one turns in sixteenths.** Its property is `rotation`, running `0` to `15`, because a banner turns in sixteenths rather than quarters. A blockstate's own `y` only accepts 0, 90, 180 and 270, so each rotation points at a small model of its own that takes your banner model as its parent and turns it with a `transform`:

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

…and so on to `15`, each one `-22.5` degrees further round. The sign matches the game's own banners, which turn by minus the rotation. Build the model facing south, since that is where a banner placed by a player looking south ends up pointing. The wall block is an ordinary blockstate with the usual four `facing` entries at 0, 90, 180 and 270, since there is nothing fractional about it. A 1.12.2 pack's Forge blockstate is turned into exactly this when the pack is converted.

**The model is nearly two blocks tall.** A banner occupies one block for placement and collision, but it is drawn far outside it, and a model that stops at the top of its own block looks stunted. Vanilla's proportions, in sixteenths of a block, are worth copying exactly:

| Part        | From   | To      |
| ----------- | ------ | ------- |
| Post        | `0`    | `28`    |
| Crossbar    | `28`   | `29.33` |
| Cloth       | `2.67` | `29.33` |
| Cloth width | `1.33` | `14.67` |
| Wall cloth  | `-13`  | `13.67` |

So a standing banner reaches to `29.33`, most of two blocks, and a wall banner hangs thirteen sixteenths *below* the block holding it. Model elements may run from `-16` to `32`, so both fit. The wall form has no post or crossbar, only cloth.

**The cloth is twice as tall as it is wide, and your texture has to be too.** That face is `13.33` by `26.67`. Map a square texture onto it and the design is squeezed to half its height. Block textures cannot themselves be twice as tall as they are wide, since anything non-square is read as an animation, so the way round it is a larger square sheet with the cloth in part of it: a 32×32 file holding the cloth as a 16×32 region, addressed as `"uv": [0, 0, 8, 16]`, with the post and crossbar strips in the space beside it. UV coordinates always run 0 to 16 whatever the file's resolution, so the same numbers work at any size.

**Its item wants a model of its own.** An item that inherits a model this tall will burst out of its slot at the usual block scale, so give `models/item/<name>.json` a `display` block of its own with the scale brought down and the whole thing translated back into the frame.

**Without a blockstate it is drawn from a sheet.** A banner whose pack ships no blockstate for it gets a generated one, and the game's banner renderer draws it in the vanilla banner's shape from the sheet at `textures/entity/banner/<name>.png`, laid out the way the vanilla banner's is. This is an addition of this version; the standing and wall blocks each decide it by their own blockstate.

**There are no colors or patterns on it.** A pack banner carries no layer list the way vanilla banners do. The design is the texture, the same way a door's look is its texture, and one definition is one banner. Dyeing it and stacking patterns on it is not something a pack can reach.

**It takes the `material` you give it.** A stone banner is mined with a pickaxe like the stone it says it is.

### Textures written as pixel maps

*models, blockstates and textures*

A texture can be a JSON file instead of a PNG. Put it where the PNG would have gone with `.json` on the end of the whole name, so `textures/block/panel.png.json` answers every request for `textures/block/panel.png`. Nothing else changes: models point at `mypack:block/panel` as they always did, and the atlas, mipmaps and an animation `.mcmeta` all work, because what the game receives is still a PNG. The example pack ships not one PNG; every texture in it is a map. Compressed layers are pixel maps RDPL builds in memory from the base texture, and a pack PNG at the layer's texture path replaces the generated one.

```json
{
  "extends": "mypack:textures/block/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Key       | Required          | Value                       | Default | What it does                                                             |
| --------- | ----------------- | --------------------------- | ------- | ------------------------------------------------------------------------ |
| `size`    | yes, or inherited | `widthxheight`              |         | How many pixels across and down                                          |
| `rows`    | yes, or inherited | list of text                |         | One string per row of pixels, one character per pixel, from the top down |
| `palette` | yes, or inherited | object                      |         | A character to a color, `#RRGGBB` or `#AARRGGBB`                         |
| `extends` | no                | another pixel map           |         | The map this one starts from                                             |
| `tint`    | no                | object with `from` and `to` |         | Recolors everything inherited along a ramp between two colors            |
| `notes`   | no                | object                      |         | A character to a line saying what it is for, inherited and never drawn   |

**There is no name to declare.** The file's own path is its name, exactly as a PNG's is, so a map at `assets/mypack/textures/block/panel.png.json` is `mypack:block/panel` in a model and a map at `assets/mypack/textures/item/gem.png.json` is `mypack:item/gem` in an item model. Nothing points at a pixel map specially; a block or an item names its texture the way it always did and never learns which of the two it got. That also means the block and item folders stay apart, as they do for PNGs: `textures/block/gem.png.json` and `textures/item/gem.png.json` are two different textures and are cached as two different files.

**Any size you like**, up to 4096 a side, and the two sides need not match. `16x16` is an ordinary block face, `16x32` is the sort of tall strip a door half or an animation wants. The size is checked rather than guessed: give one row per line of pixels and one character per pixel across, or the map is refused and the log names the row and what it found. A character with no color in the palette is left clear, so `.` or a space is a hole.

**Templates are the point of it.** `extends` names another pixel map, as `namespace:path` or a bare path in the same pack, and the file that extends it inherits its `size`, its `rows` and its `palette`. Anything it names itself wins, and it need not name everything, so a whole variant can be a handful of colors:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

That is a complete second texture: the same shape in purpur, and if the shape is ever redrawn in the template every variant follows. A variant may instead give its own `rows` and keep the template's palette, which is the other way round, the same colors in a different pattern. Inheritance runs up to eight deep, a loop is caught and reported, and a map naming a template nothing provides is reported rather than drawn blank.

**Which of two textures is the template** is settled by which one holds more distinctions, not by which was drawn first. A variant gives each character one color, so every pixel the template calls the same character comes out the same color in the variant. An ore drawn on stone therefore cannot inherit the stone's `rows`: the stone calls the speck positions plain stone, and nothing a variant can write splits one character into two. Turn it round and it works. Let the ore be the template, so the stone tones and the ore tones each hold characters of their own, and a second ore is four colors:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

A variant that really does want a different pattern gives its own `rows`, as above, and then inherits only the palette. That is worth doing when the colors are the point and the shape is incidental; when the shape is the point, put the shape in the template and let the variants name colors.

**A template need not be a texture at all.** A map is only served to the game when its path ends in `.png`, so a template at `textures/block/ore_template.json` is invisible to the game and exists purely to be extended, while one at `textures/block/ore_template.png.json` would also answer requests for `ore_template.png`. Name a shared shape without the `.png` and nothing can ask for it by accident.

**A template can be a real image instead of a map.** Point `extends` at a PNG that any pack or the game itself provides and the palette changes meaning: keys become the colors already in that image, values the colors to put in their place. Nothing is traced and no `rows` are written, so a pack can recolor a vanilla or mod texture where it stands:

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

That is a ruby ore in vanilla's own stone: the four speck tones are swapped and every other pixel is left as it was. A color the image does not contain simply never matches, and the size comes from the image unless you name one, which must then agree.

`extends` prefers a pixel map: it looks for the map at that path first and only falls back to the image when no pack provides one. A name that is neither is reported rather than drawn blank. Building on an image is client-side work, since it is the game's own resources being read, so a dedicated server never does it.

**A template can be tinted instead of repainted.** `tint` names two colors and recolors everything the map inherits along the ramp between them. Each inherited color's brightness is its place on that ramp, so black lands on `from`, white lands on `to`, and every tone between is mixed in proportion. Transparency is left alone. That makes a grayscale template plus two colors a complete variant:

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` may be left out, in which case it is black and the tint becomes an ordinary multiply, the same shape as a `tintindex` at render time. The difference is that this one is drawn into the PNG once and cached, so it costs nothing per frame and reaches a texture nothing tints, but it also cannot follow a biome the way `grass` or `foliage` can.

The template stays an ordinary map: open it, look at it, and it draws as the gray it is. Both colors take `#RRGGBB`, `#AARRGGBB` or a leading `0x`, and a value that is neither leaves the map undrawn rather than drawing it in the wrong color. A tint is inherited like everything else and the first one down the chain wins, so a variant's own tint beats the one it extends. It works on an image template too, where it runs after the palette's color swaps.

**A tint is a ramp between two colors**, so it only suits a texture whose tones sit on one. A shape with two unrelated regions, an ore's stone against its specks, is not that, and wants its palette written out instead.

**Knowing what a template's characters mean** is the awkward part of extending one, which is what the `notes` block above is for: a character to a short line, inherited the same way the palette is and never drawn. Label a template's characters and whoever extends it knows which to override.

`/rdpl pixelmap <namespace:path>` then reports what a map actually came out as, which is the reliable way to write a variant without opening every file up the chain:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Every character is listed with its color, how many pixels it covers, which file in the chain set it and what that file says it is for. The path may be given the short way, `mypack:block/panel`, or in full. A character showing 0 pixels is one the palette names and the rows never use, which is usually a typo in a row.

**Drawn images are kept on disk** in `rdploader/pixelmap-cache`, under a folder per namespace and named after the texture with a hash of its source on the end. The hash covers the whole chain, the map itself and every template above it, so editing a template changes the stamp of every variant that inherits from it and they are all redrawn. When a map is redrawn its older files are swept away.

The folder is also gone over every time the packs are scanned, and any image whose map no pack provides any more is deleted, along with any folder left empty. Rename a texture, drop a pack, delete a map, and its cached image goes with it rather than sitting there for good. Deleting the whole folder costs nothing but the time to draw them again, and it is skipped when packs are scanned, so it is never mistaken for a pack.

A PNG always wins. If both `panel.png` and `panel.png.json` exist, the PNG is served and the map is never drawn, so a generated texture can be replaced by a painted one later without changing anything that points at it.

**Nobody has to write these files by hand.** The repository ships scripts for the whole round trip in `pixelmap/`: `png_to_pixelmap.py` turns one PNG into a map, `convert_pack.py` does it for every texture a pack holds, and `verify_pack.py` draws a converted pack's maps and compares them to the PNGs they came from, so a conversion can be trusted before the originals are put aside.

### Traps worth knowing

*models, blockstates and textures*

**A model naming a finished vanilla model inherits vanilla's textures too.** `torch`, `ladder`, `oak_door_bottom_left` and `wheat_stage0` all carry their own textures, so a model pointing at one gets vanilla's look no matter what you put beside it. Parent models such as `cube_all`, `cross` and `crop` take their textures from the model that names them and behave, and so do the door, trapdoor and gate templates.

**Names come from the language file.** A block or item shows a raw key until `lang/en_us.json` gives it one, and the keys are the game's own: `block.mypack.ruby_ore` for a block and the item that places it, `item.mypack.ruby` for an item, `itemGroup.mypack.tab` for a creative tab, `fluid_type.mypack.molten_ruby` and `fluid.mypack.molten_ruby` for a fluid, `effect.mypack.ruby_sight` for a potion effect, `entity.mypack.angry_cow` for an entity variant, `biome.mypack.ruby_forest` for a biome. One name each; nothing on this version wants a key written twice.

## Making vanilla treat your block properly

*blocks and items*

Vanilla checks for its own blocks by identity in a dozen places, so a pack block that should obviously work often doesn't. Two keys cover it.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** lists the plant types your block supports, so saplings, crops and flowers can be planted on it: `plains`, `desert`, `beach`, `cave`, `water`, `nether` and `crop`. **1.21.1** has no plant types at all; there `bush` in `behavesAs` does what `plains` did, a plant's own soil list decides the rest, and the key is read and ignored.

**`behavesAs`** makes vanilla treat your block like one of its own:

| Value     | What it does                                                                                                      |
| --------- | ----------------------------------------------------------------------------------------------------------------- |
| `till`    | A hoe turns it into farmland, or into whatever `hoeTillsInto` in the config names                                 |
| `path`    | A shovel turns it into a dirt path, or into whatever `shovelPathBecomes` names                                    |
| `bush`    | Flowers, grass and saplings can be planted on it and stay on it, as on dirt. The same as `plains` in `plantTypes` |
| `animals` | Animals spawn on it in the light, as they do on grass                                                             |

### Spawn and weather shields

A block can keep mobs from spawning around it, keep the weather off the ground around it, or both.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** stops natural spawning in a cube around the block, `radius` blocks out in every direction, up and down included. Spawners, spawn eggs, commands and breeding still work. It works as soon as the block is placed and stops when it is broken.

| Key        | Value                         | Default   | What it does                                                                                                         |
| ---------- | ----------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 to 128                      | 32        | How far the block reaches                                                                                            |
| `mobs`     | `hostile`, `passive`, `all`   | `hostile` | Which mobs are stopped: monsters, everything else, or both                                                           |
| `entities` | list of entity ids or `#tags` | none      | Stops only these, still within `mobs`. A `#tag` stops every entity in that tag. An unknown id is logged and left out |

**`blocksWeather`** keeps rain and snow off every column within `radius` blocks across, at any height. No snow settles there, seasonal snow included, water does not freeze, cauldrons do not fill and lightning does not strike. Players with RDPL see no rain or snow falling there, and hear no rain. Snow already on the ground still melts. A dimension with its own weather renderer still draws its rain there.

| Key      | Value    | Default | What it does                      |
| -------- | -------- | ------- | --------------------------------- |
| `radius` | 1 to 128 | 32      | How many blocks across it reaches |

## Items

*blocks and items*

`<namespace>/items/*.json`

Each key inside `variants` is an item, registered under the pack's namespace, so a file holding `ruby_apple` and `dried_ruby_apple` registers `mypack:ruby_apple` and `mypack:dried_ruby_apple`; the file's own name is only a grouping. Each one's model is generated from `textures/item/<name>.png` unless the pack ships `models/item/<name>.json`.

Every key, shown at once. A real file writes only the ones it needs. A key marked for one type is read only by that type.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Item types

*items*

| Type            | What you get                                                                                                            |
| --------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `basic`         | A plain item. Used when `type` is missing                                                                               |
| `food`          | Eaten, with hunger and saturation                                                                                       |
| `drink`         | Drunk rather than eaten, returning an empty container                                                                   |
| `tool`          | Pickaxe, axe, shovel, hoe or sword from a material                                                                      |
| `armor`         | Helmet, chestplate, leggings or boots from a material                                                                   |
| `seed`          | Plants one of your crops                                                                                                |
| `potion`        | Applies your potion effects when used                                                                                   |
| `potion_bottle` | Holds your potion types, and shows them in a creative tab                                                               |
| `portway`       | Travels to a portway: opens the menu of every stop, or goes to the one it is bound to. See [Portways](#portways)        |
| `container`     | A pouch: an inventory carried in the hand, or worn, see [Containers](#containers)                                       |
| `bow`           | A bow with its own durability, repair item, arrow damage, arrow speed, draw time and spread. Its keys are written below |

A `potion_bottle` lists what it can hold with `potionTypes`, an array of potion type names such as `["mypack:ruby_tonic"]`. One with an empty list registers nothing, and the log says so.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Key         | Meaning                                                                                                                                            |
| ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | An item name, such as another `potion_bottle` or `minecraft:splash_potion`. Gunpowder in the brewing stand turns this bottle into it. Default none |
| `lingering` | An item name that dragon's breath turns the `splash` form into, so it needs `splash`. Default none                                                 |

A plain item with `locates` is a locator compass. A right-click searches for the nearest place of that name and points the item at it, and the holder is told where the needle settled. The name is a vanilla structure such as `Village`, a biome id such as `minecraft:river`, or a name registered with `locateAs`. The item stacks to 1, and `cooldown` sets how long it refuses another search.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

A `locates` name that starts with `#` is a structure tag: the item finds the nearest structure in that tag.

The target is kept in the stack, so the item keeps pointing at it until the next right-click, and it spins in any other dimension. The needle is drawn by the item's own model, which takes the same `angle` override as the vanilla compass, one entry per frame:

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

A plain item with `sleepingBag` is a sleeping bag. Right-click the top of a solid block at night and the holder lies down on the block above. It needs the same conditions as a bed: night, a dimension that allows sleeping, and no hostile creature within eight blocks. The night is skipped when every player is asleep, as with beds. Waking up does not change the spawn point, and the bag stays in the inventory. `cooldown` keeps it from being used again straight away.

### Music discs

*items*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Key                  | Type          | Default | What it does                                                                                     |
| -------------------- | ------------- | ------- | ------------------------------------------------------------------------------------------------ |
| `jukebox`            | object        | none    | Required for a `record` item. Without it, or without `jukebox.sound`, the item registers nothing |
| `jukebox.sound`      | sound name    | none    | The song a jukebox plays                                                                         |
| `jukebox.ticks`      | int, 1 and up | none    | The song's length in ticks. Left out, the song never ends on its own                             |
| `jukebox.comparator` | int, -1 to 15 | `-1`    | The redstone level a jukebox gives while the disc plays. `-1` gives level 1                      |

### Item file keys

*items*

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ],
  "variants": {
    "commlink": {}
  }
}
```

| Key                   | Required      | Value                                                | Default                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| --------------------- | ------------- | ---------------------------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | yes           | object of variant name to variant                    |                        | One item per entry. The key is its registry name, and names its model, its texture and its lang key                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `type`                | no            | one of the types above                               | `basic`                | Which type the item takes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creativeTab`         | no            | tab name                                             | none                   | The tab it appears in, see [Creative tabs](03-blocks-and-items-2.md#creative-tabs)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `material`            | tool, armor   | material name                                        | none                   | Which of your materials it is made from                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                  | none                   | Which tool it is. A `sword` is a 1.12.2 tool rather than a vanilla sword: it hits for 3 plus the material's `damage`, mines the blocks whose `harvestTool` is `sword`, takes mining enchantments, and neither sweeps nor cuts cobwebs                                                                                                                                                                                                                                                                                                       |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                      | none                   | Where it is worn. `helmet`, `chestplate`, `leggings` and `boots` also work                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `eat`                 | food          | boolean                                              | `false`                | `true`: uses the eating animation. `false`: no eating animation                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `alwaysEdible`        | food          | boolean                                              | `false`                | `true`: can be eaten on a full hunger bar. `false`: only when hungry, as vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `useDuration`         | drink, potion | int, ticks                                           | `32`                   | For `drink` and `potion`: how long drinking it takes, in ticks (20 ticks = 1 second). Other types ignore it                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `attackReach`         | no            | float, blocks                                        | `3.0`                  | How far a blow with the item in the main hand reaches. It also holds for right-clicking creatures. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `sweep`               | no            | object                                               | none                   | Also hurts other creatures around a full-strength blow. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `combo`               | no            | object                                               | none                   | Blows struck within `window` ticks of each other step through `steps`. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `fireSeconds`         | no            | int, 0 or more                                       | `0`                    | Sets the creature it hits on fire for this many seconds. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `fireSkips`           | no            | list of entity ids or kinds                          | none                   | Creatures a landed blow never sets on fire, such as the ones `finisher` already handles. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `finisher`            | no            | object                                               | none                   | A finishing blow against the listed mobs, struck after the game's own blow. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chargeLeap`          | no            | object                                               | none                   | Hold use and release to launch the player. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `landingSlam`         | no            | object                                               | none                   | Landing after enough air time hurts and affects everything nearby. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `onHit`               | no            | array of objects                                     | none                   | Each entry applies a potion effect and/or area damage when a blow lands. See [Weapons](#weapons)                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `unbreakable`         | no            | boolean                                              | `false`                | The item takes no wear and shows no damage bar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `noBlockBreak`        | no            | boolean                                              | `false`                | A swing with the item in the main hand breaks no block, as a creative sword does                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `attackSpeed`         | no            | float                                                | to suit the tool class | For `tool`, the attack speed attribute, the way a sword is `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `cooldown`            | no            | int, ticks                                           | `0`                    | For `food`, `drink` and `potion`, how long the item refuses re-use after being consumed; for an item that `rolls`, how long between rolls; for an item that `runs`, how long before the next right-click, shown as the vanilla item cooldown sweep                                                                                                                                                                                                                                                                                          |
| `container`           | drink         | item name                                            | none                   | What is left behind, such as a bottle. On a `container` item this key is the pouch's own settings instead, see [Containers](#containers)                                                                                                                                                                                                                                                                                                                                                                                                    |
| `crop`                | seed          | block name                                           | none                   | The crop it plants                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `soil`                | seed          | block name                                           | `minecraft:farmland`   | What it can be planted on                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `rolls`               | no            | `coin`, `d6`, `2d6+1`, a die or deck                 | none                   | For a plain item, a right-click rolls it as `/rdplserver game` would and tells the pack's default audience. See [Dice and decks](08-game-modes.md#dice-and-decks)                                                                                                                                                                                                                                                                                                                                                                           |
| `rollStore`           | no            | objective name                                       | none                   | For an item that `rolls`, the scoreboard objective that takes the roll's total as the holder's score each time it is used. An objective that does not exist refuses the roll with a chat line                                                                                                                                                                                                                                                                                                                                               |
| `locates`             | no            | `Village`, `minecraft:river`                         | none                   | For a plain item, a right-click finds the nearest place of that name and points the item at it, as a compass does. The name is a vanilla structure or biome, or one registered with `locateAs`. The item stacks to 1. See the locator compass paragraph above                                                                                                                                                                                                                                                                               |
| `locatesEye`          | no            | boolean                                              | `false`                | `true`: for an item that `locates`, a right-click that finds the place also throws an ender eye from the holder toward it, flying as a vanilla eye of ender does                                                                                                                                                                                                                                                                                                                                                                            |
| `locatesSound`        | no            | sound event id                                       | none                   | For an item that `locates`, a sound played to the holder on each right-click, such as `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `locatesRange`        | no            | int, blocks                                          | `0`                    | For an item that `locates`, how far away the place may be, measured flat from the holder. A place farther off counts as not found. `0` sets no limit                                                                                                                                                                                                                                                                                                                                                                                        |
| `passesTurn`          | no            | boolean                                              | `false`                | `true`: for a plain item, a right-click passes the holder's turn as `/rdplserver game pass` does. `false`: a right-click does not pass the turn. See [Taking turns](08-game-modes.md#taking-turns)                                                                                                                                                                                                                                                                                                                                          |
| `portway`             | portway       | object                                               | none                   | The settings of a travel item: the [portway keys](#portways) that apply to a trip, plus `consume` and `bind`. See [Travel items](#travel-items)                                                                                                                                                                                                                                                                                                                                                                                             |
| `sleepingBag`         | no            | boolean                                              | `false`                | `true`: for a plain item, a right-click on top of a block lays the holder down to sleep, skipping the night as a bed does. It never sets the spawn point and is not used up. Works only where sleeping is allowed. Ignored with `locates`, `rolls` or `passesTurn`. `false`: a right-click does not lay the holder down                                                                                                                                                                                                                     |
| `curioSlot`           | no            | a Curios slot name                                   | none                   | The Curios slot the item can be worn in, for any type of item. Ignored when Curios is not installed                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `wornEffects`         | no            | list of effects                                      | none                   | Potion effects held on the wearer while the item is in its Curios slot, as `potion`, `amplifier`, `ambient` and `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                             |
| `wornAttributes`      | no            | list of attribute changes                            | none                   | Attribute changes held on the wearer while the item is in its Curios slot, as `attribute`, `amount` and `operation`                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `needs`               | no            | object                                               | none                   | What a player must meet to use the item at all. A player who does not meet it cannot right-click or strike with the item, and is told they cannot use it yet. The keys are `advancement` and the standing keys of a gate's `unlock`: `team`, `notTeam`, `anyTeam`, `tag`, `objective` with `scoreAtLeast`, and `scoreOf`                                                                                                                                                                                                                    |
| `fallImmune`          | no            | boolean                                              | `false`                | Armor only. `true` on a `feet` piece: whoever wears it takes no fall damage. Another slot or another type logs an error and the key is ignored                                                                                                                                                                                                                                                                                                                                                                                              |
| `explosionResistance` | no            | float, 0 to 1                                        | `0`                    | Armor only. The share of explosion damage taken off, `0.1` is ten percent. Summed over the worn pieces and capped at `1`. It comes off before armor points count                                                                                                                                                                                                                                                                                                                                                                            |
| `knockbackResistance` | no            | float, 0 to 1                                        | `0`                    | Armor only. Knockback resistance added while the piece is worn in its own slot, `0.6` is sixty percent, and `1` is none at all. It adds to the generic knockback resistance of the wearer and is gone when the piece comes off                                                                                                                                                                                                                                                                                                              |
| `attractItems`        | no            | object                                               | none                   | Pulls dropped items toward the holder every tick: on armor while it is worn, on any other item while it is in the main hand                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `heldSound`           | no            | sound name                                           | none                   | A sound that loops for the player holding the item in either hand, such as the hum of a beam sword, and stops the moment it is swapped out or put away. Only the holder hears it, and it plays at full volume with no direction. The sound needs no `sounds.json` entry of its own beyond the one that names the file                                                                                                                                                                                                                       |
| `firework`            | no            | object                                               | none                   | A right-click launches or bursts a firework, for any type of item. See [Fireworks](#fireworks)                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `runs`                | no            | function id                                          | none                   | For a plain item, a right-click, in the air or on a block, runs the function as and at the holder, on the server. It runs after the fixed use of `rolls`, `locates`, `passesTurn` or `sleepingBag` when the item has one. A function no pack provides is logged and nothing runs. Without it a right-click does what it did before                                                                                                                                                                                                          |
| `script`              | no            | text                                                 | none                   | A script to run on right-click, see [Scripting](09-control-1.md#scripting). It may be set together with `runs`. A script whose result is `"cancel"` skips the item's cooldown                                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile`          | no            | path                                                 | none                   | The same, as a path under `scripts/` ending in `.js`, see [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `requires`            | no            | list of mod ids or pack namespaces                   | none                   | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight`              | no            | number from 0 up                                     | none                   | Carried weight of one of this item (for a block, of its item), in the weights files' unit. Beats every weights file entry. See [Item weights](04-crafting-loot-and-trade.md#item-weights)                                                                                                                                                                                                                                                                                                                                                   |
| `fireResistant`       | no            | boolean                                              | `false`                | `true`: the dropped item does not burn in fire or lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rarity`              | no            | `common`, `uncommon`, `rare`, `epic` or a chat color | `common`               | Sets the item's rarity, which colors its name. A color such as `gold` or `dark_purple` works too. It beats every variant's own `rarity`. An unknown name logs an error and the item becomes `common`                                                                                                                                                                                                                                                                                                                                        |
| `rarityWhen`          | no            | list of objects                                      | none                   | A rarity that depends on the stack. Each entry has a `rarity`, written as above, and `nbt` (SNBT the stack's `minecraft:custom_data` must contain), `damage` (the stack's damage value), or both. The first entry that matches wins, over `rarity`. A stack given its own `minecraft:rarity` component keeps that                                                                                                                                                                                                                           |
| `glint`               | no            | boolean                                              | unchanged              | `true`: the item always shows the enchantment glint. `false`: it never does, even when enchanted                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enchantability`      | no            | int, 0 or more                                       | unchanged              | How good the enchantments a table gives the item are. Gold is 22. It does not make an item enchantable: a table still takes only an unstackable item with durability, or one an enchanting rule allows, and offers only enchantments that fit it                                                                                                                                                                                                                                                                                            |
| `full3d`              | no            | boolean                                              | by `type`              | `true`: held like a tool or sword. `false`: held like a plain item. It picks the parent of the generated model, so it does nothing when the pack ships its own item model                                                                                                                                                                                                                                                                                                                                                                   |
| `attributes`          | no            | object                                               | none                   | Attribute modifiers added to the item's own, such as `{"attackDamage": 4}`. The long form, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, also sets the `operation` (`0` adds, `1` multiplies the base, `2` multiplies the total) and the `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` or `head`. With no slot, the item's natural slot is used: its armor slot for armor, mainhand otherwise. The modifiers add to the item's own, and a stack that carries attribute modifiers of its own is left alone |
| `repair`              | no            | `false`, or an item id, `#tag` or `*`                | none                   | `false` refuses anvil repair, though two of the same item still combine. A string is what repairs the item, at vanilla cost. `true` or an empty string logs an error and leaves repair alone. The item's own `repair` wins over any anvil rule file. On a `bow` a string stays the bow's own repair material, as before                                                                                                                                                                                                                     |

### Fireworks

*items*

A `firework` object on any item, whatever its `type`, makes a right-click launch a rocket. The rocket is a vanilla one, so its flight, its vanilla burst and its damage work as usual, and the item's own particle bursts come on top.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Key          | Required | Value                     | Default  | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | -------- | ------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | no       | object                    | none     | A right-click with the item launches or bursts a firework                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `replaceUse` | no       | boolean                   | `false`  | `false`: an item with a right-click of its own (food, drink, a tool, `rolls`, `locates` and so on) keeps it, and the firework fires only while sneaking. An item with no use of its own fires on a plain click. `true`: a plain click always fires and the item's own use is lost                                                                                                                                                                                                       |
| `mode`       | no       | `launch` or `burst`       | `launch` | `launch`: a rocket rises for `flight` and bursts. `burst`: the rocket bursts at once at the target                                                                                                                                                                                                                                                                                                                                                                                      |
| `on`         | no       | `block`, `air` or `both`  | `block`  | `block`: right-click a block, and the rocket stands on the clicked face like a vanilla one. `air`: right-click in the air, and it starts 2 blocks along the look. `both`: either                                                                                                                                                                                                                                                                                                        |
| `flight`     | no       | int `0` to `3`            | `1`      | Flight time as in vanilla, where `1` is about a second                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `consume`    | no       | boolean                   | `true`   | `true`: one item is used per launch. Creative never uses one. `false`: no item is used up                                                                                                                                                                                                                                                                                                                                                                                               |
| `dispense`   | no       | boolean                   | `true`   | `true`: a dispenser fires the item as a rocket: `launch` from the side it faces, `burst` at the block in front. `false`: the dispenser drops the item as it does without `firework`                                                                                                                                                                                                                                                                                                     |
| `explosions` | no       | list                      | none     | The vanilla bursts, each with the keys below. An empty list means no vanilla burst and no vanilla damage                                                                                                                                                                                                                                                                                                                                                                                |
| `detonate`   | no       | function id or object     | none     | A function run at the rocket's position each time it detonates, on the server. The `firework_burst` script event fires at the same moment. A function no pack provides is logged and nothing runs. The object form takes `runs`, `script` or `scriptFile`, `args` and `include`, all optional, as in [Scripts in any definition](09-control-1.md#scripts-in-any-definition). The function runs first, then the script, with `pos` bound. A failing script is logged and changes nothing |
| `burst`      | no       | object or list of objects | none     | The item's own bursts: item particles thrown from the rocket's position when it detonates. A single object counts as a list of one                                                                                                                                                                                                                                                                                                                                                      |

**Keys of an `explosions` entry**

| Key                | Required | Value                                                    | Default                     | What it does                                                      |
| ------------------ | -------- | -------------------------------------------------------- | --------------------------- | ----------------------------------------------------------------- |
| `shape`            | no       | `small_ball`, `large_ball`, `star`, `creeper` or `burst` | `small_ball`                | The vanilla shape of that burst                                   |
| `colors`, `fade`   | no       | list of hex colors                                       | `colors` white, `fade` none | The colors and the colors it fades to, as vanilla dyes            |
| `trail`, `twinkle` | no       | boolean                                                  | `false`                     | `true`: gives vanilla's trail and flicker. `false`: gives neither |

**Keys of a `burst` entry**

| Key        | Required               | Value                                    | Default                                         | What it does                                                                                                                                                                                                                                                          |
| ---------- | ---------------------- | ---------------------------------------- | ----------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | yes                    | item name                                | none                                            | The item whose icon the particles show. Without it the entry is left out with an error in the log                                                                                                                                                                     |
| `texture`  | no                     | texture path                             | none                                            | A particle drawn from a texture instead of an item: `mypack:particle/popcorn` is `assets/mypack/textures/particle/popcorn.png`. Needs RDPL on the client, a client without it sees no particle from this entry. With both `particle` and `texture`, `texture` is used |
| `count`    | no                     | int `1` to `200`                         | `40`                                            | How many particles                                                                                                                                                                                                                                                    |
| `speed`    | no                     | float                                    | `0.3`                                           | Particle speed, in blocks per tick                                                                                                                                                                                                                                    |
| `pattern`  | no                     | `sphere`, `ring`, `fountain` or `points` | `sphere`                                        | `sphere`: every direction. `ring`: a flat horizontal circle. `fountain`: an upward cone. `points`: the `points` list                                                                                                                                                  |
| `points`   | with `pattern: points` | list of `[x, y, z]`                      | none                                            | One particle per point, thrown along that direction scaled to `speed`. `count` is ignored. Without a usable point the entry is left out                                                                                                                               |
| `spread`   | no                     | float `0` to `1`                         | `0`                                             | Random jitter added to each direction                                                                                                                                                                                                                                 |
| `delay`    | no                     | int `0` to `40`                          | `0`                                             | Ticks after the detonation that this entry fires, from where the rocket burst                                                                                                                                                                                         |
| `sound`    | no                     | sound name                               | the blast when `explosions` is empty, else none | A sound the server plays at the detonation. The vanilla burst plays its own                                                                                                                                                                                           |

**Any shape is data.** A `points` pattern takes the directions you write, so a heart, a letter or a ring of kernels needs no code. Give it as many entries as the shape needs, and use `delay` to draw one after another.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Crafting a firework**

A pack can craft a rocket and a star as recipes of their own. The recipes are dynamic, so neither is in the recipe book or JEI. A crafted rocket launches with the flight and the vanilla bursts from its grid, not the `flight` and `explosions` of the item's `firework` object, and its own `burst` entries still come from that object. A crafted rocket with no star has no vanilla bursts, and the `explosions` are not added, as in vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Keys of a firework rocket recipe**

| Key         | Required | Value                                    | Default                                | What it does                                                                                                           |
| ----------- | -------- | ---------------------------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `type`      | yes      | `resourcedatapackloader:firework_rocket` | none                                   | The recipe type                                                                                                        |
| `result`    | no       | item object with `id` and `count`        | `minecraft:firework_rocket`, count `3` | The crafted rocket                                                                                                     |
| `paper`     | no       | item object                              | `minecraft:paper`                      | The one paper the grid takes                                                                                           |
| `powder`    | no       | item object                              | `minecraft:gunpowder`                  | The flight: the number of powder in the grid, from `1` to `maxPowder`                                                  |
| `star`      | no       | item object                              | `minecraft:firework_star`              | Each star in the grid adds its vanilla burst, from its `Explosion`. A star with none adds nothing. Any number of stars |
| `maxPowder` | no       | int `1` to `3`                           | `3`                                    | The most powder the grid takes                                                                                         |

**Keys of a firework star recipe**

| Key                   | Required | Value                                                    | Default                                                                       | What it does                                                                                                                     |
| --------------------- | -------- | -------------------------------------------------------- | ----------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | yes      | `resourcedatapackloader:firework_star`                   | none                                                                          | The recipe type                                                                                                                  |
| `result`              | no       | item object with `id` and `count`                        | `minecraft:firework_star`, count `1`                                          | The crafted star                                                                                                                 |
| `powder`              | no       | item object                                              | `minecraft:gunpowder`                                                         | Exactly one in the grid makes a new star. With none, the grid fades one star of the result item: its dyes become the fade colors |
| `shapes`              | no       | list of objects with `ingredient` and `shape`            | fire charge `large_ball`, gold nugget `star`, head `creeper`, feather `burst` | The shapes. A listed `shapes` replaces the vanilla list. At most one shape item in the grid                                      |
| `shapes[].ingredient` | yes      | item object                                              | none                                                                          | The item that gives the shape                                                                                                    |
| `shapes[].shape`      | yes      | `small_ball`, `large_ball`, `star`, `creeper` or `burst` | none                                                                          | The vanilla shape it gives                                                                                                       |
| `flicker`             | no       | item object                                              | `minecraft:glowstone_dust`                                                    | Adds the vanilla flicker. At most one in the grid                                                                                |
| `trail`               | no       | item object                                              | `minecraft:diamond`                                                           | Adds the vanilla trail. At most one in the grid                                                                                  |

The dyes in the grid give the colors, as in vanilla. A pack star item shows the same colors and shape tooltip as a vanilla star. An ingredient that matches two keys, such as a powder that is also a star, matches the first key checked, so overlapping powder and star ingredients are not supported.

**The trigger is a right-click.** Throwing and hitting are not triggers, since no item key models them. `cooldown` is the ordinary item key and is applied after a launch. A rocket with `explosions` hurts nearby creatures exactly like a vanilla rocket, and with an empty list it does no damage. The elytra boost is not covered.

### Item variant keys

*items*

| Key          | Required    | Value                                | Default  | What it does                                                                                                                                                                                                                                                |
| ------------ | ----------- | ------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | no          | 1 to 64                              | `64`     | Stack size                                                                                                                                                                                                                                                  |
| `rarity`     | no          | `common`, `uncommon`, `rare`, `epic` | `common` | Name color in the tooltip                                                                                                                                                                                                                                   |
| `healAmount` | food        | int, half drumsticks                 | `0`      | Hunger restored                                                                                                                                                                                                                                             |
| `saturation` | food        | float                                | `0.0`    | Saturation restored                                                                                                                                                                                                                                         |
| `tags`       | no          | list of tag ids                      | none     | Item tags this variant is written into; the tag files are generated for you                                                                                                                                                                                 |
| `potion`     | food, drink | `potion,duration,amplifier`          | none     | An effect applied when the variant is eaten or drunk. A fourth part, `true`, makes it ambient. A beneficial effect is named in green in the tooltip, followed by the amplifier in Roman numerals when it is above 0, and no effect it gives shows particles |
| `potions`    | food, drink | list of objects                      | none     | Several effects applied when the variant is eaten or drunk, each with `potion` (an effect name), `duration` (ticks, `200`), `amplifier` (`0`) and `chance` (percent, `100`; each entry rolls on its own)                                                    |

### Weapons

*items*

An item can reach farther than the game's `3.0` blocks, hurt the creatures around its target, or step through a chain of blows. The keys go in the item file, beside `attackSpeed`. The example leaves out the other keys.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` is how far a blow with the item in the main hand reaches, in blocks, above `0` and at most `64`. It also holds for right-clicking creatures. Creative mode keeps its extra reach on top, and a block is still reached only as far as the game allows.

`sweep` hurts the other creatures around the target when a blow lands at full strength, which means above 90% of the attack cooldown. It takes these keys:

| Key      | Required | Value                          | Default | What it does                                            |
| -------- | -------- | ------------------------------ | ------- | ------------------------------------------------------- |
| `shape`  | no       | `box`, `arc`, `line`, `circle` | `box`   | The shape that picks the creatures. See below           |
| `reach`  | no       | float, 0.1 to 64               | `3.0`   | How far the shape reaches, in blocks                    |
| `angle`  | no       | float, 1 to 360                | `90.0`  | For `arc`, how wide the fan is, in degrees              |
| `width`  | no       | float, 0.1 to 64               | `1.0`   | For `line`, how wide the line is, in blocks             |
| `damage` | no       | float, 0 to 10                 | `0.5`   | The share of the blow's damage that each creature takes |

- `box` is the game's own sweep: creatures beside the target, within the item's `attackReach` of the player (`3.0` without one). The other keys are ignored.
- `arc` is a fan in front of the player, `angle` degrees wide and `reach` blocks long, for creatures at about the player's height.
- `line` is a strip `width` blocks wide along the player's line of sight, `reach` blocks long.
- `circle` is every creature within `reach` blocks of the player, at about the player's height, in front or behind.

`combo` makes blows struck within `window` ticks of each other step through `steps`, one step per blow, and start over after the last one:

| Key      | Required | Value                  | Default | What it does                                                   |
| -------- | -------- | ---------------------- | ------- | -------------------------------------------------------------- |
| `window` | no       | int, ticks, at least 1 | `30`    | The longest gap between two blows that still counts as a chain |
| `steps`  | yes      | list of steps          |         | One step per blow. At least one                                |

Each step takes these keys:

| Key      | Required | Value           | Default            | What it does                                                           |
| -------- | -------- | --------------- | ------------------ | ---------------------------------------------------------------------- |
| `damage` | no       | float, 0 to 100 | `1.0`              | Multiplies the blow's damage before armor                              |
| `sweep`  | no       | object          | the item's `sweep` | Replaces the item's `sweep` for this blow, with the same keys as above |

Only a blow at full strength moves a combo on or sweeps. A weaker blow resets the combo and gets neither the step's damage nor a sweep. Progress is kept per player in memory and is never saved. Logging out, switching to another item, or letting `window` run out resets it. A sweep never hurts the player, the target, allies, spectators or marker armor stands, and each creature takes `damage` times the blow after the step's multiplier. A blow whose base damage is not above the target's last damage is dropped by the hurt resistance before the step's multiplier applies, so a step cannot raise it; this matters only at an attack speed of 2 or more.

`fireSeconds` sets the target on fire for that many seconds on every blow of the item that lands, in whole seconds, `0` or more. `fireSkips` lists the creatures it never sets alight, by id or kind (`"fireSkips": ["#skeleton"]` with a finisher on skeletons), written as `finisher.targets`; without `fireSeconds` it does nothing and the log says so.

`finisher` strikes a second blow at the end of the same tick, after the game's own blow has landed in full, with its knockback, sweep and wear. It only acts on a target that is still alive then, and on a mob its `targets` list names:

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Key          | Required | Value                                | Default   | What it does                                                                                                                              |
| ------------ | -------- | ------------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | yes      | list of entity ids                   |           | The mobs that get the finishing blow. List every mob by id; the kinds `#monster`, `#creature`, `#ambient` and `#water_creature` also work |
| `health`     | no       | float above 0                        | none      | Sets the target's health to this first                                                                                                    |
| `damage`     | no       | float above 0                        | none      | Then deals this much damage, with no attacker                                                                                             |
| `damageType` | no       | damage type name                     | `generic` | The damage type of that damage. A name with no namespace means `minecraft:`, so a pack's own damage types work too                        |
| `push`       | no       | `{ "horizontal": 0, "vertical": 0 }` | none      | A random sideways push up to `horizontal` either way, and an upward push up to `vertical`, both from 0 to 100                             |

The player's own blow stays as it is, so a kill by the finisher counts as the player's: it gives experience and player-kill drops, and a [mob drops](04-crafting-loot-and-trade.md#mob-drops) `damageTypes` entry sees the finisher's damage type. A target that dies or leaves the world before the end of the tick is skipped.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` lists effects that are rolled on every landed blow. Each entry rolls its own `chance` once per blow. The potion goes to the target; with a `radius` above 0 it also goes to every creature within that many blocks of the target, never the player, teammates, spectators or marker armor stands. `extraDamage` is added to the blow on the target and dealt separately to each of those creatures, so the target is never hit twice. Area damage does not trigger the item again. `swept` also gives the potion to every creature a `sweep` hurt.

| Key           | Required | Values                | Default | Meaning                                                                                                        |
| ------------- | -------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------- |
| `potion`      | no       | potion id             | none    | The effect to apply. Leave it out for damage only; an entry with neither `potion` nor `extraDamage` is skipped |
| `duration`    | no       | int, ticks, 1 or more | `100`   | How long the effect lasts                                                                                      |
| `amplifier`   | no       | int, 0 or more        | `0`     | The effect level minus one                                                                                     |
| `chance`      | no       | float, 0 to 1         | `1.0`   | Chance per landed blow                                                                                         |
| `radius`      | no       | float, 0 to 16        | `0`     | `0` means the target only                                                                                      |
| `extraDamage` | no       | float, 0 to 100       | `0`     | Added to the blow, and dealt to each creature in the radius                                                    |
| `swept`       | no       | `true` or `false`     | `false` | Also applies the potion to the creatures a `sweep` hurt                                                        |
| `particles`   | no       | particle name         | none    | Particles on each affected creature, seen by every client                                                      |
| `sound`       | no       | sound id              | none    | Played once at the target                                                                                      |

`unbreakable` removes the item's durability, so it never wears and shows no bar. `noBlockBreak` stops a block from breaking while the item is held in the main hand, in survival and creative. Both work on RDPL items and derived items.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` works on `tool` items. Holding use charges, and releasing launches the player along the way they face, scaled by how long they held (up to `maxTicks`); releasing before `minTicks` does nothing. Charging slows walking, as drawing a bow does. `landingSlam` works on any item with weapon keys: while the item is held in the main hand, the time spent airborne is counted, and on landing after at least `minAirTicks` every creature within `radius` blocks, except the player, teammates, spectators and marker armor stands, is hurt for `damage` times the air time over `fullAirTicks` (at most 1), gets the potion, is pushed away and lifted. A plain jump is about 12 ticks of air, so keep `minAirTicks` above that unless every jump should slam. The two keys are independent.

| Key                        | Required | Values               | Default | Meaning                                                                           |
| -------------------------- | -------- | -------------------- | ------- | --------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | no       | int, 0 or more       | `10`    | Ticks of holding before a release launches                                        |
| `chargeLeap.maxTicks`      | no       | int, 1 or more       | `40`    | Ticks of holding for the full launch; below `minTicks` it is raised to `minTicks` |
| `chargeLeap.upward`        | no       | float, 0 to 8        | `1.25`  | Upward speed at full charge                                                       |
| `chargeLeap.forward`       | no       | float, 0 to 8        | `1.0`   | Forward speed at full charge                                                      |
| `chargeLeap.cooldown`      | no       | int ticks, 0 or more | `0`     | Cooldown on the item after a launch                                               |
| `chargeLeap.onGround`      | no       | `true` or `false`    | `true`  | The charge starts and launches only while standing on the ground                  |
| `landingSlam.radius`       | no       | float, 0.5 to 32     | `6`     | Blocks around the player                                                          |
| `landingSlam.damage`       | no       | float, 0 to 1000     | `0`     | Damage at full air time                                                           |
| `landingSlam.minAirTicks`  | no       | int, 1 or more       | `5`     | Air time needed for a slam                                                        |
| `landingSlam.fullAirTicks` | no       | int, 1 or more       | `35`    | Air time for full damage; below `minAirTicks` it is raised to it                  |
| `landingSlam.potion`       | no       | potion id            | none    | Effect given to each creature hit                                                 |
| `landingSlam.duration`     | no       | int ticks, 1 or more | `100`   | Length of the effect                                                              |
| `landingSlam.amplifier`    | no       | int, 0 or more       | `0`     | The effect level minus one                                                        |
| `landingSlam.knockback`    | no       | float, 0 to 16       | `0`     | Push away from the player; knockback resistance reduces it                        |
| `landingSlam.lift`         | no       | float, 0 to 4        | `0`     | Upward push on each creature                                                      |
| `landingSlam.particles`    | no       | particle name        | none    | Particles at the player's feet, seen by every client                              |
| `landingSlam.sound`        | no       | sound id             | none    | Played once at the player's feet                                                  |

A `bow` is a bow of your own. Every key is optional, and a bow with none of them is the vanilla bow.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Key          | Required | Value                           | Default   | What it does                                                                                                                                 |
| ------------ | -------- | ------------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | no       | int, 0 or more                  | `384`     | Shots before it breaks. `0` never wears                                                                                                      |
| `repair`     | no       | item id, or `#` and an ore name | none      | What mends it in an anvil. An ore name such as `#gemRuby` takes any item with that ore dictionary name                                       |
| `damage`     | no       | float, 0 or more                | `1.0`     | Multiplies the arrow's base damage. Power adds on top, as in vanilla                                                                         |
| `velocity`   | no       | float, 0 or more                | `1.0`     | Multiplies the arrow's speed. A faster arrow also hits harder, as in vanilla                                                                 |
| `drawTime`   | no       | float, 0.05 or more             | `1.0`     | Scales the 20 ticks a full draw takes. `0.5` draws in 10 ticks. The pull animation follows it, so the model's `pull` values still run 0 to 1 |
| `inaccuracy` | no       | float, 0 or more                | `1.0`     | How far arrows stray. `0` flies straight                                                                                                     |
| `ammo`       | no       | list of item ids                | any arrow | Only these items load the bow. One that is not an arrow item fires a plain arrow, and is picked up as a plain arrow                          |

The bow keys on an item of another type are logged and ignored. The model is yours: give it the usual `pull` and `pulling` overrides, as the vanilla bow's model does.

### Derived items

*items*

`<namespace>/items/*.json`

A derived item is a real item of its own that runs on another item's behavior. Name the base with `item`, the way an entity variant names its `entity`, and the file gets a copy of that item's class and fields under its own registry name. The base item is left unchanged. From there you change the item's component stats with `components`, its fields with `set`, make methods return fixed values with `returns`, and list the item in a mod's collection with `addTo`. It works on items only: a block item as the base is logged and left out, and there are no derived blocks. The item takes its model from `assets/<ns>/models/item/<name>.json` like any other item.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| Key           | Required | Value                                | Default | What it does                                                                                                                         |
| ------------- | -------- | ------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | yes      | `<mod>:<item>`                       |         | The item to copy. It must be registered when the derived item loads, so use `requires` for a mod that provides it                    |
| `components`  | no       | object of component name to value    | none    | Changes the item's component stats. See `components` below                                                                           |
| `set`         | no       | object of dotted field path to value | none    | Writes real fields of the copy. See `set` below                                                                                      |
| `returns`     | no       | object of method name to constant    | none    | Makes methods of the copy return a constant. See `returns` below                                                                     |
| `calls`       | no       | object of method name to script      | none    | Runs a script when a method is called. See `calls` below                                                                             |
| `addTo`       | no       | `<fully.qualified.Class>.<member>`   | none    | Adds the new item to a static collection of another class. See `addTo` below                                                         |
| `name`        | no       | text                                 | none    | The display name, set as the item's `minecraft:item_name` component. A `returns` entry for `getName` wins over it, and the log warns |
| `creativeTab` | no       | tab name                             | none    | The tab it appears in                                                                                                                |
| `requires`    | no       | array of mod ids                     | none    | Leaves the item out when a listed mod is not loaded                                                                                  |
| `inherits`    | no       | the parent item file                 | none    | Takes the parent's keys. A child `components`, `set` or `returns` replaces the parent's whole, it is not merged                      |

These keys keep their usual meaning on a derived item: `curioSlot` (and `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` and `needs`. A derived item with `cooldown`, `firework`, `runs`, `script`, `scriptFile` or `needs` runs them on a right-click, in the air or on a block, after the base item's own use, and a script that returns `"cancel"` skips the cooldown.

These keys do nothing on a derived item, since they belong to an RDPL item class that the copy does not have. Each one that is present is logged once and ignored: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` and `holds`. Their effect, where there is one, is already in the base item, or you write it with `components`, `set` and `returns`.

#### Naming fields and methods

Fields and methods are written with their vanilla names: `tier`, `isFoil`, `getEnchantmentValue`. The name is looked up on the base item's class first, then on each superclass above it, and the first match is used. For a method, the default methods of the interfaces are searched last.

A method that exists with several parameter lists must be named with its parameter types in parentheses, using the simple class names and no spaces: `getName(ItemStack)`, or `name(type,type)` for two parameters. A plain name is enough when only one method has it. If the name is ambiguous, the log lists the choices. A name that matches nothing is logged and that entry is skipped.

These older names are accepted as aliases, so a pack written for another version still reads:

| Where     | Alias                   | Reads as                              |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`, inside a tier     |
| `set`     | `maxUses`               | `uses`, inside a tier                 |
| `set`     | `efficiency`            | `speed`, inside a tier                |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

Most stats of a 1.21.1 item are not fields but data components: how much damage it takes, its rarity, whether it glints, whether it enchants, what a tool mines. `components` is an object of component name to value. Each value is read by that component's own codec, so it is written exactly as the component is in a `/give` command or a datapack item, in JSON. `"minecraft:max_damage": 2000` sets the damage a tool takes, and `"minecraft:tool": { ... }` writes a whole tool component with its rules. The names are the registered component names, a mod's included.

The components start as the base item's and each entry here replaces one. A value of `null` removes that component from the copy, for example `"minecraft:tool": null` to make a pickaxe that mines no faster than a bare hand. A name that is no component with a codec, or a value its codec refuses, is logged with the codec's own message and that entry is left out. The other entries still apply.

Tool and armor stats are read into components when an item is built, so changing the `tier` object does not change them. Write `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` and the like in `components` instead.

#### `set`

`set` is for real fields only: an object of dotted field paths to values. `"tier": ...` writes the field `tier` on the copy. `"tier.enchantmentValue": 30` walks into the object held by `tier` and writes there. Static fields are never written, because every item would share the change. Anything that is a component goes in `components`, not here.

| JSON value           | Field type                                         | Notes                                                                                            |
| -------------------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------ |
| number               | `int`, `long`, `short`, `byte`, `float`, `double`  | Whole numbers only for the integer types, and the value must fit the type                        |
| `true`, `false`      | `boolean`                                          |                                                                                                  |
| string               | `String`, `char`                                   | A `char` takes a string of one character                                                         |
| string               | an enum                                            | A constant name, upper or lower case                                                             |
| string               | a tier                                             | A vanilla tier name with no colon: `wood`, `stone`, `iron`, `gold`, `diamond` or `netherite`     |
| string               | `ResourceLocation`                                 | `mod:name`                                                                                       |
| string               | `Component`                                        | Plain text, shown as written                                                                     |
| string               | `ItemStack`                                        | A stack written the way pack files write stacks elsewhere. It must not come out empty            |
| string               | a registry entry such as `Item`, `Block`, `Potion` | The registry name. It must be registered. `Holder<T>` and `Supplier<T>` fields of these work too |
| array                | an array, or a `List`, `Set` or `Collection`       | Each element follows this table. A collection field is replaced whole, never added to            |
| object               | any other object                                   | A nested object, see below                                                                       |
| string `<ns>:<item>` | any other object                                   | Reuses the object that derived item built at the same path, see below                            |
| string `#<ns>:<tag>` | a `TagKey` field                                   | A tag of the field's registry, such as `#c:ingots/iron` for an item tag                          |

The registries a string can name are items, blocks, fluids, entity types, mob effects, potions, sounds, attributes, armor materials, instruments, particle types and enchantments. An enchantment is looked up once a world is running.

**Nested objects.** A JSON object under `set` has the same three keys as the file: `set`, `returns` and `addTo`. It changes a copy of the object the field holds, so the base item and everything else that shares that object keep the original. This is copy on write: only the objects along a path you write are copied, and every other field keeps pointing at the same object as the base.

A tier is copied as a new tier with the repair ingredient kept. Its fields are `uses`, `speed`, `attackDamageBonus` and `enchantmentValue`. A tier field also takes a plain tier name, so `"tier": "netherite"` sets it without copying one. Write a tier as an object only when you want new numbers. Any other enum as a nested object is refused, as is an object from a `java.` package. Arrays and collections are not walked into: a path cannot go through one, and a collection field is replaced whole from a JSON array.

A record is not copied as an object, but a dotted path can go through one: the record is rebuilt with the new value and put back. `"set": { "someRecord.size": 3 }` does that. A name that is not one of the record's fields is logged.

A string `"<ns>:<item>"` in the place of an object reuses the object of that derived item at the same path. Two derived items can share one tier that way, and the one named is built first.

#### `returns`

`returns` is an object of method name to the constant the method now returns. The copy overrides the method and hands back that value. Numbers, booleans and strings are written directly. A `Component` takes plain text, an enum takes its constant name, an item stack or a registry entry takes its name as a string, and they are looked up after every item has registered, so they can name an item that loads later. A name that is still not registered at the end is logged and the base behavior stays.

A method is refused, and the entry left out, when it is static, final, private, package-private outside the base's package, or has no return value. A constant of the wrong type is refused too. A nested object under `returns` works for methods without arguments only: it is a copy of what the method returns, patched like a nested `set` object, and the copy is what the method hands back.

#### `calls`

`calls` runs a script when the game calls a method, instead of returning a constant. The keys name methods the way `returns` does, with the parameter types when the name is overloaded. Each value is a script written like any other RDPL script: `script` for inline code or `scriptFile` for a file under `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Name   | What the script gets                                                                                                                         |
| ------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | The item itself                                                                                                                              |
| `args` | A JavaScript array of the method's arguments, in order                                                                                       |
| `rdpl` | The script API. Its world is the world among the arguments if there is one, otherwise the overworld, and its player is the player among them |

The value the script ends with becomes the method's result, converted to the return type: a number for a number type, `true` or `false` for a boolean, an object of the right class, or a string for an item stack, an enum or a registry entry, the way `returns` reads them. A script that ends with no value (`undefined`), fails, or returns a value of the wrong type leaves the base method to run, and the log says so once per method. A method with no return value is allowed here: the script runs in its place, and the base method runs only if the script fails.

The script runs on the logical server only. Where a method is called on a client, the base method runs. A method is refused, and the entry left out, when it is static, final, private, or package-private outside the base's package. When one method is named in both `returns` and `calls`, `calls` wins and the log says so.

#### `addTo`

`addTo` is `<fully.qualified.Class>.<member>`. The member is a static `Collection` field, or a static getter without arguments written with the empty parentheses, such as `com.example.Registry.items()`. Once everything has registered, the new item is added to that collection if it is not already in it, and only when the collection's element type accepts the item. Use it for a mod that keeps its own list of items, so the copy is treated like the original. Inside a nested `set` object the same key adds that object, such as a tier, to a collection.

#### What a copy does not get

A copy is a separate object with the base's fields copied, so the following do not carry over:

- Identity checks such as `== Items.IRON_PICKAXE`, and `getClass` comparisons. Code that tests for the base item does not recognize the copy.
- Registrations keyed by the base item: its model, its color handler, its tags, its JEI entries and its recipes. Give the copy its own.
- Constructor side effects, such as a registration the base's constructor made.
- Fields that are not named in `set`. Mutable ones stay shared with the base, so a list or map in one is the same list or map in the other.

#### Order and requires

A derived item whose base is another derived item, or that reuses another one's object, is built after it. If derived items depend on each other in a loop, all of them are logged and left out. A derived item whose `requires` is not met is skipped, so a base from another mod needs the same `requires`. An item name that is already registered is skipped.

Three things leave the whole item out: the base is missing, the base is a block item, or the base class is final.

#### Example: a custom drill head

Immersive Engineering keeps every drill head's numbers in one object, `perms`, held by the head item. A derived item copies that object before it writes to it, so a head of your own needs no code and no script. Copy IE's steel head and set the numbers you want. The drill takes any item that is a drill head, so the new head goes into a drill like IE's own heads.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

The pack needs two texture files besides the item file. Both recolor an IE texture, so the pack ships no PNG.

`assets/mypack/textures/item/drillhead_tungsten.png.json` is the head's icon. The item takes its model from this texture, as any pack item does.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` is the texture the drill draws on its head.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

What each entry does:

| Entry                  | What it changes                                                                                              |
| ---------------------- | ------------------------------------------------------------------------------------------------------------ |
| `perms.drillSize`      | The width and height of the area the drill breaks, in blocks                                                 |
| `perms.drillDepth`     | How many blocks deep it breaks                                                                               |
| `perms.drillSpeed`     | Mining speed                                                                                                 |
| `perms.drillAttack`    | Attack damage                                                                                                |
| `perms.maxDamage`      | How much wear the head takes before it breaks                                                                |
| `perms.texture`        | The texture the drill draws for this head: a `mod:path` under `textures/`, without the folder and the `.png` |
| `perms.repairMaterial` | The items that repair the head. A string starting with `#` is an item tag                                    |
| `perms.drillLevel`     | The mining level, a vanilla tier name: `wood`, `stone`, `iron`, `gold`, `diamond` or `netherite`             |

`perms` is a field of the head item, so `set` walks into it and copies it first. IE's steel head keeps its own numbers.

The head's tooltip shows 5x5x2, Netherite, speed 14, attack 9 and 20000 durability, and the drill draws the new texture. To change the level itself, write the bare tier name. An object under `perms.drillLevel` makes a copy of the tier with your numbers, and the tooltip still shows the name of the tier it came from, such as Diamond.

Give yourself the head and a drill that holds it:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

A copy gets none of IE's recipes for the steel head, so give the new head a recipe of its own.

#### Derived blocks

`<namespace>/blocks/*.json`

A derived block is a real block of its own that runs on another block's behavior. It works like a derived item, with `block` in place of `item`: the file gets a copy of the base block's class and fields under its own registry name, and the base block is left unchanged. A file in `blocks/` with a `block` key is read as a derived block. The copy gets its own block states, with the same properties and the same default state as the base, and its own loot table name unless the base names one, and the generated blockstate, item model and loot table, so the block draws like its base and drops itself.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Key           | Required | Value                                | Default | What it does                                                                                                                                                                                 |
| ------------- | -------- | ------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | yes      | `<mod>:<block>`                      |         | The block to copy. It must be registered when the derived block loads, so use `requires` for a mod that provides it                                                                          |
| `set`         | no       | object of dotted field path to value | none    | Writes fields of the copy, written like `set` on a derived item. It is applied before the block states are built                                                                             |
| `returns`     | no       | object of method name to constant    | none    | Makes methods of the copy return a constant, written like `returns` on a derived item                                                                                                        |
| `calls`       | no       | object of method name to script      | none    | Runs a script when the game calls a method of the copy, written like `calls` on a derived item, for example `useWithoutItem`. A script that returns nothing leaves the base behavior running |
| `name`        | no       | text                                 | none    | The display name of the block and of its item. A `getName` entry in `returns` wins for the block                                                                                             |
| `creativeTab` | no       | tab name                             | none    | The creative tab that lists the block's item                                                                                                                                                 |
| `addTo`       | no       | `<fully.qualified.Class>.<member>`   | none    | Adds the new block to a static collection of another class, written like `addTo` on a derived item                                                                                           |
| `requires`    | no       | array of mod ids                     | none    | Leaves the block out when a listed mod is not loaded                                                                                                                                         |
| `inherits`    | no       | the parent block file                | none    | Takes the parent's keys. A child `set` replaces the parent's whole, it is not merged                                                                                                         |

Field and method names, nested objects and the rules for what a copy does not get are the ones of a derived item above. A block name that is already registered is skipped. For a derived block the log rows below that say `Derived item {}` read `Derived block {}` instead.

A copy of a pack `container` or detector block behaves like its base, but container links are not carried over: they stay with the base. A detector copy fires the base's detector name. The log warns about both.

#### Log messages

`{}` stands for a name or value the log fills in.

| Message                                                                                                                   | What it means                                                                            |
| ------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` is missing or not an item name                                                    |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` or `components` is not an object                               |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | A key from the list above is on a derived item                                           |
| `An item named {} is already registered, skipping the pack definition`                                                    | The registry name is taken                                                               |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | The base item does not exist, add `requires` for its mod                                 |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | The base is a block item                                                                 |
| `A block named {} is already registered, skipping the pack definition`                                                    | The registry name of a derived block is taken                                            |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | The registry name of the block's item is taken, so the block has no item                 |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | The base block has no item to copy, so the derived block has none                        |
| `Derived block {} could not make its item, leaving it out`                                                                | An error stopped the block's item, the stack trace follows                               |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | The base block's blockstate file could not be read                                       |
| `Registered {} derived block(s) from packs`                                                                               | The summary line, with the count of derived blocks made                                  |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | The base class is final                                                                  |
| `Could not make a class for derived item {}`                                                                              | The copy's class failed to define, the stack trace follows                               |
| `Derived item {} could not be made, leaving it out`                                                                       | Another error stopped the item, the stack trace follows                                  |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | A loop through bases or reused objects, every item in it is left out                     |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` and a `getName` entry in `returns` are both set                                   |
| `Derived item {} could not take its components, the base components stay: {}`                                             | Applying the `components` of the item failed, the cause follows                          |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | A name in `components` is not a registered component, or the component has no codec      |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | The component's codec refused the value, its own message follows                         |
| `{} has no field named {}`                                                                                                | A path in `set` names no field                                                           |
| `{} has no method named {}`                                                                                               | A name in `returns` or `calls` matches no method                                         |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | An overloaded method needs `name(type,type)`                                             |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Two `returns` keys name the same method                                                  |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | The method is refused: it is static, final, private, package-private, or returns nothing |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | The constant is the wrong type for the method                                            |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | A stack or registry entry in `returns` names something that never registered             |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | A nested object on a method with parameters                                              |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | There is no source object to copy from                                                   |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | The method returned null on the base                                                     |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | The method is refused: it is static, final, private or package-private                   |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | The `calls` value is not an object with one `script` or `scriptFile`                     |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | One method is named in both keys, and only the script runs                               |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Two `calls` keys name the same method                                                    |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | The script did not compile or threw an error, logged once per method                     |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | The value cannot be turned into the method's return type, logged once per method         |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Calling the method on the base failed                                                    |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Writing a field failed, the cause follows                                                |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | A path goes through a field that is null                                                 |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | The path ends on a static field                                                          |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | A nested object on a field that is null                                                  |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | The value does not fit the field's type, see the value table                             |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | A reused object does not exist at that path                                              |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | A path or nested object goes into an array or collection                                 |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | An enum, a record as a nested object, or a `java.` object, as a nested object            |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | A path through a record names a field the record does not have                           |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | A path goes into a record field that holds no record                                     |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | A nested object has a key other than `set`, `returns` and `addTo`                        |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | A nested `set` or `returns` is not an object                                             |
| `Could not make a material named {} for derived item {}`                                                                  | The tier copy failed                                                                     |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` has no class and member                                                          |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | The member was not found                                                                 |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | The member is not a collection                                                           |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | The collection's element type does not accept the item                                   |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` failed, for example the class does not exist                                     |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | A `#` string on a tag field names no tag the registry can build                          |
| `Registered {} derived item(s) from packs`                                                                                | The summary line, with the count of items made                                           |

[Contents](../../HOWTO.md#english) · [← Previous](02-how-packs-work.md) · [Next →](03-blocks-and-items-2.md)
