[Contents](../../HOWTO.md#english) · [← Previous](08-game-modes.md) · [Next →](09-control-2.md)

# Control

## Scripting

A script runs only when a pack JSON names it, either with `scriptFile` (a `.js` file in the pack) or with `script` (JavaScript written inline in the JSON). A `.js` file that no JSON names never runs. Scripts are ES6 JavaScript, run in interpreted mode by the Rhino engine built into the mod. This section starts with a walkthrough of one working script. The reference follows: the events, the `rdpl` object, the values a script receives, which JavaScript features work, and where errors go.

### Switching scripts on

A pack with a valid entry in a `scripts/events/*.json` file runs its scripts as soon as the pack loads, and `/rdplserver reload` loads them again. No config setting turns off event scripts, item scripts or `rdpl`, and the log never says a script was skipped because scripting is disabled.

Registry scripts are the one exception. They run while the game loads, so the `content` category needs `load` on (the default) and `vanillaClients` off (the default). If either is changed, registry scripts never run and the log says nothing. With both at their defaults, an entry whose registry no mod provides is logged as `no mod provides the registry '<name>', ignoring it`.

So a script that is installed but does nothing was not switched off. Check the pack JSON and the log instead (see [Where errors go](#where-errors-go)).

### Your first script

This pack reports what a chest held. When a player breaks a chest, the action bar shows how many gold ingots were in it. The pack is a zip in `rdploader/`, with this layout:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` is the usual one:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` names the event, filters it to chests, and points at the script file:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

The script gets `pos` (the position of the broken block) and `rdpl` because `block_break` provides them, as the event kinds table lists. `rdpl.world.scanAt` counts the gold ingots in the container at that position, and `rdpl.actionbar` shows text to the player who broke the block.

To try it:

1. Put the zip in `rdploader/` and start a world, or run `/rdplserver reload` in a world that is already running.
2. Place a chest, put a few gold ingots in it, and break it.
3. The action bar shows `Chest held 3 gold ingots, item handler: true`, with your count.

If nothing happens, open `logs/rdpl.log` in the game folder. The log names the file and skips the entry when it has a typo in a key, an unknown event, or a `scriptFile` that does not start with `scripts/` and end in `.js`. A script that throws an error is logged as `Script shrine:scripts/chest_broken.js failed: ...` with the line number.

### More examples

All of these are in the RDPLExampleScripts pack, under `assets/shrine/`, except the last two.

An inline `script` keeps a short script in the JSON, with no `.js` file. If the script's last value is the string `'cancel'`, the event is canceled. This entry cancels a hit on a sheep when the player holds a stick, and puts the stick on a two second cooldown:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Every run starts with fresh variables, so a script that needs to remember something saves it with `rdpl.data()`. `scripts/login.js`, run by a `player_login` entry, counts a player's visits:

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` is the other place to keep something between runs, and the one place scripts share. It returns one map for the whole server that every script reads and writes with `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` and `keys()`. Unlike `rdpl.data()` it holds any value as given, a function included, so one script can store a helper and another call it. It is never saved: `/rdplserver reload` and a server stop both empty it, so a script that finds a key missing sets it again.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

A pack that only wants to hand a player items on joining needs no event entry. A file in `starting_items/` gives its items when a player logs in:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Key                | Type    | Default | Meaning                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `replaceInventory` | boolean | `false` | `true`: the player's inventory is cleared before the items are given                                                                                                                                                                                                                                                                                   |
| `items`            | list    | none    | The stacks to give. Each entry has an `item` (such as `minecraft:bread`, with a meta or NBT as elsewhere), a `count` of 1 or more, default 1, and an optional `slot`: a number from 0 to 40, or `head`, `chest`, `legs`, `feet` or `offhand`. An occupied slot falls back to normal giving, and a bad value logs an error and uses the first free slot |
| `once`             | boolean | `true`  | `true`: each player gets the items on the first login after the file appears, and never again. `false`: every login gives them                                                                                                                                                                                                                         |

The once flag is kept per player under the pack and file name, so a file added later gives its items to players who already joined. What does not fit in the inventory drops at the player's feet. An entry with no item or an unknown item is logged with the file name and the entry, and skipped.

`rdpl.schedule` runs a function later. `scripts/altar_placed.js` runs when a player places a gold block in the overworld. It reads and writes the world's data, the player's data and a team's data, spawns a sheep, and shows a second action bar message five seconds later:

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

A `loot_drop` script changes a mob's drops through `drops`. This one removes the rotten flesh from a zombie's drops and adds an emerald:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

The loop counts down so that removing a stack does not shift the indexes of the stacks it has yet to check.

A `loot_roll` script works on any loot table's result, not only a mob's. This one adds an emerald to every roll of a pack's chest table:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

A registry script adds an item while the game loads. Its entry goes in `scripts/registries/`, not `scripts/events/`:

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

The name must use the pack's own namespace, here `shrine`. The item still needs a model, a texture and a lang entry before it looks right in game.

### Which JavaScript works

The engine is Rhino at the ES6 language level, in interpreted mode. These work:

- `var`, `let` and `const`, with `let` and `const` scoped to their block
- arrow functions, default parameters, and the spread and rest `...`
- template literals, such as `` `Visit ${visits}` ``
- destructuring of arrays and objects, in declarations and in parameters
- `for...of`, generators with `function*`, and `Symbol`
- `Map`, `Set`, `WeakMap` and `WeakSet`
- `JSON.parse` and `JSON.stringify`, and `Math`, including the `**` operator
- `??`, `??=` and `?.`
- string methods such as `includes`, `startsWith`, `repeat` and `at`, array methods such as `includes`, `at` and `flatMap`, and `Object.assign` and `Object.fromEntries`

These do not work:

- `class`. The parser rejects it as a reserved word, so a script that uses it does not compile. Use a function and an object instead.
- `async` and `await`, and `import` and `export`.
- `Packages` in any script. Use `java(className)` instead (see [What a script can reach](#what-a-script-can-reach)).
- Browser and Node names such as `console`, `setTimeout` and `require`. They do not exist in a script. Use `rdpl.schedule` to wait and the log to report.

Every run starts with fresh variables: a `var` set in one run is gone in the next. Keep what must last in `rdpl.data()`. A run stops after about 50 ms (see [Limits](#limits)), and a call stack more than 200 deep fails.

### The values a script gets

Each event provides its own values (see the event kinds table). They are the game's own objects, so a script calls the 1.12.2 MCP method names, such as `pos.getX()` and `player.getName()`. RDPL maps the readable MCP names onto the game's obfuscated members, so a method the tables below do not list still works if it has a readable MCP name. An event script cannot call a method that takes a game type as an argument, such as a `DamageSource`, because it cannot build one.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (a block position):

| Member                                   | What it gives                         |
| ---------------------------------------- | ------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | The coordinates, as numbers           |
| `up()`, `down()`                         | The position one block above or below |
| `north()`, `south()`, `east()`, `west()` | The position one block over           |
| `add(x, y, z)`                           | The position moved by that much       |

`state` (a block state):

| Member                         | What it gives                                  |
| ------------------------------ | ---------------------------------------------- |
| `getBlock()`                   | The block                                      |
| `getBlock().getRegistryName()` | The block's id, such as `minecraft:gold_block` |
| `getMaterial()`                | The material of the block                      |
| `isFullCube()`                 | True for a full cube                           |

`entity` and `player` (a player is an entity with more):

| Member                                       | What it gives                                           |
| -------------------------------------------- | ------------------------------------------------------- |
| `getName()`                                  | The player's name, or the mob's name                    |
| `getEntityId()`, `getUniqueID()`             | The numeric id, and the UUID (call `toString()` on it)  |
| `getPosition()`                              | The block position it stands in                         |
| `posX`, `posY`, `posZ`                       | Its exact position, as fields                           |
| `isDead`                                     | True when it has been removed                           |
| `isBurning()`, `isSneaking()`, `isInWater()` | True while it is on fire, sneaking or in water          |
| `getHealth()`, `getMaxHealth()`              | Health of a living entity, a mob or a player            |
| `setHealth(value)`                           | Sets the health of a living entity                      |
| `getHeldItemMainhand()`                      | The stack in its main hand                              |
| `getEntityWorld()`                           | The world it is in                                      |
| `getDisplayName()` (player)                  | The name as shown in chat                               |
| `getFoodStats().getFoodLevel()` (player)     | The player's hunger value                               |
| `isCreative()` (player)                      | True in creative mode                                   |
| `addExperienceLevel(n)` (player)             | Gives the player n experience levels                    |
| `getTags()` (player)                         | The tags on the player, including those `addStage` sets |

An item stack, such as `player.getHeldItemMainhand()` or `drops.stack(0)`, has these methods: `getCount()` returns the number of items, `isEmpty()` is true for an empty stack, `getItem().getRegistryName()` returns the item id, and `getDisplayName()` returns its name.

Plain values:

| Name         | In events                                             | What it is                                                                                                                                                           |
| ------------ | ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | The entity that dealt the damage, or `null` for fall, fire and similar damage. Check for `null` before use                                                           |
| `damageType` | `entity_hurt`, `loot_drop`                            | Text, such as `player`, `mob`, `fall`, `lava` or `drown`                                                                                                             |
| `amount`     | `entity_hurt`                                         | The damage, as a number                                                                                                                                              |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Dimension numbers, `0` for the overworld, `-1` for the Nether, `1` for the End. For `portway_travel` they are the portway block ids, and `from` is empty for an item |
| `from`, `to` | `entity_phase`                                        | Phase numbers, `0` for the base and `1` for the first phase                                                                                                          |
| `tick`       | `server_tick`, `entity_tick`                          | The world time: the overworld's for `server_tick`                                                                                                                    |
| `event`      | `mod_event`                                           | The event object of the class named in `class`; its readable methods work                                                                                            |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | The drop list, see below the event kinds table                                                                                                                       |
| `hurt`       | `entity_hurt`                                         | The damage object, see below the event kinds table                                                                                                                   |
| `swept`      | `map_reset`                                           | The number of entities the reset removed                                                                                                                             |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | The gate key                                                                                                                                                         |
| `portal`     | `portal_lit`, `portal_travel`                         | The id of the portal block                                                                                                                                           |
| `portway`    | `portway_activate`, `portway_travel`                  | The block id of the portway                                                                                                                                          |
| `network`    | `portway_activate`, `portway_travel`                  | The network of the portway                                                                                                                                           |
| `container`  | `container_open`                                      | The block id of the container                                                                                                                                        |
| `board`      | `board_move`, `board_end`                             | The name of the board, as `game board start` set it                                                                                                                  |
| `game`       | `board_move`, `board_end`                             | The game file name, such as `chess`                                                                                                                                  |
| `side`       | `board_move`                                          | The name of the side that moved                                                                                                                                      |
| `piece`      | `board_move`                                          | The name of the piece that moved                                                                                                                                     |
| `winner`     | `board_end`                                           | The name of the winning side, or `draw`                                                                                                                              |
| `reason`     | `board_end`                                           | How the game ended, such as `checkmate`, `resign` or `time`                                                                                                          |
| `table`      | `loot_roll`                                           | The id of the loot table that was rolled, such as `minecraft:chests/simple_dungeon`                                                                                  |
| `targetType` | `loot_roll`                                           | What the table is for: `chest`, `block`, `entity`, `fishing` or `other`, taken from the start of its path                                                            |
| `card`       | `card_show`                                           | The card rule key                                                                                                                                                    |
| `dimension`  | `entity_tick`                                         | The dimension number the entity is in, `0` for the overworld                                                                                                         |
| `shooter`    | `projectile_hit`                                      | The entity that shot the projectile, or `null` when it has none                                                                                                      |
| `target`     | `projectile_hit`                                      | The entity the projectile hit, or `null` when it hit a block                                                                                                         |
| `hit`        | `projectile_hit`                                      | `"entity"` or `"block"`, what the projectile hit                                                                                                                     |
| `facing`     | `block_interact`, item scripts                        | The face as text: `down`, `up`, `north`, `south`, `west` or `east`                                                                                                   |

`rdpl.level` is the server world. `rdpl.level.getBlockState(pos)` returns a block state, `rdpl.level.getTotalWorldTime()` returns the world time, and `rdpl.level.getMoonPhase()` returns the moon phase from 0 to 7, `0` the full moon and `4` the new moon, the same numbers `moonPhases` in spawn conditions uses.

### Where errors go

Every script message goes to `logs/rdpl.log` in the game folder. A failing script never crashes the game and never stops other scripts. In the log lines, `<name>` is `<namespace>:<path>` for a file, such as `shrine:scripts/chest_broken.js`, and `<entry file id>#<number>` for an inline script.

| Case                                        | Line                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| File named but missing                      | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Compile error (a typo, `class`)             | `Script <name> did not compile: <message>`, and the script is skipped until the next reload                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Runtime error                               | `Script <name> failed: <message>`, then the script stack with line numbers                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Past the time limit                         | `Script <name> took longer than 50 ms, stopped`, with 50 ms unless `timeLimitMs` says otherwise, and 5 ms for a client script                                                                                                                                                                                                                                                                                                                                                                                                 |
| Turned off                                  | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, written when a script fails or runs too long three times in a row. A clean run starts the count again. `<side>` is `server` or `client`. On the server, the `disableOnError` setting says which kinds do this: empty means every kind except `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` and `player_login`. A client script always does, and is only logged |
| Missing Java class                          | `Script <name> failed: The class <name> was not found`, when `java(className)` names a class that does not exist                                                                                                                                                                                                                                                                                                                                                                                                              |
| Class not usable on this side               | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, when the class names another class that a dedicated server does not have, such as client only code                                                                                                                                                                                                                                                                                                                 |
| Not an interface                            | `Script <name> failed: rdpl.implement: <interface> is not an interface`, when `rdpl.implement` names a class that is not an interface                                                                                                                                                                                                                                                                                                                                                                                         |
| Missing interface                           | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, when `rdpl.implement` names a class that does not exist                                                                                                                                                                                                                                                                                                                                                                                      |
| Implemented method without a function       | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, when a call reaches a method the table lacks and the interface has no default for it                                                                                                                                                                                                                                                                                                                   |
| Implemented method off the server thread    | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, and the call returns the zero value                                                                                                                                                                                                                                                                                                                                                                         |
| Implemented method returns the wrong type   | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, and the call returns the zero value                                                                                                                                                                                                                                                                                                                                                                            |
| A scheduled function fails                  | `Script scheduled function of <name> took longer than 50 ms, stopped`, or `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                             |
| Too many scheduled functions                | `Script scheduler: too many scheduled script functions, dropped`, logged once. After that `rdpl.schedule` drops further functions with no log line until the queue empties                                                                                                                                                                                                                                                                                                                                                    |
| One script has too many scheduled functions | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, logged once per script until the queue empties. `N` is `maxScheduledPerScript`, and further ones are dropped with no log line                                                                                                                                                                                                                                                                                                                    |
| Over the tick budget                        | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, logged once per tick. `N` is `tickBudgetMs`. A script run that would start after that is skipped until the next tick, and due scheduled functions wait in the queue                                                                                                                                                                                                                                                                           |
| Past `errorLogLimit`                        | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, once per script, at the first error after `N`. `N` is `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                           |
| A `when` script fails or times out          | `Entry <id> is held back: its when script <name> failed` for recipe rules, or `The when script <name> failed, so the entry it gates is held back` for cards, zones and events. The entry is skipped and the rest of the pack runs                                                                                                                                                                                                                                                                                             |
| Entry does not load                         | `<file id>: <reason>, ignoring it`, with the reasons listed under the event and registry tables                                                                                                                                                                                                                                                                                                                                                                                                                               |

A script that did not compile stays skipped until `/rdplserver reload`, so fix the file and reload. Using `Packages` in a script is not a refusal. The name does not exist there, so the log shows `Script <name> failed:` with a reference error for it.

### Script events

`<namespace>/scripts/events/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one entry: the event to listen for, an optional filter, and the script to run when the event fires.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Key           | Required                      | Value                                                | Default                                       | What it does                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ----------------------------- | ---------------------------------------------------- | --------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`    | no                            | list of strings                                      | none                                          | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                          |
| `event`       | yes                           | an event kind                                        | none                                          | The event to listen for, from the table below                                                                                                                                                                                                                                                                                                                                     |
| `every`       | no                            | int ticks                                            | `1`; `20` for `player_tick` and `server_tick` | Runs only on ticks where the world time is a multiple of this. Checked before the script runs. A value below 1 is logged and the entry skipped                                                                                                                                                                                                                                    |
| `filter`      | no                            | object                                               | all                                           | Runs the script only for matching events. Checked before the script runs, see the filter keys below                                                                                                                                                                                                                                                                               |
| `script`      | no                            | text                                                 | none                                          | Inline JavaScript to run                                                                                                                                                                                                                                                                                                                                                          |
| `scriptFile`  | no                            | path                                                 | none                                          | A path under `scripts/` in the same namespace, ending in `.js`                                                                                                                                                                                                                                                                                                                    |
| `class`       | `mod_event` only              | text                                                 | none                                          | The full name of the event class a `mod_event` entry listens for. See below                                                                                                                                                                                                                                                                                                       |
| `bus`         | `mod_event` only              | text                                                 | `forge`                                       | The event bus the class is posted on: `forge`, `terrain_gen` or `ore_gen`. See below                                                                                                                                                                                                                                                                                              |
| `subclasses`  | `mod_event` only              | boolean                                              | `false`                                       | `true` also runs the entry for every event class that extends `class`                                                                                                                                                                                                                                                                                                             |
| `hook`        | `mod_event` only              | object                                               | none                                          | Listens through a method of another mod instead of a Forge event. Takes the place of `class`; see Hooks outside the loader bus below                                                                                                                                                                                                                                              |
| `when`        | no                            | object                                               | none                                          | The conditions every other file takes, as in a dialog's `when`: `advancement`, `dimension`, `scoreAtLeast` with `objective`, `team`, `data`, `gate` and the rest. Checked for the player of the event; an event with no player never passes a `when`                                                                                                                              |
| `runs`        | no                            | text                                                 | none                                          | Started for the player: `mypack:name` runs a function, `card:<id>` shows a card, `dialog:<id>` opens a dialog, `command:<line>` runs a command, a pack command included. `runsFor` and `runsAs` change who it is started for. Without a player, a function runs at the event position; a card or dialog is refused at load unless `runsFor` is `everyone`, `dimension` or `claim` |
| `runsFor`     | no                            | `player`, `team`, `dimension`, `everyone` or `claim` | `player`                                      | Who `runs` is started for. Needs a valid `runs`; a bad value or a missing `runs` skips the entry. An event with no player needs `everyone`, `dimension` or `claim` to show a card or dialog, never `team`. A player without a team counts as a team of one                                                                                                                        |
| `runsAs`      | no                            | `player` or `entity`                                 | `player`                                      | What `runs` is started as. Needs a valid `runs`; a bad value or a missing `runs` skips the entry                                                                                                                                                                                                                                                                                  |
| `cancel`      | no                            | bool                                                 | `false`                                       | Stops the event where it can be stopped. Listed per event below; on one that cannot be stopped it is logged and ignored                                                                                                                                                                                                                                                           |
| `deny`        | no                            | text                                                 | none                                          | Shown to the player when `when` fails, as a message bar line, or a card as `card:<id>`. Shown at most every two seconds per entry                                                                                                                                                                                                                                                 |
| `denyCancels` | no                            | bool                                                 | `false`                                       | A failed `when` cancels the event. Needs `when` and an event that can be canceled                                                                                                                                                                                                                                                                                                 |
| `saveHealth`  | no                            | number above `0`                                     | none                                          | On `entity_death` with `cancel` or `denyCancels`, the health the saved entity is left with                                                                                                                                                                                                                                                                                        |
| `priority`    | `mod_event` with `class` only | `highest`, `high`, `normal`, `low` or `lowest`       | `low`                                         | The priority the event is listened for at                                                                                                                                                                                                                                                                                                                                         |

An entry with both `script` and `scriptFile` is skipped and logged as an error. An entry needs at least one of `runs`, `cancel` and a script, otherwise it is skipped and logged. When `when` fails, `runs`, `cancel` and the script are all skipped, and an entry with `denyCancels` cancels the event. A `when` script that fails, times out or does not compile counts as false, so the entry is skipped the same way and the log names it.

A `detector_change` entry, in `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Filter keys:

| Key           | Value                                                               | Matches                                                                                                                                  |
| ------------- | ------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | dimension id, or a list of them                                     | The dimension the event happens in                                                                                                       |
| `block`       | block id, or a `#` form                                             | The block placed or broken                                                                                                               |
| `detector`    | detector name, or a list of them                                    | The `detector` name of the block that changed                                                                                            |
| `entity`      | entity id                                                           | The entity the event is about                                                                                                            |
| `item`        | item id, or a `#` form                                              | The item in the main hand of the player, attacker or placer, see below                                                                   |
| `biomes`      | biome name, or a list of them                                       | The biome at the position of the event, named as in a card rule's `biomes`                                                               |
| `raid`        | raid id, or a list of them                                          | The raid the event is about, for `raid_start`, `raid_wave` and `raid_end`. A name with no namespace takes the namespace of the pack file |
| `caveRegions` | cave region key, or a list of them                                  | The cave region at the position of the event. A key without a namespace takes the namespace of the pack file                             |
| `game`        | game file name, or a list of them                                   | The board game the event is about, for `board_move` and `board_end`, named as the game file is, such as `chess`                          |
| `command`     | command name                                                        | The command name, for `command_run`                                                                                                      |
| `advancement` | advancement id                                                      | The advancement id, for `advancement`                                                                                                    |
| `button`      | `left` or `right`                                                   | The mouse button, for `block_click`                                                                                                      |
| `keybind`     | keybind id, such as `mypack:board`                                  | The keybind pressed, for `key_press`. See Keybind files                                                                                  |
| `stage`       | stage name, or a list of them                                       | The stage that changed, for `stage_change`                                                                                               |
| `change`      | `added` or `removed`                                                | Whether the stage was added or removed, for `stage_change`                                                                               |
| `food`        | `true`                                                              | The item is any food. Works wherever `item` does                                                                                         |
| `kinds`       | `living`, `projectile`, `arrow` or `nonliving`, or a list of them   | The kind of entity, for `entity_spawn` only. Without it only `living` matches, and pack mobs count as living                             |
| `team`        | team name, or a list of them                                        | The team of the player or entity the event is about                                                                                      |
| `claim`       | player or team name, or a list of them                              | The owner of the claim at the position of the event                                                                                      |
| `structure`   | structure name, or a list of them                                   | The structure at the position of the event                                                                                               |
| `season`      | season name, or a list of them                                      | The current season                                                                                                                       |
| `gate`        | gate key, or a list of them                                         | The gate, for the `gate_` events                                                                                                         |
| `portal`      | block id, or a list of them                                         | The portal block, for `portal_lit` and `portal_travel`                                                                                   |
| `portway`     | block id, or a list of them                                         | The portway block, for the `portway_` events                                                                                             |
| `network`     | network name, or a list of them                                     | The network, for `portway_refused` and `portway_arrive`                                                                                  |
| `container`   | block id, or a list of them                                         | The container block, for `container_open` and `container_close`                                                                          |
| `table`       | loot table id, or a list of them                                    | The loot table, for `loot_roll`                                                                                                          |
| `targetType`  | `chest`, `block`, `entity`, `fishing` or `other`, or a list of them | The kind of loot table, for `loot_roll`                                                                                                  |
| `zone`        | zone name, or a list of them                                        | The zone, for `zone_denied`                                                                                                              |
| `lock`        | lock name, or a list of them                                        | The item lock, for `item_lock_hit`                                                                                                       |
| `group`       | group name, or a list of them                                       | The turn group, for `turn_start` and `turn_end`                                                                                          |
| `data`        | data key, or a list of them                                         | The data that changed, for `data_change`                                                                                                 |

An event that has no block never matches a `block` filter, so an `entity_hurt`, `entity_spawn`, `entity_despawn` or `player_login` entry with a `block` key never runs.

The `item` filter checks these hands:

- `entity_hurt`: the main hand of the attacker, which can be a mob.
- `block_break` and `player_login`: the main hand of the player.
- `block_place`: the hand the player placed the block with. When the placer is not a player, the main hand of the placer.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` and `trade`: the stack the event is about, the one used, crafted, picked up, dropped or received in the trade. `block_harvest` and `weight_tier`: the main hand of the player.

Every event kind gets `pos`, `entity`, `player` and `item` besides the values below, so a script never needs to know which event it runs for. `pos` is the position of the event (the world origin for `server_tick` and `map_reset`). `entity` is the entity the event is about, or `null`. `player` is that entity when it is a player, otherwise the player behind the event, such as the attacker or the killer, or `null`. `item` is the stack the `item` filter checks, which is empty when there is none. The values below are the ones an event adds or names for itself. A `mod_event` gets the same four from its event.

Event kinds:

| Event                | When it fires                                                                                                                                                                                                                                             | Extra values the script gets                                                                                                                                    | `"cancel"` works                      |
| -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------- |
| `block_place`        | A block is placed                                                                                                                                                                                                                                         | `rdpl`, `pos`, `state`, `entity` (the placer)                                                                                                                   | Yes                                   |
| `block_break`        | A player breaks a block                                                                                                                                                                                                                                   | `rdpl`, `pos`, `state`, `player`                                                                                                                                | Yes                                   |
| `entity_hurt`        | A living entity, players included, is about to take damage. Does not fire for an entity that is invulnerable to it, already dead, or fire resistant against fire damage                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                            | Yes                                   |
| `entity_spawn`       | A mob enters the world for the first time. Players do not fire it                                                                                                                                                                                         | `rdpl`, `entity`                                                                                                                                                | Yes, and the entity never appears     |
| `entity_despawn`     | A mob despawns, or an entity variant's timed removal ends it                                                                                                                                                                                              | `rdpl`, `entity`                                                                                                                                                | Yes                                   |
| `player_login`       | A player joins                                                                                                                                                                                                                                            | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_tick`        | Every `every` ticks, for each player, after the tick                                                                                                                                                                                                      | `rdpl`, `player`, `pos`                                                                                                                                         | No                                    |
| `server_tick`        | Every `every` ticks, once, after the tick                                                                                                                                                                                                                 | `rdpl` (the overworld), `tick` (the world time)                                                                                                                 | No                                    |
| `dimension_change`   | A player has arrived in another dimension                                                                                                                                                                                                                 | `rdpl`, `player`, `from`, `to` (dimension numbers)                                                                                                              | No                                    |
| `loot_drop`          | A mob has died and its drops are about to appear (`"cancel"` clears them)                                                                                                                                                                                 | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                             | Yes                                   |
| `entity_travel`      | An entity is about to go to another dimension                                                                                                                                                                                                             | `rdpl`, `entity`, `from`, `to` (dimension numbers)                                                                                                              | Yes, and the entity stays where it is |
| `rocket_launch`      | A rocket (Galacticraft, Extra Planets or GalaxySpace) takes off for space: by a launch controller after the gates and the tier check passed (`"cancel"` turns it back), or to the planet map (`to` is its current dimension, cancel ignored)              | `rdpl`, `entity` (the rocket), `rocket` (the same), `player` (a rider, empty for an unmanned rocket), `from`, `to`                                              | Yes, and the rocket turns back        |
| `rocket_land`        | A rocket (Galacticraft, ExtraPlanets or GalaxySpace) has landed on a landing pad after a flight                                                                                                                                                           | `rdpl`, `entity` (the rocket), `player` (a rider, empty if unmanned), `to` (the dimension it landed in)                                                         | No                                    |
| `mod_event`          | The event named by `class` fires on the server                                                                                                                                                                                                            | `rdpl`, `event`, `player`                                                                                                                                       | Yes, when that event can be canceled  |
| `pregen_done`        | A pregeneration has finished. A stopped one does not fire it                                                                                                                                                                                              | `rdpl`                                                                                                                                                          | No                                    |
| `map_reset`          | A map reset has finished                                                                                                                                                                                                                                  | `rdpl`, `swept`                                                                                                                                                 | No                                    |
| `firework_burst`     | A rocket of an item with a `firework` detonates                                                                                                                                                                                                           | `rdpl`, `firework`, `pos`                                                                                                                                       | No                                    |
| `bell_ring`          | A bell block of a pack is about to ring, from a click, a projectile or redstone (`"cancel"` stops the ring)                                                                                                                                               | `rdpl`, `pos`, `state`, `player` (none when no player rang it)                                                                                                  | Yes, and the bell stays silent        |
| `portal_lit`         | A dimension portal frame is lit, by its igniter or by a fluid                                                                                                                                                                                             | `rdpl`, `pos` (the first portal block), `player` (none for a fluid), `portal`                                                                                   | No                                    |
| `portal_travel`      | A player travels through a dimension portal block                                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `portal`                                                                                                                               | No                                    |
| `gate_unlock`        | A gate opens for a player, at the same moment as `gate_open`                                                                                                                                                                                              | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `gate_refused`       | A gate turns a player back                                                                                                                                                                                                                                | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `portway_activate`   | A player activates a portway by right-clicking it                                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                   | No                                    |
| `portway_travel`     | A portway trip has passed every check and is about to happen                                                                                                                                                                                              | `rdpl`, `player`, `from` (the portway it leaves, empty for an item), `to` (the target), `portway` (the target), `network`                                       | Yes, the trip is refused              |
| `board_move`         | A move has been played on a board game, by a player or the computer                                                                                                                                                                                       | `rdpl`, `pos`, `player` (the first online holder of the side that moved, empty when the computer moved), `board`, `game`, `side`, `from`, `to`, `piece`         | No                                    |
| `board_end`          | A board game has ended, by a result, a resignation, an agreement or the clock. Ending a board with `game board end` does not fire it                                                                                                                      | `rdpl`, `pos`, `board`, `game`, `winner` (a side name, or `draw`), `reason`                                                                                     | No                                    |
| `container_open`     | A player opens a pack container block                                                                                                                                                                                                                     | `rdpl`, `pos`, `player`, `container`                                                                                                                            | Yes                                   |
| `gate_open`          | A gate opens for a player                                                                                                                                                                                                                                 | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `card_show`          | A card rule has shown its card to a player                                                                                                                                                                                                                | `rdpl`, `player`, `card`                                                                                                                                        | No                                    |
| `hearts_change`      | A hearts reward or loss was granted to a player                                                                                                                                                                                                           | `rdpl`, `player`, `reward` (the entry's `id`), `loss`                                                                                                           | No                                    |
| `player_downed`      | A player goes down instead of dying, see Going down                                                                                                                                                                                                       | `rdpl`, `player`, `by` (the entity that dealt the blow, or empty)                                                                                               | No                                    |
| `player_revived`     | A downed player is revived by a teammate                                                                                                                                                                                                                  | `rdpl`, `player`, `by` (the reviver)                                                                                                                            | No                                    |
| `exposure_level`     | A player's level in a hazard changes, up or down                                                                                                                                                                                                          | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                        | No                                    |
| `order_done`         | A work order has been filled, once for each player it rewards                                                                                                                                                                                             | `rdpl`, `player`, `sign` (the order's `sign` word)                                                                                                              | No                                    |
| `round_start`        | A round opens, after the teams are placed                                                                                                                                                                                                                 | `rdpl`                                                                                                                                                          | No                                    |
| `round_end`          | A round ends, whether by time, score, a winner or a reset                                                                                                                                                                                                 | `rdpl`, `objective` (the ended objective), `winner` (the winning team or player's shown name, empty when there is none)                                         | No                                    |
| `team_join`          | A player joins a team, by a command, a card, a pick or a draw                                                                                                                                                                                             | `rdpl`, `player`, `team` (the team's name), `teamName` (its shown name)                                                                                         | No                                    |
| `team_leave`         | A player leaves a team, including by moving to another                                                                                                                                                                                                    | `rdpl`, `player`, `team` (the team's name), `teamName` (its shown name)                                                                                         | No                                    |
| `intro_done`         | A player has finished the world intro                                                                                                                                                                                                                     | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_logout`      | A player leaves                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_respawn`     | A player has respawned                                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                | No                                    |
| `player_death`       | A player is dying                                                                                                                                                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                      | No                                    |
| `entity_death`       | A living entity other than a player is dying                                                                                                                                                                                                              | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                      | Yes                                   |
| `entity_phase`       | An entity variant moves into another health phase or back to its base, see Phases. Does not fire for a player                                                                                                                                             | `rdpl`, `entity`, `from`, `to` (phase numbers, `0` for the base)                                                                                                | No                                    |
| `entity_tick`        | Every `every` ticks (20) for each loaded entity that is not a player. Filters: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                             | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                    | No                                    |
| `projectile_hit`     | An arrow, fireball or thrown item hits an entity or a block. `entity` is the projectile, so the `entity` filter names it, such as `minecraft:arrow`. Filters: `entity`, `dimension`, `biomes`                                                             | `rdpl`, `entity` (the projectile), `shooter`, `target`, `hit` (`"entity"` or `"block"`), `pos`, `player` (when a player shot it)                                | Yes, and the impact stops             |
| `block_interact`     | A player right clicks a block                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                              | Yes                                   |
| `item_use`           | A player right-clicks with an item, in the air or on a block. A click on a block can fire it for the block and again for the item                                                                                                                         | `rdpl`, `pos` (null for a click in the air), `player`, `item`, `hand`, and `state` when a block was clicked                                                     | Yes                                   |
| `block_click`        | A player left or right clicks a block (`"cancel"` stops it)                                                                                                                                                                                               | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                              | Yes                                   |
| `entity_interact`    | A player right clicks an entity (`"cancel"` stops it)                                                                                                                                                                                                     | `rdpl`, `entity`, `player`, `hand`                                                                                                                              | Yes                                   |
| `chat`               | A player sends a chat message. A script that returns the text `"cancel"` cancels the message; any other text it returns replaces the message                                                                                                              | `rdpl`, `player`, `message`                                                                                                                                     | Yes                                   |
| `command_run`        | A command is about to run (`"cancel"` stops it)                                                                                                                                                                                                           | `rdpl`, `command`, `args`, `sender`, `player` (when a player sent it)                                                                                           | Yes                                   |
| `explosion`          | An explosion is about to break blocks. `"cancel"` keeps the blocks; entities are still hurt                                                                                                                                                               | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                               | Yes                                   |
| `advancement`        | A player earns an advancement                                                                                                                                                                                                                             | `rdpl`, `player`, `id`                                                                                                                                          | No                                    |
| `container_close`    | A player closes a pack container block                                                                                                                                                                                                                    | `rdpl`, `pos`, `player`, `container`                                                                                                                            | No                                    |
| `inventory_change`   | A slot of a player's inventory changes. While a window such as a chest is open the change is reported when it closes                                                                                                                                      | `rdpl`, `player`, `slot`, `item`                                                                                                                                | No                                    |
| `server_started`     | The server has started                                                                                                                                                                                                                                    | `rdpl` (the overworld)                                                                                                                                          | No                                    |
| `server_stopping`    | The server is about to stop                                                                                                                                                                                                                               | `rdpl` (the overworld)                                                                                                                                          | No                                    |
| `level_tick`         | Every `every` ticks (20), in each dimension                                                                                                                                                                                                               | `rdpl`, `tick`, `dimension`                                                                                                                                     | No                                    |
| `block_random_tick`  | A block gets a random tick                                                                                                                                                                                                                                | `rdpl`, `pos`, `state`                                                                                                                                          | No                                    |
| `detector_change`    | A pack block with a `detector` key sees its redstone power turn on or off. Filters: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                             | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                   | No                                    |
| `block_fall_start`   | A block starts to fall                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `entity`                                                                                                                                | No                                    |
| `block_fall_end`     | A falling block lands and is placed at its landing spot. It does not fire when the block breaks instead                                                                                                                                                   | `rdpl`, `pos`, `state`, `entity`                                                                                                                                | No                                    |
| `block_pick`         | A creative player picks a block with the middle button                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                        | No                                    |
| `loot_roll`          | A loot table has been rolled and its drops are about to appear: a chest, a block, a mob or a fishing catch. `"cancel"` clears them                                                                                                                        | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                               | Yes, and it clears the drops          |
| `item_consume`       | A player finishes using an item, such as eating or drinking                                                                                                                                                                                               | `rdpl`, `player`, `item`, `phase` (`"start"` or `"finish"`)                                                                                                     | Yes, at `start`                       |
| `item_craft`         | A player takes a crafted or smelted item out of a crafting grid or a furnace                                                                                                                                                                              | `rdpl`, `player`, `item`, `source` (`"craft"` or `"smelt"`)                                                                                                     | No                                    |
| `item_pickup`        | A player picks up a dropped item                                                                                                                                                                                                                          | `rdpl`, `player`, `item`, `phase` (`"before"` or `"after"`)                                                                                                     | Yes, at `before`                      |
| `item_toss`          | A player drops an item                                                                                                                                                                                                                                    | `rdpl`, `player`, `item`                                                                                                                                        | Yes                                   |
| `block_harvest`      | A player harvests a ripe crop by right-click, see Right-click harvest                                                                                                                                                                                     | `rdpl`, `pos`, `state` (the crop before it was harvested), `player`, `fortune`, `replant`                                                                       | No                                    |
| `trade`              | A player completes a villager trade                                                                                                                                                                                                                       | `rdpl`, `entity` (the villager), `player`, `item` (what the player got), `bought`, `boughtSecond`, `sold` (item stacks of the trade)                            | No                                    |
| `weight_tier`        | A player's carried weight moves into another tier of the item weights rule, or out of every tier                                                                                                                                                          | `rdpl`, `player`, `from`, `to` (tier numbers counted from `0`, `-1` for no tier)                                                                                | No                                    |
| `structure_place`    | A structure from a pack is written into the world: a structure map, a dungeon or a village plot. It fires once for each structure, in the chunk that holds its origin, and runs while the world generates                                                 | `rdpl`, `pos` (the structure's origin), `id` (the structure's key), `dimension`                                                                                 | No                                    |
| `structure_respawn`  | A respawning structure has been reset (its `respawn` rule ran)                                                                                                                                                                                            | `rdpl`, `pos` (the structure's origin), `id` (the structure's key), `dimension`                                                                                 | No                                    |
| `raid_start`         | A raid starts, with no player                                                                                                                                                                                                                             | `rdpl`, `raid` (the raid id), `waves` (how many waves it has)                                                                                                   | No                                    |
| `raid_wave`          | A wave of a raid arrives, with no player                                                                                                                                                                                                                  | `rdpl`, `raid`, `wave` (the wave that arrived), `waves`                                                                                                         | No                                    |
| `raid_end`           | A raid ends, won or lost, with no player                                                                                                                                                                                                                  | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` for a win)                                                                                                       | No                                    |
| `dialog_pick`        | A player picks a reply, after its `sets`, `runs`, `card` and `loot`, before the talk moves to its next node                                                                                                                                               | `rdpl`, `dialog`, `node`, `reply` (the number picked), `text` (the reply's text)                                                                                | No                                    |
| `dialog_end`         | A talk ends, after its `closes` function runs                                                                                                                                                                                                             | `rdpl`, `dialog`, `node`                                                                                                                                        | No                                    |
| `environment_change` | An environment turns on or off in a dimension, by a command or a season. Loading a saved world never fires it                                                                                                                                             | `rdpl`, `dimension`, `environment` (the first environment that turned on, or empty), `entered` and `left` (lists of names), `pos` (the dimension's spawn point) | No                                    |
| `dice_roll`          | A roll of `/rdplserver game` or of an item that `rolls` is announced, after its card rules                                                                                                                                                                | `rdpl`, `pos`, `player` (none for the console or a command block), `what`, `total`                                                                              | No                                    |
| `key_press`          | A player presses a keybind of a pack, after the keybind's `runs` has started. The keybind's `cooldown` applies first, so a press inside it fires nothing. See Keybind files                                                                               | `rdpl`, `player`, `keybind` (the keybind's id)                                                                                                                  | No                                    |
| `stage_change`       | A stage is added to or removed from a player, by a command, a script or another mod, on a pack's tag stages or on GameStages when it is present. It fires once for each real change: adding a stage the player already holds fires nothing                | `rdpl`, `player`, `stage` (the stage name), `change` (`"added"` or `"removed"`), `added` (`true` for an added stage)                                            | No                                    |
| `air_click`          | A player left clicks at nothing: the arm swings with no block and no entity hit. It fires for the main hand only, never when the same tick hit an entity or a block, never when the server finds a block in the player's reach, and never for a spectator | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                   | No                                    |
| `claim_enter`        | A player enters a claim                                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                                       | No                                    |
| `claim_leave`        | A player leaves a claim                                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                                       | No                                    |
| `claim_denied`       | A claim stops a player                                                                                                                                                                                                                                    | `rdpl`, `player`, `claim`                                                                                                                                       | No                                    |
| `zone_denied`        | A zone rule stops a player. Filters: `zone`                                                                                                                                                                                                               | `rdpl`, `player`, `zone`                                                                                                                                        | No                                    |
| `item_lock_hit`      | An item lock stops a player. Filters: `lock`                                                                                                                                                                                                              | `rdpl`, `player`, `lock`, `item` (the locked stack)                                                                                                             | No                                    |
| `carry_pickup`       | A player picks up a block to carry it                                                                                                                                                                                                                     | `rdpl`, `player`, `item` (the block)                                                                                                                            | No                                    |
| `carry_putdown`      | A player puts a carried block down                                                                                                                                                                                                                        | `rdpl`, `player`, `item` (the block)                                                                                                                            | No                                    |
| `soulbound_keep`     | A player keeps a soulbound item                                                                                                                                                                                                                           | `rdpl`, `player`, `slot`, `item`                                                                                                                                | No                                    |
| `sleep_start`        | A player goes to sleep                                                                                                                                                                                                                                    | `rdpl`, `player`                                                                                                                                                | No                                    |
| `sleep_end`          | A player wakes up                                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                | No                                    |
| `first_join`         | A player joins for the first time                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                                | No                                    |
| `data_change`        | A data value changes. Filters: `data`                                                                                                                                                                                                                     | `rdpl`, `player`, `data`                                                                                                                                        | No                                    |
| `gate_spent`         | A gate is spent. Filters: `gate`                                                                                                                                                                                                                          | `rdpl`, `player`, `gate`                                                                                                                                        | No                                    |
| `biome_enter`        | A player enters a biome                                                                                                                                                                                                                                   | `rdpl`, `player`, `biome`                                                                                                                                       | No                                    |
| `structure_enter`    | A player enters a structure                                                                                                                                                                                                                               | `rdpl`, `player`, `structure`                                                                                                                                   | No                                    |
| `cave_region_enter`  | A player enters a cave region                                                                                                                                                                                                                             | `rdpl`, `player`, `region`                                                                                                                                      | No                                    |
| `portway_refused`    | A portway trip is refused. Filters: `portway`, `network`                                                                                                                                                                                                  | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                | No                                    |
| `portway_arrive`     | A player arrives by a portway. Filters: `portway`, `network`                                                                                                                                                                                              | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                                | No                                    |
| `turn_start`         | A turn starts, with no player. Filters: `group`                                                                                                                                                                                                           | `rdpl`, `group`                                                                                                                                                 | No                                    |
| `turn_end`           | A turn ends, with no player. Filters: `group`                                                                                                                                                                                                             | `rdpl`, `group`                                                                                                                                                 | No                                    |
| `season_change`      | The season changes, with no player                                                                                                                                                                                                                        | `rdpl`, `season`, `from`, `to`                                                                                                                                  | No                                    |
| `craft_denied`       | A player is stopped from crafting                                                                                                                                                                                                                         | `rdpl`, `player`, `rule`, `output`                                                                                                                              | No                                    |

A script whose final value is the string `"cancel"` cancels the event, for the events the table marks. `item_consume` and `item_pickup` are the exception: each fires twice, told apart by `phase`. An entry with `cancel` or `denyCancels` runs at `start` or `before`, every other entry at `finish` or `after`, so a script that only returns `"cancel"` does not cancel these two. If a zone rule or another mod already canceled an event, no script sees it. `entity_despawn` does not fire for kills, chunk unloads or `/kill`.

Every event that has filter keys reads `dimension`, `biomes`, `caveRegions`, `structure`, `season` and `claim`, and also `team` and `rank` when a player or entity can be involved. There are two exceptions:

- `level_tick`, `environment_change` and `season_change` read `dimension` and `season` only.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` and the `pack:` events read none.

`rank` takes a rank definition's key, or a list of keys, and matches when the entity the event is about carries one of those ranks. A key without a namespace takes the namespace of the pack file the filter is in. Events whose entity has no rank never match a filter with `rank`. `rdpl.rank(entity)` gives a script the same key as text, or an empty string for an entity without a rank. A mob's rank is rolled when it joins the world, and `entity_spawn` runs after that, so `rdpl.rank(entity)` already answers in an `entity_spawn` script.

If the filter has a key the event does not read, the entry is skipped and the log says `the <event> event does not read the filter key '<key>', skipping the entry`.

More on these events:

- `entity` takes ids and the kinds `#monster`, `#creature`, `#ambient`, `#water_creature` and `#skeleton`.
- In `loot_drop`, `entity` is the mob that died and `item` is the item its killer holds. In `entity_travel`, `entity` is the entity that travels.
- `loot_roll` fires once for each roll of a loot table, after the drops of disabled items are removed. It fires for every loot table, a mob's death table included, so a mob death fires both `loot_drop` and `loot_roll`. `entity` is the mob the table belongs to, and is empty for a chest. `player` is the player who killed the mob or opened the chest, and is empty when no player caused the roll, as with a hopper or a command. `pos` is the mob's position, else the player's, else the world origin.
- `table` and `targetType` take one value or a list. `table` matches the full id (`shrine:chests/vault`) or the id without its namespace (`chests/vault`). `targetType` is `chest` for a path that starts with `chests/`, `block` for `blocks/`, `entity` for `entities/`, `fishing` for `gameplay/fishing` and `other` for any other path.
- A `loot_roll` script does not fire again for a roll its own commands cause.
- `player_tick` and `server_tick` run every 20 ticks unless `every` says otherwise.
- `server_tick` runs once for the server, on the overworld's clock, and has no player.
- `detector_change` fires at the end of the world tick, after the block's `powered` state has changed. `state` is the detector's state after the flip and `powered` is the new value. It has no player and cannot be cancelled, so a card or dialog in `runs` needs a `runsFor` of `everyone`, `dimension` or `claim`. A detector placed beside power does not fire for the power it already had.

A script for one of the new event kinds that fails or runs past the time limit is turned off until the next reload, and the log says `Script <name> is turned off until the next reload`. Scripts for the other events keep running.

The new kinds:

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` fires once, in the overworld, when a map reset finishes; `swept` is the number of entities the reset removed. It has no `entity` or `player`.
- `gate_open` fires when a gate opens for a player, which also happens when a card or command opens it; `gate` is the gate key. `gate_unlock` fires at the same moment; `gate_refused` fires whenever a gate turns a player back, from a portal, a portway or a container upgrade.
- `portal_lit` and `portal_travel` name the portal block in `portal`, `portway_activate` and `portway_travel` the portway block in `portway` and its `network`, `portway_travel` also sets `from` to the portway it leaves, empty for an item, and `to` to the one it travels to, and `container_open` the container block in `container`. Each reads the `dimension`, `entity`, `item`, `rank`, `biomes` and `caveRegions` filter keys plus the key of its own name: `gate` for `gate_open`, `gate_unlock` and `gate_refused`, `portal`, `portway` or `container`. The value is an id, a bare path such as `ember_portal`, or a list of them.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```
- `firework_burst` fires when a rocket of an item with a `firework` detonates; `firework` is the item name and `pos` the block position of the burst. It has no `player`.
- `card_show` fires after a card rule showed its card to a player; `card` is the rule key.
- `board_move` fires after a move is played, before a game it ends is closed; `from` and `to` are the squares as text, such as `e2`, `player` is the first online player who holds the side that moved, and it is empty when the computer moved. `board_end` fires when the result is set; it has no `player`. Both place `pos` at the board's start position.
- `bell_ring` fires on the server just before a pack's bell block rings, whether a player clicked it, a projectile hit it or redstone powered it. `pos` and `state` are the bell's, `player` is the player who clicked it and is empty for a projectile or redstone, and `"cancel"` leaves the bell silent. It reads the `block` filter as well as `dimension`.
- A cancelled `projectile_hit` leaves the projectile flying on: it is not removed, does no damage and does not stick. The entry runs once for each entity or block the projectile passes through, and later ticks inside the same target are cancelled without running it again. A thick wall runs it once for each block the projectile crosses.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```
- `hearts_change` fires after a hearts reward or loss was granted and the hearts were applied; `reward` is the entry's `id` and `loss` is `true` for a loss. It reads the `dimension`, `entity`, `item`, `rank`, `biomes` and `caveRegions` filter keys, as do `player_downed`, `player_revived` and `exposure_level`.
- `player_downed` fires after the card rules for a player who went down; `by` is the entity that dealt the blow, empty when there was none. `player_revived` fires after a teammate revived a player; `by` is the reviver.
- `exposure_level` fires after the cards when a player's level in a hazard changes; `hazard` is the hazard's file name, `from` and `to` are the old and new levels, and `0` means not exposed. It does not fire for the first reading after a player joins.
- `round_start` fires once, in the overworld, when a round opens, before the `round_start` cards. `round_end` fires once, in the overworld, when a round's objective ends, before the `round_end` cards; `objective` is the objective's name and `winner` the shown name of the winner, empty when the round has none. Neither has an `entity` or a `player`, and neither reads a filter key.
- `team_join` and `team_leave` fire after the `team_joined` and `team_left` cards, for a player who is online; `team` is the team's name and `teamName` the name it is shown by. Moving from one team to another fires `team_leave` and then `team_join`. `intro_done` fires after a player finishes the world intro, once per showing. All three read the `dimension`, `entity`, `item`, `rank`, `biomes` and `caveRegions` filter keys.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```
- `dice_roll` fires for every roll that names what was rolled: `coin`, a notation such as `2d6`, a pack die or a deck. `what` is that name, with the notation written out the way the `roll` card key reads it, and `total` is the number the roll came to (a deck gives the drawn card's place in the deck, counted from 1). Rolls that pick a player, a team or a tiebreak winner fire nothing. It reads `dimension`, `entity`, `item` and `rank`.
- `order_done` fires when a work order is filled, once for each player it rewards, after the order's own rewards; `sign` is the order's `sign` word, empty when it has none.
- `player_logout` fires when a player leaves the server. `player_respawn` fires after a player respawned or came back from the End.
- `player_death` fires when a player dies and `entity_death` when any other living entity dies, both before the drops. They have `attacker` and `damageType` like `entity_hurt`. `"cancel"` stops an `entity_death`, with `saveHealth` setting the health the entity is left with, and does nothing for `player_death`. `entity` is the one that died.
- `block_interact` fires on the server when a player right clicks a block, once per hand. It has `state`, `facing` (the clicked face as text) and `hand`, and `"cancel"` stops the click. It reads the `block` filter as well as `dimension`, `entity` and `item`.
- `entity_hurt` also gets `hurt`. `hurt.getAmount()` is the damage and `hurt.setAmount(value)` replaces it with a number of zero or more. Both are the damage before armor, so armor and enchantments still reduce what the entity finally takes; zero cancels the hit's damage.
- `loot_drop` clears all the drops of the mob when the script returns `"cancel"`.
- `block_break` gets `drops`, an object with `drops.clear()`, which removes every drop of the block, and `drops.add(item, count)`, which adds a stack of at most 32 per break. It changes the drops only when the block drops items and the break is not canceled.

`drops`, in `loot_drop`, is the list of the mob's drops. `drops.size()` returns the number of stacks, `drops.stack(index)` returns the item stack at an index, `drops.remove(index)` removes one stack, `drops.clear()` removes all of them, and `drops.add(item, count)` adds a stack that appears where the mob died. A script can add at most 32 stacks per death. Adding more stops the script with `A loot_drop script can add at most 32 stacks`. An unknown item or a count below 1 stops it with `Unknown item`. Both are script errors like any other.

`drops`, in `loot_roll`, is the list the table rolled, and it has the same methods. The 32 stack limit is per roll, and the error reads `A loot_roll script can add at most 32 stacks`.

`mod_event` lets a script listen to an event of another mod, or to one of the game's own, by its class name. Put the full class name in `class`. The log reports and ignores the entry in these cases:

- `class` is missing: `a mod_event needs a class`.
- No such class exists: `the class <name> was not found`.
- The class is not an event class that can be listened for: `the class <name> is not a Forge event`.
- `bus` names no known bus: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- The class is abstract and `subclasses` is not `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge posts most events on the `forge` bus, the default. Some world generation events under `net.minecraftforge.event.terraingen` go on their own buses. On `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` and `BiomeEvent$CreateDecorator`. On `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` and `OreGenEvent$GenerateMinable`. The other events of that package, such as `PopulateChunkEvent$Pre` and `DecorateBiomeEvent$Post`, stay on `forge`. An entry whose class is posted on another bus than its `bus` is kept, and the log warns `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Every entry that is kept logs the line `mod_event hears <name> on the <bus> bus`, so the log shows what each entry listens to.

Only that exact class counts unless `subclasses` is `true`. With it, an event of any class that extends `class` fires the script too, and the log line ends with `, and every event that extends it`. The script runs on the server thread only, in the world of the event's entity or world, or in the overworld when the event has neither. An event of the same class that the script itself causes does not run it again. The script gets `rdpl`, `event` (the event object) and `player` (the player the event is about, or `null`). For an anvil update (`net.minecraftforge.event.AnvilUpdateEvent`) that is the player at the anvil, and the script runs in that player's dimension. For an enchanting level event (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) the script runs in the table's dimension, `pos` is the table, and `player` is the nearest player within 8 blocks of it, or `null`. The `filter` of a `mod_event` takes `dimension`, and `rank` for the entity the event is about. `every` and the other keys work as for any event. A `"cancel"` result cancels the event if the event can be canceled.

#### Hooks outside the loader bus

Some mods keep their own event bus and never post to Forge. A `mod_event` entry with a `hook` instead of a `class` registers one listener on that bus, through a method the mod offers for it, and runs the script each time the mod calls the listener.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Key      | Required | Value | What it does                                                                                                                                                       |
| -------- | -------- | ----- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `class`  | yes      | text  | The full name of the class that holds the method, or the class that holds `field`                                                                                  |
| `field`  | no       | text  | A static field of `class` whose value is the object to call the method on. Leave it out when the method is static                                                  |
| `method` | yes      | text  | The method that takes the listener. It must take exactly one parameter, and that parameter must be an interface. Name one of several overloads as `register(Type)` |

The entry takes `hook` or `class`, never both, and `hook` is read only for a `mod_event`. `every`, `filter` with `dimension` and `rank`, and the other keys work as for any `mod_event`. The script gets `args`, the list of the arguments the mod passed to the listener, and `rdpl`. It also gets `player` when one of the arguments is a player. A `"cancel"` result is returned to the mod only when the listener method returns a boolean.

When the mod calls the listener on the server thread, the script runs at once. A call from the client main thread is dropped. A call from any other thread while a server runs is put in a queue of 256, which the next server tick starts by running, and the mod gets the zero value back at once. Once the queue is full, new calls are dropped. With no server running, the call is dropped.

A class that is not loaded yet, or a field that has no value yet before the server starts, is not an error: the entry waits and is tried once more when the server has started. On a reload after the server has started, the same case is refused at once. A reload registers no second listener for a hook that already has one.

| Case                                 | Line                                                                                                       |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------- |
| Not ready before the server starts   | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                    |
| Listener registered, first time only | `<id>: mod_event hook registered one listener through <key>`                                               |
| Entry loaded, each load              | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                               |
| Class missing                        | `<id>: hook class <class> was not found, ignoring it`                                                      |
| Field missing                        | `<id>: hook field <field> was not found in <class>, ignoring it`                                           |
| Field unreadable                     | `<id>: hook field <field> could not be read: <error>, ignoring it`                                         |
| Field empty                          | `<id>: hook field <field> of <class> has no value, ignoring it`                                            |
| Method missing                       | `<id>: hook method <method> was not found in <class>, ignoring it`                                         |
| Several overloads                    | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`         |
| Not static, no field                 | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                        |
| Wrong parameter count                | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                    |
| Parameter is not an interface        | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                |
| The mod's call failed                | `<id>: the mod_event hook call <key> failed: <error>`                                                      |
| `hook` on another event kind         | `<id>: hook is only read for a mod_event, ignoring the entry`                                              |
| `hook` and `class` together          | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                         |
| `class` or `method` missing          | `<id>: a hook needs a class and a method, ignoring it`                                                     |
| Queue full                           | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, once per burst |

In these lines `<id>` is the pack namespace and the entry file, and `<key>` is the class, the field if any, and the method written as `class.field#method`, such as `mymod.api.MyBus.INSTANCE#register`.

#### Messages from a client

A client script sends the server a message with `rdpl.send(name, values)`, and a script event entry named `pack:<name>` with `"from": "client"` receives it. The server only listens to what the entry accepts.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

On the client, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` sends it. The name is `<namespace>:<path>` in lower case, and the entry's `event` is `pack:` and that name.

| Key       | Required        | Value                | Default  | What it does                                                                                                                                                                                                                                                                                                                                                         |
| --------- | --------------- | -------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | no              | `server` or `client` | `server` | `client` makes the entry hear messages from clients, and only those: a `pack:` event a server script emits never reaches it. Only read for a `pack:` event. Any other value is logged and the entry ignored                                                                                                                                                          |
| `accepts` | `from` `client` | object               | none     | The values the message may hold, one rule per name. A list is the allowed texts or numbers. `{ "min": 1, "max": 5 }` is a number in that range. `{ "length": 40 }` is text of at most that many characters. Every named value must be there, and any other value drops the whole message. Only read for a `from` `client` entry, and the entry is ignored without it |
| `every`   | no              | int ticks            | `1`      | For a `from` `client` entry, the least time between two messages of that name from one player. A message sooner than that is dropped, and nothing is logged                                                                                                                                                                                                          |

The entry's script runs on the server for the sending player. It gets `rdpl`, `player`, `pos` (the block the player stands in) and `message`, an object holding the checked values. They are never spread into the other names, so a client cannot overwrite `rdpl` or `player`. The entry's `runs`, `when`, `cancel` and `deny` work as for any entry.

A message holds a flat object of text, numbers and `true` or `false`, at most 2048 bytes of JSON, under a name of at most 96 characters. `rdpl.send` refuses a bad name, a nested value or too much text as a script error and sends nothing. The server drops a message with no matching entry, one the `accepts` rules do not pass, or one that is malformed or too big. A drop is logged once per name and reason until the next reload:

`Client message '<name>' from <player> dropped: <reason>`

where the reason is `no entry`, `not accepted` or `malformed`. An entry with an unknown `from`, a `from` `client` with no `accepts` or a name that is not `pack:`, or an `accepts` on an entry that is not `from` `client`, is logged and ignored. A bad rule in `accepts` ignores the entry too.

### Keybind files

`<namespace>/keybinds/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. Each file declares one key. The client adds it to the controls screen under its `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

When the player presses the key, the client sends only the keybind's id to the server. The server then starts `runs` for that player, if there is one, and fires any `key_press` script entry for the keybind. Both wait for `cooldown`, counted in ticks and checked on the client and on the server. The client can only say which declared key was pressed, so a keybind needs no client script and no list of accepted values.

The keybind's id is its namespace and file name without `.json`, such as `mypack:board`. A `key_press` entry names it with the `keybind` filter key.

`command` gives vanilla clients the same action through a pack command: running it does what a press does, with the same cooldown, the same function and the same `key_press` entry.

A keybind is an RDPL client feature, like a texture, so a vanilla client does not get the key. On 1.12.2 a keybind added by a resource reload appears without a restart.

| Key        | Required | Value           | Default | What it does                                                                                                                                                                                                              |
| ---------- | -------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | yes      | key name        | none    | A key the game knows, such as `key.keyboard.g`. An unknown name is logged and the key is not registered                                                                                                                   |
| `name`     | yes      | text            | none    | The label in the controls screen. A language key such as `key.mypack.board` is translated there, plain text shows as written. A name with a colon, or one another keybind already uses, is logged and the file is ignored |
| `category` | no       | text            | `RDPL`  | The group the key sits under in the controls screen                                                                                                                                                                       |
| `runs`     | no       | text            | none    | Started for the player on a press, in the forms a script event's `runs` takes: a function, `card:<id>`, `dialog:<id>` or `command:<line>`                                                                                 |
| `cooldown` | no       | int ticks       | `0`     | The least time between two presses of this key. A value below `0` counts as `0`                                                                                                                                           |
| `command`  | no       | lowercase name  | none    | A pack command with this name, made of lowercase letters, digits and underscores. It needs a `runs` that is a function. Otherwise the command is logged and dropped, and the keybind still works                          |
| `when`     | no       | object          | none    | The conditions every other file takes, as in a dialog's `when`, checked on the client before the press is sent. Also takes `script` or `scriptFile` with a truthy result                                                  |
| `requires` | no       | list of strings | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                  |

A file with no `key` or no `name` is logged and ignored.

A `when`, or a `script` that returns a falsy result, is checked on the client before the press is sent, and an unmet one sends nothing. A `when` with a server-only key makes the whole file ignored. A reload with a changed default key or category keeps the player's own rebind. A renamed or removed keybind stays listed but does nothing until a restart. A duplicate `name` is refused with an error.

### Mod name files

`<namespace>/mod_names/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. Each file renames one loaded mod: its entry in the Forge mod list, and the mod-name line that JEI and HWYLA show in item tooltips, which reads the same name.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Key           | Required       | Value           | Default | What it does                                                                             |
| ------------- | -------------- | --------------- | ------- | ---------------------------------------------------------------------------------------- |
| `mod`         | yes            | mod id          | none    | The mod to rename. A file with no `mod` is logged and ignored                            |
| `name`        | one of the two | text            | none    | The new name of the mod                                                                  |
| `description` | one of the two | text            | none    | The new description of the mod in the mod list                                           |
| `requires`    | no             | list of strings | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition |

A file needs at least one of `name` and `description`. A mod that is not loaded is ignored with a log line, and when two files name the same mod, the later one replaces the earlier. Mod name files are an RDPL client feature, so they are off when the `vanillaClients` option of the server config is on.

### HUD files

`<namespace>/hud/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. Each file draws one row of parts on the in-game HUD. The client draws it from synced values the server sends, so a server script that sets a synced value moves the bar. No script runs on the client for it, unless a part is of type `script`, see [HUD scripts](#hud-scripts).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

The parts sit in one row, left to right, with a small gap between them. A `line` takes no room in the row. Each part's `x` and `y` move it from its place. The file's `offset` moves the whole row from its anchor. A part that is not usable is logged and skipped, and a file with no usable part is logged and ignored.

In `value` and `max`, a `{name}` that is the whole value reads the synced number of that name. In `text`, `{name}` is replaced by the synced value, and `{name|fallback}` shows the fallback while nothing is set.

These values are built in, and a part reads them by name in `value`, `max` and `text` like a synced value. The file's `show` checks do not see them:

| Name            | Value                                                                                                                        |
| --------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `weight`        | The carried weight, under the item weights rule, as the weight bar counts it                                                 |
| `weight_max`    | The player's weight limit, bonuses included                                                                                  |
| `season`        | The current season name, as text                                                                                             |
| `day`           | The day count of the world                                                                                                   |
| `hunger`        | The player's food level, from 0 to 20                                                                                        |
| `screen_width`  | The width of the screen in GUI-scaled pixels                                                                                 |
| `screen_height` | The height of the screen in GUI-scaled pixels                                                                                |
| `mouse_x`       | The mouse's horizontal place in GUI-scaled pixels. With no screen open the mouse reads the center of the screen              |
| `mouse_y`       | The mouse's vertical place in GUI-scaled pixels, counted from the top. With no screen open it reads the center of the screen |

A synced value of the same name never shows through: the built-in wins.

File keys:

| Key        | Required | Value                                                                                                | Default      | What it does                                                                                |
| ---------- | -------- | ---------------------------------------------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------- |
| `requires` | no       | list of strings                                                                                      | none         | Mod ids, pack namespaces or `config:` options that must be present                          |
| `anchor`   | no       | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` or `bottom_right` | `top_left`   | Where the row sits on the screen. Any other value is logged and the file is ignored         |
| `offset`   | no       | `[x, y]`, two whole numbers                                                                          | `[0, 0]`     | Moves the row from its anchor, in pixels. Any other count is logged and the file is ignored |
| `show`     | no       | object                                                                                               | always shown | When the row shows, with the show keys below                                                |
| `parts`    | yes      | list of objects                                                                                      | none         | The parts, drawn left to right. See the part keys below                                     |

Show keys. Without a `show` the row is always shown, and every key is tested when the row is drawn:

| Key        | Required | Value                                 | Default | What it does                                                                                                                                  |
| ---------- | -------- | ------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | no       | synced value name                     | none    | The synced value the keys below test. Without `synced` they test nothing                                                                      |
| `is`       | no       | text, number or true/false            | none    | With `synced`: the value must equal this                                                                                                      |
| `isNot`    | no       | text, number or true/false            | none    | With `synced`: the value must not equal this                                                                                                  |
| `atLeast`  | no       | number                                | none    | With `synced`: the value must be a number, equal to or above this                                                                             |
| `atMost`   | no       | number                                | none    | With `synced`: the value must be a number, equal to or below this                                                                             |
| `above`    | no       | number                                | none    | With `synced`: the value must be a number strictly above this                                                                                 |
| `below`    | no       | number                                | none    | With `synced`: the value must be a number strictly below this                                                                                 |
| `set`      | no       | boolean                               | `true`  | With `synced`: `true` needs the value set, by a default too. `false` shows the row only while the value is not set                            |
| `data`     | no       | one check or a list of them           | none    | Checks as in the synced data section, every one must hold                                                                                     |
| `stage`    | no       | stage name, or a list                 | none    | Shown only while the client holds every listed stage                                                                                          |
| `notStage` | no       | stage name, or a list                 | none    | Hidden while the client holds any listed stage                                                                                                |
| `holds`    | no       | item id, `#` tag, or `*`              | none    | Shown only while the main or the off hand holds a matching item                                                                               |
| `screen`   | no       | `none`, `any`, or a screen class name | any     | `none` shows only with no screen open, `any` only while one is open. A class name, such as `GuiInventory`, matches that screen, ignoring case |
| `when`     | no       | object                                | none    | Conditions as in [Client events](#client-events). A server-only key logs one error and is ignored, and the other keys still count             |

Part keys. Every part takes `type` (required), `x`, `y` (whole numbers, default `0`) and `alpha` (0 to 1, default `1`):

| Key         | Used by                               | Value                                                                      | Default                                                  | What it does                                                                                                                  |
| ----------- | ------------------------------------- | -------------------------------------------------------------------------- | -------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `type`      | every part                            | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` or `script` | none                                                     | Which part to draw. Any other value is logged and the part skipped. A `script` part also takes `script` or `scriptFile`       |
| `text`      | `text`                                | text with `{name}` or `{name\|fallback}`                                   | empty                                                    | The text drawn. Its width is measured from the text                                                                           |
| `texture`   | `icon` required, `rectangle` optional | texture path, `namespace:path`                                             | none                                                     | The picture drawn. An icon with no texture is logged and skipped. A rectangle with one draws the picture instead of its color |
| `item`      | `item` required                       | item id                                                                    | none                                                     | The item drawn. An item with no item is logged and skipped                                                                    |
| `value`     | `bar`                                 | number, or `{name}` for a synced number                                    | `0`                                                      | How full the bar is, against `max`                                                                                            |
| `max`       | `bar`                                 | number, or `{name}` for a synced number                                    | `100`                                                    | The value that fills the bar                                                                                                  |
| `color`     | `bar`, `rectangle`, `line`            | hex color                                                                  | `#FFFFFF`                                                | The fill of a bar, the color of a rectangle or of a line                                                                      |
| `back`      | `bar`                                 | hex color                                                                  | `#000000`                                                | The background behind a bar                                                                                                   |
| `from`      | `gradient`                            | hex color                                                                  | `#FFFFFF`                                                | The start color of a gradient                                                                                                 |
| `to`        | `gradient`; `line` required           | hex color for a gradient; `[x, y]` for a line                              | `#000000` for a gradient                                 | For a line, the end point, relative to the part's place                                                                       |
| `direction` | `gradient`                            | `vertical` or `horizontal`                                                 | `vertical`                                               | The way the gradient runs. Any other value reads as `vertical`                                                                |
| `width`     | every part but text                   | whole number of pixels                                                     | bar `80`; icon, item, rectangle, gradient `16`; line `1` | The width of the part                                                                                                         |
| `height`    | every part but text and line          | whole number of pixels                                                     | bar `8`; others `16`                                     | The height of the part                                                                                                        |

A hex color takes the same form as anywhere else in a definition, with or without a leading `#`.

### Client events

`assets/<namespace>/scripts/client/*.json` (RDPL client)

The file name is yours to choose, only the folder is read, and several files stack. A client event runs on the client. Each entry names an event kind and at least one action: show or hide HUD elements, play a sound, add a debug line, set a block highlight color, or run a script. An entry with none of those is logged and ignored. A client event has no `runs` or `cooldown`, and sends nothing to the server by itself; for a press use a keybind, and for a message a script's `rdpl.send`.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| Kind              | Fires                                                                                                                                      |
| ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `client_start`    | Once, on the first client tick after the game starts. It has no player, so an entry with `when` never runs                                 |
| `client_login`    | Each time the client joins a world                                                                                                         |
| `client_logout`   | When the client leaves a world. It has no player, so an entry with `when` never runs                                                       |
| `client_tick`     | Every `every` client ticks, for the player. `every` defaults to `20` and must be at least `1`                                              |
| `debug_text`      | Each time the F3 screen is built, while debug info shows. Its `line` is added to the left, or the right with `side`                        |
| `block_highlight` | Each time the outline of a block is about to be drawn. The entry draws a box in its `color` at its `alpha` in place of the vanilla outline |
| `tooltip`         | Each time an item tooltip is built, after the pack's own tooltip rows. Only its script runs                                                |
| `screen_open`     | Before a screen opens, never for a screen closing. `"cancel"` keeps the screen from opening                                                |
| `key_press`       | When the key of a keybind file is pressed, as the server hears it. The entry names the keybind in `key`                                    |
| `client_event`    | When a Forge event of the class in `class` is posted on the client, while there is a player                                                |

`hud_draw` is not a kind of its own: it is a script part of a HUD file, see [HUD scripts](#hud-scripts). `screen_close` is refused at load with `not available on this version yet`.

A client event takes a `filter` with `dimension`. The `tooltip` event adds `item` and `food`, and `block_highlight` adds `block`, `item` and `food`. `every` counts only on `client_tick`; on any other kind it is logged and ignored.

Client event keys:

| Key          | Required                | Value                                          | Default   | What it does                                                                                                 |
| ------------ | ----------------------- | ---------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------ |
| `requires`   | no                      | list of strings                                | none      | Mod ids, pack namespaces or `config:` options that must be present                                           |
| `event`      | yes                     | one of the kinds above                         | none      | The kind of event. An unknown or missing kind is logged and the entry ignored                                |
| `every`      | no                      | int ticks, at least 1                          | `20`      | Client ticks between runs, for `client_tick` only                                                            |
| `filter`     | no                      | object                                         | all       | The filter keys above                                                                                        |
| `when`       | no                      | object                                         | none      | Conditions the client can test. A key it cannot read refuses the entry and the log names the key (see below) |
| `show`       | no                      | list of HUD file ids                           | none      | Shows these HUD elements again, such as `mypack:mana`                                                        |
| `hide`       | no                      | list of HUD file ids                           | none      | Hides these HUD elements until a `show` for the same id runs                                                 |
| `sound`      | no                      | sound event id                                 | none      | Plays this sound. An unregistered id is logged once and plays nothing                                        |
| `volume`     | no                      | number                                         | `1.0`     | The volume of the sound                                                                                      |
| `pitch`      | no                      | number                                         | `1.0`     | The pitch of the sound                                                                                       |
| `line`       | `debug_text` required   | text with `{name}` placeholders                | none      | The F3 line added. Only allowed on `debug_text`, and required there                                          |
| `side`       | no                      | `left` or `right`                              | `left`    | Which F3 column the line goes in. Only for `debug_text`                                                      |
| `color`      | no                      | hex color                                      | `#000000` | The color of the box. Only for `block_highlight`                                                             |
| `alpha`      | no                      | number from 0 to 1                             | `0.4`     | The see-through level of the box. Only for `block_highlight`                                                 |
| `script`     | no                      | text                                           | none      | Inline JavaScript to run, see [Client scripts](#client-scripts). Not with `scriptFile`                       |
| `scriptFile` | no                      | path                                           | none      | A path under `scripts/` in the same namespace, ending in `.js`                                               |
| `key`        | `key_press` required    | keybind id                                     | none      | The keybind the entry listens to, such as `mypack:board`. Only for `key_press`                               |
| `class`      | `client_event` required | text                                           | none      | The full name of the event class to listen for, as in a `mod_event`. Only for `client_event`                 |
| `priority`   | no                      | `highest`, `high`, `normal`, `low` or `lowest` | `low`     | The priority the event is listened for at. Only for `client_event`                                           |
| `bus`        | no                      | `forge`, `terrain_gen` or `ore_gen`            | `forge`   | The event bus the class is posted on. Only for `client_event`                                                |
| `subclasses` | no                      | boolean                                        | `false`   | `true` also runs the entry for every event class that extends `class`. Only for `client_event`               |

The client can test biomes, dimension, the clock keys, season, environments, advancement, gameMode, worn, holds, data, stage tags, team, notTeam, anyTeam and dietAtLeast. It cannot test structures, caveRegions, gate, portway, network, via, or objective with scoreAtLeast, luckAtLeast or luckAtMost, and an entry using one is skipped with an error. Such an entry is logged as `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Use the rest of the `when` keys as on the server. A `when` with a `script` is refused too: `a client event cannot use a when script, ignoring the entry`.

#### Client scripts

A client entry with `script` or `scriptFile` runs it on the client thread each time the event fires, after the entry's `filter` and `when` pass. The script gets the client [rdpl object](#the-client-rdpl-object), `player` (also `null` where noted) and the values of its kind:

| Kind                                                           | The script also gets                                                                                                                                    | A `"cancel"` result                                                 |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nothing more. `client_start` and `client_logout` have no player, so `player` is `null`                                                                  | Skips the entry's own `show`, `hide` and `sound`                    |
| `tooltip`                                                      | `item` (the stack), `lines` (the tooltip rows as a list that the script edits in place), `advanced` (true with F3+H on). `filter.item` picks the item   | Nothing                                                             |
| `screen_open`                                                  | `screen` (the simple class name of the new screen, such as `GuiInventory`) and `title` (the container's name for a container screen, otherwise empty)   | The screen does not open, and later entries do not run              |
| `key_press`                                                    | `key` (the keybind id)                                                                                                                                  | Skips the entry's own `show`, `hide` and `sound`                    |
| `debug_text`                                                   | `left` and `right`, the lists of lines the pack adds to the F3 columns. They hold only the pack's own lines, the `line` rows first, also under BetterF3 | Nothing                                                             |
| `block_highlight`                                              | `pos` and `state` of the block looked at                                                                                                                | Hides the box. Without it the box the entry would draw anyway stays |
| `client_event`                                                 | `event`, the event object. The entry is skipped while there is no player                                                                                | Cancels the event when it can be canceled                           |

A script with an entry's `show`, `hide` or `sound` runs first, and those actions follow unless it returned `"cancel"`.

#### HUD scripts

A HUD file part of type `script` draws with code. The row's `show` still decides whether it is drawn, and a `script` part takes no room in the row.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

A `script` part takes `script` or `scriptFile`. A `hud_draw` entry in `scripts/client` is refused at load. The script gets `width` and `height` (the size of the screen) and `draw`, which works only during that run and is a script error after it:

| Call                                                     | What it draws                                                          |
| -------------------------------------------------------- | ---------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | The text at that place, in a hex color                                 |
| `draw.bar(x, y, width, height, value, max, color, back)` | A bar filled `value` out of `max` in `color`, over a `back` background |
| `draw.icon(texture, x, y, width, height)`                | The picture of a texture path, `namespace:path`                        |
| `draw.item(item, x, y)`                                  | The item of that id, 16 pixels                                         |
| `draw.rect(x, y, width, height, color, alpha)`           | A filled rectangle, with `alpha` from 0 to 1                           |

Calls are in order, so a later one draws over an earlier one. `x` and `y` are pixels from the top left of the screen, not from the file's `anchor`.

### Registry scripts

`<namespace>/scripts/registries/*.json`

The file name is yours to choose, only the folder is read, and several files stack. A registry script adds objects to a game registry while the game loads, which a pack otherwise cannot do. Like blocks and items, it needs the `content` category with `load` on and `vanillaClients` off.

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| Key          | Required       | Value           | Default | What it does                                                                                     |
| ------------ | -------------- | --------------- | ------- | ------------------------------------------------------------------------------------------------ |
| `requires`   | no             | list of strings | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition         |
| `registry`   | yes            | registry name   | none    | The registry to add to, named as Forge names it, such as `minecraft:items` or `minecraft:blocks` |
| `script`     | one of the two | text            | none    | Inline JavaScript to run                                                                         |
| `scriptFile` | one of the two | path            | none    | A path under `scripts/` in the same namespace, ending in `.js`                                   |

The script runs once, when that registry opens for registration, after every mod has registered its own objects. It gets two values:

- `registry` has one method, `register(name, object)`, which adds `object` under `name`.
- `java(className)` returns a Java class by its full name, so the script can build the object. Every script kind gets it, not only registry scripts. A class that does not exist fails with `The class <name> was not found`.

The script does not get `rdpl`, because no world exists yet.

`register` logs a message and does not register the object, and the script keeps running, in these cases:

- The object is not the kind the registry holds: `is not a <type>, not registering it`.
- The name is not in the pack's own namespace: `is not in the pack namespace <namespace>, not registering it`.
- The name is already taken: `is already registered in <registry>, skipping it`.
- The registry itself rejects the object: `could not be registered`.

A success logs `Script <name> registered <id> in <registry>`.

The entry itself is logged and ignored in these cases:

- `registry` is missing: `needs a registry`.
- It has no script: `needs script or scriptFile`.
- No mod provides the registry: `no mod provides the registry '<name>', ignoring it`.

A registry script that fails or runs past the time limit is turned off until the next reload. An object registered this way has only what the script gave it, so a block or item still needs its own model, texture and lang entries.

### Scripts in any definition

Many definitions take a script beside their function key, with the same four script keys every time:

- `script`: the script as text, written inline.
- `scriptFile`: the path of a `.js` file under `scripts/`, such as `"scriptFile": "scripts/greet.js"`. Give `script` or `scriptFile`, not both.
- `args`: an object of values the script reads as `args`. One script can serve many entries, each with its own values.
- `include`: a list of `.js` paths run first, in the same scope, so their functions are there for the script. A missing one logs `Script <id> not found` once.

The keys come in two forms. In the object form, a key that takes a function id also takes an object with `runs` and the script keys:

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

In the flat form, the object already has its function key, `runs` (for a gate expiry, `function`), and the four script keys sit beside it in that same object:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Place                    | Keys                                        | Form   |
| ------------------------ | ------------------------------------------- | ------ |
| Dialog                   | `opens`, `closes`                           | Object |
| Work order               | `wins`                                      | Object |
| World template settings  | `pregenRuns`, `resetRuns`                   | Object |
| Raid                     | `starts`, `onWave`, `wins`, `loses`         | Object |
| Team                     | `leadRuns`                                  | Object |
| Board game result        | `wins`, `loses`, `draws`                    | Object |
| Deck, one entry per card | `runs`                                      | Object |
| Exposure                 | `onClear`, and a level's `onEnter`          | Object |
| Fluid reaction           | `function`                                  | Object |
| Zone rule                | `enter`, `leave`                            | Object |
| Firework                 | `detonate`                                  | Object |
| Mob rank file            | `runs`                                      | Flat   |
| Hurt rule file           | `runs`                                      | Flat   |
| Spawn swap file          | `runs`                                      | Flat   |
| Schedule file            | `runs`                                      | Flat   |
| Food variety tier        | `runs`                                      | Flat   |
| Entity phase entry       | `runs` and `leaveRuns`, one script for both | Flat   |
| Card                     | `runs`                                      | Flat   |
| Dialog reply             | `runs`                                      | Flat   |
| Block drop rule          | `runs`                                      | Flat   |
| Mob drop entry           | `runs`                                      | Flat   |
| Gate expiry              | `function`, inside `onExpire`               | Flat   |
| Pack command             | `runs`                                      | Flat   |

When a function and a script are both given, the function runs first, then the script. A card, a dialog reply and a gate expiry are the exception: there the script runs first, and when it returns `"cancel"` the function does not run.

A `when` of a card, gate, zone, craft rule, dialog start or reply, block drop, mob drop or player loot takes a `script` member too, beside its JSON keys. The script returns true or false, and the condition holds only when it returns true. For a mob drop, `when` judges the mob, which the script sees as `entity`.

A script that returns `"cancel"` cancels the event where its trigger can be canceled: a hurt rule (no damage), a gate expiry (the player stays for the rest of that stay), a card, a dialog reply (refused, and the node is drawn again), a block or mob drop script (the drops are cleared), and a craft rule (the craft is refused).

A script that fails counts as no change, so a broken script never breaks the definition around it. Each failure logs an error with the script's stack trace, up to the `errorLogLimit` set in the mod config; after that, the script's errors are not logged until the next reload. A reload clears `memory`, the scheduled functions and the compiled scripts together.

### Where script files go

All script files live under the pack's `scripts/` folder. Event entries go in `scripts/events/`. A `.js` file can go anywhere under `scripts/`, and `scriptFile` names it by its pack path, so `"scriptFile": "scripts/trophy_altar.js"` reads `<namespace>/scripts/trophy_altar.js`. An item names its script the same way, with `script` or `scriptFile` (see [Items](03-blocks-and-items-2.md#items)), and so does a pack command (see [Pack commands](11-reference.md#pack-commands)).

An item script runs on the server when a player right clicks with the item. It gets `rdpl`, `item` (the stack in the hand that clicked), `hand` (the string `MAIN_HAND` or `OFF_HAND`), `player`, `pos` (the clicked block, or the block the player stands in for a click in the air) and `facing` (the clicked face, or the way the player looks for a click in the air, as text such as `north` or `up`). A result of `"cancel"` only skips the item's `cooldown`. The right click still happens.

A command script gets `rdpl`, `sender` (see [Pack commands](11-reference.md#pack-commands) for its methods) and one variable for each argument.

Client script entries go in `scripts/client/`, and their `.js` files live under `scripts/` like the others, named by `scriptFile` the same way. They are read by the client, not the server, and are part of [Client events](#client-events). A HUD file can also name a script for a part, see [HUD scripts](#hud-scripts). F3+T reloads them: it rescans the packs, clears the compiled scripts, the failure counts, the client `memory()` and the scheduled functions, and reads the files again.

### The rdpl object

A script talks to the game through `rdpl`. These are its members:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Member                                                           | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | The player, or `null` when the event has none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `level`                                                          | The world                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `runCommand(command)`                                            | Runs a command as the player, or at the world spawn when there is no player, at the permission level `scriptLevel` in the config sets (2 by default). Returns true on success                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `give(item, count)`                                              | Gives the player count of the item                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `actionbar(text)`                                                | Shows text on the player's action bar. Does nothing when there is no player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `cooldown(item, time)`                                           | Puts the item on cooldown for the player for that time, a number of ticks or text such as `"500ms"` or `"1.5s"` (see `schedule`). Does nothing when there is no player. An unknown item or a time that is not a number or such text throws a script error, with or without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `card(id, "key=value", ...)`                                     | Raises a card with the given arguments. Returns false for an unknown card id or when there is no player, true otherwise. An argument that is not `key=value` is ignored                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `schedule(time, function)`                                       | Runs the function after that time, and never sooner than 1 tick. The time is a number of ticks, or text of a number and `ms` or `s`, such as `"500ms"` or `"0.3s"`, which may be a decimal. Text counts 20 ticks to the second and rounds up, so `"3s"` is 60 ticks, `"500ms"` is 10, `"0.3s"` is 6 and `"1ms"` is 1. Any other text, such as `"junk"`, is a script error, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, and nothing is scheduled. At most 1000 functions can wait at once, and further ones are dropped. A reload or the overworld unloading clears the queue. A function scheduled by an event with a player is dropped if that player is offline when it is due                                                                             |
| `data()`, `data(player)`, `teamData(name)`                       | A saved store with `get`, `set`, `has` and `remove`. It holds strings, numbers, booleans, objects, arrays, item stacks and NBT compounds, and is kept in the world save. `get` returns an object or an array as a fresh copy, so change it and `set` it again to keep the change; a stack comes back as an item stack. `set` throws a script error, names the key and keeps the old value when the value holds a function or any other Java object, an object with the key `rdpl_type`, an object that contains itself, more than 16 levels of nesting, or more than 64 KB once saved. A number is saved as a number, never as a byte. `data()` is the world's store, `data(player)` the player's, `teamData(name)` a team's. `data()` and `teamData` return `null` when the world has no storage, and `data(player)` throws a script error when there is no player |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Makes an item stack from an id such as `minecraft:diamond` and a count, with a metadata value as a third argument, or from a compound that a stack's `save()` returned. An unknown item, a count below 1 or an empty saved compound throws a script error. The stack has every method of an item stack, and its own `save()` returns its NBT compound, which `stack(saved)` turns back into the same stack                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `clearData(scope)`                                               | Empties a saved store. The scope is `"world"`, `"player"` for the player the script runs for, or `"team:<name>"`. Any other scope throws a script error                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `sync(name, value)`                                              | Sets a synced value for the player, or for the world when the event has no player. The value must be a string, a number or a boolean, or the call throws a script error. Returns true when the value is set, and false when the sync rules refuse it, with the reason in the log                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `syncTo(player, name, value)`                                    | The same as `sync`, for another player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `syncAll(name, value)`                                           | The same as `sync`, for the world                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `unsync(name)`                                                   | Removes the player's value, or the world's when the event has no player. Returns true when there was a value to remove                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `unsyncFor(player, name)`                                        | The same as `unsync`, for another player. Returns true when there was a value to remove                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `unsyncAll(name)`                                                | The same as `unsync`, for the world                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncedFor(player, name)`                                        | The same as `synced`, for another player: their own value, then their team's, then the world's, then the default. Returns `null` when none is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `synced(name)`                                                   | Returns the value the way a read sees it: the player's own value, then the player's team's, then the world's, then the default. When the event has no player, the world's value, then the default. Returns `null` when none is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Checks, adds or removes a stage: a GameStages stage or a tag on the player, as the pack's stages provider picks (see [Pack options](02-how-packs-work.md#pack-options)). Without a player, `hasStage` returns false and the other two do nothing. Tags a pack sets carry over death (GameStages keeps its own when it is installed)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `score(objective)`, `setScore(objective, value)`                 | Reads or sets the player's score on a scoreboard objective. Without a player, `score` returns 0 and `setScore` does nothing. `setScore` throws a script error for an unknown objective, with or without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `team()`                                                         | The name of the player's team, or an empty string when the player has none or there is no player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamMembers()`                                                  | A read-only list of the online players on the player's team. Empty without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `joinTeam(name)`                                                 | Puts the player on the team of that name from the pack, as the team's own join does, so the `team_joined` and `team_left` cards and the `team_join` and `team_leave` events fire. Returns false for a name no pack defines or when there is no player, true otherwise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `teamScore(objective)`                                           | The player's team's score on a scoreboard objective. Returns 0 for an unknown objective, a player with no team or no player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `addScore(objective, points)`                                    | Credits points to the player on a score objective of a pack's `scores` file, the way a kill or a card does, so `individuals`, `teamTotals`, `ends` and the rule's dimensions apply and a round that reaches its score ends. Does nothing for an objective no pack scores, once the round is over, or without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `roundRunning()`                                                 | True while a round is running that ends and locks its teams; false between rounds and when no round does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `rank(entity)`                                                   | The key of the mob rank the entity rolled, such as `mypack:elite`, or an empty string when it has none                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `dialog(id)`                                                     | Opens the dialog with that id for the player, with no speaker. Returns false for an unknown dialog id or when there is no player, true otherwise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `run(kind, id, args)`                                            | Starts a card, dialog, gate, command, round or zone for the player. `args` is an object of `key` and `value` pairs that a card gets; the other kinds ignore it. Returns false, and logs why, when the pack keeps no such id or a player is needed and missing. Any other kind logs `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `loot(table)`                                                    | Rolls the loot table with that id, such as `minecraft:chests/simple_dungeon`, at the player's position (the world spawn with no player), and returns the stacks as a list                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `def(kind, id)`                                                  | The loaded JSON of a definition of that kind, such as `cards` or `dialogs`, read only. The object is frozen, so change a copy. Gives `undefined`, and logs why, for an unknown kind, a missing or invalid file, or when no script is running                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `emit(name, values)`                                             | Fires the script event `pack:<name>` for the entries in `scripts/events` that name it, with `values` as their bindings. Returns true when one of them cancels, false otherwise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `isDisabled(itemId)`                                             | True when [Disabled blocks and items](04-crafting-loot-and-trade.md#disabled-blocks-and-items) disables the item in the dimension the script runs in. Takes an id such as `minecraft:wool` or `minecraft:wool:5`; an id no item has is logged and gives false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hearts()`                                                       | The player's hearts under the hearts rules, such as `10`, `0` without a player                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `grantHearts(id)`                                                | Grants the player the hearts reward or loss with that `id`, ignoring its `when`. True when it was granted, false when there is no such entry, it is a `while_met` entry or its limit is reached                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `gate(name)`                                                     | The gate with that key or file name, or a script error when there is none. Its `open()` is true when the gate admits the event's player; `grant(player)` opens it for a player and `revoke(player)` closes it again, as `/rdplserver gate grant` and `revoke` do. `grant` returns false for a team gate when the player has no team                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hasAdvancement(id)`                                             | True when the player has the advancement                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight(player)`                                                 | The player's carried weight under the item weights rule, as the weight bar counts it. 0 when no weights are defined, or for a player the rule does not count, such as one in creative mode unless `creative` is set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `weightLimit(player)`                                            | The player's weight limit, bonuses included. 0 when no weights are defined                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.scan(player, match)`                                      | Counts matching items in the player's inventory and in the shulker boxes in it. `match` is an item id, a `#` form, or a function that receives each stack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scanAt(x, y, z, match)`                                   | The same count, for the container block at that position. 0 in a claim the player may not build in while `respectClaims` is on                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.capability(x, y, z, type)`                                | Returns the block's handler at that position for `type`, which is `"items"`, `"fluids"` or `"energy"`. It asks the block with no side first, then with each of the six sides. `"items"` also accepts any plain inventory block. Returns `null` when the block is not loaded, has no such handler, is in a claim the player may not build in while `respectClaims` is on, or `type` is anything else                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.scanAt(who, match)`                                       | The same count, for the item storage of an entity. `who` is the entity or its UUID as text. Returns 0 when the entity is not loaded or has no storage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.capability(who, type)`                                    | The same as the position form, for an entity's storage: `who` is the entity or its UUID as text, and `type` is `"items"`, `"fluids"` or `"energy"`. Returns `null` when the entity is not loaded or has no storage of that kind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.biome(x, y, z)`                                           | The biome id at the position, such as `minecraft:plains`. Returns `null` when the position is not loaded                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.caveRegion(x, y, z)`                                      | The key of the cave region at the position, such as `mypack:crystal`. Returns `null` outside any cave region or when the position is not loaded                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `claimAt(pos)`                                                   | The name of the claim owner at that position, or an empty string                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.nearest(kind, x, y, z)`                                   | The nearest structure of that kind, as an object with `x`, `y` and `z`, or `null`. `kind` is the name of a structure RDPL has placed, the same names `/rdpl goto` accepts. It only reads the places RDPL already recorded, so it never searches the world; vanilla structures are found with `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.inStructure(x, y, z, id)`                                 | True when the position is inside the structure, or within 32 blocks of a placed one. `id` is a vanilla structure name or a placed structure name                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.dimension()`                                              | A read-only view of the world's dimension traits with `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (the active environment names) and `season` (the season name, or `null`). A dimension with no definition reports the vanilla values                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `playIntro()`                                                    | Plays the world intro for the player, with the files whose `when` and `requires` hold for them, even one with `once` that they have seen. True when it starts. False without a player, when the player is already reading an intro, on a vanilla client, or when no file applies                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environment(dimension)`                                         | The active environment names of the dimension id, such as `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `season(dimension)`                                              | The current season name of the dimension id, or `null` when it has no seasons                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.placeStructure(template, x, y, z)`                        | Places a structure template at the position. Returns false when there is no such template, or, with `respectClaims` on, when any part of it lies in a claim the player may not build in                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.summon(id, x, y, z, nbt)`                                 | Spawns an entity at the position, with optional NBT. Bad NBT throws a script error (`Bad entity NBT`), and the call returns false when the entity could not be created, or, with `respectClaims` on, when the position is in a claim the player may not build in. With empty NBT, a mob also gets the same initial spawn setup as a natural spawn                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

#### The client rdpl object

A client script gets a smaller `rdpl`. The server members `data`, `runCommand`, `give`, `summon` and `sync`, and the rest of the table above, do not exist there, and calling one is a script error that names it.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Member                              | What it does                                                                                                                                                         |
| ----------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | The client's own player and world, to read only. `player` is `null` for `client_start` and `client_logout`                                                           |
| `synced(name)`                      | The synced value the server sent this client, or `null` when none is set                                                                                             |
| `memory()`                          | One map kept for the whole client, shared by every client script. A reload, and leaving a world, empty it                                                            |
| `chat(text)`                        | Prints a line in the chat that only this player sees                                                                                                                 |
| `stage(tag)`                        | True when the client holds that stage, otherwise false                                                                                                               |
| `season()`                          | The season name the server last sent this client                                                                                                                     |
| `weight()`                          | The carried weight the server last sent this client                                                                                                                  |
| `keyDown(key)`                      | True while that key is held, by the name a keybind file uses, such as `key.keyboard.left.shift`. An unknown name gives false                                         |
| `actionbar(text)`                   | Shows text on the action bar                                                                                                                                         |
| `toast(title, text)`                | Shows a toast with that title and text                                                                                                                               |
| `sound(id)`                         | Plays the sound event at full volume and normal pitch. An unregistered id is logged and plays nothing                                                                |
| `send(name, values)`                | Sends a message to the server, see [Messages from a client](#messages-from-a-client)                                                                                 |
| `schedule(ticks, function)`         | Runs the function after that many client ticks, and never sooner than 1. Takes the same times as the server `schedule`. A reload and leaving a world clear the queue |
| `implement(interfaceName, methods)` | The same as on the server, for a Java class that expects a listener. The call runs on the client thread, under the 5 ms limit                                        |

`java(className)` is there too, as on the server. The drawing calls are not on `rdpl`: a HUD script gets them as `draw`, see [HUD scripts](#hud-scripts).

### What a script can reach

Every script gets `java(className)`: an event script, an item script, a command-run function script, a scheduled function, a registry script and a `calls` script. It returns the class with that full name, such as `net.minecraft.item.ItemFood`, so the script can call its static methods or build an object with `new`. It can load any class on the game's classpath, with no allowlist, and no class is refused, `java.lang.Runtime` and reflection objects included. If the class is not loaded yet, the call loads and initializes it. A name that is not a class fails with `The class <name> was not found`. A class that needs a class this side does not have, such as a server using a class whose methods name client only types, fails with `The class <name> cannot be used on this side`, naming the missing class, and the server keeps running. `Packages` does not exist in any script.

`rdpl.implement(interfaceName, methods)` returns a Java object that implements the interface with that full name, so a script can hand a listener to a Java class that expects one. `methods` is an object whose function properties are the interface's methods, such as `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. A call into the object runs the matching function on the server thread, under the same time limit and tick budget as any other script run. The arguments reach the function as script values, and its result is converted to the method's return type. A method the object lacks runs the interface's default method when it has one, and otherwise returns the zero value of its return type (0, false or null) and logs one line. `equals`, `hashCode` and `toString` act on the object itself. A call from any thread other than the server thread does not run the script, returns the zero value and logs one line. A function that throws is logged like any script failure and the call returns the zero value.

### Limits

- A run stops after 50 ms, and the logged error names the script. The engine checks the clock every 10000 instructions, so a run can overshoot the limit a little.
- A `try`/`catch` cannot keep a run alive past that limit.
- Errors are logged with the script's pack path and never crash the game.
- `every` and the filters are checked before a script runs, so events that do not match cost almost nothing.
- Scripts are compiled once and cached until `/rdplserver reload`.
- A client script stops after 5 ms per run. There is no setting for it, and the same 10000 instruction clock check applies, so it can overshoot a little.
- A script that fails or runs too long three times in a row is turned off until the next reload. A clean run starts the count again, and the failures count against the script, so a `tooltip` script that fails on every hover is off after three hovers. On the server, `disableOnError` decides which kinds do this.
- A client script that is turned off, or fails, is only logged in `logs/rdpl.log` of the client's run folder. Nobody is told in chat.
- A message sent with `rdpl.send` is at most 2048 bytes of JSON under a name of at most 96 characters, and the server takes one per player per `every` ticks. See [Messages from a client](#messages-from-a-client).

### Script settings

*scripts*

These sit in the config's `scripts` category, and `scriptLevel` in `commands`. `commandLevels` is not in the config: it goes in a [world template's](06-the-world-1.md#world-templates) `settings`.

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| Key                     | Value                          | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------- | ------------------------------ | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | list of event kinds, or `none` | empty   | The kinds that turn a script off until the next reload when it fails or runs too long. Empty keeps the default: every kind except `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` and `player_login`. `none` turns off no script. A list replaces the default set                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `errorLogLimit`         | whole number, `0` for no limit | `0`     | How many errors the log names for one script. At the limit one line says the script has logged that many, and its later errors are not logged until the next reload                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `timeLimitMs`           | milliseconds, at least 1       | `50`    | How long one script run may take before it is stopped                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `tickBudgetMs`          | milliseconds, `0` for no limit | `0`     | The most all scripts together may use in one server tick. A script run that would start after that waits for the next tick, and due scheduled functions wait in the queue for it                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxScheduledPerScript` | whole number, `0` for no limit | `0`     | How many scheduled functions one script may have waiting at once. More are dropped                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `respectClaims`         | `true` or `false`              | `false` | `true`: `placeStructure`, `summon`, the position form of `capability` and of `scanAt` refuse a spot inside a claim the script's player may not build in. With no player, any claim refuses. `false` ignores claims                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `stopOnCancel`          | `true` or `false`              | `true`  | `true`: a `mod_event` or hook entry stops its event at the first cancel. `false`: the rest of its entries still run. Every other event always stops at the first cancel                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `commands.scriptLevel`  | `0` to `4`                     | `2`     | The permission level `rdpl.runCommand` runs its command with. `2` lets it run what a command block can, `4` anything                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `commandLevels`         | list of `name=level`           | empty   | Set in a world template's `settings`, such as `["gate=3", "weight own=0", "talk open=2"]`. The permission level of each part of `/rdplserver`, one `name=level` entry per part, on the scale `goto` uses: `4` closes a part to everyone, `3` an operator, `2` also a command block, `0` anybody. A part not listed keeps its own level: `2` for `card`, `data`, `portway`, `environment`, `season`, `portal` and `talk open`, `0` for `intro`, `team`, `round`, `game`, `sneak`, `talk` and `weight own`, which is plain `/rdplserver weight` reading your own weight, the `commandLevel` claims setting for `claim`, `unclaim` and `claims`, and `3` for every other. `goto` and `game` keep `gotoLevel` and `gameLevels`. Tab completion offers only the parts a sender may run |

## The control layer

*control*

Everything that stops or changes generation is grouped, and each group has one key in the config's `control` category with three values:

| Value     | What it means                                                        |
| --------- | -------------------------------------------------------------------- |
| `default` | The pack decides. This mod's own defaults fill what it leaves out    |
| `global`  | The pack's settings are ignored and this mod's own defaults are used |
| `off`     | The group is disabled entirely and no pack can enable it             |

The groups are `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` and `server`.

Settings resolve **biome → world template → default**. The config decides only who wins; the settings themselves go in a world template's `settings` block. Older versions also read them from the config: a value left there is ignored, so move it to a world template:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

With a group's control at `default` these win, at `global` they are ignored and the defaults are used, and at `off` the whole group does nothing no matter what any pack says.

[Contents](../../HOWTO.md#english) · [← Previous](08-game-modes.md) · [Next →](09-control-2.md)
