[Obsah](../../HOWTO.md#čeština) · [← Předchozí](06-the-world-2.md) · [Další →](08-game-modes.md)

# Generování světa

## Položky worldgenu

*generování světa*

`<namespace>/worldgen/*.json`

Cesta souboru pojmenovává položku a tvary `belt` a `field` z ní odvozují svůj šum, takže přejmenování souboru posune to, co generuje.

Popisuje něco, co se generuje. Každá položka je **tvar** umístěný **rozptylem**, filtrovaný tím, kde je povoleno.

```json
{
  "block": "mypack:ruby_ore",
  "meta": 0,
  "blocks": [
    { "block": "mypack:ruby_ore", "meta": 0, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "magenta" } }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": [0],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:extreme_hills"],
  "biomeTypes": ["MOUNTAIN"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "prospectAs": "Hematite",
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Povinný je pouze `block`; vše ostatní lze vynechat a vezme se výchozí hodnota. `blocks` nahrazuje `block`, když jeden nestačí, a má níže vlastní příklad.

### Co umisťuje

*položky worldgenu*

| Klíč       | Povinné | Hodnota                         | Výchozí                 | Co dělá                                                                                                    |
| ---------- | ------- | ------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------- |
| `block`    | ano     | název bloku                     |                         | Co se umisťuje                                                                                             |
| `meta`     | ne      | celé číslo                      | `0`                     | Která varianta toho bloku                                                                                  |
| `blocks`   | ne      | seznam objektů                  | žádný                   | Vážený seznam, používaný místo jednoho bloku. Viz níže                                                     |
| `size`     | ne      | celé číslo nebo rozsah          | `8`                     | Kolik bloků umístí jeden pokus, nebo jak velký je tvar s poloměrem                                         |
| `attempts` | ne      | celé číslo nebo rozsah          | `8`                     | Kolikrát na chunk se to zkouší                                                                             |
| `sparse`   | ne      | boolean                         | `false`                 | `true`: rozptýlí bloky místo jejich shlukování. `false`: jsou sbalené u sebe                               |
| `shape`    | ne      | objekt                          | `{ "type": "cluster" }` | Tvar, který zaujme. Viz [Tvary](#tvary)                                                                    |
| `spread`   | ne      | objekt                          | `{ "type": "even" }`    | Kam se umisťuje. Viz [Rozptyly](#rozptyly)                                                                 |
| `replace`  | ne      | seznam názvů bloků nebo objektů | `["minecraft:stone"]`   | Co smí nahradit. Viz níže                                                                                  |
| `adjacent` | ne      | seznam názvů bloků nebo objektů | žádný                   | Umístí se, jen když je jeden z nich mezi 26 bloky dotýkajícími se místa. Stejné tři formy jako u `replace` |

### Kde se smí generovat

*položky worldgenu*

| Klíč                     | Povinné | Hodnota                 | Výchozí       | Co dělá                                                                                                                                                                                                                                                                 |
| ------------------------ | ------- | ----------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | ne      | celé číslo              | `0`           | Nejnižší y, na které umístí                                                                                                                                                                                                                                             |
| `maxHeight`              | ne      | celé číslo              | `64`          | Nejvyšší y, na které umístí                                                                                                                                                                                                                                             |
| `snap`                   | ne      | `floor` nebo `ceiling`  | žádný         | Nejprve přesune každý pokus svisle k nejbližší podlaze nebo stropu jeskyně                                                                                                                                                                                              |
| `snapDepth`              | ne      | celé číslo              | `0`           | Jak daleko za povrch se `snap` pak posune, dolů od podlahy a nahoru od stropu. `0` zůstane ve volném prostoru u povrchu, `1` je samotný blok povrchu, `2` ten za ním. Co smí přepsat, stále řídí `replace`, takže takto balíček pruhuje blok těsně pod zemí místo na ní |
| `dimensions`             | ne      | seznam ID nebo názvů    | každá dimenze | V kterých dimenzích běží, podle ID nebo `namespace:name` souboru dimenze balíčku                                                                                                                                                                                        |
| `dimensionsAreBlacklist` | ne      | boolean                 | `false`       | `true`: změní tento seznam na ty, kterým se vyhnout. `false`: tento seznam určuje, které dimenze jsou povolené                                                                                                                                                          |
| `biomes`                 | ne      | seznam názvů biomů      | každý biom    | V kterých biomech běží. Holé jméno se čte nejprve v namespace samotného balíčku, pak jako `minecraft`                                                                                                                                                                   |
| `biomeTypes`             | ne      | seznam typů ze slovníku | žádný         | Biomy podle typu, například `FOREST` nebo `NETHER`                                                                                                                                                                                                                      |
| `biomesAreBlacklist`     | ne      | boolean                 | `false`       | `true`: změní tyto seznamy na ty, kterým se vyhnout. `false`: tyto seznamy určují povolené biomy                                                                                                                                                                        |
| `minTemperature`         | ne      | desetinné číslo         | `-100.0`      | Nejchladnější biom, ve kterém se bude generovat                                                                                                                                                                                                                         |
| `maxTemperature`         | ne      | desetinné číslo         | `100.0`       | Nejteplejší biom, ve kterém se bude generovat                                                                                                                                                                                                                           |
| `minRainfall`            | ne      | desetinné číslo         | `-100.0`      | Nejsušší biom, ve kterém se bude generovat                                                                                                                                                                                                                              |
| `maxRainfall`            | ne      | desetinné číslo         | `100.0`       | Nejvlhčí biom, ve kterém se bude generovat                                                                                                                                                                                                                              |
| `minDistanceFromSpawn`   | ne      | celé číslo, bloky       | `0`           | Jak daleko od spawnu světa, než začne                                                                                                                                                                                                                                   |
| `caveRegions`            | ne      | seznam názvů oblastí    | žádný         | Generuje se jen uvnitř těchto [oblastí jeskyní](06-the-world-2.md#oblasti-jeskyní)                                                                                                                                                                                      |

### Povrchové stopy a následovníci

*položky worldgenu*

| Klíč              | Povinné | Hodnota                           | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ------- | --------------------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | ne      | seznam `block=weight`             | žádný         | Bloky rozházené po povrchu nad vygenerovanou žílou, aby hráč poznal, co leží pod zemí; vyber je podle obsahu žíly. `empty=weight` nechá místo holé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `indicatorCount`  | ne      | celé číslo nebo rozsah            | `1`           | Kolik míst na povrchu dostane každá vygenerovaná žíla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `indicatorSpread` | ne      | celé číslo, bloky                 | `0`           | Jak daleko za půdorys žíly smí ukazatel dopadnout                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `then`            | ne      | seznam `name=weight` nebo objektů | žádný         | Položky worldgenu, které vyrostou z této hned po jejím vygenerování, k ní připojené: počátek následovníka je umístěn těsně za okraj této žíly, ve směru daném `thenSpread` a `thenDepth`, takže se dotýkají. Položka je `name=weight`, nebo objekt s `name`, `weight` a vlastním `spread` a `depth` (celé číslo nebo rozsah), které přepíší hodnoty žíly jen pro tohoto následovníka, takže jeden seznam může poslat diamantový hrot dolů a větev do strany. Holé jméno se čte v namespace tohoto balíčku, `empty=weight` nezařadí nic. Následovník si ponechává vlastní tvar, bloky, velikost a `replace`, ale přeskakuje vlastní pokusy, šanci, výškové pásmo a biomové brány a může sám nést `then`, jak hluboko balíček chce; položka, která už byla vygenerována ve stejném řetězci, jej zastaví |
| `thenCount`       | ne      | celé číslo nebo rozsah            | `1`           | Kolik různých následovníků se z toho seznamu vybere na každou vygenerovanou žílu, každá položka nejvýše jednou, takže počet rovný délce seznamu vypěstuje všechny                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `thenSpread`      | ne      | celé číslo, bloky                 | poloměr tvaru | Jak daleko do strany se smí naklonit směr, ve kterém následovník roste, losováno od minus této hodnoty do plus této hodnoty                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `thenDepth`       | ne      | celé číslo nebo rozsah            | `0`           | Jak daleko dolů (záporné) nebo nahoru se směr naklání. `0` bez bočního náklonu pověsí následovníka rovně dolů                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `prospectAs`      | ne      | řetězec                           | název souboru | Jak tuto položku pojmenuje průzkumný předmět ve svém hlášení, např. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

### Retrogen a požadavky

*položky worldgenu*

| Klíč          | Povinné | Hodnota                               | Výchozí            | Co dělá                                                                                       |
| ------------- | ------- | ------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------- |
| `retrogen`    | ne      | boolean                               | `false`            | `true`: generuje také do chunků, které už existují. `false`: existující chunky se nechají být |
| `retrogenKey` | ne      | řetězec                               | klíč z konfigurace | Přepíše klíč retrogenu jen pro tuto položku                                                   |
| `requires`    | ne      | seznam id módů nebo namespace balíčků | žádný              | Položka se přeskočí, pokud nejsou přítomny všechny                                            |

### Vážené bloky

*položky worldgenu*

`blocks` nahrazuje `block`, když jedna položka nestačí. Váhy jsou relativní, takže 80 a 20 je čtyři ku jedné.

```json
{
  "blocks": [
    { "block": "minecraft:wool", "meta": 2, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "lime" } }
  ]
}
```

| Klíč         | Povinné | Hodnota                      | Výchozí | Co dělá                                                             |
| ------------ | ------- | ---------------------------- | ------- | ------------------------------------------------------------------- |
| `block`      | ano     | název bloku                  |         | Co se umisťuje                                                      |
| `meta`       | ne      | celé číslo                   | `0`     | Která varianta                                                      |
| `weight`     | ne      | celé číslo                   | `1`     | Jak často je tento vybrán oproti ostatním                           |
| `properties` | ne      | objekt: vlastnost na hodnotu | žádný   | Vlastnosti stavu bloku podle názvu, pro stavy bez vlastních metadat |

`block` a `meta` jsou na nejvyšší úrovni souboru stále povinné, i když se používá `blocks`; dobrou hodnotou je první položka.

### Cíle nahrazení

*položky worldgenu*

`replace` je seznam a každá položka má jednu ze tří forem.

```json
{
  "replace": [
    "minecraft:stone",
    "minecraft:stone:3",
    { "block": "minecraft:stone", "properties": { "variant": "andesite" } },
    { "block": "minecraft:stone", "meta": 5 }
  ]
}
```

| Forma            | Příklad                                                                   | Co odpovídá                   |
| ---------------- | ------------------------------------------------------------------------- | ----------------------------- |
| Název            | `"minecraft:stone"`                                                       | Každý stav toho bloku         |
| Název a metadata | `"minecraft:stone:3"`                                                     | Jen tato metadata, zde diorit |
| Objekt           | `{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }` | Jen tento stav                |

Objektová forma přijímá také `meta` místo `properties`, což je totéž jako forma s dvojtečkou. Pro generování v otevřeném prostoru použij `"minecraft:air"`.

### Sousední bloky

*položky worldgenu*

`adjacent` přijímá stejné tři formy jako `replace` a přidává k němu druhou podmínku: místo se použije, jen když alespoň jeden z 26 dotýkajících se bloků, tedy stěn, hran a rohů, odpovídá seznamu. Když chybí, nic se nekontroluje.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Tím se síra umístí do pískovce jen tam, kde je už otevřený do jeskyně nebo na povrch, a zasypaný pískovec zůstane nedotčen. Sousedé v chuncích, které ještě neexistují, se berou jako neodpovídající a nečtou se, takže kontrola nikdy nezpůsobí vygenerování chunku.

Respektuje ho každý tvar, protože je součástí rozhodování, zda lze vzít jediný blok. `geode` pojmenovává svou kůru a výplň zvlášť a ty dva se umisťují bez kontroly.

Položka, která pojmenovává jen neregistrované bloky, se přeskočí s chybou, místo aby se generovala všude.

### Položky následovníků

*položky worldgenu*

Položka v seznamu `then` položky worldgenu je jméno s váhou, nebo objekt, když tento následovník potřebuje vlastní směr.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Klíč     | Povinné | Hodnota                | Výchozí              | Co dělá                                                                                         |
| -------- | ------- | ---------------------- | -------------------- | ----------------------------------------------------------------------------------------------- |
| `name`   | ano     | název položky          |                      | Položka worldgenu, která z této vyroste. Holé jméno se čte v namespace tohoto balíčku           |
| `weight` | ne      | celé číslo             | `1`                  | Jak často je tento následovník vybrán oproti ostatním v seznamu                                 |
| `spread` | ne      | celé číslo, bloky      | `thenSpread` položky | Jak daleko do strany se smí směr tohoto následovníka naklonit, jen pro tuto položku             |
| `depth`  | ne      | celé číslo nebo rozsah | `thenDepth` položky  | Jak daleko dolů, záporně, nebo nahoru se směr tohoto následovníka naklání, jen pro tuto položku |

`name=weight` je krátká forma objektu jen s těmito dvěma a `empty=weight` nezařadí nic. Protože `spread` a `depth` jsou na položku, může jeden seznam poslat diamantový hrot rovně dolů a větev do strany z téže žíly.

## Tvary

*generování světa*

Blok `shape` s klíčem `type`. Klíče neuvedené u daného typu ten typ ignoruje.

Každý klíč najednou. Skutečný soubor obsahuje jen ty, které potřebuje. Klíč označený pro jeden typ čte jen tento typ.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "middle": "mypack:calcite",
    "budding": "mypack:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "mypack:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.95,
    "fill": "minecraft:glowstone",
    "surface": ["minecraft:grass"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "mypack:chests/crypt",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

| Typ          | Co vytváří                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cluster`    | Výchozí shluk, žíla rudy. Používá `size`                                                                                                                                                                                                                                                                                                                           |
| `largevein`  | Dlouhá křivolaká žíla s větvemi. Používá `size`                                                                                                                                                                                                                                                                                                                    |
| `plate`      | Plochý disk                                                                                                                                                                                                                                                                                                                                                        |
| `geode`      | Dutá kapsa s kůrou                                                                                                                                                                                                                                                                                                                                                 |
| `decoration` | Rozptyl po povrchu, například květiny nebo houby. Používá `size`                                                                                                                                                                                                                                                                                                   |
| `tree`       | Celý strom                                                                                                                                                                                                                                                                                                                                                         |
| `vines`      | Liány na tom, co už tam je. Používá `size`                                                                                                                                                                                                                                                                                                                         |
| `basin`      | Mísa, která se k prostředku prohlubuje                                                                                                                                                                                                                                                                                                                             |
| `spire`      | Zužující se sloup                                                                                                                                                                                                                                                                                                                                                  |
| `nodule`     | Hrubá koule                                                                                                                                                                                                                                                                                                                                                        |
| `vent`       | Úzký sloup, který se zastaví, když na něco narazí                                                                                                                                                                                                                                                                                                                  |
| `imprint`    | Jedna z tvých šablon `.nbt`. Šablona, která se vejde do chunku, se posune tak, aby dopadla celá do právě stavěného chunku a nezasahovala do souseda, který ještě nevznikl, ať je otočená jakkoli; větší než chunk se umístí jen tam, kde okolní země už existuje                                                                                                   |
| `belt`       | Shluk rozprostřený přes několik chunků, pro kamenné oblasti                                                                                                                                                                                                                                                                                                        |
| `field`      | Žíly vypočítané pro každý blok najednou, sdílející svůj tvar se skupinami tvrdosti                                                                                                                                                                                                                                                                                 |
| `vein`       | Ložisko vypočítané jako šumové pole podle seedu kolem počátku, tak jak to dělá Immersive Geology: každý chunk zapíše svůj vlastní řez každé žíly, kterou zasahuje jejích 24 bloků dosahu, takže se nic nekaskáduje, a `/rdplserver vein` dokáže říct, kde žíla bude, než vznikne země. Používá `size`, `attempts`, `rarity` a výškové pásmo; `pattern` volí vzhled |
| `spring`     | Tekutina prosakující ze stěny jeskyně: umístí se tam, kde nahoře, dole a na třech stranách je skála a jedna strana je otevřená, a nastaví se jako tekoucí                                                                                                                                                                                                          |

### Velikost a tvar

*tvary*

| Klíč            | Používá                                        | Hodnota                      | Výchozí                          | Co dělá                                                                                                                                                                                    |
| --------------- | ---------------------------------------------- | ---------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`          | všechny                                        | jeden z výše uvedených tvarů | `cluster`                        | Který tvar                                                                                                                                                                                 |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | celé číslo nebo rozsah       | `6`, pro belt `32`               | Jak je široký. Nejvyšší hodnota je `8` pro plate, spire, nodule a vent, `16` pro basin; hodnota nad nejvyšší se zaloguje jako jedno varování a ořízne se na ni. Belt nejvyšší hodnotu nemá |
| `height`        | plate, geode, basin, spire, vent, tree         | celé číslo nebo rozsah       | `1`, `8` pro geode, `5` pro tree | Jak je vysoký nebo tlustý                                                                                                                                                                  |
| `width`         | geode                                          | celé číslo nebo rozsah       | `12`                             | Celkové rozpětí kapsy                                                                                                                                                                      |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                         | Jeho půdorys                                                                                                                                                                               |
| `slim`          | plate, largevein, nodule                       | boolean                      | `false`                          | `true`: Plate: o jednu vrstvu tenčí. Largevein: větve o jednom bloku. Nodule: dutá skořápka. `false`: plate a largevein si ponechají plnou tloušťku a větve, nodule zůstane plný           |
| `hanging`       | spire, vent                                    | boolean                      | `false`                          | `true`: roste dolů ze stropu místo nahoru z podlahy. `false`: roste nahoru z podlahy                                                                                                       |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                       | Jak se šířka směrem ke špičce zužuje. `straight` se zužuje rovnoměrně, `bell` drží šířku dole a pak prudce klesá, `needle` se hned zúží do dlouhé špičky                                   |
| `outline`       | geode                                          | název bloku                  | žádný                            | Blok kůry                                                                                                                                                                                  |
| `fill`          | geode                                          | název bloku                  | žádný                            | Čím je vyplněn střed. Když chybí, střed je dutý                                                                                                                                            |
| `middle`        | geode                                          | název bloku                  | žádný                            | Skořápka mezi tělem a `outline`, kalcit moderního ametystového geodu                                                                                                                       |
| `budding`       | geode                                          | název bloku                  | žádný                            | Dosadí se za bloky těla, které směřují k dutému středu, tak jako pučící ametyst. Vyžaduje `fill`                                                                                           |
| `buddingChance` | geode                                          | 0.0 až 1.0                   | `0.083`                          | Kolik z těchto bloků těla pučí                                                                                                                                                             |
| `crystal`       | geode                                          | název bloku                  | žádný                            | Vyroste v dutině vedle bloku `budding`, jako ametystový shluk                                                                                                                              |
| `crystalChance` | geode                                          | 0.0 až 1.0                   | `0.35`                           | Kolik z těchto míst jeden vyroste                                                                                                                                                          |
| `crack`         | geode                                          | 0.0 až 1.0                   | `0`                              | Šance, že je geod rozlomený: trubice od středu ven skrz všechny vrstvy na jedné straně, vyplněná `fill`. Moderní ametystové geody používají `0.95`                                         |

### Umístění

*tvary*

| Klíč               | Používá                 | Hodnota                | Výchozí                | Co dělá                                                                                                                                                                                                        |
| ------------------ | ----------------------- | ---------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | seznam názvů bloků     | žádný                  | Na čem bude stát. Spire: blok, na kterém musí stát jeho základna, nebo ze kterého visí, když je `hanging` `true`. Položka pojmenuje blok, stav nebo hodnotu metadat ve tvaru [cíle nahrazení](#cíle-nahrazení) |
| `whole`            | spire, vent             | boolean                | `false`                | `true`: umístí se jen tam, kam se vejdou všechny jeho bloky. `false`: umístí bloky, které se vejdou, a zbytek vynechá                                                                                          |
| `seeSky`           | decoration              | boolean                | `true`                 | `true`: umístí jen tam, kde je vidět obloha. `false`: umístí se bez ohledu na to, zda je vidět obloha                                                                                                          |
| `checkStay`        | decoration              | boolean                | `true`                 | `true`: umístí jen tam, kde by blok přežil. `false`: umístí se bez této kontroly                                                                                                                               |
| `stackHeight`      | decoration              | celé číslo nebo rozsah | `1`                    | Kolik jich naskládat na sebe                                                                                                                                                                                   |
| `scatterX`         | decoration, tree        | celé číslo             | `8`                    | Jak daleko se toulá do strany                                                                                                                                                                                  |
| `scatterY`         | decoration, tree        | celé číslo             | `4`                    | Jak daleko se toulá svisle                                                                                                                                                                                     |
| `scatterZ`         | decoration, tree        | celé číslo             | `8`                    | Jak daleko se toulá do strany                                                                                                                                                                                  |
| `rarity`           | libovolný               | celé číslo             | žádný (`400` pro belt) | Jedno umístění na tolik chunků. U belt to rozestupuje pásy; u jakéhokoli jiného tvaru to brání celé položce, takže jen jeden chunk z tolika vůbec losuje své `attempts`. `field` ho ignoruje                   |
| `rarityIsPerChunk` | libovolný               | boolean                | `false`                | `true`: `rarity` je místo toho, kolik umístění dostane každý chunk. `false`: `rarity` má svůj obvyklý význam                                                                                                   |

### Stromy

*tvary*

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass"] }
}
```

`tree` bez `log` nebo `leaves` nic nevygeneruje a uvede to v logu. Pokud pojmenuješ `structure`, nebo několik pod `structures`, na každém místě se místo pěstování stromu umístí tato šablona a pak není `log` ani `leaves` potřeba; šablonový strom čte `turns`, `mirrors`, `integrity`, `lootTable` a `locateAs` přesně jako `imprint`.

| Klíč     | Používá | Hodnota     | Výchozí | Co dělá                                            |
| -------- | ------- | ----------- | ------- | -------------------------------------------------- |
| `log`    | tree    | název bloku | žádný   | Blok kmene                                         |
| `leaves` | tree    | název bloku | žádný   | Blok listí                                         |
| `vines`  | tree    | boolean     | `false` | `true`: pověsí liány z listí. `false`: žádné liány |

### Umísťování šablon

*tvary*

| Klíč         | Používá       | Hodnota               | Výchozí   | Co dělá                                                                                                                                                                                                                                                           |
| ------------ | ------------- | --------------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`  | imprint, tree | `namespace:name`      | žádný     | Šablona k umístění                                                                                                                                                                                                                                                |
| `integrity`  | imprint, tree | 1 až 100              | `100`     | Procento bloků šablony, které se skutečně objeví                                                                                                                                                                                                                  |
| `lootTable`  | imprint, tree | `namespace:path`      | žádný     | Tabulka kořisti, z níž se naplní každá truhla v umístěné šabloně při prvním otevření, i každý jiný kontejner, který ji přijímá, mimo jiné shulkerová bedna nebo bedna z módu. Pokrývá `structure` i každou položku `structures`; každá truhla losuje vlastní seed |
| `respawn`    | imprint       | objekt                | žádný     | Vrátí postavenou šablonu zpět poté, co ji hráči vyčistí. [Obnova struktur](#obnova-struktur)                                                                                                                                                                      |
| `structures` | imprint, tree | seznam                | žádný     | Několik šablon k výběru, pokaždé se umístí jedna. Každá položka je `{ "structure": "namespace:name", "weight": 3 }`, nebo holé jméno pro stejné šance. Přepisuje `structure`                                                                                      |
| `turns`      | imprint, tree | seznam                | libovolný | Jakým směrem smí být umístěna: `none`, `quarter`, `half`, `threequarter`. Položky mohou nést `weight`. Když chybí, všechny čtyři jsou stejně pravděpodobné                                                                                                        |
| `mirrors`    | imprint, tree | seznam                | žádný     | Převrátí ji také: `none`, `leftright`, `frontback`, s volitelným `weight`. Položka s vlastní váhou je objekt s `mirror` a `weight`, například `{ "mirror": "leftright", "weight": 2 }`, a položka `turns` stejně s `turn`                                         |
| `at`         | imprint       | dvě celá čísla, x a z | žádný     | Umístí přesně jednou na těchto souřadnicích bloků na povrchu, když se ten chunk generuje, místo náhodou. Viz [Struktury na přesných místech](#struktury-na-přesných-místech)                                                                                      |
| `locateAs`   | imprint, tree | řetězec               | žádný     | Zaregistruje každou strukturu, kterou tato položka umístí, pod tímto jménem, aby `/locate <name>` našel nejbližší. Viz [Hledání umístěných struktur](#hledání-umístěných-struktur)                                                                                |

Pro tvar, který nepokrývá žádný vestavěný typ, je cestou `imprint`: postav ho jako šablonu `.nbt` a umísti ji, s `structures` pro obměny, `turns` a `mirrors` pro otáčení a `integrity` pro rozpuštění do něčeho drsnějšího, než byl soubor, který jsi nakreslil.

### Struktury na přesných místech

*tvary*

Vanilla struktury se připínají na přesná místa pomocí `structureAt` v nastavení `terrain`, jako položky `structure=x,z`, jedna na řádek: `"structureAt": ["villages=1000,-500"]`. **Souřadnice x a z jsou souřadnice bloků, ne chunků**, a struktura se generuje v chunku, který ten blok obsahuje; studna vesnice stojí přímo na tom bloku, ostatní struktury začínají tam, kde by je hra v tom chunku začala. Jedna položka na každou chtěnou instanci. Její rozestup, oddělení, minimální vzdálenost od spawnu i kontroly rovné země se všechny odsunou stranou, takže místo je zodpovědností balíčku a dva piny blíž než jeden chunk umístí dvě struktury do téhož chunku. Struktura po založení usedne na zem ve svém chunku podle obvyklých pravidel.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500", "Fortress=-2000,300"]
  }
}
```

| Nastavení     | Typ                    | Výchozí | Co dělá                                                                                                                                                                                                                                                                             |
| ------------- | ---------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | seznam `structure=x,z` | žádný   | Připne vanilla strukturu na přesné místo, jedna položka na každou chtěnou instanci. x a z jsou souřadnice bloků a struktura se generuje v chunku, který ten blok obsahuje; její rozestup, oddělení, minimální vzdálenost od spawnu i kontroly rovné země se všechny odsunou stranou |

Položka `imprint` se připíná stejně pomocí `"at": [x, z]` ve svém tvaru: umístí se přesně jednou na těchto souřadnicích na povrchu, když se ten chunk generuje, místo náhodou. Kombinuje se s `locateAs`, takže připnutou strukturu lze najít i pomocí /locate.

### Hledání umístěných struktur

*tvary*

Položka `imprint` s `"locateAs": "Crypt"` zaregistruje každou strukturu, kterou umístí, pod tímto jménem a `/locate Crypt` pak ukáže na nejbližší, přičemž jméno se nabízí v doplňování klávesou Tab. Najít lze jen struktury, které už byly vygenerovány, protože struktury balíčku se umisťují náhodou při tvorbě chunků a ne na mřížce, kterou by hra mohla předvídat. Jména žijí v uložení světa, takže přežijí restarty a fungují na serverech. Takto zaregistrovanému jménu lze také dát vlastní oprávnění pomocí `gotoPlaceLevels`, takže balíček rozhoduje, kdo smí být přenesen k jeho vlastním strukturám, odděleně od vanilla.

Hledání struktur najde vanilla struktury jen tam, kde je generátorem dimenze generátor Světa nad zemí, Podsvětí nebo Konce (`Village`, `Mansion`, `Temple`, `Mineshaft`, `Stronghold` a `Monument` ve Světě nad zemí, `Fortress` v Podsvětí, `EndCity` na Konci); plochý, prázdný nebo jiný generátor nemá, na co se ptát, takže tyto názvy tam nic nenajdou. Zatímco jedno hledání běží, druhý `/locate` nebo `/goto` odpoví, že hledání už běží, a nespustí další. Zapamatovaná místa jednoho názvu počítají každé místo jen jednou a nejbližší se měří po rovině, bez výšky.

### Klíče polí a žil

*tvary*

| Klíč        | Používá     | Hodnota                         | Výchozí                 | Co dělá                                                                                                                                                                                                                          |
| ----------- | ----------- | ------------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | objekt                          | `{ "type": "speckle" }` | Jak se pole počítá. Stejné klíče jako `field` skupiny tvrdosti, popsané v části [Toto pole](03-blocks-and-items-2.md#toto-pole): `speckle` s `chances` a `spread`, nebo `seeded` s `cell`, `seeds`, `reach`, `arms` a `armReach` |
| `threshold` | field, vein | 0.0 až 1.0                      | `0.5` (`0.4` pro vein)  | Jak silné musí pole v bloku být, aby se umístil. Nižší hodnota vyplní víc                                                                                                                                                        |
| `fade`      | field       | celé číslo                      | `0`                     | Rozpráší vršek pásma místo rovného ukončení: na horních tolika blocích výškového rozsahu šance každého bloku na umístění postupně řídne, stejný vzhled, jaký engine dává `deepStone`, kde se setkává se světem nad ním           |
| `pattern`   | vein        | `default`, `banded` nebo `tube` | `default`               | Vzhled ložiska: zprohýbaná skvrna, vrstvy naskládané každých pár bloků, nebo duté trubice vinoucí se skálou                                                                                                                      |
| `density`   | vein        | 0.0 až 1.0                      | `1.0`                   | Podíl kvalifikujících se bloků, které se skutečně umístí, mince na každý blok                                                                                                                                                    |
| `rich`      | vein        | název bloku                     | žádný                   | Umístí se v horní pětině rozsahu pole nad `threshold`, srdci ložiska, místo bloků položky                                                                                                                                        |
| `poor`      | vein        | název bloku                     | žádný                   | Umístí se v dolních dvou pětinách tohoto rozsahu, na okraji, místo bloků položky; střed tvoří vlastní bloky položky. Když chybí kterékoli patro, umístí se tam bloky položky                                                     |
| `richAt`    | vein        | 0.0 až 1.0                      | `0.88`                  | Kde v tom rozsahu bohaté patro začíná: `0.88` omezí bohatý blok na nejsilnější osminu ložiska, nižší číslo dělá bohaté jádro tlustší, `1.0` nenechá žádný bohatý blok                                                            |
| `poorAt`    | vein        | 0.0 až 1.0                      | `0.4`                   | Kde začínají vlastní bloky položky: pod touto hodnotou se umisťuje blok `poor`, takže `0.4` dává okraj z dolních dvou pětin a `0.0` žádný chudý okraj. Omezeno na `richAt`                                                       |

### Pásy

*tvary*

`belt` je koule mnohem větší než jeden chunk, používaná pro kamenné oblasti, ne pro žíly rud. Její `radius` je velikost koule a každý chunk si sám spočítá, kde začínají koule v jeho okolí, ze seedu světa a jména samotné položky, takže pás vznikne celý, ať se chunky generují v jakémkoli pořadí, a nikdy se nic nezapisuje do sousedního chunku.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Belt ignoruje `attempts` a `spread`, protože se umisťuje na chunk, ne na pokus. `minHeight` a `maxHeight` jsou pásmo, ve kterém leží středy, a koule sahá o `radius` za to pásmo. `replace` rozhoduje, co pohltí, `biomes` a limity teploty a srážek se kontrolují ve středu, takže pás se objeví buď celý, nebo vůbec, místo aby byl na okraji biomu useknut.

Cena roste s třetí mocninou `radius` a nízké `rarity` ji násobí, proto začni s výchozími hodnotami a poloměr zvyšuj pomalu.

### Pole

*tvary*

`field` neumisťuje nic v bodě a všechno najednou. Místo výběru místa a stavění tvaru kolem něj klade otázku každému bloku v chunku, v mezích `minHeight` a `maxHeight`, a umisťuje tam, kde je odpověď alespoň `threshold`. Otázka je táž, jakou kladou skupiny tvrdosti, takže obojí popisuje stejné žíly a balíček může vytvořit skupinu a položku, které se shodují.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Klíč        | Povinné | Hodnota    | Výchozí | Co dělá                                                                             |
| ----------- | ------- | ---------- | ------- | ----------------------------------------------------------------------------------- |
| `threshold` | ne      | 0.0 až 1.0 | `0.5`   | Jak silné musí pole být, než se blok umístí                                         |
| `field`     | ano     | objekt     | žádný   | Stejný objekt, jaký přijímá skupina tvrdosti, se stejnými typy `speckle` a `seeded` |

Nízký `threshold` vezme většinu pole a dává široké žíly, vysoký vezme jen střed každého shluku a dává malé roztroušené kapsy. S `speckle` dostaneš mnoho drobných skvrn, se `seeded` kulatější plochy, nebo, jakmile má ramena, uzly s úponky sahajícími mezi nimi.

Stejně jako belt field ignoruje `attempts` a `spread`, protože se ptá na chunk, ne na pokus, a nikdy nezapisuje do sousedního chunku. Počítá se ze seedu světa a jména samotné položky, takže stejný seed dává vždy stejné žíly a dvě položky s různými jmény se nikdy nepřekryjí. `replace`, `adjacent`, `biomes` a limity podnebí platí jako obvykle.

Žíla `field` je jediný tvar, který popisuješ místo výběru. Běží na stejné mřížce, jakou používají skupiny tvrdosti, takže `seeded` s několika rameny dává uzly s úponky sahajícími k sousedům, což je žíla, ne skvrna, a `threshold` rozhoduje, kolik z ní je dost pevné k umístění:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

Klíče patří do vlastního objektu `field`, ne vedle `type`, protože `type` u tvaru už říká `field`.

## Rozptyly

*generování světa*

Blok `spread` s klíčem `type`.

Každý klíč najednou. Skutečný soubor obsahuje jen ty, které potřebuje. Klíč označený pro jeden typ čte jen tento typ.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Typ         | Kam věci umisťuje                                  |
| ----------- | -------------------------------------------------- |
| `even`      | Kamkoli mezi výškami, rovnoměrně. Výchozí          |
| `centered`  | Vážený k jedné výšce, s rostoucí vzdáleností řídne |
| `sprawl`    | Fraktální žíly rozprostřené přes rozsah výšek      |
| `terrain`   | Po povrchu                                         |
| `cavern`    | Na podlahy jeskyní nebo stropy                     |
| `submerged` | Pod vodou nebo jinou tekutinou                     |

| Klíč                | Používá  | Hodnota                         | Výchozí                | Co dělá                                                                                                                                                                                                                                                                   |
| ------------------- | -------- | ------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | všechny  | jeden z výše uvedených rozptylů | `even`                 | Který rozptyl                                                                                                                                                                                                                                                             |
| `center`            | centered | celé číslo                      | střed rozsahu výšek    | Výška, kolem které se shlukuje                                                                                                                                                                                                                                            |
| `range`             | centered | celé číslo                      | polovina rozsahu výšek | Jak daleko od té výšky sahá                                                                                                                                                                                                                                               |
| `smoothness`        | centered | 1 až 8                          | `2`                    | Kolik hodů `range` se sčítá. Pásmo sahá zhruba do vzdálenosti `range` krát polovina tohoto čísla od `center`, takže každý hod ho rozšiřuje, a uvnitř něj se více žil shromažďuje poblíž `center`. Při výchozí hodnotě `2` pásmo sahá na obě strany do vzdálenosti `range` |
| `veinHeight`        | sprawl   | celé číslo                      | rozsah výšek           | Jak vysoká je jedna žíla                                                                                                                                                                                                                                                  |
| `veinDiameter`      | sprawl   | celé číslo                      | `12`                   | Jak široká je jedna žíla                                                                                                                                                                                                                                                  |
| `verticalDensity`   | sprawl   | 1 až 100                        | `16`                   | Jak pevná je svisle                                                                                                                                                                                                                                                       |
| `horizontalDensity` | sprawl   | 1 až 100                        | `32`                   | Jak pevná je vodorovně                                                                                                                                                                                                                                                    |
| `offsetMin`         | terrain  | celé číslo                      | `0`                    | Nejnižší odsazení od povrchu                                                                                                                                                                                                                                              |
| `offsetMax`         | terrain  | celé číslo                      | `offsetMin`            | Nejvyšší odsazení od povrchu                                                                                                                                                                                                                                              |
| `ceiling`           | cavern   | boolean                         | `false`                | `true`: přichytit ke stropu jeskyně místo k podlaze. `false`: přichytit k podlaze                                                                                                                                                                                         |

## Mapy struktur

*generování světa*

Mapa struktur skládá šablony do jedné pojmenované budovy na mřížce, daleko za limit 32 bloků jednoho souboru `.nbt`. Každá vrstva je nakreslena jako řádky jednotlivých znaků, jeden znak na buňku, a skládá se o jednu výšku buňky nad vrstvu před ní. Nejvýše 8 vrstev po 8 × 8 buňkách, což při výchozí buňce 32 je 256 bloků na stranu, výška stavby ve vanille.

`<namespace>/structuremaps/*.json`

```json
{
  "name": "Castle",
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "at": [128, -64],
  "dimensions": [0],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

Mapa se také může zanořit pod terén a doplnit spawnery a bedny, které její šablony obsahují:

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

Mapu lze držet na zvolených biomech a dál od bodu spawnu:

```json
{
  "cell": 32,
  "spacing": 48,
  "chance": 40,
  "biomeTypes": ["FOREST", "PLAINS"],
  "noOceans": true,
  "minDistanceFromSpawn": 200,
  "dimensions": [-1],
  "dimensionsAreBlacklist": true,
  "layers": [
    {
      "palette": { "a": "mypack:ruin" },
      "map": ["a"]
    }
  ]
}
```

| Nastavení                | Typ                   | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                                                             |
| ------------------------ | --------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                   | text                  | název souboru | Jak se mapa jmenuje v logu                                                                                                                                                                                                                                                                                                                                          |
| `cell`                   | číslo                 | `32`          | Rozteč mřížky v blocích, nejvýše 48. Šablona menší než buňka sedí v rohu buňky, takže kusy plné velikosti na sebe bezešvě navazují                                                                                                                                                                                                                                  |
| `ground`                 | číslo                 | `0`           | Která vrstva má podlahu na povrchu terénu. Vrstvy před ní se zakopávají dolů, čímž budova získá sklepy                                                                                                                                                                                                                                                              |
| `at`                     | dvě čísla             | žádný         | Připne jednu kopii na přesné souřadnice bloků, tak jako `structureAt` připíná vesnici                                                                                                                                                                                                                                                                               |
| `spacing`                | číslo                 | `0`           | Rozmístí kopie na mřížce s tolika chunky rozestupu, rozkolísané ze seedu světa. `0` nerozmístí žádné, takže mapa jen s `at` se postaví právě jednou                                                                                                                                                                                                                 |
| `chance`                 | číslo                 | `100`         | Procento míst mřížky, která postaví kopii                                                                                                                                                                                                                                                                                                                           |
| `depth`                  | číslo, nebo dvě čísla | žádný         | Zanoří budovu pod terén: podlaha vrstvy země leží o tolik bloků pod vzorkovaným povrchem, místo aby ležela na něm. Dvě čísla jsou nejmenší a největší hodnota a každá kopie si ze seedu světa vylosuje svou vlastní. Platí pro kopie, které mapa rozmisťuje nebo připíná pomocí `at`; mapa, kterou umisťuje vesnice nebo město, má vrstvu `ground` stále na povrchu |
| `spawners`               | seznam id entit       | žádný         | Moba pro každý spawner v šablonách mapy, který byl uložen bez moba nebo jen s prasetem. Položka může nést váhu, například `id=2`; spawner uložený s jiným mobem než prase si ho ponechá. Id, které nic neregistruje (varianta entity z balíčku když je `vanillaClients` nastaveno na `true`), se z losování vynechá                                                 |
| `loot`                   | id tabulky kořisti    | žádný         | Tabulka kořisti pro každou bednu i bednu s pastí v šablonách mapy, která byla uložena bez tabulky kořisti a bez předmětů; bedna uložená s jedním z nich si ho ponechá                                                                                                                                                                                               |
| `respawn`                | objekt                | žádný         | Vrátí stavbu zpět poté, co ji hráči vyčistí. [Obnova struktur](#obnova-struktur)                                                                                                                                                                                                                                                                                    |
| `dimensions`             | seznam ID nebo názvů  | všechny       | Dimenze, v nichž smí mapa stavět, podle ID nebo `namespace:name` souboru dimenze balíčku                                                                                                                                                                                                                                                                            |
| `dimensionsAreBlacklist` | true/false            | `false`       | `true`: `dimensions` jmenuje dimenze, které se přeskočí. `false`: jmenuje jediné, ve kterých se staví                                                                                                                                                                                                                                                               |
| `biomes`                 | seznam ID biomů       | všechny       | Biomy, v nichž smí mapa stavět, kontroluje se uprostřed její plochy. Název bez namespace se nejdřív hledá v namespace balíčku                                                                                                                                                                                                                                       |
| `biomeTypes`             | seznam textů          | všechny       | Typy biomů (`FOREST`, `SANDY`, `OCEAN`), v nichž smí mapa stavět, přidané k `biomes`                                                                                                                                                                                                                                                                                |
| `biomesAreBlacklist`     | true/false            | `false`       | `true`: `biomes` a `biomeTypes` jsou ty, kterým se vyhnout. `false`: jsou ty, které se použijí                                                                                                                                                                                                                                                                      |
| `minDistanceFromSpawn`   | číslo                 | `0`           | Žádná kopie se nepostaví blíž než tolik bloků od spawnu světa                                                                                                                                                                                                                                                                                                       |
| `noOceans`               | true/false            | `false`       | `true`: žádná kopie se nepostaví tam, kde je uprostřed plochy oceánský biom                                                                                                                                                                                                                                                                                         |
| `layers`                 | seznam                | žádný         | Vrstvy odspodu nahoru, každá se `palette` a `map`                                                                                                                                                                                                                                                                                                                   |

Paleta pojmenovává šablony registrovým klíčem ze složky `<namespace>/structures/` balíčku.

| Hodnota                                     | Co dělá                                                                                                                                          |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"a": "mypack:keep"`                        | Každá buňka `a` té vrstvy umístí tuto šablonu                                                                                                    |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Každá buňka `a` losuje ze seznamu podle váhy, ze seedu světa a místa buňky, takže dvě kopie budovy se liší, ale stejný svět vždy postaví stejnou |
| `.`                                         | Prázdná buňka, nic se neumístí                                                                                                                   |

Každá kopie losuje jedno ze čtyř natočení ze seedu světa a celá budova se otáčí společně, včetně šablon, takže stěny, které se potkávají přes buňky, se stále potkávají. Vrstva země má podlahu na vzorkovaném povrchu terénu pod středem budovy. Každý chunk staví jen svůj řez mřížky, takže budova rozkládající se přes mnoho chunků dorazí bez kaskádového generování, v jakémkoli pořadí se chunky načítají. [Pozemek vesnice](#pozemky-vesnic) typu `template` může také uvést mapu jako svou `structure`, čímž se kompozit stane budovou vesnice.

Mapa se zařezává do terénu: každý blok, který šablona obsahuje, včetně vzduchu, nahradí to, co tam bylo, zatímco prázdná buňka nebo prostor kolem menší šablony zůstane plný, takže každé místnosti dejte vzduch přímo v šabloně a šachtě buňky až k povrchu.

## Obnova struktur

*generování světa*

Struktura se může vrátit poté, co ji hráči vyčistí: její truhly se doplní, spawnery se vrátí do původního stavu, mobové se vrátí a rozbořené zdi lze obnovit. Přidej objekt `respawn` do mapy struktur, oblasti jeskyní, pozemku vesnice nebo do `shape` položky generování světa typu `imprint`.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Nastavení        | Typ        | Výchozí   | Co dělá                                                                                                                                                                                                                                                                                  |
| ---------------- | ---------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | číslo      | žádný     | Sekundy od jednoho resetu k dalšímu, počítané od chvíle, kdy byla struktura postavena. Nejméně `10`; `0` vypne obnovu. Povinné                                                                                                                                                           |
| `playerDistance` | číslo      | `64`      | Reset neproběhne, dokud je hráč do tohoto počtu bloků od struktury, nejvýše `256`; zkusí to znovu o 15 sekund později                                                                                                                                                                    |
| `loot`           | text       | `emptied` | Které truhly se doplní z tabulky kořisti, se kterou byly postaveny, jak je uvedeno níže                                                                                                                                                                                                  |
| `spawners`       | true/false | `true`    | `true`: vrátí každý spawner do stavu, v jakém byl postaven, včetně moba a časování. `false`: spawnery se nevracejí                                                                                                                                                                       |
| `mobs`           | true/false | `true`    | `true`: vrátí moby, které šablona obsahuje, jen v imprintech, oblastech jeskyní a mapách struktur. `false`: moby se nevracejí                                                                                                                                                            |
| `mobCap`         | číslo      | `0`       | Nejvíce druhů mobů ze šablony, které jsou po resetu živé ve struktuře, nejvýše `64`. `0` je tolik, kolik šablona obsahuje. Hodnota mimo `0` až `64` se zaloguje a použije se `0`. Počítá každého moba, který šablona obsahuje, a platí jen pro imprinty, oblasti jeskyní a mapy struktur |
| `keepPortals`    | true/false | `false`   | `true`: obnova nechá každý portálový blok a blok průchodu, který stojí ve stavbě, být, takže brána v ní postavená přežije. Platí pro mapy staveb, vesnice, otisky, oblasti jeskyní a kobky                                                                                               |
| `skipClaimed`    | true/false | `false`   | `true`: obnova se nespustí, dokud je některý chunk, který stavba zabírá, zabraný hráčem nebo týmem; zkusí to znovu za 15 sekund                                                                                                                                                          |
| `rebuild`        | text       | `none`    | Které bloky se vrátí, jak je uvedeno níže                                                                                                                                                                                                                                                |

| Hodnota             | Co dělá                                                                                                    |
| ------------------- | ---------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Truhly zůstanou netknuté                                                                                   |
| `loot: "emptied"`   | Doplní se jen prázdná truhla; truhla, v níž ještě něco je, si to ponechá                                   |
| `loot: "all"`       | Každá truhla se vyprázdní a doplní                                                                         |
| `rebuild: "none"`   | Žádné bloky se nevrátí                                                                                     |
| `rebuild: "broken"` | Blok šablony se vrátí jen tam, kde je teď vzduch nebo něco, co lze nahradit, takže hráčské stavby zůstanou |
| `rebuild: "full"`   | Každý blok šablony se položí znovu, přes cokoli, co tam stojí                                              |

Přestavba, která ponechává portály a počká, až claimy pominou:

```json
{
  "respawn": { "after": 1200, "rebuild": "full", "keepPortals": true, "skipClaimed": true }
}
```

Doplní se jen truhly, které měly tabulku kořisti, když byla struktura postavena. Reset počká, dokud nejsou načteny všechny chunky, které struktura zabírá, a nikdy žádný nenačte ani negeneruje; struktura v nenačtené oblasti se resetuje, až ji hráč znovu přivede. Struktury postavené dříve, než balíček přidal `respawn`, se nesledují. Vše běží na serveru, takže hráči nic instalovat nemusí.

## Procedurální kobky

*generování světa*

Kobka je zakopaná, víceúrovňová stavba z místností, chodeb a šachet. Mod ji plánuje ze semínka světa, místo aby ji otiskl ze šablon, takže stejné semínko dá stejnou kobku. Každý chunk zapisuje jen svou část kobky a chunk nikdy nenačítá ani negeneruje souseda, aby dokončil svůj díl. RDPL žádný motiv kobky nedodává, takže balíček musí dodat alespoň jeden, jinak jeho kobky nic neumístí. Vzhled, moby i kořist kobky pocházejí z jejího motivu.

`<namespace>/dungeons/*.json` pro kobky, `<namespace>/dungeonthemes/*.json` pro motivy

### Soubor kobky

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": [0],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["OCEAN", "RIVER"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20], "maxRoomSize": 9 },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" },
  "retrogen": true
}
```

| Klíč                     | Typ                            | Výchozí                          | Co dělá                                                                                                                                                                                                                                      |
| ------------------------ | ------------------------------ | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                     | `false`                          | `true`: kobka se staví i do chunků uložených předtím, než existovala, pokud je nastavení `retrogen` zapnuté. Každý chunk si to zaznamenává vlastním tokenem a chunk, který si nárokuje mapa struktur, se přeskočí. Viz [Retrogen](#retrogen) |
| `requires`               | seznam řetězců                 | žádné                            | ID modů, namespace balíčků nebo možnosti `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                                        |
| `name`                   | text                           | název souboru                    | Název v logu                                                                                                                                                                                                                                 |
| `themes`                 | seznam `id` nebo `id=váha`     | žádný, povinné                   | Výběr motivů. Každé místo si z něj vylosuje jeden motiv. Motiv, který biom, dimenze nebo výška místa vylučuje, se vynechá. Když nezbude žádný, místo kobku nedostane                                                                         |
| `dimensions`             | seznam ID nebo názvů           | `[0]`, Svět nad zemí             | Dimenze, ve kterých smí kobka generovat, podle ID nebo `namespace:name` souboru dimenze balíčku                                                                                                                                              |
| `dimensionsAreBlacklist` | true/false                     | `false`                          | `true`: změní `dimensions` na seznam dimenzí, kterým se má kobka vyhnout. `false`: `dimensions` je seznam, ve kterých smí kobka vzniknout                                                                                                    |
| `chance`                 | 1 až 100                       | `75`                             | Procento míst, která dostanou kobku. Losuje se jednou pro každé místo ze semínka světa                                                                                                                                                       |
| `minDistance`            | 0 až 100000 bloků              | `600`                            | Nejmenší vzdálenost mezi dvěma místy této kobky nebo jejich `group`, měřená podle větší z os x a z                                                                                                                                           |
| `group`                  | text                           | id samotné kobky                 | Kobky ve stejné skupině drží svá místa od sebe podle největšího `minDistance` ve skupině                                                                                                                                                     |
| `minDistanceFromSpawn`   | 0 až 100000 bloků              | `0`                              | Místo tak blízko u spawnu světa se odmítne                                                                                                                                                                                                   |
| `noOceans`               | true/false                     | `true`                           | `true`: odmítne místo, jehož střední biom je oceán. `false`: oceánský střed je povolen                                                                                                                                                       |
| `biomes`                 | seznam id biomů                | žádný                            | Filtr biomů, stejně jako u položek worldgenu                                                                                                                                                                                                 |
| `biomeTypes`             | seznam názvů typů biomů        | žádný                            | Filtr biomů podle typu, například `OCEAN` nebo `RIVER`. Motivy přidávají vlastní filtry                                                                                                                                                      |
| `biomesAreBlacklist`     | true/false                     | `false`                          | `true`: změní `biomes` a `biomeTypes` na biomy, kterým se má kobka vyhnout. `false`: jsou to biomy, ve kterých smí kobka vzniknout                                                                                                           |
| `at`                     | `[x, z]`, nebo seznam takových | žádný                            | Připne kobku na přesné souřadnice bloků. Přeskočí `chance`, `minDistance` a filtr biomů, stejně jako `at` připíná strukturu na mapě struktur                                                                                                 |
| `locateAs`               | text                           | žádný                            | Zapíše každé místo pod tento název, takže `/locate <name>` ho najde. Funguje i předtím, než chunk vygeneruje                                                                                                                                 |
| `sizes`                  | seznam objektů velikostí       | čtyři vestavěné velikosti        | Losování velikosti pro každé místo. Viz tabulka velikostí                                                                                                                                                                                    |
| `shrink`                 | 0 až 100 procent               | `0`                              | Pole každého patra je o tolik užší než pole nad ním, nejvýš do poloviny půdorysu                                                                                                                                                             |
| `surfaceBuffer`          | 0 až 64 bloků                  | `7`                              | Pevné krytí mezi stropem nejvyššího patra a povrchem                                                                                                                                                                                         |
| `minY`                   | y bloku                        | dno světa                        | Nejnižší podlaha, kterou patro smí mít. Patra, která se už nevejdou, se nepostaví                                                                                                                                                            |
| `levelHeight`            | `[min, max]`, 4 až 64          | `[5, 8]`                         | Výška jednoho patra v blocích, od podlahy ke stropu. Losovaná výška platí pro každé patro zvlášť. Místnosti se musí vejít do ní minus 2                                                                                                      |
| `roomSize`               | `[min, max]`, 3 až 64          | `[5, 15]`                        | Rozsah šířky a hloubky místnosti. Minimum menší než šířka chodby plus 2 se zvýší na tuto hodnotu a log to napíše                                                                                                                             |
| `corridor`               | `{ "width", "height" }`        | `{ 3, 3 }`                       | Velikost spojů mezi místnostmi. Šířka je 1 až 5. Výška je 2 až po nejnižší `levelHeight` minus 2                                                                                                                                             |
| `loops`                  | 0 až 100 procent               | `25`                             | Další spoje mezi místnostmi nad kostru, jako podíl možných sousedních dvojic                                                                                                                                                                 |
| `rolls`                  | objekt, prvek na stupeň        | žádný                            | Stupně pro 13 losování, jak je uvedeno níže. Losuje se jednou na kobku. Losování, které chybí, je `none`                                                                                                                                     |
| `roomKinds`              | seznam objektů druhů místností | jedna `hall`                     | Typované místnosti a jejich váhy. Viz Druhy místností                                                                                                                                                                                        |
| `entrance`               | objekt                         | `{ "types": ["simple"] }`        | Jak se kobka dostane na povrch. Viz Vstup, boss a šachty                                                                                                                                                                                     |
| `boss`                   | objekt                         | žádný                            | Místnost bosse. Viz Vstup, boss a šachty                                                                                                                                                                                                     |
| `shafts`                 | seznam `type` nebo `type=váha` | `ladder`                         | Typy spojů mezi patry: `ladder`, `spiral` a `stairs`                                                                                                                                                                                         |
| `difficulty`             | název předvolby nebo objekt    | `"norm"`                         | Kolik místností dostane moby, jak rychle rostou hodnosti a jak často se objevují líheně. Viz tabulka předvoleb                                                                                                                               |
| `support`                | objekt, `true` nebo `false`    | `{ "depth": 8 }`                 | Jak daleko se sloupec doplní dolů od podlahy nad vzduchem nebo kapalinou. `false` tento průchod vypne                                                                                                                                        |
| `decay`                  | objekt                         | `{ "base": 15, "perDepth": 20 }` | Síla rozpadových bloků: `base` je začátek a `perDepth` se přidává s hloubkou. Každé je 0 až 100                                                                                                                                              |
| `levelRules`             | seznam                         | žádný                            | Přepsání podle hloubky. Viz Pravidla hloubky                                                                                                                                                                                                 |
| `respawn`                | objekt                         | žádný                            | Stejný objekt jako u Obnovy struktur. Platí pro celou kobku                                                                                                                                                                                  |

Objekty velikostí určují tvar každé velikosti. Klíče velikosti jsou:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Klíč          | Typ                    | Výchozí                  | Co dělá                                                                                                                                                                                                                                                 |
| ------------- | ---------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | text                   | `size` a jeho pozice     | Název v logu                                                                                                                                                                                                                                            |
| `weight`      | 1 až 1000000           | `1`                      | Podíl velikosti v losování velikosti                                                                                                                                                                                                                    |
| `footprint`   | 48 až 176 bloků        | `112`                    | Strana čtvercového pole, v němž stojí patra                                                                                                                                                                                                             |
| `levels`      | `[min, max]`, 1 až 64  | `[4, 7]`                 | Počet pater, losovaný rovnoměrně                                                                                                                                                                                                                        |
| `rooms`       | `[min, max]`, 1 až 400 | `[15, 30]`               | Místností na patro, losovaných rovnoměrně                                                                                                                                                                                                               |
| `maxRoomSize` | 3 až 64                | maximum `roomSize` kobky | Největší šířka nebo hloubka obyčejné místnosti v této velikosti. Nesmí přesáhnout maximum `roomSize` kobky; pod svým minimem se ignoruje. Šablonové místnosti a `size` bosse si drží vlastní velikost a druh místnosti s větším `minSize` se stane síní |

Předvolba obtížnosti nastavuje výchozí hodnoty pro stránku mobů kobky. Objekt může jako základ uvést `preset` a pak změnit kterýkoli z níže uvedených klíčů.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Předvolba nebo klíč | Líheně | Postup | Nejvyšší hodnost | Hodnost uzlu | Hodnost bosse | Bloků na líheň | Moby u vstupu |
| ------------------- | ------ | ------ | ---------------- | ------------ | ------------- | -------------- | ------------- |
| `baby`              | 30     | 0      | 0                | 0            | 0             | 371            | `false`       |
| `noob`              | 40     | 10     | 1                | 1            | 1             | 248            | `false`       |
| `norm`              | 50     | 20     | 1                | 1            | 2             | 180            | `false`       |
| `hard`              | 60     | 30     | 2                | 2            | 3             | 136            | `true`        |
| `nuts`              | 70     | 50     | 2                | 2            | 4             | 50             | `true`        |

Každý klíč, který objekt vynechá, se vezme z jeho předvolby, a když žádnou neuvede, z `norm`. Hodnosti jdou od 0 pro `common` až po 4 pro `boss`.

| Klíč               | Typ             | Výchozí     | Co dělá                                                                                                                                                                                              |
| ------------------ | --------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | název předvolby | `norm`      | Předvolba, kterou mění ostatní klíče                                                                                                                                                                 |
| `spawners`         | 0 až 100        | z předvolby | Procento místností, které dostanou moby                                                                                                                                                              |
| `promote`          | 0 až 100        | z předvolby | Procentní šance v každém kroku, že hodnost moba v místnosti vzroste o jednu                                                                                                                          |
| `maxTier`          | 0 až 4          | z předvolby | Nejvyšší hodnost, na kterou postup zvedne běžnou místnost. Žádná místnost nejspodnějšího patra nebude pod polovinou této hodnoty (zaokrouhleno dolů) a patra nad ní se k ní posouvají stejným krokem |
| `nodeTier`         | 0 až 4          | z předvolby | Nejnižší hodnost místností, kde se sbíhá více cest                                                                                                                                                   |
| `bossTier`         | 0 až 4          | z předvolby | Nejvyšší hodnost, na kterou postup zvedne ta sbíhající se místnost. Místnost bosse místo toho bere hodnost z moba bosse                                                                              |
| `blocksPerSpawner` | 1 až 100000     | z předvolby | Hustota líhní, v blocích kobky na jednu líheň                                                                                                                                                        |
| `entranceMobs`     | true nebo false | z předvolby | `true`: místnost u vstupu dostane moby, když její druh místnosti nenastavuje počet líhní. `false`: v tom případě žádné nedostane                                                                     |

Třináct losování pojmenovává každé jednu vlastnost. Stupeň určuje šanci, že se vlastnost objeví, jak ukazuje další tabulka.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Losování      | Co řídí                                                                                                      |
| ------------- | ------------------------------------------------------------------------------------------------------------ |
| `outside`     | Místnost může otevřít propadlinu na povrch                                                                   |
| `liquids`     | Tůně v jámách a v některých místnostech                                                                      |
| `subrooms`    | Dělicí zdi, které místnost rozdělí na dvě                                                                    |
| `islands`     | Ostrůvky stojící v jámách                                                                                    |
| `pillars`     | Pilíře v místnostech                                                                                         |
| `symmetry`    | Zrcadlový dvojník pilíře nebo tůně                                                                           |
| `variability` | Místnost si může z motivu vybrat jinou variantu bloku                                                        |
| `degeneracy`  | Kolik rozpadu přijmou bloky místnosti                                                                        |
| `complexity`  | Kolik vlastností se každá místnost pokusí získat                                                             |
| `vertical`    | Jak moc se výšky místností v patře liší a jak často místnost klesne o jeden nebo dva bloky pod podlahu patra |
| `entrances`   | Další šachty od místností nejvyššího patra na povrch, použité, když není nastaveno `entrance.extra`          |
| `fences`      | Ploty kolem jam a propadlin                                                                                  |
| `naturals`    | Obyčejná krabicová síň se změní na jeskynní místnost                                                         |

| Stupeň   | Šance |
| -------- | ----- |
| `none`   | 0     |
| `few`    | 10    |
| `some`   | 30    |
| `plenty` | 50    |
| `heaps`  | 90    |
| `always` | 100   |

Stupeň lze zapsat také jako objekt vah, například `{ "none": 5, "few": 30 }`, který na kobku losuje jeden stupeň podle vah. Objekt samých nul je chyba a ignoruje se.

### Druhy místností

Druhy místností určují, co každá místnost obsahuje. Kobka bez `roomKinds` dostane jeden obyčejný druh `hall`.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Klíč                   | Typ                                              | Výchozí                     | Co dělá                                                                                                                                                       |
| ---------------------- | ------------------------------------------------ | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | text                                             | povinné                     | Název v logu. `hall` je obyčejná místnost                                                                                                                     |
| `weight`               | 1 až 1000000                                     | `1`                         | Podíl druhu v losování pro každou místnost                                                                                                                    |
| `minLevel`, `maxLevel` | 0 až 64                                          | libovolné patro             | Patra, na nichž se smí objevit, počítána odshora od 0                                                                                                         |
| `maxPerDungeon`        | 0 až 100000                                      | žádný                       | Nejvíc místností tohoto druhu v jedné kobce. Platí už při plánování, takže limit drží přesně                                                                  |
| `maxPerLevel`          | 0 až 100000                                      | žádný                       | Nejvíc místností tohoto druhu na jednom patře                                                                                                                 |
| `minSize`              | `[x, z]`                                         | minimum velikosti místnosti | Nejmenší půdorys, který druh potřebuje. Místnost v příliš malém místě spadne zpět na `hall`                                                                   |
| `height`               | `[min, max]`, 3 až 64                            | výška patra minus 2         | Vnitřní výška místnosti                                                                                                                                       |
| `shapes`               | seznam `type` nebo `type=váha`                   | `box`                       | Tvar místnosti: `box`, `pillared`, `ring`, `pit`, `cross` nebo `cave`                                                                                         |
| `templates`            | seznam `id` nebo `id=váha`                       | žádný                       | Šablony struktur pro tento druh. Každá místnost druhu si vylosuje jednu. Viz Šablony v kobkách                                                                |
| `yOffset`              | -64 až 64                                        | `0`                         | Jak vysoko nad podlahou patra je řádek 0 šablony                                                                                                              |
| `turns`                | seznam `none`, `quarter`, `half`, `threequarter` | libovolné                   | Otočení, které šablona smí mít, jako u otisku                                                                                                                 |
| `decor`                | seznam názvů dekorátorů                          | žádný                       | Dekorátory motivu, které se v místnosti spustí. Viz Dekorátory motivu                                                                                         |
| `mobs`                 | text                                             | `common`                    | Hodnost moba nebo skupina spawnu motivu pro líheně místnosti                                                                                                  |
| `loot`                 | text                                             | `basic`                     | Sada kořisti motivu pro truhly místnosti                                                                                                                      |
| `spawners`             | 0 až 100 procent, nebo `[min, max]`              | z `difficulty`              | Líheně na místnost. Číslo je šance, dvojice je rozsah počtu                                                                                                   |
| `chests`               | 0 až 100 procent, nebo `[min, max]`              | z `difficulty`              | Truhly na místnost, ve stejných tvarech jako `spawners`                                                                                                       |
| `rolls`                | objekt                                           | losování kobky              | Přepsání stupňů jen pro tento druh                                                                                                                            |
| `decay`                | 0 až 100 procent, nebo true/false                | `0`                         | Procento přidané k síle rozpadu v místnostech tohoto druhu. U druhu šablony `true` nechá rozpad zasáhnout vlastní bloky šablony, což výchozí nastavení nedělá |
| `node`                 | true/false                                       | `false`                     | `true`: označí místnost jako uzel, který dostane vyšší hodnost moba a jednu truhlu navíc. `false`: obyčejná místnost                                          |

### Vstup, boss a šachty

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Klíč                        | Typ                                                 | Výchozí                            | Co dělá                                                                                                                                          |
| --------------------------- | --------------------------------------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `entrance.types`            | seznam `simple`, `spiral` nebo `toproom`, s `=váha` | `simple`                           | Jak se vrch kobky dostane na povrch                                                                                                              |
| `entrance.topRoomTemplates` | seznam `id` nebo `id=váha`                          | žádný, budova nebo ruina z postupu | Šablony pro horní místnost. Použije se s `toproom`                                                                                               |
| `entrance.extra`            | stupeň (viz tabulka losování)                       | losování `entrances`               | Šance na druhou šachtu od místností nejvyššího patra na povrch                                                                                   |
| `boss.templates`            | seznam `id` nebo `id=váha`                          | žádný                              | Šablony pro místnost bosse                                                                                                                       |
| `boss.size`                 | `[min, max]`, 3 až 64                               | žádný                              | Půdorys místnosti bosse                                                                                                                          |
| `boss.height`               | `[min, max]`, 3 až 64                               | žádný                              | Vnitřní výška místnosti bosse                                                                                                                    |
| `boss.mob`                  | název hodnosti nebo skupiny spawnu                  | `boss`                             | Moby líhně místnosti bosse                                                                                                                       |
| `boss.loot`                 | název sady kořisti                                  | `boss`                             | Sada kořisti jediné truhly místnosti bosse                                                                                                       |
| `boss.count`                | 1 až 16                                             | `1`                                | Líheně v místnosti bosse                                                                                                                         |
| `boss.decor`                | seznam názvů dekorátorů                             | žádný                              | Dekorátory motivu, které se spustí v místnosti bosse, jako to dělá `decor` u druhu místnosti. Nespustí se v místnosti bosse postavené ze šablony |
| `shafts`                    | seznam `type` nebo `type=váha`                      | `ladder`                           | Typ spoje mezi dvěma patry: `ladder`, `spiral` nebo `stairs`                                                                                     |

Kobka bez `boss` nemá místnost bosse: každá místnost nejspodnějšího patra je obyčejná místnost.

### Pravidla hloubky

Pravidlo patra mění některé klíče pro patra od dané hloubky dolů. `fromDepth` jde od 0.0 v nejvyšším patře do 1.0 v nejspodnějším. Poslední pravidlo, které je na hloubce patra nebo nad ní, vyhraje, a to po jednom klíči.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Klíč         | Typ                            | Výchozí     | Co dělá                                                                        |
| ------------ | ------------------------------ | ----------- | ------------------------------------------------------------------------------ |
| `fromDepth`  | 0.0 až 1.0                     | povinné     | Hloubka, kde pravidlo začíná. Pravidlo bez ní, nebo mimo rozsah, se vynechá    |
| `theme`      | id motivu                      | motiv kobky | Motiv pro tato patra                                                           |
| `rolls`      | objekt                         | žádný       | Přepsání stupňů pro tato patra                                                 |
| `difficulty` | název předvolby nebo objekt    | žádný       | Obtížnost pro tato patra                                                       |
| `decay`      | objekt                         | žádný       | Objekt rozpadu pro tato patra                                                  |
| `lootBonus`  | číslo                          | žádný       | Přidá se ke každé úrovni truhly na těchto patrech                              |
| `roomKinds`  | seznam objektů druhů místností | žádný       | Druhy místností pro tato patra. Pravidlo s tímto klíčem nepřidá výchozí `hall` |

### Motivy

Motiv je vzhled: bloky každé části kobky, moby, kořist a dekorátory. Soubor motivu je jeden objekt.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": [0],
  "biomeTypes": ["FOREST=3", "PLAINS", "HILLS"],
  "notBiomeTypes": ["SANDY"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_island"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "weight": 5 },
               { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
    "floors": [ { "block": "minecraft:stonebrick" } ],
    "ceilings": [ { "block": "minecraft:stonebrick" } ],
    "pillars": [ { "block": "minecraft:stone_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "chance": 60, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:web"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Klíč                                                 | Typ                                    | Výchozí         | Co dělá                                                                                                                                                                                                                                                                                           |
| ---------------------------------------------------- | -------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                           | seznam řetězců                         | žádný           | Id modů, jmenné prostory balíčku nebo volby `config:`, které musí být přítomny, jako v jakékoli definici                                                                                                                                                                                          |
| `name`                                               | text                                   | název souboru   | Název v logu                                                                                                                                                                                                                                                                                      |
| `weight`                                             | číslo                                  | `1`             | Podíl motivu v losování motivu kobky                                                                                                                                                                                                                                                              |
| `dimensions`, `dimensionsAreBlacklist`               | seznam id nebo názvů, true/false       | všechny dimenze | Filtr dimenzí, stejně jako u kobky: id nebo `namespace:name`                                                                                                                                                                                                                                      |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | seznamy, položky mohou být `name=váha` | všechny biomy   | Filtr biomů podle názvu, podle typu a obě vyloučení. Váha je podíl daného biomu, takže se z několika motivů dá složit seznam pro každý biom                                                                                                                                                       |
| `minY`, `maxY`                                       | y bloku                                | limity kobky    | Pásmo, v němž musí ležet nejvyšší a nejnižší podlaha kobky. Místo, které v něm nemá místnost, o motiv přijde                                                                                                                                                                                      |
| `blocks`                                             | objekt seznamů                         | `walls` povinné | Rodiny bloků, jak ukazuje další tabulka. Každá položka je objekt bloku                                                                                                                                                                                                                            |
| `mobs`                                               | objekt hodnost na seznam               | žádný           | Moby pro každou hodnost. Viz Hodnosti mobů v kobkách                                                                                                                                                                                                                                              |
| `spawnGroups`                                        | seznam                                 | žádný           | Pojmenované skupiny mobů s rozsahem hloubky, druhy místností, kam patří, a `chance` od 0 do 100 (výchozí 100), tedy šance, že skupina pro spawner vůbec přichází v úvahu. Skupina, které šance vyřadí, se přeskočí, stejně jako ta mimo svůj rozsah hloubky                                       |
| `loot`                                               | objekt sada na seznam                  | žádný           | Položky truhel pro každou sadu kořisti. Viz Sady kořisti                                                                                                                                                                                                                                          |
| `lootLevels`                                         | 1 až 12                                | `6`             | Nejvyšší úroveň truhly. Úroveň truhly se bere z hloubky, přepočtené na tuto hodnotu, plus `lootBonus`                                                                                                                                                                                             |
| `lootBonus`                                          | číslo                                  | `0`             | Přidá se ke každé úrovni truhly v motivu                                                                                                                                                                                                                                                          |
| `swampy`                                             | true/false                             | `false`         | `true`: podlaha každé obyčejné místnosti (ne vchodu, bosse, jeskyně nebo jámy, ani místnosti postavené ze šablony) je `liquid` motivu, v úrovni chodicího povrchu. Schody dveří, šachty a pilíře zůstanou suché. `false`: podlahy jsou suché                                                      |
| `swampPercent`                                       | 1 až 100                               | `100`           | Používá se se `swampy`. Podíl podlahy, který je tekutý. `100`: celá podlaha, jako u samotného `swampy`. Méně: oddělená kulatá jezírka široká asi pět bloků a hluboká jeden blok se suchou podlahou mezi nimi, rozmístěná podle seedu místnosti. Schody dveří, šachty a pilíře zůstanou vždy suché |
| `decorators`                                         | objekt názvu na dekorátor              | žádný           | Dekorátory, které druhy místností a `boss` dungeonu mohou jmenovat v `decor`. Viz Dekorátory motivu                                                                                                                                                                                               |
| `rolls`, `difficulty`, `decay`                       | jako v kobce                           | žádný           | Výchozí hodnoty motivu. Vlastní hodnota kobky vyhraje, potom pravidla hloubky                                                                                                                                                                                                                     |
| `append`                                             | text, nebo seznam id motivů            | žádný           | Z souboru udělá přídavek k těmto motivům. Viz Přídavky motivů                                                                                                                                                                                                                                     |

Objekt bloku bere `block`, což je id bloku, a volitelně `meta`, které je výchozí 0, `weight`, které je výchozí 1 a je nejméně 1, a `properties`, což je mapa názvů stavů bloku na hodnoty. Každá kobka vybere jeden blok na rodinu a losování `variability` dovolí místnosti vybrat jiný.

Záznam rodiny lze zapsat také jako text: `id`, `id:meta`, `id=weight` nebo `id:meta=weight`, a `block` objektu může nést meta jako příponu, `minecraft:wool:14`. Blok, který nic nezaregistruje, například blok z modu, který není nainstalovaný, se vynechá s jedním řádkem v logu a rodina se přepne na záložní variantu, jak ukazuje další tabulka.

Rodiny bloků a jejich záložní hodnoty:

| Rodina     | Použití                                                        | Když motiv ji vynechá            |
| ---------- | -------------------------------------------------------------- | -------------------------------- |
| `walls`    | Stěny místností. Povinné v každém motivu                       | žádná, soubor se ignoruje        |
| `floors`   | Podlahy místností                                              | blok stěn                        |
| `ceilings` | Stropy místností                                               | blok stěn                        |
| `pillars`  | Pilíře a části pilířů místností                                | blok stěn                        |
| `fencing`  | Ploty kolem jam a propadlin                                    | blok stěn                        |
| `liquid`   | Tůně                                                           | voda                             |
| `cave`     | Jeskynní místnosti                                             | blok stěn                        |
| `air`      | Otevřený prostor v místnostech a chodbách                      | vzduch                           |
| `support`  | Sloupy pod podlahou nad vzduchem nebo kapalinou a pod vchodem  | blok podlah                      |
| `stairs`   | Schodišťové šachty                                             | schody z kamenných cihel         |
| `slabs`    | Spirálové a schodišťové šachty, kde schody potřebují polotovar | hladká deska z kamenných cihel   |
| `decay`    | Opotřebované bloky, od mírných po nejhorší                     | žádná, takže rozpad nic nepoloží |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stonebrick", "weight": 5 }, { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
  "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Hodnosti mobů v kobkách

Hodnosti moba jdou v tomto pořadí od 0 do 4: `common`, `hard`, `brute`, `elite` a `boss`. Hodnost bez mobů spadne na nejbližší nižší hodnost, která nějaké má. Když žádná nezbude, líheň se nepostaví. Druh místnosti v `mobs` jmenuje hodnost nebo skupinu spawnu a `difficulty` určuje, jak vysoko po hodnostech místnosti stoupají.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Položka moba je id entity s volitelným `=váha` a volitelnou příponou `{nbt}` napsanou za id. Id, které nic nezaregistruje, se z losování vynechá.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Klíč                   | Typ                          | Výchozí      | Co dělá                                                                       |
| ---------------------- | ---------------------------- | ------------ | ----------------------------------------------------------------------------- |
| `name`                 | text                         | povinné      | Název, podle něhož druh místnosti v `mobs` vybírá tuto skupinu                |
| `mobs`                 | seznam id entit              | žádný        | Moby ve skupině, jako u hodnosti                                              |
| `weight`               | číslo, nejméně 1             | `1`          | Podíl skupiny v losování                                                      |
| `minDepth`, `maxDepth` | 0.0 až 1.0                   | `0.0`, `1.0` | Rozsah hloubky, v němž skupina spawnuje. Jsou-li napsané obráceně, prohodí se |
| `kinds`                | seznam názvů druhů místností | libovolné    | Druhy místností, do kterých smí skupina spawnovat                             |
| `tier`                 | jeden z pěti názvů hodnosti  | žádný        | Hodnost, do které moby skupiny patří. Neznámá hodnost se zahodí               |

#### Sady kořisti

Každá sada kořisti je seznam položek. Truhla bere položky z té sady, kterou jmenuje její místnost. Pro běžnou místnost je to výchozí `basic`, pro místnost bosse `boss`. Sady `weak`, `basic`, `treasure` a `boss` jsou vestavěné a balíček může přidat vlastní.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Klíč       | Typ                | Výchozí          | Co dělá                                                                             |
| ---------- | ------------------ | ---------------- | ----------------------------------------------------------------------------------- |
| `table`    | id tabulky kořisti | povinné          | Tabulka kořisti z vanilly nebo balíčku, kterou truhla losuje                        |
| `weight`   | číslo, nejméně 1   | `1`              | Podíl položky mezi položkami, které úroveň truhly dovoluje                          |
| `minLevel` | 0 nebo více        | `0`              | Nejnižší úroveň truhly, na které se položka použije                                 |
| `maxLevel` | číslo              | libovolná úroveň | Nejvyšší úroveň truhly, na které se položka použije. Nesmí být nižší než `minLevel` |

#### Dekorátory motivu

Dekorátor je objekt s `type`, `block` (jedno id, nebo seznam id) a čísly, která jeho typ čte. Druh místnosti spustí dekorátory, které jmenuje v `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:carpet@14", "minecraft:carpet@11", "minecraft:carpet@5"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Klíč   | Hodnota            | Výchozí | Co dělá                                                                                                                                                                                                                                                        |
| ------ | ------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` nebo `room` | `cell`  | Jak se použije seznam `block` s více položkami. `cell`: každý položený blok si vybere vlastní položku, takže se mísí. `room`: každá místnost vybere jednu položku a použije ji každý blok tohoto dekorátoru v místnosti, třeba jedna barva koberce na místnost |

| Typ          | Čísla, která čte (výchozí)     | Co položí                                                                                                                                                                                                                                                                                                                                    |
| ------------ | ------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)        | Řady čtyř bloků podél stěn, každá `height` vysoká, s `gap` bloky mezi řadami                                                                                                                                                                                                                                                                 |
| `floorPatch` | `percent` (10)                 | Bloky na podlaze v tomto procentu políček podlahy                                                                                                                                                                                                                                                                                            |
| `scatter`    | `per100` (3), `on` (floor)     | Bloky náhodně na podlaze, stropě nebo stěnách, `per100` ze 100 šance na políčko                                                                                                                                                                                                                                                              |
| `pillarsRow` | `height` (3), `gap` (2)        | Řada pilířů uprostřed místnosti, `height` vysoká, rozestupy `gap`                                                                                                                                                                                                                                                                            |
| `bannerLine` | `gap` (4), `height` (2)        | Bloky zavěšené na stěnách každých `gap` bloků, `height` nad podlahou                                                                                                                                                                                                                                                                         |
| `torchLine`  | `gap` (4), `height` (2)        | Pochodně zavěšené na stěnách stejně jako řada praporů                                                                                                                                                                                                                                                                                        |
| `painting`   | `gap` (4), `height` (2), `art` | Obrazy zavěšené na stěnách každých `gap` bloků, `height` nad podlahou. `block` není potřeba. `art` je jedno id obrazu nebo jejich seznam a na každé místo se vybere obraz, který se tam na stěnu vejde. Bez `art` se použijí všechny obrazy, které může položit hráč. Když je `pick` nastaveno na `room`, každá místnost používá jeden obraz |
| `fill`       | `per100` (3), `loot` povinné   | Truhly na políčkách stěn, `per100` ze 100 šance na políčko, naplněné z pojmenované sady kořisti                                                                                                                                                                                                                                              |

`fill` bez nastavené `loot` se vynechá a `scatter` s `on`, které není `floor`, `ceiling` nebo `wall`, se zahodí, takže rozptyl dopadne na podlahu.

### Přídavky motivů

Přídavek přidává k jednomu nebo více motivům, aniž by je nahradil. Jeho soubor má klíč `append` a klíče, které zapisuje, se sloučí do každého jmenovaného motivu.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "meta": 1, "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Přídavky se uplatní poté, co se načtou všechny základní motivy všech balíčků, v pořadí jejich klíčů zdrojů, takže výsledek nezávisí na pořadí souborů.
- V přídavku se seznamové klíče připojují k: rodinám `blocks`, hodnostem `mobs`, sadám `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` a `spawnGroups`.
- Seznamový klíč pojmenovaný `remove:` následovaný svým klíčem místo toho položky odebere. `"remove:walls"` odebere položku stěn podle jejího id bloku a `"remove:decorators"` odebere dekorátor podle názvu.
- Skalární klíče nahradí základní hodnotu, jen když je přídavek zapíše: `weight`, `minY`, `maxY`, `lootLevels` a `lootBonus`. Klíče `rolls`, `difficulty` a `decay` se také nahradí, když jsou zapsané.
- `name`, `dimensions` a `dimensionsAreBlacklist` zůstanou tak, jak je má základní motiv.
- Přídavek, jehož cíl nejmenuje žádný motiv žádného balíčku, se přeskočí se zapsanou chybou. Přídavek, který by motivu nechal bez stěn, se neuplatní.

### Umísťování kobek

Místa se vybírají ze semínka světa. Místo se odmítne, když některý filtr selže, a odmítnuté místo se přeskočí, ne opakuje. Filtry biomů, dimenze a výšky jsou vlastní filtry kobky. Motiv přidává své v `dimensions`, seznamech biomů a v `minY` a `maxY`.

- `dimensions` a `biomes` filtrují, kde smí kobka generovat, stejně jako položky worldgenu.
- `noOceans` odmítne místo, jehož střední biom je oceán. Výchozí hodnota je `true`.
- `minDistance` drží místa jedné kobky od sebe. `group` dovolí, aby několik kobek sdílelo tento rozestup, a každá si drží největší `minDistance` ze skupiny.
- `at` připne kopie na přesné souřadnice a přeskočí `chance`, `minDistance` a filtr biomů.
- `locateAs` zapíše každé místo pod název pro `/locate`. Najde místo i předtím, než chunk vygeneruje.

Kobka zabírá jen půdorys svého vchodu, takže se vesnice drží stranou. Jak se postavená struktura najde a jak je mapa rozložena, viz [Kde se smí generovat](#kde-se-smí-generovat) a [Hledání umístěných struktur](#hledání-umístěných-struktur).

### Šablony v kobkách

Druh místnosti může jmenovat `.nbt` šablony ze složky `<namespace>/structures/` balíčku. Každá místnost tohoto druhu si vylosuje jednu šablonu podle váhy. Místnost převezme velikost šablony, otočenou podle otočení místnosti, a otočení, která smí mít, jsou vypsána v `turns`. Řádek 0 šablony sedí `yOffset` bloků nad podlahou patra. Jak se šablony píší a umisťují, viz [Umísťování šablon](#umísťování-šablon).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Obnova kobek

Kobka má stejný objekt `respawn` jako struktura a reset platí pro celou kobku. Každý chunkový řez kobky se zaznamená jako vlastní obnova, takže reset čeká, až se každý chunk načte, jako u každé struktury. Co dělá každý klíč, viz [Obnova struktur](#obnova-struktur).

### Poznámky

- Kobka se zapisuje po jednom chunku a žádný chunk nenačítá ani negeneruje své sousedy, aby dokončil svůj díl.
- Stejné semínko dá stejnou kobku a motiv i velikost místa se berou ze semínka světa.
- `depth` v pravidle hloubky nebo ve skupině spawnu je zlomek od 0.0 v nejvyšším patře do 1.0 v nejspodnějším, ne počet bloků.
- `biomeTypes` motivu jsou názvy biomových slovníků z 1.12.2 velkými písmeny, například `OCEAN`, `FOREST` a `PLAINS`.

## Pozemky vesnic

*generování světa*

`<namespace>/villages/*.json`

Cesta souboru je jméno pozemku, na které se pak může odkazovat `villagePieces`, aby ho ponechalo nebo vyřadilo.

Soubor v této složce přidává kus, který mohou vesnice stavět, vedle vanilla kusů. Dva druhy, zvolené pomocí `type`.

Každý klíč najednou. Skutečný soubor obsahuje jen ty, které potřebuje. Klíč označený pro jeden typ čte jen tento typ.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "profession": "minecraft:farmer",
  "career": 1,
  "ground": "minecraft:dirt",
  "apron": 2,
  "requires": ["mypack"]
}
```

### Každý pozemek

*pozemky vesnic*

| Klíč         | Používá | Hodnota                               | Výchozí          | Co dělá                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ------- | ------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`       | všechny | `farm` nebo `template`                | `farm`           | Který druh pozemku                                                                                                                                                                                                                                                                                                                                                 |
| `weight`     | všechny | celé číslo                            | `3`              | Jak často je tento pozemek vybrán oproti ostatním pozemkům balíčku                                                                                                                                                                                                                                                                                                 |
| `leastCount` | všechny | celé číslo                            | `1`              | Nejméně na vesnici, než se přičte velikost vesnice                                                                                                                                                                                                                                                                                                                 |
| `mostCount`  | všechny | celé číslo                            | `4`              | Nejvíce na vesnici, než se přičte velikost vesnice                                                                                                                                                                                                                                                                                                                 |
| `width`      | všechny | celé číslo                            | `7`              | Velikost napříč cestou                                                                                                                                                                                                                                                                                                                                             |
| `height`     | všechny | celé číslo                            | `4`              | Výška vyklizená nad zemí                                                                                                                                                                                                                                                                                                                                           |
| `depth`      | všechny | celé číslo                            | `9`              | Velikost směrem od cesty                                                                                                                                                                                                                                                                                                                                           |
| `apron`      | všechny | celé číslo                            | `2`              | Jak daleko smí být země od úrovně cesty pod pozemkem, než je odmítnuta nebo posunuta podél cesty: tolik bloků výplně pod ním, nebo zářezu do vyvýšeniny nad ním, a ne víc než tolik mezi jeho nejvyšším a nejnižším rohem. Široký pozemek v kopcích potřebuje víc. Nastavíš-li vysokou hodnotu, pozemek se terasuje rovnou do svahu, což na špatném místě sní horu |
| `ground`     | všechny | název bloku                           | `minecraft:dirt` | Čím se na svahu podsype                                                                                                                                                                                                                                                                                                                                            |
| `requires`   | všechny | seznam id módů nebo namespace balíčků | žádný            | Pozemek se vynechá, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                  |

Každý pozemek balíčku se vesnicím nabízí jako jedna položka, takže `weight` rozhoduje, který z tvých pozemků se vybere, jakmile o nějaký vesnice požádá. Který pozemek umístění použilo, se zapisuje do vlastních dat vesnice, takže se při načtení správně znovu postaví.

### Farmy

*pozemky vesnic*

`farm` je pole vanilly, popsané místo zakódované: pozemek požadované velikosti, orámovaný blokem, vyplněný řadami půdy oddělenými vodními kanály, osázený plodinou vybranou pro každý blok z tvého seznamu.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:log",
  "water": true,
  "rowWidth": 2
}
```

| Klíč       | Používá | Hodnota            | Výchozí              | Co dělá                                                                         |
| ---------- | ------- | ------------------ | -------------------- | ------------------------------------------------------------------------------- |
| `crops`    | farm    | seznam názvů bloků | pšenice              | Sází se po jednom na blok, v náhodné růstové fázi                               |
| `edge`     | farm    | název bloku        | `minecraft:log`      | Rám kolem pozemku                                                               |
| `soil`     | farm    | název bloku        | `minecraft:farmland` | Z čeho jsou řady                                                                |
| `water`    | farm    | boolean            | `true`               | `true`: vloží mezi řady vodní kanál. `false`: mezi řady se vodní kanál nevkládá |
| `rowWidth` | farm    | celé číslo         | `2`                  | Jak široká je každá řada půdy                                                   |

### Sestaveno ze šablon

*pozemky vesnic*

Pozemek `template` místo toho umístí jednu z tvých struktur `.nbt`, otočenou čelem k vesnické cestě.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "lootTable": "mypack:chests/smithy",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Pozemek `template`, jehož `structure` pojmenovává jednu z tvých [map struktur](#mapy-struktur), umístí jako pozemek celý složený celek. Velikost pozemku pak vychází z mapy, tedy z jejího půdorysu a naskládaných vrstev krát buňka, takže se `width`, `height`, `depth` a `integrity` nečtou. Vrstvy před `ground` mapy se zahloubí jako sklepy a vážené buňky palety se stále losují pro každou budovu zvlášť, takže se dvě věže ze stejné mapy mohou lišit.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Klíč             | Použito u | Hodnota          | Výchozí  | Co dělá                                                                                                                                             |
| ---------------- | --------- | ---------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template  | `namespace:name` | žádný    | Šablona, která se umístí, nebo jedna z tvých map struktur, která pak určí velikost pozemku                                                          |
| `integrity`      | template  | 1 až 100         | `100`    | Procento bloků šablony, které se objeví                                                                                                             |
| `lootTable`      | template  | `namespace:path` | žádná    | Tabulka kořisti, z níž se naplní každá truhla uvnitř umístěné šablony při prvním otevření. Pozemek, který pojmenovává mapu struktur, se nechává být |
| `respawn`        | template  | objekt           | žádný    | Vrátí pozemek zpět poté, co jej hráči vyčistí. [Obnova struktur](#obnova-struktur)                                                                  |
| `villagers`      | všechny   | celé číslo       | `0`      | Kolik lidí pozemek spawnuje                                                                                                                         |
| `villagerEntity` | všechny   | `namespace:name` | vesničan | Kdo tam bydlí, například tvoje vlastní varianta entity                                                                                              |
| `villagerX`      | všechny   | celé číslo       | `1`      | Kde se objeví, napříč pozemkem                                                                                                                      |
| `villagerY`      | všechny   | celé číslo       | `1`      | Kde se objeví, nad podlahou                                                                                                                         |
| `villagerZ`      | všechny   | celé číslo       | `1`      | Kde se objeví, do hloubky pozemku                                                                                                                   |
| `profession`     | vše       | `namespace:name` | náhodně  | Profese, kterou má každý obyvatel pozemku. Pozemek, který nějakou uvádí, spawnuje obyčejné vesničany, když je `villagerEntity` prázdné              |
| `career`         | vše       | int              | náhodně  | Povolání v rámci této profese, počítané od `1`, se svými prvními obchody. Číslo za počtem povolání profese vezme poslední z nich                    |
| `orderSign`      | template  | řetězec          | žádný    | Slovo `sign` zakázky, bez ohledu na velikost písmen. Pozemek postaví takovou ceduli a zakázka se otevře u truhly vedle ní, jen pro volné pracovníky |
| `orderX`         | template  | celé číslo       | `1`      | Kde cedule stojí, napříč pozemkem                                                                                                                   |
| `orderY`         | template  | celé číslo       | `1`      | Kde cedule stojí, nad podlahou                                                                                                                      |
| `orderZ`         | template  | celé číslo       | `1`      | Kde cedule stojí, do hloubky pozemku                                                                                                                |

## Mapy rozložení měst

*generování světa*

Mapa města nakreslí uliční plán vesnice na mřížku, jeden znak na buňku, a vesnice se rozloží podle výkresu, místo aby rostla. Ulice, náměstí a pozemky vzniknou ze stejných dílů, jaké používá rostlá vesnice, takže všechny volby cest, mosty, mola, slepé ulice, lampy, obratiště a středové prvky náměstí platí beze změny. Světová šablona mapu pojmenuje v `villageLayout`.

`<namespace>/citymaps/*.json`

```json
{
  "name": "Downtown",
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:concrete:14" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Nastavení  | Typ    | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                                                                              |
| ---------- | ------ | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`     | text   | název souboru | Jak se mapa jmenuje v logu                                                                                                                                                                                                                                                                                                                                                           |
| `cell`     | číslo  | `48`          | Rozteč mřížky v blocích, 8 až 128. Cesty vedou středem svých buněk v šířce cest balíčku a pozemky se ve svých buňkách centrují, takže buňka potřebuje místo pro nejširší pozemek plus rezervu na průčelí k ulici                                                                                                                                                                     |
| `palette`  | objekt | žádný         | Co který znak položí, popsáno níže                                                                                                                                                                                                                                                                                                                                                   |
| `map`      | seznam | žádný         | Řádky, nejvýše 64 na 64 buněk. Řádek kratší než nejširší je za svým koncem otevřený                                                                                                                                                                                                                                                                                                  |
| `settings` | objekt | žádný         | Nastavení vesnice jen pro tuto mapu, pod názvy, které používá světová šablona, například `villagePathCenterBlock`. Mají přednost před nastavením šablony a nastavení vesnice u biomu má stále přednost před nimi. Klíče, které určují, kde vesnice začínají, například `villageCitySpacing`, se čtou jen z nastavení vesnic balíčku, takže `settings` mapy se na ně nikdy nevztahují |

| Hodnota                                                                 | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Řada ulicových buněk podél řádku nebo sloupce se stane jedním boxem cesty v šířce cest balíčku. Kde se řada řádku kříží s řadou sloupce, vymaluje se křižovatka jako každá jiná. Osamělá ulicová buňka bez řady v obou osách se položí jako krátký výběžek podél řádku                                                                                                                                                                                                     |
| `"+": "plaza"`                                                          | Studna s prstencem náměstí. Řady procházejí buňkami náměstí, takže se ulice setkávají u studny, a náměstí na křižovatce postaví svou studnu, nebo středový prvek `villageWellStructure`, doprostřed křižovatky jako kruhový objezd. První náměstí v souboru je vlastní studna vesnice, která mapu připíná k místu, kde se vesnice zakládá; mapa bez něj se tam vycentruje                                                                                                  |
| `"a": "alley"`                                                          | Úzká řada. Budovy k ní míří průčelím, ale nic nepropojuje, platí obvyklé pravidlo uliček                                                                                                                                                                                                                                                                                                                                                                                   |
| `"J": "junction"`                                                       | Ulicová buňka položená v obou směrech, takže tam stojí křižovatka, i když výkres vede jen jedním směrem. Rameno napříč je dlouhé jednu buňku                                                                                                                                                                                                                                                                                                                               |
| `"b": "bulb"`                                                           | Ulicová buňka, která končí obratištěm. Jakmile mapa obsahuje buňku bulb, obratiště dostanou jen konce cest ležící v buňkách bulb, a to každý, který na ně má místo; mapa bez ní ponechává tři konce ze čtyř                                                                                                                                                                                                                                                                |
| `"E": { "kind": "elevated", "height": 8 }`                              | Ulicová buňka zvednutá na most o výšce `height` bloků, 2 až 64, nad nejvyšším terénem pod úsekem spojených zvýšených buněk, s rampou o jednom bloku na řádek na každém konci. Křižující ulice uvnitř úseku stoupá s ním. Úsek, jehož most nebo rampy by zasáhly řádek, který železnice nebo studna drží na vlastní úrovni, zůstane v úrovni terénu a do logu se zapíše řádek. Jakoukoli hodnotu lze takto zapsat jako objekt, kde `kind` určuje slovo                      |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Ulice položená a vydlážděná s vlastními klíči cest, které mají přednost před klíči mapy a šablony. Její šířka se řídí vlastními `villagePathExtraWidth`, `villagePathSidewalkWidth` a čárou a její povrch, čáry a chodníky vlastními klíči bloků, takže bulvár nebo ulička dostanou vlastní vzhled. Řada přebírá klíče své první buňky, která nějaké nastavuje. Ať je široká, nebo úzká, nakreslená ulice zůstává ulicí: nikdy se nepovažuje za uličku ani za slepou ulici |
| `"T": "mypack:tower"`                                                   | Buňka pozemku, položená podle této definice pozemku, vycentrovaná v buňce a otočená k nejbližší ulici                                                                                                                                                                                                                                                                                                                                                                      |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | Totéž, losované podle váhy ze seedu světa a polohy buňky, takže stejný svět tam vždy položí stejný pozemek                                                                                                                                                                                                                                                                                                                                                                 |
| `"g": "grow"`                                                           | Přenecháno růstu. Je-li nastaveno `villagePlotsLeast`, takové buňky vyplní rostlé čtvrti a výplň ulic a rozšíří se od mapy ven; bez něj buňka zůstane otevřená                                                                                                                                                                                                                                                                                                             |
| `.`                                                                     | Otevřený terén, nic se nepokládá                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Každá mapa si ze seedu světa vylosuje jedno ze čtyř natočení a otočí se celá, takže plán vypadá stejně z kterékoli strany. Cesty se pokládají první, takže pozemek, který by se překrýval s cestou nebo jiným pozemkem, zůstane otevřený se záznamem v logu, a název pozemku, který žádný balíček neposkytuje, nechá svou buňku otevřenou stejným způsobem. Mapa nemění, jak se díly zdobí: klíče cest, `villageBlocks`, lampy i náhrada studny se čtou stejně jako u rostlé vesnice. Z nakreslené mapy nic neroste: vedle jejích ulic se nedoplňují žádné uličky a její konce cest dostanou obratiště, tři ze čtyř jako obvykle nebo podle jejích buněk bulb, ale žádné domy podél nich.

## Souvislé město

*generování světa*

Souvislé město nemá okraj. Při `villageCitySpacing` rovném `1` je každá čtvrť světa vlastním městem: náměstí se studnou uprostřed a ulicemi z něj, které navazují na ulice okolních čtvrtí. Město se generuje všude, kam hráči zajdou, bez volné krajiny mezi městy.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Nastavení             | Typ                    | Výchozí | Co dělá                                                                                                                                                                                         |
| --------------------- | ---------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | boolean                | `false` | `true`: klade vlastní městské ulice RDPL. Souvislé město ho potřebuje `true`. `false`: RDPL žádné vlastní městské ulice neklade                                                                 |
| `villageCitySpacing`  | celé číslo, 0 až 256   | `0`     | `1` udělá z každé čtvrti město, což dělá město souvislým. Na 1.12.2 cokoli mění jen `1`: `0` i každé jiné číslo nechávají vesnice seedované podle `structureSpacing` jako dřív                  |
| `villageBlockSizes`   | seznam `size=weight`   | prázdný | Jak hluboké jsou bloky mezi rovnoběžnými ulicemi, losované jednou pro čtvrť, takže město míchá jemné a hrubé mřížky                                                                             |
| `villagePlotsMost`    | celé číslo, 0 nebo víc | `0`     | Nejvíc pozemků, které čtvrť obsadí. 0 žádný strop nestanoví                                                                                                                                     |
| `villagePlotsBackRow` | boolean                | `true`  | `true`: usadí pozemek za každý pozemek, který čelí ulici, takže se zastaví i vnitřek každého bloku domů. `false`: za nimi se žádný pozemek neusadí, takže vnitřek každého bloku zůstane prázdný |

Čtvrť je čtverec světa dvakrát tak široký jako největší pozemek, plus náměstí a ulice na každé straně, zaokrouhlený nahoru na 16 bloků a nikdy menší než 96. Každé další nastavení ulic, od bloků cest po lampy, mosty, tunely a kanalizaci, zdobí souvislé město stejně jako každé jiné. `villagePlotsLeast` nemá žádný účinek, protože každá čtvrť je už celé město. Čtvrť, jejíž plán obsahuje dva nebo méně pozemků a studní, zůstane prázdná, jako každé tak malé město.

**Jak se ulice setkávají.** Každá čtvrť založí svou studnu ve stejném chunku čtvrti a vede obě ulice, které se u její studny kříží, tedy její hlavní kříž, až k okraji čtvrti. Křížové ulice sousedních čtvrtí proto navazují do rovných tříd, které pokračují dál přes svět, a setkají se na švu mezi dvěma čtvrtěmi, aniž by jedna o druhé věděla. Nic, co čtvrť položí, nepřekračuje její okraj, takže čtvrť vyjde stejně, ať vznikl dřív kterýkoli její soused, a její studna se nikdy nepřesune.

**Co to stojí.** Každý chunk souvislého města je zastavěný, takže nový terén všude stojí tolik, co střed velkého města: umístění budov a jejich osvětlení. Hráč, který rychle letí, generování předběhne a při generování nových čtvrtí klesá rychlost ticků. Předgenerování terénu, na kterém hráči začínají, pomocí `pregenOnNewWorld` nebo `/rdplserver pregen` a střední vzdálenost dohledu to udrží na uzdě, ale TPS zůstává nižší než v běžném světě, dokud hráči prozkoumávají nový terén. Uložený svět roste s prozkoumaným terénem jako každá zastavěná země. Hra drží v paměti jen vesnice do 96 chunků od hráče nebo spawnu, zbytek zabalí do záznamu vesnic v uloženém světě a přečte ho zpět, přesně tak, jak byl, když se okolní terén vytváří znovu.

## Retrogen

*generování světa*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Nastavení             | Typ     | Výchozí | Co dělá                                                                                                                                                                                                                           |
| --------------------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | boolean | `false` | `true`: doplní chunky uložené dřív, než položka existovala, u každé položky worldgenu označené `"retrogen": true`. `false`: chunky, které už existují, se nechávají být                                                           |
| `adoptExistingChunks` | boolean | `false` | `true`: starý chunk spatřený poprvé se označí, jako by ho tento balíček už vygeneroval, a nikdy se nedožene. `false`: dožene se jako každý jiný. Chceš-li vyplnit existující svět, nastav `retrogen` na `true` a tohle na `false` |

Položka s `"retrogen": true` se vygeneruje do chunků, které byly uloženy dřív, než jsi ji přidal. Každý chunk si zaznamenává, co už dostal, takže se nic neprovede dvakrát.

Příznak u položky ji jen označí jako způsobilou. Příznak u položky ji jen označí jako způsobilou. Doplňování běží, když je `retrogen` `true`, což nastavuje balíček v bloku `settings`; ve výchozím stavu je `false`. Vedle něj rozhoduje `adoptExistingChunks`, co se stane, když se starý chunk uvidí poprvé: `true`, chunk se označí, jako by ho tento balíček už vygeneroval, a nikdy se nedoplňuje; `false`, doplní se jako každý jiný. Nastavení `retrogen` na `true` při `adoptExistingChunks` nastaveném na `true` nedělá nic, protože každý starý chunk se odepíše dřív, než se dostane do fronty. Chceš-li vyplnit existující svět, nastav `retrogen` na `true` a `adoptExistingChunks` na `false` obojí současně.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

Změna `retrogenKey` v konfiguraci udělá z každého chunku znovu způsobilý chunk, což přidá nové žíly přes staré, takže se hustota zdvojnásobí. To je záměrné a je to důvod, proč je klíč ruční.

[dungeon](#procedurální-kobky) se zapojuje stejným způsobem přes `"retrogen": true` v jejím souboru, výchozí hodnota je `false`. Staví se do uložených chunků, které ji nikdy neměly, každá kobka s vlastním tokenem, a chunk, který si nárokuje mapa struktur, zůstane beze změny. Kobka má podíl jen v chunku, který dosáhne její místo, takže většina chunků nic nedostane.

```json
{
  "themes": ["mypack:stone_crypt"],
  "retrogen": true
}
```

Když průchod dohoní všechny čekající chunky, vestavěná karta `rdpl:retrogen_done` se ukáže všem online hráčům, pokud balíček definuje kartu pod tímto id. Viz [Vestavěná pravidla](08-game-modes.md#vestavěná-pravidla).

Kolik uložených chunků se doplní za tick, určuje `retrogenChunksPerTick` v kategorii konfigurace `worldgen`, ve výchozím stavu `2`. Vyšší číslo skončí dřív, ale víc sekne.

## Předgenerování

*generování světa*

Vytvoření terénu světa předem, aby při hraní nikdo negeneroval chunky: žádné zpoždění chunků, známá velikost na disku a jedno čekání na začátku místo sekaného první hodiny.

Prvních 12 chunků kolem spawnu se přebírá vždy, ať balíček říká cokoli, protože hra sama vytvoří přesně tolik, než se kdokoli připojí. Ponechán sám by tento terén přišel neosvětlený a dodělával by se chunk po chunku, jak ho hráč prochází; po převzetí se dokončí jedním průchodem a hráč přistane na terénu, který je už hotový. `pregenOnNewWorld` nastavuje, jak daleko sáhnout dál, a příkaz spustí jeden ručně.

`/rdplserver pregen <radius>` vytvoří každý chunk v tolika chuncích od místa, kde se spustí. `status` řekne, jak daleko je, `stop` ho ukončí a `<radius> relight` spustí jen průchod osvětlením nad terénem, který už existuje, dodělá švy, k nimž běh nedosáhl, a to, co nebylo nikdy vytvořeno, nechá být.

Zatímco běh probíhá, všichni jsou zadrženi: stanou se pozorovateli, drží se na místě, uprostřed obrazovky se jim ukazuje pulzující řádek a svět kolem nich je pozastavený. Režim, v jakém každý hráč přišel, se zapíše na hráče ve chvíli, kdy je zadržen, takže uložení uprostřed běhu, pád ani opětovné připojení nikoho nenechá uvězněného jako pozorovatele; dokončení běhu vrátí přesně režim, který vzalo, nebo `worldGameMode` balíčku, je-li nastaven. Průběh se hlásí každou desetinu, každý běh si po dokončení znovu osvětlí svůj čtverec a když je vše hotovo, hráči jsou propuštěni a pozdraveni. Běh, který doběhne, nikoli ten zastavený, také spustí funkci balíčku `pregenRuns` a odpálí [skriptovou událost](09-control-1.md#události-skriptů) `pregen_done`. Jak daleko byla každá dimenze vytvořena, se ukládá do světa, takže hotový svět už nikdy neběží znovu, pokud z disku nezmizí některý ze souborů, v nichž leží terén dimenze; to se pozná a tato jedna dimenze se přegeneruje.

V balíčku patří tyto klíče do bloku `settings` [světové šablony](06-the-world-1.md#šablony-světa), jako každý jiný klíč `chunks`. Zobrazeny jsou všechny, jen `pregenBorderLimit` chybí, protože ten drží jen konfigurace:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": [0, -1],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": [1],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenKeepLoaded": 2048,
    "pregenPauseAbove": 2000,
    "pregenMillisPerRound": 200,
    "pregenRunningSays": "Budujeme tvůj svět, hotovo %d%%",
    "pregenRelightSays": "Osvětlujeme tvůj svět, hotovo %d%%",
    "pregenFinishedSays": "Tvůj svět je připraven",
    "pregenStoppedSays": "Budování světa zastaveno",
    "pregenSpectatingSays": "Pozorování, dokud svět není připraven",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Balíček požadoval zálohu světa",
    "resetSays": "Balíček požadoval reset mapy",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "pregenRuns": "rubyworld:after_pregen",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "welcomeSays": ["Vítej ve Ruby World!", "-1=Vítej v Netheru!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"]
  }
}
```

### Co se vytváří

*předgenerování*

`config/mct_resourcedatapackloader_mixin.cfg`

```ini
chunks {
    I:pregenBorderLimit=8192
}
```

| Klíč                          | Co dělá                                                                                                                                                                                                                                                                                                           | Proč to nastavit                                                                   |
| ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Poloměr v chuncích vytvořený kolem spawnu, než kdokoli začne hrát. 12 je minimum a 0 znamená toto minimum, nikoli nic, protože hra vytvoří 12 chunků kolem spawnu sama: běh tento terén převezme a osvětlí jedním průchodem, místo aby ho nechal pomalu docházet za hráčem. Zvyš ho, chceš-li sáhnout dál než hra | Nastaví, jak daleko balíček sahá za terén, který hra vytváří už sama               |
| `pregenDimensions`            | Které dimenze se vytvářejí, v pořadí, každá kolem svého spawnu, podle id nebo `namespace:name` souboru dimenze balíčku                                                                                                                                                                                            | Přidejte Nether, End nebo vlastní dimenze                                          |
| `pregenAllDimensions`         | Každá registrovaná dimenze místo seznamu, nejdřív Overworld                                                                                                                                                                                                                                                       | Balíčky s mnoha dimenzemi. Počítají se dimenze každého módu, takže hlídej velikost |
| `pregenDimensionsWhenEntered` | Tyto se vytvoří, když do nich někdo poprvé vkročí, a znovu všechny zadrží, dokud není hotovo. Id nebo `namespace:name` souboru dimenze balíčku                                                                                                                                                                    | Dimenze, které většina hráčů nenavštíví; kdo tam nikdy nejde, neplatí nic          |
| `pregenToBorder`              | Vyplní každou dimenzi až k hranici světa místo poloměru                                                                                                                                                                                                                                                           | Omezené světy                                                                      |
| `pregenBorderLimit`           | Jak daleko smí hranice sahat, než se běh odmítne. Jen konfigurace, nikdy klíč balíčku                                                                                                                                                                                                                             | Pojistka proti utečenému běhu; zvyšuj ji, jen když znáš čas a disk, které dovolí   |

### Jak se běh chová

*předgenerování*

| Klíč                   | Co dělá                                                                                                                                                                                                                                                                                                                                    | Proč to nastavit                                                                    |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------- |
| `pregenResume`         | Zastavený nebo přerušený běh pokračuje tam, kde skončil. Dimenze, střed a poloměr běhu se při jeho spuštění zapíšou do uloženého světa, takže pád, výpadek proudu i ukončení uprostřed běhu se při dalším načtení obnoví zhruba deset sekund od místa, kde skončily. Běh zastavený záměrně, příkazem nebo hlídacím psem, zůstane zastavený | Dlouhé běhy na serverech; malé běhy se bez toho levně spustí znovu                  |
| `pregenKeepLoaded`     | Chunky držené načtené za během, aby byli sousedé chunku po ruce, když se zdobí a osvětluje                                                                                                                                                                                                                                                 | Zvyš to, pokud znovuosvětlení hlásí mnoho chunků odložených na později; stojí paměť |
| `pregenPauseAbove`     | Běh odpočívá, když na zápis čeká tolik chunků                                                                                                                                                                                                                                                                                              | Sniž to pro pomalý disk                                                             |
| `pregenMillisPerRound` | Jak dlouho smí každý tick trávit tvorbou terénu                                                                                                                                                                                                                                                                                            | Zvyš to na prázdném světě, sniž na serveru, na kterém se hraje                      |

Předgenerování má vlastní rychlou cestu pro osvětlení a ustoupí stranou, když je nainstalován světelný engine jako Alfheim nebo Phosphor, a práci nechá na něm. Tak či tak skončíš s hotovým, plně osvětleným terénem.

Spusť ho sám před vydáním, v poloměru, který se bude dodávat, od začátku do konce. Chunky rostou s druhou mocninou poloměru, 63 tak či tak je šestnáct tisíc chunků, 500 je přes milion, zhruba deset kilobajtů každý, takže složka regionů tvého testovacího světa a čas na hodinách jsou poctivá čísla, která dát hráčům. Nevydávej poloměr, který nikdy neběžel.

### Co se hráčům zobrazí

*předgenerování*

| Klíč                                                                                | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                    | Proč to nastavit                                                                                                                          |
| ----------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenRelightSays`, `pregenFinishedSays`, `pregenStoppedSays` | Zprávy v chatu pro každou fázi. První dvě mohou obsahovat `%d` pro procenta a za ním `%s` pro název dimenze, nebo `%1$d` a `%2$s`, aby šly v libovolném pořadí, a vždy končí ` - ETA 00:00:00` pro daný průchod, což není nastavení. Dokončeno a zastaveno se říká jednou, když je hotovo vše, co se žádalo, a končí ` - Total time 00:00:00` pro celek, což také není nastavení                                                           | Přeformuluj je hlasem svého balíčku, pojmenuj dimenzi, když se vytváří víc dimenzí, nebo je ztlum                                         |
| `pregenSpectatingSays`                                                              | Řádek uprostřed obrazovky, který se ukazuje, zatímco se tvoří terén. Ponechaný ve výchozím stavu mluví jazykem každého hráče; prázdný nezobrazí nic                                                                                                                                                                                                                                                                                        | Drž ho pod zhruba pětatřiceti znaky, jinak ho malá okna ořežou                                                                            |
| `pregenLogo`                                                                        | Kde stojí logo, když předgenerování skončí: `left`, `center` nebo `right`, nad textem uprostřed obrazovky, ukázané na pár sekund a pak se vytratí spolu s mlhou                                                                                                                                                                                                                                                                            | Zobrazuje se vždy; neznámé slovo se čte jako `center`                                                                                     |
| `welcomeSays`                                                                       | Zelené uvítání, ukázané při každém přihlášení a po předgenerování. Holá položka je řádek pro všude; položka `dimension=message` ho pro danou dimenzi přepíše a také pozdraví každého, kdo tam přijde, např. `"-1=Welcome to the Nether!"`. Prázdná zpráva za `=` danou dimenzi ztlumí; prázdný seznam nezobrazí nic. Ponechané ve výchozím stavu mluví jazykem každého hráče                                                               | Jeden holý řádek pojmenuje tvůj balíček; přidej řádky pro dimenze, aby každý svět dostal své téma. Drž řádky pod zhruba pětatřiceti znaky |
| `saysCard`                                                                          | Ukazuje řádky, které tento mód říká, tedy uvítání, průběh předgenerování a řádky hrozeb, jako kartu v pravém dolním rohu místo v chatu. Karta se vsune, zůstane osm sekund a zmizí, a ukáže se i přes otevřenou obrazovku                                                                                                                                                                                                                  | Nastav na `true`, když je chat rušný nebo když mají řádky působit jako součást světa, ne jako běžný rozhovor v chatu                      |
| `saysIcon`                                                                          | Předmět nakreslený na kartě, např. `minecraft:compass`. Prázdný nenakreslí žádný                                                                                                                                                                                                                                                                                                                                                           | Dej kartě emblém svého balíčku                                                                                                            |
| `saysColor`                                                                         | Barva pozadí karty jako hex, např. `1E2630`. Prázdná používá tmavou břidlici                                                                                                                                                                                                                                                                                                                                                               | Přizpůsob paletě svého balíčku                                                                                                            |
| `saysImage`                                                                         | PNG z klientských prostředků balíčku, např. `rubyworld:textures/gui/card.png`, roztažený přes kartu jako její pozadí a nakreslený přes barvu. Prázdný nenakreslí žádný                                                                                                                                                                                                                                                                     | Dej kartě malovaný panel; drž obrázek široký a nízký, roztáhne se na to, co text potřebuje                                                |
| `saysBackground`                                                                    | Kreslí panel karty, její okraj a barevný pruh a tmavé pozadí za uvítáním a poznámkami uprostřed obrazovky, zatímco je hráč zadržen. Při `false` zůstane jen text, který si drží stín, a `saysImage`, je-li nastaven                                                                                                                                                                                                                        | Nech řádky vznášet se nad světem, nebo nech malovaný `saysImage` stát samostatně                                                          |
| `saysFont`                                                                          | Písmo, jímž se kreslí text karty, zadané jako `namespace:name`, např. `rubyworld:runes`. Prázdné používá písmo RDPL, `resourcedatapackloader:rdpl`. Soubor, který pojmenovává, je popsán v části Karty                                                                                                                                                                                                                                     | Dej kartě vlastní písmo svého balíčku                                                                                                     |
| `toasts`                                                                            | Které z toastů hry, tedy vyskakovacích oken v pravém horním rohu, se ukazují. `true` ukáže všechny a `false` žádný; seznam ukáže jen druhy, které jmenuje: `advancements`, `recipes` pro odemčené recepty, `tutorial` pro rady, jak na to, `system` pro vlastní oznámení hry a `other` pro každý toast, který zbytek nepokrývá, například z jiných módů. Výchozí nastavení nezobrazí žádný. Klient hráče si hodnotu převezme při připojení | Nech `["advancements"]`, když tvůj balíček vede hráče pomocí pokroků a ostatní překážejí                                                  |

### Záloha a reset mapy

*předgenerování*

| Klíč                    | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | Proč to nastavit              |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------- |
| `pregenBackup`          | Zkopíruje svět do nedotčené zálohy, jakmile předgenerování skončí, zatímco jsou hráči stále zadrženi. Generování se pak platí jednou: pozdější reset nebo nový svět na stejném balíčku a seedu obnoví kopii místo nového generování, což je mnohem rychlejší než předgenerovat dvakrát. Kopie se drží mimo uložený svět, v `rdpl-pristine/<world>` vedle něj, takže ji zálohy jiného módu nezametou a neobjeví se ve složce, kterou spravují. Kopie, jejíž balíčky už neodpovídají načteným, se zahodí a znovu se uloží ze světa v ruce, takže změna balíčku nikdy neresetuje na cizí mapu | `false`                       |
| `pregenBackupSays`      | Řádek uprostřed obrazovky, který se hráčům ukazuje, zatímco se kopie vytváří, s procenty za ním. Prázdný nezobrazí nic a kopie se vytvoří tiše                                                                                                                                                                                                                                                                                                                                                                                                                                             | `Pack requested world backup` |
| `resetSays`             | Řádek uprostřed obrazovky, který se hráčům ukazuje, zatímco `/rdplserver reset` nebo konec kola vrací mapu zpět. Prázdný resetuje tiše                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `Pack requested map reset`    |
| `resetSendsTo`          | Kam se hráči po resetu umístí: `spawn`, pozice jako `x,y,z` nebo `dimension:x,y,z` pro poslání do jiného světa, čímž reset všechny uloží do lobby místo zpět do arény                                                                                                                                                                                                                                                                                                                                                                                                                      | `spawn`                       |
| `resetRuns`             | Funkce spuštěná po vyčištění mapy resetem, zadaná jako `namespace:path`. Tohle znovu staví arénu, protože balíček, který mapu vytvořil z funkce, ji může prostě spustit podruhé. Prázdná nespustí nic                                                                                                                                                                                                                                                                                                                                                                                      | prázdné                       |
| `pregenRuns`            | Funkce, která se spustí, když předgenerování skončí, pojmenovaná `namespace:path`, poté, co se ukáže řádek o dokončení, a před propuštěním hráčů. Zastavený běh ji nespouští. Prázdné nespustí nic                                                                                                                                                                                                                                                                                                                                                                                         | prázdné                       |
| `resetClearsEntities`   | Odstraní každou entitu, která není hráč. Mobové, upuštěné předměty i zkušenosti zmizí, čímž mapa zůstane tak, jak začala                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `true`                        |
| `resetClearsScores`     | Vrátí každý cíl, který balíček vede, na nulu, takže nový zápas začíná od nuly. Samotné týmy se zachovají                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | `true`                        |
| `resetClearsInventory`  | Vyprázdní inventář každého hráče, včetně brnění a druhé ruky, takže kolo začíná tím, co mapa rozdá, a ne tím, co zbylo z minulého. `gives` strany se hned poté rozdá znovu                                                                                                                                                                                                                                                                                                                                                                                                                 | `false`                       |
| `resetClearsGates`      | Zapomene všechna odemčení bran a počty každého týmu, takže brány týmů začnou znovu zamčené. Brány držené pro jednoho hráče nebo celý svět zůstanou nedotčeny                                                                                                                                                                                                                                                                                                                                                                                                                               | `false`                       |
| `resetClearsCards`      | Zapomene, které karty jednou za svět už se spustily, takže se mohou spustit znovu v dalším kole                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                       |
| `resetClearsData`       | Vyprázdní data, která skripty uchovávají, světová, každého hráče a každého týmu, tak jak je ukládají `data()`, `data(player)` a `teamData(name)`                                                                                                                                                                                                                                                                                                                                                                                                                                           | `false`                       |
| `resetClearsClaims`     | Uvolní každý zabraný chunk, kotvu a čekající zábor ve všech dimenzích                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsOwnership`  | Zapomene každý záznam vlastníka. Použijte s `resetClearsClaims`, protože zábory bez vlastníků by zůstaly ukazovat na nikoho                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `false`                       |
| `resetClearsEnderChest` | Vyprázdní truhlu Endu každého hráče. Hráč, který byl při resetu offline, má při dalším přihlášení vyprázdněno to z inventáře, zkušeností a truhly Endu, co je nastaveno na mazání, takže nikdo si nenechá, co zůstalo z minulého kola                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsExperience` | Vrátí zkušenosti každého hráče na úroveň nula                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                       |

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](06-the-world-2.md) · [Další →](08-game-modes.md)
