[Obsah](../../HOWTO.md#čeština) · [← Předchozí](08-game-modes.md) · [Další →](09-control-2.md)

# Ovládání

## Skriptování

Skript běží, když ho JSON balíčku pojmenuje, buď `scriptFile` (soubor `.js` v balíčku), nebo `script` (JavaScript napsaný rovnou v JSONu). Soubor `.js`, který žádný JSON nepojmenuje, nikdy neběží.

Skripty jsou JavaScript zhruba na úrovni ES6. RDPL je spouští vestavěným enginem Rhino v modu jako interpretovaný kód.

Sekce níže začínají procházkou jedním funkčním skriptem a pak uvádějí referenci: události, objekt `rdpl`, hodnoty, které skript dostane, který JavaScript funguje a kam jdou chyby.

### Zapnutí skriptů

Balíček, který má soubor `scripts/events/*.json` s platným záznamem, spustí své skripty hned, jak se načte, a `/rdplserver reload` je načte znovu.

Nic v konfiguračních souborech hry nevypíná skripty událostí, skripty předmětů ani `rdpl` a log nemá řádek, který by říkal, že skript byl přeskočen, protože skriptování je vypnuté.

Skripty registrů jsou jediná výjimka. Běží během načítání hry, takže potřebují kategorii `content` s `load` zapnutým (výchozí) a `vanillaClients` vypnutým (výchozí). Když je jedno z toho změněno, skripty registrů nikdy neběží a žádný řádek to neřekne. Při `load` zapnutém a `vanillaClients` vypnutém se záznam, jehož registr žádný mod nedodává, zaloguje jako `no mod provides the registry '<name>', ignoring it`.

Nainstalovaný skript, který nic nedělá, tedy nikdy nebyl vypnutý: zkontroluj JSON balíčku a log (viz [Kam jdou chyby](#kam-jdou-chyby)).

### První skript

Tento balíček hlásí, co bylo v truhle. Když hráč rozbije truhlu, akční lišta ukáže, kolik zlatých ingotů v ní bylo. Balíček je zip v `rdploader/` s touto strukturou:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` je obvyklý:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` pojmenuje událost, zúží ji na truhly a ukazuje na soubor skriptu:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Skript dostane `pos` (pozici rozbitého bloku) a `rdpl`, protože `block_break` je předává, jak uvádí tabulka druhů událostí. `rdpl.world.scanAt` spočítá zlaté ingoty v kontejneru na dané pozici a `rdpl.actionbar` ukáže text hráči, který blok rozbil.

Vyzkoušení:

1. Ulož zip do `rdploader/` a spusť svět, nebo spusť `/rdplserver reload` ve světě, který už běží.
2. Polož truhlu, dej do ní několik zlatých ingotů a rozbij ji.
3. Akční lišta ukáže `Chest held 3 gold ingots, item handler: true` s tvým počtem.

Když se nic nestane, otevři `logs/rdpl.log` ve složce hry. Záznam s překlepem v klíči, neznámou událostí nebo `scriptFile`, který nezačíná na `scripts/` a nekončí na `.js`, se tam zapíše se jménem souboru a záznam se přeskočí. Skript, který selže, se zaloguje jako `Script shrine:scripts/chest_broken.js failed: ...` s číslem řádku.

### Další příklady

Všechny tyto jsou v balíčku RDPLExampleScripts pod `data/shrine/`, kromě posledních dvou.

Vložený `script` nechá krátký skript přímo v JSONu, bez souboru `.js`. Rozhoduje poslední hodnota skriptu: když je to text `'cancel'`, událost se zruší. Tento záznam odmítne zásah ovcí, když hráč drží hůl, a dá holi dvousekundový cooldown:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Každý běh začíná s čistými proměnnými, takže skript, který si má něco pamatovat, to uloží přes `rdpl.data()`. `scripts/login.js`, spouštěný záznamem `player_login`, počítá návštěvy hráče:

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

`rdpl.memory()` je druhé místo, kde si lze něco ponechat mezi běhy, a jediné, kde skripty sdílejí data. Vrací jednu mapu pro celý server, kterou každý skript čte a zapisuje přes `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` a `keys()`. Na rozdíl od `rdpl.data()` drží libovolnou hodnotu přesně tak, jak je dána, i funkci, takže jeden skript může uložit pomocnou funkci a jiný ji zavolat. Nikdy se neukládá: `/rdplserver reload` i vypnutí serveru ji vyprázdní, takže skript, který klíč nenajde, ho nastaví znovu.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Balíček, který chce hráči jen předat předměty při připojení, žádný záznam události nepotřebuje. Soubor v `starting_items/` dá své předměty, když se hráč přihlásí:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Klíč               | Typ             | Výchozí | Význam                                                                                                                                                                                                                                                                                                                                            |
| ------------------ | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `replaceInventory` | boolean         | `false` | `true`: inventář hráče se před předáním předmětů vyprázdní                                                                                                                                                                                                                                                                                        |
| `items`            | seznam          | žádný   | Stacky, které se předají. Každá položka má `item` (například `minecraft:bread`, s dodatečnými daty jako jinde), `count` 1 nebo víc, výchozí 1, a volitelný `slot`: číslo od 0 do 40, nebo `head`, `chest`, `legs`, `feet` či `offhand`. Obsazený slot se vrátí k běžnému předání a špatná hodnota zapíše do logu chybu a použije první volný slot |
| `once`             | logická hodnota | `true`  | `true`: každý hráč dostane předměty při prvním přihlášení po tom, co se soubor objeví, a nikdy znovu. `false`: každé přihlášení je předá                                                                                                                                                                                                          |

Příznak `once` se eviduje zvlášť pro každého hráče a podle názvu balíčku a souboru, takže soubor přidaný později předá předměty i hráčům, kteří se už připojili. Co se nevejde do inventáře, spadne hráči k nohám. Položka bez předmětu nebo s neznámým předmětem se zaloguje s názvem souboru a položkou a přeskočí se.

`rdpl.schedule` spustí funkci později. `scripts/altar_placed.js` běží, když hráč položí zlatý blok v overworldu, používá data světa, data hráče a data týmu, zespawnuje ovci a o pět sekund později ukáže druhou zprávu na akční liště:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Skript `loot_drop` mění, co mob upustí, přes `drops`. Tenhle odebere z kořisti zombie shnilé maso a přidá smaragd:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Skript `loot_roll` pracuje s výsledkem jakékoli loot tabulky, ne jen moba. Tenhle přidá smaragd ke každému losování z tabulky truhly balíčku, `data/shrine/loot_tables/chests/vault.json`, ze skriptu `data/shrine/scripts/vault_roll.js`:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

Smyčka počítá dolů, aby odebrání svazku nepřeskočilo ty, které ještě zbývají zkontrolovat.

Registrový skript přidá předmět, zatímco se hra načítá. Jeho záznam je v `scripts/registries/`, ne v `scripts/events/`:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

Název musí být v jmenném prostoru balíčku, tady `shrine`. Předmět ještě potřebuje model, texturu a záznam jazyka, aby ve hře vypadal správně.

### Který JavaScript funguje

Engine je Rhino nastavený na jazykovou úroveň ES6, běžící v interpretovaném režimu. Fungují tyto:

- `var`, `let` a `const`, přičemž `let` a `const` platí jen ve svém bloku
- šipkové funkce, výchozí parametry, a spread a rest `...`
- šablonové literály, například `` `Visit ${visits}` ``
- destrukturování polí a objektů, v deklaracích i v parametrech
- `for...of`, generátory přes `function*` a `Symbol`
- `Map`, `Set`, `WeakMap` a `WeakSet`
- `JSON.parse` a `JSON.stringify`, a `Math`, včetně operátoru `**`
- `??`, `??=` a `?.`
- metody řetězců jako `includes`, `startsWith`, `repeat` a `at`, metody polí jako `includes`, `at` a `flatMap`, a `Object.assign` a `Object.fromEntries`

Tohle nefunguje:

- `class`. Je to rezervované slovo, které parser odmítne, takže skript, který ho použije, se nezkompiluje. Místo něj použij funkci a objekt.
- `async` a `await`, a `import` a `export`.
- `Packages` v libovolném skriptu. Místo něj použij `java(className)` (viz [Co skript dosáhne](#co-skript-dosáhne)).
- Názvy z prohlížeče a Node jako `console`, `setTimeout` a `require`. V skriptu neexistují. Místo `setTimeout` na čekání použij `rdpl.schedule`.

Každý běh začíná s čistou sadou proměnných: `var` nastavená v jednom běhu je v dalším pryč. Co má přetrvat, ulož do `rdpl.data()`.

Běh se zastaví po zhruba 50 ms (viz [Limity](#limity)). Zásobník volání hlubší než 200 selže.

### Hodnoty, které skript dostane

Každá událost předá skriptu své vlastní hodnoty (viz tabulka druhů událostí). Jsou to herní objekty, takže skript volá jejich Mojangovské názvy metod, jako `pos.getX()` a `player.getScoreboardName()`. RDPL tyto názvy mapuje na obfuskované členy hry.

Tabulky níže uvádějí časté metody, ale funguje jakákoli metoda s Mojangovským názvem. Výjimkou je metoda, která jako argument bere herní typ, například `DamageSource`. Event skript ji zavolat nemůže, protože skript žádný takový typ sestavit nemůže.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (pozice bloku):

| Člen                                     | Co dává                    |
| ---------------------------------------- | -------------------------- |
| `getX()`, `getY()`, `getZ()`             | Souřadnice jako čísla      |
| `above()`, `below()`                     | Pozice o blok výš nebo níž |
| `north()`, `south()`, `east()`, `west()` | Pozice o blok vedle        |
| `offset(x, y, z)`                        | Pozice posunutá o tolik    |

`state` (stav bloku):

| Člen                            | Co dává                                                               |
| ------------------------------- | --------------------------------------------------------------------- |
| `getBlock()`                    | Blok                                                                  |
| `String(state.getBlock())`      | Id bloku uvnitř `Block{...}`, například `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | Překladový klíč bloku, například `block.minecraft.gold_block`         |
| `isAir()`                       | Pravda pro vzduchový blok                                             |

`entity` a `player` (hráč je entita s něčím navíc):

| Člen                                            | Co dává                                                              |
| ----------------------------------------------- | -------------------------------------------------------------------- |
| `getName()`                                     | Jméno jako textová komponenta; pro prostý text zavolej `getString()` |
| `getScoreboardName()`                           | Jméno hráče jako prostý text, jméno, které používají scoreboardy     |
| `getId()`, `getUUID()`                          | Číselné id a UUID (na něm zavolej `toString()`)                      |
| `blockPosition()`                               | Pozice bloku, ve kterém stojí                                        |
| `getX()`, `getY()`, `getZ()`                    | Jeho přesná pozice jako čísla                                        |
| `isRemoved()`                                   | Pravda, když byla odstraněna                                         |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Jeho stav                                                            |
| `getHealth()`, `getMaxHealth()`                 | Životy živé entity, moba nebo hráče                                  |
| `setHealth(value)`                              | Nastaví životy živé entity                                           |
| `getMainHandItem()`                             | Svazek předmětů v jeho hlavní ruce                                   |
| `level()`                                       | Svět, ve kterém je                                                   |
| `getDisplayName()`                              | Jméno, jak se ukazuje v chatu, jako textová komponenta               |
| `getFoodData().getFoodLevel()` (hráč)           | Hladovost hráče                                                      |
| `isCreative()` (hráč)                           | Pravda v kreativním režimu                                           |
| `giveExperienceLevels(n)` (hráč)                | Dá levely                                                            |
| `getTags()`                                     | Tagy entity, včetně těch, které `addStage` nastaví na hráči          |

Svazek předmětů, například `player.getMainHandItem()` nebo `drops.stack(0)`, má tyto metody:

- `getCount()` vrací počet předmětů ve svazku.
- `isEmpty()` vrací pravdu, když svazek nedrží žádný předmět.
- `getItem().getDescriptionId()` vrací překladový klíč předmětu, například `item.minecraft.rotten_flesh`.
- `getHoverName()` vrací jméno svazku jako textovou komponentu.

Prosté hodnoty:

| Název        | V událostech                        | Co to je                                                                                                                                                                                                                                    |
| ------------ | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | Entita, která to způsobila, nebo nic u pádu, ohně a podobně. Před použitím ověř                                                                                                                                                             |
| `damageType` | `entity_hurt`, `loot_drop`          | Text, id zprávy typu poškození, například `player`, `mob`, `fall`, `lava` nebo `drown`                                                                                                                                                      |
| `amount`     | `entity_hurt`                       | Poškození jako číslo                                                                                                                                                                                                                        |
| `from`, `to` | `dimension_change`, `entity_travel` | Názvy dimenzí, například `minecraft:overworld` a `minecraft:the_nether`                                                                                                                                                                     |
| `tick`       | `server_tick`, `entity_tick`        | Herní čas světa, u `server_tick` čas overworldu                                                                                                                                                                                             |
| `event`      | `mod_event`                         | Objekt události třídy pojmenované v `class`; její čitelné metody fungují                                                                                                                                                                    |
| `drops`      | `loot_drop`, `loot_roll`            | Seznam kořisti, viz pod tabulkou druhů událostí                                                                                                                                                                                             |
| `hurt`       | `entity_hurt`                       | Objekt zranění. `hurt.getAmount()` je poškození a `hurt.setAmount(value)` ho nahradí číslem nula nebo větším. Obojí je poškození před brněním, takže brnění a kouzla stále snižují to, co entita nakonec vezme; nula zruší poškození zásahu |
| `swept`      | `map_reset`                         | Počet entit, které reset odstranil                                                                                                                                                                                                          |
| `dimension`  | `entity_tick`                       | Id dimenze, ve které je entita, například `minecraft:overworld`                                                                                                                                                                             |
| `shooter`    | `projectile_hit`                    | Entita, která projektil vystřelila, nebo `null`, když žádnou nemá                                                                                                                                                                           |
| `target`     | `projectile_hit`                    | Entita, kterou projektil zasáhl, nebo `null`, když zasáhl blok                                                                                                                                                                              |
| `hit`        | `projectile_hit`                    | `"entity"` nebo `"block"`, co projektil zasáhl                                                                                                                                                                                              |
| `facing`     | `block_interact`, item scripts      | Strana jako text: `down`, `up`, `north`, `south`, `west` nebo `east`                                                                                                                                                                        |
| `table`      | `loot_roll`                         | Id tabulky kořisti, která byla hozena, například `minecraft:chests/simple_dungeon`                                                                                                                                                          |
| `targetType` | `loot_roll`                         | K čemu tabulka slouží, podle začátku její cesty, viz níže                                                                                                                                                                                   |
| `board`      | `board_move`, `board_end`           | Název desky, jak ji nastavilo `game board start`                                                                                                                                                                                            |
| `game`       | `board_move`, `board_end`           | Název souboru hry, například `chess`                                                                                                                                                                                                        |
| `side`       | `board_move`                        | Název strany, která táhla                                                                                                                                                                                                                   |
| `piece`      | `board_move`                        | Název figury, která se pohnula                                                                                                                                                                                                              |
| `winner`     | `board_end`                         | Název vítězné strany, nebo `draw`                                                                                                                                                                                                           |
| `reason`     | `board_end`                         | Jak hra skončila, například `checkmate`, `resign` nebo `time`                                                                                                                                                                               |
| `card`       | `card_show`                         | Klíč pravidla karty                                                                                                                                                                                                                         |

`rdpl.level` je serverový svět. `rdpl.level.getBlockState(pos)` dá stav bloku a `rdpl.level.getGameTime()` herní čas.

### Kam jdou chyby

Každá zpráva skriptu jde do `logs/rdpl.log` ve složce hry. Skript, který selže, nikdy neshodí hru a nezastaví ostatní skripty. Názvy v řádcích jsou `<namespace>:<path>` pro soubor, například `shrine:scripts/chest_broken.js`, a `<entry file id>#<number>` pro vložený skript.

| Případ                                            | Řádek                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Soubor pojmenovaný, ale chybí                     | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Chyba kompilace (překlep, `class`)                | `Script <name> did not compile: <message>`, a skript se přeskočí až do dalšího přenačtení                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Chyba za běhu                                     | `Script <name> failed: <message>`, pak zásobník skriptu s čísly řádků                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| Přes časový limit                                 | `Script <name> took longer than 50 ms, stopped`, s 50 ms, pokud `timeLimitMs` neříká jinak, a 5 ms pro klientský skript                                                                                                                                                                                                                                                                                                                                                                                                            |
| Vypnutý skript                                    | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, zapíše se, když skript selže nebo přesáhne čas třikrát za sebou. Čisté spuštění počítání začne znovu. `<side>` je `server` nebo `client`. Na serveru nastavení `disableOnError` říká, které druhy to dělají: prázdné znamená každý druh kromě `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` a `player_login`. Klientský skript to dělá vždy a jen se zapíše do logu |
| Chybějící třída Javy                              | `Script <name> failed: The class <name> was not found`, když `java(className)` pojmenuje třídu, která neexistuje                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Třída nepoužitelná na této straně                 | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, když třída potřebuje jinou třídu, kterou dedikovaný server nemá                                                                                                                                                                                                                                                                                                                                                         |
| Není rozhraní                                     | `Script <name> failed: rdpl.implement: <interface> is not an interface`, když `rdpl.implement` pojmenuje třídu, která není rozhraní                                                                                                                                                                                                                                                                                                                                                                                                |
| Chybějící rozhraní                                | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, když `rdpl.implement` pojmenuje třídu, která neexistuje                                                                                                                                                                                                                                                                                                                                                                                           |
| Implementovaná metoda bez funkce                  | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, když volání narazí na metodu, kterou tabulka nemá, a rozhraní pro ni nemá výchozí implementaci                                                                                                                                                                                                                                                                                                              |
| Implementovaná metoda mimo vlákno serveru         | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, a volání vrátí nulovou hodnotu                                                                                                                                                                                                                                                                                                                                                                                   |
| Implementovaná metoda vrátí špatný typ            | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, a volání vrátí nulovou hodnotu                                                                                                                                                                                                                                                                                                                                                                                      |
| Naplánovaná funkce selže                          | `Script scheduled function took longer than 50 ms, stopped`, nebo `Script scheduled function failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Skript `when` selže nebo přesáhne časový limit    | `Entry <id> is held back: its when script <name> failed` pro pravidla receptů, nebo `The when script <name> failed, so the entry it gates is held back` pro karty, zóny a události. Záznam se přeskočí a zbytek balíčku běží dál                                                                                                                                                                                                                                                                                                   |
| Záznam se nenačte                                 | `<file id>: <reason>, ignoring it`, s důvody vypsanými pod tabulkami událostí a registrů                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Příliš mnoho naplánovaných funkcí                 | `Script scheduler: too many scheduled script functions, dropped`, jednou; potom `rdpl.schedule` zahazuje další funkce bez řádku, až do přenačtení                                                                                                                                                                                                                                                                                                                                                                                  |
| Jeden skript má příliš mnoho naplánovaných funkcí | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, zapíše se jednou za skript, dokud se fronta nevyprázdní. `N` je `maxScheduledPerScript` a další se zahazují bez řádku v logu                                                                                                                                                                                                                                                                                                                          |
| Nad rozpočtem ticku                               | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, zapíše se jednou za tick. `N` je `tickBudgetMs`. Běh skriptu, který by začal potom, se přeskočí až do dalšího ticku a splatné naplánované funkce čekají ve frontě                                                                                                                                                                                                                                                                                  |
| Přes `errorLogLimit`                              | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, jednou za skript, při první chybě po `N`. `N` je `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                     |

Skript, který se nezkompiloval, zůstává selhaný, dokud se neprovede `/rdplserver reload`. Oprav soubor a pak přenačti.

Použití `Packages` ve skriptu se neodmítne. Ten název neexistuje, takže log ukáže `Script <name> failed:` s chybou reference na ten název.

### Události skriptů

`data/<namespace>/scripts/events/*.json`

Název souboru si zvolíš sám. RDPL čte každý JSON soubor ve složce a záznamy z více souborů platí všechny. Každý soubor je jeden záznam: sledovaná událost, volitelný filtr a skript, který se spustí, když událost nastane.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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
| `bus`         | jen `mod_event`           | text                                                   | `forge`                                     | Sběrnice, na kterou se třída události posílá. V této verzi se přijímá jen `forge`                                                                                                                                                                                                                                                                            |
| `subclasses`  | jen `mod_event`           | logická hodnota                                        | `false`                                     | `true` spustí záznam i pro každou třídu události, která rozšiřuje `class`                                                                                                                                                                                                                                                                                    |
| `hook`        | jen `mod_event`           | objekt                                                 | žádné                                       | Naslouchá přes metodu jiného modu místo události Forge. Nahrazuje `class`; viz Háčky mimo sběrnici zavaděče níže                                                                                                                                                                                                                                             |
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

| Klíč          | Hodnota                                                                | Odpovídá                                                                                                                                 |
| ------------- | ---------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id dimenze, nebo seznam jich                                           | Dimenze, ve které se událost stane                                                                                                       |
| `block`       | id bloku, nebo tvar `#`                                                | Blok položený nebo rozbitý                                                                                                               |
| `detector`    | název detektoru, nebo seznam jich                                      | Název `detector` bloku, který se změnil                                                                                                  |
| `entity`      | id entity                                                              | Entita, o které událost je                                                                                                               |
| `item`        | id předmětu, nebo tvar `#`                                             | Předmět v hlavní ruce hráče, útočníka nebo toho, kdo položil blok, viz níže                                                              |
| `biomes`      | název biomu, nebo seznam jich                                          | Biom na místě události, pojmenovaný jako v `biomes` pravidla karty                                                                       |
| `raid`        | název nájezdu, nebo seznam jich                                        | Nájezd, o kterém událost je, pro `raid_start`, `raid_wave` a `raid_end`. Název bez jmenného prostoru bere jmenný prostor souboru balíčku |
| `caveRegions` | klíč oblasti jeskyně, nebo seznam jich                                 | Oblast jeskyně na místě události. Klíč bez jmenného prostoru bere jmenný prostor souboru balíčku                                         |
| `rank`        | klíč hodnosti, nebo seznam jich                                        | Hodnost, kterou nese entita události, viz níže. Klíč bez jmenného prostoru bere jmenný prostor souboru balíčku                           |
| `gate`        | název brány, nebo seznam jich                                          | Brána, o které událost je, pro události `gate_`                                                                                          |
| `portal`      | název portálu, nebo seznam jich                                        | Portál, o kterém událost je, pro `portal_lit` a `portal_travel`                                                                          |
| `portway`     | název portway, nebo seznam jich                                        | Portway, o kterém událost je, pro události `portway_`                                                                                    |
| `container`   | název kontejneru, nebo seznam jich                                     | Kontejner balíčku, o kterém událost je, pro `container_open` a `container_close`                                                         |
| `game`        | název souboru hry, nebo seznam jich                                    | Deskovou hru, o které událost je, u `board_move` a `board_end`, pojmenovanou jako soubor hry, například `chess`                          |
| `command`     | název příkazu                                                          | Název příkazu, pro `command_run`                                                                                                         |
| `advancement` | id postupu                                                             | Id postupu, pro `advancement`                                                                                                            |
| `button`      | `left`, nebo `right`                                                   | Tlačítko myši, pro `block_click`                                                                                                         |
| `keybind`     | id keybindu, například `mypack:board`                                  | Stisknutá klávesa, pro `key_press`. Viz Soubory keybind                                                                                  |
| `stage`       | název fáze, nebo seznam jich                                           | Fáze, která se změnila, pro `stage_change`                                                                                               |
| `change`      | `added`, nebo `removed`                                                | Zda se fáze přidala, nebo odebrala, pro `stage_change`                                                                                   |
| `food`        | `true`                                                                 | Předmět je jakékoli jídlo. Funguje všude, kde `item`                                                                                     |
| `kinds`       | `living`, `projectile`, `arrow` nebo `nonliving`, nebo jejich seznam   | Druh entity, jen pro `entity_spawn`. Bez něj se shodne jen `living` a moby balíčku se počítají jako živé                                 |
| `team`        | název týmu, nebo jejich seznam                                         | Tým hráče nebo entity, o které událost je                                                                                                |
| `claim`       | jméno hráče nebo týmu, nebo jejich seznam                              | Vlastník claimu na pozici události                                                                                                       |
| `structure`   | název struktury, nebo jejich seznam                                    | Struktura na pozici události                                                                                                             |
| `season`      | název ročního období, nebo jejich seznam                               | Aktuální roční období                                                                                                                    |
| `network`     | název sítě, nebo jejich seznam                                         | Síť, u `portway_refused` a `portway_arrive`                                                                                              |
| `table`       | id loot tabulky, nebo jejich seznam                                    | Loot tabulka, u `loot_roll`                                                                                                              |
| `targetType`  | `chest`, `block`, `entity`, `fishing` nebo `other`, nebo jejich seznam | Druh loot tabulky, u `loot_roll`                                                                                                         |
| `zone`        | název zóny, nebo jejich seznam                                         | Zóna, u `zone_denied`                                                                                                                    |
| `lock`        | název zámku, nebo jejich seznam                                        | Zámek předmětu, u `item_lock_hit`                                                                                                        |
| `group`       | název skupiny, nebo jejich seznam                                      | Skupina tahů, u `turn_start` a `turn_end`                                                                                                |
| `data`        | klíč dat, nebo jejich seznam                                           | Data, která se změnila, u `data_change`                                                                                                  |

Událost bez bloku se nikdy neshoduje s filtrem `block`. Záznam `entity_hurt`, `entity_spawn`, `entity_despawn` nebo `player_login` s klíčem `block` proto nikdy neběží.

Filtr `item` kontroluje tyto ruce:

- hlavní ruku útočníka v `entity_hurt` a `loot_drop`, který může být mob
- hlavní ruku hráče v `block_break`, `player_login`, `block_harvest` a `weight_tier`
- ruku, kterou hráč blok položil, v `block_place`; když blok položil někdo, kdo není hráč, hlavní ruku toho, kdo položil
- zásobník, o který událost je, u `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` a `trade`: ten použitý, vyrobený, zvednutý, vyhozený nebo získaný ve výměně

Každý druh události dostane vedle hodnot níže `pos`, `entity`, `player` a `item`, takže skript nikdy nemusí vědět, pro jakou událost běží. `pos` je pozice události (počátek světa u `server_tick` a `map_reset`). `entity` je entita, o které událost je, nebo `null`. `player` je tato entita, když je to hráč, jinak hráč za událostí, například útočník nebo zabiják, nebo `null`. `item` je zásobník, který kontroluje filtr `item`, prázdný, když žádný není. Hodnoty níže jsou ty, které událost přidá nebo si pojmenuje sama. `mod_event` dostane tyto čtyři hodnoty ze své události.

Druhy událostí:

| Událost              | Kdy nastane                                                                                                                                                                                                                  | Hodnoty, které skript dostane                                                                                                                       | `"cancel"` funguje              |
| -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------- |
| `block_place`        | Blok je položen                                                                                                                                                                                                              | `rdpl`, `pos`, `state`, `entity` (kdo položil)                                                                                                      | Ano                             |
| `block_break`        | Hráč rozbije blok                                                                                                                                                                                                            | `rdpl`, `pos`, `state`, `player`                                                                                                                    | Ano                             |
| `entity_hurt`        | Každá živá entita, včetně hráčů, se chystá utrpět poškození; ne ta, která je vůči němu nezranitelná, už je mrtvá, nebo je proti ohni odolná vůči poškození ohněm                                                             | `rdpl`, `entity`, `attacker`, `damageType`, `amount`, `hurt`                                                                                        | Ano                             |
| `entity_spawn`       | Mob poprvé vstoupí do světa (ne hráči)                                                                                                                                                                                       | `rdpl`, `entity`                                                                                                                                    | Ano, a entita se nikdy neobjeví |
| `entity_despawn`     | Mob zmizí, nebo ho ukončí časované odebrání varianty entity                                                                                                                                                                  | `rdpl`, `entity`                                                                                                                                    | Ano                             |
| `entity_tick`        | Každých `every` ticků (20) pro každou načtenou entitu, která není hráč. Filtry: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                               | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                        | Ne                              |
| `projectile_hit`     | Šíp, ohnivá koule nebo hozený předmět zasáhne entitu nebo blok. `entity` je projektil, takže filtr `entity` ho pojmenovává, například `minecraft:arrow`. Filtry: `entity`, `dimension`, `biomes`                             | `rdpl`, `entity` (projektil), `shooter`, `target`, `hit` (`"entity"` nebo `"block"`), `pos`, `player` (když projektil vystřelil hráč)               | Ano, a dopad se zastaví         |
| `player_login`       | Hráč se připojí                                                                                                                                                                                                              | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_tick`        | Každých `every` ticků, pro každého hráče, po ticku                                                                                                                                                                           | `rdpl`, `player`, `pos`                                                                                                                             | Ne                              |
| `server_tick`        | Každých `every` ticků, jednou, po ticku                                                                                                                                                                                      | `rdpl` (overworld), `tick` (čas světa)                                                                                                              | Ne                              |
| `dimension_change`   | Hráč dorazil do jiné dimenze                                                                                                                                                                                                 | `rdpl`, `player`, `from`, `to` (názvy dimenzí, například `minecraft:the_nether`)                                                                    | Ne                              |
| `loot_drop`          | Mob zemřel a jeho kořist se má objevit (`"cancel"` ji vymaže)                                                                                                                                                                | `rdpl`, `entity`, `attacker`, `damageType` (id zprávy typu poškození), `drops`                                                                      | Ano                             |
| `loot_roll`          | Tabulka kořisti se hodí a její kořist se má objevit, pro truhlu, blok, mob, úlovek z rybaření, dar, výměnu nebo kopání. `"cancel"` ji vymaže                                                                                 | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                   | Ano, a vymaže kořist            |
| `entity_travel`      | Entita se má přesunout do jiné dimenze                                                                                                                                                                                       | `rdpl`, `entity`, `from`, `to` (názvy dimenzí, například `minecraft:the_nether`)                                                                    | Ano, a entita zůstane, kde je   |
| `mod_event`          | Událost pojmenovaná v `class` nastane na serveru                                                                                                                                                                             | `rdpl`, `event`, `player`                                                                                                                           | Ano, když ji lze zrušit         |
| `pregen_done`        | Předgenerace skončila. Zastavená ji nespustí                                                                                                                                                                                 | `rdpl`                                                                                                                                              | Ne                              |
| `map_reset`          | Reset mapy skončil                                                                                                                                                                                                           | `rdpl`, `swept`                                                                                                                                     | Ne                              |
| `firework_burst`     | Raketa předmětu s `firework` exploduje                                                                                                                                                                                       | `rdpl`, `firework`, `pos`                                                                                                                           | Ne                              |
| `bell_ring`          | Zvonový blok balíčku se má rozeznít, ať už kliknutím, projektilem nebo redstonem (`"cancel"` zvuk zastaví)                                                                                                                   | `rdpl`, `pos`, `state`, `player` (žádný, pokud zvon nerozezněl hráč)                                                                                | Ano, a zvon zůstane tichý       |
| `portal_lit`         | Rám portálu dimenze se zapálí, buď zapalovačem, nebo tekutinou                                                                                                                                                               | `rdpl`, `pos` (první blok portálu), `player` (žádný u tekutiny), `portal`                                                                           | Ne                              |
| `portal_travel`      | Hráč přejde přes blok portálu do jiné dimenze                                                                                                                                                                                | `rdpl`, `pos`, `player`, `portal`                                                                                                                   | Ne                              |
| `gate_unlock`        | Brána se pro hráče otevře ve stejný okamžik jako `gate_open`                                                                                                                                                                 | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `gate_refused`       | Brána hráče vrátí zpět                                                                                                                                                                                                       | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `portway_activate`   | Hráč aktivuje portway pravým kliknutím na něj                                                                                                                                                                                | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                       | Ne                              |
| `portway_travel`     | Cesta portwayem prošla všemi kontrolami a chystá se proběhnout                                                                                                                                                               | `rdpl`, `player`, `from` (portway, který cesta opouští, u předmětu prázdné), `to` (cíl), `portway` (cíl), `network`                                 | Ano, cesta se zamítne           |
| `board_move`         | Tah byl odehrán na deskové hře, hráčem nebo počítačem                                                                                                                                                                        | `rdpl`, `pos`, `player` (první online držitel strany, která táhla, u tahu počítače prázdné), `board`, `game`, `side`, `from`, `to`, `piece`         | Ne                              |
| `board_end`          | Deskovou hru ukončí výsledek, vzdání, dohoda nebo čas. Ukončení desky příkazem `game board end` ji nespustí                                                                                                                  | `rdpl`, `pos`, `board`, `game`, `winner` (jméno strany, nebo `draw`), `reason`                                                                      | Ne                              |
| `container_open`     | Hráč otevře kontejnerový blok balíčku                                                                                                                                                                                        | `rdpl`, `pos`, `player`, `container`                                                                                                                | Ano                             |
| `gate_open`          | Brána se pro hráče otevře                                                                                                                                                                                                    | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `card_show`          | Pravidlo karty ukázalo hráči jeho kartu                                                                                                                                                                                      | `rdpl`, `player`, `card`                                                                                                                            | Ne                              |
| `hearts_change`      | Hráči byla udělena odměna nebo ztráta srdcí                                                                                                                                                                                  | `rdpl`, `player`, `reward` (`id` položky), `loss`                                                                                                   | Ne                              |
| `player_downed`      | Hráč padne místo smrti, viz Padnutí                                                                                                                                                                                          | `rdpl`, `player`, `by` (entita, která ránu zasadila, nebo prázdné)                                                                                  | Ne                              |
| `player_revived`     | Padlého hráče oživí spoluhráč                                                                                                                                                                                                | `rdpl`, `player`, `by` (oživovatel)                                                                                                                 | Ne                              |
| `exposure_level`     | Úroveň hráče v nebezpečí se mění, nahoru nebo dolů                                                                                                                                                                           | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                            | Ne                              |
| `order_done`         | Pracovní zakázka byla splněna, jednou pro každého hráče, kterého odměňuje                                                                                                                                                    | `rdpl`, `player`, `sign` (slovo `sign` zakázky)                                                                                                     | Ne                              |
| `round_start`        | Kolo se otevře, až jsou týmy rozmístěny                                                                                                                                                                                      | `rdpl`                                                                                                                                              | Ne                              |
| `round_end`          | Kolo skončí, ať časem, skórem, vítězem nebo resetem                                                                                                                                                                          | `rdpl`, `objective` (ukončený cíl), `winner` (zobrazovaný název vítězného týmu nebo hráče, prázdné, když žádný není)                                | Ne                              |
| `team_join`          | Hráč se připojí k týmu příkazem, kartou, výběrem nebo losem                                                                                                                                                                  | `rdpl`, `player`, `team` (jméno týmu), `teamName` (zobrazované jméno)                                                                               | Ne                              |
| `team_leave`         | Hráč opustí tým, včetně přechodu do jiného                                                                                                                                                                                   | `rdpl`, `player`, `team` (jméno týmu), `teamName` (zobrazované jméno)                                                                               | Ne                              |
| `intro_done`         | Hráč dokončil úvod do světa                                                                                                                                                                                                  | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_logout`      | Hráč odejde                                                                                                                                                                                                                  | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_respawn`     | Hráč se znovu objevil                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `player_death`       | Hráč umírá                                                                                                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                          | Ne                              |
| `entity_death`       | Živá entita jiná než hráč umírá                                                                                                                                                                                              | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                          | Ano                             |
| `entity_phase`       | Varianta entity přejde do jiné fáze zdraví nebo zpět na základ, viz Fáze. Pro hráče se nespustí                                                                                                                              | `rdpl`, `entity`, `from`, `to` (čísla fází, `0` pro základ)                                                                                         | Ne                              |
| `block_interact`     | Hráč pravým kliknutím klikne na blok                                                                                                                                                                                         | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                  | Ano                             |
| `item_use`           | Hráč pravým kliknutím použije předmět, ve vzduchu nebo na bloku. Kliknutí na blok ho může spustit pro blok a znovu pro předmět                                                                                               | `rdpl`, `pos` (`null` u kliknutí do vzduchu), `player`, `item`, `hand` a `state`, když byl kliknut blok                                             | Ano                             |
| `block_click`        | Hráč levým nebo pravým kliknutím klikne na blok (`"cancel"` ho zastaví)                                                                                                                                                      | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                  | Ano                             |
| `entity_interact`    | Hráč pravým kliknutím klikne na entitu (`"cancel"` ji zastaví)                                                                                                                                                               | `rdpl`, `entity`, `player`, `hand`                                                                                                                  | Ano                             |
| `chat`               | Hráč pošle zprávu do chatu. Skript, který vrátí text `"cancel"`, zprávu zruší; jakýkoli jiný text, který vrátí, zprávu nahradí                                                                                               | `rdpl`, `player`, `message`                                                                                                                         | Ano                             |
| `command_run`        | Příkaz se chystá proběhnout (`"cancel"` ho zastaví)                                                                                                                                                                          | `rdpl`, `command`, `args`, `sender`, `player` (když příkaz poslal hráč)                                                                             | Ano                             |
| `explosion`          | Výbuch se chystá rozbít bloky. `"cancel"` bloky zachová; entity se i tak zraní                                                                                                                                               | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                   | Ano                             |
| `advancement`        | Hráč získá postup                                                                                                                                                                                                            | `rdpl`, `player`, `id`                                                                                                                              | Ne                              |
| `container_close`    | Hráč zavře kontejnerový blok balíčku                                                                                                                                                                                         | `rdpl`, `pos`, `player`, `container`                                                                                                                | Ne                              |
| `inventory_change`   | Změní se slot v inventáři hráče. Dokud je otevřené okno, například truhla, změna se ohlásí, až se zavře                                                                                                                      | `rdpl`, `player`, `slot`, `item`                                                                                                                    | Ne                              |
| `server_started`     | Server se spustil                                                                                                                                                                                                            | `rdpl` (overworld)                                                                                                                                  | Ne                              |
| `server_stopping`    | Server se chystá zastavit                                                                                                                                                                                                    | `rdpl` (overworld)                                                                                                                                  | Ne                              |
| `level_tick`         | Každých `every` ticků (20), v každé dimenzi                                                                                                                                                                                  | `rdpl`, `tick`, `dimension`                                                                                                                         | Ne                              |
| `block_random_tick`  | Blok dostane náhodný tick                                                                                                                                                                                                    | `rdpl`, `pos`, `state`                                                                                                                              | Ne                              |
| `detector_change`    | Blok s klíčem `detector` vidí, že se jeho redstonový signál zapne nebo vypne. Filtry: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                              | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                       | Ne                              |
| `block_fall_start`   | Blok začne padat                                                                                                                                                                                                             | `rdpl`, `pos`, `state`, `entity`                                                                                                                    | Ne                              |
| `block_fall_end`     | Padající blok dopadne a položí se na místo dopadu. Když se blok místo toho rozbije, nespustí se                                                                                                                              | `rdpl`, `pos`, `state`, `entity`                                                                                                                    | Ne                              |
| `block_pick`         | Hráč v kreativním režimu vybere blok prostředním tlačítkem                                                                                                                                                                   | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                            | Ne                              |
| `item_consume`       | Hráč dokončí použití předmětu, například jídla nebo pití                                                                                                                                                                     | `rdpl`, `player`, `item`, `phase` (`"start"` nebo `"finish"`)                                                                                       | Ano, u `start`                  |
| `item_craft`         | Hráč vezme vyrobený nebo vytavený předmět z mřížky pro výrobu nebo z pece                                                                                                                                                    | `rdpl`, `player`, `item`, `source` (`"craft"` nebo `"smelt"`)                                                                                       | Ne                              |
| `item_pickup`        | Hráč sebere upuštěný předmět                                                                                                                                                                                                 | `rdpl`, `player`, `item`, `phase` (`"before"` nebo `"after"`)                                                                                       | Ano, u `before`                 |
| `item_toss`          | Hráč upustí předmět                                                                                                                                                                                                          | `rdpl`, `player`, `item`                                                                                                                            | Ano                             |
| `block_harvest`      | Hráč sklidí zralou plodinu pravým kliknutím, viz Sklizeň pravým kliknutím                                                                                                                                                    | `rdpl`, `pos`, `state` (plodina před sklizní), `player`, `fortune`, `replant`                                                                       | Ne                              |
| `trade`              | Hráč dokončí obchod s vesničanem                                                                                                                                                                                             | `rdpl`, `entity` (vesničan), `player`, `item` (co hráč dostal), `bought`, `boughtSecond`, `sold` (stohy předmětů obchodu)                           | Ne                              |
| `weight_tier`        | Nesená váha hráče přejde do jiné úrovně pravidla vah předmětů, nebo mimo všechny úrovně                                                                                                                                      | `rdpl`, `player`, `from`, `to` (čísla úrovní počítaná od `0`, `-1` pro žádnou úroveň)                                                               | Ne                              |
| `structure_place`    | Stavba z balíčku se zapíše do světa: mapa staveb, dungeon nebo parcela vesnice. Spustí se jednou pro každou stavbu, v chunku, který drží její počátek, a běží během generování světa                                         | `rdpl`, `pos` (počátek stavby), `id` (klíč stavby), `dimension`                                                                                     | Ne                              |
| `structure_respawn`  | Obnovující se stavba byla resetována (běželo její pravidlo `respawn`)                                                                                                                                                        | `rdpl`, `pos` (počátek stavby), `id` (klíč stavby), `dimension`                                                                                     | Ne                              |
| `raid_start`         | Nájezd začíná, bez hráče                                                                                                                                                                                                     | `rdpl`, `raid` (id nájezdu), `waves` (kolik vln má)                                                                                                 | Ne                              |
| `raid_wave`          | Vlna nájezdu přichází, bez hráče                                                                                                                                                                                             | `rdpl`, `raid`, `wave` (vlna, která přišla), `waves`                                                                                                | Ne                              |
| `raid_end`           | Nájezd končí výhrou nebo prohrou, bez hráče                                                                                                                                                                                  | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` při výhře)                                                                                           | Ne                              |
| `dialog_pick`        | Hráč vybere odpověď, poté co se provedou její `sets`, `runs`, `card` a `loot`, a dřív než se rozhovor přesune na další uzel                                                                                                  | `rdpl`, `dialog`, `node`, `reply` (vybrané číslo), `text` (text odpovědi)                                                                           | Ne                              |
| `dialog_end`         | Rozhovor končí, poté co se provede jeho funkce `closes`                                                                                                                                                                      | `rdpl`, `dialog`, `node`                                                                                                                            | Ne                              |
| `environment_change` | Prostředí se v dimenzi zapne nebo vypne příkazem nebo ročním obdobím. Načtení uloženého světa ho nikdy nespustí                                                                                                              | `rdpl`, `dimension`, `environment` (první prostředí, které se zapnulo, nebo prázdné), `entered` a `left` (seznamy jmen), `pos` (bod spawnu dimenze) | Ne                              |
| `dice_roll`          | Hod příkazem `/rdplserver game` nebo předmětem, který `rolls`, se oznámí po pravidlech karet                                                                                                                                 | `rdpl`, `pos`, `player` (žádný pro konzoli nebo příkazový blok), `what`, `total`                                                                    | Ne                              |
| `key_press`          | Hráč stiskne klávesu balíčku, poté co se spustí `runs` klávesy. `cooldown` klávesy se uplatní první, takže stisk uvnitř něj nespustí nic. Viz Soubory keybind                                                                | `rdpl`, `player`, `keybind` (id klávesy)                                                                                                            | Ne                              |
| `stage_change`       | Fáze hráče se přidá nebo odebere příkazem, skriptem nebo jiným modem, u značek fází balíčku nebo u GameStages, pokud je přítomen. Spustí se jednou pro každou skutečnou změnu; přidání fáze, kterou hráč už má, nespustí nic | `rdpl`, `player`, `stage` (jméno fáze), `change` (`"added"` nebo `"removed"`), `added` (`true` u přidané fáze)                                      | Ne                              |
| `air_click`          | Hráč levým tlačítkem klikne do prázdna: paže se zamává bez zásahu bloku i entity. Spustí se jen pro hlavní ruku, nikdy když tentýž tik zasáhl entitu nebo blok, nikdy když server najde blok v dosahu hráče a nikdy u diváka | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                       | Ne                              |
| `claim_enter`        | Hráč vstoupí do claimu                                                                                                                                                                                                       | `rdpl`, `player`, `claim`                                                                                                                           | Ne                              |
| `claim_leave`        | Hráč opustí claim                                                                                                                                                                                                            | `rdpl`, `player`, `claim`                                                                                                                           | Ne                              |
| `claim_denied`       | Claim zastaví hráče                                                                                                                                                                                                          | `rdpl`, `player`, `claim`                                                                                                                           | Ne                              |
| `zone_denied`        | Pravidlo zóny zastaví hráče. Filtry: `zone`                                                                                                                                                                                  | `rdpl`, `player`, `zone`                                                                                                                            | Ne                              |
| `item_lock_hit`      | Zámek předmětu zastaví hráče. Filtry: `lock`                                                                                                                                                                                 | `rdpl`, `player`, `lock`, `item` (zamčený stack)                                                                                                    | Ne                              |
| `carry_pickup`       | Hráč zvedne blok, aby ho nesl                                                                                                                                                                                                | `rdpl`, `player`, `item` (blok)                                                                                                                     | Ne                              |
| `carry_putdown`      | Hráč položí nesený blok                                                                                                                                                                                                      | `rdpl`, `player`, `item` (blok)                                                                                                                     | Ne                              |
| `soulbound_keep`     | Hráč si ponechá předmět vázaný na duši                                                                                                                                                                                       | `rdpl`, `player`, `slot`, `item`                                                                                                                    | Ne                              |
| `sleep_start`        | Hráč se pokusí použít postel, před vlastními kontrolami hry, takže se spustí i tehdy, když hra spánek pak odmítne                                                                                                            | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `sleep_end`          | Hráč se probudí                                                                                                                                                                                                              | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `first_join`         | Hráč se připojí poprvé                                                                                                                                                                                                       | `rdpl`, `player`                                                                                                                                    | Ne                              |
| `data_change`        | Hodnota dat se změní. Filtry: `data`                                                                                                                                                                                         | `rdpl`, `player`, `data`                                                                                                                            | Ne                              |
| `gate_spent`         | Brána je spotřebována. Filtry: `gate`                                                                                                                                                                                        | `rdpl`, `player`, `gate`                                                                                                                            | Ne                              |
| `biome_enter`        | Hráč vstoupí do biomu                                                                                                                                                                                                        | `rdpl`, `player`, `biome`                                                                                                                           | Ne                              |
| `structure_enter`    | Hráč vstoupí do struktury                                                                                                                                                                                                    | `rdpl`, `player`, `structure`                                                                                                                       | Ne                              |
| `cave_region_enter`  | Hráč vstoupí do jeskynní oblasti                                                                                                                                                                                             | `rdpl`, `player`, `region`                                                                                                                          | Ne                              |
| `portway_refused`    | Cesta portwayem je odmítnuta. Filtry: `portway`, `network`                                                                                                                                                                   | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                    | Ne                              |
| `portway_arrive`     | Hráč přijde portwayem. Filtry: `portway`, `network`                                                                                                                                                                          | `rdpl`, `player`, `portway`, `network`, `reason`                                                                                                    | Ne                              |
| `turn_start`         | Tah začne, bez hráče. Filtry: `group`                                                                                                                                                                                        | `rdpl`, `group`                                                                                                                                     | Ne                              |
| `turn_end`           | Tah skončí, bez hráče. Filtry: `group`                                                                                                                                                                                       | `rdpl`, `group`                                                                                                                                     | Ne                              |
| `season_change`      | Roční období se změní, bez hráče                                                                                                                                                                                             | `rdpl`, `season`, `from`, `to`                                                                                                                      | Ne                              |
| `craft_denied`       | Hráči se zastaví craftění                                                                                                                                                                                                    | `rdpl`, `player`, `rule`, `output`                                                                                                                  | Ne                              |

Skript, jehož konečná hodnota je text `"cancel"`, zruší událost tam, kde tabulka uvádí, že `"cancel"` funguje. Výjimkou jsou `item_consume` a `item_pickup`: každá se spustí dvakrát, rozlišené podle `phase`. Položka s `cancel` nebo `denyCancels` běží v `start` nebo `before`, každá další v `finish` nebo `after`, takže skript, který vrací jen `"cancel"`, tyto dvě neruší. Událost, kterou už zrušilo pravidlo zóny nebo jiný mod, se do skriptu nedostane. `entity_despawn` se nespustí u zabití, uvolnění chunku, u `/kill` ani když Peaceful odstraní mob.

Každá událost, která má filtrační klíče, čte `dimension`, `biomes`, `caveRegions`, `structure`, `season` a `claim`, a také `team` a `rank`, když se může zapojit hráč nebo entita. Existují dvě výjimky:

- `level_tick`, `environment_change` a `season_change` čtou jen `dimension` a `season`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` a události `pack:` nečtou žádné.

Novější druhy čtou jen některé klíče filtru:

- `player_tick`, `dimension_change`, `chat` a `inventory_change` čtou `dimension`, `item`, `biomes` a `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done`, `dice_roll`, `claim_enter`, `claim_leave`, `claim_denied`, `carry_pickup`, `carry_putdown`, `soulbound_keep`, `sleep_start`, `sleep_end`, `biome_enter`, `structure_enter`, `cave_region_enter`, `first_join` a `craft_denied` čtou `dimension`, `entity`, `item`, `rank`, `biomes` a `caveRegions`.
- `gate_spent` čte `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` a `gate`. `zone_denied` čte totéž s `zone`, `item_lock_hit` s `lock`, `data_change` s `data` a `portway_refused` a `portway_arrive` s `portway` a `network`.
- `turn_start` a `turn_end` čtou `dimension` a `group`; `season_change` čte `dimension` a `season`.
- `loot_roll` čte `dimension`, `entity`, `table` a `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` a `entity_despawn` čtou všechny klíče.
- `block_click` čte `dimension`, `block`, `item`, `biomes`, `caveRegions` a `button`.
- `block_random_tick`, `block_fall_start` a `block_fall_end` čtou `dimension`, `block`, `biomes` a `caveRegions`; `block_pick` čte `dimension`, `block`, `item` a `biomes`.
- `bell_ring` čte `dimension` a `block`.
- `entity_tick` a `explosion` čtou `dimension`, `entity`, `biomes` a `caveRegions`; `projectile_hit` čte `dimension`, `entity` a `biomes`, kde `entity` pojmenovává projektil.
- `structure_place`, `structure_respawn` a `firework_burst` čtou `dimension`, `biomes` a `caveRegions`; `environment_change` a `level_tick` čtou `dimension`.
- `raid_start`, `raid_wave` a `raid_end` čtou `dimension` a `raid`.
- `gate_open`, `gate_unlock` a `gate_refused` čtou `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` a `gate`. `portal_lit` a `portal_travel` čtou totéž s `portal`, `portway_activate` a `portway_travel` s `portway` a `container_open` s `container`. `container_close` čte jen `container`.
- `board_move` a `board_end` čtou `dimension` a `game`; `command_run` čte `dimension` a `command`; `advancement` čte `dimension` a `advancement`.
- `mod_event` čte `dimension` a `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` a skriptové události, které balíček pojmenuje sám, nečtou žádné klíče filtru.
- `key_press` čte `dimension` a `keybind`.
- `stage_change` čte `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` a `change`.
- `air_click` čte `dimension`, `item`, `biomes` a `caveRegions`.

`rank` bere klíč definice hodnosti, nebo seznam klíčů, a shoduje se, když entita, o které událost je, nese některou z těchto hodností. Klíč bez jmenného prostoru bere jmenný prostor souboru balíčku, ve kterém je filtr. Události, jejichž entita nemá hodnost, se nikdy neshodují s filtrem `rank`. `rdpl.rank(entity)` dá skriptu stejný klíč jako text, nebo prázdný řetězec pro entitu bez hodnosti.

Klíč filtru, který událost nečte, přeskočí záznam a log řekne `the <event> event does not read the filter key '<key>', skipping the entry`.

Poznámky ke klíčům filtru a načasování:

- `entity` bere id, druhy `#monster`, `#creature`, `#ambient` a `#water_creature` a tag typu entity s namespace, například `#minecraft:skeletons`.
- U `loot_drop` je `entity` mob, který zemřel, a `item` je to, co drží jeho zabiják; u `entity_travel` je `entity` cestovatel.
- `loot_roll` se spustí jednou pro každé losování tabulky kořisti, až poté, co zmizí dropy vypnutých předmětů a položky, které odstraní odebrání kořisti. Spustí se pro každou tabulku losovanou přes volání tabulek kořisti ve hře, včetně tabulky smrti moba, takže smrt moba spustí `loot_drop` i `loot_roll`. `entity` je mob, kterému tabulka patří, a u truhly je prázdné. `player` je hráč, který mob zabil nebo otevřel truhlu, a je prázdný, pokud losování nezpůsobil žádný hráč. `pos` je pozice moba, jinak hráče, jinak počátek světa.
- `table` a `targetType` berou jednu hodnotu, nebo seznam. `table` se shoduje s celým id (`shrine:chests/vault`), nebo s id bez jmenného prostoru (`chests/vault`).
- Skript `loot_roll` znovu nespustí losování, které způsobí jeho vlastní příkazy.
- `player_tick` a `server_tick` běží každých 20 tiků, pokud `every` neříká jinak.
- Zrušený `projectile_hit` nechá projektil letět dál: nezmizí, nezpůsobí zranění a nezapíchne se. Záznam běží jednou pro každou entitu nebo blok, kterým projektil proletí; pozdější ticky uvnitř téhož cíle se zruší, aniž by záznam znovu běžel. Silná zeď spustí záznam jednou pro každý blok, který projektil překříží.
- `server_tick` běží jednou za interval pro celý server, podle hodin overworldu, a nemá hráče.
- `detector_change` se spustí na konci tiku světa, až se stav `powered` bloku změní. `state` je stav detektoru po překlopení a `powered` je nová hodnota. Nemá hráče a nedá se zrušit, takže karta nebo dialog v `runs` potřebuje `runsFor` s hodnotou `everyone`, `dimension` nebo `claim`. Detektor položený vedle napájení nereaguje na napájení, které už měl.

Skript nového druhu (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`), který selže nebo přeběhne časový limit, se vypne až do dalšího přenačtení a log říká `Script <name> is turned off until the next reload`. Skripty starších druhů běží dál.

V `loot_drop` skriptu je `drops` seznam toho, co mob upustí:

- `drops.size()` vrací počet stacků.
- `drops.stack(index)` vrací svazek předmětů na tom indexu.
- `drops.remove(index)` odebere svazek na tom indexu.
- `drops.clear()` odebere všechny stacky.
- `drops.add(item, count)` přidá svazek, který se objeví tam, kde mob zemřel.

Skript smí přidat nejvýš 32 stacků na jednu smrt. Přidání dalších vyhodí chybu s hláškou `A loot_drop script can add at most 32 stacks`, a neznámý předmět nebo počet menší než 1 vyhodí chybu s hláškou `Unknown item`. Obojí skript zastaví jako jakoukoli jinou chybu skriptu.

`drops` ve `loot_roll` je seznam, který tabulka losovala, a má stejné metody. Limit 32 stacků platí pro každé losování a chyba zní `A loot_roll script can add at most 32 stacks`.

`targetType` je `chest`, `block`, `entity`, `fishing`, `gift`, `barter` nebo `archaeology`, převzatý ze začátku cesty losované tabulky. Tabulka s jakoukoli jinou cestou má typ `other`.

`mod_event` umožní skriptu naslouchat události jiného modu, nebo některé z událostí samotné hry, podle názvu její třídy. Třídu uveďte v `class` jejím úplným názvem. RDPL zaloguje problém a záznam ignoruje v těchto případech:

- chybí `class`: `a mod_event needs a class`
- taková třída neexistuje: `the class <name> was not found`
- není to třída události, kterou lze sledovat: `the class <name> is not a Forge event`
- `bus` nezná žádnou sběrnici: `the bus <bus> is not known, use one of forge, ignoring it`
- třída je abstraktní a `subclasses` není `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`

Každou událost, kterou skript může slyšet, posílá Forge na sběrnici `forge`. Třída, která jde na sběrnici modu (ta, která implementuje `IModBusEvent`, například `ModConfigEvent$Loading`), se spustí při načítání hry, ještě před čtením balíčků, takže log varuje `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Každý ponechaný záznam zapíše řádek `mod_event hears <name> on the forge bus`, takže log ukazuje, co který záznam sleduje.

Počítá se jen přesně tato třída, pokud `subclasses` není `true`. S ním spustí skript i událost jakékoli třídy, která `class` rozšiřuje, a řádek v logu končí `, and every event that extends it`.

Skript běží jen na vlákně serveru, ve světě entity nebo světa události, a když událost nemá ani jedno, v overworldu. Událost stejné třídy, kterou sám skript vyvolá, ho znovu nespustí.

Skript dostane `rdpl`, `event` (objekt události) a `player` (hráč, o kterého událost jde, nebo `null`). `every` a ostatní klíče fungují jako u každé události. Výsledek `"cancel"` zruší událost, když ji lze zrušit.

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

`data/<namespace>/keybinds/*.json` (klient RDPL)

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Každý soubor deklaruje jednu klávesu. Klient ji přidá do nastavení ovládání pod její `category`.

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Když hráč klávesu stiskne, klient posílá serveru jen id keybindu. Server pak spustí `runs` pro tohoto hráče, pokud nějaké je, a spustí každý záznam skriptu `key_press` pro keybind. Obojí čeká na `cooldown`, počítaný v tickách, a kontroluje se na klientu i na serveru. Klient umí říct jen to, která deklarovaná klávesa byla stisknuta, takže keybind nepotřebuje klientský skript ani seznam přijímaných hodnot.

Id keybindu je jeho jmenný prostor a název souboru bez `.json`, například `mypack:board`. Záznam `key_press` ho pojmenuje klíčem filtru `keybind`.

`command` dá vanilla klientům stejnou akci přes příkaz balíčku: jeho spuštění dělá totéž co stisk, se stejným cooldownem, stejnou funkcí a stejným záznamem `key_press`. Příkaz se objeví po `/reload` nebo po restartu, ne jen po `/rdplserver reload`.

Keybind je funkce klienta RDPL, stejně jako textura, takže vanilla klient klávesu nedostane. Soubor keybindu přidaný nebo odebraný za chodu hry vyžaduje restart.

| Klíč       | Povinné | Hodnota             | Výchozí | Co dělá                                                                                                                                                                                                                                   |
| ---------- | ------- | ------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | ano     | název klávesy       | žádný   | Název vanilla klávesy, například `key.keyboard.g` nebo `key.mouse.left`; fungují i tlačítka myši. Neznámý název se zapíše do logu a klávesa se nezaregistruje                                                                             |
| `name`     | ano     | text                | žádný   | Popisek v nastavení ovládání. Jazykový klíč, například `key.mypack.board`, se tam přeloží, prostý text se ukáže tak, jak je napsán. Název s dvojtečkou, nebo název, který jiný keybind už používá, se zapíše do logu a soubor se ignoruje |
| `category` | ne      | text                | `RDPL`  | Skupina, pod kterou klávesa v nastavení ovládání spadá                                                                                                                                                                                    |
| `runs`     | ne      | text                | žádný   | Spustí se pro hráče při stisku, ve tvarech, které bere `runs` události skriptu: funkce, `card:<id>`, `dialog:<id>` nebo `command:<řádek>`                                                                                                 |
| `cooldown` | ne      | celé číslo, ticky   | `0`     | Nejkratší čas mezi dvěma stisky této klávesy. Hodnota pod `0` se počítá jako `0`                                                                                                                                                          |
| `command`  | ne      | malé písmeno, název | žádný   | Příkaz balíčku s tímto názvem, složený z malých písmen, číslic a podtržítek. Potřebuje `runs`, které je funkce. Jinak se příkaz zapíše do logu a zahodí, keybind ale funguje dál                                                          |
| `when`     | ne      | objekt              | žádný   | Podmínky, které bere každý jiný soubor, jako `when` v dialogu, kontrolované na klientu před odesláním stisku. Bere také `script` nebo `scriptFile` s pravdivým výsledkem                                                                  |
| `requires` | ne      | seznam řetězců      | žádný   | Id modů, jmenné prostory balíčku nebo možnosti `config:`, které musejí být přítomny, jako v každé definici                                                                                                                                |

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

`data/<namespace>/hud/*.json` (klient RDPL)

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Každý soubor kreslí na HUD ve hře jednu řadu částí. Klient ji kreslí ze synchronizovaných hodnot, které server posílá, takže serverový skript, který synchronizovanou hodnotu nastaví, pohne ukazatelem. Pro ni na klientu neběží žádný skript, pokud část není typu `script`, viz [Skripty HUD](#skripty-hud).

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

| Klíč       | Povinné | Hodnota                                   | Výchozí | Co dělá                                                                                                                                                                                                  |
| ---------- | ------- | ----------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | ne      | název synchronizované hodnoty             | žádný   | Synchronizovaná hodnota, kterou testují klíče níže. Bez `synced` neotestují nic                                                                                                                          |
| `is`       | ne      | text, číslo nebo true/false               | žádný   | S `synced`: hodnota se musí rovnat této                                                                                                                                                                  |
| `isNot`    | ne      | text, číslo nebo true/false               | žádný   | S `synced`: hodnota se nesmí rovnat této                                                                                                                                                                 |
| `atLeast`  | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, rovné nebo nad touto hodnotou                                                                                                                                        |
| `atMost`   | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, rovné nebo pod touto hodnotou                                                                                                                                        |
| `above`    | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, ostře nad touto hodnotou                                                                                                                                             |
| `below`    | ne      | číslo                                     | žádný   | S `synced`: hodnota musí být číslo, ostře pod touto hodnotou                                                                                                                                             |
| `set`      | ne      | logická hodnota                           | `true`  | S `synced`: `true` potřebuje, aby hodnota byla nastavena, i výchozí. `false` ukáže řádek jen tehdy, když hodnota není nastavena                                                                          |
| `data`     | ne      | jedna kontrola, nebo seznam jich          | žádný   | Kontroly jako v sekci synchronizovaných dat, každá musí platit                                                                                                                                           |
| `stage`    | ne      | název fáze, nebo seznam                   | žádný   | Ukáže se jen tehdy, když klient drží všechny uvedené fáze                                                                                                                                                |
| `notStage` | ne      | název fáze, nebo seznam                   | žádný   | Skryje se, když klient drží některou z uvedených fází                                                                                                                                                    |
| `holds`    | ne      | id předmětu, tag `#`, nebo `*`            | žádný   | Ukáže se jen tehdy, když hlavní nebo vedlejší ruka drží odpovídající předmět                                                                                                                             |
| `screen`   | ne      | `none`, `any`, nebo název třídy obrazovky | any     | `none` ukáže jen tehdy, když není otevřená žádná obrazovka, `any` jen tehdy, když nějaká otevřená je. Název třídy, například `InventoryScreen`, odpovídá té obrazovce bez ohledu na velká a malá písmena |
| `when`     | ne      | objekt                                    | žádný   | Podmínky jako v [Události klienta](#události-klienta). Klíč jen pro server zaloguje jednu chybu a ignoruje se, ostatní klíče se počítají dál                                                             |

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

Hex barva má stejný tvar jako jinde v definici, s `#` na začátku, nebo bez něj.

### Události klienta

`data/<namespace>/scripts/client/*.json` (klient RDPL)

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Událost klienta běží na klientu. Každý záznam pojmenuje druh události a alespoň jednu akci: zobrazit nebo skrýt prvky HUD, přehrát zvuk, přidat řádek ladění, nastavit barvu zvýraznění bloku, nebo spustit skript. Záznam bez nich se zapíše do logu a ignoruje. Událost klienta nemá `runs` ani `cooldown` a sama o sobě nic neposílá serveru; pro stisk použij keybind a pro zprávu `rdpl.send` ze skriptu.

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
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
| `client_event`    | Když se na klientu pošle Forge událost třídy z `class`, zatímco je hráč ve hře                                                |

`hud_draw` není druh sám o sobě: je to část skriptu souboru HUD, viz [Skripty HUD](#skripty-hud). `screen_close` se při načtení odmítne s hláškou `not available on this version yet`.

Událost klienta bere `filter` s `dimension`. Událost `tooltip` přidá `item` a `food`, `block_highlight` přidá `block`, `item` a `food`. `every` počítá jen u `client_tick`; u jakéhokoli jiného druhu se zapíše do logu a ignoruje.

Klíče události klienta:

| Klíč         | Povinné                | Hodnota                                          | Výchozí   | Co dělá                                                                                                                                   |
| ------------ | ---------------------- | ------------------------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | ne                     | seznam řetězců                                   | žádný     | Id modů, jmenné prostory nebo možnosti `config:`, které musejí být přítomny                                                               |
| `event`      | ano                    | jeden z druhů výše                               | žádný     | Druh události. Neznámý nebo chybějící druh se zapíše do logu a záznam se ignoruje                                                         |
| `every`      | ne                     | celé číslo ticků, alespoň 1                      | `20`      | Klientské ticky mezi běhy, jen pro `client_tick`                                                                                          |
| `filter`     | ne                     | objekt                                           | všechny   | Klíče filtru výše                                                                                                                         |
| `when`       | ne                     | objekt                                           | žádný     | Podmínky, které klient umí otestovat. Klíč, který nedokáže přečíst, odmítne záznam a log jeho jméno uvede (viz níže)                      |
| `show`       | ne                     | seznam id souborů HUD                            | žádný     | Znovu ukáže tyto prvky HUD, například `mypack:mana`                                                                                       |
| `hide`       | ne                     | seznam id souborů HUD                            | žádný     | Skryje tyto prvky HUD, dokud neproběhne `show` pro stejné id                                                                              |
| `sound`      | ne                     | id zvukové události                              | žádný     | Přehraje tento zvuk v kategorii UI, bez pozice. Neregistrované id se zapíše do logu jednou a nic nehraje                                  |
| `volume`     | ne                     | číslo                                            | `1.0`     | Hlasitost zvuku                                                                                                                           |
| `pitch`      | ne                     | číslo                                            | `1.0`     | Výška zvuku                                                                                                                               |
| `line`       | `debug_text` povinné   | text s `{name}` zástupnými znaky                 | žádný     | Přidaný řádek F3. Povoleno jen u `debug_text`, a tam povinné                                                                              |
| `side`       | ne                     | `left` nebo `right`                              | `left`    | Který sloupec F3 řádek dostane. Jen pro `debug_text`                                                                                      |
| `color`      | ne                     | hex barva                                        | `#000000` | Barva krabice. Jen pro `block_highlight`                                                                                                  |
| `alpha`      | ne                     | číslo od 0 do 1                                  | `0.4`     | Průhlednost krabice. Jen pro `block_highlight`                                                                                            |
| `script`     | ne                     | text                                             | žádný     | Vložený JavaScript ke spuštění, viz [Klientské skripty](#klientské-skripty). Ne s `scriptFile`                                            |
| `scriptFile` | ne                     | cesta                                            | žádný     | Cesta pod `scripts/` ve stejném jmenném prostoru, končící `.js`                                                                           |
| `key`        | `key_press` povinné    | id keybindu                                      | žádný     | Keybind, který záznam poslouchá, například `mypack:board`. Jen pro `key_press`                                                            |
| `class`      | `client_event` povinné | text                                             | žádný     | Celý název třídy události, která se poslouchá, jako u `mod_event`. Jen pro `client_event`                                                 |
| `priority`   | ne                     | `highest`, `high`, `normal`, `low` nebo `lowest` | `low`     | Priorita, na které se událost poslouchá. Jen pro `client_event`                                                                           |
| `bus`        | ne                     | `forge`                                          | `forge`   | Sběrnice, na kterou se třída posílá. Přijímá se jen `forge`, jiná sběrnice se zapíše do logu a záznam se ignoruje. Jen pro `client_event` |
| `subclasses` | ne                     | logická hodnota                                  | `false`   | `true` spustí záznam také pro každou třídu události, která rozšiřuje `class`. Jen pro `client_event`                                      |

Klient umí testovat biomy, `dimension`, klíče hodin, `season`, `environments`, `advancement`, `gameMode`, `worn`, `holds`, `data`, značky stage, `team`, `notTeam`, `anyTeam` a `dietAtLeast`. Neumí testovat `structures`, `caveRegions`, `gate`, `portway`, `network`, `via` ani `objective` s `scoreAtLeast`, `luckAtLeast` nebo `luckAtMost`, a záznam, který některý použije, se přeskočí s chybou. Takový záznam se zapíše do logu jako `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Ostatní klíče `when` používej stejně jako na serveru. Záznam s `when` obsahujícím `script` se také odmítne: `a client event cannot use a when script, ignoring the entry`.

#### Klientské skripty

Záznam klienta s `script` nebo `scriptFile` ho spustí na vlákně klienta pokaždé, když se událost spustí, poté co projdou jeho `filter` a `when`. Skript dostane klientský [objekt rdpl](#klientský-objekt-rdpl), `player` (u některých míst `null`) a hodnoty svého druhu:

| Druh                                                           | Skript navíc dostane                                                                                                                                 | Výsledek `"cancel"`                                                               |
| -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------- |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nic dalšího. `client_start` a `client_logout` nemají hráče, takže `player` je `null`                                                                 | Přeskočí vlastní `show`, `hide` a `sound` záznamu                                 |
| `tooltip`                                                      | `item` (zásobník), `lines` (řádky popisku jako seznam, který skript upravuje na místě), `advanced` (true při F3+H). `filter.item` vybírá předmět     | Nic                                                                               |
| `screen_open`                                                  | `screen` (krátké jméno třídy nové obrazovky, například `InventoryScreen`) a `title` (text nadpisu obrazovky z jejího `getTitle()`, může být prázdný) | Obrazovka se neotevře a pozdější záznamy neběží                                   |
| `key_press`                                                    | `key` (id keybindu)                                                                                                                                  | Přeskočí vlastní `show`, `hide` a `sound`                                         |
| `debug_text`                                                   | `left` a `right`, seznamy řádků, které balíček přidá do sloupců F3. Obsahují jen vlastní řádky balíčku, nejdřív řádky `line`, i pod BetterF3         | Nic                                                                               |
| `block_highlight`                                              | `pos` a `state` prohlíženého bloku                                                                                                                   | Skryje krabici. Bez toho zůstane krabice, kterou by záznam nakreslil tak jako tak |
| `client_event`                                                 | `event`, objekt události. Záznam se přeskočí, dokud není hráč                                                                                        | Zruší událost, pokud ji lze zrušit                                                |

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

`data/<namespace>/scripts/registries/*.json`

Název souboru si zvolíš sám, čte se jen složka a několik souborů se skládá. Skript registru přidá objekty do jednoho ze vestavěných registrů hry během načítání, což jinak balíček nedokáže. Potřebuje kategorii `content` s `load` zapnutým a `vanillaClients` vypnutým, stejně jako bloky a předměty.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

| Klíč         | Povinné         | Hodnota        | Výchozí | Co dělá                                                                                                                                |
| ------------ | --------------- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | ano             | název registru | žádný   | Registr, do kterého se přidává, například `minecraft:item` nebo `minecraft:block`. Jen vestavěné registry hry, do kterých lze přidávat |
| `script`     | jedno z dvojice | text           | žádný   | Vložený JavaScript ke spuštění                                                                                                         |
| `scriptFile` | jedno z dvojice | cesta          | žádná   | Cesta pod `scripts/` ve stejném jmenném prostoru, končící na `.js`                                                                     |

Skript běží jednou, až když se ten registr otevře pro registraci, po tom, co se zaregistrovaly všechny mody. Dostane dvě věci:

- `registry` má jednu metodu, `register(name, object)`, která přidá `object` pod `name`.
- `java(className)` vrátí třídu Javy podle úplného názvu, takže skript může objekt postavit. Každý druh skriptu ho dostane, ne jen skripty registrů. Třída, která neexistuje, selže s `The class <name> was not found`.

Skript nedostane `rdpl`, protože svět ještě neexistuje.

`register` zaloguje zprávu a objekt přeskočí; skript běží dál v těchto případech:

- objekt není druhem, který registr drží: `is not a <type>, not registering it`
- název není platné id: `could not be registered: not a valid name`
- název není v jmenném prostoru balíčku: `is not in the pack namespace <namespace>, not registering it`
- název je už obsazený: `is already registered in <registry>, skipping it`
- registr sám objekt odmítne: `could not be registered`

Úspěch zapíše `Script <name> registered <id> in <registry>`.

RDPL záznam zaloguje a ignoruje ho v těchto případech:

- chybí `registry`: `needs a registry`
- záznam nemá skript: `needs script or scriptFile`
- skripty do toho registru přidávat nemohou: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- žádný mod registr nedodává: `no mod provides the registry '<name>', ignoring it`

Skript, který selže nebo přeběhne limit, se vypne až do dalšího přenačtení.

Objekt registrovaný tímto způsobem má jen to, co mu skript dal. Blok nebo předmět stále potřebuje vlastní model, texturu a záznamy jazyka.

### Skripty v libovolné definici

Mnoho definic bere skript vedle svého klíče funkce, vždy se stejnými čtyřmi klíči skriptu:

- `script`: skript jako text, napsaný přímo na místě.
- `scriptFile`: cesta k souboru `.js` pod `scripts/`, například `"scriptFile": "scripts/greet.js"`. Dej `script` nebo `scriptFile`, ne obojí.
- `args`: objekt hodnot, které skript čte jako `args`. Jeden skript může obsloužit mnoho položek, každou s vlastními hodnotami.
- `include`: seznam cest `.js`, které se spustí jako první, ve stejném rozsahu, takže jejich funkce jsou pro skript k dispozici. Chybějící cesta zaloguje `Script <id> not found` jednou.

Klíče přicházejí ve dvou tvarech. V objektovém tvaru klíč, který bere id funkce, bere i objekt s `runs` a klíči skriptu:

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

V plochém tvaru už objekt má svůj klíč funkce, `runs` (u vypršení brány `function`), a čtyři klíče skriptu sedí vedle něj ve stejném objektu:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Místo                          | Klíče                                      | Tvar   |
| ------------------------------ | ------------------------------------------ | ------ |
| Dialog                         | `opens`, `closes`                          | Objekt |
| Zakázka                        | `wins`                                     | Objekt |
| Nastavení šablony světa        | `pregenRuns`, `resetRuns`                  | Objekt |
| Nájezd                         | `starts`, `onWave`, `wins`, `loses`        | Objekt |
| Tým                            | `leadRuns`                                 | Objekt |
| Výsledek deskové hry           | `wins`, `loses`, `draws`                   | Objekt |
| Balíček, jeden záznam na kartu | `runs`                                     | Objekt |
| Expozice                       | `onClear`, a `onEnter` úrovně              | Objekt |
| Reakce v tekutině              | `function`                                 | Objekt |
| Pravidlo zóny                  | `enter`, `leave`                           | Objekt |
| Ohňostroj                      | `detonate`                                 | Objekt |
| Soubor hodnosti mobů           | `runs`                                     | Ploché |
| Soubor zranění                 | `runs`                                     | Ploché |
| Soubor výměny spawnu           | `runs`                                     | Ploché |
| Soubor plánu                   | `runs`                                     | Ploché |
| Stupeň variety jídla           | `runs`                                     | Ploché |
| Vstup do fáze entity           | `runs` a `leaveRuns`, jeden skript pro obě | Ploché |
| Karta                          | `runs`                                     | Ploché |
| Odpověď dialogu                | `runs`                                     | Ploché |
| Pravidlo dropu bloku           | `runs`                                     | Ploché |
| Položka dropu moba             | `runs`                                     | Ploché |
| Vypršení brány                 | `function`, uvnitř `onExpire`              | Ploché |
| Příkaz balíčku                 | `runs`                                     | Ploché |

Když jsou dány funkce i skript, funkce běží první, pak skript. Výjimkou jsou karta, odpověď dialogu a vypršení brány: tam běží skript první a když vrátí `"cancel"`, funkce neběží.

`when` karty, brány, zóny, pravidla výroby, začátku nebo odpovědi dialogu, dropu bloku, dropu moba nebo lootu hráče bere také člena `script`, vedle svých klíčů JSON. Skript vrací true nebo false a podmínka platí jen tehdy, když vrátí true. U dropu moba `when` posuzuje moba, který skript vidí jako `entity`.

Skript, který vrátí `"cancel"`, zruší událost, kde se to dá zrušit: pravidlo zranění (bez poškození), vypršení brány (hráč zůstane po zbytek toho pobytu), karta, odpověď dialogu (odmítnuta a uzel se vykreslí znovu), skript dropu bloku nebo moba (dropy se smažou) a pravidlo výroby (výroba je odmítnuta).

Skript, který selže, se počítá jako žádná změna, takže rozbitý skript nikdy nerozbije definici kolem sebe. Každé selhání zaloguje chybu s výpisem zásobníku skriptu, až do limitu `errorLogLimit` nastaveného v konfiguraci módu; potom se chyby skriptu už neloguji, dokud se nenačte znovu. Znovunačtení vymaže `memory`, naplánované funkce a zkompilované skripty naráz.

### Kam patří soubory skriptů

Všechny skripty leží pod složkou `scripts/` balíčku. Záznamy událostí jdou do `scripts/events/`. Soubor `.js` může být kdekoli pod `scripts/` a hodnota `scriptFile` je jeho cesta uvnitř složky jmenného prostoru, takže `"scriptFile": "scripts/trophy_altar.js"` čte `<namespace>/scripts/trophy_altar.js`.

Stejným způsobem pojmenovávají skript pomocí `script` nebo `scriptFile` také:

- předmět (viz [Předměty](03-blocks-and-items-1.md#předměty))
- soubor s přepisem receptu (viz [Výměna receptů](04-crafting-loot-and-trade.md#výměna-receptů))
- příkaz balíčku (viz [Příkazy](09-control-2.md#příkazy))

Skript předmětu běží na serveru, když hráč s předmětem klikne pravým tlačítkem. Dostane `rdpl`, `item` (svazek v té ruce) a `hand` (text `MAIN_HAND` nebo `OFF_HAND`). Výsledek `"cancel"` přeskočí jen `cooldown` předmětu. Samotný pravý klik se nezruší.

Skript příkazu dostane `rdpl`, `sender` (metody viz [Příkazy](09-control-2.md#příkazy)) a jednu proměnnou pro každý argument.

Záznamy klientských skriptů jdou do `scripts/client/`, jejich soubory `.js` žijí pod `scripts/` jako ostatní a `scriptFile` je pojmenovává stejně. Čte je klient, ne server, a jsou součástí [Události klienta](#události-klienta). Soubor HUD může pro část pojmenovat také skript, viz [Skripty HUD](#skripty-hud). F3+T je načte znovu: prohledá balíčky, vymaže zkompilované skripty, počítání selhání, `memory()` klienta a naplánované funkce a soubory přečte znovu.

### Objekt rdpl

Skript dosáhne na hru přes `rdpl`. Jeho členové:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Člen                                                 | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Hráč, nebo `null`, když událost žádného nemá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `level`                                              | Svět                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `runCommand(command)`                                | Spustí příkaz jako hráč, nebo na spawnu světa, když žádný není, na úrovni oprávnění 2. Vrátí true při úspěchu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `give(item, count)`                                  | Dá hráči daný počet předmětu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `actionbar(text)`                                    | Ukáže text na akční liště hráče. Bez hráče nedělá nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `cooldown(item, time)`                               | Dá předmět hráči do cooldownu na daný čas, počet ticků, nebo text jako `"500ms"` nebo `"1.5s"` (viz `schedule`). Bez hráče nic neudělá. Neznámý předmět nebo čas, který není číslo ani takový text, vyhodí chybu skriptu v každém případě                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `card(id, "key=value", ...)`                         | Ukáže hráči kartu s jejími argumenty. Vrátí false u neznámého id karty nebo bez hráče, jinak true. Argument, který není ve tvaru `key=value`, se ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `schedule(time, function)`                           | Spustí funkci po tomto čase, a to nejméně 1 tick později. Čas je počet ticků, nebo text čísla a `ms` nebo `s`, například `"500ms"` nebo `"0.3s"`, které smí být desetinné. Text počítá 20 ticků za sekundu a zaokrouhluje nahoru, takže `"3s"` je 60 ticků, `"500ms"` je 10, `"0.3s"` je 6 a `"1ms"` je 1. Jiný text, například `"junk"`, je chyba skriptu, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, a nic se nenaplánuje. Naráz může čekat nejvýše 1000 funkcí, další se zahodí. Přenačtení nebo zastavení serveru frontu vyprázdní. Funkce naplánovaná událostí s hráčem se zahodí, pokud je hráč v okamžiku spuštění offline                                                     |
| `data()`, `data(player)`, `teamData(name)`           | Uložené úložiště s `get`, `set`, `has` a `remove`. Drží text, čísla, true/false, objekty, pole, stacky předmětů a NBT složky a je uloženo v úložišti světa. `get` vrátí objekt nebo pole jako novou kopii, takže změnu je třeba zapsat zpět přes `set`; stack se vrátí jako stack předmětů. `set` vyhodí chybu skriptu, pojmenuje klíč a ponechá starou hodnotu, když hodnota obsahuje funkci nebo jiný objekt Javy, objekt s klíčem `rdpl_type`, objekt, který obsahuje sám sebe, má víc než 16 úrovní vnoření, nebo zabírá po uložení víc než 64 KB. Číslo se uloží jako číslo, nikdy jako bajt. `data()` je úložiště světa, `data(player)` hráče a `teamData(name)` týmu. `data()` a `teamData` vrátí `null`, když svět nemá úložiště. `data(player)` vyhodí chybu skriptu, když hráč není |
| `clearData(scope)`                                   | Vyprázdní uložené úložiště. Rozsah je `"world"`, `"player"` pro hráče, pro kterého skript běží, nebo `"team:<name>"`. Jakýkoli jiný rozsah vyhodí chybu skriptu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `stack(item, count)`, `stack(saved)`                 | Vytvoří stack předmětů z id, například `minecraft:diamond`, a počtu, nebo z NBT složky uložené přes `data()`. Neznámý předmět, počet menší než 1 nebo prázdná uložená složka vyhodí chybu skriptu. Na této verzi není `stack(item, count, meta)`, protože předměty nemají metadata: pojmenuj přímo předmět, například `minecraft:white_wool`. Stack má všechny metody stacku předmětů                                                                                                                                                                                                                                                                                                                                                                                                         |
| `sync(name, value)`                                  | Nastaví synchronizovanou hodnotu hráči, nebo světu, když událost žádného hráče nemá. Hodnota je text, číslo nebo true/false. Vrátí true, když se nastaví, a false, když pravidla odmítnou, což řekne log. Jiná hodnota vyhodí chybu skriptu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `syncTo(player, name, value)`                        | Totéž pro jiného hráče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `syncAll(name, value)`                               | Totéž pro svět                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `unsync(name)`                                       | Odstraní hodnotu hráče, nebo světa, když událost žádného hráče nemá. Vrátí true, když nějaká byla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `synced(name)`                                       | Přečte synchronizovanou hodnotu: hráčovu vlastní, pak světovou, pak výchozí. Když událost žádného hráče nemá, zkontroluje jen světovou, pak výchozí. Vrátí `null`, když není nastavena žádná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Ověří, přidá nebo odebere stage: stage GameStages, nebo značku na hráči, podle toho, jak ji balíček zvolí přes poskytovatele stage (viz [Možnosti balíčku](02-how-packs-work.md#možnosti-balíčku)). Bez hráče `hasStage` vrátí false a ostatní dvě nedělají nic. Značky, které balíček nastaví, přežijí smrt                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `teamMembers()`                                      | Seznam hráčů online v týmu hráče, jen pro čtení. Bez hráče je prázdný                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `score(objective)`, `setScore(objective, value)`     | Přečte nebo nastaví skóre hráče v objektivu scoreboardu. Bez hráče `score` vrátí 0 a `setScore` nedělá nic. `setScore` vyhodí chybu skriptu u neznámého objektivu, s hráčem i bez něj                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `addScore(objective, points)`                        | Připíše body hráči na cíli skóre v souboru `scores` balíčku, stejně jako zabití nebo karta, takže se uplatní `individuals`, `teamTotals`, `ends` a dimenze pravidla a kolo, které dosáhne svého skóre, skončí. Nic nedělá pro cíl, který žádný balíček neobodovává, po skončení kola nebo bez hráče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `hasAdvancement(id)`                                 | True, když hráč pokrok má                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rank(entity)`                                       | Klíč hodnosti moba, kterou entita získala, například `mypack:elite`, nebo prázdný řetězec, když žádnou nemá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hearts()`                                           | Srdce hráče podle pravidel srdcí, například `10`; bez hráče `0`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `weight(player)`                                     | Nesená váha hráče podle pravidla vah předmětů, tak jak ji počítá ukazatel váhy. 0, když nejsou definované žádné váhy, nebo pro hráče, které pravidlo nepočítá, například hráče v kreativním režimu, pokud není nastaveno `creative`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `world.scan(player, match)`                          | Spočítá odpovídající předměty v inventáři hráče a v shulker boxech v něm. `match` je id předmětu, tvar `#`, nebo funkce, která dostane každý stack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.scanAt(x, y, z, match)`                       | Totéž pro blok kontejneru na dané pozici                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.scanAt(who, match)`                           | Stejný počet, pro úložiště předmětů entity. `who` je entita nebo její UUID jako text. Vrátí 0, když entita není načtená nebo nemá úložiště                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.capability(x, y, z, type)`                    | Handler bloku na dané pozici pro `"items"`, `"fluids"` nebo `"energy"`. Nejdřív se ptá bloku bez strany, pak každé ze šesti stran. `"items"` funguje i u každého prostého inventářového bloku. Vrátí `null`, když chunk není načtený, blok takový handler nemá, nebo je `type` cokoli jiného                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.biome(x, y, z)`                               | Id biomu na dané pozici, například `minecraft:plains`. Vrátí `null`, když pozice není načtená                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `world.nearest(kind, x, y, z)`                       | Nejbližší struktura tohoto druhu jako objekt s `x`, `y` a `z`, nebo `null`. `kind` je název struktury, kterou RDPL umístil, tytéž názvy, které přijímá `/rdpl goto`. Čte jen místa, která RDPL už zaznamenal, takže svět nikdy neprohledává; vanilla struktury se hledají příkazem `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.dimension()`                                  | Jen pro čtení pohled na vlastnosti dimenze světa s `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (názvy aktivních prostředí) a `season` (název sezóny, nebo `null`). Dimenze bez definice hlásí vanilla hodnoty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environment(dimension)`                             | Názvy aktivních prostředí dimenze s tímto id, například `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `season(dimension)`                                  | Název aktuální sezóny dimenze s tímto id, nebo `null`, když dimenze sezóny nemá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `claimAt(pos)`                                       | Jméno vlastníka claimu na dané pozici, nebo prázdný řetězec                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.placeStructure(template, x, y, z)`            | Položí šablonu struktury na pozici. Vrátí false, když taková šablona není                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `world.summon(id, x, y, z, nbt)`                     | Spawne entitu na pozici, s volitelným NBT. Špatné NBT vyhodí chybu skriptu (`Bad entity NBT`). Vrátí false, když entitu nelze vytvořit. Při prázdném NBT dostane mob stejné nastavení spawnu jako příkaz `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `run(kind, id, args)`                                | Spustí hráči kartu, dialog, bránu, příkaz, kolo nebo zónu. `args` je objekt dvojic `key` a `value`, které dostane karta; ostatní druhy ho ignorují. Vrátí false a zaloguje proč, když balíček takové id nemá nebo je potřeba hráč a chybí. Jakýkoli jiný druh zaloguje `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `loot(table)`                                        | Vylosuje loot tabulku s tím id, například `minecraft:chests/simple_dungeon`, na pozici hráče (bez hráče na spawnu světa) a vrátí stacky jako seznam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `def(kind, id)`                                      | Načtený JSON definice toho druhu, například `cards` nebo `dialogs`, jen ke čtení. Objekt je zmrazený, takže měň kopii. Vrátí `undefined` a zaloguje proč u neznámého druhu, chybějícího nebo neplatného souboru, nebo když neběží žádný skript                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `emit(name, values)`                                 | Spustí událost skriptu `pack:<name>` pro záznamy v `scripts/events`, které ji pojmenovávají, s `values` jako jejich navázanými hodnotami. Vrátí true, když ji některý z nich zruší, jinak false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

#### Klientský objekt rdpl

Klientský skript dostane menší `rdpl`. Členy serveru `data`, `runCommand`, `give`, `summon` a `sync` a zbytek tabulky výše tam neexistují; volání některého z nich je chybou skriptu, která ho jmenuje.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

Skript události, skript předmětu a naplánovaná funkce dostanou kromě `java` jen tyto:

- objekt `rdpl`
- hodnoty, které jim událost předá (viz tabulka druhů událostí)
- cokoli vrátí metody těchto objektů

Každý skript dostane `java(className)`, bez ohledu na svůj druh. Vrátí třídu s tímto úplným názvem, například `net.minecraft.world.item.Item`, takže skript může volat její statické metody nebo postavit objekt přes `new`. Lze si vyžádat jakoukoli třídu, kterou hra umí načíst, bez seznamu povolených, a žádná třída se neodmítá, včetně `java.lang.Runtime` a reflexních objektů. Třída, která ještě není načtená, se načte a inicializuje tímto voláním. Název, který není třídou, selže s `The class <name> was not found`. Třída, která potřebuje třídu, kterou tato strana nemá, například server používající třídu, jejíž metody pojmenovávají typy jen pro klienta, selže s `The class <name> cannot be used on this side`, pojmenuje chybějící třídu a server dál běží. `Packages` neexistuje v žádném skriptu.

`rdpl.implement(interfaceName, methods)` vrátí objekt Javy, který implementuje rozhraní s tímto úplným názvem, takže skript může předat posluchače třídě Javy, která ho očekává. `methods` je objekt, jehož funkční vlastnosti jsou metodami rozhraní, například `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Volání do objektu spustí odpovídající funkci na vlákně serveru, pod stejným časovým limitem a rozpočtem tiků jako každý jiný běh skriptu. Argumenty dojdou do funkce jako hodnoty skriptu a její výsledek se převede na návratový typ metody. Metoda, kterou objekt nemá, spustí výchozí metodu rozhraní, pokud ji má; jinak vrátí nulovou hodnotu svého návratového typu (0, false nebo null) a zapíše jeden řádek do logu. `equals`, `hashCode` a `toString` působí na objekt samotný. Volání z jiného vlákna než vlákna serveru skript nespustí, vrátí nulovou hodnotu a zapíše jeden řádek do logu. Funkce, která vyhodí chybu, se zapíše do logu jako každá chyba skriptu a volání vrátí nulovou hodnotu.

### Limity

- Běh se zastaví po 50 ms a chyba v logu pojmenuje skript. Engine kontroluje hodiny každých 10000 instrukcí, takže běh může limit lehce překročit.
- `try`/`catch` neudrží běh při životě za tento limit.
- Chyby se zapisují s cestou skriptu v balíčku. Nikdy neshodí hru.
- `every` a filtry se kontrolují před během skriptu, což drží náklady nízko.
- Skripty se zkompilují jednou a drží v mezipaměti až do `/rdplserver reload`.
- Klientský skript se zastaví po 5 ms na běh. Pro to není žádné nastavení a platí stejná kontrola času po 10000 instrukcích, takže může kousek přesáhnout.
- Skript, který selže nebo běží moc dlouho třikrát za sebou, se vypne až do dalšího přenačtení. Čistý běh počítání začne znovu a selhání se počítají proti skriptu, takže skript `tooltip`, který selže při každém najetí myší, je vypnut po třech najetích. Na serveru rozhoduje `disableOnError`, které druhy to dělají.
- Klientský skript, který je vypnut nebo selže, se jen zapíše do `logs/rdpl.log` v herní složce klienta. Nikomu se to v chatu neoznámí.
- Zpráva odeslaná přes `rdpl.send` má nejvýš 2048 bajtů JSON pod jménem nejvýš 96 znaků a server přijme jednu na hráče za každých `every` ticků. Viz [Zprávy od klienta](#zprávy-od-klienta).

Tyto limity se nastavují v kategorii `scripts` konfigurace:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| Nastavení               | Typ                                | Výchozí | Co dělá                                                                                                                                                                                                                                                                                    |
| ----------------------- | ---------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `disableOnError`        | seznam druhů událostí, nebo `none` | prázdné | Druhy, které vypnou skript až do dalšího načtení, když selže nebo běží příliš dlouho. Prázdné ponechá výchozí: každý druh kromě `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` a `player_login`. `none` nevypne žádný skript. Seznam nahrazuje výchozí sadu |
| `errorLogLimit`         | celé číslo, `0` bez limitu         | `0`     | Kolik chyb log jmenuje pro jeden skript. Při limitu jeden řádek napíše, že skript jich zaznamenal tolik, a jeho další chyby se nezapisují až do dalšího načtení                                                                                                                            |
| `timeLimitMs`           | milisekundy, nejméně 1             | `50`    | Jak dlouho smí jeden běh skriptu trvat, než je zastaven                                                                                                                                                                                                                                    |
| `tickBudgetMs`          | milisekundy, `0` bez limitu        | `0`     | Nejvíce, kolik smějí všechny skripty dohromady použít v jednom ticku serveru. Běh skriptu, který by měl začít až po tomto limitu, počká na další tick a naplánované funkce, které jsou na řadě, čekají ve frontě na něj                                                                    |
| `maxScheduledPerScript` | celé číslo, `0` bez limitu         | `0`     | Kolik naplánovaných funkcí smí jeden skript mít najednou čekajících. Další se zahodí                                                                                                                                                                                                       |
| `respectClaims`         | `true` nebo `false`                | `false` | `true`: `placeStructure`, `summon`, tvar s pozicí u `capability` a u `scanAt` odmítnou místo uvnitř claimu, na kterém hráč skriptu stavět nesmí. Bez hráče odmítne každý claim. `false` claimy ignoruje                                                                                    |
| `stopOnCancel`          | `true` nebo `false`                | `true`  | `true`: záznam `mod_event` nebo hook zastaví svou událost u prvního zrušení. `false`: zbylé záznamy se dál spustí. Každá jiná událost vždy zastaví u prvního zrušení                                                                                                                       |

## Vrstva ovládání

*ovládání*

Vše, co generování zastavuje nebo mění, je rozděleno do skupin a každá skupina má v kategorii `control` konfigurace jeden klíč se třemi hodnotami:

| Hodnota   | Co znamená                                                      |
| --------- | --------------------------------------------------------------- |
| `default` | Rozhoduje balíček. Výchozí hodnoty módu doplní, co chybí        |
| `global`  | Nastavení balíčků se ignorují a použijí se výchozí hodnoty módu |
| `off`     | Skupina je zcela vypnutá a žádný balíček ji nemůže zapnout      |

Skupiny jsou `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` a `server`.

Nastavení se řeší v pořadí **sekce biomu → světová šablona → výchozí hodnoty**. Konfigurace rozhoduje jen o tom, kdo vyhraje; nastavení samotná patří do bloku `settings` světové šablony. Starší verze je čtou i z konfigurace: hodnota tam zapsaná se ignoruje, takže ji přesuň do světové šablony:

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

Když je `control` skupiny na `default`, tyto hodnoty vyhrávají, na `global` se ignorují a použijí se výchozí hodnoty módu, a na `off` celá skupina nedělá nic, ať balíček říká cokoli. Klíč, který šablona jmenuje a který nic nečte, je jednou zmíněn varováním v logu, stejně jako klíč v sekci `biomes`, který není nastavením vesnice.

Soubor konfigurace je `config/resourcedatapackloader-common.toml`. Každý klíč níže označený **jen konfigurace** tam nese stejné jméno pod svou kategorií a seznam se zapisuje jako seznam TOML, který používá formát konfigurace hry.

## Co dělá která skupina

*ovládání*

Každé nastavení níže se čte přes svou skupinu, takže klíč `control` skupiny rozhoduje, zda se hodnota balíčku přečte. Nastavení, které smí balíček nastavit, se objeví v bloku `settings` světové šablony pod stejným jménem; to označené **jen konfigurace** se čte pouze z konfigurace a balíček, který ho zapíše, je varován a ignorován.

### Rudy

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` rozhoduje o této skupině. Blokování generování rud podle módu a podle typu rudy.

| Nastavení                        | Typ                   | Výchozí         | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| -------------------------------- | --------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | boolean               | `false`         | `true`: zabrání každému módu i samotnému Minecraftu generovat rudy. Generovat dál smějí jen módy v oreWhitelist. Ruda je umístěný prvek postavený na prvku rudy nebo rozptýlené rudy hry, tedy těch, pro které 1.12.2 vyvolávalo svou událost rudy, což pokrývá rudy Minecraftu a většiny módů, hlínu, štěrk a druhy kamene. Vlastní položky worldgenu balíčku se nikdy neblokují, ani tímto, ani oreTypes. `false`: žádné rudy se neblokují |
| `logBlockedOres`                 | boolean               | `true`          | `true`: zapíše do logu, kdy je poprvé odmítnut každý mód a typ rudy. `false`: nic se nezapisuje                                                                                                                                                                                                                                                                                                                                              |
| `oreWhitelist`                   | seznam id módů        | `["minecraft"]` | Módy, které smějí generovat rudy, i když je `blockOres` `true`                                                                                                                                                                                                                                                                                                                                                                               |
| `prospectItems`                  | seznam                | prázdný         | Předměty, které při rozbití bloku plížícím se hráčem prozkoumávají položky worldgenu tvaru žíly, jako item=entry\|entry[,radius in chunks] nebo item=*[,radius], např. minecraft:compass=iron_vein\|coal_seam nebo mypack:rod=*,12. Hlášení jmenuje rudu a světovou stranu                                                                                                                                                                   |
| `prospectItemsAreBlacklist`      | boolean               | `false`         | `true`: seznam každého předmětu obsahuje záznamy, které nečte. `false`: seznam každého předmětu obsahuje záznamy, které čte                                                                                                                                                                                                                                                                                                                  |
| `prospectDrops`                  | boolean               | `false`         | `true`: z bloku rozbitého v režimu průzkumu stále padají předměty a zkušenosti. `false`: vzorek přijde nazmar                                                                                                                                                                                                                                                                                                                                |
| `prospectSlow`                   | celé číslo, 1 až 100  | `2`             | Kolikrát déle trvá plížícímu se hráči s označeným předmětem rozbití bloku. `1` je normální rychlost                                                                                                                                                                                                                                                                                                                                          |
| `prospectWear`                   | celé číslo, 2 až 1000 | `2`             | Kolikanásobek běžného opotřebení stojí nástroj rozbití při průzkumu. `2`, dvojnásobek, je nejnižší povolená hodnota a předmět bez výdrže neplatí nic                                                                                                                                                                                                                                                                                         |
| `oreTypes`                       | seznam                | prázdný         | Typy rud, na které se to vztahuje, ať je generuje kdokoli a ať whitelist říká cokoli. Známé typy: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM pro jakoukoli jinou rudu                                                                                                                                                                     |
| `oreTypesAreBlacklist`           | boolean               | `true`          | `true`: typy v `oreTypes` jsou blokované. `false`: generují se jen tyto typy                                                                                                                                                                                                                                                                                                                                                                 |
| `blockOreDimensions`             | seznam                | prázdný         | Dimenze, na které se blokování rud vztahuje, přičemž prázdné znamená všechny. Dimenze mimo rozsah se nedotkne vůbec, takže tam rudy jiného módu generují, zatímco Overworld zůstává blokovaný                                                                                                                                                                                                                                                |
| `blockOreDimensionsAreBlacklist` | boolean               | `false`         | `true`: uvedené dimenze zůstanou nedotčené. `false`: jen uvedené dimenze jsou dotčené                                                                                                                                                                                                                                                                                                                                                        |

### Biomy

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` rozhoduje o této skupině. Blokování biomů podle módu a podle jména a to, čím se nahradí.

| Nastavení                          | Typ            | Výchozí                   | Co dělá                                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------- | -------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | boolean        | `true`                    | `true`: zapíše do logu počet zablokovaných biomů za mód. `false`: nic se nezapisuje                                                                                                                                                                                                                                                                         |
| `blockBiomes`                      | boolean        | `false`                   | `true`: zabrání generování každého biomu kromě biomů módů v biomeWhitelist. Blokované biomy se stanou biomem prázdnoty, nebo tím, co určují role a záložní biom světové šablony. Blokování každého biomu, zatímco je světová šablona prázdná, bez rolí a s výchozí prázdnotou, udělá z voidWorldDimensions svět prázdnoty. `false`: žádný biom se neblokuje |
| `biomeWhitelist`                   | seznam id módů | `["minecraft"]`           | Módy, jejichž biomy se stále generují, i když je `blockBiomes` `true`. Biom balíčku používá namespace balíčku                                                                                                                                                                                                                                               |
| `biomeNames`                       | seznam         | prázdný                   | Biomy, na které se to vztahuje, podle id, např. minecraft:birch_forest, nebo podle jména, které hra ukazuje, např. Březový les. Jako blacklist jsou blokovány, ať patří komukoli. Jako whitelist biom na seznamu stále potřebuje svůj mód v biomeWhitelist, dokud je `blockBiomes` `true`                                                                   |
| `biomeNamesAreBlacklist`           | boolean        | `true`                    | `true`: jména v `biomeNames` jsou blokována. `false`: generují se jen tato jména                                                                                                                                                                                                                                                                            |
| `blockBiomeDimensions`             | seznam         | `["minecraft:overworld"]` | Dimenze, na které se blokování biomů vztahuje. Prázdné znamená všechny                                                                                                                                                                                                                                                                                      |
| `blockBiomeDimensionsAreBlacklist` | boolean        | `false`                   | `true`: blokování uvedené dimenze přeskočí. `false`: vztahuje se jen na ně                                                                                                                                                                                                                                                                                  |

`biomeNames`, `biomeWhitelist` a `flatBedrockBiomes` berou vedle obyčejných jmen také položky se vzorem a kombinované položky. Tohle blokuje badlands a každý biom, jehož jméno v registru končí na `ocean`, a každý biom se slovem `ocean` ve jméně, který je buď hluboký oceán, nebo studený oceán:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Položka                  | Odpovídá                                                                                                                                                |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | Přátelské jméno nebo celé jméno v registru, bez ohledu na velikost písmen                                                                               |
| `"#tag"`                 | Biomy v tagu biomu, například `#minecraft:is_ocean`, nebo ve slově typu biomu, například `#ocean`. Nejsou v `biomeWhitelist`                            |
| `{"regex": "<pattern>"}` | Biomy, jejichž celé jméno v registru, například `minecraft:deep_ocean`, odpovídá celému vzoru. V `biomeWhitelist` položka testuje biom, ne jeho id módu |
| `{"and": [<entries>]}`   | Biomy, na které sedí každá položka uvnitř                                                                                                               |
| `{"or": [<entries>]}`    | Biomy, na které sedí alespoň jedna položka uvnitř                                                                                                       |

Položka uvnitř `and` nebo `or` je prosté jméno, nebo jiný objekt. Vzor, který není platným regulárním výrazem, se zaloguje spolu se souborem, seznamem a vzorem a jeho položka se ignoruje. Vzor, který neodpovídá žádnému zaregistrovanému biomu, se zaloguje také. Celou tabulku najdeš na referenční stránce.

#### Prvky a jezera podle biomu

*co dělá která skupina*

**Položka biomu může odebrat prvky světa a přidat jezero.** Objekt `biomes` uvnitř `settings` bere položku pro každý biom, pojmenovaný podle jeho id nebo přátelského jména. `remove_features` vypisuje prvky, které se v biomech pojmenovaných položkou přestanou generovat. `lakes` v nich přidá jezero zvoleného bloku.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| Klíč              | Typ        | Výchozí | Co dělá                                                                                                                                                                                                                        |
| ----------------- | ---------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `remove_features` | seznam id  | žádný   | Umístěné prvky, které se v biomech pojmenovaných položkou přestanou generovat, podle id, například `minecraft:trees_plains`. Id, na které nesedí žádný umístěný prvek hry, módu nebo balíčku, se zaloguje jednou a ignoruje se |
| `lakes`           | objekt     | žádný   | Přidá jezero z `block` v biomech pojmenovaných položkou jako vlastní umístěný prvek. Lávové jezero leží pod zemí, jezero jakéhokoli jiného bloku na povrchu                                                                    |
| `lakes.block`     | id bloku   | žádný   | Blok, kterým se jezero naplní, `minecraft:water`, `minecraft:lava` nebo jiný blok. Povinné                                                                                                                                     |
| `lakes.chance`    | celé číslo | `4`     | Jeden chunk z tolika dostane jezero. `1` je každý chunk. Hodnota, která není celé číslo 1 nebo víc, se zaloguje a použije se `4`                                                                                               |

### Generátory

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` rozhoduje o této skupině. Blokování worldgenu jiných módů podle módu a podle toho, co vytváří. Generátor je umístěný prvek, který vlastní namespace jeho id; vlastní prvky Minecraftu, prvky tohoto módu a položky worldgenu balíčku se nikdy neblokují.

| Nastavení                              | Typ                          | Výchozí                   | Co dělá                                                                                                                                                                                                                                                                                       |
| -------------------------------------- | ---------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | boolean                      | `false`                   | `true`: zabrání každému módu generovat přes jeho vlastní umístěné prvky, čímž módy přidávají slizové ostrovy, jeskynní krystaly a podobně. Generují se jen módy v generatorWhitelist. `false`: žádný generátor se neblokuje                                                                   |
| `generatorWhitelist`                   | seznam id módů               | `["minecraft"]`           | Módy, které smějí generovat, i když je `blockWorldGenerators` `true`                                                                                                                                                                                                                          |
| `blockedGenerators`                    | seznam id módů nebo částí id | prázdný                   | Jednotlivé generátory blokované napřímo, ať whitelist říká cokoli, podle id módu nebo části id umístěného prvku                                                                                                                                                                               |
| `blockGeneratorDimensions`             | seznam                       | `["minecraft:overworld"]` | Dimenze, na které se blokování generátorů vztahuje. Prázdné znamená všechny                                                                                                                                                                                                                   |
| `blockGeneratorDimensionsAreBlacklist` | boolean                      | `false`                   | `true`: blokování uvedené dimenze přeskočí. `false`: vztahuje se jen na ně                                                                                                                                                                                                                    |
| `generatorTypes`                       | seznam                       | prázdný                   | Typy, na které se to vztahuje, ať generátor vlastní kdokoli a ať whitelist říká cokoli: `ores`, `structures`, `flora`, `lakes`, `terrain`, nebo `unknown` pro ty, kterým nic neodpovídalo. Typ se určuje podle slov v id prvku, takže `crystal_ore` jsou rudy a `slime_island` jsou struktury |
| `generatorTypesAreBlacklist`           | boolean                      | `true`                    | `true`: typy v `generatorTypes` jsou blokované. `false`: generují se jen tyto typy                                                                                                                                                                                                            |
| `generatorTypeMap`                     | seznam `pattern=type`        | prázdný                   | Typy pro generátory, které id nepopisuje, přičemž pattern je id módu nebo část id prvku, např. mymod=ores. Namapované položky se kontrolují před vestavěnými slovy, takže opraví i ten, který slova přečetla špatně                                                                           |
| `logBlockedGenerators`                 | boolean                      | `true`                    | `true`: zapíše do logu každý generátor s typem, který dostal, když je poprvé zablokován. `/rdplserver generators` ukazuje průběžné součty podle módu a typu. `false`: pro něj se do logu nezapisuje žádný řádek                                                                               |

### Náhrady

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` rozhoduje o této skupině. Nahrazování bloků v chuncích, které už existují.

| Nastavení                                | Typ                       | Výchozí | Co dělá                                                                                                                                                                                                                                                      |
| ---------------------------------------- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockReplacements`                      | seznam                    | prázdný | Bloky vyměněné v chuncích při jejich načtení, zapsané jako block=block s volitelným stavem na kterékoli straně, např. minecraft:andesite=minecraft:stone nebo minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Každý chunk se zpracuje jednou, i nové |
| `blockReplacementDimensions`             | seznam                    | prázdný | Dimenze, na které se to vztahuje. Prázdné znamená všechny                                                                                                                                                                                                    |
| `blockReplacementDimensionsAreBlacklist` | boolean                   | `false` | `true`: nahrazování uvedené dimenze přeskočí. `false`: vztahuje se jen na ně                                                                                                                                                                                 |
| `blockReplacementMinHeight`              | celé číslo, -2032 až 2031 | `-64`   | Nejnižší y, na které se dívá                                                                                                                                                                                                                                 |
| `blockReplacementMaxHeight`              | celé číslo, -2032 až 2031 | `319`   | Nejvyšší y, na které se dívá                                                                                                                                                                                                                                 |
| `blockReplacementKey`                    | řetězec                   | `0000`  | Změň ho a každý chunk projde nahrazováním znovu                                                                                                                                                                                                              |
| `logBlockReplacements`                   | boolean                   | `true`  | `true`: zapíše do logu, kdy se poprvé provede každá náhrada, a součet, když svět dožene. `false`: nic se nezapisuje                                                                                                                                          |

### Vesnice a města

*co dělá která skupina*

`control.villages` rozhoduje o této skupině. Ulice měst a vesnic, které balíček klade: jejich tvar, výzdoba, mosty, tunely, koleje, pozemky a náměstí.

#### Cesty vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**Míchání bloků.** Některá nastavení bloků berou místo jednoho bloku směs: bloky oddělené čárkami, za každým mezera a váha, jako v `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Blok bez váhy se počítá jednou. Každý položený blok losuje směs ze seedu světa a svého místa, takže stejný svět vždy postaví stejný vzor. Směs berou nastavení `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` a `villageSewerMossBlock`. Každé další nastavení bloku používá celou dobu první blok ze směsi.

| Nastavení                  | Typ                    | Výchozí                | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------- | ---------------------- | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | text                   | prázdný                | Povrch vozovky, když terrainAdaptation klade městské cesty. Prázdné ponechá blok, který by použil biom: pískovec nad pískem, terakota v pustině, udusaná cesta nad zemí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathExtraWidth`    | celé číslo, 0 nebo víc | `0`                    | Bloky šířky vozovky navíc na každé straně nad obvyklé 3, když terrainAdaptation klade cesty. Rozšiřuje samotné ulice, takže bloky domů mezi nimi ustupují od širokých vozovek                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageBlockSizes`        | seznam `size=weight`   | prázdný                | Jak hluboké jsou bloky domů mezi rovnoběžnými ulicemi města, losováno jednou na čtvrť z polohy jejího náměstí. Prázdné nastaví každý blok na největší pozemek, který balíček dodává                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageCitySpacing`       | celé číslo, 0 až 256   | `16`                   | Jak daleko od sebe se zasévají městské čtvrti, ve čtvrtích dimenzovaných podle pozemků (dvojnásobek největšího pozemku plus náměstí a ulice na každé straně, zaokrouhleno nahoru na 16 bloků, nejméně 96): jedna čtvrť v každém čtverci o tolika čtvrtích nese město a při 1 je jím každá čtvrť, náměstí se studnou uprostřed a ulicemi z něj, které navazují na ulice další čtvrti. 0 nezasévá žádné. Když ho balíček nenastaví, nastaví ho `structureSpacing` villages=chunky, nejméně 9 chunků. Čtverec založí své město na své nejplošší čtvrti, nejvýš 10 bloků od nejvyššího bodu k nejnižšímu, v biomu vesnice (vybírá je `structureBiomes` villages=) a ne tam, kde by mohlo začít lesní sídlo; `structureSeparation`, `structureMinDistanceFromSpawn` a `structureMost` villages= drží města od sebe tak, jak držely vesnice, a `structureAt` villages=x,z zakládá města jen tam, kam je připne. Město roste jen na čtvrti v dosahu své první studny, jejichž země stoupá nejvýš o 6 bloků a zůstává nad čarou vody, a město o dvou nebo méně pozemcích a studnách se nepostaví |
| `villagePathAlleyBlock`    | blok                   | prázdný                | Povrch uličky, cesty příliš úzké, než aby nesla čáry a chodníky. Ulička vede mezi chodníky ulic, které potkává, a žádný nenese, a kde se setkává s ulicí, nenamaluje se přechod. Prázdné klade uličky z bloku vozovky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathAlleyChance`   | celé číslo, 0 nebo víc | `0`                    | Procentní šance, že se ulice položí jako ulička místo v plné šířce. 0 neklade žádné uličky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathMinimumWidth`  | celé číslo, 0 nebo víc | `0`                    | Nejužší povolená ulice. Ulice, která by se položila užší, se nepoloží vůbec a čtvrť se rozloží kolem mezery. 0 nikdy neodmítne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathFlatRun`       | celé číslo, 0 nebo víc | `6`                    | Ulice drží každý sklon alespoň tolik bloků, než udělají stupeň, ukotveno k souřadnicím světa, aby se úseky shodovaly napříč kusy. 0 nebo 1 nechá ulici stupňovat každý blok                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePlotsLeast`        | celé číslo, 0 nebo víc | `0`                    | Na kolik pozemků město vyroste: čtvrti se přidávají prstenec po prstenci kolem středu, dokud nemají alespoň tolik, nikdy víc než villagePlotsMost. 0 položí samotnou středovou čtvrť                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePlotsMost`         | celé číslo, 0 nebo víc | `0`                    | Nejvíc pozemků, které město smí mít: růst se zastaví před čtvrtí, která by to překročila, a žádná čtvrť jich neusadí víc, a čtvrť, která to dosáhne, vynechá uličky, kterým žádný pozemek nečelí. 0 nenastaví žádný strop                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePlotsBackRow`      | boolean                | `true`                 | `true`: až vesnice vyroste, druhý průchod usadí pozemek přímo za každý pozemek, který čelí ulici, otočený k ní, se stejným losem a stejným testem místa, takže vnitřek bloku domů mezi dvěma ulicemi je zastavěn, ne holý. `false`: vnitřek bloku mezi dvěma ulicemi zůstane holý                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageTieStreets`        | boolean                | `true`                 | `true`: čtvrť, která nemůže napojit své ulice na stávající vesnici, dostane přímou spojovací ulici vedenou k nejbližší ulici, se kterou lícuje. `false`: taková čtvrť se zase stáhne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageLayout`            | text                   | prázdný                | Mapa města rozložená místo plánování čtvrti, pojmenovaná jako mypack:downtown a čtená ze složky citymaps toho balíčku. Prázdné plánuje čtvrť jako obvykle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathCenterBlock`   | blok                   | prázdný                | Středová čára uprostřed vozovky. Prázdné nenakreslí žádnou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathCenterDash`    | celé číslo, 0 nebo víc | `0`                    | Přerušuje tu čáru: N bloků čáry, pak jeden vozovky. Ukotveno k souřadnicím světa, takže čárky jednoho kusu vozovky pokračují do dalšího. `0` ji nechá souvislou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLineBlock`     | blok                   | prázdný                | Okrajové čáry mezi vozovkou a chodníkem. Prázdné nenakreslí žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathSidewalkBlock` | blok                   | prázdný                | Chodníky, položené v úrovni vozovky vně okrajových čar. Prázdné neklade žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathSidewalkWidth` | celé číslo, 0 nebo víc | `2`                    | Jak široký je každý chodník, jakmile je nastaveno `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampBlock`     | text                   | `minecraft:oak_fence`  | Blok, z něhož se staví sloup lampy podél ulice, naskládaný villagePathLampHeight vysoko na obrubníku. Ulice nebo ulička jich má jeden na každém konci, jeden tam, kde na ni navazuje jiná ulice, a jeden každých 7 až 12 bloků mezi tím, na své nižší straně a na druhé jen tam, kde na to je místo, a obratiště jimi lemuje svůj okraj. Žádný nestojí na mostě, v tunelu ani do dvou bloků od dveří. Prázdné nestaví žádné sloupy lamp                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampHeight`    | celé číslo, 1 nebo víc | `3`                    | Kolik bloků vysoko sloup stojí před svou hlavou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampTopBlock`  | blok                   | `minecraft:black_wool` | Hlava na vrcholu sloupu. Prázdné ji nechá holou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampSideBlock` | blok                   | `minecraft:torch`      | Světlo zavěšené na každé straně hlavy, směřující ven. Prázdné nezavěsí žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampStructure` | text                   | prázdný                | Soubor struktury umístěný jako celá lampa místo skládání tří bloků lampy, pojmenovaný `mypack:street_lamp` a čtený ze složky `structures` toho balíčku. Vystředí se na místo lampy s nejnižší vrstvou na obrubníku a bloky, které položí, jsou drženy, aby je nic jiného nepřepsalo. Prázdné skládá bloky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageWellStructure`     | seznam                 | prázdný                | Soubory struktur umístěné jako středový prvek každého náměstí, jedna vážená položka na řádek zapsaná name=weight, např. mypack:plaza_spire=3, losovaná jednou na náměstí. Vystředí se na šest bloků velký čtverec vyčištěný a vydlážděný blokem villagePathBlock, s nejnižší vrstvou na té podlaze. Prázdné, prázdný podíl nebo struktura, kterou nelze načíst, postaví místo toho vlastní studnu hry. Položka nezapsaná jako name=weight se vynechá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathDeadEnds`      | seznam                 | prázdný                | Jak se uzavře ulice, která slepě končí, jedna položka na řádek, losováno na konec: sidewalk dlážděním koncové řady blokem chodníku a barrier postavením villagePathBridgeBarrierBlock podél ní villagePathBridgeBarrierHeight vysoko; jakákoli jiná položka se ignoruje. Uzavírají jen konec, který nevyrostl v obratiště, styl, jehož blok není nastaven, vypadne z losování a konec uličky bere jen barrier. Prázdné nechá takové konce otevřené                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathIntersects`    | seznam                 | prázdný                | Návrhy malované na křižovatkách, pojmenované registrovým klíčem ze složky `<namespace>/pathintersects/` balíčku. Jedna položka maluje každou křižovatku stejně; víc se vybírá podle váhy pro každou křižovatku                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

**Návrhy křižovatek.** `villagePathIntersects` jmenuje soubory, které balíček dodává, každý je malý obrázek toho, co malovat tam, kde se cesty setkávají, nakreslený jako řádky jednotlivých znaků, jeden znak na blok.

`<namespace>/pathintersects/*.json`

Cesta souboru je klíč návrhu v registru, který pak pojmenovává `villagePathIntersects`.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Klíč     | Hodnota              | Výchozí       | Co dělá                                                                                                                                                                                                                           |
| -------- | -------------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | řetězec              | název souboru | Popisek návrhu. Nemění, jak se návrh maluje                                                                                                                                                                                       |
| `weight` | celé číslo, 1 a víc  | `1`           | Podíl křižovatek, které tento návrh vyhraje, když je jich uvedeno víc                                                                                                                                                             |
| `legend` | objekt znaku na blok | žádný         | Znaky, které smějí řádky používat nad rámec rolí níže. Znak, který už je rolí, se odmítne s řádkem v logu                                                                                                                         |
| `mouth`  | seznam řetězců       | žádný         | Řádky malované na každém příjezdu, vně křížící se vozovky. První řádek je ten nejbližší křižovatce a ostatní pokračují směrem ven. Znaky vedou napříč vozovkou a opakují se, kde je řádek kratší, než je vozovka široká           |
| `corner` | seznam řetězců       | žádný         | Řádky malované uvnitř samotné křižovatky. První řádek je ten nejbližší okraji křížící se vozovky a v řádku je první znak ten nejbližší okraji vlastní vozovky, pokračujíc dovnitř. Buňka, kterou obrázek nedosahuje, se nechá být |

Pět znaků jsou role, ne bloky, takže se řídí tím, čím je vozovka už opatřena: `r` je povrch vozovky, `l` okrajová čára, `s` chodník, `.` nechá blok přesně tak, jak byl, a `c` je rezervováno a maluje povrch vozovky. Role, jejíž blok balíček nikdy nenastavil, se vrátí k povrchu vozovky, a jakýkoli jiný znak se hledá v `legend` a také se vrací k povrchu vozovky. Návrh bez `mouth` i `corner` se zahodí s řádkem v logu.

Který návrh křižovatka dostane, se počítá ze seedu světa a z pozice samotné křižovatky, takže stejný svět vždy namaluje stejné křižovatky. Návrh se maluje jen tam, kde se potkají tři nebo více ulic, na křižovatce nebo na náměstí u studny; dvě ulice, které se potkají, se vykreslí jako prosté koleno.

#### Mosty a mola vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| Nastavení                        | Typ                    | Výchozí                                    | Co dělá                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------------- | ---------------------- | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | text                   | prázdný                                    | Samotný povrch tam, kde je země holá skála, a pilíře a nohy pod ulicí nad vodou. Prázdné ponechá vanilla štěrk, v pouštních městech pískovec                                                                                                                                                                                                                                |
| `villagePathBridgeBlock`         | text                   | prázdný                                    | Blok, jímž ulice nebo molo překračuje vodu. Prázdné ho opatří mostovkou z prken dřeva vesnice: akácie ve vesnici v savaně, smrk ve vesnici v tajze, dub jinde                                                                                                                                                                                                               |
| `villagePathBridgeSidewalkBlock` | blok                   | prázdný                                    | Opatří chodník mostovkou, kde cesta překračuje vodu. Prázdné přenese přes vodu běžný blok chodníku                                                                                                                                                                                                                                                                          |
| `villagePathBridgeBarrierBlock`  | blok                   | prázdný                                    | Zábrany naskládané podél obou okrajů mostovky. Žádná nestojí tam, kde mostovka spočívá na zemi. Prázdné nepostaví žádné                                                                                                                                                                                                                                                     |
| `villagePathBridgeBarrierHeight` | celé číslo, 1 nebo víc | `1`                                        | Kolik bloků vysoko ty zábrany stojí                                                                                                                                                                                                                                                                                                                                         |
| `villagePathBridgeDrop`          | celé číslo, 0 nebo víc | `0`                                        | Jak daleko musí sklon cesty stát od země, než se propast pod ní přemostí místo vyplnění plnou hmotou. `0` drží cesty na zemi: přemosťují vodu a nic jiného. `3` je pravidlo, které sleduje železniční estakáda. Tohle posouvá sklon, nejen výzdobu                                                                                                                          |
| `villagePathVergeBlock`          | text                   | prázdný                                    | Blok, jímž se vyplní země vedle ulice a pod pozemkem tam, kde město musí vytvořit pevninu: žlábky mezi pozemky a násyp k ulici přes mezeru, který se místo toho opatří mostovkou z villagePathBridgeBlock, kde je tam ulice mostem. Prázdné následuje zem, na které stojí, tedy písek, terakotu, štěrk nebo hlínu s trávou nahoře tam, kde by byla hlína                    |
| `villagePathVergeWaterBlock`     | blok                   | `minecraft:oak_planks`                     | Čím se ten násyp stane tam, kde stojí nad vodou, aby okraj vynesený na jezero nebyl sloupem hlíny. Opatří i kamenný práh zbylý nad vodou                                                                                                                                                                                                                                    |
| `villagePathBridgeFrameBlock`    | blok                   | prázdný                                    | Horní rám nad dlouhým mostem: sloup po každé straně mostovky a trám napříč nahoře. Každý rám nese pilíř dolů k zemi pod mostovkou a na řadě, na které stojí, se nezvedá žádný sloup lampy. Prázdné nepostaví žádný                                                                                                                                                          |
| `villagePathBridgeFrameTopBlock` | blok                   | prázdný                                    | Trám napříč nahoře toho rámu. Prázdné použije `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                 |
| `villagePathBridgeFrameHeight`   | celé číslo, 1 nebo víc | `4`                                        | Kolik bloků volné výšky rám nechává nad mostovkou, přičemž trám leží o blok nad tím                                                                                                                                                                                                                                                                                         |
| `villagePathBridgeFrameRun`      | celé číslo, 1 nebo víc | `24`                                       | Kolik řad od sebe rámy stojí, když je most dost dlouhý na několik. Rozloží se souměrně kolem středu přemostěného úseku                                                                                                                                                                                                                                                      |
| `villagePathBridgeFrameLeast`    | celé číslo, 1 nebo víc | `24`                                       | Nejkratší přemostěný úsek, který dostane rám vůbec. Kratší most zůstane prostý                                                                                                                                                                                                                                                                                              |
| `villagePathPiers`               | seznam                 | prázdný                                    | Styly mol pro ulici, která slepě končí nad vodou: přemostěný konec se stane molem místo mostu do ničeho. Styly jsou railed, pilings a boardwalk; víc položek losuje jednu na molo. Prázdné nechá takový konec prostým mostem                                                                                                                                                |
| `villagePathPierCargo`           | seznam                 | prázdný                                    | Náklad postavený podél vnitřní strany zábradlí mola, jako položky block=weight, block=weight,height pro jeho naskládání, nebo empty=weight pro podíl nechaný volný. Blok smí nést svůj stav v závorkách a ten, který má směr, se obrátí ke středu mola. Výška, která není 1 až 8, stojí jeden blok. Každá další řada losuje seznam na každé straně. Prázdné nechá mola holá |
| `villagePathPierLoot`            | text                   | `resourcedatapackloader:chests/pier_cargo` | Tabulka kořisti, z níž se plní bloky nákladu s inventářem, losovaná při prvním otevření. Balíček smí vestavěnou tabulku nahradit dodáním vlastní tabulky kořisti pod tím jménem. Prázdné je nechá prázdné                                                                                                                                                                   |

#### Tunely vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| Nastavení                     | Typ                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                 |
| ----------------------------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | text                   | prázdný | Blok, jímž je ulice obložena tam, kde se zavrtává do kopce místo jeho prořezání: stěny po obou stranách průrazu a strop nad ním. Prázdné neprorazí žádné tunely a nechá ulici vyšplhat na kopec                                                                                                         |
| `villagePathTunnelDepth`      | celé číslo, 1 nebo víc | `10`    | Kolik země musí stát nad povrchem vozovky, než se úsek prorazí místo prořezání. Vyvýšenina pohřbená tak hluboko po dvanáct řad nebo víc se drží vodorovně a prorazí se, její mělčí přístupy se prořežou; kratší hrbol se prořízne jako dřív. Počítá se, až když `villagePathTunnelBlock` pojmenuje blok |
| `villagePathTunnelLightBlock` | blok                   | prázdný | Světlo zasazené do stropu tunelu podél jeho středové čáry. Prázdná hodnota nepoloží žádné světlo                                                                                                                                                                                                        |
| `villagePathTunnelLightRun`   | celé číslo, 1 nebo víc | `8`     | Po kolika blocích jsou ta světla. Ukotveno k souřadnicím světa, takže světla jednoho kusu vozovky pokračují do dalšího; tunel příliš krátký, aby dosáhl na některé z těch míst, se rozsvítí jednou, uprostřed                                                                                           |

#### Kanalizace vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| Nastavení                  | Typ                    | Výchozí           | Co dělá                                                                                                                                                                                                                                                                                                                                             |
| -------------------------- | ---------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | název bloku            | prázdný           | Blok, jímž je obložena kanalizace pod ulicemi a uličkami vesnice: její podlaha, dvě stěny a strop. Prázdné nekopá žádné kanalizace                                                                                                                                                                                                                  |
| `villageSewerDepth`        | celé číslo, 4 nebo víc | `8`               | Jak hluboko pod vlastním povrchem ulice leží podlaha kanalizace. Kanalizace sleduje ulici, pod kterou vede, takže stoupající ulice nese stoupající kanalizaci. Vyžaduje `villageSewerBlock`                                                                                                                                                         |
| `villageSewerHeight`       | celé číslo, 2 nebo víc | `3`               | Kolik bloků volné výšky stojí nad chodníkem                                                                                                                                                                                                                                                                                                         |
| `villageSewerWidth`        | celé číslo, 3 nebo víc | `5`               | Jak široká kanalizace je, počítáno napříč včetně dvou stěn. Sudé číslo se zaokrouhlí nahoru, aby kanál zůstal uprostřed                                                                                                                                                                                                                             |
| `villageSewerWaterBlock`   | název bloku            | `minecraft:water` | Co vyplňuje kanál uprostřed. Prázdné nechá kanál suchý                                                                                                                                                                                                                                                                                              |
| `villageSewerWalkBlock`    | název bloku            | prázdný           | Čím je povrch chodníků po obou stranách kanálu. Prázdné chodí po obkladovém bloku                                                                                                                                                                                                                                                                   |
| `villageSewerLightBlock`   | název bloku            | prázdný           | Blok zasazený do stropu nad kanálem jako světlo. Prázdná hodnota nepoloží žádné světlo                                                                                                                                                                                                                                                              |
| `villageSewerLightRun`     | celé číslo, 1 nebo víc | `8`               | Po kolika blocích jsou ta světla. Ukotveno k souřadnicím světa, takže světla jednoho kusu vozovky pokračují do dalšího                                                                                                                                                                                                                              |
| `villageSewerLadderBlock`  | text                   | prázdný           | Blok, po němž se šachtou průlezu šplhá, položený dolů šachtou od ulice ke stropu kanalizace. Prázdné nechá šachtu otevřenou                                                                                                                                                                                                                         |
| `villageSewerCoverBlock`   | název bloku            | prázdný           | Blok, který zakrývá průlez, zasazený zarovno do ulice ve směru východ–západ všude, kde na ni navazuje ulice nebo ulička, a na náměstí, kde ta ulice kříží smyčku kanalizace. Obvyklou volbou jsou dřevěné padací dveře: železné berou signál redstonu a hráč je nemůže otevřít rukou, což mu kanalizaci uzavře. Prázdné nechá ústí šachty otevřené  |
| `villageSewerMossBlock`    | název bloku            | prázdný           | Druhý blok, mísený tu a tam do obkladu, například mechem obrostlý kámen mezi obyčejným. Prázdné obloží kanalizaci celou dobu jedním blokem                                                                                                                                                                                                          |
| `villageSewerMossChance`   | 0 až 100               | `25`              | Jaké procento obkladových bloků vyjde jako ten druhý blok. Losováno pro každou pozici bloku ze seedu světa, takže stejná kanalizace vyjde vždy stejně                                                                                                                                                                                               |
| `villageSewerVineBlock`    | název bloku            | prázdný           | Blok zavěšený na vnitřní straně stěn kanalizace tu a tam, například liány. Přichytí se ke které stěně, u níž stojí. Prázdné nezavěsí nic                                                                                                                                                                                                            |
| `villageSewerVineChance`   | 0 až 100               | `20`              | Jaké procento buněk vedle stěny ho nese. Losováno pro každou pozici bloku ze seedu světa, takže stejná kanalizace visí vždy stejně                                                                                                                                                                                                                  |
| `villageSewerWellEntrance` | boolean                | `true`            | `true`: smyčka kanalizace pod kruhem náměstí kolem studny, kterou prochází kanalizace každé ulice, a průlez na náměstí dolů na smyčku na každé straně, kde ji kříží ulice ve směru východ–západ, takže kanalizace tvoří jeden propojený systém se vstupem ve středu města. `false`: kanalizace každé ulice končí u studny a náměstí nemá cestu dolů |

**Kanalizace.** Pojmenování `villageSewerBlock` vykope kanalizaci pod každou ulicí a uličkou, `villageSewerDepth` bloků pod vlastním povrchem té ulice. Není to samostatná síť: sleduje ulice, takže kamkoli vedou ony, vede kanalizace, stoupá tam, kde stoupají ony, a dvě kanalizace se setkají pod křižovatkou, protože se setkávají ulice nad nimi; kde ulice nebo ulička končí o jinou, její kanalizace pokračuje pod ní, aby se k ní připojila. Obratiště a úsek vedený po mostě žádnou nemají. Průřez tvoří obložená podlaha, kanál uprostřed vyplněný `villageSewerWaterBlock`, chodník po obou stranách s povrchem z `villageSewerWalkBlock`, `villageSewerHeight` bloků volné výšky a obložený strop, `villageSewerWidth` široký napříč včetně dvou stěn, a `villageSewerLightBlock` zasadí světlo do stropu nad kanálem každých `villageSewerLightRun` bloků. Kde průraz metra prochází hloubkou kanalizace, pod ulicí nebo vedle ní, je kanalizace v těch místech zazděna a případná kolej tam zůstane nedotčena. Kanalizace ulice končí u smyčky kolem studny, když je `villageSewerWellEntrance` `true`, a u samotné studny, když je `false`. Kanalizace nikdy nevystoupí tak daleko, aby narušila ulici nad sebou, a úsek, kde mezi ulicí a dnem světa není místo, se přeskočí, místo aby se tam vtěsnal.

#### Železnice vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| Nastavení                        | Typ                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------- | ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | celé číslo, 0 nebo víc | `0`     | Kolik železničních tratí vede městem, položených před jakoukoli ulicí, aby město vyrostlo kolem nich, každá po celé délce města. Při villageCitySpacing 1 je každá čtvrť městem a nese vlastní. 0 nepoloží žádné                                                                                                                                         |
| `villageRailSpacing`             | celé číslo, 1 nebo víc | `48`    | Nejméně bloků volné země mezi ložem jedné železniční tratě a další téhož města. 1 je položí o blok od sebe, čímž balíček staví seřaďovací nádraží rovnoběžných tratí                                                                                                                                                                                     |
| `villageRailDirection`           | text                   | `any`   | Kterým směrem tratě vedou: `ew` východ–západ, `ns` sever–jih, `any` losuje pro každé město. `e`, `w`, `n` a `s` se čtou stejně                                                                                                                                                                                                                           |
| `villageRailWidth`               | celé číslo, 3 nebo víc | `3`     | Nejméně, jak široké je kolejové lože. `3` nese jednu kolej uprostřed a `5` dvě; lože, od něhož se žádá víc kolejí, než se vejde, se rozšíří, aby je pojalo                                                                                                                                                                                               |
| `villageRailBlock`               | blok                   | prázdný | Kolej. Prázdný položí vanilla kolejnice, po kterých jezdí důlní vozíky; jakýkoli jiný blok se položí tak, jak je                                                                                                                                                                                                                                         |
| `villageRailTrackSeat`           | `auto`, `on` nebo `in` | `auto`  | Kde je kolej umístěna. `auto` usadí blok kolejnice na lože a každý jiný blok zasadí zarovno do povrchu lože; `on` ji vždy položí na lože; `in` ji vždy zasadí do lože. Kolej zasazená do lože je způsob, jak balíček položí vzhled koleje ze železných bloků nebo desek místo kolejnic pro důlní vozíky, a úrovňový přejezd pak vede zarovno skrz dlažbu |
| `villageRailBedBlock`            | blok                   | prázdný | Lože pod kolejí. Prázdný položí štěrk                                                                                                                                                                                                                                                                                                                    |
| `villageRailTieBlock`            | text                   | prázdný | Pražec položený přes lože každých villageRailTieRun řad. Prázdné položí dubová prkna                                                                                                                                                                                                                                                                     |
| `villageRailTieRun`              | celé číslo, 1 nebo víc | `2`     | Kolik řad od sebe pražce leží                                                                                                                                                                                                                                                                                                                            |
| `villageRailTracks`              | celé číslo, 0 nebo víc | `0`     | Kolik kolejí lože nese, vedle sebe a o `villageRailTrackGap` od sebe. **Lože se rozšíří, aby je pojalo všechny**, takže tři koleje sdílejí jedno lože místo toho, aby se staly třemi tratěmi. `0` položí jednu kolej na lože užší než pět a dvě na širší                                                                                                 |
| `villageRailTrackGap`            | celé číslo, 2 nebo víc | `2`     | Jak daleko od sebe jsou koleje na loži, od středu ke středu. `2`, nejméně, co je povoleno, nechá mezi nimi jeden blok lože, což je to, co jim brání zatočit do sebe tak, jak to dělají dotýkající se kolejnice                                                                                                                                           |
| `villageRailShoulderBlock`       | blok                   | prázdný | Upraví nejvzdálenější sloupce lože, údržbovou stezku vedle koleje a odpověď železnice na chodník u cesty. Prázdný nepoloží žádnou                                                                                                                                                                                                                        |
| `villageRailShoulderWidth`       | celé číslo, 0 nebo víc | `1`     | Kolik sloupců široké ta úprava je na každé straně, přidáno vně `villageRailWidth`. Vyžaduje `villageRailShoulderBlock`                                                                                                                                                                                                                                   |
| `villageRailPowerBlock`          | blok                   | prázdný | Napájená kolej zasazená do trati každých `villageRailPowerRun` řad. Prázdný použije vanilla zrychlovací kolejnici; blok, který není kolejnice, se tam prostě položí                                                                                                                                                                                      |
| `villageRailPowerBase`           | blok                   | prázdný | Co leží pod napájenou kolejí, aby ji napájelo. Prázdný použije redstonový blok                                                                                                                                                                                                                                                                           |
| `villageRailPowerRun`            | celé číslo, 0 nebo víc | `0`     | Každých tolik řad se do tratě z vanilla kolejnic zasadí napájená kolejnice nad redstonovým blokem, aby vozík jel dál. `0` nenapájí žádnou a jakákoli trať kromě vanilla kolejnic to ignoruje                                                                                                                                                             |
| `villageRailClimb`               | celé číslo, 1 nebo víc | `8`     | Kolik řad vede trať vodorovně na každý blok, který stoupá nebo klesá. `1` ji sklopí tak prudce jako cestu                                                                                                                                                                                                                                                |
| `villageRailTail`                | celé číslo, 0 nebo víc | `48`    | Jak daleko železniční trať pokračuje za poslední čtvrtí města na kterémkoli konci                                                                                                                                                                                                                                                                        |
| `villageRailSupportBlock`        | text                   | prázdný | Blok sloupu pod estakádou, kde trať vede přes vodu nebo propast. Prázdné použije dubové kmeny                                                                                                                                                                                                                                                            |
| `villageRailDeckBlock`           | text                   | prázdný | Mostovka, na které estakáda nese lože. Prázdné použije dubová prkna                                                                                                                                                                                                                                                                                      |
| `villageRailBarrierBlock`        | blok                   | prázdný | Zábrany podél obou okrajů mostovky estakády. Prázdný nepostaví žádné                                                                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameBlock`    | blok                   | prázdný | Horní rám nad dlouhou estakádou: sloup po každé straně mostovky a trám napříč nahoře. Každá řada, která ho nese, nese také své podpůrné sloupy dolů k loži. Prázdný nepostaví žádný                                                                                                                                                                      |
| `villageRailBridgeFrameTopBlock` | blok                   | prázdný | Trám napříč nahoře toho rámu. Prázdný použije `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameHeight`   | celé číslo, 2 nebo víc | `4`     | Kolik bloků volné výšky rám nechává nad mostovkou, přičemž trám leží o blok nad tím                                                                                                                                                                                                                                                                      |
| `villageRailBridgeFrameRun`      | celé číslo, 2 nebo víc | `24`    | Kolik řad od sebe rámy stojí, když je estakáda dost dlouhá na několik                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameLeast`    | celé číslo, 2 nebo víc | `24`    | Nejkratší estakáda, která dostane rám vůbec. Kratší estakáda zůstane prostá                                                                                                                                                                                                                                                                              |
| `villageRailTunnelBlock`         | text                   | prázdný | Blok, jímž je železniční trať obložena tam, kde se zavrtává do kopce místo jeho přelezení. Prázdné neprorazí žádné tunely                                                                                                                                                                                                                                |
| `villageRailTunnelDepth`         | celé číslo, 1 nebo víc | `6`     | Kolik země musí stát nad ložem, než se úsek prorazí místo prořezání. Vyžaduje `villageRailTunnelBlock`                                                                                                                                                                                                                                                   |
| `villageRailTunnelLightBlock`    | blok                   | prázdný | Světlo zasazené do stropu železničního tunelu podél jeho středové čáry. Prázdná hodnota nepoloží žádné světlo                                                                                                                                                                                                                                            |
| `villageRailTunnelLightRun`      | celé číslo, 1 nebo víc | `8`     | Po kolika blocích jsou ta světla tunelu, ukotvená k souřadnicím světa, aby se kusy shodovaly                                                                                                                                                                                                                                                             |

**Kudy trať vede.** Tratě vedou rovnoběžně, v ose, kterou jmenuje `villageRailDirection`, a rozmísťují se od první studny města postupně, nejdřív na jednu stranu, pak na druhou, přičemž každá drží alespoň `villageRailSpacing` bloků země mezi svým ložem a ložem další tratě. Železnice začíná mimo náměstí a pozemky kolem něj a odsune se stranou všude, kde by ležela podél ulice; metro začíná na řadě studny a odsune se na nejbližší ulici do `villageSubwaySpacing`, takže vede pod cestou. Trať se klade před pozemky, takže žádný pozemek nestojí na otevřené trati, a vede po celé délce města a o `villageRailTail` za jeho poslední čtvrť na kterémkoli konci, přičemž se zastaví sedm bloků před jakýmkoli jiným městem v cestě. Každá čtvrť, kterou prochází, klade svůj vlastní úsek, ať tam město vyrostlo, nebo ne.

**Sklon.** Železnice nestoupá jako ulice. Její lože sleduje zem vyhlazenou na dlouhém úseku a mění úroveň nejvýš o jeden blok každých `villageRailClimb` řad; metro sleduje zem o `villageSubwayDepth` pod sebou a trať, která tuto hloubku nikde po své délce nedrží, nad šesti bloky místa, které její obklad potřebuje nad dnem světa, se nepoloží vůbec. Kde zem klesá o víc než tři bloky nebo ji kryje voda, trať vede po estakádě: mostovka z `villageRailDeckBlock` s kolejí na ní nebo v ní a bez pražců či úpravy okraje, na sloupech z `villageRailSupportBlock` pod oběma okraji každé čtyři řady, přičemž každý sloup jde dolů k pevné zemi nejvýš 24 bloků. Kde zem stoupá, trať se prořízne, nebo se prorazí pomocí `villageRailTunnelBlock`, jakmile země nad ložem stojí `villageRailTunnelDepth` hluboko po dvanáct řad nebo víc; průraz pokračuje, dokud jej ještě zastřešuje blok země. Otevřený zářez s vodou do tří bloků od něj se obezdí obkladem tunelu až k vodě a země vedle lože se dosype tam, kde klesá. Čtyři bloky jsou po celé trati nad ložem držené volné. Estakáda leží v jedné výšce od konce ke konci a lože po obou stranách vystoupá, aby se s tou výškou setkalo; kde se držení estakády vodorovně a rychlost stoupání neshodují, vyhrává vodorovnost a rampa vedle ní může stupňovat dřív, než říká `villageRailClimb`. Estakáda o `villageRailBridgeFrameLeast` řadách nebo víc nese horní rámy, jakmile `villageRailBridgeFrameBlock` pojmenuje blok, po `villageRailBridgeFrameRun` řadách a souměrně rozložené kolem středu estakády, a každá řada, která jeden nese, nese i své podpůrné sloupy. Řada, kde ulice kříží trať, zůstane bez rámu.

**Křížení.** Ulice kříží trať přímo skrz. V místě křížení se trať drží vodorovně přes ulici a o řadu za ní na obě strany a ulice se sklopí k trati, nikdy naopak, a vystoupá na tu úroveň svým vlastním sklonem. Dlažba si ponechá povrch a kolej vede přes ni o blok výš, nebo zarovno v ní, když `villageRailTrackSeat` zasazuje kolej do lože, takže vozík přejede ulici a vesničan přejde kolej. Trať proražená pod ulicí, která stojí šest bloků nebo víc nad ní, se nekříží vůbec: ulice si drží vlastní sklon a vede přes tunel. Ta výška se čte ze země ulice vyhlazené tak, aby stoupala nejvýš o blok na řadu, dřív než ji jakékoli křížení, studna nebo železnice drží.

**Prahy dveří.** Schod před každými dveřmi pozemku se dosype zemí tam, kde země klesá, a kamenný schod ponechaný nad vodou se opatří `villagePathVergeWaterBlock`.

**Kolej.** Když je `villageRailBlock` prázdný, kolej tvoří vanilla kolejnice otočená podél trati a `villageRailPowerRun` nastavuje napájenou kolejnici, zapnutou, nad redstonovým blokem každých tolik řad, aby vozík projel celou trať; kolej zasazená do lože nenese žádné napájené kolejnice. Balíček, který chce železné bloky, mříže nebo cokoli jiného, je pojmenuje místo toho: blok s osou, například kmen, se otočí podél trati a jakýkoli jiný se položí tak, jak stojí. Každý blok koleje, metra, stanice i kanalizace smí nést svůj stav v závorkách a Míchání bloků výše jmenuje nastavení, ze kterých se vážená směs losuje blok po bloku.

#### Metro vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| Nastavení                       | Typ                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                |
| ------------------------------- | ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | celé číslo, 0 nebo víc | `0`     | Kolik podzemních železničních tratí město vykope. 0 nevykope žádné a nelosuje nic, takže město je rozloženo přesně tak, jako by bylo bez nich                                                                                                                                                          |
| `villageSubwayDepth`            | celé číslo, 6 nebo víc | `24`    | Jak hluboko pod povrchem leží lože. Trať se sklání podle země nad ní, takže sleduje krajinu v té hloubce, místo aby vedla vodorovně                                                                                                                                                                    |
| `villageSubwaySpacing`          | celé číslo, 1 nebo víc | `64`    | Jak daleko od sebe se drží tratě metra jednoho města                                                                                                                                                                                                                                                   |
| `villageSubwayDirection`        | text                   | `any`   | Kterým směrem tratě metra vedou: ew východ–západ, ns sever–jih, nebo any pro losování na město                                                                                                                                                                                                         |
| `villageSubwayWidth`            | celé číslo, 3 nebo víc | `3`     | Jak široké je lože, před úpravou okrajů                                                                                                                                                                                                                                                                |
| `villageSubwayBlock`            | blok                   | prázdný | Blok koleje. Prázdné položí vanilla kolejnice                                                                                                                                                                                                                                                          |
| `villageSubwayTrackSeat`        | řetězec                | `auto`  | Zda je kolej na loži, v něm, nebo `auto`, aby rozhodl blok                                                                                                                                                                                                                                             |
| `villageSubwayBedBlock`         | blok                   | prázdný | Blok, z něhož je lože. Prázdné použije štěrk                                                                                                                                                                                                                                                           |
| `villageSubwayTieBlock`         | blok                   | prázdný | Blok položený přes lože jako pražce. Prázdné použije prkna                                                                                                                                                                                                                                             |
| `villageSubwayTieRun`           | celé číslo, 1 nebo víc | `2`     | Po kolika blocích se kladou pražce                                                                                                                                                                                                                                                                     |
| `villageSubwayTracks`           | celé číslo, 0 nebo víc | `0`     | Kolik rovnoběžných kolejí lože nese. 0 vezme tolik, kolik šířka dovolí                                                                                                                                                                                                                                 |
| `villageSubwayTrackGap`         | celé číslo, 2 nebo víc | `2`     | Jak daleko od sebe jsou rovnoběžné koleje                                                                                                                                                                                                                                                              |
| `villageSubwayShoulderBlock`    | blok                   | prázdný | Blok po obou stranách lože. Prázdné nevytvoří žádnou krajnici                                                                                                                                                                                                                                          |
| `villageSubwayShoulderWidth`    | celé číslo, 0 nebo víc | `1`     | Jak široká je krajnice                                                                                                                                                                                                                                                                                 |
| `villageSubwayPowerBlock`       | blok                   | prázdný | Blok napájené koleje. Prázdné použije vanilla napájenou kolejnici                                                                                                                                                                                                                                      |
| `villageSubwayPowerBase`        | blok                   | prázdný | Blok umístěný pod napájenou kolej, aby ji poháněl. Prázdné použije redstonový blok                                                                                                                                                                                                                     |
| `villageSubwayPowerRun`         | celé číslo, 0 nebo víc | `0`     | Po kolika blocích se kladou napájené koleje. 0 žádné nepoloží                                                                                                                                                                                                                                          |
| `villageSubwayTunnelBlock`      | text                   | prázdný | Blok, jímž je průraz obložen: stěny po obou stranách a strop nad ním. Prázdné vykope průraz a jeho stanice bez obkladu                                                                                                                                                                                 |
| `villageSubwayTunnelLightBlock` | blok                   | prázdný | Blok zasazený do stropu tunelu jako světlo. Prázdné žádná světla neosadí                                                                                                                                                                                                                               |
| `villageSubwayTunnelLightRun`   | celé číslo, 1 nebo víc | `8`     | Po kolika blocích jsou ta světla, ukotvená k souřadnicím světa, aby se kusy shodovaly                                                                                                                                                                                                                  |
| `villageSubwayClimb`            | celé číslo, 1 nebo víc | `8`     | Kolik bloků trať vede, než smí stoupnout nebo klesnout o jeden blok                                                                                                                                                                                                                                    |
| `villageSubwayTail`             | celé číslo, 0 nebo víc | `48`    | Jak daleko za vlastními kusy města trať vede, než se zastaví                                                                                                                                                                                                                                           |
| `villageSubwaySurfaces`         | celé číslo, 0 až 100   | `25`    | Šance ze sta, že trať metra na jednom konci vystoupí na povrch a odtud pokračuje jako obyčejná železnice, tunel za sebou a otevřená kolej před sebou. Stoupání zabere villageSubwayClimb řad na blok, takže hluboká trať stráví výstupem dlouhý úsek. Při 0 zůstane každé metro po celé délce pod zemí |

**Výstup ven.** `villageSubwaySurfaces` je šance ze sta, že trať, místo aby zůstala pohřbená od konce ke konci, na jednom konci vystoupí na povrch a odtud pokračuje jako obyčejná železnice: tunel za sebou, otevřená kolej před sebou. Stoupání se řídí `villageSubwayClimb`, jeden blok na tolik řad, takže trať hluboká `villageSubwayDepth` stráví na samotné rampě hloubku krát stoupání řad a potřebuje za ní slušný úsek, aby si to jméno zasloužila; trať, která nemá místo na obojí, zůstane prostě pod zemí. Stoupání začíná nejdřív na vzdáleném konci ulic, pod nimiž trať vede, takže vystoupí za ulicemi města, ne skrz ně, a pozemek stojící na úseku, který stoupá, mu uvolní místo. Stanice se zabírají, jakmile je stoupání rozhodnuto, a drží se mimo rampu. Když je `villageSubwayTunnelBlock` prázdné, průraz, jeho stanice a schody se kopou bez obkladu.

#### Stanice metra

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| Nastavení                    | Typ                     | Výchozí                | Co dělá                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------- | ----------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | celé číslo, 0 nebo více | `0`                    | Jak dlouhá je komora stanice v blocích, vystředěná na řadě, kde trasa vede nejblíž ke studni. 0 nestaví žádné stanice                                                                                                                                                                                                                                                                               |
| `villageSubwayStationRun`    | celé číslo, 0 nebo více | `0`                    | V jakém odstupu v blocích leží další stanice podél trasy, za tou, která je nejblíž první studni města. 0 staví jen stanici u studně                                                                                                                                                                                                                                                                 |
| `villageSubwayPlatformWidth` | celé číslo, 0 nebo více | `3`                    | O kolik se komora rozšíří na obě strany od dna tunelu, aby vzniklo nástupiště                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayPlatformBlock` | blok                    | prázdný                | Blok, jímž je nástupiště vydlážděno. Prázdná hodnota použije ostění tunelu                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayRailingBlock`  | blok                    | `minecraft:iron_bars`  | Blok, z něhož je zábradlí kolem horního konce schodů stanice tam, kde ústí do ulice, aby nikdo nespadl do šachty. Prázdná hodnota nechá horní konec bez zábradlí                                                                                                                                                                                                                                    |
| `villageSubwayBenchBlock`    | blok                    | `minecraft:oak_stairs` | Sedák laviček na nástupišti stanice a vedle horního konce schodů. Blok schodů se otočí od trati a vypadá jako lavička; funguje jakýkoli blok. Prázdná hodnota lavičky vynechá                                                                                                                                                                                                                       |
| `villageSubwayBenchEndBlock` | blok                    | `minecraft:oak_log`    | Područky na obou koncích lavičky ve stanici. Prázdná hodnota nechá sedák na obou koncích holý                                                                                                                                                                                                                                                                                                       |
| `villageSubwayBenchLength`   | celé číslo, 0 až 32     | `5`                    | Jak dlouhá je lavička ve stanici, včetně područek. `0` lavičky vynechá                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayStation`       | text                    | prázdný                | Struktura ze složky struktur balíčku, která slouží jako stanice: její šachta, schody a vstup z ulice. Postav ji ručně ve světě, ulož ji konstrukčním blokem a zkopíruj soubor do balíčku: pevné buňky se položí a vzdušné buňky se vykopou, takže tvar je přímo stavba a ne její popis. Prázdná hodnota nestaví žádné stanice a název, který nejde načíst, zapíše jednu chybu do logu a nestaví nic |
| `villageSubwayStationFoot`   | celé číslo, 0 až 64     | `4`                    | Kolik vrstev na dně stavby stanice se položí jednou, před částí, která se opakuje. Je tu podlaha a průchod ven na nástupiště                                                                                                                                                                                                                                                                        |
| `villageSubwayStationRepeat` | celé číslo, 0 až 64     | `12`                   | Kolik vrstev stavby stanice se opakuje, takže jedna stavba vyhoví jakékoli hloubce: šachta roste o celé kopie tohoto pásu a chodba pohltí zbytek. Musí to být celá otáčka schodů, jinak na sebe schodiště nenavážou. `0` stavbu nikdy nezvětšuje                                                                                                                                                    |

**Stanice.** Trasa metra dostane stanice jen tehdy, když `villageSubwayStation` pojmenovává stavbu, která se načte: je-li prázdný, není žádná komora, žádné schody ani vstup a název, který nejde načíst, zapíše jednu chybu do logu a nestaví nic. Pokud je stavba pojmenována a jsou nastaveny `villageSubwayStationLength` a `villageSubwayPlatformWidth`, dostane trasa stanici na řadě první studně města a další každých `villageSubwayStationRun` bloků podél ní. Každá se posune až o 48 bloků na obě strany, aby našla místo pro svou stavbu u ulice, která vede podél trati po celou délku toho místa, mimo každou ulici, studnu a náměstí a nejméně o délku stanice plus sedm bloků od už zabrané stanice; pozemek stojící na tom místě ustoupí a stanice bez takového místa se vynechá. Trasa, která žádnou stanici nemá, neotevře žádnou komoru, takže nikdy nemá komoru bez vstupu. Komora je po celé délce vodorovná: dno rozšířené o `villageSubwayPlatformWidth` na každou stranu, vydlážděné `villageSubwayPlatformBlock`, se stěnami a stropem z ostění tunelu, osvětlené podle `villageSubwayTunnelLightBlock` a `villageSubwayTunnelLightRun` samotného tunelu a na obou koncích uzavřené příčnou stěnou přes ražený profil. Z nástupiště vede chodba ke stavbě stanice, která vystoupá k ulici vedle cesty, nikdy ne pod ní; stavba vyjde na úrovni nejbližší ulice do osmi bloků, tedy úrovni, kterou ta ulice drží na zemi, ne na jakékoli nástavbě či rampě nad ní, nebo na výšce terénu, kde ulice není, a při stavbě města se vynechá, když je ta úroveň méně než tři bloky nad nástupištěm, kde stavba nezvládne stoupání ani po zvětšení, nebo kde by chodba k nástupišti přesáhla 32 bloků; log řekne, který případ nastal. Terén mezi touto ulicí a stavbou se srovná na stejnou výšku, kde klesá, se zasype, a nad hlavou se vyčistí, takže se do stanice vstupuje z cesty. Na nástupišti stojí lavička z `villageSubwayBenchBlock` s područkami z `villageSubwayBenchEndBlock`, dlouhá `villageSubwayBenchLength`.

**Ruční stavba stanice.** `villageSubwayStation` pojmenovává soubor struktury, který slouží jako stanice; tak balíček dodá tvar, který někdo postavil, místo tvaru popsaného v nastavení. Postav ji ve světě, ulož ji pomocí konstrukčního bloku (o velikosti, která pokryje celou stanici včetně vzduchu, se zapnutým „Zahrnout entity“), zkopíruj soubor ze složky světa `generated/<namespace>/structures/` do složky balíčku `<namespace>/structures/` a umísti ji s balíčkem. Tam, kde je stanice otevřená, použij vzduch, ne konstrukční void: její bloky se položí tak, jak byly postaveny, buňky z houby se stanou ostěním tunelu, vzdušné buňky se vykopou a cokoli, co v ní stojí, vozík nebo stojan na brnění, přijde s ní. Usadí se od rohu místa stanice. Jedna stavba vyhoví jakékoli hloubce, protože její střed se opakuje: `villageSubwayStationFoot` vrstev se položí jednou dole a nese podlahu a průchod na nástupiště, pak se skládají celé kopie dalších `villageSubwayStationRepeat` vrstev, dokud stavba nedosáhne ulice. Ten pás musí být celá otáčka schodů, jinak se schodiště nesejdou tam, kde se dvě kopie spojí. Od průchodu dolů na nástupiště vede chodba vysoká dva bloky, která se tam, kde je pokles příliš dlouhý na přímý průchod, stáčí zpět podél komory; terén nad hlavou stavby se vyčistí osm bloků nahoru, na úrovni ulice otvor obepíná zábradlí z `villageSubwayRailingBlock` a vedle stojí lavička. Stavba, kterou nejde načíst, nestaví stanici nikde a zapíše jednu chybu do logu; stanice, kterou její stavba nedokáže přivést k ulici, se při plánování města vynechá, bez komory, a log řekne proč. Stavba nese vlastní vstup na ulici.

#### Železniční spojení

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| Nastavení                      | Typ                     | Výchozí | Co dělá                                                                                                                                                                                                    |
| ------------------------------ | ----------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false              | `false` | `true`: spojí sousední města, jejichž první tratě k sobě přes švík míří. Vyžaduje `villageRailLines`, nebo `villageSubwayLines` u balíčku bez povrchových tratí. `false`: přes švík se nespojí žádná města |
| `villageRailLinkLeast`         | celé číslo, 0 nebo více | `128`   | Nejkratší položené spojení, odbočka plus hlavní trať plus odbočka, v blocích                                                                                                                               |
| `villageRailLinkMost`          | celé číslo, 0 nebo více | `1024`  | Nejdelší položené spojení, odbočka plus hlavní trať plus odbočka, v blocích                                                                                                                                |
| `villageRailLinkBridgeMost`    | celé číslo, 0 nebo více | `96`    | Nejdelší most, který spojení může potřebovat. Spojení přes širší vodu nebo hlubší propast se nepoloží                                                                                                      |
| `villageRailLinkTunnelMost`    | celé číslo, 0 nebo více | `192`   | Nejdelší tunel, který spojení může potřebovat tam, kde `villageRailTunnelBlock` razí tunely. Spojení, které by muselo razit dál, se nepoloží                                                               |
| `villageRailLinkStation`       | text                    | `both`  | Stanice na každé odbočce těsně před hlavní tratí: `both` položí nástupiště po obou stranách trati, `one` jedno nástupiště vlevo od vlaku přijíždějícího k hlavní trati, `none` nestaví žádné               |
| `villageRailLinkStationLength` | celé číslo, 0 nebo více | `16`    | Kolik řad dlouhá jsou nástupiště stanice. `0` nestaví žádné stanice                                                                                                                                        |
| `villageRailLinkPlatformWidth` | celé číslo, 0 nebo více | `3`     | Kolik bloků široké je každé nástupiště                                                                                                                                                                     |
| `villageRailLinkPlatformBlock` | blok                    | prázdný | Blok, z něhož jsou nástupiště postavena. Prázdná hodnota použije kamenné cihly                                                                                                                             |

**Co je spojení.** Železniční spojení spojují sousední města do jedné sítě. Města vznikají po jednom v buňce městské mřížky (`villageCitySpacing`) a spojení vede podél švu mezi dvěma buňkami: první trať každého města pokračuje za svým koncem jako odbočka, rovně až ke švu, a potkává hlavní trať položenou podél švu v pravém úhlu. Hlavní trať vede od jedné odbočky k druhé a nikdy za žádnou z nich. Vyžaduje `villageRailLines`, nebo `villageSubwayLines` u balíčku bez povrchových tratí, a ve výchozím stavu je `false`.

**Která města se spojí.** Dvě města se spojí jen tehdy, když stojí v sousedních buňkách, jejich první tratě vedou v ose, která přechází švem mezi nimi, a celé spojení, měřené od studně ke studni podél trati, je dlouhé mezi `villageRailLinkLeast` a `villageRailLinkMost` bloky. Každá část rozhodnutí se odvozuje ze seedu a z poloh obou měst, takže vyjde stejně, ať vznikne nejdřív které město nebo chunk. Spojení, které nejde postavit celé, se nepoloží vůbec, nikdy ne napůl: takové, které by potřebovalo delší most nebo tunel, než nastavení dovolují, sahalo by za hranici světa, narazilo by na lesní sídlo, stálo by dvě města blíž, než dovoluje `structureSeparation`, nebo by přivedlo spoj příliš blízko k rohu buněk. Hlavní trať se položí jen k městu, které opravdu vzniklo: když soused zastaví limit jako `structureMost`, nebo je příliš malý, než aby ho šlo ponechat, nepostaví se ani jedna polovina hlavní trati, ani odbočka za koncem vlastní trati města. Připnutá města se spojují stejně, jedno na buňku; buňka s dvěma připnutími nespojí ani jedno. Ostatní města se při růstu drží stranou od odbočky a hlavní trati spojení tak, jak se drží stranou od sebe.

**Sklon.** Odbočky a hlavní tratě jsou železniční tratě a stejně jako trať města se upravují do sklonu, přemosťují, razí se pod nimi tunely a křižují se, a to s `villageRailClimb` a nastavením estakád a tunelů výše. Tam, kde se odbočka potkává s hlavní tratí, leží obě vodorovně, a stejně tak stanice vedle nich.

**Křižovatka.** Odbočka se napojuje jen na nejbližší kolej hlavní trati. Ta kolej je přerušena tam, kde se s ní potkává střed odbočky, levá kolej odbočky do ní zatáčí doleva a její pravá kolej doprava a vzdálená kolej vede rovně skrz. Se dvěma kolejemi, hlavní trať nahoře a odbočka přicházející zdola:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` je železniční spodek a `o` je kolej. Kde by obě odbočky dorazily do pár bloků od sebe, první trať druhého města se posune, aby se srovnala s první, a obě se místo toho potkají v křižovatce: každá odbočka ústí jen do své nejbližší koleje přesně jako výše, obě koleje hlavní trati jsou přerušeny ve středu odbočky a žádná kolej nekříží jinou:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Hlavní trať s jedinou kolejí nemá druhou kolej, kterou by dala druhé odbočce, takže spojení, jehož odbočky by se čelně potkaly nad jedinou kolejí, se nepoloží. S jedinou kolejí koleje odbočky zatáčí do koleje hlavní trati doleva a kolej hlavní trati za tou zatáčkou o ni končí. Zatáčky se nastavují s pevnými tvary, takže vanilla kolejnice zatáčí tam, kde je křižovatka nakreslena, a nikde jinde.

**Stanice.** Poslední řady odbočky před křižovatkou jsou stanice: nástupiště z `villageRailLinkPlatformBlock` v rovině s kolejí, ohrazená po vnější hraně `villageSubwayRailingBlock`, s lavičkou z `villageSubwayBenchBlock` v půli každého nástupiště.

**Metro.** U balíčku jen s tratěmi metra nese spojení první trať metra města. Trať vystoupá ze země k hlavní trati s rampou dlouhou `villageSubwayDepth` krát `villageSubwayClimb` řad a na povrchu dosáhne stanice a křižovatky; město tohoto druhu se spojí jen na jedné straně, na té s kratším spojením, a hlavní trať je povrchová železnice postavená podle nastavení `villageRail`. Kde odbočka nemá pro tu rampu a svou stanici místo, hlavní trať místo toho sestoupí k metru: celé spojení, odbočky i hlavní trať, zůstane pod zemí v hloubce `villageSubwayDepth`, postaví se podle nastavení `villageSubway` a potkává se ve stejné křižovatce, bez stanice.

#### Výzdoba vesnic

*vesnice a města*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Nastavení             | Typ                 | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| --------------------- | ------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | seznam              | prázdný | Výzdoba rozprostřená podél městských ulic, jako dvojice název=váha pojmenovávající worldgen z balíčku, mypack:street_flowers=2. Název empty je podíl míst, která zůstanou holá, a položka nezapsaná jako název=váha se vynechá. Každých villageDecorSpacing bloků krajnice na každé straně ulice hází seznam na zem, jak vysoko tam stojí, ale ne v tunelu, pod pozemkem, na náměstí ani do dvou bloků od dveří. Prázdný seznam nerozmístí nic |
| `villageDecorSpacing` | celé číslo, 1 až 16 | `3`     | Rozestup mezi místy výzdoby podél každé strany ulice, v blocích. Omezeno na 1 až 16. Šablona širší než rozestup může zatlačit na souseda                                                                                                                                                                                                                                                                                                       |

### Struktury

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` rozhoduje o této skupině. Vypnuté vanilla struktury, jejich rozestup, oddělení, vzdálenost od spawnu, biomy, spawny, připnutí a přizpůsobení terénu.

| Nastavení                       | Typ                                            | Výchozí                                                                         | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureSpacing`              | seznam                                         | prázdný                                                                         | Jak daleko od sebe se vanilla struktury seedují, v chuncích, jako položky struktura=chunky: názvy z 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities a villages, nebo id jakékoli sady struktur, třeba pillager_outposts. U mineshafts je číslo jeden chunk z tolika; u strongholds je to vzdálenost prstenců. Netherové pevnosti mají vlastní mřížku, kterou rozestup netherbridges neovlivní                                                                                                                                                                                                                                                                                                 |
| `structureSeparation`           | seznam                                         | prázdný                                                                         | Nejmenší vzdálenost dvou struktur, v chuncích, jako položky struktura=chunky; u strongholds je to rozptyl prstenců. Temples, mineshafts a netherbridges mají vlastní oddělení, které se tím neovlivní. U monuments se oddělení stejně velké jako rozestup sníží na rozestup minus jedna a log to uvede                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `structureMost`                 | seznam                                         | prázdný                                                                         | Nejvíc vesnic, které smí dimenze mít, jako villages=počet (například villages=100); jiné struktury omezeny nejsou: jakmile vznikne tolik vesnic, žádný další chunk další nezaloží, kromě chunků připnutých pomocí structureAt. 0 nebo chybějící položka limit nenastaví                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `structureSpawners`             | seznam `structure=entity`                      | prázdný                                                                         | Co spawnuje líheň uvnitř vanilla struktury, oddělené čárkami pro náhodný výběr na každou líheň. Líheň umisťují čtyři: dungeons, mineshafts, nether fortresses a strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureMinDistanceFromSpawn` | seznam                                         | prázdný                                                                         | Jak daleko od spawnu světa struktura začíná, v blocích, jako položky struktura=bloky. Měří se od spawn bodu světa; dokud ho nový svět ještě vybírá, od worldSpawn balíčku, je-li nastaven, jinak od počátku světa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `structureBiomes`               | seznam                                         | prázdný                                                                         | Kde se struktura smí generovat, jako položky struktura=biom,biom pojmenovávající id biomů, názvy, které hra zobrazuje, třeba Březový les, holé vanilla názvy jako desert, nebo typy biomů jako SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `structureBiomesAreBlacklist`   | seznam `structure=true` nebo `structure=false` | prázdný                                                                         | Směr seznamu biomů každé struktury                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structureSpawns`               | seznam                                         | prázdný                                                                         | Moby, které struktura spawnuje, ať biom říká cokoli, jako položky struktura=namespace:entita:váha:nejméně:nejvíce, oddělené čárkami. Seznam nahradí celý vlastní seznam mobů struktury, ať jde o jakýkoli druh moba; prázdný seznam za = nespawnuje nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `structureAt`                   | seznam `structure=x,z`                         | prázdný                                                                         | Připne strukturu na přesné místo. Viz [Struktury na přesných místech](07-generating-the-world.md#struktury-na-přesných-místech)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `structureAdaptation`           | seznam                                         | mansions `beard_thin`; každá jiná struktura si ponechá své vanilla přizpůsobení | Jak se terén struktuře přizpůsobí, jako položky struktura=režim s režimy none, bury, beard_thin, beard_box a encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `terrainAdaptation`             | boolean                                        | `false`                                                                         | `true`: položí vlastní městské ulice RDPL, usazené do terénu místo stání na pilotech nad každou prohlubní, a spolu s nimi načte volby villagePath a villageRail. Mění terén, takže svět vytvořený s volbou nastavenou na `true` se liší od světa bez ní. Města se seedují tak, jak určuje villageCitySpacing, a při 0 žádná nevzniknou. `false`: RDPL žádné vlastní městské ulice neklade                                                                                                                                                                                                                                                                                                                                            |
| `villagePieces`                 | seznam                                         | prázdný                                                                         | Pozemky vesnic pojmenované zde, jeden na řádek, úplným id souboru vesnic jako mypack:smithy, holým názvem, nebo názvem struktury, kterou staví pozemek ze šablony. Je-li `villagePiecesAreBlacklist` `true`, struktura pojmenovaná zde zůstane prázdná všude, kde ji hra načte, včetně vlastních vesnických domů hry, třeba minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                     |
| `villagePiecesAreBlacklist`     | boolean                                        | `true`                                                                          | `true`: pozemky ve villagePieces jsou zablokovány. `false`: staví se jen tyto pozemky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageBlocks`                 | seznam                                         | prázdný                                                                         | Bloky, z nichž se stavějí pozemky vesnic, jako dvojice původní=náhrada, minecraft:cobblestone=mypack:ruby_brick. Obě strany mohou nést stav v hranatých závorkách, kterému se původní blok musí přesně shodovat. Dvojice může přidat šanci ze 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, vážící se ze seedu světa tam, kde se blok pokládá, at=blok pro pravidlo jen tam, kde ten blok stojí, a under=blok jen nad ním. Dvojice bez šance či podmínky se použijí první, takže podmíněná dvojice může zvětrat jejich výsledek. Řídí farmy a vlastní vesnické domy hry, které město staví; ulice, studny, lampy a struktury tvých šablon pozemků se nikdy neřídí. Prázdný seznam nechá každý blok tak, jak byl položen |

### Spawnování

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` rozhoduje o této skupině. Limity spawnování mobů, míra spawnování nepřátel a strop světla.

| Nastavení                     | Typ                          | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------- | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | desetinné číslo, 0.0 až 4.0  | `1.0`   | Násobitel spawnování nepřátel na povrchu ve dne, kde `1.0` je vanilla, takže spawnování na povrchu za denního světla jde vypnout bez zásahu do jeskyní                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `surfaceNightMonsterRate`     | desetinné číslo, 0.0 až 4.0  | `1.0`   | Totéž pro povrch v noci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `undergroundDayMonsterRate`   | desetinné číslo, 0.0 až 4.0  | `1.0`   | Totéž pod zemí ve dne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `undergroundNightMonsterRate` | desetinné číslo, 0.0 až 4.0  | `1.0`   | Totéž pod zemí v noci                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `monsterCap`                  | celé číslo, -1 až 1000       | `-1`    | Kolik nepřátel může být načteno najednou. Vanilla je 70 a `-1` to nechá být                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `creatureCap`                 | celé číslo, -1 až 1000       | `-1`    | Totéž pro pasivní zvířata. Vanilla je 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `ambientCap`                  | celé číslo, -1 až 1000       | `-1`    | Totéž pro netopýry a podobné. Vanilla je 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `waterCreatureCap`            | celé číslo, -1 až 1000       | `-1`    | Totéž pro sépie. Vanilla je 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `monsterSpawnLight`           | celé číslo, -1 až 15         | `-1`    | Nejjasnější světlo bloku, v němž se nepřátelský mob ještě smí spawnovat, navíc ke kontrolám vanilly. -1 ponechá samotné pravidlo vanilly. Líhně to neovlivní                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `skyAnimals`                  | boolean                      | `true`  | `true`: jiné moby než monstra se spawnují přirozeně na nebeské zemi nad vanilla terénem, především na nebeských ostrovech. `false`: nechá zvířata, netopýry a každého jiného moba, který není monstrum, na zemi pod nimi. Líhně to neovlivní                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatItems`                 | seznam                       | prázdný | Předměty, které zvyšují úroveň hrozby hráče, jako položky předmět=úroveň,počet s volitelným ,each nebo ,batch na konci, např. minecraft:diamond_sword=5,1 nebo minecraft:diamond=1,16,batch. Each, výchozí, přičte úroveň za každý držený kus, počítaje nejvýš počet z nich; batch přičte úroveň jednou za každý držený počet. Počet nad velikostí stacku předmětu se zkrátí na velikost stacku. Nositelem je každá načtená entita držící předměty: hlavní inventář hráče, brnění a druhá ruka, odhozený stack, cokoli s inventářem předmětů, jako mula s truhlou nebo vozík s truhlou, a držené předměty a brnění jiných mobů. Prázdný seznam hrozbu vypne. |
| `threatLevels`                | seznam                       | prázdný | Skóre, při kterém se vstupuje do každého pásma, ve vzestupném pořadí, takže `10, 25, 50` dělá tři pásma. Prázdný seznam hrozbu vypne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `threatMost`                  | celé číslo, -1 až 100000     | `-1`    | Omezí skóre. `-1` ho nechá bez omezení                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `threatSpawnRate`             | desetinné číslo, 0.0 až 8.0  | `1.0`   | Škáluje spawnování nepřátel do 128 bloků od nositele ve vrchním pásmu, navíc k ostatním mírám, přičemž nižší pásma dostanou úměrný podíl                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `threatNotice`                | desetinné číslo, 0.0 až 64.0 | `0.0`   | O kolik bloků dál nepřátelští mobové, včetně vanilla, vidí nositele ve vrchním pásmu, opět rozdělené mezi nižší pásma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `threatSays`                  | seznam `band=message`        | prázdný | Řádky zobrazené žlutě, když se změní hráčovo vlastní pásmo, přičemž pásmo `0` je řádek pro pokles zpět pod první pásmo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

### Podloží

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` rozhoduje o této skupině. Plochá skála a její seznamy dimenzí a biomů.

| Nastavení                           | Typ                      | Výchozí                                                                                  | Co dělá                                                                                                                                                                                                                            |
| ----------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | boolean                  | `false`                                                                                  | `true`: nahradí zubaté podloží na dně světa plochými vrstvami. Jen nové chunky, pokud `flatBedrockRetrogen` není `true`. `false`: podloží zůstane zubaté                                                                           |
| `flatBedrockDimensions`             | seznam                   | `["minecraft:overworld"]`                                                                | Dimenze, v nichž se podloží zplošťuje, podle id. Prázdný seznam znamená všechny. Dimenze, kterou definuje jiný mód v souboru dimenze, funguje také podle id; dimenze vytvořená v kódu zapíše varování do logu a zůstane beze změny |
| `flatBedrockDimensionsAreBlacklist` | boolean                  | `false`                                                                                  | `true`: zplošťování vynechá uvedené dimenze. `false`: platí jen pro ně                                                                                                                                                             |
| `bedrockLayers`                     | celé číslo, 1 až 5       | `1`                                                                                      | Kolik vrstev podloží zůstane                                                                                                                                                                                                       |
| `flatBedrockBiomes`                 | seznam názvů biomů       | prázdný                                                                                  | Biomy, v nichž se podloží zplošťuje, podle přátelského nebo registrového názvu. Prázdný seznam znamená každý biom                                                                                                                  |
| `flatBedrockBiomesAreBlacklist`     | boolean                  | `false`                                                                                  | `true`: zplošťování vynechá uvedené biomy. `false`: platí jen pro ně                                                                                                                                                               |
| `flatBedrockRoof`                   | boolean                  | `false`                                                                                  | `true`: zploští i strop z podloží, kde ho dimenze má, třeba strop Netheru. `false`: strop z podloží zůstane zubatý                                                                                                                 |
| `flatBedrockFiller`                 | blok                     | prázdný                                                                                  | Čím se nahradí odebrané podloží. Prázdná hodnota vybírá podle dimenze: kámen, netherová suť, enderit                                                                                                                               |
| `flatBedrockFillers`                | seznam `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Výplň pro jednotlivé dimenze, která pro uvedené dimenze přepíše `flatBedrockFiller`                                                                                                                                                |
| `flatBedrockBiomeTypes`             | seznam                   | prázdný                                                                                  | Typy biomů, v nichž se podloží zplošťuje, vedle flatBedrockBiomes, podle tagu biomu jako minecraft:is_ocean nebo podle názvu typu z 1.12.2 jako OCEAN. Vztahuje se na ně i flatBedrockBiomesAreBlacklist                           |
| `flatBedrockRetrogen`               | boolean                  | `false`                                                                                  | `true`: zploští podloží i v chuncích, které už existují. Každý chunk se zpracuje jednou a pamatuje si to, a nejde to vrátit zpět: původní vzor se nikam neukládá. `false`: chunky, které už existují, si podloží ponechají         |
| `flatBedrockRetrogenKey`            | text                     | `0000`                                                                                   | Změň ho, aby byl každý chunk znovu způsobilý ke zploštění podloží                                                                                                                                                                  |

### Pomalé tikání ve vzdálenosti

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

`control.entities` rozhoduje o této skupině. Pomalejší tempo entit daleko od všech hráčů.

| Nastavení             | Typ                    | Výchozí                   | Co dělá                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------- | ---------------------- | ------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | boolean                | `true`                    | `true`: tikat entity daleko od všech hráčů méně často. Nic se nikdy nenechá bez tiků, jen tiká pomaleji. `false`: každá entita tiká plným tempem                                                                                                                                                                                                                                 |
| `slowedKinds`         | seznam                 | `["items", "experience"]` | Které druhy dostávají méně tiků: items, experience, projectiles, přičemž poslední jsou šípy, trojzubce, hozené sněhové koule, vejce, lektvary, lahvičky zaklínání a ender perly a plivance lam. Cokoli, co samo přemýšlí, se vždy zpomalí místo toho, aniž by to zde bylo uvedeno: rozhoduje se o dalším kroku méně často a stále se hýbe každý tik. Stroje se nikdy nezpomalují |
| `slowDistance`        | celé číslo, 64 až 4096 | `192`                     | Jak daleko od nejbližšího hráče, v blocích, se chunk zpomalí. Hra přestane hráči hlásit většinu entit za 64, takže pod tuto hodnotu nelze jít                                                                                                                                                                                                                                    |
| `slowRate`            | celé číslo, 1 až 20    | `4`                       | Jeden tik z tolika se dá zpomalenému chunku. 1 znamená žádné zpomalení, 20 jednou za sekundu                                                                                                                                                                                                                                                                                     |
| `neverSlowed`         | seznam                 | prázdný                   | Entity, které se nikdy nezpomalují, ať jsou jakkoli daleko, jako namespace:název                                                                                                                                                                                                                                                                                                 |
| `slowRecheck`         | celé číslo, 1 až 100   | `20`                      | Jak často, v tikách, se znovu zjišťuje vzdálenost k nejbližšímu hráči. Každý hráč se počítá sám za sebe, takže i někdo osamělý daleko má kolem sebe vlastní klidný prostor                                                                                                                                                                                                       |

### Pevnina, držení a co říká mód

*co dělá která skupina*

`control.chunks` rozhoduje o této skupině. Poloměr spawn chunků, předgenerování, retrogen a reset, uvítací řádky, karta hlášek a oznámení hry.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| Nastavení                     | Typ                      | Výchozí                                  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------- | ------------------------ | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | boolean                  | `false`                                  | `true`: dohnat existující chunky u položek worldgenu s \"retrogen\": true. `false`: chunky, které už existují, se nechají být. Chunky se při generování značí tak či tak, takže pozdější nastavení na `true` se dotkne jen chunků starších než balíček                                                                                                                                                                                                                                                                                                            |
| `adoptExistingChunks`         | boolean                  | `false`                                  | `true`: zacházet s chunky, které už existují, jako by je vygeneroval tento balíček, tedy je označit, místo aby se nechaly retrogenu. Nastav to na `true` při nahrazování módu, který už stejnou rudu generoval, aby ji retrogen nikdy nezdvojil. Položky worldgenu přidané později se do nich stále retrogenují. `false`: chunky, které už existují, se nechají retrogenu                                                                                                                                                                                         |
| `saysCard`                    | boolean                  | `false`                                  | `true`: zobrazit řádky, které tento mód říká, tedy uvítání, poznámku o tvorbě terénu pro hráče připojeného uprostřed běhu a konec běhu (průběh zůstává na liště akcí), a řádky o hrozbě, jako kartu v pravém dolním rohu místo v chatu. Karta se vsune, zůstane osm sekund a zmizí a zobrazí se i přes otevřenou obrazovku. `false`: řádky se ukazují v chatu                                                                                                                                                                                                     |
| `saysIcon`                    | text                     | prázdný                                  | Předmět vykreslený na kartě, např. minecraft:compass. Prázdná hodnota nevykreslí žádný                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `saysColor`                   | text                     | prázdný                                  | Barva pozadí karty jako hex, např. 1E2630. Prázdná hodnota použije tmavou břidlicovou                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `saysImage`                   | text                     | prázdný                                  | PNG z klientských assetů balíčku roztažené přes kartu jako její pozadí, např. rubyworld:textures/gui/card.png, vykreslené přes barvu. Prázdná hodnota nevykreslí nic                                                                                                                                                                                                                                                                                                                                                                                              |
| `saysBackground`              | boolean                  | `true`                                   | `true`: vykreslit panel karty, ohraničení a barevný pruh a tmavé pozadí za uvítáním a poznámkami o držení. `false`: zůstane jen text, který si ponechá stín, a saysImage, pokud je nastaven                                                                                                                                                                                                                                                                                                                                                                       |
| `saysFont`                    | text                     | prázdný                                  | Písmo textu karty, pojmenované jako namespace:název, např. rubyworld:runes pro assets/rubyworld/font/runes.json balíčku. Prázdná hodnota použije písmo RDPL                                                                                                                                                                                                                                                                                                                                                                                                       |
| `toasts`                      | boolean                  | `false`                                  | `true`: zobrazovat oznámení hry, vyskakovací okna v pravém horním rohu pro úspěchy, odemčené recepty, rady z tutoriálu a systémová oznámení, včetně oznámení jiných módů. `false`: nezobrazí žádná. Projeví se při příštím připojení do světa nebo na server. Šablona světa může místo toho vypsat druhy, které se zobrazí                                                                                                                                                                                                                                        |
| `hiddenToasts`                | seznam                   | `["unsecure_server_warning"]`            | Toasty, které se nikdy nezobrazí, i když `toasts` zobrazuje jejich druh. Systémový toast se pojmenuje malými písmeny svého id, každý další toast úplným názvem třídy, i z modů. Seznam serveru dorazí každému hráči při připojení, a `unsecure_server_warning` se zobrazí dřív, než seznam dorazí, takže rozhoduje vlastní seznam každého hráče. Projeví se při příštím připojení do světa nebo na server. Šablona světa nastaví stejný seznam jako `hiddenToasts`                                                                                                |
| `pregenOnNewWorld`            | celé číslo, 0 až 8192    | `0`                                      | Jak daleko kolem spawnu, v chuncích, se novému světu vytvoří terén dřív, než v něm někdo hraje. Hra si sama vytvoří 12 chunků kolem spawnu, takže 12 je spodní mez a 0 znamená tuto mez, ne nic: terén, který hra stejně měla vytvořit, se převezme a osvětlí v jednom uspořádaném průchodu místo postupného přicházení. Zvyš hodnotu, pokud chceš sáhnout dál, než sahá hra sama                                                                                                                                                                                 |
| `pregenToBorder`              | boolean                  | `false`                                  | `true`: novému světu se vytvoří terén až k hranici světa místo pevného počtu chunků, vystředěně na hranici místo na spawn. Svět, jehož hranice nebyla nikdy přisunuta, nemá hranici k dosažení a přeskočí se. `false`: terén se vytvoří v pevném počtu chunků kolem spawnu                                                                                                                                                                                                                                                                                        |
| `pregenAllDimensions`         | boolean                  | `false`                                  | `true`: vytvořit terén každé dimenze, kterou server drží, včetně módových, nejdřív Overworld a zbytek v pořadí id, místo jen těch v pregenDimensions. Ty uvedené v pregenDimensionsWhenEntered se stále nechají pro prvního návštěvníka. `false`: terén se vytvoří jen u dimenzí v pregenDimensions                                                                                                                                                                                                                                                               |
| `pregenResume`                | boolean                  | `false`                                  | `true`: běh, který byl zastaven nebo přerušen, navazuje tam, kde přestal, při příštím načtení světa, místo aby začal znovu. `false`: začne znovu                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `pregenChunksInFlight`        | celé číslo, 1 až 512     | `32`                                     | Kolik chunků si běh tvorby terénu vyžádá od hry najednou. Víc udrží generovací vlákna zaneprázdněnější a server méně odpovídá tomu, kdo je držen a sleduje                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pregenBackup`                | boolean                  | `false`                                  | `true`: zkopíruje svět do nedotčené zálohy, jakmile předgenerování skončí, zatímco hráči jsou stále drženi. Kopie je to, co by reset obnovil, a kopie, jejíž balíčky už neodpovídají, se zahodí a vytvoří znovu. `false`: záloha se nedělá                                                                                                                                                                                                                                                                                                                        |
| `resetClearsEntities`         | boolean                  | `true`                                   | `true`: odstranit každou entitu, která není hráč, když se mapa resetuje. `false`: entity zůstanou na místě                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `resetClearsScores`           | boolean                  | `true`                                   | `true`: vrátit každý cíl, který balíček vede, na nulu při resetu mapy, aby nový zápas začínal od nuly. Samotné týmy se zachovají. `false`: skóre zůstanou, jak jsou                                                                                                                                                                                                                                                                                                                                                                                               |
| `resetClearsInventory`        | boolean                  | `false`                                  | `true`: vyprázdnit inventář každého hráče, včetně brnění a druhé ruky, když se mapa resetuje. `false`: inventáře se ponechají                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `resetClearsExperience`       | boolean                  | `false`                                  | `true`: vrátit zkušenosti každého hráče na úroveň nula, když se mapa resetuje. `false`: zkušenosti se ponechají                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `spawnChunkRadius`            | celé číslo, 0 až 1024    | `128`                                    | Jak daleko od spawn bodu, v blocích, se chunky drží načtené, ať je tam hráč, nebo ne, zaokrouhleno na celé chunky jako (bloky + 8) / 16 na každou stranu, takže 128 drží 8 chunků na každou stranu. Při startu světa připraví Overworld čtverec o 4 chunky širší na každou stranu dřív, než je server připraven, při 128 tedy 25 krát 25 chunků. 0 nepřipraví ani nedrží žádné, takže oblast spawnu se uvolní jako kdekoli jinde. RDPL drží chunky vlastními tickety, takže na 1.21.1 herní pravidlo spawnChunkRadius nedělá nic, dokud je tento klíč v platnosti |
| `spawnChunkRadii`             | seznam                   | prázdný                                  | Poloměr pro Overworld zapsaný jako dimenze=bloky, jako v minecraft:overworld=64, který přepíše spawnChunkRadius. Spawn chunky má jen Overworld, takže položka pro jakoukoli jinou dimenzi nic nemění                                                                                                                                                                                                                                                                                                                                                              |
| `welcomeSays`                 | seznam                   | `[WELCOME]`                              | Uvítací řádky, zobrazené zeleně při každém přihlášení a po předgenerování. Holá položka je řádek pro všude; položka dimenze=zpráva ji pro tu dimenzi přepíše a také vítá každý příchod tam, např. minecraft:the_nether=Vítej v Netheru!. Prázdná zpráva za = tu dimenzi ztiší; prázdný seznam nezobrazí nic. Ponechán na této výchozí hodnotě mluví jazykem každého hráče                                                                                                                                                                                         |
| `pregenBorderLimit`           | celé číslo, 1 až 1875000 | `8192`                                   | Nejdál, kam smí hranice sahat, v chuncích na obě strany, než se tvorba terénu až k ní odmítne. Je tu, aby zastavilo chybu běžící týdny, ne aby se zvyšovala, a balíček ji nastavit nemůže. Čtverec 8192 má 268 milionů chunků **Jen konfigurace.**                                                                                                                                                                                                                                                                                                                |
| `pregenDimensions`            | seznam                   | `["minecraft:overworld"]`                | V kterých dimenzích se novému světu vytvoří terén, podle id, v zadaném pořadí, jedna po druhé                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pregenDimensionsWhenEntered` | seznam                   | prázdný                                  | Dimenze, jejichž terén se nevytváří předem, ale až když do nich poprvé někdo vstoupí, ve stejném dosahu, přičemž všichni jsou drženi stejným způsobem, dokud není hotovo. Dimenze uvedená zde i v pregenDimensions se prostě vytvoří předem                                                                                                                                                                                                                                                                                                                       |
| `pregenRunningSays`           | text                     | `World pregeneration running, %d%% done` | Zpráva o průběhu, kterou hráči vidí při generování světa, kde %d je procento a druhé %s dimenze. Prázdná hodnota jim neřekne nic. Ponechána na této výchozí hodnotě mluví jazykem každého hráče                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenFinishedSays`          | text                     | `World pregeneration finished`           | Zpráva, kterou hráči vidí, když generování skončí. Prázdná hodnota jim neřekne nic. Ponechána na této výchozí hodnotě mluví jazykem každého hráče                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `pregenStoppedSays`           | text                     | `World pregeneration stopped`            | Zpráva, kterou hráči vidí, když se generování předčasně zastaví. Prázdná hodnota jim neřekne nic. Ponechána na této výchozí hodnotě mluví jazykem každého hráče                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pregenSpectatingSays`        | text                     | `Spectating until the world is ready`    | Zpráva uprostřed obrazovky, kterou hráči vidí, zatímco jsou během generování světa drženi v režimu pozorovatele. Prázdná hodnota nezobrazí nic. Ponechána na této výchozí hodnotě mluví jazykem každého hráče                                                                                                                                                                                                                                                                                                                                                     |
| `pregenLogo`                  | text                     | `center`                                 | Kde logo stojí, když předgenerování skončí: left, center nebo right, nad textem uprostřed obrazovky. Zobrazuje se vždy; neznámé slovo se čte jako center                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pregenBackupSays`            | text                     | `Pack requested world backup`            | Zpráva uprostřed obrazovky, kterou hráči vidí, zatímco se tato záloha kopíruje. Prázdná hodnota nezobrazí nic                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `resetSays`                   | text                     | `Pack requested map reset`               | Řádek uprostřed obrazovky, který se hráčům zobrazí, zatímco /rdpl reset vrací mapu zpět. Prázdná hodnota resetuje potichu                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `resetSendsTo`                | text                     | `spawn`                                  | Kam se hráči po resetu umístí: spawn, pozice jako x,y,z, nebo dimenze:x,y,z, aby byli posláni do jiného světa                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `resetRuns`                   | text                     | prázdný                                  | Funkce spuštěná poté, co reset vyčistil mapu, pojmenovaná namespace:cesta. Prázdná hodnota nespustí nic                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

### Prázdný svět

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` rozhoduje o této skupině. Generování prázdného světa a jeho plošina.

| Nastavení                         | Typ                       | Výchozí                   | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------------- | ------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | boolean                   | `false`                   | `true`: vygeneruje uvedené dimenze jako prázdný prostor s plošinou v spawn bodu a bez čehokoli živého, přes vygenerovanou předvolbu pro tři vanilla dimenze a přes vlastní soubory dimenzí balíčku; jakákoli jiná uvedená dimenze se vyprázdní při tvorbě terénu. Volba se uchová se světem při jeho vytvoření, takže nastavení na `true` nebo `false` později nechá existující svět tak, jak byl. `false`: dimenze se generují obvyklým způsobem |
| `voidWorldDimensions`             | seznam                    | `["minecraft:overworld"]` | Které dimenze se stanou prázdnými, podle id. Prázdný seznam znamená žádné, nebo každou dimenzi, je-li `voidWorldDimensionsAreBlacklist` na `true`. Dimenze, kterou definuje jiný mód v souboru dimenze, funguje také podle id, přes vygenerované přepsání toho souboru; dimenze vytvořená v kódu zapíše varování do logu a zůstane beze změny                                                                                                     |
| `voidWorldDimensionsAreBlacklist` | boolean                   | `false`                   | `true`: uvedené dimenze zůstanou nedotčené. `false`: jen uvedené dimenze se stanou prázdnými                                                                                                                                                                                                                                                                                                                                                      |
| `voidPlatformBlock`               | blok                      | `minecraft:stone`         | Z čeho je plošina vyrobena                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `voidPlatformHeight`              | celé číslo, -2032 až 2031 | `64`                      | Souřadnice y, na níž plošina prázdného světa stojí                                                                                                                                                                                                                                                                                                                                                                                                |
| `voidPlatformSize`                | celé číslo, 1 nebo více   | `9`                       | Jak je plošina široká, zaokrouhleno dolů na liché číslo, aby ležela vystředěně na spawnu                                                                                                                                                                                                                                                                                                                                                          |
| `voidWorld`                       | text                      | `default`                 | Generování prázdného světa a jeho plošina [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                  |

### Drak

*co dělá která skupina*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Nastavení     | Typ     | Výchozí | Co dělá                                                                                                                                                                                                 |
| ------------- | ------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | boolean | `true`  | `true`: celé to se vůbec děje: drak, jeho lišta, krystaly, fontána, na které stojí, a znovuzrození, které hráč spustí pomocí end krystalů. Patří do skupiny `structures`. `false`: nic z toho se neděje |

`dragonFight` patří do skupiny `structures` a rozhoduje, zda se to celé vůbec děje: drak, jeho lišta, krystaly, fontána, na které stojí, a znovuzrození, které hráč spustí pomocí end krystalů. Vyprázdněný End ho vynechá, pokud ho balíček nepožaduje, a běžný End ho má, pokud balíček neřekne jinak, takže se vyplatí nastavit `dragonFight` oběma směry.

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](08-game-modes.md) · [Další →](09-control-2.md)
