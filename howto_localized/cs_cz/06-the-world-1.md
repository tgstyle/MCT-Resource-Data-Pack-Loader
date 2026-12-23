[Obsah](../../HOWTO.md#čeština) · [← Předchozí](05-creatures-and-hazards-2.md) · [Další →](06-the-world-2.md)

# Svět

## Šablony světa

*svět*

`<namespace>/worldtemplates/*.json`

Cesta k souboru je název šablony, kterým ji lze v konfigurační volbě `worldTemplate` vybrat přímo.

Shrne tvar světa do jednoho souboru, takže balíček dodá celý svět najednou.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": [0],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" }
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| Klíč         | Povinné | Hodnota                                                             | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------- | ------------------------------------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | ne      | řetězec                                                             | název souboru | Zobrazuje se v logu a ve zprávách                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `default`    | ne      | název biomu nebo `void`                                             | `void`        | Čím se vyplní biom, který blokování odstranilo                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `roles`      | ne      | objekt role na biom                                                 | žádný         | Biomy plnící určité role, například oceán nebo řeka                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structures` | ne      | objekt [názvu struktury](11-reference.md#seznamy-hodnot) na boolean | žádný         | Vanilla struktury nastavené na `true` nebo `false`                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `settings`   | ne      | objekt                                                              | žádný         | Nastavení, která šablona dává tomuto módu, například `oreWhitelist` nebo `pregenOnNewWorld`. `pregenRuns` se spustí, když pregen skončí, a `resetRuns`, když se provede reset. Každý přijímá id funkce, nebo objekt s `runs`, `script` nebo `scriptFile`, `args` a `include`, vše volitelné. Funkce běží první, pak skript, jak je uvedeno v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici); skript, který selže, se zapíše do logu a nic nezmění |
| `dimensions` | ne      | seznam id nebo názvů                                                | každá dimenze | Na které dimenze se vztahuje, podle id nebo `namespace:name` souboru dimenze balíčku                                                                                                                                                                                                                                                                                                                                                                                            |
| `gameRules`  | ne      | objekt: id dimenze na pravidla                                      | žádný         | Herní pravidla pro každé id dimenze, jak je uvedeno v [Herní pravidla](#herní-pravidla), pod soubory `gamerules`. Počítají se jen dimenze, které pokrývá seznam `dimensions` šablony                                                                                                                                                                                                                                                                                            |

Nastavení, které patří do `settings`, existuje jen tam: konfigurace pro ně žádný klíč nemá. Klíč na nejvyšší úrovni, který v tabulce není, a název v `settings`, který není nastavením, se zapíšou do logu jako varování, a to pro každou šablonu, kterou balíček obsahuje, nejen pro aktivní, takže překlep se ukáže hned. Když je skupina `control` nastavena na `global` nebo `off`, log uvede, že nastavení aktivní šablony se pro ni nečtou.

Která šablona je aktivní, určuje konfigurační volba `worldTemplate`. Při hodnotě `auto` vyhrává balíček s nejvyšší prioritou, který nějakou dodává, ve stejném pořadí, jakým se řídí všechno ostatní. Pojmenování šablony zde ji vybere přímo.

## Herní pravidla

*svět*

`<namespace>/gamerules/*.json`

Název souboru si zvolíš sám, čte se jen složka a víc souborů se skládá.

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

Každý klíč je id světa, ke kterému pravidla patří: `0` pro Overworld, `-1` pro nether, `1` pro End a cokoli, co mód používá pro vlastní dimenze. Hodnoty jsou řetězce, stejně jako v příkazu `/gamerule`, takže `"false"` a ne `false`. Uplatní se na nové světy. Soubor dimenze nese stejná pravidla v bloku `gameRules`, který platí vždy jen pro daný svět. Pravidlo změněné ve hře, příkazem `/gamerule` operátora nebo jiným modem, se uloží se světem a po restartu platí místo hodnoty z balíčku; jeho vrácení na hodnotu z balíčku uloženou změnu zruší. Blok `gameRules` šablony světa leží pod těmito soubory a `gameRules` souboru dimenze nad nimi. `rules.gameRules` prostředí přepisuje všechna z nich, dokud je prostředí zapnuté; změna operátora příkazem `/gamerule` má přednost před každou hodnotou balíčku a zůstává i při přepínání prostředí, a to i tehdy, když je nastavena zpět na hodnotu balíčku, dokud balíček to pravidlo přes dimenzi nepřestane klást.

## Biomy

*svět*

`<namespace>/biomes/*.json`

Cesta k souboru je registrační název biomu, takže `mypack/biomes/ruby_forest.json` registruje `mypack:ruby_forest`. `name` je jen to, co se zobrazí hráči.

Všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### Biom

*biomy*

| Klíč        | Povinné | Hodnota                                 | Výchozí            | Co dělá                                                                                                                                                                                                            |
| ----------- | ------- | --------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`      | ne      | řetězec                                 | název souboru      | Název zobrazený hráči                                                                                                                                                                                              |
| `id`        | ne      | celé číslo                              | přidělí se za tebe | Pevné id biomu. Nastav ho jen tehdy, když ho potřebuješ stabilní                                                                                                                                                   |
| `inherits`  | ne      | název souboru (`ns:cesta` nebo `cesta`) | žádná              | Vyjde z jiného souboru biomu a přepíše jen to, co se liší. Vanilla biomy se místo toho jmenují přes `baseBiome`                                                                                                    |
| `types`     | ne      | seznam slovníkových typů                | odhadnuto          | Zaregistruje biom pod těmito typy, například `FOREST`, `COLD`, `WET` nebo `NETHER`, aby ho našly jiné módy. Při vynechání je Forge co nejlépe odhadne z počtu stromů, výšky, teploty, srážek a bloku povrchu biomu |
| `baseBiome` | ne      | název biomu                             | žádný              | Existující biom, ze kterého se zkopírují nastavení                                                                                                                                                                 |
| `requires`  | ne      | seznam id módů nebo namespace balíčků   | žádný              | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                  |

### Podnebí

*biomy*

| Klíč          | Povinné | Hodnota                 | Výchozí | Co dělá                                                             |
| ------------- | ------- | ----------------------- | ------- | ------------------------------------------------------------------- |
| `temperature` | ne      | desetinné číslo         | `0.5`   | Pod 0.15 sněží, nad 1.0 je pouštní horko                            |
| `rainfall`    | ne      | desetinné číslo, 0 až 1 | `0.5`   | Jak je vlhko                                                        |
| `rain`        | ne      | boolean                 | `true`  | Zda se počasí vůbec děje: `true` ano, `false` počasí tam nikdy není |
| `snow`        | ne      | boolean                 | `false` | `true`: déšť padá jako sníh. `false`: nepadá                        |

### Povrch a barvy

*biomy*

| Klíč              | Povinné | Hodnota             | Výchozí       | Co dělá                                                    |
| ----------------- | ------- | ------------------- | ------------- | ---------------------------------------------------------- |
| `baseHeight`      | ne      | desetinné číslo     | `0.1`         | Výška terénu. Hladina moře je 0, pláně 0.125               |
| `heightVariation` | ne      | desetinné číslo     | `0.2`         | Jak je kopcovitý                                           |
| `topBlock`        | ne      | název bloku         | tráva         | Povrchový blok                                             |
| `fillerBlock`     | ne      | název bloku         | hlína         | Hned pod povrchem                                          |
| `stoneBlock`      | ne      | název bloku         | kámen         | Hlavní část podloží                                        |
| `waterColor`      | ne      | hexadecimální barva | `FFFFFF`      | Odstín vody                                                |
| `grassColor`      | ne      | hexadecimální barva | podle podnebí | Odstín trávy, místo barvy, kterou by dala teplota a srážky |
| `foliageColor`    | ne      | hexadecimální barva | podle podnebí | Odstín listí, stejným způsobem                             |
| `snowColor`       | ne      | hexadecimální barva | z dimenze     | Odstín sněhu na zemi, nadřazený `snowColor` dimenze        |

### Výzdoba a spawnování

*biomy*

| Klíč                | Povinné | Hodnota                                                                                | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                              |
| ------------------- | ------- | -------------------------------------------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | ne      | objekt                                                                                 | vanilla počty  | Počty na chunk. Čtou se názvy `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` a `waterlily`, dále `falls`, kde hodnota nad nulou znamená, že se generují jezera a prameny, a `extratreechance`, procentuální šance na jeden strom navíc. Jakýkoli jiný název se zaloguje a ignoruje |
| `spawns`            | ne      | seznam objektů                                                                         | vanilla seznam | Viz níže                                                                                                                                                                                                                                                                                                                                             |
| `keepDefaultSpawns` | ne      | boolean                                                                                | `false`        | `true`: ponechat vanilla seznam vedle tvého. `false`: použije se jen tvůj seznam                                                                                                                                                                                                                                                                     |
| `spawnChance`       | ne      | desetinné číslo, pod 1                                                                 | `0.1`          | Jak pravděpodobné je umístění dalšího stáda při prvním vytvoření země. Hra losuje dál, dokud se daří, takže 1 nikdy nepřestane a zaplní svět, až dojde místo. Cokoli od 0.99 výš se odmítne a použije se 0.99                                                                                                                                        |
| `spawnRates`        | ne      | objekt `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` na násobitel | žádný          | Jak často se tu spawnují nepřátelské moby, místo globálních nastavení. Viz níže                                                                                                                                                                                                                                                                      |

Položka spawnu přijímá `entity` (povinné), `type` (`creature`, jeden z [typů tvorů](11-reference.md#seznamy-hodnot)), `weight` (`10`), `min` (`1`) a `max` (`min`).

`spawnRates` se týká jen nepřátelských mobů a ničeho jiného. Přijímá čtyři klíče a žádné další: `surfaceDay` a `surfaceNight` pro místa, kde je vidět nebe, `undergroundDay` a `undergroundNight` pro místa, kde ne. Každý je násobitelem toho, jak často se smí nepřátelský mob objevit: `1` je běžná četnost, `0` je zastaví úplně, hodnota pod 1 některé pokusy utlumí a hodnota nad 1 pustí pokusy, které by hra jinak odmítla, takže `2` znamená dvakrát tolik. Vynechaný klíč znamená, že biom nerozhoduje, a použije se globální nastavení pro daný čas a místo. Cokoli jiného zde zapsaného není klíč a ignoruje se, takže četnost pojmenovaná podle typu tvora nedělá vůbec nic.

### Úprava existujícího bioma

*biomy*

Soubor pojmenovaný podle už zaregistrovaného bioma, například `minecraft/biomes/plains.json` pro `minecraft:plains`, nedefinuje nový biom. Mění ten existující. Upravit lze kterýkoli zaregistrovaný biom, i z jiného modu. Soubor pojmenovaný pro nezaregistrovaný biom z `minecraft` nebo z načteného modu se zaloguje a ignoruje.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Klíč         | Povinné | Hodnota        | Výchozí    | Co dělá                                                                                                                                                                                                             |
| ------------ | ------- | -------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | ne      | seznam objektů | žádný      | Položky přidané do seznamů spawnů bioma. Co biom už spawnuje, zůstane, a `keepDefaultSpawns` tu nemá vliv                                                                                                           |
| `decoration` | ne      | objekt         | beze změny | Nastaví jmenované počty na chunk; názvy jsou stejné jako u nového bioma. Neuvedený počet zůstane, jaký je. `pumpkins`, `desertwells`, `ice`, `fossils` a `rocks` patří k novému biomu a tady se zalogují a ignorují |

Každý jiný klíč patří k novému biomu a tady se zaloguje a ignoruje.

### Kde se generuje

*biomy*

| Klíč          | Povinné | Hodnota                                    | Výchozí | Co dělá                                                                            |
| ------------- | ------- | ------------------------------------------ | ------- | ---------------------------------------------------------------------------------- |
| `placement`   | ne      | objekt                                     | žádný   | Kde se generuje. Viz níže                                                          |
| `villageType` | ne      | `oak`, `sandstone`, `acacia` nebo `spruce` | žádný   | Z čeho je postavena vesnice stojící tady. Prázdné staví z dubu, jako by klíč nebyl |

`placement`:

| Klíč           | Povinné | Hodnota    | Výchozí | Co dělá                                                   |
| -------------- | ------- | ---------- | ------- | --------------------------------------------------------- |
| `climate`      | ne      | řetězec    | žádný   | Ke které vanilla klimatické skupině se přidá              |
| `weight`       | ne      | celé číslo | `10`    | Jak často se vybere oproti sousedům                       |
| `villages`     | ne      | boolean    | `false` | `true`: smí se generovat vesnice. `false`: nesmí          |
| `villageSpawn` | ne      | boolean    | `true`  | `true`: smí se v nich spawnovat vesničané. `false`: nesmí |
| `strongholds`  | ne      | boolean    | `false` | `true`: smí se generovat pevnosti. `false`: nesmí         |
| `playerSpawn`  | ne      | boolean    | `false` | `true`: může se sem umístit spawn světa. `false`: nemůže  |

### Výškové pásy a nebeské ostrovy

*biomy*

| Klíč           | Povinné | Hodnota                      | Výchozí         | Co dělá                                                                                                                                                                                                                                                                                                     |
| -------------- | ------- | ---------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | ne      | celé číslo                   | žádný           | Nejnižší y, kde tento biom funguje jako 3D biom. Nastavení kterékoli výšky z biomu udělá pás: sloupec mimo něj ponechá svůj vlastní biom a uvnitř něj hlásí tento biom každá buňka světa o velikosti 4 na 4 na 4. Jen světy Rubic a uplatní se při vytváření země, takže existující země zůstane, jaká byla |
| `maxHeight`    | ne      | celé číslo                   | žádný           | Nejvyšší y tohoto pásu                                                                                                                                                                                                                                                                                      |
| `replaces`     | ne      | seznam názvů biomů           | každý biom      | Omezí pás na sloupce, jejichž vlastní biom je zde uveden, takže alpský pás může ležet nad horami a nad ničím jiným                                                                                                                                                                                          |
| `skyStone`     | ne      | název bloku                  | nastavení světa | Blok, z něhož jsou pod povrchem vyrobeny nebeské ostrovy tam, kde se tento biom uplatní. U pásu s ním `topBlock` a `fillerBlock` natírají povrch ostrova, takže pás je způsob, jak dát jednomu úseku nebe vlastní ostrovy                                                                                   |
| `skyIslands`   | ne      | desetinné číslo, `-1` až `1` | nastavení světa | Práh ostrovů tam, kde se tento biom uplatní. Nižší hodnota shromáždí víc země                                                                                                                                                                                                                               |
| `skyThickness` | ne      | desetinné číslo, `0` až `8`  | nastavení světa | Jak pevné jsou ostrovy tam, kde se tento biom uplatní                                                                                                                                                                                                                                                       |

### Krátery

*biomy*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Objekt `craters` vtlačí do země kulaté mísy všude, kde tento biom leží, podobně jako je rozeklaný povrch Měsíce. Bez něj biom žádné krátery nemá. Krátery jsou součástí země, jak se poprvé vytvoří, rozmísťují se podle seedu světa a už existující země zůstává, jaká byla. Kráter je buď celý, nebo vůbec, nikdy není přeříznutý hranicí chunku: zda se kráter poblíž vesnice vytvoří, se rozhodne při prvním vytvoření kteréhokoli z jeho chunků a uloží se do savu, takže se s tím shodnou i všechny pozdější chunky, i po restartu. Fungují v každé dimenzi, v níž se biom objevuje, v overworldu, netheru, Endu i v plochém světě, ve vlastních dimenzích packu i ve vanilla, a nepotřebují žádný další mód.

O tom, zda kráter vznikne a jak je velký, rozhoduje biom ve středu kráteru, takže kráter u okraje biomu zasahuje kousek do sousedního biomu. Mísa se vykope od povrchu země dolů, uprostřed je nejhlubší a ke kraji prudce stoupá, a pak přes dno projde povrchový průchod země. Kde tento průchod pokládá půdu biomu, jako v overworldu, kryje ji `topBlock` a `fillerBlock` biomu; nether, End a plochá dimenze žádnou nepokládají, takže dnem je tam kámen nebo vrstva pod ním. Pod vodou nebo lávou se mísa naplní touto kapalinou. Kráter nikdy neprokope poslední pevný blok sloupce.

Kráter nikdy nevznikne do 12 bloků od vesnice, jejích cest, městských ulic a železničních spojů, včetně těch, které ještě musí položit, ani od [mapy struktur](07-generating-the-world.md#mapy-struktur), takže stojí na zemi, pro kterou byly naplánovány. Platí to pro vesnice generátorů vanilla, Biomes O' Plenty a Realistic Terrain Generation.

| Klíč        | Povinné | Hodnota                     | Výchozí | Co dělá                                                                                  |
| ----------- | ------- | --------------------------- | ------- | ---------------------------------------------------------------------------------------- |
| `chance`    | ne      | desetinné číslo, `0` až `1` | `0.1`   | S jakou pravděpodobností každý chunk obsahuje střed kráteru. `0` krátery vypne           |
| `minRadius` | ne      | celé číslo, `2` až `64`     | `8`     | Nejmenší poloměr kráteru v blocích                                                       |
| `maxRadius` | ne      | celé číslo, `2` až `64`     | `16`    | Největší, nikdy ne pod `minRadius`. Každý kráter si vybere poloměr rovnoměrně mezi oběma |
| `depth`     | ne      | celé číslo, `1` až `32`     | `6`     | Kolik bloků hluboko je střed mísy. Ke kraji se zmenšuje                                  |

### Teplota podle výšky

*biomy*

**Teplota podle výšky.** Biom se s rostoucí výškou ochlazuje, což dává sníh na vrcholky hor a zastavuje déšť nad určitou hranicí. Tři klíče `terrain` tuto křivku posouvají, což se hodí ve světě Rubic, kde může země ležet daleko nad nebo pod výškou, kterou hra předpokládá. Výchozí hodnoty odpovídají tomu, co dělá hra, takže balíček, který je nechá být, nic nezmění.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| Klíč                           | Hodnota         | Výchozí     | Co dělá                                                                                                                                   |
| ------------------------------ | --------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | celé číslo      | `64`        | Výška, od které se křivka měří. V této výšce a níž hlásí biom svou vlastní `temperature` beze změny                                       |
| `biomeTemperatureHeightFactor` | desetinné číslo | `-0.001667` | O kolik se teplota změní na blok nad touto výškou, tedy vlastních 0.05 na 30 bloků hry. Záporná hodnota ochlazuje s výškou, kladná ohřívá |
| `biomeTemperatureScaleMaxY`    | celé číslo      | `256`       | Výška, kde se křivka zastaví, takže svět vyšší než ten herní se neochlazuje až ke svému stropu                                            |

## Dimenze

*svět*

`<namespace>/dimensions/*.json`

Cesta k souboru pojmenovává dimenzi pro `suffix`, jehož výchozí hodnota je `DIM_<name>`. Samotná dimenze se hledá podle svého `id`, takže to je číslo, na které se odkazuje všechno ostatní.

Všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### Nejvyšší úroveň

*dimenze*

| Klíč         | Povinné | Hodnota                                 | Výchozí      | Co dělá                                                                      |
| ------------ | ------- | --------------------------------------- | ------------ | ---------------------------------------------------------------------------- |
| `id`         | ano     | celé číslo                              |              | Id dimenze. Nesmí se srážet s jiným módem                                    |
| `suffix`     | ne      | řetězec                                 | `DIM_<name>` | Složka uložení                                                               |
| `inherits`   | ne      | název souboru (`ns:cesta` nebo `cesta`) | žádná        | Vyjde z jiného souboru dimenze a přepíše jen to, co se liší                  |
| `keepLoaded` | ne      | boolean                                 | `false`      | `true`: drží ji načtenou, i když v ní nikdo není. `false`: nedrží se načtená |
| `gameRules`  | ne      | objekt                                  | žádný        | Pravidla platná jen tady                                                     |
| `darkDamage` | ne      | objekt                                  | žádný        | Ubližuje hráčům stojícím ve tmě. Viz [Poškození ve tmě](#poškození-ve-tmě)   |
| `skyEvents`  | ne      | pole objektů                            | žádný        | Padající hvězdy a meteority. Viz [Události na obloze](#události-na-obloze)   |
| `requires`   | ne      | seznam id módů nebo namespace balíčků   | žádný        | Soubor se přeskočí, pokud nejsou přítomny všechny                            |

### Existující dimenze

*dimenze*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Soubor, jehož `id` je dimenze, která už existuje, například `0` pro Overworld, `-1` pro nether, `1` pro End nebo dimenze, kterou registruje jiný mód, tu dimenzi mění, místo aby přidal novou. Uplatní se každý klíč, který soubor uvádí, a každý klíč, který vynechá, ponechává vlastní chování dimenze, takže její data úrovně a chunky zůstanou, jak jsou, a existující uložení se dál načítá.

Když je načten Galacticraft, počítají se jako existující i planety a měsíce, které on a jeho doplňky přidávají na mapu, ačkoli je Galacticraft registruje až při startu světa, takže `-28` mění Měsíc. Typ dimenze vesmírné stanice mění každou stanici tohoto typu a žádnou jinou: `-27` pokrývá stanice v Overworldu a stanice, které zůstávají načtené, jsou `-26`, což má vlastní soubor. Vlastní id jedné stanice se vybírá pro každý svět, takže ho nelze pojmenovat, a `keepLoaded` v souboru typu stanice nedělá nic.

`terrain.type` vymění generátor, takže chunky generované od té chvíle pocházejí z něj, a `generatorOptions` a `structures` se uplatní spolu s ním (u `overworld` je `generatorOptions` objekt JSON s [klíči generatorOptions](09-control-2.md#klíče-generatoroptions); předvolba superplochého světa si ponechává svůj vlastní formát); bez `terrain.type` se tyto dva klíče vynechají a log to uvede. Blok `biomes` mění biomy chunků generovaných od té chvíle. `suffix` se ignoruje, protože složka uložení zůstává té dimenze. Řádek `dimensions.existing` v souhrnu uvádí každý takto použitý soubor.

`sun` nebo `moon`, které nastavují jen `texture`, vymění obrázek na obloze dané dimenze a měsíc si ponechá své fáze. Nastavení `bodies`, `stars`, `sun.size`, `moon.size` nebo `moon.phases` na `false` nahradí celou oblohu [vlastní oblohou RDPL](#vykreslovač-oblohy).

### Blok `terrain`

*dimenze*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| Klíč               | Povinné | Hodnota                                              | Výchozí           | Co dělá                                                                                                                                   |
| ------------------ | ------- | ---------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | ne      | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Který generátor ji staví                                                                                                                  |
| `generatorOptions` | ne      | řetězec                                              | žádný             | Řetězec generátoru: pro `overworld` JSON [těchto klíčů](09-control-2.md#klíče-generatoroptions), pro `flat` předvolba superplochého světa |
| `structures`       | ne      | boolean                                              | `true`            | Zda se generují vanilla struktury: `true` ano, `false` ne                                                                                 |
| `fillBlock`        | ne      | název bloku                                          | `minecraft:stone` | Pro `cave` hornina, z níž je svět tvořen. Vanilla rudy nahrazují jen kámen, takže jiný blok žádné nedostane                               |
| `seaLevel`         | ne      | celé číslo, 0 až 255                                 | `32`              | Pro `cave` je každý otevřený prostor pod touto výškou mořem. `0` žádné moře nenechá                                                       |
| `seaFluid`         | ne      | název tekutiny                                       | `minecraft:water` | Pro `cave` tekutina, z níž je moře tvořeno                                                                                                |
| `waterLakeChance`  | ne      | celé číslo, 0 nebo více                              | `0`               | U `cave` jde o šanci na vodní jezero v každém chunku: `10` znamená 1 ku 10, `1` znamená jedno v každém chunku. `0` jich nevytváří         |
| `lavaLakeChance`   | ne      | celé číslo, 0 nebo více                              | `0`               | U `cave` totéž pro lávové jezero. Prostá 1 ku N, na rozdíl od `lavaLakeChance` v `generatorOptions`                                       |
| `dungeonAttempts`  | ne      | celé číslo, 0 nebo více                              | `0`               | Pro `cave` kolikrát na chunk se zkusí vanilla kobka. Většina pokusů žádnou místnost nenajde a nic nepostaví; v Overworldu se zkouší `8`   |

`cave` staví uzavřený svět vysoký 256 bloků: bedrock uzavírá podlahu a strop, každý v tloušťce od jednoho do pěti bloků, náhodně, a všechno mezi nimi je `fillBlock`, otevřené jeskyněmi a tunely samotné RDPL. `generatorOptions` pro něj nic nedělá. Je-li `structures` nastaveno na `true`, skrz horninu procházejí šachty.

Jezera a dungeony se umisťují před vlastní dekorací biomu a `waterlakes`, `lavalakes` a `dungeons` v [nastavení struktur](#šablony-světa) šablony světa je stále vypínají. Stalaktity a stalagmity nepotřebují žádný klíč terénu: stačí dva [záznamy worldgenu](07-generating-the-world.md#položky-worldgenu) typu `spire`, jejichž `dimensions` jmenují jeskyni, jeden s `"snap": "ceiling"` a `"hanging": true`, jeden s `"snap": "floor"`, oba s `"replace": ["minecraft:air"]` a `attempts` jako počtem na chunk, jak je v [příkladu s krápníky](06-the-world-2.md#oblasti-jeskyní).

### Blok `biomes`

*dimenze*

| Klíč        | Povinné      | Hodnota                     | Výchozí            | Co dělá                                                                                                                                            |
| ----------- | ------------ | --------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | ne           | `inherit`, `single`, `list` | `inherit`          | `inherit` používá běžnou mapu biomů, `single` používá všude jeden biom, `list` rozloží biomy z `biomeList` po dimenzi stejně jako běžná mapa biomů |
| `biome`     | při `single` | název biomu                 | `minecraft:plains` | Který biom to je                                                                                                                                   |
| `biomeList` | při `list`   | seznam názvů biomů          | žádný              | Jediné biomy, které `list` používá, v oblastech srovnatelné velikosti a pestrosti jako u běžné mapy                                                |

### Blok `sky`

*dimenze*

| Klíč               | Povinné | Hodnota                           | Výchozí | Co dělá                                                                                                                                                                                                                                              |
| ------------------ | ------- | --------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | ne      | boolean                           | `true`  | Zda do ní proniká denní světlo. `true`: ano. `false`: ne                                                                                                                                                                                             |
| `surfaceWorld`     | ne      | boolean                           | `true`  | Zda se mapy a kompasy chovají jako v Overworldu. `true`: ano. `false`: ne                                                                                                                                                                            |
| `respawn`          | ne      | boolean                           | `true`  | Zda se zde hráči znovu objevují. `true`: ano. `false`: ne                                                                                                                                                                                            |
| `respawnDimension` | ne      | celé číslo                        | žádný   | Kde se objeví místo toho                                                                                                                                                                                                                             |
| `spawning`         | ne      | boolean                           | `true`  | `true`: spawnují se moby. `false`: nespawnují se                                                                                                                                                                                                     |
| `nether`           | ne      | boolean                           | `false` | `true`: pro portály a stropy se bere jako nether. `false`: není                                                                                                                                                                                      |
| `beds`             | ne      | boolean                           | `true`  | `true`: postele fungují normálně. `false`: postele explodují                                                                                                                                                                                         |
| `waterVaporizes`   | ne      | boolean                           | `false` | `true`: umístěná voda se vypaří: kbelíky a dispenzery vytvoří páru místo vody, rozbitý nebo roztavený led nezanechá nic a láva teče jako v Netheru. Voda, která už ve světě je nebo ji vytvořil terén, zůstává. `false`: umístěná voda zůstane vodou |
| `cloudHeight`      | ne      | celé číslo                        | `128`   | Kde se vznášejí mraky                                                                                                                                                                                                                                |
| `cloudColor`       | ne      | hexadecimální barva               | žádný   | Odstín mraků                                                                                                                                                                                                                                         |
| `cloudSpeed`       | ne      | desetinné číslo                   | `1.0`   | Jak rychle mraky plují. `0` je drží na místě, záporná hodnota je obrací                                                                                                                                                                              |
| `cloudLayers`      | ne      | seznam objektů                    | žádný   | Několik vrstev mraků. Viz [Mlha, světlo, mraky a žár](#mlha-světlo-mraky-a-žár)                                                                                                                                                                      |
| `groundLevel`      | ne      | celé číslo                        | `63`    | Hladina moře, používá se pro horizont a hledání spawnu                                                                                                                                                                                               |
| `movementFactor`   | ne      | desetinné číslo                   | `1.0`   | Poměr vzdáleností k Overworldu. Nether používá 8                                                                                                                                                                                                     |
| `fogColor`         | ne      | hexadecimální barva nebo `sample` | žádný   | Odstín mlhy v poledne. V noci tmavne jako vanilla mlha. `sample` smíchá oblohu se zemí kolem hráče                                                                                                                                                   |
| `showFog`          | ne      | boolean                           | `false` | `true`: hustá mlha jako v netheru. `false`: žádná hustá mlha                                                                                                                                                                                         |
| `fogDensity`       | ne      | desetinné číslo, 0 až 1           | `0.0`   | Jak hustá je mlha. `0` ponechá vanilla dohlednost, `1` ji stáhne na 8 bloků                                                                                                                                                                          |
| `fogGroundWeight`  | ne      | desetinné číslo, 0 až 1           | `0.5`   | S `fogColor: sample` kolik váhy má země oproti obloze                                                                                                                                                                                                |
| `skyColor`         | ne      | hexadecimální barva               | žádný   | Odstín oblohy v poledne. V noci tmavne a v dešti a při bouři šedne jako vanilla obloha                                                                                                                                                               |
| `fixedTime`        | ne      | celé číslo, ticky                 | žádný   | Zamkne denní dobu                                                                                                                                                                                                                                    |
| `sunriseColors`    | ne      | boolean                           | `true`  | Zda jsou východ a západ slunce zabarveny. `true`: ano. `false`: ne                                                                                                                                                                                   |
| `ambientLight`     | ne      | desetinné číslo, 0 až 1           | `0.0`   | Minimální světlo všude                                                                                                                                                                                                                               |
| `darkness`         | ne      | objekt                            | žádný   | Odstraní minimální světlo, takže neosvětlená místa zčernají. Viz [Skutečná tma](#skutečná-tma)                                                                                                                                                       |
| `nightVisionColor` | ne      | hexadecimální barva               | žádný   | Dokud má hráč noční vidění, nebe a mlha přijmou tuto barvu a s dobíhajícím efektem postupně vyblednou. Vykresluje se jen na klientu                                                                                                                  |
| `nightVisionFog`   | ne      | boolean                           | `true`  | `true`: `nightVisionColor` obarví mlhu stejně jako oblohu. `false`: obloha ji převezme sama a mlha se pod Nočním viděním zjasní jako ve vanille. Kreslí se jen na klientu                                                                            |
| `lightSkyColor`    | ne      | hexadecimální barva               | žádný   | Odstín denního světla na blocích a mobech                                                                                                                                                                                                            |
| `lightBlockColor`  | ne      | hexadecimální barva               | žádný   | Odstín světla pochodní a jiného světla bloků                                                                                                                                                                                                         |
| `skyFactor`        | ne      | desetinné číslo, 0 až 1           | `1.0`   | Jak jasné denní světlo vypadá. Kreslí se jen na klientu, takže spawnování mobů se nemění                                                                                                                                                             |
| `starBrightness`   | ne      | desetinné číslo, 0 až 1           | žádný   | Jak jasné jsou hvězdy                                                                                                                                                                                                                                |
| `sunBrightness`    | ne      | desetinné číslo, 0 až 1           | `1.0`   | Jak jasně se kreslí slunce                                                                                                                                                                                                                           |
| `moonBrightness`   | ne      | desetinné číslo, 0 až 1           | `1.0`   | Jak jasně se kreslí měsíc, a s `bodies` každé těleso, které nemá vlastní `brightness`                                                                                                                                                                |
| `heat`             | ne      | objekt                            | žádný   | Žhavé chvění nad pohledem. Viz [Mlha, světlo, mraky a žár](#mlha-světlo-mraky-a-žár)                                                                                                                                                                 |
| `renderSky`        | ne      | boolean                           | `true`  | `true`: kreslí oblohu, slunce, měsíc a hvězdy. `false`: nekreslí nic z oblohy, slunce, měsíce ani hvězd a zbude barva mlhy                                                                                                                           |
| `renderClouds`     | ne      | boolean                           | `true`  | `true`: mraky se kreslí. `false`: nekreslí se žádné mraky                                                                                                                                                                                            |
| `renderWeather`    | ne      | boolean                           | `true`  | `true`: déšť a sníh se kreslí. `false`: nekreslí se déšť ani sníh                                                                                                                                                                                    |
| `sun`              | ne      | objekt                            | žádný   | Tvoje vlastní slunce. Viz [Vykreslovač oblohy](#vykreslovač-oblohy)                                                                                                                                                                                  |
| `bodies`           | ne      | seznam objektů                    | žádný   | Planety a měsíce zavěšené na obloze. Viz [Vykreslovač oblohy](#vykreslovač-oblohy)                                                                                                                                                                   |
| `stars`            | ne      | objekt                            | žádný   | Tvoje vlastní hvězdné pole. Viz [Vykreslovač oblohy](#vykreslovač-oblohy)                                                                                                                                                                            |

### Vykreslovač oblohy

*dimenze*

Nastavení kteréhokoli z `sun`, `moon`, `bodies` nebo `stars` vymění vanilla oblohu za vlastní oblohu RDPL, která kreslí stejnou kopuli, záři východu a prázdnotu jako vanilla, ale slunce, další tělesa a hvězdy bere z balíčku. Kreslí se jen na klientu a dedikovaný server ji nikdy nenačte. `renderSky: false` stále vítězí a nekreslí nic a `renderClouds: false` je způsob, jak vytvořit oblohu bez mraků.

Bez `bodies` zůstává vanilla měsíc s fázemi. S `bodies` je seznam vším kromě slunce, takže prázdný seznam je obloha bez měsíce.

Těleso může počkat na výzkum. Dej mu `gate`, název [brány](06-the-world-2.md#brány), a zůstane mimo oblohu hráče, dokud pro něj tato brána není otevřená. Brána nepotřebuje `dimension`. Seznam, který dá prostředí, nahradí seznam dimenze i s branami.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` otáčí sluncem, měsícem nebo tělesem kolem středu jeho vlastního obrázku, po směru hodinových ručiček, jak se na něj díváte, a `spin` ho otáčí dál o tolik stupňů za sekundu herního času, přičtených k `roll`. Obrázek si drží svůj úhel k dráze, po které putuje. `tilt` posune slunce nebo vanilkový měsíc stranou od dráhy slunce, kladná hodnota na sever, stejně jako `bodies[].tilt` u tělesa. Prstenec tělesa se s jeho obrázkem neotáčí a slunce z vlastní oblohy AsmodeusCore se neotáčí také. Klíče `moon` se při zadaných `bodies` ignorují.

`sun.color` obarví slunce a `sun.auraColor` rozprostře kolem něj jemnou záři, sluneční závoj. Obě slábnou s deštěm a `sunBrightness` stejně jako samotné slunce. Fungují ve vanilla obloze [existující dimenze](#existující-dimenze), v obloze Overworldu z AsmodeusCore i na [tělese Galacticraftu](#tělesa-galacticraftu), stejně jako ve vlastní obloze RDPL, a [časové okno](#blok-time) je může na část dne změnit. Těleso, které má být hvězdou, dostane stejnou záři a čáry jako slunce.

| Klíč                   | Povinné | Hodnota                              | Výchozí          | Co dělá                                                                                                                                                                                                                                                              |
| ---------------------- | ------- | ------------------------------------ | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | ne      | cesta k textuře                      | vanilla slunce   | Obrázek slunce                                                                                                                                                                                                                                                       |
| `sun.size`             | ne      | desetinné číslo                      | `30`             | Polovina šířky slunce ze vzdálenosti 100. `0` ho skryje                                                                                                                                                                                                              |
| `sun.color`            | ne      | hexadecimální barva                  | bílá             | Odstín slunce                                                                                                                                                                                                                                                        |
| `sun.gate`             | ne      | název brány                          | žádný            | Skryje slunce každému hráči, dokud pro něj tato brána není otevřená. Název, který žádná brána nemá, slunce ukáže a zaloguje chybu                                                                                                                                    |
| `sun.auraColor`        | ne      | hexadecimální barva                  | žádná            | Barva záře kolem slunce. Bez ní žádná záře není                                                                                                                                                                                                                      |
| `sun.auraSize`         | ne      | desetinné číslo                      | `1.5`            | Poloměr záře jako násobek `sun.size`. `0` záři skryje. Bez `sun.auraColor` nemá účinek                                                                                                                                                                               |
| `sun.auraHorizon`      | ne      | desetinné číslo, stupně              | `0`              | Když je nastaveno, záře slábne s výškou slunce a je plná jen u obzoru a zmizí o tolik stupňů nad ním. `0` nechá záři stále stejnou                                                                                                                                   |
| `sun.lineCount`        | ne      | celé číslo, 0 až 64                  | `0`              | Počet tenkých čar vycházejících ze slunce, rovnoměrně rozmístěných od středů jeho hran. `8` dá jednu čáru z každého rohu a z každého středu hrany. `0` nenakreslí žádnou                                                                                             |
| `sun.lineStart`        | ne      | desetinné číslo, 0 až 1000           | `0.25`           | Kde čáry začínají, jako násobek `sun.size`, měřeno k okraji čtverce. `0.25` je viditelný okraj vanilla textury slunce, `1` celý okraj čtyřúhelníku textury                                                                                                           |
| `sun.lineLength`       | ne      | desetinné číslo, 0 až 1000           | `3`              | Jak daleko každá čára sahá za svůj začátek, jako násobek `sun.size`. Na konci čára zeslábne do ztracena. Čáry sledují náklon a otáčení slunce a v dešti slábnou, ale u obzoru neslábnou, takže dlouhé čáry mohou vystoupit nad obzor, i když je slunce těsně pod ním |
| `sun.lineWidth`        | ne      | desetinné číslo, 0 až 10             | `0.02`           | Plná šířka čáry jako zlomek `sun.size`                                                                                                                                                                                                                               |
| `sun.lineColor`        | ne      | hexadecimální barva                  | `#40C0C0C0`      | Barva čar. 8 číslic je ARGB, 6 číslic znamená plnou nepruhlednost. Alfa určuje sílu na začátku čáry                                                                                                                                                                  |
| `moon.texture`         | ne      | cesta k textuře                      | vanilla měsíc    | Obrázek měsíce: list jeho osmi fází, čtyři vedle sebe a dvě pod sebou, jako vanilla `moon_phases.png`, pokud `moon.phases` není `false`                                                                                                                              |
| `moon.phases`          | ne      | logická hodnota                      | `true`           | `true` čte obrázek měsíce jako list osmi fází, čtyři vedle sebe a dvě pod sebou. `false` vykreslí celý obrázek jako jeden měsíc každou noc a přesune dimenzi na vlastní oblohu RDPL                                                                                  |
| `moon.size`            | ne      | desetinné číslo                      | `20`             | Polovina šířky měsíce ze vzdálenosti 100. `0` ho skryje. S `bodies` se vynechá                                                                                                                                                                                       |
| `bodies[].texture`     | ano     | cesta k textuře                      |                  | Obrázek tělesa                                                                                                                                                                                                                                                       |
| `bodies[].size`        | ne      | desetinné číslo                      | `20`             | Polovina jeho šířky ze vzdálenosti 100. Vanilla měsíc má `20`                                                                                                                                                                                                        |
| `bodies[].angle`       | ne      | desetinné číslo, stupně              | `180`            | Jak daleko po dráze slunce leží za sluncem. `180` je místo vanilla měsíce. Při `followsTime` nastaveném na `false` se měří od bodu přímo nad hlavou, takže `0` je zenit a `90` horizont                                                                              |
| `bodies[].tilt`        | ne      | desetinné číslo, stupně              | `0`              | Jak daleko leží stranou od dráhy slunce, na sever nebo na jih. `angle` běží podél dráhy, `tilt` napříč                                                                                                                                                               |
| `bodies[].body`        | ne      | název                                | žádný            | Nebeské těleso balíčku, podle názvu nebo názvu souboru. Pokud nastavuje `ring`, stejný prstenec se kreslí kolem tohoto tělesa, za ním i před ním                                                                                                                     |
| `sun.tilt`             | ne      | desetinné číslo, stupně              | `0`              | Jak daleko leží slunce stranou od své dráhy, na sever nebo na jih, jako `bodies[].tilt` u tělesa                                                                                                                                                                     |
| `sun.roll`             | ne      | desetinné číslo, stupně              | `0`              | Otáčí obrázkem slunce kolem jeho středu po směru hodinových ručiček                                                                                                                                                                                                  |
| `sun.spin`             | ne      | desetinné číslo, stupně za sekundu   | `0`              | Obrázek dál otáčí, přičítá se k `roll`. Záporná hodnota ho otáčí na druhou stranu                                                                                                                                                                                    |
| `sun.flip`             | ne      | `horizontal`, `vertical` nebo `both` | žádná            | Zrcadlí obrázek: `horizontal` zleva doprava, `vertical` shora dolů, `both` oběma směry. Na velikosti písmen nezáleží. Jakákoli jiná hodnota zapíše varování a obrázek se vykreslí bez zrcadlení                                                                      |
| `moon.tilt`            | ne      | desetinné číslo, stupně              | `0`              | Jak daleko leží vanilkový měsíc stranou od své dráhy, jako `sun.tilt`. S `bodies` se vynechává                                                                                                                                                                       |
| `moon.roll`            | ne      | desetinné číslo, stupně              | `0`              | Otáčí obrázkem měsíce kolem jeho středu po směru hodinových ručiček. S `bodies` se vynechává                                                                                                                                                                         |
| `moon.spin`            | ne      | desetinné číslo, stupně za sekundu   | `0`              | Obrázek měsíce dál otáčí, jako `sun.spin`. S `bodies` se vynechává                                                                                                                                                                                                   |
| `moon.flip`            | ne      | `horizontal`, `vertical` nebo `both` | žádná            | Zrcadlí obrázek měsíce jako `sun.flip`. S `bodies` se vynechá                                                                                                                                                                                                        |
| `bodies[].roll`        | ne      | desetinné číslo, stupně              | `0`              | Otáčí jeho obrázkem kolem jeho středu po směru hodinových ručiček. Prstenec z `body` zůstává, jak je                                                                                                                                                                 |
| `bodies[].spin`        | ne      | desetinné číslo, stupně za sekundu   | `0`              | Obrázek dál otáčí, přičítá se k `roll`. Záporná hodnota ho otáčí na druhou stranu                                                                                                                                                                                    |
| `bodies[].flip`        | ne      | `horizontal`, `vertical` nebo `both` | žádná            | Zrcadlí jeho obrázek jako `sun.flip`. Prstenec z `body` zůstane, jaký je                                                                                                                                                                                             |
| `bodies[].followsTime` | ne      | boolean                              | `true`           | `true`: otáčí se se sluncem. `false`: visí nehybně na obloze, místo aby se otáčelo se sluncem                                                                                                                                                                        |
| `bodies[].gate`        | ne      | název brány                          | žádný            | Skryje těleso každému hráči, dokud je pro něj tato brána otevřená. Název, který žádná brána nemá, zobrazí těleso a zaznamená chybu                                                                                                                                   |
| `bodies[].brightness`  | ne      | desetinné číslo, 0 až 1              | `moonBrightness` | Jak jasně se toto těleso kreslí, namísto `moonBrightness`, a nenásobí se jím. Pokud není uvedeno, těleso použije `moonBrightness`                                                                                                                                    |
| `bodies[].auraColor`   | ne      | hexadecimální barva                  | žádná            | Barva záře kolem tělesa, jako [`sun.auraColor`](#vykreslovač-oblohy). Bez ní žádná záře není                                                                                                                                                                         |
| `bodies[].auraSize`    | ne      | desetinné číslo                      | `1.5`            | Poloměr záře jako násobek `bodies[].size`, jako `sun.auraSize`. `0` ji skryje. Bez `bodies[].auraColor` nemá účinek                                                                                                                                                  |
| `bodies[].auraHorizon` | ne      | desetinné číslo, stupně              | `0`              | Když je nastaveno, záře slábne s výškou tělesa, jako `sun.auraHorizon`. `0` nechá záři stálou                                                                                                                                                                        |
| `bodies[].lineCount`   | ne      | celé číslo, 0 až 64                  | `0`              | Počet tenkých čar vycházejících z tělesa, jako `sun.lineCount`. `0` nekreslí žádnou                                                                                                                                                                                  |
| `bodies[].lineStart`   | ne      | desetinné číslo, 0 až 1000           | `0.25`           | Kde čáry začínají, jako násobek `bodies[].size`, jako `sun.lineStart`                                                                                                                                                                                                |
| `bodies[].lineLength`  | ne      | desetinné číslo, 0 až 1000           | `3`              | Jak daleko každá čára sahá za svůj začátek, jako násobek `bodies[].size`, jako `sun.lineLength`. Na konci čára zeslábne do ztracena                                                                                                                                  |
| `bodies[].lineWidth`   | ne      | desetinné číslo, 0 až 10             | `0.02`           | Plná šířka čáry jako zlomek `bodies[].size`, jako `sun.lineWidth`                                                                                                                                                                                                    |
| `bodies[].lineColor`   | ne      | hexadecimální barva                  | `#40C0C0C0`      | Barva čar, jako `sun.lineColor`. 8 číslic je ARGB, 6 číslic znamená plnou nepruhlednost                                                                                                                                                                              |
| `stars.count`          | ne      | celé číslo                           | `1500`           | Kolik je hvězd                                                                                                                                                                                                                                                       |
| `stars.size`           | ne      | desetinné číslo                      | `0.15`           | Nejmenší hvězda; největší je o dvě třetiny větší                                                                                                                                                                                                                     |

### Mlha, světlo, mraky a žár

*dimenze*

Tyto klíče leží v bloku `sky` vedle starších, které fungují dál jako dřív. Všechny se kreslí jen na klientu, takže je dedikovaný server ignoruje a žádné uložení se nemění.

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` jednou za sekundu přečte horní bloky ve čtverci 33 na 33 bloků kolem hráče, nasvítí jejich barvy z mapy podle denní doby a smíchá je s barvou oblohy. Mlha se k novému vzorku plynule blíží. `fogDensity` funguje se vzorkovanou barvou mlhy, nastavenou i žádnou. Pod vodou, v lávě a při oslepení zůstává vanilla mlha.

`lightSkyColor` a `lightBlockColor` zabarvují mapu světla, takže každý osvětlený blok i mob přijme odstín. `skyFactor` škáluje, jak jasné denní světlo vypadá, zatímco úroveň světla, kterou server počítá pro spawnování a plodiny, zůstává stejná.

Bez `cloudLayers` mění `cloudSpeed` rychlost jediné vanilla vrstvy ve výšce `cloudHeight`. S `cloudLayers` je každá položka samostatná vrstva a `cloudHeight`, `cloudSpeed` a `cloudColor` doplní, co položka vynechá. `renderClouds: false` stále nekreslí žádné.

`sunBrightness` a `moonBrightness` tlumí slunce a měsíc navíc k vanilla útlumu v dešti, ve vanilla obloze i ve vlastní z části [Vykreslovač oblohy](#vykreslovač-oblohy).

`fogDimsSky` nechá husté mlhy skrýt oblohu. Slunce, měsíc, tělesa a hvězdy [vlastní oblohy](#vykreslovač-oblohy), [skybox a polární záře](#skybox-polární-záře-a-duha) slábnou o `fogDimsSky` násobek hustoty mlhy, která právě platí, včetně těch z [časových oken](#blok-time), a skybox při tom přebírá barvu mlhy. Duha s tím neslábne.

`heat` položí na pohled vlnité chvění, dokud hráč stojí v biomu alespoň tak teplém jako `minTemperature`. Poušť má 2.0 a pláně 0.8. Chvění se během několika sekund zesiluje a slábne a pod vodou je vypnuté. Potřebuje podporu shaderů od grafické karty a je vypnuté, dokud běží jiný celoobrazovkový shader, například pohled diváka.

`mode` určuje, kam chvění dopadne. `screen` zkreslí pevný pás přes spodní část obrazovky, ať se hráč dívá kamkoli. `world` místo toho sleduje krajinu: terén blíž než `startDistance` bloků zůstane ostrý, chvění sílí směrem k vzdálenému okraji dohlednosti, kde se zavírá mlha, a obloha se nikdy nechvěje, ať se hráč dívá dolů, přímo nebo nahoru.

| Klíč                   | Povinné | Hodnota                 | Výchozí       | Co dělá                                                                             |
| ---------------------- | ------- | ----------------------- | ------------- | ----------------------------------------------------------------------------------- |
| `cloudLayers[].height` | ne      | desetinné číslo         | `cloudHeight` | Kde vrstva leží                                                                     |
| `cloudLayers[].speed`  | ne      | desetinné číslo         | `cloudSpeed`  | Jak rychle pluje. `0` ji drží na místě, záporná hodnota ji obrací                   |
| `cloudLayers[].color`  | ne      | hexadecimální barva     | `cloudColor`  | Její odstín                                                                         |
| `heat.strength`        | ne      | desetinné číslo, 0 až 1 | `0.1`         | Jak silné je chvění                                                                 |
| `heat.minTemperature`  | ne      | desetinné číslo         | `1.5`         | Nejchladnější teplota biomu, při které se chvění objeví                             |
| `heat.dayOnly`         | ne      | boolean                 | `true`        | `true`: chvění slábne s denním světlem a v noci zmizí. `false`: se světlem neslábne |
| `heat.mode`            | ne      | řetězec                 | `screen`      | Kam chvění dopadne, `screen` nebo `world`                                           |
| `heat.startDistance`   | ne      | desetinné číslo         | `32`          | V režimu `world` v jaké vzdálenosti v blocích chvění začíná                         |
| `fogDimsSky`           | ne      | desetinné číslo, 0 až 1 | `0`           | Jak moc mlha oblohu ztlumí. `0` ji nechá být                                        |

### Skutečná tma

*dimenze*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` odstraní minimální světlo, které hra přidává všude, takže jeskyně nebo místnost bez pochodně je černá a vidět je jen světlo bloků a oblohy. Bez tohoto klíče vypadá dimenze jako vždy. Funguje ve vlastních dimenzích RDPL a přes soubor pro [existující dimenzi](#existující-dimenze) i v Overworldu, netheru, Endu a dimenzích jiných módů; dimenze bez takového souboru si nechá své obvyklé světlo. Kreslí se jen na klientu, takže úroveň světla, kterou server počítá pro spawnování a růst plodin, zůstává stejná.

`mode` určuje, co se stane s nočním světlem oblohy. `full` stáhne na nulu i noční světlo oblohy. `block` ponechá noční světlo oblohy z vanilly a odstraní jen spodní hranici pod světlem bloků. `moon` řídí noční světlo oblohy podle Měsíce: `moonLight` obsahuje pět hodnot pro 0, 25, 50, 75 a 100 % viditelného Měsíce, od `0` (černá) po `1` (jasno jako ve dne), takže při `0` je nov úplně tmavý.

V netheru `darkness` odstraní i jeho vlastní, vyšší spodní hranici světla, pokud soubor nenastaví `ambientLight`, který pak rozhoduje. V Endu jeho rovnoměrná záře, která vše trochu prosvětluje, zůstává; nastavením `endGlow` na `false` zmizí i ona. Noční vidění tmu dál prosvětlí.

`grayNight` v režimech `block` a `moon` kreslí místa pod světlem oblohy šedě místo lehce modrého odstínu vanilla noci; v režimu `block` je navíc trochu zesvětlí. V režimu `full` se stejná šeď ukáže, dokud má hráč noční vidění. `gamma` uzamkne nastavení jasu na tuto hodnotu, dokud je hráč v dimenzi, a posuvník v nastavení grafiky ji ukazuje a nejde s ním pohnout.

| Klíč                 | Povinné | Hodnota                            | Výchozí                          | Co dělá                                                                                              |
| -------------------- | ------- | ---------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | ne      | řetězec                            | `full`                           | `full`, `block` nebo `moon`, viz výše                                                                |
| `darkness.moonLight` | ne      | seznam 5 desetinných čísel, 0 až 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | V režimu `moon` noční světlo oblohy při 0, 25, 50, 75 a 100 % Měsíce                                 |
| `darkness.grayNight` | ne      | boolean                            | `false`                          | `true`: šedé noční světlo oblohy v režimech `block` a `moon`. `false`: noční světlo oblohy není šedé |
| `darkness.endGlow`   | ne      | boolean                            | `true`                           | `true`: v Endu ponechá rovnoměrnou záři. `false`: ji odstraní                                        |
| `darkness.gamma`     | ne      | desetinné číslo, 0 až 1            | žádný                            | Uzamkne nastavení jasu v této dimenzi                                                                |

### Sníh, tekutiny, hvězdy a blesky

*dimenze*

Tyto klíče leží také v bloku `sky` a také se kreslí jen na klientu.

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` násobí barvu březového listí samostatně. Pokud chybí, březové listí bere `foliageTint` jako všechno ostatní listí.

`grassTint` násobí barvu trávy, vysoké trávy, kapradin a cukrové třtiny a `foliageTint` barvu listí a lián. Při výchozím `tintMode` stále prosvítá vlastní barva biomu a oba klíče fungují uvnitř `sky` prostředí, čímž roční období mění rostliny. Předměty v ruce a v nabídkách si své barvy ponechají.

`tintMode` určuje, jak se `grassTint`, `foliageTint` a `birchTint` setkají s vlastní barvou rostliny. `multiply`, výchozí, je vynásobí, takže vlastní barva biomu stále prosvítá. `overlay` zachovává světlé a tmavé tóny biomu, ale přitahuje je k odstínu, a střední šedá `#808080` ji nechá zhruba beze změny. `absolute` namaluje samotnou barvu odstínu v každém biomu, kromě stínování textury; listí břízy a smrku, které vanilla kreslí jednou pevnou barvou, ji také převezme, takže absolutní `birchTint` dá březám vlastní barvu. Odstín, který chybí, ponechá vlastní barvu rostliny v každém režimu.

`snowColor` zabarvuje vrstvy sněhu a sněhové bloky na zemi. Vlastní `snowColor` biomu vítězí nad dimenzí a barvy se na hranicích biomů prolínají jako u trávy.

`waterFogColor` a `lavaFogColor` nahrazují barvu mlhy, kterou kamera vidí pod vodou nebo v lávě. Noc, hloubka a noční vidění ji stále ztmavují nebo zesvětlují stejně jako vanilla barvu.

`starColor` zabarvuje hvězdy, ve vanilla obloze i ve vlastní z části [Vykreslovač oblohy](#vykreslovač-oblohy). `starTwinkle` je rozblikává: hvězdy se dělí do osmi skupin, z nichž každá tmavne a jasní vlastním tempem, a hodnota udává, jak hluboko ztmavnou, takže při `1` skupina ve svém nejnižším bodě úplně zhasne.

`lightningColor` zabarvuje blesky.

| Klíč             | Povinné | Hodnota                               | Výchozí       | Co dělá                                                                                              |
| ---------------- | ------- | ------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------- |
| `snowColor`      | ne      | hexadecimální barva                   | bílá          | Odstín vrstev sněhu a sněhových bloků                                                                |
| `waterFogColor`  | ne      | hexadecimální barva                   | `050533`      | Barva mlhy pod vodou                                                                                 |
| `lavaFogColor`   | ne      | hexadecimální barva                   | `991A00`      | Barva mlhy v lávě                                                                                    |
| `starColor`      | ne      | hexadecimální barva                   | bílá          | Odstín hvězd                                                                                         |
| `starTwinkle`    | ne      | desetinné číslo, 0 až 1               | `0.0`         | Jak hluboko hvězdy při blikání ztmavnou. `0` je drží stálé                                           |
| `grassTint`      | ne      | hexadecimální barva                   | bílá          | Vynásobí barvu trávy, vysoké trávy, kapradin a cukrové třtiny podle `tintMode`                       |
| `foliageTint`    | ne      | hexadecimální barva                   | bílá          | Vynásobí barvu listí a lián podle `tintMode`                                                         |
| `birchTint`      | ne      | hexadecimální barva                   | `foliageTint` | Vynásobí barvu březového listí podle `tintMode`                                                      |
| `tintMode`       | ne      | `multiply`, `overlay` nebo `absolute` | `multiply`    | Jak se tři odstíny rostlin setkají s vlastní barvou rostliny: vynásobí se, překryjí, nebo ji nahradí |
| `lightningColor` | ne      | hexadecimální barva                   | `737380`      | Odstín blesku                                                                                        |

### Skybox, polární záře a duha

*dimenze*

Tyto klíče leží také v bloku `sky` a také se kreslí jen na klientu.

```json
{
  "sky": {
    "skybox": {
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox.yaw` otáčí skyboxem po směru hodinových ručiček při pohledu shora, `skybox.pitch` ho naklání kolem osy východ–západ, `skybox.roll` kolem osy sever–jih a `skybox.spin` ho dál otáčí kolem jeho vlastního pólu, po `pitch` a `roll`, ve stupních za sekundu herního času; kladná hodnota ho otáčí po směru hodinových ručiček při pohledu shora, stejně jako `yaw`. S `skybox.followsTime` nastaveným na `true` se během dne otáčí spolu s hvězdami. `aurora.yaw` otáčí závoje po směru hodinových ručiček při pohledu shora. Duha, červánky a hvězdy se neotáčejí.

Jeden obrázek omotaný kolem celé oblohy místo šesti stěn:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` namaluje na oblohu tvoje vlastní obrázky, za záři východu, slunce, měsíc a hvězdy. Zadej všech šest stěn krychle jako plné cesty k texturám, rozložené tak, jak se krychle rozkládá: `up` navazuje na horní okraj `north`, `down` na jeho dolní okraj, `west` leží vlevo od něj a `east` vpravo, s `south` za `east`. Nebo zadej samotné `panorama`, jeden obrázek 2:1 omotaný kolem celé oblohy: jeho levý okraj směřuje na sever a běží po směru hodinových ručiček přes východ, jih a západ, jeho horní řádek je přímo nahoru a dolní přímo dolů. Skybox, kterému chybí stěna a nemá panorama, se vynechá a do logu přijde chyba.

`aurora` zavěsí zářivé závěsy nízko nad severní oblohu v noci. Pomalu se vlní, se západem slunce se objevují a ve dne i v dešti zmizí. `color` je barva u jejich paty a `topColor` ta, do které nahoře přecházejí.

`rainbow` ukáže duhu naproti slunci, jakmile ve dne přestane pršet. Mizí během dvou minut po skončení deště a nový příval ji smaže.

Skybox, polární záře a duha mohou každá počkat na výzkum, stejně jako [těleso](#vykreslovač-oblohy). Každému dej `gate`, název [brány](06-the-world-2.md#brány), a zobrazí se, až bude tato brána pro hráče otevřená. U duhy napiš místo `true` objekt.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Žádný vanilla klíč nedává dimenzi vlastní obrázky oblohy, polární záři ani duhu, takže tyto fungují stejně na každé verzi.

| Klíč                 | Povinné | Hodnota                              | Výchozí  | Co dělá                                                                                                                                                                     |
| -------------------- | ------- | ------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | ne      | cesta k textuře                      | žádný    | Jedna stěna krychle: `up`, `down`, `north`, `east`, `south` nebo `west`. Zadej všech šest                                                                                   |
| `skybox.panorama`    | ne      | cesta k textuře                      | žádný    | Jeden obrázek omotaný kolem celé oblohy, použitý místo stěn                                                                                                                 |
| `skybox.yaw`         | ne      | desetinné číslo, stupně              | `0`      | Otáčí skyboxem po směru hodinových ručiček při pohledu shora                                                                                                                |
| `skybox.pitch`       | ne      | desetinné číslo, stupně              | `0`      | Naklání skybox kolem osy východ–západ                                                                                                                                       |
| `skybox.roll`        | ne      | desetinné číslo, stupně              | `0`      | Naklání skybox kolem osy sever–jih                                                                                                                                          |
| `skybox.spin`        | ne      | desetinné číslo, stupně za sekundu   | `0`      | Skybox dál otáčí kolem jeho vlastního pólu, po `pitch` a `roll`                                                                                                             |
| `skybox.flip`        | ne      | `horizontal`, `vertical` nebo `both` | žádná    | Zrcadlí celý skybox stejně: `horizontal` zleva doprava, `vertical` shora dolů, `both` oběma směry. Jakákoli jiná hodnota zapíše varování a skybox se vykreslí bez zrcadlení |
| `skybox.followsTime` | ne      | boolean                              | `false`  | `true`: skybox se během dne otáčí spolu s hvězdami. `false`: neotáčí se                                                                                                     |
| `aurora.color`       | ne      | hexadecimální barva                  | `40FF90` | Barva u paty závěsů                                                                                                                                                         |
| `aurora.topColor`    | ne      | hexadecimální barva                  | `8040FF` | Barva nahoře, kde závěsy mizí                                                                                                                                               |
| `aurora.yaw`         | ne      | desetinné číslo, stupně              | `0`      | Otáčí závoje po směru hodinových ručiček při pohledu shora. `0` je sever                                                                                                    |
| `rainbow`            | ne      | boolean nebo objekt                  | `false`  | `true` nebo objekt: zobrazí duhu po dešti. `false`: žádná duha se nezobrazí                                                                                                 |
| `skybox.gate`        | ne      | název brány                          | žádný    | Skryje skybox každému hráči, dokud pro něj tato brána není otevřená. Název, který žádná brána nemá, ho zobrazí a zaloguje chybu                                             |
| `aurora.gate`        | ne      | název brány                          | žádný    | Totéž pro polární záři                                                                                                                                                      |
| `rainbow.gate`       | ne      | název brány                          | žádný    | Totéž pro duhu                                                                                                                                                              |

### Blok `physics`

*dimenze*

| Klíč           | Povinné | Hodnota                | Výchozí         | Co dělá                                                            |
| -------------- | ------- | ---------------------- | --------------- | ------------------------------------------------------------------ |
| `gravity`      | ne      | desetinné číslo, nad 0 | `1.0`           | Zrychlení pádu zde, jako násobitel vanilly. `0.17` odpovídá měsíci |
| `fallDamage`   | ne      | desetinné číslo, nad 0 | `1.0`           | Poškození pádem zde, jako násobitel                                |
| `arrowGravity` | ne      | desetinné číslo, nad 0 | podle `gravity` | Jak rychle zde šípy klesají, jako násobitel                        |

Jsou to stejné násobitele jako ve [Fyzice světa](11-reference.md#fyzika-světa), nastavené na dimenzi. Řádek `dimension=value` ze šablony světa pro tuto dimenzi stále vítězí; holá hodnota šablony světa se vztahuje jen na dimenze, které nenastavují nic vlastního. Na [tělese Galacticraftu](#tělesa-galacticraftu) je uplatňuje Galacticraft.

### Poškození ve tmě

*dimenze*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Hráč stojící tam, kde je světlo na úrovni `brightness` nebo nižší, dostává `damage` každých `interval` ticků. Hráči v kreativním režimu nebo režimu diváka zůstávají nedotčeni a nikdo nezůstává nedotčen, je-li nainstalován mod Grue. Grue místo toho loví ve tmě; přidejte id dimenze do vlastního seznamu dimenzí Grue. `brightness` je světlo, v němž hráč stojí, od 0 do 1: při `ambientLight` `0` znamená `0.05` zhruba úroveň světla 2 nebo nižší. Poškození ignoruje brnění a počítá ho jen server, takže ho dostávají i hráči bez modu.

| Klíč                     | Povinné | Hodnota                          | Výchozí | Co dělá                                                                                                                                                        |
| ------------------------ | ------- | -------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | ne      | desetinné číslo, větší než 0     | `2.0`   | Zdraví odebrané za jeden zásah. `2.0` je jedno srdce                                                                                                           |
| `darkDamage.interval`    | ne      | celé číslo, ticky, 1 nebo více   | `100`   | Ticky mezi zásahy. `100` je 5 sekund                                                                                                                           |
| `darkDamage.brightness`  | ne      | desetinné číslo, 0 až 1          | `0.05`  | Zasahuje při tomto světle nebo tmavším                                                                                                                         |
| `darkDamage.immunity`    | ne      | název lektvaru                   | žádný   | Hráč s tímto efektem nedostává poškození tmou. Stejné jako [expozice](05-creatures-and-hazards-2.md#expozice) `immunity`                                       |
| `darkDamage.immuneItems` | ne      | seznam názvů předmětů            | žádný   | Hráč, který nosí nebo drží kterýkoli z těchto předmětů (sloty brnění, obě ruce a sloty Baubles), nedostává poškození tmou. Název může být také `#ore` nebo `*` |
| `darkDamage.immuneTeams` | ne      | seznam názvů týmů na scoreboardu | žádný   | Členové těchto týmů nedostávají poškození tmou                                                                                                                 |

### Události na obloze

*dimenze*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

Hvězda může nést světlo pomocí `lightBlock`, jako v `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: asi dvakrát za sekundu, dokud spadlá hvězda této události v dimenzi leží nebo padá, se tento blok vloží do vzduchové buňky, kde hvězda je, a zase se odstraní, jakmile se hvězda pohne nebo ji někdo sebere. Udělejte z `lightBlock` neviditelný blok s úrovní `light` a bez kolize (`opaque` a `fullCube` false, `lightOpacity` 0, malé `bounds`). Hra si rozsvícené buňky pamatuje, jen dokud běží, takže po restartu zbylý světelný blok zůstane, dokud ho něco neodstraní; dejte bloku `randomTick` (klíč bloku), který ho změní na `minecraft:air` (například s `chance` `0.5`), aby zmizel sám. Meteor takový klíč nepotřebuje, protože jeho padající `block` může být blok s úrovní `light`.

`afterVisit` vymění šanci, jakmile byl kterýkoli hráč v uvedené dimenzi, kdykoli od začátku světa: dimenze je název nebo id jako v seznamech `dimensions` a její `chance` má stejné dvě podoby jako u události (číslo, nebo `day` a `night`); když chybí, zůstává šance události. Do té doby platí vlastní `chance` události.

Každou minutu má každý hráč šanci `chance`, že uvidí padat hvězdu: předmět druhu `item` se objeví 16 až 48 bloků daleko, `height` bloků nad ním, a dopadne na zem se stopou částic, kde si ho může vzít kdokoli. Hvězdy jsou obyčejné upuštěné předměty a stopa jsou obyčejné částice, takže je vidí i hráči bez módu. Losování probíhá pro každého hráče v dimenzi, a jen dokud dimenze (nebo její [prostředí](#prostředí)) událost uvádí. Padající hvězda je normální předmět, takže se uloží se světem jako každý jiný předmět; po restartu leží stále tam, kde dopadla, ale stopu už nemá.

Meteor je padající blok, který se řítí dolů a udeří: vybuchne, zanechá strukturu a může s sebou přivést tvory. Dopadne do `radius` bloků od hráče, pro kterého se losovalo. Pokud je to místo mimo načtenou zemi, meteor čeká a udeří poprvé, kdy se místo načte, takže meteory dopadají i tam, kde nikdo není; `locateAs` zpřístupní každý meteor pro `/locate <name>`, včetně čekajících. `keepOff` brání tomu, aby další meteor dopadl blízko nedávného. Během prvních `graceDays` dnů světa žádné meteory nepadají. Meteor ve vzduchu, když se server zastaví nebo když se jeho oblast vyloží, se uloží se světem a po opětovném načtení oblasti pokračuje v pádu se svou stopou; co udělá při nárazu, se určí už při losování. Meteory jsou obyčejné padající bloky, částice, výbuchy a chatový text, takže je vidí i hráči bez módu, pokud je `block` vanilla blok.

| Klíč                                | Povinné | Hodnota                                                                            | Výchozí           | Co dělá                                                                                                                           |
| ----------------------------------- | ------- | ---------------------------------------------------------------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | ano     | `star`, `meteor`                                                                   | žádný             | Druh události. Položky jiného typu se ignorují                                                                                    |
| `skyEvents[].item`                  | ano     | id předmětu                                                                        | žádný             | Padající předmět. Pouze pro hvězdy                                                                                                |
| `skyEvents[].chance`                | ne      | desetinné číslo, 0 až 1, nebo { "day": desetinné číslo, "night": desetinné číslo } | `0.3`             | Šance pro každého hráče pokaždé. `1` znamená vždy. Objektový tvar dává šanci za denního světla a zvlášť šanci v noci              |
| `skyEvents[].per`                   | ne      | `player_minute`                                                                    | `player_minute`   | Jak často se šance losuje: jednou za minutu pro každého hráče                                                                     |
| `skyEvents[].night`                 | ne      | logická hodnota                                                                    | `false`           | `true` nechá událost nastat jen v noci (denní šance 0)                                                                            |
| `skyEvents[].height`                | ne      | `[min, max]`, 1 až 256                                                             | `[32, 64]`        | Bloky nad hráčem, kde se objeví hvězda, nebo nad zemí, kde se objeví meteor                                                       |
| `skyEvents[].sound`                 | ne      | id zvuku                                                                           | žádný             | Zvuk přehrávaný poblíž hráče, když padá hvězda, nebo tam, kde meteor udeří                                                        |
| `skyEvents[].trail`                 | ne      | název částice                                                                      | žádný             | Částice zanechaná podél pádu, například `fireworksSpark`                                                                          |
| `skyEvents[].lightBlock`            | ne      | id bloku                                                                           | žádný             | Pouze pro hvězdy. Blok vložený kvůli světlu do vzduchové buňky, kde hvězda leží nebo padá, a odstraněný, když se pohne nebo zmizí |
| `skyEvents[].afterVisit.dimension`  | ne      | název nebo id dimenze                                                              | žádný             | Jakmile kterýkoli hráč tuto dimenzi navštívil, nahradí `afterVisit.chance` hodnotu `chance`. Povinné, když je dán `afterVisit`    |
| `skyEvents[].afterVisit.chance`     | ne      | desetinné číslo, 0 až 1, nebo { "day": desetinné číslo, "night": desetinné číslo } | hodnota události  | Šance po návštěvě. `night` nastavené u události na `true` dál nuluje denní hodnotu                                                |
| `skyEvents[].graceDays`             | ne      | celé číslo, 0 nebo více                                                            | `0`               | Pouze meteory. Dny na začátku světa, kdy žádný meteor nepadá                                                                      |
| `skyEvents[].radius`                | ne      | celé číslo, 0 až 100000                                                            | `128`             | Pouze meteory. Bloky od hráče, kam může meteor dopadnout                                                                          |
| `skyEvents[].block`                 | ne      | id bloku                                                                           | `minecraft:magma` | Pouze meteory. Blok, který padá                                                                                                   |
| `skyEvents[].keepOff.chunks`        | ne      | celé číslo                                                                         | `0`               | Pouze meteory. Žádný jiný meteor nedopadne v tomto počtu chunků od tohoto. `0` znamená vypnuto                                    |
| `skyEvents[].keepOff.ticks`         | ne      | celé číslo                                                                         | `0`               | Pouze meteory. Jak dlouho platí `keepOff.chunks`, v ticích                                                                        |
| `skyEvents[].structures`            | ne      | pole objektů                                                                       | žádný             | Pouze meteory. Struktury zanechané při nárazu, jedna vybraná podle váhy, vycentrovaná na místo nárazu                             |
| `skyEvents[].structures[].template` | ano     | id šablony struktury                                                               | žádný             | Struktura                                                                                                                         |
| `skyEvents[].structures[].weight`   | ne      | celé číslo, 1 nebo více                                                            | `1`               | Jak je pravděpodobné, že bude vybrána                                                                                             |
| `skyEvents[].explosion`             | ne      | desetinné číslo, 0 až 16                                                           | `0`               | Pouze meteory. Síla výbuchu při nárazu (TNT je 4). `0` znamená žádný                                                              |
| `skyEvents[].summons`               | ne      | pole objektů                                                                       | žádný             | Pouze meteory. Tvorové, kteří se při nárazu objeví                                                                                |
| `skyEvents[].summons[].entity`      | ano     | id entity                                                                          | žádný             | Tvor                                                                                                                              |
| `skyEvents[].summons[].min`         | ne      | celé číslo, 0 až 64                                                                | `1`               | Nejmenší počet, který se objeví                                                                                                   |
| `skyEvents[].summons[].max`         | ne      | celé číslo, 0 až 64                                                                | `min`             | Největší počet, který se objeví                                                                                                   |
| `skyEvents[].message`               | ne      | text                                                                               | žádný             | Pouze meteory. Řádek v chatu odeslaný každému hráči v dimenzi při nárazu                                                          |
| `skyEvents[].locateAs`              | ne      | název                                                                              | žádný             | Pouze meteory. Název, pod kterým `/locate` najde meteor                                                                           |

### Blok `time`

*dimenze*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` mění několik klíčů `sky` a `weather` na část každého dne: tady mlhu v noci, řidší mlhu a zamlžené rudé slunce kolem úsvitu a déšť jen v noci. `from` a `to` jsou denní doby na obvyklé stupnici 24000 ticků, kde 0 je východ slunce, 6000 poledne, 12000 západ slunce a 18000 půlnoc, a s `dayLength` se roztahují, takže 13000 je vždy hned po západu slunce. Okno, jehož `from` je větší než `to`, trvá přes půlnoc. Kde se okna překrývají, platí první v seznamu. S `fixedTime` se denní doba nikdy nehýbe, takže okno platí buď vždy, nebo nikdy.

Změny mlhy a slunce se při začátku a konci okna plynule prolínají během jedné či dvou sekund. Mimo všechna okna platí vlastní klíče dimenze.

| Klíč                              | Povinné | Hodnota                           | Výchozí       | Co dělá                                                                                                                  |
| --------------------------------- | ------- | --------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | ne      | celé číslo, ticky                 | `24000`       | Jak dlouho tady trvá jeden den a noc. Fáze měsíce se stále otočí jednou za 24000 ticků                                   |
| `windows[].from`                  | ano     | celé číslo, 0 až 24000            |               | Denní doba, kdy okno začíná                                                                                              |
| `windows[].to`                    | ano     | celé číslo, 0 až 24000            |               | Denní doba, kdy končí                                                                                                    |
| `windows[].sky.fogDensity`        | ne      | desetinné číslo, 0 až 1           | podle dimenze | [`fogDensity`](#blok-sky) během okna                                                                                     |
| `windows[].sky.fogColor`          | ne      | hexadecimální barva nebo `sample` | podle dimenze | [`fogColor`](#blok-sky) během okna                                                                                       |
| `windows[].sky.sun.color`         | ne      | hexadecimální barva               | podle dimenze | [`sun.color`](#vykreslovač-oblohy) během okna                                                                            |
| `windows[].sky.sun.auraColor`     | ne      | hexadecimální barva               | podle dimenze | [`sun.auraColor`](#vykreslovač-oblohy) během okna                                                                        |
| `windows[].weather.precipitation` | ne      | `false`                           | podle dimenze | `false`: déšť a bouře odezní a po dobu okna se nevrátí                                                                   |
| `windows[].weather.alwaysRain`    | ne      | boolean                           | podle dimenze | `true`: [`alwaysRain`](#blok-weather) je během okna `true`. `false`: [`alwaysRain`](#blok-weather) je během okna `false` |

Jakýkoli jiný klíč v okně se ignoruje s chybou v logu, stejně jako `precipitation: true` nebo `alwaysRain: true` v dimenzi, která má `precipitation` nastavené na `false`.

### Blok `weather`

*dimenze*

| Klíč                    | Povinné | Hodnota                      | Výchozí                  | Co dělá                                                                                                                                                                                                                       |
| ----------------------- | ------- | ---------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | ne      | boolean                      | `true`                   | `true`: počasí běží podle cyklu. `false`: tu nikdy neprší, nesněží ani nebouří                                                                                                                                                |
| `lightning`             | ne      | boolean                      | `true`                   | `true`: déšť a bouře přicházejí s blesky. `false`: přicházejí bez blesků                                                                                                                                                      |
| `snow`                  | ne      | boolean                      | `true`                   | `true`: sníh zůstává ležet. `false`: sníh nikdy nezůstane ležet                                                                                                                                                               |
| `freeze`                | ne      | boolean                      | `true`                   | `true`: voda zamrzá v chladných místech. `false`: voda nikdy nezamrzne                                                                                                                                                        |
| `alwaysRain`            | ne      | boolean                      | `false`                  | `true`: tu prší neustále bez jasných období, přednostně před jakýmkoli `cycle`. `false`: počasí řídí `cycle` obvyklým způsobem. Vynechá se při `precipitation` nastaveném na `false`                                          |
| `cycle.rainTicks`       | ne      | celé číslo nebo `[min, max]` | `[1000, 4600]`           | Jak dlouho trvá příval                                                                                                                                                                                                        |
| `cycle.clearTicks`      | ne      | celé číslo nebo `[min, max]` | `[1000, 3000]`           | Jak dlouho trvá sucho mezi přívaly                                                                                                                                                                                            |
| `cycle.maxStrength`     | ne      | desetinné číslo, nad 0 až 1  | `0.6`                    | Nejsilnější, jaký příval bude. Každý příval kolísá mezi čtvrtinou této hodnoty a celou hodnotou. Během bouřky déšť tuto hodnotu ignoruje a zesílí na plnou sílu                                                               |
| `cycle.thunderTicks`    | ne      | celé číslo nebo `[min, max]` | žádný                    | Jak dlouho trvá bouřka. Bez něj cyklus nikdy nebouří                                                                                                                                                                          |
| `cycle.calmTicks`       | ne      | celé číslo nebo `[min, max]` | `[12000, 180000]`        | Jak dlouho trvá klid mezi bouřkami                                                                                                                                                                                            |
| `cycle.thunderStrength` | ne      | desetinné číslo, nad 0 až 1  | `1`                      | Jak tmavá bouře bude. Blesky bijí jen nad `0.9`                                                                                                                                                                               |
| `rain.particle`         | ne      | název částice                | `droplet`                | Co cáká tam, kde déšť dopadne                                                                                                                                                                                                 |
| `rain.sound`            | ne      | název zvuku                  | `minecraft:weather.rain` | Zvuk deště                                                                                                                                                                                                                    |
| `rain.volume`           | ne      | desetinné číslo              | `0.2`                    | Jeho hlasitost, snížená na polovinu, když déšť padá nad tebou                                                                                                                                                                 |
| `rain.interval`         | ne      | celé číslo                   | `3`                      | Jak zřídka se zvuk přehrává; vyšší je řidší, `0` ho přehraje při každé příležitosti                                                                                                                                           |
| `rain.color`            | ne      | hexadecimální barva          | `#FFFFFF`                | Odstín padajícího deště                                                                                                                                                                                                       |
| `rain.snowColor`        | ne      | hexadecimální barva          | `#FFFFFF`                | Odstín padajícího sněhu                                                                                                                                                                                                       |
| `rain.colorMode`        | ne      | `multiply` nebo `solid`      | `multiply`               | Jak se `rain.color` spojí s texturou deště: `multiply` obarví šedomodré pruhy, takže jasné barvy vyjdou tmavé; `solid` vykreslí pruhy přesně v `rain.color` a zachová jejich tvar i průhlednost; noční světlo je i tak ztmaví |
| `rain.angle`            | ne      | desetinné číslo, 0 až 180    | `0`                      | Stupně od svislice dolů: `90` fouká do strany, `180` stoupá přímo nahoru. Kreslí se nakloněný nejvýše o 75 stupňů                                                                                                             |
| `rain.heading`          | ne      | desetinné číslo, stupně      | `0`                      | Kam fouká: `0` jih, `90` západ, `180` sever, `270` východ                                                                                                                                                                     |
| `rain.splashColor`      | ne      | hex barva                    | bez odstínu              | Odstín cákanců tam, kde déšť dopadá. Bez něj nemají odstín                                                                                                                                                                    |
| `rain.splashUpward`     | ne      | boolean                      | `false`                  | `true`: déšť, který stoupá (`angle` nad `90`), stále cáká na zem a přehrává svůj zvuk. `false`: stoupající déšť necáká ani nepřehrává zvuk                                                                                    |
| `wind.gust`             | ne      | desetinné číslo, 0 až 90     | `15`                     | Stupně, které závan v maximu přidá k `angle`, nikdy za vodorovnou                                                                                                                                                             |
| `wind.every`            | ne      | celé číslo nebo `[min, max]` | `[200, 600]`             | Ticky od jednoho závanu k dalšímu                                                                                                                                                                                             |
| `wind.swing`            | ne      | desetinné číslo, 0 až 180    | `30`                     | Stupně, o které závan vychýlí `heading` na jednu či druhou stranu                                                                                                                                                             |

Blok `wind` dělá déšť poryvovým. Čas od času ho závan nakloní až o `gust` stupňů dál a vychýlí jeho směr až o `swing` stupňů na jednu stranu, přičemž se zesílí a utichne během čtyř sekund; závany přicházejí každých `every` ticků. Déšť i sníh se naklánějí s ním a okolní částice dimenze se unášejí tak, jak se déšť naklání, s poryvy i bez nich. Blok `wind` bez bloku `rain` dá dešti jeho výchozí hodnoty.

Ostatní dimenze sdílejí déšť Overworldu. `cycle` dává této dimenzi vlastní počasí: přívaly přicházejí a odcházejí podle výše uvedených časování, ať Overworld dělá cokoli. S `thunderTicks` také bouří, na vlastních časováních; bouře, která potká příval, přivede příval na plnou sílu, ztmaví oblohu a při zapnutém `lightning` přinese blesky. `weatherCeiling` v [šabloně světa](#šablony-světa) stále omezuje, jak vysoko déšť sahá. [Časové okno](#blok-time) s `precipitation: false` nechává déšť na zbytek dne: příval, který právě padá, během několika sekund utichne a počasí čeká, dokud okno neskončí; okno s `alwaysRain` způsobí, že ve své části dne leje.

Blok `rain` mění, jak déšť a sníh tady vypadají a znějí, s `cycle` i bez něj; bez něj vypadají a znějí jako ve vanille. Funguje stejně na planetě nebo měsíci Galacticraftu.

### Blok `ambience`

*dimenze*

| Klíč             | Povinné | Hodnota                      | Výchozí          | Co dělá                                                                                                                                                                                    |
| ---------------- | ------- | ---------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `music`          | ne      | název zvuku                  | žádný            | Hudba přehrávaná zde místo obvyklých skladeb, i v kreativním režimu. Příchod starou skladbu utne                                                                                           |
| `musicDelay`     | ne      | celé číslo nebo `[min, max]` | `[12000, 24000]` | Ticky ticha mezi dvěma skladbami                                                                                                                                                           |
| `loopSound`      | ne      | název zvuku                  | žádný            | Zvuk, který se opakuje, dokud tu jsi, při příchodu se zesiluje a při odchodu slábne                                                                                                        |
| `ambientSound`   | ne      | název zvuku                  | žádný            | Zvuk přehrávaný čas od času, tak jak si moderní biomy přidávají vlastní. Server ho posílá jen tomu jednomu hráči                                                                           |
| `soundChance`    | ne      | 0.0 až 1.0                   | `0.0111`         | Šance v každém ticku, že se `ambientSound` přehraje                                                                                                                                        |
| `particle`       | ne      | název částice                | žádný            | Částice unášená vzduchem kolem tebe, jeden z názvů částic hry, například `depthsuspend`, `townaura`, `reddust` nebo `mobSpellAmbient`                                                      |
| `particleChance` | ne      | 0.0 až 1.0                   | `0.00625`        | Její hustota, počítaná tak, jak ji počítají moderní biomy: v každém ticku se zkusí asi 667 míst do 16 bloků a dalších 667 do 32 a každé, které není plný blok, ukáže částici s touto šancí |
| `particleColor`  | ne      | hexadecimální barva          | žádný            | Odstín částice, která ho přijímá: `reddust`, `mobSpell` a `mobSpellAmbient`                                                                                                                |

Blok `ambience` dává dimenzi vlastní hudbu, zvuky a unášené částice, tak jak je má moderní biom. Nastavení videa Částice je ztenčuje stejně jako ty vanilla a jeskynní zvuky hry se přehrávají dál.

### Prostředí

*dimenze*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` dává dimenzi další podoby, na které lze přepnout přímo během hry. Každé prostředí je sada klíčů `sky` a `ambience` položená přes klíče dimenze: klíč, který vynechá, si ponechá hodnotu dimenze, objekt jako `sun` nebo `aurora` se sloučí s objektem dimenze a seznam jako `cloudLayers` nebo `bodies` nahradí její seznam. Nastavení `sun`, `moon`, `bodies` nebo `stars` zapojí [vykreslovač oblohy](#vykreslovač-oblohy) a `renderSky`, `renderClouds` a `renderWeather` vypínají a znovu zapínají vanilla vykreslování. Prostředí může také nastavit [časová okna](#blok-time) v `windows`, která mají přednost před okny dimenze tam, kde se překrývají. Nemůže tam měnit `dayLength`: `time.dayLength` v prostředí se ignoruje s chybou v logu a pro to slouží níže `rules.dayLength`.

`/rdplserver environment <dimension> <name>` přepne dimenzi na prostředí a `default` jí vrátí vlastní podobu; `/rdplserver environment` vypíše každou dimenzi s prostředími a to, které právě používá. Příkaz potřebuje úroveň oprávnění 2, takže ho může spustit funkce: `runs` [pravidla karty](08-game-modes.md#karty), tah nebo kolo bodování, nájezd nebo příkazový blok tak mohou měnit oblohu v určitou denní dobu, v určitý den, po nějaké době hraní nebo při jakémkoli jiném spouštěči. Dimenze je číslo z jejího `id`. Používané prostředí se ukládá se světem, takže ho restart zachová, a server ho posílá každému hráči při připojení a všem, když se změní. [Časová okna](#blok-time) dál platí nad ním.

Prostředí s `layered` nastaveným na `true` nenahrazuje právě použité prostředí celé dimenze, třeba roční období: zapne se vedle něj, jako prostředí s `biomes`, a pokrývá celou dimenzi nebo své `biomes`. Klíče, které vynechá, se berou z prostředí pod ním, takže krvavý měsíc, který dává jen `skyColor`, si nechá odstín období a ten, který dává jen `crops`, si nechá `saplings` období. `fade` je počet ticků, během nichž hustota mlhy, barva mlhy a barva slunce při zapnutí prostředí plynule naběhnou a při vypnutí plynule odezní; výchozí `0` je změní naráz.

Prostředí s `biomes` platí jen v těchto biomech. `/rdplserver environment <dimension> <name>` ho zapne vedle toho, co používá celá dimenze, a `/rdplserver environment <dimension> <name> off` ho zase vypne; `off` na prostředí celé dimenze jí vrátí vlastní podobu. Zapnutých jich může být víc najednou, a kde se jejich biomy překrývají, vyhrává to zapnuté naposledy. Hráč, který stojí v jednom z jeho biomů, ho vidí, a všude jinde dimenze vypadá jako předtím. Každé používané prostředí se stejně vypisuje, ukládá a posílá.

Prostředí může uvést také `structures`, vedle `biomes` nebo místo nich, se stejnými položkami jako `structures` [pravidla karty](08-game-modes.md#karty): `Village`, `Temple` a další herní struktury, vlastní název struktury balíčku, nebo `plot:<id>` pro plochu vesnice balíčku. Pak pokrývá jen místa uvnitř některé z těchto struktur a při uvedení obojího `biomes` i `structures` jen místa, která splňují obě. Odpověď pro blok se spočítá jednou a drží se, dokud se nezmění vesnice světa nebo se server nerestartuje. Jen serverové klíče (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` a `raids`) se řídí `structures`; `sky` a `ambience` takového prostředí se podle místa nezobrazují, protože klient struktury nezná.

Prostředí může nést i blok `spawning`, který po dobu zapnutí mění přirozené spawnování v dimenzi. Jeho klíče pro četnosti a limity mají názvy a významy jako v části [Spawnování](09-control-2.md#spawnování) a nahrazují hodnoty světa i biomů. `weights` násobí, jak často se vybírá pojmenovaný mob: `10` ho dělá desetkrát pravděpodobnějším a `0` mu zabrání, aby se spawnoval sám. S `biomes` platí blok jen tam, a kde se prostředí překrývají, rozhoduje to, které bylo zapnuto naposledy, stejně jako u oblohy. Limit počítá druh moba v celé dimenzi, jako ve vanille, ale nové spawny brzdí jen tam, kde blok platí. Klíč, který blok vynechá, si ponechá obvyklou hodnotu. Vypnutí prostředí to všechno hned ukončí: už zrozeni mobové zůstanou. Četnosti platí všude, kde platí četnosti spawnování světa, včetně mobů ze spawnerů; limity a váhy se týkají jen přirozeného spawnování a vejce i příkazy nejsou nikdy ovlivněny.

Prostředí může nést i blok `growth`, který po dobu zapnutí zrychluje nebo zpomaluje růst v dimenzi. `crops` se týká plodin, stonků, kakaa, podzemních bradavic, cukrové třtiny, kaktusů, chórusových květů a každé modované rostliny, která roste přes událost plodin z Forge; `saplings` se týká sazenic rostoucích ve stromy; `animals` určuje, jak rychle mláďata dospívají; `breeding` určuje, za jak dlouho jsou zvířata, která se páří, znovu připravená k páření, a při `0` už nakrmená zvířata nemají mláďata. Každá hodnota je násobek od `0` do `100`: `1` je obvyklá rychlost, `0.5` polovina, `2` dvojnásobek a `0` růst zastaví. Nad 1 dostane rostlina při každém výběru k růstu další šance, takže světlo, půda a voda stále hrají roli. Kostní moučka, krmení a příkazy nejsou nikdy ovlivněny. S `biomes` platí blok jen tam, a kde se prostředí překrývají, rozhoduje to, které bylo zapnuto naposledy, stejně jako u oblohy. Klíč, který blok vynechá, si ponechá obvyklou rychlost. Vypnutí prostředí vrátí obvyklou rychlost hned; co už vyrostlo, zůstane.

Uvnitř `growth` mění `byBlock` rychlost pro jeden blok plodiny nebo sazenice, nebo pro celou skupinu, místo hodnoty `crops` či `saplings`: klíčem je id bloku, například `minecraft:wheat`, nebo `#název` z ore dictionary, například `#treeSapling`, a hodnotou číslo od `0` do `100`. Id bloku má přednost před `#názvem` a když se shoduje více `#názvů`, vyhrává ten, který je napsán první. `#název` se vyhledá až při prvním použití a platí pro bloky předmětů v dané položce ore dictionary; název semene, například `#cropWheat`, zasáhne plodinu, kterou semeno zasadí. `tooltip` ukazuje rychlost na semeni, sazenici nebo předmětu plodiny: `here` pro prostředí, ve kterém držitel stojí, `year` přidá řádek pro každé roční období dimenze a `off`, výchozí hodnota, nic neukáže. `waiver` zvedne rychlost rostlinám, nad nimiž leží vyjmenovaný blok, například sklo nad zimní plodinou: dokud některý blok z `blocks` leží nejvýše `within` bloků přímo nad rostlinou, roste rostlina pro uvedené `kinds` rychlostí `scale` místo rychlosti prostředí. Je-li `clear` zapnuté, žádný blok mezi rostlinou a vyjmenovaným blokem nesmí být plně neprůhledný, takže střecha z kamenných půlbloků uprostřed výjimku ukončí. Zvířata a rozmnožování `byBlock` ani `waiver` nikdy nepoužívají.

`water` dělá z rostlin, které kryje, rostliny, jež potřebují poblíž některou vyjmenovanou tekutinu. Bez `blocks` kryje každou plodinu a stonkový blok, včetně plodin z balíčků, a každou sazenici, včetně sazenic z balíčků; kaktus, cukrová třtina, netherská bradavice, chorus, kakao a rostliny jiných modů jsou kryty, jen když je `blocks` jmenuje, a `except` je zase vyjme. Rostlina se počítá jako zavlažená, když blok jedné z `fluids` leží do `within` bloků do stran a do `height` vrstev nad nebo pod ní. Hledá se podle názvu tekutiny ve Forge, takže `mymod:molten` hledá tekutinu `molten`; tekoucí voda se počítá jako její zdroj a `flowing: false` počítá jen zdrojové bloky. `shape` je `box`, nebo `diamond`. Dokud se voda nenajde, rychlost rostliny z prostředí, `byBlock` nebo `waiver` se násobí `scale`: výchozí `0` ji zastaví a `0.25` ji nechá růst na čtvrtinu. `farmland` počítá zavlažené pole pod rostlinou jako vodu a `rain` počítá déšť padající na rostlinu; je-li `waiver` nastaveno na `true`, rostlina, na kterou platí `waiver` prostředí, vodu nepotřebuje. Je-li `bonemeal` nastaveno na `true`, kostní moučka na pokryté rostlině bez vody se odmítne a nespotřebuje se. Je-li `breaks` nastaveno na `true`, pokrytá rostlina bez vody při svém dalším pokusu o růst odpadne i se svou kořistí, místo aby jen nerostla. Rostliny v nenačtených oblastech se nikdy nezkoumají ani nerozbijí. RDPL nikdy nedělá vanilkové plodiny vodotěsnými, takže rostlina stojící ve vodě není klíč. Sazenice Dynamic Trees rostou vlastním kódem, takže je `water` nikdy nemění a `breaks` je nerozbije; ta, kterou uvede `blocks`, je ovlivněna jen `bonemeal`. Je-li `tooltip` nastaveno na `true`, semeno nebo sazenice ukáže, zda je voda nalezena tam, kde stojí držitel.

Uvnitř `growth` nechá `sneak` přikrčení hráče růst rostlinám kolem něj. Pokaždé, když hráč začne na zemi přikrčovat, má každá rostlina do `radius` bloků do stran a `height` bloků nahoru nebo dolů šanci `chance` vyrůst, nejvýš však tolik rostlin jako `most`, nejbližší první. Při `mode` `bonemeal` roste rostlina, jako by dostala kostní moučku, bez ohledu na světlo; při `tick` dostane `ticks` náhodných ticků (výchozí jeden), které stále sledují světlo a další pravidla růstu, a proto ji obvykle posunou méně. Při `mode` `auto` roste rostlina, která přijme kostní moučku, tímto způsobem, a každá jiná rostlina, která dostává náhodné ticky (třtina, kaktus, zralé stonky), dostane `ticks` náhodných ticků, nejvýš 16, což je i počet náhodných ticků, který dává režim `tick`. Bez `blocks` jsou rostlinami plodiny, stonky, kakao, netherová bradavice a sazenice (včetně sazenic Dynamic Trees); `blocks` to nahradí seznamem id bloků nebo `#název` (název z ore dictionary, například `#treeSapling`), a `except` vypisuje bloky, které nikdy nerostou, i když by je `blocks` nebo výchozí seznam vzaly. Rostlina, jejíž rychlost růstu v tomto prostředí je `0`, ať už přes `crops`, `saplings`, `byBlock` nebo `waiver`, z přikrčení neroste; ostatní rychlosti to nemění. `hunger` určuje, kolik bodů jídla stojí každé přikrčení, které něco vypěstovalo; odečítá se přímo z hladiny jídla a přikrčení se ignoruje, dokud je hladina jídla pod touto hodnotou; kreativní hráči neplatí nic. `cooldown` je nejmenší počet ticků mezi dvěma přikrčeními jednoho hráče, která se počítají, takže držení klávesy nebo rychlé klepání nevypěstuje nic navíc. `particles` ukazuje jiskření kostní moučky na každé rostlině, která vyrostla, `sound` přidá zvuk trávy (1.12.2 nemá zvuk kostní moučky) a `gameModes` omezuje, které herní režimy se počítají; diváci se nikdy nepočítají. `items` nechá přikrčení počítat, jen když hráč drží odpovídající předmět v jedné z rukou, `equipment` jen když každý uvedený slot drží shodu, a `enchantment` navíc vyžaduje, aby každý z těchto předmětů měl dané kouzlo; `damage` odebere z každého z těchto předmětů tolik odolnosti za každou vypěstovanou rostlinu, a předměty kreativního hráče nic neztrácejí. `grass` nechá hráče, který drží ve vedlejší ruce blok trávy, přeměnit hlínu v dosahu na trávu s šancí `chance`. `toggle` nechá každého hráče zapnout a vypnout účinek pro sebe příkazy `/rdplserver sneak off` a `/rdplserver sneak on` (samotné slovo nic nepřepne); volba se pamatuje a příkaz jen hlásí, že je vypnuto, tam kde `toggle` není `true`. `radius` může dosáhnout 16 a větší oblast stojí víc, takže `most` stále omezuje počet rostlin vypěstovaných při jednom přikrčení. Funguje jen na serveru nebo integrovaném serveru a falešný hráč (stroj jednající jako hráč) se nikdy nepočítá.

Prostředí může nést také blok `mobs`, který po dobu, kdy je zapnuté, mění moby v dimenzi, například pro událost jako krvavý měsíc. `entities` jmenuje moby, které mění, podle id, nebo podle druhu pomocí `#monster`, `#creature`, `#ambient`, `#water_creature` nebo `#skeleton`, a když chybí, pokrývá všechna monstra. `except` jmenuje moby, které blok nechává být, ve stejném tvaru, a změnu dostane jen mob, který pokrývá `entities`. `fireImmune` nastavené na `true` zabrání tomu, aby moby hořely od slunce, ohně nebo lávy, dokud je prostředí zapnuté. `mobs` může být také seznam takových objektů, každý se svým `entities`; mob dostane první objekt v seznamu, který ho pokrývá. `health`, `damage` a `speed` násobí maximální zdraví moba, jeho poškození v boji zblízka a rychlost chůze; aktuální zdraví moba se mění spolu s maximem. `equipment` dá každému mobovi předmět do slotu, který má prázdný, s šancí, že ho po smrti upustí. O tom, které prostředí mob dostane, se rozhoduje podle místa, kde stojí, když se zrodí nebo načte, a znovu pro každého načteného moba při každém přepnutí prostředí, s `biomes` a překryvy jako u oblohy. Mob si změnu drží, dokud je toto prostředí zapnuté, i přes restart. Když se prostředí vypne, jeho zdraví, poškození a rychlost se vrátí zpět a výbava, kterou prostředí dalo, zmizí, pokud ji mob ještě drží. `effects` dá každému mobovi účinky lektvarů po dobu, kdy je prostředí zapnuté, každý jako id `potion` a `amplifier` (0 je úroveň I), bez částic; mob, který už ten lektvar má, si ponechá svůj, a nemrtví moby nedostávají regeneraci ani jed. Po vypnutí prostředí účinky zmizí. `effectPool` funguje jako `effects`, ale každý mob dostane nejvýše jeden účinek, náhodně vybraný z tohoto seznamu, a jeho `chance` rozhodne, jestli ho mob dostane vůbec. Při `vanish` nastaveném na `true` moby po vypnutí prostředí, nebo když se některý načte poté, co prostředí skončilo, zmizí bez dropů, jako by je odstranil despawn: mob, který se nikdy nedespawnuje, například pojmenovaný jmenovkou nebo ten, který sebral předmět, zůstane a vrátí se do normálu. `targets` jmenuje id entit, na které moby loví, dokud je prostředí zapnuté, včetně `minecraft:player`, takže vlk s `"targets": ["minecraft:player"]` začne lovit hráče s červenýma očima. Lov provádí jen chodící mob s vlastním útokem, jako vlk, pavouk nebo zombie, a ochočený lov nikdy neprovádí. Když se prostředí vypne, mob lov vzdá a vlk se uklidní. Šípy, ohnivé koule a výbuchy si své poškození ponechají a hráči se nikdy nemění.

Prostředí může nést také blok `loot`, který zaměňuje jednu tabulku kořisti za jinou, dokud je prostředí zapnuté: kořist z mobů, rybaření, odměny za úspěchy a bedny a vozíky s bednou, které svět vytváří. Bedna se naplní při prvním otevření, takže o jejím obsahu rozhoduje prostředí zapnuté právě v tu chvíli. Tabulka přiřazená k `minecraft:empty` nic nevypustí. Blok `trades` uvádí obchody ve tvaru popsaném v [Obchody](04-crafting-loot-and-trade.md#obchody); vesničan, jehož povolání uvádí, nabízí tyto obchody až do svého stupně místo vlastních, dokud je prostředí zapnuté, a po jeho vypnutí dostane své zpět. Každý vesničan si pamatuje obojí: uskutečněné obchody, vyprodané nabídky i obnovení zásob pokračují tam, kde skončily, když se prostředí vrátí, i po restartu. U každého uvedeného povolání je třeba zadat obchody stupně 1, jinak nový vesničan tohoto povolání nemá co nabídnout. Potulní obchodníci se nikdy nemění. S `biomes` a překryvy jako u oblohy.

Prostředí může nést také blok `rules`, který mění, jak svět běží, dokud je zapnutý. `dayLength` natáhne den, jak to dělá [`time.dayLength`](#blok-time), `weather` drží počasí na `clear`, `rain` nebo `thunder` a `weatherSpeed` způsobí, že počasí dimenze přichází a odchází rychleji nebo pomaleji, přičemž `0` ho nechá, jak je. `thunderSpeed` dělá totéž jen pro klid mezi bouřkami, takže `2` přivede bouře zhruba dvakrát tak často a `0` nenechá žádnou začít, zatímco právě běžící bouře dobíhá. Dejte jej do prostředí každého ročního období, aby každé roční období mělo vlastní hřmění: prostředí ročního období, které pokrývá celou dimenzi, ho nastaví pro toto období, zatímco to, které je omezeno `biomes`, ho nastavit nemůže; bez `weather.cycle` zrychluje počasí v Overworldu, které sdílejí ostatní dimenze. `difficulty` zde nahradí obtížnost světa, a to před `worldDifficulty`, a `localDifficulty` nastaví místní obtížnost od `0` do `6.75`, podle které se rozhoduje, jak často se moby objevují s brněním nebo sbírají předměty. Při `sleep` nastaveném na `false` nikdo nemůže spát a kdo spí, se probudí; `wakeAt` nastaví denní dobu, kdy končí noční spánek, což posouvá hodiny jen v Overworldu, jako to dělá vanilla přeskočení noci. `daylight` škáluje, jak jasné server bere slunce, od `0` do `1`: při `0` server bere den jako noc, takže nemrtví přestanou hořet, moby se objevují na povrchu, postele jdou použít a denní senzory klesnou na svůj noční výstup. Nastavte `sleep` na `false` ve stejném `rules`, aby postele zůstaly zavřené. Obloha, kterou hráči vidí, se nemění; ztmavte ji klíči `sky` prostředí. `sleep`, `localDifficulty` a `snow` se řídí `biomes` a překryvy jako obloha; ostatní klíče pokrývají celou dimenzi, takže prostředí s `biomes`, které nějaký z nich uvede, se zapíše do logu a klíč se ignoruje. `weather` s `rain` nebo `thunder` v dimenzi, jejíž `precipitation` je `false`, se také zapíše do logu a ignoruje. Vypnutí prostředí obnoví vše najednou; počasí odezní během několika sekund.

Uvnitř `rules` určuje `snow`, kde sníh zůstává ležet a kde voda zamrzá, dokud je prostředí zapnuté. `place` a `freeze` nabývají každý jedné ze čtyř hodnot. `default` ponechá `weather.snow`, resp. `weather.freeze` dimenze a vanilkový test studeného biomu. `biome` ponechá test studeného biomu, ale ignoruje `false` v bloku `weather` dimenze. `any` nechá sníh nebo led přijmout každý biom, bez ohledu na to, jak teplý je, a také ignoruje tento `false`. `never` to zastaví. `chill` sníží teplotu každého biomu o tuto hodnotu pro sníh a led, až poté, co výška teplotu snížila, jako ve vanille, takže modovaný biom sněží v zimě, aniž by byl uveden. Vanilla sněží pod 0,15: pláně mají 0,8, les 0,7, tajga 0,25, takže `chill` 0,7 sněží na pláních, zatímco 0,5 tam sněží jen ve vysoké nadmořské výšce. Sněhové vločky pak padají místo deště. Velký `chill` sněží i na pouštích a jiných suchých biomech. Sníh stále zůstává ležet jen za deště a voda zamrzá i za jasného počasí, jako ve vanille; stále je potřeba otevřená obloha, světlo bloků pod 10 a podklad, na který může sníh dosednout. S `whenDry` sníh zůstává ležet i bez deště, kolem každého hráče, v oblasti, kde hra provádí tiky bloků, zhruba rychlostí, jakou by ho přidával déšť. `melt: always` roztaví bloky z `meltBlocks` na vrcholu každého sloupce v téže oblasti, ať je světlo nebo biom jakékoli. Vrstva sněhu ztrácí vždy jednu vrstvu najednou, led se mění na vodu, nebo zmizí, je-li v dimenzi `waterVaporizes` na `true`. Každý jiný blok v seznamu, například `minecraft:snow`, se odstraní. Při `meltArea: loaded` tání pokrývá každý načtený chunk dimenze, s hráčem poblíž nebo bez něj, namísto oblasti kolem hráčů; sloupec vedle nenačteného chunku nikdy neroztaje. `meltChance` udává, jak rychle sloupec taje: při `1` zhruba tak často, jak by mu déšť přidal vrstvu, a při `16` šestnáctkrát tolik; výchozí hodnota je šestnáctkrát pomalejší. S `melt: always` `whenDry` nedělá nic. Nic se neukládá: když se prostředí vypne, tání se zastaví tam, kde je, a co už roztálo nebo se usadilo, zůstane.

Prostředí může nést také seznam `skyEvents`, který nahradí [události na obloze](#události-na-obloze) dimenze, dokud je prostředí zapnuté; prázdný seznam je vypne.

Prostředí může nést také blok `raids`, který mění [nájezdy](08-game-modes.md#nájezdy) v dimenzi, dokud je zapnuté. S `every` si každý hráč drží počet ticků, které stráví tam, kde je prostředí zapnuté. Jakmile počet dosáhne `every`, začne u něj jeden z nájezdů uvedených v `start`, jako by nesl jeho `omen`: ve vesnici, ve které stojí, nebo kolem něj, má-li nájezd `anywhere`. Nemůže-li nájezd začít, počet zůstane plný a hodiny to zkusí znovu každou sekundu. Každý nájezd, který začne, vrátí počet na 0 všem hráčům v dosahu jeho `reach`, takže `every` je nejkratší doba mezi nájezdy. `waves` a `points` násobí počet vln a body každého nájezdu, který začne v prostředí, včetně nájezdů spuštěných pomocí `omen` a příkazem `/rdplserver raid`. Obě hodnoty se zaokrouhlují a nájezd má vždy aspoň jednu vlnu; za koncem vlastního seznamu nájezdu přichází znovu jeho poslední vlna. Nájezd si nechá vlny a body, se kterými začal, i když se prostředí vypne, a ukládají se s ním. S `biomes` se hodiny posuzují tam, kde hráč stojí, a vlny s body ve středu nájezdu. Kde se prostředí překrývají, rozhoduje to, které bylo zapnuto naposledy. Kde žádné prostředí `every` nedává, počet se zastaví; ukládá se s hráčem, jeden počet na dimenzi.

| Klíč                                                   | Povinné    | Hodnota                                    | Výchozí                                     | Co dělá                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------------------ | ---------- | ------------------------------------------ | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | ne         | objekt                                     | žádný                                       | Jedno prostředí. Jeho název je jedno slovo, jakékoli kromě `default`                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.biomes`                           | ne         | seznam názvů biomů                         | každý biom                                  | Názvy biomů jako `minecraft:desert`, nebo `#TYPE` pro typ biomu Forge jako `#SNOWY`. Prostředí pak platí jen v těchto biomech                                                                                                                                                                                                                                                                  |
| `environments.<name>.layered`                          | ne         | true nebo false                            | `false`                                     | `true`: zapnuté prostředí nezabere místo období ani jiného použitého prostředí celé dimenze, ale leží nad ním. Klíč, který vynechá, ať z `sky` nebo `ambience`, z `growth` nebo `spawning`, nebo celý blok `mobs`, `loot`, `trades` či `raids`, si nechá hodnotu spodního prostředí. Pokrývá celou dimenzi nebo své `biomes`. `rules` takového prostředí se řídí pravidly prostředí s `biomes` |
| `environments.<name>.fade`                             | ne         | celé číslo ticků, 0 až 1200                | `0`                                         | Ticky, za které obloha při zapnutí prostředí naběhne a při vypnutí odezní (vrstvené prostředí nebo prostředí s biomy přechází, když hráč vidí jeho začátek nebo konec). Přechází hustota mlhy, barva mlhy a barva slunce; každý jiný klíč oblohy se změní naráz. `0` změní vše naráz                                                                                                           |
| `environments.<name>.sky`                              | ne         | objekt                                     | žádný                                       | Klíče [bloku `sky`](#blok-sky) kromě těch, které svět nastaví jednou při načtení: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` a `ambientLight`                                                                                                                                  |
| `environments.<name>.ambience`                         | ne         | objekt                                     | žádný                                       | Klíče [bloku `ambience`](#blok-ambience)                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | ne         | seznam objektů                             | žádný                                       | [Časová okna](#blok-time) přidaná před okna dimenze. Žádný jiný klíč `time` tu nejde zadat                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.spawning`                         | ne         | objekt                                     | žádný                                       | Klíče četnosti a limitů z části [Spawnování a mizení](05-creatures-and-hazards-1.md#spawnování-a-mizení) plus `weights` a `minDistance`                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.weights`                 | ne         | objekt ID entity na násobek                | žádný                                       | Násobí váhu daného moba v každém seznamu spawnů, v němž je; `0` mu zabrání spawnovat se přirozeně                                                                                                                                                                                                                                                                                              |
| `environments.<name>.spawning.minDistance`             | ne         | číslo, 0 až 128                            | vanilla 24                                  | Nejmenší vzdálenost v blocích, na kterou se může mob zrozený světem objevit od hráče                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth`                           | ne         | objekt                                     | žádný                                       | Rychlosti pro `crops`, `saplings`, `mushrooms`, `grass`, `animals` a `breeding`                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.crops`                     | ne         | číslo od 0 do 100                          | `1`                                         | Rychlost růstu plodin; `0` ho zastaví                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.saplings`                  | ne         | číslo od 0 do 100                          | `1`                                         | Rychlost růstu sazenic; `0` ho zastaví                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.mushrooms`                 | ne         | číslo, 0 až 100                            | `1`                                         | Jak rychle se šíří malé houby; `0` to zastaví                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.grass`                     | ne         | číslo, 0 až 100                            | `1`                                         | Jak rychle se bloky trávy šíří na hlínu; `0` to zastaví. Tráva ve tmě se stále mění na hlínu. Vysoká tráva nemá vlastní růst, šíří se jen kostní moučkou, takže ji pokrývá `grass`                                                                                                                                                                                                             |
| `environments.<name>.growth.animals`                   | ne         | číslo od 0 do 100                          | `1`                                         | Jak rychle mláďata dospívají; `0` je nechá mláďaty                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.breeding`                  | ne         | číslo od 0 do 100                          | `1`                                         | Jak rychle uplyne čekání po páření; `0` páření zastaví                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.byBlock`                   | ne         | objekt: id bloku nebo `#název` a číslo     | žádný                                       | Rychlost pro jeden blok plodiny nebo sazenice, nebo pro skupinu, místo `crops` či `saplings`. Id bloku má přednost před `#názvem`; mezi dvěma `#názvy` vyhrává první napsaný; `#název` je název z ore dictionary                                                                                                                                                                               |
| `environments.<name>.growth.tooltip`                   | ne         | `"off"`, `"here"`, `"year"`                | `"off"`                                     | Ukáže rychlost na semenech, sazenicích a předmětech plodin: `here` pro prostředí, ve kterém držitel stojí, `year` navíc řádek pro každé roční období                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver`                    | ne         | objekt                                     | žádný                                       | Nahradí rychlost růstu rostliny, dokud nad ní leží vyjmenovaný blok                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.blocks`             | s `waiver` | seznam id bloků nebo `#názvů`              | žádný                                       | Bloky, které se počítají                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.within`             | ne         | celé číslo od 1 do 64                      | `8`                                         | Kolik bloků nad rostlinou se prohledá                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.scale`              | ne         | číslo od 0 do 100                          | `1`                                         | Rychlost použitá místo běžné, dokud výjimka platí                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.kinds`              | ne         | seznam `crops`, `saplings`                 | obě                                         | Které druhy výjimka pokrývá                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver.clear`              | ne         | `true` nebo `false`                        | `false`                                     | `true` vyžaduje, aby žádný blok mezi rostlinou a vyjmenovaným blokem nebyl plně neprůhledný; `false` blok započítá, ať leží mezi nimi cokoli                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak`                     | ne         | objekt                                     | žádný                                       | Přikrčení vypěstuje okolní rostliny; všechny níže uvedené klíče jsou volitelné                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.chance`              | ne         | číslo nad 0, nejvýše 1                     | `0.25`                                      | Šance, že rostlina při jednom přikrčení vyroste                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.radius`              | ne         | celé číslo od 1 do 16                      | `3`                                         | Bloků na každou stranu od hráče                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.height`              | ne         | celé číslo od 0 do 2                       | `1`                                         | Bloků nad a pod nohama hráče                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | ne         | seznam id bloků nebo `#název`              | plodiny a sazenice                          | Rostliny, které rostou (`#název` je název z ore dictionary)                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.except`              | ne         | seznam id bloků nebo `#název`              | žádný                                       | Bloky, které nikdy nerostou                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.mode`                | ne         | `"bonemeal"`, `"tick"`, `"auto"`           | `"bonemeal"`                                | Růst kostní moučkou, náhodné ticky, nebo kostní moučka tam, kde funguje, jinde náhodné ticky                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.ticks`               | ne         | celé číslo od 1 do 16                      | `1`                                         | Náhodné ticky na rostlinu v režimu `tick` a `auto`                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.hunger`              | ne         | číslo od 0 do 20                           | `0`                                         | Body jídla, které stojí přikrčení, jež něco vypěstovalo; pod touto hodnotou se přikrčení ignoruje                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.cooldown`            | ne         | celé číslo od 4 do 600                     | `10`                                        | Ticky mezi dvěma přikrčeními, která se počítají                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.most`                | ne         | celé číslo od 1 do 256                     | `64`                                        | Nejvíc rostlin vypěstovaných při jednom přikrčení                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.particles`           | ne         | `true` nebo `false`                        | `true`                                      | `true`: jiskření kostní moučky na vypěstovaných rostlinách. `false`: bez jiskření                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.sound`               | ne         | `true` nebo `false`                        | `false`                                     | `true`: zvuk trávy na vypěstovaných rostlinách (1.12.2 nemá zvuk kostní moučky). `false`: žádný zvuk                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.gameModes`           | ne         | seznam `survival`, `creative`, `adventure` | všechny tři                                 | Herní režimy, jejichž přikrčení se počítá                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.items`               | ne         | seznam id předmětů nebo `#název`           | žádný                                       | Přikrčení se počítá, jen když hráč drží shodný předmět v jedné z rukou (`#název` je název z ore dictionary)                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.equipment`           | ne         | objekt slot → id předmětu nebo `#název`    | žádný                                       | Musí držet shodu každý uvedený slot (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`)                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.enchantment`         | ne         | id kouzla                                  | žádný                                       | Každý shodný předmět ho musí mít                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.damage`              | ne         | celé číslo od 0 do 64                      | `0`                                         | Odolnost odebraná z každého shodného předmětu za každou vypěstovanou rostlinu                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.grass`               | ne         | `true` nebo `false`                        | `false`                                     | `true`: s blokem trávy ve vedlejší ruce se hlína v dosahu změní na trávu. `false`: hlína se nemění                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.toggle`              | ne         | `true` nebo `false`                        | `false`                                     | `true`: hráči mohou pro sebe zapnout a vypnout účinek příkazem `/rdplserver sneak`. `false`: hráči jej nemohou přepínat                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water`                     | ne         | objekt                                     | žádný                                       | Plodiny a sazenice potřebují poblíž některou vyjmenovanou tekutinu; bez něj se nic nemění                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.within`              | ne         | celé číslo, 1 až 16                        | `4`                                         | Kolik bloků do stran se tekutina hledá                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.fluids`              | ne         | seznam id tekutin                          | `["minecraft:water"]`                       | Tekutiny, které se počítají, podle názvu ve Forge; tekoucí voda se počítá jako její zdroj. Bez použitelné tekutiny se použije voda                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.kinds`               | ne         | seznam `crops`, `saplings`                 | oba                                         | Které druhy potřebují vodu                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.blocks`              | ne         | seznam id bloků nebo `#název`              | plodiny, stonky a sazenice                  | Je-li uvedeno, potřebují vodu jen tyto bloky, místo obvyklých plodin, stonků a sazenic                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.except`              | ne         | seznam id bloků nebo `#název`              | žádný                                       | Bloky, které vodu nikdy nepotřebují                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.scale`               | ne         | číslo, 0 až 1                              | `0`                                         | Násobí rychlost, dokud se voda nenajde; `0` zastaví růst                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.flowing`             | ne         | `true` nebo `false`                        | `true`                                      | `true`: počítají se i tekoucí bloky tekutiny. `false`: počítá jen zdrojové bloky tekutiny                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.height`              | ne         | celé číslo, 0 až 4                         | `1`                                         | Kolik vrstev nad a pod rostlinou se prohledá                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.shape`               | ne         | `"box"`, `"diamond"`                       | `"box"`                                     | `box` prohledá čtverec kolem rostliny, `diamond` kosočtverec                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.farmland`            | ne         | `true` nebo `false`                        | `false`                                     | `true` počítá zavlažené pole pod rostlinou jako vodu, je-li voda jednou z `fluids`. `false`: zavlažené pole se nepočítá                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.rain`                | ne         | `true` nebo `false`                        | `false`                                     | `true`: počítá déšť padající na rostlinu jako vodu. `false`: déšť se nepočítá                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.bonemeal`            | ne         | `true` nebo `false`                        | `false`                                     | `true`: odmítne kostní moučku na pokryté rostlině bez vody a kostní moučka se nespotřebuje. `false`: kostní moučka na ni působí i bez vody a spotřebuje se obvyklým způsobem                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.waiver`              | ne         | `true` nebo `false`                        | `false`                                     | `true`: ruší potřebu vody, dokud na rostlinu platí `waiver` prostředí. `false`: potřeba vody zůstává                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.breaks`              | ne         | `true` nebo `false`                        | `false`                                     | `true` způsobí, že pokrytá rostlina bez vody při dalším pokusu o růst odpadne i se svou kořistí. `false`: pokrytá rostlina bez vody se nechá být                                                                                                                                                                                                                                               |
| `environments.<name>.mobs`                             | ne         | objekt nebo seznam objektů                 | žádný                                       | Mění moby, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.entities`                    | ne         | seznam id entit nebo druhů                 | `["#monster"]`                              | Id jako `minecraft:zombie`, nebo `#monster`, `#creature`, `#ambient`, `#water_creature` nebo `#skeleton`                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.except`                      | ne         | seznam id entit nebo druhů                 | žádný                                       | Moby, které blok nemění, i když je `entities` pokrývá                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.fireImmune`                  | ne         | true nebo false                            | `false`                                     | `true`: moby se během zapnutého prostředí nezapálí                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.health`                      | ne         | číslo větší než 0                          | `1`                                         | Násobí maximální zdraví                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.damage`                      | ne         | číslo od 0 výše                            | `1`                                         | Násobí poškození v boji zblízka                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.speed`                       | ne         | číslo od 0 výše                            | `1`                                         | Násobí rychlost chůze; `0` drží moba na místě                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.equipment`                   | ne         | objekt pozice na předmět                   | žádný                                       | Pozice `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; vyplní se jen prázdná pozice                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.equipment.<slot>.item`       | ano        | ID předmětu                                | žádný                                       | Předmět, který se dá                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | ne         | číslo od 0 do 1                            | `0.085`                                     | Šance, že předmět po smrti moba vypadne                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.effects`                     | ne         | seznam objektů                             | žádné                                       | Efekty lektvarů, které moby nesou, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.effects[].potion`            | ano        | id lektvaru                                | žádné                                       | Efekt, například `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.effects[].amplifier`         | ne         | celé číslo 0 až 255                        | `0`                                         | Úroveň efektu minus jedna                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool`                  | ne         | objekt                                     | žádný                                       | Dá každému mobovi nejvýše jeden efekt náhodně vybraný z `effects`, jednou, když na něj prostředí poprvé dosáhne; stejně jako `effects` trvá tak dlouho jako prostředí a mob, který už ten lektvar má, si nechá svůj                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.chance`           | ne         | číslo 0 až 1                               | `1`                                         | Šance, že mob vůbec dostane efekt ze zásoby. `0.45` nechá 55 procent mobů bez efektu                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.effectPool.effects`          | ano        | seznam objektů                             | žádný                                       | Zásoba. Každá položka bere `potion` (povinné), `amplifier` (0 až 255, výchozí `0`) a `weight` (celé číslo od 1, výchozí `1`); položka se vybírá v poměru ke své váze                                                                                                                                                                                                                           |
| `environments.<name>.mobs.vanish`                      | ne         | true nebo false                            | `false`                                     | `true`: moby zmizí, když prostředí skončí, pokud se samy nikdy neodstraňují                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.targets`                     | ne         | seznam ID entit                            | žádné                                       | Moby nebo `minecraft:player`, které moby loví, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.loot`                             | ne         | objekt id tabulek                          | žádný                                       | Za každou uvedenou tabulku dosadí zadanou, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.trades`                           | ne         | seznam obchodů                             | žádný                                       | Položky jako v [Obchody](04-crafting-loot-and-trade.md#obchody); vesničané uvedeného povolání nabízejí jen tyto, až do svého stupně                                                                                                                                                                                                                                                            |
| `environments.<name>.trades[].profession`              | ano        | id povolání                                | žádný                                       | Spolu s `career`, `level`, `buy`, `buySecondary`, `sell` a `maxUses` jako v [Obchody](04-crafting-loot-and-trade.md#obchody)                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules`                            | ne         | objekt                                     | žádný                                       | Mění chod světa, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.dayLength`                  | ne         | celé číslo nad 0                           | vlastní                                     | Délka dne, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.weather`                    | ne         | `clear`, `rain`, `thunder`                 | žádný                                       | Drží počasí, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.weatherSpeed`               | ne         | číslo od 0 do 100                          | `1`                                         | Jak rychle se počasí mění, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.thunderSpeed`               | ne         | číslo 0 až 100                             | `1`                                         | Jak rychle dojde klid mezi bouřkami; `0`: žádné bouře nezačnou; jen pro celou dimenzi, takže v prostředí ročního období bez `biomes` zvlášť pro každé období                                                                                                                                                                                                                                   |
| `environments.<name>.rules.difficulty`                 | ne         | `peaceful`…`hard`                          | žádný                                       | Obtížnost, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.localDifficulty`            | ne         | číslo od 0 do 6.75                         | z vanilly                                   | Místní obtížnost                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.sleep`                      | ne         | boolean                                    | `true`                                      | `true`: hráči mohou spát. `false`: nikdo nemůže spát                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.wakeAt`                     | ne         | celé číslo od 0 do 23999                   | `0`                                         | Denní doba, kdy spánek končí, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.gameRules`                  | ne         | objekt herního pravidla na hodnotu         | žádné                                       | Herní pravidla, dokud je prostředí zapnuté, jen pro celou dimenzi; uložená změna operátora přes `/gamerule` má přednost                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.daylight`                   | ne         | číslo 0 až 1                               | `1`                                         | Upravuje jas slunce tak, jak ho počítá server; `0` pro moby, postele a senzory udělá z dne noc, jen pro celou dimenzi                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.rain`                       | ne         | `default`, `never`, `always`               | `default`                                   | Kde prší, dokud je prostředí zapnuté; řídí se `biomes`. `never`: déšť tu nepadá. `always`: když ve světě prší, prší i tady, v každém biomu a nikdy jako sníh. Samotné počasí se nemění                                                                                                                                                                                                         |
| `environments.<name>.rules.snow`                       | Ne         | objekt                                     | žádný                                       | Sníh a led, dokud je prostředí zapnuté; řídí se `biomes`                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.place`                 | Ne         | `default`, `biome`, `any`, `never`         | `default`                                   | Kde sníh zůstává ležet: podle dimenze, jen podle testu studeného biomu, ve všech biomech, nebo nikde                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.freeze`                | Ne         | `default`, `biome`, `any`, `never`         | `default`                                   | Totéž pro zamrzající vodu                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.whenDry`               | ne         | logická hodnota                            | `false`                                     | `true`: sníh zůstává ležet i bez deště, kolem hráčů. `false`: sníh leží jen za deště                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.melt`                  | Ne         | `never`, `always`, `warm`                  | `never`                                     | `always` roztaví `meltBlocks` kolem hráčů, ať je světlo nebo biom jakékoli. `warm` je roztaví jen tam, kde je teplota včetně výšky a `chill` alespoň 0.15, takže vysoké vrcholy si sníh ponechají                                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltChance`            | ne         | číslo nad 0, nejvýše 16                    | `0.0625`                                    | Jak rychle sloupec roztává; `1` je rychlost, jakou déšť pokládá sníh                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.meltArea`              | ne         | `players`, `loaded`                        | `players`                                   | `players`: roztává kolem hráčů; `loaded`: roztává v každém načteném chunku                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.chill`                 | ne         | číslo 0 až 2,5                             | `0`                                         | Snižuje teplotu každého biomu pro sníh a led, výška se počítá jako ve vanilla hře                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltBlocks`            | Ne         | seznam ID bloků                            | `["minecraft:snow_layer", "minecraft:ice"]` | Co taje: vrstva sněhu ztrácí vrstvu, led se mění na vodu (s `waterVaporizes` na nic), každý jiný blok se odstraní                                                                                                                                                                                                                                                                              |
| `environments.<name>.raids`                            | ne         | objekt                                     | žádný                                       | Mění nájezdy: `every`, `start`, `waves` a `points`                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.every`                      | ne         | celé číslo nad 0                           | žádný                                       | Ticky, které hráč stráví tady, než u něj začne nájezd. Vyžaduje `start`                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.raids.start`                      | s `every`  | ID nájezdu nebo jejich seznam              | žádný                                       | Nájezd, který hodiny spustí, nebo nájezdy, z nichž náhodně vybírají                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.raids.waves`                      | ne         | číslo nad 0, nejvýše 100                   | `1`                                         | Násobí počet vln, které nájezd pošle                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids.points`                     | ne         | číslo od 0 do 100                          | `1`                                         | Násobí body, které vyhraný nájezd vyplatí                                                                                                                                                                                                                                                                                                                                                      |

Jakýkoli jiný klíč v prostředí, stejně jako kterýkoli z klíčů `sky` výše, se přeskočí s chybou v logu. Svět uložený s prostředím, které balíček už nejmenuje, se vrátí k vlastní podobě dimenze.

### Roční období

*dimenze*

Roční období je prostředí a `seasons` zapíná a vypíná prostředí dimenze v ročním cyklu.

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Biomy mohou sledovat vlastní cyklus pomocí `tracks` a `exclude` udrží roční období mimo některé biomy:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

Každá položka `order` jmenuje jedno prostředí nebo seznam jmen, která se přepínají společně. Položky se střídají, každá po `days` dní, a pak cyklus začne znovu. Seznam smí obsahovat jen jedno prostředí, které pokrývá celou dimenzi; ostatní potřebují `biomes`, jako `autumnlocal` výše. Blok `environments` musí být ve stejném souboru dimenze.

`start` je celé číslo dnů (výchozí `0`), o které se cyklus posune dopředu: při `"start": 2` a `"days": 2` už den 0 světa leží ve druhé položce `order` a postup roku se posune s ním. Záporné číslo posune zpět.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` určuje, podle čeho roční období počítá dny. `worldTime`, výchozí, jsou hodiny Světa nad zemí, takže příkaz nebo postel, které posunou čas, posunou i roční období. `totalTime` počítá ticky, které svět odběhl; ty `/time set` ani spaní nikdy nemění. `ownDay` počítá dny vlastním počítadlem, které RDPL ukládá se světem, jedním pro každou dimenzi: zvýší se o jedna pokaždé, když se ve Světě nad zemí přepne den, a skok `/time set` nebo `/time add` přes několik dnů ho nepohne, zatímco prospaná noc se počítá za jeden den. Svět, který počítadlo zatím nemá, ho spustí od aktuálního dne.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Den má 24000 ticků hodin Overworldu, stejný den, který počítá spouštěč karet `day`, ať jsou roční období v jakékoli dimenzi. Den 0 začíná první roční období. Server kontroluje jednou za sekundu, ať je dimenze načtená, nebo ne: když se roční období změní, vypne prostředí minulého a zapne prostředí příštího a zapíše do logu `Dimension X enters the season 'name' on day N` s prvním jménem položky. Dotkne se jen jmen uvedených v `order`.

Při výchozích hodinách příkaz nebo postel, které posunou čas, posunou i roční období, a svět se načte do ročního období, do kterého patří jeho den. Při `ownDay` je roční období tam, kde říká uložené počítadlo, a svět se do něj načte. Prostředí přepnuté ručně vydrží do další změny ročního období. Prostředí biomu se vrství na vlastní nastavení dimenze, ne na roční období, takže si musí zopakovat každý odstín, který chce zachovat. `rules.weatherSpeed` působí jen ve Světě nad zemí nebo v dimenzi s `weather.cycle`.

| Klíč                      | Povinné     | Hodnota                                           | Výchozí        | Co dělá                                                                                                                                    |
| ------------------------- | ----------- | ------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasons`                 | ne          | objekt                                            | žádný          | Zapíná a vypíná prostředí dimenze v ročním cyklu                                                                                           |
| `seasons.days`            | s `seasons` | celé číslo nad 0                                  | žádný          | Počet dní, které každé roční období trvá                                                                                                   |
| `seasons.start`           | ne          | celé číslo                                        | 0              | Dny, o které se cyklus posune dopředu; záporné číslo posune zpět                                                                           |
| `seasons.clock`           | ne          | `worldTime`, `totalTime`, `ownDay`                | `worldTime`    | Podle čeho roční období počítá dny: podle času Světa nad zemí, podle odběhnutých ticků světa, nebo podle vlastního uloženého počítadla dnů |
| `seasons.order`           | s `seasons` | seznam jmen prostředí nebo seznamů jmen           | žádný          | Roční období za sebou. Položka se seznamem přepíná své prostředí společně                                                                  |
| `seasons.tracks`          | ne          | seznam objektů                                    | žádné          | Biomy s vlastním cyklem místo `order`                                                                                                      |
| `seasons.tracks[].biomes` | s trackem   | seznam názvů biomů                                | žádné          | Názvy biomů, například `minecraft:desert`, nebo `#TYPE` pro typ biomu Forge. Track pokrývá jen tyto biomy                                  |
| `seasons.tracks[].days`   | ne          | celé číslo větší než 0                            | `seasons.days` | Počet dnů, které trvá každé roční období tracku                                                                                            |
| `seasons.tracks[].order`  | s trackem   | seznam názvů prostředí, nebo seznam seznamů názvů | žádné          | Roční období tracku, která se střídají. Každý název je prostředí bez `biomes`, které nejmenuje žádné jiné `order` ani track                |
| `seasons.exclude`         | ne          | seznam názvů biomů                                | žádné          | Biomy, kde roční období nemění rychlost růstu ani barvu trávy, listí a bříz                                                                |
| `seasons.excludeRules`    | ne          | boolean                                           | `false`        | `true`: bloky `rules`, `spawning` a `raids` ročního období se vynechají i u vyloučených biomů. `false`: platí                              |

Track dá biomům, které jmenuje, vlastní cyklus místo hlavního `order`: položky tracku se střídají, každá po dobu `days` tracku, ať dělá hlavní cyklus cokoli, a prostředí tracku pokrývá jen biomy tracku. Jeho názvy musí být prostředí ze stejného souboru dimenze bez vlastních `biomes` a žádný název nesmí být v hlavním `order` ani v jiném tracku. Prostředí tracku ponechá ostatní bloky prostředí dimenze beze změny jen tam, kde žádný vlastní nemá: ve svých biomech nahradí jako celek `growth`, `rules`, `sky` a zbytek ročního období, takže prostředí tracku bez `rules` tam nepřinese sezónní sníh, a s `growth` omezí plodiny na rostliny, které vypisuje, jako `byBlock` výše. Pokud dvě prostředí pokrývají stejný biom, vyhrává to, které se zapnulo naposledy, stejně jako u oblohy. Tracky se řídí stejnými hodinami jako `order`; hodiny ročního období, senzor, tooltip `year` a nastavení karty `season` čtou jen `order`.

`exclude` vypisuje biomy podle názvu nebo `#TYPE` jako `biomes`, v nichž prostředí ročního období neplatí pro růst rostlin ani pro barvu trávy, listí a bříz: žádná rychlost růstu z ročního období, ať vlastní, z tracku, nebo z prostředí biomu, a obyčejná barva biomu. Vlastní barvení dimenze a prostředí přepnuté ručně platí dál a obloha se řídí ročním obdobím jako dřív. Stejně tak platí bloky `rules`, `spawning` a `raids` ročního období, pokud `excludeRules` není `true`; pak vyloučené biomy nedostanou z ročního období ani tyto bloky. `exclude` má přednost před trackem, který jmenuje stejný biom.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Hodiny ročních období

*předměty*

Předmět s `seasonClock` je hodinami ročních období. Jeho model čte období dvěma predikáty a pravý klik řekne držiteli, jaké je období a kolikátý je v něm den.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

A jeho model, `assets/mypack/models/item/season_clock.json`, s jedním snímkem pro každé ze čtyř ročních období:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Klíč                    | Povinné | Hodnota                    | Výchozí          | Co dělá                                                                                  |
| ----------------------- | ------- | -------------------------- | ---------------- | ---------------------------------------------------------------------------------------- |
| `seasonClock`           | ne      | `true` nebo objekt         | žádný            | Udělá z předmětu hodiny ročních období. `true` čte dimenzi, ve které držitel stojí       |
| `seasonClock.dimension` | ne      | registrovaný název dimenze | dimenze držitele | Jejíž roční období hodiny ukazují                                                        |
| `seasonClock.message`   | ne      | logická hodnota            | `true`           | `true`: pravý klik řekne držiteli období a den v něm. `false`: pravý klik mu neřekne nic |

| Predikát      | Hodnota                   | Co dělá                                                                                                                         |
| ------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | desetinné číslo od 0 do 1 | Jak daleko je rok: číslo období plus podíl uplynulých dní, vydělené počtem období. 0 v dimenzi bez ročních období               |
| `rdpl:season` | celé číslo od 0           | Číslo období, 0 pro první položku `order`. Snímky tak lze vybírat podle období, ne podle zlomku. 0 v dimenzi bez ročních období |

Přepsání platí, jakmile predikát dosáhne své hodnoty, a vyhrává poslední platné, proto je řaď od nejnižší hodnoty k nejvyšší, jako to dělá kompas s `angle`. V dimenzi bez ročních období to zpráva řekne.

### Senzor ročních období

*bloky*

Blok typu `seasonSensor` dává redstonový signál podle období zvolené dimenze a komparátor čte totéž číslo. Hodiny kontroluje každých 100 ticků.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

Senzor, který dává 15 v zimě a 0 v každém jiném období, jeden ze čtyř, které může balíček postavit pro čtyři roční období:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

A jeho blockstate, `assets/mypack/blockstates/season_sensor.json`, s jednou položkou pro každou sílu od 0 do 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Klíč                     | Povinné       | Hodnota                              | Výchozí                          | Co dělá                                                                                                                                                    |
| ------------------------ | ------------- | ------------------------------------ | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | s tímto typem | objekt                               | žádný                            | Blok, který dává redstonový signál podle období                                                                                                            |
| `seasonSensor.dimension` | ne            | registrovaný název dimenze           | dimenze samotného bloku          | Jejíž roční období čte                                                                                                                                     |
| `seasonSensor.output`    | ne            | objekt, název období na sílu 1 až 15 | rovnoměrné rozložení přes období | Síla pro každé období. Vynechané období dostane `others`, nebo bez něj `(index + 1) * 15 / počet` zaokrouhlené dolů, takže čtyři období dají 3, 7, 11 a 15 |
| `seasonSensor.others`    | ne            | číslo 0 až 15                        | rovnoměrné rozložení přes období | Síla pro každé období, které `output` vynechá. `0` udělá senzor, který je zapnutý jen v obdobích, která vypisuje                                           |

Síla je stav bloku `power`, takže blockstate potřebuje variantu pro každou z jeho 16 hodnot. Názvy variant jsou přesně `power=0` až `power=15`: blok nemá žádnou jinou vlastnost, takže tu není část `blocks=` ani `variant=`. Dimenze bez ročních období ji nechává na 0. Období v `output` se jmenuje podle prvního prostředí své položky v `order`.

## Tělesa Galacticraftu

*svět*

`<namespace>/celestial/*.json` a blok `galacticraft` v `<namespace>/dimensions/*.json`

S nainstalovaným Galacticraftem může balíček umístit vlastní hvězdné soustavy, planety, měsíce, pásy asteroidů a vesmírné stanice na hvězdnou mapu Galacticraftu a udělat z dimenze balíčku místo, kam letí raketa. Bez Galacticraftu se to všechno přeskočí: soubory `celestial/` se ignorují a dimenze s blokem `galacticraft` se neregistruje, což log uvede.

Název tělesa na mapě pochází z lang souboru balíčku pod klíčem, který Galacticraft používá: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` nebo, pro stanici, `satellite.<name>`. Podsoustava používá `planet.<name>` a pás asteroidů `planet.<name>` kolem hvězdy a `moon.<name>` kolem planety, podsoustavy nebo měsíce. Galaxie používá `galaxy.<name>`, zobrazené v seznamu galaxií a nad jejími soustavami.

### Hvězdné soustavy a tělesa jen na mapě

*tělesa Galacticraftu*

`<namespace>/celestial/*.json`

Soubor v této složce je hvězdná soustava, podsoustava, nebo planeta či měsíc, který leží na mapě a nemá kde přistát.

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| Klíč          | Povinné    | Hodnota                                 | Výchozí              | Co dělá                                                                                                                                                                 |
| ------------- | ---------- | --------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | ano        | `system`, `planet`, `subsystem`, `moon` |                      | Co soubor vytváří                                                                                                                                                       |
| `galaxy`      | ne         | řetězec, `a-z`, `0-9` a `_`             | `milky_way`          | Galaxie soustavy. Název, který žádná soustava dosud nepoužila, založí novou galaxii s vlastní mapou                                                                     |
| `galaxyImage` | ne         | cesta k textuře                         | obrázek Mléčné dráhy | Dlaždice galaxie v seznamu galaxií. Nastaví ji první soustava galaxie; čte se jen s GalaxySpace                                                                         |
| `mapPosition` | u soustavy | `[x, y]` nebo `[x, y, z]`               |                      | Kde soustava leží na mapě galaxie. Galacticraft hodnotu násobí 500, vnější oběžná dráha Slunce dosahuje zhruba 0,33, takže blízká soustava používá hodnoty menší než 1. |
| `star`        | ne         | objekt [klíčů mapy](#klíče-mapy)        |                      | Hvězda soustavy, nakreslená ve středu                                                                                                                                   |
| `requires`    | ne         | seznam id módů nebo namespace balíčků   | žádný                | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                       |

Planeta, podsoustava nebo měsíc zde přijímá [klíče mapy](#klíče-mapy) s výchozím `tier` rovným `0`. Na mapu se dostanou po všech soustavách, nejdřív podsoustavy, pak planety, pak měsíce, takže každé může obíhat těleso ze stejného balíčku.

S GalaxySpace vypisuje mapa galaxií z AsmodeusCore každou galaxii, která obsahuje soustavu, a přepíná mezi nimi, přičemž kreslí vždy jednu galaxii, takže `mapPosition` se počítá v rámci vlastní galaxie. Těleso v jiné galaxii, než ze které raketa startuje, vyžaduje nejvyšší stupeň rakety. Mapa samotného Galacticraftu galaxie nepřepíná: kreslí všechny soustavy dohromady bez ohledu na galaxii a galaxie se ukáže jen jako název nad soustavou.

Měsíc nebo pás asteroidů může jako `parent` uvést jiný měsíc. Obíhá ten měsíc na mapě galaxie, jeho orbitální kruh je vystředěn na měsíci, a zobrazí se, když je ten měsíc vybrán, stejně jako se měsíce planety zobrazí, když je vybrána planeta. Měsíc, který uvede, může pocházet z kteréhokoli souboru `celestial/` nebo dimenze, v libovolném pořadí.

Podsoustava je druhá hvězda obíhající hvězdu soustavy. Galacticraft ji drží jako planetu, takže obíhá jako planeta, ale mapa ji kreslí s ikonou Slunce, její stupeň je vždy `-1` a nemá dimenzi, takže tam žádná raketa neletí. Jako `parent` ji smí uvést jen měsíc nebo pás asteroidů; planeta nebo vesmírná stanice, které to udělají, se na mapě vynechají a log uvede proč. S GalaxySpace ji mapa AsmodeusCore bere jako hvězdu a kreslí kolem ní záři podle jejího `starColor` z `galaxyspace`.

### Klíče mapy

*tělesa Galacticraftu*

Každé těleso, ať už soubor `celestial/`, `star` soustavy nebo blok `galacticraft` dimenze, se na mapu umisťuje těmito klíči.

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| Klíč             | Povinné               | Hodnota                            | Výchozí                                                             | Co dělá                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | --------------------- | ---------------------------------- | ------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | ne                    | řetězec                            | název souboru                                                       | Název tělesa, který používá jeho lang klíč i každý `parent`                                                                                                                                                                                                                                                                                           |
| `parent`         | u měsíce nebo stanice | název                              | `sol` u planety, podsoustavy nebo pásu                              | Soustava, kterou planeta nebo podsoustava obíhá, planeta, podsoustava nebo měsíc, který obíhá měsíc, planeta nebo měsíc, který obíhá stanice, nebo soustava, planeta, podsoustava či měsíc u pásu asteroidů                                                                                                                                           |
| `icon`           | ne                    | cesta k textuře                    | ikona Marsu, Měsíce, Slunce, asteroidu nebo stanice z Galacticraftu | Obrázek na mapě                                                                                                                                                                                                                                                                                                                                       |
| `relativeSize`   | ne                    | desetinné číslo                    | `1.0`, u měsíce nebo stanice `0.2667`                               | Jeho velikost na mapě                                                                                                                                                                                                                                                                                                                                 |
| `distance`       | ne                    | desetinné číslo                    | `1.0`, u měsíce `13`, u stanice `9`                                 | Jak daleko obíhá                                                                                                                                                                                                                                                                                                                                      |
| `scaledDistance` | ne                    | desetinné číslo                    | `distance`                                                          | Nemění nic, co by na tělesech RDPL šlo vidět. Mapa Galacticraftu umisťuje a řadí tělesa jen podle `distance`. Jediný, kdo ji čte, je AsmodeusCore, který z rozdílu mezi oběma hodnotami kreslí pás prstenců kolem tělesa, jehož barva prstence je jednou z jeho vlastních značkovacích hodnot, a hexadecimální `ringColor` jí nikdy být nemůže        |
| `orbitTime`      | ne                    | desetinné číslo, roky              | `1.0`, u měsíce `100`, u stanice `20`                               | Jak dlouho trvá jeden oběh na mapě. Záporná hodnota běží dozadu                                                                                                                                                                                                                                                                                       |
| `phaseShift`     | ne                    | desetinné číslo, radiány           | `0`, u stanice rozestupy                                            | Kde na své dráze začíná. Stanice bez něj začíná o 2.4 radiánu za poslední stanicí kolem téže planety, včetně stanic jejích měsíců, takže žádné dvě nesdílejí místo                                                                                                                                                                                    |
| `spin`           | ne                    | desetinné číslo, stupně za sekundu | `0`                                                                 | Otáčí ikonu kolem jejího středu na mapě, po směru hodinových ručiček, stejně jako `spin` tělesa oblohy. Záporná hodnota otáčí opačně. `ring` se s ní neotáčí                                                                                                                                                                                          |
| `ring`           | ne                    | cesta k textuře                    | žádný                                                               | Jen planeta nebo měsíc. Obrázek samotného prstence, viděného našikmo a širšího než vyššího, nakreslený na mapě kolem tělesa za ním i před ním, jako GalaxySpace kreslí Saturnův. Prstenec zapečený do `icon` by planetu stlačil do čtverce ikony. [Těleso oblohy](#blok-sky), které toto těleso uvádí, ukazuje stejný prstenec                        |
| `ringSize`       | ne                    | desetinné číslo                    | `2.5`                                                               | Šířka prstence jako násobek šířky tělesa na mapě                                                                                                                                                                                                                                                                                                      |
| `ringFront`      | ne                    | text                               | `bottom`                                                            | Která polovina obrázku `ring` prochází před tělesem: `bottom`, `top`, `left` nebo `right`. Opačná polovina se kreslí za ním. Výchozí hodnota hodí na našikmý prstenec širší než vyšší; téměř svislý prstenec, vyšší než širší, bere `left` nebo `right`, aby se obrázek vykreslil celý. Jakákoli jiná hodnota se zapíše do logu a použije se `bottom` |
| `ringColor`      | ne                    | hexadecimální barva                | `19E599`                                                            | Orbitální čára, tam kde ji mapa kreslí                                                                                                                                                                                                                                                                                                                |
| `tier`           | ne                    | celé číslo                         | `1` u dimenze, stupeň rodiče u stanice, jinak `0`                   | Stupeň rakety, který mapa ukazuje jako potřebný. S GalaxySpace mapa AsmodeusCore stupeň počítá podle vzdálenosti a těleso kolem jiné hvězdy vyžaduje nejvyšší stupeň, pokud není `enableNewTierSystem` vypnuto v `config/AsmodeusCore/core.conf`                                                                                                      |

### Blok `galacticraft`

*tělesa Galacticraftu*

`<namespace>/dimensions/*.json`

Blok `galacticraft` v souboru dimenze udělá z té dimenze vlastní planetu nebo měsíc, nebo [pás asteroidů](#pásy-asteroidů) či [vesmírnou stanici](#vesmírné-stanice). Všechno mimo blok, obloha, fyzika, čas a počasí, zůstává věcí dimenze a funguje stejně s Galacticraftem i bez něj; blok obsahuje jen to, co čte Galacticraft.

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

Blok přijímá [klíče mapy](#klíče-mapy) a navíc:

| Klíč              | Povinné | Hodnota                                  | Výchozí                         | Co dělá                                                                                                                                                   |
| ----------------- | ------- | ---------------------------------------- | ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`            | ne      | `planet`, `moon`, `asteroids`, `station` | `planet`                        | Čím dimenze je                                                                                                                                            |
| `reachable`       | ne      | boolean                                  | `true`                          | `true`: rakety sem doletí. `false`: je na mapě, ale žádná raketa tam neletí                                                                               |
| `minTier`         | ne      | celé číslo                               | `tier`                          | Nejnižší stupeň rakety, který smí přistát                                                                                                                 |
| `landing`         | ne      | `lander`, `parachute`, `balloons`        | `lander`                        | Jak hráč sestupuje. `balloons` vyžaduje Galacticraft Planets a bez něj je to lander. `disableLander` z Galacticraftu vynutí `parachute`                   |
| `landingHeight`   | ne      | desetinné číslo                          | `900`, u padáku `250`           | Výška, ve které hráč dorazí                                                                                                                               |
| `arrival`         | ne      | `departure`, `spawn`                     | `departure`                     | Přistání nad místem, odkud raketa vzlétla, nebo nad spawnem této dimenze                                                                                  |
| `exitHeight`      | ne      | desetinné číslo                          | `-1`                            | Výška, ve které ji raketa opouštějící tuto dimenzi opustí. Nad `0` výšku nastavuje; `-1` ponechává standardních `1200`, nebo strop světa Rubic plus `944` |
| `rocketGui`       | ne      | cesta k textuře                          | ta z Overworldu v Galacticraftu | Obrazovka letu                                                                                                                                            |
| `checklist`       | ne      | seznam řetězců                           | žádný                           | Klíče kontrolního seznamu Galacticraftu zobrazené před startem                                                                                            |
| `meteorFrequency` | ne      | desetinné číslo                          | z `density`                     | Jak zřídka padají meteory, poblíž každého hráče zhruba jednou za tolik krát 750 ticků. `0` je zastaví                                                     |
| `fuelMultiplier`  | ne      | desetinné číslo                          | `1.0`                           | Palivo, které raketa spálí při startu odtud                                                                                                               |
| `soundReduction`  | ne      | desetinné číslo                          | z `density`                     | O kolik tišší je zvuk v tomto vzduchu                                                                                                                     |
| `solarEnergy`     | ne      | desetinné číslo                          | `1.0`                           | Výkon solárních panelů zde                                                                                                                                |
| `netherPortals`   | ne      | boolean                                  | `false`                         | `true`: netherové portály se zde zapalují. `false`: nezapalují se                                                                                         |

| Klíč `atmosphere` | Povinné | Hodnota                                                                               | Výchozí                     | Co dělá                                                                                  |
| ----------------- | ------- | ------------------------------------------------------------------------------------- | --------------------------- | ---------------------------------------------------------------------------------------- |
| `gases`           | ne      | seznam `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | žádný                       | Vzduch. Žádný znamená vakuum a oheň potřebuje `OXYGEN`                                   |
| `breathable`      | ne      | boolean                                                                               | kyslík a žádné CO2          | `true`: hráči dýchají bez obleku. `false`: potřebují oblek                               |
| `corrosive`       | ne      | boolean                                                                               | `false`                     | `true`: žere zbroj bez řadiče štítu. `false`: nežere zbroj                               |
| `temperature`     | ne      | desetinné číslo                                                                       | `0`                         | Tepelná úroveň Galacticraftu. Pod 0 je zima a nad horko; odpovídá na ni tepelná vycpávka |
| `wind`            | ne      | desetinné číslo                                                                       | `1.0` s plyny, `0` bez nich | Hýbe vlajkami a pohání větrnou energii                                                   |
| `density`         | ne      | desetinné číslo                                                                       | `1.0`                       | Jak hustý je vzduch. Určuje výchozí hodnoty meteorů a zvuku                              |

| Klíč `dungeon` | Povinné | Hodnota           | Výchozí | Co dělá                                                   |
| -------------- | ------- | ----------------- | ------- | --------------------------------------------------------- |
| `spacing`      | ne      | celé číslo, bloky | `0`     | Vzdálenost mezi dungeony Galacticraftu. `0` znamená žádné |
| `chest`        | ne      | tabulka kořisti   | žádný   | Kořist v jejich truhlách                                  |

Galacticraft staví své dungeony jen ve vlastním terénu, takže `dungeon` má smysl jen tam, kde něco spouští generátor dungeonů Galacticraftu; terén RDPL ho nespouští.

Jak déšť na planetě vypadá a zní, určuje vlastní blok dimenze [`weather.rain`](#blok-weather), jako v příkladu výše.

**Kdo dimenzi registruje.** Dimenzi dosažitelného tělesa registruje Galacticraft, takže ji vidí rakety i klienti na multiplayeru; dimenzi s `reachable: false` registruje RDPL. Pokud těleso nelze umístit, protože jeho rodič není známý nebo je jeho název obsazený, dimenze se neregistruje a log uvede proč.

### Pásy asteroidů

*tělesa Galacticraftu*

`<namespace>/dimensions/*.json`

Dimenze, jejíž blok `galacticraft` má `kind: "asteroids"`, je pás asteroidů: vlastní pole asteroidů Galacticraftu, generované v prázdné prázdnotě. Vyžaduje Galacticraft Planets a `terrain` typu `void`; bez kteréhokoli z nich se dimenze neregistruje a log uvede proč.

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

`parent` pásu je hvězdná soustava, planeta, podsoustava nebo měsíc. Kolem soustavy leží na mapě jako planeta a kolem planety, podsoustavy nebo měsíce jako měsíc. Přijímá všechny klíče [bloku `galacticraft`](#blok-galacticraft) kromě těchto, které pás ignoruje:

| Klíč            | V pásu                                                                                    |
| --------------- | ----------------------------------------------------------------------------------------- |
| `landing`       | Hráč přiletí ve vstupní kapsli na nejbližší asteroid, jako v pásu samotného Galacticraftu |
| `landingHeight` | Vstupní kapsle si nastaví vlastní výšku                                                   |
| `arrival`       | Vstupní kapsle vybere asteroid                                                            |
| `dungeon`       | Pás balíčku nemá žádné opuštěné základny                                                  |

Pás přijímá také jeden vlastní klíč, který kreslí mapa Galacticraftu i AsmodeusCore:

| Klíč        | Povinné | Hodnota         | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                             |
| ----------- | ------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | ne      | desetinné číslo | `0`     | Jak široká se na mapě kreslí zóna pásu, v jednotkách `distance` a vystředěná na jeho dráze, s ohraničením a výplní v `ringColor`. `0` kreslí prostou orbitální čáru. Vlastní pás Galacticraftu se kreslí 0.08násobkem své vzdálenosti široký. Mapa AsmodeusCore ukazuje zónu jen tehdy, když jsou její zóny zapnuty |

Obloha, gravitace, čas a počasí jsou klíče samotné dimenze, jako u každé planety z balíčku. Pět z nich má v pásu jiné výchozí hodnoty, aby odpovídaly vlastnímu pásu Galacticraftu:

| Klíč                                 | Bez něj                                                                                                |
| ------------------------------------ | ------------------------------------------------------------------------------------------------------ |
| `sky.fogColor`                       | `000000`, takže mlha a horizont jsou černé                                                             |
| `sky.renderClouds`                   | `false`                                                                                                |
| `sky.sunriseColors`                  | `false`, pás nemá západ slunce                                                                         |
| `sky.sun`, `sky.bodies`, `sky.stars` | Kreslí se vlastní obloha asteroidů z Galacticraftu: malé bílé slunce, žádný měsíc a hustá hvězdná pole |
| `time.dayLength`                     | Žádný den: slunce stojí nehybně na horizontu a je stále den                                            |

Nastavení kteréhokoli z `sun`, `bodies` nebo `stars` místo toho nakreslí oblohu balíčku a `sky.renderSky` nastavené na `false` stále nekreslí nic. Nastavení `time.dayLength`, i na `24000`, nebo `sky.fixedTime` dá pásu vlastní den.

### Vesmírné stanice

*tělesa Galacticraftu*

`<namespace>/dimensions/*.json`

Soubor dimenze, jejíž blok `galacticraft` má `kind: "station"`, dovolí hráčům postavit vesmírnou stanici na oběžné dráze kolem jakékoli planety nebo měsíce, kam raketa doletí, včetně těch z jiných modů, pokud už nemá vlastní vesmírnou stanici, prostřednictvím tlačítka na mapě Galacticraftu a jeho vlastní orbitální dimenze. Soubor je druh stanice, ne jedna stanice: každá stanice, kterou hráč postaví, je samostatná dimenze, kterou Galacticraft vytvoří a udržuje.

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| Klíč        | Povinné | Hodnota                    | Výchozí                                | Co dělá                                                                                                                                                                                                                                                                                                 |
| ----------- | ------- | -------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | ano     | `station`                  |                                        | Udělá ze souboru stanici                                                                                                                                                                                                                                                                                |
| `parent`    | ano     | název                      |                                        | Planeta nebo měsíc, který obíhá: jakýkoli dosažitelný, včetně těch z jiných modů, který nemá vlastní vesmírnou stanici. Stanice měsíce obíhá měsíc na mapě a zobrazí se, když je měsíc vybrán                                                                                                           |
| `tier`      | ne      | celé číslo                 | stupeň rodiče                          | Stupeň rakety, který stanice dosáhne                                                                                                                                                                                                                                                                    |
| `showName`  | ne      | boolean                    | `false`                                | `true`: mapa vypíše každou stanici pod `name` tohoto souboru tam, kde Galacticraft píše `Station: <owner>`; řádek vlastníka zůstává. Stanice, kterou vlastník přejmenoval, si ponechá jméno od vlastníka. `false`: mapa ukáže jen řádek `Station: <owner>` z Galacticraftu, bez `name` z tohoto souboru |
| `recipe`    | ne      | objekt ingredience a počtu | vlastní recept stanice z Galacticraftu | Kolik stojí postavit jednu. Ingredience je název slovníku rud, `modid:item` nebo `modid:item:meta`                                                                                                                                                                                                      |
| `checklist` | ne      | seznam řetězců             | žádný                                  | Klíče kontrolního seznamu Galacticraftu zobrazené před startem                                                                                                                                                                                                                                          |

Ostatní [klíče mapy](#klíče-mapy) umístí stanici na mapu. Nic dalšího v bloku `galacticraft` neplatí: stanice má vlastní vzduch, gravitaci a příjezd z Galacticraftu.

Mimo blok čte stanice tyto klíče dimenze a žádné jiné, kromě `physics`:

| Klíč                                                            | Bez něj                                             |
| --------------------------------------------------------------- | --------------------------------------------------- |
| `id`                                                            | Povinné. Stanice si vezme toto id a to následující  |
| `sky.skyColor`, `sky.fogColor`                                  | Orbitální barvy Galacticraftu                       |
| `sky.starBrightness`                                            | Orbitální hvězdy Galacticraftu                      |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Orbitální obloha Galacticraftu, s rodičem pod sebou |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                              |
| `time.dayLength`                                                | `24000`                                             |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Použije se na každou stanici souboru, viz níže      |

Řádek `physics` je jediná výjimka z pravidla „žádné jiné“: kód fyziky vyhledává dimenzi stanice přes soubor stanice, takže každá stanice postavená ze souboru dostane své hodnoty `physics`.

**Id.** `id` a `id + 1` jsou id typů dimenze, ne dimenze stanice; obě musí být volná. Každá postavená stanice dostane další volné id dimenze v okamžiku, kdy je postavena, a Galacticraft toto id, vlastníka a název stanice drží v uložení světa, takže se stanice po restartu vrátí pod stejným id. Její složka uložení patří Galacticraftu, `DIM_SPACESTATION<id>`.

**Jeden druh stanice na těleso.** Planeta nebo měsíc, který už stanici má, z jiného balíčku či jiného módu, si ji ponechá: druhá se neregistruje a log to uvede.

### GalaxySpace a ExtraPlanets

*tělesa Galacticraftu*

`<namespace>/celestial/*.json` a blok `galacticraft` v `<namespace>/dimensions/*.json`

Dva doplňky Galacticraftu čtou o tělese víc, než čte Galacticraft. Objekt `galaxyspace` v planetě nebo měsíci z `celestial/`, v `star` soustavy nebo v bloku `galacticraft` dimenze se uplatní, když je nainstalován GalaxySpace. Objekt `extraplanets`, jen v bloku `galacticraft` dimenze, se uplatní, když je nainstalován ExtraPlanets. Bez doplňku jeho objekt nedělá nic a log to jednou za těleso uvede; těleso se přesto vytvoří jako obyčejné těleso Galacticraftu. Planeta může obíhat soustavu GalaxySpace, například `tauceti`, `barnards`, `acentauri` nebo `proxima`, s těmito objekty i bez nich.

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

`gravity` a `dayLength` dimenze jsou také to, co GalaxySpace pro těleso zobrazuje a používá; nepotřebují vlastní klíč.

| Klíč `galaxyspace`  | Povinné | Hodnota                                                                                          | Výchozí                        | Co dělá                                                                                                                                                                                    |
| ------------------- | ------- | ------------------------------------------------------------------------------------------------ | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pressure`          | ne      | desetinné číslo                                                                                  | `0`                            | Tlak vzduchu. Nad `10` přináší nevolnost, nad `25` zpomalení, nad `35` slepotu a nad `45` poškození, pokud to nezastaví zbroj GalaxySpace nebo jeho konfigurace                            |
| `radiation`         | ne      | boolean                                                                                          | `false`                        | `true`: sluneční záření, které se hromadí v hráči stojícím za denního světla pod otevřeným nebem, pokud ho jeho zbroj nestíní. `false`: žádné sluneční záření se nehromadí                 |
| `class`             | ne      | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | žádný                          | Třída planety, kterou ukazuje mapa a příručka GalaxySpace                                                                                                                                  |
| `orbitEccentricity` | ne      | `[x, y]`                                                                                         | `[0, 0]`                       | Natáhne dráhu, kterou kreslí mapa GalaxySpace, podél každé osy. `0` nebo méně nechá tu osu kulatou                                                                                         |
| `orbitOffset`       | ne      | `[x, y]`                                                                                         | `[0, 0]`                       | Posune střed té dráhy                                                                                                                                                                      |
| `freezeBlocks`      | ne      | boolean                                                                                          | `true`                         | `true`: tekutý metan a helium-vodík z GalaxySpace umístěné mimo uzavřený vzduch v silném žáru změní v oheň nebo v silné zimě zmizí; voda se nikdy nemění. `false`: tyto tekutiny se nemění |
| `thermalVariation`  | ne      | desetinné číslo                                                                                  | `0`                            | Jak daleko kolísá tepelná úroveň mezi polednem a půlnocí, jako podíl `atmosphere.temperature`, nebo o tolik, když je ta hodnota `0`. Vyžaduje pokročilý tepelný systém GalaxySpace         |
| `solarWind`         | ne      | desetinné číslo                                                                                  | druhá mocnina velikosti hvězdy | Výkon panelů slunečního větru z GalaxySpace zde                                                                                                                                            |
| `weather`           | ne      | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | žádný                          | Bouře, která přichází a odchází. Prachová bouře zraňuje každého pod otevřeným nebem, meteorický déšť shazuje meteory, bouře s blesky bije bleskem                                          |
| `weatherFrequency`  | ne      | desetinné číslo                                                                                  | `1`                            | Vzácnost bouře s blesky: zhruba jeden úder na (hodnota × 100) kontrol, takže vyšší hodnota znamená vzácnější; pod 0,01 se nevyskytne žádný. Jen s `weather` `LIGHTNING_STORM`              |
| `starType`          | ne      | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | žádný                          | Typ hvězdy, zobrazený na mapě GalaxySpace                                                                                                                                                  |
| `starColor`         | ne      | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, nebo třída `M1` až `O3`        | žádný                          | Barevná třída hvězdy, zobrazená na mapě GalaxySpace                                                                                                                                        |
| `auraColor`         | ne      | hexadecimální barva                                                                              | barva z `starColor`            | Barva záře kolem hvězdy na mapě GalaxySpace, místo barvy z `starColor`                                                                                                                     |
| `habitableZone`     | ne      | `[distance, width]`                                                                              | `[0, 0]`                       | Pás kolem hvězdy, který mapa GalaxySpace označí jako obyvatelný                                                                                                                            |

`starType`, `starColor`, `auraColor` a `habitableZone` se čtou jen v `star` soustavy nebo v podsoustavě a `orbitEccentricity` a `orbitOffset` také v podsoustavě; ostatní jen v planetě nebo měsíci. GalaxySpace kreslí své bouře po planetách, takže bouře balíčku působí, ale nemá vlastní oblohu.

| Klíč `extraplanets` | Povinné | Hodnota                                                        | Výchozí                                       | Co dělá                                                                                                                                            |
| ------------------- | ------- | -------------------------------------------------------------- | --------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`          | ne      | celé číslo, `0` až `100`                                       | žádný                                         | Tlak ExtraPlanets. Nad `0` zraňuje hráče bez vesmírného obleku ExtraPlanets a ukazuje se na jeho HUD                                               |
| `radiation`         | ne      | celé číslo, `0` až `100`                                       | výchozí hodnota ExtraPlanets pro jiné doplňky | Radiace ExtraPlanets, která se hromadí v hráči, jehož stupeň obleku ji nekryje                                                                     |
| `temperatureDay`    | ne      | desetinné číslo                                                | `atmosphere.temperature`                      | Tepelná úroveň ve dne, na škále ExtraPlanets, která sahá zhruba od `-140` do `100`. Vyžaduje volbu ExtraPlanets pro tepelnou vycpávku stupně 3 a 4 |
| `temperatureNight`  | ne      | desetinné číslo                                                | `temperatureDay`                              | Tepelná úroveň v noci                                                                                                                              |
| `lander`            | ne      | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | lander z Galacticraftu                        | Lander ExtraPlanets, ve kterém hráč sestupuje, pokud má `landing` hodnotu `lander`                                                                 |

### Změna těles z jiných modů

*tělesa Galacticraftu*

`<namespace>/celestial/*.json`

Soubor s `kind` `override` mění, jak na mapě vypadá těleso, které už zaregistroval Galacticraft nebo jiný mod, místo aby přidával nové. Použije se, až se načtou všechny mody, takže zasáhne i vlastní planety Galacticraftu, které dokončují nastavení pozdě. Bez Galacticraftu se soubor přeskočí.

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| Klíč          | Povinné | Hodnota                                       | Výchozí                                  | Co dělá                                                                                                                                   |
| ------------- | ------- | --------------------------------------------- | ---------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | ano     | `override`                                    |                                          | Udělá ze souboru změnu již existujícího tělesa                                                                                            |
| `body`        | ano     | překladový klíč                               |                                          | Těleso, které se mění, ve tvaru klíče Galacticraftu, například `star.sol` nebo `planet.saturn`                                            |
| `icon`        | ne      | cesta k textuře                               | vlastní obrázek tělesa                   | Obrázek na mapě                                                                                                                           |
| `ring`        | ne      | cesta k textuře                               | vlastní prstenec tělesa, pokud nějaký má | Jen planeta nebo měsíc. Obrázek samotného prstence ve tvaru, který přijímá klíč mapy `ring`. Kreslí se místo prstence, který těleso už má |
| `ringSize`    | ne      | desetinné číslo                               | `2.5`                                    | Šířka prstence jako násobek šířky tělesa na mapě                                                                                          |
| `ringFront`   | ne      | text                                          | `bottom`                                 | Která polovina obrázku `ring` prochází před tělesem, jako u klíče mapy `ringFront`                                                        |
| `galaxyspace` | ne      | objekt                                        |                                          | `starType`, `starColor` a `auraColor`, čtené jako v části [GalaxySpace a ExtraPlanets](#galaxyspace-a-extraplanets). Vyžadují GalaxySpace |
| `requires`    | ne      | seznam ID modů nebo jmenných prostorů balíčků | žádný                                    | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                         |

`body` je klíč názvu tělesa: `star.<name>` pro hlavní hvězdu soustavy, `planet.<name>`, `moon.<name>` nebo `satellite.<name>`. Vlastní tělesa Galacticraftu jsou `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (modul Asteroids), `moon.moon` a `satellite.spacestation.overworld`. Na velikosti písmen nezáleží, takže `planet.saturn` najde i `Saturn` z ExtraPlanets. Změní se každé těleso s tímto klíčem a klíč, který neodpovídá žádnému, se zapíše do logu jako chyba. `starType` a `starColor` hvězdy nahradí jen tyto hodnoty a zbytek toho, co o ní GalaxySpace drží, například obyvatelnou zónu, ponechají.

Název tělesa a text jeho informačního panelu se tu nenastavují. Pocházejí z lang klíčů `<type>.<name>` a `gui.message.<name>.<line>.<0 or 1>.name`, kde řádek je `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` nebo `meansurfacetemp`. Lang soubor v balíčku je přepíše stejně jako cokoli jiného. Na rozdíl od `body` si lang klíč zachovává velikost písmen, s jakou mod těleso zaregistroval: Mercury z ExtraPlanets je `planet.Mercury`.

Co se kde ukáže:

| Změna    | Mapa Galacticraftu | Mapa GalaxySpace                              | Mapa ExtraPlanets                              |
| -------- | ------------------ | --------------------------------------------- | ---------------------------------------------- |
| `icon`   | ano                | ano, a seznam galaxií čte ikonu hlavní hvězdy | ano                                            |
| aura     | ne                 | ano                                           | ne                                             |
| prstenec | ano                | ano, místo prstence, který kreslí GalaxySpace | ano, místo prstence, který kreslí ExtraPlanets |

Některé věci override nechává, jak jsou: popis tělesa na mapách GalaxySpace a ExtraPlanets, který si počítají z vlastních dat, auru černé díry, která zůstává neviditelná, a barvu čáry oběžné dráhy. Prstenec nelze odebrat, jen nahradit. Oblohu, kterou hráč vidí uvnitř dimenze jiného modu, kreslí ten mod, takže ji zasáhne jen soubor balíčku na stejné cestě k assetu jako vlastní textura modu.

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](05-creatures-and-hazards-2.md) · [Další →](06-the-world-2.md)
