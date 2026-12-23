[Contents](../../HOWTO.md#english) · [← Previous](03-blocks-and-items-2.md) · [Next →](05-creatures-and-hazards-1.md)

# Crafting, loot and trade

## Disabled blocks and items

*crafting, loot and trade*

`<namespace>/disabled/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Takes blocks and items out of play without unregistering them, so worlds keep their ids and deleting the file brings everything back. Vanilla, mod and pack content are treated alike, a pack's own blocks and items included, and a disabled block disables its item just as a disabled item disables its block.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Key              | Required | Value                        | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | -------- | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `names`          | no       | list of block and item names | none    | What is disabled. Metadata as a third part, `"thermalfoundation:material:128"`, disables that one item, and `:*` every metadata. A name ending in `*` matches every name that starts with the rest. `"@tab:buildingBlocks"` matches every item in that creative tab, written with the tab's label as the case-sensitive text after `@tab:`; an unknown label logs an error that lists the known labels and matches nothing. `"*"` on its own means everything                                                                              |
| `namespaces`     | no       | list of mod ids              | none    | Every block and item of the mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `oreDict`        | no       | list of ore dictionary names | none    | Every item registered under the name, and the name is left empty                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `hideOnly`       | no       | `true` or `false`            | `false` | `true` makes this file hide what it lists in JEI and HEI only. Those blocks and items stay craftable, placeable and usable                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `untag`          | no       | list of block and item names | none    | Takes the listed items off every ore dictionary name at once. They stay in play, unlike disabled ones. Names are written as in `names`                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hideCategories` | no       | list of JEI category ids     | none    | JEI recipe categories to hide, by the id JEI gives the category, such as `minecraft.smelting` for furnace recipes. Every listed category disappears from JEI and HEI, with its recipes. Read from every file, whatever `hideOnly` says, and it changes nothing for the game itself. An id no loaded plugin registers is logged as an error and the category is shown as before. It does nothing without JEI or HEI. A pack that hides categories without a disabled file does it in a [viewer file](10-other-mods.md#recipe-viewer-files). |
| `fluids`         | no       | list of fluid names          | none    | Every item that holds one of these fluids, such as a filled bucket, a tank item or a canister, is disabled like a listed item, so it cannot be used, placed or picked up and the fluid cannot be poured out of it. Names are 1.12.2 fluid names such as `lava`; one that is not a registered fluid is logged as an error                                                                                                                                                                                                                   |
| `dimensions`     | no       | list of dimensions           | none    | Limits what the file disables for use, placing, picking up and the sweep to these dimensions, by id such as `-1` or by name such as `the_nether`. Recipes, loot and trades stay disabled everywhere. A file without it disables everywhere                                                                                                                                                                                                                                                                                                 |
| `requires`       | no       | list of mod ids              | none    | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `withPlacedForm` | no       | `true` or `false`            | `false` | `true` also disables, for each item this file selects, the item it is placed as                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bridges`        | no       | `true` or `false`            | `false` | `true` also removes disabled entries from the machines reached by a [recipe bridge](#machine-recipes). One file setting it turns it on for every disabled file                                                                                                                                                                                                                                                                                                                                                                             |

A disabled block or item:

- is gone from every creative tab and the search tab, and hidden in JEI and HEI
- has no recipe that makes it or uses it: every crafting recipe with it as the output goes, and so does every crafting recipe with a slot only it can fill, along with every furnace recipe that smelts it or smelts into it. A slot that also takes something else keeps its recipe, and an ore dictionary slot simply loses it with the name
- is taken off every ore dictionary name
- is stripped from every loot roll, chests, mobs and fishing alike, from block drops and from villager trades, and a dropped stack of it vanishes
- cannot be placed, used, swung or picked up, and the stack in hand is deleted when a player tries
- is deleted wherever a stack of it turns up: from a player's inventory and ender chest at login and every second after, from any container when a player opens it, from chests and other inventories as their chunk loads, and from a pack ender store at login and whenever it is opened or reached by automation. The sweep also covers what mobs and entities hold, checked as they join the world or their chunk loads: item frames, armor stand and mob equipment, minecart chests, horse and villager inventories and pack entity storage, which also refuses to take a disabled stack from automation
- is removed from the world where it is placed: each block of it turns to air, its block entity with it, as its chunk loads and again once the chunk and its neighbors are populated, so a block that world generation decorates in is swept as well
- is never placed by a fluid reaction or a hardness `becomes` swap: a reaction or swap that would place a disabled block places nothing, and the log names it at startup

To swap placed blocks for something else instead of removing them, give them a `blockReplacements` line such as `thermalfoundation:ore=minecraft:stone` in the world template, see [Replacements](09-control-2.md#replacements). A block the replacement process swaps is left to it. Recipes another mod keeps inside its own machines belong to that mod and are not reached, except those a recipe bridge reaches when `bridges` is `true`. The files are read once at startup, and `content.disabled` in the config turns the folder off, which needs a restart.

To empty an ore dictionary name while its items stay in play, use `"-name": ["*"]` in an [ore dictionary](03-blocks-and-items-2.md#ore-dictionary) file instead.

## Item locks

*crafting, loot and trade*

`<namespace>/item_locks/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Hides items from a player's creative tabs, creative search and JEI until that player earns an advancement.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Key                                                                                                     | Required | Value                        | Default | What it does                                                                                                                                                                                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | -------- | ---------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | no       | `namespace:path`             | none    | The advancement a player must have earned before these items show for them. A file with neither this nor one of the condition keys below stays locked for everyone, and so does one naming an advancement no pack defines; the log says so at server start                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock          | none    | The standing a player needs, checked as for a recipe lock. With `advancement` set a player needs both                                                                                                                                                                                                                   |
| `data`                                                                                                  | no       | object or list of objects    | none    | Synced data checks the player must meet, written as a spawn gate's `data` is. Every check must hold                                                                                                                                                                                                                     |
| `worn`                                                                                                  | no       | item name                    | none    | An item the player must wear in an armor slot, or in a Baubles slot when Baubles is installed                                                                                                                                                                                                                           |
| `gate`                                                                                                  | no       | gate id                      | none    | A [gate](06-the-world-2.md#gates) the player must have unlocked. A gate nothing defines never opens                                                                                                                                                                                                                     |
| `names`                                                                                                 | no       | list of item names           | none    | What is locked. Metadata as a third part, `"thermalfoundation:material:128"`, locks that one item, and `:*` every metadata. A name ending in `*` matches every name that starts with the rest. `"@tab:buildingBlocks"` matches every item in that creative tab, as in a disable file. `"*"` on its own means everything |
| `namespaces`                                                                                            | no       | list of mod ids              | none    | Every item of the mod                                                                                                                                                                                                                                                                                                   |
| `oreDict`                                                                                               | no       | list of ore dictionary names | none    | Every item registered under the name                                                                                                                                                                                                                                                                                    |
| `fluids`                                                                                                | no       | list of fluid names          | none    | Every item that holds one of these fluids, such as a filled bucket or a tank item. Names are 1.12.2 fluid names such as `lava`                                                                                                                                                                                          |
| `recipes`                                                                                               | no       | `true` or `false`            | `false` | `true` also bars crafting: a crafting recipe whose result is one of these items shows an empty result slot while the lock is closed for that player, the way a [recipe lock](#recipe-locks) does. A player who has met the lock crafts as usual                                                                         |
| `tooltip`                                                                                               | no       | text                         | none    | A line added to the tooltip of a locked item while the player's `team`, `notTeam`, `anyTeam` or score condition fails. The client sees teams always and a score only when the scoreboard has sent that objective, so a lock that waits on `tag`, `dietAtLeast`, `data`, `worn`, `gate` or an advancement shows no line  |
| `requires`                                                                                              | no       | list of mod ids              | none    | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else                                                                                                                                                                                                           |
| `message`                                                                                               | no       | text or `card:<id>`          | none    | Plain text, not a lang key, shown in red with the usual text marks (bold, italic, code) above the hotbar when the lock bars a craft, so only with `recipes` set to `true`, at most once every 2 seconds. `card:<id>` shows that card instead                                                                            |
| `withPlacedForm`                                                                                        | no       | `true` or `false`            | `false` | `true` also locks, for each item this file selects, the item it is placed as                                                                                                                                                                                                                                            |

A locked item is hidden from a player's creative tabs, creative search and JEI until that player has earned the advancement and meets every condition the file sets. A file with conditions and no advancement opens as soon as they hold. It works per player, and the server tells each client which locks are open for that player. An open JEI list updates on the next screen change. A lock changes only what the lists show: use is held back by [Recipe locks](#recipe-locks) and `anvils`, and [Disabled blocks and items](#disabled-blocks-and-items) takes an item out of play for everyone. Several files stack, and an item that matches two files needs both advancements. A file that selects no items is skipped, and the log says so. `content.itemLocks` in the config turns the folder off. The tooltip shows where the item is visible, such as a player's inventory; a closed item stays hidden from creative tabs, search and JEI.

## Item weights

*crafting, loot and trade*

`<namespace>/weights/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Gives items a carried weight and a carrying limit, and slows a player down in steps as the load goes past that limit. The feature is off while no weights are loaded, and setting `content.weights` in the config to `false` turns it off as well.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Key               | Required | Value                      | Default   | What it does                                                                                                  |
| ----------------- | -------- | -------------------------- | --------- | ------------------------------------------------------------------------------------------------------------- |
| `requires`        | no       | list of mod ids            | none      | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else |
| `unit`            | no       | string                     | `""`      | Label for the numbers, such as `kg`. The last file to set it wins                                             |
| `default`         | no       | number from 0 up           | `0`       | Weight of any item no entry names. `0` keeps unnamed items free                                               |
| `limit`           | no       | number above 0             | none      | The carrying limit. With none, weights are counted but nothing is enforced                                    |
| `hardLimit`       | no       | number above 0             | none      | A hard cap as a multiple of `limit` (`1.1` means 110 percent). Past it, what `hardLimitMode` names is refused |
| `hardLimitMode`   | no       | `pickup`, `take` or `both` | `both`    | Which way of gaining items the hard cap refuses, see below                                                    |
| `stackBudget`     | no       | number above 0             | none      | Lowers each weighted item's max stack to this divided by the item's weight, see below                         |
| `stackBudgetMin`  | no       | whole number 1 to 64       | `1`       | The lowest max stack `stackBudget` sets                                                                       |
| `bonuses`         | no       | list of bonus entries      | none      | Each adds to the limit while its condition holds, see below                                                   |
| `tiers`           | no       | list of tier entries       | none      | Encumbrance steps, see below                                                                                  |
| `containerFactor` | no       | number from 0 up           | `1.0`     | Share of a carried container's contents that counts. The container's own weight always counts in full         |
| `countContents`   | no       | `none`, `rdpl` or `all`    | `rdpl`    | Which carried containers count their contents, see below                                                      |
| `wornFactor`      | no       | number from 0 up           | `1.0`     | Share of armor and Baubles slots that counts                                                                  |
| `creative`        | no       | boolean                    | `false`   | Whether creative players are encumbered: `true` they are, `false` they are not. Spectators never are          |
| `tooltip`         | no       | boolean                    | `true`    | Whether item tooltips show weights, see below: `true` they show, `false` they do not                          |
| `hud`             | no       | object                     | see below | The weight bar and the inventory line, see below                                                              |
| `items`           | no       | list of item entries       | none      | The weight of each item or group, see below                                                                   |

`items` is a list of entries. Each one takes `weight` (a number from 0 up, required, and an entry without it is skipped with a line in the log) and at least one way to pick the items: `names` (the same forms as elsewhere: `namespace:name`, `namespace:name:meta`, `namespace:name:*` for every metadata, and a trailing `*` for every name that starts with the rest; a block name weighs its item), `namespaces` (every item of the mod) or `oreDict` (every item registered under the name). When more than one rule matches an item, the most specific one wins, in this order: the `weight` key in the item's, the block's or an override's own file; a `names` entry with metadata; a `names` entry; `oreDict`; `namespaces` or a trailing `*` prefix; and `default`.

`bonuses` is a list of entries that each add `add` to the limit while a condition holds. `add` is a number, required, and may be negative. `advancement` (`namespace:path`) holds once the player has earned it, and `worn` (a list of item names) holds while one of them is worn in an armor, offhand or Baubles slot, and takes the same forms as `names` under `items`: `namespace:name:meta`, `namespace:name:*`, a trailing `*`, and `#oreName` for an ore dictionary name. An entry that sets `advancement` and `worn` counts when either holds. `data` (synced data checks, written as a spawn gate's `data` is) and the standing keys `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` and `dietCount` (as in a recipe lock) must hold as well, and an entry that sets only these counts while they hold. An entry with none of these conditions is skipped, and the log says so. An `advancement` no pack defines is named in the log at server start and after a refield, and that bonus never applies.

`tiers` is a list of steps, sorted by `above`, which is a multiple of `limit` (`0.75` means 75 percent). The highest tier reached applies, and tiers do not stack. Each step takes `above` (a number above 0, required), `speed` (-1 to 0, default `0`, the movement speed change, so `-0.25` is 25 percent slower), `sprint` (boolean, default `true`, `false` stops sprinting), `jump` (boolean, default `true`, `false` stops jumping), `exhaustion` (a number from 0 up, default `0`, extra hunger exhaustion per second), `effects` (a list of the same objects food effects take, held while the player is in the tier and refreshed every 2 seconds, with particles hidden) `color` (a hex color such as `FF8800`, default `FFFFFF`, the weight bar's color while the player is in the tier), and `message` (text or a lang key, shown on the action bar when the player enters the tier).

What the player sees: with `tooltip` set to `true`, an item's tooltip ends in a gray line with its weight, plus the whole stack's weight when there is more than one, and a carried container adds a line with the weight of its contents. `hud` takes `show` (`never`, `tiers` or `always`, default `tiers`, which shows the bar only once the first tier is reached) and `inventory` (boolean, default `true`, a line with the total and the limit under the inventory window). `anchor` picks where the bar sits: `hotbar` (the default, to the right of the hotbar), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` or `bottom_right`. `x` and `y` (whole numbers, default `0`) then move it in GUI pixels, `x` to the right and `y` down; nothing is clamped, so a bar moved off the screen is not seen. It is full at `limit` times `hardLimit` (at `limit` with no `hardLimit`), and takes the current tier's `color`. None of this is drawn while the `vanillaClients` config option is `true`. `actionBar` (boolean, default `false`) is the one `hud` key that vanilla clients see: with `true`, the server puts a line on the action bar each time the player's tier changes, such as `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, which is the line `/rdplserver weight` prints.

`hardLimit` refuses items that would take the player past `limit` times `hardLimit`. With `pickup` or `both`, a player picks up only as much of a dropped stack as fits, the rest stays on the ground, and the action bar says it is too heavy. With `take` or `both`, a click that would take the player past the cap is refused and nothing moves: taking from a chest or other container, a crafting or smelting output, or an open pouch (in proportion to `containerFactor`, so never at `1`). A left click or shift-click weighs the whole stack, a right click half of it rounded up, and the action bar says it is too heavy. Not checked: a shift-click on a crafting output weighs only the first craft, and a slot from another mod that overrides `canTakeStack` without calling the original, such as Forge's `SlotItemHandler` used by many modded storage blocks, or a Baubles slot. `stackBudget` sets each item's max stack to `stackBudget` divided by its weight, rounded down, never below `stackBudgetMin` and never above the item's own max stack. An item with several metadata weights uses the heaviest one; damageable items, items that already stack to 1 and items that weigh 0 keep their max stack. `/give` and other commands then refuse a count above the new max stack.

What counts as carried: the main inventory and hotbar, the offhand, the stack on the cursor, armor and Baubles slots (times `wornFactor`), a block carried with RDPL's carry feature, and carried containers as `countContents` allows. An open chest, the ender chest and items on the ground do not count. `countContents` takes `none` (only the container item itself), `rdpl` (RDPL pouches and container items) or `all` (also any other carried item that holds items, such as a shulker box or another mod's backpack, through an item handler or a `BlockEntityTag` with an `Items` list, nested up to 3 deep). `containerFactor` sets the share of a container's contents that counts.

Values are kept in thousandths. The total is updated on pickup, toss, crafting, smelting, use, placing, container open and close, login, respawn, dimension change and advancements, and it is checked every half second as well. A bad value logs an error naming the file and is ignored. Operators can read a player's total with `/rdplserver weight [player]`. Speed is an attribute modifier and needs no client mod, so weights work with vanilla clients.

## Furnace recipes and fuels

*crafting, loot and trade*

`<namespace>/furnace/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Adds and removes smelting recipes.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

A file may carry `requires`, a list of mod ids, pack namespaces or `config:` options that must be present; the file is skipped otherwise.

Entries under `add`:

| Key          | Required | Value      | Default | What it does                                                                                                 |
| ------------ | -------- | ---------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `input`      | yes      | item name  | none    | What goes in. A name starting with `#` is an ore dictionary name and adds one recipe for every item under it |
| `output`     | yes      | item name  | none    | What comes out                                                                                               |
| `count`      | no       | int        | `1`     | How many come out                                                                                            |
| `experience` | no       | number     | `0.0`   | Experience per smelt. Iron ore gives 0.7                                                                     |
| `time`       | no       | int, ticks | `200`   | How long one smelt takes, at least 1                                                                         |

An addition whose input something already smelts is ignored, and the log names what that input smelts into now; remove that recipe in the same file to replace it. The exception is an addition with the same input and output as an existing recipe and a `time` other than 200, which only sets that recipe's time.

Entries under `remove` are either a bare item name, which removes every recipe producing it, or an object naming `input`, `result`, or both to narrow it down. An `input` starting with `#` is an ore dictionary name and removes the recipes of every item under it. A removal naming neither is skipped and the log says so.

`fuel_conversions` is a list of rules for the fuel slot: when a furnace finishes smelting one `smelted` with `fuel` in that slot, the whole content of the slot is replaced by one `leaves` item, the way a wet sponge with an empty bucket leaves a water bucket. A later rule wins.

| Key       | Required | Value                      | Default | What it does                       |
| --------- | -------- | -------------------------- | ------- | ---------------------------------- |
| `smelted` | yes      | item name, `#` name or `*` | none    | What has to be smelted             |
| `fuel`    | yes      | item name, `#` name or `*` | none    | What has to be in the fuel slot    |
| `leaves`  | yes      | item name                  | none    | What the fuel slot holds afterward |

`<namespace>/fuels/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Key        | Required       | Value               | Default | What it does                     |
| ---------- | -------------- | ------------------- | ------- | -------------------------------- |
| `item`     | one of the two | item name           | none    | The item that burns              |
| `oreDict`  | one of the two | ore dictionary name | none    | Everything under that name burns |
| `burnTime` | yes            | int, ticks          | `0`     | Coal is 1600, a plank 300        |

## Recipe removals

*crafting, loot and trade*

`<namespace>/recipe_removals/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Deletes crafting recipes, and other kinds of recipe as `types` and the keys below describe. A recipe goes when any one selector matches it, or, with `match` set to `all`, when every key the file lists matches it.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
  "includeScripted": true
}
```

With `match` set to `all`, a file removes only the recipes that meet every key it lists. This one removes the bows that take string:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

An item name in `inputs` may also be `@tab:` and a creative tab label, which stands for every item in that tab (`outputs` does not take it). This one removes every recipe that uses a building blocks item:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

`outputNbt` picks a recipe by the NBT of its result, and `grid` by the layout it is crafted in. This file removes the shaped torch recipe:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

This one removes recipes whose result carries the tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Key               | Required | Value              | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | -------- | ------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no       | list of strings    | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                                                                                                       |
| `includeScripted` | no       | boolean            | `false` | `true`: this file also removes the spared recipes named below; `false`: they stay                                                                                                                                                                                                                                                                                                                                                                              |
| `names`           | no       | list               | none    | Recipe names to remove. A trailing `*` matches every name starting with that text                                                                                                                                                                                                                                                                                                                                                                              |
| `namespaces`      | no       | list               | none    | Every recipe of these namespaces                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `outputs`         | no       | list of item names | none    | Every recipe that crafts one of these items. A name starting with `#` is an ore dictionary name and matches every recipe whose result is in it                                                                                                                                                                                                                                                                                                                 |
| `inputs`          | no       | list of item names | none    | Every recipe with an ingredient that one of these items fits. A name starting with `#` is an ore dictionary name                                                                                                                                                                                                                                                                                                                                               |
| `regex`           | no       | list of text       | none    | A Java regular expression that matches any part of the recipe name (found, not a full match; anchor it with `^` and `$`), such as `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                           |
| `types`           | no       | list               | none    | On 1.12.2 names recipe types: `minecraft:crafting` (shaped and shapeless), `minecraft:smelting`, `minecraft:brewing` (Forge brewing recipes and the vanilla mixes), `minecraft:anvil` (pack anvil work), a bridge id such as `ie:crusher`, or a glob such as `ie:*`. `*` and `minecraft:*` never reach smelting, brewing or anvil, so name those. With `match` set to `any`, it selects whole types; with `all`, it narrows the other keys to the listed types |
| `paths`           | no       | list               | none    | Not available on 1.12.2, which reads ingredients from the recipe object. The log says so once per file and the key is ignored                                                                                                                                                                                                                                                                                                                                  |
| `groups`          | no       | list of text       | none    | Every recipe whose `group` string is one of these                                                                                                                                                                                                                                                                                                                                                                                                              |
| `match`           | no       | `any` or `all`     | `any`   | `any`: a recipe is selected when any listed key hits. `all`: only when every listed key hits; within one key any of its values is enough. Any other value logs one line and selects nothing. Each file keeps its own `match`                                                                                                                                                                                                                                   |
| `outputNbt`       | no       | SNBT text          | none    | Recipes whose result holds this NBT. A partial match, so the result may hold more. Works on its own; with other keys beside it, all must hold                                                                                                                                                                                                                                                                                                                  |
| `grid`            | no       | object or list     | none    | Recipes crafted this way. An object with `pattern` and `key` is a shaped layout of the same size, the mirrored form accepted, a space being an empty slot. A list is a shapeless one with the same count. Each cell is `mod:item`, `mod:item:meta` or `#ore` and must equal what the slot accepts. Never matches furnace, brewing, anvil or bridge entries. Works on its own; with other keys beside it, all must hold                                         |

A types-only selector works in `recipe_removals`, in the scope of a swap, in recipe rewrites and in recipe lock tooltips. A pack that listed `types` before on 1.12.2 had it ignored; it now selects whole types under `any` and narrows under `all`. On a machine bridge, an input or output text with no `:` is a fluid name, and `gas:<name>` names a Mekanism gas. A block in a recipe, such as a Pure Daisy input, matches as its item, or by its fluid name when it is a fluid such as water. A selector that names a bridge id in `types` also removes that bridge's machine recipes, and the summary counts them apart from crafting recipes.

Recipes another mod registered after this mod's own, and those of CraftTweaker, KubeJS and GroovyScript, are spared from removal and from recipe blocking. A file with `includeScripted` set to `true` removes them too; recipe blocking still spares them. A recipe the selector cannot read, such as another mod's recipe that throws while it is read, is skipped with one log line and is not selected.

## Recipe swaps

*crafting, loot and trade*

`<namespace>/recipe_swaps/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Puts one item in place of another in crafting and furnace recipes, without rewriting each recipe by hand.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

A file that sets remainders instead of swaps:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Key         | Required                                                                                       | Value           | Default | What it does                                                                                                                                                                                                                                                       |
| ----------- | ---------------------------------------------------------------------------------------------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`  | no                                                                                             | list of mod ids | none    | The file is read only when every one of these mods is loaded                                                                                                                                                                                                       |
| `swaps`     | yes, unless the file has `remainder`, `transfer`, `template`, `edit`, `script` or `scriptFile` | list            | none    | The swaps, applied in order                                                                                                                                                                                                                                        |
| `transfer`  | no                                                                                             | object          | none    | A file with `transfer` and a `recipes` object and no `swaps` makes the named crafting recipes carry data from the grid to the result, as described under Transfer below                                                                                            |
| `remainder` | no                                                                                             | list            | none    | A file with `remainder` and a `recipes` object and no `swaps` sets what the named crafting recipes leave in the grid, in place of whatever they left before; the entries are described below. `recipes` takes the selectors of [Recipe removals](#recipe-removals) |

Entries under `remainder`:

| Key          | Required        | Value                                           | Default    | What it does                                                                                                                               |
| ------------ | --------------- | ----------------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `ingredient` | yes             | item name or `#` name                           | none       | The consumed ingredient the entry applies to                                                                                               |
| `returns`    | in `fixed` mode | item name, `"self"`, `"none"` or object         | none       | What it leaves. `"self"` is the same as `reuse` and `"none"` the same as `none`; both, and the object form, count only in `fixed` mode     |
| `slot`       | no              | int                                             | every slot | The 0-based grid index, as under Craft rules                                                                                               |
| `mode`       | no              | `fixed`, `reuse`, `damage`, `none` or `destroy` | `fixed`    | `fixed` leaves `returns`; `reuse` leaves the ingredient itself; `damage` leaves it damaged; `none` and `destroy` both leave the slot empty |
| `amount`     | no              | int                                             | `1`        | How many are returned, in `fixed`, `reuse` and `damage` modes. In `fixed` mode without it, the count written in `returns` stands           |
| `damage`     | no              | int                                             | `1`        | Damage added in `damage` mode. An item past its maximum breaks, and one without durability is unchanged                                    |
| `nbt`        | no              | SNBT text                                       | none       | Merged into what is returned                                                                                                               |

Entries under `swaps`:

| Key        | Required | Value     | Default      | What it does                                                                                                                                                                                                                                                                               |
| ---------- | -------- | --------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`     | yes      | object    | none         | What is replaced: `names` (with a metadata value as a third part, `:*` for every one, or a trailing `*`), `namespaces` and `oreDict`, the keys of [Disabled blocks and items](#disabled-blocks-and-items)                                                                                  |
| `to`       | yes      | item name | none         | What takes its place, with an optional metadata value such as `thermalfoundation:material:128`. A wildcard or an unknown item skips the entry and the log says so                                                                                                                          |
| `output`   | no       | boolean   | `false`      | `true`: also replaces `from` where it is what a recipe makes. The count stays. `false`: outputs are left alone                                                                                                                                                                             |
| `recipes`  | no       | object    | every recipe | Limits the swap to the crafting recipes its selector picks, with the same keys and `match` as [Recipe removals](#recipe-removals). An entry with `recipes` leaves furnace recipes alone, since they have no names. Brewing and anvil work are swapped only when `recipes.types` names them |
| `types`    | no       | list      | none         | Not read directly on a swap entry on 1.12.2; name types in `recipes.types`. The entry still works for crafting and furnace recipes, and the log says `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                 |
| `except`   | no       | object    | none         | Leaves out the recipes it selects: the keys of `recipes`, plus `outputs`, the item names or `#` names of what a recipe makes                                                                                                                                                               |
| `to` + NBT | no       | string    | none         | `to` may carry NBT after its name, such as `mod:sword{Tier:2}`. A swapped slot then takes only items holding that NBT, and a swapped result carries it. 1.12.2 leaves furnace inputs alone with it. On 1.21.1 and 26.x each component must match exactly                                   |
| `paths`    | no       | list      | none         | Not read on 1.12.2. The entry still works for crafting and furnace recipes, and the log says `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                         |

A slot that takes only `from` items becomes `to`. A slot that also takes other items keeps them and takes `to` as well, and loses its ore dictionary link, so an item added to that name later is not taken there; an item hidden from the creative tabs drops out of such a slot too.

On 1.12.2 a `to` that starts with `#` is an ore dictionary name, so a swapped slot takes any item under it. It leaves furnace inputs alone, and `output` is logged and ignored with it. It also cannot replace a brewing result, or a brewing reagent that is not an item.

Brewing and anvil work are touched only when `recipes.types` names `minecraft:brewing` or `minecraft:anvil`, and `output` then swaps their results too. Potion mixes stay as they are.

A `to` that its own `from` matches is kept: the other items of `from` are replaced, and a slot that holds only `to` stays as it is. A furnace input is not swapped when `to` already smelts into something, and the log names that recipe.

Swaps run when loading completes, after recipe removals and recipe blocking have chosen their recipes, so those still judge a recipe by what it made before the swap. [Disabled blocks and items](#disabled-blocks-and-items) and [recipe locks](#recipe-locks) see the swapped recipe.

Crafting recipes of the vanilla and Forge shaped and shapeless types are rewritten, plus the furnace, bridged machines, and brewing and anvil work when named. A recipe of another mod's own type that names a replaced item is left as it is, and the log names its type once with an example recipe. The log then sums it up: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, and `Left N recipe(s) of N type(s) alone` when any were left.

Swaps also rewrite the machine recipes of a bridge ([Machine recipes](#machine-recipes)). A scoped swap, one with `recipes`, reaches a bridge only when its `recipes.types` lists that bridge id, and an unscoped swap reaches every bridge. Ore names are left alone and logged: an entry that names one is skipped, and the log says `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Fluids and gases are never rewritten and not logged. The summary counts what was changed as `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

A recipe rewrite can change a bridge's machine entries too, with `edit` only. Each `path` is a member of the machine entry; an existing number, text or boolean can be set or replaced by one of the same kind, nothing is added, and `multiply` also scales stack counts. A `template` or `script` aimed at a bridge logs one error and is ignored.

Transfer: a file that makes the result keep the data of one ingredient and take parts of another:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Key      | Required | Value                                     | Default | What it does                                                                                                                                                                                                                                                                                                      |
| -------- | -------- | ----------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | yes      | `armor`, `tool`, `weapon`, item or `#ore` | none    | The ingredient whose data the result keeps whole, damage included. `armor`, `tool` and `weapon` match by the kind of item; an item name or a `#` ore dictionary name matches that                                                                                                                                 |
| `source` | yes      | `book`, item or `#ore`                    | none    | The ingredient the parts of `take` come from. `book` is an enchanted book, whose stored enchantments count as its enchantments                                                                                                                                                                                    |
| `take`   | yes      | list                                      | none    | The parts taken from `source`: `enchantments` merge onto the result, the higher level winning and an enchantment the result cannot take or that clashes with one it has skipped, as an anvil does; `name` sets the custom name; `damage` sets the damage; `nbt` merges the rest of the tag, enchantments left out |

The first matching ingredient in the grid is used for each, and the two must be different slots. The recipe is wrapped, so the result slot preview, a normal click and a shift click all give the same result, and a vanilla client sees it from the slot update. The log sums it up: `Gave N crafting recipe(s) a transfer`.

Recipe rewrites: a file in `recipe_swaps` that has `template`, `edit`, `script` or any of them together, and no need of `swaps`, changes recipes by their JSON. It covers the recipes that its `recipes` limit and its `types` list name, and when both are given a recipe must match both. On 1.12.2 a rewrite reaches the crafting recipes that come from a recipe file: the vanilla ones, a mod's `assets/<mod>/recipes` files and the pack's own `recipes` folder. The JSON is the 1.12.2 recipe JSON, so a result is `result.item`, `result.data` and `result.count`, and an ore dictionary slot is `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. An item with subtypes, such as dye, needs `data` on every item a template writes, such as `"data": 0`; without it the rewritten form does not parse and the recipe is left alone.

Edit: a file that doubles the result count of each planks recipe and sets its group.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Template: a file that replaces each named recipe with a shapeless recipe that keeps its result count.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Script: a file that makes each named stick recipe yield 8.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Key          | Required                  | Value        | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------ | ------------------------- | ------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                        | list of mods | none    | The file is read only when every one of these mods is loaded                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `recipes`    | one of this and `types`   | object       | none    | Which recipes, with the same keys and `match` as [Recipe removals](#recipe-removals): `names` (a trailing `*` matches every name starting with that text), `namespaces`, `regex`, a list of expressions tested against the whole recipe id such as `minecraft:iron_ingot`, where a match anywhere in it counts, and also `outputs`, `inputs`, `groups` and `types`. On 1.12.2, `inputs`, `outputs` and `groups` read the registered recipe, and `types` works as in [Recipe removals](#recipe-removals). A `regex` that is not valid is logged and the file is skipped    |
| `types`      | one of this and `recipes` | list         | none    | The JSON `type` string of the recipe, with a trailing `*` for a prefix, as in a swap's `types`. A type written without a namespace, as vanilla does, counts under the recipe's own namespace, so `crafting_shaped` in a vanilla file is `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                       |
| `template`   | no                        | object       | none    | The recipe becomes this object. In every string, `{path}` is replaced by what the old recipe holds at that dotted path, such as `{result.item}` or `{ingredients.0.item}`. A string that is only a placeholder takes the value as it is, whether a number, text, object or list. A placeholder inside longer text needs a single value, otherwise the recipe is left alone and the log says why. A path the old recipe lacks leaves the recipe alone. A template that is not an object is logged and ignored. The recipe's conditions are kept when the template has none |
| `edit`       | no                        | list         | none    | Changes made to the recipe, in order. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `script`     | no                        | text         | none    | JavaScript that changes each matched recipe, see below. Not together with `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `scriptFile` | no                        | path         | none    | The same, as a path under `scripts/` in the same namespace, ending in `.js`, see [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

| `edit` key | Required                | Value       | Default   | What it does                                                                                                                                                                                                           |
| ---------- | ----------------------- | ----------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`       | yes                     | text        | none      | `set` puts `value` at `path`, adding it when it is missing, as long as the part above it exists. `replace` puts `value` at `path` and needs the path to exist. `multiply` multiplies the number at `path` by `by`      |
| `path`     | yes                     | dotted path | none      | Where in the recipe's JSON, such as `cookingtime`, `result.count` or `ingredients.0.item`. A path with an empty part is logged and the edit is skipped                                                                 |
| `value`    | for `set` and `replace` | any JSON    | none      | What to put there. A missing `value` is logged and the edit is skipped                                                                                                                                                 |
| `by`       | for `multiply`          | number      | none      | The factor. A missing or non-numeric `by` is logged and the edit is skipped                                                                                                                                            |
| `round`    | no                      | text        | `nearest` | For `multiply` on a whole number: `nearest`, `down` or `up`. A positive number never rounds to 0, it becomes 1. A number written with a decimal point stays a decimal. Any other value is logged and `nearest` is used |

A rewrite script runs once for each matched recipe, after the file's `edit` list and `template`. The script must evaluate to a function, so wrap it in parentheses as in the example. The function gets the recipe's JSON as text, nothing else, and returns JSON text or an object, which becomes the recipe. A recipe stays as it was before the script when the function returns null or nothing, returns anything that is not a JSON object, returns a recipe that does not parse, or fails. A script that fails or runs past 50 ms is not called again until the next reload, so the other recipes of that file stay as they were. The log says each case once for each file per reload: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, with `<why>` being `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` or `returned a recipe that does not parse`. A file with both `script` and `scriptFile` is logged as `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; its `edit` list and `template` still apply.

An edit that cannot apply, because the path is missing for `replace` or `multiply` or the number is not a number, leaves that recipe alone, and the log says which. A recipe whose rewritten form does not parse is left as it was, and the log says `Left <recipe> alone, its rewritten form from <file> does not parse`. An edit with an `op` other than those three, or with no `path`, is logged and skipped. The log sums up with `Edited N recipe(s) and rewrote N recipe(s) from a template`. A file in `recipe_swaps` that has neither `swaps`, `template`, `edit`, `remainder` nor `transfer` is logged as having no swaps array. Setting `swaps` to `false` in the `recipes` config turns rewrites off along with swaps. A recipe that no recipe file made, such as a recipe a mod registers from code, a script mod's recipe or one of vanilla's special recipes (armor dyeing, fireworks, map and book cloning, banners, shield decoration, tipped arrows, repair, shulker box coloring), is left as it is, and the log says `Left <recipe> alone, no recipe file made it` for each one a `recipes` limit named. Rewrites run before swaps and before removals when the recipes register, and every rewrite file runs once at start-up, so `before_swaps` is not read.

## Machine recipes

*crafting, loot and trade*

A recipe bridge tells RDPL how to reach the recipe list of another mod's machine. It is a JSON file in `<namespace>/recipe_bridges/`, and RDPL reads the list and calls the mod's add method by reflection. A `machine_recipes` file then adds and removes entries through a bridge, named by its id.

`<namespace>/machine_recipes/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Entries go into the machine's own list, so this is how a pack changes a mod's machine recipes such as the Immersive Engineering crusher.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Key        | Required | Value           | Default | What it does                                                                                                                                                                                                                                               |
| ---------- | -------- | --------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | yes      | bridge id       | none    | The id of the recipe bridge, such as `ie:crusher`. A file without one is logged and ignored                                                                                                                                                                |
| `add`      | no       | list of objects | none    | One recipe per object. Each key is an argument name of the bridge's `add` call, such as `output`, `input` and `energy` for `ie:crusher`. An optional argument may be left out                                                                              |
| `remove`   | no       | list of objects | none    | Entries taken out of the machine's list. Each object names `input`, `output`, or both, with `shape` (`shaped` or `shapeless`) and `exact` beside them, or is `{ "all": true }`, which empties the list. An object with none of these is logged and skipped |
| `requires` | no       | list of text    | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                   |

A `remove` needs no method of the mod: matching entries are taken out of the list. `{ "all": true }` empties the whole list before the file's other removes and before any add, so a file can clear a machine and then add only its own recipes. A reload puts every removed entry back. `{ "all": true }` also empties a bridge that uses an adapter, such as a Thermal Expansion machine table. A file naming a bridge whose mod is missing is skipped with one info line.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

A `remove` entry can list several texts for `input` or `output`, and `exact` makes the match whole. This example removes only the apothecary recipes whose inputs are exactly those two petals:

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

In `input` and `output`, a text or a list of texts is accepted, and every text in a list must hit the recipe. With `exact: true` beside them, every selector must hit a slot and every slot of the recipe must be hit by a selector. `shape` keeps the match to recipes of that form. A gas is matched as `#gas:<name>` or by its bare name, a fluid by its bare name, and an entity class by its entity registry id, such as `minecraft:zombie`. Role tokens `#<role>:<id>[:meta]`, such as `#catalyst:`, `#additive:` or `#no_additive`, and name tokens `#<name>` match where a bridge exposes them; each mod's section names its tokens. `exact` fails on a bridge whose entries expose name or role tokens, since a token takes a slot that no item selector hits, so use the list form there.

Some Immersive Engineering bridges take extra arguments or answer a remove in a way worth spelling out. This file adds an arc furnace recipe of the Alloying type, a metal press recipe that needs 2 input items, and an excavator mineral that works only in the Overworld and the Nether:

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` is the text the Immersive Engineering manual and scripts use for the arc furnace tab: `Alloying`, `Ores` or `Recycling`. `inputSize` is the item count the press takes from the input. On `ie:excavator`, `whitelist` lists the dimension ids the mineral may generate in, and `blacklist` the ones it may not; with neither, the mod's default blacklist applies. A `remove` on `ie:metal_press` that names a mold item takes out every recipe made with that mold, and a `remove` on `ie:blueprint` whose `input` is a category name such as `components` takes out every recipe of that blueprint. The diesel generator fuels, the drill fuels and the thermoelectric heat sources are separate bridges:

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` takes the fluid name and the burn time for 1000 mB, `ie:drill_fuel` only `fuel`, `ie:thermoelectric` an ore dictionary name and a temperature in Kelvin, and `ie:thermoelectric_item` writes the source as an object, such as `{ "item": "minecraft:magma" }`. A remove names the fluid, the ore name or the item the same way.

Immersive Petroleum and Immersive Technology have a few more bridges that are only a fluid and a number or two. This file adds a reservoir that only forms in the Nether and outside the cold biomes, a portable generator fuel, a lubricant, a motorboat fuel, and a fluid that Immersive Technology pipes treat as naturally pressurized:

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

On `immersivepetroleum:reservoir`, `dimensionWhitelist` and `dimensionBlacklist` are lists of dimension ids and `biomeWhitelist` and `biomeBlacklist` lists of biome type names such as `cold` or `hot`; a whitelist wins over the blacklist of its kind, and with none of them the reservoir forms everywhere. `immersivepetroleum:portable_generator_fuel` takes the fluid, the flux made per tick and the millibuckets used per tick, `immersivepetroleum:motorboat_fuel` the fluid (`fuel`) and `mbPerTick`, and `immersivepetroleum:lubricant` the fluid (`lubricant`) and its `amount`, the number Immersive Petroleum keeps for it. `immersivetech:pressurized_fluid` takes only `fluid`. A remove on these four names the fluid in `input`; on a portable generator fuel it takes the fuel out of the list of valid fuels.

A bridge is itself a JSON file. This made-up example reaches a mill mod's recipe list:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

A bridge with `inherit` can make a matching recipe in another machine after a pack recipe is added, as the mod itself does when its own recipe is added with inheritance. The shipped Pyrotech anvil bridge has this key:

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Key            | Required       | Value                     | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | -------------- | ------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | yes            | `mod:name` text           | none    | The id that `machine_recipes` files name. Two packs may not define one id; a pack file with the id of a bridge shipped in RDPL replaces the shipped one                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `requires`     | no             | list of text              | none    | Mod ids, pack namespaces or `config:` options that must be present. The bridge is skipped otherwise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `class`        | yes            | class name                | none    | The class that holds the list field and the add call, by its full name. A class that is missing, or that cannot be used on this side, is logged and the bridge is skipped                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `add`          | no             | object                    | none    | The call that adds one recipe. It has `method` (a method of `class`) or `new` (a constructor), exactly one, plus `args`, the argument list, and `then`, calls run on the object the call returns. Each `then` call has a `method` and its own `args`, or a `set` that names a public field of that object and takes exactly one argument, which is written into the field. A `then` call whose optional arguments are all left out is skipped                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `list`         | yes            | object                    | none    | Where the recipes are. `field` is a static field of `class`. `get` is a method with no arguments called on that field when the list sits one step further. `input` and `output` name the fields of each entry that hold its inputs and outputs, as text or a list of text. `key` is `input` or `field:<name>` and is the key of a map store, required with `new`. `roles` gives role tokens, as `{ "<role>": ["<path>", ...] }`: each path is read like `input`, and each value it reaches becomes a `<role>:<id>` input token, which a remove selects as `#<role>:<id>[:meta]`, so a JSON bridge can expose parts that have no slot of their own. `by`, `kind` and `sort` are described below this table                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `refresh`      | no             | object or list of objects | none    | A call with `method` or `new` and `args`, run after the bridge changes its list, or a list of such calls run in order. A failure is logged and the next call still runs. A call may also have `each`, described below this table                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `refresh_with` | no             | object                    | none    | Values for the arguments of the `refresh` call, named as in a `machine_recipes` entry. Needs `refresh`; without it the key is logged and ignored. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` is how a bridge gives its refresh call a boolean                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `adapter`      | no             | text                      | none    | A built-in adapter by name, used in place of `class`, `add`, `list` and `refresh`. The adapters are `enderio_xml` (see Ender IO machines below), `thermalexpansion_native` (Thermal Expansion machines), `chisel_native`, `draconicevolution_native` and `industrialforegoing_native` (the three sections after Thermal Expansion), and `appliedenergistics2_native` (Applied Energistics 2 machines), `ic2classic_native` (IndustrialCraft 2 Classic machines), `extrautils2_native` (Extra Utilities 2 machines), `botania_native` (Botania), `astralsorcery_native` (Astral Sorcery), `armorplus_native` (ArmorPlus benches), `avaritia_native` (Avaritia Extreme Crafting Table), `extendedcrafting_native` (Extended Crafting table and Ender Crafter), `betterwithmods_native` (Better With Mods anvil), `pyrotech_native` (Pyrotech settings), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) and `alchemistry_native` (Alchemistry electrolyzer); an unknown name, or one whose mod is not loaded, is logged and the bridge is skipped |
| `machine`      | with `adapter` | text                      | none    | The machine the adapter feeds. For `enderio_xml` it is `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` or `coolant`; the other adapters list theirs in their own section                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

`inherit` is one more bridge key: a list of steps. It is not for adapter bridges.

| Key         | Required                    | Value                           | Default | What it does                                                                                                            |
| ----------- | --------------------------- | ------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------- |
| `when`      | yes                         | member name                     | none    | A `true` or `false` member of the pack's recipe entry. When it is `false` or missing, the step is skipped               |
| `into`      | yes                         | bridge id                       | none    | The bridge that gets the copy                                                                                           |
| `from`      | no                          | `add` or `previous`             | `add`   | What the step starts from: the recipe just added, or what the last step that ran made                                   |
| `transform` | one of this and `native`    | object with `class` and `field` | none    | A static `Function` in the mod's code that takes the source recipe and returns the new one                              |
| `prefix`    | with `transform`            | text                            | none    | The copy is registered as `<namespace>:<prefix>/<path>` of the source, so the source needs a registry name              |
| `native`    | one of this and `transform` | name                            | none    | A step built into RDPL, without `prefix`. It serves the bridges RDPL ships; a pack normally uses `transform`            |
| `if`        | no                          | object                          | none    | More entry members, each with a value or a list of values allowed, case ignored. All must match, or the step is skipped |

When the machine a step goes into is not loaded, or a step makes nothing, the remaining steps do not run.

A mod that keeps a lookup cache beside its recipe list needs the cache rebuilt after RDPL edits the list, or a removed recipe keeps working. A `refresh` list can do that. A call with `each` names a path, written as a `list` field is, that gives a collection, and its `method` runs once for every element of it. Every argument of such a call is `name:each`, which hands over the element itself, and `then` is not allowed on it. The shipped IC2 machine bridges clear the two caches of the manager and add every remaining recipe back:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Four keys of `list` change how the store is read. They go beside `field`, and the list's own `field`, `input` and `output` still name the store and the entries.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Key       | Value                                  | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                                  | The store is a map whose keys are the recipes and whose values are only a weight or an amount. Entries are read, matched and removed by key, and a removed pair is put back whole on reload. An add must go through `method`, and that method has to put the pair itself; `new` into such a map is not supported. A field that is not a map is logged and the key ignored                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `entries` | class name                             | Only entries of this class are read, matched and removed; any other entry in the store is left alone. Use it when a mod keeps several kinds of recipe in one list. A class that is not found is logged and every entry is read                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `kind`    | `forge_registry`                       | `field` is a static Forge registry. RDPL unfreezes it, registers each added object and removes by editing the registry's own tables, then freezes it again if it was frozen. The added object needs a registry name, so its `add` sets one with a `then` call to `setRegistryName`. A reload puts removed entries back and drops added ones. The name is a full `namespace:name` text, and an add whose name is already registered is logged and skipped. Variants a mod derives itself, such as Pyrotech's brick and mechanical copies, are separate adds. A registry that is saved with the world and synced to players keeps the added entries: every client needs the same pack, and removing the pack from an existing world makes Forge ask about the missing entries. It cannot be set with `by` |
| `sort`    | path, with `-` in front for descending | A path, written as in `input` and `output`, to a number on each entry of a list store. After the adds the list is sorted by it, keeping the order of equal entries. A path that gives no number is logged and the order is left. A reload undoes the sort before the other entries are put back                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

In an `input` or `output` path, a segment may give several names separated by `|`, such as `getMatchingStacks|func_193365_a()`. RDPL tries them in order on the entry and uses the first that exists, as a field or a method, which lets one bridge file work on both a development and a released copy of a mod. The `()` at the end marks the whole segment as a method call. The same goes for a `lookup` kind, written `lookup:<class>.<name>|<name>`, which uses the first public static method of that name taking one text. Nothing is logged unless no name exists.

The `pattern` and `map` kinds take JSON structures. This `machine_recipes` entry for the shipped `forestry:carpenter` and `forestry:centrifuge` bridges writes a shaped grid and a map of outputs to chances:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Each entry of `args` is `name:kind`, such as `output:stack`. A `?` after the kind, as in `energy:int?`, marks an optional argument; it is left out when the `machine_recipes` entry does not name it. A `?=<literal>` after the kind, as in `chance:int?=0`, gives the value to use when the entry does not name it. A list default is a JSON array, as in `output:list:stack?=[]`. A map value default follows the value kind after an `=`, as in `products:map:stack:float=1.0`, and applies to a key whose value is `null` or left out. A range goes last, after any default, as in `chance:int?=0@0..100`; it is inclusive, either end may be left out (`int@1..`), and it is checked on `int`, `long` and `float` arguments only. A value outside it is logged as `<name> is X, which is outside the range a..b, skipping it`, and that entry is skipped. An optional argument written as `null` in a `machine_recipes` entry passes `null` to the call, for a mod that allows no value there; a list argument cannot take `null`. When a mod's constructors take only the short form or the full one, the optional arguments are given together or not at all: `chops` and `quantities` of `pyrotech:chopping_block` are both named or both left out.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Kind               | Takes                                                                                                                                                                                                                                                                                                                                                                        | Example                                                                                                      |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | An item name, with an optional metadata and count after a space: `4*2` is metadata 4 and count 2. An ore dictionary name written `#ore`, which expands as described below the table. Braces after the count hold SNBT that the stack keeps, as in `minecraft:stick 0*1 {Unbreakable:1b}`. The text `empty` gives an empty stack                                              | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | An item as `stack` does, an ore dictionary name, or several items separated by `\|`, which fit as one ingredient. Where the constructor takes Minecraft's Ingredient, an ore name makes an ore ingredient and items joined with `\|` make one that accepts any of them                                                                                                       | `#ingotIron` or `minecraft:coal\|minecraft:charcoal`                                                         |
| `fluid`            | A fluid name, with an optional amount in millibuckets after a space. The amount is 1000 when left out                                                                                                                                                                                                                                                                        | `water 250`                                                                                                  |
| `int`              | A whole number. It also fills a byte or short parameter, and a value out of that range is an error                                                                                                                                                                                                                                                                           | `6400`                                                                                                       |
| `long`             | A whole number up to the range of a long. It also fills an int parameter, which is range checked. A value that is not a long is logged and the entry is skipped                                                                                                                                                                                                              | `9000000000`                                                                                                 |
| `float`            | A number, with decimals allowed                                                                                                                                                                                                                                                                                                                                              | `0.5`                                                                                                        |
| `block`            | A block name. The argument is the block, not a state; give a metadata as a separate `int` argument                                                                                                                                                                                                                                                                           | `minecraft:log`                                                                                              |
| `registry`         | A name looked up in the Forge registry that holds the class, written `registry:<class>`; the class is the registry's entry type. An unknown name is logged and the entry is skipped. The recipe must be added earlier, so a bridge that names another bridge's entries has to sort after it                                                                                  | `"name:registry:<class>"`                                                                                    |
| `crafting`         | A vanilla crafting recipe for a 3 x 3 grid, written as an object in the shared table format: `pattern` and `key` for a shaped recipe, or `ingredients` for a shapeless one, plus `output` (`mod:item meta*count`). The argument is the recipe, for a parameter that takes `IRecipe`                                                                                          | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | A text. A parameter that takes a ResourceLocation gets the text read as one                                                                                                                                                                                                                                                                                                  | `"metal"`                                                                                                    |
| `boolean`          | `true` or `false`                                                                                                                                                                                                                                                                                                                                                            | `true`                                                                                                       |
| `enum`             | The name of one constant of the parameter's enum type, in any case                                                                                                                                                                                                                                                                                                           | `"HIGH"`                                                                                                     |
| `list`             | A JSON list whose entries take the kind after the colon, written as `list:<kind>`. A default is a JSON array, as in `?=[]`                                                                                                                                                                                                                                                   | `"additives:list:ingredient"`                                                                                |
| `lookup`           | A text passed to a public static method, written as `lookup:<class>.<method>`, that takes one text. The object it returns is the argument. A `null` result is logged and the entry is skipped                                                                                                                                                                                | `"gas:lookup:<class>.<method>"`                                                                              |
| `field:<Class>`    | The name of a public static field of the class, written `field:<fully.qualified.Class>`. The field's value is the argument and must fit the parameter. A default is a quoted name. A name with no such field is logged and the entry is skipped                                                                                                                              | `"lensDefaultConversion"`                                                                                    |
| `pattern`          | A shaped grid for a parameter taking `Object[]` in the vanilla shaped recipe form. An object with `rows`, a list of texts one per grid row, and `key`, an object that maps each one-character symbol used in the rows to an `ingredient` (an item, or an ore dictionary name). A space in a row needs no key and is an empty slot                                            | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | A JSON object or a list of pairs, written as `map:<key kind>:<value kind>`. The key kind is a plain kind such as `stack`; the value kind is any kind, so `map:stack:float` maps items to numbers. As an object the keys are the key texts; as a list of pairs each entry is `[key, value]`. A value default follows the value kind after an `=`, as in `map:stack:float=1.0` | `"products:map:stack:float"` with `{ "minecraft:string": 0.5 }` or `[["minecraft:string", 0.5]]`             |
| `entity`           | An entity id, which becomes the entity's class. An unknown id is logged and the entry is skipped. The parameter must take a class                                                                                                                                                                                                                                            | `minecraft:zombie`                                                                                           |
| `entity_predicate` | An entity id, which the recipe takes as a test that matches that entity type. An unknown id is logged and the entry is skipped                                                                                                                                                                                                                                               | `minecraft:zombie`                                                                                           |
| `predicate`        | An ingredient text, as `ingredient` takes, built as a predicate on item stacks that accepts any item the ingredient accepts                                                                                                                                                                                                                                                  | `minecraft:nether_star`                                                                                      |
| `object`           | Written as an object, not as text: `name`, `kind` set to `object`, `class` and `args`. The argument is built by the `class` constructor from its own `args`, and `optional` may be set                                                                                                                                                                                       | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`          | Written as an object like `object`, with `kind` set to `objects`. The `machine_recipes` value is a JSON list of objects, and each is built by the `class` constructor from the `args`. The argument is a list when the call takes a List, and an array of that class when it takes varargs; when both fit, the List one is chosen                                            | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

An `#ore` name given as a stack expands into one recipe for each item under that ore name, and the stack keeps the SNBT written after its count. The expansion also reaches a `list` of stacks, and stacks inside `object` and `objects` arguments and in lists of those, with one recipe per combination.

The shipped Mekanism bridges use `lookup` for their gas and infuse type arguments.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Some Mekanism and Tinkers' Construct bridges take keys the other bridges of their mod do not. Their full key lists are in the [reference](11-reference.md).

| Bridge                                                       | Notes                                                                                                                                                                                                                                        |
| ------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | The Energized Smelter. `input` and `output` are stacks; `add` and `remove` both work.                                                                                                                                                        |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` is optional. Without it the recipe uses the machine's default gas.                                                                                                                                                                     |
| `mekanism:gas_conversion`                                    | Makes an item or ore name count as a gas. `item` or `ore`, one of them; `gas`, a gas name; `amount`, a whole number. A `remove` takes the entry out of the conversion map but leaves it in Mekanism's own display list (`gasToIngredients`). |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` is optional and is the raw Tinkers temperature. Without it the recipe takes Tinkers' default.                                                                                                                                  |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Both add the same recipe. A `remove` in `entity_melting` goes by the `fluid`; a `remove` in `entity_melting_key` goes by the `entity` id.                                                                                                    |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | A `remove` entry matches on the `cast`.                                                                                                                                                                                                      |

### Ender IO machines

Ender IO reads its recipes from XML, so its shipped bridges use the `enderio_xml` adapter in place of `class`, `add` and `list`. RDPL writes each `add` entry as Ender IO recipe XML and hands it to Ender IO's own loader, and takes a `remove` entry out of the machine's live list.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Bridge                     | Machine             | Entry keys                                                                                                                                                                                                                                                                                                                    |
| -------------------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enderio:alloysmelter`     | Alloy Smelter       | `input`, one to three items; `output`, one item; `energy`, optional, default 5000 (a value below 1 uses 5000); `exp`, optional, default 0, set to 0 when below 0 and kept when above 1; `level`, optional, `any`, `simple`, `normal` or `advanced`, the Alloy Smelter tier that may run it, default `any`                     |
| `enderio:sagmill`          | SAG Mill            | `input`, one item; `output`, one to four items; `energy`, optional, default 5000 (a value below 1 uses 5000); `chance`, a number from 0 to 1, or a list of them, one per output in order, default 1; `bonus`, `none`, `multiply_output` or `chance_only`, default `none`; `level`, optional, `simple`, `normal` or `advanced` |
| `enderio:sagmill_grinding` | SAG Mill (grinding) | `input`, one item with no count; `duration`, whole number above 0; `chance`, `power` and `grinding`, multipliers above 0, each optional with default 1; values above 5 are capped at 5                                                                                                                                        |
| `enderio:enchanter`        | Enchanter           | `input`, one item, whose count is the amount per level; `enchantment`, an enchantment id; `cost` above 0, default 1, the cost multiplier                                                                                                                                                                                      |
| `enderio:slicensplice`     | Slice'n'Splice      | `input`, one to six items; `output`, one item; `energy`, optional, default 5000 (a value below 1 uses 5000); `xp`, optional, the experience the output gives, default 0 (a value below 0 uses 0)                                                                                                                              |
| `enderio:soulbinder`       | Soul Binder         | `input`, one item; `output`, one item; `entity`, an entity id or a list of them, the souls the recipe accepts (an unknown id skips the entry); `energy`, optional, default 5000; `levels`, optional, from 1 to 100, default 2, the experience levels the recipe costs                                                         |
| `enderio:tank`             | Tank                | `type`, `fill` or `empty`; `input`, one item; `fluid`, text such as `"water 500"`, default amount 1000; `output`, optional, one item                                                                                                                                                                                          |
| `enderio:fuel`             | Fuel                | `fluid`, a fluid name; `perTick`, whole number above 0, the amount burned each tick; `ticks`, whole number above 0, how long one portion burns                                                                                                                                                                                |
| `enderio:coolant`          | Coolant             | `fluid`, a fluid name; `amount`, a number above 0, the cooling value of the fluid                                                                                                                                                                                                                                             |
| `enderio:vat`              | Vat                 | `input`, one or two items, one per slot, count 1 each; `inputFluid` and `outputFluid`, text such as `"water 500"`, both amounts above 0; `energy`, optional, default 5000                                                                                                                                                     |

An item is written as for `stack`, or as an ore dictionary name starting with `#`. An entry with a wrong count, an unknown item or enchantment, or an ore name with no items is logged and skipped before Ender IO sees it, since Ender IO stops the game on a recipe it cannot read this late. The Enchanter keys a recipe on its input, so an added recipe whose input an Ender IO recipe already uses replaces that recipe; a reload puts it back.

`enderio:sagmill_grinding` takes one item as `input` with no count, and a `remove` entry matches on `input`.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

The Soul Binder `remove` entry matches the `input` and `output` item stacks. The Tank `remove` entry matches the item together with the fluid, which sits in `input` for a `fill` recipe and in `output` for an `empty` recipe. `enderio:fuel` and `enderio:coolant` remove with `{ "input": "<fluid name>" }`. The Vat `remove` entry lists in `input` one item per slot and the input fluid, and in `output` the output fluid only; Ender IO's shipped Vat recipes read the input fluid as 1000 whatever the item multiplier, so name the fluid without an amount.

### Thermal Expansion machines

The Thermal Expansion bridges load only when Thermal Expansion is installed. Their `add` entries name the machine's own recipe method arguments as keys, and a `remove` entry takes a recipe out of the machine's live map.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

A mob entry on `thermalexpansion:centrifuge_mobs` names an entity, and a set bridge such as `thermalexpansion:food` takes only an `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Bridge                                      | Machine                      | Entry keys                                                                                                                                                                                                                                                                             |
| ------------------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`               | Pulverizer                   | `energy`, int, optional, default 4000; `input`, one item; `output`, one item; `secondary`, one item, optional, default `empty`; `chance`, int, optional, default 0                                                                                                                     |
| `thermalexpansion:sawmill`                  | Sawmill                      | `energy`, int, optional, default 2000; `input`, one item; `output`, one item; `secondary`, one item, optional, default `empty`; `chance`, int, optional, default 0                                                                                                                     |
| `thermalexpansion:furnace`                  | Redstone Furnace             | `energy`, int, optional, default 2000; `input`, one item; `output`, one item                                                                                                                                                                                                           |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                    | `energy`, int, optional, default 2000; `input`, one item; `output`, one item; `creosote`, int, optional, default 0                                                                                                                                                                     |
| `thermalexpansion:charger`                  | Charger                      | `energy`, int, optional, default 8000; `input`, one item; `output`, one item                                                                                                                                                                                                           |
| `thermalexpansion:smelter`                  | Induction Smelter            | `energy`, int, optional, default 4000; `primaryInput`, one item; `secondaryInput`, one item; `primaryOutput`, one item; `secondaryOutput`, one item, optional, default `empty`; `secondaryChance`, int, optional, default 0                                                            |
| `thermalexpansion:insolator`                | Phytogenic Insolator         | `energy`, int, optional, default 4800; `primary`, one item; `secondary`, one item; `output`, one item; `water`, int, optional, default 0; `byproduct`, one item, optional, default `empty`; `chance`, int, optional, default 0, at least 0; `type`, enum, optional, default `STANDARD` |
| `thermalexpansion:crucible`                 | Magma Crucible               | `energy`, int, optional, default 8000; `input`, one item; `output`, one fluid                                                                                                                                                                                                          |
| `thermalexpansion:brewer`                   | Alchemical Imbuer            | `energy`, int, optional, default 4800; `input`, one item; `inputFluid`, one fluid; `outputFluid`, one fluid                                                                                                                                                                            |
| `thermalexpansion:compactor_plate`          | Compactor (plate)            | `energy`, int, optional, default 4000; `input`, one item; `output`, one item; `mode`, enum, optional, default the file's own mode (PLATE)                                                                                                                                              |
| `thermalexpansion:compactor_coin`           | Compactor (coin)             | `energy`, int, optional, default 4000; `input`, one item; `output`, one item; `mode`, enum, optional, default the file's own mode (COIN)                                                                                                                                               |
| `thermalexpansion:compactor_gear`           | Compactor (gear)             | `energy`, int, optional, default 4000; `input`, one item; `output`, one item; `mode`, enum, optional, default the file's own mode (GEAR)                                                                                                                                               |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (fill)      | `energy`, int, optional, default 400; `input`, one item; `output`, one item, optional, default `empty`; `fluid`, one fluid; `chance`, int, optional, default 0, from 0 to 100; `reversible`, boolean, optional, default `false`                                                        |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (extract)   | `energy`, int, optional, default 400; `input`, one item; `output`, one item, optional, default `empty`; `fluid`, one fluid; `chance`, int, optional, default 0, from 0 to 100; `reversible`, boolean, optional, default `false`                                                        |
| `thermalexpansion:centrifuge`               | Centrifuge                   | `energy`, int, optional, default 2000; `input`, one item; `output`, a list of items; `chance`, a list of ints from 0 to 100, optional, default 100 for each output; `fluid`, one fluid, optional                                                                                       |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (mobs)            | Either `energy`, int, optional, default 2000; `input`, one item; `output`, a list of items; `chance`, a list of ints, required; `fluid`, one fluid, optional. Or, with an `entity` key, a morb recipe as in the table below                                                            |
| `thermalexpansion:compactor_all`            | Compactor (all modes)        | `energy`, int, optional, default 4000; `input`, one item; `output`, one item; `mode`, enum, optional, default the file's own mode (ALL)                                                                                                                                                |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossil) | `input`, one fluid                                                                                                                                                                                                                                                                     |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (bio)    | `input`, one fluid                                                                                                                                                                                                                                                                     |
| `thermalexpansion:food`                     | Redstone Furnace (food)      | `input`, one item                                                                                                                                                                                                                                                                      |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (lock)  | `input`, one item                                                                                                                                                                                                                                                                      |
| `thermalexpansion:flux`                     | Induction Smelter (lock)     | `input`, one item                                                                                                                                                                                                                                                                      |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (lock)  | `input`, one item                                                                                                                                                                                                                                                                      |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (fluids)     | `input`, one fluid                                                                                                                                                                                                                                                                     |
| `thermalexpansion:refinery`                 | Fractionating Still          | `energy`, int, optional, default 5000; `input`, one fluid; `output`, one fluid; `item`, one item, optional, default `empty`; `chance`, int, optional, default 0                                                                                                                        |
| `thermalexpansion:refinery_potion`          | Fractionating Still (potion) | `energy`, int, optional, default 5000; `input`, one fluid; `output`, one fluid; `item`, one item, optional, default `empty`; `chance`, int, optional, default 0, from 0 to 100                                                                                                         |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator         | `energy`, int, optional, default 4000; `primaryInput`, one item; `secondaryInput`, one item; `output`, one item; `experience`, int, optional, default 500; `type`, enum, optional, default `STANDARD`                                                                                  |
| `thermalexpansion:factorizer`               | Pneumatic Servo              | `input`, one item; `output`, one item; `reverse`, boolean, optional, default `false`                                                                                                                                                                                                   |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (reverse)    | `input`, one item; `output`, one item; `reverse`, boolean, optional, default `true`                                                                                                                                                                                                    |
| `thermalexpansion:reactant`                 | Reactant Dynamo              | `reactant`, one item; `fluid`, one fluid; `energy`, int, optional, default 100000, from 10000 to 200000000                                                                                                                                                                             |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elemental)  | `reactant`, one item; `fluid`, one fluid; `energy`, int, from 10000 to 200000000, required                                                                                                                                                                                             |

A `remove` entry matches on `input` and `output`, and the Reactant bridges remove by `input` (`reactant`) only. Keys marked optional may be left out; every other key is required. A mob entry on `centrifuge_mobs` takes `entity`, an entity id that Thermal Expansion allows as a morb; `xp`, int, optional, default 0; `energy`, int, optional, default 4000; `output`, a list of items; `chance`, a list of ints, one for each output; and `fluid`, one fluid, optional. When `fluid` is left out and `xp` is above 0, the fluid is experience at `xp` times 20. It adds both the standard morb recipe and the reusable one, and a `remove` entry on `centrifuge_mobs` may name the entity id as its `input` to take out both. The seven set bridges (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana`, `reactant_fluid_elemental`) add or remove one `input` in Thermal Expansion's own lists of valid fluids and locked items, and a fluid is written by name. `{ "all": true }` empties any of these tables. The `transposer_fill`, `insolator` and `refinery_potion` bridges replace a recipe that has the same key instead of refusing the add. The `chance` keys of `transposer_extract`, `transposer_fill` and `refinery_potion` take 0 to 100, and the `chance` of `insolator` takes 0 or more.

The `thermalexpansion_native` adapter reaches a Thermal Expansion machine by its name rather than a class, so the bridge names a `machine` in place of `class`, `add` and `list`. The 21 bridges that take a recipe by its own method arguments or edit one of Thermal Expansion's lists, `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` and `arcana`, use this adapter too. The bridge file for the Magmatic Dynamo sets `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` and `"machine": "magmatic"`; its machine_recipes file reads as follows.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Machine                | What it holds                                                    | Add keys                                                     |
| ---------------------- | ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `extruder_igneous`     | Igneous Extruder recipes                                         | `energy`, `output`, `hot`, `cold`                            |
| `extruder_sedimentary` | Sedimentary Extruder recipes                                     | `energy`, `output`, `hot`, `cold`                            |
| `precipitator`         | Precipitator recipes                                             | `energy`, `output`, `input`                                  |
| `fisher`               | Fisher catch outputs, weighted                                   | `output`, `weight`                                           |
| `steam`                | Item fuels for the Steam Dynamo                                  | `input`, `energy`                                            |
| `enervation`           | Item fuels for the Enervation Dynamo                             | `input`, `energy`                                            |
| `numismatic`           | Item fuels for the Numismatic Dynamo                             | `input`, `energy`                                            |
| `lapidary`             | Gem fuels for the Lapidary Dynamo                                | `input`, `energy`                                            |
| `gourmand`             | Food fuels for the Gourmand Dynamo                               | `input`, `energy`                                            |
| `magmatic`             | Fluid fuels for the Magmatic Dynamo                              | `input`, `energy`                                            |
| `compression`          | Fluid fuels for the Compression Dynamo                           | `input`, `energy`                                            |
| `coolant`              | Coolants, each with an RF value and a factor                     | `input`, `rf`, `factor`                                      |
| `fisher_bait`          | Baits for the Fisher, each with a multiplier                     | `input`, `multiplier`                                        |
| `tapper_fertilizer`    | Fertilizers for the Tapper, each with a multiplier               | `input`, `multiplier`                                        |
| `xp_collector`         | Catalysts for the XP Collector, each with XP and a factor        | `input`, `xp`, `factor`                                      |
| `diffuser`             | Reagents for the Diffuser, each with an amplifier and a duration | `input`, `amplifier`, `duration`                             |
| `tapper_item`          | Fluid output for an input item                                   | `input`, `output` (a fluid)                                  |
| `tapper_block`         | Fluid output for an input block                                  | `input`, `output` (a fluid)                                  |
| `tapper_tree`          | Log and leaf blocks the Tapper reads from a tree                 | `log`, `leaf` (a block as `modid:name` or `modid:name:meta`) |

A `remove` entry matches on `input` (`output` for `fisher`, `log` for `tapper_tree`). A reload puts back the original values. The last `fisher` entry and the last `tapper_tree` entry cannot be removed, because Thermal Expansion would crash, so RDPL logs it and keeps that entry.

### Chisel carving

The `chisel_native` adapter edits Chisel's carving groups, the sets of blocks the chisel turns into one another. The bridge `chisel:carving` loads only when Chisel is installed. Its entries are of three kinds: one per group, which has a name and no output, one per variation, which has an output and no name, and one per group sound, which has a name and no output. A `remove` entry therefore names a group, a variation or, through the group's name, its sound. Chisel keeps its groups in several linked indexes, so RDPL changes them only through Chisel's own calls.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Entry key | Where  | Value                    | What it does                                                                                                                                                      |
| --------- | ------ | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`   | remove | `#<group name>`          | Removes the whole group with its variations                                                                                                                       |
| `output`  | remove | item                     | Removes that variation from every group that holds it. With `input` set to `#<group name>` in the same entry, it removes the variation from that group only       |
| `group`   | add    | text, required           | The group's name. A group that does not exist is created                                                                                                          |
| `output`  | add    | item, optional           | The variation to put in the group. Left out, the entry only creates an empty group                                                                                |
| `order`   | add    | whole number, optional   | Where the variation sorts in the group. The default is the group's highest order plus 1                                                                           |
| `sound`   | add    | sound event id, optional | The sound the chisel plays for the group. With no `output`, it sets the sound on an existing group, or creates the group first. An unknown sound event is refused |

An add is refused and logged when the group already exists and neither `output` nor `sound` is given, or when the group already holds that item. Chisel does not take variations out of a group built from an ore dictionary name, so removing from one logs Chisel's own refusal. A reload undoes every add and remove, and puts a changed group sound back to the one it had.

### Draconic Evolution fusion

The `draconicevolution_native` adapter edits the Fusion Crafting recipes. The bridge `draconicevolution:fusion` loads only when Draconic Evolution is installed. Each fusion recipe is one entry: its inputs are the catalyst and the ingredients, its output the result. The Energy Core structure is not part of it: its blocks have their own bridge, `draconicevolution:energy_core`, under the next heading.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Entry key     | Where  | Value                              | What it does                                                                    |
| ------------- | ------ | ---------------------------------- | ------------------------------------------------------------------------------- |
| `input`       | remove | item or `#<ore name>`              | Matches the catalyst or any ingredient                                          |
| `output`      | remove | item                               | Matches the result. Give both keys to match both                                |
| `output`      | add    | item, required                     | The result                                                                      |
| `catalyst`    | add    | item, required                     | The item in the middle injector                                                 |
| `ingredients` | add    | list of items or `#<ore name>`     | One or more items for the outer injectors. An ore name with no items is refused |
| `energy`      | add    | whole number, 0 or more            | The energy each ingredient costs                                                |
| `tier`        | add    | whole number from 0 to 3, optional | `0` is basic and `3` is chaotic. The default is `0`                             |

Draconic Evolution's own check can still refuse a recipe, for example when it holds too many ingredients, and the refusal is logged. A reload puts back what was removed and drops what was added.

### Industrial Foregoing bioreactor and protein reactor

The `industrialforegoing_native` adapter edits the items the Bioreactor and the Protein Reactor accept. The bridges `industrialforegoing:bioreactor` and `industrialforegoing:protein_reactor` load only when Industrial Foregoing is installed. Each entry is one accepted item and has no output.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Entry key | Where  | Value                           | What it does                                                                                                                                                                                                      |
| --------- | ------ | ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`   | remove | item or `#<ore name>`           | Removes the entry that accepts that item                                                                                                                                                                          |
| `input`   | add    | item, required                  | The item the machine accepts                                                                                                                                                                                      |
| `nbt`     | add    | compound or SNBT text, optional | A stack with NBT is accepted only when its tag holds every key and value given here. A stack with no NBT is always accepted. Left out, the NBT is never checked. A compound that does not parse refuses the entry |

A reload drops the added entries and puts the removed ones back at their place.

### Draconic Evolution energy core

The `draconicevolution_native` adapter also edits the Energy Core structure. The bridge `draconicevolution:energy_core` loads only when Draconic Evolution is installed. Each entry sets the block that replaces one layer of a core tier, the outer or the inner layer, in every energy core of that tier. The layers are the vanilla ones: the outer layer holds draconium blocks in tiers 2 to 7 and draconic blocks in tier 8, and the inner layer holds redstone blocks in tiers 4 to 7 and draconium blocks in tier 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Entry key | Where | Value                              | What it does                                                             |
| --------- | ----- | ---------------------------------- | ------------------------------------------------------------------------ |
| `tier`    | add   | whole number from 1 to 8, required | The core tier to edit                                                    |
| `inner`   | add   | registered block name, optional    | Replaces the inner layer of that tier. Tiers 1 to 3 have no inner blocks |
| `outer`   | add   | registered block name, optional    | Replaces the outer layer of that tier. Tier 1 has no outer blocks        |

Give `inner`, `outer` or both. A name that is not a registered block, or a layer the tier does not have, refuses the whole entry and logs the reason, and the other key of that entry is not applied either. A reload undoes every edit and puts the vanilla blocks back.

### Industrial Foregoing laser drill

The `industrialforegoing_native` adapter edits what the Laser Drill mines. The bridge `industrialforegoing:laser_drill` loads only when Industrial Foregoing is installed. Each entry is one rarity of an ore: the output is the ore, and there are no inputs. After every change RDPL rebuilds the drill's per-level tables the way Industrial Foregoing does.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Entry key   | Where  | Value                                  | What it does                                                                                                                  |
| ----------- | ------ | -------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `output`    | remove | item or `#<ore name>`                  | Removes every rarity of that ore                                                                                              |
| `lens`      | remove | whole number from 0 to 32767           | Removes the rarities of every ore mined with that lens, by its metadata value                                                 |
| `whitelist` | remove | biome id or list of biome ids          | Removes the rarities whose whitelist holds any of those biomes. A biome id that does not exist removes nothing                |
| `blacklist` | remove | biome id or list of biome ids          | Removes the rarities whose blacklist holds any of those biomes. A biome id that does not exist removes nothing                |
| `output`    | add    | item or `#<ore name>`, required        | The ore. An ore dictionary name uses its first entry                                                                          |
| `lens`      | add    | whole number from 0 to 32767, required | The lens, by its metadata value, that mines it. If the ore already has an entry, Industrial Foregoing keeps that entry's lens |
| `weight`    | add    | whole number, 1 or more, required      | How likely it is against the other ores at the same height                                                                    |
| `minY`      | add    | whole number from 0 to 255, required   | The lowest height it is found at                                                                                              |
| `maxY`      | add    | whole number from 0 to 255, required   | The highest height. `minY` may not be above it                                                                                |
| `whitelist` | add    | list of biome ids, optional            | The biomes it is found in. Left out, any biome                                                                                |
| `blacklist` | add    | list of biome ids, optional            | The biomes it is not found in. A biome id that does not exist refuses the entry                                               |

A remove entry may hold `output`, `input`, `lens`, `whitelist` and `blacklist` together, and removes only the rarities that match every key it names. An entry with only `lens`, `whitelist` or `blacklist` is valid. An ore left with no rarity is dropped from the drill.

A reload puts removed rarities back at their place and drops the added ones.

### Applied Energistics 2 machines

The Applied Energistics 2 bridges load only when Applied Energistics 2 is installed. `appliedenergistics2:charger` is a plain bridge. The Grinder, the Inscriber, Attunement, the Matter Cannon and Spatial go through the `appliedenergistics2_native` adapter, so their bridge files name a `machine` (`grinder`, `inscriber`, `attunement`, `cannon` or `spatial`) in place of `class`, `add` and `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Bridge                           | Machine                   | Entry keys                                                                                                                                                                                                                                                                                                                    |
| -------------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Charger                   | `item`, one item; `rate`, a number, which Applied Energistics 2 caps at 16000                                                                                                                                                                                                                                                 |
| `appliedenergistics2:grinder`    | Grinder                   | `input`, one item; `output`, one item; `turns`, whole number, default 8; `optional`, one item, optional; `optional_chance`, a number, optional, default 1.0; `second_optional`, one item, optional; `second_chance`, a number, optional, default 1.0                                                                          |
| `appliedenergistics2:inscriber`  | Inscriber                 | `type`, `inscribe` or `press`, optional, default `press`; `input`, a list of items or ore names; `output`, one item; `top`, one item; `bottom`, one item                                                                                                                                                                      |
| `appliedenergistics2:attunement` | Attunement (P2P tunnels)  | exactly one of `item` (one item or an ore name starting with `#`), `mod` (a mod id) or `capability` (the capability interface's class name, such as `net.minecraftforge.energy.IEnergyStorage`); `tunnel`, one of `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Matter Cannon ammo        | `item`, one item (its size is ignored); `weight`, a number of zero or more                                                                                                                                                                                                                                                    |
| `appliedenergistics2:spatial`    | Spatial storage whitelist | `class`, the class name of a tile entity that spatial storage may move                                                                                                                                                                                                                                                        |

A `remove` entry for the Charger takes `input`, the item, and nothing else, since the charger holds only a rate for each item. Adding an item that already has a rate changes the rate, and a reload does not put the old rate back. The Grinder and the Inscriber match a `remove` entry on `input` and `output`, and the Inscriber's `input` also accepts an ore name starting with `#`. An Inscriber `add` needs at least one of `top` and `bottom`. The Grinder logs `already has a recipe` when the input is taken. An `optional_chance` or `second_chance` given without its item is refused. A `remove` entry for Attunement takes `input`, the item, the mod id or the capability class name. A `remove` entry for the Matter Cannon takes `input`, the item. A `remove` entry for Spatial takes `input`, the class name. Adding an item that Attunement or the Matter Cannon already holds replaces its old value. Spatial refuses a class that is not a tile entity, `TileEntity` itself and a class already on the list.

A removed Inscriber recipe stays in Applied Energistics 2's lists of accepted inputs and optional items, because its API cannot clear them. The recipe itself no longer runs.

### Forestry machines

The Forestry bridges load only when Forestry is installed. Most take a machine's recipe or fuel as the arguments of its own add call, so an entry names those arguments as keys. A `remove` entry matches on a recipe's input and output, and `{ "all": true }` clears the machine.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

Beehive and charcoal entries name species by uid and blocks by name:

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Bridge                         | Machine                     | Entry keys                                                                                                                                                                                      |
| ------------------------------ | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpenter                   | `packagingTime`, int, optional, default 20; `liquid`, one fluid, optional; `box`, one item, optional, default `empty`; `product`, one item; `materials`, a `pattern`                            |
| `forestry:centrifuge`          | Centrifuge                  | `timePerItem`, int, optional, default 20; `resource`, one item; `products`, a `map:stack:float` of items to chances; a chance left out is 1.0                                                   |
| `forestry:fabricator`          | Thermionic Fabricator       | `plan`, one item, optional, default `empty`; `molten`, one fluid; `result`, one item; `pattern`, a `pattern`                                                                                    |
| `forestry:fabricator_smelting` | Thermionic Fabricator melt  | `resource`, one item; `molten`, one fluid; `meltingPoint`, int                                                                                                                                  |
| `forestry:fermenter`           | Fermenter                   | `resource`, one item; `fermentationValue`, int, optional, default 100; `modifier`, float, optional, default 1.0; `output`, one fluid; `liquid`, one fluid, optional                             |
| `forestry:fermenter_ore`       | Fermenter (ore)             | `resource`, an ore dictionary name; `fermentationValue`, int, optional, default 100; `modifier`, float, optional, default 1.0; `output`, one fluid; `liquid`, one fluid, optional               |
| `forestry:moistener`           | Moistener                   | `resource`, one item; `product`, one item; `timePerItem`, int, optional, default 20                                                                                                             |
| `forestry:squeezer`            | Squeezer                    | `timePerItem`, int, optional, default 20; `resources`, a list of one to nine items; `liquid`, one fluid; `remnants`, one item, optional, default `empty`; `chance`, int, optional, default 100  |
| `forestry:still`               | Still                       | `timePerUnit`, int, optional, default 100; `input`, one fluid; `output`, one fluid                                                                                                              |
| `forestry:hygroregulator`      | Hygroregulator              | `resource`, one fluid; `transferTime`, int; `tempChange`, float; `humidChange`, float                                                                                                           |
| `forestry:squeezer_container`  | Squeezer (containers)       | `container`, one item; `time`, int; `remnants`, one item; `chance`, float                                                                                                                       |
| `forestry:fermenter_fuel`      | Fermenter fuel              | `item`, one item; `fermentPerCycle`, int; `burnDuration`, int                                                                                                                                   |
| `forestry:moistener_resource`  | Moistener resources         | `item`, one item; `product`, one item; `stage`, int; `moistenerValue`, int                                                                                                                      |
| `forestry:rain_substrate`      | Rainmaker substrates        | `item`, one item; `duration`, int, optional; `speed`, float                                                                                                                                     |
| `forestry:bronze_engine_fuel`  | Bronze Engine fuel          | `fluid`, a fluid name; `powerPerCycle`, int; `burnDuration`, int; `dissipationMultiplier`, int                                                                                                  |
| `forestry:copper_engine_fuel`  | Copper Engine fuel          | `fuel`, one item; `powerPerCycle`, int; `burnDuration`, int                                                                                                                                     |
| `forestry:generator_fuel`      | Electrical Engine fuel      | `fuel`, one fluid; `eu`, int; `rate`, int                                                                                                                                                       |
| `forestry:bee_product`         | Bee products                | `species`, a bee species uid such as `forestry.speciesForest`; `output`, one item; `chance`, a number above 0 and up to 1. A `remove` gives the species uid as `input` and the item as `output` |
| `forestry:bee_specialty`       | Bee specialty products      | `species`, a bee species uid; `output`, one item; `chance`, a number above 0 and up to 1. A `remove` gives the species uid as `input` and the item as `output`                                  |
| `forestry:bee_mutation`        | Bee mutations               | `output`, `first` and `second`, bee species uids; `chance`, a number above 0 and up to 1; optional conditions `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` and `time`   |
| `forestry:charcoal_wall`       | Charcoal pile walls         | `block`, one block; `amount`, int                                                                                                                                                               |
| `forestry:charcoal_wall_state` | Charcoal pile walls (state) | `state`, one block state; `amount`, int                                                                                                                                                         |

The Carpenter and the Fabricator take their grid as a `pattern`. Their patterns take no mirrored flag, and Forestry rejects a `|` alternative ingredient, so write each alternative as an ore dictionary name. In the Carpenter, `liquid` may be left out. The Squeezer's `resources` is a list, written as `["minecraft:sugar"]`; a lone string no longer works. The Squeezer's `remnants` and `chance` go together: give both or neither. A `rain_substrate` entry without `duration` is a reverse substrate that the Rainmaker takes as its default dissipation charge. In `bronze_engine_fuel` the fluid is written as its name alone, such as `water`, and a `remove` entry names it the same way. The default `generator_fuel` entries use a 1 mB stack, so a pack writes `"bio.ethanol 1"` for its fuel.

The Hygroregulator and the fuel bridges that have no product have no `output` to match, so a `remove` entry for them gives `input` only.

A `remove` skips Forestry's own removal, so the Still and the Fermenter keep a removed recipe's fluid in their lists of accepted fluids, and the tank still takes it. A machine that Forestry's config disables has no recipe list, and its bridge logs that it cannot find it. The fuel lists are filled during Forestry's pre-initialization, so a bridge changes them only after that.

`forestry:fermenter_ore` takes its `resource` as a bare ore dictionary name with no `#`, such as `treeSapling`, and otherwise has the keys, defaults and recipe list of `forestry:fermenter`.

The bee bridges name a species by its uid, such as `forestry.speciesForest`, and a species that is not registered skips the entry. `bee_product` adds a product a bee of that species makes in the apiary, and `bee_specialty` adds a specialty, which a bee makes only while it is jubilant, content with its surroundings; each takes a `chance` above 0 and up to 1. A `remove` for either gives the species uid as `input` and the item as `output`. It matches the product by item, so a `chance` in the entry is not compared and the removal takes the product whatever its chance.

`forestry:bee_mutation` adds a mutation of two parent species into one result. `chance` is a fraction and Forestry stores it as a whole percent, rounded, so `0.2` is 20 percent. `secret` is true or false and marks the mutation secret, as Forestry does for its own secret ones. `temperature` and `humidity` are names such as `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (and `NONE`) and `ARID`, `NORMAL`, `DAMP`; with a `max` key beside it they give a range, and a `max` key alone is refused. `time` is `day` or `night`. A mutation cannot be given a biome type, a date range or a block requirement. A `remove` takes either parent uid as `input` and the result uid as `output`; `output` alone removes every mutation that makes that species.

The two charcoal bridges add a wall for the charcoal pile. `forestry:charcoal_wall` takes a whole block of any state, and `forestry:charcoal_wall_state` one block state, written as `minecraft:stone[variant=granite]`. `amount` is how much charcoal the wall adds, from -7 to 54 with Forestry's default charcoal amount. Forestry rejects any other amount, and RDPL logs that entry as failed. A `remove` on either bridge gives the block name as `input` and takes out every wall that matches it, whichever bridge added it, where Forestry's own removal takes only the first.

### IndustrialCraft 2 machines

IndustrialCraft 2 comes in two builds that share the mod id `ic2`, the experimental one and IndustrialCraft 2 Classic, and their machine code differs. The bridges for the experimental build are described here and carry the `class:` entry from [Pack options](02-how-packs-work.md#pack-options) in their `requires`, so they stay inactive under Classic. The Classic bridges are in the next section.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

An `input` is written as `modid:item@meta*amount`, `OreDict:name*amount` or, for a fluid, `Fluid:name*amount`. Leaving out `@meta` means metadata 0, and `@*` matches any metadata. The `metadata` is a text in the form of an NBT compound such as `{minHeat:1000}`, and `{}` when the machine needs none. With `replace` set to `true` an existing recipe for the same input is replaced. An unknown item is logged and the entry is skipped.

| Bridge                       | Machine                         | Entry keys                                                                                     |
| ---------------------------- | ------------------------------- | ---------------------------------------------------------------------------------------------- |
| `ic2:macerator`              | Macerator                       | `input`, `metadata`, `replace`, `outputs`, a list of items                                     |
| `ic2:extractor`              | Extractor                       | `input`, `metadata`, `replace`, `outputs`                                                      |
| `ic2:compressor`             | Compressor                      | `input`, `metadata`, `replace`, `outputs`                                                      |
| `ic2:centrifuge`             | Thermal Centrifuge              | `input`, `metadata` with `minHeat`, `replace`, `outputs`                                       |
| `ic2:block_cutter`           | Block Cutter                    | `input`, `metadata` with `hardness`, `replace`, `outputs`                                      |
| `ic2:blast_furnace`          | Blast Furnace                   | `input`, `metadata` with `fluid` and `duration`, `replace`, `outputs`                          |
| `ic2:metal_former_extruding` | Metal Former (extruding)        | `input`, `metadata`, `replace`, `outputs`                                                      |
| `ic2:metal_former_cutting`   | Metal Former (cutting)          | `input`, `metadata`, `replace`, `outputs`                                                      |
| `ic2:metal_former_rolling`   | Metal Former (rolling)          | `input`, `metadata`, `replace`, `outputs`                                                      |
| `ic2:ore_washing`            | Ore Washing Plant               | `input`, `metadata` with `amount`, `replace`, `outputs`                                        |
| `ic2:canner_bottle`          | Canning Machine (filling)       | `container`, `fill`, both written like an `input`; `output`, one item                          |
| `ic2:canner_enrich`          | Canning Machine (enriching)     | `fluid`, one fluid; `additive`, written like an `input`; `output`, one fluid                   |
| `ic2:fermenter`              | Fermenter                       | `input`, a fluid name; `inputAmount`; `heat`; `output`, a fluid name; `outputAmount`           |
| `ic2:electrolyzer`           | Electrolyzer                    | `input`, a fluid name; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, a list of objects |
| `ic2:semi_fluid_generator`   | Semifluid Generator             | `fluidName`; `energyPerMb`; `energyPerTick`                                                    |
| `ic2:fluid_heat_generator`   | Liquid Fuel Firebox             | `fluidName`; `amount`; `heat`                                                                  |
| `ic2:liquid_heatup`          | Liquid Heat Exchanger (heating) | `fluidName`, the cold fluid; `fluidOutput`; `huPerMB`                                          |
| `ic2:liquid_cooldown`        | Liquid Heat Exchanger (cooling) | `fluidName`, the hot fluid; `fluidOutput`; `huPerMB`                                           |
| `ic2:matter_amplifier`       | Mass Fabricator amplifiers      | `input`, `amplification`, `metadata`, `replace`                                                |
| `ic2:recycler_blacklist`     | Recycler blacklist              | `input`                                                                                        |
| `ic2:recycler_whitelist`     | Recycler whitelist              | `input`                                                                                        |
| `ic2:scrapbox_drops`         | Scrap Box drops                 | `drop`, one item; `weight`, a number relative to the other drops                               |

The `outputs` of the Electrolyzer are objects with `fluidName`, `fluidAmount` and `tankDirection`, a side name; this is the `objects` kind from the argument kinds table under [Machine recipes](#machine-recipes). A `remove` entry matches on `input` and `output` where the machine's list holds both. The Fermenter and the Electrolyzer match a `remove` entry on the name of the output fluid. The fluid fuels, the heat exchanger and the Recycler lists have no output to match, so their `remove` entries give `input` only, and the Mass Fabricator amplifiers work the same way. The Scrap Box drops match on `output`, the item. The machines that keep a recipe cache, from the Macerator to the Recycler lists, are refreshed after a change, as shown under `refresh` above, so a removed recipe stops working at once. Give the metadata keys the table lists: a Blast Furnace recipe with `{}` has a `fluid` and `duration` of 0 and never runs.

IndustrialCraft 2 has no store that a bridge could change for four things, so they have no bridge: the Recycler recipes themselves (use the two lists above), the machines that empty and fill fluid containers, the furnace (it reads the vanilla furnace recipes, see [Furnace recipes and fuels](#furnace-recipes-and-fuels)), and the advanced crafting recipes, which are crafting table recipes.

The Fermenter and the Electrolyzer also run through the `ic2_native` adapter, with the machines `fermenter` and `electrolyzer`, so a `remove` entry for either goes by the output fluid name, and the `add` keys are the ones in the table. The Scrap Box drops run through the same adapter, with the machine `scrapbox`. After any change, a removal, an add or a restore, the bridge rebuilds the cumulative chance bounds of the drops, so the remaining drops share the chance by their weights.

### IndustrialCraft 2 Classic machines

The Classic bridges load only under IndustrialCraft 2 Classic, which they recognize by the `class:` entry of their `requires`. Every `add` entry needs an `id`, a name of your choosing for the recipe; a duplicate gets a suffix. The canning machine, its fuel and its repair recipes go through the `ic2classic_native` adapter, so their bridge files name a `machine` in place of `class`, `add` and `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Bridge                              | Machine                    | Entry keys                                                                                                                                                                                                              |
| ----------------------------------- | -------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Macerator                  | `id`; `input`, an object with `stack` and `amount`; `output`, one item; `xp`, number, optional, default 0                                                                                                               |
| `ic2classic:compressor`             | Compressor                 | `id`, `input`, `output`, `xp`, number, optional, default 0                                                                                                                                                              |
| `ic2classic:extractor`              | Extractor                  | `id`, `input`, `output`, `xp`, number, optional, default 0                                                                                                                                                              |
| `ic2classic:sawmill`                | Sawmill                    | `id`, `input`, `output`, `xp`, number, optional, default 0                                                                                                                                                              |
| `ic2classic:massfab_amplifier`      | Mass Fabricator amplifiers | `input`, one item; `amplification`, whole number; `id`, optional; the UU matter output is added by IC2 Classic                                                                                                          |
| `ic2classic:recycler`               | Recycler                   | `id`, `input`, `output`                                                                                                                                                                                                 |
| `ic2classic:electrolyzer_charge`    | Electrolyzer (charging)    | `id`; `input`, one item; `output`, one item; `energy`, whole number                                                                                                                                                     |
| `ic2classic:electrolyzer_discharge` | Electrolyzer (discharging) | `id`, `input`, `output`, `energy`                                                                                                                                                                                       |
| `ic2classic:electrolyzer_both`      | Electrolyzer (both ways)   | `id`, `input`, `output`, `energy`; one recipe that charges and discharges                                                                                                                                               |
| `ic2classic:fluid_generator`        | Fluid Generator            | `fluid`, a fluid name; `burnTicks`, whole number; `euPerTick`, a number                                                                                                                                                 |
| `ic2classic:rare_earth`             | Rare Earth Extractor       | `value`, a number; `items`, a list of items                                                                                                                                                                             |
| `ic2classic:scrapbox`               | Scrap Box drops            | `drop`, one item; `chance`, a number                                                                                                                                                                                    |
| `ic2classic:canner`                 | Canning Machine            | `container`, one item; `input`, an item or an ore name starting with `#`; `output`, one item; `amount`, optional                                                                                                        |
| `ic2classic:canner_fuel`            | Canning Machine fuel       | `item`, one item; `amount`, required, from 1 to 1000000; `multiplier`, optional, default 0                                                                                                                              |
| `ic2classic:canner_effect`          | Canning Machine (effect)   | `item`, one item; `effect`, whole number from 1 to 1023                                                                                                                                                                 |
| `ic2classic:canner_repair`          | Canning Machine (repair)   | `item`, one IC2 Classic damageable item; `meta`, whole number from 0 to 32767, optional, default 32767; `input`, an item or an ore name starting with `#`; `amount`, optional; `effect`, whole number from 1 to 1000000 |

In the machine bridges, a `remove` entry matches on `input` and `output`. The Fluid Generator and the Rare Earth Extractor give `input` only, and the Scrap Box gives `output`. A Recycler `remove` cannot stop an item from being recycled, because items without a recipe fall back to scrap in the machine itself. An Electrolyzer recipe that works both ways is one entry in `ic2classic:electrolyzer_both`; removing it there drops both directions, while a removal in the charging or discharging bridge leaves the other direction. If an `id` is already used, the bridge retries it as `id_2`, `id_3` and so on up to 99 before it gives up. After a Scrap Box change the bridge recomputes the drop chances itself.

`ic2classic:canner_repair` lists the Canning Machine's repair recipes, so a `remove` entry matches on `input`, and a file-level `all` clears them.

`ic2classic:canner_effect` sets which effect id the Canning Machine gives an item. An `add` gives the item an effect id, and a `remove` entry names the `item` and takes its effect id away. The effect itself, what the id does when the item is canned, is code in IC2 Classic, so a pack can only attach an existing id to an item; a new effect is under Left out in the [reference](11-reference.md).

IndustrialCraft 2 Classic has no bridge for the furnace (it reads the vanilla furnace recipes), the advanced crafting recipes (they are crafting table recipes), the ore scan registry and the teleporter registry, none of which is a list of machine recipes.

### Extra Utilities 2 machines

The Extra Utilities 2 bridges load only when Extra Utilities 2 is installed. The furnace, the crusher, the enchanter, the resonator and the ten generators all go through the `extrautils2_native` adapter, and each bridge file names the machine or generator as its `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Needs a rainbow" }
  ]
}
```

| Bridge                             | Machine               | Entry keys                                                                                                                                  |
| ---------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Furnace               | `input`, one item; `output`, one item; `energy`, optional, default 2000; `time`, optional, default 200                                      |
| `extrautils2:crusher`              | Crusher               | `input`, `output`; `secondary` and `chance` together, optional; `energy`, optional, default 4000; `time`, optional, default 200             |
| `extrautils2:enchanter`            | Enchanter             | `input`, `output`; `lapis`, whole number; `gem`, an ore name; `energy`, required; `time`, optional                                          |
| `extrautils2:resonator`            | Resonator             | `input`, `output`; `energy`, whole number; `ownerTag`, `true` or `false`; `requirementText`, optional; `rainbow`, optional, default `false` |
| `extrautils2:generator_tnt`        | TNT Generator         | `input`, one item; `energy`, total RF; `rate`, RF per tick, required                                                                        |
| `extrautils2:generator_pink`       | Pink Generator        | `input`, `energy`, `rate`, required                                                                                                         |
| `extrautils2:generator_netherstar` | Nether Star Generator | `input`, `energy`, `rate`, required                                                                                                         |
| `extrautils2:generator_ender`      | Ender Generator       | `input`, `energy`, `rate`, required                                                                                                         |
| `extrautils2:generator_dragon`     | Dragon Generator      | `input`, `energy`, `rate`, required                                                                                                         |
| `extrautils2:generator_ice`        | Ice Generator         | `input`, `energy`, `rate`, required                                                                                                         |
| `extrautils2:generator_death`      | Death Generator       | `input`, `energy`, `rate`, required                                                                                                         |
| `extrautils2:generator_lava`       | Lava Generator        | `energy`, `rate`; `fluid`, a fluid name; `amount`, in millibuckets                                                                          |
| `extrautils2:generator_redstone`   | Redstone Generator    | `energy`, `rate`; `item`, an item or an ore name; `count`; `fluid`; `amount`                                                                |
| `extrautils2:generator_slime`      | Slime Generator       | `energy`, `rate`; `item`; `count`; `item2`, an item with its count                                                                          |

For the Furnace, the Crusher and the Enchanter, `energy` is the total RF a craft takes and `time` is the processing time in ticks (1 to 1000000). The Enchanter requires `energy`; without `time` it uses the Enchanter's rate of 40 RF per tick. The Crusher's `secondary` and `chance` must both be given or both left out. On the Resonator, `rainbow` set to `true` makes the recipe progress only while a Rainbow Generator on the same frequency is providing power, and sets the requirement text to "[Requires an active Rainbow Generator]" unless `requirementText` gives other text. Without `rainbow`, `requirementText` only changes the text shown. A resonator `shouldProgress` closure (a Groovy function) has no data form, so a pack cannot set one; `rainbow` covers the stock case.

The first group of generators takes one burnable item. Its burn time is `energy` divided by `rate`, and `rate` is required. The Ice Generator also takes snow, since snow is one of its fuels. The last three generators take a recipe with the inputs shown, and a key the machine does not have is refused. A `remove` entry matches the item, or for the Crusher the `input` and `output`. The Furnace's built-in recipes mirror vanilla smelting, so a `remove` on `extrautils2:furnace` never matches them: remove those through vanilla smelting (see [Furnace recipes and fuels](#furnace-recipes-and-fuels)), and use the bridge only to add furnace-only recipes. The default Pink Generator recipe has no listed inputs, so a `remove` never takes it out. The Enchanter bridge opens only once Extra Utilities 2 has set up its machines, and the generators and the other machines restore a removed recipe at its old place on a reload.

Six generators have no bridge. The furnace, survivalist and overclock generators use the vanilla burn times, which change through a Forge fuel handler. The potion, enchant and culinary generators compute their output from the stack, so no list of recipes exists for them.

The Grid Power bridge (`extrautils2:grid_power`) sets the power multiplier, the scaling and the base power of a passive generator. Each entry names a `generator`, one of the Extra Utilities 2 passive generator types, matched without regard to case. Give a `multiplier`, a `scaling`, a `basePower` or any of them together. `basePower` is the generator's base power in GP, the number Extra Utilities 2 shows as "Base Power Given": the generator's output is multiplied by your value divided by the original one, so the Solar Panel at `basePower` 3 gives three times its normal output, and a value equal to the original changes nothing. The tooltip keeps showing the original number. The closure power level is not changeable. There is no `remove` on this bridge: take the entry out of the file, or the whole pack, and reload, and the generator's values go back exactly as they were.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Key          | Required                                      | Type             | Default                   | Meaning                                                                                                                  |
| ------------ | --------------------------------------------- | ---------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `generator`  | Yes                                           | Text             | None                      | The passive generator type. The error lists the accepted names.                                                          |
| `multiplier` | One of `multiplier`, `scaling` or `basePower` | Number or text   | The value before the pack | A number from 0 to 1000000, or one of `constant`, `solar`, `lunar` or `wind`.                                            |
| `scaling`    | One of `multiplier`, `scaling` or `basePower` | Array of numbers | The value before the pack | Pairs of a power threshold (GP, 0 to 1000000000, rising) and a factor (0 to 1), such as `[80, 0.66, 160, 0.5]`.          |
| `basePower`  | One of `multiplier`, `scaling` or `basePower` | Number           | The value before the pack | A number from 0 to 1000000, the generator's base power in GP. The output is scaled by this over the original base power. |

### Botania

The Botania bridges load only when Botania is installed. Most are plain bridges that declare their keys in the bridge file. The special flowers, the brew types, the Lexicon entries, the Lexicon pages and the Lexicon recipe mappings go through the `botania_native` adapter, so their bridge files name a `machine` in place of `class`, `add` and `list`. The Botania Tweaks agglomeration builder and agglomeration pages go through the same adapter (see Botania Tweaks below). These are the known limits:

- Removing by an item output also removes ore-dictionary recipes that make that item.
- Removing a special flower output (Petal Apothecary) removes every apothecary recipe for a special flower, since outputs match without NBT.
- A removed recipe still shows on its Lexicon page.
- Mana infusion, alchemy and conjuration share one recipe list, so a remove by output in one bridge also removes matching recipes of the other two.
- A recipe whose input is a fluid container never matches a fluid-name selector.
- A placed flower whose key was removed stays in the world and does nothing.
- Lexicon recipe pages (crafting, infusion, rune, petal, elven) take the first recipe whose output matches the entry's item and meta, without NBT; a crafting page takes a `recipe` id or a list of ids; a brew page takes `brew` and `bottom` text. A `remove` on `botania:lexicon_entry` with `input` set to `#<category name>` removes every entry in that category, and on `botania:lexicon_page` with `input` set to `#<entry name>` removes the pages of that entry.
- A Lexicon recipe mapping decides which entry and page the Lexicon opens for an item. A remove drops the mapping only; the page stays.
- A `remove` on `botania:mana_infusion` with `input` set to `#catalyst:<block>` or `#catalyst:<block>:<meta>` removes the recipes of the shared list that use that catalyst block, such as `#catalyst:botania:alchemycatalyst`; a recipe with no catalyst never matches it. Only mana infusion has the catalyst role.
- A flower added with `mini` is removed together with its mini flower when the pack reloads; removing a flower of Botania's own does not remove its Chibi flower, which stays under its own key.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Bridge                     | Machine                           | Entry keys                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------- | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Petal Apothecary                  | `output`, one item; `inputs`, a list of ingredients                                                                                                                                                                                                                                                                                                                                                   |
| `botania:brew`             | Brew types                        | `brew`, an object with `key`, `name`, `color`, `cost`, `effects`, `incense` and `bloodPendant`; `color` is optional, default 16777215 (0xFFFFFF); each effect has `potion`, `duration` and `amplifier`; `incense` and `bloodPendant` are optional, `true` or `false`, default `true`, and `false` keeps the brew out of incense sticks or the blood pendant. A remove takes the brew `key` as `input` |
| `botania:brew_recipe`      | Brew recipes                      | `brew`, the key of a brew type; `inputs`, a list of ingredients                                                                                                                                                                                                                                                                                                                                       |
| `botania:elven_trade`      | Elven Trade                       | `outputs`, a list of items; `inputs`, a list of ingredients                                                                                                                                                                                                                                                                                                                                           |
| `botania:flower_menu`      | Creative flower menu              | `key`, the key of a special flower                                                                                                                                                                                                                                                                                                                                                                    |
| `botania:flowers`          | Special flowers (adapter)         | `key`; `class`, the flower's class; `mod`, optional, default `botania`; `mini`, optional, the class of a mini flower, registered as `<key>Chibi` with its signature, its mini flower table entry and the mana infusion recipe that turns the flower into it                                                                                                                                           |
| `botania:knowledge`        | Lexicon knowledge types           | `id`; `color`, a color name, optional, default `RESET`; `autoUnlock`, `true` or `false`, optional, default `false`                                                                                                                                                                                                                                                                                    |
| `botania:lexicon_category` | Lexicon categories                | `name`; `icon`, an object with `path`; `priority`, a whole number, optional, default 5                                                                                                                                                                                                                                                                                                                |
| `botania:lexicon_entry`    | Lexicon entries (adapter)         | `name`; `category`; `icon`, optional; `priority`, optional, `true` or `false`; `knowledge`, optional, a knowledge type id; `extra`, an item or a list, optional                                                                                                                                                                                                                                       |
| `botania:lexicon_page`     | Lexicon pages (adapter)           | `entry`, the Lexicon entry name; `type`; `name`; `index`, optional; `resource` for an image; `entity` and `size` for an entity page, `size` a whole number from 1 up; `recipe` for a crafting page, one id or a list; `output` for a petal, rune, infusion or elven page, one item or a list; `brew` and `bottom` for a brew page                                                                     |
| `botania:lexicon_mapping`  | Lexicon recipe mappings (adapter) | `stack`, one item; `entry`, the Lexicon entry name; `page`, a whole number from 0 to the entry's last page. An add is refused when the stack already has a mapping, the entry is unknown or the page is out of range. A remove takes the mapped item as `input`, or `#<entry name>` for every mapping of an entry                                                                                     |
| `botania:magnet_block`     | Mana magnet block blacklist       | `block`, a block name; `meta`, a whole number                                                                                                                                                                                                                                                                                                                                                         |
| `botania:magnet_item`      | Mana magnet item blacklist        | `item`, one item                                                                                                                                                                                                                                                                                                                                                                                      |
| `botania:mana_alchemy`     | Mana alchemy                      | `output`, one item; `input`, one ingredient; `mana`, a whole number, optional, default 100                                                                                                                                                                                                                                                                                                            |
| `botania:mana_conjuration` | Mana conjuration                  | `output`, one item; `input`, one ingredient; `mana`, a whole number, optional, default 100                                                                                                                                                                                                                                                                                                            |
| `botania:mana_infusion`    | Mana infusion                     | `output`, one item; `input`, one ingredient; `mana`, a whole number, optional, default 100; `catalyst`, a block state, optional, such as `botania:alchemycatalyst`                                                                                                                                                                                                                                    |
| `botania:orechid`          | Orechid                           | `ore`, an ore name; `weight`, a whole number                                                                                                                                                                                                                                                                                                                                                          |
| `botania:orechid_ignem`    | Orechid Ignem                     | `ore`, an ore name; `weight`, a whole number                                                                                                                                                                                                                                                                                                                                                          |
| `botania:pure_daisy`       | Pure Daisy                        | `input`, a block state; `output`, a block state; `time`, optional, a whole number                                                                                                                                                                                                                                                                                                                     |
| `botania:rune_altar`       | Rune altar                        | `output`, one item; `mana`, a whole number; `inputs`, a list of ingredients                                                                                                                                                                                                                                                                                                                           |

A remove by input takes recipes holding every given input; with `exact: true` the recipe's inputs must be exactly the given set.

### Crafting tables

The ArmorPlus benches, the Avaritia Extreme Crafting Table, the Extended Crafting table and the Better With Mods anvil share one recipe format. Each bridge loads only when its mod is installed. A recipe is shaped (`pattern` and `key`) or shapeless (`ingredients`), never both. A `remove` entry takes recipes out by `output` or `input`; `{ "all": true }` is not allowed on these bridges. A reload puts back what was removed and drops what was added.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

Pyrotech's worktable takes the same recipe format in `recipe` and a `name`, with an optional tool: `tool` is an item or `#<ore name>` the player must hold, and `toolDamage` is the damage each craft does to it. The `pyrotech:worktable_blacklist` and `pyrotech:worktable_whitelist` bridges add a vanilla recipe id (`recipe`) to the worktable's lists; a path of `*` takes a whole mod, as in `minecraft:*`. `stages`, optional, is the stage tree a player needs to use that recipe, as in the Pyrotech section below.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Entry key     | Where  | Value                                                   | What it does                                                                                                                                                                                                                                                                                  |
| ------------- | ------ | ------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`       | remove | item or `#<ore name>`                                   | Matches any ingredient                                                                                                                                                                                                                                                                        |
| `output`      | remove | item                                                    | Matches the result                                                                                                                                                                                                                                                                            |
| `output`      | add    | item as `mod:item meta*count`, required                 | The result and its count                                                                                                                                                                                                                                                                      |
| `pattern`     | add    | list of rows                                            | The shaped grid, one string per row, a space for an empty slot; every row the same length and within the table size                                                                                                                                                                           |
| `key`         | add    | object of one character names to items or `#<ore name>` | What each pattern character means; every key must be used. An ore name with no items is refused                                                                                                                                                                                               |
| `ingredients` | add    | list of items or `#<ore name>`                          | The shapeless inputs, at most as many as the table has slots                                                                                                                                                                                                                                  |
| `mirrored`    | add    | `true` or `false`, optional                             | Whether the mirrored pattern also matches; default `false` for the Avaritia Extreme Crafting Table, the Extended Crafting tables, the Better With Mods anvil, the Pyrotech worktable and the Better With Addons infuser, and `true` otherwise. ArmorPlus matches both ways whatever this says |
| `tier`        | add    | whole number from 0 to 4, optional                      | Extended Crafting only: `1` Basic, `2` Advanced, `3` Elite, `4` Ultimate; `0`, the default, fits any table big enough                                                                                                                                                                         |
| `shape`       | remove | `shaped` or `shapeless`, optional                       | Limits the remove to shaped or shapeless recipes; on its own it removes every recipe of that shape. Extended Crafting tables cannot tell the two apart, so there it logs an error and removes nothing                                                                                         |

| Bridge                      | Table                                   | Grid           |
| --------------------------- | --------------------------------------- | -------------- |
| `armorplus:workbench`       | ArmorPlus Workbench                     | 3 x 3          |
| `armorplus:high_tech_bench` | ArmorPlus High-Tech Bench               | 5 x 5          |
| `armorplus:ulti_tech_bench` | ArmorPlus Ulti-Tech Bench               | 7 x 7          |
| `armorplus:champion_bench`  | ArmorPlus Champion Bench                | 9 x 9          |
| `avaritia:extreme_crafting` | Avaritia Extreme Crafting Table         | 9 x 9          |
| `extendedcrafting:table`    | Extended Crafting tables                | 3 x 3 to 9 x 9 |
| `betterwithmods:anvil`      | Better With Mods Soulforged Steel Anvil | 4 x 4          |

Limits: the Better With Mods anvil also crafts every vanilla recipe that fits, and a `remove` only reaches the anvil's own list. Pyrotech's worktable also crafts vanilla recipes unless its blacklist hides them, and a `remove` reaches only its own list. "Blacklist everything" is not offered; list the vanilla recipes or `mod:*` instead.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) takes the table bridge keys above except `tier`, on a 3 x 3 grid. `time` is the crafting time in whole seconds, 1 or more; when it is absent the mod config sets it. A `remove` takes recipes out by `output` or `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) takes `inputCount` items per craft, and `catalyst` sits in the catalyst slot and is optional: it defaults to `extendedcrafting:material 11`, and the mod's `default_catalyst` config is not read. `consumeCatalyst` defaults to false. `powerCost` is the total RF and `powerRate` the RF per tick, the config default when absent. A remove by `input` also drops recipes that use that item as the catalyst.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) takes `input` on the core and `pedestals`, a list of items or `#ore`. `cost` is the total RF and `perTick` the RF per tick, the config default when absent. `cost` is a whole number from 0 up to 9223372036854775807.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Neutronium Compressor) takes `cost`, the item count needed, optional, default 300, and `ingredients`, a list of items or `#ore` of which one is needed. `absolute: true` skips Avaritia's balance factor, and `name` is the recipe name.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` takes `input` and `output` items and an optional `xp` (default 0). A `remove` by `input` or `output` also stops the machine and hides the JEI recipe.

### Pyrotech

The Pyrotech bridges load only when Pyrotech is installed; `pyrotech:stages` also needs Game Stages. Four of them do not add recipes, they change Pyrotech's settings the way CraftTweaker does, and each entry names what it changes with `target`. One machine file may mix targets. A `remove` by `input` reaches only `pyrotech:lists` and `pyrotech:fuel_modifier`, across all their targets; to undo the others delete the entry and reload, and the setting returns to what it was.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Node           | What it does                    |
| -------------- | ------------------------------- |
| `<stage name>` | A player needs that stage.      |
| `and`          | Every node of a non-empty list. |
| `or`           | Any node of a non-empty list.   |
| `not`          | The node must not hold.         |

The `pyrotech:stages` targets, one row per module. A target is named after its Pyrotech config field, lowercased, and `drying_rack_crude` shows as `crude_drying_rack`.

| Module          | Targets                                                                                                                                                                                                                                     |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

For the `pyrotech:lists` targets, `item` is an item, `#<ore name>` or items joined by `|`.

| Target                          | What it does                                         |
| ------------------------------- | ---------------------------------------------------- |
| `campfire_smelting_blacklist`   | Items the campfire may not smelt.                    |
| `campfire_smelting_whitelist`   | Items the campfire may smelt.                        |
| `stone_oven_smelting_blacklist` | Items the stone oven may not smelt.                  |
| `stone_oven_smelting_whitelist` | Items the stone oven may smelt.                      |
| `brick_oven_smelting_blacklist` | Items the brick oven may not smelt.                  |
| `brick_oven_smelting_whitelist` | Items the brick oven may smelt.                      |
| `campfire_fuel_whitelist`       | Items the campfire may burn.                         |
| `campfire_fuel_blacklist`       | Items the campfire may not burn; the blacklist wins. |

`speed` on `pyrotech:biome_speed` is a number, 1.0 normal. An unknown biome logs an error.

`value` on `pyrotech:fuel_modifier` multiplies the burn. Entries are checked in order and the first match counts.

"Blacklist everything" has no bridge.

The Pyrotech machine bridges each name one machine and take that machine's recipe. They load only when Pyrotech is installed, and every entry takes `name`, the registry name of the recipe.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

With `tiers` true and no `blade`, the entry is the tier 0 stone blade recipe, and tiers 1 to 3 (the flint and bone, iron and diamond blades) are added as `<name>_tier_1` to `<name>_tier_3`, each with its own time and output. The brick sawmill takes the same keys and blade default. A stone sawmill recipe with `inherit` also goes into the brick sawmill, and when `tiers` is true only its tier 0 recipe goes.

| Bridge                                                   | Required keys                                                                    | Optional keys, with defaults                                                                                                                 |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (an ingredient, `pyrotech:sawmill_blade_stone:*` by default), `tiers` (true or false), `inherit` (stone sawmill only, true or false) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (a text)                      |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                    |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` false                                                                                                                             |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                       |

`failureItems` is a list of objects, each with `itemStack` and `weight`. The anvil `hits` default of 8 and the compacting bin `toolUses` default of `[4,3,2,1]` are Pyrotech's config defaults, written into the bridge. A changed config is not followed, so set the value in the entry when a pack needs another one.

### Advanced Mortars

The `advancedmortars:mortar` bridge loads only when Advanced Mortars is installed and uses the `advancedmortars_native` adapter.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` lists the mortars that get the recipe: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` or `emerald`. `output` is one item and `duration` a whole number, 1 or more. `secondaryOutput` is an optional second item and `secondaryChance` its chance, from 0 to 1, default 1.0. `inputs` is one to eight items or `#ore` names. A `remove` by `input` or `output` takes the recipe out of every mortar type that has it; `output` also matches the secondary output.

### Advanced Rocketry

The Advanced Rocketry bridges load only when Advanced Rocketry and LibVulpes are installed and use the `advancedrocketry_native` adapter. There is one bridge per machine, named in its `machine` key: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` and `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` is 1 or more and `power` 1 or more, in the mod's own units. `inputs` is a list of items or `#ore` names, `fluidInputs` a list of fluids with an optional amount in millibuckets (1000 when left out). `outputs` is a list whose entries are an item or an object with `item` and `chance` (0 to 1, default 1), and `fluidOutputs` a list of fluids. An entry needs at least one input of either kind and at least one output of either kind. `outputSize` is optional, 0 or more, and caps the output count; 0 or absent sets no cap. A `remove` by `input` or `output` works; `{ "all": true }` does not, since these bridges use an adapter. Each machine checks its own input and output counts, as GroovyScript does: the arc furnace allows 11 hatches and the precision assembler 6, and the plate press takes only blocks as inputs.

### Aether

The Aether bridges load only when the Aether (legacy) is installed. They add to the Aether's own registries, so a `remove` takes an entry out of the registry and a reload puts it back.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Bridge                  | Keys                                       |
| ----------------------- | ------------------------------------------ |
| `aether:enchanter`      | `input`, `output`, `time` (a whole number) |
| `aether:enchanter_fuel` | `fuel`, `time`                             |
| `aether:freezer`        | `input`, `output`, `time`                  |
| `aether:freezer_fuel`   | `fuel`, `time`                             |
| `aether:accessory`      | `item`, `type`                             |

`type` of `aether:accessory` is the name of one of the Aether's accessory types, in any case. The two fuel bridges and the accessory bridge have no output, so a `remove` names `input` (the fuel or the item).

### Alchemistry

The Alchemistry bridges load only when Alchemistry is installed. Five are plain bridges and `alchemistry:electrolyzer` uses the `alchemistry_native` adapter.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Bridge                     | Keys                                                           |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (a fluid), `output`                     |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (a fluid), `output`                                    |
| `alchemistry:liquifier`    | `input`, `output` (a fluid)                                    |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` defaults to false. A dissolver `outputs` is an object written as in the table of kinds above: `groups`, a list of objects with `items` (a list of items) and `probability` (default 1.0), plus `relativeProbability` (default false) and `rolls` (default 1). A dissolver is removed by `input` only.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

For the electrolyzer, `input` is a fluid with an optional amount (1000 when left out) and `electrolyte` an optional item or `#ore` name. `consumption` is a whole number from 0 to 100, default 0. `outputs` is one to four items, and `chances` up to two whole numbers from 0 to 100, for the third and the fourth output in order; a chance left out is 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` loads only when Arcane Archives is installed and uses the `arcanearchives_native` adapter.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

The entry has one key, `recipe`, an object holding `name` (a text), `result` (an item) and `ingredients`, a list of objects that each hold one `stack`: an item or an `#ore` name, with an optional `* amount` such as `"#gemDiamond * 2"`. The bridge's `refresh` removes a recipe by its `name` before RDPL puts the list back on reload. A `name` with no colon takes the `arcanearchives` namespace, and a namespaced one keeps its own; a duplicate name is refused. A `remove` goes by `input`, which matches the ingredient stacks, or by `output`.

### Arcane World

The Arcane World ritual bridges load only when Arcane World is installed. Each adds one ritual type to the ritual registry, so every entry takes `name` (the registry name, `mod:name`), `key` (the translation key) and `ingredients` (a list of items or `#ore` names) plus the keys in the table.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Bridge                             | Extra keys                                    |
| ---------------------------------- | --------------------------------------------- |
| `arcaneworld:ritual_arena`         | `entity`, an entity id                        |
| `arcaneworld:ritual_command`       | `commands`, a list of texts                   |
| `arcaneworld:ritual_create_item`   | `result`, an item                             |
| `arcaneworld:ritual_dragon_breath` | none                                          |
| `arcaneworld:ritual_dungeon`       | none                                          |
| `arcaneworld:ritual_summon`        | `entity`, an entity id                        |
| `arcaneworld:ritual_time`          | `time`, a whole number                        |
| `arcaneworld:ritual_weather`       | `weather`, the name of a weather, in any case |

A `remove` goes by `input`, which matches the ritual's ingredients, and `arcaneworld:ritual_create_item` also takes `output`. `arcaneworld:ritual_command` is add-only. An added ritual is dropped again on reload.

### Atum

The Atum bridges load only when Atum is installed. Each adds to Atum's own recipe lists, so every entry takes a `name`, the registry name of the recipe.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Bridge                    | Keys                                                              |
| ------------------------- | ----------------------------------------------------------------- |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (a number, 0 by default) |
| `atum:kiln_ore`           | `name`, `input` (an ore name), `output`, `experience?`            |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (a whole number)           |
| `atum:quern_ore`          | `name`, `input` (an ore name), `output`, `rotations`              |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                            |
| `atum:spinning_wheel_ore` | `name`, `input` (an ore name), `output`, `rotations`              |

The `_ore` bridges take an ore dictionary name as the `input` text, such as `ingotIron`, and share the list of their plain bridge; both kinds are read and removed by `input` and `output`.

### The Aurorian

The Aurorian bridges load only when The Aurorian is installed.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Bridge                        | Keys                         |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Each of `input1`, `input2` and `input` is one item or `#` ore name and must match at least one item. `output` is one item. All keys are required, and no key is optional on either bridge.

`theaurorian:moonlight_forge` adds one recipe for each pair of stacks matched by `input1` and `input2`. `theaurorian:scrapper` adds one recipe for each stack matched by `input`.

### Better With Addons

The Better With Addons bridges load only when Better With Addons is installed. Two of them also need a Better With Mods module: `betterwithaddons:packing` and `betterwithaddons:spindle` need the Better With Mods CondensedOutputs module, and a bridge whose class is missing is logged and skipped.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Bridge                                 | Keys                                     |
| -------------------------------------- | ---------------------------------------- |
| `betterwithaddons:drying_box`          | `input`, `output`                        |
| `betterwithaddons:soaking_box`         | `input`, `output`                        |
| `betterwithaddons:tatara`              | `input`, `output`                        |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`              |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`              |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                      |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`             |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`          |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`    |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                        |
| `betterwithaddons:lure_tree_blacklist` | `entity` (an entity registry name)       |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?` |

`input` is an item, an `#ore` name or items joined with `|`. `outputs` is a list of items. `spirits`, `sand`, `amount` and `time` are whole numbers, and `consumesSpindle` is true or false. `recipe` of the infuser is a crafting recipe in the shared format of the `crafting` kind. `output` of `betterwithaddons:packing` is a block state, a block name with optional properties as in `minecraft:stone[variant=granite]`, and `jeiOutput` is an item shown in JEI. `betterwithaddons:lure_tree` has no output, so a `remove` names the food as `input`. `betterwithaddons:rotting` takes `match` as the item that rots, `baseName` as a name for the rotting stage and `rotted` as the item it becomes. Left out, `time` is the config default of 72000, which a changed config does not follow, `baseName` is `food`, and `rotted` is `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` adds an entity to the lure tree's blacklist, and a `remove` names the entity as `input` by its class name.

### Better With Mods

The Better With Mods bridges load only when Better With Mods is installed.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Bridge                          | Keys                                                                                                                                                |
| ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `betterwithmods:cauldron`       | `input` (list of counted ingredients), `output` (list of stacks), `heat?` (whole number), `ignoreHeat?` (true or false), `priority?` (whole number) |
| `betterwithmods:crucible`       | `input` (list of counted ingredients), `output` (list of stacks), `heat?` (whole number), `ignoreHeat?` (true or false), `priority?` (whole number) |
| `betterwithmods:heat`           | `input` (block ingredient), `heat` (whole number)                                                                                                   |
| `betterwithmods:hopper`         | `name` (text), `input` (counted ingredient), `output?` (list of stacks), `inWorldItemOutput?` (list of stacks)                                      |
| `betterwithmods:hopper_filters` | `name` (text), `filter` (ingredient), `filtered?` (list of ingredients)                                                                             |
| `betterwithmods:kiln`           | `input` (block ingredient), `output` (list of stacks), `heat?` (whole number), `ignoreHeat?` (true or false)                                        |
| `betterwithmods:mill`           | `input` (list of counted ingredients), `output` (list of stacks), `sound?` (text), `ticks?` (whole number), `priority?` (whole number)              |
| `betterwithmods:saw`            | `input` (block ingredient), `output` (list of stacks)                                                                                               |
| `betterwithmods:turntable`      | `input` (block ingredient), `output?` (list of stacks), `outputBlock?` (block state), `rotations?` (whole number)                                   |

A block ingredient is an object with an `ingredient` key, `{ "ingredient": "#ore" }` or `{ "ingredient": "mod:item meta" }`. The kiln, saw, turntable and heat take it. An ore name in a block ingredient is read into its stacks when the bridge builds.

A counted ingredient is `#ore*N` or `mod:item meta*N`. The count after `*` is 1 when it is left out. The cauldron, crucible, mill and hopper take it.

`heat` defaults to 1, `ignoreHeat` to false and `priority` to 1 on the cauldron and crucible. The kiln's `heat` and `ignoreHeat` default the same way. On the mill, `ticks` and `priority` default to 1, and `sound` is applied only when it is given. The turntable's `outputBlock` defaults to `minecraft:air` and `rotations` to 1. The `output` of the turntable, and the `output` and `inWorldItemOutput` of the hopper, default to an empty list, and so does the `filtered` list of a hopper filter. The `name` of a hopper filter has no default and stays required.

A `remove` entry takes `input`, `output` or `all`, as on the other bridges. The heat and the hopper filter take `input` and `all` only. On the hopper, `input` matches the inputs and `output` matches the insert and in world outputs. On the hopper filter, `input` matches the name, the filter or the filtered items. Removing from the kiln, saw or turntable also clears that machine's recipe cache.

The Better With Mods anvil (`betterwithmods:anvil`) is documented under Crafting tables.

### The Betweenlands

The Betweenlands bridges load only when The Betweenlands is installed. Their ids use the mod id `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Bridge                                  | Keys                                                                                      |
| --------------------------------------- | ----------------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`                    |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                                 |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                         |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                         |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                          |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                         |
| `thebetweenlands:purifier`              | `output`, `input`                                                                         |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                                |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, a list of items                                               |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (a list of items), `meta?` (a whole number, 0 by default) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (an item the pot accepts)                                                         |

All items are written as `stack`; `fluid` is a fluid with an optional amount. `amount`, `fuel`, `life` and `time` are whole numbers. The smoking rack's `time` is optional, 1 by default, and the animator takes one of `result`, `lootTable` or `entity`. The animator is removed by `input` or `result`, or by `output` as `#<lootTable id>` for its loot table or as `#<entity registry id>`, such as `#minecraft:zombie`, for its entity. The compost bridge is removed by `input` only, and the others by `input` or `output`.

The `thebetweenlands:steeping_pot` bridge leaks the items it accepts on reload. `thebetweenlands:steeping_pot_accepted` and `thebetweenlands:steeping_pot_fluid` replace that part: the first adds the accepted items, one `stack` per entry, and the second adds the fluid recipe. A `steeping_pot_accepted` `remove` entry matches on `stack`, and file-level `all` clears every accepted item.

### Quarry Plus

`quarryplus:workbench` loads only when Quarry Plus is installed and uses the `quarryplus_native` adapter.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` is the recipe name; without a `:` it goes in the `rdpl` namespace. `output` is one item and `energy` a number above 0. `inputs` is a list of one or more items or `#ore` names, one slot each. An item carries its count as `minecraft:iron_ingot 0*9`, an ore name as `#ingotIron*9`; a count is 1 when left out. A `remove` by `input` or `output` works.

### Astral Sorcery

The Astral Sorcery bridges load only when Astral Sorcery is installed. Most are plain bridges that declare their keys in the bridge file. The altar, the constellations, the constellation map effect, the perk tree, the four ore chance bridges and the research bridge go through the `astralsorcery_native` adapter, so their bridge files name a `machine` in place of `class`, `add` and `list`. These are the known limits:

- Every Astral change must also be in the pack on the client: the journal, JEI and recipe ids come from the client's own registry, and no packet syncs them.
- Infusion changes reassign the recipe ids saved in placed infusion altars.
- Infusion cannot set "consume multiple".
- Light transmutation's `constellation`, on the block bridge too, accepts only major constellations.
- Altar adds cannot set a crafting time, and altar changes are not passed to JEI.
- Research changes work only on a client; a dedicated server logs one line and skips them.
- `/rdpl reload` on a dedicated server does not reach the clients. After a constellation or perk tree change, restart the server and the clients.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Bridge                                      | Machine                                      | Entry keys                                                                                                                                                                                                                                                                            |
| ------------------------------------------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `astralsorcery:altar`                       | Starlight altar (adapter)                    | `tier`, one of `discovery`, `attunement`, `constellation` or `trait`; `id`; `output`; `rows`; `key`; `outer`, optional; `starlight`, optional, 1 by default and clamped to the tier's maximum; `constellation`, optional; `attunement_slots`, `constellation_slots` and `trait_slots` |
| `astralsorcery:chalice_interaction`         | Chalice liquid interaction                   | `probability`, optional, a whole number, 1 by default; `fluid1` and `fluid2`, fluid names; `action`, an object with `chance1` and `chance2`, both optional, 1.0 by default, and `result`                                                                                              |
| `astralsorcery:fountain`                    | Fountain                                     | `fluid`, a fluid name; `rarity`, a whole number; `guaranteedAmount`, a whole number; `additionalRandomAmount`, a whole number                                                                                                                                                         |
| `astralsorcery:grindstone`                  | Grindstone                                   | `recipe`, an object with `input`, one item, or `inputOre`, an object with `ore`, an ore dictionary name; `output`, one item; `chance`, a whole number; `doubleChance`, a number                                                                                                       |
| `astralsorcery:infusion`                    | Starlight infusion                           | `output`, one item; `input`, one item; `consumptionChance`, optional, a number, 0.05 by default; `chalices`, optional, `true` or `false`, `true` by default                                                                                                                           |
| `astralsorcery:infusion_low`                | Low-consumption infusion                     | `output`, one item; `input`, one item; `consumptionChance`, optional, a number, 0.05 by default; `chalices`, optional, `true` or `false`, `true` by default                                                                                                                           |
| `astralsorcery:light_transmutation`         | Light transmutation                          | `transmutation`, an object with `input`, a block state; `output`, a block state; `cost`, a number; `constellation`, optional, a major constellation name                                                                                                                              |
| `astralsorcery:light_transmutation_block`   | Light transmutation, block input             | `input`, a block; `output`, a block state; `inputDisplay`, a stack; `outputDisplay?`, a stack, `empty` by default; `cost`, a number; `constellation?`, a major constellation name                                                                                                     |
| `astralsorcery:lightwell`                   | Lightwell                                    | `catalyst`, one item; `fluid`, a fluid name; `productionMultiplier` and `shatterMultiplier`, numbers; `color`, an object with `rgb`                                                                                                                                                   |
| `astralsorcery:lightwell_nocolor`           | Lightwell without a color                    | The keys of `astralsorcery:lightwell`, with no `color`                                                                                                                                                                                                                                |
| `astralsorcery:constellation_map_effect`    | Constellation map effect (adapter)           | `constellation`; `enchantments`, a list of `enchantment`, `min`, `max` and optional `ignoreCompatibility`; `potions`, a list of `potion`, `min` and `max`                                                                                                                             |
| `astralsorcery:aevitas_ore_perk`            | Aevitas ore perk (adapter)                   | `ore`; `weight`, a whole number                                                                                                                                                                                                                                                       |
| `astralsorcery:mineralis_ritual`            | Mineralis ritual (adapter)                   | `ore`; `weight`, a whole number                                                                                                                                                                                                                                                       |
| `astralsorcery:treasure_shrine`             | Treasure shrine (adapter)                    | `ore`; `weight`, a whole number                                                                                                                                                                                                                                                       |
| `astralsorcery:perk_void_trash_replacement` | Void trash replacement perk (adapter)        | `ore`; `weight`, a whole number                                                                                                                                                                                                                                                       |
| `astralsorcery:research`                    | Research nodes (adapter)                     | see Astral Sorcery research                                                                                                                                                                                                                                                           |
| `astralsorcery:constellation`               | Constellations and signature items (adapter) | see Astral Sorcery constellations                                                                                                                                                                                                                                                     |
| `astralsorcery:perk_tree`                   | Perk tree (adapter)                          | see Astral Sorcery perk tree                                                                                                                                                                                                                                                          |
| `astralsorcery:stage_level_cap`             | Game stage perk level cap                    | `stage`, a game stage name; `levelCap`, a whole number from 1 to 100                                                                                                                                                                                                                  |
| `astralsorcery:stage_constellation`         | Game stage constellation discovery           | `stage`, a game stage name; `constellation`, the full constellation name, for example `astralsorcery.constellation.discidia`                                                                                                                                                          |

`astralsorcery:light_transmutation_block` is light transmutation for a block input. `inputDisplay` is required, since the mod fails on a block input with an empty display. `astralsorcery:lightwell_nocolor` takes the lightwell's keys without `color` and registers no color, as GroovyScript does. As with `astralsorcery:light_transmutation`, `constellation` accepts only major constellations.

The grindstone takes either `input` or `inputOre` in its `recipe`; with `inputOre` every item in that ore dictionary entry is ground. `astralsorcery:stage_level_cap` and `astralsorcery:stage_constellation` need Astral Sorcery, CraftTweaker and Game Stages together, since the mod only reads them then. A level cap limits a player's perk level while they hold the stage. A constellation with at least one stage listed can be discovered only by a player holding one of its stages, and one with none stays open to everyone.

### Astral Sorcery constellations

`astralsorcery:constellation` adds and removes whole constellations and their signature items, the items that go into the constellation paper and the cape.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

An add entry with `type` makes a constellation. An add entry with `constellation` gives signature items to one that exists.

| Key             | Value                                                                                                                                      |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`          | `major`, `weak` or `minor`                                                                                                                 |
| `name`          | Lower case letters, digits and underscores. The full name becomes `astralsorcery.constellation.<name>`                                     |
| `connections`   | The lines, each `[x1, y1, x2, y2]` with whole numbers from 0 to 29. Each end is a star, and a line joins two different stars               |
| `stars`         | Optional. More stars, each `[x, y]` from 0 to 29                                                                                           |
| `color`         | Optional. A whole number, or text such as `0xE01903` or `#E01903`                                                                          |
| `phases`        | `minor` only, and required there. A list of `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` and `WAXING3_4` |
| `signature`     | A list of items: `modid:item`, `modid:item:meta`, `#oreName` or `~fluid`. Optional on a new constellation                                  |
| `constellation` | The full name of the constellation that gets the signature items                                                                           |

In `remove`, the `input` is a full constellation name, a full name with `.signature` after it, which removes all of its signature items, or an item, which removes the signature items that accept it.

Give a new constellation these lang keys: `astralsorcery.constellation.<name>` for its name and `astralsorcery.constellation.<name>.info` for its theme line. The journal also shows `.effect`, `.enchantments`, `.capeeffect`, `.ritual` and `.trait` after the same name when they exist.

These are the limits:

- A new `weak` or `major` constellation can be discovered and attuned to, but it has no ritual, cape effect or root perk. A ritual pedestal with its crystal does nothing.
- Adding or removing a constellation changes which nights every constellation appears on, in existing worlds too.
- Removing a constellation unattunes the players attuned to it for good. Its collector crystals vanish with no drop, and papers of it turn into another constellation. What players discovered is kept and returns if the constellation is added back.
- Never add a removed name back as the other kind, `minor` in place of `weak` or `major` or the reverse: crystals of it crash the game.
- Never remove every `weak` and `major` constellation: crystal enhancement needs at least one.
- A signature change rewrites the constellation paper and cape recipes and the journal. Other altar recipes keep their items.
- After a reload, a world with `doDaylightCycle` off has no constellation in its sky until the rule is on again.

### Astral Sorcery perk tree

`astralsorcery:perk_tree` removes perks, and its add entries each do one operation, named by `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                      | Keys                                                                                                                                                                                                                                                                  |
| ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                 | `perk`. The perk stays in the tree and its attribute bonuses stop                                                                                                                                                                                                     |
| `modify`                  | `perk`; `multiplier`, from 0.001 to 1000, multiplies what the perk gives                                                                                                                                                                                              |
| `move`                    | `perk`; `x` and `y`, whole numbers from -1000 to 1000, a point no other perk holds                                                                                                                                                                                    |
| `connect` or `disconnect` | `perk` and `to`, the two perks                                                                                                                                                                                                                                        |
| `add`                     | `perk`, the new id with your namespace; `x` and `y`; `connect`, a list of at least one perk; `modifiers`, a list of `type`, an attribute such as `astralsorcery.movespeed`; `mode`, one of `addition`, `added_multiply` or `stacking_multiply`; and `value`, a number |
| `levels`                  | `cap`, the highest perk level, from 1 to 100; `xp`, the experience each level takes, one whole number per level. Either can be left out                                                                                                                               |

In `remove`, write the perk id with a dot in place of the colon, `astralsorcery.mec_inc_ms_2`, since text with a colon is read as an item. An `output` of `base`, `root`, `major`, `key`, `epiphany` or `focus` removes every perk of that kind.

Give a new perk the lang keys `perk.<namespace>.<path>.name` and `perk.<namespace>.<path>.desc`.

These are the limits:

- `disable` does not stop the special effect of a key perk or a root perk. Remove the perk to stop that too.
- A removed perk leaves a player's progress when the server or world next starts, and its point comes back. It is not given back if the perk returns. The free points of a removed epiphany perk are kept.
- Players attuned to a constellation whose root perk is removed have no starting point in the tree.
- A lower level cap takes no perks away, but a player over it cannot spend points until the points are back above zero.
- After a reload, players in the world rejoin to see the change. In single player, rejoin before unlocking another perk. A player who already has a perk made by `add` keeps its old values until the server or world restarts.

### Astral Sorcery research

`astralsorcery:research` removes, adds, moves and links the nodes of the journal. In `remove`, the `input` is the name of a node.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                      | Keys                                                                                                                                                                                                                                                                                    |
| ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `node`, or no `op`        | `name`, new and unique; `tab`, one of `discovery`, `exploration`, `attunement`, `constellation`, `radiance` or `brilliance`; `x` and `z`, whole numbers from -100 to 100, a place no other node holds; `icon`, an item, or `texture`; `pages`; `connections`, optional, a list of nodes |
| `move`                    | `name`, `x` and `z`                                                                                                                                                                                                                                                                     |
| `connect` or `disconnect` | `from` and `to`, the two nodes                                                                                                                                                                                                                                                          |

A `texture` is an object with `location`, one of `items`, `blocks`, `gui`, `misc`, `models`, `effect` or `environment`, and `name`, a file in `assets/astralsorcery/textures/<location>/` without `.png`. `rows` and `columns`, given together, read the file as a sprite sheet.

| Page `type`                                           | Shows                                                                   |
| ----------------------------------------------------- | ----------------------------------------------------------------------- |
| `text`                                                | The text of the lang key in `key`. `<NL>` in the text starts a new line |
| `empty`                                               | Nothing                                                                 |
| `discovery`, `attunement`, `constellation` or `trait` | The altar recipe of that tier that makes `output`, an item              |

The title of a new node is the lang key `research.<NAME>.name`. To replace a node, remove it and add one with the same name in the same file. After a reload, open the tab again to see the change.

### Bewitchment

The Bewitchment bridges load only when Bewitchment is installed. Its oven takes one stack as its input, not an ore name.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Bridge                       | Keys                                                                                                                                                                                                                                           |
| ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` or `item`, `gain?`, `multiplier?`                                                                                                                                                                                              |
| `bewitchment:athame_loot`    | `entity` (an entity predicate), `loot` (a list of stacks)                                                                                                                                                                                      |
| `bewitchment:brew`           | `name`, `input` (an ingredient), `output?` (a stack), `effect` (an object: `potion`, `duration`, `amplifier`), `outputCheck?` (an ingredient, which needs `output`)                                                                            |
| `bewitchment:cauldron`       | `name`, `input` (a list of ingredients), `output` (a list of stacks)                                                                                                                                                                           |
| `bewitchment:curse`          | (remove only)                                                                                                                                                                                                                                  |
| `bewitchment:distillery`     | `name`, `input` (a list of ingredients), `output` (a list of stacks)                                                                                                                                                                           |
| `bewitchment:fortune`        | (remove only)                                                                                                                                                                                                                                  |
| `bewitchment:frostfire`      | `name`, `input` (an ingredient), `output` (a stack)                                                                                                                                                                                            |
| `bewitchment:incense`        | `name`, `input` (a list of ingredients), `effects` (a list of potions), `time` (a whole number above 0)                                                                                                                                        |
| `bewitchment:oven`           | `name`, `input` (a stack), `output` (a stack), `byproduct?` (a stack, `empty` by default), `chance?` (a number), `requiresJar?` (true or false, false by default)                                                                              |
| `bewitchment:pet`            | `entity` (an entity registry name)                                                                                                                                                                                                             |
| `bewitchment:ritual`         | `name`, `input` (a list of ingredients), `sacrifice?` (an entity predicate), `output` (a list of stacks), `remote?` (true or false), `time`, `startingPower`, `runningPower`, `small` (whole numbers above 0), `medium`, `big` (whole numbers) |
| `bewitchment:sigil`          | `name`, `input` (a list of ingredients), `output` (a stack)                                                                                                                                                                                    |
| `bewitchment:spinning_wheel` | `name`, `input` (a list of ingredients), `output` (a list of stacks)                                                                                                                                                                           |

The `altar_upgrade` bridge is an adapter bridge. `type` is `cup`, `pentacle`, `sword` or `wand`, and each entry takes exactly one of `state`, a block state, or `item`, an item or ore name. `gain` is a whole number and `multiplier` any number, decimals and negatives included; both are 0 when left out. A `remove` by `output` names the upgrade type, such as `cup`, and takes out every upgrade of that type. `curse` and `fortune` only remove what the list already holds.

A brew is removed by `input`, which also matches its potion's registry name, such as `minecraft:strength`. An incense is removed by `input` as `#potion:<potion name>`, such as `#potion:minecraft:haste`. A ritual with no output is written with `"output": []`, an empty list.

### Blood Arsenal

The Blood Arsenal bridges load only when Blood Arsenal is installed.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Bridge                            | Keys                                                                                                                                       |
| --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `bloodarsenal:sanguine_blacklist` | `class` (a class name)                                                                                                                     |
| `bloodarsenal:sanguine_infusion`  | `output` (a stack), `cost?` (a whole number, 0 by default), `infuse` (a stack), `inputs` (a list of pairs)                                 |
| `bloodarsenal:sanguine_modifier`  | `cost?` (a whole number, 0 by default), `modifier` (a text), `levelMultiplier?` (a whole number, 0 by default), `inputs` (a list of pairs) |

Each pair in `inputs` is an object with `left`, an ingredient, and `right`, a whole number. `left` may also be an ore name with `#`, items joined by `|` (the first one counts), or `filter:<item, a|b or #ore>`, which takes `right` 0. The `class` of the blacklist is a full class name, looked up by name.

### Blood Magic

The Blood Magic bridges load only when Blood Magic is installed.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Bridge                              | Keys                                                                                                                                                                                                         |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bloodmagic:alchemy_array`          | `input` (an ingredient), `catalyst` (an ingredient), `output` (a stack), `texture?` (a text)                                                                                                                 |
| `bloodmagic:alchemy_array_catalyst` | (remove only)                                                                                                                                                                                                |
| `bloodmagic:alchemy_table`          | `inputs` (a list of ingredients), `output` (a stack), `syphon?`, `ticks`, `minimumTier?` (whole numbers; syphon and minimumTier 0 by default)                                                                |
| `bloodmagic:blood_altar`            | `input` (an ingredient), `output` (a stack), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (whole numbers, 0 by default)                                                                           |
| `bloodmagic:meteor`                 | `catalyst` (a stack), `components` (a list of objects), `explosionStrength?` (a number, 0 by default), `radius` (a whole number), `cost?` (a whole number, set after the meteor is made, 1000000 by default) |
| `bloodmagic:sacrificial`            | `entity` (a text), `value` (a whole number)                                                                                                                                                                  |
| `bloodmagic:tartaric_forge`         | `inputs` (a list of ingredients), `output` (a stack), `minimumSouls?`, `soulDrain?` (numbers, 0 by default)                                                                                                  |
| `bloodmagic:tranquility_block`      | `block` (a block), `tranquility` (an object: `type`, a tranquility type name, and `value`, a number)                                                                                                         |
| `bloodmagic:tranquility`            | `state` (a block state), `type` (a text), `value` (a number)                                                                                                                                                 |

Each entry of `components` in a meteor is an object with `weight`, a whole number, and `oreName`, an ore dictionary name. The meteor's `cost` is not part of its constructor; RDPL sets it on the meteor after it is built. The `sacrificial` key `entity` is the name of the entity without its namespace. A sacrificial remove by input takes the entity as `#minecraft:villager`; a bare name no longer matches. `alchemy_array` removes by input only, `alchemy_array_catalyst` removes by its catalyst, and `tranquility_block` adds the value for every state of the block.

`bloodmagic:alchemy_array_catalyst` has no add entries. A `remove` entry matches the catalyst on `input`. `bloodmagic:tranquility_block` sets the tranquility value of every state of `block`.

### Botania Tweaks

The Botania Tweaks bridges load only when Botania Tweaks is installed. The agglomeration builder and the agglomeration pages go through the `botania_native` adapter, so their bridge files name a `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Bridge                                   | Keys                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `botaniatweaks:agglomeration`            | `inputs` (a list of ingredients), `output` (a stack), `mana?`, `colorStart?`, `colorEnd?` (whole numbers; mana 500000 by default and at least 1, the colors 0), `center`, `edge`, `corner` (block states), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (block states)                                                                                                                                                                                                                                                                                                                                             |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (items or `#ore` names), `output` (an item), `mana?`, `colorStart?`, `colorEnd?` (mana 500000 and at least 1, colors 255 and 65280 by default); the multiblock as `center`, `edge`, `corner`, or `all`, or `checker` (an object with `five` for the center and corners and `four` for the edges), one of the three forms, left out for livingrock in the center, lapis block on the edges and livingrock in the corners; the replacement as `centerReplacement`, `edgeReplacement`, `cornerReplacement` (any left out), or `allReplacement`, or `checkerReplacement`. A block is `<mod>:<block>` with an optional `:<meta>` |
| `botaniatweaks:agglomeration_page`       | `entry`, the Lexicon entry name; `name`; `index?` (default after the last page); and the same recipe keys as `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

The three `Replacement` keys are block states left out by default. A remove by input takes `#center:<block>`, `#edge:<block>` or `#corner:<block>`, each with an optional `:<meta>`. `inputs` takes items or ore names, as the `ingredient` kind does. A remove on `botaniatweaks:agglomeration` also takes `#mana:<amount>` and `#centerReplacement:<block>`, `#edgeReplacement:<block>`, `#cornerReplacement:<block>`, and with `"exact": true` it matches the whole recipe, as CraftTweaker's remove does, which ignores the colors. To consume a block when the recipe finishes (CraftTweaker's `consumeCenter`), give the replacement `minecraft:air`. The `agglomeration_multiblock` and `agglomeration_page` bridges remove by their input and output items; a remove on the page bridge takes `#<entry name>` or the page name, and also drops the item's Lexicon mapping.

### Botanic Additions

The Botanic Additions bridges load only when Botanic Additions is installed.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Bridge                   | Keys                                                                                                 |
| ------------------------ | ---------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (a stack), `mana?` (a whole number above 0, 1 by default), `inputs` (a list of ingredients) |

The `inputs` list takes items or ore names, as the `ingredient` kind does.

### Calculator

The Calculator bridges load only when Calculator is installed. Each machine takes the keys of its own kind, and each bridge names its machine through the adapter.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Bridge                             | Keys                                                                          |
| ---------------------------------- | ----------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 item or ore name), `outputs` (2 items)                            |
| `calculator:analysing_chamber`     | `slot`, `location` (whole numbers), `output` (a stack)                        |
| `calculator:atomic_calculator`     | `inputs` (3 items or ore names), `outputs` (1 item)                           |
| `calculator:calculator`            | `inputs` (2 items or ore names), `outputs` (1 item)                           |
| `calculator:conductor_mast`        | `input` (an item or ore name), `value` (a whole number), `output` (a stack)   |
| `calculator:extraction_chamber`    | `input` (an item or ore name), `output` (a stack), `damaged?` (true or false) |
| `calculator:fabrication_chamber`   | `inputs` (a list of circuit boards), `output` (a stack)                       |
| `calculator:flawless_calculator`   | `inputs` (4 items or ore names), `outputs` (1 item)                           |
| `calculator:glowstone_extractor`   | `input` (an item or ore name), `value` (a whole number)                       |
| `calculator:health_processor`      | `input` (an item or ore name), `value` (a whole number)                       |
| `calculator:precision_chamber`     | `inputs` (1 item or ore name), `outputs` (2 items)                            |
| `calculator:processing_chamber`    | `inputs` (1 item or ore name), `outputs` (1 item)                             |
| `calculator:reassembly_chamber`    | `inputs` (1 item or ore name), `outputs` (1 item)                             |
| `calculator:redstone_extractor`    | `input` (an item or ore name), `value` (a whole number)                       |
| `calculator:restoration_chamber`   | `inputs` (1 item or ore name), `outputs` (1 item)                             |
| `calculator:scientific_calculator` | `inputs` (2 items or ore names), `outputs` (1 item)                           |
| `calculator:starch_extractor`      | `input` (an item or ore name), `value` (a whole number)                       |
| `calculator:stone_separator`       | `inputs` (1 item or ore name), `outputs` (2 items)                            |

The `inputs` and `outputs` lists are written as text: an item name, or an ore name with a `#` in front for an input. An item input can end with SNBT, as in `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` on the extraction chamber is a flag, and the other whole numbers are read as they are written.

### Compact Machines

The Compact Machines bridge loads only when Compact Machines is installed. It adds to the miniaturization recipes.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Bridge                             | Keys                                                                                                                                                                              |
| ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compactmachines3:miniaturization` | `name?`, `input` (an item), `output` (an item), `symmetrical?` (a flag), `ticks?` (a whole number, 100 by default), `shape` (a list of layers), `keys` (an object of key objects) |

Each layer of `shape` is a list of rows of text, and each character of a row is one position. A space or `_` is air. Each letter in `keys` is an object with `state`, a block as `modid:name` or `modid:name:meta`, and the optional `ignoreMeta`, `nbt` (NBT written as text) and `reference` (an item). A recipe with no name gets `rdpl:autogenerated_<n>`, the first free number. The name must be unique among the miniaturization recipes.

### Cyclic

The Cyclic bridges load only when Cyclic is installed.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Bridge              | Keys                                                                                                                      |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (a stack), `output` (a stack), `time?` (a whole number, 10 by default), `water?` (a whole number, 100 by default) |
| `cyclic:hydrator`   | `inputs` (a list of stacks), `output` (a stack), `water?` (a whole number, 25 by default)                                 |
| `cyclic:melter`     | `inputs` (a list of stacks), `fluidName` (a text), `amount` (a whole number)                                              |
| `cyclic:packager`   | `output` (a stack), `inputs` (a list of stacks)                                                                           |
| `cyclic:solidifier` | `inputs` (a list of stacks), `output` (a stack), `fluidName` (a text), `amount` (a whole number)                          |

The `fluidName` key is a fluid name, and `amount` is the fluid in millibuckets. An unknown fluid name skips the entry and logs an error. The `water` and `time` keys are left out by default, so the defaults in the table apply.

### Erebus

The Erebus bridges load only when Erebus is installed. The composter material bridge is an adapter bridge.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Bridge                       | Keys                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `erebus:composter_blacklist` | `item` (a stack)                                                                                                                                                                                                                                                                                                                                                                     |
| `erebus:composter_material`  | `material` (one of `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (a stack)                                                                                                                                                                                                                                                                                                                                                                     |
| `erebus:offering_altar`      | `output` (a stack), `inputs` (a list of ingredients)                                                                                                                                                                                                                                                                                                                                 |
| `erebus:smoothie`            | `output` (a stack), `container` (a stack), `fluids` (a list of fluids), `inputs` (a list of ingredients)                                                                                                                                                                                                                                                                             |

The `material` key of `composter_material` names a vanilla material, one of the names above, which the composter adds to its list. A material the list already holds is not added twice. A smoothie remove by input takes `#container:<item>` to match the container.

### EssentialCraft

The EssentialCraft bridges load only when EssentialCraft is installed. The demon trade, wind rune, magician table and radiating chamber bridges are adapter bridges.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Bridge                              | Keys                                                                                                                                                                                                |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (a stack) or `entity` (a registry name), exactly one of the two                                                                                                                              |
| `essentialcraft:magician_table`     | `inputs` (a list of ingredients), `output` (a stack), `mru` (a whole number)                                                                                                                        |
| `essentialcraft:magmatic_smeltery`  | `ore` (a text), `output` (a text), `color`, `amount?` (whole numbers, amount 1 by default)                                                                                                          |
| `essentialcraft:mithriline_furnace` | `input` (an ingredient), `output` (a stack), `espe` (a number), `count?` (a whole number, 1 by default)                                                                                             |
| `essentialcraft:radiating_chamber`  | `inputs` (a list of ingredients), `output` (a stack), `mru` (a whole number), `upper?`, `lower?` (numbers from 0 to 2, 2.0 and 0.0 by default), `modifier?` (a number, 1.0 or more, 1.0 by default) |
| `essentialcraft:wind_rune`          | `input` (an item or ore name), `output` (a stack), `espe` (a whole number, 1 or more)                                                                                                               |

A demon trade is matched and removed by entity id, such as `minecraft:zombie`. The `input` of a wind rune is an item or an ore name with a `#` in front, and its `espe` is a whole number of 1 or more. The magician table takes 1 to 5 inputs and the radiating chamber 1 or 2; any other count is refused.

### EvilCraft

The EvilCraft bridges load only when EvilCraft is installed. Both bridges are adapter bridges.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Bridge                                | Keys                                                                                                                                                                                           |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `evilcraft:blood_infuser`             | `input` (an item or ore name), `output` (a stack), `fluid` (a fluid name), `amount` (a whole number), `tier?` (a whole number from 0 to 3), `duration?` (a whole number), `xp?` (a number)     |
| `evilcraft:environmental_accumulator` | `input` (an item or ore name), `output` (a stack), `input_weather`, `output_weather` (any, clear, rain or lightning), `duration?`, `cooldown?` (whole numbers), `speed?` (a number, 0 or more) |

The accumulator `duration` and `speed` may be 0. The weather keys are required and take one of `any`, `clear`, `rain` or `lightning`. An unset `duration`, `cooldown` or `speed` takes EvilCraft's config default. On the blood infuser, an unset `tier`, `duration` or `xp` is 0.

### ExtraBotany

The ExtraBotany bridges load only when ExtraBotany is installed.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Bridge                 | Keys                                  |
| ---------------------- | ------------------------------------- |
| `extrabotany:pedestal` | `output` (a stack), `input` (a stack) |

Both keys take one whole stack, with no list and no ore name, and the pedestal bridge is the mod's only one.

### Factory Tech

The Factory Tech bridges load only when Factory Tech is installed. The centrifuge, magnet centrifuge, deep drill, river grate and disassembler bridges are adapter bridges.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Bridge                          | Keys                                                                                                                      |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (a stack or an `#ore` name), `output?` (a stack), `fluidOut?` (a fluid), `fluidA` (a fluid), `fluidB?` (a fluid) |
| `factorytech:centrifuge`        | `input` (a stack or an `#ore` name), `outputs` (a list of stacks), `bad?` (true or false)                                 |
| `factorytech:compressor`        | `input` (a stack or an `#ore` name), `fluidIn?` (a fluid), `output` (a stack)                                             |
| `factorytech:crucible`          | `input` (a stack or an `#ore` name), `output` (a fluid)                                                                   |
| `factorytech:deep_drill`        | `output` (a stack), `weight?` (a number, 0 by default)                                                                    |
| `factorytech:disassembler`      | `entity` (a registry name of a living entity), `outputs` (a list of stacks)                                               |
| `factorytech:electroplater`     | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:grindstone`        | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:hightechfurnace`   | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:magnet_centrifuge` | `input` (a stack or an `#ore` name), `outputs` (a list of stacks), `bad?` (true or false)                                 |
| `factorytech:magnetizer`        | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:metalcutter`       | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:oredrill`          | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:reclaimer`         | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:refrigerator`      | `input` (a fluid), `output` (a stack)                                                                                     |
| `factorytech:river_grate`       | `weight?` (a number, 0 by default), `output` (a stack), `bad?` (true or false)                                            |
| `factorytech:saw`               | `input` (a stack or an `#ore` name), `output` (a stack), `bad?` (true or false)                                           |
| `factorytech:temperer`          | `input` (a stack or an `#ore` name), `output` (a stack), `time?` (a whole number, 5 by default)                           |

A `bad?` flag is false when left out, on every machine that takes one, the centrifuges included. The drill and river grate `weight` values are numbers from 0 up, 0 by default. A disassembler entry is matched and removed by entity id, such as `minecraft:zombie`, and its `entity` must be a living entity.

### FutureMC

The FutureMC bridges load only when FutureMC is installed.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Bridge                   | Keys                                                                     |
| ------------------------ | ------------------------------------------------------------------------ |
| `futuremc:blast_furnace` | `input` (an ingredient), `output` (a stack)                              |
| `futuremc:campfire`      | `input` (an ingredient), `output` (a stack), `duration` (a whole number) |
| `futuremc:composter`     | `input` (an ingredient), `chance` (a whole number from 0 to 100)         |
| `futuremc:smithing`      | `input` (an ingredient), `material` (an ingredient), `output` (a stack)  |
| `futuremc:smoker`        | `input` (an ingredient), `output` (a stack)                              |
| `futuremc:stonecutter`   | `input` (an ingredient), `output` (a stack)                              |

Each `input` and `material` takes an item or an ore name, as the `ingredient` kind does. The `composter` bridge has no output: it adds its `input` to the composter's valid items with a whole number `chance`. The `smithing` bridge takes two ingredients, `input` and `material`.

### HorsePower

The HorsePower bridges load only when HorsePower is installed.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Bridge                             | Keys                                                                                                                                       |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (stacks, none by default), `chance?`, `time` (whole numbers, chance 0 by default), `hand?` (true or false) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (stacks, none by default), `chance?`, `time` (whole numbers, chance 0 by default), `hand?` (true or false) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (stacks, none by default), `chance?`, `time` (whole numbers, chance 0 by default), `hand?` (true or false) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (stacks, none by default), `chance?`, `time` (whole numbers, chance 0 by default), `hand?` (true or false) |
| `horsepower:press`                 | `input` (a stack), `output` (a stack)                                                                                                      |
| `horsepower:press_fluid`           | `input` (a stack), `fluidOutput` (a fluid)                                                                                                 |

The `hand` flag is false by default on the machine bridges and true on the manual ones. The manual chopping block drops `secondary` too. HorsePower bridges are applied again whenever HorsePower reloads its own recipes, so its reload keeps pack changes. Under HorsePower's default config, the manual grindstone and manual chopping block share the main machine's list.

### Ice and Fire

The Ice and Fire bridges load only when Ice and Fire is installed.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Bridge                  | Keys                                |
| ----------------------- | ----------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (stacks) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (stacks) |

Each forge takes the same three stacks, `input`, `blood` and `output`, as its keys show. Each forge keeps its own list, so the fire forge and the ice forge do not share recipes.

### Inspirations

The Inspirations bridges load only when Inspirations is installed.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Bridge                               | Keys                                                           |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (remove only)                                                  |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

The cauldron bridges have no adapter class. Their keys come from the bridge JSON. On the cauldron bridges, `input` is an object with `stacks`, a list of items (required), `needed` (default 1) and `matched` (default 1).

`boiling` is optional and defaults to null, which means either boiling state. `levels` is required and a whole number above 0, up to the cauldron's maximum. `dye` is an enum name, in any case. `inputPotion` and `outputPotion` are potion type registry names. `sound` is a sound event id. `amount` on `cauldron_fill` is a whole number.

On the anvil smashing bridge, `input` and `output` are block states. On the anvil smashing blocks bridge, `input` is a block id and `output` is a block state. Both keys are required. A missing or unknown name is refused.

`inspirations:anvil_breaking` has no add. It is removed by `input`, which matches any block of the material. Removing by one of its blocks removes the whole material.

Remove selectors are `input` and `output`. On the anvil smashing bridges they match the input and output pair. `cauldron_mix` and `cauldron_brewing` have no selector that reaches them.

### Integrated Dynamics

The Integrated Dynamics bridges load only when Integrated Dynamics is installed.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Bridge                                       | Keys                                                                                                 |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

On the squeezers, `input` is an item or an ore name with a leading `#`. On the drying basins, `input` is an item only.

Each drying basin needs `input` or `input_fluid`, and `output` or `output_fluid`. `input_amount` is required with `input_fluid`, and `output_amount` with `output_fluid`. Each amount is a whole number from 1 up.

`outputs` on a squeezer takes up to 3 objects. Each has a required `item` and an optional `chance`, default 1, from 0 to 1. A squeezer needs `outputs`, `fluid`, or both. `fluid` is the output fluid, and `amount` is required with it, as a whole number from 1 up.

`duration` is a whole number from 0 up, default 10, on the mechanical squeezer and both drying basins. The basic squeezer has no `duration` key, and its recipes store a duration of 0.

Each refused entry is logged with its reason and skipped.

Remove selectors are `input` and `output`, and they match items only. A squeezer's output matches its output items. A drying basin's output matches its first output item. Fluid sides are not read, so no remove selector matches a fluid.

### LazyAE2

The LazyAE2 bridges load only when the `threng` mod is installed.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Bridge               | Keys                                 |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

On the aggregator, `inputs` takes one to three entries, each an item or an `#oredict` name, and any other count is refused. On the etcher, `input` is the middle slot. `top` and `bottom` are optional, and an absent slot matches only an empty slot. On the energizer, `energy` is required and takes a whole number from 1 to 2147483647.

An `#` name with no items in the ore dictionary is refused. Remove by `input` or `output` matches the recipe entry. Restore adds the entry back at the end of the recipe list, not at its old place.

### LightningCraft

The LightningCraft bridges load only when LightningCraft is installed.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Bridge                          | Keys                                                   |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

On the crusher, `input` takes an item or `#ore` name, and every stack it matches goes into one recipe.

On the transformation, `inputs` takes one or more entries, each an item or `#ore` name. Each combination of the choices makes one recipe. An empty list is refused.

On the infusion, `center` takes an item or `#ore` name, and each matching stack makes a recipe. Every center stack must have a stack size of 1, or the whole entry is refused. `inputs` is optional and takes up to four entries, each an item or `#ore` name. Each combination makes one recipe, and a fifth entry is refused. Left out, the recipe has no inputs. `le` defaults to 0 and takes a whole number from 0 to 2147483647. `nbt_sensitive` takes true or false. Left out, the recipe is NBT sensitive when the center or any input stack carries NBT data.

Remove by `input` on the crusher and infusion matches the input stacks, and on the infusion that includes the center. On the transformation, remove by `input` matches each stack of the recipe's input list.

### Magneticraft

The Magneticraft bridges load only when Magneticraft is installed.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Bridge                           | Keys                                                                      |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` on the item machines is an item, or an ore name with a leading `#`. An ore name uses only the first item the ore dictionary lists for it, and an ore name with no items is refused. Thermopile has no `input`; it reads `state`.

`duration` and `ticks` are required, above 0 and up to 1.0E9. `minTemperature`, `temperature` and `conductivity` are optional, default 0, and take any value from -1.0E9 to 1.0E9.

`chance` on the grinder is optional, default 0, from 0 to 1. A `chance` on a sieve or sluice box output is optional, default 1.0, above 0 and up to 1.

`mode` on the hydraulic press is optional, default `light`. It takes `light`, `medium` or `heavy`, in any case. Any other text is refused.

`state` on the thermopile is a block as `modid:name` or `modid:name:meta`.

Fluid keys take a registered fluid name, optionally followed by a space and an amount. The amount defaults to 1000. A name with a `modid:` prefix falls back to the name after the colon when the full name is not a fluid.

`outputs` on the sieve takes 1 to 3 entries, each with an `item` and an optional `chance`. On the sluice box it takes one or more entries. A gasification unit needs `output`, `fluidOutput`, or both.

Each refused entry is logged with its reason and skipped. Wildcard metadata is not expanded.

Remove selectors are `input` and `output`, read from the machine's own getters. The hydraulic press also takes `#mode:light`, `#mode:medium` or `#mode:heavy` in `input`. Removing a thermopile entry by its block state text has not been tested.

### Mystical Agriculture

The Mystical Agriculture bridge loads only when Mystical Agriculture is installed.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Bridge                            | Keys              |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` is one item and `input` is one item or `#` ore name. `input` must match at least one item. One recipe is added for each stack it matches, each with an input count of 1. A missing, unreadable or empty `input` is logged and the entry is not added.

### Nature's Aura

The Nature's Aura bridges load only when Nature's Aura is installed.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Bridge                 | Keys                                                                                                                                                    |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `naturesaura:altar`    | `name?` (text), `input` (item or #ore), `output` (item), `catalyst?` (item or #ore), `aura` (whole number, 1 or more), `time` (whole number, 1 or more) |
| `naturesaura:offering` | `name?` (text), `input` (item or #ore), `catalyst` (item or #ore), `output` (item)                                                                      |
| `naturesaura:ritual`   | `name?` (text), `sapling` (item or #ore), `output` (item), `time` (whole number, 1 or more), `input` (list of 1 to 8 items or #ore)                     |
| `naturesaura:spawning` | `name?` (text), `entity` (entity id), `aura` (whole number, 1 or more), `time` (whole number, 1 or more), `input` (list of 1 or more items or #ore)     |

The `name` key is optional text. When it is absent or blank, the adapter writes `rdpl:<machine>_<hex>`, counting down from `ffff`, and uses the first id that is not in the live recipe map. A given name goes to the recipe as written, and the adapter adds no namespace, so write the namespace yourself.

`altar` and `offering` take one ingredient in `input`. `altar` has no catalyst when `catalyst` is absent. `offering` requires `catalyst`. `ritual` takes its sapling in `sapling` and its ingredients in the `input` list, up to 8. `spawning` takes its `input` list with no upper limit, and `entity` must be a registered entity id.

Whole numbers run from 1 to 2147483647 for `aura` and `time`. A value that is not whole, or is outside that range, is refused. Other refusals: a required key that is missing or not text, an empty `input` list, an unknown item or entity, and an ore name with no items. An unknown key is logged as a warning and ignored.

A remove entry selects the recipe by its output or by `#naturesaura:<name>`. The output is the recipe's output, and `spawning` exposes its entity id instead. `altar` and `offering` also expose their catalyst as `#catalyst:<id>` or `#catalyst:<id>:<meta>`, with the meta omitted for a wildcard match. `ritual` exposes its sapling the same way as `#sapling:<id>` or `#sapling:<id>:<meta>`, and its ingredients as an input list. The catalyst and sapling are not item inputs, so only their tokens select them. The tokens come from the stacks the ingredient matches.

Each reload undoes the bridge's changes and applies the pack again.

### PneumaticCraft

The PneumaticCraft bridges load only when PneumaticCraft is installed.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Bridge                                                             | Keys                                                                                                          |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

A fluid key takes a registry name, optionally followed by a space and an amount. Without an amount the fluid is 1000. An unknown name, an amount that is not a whole number, or more than two parts is refused. The `fluid_input` of `liquid_fuel` and `xp_fluid` takes the name only, so an amount there is refused.

On the Amadron bridges, `input` takes one item or `#ore` name, and `fluid_input` takes a fluid. `output` takes one item, and `fluid_output` takes a fluid. If both `input` and `fluid_input` are given, `input` is used. If both `output` and `fluid_output` are given, `fluid_output` is used. Each matching stack of an `#ore` input adds one offer. A periodic offer that is already in the list is not added again. Offers a bridge adds are written to PneumaticCraft's Amadron config files when the server stops, and they can outlive a reload, as with GroovyScript.

On the thermopneumatic bridge, `input` is optional. Without it the recipe has an empty item input. `input` takes one item or an `#ore` name, and each matching stack adds one recipe. `pressure` and `required_temperature` default to 0 and accept negative values.

The pressure chamber `pressure` is required and accepts negative values. The plastic mixer `required_temperature` defaults to 0, takes any whole number, and accepts negative values. Values that are not numbers, or that are NaN or infinite, are refused.

On the plastic mixer, `meta` defaults to 0 and takes a whole number from -1 to 32767. `allow_melting` and `allow_solidifying` default to false, and at least one of them must be true or the entry is refused. `use_dye` defaults to false.

On the explosion bridge, `loss_rate` defaults to 0 and takes a whole number from 0 to 2147483647. The `input` takes one item or `#ore` name, and each matching stack adds one recipe.

On the assembly bridges, each matching stack of an `#ore` input adds one recipe. The program is fixed by the machine, so drill and laser each have their own list. The assembly chain is recalculated after every change.

On the heat frame cooling and pressure chamber bridges, an ingredient is an item, an `#ore` name, or an object with `ore` and `amount`. The `amount` defaults to 1 and takes a whole number of 1 or more. An ore name the ore dictionary does not know is refused. On the pressure chamber, `inputs` needs one or more ingredients, and `outputs` needs one or more items.

On the liquid fuel bridge, `pressure` is required and takes a whole number from 1 to 2147483647. On the xp fluid bridge, `ratio` takes the same range and is required. A fluid already in the table has its value replaced.

On the refinery bridge, `temperature` defaults to 373. `outputs` must hold two to four fluids, and one or five or more fails the add. `input` and each of `outputs` is a fluid name with an optional amount in millibuckets after a space, such as `oil 10`.

Remove selectors are the plain `input` and `output` matches. Restore puts a removed Amadron offer back at its old index.

### Primal Tech

The Primal Tech bridges load only when Primal Tech is installed.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Bridge                    | Keys                                                                                                                           |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `primaltech:clay_kiln`    | `input` (item or #ore), `output` (item), `cookTime?` (whole number, 0 to 1000000)                                              |
| `primaltech:stone_anvil`  | `input` (item or #ore), `output` (item)                                                                                        |
| `primaltech:water_saw`    | `input` (item or #ore), `output` (item), `choppingTime?` (whole number, 0 to 1000000)                                          |
| `primaltech:wooden_basin` | `inputs` (list of 1 to 4 items or #ore), `fluid` (registered fluid name), `amount?` (whole number, 1 or more), `output` (item) |

These bridges take no `name`, and their recipes carry no name.

`cookTime` on `clay_kiln` and `choppingTime` on `water_saw` default to 0 when absent. `stone_anvil` has no time key, so a `cookTime` there is an unknown key, logged and ignored. Each of these three bridges registers one recipe for each stack its input matches, so an ore name registers one recipe for each stack in that ore.

On `wooden_basin`, `amount` defaults to 1 and runs from 1 to 2147483647. Each `inputs` slot holds an item or an ore name. An item slot expands to every stack it matches, and an ore name stays one name per slot. The slots combine as a product, so the bridge registers one recipe for each combination.

Refusals: a required key that is missing or not text, an unknown item, an ore name with no items, a time or amount out of range or not whole, a `fluid` that is missing or not registered, an `inputs` list outside 1 to 4 items, and an unknown output. An unknown key is logged as a warning and ignored.

A remove entry selects by the recipe's input and output. On `wooden_basin` the input stacks and the fluid are also exposed. A removed recipe goes back to its old place in the list when the bridge restores it.

Each reload undoes the bridge's changes and applies the pack again.

### ProdigyTech

The ProdigyTech bridges load only when ProdigyTech is installed.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Bridge                                                           | Keys                                                         |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

The `input`, `pattern` and `reagent` keys take an item as `mod:item`, an `#ore` name, `ore:name`, or a bare ore name. A bare name counts as an ore name only when it has no colon and the ore dictionary has it. Each matching stack of an ore name adds one recipe.

On `explosive`, `dampener` and `primordialis_reactor`, an item `input` must have a stack size of 1. An item text with a count above 1 is refused. An ore name carries no count.

On the simple machines, `time` defaults to the value in the ProdigyTech config for that machine, and takes a whole number of 1 or more. On the heat sawmill and ore refinery, `secondary` is one item and defaults to none, and `chance` defaults to 1 and must be a number from 0 to 1. Those two keys are refused on the other simple machines.

On the atomic reshaper, `outputs` needs one or more items. `weights` is optional and, when given, must hold one whole number of 1 or more for each output. Without `weights` each output weighs 1. `primordium` is required and takes a whole number from 1 to 100 times the atomic reshaper max in the ProdigyTech config. `time` defaults to the config value.

On the explosion furnace, `power` is required and takes a whole number of 1 or more. `craft_per_reagent` defaults to 1 and takes a whole number of 1 or more. The old `craftPerReagent` key is refused. Without `reagent`, each input adds one recipe with no reagent. With `reagent`, each reagent adds its own recipe.

On `explosive` and `dampener`, `power` is required and takes any whole number. Each `input` source is added as an additive.

On the solderer, `pattern` takes an item or ore name, and each matching stack is one pattern. `input` is optional and takes one item or ore name. Each matching stack is one additive. Without `input` the recipe has no additive. `gold` is required and takes a whole number from 1 to the solderer max gold in the ProdigyTech config. `time` defaults to the config value. The solderer and the explosion furnace do not check stack size.

On the solderer, remove selectors on `input` are `#additive:<modid:item>` and `#additive:<modid:item>:<meta>`, which match recipes by their additive stack, and `#no_additive`, which matches recipes without an additive. The pattern and additive stack still match as before.

On the Zorra bridges, `enchantment` is a registry name such as `minecraft:sharpness`, and an unregistered name is refused. `level` is required and takes a whole number from 1 to 32767. Remove by `input` matches the enchantment's registry name.

Beyond plain input and output, the only remove selectors are the solderer tokens above.

### ProjectE

The ProjectE bridges load only when ProjectE is installed.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Bridge                                                                    | Keys                      |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

The mobs bridge adds to the randomizer's mob list and the peacefuls bridge adds to its peaceful list. Each takes one `entity`, an entity id such as `minecraft:zombie`; an unknown id is logged and the entry is skipped.

The world transmutation bridge takes block states for `input`, `output` and `alt`, written as a block name with optional properties in brackets, as in `minecraft:stone[variant=granite]`. `output` is what a plain use makes and `alt`, which may be left out, what a sneaking use makes.

A randomizer entry is removed by its entity registry id, written with a hash in front, such as `"input": "#minecraft:zombie"` on the mobs bridge or `"input": "#minecraft:pig"` on the peacefuls bridge.

### Random Things

The Random Things bridges load only when Random Things is installed.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Bridge                 | Keys                                |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` takes `first` and `second` as items or ore names, and `output` as one item. `cost` is required and a whole number from 1 up. One recipe is added for each pair of stacks matched by `first` and `second`.

`randomthings:imbuing` takes `main` as one item or ore name, `inputs` as a list of exactly 3 distinct items or ore names, and `output` as one item. A list that is not exactly 3 distinct entries is refused. One recipe is added for each combination of the matched stacks of `main` and the three inputs.

### Roots

The Roots bridges load only when Roots is installed.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Bridge                      | Keys                                                                                                                                                                                                                                           |
| --------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `roots:animal_harvest`      | `name?` (text), `entity` (living entity id)                                                                                                                                                                                                    |
| `roots:animal_harvest_fish` | `name?` (text), `output` (item), `weight` (whole number, 1 or more)                                                                                                                                                                            |
| `roots:bark_carving`        | `name?` (text), `input` (block item), `output` (item)                                                                                                                                                                                          |
| `roots:chrysopoeia`         | `name?` (text), `input` (item), `output` (item)                                                                                                                                                                                                |
| `roots:fey_crafter`         | `name?` (text), `output` (item), `xp?` (whole number, 0 or more), `inputs` (exactly 5 items or #ore)                                                                                                                                           |
| `roots:flower_generation`   | `name?` (text), `flower` (block state), `allowedSoils?` (0 to 64 items or #ore)                                                                                                                                                                |
| `roots:life_essence`        | `entity` (living entity id)                                                                                                                                                                                                                    |
| `roots:modifiers`           | `modifier?` (modifier id), `spell?` (spell name), `disable_all?` (true or false); exactly one of the three                                                                                                                                     |
| `roots:mortar`              | `name?` (text), `output` (item), `inputs` (1 to 5 items or #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (decimal, 0 to 1), `generate?` (true or false)                                                                    |
| `roots:moss`                | `input` (block item), `output` (block item)                                                                                                                                                                                                    |
| `roots:pacifist`            | `name?` (text), `entity` (entity id)                                                                                                                                                                                                           |
| `roots:pyre`                | `name?` (text), `output` (item), `xp?` (whole number, 0 or more), `inputs` (exactly 5 items or #ore), `burnTime?` (whole number, 0 or more)                                                                                                    |
| `roots:rituals`             | `ritual?` (ritual name), `recipe?` (exactly 5 items or #ore), `disabled?` (true or false), `properties?` (object), `disable_all?` (true or false); `disable_all` stands alone                                                                  |
| `roots:runic_shear_block`   | `name?` (text), `state` (block state), `replacement` (block state), `output` (item), `display?` (item)                                                                                                                                         |
| `roots:runic_shear_entity`  | `name?` (text), `entity` (living entity id), `output` (item), `cooldown?` (whole number, 0 or more)                                                                                                                                            |
| `roots:spells`              | `spell?` (spell name), `recipe?` (1 to 5 items or #ore), `disabled?` (true or false), `properties?` (object), `sound?` (object), `costs?` (object), `clear_costs?` (true or false), `disable_all?` (true or false); `disable_all` stands alone |
| `roots:summon_creature`     | `name?` (text), `entity` (living entity id), `inputs` (1 to 10 items or #ore)                                                                                                                                                                  |
| `roots:transmutation`       | `name?` (text), `start` (block state), `state?` (block state), `output?` (item); exactly one of `state` and `output`                                                                                                                           |

Each bridge takes `name` as text. A name with no colon goes in the `roots` namespace, so `grit` is `roots:grit`. A name with a colon is used as written. Without `name`, the adapter writes `roots:rdpl_<machine>_<N>`, where N is the first number from 1 whose id is not in the live recipe map. An empty or non-text name is refused. The `modifiers`, `life_essence`, `moss`, `rituals` and `spells` bridges have no `name` key.

Optional keys default as follows. `xp` is 0. `allowedSoils` is an empty list. The mortar colors `red1` through `blue2` are 1.0. `generate` is true. `burnTime` is 200. `cooldown` is 0. In `sound`, `enabled` is true and `volume` is 1.0. The other optional keys have no default: when one is absent, nothing changes.

Ranges: `weight` runs from 1 to 2147483647. `xp`, `burnTime` and `cooldown` run from 0 to 2147483647. Mortar colors run from 0 to 1. `allowedSoils` holds 0 to 64 items. `inputs` holds 1 to 10 on `summon_creature`, 1 to 5 on `mortar`, and exactly 5 on `fey_crafter` and `pyre`. `recipe` holds 1 to 5 on `spells` and exactly 5 on `rituals`. A whole number that is not whole is refused.

With `generate` true and one input, `mortar` registers five recipes, `<name>_1` to `<name>_5`, each holding that many copies of the input and the output count times that number. Any other input count, or `generate` false, registers one recipe under `name`. Removing the base name removes all five. The generated name counts a base as taken when `<name>_1` exists.

An entry is refused, logged and skipped when a required key is missing or of the wrong type, a number is out of range or not whole, an item, block state, entity, modifier, spell or herb is unknown, an entity is not living where the table says living, a list has the wrong count, `disable_all` or `clear_costs` is not true or false, `generate` is not true or false, `sound` is not an object, `costs` is not an object or names an unknown herb, `modifiers` does not have exactly one of its keys, `transmutation` has both or neither of `state` and `output`, or a `runic_shear_block` has no `display` and no item matches its state. Roots refuses a duplicate summon creature name, class or ingredient set as a failed add. An unknown key is logged as a warning and ignored.

A modifier id with no colon is read as `roots:<id>`. A spell name with no colon is read as `roots:spell_<name>`, unless it already starts with `spell_`. `spell` in `modifiers` disables every modifier the spell lists. `disable_all` set to true in `modifiers` disables every registered modifier. In `spells`, `disable_all` set to true disables every spell, and in `rituals` every ritual, which also gets an empty recipe. Set to false, it does nothing. In `spells`, `clear_costs` set to true empties the cost table before `costs` is applied, and `costs` maps a herb name to an amount, with a leading `roots:` removed from the name. `properties` is an object of property name to value; an unknown property or a value that does not fit is logged and skipped. Modifier costs have no JSON form.

A remove entry matches what each bridge exposes. The recipe name is one of them on every bridge except `life_essence`, `moss`, `modifiers`, `spells` and `rituals`. `mortar` also exposes its base name, the name without `_1` to `_5`. `runic_shear_block`, `runic_shear_entity` and `transmutation` remove by name as `#<name>`. Other exposed values are the entity class name and entity id on `animal_harvest` and `pacifist`, the entity id on `life_essence` and `runic_shear_entity`, the ingredient lists on `fey_crafter`, `pyre`, `mortar` and `summon_creature`, the modifier id on `modifiers`, the input and output stacks on `moss`, the soils and flower block name on `flower_generation`, and the display item and matching items on `runic_shear_block`. `spells` and `rituals` expose neither input nor output, so a remove entry cannot select one of them.

Each reload undoes the bridge's changes and applies the pack again. `pacifist` and `summon_creature` rebuild their Roots class maps after each change, `moss` rebuilds its block maps, `runic_shear_entity` clears Roots' generated entity recipes, and `animal_harvest` refreshes Roots' cache.

### Rustic

The Rustic bridges load only when Rustic is installed.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Bridge                     | Keys                                                                                              |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` takes `inputs` as a list of one or more items or ore names, with at most 2 entries when `advanced` is false and at most 3 when it is true. Exactly one of `output` and `effect` is required. An `effect` object holds `id` (a registered potion id), `duration` and `amplifier`, and the result is a Rustic elixir with that effect. A `modifier` needs `advanced` to be true, and a `modifier` or `bottle` that is not an item or ore name is refused. `fluid` defaults to `water`; `amount` defaults to 125 and must be a whole number from 1 up. `time` defaults to 400 and must be a whole number from 1 up. How many of each input the recipe takes comes from that input's count, so `minecraft:gold_ingot 0*2` takes two; an ore name takes one. `advanced` defaults to false.

`rustic:crushing_tub` takes `input` as one item or ore name, and `fluid` is required and has no default. `amount` is required, a whole number from 1 up. `byproduct` is an optional item. One recipe is added for each stack the input matches.

`rustic:evaporating_basin` takes `fluid` (the input fluid, required) and `amount` (required, a whole number from 1 up). `output` is one item. `time` is a whole number from 1 up and defaults to the fluid `amount`.

`rustic:brewing_barrel` is read through the generic class bridge, not an adapter, so its defaults and refusals are not stated here.

### Silent's Gems

The Silent's Gems bridge loads only when Silent's Gems is installed.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Bridge                   | Keys                                   |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` is one item. `cost` is required and a whole number from 1 up. `catalyst` is an optional item. `input` is one item or ore name, and one recipe is added for each stack it matches. A missing, unreadable or empty `input` is logged and the entry is not added.

A recipe with a catalyst also answers to the remove selectors `#catalyst:<id>` and `#catalyst:<id>:<meta>`, where `<id>` is the catalyst item's registry name and `<meta>` its metadata value.

### Tech Reborn

The Tech Reborn bridges load only when Tech Reborn is installed.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Bridge                                                                                                                                                                                                                                                                                     | Keys                                                                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------- |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (whole numbers)                                                     |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                   |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                    |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                       |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                         |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                            |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                            |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (numbers above zero)                                                   |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` and `key`, or `ingredients` (a crafting grid), `output` (a stack), `mirrored?` (true or false) |

The `input` and `output` lists take these counts. For alloy_smelter, assembling_machine, chemical_reactor and solid_canning_machine, `input` takes exactly 2 entries and `output` 1. For centrifuge, `input` takes 1 to 2 entries and `output` 1 to 4. For compressor, extractor, grinder, plate_bending_machine and wire_mill, both take 1 entry (`output` 1). For the old style machines, `input` takes 1 to 2 entries on blast_furnace, distillation_tower, implosion_compressor and industrial_electrolyzer, and 1 entry on industrial_grinder, industrial_sawmill and vacuum_freezer; scrapbox has no `input`. `output` takes 1 to 2 entries on blast_furnace and implosion_compressor, 1 to 4 on distillation_tower, industrial_electrolyzer and industrial_grinder, 1 to 3 on industrial_sawmill, and 1 on vacuum_freezer and scrapbox. A list outside its count is refused.

Items in `input` and `output` are read as item texts. On the first group, an `input` text may also start with `fluid:`, which makes a fluid input; a `#` text is an ore name with an optional `*count`, and a count must be above zero. An ore name with no items is refused. A fluid text is a registered fluid name with an optional `*amount`, and an unknown fluid is refused. When a bare fluid name does not resolve, it is tried again in the `techreborn:` namespace, on every key that takes a fluid text.

`time` and `perTick` on the first group are required whole numbers from 1 up. On the old style machines, `time` defaults to 0 and `perTick` to 0, except blast_furnace, where `perTick` defaults to 128. `neededHeat` defaults to 0. `oreDict` is a boolean and defaults to false. `fluidInput` is required on industrial_grinder and industrial_sawmill; a fluid text with no `*amount` takes 1000.

`fluidOutput` on fluid_replicator is required and takes the same fluid text, with 1000 as the amount when none is given. `matter`, `time` and `perTick` default to 0 and are whole numbers from 0 up.

On fusion_reactor, `input` lists exactly 2 entries (top and bottom), and `output` is one item. `start`, `time` and `perTick` default to 0 and `size` defaults to 0 with a range of 0 to 50. One recipe is added for each pair of matching top and bottom stacks.

The fuel generators take `fluidInput` (required, 1000 as the amount when no `*amount` is given), `energy` and `perTick`. Both numbers are required, may be decimals, and must be above zero. They have no `output` and no item inputs.

A key the adapter does not read is refused.

The rolling machine takes the shared crafting table keys: `pattern` and `key` for a shaped recipe or `ingredients` for a shapeless one, plus `output` and `mirrored`. The recipe is not tiered, and `mirrored` defaults to false. Each recipe is put in as `rdpl:rolling_<n>`, where `n` starts at the number of recipes already in the machine and counts up past any name in use. Remove a rolling recipe by name with a remove input of `#<name>`, for example `#rdpl:rolling_0`. A removed recipe with no remembered name is put back as a new recipe when the bridge is restored.

### Thaumcraft

The Thaumcraft bridges load only when Thaumcraft is installed.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Bridge                          | Keys                                                                                                    |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

Aspect amounts in `aspects`, `crystals` and `formula` are objects of aspect name to whole number. Crystal and infusion amounts are at least 1. On `entity_aspects` and `object_aspects` an amount of 0 removes that aspect.

On the arcane bridges, `vis` is a whole number of zero or more and defaults to 0. `crystals` is optional. `research` defaults to an empty research key. `mirrored` defaults to false on `arcane_shaped`; `arcane_shapeless` has no `mirrored` key.

`replace` is optional on the arcane bridges. A value of `output` removes every recipe of the same bridge type with the same output item, so shaped replaces shaped only, and a value of `name` removes the recipe with the given `name`. Any other value is refused, and `name` as the value needs a `name` on the entry. A given `name` that is already registered is refused. A name without a colon is put in the `rdpl` namespace. Without a name, the recipe is `rdpl:arcane_shaped_<namespace>_<path>` or `rdpl:arcane_shapeless_<namespace>_<path>` of the output item, with `_2`, `_3` and so on added while the name is taken. Removal also matches a recipe's registry name, written as `#<registry name>`.

An item text may carry SNBT after its meta, as `mod:item meta {snbt}`. This works in `key` entries and in `inputs`. An ore name (one starting with `#`) cannot carry SNBT and is refused.

On `aspect`, `tag` is the aspect name, lowercased, and it must not already be registered. `chatColor` is a whole number from 0 to 16777215 (0xFFFFFF) and defaults to 0. `blend` is a whole number of zero or more and defaults to 1. `components` names exactly two aspects or is left out. `image` is a resource path. A new aspect type survives a reload.

On `crucible`, `catalyst` is an item or an ore name. `aspects` is required and must be a non-empty object of aspect amounts. `research` defaults to empty. `name` is optional. Without a name the recipe takes the display name of its output as its key, with no `rdpl` namespace, so two crucible recipes with the same output name overwrite each other. A name already held by a recipe of another kind is refused.

On the dust trigger bridges, `research`, `block` or `ore` and `output` are required. `ore` takes an ore name. Removal reads only the output.

On the loot bag bridges, `item` and `weight` are required. `weight` is an integer. Each bag has its own list, and removal reads only the item.

On `entity_aspects`, `entity` is required and must be a registered entity id. `strip` defaults to false; when it is true, the entity's existing aspects are cleared before `aspects` is applied. `aspects` may be left out only with `strip`, since the file refuses an entry with neither. Giving an entity that has not been scanned an amount of 0 adds a tag with amount 0. Removal accepts the entity name or its registry id.

On `object_aspects`, `object` is an item or an ore name that matches at least one item, and the aspects apply to each matching item. An object that matches no items is refused. `strip` and `aspects` work as on `entity_aspects`.

On `infusion`, `output`, `main` and `inputs` are required. `main` is an item or an ore name, and `inputs` is a non-empty list of items or ore names. `instability` is a whole number that defaults to 0; a negative value is clamped to 0. `aspects` is optional. `research` defaults to empty. A given `name` gets the `rdpl` namespace when it has no colon; without one the recipe is `rdpl:<namespace>_<path>` of the output, with `_2` and so on while the name is taken. A name held by a recipe of another kind is refused. Removal can name the main item or any listed input.

`research_category` takes either a category or a `location`. A category needs `key`, `icon` and `background`, and it may take `researchKey` (default empty), `formula` (aspect amounts), and `background2` as an overlay. A `location` is a resource path that stands alone, with no other key in the entry; it registers a research location and reparses research. A research location survives a reload.

`scannable` takes exactly one of `item`, `block`, `entity`, `material`, `enchantment` or `potion`. `item` is an item stack. `block`, `entity`, `enchantment` and `potion` are registered ids, and `material` is a material name; an unknown material name is refused. `entity` and `material` need a `research` key. `enchantment` and `potion` refuse a `research` key, since their research comes from their names. `item` takes an optional `research`, and so does `block`, where a blank one uses the block's registry name. `inherited` and `nbt` are for `entity` only; `inherited` defaults to false, and `nbt` is an object of tag name to text, `true` or `false`, or a whole number. A `true` or `false` matches a byte tag and a whole number an int tag, so tags of other types never match. Removal matches an item by its stack and an entity by its registry id.

On `smelting_bonus`, `input` is one item or an ore name (starting with `#`) that has items; a list separated by `|` is refused. `output` is an item. `chance` is a number that defaults to 0.33; a negative number becomes 0.33. Removal matches `input` against the input and `output` against the output.

On `warp`, `item` is an item stack and `amount` is a whole number of zero or more; the warp is added to that item and meta. Removal matches the item and its meta.

### Tinkers' Complement

The Tinkers' Complement bridges load only when Tinkers' Complement is installed.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Bridge                          | Keys                                                                                                                                                                         |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` on the melter, high oven and blacklist is an item or an ore name with a leading `#`. An ore name matches every item the ore dictionary lists for it. `input` on the fuel bridge is the same kind of item or ore name.

`amount` on the melter and high oven is a whole number from 1 up and is required. `output` there is a fluid name.

On the heating bridge, `input` and `output` are fluid text, a name with an optional amount. The amount defaults to 1000.

`temperature` is optional, default 0, which is stored as 300. A given value is stored as the value plus 300, so it takes -299 and up. On the melter and high oven, a stored result under 1 is refused.

`time` is optional, a whole number from 1 up. When it is given, `time` decides the temperature, worked out from the output fluid's temperature, and `temperature` is not read. On the mixing bridge the worked out temperature uses the hotter of the input and output fluids. The adapter applies no under-1 check on the heating or mixing bridges.

`time` and `rate` on the fuel bridge are whole numbers from 1 up, each defaulting to 1.

`input_amount` and `output_amount` on the mixing bridge are whole numbers from 1 up and are required. `input` and `output` there are fluid names.

The mixing bridge needs at least one of `oxidizer`, `reducer` or `purifier`. Each takes an item or an ore name. Its `_chance` key is a whole number from 0 to 100, default 0.

Each refused entry is logged with its reason and skipped.

Remove selectors are `input` and `output`. The melter and high oven match their input items and their output fluid name. The heating bridge matches its fluid names. The fuel and blacklist bridges match `input` only. The mixing bridge matches its input fluid, its additive items and its output fluid.

The mixing bridge also takes `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` and `#purifier:<modid:item>[:meta]` in `input`. The `:meta` part is left out for wildcard metadata.

Removing or restoring a mixing recipe this bridge added also takes its additive matches out of, or puts them back into, the global additive pool. A pack remove of a base mixing recipe leaves the pool alone.

### Woot

The Woot bridges load only when Woot is installed.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

A global setting on `woot:mob_config` has no `name` and no `tag`, and the default spawn recipe on `woot:spawning` is marked with `default`:

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Bridge            | Keys                                             |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` defaults to false. `inputs` is a list of one or more items or ore names; the first matching stack of each is used. `base` must have a stack size of 1. Removal matches the base item. Ingredients are not removable by their input.

`name` is an entity registry name and is required on `drops`. `tag` is optional. On `drops`, `chance` and `size` are each a list of exactly four whole numbers of zero or more, and any other shape is refused. Removal matches the mob name.

On `mob_config`, `key` is a Woot config key name in any letter case; it is matched in upper case and must be a known Woot config key, or the entry is refused. `value` is a whole number. With a `name` the entry sets that mob's value, and `name` is then required. With no `name` and no `tag` it sets the global value of the key. An entry's inputs are its full stored key and, when that key has a colon, the key before the last colon and the key after it. Take a global setting out of the pack and reload, and Woot's own value comes back, or the key is dropped if the mod had none. When two entries set one key, the original returns only once both are gone.

`list` on `policy` must be one of `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` or `generate_only_list`; any other name is refused, and the refusal lists the six names. `value` is required. On the two mod blacklists it is a mod id, on `item_blacklist` it is an item, and on the entity lists and `generate_only_list` it is an entity name, with `tag` optional. Removal matches the value, and `output` names the list, so an output limits a removal to one list.

`items` takes up to 6 item or ore names and `fluids` takes up to 6 fluids, and each list is refused above 6. A fluid is written as its name with an optional amount; the amount defaults to 1000 and must be a number. An unknown fluid is refused, and an item text that matches no item is refused. A per mob recipe needs `name`, with `tag` optional. With `default` set to true, `name` and `tag` are refused, and the items and fluids are added to Woot's default spawn recipe. Take that entry out and reload, and the default recipe goes back to what it held before; Woot ships it empty. Removal of a per mob recipe matches the mob name, any item stack of the recipe, or any of its fluids.

## Recipe locks

*crafting, loot and trade*

`<namespace>/recipe_locks/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Keeps crafting recipes closed to a player until they earn an advancement.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Key                         | Required | Value                | Default  | What it does                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------- | -------- | -------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | no       | list of strings      | none     | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                                                               |
| `advancement`               | no       | `namespace:path`     | none     | The advancement a player needs before these recipes craft. A lock needs this or a standing (`team`, or `objective` with `scoreAtLeast`); with both set, a player needs both. A file with neither is skipped and the log says so                                                                                                                                                                                        |
| `names`                     | no       | list                 | none     | Recipe names to hold back. A trailing `*` matches every name starting with that text, such as `thermalfoundation:*`. A lone `*` matches every recipe                                                                                                                                                                                                                                                                   |
| `namespaces`                | no       | list                 | none     | Every recipe of these namespaces.                                                                                                                                                                                                                                                                                                                                                                                      |
| `outputs`                   | no       | list of item names   | none     | Every recipe that crafts one of these items. A name starting with `#` is an ore dictionary name and matches every recipe whose result is in it.                                                                                                                                                                                                                                                                        |
| `inputs`                    | no       | list of item names   | none     | Every recipe with an ingredient that one of these items fits. A name starting with `#` is an ore dictionary name.                                                                                                                                                                                                                                                                                                      |
| `groups`                    | no       | list of text         | none     | Every recipe whose `group` string is one of these.                                                                                                                                                                                                                                                                                                                                                                     |
| `regex`                     | no       | list of text         | none     | A Java regular expression that matches any part of the recipe name (found, not a full match; anchor it with `^` and `$`)                                                                                                                                                                                                                                                                                               |
| `match`                     | no       | `any` or `all`       | `any`    | `any`: a recipe is locked when any listed key hits. `all`: only when every listed key hits; within one key any of its values is enough. Any other value logs one line and selects nothing, so the file is skipped                                                                                                                                                                                                      |
| `types`                     | no       | list                 | none     | On 1.12.2 names recipe types: `minecraft:crafting` (shaped and shapeless), `minecraft:smelting`, a bridge id such as `ie:crusher`, or a glob such as `ie:*`. With `match` set to `any`, it selects whole types; with `all`, it narrows the other keys to the listed types                                                                                                                                              |
| `paths`                     | no       | list                 | none     | Not available on 1.12.2, which reads ingredients from the recipe object. The log says so once per file and the key is ignored                                                                                                                                                                                                                                                                                          |
| `team`, `notTeam`           | no       | text or list         | none     | The scoreboard team a player must be on (one of them, for a list), or must not be on. `anyTeam` (`true`) needs the player on some team, and `tag` needs every scoreboard tag given, as set with `/tag`, so a `RdplApi` stage can open the lock                                                                                                                                                                         |
| `scoreOf`                   | no       | `player` or `team`   | `player` | Whose row `objective` reads: the player's own, or the row of the player's team, which is where scoring files write team totals                                                                                                                                                                                                                                                                                         |
| `anyTeam`, `tag`            | no       | boolean, list        | none     | See the `team` row                                                                                                                                                                                                                                                                                                                                                                                                     |
| `objective`, `scoreAtLeast` | no       | text, int            | none     | The player's score in the objective must be at least this. Both are needed                                                                                                                                                                                                                                                                                                                                             |
| `dietAtLeast`               | no       | int, 1 or more       | none     | The player's remembered meals hold at least this many different foods, or with `dietCount` `lifetime` every food the player has ever eaten. Needs a Food variety file, or it is never met                                                                                                                                                                                                                              |
| `dietCount`                 | no       | `memory`, `lifetime` | `memory` | What `dietAtLeast` counts: the remembered meals, or every different food the player has ever eaten                                                                                                                                                                                                                                                                                                                     |
| `data`                      | no       | object or list       | none     | Synced data checks the player must meet, written as a spawn gate's `data` is. Every check must hold. Any of `data`, `worn` and `gate` also counts as a standing for a lock with no `advancement`                                                                                                                                                                                                                       |
| `worn`                      | no       | item name            | none     | An item the player must wear in an armor slot, or in a Baubles slot when Baubles is installed                                                                                                                                                                                                                                                                                                                          |
| `gate`                      | no       | gate id              | none     | A [gate](06-the-world-2.md#gates) the player must have unlocked. A gate nothing defines never opens                                                                                                                                                                                                                                                                                                                    |
| `message`                   | no       | text or `card:<id>`  | none     | Shown above the hotbar to a player whose craft this lock bars. `card:<id>` shows that card instead. At most once every 2 seconds per player and file. A lock without it bars silently, as before                                                                                                                                                                                                                       |
| `tooltip`                   | no       | text                 | none     | A line added to the tooltip of an item this file selects through `outputs`, while the player's team or a score the client holds fails the lock. Locks that select by `names`, `namespaces`, `regex`, `inputs` or `groups` show no tooltip, since a tooltip knows the item, not the recipe. With `match` set to `all`, a lock that lists `outputs` with another key shows none either, though the craft is still barred |

A player without the advancement sees an empty result slot for a matching recipe, in a crafting table, in the 2x2 inventory grid and when the recipe book fills the grid; a player who has it crafts as usual. Furnaces, anvils and automated crafters are not held back. Several files stack, and a recipe that matches two files needs both advancements. A file that selects no recipe is skipped, and the log says so. A file naming an advancement no pack defines bars everyone, and the log says so at server start and after a refield. JEI hides the crafting recipes a lock bars from the player who cannot craft them, and shows them again when the lock opens; the server tells a modded client which recipes are barred, and a vanilla client is told nothing. A file with `message` also tells the player why.

## Craft rules

*crafting, loot and trade*

`<namespace>/craft_rules/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Changes what the named crafting recipes make, leave in the grid and who may craft them, per player.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

A rule can run a script on its own, and `when` can hold one too. Here the `when` script gets a `rank` argument, and the result script includes a shared file first:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Key               | Required | Value                                 | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | -------- | ------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no       | list of strings                       | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `recipes`         | yes      | object                                | none    | The crafting recipes the rule covers, with the same keys and `match` as [Recipe removals](#recipe-removals). A file that selects no recipes is skipped and the log says so                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `when`            | no       | object                                | none    | What the crafter must meet, every key listed: the same player conditions as [Recipe locks](#recipe-locks) (`tag`, `objective` with `scoreAtLeast`, `gate` and the rest), plus `advancement` and `dimensions` (a name such as `minecraft:the_nether`, or a list, any one counts)                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `includeScripted` | no       | boolean                               | `false` | `true`: this file also reaches recipes that scripts add late. `false`: it leaves them alone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `result`          | no       | object                                | none    | Changes to the result: `count` (1 or more, never above the stack limit), `copy` (a list of `damage`, `enchantments`, `name`, `nbt`) with `from` (the ingredient they come from: `armor`, `tool`, `weapon`, `book`, an item or a `#` ore dictionary name, as for transfer), and `set` (NBT in text form merged into the result)                                                                                                                                                                                                                                                                                                                                                                          |
| `remainders`      | no       | object                                | none    | What an ingredient leaves in the grid. Either an object, each key an item name or `#` ore dictionary name and each value the item left behind, or a list of entries with an `ingredient`, a `returns` item and optional `slot`, `mode`, `amount`, `damage` and `nbt`, as the table after the rules describes. `slot` is the 0-based grid index, row by row, the crafting inventory's own slot index: 0 to 8 in a crafting table and 0 to 3 in the 2x2 inventory grid, so slot 5 does not exist there. The entry then applies to that slot only. Without `slot` it applies to every slot. A slot outside the grid being crafted in logs one line naming the rule and the slot, and that entry is ignored |
| `ingredients`     | no       | list of objects                       | none    | What the grid must hold for the recipe to match. Each entry needs at least one matching stack and all must hold. Otherwise the recipe does not match for anyone, automation included, and no `deny` text shows. The entry keys are in the table after the rules                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hideInViewer`    | no       | boolean                               | `false` | `true`: the recipes this file covers are hidden in JEI and HEI from a player whose `when` fails, and come back once it is met. `false`: they stay listed. A `script` in `when` cannot be judged before a craft, so it hides nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hide`            | no       | boolean                               | `false` | `true`: the same, and the items those recipes make are hidden too, in JEI, HEI and the creative tabs. `false`: the items stay listed                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tooltip`         | no       | text                                  | none    | A line added to the tooltip of an item this file selects through `outputs`, while the player is outside `dimensions` or fails the team or a score the client holds. The other `when` keys show no line                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `deny`            | no       | text                                  | none    | Shown above the hotbar to a player whose `when` fails, at most once every 2 seconds per player and file. `card:<id>` shows that card instead                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `script`          | no       | text                                  | none    | Inline script text in place of `scriptFile`, never both. It runs and returns the same way as `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `args`            | no       | object                                | none    | The values the script reads as `args`. A value that is not an object is logged and ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `include`         | no       | `scripts/<name>.js` or a list of them | none    | Script files that run first, in the same scope as the script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scriptFile`      | no       | `scripts/<name>.js`                   | none    | A script run for a player who meets `when`. It sees `rdpl`, `player`, `result` (a copy of the result stack) and `inputs` (the grid stacks, an array of copies). Returning an item stack makes it the result, returning `"cancel"` leaves the result slot empty, and anything else keeps the result and logs an error                                                                                                                                                                                                                                                                                                                                                                                    |

A rule may hold a script alone beside `recipes`, with no other key. A `when` takes the same script keys, and a craft rule script that returns `"cancel"` refuses the craft. The whole script contract is in [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

A player who fails `when` sees an empty result slot for a matching recipe, in a crafting table and in the 2x2 inventory grid, and `deny` shows; a player who meets it crafts as usual. The recipe is wrapped, so a normal click and a shift click give the same result, and a vanilla client sees it from the slot update. A recipe no rule selects is left alone. When several rules select a recipe they apply in file order, and the first whose `when` fails ends the check. Crafting through another mod's own grid, JEI and automation get the changed result and remainders but no `when`, `deny` or script. A modded crafting table that does not use the vanilla grid update also skips `when`, `deny` and the script, so it crafts the recipe for anyone. The rules are read while the game builds its recipes at startup. An edited rule applies on `/rdplserver reload` to recipes that had a rule when the game loaded. A recipe that had none needs the config option `reload.recipes` or a restart, and `config` `recipes.swaps` set to `false` turns the folder off. The log sums it up: `Gave N crafting recipe(s) a craft rule`.

Each `remainders` list entry takes these keys.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Key          | Required        | Value                                           | Default | What it does                                                                                                                                                                                                                                                          |
| ------------ | --------------- | ----------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | yes             | item name or `#` ore dictionary name            | none    | The ingredient the entry applies to                                                                                                                                                                                                                                   |
| `returns`    | in `fixed` mode | item name, `self` or `none`                     | none    | What is left in the grid: an item, `self` to reuse the ingredient, or `none` for nothing                                                                                                                                                                              |
| `slot`       | no              | int, 0 or more                                  | none    | The grid slot, as in the `remainders` row of the rules table. Without it, every slot                                                                                                                                                                                  |
| `mode`       | no              | `fixed`, `reuse`, `damage`, `none` or `destroy` | `fixed` | `fixed` leaves `returns` as it is. `reuse` leaves the ingredient back. `damage` leaves it back with `damage` taken off its durability, and the item breaks past its last use. `none` and `destroy` leave nothing. An unknown mode logs an error and counts as `fixed` |
| `amount`     | no              | int, 1 or more                                  | `1`     | How many are left                                                                                                                                                                                                                                                     |
| `damage`     | no              | int, 0 or more                                  | `1`     | How much durability each craft takes, for `damage` mode                                                                                                                                                                                                               |
| `nbt`        | no              | SNBT text                                       | none    | Merged onto what is left                                                                                                                                                                                                                                              |

Each `ingredients` entry takes these keys.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Key          | Required | Value                                     | Default  | What it does                                                             |
| ------------ | -------- | ----------------------------------------- | -------- | ------------------------------------------------------------------------ |
| `ingredient` | yes      | item name, `#` ore dictionary name or `*` | none     | The item the grid slot must hold, `*` for any item                       |
| `slot`       | no       | int, 0 or more                            | none     | The grid slot, as in `remainders`                                        |
| `damaged`    | no       | boolean                                   | `false`  | `true`: only a damaged item counts                                       |
| `anyDamage`  | no       | boolean                                   | `false`  | `true`: the damage of the item does not matter                           |
| `tag`        | no       | SNBT text                                 | none     | NBT the item must hold                                                   |
| `contains`   | no       | fluid name                                | none     | A fluid the item must hold                                               |
| `count`      | no       | int, 0 or more                            | `0`      | The smallest stack size that counts                                      |
| `consume`    | no       | int, 1 or more                            | `1`      | How many are used up by the craft                                        |
| `nbtMatch`   | no       | `subset` or `exact`                       | `subset` | How `tag` is compared with the item's NBT, as a subset or an exact match |

## Generators

*crafting, loot and trade*

`<namespace>/for_each/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A generator writes pack files from a template, once for every item, block, entity, value or recipe it matches, so a family of ingots needs one file instead of a dozen. The first example makes a dust item, its recipe and its model for two ingots. The second makes a recipe from every recipe the selector finds.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

A generator can build its files with a script instead of a template. The script runs once per match and reads it as `match`, with the keys the placeholders use, so `{ingot.name}` is `match.name`. It returns the paths and their JSON, and `args` and `include` work as they do in any definition. A script-only generator writes asset folders only, and `files` may be left out:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Key                                      | Required          | Value                                 | Default | What it does                                                                                                                                                    |
| ---------------------------------------- | ----------------- | ------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | no                | list of strings                       | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                        |
| `for_each`                               | yes               | object                                | none    | What to loop over, with exactly one of `items`, `blocks`, `entities`, `values` or `recipes`, and `as`, the placeholder prefix                                   |
| `for_each.items`, `.blocks`, `.entities` | no                | list of text                          | none    | The ids to match. Each entry is an id, an `id@meta` form, a regular expression, `namespace:*` or `#oreName` for an ore dictionary name                          |
| `for_each.values`                        | no                | list of objects                       | none    | One match per object. `{as.<key>}` reads that key of the object, with dots for nested keys                                                                      |
| `for_each.recipes`                       | no                | recipe selector                       | none    | Selects recipes with the same keys as [recipe removals](#recipe-removals) and [recipe locks](#recipe-locks). A selector never selects a recipe a generator made |
| `for_each.as`                            | yes               | text                                  | none    | The prefix of the placeholders, `ingot` in `{ingot.id}`                                                                                                         |
| `files`                                  | no, with a script | object                                | none    | Each key is a full pack path, `assets/<namespace>/<folder>/<name>.json`, and each value is the JSON template written there                                      |
| `script`                                 | no                | text                                  | none    | Inline script text in place of `scriptFile`, never both. It returns an object of output path to JSON, as in the example above                                   |
| `args`                                   | no                | object                                | none    | The values the script reads as `args`. A value that is not an object is logged and ignored                                                                      |
| `include`                                | no                | `scripts/<name>.js` or a list of them | none    | Script files that run first, in the same scope as the script                                                                                                    |
| `scriptFile`                             | no                | path                                  | none    | A script file, run the same way as `script`, in place of it, never both. It returns an object of output path to JSON, as in the example above                   |

Placeholders are filled in every string value and every object key, so they work in file paths and in names inside a template.

| Placeholder                                                    | Available for           | What it holds                                                                                                                |
| -------------------------------------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | items, blocks, entities | The full id, `minecraft:iron_ingot`                                                                                          |
| `{as.namespace}`, `{as.path}`                                  | items, blocks, entities | The two halves of the id                                                                                                     |
| `{as.name}`                                                    | items, blocks, entities | The name part of the id                                                                                                      |
| `{as.meta}`                                                    | items, blocks           | The meta of an `id@meta` entry                                                                                               |
| `{as.<key>}`                                                   | values                  | That key of the object, with dots for nested keys                                                                            |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recipes                 | The recipe's name, id, the two halves of the id, and its group. Here `r` stands for your `as`                                |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | recipes                 | The recipe's result                                                                                                          |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recipes                 | The first ingredient, and ingredient number `N`. An ingredient prints as `ns:item@meta`, or `#oreName` for an ore ingredient |

An unknown placeholder skips that match with an error in the log that names it; the other matches are still written. A recipe whose ingredient is a set of unrelated items leaves that field out, so a template that uses it skips that recipe.

Generators run in four passes, in this order:

| Pass     | What it runs                                                                                                                              |
| -------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Generators that match by id, regular expression or `values`. This is the only pass that may write `items/` or `blocks/` files             |
| tags     | Generators with any `#` selector. They see the ore dictionary as it stands at the recipe event, with the pack's `oredict/` files included |
| recipes  | Generators with `for_each.recipes`                                                                                                        |
| assets   | Generators whose files are all models, textures, blockstates, lang or sounds. They run on the client only                                 |

A tags or recipes generator that writes `items/` or `blocks/` is rejected whole. On 1.12.2, a regular expression or `namespace:*` in a generator that makes items or blocks sees only vanilla ids, because item definitions load before other mods register theirs, so name another mod's ids in a list. An asset-only generator sees every mod's ids.

Recipe files on 1.12.2 may be crafting only (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` or `forge:ore_shapeless`) or a `furnace/` file. Any other type is logged as needing a bridge and skipped.

Generated files act as ordinary pack files for removals, swaps, locks and the rest. A file the pack ships by hand under the same path wins, and the log says so. `/rdplserver dump generated` writes every generated file to `rdpl_generated/` in the server folder, which is the quickest way to check a template.

A script path that the pass cannot write, because it is not under `assets/<namespace>/<folder>/<name>.json` or its folder is not read in that pass, is logged and only that path is skipped; the other paths are still written.

`/rdplserver reload` runs the generators again, right after the pack scan. A change to the output in `items/`, `blocks/`, `recipes/`, `furnace/` or `oredict/` needs a restart, and the log line `Generators reload: <n> file(s) differ from startup, restart needed` says how many files. Other data and the assets reload live. Two lines in `logs/rdpl.log` show what ran: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`, and `Generators <file id>: for_each.recipes matched <n>`.

## Tooltips

*items, blocks and enchantments*

`<namespace>/tooltips/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each line is a lang key when the loaded language files have that key, and plain text otherwise. Item lines are added last, in gray; an enchantment's lines sit right under its name, on an enchanted book or an enchanted item alike. `content.tooltips` in the config turns the folder off.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Key            | Required | Value           | Default | What it does                            |
| -------------- | -------- | --------------- | ------- | --------------------------------------- |
| `items`        | no       | list of objects | none    | Lines added to items and blocks         |
| `enchantments` | no       | list of objects | none    | Lines added under an enchantment's name |

An entry in `items` or `enchantments` takes these keys.

| Key           | Required                     | Value            | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | ---------------------------- | ---------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | yes, unless `food` is `true` | item name        | none    | The item, or the item of a block. `:meta` after the name picks one variant, `:*` picks all of them, `#name` matches every item of that ore dictionary name and `*` matches every item. Only an entry in `items` takes it, and a more exact entry never hides a general one: every matching entry adds its lines                                                                                                                                                                                                                                                                                                                                                                                           |
| `food`        | no                           | boolean          | `false` | `true`: the entry matches every food item, and `item` may then be left out. `false`: `item` alone picks the items                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `potion`      | no                           | potion type name | none    | An `items` entry only: the lines show only on a stack of this potion type, such as `minecraft:strong_healing` or `minecraft:water`, so one potion bottle, splash or lingering item can carry lines per type. Left out, the entry matches whatever its `item` matches. A name that is not a potion type skips the entry and logs it                                                                                                                                                                                                                                                                                                                                                                        |
| `enchantment` | yes                          | enchantment name | none    | The enchantment that gets the lines                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `lines`       | yes                          | list of text     | none    | Lang keys or plain text, shown in order. An `items` entry with `clear` or `regex` may leave it out                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `shift`       | no                           | boolean          | `false` | `true`: the lines show only while the player holds Shift, so an item can carry a short hint and the rest on demand. `false`: they always show                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `position`    | no                           | int, 0 or more   | none    | Where the lines go. `0` puts them directly under the item's name, or directly under the enchantment's name for an enchantment entry; `1` puts them one line further down. A number past the end of the tooltip adds them at the end. Left out, item lines go last and enchantment lines go right after the name. A negative number is logged and the entry skipped                                                                                                                                                                                                                                                                                                                                        |
| `replace`     | no                           | boolean          | `false` | `true`: the first of the entry's lines takes the place of the line that is already at `position`, and any further lines are added after it. `false`: the lines are added without removing anything. Needs `position`: without it the log says so and the lines are added at the end. Nothing is replaced when `position` is past the end of the tooltip                                                                                                                                                                                                                                                                                                                                                   |
| `when`        | no                           | object           | none    | Shows the lines only while the checks hold. `tag`: stage tags, as in [Recipe locks](#recipe-locks). `data`: one check or a list, as in [Synced data](05-creatures-and-hazards-1.md#synced-data). `worn`: an item the looking player wears in an armor slot or, with Baubles, a bauble slot. `holds`: an item in either hand, and an item name alone also works. `advancement`: an advancement id the player has completed. Also `biomes`, `dimension`, the clock keys, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` and `dietAtLeast`. Every key given must hold, and a `worn` or `holds` item takes `:meta` and `:*` like `item`. Any other key is logged and the entry is skipped |
| `clear`       | no                           | boolean          | `false` | An `items` entry only. `true`: every line of the tooltip but the item's name is dropped first, then the entry's lines are added as usual                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `regex`       | no                           | text             | none    | An `items` entry only. A regular expression (Java syntax). Every line it finds a match in is dropped, never the item's name. With `replace` set to `true` the entry's lines take the place of the first matching line instead, and nothing is added when no line matches. `position` is not needed with `regex`. An invalid pattern is logged with the file, the item and the pattern, and the key is ignored                                                                                                                                                                                                                                                                                             |

**Conditions the client cannot test.** A `when` that holds `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` with `scoreAtLeast`, `luckAtLeast` or `luckAtMost` is not testable on the client, so that entry is skipped with an error.

**Clearing and matching.** `lines` may be left out of an `items` entry that has `clear` or `regex`. Existing lines are matched with their formatting codes stripped, so `regex` sees `Attack Damage`, never `§9+7 Attack Damage`, and the pattern may match anywhere in the line. An entry with `clear` or `regex` runs after every other handler on the client has run at normal priority or higher, so it also removes lines other mods add that way, and the pack's own lines: weight, diet, lock, affix and socket lines, and the lines of other entries for the same item. The entry's own lines are added after the drop. Other entries keep their place as before. A mod that adds its lines at the lowest priority may run after this, and its lines stay. `clear` and `regex` work only on a client that has the pack, and not with `vanillaClients` on.

**Values from the item.** A line can show a value stored in the item being looked at. `{nbt:path}` is replaced by the value found at that path in the item's own tag, and `{item:path}` does the same on 1.12.2. The path is written as names separated by dots, and a part that is a whole number picks that place of a list, counting from 0. This works in lang keys and in plain text alike.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

A number shows as a whole number when it has no fraction, and a text value shows without its color codes. Something that is not there, a place past the end of a list, or a part that holds more values instead of one number or text shows nothing. A `{nbt:}` with no path, and an opening `{nbt:` that is never closed with `}`, stay in the line as written, and the empty one is logged.

A line can show a synced value with `{data:name|fallback}`. The client reads synced values the server sent it, so a client without the mod, or a server with `vanillaClients` on, never shows an entry with `when`, and shows the fallback in a line. The `worn`, `holds` and `advancement` checks read what the player's own client knows, so they need the pack on the client too, and an `advancement` shows once the server has told the client the advancement is done.

## Language gates

*lang entries that depend on a condition*

`<namespace>/langgates/<name>/gate.json`

A language gate is a set of lang entries that a pack loads only while its `requires` hold, so a pack can ship alternative names behind a pack option, an installed mod or a file. The entries go in `<namespace>/langgates/<name>/<lang>.lang`, written exactly like the files in `lang/` but holding only the entries that change, and `gate.json` in the same folder says when they apply. The folder name is yours to choose.

Say a pack has an option `stupidNames` and wants `Block A` to read `Stupid Block!` while it is `true`:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

and `en_us.lang` in that folder holds the changed entry:

    tile.mypack:block_a.name=Stupid Block!

| Key        | Required | Value        | Default        | What it does                                                                                                                          |
| ---------- | -------- | ------------ | -------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no       | list of text | always applies | Every entry must hold for the gate to apply. The same entries as in any definition: a mod id or pack namespace, `config:` and `file:` |

- The file name is the language code, so `de_de.lang` only changes German. A folder with lang files and no `gate.json` is ignored, with a warning. A `gate.json` key other than `requires` is logged as a warning, and the log lists the gates that hold at start.
- While the gate holds, its entries are laid over the `lang/<lang>.lang` of the same namespace, and a gate entry beats the same key there. A gate for a language the pack has no file for adds that language's entries while it holds. While it does not hold, the base file is read as it is.
- Every entry in one gate's `requires` must hold. For either-or, write two folders.
- Gates apply in the order of the packs, then by folder name, and the later one wins a key. A gate changes the base file whichever pack holds it, but a lang file in an overriding pack still beats a gate in a normal pack, see [Resource packs: who wins](01-getting-started.md#resource-packs-who-wins).
- Keys of vanilla or another mod go in a gate under that namespace, for example `minecraft/langgates/<name>/en_us.lang`. It lies above the mod's own file, so it changes the mod's names too.
- A mod id in `requires` is a hard dependency here as everywhere else. For text that should appear only when something is installed, use a `file:` entry or a pack namespace instead.
- Language files are read when resources load, so a gate that depends on a mod or a file is decided then, and F3+T reads it again. For a `config:` option, pressing Done on the pack options screen reloads the language files at once, with no restart note.
- Lang is read on the client only, so a dedicated server ignores the folder. A `<lang>.json` in a pack written for 1.20.1, 1.21.1 or 26.x is carried back to `.lang` like the files in `lang/`; a pack written for 1.12.2 uses `.lang` only.

## Potions, potion types and brewing

*crafting, loot and trade*

`<namespace>/potions/*.json`

The file's path is the effect's registry name, so `mypack/potions/ruby_sight.json` registers `mypack:ruby_sight`, which a potion type then names.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Key             | Required | Value                   | Default                                                | What it does                                                                                     |
| --------------- | -------- | ----------------------- | ------------------------------------------------------ | ------------------------------------------------------------------------------------------------ |
| `name`          | no       | translation key         | `effect.<namespace>.<name>`                            | What the player sees                                                                             |
| `color`         | no       | hex color               | `FFFFFF`                                               | Particle color                                                                                   |
| `badEffect`     | no       | boolean                 | `false`                                                | `true`: counts as harmful, so a fermented spider eye inverts it. `false`: it does not            |
| `beneficial`    | no       | boolean                 | `false`                                                | `true`: shown as a good effect. `false`: it is not                                               |
| `instant`       | no       | boolean                 | `false`                                                | `true`: applies once instead of over time. `false`: it applies over time                         |
| `effectiveness` | no       | float                   | `0.5`                                                  | Accepted and stored, but it does nothing: vanilla never reads it                                 |
| `icon`          | no       | object with `x` and `y` | `0`, `0`                                               | Where the icon sits in the sheet                                                                 |
| `iconTexture`   | no       | texture path            | the RDPL icon, or the vanilla sheet when `icon` is set | Your own 18 by 18 icon                                                                           |
| `attributes`    | no       | list of objects         | none                                                   | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                         |
| `tickDamage`    | no       | object                  | none                                                   | Hurts the entity at a fixed rate while the effect lasts. See [Potion behavior](#potion-behavior) |
| `breakSpeed`    | no       | float, 0 to 16          | `1.0`                                                  | Mining speed multiplier per level                                                                |
| `jump`          | no       | float, 0 to 16          | `1.0`                                                  | Jump strength multiplier per level                                                               |
| `blocksSprint`  | no       | boolean                 | `false`                                                | `true`: a player with the effect cannot sprint                                                   |
| `noAI`          | no       | boolean                 | `false`                                                | `true`: a mob with the effect has its AI off until the effect ends                               |

### Potion behavior

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

These keys give a pack effect behavior of its own; an effect without them works as before.

`tickDamage` hurts the entity every `every` ticks, counted on the time the effect has left, as Poison and Wither do. Each hit is `amount` plus `perAmplifier` for every level above the first, multiplied by `fireImmuneMultiplier` on an entity that fire cannot hurt (blazes, magma cubes, zombie pigmen). With `halvesPerAmplifier`, each level above the first halves `every`, as Poison speeds up. A creature that was just hurt ignores smaller hits for half a second, so an `every` under 10 loses hits unless `ignoresHurtTime` is `true`. Unlike Poison, this damage can kill. A fire damage type (`lava`, `in_fire`, `on_fire`, `hot_floor`) never hurts an entity fire cannot hurt, so `fireImmuneMultiplier` needs another type.

`breakSpeed` and `jump` multiply once per level: `0.8` at level II is 0.8 × 0.8 = 0.64. `jump` scales the whole jump, Jump Boost included, for players and mobs. Several such effects multiply together. `blocksSprint` stops a player's sprint every tick, as a heavy load with `sprint` off does.

`noAI` switches off a mob's AI, as the `NoAI` tag does, for as long as the effect lasts; players are not affected. When the effect wears off or is cleared, the AI comes back, unless another `noAI` effect is still on the mob. A mob that already had `NoAI` keeps it. While frozen, the mob carries the scoreboard tag `rdpl_potion_noai`, which RDPL uses to know what it changed; do not give that tag yourself.

Player jumps and sprinting are worked out on the player's own computer, so these keys need RDPL on the client, as pack effects already do.

| Key                               | Required | Value                 | Default | What it does                                                                                                                                                                           |
| --------------------------------- | -------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | no       | float, 0 to 1000      | `1.0`   | Damage of each hit at level I                                                                                                                                                          |
| `tickDamage.perAmplifier`         | no       | float, 0 to 1000      | `0.0`   | Damage added for each level above I                                                                                                                                                    |
| `tickDamage.every`                | no       | int ticks, 1 to 72000 | `20`    | Ticks between hits                                                                                                                                                                     |
| `tickDamage.halvesPerAmplifier`   | no       | boolean               | `false` | `true`: each level above I halves `every`; at 0 it hits every tick                                                                                                                     |
| `tickDamage.damageType`           | no       | damage name           | `magic` | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, or any other name for a damage of your own (its death message is `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | no       | float, 0 to 100       | `1.0`   | Damage multiplier on entities fire cannot hurt                                                                                                                                         |
| `tickDamage.ignoresHurtTime`      | no       | boolean               | `false` | `true`: every hit lands in full, even right after another                                                                                                                              |
| `breakSpeed`                      | no       | float, 0 to 16        | `1.0`   | Mining speed multiplier per level; `0` stops mining                                                                                                                                    |
| `jump`                            | no       | float, 0 to 16        | `1.0`   | Jump strength multiplier per level; `0` stops jumping                                                                                                                                  |
| `blocksSprint`                    | no       | boolean               | `false` | `true`: a player with the effect cannot sprint                                                                                                                                         |
| `noAI`                            | no       | boolean               | `false` | `true`: a mob with the effect stands still with its AI off                                                                                                                             |

A number outside its range is logged and the default is used.

### Potion types

*potions, potion types and brewing*

`<namespace>/potion_types/*.json`

The file's path is the potion type's registry name, which a `potion_bottle` item then names in `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Key        | Required | Value           | Default                | What it does                      |
| ---------- | -------- | --------------- | ---------------------- | --------------------------------- |
| `baseName` | no       | string          | the namespace and name | The name the bottle is built from |
| `effects`  | yes      | list of objects |                        | See below                         |

Each effect takes `potion` (required), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) and `showParticles` (`true`).

### Brewing

*potions, potion types and brewing*

`<namespace>/brewing/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Each entry is either `input`, `ingredient` and `output`, which brews one item into another, or `from`, `ingredient` and `to`, which turns one potion type into another. `ingredient` is required either way.

| Key          | Meaning                                                                                                                                                                      |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | The item put in the bottle slots, with `output`                                                                                                                              |
| `output`     | The item that comes out, with `input`                                                                                                                                        |
| `from`       | The potion type put in, with `to`                                                                                                                                            |
| `to`         | The potion type that comes out, with `from`                                                                                                                                  |
| `ingredient` | The item that goes in the top slot. `#name` accepts any item in that ore dictionary entry                                                                                    |
| `requires`   | Mods or packs that must be present, so one recipe can be skipped without the file being skipped                                                                              |
| `remove`     | `true` removes the recipe that `from`, `ingredient` and `to`, or `input`, `ingredient` and `output`, describe instead of adding one, vanilla mixes included. Default `false` |

Brewing files are read whenever `content.brewing` is on, with or without `content.potions` and with vanilla clients allowed. A recipe whose input, ingredient or output is a disabled item is skipped. After `/rdpl reload`, the recipes a pack added are taken out and added again from the files as they are now, and the ones it removed come back first. A removal only reaches mixes and recipes of the potion type or item form it names, so a bottle changed by `splash` or `lingering` is not a brewing recipe it can remove.

## Enchantments

*crafting, loot and trade*

`<namespace>/enchantments/*.json`

The file's path is the enchantment's registry name, so `mypack/enchantments/venom_edge.json` registers `mypack:venom_edge`. It goes on the items of its `category` and on every item named in `items`, and the enchanting table offers it, loot carries it and villagers trade it like any other.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Key            | Required | Value                                                                                                                                      | Default                                       | What it does                                                                                                                                 |
| -------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | no       | translation key                                                                                                                            | `enchantment.<namespace>.<name>`              | What the player sees                                                                                                                         |
| `maxLevel`     | no       | whole number, 1 to 255                                                                                                                     | `1`                                           | The highest level. A value outside the range is clamped, with an error line                                                                  |
| `rarity`       | no       | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                      | How often the enchanting table and loot pick it: weight 10, 5, 2 or 1                                                                        |
| `slots`        | no       | list of `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                     | `["mainhand"]`                                | Where the item must be held or worn for the enchantment to count. `worn` is a Baubles slot                                                   |
| `category`     | no       | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | none                                          | The item kinds that take it. `weapon` is swords and `digger` is axes, pickaxes and shovels. `all` is every item                              |
| `items`        | no       | list of item ids, or `#` ore dictionary names                                                                                              | none                                          | Items that take it as well, or the only ones when there is no `category`. `#ingotGold` names every item in that ore name                     |
| `treasure`     | no       | boolean                                                                                                                                    | `false`                                       | `true`: only found as loot or in trades, never offered by the enchanting table. `false`: the enchanting table can offer it                   |
| `minCost`      | no       | object with `base` and `perLevel`                                                                                                          | `11` and `10`                                 | The enchanting power the level needs                                                                                                         |
| `maxCost`      | no       | object with `base` and `perLevel`                                                                                                          | `minCost`'s `base` plus 5, and its `perLevel` | The most enchanting power the level still appears at                                                                                         |
| `effects`      | no       | list of objects                                                                                                                            | none                                          | What the enchantment does, see below                                                                                                         |
| `incompatible` | no       | list of enchantment ids                                                                                                                    | none                                          | Enchantments that refuse to share an item with this one, at the enchanting table, the anvil and `/enchant`. Listing it on one side is enough |
| `requires`     | no       | list of mod ids                                                                                                                            | none                                          | Skips the file when one of those mods is missing                                                                                             |

A file with neither `category` nor `items` is skipped with an error line in the log, and so is one with no usable slot. An id in `items` that no installed mod provides does no harm. Costs follow `base + perLevel * (level - 1)`.

Each entry of `effects` has a `type`:

| Type            | Keys                                    | What it does                                                                                                                                                                                                                                                                                                                                                                                      |
| --------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Counts as protection points on worn armor, the way vanilla's protection enchantments do. `from` lists `all`, `fire`, `fall`, `explosion` and `projectile` (`all` when left out, which skips damage that ignores protection) With `mode` `fraction` the amount is a share of the damage taken off (0.01 is one percent), summed over the worn pieces and capped at 1, instead of protection points |
| `damage`        | `mob`, `amount`                         | Extra damage with the weapon, against `any` mob (the default), `undead`, `arthropod` or `illager`                                                                                                                                                                                                                                                                                                 |
| `attract_items` | `radius`, `amount`                      | Pulls dropped items toward the holder or wearer every tick. `radius` is in blocks (`4`, 0.5 to 32), `amount` is how hard each tick pushes, in blocks per tick squared (gravity is 0.04). Items that cannot be picked up yet are left alone                                                                                                                                                        |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Gives a potion effect. `on` is `attack` (the mob hit gets it, the default) or `hurt` (the attacker gets it when the wearer is hit). `potion` is required, `duration` is in ticks (`100`) and `amplifier` runs from 0 to 255 (`0`)                                                                                                                                                                 |

A `worn` slot takes effect on an item in a Baubles slot, when its wearer hits or is hurt: `protection` lowers the damage the wearer takes (the points of all worn enchantments add up to at most 20, each point 4 percent, as in vanilla), `damage` adds to what the wearer deals in melee, and `apply_effect` gives its potion on `attack` or `hurt`. Without Baubles it does nothing. A worn ring that guards against fire and wears on any item:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` and `duration` use the same `base` and `perLevel` pair as the costs, and `protection` rounds both down to whole points unless `mode` is `fraction`. A `protection` effect on a slot that is not armor, and an `apply_effect` that names an unknown potion, are skipped with an error line.

Every effect also takes `when`: `always` (the default), `day` (world time 0 to 12000) or `night` (13000 to 23000), read from the clock of the world the holder or wearer is in. The day is the world's own 24000 ticks, not a pack's custom day length. A `damage` effect with `when` is meant for player attacks: a mob wielding the item may or may not get it. `mode` is read by `protection` only, `radius` by `attract_items` only, and a value outside the lists is logged and the default is used.

The enchantment registry is saved with the world, like custom potions. Dropping the pack sends the server through Forge's missing-entries prompt, which asks for a confirmation and makes a backup of the world first; a dedicated server waits for it unless it is started with `-Dfml.queryResult=confirm`. The id stays reserved so no other enchantment takes it over, items keep it in their tag, vanilla ignores it while the pack is gone, and putting the pack back brings it back.

A [soulbound](#soulbound-items) file can also name an enchantment, so every stack that holds it stays with the player through death.

## Anvil work

*crafting, loot and trade*

`<namespace>/anvils/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one piece of work.

Put the named item in an anvil's left slot and its `with` item in the right, and the anvil offers the left one back with the enchantments listed, or its `result`, for the levels named; one of each is spent unless a count asks for more, and the rest of either stack stays in the anvil. Taking it out can also earn an advancement, and the item can be held back from use until that advancement is earned: a sword that only swings once it has been worked.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Any ore dictionary name or `*` works for the left and right items too, so this takes any plank and any stick, and locks shears until the work is taken out:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Key                                                                         | Required | Value                               | Default       | What it does                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------------------------------------------------------- | -------- | ----------------------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | yes      | item name, or `{ "item", "count" }` |               | What goes in the left slot, and how many of it one piece of work takes, one by default; the rest of the stack stays for the next. `{ "item": "minecraft:coal", "count": 8 }` with a diamond `result` is eight coal to one diamond. Metadata as `minecraft:dye:4`. It can also be `#oreName` for any item registered under that ore dictionary name, or `*` for any item |
| `with`                                                                      | yes      | item name, or `{ "item", "count" }` |               | What goes in the right slot, and how many of it are spent, one by default: `{ "item": "minecraft:coal", "count": 10 }` asks for a stack of at least ten and takes ten. An anvil never speaks up for a lone item, so every piece of work is a pair. It takes the same `#oreName`, `*` and metadata forms as `item`                                                       |
| `result`                                                                    | no       | item name, or `{ "item", "count" }` | the left item | What comes out instead of the left item, and how many, one by default, keeping the left item's tags, so an unbreakable iron pickaxe and ten coal can come back as an unbreakable diamond one. The enchantments go on whichever comes out                                                                                                                                |
| `levels`                                                                    | no       | int                                 | `1`           | The experience levels the work costs, 1 at the least                                                                                                                                                                                                                                                                                                                    |
| `enchantments`                                                              | no       | object of enchantment name to level | none          | What the item comes back with. A level it already has at that height or above is left alone, and with nothing to raise the anvil offers nothing, unless `grants` is set                                                                                                                                                                                                 |
| `grants`                                                                    | no       | `namespace:path`                    | none          | An advancement earned as the work is taken out. Ship it under `advancements/` with an `impossible` criterion, so nothing else earns it                                                                                                                                                                                                                                  |
| `locks`                                                                     | no       | boolean                             | `false`       | `true`: until the player has `grants`, the item cannot be swung at anything, used, used on a block or an entity, or dug with; they are told what it waits on as it comes into their hand. Putting it in the anvil is still allowed, which is how it gets unlocked. `false`: nothing is locked                                                                           |
| `advancement`                                                               | no       | `namespace:path`                    | none          | An advancement the player must have before the work is offered at all, so without it the result slot stays empty. Unlike `grants`, which the work earns, this is required of it                                                                                                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no       | as the `needs` keys of an item      | none          | The standing keys, the same as an item's `needs`: the work is offered only to a player who meets them                                                                                                                                                                                                                                                                   |
| `requires`                                                                  | no       | list of strings                     | none          | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                                                                                                                                                                                                                                                          |

A mob's anvil work ignores `advancement` and the standing keys, since a mob has no advancement or team standing.

The anvil's own repairs and combinations are untouched: this only answers when the left holds a named item and the right holds its `with`.

A mob with `collectsExperience` spends its levels here as well. While it holds `item` in its main hand and `with` in its off hand and has `levels` to pay, it walks to an anvil within 16 blocks and works it once it is within 3 blocks: the levels come off its own as they come off a player's, `with` is used up, the anvil wears as it does under a player, and the work ends up in its main hand. As it walks over a dropped item that some anvil work names under `with`, it picks it up into its off hand. `grants` and `locks` only concern players, so a mob earns nothing from `grants` and no lock holds it back.

### Too expensive

A file holding `tooExpensive` moves the point where the anvil gives up. Work that costs that many levels or more shows Too Expensive! and cannot be taken out, except in creative, and a rename alone still costs at most one level less. It can sit in its own file or beside a piece of work, and the file loaded last wins.

```json
{
  "tooExpensive": 60
}
```

| Key            | Required | Value           | Default | What it does                                             |
| -------------- | -------- | --------------- | ------- | -------------------------------------------------------- |
| `tooExpensive` | yes      | int, 1 to 32767 | `40`    | The level cost at which anvil work becomes too expensive |

### Anvil rules

A file holding `match` changes how the anvil repairs and combines the item it names. A key left out keeps vanilla's way, so a file with `match` alone works exactly as vanilla does. Renaming is never touched: its one level and the prior-work cost the items carry still come on top of any cost set here. JEI lists each piece of anvil work from the `anvils` folder in an Anvil Work category, with the left input, the right input, the result and the level cost.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Key                                                                         | Required | Value                                         | Default                        | What it does                                                                                                                                                     |
| --------------------------------------------------------------------------- | -------- | --------------------------------------------- | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | yes      | item name, `#` and an ore name, or `*`        |                                | The left-slot item the rule is for. An item name wins over an ore name and an ore name over `*`; between two of the same kind the file loaded last wins          |
| `advancement`                                                               | no       | `namespace:path`                              |                                | An advancement the player must have before the rule applies. Unmet, the anvil answers as vanilla does                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no       | as the `needs` keys of an item                |                                | The standing keys, the same as an item's `needs`. Unmet, the anvil answers as vanilla does                                                                       |
| `repairWith`                                                                | no       | item name, `#` and an ore name, or `*`        | the item's own repair material | What repairs it from the right slot                                                                                                                              |
| `repairPerUnit`                                                             | no       | number above 0 up to 1                        | `0.25`                         | The share of full durability each repair item gives back                                                                                                         |
| `repairCost`                                                                | no       | int from 1 to 32767, or `{ "multiplier": n }` | vanilla                        | The levels a repair costs. A number replaces vanilla's price, and a multiplier above 0 up to 100 scales it, rounded and at least 1                               |
| `combineCost`                                                               | no       | as `repairCost`                               | vanilla                        | The same for joining two of the item                                                                                                                             |
| `bookCost`                                                                  | no       | as `repairCost`                               | vanilla                        | The same for an enchanted book in the right slot                                                                                                                 |
| `penalty`                                                                   | no       | `"vanilla"`, `"none"` or `{ "factor": n }`    | `"vanilla"`                    | How the prior-work cost grows with each use. Vanilla doubles it and adds one, `none` leaves it where it is, and a factor from 0 to 16 multiplies it and adds one |
| `repair`                                                                    | no       | boolean                                       | `true`                         | `true`: the anvil repairs it. `false`: the anvil will not repair it                                                                                              |
| `combine`                                                                   | no       | boolean                                       | `true`                         | `true`: the anvil joins two of it. `false`: the anvil will not join two of it; enchanted books still apply                                                       |
| `requires`                                                                  | no       | list of strings                               | none                           | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                                                   |

## Affixes and sockets

*crafting, loot and trade*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

The file names are yours to choose, only the folders are read, and several files stack. An affix file names one item and the bonuses it can roll, and a gem file names one item that fits a socket.

A matching item is rolled once, the first time a player holds it, and keeps what it rolled. With Baubles installed an item in a Baubles slot is rolled as well, and an affix or gem with `"slot": "worn"` changes the wearer's attribute for as long as the item stays in a Baubles slot, the bonus coming off when it is taken out. It never counts anywhere else. Gems go into its sockets at an anvil for the gem's levels. The item must not stack. A removed pack leaves the rolled values on the stack.

With a rolled item that has an empty socket in an anvil's left slot and a gem in the right, the anvil offers the item back with the gem in its first empty socket and the gem's bonus added, and spends one gem. An item with no empty socket is not offered anything, and a gem is never taken out again. The item's tooltip shows each affix by its `name`, then each socket, empty or holding its gem.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Key       | Required | Value                   | Default | What it does                                                                                 |
| --------- | -------- | ----------------------- | ------- | -------------------------------------------------------------------------------------------- |
| `item`    | yes      | item name, or `id:meta` |         | The item that rolls. It must not stack: a stackable item is an error and the file is skipped |
| `rolls`   | no       | `{ "min", "max" }`      | `1`     | How many different affixes it rolls                                                          |
| `sockets` | no       | `{ "min", "max" }`      | `0`     | How many gem sockets it rolls                                                                |
| `affixes` | yes      | list of objects         |         | What it can roll, each entry as below. An entry with an unknown attribute is skipped         |

A ring that rolls a worn bonus:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

A gem with the same `slot` works through a socket the same way. The item must not stack.

Each entry of `affixes` takes:

| Key         | Required | Value                                                                   | Default | What it does                                                                                                  |
| ----------- | -------- | ----------------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------- |
| `name`      | no       | text, or a language key                                                 | none    | The line the item's tooltip shows for it                                                                      |
| `attribute` | yes      | attribute name                                                          |         | What it changes, such as `generic.attackDamage` or `generic.maxHealth`                                        |
| `min`       | no       | number                                                                  | `0`     | The least it adds                                                                                             |
| `max`       | no       | number                                                                  | `min`   | The most it adds. Equal values give an exact bonus, anything else is rolled between the two                   |
| `operation` | no       | `0`, `1` or `2`                                                         | `0`     | `0` adds to the attribute, `1` multiplies its base, `2` multiplies the total                                  |
| `slot`      | no       | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` or `any` | `any`   | The slot the item must be in for the bonus to count. `worn` counts only while the item sits in a Baubles slot |
| `weight`    | no       | int                                                                     | `1`     | How likely it is next to the others. The affixes of one item are different from each other, picked by weight  |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Key         | Required | Value                                                                   | Default            | What it does                                                                                                                               |
| ----------- | -------- | ----------------------------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`      | yes      | item name, or `id:meta`                                                 |                    | The gem, which goes in the anvil's right slot                                                                                              |
| `name`      | no       | text, or a language key                                                 | the gem's own name | What the tooltip shows once the gem sits in a socket. Left out, the tooltip shows the gem item's own display name in the player's language |
| `attribute` | yes      | attribute name                                                          |                    | What the gem changes                                                                                                                       |
| `amount`    | no       | number                                                                  | `0`                | What it adds                                                                                                                               |
| `operation` | no       | `0`, `1` or `2`                                                         | `0`                | As for an affix                                                                                                                            |
| `slot`      | no       | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` or `any` | `any`              | As for an affix, `worn` included                                                                                                           |
| `levels`    | no       | int                                                                     | `1`                | The experience levels fitting the gem costs, 1 at the least and always below the anvil's too expensive point                               |

## Enchanting table

*crafting, loot and trade*

`<namespace>/enchanting/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A file holding `enchantment` shapes one enchantment, a file holding `match` shapes one item, and any other file sets the table as a whole. A key left out keeps vanilla's way, so a file with only `enchantment` or `match` changes nothing. The `enchanting` setting in the `data` config category turns the whole folder off.

### Each enchantment

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Key           | Required | Value            | Default | What it does                                                                                                |
| ------------- | -------- | ---------------- | ------- | ----------------------------------------------------------------------------------------------------------- |
| `enchantment` | yes      | enchantment name |         | Which enchantment the file is for                                                                           |
| `off`         | no       | boolean          | `false` | `true`: the table never offers it; loot, trades and anvils still can. `false`: the table offers it as usual |
| `weight`      | no       | int, 1 or more   | its own | How often it is picked against the others; vanilla's run from 1 for the rarest to 10                        |
| `minLevel`    | no       | int, 1 or more   | its own | The lowest level the table offers                                                                           |
| `maxLevel`    | no       | int, 1 or more   | its own | The highest level the table offers, which may go past the enchantment's own top level                       |
| `requires`    | no       | list of strings  | none    | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped              |

### Each item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Key              | Required | Value                                  | Default            | What it does                                                                                                                                   |
| ---------------- | -------- | -------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | yes      | item name, `#` and an ore name, or `*` |                    | The item in the table. An item name wins over an ore name and an ore name over `*`; between two of the same kind the file loaded last wins     |
| `enchantable`    | no       | boolean                                | vanilla            | `true` lets the table take an item vanilla turns away, and `false` turns away one it would take                                                |
| `enchantability` | no       | int, 1 or more                         | the item's own     | How well it takes enchantments: higher rolls stronger ones and more of them. Vanilla's run from 1 to 25; diamond tools are 10 and gold ones 22 |
| `enchantments`   | no       | list of enchantment names              | what fits the item | The only enchantments the table may roll for it, whether or not they would fit it otherwise                                                    |
| `requires`       | no       | list of strings                        | none               | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                                 |

An item made enchantable that has no enchantability of its own needs `enchantability` as well, or nothing is ever rolled for it.

### The whole table

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Key                                                                         | Required | Value                          | Default     | What it does                                                                                                                                                                                                                                                                                                                                     |
| --------------------------------------------------------------------------- | -------- | ------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enchantLevels`                                                             | no       | list of 3 ints, 1 or more      | rolled      | The level each slot, top to bottom, asks for in place of the rolled one; its enchantments are rolled at that level too                                                                                                                                                                                                                           |
| `enchantCosts`                                                              | no       | list of 3 ints, 0 or more      | `[1, 2, 3]` | The levels each slot takes once picked                                                                                                                                                                                                                                                                                                           |
| `lapisCosts`                                                                | no       | list of 3 ints, 1 or more      | `[1, 2, 3]` | The lapis lazuli each slot takes once picked, which must be in the table                                                                                                                                                                                                                                                                         |
| `shelfCap`                                                                  | no       | int, 0 or more                 | `15`        | How many bookshelves count at most                                                                                                                                                                                                                                                                                                               |
| `shelfPower`                                                                | no       | number from 0 to 16            | `1`         | What each bookshelf counts as, rounded over the lot                                                                                                                                                                                                                                                                                              |
| `keepLapis`                                                                 | no       | boolean                        | `false`     | `true` and lapis lazuli put in the table stays there when the screen closes, shown to the next player who opens it and dropped when the table is broken. A second player opening the table while someone else has it open finds the slot empty. `false`: the table does not keep it, so the lapis goes back to the player when the screen closes |
| `advancement`                                                               | no       | `namespace:path`               | none        | An advancement the player must have to use the table at all. Unmet, the enchant click does nothing                                                                                                                                                                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no       | as the `needs` keys of an item | none        | The standing keys, the same as an item's `needs`. Unmet, the enchant click does nothing                                                                                                                                                                                                                                                          |
| `requires`                                                                  | no       | list of strings                | none        | Mod ids, pack namespaces or `config:` options that must all be present, or the file is skipped                                                                                                                                                                                                                                                   |

With Quark's Matrix Enchanting on, Quark's own table keeps its lapis and `keepLapis` is left out.

The screen still draws vanilla's one, two and three beside the slots and in their tooltips; what the table checks and takes follows the file.

## Sleeping

`<namespace>/sleeping/*.json` sets how beds and the night skip work on the whole server. The file name is the pack's own; several files stack, a key a later file sets wins, and a key left out keeps vanilla.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Key                   | Required | Value             | Default | What it does                                                                                                                                                                                                                              |
| --------------------- | -------- | ----------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | no       | boolean           | `true`  | `true`: sleeping in a bed moves the spawn point. `false`: sleeping in a bed no longer moves a spawn point the player already has; the bed screen gets a Set spawn button instead. A player with no working spawn point still gets the bed |
| `bedSpawnByDay`       | no       | boolean           | `false` | `true` and using a bed by day sets the spawn point there unless the player sneaks. `false`: a bed used by day sets no spawn point there. Read only when `bedSetsSpawn` is `false`                                                         |
| `sleepShare`          | no       | int from 0 to 100 | `100`   | Percent of the counted players who must be asleep to skip the night; `0` means one sleeper is enough                                                                                                                                      |
| `sleepLeavesOutBelow` | no       | int (Y)           | none    | Awake players standing below this Y are left out of the count                                                                                                                                                                             |
| `sleepSays`           | no       | lang key or text  | none    | Line to the players of that dimension when someone falls asleep                                                                                                                                                                           |
| `wakeSays`            | no       | lang key or text  | none    | Line when someone gets out of bed while it is still night                                                                                                                                                                                 |
| `morningSays`         | no       | lang key or text  | none    | Line when sleeping skips the night                                                                                                                                                                                                        |
| `sleepSaysIn`         | no       | `chat` or `bar`   | `chat`  | Where the three lines show: chat or the action bar                                                                                                                                                                                        |

The lines take `%1$s` the player's name, `%2$s` the players asleep, `%3$s` the players counted and `%4$s` the players left out; the morning line names one of the last players asleep. A value is one of RDPL's ready keys (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), a key from the pack's own lang file, or plain text, shown as written.

With `bedSetsSpawn` set to `false`, the bed screen shows the Set spawn button when the bed is not the player's spawn point, a blue line when it is, a red line when the player has no spawn point yet and this bed becomes it, and a green line once the button has moved it. A spawn point set with `/spawnpoint` counts as one the player has. With `bedSpawnByDay`, a chat line says the spawn point was set. A player without RDPL on the client gets no button, and the spawn point still stays where it was.

An environment's `rules.sleep` set to `false` keeps a dimension from sleeping at all ([Environments](06-the-world-1.md#environments)).

## Block drops

*crafting, loot and trade*

`<namespace>/block_drops/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Vanilla 1.12 blocks have no loot tables, so a pack could add to what its own blocks drop but not touch stone, an ore or another mod's block. This does: a rule names a block and what a player harvesting it drops on top of the usual drops, or instead of them.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

A rule can run a script in place of, or beside, its drops. This one runs a script file with an argument and a shared include, and drops nothing of its own:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Key                                                                                                     | Required          | Value                                 | Default | What it does                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ----------------- | ------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | no                | list of strings                       | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                      |
| `block`                                                                                                 | yes               | block id                              |         | The block the rule watches                                                                                                                                                                                                                                    |
| `meta`                                                                                                  | no                | int                                   | `-1`    | Only this metadata of the block; `-1` is every state                                                                                                                                                                                                          |
| `replace`                                                                                               | no                | boolean                               | `false` | Whether the usual drops are discarded before these are rolled: `true` they are, `false` they are kept alongside these                                                                                                                                         |
| `advancement`                                                                                           | no                | `namespace:path`                      | none    | The rule counts only for a player who has that advancement, so the same block can drop one thing before and another after                                                                                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                | as in a recipe lock                   | none    | The standing the player who breaks the block needs, checked as for a recipe lock. A break with no player never meets one                                                                                                                                      |
| `luckAtLeast`, `luckAtMost`                                                                             | no                | float                                 | none    | The player's Luck attribute must be at least, or at most, this value. A break with no player never meets one                                                                                                                                                  |
| `once`                                                                                                  | no                | object                                | none    | Makes the rule fire one time for each player. `per` must be `player` and `grant` the id of an advancement. The rule applies to a player who does not yet have that advancement, and the advancement is granted to them as soon as the rule has run. See below |
| `runs`                                                                                                  | no                | function id                           | none    | A function run each time the rule applies, as the player who broke the block, or at the block when no player did. A function no pack provides is logged                                                                                                       |
| `where`                                                                                                 | no                | object                                | none    | `dimensions`, `environments`, `seasons`, `biomes` and `structures`, checked at the block. Absent means everywhere                                                                                                                                             |
| `when`                                                                                                  | no                | object                                | none    | Judges the break by the same keys as a card's `when`. Absent means no check                                                                                                                                                                                   |
| `script`                                                                                                | no                | text                                  | none    | Inline script text in place of `scriptFile`, never both. It sees `pos`, the block's position, with `drops` and `state` beside it. Returning `"cancel"` clears the drops                                                                                       |
| `scriptFile`                                                                                            | no                | `scripts/<name>.js`                   | none    | A script file run the same way as `script`, in place of it                                                                                                                                                                                                    |
| `args`                                                                                                  | no                | object                                | none    | The values the script reads as `args`. A value that is not an object is logged and ignored                                                                                                                                                                    |
| `include`                                                                                               | no                | `scripts/<name>.js` or a list of them | none    | Script files that run first, in the same scope as the script                                                                                                                                                                                                  |
| `drops`                                                                                                 | no, with a script | list of drops                         |         | Each rolled on its own when a player breaks the block                                                                                                                                                                                                         |

Each drop:

| Key          | Required                 | Value                       | Default  | What it does                                                                                                                    |
| ------------ | ------------------------ | --------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | yes, unless `experience` | item id                     |          | What drops, with metadata as `minecraft:dye:4`                                                                                  |
| `experience` | no                       | number or `low-high`        |          | Instead of an item, that much experience as orbs, rolled evenly within the range. `chance` and `silkTouch` apply as for an item |
| `count`      | no                       | number or `low-high`        | `1`      | How many, rolled evenly within the range                                                                                        |
| `chance`     | no                       | float                       | `1.0`    | The odds the drop happens at all, `0.05` being one break in twenty                                                              |
| `fortune`    | no                       | int                         | `0`      | Up to this many extra per level of Fortune on the tool                                                                          |
| `silkTouch`  | no                       | `either`, `only` or `never` | `either` | Whether the drop needs a Silk Touch tool, refuses one, or does not care                                                         |

Rules only see a player's harvest; explosions, pistons and mob grief roll nothing. Several rules for one block all apply, a `replace` on any of them clearing the usual drops first.

A `when` takes a `script` member as well. A rule with a script and no drops is valid. The script runs after the `runs` function, and a script that returns `"cancel"` clears the drops of that break. The whole script contract is in [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

**A tag in `block`.** Write the name of an ore dictionary name with a `#` in front, such as `"#oreIron"`, and the rule applies to every block that has an item under that name in the ore dictionary. A name with a colon, such as `"#forge:ores/iron"`, is turned into its ore dictionary name where one exists. A name that has no ore dictionary name on this version, or one with no members, is logged and the file ignored. `meta` still applies to the blocks that match. The members are worked out the first time the rule is needed and again after a reload.

**Once per player.** `once` hands out a reward a single time to each player, using an advancement to remember who has had it. Both `per` (which must be `player`) and `grant` are required, and the file is ignored with a log line when either is missing or `once` is not an object. The rule only counts for a real player at a server, never for an explosion, a machine or a fake player, and only while that player does not have the `grant` advancement. After the rule has dropped its items and run its function, the player is given the advancement, so the next break does nothing. If no pack provides the advancement, the log says the rule is skipped, and it never applies. `once` can be combined with `advancement`, which must also hold.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Right-click harvest

*crafting, loot and trade*

`<namespace>/harvests/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Right-clicking a ripe crop normally does nothing. A file here makes the named crops harvest when a player right-clicks them ripe: the crop gives its usual drops and is replanted where it stands at age 0, so one click does the work of breaking it and planting a seed. Without a file nothing changes, and a pack that wants the choice to be the player's puts a `config:` entry in `requires`, as described under Pack options.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Key                                                                                                     | Required | Value               | Default                            | What it does                                                                                                                |
| ------------------------------------------------------------------------------------------------------- | -------- | ------------------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | yes      | list of block ids   |                                    | The crop blocks that harvest on a right click, vanilla or from a pack. A block nothing registers is skipped with a log line |
| `age`                                                                                                   | no       | int                 | the highest `age` the block allows | The age from which a crop counts as ripe, for every crop in the file                                                        |
| `replant`                                                                                               | no       | boolean             | `true`                             | Whether the crop goes back to age 0 where it stands (`true`), or is removed once its drops are out (`false`)                |
| `advancement`                                                                                           | no       | text                | none                               | An advancement the player must have for this file to work for them. Without it the file applies to everyone                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock | none                               | The standing a player needs for this file to work for them, checked as for a recipe lock                                    |
| `requires`                                                                                              | no       | list of strings     | none                               | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                    |

Any block with an integer `age` property can be named. A crop that is not ripe, a sneaking player, a spectator and a player who lacks the `advancement` or standing are left to the usual right click. The harvest asks the block break event first, so claims, zones and scripts can refuse it, and it counts the block statistic and costs the exhaustion of breaking a block. The drops are the ones breaking the crop would give, with the Fortune of the held tool and every rule under Block drops applying, and replanting takes one of the crop's seed item out of them when they hold one. A villager's `harvestFarmland` task is separate and unchanged.

## Vein mining

*crafting, loot and trade*

`<namespace>/veins/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Breaking an ore with a pickaxe normally breaks that one block. A file here names a group of blocks and the tools that mine it in one go: when a player in survival breaks a block of the group with one of the tools in the main hand, the blocks of the same kind that touch it are broken too, nearest first, up to a limit. Without a file nothing changes, and a pack that wants the choice to be the player's puts a `config:` entry in `requires`, as described under Pack options.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Key                                                                                                     | Required | Value                                                                                             | Default | What it does                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | yes      | list of block ids, with `meta` (1.12.2) or `properties` (1.20.1 and later) as in a hardness group |         | The group. Only blocks of one kind join a vein, never two different blocks of the group                              |
| `tools`                                                                                                 | yes      | list of item ids, `modid:item:meta` in 1.12.2                                                     |         | Held in the main hand when the first block breaks. An item that does not exist is skipped with a log line            |
| `limit`                                                                                                 | no       | int, 1 to 256                                                                                     | `16`    | Most blocks broken besides the first                                                                                 |
| `hunger`                                                                                                | no       | float, 0 or more                                                                                  | `0.1`   | Hunger points per extra block. 1 point is 4 exhaustion. The first block costs vanilla's usual amount                 |
| `advancement`                                                                                           | no       | text                                                                                              | none    | An advancement the player must have for this group to work for them. Without it the group applies to everyone        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock                                                                               | none    | The standing a player needs for this group to work for them, checked as for a recipe lock. A fake player never veins |
| `requires`                                                                                              | no       | list of strings                                                                                   | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                             |

Connected means touching by face, edge or corner, so a block has 26 neighbors. Survival only: creative and spectator players break one block as usual. It stops when the tool breaks or the player's food level reaches 0. Every extra block gives its usual drops, with the Fortune of the held tool and every rule under Block drops, and wears the tool one use. It does not run on a block a hardness group keeps. This is server pack data and needs nothing on the client. A file with no valid blocks or tools is ignored with an error line.

## Falling columns

*crafting, loot and trade*

`<namespace>/columns/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

When a player breaks a block, the run of listed falling blocks (gravel, sand) directly above it breaks too, up to a limit. Each block fires its own break event, so claims and protection can stop it, and the column takes no tool wear, Fortune, silk touch, smelting or hunger, whatever is held.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Key                                                                                                     | Required | Value                                                                                             | Default | What it does                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | no       | list of strings                                                                                   | none    | Mod ids that must be loaded, as elsewhere.                                                                                                                 |
| `blocks`                                                                                                | yes      | list of block ids, with `meta` (1.12.2) or `properties` (1.20.1 and later) as in a hardness group |         | Block matches, the same form as vein mining's `blocks`.                                                                                                    |
| `limit`                                                                                                 | no       | int, 1 to 256                                                                                     | `256`   | Most blocks cleared above the broken one.                                                                                                                  |
| `includeSelf`                                                                                           | no       | bool                                                                                              | `false` | When `true`, breaking a listed block also clears the listed blocks above it. `false`: it clears only the block broken.                                     |
| `unlessSneaking`                                                                                        | no       | bool                                                                                              | `false` | When `true`, a sneaking player breaks only the one block. `false`: sneaking makes no difference.                                                           |
| `alternate`                                                                                             | no       | object with `item` and `chance` (0 to 1)                                                          | none    | Each column block drops `item` on a successful roll, or its own block item on a miss. Without it each block drops its normal drops at Fortune 0.           |
| `dropRules`                                                                                             | no       | bool                                                                                              | `false` | When `true`, the drops of each column block go through every rule under Block drops, as a crop harvest does. `false`: those rules do not see column drops. |
| `advancement`                                                                                           | no       | text                                                                                              | none    | An advancement the player must have for this file to work for them. Without it the file applies to everyone.                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock                                                                               | none    | The standing a player needs for this file to work for them, checked as for a recipe lock.                                                                  |

Fake players never trigger a column, and creative players get no drops. Files stack; the first file whose blocks hold the block above the broken one is used. A load logs `Loaded N falling column group(s)`, and a file that names no registered block or has a bad `alternate` logs an error.

## Leaf decay

*crafting, loot and trade*

`<namespace>/leaf_decay/*.json`

The file name is yours to choose, only the folder is read, one file holds one rule, and several files stack.

When a log or another block that holds leaves up is removed, the covered leaves within 4 blocks of it are marked to decay and a decay tick is scheduled after a random delay between `minTicks` and `maxTicks`, instead of waiting for vanilla's random ticks. Vanilla's own decay then decides whether each leaf really falls: leaves still connected to a log stay, and leaves a player placed are never touched.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Key          | Required         | Value                                                                                             | Default         | What it does                                                                                                                     |
| ------------ | ---------------- | ------------------------------------------------------------------------------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no               | list of strings                                                                                   | none            | Mod ids that must be loaded, as elsewhere.                                                                                       |
| `blocks`     | one of the three | list of block ids, with `meta` (1.12.2) or `properties` (1.20.1 and later) as in a hardness group |                 | Leaf blocks the rule covers, the same form as falling columns' `blocks`.                                                         |
| `tag`        | one of the three | list of strings                                                                                   |                 | Ore dictionary names with a leading `#`, such as `#treeLeaves`. A block id is also accepted. The names are read when first used. |
| `all`        | one of the three | bool                                                                                              | `false`         | `true`: every leaf block that can decay is covered. `false`: it does not cover them.                                             |
| `except`     | no               | object with `blocks` and `tag`                                                                    | none            | Leaves the rule does not cover even when the keys above name them, in the same forms.                                            |
| `dimensions` | no               | list of dimension ids or names                                                                    | every dimension | The dimensions the rule applies in, by id or name, such as `-1` or `the_nether`.                                                 |
| `minTicks`   | no               | int, 1 to 1200                                                                                    | `10`            | Shortest delay before a leaf's decay tick.                                                                                       |
| `maxTicks`   | no               | int, 1 to 1200                                                                                    | `60`            | Longest delay. It must not be below `minTicks`.                                                                                  |

A rule needs at least one of `blocks`, `tag` or `all`; a file with none is ignored with an error line, and so is one whose `maxTicks` is below `minTicks`. The first rule, in file order, that covers the leaf and the dimension and does not except it sets the delay. Only leaves that vanilla lets decay are covered, and only inside loaded chunks. A modded leaf block that overrides `updateTick` gets one extra tick per trigger, and Dynamic Trees leaves are never touched, even when a file lists them. This is server pack data and needs nothing on the client; with no file there is no extra work and leaves behave as they do today. A load logs `Loaded N leaf decay rule(s)`, and a file that names no registered block and no tag logs `Leaf decay <key> names no registered blocks, ignoring it`.

## Tree growth rules

*crafting, loot and trade*

`<namespace>/tree_growth/*.json`

A rule gives growing trees to saplings that are not yours: the vanilla saplings or another mod's. It has the same growth keys as the `sapling` block in [Saplings](03-blocks-and-items-1.md#saplings), and it registers nothing. The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Key                                | Required | Value                  | Default                                   | What it does                                                                                                                                                                                                                                                                                                                          |
| ---------------------------------- | -------- | ---------------------- | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                         | yes      | one target or a list   |                                           | The sapling states the rule takes. A target is `"minecraft:sapling:0"` (block, then meta), `{ "block": "minecraft:sapling", "meta": 2 }`, or `"#treeSapling"`, an ore dictionary name matched through the block's item and its dropped meta. When two rules match one state, the first one loaded wins and the other logs one warning |
| `chance`                           | no       | number from `0` to `1` | none: the block's own random tick decides | Odds that a random tick or growth tick counts, `0.2` for one in five. When given, RDPL decides the sapling's random tick instead of the block                                                                                                                                                                                         |
| `light`                            | no       | int, as in Saplings    | none: the block's own random tick decides | When given, RDPL decides the sapling's random tick instead of the block                                                                                                                                                                                                                                                               |
| every other growth key in Saplings | no       | as in Saplings         | as in Saplings                            | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` and `waterRange` work the same here                                                                                                                                  |

Without `trees` a rule only changes what its other keys change. A rule with no key besides `saplings` logs one warning and does nothing.

A rule never reads `stages`, `soil`, `log`, `leaves`, `height`, `structure` or `structures`: the block's own stage, its survival test and its own tree decide those. A rule that names one of your RDPL `sapling` blocks is skipped with one warning, because that block's own JSON is its rule. A matched block that cannot be bone mealed and takes no random ticks is skipped with one warning, since RDPL has no way to start it.

Dynamic Trees saplings are always left to Dynamic Trees. A rule that names one is skipped and the log says so.

Growth by chance and by random tick needs randomTickSpeed above 0; at 0 nothing of that kind grows. A sapling that worldgen or a structure placed under a `time` rule starts only from a random tick, so at randomTickSpeed 0 it waits while a sapling a player placed grows.

## Flower spreading

*crafting, loot and trade*

`<namespace>/flower_spreads/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Bone meal on grass grows tall grass and the biome's own flowers. A file here adds flowers of your choosing around the block, from any mod, whether a player or a dispenser uses the bone meal. Vanilla growth still runs, so these flowers come on top of it. A flower is never placed on a spot the bone meal's user could not place it on: a claim that refuses their placing, or a zone whose `places` list refuses that flower, skips the spot. Without a file nothing changes; a pack that wants the choice to be the player's puts a `config:` entry in `requires`, as described under Pack options.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Key        | Required | Value                                                                                             | Default                                                                | What it does                                                                                                                                                                                     |
| ---------- | -------- | ------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires` | no       | list of strings                                                                                   | none                                                                   | Mod ids that must be loaded, or `config:` options, as elsewhere.                                                                                                                                 |
| `on`       | no       | list of block ids, with `meta` (1.12.2) or `properties` (1.20.1 and later) as in a hardness group | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 and later) | Blocks the bone meal is used on. Any block bone meal can grow works, such as a crop.                                                                                                             |
| `flowers`  | no       | list of block ids, with `meta` or `properties`                                                    | none                                                                   | Flowers to place. A block given without `meta` or `properties` places any of its states.                                                                                                         |
| `oreDict`  | no       | list of ore names (1.12.2 only)                                                                   | none                                                                   | Every block registered under these ore names is added to the flowers.                                                                                                                            |
| `tag`      | no       | list of block tags (1.20.1 and later)                                                             | none                                                                   | Every block in these tags is added to the flowers.                                                                                                                                               |
| `everyMod` | no       | bool                                                                                              | `false`                                                                | `true`: every flower of every mod is added: on 1.12.2 each flower block, on 1.20.1 and later the `minecraft:small_flowers` tag without the wither rose. `false`: this does not add every flower. |
| `radius`   | no       | int, 1 to 8                                                                                       | `3`                                                                    | How far from the block, in a circle, flowers may go.                                                                                                                                             |
| `count`    | no       | int, 1 to 64                                                                                      | `4`                                                                    | Most flowers placed per use of bone meal.                                                                                                                                                        |

A flower goes only into air, one block above the ground level of the used block or a block up or down from it, and only where that flower could stay, never into the block directly above the used one. The flower list is read at each use, so tags and ore names other mods fill late still count. Files stack; the first file whose `on` holds the block is used. A file needs at least one of `flowers`, `oreDict`, `tag` or `everyMod`. A load logs `Loaded N flower spread rule(s)`, and a file with no registered `on` block or no flower source logs an error and is ignored. On 1.20.1 and later a file using `oreDict` logs a warning to use `tag`. It is server data and needs nothing on the client.

## Carrying

*crafting, loot and trade*

`<namespace>/carries/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

A player who sneaks and right-clicks with an empty main hand picks up a listed block or mob, and sneaking and right-clicking a block sets it down again on the clicked face. A carried block keeps its block entity data and a carried mob keeps its full entity data. The carrier moves at half speed, an action-bar line names what is carried, and the carry is kept in the player's data across relog, and across death unless `onDeath` says otherwise. The action-bar lines are sent as finished text, so a client without the mod reads them too.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Key                                                                                                     | Required | Value                              | Default | What it does                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | -------- | ---------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | no       | text                               | none    | An advancement the player must have to pick up what this file lists. Without it the file applies to everyone                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock                | none    | The standing a player needs to pick up what this file lists, checked as for a recipe lock. A player who lacks it gets the usual refusal line                                                                                                                  |
| `onDeath`                                                                                               | no       | `keep`, `drop`, `release`          | `keep`  | What happens to a carry when the carrier dies. `keep`: it stays in the player's data. `drop`: a block drops as an item, a mob is let go. `release`: a block is set down where the player died, or drops as an item if that spot is taken, and a mob is let go |
| `blocks`                                                                                                | no       | list of block ids or match objects | none    | The blocks that can be carried, vanilla or from a pack. Each entry is written as a `blocks` entry of vein mining: an id, `modid:block:meta`, or an object with `block` and `meta`. A block nothing registers is skipped with a log line                       |
| `mobs`                                                                                                  | no       | list of entity ids                 | none    | The mobs that can be carried, by entity id, vanilla or from a pack. An id nothing registers is skipped with a log line                                                                                                                                        |
| `includeVariants`                                                                                       | no       | boolean                            | `false` | `true`: the mobs listed in this file also cover the entity variants based on them. `false`: only the exact ids are carried                                                                                                                                    |
| `requires`                                                                                              | no       | list of strings                    | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                      |

Ids only, no tags. Two-block structures such as doors, tall plants and beds cannot be carried, nor can protected blocks or blocks with a hardness below 0. A mob's riders are set off when it is picked up, a leash is not special-cased, and nothing is drawn on the carrier. Carried data is not data-fixed across game upgrades, and a carry whose block or mob no longer resolves is cleared with an error line in the log. A sneaking pack mob that has a storage GUI is picked up instead of opening it.

## Paired doors

*crafting, loot and trade*

`<namespace>/paired_doors/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

A door that stands beside another door, with the hinges mirrored, moves with it. When a player uses one, a redstone signal changes it, or a mob opens or closes it, its partner opens or closes to match, so a double door behaves like one door. Without a file nothing changes; a pack that wants the pairing to be the player's choice puts a `config:` entry in `requires`, as described under Pack options.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Key              | Required | Value                                      | Default | What it does                                                                                                                                                                                                      |
| ---------------- | -------- | ------------------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no       | list of strings                            | none    | Mod ids, pack namespaces or `config:` options that must be present, as elsewhere.                                                                                                                                 |
| `blocks`         | no       | list of block ids, or objects with `block` | none    | The doors this rule covers. Write ids only: a door's meta holds its facing and open state, not its kind, so it cannot pick a door out. A rule needs `blocks` or `all`, otherwise it logs an error and is ignored. |
| `all`            | no       | bool                                       | `false` | `true`: every door of every mod counts, with no list needed. `false`: only the doors in the list count.                                                                                                           |
| `unlessSneaking` | no       | bool                                       | `true`  | When `true`, a sneaking player moves only the door they used. `false`: sneaking makes no difference.                                                                                                              |
| `mobs`           | no       | bool                                       | `false` | When `true`, a door changed by a mob, a command or another mod's code also moves its partner. `false`: today's behavior, so such a door moves alone.                                                              |

Two doors pair when the partner stands directly beside the door, has the mirrored hinge and the same facing, is covered by the same rule, is in the same open state the door was in before the change, and can be opened by hand the same way. Iron doors pair with iron doors and follow redstone and mobs, but a hand click never moves one. A redstone signal on either door moves both, and a partner that redstone holds powered is never closed by its pair. Anything that is not a player click and not redstone counts as a mob change on 1.12.2, and the partner follows it only when `mobs` is true. A click moves the partner only when the player may use both doors under the claim rules, and a redstone or mob change moves it only when both doors have the same claim owner. A partner standing in a zone whose `opens` list refuses that door is not moved, whoever changed the first door. A partner that does move first fires the script event `block_interact` for its position, and a script that cancels it keeps the partner as it is. Fake players never move a pair, and trapdoors and fence gates are not included. A load logs `Loaded N paired door rule(s)`, and a file that names no registered block logs an error line and is ignored. There is no `tag` key on 1.12.2; tags are 1.20.1 and later.

## Dispenser behaviors

*crafting, loot and trade*

`<namespace>/dispenser_behaviors/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Decides what a dispenser does with an item. A file holds one object or a list of objects.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Key                                       | Type         | Default              | What it does                                                                                                                                                                                                                                                                                                 |
| ----------------------------------------- | ------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                    | text or list | none                 | The items the dispenser handles. Each is `namespace:name` (every meta), `namespace:name:meta` or `#` and an ore dictionary name. `*` is not accepted. An unknown item logs one line.                                                                                                                         |
| `food`                                    | boolean      | `false`              | `true`: only food items match, and with no `item` every food item does.                                                                                                                                                                                                                                      |
| `action`                                  | text         | none                 | One of the actions below. An unknown one logs a line naming the file and skips the entry. It may be left out when there is a script.                                                                                                                                                                         |
| `when`                                    | object       | none                 | The keys of a card's [When](08-game-modes.md#when), checked at the dispenser. When it fails, the next rule for the item is tried, then the behavior the item had before.                                                                                                                                     |
| `script`, `scriptFile`, `args`, `include` | as usual     | none                 | [Scripts in any definition](09-control-1.md#scripts-in-any-definition). The script sees `world`, `pos`, `facing` (a name), `stack` and `rdpl`. A true value means it handled the item and must shrink the stack itself. `false` or `null` runs `action`. A failing script changes nothing and logs one line. |
| `block`                                   | block id     | the item's own block | `place` only. The block put in front of the dispenser, as `namespace:name` or `namespace:name:meta`. An unknown block skips the entry.                                                                                                                                                                       |
| `entity`                                  | entity id    | none                 | `shoot` only, required. The entity spawned in front of the dispenser. An unknown id, or none, skips the entry.                                                                                                                                                                                               |
| `speed`                                   | number       | `1.1`                | `shoot` only. How fast the entity leaves the dispenser.                                                                                                                                                                                                                                                      |
| `inaccuracy`                              | number       | `6.0`                | `shoot` only. How far the shot may stray from straight ahead. `0` flies straight.                                                                                                                                                                                                                            |
| `requires`                                | list         | none                 | Pack ids that must all be loaded for the entry to apply.                                                                                                                                                                                                                                                     |

| Action  | What the dispenser does                                                                                                                                                       |
| ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Spits one item out, as vanilla does for an item it has no behavior for.                                                                                                       |
| `place` | Puts the block in front of it if that spot is replaceable, such as air, and uses one item. Otherwise it drops the item.                                                       |
| `shoot` | Spawns the entity in front of it, moving along the way the dispenser faces, and uses one item.                                                                                |
| `fluid` | Places the fluid the item holds in front of it, like a filled bucket, and leaves the emptied container in the slot. With no fluid, or no replaceable spot, it drops the item. |
| `none`  | Does nothing and keeps the stack. The dispenser plays its failed click.                                                                                                       |

The entry replaces whatever behavior the item had, including a pack item's own. When two entries match the same stack, the one read last is tried first. A rule whose script returns `false` or `null` and has no `action` passes on to the next rule, then to the behavior the item had before. Every reload puts the game's behaviors back first, so taking a file out restores them.

## Piston conversions

*crafting, loot and trade*

`<namespace>/piston_conversions/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Turns a block into another one when a piston pushes it: the block moves one step and lands as the new block. An entry can also turn a dropped item into another one when a pushed block moves into its space. A file holds one object or a list of objects, each with either a `block` or an `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Key                                       | Type            | Default | What it does                                                                                                                                                                                                           |
| ----------------------------------------- | --------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | block id        | none    | The block a push converts. `namespace:name` covers every kind of that block; `namespace:name:meta` covers that meta only. An unknown block logs a line and skips the entry. Give either `block` or `item`, never both. |
| `item`                                    | item id         | none    | The dropped item a push converts, as `namespace:name`, `namespace:name:meta` or `namespace:name:*` for every meta.                                                                                                     |
| `becomes`                                 | block id/object | none    | Required. For a `block`, what it lands as, as `namespace:name` or `namespace:name:meta`. For an `item`, an object with the `item` and `count` keys of [Explosion conversions](#explosion-conversions).                 |
| `minHarvestLevel`                         | number          | none    | `block` entries only. The pushed block must need at least this harvest level.                                                                                                                                          |
| `maxPerPush`                              | number          | `0`     | The most conversions this entry makes in one push. `0` is no limit.                                                                                                                                                    |
| `when`                                    | object          | none    | The keys of a card's [When](08-game-modes.md#when), checked where the pushed block lands.                                                                                                                              |
| `script`, `scriptFile`, `args`, `include` | as usual        | none    | [Scripts in any definition](09-control-1.md#scripts-in-any-definition). A true value converts; `false` or a failure leaves things as they are, and a failure logs one line.                                            |
| `requires`                                | list            | none    | Pack ids that must all be loaded for the entry to apply.                                                                                                                                                               |

`item` entries and entries with `maxPerPush`, `when` or a script run on the server only, so a client sees the old block move and the new one once it lands.

Only a push converts: a sticky piston pulling a block back leaves it as it is. A rule with a meta wins over a rule for the whole block, and when two entries name the same block, the one read last wins. Blocks the piston breaks instead of moving, such as flowers, are not converted, and a dropped item converts only through an `item` entry. The block shows its new look while it moves, and a world saved in the middle of a push keeps the new block. On a server whose players do not have the pack, they see the old block move and the new one once it lands. Every reload starts from no rules, so taking a file out stops the conversion. A load logs `Loaded N piston conversion(s)`.

## Item conversions in the world

*crafting, loot and trade*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

A dropped item turns into another item, either after lying in a fluid for a while or once fire damages it. Each file holds one conversion.

An `item_in_fluid` file:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

An `item_in_fluid` file with several inputs:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

A `burn_conversions` file:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Key                                       | Type       | Default    | What it does                                                                                                                                                                                                                                       |
| ----------------------------------------- | ---------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | item id    | none       | The dropped item that converts, as `namespace:name`, `namespace:name:meta`, or `namespace:name:*` for every meta. An unknown item logs one line naming the file and the id, and the file is skipped. Required unless `inputs` is given.            |
| `inputs`                                  | list       | none       | `item_in_fluid` only, in place of `item`. Objects with `item`, `count` (`1`) and `consume` (`true`: the items are used up; `false`: they only have to be there). All must lie in the same block space.                                             |
| `fluid`                                   | fluid name | none       | `item_in_fluid` only, required. The fluid the item must lie in: `water`, `lava`, a Forge fluid's name or its block's id. Still and flowing fluid count alike. A name that matches no placeable fluid skips the file.                               |
| `fluidConsume`                            | boolean    | `false`    | `item_in_fluid` only. `true`: the fluid block is removed by the conversion.                                                                                                                                                                        |
| `ticks`                                   | number     | `20` / `0` | In `item_in_fluid`, how many game ticks (20 a second) the item must stay in the fluid; leaving it starts the count over. In `burn_conversions`, how long the item must take fire damage before it converts, `0` at once; it is unharmed meanwhile. |
| `becomes`                                 | object     | none       | Required. What the item turns into, with the keys below.                                                                                                                                                                                           |
| `when`                                    | object     | none       | The keys of a card's [When](08-game-modes.md#when), checked where the item lies.                                                                                                                                                                   |
| `script`, `scriptFile`, `args`, `include` | as usual   | none       | [Scripts in any definition](09-control-1.md#scripts-in-any-definition). The script sees the dropped item as `entity`. A true value converts; `false` or a failure leaves it as it is, and a failure logs one line.                                 |
| `requires`                                | list       | none       | Pack ids that must all be loaded for the file to apply.                                                                                                                                                                                            |

| `becomes` key | Type     | Default | What it does                                                                                                                       |
| ------------- | -------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | item id  | none    | The result, as `namespace:name` or `namespace:name:meta`, with NBT in braces after it if needed. Optional with `block` or `fluid`. |
| `count`       | number   | `1`     | How many results each input item, or each set of `inputs`, gives.                                                                  |
| `block`       | block id | none    | `item_in_fluid` only. The block that takes the fluid's place. Not together with `fluid`.                                           |
| `fluid`       | fluid    | none    | `item_in_fluid` only. The fluid that takes the fluid's place. Not together with `block`.                                           |

With `block`, `fluid` or `fluidConsume`, one conversion happens at a time and takes one of each input, or `count` of each in `inputs`.

Every item in a dropped stack converts: 16 sand with `count` 2 give 32 clay balls. The result takes the dropped item's place, and whatever does not fit in one stack drops beside it as more stacks. When two files convert the same item (in the same fluid), the first one read wins.

A burn conversion happens on any fire damage: lava, a fire block, a burning fluid, or an item already on fire. The result does not burn. It lies in the lava or fire unharmed until it is picked up or despawns, or until its chunk unloads; after that it burns like any other item. An item fire cannot hurt (one with `fireResistant`) never burn-converts, since neither lava nor a fire block damages it.

Lava destroys an item within two ticks, so an `item_in_fluid` file for `lava` needs `ticks` 1, an input with `fireResistant`, or a burn conversion instead.

Time spent in a fluid is not saved: an item whose chunk unloads before it converts starts counting again. Both folders are read again on every reload.

## Explosion conversions

*crafting, loot and trade*

`<namespace>/explosion_conversions/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Turns a block or a dropped item into another one when an explosion catches it. A file holds one object or a list of objects, each with either a `block` or an `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Key                                       | Type            | Default | What it does                                                                                                                                                                                                                   |
| ----------------------------------------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`                                   | block id        | none    | A block the explosion would break. `namespace:name` covers every kind of that block; `namespace:name:meta` covers that meta only. An unknown block logs a line and skips the entry. Give either `block` or `item`, never both. |
| `item`                                    | item id         | none    | A dropped item the explosion catches, as `namespace:name`, `namespace:name:meta` or `namespace:name:*` for every meta. An unknown item logs a line and skips the entry.                                                        |
| `becomes`                                 | block id/object | none    | Required. For a `block`, the block that stays in its place, as `namespace:name` or `namespace:name:meta`. For an `item`, an object with the keys below.                                                                        |
| `chance`                                  | number          | `1.0`   | 0 to 1. The chance each caught block or dropped stack converts.                                                                                                                                                                |
| `when`                                    | object          | none    | The keys of a card's [When](08-game-modes.md#when), checked at the block or item.                                                                                                                                              |
| `script`, `scriptFile`, `args`, `include` | as usual        | none    | [Scripts in any definition](09-control-1.md#scripts-in-any-definition). A true value converts; `false` or a failure leaves things as they are, and a failure logs one line. An item entry's script sees the item as `entity`.  |
| `requires`                                | list            | none    | Pack ids that must all be loaded for the entry to apply.                                                                                                                                                                       |

| `becomes` key | Type    | Default | What it does                                                                                     |
| ------------- | ------- | ------- | ------------------------------------------------------------------------------------------------ |
| `item`        | item id | none    | The result, as `namespace:name` or `namespace:name:meta`, with NBT in braces after it if needed. |
| `count`       | number  | `1`     | How many results each input item gives.                                                          |

A converted block is not broken and drops nothing: it becomes the new block where it stood. A rule with a meta wins over a rule for the whole block, and when two entries name the same block, the one read last wins. A converted item takes the dropped item's place and the blast does not hurt it. Every item in a stack converts, and whatever does not fit in one stack drops beside it as more stacks. When two entries name the same item, the first one read wins. Only explosions on the server convert. Every reload starts from no rules, so taking a file out stops the conversion. A load logs `Loaded N explosion conversion(s)`.

---

## Loot injections

*crafting, loot and trade*

`<namespace>/loot_injections/*.json`

A file here adds pools to loot tables that already exist, whether vanilla's or a mod's, without replacing them the way a file in `loot_tables/` does. The file name is yours to choose, only the folder is read, and several files stack. An injected pool is added after the removals of [Loot removals](#loot-removals) have run, so a removal never takes it out.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Key          | Required                          | Value                     | Default | What it does                                                                                                                                                                                                                                                                                            |
| ------------ | --------------------------------- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                                | list of strings           | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                |
| `target`     | yes, unless `targetType` is given | string or list of strings | none    | The tables the file adds to. Each word is a table id (a bare name gets `minecraft:`), `@namespace` for every table of that namespace, or `/regex/`, which must match the whole `namespace:path`                                                                                                         |
| `targetType` | yes, unless `target` is given     | string                    | none    | Narrows the tables by kind: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) or `fishing` (`gameplay/fishing`). With `target` too, both must match. `gift`, `barter` and `archaeology` are accepted and match nothing on this version, with a warning. Any other value ignores the file |
| `pools`      | yes                               | list of loot pool objects | none    | Ordinary loot table pools, written as in a file in `loot_tables/`. Each is added to every table the file targets. Give every injected pool its own `name`, since a pool whose name is already in the table is logged and skipped                                                                        |
| `where`      | no                                | object                    | none    | `dimensions`, `environments`, `seasons`, `biomes` and `structures`. Added as a condition to every pool of the file, so the pool rolls only in that place. Absent means everywhere                                                                                                                       |

Any loot table can also use RDPL's own script condition and script function, in an injected pool or anywhere else.

The `rdpl:script` condition takes the keys of a card's [When](08-game-modes.md#when) and the script keys, written directly in the condition. The player is the killer, otherwise the looted mob is judged, otherwise the position. An error counts as false.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

The `rdpl:script` function runs a script on the dropped stack. It sees `item`, `entity` (the looted mob), `player` (the killer), `pos` and `rdpl`. An item stack it returns replaces the drop; `false`, `null` or a failure keeps it. It needs `script` or `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Both take [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

- Set `lootInjections` in the config to `false` to turn the folder off. Loot tables are server data, so the server alone is enough.
- The `target` and `targetType` keys work the same way in [Loot removals](#loot-removals).

## Loot removals

*crafting, loot and trade*

`<namespace>/loot_removals/*.json`

A file here edits a loot table that already exists, whether vanilla's or a mod's: it takes entries out, changes their weight, count or item, adjusts a pool, or empties the table, without replacing the table the way a file in `loot_tables/` does. A file can name several tables with `target` and `targetType` (the same keys as in [Loot injections](#loot-injections)), and several files for the same table all apply.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Key          | Type                                                     | Meaning                                                                                                                                                                                                             |
| ------------ | -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | list of strings                                          | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                            |
| `target`     | string or list of strings                                | The tables the file edits: a table id (a bare name gets `minecraft:`), `@namespace` for every table of that namespace, or `/regex/` matched against the whole `namespace:path`. Needed unless `targetType` is given |
| `targetType` | string                                                   | `chest`, `block`, `entity` or `fishing`: only tables of that kind. With `target` too, both must match. `gift`, `barter` and `archaeology` match nothing on this version. Another value ignores the file             |
| `clear`      | boolean, default `false`                                 | `true`: removes every pool. The table stays, empty, and every other key is ignored. `false`: the pools are kept as written.                                                                                         |
| `entries`    | array of `{pool, entry}` or `{pool, item or entry, set}` | `{pool, entry}` removes the entry named `entry` from the pool named `pool`. An object with `set` edits entries instead, see below                                                                                   |
| `items`      | array of item ids or item objects                        | Removes every entry of that item, in every pool. An object tests the item more closely, see below.                                                                                                                  |
| `pools`      | array of objects                                         | Changes a pool in place, see below.                                                                                                                                                                                 |
| `replace`    | object, item id to item id                               | Every item entry of the first item, in every pool, gives the second instead. Weight, quality, functions, conditions and entry name stay.                                                                            |

An `items` object takes these keys, and an entry that tests none of them is ignored:

| Key                    | Value                        | What it tests                                                                                            |
| ---------------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------- |
| `id`                   | item id                      | The item is this one                                                                                     |
| `enchanted`, `damaged` | boolean                      | The stack is, or is not, enchanted or damaged                                                            |
| `nbt` or `component`   | object or NBT string         | The stack carries these tags. Both keys mean the same on this version, and giving both ignores the entry |
| `allOf`, `anyOf`       | non-empty list of item forms | Every one, or at least one, of the forms matches. A form is an item id or an object with these keys      |
| `not`                  | an item form                 | The form does not match                                                                                  |

An `entries` object with `set` changes the entries it finds and removes nothing. It needs exactly one of `item` (every item entry of that item) or `entry` (the entry of that name), and `pool` is optional, left out meaning every pool:

| Key (inside `set`) | Value                             | What it does                                                                                                                |
| ------------------ | --------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `weight`           | whole number, 0 to 1000000        | The entry's weight                                                                                                          |
| `quality`          | whole number, -1000000 to 1000000 | The entry's quality                                                                                                         |
| `count`            | number or `{min, max}`            | A `set_count` function added after the entry's own functions. An entry that is not an item entry ignores it, with a warning |

A `pools` object needs `pool` and at least one of the other keys:

| Key          | Value                   | What it does                                                      |
| ------------ | ----------------------- | ----------------------------------------------------------------- |
| `pool`       | pool name               | The pool to change, found the way `entries` finds it              |
| `rolls`      | number or `{min, max}`  | Replaces the pool's rolls                                         |
| `bonusRolls` | number or `{min, max}`  | Replaces the pool's bonus rolls                                   |
| `conditions` | list of loot conditions | Replaces every condition of the pool, so `[]` leaves it with none |
| `functions`  | list of loot functions  | Added after the functions of every item entry of the pool         |

- `pool` matches a pool's name first. When no pool has that name, `main` means the first pool and `pool<N>` the pool at index N, counting from 0.
- `entry` is the entry's name, which is its item id unless the table sets an `entryName`.
- A plain `items` id ignores an entry's functions, so it removes the entry whatever count, damage or NBT it would have given. An `items` object that tests `enchanted`, `damaged` or `nbt` can only be judged on the stack a table rolls, so it removes matching stacks from what the table gives instead of removing the entry.
- In one file the order is `entries` removals, `items`, `replace`, `entries` with `set`, then `pools`.
- Removals run before `loot_injections`, so an injected pool is never removed. A mod that adds to the table after RDPL keeps what it added.
- A pool, entry or item that matches nothing is a warning in `rdpl.log`, so a pack keeps working after a mod is dropped.
- Set `lootRemovals` in the config to `false` to turn them off. Loot tables are server data, so the server alone is enough.
- To take an item out of a mob's drops by what the mob wore or held, use [Mob drops](#mob-drops): equipment is dropped outside the loot table, so `items` here cannot reach it.

## Modern loot table names

*crafting, loot and trade*

Loot tables written for newer Minecraft versions use names that 1.12.2 does not have. RDPL registers nine of them, so such a table, or a pool in a `loot_tables/`, `loot_injections/` or `loot_removals/` file, reads as written. The names are used the way the newer version uses them: conditions by `condition`, entries by `type`, functions by `function`, and entity properties inside `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Conditions:

| Name             | Key                                          | Value                                | What it does                                                                                                                                                                                                                                                                                                                                                             |
| ---------------- | -------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `any_of`         | `terms`                                      | list of conditions                   | Met when at least one term is met                                                                                                                                                                                                                                                                                                                                        |
| `all_of`         | `terms`                                      | list of conditions                   | Met when every term is met                                                                                                                                                                                                                                                                                                                                               |
| `inverted`       | `term`                                       | one condition                        | Met when the term is not                                                                                                                                                                                                                                                                                                                                                 |
| `weather_check`  | `raining`, `thundering`                      | boolean each, both optional          | Met when the world's rain and thunder are as given. A key left out is not checked                                                                                                                                                                                                                                                                                        |
| `time_check`     | `value`, `period`                            | number or `{min, max}`; whole number | Met when the world time is in `value`. With a `period` above 0 the time is first taken modulo that period, so `24000` makes it the time of day                                                                                                                                                                                                                           |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | whole numbers, default `0`; object   | Checks the block at the looted entity's position, or the killer's when there is none, moved by the offsets. Never met when there is neither. `predicate.light.light` is a number or `{min, max}` the light level must be in, and `predicate.fluid.fluids` a list of fluid names, one of which the block must hold. Another `predicate` member is ignored, with a warning |

Entity properties, written inside the `properties` of an `entity_properties` condition:

| Name       | Value                                               | What it does                                                                                                                                           |
| ---------- | --------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `distance` | object with `x`, `y`, `z`, `horizontal`, `absolute` | Met when the distance from the looted entity to the entity being tested fits. Never met when the table has no looted entity                            |
| `slots`    | object of slot name to item predicate               | Met when, for every name given, at least one slot of that name holds an item matching the predicate. An unknown slot name makes the table fail to read |

The slot names are `weapon` (the same as `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` to `hotbar.8`, `inventory.0` to `inventory.26`, `enderchest.0` to `enderchest.26`, `villager.0` to `villager.7`, `horse.saddle` and `horse.0` to `horse.14`. A `*` ending a name (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) means any slot of that group.

Entries, written as `type` with or without `minecraft:`:

| Name           | Keys                                                       | What it does                                                                  |
| -------------- | ---------------------------------------------------------- | ----------------------------------------------------------------------------- |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Offers the first child whose conditions are met and none after it             |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Offers the children in order up to the first one whose conditions are not met |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Offers every child whose conditions are met                                   |

What a composite entry offers is rolled by the pool like its other entries: one pick per roll, by weight, among everything offered. `weight` defaults to `1` and `quality` to `0`. The entry's own `conditions` must be met first, and children may be composite entries too.

Function:

| Name              | Key       | Value                           | What it does                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | --------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `toggle_tooltips` | `toggles` | object of tooltip id to boolean | `true` shows that part of the item's tooltip, `false` hides it, by changing the item's `HideFlags`. The ids are `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, and `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, which share one flag. Another id is ignored, with a warning |

## Breeding foods

*animals*

`<namespace>/breeding/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Key          | Required | Value                | Default | What it does                                                       |
| ------------ | -------- | -------------------- | ------- | ------------------------------------------------------------------ |
| `entity`     | yes      | entity registry name | none    | The animal, by its exact registry name. Subclasses are not matched |
| `items`      | yes      | list of item names   | none    | The foods. An item name may end in `:meta`                         |
| `temptSpeed` | no       | number               | `1.0`   | How fast the animal follows a player holding one of these items    |

These are added to what the animal already accepts. They feed the animal the way its own food does: right click puts an adult in love and speeds up a baby. Horses, donkeys, mules and llamas must be tame and grown, as with a golden carrot, and the food does not heal or grow a foal. An animal that already follows its own food (pig, chicken, cow, sheep, mooshroom, rabbit, ocelot) follows a player holding these items too, at `temptSpeed`; others do not start following. A modded animal works by its id unless its own class decides its food itself.

## Mob drops

*crafting, loot and trade*

`<namespace>/mob_drops/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A file takes named items out of what the listed mobs drop when they die, however they came to drop it (a loot table or worn and held equipment), and adds stacks to it. A rule can depend on what the killer holds, on the kind of damage that killed the mob, and on whether the mob already dropped an item. Without a file nothing is stripped or added.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

An add can also depend on the killing player and scale with Looting:

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

A second file gives a wither skeleton its own head, unless it already dropped one:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

A file can swap one drop for another, and an add can depend on a drop already there, give experience, or ask for the killer's luck:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

A mob file can judge the mob with a `when` script, and an add can run a script of its own with an argument:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Key                                                                                                            | Required                 | Value                                                           | Default | What it does                                                                                                                                                                                                                                                            |
| -------------------------------------------------------------------------------------------------------------- | ------------------------ | --------------------------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | no                       | list of strings                                                 | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                |
| `entities`                                                                                                     | yes                      | list of entity names, kinds, teams or tags                      | none    | The mobs the file applies to, vanilla or from any mod: ids, a kind (`#monster`, `#creature`, `#ambient`, `#water_creature`, or `#skeleton` for every kind of skeleton), `team:<team>` for members of a scoreboard team, `tag:<tag>` for entities with that command tag. |
| `includeVariants`                                                                                              | no                       | boolean                                                         | `false` | `true`: an entity variant also counts as the entity it is based on, so a variant of `minecraft:zombie` takes the rule listed for the zombie. `false`: only the exact id counts                                                                                          |
| `strip`                                                                                                        | no                       | list of item ids (`id:meta`), or `#` and an ore dictionary name | none    | Removed from the drops of those mobs                                                                                                                                                                                                                                    |
| `stripTagged`                                                                                                  | no                       | boolean                                                         | `false` | `true`: a stack carrying NBT other than damage (enchanted, named) is removed from the drops, as `strip` does. `false`: it is kept                                                                                                                                       |
| `replace`                                                                                                      | no                       | object, item to item                                            | none    | Each drop of the first item (`id` or `id:meta`; with no meta any meta matches) becomes the second item, keeping its count. When the new item has subtypes the drop's meta is kept too. Runs after `strip` and before `adds`. A file with `replace` alone is valid       |
| `except`                                                                                                       | no                       | list of entity names, kinds, teams or tags                      | none    | Mobs the file leaves alone even when `entities` names them, in the same forms                                                                                                                                                                                           |
| `adds`                                                                                                         | no                       | list of objects                                                 | none    | Stacks added to the drops, in order                                                                                                                                                                                                                                     |
| `adds[].item`                                                                                                  | yes, unless `experience` | item id, `id:meta`                                              | none    | What is added                                                                                                                                                                                                                                                           |
| `adds[].count`                                                                                                 | no                       | int, or `{min, max}`                                            | `1`     | The stack size                                                                                                                                                                                                                                                          |
| `adds[].chance`                                                                                                | no                       | float 0 to 1                                                    | `1.0`   | Rolled once per kill                                                                                                                                                                                                                                                    |
| `adds[].killerHolds`                                                                                           | no                       | list of item ids or `#` ore dictionary names                    | none    | The killer's main hand holds one of these                                                                                                                                                                                                                               |
| `adds[].damageTypes`                                                                                           | no                       | list of damage source names                                     | none    | The damage that killed the mob is one of these. Firework damage is `fireworks`, instant damage and instant health on undead `magic`                                                                                                                                     |
| `adds[].requireAll`                                                                                            | no                       | boolean                                                         | `false` | With `false` either `killerHolds` or `damageTypes` is enough; with `true` both are needed. With neither given the add always applies                                                                                                                                    |
| `adds[].unlessDropped`                                                                                         | no                       | list of item ids (`id:meta`; with no meta any meta matches)     | none    | The add is skipped when the drops, earlier adds included, already hold one of these                                                                                                                                                                                     |
| `adds[].ifDropped`                                                                                             | no                       | list of item ids (`id:meta`; with no meta any meta matches)     | none    | The add applies only when the drops, earlier adds included, hold at least one of these                                                                                                                                                                                  |
| `adds[].experience`                                                                                            | no                       | number or `low-high`                                            | none    | Experience orbs spawned at the mob when the add applies, rolled evenly within the range. With no `item`, the add gives only the experience. `chance`, the kill conditions and `runs` apply as for an item. `count` and `looting` change only the item                   |
| `when`                                                                                                         | no                       | object                                                          | none    | Judges the mob where it stands: the world keys as for `where`, plus `script`, which sees the mob as `entity`. Keys that need a player, such as `advancement` or a standing, are not checked for a mob. A mob that fails it is skipped by the file                       |
| `ranks`                                                                                                        | no                       | list of rank names                                              | any     | The file applies only to a mob of one of these [ranks](05-creatures-and-hazards-1.md#mob-ranks). Absent means every mob, ranked or not                                                                                                                                  |
| `where`                                                                                                        | no                       | object                                                          | none    | `dimensions`, `environments`, `seasons`, `biomes` and `structures`, checked at the mob. Absent means everywhere. Also allowed in an add                                                                                                                                 |
| `adds[].killerWears`                                                                                           | no                       | list of item ids or `#` ore dictionary names                    | none    | The killer, a player, wears one of these in an armor slot or a Baubles slot. Added to `killerHolds`: both must hold                                                                                                                                                     |
| `adds[].advancement`                                                                                           | no                       | `namespace:path`                                                | none    | The add applies only when a player killed the mob and has this advancement                                                                                                                                                                                              |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                       | as in a recipe lock                                             | none    | The standing the killing player needs, checked as for a recipe lock. A kill by anything but a player never meets one                                                                                                                                                    |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | no                       | float                                                           | none    | The killing player's Luck attribute must be at least, or at most, this value. A kill by anything but a player never meets one                                                                                                                                           |
| `adds[].runs`                                                                                                  | no                       | function id                                                     | none    | A function run each time the add applies, as the killing player, or at the mob when no player killed it                                                                                                                                                                 |
| `script`, `scriptFile`, `args`, `include`                                                                      | no                       | as usual                                                        | none    | A script for the whole file, run after the strips and adds: [Scripts in any definition](09-control-1.md#scripts-in-any-definition)                                                                                                                                      |
| `adds[].script`                                                                                                | no                       | text                                                            | none    | Inline script text in place of `adds[].scriptFile`, never both. It sees `entity`, the mob, with `drops` beside it. Returning `"cancel"` clears the mob's drops                                                                                                          |
| `adds[].scriptFile`                                                                                            | no                       | `scripts/<name>.js`                                             | none    | A script file run the same way as `adds[].script`, in place of it                                                                                                                                                                                                       |
| `adds[].args`                                                                                                  | no                       | object                                                          | none    | The values the script reads as `args`. A value that is not an object is logged and ignored                                                                                                                                                                              |
| `adds[].include`                                                                                               | no                       | `scripts/<name>.js` or a list of them                           | none    | Script files that run first, in the same scope as the script                                                                                                                                                                                                            |
| `adds[].looting`                                                                                               | no                       | int                                                             | `0`     | Extra items added for each level of Looting on the killer's weapon                                                                                                                                                                                                      |
| `adds[].playerOnly`                                                                                            | no                       | boolean                                                         | `false` | `true`: the add applies only when a player killed the mob, so a kill by `/kill`, fire or another mob adds nothing                                                                                                                                                       |

- Equipment drops only when a player killed the mob or the drop chance of the slot is above 1, so a pack that strips a skeleton's sword also sees it gone only then.
- Strips run first, then the adds in order, after the mob's own drops and after rank drops.
- A file can also carry a `script` or `scriptFile` of its own, which runs after the strips and adds. A script there that returns `"cancel"` clears all of that mob's drops. The whole script contract is in [Scripts in any definition](09-control-1.md#scripts-in-any-definition).
- Set `mobDrops` in the config to `false` to turn the folder off. Drops are server data, so the server alone is enough.

## Player loot

*crafting, loot and trade*

`<namespace>/player_loot/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

Vanilla 1.12 gives players no loot table — death drops only the inventory, and there is no table name a pack could override. RDPL adds one, rolled when a player dies:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

An entry can be a script alone, with no table, and it gets its arguments and includes like any other script:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Key                   | Required          | Value                                 | Default | What it does                                                                                                                                                               |
| --------------------- | ----------------- | ------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`            | no                | list of strings                       | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                   |
| `table`               | no, with a script | table name                            |         | The loot table rolled when a player dies                                                                                                                                   |
| `mode`                | no                | `add` or `replace`                    | `add`   | Whether the table's items join the inventory or take its place                                                                                                             |
| `rollOnKeepInventory` | no                | boolean                               | `false` | Whether the table is rolled at all on a death that kept the inventory: `true` it is rolled, `false` it is not                                                              |
| `script`              | no                | text                                  | none    | Inline script text in place of `scriptFile`, never both. It sees the dying player as `entity`, with `drops` beside it. Returning `"cancel"` clears the drops of that death |
| `scriptFile`          | no                | `scripts/<name>.js`                   | none    | A script file run the same way as `script`, in place of it                                                                                                                 |
| `args`                | no                | object                                | none    | The values the script reads as `args`. A value that is not an object is logged and ignored                                                                                 |
| `include`             | no                | `scripts/<name>.js` or a list of them | none    | Script files that run first, in the same scope as the script                                                                                                               |
| `when`                | no                | object                                | none    | Judges the dying player: the same keys as a card's `when`, plus `script`, which sees the dying player as `player`. Holds the entry back when it fails                      |
| `dropLoose`           | no                | boolean                               | `false` | Whether the items are put on the ground directly instead of joining the death drops: `true` they are put there, `false` they join the death drops                          |
| `where`               | no                | object                                | none    | `dimensions`, `environments`, `seasons`, `biomes` and `structures` as for the `rdpl:where` condition below, checked where the player died. Absent means everywhere         |

`add` drops the table's items alongside the inventory — use it for kill bounties. `replace` discards the inventory and drops only what the table rolls. A `replace` entry never discards a [soulbound](#soulbound-items) item.

With `rollOnKeepInventory` set to `false`, deaths under `keepInventory` (and spectator deaths, which always keep the inventory) roll nothing. Turning it on keeps deaths costly on keep-inventory worlds.

Multiple files stack, each evaluated on its own terms. If any applicable entry is `replace`, the inventory is cleared once before rolling, so an `add` entry alongside it still lands.

The table is an ordinary loot table looked up by name: it can live in the pack at `loot_tables/entities/player.json`, be any vanilla or mod table, and be reached by `loot_injections`. Loot context: the dying player is the looted entity, the killer (if any) is the killing player, and the damage source is set — `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` and `quality` all behave normally.

One loot function is RDPL's own, usable in any table with a looted entity: `rdpl:killed_name` names the dropped item after the victim. `format` shapes the display name (`%s` is the victim, default just the name), and `tag` instead writes the plain name into an NBT string key for items that read it themselves.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

Two loot conditions are RDPL's own, usable in any pool or entry of any table:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

A `loot_injections` file, a `block_drops` file, a `mob_drops` file and a `player_loot` file also take a `where` object with the same keys, so the injected pool or the rule applies only in that place; with no `where` it applies everywhere, as before.

| Condition       | Keys                                                                                                                   | What it does                                                                                                                                                                                                                                          |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Holds when the player of the loot context meets the standing, checked as for a recipe lock: the killer when a player killed the looted entity, otherwise the player the table is rolled for, such as the one opening a chest. With no player it fails |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Holds when the place of the loot context is within every key given. The place is the looted entity, otherwise the player; with neither, a key that needs a position fails and `dimensions` and `seasons` are still checked                            |

A script entry runs after its table, if it has one, and a script that returns `"cancel"` clears the drops of that death, the same as on a mob drop. The whole script contract is in [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

**Grave mods.** Rolled items join the ordinary death drops before any grave mod reads them, so they end up in the grave with everything else (`replace` puts the table's contents in the grave instead of the inventory). Holds for Gravestone, GraveStone Mod, Corail Tombstone and anything else that works from the death's drop list. No setup required.

`dropLoose` bypasses the drop list entirely: the items are placed in the world directly, so grave mods never see them — the inventory goes in the grave, the table's items lie on the ground for the killer. Use it for spoils that belong to the killer rather than the victim's grave. Without a grave mod it changes little. Caveat: the items exist before anything downstream could cancel the drops, so entries that must not survive a canceled death should leave it off.

Set `playerLoot` in the `data` config category to `false` to turn the folder off entirely.

## Soulbound items

*crafting, loot and trade*

`<namespace>/soulbound/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file makes one mark, by an enchantment, a list of items or a boolean in the stack's own tag, so exactly one of `enchantment`, `items` and `nbt` goes in each file. A file with none of them, or with more than one, is logged and skipped.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Key                                                                         | Required     | Value                  | Default                                      | What it does                                                                                                                                                                                                                                               |
| --------------------------------------------------------------------------- | ------------ | ---------------------- | -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                  | no           | list of strings        | none                                         | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                   |
| `enchantment`                                                               | one of three | enchantment id         |                                              | Any registered enchantment: a pack one, vanilla or another mod's. A stack with level 1 or more is marked. An unknown id is logged once and the file skipped at use time                                                                                    |
| `items`                                                                     | one of three | list of item ids       |                                              | Marked whatever its tags. On 1.12.2, `:meta` and `:*` work after the id, as in `tooltips`                                                                                                                                                                  |
| `nbt`                                                                       | one of three | tag name               |                                              | Marked when the stack's own root tag holds that boolean as true                                                                                                                                                                                            |
| `loseChance`                                                                | no           | 0 to 1                 | `0`                                          | Chance per death that the mark goes: one level for `enchantment` (the last level removes the enchantment), the flag for `nbt`. `items` marks cannot be lost, so the key is ignored there with a log line. 0 never, 1 always, nothing in between is rounded |
| `rollOnKeepInventory`                                                       | no           | boolean                | `false`                                      | Whether the chance is rolled on a death that kept the inventory (keepInventory rule or spectator): `true` rolls it, `false` skips it. Same name and default as `player_loot`                                                                               |
| `graves`                                                                    | no           | `player` or `grave`    | `player`                                     | `player`: the item never reaches the drop list, so no grave mod sees it. `grave`: it travels with the drops; a grave mod that takes or removes it keeps it, otherwise it returns to the player                                                             |
| `loseFirst`                                                                 | no           | boolean                | `false`                                      | `false`: the item returns this death and comes back without the lost mark. `true`: the roll comes first and an item that lost its whole mark drops like any other item                                                                                     |
| `keepVanishing`                                                             | no           | boolean                | `false`                                      | `false`: an item with Curse of Vanishing still vanishes, as in vanilla. `true`: the mark wins                                                                                                                                                              |
| `tooltip`                                                                   | no           | lang key or plain text | `rdpl.tooltip.soulbound` (reads "Soulbound") | The line shown. An empty string shows none. A lang key when a loaded lang file has it, plain text otherwise, as `tooltips` does                                                                                                                            |
| `advancement`                                                               | no           | `namespace:path`       | none                                         | The advancement the dying player needs for this mark to keep anything. Without it the mark does not apply to that player                                                                                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no           | as in a recipe lock    | none                                         | The standing the dying player needs for this mark to keep anything, checked as for a recipe lock. `tag` takes one name or a list. A mark that does not apply to the player marks nothing on that death                                                     |
| `baubles`                                                                   | no           | boolean                | `false`                                      | `true`: a marked item worn in a Baubles slot is kept too, and returns to the same slot at respawn when it is free. Needs Baubles; the key does nothing without it                                                                                          |

Several marks on one stack: it is marked when any entry matches. `graves` is `player` if any matching entry says so. Each matching `enchantment` or `nbt` entry rolls its own chance. One tooltip line shows for each distinct non-empty `tooltip` of the matching entries.

**On death.** With `graves` set to `player`, the default, a marked item is taken out of the inventory at the start of the death, before any grave mod or the drop list sees it, and returns to the player at respawn. If another mod cancels the death, as a totem-like effect does, the items go back into the inventory.

**Losing the mark.** With `loseFirst` set to `false`, a lost mark still keeps the item for that death, and the item comes back without the mark. With `loseFirst` set to `true`, the roll comes first, and an item that loses its whole mark drops like any other item.

**Graves.** With `graves` set to `grave`, marked items join the drops with everything else. Items a grave mod takes stay with it, and the rest return to the player at respawn.

**keepInventory and spectators.** Vanilla keeps everything on a keepInventory death and on a spectator death, so nothing is moved. A mark is rolled on such a death only when `rollOnKeepInventory` is true.

**Replace.** A `replace` entry in [Player loot](#player-loot) never discards a soulbound item.

**Curse of Vanishing.** Vanilla destroys a cursed item when the player dies, before any drops exist. So an item with that curse always takes player mode when `keepVanishing` is true, whatever `graves` says. With `keepVanishing` false it vanishes as in vanilla.

**Conditions.** A mark with `advancement` or a standing key is checked against the dying player at each step of the death. The tooltip checks the player holding the stack, and it checks the advancement and the scoreboard rows as the client knows them. Scoreboard tags are not sent to a client, so a mark gated by `tag` shows no tooltip line there, though the server still keeps the item.

**What it does not reach.** Items outside the vanilla inventory are reached only in Baubles slots, and only by a mark with `baubles` set to `true`.

**Config.** Set `soulbound` in the `data` config category to `false` to turn the folder off: no file is read, nothing is kept and no tooltip shows. The tooltip is also off when `vanillaClients` is `true`, and it needs the mod on the client. Marking works on a server alone with vanilla clients.

## Food variety

*crafting, loot and trade*

`<namespace>/diets/*.json`

The file name is yours to choose, only the folder is read, and only one file counts: when several exist, the first one loaded is used and the others are logged and ignored.

Normally a food feeds the same however often you eat it. A file here makes a food that is already among a player's recent meals feed less, and a varied diet feed more. Without a file nothing changes and nothing is tracked.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Key           | Required | Value                                 | Default | What it does                                                                                                                                                                                                                                                                                                                                                                              |
| ------------- | -------- | ------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | no       | int ≥ 1                               | `10`    | How many meals each player remembers, the oldest forgotten first                                                                                                                                                                                                                                                                                                                          |
| `repeat`      | no       | list of float ≥ 0                     | `[1.0]` | The multiplier for the 1st, 2nd, 3rd time the same food is among the remembered meals; the last entry repeats                                                                                                                                                                                                                                                                             |
| `variety`     | no       | list of objects                       | none    | Each object has `distinct` (int ≥ 1) and `multiplier` (float ≥ 0): once the remembered meals hold that many different foods, the gain is multiplied by `multiplier`                                                                                                                                                                                                                       |
| `groups`      | no       | list of text                          | none    | Item ids or `#ore` names; a food matching an entry is counted as that entry, so one ore name is one food; the first match wins                                                                                                                                                                                                                                                            |
| `exempt`      | no       | list of text                          | none    | Item ids or `#ore` names; a food matching an entry is left alone: not remembered, not counted, and its gain is never changed. Wins over `groups`                                                                                                                                                                                                                                          |
| `effects`     | no       | list of objects                       | none    | Inside a `variety` object: potion effects given after each meal while that tier is the highest the player has reached. Each has `potion`, `duration` in ticks (default `1200`), `amplifier`, `ambient` and `showParticles` (default `false`)                                                                                                                                              |
| `runs`        | no       | function id                           | none    | Inside a `variety` object: a function run as the player on the meal that lifts them into that tier from below, once per crossing                                                                                                                                                                                                                                                          |
| `script`      | no       | text                                  | none    | Inside a `variety` object: inline script text, run with `runs` on the same meal, once per crossing. Never with `scriptFile` in the same tier                                                                                                                                                                                                                                              |
| `scriptFile`  | no       | `scripts/<name>.js`                   | none    | Inside a `variety` object: a script file run the same way as `script`                                                                                                                                                                                                                                                                                                                     |
| `args`        | no       | object                                | none    | Inside a `variety` object: the values the script reads as `args`. A value that is not an object is logged and ignored                                                                                                                                                                                                                                                                     |
| `include`     | no       | `scripts/<name>.js` or a list of them | none    | Inside a `variety` object: script files that run first, in the same scope as the script                                                                                                                                                                                                                                                                                                   |
| `keepOnDeath` | no       | object                                | none    | After a death respawn the new player gets the old player's hunger and saturation, each held to the `hunger` and `saturation` range, a `[min, max]` pair within 0 to 20 that defaults to `[0, 20]`. Without the key vanilla's reset stays. A file holding only this key is not a diet file: it sets no diet and does not count as the one diet file. The first file that sets the key wins |
| `tooltip`     | no       | true or false                         | `false` | `true`: every food item shows one more line in its tooltip: whether the player has ever eaten it, never eaten it, or it does not count. `false`: food tooltips are left as they are. Needs the pack on the client too                                                                                                                                                                     |
| `messages`    | no       | object                                | —       | Action-bar line after a meal: `repeat` when the repeat multiplier is below 1, `variety` when above 1; text, lang key or `""`; defaults `rdpl.diet.*`                                                                                                                                                                                                                                      |
| `requires`    | no       | list of strings                       | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                                  |

A bad value logs one error naming the file and skips that file. A potion that does not exist is skipped when the effect is given. `runs` fires again if meals drop out of the memory, the player falls below the tier and climbs back to it. An `exempt` entry that matches nothing logs one warning naming the file and the entry and is skipped alone; the rest of the file loads.

Wherever a team or score condition is read, such as a card's `when`, a gate or an earned-hearts reward, `dietAtLeast` (int ≥ 1) works beside it: it holds while the remembered meals of the player hold at least that many different foods, with `groups` applied. Add `"dietCount": "lifetime"` beside it to count every different food the player has ever eaten instead of only the remembered meals; `"dietCount": "memory"` is the default and the old behavior. Without a Food variety file it is never met and the log gives one error.

When a player finishes eating, the hunger and saturation the food actually restored, after vanilla's own cap, are multiplied by one number: the `repeat` entry for how often the food is already among the remembered meals (not at all is the 1st entry), times the `variety` tier with the largest `distinct` the meals reach, wherever it stands in the file. `distinct` counts the different foods among the remembered meals including this one, after the list is trimmed to `memory`. The hunger gain is rounded to whole half drumsticks and the new hunger level stays between 0 and 20; saturation is scaled the same way and never rises above the new hunger level. With the example above, a second apple in a row restores half as much, and the fourth different food in the memory restores 1.25 times as much.

Every food counts, vanilla, from a mod or from a pack, including one set through `overrides`. A food that gives 1 or more hunger points is always remembered, even when the player is already full and nothing is restored, so a golden apple eaten at full hunger still counts. A food that gives no hunger points counts only when the meal raises hunger or saturation; potions and milk never count. Cake counts too, one slice per meal, as the food `minecraft:cake`, and so does a cake block from a mod that extends vanilla's; `groups` and `exempt` apply to it by its item. An item that is not a food, a cake or an override-made food never counts, whatever it restores. The `tooltip` line follows the same rule, so it shows on cake and on override-made foods and on nothing else. The meals are kept per player and survive death and restarts.

Besides the remembered meals, every player has a lifetime list: each different food the player has ever eaten, with `groups` and `exempt` applied, never trimmed by `memory`. It survives death and restarts. A player whose save predates the list gets it filled once from the remembered meals. The list is read only where a pack asks for it with `dietCount` `lifetime`, in a hearts reward or loss and in any `dietAtLeast`; `repeat` and `variety` always use the remembered meals.

A food with variants, such as the golden apple, counts each variant as its own food.

## Villagers and trades

*crafting, loot and trade*

`<namespace>/villagers/*.json`

The file's path is the profession's registry name, so `mypack/villagers/jeweller.json` registers `mypack:jeweller`, which a trade then names in `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Key             | Required | Value         | Default                     | What it does                                                          |
| --------------- | -------- | ------------- | --------------------------- | --------------------------------------------------------------------- |
| `careers`       | yes      | list of names | none                        | The careers this profession offers. A profession with none is refused |
| `texture`       | no       | texture path  | the vanilla villager        | How the villager looks                                                |
| `zombieTexture` | no       | texture path  | the vanilla zombie villager | How it looks once zombified                                           |

### Trades

*villagers and trades*

`<namespace>/trades/*.json`

The file name is yours to choose, only the folder is read, and several files stack.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Key            | Required | Value           | Default | What it does                            |
| -------------- | -------- | --------------- | ------- | --------------------------------------- |
| `profession`   | yes      | profession name |         | Whose trade this is                     |
| `career`       | yes      | career name     |         | Which career within it                  |
| `level`        | no       | int             | `1`     | Which trade tier it appears at          |
| `maxUses`      | no       | int             | `12`    | Times it can be used before locking     |
| `buy`          | yes      | stack           |         | What the villager asks for              |
| `buySecondary` | no       | stack           | none    | A second item asked for alongside `buy` |
| `sell`         | yes      | stack           |         | What the villager gives in return       |

A stack is `item` with `min` (`1`) and `max` (`min`), so a fixed price is just `min`. Add `nbt` to ask for or hand out a tagged stack:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Key    | Required | Value              | Default | What it does                                                                                                       |
| ------ | -------- | ------------------ | ------- | ------------------------------------------------------------------------------------------------------------------ |
| `item` | yes      | item name          |         | The item, as `mod:item` or `mod:item:meta`                                                                         |
| `min`  | no       | int                | `1`     | The count, or the lowest count                                                                                     |
| `max`  | no       | int                | `min`   | The highest count                                                                                                  |
| `nbt`  | no       | NBT text (`{...}`) | none    | The stack's tag. The same text may follow the item name instead, as `minecraft:potion{Potion:"minecraft:healing"}` |

Wherever a name is read as a stack, a `{...}` after it sets the stack's tag, and a gate, fuel or other check that compares stacks takes any stack holding at least those tags, so a plain stack of the item does not count. A name in a stack that no longer exists is looked up in the registry renames too.

A `clear` array beside `trades` removes the trades a career already has. A file may hold `clear` without `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Key                  | Required | Value           | Default | What it does                                                                                            |
| -------------------- | -------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------- |
| `clear`              | no       | array           | none    | The careers to empty, each an object                                                                    |
| `clear[].profession` | yes      | profession name |         | Whose trades to remove                                                                                  |
| `clear[].career`     | no       | career name     | all     | Which career within it; every career of the profession when left out                                    |
| `clear[].level`      | no       | `1` to `5`      | all     | Which trade tier to empty; every tier when left out                                                     |
| `clear[].requires`   | no       | list of mods    | none    | The entry only applies when these are loaded, like `requires` elsewhere                                 |
| `clear[].sells`      | no       | item selectors  | none    | Removes only the trades whose result item matches; the career's other trades stay                       |
| `clear[].buys`       | no       | item selectors  | none    | Removes only the trades with a price item matching in either price slot; the career's other trades stay |

`sells` and `buys` take a name or a list of them: `mod:item`, `mod:item:meta`, `mod:*` for a whole mod, `#oredictname` and `@tab:Label`. With both, a trade must match both to go. A clear with `sells` or `buys` removes the matching trades from the lists the career already has, within the `level` and `career` you give, and leaves the rest. A selector that matches no item logs one line naming the file and the selector, and that entry removes nothing.

Clearing removes the trades vanilla and other mods gave the career, once every mod has added its own, and before any trade in your pack is added. Trades a mod adds later, at server start, are not cleared. Villagers that already hold trades keep them. Clearing level 1 with nothing added leaves a villager that cannot trade. Pack trades now come after other mods' trades at the same level.

A trade can also depend on the player who opens the window. A player who fails a condition does not see the trade, and other players are unaffected. Several conditions must all hold, and they are checked each time the window opens.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Key                                    | Required | Value                          | Default | What it does                                                                                                                                                                                                                                        |
| -------------------------------------- | -------- | ------------------------------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | no       | `namespace:path`               | none    | Only a player who has this advancement sees the trade                                                                                                                                                                                               |
| `team`                                 | no       | team name                      | none    | Only a member of this scoreboard team sees the trade                                                                                                                                                                                                |
| `objective`, `scoreAtLeast`            | no       | text, int                      | none    | Only a player whose score in the objective is at least this value sees the trade. Both are needed, and a player with no score fails                                                                                                                 |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | no       | as in a recipe lock            | none    | `team` also takes a list. `notTeam` hides the trade from a member of these teams, `anyTeam` (`true`) needs the player on some team, `tag` needs every scoreboard tag given, and `scoreOf` set to `team` reads the row of the player's team          |
| `dimensions`                           | no       | list of dimension ids or names | none    | Only offered while the villager stands in one of these dimensions, by id or name, such as `-1` or `the_nether`                                                                                                                                      |
| `environments`                         | no       | list of environment names      | none    | Only offered while one of these environments is active at the villager's position. This is a condition on the trade; the `trades` list of an environment is a separate way to give a villager other trades                                          |
| `seasons`                              | no       | list of season names           | none    | Only offered while the villager's dimension is in one of these seasons                                                                                                                                                                              |
| `priceScale`                           | no       | object                         | none    | Multiplies the `buy` count by `clamp(1 + score * perPoint, min, max)`, rounded, at least 1 and at most the stack size. `objective` and `perPoint` are required, `min` defaults to `0.0` and `max` to `10.0`, and a player with no score counts as 0 |

`priceScale` changes `buy` only, never `buySecondary`. The game tells a conditional trade apart from the villager's other trades by its profession and its items (`buy`, `buySecondary` and `sell`, with their metadata), so give it items that no other trade of that profession uses. Two pack trades with the same items: the later one is skipped and logged. The same holds for conditional trades inside an environment's `trades`, which are compared within that environment only, so two environments may each carry a trade with the same items. Villagers whose trades were already generated keep them.

---

[Contents](../../HOWTO.md#english) · [← Previous](03-blocks-and-items-2.md) · [Next →](05-creatures-and-hazards-1.md)
