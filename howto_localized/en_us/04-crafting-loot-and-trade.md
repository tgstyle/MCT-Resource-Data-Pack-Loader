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
  "untag": ["minecraft:stick"]
}
```

| Key              | Required | Value                        | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | -------- | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `names`          | no       | list of block and item names | none    | What is disabled. Metadata as a third part, `"thermalfoundation:material:128"`, disables that one item, and `:*` every metadata. A name ending in `*` matches every name that starts with the rest. `"@tab:buildingBlocks"` matches every item in that creative tab, written with the tab's label as the case-sensitive text after `@tab:`; an unknown label logs an error that lists the known labels and matches nothing                                                                                                                 |
| `namespaces`     | no       | list of mod ids              | none    | Every block and item of the mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `oreDict`        | no       | list of ore dictionary names | none    | Every item registered under the name, and the name is left empty                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `hideOnly`       | no       | `true` or `false`            | `false` | `true` makes this file hide what it lists in JEI and HEI only. Those blocks and items stay craftable, placeable and usable                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `untag`          | no       | list of block and item names | none    | Takes the listed items off every ore dictionary name at once. They stay in play, unlike disabled ones. Names are written as in `names`                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hideCategories` | no       | list of JEI category ids     | none    | JEI recipe categories to hide, by the id JEI gives the category, such as `minecraft.smelting` for furnace recipes. Every listed category disappears from JEI and HEI, with its recipes. Read from every file, whatever `hideOnly` says, and it changes nothing for the game itself. An id no loaded plugin registers is logged as an error and the category is shown as before. It does nothing without JEI or HEI. A pack that hides categories without a disabled file does it in a [viewer file](10-other-mods.md#recipe-viewer-files). |
| `fluids`         | no       | list of fluid names          | none    | Every item that holds one of these fluids, such as a filled bucket, a tank item or a canister, is disabled like a listed item, so it cannot be used, placed or picked up and the fluid cannot be poured out of it. Names are 1.12.2 fluid names such as `lava`; one that is not a registered fluid is logged as an error                                                                                                                                                                                                                   |
| `dimensions`     | no       | list of dimensions           | none    | Limits what the file disables for use, placing, picking up and the sweep to these dimensions, by id such as `-1` or by name such as `the_nether`. Recipes, loot and trades stay disabled everywhere. A file without it disables everywhere                                                                                                                                                                                                                                                                                                 |
| `requires`       | no       | list of mod ids              | none    | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else                                                                                                                                                                                                                                                                                                                                                                                                                              |

A disabled block or item:

- is gone from every creative tab and the search tab, and hidden in JEI and HEI
- has no recipe that makes it or uses it: every crafting recipe with it as the output goes, and so does every crafting recipe with a slot only it can fill, along with every furnace recipe that smelts it or smelts into it. A slot that also takes something else keeps its recipe, and an ore dictionary slot simply loses it with the name
- is taken off every ore dictionary name
- is stripped from every loot roll, chests, mobs and fishing alike, from block drops and from villager trades, and a dropped stack of it vanishes
- cannot be placed, used, swung or picked up, and the stack in hand is deleted when a player tries
- is deleted wherever a stack of it turns up: from a player's inventory and ender chest at login and every second after, from any container when a player opens it, from chests and other inventories as their chunk loads, and from a pack ender store at login and whenever it is opened or reached by automation. The sweep also covers what mobs and entities hold, checked as they join the world or their chunk loads: item frames, armor stand and mob equipment, minecart chests, horse and villager inventories and pack entity storage, which also refuses to take a disabled stack from automation
- is removed from the world where it is placed: each block of it turns to air, its block entity with it, as its chunk loads and again once the chunk and its neighbors are populated, so a block that world generation decorates in is swept as well
- is never placed by a fluid reaction or a hardness `becomes` swap: a reaction or swap that would place a disabled block places nothing, and the log names it at startup

To swap placed blocks for something else instead of removing them, give them a `blockReplacements` line such as `thermalfoundation:ore=minecraft:stone` in the world template, see [Replacements](09-control-2.md#replacements). A block the replacement process swaps is left to it. Recipes another mod keeps inside its own machines belong to that mod and are not reached. The files are read once at startup, and `content.disabled` in the config turns the folder off, which needs a restart.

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
  "tooltip": "Reserved for the miners team"
}
```

| Key                                                                                                     | Required | Value                        | Default | What it does                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------- | -------- | ---------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | no       | `namespace:path`             | none    | The advancement a player must have earned before these items show for them. A file with neither this nor one of the condition keys below stays locked for everyone, and so does one naming an advancement no pack defines; the log says so at server start                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no       | as in a recipe lock          | none    | The standing a player needs, checked as for a recipe lock. With `advancement` set a player needs both                                                                                                                                                                                                                  |
| `data`                                                                                                  | no       | object or list of objects    | none    | Synced data checks the player must meet, written as a spawn gate's `data` is. Every check must hold                                                                                                                                                                                                                    |
| `worn`                                                                                                  | no       | item name                    | none    | An item the player must wear in an armor slot, or in a Baubles slot when Baubles is installed                                                                                                                                                                                                                          |
| `gate`                                                                                                  | no       | gate id                      | none    | A [gate](06-the-world-2.md#gates) the player must have unlocked. A gate nothing defines never opens                                                                                                                                                                                                                    |
| `names`                                                                                                 | no       | list of item names           | none    | What is locked. Metadata as a third part, `"thermalfoundation:material:128"`, locks that one item, and `:*` every metadata. A name ending in `*` matches every name that starts with the rest. `"@tab:buildingBlocks"` matches every item in that creative tab, as in a disable file                                   |
| `namespaces`                                                                                            | no       | list of mod ids              | none    | Every item of the mod                                                                                                                                                                                                                                                                                                  |
| `oreDict`                                                                                               | no       | list of ore dictionary names | none    | Every item registered under the name                                                                                                                                                                                                                                                                                   |
| `fluids`                                                                                                | no       | list of fluid names          | none    | Every item that holds one of these fluids, such as a filled bucket or a tank item. Names are 1.12.2 fluid names such as `lava`                                                                                                                                                                                         |
| `recipes`                                                                                               | no       | `true` or `false`            | `false` | `true` also bars crafting: a crafting recipe whose result is one of these items shows an empty result slot while the lock is closed for that player, the way a [recipe lock](#recipe-locks) does. A player who has met the lock crafts as usual                                                                        |
| `tooltip`                                                                                               | no       | text                         | none    | A line added to the tooltip of a locked item while the player's `team`, `notTeam`, `anyTeam` or score condition fails. The client sees teams always and a score only when the scoreboard has sent that objective, so a lock that waits on `tag`, `dietAtLeast`, `data`, `worn`, `gate` or an advancement shows no line |
| `requires`                                                                                              | no       | list of mod ids              | none    | The file is skipped unless every one is loaded. `config:` and `file:` entries work as they do everywhere else                                                                                                                                                                                                          |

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
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0 }
  ]
}
```

A file may carry `requires`, a list of mod ids, pack namespaces or `config:` options that must be present; the file is skipped otherwise.

Entries under `add`:

| Key          | Required | Value     | Default | What it does                                                                                                 |
| ------------ | -------- | --------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `input`      | yes      | item name | none    | What goes in. A name starting with `#` is an ore dictionary name and adds one recipe for every item under it |
| `output`     | yes      | item name | none    | What comes out                                                                                               |
| `count`      | no       | int       | `1`     | How many come out                                                                                            |
| `experience` | no       | number    | `0.0`   | Experience per smelt. Iron ore gives 0.7                                                                     |

An addition whose input something already smelts is ignored, and the log names what that input smelts into now; remove that recipe in the same file to replace it.

Entries under `remove` are either a bare item name, which removes every recipe producing it, or an object naming `input`, `result`, or both to narrow it down. An `input` starting with `#` is an ore dictionary name and removes the recipes of every item under it. A removal naming neither is skipped and the log says so.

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

The file name is yours to choose, only the folder is read, and several files stack. Deletes crafting recipes. A recipe goes when any one selector matches it, or, with `match` set to `all`, when every key the file lists matches it.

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

| Key               | Required | Value              | Default | What it does                                                                                                                                                                                                                 |
| ----------------- | -------- | ------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no       | list of strings    | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                     |
| `includeScripted` | no       | boolean            | `false` | `true`: this file also removes the spared recipes named below; `false`: they stay                                                                                                                                            |
| `names`           | no       | list               | none    | Recipe names to remove. A trailing `*` matches every name starting with that text                                                                                                                                            |
| `namespaces`      | no       | list               | none    | Every recipe of these namespaces                                                                                                                                                                                             |
| `outputs`         | no       | list of item names | none    | Every recipe that crafts one of these items. A name starting with `#` is an ore dictionary name and matches every recipe whose result is in it                                                                               |
| `inputs`          | no       | list of item names | none    | Every recipe with an ingredient that one of these items fits. A name starting with `#` is an ore dictionary name                                                                                                             |
| `regex`           | no       | list of text       | none    | A Java regular expression that matches any part of the recipe name (found, not a full match; anchor it with `^` and `$`), such as `minecraft:oak_.*`                                                                         |
| `types`           | no       | list               | none    | Not available on 1.12.2, which has no recipe types. The log says so once per file and the key is ignored. With `match` set to `all`, a file that lists `types` selects nothing, and the log says so                          |
| `paths`           | no       | list               | none    | Not available on 1.12.2, which reads ingredients from the recipe object. The log says so once per file and the key is ignored                                                                                                |
| `groups`          | no       | list of text       | none    | Every recipe whose `group` string is one of these                                                                                                                                                                            |
| `match`           | no       | `any` or `all`     | `any`   | `any`: a recipe is selected when any listed key hits. `all`: only when every listed key hits; within one key any of its values is enough. Any other value logs one line and selects nothing. Each file keeps its own `match` |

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
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 }
  ]
}
```

| Key         | Required                                                                                       | Value           | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------- | ---------------------------------------------------------------------------------------------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | no                                                                                             | list of mod ids | none    | The file is read only when every one of these mods is loaded                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `swaps`     | yes, unless the file has `remainder`, `transfer`, `template`, `edit`, `script` or `scriptFile` | list            | none    | The swaps, applied in order                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `transfer`  | no                                                                                             | object          | none    | A file with `transfer` and a `recipes` object and no `swaps` makes the named crafting recipes carry data from the grid to the result, as described under Transfer below                                                                                                                                                                                                                                                                                                         |
| `remainder` | no                                                                                             | list            | none    | A file with `remainder` and a `recipes` object and no `swaps` sets what the named crafting recipes leave in the grid: each entry has an `ingredient` (item name or `#` ore dictionary name) and a `returns` item, plus an optional `slot` (the 0-based grid index, as under Craft rules; without it every slot counts). Every consumed `ingredient` leaves `returns`, in place of whatever it left before. `recipes` takes the selectors of [Recipe removals](#recipe-removals) |

Entries under `swaps`:

| Key        | Required | Value     | Default      | What it does                                                                                                                                                                                                                                             |
| ---------- | -------- | --------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | yes      | object    | none         | What is replaced: `names` (with a metadata value as a third part, `:*` for every one, or a trailing `*`), `namespaces` and `oreDict`, the keys of [Disabled blocks and items](#disabled-blocks-and-items)                                                |
| `to`       | yes      | item name | none         | What takes its place, with an optional metadata value such as `thermalfoundation:material:128`. A wildcard or an unknown item skips the entry and the log says so                                                                                        |
| `output`   | no       | boolean   | `false`      | `true`: also replaces `from` where it is what a recipe makes. The count stays. `false`: outputs are left alone                                                                                                                                           |
| `recipes`  | no       | object    | every recipe | Limits the swap to the crafting recipes its selector picks, with the same keys and `match` as [Recipe removals](#recipe-removals). An entry with `recipes` leaves furnace recipes alone, since they have no names                                        |
| `types`    | no       | list      | none         | Not read on 1.12.2, which has no recipe types. The entry still works for crafting and furnace recipes, and the log says `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                            |
| `except`   | no       | object    | none         | Leaves out the recipes it selects: the keys of `recipes`, plus `outputs`, the item names or `#` names of what a recipe makes                                                                                                                             |
| `to` + NBT | no       | string    | none         | `to` may carry NBT after its name, such as `mod:sword{Tier:2}`. A swapped slot then takes only items holding that NBT, and a swapped result carries it. 1.12.2 leaves furnace inputs alone with it. On 1.21.1 and 26.x each component must match exactly |
| `paths`    | no       | list      | none         | Not read on 1.12.2. The entry still works for crafting and furnace recipes, and the log says `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                       |

A slot that takes only `from` items becomes `to`. A slot that also takes other items keeps them and takes `to` as well, and loses its ore dictionary link, so an item added to that name later is not taken there; an item hidden from the creative tabs drops out of such a slot too.

On 1.12.2 a `to` that starts with `#` is an ore dictionary name, so a swapped slot takes any item under it. It leaves furnace inputs alone, and `output` is logged and ignored with it. 1.12.2 reaches crafting and furnace recipes only. There are no recipe types, so nothing outside them is rewritten.

A `to` that its own `from` matches is kept: the other items of `from` are replaced, and a slot that holds only `to` stays as it is. A furnace input is not swapped when `to` already smelts into something, and the log names that recipe.

Swaps run when loading completes, after recipe removals and recipe blocking have chosen their recipes, so those still judge a recipe by what it made before the swap. [Disabled blocks and items](#disabled-blocks-and-items) and [recipe locks](#recipe-locks) see the swapped recipe.

Crafting recipes of the vanilla and Forge shaped and shapeless types are rewritten, plus the furnace. A recipe of another mod's own type that names a replaced item is left as it is, and the log names its type once with an example recipe. The log then sums it up: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, and `Left N recipe(s) of N type(s) alone` when any were left.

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
| `recipes`    | one of this and `types`   | object       | none    | Which recipes, with the same keys and `match` as [Recipe removals](#recipe-removals): `names` (a trailing `*` matches every name starting with that text), `namespaces`, `regex`, a list of expressions tested against the whole recipe id such as `minecraft:iron_ingot`, where a match anywhere in it counts, and also `outputs`, `inputs`, `groups` and `types`. On 1.12.2, `inputs`, `outputs` and `groups` read the registered recipe, and `types` inside `recipes` is ignored. A `regex` that is not valid is logged and the file is skipped                        |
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
| `names`                     | no       | list                 | none     | Recipe names to hold back. A trailing `*` matches every name starting with that text, such as `thermalfoundation:*`                                                                                                                                                                                                                                                                                                    |
| `namespaces`                | no       | list                 | none     | Every recipe of these namespaces                                                                                                                                                                                                                                                                                                                                                                                       |
| `outputs`                   | no       | list of item names   | none     | Every recipe that crafts one of these items. A name starting with `#` is an ore dictionary name and matches every recipe whose result is in it                                                                                                                                                                                                                                                                         |
| `inputs`                    | no       | list of item names   | none     | Every recipe with an ingredient that one of these items fits. A name starting with `#` is an ore dictionary name                                                                                                                                                                                                                                                                                                       |
| `groups`                    | no       | list of text         | none     | Every recipe whose `group` string is one of these                                                                                                                                                                                                                                                                                                                                                                      |
| `regex`                     | no       | list of text         | none     | A Java regular expression that matches any part of the recipe name (found, not a full match; anchor it with `^` and `$`)                                                                                                                                                                                                                                                                                               |
| `match`                     | no       | `any` or `all`       | `any`    | `any`: a recipe is locked when any listed key hits. `all`: only when every listed key hits; within one key any of its values is enough. Any other value logs one line and selects nothing, so the file is skipped                                                                                                                                                                                                      |
| `types`                     | no       | list                 | none     | Not available on 1.12.2, which has no recipe types. The log says so once per file and the key is ignored. With `match` set to `all`, a file that lists `types` selects nothing, and the log says so                                                                                                                                                                                                                    |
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
| `message`                   | no       | text                 | none     | Shown above the hotbar to a player whose craft this lock bars. At most once every 2 seconds per player and file. A lock without it bars silently, as before                                                                                                                                                                                                                                                            |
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

| Key          | Required | Value                                 | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | -------- | ------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no       | list of strings                       | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `recipes`    | yes      | object                                | none    | The crafting recipes the rule covers, with the same keys and `match` as [Recipe removals](#recipe-removals). A file that selects no recipes is skipped and the log says so                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `when`       | no       | object                                | none    | What the crafter must meet, every key listed: the same player conditions as [Recipe locks](#recipe-locks) (`tag`, `objective` with `scoreAtLeast`, `gate` and the rest), plus `advancement` and `dimensions` (a name such as `minecraft:the_nether`, or a list, any one counts)                                                                                                                                                                                                                                                                                                                                              |
| `result`     | no       | object                                | none    | Changes to the result: `count` (1 or more, never above the stack limit), `copy` (a list of `damage`, `enchantments`, `name`, `nbt`) with `from` (the ingredient they come from: `armor`, `tool`, `weapon`, `book`, an item or a `#` ore dictionary name, as for transfer), and `set` (NBT in text form merged into the result)                                                                                                                                                                                                                                                                                               |
| `remainders` | no       | object                                | none    | What an ingredient leaves in the grid. Either an object, each key an item name or `#` ore dictionary name and each value the item left behind, or a list of entries with an `ingredient`, a `returns` item and an optional `slot`. `slot` is the 0-based grid index, row by row, the crafting inventory's own slot index: 0 to 8 in a crafting table and 0 to 3 in the 2x2 inventory grid, so slot 5 does not exist there. The entry then applies to that slot only. Without `slot` it applies to every slot. A slot outside the grid being crafted in logs one line naming the rule and the slot, and that entry is ignored |
| `deny`       | no       | text                                  | none    | Shown above the hotbar to a player whose `when` fails, at most once every 2 seconds per player and file. `card:<id>` shows that card instead                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `script`     | no       | text                                  | none    | Inline script text in place of `scriptFile`, never both. It runs and returns the same way as `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `args`       | no       | object                                | none    | The values the script reads as `args`. A value that is not an object is logged and ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `include`    | no       | `scripts/<name>.js` or a list of them | none    | Script files that run first, in the same scope as the script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `scriptFile` | no       | `scripts/<name>.js`                   | none    | A script run for a player who meets `when`. It sees `rdpl`, `player`, `result` (a copy of the result stack) and `inputs` (the grid stacks, an array of copies). Returning an item stack makes it the result, returning `"cancel"` leaves the result slot empty, and anything else keeps the result and logs an error                                                                                                                                                                                                                                                                                                         |

A rule may hold a script alone beside `recipes`, with no other key. A `when` takes the same script keys, and a craft rule script that returns `"cancel"` refuses the craft. The whole script contract is in [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

A player who fails `when` sees an empty result slot for a matching recipe, in a crafting table and in the 2x2 inventory grid, and `deny` shows; a player who meets it crafts as usual. The recipe is wrapped, so a normal click and a shift click give the same result, and a vanilla client sees it from the slot update. A recipe no rule selects is left alone. When several rules select a recipe they apply in file order, and the first whose `when` fails ends the check. Crafting through another mod's own grid, JEI and automation get the changed result and remainders but no `when`, `deny` or script. A modded crafting table that does not use the vanilla grid update also skips `when`, `deny` and the script, so it crafts the recipe for anyone. The rules are read while the game builds its recipes at startup, so a change needs a restart, and `config` `recipes.swaps` set to `false` turns the folder off. The log sums it up: `Gave N crafting recipe(s) a craft rule`.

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

A generator can build its files with a script instead of a template. The script runs once per match and reads it as `match`, with the keys the placeholders use, so `{ingot.name}` is `match.name`. It returns the paths and their JSON, and `args` and `include` work as they do in any definition:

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

`/rdplserver reload` runs the generators again. A change to the output in `items/`, `blocks/`, `recipes/`, `furnace/` or `oredict/` needs a restart, and the log line `Generators reload: <n> file(s) differ from startup, restart needed` says how many files. Other data and the assets reload live. Two lines in `logs/rdpl.log` show what ran: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped`, and `Generators <file id>: for_each.recipes matched <n>`.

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

| Key           | Required | Value            | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | -------- | ---------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | yes      | item name        | none    | The item, or the item of a block. `:meta` after the name picks one variant, `:*` picks all of them, `#name` matches every item of that ore dictionary name and `*` matches every item. Only an entry in `items` takes it, and a more exact entry never hides a general one: every matching entry adds its lines                                                                                                                                                              |
| `potion`      | no       | potion type name | none    | An `items` entry only: the lines show only on a stack of this potion type, such as `minecraft:strong_healing` or `minecraft:water`, so one potion bottle, splash or lingering item can carry lines per type. Left out, the entry matches whatever its `item` matches. A name that is not a potion type skips the entry and logs it                                                                                                                                           |
| `enchantment` | yes      | enchantment name | none    | The enchantment that gets the lines                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lines`       | yes      | list of text     | none    | Lang keys or plain text, shown in order. An `items` entry with `clear` or `regex` may leave it out                                                                                                                                                                                                                                                                                                                                                                           |
| `shift`       | no       | boolean          | `false` | `true`: the lines show only while the player holds Shift, so an item can carry a short hint and the rest on demand. `false`: they always show                                                                                                                                                                                                                                                                                                                                |
| `position`    | no       | int, 0 or more   | none    | Where the lines go. `0` puts them directly under the item's name, or directly under the enchantment's name for an enchantment entry; `1` puts them one line further down. A number past the end of the tooltip adds them at the end. Left out, item lines go last and enchantment lines go right after the name. A negative number is logged and the entry skipped                                                                                                           |
| `replace`     | no       | boolean          | `false` | `true`: the first of the entry's lines takes the place of the line that is already at `position`, and any further lines are added after it. `false`: the lines are added without removing anything. Needs `position`: without it the log says so and the lines are added at the end. Nothing is replaced when `position` is past the end of the tooltip                                                                                                                      |
| `when`        | no       | object           | none    | Shows the lines only while the checks hold. `data`: one check or a list, as in [Synced data](05-creatures-and-hazards-1.md#synced-data). `worn`: an item the looking player wears in an armor slot or, with Baubles, a bauble slot. `holds`: an item in either hand. `advancement`: an advancement id the player has completed. Every key given must hold, and a `worn` or `holds` item takes `:meta` and `:*` like `item`. Any other key is logged and the entry is skipped |
| `clear`       | no       | boolean          | `false` | An `items` entry only. `true`: every line of the tooltip but the item's name is dropped first, then the entry's lines are added as usual                                                                                                                                                                                                                                                                                                                                     |
| `regex`       | no       | text             | none    | An `items` entry only. A regular expression (Java syntax). Every line it finds a match in is dropped, never the item's name. With `replace` set to `true` the entry's lines take the place of the first matching line instead, and nothing is added when no line matches. `position` is not needed with `regex`. An invalid pattern is logged with the file, the item and the pattern, and the key is ignored                                                                |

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

Decides what a dispenser does with an item. A file holds one object or a list of objects, one per item.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| Key          | Type      | Default              | What it does                                                                                                                             |
| ------------ | --------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | item id   | none                 | The item the dispenser handles, as `namespace:name`. An unknown item logs one line naming the file and the id, and the entry is skipped. |
| `action`     | text      | none                 | One of the actions below. An unknown one logs a line naming the file and skips the entry.                                                |
| `block`      | block id  | the item's own block | `place` only. The block put in front of the dispenser, as `namespace:name` or `namespace:name:meta`. An unknown block skips the entry.   |
| `entity`     | entity id | none                 | `shoot` only, required. The entity spawned in front of the dispenser. An unknown id, or none, skips the entry.                           |
| `speed`      | number    | `1.1`                | `shoot` only. How fast the entity leaves the dispenser.                                                                                  |
| `inaccuracy` | number    | `6.0`                | `shoot` only. How far the shot may stray from straight ahead. `0` flies straight.                                                        |
| `requires`   | list      | none                 | Pack ids that must all be loaded for the entry to apply.                                                                                 |

| Action  | What the dispenser does                                                                                                                                                       |
| ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Spits one item out, as vanilla does for an item it has no behavior for.                                                                                                       |
| `place` | Puts the block in front of it if that spot is replaceable, such as air, and uses one item. Otherwise it drops the item.                                                       |
| `shoot` | Spawns the entity in front of it, moving along the way the dispenser faces, and uses one item.                                                                                |
| `fluid` | Places the fluid the item holds in front of it, like a filled bucket, and leaves the emptied container in the slot. With no fluid, or no replaceable spot, it drops the item. |
| `none`  | Does nothing and keeps the stack. The dispenser plays its failed click.                                                                                                       |

The entry replaces whatever behavior the item had, including a pack item's own. Every reload puts the game's behaviors back first, so taking a file out restores them.

## Piston conversions

*crafting, loot and trade*

`<namespace>/piston_conversions/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

Turns a block into another one when a piston pushes it: the block moves one step and lands as the new block. A file holds one object or a list of objects, one per block.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| Key        | Type     | Default | What it does                                                                                                                                                                |
| ---------- | -------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | block id | none    | The block a push converts. `namespace:name` covers every kind of that block; `namespace:name:meta` covers that meta only. An unknown block logs a line and skips the entry. |
| `becomes`  | block id | none    | What the block lands as, as `namespace:name` or `namespace:name:meta`. Required; an unknown block, or none, logs a line and skips the entry.                                |
| `requires` | list     | none    | Pack ids that must all be loaded for the entry to apply.                                                                                                                    |

Only a push converts: a sticky piston pulling a block back leaves it as it is. A rule with a meta wins over a rule for the whole block, and when two entries name the same block, the one read last wins. Blocks the piston breaks instead of moving, such as flowers, and items it shoves along are not converted. The block shows its new look while it moves, and a world saved in the middle of a push keeps the new block. On a server whose players do not have the pack, they see the old block move and the new one once it lands. Every reload starts from no rules, so taking a file out stops the conversion. A load logs `Loaded N piston conversion(s)`.

## Item conversions in the world

*crafting, loot and trade*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

The file's path names it in the log and nothing else reads it, so several files stack.

A dropped item turns into another item, either after lying in a fluid for a while or the moment it catches fire. Each file holds one conversion.

An `item_in_fluid` file:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

A `burn_conversions` file:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "requires": ["mypack"] }
```

| Key        | Type       | Default | What it does                                                                                                                                                                                                         |
| ---------- | ---------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`     | item id    | none    | The dropped item that converts, as `namespace:name`, `namespace:name:meta`, or `namespace:name:*` for every meta. An unknown item logs one line naming the file and the id, and the file is skipped.                 |
| `fluid`    | fluid name | none    | `item_in_fluid` only, required. The fluid the item must lie in: `water`, `lava`, a Forge fluid's name or its block's id. Still and flowing fluid count alike. A name that matches no placeable fluid skips the file. |
| `ticks`    | number     | `20`    | `item_in_fluid` only. How many game ticks (20 a second) the item must stay in the fluid. Leaving the fluid starts the count over.                                                                                    |
| `becomes`  | object     | none    | Required. What the item turns into, with the keys below.                                                                                                                                                             |
| `requires` | list       | none    | Pack ids that must all be loaded for the file to apply.                                                                                                                                                              |

| `becomes` key | Type    | Default | What it does                                                                                     |
| ------------- | ------- | ------- | ------------------------------------------------------------------------------------------------ |
| `item`        | item id | none    | The result, as `namespace:name` or `namespace:name:meta`, with NBT in braces after it if needed. |
| `count`       | number  | `1`     | How many results each input item gives.                                                          |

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

| Key        | Type            | Default | What it does                                                                                                                                                                                                                   |
| ---------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`    | block id        | none    | A block the explosion would break. `namespace:name` covers every kind of that block; `namespace:name:meta` covers that meta only. An unknown block logs a line and skips the entry. Give either `block` or `item`, never both. |
| `item`     | item id         | none    | A dropped item the explosion catches, as `namespace:name`, `namespace:name:meta` or `namespace:name:*` for every meta. An unknown item logs a line and skips the entry.                                                        |
| `becomes`  | block id/object | none    | Required. For a `block`, the block that stays in its place, as `namespace:name` or `namespace:name:meta`. For an `item`, an object with the keys below.                                                                        |
| `requires` | list            | none    | Pack ids that must all be loaded for the entry to apply.                                                                                                                                                                       |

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
