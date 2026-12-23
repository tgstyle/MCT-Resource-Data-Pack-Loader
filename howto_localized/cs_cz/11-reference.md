[Obsah](../../HOWTO.md#čeština) · [← Předchozí](10-other-mods.md)

# Referenční přehled

## Seznamy hodnot

*reference*

### Přijímané názvy

*seznamy hodnot*

Toto jsou názvy, které parser přijímá všude, kde tabulky výše říkají „jeden z materiálů“ a podobně. Cokoli nerozpoznaného se zaloguje a nahradí výchozí hodnotou.

**Materiály bloků.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. Hra sama už materiály nemá; každý název dělá to, co ten materiál dělal v 1.12.2: určuje barvu na mapě, zda blok potřebuje nástroj, aby cokoli odhodil, jak s ním zacházejí písty, zda ho láva zapálí, zda ho tekutina odplaví a zda ho položený blok nahradí.

**Typy zvuků.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Barvy mapy.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Vrstvy vykreslování.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Když zůstane prázdné, blok si vybere vrstvu podle svého typu.

**Vzácnosti.** `common`, `uncommon`, `rare`, `epic`.

**Částice pochodní.** `none`, `flame`, `colored`. `colored` používá `particleColor`.

**Třídy nástrojů.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Sloty zbroje.** `head` nebo `helmet`, `chest` nebo `chestplate`, `legs` nebo `leggings`, `feet` nebo `boots`.

**Odstíny.** `biome`, `none` nebo šestimístná hexadecimální barva. Barvy kdekoli v definici jsou hexadecimální, s úvodním `#` nebo bez něj.

**Výběr předmětů.** Všude, kde seznam bere názvy předmětů (soubor zakázání nebo zámku, `inputs` souboru receptu, seznam popisku), `"@tab:<id>"` znamená každý předmět v kreativní záložce s tímto id, například `"@tab:building_blocks"` nebo `"@tab:minecraft:tools_and_utilities"`. Bez jmenného prostoru se bere `minecraft`. Neznámá záložka zaloguje jednu chybu, která jmenuje výběr a známé záložky, a nevybere nic.

**Chování** pro `behavesAs`. `till`, `path`, `bush`, `animals`.

**Typy rostlin** pro `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. Jen 1.20.1; 1.21.1 klíč přečte a ignoruje.

**Typy biomů**, slova, která zastupují tag biomu všude, kde tabulka říká „seznam typů biomů“, v `biomeTypes`, v `types` biomu, v `roles` šablony a v sekci `biomes`: `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. Vanilla slova se mapují na tagy `minecraft:is_*` a ostatní na konvenční tagy, `forge:is_*` na 1.20.1 a `c:is_*` na 1.21.1. Vypsaný tag, `minecraft:is_forest` nebo `#minecraft:is_forest`, se vezme tak, jak je. Na velikosti písmen nezáleží, takže `FOREST` z 1.12.2 se čte dál.

**Role** pro `roles` šablony světa. Libovolné slovo typu biomu výše: každé pojmenovává biom, který vyplní biomy nesoucí tento tag poté, co je blokování odstranilo, takže `"ocean": "mypack:ruby_ocean"` dá rubínový oceán všude, kde byl oceán zablokován.

**Struktury** pro `structures` šablony světa a pro vlastní seznamy skupiny `structures`: názvy z 1.12.2 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` a `endcities`, nebo libovolná sada struktur, kterou dodává hra či mód, například `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Název z 1.12.2 se čte jako sady, které zastupoval, takže `temples` jsou dohromady pyramidy, džunglové chrámy, iglú a bažinné chýše. Čtou se i názvy populate z 1.12.2, jako části světa této verze, které zastupují: `caves` jeskynní carvery (šumové jeskyně jsou `noiseCaves`), `ravines` kaňony, `dungeons` místnosti s monstry, `lavalakes` lávová jezera, `netherlava` otevřené lávové prameny Netheru, `fire` ohnivé plochy Netheru, `glowstone` jeho svítivý kámen, `ice` zamrzlou vrchní vrstvu a `animals` zvířata umístěná při tvorbě chunku. `waterlakes` se přijímá a nic nedělá, protože tato verze vodní jezera nemá.

**Typy tvorů** pro spawny a míry biomů. `creature`, `monster`, `ambient`, `water`. Spawn varianty entity bere také další seznamy této verze podle názvu, například `water_ambient` nebo `underground_water_creature`.

**Typy rud** pro `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` pro jakoukoli jinou rudu.

**Typy poškození** pro `immuneTo` varianty entity, v jakékoli velikosti písmen a s podtržítky či bez nich. Názvy z 1.12.2, každý pokrývá to, co tam: `inFire` (i ohniště), `onFire` (i ohnivá koule, kterou nikdo nevystřelil), `lava`, `hotFloor`, `inWall` (i hranice světa), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (i `/kill`), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` pro úder tvora, plivanec lamy, střelu shulkera nebo lebku witheru, `player` pro úder hráče, `explosion` pro výbuch, který nikdo nespustil, třeba postel, a `explosion.player` pro výbuch, který spustil tvor nebo hráč, creeper či zapálené TNT. Poškození této verze má také vlastní názvy: `fire` pro oba druhy hoření, `lightning`, `void`, `freeze`, `dryOut` a `sweetBerry`. Cokoli jiného se čte jako id typu poškození, `minecraft:sonic_boom` nebo vlastní id módu.

**Názvy zvuků** pro `sounds` varianty entity, `openSound` zamykatelné schránky a `sound` portálu: libovolná registrovaná zvuková událost, hry, módu nebo taková, kterou balíček přidá přes `sounds`. Název z 1.12.2 se čte jako název, který ten zvuk má nyní, takže `entity.endermen.scream` přehraje `entity.enderman.scream`, `block.cloth.step` přehraje `block.wool.step`, `entity.small_slime.squish` přehraje `entity.slime.squish_small` a `record.cat` přehraje `music_disc.cat`. Čtyři papouščí napodobeniny, které tato verze zrušila, endermana, ledního medvěda, vlka a zombie pigmana, nepřehrají nic.

### Položky seznamu biomů

*seznamy hodnot*

Každá položka `biomeNames`, `biomeWhitelist` a `flatBedrockBiomes` je prosté jméno, nebo jeden z těchto objektů.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Tvar                     | Odpovídá                                                                                 |
| ------------------------ | ---------------------------------------------------------------------------------------- |
| `"name"`                 | Přátelské jméno nebo celé jméno v registru                                               |
| `"#tag"`                 | Biomy v tagu biomu, například `#minecraft:is_ocean`, nebo ve slově typu biomu, `#ocean`  |
| `{"regex": "<pattern>"}` | Biomy, jejichž celé jméno v registru, například `minecraft:ocean`, odpovídá celému vzoru |
| `{"and": [<entries>]}`   | Biomy, na které sedí každá položka uvnitř                                                |
| `{"or": [<entries>]}`    | Biomy, na které sedí alespoň jedna položka uvnitř                                        |

## Klíče keybind, HUD a událostí klienta

*reference*

Klíče pěti souborů balíčku, které běží na klientu. Každá sekce má svá pravidla v [Soubory keybind](09-control-1.md#soubory-keybind), [Soubory jmen módů](09-control-1.md#soubory-jmen-módů), [Soubory HUD](09-control-1.md#soubory-hud), [Události klienta](09-control-1.md#události-klienta) a [Soubory pro prohlížeč receptů](10-other-mods.md#soubory-pro-prohlížeč-receptů).

### Klíče keybind

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Klíč       | Povinné | Hodnota             | Výchozí | Co dělá                                                                                                                                                                                                       |
| ---------- | ------- | ------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam řetězců      | žádný   | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny                                                                                                                                      |
| `key`      | ano     | název klávesy       | žádný   | Stisknutá klávesa, například `key.keyboard.g` nebo `key.mouse.left`                                                                                                                                           |
| `name`     | ano     | text                | žádný   | Popisek v nastavení ovládání; jazykový klíč se přeloží                                                                                                                                                        |
| `category` | ne      | text                | `RDPL`  | Skupina v nastavení ovládání                                                                                                                                                                                  |
| `runs`     | ne      | text                | žádný   | Spustí se pro hráče při stisku                                                                                                                                                                                |
| `cooldown` | ne      | celé číslo, ticky   | `0`     | Nejkratší čas mezi dvěma stisky                                                                                                                                                                               |
| `command`  | ne      | malé písmeno, název | žádný   | Příkaz balíčku se stejnou akcí; potřebuje funkci v `runs`. Objeví se po `/reload` nebo restartu                                                                                                               |
| `when`     | ne      | objekt              | žádný   | Podmínky, které klient umí testovat; dokud nejsou splněny, stisk nic neodešle. Klíč, který umí testovat jen server, způsobí ignorování celého souboru. Stejné klíče jako u [When](08-game-modes.md#kdy) karty |

Opětovné načtení použije změněnou klávesu nebo kategorii a zachová klávesu, kterou hráč přemapoval. Nová nebo přejmenovaná klávesová vazba vyžaduje restart. Odebraná nebo přejmenovaná vazba zůstane v obrazovce ovládání až do restartu hry, nedělá nic a log to jednou oznámí.

### Klíče jmen módů

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Klíč          | Povinné      | Hodnota        | Výchozí | Co dělá                                                                  |
| ------------- | ------------ | -------------- | ------- | ------------------------------------------------------------------------ |
| `requires`    | ne           | seznam řetězců | žádný   | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny |
| `mod`         | ano          | id módu        | žádný   | Načtený mod k přejmenování; mod, který není načten, se přeskočí          |
| `name`        | jeden z obou | text           | žádný   | Nové jméno v seznamu módů a v řádku popisku JEI a HWYLA                  |
| `description` | jeden z obou | text           | žádný   | Nový popis v seznamu módů                                                |

### Klíče HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Kde       | Klíč                                  | Hodnota                                                                                            | Výchozí              | Co dělá                                                                                                         |
| --------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------- |
| soubor    | `requires`                            | seznam řetězců                                                                                     | žádný                | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny                                        |
| soubor    | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Kde řádek na obrazovce stojí                                                                                    |
| soubor    | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Posun řádku od ukotvení, v pixelech                                                                             |
| soubor    | `show`                                | objekt                                                                                             | vždy                 | Kdy se řádek ukazuje                                                                                            |
| soubor    | `parts`                               | seznam                                                                                             | žádný                | Části, zleva doprava                                                                                            |
| zobrazení | `synced`                              | název synchronizované hodnoty                                                                      | žádný                | Hodnota, kterou testují klíče níže                                                                              |
| zobrazení | `is`, `isNot`                         | text, číslo nebo true/false                                                                        | žádný                | Rovná se, nebo nerovná se                                                                                       |
| zobrazení | `atLeast`, `atMost`, `above`, `below` | číslo                                                                                              | žádný                | Číselné meze; `above` a `below` jsou ostré                                                                      |
| zobrazení | `set`                                 | logická hodnota                                                                                    | `true`               | `false` ukáže jen při nenastavené hodnotě                                                                       |
| zobrazení | `data`                                | jedna kontrola, nebo seznam                                                                        | žádný                | Kontroly jako v synchronizovaných datech                                                                        |
| zobrazení | `stage`, `notStage`                   | název fáze, nebo seznam                                                                            | žádný                | Ukáže se s těmito fázemi, nebo bez nich                                                                         |
| zobrazení | `holds`                               | id předmětu, tag `#`, nebo `*`                                                                     | žádný                | Ukáže se, když ruka drží odpovídající předmět                                                                   |
| zobrazení | `screen`                              | `none`, `any`, nebo název třídy obrazovky                                                          | any                  | Která obrazovka smí být otevřená                                                                                |
| show      | `when`                                | objekt                                                                                             | žádný                | Klíče [When](08-game-modes.md#kdy) karty, které klient umí testovat; klíč jen pro server se zaloguje a ignoruje |
| část      | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | žádný                | Část, která se kreslí                                                                                           |
| část      | `script`, `scriptFile`                | JavaScript, nebo cesta pod `scripts/`                                                              | žádný                | Co spustí část `script`, viz [Skripty HUD](09-control-1.md#skripty-hud)                                         |
| část      | `text`                                | text s `{name}`                                                                                    | prázdné              | Text textové části                                                                                              |
| část      | `texture`                             | `namespace:path`                                                                                   | žádný                | Obrázek ikony, nebo obdélníku                                                                                   |
| část      | `item`                                | id předmětu                                                                                        | žádný                | Předmět položkové části                                                                                         |
| část      | `value`, `max`                        | číslo nebo `{name}`                                                                                | `0`, `100`           | Naplnění ukazatele vůči `max`                                                                                   |
| část      | `color`                               | hex barva                                                                                          | `#FFFFFF`            | Barva výplně ukazatele, obdélníku nebo čáry                                                                     |
| část      | `back`                                | hex barva                                                                                          | `#000000`            | Pozadí ukazatele                                                                                                |
| část      | `from`, `to`                          | hex barvy pro přechod                                                                              | `#FFFFFF`, `#000000` | Začátek a konec přechodu                                                                                        |
| část      | `to`                                  | `[x, y]` pro čáru                                                                                  | žádný                | Koncový bod čáry, vzhledem k části                                                                              |
| část      | `direction`                           | `vertical` nebo `horizontal`                                                                       | `vertical`           | Směr přechodu                                                                                                   |
| část      | `width`, `height`                     | celé pixely                                                                                        | podle typu           | Velikost části                                                                                                  |
| část      | `x`, `y`, `alpha`                     | celé pixely; 0 až 1                                                                                | `0`, `1`             | Posun a průhlednost                                                                                             |

Část čte tyto vestavěné názvy jako synchronizované hodnoty: `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (nesená váha), `weight_max`, `season` (text), `day` a `hunger`. Synchronizovaná hodnota stejného jména se nikdy neprosvítá a kontroly `synced` a `data` u `show` vestavěné hodnoty nevidí.

### Klíče události klienta

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| Klíč         | Povinné                | Hodnota                                                                                                                                                | Výchozí   | Co dělá                                                                  |
| ------------ | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | ------------------------------------------------------------------------ |
| `requires`   | ne                     | seznam řetězců                                                                                                                                         | žádný     | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny |
| `event`      | ano                    | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | žádný     | Druh události                                                            |
| `every`      | ne                     | celé číslo ticků, alespoň 1                                                                                                                            | `20`      | Jen pro `client_tick`                                                    |
| `filter`     | ne                     | `dimension`; u `tooltip` také `item`, u `block_highlight` `block` a `item`                                                                             | všechny   | Které události se počítají                                               |
| `when`       | ne                     | objekt                                                                                                                                                 | žádný     | Podmínky, které klient umí otestovat; ostatní odmítnou záznam            |
| `show`       | ne                     | seznam id souborů HUD                                                                                                                                  | žádný     | Prvky HUD k zobrazení                                                    |
| `hide`       | ne                     | seznam id souborů HUD                                                                                                                                  | žádný     | Prvky HUD ke skrytí                                                      |
| `sound`      | ne                     | id zvukové události                                                                                                                                    | žádný     | Zvuk k přehrání, v kategorii UI, bez pozice                              |
| `volume`     | ne                     | číslo                                                                                                                                                  | `1.0`     | Hlasitost zvuku                                                          |
| `pitch`      | ne                     | číslo                                                                                                                                                  | `1.0`     | Výška zvuku                                                              |
| `line`       | `debug_text` povinné   | text s `{name}`                                                                                                                                        | žádný     | Přidaný řádek F3                                                         |
| `side`       | ne                     | `left` nebo `right`                                                                                                                                    | `left`    | Sloupec F3 pro řádek                                                     |
| `color`      | ne                     | hex barva                                                                                                                                              | `#000000` | Barva krabice pro `block_highlight`                                      |
| `alpha`      | ne                     | 0 až 1                                                                                                                                                 | `0.4`     | Průhlednost krabice pro `block_highlight`                                |
| `script`     | ne                     | text                                                                                                                                                   | žádný     | Vložený JavaScript, ne s `scriptFile`                                    |
| `scriptFile` | ne                     | cesta pod `scripts/`, končící `.js`                                                                                                                    | žádný     | Soubor skriptu stejného jmenného prostoru                                |
| `key`        | `key_press` povinné    | id keybindu                                                                                                                                            | žádný     | Keybind, který záznam poslouchá                                          |
| `class`      | `client_event` povinné | celý název třídy události                                                                                                                              | žádný     | Třída události, která se poslouchá                                       |
| `bus`        | ne                     | `forge`                                                                                                                                                | `forge`   | Sběrnice třídy, jen pro `client_event`; přijímá se jen `forge`           |
| `subclasses` | ne                     | logická hodnota                                                                                                                                        | `false`   | Běží také pro třídy, které rozšiřují `class`                             |
| `priority`   | ne                     | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`     | Kde je posluchač na sběrnici, jen `client_event`                         |

Klíče `when` události klienta, které klient nedokáže přečíst, odmítnou záznam: `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` a klíče skóre a štěstí. Záznam s `when` obsahujícím `script` se také odmítne. `hud_draw` je část souboru HUD typu `script`, ne druh zde, a `screen_close` se při načtení odmítne. Skripty: [Události klienta](09-control-1.md#události-klienta).

### Klíče prohlížeče

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Klíč             | Povinné | Hodnota                                                            | Výchozí | Co dělá                                                                                                                                                                                                                                                                                |
| ---------------- | ------- | ------------------------------------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | ne      | seznam řetězců                                                     | žádný   | Módy, jmenné prostory nebo možnosti `config:`, které musejí být přítomny                                                                                                                                                                                                               |
| `info`           | ne      | seznam objektů s `items` a `text`                                  | žádný   | Stránka popisu v JEI pro uvedené předměty; `text` je klíč jazyka. `*` se v `items` nepřijímá                                                                                                                                                                                           |
| `hide_recipes`   | ne      | výběr receptů, navíc `types` jako id kategorií JEI a `anyCategory` | žádný   | Skryje crafting recepty, které výběr vybere, a každou kategorii v `types`. `anyCategory`: `true` použije `inputs` a `outputs` na recepty každé kategorie JEI, přičemž posuzuje jen předmětové stacky; `names`, `regex`, `namespaces` a `groups` i nadále vybírají jen crafting recepty |
| `anyCategory`    | ne      | `true` nebo `false`, uvnitř `hide_recipes`                         | `false` | Viz `hide_recipes`                                                                                                                                                                                                                                                                     |
| `add_items`      | ne      | seznam id předmětů, `{nbt}` povoleno                               | žádný   | Stacky přidané do seznamu předmětů JEI; stack lišící se jen vlastními daty potřebuje `subtypes`                                                                                                                                                                                        |
| `hide_items`     | ne      | seznam názvů bloků a předmětů, `#tag` nebo `*` povoleny            | žádný   | Předměty skryté v seznamu předmětů JEI; `*` jsou všechny předměty                                                                                                                                                                                                                      |
| `withPlacedForm` | ne      | `true` nebo `false`                                                | `false` | `true` skryje také pro každý předmět v `hide_items` předmět, jako který je položen                                                                                                                                                                                                     |
| `hide_fluids`    | ne      | seznam id tekutin                                                  | žádný   | Tekutiny skryté v seznamu ingrediencí JEI                                                                                                                                                                                                                                              |
| `subtypes`       | ne      | objekt, id předmětu k seznamu klíčů vlastních dat                  | žádný   | Klíče vlastních dat, podle kterých se stacky předmětu počítají jako různé položky                                                                                                                                                                                                      |
| `catalysts`      | ne      | seznam objektů s `category` a `items`                              | žádný   | Předměty ukázané jako katalyzátor kategorie JEI                                                                                                                                                                                                                                        |
| `groups`         | ne      | seznam objektů                                                     | žádný   | Nepodporováno v JEI: zapíše se do logu jednou a neukáže se                                                                                                                                                                                                                             |
| `drops`          | ne      | `true` nebo `false`                                                | `false` | `true` přidá každému předmětu, který dávají soubory `mob_drops` nebo `block_drops`, stránku s popisem v JEI s výpisem, kde padá. Hráč na dedikovaném serveru vidí stránky z vlastních balíčků klienta                                                                                  |
| `categories`     | ne      | seznam objektů kategorií                                           | žádný   | Přidá vlastní kategorie JEI, viz níže                                                                                                                                                                                                                                                  |

Vlastní kategorie:

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Kde      | Klíč        | Povinné | Hodnota               | Výchozí | Co dělá                                                                                                     |
| -------- | ----------- | ------- | --------------------- | ------- | ----------------------------------------------------------------------------------------------------------- |
| category | `id`        | ano     | text                  | žádný   | Pojmenuje kategorii, `resourcedatapackloader:viewer_<id>` v JEI; malá písmena, číslice, `/`, `.`, `_` a `-` |
| category | `title`     | ne      | klíč jazyka nebo text | id      | Název záložky                                                                                               |
| category | `icon`      | ne      | id předmětu           | žádný   | Obrázek záložky                                                                                             |
| category | `rows`      | ano     | seznam objektů řádků  | žádný   | Jeden recept na každý                                                                                       |
| category | `catalysts` | ne      | seznam id předmětů    | žádný   | Předměty zobrazené jako katalyzátor kategorie                                                               |
| row      | `inputs`    | ano     | 1 až 9 id předmětů    | žádný   | Co jde dovnitř                                                                                              |
| row      | `outputs`   | ano     | 1 až 9 id předmětů    | žádný   | Co vyjde ven                                                                                                |
| row      | `text`      | ne      | klíč jazyka nebo text | žádný   | Řádek zobrazený s receptem                                                                                  |

Kategorie bez `id` nebo použitelného řádku se přeskočí, stejně tak řádek bez `inputs` a `outputs` nebo s více než 9 položkami v jednom z nich; log řekne proč. JEI dostane také kategorii pro každý druh převodu ve světě, který balíček má, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` a `resourcedatapackloader:piston`, bez potřeby souboru prohlížeče. Převod s `when` nebo skriptem je označen jako Conditional.

## Seznam složek

*reference*

Každá složka s plnou cestou a odkazem na sekci, která ji popisuje, je v [Kam patří soubory](01-getting-started.md#kam-patří-soubory).

## Příkazy

*reference*

### Tvoje vlastní příkazy

*příkazy*

`/rdpl` běží na tvém vlastním počítači a nepotřebuje žádná oprávnění, protože vše, čeho se dotýká, je tvé. Znovunačtení znovu prohledá složku, kterou vlastníš, a obnoví tvé vlastní zdroje; nedosáhne na žádný server, takže kopie serveru se načte znovu pomocí `/rdplserver reload`. Ve hře pro jednoho hráče jsou oba jeden počítač, takže `/rdpl reload` také znovu použije tvá [přepsání vlastností](03-blocks-and-items-2.md#přepsání-vlastností) a znovu postaví tvé týmy.

| Příkaz                                                                                                     | Úroveň    | Co dělá                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdpl list`                                                                                               | žádná     | Každý načtený balíček, jeho priorita a co obsahuje. Kliknutím na balíček v něm vyhledáš soubor                                                                                                                                  |
| `/rdpl which <namespace:path>`                                                                             | žádná     | Který balíček poskytuje daný soubor a které balíčky zastiňuje                                                                                                                                                                   |
| `/rdpl reload`                                                                                             | žádná     | Znovu prohledat složku a znovu načíst vše, včetně vlastního znovunačtení zdrojů hry                                                                                                                                             |
| `/rdpl reload <group>`                                                                                     | žádná     | Znovu načíst jen jeden druh: `textures`, `models`, `languages`, `sounds` nebo `shaders`                                                                                                                                         |
| `/rdpl unused`                                                                                             | žádná     | Soubory ve tvých balíčcích, které si zatím nikdo nevyžádal, obvykle překlep v cestě                                                                                                                                             |
| `/rdpl config unused`                                                                                      | žádná     | Soubory voleb v `rdploader/config`, které už žádný nainstalovaný balíček nedefinuje                                                                                                                                             |
| `/rdpl config prune`                                                                                       | žádná     | Tyto soubory smazat                                                                                                                                                                                                             |
| `/rdpl pixelmap <namespace:path>`                                                                          | žádná     | Co z [pixelové mapy](03-blocks-and-items-1.md#textury-zapsané-jako-pixelové-mapy) vzešlo, znak po znaku                                                                                                                         |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | žádná     | Každý biom, který se může generovat, a jeho id; `all` zahrnuje i ty, které nic nemůže vygenerovat                                                                                                                               |
| `/rdpl biome here`                                                                                         | žádná     | Biom, ve kterém stojíš: jeho název, id a číslo                                                                                                                                                                                  |
| `/rdpl biome find <name>`                                                                                  | serverová | Propojeno. Předá se slovo od slova do `/rdplserver`, které rozhoduje, viz tabulka níže                                                                                                                                          |
| `/rdpl dumpregistry`                                                                                       | serverová | Propojeno. Zapíše id každého bloku a předmětu se stavy bloků a výchozími komponentami do `rdpl-registry.txt` ve složce serveru                                                                                                  |
| `/rdpl team`                                                                                               | žádná     | Strany, které balíček postavil, každá vlastní barvou, na které z nich jsi a kdo každou vede                                                                                                                                     |
| `/rdpl team join [name]`                                                                                   | žádná     | Připojit se ke straně. Nabízejí se jen strany, které balíček nechává otevřené; stranu složenou z mobů nelze vstoupit. Když jméno vynecháš, zařadí tě na stranu s nejméně hráči mezi těmi, které přijímají hráče podle `balance` |
| `/rdpl team leave`                                                                                         | žádná     | Opustit stranu, na které jsi                                                                                                                                                                                                    |
| `/rdpl team vote <player>`                                                                                 | žádná     | Hlasovat, kdo povede tvou stranu, kde balíček volí vedoucího hlasováním. Při shodě hlasů nevede nikdo                                                                                                                           |
| `/rdpl team claim`                                                                                         | žádná     | Převzít vedení své strany, kde to balíček dovoluje a nikdo na straně vedení nemá                                                                                                                                                |
| `/rdpl team members [side]`                                                                                | serverová | Propojeno. Hráči na každé straně, nebo na jediné pojmenované                                                                                                                                                                    |
| `/rdpl round end`                                                                                          | serverová | Propojeno. Ukončí běžící kolo běžným ukončením a spustí `round_end`. Pro operátora                                                                                                                                              |
| `/rdpl round scores`                                                                                       | serverová | Propojeno. Skóre každé strany v tomto kole                                                                                                                                                                                      |
| `/rdpl intro [player] [now]`                                                                               | serverová | Propojeno. Přehraje úvod při dalším připojení, nebo s `now` hned. Jiný hráč potřebuje operátora                                                                                                                                 |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | serverová | Propojeno. Předá se slovo od slova do `/rdplserver`, které rozhoduje, viz tabulka níže                                                                                                                                          |

**Které serverové podpříkazy jsou propojené a proč ostatní ne.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` a `game` mohou znamenat jedině serverové, protože jen server zná svět, jeho hráče a jeho kola, takže je `/rdpl` předá dál. Ve hře pro jednoho hráče doplňování tabulátorem po kterémkoli z nich nabídne to, co by nabídlo `/rdplserver`; na serveru nabízí `goto` názvy vanilla struktur. Ostatní, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` a `biome`, si ponechají vlastní význam týkající se tvých balíčků a tvého klienta. O propojeném příkazu rozhoduje vlastní kontrola oprávnění serveru, takže klient ji nemůže obejít ani dostat vymyšlenou odpověď.

**Každodenní úpravy:** F3+T znovu načte textury, modely a jazykové soubory a `/reload` data serveru. `/rdpl reload` použij, když soubor *přidáš* nebo *smažeš*, protože to mění, co složka obsahuje.

### Příkazy serveru

*příkazy*

Na dedikovaném serveru dělá `/rdplserver` totéž pro vlastní kopii složky na serveru. Sloupec Úroveň je úroveň oprávnění, kterou odesílatel potřebuje: `3` je operátor, `2` připouští i příkazové bloky, `0` je kterýkoli hráč a `4` je nad operátorem a nedosáhne na nikoho.

#### Balíčky a soubory

*příkazy serveru*

| Příkaz                                  | Úroveň | Co dělá                                                                                                                                     |
| --------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3      | Znovu prohledat složku serveru a znovu načíst vše, pak znovu postavit týmy a cíle                                                           |
| `/rdplserver list`                      | 3      | Každý balíček, který server načetl, jeho priorita a co obsahuje                                                                             |
| `/rdplserver which <namespace:path>`    | 3      | Který balíček poskytuje daný soubor a které balíčky zastiňuje                                                                               |
| `/rdplserver unused`                    | 3      | Soubory v balíčcích serveru, které si zatím nikdo nevyžádal                                                                                 |
| `/rdplserver config unused`             | 3      | Soubory voleb v `rdploader/config`, které už žádný nainstalovaný balíček nedefinuje                                                         |
| `/rdplserver config prune`              | 3      | Tyto soubory smazat                                                                                                                         |
| `/rdplserver dumpregistry`              | 3      | Zapíše id každého bloku a předmětu se stavy bloků a výchozími komponentami do `rdpl-registry.txt` ve složce serveru a odpoví cestou a počty |
| `/rdplserver pixelmap <namespace:path>` | 3      | Co z pixelové mapy vzešlo                                                                                                                   |

`/rdplserver reload` teď znovu načítá také zámky spawnu a zámky receptů.

#### Svět a generování

*příkazy serveru*

| Příkaz                                    | Úroveň | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3      | Průběžné součty generování rud, které bylo zablokováno, podle módu a typu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver generators`                  | 3      | Průběžné součty generátorů světa, které byly zablokovány, podle módu a typu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver biome list [all]`            | 3      | Každý biom, který se může na serveru generovat, s jeho číslem, id a názvem; `all` zahrnuje i ty, které nic nemůže vygenerovat                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome`                       | 3      | Biom, ve kterém stojíš, a co s ním balíček dělá: jeho id, číslo a název, zda je `blockBiomes` `true` a která šablona světa je aktivní, a povrch, blok pod ním a kámen na y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome here [player]`         | 3      | Biom, ve kterém stojíš ty, nebo uvedený hráč: jeho název, id a číslo. Konzole hráče pojmenuje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver biome find <name>`           | 3      | Nejbližší místo do 6400 bloků, kde se generuje biom odpovídající tomuto id nebo zobrazenému názvu: jeho souřadnice a vzdálenost od místa, kde se příkaz spustil. Řekne to, když žádné není tak blízko, nebo když název neodpovídá žádnému biomu. Předává se do něj `/rdpl biome find`                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver dimensions`                  | 3      | Každá dimenze, včetně těch, které přidaly balíčky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver vein <entry> [radius]`       | 3      | Kde má položka worldgenu tvaru `vein` podle seedu své žíly do vzdálenosti tolika chunků (1 až 64, výchozí 8) od místa spuštění, od nejbližší, ať tyto chunky už existují, nebo ne. `/rdpl vein` na něj přesměrovává                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3      | Bez `grow` vypíše rostoucí strom na tom základu nebo sazenici, nebo na libovolném bloku, který ten strom postavil: jeho pravidlo nebo sazenici, vybraný tvar s jeho otočením a zrcadlením, dosavadní krok z celkového počtu, výšku a šířku konečného tvaru, fázi, režim, postup k dalšímu kroku, věk, poslední důvod, proč nerostl, kolik bloků vlastní a ztratil, a kolik kmenů leží volně mimo kmen (0, když je strom pevný). Pokácený strom řekne, kolik listí ještě musí uvolnit. Když tam žádný není, řekne `no tree at x y z`. `grow n` (výchozí 1, nejvíc 64) provede n kroků naráz, nejdřív fáze sazenice, bez testu šance, světla nebo podmínek; místo se pořád kontroluje. U sazenice odpovídající se `trees` a bez stromu první `grow` strom spustí |

#### Příkazy bran

*příkazy serveru*

| Příkaz                                    | Úroveň | Co dělá                                                  |
| ----------------------------------------- | ------ | -------------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3      | Každá brána, její dimenze, její rozsah a zda je otevřená |
| `/rdplserver gate check <player>`         | 3      | Kterými branami hráč prošel                              |
| `/rdplserver gate grant <player> <gate>`  | 3      | Otevře bránu hráči                                       |
| `/rdplserver gate revoke <player> <gate>` | 3      | Znovu ji zavře                                           |

#### Příkazy synchronizovaných dat

*příkazy serveru*

`<target>` je `world`, nebo hráč: jméno, nebo selektor, který vybere jednoho hráče. `<name>` je jméno hodnoty. Každý příkaz odpoví v chatu a nastavení, které pravidla odmítnou, to řekne tam i v logu.

| Příkaz                                                | Úroveň | Co dělá                                                                                                                                                                       |
| ----------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2      | Nastaví deklarovanou hodnotu, typu, s jakým byla deklarována. Text může obsahovat mezery                                                                                      |
| `/rdplserver data set <target> <name> <type> <value>` | 2      | Nastaví hodnotu s uvedeným typem: `text`, `number` nebo `bool`. Jméno bez souboru typ potřebuje a jméno se souborem potřebuje svůj typ. Bool je `true`, `false`, `1` nebo `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2      | Přičte číslo k číselné hodnotě, počítáno od její výchozí hodnoty nebo 0. Hodnota, která není číslo, se odmítne                                                                |
| `/rdplserver data remove <target> <name>`             | 2      | Odstraní hodnotu, takže znovu ukáže výchozí, nebo nic                                                                                                                         |
| `/rdplserver data get <target> <name>`                | 2      | Řekne, co čtení dá: pro hráče jeho vlastní hodnotu, pak hodnotu světa, pak výchozí; pro svět jeho hodnotu, pak výchozí                                                        |
| `/rdplserver data list [target]`                      | 2      | Vypíše hodnoty nastavené pro cíl, bez něj pro svět. Výchozí hodnoty se nevypisují                                                                                             |
| `/rdplserver data team <team> set <name> <value>`     | 2      | Nastaví deklarovanou hodnotu pro tým, typu, s jakým byla deklarována. Tým, který neexistuje, se odmítne                                                                       |

#### Příkazy průchodů

*příkazy serveru*

| Příkaz                                                        | Úroveň | Co dělá                                                                                                           |
| ------------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2      | Zastávky v seznamu hráče                                                                                          |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2      | Přidá do seznamu hráče průchod na dané pozici. Bez dimenze se vezme dimenze odesílatele                           |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2      | Odebere jednu zastávku ze seznamu hráče                                                                           |
| `/rdplserver portway forget <player> all`                     | 2      | Vyprázdní seznam hráče                                                                                            |
| `/rdplserver portway forget <player> network <name>`          | 2      | Odebere zastávky jedné sítě                                                                                       |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2      | Pošle hráče k průchodu na dané pozici, s přenášením, zvuky, částicemi a kartou příchodu, bez brány, ceny a čekání |
| `/rdplserver portway cooldown <player> <seconds>`             | 2      | Nastaví, jak dlouho musí hráč čekat na další cestu. `0` ho smaže                                                  |

#### Příkazy předgenerování

*příkazy serveru*

| Příkaz                        | Úroveň | Co dělá                                                                                                                                 |
| ----------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>` | 3      | Vytvořit každý chunk v tolika chuncích od místa, kde se příkaz spustil. Viz [Předgenerování](07-generating-the-world.md#předgenerování) |
| `/rdplserver pregen status`   | 3      | Jak daleko běh pokročil                                                                                                                 |
| `/rdplserver pregen stop`     | 3      | Ukončit ho                                                                                                                              |

#### Hráči, týmy a kola

*příkazy serveru*

| Příkaz                                                                                   | Úroveň | Co dělá                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------------------------------------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0      | Nechat úvod do světa přehrát znovu při tvém příštím připojení, nebo s `now` přehrát hned, stejně jako volání skriptu `rdpl.playIntro()`. Bez hráče jde o tebe a smí ho spustit kterýkoli hráč. Pojmenovat jiného hráče vyžaduje úroveň 3. `now` nedělá nic hráči na vanilla klientu, hráči, který už úvod čte, nebo hráči bez stránky pro něj. Odmítne se, když žádný balíček úvod nemá |
| `/rdplserver sneak [on\|off]`                                                            | 0      | Zapne nebo vypne přikrčovací růst pro sebe tam, kde má prostředí `growth.sneak.toggle` (samotné slovo nic nepřepne); jinde jen oznámí, že účinek je vypnutý. Může ho spustit kterýkoli hráč                                                                                                                                                                                             |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0      | Strany, které balíček postavil, a cesty na ně a z nich, nabízené jen tehdy, když balíček strany staví, viz [Týmy](08-game-modes.md#týmy)                                                                                                                                                                                                                                                |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0      | Spustit kolo, které balíček drží v lobby, resetovat probíhající kolo nebo svolat hlasování o něm a hlasovat v něm, jak bodování balíčku dovoluje, a kolo spouští jen hráč; hráčům se nabízí jen tehdy, když balíček vede skóre, viz [Bodování](08-game-modes.md#bodování)                                                                                                               |
| `/rdplserver card <rule> [players]`                                                      | 2      | Ukáže [pravidlo karty](08-game-modes.md#karty) uvedeným hráčům, nebo tobě, podle id nebo názvu souboru. `when`, `repeat` a `cooldown` se přeskočí                                                                                                                                                                                                                                       |
| `/rdplserver card <rule> [players] key=value...`                                         | 2      | Jako příkaz výše, a každé `key=value` nahradí `{key}` v titulku a řádcích karty. Slova za dvojicí bez `=` patří k její hodnotě                                                                                                                                                                                                                                                          |
| `/rdplserver talk <number>`                                                              | 0      | Vybere odpověď podle čísla v otevřeném dialogu. Spouštějí ho klikací odpovědi vanilla klienta. [Dialogy](08-game-modes.md#dialogy)                                                                                                                                                                                                                                                      |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2      | Otevře dialog uvedeným hráčům s uvedenou entitou jako mluvčím, podle id dialogu nebo názvu souboru. Mluvčí musí být ve stejném světě a nejvýše 8 bloků daleko. [Dialogy](08-game-modes.md#dialogy)                                                                                                                                                                                      |
| `/rdplserver raid <raid> [hráč nebo x y z]`                                              | 3      | Spustí [nájezd](08-game-modes.md#nájezdy) daného názvu na hráči, na pozici nebo, bez obojího, na vás, bez vesnice. Odmítne se, dokud v dosahu `reach` probíhá jiný nájezd                                                                                                                                                                                                               |
| `/rdplserver raid <raid> base [hráč]`                                                    | 3      | Spustí [nájezd](08-game-modes.md#nájezdy) daného názvu na základně hráče nebo, bez hráče, na vaší vlastní, jak popisují [Nájezdy na základny a hráče](08-game-modes.md#nájezdy-na-základny-a-hráče). Odmítne se, když žádná základna nevyhovuje nebo na základně toho hráče už probíhá nájezd                                                                                           |
| `/rdplserver raid <raid> player <hráč>`                                                  | 3      | Spustí [nájezd](08-game-modes.md#nájezdy) daného názvu na tomto hráči, ať stojí kdekoli. Odmítne se, když na tomto hráči už probíhá nájezd                                                                                                                                                                                                                                              |
| `/rdplserver season <dimension> [name]`                                                  | 2      | Ukáže aktuální [roční období](06-the-world.md#roční-období) dimenze s jeho dnem a místem v roce. S názvem přesune hodiny dimenze na první den tohoto období: dimenze na `ownDay` mění jen svůj počet dnů, dimenze na `worldTime` posune počet dnů světa a s ním každou dimenzi na těchto hodinách, a dimenze na `totalTime` odmítne, protože tyto hodiny nejdou posunout                |
| `/rdplserver team members [side]`                                                        | 0      | Hráči na každé straně, nebo na jediné pojmenované, v barvě strany. Strana bez nikoho to řekne                                                                                                                                                                                                                                                                                           |
| `/rdplserver round scores`                                                               | 0      | Skóre každé strany v tomto kole, jeden řádek na stranu v její barvě, vypisující každý cíl skóre kola                                                                                                                                                                                                                                                                                    |
| `/rdplserver locks [player]`                                                             | 3      | Vypíše, které skupiny [zámků předmětů](04-crafting-loot-and-trade.md#zámky-předmětů) jsou pro hráče otevřené a kolik receptů jim brání [zámky receptů](04-crafting-loot-and-trade.md#zámky-receptů) (prvních deset podle jména). Když nejsou definované žádné zámky, řekne to                                                                                                           |
| `/rdplserver weight [player]`                                                            | 3      | Vypíše hráčovu nesenou váhu, limit, stupeň a rychlost pohybu, nebo řekne, že váhy předmětů jsou vypnuté                                                                                                                                                                                                                                                                                 |
| `/rdplserver weight held`                                                                | 3      | Vypíše váhu předmětu v hlavní ruce: jednoho kusu, celého stacku a samotného předmětu, pokud je to kontejner, který počítá svůj obsah                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata list world`                                                      | 3      | Vypíše klíče [skriptovacích dat](09-control-1.md#skriptování) světa. Když jsou prázdná, řekne to                                                                                                                                                                                                                                                                                        |
| `/rdplserver scriptdata list player <player>`                                            | 3      | Vypíše klíče skriptovacích dat toho online hráče                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver scriptdata list team <team>`                                                | 3      | Vypíše klíče skriptovacích dat toho týmu. Tým musí být takový, který balíček definuje                                                                                                                                                                                                                                                                                                   |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3      | Vypíše hodnotu jednoho klíče: text, číslo, nebo true či false. Odmítne se, když klíč není nastaven                                                                                                                                                                                                                                                                                      |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3      | Odstraní jeden klíč. Odmítne se, když klíč není nastaven                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3      | Odstraní každý klíč toho rozsahu                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver diet <player> [get]`                                                        | 3      | Vypíše, kolik různých jídel má hráč v paměti stravy a kolik jídel kdy snědl. Odmítnuto, když žádný balíček nedefinuje [dietu](04-crafting-loot-and-trade.md#pestrost-jídla)                                                                                                                                                                                                             |
| `/rdplserver diet <player> reset`                                                        | 3      | Vrátí snědená jídla hráče do výchozího stavu a potom vypíše nové počty                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver hearts <player> [get]`                                                      | 3      | Vypíše aktuální srdce hráče a jeho maximální zdraví                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver hearts <player> reset`                                                      | 3      | Vrátí počítadla srdcí hráče na počáteční srdce stejně jako reset kola: počítadla ztrát zůstanou, ostatní se vynulují. Potom vypíše nová srdce                                                                                                                                                                                                                                           |
| `/rdplserver exposure <player> [get]`                                                    | 3      | Vypíše každou [expozici](05-creatures-and-hazards.md#expozice) s aktuální úrovní hráče a jeho nejvyšší úrovní. Odmítnuto, když žádný balíček nedefinuje expozici                                                                                                                                                                                                                        |
| `/rdplserver exposure <player> reset`                                                    | 3      | Vynuluje každou úroveň expozice a časovač poškození hráče. Hráč, který ještě stojí ve zdroji, dostane úroveň zpět při dalším skenu                                                                                                                                                                                                                                                      |
| `/rdplserver schedule list`                                                              | 3      | Vypíše každý [plán](05-creatures-and-hazards.md#časovače) s jeho id, funkcí, kterou spouští, a kdy poběží příště: za kolik ticků, poté denně u plánu `at`, nebo už nikdy u jednorázového plánu, který proběhl. Id je `id` souboru, nebo název souboru, když žádné nemá                                                                                                                  |
| `/rdplserver schedule run <id>`                                                          | 3      | Spustí funkci toho plánu hned jako server, bez ohledu na jeho podmínky, a jeho časovač nechá, jak byl                                                                                                                                                                                                                                                                                   |
| `/rdplserver portal list <player>`                                                       | 2      | Portál, který si hráč pamatuje pro každou dimenzi, a portály každé načtené dimenze, které hráč zapálil                                                                                                                                                                                                                                                                                  |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2      | Dá hráči zapomenout zapamatovaný portál té dimenze, nebo každé dimenze bez argumentu či s `all`, takže další přechod najde nebo postaví nový od nuly. Hráč musí být online                                                                                                                                                                                                              |
| `/rdplserver portway global list`                                                        | 2      | Zastávky, které zná každý hráč, tedy průchody s nastaveným `global`                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2      | Odstraní jednu zastávku ze sdíleného globálního seznamu; místo pozice fungují `all` a `network <name>`                                                                                                                                                                                                                                                                                  |
| `/rdplserver portway team <name> list`                                                   | 2      | Zastávky, které tým sdílí                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver environment [<dimension> <name>]`                                           | 2      | Přepne dimenzi na jedno z jejích [prostředí](06-the-world.md#prostředí), nebo jí pomocí `default` vrátí vlastní podobu. Samotný vypíše každou dimenzi s prostředími a to, které právě používá                                                                                                                                                                                           |
| `/rdplserver reset`                                                                      | 3      | Vrátí mapu do stavu, v jakém ji nechává konec kola: všichni jsou zadrženi, entity smeteny, skóre vymazáno, spuštěno `resetRuns`, hráči přesunuti na `resetSendsTo` a propuštěni a otevře se kolo s úvodním počtem, jak popisují nastavení resetu v části [Předgenerování](07-generating-the-world.md#předgenerování). Z `/rdpl` se nepředává                                            |
| `/rdplserver ownership sweep [dimension]`                                                | 3      | Načte každý uložený chunk, jeden za tik, aby se uvolnění nebo odstranění bloků zaniklých stran dostalo i do chunků, kam nikdo nechodí. Bez dimenze projde všechny dimenze, pak přepočítá, kolik bloků drží každý vlastník, a zapomene zaniklé vlastníky, kteří žádné nedrží; s dimenzí projde jen tu jednu a nic nepřepočítává. Restart naváže tam, kde skončil                         |
| `/rdplserver ownership status`                                                           | 3      | Jak daleko se průchod dostal                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver ownership cancel`                                                           | 3      | Zastaví průchod                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claim`                                                                      | 0      | Zabere chunk, ve kterém stojíš, pro tvou stranu, nebo pro tebe, podle `claimWho`. Potřebuje `command` v `methods`; úroveň je `commandLevel`                                                                                                                                                                                                                                             |
| `/rdplserver claim <radius>`                                                             | 0      | Zabere každý volný chunk ve čtverci o tolik chunků kolem tebe, nejvýš do `commandRadius`. Obsazené chunky se přeskočí a počítají se v odpovědi; celý příkaz se odmítne, pokud by čtverec přesáhl limit                                                                                                                                                                                  |
| `/rdplserver claim for <team or player>`                                                 | 2      | Zabere chunk, ve kterém stojíš, pro jinou stranu nebo hráče, bez limitu, `mustTouch`, `minDistance` a `spawnRadius`. Potřebuje `opLevel` i úroveň příkazu                                                                                                                                                                                                                               |
| `/rdplserver unclaim`                                                                    | 0      | Uvolní chunk, ve kterém stojíš, pokud je tvůj. Operátoři tímto způsobem smějí uvolnit chunk jiného vlastníka                                                                                                                                                                                                                                                                            |
| `/rdplserver unclaim <radius>`                                                           | 0      | Uvolní tvé chunky ve čtverci o tolik chunků kolem tebe                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver unclaim all`                                                                | 0      | Uvolní každý chunk, který drží tvoje strana, nebo ty                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claims`                                                                     | 0      | Vypíše tvé zábory podle dimenze a chunku, seskupené do řad, s počtem a limitem                                                                                                                                                                                                                                                                                                          |
| `/rdplserver claims <team or player>`                                                    | 2      | Vypíše zábory jiného vlastníka. Potřebuje `opLevel`                                                                                                                                                                                                                                                                                                                                     |

#### Cestování na místa

*příkazy serveru*

| Příkaz                              | Úroveň               | Co dělá                                                                                                                                                                                                                                                                                                              |
| ----------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver locate <name>`         | 3                    | Nejbližší struktura, kterou balíček umístil pod tímto názvem `locateAs`                                                                                                                                                                                                                                              |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Odnese tě k nejbližší, kde ještě nikdo nebyl, a hledá, aniž by cestou generoval terén. Místo, které balíček zaregistroval pomocí `locateAs`, je nejbližší umístěné, navštívené či ne. `temple` znamená každý rozptýlený prvek: pouštní a džunglové chrámy, chýše čarodějnic a iglú. Odmítne se, dokud se tvoří terén |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Odnese tě dál k nejbližší, ke které tě tato relace ještě nepřenesla, ať už byla dříve navštívena, nebo ne. Ta do osmi chunků od tebe se přeskočí; u místa balíčku je to nejbližší dál než 128 bloků                                                                                                                  |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Odnese tě k té před ní, zpět přes místa, kam tě tato relace poslala                                                                                                                                                                                                                                                  |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Odnese tě na nejbližší místo v tom biomu, pojmenovaném jeho id, například `minecraft:river`, a přistaneš na jeho povrchu; `next` a `back` fungují jako u struktury. Funkce nebo příkazový blok smí spustit jakékoli `goto` na úrovni 2                                                                               |

#### Hry

*příkazy serveru*

| Příkaz                                                     | Úroveň      | Co dělá                                                                                                                                                       |
| ---------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0           | Hodit mincí. Líc se počítá jako 1, rub jako 0                                                                                                                 |
| `/rdplserver game die <sides>`                             | 0           | Hodit jednou kostkou o 2 až 1000 stranách                                                                                                                     |
| `/rdplserver game die <name>`                              | 0           | Hodit [kostkou balíčku](08-game-modes.md#kostky-a-balíčky-karet) podle jejích vah                                                                             |
| `/rdplserver game dice <roll>`                             | 0           | Hodit nejvýš 100 kostkami a sečíst je, například `2d6`, `d20` nebo `3d8-2`. Zobrazí se každá kostka                                                           |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0           | Hodit dvakrát a ponechat vyšší, nebo nižší, součet. Hod je `1d20`, když se vynechá                                                                            |
| `/rdplserver game pick player`                             | 0           | Vybrat náhodně jednoho online hráče                                                                                                                           |
| `/rdplserver game pick team [team]`                        | 0           | Vybrat náhodně jeden tým z tabule, nebo jednoho online člena uvedeného týmu                                                                                   |
| `/rdplserver game deck draw <name>`                        | 0           | Vytáhnout kartu z toho, co zbylo z balíčku karet definovaného balíčkem                                                                                        |
| `/rdplserver game deck left <name>`                        | 0           | Kolik karet v balíčku zbývá                                                                                                                                   |
| `/rdplserver game deck shuffle <name>`                     | 2           | Vrátit všechny karty zpět                                                                                                                                     |
| `/rdplserver game teamroll [roll]`                         | 0           | Každý na straně odesílatele hází a vyhrává nejvyšší hod, remíza se rozlosuje. Bez týmů hází odesílatel sám                                                    |
| `/rdplserver game tiebreak [objective]`                    | 2           | Rozlosovat jednu ze stran, které jsou nahoře u cíle vyrovnané: uvedený cíl, jinak první bodovací cíl s `tiebreak`, jinak první                                |
| `/rdplserver game board list`                              | 0           | Každá deska ve světě, s její hrou, pozicí a stavem                                                                                                            |
| `/rdplserver game board start <game> <board> [x y z]`      | 2           | Postavit desku tam, kde odesílatel stojí, nebo na zadané pozici, a rozmístit její figury                                                                      |
| `/rdplserver game board end <board>`                       | 2           | Odstranit desku a její figury                                                                                                                                 |
| `/rdplserver game board show <board>`                      | 0           | Pozice jako písmena, řada po řadě, s tím, kdo drží kterou stranu, jejím časem a tím, kdo je na tahu                                                           |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0           | Přesunout figuru podle názvů polí, například `e2 e4`, s figurou, v kterou se promění povýšení                                                                 |
| `/rdplserver game board resign <board>`                    | 0           | Vzdát hru                                                                                                                                                     |
| `/rdplserver game board draw <board>`                      | 0           | Nabídnout remízu, nebo přijmout nabídku druhé strany                                                                                                          |
| `/rdplserver game board takeback <board>`                  | 0           | Požádat o vrácení posledního tahu, nebo souhlasit se žádostí druhé strany                                                                                     |
| `/rdplserver game board ai <board> <side> <level>`         | 2           | Nechat počítač hrát za stranu na úrovni 1 až 4, nebo 0 pro vrácení zpět                                                                                       |
| `/rdplserver game <roll> store <objective>`                | úroveň hodu | Zapíše číslo hodu do vlastního skóre odesílatele na tom cíli                                                                                                  |
| `/rdplserver game <roll> audience <who>`                   | úroveň hodu | Přepíše výchozí publikum balíčku pro ten hod, jak je popsáno pod tabulkou                                                                                     |
| `/rdplserver game last [count]`                            | 0           | Poslední hody, nejnovější první: 10, nebo zadaný počet do 50                                                                                                  |
| `/rdplserver ender <player> list`                          | 3           | Vypíše sloty [ender úložiště](03-blocks-and-items-1.md#kontejnery) hráče, ať je online, nebo ne                                                               |
| `/rdplserver ender <player> give`                          | 3           | Přesune stack předmětu v hlavní ruce do ender úložiště hráče, nejdřív ho sloučí s odpovídajícími stacky, a když není místo, řekne to                          |
| `/rdplserver ender <player> take <slot>`                   | 3           | Přesune stack v tom slotu (počítáno od 1) do tvého inventáře; co se nevejde, zůstane ve slotu                                                                 |
| `/rdplserver ender <player> clear [slot]`                  | 3           | Vyprázdní ten slot, nebo celé úložiště bez slotu                                                                                                              |
| `/rdplserver game pass`                                    | 0           | Předčasně ukončit tah strany odesílatele tam, kde se soubor bodování střídá po tazích. Z příkazového bloku nebo konzole ukončí tah toho, kdo je právě na tahu |

Každý hod může končit na `store <objective>`, které zapíše jeho číslo do vlastního skóre odesílatele v daném cíli, a na `audience <who>`, které přepíše výchozí hodnotu balíčku: `self`, `team` (strana odesílatele, nebo jen odesílatel, pokud nejsou týmy), `all`, `radius <blocks>` (hráči ve stejném světě v dané vzdálenosti) nebo `silent`, které jen ukládá. `/rdpl game` se sem předává.

### Kdo smí používat goto

*příkazy*

**Otevření `goto`.** Každá část `/rdplserver` vyžaduje operátora, úroveň 3, kromě `intro`, `team` a `round`, které smí spustit kterýkoli hráč, jako je má 1.12.2, a `game`, jehož části mají [vlastní úrovně](#kdo-smí-používat-game). Tři podoby `goto` jsou jediná věc, o které rozhoduje balíček: každá nese vlastní úroveň oprávnění, kterou smí balíček snížit, odděleně od ostatních dvou i od zbytku příkazu. Balíček, který chce, aby byl `reset` dostupný hráčům, ho dá na příkazový blok nebo do funkce, která běží na úrovni 3.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` patří do stejné skupiny a určuje, kdo smí spustit vanilla `/locate`. Výchozí `2` je původní hodnota vanilly, takže se nic nemění, dokud ji pack nenastaví. `0` dovolí příkaz každému hráči, `3` jej nechá operátorům a `4` jej omezí na operátory úrovně 4.

| Nastavení         | Co řídí                                         |
| ----------------- | ----------------------------------------------- |
| `locateLevel`     | Vanilla `/locate`                               |
| `gotoLevel`       | `goto <structure>`                              |
| `gotoNextLevel`   | `goto <structure> next`                         |
| `gotoBackLevel`   | `goto <structure> back`                         |
| `gotoPlaceLevels` | Jedno pojmenované místo, ve všech třech tvarech |

Hodnota je úroveň oprávnění, kterou odesílatel potřebuje. Výchozí je `3` (operátor). `2` připouští i příkazové bloky, takže balíček může skok umístit na tlačítko nebo tlakovou desku, aniž by odkryl zbytek `/rdplserver`. `0` ho otevře každému hráči. Tato tři nastavení jsou nezávislá: například `next` otevřené příkazovým blokům pro prohlídku vesnice, zatímco `back` zůstane jen pro operátory. Hodnota pod 0 se počítá jako 0 a nad 4 jako 4 a operátorovi se samotné `goto` nabízí vždy, ať nastavení říkají cokoli.

`gotoPlaceLevels` přepíše tři nastavení pro jednotlivá místa, jako položky `name=level`, jako v příkladu výše. Název je cokoli, co bys napsal za `goto`: vanilla jako `village` nebo `mansion`, nebo název zaregistrovaný pomocí `locateAs` u položky `imprint`. Při shodě se nerozlišuje velikost písmen. Úroveň `4` je nad operátorem a to místo všem zavře, což je způsob, jak skrýt jedno místo, zatímco zbytek `goto` je otevřený. Průchody nejsou místa pro `goto`: cestování mezi průchody se řídí vlastními klíči průchodu a `gotoPlaceLevels` se na něj nevztahuje.

Položka nastaví jednu úroveň pro všechny tři podoby toho místa. Místo, které není uvedeno, se vrátí ke třem nastavením výše a nezaregistrovaný název se nikdy neshoduje. Doplňování tabulátorem se řídí stejnými pravidly, takže po `goto` se odesílateli nabídnou jen místa, kam může být skutečně odnesen.

Tato nastavení jsou ve skupině `commands`, takže o tom, zda je balíček vůbec smí nastavit, rozhoduje `control.commands` v konfiguraci, a `off` tam nechá vše na úrovni operátora, ať balíček žádá cokoli.

### Kdo smí používat game

*příkazy*

Každá část `game` má vlastní úroveň: 0 pro každý hod a 2 pro `deck shuffle`, `tiebreak`, `board start`, `board end` a `board ai`. `gameLevels` změní kteroukoli z nich, jako položky `part=level`, kde část je to, co následuje za `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Nastavení    | Co řídí                                                                                                                                                                                                          |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gameLevels` | Jedna část `game`: `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` nebo `board` a jeho akce, například `board move` |

Stupnice je stejná jako u `goto` a `4` uzavře část všem. Doplňování tabulátorem nabízí jen části, které smí odesílatel spustit. `gameLevels` je ve skupině `commands` spolu s nastaveními `goto`.

### Příkazy balíčku

*příkazy*

`<namespace>/commands/*.json`

Název souboru si zvolíš sám a několik souborů se skládá. Soubor přidá jeden lomítkový příkaz, který může napsat každý, koho dovoluje `permission`, s typovanými argumenty, a při použití spustí funkci. Funkce běží jako hráč, který příkaz napsal, s úrovní oprávnění 2 pro příkazy uvnitř a bez výpisu do chatu, nebo jako server, když příkaz přijde z konzole nebo příkazového bloku. Příkazy se přidají, když server registruje své příkazy.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

a funkce `mypack/functions/giveruby.mcfunction`:

```
$give $(who) mypack:ruby $(count)
$say Gave $(count) ruby to $(who): $(note)
```

| Klíč              | Povinné                                | Hodnota                | Výchozí       | Co dělá                                                                                                                                                                 |
| ----------------- | -------------------------------------- | ---------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | ne                                     | text                   | název souboru | Slovo napsané za lomítkem: malá písmena, číslice a podtržítka. Cokoli jiného se zaloguje a soubor se přeskočí. Stejně tak název, který už používá jiný příkaz           |
| `runs`            | jedno z `runs`, `script`, `scriptFile` | ID funkce              | žádná         | Funkce ke spuštění. Soubor bez žádného z těch tří se přeskočí a log to řekne. Funkce, kterou žádný balíček neposkytuje, se zaloguje při každém použití příkazu          |
| `permission`      | ne                                     | celé číslo `0` až `4`  | `2`           | Potřebná úroveň oprávnění. `0` dovolí použít příkaz každému hráči, `2` připouští i příkazové bloky, `3` je operátor. Číslo mimo `0` až `4` se zaloguje a použije se `2` |
| `args`            | ne                                     | seznam objektů         | žádné         | Argumenty v pořadí, v jakém se píšou. Viz níže                                                                                                                          |
| `requires`        | ne                                     | seznam ID modů         | žádné         | Soubor se přeskočí, dokud není načten každý uvedený mod. Položky `config:` a `file:` fungují stejně jako všude jinde                                                    |
| `script`          | jedno z `runs`, `script`, `scriptFile` | text                   | žádný         | Vložený JavaScript místo funkce                                                                                                                                         |
| `scriptFile`      | jedno z `runs`, `script`, `scriptFile` | cesta                  | žádná         | Cesta pod `scripts/` ve stejném jmenném prostoru, končící na `.js`                                                                                                      |
| `side`            | ne                                     | `server` nebo `client` | `server`      | `client` vytvoří příkaz, který běží ve hře samotného hráče, viz níže                                                                                                    |
| `show`, `hide`    | ne                                     | seznam id souborů HUD  | žádný         | Jen `side` `client`: prvky HUD, které se ukážou nebo skryjí                                                                                                             |
| `sound`           | ne                                     | id události zvuku      | žádný         | Jen `side` `client`: zvuk, který se přehraje                                                                                                                            |
| `volume`, `pitch` | ne                                     | číslo                  | `1.0`         | Jen `side` `client`: jak se zvuk přehraje                                                                                                                               |

Soubor s příkazem potřebuje přesně jedno z `runs`, `script` a `scriptFile`, kromě klientského příkazu s `show`, `hide` nebo `sound`, který nepotřebuje žádné. Soubor bez nich se přeskočí, stejně tak soubor s více než jedním, a log to řekne. Skriptový příkaz dostane každý argument jako proměnnou stejného jména: celé číslo pro `int`, desetinné číslo pro `number`, text pro ostatní a nic, když byl argument vynechán nebo není číslo. Žádný argument nesmí být pojmenován `rdpl` ani `sender`, protože skript dostane i tyto dva. `sender.reply(text)` odpoví tomu, kdo příkaz použil, `sender.getName()` vrátí jeho jméno, `sender.isPlayer()` řekne, zda je hráč, a `sender.player()` je ten hráč, nebo nic. Skript, který selže, nejde zkompilovat nebo překročí limit, způsobí, že příkaz odpoví `The command /<name> failed; the server log names the script`, a skript se nevypne.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Každý argument:

| Klíč       | Povinné | Hodnota                                     | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                     |
| ---------- | ------- | ------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | ano     | text                                        |          | Jméno, které funkce používá, `$(name)`, malá písmena, číslice a podtržítka. Argument bez použitelného jména nebo druhý se stejným jménem se zaloguje a vynechá                                                                                                                                              |
| `type`     | ne      | `player`, `int`, `number`, `string`, `text` | `string` | `player` je jméno hráče, který je online, doplňované tabulátorem. `int` je celé číslo a `number` jakékoli číslo. `string` je jedno slovo. `text` je zbytek řádku, včetně mezer, a smí být jen posledním argumentem, jinak se to zaloguje a je z něj `string`. Neznámý typ se zaloguje a použije se `string` |
| `optional` | ne      | boolean                                     | `false`  | `true`: hráč ho může vynechat. Povinný argument napsaný za volitelným se zaloguje a také se stane volitelným                                                                                                                                                                                                |
| `default`  | ne      | text                                        | prázdné  | Co funkce dostane, když se volitelný argument vynechá. Argument `player` vynechaný znamená hráče, který příkaz napsal, nebo chybné hlášení použití pro konzoli, a `default` ignoruje                                                                                                                        |

Když hráč napíše málo argumentů, nebo příliš mnoho, když poslední není `text`, ukáže se řádek použití, například `/giveruby [who] [count] [note]`, s povinnými argumenty v lomených závorkách a volitelnými v hranatých. Hodnota `string` nebo `text`, která začíná `@` nebo obsahuje jeden ze znaků `{ } " \` nebo zalomení řádku, se odmítne s řádkem použití, takže hráč nemůže do funkce vsunout selektor nebo další text příkazu. `number` se předá zapsané prostými číslicemi. Argumenty jsou skutečné argumenty příkazu, takže je hráč vidí při psaní a hodnota, která se nehodí, se odmítne dřív, než funkce běží. Funkce je dostane jako makra: každý řádek, který jedno použije, začíná `$`, například `$say Welcome $(who)`, a `$(who)` se nahradí hodnotou. Řádek bez `$` se spustí tak, jak je, a `$(name)` zůstane zapsané. Funkce, která po dosazení hodnot už nejde načíst, se zaloguje a nic se nespustí.

Příkaz na straně klienta běží ve vlastní hře hráče, takže ho smí použít kdokoli a `permission` ho neomezuje. Nemůže používat `runs`. Pokud se jeho název shoduje s názvem serverového příkazu, po přenačtení zmizí z doplňování tabulátorem, dokud server neodešle své příkazy znovu.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Se skriptem běží nejdřív skript, v skriptovém objektu `rdpl` klienta s `player` a argumenty, takže může použít `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` a `rdpl.weight()`. Výsledek `"cancel"` přeskočí `show`, `hide` a `sound` souboru. Serverový příkaz, který použije kterýkoli z `show`, `hide`, `sound`, `volume` nebo `pitch`, se zaloguje a ignoruje. Při `vanillaClients` nejsou žádné klientské příkazy.

### Strážci příkazů

*příkazy*

`<namespace>/command_guards/*.json`

Název souboru si zvolíte sami, čte se jen složka a několik souborů se sčítá. Strážce brání hráči použít příkaz, ať z hry nebo z jiného modu, dokud platí podmínka. Čte se při startu a znovu při `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Klíč      | Povinné | Hodnota               | Výchozí                        | Co dělá                                                                                                                                                                                                            |
| --------- | ------- | --------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `guard`   | ano     | název příkazu         |                                | Příkaz, který se zastaví, napsaný bez lomítka, například `home` nebo `tp`. Počítá se i alias příkazu. Soubor bez názvu se přeskočí. `rdpl` a `rdplserver` strážce mít nemohou a soubor se přeskočí s řádkem v logu |
| `when`    | ne      | objekt                | vždy                           | Strážce zastaví příkaz jen dokud platí tyto podmínky. Stejné klíče jako [Kdy](08-game-modes.md#kdy) u karty                                                                                                        |
| `unless`  | ne      | objekt                | žádný                          | Strážce pustí příkaz, dokud platí tyto podmínky, a jinak ho zastaví. Stejné klíče jako `when`                                                                                                                      |
| `message` | ne      | klíč jazyka nebo text | vanilla text neznámého příkazu | Ukáže se červeně hráči, který je zastaven. Text bez mezery, který obsahuje tečku, se čte jako klíč jazyka, cokoli jiného se ukáže tak, jak je                                                                      |

Příkaz je zastaven, když platí `when`, nebo není zadán, a neplatí `unless`, nebo není zadán. Soubor bez obou klíčů zastaví příkaz pro všechny a log na to upozorní. Prázdné `when` nebo `unless` se zaloguje a ignoruje. Strážci platí jen pro hráče: konzole a příkazové bloky se nikdy nezastaví a log zaznamená každé zastavení se souborem, příkazem a hráčem. Mluví jen první strážce, který příkaz zastaví. U `unless` uveďte podmínku, kterou musí hráč splnit, aby příkaz mohl použít; u `when` podmínku, za které je příkaz zavřený.

## Dobré vědět

*reference*

- KubeJS a CraftTweaker běží po RDPL, takže jejich změny stále vyhrávají.
- Recepty, tabulky kořisti, advancementy a funkce jsou zde vlastní datové soubory hry, takže `/reload` převezme úpravu a `/rdpl reload` nový soubor. Výměny receptů a pravidla výroby se čtou spolu s recepty, takže `/reload` převezme změnu i u nich.
- Když dva balíčky použijí pro něco stejný název, vyhraje poslední balíček a log píše `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Záznam skriptu `mod_event` nebo `hook`, který něco zruší, zastaví záznamy za ním, jako každá jiná skriptová událost. `stopOnCancel` v kategorii `scripts` konfigurace: `false` je spustí všechny a zruší, pokud některý z nich zrušil.
- Struktura, která už byla vygenerována, zůstává načtená, dokud svět neopustíš.
- Na velikosti písmen v názvu souboru záleží. Pokud velikost písmen tvého souboru neodpovídá tomu, o co hra žádala, RDPL ho stále načte, ale varuje tě, protože na Linuxu by se vůbec nenašel.
- Vlož do `rdploader` soubor `pack.png`, aby balíček dostal ikonu. Bez něj se zobrazí ikona RDPL.
- Složku lze přesunout nebo přejmenovat volbou `rootDirectory` v `config/resourcedatapackloader-common.toml`. Funguje i absolutní cesta a vyžaduje restart.
- Model, který pojmenovává hotový vanilla model, zdědí i textury vanilly. Rodičovské modely jako `cube_all` a `cross` berou své textury z modelu, který je pojmenovává, a jsou v pořádku.
- Telemetrie hry je vypnuta, dokud je `privacy` v kategorii `tweaks` nastaveno na `true`, což je ve výchozím stavu: neodešle se ani nezaloguje žádná telemetrická událost. Při `privacy` na `false` hra odesílá telemetrii jako obvykle.
- Varovný toast o zabezpečeném chatu je ve výchozím stavu skryt přes `hiddenToasts`, takže připojení k serveru, který nevynucuje zabezpečený chat, nezobrazí nic. Jeho id `unsecure_server_warning` se zobrazí dřív, než dorazí seznam serveru, takže rozhoduje vlastní nastavení `hiddenToasts` každého hráče.
- Změněná volba balíčku se pamatuje ve světě, který mění; když změna nechá ve světě obsah neregistrovaný, svět se před dalším otevřením zazálohuje do složky `backups` hry a zůstane zavřený, pokud záloha selže.

## Když něco nefunguje

*reference*

**Nejdřív se podívej do `logs/rdpl.log`.** Vše, co RDPL dělá, jde sem a ne do hlavního logu. Advancementy, tabulky kořisti, recepty, funkce, struktury i každý kus obsahu se zapisují s balíčkem, ze kterého pocházejí, a cokoli chybně utvořeného se zapíše i s důvodem.

**Chyby se hlásí operátorům.** Když balíček způsobí chybu při načítání nebo běhu (soubor, který nejde zpracovat, skript, který selže, recept nebo tabulka kořisti se špatnou strukturou), dostane každý připojený operátor (úroveň oprávnění 2 nebo vyšší) jeden řádek do chatu: "Balíček <pack> měl chyby, další informace najdete v rdpl.log". Operátor, který je offline, ho dostane při příštím přihlášení. Každý balíček se hlásí jednou za každé načtení a stejný řádek se krátce po startu serveru zapíše i do `logs/latest.log`. Řádek říká, který balíček se má prohlédnout; `rdpl.log` říká, co je špatně.

**U textur a dalších assetů je to jiné.** Žádají se příliš často na to, aby se zapisovaly jednotlivě, proto `/rdpl unused` vypíše soubory ve tvých balíčcích, o které nikdo nepožádal. Spusť to, až se hra dočte. Soubor se správnou cestou je vždy vyžádán, takže cokoli ve výpisu je obvykle překlep, ale pamatuj, že některé soubory se načítají, jen když jsou potřeba, například jazyky jiné než ten, ve kterém hraješ.

**Zip bez adresáře `assets` nebo `data` uvnitř se přeskočí,** stejně jako každá složka v `rdploader`, a log to řekne. Stejně se přeskočí zip, jehož nejvyšší úroveň je jedna složka, která je obaluje.

**`/rdpl which minecraft:textures/block/stone.png`** ti přesně řekne, který balíček soubor poskytuje a co zastiňuje.

**Balíček psaný pro 1.12.2 se čte přes dopřednou konverzi.** Viz [Balíčky psané pro 1.12.2](02-how-packs-work.md#balíčky-psané-pro-1122); log pojmenuje každý soubor, který přesunula, vynechala nebo nedokázala převést.

## Bonus: úpravy vanilla hry

*reference*

Drobné změny chování vanilla hry, každá se zapíná v kategorii konfigurace `tweaks`.

| Volba                  | Výchozí | Co dělá                                                                                                                                                                            |
| ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true`: listy, které přijdou o svůj strom, zmizí do sekundy místo čekání na náhodné tiky. `false`: čekají na náhodné tiky                                                          |
| `lenientPaths`         | `true`  | `true`: cesty lze vytvořit pod blokem a zůstanou tam, i když se nad ně něco položí. `false`: cesta se změní na hlínu, když se nad ni položí blok, jako ve vanille                  |
| `unbreakableSpawners`  | `false` | `true`: líhně mobů nelze vytěžit ani vyhodit do vzduchu. Kreativní režim je stále odstraní. Vyžaduje restart. `false`: líhně se dají vytěžit i vyhodit do vzduchu, jako ve vanille |
| `experimentalWarning`  | `false` | `true`: zobrazit varování hry o experimentálních nastaveních při vytvoření nebo otevření světa. `false`: odpoví se na ně, jako bys klikl na pokračovat                             |
| `privacy`              | `true`  | `true`: vypne telemetrii hry; viz [Dobré vědět](#dobré-vědět). `false`: telemetrie zůstane tak, jak ji hra má                                                                      |
| `hideRecipeBookButton` | `false` | `true`: odstraní tlačítko Knihy receptů z obrazovek inventáře a pracovního stolu a udržuje panel tam zavřený. `false`: tlačítko i panel zůstanou, jak je hra má                    |
| `darkSplash`           | `true`  | `true`: tmavá načítací obrazovka s logem zavaděče balíčků; volba hry Monochromatické logo se nastaví na `true` pro příští spuštění. `false`: načítací obrazovka je hry vlastní     |

Dalších osm je v kategorii `content`, ne v `tweaks`:

| Volba                        | Výchozí | Co dělá                                                                                                                                                    |
| ---------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`     | Jak vysoko roste vanilla kaktus                                                                                                                            |
| `caneMaxHeight`              | `3`     | Jak vysoko roste vanilla cukrová třtina                                                                                                                    |
| `fluidRules`                 | `true`  | `true`: čte `fluid_rules/*.json`, které připojují reakce k vanilla vodě a lávě. `false`: tyto soubory se nečtou a vanilla voda ani láva nemá žádnou reakci |
| `fluidReactionsPerChunk`     | `16`    | Body reakcí, které chunk smí za tik utratit. Změna bloku stojí 1, funkce 4 a výbuch 16                                                                     |
| `fluidReactionsPerDimension` | `256`   | Body reakcí, které dimenze smí za tik utratit napříč všemi svými chunky                                                                                    |
| `fluidWatched`               | `4096`  | Nejvíce kontaktů tekutin držených pod dohledem na dimenzi, pro reakce zadržené rozpočtem nebo nastavené na kontrolu v intervalu                            |
| `shovelPaths`                | `true`  | `true`: lopata změní bloky označené `behavesAs` path na pěšinu a plížení ji vrátí zpět. `false`: lopata pěšinu nedělá                                      |
| `hoeTilling`                 | `true`  | `true`: motyka kypří bloky označené `behavesAs` till. `false`: motyka bloky nekypří                                                                        |

**Nic z toho se balíčku netýká.** Tyto volby mění jen vlastní kaktus, třtinu, listy a cesty Minecraftu. Blok, který tvůj balíček definuje s `"type": "cane"`, nese vlastní sekci `growth` a roste do jakékoli výšky, kterou mu dáš, ať je nainstalováno cokoli jiného.

### Nerozbitné líhně

*bonus: úpravy vanilla hry*

`unbreakableSpawners` dá bloku líhně mobů čísla podloží, nerozbitnou tvrdost a odolnost proti výbuchu, kterou nic nepřežije. Hráč ho nevytěží, ať je krumpáč jakkoli dobrý, a ani creepery, TNT, ani entita balíčku s `explodes` ho nevyřadí. Kreativní režim je stále odstraňuje, přesně jako stále odstraňuje podloží, takže autor balíčku není nikdy vyřazen z vlastní stavby. Vyžaduje restart, protože čísla bloku se nastavují při jeho registraci.

**Je to blok, ne líheň.** Přepínač pro jednotlivé líhně neexistuje. Volba mění samotný `minecraft:spawner`, takže zasáhne každou líheň ve světě najednou: vanilla struktury, které nějakou umisťují, jakoukoli, kterou umístí mód, a jakoukoli, kterou umístí tvé vlastní balíčky. Líheň uvnitř jedné z tvých šablon `.nbt`, umístěná položkou `imprint`, je obyčejný blok líhně nesoucí vlastní blokový objekt, takže je pokryt ve chvíli, kdy je `unbreakableSpawners` `true`.

## Klíče, které se nepřenesly

*reference*

Co může balíček pro 1.12.2 napsat, co tato verze nečte, a proč. Balíček, který takový klíč napíše, se stále načte; klíč nedělá nic. Řádek s poznámkou *zatím nepřevedeno* byl přidán do 1.12.2 poté, co byla ta část převedena, a ještě přijde. Každý další řádek nelze, nebo není třeba, na tomto enginu převést. Řádek s poznámkou *od 26.3* je to, co může balíček pro 26.3 napsat a starší formát to pojmout nemůže, a řádek s poznámkou *do 26.3* je to, co může napsat starší balíček a 26.3 to pojmout nemůže, řádek s poznámkou *od 26.4.1* je to, co může balíček pro 26.4.1 napsat a 26.3 a starší to pojmout nemůžou, a řádek s poznámkou *do 26.4.1* je to, co může napsat starší balíček a 26.4.1 to pojmout nemůže; log každý takový prvek jmenuje, když se zahodí. Tabulka se udržuje aktuální, jak se řady posouvají.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| Klíč                                                                                                                                                                   | Kde                                                                                             | Proč                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                                 | bloky, předměty, worldgen, dropy z bloků                                                        | Id po zploštění nenesou metadata. Konverze provede každé `name:meta` přes datové opravy hry a klíč zahodí                                                                                                                                                                                                                                                        |
| `oreDict`                                                                                                                                                              | bloky, předměty, pec, paliva, filtry úložiště entit                                             | Slovník rud je pryč. Konverze ho změní na `tags` s konvenčními tagy a položku paliva nebo filtru úložiště na `tag`                                                                                                                                                                                                                                               |
| `galacticraft`                                                                                                                                                         | varianty entit                                                                                  | Pro tuto verzi žádný Galacticraft neexistuje, takže varianta nemá raketový stupeň, palivovou nádrž, náklad ani užitečné zatížení k nastavení                                                                                                                                                                                                                     |
| `oreDictionary`                                                                                                                                                        | nastavení                                                                                       | Slovník rud je pryč, takže nezbývají žádné soubory slovníku rud k vypnutí. Jeho práci dělají tagy a konverze je zapisuje z `oreDict` balíčku                                                                                                                                                                                                                     |
| `modelMeta`                                                                                                                                                            | bloky                                                                                           | Modely se generují pro každou variantu, takže není žádné metadato, podle něhož by se mapovaly                                                                                                                                                                                                                                                                    |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                    | nastavení                                                                                       | Datový balíček nahradí vanilla recept nebo advancement tím, že dodá jeden pod stejným názvem                                                                                                                                                                                                                                                                     |
| `#CONSTANT` názvy předmětů                                                                                                                                             | recepty                                                                                         | Konstanty receptů žily v `_constants.json` módu pro 1.12.2, který žádný balíček nenese a žádný mód této verze nemá. Pojmenuj předmět nebo tag, který konstanta zastupovala                                                                                                                                                                                       |
| `harvestTool` jiné než `pickaxe`, `axe`, `shovel`, `hoe` a `sword`                                                                                                     | přepsání vlastností                                                                             | Nástroje zde těží podle tagů bloků a jen těchto pět jeden má. Třída nástrojů vymyšlená módem pro 1.12.2 nemá tag, který by šlo napsat, takže nástroje bloku zůstanou nedotčeny a log to řekne                                                                                                                                                                    |
| `careers`                                                                                                                                                              | vesničané                                                                                       | Od 1.14 žádné kariéry neexistují, takže se každá kariéra stane vlastním souborem vesničana                                                                                                                                                                                                                                                                       |
| `career`                                                                                                                                                               | obchody, entity                                                                                 | Žádné kariéry; pojmenuj samotné povolání. Obchod, který pojmenovává vanilla povolání z 1.12.2 se svou kariérou, přejde k povolání, kterým se ta kariéra stala                                                                                                                                                                                                    |
| `gameLoopFunction`                                                                                                                                                     | herní pravidla                                                                                  | Herní pravidlo je pryč; tag funkcí `#minecraft:tick` spouští funkci každý tik a konverze ji zapíše                                                                                                                                                                                                                                                               |
| `id`                                                                                                                                                                   | biomy, dimenze                                                                                  | Biomy a dimenze se poznají podle svého umístění zdroje, nikdy podle čísla                                                                                                                                                                                                                                                                                        |
| `suffix`, `keepLoaded`                                                                                                                                                 | dimenze                                                                                         | Složka uložení se řídí názvem dimenze. Spawn chunky má jen Overworld, takže dimenze, která musí zůstat načtená, bere `forceload`                                                                                                                                                                                                                                 |
| `baseHeight`, `heightVariation`                                                                                                                                        | biomy                                                                                           | Výška terénu patří k nastavení šumu, ne k biomu                                                                                                                                                                                                                                                                                                                  |
| `placement.villageSpawn`                                                                                                                                               | biomy                                                                                           | Vesničané přicházejí se samotnou strukturou vesnice                                                                                                                                                                                                                                                                                                              |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick`    | světy Rubic                                                                                     | Svět Rubic byl způsob z 1.12.2, jak překonat svět o 256 blocích. Zde velikost dimenze určují její `minHeight` a `maxHeight` a systém chunků ji streamuje                                                                                                                                                                                                         |
| `rubicHeightLimit`                                                                                                                                                     | světy Rubic                                                                                     | Výškový strop světa Rubic zmizel s ním; velikost dimenze místo toho určují její `minHeight` a `maxHeight`, bez samostatného stropu ke zvyšování                                                                                                                                                                                                                  |
| `regionCacheLimit`                                                                                                                                                     | světy Rubic                                                                                     | Jeho mezipaměť vlastních otevřených souborů regionů světa Rubic zmizela se světem Rubic; systém chunků zde spravuje vlastní soubory                                                                                                                                                                                                                              |
| `deepRavines`, `oreVeins`                                                                                                                                              | hluboký svět                                                                                    | Vlastní terén enginu už běží pod y 0, s vlastními roklemi a velkými rudnými žílami                                                                                                                                                                                                                                                                               |
| `fixedBiome` s číslem nad 39 v customized `generatorOptions`                                                                                                           | nastavení                                                                                       | Pojmenovává biom, který tato verze nedokáže namapovat                                                                                                                                                                                                                                                                                                            |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                   | nastavení                                                                                       | Typy světa jsou zde předvolby světa a šablona světa pojmenovává vlastní                                                                                                                                                                                                                                                                                          |
| `lake` a `dungeon` v superplochém textu                                                                                                                                | nastavení, dimenze                                                                              | Hra nemá vodní jezera od 1.18 a vrací je jen waterLakeChance Overworldu. Kobky na plochém světě přicházejí s `decoration`, ne samostatně                                                                                                                                                                                                                         |
| `inherit` jako zdroj `biomes` dimenze `flat` nebo `void`                                                                                                               | dimenze                                                                                         | Plochý generátor drží jediný biom, takže taková dimenze bere ten, který pojmenovává její superplochý text, nebo plains                                                                                                                                                                                                                                           |
| dimenze jiného módu definovaná v kódu ve `flatBedrockDimensions` nebo `voidWorldDimensions`                                                                            | nastavení                                                                                       | Podloží a prázdno se zapisují do vygenerované předvolby světa, do vlastních souborů dimenzí balíčku a, u dimenze, kterou jiný mód definuje v souboru dimenze pod `data/<namespace>/dimension`, do vygenerovaného přepsání toho souboru. Dimenze, kterou jiný mód vytvoří v kódu, je mimo dosah: RDPL zapíše varování, které ji pojmenuje, a její terén nechá být |
| typ světa z módu, nebo `debug_all_block_states`, jako `worldType`                                                                                                      | nastavení                                                                                       | Typy světa jsou nyní předvolby světa a tvarovaný svět se staví na vlastním výchozím, velkých biomech, amplified nebo plochém šumu hry. Ladicí svět nemá žádný terén k tvarování                                                                                                                                                                                  |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                                | předgenerování                                                                                  | Ladily zapisovač chunků a průchod přesvětlení z 1.12.2. Systém chunků zde osvětluje zemi při její tvorbě a zapisuje podle vlastního rozvrhu                                                                                                                                                                                                                      |
| `readCofhWorldFiles`                                                                                                                                                   | nastavení                                                                                       | CoFH World a jeho formát souborů na tomto enginu neexistují. Cestou na tento engine zůstává převod těch souborů do balíčku, jak už doporučovala 1.12.2                                                                                                                                                                                                           |
| `name:meta` v `villagePathLamp*`                                                                                                                                       | vesnice                                                                                         | Id nenesou metadata, takže se blok lampy zapisuje se stavem v hranatých závorkách a data bloku ve složených závorkách se stále čtou                                                                                                                                                                                                                              |
| `harvestTool` pojmenovávající `shears` nebo třídu módového nástroje                                                                                                    | bloky                                                                                           | Nástroj zde čte tagy bloků, ne název třídy, takže na žádný nic neodpovídá. Pojmenuj vlastní tag bloku módového nástroje pod `tags` varianty                                                                                                                                                                                                                      |
| štítek karty jiného módu v `creativeTab`                                                                                                                               | bloky, předměty, tekutiny                                                                       | Karta se nyní pozná podle svého id, takže holý štítek se čte jako karta vlastního balíčku. Pojmenuj kartu módu jejím id, například `modid:main`                                                                                                                                                                                                                  |
| `modernChestPlacement`                                                                                                                                                 | úpravy vanilla hry                                                                              | Hra páruje truhly tímto způsobem od 1.13: truhla se spojí s jednotlivou truhlou vedle sebe, jen když obě směřují stejným směrem, a plížení ji nechá jednotlivou                                                                                                                                                                                                  |
| `loadingScreenPercent`                                                                                                                                                 | nastavení                                                                                       | Vlastní načítací obrazovka světa hry už ukazuje, kolik oblasti spawnu je připraveno                                                                                                                                                                                                                                                                              |
| `disableOptimizations`                                                                                                                                                 | nastavení                                                                                       | Vypínala optimalizace předgenerování a generování z 1.12.2, které byly psány pro ten engine a nemají zde protějšek                                                                                                                                                                                                                                               |
| `fixTinkersModelErrors`                                                                                                                                                | nastavení                                                                                       | Tlumila chyby modelů, které verze 1.12.2 Tinkers' Construct a Construct's Armory zapisovaly pro každý nástroj, součást a kus brnění. Oprava zasahovala do těch verzí, takže zde není na co působit                                                                                                                                                               |
| kritéria `achievement.`                                                                                                                                                | bodování, funkce                                                                                | Úspěchy se staly advancementy, které nevedou žádné skóre k počítání. Kritérium `stat.` se čte jako statistika, kterou se stalo                                                                                                                                                                                                                                   |
| `toggledownfall`, `stats`                                                                                                                                              | funkce                                                                                          | Příkazy jsou pryč. `weather` pojmenovává počasí, které se má nastavit, a `execute store` uchová výsledek příkazu                                                                                                                                                                                                                                                 |
| `gamerule gameLoopFunction` a herní pravidlo, které si balíček vymyslel                                                                                                | funkce                                                                                          | O tom, která herní pravidla existují, rozhoduje hra. Konverze změní `gameLoopFunction` souboru herních pravidel na tag `#minecraft:tick`, ale příkazový řádek, který ji nastavuje, se ponechá, abys ho odstranil                                                                                                                                                 |
| název s datovou hodnotou `-1` nebo `*`, který se stal několika bloky nebo předměty                                                                                     | funkce: `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Jeden test nyní pojmenovává jeden blok nebo předmět. Pojmenuj ten zamýšlený, nebo tag jako `#minecraft:wool`                                                                                                                                                                                                                                                     |
| stav bloku zapsaný jako dvojice `name=value`, který není celým stavem bloku z 1.12.2, a datová hodnota u bloku nebo předmětu jiného módu                               | funkce                                                                                          | Datové opravy znají jen celé stavy z 1.12.2 a metadata jiného módu nemají zploštělý název, na který by přešla                                                                                                                                                                                                                                                    |
| částice `footstep` a `take`, `locate Temple`, `spreadplayers` s více než jedním cílem                                                                                  | funkce                                                                                          | Částice jsou pryč, chrám jsou nyní čtyři struktury a `spreadplayers` bere jeden cílový argument                                                                                                                                                                                                                                                                  |
| `debug_functions`                                                                                                                                                      | nastavení šumu, *od 26.3*                                                                       | 26.2 a starší nemají ladicí funkce hustoty, takže se seznam zahodí                                                                                                                                                                                                                                                                                               |
| `exclusion` a `surface_level` v `aquifers`                                                                                                                             | nastavení šumu, *od 26.3*                                                                       | 26.2 a starší mají obojí zabudované, takže se vlastní hodnoty balíčku zahodí                                                                                                                                                                                                                                                                                     |
| položka `spawn_target`, která jmenuje cokoli jiného než klimatickou osu `noise_router`                                                                                 | nastavení šumu, *od 26.3*                                                                       | Starší spawn target pokrývá jen pět klimatických os, takže se taková položka zahodí                                                                                                                                                                                                                                                                              |
| žíly rudy umístěné přes `material_rule`                                                                                                                                | nastavení šumu, *od 26.3*                                                                       | 26.2 neumí umísťovat žíly rudy přes pravidlo materiálu, takže se zahodí                                                                                                                                                                                                                                                                                          |
| vlastní `count`, `thickness`, `weird_thickness_bias` nebo `start_vertical_radius_multiplier` jeskynního carveru                                                        | carvery, *od 26.3*                                                                              | 26.2 je nastavit neumí, takže se použije tvar jeskyní vanilla Overworldu nebo Netheru                                                                                                                                                                                                                                                                            |
| `creature_world_gen_spawn_probability` jako modifikátor a atribut, který se připojí k hodnotě své dimenze                                                              | biomy, *od 26.3*                                                                                | 26.2 bere prostou hodnotu: výchozí šance na spawn se ponechá a vlastní hodnota biomu nahradí hodnotu dimenze                                                                                                                                                                                                                                                     |
| odlišné posuny x a z a `normalize` nastavené na false                                                                                                                  | umístěné prvky, šumy, *od 26.3*                                                                 | 26.2 rozptyluje obě osy o stejnou hodnotu, takže obě použijí posun x, a šum vždy normalizuje                                                                                                                                                                                                                                                                     |
| typ prvku, který 26.2 nemá, nebo prvek z 26.3 postavený z bloků, které nemá                                                                                            | prvky, biomy, *od 26.3*                                                                         | Takový prvek nic neumístí a biom vynechá umístěný prvek z 26.3, který nemá protějšek v 26.2                                                                                                                                                                                                                                                                      |
| `straw_bed_rule` a `destroy_on_leave` v pravidle postele                                                                                                               | atributy prostředí, *od 26.3*                                                                   | 26.2 nemá ani jedno pravidlo, takže se obě zahodí                                                                                                                                                                                                                                                                                                                |
| předmět s počtem nebo komponentami mezi ozdobami květináče                                                                                                             | datové soubory, funkce, *od 26.3*                                                               | 26.2 čte prostý předmět, takže se počet a komponenty zahodí                                                                                                                                                                                                                                                                                                      |
| `compute`, `posteffect`, `item fill`, `item override` a `execute if slots` a animace `swing`                                                                           | funkce, *od 26.3*                                                                               | 26.2 žádný z těchto příkazů nemá, takže se řádek zahodí; řádek `swing` se ponechá a provede se jako prosté mávnutí                                                                                                                                                                                                                                               |
| `shade_direction_override` jiné než `up` a `trim_overrides`                                                                                                            | modely, assety vybavení, *od 26.3*                                                              | 26.2 takový prvek stínuje normálně a palety zdobení pro jednotlivé vybavení čte z `override_armor_assets` materiálu zdobení                                                                                                                                                                                                                                      |
| komponenty na uvařeném předmětu a tag nebo seznam předmětů, ze kterých se vaří                                                                                         | recepty vaření, *od 26.3*                                                                       | Recept vaření v 26.2 nemůže jmenovat ani jedno: komponenty se zahodí a recept vařící z tagu nebo seznamu se zahodí celý                                                                                                                                                                                                                                          |
| poskytovatel čísla, pro který 26.2 nemá tvar, a záložní hodnota jiná než 0                                                                                             | tabulky kořisti, predikáty, modifikátory předmětů, *od 26.3*                                    | Poskytovatel se změní na 0 a chybějící skóre nebo uložené číslo se vrátí k 0                                                                                                                                                                                                                                                                                     |
| test podmínky bloku jiný než `blocks` a `state`, sada id tam, kde 26.2 čte jedno, tag predikátů nebo modifikátorů předmětů a mapa průzkumníka ke jmenovaným strukturám | tabulky kořisti, predikáty, modifikátory předmětů, *od 26.3*                                    | Test se zahodí, ponechá se jen první id, tag se čte jako jedno id, které jmenuje, a mapa vede ke struktuře s pokladem                                                                                                                                                                                                                                            |
| `saddle` v predikátu vybavení entity                                                                                                                                   | predikáty, postupy, *od 26.4.1*                                                                 | 26.3 nemá test slotu sedla, takže klíč se zahodí a log jmenuje soubor                                                                                                                                                                                                                                                                                            |
| `split_lines` nastavené na false v `minecraft:tooltip_display`                                                                                                         | komponenty předmětů, *od 26.4.1*                                                                | 26.3 řádky vždy dělí, takže klíč se zahodí a log ho jmenuje                                                                                                                                                                                                                                                                                                      |
| `state` v predikátu bloku `minecraft:matching_fluids`, když jmenuje stav tekutiny                                                                                      | umístěné prvky, predikáty, *od 26.4.1*                                                          | 26.3 přiřazuje jen samotnou tekutinu, takže stav se zahodí a log ho jmenuje                                                                                                                                                                                                                                                                                      |
| `minecraft:gradient`, jehož `from_coordinate` nebo `to_coordinate` je kotva, ne prosté číslo                                                                           | funkce hustoty, *od 26.4.1*                                                                     | 26.3 čte jen číslo, takže se kotva vyhodnotí podle hranic světa (nejnižší blok -64, výška 384, hladina moře 63) a log jmenuje soubor a kotvu                                                                                                                                                                                                                     |
| `trunk_width` jiná než 1 v `minecraft:straight_trunk_placer`                                                                                                           | prvky, *od 26.4.1*                                                                              | Kmeny na 26.3 jsou vždy jeden blok široké, takže klíč se zahodí a log ho jmenuje                                                                                                                                                                                                                                                                                 |
| `corner_constraint` v prvku poolu single, feature nebo list                                                                                                            | jigsaw pooly, *od 26.4.1*                                                                       | 26.3 žádné omezení rohu nemá, takže klíč se zahodí a log ho jmenuje                                                                                                                                                                                                                                                                                              |
| částice nebo zvuk vynechaný z efektu exploze, zvuk vynechaný z varianty zvuku, `hit_sound` nebo `push_sound` sirné kostky                                              | kouzla, varianty zvuků mobů, *od 26.4.1*                                                        | 26.3 je potřebuje zapsané: chybějící částice exploze se nahradí vanilkovými částicemi exploze a chybějící zvuk zůstane tichý, a log jmenuje každý z nich                                                                                                                                                                                                         |
| komponenta `minecraft:dispense_behavior` a datové složky `block_sound_set/` a `dispense_behavior/`                                                                     | komponenty předmětů, datové soubory, *od 26.4.1*                                                | 26.3 je nemá, takže se komponenta zahodí a log jmenuje každou složku; složky zůstávají v balíčku a 26.3 je nikdy nečte                                                                                                                                                                                                                                           |
| `minecraft:large_speleothem` s `base_block` jiným než dripstone, `placement_options` v `minecraft:speleothem_cluster`, které nejsou výchozí, a `minecraft:crevasse`    | prvky, *od 26.4.1*                                                                              | 26.3 staví jen dripstone a výchozí hodnoty, takže přebytek se zahodí; prvek crevasse se změní na takový, který nic neumísťuje, a log jmenuje každý z nich                                                                                                                                                                                                        |
| tag tekutiny `swimmable`                                                                                                                                               | tagy, *od 26.4.1*                                                                               | 26.3 ho nečte, takže soubor tam nemá žádný účinek a log ho jmenuje                                                                                                                                                                                                                                                                                               |
| `location_based_effects` v archetypu sirné kostky                                                                                                                      | moby, *od 26.4.1*                                                                               | 26.3 takový seznam nemá, takže se zahodí, když není prázdný                                                                                                                                                                                                                                                                                                      |
| `depth` a `offset` ve `spawn_target` a spawn target zaměřený na osu `noise_router` zapsanou přímo                                                                      | nastavení šumu, *do 26.3*                                                                       | Spawn target z 26.3 nemůže držet ani jedno, takže se zahodí                                                                                                                                                                                                                                                                                                      |
| `ore_veins_enabled` a `vein_toggle`, `vein_ridged` a `vein_gap` v `noise_router`                                                                                       | nastavení šumu, *do 26.3*                                                                       | 26.3 nevytváří žádné žíly rudy přes noise router, takže se zahodí                                                                                                                                                                                                                                                                                                |
| `replaceable` a `lava_level`                                                                                                                                           | carvery, *do 26.3*                                                                              | 26.3 nechává obojí na nastavení šumu, takže vlastní hodnoty carveru se zahodí                                                                                                                                                                                                                                                                                    |
| posun šumu podél y a záporná amplituda oktávy                                                                                                                          | funkce hustoty, šumy, *do 26.3*                                                                 | Šum v 26.3 se nemůže posouvat podél y a místo toho používá velikost amplitudy                                                                                                                                                                                                                                                                                    |
| `override_armor_assets` a odstín `map_color`                                                                                                                           | materiály zdobení, modely předmětů, *do 26.3*                                                   | 26.3 čte palety zdobení pro jednotlivé vybavení z `trim_overrides` každého assetu vybavení a `map_color` odstranilo, takže se tento odstín vrátí k výchozí barvě                                                                                                                                                                                                 |
| `temperature`                                                                                                                                                          | tekutiny, *do 26.4.1*                                                                           | 26.4.1 tekutiny nemají teplotu, takže se klíč zahodí s jedním varováním pro každou tekutinu                                                                                                                                                                                                                                                                      |
| `default_block` v souboru nastavení šumu, když není kámen                                                                                                              | nastavení šumu, *do 26.4.1*                                                                     | 26.4.1 nemá výchozí blok, takže se klíč odstraní a pravidlo materiálu rozhodne, čím se vyplní pevná zem; log jmenuje blok                                                                                                                                                                                                                                        |
| `viscosity`                                                                                                                                                            | tekutiny, *do 26.4.1*                                                                           | 26.4.1 tekutiny nemají vlastní viskozitu; stále nastavuje, jak rychle se tekutina rozlévá, a nic jiného ji nečte                                                                                                                                                                                                                                                 |
| `isWaterLike`                                                                                                                                                          | tekutiny, *do 26.4.1*                                                                           | 26.4.1 tekutiny takovou vlastnost nemají, takže klíč nedělá nic                                                                                                                                                                                                                                                                                                  |
| velikost `density`                                                                                                                                                     | tekutiny, *do 26.4.1*                                                                           | 26.4.1 tekutiny nemají hustotu; zachová se jen její znaménko, a záporná hustota pořád způsobí, že tekutina stoupá                                                                                                                                                                                                                                                |

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](10-other-mods.md)
