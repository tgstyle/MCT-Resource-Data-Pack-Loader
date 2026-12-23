[Indice](../../HOWTO.md#italiano) · [← Precedente](06-the-world.md) · [Successivo →](08-game-modes.md)

# Generazione del mondo

## Voci di worldgen

*generazione del mondo*

`<namespace>/worldgen/*.json`

Il percorso del file nomina la voce, e le forme `belt`, `field` e `vein` ricavano il proprio rumore da esso, quindi rinominare un file sposta ciò che genera.

Descrive qualcosa che si genera. Ogni voce è una **forma** piazzata da una **propagazione**, filtrata da dove è consentita.

```json
{
  "block": "mypack:ruby_ore",
  "blocks": [
    { "block": "mypack:ruby_ore", "weight": 80 },
    { "block": "minecraft:magenta_wool", "weight": 20 }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": ["minecraft:overworld"],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:windswept_hills"],
  "biomeTypes": ["mountain"],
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
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "prospectAs": "Ruby",
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Solo `block` è obbligatorio; tutto il resto si può omettere e assume il valore predefinito. `blocks` sostituisce `block` quando uno solo non basta e ha un esempio proprio più sotto.

### Cosa piazza

*voci di worldgen*

| Chiave     | Obbligatorio | Valore                                   | Predefinito             | Cosa fa                                                                                             |
| ---------- | ------------ | ---------------------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------- |
| `block`    | sì           | nome del blocco                          |                         | Ciò che viene piazzato                                                                              |
| `blocks`   | no           | elenco di oggetti                        | nessuno                 | Un elenco con pesi, usato al posto di un solo blocco. Vedi sotto                                    |
| `size`     | no           | intero o intervallo                      | `8`                     | Quanti blocchi piazza un tentativo, o quanto è grande una forma con un raggio                       |
| `attempts` | no           | intero o intervallo                      | `8`                     | Quante volte per chunk ci prova                                                                     |
| `replace`  | no           | elenco di nomi di blocchi o oggetti      | `["minecraft:stone"]`   | Cosa può sostituire. Vedi sotto                                                                     |
| `adjacent` | no           | elenco di nomi di blocchi o oggetti JSON | nessuno                 | Piazza solo dove uno di questi sta tra i 26 blocchi che toccano il punto. Stesse forme di `replace` |
| `sparse`   | no           | booleano                                 | `false`                 | `true`: sparpaglia i blocchi invece di impacchettarli insieme. `false`: li impacchetta insieme      |
| `shape`    | no           | oggetto                                  | `{ "type": "cluster" }` | La forma che assume. Vedi [Forme](#forme)                                                           |
| `spread`   | no           | oggetto                                  | `{ "type": "even" }`    | Dove viene messo. Vedi [Propagazioni](#propagazioni)                                                |

### Dove può generarsi

*voci di worldgen*

| Chiave                   | Obbligatorio | Valore                     | Predefinito     | Cosa fa                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------ | ------------ | -------------------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | no           | intero                     | `0`             | La y più bassa a cui piazza                                                                                                                                                                                                                                                                                                                                                |
| `maxHeight`              | no           | intero                     | `64`            | La y più alta a cui piazza                                                                                                                                                                                                                                                                                                                                                 |
| `dimensions`             | no           | elenco di id di dimensioni | ogni dimensione | In quali dimensioni funziona                                                                                                                                                                                                                                                                                                                                               |
| `dimensionsAreBlacklist` | no           | booleano                   | `false`         | `true`: quell'elenco diventa l'elenco delle dimensioni da evitare. `false`: gira solo in quelle dimensioni                                                                                                                                                                                                                                                                 |
| `biomes`                 | no           | elenco di nomi di biomi    | ogni bioma      | In quali biomi viene eseguita. Un nome semplice viene letto prima nel namespace del pack, poi come `minecraft`                                                                                                                                                                                                                                                             |
| `biomeTypes`             | no           | elenco di tipi di bioma    | nessuno         | Biomi in base alla parola di tipo, come `forest` o `nether`                                                                                                                                                                                                                                                                                                                |
| `biomesAreBlacklist`     | no           | booleano                   | `false`         | `true`: quegli elenchi diventano quelli da evitare. `false`: gira solo nei biomi elencati                                                                                                                                                                                                                                                                                  |
| `minTemperature`         | no           | decimale                   | `-100.0`        | Il bioma più freddo in cui si genera                                                                                                                                                                                                                                                                                                                                       |
| `maxTemperature`         | no           | decimale                   | `100.0`         | Il bioma più caldo in cui si genera                                                                                                                                                                                                                                                                                                                                        |
| `minRainfall`            | no           | decimale                   | `-100.0`        | Il bioma più secco in cui si genera                                                                                                                                                                                                                                                                                                                                        |
| `maxRainfall`            | no           | decimale                   | `100.0`         | Il bioma più umido in cui si genera                                                                                                                                                                                                                                                                                                                                        |
| `minDistanceFromSpawn`   | no           | intero, blocchi            | `0`             | La distanza dallo spawn del mondo oltre la quale inizia a generare                                                                                                                                                                                                                                                                                                         |
| `caveRegions`            | no           | elenco di nomi di regioni  | nessuno         | Genera solo dentro queste [regioni di grotte](06-the-world.md#regioni-di-grotte)                                                                                                                                                                                                                                                                                           |
| `snap`                   | no           | `floor` o `ceiling`        | nessuno         | Sposta prima ogni tentativo in verticale fino al pavimento o al soffitto di grotta più vicino                                                                                                                                                                                                                                                                              |
| `snapDepth`              | no           | intero                     | `0`             | Di quanto `snap` si spinge oltre la superficie, verso il basso da un pavimento e verso l'alto da un soffitto. `0` resta nello spazio aperto contro la superficie, `1` è il blocco di superficie stesso, `2` quello dietro. Ciò che può sovrascrivere è sempre regolato da `replace`, quindi è così che un pack mette a bande un blocco appena sotto il suolo anziché sopra |

### Segni in superficie e follower

*voci di worldgen*

| Chiave            | Obbligatorio | Valore                            | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | ------------ | --------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | no           | elenco di `block=weight`          | nessuno               | Blocchi lasciati sparsi in superficie sopra un filone generato, così il giocatore capisce cosa c'è sotto terra; scegli quelli adatti al contenuto del filone. `empty=weight` lascia un punto libero. Una voce senza peso, o con un peso inferiore a 1, viene registrata nel log e scartata, e nessun indicatore viene lasciato sulle strade e sugli edifici di un villaggio o di una città                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `indicatorCount`  | no           | intero o intervallo               | `1`                   | Quanti punti in superficie ottiene ogni filone generato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `indicatorSpread` | no           | intero, blocchi                   | `0`                   | Quanto oltre l'impronta del filone può cadere un indicatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `then`            | no           | elenco di `name=weight` o oggetti | nessuno               | Voci di worldgen che crescono da questa subito dopo che si è generata, agganciate ad essa: l'origine del follower è posta appena fuori dal bordo di questo filone, nella direzione data da `thenSpread` e `thenDepth`, così i due si toccano. Una voce è `name=weight`, oppure un oggetto con `name`, `weight` e i propri `spread` e `depth` (intero o intervallo) che prevalgono su quelli del filone per quel solo follower, così un elenco può mandare una punta di diamante verso il basso e un ramo di lato. Un nome semplice viene letto nel namespace di questo pack, `empty=weight` non mette in coda nulla. Un follower mantiene la propria forma, i propri blocchi, la propria dimensione e il proprio `replace` ma salta i propri tentativi, la probabilità, la fascia di altezza e i filtri sui biomi, e può portare a sua volta `then`, per quanto in profondità il pack voglia; una voce che si è già generata nella stessa catena la ferma |
| `thenCount`       | no           | intero o intervallo               | `1`                   | Quanti follower diversi vengono scelti da quell'elenco per ogni filone generato, ogni voce al massimo una volta, quindi un conteggio pari alla lunghezza dell'elenco fa crescere ciascuno di essi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `thenSpread`      | no           | intero, blocchi                   | il raggio della forma | Quanto può inclinarsi di lato la direzione in cui cresce un follower, sorteggiata da meno questo valore a più questo valore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `thenDepth`       | no           | intero o intervallo               | `0`                   | Quanto la direzione si inclina verso il basso (negativo) o verso l'alto. `0` senza inclinazione laterale fa pendere il follower dritto in basso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `prospectAs`      | no           | stringa                           | il nome del file      | Come un oggetto di prospezione chiama questa voce nella sua lettura, ad es. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

### Retrogen e requisiti

*voci di worldgen*

| Chiave        | Obbligatorio | Valore                                  | Predefinito                    | Cosa fa                                                                                       |
| ------------- | ------------ | --------------------------------------- | ------------------------------ | --------------------------------------------------------------------------------------------- |
| `retrogen`    | no           | booleano                                | `false`                        | `true`: genera anche nei chunk già esistenti. `false`: solo nei chunk che non esistono ancora |
| `retrogenKey` | no           | stringa                                 | la chiave della configurazione | Sostituisce la chiave di retrogen solo per questa voce                                        |
| `requires`    | no           | elenco di id di mod o namespace di pack | nessuno                        | La voce viene saltata a meno che tutti siano presenti                                         |

### Blocchi con peso

*voci di worldgen*

`blocks` sostituisce `block` quando una sola voce non basta. I pesi sono relativi, quindi 80 e 20 sono quattro a uno.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| Chiave       | Obbligatorio | Valore                        | Predefinito | Cosa fa                                                                                           |
| ------------ | ------------ | ----------------------------- | ----------- | ------------------------------------------------------------------------------------------------- |
| `block`      | sì           | nome del blocco               |             | Cosa viene piazzato                                                                               |
| `weight`     | no           | intero                        | `1`         | Con quale frequenza viene scelto questo rispetto agli altri                                       |
| `properties` | no           | oggetto da proprietà a valore | nessuno     | Proprietà dello stato del blocco per nome, per uno stato diverso da quello predefinito del blocco |

`block` è comunque obbligatorio al livello principale del file anche quando si usa `blocks`; la prima voce è un buon valore da metterci.

### Bersagli della sostituzione

*voci di worldgen*

`replace` è un elenco, e ogni voce ha una di due forme.

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| Forma   | Esempio                                                           | Cosa corrisponde          |
| ------- | ----------------------------------------------------------------- | ------------------------- |
| Nome    | `"minecraft:stone"`                                               | Ogni stato di quel blocco |
| Oggetto | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | Solo quello stato         |

Un nome di 1.12.2 con i metadati in coda, `minecraft:stone:3`, corrisponde a ogni stato del blocco e lo segnala nel log, dato che i blocchi che portavano metadati ora sono blocchi separati: scrivi `minecraft:diorite`. Usa `"minecraft:air"` per generare nello spazio aperto.

### Blocchi adiacenti

*voci di worldgen*

`adjacent` accetta le stesse forme di `replace` e aggiunge una seconda condizione: il punto viene usato solo se almeno uno dei 26 blocchi che lo toccano, facce, spigoli e angoli, corrisponde all'elenco. Se omesso, non si controlla nulla.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Questo piazza lo zolfo nell'arenaria solo dove è già aperta su una grotta o sulla superficie, e lascia in pace l'arenaria sepolta. I vicini nei chunk che non esistono ancora vengono trattati come non corrispondenti anziché essere letti, quindi il controllo non fa mai generare un chunk.

Ogni forma lo rispetta, dato che fa parte della decisione se un singolo blocco può essere preso. Un `geode` indica separatamente crosta e riempimento, e quei due vengono piazzati senza il controllo.

Una voce che indica solo blocchi non registrati viene saltata con un errore invece di generarsi ovunque.

### Voci dei follower

*voci di worldgen*

Una voce nell'elenco `then` di una voce di worldgen è un nome con un peso, oppure un oggetto quando quel follower ha bisogno di una direzione propria.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Chiave   | Obbligatorio | Valore              | Predefinito                | Cosa fa                                                                                                          |
| -------- | ------------ | ------------------- | -------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `name`   | sì           | nome della voce     |                            | La voce di worldgen che cresce da questa. Un nome semplice viene letto nel namespace di questo pack              |
| `weight` | no           | intero              | `1`                        | Con quale frequenza questo follower viene scelto rispetto agli altri dell'elenco                                 |
| `spread` | no           | intero, blocchi     | il `thenSpread` della voce | Quanto può inclinarsi di lato la direzione di questo follower, solo per questa voce                              |
| `depth`  | no           | intero o intervallo | il `thenDepth` della voce  | Quanto la direzione di questo follower si inclina verso il basso, negativo, o verso l'alto, solo per questa voce |

`name=weight` è la forma breve di un oggetto con solo quei due, e `empty=weight` non mette in coda nulla. Poiché `spread` e `depth` sono per voce, un elenco può mandare una punta di diamante dritta in basso e un ramo di lato dallo stesso filone.

## Forme

*generazione del mondo*

Un blocco `shape` con un `type`. Le chiavi non elencate per un tipo vengono ignorate da esso.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono. Una chiave contrassegnata per un tipo viene letta solo da quel tipo.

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
    "fill": "minecraft:glowstone",
    "middle": "minecraft:calcite",
    "budding": "minecraft:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "minecraft:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.2,
    "surface": ["minecraft:grass_block"],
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
    "lootTable": "minecraft:chests/simple_dungeon",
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

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass_block"] }
}
```

| Tipo         | Cosa crea                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `cluster`    | Il grumo predefinito, un filone di minerale. Usa `size`                                                                                                                                                                                                                                                                                                                                          |
| `largevein`  | Un lungo filone errante con ramificazioni. Usa `size`                                                                                                                                                                                                                                                                                                                                            |
| `plate`      | Un disco piatto                                                                                                                                                                                                                                                                                                                                                                                  |
| `geode`      | Una sacca cava con una crosta                                                                                                                                                                                                                                                                                                                                                                    |
| `decoration` | Dispersione in superficie, come fiori o funghi. Usa `size`                                                                                                                                                                                                                                                                                                                                       |
| `tree`       | Un albero intero                                                                                                                                                                                                                                                                                                                                                                                 |
| `vines`      | Rampicanti su ciò che è già presente. Usa `size`                                                                                                                                                                                                                                                                                                                                                 |
| `basin`      | Una conca che si approfondisce verso il centro                                                                                                                                                                                                                                                                                                                                                   |
| `spire`      | Una colonna che si restringe                                                                                                                                                                                                                                                                                                                                                                     |
| `nodule`     | Una palla irregolare                                                                                                                                                                                                                                                                                                                                                                             |
| `vent`       | Una colonna stretta che si ferma quando urta qualcosa                                                                                                                                                                                                                                                                                                                                            |
| `imprint`    | Uno dei tuoi modelli `.nbt`. Uno che sta dentro un chunk viene spostato in modo da finire intero nel chunk in costruzione invece di sconfinare in un vicino non ancora creato, in qualunque verso sia ruotato; uno più grande di un chunk viene piazzato solo dove il terreno attorno esiste già                                                                                                 |
| `belt`       | Un cluster che si estende su più chunk, per le regioni di pietra                                                                                                                                                                                                                                                                                                                                 |
| `field`      | Filoni calcolati per ogni blocco in una volta, che condividono la loro forma con i gruppi di durezza                                                                                                                                                                                                                                                                                             |
| `vein`       | Un giacimento calcolato come campo di rumore con seed attorno a un'origine, come fa Immersive Geology: ogni chunk scrive la propria fetta di ogni filone la cui portata di 24 blocchi lo tocca, quindi nulla va a cascata, e `/rdplserver vein` può dire dove sarà un filone prima che la terra sia creata. Usa `size`, `attempts`, `rarity` e la fascia di altezza; `pattern` sceglie l'aspetto |
| `spring`     | Un fluido che sgorga da una parete di grotta: piazzato dove c'è roccia sopra, sotto e su tre lati con un lato aperto, e messo in flusso                                                                                                                                                                                                                                                          |

### Dimensione e forma

*forme*

| Chiave          | Usata da                                       | Valore                       | Predefinito                      | Cosa fa                                                                                                                                                                                         |
| --------------- | ---------------------------------------------- | ---------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | tutte                                          | una delle forme sopra        | `cluster`                        | Quale forma                                                                                                                                                                                     |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | intero o intervallo          | `6`, `32` per belt               | Quanto è largo                                                                                                                                                                                  |
| `height`        | plate, geode, basin, spire, vent, tree         | intero o intervallo          | `1`, `8` per geode, `5` per tree | Quanto è alto o spesso                                                                                                                                                                          |
| `width`         | geode                                          | intero o intervallo          | `12`                             | L'ampiezza complessiva della sacca                                                                                                                                                              |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                         | La sua impronta                                                                                                                                                                                 |
| `slim`          | plate, largevein, nodule                       | booleano                     | `false`                          | `true`: Plate: uno strato più sottile. Largevein: rami di un solo blocco. Nodule: guscio cavo. `false`: la forma normale di ciascuno                                                            |
| `hanging`       | spire, vent                                    | booleano                     | `false`                          | `true`: cresce verso il basso dal soffitto invece che verso l'alto dal pavimento. `false`: cresce verso l'alto dal pavimento                                                                    |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                       | Come la larghezza cala verso la punta. `straight` si restringe in modo uniforme, `bell` mantiene la larghezza in basso e poi scende di colpo, `needle` si assottiglia subito in una lunga punta |
| `outline`       | geode                                          | nome del blocco              | nessuno                          | Il blocco della crosta                                                                                                                                                                          |
| `fill`          | geode                                          | nome del blocco              | nessuno                          | Cosa riempie il centro. Se omesso, il centro è cavo                                                                                                                                             |
| `middle`        | geode                                          | nome del blocco              | nessuno                          | Un guscio tra il corpo e `outline`, la calcite della geode di ametista del gioco                                                                                                                |
| `budding`       | geode                                          | nome del blocco              | nessuno                          | Messo al posto dei blocchi del corpo che affacciano sul centro cavo, come fa l'ametista gemmante. Richiede `fill`                                                                               |
| `buddingChance` | geode                                          | da 0.0 a 1.0                 | `0.083`                          | Quanti di quei blocchi del corpo diventano in crescita                                                                                                                                          |
| `crystal`       | geode                                          | nome del blocco              | nessuno                          | Fatto crescere nella cavità accanto a un blocco `budding`, come un aggregato di ametista                                                                                                        |
| `crystalChance` | geode                                          | da 0.0 a 1.0                 | `0.35`                           | In quanti di quei punti ne cresce uno                                                                                                                                                           |
| `crack`         | geode                                          | da 0.0 a 1.0                 | `0`                              | La probabilità che una geode sia aperta da una crepa: un tubo dal centro verso l'esterno attraverso ogni strato su un lato, riempito con `fill`. Le geodi di ametista del gioco usano `0.95`    |

### Posizionamento

*forme*

| Chiave             | Usata da                | Valore                    | Predefinito              | Cosa fa                                                                                                                                                                                                                               |
| ------------------ | ----------------------- | ------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | elenco di nomi di blocchi | nessuno                  | Su cosa si appoggia. Spire: il blocco su cui deve poggiare la base, o a cui è appesa quando `hanging` è `true`. Una voce indica un blocco o uno stato, nelle forme di un [bersaglio della sostituzione](#bersagli-della-sostituzione) |
| `whole`            | spire, vent             | booleano                  | `false`                  | `true`: viene piazzato solo dove entrano tutti i suoi blocchi. `false`: piazza i blocchi che entrano e salta gli altri                                                                                                                |
| `seeSky`           | decoration              | booleano                  | `true`                   | `true`: piazza solo dove il cielo è visibile. `false`: il cielo non deve essere visibile                                                                                                                                              |
| `checkStay`        | decoration              | booleano                  | `true`                   | `true`: piazza solo dove il blocco sopravvivrebbe. `false`: non viene fatto alcun controllo di sopravvivenza                                                                                                                          |
| `stackHeight`      | decoration              | intero o intervallo       | `1`                      | Quanti impilarne uno sopra l'altro                                                                                                                                                                                                    |
| `scatterX`         | decoration, tree        | intero                    | `8`                      | Quanto vaga di lato                                                                                                                                                                                                                   |
| `scatterY`         | decoration, tree        | intero                    | `4`                      | Quanto vaga in verticale                                                                                                                                                                                                              |
| `scatterZ`         | decoration, tree        | intero                    | `8`                      | Quanto vaga di lato                                                                                                                                                                                                                   |
| `rarity`           | qualsiasi               | intero                    | nessuno (`400` per belt) | Un posizionamento ogni tot chunk. Su una belt distanzia le belt tra loro; su qualsiasi altra forma regola l'intera voce, così solo un chunk ogni tot sorteggia i propri `attempts`. `field` la ignora                                 |
| `rarityIsPerChunk` | qualsiasi               | booleano                  | `false`                  | `true`: `rarity` è quanti posizionamenti ottiene ogni chunk. `false`: `rarity` è un posizionamento ogni tot chunk, come sopra                                                                                                         |

### Alberi

*forme*

| Chiave   | Usata da | Valore          | Predefinito | Cosa fa                                                                |
| -------- | -------- | --------------- | ----------- | ---------------------------------------------------------------------- |
| `log`    | tree     | nome del blocco | nessuno     | Il blocco del tronco                                                   |
| `leaves` | tree     | nome del blocco | nessuno     | Il blocco delle foglie                                                 |
| `vines`  | tree     | booleano        | `false`     | `true`: fa pendere rampicanti dalle foglie. `false`: nessun rampicante |

Un `tree` senza `log` né `leaves` non genera nulla, e lo segnala nel log. Indicando una `structure`, o più di una in `structures`, quel modello viene piantato in ogni punto invece di far crescere un albero, e allora non servono né `log` né `leaves`; un albero da modello legge `turns`, `mirrors`, `integrity`, `lootTable` e `locateAs` esattamente come fa un `imprint`.

### Posizionare i modelli

*forme*

| Chiave             | Usata da      | Valore                                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                           |
| ------------------ | ------------- | ----------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | imprint, tree | `namespace:name`                          | nessuno     | Il modello da piazzare                                                                                                                                                                                                                                                                            |
| `integrity`        | imprint, tree | da 1 a 100                                | `100`       | Percentuale dei blocchi del modello che compaiono davvero                                                                                                                                                                                                                                         |
| `lootTable`        | imprint, tree | `namespace:path`                          | nessuno     | La loot table da cui viene riempito ogni baule dentro il modello piazzato la prima volta che viene aperto, e ogni altro contenitore che ne accetta una, tra cui una scatola di shulker o la cassa di una mod. Copre `structure` e ogni voce di `structures`; ogni baule sorteggia un proprio seed |
| `respawn`          | imprint       | oggetto                                   | nessuno     | Riporta il modello piazzato dopo che i giocatori l'hanno ripulito. [Strutture che ricompaiono](#strutture-che-ricompaiono)                                                                                                                                                                        |
| `structures`       | imprint, tree | elenco                                    | nessuno     | Più modelli tra cui scegliere, uno piazzato ogni volta. Ogni voce è `{ "structure": "namespace:name", "weight": 3 }`, oppure un nome semplice per probabilità uguali. Prevale su `structure`                                                                                                      |
| `turns`            | imprint, tree | elenco                                    | qualsiasi   | In quale verso può essere piazzato: `none`, `quarter`, `half`, `threequarter`. Le voci possono avere un `weight`. Se omesso, tutti e quattro sono ugualmente probabili                                                                                                                            |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | nessuno     | La rotazione indicata da una voce oggetto di `turns`, come in `{ "turn": "half", "weight": 2 }`                                                                                                                                                                                                   |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | nessuno     | Lo specchiamento indicato da una voce oggetto di `mirrors`, come in `{ "mirror": "leftright", "weight": 2 }`                                                                                                                                                                                      |
| `mirrors`          | imprint, tree | elenco                                    | nessuno     | Specchia anche: `none`, `leftright`, `frontback`, con `weight` facoltativo. Una voce che indica un proprio peso si scrive `{ "mirror": "leftright", "weight": 2 }`, e una voce di `turns` allo stesso modo con `turn`                                                                             |
| `at`               | imprint       | due interi, x e z                         | nessuno     | Piazza esattamente una volta a quelle coordinate di blocco in superficie, quando quel chunk si genera, invece che a caso. Vedi [Strutture in punti precisi](#strutture-in-punti-precisi)                                                                                                          |
| `locateAs`         | imprint, tree | stringa                                   | nessuno     | Registra con quel nome ogni struttura piazzata da questa voce, così `/rdplserver locate <name>` trova la più vicina. Vedi [Trovare le strutture piazzate](#trovare-le-strutture-piazzate)                                                                                                         |

Per una forma che nessun tipo integrato copre, la via è `imprint`: costruiscila come modello `.nbt` e piazza quello, con `structures` per variarlo, `turns` e `mirrors` per girarlo e `integrity` per dissolverlo in qualcosa di più grezzo del file che hai disegnato.

### Strutture in punti precisi

*forme*

Le strutture di vanilla si fissano a punti precisi con `structureAt` nelle impostazioni di `terrain`, come voci `structure=x,z`, una per riga: `"structureAt": ["villages=1000,-500"]`. **x e z sono coordinate di blocco, non di chunk**, e la struttura si genera nel chunk che contiene quel blocco. Con `terrainAdaptation` che dispone i villaggi come strade di città, il pozzo di un villaggio fissato sorge su quel blocco stesso, o il più vicino possibile consentito dal suo quartiere quando il blocco si trova a pochi blocchi dal bordo del quartiere; le altre strutture, e i villaggi disposti senza di esso, partono dove il gioco le farebbe partire in quel chunk. Una voce per ogni istanza desiderata. Distanza, separazione, distanza minima dallo spawn e controlli sul terreno piano si fanno tutti da parte, quindi il punto è responsabilità del pack, e due punti fissati a meno di un chunk di distanza mettono due strutture nello stesso chunk. Una volta fondata, la struttura si appoggia al terreno del suo chunk secondo le solite regole.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| Impostazione  | Tipo                      | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                   |
| ------------- | ------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | elenco di `structure=x,z` | nessuno     | Fissa una struttura di vanilla a un punto preciso, una voce per ogni istanza desiderata. x e z sono coordinate di blocco, e la struttura si genera nel chunk che contiene quel blocco; distanza, separazione, distanza minima dallo spawn e controlli sul terreno piano si fanno da parte |

Una voce `imprint` si fissa allo stesso modo con `"at": [x, z]` nella sua forma, piazzando esattamente una volta a quelle coordinate in superficie quando quel chunk si genera, invece che a caso. Si combina con `locateAs`, quindi anche una struttura fissata può essere trovata.

### Trovare le strutture piazzate

*forme*

Una voce `imprint` con `"locateAs": "Crypt"` registra con quel nome ogni struttura che piazza, e `/rdplserver locate Crypt` indica poi la più vicina, con il nome proposto nel completamento con Tab; `/rdplserver goto Crypt` ti ci porta. Si possono trovare solo le strutture già generate, dato che le strutture dei pack vengono piazzate a caso mentre i chunk vengono creati e non su una griglia che il gioco possa prevedere. I nomi risiedono nel salvataggio del mondo, quindi sopravvivono ai riavvii e funzionano sui server. Un nome registrato in questo modo può anche avere un proprio permesso con `gotoPlaceLevels`, così un pack decide separatamente da quelle di vanilla chi può essere portato alle proprie strutture.

### Chiavi di campi e filoni

*forme*

| Chiave      | Usata da    | Valore                       | Predefinito             | Cosa fa                                                                                                                                                                                                                                                           |
| ----------- | ----------- | ---------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | oggetto                      | `{ "type": "speckle" }` | Come viene calcolato il campo. Le stesse chiavi del `field` di un gruppo di durezza, descritte in [Il campo](03-blocks-and-items-2.md#il-campo): `speckle` con `chances` e `spread`, oppure `seeded` con `cell`, `seeds`, `reach`, `arms` e `armReach`            |
| `threshold` | field, vein | da 0.0 a 1.0                 | `0.5` (`0.4` per vein)  | Quanto deve essere forte il campo in un blocco prima che venga piazzato. Più basso riempie di più                                                                                                                                                                 |
| `fade`      | field       | intero                       | `0`                     | Sfuma la cima della fascia invece di terminarla di netto: sugli ultimi blocchi dell'intervallo di altezza indicati, la probabilità di piazzamento di ogni blocco cala gradualmente, lo stesso aspetto che il motore dà a `deepStone` dove incontra il mondo sopra |
| `pattern`   | vein        | `default`, `banded` o `tube` | `default`               | L'aspetto del giacimento: una massa deformata, strati impilati ogni pochi blocchi, o tubi cavi che serpeggiano nella roccia                                                                                                                                       |
| `density`   | vein        | da 0.0 a 1.0                 | `1.0`                   | La quota di blocchi idonei che vengono effettivamente piazzati, una moneta per ogni blocco                                                                                                                                                                        |
| `rich`      | vein        | nome del blocco              | nessuno                 | Piazzato da `richAt` in su nell'intervallo del campo sopra `threshold`, il cuore del giacimento, al posto dei blocchi della voce                                                                                                                                  |
| `poor`      | vein        | nome del blocco              | nessuno                 | Piazzato nei due quinti inferiori di quell'intervallo, la frangia, al posto dei blocchi della voce; la parte centrale è fatta dei blocchi della voce. Se uno dei due livelli è omesso, lì si piazzano i blocchi della voce                                        |
| `richAt`    | vein        | da 0.0 a 1.0                 | `0.88`                  | Dove inizia il livello ricco in quell'intervallo: `0.88` limita il blocco ricco all'ottavo più forte del giacimento, un numero più basso rende più spesso il nucleo ricco, `1.0` non lascia alcun blocco ricco                                                    |
| `poorAt`    | vein        | da 0.0 a 1.0                 | `0.4`                   | Dove iniziano i blocchi propri della voce: sotto questo valore si piazza il blocco `poor`, quindi `0.4` dà una frangia dei due quinti inferiori e `0.0` non lascia alcuna frangia povera. Limitato a `richAt`                                                     |

Un filone `field` è l'unica forma che descrivi anziché scegliere. Usa lo stesso reticolo dei gruppi di durezza, quindi `seeded` con alcuni bracci dà nodi con filamenti che si allungano verso i vicini, che è un filone e non una massa, e `threshold` decide quanta parte è abbastanza solida da essere piazzata:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

Le chiavi vanno in un oggetto `field` a sé, non accanto a `type`, dato che `type` sulla forma dice già `field`.

### Fasce

*forme*

Una `belt` è una sfera molto più grande di un chunk, usata per le regioni di pietra e non per i filoni di minerale. Il suo `radius` è la dimensione della sfera (predefinito 32), e ogni chunk calcola da sé dove partono le sfere vicine, dal seed del mondo e dal nome della voce, quindi una belt viene fuori intera comunque vengano generati i chunk e non si scrive mai nulla in un chunk vicino.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Una belt ignora `attempts` e `spread`, dato che viene piazzata per chunk e non per tentativo. `minHeight` e `maxHeight` sono la fascia in cui stanno i centri, e la sfera si estende per `radius` oltre quella fascia. `replace` decide cosa divora, `biomes` e i limiti di temperatura e piovosità vengono controllati al centro, quindi una belt compare per intero o per niente, invece di essere tagliata al bordo di un bioma.

Il costo cresce con il cubo di `radius`, e un `rarity` basso lo moltiplica, quindi parti dai valori predefiniti e aumenta il raggio lentamente.

### Campi

*forme*

Un `field` non piazza nulla in un punto ma tutto in una volta. Invece di scegliere un punto e costruirvi attorno una forma, pone una domanda a ogni blocco del chunk, tra `minHeight` e `maxHeight`, e piazza dove la risposta è almeno `threshold`. La domanda è la stessa che pongono i gruppi di durezza, quindi i due descrivono gli stessi filoni, e un pack può creare un gruppo e una voce che concordano.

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

| Chiave      | Obbligatorio | Valore       | Predefinito | Cosa fa                                                                                       |
| ----------- | ------------ | ------------ | ----------- | --------------------------------------------------------------------------------------------- |
| `threshold` | no           | da 0.0 a 1.0 | `0.5`       | Quanto deve essere forte il campo prima che un blocco venga piazzato                          |
| `field`     | sì           | oggetto      | nessuno     | Lo stesso oggetto accettato da un gruppo di durezza, con gli stessi tipi `speckle` e `seeded` |

Un `threshold` basso prende gran parte del campo e dà ampie vene, uno alto prende solo il centro di ogni ammasso e dà piccole sacche sparse. Con `speckle` ottieni molte piccole macchie, con `seeded` ottieni chiazze più tondeggianti o, una volta che ha dei bracci, nodi con filamenti che si allungano tra l'uno e l'altro.

Come una belt, un field ignora `attempts` e `spread`, dato che viene interrogato per chunk e non per tentativo, e non scrive mai in un chunk vicino. Viene calcolato dal seed del mondo e dal nome della voce, quindi lo stesso seed dà sempre gli stessi filoni, e due voci con nomi diversi non si allineano mai. `replace`, `adjacent`, `biomes` e i limiti climatici si applicano come al solito.

## Propagazioni

*generazione del mondo*

Un blocco `spread` con un `type`.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono. Una chiave contrassegnata per un tipo viene letta solo da quel tipo.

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

| Tipo        | Dove mette le cose                                              |
| ----------- | --------------------------------------------------------------- |
| `even`      | Ovunque tra le altezze, in modo uniforme. Il valore predefinito |
| `centered`  | Ponderato verso un'altezza, diradandosi con la distanza         |
| `sprawl`    | Filoni frattali che coprono un intervallo di altezze            |
| `terrain`   | Seguendo la superficie                                          |
| `cavern`    | Sui pavimenti delle grotte, o sui soffitti                      |
| `submerged` | Sott'acqua o sotto un altro fluido                              |

| Chiave              | Usata da | Valore                       | Predefinito                               | Cosa fa                                                                                                                                                                                                                                                                                      |
| ------------------- | -------- | ---------------------------- | ----------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | tutte    | una delle propagazioni sopra | `even`                                    | Quale propagazione                                                                                                                                                                                                                                                                           |
| `center`            | centered | intero                       | il punto medio dell'intervallo di altezze | L'altezza attorno a cui si raggruppa                                                                                                                                                                                                                                                         |
| `range`             | centered | intero                       | metà dell'intervallo di altezze           | Quanto lontano da quell'altezza arriva                                                                                                                                                                                                                                                       |
| `smoothness`        | centered | da 1 a 8                     | `2`                                       | Quanti sorteggi di `range` vengono sommati. La fascia arriva a circa `range` per metà di questo numero da `center`, quindi ogni sorteggio la allarga, e più filoni si raccolgono vicino a `center` al suo interno. Al valore predefinito `2` la fascia arriva a `range` da entrambe le parti |
| `veinHeight`        | sprawl   | intero                       | l'intervallo di altezze                   | Quanto è alto un filone                                                                                                                                                                                                                                                                      |
| `veinDiameter`      | sprawl   | intero                       | `12`                                      | Quanto è largo un filone                                                                                                                                                                                                                                                                     |
| `verticalDensity`   | sprawl   | da 1 a 100                   | `16`                                      | Quanto è solido in verticale                                                                                                                                                                                                                                                                 |
| `horizontalDensity` | sprawl   | da 1 a 100                   | `32`                                      | Quanto è solido in orizzontale                                                                                                                                                                                                                                                               |
| `offsetMin`         | terrain  | intero                       | `0`                                       | Scostamento minimo dalla superficie                                                                                                                                                                                                                                                          |
| `offsetMax`         | terrain  | intero                       | `offsetMin`                               | Scostamento massimo dalla superficie                                                                                                                                                                                                                                                         |
| `ceiling`           | cavern   | booleano                     | `false`                                   | `true`: si attacca al soffitto della grotta invece che al pavimento. `false`: si attacca al pavimento                                                                                                                                                                                        |

## Mappe delle strutture

*generazione del mondo*

Una mappa delle strutture compone dei modelli in un unico edificio con nome su una griglia, ben oltre il limite di 48 blocchi di un singolo file `.nbt`. Ogni strato è disegnato come righe di singoli caratteri, un carattere per cella, e si impila di un'altezza di cella sopra lo strato precedente. Al massimo 8 strati di 8 per 8 celle, che con la cella predefinita di 32 sono 256 blocchi per lato.

`<namespace>/structuremaps/*.json`

```json
{
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "dimensions": ["minecraft:overworld"],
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

```json
{
  "cell": 32,
  "at": [1000, -500],
  "layers": [
    { "palette": { "a": "mypack:keep_base" }, "map": ["a"] }
  ]
}
```

Una mappa può anche affondare sotto il terreno e riempire gli spawner e i bauli che contengono i suoi modelli:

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

| Impostazione             | Tipo                       | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                              |
| ------------------------ | -------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`                   | numero                     | `32`        | Il passo della griglia in blocchi, fino a 48. Un modello più piccolo della cella sta nell'angolo della cella, così i pezzi a grandezza piena si affiancano senza interruzioni                                                                                                                                                                                                                                        |
| `ground`                 | numero                     | `0`         | Quale strato poggia sulla superficie del terreno. Gli strati prima di esso scavano verso il basso, ed è così che un edificio ottiene gli scantinati                                                                                                                                                                                                                                                                  |
| `at`                     | due numeri                 | nessuno     | Fissa una copia a coordinate di blocco precise, come `structureAt` fissa un villaggio                                                                                                                                                                                                                                                                                                                                |
| `spacing`                | numero                     | `0`         | Sparge le copie su una griglia con questa distanza in chunk, con una variazione derivata dal seed del mondo. `0` non ne sparge nessuna, quindi una mappa con solo `at` si costruisce esattamente una volta                                                                                                                                                                                                           |
| `chance`                 | numero                     | `100`       | La percentuale di punti della griglia in cui si costruisce una copia                                                                                                                                                                                                                                                                                                                                                 |
| `depth`                  | numero o due numeri        | nessuno     | Affonda l'edificio sotto il terreno: il pavimento dello strato `ground` si trova a tanti blocchi sotto la superficie campionata invece che su di essa. Due numeri indicano un minimo e un massimo, e ogni copia estrae il proprio dal seme del mondo. Vale per le copie che la mappa distribuisce o fissa con `at`; una mappa che un villaggio o una città piazza continua a posare lo strato `ground` in superficie |
| `spawners`               | elenco di id di entità     | nessuno     | Il mob per ogni spawner dei modelli della mappa salvato senza mob o con un semplice maiale. Una voce può avere un peso, come `id=2`; uno spawner salvato con un mob diverso da un maiale lo mantiene. Un id che nulla registra (la variante di entità di un pack quando `vanillaClients` è su `true`) viene escluso dall'estrazione                                                                                  |
| `loot`                   | id di loot table           | nessuno     | La loot table per ogni baule e baule trappola dei modelli della mappa salvato senza loot table e senza oggetti; un baule salvato con una loot table o con degli oggetti resta com'è                                                                                                                                                                                                                                  |
| `respawn`                | oggetto                    | nessuno     | Riporta l'edificio dopo che i giocatori l'hanno ripulito. [Strutture che ricompaiono](#strutture-che-ricompaiono)                                                                                                                                                                                                                                                                                                    |
| `dimensions`             | elenco di id di dimensione | tutte       | Dove la mappa può essere costruita, comprese le dimensioni del pack stesso                                                                                                                                                                                                                                                                                                                                           |
| `dimensionsAreBlacklist` | vero/falso                 | `false`     | `true`: `dimensions` nomina le dimensioni da saltare. `false`: nomina le uniche in cui costruire                                                                                                                                                                                                                                                                                                                     |
| `biomes`                 | elenco di ID di biomi      | tutti       | Biomi in cui la mappa può costruire, controllati al centro della sua impronta. Un nome senza namespace corrisponde al bioma di quel nome in qualsiasi namespace, e `#` indica un tag di bioma                                                                                                                                                                                                                        |
| `biomeTypes`             | elenco di testo            | tutti       | Tipi di bioma (`FOREST`, `SANDY`, `OCEAN`) in cui la mappa può costruire, aggiunti a `biomes`                                                                                                                                                                                                                                                                                                                        |
| `biomesAreBlacklist`     | vero/falso                 | `false`     | `true`: `biomes` e `biomeTypes` sono quelli da evitare. `false`: sono quelli da usare                                                                                                                                                                                                                                                                                                                                |
| `minDistanceFromSpawn`   | numero                     | `0`         | Nessuna copia viene costruita più vicina di questo numero di blocchi allo spawn del mondo                                                                                                                                                                                                                                                                                                                            |
| `noOceans`               | vero/falso                 | `false`     | `true`: nessuna copia viene costruita dove il centro dell'impronta è un bioma oceanico                                                                                                                                                                                                                                                                                                                               |
| `layers`                 | elenco                     | nessuno     | Gli strati, dal basso verso l'alto, ciascuno con una `palette` e una `map`                                                                                                                                                                                                                                                                                                                                           |

Una palette indica i modelli tramite chiave di registro da `<namespace>/structures/` di un pack.

| Valore                                      | Cosa fa                                                                                                                                                                                                |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"a": "mypack:keep"`                        | Ogni cella `a` di quello strato piazza questo modello                                                                                                                                                  |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Ogni cella `a` sorteggia dall'elenco in base al peso, a partire dal seed del mondo e dal punto della cella, quindi due copie dell'edificio differiscono ma lo stesso mondo costruisce sempre lo stesso |
| `.`                                         | Una cella vuota, nulla viene piazzato                                                                                                                                                                  |

Ogni copia sorteggia uno dei quattro orientamenti dal seed del mondo e l'intero edificio ruota insieme, modelli compresi, così i muri che si incontrano tra le celle continuano a incontrarsi; una mappa ruota ma non viene mai specchiata. Lo strato di terra poggia sulla superficie del terreno campionata sotto il centro dell'edificio, e l'intera mappa condivide quell'unica altezza. Una mappa sparsa è una struttura a sé per il gioco, piazzata tramite un insieme di strutture scritto per te, quindi ogni chunk costruisce solo la propria fetta della griglia e un edificio che si estende su molti chunk arriva senza generazione a cascata, in qualunque ordine si carichino i chunk. Anche un [lotto di villaggio](#lotti-dei-villaggi) di tipo `template` può indicare una mappa come propria `structure`, il che rende l'insieme un edificio della città.

Una mappa scava nel terreno: ogni blocco che un modello contiene, aria compresa, sostituisce ciò che c'era, mentre una cella vuota o lo spazio attorno a un modello più piccolo resta solido, quindi nel modello va messa l'aria di ogni stanza e a un pozzo vanno date le sue celle fino alla superficie.

## Strutture che ricompaiono

*generazione del mondo*

Una struttura può ricomparire dopo che i giocatori l'hanno ripulita: i suoi bauli si riempiono di nuovo, i suoi spawner si ripristinano, i suoi mob tornano e i muri abbattuti possono essere ricostruiti. Aggiungi un oggetto `respawn` a una mappa delle strutture, a una regione di grotte, a un lotto di villaggio o alla `shape` di una voce `imprint` di worldgen.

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

| Impostazione     | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                        |
| ---------------- | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `after`          | numero       | nessuno     | Secondi da un ripristino al successivo, contati dalla costruzione della struttura. Almeno `10`; `0` disattiva il ripristino. Obbligatorio                                                                                      |
| `playerDistance` | numero       | `64`        | Nessun ripristino finché un giocatore si trova entro questo numero di blocchi dalla struttura, fino a `256`; riprova 15 secondi dopo                                                                                           |
| `loot`           | testo        | `emptied`   | Quali bauli si riempiono di nuovo dalla loot table con cui sono stati costruiti, come elencato sotto                                                                                                                           |
| `spawners`       | booleano     | `true`      | `true`: rimette ogni spawner com'era stato costruito, mob e tempi compresi. `false`: gli spawner non vengono rimessi                                                                                                           |
| `mobs`           | booleano     | `true`      | `true`: rimette i mob che contiene il modello. Solo imprint e regioni di grotte. `false`: i mob non vengono rimessi                                                                                                            |
| `mobCap`         | numero       | `0`         | Il massimo di tipi di mob del modello vivi nella struttura dopo un ripristino, fino a `64`. `0` vuol dire quanti ne contiene il modello                                                                                        |
| `rebuild`        | testo        | `none`      | Quali blocchi vengono rimessi, come elencato sotto                                                                                                                                                                             |
| `keepPortals`    | true o false | `false`     | `true`: una ricostruzione lascia intatto ogni blocco portale e ogni blocco passaggio che sta nella struttura, così un varco messo lì sopravvive. Vale per mappe di strutture, villaggi, impronte, regioni di caverna e dungeon |
| `skipClaimed`    | true o false | `false`     | `true`: nessun ripristino avviene mentre un chunk coperto dalla struttura è reclamato da un giocatore o da una squadra; riprova 15 secondi dopo                                                                                |

| Valore              | Cosa fa                                                                                                                          |
| ------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | I bauli restano come sono                                                                                                        |
| `loot: "emptied"`   | Si riempie solo un baule rimasto vuoto; uno che ha ancora oggetti li tiene                                                       |
| `loot: "all"`       | Ogni baule viene svuotato e riempito di nuovo                                                                                    |
| `rebuild: "none"`   | Nessun blocco viene rimesso                                                                                                      |
| `rebuild: "broken"` | Un blocco del modello viene rimesso solo dove ora c'è aria o qualcosa di sostituibile, così le costruzioni dei giocatori restano |
| `rebuild: "full"`   | Ogni blocco del modello viene piazzato di nuovo, sopra quello che c'è                                                            |

Solo i bauli che avevano una loot table quando la struttura è stata costruita si riempiono di nuovo. Un ripristino attende che ogni chunk coperto dalla struttura sia caricato, e non carica né genera mai un chunk; una struttura in un terreno non caricato si ripristina quando un giocatore torna in zona. Le strutture costruite prima che il pack aggiungesse `respawn` non sono tracciate. Tutto gira sul server, quindi i giocatori non devono installare nulla.

## Dungeon procedurali

*generazione del mondo*

Un dungeon è un edificio sotterraneo su più livelli, fatto di stanze, corridoi e pozzi. Il mod lo pianifica a partire dal seed del mondo invece di copiarlo da modelli, quindi lo stesso seed produce lo stesso dungeon. Ogni chunk scrive solo la propria parte del dungeon, e un chunk non carica né genera un vicino per completare la sua parte. RDPL non include nessun tema per i dungeon, quindi un pack deve fornirne almeno uno, altrimenti i suoi dungeon non piazzano nulla. Aspetto, mob e loot di un dungeon arrivano tutti dal suo tema.

`<namespace>/dungeons/*.json` per i dungeon, `<namespace>/dungeonthemes/*.json` per i temi

### File del dungeon

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": ["minecraft:overworld"],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["ocean", "river"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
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
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" }
}
```

| Chiave                   | Tipo                            | Predefinito                      | Cosa fa                                                                                                                                                                                                                                                         |
| ------------------------ | ------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                      | `false`                          | `true`: il dungeon viene costruito anche nei chunk salvati prima che esistesse, quando l'impostazione `retrogen` è attiva. Ogni chunk lo registra con un token proprio, e un chunk che una mappa di strutture reclama viene saltato. Vedi [Retrogen](#retrogen) |
| `name`                   | testo                           | il nome del file                 | Nome nei log                                                                                                                                                                                                                                                    |
| `themes`                 | elenco di `id` o `id=peso`      | nessuno, obbligatorio            | Il pool dei temi. Ogni sito ne sorteggia uno. Un tema che il bioma, la dimensione o l'altezza del sito rifiuta viene escluso. Se non ne resta nessuno, il sito non ottiene alcun dungeon                                                                        |
| `dimensions`             | elenco di id di dimensioni      | l'Overworld                      | Dimensioni in cui il dungeon può generarsi                                                                                                                                                                                                                      |
| `dimensionsAreBlacklist` | true/false                      | `false`                          | `true`: trasforma `dimensions` nell'elenco delle dimensioni da evitare. `false`: `dimensions` è l'elenco delle dimensioni consentite                                                                                                                            |
| `chance`                 | da 1 a 100                      | `75`                             | Percentuale di siti che ospitano un dungeon, sorteggiata una volta per sito dal seed del mondo                                                                                                                                                                  |
| `minDistance`            | da 0 a 100000 blocchi           | `600`                            | Distanza minima tra due siti di questo dungeon, o del suo `group`, misurata sull'asse tra x e z più grande                                                                                                                                                      |
| `group`                  | testo                           | l'id del dungeon                 | I dungeon dello stesso gruppo tengono i siti distanti in base al `minDistance` più grande del gruppo                                                                                                                                                            |
| `minDistanceFromSpawn`   | da 0 a 100000 blocchi           | `0`                              | Un sito così vicino allo spawn del mondo viene rifiutato                                                                                                                                                                                                        |
| `noOceans`               | true/false                      | `true`                           | `true`: rifiuta un sito il cui bioma centrale è un oceano. `false`: un sito con un oceano al centro è consentito                                                                                                                                                |
| `biomes`                 | elenco di id di biomi           | nessuno                          | Filtro sui biomi, come per le voci di worldgen                                                                                                                                                                                                                  |
| `biomeTypes`             | elenco di tipi di bioma         | nessuno                          | Filtro sui biomi per parola di tipo, come `ocean` o `river`. I temi aggiungono i propri filtri                                                                                                                                                                  |
| `biomesAreBlacklist`     | true/false                      | `false`                          | `true`: trasforma `biomes` e `biomeTypes` nei biomi da evitare. `false`: `biomes` e `biomeTypes` sono i biomi consentiti                                                                                                                                        |
| `at`                     | `[x, z]`, o un elenco di questi | nessuno                          | Fissa un dungeon a coordinate di blocco esatte. Salta `chance`, `minDistance` e il filtro sui biomi, come `at` fissa una mappa di strutture                                                                                                                     |
| `locateAs`               | testo                           | nessuno                          | Registra ogni sito con questo nome, così `/locate <nome>` ne trova uno. Funziona anche prima che il chunk sia generato                                                                                                                                          |
| `sizes`                  | elenco di oggetti taglia        | le quattro taglie integrate      | Il sorteggio della taglia per ogni sito. Vedi la tabella delle taglie                                                                                                                                                                                           |
| `shrink`                 | da 0 a 100 percento             | `0`                              | Il campo di ogni livello è questa percentuale più stretto di quello sopra, fino a un minimo di metà dell'impronta                                                                                                                                               |
| `surfaceBuffer`          | da 0 a 64 blocchi               | `7`                              | Copertura solida tra il soffitto del livello più alto e la superficie                                                                                                                                                                                           |
| `minY`                   | y del blocco                    | il fondo del mondo               | Il pavimento più basso che un livello può avere. I livelli che non ci stanno più non vengono costruiti                                                                                                                                                          |
| `levelHeight`            | `[min, max]`, da 4 a 64         | `[5, 8]`                         | Altezza in blocchi di un livello, dal pavimento al soffitto. L'altezza sorteggiata è per livello. Le stanze sono limitate a quella meno 2                                                                                                                       |
| `roomSize`               | `[min, max]`, da 3 a 64         | `[5, 15]`                        | Intervallo di larghezza e profondità delle stanze. Un minimo sotto la larghezza del corridoio più 2 viene alzato a quel valore, e il log lo dice                                                                                                                |
| `corridor`               | `{ "width", "height" }`         | `{ 3, 3 }`                       | Dimensione dei collegamenti tra le stanze. La larghezza va da 1 a 5. L'altezza va da 2 fino al `levelHeight` più basso meno 2                                                                                                                                   |
| `loops`                  | da 0 a 100 percento             | `25`                             | Collegamenti extra tra stanze oltre all'albero di copertura, come quota delle coppie di vicini possibili                                                                                                                                                        |
| `rolls`                  | oggetto da elemento a grado     | nessuno                          | Gradi per i 13 tiri, elencati sotto. Sorteggiato una volta per dungeon. Un tiro omesso è `none`                                                                                                                                                                 |
| `roomKinds`              | elenco di oggetti tipo stanza   | un `hall`                        | Le stanze tipizzate e i loro pesi. Vedi Tipi di stanza                                                                                                                                                                                                          |
| `entrance`               | oggetto                         | `{ "types": ["simple"] }`        | Come il dungeon raggiunge la superficie. Vedi Ingresso, boss e pozzi                                                                                                                                                                                            |
| `boss`                   | oggetto                         | nessuno                          | La stanza del boss. Vedi Ingresso, boss e pozzi                                                                                                                                                                                                                 |
| `shafts`                 | elenco di `type` o `type=peso`  | `ladder`                         | I tipi di collegamento tra livelli: `ladder`, `spiral` e `stairs`                                                                                                                                                                                               |
| `difficulty`             | nome di preset o oggetto        | `"norm"`                         | Quante stanze hanno mob, come salgono i tier e quanto spesso compaiono gli spawner. Vedi la tabella dei preset                                                                                                                                                  |
| `support`                | oggetto, `true` o `false`       | `{ "depth": 8 }`                 | Quanto in profondità una colonna viene riempita sotto un pavimento sopra aria o liquido. `false` disattiva il passaggio                                                                                                                                         |
| `decay`                  | oggetto                         | `{ "base": 15, "perDepth": 20 }` | Forza dei blocchi di decadimento: `base` è il valore iniziale e `perDepth` si aggiunge con la profondità. Ognuno va da 0 a 100                                                                                                                                  |
| `levelRules`             | elenco                          | nessuno                          | Sostituzioni per profondità. Vedi Regole di profondità                                                                                                                                                                                                          |
| `respawn`                | oggetto                         | nessuno                          | Lo stesso oggetto di Strutture che ricompaiono. Si applica a tutto il dungeon                                                                                                                                                                                   |

Gli oggetti taglia definiscono la forma di ogni taglia. Le chiavi di una taglia sono:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Chiave        | Tipo                     | Predefinito                          | Cosa fa                                                                                                                                                                                                                                                                                                            |
| ------------- | ------------------------ | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | testo                    | `size` e la sua posizione            | Nome nei log                                                                                                                                                                                                                                                                                                       |
| `weight`      | da 1 a 1000000           | `1`                                  | La quota della taglia nel sorteggio                                                                                                                                                                                                                                                                                |
| `footprint`   | da 48 a 176 blocchi      | `112`                                | Lato del campo quadrato in cui stanno i livelli                                                                                                                                                                                                                                                                    |
| `levels`      | `[min, max]`, da 1 a 64  | `[4, 7]`                             | Numero di livelli, sorteggiato in modo uniforme                                                                                                                                                                                                                                                                    |
| `rooms`       | `[min, max]`, da 1 a 400 | `[15, 30]`                           | Stanze per livello, sorteggiate in modo uniforme                                                                                                                                                                                                                                                                   |
| `maxRoomSize` | da 3 a 64                | il massimo di `roomSize` del dungeon | Larghezza o profondità massima di una stanza semplice in questa dimensione. Non può superare il massimo di `roomSize` del dungeon; sotto il suo minimo viene ignorata. Le stanze da modello e la `size` di un boss mantengono la propria dimensione, e un tipo di stanza con `minSize` più grande diventa una sala |

Un preset di difficoltà imposta i valori predefiniti per la parte mob di un dungeon. Un oggetto può indicare un `preset` come base e poi cambiare una qualsiasi delle chiavi sotto.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Preset o chiave | Spawner | Promozione | Tier massimo | Tier del nodo | Tier del boss | Blocchi per spawner | Mob all'ingresso |
| --------------- | ------- | ---------- | ------------ | ------------- | ------------- | ------------------- | ---------------- |
| `baby`          | 30      | 0          | 0            | 0             | 0             | 371                 | `false`          |
| `noob`          | 40      | 10         | 1            | 1             | 1             | 248                 | `false`          |
| `norm`          | 50      | 20         | 1            | 1             | 2             | 180                 | `false`          |
| `hard`          | 60      | 30         | 2            | 2             | 3             | 136                 | `true`           |
| `nuts`          | 70      | 50         | 2            | 2             | 4             | 50                  | `true`           |

Ogni chiave che un oggetto omette viene dal suo preset, e da `norm` se non ne nomina nessuno. I tier vanno da 0 per `common` fino a 4 per `boss`.

| Chiave             | Tipo           | Predefinito | Cosa fa                                                                                                                                                                                            |
| ------------------ | -------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | nome di preset | `norm`      | Il preset che le altre chiavi modificano                                                                                                                                                           |
| `spawners`         | da 0 a 100     | dal preset  | Percentuale di stanze che ottengono mob                                                                                                                                                            |
| `promote`          | da 0 a 100     | dal preset  | Probabilità percentuale a ogni passo che il tier dei mob di una stanza salga di uno                                                                                                                |
| `maxTier`          | da 0 a 4       | dal preset  | Tier più alto a cui la promozione porta una stanza ordinaria; nessuna stanza del livello più basso scende sotto metà, arrotondata per difetto, e i livelli sopra salgono verso quel valore a passi |
| `nodeTier`         | da 0 a 4       | dal preset  | Tier più basso delle stanze in cui confluiscono più percorsi                                                                                                                                       |
| `bossTier`         | da 0 a 4       | dal preset  | Tier più alto a cui la promozione porta quelle stanze di confluenza; la stanza del boss prende invece il suo tier dal mob del boss                                                                 |
| `blocksPerSpawner` | da 1 a 100000  | dal preset  | Densità degli spawner, in blocchi di dungeon per spawner                                                                                                                                           |
| `entranceMobs`     | true o false   | dal preset  | `true`: la stanza d'ingresso riceve mob quando il suo tipo di stanza non imposta un numero di spawner. `false`: in quel caso non ne riceve                                                         |

I 13 tiri nominano ciascuno una caratteristica. Un grado imposta la probabilità che la caratteristica compaia, come mostra la tabella seguente.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Tiro          | Cosa controlla                                                                                                                              |
| ------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Una stanza può aprire una voragine verso la superficie                                                                                      |
| `liquids`     | Pozze nelle buche e in alcune stanze                                                                                                        |
| `subrooms`    | Muri divisori che spezzano una stanza in due                                                                                                |
| `islands`     | Isole che sorgono nelle buche                                                                                                               |
| `pillars`     | Pilastri nelle stanze                                                                                                                       |
| `symmetry`    | Un gemello speculare di un pilastro o di una pozza                                                                                          |
| `variability` | Una stanza può scegliere un'altra variante di blocco dal suo tema                                                                           |
| `degeneracy`  | Quanto decadimento prendono i blocchi della stanza                                                                                          |
| `complexity`  | Quante caratteristiche prova ad avere ogni stanza                                                                                           |
| `vertical`    | Quanto variano le altezze delle stanze in un livello, e quanto spesso una stanza scende di uno o due blocchi sotto il pavimento del livello |
| `entrances`   | Pozzi extra dalle altre stanze del livello più alto fino alla superficie, usati quando `entrance.extra` non è impostato                     |
| `fences`      | Recinzioni intorno a buche e voragini                                                                                                       |
| `naturals`    | Una sala a scatola semplice diventa una stanza di caverna                                                                                   |

| Grado    | Probabilità |
| -------- | ----------- |
| `none`   | 0           |
| `few`    | 10          |
| `some`   | 30          |
| `plenty` | 50          |
| `heaps`  | 90          |
| `always` | 100         |

Un grado si può anche scrivere come oggetto di pesi, come `{ "none": 5, "few": 30 }`, che sorteggia un grado per dungeon in base al peso. Un oggetto con tutti zeri è un errore e viene ignorato.

### Tipi di stanza

I tipi di stanza stabiliscono cosa contiene ogni stanza. Un dungeon senza `roomKinds` riceve un solo tipo `hall` semplice.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Chiave                 | Tipo                                                | Predefinito                       | Cosa fa                                                                                                                                                                                               |
| ---------------------- | --------------------------------------------------- | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | testo                                               | obbligatorio                      | Il nome nei log. `hall` è la stanza semplice                                                                                                                                                          |
| `weight`               | da 1 a 1000000                                      | `1`                               | La quota del tipo nel sorteggio per ogni stanza                                                                                                                                                       |
| `minLevel`, `maxLevel` | da 0 a 64                                           | qualsiasi livello                 | I livelli su cui può comparire, contando dall'alto a partire da 0                                                                                                                                     |
| `maxPerDungeon`        | da 0 a 100000                                       | nessuno                           | Il massimo di stanze di questo tipo in un dungeon. Applicato in fase di pianificazione, così il limite vale esattamente                                                                               |
| `maxPerLevel`          | da 0 a 100000                                       | nessuno                           | Il massimo di stanze di questo tipo su un livello                                                                                                                                                     |
| `minSize`              | `[x, z]`                                            | il minimo della dimensione stanza | La superficie più piccola che il tipo richiede. Una stanza in uno slot troppo piccolo ripiega su `hall`                                                                                               |
| `height`               | `[min, max]`, da 3 a 64                             | l'altezza del livello meno 2      | Altezza interna della stanza                                                                                                                                                                          |
| `shapes`               | elenco di `type` o `type=peso`                      | `box`                             | La forma della stanza: `box`, `pillared`, `ring`, `pit`, `cross` o `cave`                                                                                                                             |
| `templates`            | elenco di `id` o `id=peso`                          | nessuno                           | Modelli di struttura per questo tipo. Ogni stanza del tipo ne sorteggia uno. Vedi Modelli nei dungeon                                                                                                 |
| `yOffset`              | da -64 a 64                                         | `0`                               | Quanto sopra il pavimento del livello si trova la riga 0 del modello                                                                                                                                  |
| `turns`                | elenco di `none`, `quarter`, `half`, `threequarter` | qualsiasi                         | Le rotazioni che un modello può prendere, come in un imprint                                                                                                                                          |
| `decor`                | elenco di nomi di decoratori                        | nessuno                           | I decoratori del tema da eseguire nella stanza. Vedi Decoratori del tema                                                                                                                              |
| `mobs`                 | testo                                               | `common`                          | Il tier dei mob o il gruppo di spawn del tema per gli spawner della stanza                                                                                                                            |
| `loot`                 | testo                                               | `basic`                           | Il set di loot del tema per i bauli della stanza                                                                                                                                                      |
| `spawners`             | da 0 a 100 percento, o `[min, max]`                 | da `difficulty`                   | Spawner per stanza. Un numero è una probabilità, una coppia è un intervallo di conteggio                                                                                                              |
| `chests`               | da 0 a 100 percento, o `[min, max]`                 | da `difficulty`                   | Bauli per stanza, nelle stesse forme di `spawners`                                                                                                                                                    |
| `rolls`                | oggetto                                             | i tiri del dungeon                | Sostituzioni del grado solo per questo tipo                                                                                                                                                           |
| `decay`                | da 0 a 100 percento, o true/false                   | `0`                               | Percentuale aggiunta alla forza del decadimento nelle stanze di questo tipo. Su un tipo con modelli, `true` lascia che il decadimento tocchi i blocchi del modello stesso, cosa che di default non fa |
| `node`                 | true/false                                          | `false`                           | `true`: segna la stanza come snodo, che riceve un tier di mob più alto e un baule in più. `false`: la stanza non è uno snodo                                                                          |

### Ingresso, boss e pozzi

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Chiave                      | Tipo                                                  | Predefinito                                   | Cosa fa                                                                                                                                                    |
| --------------------------- | ----------------------------------------------------- | --------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | elenco di `simple`, `spiral` o `toproom`, con `=peso` | `simple`                                      | Come la parte alta del dungeon raggiunge la superficie                                                                                                     |
| `entrance.topRoomTemplates` | elenco di `id` o `id=peso`                            | nessuno, un edificio procedurale o una rovina | Modelli per una stanza in alto. Usati con `toproom`                                                                                                        |
| `entrance.extra`            | grado (vedi la tabella dei tiri)                      | il tiro `entrances`                           | La probabilità di un secondo pozzo dalle altre stanze del livello più alto fino alla superficie                                                            |
| `boss.templates`            | elenco di `id` o `id=peso`                            | nessuno                                       | Modelli per la stanza del boss                                                                                                                             |
| `boss.size`                 | `[min, max]`, da 3 a 64                               | nessuno                                       | Superficie della stanza del boss                                                                                                                           |
| `boss.height`               | `[min, max]`, da 3 a 64                               | nessuno                                       | Altezza interna della stanza del boss                                                                                                                      |
| `boss.mob`                  | nome di tier o gruppo di spawn                        | `boss`                                        | I mob dello spawner della stanza del boss                                                                                                                  |
| `boss.loot`                 | nome di set di loot                                   | `boss`                                        | Il set di loot dell'unico baule della stanza del boss                                                                                                      |
| `boss.decor`                | elenco di nomi di decoratori                          | nessuno                                       | I decoratori del tema da eseguire nella stanza del boss, come fa `decor` in un tipo di stanza. Non eseguiti in una stanza del boss costruita da un modello |
| `boss.count`                | da 1 a 16                                             | `1`                                           | Spawner nella stanza del boss                                                                                                                              |
| `shafts`                    | elenco di `type` o `type=peso`                        | `ladder`                                      | Il tipo di collegamento tra due livelli: `ladder`, `spiral` o `stairs`                                                                                     |

Un dungeon senza `boss` non ha stanza del boss: ogni stanza del livello più basso è una stanza ordinaria.

### Regole di profondità

Una regola di livello cambia alcune chiavi per i livelli da una data profondità in giù. `fromDepth` va da 0.0 al livello più alto a 1.0 al livello più basso. Vince l'ultima regola con profondità uguale o superiore a quella del livello, una chiave alla volta.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Chiave       | Tipo                          | Predefinito         | Cosa fa                                                                                                 |
| ------------ | ----------------------------- | ------------------- | ------------------------------------------------------------------------------------------------------- |
| `fromDepth`  | da 0.0 a 1.0                  | obbligatorio        | La profondità in cui la regola inizia. Una regola senza di essa, o fuori intervallo, viene esclusa      |
| `theme`      | id di tema                    | il tema del dungeon | Il tema per questi livelli                                                                              |
| `rolls`      | oggetto                       | nessuno             | Sostituzioni del grado per questi livelli                                                               |
| `difficulty` | nome di preset o oggetto      | nessuno             | Una difficoltà per questi livelli                                                                       |
| `decay`      | oggetto                       | nessuno             | Un oggetto di decadimento per questi livelli                                                            |
| `lootBonus`  | numero                        | nessuno             | Aggiunto al livello di loot di ogni baule di questi livelli                                             |
| `roomKinds`  | elenco di oggetti tipo stanza | nessuno             | Tipi di stanza per questi livelli. Una regola con questa chiave non aggiunge il tipo `hall` predefinito |

### Temi

Un tema è un aspetto: i blocchi di ogni parte del dungeon, i mob, il loot e i decoratori. Il file del tema è un unico oggetto.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": ["minecraft:overworld"],
  "biomeTypes": ["forest=3", "plains", "hills"],
  "notBiomeTypes": ["sandy"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_fields"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 },
               { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
    "floors": [ { "block": "minecraft:stone_bricks" } ],
    "ceilings": [ { "block": "minecraft:stone_bricks" } ],
    "pillars": [ { "block": "minecraft:stone_brick_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" },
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
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "kinds": ["library"] }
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
    "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:cobweb"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Chiave                                               | Tipo                                        | Predefinito          | Cosa fa                                                                                                                                                                                                                                                                                                                            |
| ---------------------------------------------------- | ------------------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                                               | testo                                       | il nome del file     | Nome nei log                                                                                                                                                                                                                                                                                                                       |
| `weight`                                             | numero                                      | `1`                  | La quota del tema nel sorteggio dei temi di un dungeon                                                                                                                                                                                                                                                                             |
| `dimensions`, `dimensionsAreBlacklist`               | elenco di id, true/false                    | tutte le dimensioni  | Filtro sulle dimensioni, come per un dungeon                                                                                                                                                                                                                                                                                       |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | elenchi, le voci possono essere `name=peso` | tutti i biomi        | Filtro sui biomi per nome, per tipo, e le due esclusioni. Un peso è la quota di quel bioma, quindi un pool per bioma si può costruire da più temi                                                                                                                                                                                  |
| `minY`, `maxY`                                       | y del blocco                                | i limiti del dungeon | La fascia in cui devono stare i pavimenti più alti e più bassi del dungeon. Un sito che non ha una stanza in quella fascia perde il tema                                                                                                                                                                                           |
| `blocks`                                             | oggetto di elenchi                          | `walls` obbligatorio | Le famiglie di blocchi, come mostra la tabella seguente. Ogni voce è un oggetto blocco                                                                                                                                                                                                                                             |
| `mobs`                                               | oggetto da tier a elenco                    | nessuno              | I mob di ogni tier. Vedi Tier dei mob                                                                                                                                                                                                                                                                                              |
| `spawnGroups`                                        | elenco                                      | nessuno              | Gruppi con nome di mob, con un intervallo di profondità e i tipi di stanza in cui finiscono                                                                                                                                                                                                                                        |
| `loot`                                               | oggetto da set a elenco                     | nessuno              | Le voci dei bauli di ogni set di loot. Vedi Set di loot                                                                                                                                                                                                                                                                            |
| `lootLevels`                                         | da 1 a 12                                   | `6`                  | Il livello più alto dei bauli. Il livello del baule viene dalla profondità, scalata su questo valore, più `lootBonus`                                                                                                                                                                                                              |
| `lootBonus`                                          | numero                                      | `0`                  | Aggiunto a ogni livello di baule del tema                                                                                                                                                                                                                                                                                          |
| `swampy`                                             | true/false                                  | `false`              | `true`: il pavimento di ogni stanza normale (non quelle d'ingresso, di boss, di caverna o di fossa, né una stanza costruita da un modello) è il blocco `liquid` del tema, a livello della superficie di camminata. Gradini delle porte, pozzi e pilastri restano asciutti. `false`: i pavimenti restano asciutti                   |
| `swampPercent`                                       | da 1 a 100                                  | `100`                | Si usa con `swampy`. La parte del pavimento che è liquida. `100`: tutto il pavimento, come con il solo `swampy`. Meno: pozze rotonde separate, larghe circa cinque blocchi e profonde uno, con pavimento asciutto in mezzo, disposte secondo un seme della stanza. Gradini delle porte, pozzi e pilastri restano comunque asciutti |
| `decorators`                                         | oggetto da nome a decoratore                | nessuno              | Decoratori che i tipi di stanza, e il `boss` del dungeon, possono nominare in `decor`. Vedi Decoratori del tema                                                                                                                                                                                                                    |
| `rolls`, `difficulty`, `decay`                       | come in un dungeon                          | nessuno              | Valori predefiniti del tema. Vince il valore proprio del dungeon, poi le regole di profondità                                                                                                                                                                                                                                      |
| `append`                                             | testo o elenco di id di tema                | nessuno              | Rende il file un'aggiunta a quei temi. Vedi Aggiunte ai temi                                                                                                                                                                                                                                                                       |

Un oggetto blocco accetta `block`, che è l'id del blocco, e facoltativamente `weight`, che di default è 1 e vale almeno 1, e `properties`, una mappa da nomi di stato del blocco a valori. Ogni dungeon sceglie un blocco per famiglia, e il tiro `variability` permette a una stanza di sceglierne un altro.

Le famiglie di blocchi e i loro ripieghi:

| Famiglia   | Usata per                                                           | Se il tema la omette                            |
| ---------- | ------------------------------------------------------------------- | ----------------------------------------------- |
| `walls`    | Muri delle stanze. Obbligatoria in ogni tema                        | nessuna, il file viene ignorato                 |
| `floors`   | Pavimenti delle stanze                                              | il blocco dei muri                              |
| `ceilings` | Soffitti delle stanze                                               | il blocco dei muri                              |
| `pillars`  | Pilastri, e i pezzi di pilastro delle stanze                        | il blocco dei muri                              |
| `fencing`  | Recinzioni intorno a buche e voragini                               | il blocco dei muri                              |
| `liquid`   | Pozze                                                               | acqua                                           |
| `cave`     | Stanze di caverna                                                   | il blocco dei muri                              |
| `air`      | Spazio aperto dentro stanze e corridoi                              | aria                                            |
| `support`  | Colonne sotto un pavimento sopra aria o liquido, e sotto l'ingresso | il blocco dei pavimenti                         |
| `stairs`   | Pozzi a scala                                                       | scale in pietra di mattoni                      |
| `slabs`    | Pozzi a spirale e a scala, dove le scale richiedono una lastra      | una lastra di pietra di mattoni lisci           |
| `decay`    | I blocchi consumati, da lievi a peggiori                            | nessuno, quindi il decadimento non piazza nulla |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Tier dei mob

I tier dei mob seguono questo ordine, da 0 a 4: `common`, `hard`, `brute`, `elite` e `boss`. Un tier senza mob ricade sul tier più basso che ne ha. Se non ne resta nessuno, lo spawner non viene piazzato. Il campo `mobs` di un tipo di stanza nomina un tier o un gruppo di spawn, e `difficulty` stabilisce fino a quale tier salgono le stanze.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Una voce di mob è un id di entità, con un `=peso` facoltativo e un suffisso `{nbt}` facoltativo scritto dopo l'id. Un id che nessuno registra viene escluso dal sorteggio.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Chiave                 | Tipo                             | Predefinito  | Cosa fa                                                                                                |
| ---------------------- | -------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------ |
| `name`                 | testo                            | obbligatorio | Il nome che `mobs` di un tipo di stanza usa per scegliere questo gruppo                                |
| `mobs`                 | elenco di id di entità           | nessuno      | I mob del gruppo, come in un tier                                                                      |
| `weight`               | numero, almeno 1                 | `1`          | La quota del gruppo nel sorteggio                                                                      |
| `minDepth`, `maxDepth` | da 0.0 a 1.0                     | `0.0`, `1.0` | L'intervallo di profondità in cui il gruppo compare. I due valori si scambiano se scritti al contrario |
| `kinds`                | elenco di nomi di tipo di stanza | qualsiasi    | I tipi di stanza in cui il gruppo può comparire                                                        |
| `tier`                 | uno dei cinque nomi di tier      | nessuno      | Un tier a cui appartengono i mob del gruppo. Un tier sconosciuto viene scartato                        |

#### Set di loot

Ogni set di loot è un elenco di voci. Un baule prende le sue voci dal set che la sua stanza nomina, che per una stanza normale è `basic` e per la stanza del boss è `boss`. I set `weak`, `basic`, `treasure` e `boss` sono quelli integrati, e un pack può aggiungerne di propri.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Chiave     | Tipo             | Predefinito       | Cosa fa                                                                                   |
| ---------- | ---------------- | ----------------- | ----------------------------------------------------------------------------------------- |
| `table`    | id di loot table | obbligatorio      | La loot table, vanilla o del pack, che tira il baule                                      |
| `weight`   | numero, almeno 1 | `1`               | La quota della voce tra le voci che il livello del baule consente                         |
| `minLevel` | 0 o più          | `0`               | Il livello di baule più basso in cui la voce viene usata                                  |
| `maxLevel` | numero           | qualsiasi livello | Il livello di baule più alto in cui la voce viene usata. Non deve essere sotto `minLevel` |

#### Decoratori del tema

Un decoratore è un oggetto con un `type`, un `block` (un id, o un elenco di id) e i numeri che il suo tipo legge. Un tipo di stanza esegue i decoratori che nomina in `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Chiave | Valore          | Predefinito | Cosa fa                                                                                                                                                                                                                                                                   |
| ------ | --------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` o `room` | `cell`      | Come si usa un elenco `block` con più voci. `cell`: ogni blocco piazzato sceglie la propria voce, quindi si mescolano. `room`: ogni stanza sceglie una voce e tutti i blocchi di questo decoratore in quella stanza la usano, per esempio un colore di tappeto per stanza |

| Tipo         | Numeri letti (predefinito)        | Cosa piazza                                                                                                                                                                                                                                                                                                         |
| ------------ | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)           | Serie di quattro blocchi lungo i muri, ognuna alta `height`, con `gap` blocchi tra una serie e l'altra                                                                                                                                                                                                              |
| `floorPatch` | `percent` (10)                    | Blocchi sul pavimento alla percentuale indicata delle celle del pavimento                                                                                                                                                                                                                                           |
| `scatter`    | `per100` (3), `on` (floor)        | Blocchi a caso sul pavimento, sul soffitto o sui muri, `per100` su 100 di probabilità per cella                                                                                                                                                                                                                     |
| `pillarsRow` | `height` (3), `gap` (2)           | Una fila di pilastri al centro della stanza, alti `height`, distanziati di `gap`                                                                                                                                                                                                                                    |
| `bannerLine` | `gap` (4), `height` (2)           | Blocchi appesi ai muri ogni `gap` blocchi, a `height` sopra il pavimento                                                                                                                                                                                                                                            |
| `torchLine`  | `gap` (4), `height` (2)           | Torce appese ai muri nello stesso modo di una linea di stendardi                                                                                                                                                                                                                                                    |
| `painting`   | `gap` (4), `height` (2), `art`    | Quadri appesi ai muri ogni `gap` blocchi, a `height` sopra il pavimento. Non serve alcun `block`. `art` è l'id di un quadro o un elenco di id, e ogni punto ne prende uno che sta sul muro. Senza `art` si usano tutti i quadri che un giocatore può piazzare. Con `pick` su `room`, ogni stanza usa un solo quadro |
| `fill`       | `per100` (3), `loot` obbligatorio | Bauli sulle celle dei muri, `per100` su 100 di probabilità per cella, riempiti dal set di loot indicato                                                                                                                                                                                                             |

Un `fill` senza un set `loot` viene escluso, e uno `scatter` con `on` diverso da `floor`, `ceiling` o `wall` viene scartato, quindi lo scatter cade sul pavimento.

### Aggiunte ai temi

Un'aggiunta si somma a uno o più temi senza sostituirli. Il suo file ha una chiave `append`, e le chiavi che scrive vengono unite a ogni tema nominato.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:mossy_stone_bricks", "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Le aggiunte vengono applicate dopo che sono stati caricati tutti i temi base di ogni pack, nell'ordine delle loro chiavi di risorsa, quindi il risultato non dipende dall'ordine dei file.
- In un'aggiunta, le chiavi a elenco vengono estese: famiglie di `blocks`, tier di `mobs`, set di `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` e `spawnGroups`.
- Una chiave a elenco chiamata `remove:` seguita dalla sua chiave toglie invece delle voci. `"remove:walls"` toglie una voce di muro tramite il suo id di blocco, e `"remove:decorators"` toglie un decoratore per nome.
- Le chiavi scalari sostituiscono il valore base solo se l'aggiunta le scrive: `weight`, `minY`, `maxY`, `lootLevels` e `lootBonus`. Anche le chiavi `rolls`, `difficulty` e `decay` sostituiscono, quando sono scritte.
- `name`, `dimensions` e `dimensionsAreBlacklist` restano come li ha il tema base.
- Un'aggiunta il cui bersaglio non nomina nessun tema di alcun pack viene saltata con un errore nel log. Un'aggiunta che lascerebbe un tema senza muri non viene applicata.

### Piazzare i dungeon

I siti vengono scelti a partire dal seed del mondo. Un sito viene rifiutato quando un filtro fallisce, e un sito rifiutato viene saltato invece di essere ritentato. I filtri su bioma, dimensione e altezza sono quelli del dungeon, e un tema aggiunge i suoi nel suo `dimensions`, nelle liste dei biomi e in `minY` e `maxY`.

- `dimensions` e `biomes` filtrano dove il dungeon può generarsi, come fanno le voci di worldgen.
- `noOceans` rifiuta un sito il cui bioma centrale è un oceano. È `true` di default.
- `minDistance` tiene distanti i siti di uno stesso dungeon. `group` permette a più dungeon di condividere quella distanza, e ognuno mantiene il `minDistance` più grande del gruppo.
- `at` fissa le copie a coordinate esatte e salta `chance`, `minDistance` e il filtro sui biomi.
- `locateAs` registra ogni sito sotto un nome per `/locate`. Trova un sito anche prima che il chunk sia generato.

Un dungeon occupa solo l'impronta del suo ingresso, così i villaggi restano lontani. Per come si trova una struttura piazzata e come è disposta la mappa, vedi [Dove può generarsi](#dove-può-generarsi) e [Trovare le strutture piazzate](#trovare-le-strutture-piazzate).

### Modelli nei dungeon

Un tipo di stanza può nominare modelli `.nbt` presi da `<namespace>/structures/` del pack. Ogni stanza di quel tipo sorteggia un modello in base al peso. La stanza prende la dimensione del modello, ruotata secondo la rotazione della stanza, e le rotazioni che può prendere sono elencate in `turns`. La riga 0 del modello sta `yOffset` blocchi sopra il pavimento del livello. Per come i modelli vengono scritti e piazzati, vedi [Posizionare i modelli](#posizionare-i-modelli).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Dungeon che ricompaiono

Un dungeon usa lo stesso oggetto `respawn` di una struttura, e il ripristino vale per tutto il dungeon. Ogni fetta di chunk del dungeon viene registrata come una ricostruzione a sé, quindi un ripristino attende che ogni chunk sia caricato, come per qualsiasi struttura. Vedi [Strutture che ricompaiono](#strutture-che-ricompaiono) per quello che fa ogni chiave.

### Note

- Un dungeon viene scritto un chunk alla volta, e nessun chunk carica o genera i suoi vicini per completare la propria parte.
- Lo stesso seed dà lo stesso dungeon, e il tema e la taglia di un sito vengono dal seed del mondo.
- Una `depth` in una regola di livello o in un gruppo di spawn è una frazione da 0.0 al livello più alto a 1.0 al livello più basso, non un conteggio di blocchi.
- I `biomeTypes` di un tema sono parole di tipo, senza distinzione tra maiuscole e minuscole, come `ocean`, `forest` e `plains`, oppure un id di tag di bioma come `minecraft:is_forest`.

## Lotti dei villaggi

*generazione del mondo*

`<namespace>/villages/*.json`

Il percorso del file è il nome del lotto, che `villagePieces` può poi indicare per tenerlo o scartarlo.

Un file qui aggiunge un pezzo che le città e i villaggi del pack possono costruire. Due tipi, scelti con `type`.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono. Una chiave contrassegnata per un tipo viene letta solo da quel tipo.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "apron": 2,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:oak_log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "lootTable": "minecraft:chests/village/village_toolsmith",
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "ground": "minecraft:dirt",
  "requires": ["mypack"]
}
```

### Ogni lotto

*lotti dei villaggi*

| Chiave       | Usato da | Valore                                  | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | -------- | --------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | tutti    | `farm` o `template`                     | `farm`           | Che tipo di lotto                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `weight`     | tutti    | intero                                  | `3`              | Con quale frequenza questo lotto viene scelto rispetto agli altri del pack                                                                                                                                                                                                                                                                                                                                                                                      |
| `leastCount` | tutti    | intero                                  | `1`              | Il minimo per quartiere: un quartiere dispone lotti lungo le sue strade fino a un tetto sorteggiato tra il `leastCount` più basso e il `mostCount` più alto dei lotti che può costruire, entrambi aumentati di 16, o di un trentaduesimo di `villagePlotsLeast` se è di più, mentre una città cresce. I lotti dietro altri lotti non contano                                                                                                                    |
| `mostCount`  | tutti    | intero                                  | `4`              | Il massimo di quel sorteggio                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `width`      | tutti    | intero                                  | `7`              | Dimensione lungo la strada                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `height`     | tutti    | intero                                  | `4`              | Altezza liberata sopra il terreno                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `depth`      | tutti    | intero                                  | `9`              | Dimensione in direzione opposta alla strada                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `apron`      | tutti    | intero                                  | `2`              | Di quanto il terreno può discostarsi dal livello della strada sotto il lotto prima che venga rifiutato o fatto scorrere lungo la sua strada: tanti blocchi di riempimento sotto di esso, o di taglio in un rialzo sopra di esso, e non più di così tra il suo angolo più alto e quello più basso. Un lotto largo in collina ne richiede di più. Se lo imposti alto, il lotto si terrazza dritto in un pendio, il che nel posto sbagliato si mangia una montagna |
| `ground`     | tutti    | nome del blocco                         | `minecraft:dirt` | Cosa viene compattato sotto in caso di pendio                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `requires`   | tutti    | elenco di id di mod o namespace di pack | nessuno          | Il lotto viene scartato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                         |

I lotti sono ciò che le città del pack costruiscono lungo le proprie strade, e ogni lotto `template` entra anche nei villaggi del gioco come una delle loro case, con l'ingresso al centro della facciata. Senza alcun file di lotto, una città costruisce le case dei villaggi del gioco per il tipo di villaggio del bioma di ciascun quartiere. `weight` decide quale dei tuoi lotti viene scelto quando una strada ne chiede uno, e `villagePieces` nelle impostazioni `villages` indica i lotti che un template tiene, come `mypack:smithy`, `smithy` o la struttura che il lotto costruisce. Come le strade stesse vengono disposte, rifinite, scavalcate con ponti, scavate con tunnel e dotate di binari lo decidono le impostazioni `village*` in [Cosa fa ogni gruppo](09-control-1.md#cosa-fa-ogni-gruppo).

### Fattorie

*lotti dei villaggi*

Una `farm` è un campo descritto anziché programmato: un lotto della dimensione che chiedi, bordato con un blocco, riempito di file di terreno separate da canali d'acqua, piantato con una coltura scelta per blocco dal tuo elenco.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:oak_log",
  "water": true,
  "rowWidth": 2
}
```

| Chiave     | Usata da | Valore                    | Predefinito          | Cosa fa                                                                     |
| ---------- | -------- | ------------------------- | -------------------- | --------------------------------------------------------------------------- |
| `crops`    | farm     | elenco di nomi di blocchi | grano                | Piantate una per blocco, in una fase di crescita casuale                    |
| `edge`     | farm     | nome del blocco           | `minecraft:oak_log`  | La cornice attorno al lotto                                                 |
| `soil`     | farm     | nome del blocco           | `minecraft:farmland` | Di cosa sono fatte le file                                                  |
| `water`    | farm     | booleano                  | `true`               | `true`: mette un canale d'acqua tra le file. `false`: nessun canale d'acqua |
| `rowWidth` | farm     | intero                    | `2`                  | Quanto è larga ogni fila di terreno                                         |

### Costruito da modelli

*lotti dei villaggi*

Un `template` piazza invece una delle tue strutture `.nbt`, ruotata verso la strada.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Un `template` il cui `structure` indica una delle tue [mappe delle strutture](#mappe-delle-strutture) piazza l'intero composto come lotto. Le dimensioni del lotto derivano allora dalla mappa, cioè dalla sua impronta e dagli strati sovrapposti moltiplicati per la cella, quindi `width`, `height`, `depth` e `integrity` non vengono letti. Gli strati prima del `ground` della mappa scavano verso il basso come scantinati, e le celle di palette con peso vengono comunque estratte per ogni edificio, perciò due torri della stessa mappa possono differire.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Chiave           | Usato da | Valore           | Predefinito | Cosa fa                                                                                                                                                                             |
| ---------------- | -------- | ---------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template | `namespace:name` | nessuno     | Il modello da piazzare, oppure una delle tue mappe delle strutture, che in tal caso stabilisce le dimensioni del lotto                                                              |
| `integrity`      | template | da 1 a 100       | `100`       | Percentuale dei blocchi del modello che compaiono                                                                                                                                   |
| `lootTable`      | template | `namespace:path` | nessuno     | La loot table da cui viene riempito ogni baule all'interno del modello piazzato la prima volta che viene aperto. Un lotto che indica una mappa delle strutture viene lasciato com'è |
| `respawn`        | template | oggetto          | nessuno     | Riporta il lotto dopo che i giocatori l'hanno ripulito. [Strutture che ricompaiono](#strutture-che-ricompaiono)                                                                     |
| `villagers`      | tutti    | intero           | `0`         | Quante persone genera il lotto                                                                                                                                                      |
| `villagerEntity` | tutti    | `namespace:name` | un villico  | Chi ci abita, ad esempio una variante di entità tutta tua                                                                                                                           |
| `villagerX`      | tutti    | intero           | `1`         | Dove compaiono, lungo il lotto                                                                                                                                                      |
| `villagerY`      | tutti    | intero           | `1`         | Dove compaiono, sopra il pavimento                                                                                                                                                  |
| `villagerZ`      | tutti    | intero           | `1`         | Dove compaiono, all'interno del lotto                                                                                                                                               |
| `profession`     | tutti    | `namespace:name` | casuale     | La professione che prende ogni abitante del lotto. Un lotto che ne indica una genera abitanti semplici quando `villagerEntity` è vuoto                                              |
| `orderSign`      | template | stringa          | nessuno     | La parola `sign` di un ordine, senza distinguere maiuscole e minuscole. Il lotto erige quel cartello e l'ordine si apre nel baule accanto, solo per lavoratori liberi               |
| `orderX`         | template | intero           | `1`         | Dove sta il cartello, lungo il lotto                                                                                                                                                |
| `orderY`         | template | intero           | `1`         | Dove sta il cartello, sopra il pavimento                                                                                                                                            |
| `orderZ`         | template | intero           | `1`         | Dove sta il cartello, all'interno del lotto                                                                                                                                         |

## Mappe della disposizione delle città

*generazione del mondo*

Una mappa della città disegna la pianta stradale di una città su una griglia, un carattere per cella, e la città viene disposta dal disegno invece di essere sorteggiata. Strade, piazze e lotti escono come gli stessi pezzi usati da una città sorteggiata, quindi ogni opzione delle strade, ponte, tunnel, metropolitana, fogna, lampione e fulcro della piazza si applica invariata. `villageLayout` indica una [mappa della disposizione delle città](#mappe-della-disposizione-delle-città) che dispone il villaggio da un piano stradale disegnato invece di farlo crescere; vuoto cresce come di consueto. Un elenco pesato come `mypack:downtown=3,mypack:harbor` sceglie una mappa per villaggio, e una voce senza peso pesa 1, estratta a partire dalla posizione del villaggio e dal seme del mondo, così lo stesso mondo ottiene sempre la stessa mappa nello stesso punto.

`<namespace>/citymaps/*.json`

```json
{
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:red_concrete" },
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

| Impostazione | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                       |
| ------------ | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`       | numero       | `48`        | Il passo della griglia in blocchi, da 8 a 128. Le strade corrono al centro delle loro celle con la larghezza stradale del pack e i lotti sono centrati nelle proprie, quindi una cella richiede il lotto più largo più lo spazio per affacciarsi sulla strada |
| `palette`    | oggetto JSON | nessuno     | Cosa dispone ogni carattere, elencato sotto                                                                                                                                                                                                                   |
| `map`        | elenco       | nessuno     | Le righe, fino a 64 per 64 celle. Una riga più corta della più larga è aperta oltre la sua fine                                                                                                                                                               |
| `settings`   | oggetto JSON | nessuno     | Impostazioni della città solo per questa mappa, con i nomi usati da un modello di mondo, come `villagePathCenterBlock`. Prevalgono su quelle del modello, e le impostazioni proprie di un bioma prevalgono comunque su di esse                                |

| Valore                                                                  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Una serie di celle stradali lungo una riga o una colonna diventa un'unica strada con la larghezza del pack. Dove una serie di una riga incrocia una serie di una colonna, l'incrocio è dipinto come ogni altro. Una singola cella stradale senza serie in nessuno dei due assi viene disposta come un breve tratto lungo la riga                                                                                                                                                                                                                         |
| `"+": "plaza"`                                                          | Una piazza con il suo fulcro. Le serie attraversano le celle della piazza, quindi le strade si incontrano nella piazza, e una piazza su un incrocio colloca il proprio fulcro `villageWellStructure` al centro dell'incrocio come in una rotatoria. La prima piazza del file è il centro della città stessa, il che fissa la mappa al punto in cui la città viene fondata; una mappa senza piazza è centrata lì                                                                                                                                          |
| `"a": "alley"`                                                          | Un tratto stretto. Gli edifici vi si affacciano, ma non collega nulla, con la consueta regola dei vicoli                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `"J": "junction"`                                                       | Una cella stradale disposta in entrambe le direzioni, così lì sorge un incrocio anche dove il disegno la attraversa in un solo verso. Il braccio che la attraversa è lungo una cella                                                                                                                                                                                                                                                                                                                                                                     |
| `"b": "bulb"`                                                           | Una cella stradale che termina in un vicolo cieco. Quando una mappa ha una cella bulb, ne ottengono uno solo le estremità stradali che cadono in celle bulb; una mappa che non ne ha dà un vicolo cieco a tre estremità senza uscita su quattro, sorteggiate dal seed del mondo. Un vicolo cieco viene collocato solo dove nel suo raggio non c'è alcun lotto, altra strada, ferrovia o fulcro di piazza: si restringe per adattarsi, fino a poco più largo della strada, e un'estremità senza spazio a qualsiasi dimensione resta un'estremità semplice |
| `"E": { "kind": "elevated", "height": 8 }`                              | Una cella stradale sollevata su un viadotto a `height` blocchi, da 2 a 64, sopra il terreno più alto sotto il suo tratto di celle sopraelevate unite, con una rampa di un blocco per riga a ogni estremità. Un incrocio stradale all'interno del tratto sale con esso, e i lotti lungo di esso restano a terra. Un tratto il cui viadotto o le cui rampe raggiungerebbero una ferrovia o il fulcro della piazza resta a livello, con una riga nel log. Qualsiasi valore può essere scritto così come oggetto, con `kind` che indica la parola            |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Una strada disposta e pavimentata con chiavi stradali proprie, che prevalgono su quelle della mappa e del modello. La sua larghezza segue i propri `villagePathExtraWidth`, `villagePathSidewalkWidth` e la riga, e superficie, linee e marciapiedi seguono le proprie chiavi dei blocchi, così un viale o una stradina si disegna con un segno suo. Una serie prende le chiavi della prima cella che ne imposta qualcuna. Per quanto larga o stretta, una strada disegnata resta una strada: non viene mai scambiata per un vicolo                      |
| `"T": "mypack:tower"`                                                   | Una cella di lotto, disposta dalla definizione di quel lotto, centrata nella cella e rivolta verso la strada più vicina                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | Lo stesso, sorteggiato in base al peso dal seed del mondo e dal punto della cella, così lo stesso mondo dispone sempre lo stesso lotto lì                                                                                                                                                                                                                                                                                                                                                                                                                |
| `"g": "grow"`                                                           | Lasciata alla disposizione sorteggiata, che riempie tali celle e si espande verso l'esterno dalla mappa                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `.` o `open`                                                            | Terreno aperto, nulla disposto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Ogni mappa sorteggia uno dei quattro orientamenti dal seed del mondo e ruota per intero, quindi una pianta si legge allo stesso modo da qualsiasi lato. Le strade vengono disposte per prime, quindi un lotto che si sovrapporrebbe a una strada o a un altro lotto resta aperto con una riga nel log, e un nome di lotto che nessun pack fornisce lascia la sua cella aperta allo stesso modo. La mappa non cambia il modo in cui i pezzi vengono rifiniti: le chiavi stradali, `villageBlocks`, i lampioni e il fulcro della piazza si leggono tutti come per una città sorteggiata.

## Città continua

*generazione del mondo*

Una città continua non ha confini. Con `villageCitySpacing` a `1`, ogni quartiere del mondo è una cittadina a sé: una piazza con il pozzo al centro e vie che ne partono e si congiungono con le vie dei quartieri circostanti. La città continua a generarsi ovunque vadano i giocatori, senza campagna aperta tra una cittadina e l'altra.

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

| Impostazione          | Tipo                    | Predefinito | Cosa fa                                                                                                                                                                                                 |
| --------------------- | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | booleano                | `false`     | `true`: dispone le strade di città proprie di RDPL. Una città continua richiede `true`. `false`: nessuna strada di città viene disposta                                                                 |
| `villageCitySpacing`  | intero, da 0 a 256      | `16`        | `1` rende ogni quartiere una cittadina, ed è ciò che rende la città continua. Un numero maggiore genera città separate che finiscono al proprio bordo                                                   |
| `villageBlockSizes`   | elenco di `size=weight` | vuoto       | Quanto sono profondi gli isolati tra strade parallele, sorteggiato una volta per quartiere, così la città mescola griglie fini e grossolane                                                             |
| `villagePlotsMost`    | intero, da 0 in su      | `0`         | Il massimo di lotti che un quartiere dispone. 0 non fissa alcun tetto                                                                                                                                   |
| `villagePlotsBackRow` | booleano                | `true`      | `true`: dispone un lotto dietro ogni lotto che si affaccia su una strada, così l'interno di ogni isolato viene edificato. `false`: nessun lotto sul retro, quindi l'interno di ogni isolato resta vuoto |

Ogni altra impostazione stradale, dai blocchi della carreggiata ai lampioni, ponti, tunnel e fogne, rifinisce una città continua come rifinisce qualsiasi altra. `villagePlotsLeast` non ha effetto, dato che ogni quartiere è già una cittadina intera. Un quartiere la cui pianta contiene due o meno lotti e pozzi viene lasciato vuoto, come qualsiasi città così piccola.

**Come si incontrano le strade.** Ogni quartiere dispone la propria croce principale, le due strade che si incrociano al suo pozzo, nello stesso punto all'interno del quartiere. Le strade in croce dei quartieri vicini si allineano quindi in viali dritti che proseguono attraverso il mondo, e le strade che escono da ogni piazza si uniscono a quelle del quartiere successivo. Il pozzo di un quartiere non si sposta mai, comunque siano disposti i suoi vicini.

**Quanto costa.** Ogni chunk di una città continua è edificato, quindi il terreno nuovo costa ovunque ciò che costa il centro di una grande città: piazzare gli edifici e illuminarli. Un giocatore che vola veloce supera la generazione, e il tick rate cala mentre si generano nuovi quartieri. Pregenerare il terreno da cui partono i giocatori, con `pregenOnNewWorld` o `/rdplserver pregen`, e una distanza di rendering moderata tengono la cosa sotto controllo, ma i TPS restano più bassi che in un mondo normale mentre i giocatori esplorano terreno nuovo. Il salvataggio cresce con il terreno esplorato, come qualsiasi terra edificata. Il gioco tiene in memoria al massimo 1024 piante di quartiere e rifà dal seed, esattamente come prima, una pianta che aveva lasciato andare quando gli serve di nuovo.

## Retrogen

*generazione del mondo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Impostazione          | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                   |
| --------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booleano | `false`     | `true`: recupera i chunk salvati prima che una voce esistesse, per ogni voce di worldgen contrassegnata con `"retrogen": true`. `false`: i chunk già esistenti restano com'erano. I chunk vengono comunque contrassegnati mentre si generano, quindi impostarlo a `true` più tardi tocca solo i chunk più vecchi del pack |
| `adoptExistingChunks` | booleano | `false`     | `true`: la prima volta che si vede un vecchio chunk viene marcato come se questo pack lo avesse già generato e non viene mai recuperato. `false`: viene recuperato come ogni altro. Per riempire un mondo esistente, imposta `retrogen` a `true` e questo a `false`                                                       |

Una voce con `"retrogen": true` viene generata nei chunk che erano stati salvati prima che la aggiungessi. Ogni chunk registra ciò che ha ricevuto, quindi nulla viene fatto due volte.

Il flag della voce segna solo una voce come idonea. Il recupero si attiva quando l'impostazione `retrogen` è `true`, che un pack imposta nel proprio blocco `settings`, ed è `false` di default. Accanto a essa, `adoptExistingChunks` decide cosa succede la prima volta che si vede un vecchio chunk: `true`, il chunk viene marcato come se questo pack lo avesse già generato e non viene mai recuperato; `false`, viene recuperato come ogni altro. Impostare `retrogen` a `true` mentre anche `adoptExistingChunks` è `true` non fa nulla, perché ogni vecchio chunk viene dato per fatto prima di poter essere messo in coda. Per riempire un mondo esistente, imposta `retrogen` a `true` e `adoptExistingChunks` a `false` insieme. `retrogenChunksPerTick` nella configurazione, predefinito `2`, è il numero di vecchi chunk recuperati a ogni tick.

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

Cambiare `retrogenKey` nella configurazione rende di nuovo idoneo ogni chunk, il che aggiunge i nuovi filoni sopra i vecchi, quindi la densità raddoppia. È voluto, ed è per questo che la chiave è manuale.

## Pregenerazione

*generazione del mondo*

Creare in anticipo il terreno di un mondo, così nessuno genera chunk mentre gioca: niente lag dei chunk, una dimensione nota su disco e un'unica attesa iniziale invece di una prima ora a scatti.

I primi 12 chunk attorno allo spawn vengono sempre presi in carico, qualunque cosa dica un pack, perché il gioco ne crea esattamente tanti da solo prima che qualcuno entri. `pregenOnNewWorld` imposta fin dove spingersi oltre, e il comando ne esegue una a mano.

`/rdplserver pregen <radius>` crea ogni chunk entro quel numero di chunk dal punto in cui viene eseguito. `status` dice a che punto è e `stop` la termina. Il terreno viene richiesto al sistema di chunk del gioco stesso, `pregenChunksInFlight` chunk alla volta, un file di regione di 32 per 32 chunk alla volta, con le regioni prese ad anelli dal centro e i chunk di un'intera regione lungo una curva di Hilbert, terminando ogni regione prima di iniziare la successiva, e torna illuminato e finito, quindi non c'è alcun passaggio di illuminazione da eseguire dopo.

Mentre una run è in corso tutti vengono bloccati: messi in spettatore, tenuti fermi, con una linea pulsante a metà schermo e il progresso sulla barra delle azioni, il cielo fermo attorno a loro, ogni creatura e macchina in ogni dimensione congelata, e ora e meteo della dimensione in costruzione tenuti dov'erano. La modalità con cui ogni giocatore è arrivato viene scritta sul giocatore nel momento in cui viene bloccato, così un salvataggio fatto a metà run, un crash o un rientro non lasciano mai nessuno bloccato come spettatore; la fine della run restituisce esattamente la modalità che ha tolto, o il `worldGameMode` del pack quando ne è impostato uno, sopravvivenza per `hardcore`. Un client con la mod vede la vista nebbiosa mentre è bloccato e il logo che compare in dissolvenza dopo; un client vanilla vede il blocco semplice. Quanto è stata creata ogni dimensione viene salvato nel mondo, quindi un mondo finito non esegue mai più la run. La fine viene comunicata a tutti prima che venga fatto il backup del mondo, e una run avviata dalla console o da un blocco comandi riporta lì i propri conteggi.

In un pack queste voci vanno nel blocco `settings` di un [modello di mondo](06-the-world.md#modelli-di-mondo), come ogni altra chiave di `chunks`. Sono mostrate tutte, con `pregenBorderLimit` unica assente perché la contiene solo la configurazione:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"],
    "hiddenToasts": ["periodic_notification"]
  }
}
```

### Cosa viene creato

*pregenerazione*

`config/resourcedatapackloader-common.toml`

```toml
[chunks]
pregenBorderLimit = 8192
```

| Chiave                        | Cosa fa                                                                                                                                                                                                                                                     | Perché impostarla                                                                                            |
| ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `pregenOnNewWorld`            | Raggio in chunk creato attorno allo spawn prima che qualcuno giochi. 12 è il minimo e 0 significa quel minimo anziché nulla, dato che il gioco crea comunque da solo 12 chunk attorno allo spawn. Alzalo per arrivare più lontano di quanto faccia il gioco | Imposta fin dove un pack si spinge oltre il terreno che il gioco crea già                                    |
| `pregenDimensions`            | Quali dimensioni vengono create, per id, in ordine, ciascuna attorno al proprio spawn                                                                                                                                                                       | Aggiungi il Nether, l'End o le tue dimensioni                                                                |
| `pregenAllDimensions`         | `true`: ogni dimensione che il server contiene al posto di un elenco, prima l'Overworld e le altre in ordine di id. `false`: si creano solo le dimensioni in `pregenDimensions`                                                                             | Pack con molte dimensioni. Contano le dimensioni di ogni mod, quindi fai attenzione alle dimensioni dei dati |
| `pregenDimensionsWhenEntered` | Queste vengono create la prima volta che qualcuno ci mette piede, bloccando di nuovo tutti fino al termine                                                                                                                                                  | Dimensioni che la maggior parte dei giocatori non visita mai; chi non ci va non paga nulla                   |
| `pregenToBorder`              | `true`: riempie ogni dimensione fino al bordo del mondo invece che a un raggio, centrato sul bordo. `false`: riempie fino al raggio impostato da `pregenOnNewWorld`, attorno allo spawn                                                                     | Mondi delimitati                                                                                             |
| `pregenBorderLimit`           | Fin dove può arrivare un bordo, in chunk in ciascuna direzione, prima che la run venga rifiutata. Solo configurazione, mai una chiave di pack                                                                                                               | Una protezione contro una run fuori controllo; alzalo solo sapendo il tempo e il disco che consente          |

Eseguila tu stesso prima della distribuzione, al raggio che verrà distribuito, dall'inizio alla fine. I chunk crescono con il quadrato del raggio, 63 in ciascuna direzione sono sedicimila chunk, 500 sono oltre un milione, quindi la cartella delle regioni e il tempo reale del tuo mondo di prova sono i numeri onesti da mostrare ai giocatori. Non distribuire un raggio che non è mai stato eseguito.

### Come si comporta una run

*pregenerazione*

| Chiave                 | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | Perché impostarla                                                         |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------- |
| `pregenResume`         | `true`: una run fermata o interrotta riprende da dove si era fermata. Dimensione, centro e raggio della run vengono scritti nel salvataggio all'avvio, e il conteggio finora ogni dieci secondi, quindi un crash, un'interruzione di corrente o un'uscita a metà run riprendono tutti entro circa dieci secondi da dove si sono interrotti al caricamento successivo. Una run fermata di proposito, da comando o dal watchdog di stallo, resta ferma. `false`: la run ricomincia dall'inizio | Run lunghe sui server; le piccole run ripartono a basso costo anche senza |
| `pregenChunksInFlight` | Quanti chunk la run chiede al gioco in una volta. Di più tiene più occupati i thread di generazione e il server meno reattivo per chi è bloccato a guardare                                                                                                                                                                                                                                                                                                                                  | Alzalo su un server vuoto, abbassalo su uno su cui si sta giocando        |

### Cosa vedono i giocatori

*pregenerazione*

| Chiave                                                         | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Perché impostarla                                                                                                                                          |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | I messaggi per ogni fase. Il primo può contenere `%d` per la percentuale e, dopo di esso, `%s` per il nome della dimensione, oppure `%1$d` e `%2$s` per metterli in qualsiasi ordine. Lasciati ai valori predefiniti parlano la lingua di ogni giocatore                                                                                                                                                                                                                                                                                                                         | Riformulali con la voce del tuo pack, indica la dimensione quando ne vengono create più d'una, oppure silenziali                                           |
| `pregenSpectatingSays`                                         | La riga di blocco a metà schermo mentre il terreno viene creato. Lasciata al valore predefinito parla la lingua di ogni giocatore; vuota non mostra nulla                                                                                                                                                                                                                                                                                                                                                                                                                        | Tienila sotto i trentacinque caratteri circa o le finestre piccole la tagliano                                                                             |
| `pregenLogo`                                                   | Dove sta il logo quando la pregenerazione termina: `left`, `center` o `right`, sopra il testo a metà schermo, mostrato per qualche secondo e poi in dissolvenza insieme alla nebbia                                                                                                                                                                                                                                                                                                                                                                                              | Viene sempre mostrato; una parola sconosciuta viene letta come `center`                                                                                    |
| `welcomeSays`                                                  | Il saluto verde, mostrato a ogni accesso e dopo la pregenerazione. Una voce semplice è la riga valida ovunque; una voce `dimension=message` la sostituisce per quella dimensione e saluta anche ogni arrivo lì, ad es. `"minecraft:the_nether=Welcome to the Nether!"`. La dimensione può anche essere scritta come `0`, `-1` o `1` di 1.12.2, e nessuno che arrivi mentre il terreno viene creato viene salutato. Un messaggio vuoto dopo il `=` silenzia quella dimensione; un elenco vuoto non mostra nulla. Lasciato al valore predefinito parla la lingua di ogni giocatore | Una riga semplice dà il nome al tuo pack; aggiungi righe per dimensione per dare un tema a ogni mondo. Tieni le righe sotto i trentacinque caratteri circa |
| `saysCard`                                                     | `true`: mostra le righe che dice questa mod, il benvenuto, la nota sulla creazione del terreno che riceve chi entra a run in corso e la fine della run (il progresso in corso resta sulla barra delle azioni), e le righe di minaccia, come una carta nell'angolo in basso a destra invece che in chat. La carta scorre dentro, resta otto secondi e svanisce, e compare anche sopra una schermata aperta. `false`: le righe vanno in chat                                                                                                                                       | Attivalo quando la chat è affollata o le righe devono sembrare parte del mondo e non chiacchiere                                                           |
| `saysIcon`                                                     | Un oggetto disegnato sulla carta, ad es. `minecraft:compass`. Vuoto non ne disegna nessuno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | Dai alla carta l'emblema del tuo pack                                                                                                                      |
| `saysColor`                                                    | Il colore di sfondo della carta in esadecimale, ad es. `1E2630`. Vuoto usa un grigio ardesia scuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Abbinalo alla palette del tuo pack                                                                                                                         |
| `saysImage`                                                    | Un PNG dagli asset client del pack, ad es. `rubyworld:textures/gui/card.png`, steso sulla carta come sfondo e disegnato sopra il colore. Vuoto non ne disegna nessuno                                                                                                                                                                                                                                                                                                                                                                                                            | Dai alla carta un pannello dipinto; tieni l'immagine larga e bassa, viene stirata a ciò che serve al testo                                                 |
| `saysBackground`                                               | `true`: disegna il pannello della carta, il suo bordo e la striscia colorata, e lo sfondo scuro dietro il benvenuto e le note al centro dello schermo mentre un giocatore è bloccato. `false`: resta solo il testo, che mantiene la sua ombra, e `saysImage` se impostata                                                                                                                                                                                                                                                                                                        | Lascia le righe fluttuare sopra il mondo, o lascia che un `saysImage` dipinto stia da solo                                                                 |
| `saysFont`                                                     | Il font in cui è disegnato il testo della carta, indicato come `namespace:name`, ad es. `rubyworld:runes`. Vuoto usa il font di RDPL, `resourcedatapackloader:rdpl`. Il file che indica è descritto in Carte                                                                                                                                                                                                                                                                                                                                                                     | Dai alla carta la scrittura del tuo pack                                                                                                                   |
| `toasts`                                                       | Quali notifiche del gioco, i pop-up nell'angolo in alto a destra, vengono mostrate. `true` le mostra tutte e `false` nessuna; un elenco mostra solo i tipi che indica: `advancements`, `recipes` per le ricette sbloccate, `tutorial` per i suggerimenti del tutorial, `system` per gli avvisi del gioco stesso, e `other` per ogni notifica non coperta dalle altre, come quelle di altre mod. Il valore predefinito non ne mostra nessuna. Il client di un giocatore prende il valore quando entra                                                                             | Tieni `["advancements"]` quando il tuo pack guida i giocatori con i progressi e il resto dà fastidio                                                       |
| `hiddenToasts`                                                 | Toast che non compaiono mai, anche quando `toasts` mostra il loro tipo. Un toast di sistema si indica con il suo id in minuscolo, come `periodic_notification`, e ogni altro toast con il suo nome di classe completo, anche quelli delle altre mod, come `net.minecraft.client.gui.components.toasts.TutorialToast`. Il server invia l'elenco a ogni giocatore quando entra. I nomi vanilla sono elencati sotto questa tabella. Un id di sistema sconosciuto viene registrato come errore in `logs/rdpl.log`, quindi un refuso si vede lì.                                      | Silenzia gli avvisi che il pack non vuole, come quelli periodici                                                                                           |

Nomi vanilla dei toast per `hiddenToasts`. Su 26.1.2 gli id di sistema sono `narrator_toggle`, `world_backup`, `pack_load_failure`, `world_access_failure`, `pack_copy_failure`, `file_drop_failure`, `periodic_notification`, `low_disk_space`, `chunk_load_failure`, `chunk_save_failure` e `unsecure_server_warning`, 26.2, 26.3 e 26.4.1 aggiungono `friend_system_notification`. Gli altri toast sono `AdvancementToast`, `RecipeToast` e `TutorialToast`, con `FriendToast` aggiunto su 26.2, 26.3 e 26.4.1. `NowPlayingToast` non si può nascondere su 26.x.

### Backup e reset della mappa

*pregenerazione*

| Chiave                  | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | Perché impostarla                                                                                      |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------ |
| `pregenBackup`          | `true`: copia il mondo in un backup intatto quando la pregenerazione termina, mentre i giocatori sono ancora bloccati. La generazione si paga così una sola volta: un reset successivo, o un nuovo mondo con lo stesso pack e seed, ripristina la copia invece di generare di nuovo, il che è molto più veloce che pregenerare due volte. La copia viene tenuta fuori dal salvataggio, in `rdpl-pristine/<world>` accanto ad esso, così i backup di un'altra mod non la spazzano via e non compare in una cartella da loro gestita. Una copia i cui pack non corrispondono più a quelli caricati viene scartata e rifatta dal mondo in uso, quindi una modifica ai pack non reimposta mai alla mappa di qualcun altro. `false`: nessuna copia viene fatta, e un reset o un nuovo mondo genera di nuovo | `false`                                                                                                |
| `pregenBackupSays`      | La riga a metà schermo mostrata ai giocatori mentre quella copia viene fatta, con la percentuale dopo. Vuota non mostra nulla e la copia viene fatta in silenzio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | `Pack requested world backup`                                                                          |
| `resetSays`             | La riga a metà schermo mostrata ai giocatori mentre `/rdplserver reset` o la fine di un round rimette a posto la mappa. Vuota reimposta in silenzio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    | `Pack requested map reset`                                                                             |
| `resetSendsTo`          | Dove vengono messi i giocatori da un reset: `spawn`, una posizione come `x,y,z` o `x,z`, dove l'altezza è uno sopra il livello del mare, oppure uno dei due preceduto da `dimension:` per mandarli in un altro mondo, la dimensione per id o come `0`, `-1` o `1` di 1.12.2, ed è così che un reset lascia tutti in una lobby anziché di nuovo nell'arena                                                                                                                                                                                                                                                                                                                                                                                                                                              | `spawn`                                                                                                |
| `resetRuns`             | Una funzione eseguita dopo che un reset ha ripulito la mappa, indicata come `namespace:path`. È ciò che ricostruisce l'arena, dato che un pack che ha creato la mappa da una funzione può semplicemente eseguirla una seconda volta. Vuoto non esegue nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | vuoto                                                                                                  |
| `resetClearsEntities`   | `true`: rimuove ogni entità che non è un giocatore. Mob, oggetti a terra ed esperienza spariscono tutti, ed è ciò che lascia la mappa com'era all'inizio. `false`: le entità restano dove sono                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | `true`                                                                                                 |
| `resetClearsScores`     | `true`: riporta a zero ogni obiettivo che il pack tiene, così una nuova partita parte da zero. Le squadre in sé restano. `false`: gli obiettivi mantengono i loro punteggi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `true`                                                                                                 |
| `resetClearsInventory`  | `true`: svuota l'inventario di ogni giocatore, armatura e mano secondaria comprese, così un round inizia con ciò che la mappa distribuisce e non con ciò che ha lasciato l'ultimo. Il `gives` di una fazione viene distribuito di nuovo subito dopo. `false`: gli inventari vengono mantenuti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                                                                                |
| `resetClearsExperience` | `true`: riporta l'esperienza di ogni giocatore al livello zero. `false`: l'esperienza viene mantenuta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `false`                                                                                                |
| `resetClearsGates`      | Dimentica sblocchi e conteggi dei varchi di ogni squadra, così i varchi di squadra tornano chiusi. I varchi tenuti per un solo giocatore o per l'intero mondo restano come sono. `false`: i varchi vengono mantenuti.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `false`                                                                                                |
| `resetClearsCards`      | Dimentica quali carte una volta per mondo sono scattate, così possono scattare di nuovo nel round successivo. `false`: le carte restano esaurite.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                                                                                                |
| `resetClearsData`       | Svuota i dati che gli script conservano, quelli del mondo, di ogni giocatore e di ogni squadra, come li salvano `data()`, `data(player)` e `teamData(name)`. `false`: i dati restano.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `false`                                                                                                |
| `resetClearsClaims`     | Libera ogni chunk reclamato, ancora e richiesta in coda in ogni dimensione. `false`: i reclami restano.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `false`                                                                                                |
| `resetClearsOwnership`  | Dimentica ogni registro di proprietario. Usalo con `resetClearsClaims`, perché i reclami senza proprietario resterebbero a puntare a nessuno. `false`: i proprietari restano.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                                                                                |
| `resetClearsEnderChest` | Svuota la cassa di ender di ogni giocatore. Un giocatore offline durante il reset viene svuotato, al login successivo, di ciò che è impostato a svuotarsi tra inventario, esperienza e cassa di ender, così nessuno tiene ciò che ha lasciato l'ultimo round. `false`: le casse di ender restano.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                                                                                                |
| `spawnChunkRadius`      | Fin dove dal punto di spawn, in blocchi, i chunk restano caricati che ci sia un giocatore o meno, arrotondato a chunk interi: `(blocks + 8) / 16` in ogni direzione, quindi il valore predefinito `128` ne tiene 8. All'avvio di un mondo, l'Overworld prepara un quadrato più largo di 4 chunk per lato prima che il server sia pronto. `0` non prepara né tiene nulla. RDPL li tiene con i propri ticket di chunk, quindi su 1.21.1 la regola di gioco `spawnChunkRadius` non fa nulla finché questa chiave è in vigore                                                                                                                                                                                                                                                                              | Tenere in funzione una macchina o una fattoria allo spawn, oppure disattivare i chunk di spawn con `0` |
| `spawnChunkRadii`       | Un raggio per l'Overworld scritto come `dimension=blocks`, come in `minecraft:overworld=64`, che sostituisce `spawnChunkRadius`. Solo l'Overworld ha chunk di spawn, quindi una voce per qualsiasi altra dimensione non cambia nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | Dimensionare l'area di spawn in un pack che imposta i raggi per dimensione                             |

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](06-the-world.md) · [Successivo →](08-game-modes.md)
