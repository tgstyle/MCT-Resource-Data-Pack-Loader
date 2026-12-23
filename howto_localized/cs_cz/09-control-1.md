[Obsah](../../HOWTO.md#čeština) · [← Předchozí](08-game-modes.md) · [Další →](09-control-2.md)

# Ovládání

## Skriptování

Skript běží, když ho JSON balíčku pojmenuje, buď `scriptFile` (soubor `.js` v balíčku), nebo `script` (JavaScript napsaný rovnou v JSONu). Soubor `.js`, který žádný JSON nepojmenuje, nikdy neběží. Skripty jsou JavaScript zhruba na úrovni ES6. RDPL je spouští vestavěným enginem Rhino v modu jako interpretovaný kód. Oddíly níže začínají průchodem jedním fungujícím skriptem a pak uvádějí referenci: události, objekt `rdpl`, hodnoty, které skript dostane, které části JavaScriptu fungují a kam jdou chyby.

### Zapnutí skriptů

Balíček, který má v souboru `scripts/events/*.json` správný záznam, spustí své skripty hned po načtení a `/rdplserver reload` je načte znovu. Žádné nastavení v konfiguraci nevypne skripty událostí, skripty předmětů ani `rdpl` a log nikdy neoznámí, že byl skript přeskočen, protože skriptování je vypnuté.

Skripty registrů jsou jedinou výjimkou. Běží během načítání hry, takže potřebují kategorii `content` s `load` zapnutým (výchozí) a `vanillaClients` vypnutým (výchozí). Když je jedno z toho změněno, skripty registrů se nikdy nespustí a žádný řádek to neřekne. Při `load` zapnutém a `vanillaClients` vypnutém se záznam, jehož registr žádný mod neposkytuje, zaloguje jako `no mod provides the registry '<name>', ignoring it`.

Skript, který je nainstalovaný, ale nic nedělá, se proto nikdy nevypne. Zkontroluj místo toho JSON balíčku a log (viz [Kam jdou chyby](#kam-jdou-chyby)).

### Tvůj první skript

Tento balíček hlásí, co truhla obsahovala. Když hráč truhlu rozbije, akční lišta ukáže, kolik zlatých ingotů v ní bylo. Balíček je zip v `rdploader/` s touto strukturou:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` je obvyklý:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` pojmenuje událost, omezí ji na truhly a ukáže na soubor skriptu:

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

Skript dostane `pos` (pozici rozbitého bloku) a `rdpl`, protože je `block_break` předává, jak ukazuje tabulka druhů událostí. `rdpl.world.scanAt` spočítá zlaté ingoty v kontejneru na té pozici a `rdpl.actionbar` ukáže text hráči, který blok rozbil.

Vyzkoušení:

1. Zip ulož do `rdploader/` a spusť svět, nebo v běžícím světě zadej `/rdplserver reload`.
2. Polož truhlu, vlož do ní pár zlatých ingotů a rozbij ji.
3. Akční lišta ukáže `Chest held 3 gold ingots, item handler: true` s tvým počtem.

Když se nic nestane, otevři `logs/rdpl.log` v herní složce. Záznam s překlepem v klíči, neznámou událostí nebo `scriptFile`, který nezačíná na `scripts/` a nekončí na `.js`, se tam zapíše se jménem souboru a záznam se přeskočí. Skript, který selže, se zapíše jako `Script shrine:scripts/chest_broken.js failed: ...` s číslem řádku.

### Další příklady

Všechny jsou v balíčku RDPLExampleScripts pod `assets/shrine/`, kromě posledních dvou.

Vložený `script` drží krátký skript přímo v JSONu, bez souboru `.js`. Rozhoduje poslední hodnota: text `'cancel'` zruší událost. Tento záznam odmítne zásah ovce, když hráč drží hůl, a dá holi dvousekundový cooldown:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Každý běh začíná s čistými proměnnými, takže skript, který si potřebuje něco pamatovat, to uloží přes `rdpl.data()`. `scripts/login.js`, spuštěný záznamem `player_login`, počítá návštěvy hráče:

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

`rdpl.memory()` je druhé místo, kde si lze něco ponechat mezi běhy, a jediné, kde skripty sdílejí data. Vrací jednu mapu pro celý server, kterou každý skript čte a zapisuje přes `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` a `keys()`. Na rozdíl od `rdpl.data()` drží libovolnou hodnotu tak, jak je dána, včetně funkce, takže jeden skript může uložit pomocnou funkci a jiný ji zavolat. Nikdy se neukládá: `/rdplserver reload` i zastavení serveru ji vyprázdní, takže skript, který klíč nenajde, ho nastaví znovu.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Balíček, který chce hráči jen předat předměty při připojení, žádnou položku události nepotřebuje. Soubor ve složce `starting_items/` dá své předměty, když se hráč přihlásí:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Klíč               | Typ             | Výchozí | Význam                                                                                                                                                                                                                                                                                                                            |
| ------------------ | --------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | boolean         | `false` | `true`: inventář hráče se před předáním předmětů vyprázdní                                                                                                                                                                                                                                                                        |
| `items`            | seznam          | žádný   | Stacky k předání. Každá položka má `item` (například `minecraft:bread`, s metou nebo NBT jako jinde), `count` 1 nebo víc, výchozí 1, a volitelný `slot`: číslo od 0 do 40, nebo `head`, `chest`, `legs`, `feet` či `offhand`. Obsazený slot spadne na obyčejné předání a špatná hodnota zaloguje chybu a použije první volný slot |
| `once`             | logická hodnota | `true`  | `true`: každý hráč dostane předměty při prvním přihlášení po tom, co se soubor objeví, a nikdy znovu. `false`: každé přihlášení je předá                                                                                                                                                                                          |

Příznak `once` se eviduje zvlášť pro každého hráče a podle názvu balíčku a souboru, takže soubor přidaný později předá předměty i hráčům, kteří se už připojili. Co se nevejde do inventáře, spadne hráči k nohám. Položka bez předmětu nebo s neznámým předmětem se zaloguje s názvem souboru a položkou a přeskočí se.

`rdpl.schedule` spustí funkci později. `scripts/altar_placed.js` běží, když hráč položí zlatý blok v overworldu. Čte a zapisuje data světa, data hráče a data týmu, přivolá ovci a o pět sekund později ukáže druhou zprávu na akční liště:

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

Skript `loot_drop` mění, co mob upustí, přes `drops`. Tento skript ze zombie odebere shnilé maso a přidá smaragd:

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

Smyčka počítá dolů, aby odstranění svazku neposunulo ty, které ještě mají být zkontrolovány.

Skript `loot_roll` pracuje s výsledkem libovolné tabulky kořisti, ne jen moba. Tento skript přidá smaragd ke každému losování truhlové tabulky balíčku:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Skript registru přidá předmět během načítání hry. Jeho záznam je v `scripts/registries/`, ne v `scripts/events/`:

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

Jméno musí být v jmenném prostoru balíčku, tady `shrine`. Předmět ještě potřebuje model, texturu a záznamy jazyka, aby ve hře vypadal správně.

### Které části JavaScriptu fungují

Engine je Rhino, nastavený na úroveň ES6 a spouštěný v interpretovaném režimu. Tyto části fungují:

- `var`, `let` a `const`, přičemž `let` a `const` platí jen ve svém bloku
- šipkové funkce, výchozí parametry a `...` (spread a rest)
- šablonové literály, například `` `Visit ${visits}` ``
- destrukturalizace polí a objektů, v deklaracích i v parametrech
- `for...of`, generátory přes `function*` a `Symbol`
- `Map`, `Set`, `WeakMap` a `WeakSet`
- `JSON.parse` a `JSON.stringify`, a `Math` včetně operátoru `**`
- `??`, `??=` a `?.`
- metody řetězců jako `includes`, `startsWith`, `repeat` a `at`, metody polí jako `includes`, `at` a `flatMap`, a `Object.assign` a `Object.fromEntries`

Tyto části nefungují:

- `class`. Je to rezervované slovo, které parser odmítne, takže skript, který ho použije, se nezkompiluje. Místo něj použij funkci a objekt.
- `async` a `await`, a `import` a `export`.
- `Packages` v libovolném skriptu. Místo něj použij `java(className)` (viz [Co skript dosáhne](#co-skript-dosáhne)).
- Názvy z prohlížeče a Node.js, například `console`, `setTimeout` a `require`. Skript je nedostane. K čekání použij `rdpl.schedule` a k hlášení log.

Každý běh začíná čerstvou sadou proměnných: `var` nastavená v jednom běhu je v dalším pryč. Co má vydržet, ulož do `rdpl.data()`. Běh se zastaví po zhruba 50 ms (viz [Limity](#limity)) a zásobník volání hlubší než 200 selže.

### Hodnoty, které skript dostane

Každá událost předá skriptu své vlastní hodnoty (viz tabulka druhů událostí). Jsou to herní objekty samotné, takže skript volá metody podle názvů MCP 1.12.2, například `pos.getX()` a `player.getName()`. RDPL mapuje čitelné názvy pro zamaskované členy hry. Metodu, kterou tabulka níže neuvádí, lze použít, pokud má čitelný název MCP. Skript události nemůže zavolat metodu, která jako argument bere herní typ, například `DamageSource`, protože ten typ nedokáže vytvořit.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (pozice bloku):

| Člen                                     | Co dává                    |
| ---------------------------------------- | -------------------------- |
| `getX()`, `getY()`, `getZ()`             | Souřadnice jako čísla      |
| `up()`, `down()`                         | Pozice o blok výš nebo níž |
| `north()`, `south()`, `east()`, `west()` | Pozice o blok vedle        |
| `add(x, y, z)`                           | Pozice posunutá o tolik    |

`state` (stav bloku):

| Člen                           | Co dává                                    |
| ------------------------------ | ------------------------------------------ |
| `getBlock()`                   | Blok                                       |
| `getBlock().getRegistryName()` | Id bloku, například `minecraft:gold_block` |
| `getMaterial()`                | Materiál bloku                             |
| `isFullCube()`                 | True u plné krychle                        |

`entity` a `player` (hráč je entita s něčím navíc):

| Člen                                         | Co dává                                                |
| -------------------------------------------- | ------------------------------------------------------ |
| `getName()`                                  | Jméno; jméno hráče nebo moba                           |
| `getEntityId()`, `getUniqueID()`             | Číselné id a UUID (na něm zavolej `toString()`)        |
| `getPosition()`                              | Pozice bloku, ve kterém stojí                          |
| `posX`, `posY`, `posZ`                       | Přesná pozice jako pole                                |
| `isDead`                                     | True, když byla odstraněna                             |
| `isBurning()`, `isSneaking()`, `isInWater()` | True, když hoří, plíží se nebo je ve vodě              |
| `getHealth()`, `getMaxHealth()`              | Zdraví živé entity, moba nebo hráče                    |
| `setHealth(value)`                           | Nastaví zdraví živé entity                             |
| `getHeldItemMainhand()`                      | Svazek v hlavní ruce                                   |
| `getEntityWorld()`                           | Svět, ve kterém je                                     |
| `getDisplayName()` (hráč)                    | Jméno, jak se ukazuje v chatu                          |
| `getFoodStats().getFoodLevel()` (hráč)       | Hodnota hladu hráče                                    |
| `isCreative()` (hráč)                        | True v kreativním režimu                               |
| `addExperienceLevel(n)` (hráč)               | Přidá levely                                           |
| `getTags()` (hráč)                           | Značky na hráči, včetně těch, které nastaví `addStage` |

Svazek předmětu (item stack), například `player.getHeldItemMainhand()` nebo `drops.stack(0)`: `getCount()` je počet, `isEmpty()` je true pro žádný předmět, `getItem().getRegistryName()` je id předmětu a `getDisplayName()` je jeho jméno.

Prosté hodnoty:

| Název        | V událostech                                          | Co je to                                                                                                                                      |
| ------------ | ----------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | Entita, která to způsobila, nebo `null` u pádu, ohně a podobně. Před použitím zkontroluj, jestli není `null`                                  |
| `damageType` | `entity_hurt`, `loot_drop`                            | Text, například `player`, `mob`, `fall`, `lava` nebo `drown`                                                                                  |
| `amount`     | `entity_hurt`                                         | Poškození jako číslo                                                                                                                          |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Čísla dimenzí, `0` pro overworld, `-1` pro Nether, `1` pro End. Pro `portway_travel` jsou to id bloků portwaye a `from` je u předmětu prázdné |
| `from`, `to` | `entity_phase`                                        | Čísla fází, `0` pro základ a `1` pro první fázi                                                                                               |
| `tick`       | `server_tick`, `entity_tick`                          | Čas světa, u overworldu pro `server_tick`                                                                                                     |
| `event`      | `mod_event`                                           | Objekt události třídy pojmenované v `class`; její čitelné metody fungují                                                                      |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | Seznam předmětů, které padnou jako kořist, viz pod tabulkou druhů událostí                                                                    |
| `hurt`       | `entity_hurt`                                         | Objekt zranění, viz pod tabulkou druhů událostí                                                                                               |
| `swept`      | `map_reset`                                           | Počet entit, které reset odstranil                                                                                                            |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | Klíč brány                                                                                                                                    |
| `portal`     | `portal_lit`, `portal_travel`                         | Id bloku portálu                                                                                                                              |
| `portway`    | `portway_activate`, `portway_travel`                  | Id bloku portwaye                                                                                                                             |
| `network`    | `portway_activate`, `portway_travel`                  | Síť portwaye                                                                                                                                  |
| `container`  | `container_open`                                      | Id bloku kontejneru                                                                                                                           |
| `board`      | `board_move`, `board_end`                             | Název desky, jak ji nastavilo `game board start`                                                                                              |
| `game`       | `board_move`, `board_end`                             | Název souboru hry, například `chess`                                                                                                          |
| `side`       | `board_move`                                          | Název strany, která táhla                                                                                                                     |
| `piece`      | `board_move`                                          | Název figury, která se pohnula                                                                                                                |
| `winner`     | `board_end`                                           | Název vítězné strany, nebo `draw`                                                                                                             |
| `reason`     | `board_end`                                           | Jak hra skončila, například `checkmate`, `resign` nebo `time`                                                                                 |
| `table`      | `loot_roll`                                           | Id tabulky kořisti, která se losovala, například `minecraft:chests/simple_dungeon`                                                            |
| `targetType` | `loot_roll`                                           | K čemu tabulka slouží: `chest`, `block`, `entity`, `fishing` nebo `other`, podle začátku její cesty                                           |
| `card`       | `card_show`                                           | Klíč pravidla karty                                                                                                                           |
| `dimension`  | `entity_tick`                                         | Číslo dimenze, ve které entita je, `0` pro overworld                                                                                          |
| `shooter`    | `projectile_hit`                                      | Entita, která projektil vystřelila, nebo `null`, když žádnou nemá                                                                             |
| `target`     | `projectile_hit`                                      | Entita, kterou projektil zasáhl, nebo `null`, když zasáhl blok                                                                                |
| `hit`        | `projectile_hit`                                      | `"entity"` nebo `"block"`, co projektil zasáhl                                                                                                |
| `facing`     | `block_interact`, item scripts                        | Strana jako text: `down`, `up`, `north`, `south`, `west` nebo `east`                                                                          |

`rdpl.level` je serverový svět. `rdpl.level.getBlockState(pos)` vrátí stav bloku, `rdpl.level.getTotalWorldTime()` vrátí čas světa a `rdpl.level.getMoonPhase()` vrátí fázi Měsíce od 0 do 7, kde `0` je úplněk a `4` nov. Jsou to stejná čísla, jaká používá `moonPhases` v podmínkách spawnu.

### Kam jdou chyby

Každá zpráva skriptu jde do `logs/rdpl.log` v herní složce. Skript, který selže, nikdy nesrazí hru a nezastaví ostatní skripty. Jména v řádcích jsou `<namespace>:<path>` pro soubor, například `shrine:scripts/chest_broken.js`, a `<entry file id>#<number>` pro vložený skript.

| Případ                                            | Řádek                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Soubor pojmenovaný, ale chybí                     | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Chyba při kompilaci (překlep, `class`)            | `Script <name> did not compile: <message>`, skript se přeskočí do dalšího přenačtení                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Chyba za běhu                                     | `Script <name> failed: <message>`, potom zásobník skriptu s čísly řádků                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Přes časový limit                                 | `Script <name> took longer than 50 ms, stopped`, s 50 ms, pokud `timeLimitMs` neříká jinak, a 5 ms pro klientský skript                                                                                                                                                                                                                                                                                                                                                                                                            |
| Vypnutý skript                                    | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, zapíše se, když skript selže nebo přesáhne čas třikrát za sebou. Čisté spuštění počítání začne znovu. `<side>` je `server` nebo `client`. Na serveru nastavení `disableOnError` říká, které druhy to dělají: prázdné znamená každý druh kromě `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` a `player_login`. Klientský skript to dělá vždy a jen se zapíše do logu |
| Chybějící třída Javy                              | `Script <name> failed: The class <name> was not found`, když `java(className)` pojmenuje třídu, která neexistuje                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Třída na této straně nepoužitelná                 | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, když třída pojmenuje jinou třídu, kterou dedikovaný server nemá, například kód jen pro klienta                                                                                                                                                                                                                                                                                                                          |
| Není rozhraní                                     | `Script <name> failed: rdpl.implement: <interface> is not an interface`, když `rdpl.implement` pojmenuje třídu, která není rozhraní                                                                                                                                                                                                                                                                                                                                                                                                |
| Chybějící rozhraní                                | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, když `rdpl.implement` pojmenuje třídu, která neexistuje                                                                                                                                                                                                                                                                                                                                                                                           |
| Implementovaná metoda bez funkce                  | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, když volání dojde k metodě, kterou tabulka nemá, a rozhraní pro ni nemá výchozí implementaci                                                                                                                                                                                                                                                                                                                |
| Implementovaná metoda mimo vlákno serveru         | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, a volání vrátí nulovou hodnotu                                                                                                                                                                                                                                                                                                                                                                                   |
| Implementovaná metoda vrátí špatný typ            | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, a volání vrátí nulovou hodnotu                                                                                                                                                                                                                                                                                                                                                                                      |
| Naplánovaná funkce selže                          | `Script scheduled function of <name> took longer than 50 ms, stopped`, nebo `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                |
| Příliš mnoho naplánovaných funkcí                 | `Script scheduler: too many scheduled script functions, dropped`, zapíše se jednou. Potom `rdpl.schedule` zahazuje další funkce bez řádku v logu, dokud se fronta nevyprázdní                                                                                                                                                                                                                                                                                                                                                      |
| Jeden skript má příliš mnoho naplánovaných funkcí | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, zapíše se jednou za skript, dokud se fronta nevyprázdní. `N` je `maxScheduledPerScript` a další se zahazují bez řádku v logu                                                                                                                                                                                                                                                                                                                          |
| Nad rozpočtem ticku                               | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, zapíše se jednou za tick. `N` je `tickBudgetMs`. Běh skriptu, který by začal potom, se přeskočí až do dalšího ticku a splatné naplánované funkce čekají ve frontě                                                                                                                                                                                                                                                                                  |
| Přes `errorLogLimit`                              | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, jednou za skript, při první chybě po `N`. `N` je `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                     |
| Skript `when` selže nebo přesáhne časový limit    | `Entry <id> is held back: its when script <name> failed` pro pravidla receptů, nebo `The when script <name> failed, so the entry it gates is held back` pro karty, zóny a události. Záznam se přeskočí a zbytek balíčku běží dál                                                                                                                                                                                                                                                                                                   |
| Záznam se nenačte                                 | `<file id>: <reason>, ignoring it`, s důvody uvedenými pod tabulkami událostí a registrů                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Skript, který se nezkompiloval, zůstane přeskočený, dokud nespustíš `/rdplserver reload`; oprav soubor a přenačti. Použití `Packages` ve skriptu není odmítnutí. Jméno tam prostě neexistuje, takže log ukáže `Script <name> failed:` s chybou ReferenceError pro něj.

### Události skriptů

`<namespace>/scripts/events/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Každý soubor je jeden záznam: sledovaná událost, volitelný filtr a skript, který se spustí, když událost nastane.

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

| Klíč          | Povinné                   | Hodnota                                                | Výchozí                                     | Co dělá                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ------------------------- | ------------------------------------------------------ | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`    | ne                        | seznam řetězců                                         | žádné                                       | Id modů, jmenné prostory balíčků nebo možnosti `config:`, které musí být přítomny, stejně jako v jakékoli definici                                                                                                                                                                                                                                           |
| `event`       | ano                       | druh události                                          | žádný                                       | Sledovaná událost, z tabulky níže                                                                                                                                                                                                                                                                                                                            |
| `every`       | ne                        | celé číslo, ticky                                      | `1`; `20` pro `player_tick` a `server_tick` | Běží jen na ticích, kde je herní čas násobkem této hodnoty. Kontroluje se před během skriptu. Hodnota menší než 1 se zaloguje a záznam se přeskočí                                                                                                                                                                                                           |
| `filter`      | ne                        | objekt                                                 | všechny                                     | Zúží událost na odpovídající. Kontroluje se před během skriptu, viz klíče filtru níže                                                                                                                                                                                                                                                                        |
| `script`      | ne                        | text                                                   | žádný                                       | JavaScript, který se spustí přímo v záznamu                                                                                                                                                                                                                                                                                                                  |
| `scriptFile`  | ne                        | cesta                                                  | žádný                                       | Cesta pod `scripts/` ve stejném namespace, končící na `.js`                                                                                                                                                                                                                                                                                                  |
| `class`       | jen `mod_event`           | text                                                   | žádný                                       | Úplný název třídy události, kterou záznam `mod_event` sleduje. Viz níže                                                                                                                                                                                                                                                                                      |
| `bus`         | jen `mod_event`           | text                                                   | `forge`                                     | Sběrnice, na kterou se třída události posílá: `forge`, `terrain_gen` nebo `ore_gen`. Viz níže                                                                                                                                                                                                                                                                |
| `subclasses`  | jen `mod_event`           | logická hodnota                                        | `false`                                     | `true` spustí záznam i pro každou třídu události, která rozšiřuje `class`                                                                                                                                                                                                                                                                                    |
| `hook`        | jen `mod_event`           | objekt                                                 | žádný                                       | Naslouchá přes metodu jiného modu místo události Forge. Nahrazuje `class`; viz Háčky mimo sběrnici zavaděče níže                                                                                                                                                                                                                                             |
| `when`        | ne                        | objekt                                                 | žádné                                       | Podmínky stejné jako u ostatních souborů, tedy jako `when` v dialogu: `advancement`, `dimension`, `scoreAtLeast` s `objective`, `team`, `data`, `gate` a další. Kontroluje se u hráče události; událost bez hráče nikdy nepřejde `when`                                                                                                                      |
| `runs`        | ne                        | text                                                   | žádný                                       | Spustí se pro hráče: `mypack:name` spustí funkci, `card:<id>` ukáže kartu, `dialog:<id>` otevře dialog, `command:<line>` spustí příkaz, i příkaz balíčku. `runsFor` a `runsAs` mění, pro koho se spouští. Bez hráče se funkce spustí na pozici události; karta nebo dialog se při načtení odmítne, pokud `runsFor` není `everyone`, `dimension` nebo `claim` |
| `runsFor`     | ne                        | `player`, `team`, `dimension`, `everyone` nebo `claim` | `player`                                    | Pro koho se `runs` spouští. Potřebuje platné `runs`; špatná hodnota nebo chybějící `runs` přeskočí záznam. Událost bez hráče potřebuje `everyone`, `dimension` nebo `claim`, aby ukázala kartu nebo dialog, nikdy `team`. Hráč bez týmu se počítá jako tým o jednom hráči                                                                                    |
| `runsAs`      | ne                        | `player` nebo `entity`                                 | `player`                                    | Jako kdo se `runs` spouští. Potřebuje platné `runs`; špatná hodnota nebo chybějící `runs` přeskočí záznam                                                                                                                                                                                                                                                    |
| `cancel`      | ne                        | logická hodnota                                        | `false`                                     | Zastaví událost tam, kde ji lze zastavit. U každé události je uvedeno níže; u události, kterou nelze zastavit, se zaloguje a ignoruje                                                                                                                                                                                                                        |
| `deny`        | ne                        | text                                                   | žádný                                       | Ukáže se hráči, když `when` selže, jako řádek na liště zpráv, nebo karta jako `card:<id>`. Nejvýše jednou za dvě sekundy na každý záznam                                                                                                                                                                                                                     |
| `denyCancels` | ne                        | bool                                                   | `false`                                     | Neúspěšné `when` zruší událost. Potřebuje `when` a událost, kterou lze zrušit                                                                                                                                                                                                                                                                                |
| `saveHealth`  | ne                        | číslo nad `0`                                          | žádný                                       | U `entity_death` s `cancel` nebo `denyCancels` zdraví, na kterém zachráněná entita zůstane                                                                                                                                                                                                                                                                   |
| `priority`    | jen `mod_event` s `class` | `highest`, `high`, `normal`, `low` nebo `lowest`       | `low`                                       | Priorita, na které se událost poslouchá                                                                                                                                                                                                                                                                                                                      |

Záznam, který má `script` i `scriptFile`, se přeskočí a log dostane řádek s chybou. Záznam potřebuje aspoň jedno z `runs`, `cancel` a skriptu, jinak se přeskočí a zaloguje. Když `when` selže, přeskočí se `runs`, `cancel` i skript, a záznam s `denyCancels` zruší událost. Skript `when`, který selže, vyprší na čase nebo se nezkompiluje, se počítá jako false, takže se záznam přeskočí stejně a log ho jmenuje.

Záznam `detector_change` v `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Klíče filtru:

| Klíč          | Hodnota                                                                | Odpovídá                                                                                                                                      |
| ------------- | ---------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id dimenze, nebo seznam jich                                           | Dimenze, ve které se událost stane                                                                                                            |
| `block`       | id bloku, nebo tvar `#`                                                | Blok položený nebo rozbitý                                                                                                                    |
| `detector`    | název detektoru, nebo seznam jich                                      | Název `detector` bloku, který se změnil                                                                                                       |
| `entity`      | id entity                                                              | Entita, o které událost je                                                                                                                    |
| `item`        | id předmětu, nebo tvar `#`                                             | Předmět v hlavní ruce hráče, útočníka nebo toho, kdo blok položil, viz níže                                                                   |
| `biomes`      | název biomu, nebo seznam jich                                          | Biom na pozici události, pojmenovaný jako v `biomes` pravidla karty                                                                           |
| `raid`        | id nájezdu, nebo seznam jich                                           | Nájezd, o který se událost týká, pro `raid_start`, `raid_wave` a `raid_end`. Název bez jmenného prostoru vezme jmenný prostor souboru balíčku |
| `caveRegions` | klíč jeskynní oblasti, nebo seznam jich                                | Jeskynní oblast na pozici události. Klíč bez jmenného prostoru vezme jmenný prostor souboru balíčku                                           |
| `game`        | název souboru hry, nebo seznam jich                                    | Deskovou hru, o které událost je, u `board_move` a `board_end`, pojmenovanou jako soubor hry, například `chess`                               |
| `command`     | název příkazu                                                          | Název příkazu, pro `command_run`                                                                                                              |
| `advancement` | id postupu                                                             | Id postupu, pro `advancement`                                                                                                                 |
| `button`      | `left`, nebo `right`                                                   | Tlačítko myši, pro `block_click`                                                                                                              |
| `keybind`     | id keybindu, například `mypack:board`                                  | Stisknutá klávesa, pro `key_press`. Viz Soubory keybind                                                                                       |
| `stage`       | název fáze, nebo seznam jich                                           | Fáze, která se změnila, pro `stage_change`                                                                                                    |
| `change`      | `added`, nebo `removed`                                                | Zda se fáze přidala, nebo odebrala, pro `stage_change`                                                                                        |
| `food`        | `true`                                                                 | Předmět je jakékoli jídlo. Funguje všude, kde `item`                                                                                          |
| `kinds`       | `living`, `projectile`, `arrow` nebo `nonliving`, nebo jejich seznam   | Druh entity, jen pro `entity_spawn`. Bez něj se shodne jen `living` a moby balíčku se počítají jako živé                                      |
| `team`        | název týmu, nebo jejich seznam                                         | Tým hráče nebo entity, o které událost je                                                                                                     |
| `claim`       | jméno hráče nebo týmu, nebo jejich seznam                              | Vlastník claimu na pozici události                                                                                                            |
| `structure`   | název struktury, nebo jejich seznam                                    | Struktura na pozici události                                                                                                                  |
| `season`      | název ročního období, nebo jejich seznam                               | Aktuální roční období                                                                                                                         |
| `gate`        | klíč brány, nebo jejich seznam                                         | Brána, u událostí `gate_`                                                                                                                     |
| `portal`      | id bloku, nebo jejich seznam                                           | Blok portálu, u `portal_lit` a `portal_travel`                                                                                                |
| `portway`     | id bloku, nebo jejich seznam                                           | Blok portwaye, u událostí `portway_`                                                                                                          |
| `network`     | název sítě, nebo jejich seznam                                         | Síť, u `portway_refused` a `portway_arrive`                                                                                                   |
| `container`   | id bloku, nebo jejich seznam                                           | Blok kontejneru, u `container_open` a `container_close`                                                                                       |
| `table`       | id loot tabulky, nebo jejich seznam                                    | Loot tabulka, u `loot_roll`                                                                                                                   |
| `targetType`  | `chest`, `block`, `entity`, `fishing` nebo `other`, nebo jejich seznam | Druh loot tabulky, u `loot_roll`                                                                                                              |
| `zone`        | název zóny, nebo jejich seznam                                         | Zóna, u `zone_denied`                                                                                                                         |
| `lock`        | název zámku, nebo jejich seznam                                        | Zámek předmětu, u `item_lock_hit`                                                                                                             |
| `group`       | název skupiny, nebo jejich seznam                                      | Skupina tahů, u `turn_start` a `turn_end`                                                                                                     |
| `data`        | klíč dat, nebo jejich seznam                                           | Data, která se změnila, u `data_change`                                                                                                       |

Událost bez bloku nikdy neodpovídá filtru `block`, takže položka `entity_hurt`, `entity_spawn`, `entity_despawn` nebo `player_login` s klíčem `block` se nikdy nespustí.

Filtr `item` kontroluje tyto ruce:

- `entity_hurt`: hlavní ruka útočníka, což může být mob.
- `block_break` a `player_login`: hlavní ruka hráče.
- `block_place`: ruka, kterou hráč blok položil. Pokud blok nepoložil hráč, platí hlavní ruka toho, kdo ho položil.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` a `trade`: stack, o který jde, ten použitý, vyrobený, zvednutý, vyhozený nebo přijatý ve výměně. `block_harvest` a `weight_tier`: hlavní ruka hráče.

Každý druh události dostane kromě níže uvedených hodnot také `pos`, `entity`, `player` a `item`, takže skript nikdy nemusí vědět, pro kterou událost běží. `pos` je pozice události (počátek světa pro `server_tick` a `map_reset`). `entity` je entita, o kterou jde, nebo `null`. `player` je tato entita, pokud je to hráč, jinak hráč stojící za událostí, například útočník nebo zabiják, nebo `null`. `item` je stack, který kontroluje filtr `item`, a je prázdný, pokud žádný není. Níže uvedené hodnoty jsou ty, které událost přidá nebo pojmenuje sama. `mod_event` dostane stejné čtyři hodnoty ze své události.

Druhy událostí:

| Událost              | Kdy nastane                                                                                                                                                                                                                           | Hodnoty, které skript dostane                                                                                                                       | `"cancel"` funguje              |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------- |
| `block_place`        | Blok je položen                                                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `entity` (kdo položil)                                                                                                      | Ano                             |
| `block_break`        | Hráč rozbije blok                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `player`                                                                                                                    | Ano                             |
| `entity_hurt`        | Živá entita, včetně hráčů, se chystá utrpět poškození; ne ta, která je proti němu neporazitelná, už mrtvá, nebo odolná vůči ohni při poškození ohněm                                                                                  | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                | Ano                             |
| `entity_spawn`       | Mob poprvé vstoupí do světa (ne hráči)                                                                                                                                                                                                | `rdpl`, `entity`                                                                                                                                    | Ano, a entita se nikdy neobjeví |
| `entity_despawn`     | Mob zmizí, nebo ho ukončí časované odebrání varianty entity                                                                                                                                                                           | `rdpl`, `entity`                                                                                                                                    | Ano                             |
| `player_login`       | Hráč se připojí                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_tick`        | Každých `every` ticků, pro každého hráče, po ticku                                                                                                                                                                                    | `rdpl`, `player`, `pos`                                                                                                                             | Ne                              |
| `server_tick`        | Každých `every` ticků, jednou, po ticku                                                                                                                                                                                               | `rdpl` (overworld), `tick` (čas světa)                                                                                                              | Ne                              |
| `dimension_change`   | Hráč dorazil do jiné dimenze                                                                                                                                                                                                          | `rdpl`, `player`, `from`, `to` (čísla dimenzí)                                                                                                      | Ne                              |
| `loot_drop`          | Mob zemřel a jeho kořist se má objevit (`"cancel"` ji vymaže)                                                                                                                                                                         | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                 | Ano                             |
| `entity_travel`      | Entita se chystá přejít do jiné dimenze                                                                                                                                                                                               | `rdpl`, `entity`, `from`, `to` (čísla dimenzí)                                                                                                      | Ano, a entita zůstane, kde je   |
| `rocket_launch`      | Raketa (Galacticraft, Extra Planets nebo GalaxySpace) startuje do vesmíru: z řídicího bloku po průchodu bránami a kontrole úrovně (`"cancel"` ji vrátí zpět), nebo na mapu planet (`to` je její aktuální dimenze, cancel se ignoruje) | `rdpl`, `entity` (raketa), `rocket` (tatáž), `player` (pasažér, prázdné u bezpilotní rakety), `from`, `to`                                          | Ano, a raketa se vrátí          |
| `rocket_land`        | Raketa (Galacticraft, ExtraPlanets nebo GalaxySpace) po letu přistála na přistávací plošině                                                                                                                                           | `rdpl`, `entity` (raketa), `player` (pasažér, prázdné u bezpilotní), `to` (dimenze, do které přistála)                                              | Ne                              |
| `mod_event`          | Událost pojmenovaná v `class` nastane na serveru                                                                                                                                                                                      | `rdpl`, `event`, `player`                                                                                                                           | Ano, když ji lze zrušit         |
| `pregen_done`        | Předgenerace skončila. Zastavená ji nespustí                                                                                                                                                                                          | `rdpl`                                                                                                                                              | Ne                              |
| `map_reset`          | Reset mapy skončil                                                                                                                                                                                                                    | `rdpl`, `swept`                                                                                                                                     | Ne                              |
| `firework_burst`     | Raketa předmětu s `firework` exploduje                                                                                                                                                                                                | `rdpl`, `firework`, `pos`                                                                                                                           | Ne                              |
| `bell_ring`          | Zvonový blok balíčku se má rozeznít, ať už kliknutím, projektilem nebo redstonem (`"cancel"` zvuk zastaví)                                                                                                                            | `rdpl`, `pos`, `state`, `player` (žádný, pokud zvon nerozezněl hráč)                                                                                | Ano, a zvon zůstane tichý       |
| `portal_lit`         | Rám portálu dimenze se zapálí, buď zapalovačem, nebo tekutinou                                                                                                                                                                        | `rdpl`, `pos` (první blok portálu), `player` (žádný u tekutiny), `portal`                                                                           | Ne                              |
| `portal_travel`      | Hráč přejde přes blok portálu do jiné dimenze                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `portal`                                                                                                                   | Ne                              |
| `gate_unlock`        | Brána se pro hráče otevře ve stejný okamžik jako `gate_open`                                                                                                                                                                          | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `gate_refused`       | Brána hráče vrátí zpět                                                                                                                                                                                                                | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `portway_activate`   | Hráč aktivuje portway pravým kliknutím na něj                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                       | Ne                              |
| `portway_travel`     | Cesta portwayem prošla všemi kontrolami a chystá se proběhnout                                                                                                                                                                        | `rdpl`, `player`, `from` (portway, který cesta opouští, u předmětu prázdné), `to` (cíl), `portway` (cíl), `network`                                 | Ano, cesta se zamítne           |
| `board_move`         | Tah byl odehrán na deskové hře, hráčem nebo počítačem                                                                                                                                                                                 | `rdpl`, `pos`, `player` (první online držitel strany, která táhla, u tahu počítače prázdné), `board`, `game`, `side`, `from`, `to`, `piece`         | Ne                              |
| `board_end`          | Deskovou hru ukončí výsledek, vzdání, dohoda nebo čas. Ukončení desky příkazem `game board end` ji nespustí                                                                                                                           | `rdpl`, `pos`, `board`, `game`, `winner` (jméno strany, nebo `draw`), `reason`                                                                      | Ne                              |
| `container_open`     | Hráč otevře kontejnerový blok balíčku                                                                                                                                                                                                 | `rdpl`, `pos`, `player`, `container`                                                                                                                | Ano                             |
| `gate_open`          | Brána se pro hráče otevře                                                                                                                                                                                                             | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `card_show`          | Pravidlo karty ukázalo hráči jeho kartu                                                                                                                                                                                               | `rdpl`, `player`, `card`                                                                                                                            | Ne                              |
| `hearts_change`      | Hráči byla udělena odměna nebo ztráta srdcí                                                                                                                                                                                           | `rdpl`, `player`, `reward` (`id` položky), `loss`                                                                                                   | Ne                              |
| `player_downed`      | Hráč padne místo smrti, viz Padnutí                                                                                                                                                                                                   | `rdpl`, `player`, `by` (entita, která ránu zasadila, nebo prázdné)                                                                                  | Ne                              |
| `player_revived`     | Padlého hráče oživí spoluhráč                                                                                                                                                                                                         | `rdpl`, `player`, `by` (oživovatel)                                                                                                                 | Ne                              |
| `exposure_level`     | Úroveň hráče v nebezpečí se mění, nahoru nebo dolů                                                                                                                                                                                    | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                            | Ne                              |
| `order_done`         | Pracovní zakázka byla splněna, jednou pro každého hráče, kterého odměňuje                                                                                                                                                             | `rdpl`, `player`, `sign` (slovo `sign` zakázky)                                                                                                     | Ne                              |
| `round_start`        | Kolo se otevře, až jsou týmy rozmístěny                                                                                                                                                                                               | `rdpl`                                                                                                                                              | Ne                              |
| `round_end`          | Kolo skončí, ať časem, skórem, vítězem nebo resetem                                                                                                                                                                                   | `rdpl`, `objective` (ukončený cíl), `winner` (zobrazovaný název vítězného týmu nebo hráče, prázdné, když žádný není)                                | Ne                              |
| `team_join`          | Hráč se připojí k týmu příkazem, kartou, výběrem nebo losem                                                                                                                                                                           | `rdpl`, `player`, `team` (jméno týmu), `teamName` (zobrazované jméno)                                                                               | Ne                              |
| `team_leave`         | Hráč opustí tým, včetně přechodu do jiného                                                                                                                                                                                            | `rdpl`, `player`, `team` (jméno týmu), `teamName` (zobrazované jméno)                                                                               | Ne                              |
| `intro_done`         | Hráč dokončil úvod do světa                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_logout`      | Hráč odejde                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_respawn`     | Hráč se znovu objevil                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_death`       | Hráč umírá                                                                                                                                                                                                                            | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                          | Ne                              |
| `entity_death`       | Živá entita jiná než hráč umírá                                                                                                                                                                                                       | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                          | Ano                             |
| `entity_phase`       | Varianta entity přejde do jiné fáze zdraví nebo zpět na základ, viz Fáze. Pro hráče se nespustí                                                                                                                                       | `rdpl`, `entity`, `from`, `to` (čísla fází, `0` pro základ)                                                                                         | Ne                              |
| `entity_tick`        | Každých `every` ticků (20) pro každou načtenou entitu, která není hráč. Filtry: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                        | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                        | Ne                              |
| `projectile_hit`     | Šíp, ohnivá koule nebo hozený předmět zasáhne entitu nebo blok. `entity` je projektil, takže filtr `entity` ho pojmenovává, například `minecraft:arrow`. Filtry: `entity`, `dimension`, `biomes`                                      | `rdpl`, `entity` (projektil), `shooter`, `target`, `hit` (`"entity"` nebo `"block"`), `pos`, `player` (když projektil vystřelil hráč)               | Ano, dopad se zastaví           |
| `block_interact`     | Hráč pravým kliknutím klikne na blok                                                                                                                                                                                                  | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                  | Ano                             |
| `item_use`           | Hráč pravým kliknutím použije předmět, ve vzduchu nebo na bloku. Kliknutí na blok ho může spustit pro blok a znovu pro předmět                                                                                                        | `rdpl`, `pos` (`null` u kliknutí do vzduchu), `player`, `item`, `hand` a `state`, když byl kliknut blok                                             | Ano                             |
| `block_click`        | Hráč levým nebo pravým kliknutím klikne na blok (`"cancel"` ho zastaví)                                                                                                                                                               | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                  | Ano                             |
| `entity_interact`    | Hráč pravým kliknutím klikne na entitu (`"cancel"` ji zastaví)                                                                                                                                                                        | `rdpl`, `entity`, `player`, `hand`                                                                                                                  | Ano                             |
| `chat`               | Hráč pošle zprávu do chatu. Skript, který vrátí text `"cancel"`, zprávu zruší; jakýkoli jiný text, který vrátí, zprávu nahradí                                                                                                        | `rdpl`, `player`, `message`                                                                                                                         | Ano                             |
| `command_run`        | Příkaz se chystá proběhnout (`"cancel"` ho zastaví)                                                                                                                                                                                   | `rdpl`, `command`, `args`, `sender`, `player` (když příkaz poslal hráč)                                                                             | Ano                             |
| `explosion`          | Výbuch se chystá rozbít bloky. `"cancel"` bloky zachová; entity se i tak zraní                                                                                                                                                        | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                   | Ano                             |
| `advancement`        | Hráč získá postup                                                                                                                                                                                                                     | `rdpl`, `player`, `id`                                                                                                                              | Ne                              |
| `container_close`    | Hráč zavře kontejnerový blok balíčku                                                                                                                                                                                                  | `rdpl`, `pos`, `player`, `container`                                                                                                                | Ne                              |
| `inventory_change`   | Změní se slot v inventáři hráče. Dokud je otevřené okno, například truhla, změna se ohlásí, až se zavře                                                                                                                               | `rdpl`, `player`, `slot`, `item`                                                                                                                    | Ne                              |
| `server_started`     | Server se spustil                                                                                                                                                                                                                     | `rdpl` (overworld)                                                                                                                                  | Ne                              |
| `server_stopping`    | Server se chystá zastavit                                                                                                                                                                                                             | `rdpl` (overworld)                                                                                                                                  | Ne                              |
| `level_tick`         | Každých `every` ticků (20), v každé dimenzi                                                                                                                                                                                           | `rdpl`, `tick`, `dimension`                                                                                                                         | Ne                              |
| `block_random_tick`  | Blok dostane náhodný tick                                                                                                                                                                                                             | `rdpl`, `pos`, `state`                                                                                                                              | Ne                              |
| `detector_change`    | Blok s klíčem `detector` vidí, že se jeho redstonový signál zapne nebo vypne. Filtry: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                       | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                       | Ne                              |
| `block_fall_start`   | Blok začne padat                                                                                                                                                                                                                      | `rdpl`, `pos`, `state`, `entity`                                                                                                                    | Ne                              |
| `block_fall_end`     | Padající blok dopadne a položí se na místo dopadu. Když se blok místo toho rozbije, nespustí se                                                                                                                                       | `rdpl`, `pos`, `state`, `entity`                                                                                                                    | Ne                              |
| `block_pick`         | Hráč v kreativním režimu vybere blok prostředním tlačítkem                                                                                                                                                                            | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                            | Ne                              |
| `loot_roll`          | Tabulka kořisti se právě losovala a její dropy se chystají objevit: truhla, blok, mob nebo úlovek z rybaření. `"cancel"` je vymaže                                                                                                    | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                   | Ano, a vymaže dropy             |
| `item_consume`       | Hráč dokončí použití předmětu, například jídla nebo pití                                                                                                                                                                              | `rdpl`, `player`, `item`, `phase` (`"start"` nebo `"finish"`)                                                                                       | Ano, u `start`                  |
| `item_craft`         | Hráč vezme vyrobený nebo vytavený předmět z mřížky pro výrobu nebo z pece                                                                                                                                                             | `rdpl`, `player`, `item`, `source` (`"craft"` nebo `"smelt"`)                                                                                       | Ne                              |
| `item_pickup`        | Hráč sebere upuštěný předmět                                                                                                                                                                                                          | `rdpl`, `player`, `item`, `phase` (`"before"` nebo `"after"`)                                                                                       | Ano, u `before`                 |
| `item_toss`          | Hráč upustí předmět                                                                                                                                                                                                                   | `rdpl`, `player`, `item`                                                                                                                            | Ano                             |
| `block_harvest`      | Hráč sklidí zralou plodinu pravým kliknutím, viz Sklizeň pravým kliknutím                                                                                                                                                             | `rdpl`, `pos`, `state` (plodina před sklizní), `player`, `fortune`, `replant`                                                                       | Ne                              |
| `trade`              | Hráč dokončí obchod s vesničanem                                                                                                                                                                                                      | `rdpl`, `entity` (vesničan), `player`, `item` (co hráč dostal), `bought`, `boughtSecond`, `sold` (stohy předmětů obchodu)                           | Ne                              |
| `weight_tier`        | Nesená váha hráče přejde do jiné úrovně pravidla vah předmětů, nebo mimo všechny úrovně                                                                                                                                               | `rdpl`, `player`, `from`, `to` (čísla úrovní počítaná od `0`, `-1` pro žádnou úroveň)                                                               | Ne                              |
| `structure_place`    | Stavba z balíčku se zapíše do světa: mapa staveb, dungeon nebo parcela vesnice. Spustí se jednou pro každou stavbu, v chunku, který drží její počátek, a běží během generování světa                                                  | `rdpl`, `pos` (počátek stavby), `id` (klíč stavby), `dimension`                                                                                     | Ne                              |
| `structure_respawn`  | Obnovující se stavba byla resetována (běželo její pravidlo `respawn`)                                                                                                                                                                 | `rdpl`, `pos` (počátek stavby), `id` (klíč stavby), `dimension`                                                                                     | Ne                              |
| `raid_start`         | Nájezd začíná, bez hráče                                                                                                                                                                                                              | `rdpl`, `raid` (id nájezdu), `waves` (kolik vln má)                                                                                                 | Ne                              |
| `raid_wave`          | Vlna nájezdu přichází, bez hráče                                                                                                                                                                                                      | `rdpl`, `raid`, `wave` (vlna, která přišla), `waves`                                                                                                | Ne                              |
| `raid_end`           | Nájezd končí výhrou nebo prohrou, bez hráče                                                                                                                                                                                           | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` při výhře)                                                                                           | Ne                              |
| `dialog_pick`        | Hráč vybere odpověď, poté co se provedou její `sets`, `runs`, `card` a `loot`, a dřív než se rozhovor přesune na další uzel                                                                                                           | `rdpl`, `dialog`, `node`, `reply` (vybrané číslo), `text` (text odpovědi)                                                                           | Ne                              |
| `dialog_end`         | Rozhovor končí, poté co se provede jeho funkce `closes`                                                                                                                                                                               | `rdpl`, `dialog`, `node`                                                                                                                            | Ne                              |
| `environment_change` | Prostředí se v dimenzi zapne nebo vypne příkazem nebo ročním obdobím. Načtení uloženého světa ho nikdy nespustí                                                                                                                       | `rdpl`, `dimension`, `environment` (první prostředí, které se zapnulo, nebo prázdné), `entered` a `left` (seznamy jmen), `pos` (bod spawnu dimenze) | Ne                              |
| `dice_roll`          | Hod příkazem `/rdplserver game` nebo předmětem, který `rolls`, se oznámí po pravidlech karet                                                                                                                                          | `rdpl`, `pos`, `player` (žádný pro konzoli nebo příkazový blok), `what`, `total`                                                                    | Ne                              |
| `key_press`          | Hráč stiskne klávesu balíčku, poté co se spustí `runs` klávesy. `cooldown` klávesy se uplatní první, takže stisk uvnitř něj nespustí nic. Viz Soubory keybind                                                                         | `rdpl`, `player`, `keybind` (id klávesy)                                                                                                            | Ne                              |
| `stage_change`       | Fáze hráče se přidá nebo odebere příkazem, skriptem nebo jiným modem, u značek fází balíčku nebo u GameStages, pokud je přítomen. Spustí se jednou pro každou skutečnou změnu; přidání fáze, kterou hráč už má, nespustí nic          | `rdpl`, `player`, `stage` (jméno fáze), `change` (`"added"` nebo `"removed"`), `added` (`true` u přidané fáze)                                      | Ne                              |
| `air_click`          | Hráč levým tlačítkem klikne do prázdna: paže se zamává bez zásahu bloku i entity. Spustí se jen pro hlavní ruku, nikdy když tentýž tik zasáhl entitu nebo blok, nikdy když server najde blok v dosahu hráče a nikdy u diváka          | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                       | Ne                              |
| `claim_enter`        | Hráč vstoupí do claimu                                                                                                                                                                                                                | `rdpl`, `player`, `claim`                                                                                                                           | Ne                              |
| `claim_leave`        | Hráč opustí claim                                                                                                                                                                                                                     | `rdpl`, `player`, `claim`                                                                                                                           | Ne                              |
| `claim_denied`       | Claim zastaví hráče                                                                                                                                                                                                                   | `rdpl`, `player`, `claim`                                                                                                                           | Ne                              |
| `zone_denied`        | Pravidlo zóny zastaví hráče. Filtry: `zone`                                                                                                                                                                                           | `rdpl`, `player`, `zone`                                                                                                                            | Ne                              |
| `item_lock_hit`      | Zámek předmětu zastaví hráče. Filtry: `lock`                                                                                                                                                                                          | `rdpl`, `player`, `lock`, `item` (zamčený stack)                                                                                                    | Ne                              |
| `carry_pickup`       | Hráč zvedne blok, aby ho nesl                                                                                                                                                                                                         | `rdpl`, `player`, `item` (blok)                                                                                                                     | Ne                              |
| `carry_putdown`      | Hráč položí nesený blok                                                                                                                                                                                                               | `rdpl`, `player`, `item` (blok)                                                                                                                     | Ne                              |
| `soulbound_keep`     | Hráč si ponechá předmět vázaný na duši                                                                                                                                                                                                | `rdpl`, `player`, `slot`, `item`                                                                                                                    | Ne                              |
| `sleep_start`        | Hráč jde spát                                                                                                                                                                                                                         | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `sleep_end`          | Hráč se probudí                                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `first_join`         | Hráč se připojí poprvé                                                                                                                                                                                                                | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `data_change`        | Hodnota dat se změní. Filtry: `data`                                                                                                                                                                                                  | `rdpl`, `player`, `data`                                                                                                                            | Ne                              |
| `gate_spent`         | Brána je spotřebována. Filtry: `gate`                                                                                                                                                                                                 | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `biome_enter`        | Hráč vstoupí do biomu                                                                                                                                                                                                                 | `rdpl`, `player`, `biome`                                                                                                                           | Ne                              |
| `structure_enter`    | Hráč vstoupí do struktury                                                                                                                                                                                                             | `rdpl`, `player`, `structure`                                                                                                                       | Ne                              |
| `cave_region_enter`  | Hráč vstoupí do jeskynní oblasti                                                                                                                                                                                                      | `rdpl`, `player`, `region`                                                                                                                          | Ne                              |
| `portway_refused`    | Cesta portwayem je odmítnuta. Filtry: `portway`, `network`                                                                                                                                                                            | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                    | Ne                              |
| `portway_arrive`     | Hráč přijde portwayem. Filtry: `portway`, `network`                                                                                                                                                                                   | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                    | Ne                              |
| `turn_start`         | Tah začne, bez hráče. Filtry: `group`                                                                                                                                                                                                 | `rdpl`, `group`                                                                                                                                     | Ne                              |
| `turn_end`           | Tah skončí, bez hráče. Filtry: `group`                                                                                                                                                                                                | `rdpl`, `group`                                                                                                                                     | Ne                              |
| `season_change`      | Roční období se změní, bez hráče                                                                                                                                                                                                      | `rdpl`, `season`, `from`, `to`                                                                                                                      | Ne                              |
| `craft_denied`       | Hráči se zastaví craftění                                                                                                                                                                                                             | `rdpl`, `player`, `rule`, `output`                                                                                                                  | Ne                              |

Skript, jehož konečná hodnota je text `"cancel"`, zruší událost u událostí, které tabulka označuje. Výjimkou jsou `item_consume` a `item_pickup`: každá se spustí dvakrát, rozlišuje je `phase`. Záznam s `cancel` nebo `denyCancels` běží na `start` nebo `before`, každý další na `finish` nebo `after`, takže skript, který jen vrací `"cancel"`, tyto dvě neruší. Událost, kterou už zrušilo pravidlo zóny nebo jiný mod, se do skriptu nedostane. `entity_despawn` se nespustí u zabití, uvolnění chunku ani u `/kill`.

Každá událost, která má filtrační klíče, čte `dimension`, `biomes`, `caveRegions`, `structure`, `season` a `claim`, a také `team` a `rank`, když se může zapojit hráč nebo entita. Existují dvě výjimky:

- `level_tick`, `environment_change` a `season_change` čtou jen `dimension` a `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` a události `pack:` nečtou žádné.

`rank` přijímá klíč definice hodnosti, nebo seznam klíčů, a shoduje se, když entita, o kterou událost jde, nese jednu z těchto hodností. Klíč bez jmenného prostoru převezme jmenný prostor souboru balíčku, ve kterém je filtr. Události, jejichž entita nemá hodnost, se s filtrem `rank` nikdy neshodují. `rdpl.rank(entity)` dá skriptu stejný klíč jako text, nebo prázdný řetězec pro entitu bez hodnosti. Hodnost moba se losuje, když se připojí do světa, a `entity_spawn` běží až potom, takže `rdpl.rank(entity)` už ve skriptu `entity_spawn` odpovídá.

Když filtr obsahuje klíč, který událost nečte, záznam se přeskočí a log říká `the <event> event does not read the filter key '<key>', skipping the entry`.

Další k těmto událostem:

- `entity` bere id a druhy `#monster`, `#creature`, `#ambient`, `#water_creature` a `#skeleton`.
- V `loot_drop` je `entity` mob, který zemřel, a `item` je předmět, který drží jeho zabiják. V `entity_travel` je `entity` entita, která cestuje.
- `loot_roll` se spustí jednou pro každé losování tabulky kořisti, až po odebrání dropů vypnutých předmětů. Spustí se pro každou tabulku kořisti, včetně tabulky smrti moba, takže smrt moba spustí `loot_drop` i `loot_roll`. `entity` je mob, ke kterému tabulka patří, a u truhly je prázdná. `player` je hráč, který mob zabil nebo otevřel truhlu, a je prázdný, když losování nezpůsobil hráč, ale například násypka nebo příkaz. `pos` je pozice moba, jinak pozice hráče, jinak počátek světa.
- `table` a `targetType` přijímají jednu hodnotu, nebo seznam. `table` odpovídá celému id (`shrine:chests/vault`), nebo id bez jmenného prostoru (`chests/vault`). `targetType` je `chest` pro cestu začínající `chests/`, `block` pro `blocks/`, `entity` pro `entities/`, `fishing` pro `gameplay/fishing` a `other` pro každou jinou cestu.
- Skript `loot_roll` se znovu nespustí pro losování, které způsobí jeho vlastní příkazy.
- `player_tick` a `server_tick` běží každých 20 ticků, pokud `every` neříká jinak.
- `server_tick` běží jednou pro server, podle hodin overworldu, a nemá hráče.
- `detector_change` se spustí na konci světového ticku, až poté, co se změnil stav `powered` bloku. `state` je stav detektoru po překlopení a `powered` je nová hodnota. Nemá hráče a nelze ho zrušit, takže karta nebo dialog v `runs` potřebuje `runsFor` s hodnotou `everyone`, `dimension` nebo `claim`. Detektor položený vedle napájení nespustí událost pro napájení, které už měl.

Skript jednoho z nových druhů událostí, který selže nebo přeběhne časový limit, se vypne až do dalšího přenačtení a log říká `Script <name> is turned off until the next reload`. Skripty ostatních událostí běží dál.

Nové druhy:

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

- `map_reset` se spustí jednou, v overworldu, když reset mapy skončí; `swept` je počet entit, které reset odstranil. Nemá `entity` ani `player`.
- `gate_open` se spustí, když se brána pro hráče otevře, což se stane i tehdy, když ji otevře karta nebo příkaz; `gate` je klíč brány. `gate_unlock` se spustí ve stejný okamžik; `gate_refused` se spustí kdykoli brána hráče vrátí zpět, z portálu, portwaye nebo vylepšení kontejneru.
- `portal_lit` a `portal_travel` pojmenovávají portálový blok v `portal`, `portway_activate` a `portway_travel` portway blok v `portway` a jeho `network`; `portway_travel` také nastavuje `from` na portway, který cesta opouští, u předmětu prázdné, a `to` na ten, do kterého cestuje; `container_open` pojmenovává kontejnerový blok v `container`. Každý čte filtrovací klíče `dimension`, `entity`, `item`, `rank`, `biomes` a `caveRegions` plus klíč svého vlastního jména: `gate` pro `gate_open`, `gate_unlock` a `gate_refused`, `portal`, `portway` nebo `container`. Hodnota je id, holá cesta jako `ember_portal`, nebo seznam těchto.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` se spustí, když raketa předmětu s `firework` exploduje; `firework` je jméno předmětu a `pos` pozice bloku výbuchu. Nemá `player`.
- `card_show` se spustí poté, co pravidlo karty ukázalo hráči kartu; `card` je klíč pravidla.
- `board_move` se spustí poté, co je tah odehrán, a dříve, než se hra, kterou ukončí, uzavře; `from` a `to` jsou pole jako text, například `e2`, `player` je první online hráč, který drží stranu, jež táhla, a je prázdný, když táhl počítač. `board_end` se spustí, když je nastaven výsledek; nemá `player`. Oba nastavují `pos` na počáteční pozici desky.
- `bell_ring` se spustí na serveru těsně předtím, než zazvoní zvonový blok balíčku, ať na něj hráč klikl, projektil ho zasáhl, nebo ho napájel redstone. `pos` a `state` patří zvonu, `player` je hráč, který na něj klikl, a je prázdný u projektilu nebo redstonu, a `"cancel"` nechá zvon tichý. Čte filtr `block` i `dimension`.
- Zrušený `projectile_hit` nechá projektil letět dál: nezmizí, nezpůsobí zranění a nezapíchne se. Záznam běží jednou pro každou entitu nebo blok, kterým projektil proletí; pozdější ticky uvnitř téhož cíle se zruší, aniž by záznam znovu běžel. Silná zeď spustí záznam jednou pro každý blok, který projektil překříží.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` se spustí poté, co byla udělena odměna nebo ztráta srdcí a srdce byla použita; `reward` je `id` položky a `loss` je `true` u ztráty. Čte filtrovací klíče `dimension`, `entity`, `item`, `rank`, `biomes` a `caveRegions`, stejně jako `player_downed`, `player_revived` a `exposure_level`.
- `player_downed` se spustí po pravidlech karet pro hráče, který padl; `by` je entita, která ránu zasadila, prázdné, když žádná nebyla. `player_revived` se spustí poté, co spoluhráč oživil hráče; `by` je oživovatel.
- `exposure_level` se spustí po kartách, když se úroveň hráče v nebezpečí změní; `hazard` je název souboru nebezpečí, `from` a `to` jsou stará a nová úroveň a `0` znamená, že není vystaven. Nespustí se u prvního čtení po připojení hráče.
- `round_start` se spustí jednou, v overworldu, když se kolo otevře, před kartami `round_start`. `round_end` se spustí jednou, v overworldu, když skončí cíl kola, před kartami `round_end`; `objective` je jméno cíle a `winner` zobrazované jméno vítěze, prázdné, když kolo žádného nemá. Ani jeden nemá `entity` ani `player` a ani jeden nečte klíč filtru.
- `team_join` a `team_leave` se spustí po kartách `team_joined` a `team_left`, pro hráče, který je online; `team` je jméno týmu a `teamName` jméno, jakým se zobrazuje. Přechod z jednoho týmu do druhého spustí `team_leave` a potom `team_join`. `intro_done` se spustí, když hráč dokončí úvod do světa, jednou za každé zobrazení. Všechny tři čtou filtrovací klíče `dimension`, `entity`, `item`, `rank`, `biomes` a `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` se spustí pro každý hod, který pojmenovává, co se hodilo: `coin`, zápis jako `2d6`, kostka balíčku nebo balíček karet. `what` je toto jméno, se zápisem rozepsaným tak, jak ho čte klíč karty `roll`, a `total` je číslo, ke kterému hod došel (u balíčku karet je to pozice tažené karty v balíčku, počítaná od 1). Hody, které vybírají hráče, tým nebo vítěze rozhodnutí o remíze, se nespustí. Čte `dimension`, `entity`, `item` a `rank`.
- `order_done` se spustí, když je pracovní zakázka splněna, jednou pro každého hráče, kterého odměňuje, po vlastních odměnách zakázky; `sign` je slovo `sign` zakázky, prázdné, když žádné nemá.
- `player_logout` se spustí, když hráč opustí server. `player_respawn` se spustí poté, co se hráč znovu objevil nebo se vrátil z Endu.
- `player_death` se spustí, když hráč umře, a `entity_death`, když umře jakákoli jiná živá entita, oba před dropy. Mají `attacker` a `damageType` jako `entity_hurt`. `"cancel"` zastaví `entity_death`, přičemž `saveHealth` určuje zdraví, které entitě zůstane, a u `player_death` nic nedělá. `entity` je ta, která zemřela.
- `block_interact` se spustí na serveru, když hráč pravým kliknutím klikne na blok, jednou za každou ruku. Má `state`, `facing` (kliknutá strana jako text) a `hand`, a `"cancel"` klik zastaví. Čte filtr `block` i `dimension`, `entity` a `item`.
- `entity_hurt` dostává také `hurt`. `hurt.getAmount()` je poškození a `hurt.setAmount(value)` ho nahradí číslem nula nebo větším. Obojí je poškození před brněním, takže brnění a kouzla stále snižují to, co entita nakonec vezme; nula zruší poškození zásahu.
- `loot_drop` vyprázdní všechny dropy moba, když skript vrátí `"cancel"`.
- `block_break` dostává `drops`, objekt s `drops.clear()`, který odstraní všechny dropy bloku, a `drops.add(item, count)`, který přidá stack, nejvýše 32 na jedno rozbití. Mění dropy jen tehdy, když blok dropuje předměty a rozbití není zrušeno.

`drops` v `loot_drop` je seznam toho, co mob upustí. `drops.size()` vrátí počet stacků, `drops.stack(index)` je stack na daném indexu, `drops.remove(index)` jeden vyjme, `drops.clear()` vyjme všechny a `drops.add(item, count)` přidá stack, který se objeví tam, kde mob zemřel. Skript smí přidat nejvýš 32 stacků na jednu smrt. Přidání dalších skript zastaví s hláškou `A loot_drop script can add at most 32 stacks`, a neznámý předmět nebo počet menší než 1 ho zastaví s `Unknown item`, stejně jako jakákoli chyba skriptu.

`drops` v `loot_roll` je seznam, který tabulka losovala, a má stejné metody. Limit 32 stacků platí na jedno losování a chyba zní `A loot_roll script can add at most 32 stacks`.

`mod_event` umožní skriptu naslouchat události jiného modu, nebo některé z událostí samotné hry, podle názvu její třídy. Úplný název třídy uveď v `class`. Záznam se ignoruje a log to hlásí v těchto případech:

- `class` chybí: `a mod_event needs a class`.
- Taková třída neexistuje: `the class <name> was not found`.
- Třída není událost, kterou lze sledovat: `the class <name> is not a Forge event`.
- `bus` nezná žádnou sběrnici: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- Třída je abstraktní a `subclasses` není `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge posílá většinu událostí na sběrnici `forge`, která je výchozí. Některé události generování světa z `net.minecraftforge.event.terraingen` jdou na vlastní sběrnice. Na `terrain_gen` jsou `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` a `BiomeEvent$CreateDecorator`. Na `ore_gen` jsou `OreGenEvent$Pre`, `OreGenEvent$Post` a `OreGenEvent$GenerateMinable`. Ostatní události toho balíku, jako `PopulateChunkEvent$Pre` a `DecorateBiomeEvent$Post`, zůstávají na `forge`. Záznam, jehož třída jde na jinou sběrnici, než je jeho `bus`, se ponechá a log varuje `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Každý ponechaný záznam zapíše řádek `mod_event hears <name> on the <bus> bus`, takže log ukazuje, co který záznam sleduje.

Počítá se jen přesně tato třída, pokud `subclasses` není `true`. S ním spustí skript i událost jakékoli třídy, která `class` rozšiřuje, a řádek v logu končí `, and every event that extends it`. Skript běží jen na vlákně serveru, ve světě entity nebo události, a když událost nemá ani jedno, v overworldu. Událost stejné třídy, kterou způsobí sám skript, ho znovu nespustí. Skript dostane `rdpl`, `event` (objekt události) a `player` (hráč, o kterého událost jde, nebo `null`). U aktualizace kovadliny (`net.minecraftforge.event.AnvilUpdateEvent`) je to hráč u kovadliny a skript běží v dimenzi toho hráče. U události úrovně kouzel (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) skript běží v dimenzi stolu, `pos` je stůl a `player` je nejbližší hráč do 8 bloků od něj, nebo `null`. `filter` u `mod_event` přijímá `dimension` a `rank` pro entitu, o kterou událost jde. `every` a ostatní klíče fungují jako u každé události. Výsledek `"cancel"` zruší událost, pokud ji lze zrušit.

#### Háčky mimo sběrnici zavaděče

Některé mody mají vlastní sběrnici událostí a do Forge nic neposílají. Záznam `mod_event` s `hook` místo `class` zaregistruje jednoho posluchače na této sběrnici, přes metodu, kterou mod k tomu nabízí, a skript spustí pokaždé, když mod posluchače zavolá.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Klíč     | Povinné | Hodnota | Co dělá                                                                                                                                                   |
| -------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | ano     | text    | Úplný název třídy, která drží metodu, nebo třídy, která drží `field`                                                                                      |
| `field`  | ne      | text    | Statické pole `class`, jehož hodnota je objekt, na kterém se metoda volá. Když je metoda statická, vynech ho                                              |
| `method` | ano     | text    | Metoda, která přijímá posluchače. Musí brát přesně jeden parametr a ten parametr musí být rozhraní. Jedno z několika přetížení uveď jako `register(Type)` |

Záznam bere `hook` nebo `class`, nikdy obojí, a `hook` se čte jen u `mod_event`. `every`, `filter` s `dimension` a `rank` a ostatní klíče fungují jako u každého `mod_event`. Skript dostane `args`, seznam argumentů, které mod předal posluchači, a `rdpl`. Dostane také `player`, když je jedním z argumentů hráč. Výsledek `"cancel"` se modu vrátí jen tehdy, když metoda posluchače vrací logickou hodnotu.

Když mod volá posluchače na vlákně serveru, skript se spustí hned. Volání z hlavního vlákna klienta se zahodí. Volání z jakéhokoli jiného vlákna, zatímco běží server, se uloží do fronty na 256 míst, kterou příští tik serveru spustí, a mod hned dostane zpět nulovou hodnotu. Když je fronta plná, nová volání se zahodí. Když server neběží, volání se zahodí.

Třída, která ještě není načtená, nebo pole, které před startem serveru nemá hodnotu, není chyba: záznam počká a zkusí se znovu, až server nastartuje. Při reloadu po startu serveru se stejný případ odmítne hned. Reload nezaregistruje druhého posluchače pro háček, který už jednoho má.

| Případ                               | Řádek                                                                                                       |
| ------------------------------------ | ----------------------------------------------------------------------------------------------------------- |
| Není připraveno před startem serveru | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                     |
| Posluchač zaregistrován, jen poprvé  | `<id>: mod_event hook registered one listener through <key>`                                                |
| Záznam načten, při každém načtení    | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                |
| Třída chybí                          | `<id>: hook class <class> was not found, ignoring it`                                                       |
| Pole chybí                           | `<id>: hook field <field> was not found in <class>, ignoring it`                                            |
| Pole nejde přečíst                   | `<id>: hook field <field> could not be read: <error>, ignoring it`                                          |
| Pole je prázdné                      | `<id>: hook field <field> of <class> has no value, ignoring it`                                             |
| Metoda chybí                         | `<id>: hook method <method> was not found in <class>, ignoring it`                                          |
| Několik přetížení                    | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`          |
| Není statická a pole není uvedeno    | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                         |
| Špatný počet parametrů               | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                     |
| Parametr není rozhraní               | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                 |
| Volání modu selhalo                  | `<id>: the mod_event hook call <key> failed: <error>`                                                       |
| `hook` u jiného druhu události       | `<id>: hook is only read for a mod_event, ignoring the entry`                                               |
| `hook` a `class` najednou            | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                          |
| Chybí `class` nebo `method`          | `<id>: a hook needs a class and a method, ignoring it`                                                      |
| Fronta je plná                       | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, jednou za nápor |

V těchto řádcích je `<id>` jmenný prostor balíčku a soubor záznamu, `<key>` je třída, pole, pokud nějaké je, a metoda zapsaná jako `class.field#method`, například `mymod.api.MyBus.INSTANCE#register`.

#### Zprávy od klienta

Klientský skript posílá serveru zprávu voláním `rdpl.send(name, values)` a záznam události skriptu se jménem `pack:<name>` s `"from": "client"` ji přijme. Server poslouchá jen to, co záznam přijímá.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

Na klientovi `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` ji odešle. Jméno je `<namespace>:<path>` malými písmeny a `event` záznamu je `pack:` a toto jméno.

| Klíč      | Povinné         | Hodnota                | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                        |
| --------- | --------------- | ---------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | ne              | `server` nebo `client` | `server` | `client` způsobí, že záznam slyší zprávy od klientů, a jen je: událost `pack:`, kterou vyšle serverový skript, se k němu nedostane. Čte se jen u události `pack:`. Jiná hodnota se zapíše do logu a záznam se ignoruje                                                                                                                                         |
| `accepts` | `from` `client` | objekt                 | žádné    | Hodnoty, které zpráva smí obsahovat, jedno pravidlo na jméno. Seznam jsou povolené texty nebo čísla. `{ "min": 1, "max": 5 }` je číslo v tom rozsahu. `{ "length": 40 }` je text nejvýše o tolika znacích. Každá pojmenovaná hodnota tam musí být a každá jiná hodnota zahodí celou zprávu. Čte se jen u záznamu s `from` `client`, bez něj se záznam ignoruje |
| `every`   | ne              | celé číslo ticků       | `1`      | U záznamu s `from` `client` nejkratší čas mezi dvěma zprávami téhož jména od jednoho hráče. Zpráva dřív se zahodí a nic se nezapíše do logu                                                                                                                                                                                                                    |

Skript záznamu běží na serveru pro odesílajícího hráče. Dostane `rdpl`, `player`, `pos` (blok, ve kterém hráč stojí) a `message`, objekt s ověřenými hodnotami. Nikdy se nerozbalí do ostatních jmen, takže klient nemůže přepsat `rdpl` nebo `player`. `runs`, `when`, `cancel` a `deny` záznamu fungují jako u každého záznamu.

Zpráva drží plochý objekt textů, čísel a `true` nebo `false`, nejvýš 2048 bajtů JSON, pod jménem nejvýš 96 znaků. `rdpl.send` odmítne špatné jméno, vnořenou hodnotu nebo příliš mnoho textu jako chybu skriptu a nic neodešle. Server zahodí zprávu bez odpovídajícího záznamu, takovou, kterou neprojdou pravidla `accepts`, nebo zprávu poškozenou či příliš velkou. Zahození se zapíše do logu jednou za jméno a důvod, až do dalšího přenačtení:

`Client message '<name>' from <player> dropped: <reason>`

kde důvod je `no entry`, `not accepted` nebo `malformed`. Záznam s neznámou hodnotou `from`, `from` `client` bez `accepts`, nebo jméno, které není `pack:`, případně `accepts` u záznamu, který není `from` `client`, se zapíše do logu a ignoruje. Špatné pravidlo v `accepts` ignoruje také záznam.

### Soubory keybind

`<namespace>/keybinds/*.json` (klient RDPL)

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Každý soubor deklaruje jednu klávesu. Klient ji přidá do nastavení ovládání pod její `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Když hráč klávesu stiskne, klient posílá serveru jen id keybindu. Server pak spustí `runs` pro tohoto hráče, pokud nějaké je, a spustí každý záznam skriptu `key_press` pro keybind. Obojí čeká na `cooldown`, počítaný v tickách, a kontroluje se na klientu i na serveru. Klient umí říct jen to, která deklarovaná klávesa byla stisknuta, takže keybind nepotřebuje klientský skript ani seznam přijímaných hodnot.

Id keybindu je jeho jmenný prostor a název souboru bez `.json`, například `mypack:board`. Záznam `key_press` ho pojmenuje klíčem filtru `keybind`.

`command` dá vanilla klientům stejnou akci přes příkaz balíčku: jeho spuštění dělá totéž co stisk, se stejným cooldownem, stejnou funkcí a stejným záznamem `key_press`.

Keybind je funkce klienta RDPL, stejně jako textura, takže vanilla klient klávesu nedostane. Na 1.12.2 se keybind přidaný přenačtením prostředků objeví bez restartu.

| Klíč       | Povinné | Hodnota               | Výchozí | Co dělá                                                                                                                                                                                                                                   |
| ---------- | ------- | --------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | ano     | název klávesy         | žádný   | Klávesa, kterou zná hra, například `key.keyboard.g`. Neznámý název se zapíše do logu a klávesa se nezaregistruje                                                                                                                          |
| `name`     | ano     | text                  | žádný   | Popisek v nastavení ovládání. Jazykový klíč, například `key.mypack.board`, se tam přeloží, prostý text se ukáže tak, jak je napsán. Název s dvojtečkou, nebo název, který jiný keybind už používá, se zapíše do logu a soubor se ignoruje |
| `category` | ne      | text                  | `RDPL`  | Skupina, pod kterou klávesa v nastavení ovládání spadá                                                                                                                                                                                    |
| `runs`     | ne      | text                  | žádný   | Spustí se pro hráče při stisku, ve tvarech, které bere `runs` události skriptu: funkce, `card:<id>`, `dialog:<id>` nebo `command:<řádek>`                                                                                                 |
| `cooldown` | ne      | celé číslo, ticky     | `0`     | Nejkratší čas mezi dvěma stisky této klávesy. Hodnota pod `0` se počítá jako `0`                                                                                                                                                          |
| `command`  | ne      | název z malých písmen | žádný   | Příkaz balíčku s tímto názvem, složený z malých písmen, číslic a podtržítek. Potřebuje `runs`, které je funkce. Jinak se příkaz zapíše do logu a zahodí, keybind ale funguje dál                                                          |
| `when`     | ne      | objekt                | žádný   | Podmínky, které bere každý jiný soubor, jako `when` v dialogu, kontrolované na klientu před odesláním stisku. Bere také `script` nebo `scriptFile` s pravdivým výsledkem                                                                  |
| `requires` | ne      | seznam řetězců        | žádný   | Id modů, jmenné prostory balíčku nebo možnosti `config:`, které musejí být přítomny, jako v každé definici                                                                                                                                |

Soubor bez `key` nebo bez `name` se zapíše do logu a ignoruje.

`when` nebo `script`, který vrátí nepravdivý výsledek, se kontroluje na klientu před odesláním stisku, a nesplněná podmínka nic neodešle. `when` s klíčem jen pro server způsobí, že se celý soubor ignoruje. Přenačtení s pozměněnou výchozí klávesou nebo kategorií zachová hráčovo vlastní přiřazení. Přejmenovaná nebo odstraněná klávesa zůstane v seznamu, ale nic nedělá, dokud se nerestartuje. Duplicitní `name` se odmítne s chybou.

### Soubory jmen módů

`<namespace>/mod_names/*.json` (klient RDPL)

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Každý soubor přejmenuje jeden načtený mod: jeho položku v seznamu módů Forge a řádek jména módu, který JEI a HWYLA ukazují v popiscích předmětů, čte se z téhož jména.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Klíč          | Povinné      | Hodnota        | Výchozí | Co dělá                                                                                                    |
| ------------- | ------------ | -------------- | ------- | ---------------------------------------------------------------------------------------------------------- |
| `mod`         | ano          | id módu        | žádný   | Mod, který se přejmenuje. Soubor bez `mod` se zaloguje a přeskočí                                          |
| `name`        | jeden z obou | text           | žádný   | Nové jméno módu                                                                                            |
| `description` | jeden z obou | text           | žádný   | Nový popis módu v seznamu módů                                                                             |
| `requires`    | ne           | seznam řetězců | žádný   | Id módů, jmenné prostory balíčku nebo možnosti `config:`, které musejí být přítomny, jako u každé definice |

Soubor musí mít alespoň jedno z `name` a `description`. Mod, který není načten, se přeskočí s řádkem v logu; když dva soubory pojmenují stejný mod, pozdější nahradí dřívější. Soubory jmen módů jsou funkce klienta RDPL, takže jsou vypnuty, když je v konfiguraci serveru zapnutá možnost `vanillaClients`.

### Soubory HUD

`<namespace>/hud/*.json` (klient RDPL)

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Každý soubor kreslí na HUD ve hře jednu řadu částí. Klient ji kreslí ze synchronizovaných hodnot, které server posílá, takže serverový skript, který synchronizovanou hodnotu nastaví, pohne ukazatelem. Pro ni na klientu neběží žádný skript, pokud část není typu `script`, viz [Skripty HUD](#skripty-hud).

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

Části leží v jedné řadě, zleva doprava, s malou mezerou mezi nimi. `line` v řadě nezabere žádné místo. `x` a `y` každé části ji posunou od jejího místa. `offset` celého souboru posune celou řadu od jejího ukotvení. Část, která nejde použít, se zapíše do logu a přeskočí, a soubor bez jediné použitelné části se zapíše do logu a ignoruje.

V `value` a `max` je `{name}`, které tvoří celou hodnotu, synchronizované číslo s tímto jménem. V `text` se `{name}` nahradí synchronizovanou hodnotou a `{name|fallback}` ukáže záložní text, dokud není nic nastaveno.

Tyto hodnoty jsou vestavěné a část je čte podle jména v `value`, `max` a `text` jako synchronizovanou hodnotu. Kontroly `show` v souboru je nevidí:

| Název           | Hodnota                                                                                                            |
| --------------- | ------------------------------------------------------------------------------------------------------------------ |
| `weight`        | Nesená váha podle pravidla vah předmětů, tak jak ji počítá ukazatel váhy                                           |
| `weight_max`    | Limit váhy hráče, včetně bonusů                                                                                    |
| `season`        | Jméno aktuálního ročního období jako text                                                                          |
| `day`           | Počet dnů světa                                                                                                    |
| `hunger`        | Úroveň jídla hráče, od 0 do 20                                                                                     |
| `screen_width`  | Šířka obrazovky v pixelech měřítka GUI                                                                             |
| `screen_height` | Výška obrazovky v pixelech měřítka GUI                                                                             |
| `mouse_x`       | Vodorovná poloha myši v pixelech měřítka GUI. Když není otevřená žádná obrazovka, myš čte střed obrazovky          |
| `mouse_y`       | Svislá poloha myši v pixelech měřítka GUI, počítaná shora. Když není otevřená žádná obrazovka, čte střed obrazovky |

Synchronizovaná hodnota stejného jména se nikdy neukáže: vestavěná vyhrává.

Klíče souboru:

| Klíč       | Povinné | Hodnota                                                                                                | Výchozí        | Co dělá                                                                                 |
| ---------- | ------- | ------------------------------------------------------------------------------------------------------ | -------------- | --------------------------------------------------------------------------------------- |
| `requires` | ne      | seznam řetězců                                                                                         | žádný          | Id modů, jmenné prostory nebo možnosti `config:`, které musejí být přítomny             |
| `anchor`   | ne      | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` nebo `bottom_right` | `top_left`     | Kde řádek na obrazovce stojí. Jiná hodnota se zapíše do logu a soubor se ignoruje       |
| `offset`   | ne      | `[x, y]`, dvě celá čísla                                                                               | `[0, 0]`       | Posune řádek od ukotvení, v pixelech. Jiný počet se zapíše do logu a soubor se ignoruje |
| `show`     | ne      | objekt                                                                                                 | vždy zobrazeno | Kdy se řádek zobrazí, s klíči zobrazení níže                                            |
| `parts`    | ano     | seznam objektů                                                                                         | žádný          | Části, kreslené zleva doprava. Klíče částí níže                                         |

Klíče zobrazení. Bez `show` je řádek vždy zobrazen a každý klíč se testuje při kreslení řádku:

| Klíč       | Povinné | Hodnota                                   | Výchozí | Co dělá                                                                                                                                                                                               |
| ---------- | ------- | ----------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | ne      | název synchronizované hodnoty             | žádný   | Synchronizovaná hodnota, kterou testují klíče níže. Bez `synced` neotestují nic                                                                                                                       |
| `is`       | ne      | text, číslo nebo true/false               | žádný   | S `synced`: hodnota se musí rovnat této                                                                                                                                                               |
| `isNot`    | ne      | text, číslo nebo true/false               | žádný   | S `synced`: hodnota se nesmí rovnat této                                                                                                                                                              |
| `atLeast`  | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, rovné nebo nad touto hodnotou                                                                                                                                     |
| `atMost`   | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, rovné nebo pod touto hodnotou                                                                                                                                     |
| `above`    | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, ostře nad touto hodnotou                                                                                                                                          |
| `below`    | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, ostře pod touto hodnotou                                                                                                                                          |
| `set`      | ne      | logická hodnota                           | `true`  | S `synced`: `true` potřebuje, aby hodnota byla nastavena, i výchozí. `false` ukáže řádek jen tehdy, když hodnota není nastavena                                                                       |
| `data`     | ne      | jedna kontrola, nebo seznam jich          | žádný   | Kontroly jako v sekci synchronizovaných dat, každá musí platit                                                                                                                                        |
| `stage`    | ne      | název fáze, nebo seznam                   | žádný   | Ukáže se jen tehdy, když klient drží všechny uvedené fáze                                                                                                                                             |
| `notStage` | ne      | název fáze, nebo seznam                   | žádný   | Skryje se, když klient drží některou z uvedených fází                                                                                                                                                 |
| `holds`    | ne      | id předmětu, tag `#`, nebo `*`            | žádný   | Ukáže se jen tehdy, když hlavní nebo vedlejší ruka drží odpovídající předmět                                                                                                                          |
| `screen`   | ne      | `none`, `any`, nebo název třídy obrazovky | any     | `none` ukáže jen tehdy, když není otevřená žádná obrazovka, `any` jen tehdy, když nějaká otevřená je. Název třídy, například `GuiInventory`, odpovídá té obrazovce bez ohledu na velká a malá písmena |
| `when`     | ne      | objekt                                    | žádný   | Podmínky jako v [Události klienta](#události-klienta). Klíč jen pro server zaloguje jednu chybu a ignoruje se, ostatní klíče se počítají dál                                                          |

Klíče části. Každá část bere `type` (povinné), `x`, `y` (celá čísla, výchozí `0`) a `alpha` (0 až 1, výchozí `1`):

| Klíč        | Použito u                             | Hodnota                                                                      | Výchozí                                                      | Co dělá                                                                                                                     |
| ----------- | ------------------------------------- | ---------------------------------------------------------------------------- | ------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------- |
| `type`      | každé části                           | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` nebo `script` | žádný                                                        | Která část se kreslí. Jiná hodnota se zapíše do logu a část se přeskočí. Část `script` bere také `script` nebo `scriptFile` |
| `text`      | `text`                                | text s `{name}` nebo `{name\|fallback}`                                      | prázdné                                                      | Vykreslený text. Jeho šířka se měří podle textu                                                                             |
| `texture`   | `icon` povinné, `rectangle` nepovinné | cesta k textuře, `namespace:path`                                            | žádný                                                        | Vykreslený obrázek. Ikona bez textury se zapíše do logu a přeskočí. Obdélník s texturou místo barvy vykreslí obrázek        |
| `item`      | `item` povinné                        | id předmětu                                                                  | žádný                                                        | Vykreslený předmět. Část bez předmětu se zapíše do logu a přeskočí                                                          |
| `value`     | `bar`                                 | číslo, nebo `{name}` pro synchronizované číslo                               | `0`                                                          | Jak plný je ukazatel vůči `max`                                                                                             |
| `max`       | `bar`                                 | číslo, nebo `{name}` pro synchronizované číslo                               | `100`                                                        | Hodnota, která ukazatel naplní                                                                                              |
| `color`     | `bar`, `rectangle`, `line`            | hex barva                                                                    | `#FFFFFF`                                                    | Výplň ukazatele, barva obdélníku, nebo barva čáry                                                                           |
| `back`      | `bar`                                 | hex barva                                                                    | `#000000`                                                    | Pozadí za ukazatelem                                                                                                        |
| `from`      | `gradient`                            | hex barva                                                                    | `#FFFFFF`                                                    | Počáteční barva přechodu                                                                                                    |
| `to`        | `gradient`; `line` povinné            | hex barva pro přechod; `[x, y]` pro čáru                                     | `#000000` pro přechod                                        | U čáry koncový bod, vzhledem k místu části                                                                                  |
| `direction` | `gradient`                            | `vertical` nebo `horizontal`                                                 | `vertical`                                                   | Směr přechodu. Jiná hodnota se čte jako `vertical`                                                                          |
| `width`     | každá část kromě textu                | celé číslo pixelů                                                            | ukazatel `80`; ikona, item, obdélník, přechod `16`; čára `1` | Šířka části                                                                                                                 |
| `height`    | každá část kromě textu a čáry         | celé číslo pixelů                                                            | ukazatel `8`; ostatní `16`                                   | Výška části                                                                                                                 |

Hex barva se píše stejně jako jinde v definicích, s `#` na začátku nebo bez něj.

### Události klienta

`assets/<namespace>/scripts/client/*.json` (klient RDPL)

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Událost klienta běží na klientu. Každý záznam pojmenuje druh události a alespoň jednu akci: zobrazit nebo skrýt prvky HUD, přehrát zvuk, přidat řádek ladění, nastavit barvu zvýraznění bloku, nebo spustit skript. Záznam bez nich se zapíše do logu a ignoruje. Událost klienta nemá `runs` ani `cooldown` a sama o sobě nic neposílá serveru; pro stisk použij keybind a pro zprávu `rdpl.send` ze skriptu.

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

| Druh              | Spustí se                                                                                                                     |
| ----------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Jednou, na prvním ticku klienta po startu hry. Nemá hráče, takže záznam s `when` nikdy neběží                                 |
| `client_login`    | Pokaždé, když se klient připojí do světa                                                                                      |
| `client_logout`   | Když klient opustí svět. Nemá hráče, takže záznam s `when` nikdy neběží                                                       |
| `client_tick`     | Každých `every` klientských ticků, pro hráče. `every` je výchozí `20` a musí být alespoň `1`                                  |
| `debug_text`      | Pokaždé, když se sestaví obrazovka F3, dokud se ukazují ladicí informace. Jeho `line` se přidá vlevo, nebo vpravo, při `side` |
| `block_highlight` | Pokaždé, když se má kreslit obrys bloku. Záznam nakreslí krabici ve své `color` s `alpha` místo vanilla obrysu                |
| `tooltip`         | Pokaždé, když se sestavuje popisek předmětu, až po řádcích popisku balíčku. Běží jen jeho skript                              |
| `screen_open`     | Před otevřením obrazovky, nikdy pro obrazovku, která se zavírá. `"cancel"` zabrání otevření obrazovky                         |
| `key_press`       | Když se stiskne klávesa souboru keybind, tak jak ji slyší server. Záznam ji jmenuje v `key`                                   |
| `client_event`    | Když se na klientu pošle událost Forge třídy z `class`, zatímco je hráč ve hře                                                |

`hud_draw` není druh sám o sobě: je to část skriptu souboru HUD, viz [Skripty HUD](#skripty-hud). `screen_close` se při načtení odmítne s hláškou `not available on this version yet`.

Událost klienta bere `filter` s `dimension`. Událost `tooltip` přidá `item` a `food`, `block_highlight` přidá `block`, `item` a `food`. `every` počítá jen u `client_tick`; u jakéhokoli jiného druhu se zapíše do logu a ignoruje.

Klíče události klienta:

| Klíč         | Povinné                | Hodnota                                          | Výchozí   | Co dělá                                                                                                              |
| ------------ | ---------------------- | ------------------------------------------------ | --------- | -------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ne                     | seznam řetězců                                   | žádný     | Id modů, jmenné prostory nebo možnosti `config:`, které musejí být přítomny                                          |
| `event`      | ano                    | jeden z druhů výše                               | žádný     | Druh události. Neznámý nebo chybějící druh se zapíše do logu a záznam se ignoruje                                    |
| `every`      | ne                     | celé číslo ticků, alespoň 1                      | `20`      | Klientské ticky mezi běhy, jen pro `client_tick`                                                                     |
| `filter`     | ne                     | objekt                                           | všechny   | Klíče filtru výše                                                                                                    |
| `when`       | ne                     | objekt                                           | žádný     | Podmínky, které klient umí otestovat. Klíč, který nedokáže přečíst, odmítne záznam a log jeho jméno uvede (viz níže) |
| `show`       | ne                     | seznam id souborů HUD                            | žádný     | Znovu ukáže tyto prvky HUD, například `mypack:mana`                                                                  |
| `hide`       | ne                     | seznam id souborů HUD                            | žádný     | Skryje tyto prvky HUD, dokud neproběhne `show` pro stejné id                                                         |
| `sound`      | ne                     | id zvukové události                              | žádný     | Přehraje tento zvuk. Neregistrované id se zapíše do logu jednou a nic nehraje                                        |
| `volume`     | ne                     | číslo                                            | `1.0`     | Hlasitost zvuku                                                                                                      |
| `pitch`      | ne                     | číslo                                            | `1.0`     | Výška zvuku                                                                                                          |
| `line`       | `debug_text` povinné   | text s `{name}` zástupnými znaky                 | žádný     | Přidaný řádek F3. Povoleno jen u `debug_text`, a tam povinné                                                         |
| `side`       | ne                     | `left` nebo `right`                              | `left`    | Který sloupec F3 řádek dostane. Jen pro `debug_text`                                                                 |
| `color`      | ne                     | hex barva                                        | `#000000` | Barva krabice. Jen pro `block_highlight`                                                                             |
| `alpha`      | ne                     | číslo od 0 do 1                                  | `0.4`     | Průhlednost krabice. Jen pro `block_highlight`                                                                       |
| `script`     | ne                     | text                                             | žádný     | Vložený JavaScript ke spuštění, viz [Klientské skripty](#klientské-skripty). Ne s `scriptFile`                       |
| `scriptFile` | ne                     | cesta                                            | žádný     | Cesta pod `scripts/` ve stejném jmenném prostoru, končící `.js`                                                      |
| `key`        | `key_press` povinné    | id keybindu                                      | žádný     | Keybind, který záznam poslouchá, například `mypack:board`. Jen pro `key_press`                                       |
| `class`      | `client_event` povinné | text                                             | žádný     | Celý název třídy události, která se poslouchá, jako u `mod_event`. Jen pro `client_event`                            |
| `priority`   | ne                     | `highest`, `high`, `normal`, `low` nebo `lowest` | `low`     | Priorita, na které se událost poslouchá. Jen pro `client_event`                                                      |
| `bus`        | ne                     | `forge`, `terrain_gen` nebo `ore_gen`            | `forge`   | Sběrnice událostí, na kterou se třída posílá. Jen pro `client_event`                                                 |
| `subclasses` | ne                     | logická hodnota                                  | `false`   | `true` spustí záznam také pro každou třídu události, která rozšiřuje `class`. Jen pro `client_event`                 |

Klient umí testovat biomy, `dimension`, klíče hodin, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, značky stage, `team`, `notTeam`, `anyTeam` a `dietAtLeast`. Neumí testovat `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` ani `objective` s `scoreAtLeast`, `luckAtLeast` nebo `luckAtMost`, a záznam, který některý použije, se přeskočí s chybou. Takový záznam se zapíše do logu jako `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Ostatní klíče `when` používej stejně jako na serveru. Záznam s `when` obsahujícím `script` se také odmítne: `a client event cannot use a when script, ignoring the entry`.

#### Klientské skripty

Záznam klienta s `script` nebo `scriptFile` ho spustí na vlákně klienta pokaždé, když se událost spustí, poté co projdou jeho `filter` a `when`. Skript dostane klientský [objekt rdpl](#klientský-objekt-rdpl), `player` (u některých míst `null`) a hodnoty svého druhu:

| Druh                                                           | Skript navíc dostane                                                                                                                             | Výsledek `"cancel"`                                                               |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nic dalšího. `client_start` a `client_logout` nemají hráče, takže `player` je `null`                                                             | Přeskočí vlastní `show`, `hide` a `sound` záznamu                                 |
| `tooltip`                                                      | `item` (zásobník), `lines` (řádky popisku jako seznam, který skript upravuje na místě), `advanced` (true při F3+H). `filter.item` vybírá předmět | Nic                                                                               |
| `screen_open`                                                  | `screen` (krátké jméno třídy nové obrazovky, například `GuiInventory`) a `title` (jméno kontejneru u obrazovky kontejneru, jinak prázdné)        | Obrazovka se neotevře a pozdější záznamy neběží                                   |
| `key_press`                                                    | `key` (id keybindu)                                                                                                                              | Přeskočí vlastní `show`, `hide` a `sound`                                         |
| `debug_text`                                                   | `left` a `right`, seznamy řádků, které balíček přidá do sloupců F3. Obsahují jen vlastní řádky balíčku, nejdřív řádky `line`, i pod BetterF3     | Nic                                                                               |
| `block_highlight`                                              | `pos` a `state` prohlíženého bloku                                                                                                               | Skryje krabici. Bez toho zůstane krabice, kterou by záznam nakreslil tak jako tak |
| `client_event`                                                 | `event`, objekt události. Záznam se přeskočí, dokud není hráč                                                                                    | Zruší událost, pokud ji lze zrušit                                                |

Skript se záznamem `show`, `hide` nebo `sound` běží první a tyto akce následují, pokud nevrátil `"cancel"`.

#### Skripty HUD

Část souboru HUD typu `script` kreslí kódem. `show` řádku pořád rozhoduje, zda se kreslí, a část `script` nezabírá v řádku místo.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Část `script` bere `script` nebo `scriptFile`. Záznam `hud_draw` v `scripts/client` se při načtení odmítne. Skript dostane `width` a `height` (velikost obrazovky) a `draw`, které funguje jen během toho běhu a po něm je chybou skriptu:

| Volání                                                   | Co kreslí                                                       |
| -------------------------------------------------------- | --------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | Text na tom místě, v hex barvě                                  |
| `draw.bar(x, y, width, height, value, max, color, back)` | Ukazatel naplněný `value` z `max` v `color`, nad pozadím `back` |
| `draw.icon(texture, x, y, width, height)`                | Obrázek z cesty textury, `namespace:path`                       |
| `draw.item(item, x, y)`                                  | Předmět daného id, 16 pixelů                                    |
| `draw.rect(x, y, width, height, color, alpha)`           | Vyplněný obdélník, s `alpha` od 0 do 1                          |

Volání jdou v pořadí, takže pozdější překreslí dřívější. `x` a `y` jsou pixely od levého horního rohu obrazovky, ne od `anchor` souboru.

### Skripty registrů

`<namespace>/scripts/registries/*.json`

Název souboru si zvolíte sami, čte se jen složka a několik souborů se sčítá. Skript registrů přidá objekty do herního registru během načítání hry, což balíček jinak neumí. Potřebuje kategorii `content` s `load` zapnutým a `vanillaClients` vypnutým, stejně jako bloky a předměty.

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

| Klíč         | Povinné         | Hodnota        | Výchozí | Co dělá                                                                                                                    |
| ------------ | --------------- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ne              | seznam řetězců | žádné   | Id modů, jmenné prostory balíčků nebo možnosti `config:`, které musí být přítomny, stejně jako v jakékoli definici         |
| `registry`   | ano             | název registru | žádný   | Registr, do kterého se přidává, pojmenovaný jako ho pojmenovává Forge, například `minecraft:items` nebo `minecraft:blocks` |
| `script`     | jedno z dvojice | text           | žádný   | Vložený JavaScript ke spuštění                                                                                             |
| `scriptFile` | jedno z dvojice | cesta          | žádná   | Cesta pod `scripts/` ve stejném jmenném prostoru, končící na `.js`                                                         |

Skript běží jednou, když se ten registr otevře pro registraci, až poté, co se zaregistrovaly všechny mody. Dostane dvě věci:

- `registry` má jednu metodu, `register(name, object)`, která přidá `object` pod `name`.
- `java(className)` vrátí třídu Javy podle úplného názvu, takže skript může objekt postavit. Dostane ho každý druh skriptu, ne jen skripty registrů. Třída, která neexistuje, selže s `The class <name> was not found`.

Skript nedostane `rdpl`, protože svět ještě neexistuje.

`register` zaloguje hlášení a objekt nezaregistruje, ale skript běží dál, v těchto případech:

- Objekt není druhu, který registr drží: `is not a <type>, not registering it`.
- Jméno není v jmenném prostoru balíčku: `is not in the pack namespace <namespace>, not registering it`.
- Jméno je už obsazené: `is already registered in <registry>, skipping it`.
- Samotný registr záznam odmítne: `could not be registered`.

Úspěch zaloguje `Script <name> registered <id> in <registry>`.

Záznam samotný se zaloguje a ignoruje v těchto případech:

- Chybí `registry`: `needs a registry`.
- Nemá skript: `needs script or scriptFile`.
- Žádný mod registr neposkytuje: `no mod provides the registry '<name>', ignoring it`.

Registrový skript, který selže nebo přeběhne časový limit, se vypne až do dalšího přenačtení. Objekt registrovaný takto má jen to, co mu skript dal, takže blok nebo předmět potřebuje vlastní model, texturu a záznamy jazyka.

### Skripty v libovolné definici

Mnoho definic bere skript vedle svého klíče funkce, vždy se stejnými čtyřmi klíči skriptu:

- `script`: skript jako text, napsaný přímo.
- `scriptFile`: cesta k souboru `.js` pod `scripts/`, například `"scriptFile": "scripts/greet.js"`. Dej `script` nebo `scriptFile`, ne obojí.
- `args`: objekt hodnot, které skript čte jako `args`. Jeden skript může obsloužit mnoho záznamů, každý s vlastními hodnotami.
- `include`: seznam cest `.js`, které se spustí jako první, ve stejném rozsahu, takže jejich funkce jsou pro skript k dispozici. Chybějící soubor zaloguje `Script <id> not found` jednou.

Klíče přicházejí ve dvou podobách. V objektové podobě klíč, který bere id funkce, bere i objekt s `runs` a klíči skriptu:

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

V ploché podobě objekt už má svůj klíč funkce, `runs` (u vypršení brány `function`), a čtyři klíče skriptu stojí vedle něj v tomtéž objektu:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Místo                        | Klíče                                        | Forma  |
| ---------------------------- | -------------------------------------------- | ------ |
| Dialog                       | `opens`, `closes`                            | Objekt |
| Zakázka                      | `wins`                                       | Objekt |
| Nastavení šablony světa      | `pregenRuns`, `resetRuns`                    | Objekt |
| Nájezd                       | `starts`, `onWave`, `wins`, `loses`          | Objekt |
| Tým                          | `leadRuns`                                   | Objekt |
| Výsledek deskové hry         | `wins`, `loses`, `draws`                     | Objekt |
| Talon, jeden záznam na kartu | `runs`                                       | Objekt |
| Expozice                     | `onClear`, a `onEnter` úrovně                | Objekt |
| Reakce tekutiny              | `function`                                   | Objekt |
| Pravidlo zóny                | `enter`, `leave`                             | Objekt |
| Ohňostroj                    | `detonate`                                   | Objekt |
| Soubor hodnosti moba         | `runs`                                       | Plochá |
| Soubor pravidla zranění      | `runs`                                       | Plochá |
| Soubor výměny spawnu         | `runs`                                       | Plochá |
| Soubor plánu                 | `runs`                                       | Plochá |
| Stupeň rozmanitosti jídla    | `runs`                                       | Plochá |
| Záznam fáze entity           | `runs` a `leaveRuns`, jeden skript pro obojí | Plochá |
| Karta                        | `runs`                                       | Plochá |
| Replika dialogu              | `runs`                                       | Plochá |
| Pravidlo kapky bloku         | `runs`                                       | Plochá |
| Záznam kapky moba            | `runs`                                       | Plochá |
| Vypršení brány               | `function`, uvnitř `onExpire`                | Plochá |
| Příkaz balíčku               | `runs`                                       | Plochá |

Když jsou dány funkce i skript, spustí se nejdřív funkce, potom skript. Výjimkou jsou karta, replika dialogu a vypršení brány: tam skript běží první a když vrátí `"cancel"`, funkce se nespustí.

`when` karty, brány, zóny, pravidla receptu, začátku nebo repliky dialogu, pravidla kapky bloku, kapky moba nebo lootu hráče bere také člen `script`, vedle svých klíčů JSON. Skript vrátí true nebo false a podmínka platí jen tehdy, když vrátí true. U kapky moba `when` posuzuje moba, který skript vidí jako `entity`.

Skript, který vrátí `"cancel"`, zruší událost tam, kde ji její spouštěč umí zrušit: pravidlo zranění (žádné poškození), vypršení brány (hráč zůstane po zbytek toho pobytu), karta, replika dialogu (odmítnuta a uzel se nakreslí znovu), skript kapky bloku nebo moba (kapky se vymažou) a pravidlo receptu (výroba se odmítne).

Skript, který selže, se počítá jako žádná změna, takže rozbitý skript nikdy nerozbije definici kolem sebe. Každé selhání zaloguje chybu s výpisem zásobníku skriptu, až do limitu `errorLogLimit` nastaveného v konfiguraci modu; potom se chyby skriptu nelogují až do dalšího přenačtení. Přenačtení vymaže `memory`, naplánované funkce a zkompilované skripty společně.

### Kam patří soubory skriptů

Všechno kolem skriptů sedí pod složkou `scripts/` balíčku. Záznamy událostí jdou do `scripts/events/`. Soubor `.js` může být kdekoli pod `scripts/` a `scriptFile` ho pojmenovává podle jeho cesty v balíčku, takže `"scriptFile": "scripts/trophy_altar.js"` čte `<namespace>/scripts/trophy_altar.js`. Předmět pojmenovává svůj skript stejně, pomocí `script` nebo `scriptFile` (viz [Předměty](03-blocks-and-items-2.md#předměty)), a stejně i příkaz balíčku (viz [Příkazy balíčku](11-reference.md#příkazy-balíčku)).

Skript předmětu se spustí na serveru, když hráč předmětem klikne pravým tlačítkem. Dostane `rdpl`, `item` (svazek v ruce, která klikla), `hand` (text `MAIN_HAND` nebo `OFF_HAND`), `player`, `pos` (kliknutý blok, nebo blok, ve kterém hráč stojí, při kliknutí do vzduchu) a `facing` (kliknutá strana, nebo směr, kterým se hráč dívá při kliknutí do vzduchu, jako text, například `north` nebo `up`). Výsledek `"cancel"` přeskočí jen `cooldown` předmětu. Pravé kliknutí se stále provede.

Skript příkazu dostane `rdpl`, `sender` (metody viz [Příkazy balíčku](11-reference.md#příkazy-balíčku)) a jednu proměnnou pro každý argument.

Záznamy klientských skriptů jdou do `scripts/client/`, jejich soubory `.js` žijí pod `scripts/` jako ostatní a `scriptFile` je pojmenovává stejně. Čte je klient, ne server, a jsou součástí [Události klienta](#události-klienta). Soubor HUD může pro část pojmenovat také skript, viz [Skripty HUD](#skripty-hud). F3+T je načte znovu: prohledá balíčky, vymaže zkompilované skripty, počítání selhání, `memory()` klienta a naplánované funkce a soubory přečte znovu.

### Objekt rdpl

Skript dosáhne na hru přes `rdpl`. Jeho členové:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Člen                                                             | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | Hráč, nebo `null`, když událost žádného nemá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `level`                                                          | Svět                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `runCommand(command)`                                            | Spustí příkaz jako hráč, nebo na spawnu světa, když žádný hráč není, na úrovni oprávnění nastavené v `scriptLevel` v configu (výchozí 2). Vrátí true při úspěchu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `give(item, count)`                                              | Dá hráči daný počet předmětu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `actionbar(text)`                                                | Ukáže text na akční liště hráče. Bez hráče nedělá nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `cooldown(item, time)`                                           | Dá předmět hráči do cooldownu na daný čas, počet ticků, nebo text jako `"500ms"` nebo `"1.5s"` (viz `schedule`). Bez hráče nedělá nic. Neznámý předmět nebo čas, který není číslo ani takový text, vyhodí chybu skriptu v každém případě                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `card(id, "key=value", ...)`                                     | Ukáže kartu s jejími argumenty. Vrátí false pro neznámé id karty nebo když není hráč, jinak true. Argument, který není `key=value`, se zahodí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `schedule(time, function)`                                       | Spustí funkci po tomto čase, a to nejméně 1 tick později. Čas je počet ticků, nebo text čísla a `ms` nebo `s`, například `"500ms"` nebo `"0.3s"`, které smí být desetinné. Text počítá 20 ticků za sekundu a zaokrouhluje nahoru, takže `"3s"` je 60 ticků, `"500ms"` je 10, `"0.3s"` je 6 a `"1ms"` je 1. Jiný text, například `"junk"`, je chyba skriptu, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, a nic se nenaplánuje. Naráz čeká nejvýše 1000 funkcí; další se zahodí. Fronta se při přenačtení a když se overworld uvolní z paměti vyprázdní. Funkce naplánovaná událostí s hráčem se zahodí, pokud je ten hráč v čase spuštění offline              |
| `data()`, `data(player)`, `teamData(name)`                       | Uložené úložiště s `get`, `set`, `has` a `remove`. Drží text, čísla, true/false, objekty, pole, stacky a NBT složky a je uloženo v úložišti světa. `get` vrátí objekt nebo pole jako čerstvou kopii, takže změnu je třeba zapsat zpět přes `set`; stack se vrátí jako stack. `set` vyhodí chybu skriptu, pojmenuje klíč a ponechá starou hodnotu, když hodnota obsahuje funkci nebo jiný objekt Javy, objekt s klíčem `rdpl_type`, objekt, který obsahuje sám sebe, více než 16 úrovní vnoření, nebo více než 64 KB po uložení. Číslo se uloží jako číslo, nikdy jako bajt. `data()` je světové, `data(player)` hráčovo, `teamData(name)` týmové. `data()` a `teamData` vrátí `null`, když svět nemá úložiště, a `data(player)` vyhodí chybu skriptu, když není hráč |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Vytvoří stack z id, například `minecraft:diamond`, a počtu, s hodnotou metadat jako třetím argumentem, nebo z NBT složky, kterou vrátil `save()` stacku. Neznámý předmět, počet menší než 1 nebo prázdná uložená složka vyhodí chybu skriptu. Stack má všechny metody stacku předmětů a jeho vlastní `save()` vrátí jeho NBT složku, kterou `stack(saved)` promění zpět ve stejný stack                                                                                                                                                                                                                                                                                                                                                                              |
| `clearData(scope)`                                               | Vyprázdní uložené úložiště. Rozsah je `"world"`, `"player"` pro hráče, pro kterého skript běží, nebo `"team:<name>"`. Jakýkoli jiný rozsah vyhodí chybu skriptu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sync(name, value)`                                              | Nastaví synchronizovanou hodnotu hráči, nebo světu, když událost žádného hráče nemá. Hodnota je text, číslo nebo true/false. Vrátí true, když se nastaví, a false, když pravidla odmítnou, což řekne log. Jiná hodnota vyhodí chybu skriptu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `syncTo(player, name, value)`                                    | Totéž jako `sync`, pro jiného hráče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `syncAll(name, value)`                                           | Totéž jako `sync`, pro svět                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `unsync(name)`                                                   | Odstraní hodnotu hráče, nebo světa, když událost žádného hráče nemá. Vrátí true, když nějaká byla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `unsyncFor(player, name)`                                        | Stejné jako `unsync`, pro jiného hráče. Vrátí true, když byla hodnota k odstranění                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `unsyncAll(name)`                                                | Stejné jako `unsync`, pro svět                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `syncedFor(player, name)`                                        | Stejné jako `synced`, pro jiného hráče: jeho vlastní hodnota, pak hodnota jeho týmu, pak světová, pak výchozí. Když není nic nastaveno, vrátí `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `synced(name)`                                                   | Vrátí hodnotu tak, jak ji čtení vidí: nejdřív hráčova vlastní, pak hodnota jeho týmu, pak světová, pak výchozí. Když událost nemá hráče, světová a výchozí. Když není nic nastaveno, vrátí `null`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Ověří, přidá nebo odebere stage: stage GameStages, nebo značku na hráči, podle toho, jak ji balíček zvolí přes poskytovatele stage (viz [Možnosti balíčku](02-how-packs-work.md#možnosti-balíčku)). Bez hráče je `hasStage` false a ostatní dvě nedělají nic. Značky, které balíček nastaví, přežijí smrt (GameStages si drží vlastní, když je nainstalovaný)                                                                                                                                                                                                                                                                                                                                                                                                        |
| `score(objective)`, `setScore(objective, value)`                 | Přečte nebo nastaví skóre hráče v objektivu scoreboardu. Bez hráče `score` dá 0 a `setScore` nedělá nic, a `setScore` vyhodí chybu skriptu pro neznámý objektiv, s hráčem i bez něj                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `team()`                                                         | Jméno týmu hráče, nebo prázdný řetězec, když hráč žádný nemá nebo není hráč                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `teamMembers()`                                                  | Seznam hráčů online v týmu hráče, jen pro čtení. Bez hráče je prázdný                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `joinTeam(name)`                                                 | Zařadí hráče do týmu s tímto jménem z balíčku, stejně jako to dělá připojení k týmu, takže se spustí karty `team_joined` a `team_left` a události `team_join` a `team_leave`. Vrátí false pro jméno, které žádný balíček nedefinuje, nebo když není hráč, jinak true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `teamScore(objective)`                                           | Skóre hráčova týmu na cíli scoreboardu. Vrátí 0 pro neznámý cíl, hráče bez týmu nebo když není hráč                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `addScore(objective, points)`                                    | Připíše body hráči na cíli skóre v souboru `scores` balíčku, stejně jako zabití nebo karta, takže se uplatní `individuals`, `teamTotals`, `ends` a dimenze pravidla a kolo, které dosáhne svého skóre, skončí. Nic nedělá pro cíl, který žádný balíček neobodovává, po skončení kola nebo bez hráče                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `roundRunning()`                                                 | True, dokud běží kolo, které skončí a zamkne své týmy; false mezi koly a když žádné takové neběží                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rank(entity)`                                                   | Klíč hodnosti moba, kterou entita získala, například `mypack:elite`, nebo prázdný řetězec, když žádnou nemá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dialog(id)`                                                     | Otevře hráči dialog s tímto id bez mluvčího. Vrátí false, když dialog s takovým id neexistuje nebo když není žádný hráč, jinak true                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `run(kind, id, args)`                                            | Spustí kartu, dialog, bránu, příkaz, kolo nebo zónu pro hráče. `args` je objekt dvojic `key` a `value`, které karta dostane; ostatní druhy ho ignorují. Vrátí false a zaloguje proč, když balíček takové id nedrží nebo když hráč chybí a je potřeba. Jiný druh zaloguje `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                             |
| `loot(table)`                                                    | Hodí tabulkou lootu s tímto id, například `minecraft:chests/simple_dungeon`, na pozici hráče (na spawn světa bez hráče) a vrátí stacky jako seznam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `def(kind, id)`                                                  | Načtená JSON definice daného druhu, například `cards` nebo `dialogs`, jen pro čtení. Objekt je zmrazený, takže měň kopii. Vrátí `undefined` a zaloguje proč, u neznámého druhu, chybějícího nebo neplatného souboru, nebo když neběží žádný skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `emit(name, values)`                                             | Vyvolá událost skriptu `pack:<name>` pro záznamy v `scripts/events`, které ji jmenují, s `values` jako jejich vazbami. Vrátí true, když jeden z nich zruší, jinak false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `isDisabled(itemId)`                                             | Vrátí true, když [Zakázané bloky a předměty](04-crafting-loot-and-trade.md#zakázané-bloky-a-předměty) zakazují předmět v dimenzi, ve které skript běží. Bere id jako `minecraft:wool` nebo `minecraft:wool:5`; id, které nepatří žádnému předmětu, se zaloguje a vrátí false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `hearts()`                                                       | Srdce hráče podle pravidel srdcí, například `10`; bez hráče `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `grantHearts(id)`                                                | Dá hráči odměnu nebo ztrátu srdcí s tímto `id` bez ohledu na jejich `when`. Vrátí true, když byla udělena, false, když takový záznam není, je to záznam `while_met` nebo je dosažen jeho limit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `gate(name)`                                                     | Brána s tímto klíčem nebo názvem souboru, jinak chyba skriptu. Její `open()` je true, když brána propustí hráče události; `grant(player)` ji otevře pro hráče a `revoke(player)` ji zase zavře, stejně jako `/rdplserver gate grant` a `revoke`. `grant` vrátí false pro týmovou bránu, když hráč nemá tým                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `hasAdvancement(id)`                                             | True, když hráč postup má                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight(player)`                                                 | Nesená váha hráče podle pravidla vah předmětů, tak jak ji počítá ukazatel váhy. 0, když nejsou definované žádné váhy, nebo pro hráče, které pravidlo nepočítá, například hráče v kreativním režimu, pokud není nastaveno `creative`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weightLimit(player)`                                            | Limit váhy hráče včetně bonusů. 0, když nejsou definované žádné váhy                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.scan(player, match)`                                      | Spočítá odpovídající předměty v inventáři hráče a v shulker boxech v něm. `match` je id předmětu, tvar `#`, nebo funkce, která dostane každý stack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.scanAt(x, y, z, match)`                                   | Stejný počet, pro kontejnerový blok na dané pozici. 0 v pozemku, kde hráč nesmí stavět, pokud je zapnuté `respectClaims`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.capability(x, y, z, type)`                                | Vrátí handler bloku na dané pozici pro `type`, což je `"items"`, `"fluids"` nebo `"energy"`. Nejdřív se zeptá bloku bez strany, pak na každou ze šesti stran. `"items"` přijme i jakýkoli prostý inventářový blok. Vrátí `null`, když blok není načtený, nemá takový handler, je v pozemku, kde hráč nesmí stavět, pokud je zapnuté `respectClaims`, nebo je `type` cokoli jiného                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.scanAt(who, match)`                                       | Stejný počet, pro úložiště předmětů entity. `who` je entita nebo její UUID jako text. Vrátí 0, když entita není načtená nebo nemá úložiště                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.capability(who, type)`                                    | Stejné jako forma s pozicí, pro úložiště entity: `who` je entita nebo její UUID jako text a `type` je `"items"`, `"fluids"` nebo `"energy"`. Vrátí `null`, když entita není načtená nebo nemá úložiště daného druhu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.biome(x, y, z)`                                           | Id biomu na dané pozici, například `minecraft:plains`. Vrátí `null`, když pozice není načtená                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.caveRegion(x, y, z)`                                      | Klíč oblasti jeskyně na dané pozici, například `mypack:crystal`. Vrátí `null` mimo jakoukoli oblast jeskyně nebo když pozice není načtená                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `claimAt(pos)`                                                   | Jméno vlastníka claimu na dané pozici, nebo prázdný řetězec                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `world.nearest(kind, x, y, z)`                                   | Nejbližší struktura tohoto druhu jako objekt s `x`, `y` a `z`, nebo `null`. `kind` je název struktury, kterou RDPL umístil, tytéž názvy, které přijímá `/rdpl goto`. Čte jen místa, která RDPL už zaznamenal, takže svět nikdy neprohledává; vanilla struktury se hledají příkazem `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `world.inStructure(x, y, z, id)`                                 | Vrátí true, když je pozice uvnitř struktury, nebo do 32 bloků od umístěné. `id` je název vanilla struktury nebo název umístěné struktury                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.dimension()`                                              | Jen pro čtení pohled na vlastnosti dimenze světa s `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (názvy aktivních prostředí) a `season` (název sezóny, nebo `null`). Dimenze bez definice hlásí vanilla hodnoty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `playIntro()`                                                    | Přehraje hráči úvod světa se soubory, jejichž `when` a `requires` pro něj platí, i se souborem s `once`, který už viděl. Vrátí true, když se spustí. Vrátí false bez hráče, když hráč už čte úvod, na vanilla klientu, nebo když se neuplatní žádný soubor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environment(dimension)`                                         | Názvy aktivních prostředí dimenze s tímto id, například `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `season(dimension)`                                              | Název aktuální sezóny dimenze s tímto id, nebo `null`, když dimenze sezóny nemá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.placeStructure(template, x, y, z)`                        | Umístí šablonu struktury na dané pozici. Vrátí false, když taková šablona není, nebo když je při zapnutém `respectClaims` jakákoli její část v pozemku, kde hráč nesmí stavět                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `world.summon(id, x, y, z, nbt)`                                 | Přivolá entitu na dané pozici s volitelným NBT. Špatné NBT vyhodí chybu skriptu (`Bad entity NBT`) a volání vrátí false, když entitu nelze vytvořit, nebo když je při zapnutém `respectClaims` pozice v pozemku, kde hráč nesmí stavět. S prázdným NBT dostane mob také stejné počáteční nastavení jako při přirozeném spawnu                                                                                                                                                                                                                                                                                                                                                                                                                                        |

#### Klientský objekt rdpl

Klientský skript dostane menší `rdpl`. Členy serveru `data`, `runCommand`, `give`, `summon` a `sync` a zbytek tabulky výše tam neexistují; volání některého z nich je chybou skriptu, která ho jmenuje.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Člen                                | Co dělá                                                                                                                                                   |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | Vlastní hráč a svět klienta, jen pro čtení. `player` je `null` pro `client_start` a `client_logout`                                                       |
| `synced(name)`                      | Synchronizovaná hodnota, kterou server poslal tomuto klientovi, nebo `null`, když žádná není nastavena                                                    |
| `memory()`                          | Jedna mapa držená pro celý klient, sdílená všemi klientskými skripty. Přenačtení a opuštění světa ji vyprázdní                                            |
| `chat(text)`                        | Vypíše řádek do chatu, který vidí jen tento hráč                                                                                                          |
| `stage(tag)`                        | True, když klient má tu stage, jinak false                                                                                                                |
| `season()`                          | Jméno ročního období, které server naposledy poslal tomuto klientovi                                                                                      |
| `weight()`                          | Nesená váha, kterou server naposledy poslal tomuto klientovi                                                                                              |
| `keyDown(key)`                      | True, dokud je ta klávesa držena, podle názvu, který používá soubor keybindu, například `key.keyboard.left.shift`. Neznámý název dá false                 |
| `actionbar(text)`                   | Zobrazí text na panelu akcí                                                                                                                               |
| `toast(title, text)`                | Zobrazí toast s tímto nadpisem a textem                                                                                                                   |
| `sound(id)`                         | Přehraje zvukovou událost na plnou hlasitost a normální výšku. Neregistrované id se zapíše do logu a nic nehraje                                          |
| `send(name, values)`                | Pošle zprávu serveru, viz [Zprávy od klienta](#zprávy-od-klienta)                                                                                         |
| `schedule(ticks, function)`         | Spustí funkci po tolika klientských ticích, nikdy dřív než za 1. Bere stejné časy jako serverový `schedule`. Přenačtení a opuštění světa frontu vyprázdní |
| `implement(interfaceName, methods)` | Stejné jako na serveru, pro třídu Javy, která čeká posluchače. Volání běží na vlákně klienta, pod limitem 5 ms                                            |

`java(className)` tu je také, jako na serveru. Kreslicí volání nejsou na `rdpl`: skript HUD je dostane jako `draw`, viz [Skripty HUD](#skripty-hud).

### Co skript dosáhne

Každý skript dostane `java(className)`: skript události, skript předmětu, funkci skriptu příkazu, naplánovanou funkci, skript registru i skript `calls`. Vrátí třídu s tímto úplným názvem, například `net.minecraft.item.ItemFood`, takže skript může volat její statické metody nebo postavit objekt přes `new`. Lze si vyžádat jakoukoli třídu na classpathu hry, bez seznamu povolených, a žádná třída se neodmítá, včetně `java.lang.Runtime` a reflexních objektů. Třída, která ještě není načtená, se načte a inicializuje tímto voláním. Název, který není třídou, selže s `The class <name> was not found`. Třída, která potřebuje třídu, kterou tato strana nemá, například server používající třídu, jejíž metody pojmenovávají typy jen pro klienta, selže s `The class <name> cannot be used on this side`, pojmenuje chybějící třídu a server dál běží. `Packages` neexistuje v žádném skriptu.

`rdpl.implement(interfaceName, methods)` vrátí objekt Javy, který implementuje rozhraní s tímto úplným názvem, takže skript může předat posluchače třídě Javy, která ho očekává. `methods` je objekt, jehož funkční vlastnosti jsou metodami rozhraní, například `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Volání do objektu spustí odpovídající funkci na vlákně serveru, pod stejným časovým limitem a rozpočtem tiků jako každý jiný běh skriptu. Argumenty dojdou do funkce jako hodnoty skriptu a její výsledek se převede na návratový typ metody. Metoda, kterou objekt nemá, spustí výchozí metodu rozhraní, pokud ji má; jinak vrátí nulovou hodnotu svého návratového typu (0, false nebo null) a zapíše jeden řádek do logu. `equals`, `hashCode` a `toString` působí na objekt samotný. Volání z jiného vlákna než vlákna serveru skript nespustí, vrátí nulovou hodnotu a zapíše jeden řádek do logu. Funkce, která vyhodí chybu, se zapíše do logu jako každá chyba skriptu a volání vrátí nulovou hodnotu.

### Limity

- Běh se zastaví po 50 ms. Chyba v logu pojmenuje skript. Kontrola času probíhá každých 10000 instrukcí, takže zastavení je přibližné a běh může kousek přesáhnout.
- `try`/`catch` neudrží běh při životě za tento limit.
- Chyby se zapisují s cestou skriptu v balíčku. Nikdy neshodí hru.
- `every` a filtry se kontrolují před během skriptu, což drží náklady nízko.
- Skripty se zkompilují jednou a drží v mezipaměti až do `/rdplserver reload`.
- Klientský skript se zastaví po 5 ms na běh. Pro to není žádné nastavení a platí stejná kontrola času po 10000 instrukcích, takže může kousek přesáhnout.
- Skript, který selže nebo běží moc dlouho třikrát za sebou, se vypne až do dalšího přenačtení. Čistý běh počítání začne znovu a selhání se počítají proti skriptu, takže skript `tooltip`, který selže při každém najetí myší, je vypnut po třech najetích. Na serveru rozhoduje `disableOnError`, které druhy to dělají.
- Klientský skript, který je vypnut nebo selže, se jen zapíše do `logs/rdpl.log` v herní složce klienta. Nikomu se to v chatu neoznámí.
- Zpráva odeslaná přes `rdpl.send` má nejvýš 2048 bajtů JSON pod jménem nejvýš 96 znaků a server přijme jednu na hráče za každých `every` ticků. Viz [Zprávy od klienta](#zprávy-od-klienta).

### Nastavení skriptů

*scripts*

Tato nastavení jsou v kategorii `scripts` konfigurace a `scriptLevel` v `commands`. `commandLevels` v konfiguraci není: patří do `settings` [šablony světa](06-the-world-1.md#šablony-světa).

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

| Klíč                    | Hodnota                            | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------- | ---------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | seznam druhů událostí, nebo `none` | prázdné | Druhy, které vypnou skript až do dalšího načtení, když selže nebo běží příliš dlouho. Prázdné ponechá výchozí: každý druh kromě `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` a `player_login`. `none` nevypne žádný skript. Seznam nahrazuje výchozí sadu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `errorLogLimit`         | celé číslo, `0` bez limitu         | `0`     | Kolik chyb log jmenuje pro jeden skript. Při limitu jeden řádek napíše, že skript jich zaznamenal tolik, a jeho další chyby se nezapisují až do dalšího načtení                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `timeLimitMs`           | milisekundy, nejméně 1             | `50`    | Jak dlouho smí jeden běh skriptu trvat, než je zastaven                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `tickBudgetMs`          | milisekundy, `0` bez limitu        | `0`     | Nejvíce, kolik smějí všechny skripty dohromady použít v jednom ticku serveru. Běh skriptu, který by měl začít až po tomto limitu, počká na další tick a naplánované funkce, které jsou na řadě, čekají ve frontě na něj                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `maxScheduledPerScript` | celé číslo, `0` bez limitu         | `0`     | Kolik naplánovaných funkcí smí jeden skript mít najednou čekajících. Další se zahodí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `respectClaims`         | `true` nebo `false`                | `false` | `true`: `placeStructure`, `summon`, tvar s pozicí u `capability` a u `scanAt` odmítnou místo uvnitř claimu, na kterém hráč skriptu stavět nesmí. Bez hráče odmítne každý claim. `false` claimy ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `stopOnCancel`          | `true` nebo `false`                | `true`  | `true`: záznam `mod_event` nebo hook zastaví svou událost u prvního zrušení. `false`: zbylé záznamy se dál spustí. Každá jiná událost vždy zastaví u prvního zrušení                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `commands.scriptLevel`  | `0` až `4`                         | `2`     | Úroveň oprávnění, se kterou `rdpl.runCommand` spouští svůj příkaz. `2` dovolí to, co smí blok příkazů, `4` cokoli                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `commandLevels`         | seznam `name=level`                | prázdné | Nastavuje se v `settings` [šablony světa](06-the-world-1.md#šablony-světa), například `["gate=3", "weight own=0", "talk open=2"]`. Úroveň oprávnění každé části `/rdplserver`, jeden záznam `name=level` pro každou část, na stupnici, kterou používá `goto`: `4` zavře část všem, `3` operátorovi, `2` také bloku příkazů, `0` komukoli. Část, která není uvedena, si ponechá vlastní úroveň: `2` pro `card`, `data`, `portway`, `environment`, `season`, `portal` a `talk open`, `0` pro `intro`, `team`, `round`, `game`, `sneak`, `talk` a `weight own`, což je obyčejné `/rdplserver weight` čtoucí vlastní váhu, úroveň z nastavení `commandLevel` claims pro `claim`, `unclaim` a `claims`, a `3` pro každou jinou. `goto` a `game` si ponechají `gotoLevel` a `gameLevels`. Doplňování tabulátorem nabízí jen části, které odesílatel smí spustit |

## Vrstva ovládání

*ovládání*

Vše, co generování zastavuje nebo mění, je rozděleno do skupin a každá skupina má v kategorii `control` konfigurace jeden klíč se třemi hodnotami:

| Hodnota   | Co znamená                                                      |
| --------- | --------------------------------------------------------------- |
| `default` | Rozhoduje balíček. Výchozí hodnoty módu doplní, co chybí        |
| `global`  | Nastavení balíčků se ignorují a použijí se výchozí hodnoty módu |
| `off`     | Skupina je zcela vypnutá a žádný balíček ji nemůže zapnout      |

Skupiny jsou `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` a `server`.

Nastavení se řeší v pořadí **biom → šablona světa → výchozí hodnoty**. Konfigurace rozhoduje jen o tom, kdo vyhraje; nastavení samotná patří do bloku `settings` šablony světa. Starší verze je čtou i z konfigurace: hodnota tam zapsaná se ignoruje, takže ji přesuň do šablony světa:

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

Při ovládání skupiny na `default` tyto hodnoty vyhrávají, při `global` se ignorují a použijí se výchozí hodnoty tohoto módu, a při `off` celá skupina nedělá nic, ať balíčky říkají cokoli.

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](08-game-modes.md) · [Další →](09-control-2.md)
