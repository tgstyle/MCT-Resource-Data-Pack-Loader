[Obsah](../../HOWTO.md#čeština) · [← Předchozí](05-creatures-and-hazards-1.md) · [Další →](06-the-world-1.md)

## Zakázky

*tvorové a nebezpečí*

`<namespace>/orders/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Soubor obsahuje seznam `orders` a vedle něj tři nastavení pro celý balíček; první soubor, který některé nastaví, o něm rozhoduje.

Zakázka je práce, kterou pro hráče vykonávají varianty entit uvedené jako její přijímatelé: kopou bloky, které uvádí, v její oblasti, nebo přenášejí její předměty z jiných truhel a nosí, co získají, do její truhly. Každý způsob zahájení funguje z klienta vanilly:

- **Cedule.** Polož ceduli na truhlu nebo vedle ní a na první řádek napiš slovo `sign` zakázky. Zakázka se otevře u té truhly a druhý řádek cedule ukazuje, kolik předmětů je stále žádáno. Rozbití cedule nebo truhly ji zruší.
- **Nástroj.** Klikni pravým tlačítkem na pracovníka, bez plížení, nástrojem druhu `tool` dané zakázky. Pracovník nástroj vezme, jakýkoli nástroj, který držel, se vrátí tobě a zakázku vykonává u nejbližší truhly v její oblasti.
- **Zásobní truhla.** Pojmenuj truhlu `stockName` na kovadlině a polož ji. Každý předmět v jejím prvním řádku se udržuje doplněný na plný stack: pracovníci ho nosí z jiných truhel v oblasti první zakázky `haul` balíčku, pod přijímateli, prioritou a oblastí té zakázky.
- **Vesnický pozemek.** Pozemek, který uvádí `orderSign`, postaví ceduli sám. Truhla musí být přímo pod cedulí nebo vedle ní a šablona pozemku ji musí obsahovat. Zakázku smí vykonávat jakýkoli volný pracovník, kterého zakázka uvádí v `takers` (takový, kterého nikdo nenajal a který není v žádném týmu), a jako každá zakázka vytváří volné pracovníky. Neplatí žádné body, kořist ani funkci, protože ji neotevřel žádný hráč, proto jí dej `standing`, aby zůstala otevřená. Cedule se slovem, které nemá žádná zakázka, zapíše při načtení svého chunku chybu. Na otočeném pozemku se strukturní mapou se cedule řídí půdorysem celé mapy, takže u dílu menšího než jeho buňka je posunutá o velikost buňky minus šířku dílu.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Dvě další zakázky. První drží své dělníky mimo pozemky, které hráč, jenž ji otevřel, nesmí kopat. Druhá se otevírá jen hráčům, kteří získali pokrok a patří do týmu, a jen v zimě a v nadsvětí. Hráč, který nesplňuje podmínky, uvidí „You cannot open that order yet“ a zakázka zůstane zavřená.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Nastavení vedle `orders`:

| Klíč        | Povinný | Hodnota        | Výchozí | Co dělá                                                                                                                                                                                                   |
| ----------- | ------- | -------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | ne      | řetězec        | `Stock` | Jméno, které z položené truhly dělá zásobní truhlu, porovnávané bez ohledu na velikost písmen. Prázdné zásobní truhly vypne                                                                               |
| `hire`      | ne      | název předmětu | žádný   | Najme volného pracovníka: klikni na něj pravým tlačítkem tímto předmětem, bez plížení, a je tvůj a předmět se spotřebuje. Volný pracovník nepatří žádnému hráči ani týmu. Metadata jako `minecraft:dye:4` |
| `spawnCap`  | ne      | celé číslo     | `1`     | Kolik pracovníků může jedna zakázka u své truhly spawnovat, když k ní žádný nepřijde. `0` nespawnuje žádného                                                                                              |

Klíče zakázky:

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Klíč                                                                                                      | Povinný           | Hodnota                              | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------------------------------------------------------------------------------------------- | ----------------- | ------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                     | ano               | `gather`, `mine`, `farm` nebo `haul` |          | `gather` a `mine` kopou bloky, které uvádí `blocks`, jako samotný blok nebo jako to, co dropuje, všude, kde je jedna strana otevřená vzduchu nebo bloku, který není plná kostka. `farm` sklízí plně vzrostlé plodiny a každou znovu zasadí z jejích vlastních semen. `haul` nosí předměty, které uvádí `blocks`, z jiných truhel a kontejnerů do truhly zakázky                                      |
| `blocks`                                                                                                  | ano, kromě `farm` | název slovníku rud                   | žádný    | Co zakázka chce, například `oreIron`, `logWood` nebo `cropWheat`, porovnáváno bez ohledu na velikost písmen. U zakázky `farm` omezí sklízené plodiny na ty, které to dropují                                                                                                                                                                                                                         |
| `area`                                                                                                    | ne                | celé číslo                           | `16`     | Jak daleko od truhly práce sahá, v blocích podél každé osy                                                                                                                                                                                                                                                                                                                                           |
| `areaByTier`                                                                                              | ne                | seznam celých čísel                  | žádný    | Dosah podle úrovně sklizně nástroje pracovníka: první položka pro žádný nástroj nebo úroveň 0, pak jedna položka na úroveň a poslední položka pro každou úroveň za koncem. Přepíše `area`                                                                                                                                                                                                            |
| `deliver`                                                                                                 | ne                | `chest` nebo `self`                  | `chest`  | `chest` přináší získané do truhly zakázky. `self` to drží ve vlastním úložišti pracovníka a zakázka to počítá, jakmile je získáno                                                                                                                                                                                                                                                                    |
| `limit`                                                                                                   | ne                | celé číslo                           | `64`     | Kolik předmětů zakázka chce, než se uzavře                                                                                                                                                                                                                                                                                                                                                           |
| `standing`                                                                                                | ne                | celé číslo                           | `0`      | Nad `0` se zakázka nikdy neuzavře: drží v truhle tolik svých předmětů a pracuje, kdykoli jich je méně. `limit` se pak nečte                                                                                                                                                                                                                                                                          |
| `wins`                                                                                                    | ne                | funkce nebo objekt                   | žádná    | Spustí se jako každý odměněný hráč, když je zakázka splněna: hráč, který ji otevřel, nebo každý člen týmu, pro který byla otevřena, a je online. Bere id funkce, nebo objektovou podobu nad touto tabulkou (viz Skripty v libovolné definici v kapitole Vrstva ovládání)                                                                                                                             |
| `points`                                                                                                  | ne                | celé číslo                           | `0`      | Body, které se připíšou každému odměněnému hráči, když je zakázka splněna, v každém cíli, který má zapnuté `points.order`. Zakázka, která se nikdy nesplní, nic neplatí                                                                                                                                                                                                                              |
| `loot`                                                                                                    | ne                | tabulka kořisti                      | žádná    | Tabulka kořisti, která se vylosuje jednou pro každého odměněného hráče, když je zakázka splněna. Předměty přijdou do jeho inventáře, nebo mu spadnou k nohám, když je plný                                                                                                                                                                                                                           |
| `workers`                                                                                                 | ne                | celé číslo                           | `1`      | Nejvíce pracovníků na zakázce najednou                                                                                                                                                                                                                                                                                                                                                               |
| `priority`                                                                                                | ne                | celé číslo                           | `0`      | Nečinný pracovník bere nejdřív otevřenou zakázku s nejvyšší prioritou, pak nejbližší                                                                                                                                                                                                                                                                                                                 |
| `takers`                                                                                                  | ano               | seznam                               |          | Kdo ji smí vykonávat: název varianty, `team:<team>` pro kteréhokoli člena týmu skóre, nebo `tag:<tag>` pro kteroukoli entitu s tímto tagem                                                                                                                                                                                                                                                           |
| `sign`                                                                                                    | ne                | řetězec                              | žádný    | Slovo na prvním řádku cedule, které zakázku otevře, porovnáváno bez ohledu na velikost písmen                                                                                                                                                                                                                                                                                                        |
| `speed`                                                                                                   | ne                | číslo                                | `1`      | Násobí rychlost kopání pracovníka. `2` kope dvakrát rychleji než hráč se stejným nástrojem                                                                                                                                                                                                                                                                                                           |
| `claims`                                                                                                  | ne                | `ignore` nebo `owner`                | `ignore` | `owner` přiměje dělníky přeskočit každý blok nebo truhlu, které hráč, jenž zakázku otevřel, nesmí rozbít: uvnitř claimu, jehož členem není, nebo tam, kde pravidlo `break` zóny blok odmítá. Claim, jehož otevírající je offline, se počítá jako zavřený, a zakázka, kterou otevřel vesnický pozemek, nemá otevírajícího, takže přeskočí každý blok v claimu. `ignore` funguje všude, kde jsou bloky |
| `advancement`                                                                                             | ne                | název pokroku                        | žádný    | Hráč otevře zakázku (cedulí, nástrojem nebo zásobní truhlou) jen tehdy, když má tento pokrok                                                                                                                                                                                                                                                                                                         |
| `team`, `objective` a `scoreAtLeast`, `dietAtLeast` a `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | ne                | jako u zámku receptu                 | žádný    | Postavení, které otevírající hráč potřebuje, kontrolované jako u zámku receptu                                                                                                                                                                                                                                                                                                                       |
| `gate`                                                                                                    | ne                | klíč brány                           | žádný    | Otevírající hráč musí mít odemčenou tuto bránu                                                                                                                                                                                                                                                                                                                                                       |
| `data`                                                                                                    | ne                | kontroly dat                         | žádné    | Data hráče, která musí otevírající hráč splňovat, zapsaná stejně jako `data` brány spawnu                                                                                                                                                                                                                                                                                                            |
| `seasons` a `dimensions`                                                                                  | ne                | seznamy                              | žádné    | Zakázka se otevře jen v těchto ročních obdobích a těchto dimenzích                                                                                                                                                                                                                                                                                                                                   |
| `tool`                                                                                                    | ne                | druh nástroje                        | žádný    | Druh nástroje, například `pickaxe`, `axe`, `shovel` nebo `hoe`, který pravým kliknutím dá pracovníkovi tuto zakázku. Pracovník, jehož nástroj blok nesklidí, se vrátí k truhle pro nástroj tohoto druhu                                                                                                                                                                                              |

**Jak pracovník pracuje.** Varianta, kterou příjemce uvádí, nebo každá varianta, je-li některý příjemce tým nebo tag, hledá práci jednou za sekundu, dokud je nečinná. Vezme nejlepší otevřenou zakázku, jejíž truhla je v její oblasti plus 32 bloků, rezervuje si ji; rezervace zanikne, když přestane pracovat, a vydrží přes uložení a znovunačtení. Kopání trvá tak dlouho, jako by trvalo hráči držícímu nástroj pracovníka, včetně Účinnosti, a Štěstí se počítá do dropů; Hedvábný dotek ne. Co vykope, jde do jeho předmětů `storage`, má-li je varianta, jinak do vedlejší ruky, nikdy na zem. Když už nic neunese, dojde k truhle a vloží vše dovnitř. Každý blok opotřebí nástroj a pracovník, kterému se nástroj rozbije, se vrátí k truhle pro další stejného druhu, nebo si na minutu odpočine, když žádný není. Pracovník při smrti dropne svůj nástroj i to, co má v rukou, a jeho úložiště se rozsype jednou, jako vždy. `mobGriefing` ho nezastaví, protože o práci požádal hráč.

**Kdo pracuje pro koho.** Když je hráč, který zakázku otevře, v týmu skóre, berou ji jen pracovníci toho týmu. Jinak zakázka patří tomu hráči a pracovník patří prvnímu hráči, který mu dá práci, nástrojem, pomocí `hire` nebo převzetím zakázky toho hráče; od té chvíle pracuje jen na zakázkách tohoto hráče. Volný pracovník, kterého najme nebo mu dá nástroj hráč v týmu, se k tomu týmu přidá.

**Spawn u truhly.** Zakázka, která deset sekund neměla pracovníka, spawnuje jednoho ze svých příjemců mezi variantami vedle své truhly, nejvýše do `spawnCap` pro tu zakázku. Pracovník, kterého spawnuje, patří týmu nebo hráči zakázky.

## Expozice

*tvorové a nebezpečí*

`<namespace>/exposures/*.json`

Cesta k souboru je název nebezpečí a zpráva o smrti se bere z lang klíče `death.attack.rdpl.<file name>`.

Nebezpečí definované balíčkem: pojmenované bloky, předměty, dimenze, biomy, struktury, oblasti jeskyní, výšky a roční období vystavují hráče, kteří stojí poblíž těchto bloků, nosí tyto předměty nebo se zdržují v těchto dimenzích, po úrovních, přičemž každá úroveň uplatňuje efekty a pravidelné poškození. Nebezpečí se dá také chytit od okolních mobů a hráčů, nebo může padat s deštěm ([Nákaza a počasí](#nákaza-a-počasí)). Jeden soubor definuje jedno nebezpečí, víc jich běží vedle sebe. Výchozí hodnoty u jednotlivých klíčů jsou čísla, která používá radiace v Immersive World.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` a `onEnter` každé úrovně berou také objektovou podobu, ukázanou tady s oběma:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Klíč                  | Povinné           | Hodnota                                       | Výchozí               | Co dělá                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ----------------- | --------------------------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | jeden z jedenácti | seznam `block` nebo `block=level`             |                       | Bloky, které vystavují hráče stojícího poblíž. Bez úrovně platí 1                                                                                                                                                                                                                                                       |
| `items`               | jeden z jedenácti | seznam `item` nebo `item=level`               |                       | Předměty, které vystavují hráče, jenž je nese nebo má na sobě, v inventáři, ve vedlejší ruce, ve slotech brnění a ve slotech Baubles. Název může být také `#ore`, `*` nebo jakákoli podoba, jakou má název předmětu jinde                                                                                               |
| `dimensions`          | jeden z jedenácti | seznam `dim` nebo `dim=level`                 |                       | Id dimenzí nebo `namespace:name` souboru dimenze balíčku, které vystavují každého hráče v nich                                                                                                                                                                                                                          |
| `biomes`              | jeden z jedenácti | seznam `biome` nebo `biome=level`             |                       | Biomy, které vystavují každého hráče, jenž v nich stojí. `#` označuje typ BiomeDictionary                                                                                                                                                                                                                               |
| `environments`        | jeden z jedenácti | seznam `environment` nebo `environment=level` |                       | Prostředí, která vystavují každého hráče v dimenzi, dokud jsou zapnutá, pojmenovaná tak, jak je pojmenuje soubor dimenze. Počítá se i `default`. Bez úrovně se bere 1                                                                                                                                                   |
| `structures`          | jeden z jedenácti | seznam `structure` nebo `structure=level`     |                       | Struktury, které vystavují hráče uvnitř nich. Struktura z balíčku platí do vzdálenosti `range` bloků                                                                                                                                                                                                                    |
| `caveRegions`         | jeden z jedenácti | seznam `region` nebo `region=level`           |                       | Oblasti jeskyní, které vystavují hráče v nich. Holý název převezme jmenný prostor tohoto souboru                                                                                                                                                                                                                        |
| `heights`             | jeden z jedenácti | seznam `from:to=level`                        |                       | Pásma výšky Y, která vystavují hráče v nich. Nechte jednu stranu prázdnou, aby neměla žádný limit                                                                                                                                                                                                                       |
| `seasons`             | jeden z jedenácti | seznam `season` nebo `season=level`           |                       | Roční období cyklu ročních období dimenze z balíčku, která vystavují každého hráče, dokud platí, pojmenovaná tak, jak je pojmenuje `seasons.order` dimenze. Bez úrovně platí 1. Dimenze bez ročních období se nikdy neshoduje                                                                                           |
| `seasonDimension`     | ne                | id dimenze nebo `namespace:name`              | vlastní dimenze hráče | Dimenze, jejíž cyklus ročních období čte `seasons`. Když to vynecháte, čte se dimenze, ve které hráč je                                                                                                                                                                                                                 |
| `levels`              | ano               | seznam úrovní                                 |                       | Žebříček závažnosti, první položka je úroveň 1. Hráč dostane nejvyšší úroveň, jaké dosáhne kterýkoli zdroj                                                                                                                                                                                                              |
| `immunity`            | ne                | název lektvaru                                | žádný                 | Efekt, jehož nositel není vystaven vůbec                                                                                                                                                                                                                                                                                |
| `immuneItems`         | ne                | seznam názvů předmětů                         | žádný                 | Entita, která nosí nebo drží kterýkoli z těchto předmětů (sloty brnění, obě ruce a sloty Baubles), není vystavena vůbec, stejně jako u `immunity`. Název může být také `#ore` nebo `*`. Uveďte jeden kus na každou část obleku; stačí jakýkoli jeden kus. Neznámý název předmětu se zaznamená jako chyba a ignoruje se. |
| `immuneTeams`         | ne                | seznam názvů týmů scoreboardu                 | žádný                 | Členové těchto týmů (soubory týmů balíčku nebo `/scoreboard teams`) nejsou vystaveni. Neznámý název týmu se nikdy neshoduje.                                                                                                                                                                                            |
| `onClear`             | ne                | id funkce nebo objekt                         | žádný                 | Spustí se jako hráč, když jeho úroveň klesne na 0, včetně přepnutí do kreativního režimu. Bere id funkce, nebo objektovou podobu nad touto tabulkou.                                                                                                                                                                    |
| `scanInterval`        | ne                | ticky                                         | `20`                  | Jak často se kontroluje okolí a inventář                                                                                                                                                                                                                                                                                |
| `range`               | ne                | bloky                                         | `10`                  | Jak daleko sahá expozice bloku, jako koule                                                                                                                                                                                                                                                                              |
| `sourcesForNextLevel` | ne                | celé číslo                                    | `0`                   | Tolik blízkých zdrojů jedné úrovně ji posune o úroveň výš. `0` to vypne                                                                                                                                                                                                                                                 |
| `skipsCreative`       | ne                | boolean                                       | `true`                | `true`: hráči v kreativním režimu a v režimu pozorovatele zůstanou nedotčeni. `false`: zasahuje je to také                                                                                                                                                                                                              |

### Úrovně

*expozice*

Každá úroveň:

| Klíč             | Povinné | Hodnota               | Výchozí | Co dělá                                                                                                                                                          |
| ---------------- | ------- | --------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | ano     | název lektvaru        |         | Efekt, který úroveň na hráči označuje. Jeho přítomnost spouští poškození, takže by měl být takový, který balíček pro toto nebezpečí definuje                     |
| `damage`         | ne      | půlsrdce              | `0`     | Poškození uštědřené každých `damageInterval` ticků, dokud úroveň platí. Ignoruje zbroj                                                                           |
| `damageInterval` | ne      | ticky                 | `160`   | Jak často poškození dopadne                                                                                                                                      |
| `effects`        | ne      | seznam efektů         | žádný   | Další efekty uplatněné současně, ve stejném tvaru jako u typů lektvarů. Bez `duration` se řídí oknem skenování                                                   |
| `onEnter`        | ne      | id funkce nebo objekt | žádný   | Spustí se jako hráč pokaždé, když se úroveň změní na tuto, nahoru nebo dolů. Bere id funkce, nebo objektovou podobu ukázanou nad tabulkou [Expozice](#expozice). |

První kontrola po připojení hráče nezobrazí žádné karty: hráč nalezený na úrovni 0 se nechá být, takže `onClear` neběží, a hráč nalezený nad úrovní 0 spustí `onEnter` té úrovně.

Imunita má tři podoby a každá z nich nechá nositele nevystaveného: lektvar `immunity`, jeden z předmětů `immuneItems` nošených nebo držených, nebo členství v jednom z týmů `immuneTeams`. Změna úrovně spustí `onEnter` nové úrovně (id funkce, nebo objektová podoba), nebo `onClear`, klesne-li úroveň na 0. Funkce běží s oprávněním úrovně 2 a @s je hráč, až poté, co se použije značkový efekt úrovně. První kontrola po připojení nastaví počáteční úroveň bez spuštění, takže hráč, který se přihlásí už vystaven, nespustí nic, dokud se úroveň nezmění, a respawn úroveň zachová. Stejná změna také spouští spouštěč karty `exposure_level`.

Efekty úrovně trvají o něco déle než do dalšího skenování, takže když hráč odejde, vyprchají samy. Zpráva o smrti způsobené poškozením z expozice se čte z `death.attack.rdpl.<file name>`, což zajišťují lang soubory balíčku.

Zdroj, který platí u hráčových nohou, se ověřuje při každé kontrole, takže přestane působit, jakmile hráč místo opustí.

### Nákaza a počasí

*expozice*

Dva další zdroje, zapsané ve stejném souboru. Nositelé a vystavení nositelé předávají nebezpečí okolním příjemcům a déšť nebo bouřka vystavují hráče, na které padají.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Klíč                | Povinné           | Hodnota                             | Výchozí            | Co dělá                                                                                                                    |
| ------------------- | ----------------- | ----------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | jeden z jedenácti | seznam `entity` nebo `entity=level` |                    | Moby, nebo `minecraft:player`, které nebezpečí vždy předávají na dané úrovni. Bez úrovně platí 1                           |
| `contagious`        | ne                | boolean                             | `false`            | `true`: každý vystavený předává nebezpečí na úrovni, kterou drží. `false`: nešíří se                                       |
| `catchers`          | ne                | seznam názvů entit                  | `minecraft:player` | Kdo se může nakazit. Mob se nakazí jen od nositelů, nikdy z bloků, předmětů ani počasí                                     |
| `contagionRange`    | ne                | bloky                               | `4`                | Jak daleko nositel dosáhne, jako koule                                                                                     |
| `contagionChance`   | ne                | `0` až `1`                          | `0.1`              | Šance, že se při každém skenování nositele nakazí každý příjemce v dosahu                                                  |
| `contagionDuration` | ne                | ticky                               | `1200`             | Jak dlouho nakažené nebezpečí drží získanou úroveň. Nová nákaza spustí čas znovu                                           |
| `weather`           | jeden z jedenácti | seznam `kind` nebo `kind=level`     |                    | `rain` vystavuje hráče, na kterého prší: otevřená obloha nad hlavou v biomu, kde prší. `thunder` platí během bouře         |
| `weatherDimensions` | ne                | seznam `dim`                        | každá dimenze      | Id dimenzí nebo `namespace:name` souboru dimenze balíčku, kde počasí vystavuje hráče                                       |
| `inDimensions`      | ne                | seznam `dim`                        | každá dimenze      | Id dimenzí nebo `namespace:name` souboru dimenze z balíčku. Když je nastaveno, soubor ukazuje hráče jen v těchto dimenzích |

Nakažené nebezpečí se ve skenování počítá jako další zdroj, vyhrává nejvyšší úroveň jako u každého jiného, a chrání proti němu i `immunity`. Nic se nešíří, dokud jsou `contagionRange` a `contagionChance` nad `0` a soubor nepojmenuje `carriers` nebo nenastaví `contagious`; moby se sledují jen tehdy, když to nějaký soubor požaduje.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](05-creatures-and-hazards-1.md) · [Další →](06-the-world-1.md)
