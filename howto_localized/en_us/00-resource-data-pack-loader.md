[Contents](../../HOWTO.md#english) · [Next →](01-getting-started.md)

# Resource Data Pack Loader

**One folder that overrides anything Minecraft or a mod provides, defines new content from JSON, and controls what generates, in every world, on clients and servers, with nothing for players to switch on.**

Fifteen working examples. Drop any of them straight into `rdploader` and look at how each file is written.

- [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) covers most features, blocks, items, biomes, a dimension, a world template and every worldgen shape.
- [RDPLExampleOrePackVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleOrePackVoid.zip) makes the overworld an empty void with worldgen hanging in the air, one shape per height band, so each is easy to see on its own.
- [RDPLExampleVeinShapes.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapes.zip) puts three ore veins into an ordinary overworld, one per vein pattern (plain, banded and tube), each with rich, normal and poor tiers and a few marker blocks on the surface above it to prospect by.
- [RDPLExampleVeinShapesVoid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleVeinShapesVoid.zip) hangs the same three vein patterns in an empty void, so each shape can be seen whole.
- [RDPLExampleDeepWorld.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleDeepWorld.zip) makes the overworld a rubic world with 256 blocks of generated world below the vanilla one and 128 above it: the deep stone blend, modern noise caves, ravines, banded ore veins, three cave regions to descend through, and floating islands overhead cut by the same noise.
- [RDPLExampleContainers.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleContainers.zip) adds blocks and carried items that hold an inventory, in every size from three slots to the largest allowed, with a loot table, the chest model tinted out of the vanilla sheet, every texture drawn as a pixel map, and two pouches that can be worn in Baubles.
- [RDPLExampleMegaCity32.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity32.zip) makes a superflat world holding one deliberately enormous village, grown to a thousand plots and pinned to the origin, with the streets dressed as concrete roads, sidewalks, dashed centers and lamp posts, sewers under the streets, two subway lines with stations under those and a railway through the town, and the buildings composed from structure maps in four sizes and three facades rather than from vanilla houses.
- [RDPLExampleMegaCity64.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleMegaCity64.zip) is that same city on a rubic world with its ceiling at 512 and the clouds lifted to 384, so towers stand 256 blocks over the street, and every district rolls a block depth of 16, 32 or 64 so a coarse grid mixes with a fine one. The city has no edge: every district of the world is a town of its own, so the streets run on wherever you go.
- [RDPLExampleCityCustomMap.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleCityCustomMap.zip) draws that same city from a city map instead of rolling it: one grid of characters at 48 blocks a cell, with a palette naming streets, plazas, alleys and weighted picks of building, so the block plan is laid out by hand.
- [MCTKamikazeDemo.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/MCTKamikazeDemo.zip) pits four factions against each other in a bedrock arena under permanent night: each side is a real vanilla scoreboard team its mobs join as they spawn, a side scores for every mob of another side it kills, a round ends on a card after two minutes, and three rounds make a match.
- [RDPLExampleRaid.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleRaid.zip) sets a flat world around a village whose well is a bell pavilion and hands the player a Bad Omen on joining: five waves of vanilla illagers, a witch and the pack's own Pillagers, Raid Captains, Axe Throwers and Ravagers, the omen and Hero of the Village as the pack's own effects with pixel map icons, a drink that brings the omen back, and the functions that end the raid.
- [RDPLExampleGalacticraft.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGalacticraft.zip) needs Galacticraft and puts a star system of its own on the star map, with a planet reached by a tier 2 rocket that has its own sky, gravity, day length, weather and atmosphere, a planet to look at but never land on, and, with GalaxySpace, an ice planet around Tau Ceti.
- [RDPLExampleGameHall.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleGameHall.zip) makes a flat world into a game hall: weighted pack dice, a mobs deck that reshuffles itself and a fortune deck that stays empty until shuffled, a Dice Cup that rolls 2d6 on a right-click, a dice Duel against the House, played turn by turn, that settles a level finish by a tiebreak draw, and chess and checkers played with mobs against the computer.
- [RDPLExampleColony.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleColony.zip) builds a work yard by itself when you close the intro and puts villager workers to every kind of work order: a miner whose reach grows with its pickaxe, a lumberjack that keeps what it chops, a farmer that keeps a standing stock of wheat, and a porter that hauls cobblestone, each opened by a sign, a tool, a hire or a stock chest.
- [RDPLExampleScripts.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExampleScripts.zip) shows every script form on a small shrine: event entries with inline and file scripts for all six events, each filter, `every`, events a script cancels, two items that run a script on use, and most of what `rdpl` reaches, from saved data and stages to scores, cards and a structure.
---

## Contents

**Getting started**
- [What it is](01-getting-started.md#what-it-is)
- [Where files go](01-getting-started.md#where-files-go)
- [Reading the tables](01-getting-started.md#reading-the-tables)
- [The one rule](01-getting-started.md#the-one-rule)
- [Organizing packs](01-getting-started.md#organizing-packs)
  - [Parenthesized folders](01-getting-started.md#parenthesized-folders)
- [Resource packs: who wins](01-getting-started.md#resource-packs-who-wins)
  - [The pack list](01-getting-started.md#the-pack-list)

**How packs work**
- [How definitions work](02-how-packs-work.md#how-definitions-work)
- [What you can override](02-how-packs-work.md#what-you-can-override)
- [Server-side packs](02-how-packs-work.md#server-side-packs)
- [Registry renames](02-how-packs-work.md#registry-renames)
- [Mod API](02-how-packs-work.md#mod-api)
- [Packs written for 1.20.1, 1.21.1 and 26.x](02-how-packs-work.md#packs-written-for-1201-1211-and-26x)

**Blocks and items**
- [Blocks](03-blocks-and-items-1.md#blocks)
- [Tall plants](03-blocks-and-items-1.md#tall-plants)
- [Containers](03-blocks-and-items-1.md#containers)
- [Bells](03-blocks-and-items-1.md#bells)
- [Portways](03-blocks-and-items-1.md#portways)
- [Models, blockstates and textures](03-blocks-and-items-1.md#models-blockstates-and-textures)
- [Blockstates by type](03-blocks-and-items-1.md#blockstates-by-type)
- [Making vanilla treat your block properly](03-blocks-and-items-1.md#making-vanilla-treat-your-block-properly)
- [Items](03-blocks-and-items-2.md#items)
  - [Derived items](03-blocks-and-items-2.md#derived-items)
- [Fireworks](03-blocks-and-items-2.md#fireworks)
- [Fluids](03-blocks-and-items-2.md#fluids)
- [Materials, tabs, sounds, ore dictionary](03-blocks-and-items-2.md#materials-tabs-sounds-ore-dictionary)
- [Property overrides](03-blocks-and-items-2.md#property-overrides)
- [Hardness groups](03-blocks-and-items-2.md#hardness-groups)
- [Grass seeds](03-blocks-and-items-2.md#grass-seeds)

**Crafting, loot and trade**
- [Disabled blocks and items](04-crafting-loot-and-trade.md#disabled-blocks-and-items)
- [Item locks](04-crafting-loot-and-trade.md#item-locks)
- [Item weights](04-crafting-loot-and-trade.md#item-weights)
- [Furnace recipes and fuels](04-crafting-loot-and-trade.md#furnace-recipes-and-fuels)
- [Recipe removals](04-crafting-loot-and-trade.md#recipe-removals)
- [Recipe swaps](04-crafting-loot-and-trade.md#recipe-swaps)
- [Machine recipes](04-crafting-loot-and-trade.md#machine-recipes)
- [Recipe locks](04-crafting-loot-and-trade.md#recipe-locks)
- [Craft rules](04-crafting-loot-and-trade.md#craft-rules)
- [Generators](04-crafting-loot-and-trade.md#generators)
- [Tooltips](04-crafting-loot-and-trade.md#tooltips)
- [Language gates](04-crafting-loot-and-trade.md#language-gates)
- [Potions, potion types and brewing](04-crafting-loot-and-trade.md#potions-potion-types-and-brewing)
- [Enchantments](04-crafting-loot-and-trade.md#enchantments)
- [Anvil work](04-crafting-loot-and-trade.md#anvil-work)
- [Affixes and sockets](04-crafting-loot-and-trade.md#affixes-and-sockets)
- [Enchanting table](04-crafting-loot-and-trade.md#enchanting-table)
- [Sleeping](04-crafting-loot-and-trade.md#sleeping)
- [Block drops](04-crafting-loot-and-trade.md#block-drops)
- [Breeding foods](04-crafting-loot-and-trade.md#breeding-foods)
- [Right-click harvest](04-crafting-loot-and-trade.md#right-click-harvest)
- [Vein mining](04-crafting-loot-and-trade.md#vein-mining)
- [Falling columns](04-crafting-loot-and-trade.md#falling-columns)
- [Leaf decay](04-crafting-loot-and-trade.md#leaf-decay)
- [Tree growth rules](04-crafting-loot-and-trade.md#tree-growth-rules)
- [Flower spreading](04-crafting-loot-and-trade.md#flower-spreading)
- [Carrying](04-crafting-loot-and-trade.md#carrying)
- [Paired doors](04-crafting-loot-and-trade.md#paired-doors)
- [Dispenser behaviors](04-crafting-loot-and-trade.md#dispenser-behaviors)
- [Piston conversions](04-crafting-loot-and-trade.md#piston-conversions)
- [Item conversions in the world](04-crafting-loot-and-trade.md#item-conversions-in-the-world)
- [Explosion conversions](04-crafting-loot-and-trade.md#explosion-conversions)
- [Loot injections](04-crafting-loot-and-trade.md#loot-injections)
- [Loot removals](04-crafting-loot-and-trade.md#loot-removals)
- [Modern loot table names](04-crafting-loot-and-trade.md#modern-loot-table-names)
- [Mob drops](04-crafting-loot-and-trade.md#mob-drops)
- [Player loot](04-crafting-loot-and-trade.md#player-loot)
- [Soulbound items](04-crafting-loot-and-trade.md#soulbound-items)
- [Food variety](04-crafting-loot-and-trade.md#food-variety)
- [Villagers and trades](04-crafting-loot-and-trade.md#villagers-and-trades)

**Creatures and hazards**
- [Entity variants](05-creatures-and-hazards-1.md#entity-variants)
- [Changing an existing mob](05-creatures-and-hazards-1.md#changing-an-existing-mob)
- [Entity types](05-creatures-and-hazards-1.md#entity-types)
- [Mob ranks](05-creatures-and-hazards-1.md#mob-ranks)
- [Max health rewards](05-creatures-and-hazards-1.md#max-health-rewards)
- [Work orders](05-creatures-and-hazards-2.md#work-orders)
- [Exposures](05-creatures-and-hazards-2.md#exposures)

**The world**
- [World templates](06-the-world-1.md#world-templates)
- [Game rules](06-the-world-1.md#game-rules)
- [Biomes](06-the-world-1.md#biomes)
- [Dimensions](06-the-world-1.md#dimensions)
- [Galacticraft bodies](06-the-world-1.md#galacticraft-bodies)
- [Portals and gates](06-the-world-2.md#portals-and-gates)
- [Rubic worlds](06-the-world-2.md#rubic-worlds)
- [The deep world](06-the-world-2.md#the-deep-world)
- [Cave regions](06-the-world-2.md#cave-regions)

**Generating the world**
- [Worldgen entries](07-generating-the-world.md#worldgen-entries)
- [Shapes](07-generating-the-world.md#shapes)
- [Spreads](07-generating-the-world.md#spreads)
- [Structure maps](07-generating-the-world.md#structure-maps)
- [Respawning structures](07-generating-the-world.md#respawning-structures)
- [Procedural dungeons](07-generating-the-world.md#procedural-dungeons)
- [Village plots](07-generating-the-world.md#village-plots)
- [City layout maps](07-generating-the-world.md#city-layout-maps)
- [Continuous city](07-generating-the-world.md#continuous-city)
- [Retrogen](07-generating-the-world.md#retrogen)
- [Pregeneration](07-generating-the-world.md#pregeneration)

**Game modes**
- [World intro](08-game-modes.md#world-intro)
- [Teams](08-game-modes.md#teams)
- [Scoring](08-game-modes.md#scoring)
- [Raids](08-game-modes.md#raids)
- [Cards](08-game-modes.md#cards)
- [Dialogs](08-game-modes.md#dialogs)
- [Dice and decks](08-game-modes.md#dice-and-decks)
- [Board games](08-game-modes.md#board-games)

**Control**
- [Scripting](09-control-1.md#scripting)
- [The control layer](09-control-1.md#the-control-layer)
- [What each group does](09-control-2.md#what-each-group-does)

**Other mods**
- [Universal Tweaks](10-other-mods.md#universal-tweaks)
- [Mo' Villages](10-other-mods.md#mo-villages)
- [CoFH World](10-other-mods.md#cofh-world)
- [Lost Cities](10-other-mods.md#lost-cities)
- [Blast Plaster integration](10-other-mods.md#blast-plaster-integration)
- [Tinkers' Construct materials](10-other-mods.md#tinkers-construct-materials)
- [Mekanism infusion types](10-other-mods.md#mekanism-infusion-types)
- [Grave mods](10-other-mods.md#grave-mods)
- [Recipe viewer files](10-other-mods.md#recipe-viewer-files)

**Reference**
- [Value lists](11-reference.md#value-lists)
- [Keybind, HUD and client event keys](11-reference.md#keybind-hud-and-client-event-keys)
- [Recipe bridges](11-reference.md#recipe-bridges)
- [Folder list](11-reference.md#folder-list)
- [Commands](11-reference.md#commands)
- [Good to know](11-reference.md#good-to-know)
- [When something doesn't work](11-reference.md#when-something-doesnt-work)
- [Bonus: vanilla tweaks](11-reference.md#bonus-vanilla-tweaks)
- [Bonus: JEI plugin conflict fix](11-reference.md#bonus-jei-plugin-conflict-fix)
- [Bonus: fewer startup errors](11-reference.md#bonus-fewer-startup-errors)

---

[Contents](../../HOWTO.md#english) · [Next →](01-getting-started.md)
