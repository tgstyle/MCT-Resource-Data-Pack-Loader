[Contents](../../HOWTO.md#english) · [← Previous](07-generating-the-world.md) · [Next →](09-control-1.md)

# Game modes

## World intro

*game modes*

`<namespace>/worldintro/*.json`

The file name is yours to choose, only the folder is read. Every intro a pack ships runs, in pack order.

Shows a run of pages when a player enters the world, before they take control. Scrolling text over a picture, a title card, a slideshow, or all three in a row.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Key        | Required | Value                                | Default | What it does                                                                                                                                               |
| ---------- | -------- | ------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pages`    | yes      | list of pages                        | none    | Shown in order. A file with no pages is refused with an error                                                                                              |
| `once`     | no       | boolean                              | `false` | `true`: play once per player per world instead of on every join. `false`: play on every join                                                               |
| `music`    | no       | sound event name                     | none    | One track for the whole run, started with the first page                                                                                                   |
| `when`     | no       | card conditions, as in [When](#when) | none    | Only the players it holds for see the file. A player it does not hold for never sees its pages or music, and is not marked as having seen its `once` intro |
| `requires` | no       | list of mod ids or pack namespaces   | none    | The intro is skipped unless all are present                                                                                                                |

A file with `when` shows only to the players its conditions hold for. This one is for players with the `newcomer` stage tag:

```json
{
  "pages": [{ "text": "mypack:texts/welcome.txt" }],
  "when": { "tag": ["newcomer"] }
}
```

### Pages

*world intro*

Each entry in `pages`:

| Key           | Required | Value                 | Default                   | What it does                                                                                                                                                                                                         |
| ------------- | -------- | --------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mode`        | no       | `scroll` or `static`  | `scroll`                  | Text that moves, or text that sits still until the player moves on                                                                                                                                                   |
| `text`        | no       | path to a `.txt` file | none                      | The words. Leave it out for a page that is just pictures                                                                                                                                                             |
| `background`  | no       | texture path          | the tiled dirt background | One background                                                                                                                                                                                                       |
| `backgrounds` | no       | list of texture paths | none                      | Several, cycled. Adds to `background` if you give both                                                                                                                                                               |
| `interval`    | no       | seconds               | `5.0`                     | How long each background is held, when there is more than one                                                                                                                                                        |
| `time`        | no       | seconds               | worked out from the text  | How long a scrolling page takes, start to finish. On a still page, or on the last page of any kind, it is how long until the page moves on by itself, and without it they wait for the button                        |
| `direction`   | no       | `up` or `down`        | `up`                      | Which way scrolling text travels                                                                                                                                                                                     |
| `textScale`   | no       | number                | `1.0`                     | Multiplies the font size. A `static` page wraps its text to the width of the screen, less a margin either side, and when it would still run under the buttons its text is drawn smaller, down to half, until it fits |
| `settle`      | no       | boolean               | `false`                   | `true`: finish with the last line centered rather than running clear off the screen. `false`: the last line runs clear off the screen                                                                                |

### Text and timing

*world intro*

Text files go in `<namespace>/texts/*.txt`. Plain text, one paragraph to a line, and blank lines are kept as blank lines. A `.md` file is read the same way, and either kind takes the formatting below. `PLAYERNAME` is swapped for the player's name, the same substitution the vanilla end poem uses.

`time` sets how long the page lasts, so the same page takes the same time whether it holds one line or twenty. Tune the reading speed by how much you put on the page. Leave `time` out and the page runs at the same speed as the vanilla credits, where more text simply takes longer.

### Text formatting

*world intro*

Intro texts take Markdown. A file with no marks shows exactly as plain text does.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Mark          | Written as                                                | Shows as                                                                                                                                                                                                                                                               |
| ------------- | --------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Heading       | `# `, `## `, `### ` at the start of a line                | Bold and larger: twice, one and a half times and one and a quarter times the text size, aligned like the body text                                                                                                                                                     |
| Bold          | `**text**`                                                | The font's bold cut                                                                                                                                                                                                                                                    |
| Italic        | `*text*`                                                  | The font's italic cut                                                                                                                                                                                                                                                  |
| Bold italic   | `***text***`                                              | The bold cut, slanted                                                                                                                                                                                                                                                  |
| Strikethrough | `~~text~~`                                                | Struck through                                                                                                                                                                                                                                                         |
| Code          | `` `text` ``                                              | Tinted aqua                                                                                                                                                                                                                                                            |
| Link          | `[text](url)`                                             | The text alone, underlined; not clickable                                                                                                                                                                                                                              |
| Runic         | `{runic}text{/runic}`                                     | The text in the rune cipher, `resourcedatapackloader:rdpl_runic`, while the rest of the line keeps its font; bold and italic inside it take the cipher's bold and italic cuts. It works in headings, list items and quotes, and an unclosed `{runic}` shows as written |
| Bullet        | `- ` or `* ` at the start of a line                       | A bullet, with wrapped lines indented under the text; two spaces before the mark nest it one level                                                                                                                                                                     |
| Numbered      | `1. ` at the start of a line                              | The number as written, indented the same way                                                                                                                                                                                                                           |
| Quote         | `> ` at the start of a line                               | Indented and dimmed                                                                                                                                                                                                                                                    |
| Rule          | `---` on a line of its own                                | A horizontal line across the text width                                                                                                                                                                                                                                |
| Image         | `![alt](namespace:textures/....png)` on a line of its own | The picture, scaled down to the text width and keeping its shape; the alt text shows if it cannot be read                                                                                                                                                              |
| Escape        | `\` before a mark, e.g. `\*`                              | The mark as a plain character                                                                                                                                                                                                                                          |

Tables and fenced code blocks (between ``` lines) are drawn as plain text, marks and all. A scrolling page's worked-out time and a still page's shrink to fit both count the laid-out height, images included. Card titles and lines, Says messages and the welcome and hold notes take the inline marks from bold to runic, one line each.

### How it plays

*world intro*

A scrolling page moves to the next one when its time is up. The last page never advances on its own, it waits. Along the bottom are **Next Page** and **Skip All**, or a single **Continue to World** on the last page. Escape does the same as Skip All. Static pages center every line. Scrolling pages keep to a fixed column, the way the credits do.

In singleplayer the world pauses behind the intro, so nothing creeps up on the player while they read. The one exception is land still being made when the intro opens: then the making carries on behind the pages, and the player stays held as a spectator until they continue to the world, even if the run finishes first. On a server the world keeps running, and a vanilla client never sees the intro at all and joins as normal. The welcome greeting waits until the pages are closed, so it is not lost behind them.

`once` is remembered in the player's saved data and survives death. `/rdplserver intro` clears it for whoever runs it, so the intro plays again the next time they join. It does not replay on the spot, which keeps it from being a way back into the entry sequence in the middle of a game.

Backgrounds are stretched to fill the window, so a 16:9 image suits a 16:9 window and a square one looks squashed. Crop the picture to shape rather than relying on the fit. `music` takes any registered sound event, vanilla or one your own pack adds through `sounds`. It does not loop, so a short track finishes and leaves quiet behind it.

If more than one pack ships an intro, their pages run end to end in pack order rather than one winning. Gate them with `requires` if you only want one.

## Teams

*game modes*

`<namespace>/teams/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one side.

A side is a real team on the game's own scoreboard, so `/scoreboard teams list` sees it, it keeps its members through a save and a reload, and a client without this mod shows the colors and the nameplates the same as any vanilla team. Membership is by name, so anything with a name or a UUID can be on a side: a player, a zombie, a villager, an armor stand.

A side is only fielded where a pack asks for one: with no `teams` folder anywhere the mod adds no team, listens for nothing, and does not offer the command. A server operator who edits a file can run `/rdpl reload` to field the change into the running world without restarting.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "friendlyFire": false,
  "joinable": false,
  "prefix": "[R] ",
  "suffix": " *",
  "scoreboard": true,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "hideForOtherTeams",
  "deathMessages": "always",
  "collision": "pushOtherTeams",
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "balance": true,
  "spawn": "23,64,10",
  "lead": "first",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You lead the red side",
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5, "bleedOutAs": "cause" }
}
```

### The side

*teams*

| Setting       | Type    | Default       | What it does                                                                                                                                                                                                                                               |
| ------------- | ------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | text    | the file name | The team's name on the scoreboard, 1 to 16 characters. This is what `/scoreboard` and the other files use                                                                                                                                                  |
| `displayName` | text    | the name      | What players are shown instead of the name                                                                                                                                                                                                                 |
| `color`       | text    | `white`       | One of the sixteen text colors. It tints the nameplate and is what the per-team sidebar slots key off                                                                                                                                                      |
| `prefix`      | text    | empty         | Put in front of a member's name, after the color                                                                                                                                                                                                           |
| `suffix`      | text    | empty         | Put after a member's name                                                                                                                                                                                                                                  |
| `scoreboard`  | boolean | `true`        | `true`: the side stands as a team on the game's scoreboard. `false`: it fields no team at all: its mobs wear the side's color in their name instead, nothing keeps them from fighting each other, and no points land on it, since scoring goes by the team |

### Fighting and visibility

*teams*

| Setting                 | Type    | Default        | What it does                                                                                                                                |
| ----------------------- | ------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `friendlyFire`          | boolean | `false`        | `true`: members can hurt each other. `false`: they cannot. Also the default of `mobFriendlyFire`                                            |
| `mobFriendlyFire`       | boolean | `friendlyFire` | `true`: a side's mobs can hurt their own side with explosions and thrown TNT, which the game alone never stops. `false`: the side is spared |
| `seeFriendlyInvisibles` | boolean | `true`         | `true`: members see each other while invisible. `false`: they do not                                                                        |
| `nameTags`              | text    | `always`       | `always`, `never`, `hideForOtherTeams` or `hideForOwnTeam`                                                                                  |
| `deathMessages`         | text    | `always`       | The same four words, for who is told when a member dies                                                                                     |
| `collision`             | text    | `always`       | `always`, `never`, `pushOtherTeams` or `pushOwnTeam`                                                                                        |

### Who joins

*teams*

| Setting         | Type    | Default | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| --------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | list    | empty   | Entity ids whose every spawn joins this side, such as `minecraft:zombie` or one of your own                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `players`       | list    | empty   | Player names that join this side as they log in                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `spawnBox`      | list    | none    | Six whole numbers, x y z to x y z. Anything spawning inside joins, and the corners may be given either way round                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `joinable`      | boolean | `true`  | `true`: a player may join with `/rdpl team join`. `false`: no player may, which suits a side that is only for mobs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `balance`       | boolean | `false` | `true`: `/rdpl team join` with no name may put a player here. Among the sides that allow it, the one with the fewest players is chosen. `false`: it never puts a player here                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `picks`         | number  | `0`     | How many members this side draws at random. Each round open the side lets its last draw go back where they stood and draws afresh from everything `picksFrom` names; between draws a login or a spawn from that pool fills an empty seat at once. One player out of everyone, on a side of their own, is what it is for                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `picksFrom`     | list    | empty   | What the draw is made from: `players` for everyone online, and entity ids for every living mob of that kind                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `standIn`       | object  | none    | A mob that holds the side while no player is on it: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` keeps one of that entity alive at that spot, summoning it when it is missing, and removes it the moment a player joins the side, so a game plays against the AI until a player takes the part. Checked every five seconds; the spot must be in loaded ground. In a game with a lobby (`opens.by: leader`) a stand-in is only summoned while the lobby waits and as the round opens, so one that falls stays gone through the rest of the round and its end until everyone is back in the lobby; without a lobby, a fallen stand-in is not replaced while a round that ends on `ends.lastStanding` runs. `at` is `x,y,z` in the overworld, or `dim:x,y,z` for another dimension such as `-1:0,64,0` |
| `adoptsOutside` | boolean | `false` | `true`: a member put on this side outside RDPL, by `/scoreboard teams join` or a function, is noticed within a second and treated as if it had joined through RDPL: it gets the side's `gives`, takes its place for a `first` lead and is told if it leads. Members already on the side when the world loads are not given anything again. `false`: only a join through RDPL does these                                                                                                                                                                                                                                                                                                                                                                                                                    |

Three ways to join, and a side may use all of them. `entities` names entity ids, and anything of that type joins as it spawns, which is how a pack gives mobs sides without touching the mobs. `spawnBox` claims a corner of the world, and anything spawning inside joins, which suits an arena where both sides use the same mob. `players` names players outright. Beyond those, a player can join with `/rdpl team join <name>` unless the side sets `joinable` to false, and leave with `/rdpl team leave`.

### Starting kit and spawn

*teams*

| Setting | Type | Default | What it does                                                                                                                                                                                                                                                                                                                            |
| ------- | ---- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives` | list | empty   | Items put in a player's inventory as they join the side, each an item name or an object with `item`, `count` and `unbreakable`, the last making an item that never wears. They go into any free slot and are dropped at the player's feet when none is. Handed out again after a reset that clears inventories (`resetClearsInventory`) |
| `spawn` | text | none    | `x,y,z`, or `dim:x,y,z` for another dimension such as `-1:0,64,0` (a plain `x,y,z` is the overworld), where the side's players are put as a round opens, so each side starts on its own ground; without it they stay where the reset or the lobby left them                                                                             |

### The lead

*teams*

`leadRuns` takes the object form as well. Its `runs` names the function, and `scriptFile` or `script`, `args` and `include` sit beside it in the same object. The function runs first, then the script. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Setting    | Type | Default                            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------- | ---- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `lead`     | text | `none`                             | How the side's lead is chosen: `none`, `first` for whoever joined the side earliest among those online, so it passes down the order of joining while one is away and comes back with them; they are told as they arrive, past the intro and any hold, and again when it passes to them, `topScore` for whoever is highest on the objective `leadOn` names, `appointed` for the player `leadIs` names, `vote` for whoever the members vote for, or `claim` for whoever claims it first. A lead is a label and a color and nothing more: it grants no power, so a lead who logs out breaks nothing |
| `leadOn`   | text | empty                              | With `topScore`, the objective the members are ranked by. It is worked out afresh every time it is read, so it follows the score                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `leadIs`   | text | empty                              | With `appointed`, the player who leads                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `leadSays` | text | `You are the current round leader` | Told to a player as the lead comes to them: as they arrive on a side they lead, as they claim it, or as a `first` lead passes to them, when it carries who left. `{side}` is the side's display name; empty tells nothing                                                                                                                                                                                                                                                                                                                                                                        |
| `leadRuns` | text | empty                              | A function, `namespace:path`, run once each time the lead passes to a player: the first lead, and every hand-on after. It runs as the lead, at their position, with the permission a function an advancement rewards has, so `@s` is the lead. Checked every second; a lead who is offline is run for when they are next on. A restart decides the lead afresh                                                                                                                                                                                                                                   |

### Going down

*teams*

| Setting         | Type                    | Default                                                                         | What it does                                                                                                                                                                                                                                                                                 |
| --------------- | ----------------------- | ------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | number                  | `0`                                                                             | How long a player on this side stays down before bleeding out, in seconds. `0`, or no `down` object, turns it off, so the side's players die as usual and nothing is listened for. A bleed-out is a real death, so score, elimination and loot happen then and not when the player goes down |
| `reviveSeconds` | number                  | `5`                                                                             | How long a teammate who is not down must stand within 2 blocks of the downed player, sneaking, to revive them. The progress starts over if they stop sneaking or move away                                                                                                                   |
| `says`          | text                    | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Told to the player as they go down. `{seconds}` is the bleed-out time. Empty tells nothing                                                                                                                                                                                                   |
| `bleedOutAs`    | `outOfWorld` or `cause` | `outOfWorld`                                                                    | How a player dies when the time runs out. `outOfWorld` is the plain bleed-out. `cause` kills with the damage that downed them, so the death message, drops and any `player_death` script see the original killer and damage type. The cause is kept in memory only                           |
| `revivedSays`   | text                    | `You were revived`                                                              | Told to the player when a teammate revives them. Empty tells nothing                                                                                                                                                                                                                         |

A member of a side with `down` goes down instead of dying: they are held at 1 hit point, can neither move nor jump (they are taken off any mount and put back where they went down if they shift, and Slowness at its highest shows it), glow, take no damage except from the void, `/kill` and the bleed-out, and cannot attack, use items or click blocks or entities. The void and `/kill` kill a player who is not down outright, and the bleed-out counts as a kill by the enemy who put them down. A revived player comes back at half of their maximum health. Players on no side die as usual, and mobs are untouched. The state is kept in memory only: a player who logs out while down dies, and a server that stops while someone is down brings them back at 1 hit point with the effects gone. The messages show as the cards `rdpl:downed` and `rdpl:revived`

When a round ends or is reset, everyone who is down is cleared at once: the effects are removed and they are back at full health.

### Owned blocks

*teams*

A block a player places can belong to the player's side or to the player. Owned blocks are what claims and raids build on; on their own they change nothing a player sees. The keys go in a world template's `settings`, and `control.ownership` in the config decides whether they are read ([The control layer](09-control-1.md#the-control-layer)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Setting            | Type   | Default      | What it does                                                                                                                                                                                                     |
| ------------------ | ------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | list   | empty        | Blocks owned by whoever places them: `modid:name`, `modid:*` for every block of a mod, or `*` for every block. Matched by name, never by meta. Empty owns nothing, and the feature does no work                  |
| `who`              | text   | `team`       | `team` owns a block only when its placer is on a side, and gives it to the side; `teamOrPlayer` gives a placer with no side the block themselves; `player` always gives it to the placer                         |
| `onJoinTeam`       | text   | `keep`       | A player's own blocks when the player joins a side: `keep` leaves them the player's, `move` hands them to the side                                                                                               |
| `onDissolve`       | text   | `keep`       | A side's blocks when the side is removed from the scoreboard: `keep` leaves them owned by the gone side, so they act as nobody's; `release` takes the ownership off; `remove` takes the blocks out of the world  |
| `removeAs`         | text   | `drop`       | With `remove`: `drop` breaks the blocks with their drops, `vanish` turns them to air                                                                                                                             |
| `dissolvePerTick`  | number | `64`         | Owned blocks released or removed each tick, all chunks together, the sweep included (1 to 100000)                                                                                                                |
| `checkTicks`       | number | `20`         | How often, in ticks, the scoreboard is checked for removed sides (1 to 1200)                                                                                                                                     |
| `teamSource`       | text   | `scoreboard` | Where a side comes from: `scoreboard` takes scoreboard teams, `ftb` takes the player's FTBLib team instead. `ftb` needs FTBLib; without it the scoreboard is used and one line is logged at server start         |
| `onFtbTeamDeleted` | text   | `follow`     | Read only with `teamSource` `ftb`: what happens to a deleted FTB party's blocks. `follow` does what `onDissolve` does; `keep`, `release` and `remove` take the same values as `onDissolve`, for FTB parties only |

A block stays owned only while the same block stands there. A block that is broken, blown up, replaced, pushed by a piston or changed by a command loses its owner. When a side is gone, its blocks are released or removed a chunk at a time as chunks load, so blocks in chunks nobody visits wait until they load; `/rdplserver ownership sweep` goes through every saved chunk and finishes the job.

### Claimed chunks

*teams*

A team or a player can claim chunks of land. A claimed chunk stays with its owner until it is unclaimed, and the protections below decide what others may do in it. With `methods` empty nothing can be claimed and none of this does any work. The keys go in a world template's `settings`, and `control.claims` in the config decides whether they are read ([The control layer](09-control-1.md#the-control-layer)). A claim protects every block in it, owned or not; owned blocks are tracked separately.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner",
    "fakePlayerBlocks": "none"
  }
}
```

| Setting                  | Type    | Default       | What it does                                                                                                                                                                                                                                                                                                       |
| ------------------------ | ------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `methods`                | list    | empty         | How a claim can be made: `command` for the `/rdplserver claim` forms, `item` for the claim item, `block` for the claim block. Any mix. Empty means nothing can be claimed                                                                                                                                          |
| `claimWho`               | text    | `team`        | Who a claim belongs to. `team` gives it to the claimer's team and needs one; `teamOrPlayer` gives a claimer with no team the claim themselves; `player` always gives it to the claimer                                                                                                                             |
| `commandRadius`          | number  | `3`           | The most chunks, each way, that `/rdplserver claim <radius>` may take (0 to 64)                                                                                                                                                                                                                                    |
| `commandLevel`           | number  | `0`           | The permission level the claim, unclaim and claims commands need. 0 is everyone (0 to 4)                                                                                                                                                                                                                           |
| `opLevel`                | number  | `2`           | The permission level that may act on another owner's claims, and skips the limits below for `claim for` (0 to 4)                                                                                                                                                                                                   |
| `item`                   | text    | empty         | The claim item, as `modid:name`. Empty means no claim item                                                                                                                                                                                                                                                         |
| `itemConsume`            | boolean | `false`       | `true`: each chunk claimed uses up one claim item, and unclaiming gives none back. `false`: claims cost nothing                                                                                                                                                                                                    |
| `block`                  | text    | empty         | The claim block, as `modid:name`. Empty means no claim block                                                                                                                                                                                                                                                       |
| `blockRadius`            | number  | `0`           | How many chunks, each way, a placed claim block takes. 0 is its own chunk only (0 to 64)                                                                                                                                                                                                                           |
| `blockOverlap`           | text    | `refuse`      | What a claim block does when its square meets another owner's chunk. `refuse` cancels the placement; `skip` takes only the free chunks                                                                                                                                                                             |
| `claimCheckTicks`        | number  | `100`         | How often, in ticks, loaded claim blocks are checked for being broken or moved (1 to 1200)                                                                                                                                                                                                                         |
| `limitMode`              | text    | `flat`        | `flat` gives everyone `limit`; `perMember` gives `limitPerMember` for each team member; `score` reads the scoreboard objective `limitScore`                                                                                                                                                                        |
| `limit`                  | number  | `16`          | The most chunks each claimer may hold in `flat` mode. 0 means no claims for that owner                                                                                                                                                                                                                             |
| `limitPerMember`         | number  | `4`           | The chunks each team member adds in `perMember` mode. A player is one member                                                                                                                                                                                                                                       |
| `limitScore`             | text    | empty         | The objective that holds each claimer's limit in `score` mode. A team's limit is the sum of its members' scores                                                                                                                                                                                                    |
| `mustTouch`              | boolean | `false`       | `true`: a new chunk must share an edge with a chunk the owner already has, except the owner's first claim. `false`: a new chunk need not touch the owner's land                                                                                                                                                    |
| `minDistance`            | number  | `0`           | The fewest chunks a new claim keeps between itself and another owner's claim. 0 allows touching                                                                                                                                                                                                                    |
| `spawnRadius`            | number  | `0`           | No claim within this many chunks of the dimension's spawn point (0 to 64)                                                                                                                                                                                                                                          |
| `dimensions`             | list    | empty         | The dimensions claims work in, by id or `namespace:name` of a pack dimension file. Empty means every dimension                                                                                                                                                                                                     |
| `dimensionsAreBlacklist` | boolean | `false`       | `true`: claims do not work in `dimensions`. `false`: they work only in them                                                                                                                                                                                                                                        |
| `orphanAccess`           | text    | `locked`      | Land whose owner is gone. `locked` keeps everyone out except ops; `open` lets everyone in and ignores the protections there, while the chunk stays taken                                                                                                                                                           |
| `fakePlayers`            | text    | `deny`        | Whether fake players, such as machines, may act in claims of others. `deny` stops them; `allow` lets them; `owner` lets one that carries the UUID of a member of the claim's owner (a machine placed by a member, as FTB does) and stops the rest. A fake player is one with no connection or a Forge `FakePlayer` |
| `fakePlayerBlocks`       | text    | `source`      | Who owns a block a fake player places, when ownership tags blocks: `source` follows the team source, so a fake player carrying a member's UUID tags the block to an FTB party but not to a scoreboard team; `none` leaves every such block with no owner                                                           |
| `ftbAllies`              | text    | `none`        | Read with `teamSource` `ftb`: `none` lets only the members of the owner in; `ally` also lets the allies the FTB party has set (FTB's own default for editing and interacting is ally). Allies can use and build but cannot unclaim                                                                                 |
| `ftbClaimsOnRdpl`        | text    | `allow`       | Whether FTB Utilities' chunk claim command may claim a chunk an RDPL claim holds or is still cleaning up: `allow` leaves it to FTB; `deny` cancels the FTB claim and tells the player `This chunk is held by an RDPL claim`. FTB's admin claims are not stopped                                                    |
| `dissolveOnFtbLand`      | text    | `purge`       | With `claimOnDissolve` `remove`: `purge` cleans a released chunk even when FTB Utilities has claimed it since; `skip` drops the cleanup for a chunk FTB holds and leaves its blocks alone                                                                                                                          |
| `denyMessage`            | boolean | `true`        | `true`: a player stopped by a claim is told so, at most once a second. `false`: they are not told                                                                                                                                                                                                                  |
| `protectBreak`           | boolean | `false`       | `true`: others cannot break blocks, or hit item frames, paintings and armor stands, in a claim. `false`: others can                                                                                                                                                                                                |
| `protectPlace`           | boolean | `false`       | `true`: others cannot place blocks, or fill buckets, in a claim. `false`: others can                                                                                                                                                                                                                               |
| `protectUse`             | boolean | `false`       | `true`: others cannot use the blocks `useBlocks` names, unless `useExceptions` lets them, or open the inventory of an entity in a claim. `false`: others can                                                                                                                                                       |
| `useBlocks`              | list    | `*`           | The blocks `protectUse` stops others from using, as `modid:name`, `modid:*`, or `*` for every block                                                                                                                                                                                                                |
| `useExceptions`          | list    | empty         | The blocks `protectUse` lets others use anyway, written like `useBlocks`                                                                                                                                                                                                                                           |
| `protectExplosions`      | boolean | `false`       | `true`: explosions do not destroy blocks in a claim. `false`: explosions destroy blocks in a claim                                                                                                                                                                                                                 |
| `protectMobGriefing`     | boolean | `false`       | `true`: a mob standing in a claim cannot change its blocks, such as an enderman taking one or a zombie breaking a door. `false`: it can                                                                                                                                                                            |
| `protectFluids`          | boolean | `false`       | `true`: fluids do not flow into a claim from land held by someone else. `false`: they do                                                                                                                                                                                                                           |
| `protectPistons`         | boolean | `false`       | `true`: pistons cannot push blocks into or out of a claim from outside it. `false`: they can                                                                                                                                                                                                                       |
| `protectFire`            | boolean | `false`       | `true`: fire does not spread into a claim from outside it, or burn its blocks. `false`: fire spreads into a claim from outside it and can burn its blocks                                                                                                                                                          |
| `mobGriefingAt`          | text    | `mob`         | Where `protectMobGriefing` looks. `mob`: at the block the mob stands in. `block`: at the block it works on, as a digging mob or a raider breaking a door does. `either`: both. Anvil work and pickups by mobs follow the same rule                                                                                 |
| `mobGriefingOwners`      | boolean | `false`       | `true`: a mob whose scoreboard team owns the claim may still change its blocks. `false`: the owner's own mobs are refused like any other                                                                                                                                                                           |
| `protectGrowth`          | boolean | `false`       | `true`: a tree growing from a `tree_growth` rule skips every block that would land in a claim held by someone else, or that a zone `place` rule refuses. `false`: trees grow into any claim                                                                                                                        |
| `protectMobSpawning`     | boolean | `false`       | `true`: hostile mobs do not spawn in a claim. A spawner is held back only when `gateSpawners` is `true`. `false`: they spawn as before                                                                                                                                                                             |
| `gateSpawners`           | boolean | `false`       | `true`: spawners obey spawn conditions, spawn locks, and `protectMobSpawning` too. `false`: a spawner ignores them                                                                                                                                                                                                 |
| `protectPvp`             | boolean | `false`       | `true`: players cannot hurt each other in a claim. Members of the owner are not exempt from each other. `false`: players can hurt each other in a claim                                                                                                                                                            |
| `protectStorageMobs`     | boolean | `false`       | `true`: others cannot open the storage of a mob in a claim by sneak-clicking it, or pour a bucket into it. Members of the owner and ops pass. `false`: others can                                                                                                                                                  |
| `message`                | boolean | `false`       | `true`: a player who crosses a claim's edge is told whose land it is. `false`: no message is shown                                                                                                                                                                                                                 |
| `messageWilderness`      | boolean | `false`       | `true`: a player who crosses from a claim into unclaimed land is told so too. `false`: no message is shown                                                                                                                                                                                                         |
| `claimOnDissolve`        | text    | `keep`        | What happens to a dissolved owner's claims. `keep` leaves them under the gone owner; `release` makes them free; `remove` takes the land back and undoes what was built on it                                                                                                                                       |
| `restore`                | boolean | `false`       | `true`: with `remove`, a chunk is first put back from the pristine copy, where the copy covers it. `false`: it is not put back from the copy                                                                                                                                                                       |
| `regenerate`             | boolean | `false`       | `true`: with `remove`, a chunk the restore does not cover is regenerated from the world seed. `false`: it is not regenerated                                                                                                                                                                                       |
| `restorePerTick`         | number  | `1`           | How many sections are restored or regenerated each tick, all chunks together (1 and up)                                                                                                                                                                                                                            |
| `movePlayers`            | boolean | `true`        | `true`: players inside a chunk about to be restored or regenerated are moved out first. `false`: they are not moved                                                                                                                                                                                                |
| `entities`               | text    | `keep`        | What happens to the entities in a restored or regenerated chunk. `keep` leaves them; `remove` takes out every non-player entity                                                                                                                                                                                    |
| `ftbPolicy`              | text    | `independent` | How claims sit beside FTB Utilities claims: `independent` ignores them; `yield` leaves FTB's chunks to FTB; `exclusive` refuses RDPL claims while FTB claims are active                                                                                                                                            |

**Claiming.** `command` lists the `/rdplserver claim` forms, and only when it is in `methods`. `item` claims the chunk it is used on, or the chunk the player stands in when used in the air, and sneaking with it unclaims. `block` claims the chunk of a placed claim block, or every chunk in a square of `blockRadius` around it, and breaking the block releases exactly the chunks it made. Any member of a team may claim and unclaim for it, since scoreboard teams have no lead.

**Limits.** A new claim is checked in this order, and the first failing check gives its one message: dimension, spawn radius, taken by another owner, a chunk still being cleaned up, the limit, `mustTouch`, `minDistance`. Ops claiming with `claim for` skip the limit, `mustTouch`, `minDistance` and `spawnRadius`. A limit of 0 means no claims for that owner.

**Protection.** A member of the claim's owner passes, and so does an op at `opLevel` or above. Each `protect*` key is its own handler on the game's event, at normal priority, so a denial by FTB Utilities comes first and only one message shows. `protectPlace` also covers the entity forms of placing and bucket use; `protectStorageMobs` is its own handler and needs none of the others; `protectUse` also covers item frames, armor stands and pack rockets, and `protectBreak` also stops others hitting a pack rocket; `protectPlace` also stops others putting a rocket item on a landing pad. Hoppers, dispensers and other machines that move items without a player are not stopped, and neither is a mod that changes blocks by a direct call. Mobs outside a claim that break into one are not covered by `protectMobGriefing`.

**Enter and leave messages.** With `message`, a player crossing a claim's edge into different ownership is shown `Entering <owner>'s land` or `Leaving <owner>'s land` on the action bar, in green for a member, red for others and yellow for land with no owner left. `messageWilderness` adds `Wilderness` when a player steps from a claim into unclaimed land. Teleports and respawns count as a crossing at the next check.

**Dissolve.** When a team is removed from the scoreboard, or an FTB party is deleted with `onFtbTeamDeleted`, `claimOnDissolve` decides its claims. `keep` leaves them held under the gone owner, so `orphanAccess` decides who may enter. `release` unclaims them at once, and the land's owned blocks follow `onDissolve`. `remove` unclaims at once, then works through each chunk in order: restore, if `restore` is `true` and the pristine copy covers the chunk; regenerate, if `regenerate` is `true`; otherwise only the owned blocks are taken out, as `removeAs` says. Restore reads the pristine copy kept in `rdpl-pristine/<world>` beside the save. Regenerate rebuilds the terrain shape from the seed only, with no trees, ores or structures, so a faithful result needs a restore on a pregenerated area. Restore and regenerate replace every block in the chunk, whoever placed it. The work is lazy: a chunk is queued when it loads, `restorePerTick` sections are done each tick, and a chunk with a player inside waits unless `movePlayers` moves the player to the nearest safe place outside every pending chunk. `entities` decides whether the mobs, items and vehicles in a restored chunk stay.

**FTB Utilities.** `ftbPolicy` is read on its own, and RDPL's claims and FTB Utilities' claims are separate records. `independent` (the default) ignores FTB's claims. `yield` refuses a claim on a chunk FTB holds and leaves protection there to FTB, so a claim made before FTB took the chunk stops protecting while FTB holds it. `exclusive` refuses every RDPL claim and points the player to FTB's claim command, and turns RDPL protection off, while FTB claims are active. With no FTB claims active, `yield` and `exclusive` act as `independent`, and one line is logged at server start. In `yield` mode the enter and leave messages ignore land FTB holds. With `teamSource` `ftb`, the `perMember` and `score` limits count the FTB party's members, and `claim for` and `claims` take a party's ID or title.

#### The One Probe and Hwyla

With The One Probe or Hwyla installed, looking at a block shows its claim and its hardness. Nothing is set in a pack: each line appears only when the pack uses the feature behind it, and the text comes from the language file.

| Line                | Shown when                                   | What it says                                                                                       |
| ------------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------- |
| `Claimed by <name>` | `methods` in the claim settings is not empty | The team or player that owns the claim covering the block, as `claimWho` names it                  |
| `Unclaimed`         | `methods` is not empty                       | No claim covers the block, or the claim yields to FTB Utilities there                              |
| `Hardness <number>` | a hardness definition is loaded              | The block's hardness times the mining multiplier of the matching definition for the looking player |
| `Unbreakable`       | a hardness definition is loaded              | The block's own hardness is below 0                                                                |

The One Probe shows every line for every block. Hwyla reads the claim from the server, which it only asks for blocks that have a block entity, so a plain block shows its hardness but no claim line.

### Zone rules

*teams*

`<namespace>/zones/*.json`

The file name is yours to choose, only the folder is read, one zone per file, and several files stack. A zone is a fixed area of one dimension where players may not break, place, use or open certain things, or fly. It is a static rule and needs no claim.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` and `leave` take the object form, with `runs` and the script members beside it, and the function runs first, then the script. `when` takes a `script` member beside its JSON keys: the zone applies while the script returns true. A `when` script that fails counts as false, so the zone does not apply, and the log names it. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

A second zone file, which keeps tools and damage out of a box for everyone except players in creative mode. Players in creative mode may still hoe and hurt animals there:

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Key               | Required | Value        | Default            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | -------- | ------------ | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | no       | text         | the file's name    | The name the log uses for the zone                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `where`           | no       | object       | the whole world    | Where the zone is. A player is in the zone when every scope given matches. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `except`          | no       | object       | nobody             | Players the zone leaves alone. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `break`           | no       | object       | no rule            | Which blocks a player may break. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `place`           | no       | object       | no rule            | Which blocks a player may place, and what they may stand on. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `use`             | no       | object       | no rule            | Which items a player may use with a right-click                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `open`            | no       | object       | no rule            | Which containers a player may open                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `denyToolActions` | no       | text or list | none               | Tool actions refused inside the zone. On 1.12.2 `hoe_till` (a hoe turning dirt, grass or a grass path into farmland) and `shovel_flatten` (a shovel turning a grass block into a path) work. `axe_strip` is logged as `denies axe_strip, which 1.12.2 cannot do since logs cannot be stripped; ignoring that entry`, because 1.12.2 logs cannot be stripped. Names are not case sensitive. The block being worked must be inside the zone, and the refused player sees the zone's `message`. A value that is neither text nor a list, an entry that is not text, and a name that is none of the three are each logged and ignored |
| `damage`          | no       | object       | none               | Protects living things from damage inside the zone. See below                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `mobs`            | no       | object       | none               | `{"deny": [ids or kinds]}`: living things of these ids, or kinds such as `#monster`, are removed as they spawn or are summoned inside the zone, and natural spawns there are refused. Mobs already in the world stay. Players and `except` do not matter                                                                                                                                                                                                                                                                                                                                                                          |
| `fly`             | no       | boolean      | `true`             | `false`: once a second, a player inside the zone who is flying is brought down and loses the ability to fly, unless the player is in creative or spectator mode, in which case only the flight stops                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `message`         | no       | text         | `rdpl.zone.denied` | A lang key shown above the hotbar to the player who is refused, at most every two seconds. The default says `You cannot do that here`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

| `where` key    | Value                   | What it does                                                                                                                                   |
| -------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`    | dimension name          | Only this dimension, named as everywhere else in RDPL: a number, or the name with or without its namespace. Left out: every dimension          |
| `dimensions`   | list of dimension names | Only these dimensions, named the same way. Left out: every dimension. With `dimension` too, both must match                                    |
| `environments` | list of names           | Only where one of these environments is active at the block, as in [Environments](06-the-world-1.md#environments). Left out: any               |
| `seasons`      | list of names           | Only while the dimension is in one of these seasons. Left out: any                                                                             |
| `biomes`       | list of names           | Only in these biomes, named as everywhere else, with `#name` for a biome type. Left out: any                                                   |
| `structures`   | list of names           | Only within 32 blocks of one of these structures, named as in a card's `structures`. Left out: any                                             |
| `team`         | list of team names      | Only for players on one of these scoreboard teams. A zone with `team` does not apply to damage with no player attacker. Left out: every player |
| `box`          | six block numbers       | `[x1, y1, z1, x2, y2, z2]`, two opposite corners in either order, both included. The block being worked must be inside. Left out: no limit     |
| `claim`        | boolean                 | `true`: only inside chunks claimed in [Claimed chunks](#claimed-chunks). `false` or left out: claims do not matter                             |

| `except` key | Value              | What it does                                                                                                                                                                     |
| ------------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `creative`   | boolean            | `true`: players in creative mode are skipped                                                                                                                                     |
| `tag`        | text               | Players with this scoreboard tag, set with `/tag`, are skipped                                                                                                                   |
| `team`       | list of team names | Players on one of these scoreboard teams are skipped                                                                                                                             |
| `standing`   | object             | Players who meet it are skipped. It takes the same keys as a gate's standing: `team`, `notTeam`, `anyTeam`, `tag`, `objective` with `scoreAtLeast`, `scoreOf`, and `dietAtLeast` |

`break`, `place`, `use` and `open` each take these keys. Every one is optional, and a rule with none of them is ignored and the log says so.

| Key        | Value                | What it does                                                                                                                                                                  |
| ---------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `allow`    | list of ids or names | Only these are permitted, everything else is refused                                                                                                                          |
| `deny`     | list, or `"all"`     | These are refused. `"all"` refuses everything                                                                                                                                 |
| `on`       | list of ids or names | `place` only: a block may be placed only when the block below it is one of these. It applies on top of `allow` and `deny`, so a placement the other keys refuse stays refused |
| `close`    | boolean              | `open` only: also closes a container that is already open. Default `false`. See below                                                                                         |
| `entities` | boolean              | `open` and `break` only: the rule also judges entities by their entity id, such as `minecraft:chest_minecart`, with `modid:*` for a namespace. Default `false`. See below     |

An entry is a block or item id such as `minecraft:chest`, an id with a damage value such as `minecraft:log:2`, an id ending in `*` for a whole namespace such as `minecraft:*`, or `#name` for an ore dictionary name, since 1.12.2 has no tags. An ore dictionary name nothing registers is logged as an error and matches nothing. `break`, `place` and `open` match blocks, `use` matches the item in the player's hand, and `on` matches the block below.

**`open`** names containers by the block of the container that was clicked, since 1.12.2 has no container names, and the log says so when a zone has an `open` rule. The rule applies only to a block that holds items (a chest, a furnace, a hopper), a crafting table or an anvil. Any other block is never refused by `open`, whatever `allow` lists. A pack portway block counts as one that holds items, so an `open` list stops it too. A refused click does nothing, so the container never opens.

**`entities`** makes the rule judge entities as well as blocks, and with it left out or `false` entities are never judged. In `open`, a right-click on an entity that holds items (a mob with storage, a rocket, a chest minecart, a horse) is refused when the list refuses its entity id, and the same refusal stops a sneak-click opening a storage mob and a bucket pouring into it. In `break`, hitting any entity is refused when the list refuses its entity id, which is how a zone keeps rockets and cargo safe. `allow` lists the ids that stay permitted, `deny` the ids that are refused, and `"all"` refuses every entity. The zone's `message` is shown to the player.

**`use`** refuses the item only. A right-click on a block with a refused item still works the block, such as pressing a button. The block under the click is not part of the rule.

**`damage`** refuses damage to the listed living things while they stand inside the zone, wherever the attacker is. The entity's own block is what is tested against `where`. An entry in `entities` is an entity id such as `minecraft:pig`, with or without the `minecraft:` namespace, or a kind: `#monster`, `#creature`, `#ambient`, `#water_creature` or `#skeleton`. Damage that works through creative mode, such as the void or `/kill`, is never refused. A player who attacks and matches `except` is never refused, so a zone that excepts creative players leaves their attacks working. A refused attacker who is a player sees the zone's `message`; other attackers are stopped without a message. A `damage` that is not an object, an `entities` that is not a list, a kind that is not one of the five, an entry that is not text, or an `entities` list with nothing usable is logged and the `damage` is ignored.

| `damage` key           | Required | Value              | Default | What it does                                                                                                    |
| ---------------------- | -------- | ------------------ | ------- | --------------------------------------------------------------------------------------------------------------- |
| `entities`             | yes      | list of ids, kinds | none    | The living things the zone protects                                                                             |
| `unlessAttackerInside` | no       | boolean            | `false` | `true`: damage from an attacker who is also inside the zone is allowed, and only damage from outside is refused |
| `allowNoAttacker`      | no       | boolean            | `false` | `true`: damage with no attacker, such as a fall, fire or lava, is allowed. `false`: it is refused too           |

A value of `unlessAttackerInside` or `allowNoAttacker` that is not `true` or `false` is logged and counts as `false`.

**`close`** makes `open` judge more than the block that was clicked. With it, a container that a player opened by clicking a block outside the zone is closed again at once while the player stands inside the zone, if the `open` rule refuses that block. The player sees the zone's `message`. Without it, only the block clicked decides. `close` is read in `open` only and counts as `false` unless it is `true` or `false`, which is logged otherwise. It closes containers opened by clicking a block, not ones opened any other way.

A zone file with none of `break`, `place`, `use`, `open`, `damage`, `mobs`, `denyToolActions` or `fly: false` is ignored, and the log says so. A `where.box` with a number of values other than six is logged as `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, and the zone is not loaded.

**Who is in the zone.** `break`, `place` and `open` look at the block being broken, placed or clicked, so a player outside cannot work blocks inside the zone and one inside may work blocks outside. `use` on a block works the same way, while `use` in the air and `fly` look at the block the player stands in. A zone with no `where` covers everyone in the world. Players matching `except` are never refused and never grounded.

**Flight.** `fly: false` only turns flying off. A player who leaves the zone keeps their flight turned off until something else grants it again, such as creative mode or a command.

Without a file nothing is restricted. The log prints `Loaded N zone(s)` when the files load, and `/rdplserver reload` loads them again.

## Scoring

*game modes*

`<namespace>/scoring/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one objective.

An objective is a real objective on the game's own scoreboard, so `/scoreboard players list` reads it and it keeps its scores through a save. `criterion` is what the game counts by itself: `dummy` for a score only this pack moves, or `deathCount`, `playerKillCount`, `totalKillCount`, `health`, or any `stat.` or `achievement.` name the game knows.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "render": "integer",
  "individuals": true,
  "carries": false,
  "awardsTo": "wins",
  "display": "sidebar",
  "teamTotals": true,
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": {
    "by": "leader",
    "lobby": "0,64,0",
    "says": "Waiting for {leader} to start the round",
    "leaderSays": "Type /rdpl round start",
    "lobbyJoins": true,
    "joinsSays": "Round is in progress, you can join after it ends"
  },
  "ends": {
    "afterMinutes": 10,
    "atScore": 50,
    "afterRounds": 5,
    "lastStanding": true,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "seconds": 15,
    "image": "mypack:textures/gui/result.png",
    "background": "1E2630"
  }
}
```

### The objective

*scoring*

| Setting       | Type    | Default             | What it does                                                                                                                                                                                                                                                                                   |
| ------------- | ------- | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | text    | the file name       | The objective's name on the scoreboard, 1 to 16 characters                                                                                                                                                                                                                                     |
| `displayName` | text    | the name            | What players are shown instead of the name                                                                                                                                                                                                                                                     |
| `criterion`   | text    | `dummy`             | What the game counts by itself. An unknown one is refused with a line saying so                                                                                                                                                                                                                |
| `display`     | text    | empty               | `sidebar`, `list`, `belowName` or `sidebar.team.<color>`. Empty shows it nowhere; there is no scoreboard screen to open                                                                                                                                                                        |
| `render`      | text    | the criterion's own | `integer` or `hearts`                                                                                                                                                                                                                                                                          |
| `teamTotals`  | boolean | `true`              | `true`: points land on a row named after the member's team. `false`: they do not                                                                                                                                                                                                               |
| `individuals` | boolean | `false`             | `true`: points also land on a row for the member itself. `false`: they do not                                                                                                                                                                                                                  |
| `carries`     | boolean | `false`             | `true`: the objective survives a map reset instead of being wiped with it. A match tally of round wins is one. `false`: the objective is wiped with the map                                                                                                                                    |
| `awardsTo`    | text    | empty               | Another objective this one hands a point to when it ends, to the side that led. Level standings hand out nothing                                                                                                                                                                               |
| `tiebreak`    | boolean | `false`             | `true`: a round that ends level at the top draws one of the tied sides with the world's random, logs the draw, and awards it as usual. A match, an objective with no `awardsTo`, draws the same way and names the drawn side at the top of its results. `false`: a level round names no winner |

### Points

*scoring*

| Setting             | Type    | Default | What it does                                                                                                                                                                                                                                                                                                    |
| ------------------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `points.kill`       | object  | empty   | Entity id to points, credited to the killer's side. `minecraft:player` scores a player kill; `entity@rank`, such as `minecraft:zombie@brute`, scores only a mob of that rank                                                                                                                                    |
| `points.kill` keys  | text    | none    | Besides `id` and `id@rank`, a key can be a kind (`#monster`, `#creature`, `#ambient` or `#water_creature`), which scores any mob of that kind, or `*`, which scores any entity. A kill takes the most specific key that fits: `id@rank`, then `id`, then the kind, then `*`. Left out, only ids and ranks score |
| `points.dimensions` | list    | all     | Dimension ids that score. Points from a kill, death, revive, raid or work order count only when it happens in one of them. Left out or empty, every dimension scores                                                                                                                                            |
| `points.death`      | int     | `0`     | Points whenever a member dies, however it died. May be negative                                                                                                                                                                                                                                                 |
| `points.revive`     | int     | `0`     | Points for the member who revives a downed teammate, credited to the reviver. May be negative                                                                                                                                                                                                                   |
| `points.raid`       | boolean | `false` | `true`: takes the `points` of every [raid](#raids) won: each player in reach is credited that many, on their side's row and, with `individuals`, on their own. `false`: raids award no points                                                                                                                   |
| `points.order`      | boolean | `false` | `true`: takes the `points` of every [work order](05-creatures-and-hazards-2.md#work-orders) filled: each rewarded player is credited that many, on their side's row and, with `individuals`, on their own. `false`: work orders award no points                                                                 |
| `points.ownKill`    | int     | `0`     | Points for a kill of the killer's own side, in place of the `kill` value. 0 scores nothing for it; a negative number is a penalty                                                                                                                                                                               |

`points` is what this mod adds on top of what the game counts, fed into the same objective so `/scoreboard` still reads it. `kill` is worth so many points per entity id killed, credited to the killer's side; `death` is worth so many whenever a member of a side dies, and may be negative. With `teamTotals` the points land on a row named after the team, which is what lets the sidebar show four sides rather than a row for every mob. `individuals` adds a row per member as well, and is `false` by default because a row per mob UUID reads as noise.

### How a round ends

*scoring*

| Setting             | Type    | Default                            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------- | ------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | int     | `0`                                | The match ends the moment a side reaches this. 0 never ends on score                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `ends.watchesBoard` | boolean | `false`                            | `true`: the objective is read once a second, so a score raised by `/scoreboard`, a function, `setScore` or a criterion also ends the match at `atScore`. `false`: only points this mod credits are checked                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ends.afterMinutes` | int     | `0`                                | The match ends after this many minutes. 0 never ends on time                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `ends.afterRounds`  | int     | `0`                                | For an objective another one `awardsTo`: the match ends once this many rounds have been awarded in all, whoever took them. 0 never ends on rounds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ends.lastStanding` | boolean | `false`                            | `true`: the round ends when only one side is left standing. The sides in play are those with a player or a living mob on them as the round opens, two at the least; a player who dies is out, back as a spectator until the round is over, and a side whose players are all out or gone and whose mobs are all dead has fallen. The side left standing takes the round, and `awardsTo` records it for that side whatever the score. With `resets` and `opens.by: leader` the game then goes back to the lobby. A side's `standIn` is not summoned again while such a round runs. `false`: the round does not end when one side is left standing |
| `ends.outSays`      | text    | `You are out until the round ends` | What a knocked-out player is told. Empty says nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `ends.locksTeams`   | boolean | `true`                             | `true`: joining a side while a round is running waits until the round is over, so nobody drops into a scored round partway. `false`: a player can join a side mid-round and drop into a scored round partway                                                                                                                                                                                                                                                                                                                                                                                                                                    |

`ends` finishes the match, either the moment a side reaches `atScore` or once `afterMinutes` have passed. The standings are then shown, ranked by the game itself: as chat, or as a card if `results` asks for one. A player without this mod is told the same standings as chat lines, so nobody is left without a result. With `resets`, that end is a round's: the standings stand for `intermissionSeconds` while a cooldown counts down on the action bar, the map resets to the welcome, and the next round opens after a five-second count. `awardsTo` hands the round to the side that led, on an objective that `carries` across the reset. A carried objective can end on its own -- `atScore` for a best-of, `afterRounds` for a fixed count -- and its standing is cleared at the reset after, so a fresh match opens.

### Round boss bar

*scoring*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Setting              | Type   | Default                       | What it does                                                                                                                                                                                                              |
| -------------------- | ------ | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | object | none                          | Shows a boss bar to every player while the round runs                                                                                                                                                                     |
| `bossBar.name`       | text   | the objective's `displayName` | The title on the bar                                                                                                                                                                                                      |
| `bossBar.color`      | text   | `purple`                      | `pink`, `blue`, `red`, `green`, `yellow`, `purple` or `white`                                                                                                                                                             |
| `bossBar.style`      | text   | `progress`                    | `progress`, `notched_6`, `notched_10`, `notched_12` or `notched_20`                                                                                                                                                       |
| `bossBar.background` | object | none                          | A texture drawn behind the bar and its title: `texture` (`namespace:path.png`, required), `width` and `height` (default 182 and the bar's row height), `x` and `y` (offset from the top left of the title row, default 0) |

The bar appears when the round opens and goes when it ends. With `ends.afterMinutes` it drains as the time runs out. Otherwise, with `ends.atScore`, it fills as the leading side nears that score. With neither it stays full. An unknown `color` or `style` is logged and the default is used.

### Between rounds

*scoring*

| Setting                    | Type    | Default                       | What it does                                                                                                                                                             |
| -------------------------- | ------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `ends.resets`              | boolean | `false`                       | `true`: ending the round resets the map, as `resetSays` and the other reset settings describe, then a new round opens. `false`: the map is not reset when the round ends |
| `ends.intermissionSeconds` | int     | `10`                          | How long the standings stand between the end and the reset                                                                                                               |
| `ends.intermissionSays`    | text    | `Round cooldown {seconds}`    | Shown on the action bar every second of the intermission after a round ends, with `{seconds}` counting down to the reset. Empty shows nothing                            |
| `ends.startsSays`          | text    | `Round starting in {seconds}` | Shown on the action bar through the five-second count that opens the next round after the reset, with `{seconds}` counting down. Empty shows nothing                     |

### The lobby

*scoring*

The settings of the `opens` object decide when a round starts and where players wait for it.

| Setting            | Type    | Default                                            | What it does                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `opens.by`         | text    | `auto`                                             | `auto` opens the next round on its own, five seconds after the reset. `leader` holds the game in a lobby instead: after the reset, and when the world first loads, nothing is scored and no clock runs, sides may be joined and left freely, and the round opens only when a side's lead, or an operator, runs `/rdpl round start`, and not while anyone is still reading the world intro; then the five-second count runs, the draws are made, and each side is put at its `spawn`. While the world waits, until the five-second count ends, players stay where they stand and can break, place, use, hit or drop nothing and take no damage, being shown the waiting line when they try, and every other living thing stands still: no AI, no movement. Commands still work, so sides can be joined and the round started |
| `opens.says`       | text    | `Waiting for {leader} to start the round`          | Flashed mid-screen, the way the welcome is, to each player who does not lead: as they arrive in the lobby past the intro, once the welcome has shown; as the lobby opens again after a round; whenever it changes, as a lead comes or goes; and when they try something the lobby refuses. `{leader}` is the leads of every side, or `a leader` while nobody leads. Empty shows nothing                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `opens.leaderSays` | text    | `Type /rdpl round start`                           | Flashed in the same way and at the same moments to a player who leads a side, in place of `opens.says`. Empty shows nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `opens.lobby`      | text    | none                                               | `x,y,z` in the overworld, or `dimension:x,y,z` in another world, such as `-1:0,64,0`, where everyone waits while the lobby holds: every player, and every living mob on a side, is stood on a ring around that spot, each facing its middle, so they stand staring at one another. Each is given an arc as wide as it is plus two blocks, so none overlaps another, and the ring grows as more arrive; it is laid out again whenever someone joins or leaves it. The height is the floor they stand on, found within three blocks either way. Players and mobs cross into that world and back directly, with no portal built. As the round opens players go to their side's `spawn`, and a mob that is still standing is put back where it was, in its own world                                                            |
| `opens.lobbyJoins` | boolean | `false`                                            | `true`: put a player who logs in mid-round in the lobby as a spectator until the round ends, instead of where they logged out. `false`: they return to where they logged out. Needs `opens.lobby`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `opens.joinsSays`  | text    | `Round is in progress, you can join after it ends` | What they are told. Empty says nothing                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

### Resetting a round

*scoring*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Setting                 | Type | Default                                                                                   | What it does                                                                                                                                                                                                                                                                                           |
| ----------------------- | ---- | ----------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `reset.lead`            | text | `none`                                                                                    | What `/rdpl round reset` does for a side's lead while a round runs. `now` ends the round at once and resets the map; `vote` calls a vote instead; `none` gives the lead no say of its own, so the lead calls a vote like any other player where `players` allows it. An operator always resets at once |
| `reset.players`         | text | `none`                                                                                    | `vote` lets a player on any side call a vote with `/rdpl round reset`. `none` leaves resetting to the lead                                                                                                                                                                                             |
| `reset.teams`           | list | empty                                                                                     | The sides whose players may call a vote. Empty is every side                                                                                                                                                                                                                                           |
| `reset.passPercent`     | int  | `51`                                                                                      | The share of voters, 1 to 100, who must vote yes for the round to be reset. `51` is more than half, `100` is everyone                                                                                                                                                                                  |
| `reset.voteSeconds`     | int  | `30`                                                                                      | How long a vote runs, five seconds at the least. It closes early the moment its outcome is certain                                                                                                                                                                                                     |
| `reset.cooldownSeconds` | int  | `60`                                                                                      | How long after a failed vote before another can be called. A lead with `now` is not held back by it                                                                                                                                                                                                    |
| `reset.leadSays`        | text | `{player} reset the round`                                                                | Told to everyone when the round is reset at once, `{player}` being who reset it. Empty says nothing                                                                                                                                                                                                    |
| `reset.voteSays`        | text | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Told to everyone as a vote is called, `{player}` being who called it. Empty says nothing                                                                                                                                                                                                               |
| `reset.tallySays`       | text | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Shown on the action bar every second of a vote, with `{seconds}` counting down. Empty shows nothing                                                                                                                                                                                                    |
| `reset.passSays`        | text | `The vote passed, so the round is reset`                                                  | Told to everyone when a vote passes. Empty says nothing                                                                                                                                                                                                                                                |
| `reset.failSays`        | text | `The vote failed, so the round goes on`                                                   | Told to everyone when a vote fails. Empty says nothing                                                                                                                                                                                                                                                 |

Hearts earned from a pack's hearts file normally survive a reset. Set `keepOnRound` to `false` in the hearts file ([Max health rewards](05-creatures-and-hazards-1.md#max-health-rewards)) and every online player's earned counts and eaten foods go back to 0 when the round is reset and again when the next round starts.

A reset cuts the round short where it stands. The standings are shown under `The round was reset`, nobody is awarded the round, the intermission counts down, and the map resets as though the round had ended with `ends.resets`, back to the lobby where `opens.by` is `leader`. It works whether or not the round would ever end on its own, but not in the lobby, through the count that opens a round, or once a round is over and its reset is on the way; a vote still running then is dropped.

Every online player on a side votes, whatever side they are on, with `/rdpl round vote yes` or `no`, and may change their vote while it runs. Whoever calls the vote has voted yes, and a player who has not voted when time runs out counts as no. In a pack with sides, a player on none neither calls nor votes; in a pack without sides, every online player does. The first score file whose `reset` lets anyone reset is the one used.

### Results

*scoring*

| Setting              | Type    | Default                | What it does                                                                         |
| -------------------- | ------- | ---------------------- | ------------------------------------------------------------------------------------ |
| `results.card`       | boolean | `false`                | `true`: show the standings as a card rather than as chat. `false`: they show as chat |
| `results.title`      | text    | the name and `results` | The card's heading                                                                   |
| `results.icon`       | text    | empty                  | An item drawn on the card, e.g. `minecraft:tnt`                                      |
| `results.image`      | text    | empty                  | An image drawn on the card instead of an item                                        |
| `results.background` | text    | a dark slate           | The card's background color                                                          |
| `results.seconds`    | int     | `8`                    | How long the card stands, at least one second                                        |

### Taking turns

*scoring*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTypes": ["minecraft:zombie"],
    "mobTags": ["pawn"],
    "starts": ["mypack:your_turn"],
    "ends": ["mypack:turn_over"]
  }
}
```

| Setting             | Type    | Default  | What it does                                                                                                                                                                                                                                                                           |
| ------------------- | ------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | text    | `fixed`  | Who goes when, settled as each cycle starts. `fixed` keeps the order the sides were first seen in, `random` shuffles every cycle, `lowestFirst` starts with the lowest score on this objective, and `lastWinner` starts with the side that won the last round, the rest in fixed order |
| `turns.seconds`     | int     | `60`     | How long a turn lasts, at least one second                                                                                                                                                                                                                                             |
| `turns.gapSeconds`  | int     | `3`      | A pause between turns, while every side waits. 0 goes straight on                                                                                                                                                                                                                      |
| `turns.held`        | text    | `frozen` | How a player waits for their turn: `frozen` stands them still and stops them hitting, digging, building, using or dropping, as the lobby does; `spectator` or `adventure` puts them in that game mode until their turn and gives their own back                                        |
| `turns.endsAtScore` | int     | `0`      | The turns end, and the round with them, once a side reaches this on the objective. 0 never ends on score                                                                                                                                                                               |
| `turns.cycles`      | int     | `0`      | The turns end, and the round with them, after this many cycles, a cycle being one turn for every side in play. 0 runs until something else ends the round                                                                                                                              |
| `turns.starts`      | list    | empty    | Card ids shown to the players of a group when its turn starts. See [Cards](#cards)                                                                                                                                                                                                     |
| `turns.ends`        | list    | empty    | Card ids shown to the players of a group when its turn ends                                                                                                                                                                                                                            |
| `turns.mobTags`     | list    | empty    | Scoreboard tags that bring a mob on no team into the turns, one group per tag                                                                                                                                                                                                          |
| `turns.skipDead`    | boolean | `false`  | `true`: a side whose player is dead is skipped for the turns until they respawn, instead of keeping the turn. `false`: only a player knocked out or in spectator is skipped                                                                                                            |
| `turns.mobTypes`    | list    | empty    | Entity ids that bring a mob on no team into the turns, one group per id. Pieces of a board game are never counted as mobs                                                                                                                                                              |

`turns` makes the sides take turns while a round runs. Each team is one side; with no teams each player is a side of their own, and a mob on a team goes with it. While one side has its turn, every other side waits: its players as `held` says, its mobs frozen in place the way the lobby holds them. A side with nobody in play, or with every player knocked out, is skipped.

Each turn is announced in chat, and its clock counts down on the action bar. The side whose turn it is gets a warning in chat with a chime at 10 seconds left and again at 3. `/rdplserver game pass`, or a right-click with an item that has `passesTurn`, ends a turn early: a player passes only their own side's turn, and a command block or the console passes whoever is on.

Ending on `endsAtScore` or `cycles` ends the round as any other ending does: the standings are shown, `awardsTo` and `tiebreak` apply, and `ends.resets` resets the map. Only the first score file with `turns` takes turns. The wording is the `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` and `noturns` keys, which a dice file's `says` can change.

## Raids

*game modes*

`<namespace>/raids/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one raid.

A raid is the one the game has from 1.14 on, built on the villages 1.12.2 already keeps. It starts when a player carrying the `omen` effect is inside a village: the effect is taken away, and a boss bar comes up for every player within `reach` of the village center. After `waveDelay` ticks the first wave arrives on a ring around the village and walks in toward the center, attacking players, villagers and iron golems on the way. Raiders never hurt or target one another, so a stray arrow or blow between two of them does nothing. The bar shows the health the wave has left, and counts the raiders once two or fewer remain. Once a wave is gone, the next one waits `waveDelay` ticks. When the last wave is gone and nothing has come back for two seconds, the raid is won; when every villager is dead or the village itself is gone after a wave has come, it is lost. Either way the bar says so for thirty seconds, and the matching function runs as every player in reach.

A raid in progress is saved with the world, and its raiders take up their march again after a reload. It stops without an ending in peaceful, after `timeout` ticks, or when no spot around the village can take a wave. A village only counts once a villager has found its doors, so a raid needs a village the game has noticed. An [environment](06-the-world-1.md#environments) can also start raids on a clock and change their waves and points.

While a wave is on the village, its villagers run indoors to the nearest door the village knows and stay there. Raiders break down the wooden doors in their way to get at them, twelve seconds a door, on normal and hard difficulty while `mobGriefing` is `true`; iron doors hold. A block of type `bell` is a village bell wherever it stands, and rings as [Bells](03-blocks-and-items-1.md#bells) describes; the raid's `bell` names any other block to ring as one. Every bell in the village rings when a wave arrives, and a named block also rings when a player uses it: villagers within 48 blocks hide for fifteen seconds and raiders within 48 blocks glow for three. Nothing generates a bell. A pack that wants one defines the block, puts it into an NBT structure, and places that structure in the village, as a plot or as the well replacement, so the bell stands where the villagers live.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "reach": 96,
  "timeout": 48000,
  "bell": "mypack:village_bell",
  "starts": "mypack:raid_begins",
  "onWave": "mypack:raid_wave_cheer",
  "waveLoot": "mypack:wave_reward",
  "when": { "gameMode": "survival" },
  "waves": [
    [ { "entity": "minecraft:vindication_illager", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evocation_illager" }, { "entity": "minecraft:vindication_illager", "count": 4 } ]
  ]
}
```

### The raid

*raids*

`starts`, `onWave`, `wins` and `loses` take the object form: `runs` names the function, and `scriptFile` or `script`, `args` and `include` sit beside it. The function runs first, then the script. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Setting         | Type               | Default        | What it does                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------- | ------------------ | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`      | list of strings    | none           | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                                                                                                         |
| `omen`          | effect name        | none, required | The effect that starts the raid when its holder is inside a village. Any registered effect will do, a pack's own potion included                                                                                                                                                                                                                                                                 |
| `name`          | text               | `Raid`         | The boss bar's title                                                                                                                                                                                                                                                                                                                                                                             |
| `color`         | text               | `red`          | The bar's color: `pink`, `blue`, `red`, `green`, `yellow`, `purple` or `white`                                                                                                                                                                                                                                                                                                                   |
| `bossBar`       | object             | none           | The boss bar: `name`, `color`, `style` and `background`, as for a creature's `bossBar`. A `name` or `color` left out falls back to the `name` and `color` above, and a `style` left out is `notched_10`                                                                                                                                                                                          |
| `waves`         | list of waves      | none, required | Each wave is a list of groups, and the waves come in order                                                                                                                                                                                                                                                                                                                                       |
| `anywhere`      | boolean            | `false`        | `true`: the omen also starts this raid on a player who is not near any village, centered on the player. Such a raid, and one started with `/rdplserver raid`, needs no village: it cannot be lost, ends only in victory or at `timeout`, and rings every bell within 32 blocks of the center. Points and loot are paid as for any other raid. `false`: the omen starts raids only near a village |
| `waveDelay`     | int                | `300`          | Ticks before the first wave, and between the end of a wave and the next                                                                                                                                                                                                                                                                                                                          |
| `spawnDistance` | int                | `32`           | How far from the village center a wave arrives. The first tries are at twice this, then at this, then inside the village                                                                                                                                                                                                                                                                         |
| `reach`         | int                | `96`           | Players within this many blocks of the center see the bar, and the ending function runs as them. A raider that strays sixteen blocks past it leaves the raid                                                                                                                                                                                                                                     |
| `timeout`       | int                | `48000`        | Ticks after which an unfinished raid stops without an ending. `0` never stops it                                                                                                                                                                                                                                                                                                                 |
| `sound`         | sound name         | none           | Played to every player in reach, from the side the wave comes from, as each wave arrives                                                                                                                                                                                                                                                                                                         |
| `wins`          | function           | none           | Runs as every player in reach when the raid is won                                                                                                                                                                                                                                                                                                                                               |
| `loses`         | function           | none           | Runs as every player in reach when the raid is lost                                                                                                                                                                                                                                                                                                                                              |
| `points`        | int                | `0`            | Points every player in reach is credited when the raid is won, in each objective that has `points.raid` set to `true`. A loss pays nothing                                                                                                                                                                                                                                                       |
| `loot`          | loot table         | none           | A loot table rolled once for each player in reach when the raid is won. The items go into their inventory, or drop at their feet when it is full                                                                                                                                                                                                                                                 |
| `bell`          | block name or list | none           | Other blocks that ring as a bell, when a player uses them and whenever a wave arrives. A block of type `bell` rings without being named. Place it in the village through an NBT structure, since nothing generates it                                                                                                                                                                            |
| `starts`        | function           | none           | Runs as every player in reach when the raid starts                                                                                                                                                                                                                                                                                                                                               |
| `onWave`        | function           | none           | Runs as every player in reach each time a wave arrives                                                                                                                                                                                                                                                                                                                                           |
| `waveLoot`      | loot table         | none           | A loot table rolled once for each player in reach each time a wave arrives. The items go into their inventory, or drop at their feet when it is full                                                                                                                                                                                                                                             |
| `when`          | object             | none           | The conditions of [When](#when), checked for each player when a raid starts on its own. A raid whose `when` fails for a player does not start on them. A raid started by `/rdplserver raid` skips `when`                                                                                                                                                                                         |

### A group

*raids*

| Setting  | Type                      | Default        | What it does                                                                    |
| -------- | ------------------------- | -------------- | ------------------------------------------------------------------------------- |
| `entity` | entity name               | none, required | What comes. An entity variant keeps all of its own behavior and gains the march |
| `count`  | int or `{ "min", "max" }` | `1`            | How many come                                                                   |

### Raids on bases and players

*raids*

A raid can go for what a player built or for the player, not only for a village. The `target` list names the kinds in priority order; the first kind that finds a target starts the raid, and `anywhere` is still tried last. A raid file that does not list `base` or `player` ignores the `base` object and behaves as before.

A base is found from what the player did, not only from claims. The game keeps a record per world of beds and spawn points set, chests and other containers with nine slots or more opened, blocks placed by players and time spent, per chunk column. Neighboring chunk columns that score together form a cluster, and the cluster with the owner's bed or most time is their base. Its score is the sum of the weights below, summed over the cluster, so a lone first night bed (20) stays under the default `minScore` of 40. Placed blocks only count in a chunk where the player has slept, opened a chest or spent a minute. Where a claim covers the base, from RDPL claims or FTB claims, the base counts as claimed: an RDPL claim also names the owner and adds `claim` points for each claimed chunk, up to 100 chunks, while an FTB claim only marks the base as claimed and the player who built it stays the owner. A base with RDPL claims is found even when nothing else was recorded. Only an owner's own base, or a team or claim member's, can be raided, unless `share` is `true`.

A base raid uses the base center and radius instead of the village: raiders arrive on rings at the base radius plus twice `spawnDistance` and plus `spawnDistance`, bells within the radius ring, and `reach` still decides who sees the bar. A `player` raid centers on the player at the start and, with `follow`, moves after them. A second raid never starts on an owner whose raid is underway, nor within the base radius plus 32 blocks of another raid.

The raid is won as any raid is, when the last wave is gone. It is lost when no defender is within `reach` for `loseGrace` ticks after the first wave has come. Defenders are the online owner and the online members of the owner's team or claim, in the base's dimension, and the target player of a `player` raid. Villagers do not count. A lost raid runs `loses` and shows the raid lost card for every defender online in that dimension, even when none are within `reach`. Only a won raid pays `points`, `loot` and runs `wins`, and it pays defenders within `reach`, or every player within `reach` with `rewardAll`. When the owner leaves, `onLogoff` decides: the raid holds, with its raiders standing, and stops without an ending after `logoffGrace` ticks, or keeps running, or stops at once. A defender who returns within the grace resumes it. Leaving the dimension counts as being away.

Raiders go for defenders first, and with `hostileToAll` for any other player they see. They break unclaimed wooden doors as in a village raid, twelve seconds each, while `mobGriefing` is `true`; iron doors hold. A door in claimed land stays protected unless `breakClaimed` is `allow` and the claim belongs to the raid's owner; FTB claims stay protected either way. Other blocks, trapdoors included, break only when listed in `breakable`, and an open trapdoor is passed through.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindication_illager", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

The command forms are `/rdplserver raid <raid>` and `/rdplserver raid <raid> <player>`, which follow the raid's `target` list for that player, `/rdplserver raid <raid> base [player]` and `/rdplserver raid <raid> player <player>`, which force the kind, and `/rdplserver raid <raid> <x> <y> <z>`, a raid around that spot. The messages are `rdpl.command.raidstarted` (begins at the center), `raidnotarget` (the `target` list found nothing for the player), `raidnobase` (no raidable base or player for the forced kind), `raidownerbusy` (a raid is already underway on that owner's base) and `raidbusy` (another raid is underway near the spot).

### Raid target keys

*raids*

| Setting  | Type         | Default       | What it does                                                                                                                      |
| -------- | ------------ | ------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `target` | list of text | `["village"]` | The kinds to try in order: `village`, `base` or `player`. A name that is none of these is dropped, and an empty list is `village` |
| `base`   | object       | all defaults  | The rules for `base` and `player` raids, below. Read only when `target` names one of them                                         |

### Base keys

*raids*

| Setting           | Type                | Default     | What it does                                                                                                                                            |
| ----------------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `claims`          | text                | `any`       | Which bases are raidable: `any`, `unclaimed` or `claimed`                                                                                               |
| `minScore`        | number, 0 or more   | `40`        | A base scoring less is not raidable, and a `base` target yields nothing                                                                                 |
| `fullScore`       | number, 0 or more   | `0`         | The score at which the whole wave list is used. A lower score scales the number of raiders down in proportion, to at least one. `0` turns scaling off   |
| `radius`          | int, 16 to 128      | `48`        | The base's reach in blocks. A large cluster can make it bigger                                                                                          |
| `weights`         | object              | below       | The points each signal gives to the score                                                                                                               |
| `weights.bed`     | number, 0 or more   | `20`        | A bed in the cluster                                                                                                                                    |
| `weights.spawn`   | number, 0 or more   | `10`        | A spawn point in the cluster. A bed set as spawn gives both                                                                                             |
| `weights.chest`   | number, 0 or more   | `3`         | Each container opened with nine slots or more, up to 8 per chunk column                                                                                 |
| `weights.placed`  | number, 0 or more   | `0.05`      | Each block a player placed, up to 4000 per chunk column                                                                                                 |
| `weights.minutes` | number, 0 or more   | `0.5`       | Each minute a player spent there, up to 60 per chunk column. Players in creative mode or spectator do not count, see `creative`                         |
| `weights.claim`   | number, 0 or more   | `10`        | Each chunk the owner has claimed with RDPL claims, up to 100. A weight of `0` turns that signal off                                                     |
| `decayDays`       | number, 0 or more   | `0`         | Days over which what a chunk column recorded fades to nothing. `0` never fades                                                                          |
| `cellFloor`       | number              | `1`         | A chunk column scoring this or less never joins a cluster                                                                                               |
| `cellCap`         | int, 100 or more    | `20000`     | How many chunk columns the record keeps. At the limit the oldest, lowest scoring ones are dropped                                                       |
| `creative`        | boolean             | `false`     | `true`: time spent by players in creative mode counts. `false`: it does not count                                                                       |
| `chance`          | number, 0 to 1      | `1`         | The chance that an [environment](06-the-world-1.md#environments) raid clock starts the raid when it is due. An omen or a command always starts it       |
| `rollEvery`       | int, 20 or more     | `6000`      | Ticks before a player whose roll failed is rolled again                                                                                                 |
| `cooldown`        | int, 0 or more      | `0`         | Ticks after a raid ended on an owner before another can start on them. `0` is none                                                                      |
| `onlineOnly`      | boolean             | `true`      | `true`: a raid starts only while the owner or a member is online. `false`: a raid starts whether or not anyone is online                                |
| `share`           | boolean             | `false`     | When `false`, a player can only raid a base they own or are a member of. When `true`, the base found near them is raided whoever owns it                |
| `loss`            | text                | `defenders` | `defenders` loses the raid when no defender is in reach for `loseGrace`. `none` never loses it, so it ends only in victory or at `timeout`              |
| `loseGrace`       | int, 20 or more     | `600`       | Ticks without a defender in reach, after the first wave, before the raid is lost                                                                        |
| `rewardAll`       | boolean             | `false`     | `true`: `points` and `loot` go to every player in reach and not only the defenders. `false`: they go to the defenders only                              |
| `onLogoff`        | text                | `pause`     | When no defender is online: `pause` holds the raid for `logoffGrace`, `continue` keeps it running, `end` stops it at once. A stop pays and runs nothing |
| `logoffGrace`     | int, 20 or more     | `1200`      | Ticks a paused raid waits for a defender before it stops                                                                                                |
| `follow`          | boolean             | `true`      | `true`: for a `player` raid, the raid's center moves after the player. `false`: the center stays where it was set                                       |
| `hostileToAll`    | boolean             | `true`      | `true`: raiders also attack players who are not defenders, when they see them. `false`: raiders attack defenders only                                   |
| `insideSpawn`     | boolean             | `false`     | `true`: adds a last try to spawn a wave at the center when both rings find no spot. `false`: no such try is made                                        |
| `breakClaimed`    | text                | `protect`   | `protect` leaves doors in claimed land standing. `allow` lets raiders break them where the claim is the raid owner's, still subject to `mobGriefing`    |
| `breakable`       | list of block names | none        | Blocks raiders break besides wooden doors. A trapdoor that is open is not broken. A name nothing registers is dropped                                   |

---

## Cards

*game modes*

`<namespace>/cards/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one rule, and its id is `<namespace>:<file name>`. A rule waits for a trigger, checks its `when`, and shows a card to its audience; it can run a function as well. Nothing needs to be on the client: a player without the mod gets a corner card as chat lines and a center card as a title.

Every message this mod says itself is a built-in rule, listed below. A pack changes one by writing a file with that id, `rdpl/cards/<name>.json`, which needs no trigger: whatever it leaves out stays as it is today, and `{text}` stands for the message the mod would have said. A pack that writes none of them sees every message as before.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#SANDY"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": {
    "timeFrom": 0,
    "timeTo": 12000,
    "dayAtLeast": 3,
    "advancement": "minecraft:story/mine_stone",
    "gameMode": "survival",
    "team": "miners",
    "objective": "kills",
    "scoreAtLeast": 5
  },
  "repeat": "once_per_player",
  "audience": "dimension",
  "runs": "mypack:desert_entered"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30
}
```

The second file, saved as `rdpl/cards/gate_blocked.json`, turns the red action-bar line a closed gate shows into a card with an icon and a second line, and shows it at most once every thirty seconds.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

The third greets a player on the first join with a center card that has no panel behind it, only its text and the text's shadow, drawn in the pack's own font.

### Triggers

*cards*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

```json
{
  "trigger": "consume",
  "item": "minecraft:golden_apple",
  "title": "Tastes like a king's lunch"
}
```

```json
{
  "trigger": "gate_refused",
  "gate": "mypack:ember",
  "title": "The ember gate stays shut"
}
```

`login` fires at every login, `first_join` only at the first. The command `/rdplserver card mypack:found Steve item=Ruby value=50` shows the second card with `{item}` and `{value}` filled in from the `key=value` pairs.

| Trigger              | Needs                          | Fires when                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| -------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nothing                        | `/rdplserver card <rule> [players]` is run. The command skips `when`, `repeat` and `cooldown`, and still runs `runs`. Any rule can be shown this way, whatever its trigger                                                                                                                                                                                                                                                                        |
| `first_join`         | nothing                        | A player joins the world for the first time                                                                                                                                                                                                                                                                                                                                                                                                       |
| `login`              | nothing                        | A player logs in, every time and not only the first. `runs` runs as for any other trigger                                                                                                                                                                                                                                                                                                                                                         |
| `dimension_enter`    | `dimension`                    | A player arrives in that dimension                                                                                                                                                                                                                                                                                                                                                                                                                |
| `biome_enter`        | `biomes`                       | A player walks into one of those biomes from somewhere else                                                                                                                                                                                                                                                                                                                                                                                       |
| `structure_enter`    | `structures`                   | A player walks into one of those structures, or a `plot:<id>` village plot, from outside it                                                                                                                                                                                                                                                                                                                                                       |
| `cave_region_enter`  | `caveRegions`                  | A player walks into one of those cave regions from outside it                                                                                                                                                                                                                                                                                                                                                                                     |
| `advancement`        | `advancement`                  | A player earns that advancement                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `time_of_day`        | `time`                         | The day clock passes that tick, `0` to `23999` on the same scale as `time.windows`, scaled to the dimension's `dayLength`, while players are in the dimension. A dimension with `fixedTime` never fires it. A clock set by a command or a bed does not count                                                                                                                                                                                      |
| `day`                | nothing, or `day`              | A new day begins in the dimension; with `day`, only that day                                                                                                                                                                                                                                                                                                                                                                                      |
| `craft`              | `item`                         | A player crafts that item                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pickup`             | `item`                         | A player picks that item up                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `consume`            | `item`                         | A player finishes using that item, such as eating, drinking or finishing a potion                                                                                                                                                                                                                                                                                                                                                                 |
| `use`                | `item`                         | A player right-clicks with that item in hand, in the air or on a block. A click on a block can fire it twice, once for the block and once for the item                                                                                                                                                                                                                                                                                            |
| `smelt`              | `item`                         | A player takes that item out of a furnace                                                                                                                                                                                                                                                                                                                                                                                                         |
| `toss`               | `item`                         | A player drops that item                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `harvest`            | nothing, or `item`             | A player harvests a ripe crop by right-click, see Right-click harvest. With `item`, only that crop's item, such as `minecraft:wheat`                                                                                                                                                                                                                                                                                                              |
| `trade`              | nothing, or `item`             | A player completes a villager trade. With `item`, only a trade that gives that item                                                                                                                                                                                                                                                                                                                                                               |
| `eat`                | nothing, or `item`             | A player finishes eating food. With `item`, only that food                                                                                                                                                                                                                                                                                                                                                                                        |
| `carry`              | nothing, or `item`             | A player picks up a block or mob with the carry rules, or sets it down. `change` says which: `enter` (the default) for picking up, `leave` for setting down, `both` for either. With `item`, only a block of that item; a carried mob has none                                                                                                                                                                                                    |
| `player_hurt_entity` | nothing, or `entity`, `rank`   | A player hurts a living entity, shown to that player. With `entity`, only that entity or kind; with `rank`, only a mob of that rank. Fires for each attack that is not blocked by invulnerability, so use `cooldown` or `repeat` to keep it from repeating                                                                                                                                                                                        |
| `entity_hurt_player` | nothing, or `entity`, `rank`   | An entity hurts a player, shown to the hurt player. `entity` and `rank` describe the attacker. The same rules about repeating apply                                                                                                                                                                                                                                                                                                               |
| `kill`               | `entity` or `entities`         | A player kills one of those entities, or the `count`th one of them. `killedBy` is not read for it. `damageType` and `rank` narrow it, and `at` picks where `when` is judged                                                                                                                                                                                                                                                                       |
| `raid_won`           | nothing, or `raid`             | A raid is won, once for each player in reach. With `raid`, only that raid fires it                                                                                                                                                                                                                                                                                                                                                                |
| `raid_lost`          | nothing, or `raid`             | A raid is lost, once for each player in reach. With `raid`, only that raid fires it                                                                                                                                                                                                                                                                                                                                                               |
| `raid_start`         | nothing, or `raid`             | A raid starts, once for each player in reach. With `raid`, only that raid fires it                                                                                                                                                                                                                                                                                                                                                                |
| `raid_wave`          | nothing, or `raid`             | A wave of a raid arrives, once for each player in reach. With `raid`, only that raid fires it                                                                                                                                                                                                                                                                                                                                                     |
| `dialog_pick`        | nothing, or `dialog`           | A player picks a reply in a dialog, shown to that player. With `dialog`, only a pick in that dialog fires it                                                                                                                                                                                                                                                                                                                                      |
| `data_change`        | nothing, or `data`             | A synced value changes, shown to each online player it reaches: that player for a player's value, the online members of a team for a team's value, every online player for the world's. With `data`, only a change of that value fires it. It fires at the end of the tick the change is made in, after the rest of that tick's work, so a rule whose `sets` changes the value it watches fires again on the next tick, never within the same one |
| `respawn`            | nothing                        | A player respawns after dying                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `death`              | nothing, or `killedBy`, `rank` | A player dies. With `killedBy`, only a death caused by one of those entities; with `rank`, only one caused by a mob of that rank                                                                                                                                                                                                                                                                                                                  |
| `y_level`            | `below` or `above`             | A player goes below or above that height                                                                                                                                                                                                                                                                                                                                                                                                          |
| `play_time`          | `minutes`                      | A player's time in the world reaches that many minutes, counted from when the world intro closes, or from the join when no intro is shown to them                                                                                                                                                                                                                                                                                                 |
| `roll`               | nothing, or `roll`             | A player rolls with `/rdplserver game` or with an item that `rolls`. With `roll`, only that roll fires it, and `atLeast` and `atMost` limit the total                                                                                                                                                                                                                                                                                             |
| `order_done`         | nothing, or `order`            | A work order is filled, once for each player it rewards. With `order`, only an order with that `sign` word fires it                                                                                                                                                                                                                                                                                                                               |
| `downed`             | nothing                        | A member of a side with `down` goes down instead of dying                                                                                                                                                                                                                                                                                                                                                                                         |
| `revived`            | nothing                        | A teammate revives a downed player. The card goes to the revived player                                                                                                                                                                                                                                                                                                                                                                           |
| `score`              | `objective`                    | A player's score in that objective reaches `score`                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway_activate`   | nothing                        | A player activates a portway by right-clicking it. `portway` or `network` limits it to one                                                                                                                                                                                                                                                                                                                                                        |
| `portway_travel`     | nothing                        | A trip has passed every check and is about to happen, before the player moves                                                                                                                                                                                                                                                                                                                                                                     |
| `portway_arrive`     | nothing                        | A player has arrived by portway                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway_refused`    | nothing                        | A portway or travel item turns a player back. `reason` says why                                                                                                                                                                                                                                                                                                                                                                                   |
| `portway_paid`       | nothing                        | A trip took a price that was not zero                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway_forget`     | nothing                        | A stop leaves a player's list, because they forgot it, a command removed it or the portway was gone                                                                                                                                                                                                                                                                                                                                               |
| `portway_bind`       | nothing                        | A player binds a travel item to a portway                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rocket_launch`      | nothing, or `entity`           | A rocket (Galacticraft, Extra Planets or GalaxySpace) takes off for space once: a launch controller flight (to another dimension or the same one) that no gate, tier check or script turned back, or a flight to the planet map. Shown to each player aboard; an unmanned rocket shows nothing. With `entity`, only that rocket                                                                                                                   |
| `rocket_land`        | nothing, or `entity`           | A rocket (Galacticraft, ExtraPlanets or GalaxySpace) comes down on a landing pad after a flight, shown to each player aboard. A rocket that is only placed on a pad or loaded with the world does not fire it                                                                                                                                                                                                                                     |
| `portal_lit`         | nothing, or `portal`           | A player lights a dimension portal frame with its igniter. `portal` limits it to the portal block with that id. Lighting by fluid has no player, so it shows no card                                                                                                                                                                                                                                                                              |
| `portal_travel`      | nothing, or `portal`           | A player is about to travel through a dimension portal block, before the dimension changes                                                                                                                                                                                                                                                                                                                                                        |
| `gate_unlock`        | nothing, or `gate`             | A gate opens for a player, by a card, a command, an item or a script. `gate` limits it to one gate, by key or by file name                                                                                                                                                                                                                                                                                                                        |
| `gate_refused`       | nothing, or `gate`             | A gate turns a player back                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `gate_spent`         | nothing, or `gate`             | A player's time budget in a gate is used up, or they try to enter after it was. See `stayMinutes`                                                                                                                                                                                                                                                                                                                                                 |
| `hearts_change`      | nothing, `reward` or `loss`    | A hearts reward or loss is granted to a player. `reward` matches the entry's `id`, `loss` is `true` for a loss and `false` for a reward                                                                                                                                                                                                                                                                                                           |
| `exposure_level`     | nothing, or `exposure`         | A player's level in a hazard changes, up or down; with `exposure`, only that hazard, with `level`, only a change that reaches that level. The first check after a join never fires it                                                                                                                                                                                                                                                             |
| `round_start`        | nothing                        | A round opens, after the count: once for each player, or once for the `audience`. It follows a reset and `/rdplserver round start` alike                                                                                                                                                                                                                                                                                                          |
| `round_end`          | nothing                        | A round ends, for any reason, after its standings are settled: once for each player online, or once for the `audience`. `objective` limits it to the round of one score file. `{winner}` holds the display name of the side or player alone on top of that score file's objective, and is empty when the top score is tied (a `tiebreak` draw does not fill it in), when nobody scored, or when the round was reset                               |
| `team_joined`        | nothing, or `team`             | A player joins a team of the pack, by a pick (including a draw), a vote or a command. `team` limits it to one team id. `{team}` and `{teamName}` hold the team joined                                                                                                                                                                                                                                                                             |
| `team_left`          | nothing, or `team`             | A player stands down from a team, moves to another one, or is released from a drawn team when the draw is redone. `team` limits it to the team left. `{team}` and `{teamName}` hold the team left                                                                                                                                                                                                                                                 |
| `turn_start`         | nothing, `group` or `team`     | A turn begins, shown to each player in the group whose turn it is. `group` limits it to one group (a team id, a mob tag or a mob entity id), `team` to players on one scoreboard team                                                                                                                                                                                                                                                             |
| `board_won`          | nothing, or `game`             | A board game ends with a winner, shown to each online player who holds the winning side. With `game`, only that game file fires it                                                                                                                                                                                                                                                                                                                |
| `board_lost`         | nothing, or `game`             | A board game ends with a winner, shown to each online player who holds the losing side. With `game`, only that game file fires it                                                                                                                                                                                                                                                                                                                 |
| `board_drawn`        | nothing, or `game`             | A board game ends drawn, shown to each online player who holds either side. With `game`, only that game file fires it                                                                                                                                                                                                                                                                                                                             |
| `board_move`         | nothing, or `game`             | A move is played on a board game, shown to each online player who holds the side that moved. A move by the computer shows to no one. With `game`, only that game file fires it                                                                                                                                                                                                                                                                    |
| `turn_end`           | nothing, `group` or `team`     | A turn ends, whether it ran out, was passed or left the group empty, shown to each player in the group whose turn it was. Filters as `turn_start`                                                                                                                                                                                                                                                                                                 |
| `environment_change` | nothing, or `environment`      | An environment turns on in a dimension, by a command or a season, or `default` returns: once for each player there, or once for the `audience`. With `environment`, only that environment. With `change` set to `leave`, it fires when an environment turns off instead, and `both` fires on either. Loading a saved world never fires it                                                                                                         |
| `structure_respawn`  | nothing, or `structures`       | A respawning structure resets. Shown to each player within `radius` blocks of its origin, `32` by default. With `structures`, only those structures, by key                                                                                                                                                                                                                                                                                       |
| `worn`               | `when.worn`                    | Not a moment but a meter: while a player wears the `when.worn` item, the card is shown to them again every `every` ticks. See below. A rule with no `when.worn` is skipped and the log says so                                                                                                                                                                                                                                                    |

A `hearts_change` card fires after a hearts reward or loss is granted:

```json
{
  "trigger": "hearts_change",
  "reward": "nether_brave",
  "loss": false,
  "title": "A stronger heart"
}
```

A `rocket_land` card fires when a rocket comes down on a pad:

```json
{
  "trigger": "rocket_land",
  "entity": "galacticraftcore:rocket_t1",
  "title": "Welcome back to the ground"
}
```

Hazard levels are read at each scan, so an `exposure_level` card fires within the hazard's `scanInterval` of the change.

Biome, structure, height, play time and score are checked once a second for each player, and fire on the change from outside to inside, never on the first check after a join. A `time_of_day` or `day` rule whose audience is not `player` fires once for the dimension instead of once for each player in it.

A card that fires while a player still has the world intro open waits and shows when the intro closes, whatever its trigger, the `command` one included. It is dropped if the player leaves before then.

A `worn` rule is a live meter, for a durability bar or a status line. Every `every` ticks it looks at each player and, for one who wears the `when.worn` item, shows the card to that player only, whatever the `audience`. It does not show while the player has the world intro open. The rest of `when` and `dimension` still have to hold. `repeat` and `cooldown` have no meaning for a meter and the log warns when they are set; `sets` and `runs` run at every refresh. Worn means in an armor slot, or in a Baubles slot when Baubles is installed. The card's text can use `{worn}`, the item's name, `{percent}`, the durability left from 0 to 100, `{left}`, the uses left, `{max}`, the full durability, and `{bar}`, a gauge of ten characters of `|` for what is left and `.` for what is used. An item with no durability shows 100 percent, 0 for `{left}` and `{max}`, and a full bar. With `style` `bar` the line replaces itself on the action bar.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Trigger settings

*cards*

`<namespace>/cards/*.json`

```json
{
  "trigger": "score",
  "dimension": "the_nether",
  "structures": ["Fortress", "plot:mypack:smithy"],
  "radius": 48,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "entities": ["#monster", "team:Red", "tag:boss"],
  "killedBy": ["minecraft:skeleton", "tag:boss"],
  "includeVariants": true,
  "at": "victim",
  "damageType": ["arrow", "fireworks"],
  "count": 5,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 20,
  "above": 80,
  "time": 6000,
  "day": 3,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "radiation",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Setting              | Type                               | Default        | What it does                                                                                                                                                                                                                                                                                                                                                              |
| -------------------- | ---------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | text                               | none, required | One of the triggers above. A built-in rule takes none                                                                                                                                                                                                                                                                                                                     |
| `dimension`          | text                               | none           | A dimension id such as `-1`, or its name such as `the_nether`. For `dimension_enter` it is the one entered; for every other trigger it limits the rule to players in that dimension                                                                                                                                                                                       |
| `biomes`             | list                               | none           | Biome names such as `minecraft:desert`, or `#TYPE` for a Forge biome type such as `#SNOWY`                                                                                                                                                                                                                                                                                |
| `structures`         | list                               | none           | `Village`, `Temple`, `Mansion`, `Monument`, `Mineshaft`, `Stronghold`, `Fortress` or `EndCity`, or the name of a structure a pack places through `structures`, which counts within `radius` of where it was placed. `plot:<id>` is a village plot of a pack, such as `plot:mypack:smithy`, and counts while the player stands on that plot's footprint, `radius` not used |
| `radius`             | int                                | `32`           | How close counts as inside a pack's own structure                                                                                                                                                                                                                                                                                                                         |
| `caveRegions`        | list                               | none           | Cave region names such as `mypack:glowdeep`, for `cave_region_enter`. A name without a namespace takes the rule's own                                                                                                                                                                                                                                                     |
| `advancement`        | text                               | none           | The advancement id                                                                                                                                                                                                                                                                                                                                                        |
| `item`               | text                               | none           | The item, written as elsewhere in a pack, such as `minecraft:diamond_sword`                                                                                                                                                                                                                                                                                               |
| `entity`             | text                               | none           | The entity id, such as `minecraft:zombie`. For `rocket_launch` and `rocket_land` it is the rocket's entity id, such as `galacticraftcore:rocket_t1`. For `player_hurt_entity` and `entity_hurt_player` it is optional and also takes `#monster`, `#creature`, `#ambient` and `#water_creature`                                                                            |
| `count`              | int                                | `1`            | For `kill`: how many kills it takes. The count starts again after the rule fires                                                                                                                                                                                                                                                                                          |
| `rank`               | text                               | none           | For `kill`, `player_hurt_entity` and `entity_hurt_player`: only a mob that rolled this mob rank counts. A bare name gets the card's namespace                                                                                                                                                                                                                             |
| `entities`           | list                               | none           | For `kill`: more entities, added to `entity`. Each is an id, a kind (`#monster`, `#creature`, `#ambient`, `#water_creature`), `team:<team>` for a member of a scoreboard team, or `tag:<tag>` for an entity with that command tag. `entity` takes the same forms. A rule whose `entity` and `entities` give nothing usable is skipped and the log says so                 |
| `killedBy`           | text or list                       | none           | For `death`: the killer must be one of these, written as `entities` is. A rule that names it but gives nothing usable is skipped and the log says so                                                                                                                                                                                                                      |
| `includeVariants`    | boolean                            | `false`        | `true`: an entity variant counts as the vanilla or mod entity it is based on, in `entity`, `entities` and `killedBy`. `false`: only the exact id counts                                                                                                                                                                                                                   |
| `at`                 | text                               | `killer`       | For `kill`: `killer` judges `when` where the player stands, `victim` where the mob died                                                                                                                                                                                                                                                                                   |
| `damageType`         | text or list                       | none           | For `kill`: only a kill by one of these damage source names counts, such as `arrow` or `fireworks`                                                                                                                                                                                                                                                                        |
| `raid`               | text                               | none           | For `raid_won` and `raid_lost`: the raid's registry key. Empty means any raid                                                                                                                                                                                                                                                                                             |
| `below`, `above`     | int                                | none           | For `y_level`: the height to go below or above                                                                                                                                                                                                                                                                                                                            |
| `time`               | int                                | `0`            | For `time_of_day`: the tick of the day                                                                                                                                                                                                                                                                                                                                    |
| `day`                | int                                | none           | For `day`: the one day to fire on. Without it, every day                                                                                                                                                                                                                                                                                                                  |
| `minutes`            | int                                | none           | For `play_time`                                                                                                                                                                                                                                                                                                                                                           |
| `roll`               | text                               | none           | For `roll`: `coin`, a notation such as `2d6` (`d6` and `1d6` are the same), or the name of a pack die or deck. Without it, every roll fires the rule                                                                                                                                                                                                                      |
| `drew`               | text                               | none           | For `roll`: the text of the card a deck draw must have turned up, exactly as the deck lists it. Without it, any card, and any roll that is not a deck draw, fires the rule. With it, only a draw of that card does                                                                                                                                                        |
| `order`              | text                               | none           | For `order_done`: the `sign` word of the order. Without it, every filled order fires the rule                                                                                                                                                                                                                                                                             |
| `reward`             | text                               | none           | For `hearts_change`: the `id` of the hearts reward or loss. Without it, every grant fires the rule                                                                                                                                                                                                                                                                        |
| `loss`               | true or false                      | none           | For `hearts_change`: `true` fires only for a loss, `false` only for a reward. Without it, both fire                                                                                                                                                                                                                                                                       |
| `exposure`           | text                               | none           | For `exposure_level`: the hazard's file name under `exposures`. Without it, every hazard fires the rule                                                                                                                                                                                                                                                                   |
| `level`              | int                                | none           | For `exposure_level`: fire only when the player's level becomes this one; `0` means no longer exposed. Without it, every change fires                                                                                                                                                                                                                                     |
| `environment`        | text                               | none           | For `environment_change`: the name of the environment that turned on, such as `night`, or `default`. Without it, every environment that turns on fires the rule                                                                                                                                                                                                           |
| `change`             | text                               | `enter`        | For `environment_change`: `enter` fires when an environment turns on, `leave` when one turns off, `both` on either                                                                                                                                                                                                                                                        |
| `atLeast`, `atMost`  | int                                | none           | For `roll`: the lowest and the highest total that fires the rule. A coin counts 1 for heads and 0 for tails, a pack die or deck the place of the result in its file, from 1                                                                                                                                                                                               |
| `scoreOf`            | text                               | `player`       | For `score`: `team` reads the row of the player's team instead of the player's own row                                                                                                                                                                                                                                                                                    |
| `objective`, `score` | text, int                          | none, `1`      | For `score`: the objective and the value to reach. For `round_end`, `objective` alone limits the rule to one score file                                                                                                                                                                                                                                                   |
| `every`              | int ticks                          | `40`           | For `worn`: ticks between refreshes of the meter. A value that is not a multiple of 20 is rounded up to the next one, and the log says so. The lowest is `20`                                                                                                                                                                                                             |
| `portway`            | text                               | none           | For the `portway_*` triggers: the block id of the portway, such as `mypack:northgate`. Without it, any portway                                                                                                                                                                                                                                                            |
| `portal`             | text                               | none           | For `portal_lit` and `portal_travel`: the block id of the portal, such as `mypack:ember_portal`. Without it, any portal                                                                                                                                                                                                                                                   |
| `gate`               | text                               | none           | For `gate_unlock`, `gate_refused` and `gate_spent`: the gate's key such as `mypack:ember`, or its file name. Without it, any gate                                                                                                                                                                                                                                         |
| `group`              | text                               | none           | For `turn_start` and `turn_end`: the turn group, a team id, a mob tag or a mob entity id. Without it, every group fires the rule                                                                                                                                                                                                                                          |
| `game`               | text                               | none           | For `board_won`, `board_lost`, `board_drawn` and `board_move`: the game file name, such as `chess`. Without it, every game fires the rule                                                                                                                                                                                                                                 |
| `team`               | text                               | none           | For `team_joined` and `team_left`: the team id. For `turn_start` and `turn_end`: the scoreboard team the player must be on. Without it, any team                                                                                                                                                                                                                          |
| `network`            | text                               | none           | For the `portway_*` triggers: the network of the portway. Without it, any network                                                                                                                                                                                                                                                                                         |
| `reason`             | text                               | none           | For `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` or `item`. For `portway_forget`: `gone`, `player` or `command`. Without it, any reason                                                                                                                                                                                     |
| `requires`           | list of mod ids or pack namespaces | none           | The file is skipped unless all are present                                                                                                                                                                                                                                                                                                                                |

### When

*cards*

`when` holds conditions that must all be true at the moment the trigger fires.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "rdpl:overworldlike", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

```json
{ "when": { "dimensionIs": ["the_nether"], "structures": ["Fortress"], "gate": ["nether_pass"], "tag": ["scout"], "noTag": ["banned"], "holds": { "item": "minecraft:torch", "count": 4 } } }
```

| Setting                     | Type           | What it checks                                                                                                                                                                                                                                                                        |
| --------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomes`                    | list           | The player stands in one of these biomes, written as for the trigger                                                                                                                                                                                                                  |
| `environments`              | list           | One of these environments is on in the player's dimension, `default` included                                                                                                                                                                                                         |
| `season`                    | list           | The dimension is in one of these seasons by the season clock, even if an environment was switched by hand. A season name is the first environment name of an entry in the seasons `order`                                                                                             |
| `dimension`                 | text           | The dimension whose season `season` reads, a dimension registry name such as `rdpl:overworldlike`. Without it, the player's dimension                                                                                                                                                 |
| `dimensionIs`               | list           | The player is in one of these dimensions, each a dimension id such as `-1` or a name such as `the_nether`. `dimension` only picks the season clock, so this is the test for where the player stands                                                                                   |
| `structures`, `radius`      | list, int      | The player is inside one of these structures, written as for the `structures` setting of a card. `radius` (default `32`) is how close counts as inside a pack's own structure                                                                                                         |
| `caveRegions`               | list           | The player is in one of these cave regions, such as `mypack:glowdeep`. A name without a namespace takes the file's own                                                                                                                                                                |
| `gate`                      | list           | Every gate named, by its key or file name, is open for the player. A gate that does not exist counts as shut                                                                                                                                                                          |
| `tag`                       | list           | The player has every one of these scoreboard tags, as set with `/tag`                                                                                                                                                                                                                 |
| `noTag`                     | list           | The player has none of these scoreboard tags                                                                                                                                                                                                                                          |
| `holds`                     | object         | The player holds the item in either hand: `{ "item": "minecraft:diamond", "count": 2 }`. `item` is written as elsewhere in a pack, `count` defaults to `1` and is how many the stack needs                                                                                            |
| `timeFrom`, `timeTo`        | int            | The day clock is inside this window, which may run past midnight, such as `13000` to `1000`. The clock follows the dimension's `dayLength` and `fixedTime`                                                                                                                            |
| `dayAtLeast`                | int            | The day number is at least this                                                                                                                                                                                                                                                       |
| `advancement`               | text           | The player has this advancement                                                                                                                                                                                                                                                       |
| `portway`, `network`        | text           | The player has a portway of that block id, or of that network, on their list or among the global ones. Either may be left out                                                                                                                                                         |
| `via`                       | text           | Only for a `dimension_enter` rule: how the player got there, `rocket`, `portal`, `portway` or `command`. A dimension change nothing else claims, such as `/tp`, counts as `command`. A GalaxySpace survival arrival on Barnarda C also counts as `rocket`. Without it, any way counts |
| `gameMode`                  | text           | The player is in this game mode: `survival`, `creative`, `adventure` or `spectator`                                                                                                                                                                                                   |
| `notTeam`                   | text or list   | The player is on none of these scoreboard teams                                                                                                                                                                                                                                       |
| `anyTeam`                   | boolean        | `true`: the player is on some scoreboard team                                                                                                                                                                                                                                         |
| `team`                      | text or list   | The player is on this scoreboard team, or on one of them for a list                                                                                                                                                                                                                   |
| `dietAtLeast`               | int            | The remembered meals of the player hold at least this many different foods, or with `dietCount` `lifetime` every food the player has ever eaten (needs a Food variety file)                                                                                                           |
| `dietCount`                 | text           | `memory` (default) or `lifetime`: what `dietAtLeast` counts                                                                                                                                                                                                                           |
| `scoreOf`                   | text           | `player` (default) or `team`: whose row of the objective `scoreAtLeast` reads                                                                                                                                                                                                         |
| `objective`, `scoreAtLeast` | text, int      | The player's score in the objective is at least this                                                                                                                                                                                                                                  |
| `worn`                      | text           | The player wears this item in an armor slot, or in a Baubles slot when Baubles is installed. Written as an item elsewhere in a pack, such as `minecraft:iron_helmet`. The `worn` trigger needs it                                                                                     |
| `data`                      | object or list | Every one of these synced value checks holds. See [Synced data](05-creatures-and-hazards-1.md#synced-data)                                                                                                                                                                            |

### The card

*cards*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "points": { "objective": "duel", "amount": 2 },
  "sound": "minecraft:block.note.chime"
}
```

A card takes the script members beside its `runs`, in the same object: `scriptFile` or `script`, `args` and `include`. A card script that returns `"cancel"` stops the card, and its function does not run, since the script runs before the function on a card. The card's `when` takes a `script` member too. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Setting      | Type    | Default          | What it does                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------ | ------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | text    | none             | The first line, drawn larger on a center card                                                                                                                                                                                                                                                                                                                                                                              |
| `lines`      | list    | none             | Up to sixteen lines. A rule needs a title or lines, apart from a built-in one. `{player}`, `{dim}`, `{biome}`, `{day}`, `{team}` (the player's scoreboard team id), `{teamName}` (its display name), `{score:<objective>}` (the player's score, 0 with none) and `{winner}` (the round winner, empty outside `round_end`) are filled in; `{text}` is the built-in message, and on a line of its own gives every line of it |
| `style`      | text    | `corner`         | `corner` is the card in the lower right that `saysCard` shows; `center` is a card in the middle of the screen; `chat` is chat lines; `bar` is the action bar                                                                                                                                                                                                                                                               |
| `icon`       | text    | `saysIcon`       | An item drawn on a corner card. Empty draws none                                                                                                                                                                                                                                                                                                                                                                           |
| `color`      | text    | `saysColor`      | The card's background color as hex                                                                                                                                                                                                                                                                                                                                                                                         |
| `image`      | text    | `saysImage`      | A PNG from the pack's client assets, stretched over the card as its background                                                                                                                                                                                                                                                                                                                                             |
| `background` | boolean | `saysBackground` | `true`: draws the panel, its border and the color stripe. `false`: drops the panel, its border and the color stripe; the text keeps its shadow, and an `image` still draws                                                                                                                                                                                                                                                 |
| `font`       | text    | `saysFont`       | The font the card's text is drawn in, as `namespace:name`. Empty uses the RDPL font                                                                                                                                                                                                                                                                                                                                        |
| `sound`      | text    | none             | A sound event id, such as `minecraft:entity.player.levelup`, played to each player the card is shown to. Empty plays none                                                                                                                                                                                                                                                                                                  |
| `ticks`      | int     | `0`              | How long the card stays, fading included. `0` keeps the standard `160`                                                                                                                                                                                                                                                                                                                                                     |
| `audience`   | text    | `player`         | Who sees it: `player`, `everyone`, `dimension` (everyone in the player's dimension) or `team` (the player's scoreboard team)                                                                                                                                                                                                                                                                                               |
| `repeat`     | text    | `always`         | `always`, `once_per_player`, `once_per_world`, `once_per_session` (again after the player logs back in) or `once_per_team` (once for each scoreboard team; a player on no team counts as their own)                                                                                                                                                                                                                        |
| `cooldown`   | int     | `0`              | Seconds before the rule fires again for the same player                                                                                                                                                                                                                                                                                                                                                                    |
| `runs`       | text    | none             | A function run as the player when the rule fires                                                                                                                                                                                                                                                                                                                                                                           |
| `sets`       | object  | none             | Synced values to set for the player the rule fires for, as `name: value`. See [Synced data](05-creatures-and-hazards-1.md#synced-data)                                                                                                                                                                                                                                                                                     |
| `worldSets`  | object  | none             | Synced values to set for the whole world, in the same form                                                                                                                                                                                                                                                                                                                                                                 |
| `teamSets`   | object  | none             | Synced values to set for the team of the player the rule fires for, in the same form                                                                                                                                                                                                                                                                                                                                       |
| `points`     | object  | none             | `objective` and `amount` (default `1`): each time the rule fires, the player is credited `amount` on that score file's objective, as a kill is, so team totals, `endsAtScore` and a finished round apply. An objective no score file keeps pays nothing                                                                                                                                                                    |
| `loot`       | text    | none             | A loot table rolled for the player the card is shown to, each time it fires. Empty rolls none                                                                                                                                                                                                                                                                                                                              |
| `dialog`     | text    | none             | For a `dialog_pick` rule, a dialog id: only a pick in that dialog fires it                                                                                                                                                                                                                                                                                                                                                 |
| `data`       | text    | none             | For a `data_change` rule, a synced value name: only a change of that value fires it. A name that is not valid skips the rule                                                                                                                                                                                                                                                                                               |

A corner card goes to chat when `saysCard` is `false`. What a player has been shown is kept with the player, so it survives death and moving between dimensions; `once_per_world` is kept with the world.

`sets`, `teamSets` and `worldSets` are applied when the rule fires, after its checks pass and before the card is built, so the card's own text already shows the new values. `title` and `lines` can show a synced value with `{data:name|fallback}`, see [Synced data](05-creatures-and-hazards-1.md#synced-data).

The RDPL font, `resourcedatapackloader:rdpl`, is the default for all text: cards, Says messages, the welcome and hold notes, the world intro, and the game's own menus, chat, HUD and tooltips. Its bold and italic cuts are `resourcedatapackloader:rdpl_bold` and `resourcedatapackloader:rdpl_italic`. The enchanting table's lettering stays the game's.

RDPL ships these fonts and characters. A card, note or intro `font` can name an RDPL font by its short name, or by its full id:

| Name                                                  | What it draws                                                                                                                                                                                |
| ----------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl` (or `resourcedatapackloader:rdpl`)             | The RDPL font, with Cyrillic (U+0400 to U+04FF) and the runic alphabet (U+16A0 to U+16F8)                                                                                                    |
| `rdpl_runic` (or `resourcedatapackloader:rdpl_runic`) | A rune cipher: the letters A to Z and a to z draw as runes, and every other character draws in the RDPL font. A bold run draws in `rdpl_runic_bold` and an italic run in `rdpl_runic_italic` |
| Runes, U+16A0 to U+16F8                               | Written as the runic characters themselves (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), in any text the RDPL font draws, chat included; bold and italic runs keep their cut                                                |

A card font is a PNG at `assets/<namespace>/textures/font/<name>.png`, a grid of 16 by 16 glyphs laid out like the game's own `ascii.png`, and the card is sized to the glyph widths read from it. A `<name>_cyrillic.png` beside it, the same grid holding Unicode U+0400 to U+04FF, draws Cyrillic; without one, Cyrillic comes from the game's own pages. A `<name>_runes.png`, the same grid holding U+1600 to U+16FF, draws runes the same way. The 1.20.1 and 1.21.1 builds read a font definition at `assets/<namespace>/font/<name>.json` instead, whose `bitmap` provider can point at the same PNG, so a pack that ships both files draws the same lettering on all three versions. `minecraft:default` names the game's font. A font no pack holds falls back to the game's font, with one warning in `rdpl.log`.

A pack changes the RDPL font by shipping its own `assets/resourcedatapackloader/textures/font/rdpl.png` (and `rdpl_bold.png`, `rdpl_italic.png` and their `_cyrillic.png` and `_runes.png` sheets), which replaces it everywhere, the game's text included. A pack that ships `assets/minecraft/textures/font/ascii.png`, a copy of vanilla's for instance, gives the game's own text that font instead, with Cyrillic and runes from the game's pages; RDPL's own text keeps the RDPL font unless `saysFont` is `minecraft:default`.

Card titles and lines, Says messages and the welcome and hold notes take the inline marks in the table under World intro, Text formatting: bold, italic, bold italic, strikethrough, code, links and runic spans. A bold run draws in the font's `_bold` cut and an italic run in its `_italic` cut; for a font without that cut the run takes the game's bold or italic style, and the card is sized to the runs as drawn. Players without the mod get the same marks as chat formatting, and a runic span as its plain letters.

### Built-in rules

*cards*

| Id                       | The message                                                        | Its text comes from                                                                                                              |
| ------------------------ | ------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | A gate opens                                                       | `unlockedMessage` in [Gates](06-the-world-2.md#gates)                                                                            |
| `rdpl:gate_blocked`      | A closed gate turns a player back, on the action bar               | `blockedMessage` in [Gates](06-the-world-2.md#gates)                                                                             |
| `rdpl:gate_stay`         | The time left in a gate's dimension, on the action bar             | `stayMessage` in [Gates](06-the-world-2.md#gates)                                                                                |
| `rdpl:gate_expired`      | A gate's time budget is used up, or a player is turned back for it | `onExpire.message` in [Gates](06-the-world-2.md#gates)                                                                           |
| `rdpl:gate_loot_left`    | Marked loot stays behind as a player leaves a gate's dimension     | `dropOnLeave.message` in [Gates](06-the-world-2.md#gates)                                                                        |
| `rdpl:team_joined`       | A player joins a side                                              | the side's `displayName`                                                                                                         |
| `rdpl:team_lead`         | The lead of a side comes to a player                               | `leadSays` in [Teams](#teams)                                                                                                    |
| `rdpl:team_picked`       | A player is picked for a side                                      | the side's `displayName`                                                                                                         |
| `rdpl:team_round_ended`  | The round ended, so a player is moved to a side                    | the side's `displayName`                                                                                                         |
| `rdpl:downed`            | A player goes down instead of dying                                | `down.says` in [Teams](#teams)                                                                                                   |
| `rdpl:revived`           | A teammate revives a downed player                                 | `down.revivedSays` in [Teams](#teams)                                                                                            |
| `rdpl:lobby_joins`       | A player who logs in mid-round is sent to the lobby                | `opens.joinsSays` in [The lobby](#the-lobby)                                                                                     |
| `rdpl:lobby_note`        | The mid-screen lobby line                                          | `opens.says`, `opens.leaderSays` in [The lobby](#the-lobby)                                                                      |
| `rdpl:scoring_results`   | The standings at the end of a round, to each player                | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` in [Results](#results) |
| `rdpl:scoring_out`       | A knocked-out player                                               | `ends.outSays` in [How a round ends](#how-a-round-ends)                                                                          |
| `rdpl:reset_lead`        | The lead resets the round                                          | `reset.leadSays` in [Resetting a round](#resetting-a-round)                                                                      |
| `rdpl:reset_vote`        | A reset vote is called                                             | `reset.voteSays`                                                                                                                 |
| `rdpl:reset_pass`        | The vote passes                                                    | `reset.passSays`                                                                                                                 |
| `rdpl:reset_fail`        | The vote fails                                                     | `reset.failSays`                                                                                                                 |
| `rdpl:portway_activated` | A player adds a portway to their list, on the action bar           | the language file                                                                                                                |
| `rdpl:portway_refused`   | A portway turns a player back, on the action bar                   | the language file                                                                                                                |
| `rdpl:portway_forgot`    | A stop leaves a player's list, on the action bar                   | the language file                                                                                                                |
| `rdpl:anvil_waits`       | An anvil's work waits on an advancement                            | [Anvil work](04-crafting-loot-and-trade.md#anvil-work)                                                                           |
| `rdpl:threat`            | A player's threat band changes                                     | `threatSays`                                                                                                                     |
| `rdpl:prospect`          | Each line a prospecting find reports                               | the find                                                                                                                         |
| `rdpl:prospect_none`     | Prospecting found nothing                                          | the language file                                                                                                                |
| `rdpl:board_result`      | A board game ends                                                  | the language file                                                                                                                |
| `rdpl:pregen_ended`      | Pregeneration finishes or stops                                    | `pregenFinishedSays`, `pregenStoppedSays` in [Pregeneration](07-generating-the-world.md#pregeneration)                           |
| `rdpl:retrogen_done`     | A retrogen pass has caught up every queued chunk                   | `Caught up N existing chunk(s)`, not from a setting, in [Retrogen](07-generating-the-world.md#retrogen)                          |
| `rdpl:pregen_running`    | The progress line a player sees on joining during pregeneration    | `pregenRunningSays`                                                                                                              |

`welcomeSays` is not a rule and keeps its logo; a `first_join` or `dimension_enter` rule adds to it. The action-bar countdowns and tallies of a round stay as their settings make them.

## Dialogs

*game modes*

`<namespace>/dialogs/*.json`

The file name is yours to choose, only the folder is read, and several files stack. Each file is one dialog, and its id is `<namespace>:<file name>`. An entity variant opens a dialog through its `dialog` key: a right-click on that entity then shows the dialog's `start` node, in place of whatever the entity does on a right-click, such as a villager's trade screen.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

The first reply goes to the `who` node, which has a `title` of its own and a reply back. The second runs a function and shows a card. The third is hidden unless the player is in adventure mode, and the last has no `goto`, so it ends the talk. A panel taller than the screen scrolls with the mouse wheel or the scrollbar on its right.

### Dialog keys

*dialogs*

```json
{
  "start": "hello",
  "starts": [
    { "node": "returning", "when": { "advancement": "mypack:met_guide" } }
  ],
  "opens": "mypack:guide_talk_begins",
  "closes": "mypack:guide_talk_ends",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}."],
      "replies": [
        { "text": "Trade a ruby for a map.", "takes": { "item": "mypack:ruby", "count": 1 }, "loot": "mypack:map_reward", "goto": "hello" },
        { "text": "Goodbye." }
      ]
    },
    "returning": { "lines": ["Back again?"], "replies": [{ "text": "Goodbye." }] }
  }
}
```

The talk opens at `returning` for a player who has the advancement, and at `hello` for everyone else. `opens` runs when the talk opens, after the start node is chosen, and `closes` runs when it ends. The reply that takes a ruby is hidden from a player without one, and a pick takes the ruby and then rolls the map loot.

`opens` and `closes` take the object form, with `runs` and the script members beside it. A reply takes the script members flat, beside its `runs`. A reply script that returns `"cancel"` refuses the pick and draws the node again, and its function does not run. A start's `when` and a reply's `when` take a `script` member as well. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

A reply in a node can carry its own script the same way:

```json
{ "text": "I want work.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Setting           | Type                               | Default            | What it does                                                                                                                                                                                                                                    |
| ----------------- | ---------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | text                               | none, required     | The name of the node a talk opens at. A dialog whose `start` is not one of its nodes is dropped                                                                                                                                                 |
| `nodes`           | object                             | none, required     | The nodes, each under its own name. Up to 64                                                                                                                                                                                                    |
| `title`           | text                               | the variant's name | The first line of the panel. `{npc}` is the entity's name                                                                                                                                                                                       |
| `icon`            | text                               | `saysIcon`         | As on a card, see [The card](#the-card)                                                                                                                                                                                                         |
| `color`           | text                               | `saysColor`        | As on a card, see [The card](#the-card)                                                                                                                                                                                                         |
| `image`           | text                               | `saysImage`        | As on a card, see [The card](#the-card)                                                                                                                                                                                                         |
| `background`      | boolean                            | `saysBackground`   | `true`: as on a card, see [The card](#the-card). `false`: no panel, border or color stripe is drawn                                                                                                                                             |
| `font`            | text                               | `saysFont`         | As on a card, see [The card](#the-card)                                                                                                                                                                                                         |
| `titleColor`      | text                               | `FFFFFF`           | The color of the title, as a hex value                                                                                                                                                                                                          |
| `textColor`       | text                               | `E8E8E8`           | The color of the lines under the title, as a hex value                                                                                                                                                                                          |
| `replyColor`      | text                               | `FFFFFF`           | The color of the replies, as a hex value                                                                                                                                                                                                        |
| `hoverColor`      | text                               | `FFFF55`           | The color of the reply under the pointer, as a hex value                                                                                                                                                                                        |
| `hoverBackground` | text                               | `FFFFFF`           | The color of the band behind the reply under the pointer, as a hex value. It is drawn 25% opaque                                                                                                                                                |
| `history`         | boolean                            | `true`             | `true`: keeps the `<` and `>` buttons that page back through the lines already shown in this talk. `false`: removes them                                                                                                                        |
| `starts`          | list of objects                    | none               | Each entry is `{ "node", "when" }`, the `when` as in [When](#when). The first entry whose `when` holds, or that has none, picks the node the talk opens at. `node` must name one of the nodes. With no entry holding, the talk opens at `start` |
| `opens`           | function                           | none               | Runs as the player when the talk opens, after the start node is chosen                                                                                                                                                                          |
| `closes`          | function                           | none               | Runs as the player when the talk ends, however it ends                                                                                                                                                                                          |
| `requires`        | list of mod ids or pack namespaces | none               | The file is skipped unless all are present                                                                                                                                                                                                      |

### Node keys

*dialogs*

| Setting   | Type | Default            | What it does                                                                                                  |
| --------- | ---- | ------------------ | ------------------------------------------------------------------------------------------------------------- |
| `title`   | text | the dialog's title | Replaces the dialog's `title` while this node is shown                                                        |
| `lines`   | list | none               | Up to sixteen lines. `{player}`, `{npc}`, `{dim}`, `{biome}` and `{day}` are filled in                        |
| `replies` | list | none               | Up to eight replies, shown as a numbered list. A node with none only shows its lines, and the talk ends there |

### Reply keys

*dialogs*

| Setting     | Type    | Default               | What it does                                                                                                                                                                                                                                                                                                     |
| ----------- | ------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`      | text    | none, required        | The reply as the player reads it. A reply without `text` is dropped                                                                                                                                                                                                                                              |
| `goto`      | text    | none                  | The node to go to next, by name. A reply whose `goto` names no node is dropped                                                                                                                                                                                                                                   |
| `card`      | text    | none                  | The id of a rule from [Cards](#cards), shown when the reply is picked. Its `when`, `repeat` and `cooldown` are skipped, and its `runs` still run                                                                                                                                                                 |
| `runs`      | text    | none                  | A function run as the player when the reply is picked. This is how a reply runs commands                                                                                                                                                                                                                         |
| `when`      | object  | none                  | The conditions of [When](#when). A reply that fails them is hidden                                                                                                                                                                                                                                               |
| `close`     | boolean | `true` without `goto` | `true`: ends the talk after the pick. It does nothing when `goto` is set. `false`: the talk does not end after the pick                                                                                                                                                                                          |
| `trade`     | boolean | `false`               | `true`: opens the speaker's own trades after the pick and ends the talk, so `goto` is ignored. A speaker that is not a merchant, or is busy trading, opens nothing, and the talk still ends. `false`: no trades open, and `goto` is not ignored                                                                  |
| `sets`      | object  | none                  | Synced values to set for the player who picked, as `name: value`. See [Synced data](05-creatures-and-hazards-1.md#synced-data)                                                                                                                                                                                   |
| `takes`     | object  | none                  | An item the reply takes, as `{ "item", "count" }`, `count` defaulting to 1. The reply is hidden from a player who lacks it. On a pick the player is checked again, and the node is drawn again if they lack it, otherwise the item is taken. An item that names nothing usable skips the reply and logs an error |
| `loot`      | text    | none                  | A loot table rolled for the player who picked, after the pick's `runs` and `card`                                                                                                                                                                                                                                |
| `worldSets` | object  | none                  | Synced values to set for the whole world, in the same form                                                                                                                                                                                                                                                       |
| `teamSets`  | object  | none                  | Synced values to set for the team of the player the rule fires for, in the same form                                                                                                                                                                                                                             |

A pick runs `runs`, then shows `card`, then goes to `goto` or ends the talk. A dialog holds no state of its own: it is not saved, and a talk that was closed, or cut off when the player logged out, cannot be resumed. A branch that must remember something sets a score or a tag in its function.

A pick sets `sets`, `teamSets` and `worldSets` first, then runs `runs`. A dialog's `title`, a node's `title` and `lines`, and a reply's `text` can show a synced value with `{data:name|fallback}`, and `when` on a reply can test one with `data`, see [Synced data](05-creatures-and-hazards-1.md#synced-data). A node shows the values as they are when the node is drawn, so a reply that sets one and goes to another node shows the new value there.

A client with the mod shows a dialog as a panel near the bottom of the screen, with one row for each reply. Click a row or press its number, 1 to 8; Esc or the inventory key closes the talk. A vanilla client gets the same text as chat lines, where each reply is a clickable `[n]` that runs `/rdplserver talk n`. The server accepts a pick only while the entity is alive and within 8 blocks of the player, and ignores a number the current node does not have; the screen closes itself when the player moves more than 8 blocks away. A missing `start`, a reply with no `text` and an unknown `goto` are logged and drop the dialog or the reply, and an entity variant whose `dialog` no pack provides is logged and has none.

## Dice and decks

*game modes*

`<namespace>/dice/*.json`

The file name is yours to choose, and several files stack. A file names dice whose faces carry weights, decks of cards that are drawn without putting them back, who hears a roll by default, and the wording of the results. The rolls themselves are made with [`/rdplserver game`](11-reference.md#games) and by any item with [`rolls`](03-blocks-and-items-2.md#item-file-keys).

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "pickplayer": "{player} picks {result}",
    "pickteam": "{player} picks the team {result}",
    "heads": "Heads",
    "tails": "Tails",
    "lastnone": "Nobody has rolled yet",
    "nobody": "Nobody is here to hear it",
    "notallowed": "You may not do that",
    "usage": "Use: /rdplserver game coin",
    "die": "{player} rolls {dice}d{sides}: {result}",
    "packdie": "{player} rolls the {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} makes {result}",
    "advantage": "{player} rolls {dice} with advantage: {first}, {second}, so {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first}, {second}, so {result}",
    "pickmember": "{player} picks {result} from {team}",
    "draw": "{player} draws {result} from {deck}, {left} left",
    "reshuffled": "{player} reshuffles {deck} and draws {result}, {left} left",
    "shuffle": "{player} shuffles {deck}, {left} cards",
    "left": "{left} cards left in {deck}",
    "empty": "{deck} is empty",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "The team roll comes to {result}, {score} points",
    "tiebreak": "{objective} is tied between {sides}: {result} wins",
    "notie": "{objective} is not tied",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group} to move, {seconds} seconds",
    "turnclock": "{group}: {seconds} seconds",
    "turnwarn": "{group}: only {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes",
    "turngap": "Next turn in {seconds} seconds",
    "notturn": "It is not your turn",
    "noturns": "Turns are not running",
    "badsides": "{sides} is not a number of sides",
    "badroll": "{roll} is not a roll",
    "badaudience": "{audience} is not an audience",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}",
    "coin": "{player} tosses the old coin: {result}"
  }
}
```

A deck in its object form can act on the card it draws. `runs` gives a card's text a function to run as the player who drew it, and `loot` gives it a loot table whose items go to that player. A card without an entry, and a deck without these keys, only prints its chat line as before. A text that is not one of the deck's cards is logged and left out. Run from the console or a command block, the function runs as the server and no loot is given.

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse", "Nothing"],
      "runs": { "Curse": "mypack:bad_luck" },
      "loot": { "Gold": "mypack:fortune_gold" }
    }
  }
}
```

A deck's per-card `runs` values take the object form, so a card's function can carry its own script members beside `runs`. The function runs first, then the script. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Deck key | Type                   | Default | What it does                                                                                                               |
| -------- | ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------- |
| `runs`   | object of text to text | empty   | Card text to the function that runs when the card is drawn, after loot. The drawing player is the one the function runs as |
| `loot`   | object of text to text | empty   | Card text to the loot table rolled into the drawing player's inventory when the card is drawn, before the function runs    |

A `roll` card can match one drawn card with `drew`, and a script can listen to every roll with `dice_roll`.

| Key        | Type            | Default | What it does                                                                                                                                                                                                                                                                                            |
| ---------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | list of strings | none    | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                                                |
| `audience` | text            | `all`   | Who hears a roll that does not name its own: `self`, `team`, `all`, `radius <blocks>` or `silent`. The first pack that sets it wins; a later one is logged                                                                                                                                              |
| `dice`     | object          | empty   | Die name to an object of face to weight. A face of weight 2 comes up twice as often as one of weight 1. Weights are whole numbers of 1 or more                                                                                                                                                          |
| `decks`    | object          | empty   | Deck name to its list of cards, or to an object `{ "cards": [...], "reshuffle": false }`. `reshuffle` is `true` unless set: a draw from an empty deck reshuffles every card and draws. With `false` the deck stays empty until `game deck shuffle`. The object form also takes `runs` and `loot`, below |
| `says`     | object          | empty   | Wording key to text, used in place of the mod's own wording in every language. The keys and their placeholders are below                                                                                                                                                                                |

A die or deck name belongs to the first pack that loads it. Another pack using the same name, or the name `coin`, is left out with an error in the log. A pack die rolls with `game die <name>` and shows its face; stored as a score, it counts as the face's place in the file, starting at 1.

A deck is a pile that runs down. `game deck draw <name>` takes one card at random from what is left, and nothing comes back until the empty deck reshuffles itself on the next draw, or `game deck shuffle <name>` returns every card. The pile is saved with the world, so a restart does not reshuffle it.

Every roll uses the world's own random and is written to the log with who ran it, what they ran and what came out. `game last` shows the most recent ones. Results go out as ordinary chat lines built on the server, so a player without the mod reads them too. Dice notation reads as the count, `d`, the sides and an optional modifier: `3d8-2` is three eight-sided dice added together, minus 2, and `d20` is one twenty-sided die. Chat and the log spell the roll out, as in "Boss rolls 3 eight-sided dice, minus 2: [2, 6, 7] = 13", and `{dice}` holds that wording.

An item can store what it rolls, and a card can answer a roll. The item below rolls `2d6` when used, tells the audience, and writes the total as the holder's score in the `dice_total` objective. The card shows when anyone rolls `2d6` and gets 10 or more, and runs a function that can read that score.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "meta": 0 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "A Lucky Throw",
  "lines": ["{player} rolled high."],
  "runs": "mypack:lucky_throw"
}
```

Both `/rdplserver game` and an item roll fire the card, after the score is stored. A roll from the console or a command block has no player, so it fires no card. Without `rollStore` and `roll`, an item and a card behave as before.

| Wording key                                                   | Placeholders                                                  |
| ------------------------------------------------------------- | ------------------------------------------------------------- |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                        |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | none                                                          |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                   |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                               |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                   |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`       |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                              |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                    |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                |
| `left`, `empty`, `nodeck`                                     | `{deck}`, and `{left}` for `left`                             |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                              |
| `teamrollwin`                                                 | `{result}`, `{score}`                                         |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                          |
| `notie`, `noobjective`                                        | `{objective}`                                                 |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                        |
| `turnout`, `turnpass`                                         | `{group}`                                                     |
| `turngap`                                                     | `{seconds}`                                                   |
| `notturn`, `noturns`                                          | none                                                          |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}` in turn |

The mod's own wording is in its language files as `rdpl.game.<key>`, so a resource pack can also change it one language at a time.

## Board games

*game modes*

`<namespace>/games/*.json`

A file is one board game, named by its file name. It sets the board, the two sides, the pieces and how they move, the starting position, and what a result pays. `game board start <game> <board>` sets a board up where the sender stands, or at the position given: the squares are laid one block down, files running east and ranks running south, and every piece is a mob of the pack's choosing, held still, silent and unhurt, and named for its side. A taken piece stands beside the board.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "quiet": false,
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snowman", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:villager_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evocation_illager", "minecraft:vindication_illager"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3, "respectsClaims": true, "fakePlayers": false, "reach": 12 },
  "seat": { "advancement": "mypack:chess_club" },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": "mypack:chess_won", "loses": "mypack:chess_lost", "draws": "mypack:chess_drawn", "loot": "mypack:chess_prize" }
}
```

The result keys `wins`, `loses` and `draws` take the object form, with `runs` and the script members beside it. The function runs first, then the script. The script members are set out under [Scripts in any definition](09-control-1.md#scripts-in-any-definition).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Key                  | Type            | Default          | What it does                                                                                                                                                                                                                                                                          |
| -------------------- | --------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`           | list of strings | none             | Mod ids, pack namespaces or `config:` options that must be present, as in any definition                                                                                                                                                                                              |
| `name`               | text            | the file name    | The name shown in chat and on the result                                                                                                                                                                                                                                              |
| `board`              | object          | 8 by 8           | `files` and `ranks`, 2 to 16 each, and the `light` and `dark` block states laid under the squares. Left out, the ground stays as it is                                                                                                                                                |
| `sides`              | list            | `White`, `Black` | Two objects of `name` and `color`, a chat color. The first side moves first and sets up from the upper-case letters                                                                                                                                                                   |
| `pieces`             | object          | none             | Piece name to an object of the piece keys below                                                                                                                                                                                                                                       |
| `setup`              | list            | none             | One text per rank, rank 1 first. A piece's letter places it, upper case for the first side and lower case for the second, and `.` leaves the square empty                                                                                                                             |
| `rules`              | object          | none             | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw`, `respectsClaims`, `fakePlayers` and `reach`, below                                                                                                                                                                         |
| `clock`              | object          | none             | `minutes` for each side and `addSeconds` added after each move. A side whose time runs out loses                                                                                                                                                                                      |
| `ai`                 | number          | `2`              | The computer's level, 1 to 4, for a side no one holds                                                                                                                                                                                                                                 |
| `result`             | object          | none             | The `objective` paid when the game ends, with `win`, `draw` and `loss` points, 1, 0 and 0 when left out                                                                                                                                                                               |
| `result.paysSelf`    | true or false   | `true`           | `true`: a player who holds both sides is paid for both. `false`: nothing is paid when one player holds both sides                                                                                                                                                                     |
| `result.paysClosed`  | true or false   | `true`           | `true`: points are paid while scoring is closed, such as a lobby wait. `false`: nothing is paid while scoring is closed. Points are never paid into a round that already ended                                                                                                        |
| `result.paysMembers` | true or false   | `false`          | `true`: the points go to each online member of the holder's team as the objective's `individuals` and `teamTotals` say. `false`: the holder's own row is paid                                                                                                                         |
| `result.wins`        | text            | none             | A function run as each online player who holds the winning side, when a game ends with a winner. Not run for a player who holds both sides while `paysSelf` is `false`                                                                                                                |
| `result.loses`       | text            | none             | A function run as each online player who holds the losing side, when a game ends with a winner. Same rule for a player who holds both sides                                                                                                                                           |
| `result.draws`       | text            | none             | A function run as each online player who holds either side, when a game ends drawn. Same rule for a player who holds both sides                                                                                                                                                       |
| `result.loot`        | text            | none             | A loot table rolled for each online player who holds the winning side, the stacks going to the player's inventory. Nothing is rolled for a draw                                                                                                                                       |
| `seat`               | object          | none             | A `when` condition, as in a card, that a player must meet to take a free seat. A player who fails it is refused with a chat line and does not take the seat. A seat already held is not asked again                                                                                   |
| `quiet`              | true or false   | `false`          | `true`: leaves the move, pick and check lines out of chat. Refusals and the result are still sent, and every move is still written to `logs/rdpl.log`. `false`: they are sent to chat too. Refusals and the result are still sent, and every move is still written to `logs/rdpl.log` |

| Piece key   | Type          | What it does                                                                                                                                                                                                                                                                                                                           |
| ----------- | ------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `letter`    | text          | The letter used in `setup` and in `game board show`                                                                                                                                                                                                                                                                                    |
| `value`     | number        | Its worth to the computer                                                                                                                                                                                                                                                                                                              |
| `mobs`      | list          | The mob for each side, first side first. `mob` gives one for both                                                                                                                                                                                                                                                                      |
| `moves`     | list          | Steps as objects: `steps`, a list of `[file, rank]` offsets seen from the side's own end; `slides`, to go on until blocked; `captures`, `both` (the default), `never`, `only` or `hop`, which jumps a piece of the other side to the empty square behind it and takes it; and `firstRange`, how many steps it may go on its first move |
| `royal`     | true or false | `true`: the side loses when this piece is checkmated, and no move may leave it attacked. `false`: the piece is not royal, and checkmate does not end the game through it. With no royal piece, a side left without a move loses                                                                                                        |
| `enPassant` | true or false | `true`: may take a piece that has just gone two squares past it. `false`: it may not take en passant                                                                                                                                                                                                                                   |
| `castles`   | text          | A partner piece: this piece moves two squares toward an unmoved partner, which jumps over it                                                                                                                                                                                                                                           |
| `promotes`  | list          | What it may become on the far rank. The first is used unless the move names another                                                                                                                                                                                                                                                    |

| Rule             | What it does                                                                                                                                                                                                                                                                  |
| ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | A side that can take must take                                                                                                                                                                                                                                                |
| `chainCaptures`  | After a taking hop, the same piece goes on taking while it can                                                                                                                                                                                                                |
| `quietDraw`      | How many moves in a row, both sides counted, may go by without a take or a move by a piece that can promote before the game is drawn. 0 never draws                                                                                                                           |
| `respectsClaims` | `true`: a player needs the claim's permission at the square (the square's block for a click on the square or a piece, the starting square for `game board move`) to pick, move or take a seat; a refused player gets a chat line. `false` (the default): claims are not asked |
| `fakePlayers`    | `false`: a fake player, such as a machine or a deployer, is refused at every click and move. `true` (the default): it plays like anyone                                                                                                                                       |
| `reach`          | How many blocks from the board's start position a player may be, in the board's dimension, to click a piece or square or use `game board move`. 0 (the default) sets no limit                                                                                                 |
| `repeatDraw`     | The game is drawn when the same position, with the same side to move, comes up this many times; 3 is chess's threefold repetition. Only positions since the last take or move by a piece that can promote count. 0 never draws                                                |

A side belongs to the first player to right-click one of its pieces, or to that player's scoreboard team when they are on one, so any member can then play it. A side no one holds is played by the computer once the other side is taken, or at once when `game board ai` sets a level for it; the computer thinks away from the server thread, and its move is made on it. Right-click a piece to see where it can go, then right-click a square or a piece of the other side to move there. `game board move` does the same by square names, such as `e2 e4`, with a piece name at the end for a promotion. When a move promotes and `promotes` lists more than one piece, the player picks one from clickable choices in chat; the first is played when no choice comes within 10 seconds or the player clicks on the board instead. The computer picks the one it judges best. A piece that takes strikes the taken one first, with a swing, a hurt flash and a hit sound but no damage, and the taken piece then moves to its line beside the board.

`game board resign` gives the game up. `game board draw` offers a draw, which the other side accepts with the same command; the computer turns it down when it stands better. `game board takeback` asks to undo the asker's last move, and the other side agrees with the same command; against the computer it is undone at once.

A board is kept in the world's saved data as its list of moves. When the world loads or the pack reloads, the position is played back from that list, the pieces are put back to match it, and any older piece of the board is removed.

At the end, `result` pays each side's holder in its objective, as a player or a team row. The result goes to the players near the board and those who hold a side, as the `rdpl:board_result` card when a card file sets that id and as a chat line otherwise. The wording is in the mod's language files as `rdpl.game.board.<key>`.

---

[Contents](../../HOWTO.md#english) · [← Previous](07-generating-the-world.md) · [Next →](09-control-1.md)
