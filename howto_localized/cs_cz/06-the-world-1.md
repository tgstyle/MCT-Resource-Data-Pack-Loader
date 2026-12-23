[Obsah](../../HOWTO.md#čeština) · [← Předchozí](05-creatures-and-hazards.md) · [Další →](06-the-world-2.md)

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
  "dimensions": ["minecraft:overworld"],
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
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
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

| Klíč         | Povinné | Hodnota                                                             | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------ | ------- | ------------------------------------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`       | ne      | řetězec                                                             | název souboru | Zobrazuje se v logu a ve zprávách                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `default`    | ne      | název biomu nebo `void`                                             | `void`        | Čím se vyplní biom, který blokování odebralo. `void` tam nechá biom prázdnoty. Biom, který není zaregistrován, se zaloguje a použije se prázdnota. `fallback` je tentýž klíč pod jiným jménem                                                                                                                                                                                                                                                                                                          |
| `roles`      | ne      | objekt role a biomu                                                 | žádný         | Biomy, které vyplňují určité role: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` a `water`, posuzované v tomto pořadí, ať je soubor píše v jakémkoli, takže zablokovaný biom, který je oceán i zasněžený, dostane roli oceánu. Role, která uvádí `void` nebo biom, který není zaregistrován, propadne k další. Role platí jen v `dimensions` šablony; jinde se zablokovaný biom stane prázdnotou |
| `structures` | ne      | objekt [názvu struktury](11-reference.md#seznamy-hodnot) a booleanu | žádný         | Vanilla struktury: `true` ponechá každou zapnutou, `false` ji vypne                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `settings`   | ne      | objekt                                                              | žádný         | Nastavení, která šablona dává tomuto módu, například `oreWhitelist` nebo `pregenOnNewWorld`. `pregenRuns` se spustí, když pregen skončí, a `resetRuns`, když se provede reset. Každý přijímá id funkce, nebo objekt s `runs`, `script` nebo `scriptFile`, `args` a `include`, vše volitelné. Funkce běží první, pak skript, jak je uvedeno v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici); skript, který selže, se zapíše do logu a nic nezmění                        |
| `dimensions` | ne      | seznam id dimenzí                                                   | každá dimenze | Na které dimenze se vztahuje                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`   | ne      | seznam id módů nebo namespaců balíčků                               | žádný         | Šablona se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

Nastavení, které patří do `settings`, existuje jen tam: konfigurace pro ně žádný klíč nemá.

Která šablona je aktivní, rozhoduje volba konfigurace `worldTemplate`. Ponechána na `auto`, vyhrává balíček s nejvyšší prioritou, který nějakou dodává, ve stejném pořadí, jaké se drží u všeho ostatního; když šablonu dodává více balíčků, log pojmenuje všechny i tu, která platí, protože ostatní nedělají nic, včetně nastavení. Uvedení názvu šablony tam ji vybere přímo. Pět jich je vestavěných a lze je tak pojmenovat: `void`, `vanilla` (oceány, řeky, pláže, houboviště, bažiny a kopce zůstanou herní, všude jinde pláně), `ocean` (řeky a pláže zůstanou, všude jinde oceán), `plains` a `desert`. `auto` nikdy nevybere vestavěnou.

**Jeden biom může stavět jinak.** Objekt `biomes` uvnitř `settings` drží vlastní nastavení vesnic pro pojmenovaný biom, takže pouštní vesnice klade pískovcové ulice tam, kde pláňová klade beton, aniž by každá byla samostatný balíček. Biom pojmenuj jeho id, `minecraft:desert`, jedním ze slov typů, která tento mód mapuje na tagy biomů (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` a další), nebo vypsaným tagem, `#minecraft:is_forest`; přesné id se posuzuje před typy, takže obecné pravidlo lze pro jeden biom přepsat. Cokoli, co v sekci není pojmenováno, se vrací k obyčejnému nastavení nad ní.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Odpovídá tomu každé nastavení bloku, které bere cesta, most, železnice, metro, stanice nebo kanalizace, a syntaxe vážené směsi funguje uvnitř sekce stejně jako vně. Biom se čte při stavbě kusu a bloky se berou znovu všude, kde země mění biom, takže cesta nebo železnice vedoucí z pouště mění materiál přímo na hranici. Řádek v logu při načtení světa říká, kolik sekcí balíček dodal, a pojmenuje je, a se zapnutým laděním každý biom říká, kterou sekci vzal, nebo že nevzal žádnou a čemu by odpovídal.

## Herní pravidla

*svět*

`<namespace>/gamerules/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

Každý klíč je id světa, kterému pravidla patří, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, vlastní id balíčku nebo to, co používá nějaký mód; čísla z 1.12.2 `0`, `-1` a `1` se stále berou jako vanilla trojice. Hodnoty jsou řetězce, jako v příkazu `/gamerule`, takže `"false"` a ne `false`. Uplatňují se na nové světy. Pravidlo, které soubor vynechá, hraje v tom světě s herní výchozí hodnotou, ne s hodnotou, kterou používá zbytek uložení, a klient s balíčkem čte stejná pravidla. Soubor dimenze nese tatáž pravidla místo toho v bloku `gameRules`, který se vždy uplatní jen na ten svět. Pravidlo změněné ve hře, příkazem `/gamerule` operátora nebo jiným modem, se uloží se světem a po restartu platí místo hodnoty z balíčku; jeho vrácení na hodnotu z balíčku uloženou změnu zruší.

## Biomy

*svět*

`<namespace>/biomes/*.json`

Cesta k souboru je registrační název biomu, takže `mypack/biomes/ruby_forest.json` zaregistruje `mypack:ruby_forest`. `name` je jen to, co se ukazuje hráči, a `biome.mypack.ruby_forest` v souborech lang to říká v každém jazyce.

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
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
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### Biom

*biomy*

| Klíč        | Povinné | Hodnota                               | Výchozí            | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------- | ------- | ------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | ne      | řetězec                               | název souboru      | Název zobrazený hráči                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `types`     | ne      | seznam typů biomů                     | odhadnuto          | Zapíše biom do tagů, za které tato slova typů stojí, například `forest`, `cold`, `wet` nebo `nether`, aby ho našly jiné módy. Pokud chybí, typy se odhadnou z biomu tak, jak je odhadovala hra: `forest` nebo `jungle` ze tří stromů a více, jinak `plains`, `hot`, `cold`, `wet` a `dry` z teploty a srážek, `sparse` nebo `dense` z počtu stromů, `snowy` ze `snow` a `sandy`, `mushroom` nebo `mesa` z písku, mycelia nebo terakoty na zemi |
| `baseBiome` | ne      | název biomu                           | `minecraft:plains` | Existující biom, ze kterého se kopírují nastavení. Ten, který není biomem dodaným hrou nebo módem, se zaloguje a použijí se pláně                                                                                                                                                                                                                                                                                                              |
| `inherits`  | ne      | název souboru                         | žádný              | Vychází z jiného souboru biomu a pak přepíše, co se liší; vanilkový biom se kopíruje přes `baseBiome`                                                                                                                                                                                                                                                                                                                                          |
| `requires`  | ne      | seznam id módů nebo namespaců balíčků | žádný              | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                              |

Biom je v této verzi položka datového balíčku, kterou za tebe zapíše pod `worldgen/biome/`, a terén pod ním patří nastavením šumu, ne biomu, a proto zde není žádné `baseHeight` ani `heightVariation`: tvar krajiny vzniká tím, kam biom klima umístí, jako u herních. `id` z 1.12.2 se přečte a ignoruje.

### Podnebí

*biomy*

| Klíč          | Povinné | Hodnota                 | Výchozí | Co dělá                                                                                                                                                                |
| ------------- | ------- | ----------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | ne      | desetinné číslo         | `0.5`   | Pod 0.15 sněží, nad 1.0 je pouštní žár                                                                                                                                 |
| `rainfall`    | ne      | desetinné číslo, 0 až 1 | `0.5`   | Jak je vlhký                                                                                                                                                           |
| `rain`        | ne      | boolean                 | `true`  | Zda se počasí vůbec děje. `true`: ano. `false`: ne                                                                                                                     |
| `snow`        | ne      | boolean                 | `false` | Zda déšť padá jako sníh. `true`: sníh padá jen tam, kde je teplota pod 0.15, a toto teplotu nemění, takže teplejší biom stále prší. `false`: déšť zůstává dešťem všude |

### Povrch a barvy

*biomy*

| Klíč           | Povinné | Hodnota             | Výchozí        | Co dělá                                                                                                   |
| -------------- | ------- | ------------------- | -------------- | --------------------------------------------------------------------------------------------------------- |
| `topBlock`     | ne      | název bloku         | tráva          | Povrchový blok                                                                                            |
| `fillerBlock`  | ne      | název bloku         | hlína          | Těsně pod povrchem                                                                                        |
| `stoneBlock`   | ne      | název bloku         | kámen          | Většina země                                                                                              |
| `skyStone`     | ne      | název bloku         | jako ve světě  | Blok nebeské země v tomto biomu, místo `skyStone` světa. Použije se, jen když `skyStone` světa uvádí blok |
| `skyIslands`   | ne      | číslo, -1.0 až 1.0  | jako ve světě  | Jak ochotně se nebeská země v tomto biomu shromažďuje do ostrovů, místo `skyIslands` světa                |
| `skyThickness` | ne      | číslo, 0.0 až 8.0   | jako ve světě  | Jak pevné jsou nebeské ostrovy v tomto biomu, místo `skyThickness` světa                                  |
| `waterColor`   | ne      | hexadecimální barva | `FFFFFF`       | Odstín vody                                                                                               |
| `grassColor`   | ne      | hexadecimální barva | podle klimatu  | Odstín trávy, místo barvy, kterou by dala teplota a srážky                                                |
| `foliageColor` | ne      | hexadecimální barva | podle klimatu  | Odstín listí, stejným způsobem                                                                            |
| `snowColor`    | ne      | hexadecimální barva | jako v dimenzi | Odstín sněhu na zemi, přes `snowColor` dimenze                                                            |

### Výzdoba a spawnování

*biomy*

| Klíč                | Povinné | Hodnota                                                                                | Výchozí                 | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------- | ------- | -------------------------------------------------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | ne      | objekt                                                                                 | jako u základního biomu | Počty na chunk, které mění to, co základní biom už umisťuje. Čtené názvy jsou `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` a `waterlily`, plus přepínače `falls` (jezera a prameny), `pumpkins`, `desertwells`, `ice` (ledové hroty a ledové plochy), `fossils` a `rocks` (lesní balvany), kde jakákoli hodnota nad nulou ponechá vlastní četnost základního biomu a nula nebo méně prvek odebere, a `extratreechance`, procentní šance na jeden strom navíc, kde `0` odebere i strom navíc, o který základní biom losuje. Počet u druhu, který základní biom neumisťuje, nepřidá nic; pro to napiš položku worldgenu. Jakýkoli jiný název se zaloguje a ignoruje |
| `spawns`            | ne      | seznam objektů                                                                         | vanilla seznam          | Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `keepDefaultSpawns` | ne      | boolean                                                                                | `false`                 | `true`: ponechat vanilla seznam vedle tvého. `false`: použije se jen tvůj seznam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `spawnChance`       | ne      | desetinné číslo, pod 1                                                                 | `0.1`                   | Jak pravděpodobné je umístění další tlupy při prvním vytvoření země. Hra losuje dál, dokud uspívá, takže 1 se nikdy nezastaví a plní svět, dokud nedojde místo. Cokoli na 0.99 nebo výš se odmítne a použije se 0.99                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `spawnRates`        | ne      | objekt `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` a násobitele | žádný                   | Jak často se zde spawnují nepřátelské moby, místo globálních nastavení. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

Položka spawnu přijímá `entity` (povinné), `type` (`creature`, jedno z `monster`, `creature`, `ambient` nebo `water`, podtržítka v názvu jako `water_creature` jsou volitelná), `weight` (`10`), `min` (`1`) a `max` (`min`).

`spawnRates` se týká jen nepřátelských mobů a ničeho jiného. Přijímá čtyři klíče a žádné další: `surfaceDay` a `surfaceNight` pro místa, kde je vidět nebe, `undergroundDay` a `undergroundNight` pro místa, kde ne. Každý je násobitelem toho, jak často se smí nepřátelský mob objevit: `1` je běžná četnost, `0` je zastaví úplně, hodnota pod 1 některé pokusy utlumí a hodnota nad 1 pustí pokusy, které by hra jinak odmítla, takže `2` znamená dvakrát tolik. Vynechaný klíč znamená, že biom nerozhoduje, a použije se globální nastavení pro daný čas a místo. Cokoli jiného zde zapsaného není klíč a ignoruje se, takže četnost pojmenovaná podle typu tvora nedělá vůbec nic.

### Úprava existujícího biomu

*biomy*

Soubor biomu pojmenovaný podle existujícího biomu, například `minecraft/biomes/plains.json` pro `minecraft:plains`, nedefinuje nový biom. Změní ten, který existuje. Upravit lze jakýkoli existující biom, i z jiného módu. Soubor s názvem biomu z `minecraft` nebo z načteného módu, který ale neexistuje, se zaloguje a ignoruje.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Klíč         | Povinné | Hodnota        | Výchozí    | Co dělá                                                                                                                                                                                            |
| ------------ | ------- | -------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | ne      | seznam objektů | žádný      | Přidá položky do seznamů spawnu biomu. Co biom už spawnuje, zůstane, a `keepDefaultSpawns` zde nemá žádný účinek. Položka se zařadí do kategorie podle samotného mobu, bez ohledu na `type`        |
| `decoration` | ne      | objekt         | jako dosud | Platí jen `trees` a jen jako `0`, které odebere stromové prvky biomu. Jakákoli jiná hodnota se zaloguje a ignoruje. `pumpkins`, `desertwells`, `ice`, `fossils` a `rocks` patří jen k novému biomu |

Každý další klíč patří k novému biomu a zde se zaloguje a ignoruje.

### Kde se generuje

*biomy*

| Klíč          | Povinné | Hodnota                                    | Výchozí | Co dělá                                                                                                                                |
| ------------- | ------- | ------------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | ne      | objekt                                     | žádný   | Kde se generuje. Viz níže                                                                                                              |
| `villageType` | ne      | `oak`, `sandstone`, `acacia` nebo `spruce` | žádný   | Z čeho je postavena vesnice stojící zde: pláňová, pouštní, savanová nebo tajgová vesnice. Prázdné postaví pláňovou, jako by klíč nebyl |

| Klíč          | Povinné | Hodnota                                       | Výchozí | Co dělá                                                                                                                                                                                                                                                                               |
| ------------- | ------- | --------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | ne      | `icy`, `cool`, `medium`, `warm` nebo `desert` | žádný   | Do kterého klimatického pásma patří, stejných pět, podle kterých se rozdělují vlastní biomy světa. Pokud chybí, má `weight` 0 nebo uvádí klima, které zde není, biom se zaregistruje, ale nikdy se neumístí, ledaže si o něj řeknou `roles` šablony, `biome` dimenze nebo výškový pás |
| `weight`      | ne      | celé číslo                                    | `10`    | Jak často se vybírá proti sousedům v tom pásmu                                                                                                                                                                                                                                        |
| `villages`    | ne      | boolean                                       | `false` | `true`: smí se generovat vesnice. `false`: negenerují se                                                                                                                                                                                                                              |
| `strongholds` | ne      | boolean                                       | `false` | `true`: smí se generovat pevnosti. `false`: negenerují se                                                                                                                                                                                                                             |
| `playerSpawn` | ne      | boolean                                       | `false` | `true`: spawn světa smí být umístěn zde. `false`: nesmí                                                                                                                                                                                                                               |

### Výškové pásy

*biomy*

| Klíč        | Povinné | Hodnota            | Výchozí    | Co dělá                                                                                                                                                                                                              |
| ----------- | ------- | ------------------ | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | ne      | celé číslo         | žádný      | Nejnižší y, kde tento biom přebírá vládu jako 3D biom. Nastavení kterékoli výšky z biomu udělá pásmo: sloupec si mimo něj ponechá vlastní biom a uvnitř něj hlásí každá buňka světa 4 na 4 na 4 tento                |
| `maxHeight` | ne      | celé číslo         | žádný      | Nejvyšší y toho pásma                                                                                                                                                                                                |
| `replaces`  | ne      | seznam názvů biomů | každý biom | Omezí pásmo na sloupce, jejichž vlastní biom je zde pojmenován, takže alpské pásmo může ležet nad horami a nad ničím jiným. Vlastní biom sloupce je ten na jeho povrchu. Bez `minHeight` nebo `maxHeight` nedělá nic |

### Krátery

*biomy*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Objekt `craters` vtlačí do země kulaté mísy všude, kde tento biom leží, podobně jako je rozeklaný povrch Měsíce. Bez něj biom žádné krátery nemá. Krátery jsou součástí země, jak se poprvé vytvoří, rozmísťují se podle seedu světa a už existující země zůstává, jaká byla. Kráter je buď celý, nebo vůbec, nikdy není přeříznutý hranicí chunku: zda se kráter poblíž vesnice vytvoří, se rozhodne při prvním vytvoření kteréhokoli z jeho chunků a uloží se do savu, takže se s tím shodnou i všechny pozdější chunky, i po restartu. Fungují v každé dimenzi, v níž se biom objevuje, v overworldu, netheru, Endu i v plochém světě, ve vlastních dimenzích packu i ve vanilla, a nepotřebují žádný další mód.

O tom, zda kráter vznikne a jak je velký, rozhoduje biom ve středu kráteru, takže kráter u okraje biomu zasahuje kousek do sousedního biomu. Mísa se vykope od povrchu země dolů, uprostřed je nejhlubší a ke kraji prudce stoupá, a pak přes dno projde povrchový průchod země, takže dno dostane trávu, písek nebo kámen, které tam biom klade. Plochá dimenze žádné neklade, takže dnem je tam vrstva pod ním. Pod vodou nebo lávou se mísa naplní touto kapalinou. Kráter nikdy neprokope poslední pevný blok sloupce.

Kráter nikdy nevznikne do 12 bloků od vesnice, jejích budov, městských ulic, parcel a železničních spojů, včetně těch, které ještě musí položit, ani od [mapy struktur](07-generating-the-world.md#mapy-struktur), takže stojí na zemi, pro kterou byly naplánovány.

| Klíč        | Povinné | Hodnota                     | Výchozí | Co dělá                                                                                  |
| ----------- | ------- | --------------------------- | ------- | ---------------------------------------------------------------------------------------- |
| `chance`    | ne      | desetinné číslo, `0` až `1` | `0.1`   | S jakou pravděpodobností každý chunk obsahuje střed kráteru. `0` krátery vypne           |
| `minRadius` | ne      | celé číslo, `2` až `64`     | `8`     | Nejmenší poloměr kráteru v blocích                                                       |
| `maxRadius` | ne      | celé číslo, `2` až `64`     | `16`    | Největší, nikdy ne pod `minRadius`. Každý kráter si vybere poloměr rovnoměrně mezi oběma |
| `depth`     | ne      | celé číslo, `1` až `32`     | `6`     | Kolik bloků hluboko je střed mísy. Ke kraji se zmenšuje                                  |

### Teplota podle výšky

*biomy*

**Teplota podle výšky.** Biom s výškou chladne, což dává sníh na vrcholky hor a zastavuje déšť nad určitou čarou. Tři klíče `terrain` tuto křivku posouvají, což záleží u dimenze, jejíž země leží daleko nad výškou nebo pod výškou, kterou hra předpokládá. Ponechány nenastavené, zůstává herní křivka, takže balíček, který je nechá být, nic nemění.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| Klíč                           | Hodnota         | Výchozí    | Co dělá                                                                                                                          |
| ------------------------------ | --------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | celé číslo      | `80`       | Výška, od které se křivka měří. V ní nebo pod ní biom hlásí svou vlastní `temperature` beze změny                                |
| `biomeTemperatureHeightFactor` | desetinné číslo | `-0.00125` | O kolik se teplota mění na blok nad touto výškou, herních 0.05 na 40 bloků. Záporná s nadmořskou výškou chladne, kladná otepluje |
| `biomeTemperatureScaleMaxY`    | celé číslo      | žádný      | Výška, na které se křivka zastaví, aby svět vyšší než herní nechladl až ke stropu. Nenastaveno, křivka běží až na vrchol světa   |

## Dimenze

*svět*

`<namespace>/dimensions/*.json`

Cesta k souboru je id dimenze, takže `mypack/dimensions/verdant.json` je `mypack:verdant`, což je to, co pojmenují portál, brána, soubor herních pravidel i `/execute in`. V této verzi neexistuje číselné id a `id` nebo `suffix` z 1.12.2 se přečte a ignoruje.

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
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
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### Nejvyšší úroveň

*dimenze*

| Klíč         | Povinné | Hodnota                               | Výchozí | Co dělá                                                                                |
| ------------ | ------- | ------------------------------------- | ------- | -------------------------------------------------------------------------------------- |
| `inherits`   | ne      | název souboru                         | žádný   | Vychází z jiného souboru dimenze a pak přepíše, co se liší                             |
| `gameRules`  | ne      | objekt                                | žádný   | Pravidla, která platí jen zde                                                          |
| `darkDamage` | ne      | objekt                                | žádný   | Ubližuje hráčům stojícím ve tmě. Viz [Poškození ve tmě](#poškození-ve-tmě)             |
| `portal`     | ne      | objekt                                | žádný   | Rám, který tuto dimenzi otevírá. Viz [Otevření dimenze rámem](#otevření-dimenze-rámem) |
| `skyEvents`  | ne      | pole objektů                          | žádný   | Padající hvězdy a meteority. Viz [Události na obloze](#události-na-obloze)             |
| `requires`   | ne      | seznam id módů nebo namespaců balíčků | žádný   | Soubor se přeskočí, pokud nejsou přítomny všechny                                      |

Dimenze je v této verzi položka datového balíčku: typ dimenze a nastavení šumu se za tebe zapíšou pod namespace balíčku, takže vanilla klient se o ní dozví při připojení a cestuje tam jako do jakékoli jiné. Dimenze si drží vlastní složku uložení pod světem, pojmenovanou podle jejího id, a načítá se, dokud v ní někdo je nebo dokud `forceload` drží chunk.

### Existující dimenze

*dimenze*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Soubor na `minecraft/dimensions/overworld.json`, `the_nether.json` nebo `the_end.json`, nebo na id dimenze, kterou přidává jiný mód nebo datový balíček, například `othermod/dimensions/caverns.json`, změní tu dimenzi místo přidání nové. Každý klíč, který soubor píše, se tam uplatní, a každý klíč, který vynechá, ponechá dimenzi její vlastní chování, takže její data úrovně a chunky zůstanou, jaké jsou, a stávající uložení se dál načítá.

`terrain.type` vymění generátor, takže chunky vytvořené od té chvíle pocházejí z něj, a spolu s ním se uplatní `generatorOptions`, `structures` a blok `biomes`; bez `terrain.type` se tyto klíče vynechají a log to oznámí, protože biomy dimenze v této verzi patří jejímu generátoru. Klíče, které drží typ dimenze, například `hasSkyLight` nebo `ambientLight`, se zapíšou do vlastního typu dimenze. Dimenze z módu, která používá jeden ze sdílených herních typů nebo zapisuje svůj typ přímo, si typ ponechá, jaký je, a log to oznámí. Řádek `dimensions.existing` v souhrnu uvádí každý takto uplatněný soubor.

`sun` nebo `moon`, které nastavují jen `texture`, vymění obrázek na obloze dané dimenze a měsíc si ponechá své fáze. Nastavení `bodies`, `stars`, `sun.size` nebo `moon.size` nahradí celou oblohu [vlastní oblohou RDPL](#vykreslovač-oblohy).

### Blok `terrain`

*dimenze*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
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

| Klíč               | Povinné | Hodnota                                              | Výchozí           | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------ | ------- | ---------------------------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | ne      | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Který z herních generátorů ji staví, s jeho nastavením šumu zkopírovaným a změněným klíči níže                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `minHeight`        | ne      | celé číslo, násobek 16                               | podle typu        | Dno dimenze. Nižší než u typu vytvoří hluboký svět pod terénem, viz [Hluboký svět](#hluboký-svět)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `maxHeight`        | ne      | celé číslo, násobek 16                               | podle typu        | Blok nad jejím vrcholem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `generatorOptions` | ne      | objekt, text nebo seznam                             | žádný             | Pro `overworld` a ostatní objekt, nebo jeho text tak, jak ho psala 1.12.2, s `seaLevel`, `useLavaOceans`, `oceanFluid` (libovolné id tekutiny, třeba `minecraft:lava` nebo tekutina z balíčku jako `mypack:molten_ruby`, jejíž blok tvoří výplň oceánů a řek pod hladinou moře; má přednost před `useLavaOceans` a nenačtená tekutina se zapíše do logu a rozhodne `useLavaOceans`) a `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` a `useMansions` nastavenými na false, aby se z této dimenze vynechaly, a klíče tvaru terénu `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` a `biomeScaleOffset`, které tvarují zemi této dimenze tak, jak je popisuje nastavení Overworldu. Klíče rud, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` a `<ore>MaxHeight` pro coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite a andesite a `lapisSize`, `lapisCount`, `lapisCenterHeight` a `lapisSpread`, a `dungeonChance`, `lavaLakeChance`, `waterLakeChance` a `useWaterLakes` umisťují rudy, kobky a jezera této dimenze tak, jak je popisuje nastavení Overworldu, jen v této dimenzi; `biomeSize` a `riverSize` platí pro celý svět a čtou se jen z nastavení Overworldu. Pro `flat` vrstvy odspodu nahoru jako `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, což je i výchozí země, nebo text superflat z 1.12.2, jehož číslo biomu nastaví biom a jehož názvy `decoration`, `lava_lake` a struktur se čtou tak, jak je čte `generatorOptions` Overworldu |
| `structures`       | ne      | boolean                                              | `true`            | Zda se generují vanilla struktury. `true`: generují se. `false`: negenerují se                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `fillBlock`        | ne      | název bloku                                          | `minecraft:stone` | Pro `cave` hornina, z níž je svět tvořen. Vanilla rudy nahrazují jen kámen, takže jiný blok žádné nedostane                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `seaLevel`         | ne      | celé číslo, 0 až 255                                 | `32`              | Pro `cave` je každý otevřený prostor pod touto výškou mořem. `0` žádné moře nenechá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seaFluid`         | ne      | název tekutiny                                       | `minecraft:water` | Pro `cave` tekutina, z níž je moře tvořeno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `dungeonAttempts`  | ne      | celé číslo, 0 nebo více                              | `0`               | Pro `cave` kolikrát na chunk se zkusí vanilla kobka. Většina pokusů žádnou místnost nenajde a nic nepostaví; v Overworldu se zkouší `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

`cave` staví uzavřený svět vysoký 256 bloků: bedrock uzavírá podlahu a strop, každý v tloušťce od jednoho do pěti bloků, náhodně, a všechno mezi nimi je `fillBlock`, otevřené jeskyněmi a tunely samotné RDPL. `generatorOptions` pro něj nic nedělá a na moderních verzích této řady nedělají nic ani `minHeight` a `maxHeight`. Je-li `structures` nastaveno na `true`, skrz horninu procházejí šachty.

### Blok `biomes`

*dimenze*

| Klíč        | Povinné       | Hodnota                                               | Výchozí            | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------- | ------------- | ----------------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | ne            | `inherit`, `single`, `list`                           | `inherit`          | `inherit` používá vlastní mapu biomů Overworldu bez ohledu na typ terénu, takže dimenze `nether` nebo `end` dostane biomy Overworldu na své vlastní zemi; `single` používá všude jeden biom, `list` rozloží biomy z `biomeList` po dimenzi na každém typu terénu, včetně `flat`, `nether` a `end`. Jinak dimenze `flat` drží jeden biom, ten z `single` nebo ten z textu superflat                                                                                                                   |
| `biome`     | když `single` | název biomu                                           | `minecraft:plains` | Který biom to je                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `biomeList` | když `list`   | seznam názvů biomů nebo objektů `{"biome", "weight"}` | žádný              | Jediné biomy, které `list` používá. Každá oblast má asi 256 bloků napříč se zaoblenými, nepravidelnými hranicemi a z jednoho z uvedených biomů si podle semene světa náhodně vezme jeden v poměru jeho `weight` (10 pro prostý název, jako u definice biomu), takže při stejných vahách je každý biom zhruba stejně běžný jako ten další; kterýkoli může sousedit s kterýmkoli. Název, který není zaregistrovaný biom, se zaloguje a vynechá; když nezbyde žádný, dimenze použije `minecraft:plains` |

### Blok `sky`

*dimenze*

| Klíč               | Povinné | Hodnota                           | Výchozí | Co dělá                                                                                                                                                                                                                                              |
| ------------------ | ------- | --------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | ne      | boolean                           | `true`  | Zda do ní proniká denní světlo. `true`: ano. `false`: ne                                                                                                                                                                                             |
| `surfaceWorld`     | ne      | boolean                           | `true`  | Zda se mapy a kompasy chovají jako v Overworldu. `true`: ano. `false`: ne                                                                                                                                                                            |
| `respawn`          | ne      | boolean                           | `true`  | Zda se zde hráči znovu objevují. `true`: ano. `false`: ne                                                                                                                                                                                            |
| `respawnDimension` | ne      | id dimenze                        | žádný   | Kde se místo toho znovu objevují                                                                                                                                                                                                                     |
| `spawning`         | ne      | boolean                           | `true`  | Zda se spawnují moby. `true`: ano. `false` zastaví každý spawn, včetně líhní, ať skupina `spawning` říká cokoli                                                                                                                                      |
| `nether`           | ne      | boolean                           | `false` | `true`: pro portály a stropy se bere jako nether. `false`: ne                                                                                                                                                                                        |
| `beds`             | ne      | boolean                           | `true`  | `true`: postele fungují normálně. `false`: postele explodují                                                                                                                                                                                         |
| `waterVaporizes`   | ne      | boolean                           | `false` | `true`: umístěná voda se vypaří: kbelíky a dispenzery vytvoří páru místo vody, rozbitý nebo roztavený led nezanechá nic a láva teče jako v Netheru. Voda, která už ve světě je nebo ji vytvořil terén, zůstává. `false`: umístěná voda zůstane vodou |
| `cloudHeight`      | ne      | celé číslo                        | `128`   | Kde leží mraky. Nastavení `cloudHeight` uvádějící tuto dimenzi, nebo holé, nad ním vyhrává                                                                                                                                                           |
| `cloudColor`       | ne      | hexadecimální barva               | žádný   | Odstín mraků                                                                                                                                                                                                                                         |
| `cloudSpeed`       | ne      | desetinné číslo                   | `1.0`   | Jak rychle mraky plují. `0` je drží na místě, záporná hodnota je obrací                                                                                                                                                                              |
| `cloudLayers`      | ne      | seznam objektů                    | žádný   | Několik vrstev mraků. Viz [Mlha, světlo, mraky a žár](#mlha-světlo-mraky-a-žár)                                                                                                                                                                      |
| `groundLevel`      | ne      | celé číslo                        | `63`    | Hladina moře, používaná pro obzor, pro hledání spawnu a pro místo, kde dopadne příchod bránou nebo pád nad prázdnotou                                                                                                                                |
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

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` obarvuje slunce a `sun.auraColor` kolem něj rozlévá měkkou záři, sluneční závoj. Obojí slábne s deštěm a `sunBrightness` stejně jako samo slunce. Funguje ve vanilla obloze [existující dimenze](#existující-dimenze) stejně jako ve vlastní obloze RDPL a [časové okno](#blok-time) je může na část dne změnit. Těleso, které má být hvězdou, dostane stejnou záři a čáry jako slunce.

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/planet.png", "angle": 60, "tilt": 20, "roll": 30, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/station.png", "angle": 120, "tilt": -10, "gate": "research_mars" }
    ]
  }
}
```

`tilt`, `roll` a `spin` natáčejí slunce, měsíc i tělesa. `tilt` posouvá slunce nebo měsíc stranou od jejich dráhy stejně jako `bodies[].tilt` u tělesa. `roll` otáčí obrázek kolem jeho středu a `spin` ho otáčí dál, takže obrázek putuje po své dráze pod tímto úhlem. `spin` počítá herní tiky, 20 za sekundu, takže ho spánek ani `/time` neposunou skokem. Hvězdy zůstávají skryté za otočeným obrázkem. Klíče měsíce se vynechají, je-li zadáno `bodies`.

Těleso může počkat na výzkum. Dej mu `gate`, název [brány](#brány), a zůstane mimo oblohu hráče, dokud pro něj tato brána není otevřená. Brána nepotřebuje `dimension`. Seznam, který dá prostředí, nahradí seznam dimenze i s branami.

| Klíč                   | Povinné | Hodnota                            | Výchozí          | Co dělá                                                                                                                                                                                                                                                              |
| ---------------------- | ------- | ---------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | ne      | cesta k textuře                    | vanilla slunce   | Obrázek slunce                                                                                                                                                                                                                                                       |
| `sun.size`             | ne      | desetinné číslo                    | `30`             | Polovina šířky slunce ze vzdálenosti 100. `0` ho skryje                                                                                                                                                                                                              |
| `sun.color`            | ne      | hexadecimální barva                | bílá             | Odstín slunce                                                                                                                                                                                                                                                        |
| `sun.gate`             | ne      | název brány                        | žádný            | Skryje slunce každému hráči, dokud pro něj tato brána není otevřená. Název, který žádná brána nemá, slunce ukáže a zaloguje chybu                                                                                                                                    |
| `sun.auraColor`        | ne      | hexadecimální barva                | žádná            | Barva záře kolem slunce. Bez ní žádná záře není                                                                                                                                                                                                                      |
| `sun.auraSize`         | ne      | desetinné číslo                    | `1.5`            | Poloměr záře jako násobek poloviční šířky slunce, takže `8` ji udělá osmkrát širší než slunce. `0` záři skryje                                                                                                                                                       |
| `sun.auraHorizon`      | ne      | desetinné číslo, stupně            | `0`              | `0` nechává záři celý den na plnou sílu. Nad `0` slábne s výškou slunce: u obzoru je plná, v tolika stupních nad ním zmizí                                                                                                                                           |
| `sun.lineCount`        | ne      | celé číslo, 0 až 64                | `0`              | Počet tenkých čar vycházejících ze slunce, rovnoměrně rozmístěných od středů jeho hran. `8` dá jednu čáru z každého rohu a z každého středu hrany. `0` nenakreslí žádnou                                                                                             |
| `sun.lineStart`        | ne      | desetinné číslo, 0 až 1000         | `0.25`           | Kde čáry začínají, jako násobek `sun.size`, měřeno k okraji čtverce. `0.25` je viditelný okraj vanilla textury slunce, `1` celý okraj čtyřúhelníku textury                                                                                                           |
| `sun.lineLength`       | ne      | desetinné číslo, 0 až 1000         | `3`              | Jak daleko každá čára sahá za svůj začátek, jako násobek `sun.size`. Na konci čára zeslábne do ztracena. Čáry sledují náklon a otáčení slunce a v dešti slábnou, ale u obzoru neslábnou, takže dlouhé čáry mohou vystoupit nad obzor, i když je slunce těsně pod ním |
| `sun.lineWidth`        | ne      | desetinné číslo, 0 až 10           | `0.02`           | Plná šířka čáry jako zlomek `sun.size`                                                                                                                                                                                                                               |
| `sun.lineColor`        | ne      | hexadecimální barva                | `#40C0C0C0`      | Barva čar. 8 číslic je ARGB, 6 číslic znamená plnou nepruhlednost. Alfa určuje sílu na začátku čáry                                                                                                                                                                  |
| `sun.tilt`             | ne      | desetinné číslo, stupně            | `0`              | Jak daleko leží slunce stranou od své dráhy, na sever nebo na jih, jako `bodies[].tilt` u tělesa                                                                                                                                                                     |
| `sun.roll`             | ne      | desetinné číslo, stupně            | `0`              | Otáčí obrázkem slunce kolem jeho středu po směru hodinových ručiček                                                                                                                                                                                                  |
| `sun.spin`             | ne      | desetinné číslo, stupně za sekundu | `0`              | Obrázek dál otáčí, přičítá se k `roll`. Záporná hodnota ho otáčí na druhou stranu                                                                                                                                                                                    |
| `sun.flip`             | ne      | `horizontal`, `vertical`, `both`   | žádný            | Zrcadlí obrázek zleva doprava, shora dolů, nebo obojí. Na velikosti písmen nezáleží. Neznámá hodnota se zapíše do logu a obrázek zůstane nezrcadlený                                                                                                                 |
| `moon.texture`         | ne      | cesta k textuře                    | vanilla měsíc    | List osmi fází měsíce, čtyři vedle sebe a dvě pod sebou. Bez něj se kreslí vanilla měsíc                                                                                                                                                                             |
| `moon.size`            | ne      | desetinné číslo                    | `20`             | Polovina šířky měsíce ze vzdálenosti 100. `0` ho skryje. S `bodies` se vynechá                                                                                                                                                                                       |
| `moon.tilt`            | ne      | desetinné číslo, stupně            | `0`              | Jak daleko leží vanilkový měsíc stranou od své dráhy, jako `sun.tilt`. S `bodies` se vynechává                                                                                                                                                                       |
| `moon.roll`            | ne      | desetinné číslo, stupně            | `0`              | Otáčí obrázkem měsíce kolem jeho středu po směru hodinových ručiček. S `bodies` se vynechává                                                                                                                                                                         |
| `moon.spin`            | ne      | desetinné číslo, stupně za sekundu | `0`              | Obrázek měsíce dál otáčí, jako `sun.spin`. S `bodies` se vynechává                                                                                                                                                                                                   |
| `moon.flip`            | ne      | `horizontal`, `vertical`, `both`   | žádný            | Zrcadlí obrázek zleva doprava, shora dolů, nebo obojí. Na velikosti písmen nezáleží. Neznámá hodnota se zapíše do logu a obrázek zůstane nezrcadlený. Vynecháno s `bodies`                                                                                           |
| `bodies[].texture`     | ano     | cesta k textuře                    |                  | Obrázek tělesa                                                                                                                                                                                                                                                       |
| `bodies[].size`        | ne      | desetinné číslo                    | `20`             | Polovina jeho šířky ze vzdálenosti 100. Vanilla měsíc má `20`                                                                                                                                                                                                        |
| `bodies[].angle`       | ne      | desetinné číslo, stupně            | `180`            | Jak daleko po dráze slunce leží za sluncem. `180` je místo vanilla měsíce. Při `followsTime` nastaveném na `false` se měří od bodu přímo nad hlavou, takže `0` je zenit a `90` horizont                                                                              |
| `bodies[].tilt`        | ne      | desetinné číslo, stupně            | `0`              | Jak daleko leží od dráhy slunce, na sever nebo na jih                                                                                                                                                                                                                |
| `bodies[].followsTime` | ne      | boolean                            | `true`           | `true`: otáčí se se sluncem. `false`: visí nehybně na obloze, místo aby se otáčelo se sluncem                                                                                                                                                                        |
| `bodies[].gate`        | ne      | název brány                        | žádný            | Skryje těleso každému hráči, dokud je pro něj tato brána otevřená. Název, který žádná brána nemá, zobrazí těleso a zaznamená chybu                                                                                                                                   |
| `bodies[].brightness`  | ne      | desetinné číslo, 0 až 1            | `moonBrightness` | Jak jasně se toto těleso kreslí, namísto `moonBrightness`, a nenásobí se jím. Pokud není uvedeno, těleso použije `moonBrightness`                                                                                                                                    |
| `bodies[].auraColor`   | ne      | hexadecimální barva                | žádná            | Barva záře kolem tělesa, jako [`sun.auraColor`](#vykreslovač-oblohy). Bez ní žádná záře není                                                                                                                                                                         |
| `bodies[].auraSize`    | ne      | desetinné číslo                    | `1.5`            | Poloměr záře jako násobek `bodies[].size`, jako `sun.auraSize`. `0` ji skryje. Bez `bodies[].auraColor` nemá účinek                                                                                                                                                  |
| `bodies[].auraHorizon` | ne      | desetinné číslo, stupně            | `0`              | Když je nastaveno, záře slábne s výškou tělesa, jako `sun.auraHorizon`. `0` nechá záři stálou                                                                                                                                                                        |
| `bodies[].lineCount`   | ne      | celé číslo, 0 až 64                | `0`              | Počet tenkých čar vycházejících z tělesa, jako `sun.lineCount`. `0` nekreslí žádnou                                                                                                                                                                                  |
| `bodies[].lineStart`   | ne      | desetinné číslo, 0 až 1000         | `0.25`           | Kde čáry začínají, jako násobek `bodies[].size`, jako `sun.lineStart`                                                                                                                                                                                                |
| `bodies[].lineLength`  | ne      | desetinné číslo, 0 až 1000         | `3`              | Jak daleko každá čára sahá za svůj začátek, jako násobek `bodies[].size`, jako `sun.lineLength`. Na konci čára zeslábne do ztracena                                                                                                                                  |
| `bodies[].lineWidth`   | ne      | desetinné číslo, 0 až 10           | `0.02`           | Plná šířka čáry jako zlomek `bodies[].size`, jako `sun.lineWidth`                                                                                                                                                                                                    |
| `bodies[].lineColor`   | ne      | hexadecimální barva                | `#40C0C0C0`      | Barva čar, jako `sun.lineColor`. 8 číslic je ARGB, 6 číslic znamená plnou nepruhlednost                                                                                                                                                                              |
| `bodies[].roll`        | ne      | desetinné číslo, stupně            | `0`              | Otáčí jeho obrázkem kolem jeho středu po směru hodinových ručiček. Prstenec z `body` zůstává, jak je                                                                                                                                                                 |
| `bodies[].spin`        | ne      | desetinné číslo, stupně za sekundu | `0`              | Obrázek dál otáčí, přičítá se k `roll`. Záporná hodnota ho otáčí na druhou stranu                                                                                                                                                                                    |
| `bodies[].flip`        | ne      | `horizontal`, `vertical`, `both`   | žádný            | Zrcadlí obrázek zleva doprava, shora dolů, nebo obojí. Na velikosti písmen nezáleží. Neznámá hodnota se zapíše do logu a obrázek zůstane nezrcadlený                                                                                                                 |
| `stars.count`          | ne      | celé číslo                         | `1500`           | Kolik je hvězd                                                                                                                                                                                                                                                       |
| `stars.size`           | ne      | desetinné číslo                    | `0.15`           | Nejmenší hvězda; největší je o dvě třetiny větší                                                                                                                                                                                                                     |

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

`fogDimsSky` nechá hustou mlhu skrýt oblohu. Slunce, měsíc, tělesa a hvězdy [vlastní oblohy](#vykreslovač-oblohy) a [skybox a polární záře](#skybox-polární-záře-a-duha) blednou o `fogDimsSky` násobené hustotou mlhy platnou v daný okamžik, včetně [časového okna](#blok-time), a skybox při blednutí přebírá barvu mlhy. Duha s ním nebledne.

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

| Klíč                 | Povinné | Hodnota                            | Výchozí                          | Co dělá                                                                     |
| -------------------- | ------- | ---------------------------------- | -------------------------------- | --------------------------------------------------------------------------- |
| `darkness.mode`      | ne      | řetězec                            | `full`                           | `full`, `block` nebo `moon`, viz výše                                       |
| `darkness.moonLight` | ne      | seznam 5 desetinných čísel, 0 až 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | V režimu `moon` noční světlo oblohy při 0, 25, 50, 75 a 100 % Měsíce        |
| `darkness.grayNight` | ne      | boolean                            | `false`                          | `true`: šedé noční světlo oblohy v režimech `block` a `moon`. `false`: není |
| `darkness.endGlow`   | ne      | boolean                            | `true`                           | `true`: v Endu ponechá rovnoměrnou záři. `false`: ji odstraní               |
| `darkness.gamma`     | ne      | desetinné číslo, 0 až 1            | žádný                            | Uzamkne nastavení jasu v této dimenzi                                       |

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
    "birchTint": "#C0D060"
  }
}
```

`birchTint` násobí barvu březového listí samostatně. Pokud chybí, březové listí bere `foliageTint` jako všechno ostatní listí.

`grassTint` násobí barvu trávy, vysoké trávy, kapradin a cukrové třtiny a `foliageTint` barvu listí a lián. Vlastní barva biomu stále prosvítá a oba klíče fungují uvnitř `sky` prostředí, čímž roční období mění rostliny. Předměty v ruce a v nabídkách si své barvy ponechají.

`snowColor` zabarvuje vrstvy sněhu a sněhové bloky na zemi. Vlastní `snowColor` biomu vítězí nad dimenzí a barvy se na hranicích biomů prolínají jako u trávy.

`waterFogColor` a `lavaFogColor` nahrazují barvu mlhy, kterou kamera vidí pod vodou nebo v lávě. Noc, hloubka a noční vidění ji stále ztmavují nebo zesvětlují stejně jako vanilla barvu.

V této verzi `waterFogColor` přepisuje `water_fog_color`, které nese každý biom ve svých `effects`, všude v dimenzi. Kde není nastaveno, `water_fog_color` z vanilla JSON biomu funguje jako obvykle.

`starColor` zabarvuje hvězdy, ve vanilla obloze i ve vlastní z části [Vykreslovač oblohy](#vykreslovač-oblohy). `starTwinkle` je rozblikává: hvězdy se dělí do osmi skupin, z nichž každá tmavne a jasní vlastním tempem, a hodnota udává, jak hluboko ztmavnou, takže při `1` skupina ve svém nejnižším bodě úplně zhasne.

`lightningColor` zabarvuje blesky.

| Klíč             | Povinné | Hodnota                               | Výchozí       | Co dělá                                                                                              |
| ---------------- | ------- | ------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------- |
| `snowColor`      | ne      | hexadecimální barva                   | bílá          | Odstín vrstev sněhu a sněhových bloků                                                                |
| `waterFogColor`  | ne      | hexadecimální barva                   | jako u biomu  | Barva mlhy pod vodou                                                                                 |
| `lavaFogColor`   | ne      | hexadecimální barva                   | `991A00`      | Barva mlhy v lávě                                                                                    |
| `starColor`      | ne      | hexadecimální barva                   | bílá          | Odstín hvězd                                                                                         |
| `starTwinkle`    | ne      | desetinné číslo, 0 až 1               | `0.0`         | Jak hluboko hvězdy při blikání ztmavnou. `0` je drží klidné                                          |
| `grassTint`      | ne      | hexadecimální barva                   | bílá          | Vynásobí barvu trávy, vysoké trávy, kapradin a cukrové třtiny                                        |
| `foliageTint`    | ne      | hexadecimální barva                   | bílá          | Vynásobí barvu listí a lián                                                                          |
| `birchTint`      | ne      | hexadecimální barva                   | `foliageTint` | Vynásobí barvu březového listí                                                                       |
| `tintMode`       | ne      | `multiply`, `overlay` nebo `absolute` | `multiply`    | Jak se tři odstíny rostlin setkají s vlastní barvou rostliny: vynásobí se, překryjí, nebo ji nahradí |
| `lightningColor` | ne      | hexadecimální barva                   | `737380`      | Odstín blesku                                                                                        |

### Skybox, polární záře a duha

*dimenze*

Tyto klíče leží také v bloku `sky` a také se kreslí jen na klientu.

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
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

`skybox` namaluje na oblohu tvoje vlastní obrázky, za záři východu, slunce, měsíc a hvězdy. Zadej všech šest stěn krychle jako plné cesty k texturám, rozložené tak, jak se krychle rozkládá: `up` navazuje na horní okraj `north`, `down` na jeho dolní okraj, `west` leží vlevo od něj a `east` vpravo, s `south` za `east`. Nebo zadej samotné `panorama`, jeden obrázek 2:1 omotaný kolem celé oblohy: jeho levý okraj směřuje na sever a běží po směru hodinových ručiček přes východ, jih a západ, jeho horní řádek je přímo nahoru a dolní přímo dolů. Skybox, kterému chybí stěna a nemá panorama, se vynechá a do logu přijde chyba.

`aurora` zavěsí zářivé závěsy nízko nad severní oblohu v noci. Pomalu se vlní, se západem slunce se objevují a ve dne i v dešti zmizí. `color` je barva u jejich paty a `topColor` ta, do které nahoře přecházejí.

`rainbow` ukáže duhu naproti slunci, jakmile ve dne přestane pršet. Mizí během dvou minut po skončení deště a nový příval ji smaže.

Skybox, polární záře a duha mohou každá počkat na výzkum, stejně jako [těleso](#vykreslovač-oblohy). Každému dej `gate`, název [brány](#brány), a zobrazí se, až bude tato brána pro hráče otevřená. U duhy napiš místo `true` objekt.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Žádný vanilla klíč nedává dimenzi vlastní obrázky oblohy, polární záři ani duhu, takže tyto fungují stejně na každé verzi.

`skybox.yaw` otáčí skyboxem po směru hodinových ručiček při pohledu shora, `skybox.pitch` ho naklání kolem osy východ–západ, `skybox.roll` kolem osy sever–jih a `skybox.spin` ho dál otáčí kolem jeho vlastního pólu, po `pitch` a `roll`, ve stupních za sekundu herního času; kladná hodnota ho otáčí po směru hodinových ručiček při pohledu shora, stejně jako `yaw`. S `skybox.followsTime` nastaveným na `true` se během dne otáčí spolu s hvězdami. `aurora.yaw` otáčí závoje po směru hodinových ručiček při pohledu shora. Duha, červánky a hvězdy se neotáčejí.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Klíč                 | Povinné | Hodnota                            | Výchozí  | Co dělá                                                                                                                                                                                        |
| -------------------- | ------- | ---------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | ne      | cesta k textuře                    | žádný    | Jedna stěna krychle: `up`, `down`, `north`, `east`, `south` nebo `west`. Zadej všech šest                                                                                                      |
| `skybox.panorama`    | ne      | cesta k textuře                    | žádný    | Jeden obrázek omotaný kolem celé oblohy, použitý místo stěn                                                                                                                                    |
| `skybox.yaw`         | ne      | desetinné číslo, stupně            | `0`      | Otáčí skyboxem po směru hodinových ručiček při pohledu shora                                                                                                                                   |
| `skybox.pitch`       | ne      | desetinné číslo, stupně            | `0`      | Naklání skybox kolem osy východ–západ                                                                                                                                                          |
| `skybox.roll`        | ne      | desetinné číslo, stupně            | `0`      | Naklání skybox kolem osy sever–jih                                                                                                                                                             |
| `skybox.spin`        | ne      | desetinné číslo, stupně za sekundu | `0`      | Skybox dál otáčí kolem jeho vlastního pólu, po `pitch` a `roll`, ve stupních za sekundu herního času; kladná hodnota ho otáčí po směru hodinových ručiček při pohledu shora, stejně jako `yaw` |
| `skybox.flip`        | ne      | `horizontal`, `vertical`, `both`   | žádný    | Zrcadlí každou stěnu i panorama zleva doprava, shora dolů, nebo obojí. Na velikosti písmen nezáleží. Neznámá hodnota se zapíše do logu a obrázek zůstane nezrcadlený                           |
| `skybox.followsTime` | ne      | boolean                            | `false`  | `true`: skybox se během dne otáčí spolu s hvězdami. `false`: neotáčí se                                                                                                                        |
| `aurora.color`       | ne      | hexadecimální barva                | `40FF90` | Barva u paty závěsů                                                                                                                                                                            |
| `aurora.topColor`    | ne      | hexadecimální barva                | `8040FF` | Barva nahoře, kde závěsy mizí                                                                                                                                                                  |
| `aurora.yaw`         | ne      | desetinné číslo, stupně            | `0`      | Otáčí závoje po směru hodinových ručiček při pohledu shora. `0` je sever                                                                                                                       |
| `rainbow`            | ne      | boolean nebo objekt                | `false`  | `true` nebo objekt: zobrazí duhu po dešti. `false`: žádná duha se nezobrazí                                                                                                                    |
| `skybox.gate`        | ne      | název brány                        | žádný    | Skryje skybox každému hráči, dokud pro něj tato brána není otevřená. Název, který žádná brána nemá, ho zobrazí a zaloguje chybu                                                                |
| `aurora.gate`        | ne      | název brány                        | žádný    | Totéž pro polární záři                                                                                                                                                                         |
| `rainbow.gate`       | ne      | název brány                        | žádný    | Totéž pro duhu                                                                                                                                                                                 |

### Blok `physics`

*dimenze*

| Klíč           | Povinné | Hodnota                | Výchozí         | Co dělá                                                            |
| -------------- | ------- | ---------------------- | --------------- | ------------------------------------------------------------------ |
| `gravity`      | ne      | desetinné číslo, nad 0 | `1.0`           | Zrychlení pádu zde, jako násobitel vanilly. `0.17` odpovídá měsíci |
| `fallDamage`   | ne      | desetinné číslo, nad 0 | `1.0`           | Poškození pádem zde, jako násobitel                                |
| `arrowGravity` | ne      | desetinné číslo, nad 0 | podle `gravity` | Jak rychle zde šípy klesají, jako násobitel                        |

Jsou to tytéž násobitele jako klíče šablony světa `worldGravity` a `worldFallDamage`, nastavené na dimenzi. Řádek `dimension=value` šablony světa pro tuto dimenzi stále vítězí; holá hodnota šablony světa se vztahuje jen na dimenze, které nenastavují nic vlastního.

### Poškození ve tmě

*dimenze*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Hráč stojící tam, kde je světlo na úrovni `brightness` nebo nižší, dostává `damage` každých `interval` ticků. Hráči v kreativním režimu nebo režimu diváka zůstávají nedotčeni a nikdo nezůstává nedotčen, je-li nainstalován mod Grue. Grue místo toho loví ve tmě; přidejte id dimenze do vlastního seznamu dimenzí Grue. `brightness` je světlo, v němž hráč stojí, od 0 do 1: při `ambientLight` `0` znamená `0.05` zhruba úroveň světla 2 nebo nižší. Poškození ignoruje brnění a počítá ho jen server, takže ho dostávají i hráči bez modu.

| Klíč                     | Povinné | Hodnota                          | Výchozí | Co dělá                                                                                                                                                       |
| ------------------------ | ------- | -------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | ne      | desetinné číslo, větší než 0     | `2.0`   | Zdraví odebrané za jeden zásah. `2.0` je jedno srdce                                                                                                          |
| `darkDamage.interval`    | ne      | celé číslo, ticky, 1 nebo více   | `100`   | Ticky mezi zásahy. `100` je 5 sekund                                                                                                                          |
| `darkDamage.brightness`  | ne      | desetinné číslo, 0 až 1          | `0.05`  | Zasahuje při tomto světle nebo tmavším                                                                                                                        |
| `darkDamage.immunity`    | ne      | název lektvaru                   | žádný   | Hráč s tímto efektem nedostává poškození tmou. Stejné jako [expozice](05-creatures-and-hazards.md#expozice) `immunity`                                        |
| `darkDamage.immuneItems` | ne      | seznam názvů předmětů            | žádný   | Hráč, který nosí nebo drží kterýkoli z těchto předmětů (sloty brnění, obě ruce a sloty Curios), nedostává poškození tmou. Název může být také `#tag` nebo `*` |
| `darkDamage.immuneTeams` | ne      | seznam názvů týmů na scoreboardu | žádný   | Členové těchto týmů nedostávají poškození tmou                                                                                                                |

### Události na obloze

*dimenze*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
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

Meteor je padající blok, který se řítí dolů a udeří: vybuchne, zanechá strukturu a může s sebou přivést tvory. Dopadne do `radius` bloků od hráče, pro kterého se losovalo. Pokud je to místo mimo načtenou zemi, meteor čeká a udeří poprvé, kdy se místo načte, takže meteory dopadají i tam, kde nikdo není; `locateAs` zpřístupní každý meteor pro `/rdplserver locate <name>`, včetně čekajících. `keepOff` brání tomu, aby další meteor dopadl blízko nedávného. Během prvních `graceDays` dnů světa žádné meteory nepadají. Meteor ve vzduchu, když se server zastaví nebo když se jeho oblast vyloží, se uloží se světem a po opětovném načtení oblasti pokračuje v pádu se svou stopou; co udělá při nárazu, se určí už při losování. Meteory jsou obyčejné padající bloky, částice, výbuchy a chatový text, takže je vidí i hráči bez módu, pokud je `block` vanilla blok.

| Klíč                                | Povinné | Hodnota                                                                            | Výchozí                 | Co dělá                                                                                                                           |
| ----------------------------------- | ------- | ---------------------------------------------------------------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | ano     | `star`, `meteor`                                                                   | žádný                   | Druh události. Položky jiného typu se ignorují                                                                                    |
| `skyEvents[].item`                  | ano     | id předmětu                                                                        | žádný                   | Padající předmět. Pouze pro hvězdy                                                                                                |
| `skyEvents[].chance`                | ne      | desetinné číslo, 0 až 1, nebo { "day": desetinné číslo, "night": desetinné číslo } | `0.3`                   | Šance pro každého hráče pokaždé. `1` znamená vždy. Objektový tvar dává šanci za denního světla a zvlášť šanci v noci              |
| `skyEvents[].per`                   | ne      | `player_minute`                                                                    | `player_minute`         | Jak často se šance losuje: jednou za minutu pro každého hráče                                                                     |
| `skyEvents[].night`                 | ne      | logická hodnota                                                                    | `false`                 | `true` nechá událost nastat jen v noci (denní šance 0)                                                                            |
| `skyEvents[].height`                | ne      | `[min, max]`, 1 až 256                                                             | `[32, 64]`              | Bloky nad hráčem, kde se objeví hvězda, nebo nad zemí, kde se objeví meteor                                                       |
| `skyEvents[].sound`                 | ne      | id zvuku                                                                           | žádný                   | Zvuk přehrávaný poblíž hráče, když padá hvězda, nebo tam, kde meteor udeří                                                        |
| `skyEvents[].trail`                 | ne      | název částice                                                                      | žádný                   | Částice zanechaná podél pádu, například `firework`                                                                                |
| `skyEvents[].lightBlock`            | ne      | id bloku                                                                           | žádný                   | Pouze pro hvězdy. Blok vložený kvůli světlu do vzduchové buňky, kde hvězda leží nebo padá, a odstraněný, když se pohne nebo zmizí |
| `skyEvents[].afterVisit.dimension`  | ne      | název nebo id dimenze                                                              | žádný                   | Jakmile kterýkoli hráč tuto dimenzi navštívil, nahradí `afterVisit.chance` hodnotu `chance`. Povinné, když je dán `afterVisit`    |
| `skyEvents[].afterVisit.chance`     | ne      | desetinné číslo, 0 až 1, nebo { "day": desetinné číslo, "night": desetinné číslo } | hodnota události        | Šance po návštěvě. `night` nastavené u události na `true` dál nuluje denní hodnotu                                                |
| `skyEvents[].graceDays`             | ne      | celé číslo, 0 nebo více                                                            | `0`                     | Pouze meteory. Dny na začátku světa, kdy žádný meteor nepadá                                                                      |
| `skyEvents[].radius`                | ne      | celé číslo, 0 až 100000                                                            | `128`                   | Pouze meteory. Bloky od hráče, kam může meteor dopadnout                                                                          |
| `skyEvents[].block`                 | ne      | id bloku                                                                           | `minecraft:magma_block` | Pouze meteory. Blok, který padá                                                                                                   |
| `skyEvents[].keepOff.chunks`        | ne      | celé číslo                                                                         | `0`                     | Pouze meteory. Žádný jiný meteor nedopadne v tomto počtu chunků od tohoto. `0` znamená vypnuto                                    |
| `skyEvents[].keepOff.ticks`         | ne      | celé číslo                                                                         | `0`                     | Pouze meteory. Jak dlouho platí `keepOff.chunks`, v ticích                                                                        |
| `skyEvents[].structures`            | ne      | pole objektů                                                                       | žádný                   | Pouze meteory. Struktury zanechané při nárazu, jedna vybraná podle váhy, vycentrovaná na místo nárazu                             |
| `skyEvents[].structures[].template` | ano     | id šablony struktury                                                               | žádný                   | Struktura                                                                                                                         |
| `skyEvents[].structures[].weight`   | ne      | celé číslo, 1 nebo více                                                            | `1`                     | Jak je pravděpodobné, že bude vybrána                                                                                             |
| `skyEvents[].explosion`             | ne      | desetinné číslo, 0 až 16                                                           | `0`                     | Pouze meteory. Síla výbuchu při nárazu (TNT je 4). `0` znamená žádný                                                              |
| `skyEvents[].summons`               | ne      | pole objektů                                                                       | žádný                   | Pouze meteory. Tvorové, kteří se při nárazu objeví                                                                                |
| `skyEvents[].summons[].entity`      | ano     | id entity                                                                          | žádný                   | Tvor                                                                                                                              |
| `skyEvents[].summons[].min`         | ne      | celé číslo, 0 až 64                                                                | `1`                     | Nejmenší počet, který se objeví                                                                                                   |
| `skyEvents[].summons[].max`         | ne      | celé číslo, 0 až 64                                                                | `min`                   | Největší počet, který se objeví                                                                                                   |
| `skyEvents[].message`               | ne      | text                                                                               | žádný                   | Pouze meteory. Řádek v chatu odeslaný každému hráči v dimenzi při nárazu                                                          |
| `skyEvents[].locateAs`              | ne      | název                                                                              | žádný                   | Pouze meteory. Název, pod kterým `/rdplserver locate` najde meteor                                                                |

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

`windows` mění několik klíčů `sky` a `weather` na část každého dne: tady mlha v noci, řidší mlha a zamlžené rudé slunce kolem úsvitu a déšť jen v noci. `from` a `to` jsou denní doby na obvyklé stupnici 24000 ticků, kde 0 je východ slunce, 6000 poledne, 12000 západ slunce a 18000 půlnoc; s `dayLength` se roztahují, takže 13000 je vždy hned po západu slunce. Okno, jehož `from` je větší než `to`, trvá přes půlnoc. Kde se okna překrývají, platí první v seznamu. S `fixedTime` se denní doba nikdy nehýbe, takže okno platí buď pořád, nebo nikdy.

Změny mlhy a slunce se při začátku a konci okna plynule prolínají během jedné až dvou sekund. Mimo všechna okna platí vlastní klíče dimenze.

| Klíč                              | Povinné | Hodnota                           | Výchozí       | Co dělá                                                                                |
| --------------------------------- | ------- | --------------------------------- | ------------- | -------------------------------------------------------------------------------------- |
| `dayLength`                       | ne      | celé číslo, ticky                 | `24000`       | Jak dlouho tady trvá jeden den a noc. Fáze měsíce se stále otočí jednou za 24000 ticků |
| `windows[].from`                  | ano     | celé číslo, 0 až 24000            |               | Denní doba, kdy okno začíná                                                            |
| `windows[].to`                    | ano     | celé číslo, 0 až 24000            |               | Denní doba, kdy končí                                                                  |
| `windows[].sky.fogDensity`        | ne      | desetinné číslo, 0 až 1           | podle dimenze | [`fogDensity`](#blok-sky) během okna                                                   |
| `windows[].sky.fogColor`          | ne      | hexadecimální barva nebo `sample` | podle dimenze | [`fogColor`](#blok-sky) během okna                                                     |
| `windows[].sky.sun.color`         | ne      | hexadecimální barva               | podle dimenze | [`sun.color`](#vykreslovač-oblohy) během okna                                          |
| `windows[].sky.sun.auraColor`     | ne      | hexadecimální barva               | podle dimenze | [`sun.auraColor`](#vykreslovač-oblohy) během okna                                      |
| `windows[].weather.precipitation` | ne      | `false`                           | podle dimenze | `false`: déšť a bouře odezní a po dobu okna se nevrátí                                 |
| `windows[].weather.alwaysRain`    | ne      | boolean                           | podle dimenze | `true`: [`alwaysRain`](#blok-weather) během okna. `false`: neprší neustále během okna  |

Jakýkoli jiný klíč v okně se ignoruje s chybou v logu, stejně jako `precipitation: true` nebo `alwaysRain: true` v dimenzi, která má `precipitation` nastaveno na `false`.

### Blok `weather`

*dimenze*

| Klíč                    | Povinné | Hodnota                      | Výchozí                  | Co dělá                                                                                                                                                                                                                       |
| ----------------------- | ------- | ---------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | ne      | boolean                      | `true`                   | `true`: tu prší, sněží a bouří normálně. `false`: tu nikdy neprší, nesněží ani nebouří                                                                                                                                        |
| `lightning`             | ne      | boolean                      | `true`                   | `true`: déšť a bouře přicházejí s blesky. `false`: přicházejí bez blesků                                                                                                                                                      |
| `snow`                  | ne      | boolean                      | `true`                   | `true`: sníh zůstává ležet. `false`: sníh nikdy nezůstane ležet                                                                                                                                                               |
| `freeze`                | ne      | boolean                      | `true`                   | `true`: voda zamrzá normálně. `false`: voda nikdy nezamrzne                                                                                                                                                                   |
| `alwaysRain`            | ne      | boolean                      | `false`                  | `true`: tu prší neustále bez jasných období, přednostně před jakýmkoli `cycle`. Vynechá se při `precipitation` nastaveném na `false`. `false`: neprší tu neustále                                                             |
| `cycle.rainTicks`       | ne      | celé číslo nebo `[min, max]` | `[1000, 4600]`           | Jak dlouho trvá příval                                                                                                                                                                                                        |
| `cycle.clearTicks`      | ne      | celé číslo nebo `[min, max]` | `[1000, 3000]`           | Jak dlouho trvá sucho mezi přívaly                                                                                                                                                                                            |
| `cycle.maxStrength`     | ne      | desetinné číslo, nad 0 až 1  | `0.6`                    | Nejsilnější, jaký příval bude. Každý příval kolísá mezi čtvrtinou této hodnoty a celou hodnotou. Při bouřce déšť tuto hodnotu ignoruje a sílí až na plnou sílu                                                                |
| `cycle.thunderTicks`    | ne      | celé číslo nebo `[min, max]` | žádný                    | Jak dlouho trvá bouřka. Bez něj cyklus nikdy nebouří                                                                                                                                                                          |
| `cycle.calmTicks`       | ne      | celé číslo nebo `[min, max]` | `[12000, 180000]`        | Jak dlouho trvá klid mezi bouřkami                                                                                                                                                                                            |
| `cycle.thunderStrength` | ne      | desetinné číslo, nad 0 až 1  | `1`                      | Jak tmavá bouře bude. Blesky bijí jen nad `0.9`                                                                                                                                                                               |
| `rain.particle`         | ne      | id částice                   | `minecraft:rain`         | Co cáká tam, kde déšť dopadá                                                                                                                                                                                                  |
| `rain.sound`            | ne      | název zvuku                  | `minecraft:weather.rain` | Zvuk deště                                                                                                                                                                                                                    |
| `rain.volume`           | ne      | desetinné číslo              | `0.2`                    | Jeho hlasitost, snížená na polovinu, když déšť padá nad tebou                                                                                                                                                                 |
| `rain.interval`         | ne      | celé číslo                   | `3`                      | Jak zřídka se zvuk přehrává; vyšší je řidší, `0` ho přehraje při každé příležitosti                                                                                                                                           |
| `rain.color`            | ne      | hexadecimální barva          | `#FFFFFF`                | Odstín padajícího deště                                                                                                                                                                                                       |
| `rain.snowColor`        | ne      | hexadecimální barva          | `#FFFFFF`                | Odstín padajícího sněhu                                                                                                                                                                                                       |
| `rain.colorMode`        | ne      | `multiply` nebo `solid`      | `multiply`               | Jak se `rain.color` spojí s texturou deště: `multiply` obarví šedomodré pruhy, takže jasné barvy vyjdou tmavé; `solid` vykreslí pruhy přesně v `rain.color` a zachová jejich tvar i průhlednost; noční světlo je i tak ztmaví |
| `rain.angle`            | ne      | desetinné číslo, 0 až 180    | `0`                      | Stupně od svislice dolů: `90` fouká do strany, `180` stoupá přímo nahoru. Kreslí se nakloněný nejvýše o 75 stupňů                                                                                                             |
| `rain.heading`          | ne      | desetinné číslo, stupně      | `0`                      | Kam fouká: `0` jih, `90` západ, `180` sever, `270` východ                                                                                                                                                                     |
| `rain.splashColor`      | ne      | hex barva                    | bez odstínu              | Odstín cákanců tam, kde déšť dopadá. Bez něj nemají odstín                                                                                                                                                                    |
| `rain.splashUpward`     | ne      | boolean                      | `false`                  | `true`: déšť, který stoupá (`angle` nad `90`), stále cáká na zem a přehrává svůj zvuk. `false`: déšť, který stoupá, necáká                                                                                                    |
| `wind.gust`             | ne      | desetinné číslo, 0 až 90     | `15`                     | Stupně, které závan v maximu přidá k `angle`, nikdy za vodorovnou                                                                                                                                                             |
| `wind.every`            | ne      | celé číslo nebo `[min, max]` | `[200, 600]`             | Ticky od jednoho závanu k dalšímu                                                                                                                                                                                             |
| `wind.swing`            | ne      | desetinné číslo, 0 až 180    | `30`                     | Stupně, o které závan vychýlí `heading` na jednu či druhou stranu                                                                                                                                                             |

Blok `wind` dělá déšť poryvovým. Čas od času ho závan nakloní až o `gust` stupňů dál a vychýlí jeho směr až o `swing` stupňů na jednu stranu, přičemž se zesílí a utichne během čtyř sekund; závany přicházejí každých `every` ticků. Déšť i sníh se naklánějí s ním a okolní částice dimenze se unášejí tak, jak se déšť naklání, s poryvy i bez nich. Blok `wind` bez bloku `rain` dá dešti jeho výchozí hodnoty.

Ostatní dimenze sdílejí déšť Overworldu. `cycle` dává této dimenzi vlastní počasí: přívaly přicházejí a odcházejí podle výše uvedených časování, ať Overworld dělá cokoli. S `thunderTicks` také bouří, na vlastních časováních; bouře, která potká příval, přivede příval na plnou sílu, ztmaví oblohu a při `lightning` nastaveném na `true` přinese blesky. `weatherCeiling` v [šabloně světa](#šablony-světa) stále omezuje, jak vysoko déšť sahá. [Časové okno](#blok-time) s `precipitation: false` omezí déšť na zbytek dne: příval, který už padá, během několika sekund odezní a počasí čeká, až okno skončí; okno s `alwaysRain` způsobí, že ve své části dne leje jako z konve.

Blok `rain` mění, jak déšť a sníh zde vypadají a znějí, s `cycle` i bez něj; bez něj vypadají a znějí jako vanilla.

### Blok `ambience`

*dimenze*

| Klíč             | Povinné | Hodnota                      | Výchozí          | Co dělá                                                                                                                                                                                    |
| ---------------- | ------- | ---------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `music`          | ne      | název zvuku                  | žádný            | Hudba přehrávaná zde místo obvyklých skladeb, i v kreativním režimu. Příchod starou skladbu utne                                                                                           |
| `musicDelay`     | ne      | celé číslo nebo `[min, max]` | `[12000, 24000]` | Ticky ticha mezi dvěma skladbami                                                                                                                                                           |
| `loopSound`      | ne      | název zvuku                  | žádný            | Zvuk, který se opakuje, dokud tu jsi, při příchodu se zesiluje a při odchodu slábne                                                                                                        |
| `ambientSound`   | ne      | název zvuku                  | žádný            | Zvuk přehrávaný tu a tam, zvuk doplňků biomu                                                                                                                                               |
| `soundChance`    | ne      | 0.0 až 1.0                   | `0.0111`         | Šance v každém ticku, že se `ambientSound` přehraje                                                                                                                                        |
| `particle`       | ne      | id částice                   | žádný            | Částice unášená ve vzduchu kolem tebe, například `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` nebo `minecraft:dust`                                                   |
| `particleChance` | ne      | 0.0 až 1.0                   | `0.00625`        | Její hustota, počítaná tak, jak ji počítají moderní biomy: v každém ticku se zkusí asi 667 míst do 16 bloků a dalších 667 do 32 a každé, které není plný blok, ukáže částici s touto šancí |
| `particleColor`  | ne      | hexadecimální barva          | žádný            | Odstín částice, která ho přijímá: `minecraft:dust` a `minecraft:entity_effect`                                                                                                             |

Blok `ambience` dává dimenzi vlastní hudbu, zvuky a unášené částice. Klíče krmí vlastní efekty biomů hry (hudbu, okolní smyčku, zvuk doplňků a okolní částici), takže se přehrávají a vypadají jako u biomu a nastavení videa Částice je ztenčuje stejným způsobem. Klíč nastavený zde vítězí nad každým biomem dimenze; vynechaný nechá každému biomu jeho vlastní, takže funguje i vanilla JSON biomu s jeho efekty.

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
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` dává dimenzi další podoby, na které lze přepnout přímo během hry. Každé prostředí je sada klíčů `sky` a `ambience` položená přes klíče dimenze: klíč, který vynechá, si ponechá hodnotu dimenze, objekt jako `sun` nebo `aurora` se sloučí s objektem dimenze a seznam jako `cloudLayers` nebo `bodies` nahradí její seznam. Nastavení `sun`, `moon`, `bodies` nebo `stars` zapojí [vykreslovač oblohy](#vykreslovač-oblohy) a `renderSky`, `renderClouds` a `renderWeather` vypínají a znovu zapínají vanilla vykreslování. Prostředí může také nastavit [časová okna](#blok-time) v `windows`, která mají přednost před okny dimenze tam, kde se překrývají. Nemůže tam měnit `dayLength`: `time.dayLength` v prostředí se ignoruje s chybou v logu a pro to slouží níže `rules.dayLength`.

`/rdplserver environment <dimension> <name>` přepne dimenzi na prostředí a `default` jí vrátí vlastní podobu; `/rdplserver environment` vypíše každou dimenzi s prostředími a to, které právě používá. Příkaz potřebuje úroveň oprávnění 2, takže ho může spustit funkce: `runs` [pravidla karty](08-game-modes.md#karty), tah nebo kolo bodování, nájezd nebo příkazový blok tak mohou měnit oblohu v určitou denní dobu, v určitý den, po nějaké době hraní nebo při jakémkoli jiném spouštěči. Dimenze se zadává svým id, například `minecraft:overworld` nebo `mypack:mars`. Používané prostředí se ukládá se světem, takže ho restart zachová, a server ho posílá každému hráči při připojení a všem, když se změní. [Časová okna](#blok-time) dál platí nad ním.

Prostředí s `layered` nastaveným na `true` nenahrazuje právě použité prostředí celé dimenze, třeba roční období: zapne se vedle něj, jako prostředí s `biomes`, a pokrývá celou dimenzi nebo své `biomes`. Klíče, které vynechá, se berou z prostředí pod ním, takže krvavý měsíc, který dává jen `skyColor`, si nechá odstín období a ten, který dává jen `crops`, si nechá `saplings` období. `fade` je počet ticků, během nichž hustota mlhy, barva mlhy a barva slunce při zapnutí prostředí plynule naběhnou a při vypnutí plynule odezní; výchozí `0` je změní naráz.

Prostředí s `biomes` platí jen v těchto biomech. `/rdplserver environment <dimension> <name>` ho zapne vedle toho, co používá celá dimenze, a `/rdplserver environment <dimension> <name> off` ho zase vypne; `off` na prostředí celé dimenze jí vrátí vlastní podobu. Zapnutých jich může být víc najednou, a kde se jejich biomy překrývají, vyhrává to zapnuté naposledy. Hráč, který stojí v jednom z jeho biomů, ho vidí, a všude jinde dimenze vypadá jako předtím. Každé používané prostředí se stejně vypisuje, ukládá a posílá.

Prostředí může nést i blok `spawning`, který po dobu zapnutí mění přirozené spawnování v dimenzi. Jeho klíče pro četnosti a limity mají názvy a významy jako v části [Spawnování](09-control-1.md#spawnování) a nahrazují hodnoty světa i biomů. `weights` násobí, jak často se vybírá pojmenovaný mob: `10` ho dělá desetkrát pravděpodobnějším a `0` mu zabrání, aby se spawnoval sám. S `biomes` platí blok jen tam, a kde se prostředí překrývají, rozhoduje to, které bylo zapnuto naposledy, stejně jako u oblohy. Limit počítá druh moba v celé dimenzi, jako ve vanille, ale nové spawny brzdí jen tam, kde blok platí. Klíč, který blok vynechá, si ponechá obvyklou hodnotu. Vypnutí prostředí to všechno hned ukončí: už zrozeni mobové zůstanou. Četnosti platí všude, kde platí četnosti spawnování světa, včetně mobů ze spawnerů; limity a váhy se týkají jen přirozeného spawnování a vejce i příkazy nejsou nikdy ovlivněny.

Prostředí může nést i blok `growth`, který po dobu zapnutí zrychluje nebo zpomaluje růst v dimenzi. `crops` platí pro plodiny, stonky, kakao, netherový nárůstek, cukrovou třtinu, kaktus, chorusové květy a každou modovanou rostlinu, která roste přes událost plodin NeoForge; `saplings` platí pro sazenice rostoucí ve stromy; `animals` určuje, jak rychle mláďata dospívají; `breeding` určuje, jak brzy jsou zvířata, která se rozmnožila, znovu připravena k rozmnožení, a při `0` už nakrmená zvířata nemají mláďata. Každý klíč je násobitel od `0` do `100`: `1` je obvyklá rychlost, `0.5` poloviční, `2` dvojnásobná a `0` růst zastaví. Nad 1 dostane rostlina při každém výběru hrou k růstu další šance na růst, takže světlo, půda a voda stále rozhodují. Kostní moučka, krmení a příkazy nejsou nikdy ovlivněny. S `biomes` platí blok jen tam, a kde se prostředí překrývají, rozhoduje to, které bylo zapnuto naposledy, stejně jako u oblohy. Klíč, který se vynechá, si ponechá obvyklou rychlost. Vypnutí prostředí vrátí obvyklou rychlost hned; co už vyrostlo, zůstane.

Uvnitř `growth` nastavuje `byBlock` rychlost pro jeden blok plodiny nebo sazenice, nebo pro skupinu, místo hodnoty `crops` či `saplings`: klíčem je id bloku, například `minecraft:wheat`, nebo `#` a tag bloků, například `#minecraft:saplings`, a hodnotou číslo od `0` do `100`. Id bloku má přednost před tagem a když se shoduje více tagů, vyhrává ten, který je napsán první. `tooltip` ukazuje rychlost na semeni, sazenici nebo předmětu plodiny: `here` pro prostředí, ve kterém držitel stojí, `year` přidá řádek pro každé roční období dimenze a `off`, výchozí hodnota, nic neukáže. Potřebuje módu na klientu, takže s `vanillaClients` nastaveným na `true` se nezobrazí nic. `waiver` zvedne rychlost rostlinám, nad nimiž leží vyjmenovaný blok, například sklo nad zimní plodinou: dokud některý blok z `blocks` leží nejvýše `within` bloků přímo nad rostlinou, roste rostlina pro uvedené `kinds` rychlostí `scale` místo rychlosti prostředí. Je-li `clear` nastaveno na `true`, žádný blok mezi rostlinou a vyjmenovaným blokem nesmí být plně neprůhledný, takže střecha z kamenných půlbloků uprostřed výjimku ukončí. Zvířata a rozmnožování nikdy nepoužívají `byBlock` ani `waiver`.

`water` dělá, že rostliny potřebují poblíž tekutinu. Rostlina, kterou kryje, roste svou obvyklou rychlostí jen tehdy, když vyjmenovaná tekutina leží do `within` bloků do stran a do `height` vrstev nad nebo pod ní; bez ní se rychlost násobí `scale`, takže výchozí `0` ji zastaví a `0.25` ji zpomalí na čtvrtinu. Bez `blocks` kryje plodiny a stonky (cokoli postaveného na vanilkových blocích plodin a stonků, včetně plodin z balíčků) a sazenice, nikdy kaktus, cukrovou třtinu, netherskou bradavici, chorus, kakao ani rostliny jiného modu, pokud je `blocks` nejmenuje; `except` zase vyjímá bloky a `kinds` omezí záběr na plodiny nebo sazenice. Rychlost, kterou se násobí, je ta, kterou prostředí té rostlině už dává, včetně `byBlock` nebo `waiver`, takže rostlina, jejíž rychlost je už `0`, se neprohledává. `fluids` vyjmenovává id tekutin, například `minecraft:water`, nebo `#` a tag tekutiny, například `#minecraft:water`; tekoucí tekutina se počítá jako její zdroj. Je-li `flowing` nastaveno na `false`, počítají se jen zdrojové bloky, a zavodněný blok se počítá jako zdroj. `shape` volí pro hledání čtverec, nebo kosočtverec. Je-li `farmland` nastaveno na `true`, zavlažené pole pod rostlinou se počítá jako voda bez hledání, a je-li `rain` nastaveno na `true`, počítá se i rostlina, na kterou padá déšť. Je-li `waiver` nastaveno na `true`, rostlina, na niž platí vlastní `waiver` prostředí, vodu nepotřebuje. Je-li `bonemeal` nastaveno na `true`, kostní moučka na pokryté rostlině bez vody se odmítne a nespotřebuje; je-li `bonemeal` `false`, kostní moučka ignoruje vodu, stejně jako ignoruje každý klíč růstu. Je-li `breaks` nastaveno na `true`, pokrytá rostlina bez vody při svém dalším pokusu o růst odpadne a vypustí kořist, místo aby jen nerostla, a `scale` pro ni přestane platit; stonek ztratí jen stonek, a rostlina s vodou, rostlina, na kterou platí `waiver`, a rostlina v nenačtené oblasti se nikdy nerozbijí. Hledání, které dosáhne nenačtené oblasti, rostlinu nikdy nezastaví. RDPL nikdy nedělá vanilkové plodiny vodotěsnými, takže rostlina stojící ve vodě není klíč: počítá se jen přes hledání. Sazenice Dynamic Trees rostou vlastním kódem, takže `water` nikdy nemění jejich růst a `breaks` je nikdy neničí; ta, kterou uvede `blocks`, je ovlivněna jen `bonemeal`. Je-li `tooltip` nastaveno na `true`, držené semeno nebo sazenice ukáže, zda je voda nalezena, chybí, nebo není potřeba.

Uvnitř `growth` nechá `sneak` přikrčení hráče růst rostlinám kolem něj. Pokaždé, když hráč začne na zemi přikrčovat, má každá rostlina do `radius` bloků do stran a `height` bloků nahoru nebo dolů šanci `chance` vyrůst, nejvýš však tolik rostlin jako `most`, nejbližší první. Při `mode` `bonemeal` roste rostlina, jako by dostala kostní moučku, bez ohledu na světlo; při `tick` dostane `ticks` náhodných ticků (výchozí jeden), které stále sledují světlo a další pravidla růstu, a proto ji obvykle posunou méně. Při `mode` `auto` roste rostlina, která přijme kostní moučku, tímto způsobem, a každá jiná rostlina, která dostává náhodné ticky (třtina, kaktus, zralé stonky), dostane `ticks` náhodných ticků, nejvýš 16, což je i počet náhodných ticků, který dává režim `tick`. Bez `blocks` jsou rostlinami plodiny, stonky, kakao, netherová bradavice a sazenice, plus cokoli ve značkách `minecraft:crops` a `minecraft:saplings` (včetně sazenic Dynamic Trees); `blocks` to nahradí seznamem id bloků nebo `#název` (značka bloku, například `#minecraft:saplings`), a `except` vypisuje bloky, které nikdy nerostou, i když by je `blocks` nebo výchozí seznam vzaly. Rostlina, jejíž rychlost růstu v tomto prostředí je `0`, ať už přes `crops`, `saplings`, `byBlock` nebo `waiver`, z přikrčení neroste; ostatní rychlosti to nemění. `hunger` určuje, kolik bodů jídla stojí každé přikrčení, které něco vypěstovalo; odečítá se přímo z hladiny jídla a přikrčení se ignoruje, dokud je hladina jídla pod touto hodnotou; kreativní hráči neplatí nic. `cooldown` je nejmenší počet ticků mezi dvěma přikrčeními jednoho hráče, která se počítají, takže držení klávesy nebo rychlé klepání nevypěstuje nic navíc. `particles` ukazuje jiskření kostní moučky na každé rostlině, která vyrostla, `sound` přidá zvuk kostní moučky a `gameModes` omezuje, které herní režimy se počítají; diváci se nikdy nepočítají. `items` nechá přikrčení počítat, jen když hráč drží odpovídající předmět v jedné z rukou, například `#minecraft:hoes`, `equipment` jen když každý uvedený slot drží shodu, a `enchantment` navíc vyžaduje, aby každý z těchto předmětů měl dané kouzlo; `damage` odebere z každého z těchto předmětů tolik odolnosti za každou vypěstovanou rostlinu, a předměty kreativního hráče nic neztrácejí. `grass` nechá hráče, který drží ve vedlejší ruce blok trávy, přeměnit hlínu v dosahu na trávu s šancí `chance`. `toggle` nechá každého hráče zapnout a vypnout účinek pro sebe příkazy `/rdplserver sneak off` a `/rdplserver sneak on` (samotné slovo nic nepřepne); volba se pamatuje a příkaz jen hlásí, že je vypnuto, tam kde `toggle` není `true`. `radius` může dosáhnout 16 a větší oblast stojí víc, takže `most` stále omezuje počet rostlin vypěstovaných při jednom přikrčení. Funguje jen na serveru nebo integrovaném serveru a falešný hráč (stroj jednající jako hráč) se nikdy nepočítá.

Prostředí může nést také blok `mobs`, který po dobu, kdy je zapnuté, mění moby v dimenzi, například pro událost jako krvavý měsíc. `entities` jmenuje moby, které mění, podle id, nebo podle druhu pomocí `#monster`, `#creature`, `#ambient`, `#water_creature` nebo `#skeleton`, a když chybí, pokrývá všechna monstra. `except` jmenuje moby, které blok nechává být, ve stejném tvaru, a změnu dostane jen mob, který pokrývá `entities`. `fireImmune` nastavené na `true` zabrání tomu, aby moby hořely od slunce, ohně nebo lávy, dokud je prostředí zapnuté. `mobs` může být také seznam takových objektů, každý se svým `entities`; mob dostane první objekt v seznamu, který ho pokrývá. `health`, `damage` a `speed` násobí maximální zdraví moba, jeho poškození v boji zblízka a rychlost chůze; aktuální zdraví moba se mění spolu s maximem. `equipment` dá každému mobovi předmět do slotu, který má prázdný, s šancí, že ho po smrti upustí. O tom, které prostředí mob dostane, se rozhoduje podle místa, kde stojí, když se zrodí nebo načte, a znovu pro každého načteného moba při každém přepnutí prostředí, s `biomes` a překryvy jako u oblohy. Mob si změnu drží, dokud je toto prostředí zapnuté, i přes restart. Když se prostředí vypne, jeho zdraví, poškození a rychlost se vrátí zpět a výbava, kterou prostředí dalo, zmizí, pokud ji mob ještě drží. `effects` dá každému mobovi účinky lektvarů po dobu, kdy je prostředí zapnuté, každý jako id `potion` a `amplifier` (0 je úroveň I), bez částic; mob, který už ten lektvar má, si ponechá svůj, a nemrtví moby nedostávají regeneraci ani jed. Po vypnutí prostředí účinky zmizí. `effectPool` funguje jako `effects`, ale každý mob dostane nejvýše jeden účinek, náhodně vybraný z tohoto seznamu, a jeho `chance` rozhodne, jestli ho mob dostane vůbec. Při `vanish` nastaveném na `true` moby po vypnutí prostředí, nebo když se některý načte poté, co prostředí skončilo, zmizí bez dropů, jako by je odstranil despawn: mob, který se nikdy nedespawnuje, například pojmenovaný jmenovkou nebo ten, který sebral předmět, zůstane a vrátí se do normálu. `targets` jmenuje id entit, na které moby loví, dokud je prostředí zapnuté, včetně `minecraft:player`, takže vlk s `"targets": ["minecraft:player"]` začne lovit hráče s červenýma očima. Lov provádí jen chodící mob s vlastním útokem, jako vlk, pavouk nebo zombie, a ochočený lov nikdy neprovádí. Když se prostředí vypne, mob lov vzdá a vlk se uklidní. Šípy, ohnivé koule a výbuchy si své poškození ponechají a hráči se nikdy nemění.

Prostředí může nést také blok `loot`, který zaměňuje jednu tabulku kořisti za jinou, dokud je prostředí zapnuté: kořist z mobů, rybaření, odměny za úspěchy a bedny a vozíky s bednou, které svět vytváří. Bedna se naplní při prvním otevření, takže o jejím obsahu rozhoduje prostředí zapnuté právě v tu chvíli. Tabulka přiřazená k `minecraft:empty` nic nevypustí. Blok `trades` uvádí obchody ve tvaru popsaném v [Obchody](04-crafting-loot-and-trade.md#obchody); vesničan, jehož povolání uvádí, nabízí tyto obchody až do svého stupně místo vlastních, dokud je prostředí zapnuté, a po jeho vypnutí dostane své zpět. Každý vesničan si pamatuje obojí: uskutečněné obchody, vyprodané nabídky i obnovení zásob pokračují tam, kde skončily, když se prostředí vrátí, i po restartu. U každého uvedeného povolání je třeba zadat obchody stupně 1, jinak nový vesničan tohoto povolání nemá co nabídnout. Potulní obchodníci se nikdy nemění. S `biomes` a překryvy jako u oblohy.

Prostředí může také nést blok `rules`, který mění, jak svět běží, dokud je zapnuté. `dayLength` natáhne den stejně jako [`time.dayLength`](#blok-time), `weather` drží počasí na `clear`, `rain` nebo `thunder` a `weatherSpeed` způsobí, že počasí v dimenzi přichází a odchází rychleji nebo pomaleji, přičemž `0` ho drží beze změny; bez `weather.cycle` zrychluje počasí v overworldu, které sdílejí ostatní dimenze. `difficulty` zde nahradí obtížnost světa, a to před `worldDifficulty`, a `localDifficulty` nastaví místní obtížnost od `0` do `6.75`, která rozhoduje, jak často se moby rodí s brněním nebo sbírají předměty. Když je `sleep` na `false`, nikdo nemůže spát a kdo spí, se probudí; `wakeAt` určuje denní dobu, kdy končí noc prospaná v posteli, což posune hodiny jen v overworldu, stejně jako přeskok ve vanille. `sleep`, `localDifficulty` a `snow` se řídí `biomes` a překryvy jako u oblohy; ostatní klíče pokrývají celou dimenzi, takže prostředí s `biomes`, které některý z nich uvede, se zapíše do logu a klíč se ignoruje. Vypnutí prostředí vše vrátí hned; počasí se vrací během několika sekund.

Uvnitř `rules` určuje `snow`, kde sníh zůstává ležet a kde voda zamrzá, dokud je prostředí zapnuté. `place` a `freeze` nabývají každý jedné ze čtyř hodnot. `default` ponechá `weather.snow`, resp. `weather.freeze` dimenze a vanilkový test studeného biomu. `biome` ponechá test studeného biomu, ale ignoruje `false` v bloku `weather` dimenze. `any` nechá sníh nebo led přijmout každý biom, bez ohledu na to, jak teplý je, a také ignoruje tento `false`. `never` to zastaví. Sníh padá jen za deště a voda zamrzá i za jasného počasí, jako ve vanille; i nadále je potřeba otevřená obloha, světlo bloků pod 10 a podklad, na který může sníh dosednout. S `whenDry` sníh zůstává ležet i bez deště, kolem každého hráče, v oblasti, kde hra provádí tiky bloků, zhruba rychlostí, jakou by jej přidával déšť. `melt: always` roztaví bloky z `meltBlocks` na vrcholu každého sloupce v téže oblasti, ať je světlo nebo biom jakékoli. Vrstva sněhu ztrácí vždy jednu vrstvu, led se mění na vodu, nebo zmizí, je-li v dimenzi `waterVaporizes` na `true`. Každý jiný blok v seznamu, například `minecraft:snow_block`, se odstraní. `meltChance` udává, jak pravděpodobné je, že zkontrolovaný sloupec roztaje: při `1` roztaje sloupec blízko hráče zhruba tak často, jak by mu déšť přidal vrstvu, a výchozí hodnota je šestnáctkrát pomalejší. S `melt: always` `whenDry` nedělá nic. Nic se neukládá: když se prostředí vypne, tání se zastaví tam, kde je, a co už roztálo nebo zůstalo ležet, zůstane.

Prostředí může nést také blok `raids`, který mění [nájezdy](08-game-modes.md#nájezdy) v dimenzi, dokud je zapnuté. S `every` si každý hráč drží počet ticků, které stráví tam, kde je prostředí zapnuté. Jakmile počet dosáhne `every`, začne u něj jeden z nájezdů uvedených v `start`, jako by nesl jeho `omen`: ve vesnici, ve které stojí, nebo kolem něj, má-li nájezd `anywhere`. Nemůže-li nájezd začít, počet zůstane plný a hodiny to zkusí znovu každou sekundu. Každý nájezd, který začne, vrátí počet na 0 všem hráčům v dosahu jeho `reach`, takže `every` je nejkratší doba mezi nájezdy. `waves` a `points` násobí počet vln a body každého nájezdu, který začne v prostředí, včetně nájezdů spuštěných pomocí `omen` a příkazem `/rdplserver raid`. Obě hodnoty se zaokrouhlují a nájezd má vždy aspoň jednu vlnu; za koncem vlastního seznamu nájezdu přichází znovu jeho poslední vlna. Nájezd si nechá vlny a body, se kterými začal, i když se prostředí vypne, a ukládají se s ním. S `biomes` se hodiny posuzují tam, kde hráč stojí, a vlny s body ve středu nájezdu. Kde se prostředí překrývají, rozhoduje to, které bylo zapnuto naposledy. Kde žádné prostředí `every` nedává, počet se zastaví; ukládá se s hráčem, jeden počet na dimenzi.

| Klíč                                                   | Povinné    | Hodnota                                                                                   | Výchozí                               | Co dělá                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------------------ | ---------- | ----------------------------------------------------------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | ne         | objekt                                                                                    | žádný                                 | Jedno prostředí. Jeho název je jedno slovo, jakékoli kromě `default`                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.biomes`                           | ne         | seznam názvů biomů                                                                        | každý biom                            | Id biomů, například `minecraft:desert`, nebo `#tag` pro tag biomů, například `#minecraft:is_ocean`. Prostředí pak platí jen v těchto biomech                                                                                                                                                                                                                                                   |
| `environments.<name>.layered`                          | ne         | true nebo false                                                                           | `false`                               | `true`: zapnuté prostředí nezabere místo období ani jiného použitého prostředí celé dimenze, ale leží nad ním. Klíč, který vynechá, ať z `sky` nebo `ambience`, z `growth` nebo `spawning`, nebo celý blok `mobs`, `loot`, `trades` či `raids`, si nechá hodnotu spodního prostředí. Pokrývá celou dimenzi nebo své `biomes`. `rules` takového prostředí se řídí pravidly prostředí s `biomes` |
| `environments.<name>.fade`                             | ne         | celé číslo ticků, 0 až 1200                                                               | `0`                                   | Ticky, za které obloha při zapnutí prostředí naběhne a při vypnutí odezní (vrstvené prostředí nebo prostředí s biomy přechází, když hráč vidí jeho začátek nebo konec). Přechází hustota mlhy, barva mlhy a barva slunce; každý jiný klíč oblohy se změní naráz. `0` změní vše naráz                                                                                                           |
| `environments.<name>.sky`                              | ne         | objekt                                                                                    | žádný                                 | Klíče [bloku `sky`](#blok-sky) kromě těch, které svět nastaví jednou při načtení: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` a `ambientLight`                                                                                                                                  |
| `environments.<name>.ambience`                         | ne         | objekt                                                                                    | žádný                                 | Klíče [bloku `ambience`](#blok-ambience)                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | ne         | seznam objektů                                                                            | žádný                                 | [Časová okna](#blok-time) přidaná před okna dimenze. Žádný jiný klíč `time` tu nejde zadat                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.spawning`                         | ne         | objekt                                                                                    | žádný                                 | Klíče četností a limitů z kapitoly [Spawnování](09-control-1.md#spawnování) a navíc `weights`                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.spawning.weights`                 | ne         | objekt s id entity a násobitelem                                                          | žádný                                 | Násobí váhu daného moba ve všech seznamech spawnů, ve kterých je; `0` mu zabrání spawnovat se přirozeně                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.minDistance`             | ne         | číslo, 0 až 128                                                                           | vanilla 24                            | Nejmenší vzdálenost v blocích, na kterou se může mob zrozený světem objevit od hráče                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth`                           | ne         | objekt                                                                                    | žádný                                 | Rychlosti pro `crops`, `saplings`, `animals` a `breeding`                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.crops`                     | ne         | číslo od 0 do 100                                                                         | `1`                                   | Rychlost růstu plodin; `0` ho zastaví                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.saplings`                  | ne         | číslo od 0 do 100                                                                         | `1`                                   | Rychlost růstu sazenic; `0` ho zastaví                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.mushrooms`                 | ne         | číslo, 0 až 100                                                                           | `1`                                   | Jak rychle se šíří malé houby; `0` to zastaví                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.animals`                   | ne         | číslo od 0 do 100                                                                         | `1`                                   | Jak rychle mláďata dospívají; `0` je nechá mláďaty                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.breeding`                  | ne         | číslo od 0 do 100                                                                         | `1`                                   | Jak rychle uplyne čekání po rozmnožení; `0` rozmnožování zastaví                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.byBlock`                   | ne         | objekt: id bloku nebo `#tag` a číslo                                                      | žádný                                 | Rychlost pro jeden blok plodiny nebo sazenice, nebo pro skupinu, místo `crops` či `saplings`. Id bloku má přednost před `#tagem`; mezi dvěma tagy vyhrává první napsaný                                                                                                                                                                                                                        |
| `environments.<name>.growth.tooltip`                   | ne         | `"off"`, `"here"`, `"year"`                                                               | `"off"`                               | Ukáže rychlost na semenech, sazenicích a předmětech plodin: `here` pro prostředí, ve kterém držitel stojí, `year` navíc řádek pro každé roční období                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver`                    | ne         | objekt                                                                                    | žádný                                 | Nahradí rychlost růstu rostliny, dokud nad ní leží vyjmenovaný blok                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.blocks`             | s `waiver` | seznam id bloků nebo `#tagů`                                                              | žádný                                 | Bloky, které se počítají                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.within`             | ne         | celé číslo od 1 do 64                                                                     | `8`                                   | Kolik bloků nad rostlinou se prohledá                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.scale`              | ne         | číslo od 0 do 100                                                                         | `1`                                   | Rychlost použitá místo běžné, dokud výjimka platí                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.kinds`              | ne         | seznam `crops`, `saplings`                                                                | obě                                   | Které druhy výjimka pokrývá                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver.clear`              | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: vyžaduje, aby žádný blok mezi rostlinou a vyjmenovaným blokem nebyl plně neprůhledný. `false`: blok se započítá, ať leží mezi nimi cokoli                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water`                     | ne         | objekt                                                                                    | žádný                                 | Rostliny, které kryje, potřebují poblíž vyjmenovanou tekutinu, aby rostly plnou rychlostí                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.within`              | ne         | celé číslo, 1 až 16                                                                       | `4`                                   | Vodorovný dosah v blocích; 4 je dosah vanilkového pole                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.fluids`              | ne         | seznam id tekutin nebo `#tag`                                                             | `["minecraft:water"]`                 | Tekutiny, které se počítají; tekoucí tekutina se počítá jako její zdroj. Prázdný nebo nepoužitelný seznam se vrátí k vodě                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.kinds`               | ne         | seznam `crops`, `saplings`                                                                | oba                                   | Které druhy vodu potřebují                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.blocks`              | ne         | seznam id bloků nebo `#tag`                                                               | plodiny a sazenice                    | Je-li uvedeno, potřebují vodu jen tyto bloky, místo obvyklé sady                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.except`              | ne         | seznam id bloků nebo `#tag`                                                               | žádný                                 | Bloky, které vodu nikdy nepotřebují                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.scale`               | ne         | číslo, 0 až 1                                                                             | `0`                                   | Násobitel růstu, dokud chybí voda; `0` ho zastaví                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.flowing`             | ne         | `true` nebo `false`                                                                       | `true`                                | `true`: počítá i tekoucí vodu. `false`: počítají se jen zdrojové bloky                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.height`              | ne         | celé číslo, 0 až 4                                                                        | `1`                                   | Vrstvy nad a pod rostlinou, které se prohledají                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.shape`               | ne         | `"box"`, `"diamond"`                                                                      | `"box"`                               | Čtverec kolem rostliny, nebo kosočtverec, kde oba vodorovné vzdálenosti dohromady dávají nejvýš `within`                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.farmland`            | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: počítá vlhké pole pod rostlinou jako vodu, je-li voda mezi tekutinami. `false`: vlhké pole se nepočítá                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.rain`                | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: počítá déšť padající na rostlinu jako vodu. `false`: déšť se nepočítá                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.bonemeal`            | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: odmítne kostní moučku na pokryté rostlině bez vody a kostní moučka se nespotřebuje. `false`: kostní moučka na ni působí i bez vody a spotřebuje se obvyklým způsobem                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.waiver`              | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: také ruší potřebu vody, kde platí `waiver` prostředí. `false`: potřeba vody zůstává                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.breaks`              | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: způsobí, že pokrytá rostlina bez vody při dalším pokusu o růst odpadne i se svou kořistí. `false`: pokrytá rostlina bez vody jen neroste                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak`                     | ne         | objekt                                                                                    | žádný                                 | Přikrčení vypěstuje okolní rostliny; všechny níže uvedené klíče jsou volitelné                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.chance`              | ne         | číslo nad 0, nejvýše 1                                                                    | `0.25`                                | Šance, že rostlina při jednom přikrčení vyroste                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.radius`              | ne         | celé číslo od 1 do 16                                                                     | `3`                                   | Bloků na každou stranu od hráče                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.height`              | ne         | celé číslo od 0 do 2                                                                      | `1`                                   | Bloků nad a pod nohama hráče                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | ne         | seznam id bloků nebo `#název`                                                             | plodiny a sazenice                    | Rostliny, které rostou (`#název` je značka bloku)                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.except`              | ne         | seznam id bloků nebo `#název`                                                             | žádný                                 | Bloky, které nikdy nerostou                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.mode`                | ne         | `"bonemeal"`, `"tick"`, `"auto"`                                                          | `"bonemeal"`                          | Růst kostní moučkou, náhodné ticky, nebo kostní moučka tam, kde funguje, jinde náhodné ticky                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.ticks`               | ne         | celé číslo od 1 do 16                                                                     | `1`                                   | Náhodné ticky na rostlinu v režimu `tick` a `auto`                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.hunger`              | ne         | číslo od 0 do 20                                                                          | `0`                                   | Body jídla, které stojí přikrčení, jež něco vypěstovalo; pod touto hodnotou se přikrčení ignoruje                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.cooldown`            | ne         | celé číslo od 4 do 600                                                                    | `10`                                  | Ticky mezi dvěma přikrčeními, která se počítají                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.most`                | ne         | celé číslo od 1 do 256                                                                    | `64`                                  | Nejvíc rostlin vypěstovaných při jednom přikrčení                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.particles`           | ne         | `true` nebo `false`                                                                       | `true`                                | `true`: jiskření kostní moučky na vypěstovaných rostlinách. `false`: bez jiskření                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.sound`               | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: zvuk kostní moučky na vypěstovaných rostlinách. `false`: bez zvuku                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.gameModes`           | ne         | seznam `survival`, `creative`, `adventure`                                                | všechny tři                           | Herní režimy, jejichž přikrčení se počítá                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.items`               | ne         | seznam id předmětů nebo `#název`                                                          | žádný                                 | Přikrčení se počítá, jen když hráč drží shodný předmět v jedné z rukou (`#název` je značka předmětu)                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.equipment`           | ne         | objekt `head`, `chest`, `legs`, `feet`, `mainhand`, `offhand` → id předmětu nebo `#název` | žádný                                 | Každý uvedený slot musí držet shodu                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.enchantment`         | ne         | id kouzla                                                                                 | žádný                                 | Každý shodný předmět ho musí mít                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.damage`              | ne         | celé číslo od 0 do 64                                                                     | `0`                                   | Odolnost odebraná z každého shodného předmětu za každou vypěstovanou rostlinu                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.grass`               | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: s blokem trávy ve vedlejší ruce se hlína v dosahu změní na trávu. `false`: hlína se nemění                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.toggle`              | ne         | `true` nebo `false`                                                                       | `false`                               | `true`: hráči mohou pro sebe zapnout a vypnout účinek příkazem `/rdplserver sneak`. `false`: hráči jej nemohou přepínat                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs`                             | ne         | objekt                                                                                    | žádný                                 | Mění moby, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.entities`                    | ne         | seznam id entit nebo druhů                                                                | `["#monster"]`                        | Id jako `minecraft:zombie`, nebo `#monster`, `#creature`, `#ambient`, `#water_creature` nebo `#skeleton`                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.except`                      | ne         | seznam id entit nebo druhů                                                                | žádný                                 | Moby, které blok nemění, i když je `entities` pokrývá                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.fireImmune`                  | ne         | true nebo false                                                                           | `false`                               | `true`: moby se během zapnutého prostředí nezapálí                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.health`                      | ne         | číslo větší než 0                                                                         | `1`                                   | Násobí maximální zdraví                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.damage`                      | ne         | číslo 0 nebo více                                                                         | `1`                                   | Násobí poškození útoku nablízko                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.speed`                       | ne         | číslo 0 nebo více                                                                         | `1`                                   | Násobí rychlost chůze; `0` drží moba na místě                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.equipment`                   | ne         | objekt ze slotu na předmět                                                                | žádný                                 | Sloty `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; naplní se jen prázdný slot                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.equipment.<slot>.item`       | ano        | id předmětu                                                                               | žádný                                 | Předmět, který se dá                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | ne         | číslo od 0 do 1                                                                           | `0.085`                               | Šance, že předmět po smrti moba vypadne                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.mobs.effects`                     | ne         | seznam objektů                                                                            | žádné                                 | Efekty lektvarů, které moby nesou, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.vanish`                      | ne         | true nebo false                                                                           | `false`                               | `true`: moby zmizí, když prostředí skončí, pokud se samy nikdy neodstraňují                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.targets`                     | ne         | seznam ID entit                                                                           | žádné                                 | Moby nebo `minecraft:player`, které moby loví, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool`                  | ne         | objekt                                                                                    | žádný                                 | Dá každému mobovi nejvýše jeden efekt náhodně vybraný z `effects`, jednou, když na něj prostředí poprvé dosáhne; stejně jako `effects` trvá tak dlouho jako prostředí a mob, který už ten lektvar má, si nechá svůj                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.chance`           | ne         | číslo 0 až 1                                                                              | `1`                                   | Šance, že mob vůbec dostane efekt ze zásoby. `0.45` nechá 55 procent mobů bez efektu                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.effectPool.effects`          | ano        | seznam objektů                                                                            | žádný                                 | Zásoba. Každá položka bere `potion` (povinné), `amplifier` (0 až 255, výchozí `0`) a `weight` (celé číslo od 1, výchozí `1`); položka se vybírá v poměru ke své váze                                                                                                                                                                                                                           |
| `environments.<name>.loot`                             | ne         | objekt id tabulek                                                                         | žádný                                 | Za každou uvedenou tabulku dosadí zadanou, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.trades`                           | ne         | seznam obchodů                                                                            | žádný                                 | Položky jako v [Obchody](04-crafting-loot-and-trade.md#obchody); vesničané uvedeného povolání nabízejí jen tyto, až do svého stupně                                                                                                                                                                                                                                                            |
| `environments.<name>.trades[].profession`              | ano        | id povolání                                                                               | žádný                                 | Spolu s `career`, `level`, `buy`, `buySecondary`, `sell` a `maxUses` jako v [Obchody](04-crafting-loot-and-trade.md#obchody)                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules`                            | ne         | objekt                                                                                    | žádný                                 | Mění chod světa, dokud je prostředí zapnuté                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.dayLength`                  | ne         | celé číslo nad 0                                                                          | vlastní                               | Délka dne, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.weather`                    | ne         | `clear`, `rain`, `thunder`                                                                | žádný                                 | Drží počasí, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.weatherSpeed`               | ne         | číslo od 0 do 100                                                                         | `1`                                   | Jak rychle se počasí mění, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.thunderSpeed`               | ne         | číslo 0 až 100                                                                            | `1`                                   | Jak rychle dojde klid mezi bouřkami; `0`: žádné bouře nezačnou; jen pro celou dimenzi, takže v prostředí ročního období bez `biomes` zvlášť pro každé období                                                                                                                                                                                                                                   |
| `environments.<name>.rules.difficulty`                 | ne         | `peaceful`…`hard`                                                                         | žádný                                 | Obtížnost, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.localDifficulty`            | ne         | číslo od 0 do 6.75                                                                        | z vanilly                             | Místní obtížnost                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.sleep`                      | ne         | boolean                                                                                   | `true`                                | `true`: hráči mohou spát. `false`: nikdo nemůže spát                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.wakeAt`                     | ne         | celé číslo od 0 do 23999                                                                  | `0`                                   | Denní doba, kdy spánek končí, jen pro celou dimenzi                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.gameRules`                  | ne         | objekt herního pravidla na hodnotu                                                        | žádné                                 | Herní pravidla, dokud je prostředí zapnuté, jen pro celou dimenzi; uložená změna operátora přes `/gamerule` má přednost                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.daylight`                   | ne         | číslo 0 až 1                                                                              | `1`                                   | Upravuje jas slunce tak, jak ho počítá server; `0` pro moby, postele a senzory udělá z dne noc, jen pro celou dimenzi                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.rain`                       | ne         | `default`, `never`, `always`                                                              | `default`                             | Kde prší, dokud je prostředí zapnuté; řídí se `biomes`. `never`: déšť tu nepadá. `always`: když ve světě prší, prší i tady, v každém biomu a nikdy jako sníh. Samotné počasí se nemění                                                                                                                                                                                                         |
| `environments.<name>.rules.snow`                       | ne         | objekt                                                                                    | žádný                                 | Sníh a led, dokud je prostředí zapnuté; řídí se `biomes`                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.place`                 | ne         | `default`, `biome`, `any`, `never`                                                        | `default`                             | Kde sníh zůstává ležet: podle dimenze, jen podle testu studeného biomu, ve všech biomech, nebo nikde                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.freeze`                | ne         | `default`, `biome`, `any`, `never`                                                        | `default`                             | Totéž pro zamrzající vodu                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.whenDry`               | ne         | logická hodnota                                                                           | `false`                               | `true`: sníh zůstává ležet i bez deště, kolem hráčů. `false`: sníh leží jen za deště                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.melt`                  | Ne         | `never`, `always`, `warm`                                                                 | `never`                               | `always` roztaví `meltBlocks` kolem hráčů, ať je světlo nebo biom jakékoli. `warm` je roztaví jen tam, kde je teplota včetně výšky a `chill` alespoň 0.15, takže vysoké vrcholy si sníh ponechají                                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltChance`            | ne         | číslo nad 0, až 1                                                                         | `0.0625`                              | Jak pravděpodobné je, že zkontrolovaný sloupec roztaje                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.snow.meltArea`              | ne         | `players`, `loaded`                                                                       | `players`                             | `players`: roztává kolem hráčů; `loaded`: roztává v každém načteném chunku                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.meltBlocks`            | ne         | seznam ID bloků                                                                           | `["minecraft:snow", "minecraft:ice"]` | Co taje: vrstva sněhu ztrácí vrstvu, led se mění na vodu (s `waterVaporizes` na nic), každý jiný blok se odstraní                                                                                                                                                                                                                                                                              |
| `environments.<name>.raids`                            | ne         | objekt                                                                                    | žádný                                 | Mění nájezdy: `every`, `start`, `waves` a `points`                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.every`                      | ne         | celé číslo nad 0                                                                          | žádný                                 | Ticky, které hráč stráví tady, než u něj začne nájezd. Vyžaduje `start`                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.raids.start`                      | s `every`  | ID nájezdu nebo jejich seznam                                                             | žádný                                 | Nájezd, který hodiny spustí, nebo nájezdy, z nichž náhodně vybírají                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.raids.waves`                      | ne         | číslo nad 0, nejvýše 100                                                                  | `1`                                   | Násobí počet vln, které nájezd pošle                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids.points`                     | ne         | číslo od 0 do 100                                                                         | `1`                                   | Násobí body, které vyhraný nájezd vyplatí                                                                                                                                                                                                                                                                                                                                                      |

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
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Každá položka `order` jmenuje jedno prostředí nebo seznam jmen, která se přepínají společně. Položky se střídají, každá po `days` dní, a pak cyklus začne znovu. Seznam smí obsahovat jen jedno prostředí, které pokrývá celou dimenzi; ostatní potřebují `biomes`, jako `autumnlocal` výše. Blok `environments` musí být ve stejném souboru dimenze.

Den má 24000 ticků hodin Overworldu, stejný den, který počítá spouštěč karet `day`, ať jsou roční období v jakékoli dimenzi. Den 0 začíná první roční období. Server kontroluje jednou za sekundu, ať je dimenze načtená, nebo ne: když se roční období změní, vypne prostředí minulého a zapne prostředí příštího a zapíše do logu `Dimension X enters the season 'name' on day N` s prvním jménem položky. Dotkne se jen jmen uvedených v `order`.

Příkaz nebo postel, které posunou hodiny, posunou i roční období, a svět se načte do ročního období, do kterého jeho den patří. Prostředí přepnuté ručně vydrží do další změny ročního období. Prostředí biomu se vrství na vlastní nastavení dimenze, ne na roční období, a proto musí zopakovat každý odstín, který si chce ponechat. `rules.weatherSpeed` působí jen v Overworldu nebo v dimenzi s `weather.cycle`.

Okruh dává skupině biomů vlastní cyklus místo `order`:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` vypisuje biomy podle názvu nebo `#tagu`, jako to dělá `biomes`, u nichž se sezónní prostředí neuplatní na růst rostlin ani na barvení trávy, listí a březového listí: žádná rychlost růstu ze sezóny, ať je vlastní, z tracku nebo z prostředí biomu, a obyčejná barva biomu. Vlastní barevný tón dimenze a prostředí, které přepínáte ručně, se uplatní dál a obloha se řídí sezónou jako dřív. Stejně tak bloky sezóny `rules`, `spawning` a `raids`, pokud `excludeRules` není `true`; pak vyloučené biomy nedostanou ze sezóny ani jeden z nich. `exclude` má přednost před trackem, který stejný biom uvádí.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Klíč                   | Povinné     | Hodnota                                 | Výchozí     | Co dělá                                                                                                                                                                                                                                                                                                                   |
| ---------------------- | ----------- | --------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | ne          | objekt                                  | žádný       | Zapíná a vypíná prostředí dimenze v ročním cyklu                                                                                                                                                                                                                                                                          |
| `seasons.days`         | s `seasons` | celé číslo nad 0                        | žádný       | Počet dní, které každé roční období trvá                                                                                                                                                                                                                                                                                  |
| `seasons.start`        | ne          | celé číslo                              | 0           | Dny, o které se cyklus posune dopředu; záporné číslo posune zpět                                                                                                                                                                                                                                                          |
| `seasons.clock`        | ne          | `worldTime`, `totalTime`, `ownDay`      | `worldTime` | Podle čeho roční období počítá dny: podle času Světa nad zemí, podle odběhnutých ticků světa, nebo podle vlastního uloženého počítadla dnů                                                                                                                                                                                |
| `seasons.tracks`       | ne          | seznam objektů okruhů                   | žádný       | Biomy, které se řídí vlastním cyklem. Každý okruh má `biomes` (povinné, seznam id biomů), `days` (nad 0, výchozí `seasons.days`) a `order` (povinné, jako `seasons.order`). Prostředí, které okruh jmenuje, nemůže být zároveň v `seasons.order` ani v jiném okruhu; okruh, který to poruší, se zapíše do logu a přeskočí |
| `seasons.order`        | s `seasons` | seznam jmen prostředí nebo seznamů jmen | žádný       | Roční období za sebou. Položka se seznamem přepíná své prostředí společně                                                                                                                                                                                                                                                 |
| `seasons.exclude`      | ne          | seznam názvů biomů                      | žádné       | Biomy, kde roční období nemění rychlost růstu ani barvu trávy, listí a bříz                                                                                                                                                                                                                                               |
| `seasons.excludeRules` | ne          | boolean                                 | `false`     | `true`: bloky `rules`, `spawning` a `raids` ročního období se vynechají i u vyloučených biomů. `false`: platí                                                                                                                                                                                                             |

### Hodiny ročních období

*předměty*

Předmět s `seasonClock` je hodinami ročních období. Jeho model čte období dvěma predikáty a pravý klik řekne držiteli, jaké je období a kolikátý je v něm den.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

A jeho model, `assets/mypack/models/item/season_clock.json`, s jedním snímkem pro každé ze čtyř ročních období:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Klíč                    | Povinné | Hodnota            | Výchozí          | Co dělá                                                                                  |
| ----------------------- | ------- | ------------------ | ---------------- | ---------------------------------------------------------------------------------------- |
| `seasonClock`           | ne      | `true` nebo objekt | žádný            | Udělá z předmětu hodiny ročních období. `true` čte dimenzi, ve které držitel stojí       |
| `seasonClock.dimension` | ne      | id dimenze         | dimenze držitele | Jejíž roční období hodiny ukazují                                                        |
| `seasonClock.message`   | ne      | logická hodnota    | `true`           | `true`: pravý klik řekne držiteli období a den v něm. `false`: pravý klik mu neřekne nic |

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
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

A jeho blockstate, `assets/mypack/blockstates/season_sensor.json`, s jednou položkou pro každou sílu od 0 do 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Klíč                     | Povinné       | Hodnota                              | Výchozí                          | Co dělá                                                                                                                            |
| ------------------------ | ------------- | ------------------------------------ | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | s tímto typem | objekt                               | žádný                            | Blok, který dává redstonový signál podle období                                                                                    |
| `seasonSensor.dimension` | ne            | id dimenze                           | dimenze samotného bloku          | Jejíž roční období čte                                                                                                             |
| `seasonSensor.output`    | ne            | objekt, název období na sílu 1 až 15 | rovnoměrné rozložení přes období | Síla pro každé období. Vynechané období dostane `(index + 1) * 15 / počet` zaokrouhlené dolů, čtyři období tedy dají 3, 7, 11 a 15 |
| `seasonSensor.others`    | ne            | celé číslo, 0 až 15                  | rovnoměrné rozložení přes období | Síla pro každé období, které `output` vynechá. `0` jim žádnou nedá                                                                 |

Síla je stav bloku `power`, takže blockstate potřebuje variantu pro každou z jeho 16 hodnot. V dimenzi bez ročních období zůstává 0. Období v `output` se jmenuje podle prvního prostředí své položky v `order`.

### Planety Ad Astra

*dimenze*

`<namespace>/dimensions/*.json`

Blok `adastra` v souboru dimenze z ní udělá planetu nebo měsíc na planetární obrazovce Ad Astry, takže na ni může letět raketa. Potřebuje nainstalovaný Ad Astra a bez něj nedělá nic: blok se přeskočí a log to napíše. Přijme ho jen dimenze, kterou balíček vytváří sám, ne existující dimenze jako `minecraft:overworld`. Vše mimo blok, obloha, fyzika, čas a počasí, zůstává vlastní věcí dimenze a funguje stejně s Ad Astra i bez něj. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) obsahuje funkční balíček.

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| Klíč             | Povinné   | Hodnota                     | Výchozí           | Co dělá                                                                                                                                                                                                                                 |
| ---------------- | --------- | --------------------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | ne        | `planet`, `moon`, `station` | `planet`          | Čím dimenze je. [Stanice](#vesmírné-stanice-ad-astra) má vlastní sekci. `asteroids` se přeskočí, protože Ad Astra nemá dimenzi asteroidů                                                                                                |
| `parent`         | pro měsíc | název                       | `sol` pro planetu | Hvězdný systém planety: `sol` pro vlastní Sluneční soustavu Ad Astry, nebo [balíčkový hvězdný systém](#hvězdné-systémy-ad-astra) podle id (`mypack:ember`), nebo podle cesty v namespace dimenze. U měsíce planeta, podle id nebo cesty |
| `tier`           | ne        | int                         | `1`               | Úroveň rakety, kterou planeta potřebuje                                                                                                                                                                                                 |
| `minTier`        | ne        | int                         | `tier`            | Nejnižší úroveň rakety, která smí přistát. Když jsou nastaveny obě, rozhoduje tato                                                                                                                                                      |
| `reachable`      | ne        | boolean                     | `true`            | `true`: planeta se zapíše, takže je na planetární obrazovce a raketa tam může letět. `false`: planeta se nezapíše, takže není na planetární obrazovce a žádná raketa tam neletí. Na mapě zůstává na svém místě                          |
| `launchFrom`     | ne        | seznam id dimenzí           | žádný             | Další dimenze, odkud sem raketa smí startovat. Položka, která není id, se přeskočí s chybou                                                                                                                                             |
| `solarEnergy`    | ne        | desetinné číslo, 0 a více   | `1.0`             | Výkon solárního panelu. `1.0` je výkon Overworldu                                                                                                                                                                                       |
| `exitHeight`     | ne        | int, nad 0                  | viz níže          | Výška, ve které raketa opouštějící tuto dimenzi ji opustí                                                                                                                                                                               |
| `landingHeight`  | ne        | int, nad 0                  | viz níže          | Výška, do které hráč přiletí                                                                                                                                                                                                            |
| `fuelMultiplier` | ne        | desetinné číslo, 0 a více   | `1.0`             | Palivo, které raketa spálí při startu odsud                                                                                                                                                                                             |

Blok přijímá i [klíče mapy](#klíče-mapy-ad-astra), které těleso umístí na mapu hvězdného systému.

| Klíč `atmosphere` | Povinné | Hodnota                  | Výchozí | Co dělá                                                                                                                                                                                                                          |
| ----------------- | ------- | ------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`      | ne      | boolean                  | `false` | `true`: hráči dýchají bez skafandru. `false`: potřebují skafandr                                                                                                                                                                 |
| `temperature`     | ne      | desetinné číslo, -1 až 1 | `0`     | `0` je 22 stupňů Celsia, `1` je 71 a `-1` je -51, hodnoty mezi nimi jsou rovnoměrně rozloženy na obě strany. Za tímto rozsahem se drží na kraji                                                                                  |
| `corrosive`       | ne      | boolean                  | `false` | `true`: padá kyselý déšť. Biomy dimenze se připojí k tagu Ad Astry `ad_astra:has_acid_rain`, takže `biomes.source` musí být `single` nebo `list`; s jiným zdrojem se nic nepřipojí a o tom log píše. `false`: kyselý déšť nepadá |

Gravitace je vlastní `physics.gravity` dimenze krát 9.807 a Ad Astra ji uplatní. Každá planeta nebo měsíc dostane navíc prázdnou orbitální dimenzi `<namespace>:<path>_orbit`, do které raketa doletí stoupáním: bez kyslíku, bez gravitace, na -270 stupních a se solárním výkonem 32. Těleso, které nejde zapsat, protože jeho dimenze balíček negeneruje, nebo protože nejde vytvořit jeho orbita, planetu nedostane a log napíše proč.

**Výšky.** Ad Astra používá jednu pevnou výšku, 600 (jeho nastavení `atmosphereLeave`), pro opuštění planety, přistání, přílet z orbity i pád z orbity. Vynechaný `exitHeight` nebo `landingHeight` je větší z čísel 600 a horní hranice stavby dimenze plus 280, takže raketa vysoké dimenze zůstane nad svým stavebním limitem. Hodnota 0 nebo menší se zapíše do logu a použije se výchozí. Skrývání je jen vizuální: s `exitHeight` nad 600 se raketa a cestující mezi 600 a výškou výstupu nekreslí, a s hodnotou pod 600 se nikdy neschová.

**Názvy.** Ad Astra zobrazí planetu pod klíčem jazyka `planet.<namespace>.<path>` a její orbitu pod `planet.<namespace>.<path>_orbit`. Hvězdný systém bere `solar_system.<namespace>.<path>`. Ulož je do jazykového souboru balíčku.

### Hvězdné systémy Ad Astra

*dimenze*

`<namespace>/celestial/*.json`

Soubor v této složce je hvězdný systém, nebo planeta, měsíc či pás asteroidů, který sedí na mapě balíčkového hvězdného systému a nemá kam přistát. Potřebuje Ad Astra a bez něj jsou soubory ignorovány. Těleso, na které lze přistát, je dimenze s [blokem `adastra`](#planety-ad-astra), který se umisťuje stejnými klíči mapy. Přidaná tělesa na mapě se kreslí jen u balíčkových hvězdných systémů. Kolem `sol` Ad Astra kreslí vlastní Sluneční soustavu z dat svých planet, takže tam se těleso, které je jen na mapě, nevykreslí.

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| Klíč       | Povinné | Hodnota                               | Výchozí | Co dělá                                                                                                          |
| ---------- | ------- | ------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------- |
| `kind`     | ano     | `system`, `planet`, `moon`            |         | Co soubor vytvoří. `subsystem` a `override` se přeskočí s poznámkou v logu, každá jiná hodnota se z mapy vynechá |
| `star`     | ne      | objekt                                |         | Hvězda systému, nakreslená ve středu. Bere `icon`, výchozí je slunce z Ad Astry, a `relativeSize`, výchozí `1.0` |
| `requires` | ne      | seznam id módů nebo namespace balíčků | žádný   | Soubor se přeskočí, dokud nejsou přítomny všechny                                                                |

`system` bere také `name` a `ringColor`. Planeta nebo měsíc bere klíče mapy níže. Těleso, jehož hvězdný systém žádný soubor `celestial/` nedefinuje, se z mapy vynechá a log to řekne. Klíče psané pro 1.12.2, které tato verze nečte (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`), se přeskočí s poznámkou v logu.

### Klíče mapy (Ad Astra)

*dimenze*

Každé těleso, ať ze souboru `celestial/`, nebo z bloku `adastra` dimenze, se na mapě umisťuje těmito klíči.

| Klíč           | Povinné   | Hodnota                  | Výchozí                                           | Co dělá                                                                                                                                                                                                    |
| -------------- | --------- | ------------------------ | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | ne        | text                     | název souboru nebo dimenze                        | Jméno, kterým se na těleso dá odkázat v `parent`, vedle jeho id a cesty. Prázdné jméno těleso z mapy vynechá                                                                                               |
| `parent`       | pro měsíc | název                    | `sol` pro planetu                                 | Hvězdný systém, kolem kterého planeta obíhá, nebo planeta, kolem které obíhá měsíc, podle id, cesty nebo `name`. Měsíc bez rodiče se z mapy vynechá                                                        |
| `icon`         | ne        | cesta k textuře          | obrázek Marsu z Ad Astry, u měsíce obrázek měsíce | Obrázek na mapě                                                                                                                                                                                            |
| `relativeSize` | ne        | desetinné číslo          | `1.0`, měsíc `0.2667`                             | Velikost na mapě                                                                                                                                                                                           |
| `distance`     | ne        | desetinné číslo          | `1.0`, měsíc `13`                                 | Jak daleko obíhá                                                                                                                                                                                           |
| `orbitTime`    | ne        | desetinné číslo          | `1.0`, měsíc `100`                                | Jak dlouho trvá jeden oběh na mapě. `0` nebo méně ho drží na místě                                                                                                                                         |
| `phaseShift`   | ne        | desetinné číslo, radiány | `0`                                               | Kde na své dráze začíná                                                                                                                                                                                    |
| `ring`         | ne        | cesta k textuře          | žádný                                             | Obrázek samotného prstence, viděný šikmo a širší než vyšší, kreslený kolem tělesa na mapě, za tělesem a před ním                                                                                           |
| `ringSize`     | ne        | desetinné číslo, od 0.1  | `2.5`                                             | Šířka prstence jako násobek šířky tělesa na mapě                                                                                                                                                           |
| `ringFront`    | ne        | text                     | `bottom`                                          | Která polovina obrázku `ring` prochází před tělesem: `bottom`, `top`, `left` nebo `right`. Jiná hodnota se zapíše do logu a použije se `bottom`                                                            |
| `ringColor`    | ne        | hex barva                | `19E599`                                          | Čára dráhy                                                                                                                                                                                                 |
| `beltWidth`    | ne        | desetinné číslo, od 0    | `0`                                               | Nad `0` je těleso pás asteroidů: pás té šířky, v jednotkách `distance`, vycentrovaný na své dráze a orámovaný a vyplněný barvou `ringColor`, bez vykresleného tělesa a bez něčeho, co by kolem něj obíhalo |

**Pásy asteroidů.** Ad Astra nemá dimenzi asteroidů, takže pás se kreslí jen na mapě. Dej souboru `celestial/` `beltWidth`, jako v posledním příkladu výše. Dimenze, jejíž blok `adastra` říká `"kind": "asteroids"`, se přeskočí jako planeta a dimenze sama se načte jako obyčejná dimenze.

### Vesmírné stanice Ad Astra

*dimenze*

`<namespace>/dimensions/*.json`

Dimenze, jejíž blok `adastra` má `kind: "station"`, dovolí hráčům postavit vesmírnou stanici na orbitě kolem balíčkové planety nebo měsíce, přes tlačítko „+“ na planetární obrazovce Ad Astry. Potřebuje Ad Astra a bez něj blok nedělá nic: přeskočí se a log to napíše.

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| Klíč        | Povinné | Hodnota                    | Výchozí                                 | Co dělá                                                                                                  |
| ----------- | ------- | -------------------------- | --------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `kind`      | ano     | `station`                  |                                         | Udělá ze souboru stanici                                                                                 |
| `parent`    | ano     | název                      |                                         | Planeta nebo měsíc, kolem kterého obíhá: dosažitelný, který balíček dimenzí vytváří, podle id nebo cesty |
| `tier`      | ne      | int                        | úroveň rodičovské planety               | Úroveň rakety, která stanici doletí                                                                      |
| `minTier`   | ne      | int                        | `tier`                                  | Totéž, a rozhoduje, když jsou nastaveny obě                                                              |
| `recipe`    | ne      | objekt ingredience a počtu | recept stanice `earth_orbit` z Ad Astry | Co stavba stanice stojí. Ingredience je `namespace:item` nebo `#namespace:tag`, počet je 1 nebo více     |
| `structure` | ne      | id struktury               | `ad_astra:space_station`                | Struktura postavená na orbitě                                                                            |

Svět stanice je vždy prázdný orbitální svět RDPL se stavebním rozsahem -64 až 320, takže `terrain` a `biomes` se ignorují s chybou v logu. Stanice je orbita jako planetární: bez kyslíku, bez gravitace, na -270 stupních a se solárním výkonem 32. Klíč dimenze je klíčem stanice a její jméno přichází z `planet.<namespace>.<path>`.

**Co stanice nedělá.**

- Stanice se neobjeví na mapě Ad Astry. Ad Astra ji uvádí na stránce planety.
- Id předmětu v `recipe` se kontroluje jen podle tvaru. Je-li předmět neznámý, Ad Astra celý recept při znovunačtení odmítne.
- Ingredience s metadaty (`namespace:item:meta`) nebo holé jméno slovníku rud se odmítne, po jednom klíči, a log to řekne.
- `showName` a `checklist` nemají žádný účinek.
- Odmítnutá stanice, tedy ta se špatným `parent` nebo druhá na rodiči, který už stanici má, se načte jako obyčejná prázdná dimenze bez záznamu planety.

**Obloha.** Když ji nechá být, dostane stanice od Ad Astry tuto oblohu:

| Část              | Výchozí                                                                                 |
| ----------------- | --------------------------------------------------------------------------------------- |
| Slunce            | Slunce Ad Astry, velikost 9, přecházející oblohou s denní dobou                         |
| Rodičovské těleso | Mapová `icon` rodiče, nebo obrázek měsíce Ad Astry bez ní, velikost 80, pevné na obloze |
| Hvězdy            | 13000 hvězd, jas 0.6                                                                    |
| Mraky             | Kreslí se                                                                               |
| Mlha, počasí      | Žádné                                                                                   |

Když dimenze nastaví jakýkoli klíč vzhledu oblohy, místo ní se kreslí obloha RDPL a rodičovské těleso kreslí balíček sám přes `sky.bodies`.

## Portály a brány

*svět*

`<namespace>/blocks/*.json`

Portál je obyčejná definice bloku, takže platí stejné pravidlo o cestě a každá varianta je blok portálu.

Blok typu `portal` obsahuje sekci `portal`:

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| Klíč              | Povinné | Hodnota                                  | Výchozí               | Co dělá                                                                                                                                                                                                                                                                                                |
| ----------------- | ------- | ---------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`       | ano     | id dimenze                               |                       | Kam tě pošle                                                                                                                                                                                                                                                                                           |
| `returnDimension` | ne      | id dimenze                               | `minecraft:overworld` | Kam pošle zpět, nebo záložní cíl, když je `returnTo` `origin` a původní dimenze je neznámá nebo už neexistuje                                                                                                                                                                                          |
| `returnTo`        | ne      | `fixed` nebo `origin`                    | `fixed`               | `fixed` vždy pošle zpět do `returnDimension`. `origin` pošle zpět do dimenze, odkud jsi přišel, včetně Netheru a Endu                                                                                                                                                                                  |
| `landing`         | ne      | `surface` nebo `same`                    | `surface`             | `surface` přistane na nejvyšším pevném bloku. `same` přistane ve stejné výšce, z které jsi odešel, přepočtené stejně jako dimenze přepočítávají vzdálenost, v místnosti vyseknuté kolem portálu s podlahou pod ní                                                                                      |
| `torches`         | ne      | boolean                                  | `false`               | `true`: při `landing` `same` a `platform` na `true` se v rozích přistávací místnosti postaví dvě pochodně. `false`: žádné pochodně se nepostaví                                                                                                                                                        |
| `useRange`        | ne      | celé číslo, bloky                        | `0`                   | Je-li hodnota větší než 0, hráč musí stát ve výšce portálu a do tolika bloků od něj, aby ho mohl použít. `0` pravidlo vypíná                                                                                                                                                                           |
| `mounted`         | ne      | boolean                                  | `true`                | `true`: může hráč sedící na něčem portál použít. `false`: nemůže                                                                                                                                                                                                                                       |
| `entities`        | ne      | `players`, `all` nebo seznam názvů entit | `players`             | Co smí vejít. `players`: jen hráči. `all`: každá entita. Seznam jako `["minecraft:pig"]`: hráči a tyto entity. Entity jiné než hráči ignorují `allow`, `gate` a zprávu o nasednutí a před dalším průchodem čekají `cooldown`                                                                           |
| `gate`            | ne      | název brány                              | žádný                 | Brána, která musí být otevřená, aby šlo projít                                                                                                                                                                                                                                                         |
| `cooldown`        | ne      | celé číslo, ticky                        | `60`                  | Než ho může stejný hráč použít znovu                                                                                                                                                                                                                                                                   |
| `platform`        | ne      | boolean                                  | `true`                | `true`: postavit při příchodu přistávací plošinu. S `landing` `same` je to podlaha přistávací místnosti. `false`: při příchodu se žádná plošina nestaví                                                                                                                                                |
| `platformBlock`   | ne      | název bloku                              | kámen                 | Z čeho je ta plošina                                                                                                                                                                                                                                                                                   |
| `sound`           | ne      | název zvuku                              | žádný                 | Přehraje se při průchodu. Viz [názvy zvuků](11-reference.md#seznamy-hodnot)                                                                                                                                                                                                                            |
| `owned`           | ne      | boolean                                  | `true`                | `true`: rozbít ho smí jen ten, kdo ho zapálil nebo postavil, a je odolný proti výbuchům. `false`: rozbít ho smí kdokoli a není odolný proti výbuchům                                                                                                                                                   |
| `walkIn`          | ne      | boolean                                  | `false`               | `true`: do cíle se cestuje vstoupením do bloku, stejně jako u portálu do Netheru. `false`: používá se ručně                                                                                                                                                                                            |
| `allow`           | ne      | `owner`, `team` nebo `everyone`          | `everyone`            | Kdo ho smí použít. `owner`: jen hráč, který ho zapálil nebo postavil. `team`: majitel a hráči v jeho týmu na scoreboardu majitele. `everyone`: každý hráč. Portál bez zapsaného majitele, například zapálený tekutinou, pustí každého. Odmítnutý hráč dostane hlášku „Tento portál patří jinému hráči“ |

### Rámy portálů

*portály a brány*

`<namespace>/portalframes/*.json`

Cesta souboru je registrační název rámu, který pak dimenze uvádí v `frames`.

Rám je obrázek toho, co musí hráč postavit, a nic víc: říká, které bloky tvoří okraj a kde je otvor, ale neříká nic o tom, kam portál vede. Je to záměr, protože dimenze si rám pouze nárokuje, nevlastní ho, a dvě dimenze si mohou nárokovat tentýž.

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| Klíč        | Povinné | Hodnota                              | Výchozí       | Co dělá                                                                                          |
| ----------- | ------- | ------------------------------------ | ------------- | ------------------------------------------------------------------------------------------------ |
| `name`      | ne      | řetězec                              | název souboru | Název použitý v logu                                                                             |
| `axis`      | ne      | `vertical`, `horizontal` nebo `both` | `vertical`    | Zda stojí svisle jako portál do Netheru, leží vodorovně jako portál do Endu, nebo může být obojí |
| `legend`    | ano     | objekt přiřazující znakům bloky      | žádný         | Bloky, které smějí řádky používat. Název bloku se stavy se čte stejně jako všude jinde           |
| `rows`      | ano     | seznam řetězců                       | žádný         | Obrázek, kreslený od horního řádku                                                               |
| `maxWidth`  | ne      | celé číslo                           | `21`          | Nejširší otvor, na který se může `*` roztáhnout                                                  |
| `maxHeight` | ne      | celé číslo                           | `21`          | Nejvyšší otvor, na který se může `*` roztáhnout                                                  |

Tři znaky nejsou bloky. `.` je otvor, ve kterém portál stojí, a rám bez něj je odmítnut. Mezera je buňka, na které rámu nezáleží, takže obklopení ve tvaru L se nakreslí tak, že se rohy nechají prázdné. `*` opakuje: řádek tvořený jen znakem `*` opakuje řádek nad sebou tolikrát, kolikrát to hráč postavil, a `*` uvnitř řádku stejným způsobem opakuje znak před ním. Může se opakovat i nulakrát, takže obrázek přečtený s vyškrtnutými všemi `*` je nejmenší věc, která se zapálí, a maxima výše jsou největší. Obrázek bez `*` je přesný a hráč musí postavit přesně to a nic jiného.

Svislý rám se najde na kterékoli vodorovné ose a v obou směrech, takže nezáleží na tom, kterým směrem stavitel stál. Vodorovný se najde ve všech čtyřech natočeních.

**Jak velký smí být, určuje balíček.** `maxWidth` a `maxHeight` jsou největší otvor, na který se `*` roztáhne, a přijato je cokoli menšího až po minimum, takže balíček sám rozhoduje, zda jeho brána končí na vanilla hodnotě 21, nebo na 4. Minimum určuje velikost hráče: stojící rám je odmítnut, pokud jeho otvor nemůže mít alespoň 1 na šířku a 2 na výšku, plochý alespoň 1 na 1, a obrázek, který této velikosti nikdy nemůže dosáhnout, je při načítání odmítnut se záznamem v logu, místo aby vznikl rám, kterým nikdo neprojde.

**Rám se hledá tím dráž, čím víc se může roztáhnout.** Pokud je v rámu řádkové `*` i sloupcové `*`, zkouší se každá kombinace až po obě maxima, takže rám roztažitelný oběma směry do 21 je 441 obrázků. Hledání se raději vzdá, než aby viselo, a uvede to v logu; to je znamení, že máš maximum snížit nebo jedno z roztažení vynechat.

**Nic nebrání tomu, aby rámem byl obsidián zapálený pazourkem a ocelí, ale ten má přednost.** Rám se hledá dříve, než předmět provede vlastní činnost, takže takový rám otevře dimenzi balíčku tam, kde by stál portál do Netheru. Zvol jiný blok nebo jiný zapalovač, aby vanilla portál zůstal nedotčen.

### Otevření dimenze rámem

*portály a brány*

`<namespace>/dimensions/*.json`

Dimenze se otevírá přes rám tím, že obsahuje sekci `portal`. Rám a to, čím se zapaluje, společně určují dimenzi, takže jeden tvar rámu může vést na několik míst podle toho, čím byl zapálen.

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| Klíč              | Povinné | Hodnota                                  | Výchozí                     | Co dělá                                                                                                                                                                                                                                        |
| ----------------- | ------- | ---------------------------------------- | --------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | ano     | seznam názvů rámů                        | žádný                       | Rámy, které tuto dimenzi otevírají                                                                                                                                                                                                             |
| `ignitedBy`       | ne      | název předmětu                           | `minecraft:flint_and_steel` | Co hráč drží, aby rám zapálil                                                                                                                                                                                                                  |
| `ignitedByFluid`  | ne      | název bloku tekutiny                     | žádný                       | Blok tekutiny, který se usadí v otvoru rámu nebo do něj teče, portál zapálí. Když je nastaven i `ignitedBy`, zapálí ho kterýkoli z nich. Když `ignitedBy` chybí, zapálí jen tekutina                                                           |
| `lightGate`       | ne      | název brány                              | žádný                       | Brána, která musí být otevřená, aby hráč rám zapalující mohl rám zapálit, jinak se nezapálí. Dimenze s `lightGate` nejde zapálit přes `ignitedByFluid`, protože tekutina nemá hráče, u kterého by se brána kontrolovala                        |
| `color`           | ne      | hexadecimální barva                      | bílá                        | Barva, kterou se portál vykreslí                                                                                                                                                                                                               |
| `return`          | ne      | `built`, `player` nebo `none`            | `built`                     | Zda je cesta zpět zajištěna, postavena hráčem, nebo není vůbec                                                                                                                                                                                 |
| `gate`            | ne      | název brány                              | žádný                       | Brána, která musí být otevřená, aby šlo projít                                                                                                                                                                                                 |
| `cooldown`        | ne      | celé číslo, ticky                        | `60`                        | Než může stejný hráč projít znovu                                                                                                                                                                                                              |
| `returnDimension` | ne      | id dimenze                               | `minecraft:overworld`       | Kam pošle zpět, nebo záložní cíl, když je `returnTo` `origin` a původní dimenze je neznámá nebo už neexistuje                                                                                                                                  |
| `returnTo`        | ne      | `fixed` nebo `origin`                    | `fixed`                     | `fixed` vždy pošle zpět do `returnDimension`. `origin` pošle zpět tam, odkud jsi přišel, včetně Netheru a Endu                                                                                                                                 |
| `landing`         | ne      | `surface` nebo `same`                    | `surface`                   | `same` přistane ve výšce, z které jsi odešel, v místnosti s podlahou                                                                                                                                                                           |
| `sameHeight`      | ne      | `absolute` nebo `window`                 | `absolute`                  | U `landing` `same`: `absolute` ponechá výšku, ze které jsi odešel, uvnitř podlahy a stropu cílového světa. `window` navíc přidá výškový posun terénu cílového světa, pro svět, jehož země leží výš nebo níž než svět, který jsi opustil        |
| `avoidStructures` | ne      | boolean                                  | `false`                     | `true`: příchod se odsune od struktury, která se obnovuje, a od místa kobky. `false`: může přistát uvnitř jedné z nich. V obou případech příchod nikdy nepřepíše truhlu, spawner ani nerozbitný blok a odsune se, kdyby jinak přepsal svůj rám |
| `torches`         | ne      | boolean                                  | `false`                     | `true`: při `landing` `same` a `platform` na `true` jsou v místnosti dvě pochodně. `false`: žádné pochodně nejsou                                                                                                                              |
| `useRange`        | ne      | celé číslo, bloky                        | `0`                         | Je-li hodnota větší než 0, hráč musí stát blízko výšky portálu, aby ho mohl použít                                                                                                                                                             |
| `mounted`         | ne      | boolean                                  | `true`                      | `true`: hráč sedící na něčem portál použít může. `false`: nemůže                                                                                                                                                                               |
| `entities`        | ne      | `players`, `all` nebo seznam názvů entit | `players`                   | Co smí vejít. `players`: jen hráči. `all`: každá entita. Seznam jako `["minecraft:pig"]`: hráči a tyto entity. Entity jiné než hráči ignorují `allow` a `gate`                                                                                 |
| `platform`        | ne      | boolean                                  | `true`                      | `true`: postavit při příchodu přistávací plošinu. S `landing` `same` je to podlaha přistávací místnosti. `false`: při příchodu se žádná plošina nestaví                                                                                        |
| `platformBlock`   | ne      | název bloku                              | kámen                       | Z čeho je ta plošina vyrobena                                                                                                                                                                                                                  |
| `sound`           | ne      | název zvuku                              | žádný                       | Přehraje se při průchodu. Viz [názvy zvuků](11-reference.md#seznamy-hodnot)                                                                                                                                                                    |
| `owned`           | ne      | boolean                                  | `false`                     | `true`: rozbít ho smí jen ten, kdo ho zapálil, a je odolný proti výbuchům. `false`: rozbít ho smí kdokoli                                                                                                                                      |
| `allow`           | ne      | `owner`, `team` nebo `everyone`          | `everyone`                  | Kdo ho smí použít. `owner`: jen hráč, který ho zapálil. `team`: majitel a hráči v jeho týmu na scoreboardu majitele. `everyone`: každý hráč. Portál bez zapsaného majitele pustí každého                                                       |

Blok, který stojí v otvoru, balíček nepíše. Dimenze se sekcí `portal` dostane vlastní, vykreslený herní texturou portálu pod `color`, do kterého se vchází a nepoužívá se rukou, a nerozbitný. Barva texturu násobí, stejně jako `tintindex`, takže `#C77DFF` zachová fialovou barvu Netheru a `#4CFFB0` ho promění v jedovatý. Pro portál, který vůbec není vanilla textura, napiš obyčejný blok `portal` s vlastní texturou, případně kreslenou jako [pixelová mapa](03-blocks-and-items-1.md#textury-zapsané-jako-pixelové-mapy), kde může `tint` přecházet mezi dvěma barvami.

`return` určuje, co se stane na druhé straně. `built` postaví stejný rám ve velikosti, kterou hráč postavil, a zapálí ho, což odpovídá chování vanilly. `player` nepostaví nic, ale dovolí zapálit tentýž rám tam, takže cestu domů je třeba najít a vytvořit. `none` rám v té dimenzi vůbec odmítne zapálit a cesta je jednosměrná.

**Jeden rám, několik dimenzí.** Dvojice rámu a předmětu, který ho zapaluje, určuje dimenzi, takže stejný `standing_gate` zapálený pazourkem a ocelí a zapálený vlastním zapalovačem balíčku otevírá dvě různá místa, každé s vlastní barvou. Dvě dimenze, které si nárokují stejný rám *a* stejný předmět, jsou chyba balíčku: druhá je odmítnuta a oznámí to v logu, místo aby jedna z nich tiše zvítězila.

Rozbití kteréhokoli bloku rámu portál zhasne, stejně jako ve vanille.

### Brány

*portály a brány*

`<namespace>/gates/*.json`

Cesta souboru je registrační název brány, který pak portál uvádí v `gate`.

Brána bez `dimension` může skrýt i nebeské těleso, viz [Vykreslovač oblohy](#vykreslovač-oblohy).

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| Klíč              | Povinné | Hodnota                               | Výchozí                          | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------- | ------- | ------------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | ne      | id dimenze                            | žádná                            | Dimenze, kterou hlídá. Brána bez ní nehlídá žádnou dimenzi a zamyká jen [průchody](03-blocks-and-items-1.md#průchody), které ji uvádějí                                                                                                                                                                                                                                                                                |
| `name`            | ne      | řetězec                               | název souboru                    | Zobrazuje se hráči                                                                                                                                                                                                                                                                                                                                                                                                     |
| `scope`           | ne      | `player`, `global`, `team`            | `player`                         | Jeden hráč po druhém, celý svět najednou, nebo celý tým toho, kdo ji otevřel (tým je strana ze složky `<namespace>/teams` balíčku; hráči se k ní připojí tím, že jsou uvedeni v jejím `players`, příkazem `/rdplserver team join <název>`, pokud strana nenastaví `joinable` na false, samotným `/rdplserver team join` k nejmenší straně s `balance` nebo losem `picks`, viz [Týmy](08-game-modes.md#kdo-se-připojí)) |
| `teamless`        | ne      | `player`, `refuse`                    | `player`                         | S rozsahem `team`: co dostane hráč bez týmu – vlastní odemčení, nebo odmítnutí                                                                                                                                                                                                                                                                                                                                         |
| `open`            | ne      | boolean                               | `false`                          | `true`: začíná otevřená. `false`: začíná zavřená                                                                                                                                                                                                                                                                                                                                                                       |
| `unlock`          | ne      | objekt                                |                                  | Co ji otevře. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                 |
| `unlockedMessage` | ne      | řetězec                               | `%dim% is now open`              | Zobrazí se, když se otevře                                                                                                                                                                                                                                                                                                                                                                                             |
| `blockedMessage`  | ne      | řetězec                               | `You need %item% to enter %dim%` | Zobrazí se, když odmítne                                                                                                                                                                                                                                                                                                                                                                                               |
| `safeReturn`      | ne      | boolean                               | `false`                          | `true`: hráč, který je vrácen, se položí na bezpečné místo ve světě, který se pokusil opustit: vedle své postele nebo nabité kotvy oživení tam, pokud ještě stojí, jinak do spawnu toho světa. `false`: vrácený hráč se na bezpečné místo nepřesouvá                                                                                                                                                                   |
| `requires`        | ne      | seznam id módů nebo namespaců balíčků | žádný                            | Brána se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                       |
| `portalBlocks`    | ne      | seznam názvů bloků                    | každý portál                     | Omezí bránu na tyto bloky portálu, takže jedna dimenze může mít hlídané dveře a otevřené                                                                                                                                                                                                                                                                                                                               |
| `environments`    | ne      | seznam názvů prostředí                | žádné                            | Brána odmítne, pokud na místě, kde hráč stojí, není aktivní jedno z těchto [prostředí](#prostředí). Čte se při každé kontrole brány. Prázdné nebo chybějící: bez kontroly. Čte se v dimenzi, ve které je hráč                                                                                                                                                                                                          |
| `stayMinutes`     | ne      | celé číslo                            | žádný                            | Časový rozpočet v minutách pro `dimension` brány. Čas ubývá, když je hráč v té dimenzi, po sekundách, a drží se s hráčem i přes odhlášení a restarty. Když je vyčerpán, hráč je vyslán ven a nový vstup do dimenze se odmítne, dokud se rozpočet nevrátí (viz `stayReset`). Potřebuje `dimension`; bez něj nebo s hodnotou 0 nebo menší log to řekne a brána nemá rozpočet                                             |
| `stayReset`       | ne      | `never`, `day`, `visit`               | `never`                          | Kdy se použitý čas vrátí. `never`: nevrátí se. `day`: na začátku každého nového dne v overworldu. `visit`: pokaždé, když hráč byl mimo dimenzi, takže každá návštěva začíná s plným rozpočtem. Jiné slovo se zapíše do logu a použije se `never`                                                                                                                                                                       |
| `stayMessage`     | ne      | řetězec                               | `%dim%: %time% left`             | Zobrazí se na action baru, jak rozpočet ubývá. `%dim%` je `name` brány a `%time%` zbývající čas v minutách a sekundách, například `0:30`                                                                                                                                                                                                                                                                               |
| `stayWarn`        | ne      | seznam celých čísel                   | `[60, 30, 10, 5, 4, 3, 2, 1]`    | Počet zbývajících sekund, při nichž se ukáže `stayMessage`. Prázdný seznam ji nikdy neukáže. Položka, která není číslo, se přeskočí                                                                                                                                                                                                                                                                                    |
| `onExpire`        | ne      | objekt                                | žádný                            | Co se stane, když je rozpočet vyčerpán. Viz níže                                                                                                                                                                                                                                                                                                                                                                       |
| `seasonsIn`       | ne      | název dimenze                         | hráčova dimenze                  | Jen s `seasons`: dimenze balíčku, jejíž hodiny ročních období se čtou, například `mypack:ruby_realm`. Prostředí se vždy čtou tam, kde hráč stojí                                                                                                                                                                                                                                                                       |
| `dropOnLeave`     | ne      | `true` nebo objekt                    | žádný                            | Označí, co hráč v dimenzi získá, a zahodí to, když odejde. `true` vezme každou výchozí hodnotu níže. Potřebuje `dimension`; bez něj log to řekne a nic se neoznačí                                                                                                                                                                                                                                                     |
| `when`            | ne      | objekt                                | žádný                            | Podmínka jako v `when` karty, kontrolovaná, když se hráč pokusí projít. Její člen `script` (`script` nebo `scriptFile`, s `args` a `include`) hráče odmítne, když skript vrátí nepravdivou hodnotu. Selhávající skript nikoho neodmítne                                                                                                                                                                                |

`unlock` přijímá `hold` (předmět, který je třeba držet), `holdIn` (`inventory`, výchozí, nebo `contents`: s `contents` se předmět počítá i tehdy, když leží uvnitř váčku nebo jiného kontejnerového předmětu, který hráč nese, ne jen volně v inventáři), `consume` s `consumeCount` (`1`), `craft` (předmět, který musel být vyroben), `smelt` (předmět vyjmutý z pece), `advancement` a `killed` (název entity; brána se otevře tomu, kdo jednu zabije, takže boss může držet klíč ke světu) s `killedCount` (`1`), když jedna nestačí, počítáno za každého hráče zvlášť nebo za celý svět podle `scope`. `killedRank` (název hodnosti moba) počítá jen zabití moba, na kterém tato hodnost padla. Přidání `killedDrops` (název předmětu) způsobí, že započtená zabití položí tento předmět zabijákovi k nohám místo otevření brány a počítání začne znovu, takže klíč lze získat opakovaně a předat někomu, kdo o něj nebojoval; podmiň bránu předmětem `hold` nebo `consume` téhož předmětu, aby se z něj stal klíč. `%item%`, `%mob%` a `%dim%` se doplní za tebe. Klíč, který padá z moba, nepotřebuje nic zvláštního: dej mobovi drop a podmiň bránu pomocí `hold` nebo `consume`. `team` a `objective` se `scoreAtLeast` ji otevřou hráči v tomto týmu na scoreboardu, jehož skóre v daném cíli je alespoň tolik – stejné podmínky, jaké bere `when` u karty; každá z nich platí i samostatně. Kontrolují se ve chvíli, kdy hráč prochází, a brána se pak otevře v rámci svého rozsahu jako při každém jiném odemčení. S rozsahem `team` patří odemčení týmu toho, kdo ji otevřel: projde každý v týmu, i ten, kdo se přidá později, a hráč bez týmu si ji odemkne jen pro sebe. `teamAndScore` určuje, jak se ty dvě počítají: `alone` (výchozí) jim dovolí otevřít bránu samy, kdežto `with` z nich udělá další podmínku, takže se brána otevře až po splnění jiného klíče odemčení, a to jen hráči, který je zároveň v tom týmu s tím skóre. `killedTally` nastavené na `team` počítá do `killedCount` všechna zabití týmu toho, kdo zabíjí, dohromady, místo aby počítalo každého hráče zvlášť (`player`, výchozí); kdo není v žádném týmu, počítá dál sám. `teamless` nastavené na `refuse` u brány s rozsahem `team` odmítne hráče bez týmu, místo aby si ji odemkl jen pro sebe (`player`, výchozí).

| Klíč           | Typ                         | Výchozí     | Co dělá                                                                                                                   |
| -------------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | id předmětu                 | žádný       | Předmět, který musí hráč držet                                                                                            |
| `holdIn`       | `inventory` nebo `contents` | `inventory` | Where `hold` looks: `inventory` jen v hráčově inventáři, `contents` navíc uvnitř měšce nebo jiného kontejneru, který nese |
| `smelt`        | id předmětu                 | žádný       | Předmět, který musí hráč vyndat z pece                                                                                    |
| `craft`        | id předmětu                 | žádný       | Předmět, který musí mít hráč vyrobený                                                                                     |
| `consume`      | id předmětu                 | žádný       | Předmět, který se hráči vezme k otevření brány                                                                            |
| `consumeCount` | celé číslo, 1 a více        | `1`         | Kolik kusů `consume` se bere                                                                                              |
| `advancement`  | id postupu                  | žádný       | Postup, který musí hráč mít                                                                                               |
| `killed`       | id entity                   | žádný       | Entita, jejíž zabití otevírá bránu                                                                                        |
| `killedCount`  | celé číslo, 1 a více        | `1`         | Kolik zabití `killed` je potřeba                                                                                          |
| `killedRank`   | název hodnosti moba         | žádný       | Počítá jen zabití moba, který padl na tuto hodnost                                                                        |
| `killedDrops`  | id předmětu                 | žádný       | Započtená zabití místo otevření brány položí tento předmět zabijákovi k nohám                                             |
| `team`         | název týmu                  | žádný       | Tým na tabulce skóre, ve kterém musí být hráč                                                                             |
| `objective`    | název cíle                  | žádný       | Cíl tabulky skóre, který kontroluje `scoreAtLeast`                                                                        |
| `scoreAtLeast` | celé číslo                  | žádný       | Nejnižší skóre v `objective`, které hráč musí mít                                                                         |

`unlock` také přijímá `worn`, název předmětu, který hráč musí mít na sobě: v jednom ze čtyř slotů brnění, nebo ve slotu Curios, když je Curios nainstalován. `worn` bere id předmětu bez metadat a předmět se změněnými daty se počítá jen tehdy, když je název prostý předmět. Dokud hráč předmět nosí, brána je pro něj otevřená. Ve výchozím nastavení projití portálem nebo portway s předmětem na sobě odemkne bránu také natrvalo v jejím rozsahu, jako každé jiné odemčení. Nastavení `each` v `unlock` na `true` to vypne: předmět se musí nosit pokaždé, nic se nepamatuje a sundání jej bránu zase zavře. `%item%` v `blockedMessage` ukáže název předmětu, když je `worn` jediné, co brána vyžaduje. Název předmětu, který neexistuje, se zaloguje a brána se pak nedá otevřít nošením. `each` bez `worn` se zaloguje a nedělá nic.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` přijímá také `data`, jednu kontrolu nebo seznam jako v [Synchronizovaná data](05-creatures-and-hazards.md#synchronizovaná-data). Bránu neotevírá: je to další podmínka, která se kontroluje při každém pokusu hráče projít, takže brána, která je otevřená nebo už hráči odemčená, ho stále otočí zpět s `blockedMessage`, dokud kontrola neplatí.

**Časový rozpočet.** `onExpire` přijímá tyto klíče. Jeho členy se skripty fungují stejně jako v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici).

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| Klíč         | Povinné | Hodnota                     | Výchozí                    | Co dělá                                                                                                                                                                                                                                                                     |
| ------------ | ------- | --------------------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exit`       | ne      | logická hodnota             | `true`                     | `true`: přesune hráče do postele nebo na spawn světa v Overworldu. Nejdřív sundá případné vozidlo a předměty z truhly vozidla jdou s ním. `false`: hráč se nepřesune. Když přesun selže, log varuje                                                                         |
| `function`   | ne      | id funkce                   | žádný                      | Spustí tuto funkci jako hráč po zprávě                                                                                                                                                                                                                                      |
| `script`     | ne      | text JavaScriptu            | žádný                      | Vložený skript spuštěný jako hráč, když rozpočet dojde, před zprávou a `function`. Skript, který vrátí `"cancel"`, nechá hráče zůstat po zbytek toho pobytu: nebude vyslán ven a nespustí se ani zpráva, ani `function`. Selhávající skript se zapíše do logu a nic nezmění |
| `scriptFile` | ne      | soubor `.js` pod `scripts/` | žádný                      | Běží jako `script`, ze souboru v balíčku. Uveď jen jeden z `script` a `scriptFile`, ne oba                                                                                                                                                                                  |
| `args`       | ne      | objekt                      | žádný                      | Předá se skriptu jako `args`                                                                                                                                                                                                                                                |
| `include`    | ne      | soubor nebo seznam souborů  | žádný                      | Soubory `.js` pod `scripts/`, které běží první, ve stejném rozsahu jako skript                                                                                                                                                                                              |
| `message`    | ne      | řetězec                     | `Your time in %dim% is up` | Zobrazí se na action baru, když rozpočet dojde, a znovu pokaždé, když se hráč pokusí vstoupit, zatímco je vyčerpán. `%dim%` je `name` brány. Prázdné nezobrazí nic                                                                                                          |

**Kořist, která zůstane.** S `dropOnLeave` se označí předmět, který hráč během pobytu v dimenzi sebere, vyrobí, vytaví nebo vyndá z kontejneru. Když hráč dimenzi opustí, každý označený předmět, který nese, upadne tam, kde stál, s krátkou prodlevou, než jde znovu sebrat, a ukáže se `message`. Označený předmět uvnitř krabice shulker nebo jiného kontejneru předmětů se počítá a loď nebo vozík s označenými předměty nemůže odjet. Označený předmět nese tag, dokud nespadne, takže se neslučuje s neoznačeným. Hráč, který zemře se zapnutým `keepInventory`, nechá označené předměty upadnout tam, kde zemřel. Co hráč nese, znamená jeho inventář, brnění a ruce, truhlu na vozidle, na kterém jede, a sloty, které nosí Curios. `dropOnLeave` přijímá tyto klíče.

| Klíč         | Povinné | Hodnota               | Výchozí                        | Co dělá                                                                                                                                                                                       |
| ------------ | ------- | --------------------- | ------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | ne      | seznam názvů předmětů | žádný                          | Předměty, které se nikdy neoznačí, zapsané jako `modid:name`, a shodují se s předmětem bez ohledu na jeho data. Název, který není známým předmětem nebo nemá `modid:`, se zaloguje a ignoruje |
| `enderChest` | ne      | logická hodnota       | `true`                         | `true`: označené předměty v hráčově truhle na Ender spadnou také, když odejde. `false`: zůstanou v ní. Smrt s `keepInventory` truhlu na Ender nikdy nezahodí                                  |
| `message`    | ne      | řetězec               | `Loot from %dim% stays behind` | Zobrazí se na action baru, když spadl aspoň jeden předmět. `%dim%` je `name` brány a `%count%` počet předmětů. Prázdné nezobrazí nic                                                          |

Brány hlídají i herní vlastní dimenze: brána, jejíž `dimension` je `minecraft:the_nether`, stojí před každým portálem do Netheru.

**Brány pro průchody.** [Průchod](03-blocks-and-items-1.md#průchody) uvádí bránu v `gate` a zůstává pro hráče zamčený, dokud pro něj brána není otevřená, se stejnými rozsahy, pravidly odemčení a zprávami jako u portálu. Uveď stejnou bránu u všech průchodů jedné sítě, aby se síť zamkla jako celek. Chceš-li bránu otevřít spotřebováním předmětu u průchodu, uveď blok průchodu v `portalBlocks` a dej bráně předmět `consume`. Tato brána nemá `dimension` a blok průchodu ji uvádí takto: `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` ukáže u brány bez dimenze `-`.

**Ad Astra.** Na 1.20.1 a 1.21.1 je planeta za bránou skrytá na planetární obrazovce Ad Astry pro hráče, kterého brána nepouští, a přistání tam je odmítnuto. Stavbu stanice za bránou server odmítne, ale tlačítko „+“ stanice zůstává vykreslené, zatímco je rodič za bránou. Viz [Planety Ad Astra](#planety-ad-astra).

## Hluboký svět

*svět*

Overworld může být vyšší nebo hlubší, než ho dělá hra, a prostor, který se otevře pod terénem, se vyplní vlastním generováním. Dělají to čtyři klíče `terrain` v bloku `settings` šablony světa jako ostatní; dimenze balíčku to dělá pomocí `minHeight` a `maxHeight` ve vlastním `terrain`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| Klíč             | Hodnota                                                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                |
| ---------------- | ---------------------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | celé číslo, násobek 16, až do -2032                        | `-64`   | Nejnižší blok Overworldu. Herní dno je -64; nižší vytvoří hluboký svět pod vanilla terénem, plný kámen, dokud ho vrstva worldgenu nevyřeže nebo `noiseCaves` nesnese herní jeskyně dolů. Uplatní se jen přes vygenerovanou předvolbu, takže svět vytvořený před balíčkem si výšku ponechá                                              |
| `worldMaxHeight` | celé číslo, násobek 16, až do 2032 a nejvýše 4064 nad dnem | `320`   | Blok nad vrcholem Overworldu. Herní vrchol je 320; vyšší nechá nad vanilla terénem otevřenou oblohu                                                                                                                                                                                                                                    |
| `deepStone`      | název bloku                                                | žádný   | Blok, z něhož je svět pod vanilla terénem, když dno klesne pod -64, například vlastní břidlice balíčku. Přechází do břidlice přes osm vrstev pod -64, tak jako břidlice přechází do kamene. Prázdné ponechá kámen                                                                                                                      |
| `noiseCaves`     | `off`, `deep` nebo `world`                                 | `off`   | Kde herní jeskyně, tunely, nudle a aquifery pokračují, když dno klesne pod -64: `off` nechá svět pod vanilla terénem plný hlubokého kamene, který vyřeže vrstva worldgenu, `deep` je donese až ke dnu s lávovými jezery přesunutými do jeho spodních deseti vrstev, `world` znamená v této verzi totéž, protože vanilla terén je už má |

Hluboký svět je místo, kde dělají svou práci položky worldgenu, oblasti jeskyní a skupiny tvrdosti balíčku: `minHeight` a `maxHeight` u položky sahají tak hluboko, kam sahá dno. Vlastní umístěné prvky hry zůstávají u vanilla terénu: ten, jehož výška se počítá od dna světa, mezi nimi herní diamanty a nižší redstone, se stále počítá od -64 a umístění, které by padlo pod -64, se vynechá, stejně jako ve světě, jehož dno je -64. Klíče z 1.12.2 `deepRavines`, `oreVeins` a samotný svět rubic tu nemají protějšek, protože generování tohoto enginu už sahá od dna ke stropu.

## Nebeská země

*svět*

Při `worldMaxHeight` nad 320 lze otevřenou oblohu nad vanilla terénem zaplnit vlastní zemí. Zapíná ji `skyStone` a tvaruje ji herní vlastní šum jeskyní: co by dole byla jeskyně, je nahoře pevné, takže se obloha shlukuje do plovoucích ostrovů. Klíče patří do bloku `settings` šablony světa; dimenze balíčku s `maxHeight` nad 320 je přijímá také.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| Klíč           | Hodnota                | Výchozí   | Co dělá                                                                                                                                                                                                                                                                                              |
| -------------- | ---------------------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | název bloku            | žádný     | Blok, z něhož je nebe nad vanilla terénem, když `worldMaxHeight` přesáhne 320, tvarovaný do plovoucí země herním vlastním šumem jeskyní, takže co je dole jeskyně, je nahoře ostrov. Svrchní a podkladový blok pod ním pocházejí z povrchového pravidla každého biomu. Prázdné nechá oblohu prázdnou |
| `skyShape`     | `islands` nebo `caves` | `islands` | Do čeho se obloha nad vanilla terénem tvaruje: `islands` pro plovoucí zemi, nebo `caves` pro pevnou skálu s prokopanými jeskyněmi. Použije se, jen když `skyStone` uvádí blok                                                                                                                        |
| `skyIslands`   | číslo, -1.0 až 1.0     | `0.5`     | Jak ochotně se obloha shlukuje do ostrovů, od -1 pro téměř souvislou zemi po 1 pro prázdnou oblohu. Nižší rozprostře zemi po větší části oblohy, vyšší nechá méně a menších kusů. Použije se, jen když `skyStone` uvádí blok a `skyShape` je `islands`                                               |
| `skyThickness` | číslo, 0.0 až 8.0      | `2.0`     | Jak pevný je nebeský ostrov. Vyšší ostrovy vyplní, nižší je vyduté a jejich okraje ztenčí do ztracena. Použije se, jen když `skyStone` uvádí blok a `skyShape` je `islands`                                                                                                                          |
| `skyHeights`   | seznam dvou čísel      | prázdný   | Nejnižší a nejvyšší blok, kterého smí nebeská země dosáhnout. Prázdné vyplní celý svět nad vanilla terénem. Použije se, jen když `skyStone` uvádí blok                                                                                                                                               |
| `skyAnimals`   | boolean                | `true`    | `true`: na nebeské zemi nad vanilla terénem, především na nebeských ostrovech, se přirozeně spawnují jiné moby než monstra. `false`: nechá zvířata, netopýry a každého jiného moba, který není monstrum, na zemi dole. Líhně to neovlivní. Klíč skupiny `spawning`                                   |

`skyStone` a `skyShape` přijímají také seznam, kde holá hodnota pokrývá každou dimenzi a položka zapsaná jako `dimension=value`, například `mypack:skylands=caves`, nastaví jen tu dimenzi. `skyStone`, `skyIslands` a `skyThickness` v souboru biomu mění nebeskou zemi nad tím biomem a v oblasti jeskyní ji mění uvnitř oblasti, nad biomem; oblast jeskyní dosáhne na oblohu jen tam, kde její `maxHeight` přesáhne 320. Nebeská země nikdy nezačíná pod 320 a její vrch zůstává mimo strop světa. Herní prvky země pod ostrovem stále najdou zem pod ním a každý ostrov dostane rostliny, stromy a zvířata svého biomu.

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](05-creatures-and-hazards.md) · [Další →](06-the-world-2.md)
