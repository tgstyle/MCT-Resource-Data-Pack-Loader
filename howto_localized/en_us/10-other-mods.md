[Contents](../../HOWTO.md#english) · [← Previous](09-control-2.md) · [Next →](11-reference.md)

# Other mods

## Blast Plaster integration

*other mods*

`<namespace>/blastplaster/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Blast Plaster handles post-explosion behavior: healing craters block by block, tree-aware felling, drop control. On its own it reads one global config. Driven from a pack it answers **per dimension**, and the pack ships the decision instead of asking players to edit a config. Without pack files, or without Blast Plaster installed, nothing here does anything, and the folder is skipped with a line in the log.

Keys written at the top of the file apply everywhere; a `dimensions` block overrides them for one dimension by id. Anything a pack never names keeps whatever Blast Plaster's own config says, so a pack sets the handful it cares about and leaves the rest alone.

Every key, shown at once. A real file writes only the ones it needs.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` is the primary switch: `HEAL` restores the crater over time, `EJECT_DROPS` leaves the hole and drops roughly a third of the blocks (vanilla behavior), `VISUAL_TOSS` leaves the hole and drops nothing. When driven by a pack the default is `EJECT_DROPS` (not Blast Plaster's `HEAL`), so an unconfigured install behaves like vanilla.

| Key                                                                                                         | Value                                | What it does                                                                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | What happens after the bang                                                                                                                                                                                                                                                           |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true or false                        | `true`: those explosions are handled. `false`: they are left alone                                                                                                                                                                                                                    |
| `processPlayerIgnitedTNT`                                                                                   | true or false                        | `true`: TNT a player lit is handled with the rest. `false`: it is left alone                                                                                                                                                                                                          |
| `customEntitiesToHeal`                                                                                      | list of entity names                 | Explosions from other mods, named as `modid:entity`                                                                                                                                                                                                                                   |
| `healFullTrees`                                                                                             | true or false                        | `true`: a tree clipped by a blast is taken or restored whole. `false`: it is sheared through                                                                                                                                                                                          |
| `maxTreeSize`                                                                                               | number                               | The most blocks one tree may claim before it is left alone                                                                                                                                                                                                                            |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | numbers                              | How long before mending starts, and how ragged its pace is                                                                                                                                                                                                                            |
| `overrideBlocks`                                                                                            | true or false                        | `true`: mending overwrites what has since been built in the hole. `false`: mending leaves that alone                                                                                                                                                                                  |
| `enableFakeTossedBlocks`                                                                                    | true or false                        | `true`: the debris flies out of the blast. `false`: no debris flies out                                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | true or false                        | `true`: the bright flash at the moment of the blast. `false`: no flash                                                                                                                                                                                                                |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | numbers                              | How long the flash lasts, how bright it burns, how many particles it throws and how many times it pulses                                                                                                                                                                              |
| `enableExplosionSmoke`                                                                                      | true or false                        | `true`: the column of smoke afterwards. `false`: no smoke                                                                                                                                                                                                                             |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | numbers                              | How long the smoke lingers and how thick it stands                                                                                                                                                                                                                                    |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true or false                        | `playerTNTAlwaysDrops` `true`: a player's own TNT always drops real items and removes the blocks, whatever the explosion mode; `false`: it follows the mode. `playerTNTDropFullBlocks` `true`: those drops are the full blocks, as with silk touch; `false`: the blocks' normal drops |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true or false                        | `enableDropSuppression` `true`: in the heal and toss modes no stray item (seeds, sticks, vines) spawns from a blast; `false`: they can spawn. `dtSpecialDrops` `true`: Dynamic Trees blocks drop the tree's plain log and sticks; `false`: full Dynamic Trees items                   |
| `preventMobDrops`                                                                                           | true or false                        | `true`: mobs killed by a blast drop nothing. `false`: they still drop                                                                                                                                                                                                                 |
| `blockConversions`                                                                                          | list of rules                        | What a blasted block turns into instead of returning as it was, so a build wears down one step per blast                                                                                                                                                                              |

`blockConversions` decides what a blasted block turns into instead of coming back as it was. A rule reads `<source>=<result>[@chance]`: the source is a block id, or a block tag with a leading `#`; the result is a block id, or `nothing` to leave the space empty; the chance runs 0.0 to 1.0 and defaults to 1.0. The first matching rule wins, so specific rules go above broad ones, and a block that is already some rule's result is never converted again — a wall gives up one step per blast rather than wearing away to nothing.

**Fully vanilla appearance:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` and `playerTNTAlwaysDrops` all `false`. Each key is per-dimension-capable.

**Vanilla clients** see nothing unusual. The flash is the only feature that places a block, so with `vanillaClients` set to `true` it is forced off; everything else is particles and items a plain client understands.

Not pack keys: Blast Plaster's debug logging and its log-to-leaves pairing (tree identification must be one answer game-wide). Both stay in Blast Plaster's own config.

## Recipe viewer files

*other mods*

`data/<namespace>/viewer/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. A viewer file shapes what the recipe viewer shows without changing the game: it adds description pages, hides items, fluids, recipes and whole categories, adds item stacks, tells variants of an item apart, names catalysts and collects items into groups. It works with JEI, REI and EMI, and does nothing without one of them; the table after the keys says what each viewer reads.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Key                | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, namespaces or `config:` options that must be present, as in every pack file                                                                                                                                                                                                                                                                                                                                                                             |
| `info`             | Each entry lists `items` and a `text`. The text is a language key, translated from the pack's `assets/<namespace>/lang` when the page is drawn. An item written as `#name` is every item of that item tag                                                                                                                                                                                                                                                     |
| `hide_recipes`     | The keys of a recipe selector (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) hide crafting recipes by id; other recipes are hidden by their category. `types` lists ids such as `minecraft:fuel` and hides each of them with its recipes; the table after the keys says which kind of id each viewer takes. An id no loaded plugin registers is logged and the category is shown as before                                 |
| `add_items`        | Item stacks added to the item list, written as an item id with optional `{nbt}`, such as `minecraft:diamond_sword{tier:2}`; the NBT becomes item data, and keys the game has no component for are kept as custom data. JEI shows one entry per item, so a stack that differs from the plain item only by custom data shows up only when `subtypes` names those keys for its item. An unknown item is logged and skipped                                       |
| `hide_items`       | Items hidden from the item list. Names are written as in a disabled file's `names`, and `#name` takes an item tag. The items stay in the game                                                                                                                                                                                                                                                                                                                 |
| `hide_fluids`      | Fluids hidden from JEI, by fluid id such as `minecraft:lava`; a name without a namespace is read as `minecraft`. A name that is not a registered fluid is logged and skipped                                                                                                                                                                                                                                                                                  |
| `subtypes`         | An object from item id to a list of top-level custom data keys. Stacks of that item whose listed values differ get their own entries and their own recipe lookups in JEI                                                                                                                                                                                                                                                                                      |
| `catalysts`        | Each entry names a JEI `category` id and the `items` shown as its catalysts, so the recipe page of that category shows them and a lookup on them finds the category                                                                                                                                                                                                                                                                                           |
| `groups`           | Each entry has an `id`, a `name` that is a language key, and `items` written as in `hide_items`. REI shows them as collapsible entries in the item list. JEI and EMI have no API for item groups, so a file that lists them is logged and the groups are not shown                                                                                                                                                                                            |
| `remove_catalysts` | Each entry names a JEI `category` id, the viewer's own such as `minecraft:smelting`, and the `items` taken off its catalysts, whichever mod added them; the category stays. Names are written as in `hide_items`. An id no plugin registers matches nothing                                                                                                                                                                                                   |
| `hide_info`        | Items written as in `hide_items`. Every description page in JEI's information category that lists one of them is hidden, whichever mod added it                                                                                                                                                                                                                                                                                                               |
| `category_order`   | Category ids, the viewer's own such as `minecraft:smelting`. The listed categories come first in that order, and the rest follow in their usual order. Files stack in load order                                                                                                                                                                                                                                                                              |
| `add_fluids`       | Fluids added to the ingredient list by fluid id, such as `minecraft:water`, 1000 mB each. A name without a namespace is read as `minecraft`. An id that is not a registered fluid is logged and skipped                                                                                                                                                                                                                                                       |
| `add_ingredients`  | Each entry has a `type` and `entries`. The type is a JEI static field written `package.Class.FIELD`, such as `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, or a REI or EMI entry type id such as `minecraft:item` or `minecraft:fluid`. The entries are registry ids, with a trailing `*` as a wildcard. It brings back only what a viewer file hid in the same load, never what another mod hid; a type or entry that is not found is logged and skipped |
| `hide_ingredients` | Same entries as `add_ingredients`; the matching ingredients are hidden from the viewer. The ingredients stay in the game. A JEI fluid type is `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` with each fluid's id, such as `minecraft:lava`                                                                                                                                                                                                                |

What each viewer reads:

| Key                | JEI                                 | REI                                                                                                                                      | EMI                                                                                                                    |
| ------------------ | ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `info`             | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `hide_recipes`     | yes, `types` takes JEI category ids | yes, `types` takes recipe type ids or REI category ids; a JEI vanilla id such as `minecraft:fuel` maps to REI's `minecraft:plugins/fuel` | yes, for recipes of the game's recipe manager, by the selector keys or by `types`; `types` also takes EMI category ids |
| `add_items`        | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `hide_items`       | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `hide_fluids`      | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `subtypes`         | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `catalysts`        | yes                                 | yes                                                                                                                                      | yes, `category` takes an EMI category id                                                                               |
| `groups`           | no                                  | yes, as collapsible entries                                                                                                              | no, logged as unsupported                                                                                              |
| `remove_catalysts` | yes                                 | yes                                                                                                                                      | yes, applied after every plugin has registered, so a workstation a mod adds later stays                                |
| `hide_info`        | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `category_order`   | yes                                 | yes, put first in REI's category order for the session; REI saves it to its own config only when REI saves                               | yes                                                                                                                    |
| `add_fluids`       | yes                                 | yes                                                                                                                                      | yes                                                                                                                    |
| `add_ingredients`  | same as `hide_ingredients`          | same as `hide_ingredients`; an add wins over a hide of the same entry                                                                    | same as `hide_ingredients`                                                                                             |
| `hide_ingredients` | yes                                 | yes, type `minecraft:item` or `minecraft:fluid` or any REI entry type id                                                                 | yes for items and fluids; any other type is logged and skipped                                                         |

The files are read each time the recipe viewer starts, so a change shows after the viewer has restarted.

---

[Contents](../../HOWTO.md#english) · [← Previous](09-control-2.md) · [Next →](11-reference.md)
