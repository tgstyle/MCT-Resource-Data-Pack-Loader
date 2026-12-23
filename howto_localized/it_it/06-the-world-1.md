[Indice](../../HOWTO.md#italiano) · [← Precedente](05-creatures-and-hazards.md) · [Successivo →](06-the-world-2.md)

# Il mondo

## Modelli di mondo

*il mondo*

`<namespace>/worldtemplates/*.json`

Il percorso del file è il nome del modello, che l'opzione di configurazione `worldTemplate` può indicare per sceglierlo direttamente.

Raccoglie la forma di un mondo in un solo file, così un pack distribuisce un mondo intero in una volta.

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

| Chiave       | Obbligatorio | Valore                                                                               | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------ | ------------ | ------------------------------------------------------------------------------------ | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no           | stringa                                                                              | il nome del file | Mostrato nel log e nei report                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `default`    | no           | nome del bioma o `void`                                                              | `void`           | Cosa riempie un bioma che il blocco dei biomi ha rimosso. `void` vi lascia il bioma Vuoto. Un bioma non registrato viene segnalato nel log e si usa il vuoto. `fallback` è la stessa chiave con un altro nome                                                                                                                                                                                                                                                                                                                               |
| `roles`      | no           | oggetto JSON da ruolo a bioma                                                        | nessuno          | Biomi che riempiono ruoli particolari: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` e `water`, esaminati in quest'ordine qualunque sia l'ordine in cui il file li scrive, quindi un bioma bloccato che è sia oceano sia innevato prende il ruolo oceano. Un ruolo che nomina `void` o un bioma non registrato passa al successivo. I ruoli valgono solo nelle `dimensions` del modello; altrove un bioma bloccato diventa il vuoto   |
| `structures` | no           | oggetto JSON di [nome della struttura](11-reference.md#elenchi-di-valori) e booleano | nessuno          | Strutture vanilla: `true` le mantiene attive, `false` le disattiva                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `settings`   | no           | oggetto JSON                                                                         | nessuno          | Le impostazioni che il modello dà a questa mod, come `oreWhitelist` o `pregenOnNewWorld`. `pregenRuns` viene eseguito quando un pregen finisce e `resetRuns` quando viene eseguito un reset. Ciascuno accetta un id di funzione, oppure un oggetto con `runs`, `script` o `scriptFile`, `args` e `include`, tutti facoltativi. La funzione viene eseguita per prima, poi lo script, come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione); uno script che fallisce viene registrato e non cambia nulla |
| `dimensions` | no           | elenco di id di dimensioni                                                           | ogni dimensione  | A quali dimensioni si applica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `requires`   | no           | elenco di id di mod o namespace di pack                                              | nessuno          | Il modello viene saltato a meno che siano presenti tutti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

Un'impostazione che va in `settings` esiste solo lì: la configurazione non ha una chiave per essa.

Quale modello è attivo lo decide l'opzione di configurazione `worldTemplate`. Lasciata su `auto`, vince il pack a priorità più alta che ne fornisce uno, lo stesso ordine che segue tutto il resto; quando più di un pack fornisce un modello, il log li nomina tutti e indica quello in vigore, dato che gli altri non fanno nulla, impostazioni comprese. Indicare lì un modello lo sceglie senza eccezioni. Ce ne sono cinque integrati e si possono indicare così: `void`, `vanilla` (oceani, fiumi, spiagge, isole di funghi, paludi e colline lasciati quelli del gioco, pianure ovunque altrove), `ocean` (fiumi e spiagge mantenuti, oceano ovunque altrove), `plains` e `desert`. `auto` non sceglie mai uno integrato.

**Un bioma può costruire in modo diverso.** Un oggetto JSON `biomes` dentro `settings` contiene impostazioni di villaggio proprie per un bioma indicato, così un villaggio del deserto stende strade di arenaria dove uno delle pianure stende cemento, senza che nessuno dei due sia un pack a parte. Indica un bioma con il suo id, `minecraft:desert`, con una delle parole di tipo che questa mod associa ai tag di bioma (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` e le altre), oppure con un tag scritto per esteso, `#minecraft:is_forest`; un id esatto viene guardato prima dei tipi, quindi una regola generale può essere sovrascritta per un solo bioma. Tutto ciò che non è nominato dentro una sezione ricade sull'impostazione semplice che gli sta sopra.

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

A questo rispondono tutte le impostazioni di blocco che una strada, un ponte, una ferrovia, una metropolitana, una stazione o una fogna accetta, e la sintassi delle miscele con peso funziona dentro una sezione come fuori. Il bioma viene letto mentre un pezzo viene costruito, e i blocchi vengono ripresi ovunque il terreno cambi bioma, quindi una strada o una ferrovia che esce da un deserto cambia materiale proprio al confine. Una riga nel log al caricamento del mondo dice quante sezioni ha fornito un pack e le nomina, e con il debug attivo ogni bioma dice quale sezione ha preso, oppure che non ne ha presa nessuna e a cosa avrebbe risposto.

## Regole di gioco

*il mondo*

`<namespace>/gamerules/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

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

Ogni chiave è l'id del mondo a cui appartengono le regole, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, uno proprio del pack o quello che usa una mod; i numeri `0`, `-1` e `1` di 1.12.2 vengono ancora letti come i tre vanilla. I valori sono stringhe, come nel comando `/gamerule`, quindi `"false"` e non `false`. Queste si applicano ai mondi nuovi. Una regola che un file omette segue il valore predefinito del gioco in quel mondo, non il valore usato dal resto del salvataggio, e un client con il pack legge le stesse regole. Un file di dimensione porta le stesse regole in un blocco `gameRules`, che si applica sempre e solo a quel mondo. Una regola cambiata in gioco, con il `/gamerule` di un operatore o da un'altra mod, viene salvata con il mondo e prevale sul valore del pack dopo un riavvio; riportarla al valore del pack cancella la modifica salvata.

## Biomi

*il mondo*

`<namespace>/biomes/*.json`

Il percorso del file è il nome di registro del bioma, quindi `mypack/biomes/ruby_forest.json` registra `mypack:ruby_forest`. `name` è solo ciò che viene mostrato al giocatore, e `biome.mypack.ruby_forest` nei file lang lo dice in ogni lingua.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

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

### Il bioma

*biomi*

| Chiave      | Obbligatorio | Valore                                  | Predefinito        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------- | ------------ | --------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no           | stringa                                 | il nome del file   | Nome mostrato al giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `types`     | no           | elenco di tipi di bioma                 | indovinati         | Scrive il bioma nei tag che quelle parole di tipo rappresentano, come `forest`, `cold`, `wet` o `nether`, così le altre mod lo trovano. Se omesso, i tipi vengono indovinati dal bioma come li indovinava il gioco: `forest` o `jungle` da tre alberi in su, altrimenti `plains`, `hot`, `cold`, `wet` e `dry` da temperatura e piovosità, `sparse` o `dense` dal numero di alberi, `snowy` da `snow`, e `sandy`, `mushroom` o `mesa` dal terreno di sabbia, micelio o terracotta |
| `baseBiome` | no           | nome del bioma                          | `minecraft:plains` | Un bioma esistente da cui copiare le impostazioni. Uno che non è un bioma fornito dal gioco o da una mod viene segnalato nel log e si usa plains                                                                                                                                                                                                                                                                                                                                  |
| `inherits`  | no           | nome del file                           | nessuno            | Parte da un altro file di bioma, poi sovrascrive ciò che cambia; un bioma vanilla si copia con `baseBiome`                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`  | no           | elenco di id di mod o namespace di pack | nessuno            | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                             |

Su questa versione un bioma è una voce di data pack, scritta per te sotto `worldgen/biome/`, e il terreno sottostante è quello delle impostazioni del rumore e non quello del bioma, ed è per questo che non ci sono `baseHeight` né `heightVariation`: la forma del terreno viene da dove il clima colloca il bioma, come per quelli del gioco. Un `id` di 1.12.2 viene letto e ignorato.

### Clima

*biomi*

| Chiave        | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                                                                                                                                           |
| ------------- | ------------ | ------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | no           | decimale           | `0.5`       | Sotto 0.15 nevica, sopra 1.0 fa caldo da deserto                                                                                                                                                                  |
| `rainfall`    | no           | decimale, da 0 a 1 | `0.5`       | Quanto è umido                                                                                                                                                                                                    |
| `rain`        | no           | booleano           | `true`      | Se il meteo si verifica del tutto. `true`: si verifica. `false`: non si verifica affatto                                                                                                                          |
| `snow`        | no           | booleano           | `false`     | Se la pioggia cade come neve. `true`: la neve cade solo dove la temperatura è sotto 0.15, e questo non cambia la temperatura, quindi un bioma più caldo piove comunque. `false`: la pioggia resta pioggia ovunque |

### Terreno e colori

*biomi*

| Chiave         | Obbligatorio | Valore                | Predefinito             | Cosa fa                                                                                                                                    |
| -------------- | ------------ | --------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `topBlock`     | no           | nome del blocco       | erba                    | Il blocco in superficie                                                                                                                    |
| `fillerBlock`  | no           | nome del blocco       | terra                   | Subito sotto la superficie                                                                                                                 |
| `stoneBlock`   | no           | nome del blocco       | pietra                  | La massa del terreno                                                                                                                       |
| `skyStone`     | no           | nome del blocco       | quello del mondo        | Il blocco della terra nel cielo in questo bioma, al posto di `skyStone` del mondo. Usato solo quando `skyStone` del mondo nomina un blocco |
| `skyIslands`   | no           | numero, da -1.0 a 1.0 | quello del mondo        | Con quanta facilità la terra nel cielo di questo bioma si raccoglie in isole, al posto di `skyIslands` del mondo                           |
| `skyThickness` | no           | numero, da 0.0 a 8.0  | quello del mondo        | Quanto sono solide le isole nel cielo di questo bioma, al posto di `skyThickness` del mondo                                                |
| `waterColor`   | no           | colore esadecimale    | `FFFFFF`                | Tinta dell'acqua                                                                                                                           |
| `grassColor`   | no           | colore esadecimale    | dal clima               | Tinta dell'erba, al posto del colore che darebbero temperatura e precipitazioni                                                            |
| `foliageColor` | no           | colore esadecimale    | dal clima               | Tinta delle foglie, allo stesso modo                                                                                                       |
| `snowColor`    | no           | colore esadecimale    | quello della dimensione | Tinta della neve sul terreno, al posto di `snowColor` della dimensione                                                                     |

### Decorazioni e spawn

*biomi*

| Chiave              | Obbligatorio | Valore                                                                                                               | Predefinito              | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------- | ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | no           | oggetto JSON                                                                                                         | quello del bioma di base | Conteggi per chunk, che cambiano ciò che il bioma di base già piazza. I nomi che legge sono `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` e `waterlily`, più gli interruttori `falls` (laghi e sorgenti), `pumpkins`, `desertwells`, `ice` (spuntoni e chiazze di ghiaccio), `fossils` e `rocks` (rocce della foresta), dove qualsiasi valore sopra zero mantiene la frequenza propria del bioma di base e zero o meno toglie la feature, ed `extratreechance`, una probabilità percentuale di un albero in più, dove `0` toglie anche l'albero extra che il bioma di base estrae. Un conteggio su un tipo che il bioma di base non piazza non aggiunge nulla; per quello scrivi una voce di worldgen. Qualsiasi altro nome viene segnalato nel log e ignorato |
| `spawns`            | no           | elenco di oggetti JSON                                                                                               | elenco vanilla           | Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `keepDefaultSpawns` | no           | booleano                                                                                                             | `false`                  | `true`: mantiene l'elenco vanilla accanto al tuo. `false`: vale solo il tuo elenco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `spawnChance`       | no           | decimale, sotto 1                                                                                                    | `0.1`                    | Quanto è probabile che venga piazzata un'altra mandria quando la terra viene creata per la prima volta. Il gioco continua a tirare finché ha successo, quindi con 1 non si ferma mai e riempie il mondo finché non finisce lo spazio. Qualsiasi valore pari o superiore a 0.99 viene rifiutato e si usa 0.99                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `spawnRates`        | no           | oggetto JSON con `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` e un moltiplicatore per ciascuno | nessuno                  | Con che frequenza compaiono qui i mob ostili, al posto delle impostazioni globali. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

Una voce di spawn accetta `entity` (obbligatorio), `type` (`creature`, uno tra `monster`, `creature`, `ambient` o `water`, con i trattini bassi di un nome come `water_creature` facoltativi), `weight` (`10`), `min` (`1`) e `max` (`min`).

`spawnRates` riguarda solo i mob ostili e nient'altro. Accetta quattro chiavi e nessun'altra: `surfaceDay` e `surfaceNight` per dove si vede il cielo, `undergroundDay` e `undergroundNight` per dove non si vede. Ognuna è un moltiplicatore della frequenza con cui un mob ostile può comparire: `1` è la frequenza normale, `0` li ferma del tutto, sotto 1 scarta una parte dei tentativi e sopra 1 lascia passare tentativi che il gioco avrebbe altrimenti rifiutato, quindi `2` ne dà il doppio. Una chiave omessa significa che il bioma non decide, e si usa invece l'impostazione globale per quel momento e quel luogo. Qualsiasi altra cosa scritta qui non è una chiave e viene ignorata, quindi una frequenza con il nome di un tipo di creatura non fa assolutamente nulla.

### Modificare un bioma esistente

*biomi*

Un file di bioma con il nome di un bioma che esiste già, come `minecraft/biomes/plains.json` per `minecraft:plains`, non definisce un bioma nuovo. Modifica quello esistente. Ogni bioma esistente si può modificare, anche quello di un'altra mod. Un file con il nome di un bioma di `minecraft` o di una mod caricata che non esiste viene scritto nel log e ignorato.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Chiave       | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                                                                                                                                                                                       |
| ------------ | ------------ | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | no           | elenco di oggetti | nessuno     | Voci aggiunte alle liste di spawn del bioma. Ciò che il bioma già fa spawnare resta, e `keepDefaultSpawns` qui non ha effetto. Una voce finisce nella categoria della sua entità, qualunque cosa dica `type`                                                  |
| `decoration` | no           | oggetto           | invariato   | Solo `trees` si applica, e solo come `0`, che rimuove le caratteristiche degli alberi del bioma. Ogni altro conteggio qui non ha effetto e viene scritto nel log e ignorato. `pumpkins`, `desertwells`, `ice`, `fossils` e `rocks` servono per un bioma nuovo |

Ogni altra chiave serve per un bioma nuovo e qui viene scritta nel log e ignorata.

### Dove si genera

*biomi*

| Chiave        | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                  |
| ------------- | ------------ | --------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | no           | oggetto JSON                            | nessuno     | Dove si genera. Vedi sotto                                                                                                                                                               |
| `villageType` | no           | `oak`, `sandstone`, `acacia` o `spruce` | nessuno     | Di cosa è costruito un villaggio che sorge qui: il villaggio delle pianure, del deserto, della savana o della taiga. Vuoto costruisce quello delle pianure, come farebbe senza la chiave |

| Chiave        | Obbligatorio | Valore                                     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                           |
| ------------- | ------------ | ------------------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | no           | `icy`, `cool`, `medium`, `warm` o `desert` | nessuno     | A quale fascia climatica si unisce, le stesse cinque in cui vengono distribuiti i biomi dell'overworld. Se omessa, lasciata a un `weight` di 0 o se nomina un clima non elencato qui, il bioma è registrato ma non viene mai piazzato, a meno che non lo richiedano i `roles` di un modello, il `biome` di una dimensione o una fascia di altezza |
| `weight`      | no           | intero                                     | `10`        | Con che frequenza viene scelto rispetto ai vicini in quella fascia                                                                                                                                                                                                                                                                                |
| `villages`    | no           | booleano                                   | `false`     | `true`: i villaggi possono generarsi. `false`: non si generano                                                                                                                                                                                                                                                                                    |
| `strongholds` | no           | booleano                                   | `false`     | `true`: le fortezze possono generarsi. `false`: non si generano                                                                                                                                                                                                                                                                                   |
| `playerSpawn` | no           | booleano                                   | `false`     | `true`: il punto di spawn del mondo può essere piazzato qui. `false`: non può                                                                                                                                                                                                                                                                     |

### Fasce di altezza

*biomi*

| Chiave      | Obbligatorio | Valore                  | Predefinito | Cosa fa                                                                                                                                                                                                                                        |
| ----------- | ------------ | ----------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | no           | intero                  | nessuno     | La y più bassa su cui questo bioma subentra come bioma 3D. Impostare una delle due altezze trasforma il bioma in una fascia: la colonna mantiene il proprio bioma fuori da essa, e dentro ogni cella di 4 per 4 per 4 del mondo riporta questo |
| `maxHeight` | no           | intero                  | nessuno     | La y più alta di quella fascia                                                                                                                                                                                                                 |
| `replaces`  | no           | elenco di nomi di biomi | ogni bioma  | Limita la fascia alle colonne il cui bioma è nominato qui, così una fascia alpina può stare sopra le montagne e nient'altro. Il bioma della colonna è quello alla sua superficie. Senza `minHeight` o `maxHeight` non fa nulla                 |

### Crateri

*biomi*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Un oggetto `craters` scava conche rotonde nel terreno ovunque si trovi questo bioma, come la Luna è piena di crateri. Senza di esso il bioma non ne ha. I crateri fanno parte del terreno così come viene generato la prima volta, sono collocati a partire dal seed del mondo, e il terreno che esiste già mantiene ciò che aveva. Un cratere è intero o assente, mai tagliato al confine di un chunk: se se ne formi uno vicino a un villaggio si decide la prima volta che viene generato uno dei suoi chunk e viene conservato nel salvataggio, così ogni chunk successivo si adegua, anche dopo un riavvio. Funzionano in ogni dimensione in cui compare il bioma, che sia una dimensione di tipo overworld, il Nether, l'End o un mondo piatto, sia nelle dimensioni proprie di un pack sia in quelle di vanilla, e non richiedono nessun'altra mod.

Il bioma al centro di un cratere decide se si forma e quanto è grande, quindi un cratere vicino al bordo del bioma si spinge un poco nel bioma accanto. La conca è scavata dalla superficie del terreno verso il basso, più profonda al centro e con una salita ripida fino al bordo, poi il passaggio di superficie del terreno ripassa sul fondo, che così riceve l'erba, la sabbia o la pietra che il bioma vi stende. Una dimensione piatta non ne stende, quindi lì il fondo è lo strato sottostante. Sott'acqua o sotto la lava la conca si riempie di quel liquido. Un cratere non scava mai attraverso l'ultimo blocco solido di una colonna.

Un cratere non si forma mai entro 12 blocchi da un villaggio, dai suoi edifici, dalle vie della città, dai lotti e dai collegamenti ferroviari, compresi quelli che deve ancora posare, né da una [mappa delle strutture](07-generating-the-world.md#mappe-delle-strutture), così che stiano sul terreno per cui sono stati pianificati.

| Chiave      | Obbligatorio | Valore                 | Predefinito | Cosa fa                                                                                              |
| ----------- | ------------ | ---------------------- | ----------- | ---------------------------------------------------------------------------------------------------- |
| `chance`    | no           | decimale, da `0` a `1` | `0.1`       | Quanto è probabile che ogni chunk contenga il centro di un cratere. `0` disattiva i crateri          |
| `minRadius` | no           | intero, da `2` a `64`  | `8`         | Il raggio minimo di un cratere, in blocchi                                                           |
| `maxRadius` | no           | intero, da `2` a `64`  | `16`        | Il massimo, mai sotto `minRadius`. Ogni cratere sceglie il proprio raggio in modo uniforme fra i due |
| `depth`     | no           | intero, da `1` a `32`  | `6`         | Quanti blocchi è profondo il centro della conca. Verso il bordo diventa meno profonda                |

### Temperatura in base all'altezza

*biomi*

**Temperatura in base all'altezza.** Un bioma si raffredda salendo, ed è ciò che mette la neve sulle cime delle montagne e ferma la pioggia sopra una certa quota. Tre chiavi `terrain` spostano quella curva, il che conta in una dimensione il cui terreno sta molto sopra o sotto l'altezza che il gioco presume. Se non impostate, resta la curva del gioco, quindi un pack che le lascia stare non cambia nulla.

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

| Chiave                         | Valore   | Predefinito | Cosa fa                                                                                                                                                                                |
| ------------------------------ | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | intero   | `80`        | L'altezza da cui si misura la curva. A questa quota o sotto, un bioma riporta la propria `temperature` invariata                                                                       |
| `biomeTemperatureHeightFactor` | decimale | `-0.00125`  | Di quanto si muove la temperatura per blocco sopra quell'altezza, i 0.05 su 40 blocchi del gioco. Negativo raffredda con l'altitudine, positivo riscalda                               |
| `biomeTemperatureScaleMaxY`    | intero   | nessuno     | L'altezza a cui la curva si ferma, così un mondo più alto di quello del gioco non continua a raffreddarsi fino al soffitto. Se non impostata, la curva arriva fino alla cima del mondo |

## Dimensioni

*il mondo*

`<namespace>/dimensions/*.json`

Il percorso del file è l'id della dimensione, quindi `mypack/dimensions/verdant.json` è `mypack:verdant`, che è ciò che nominano un portale, un varco, un file di regole di gioco e `/execute in`. Su questa versione non c'è nessun id numerico, e un `id` o `suffix` di 1.12.2 viene letto e ignorato.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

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

### Livello principale

*dimensioni*

| Chiave       | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                |
| ------------ | ------------ | --------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------- |
| `inherits`   | no           | nome del file                           | nessuno     | Parte da un altro file di dimensione, poi sovrascrive ciò che cambia                                                   |
| `gameRules`  | no           | oggetto JSON                            | nessuno     | Regole che valgono solo qui                                                                                            |
| `darkDamage` | no           | oggetto JSON                            | nessuno     | Danneggia i giocatori che stanno al buio. Vedi [Danno da buio](#danno-da-buio)                                         |
| `portal`     | no           | oggetto JSON                            | nessuno     | Un telaio che apre questa dimensione. Vedi [Aprire una dimensione con un telaio](#aprire-una-dimensione-con-un-telaio) |
| `skyEvents`  | no           | array di oggetti                        | nessuno     | Stelle cadenti e meteoriti. Vedi [Eventi del cielo](#eventi-del-cielo)                                                 |
| `requires`   | no           | elenco di id di mod o namespace di pack | nessuno     | Il file viene saltato a meno che tutti siano presenti                                                                  |

Su questa versione una dimensione è una voce di data pack: il tipo di dimensione e le impostazioni del rumore vengono scritti per te sotto il namespace del pack, così un client vanilla ne viene informato quando si connette e ci viaggia come in qualsiasi altra. La dimensione tiene una propria cartella di salvataggio sotto il mondo, col nome del suo id, e viene caricata finché qualcuno è al suo interno, o finché un `forceload` tiene un chunk.

### Dimensioni esistenti

*dimensioni*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Un file in `minecraft/dimensions/overworld.json`, `the_nether.json` o `the_end.json`, oppure all'id di una dimensione che aggiunge un'altra mod o un altro data pack, come `othermod/dimensions/caverns.json`, modifica quella dimensione invece di aggiungerne una. Ogni chiave che il file scrive vi si applica, e ogni chiave che omette mantiene il comportamento proprio della dimensione, così i suoi dati di livello e i suoi chunk restano come sono e un salvataggio esistente continua a caricarsi.

`terrain.type` cambia il generatore, quindi i chunk generati da quel momento vengono da lui, e `generatorOptions`, `structures` e il blocco `biomes` si applicano insieme; senza `terrain.type` quelle chiavi vengono omesse e il log lo dice, dato che su questa versione i biomi di una dimensione appartengono al suo generatore. Le chiavi che il tipo di dimensione contiene, come `hasSkyLight` o `ambientLight`, vengono scritte nel tipo proprio della dimensione. Una dimensione di una mod che usa uno dei tipi condivisi del gioco, o scrive il proprio tipo inline, mantiene il proprio tipo com'è, e il log lo dice. La riga `dimensions.existing` del riepilogo elenca ogni file applicato così.

Un `sun` o `moon` che imposta soltanto una `texture` sostituisce l'immagine nel cielo proprio della dimensione, e la luna mantiene le sue fasi. Impostare `bodies`, `stars`, `sun.size` o `moon.size` sostituisce l'intero cielo con [quello di RDPL](#il-renderer-del-cielo).

### Il blocco `terrain`

*dimensioni*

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

| Chiave             | Obbligatorio | Valore                                               | Predefinito       | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | ------------ | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | no           | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Quale generatore del gioco lo costruisce, con le sue impostazioni del rumore copiate e modificate dalle chiavi qui sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `minHeight`        | no           | intero, multiplo di 16                               | quello del tipo   | Il fondo della dimensione. Più basso di quello del tipo crea un mondo profondo sotto il terreno, vedi [Il mondo profondo](#il-mondo-profondo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxHeight`        | no           | intero, multiplo di 16                               | quello del tipo   | Il blocco sopra la sua cima                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `generatorOptions` | no           | oggetto JSON, testo o elenco                         | nessuno           | Per `overworld` e gli altri un oggetto JSON, o il testo di uno come lo scriveva 1.12.2, con `seaLevel`, `useLavaOceans`, `oceanFluid` (qualsiasi id di fluido, come `minecraft:lava` o un fluido di un pack come `mypack:molten_ruby`, il cui blocco è il riempimento di oceani e fiumi sotto il livello del mare; ha la precedenza su `useLavaOceans`, e un fluido non caricato viene scritto nel log e decide `useLavaOceans`), e `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` e `useMansions` impostati su false per escluderli da questa dimensione, e le chiavi della forma del terreno `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` e `biomeScaleOffset`, che modellano la terra di questa dimensione come descrivono le impostazioni dell'overworld. Le chiavi dei minerali, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` e `<ore>MaxHeight` per coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite e andesite e `lapisSize`, `lapisCount`, `lapisCenterHeight` e `lapisSpread`, e `dungeonChance`, `lavaLakeChance`, `waterLakeChance` e `useWaterLakes` piazzano i minerali, i dungeon e i laghi di questa dimensione come descrivono le impostazioni dell'overworld, solo in questa dimensione; `biomeSize` e `riverSize` valgono per tutto il mondo e si leggono solo dalle impostazioni dell'overworld. Per `flat` gli strati, dal basso verso l'alto, come `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, che è anche il terreno predefinito, oppure il testo superpiatto di 1.12.2, il cui numero di bioma imposta il bioma e i cui nomi `decoration`, `lava_lake` e di strutture vengono letti come li legge `generatorOptions` dell'overworld |
| `structures`       | no           | booleano                                             | `true`            | Se le strutture vanilla si generano. `true`: si generano. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `fillBlock`        | no           | id di blocco                                         | `minecraft:stone` | Per `cave`, la roccia di cui è fatto il mondo. I minerali vanilla sostituiscono solo la pietra, quindi un altro blocco non ne riceve nessuno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seaLevel`         | no           | intero, da 0 a 255                                   | `32`              | Per `cave`, ogni spazio aperto sotto questo livello è mare. `0` non lascia mare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `seaFluid`         | no           | id di fluido                                         | `minecraft:water` | Per `cave`, il fluido di cui è fatto il mare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `dungeonAttempts`  | no           | intero, 0 o più                                      | `0`               | Per `cave`, quante volte per chunk si tenta un dungeon vanilla. La maggior parte dei tentativi non trova spazio e non piazza nulla; l'overworld ne tenta `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

`cave` costruisce un mondo chiuso alto 256 blocchi: la bedrock chiude il pavimento e il soffitto, ciascuno spesso da uno a cinque blocchi a caso, e tutto ciò che sta in mezzo è `fillBlock`, aperto dalle caverne e dai tunnel propri di RDPL. `generatorOptions` non fa nulla per esso. Sulle versioni moderne di questa linea non hanno effetto nemmeno `minHeight` e `maxHeight`. Con `structures` impostato su `true`, le miniere attraversano la roccia.

### Il blocco `biomes`

*dimensioni*

| Chiave      | Obbligatorio  | Valore                                                       | Predefinito        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------- | ------------- | ------------------------------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | no            | `inherit`, `single`, `list`                                  | `inherit`          | `inherit` usa la mappa dei biomi propria dell'overworld qualunque sia il tipo di terreno, così una dimensione `nether` o `end` ottiene i biomi dell'overworld sul proprio terreno; `single` usa un solo bioma ovunque, `list` distribuisce nella dimensione i biomi di `biomeList` su ogni tipo di terreno, `flat`, `nether` e `end` compresi. Altrimenti una dimensione `flat` contiene un solo bioma, quello di `single` o quello del suo testo superpiatto                                                                   |
| `biome`     | con `single`  | nome del bioma                                               | `minecraft:plains` | Quale bioma è                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `biomeList` | quando `list` | elenco di nomi di biomi o oggetti JSON `{"biome", "weight"}` | nessuno            | Gli unici biomi che usa `list`. Ogni regione è larga circa 256 blocchi con bordi arrotondati e irregolari, e prende a caso uno dei biomi elencati in base al seed del mondo, in proporzione al suo `weight` (10 per un nome semplice, come per la definizione di un bioma), quindi pesi uguali rendono ogni bioma comune quanto il successivo; uno qualsiasi può confinare con un altro. Un nome che non è un bioma registrato viene segnalato nel log e scartato; se non ne resta nessuno la dimensione usa `minecraft:plains` |

### Il blocco `sky`

*dimensioni*

| Chiave             | Obbligatorio | Valore                        | Predefinito | Cosa fa                                                                                                                                                                                                                                                                   |
| ------------------ | ------------ | ----------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | no           | booleano                      | `true`      | `true`: la luce del giorno la raggiunge. `false`: non la raggiunge                                                                                                                                                                                                        |
| `surfaceWorld`     | no           | booleano                      | `true`      | `true`: mappe e bussole si comportano come nell'overworld. `false`: non lo fanno                                                                                                                                                                                          |
| `respawn`          | no           | booleano                      | `true`      | `true`: i giocatori rinascono qui. `false`: non rinascono qui                                                                                                                                                                                                             |
| `respawnDimension` | no           | id di dimensione              | nessuno     | Dove rinascono invece                                                                                                                                                                                                                                                     |
| `spawning`         | no           | booleano                      | `true`      | `true`: i mob compaiono. `false` ferma ogni spawn, generatori di mostri compresi, qualunque cosa dica il gruppo `spawning`                                                                                                                                                |
| `nether`           | no           | booleano                      | `false`     | `true`: trattata come il Nether per portali e soffitti. `false`: non lo è                                                                                                                                                                                                 |
| `beds`             | no           | booleano                      | `true`      | `true`: i letti funzionano normalmente. `false`: i letti esplodono                                                                                                                                                                                                        |
| `waterVaporizes`   | no           | booleano                      | `false`     | `true`: l'acqua piazzata evapora: secchi e distributori producono vapore invece di acqua, il ghiaccio rotto o sciolto non lascia nulla e la lava scorre come nel Nether. L'acqua già presente nel mondo o creata dal terreno resta. `false`: l'acqua piazzata non evapora |
| `cloudHeight`      | no           | intero                        | `128`       | Dove stanno le nuvole. Un'impostazione `cloudHeight` che nomina questa dimensione, o una semplice, ha la precedenza                                                                                                                                                       |
| `cloudColor`       | no           | colore esadecimale            | nessuno     | Tinta delle nuvole                                                                                                                                                                                                                                                        |
| `cloudSpeed`       | no           | decimale                      | `1.0`       | Quanto veloci scorrono le nuvole. `0` le tiene ferme, un valore negativo le inverte                                                                                                                                                                                       |
| `cloudLayers`      | no           | elenco di oggetti JSON        | nessuno     | Più strati di nuvole. Vedi [Nebbia, luce, nuvole e calore](#nebbia-luce-nuvole-e-calore)                                                                                                                                                                                  |
| `groundLevel`      | no           | intero                        | `63`        | Il livello del mare, usato per l'orizzonte, per le ricerche dello spawn e per dove atterra un arrivo da un varco o una caduta sul vuoto                                                                                                                                   |
| `movementFactor`   | no           | decimale                      | `1.0`       | Rapporto di distanza con l'overworld. Il Nether usa 8                                                                                                                                                                                                                     |
| `fogColor`         | no           | colore esadecimale o `sample` | nessuno     | Tinta della nebbia a mezzogiorno. Di notte si scurisce come la nebbia vanilla. `sample` fonde il cielo con il terreno attorno al giocatore                                                                                                                                |
| `showFog`          | no           | booleano                      | `false`     | `true`: nebbia fitta, come nel Nether. `false`: non c'è nebbia fitta                                                                                                                                                                                                      |
| `fogDensity`       | no           | decimale, da 0 a 1            | `0.0`       | Quanto è fitta la nebbia. `0` mantiene la distanza vanilla, `1` la chiude a 8 blocchi                                                                                                                                                                                     |
| `fogGroundWeight`  | no           | decimale, da 0 a 1            | `0.5`       | Con `fogColor: sample`, quanto conta il terreno rispetto al cielo                                                                                                                                                                                                         |
| `skyColor`         | no           | colore esadecimale            | nessuno     | Tinta del cielo a mezzogiorno. Di notte si scurisce e con pioggia e temporale si fa grigia come il cielo vanilla                                                                                                                                                          |
| `fixedTime`        | no           | intero, tick                  | nessuno     | Blocca l'ora del giorno                                                                                                                                                                                                                                                   |
| `sunriseColors`    | no           | booleano                      | `true`      | `true`: alba e tramonto sono colorati. `false`: non lo sono                                                                                                                                                                                                               |
| `ambientLight`     | no           | decimale, da 0 a 1            | `0.0`       | Luce minima ovunque                                                                                                                                                                                                                                                       |
| `darkness`         | no           | oggetto JSON                  | nessuno     | Toglie la luce minima, così i luoghi non illuminati diventano neri. Vedi [Buio totale](#buio-totale)                                                                                                                                                                      |
| `nightVisionColor` | no           | colore esadecimale            | nessuno     | Mentre il giocatore ha Visione notturna, cielo e nebbia prendono questo colore, sfumando man mano che l'effetto finisce. Disegnato solo sul client                                                                                                                        |
| `nightVisionFog`   | no           | booleano                      | `true`      | `true`: `nightVisionColor` colora la nebbia oltre al cielo. `false`: solo il cielo la prende, e la nebbia si schiarisce con Visione notturna come nel vanilla. Disegnato solo sul client                                                                                  |
| `lightSkyColor`    | no           | colore esadecimale            | nessuno     | Tinta della luce del giorno su blocchi e mob                                                                                                                                                                                                                              |
| `lightBlockColor`  | no           | colore esadecimale            | nessuno     | Tinta della luce delle torce e delle altre luci dei blocchi                                                                                                                                                                                                               |
| `skyFactor`        | no           | decimale, da 0 a 1            | `1.0`       | Quanto appare luminosa la luce del giorno. Disegnato solo sul client, quindi lo spawn dei mob non cambia                                                                                                                                                                  |
| `starBrightness`   | no           | decimale, da 0 a 1            | nessuno     | Quanto sono luminose le stelle                                                                                                                                                                                                                                            |
| `sunBrightness`    | no           | decimale, da 0 a 1            | `1.0`       | Quanto è luminoso il sole disegnato                                                                                                                                                                                                                                       |
| `moonBrightness`   | no           | decimale, da 0 a 1            | `1.0`       | Quanto è luminosa la luna disegnata, e con `bodies` ogni corpo che non imposta un proprio `brightness`                                                                                                                                                                    |
| `heat`             | no           | oggetto JSON                  | nessuno     | Un'ondulazione di calore sulla vista. Vedi [Nebbia, luce, nuvole e calore](#nebbia-luce-nuvole-e-calore)                                                                                                                                                                  |
| `renderSky`        | no           | booleano                      | `true`      | `true`: il cielo, il sole, la luna e le stelle vengono disegnati. `false`: nulla li disegna, e resta solo il colore della nebbia                                                                                                                                          |
| `renderClouds`     | no           | booleano                      | `true`      | `true`: vengono disegnate le nuvole. `false`: non ne viene disegnata nessuna                                                                                                                                                                                              |
| `renderWeather`    | no           | booleano                      | `true`      | `true`: pioggia e neve vengono disegnate. `false`: non viene disegnata né pioggia né neve                                                                                                                                                                                 |
| `sun`              | no           | oggetto JSON                  | nessuno     | Un sole tutto tuo. Vedi [Il renderer del cielo](#il-renderer-del-cielo)                                                                                                                                                                                                   |
| `bodies`           | no           | elenco di oggetti JSON        | nessuno     | Pianeti e lune appesi nel cielo. Vedi [Il renderer del cielo](#il-renderer-del-cielo)                                                                                                                                                                                     |
| `stars`            | no           | oggetto JSON                  | nessuno     | Un campo di stelle tutto tuo. Vedi [Il renderer del cielo](#il-renderer-del-cielo)                                                                                                                                                                                        |

### Il renderer del cielo

*dimensioni*

Impostare uno qualsiasi tra `sun`, `moon`, `bodies` o `stars` sostituisce il cielo vanilla con quello di RDPL, che disegna la stessa cupola, lo stesso bagliore dell'alba e lo stesso vuoto della versione vanilla, ma prende dal pack il sole, gli altri corpi e le stelle. Viene disegnato solo sul client, e un server dedicato non lo carica mai. `renderSky: false` vince comunque e non disegna nulla, e `renderClouds: false` è il modo per ottenere un cielo senza nuvole.

Senza `bodies` restano la luna vanilla e le sue fasi. Con `bodies`, l'elenco comprende tutto tranne il sole, quindi un elenco vuoto è un cielo senza luna.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` tinge il sole e `sun.auraColor` stende attorno a esso un bagliore morbido, una foschia solare. Entrambi si attenuano con la pioggia e con `sunBrightness`, come il sole. Funzionano sia nel cielo vanilla di una [dimensione esistente](#dimensioni-esistenti) sia in quello di RDPL, e una [finestra temporale](#il-blocco-time) può cambiarli per una parte del giorno. Un corpo pensato come stella riceve lo stesso bagliore e le stesse linee del sole.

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

`tilt`, `roll` e `spin` ruotano il sole, la luna e i corpi. `tilt` sposta il sole o la luna fuori dal loro percorso, come `bodies[].tilt` fa con un corpo. `roll` ruota l'immagine attorno al suo centro e `spin` continua a ruotarla, così l'immagine percorre la sua traiettoria con quell'angolo. `spin` conta i tick di gioco, 20 al secondo, quindi dormire e `/time` non lo fanno saltare. Le stelle restano nascoste dietro un'immagine ruotata. Le chiavi della luna sono ignorate quando è dato `bodies`.

Un corpo o il sole può attendere la ricerca. Dagli `gate`, il nome di un [varco](#varchi), e resta fuori dal cielo del giocatore finché quel varco non è aperto per lui. Il varco non richiede `dimension`. Un elenco dato da un ambiente sostituisce quello della dimensione, varchi compresi.

| Chiave                 | Obbligatorio | Valore                           | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                |
| ---------------------- | ------------ | -------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | no           | percorso della texture           | il sole vanilla  | L'immagine del sole                                                                                                                                                                                                                                                                                                    |
| `sun.size`             | no           | decimale                         | `30`             | Metà della larghezza del sole a una distanza di 100. `0` lo nasconde                                                                                                                                                                                                                                                   |
| `sun.color`            | no           | colore esadecimale               | bianco           | Tinta del sole                                                                                                                                                                                                                                                                                                         |
| `sun.gate`             | no           | nome del varco                   | nessuno          | Nasconde il sole a ogni giocatore finché questo varco non è aperto per lui. Un nome che nessun varco ha mostra il sole e registra un errore                                                                                                                                                                            |
| `sun.auraColor`        | no           | colore esadecimale               | nessuno          | Colore del bagliore attorno al sole. Senza, non c'è alcun bagliore                                                                                                                                                                                                                                                     |
| `sun.auraSize`         | no           | decimale                         | `1.5`            | Raggio del bagliore come multiplo della metà della larghezza del sole, quindi `8` lo rende otto volte più largo del sole. `0` nasconde il bagliore                                                                                                                                                                     |
| `sun.auraHorizon`      | no           | decimale, gradi                  | `0`              | `0` tiene il bagliore a piena forza tutto il giorno. Sopra `0` si attenua con l'altezza del sole: pieno all'orizzonte, sparisce a quel numero di gradi sopra di esso                                                                                                                                                   |
| `sun.lineCount`        | no           | intero, 0 a 64                   | `0`              | Numero di linee sottili che si irradiano dal sole, distribuite in modo uniforme a partire dal punto medio dei suoi bordi. Con `8` ne esce una da ogni angolo e da ogni punto medio dei bordi. `0` non ne disegna nessuna                                                                                               |
| `sun.lineStart`        | no           | decimale, 0 a 1000               | `0.25`           | Dove iniziano le linee, come multiplo di `sun.size`, misurato fino al bordo del quadrato. `0.25` è il bordo visibile della texture del sole vanilla, `1` il bordo completo del quad della texture                                                                                                                      |
| `sun.lineLength`       | no           | decimale, 0 a 1000               | `3`              | Quanto si estende ogni linea oltre il suo inizio, come multiplo di `sun.size`. La linea sfuma fino a sparire alla fine. Le linee seguono l'inclinazione e la rotazione del sole e sfumano con la pioggia, ma non all'orizzonte: le linee lunghe possono quindi alzarsi sopra l'orizzonte mentre il sole è appena sotto |
| `sun.lineWidth`        | no           | decimale, 0 a 10                 | `0.02`           | Larghezza piena della linea come frazione di `sun.size`                                                                                                                                                                                                                                                                |
| `sun.lineColor`        | no           | colore esadecimale               | `#40C0C0C0`      | Colore delle linee. Con 8 cifre è ARGB, con 6 cifre è completamente opaco. L'alfa determina l'intensità all'inizio della linea                                                                                                                                                                                         |
| `sun.tilt`             | no           | decimale, gradi                  | `0`              | Di quanto il sole si trova fuori dal suo percorso, a nord o a sud, come `bodies[].tilt` per un corpo                                                                                                                                                                                                                   |
| `sun.roll`             | no           | decimale, gradi                  | `0`              | Ruota l'immagine del sole attorno al proprio centro, in senso orario                                                                                                                                                                                                                                                   |
| `sun.spin`             | no           | decimale, gradi al secondo       | `0`              | Continua a far girare l'immagine, si somma a `roll`. Un valore negativo la fa girare al contrario                                                                                                                                                                                                                      |
| `sun.flip`             | no           | `horizontal`, `vertical`, `both` | nessuno          | Specchia l'immagine da sinistra a destra, dall'alto in basso o entrambi. Maiuscole e minuscole sono indifferenti. Un valore sconosciuto viene scritto nel log e lascia l'immagine intatta                                                                                                                              |
| `moon.texture`         | no           | percorso della texture           | la luna vanilla  | Una tavola delle otto fasi della luna, quattro in orizzontale e due in verticale. Senza, viene disegnata la luna vanilla                                                                                                                                                                                               |
| `moon.size`            | no           | decimale                         | `20`             | Metà della larghezza della luna a una distanza di 100. `0` la nasconde. Omesso con `bodies`                                                                                                                                                                                                                            |
| `moon.tilt`            | no           | decimale, gradi                  | `0`              | Di quanto la luna vanilla si trova fuori dal suo percorso, come `sun.tilt`. Ignorato con `bodies`                                                                                                                                                                                                                      |
| `moon.roll`            | no           | decimale, gradi                  | `0`              | Ruota l'immagine della luna attorno al proprio centro, in senso orario. Ignorato con `bodies`                                                                                                                                                                                                                          |
| `moon.spin`            | no           | decimale, gradi al secondo       | `0`              | Continua a far girare l'immagine della luna, come `sun.spin`. Ignorato con `bodies`                                                                                                                                                                                                                                    |
| `moon.flip`            | no           | `horizontal`, `vertical`, `both` | nessuno          | Specchia l'immagine da sinistra a destra, dall'alto in basso o entrambi. Maiuscole e minuscole sono indifferenti. Un valore sconosciuto viene scritto nel log e lascia l'immagine intatta. Ignorato con `bodies`                                                                                                       |
| `bodies[].texture`     | sì           | percorso della texture           |                  | L'immagine del corpo                                                                                                                                                                                                                                                                                                   |
| `bodies[].size`        | no           | decimale                         | `20`             | Metà della sua larghezza a una distanza di 100. La luna vanilla è `20`                                                                                                                                                                                                                                                 |
| `bodies[].angle`       | no           | decimale, gradi                  | `180`            | A che distanza lungo il percorso del sole si trova dietro il sole. `180` è dove sta la luna vanilla. Con `followsTime` su `false` si misura dallo zenit, quindi `0` è lo zenit e `90` l'orizzonte                                                                                                                      |
| `bodies[].tilt`        | no           | decimale, gradi                  | `0`              | Quanto sta fuori dal percorso del sole, a nord o a sud                                                                                                                                                                                                                                                                 |
| `bodies[].followsTime` | no           | booleano                         | `true`           | `true`: gira con il sole. `false`: resta fermo nel cielo invece di farlo                                                                                                                                                                                                                                               |
| `bodies[].gate`        | no           | nome di varco                    | nessuno          | Nasconde il corpo a ogni giocatore finché questo varco non è aperto per lui. Un nome che nessun varco ha mostra il corpo e registra un errore                                                                                                                                                                          |
| `bodies[].roll`        | no           | decimale, gradi                  | `0`              | Ruota la sua immagine attorno al proprio centro, in senso orario. Un anello di `body` resta com'è                                                                                                                                                                                                                      |
| `bodies[].spin`        | no           | decimale, gradi al secondo       | `0`              | Continua a far girare l'immagine, si somma a `roll`. Un valore negativo la fa girare al contrario                                                                                                                                                                                                                      |
| `bodies[].flip`        | no           | `horizontal`, `vertical`, `both` | nessuno          | Specchia l'immagine da sinistra a destra, dall'alto in basso o entrambi. Maiuscole e minuscole sono indifferenti. Un valore sconosciuto viene scritto nel log e lascia l'immagine intatta                                                                                                                              |
| `bodies[].brightness`  | no           | decimale, 0 a 1                  | `moonBrightness` | Quanto è luminoso questo corpo quando viene disegnato, al posto di `moonBrightness` e non moltiplicato per esso. Se omesso, il corpo usa `moonBrightness`                                                                                                                                                              |
| `bodies[].auraColor`   | no           | colore esadecimale               | nessuno          | Colore di un bagliore attorno al corpo, come [`sun.auraColor`](#il-renderer-del-cielo). Senza di esso non c'è bagliore                                                                                                                                                                                                 |
| `bodies[].auraSize`    | no           | decimale                         | `1.5`            | Raggio del bagliore come multiplo di `bodies[].size`, come `sun.auraSize`. `0` lo nasconde. Senza `bodies[].auraColor` non ha effetto                                                                                                                                                                                  |
| `bodies[].auraHorizon` | no           | decimale, gradi                  | `0`              | Se impostato, il bagliore sfuma con l'altezza del corpo, come `sun.auraHorizon`. `0` mantiene il bagliore costante                                                                                                                                                                                                     |
| `bodies[].lineCount`   | no           | intero, 0 a 64                   | `0`              | Numero di linee sottili che si irradiano dal corpo, come `sun.lineCount`. `0` non ne disegna nessuna                                                                                                                                                                                                                   |
| `bodies[].lineStart`   | no           | decimale, 0 a 1000               | `0.25`           | Dove iniziano le linee, come multiplo di `bodies[].size`, come `sun.lineStart`                                                                                                                                                                                                                                         |
| `bodies[].lineLength`  | no           | decimale, 0 a 1000               | `3`              | Quanto si estende ogni linea oltre il suo inizio, come multiplo di `bodies[].size`, come `sun.lineLength`. La linea sfuma fino a sparire alla fine                                                                                                                                                                     |
| `bodies[].lineWidth`   | no           | decimale, 0 a 10                 | `0.02`           | Larghezza piena della linea come frazione di `bodies[].size`, come `sun.lineWidth`                                                                                                                                                                                                                                     |
| `bodies[].lineColor`   | no           | colore esadecimale               | `#40C0C0C0`      | Colore delle linee, come `sun.lineColor`. Con 8 cifre è ARGB, con 6 cifre è completamente opaco                                                                                                                                                                                                                        |
| `stars.count`          | no           | intero                           | `1500`           | Quante stelle                                                                                                                                                                                                                                                                                                          |
| `stars.size`           | no           | decimale                         | `0.15`           | La stella più piccola; la più grande è due terzi più grande ancora                                                                                                                                                                                                                                                     |

### Nebbia, luce, nuvole e calore

*dimensioni*

Queste chiavi stanno nel blocco `sky` accanto a quelle più vecchie, che continuano a funzionare come prima. Sono tutte disegnate solo sul client, quindi un server dedicato le ignora e nessun salvataggio cambia.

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

`fogColor: "sample"` legge i blocchi più alti in un quadrato di 33 per 33 blocchi attorno al giocatore una volta al secondo, ne illumina i colori di mappa secondo l'ora del giorno e li fonde con il colore del cielo. La nebbia sfuma verso ogni nuovo campione. `fogDensity` funziona con un colore di nebbia campionato, uno impostato o nessuno. Sott'acqua, nella lava e da accecati resta la nebbia vanilla.

`lightSkyColor` e `lightBlockColor` colorano la mappa della luce, quindi ogni blocco illuminato e ogni mob prende la tinta. `skyFactor` regola quanto appare luminosa la luce del giorno, mentre il livello di luce che il server conta per lo spawn e per le colture resta lo stesso.

Senza `cloudLayers`, `cloudSpeed` cambia la velocità dell'unico strato vanilla a `cloudHeight`. Con `cloudLayers`, ogni voce è uno strato a sé, e `cloudHeight`, `cloudSpeed` e `cloudColor` completano ciò che una voce omette. `renderClouds: false` continua a non disegnarne nessuna.

`sunBrightness` e `moonBrightness` attenuano il sole e la luna in aggiunta all'attenuazione vanilla dovuta alla pioggia, nel cielo vanilla e nel tuo, descritto in [Il renderer del cielo](#il-renderer-del-cielo).

`fogDimsSky` permette alla nebbia fitta di nascondere il cielo. Il sole, la luna, i corpi e le stelle del [proprio cielo](#il-renderer-del-cielo) e la [skybox e l'aurora](#skybox-aurora-e-arcobaleno) si affievoliscono di `fogDimsSky` volte la densità della nebbia in vigore, compresa quella di una [finestra temporale](#il-blocco-time), e la skybox assume il colore della nebbia mentre sfuma. L'arcobaleno non sfuma con essa.

`heat` stende un'ondulazione di calore sulla vista mentre il giocatore si trova in un bioma caldo almeno quanto `minTemperature`. Un deserto è 2.0 e le pianure 0.8. L'ondulazione compare e scompare gradualmente nell'arco di alcuni secondi e resta disattivata sott'acqua. Richiede il supporto degli shader da parte della scheda grafica e resta disattivata finché è attivo un altro shader a schermo intero, come la vista spettatore.

`mode` decide dove si posa l'ondulazione. `screen` deforma una fascia fissa nella parte bassa dello schermo, ovunque guardi il giocatore. `world` segue invece il terreno: il terreno più vicino di `startDistance` blocchi resta nitido, l'ondulazione cresce verso il bordo lontano della distanza di rendering dove si chiude la nebbia, e il cielo non ondeggia mai, sia che il giocatore guardi in basso, dritto o in alto.

| Chiave                 | Obbligatorio | Valore             | Predefinito   | Cosa fa                                                                                                                |
| ---------------------- | ------------ | ------------------ | ------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | no           | decimale           | `cloudHeight` | Dove sta lo strato                                                                                                     |
| `cloudLayers[].speed`  | no           | decimale           | `cloudSpeed`  | Quanto veloce scorre. `0` lo tiene fermo, un valore negativo lo inverte                                                |
| `cloudLayers[].color`  | no           | colore esadecimale | `cloudColor`  | La sua tinta                                                                                                           |
| `heat.strength`        | no           | decimale, da 0 a 1 | `0.1`         | Quanto è forte l'ondulazione                                                                                           |
| `heat.minTemperature`  | no           | decimale           | `1.5`         | La temperatura di bioma più bassa che dà l'ondulazione                                                                 |
| `heat.dayOnly`         | no           | booleano           | `true`        | `true`: l'ondulazione svanisce con la luce del giorno e di notte non c'è. `false`: non svanisce con la luce del giorno |
| `heat.mode`            | no           | stringa            | `screen`      | Dove si posa l'ondulazione, `screen` o `world`                                                                         |
| `heat.startDistance`   | no           | decimale           | `32`          | In modalità `world`, a quanti blocchi di distanza inizia l'ondulazione                                                 |
| `fogDimsSky`           | no           | float, da 0 a 1    | `0`           | Quanto la nebbia sfuma il cielo. `0` lo lascia com'è                                                                   |

### Buio totale

*dimensioni*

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

`darkness` toglie la luce minima che il gioco aggiunge ovunque, così una grotta o una stanza senza torcia è nera e si vedono solo la luce dei blocchi e quella del cielo. Senza la chiave la dimensione resta com'è sempre stata. Vale per le dimensioni di RDPL e, con un file per una [dimensione esistente](#dimensioni-esistenti), per l'overworld, il Nether, l'End e le dimensioni di altre mod; una dimensione senza un file del genere mantiene la sua luce di sempre. È disegnata solo sul client, quindi il livello di luce che il server conta per la comparsa dei mob e per i raccolti resta lo stesso.

`mode` decide cosa succede alla luce notturna del cielo. `full` porta a zero anche quella. `block` mantiene la luce notturna del cielo di vanilla e toglie solo il minimo sotto la luce dei blocchi. `moon` regola la luce notturna del cielo in base alla luna: `moonLight` contiene cinque valori per lo 0, 25, 50, 75 e 100% di luna visibile, da `0` (nero) a `1` (chiaro come di giorno), così con `0` la luna nuova è buio completo.

Nel Nether `darkness` toglie anche il suo minimo di luce, più alto, a meno che il file non imposti `ambientLight`, che allora decide. Nell'End il bagliore uniforme, che rischiara un po' tutto, resta; con `endGlow` a `false` sparisce anche quello. La visione notturna continua a rischiarare il buio.

`grayNight`, in modalità `block` e `moon`, disegna in grigio i luoghi illuminati dal cielo invece del leggero blu della notte vanilla; in modalità `block` li schiarisce anche un po'. In modalità `full` lo stesso grigio compare finché il giocatore ha la visione notturna. `gamma` blocca l'impostazione della luminosità su quel valore finché il giocatore è nella dimensione, e il cursore nelle impostazioni video lo mostra e non si può spostare.

| Chiave               | Obbligatorio | Valore                        | Predefinito                      | Cosa fa                                                                                    |
| -------------------- | ------------ | ----------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------ |
| `darkness.mode`      | no           | stringa                       | `full`                           | `full`, `block` o `moon`, come sopra                                                       |
| `darkness.moonLight` | no           | lista di 5 decimali, da 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | In modalità `moon`, la luce notturna del cielo con lo 0, 25, 50, 75 e 100% di luna         |
| `darkness.grayNight` | no           | booleano                      | `false`                          | `true`: luce notturna del cielo grigia in modalità `block` e `moon`. `false`: non è grigia |
| `darkness.endGlow`   | no           | booleano                      | `true`                           | `true`: nell'End mantiene il bagliore uniforme; `false` lo toglie                          |
| `darkness.gamma`     | no           | decimale, da 0 a 1            | nessuno                          | Blocca l'impostazione della luminosità in questa dimensione                                |

### Neve, fluidi, stelle e fulmini

*dimensioni*

Anche queste chiavi stanno nel blocco `sky`, e anch'esse sono disegnate solo sul client.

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

`birchTint` moltiplica a parte il colore delle foglie di betulla. Se manca, le foglie di betulla usano `foliageTint` come tutte le altre.

`grassTint` moltiplica il colore di erba, erba alta, felci e canna da zucchero, e `foliageTint` quello di foglie e rampicanti. Il colore proprio del bioma resta visibile, ed entrambe le chiavi funzionano dentro il `sky` di un ambiente, ed è così che una stagione cambia le piante. Gli oggetti in mano e nei menu mantengono i loro colori.

`snowColor` colora gli strati di neve e i blocchi di neve sul terreno. Il `snowColor` proprio di un bioma ha la precedenza su quello della dimensione, e i colori sfumano al confine tra biomi come fa l'erba.

`waterFogColor` e `lavaFogColor` sostituiscono il colore della nebbia che la telecamera vede sott'acqua o nella lava. Notte, profondità e visione notturna continuano a scurirlo o schiarirlo come fanno con il colore vanilla.

Su questa versione `waterFogColor` sostituisce il `water_fog_color` che ogni bioma porta nei suoi `effects`, ovunque nella dimensione. Dove non è impostato, il `water_fog_color` del JSON di un bioma vanilla funziona come al solito.

`starColor` colora le stelle, nel cielo vanilla come nel tuo, descritto in [Il renderer del cielo](#il-renderer-del-cielo). `starTwinkle` le fa scintillare: le stelle si dividono in otto gruppi che si attenuano e si illuminano ciascuno al proprio ritmo, e il valore indica quanto si attenuano, quindi con `1` un gruppo svanisce del tutto nel suo punto più basso.

`lightningColor` colora i fulmini.

| Chiave           | Obbligatorio | Valore                             | Predefinito      | Cosa fa                                                                                                |
| ---------------- | ------------ | ---------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------ |
| `snowColor`      | no           | colore esadecimale                 | bianco           | Tinta di strati e blocchi di neve                                                                      |
| `waterFogColor`  | no           | colore esadecimale                 | quello del bioma | Colore della nebbia sott'acqua                                                                         |
| `lavaFogColor`   | no           | colore esadecimale                 | `991A00`         | Colore della nebbia nella lava                                                                         |
| `starColor`      | no           | colore esadecimale                 | bianco           | Tinta delle stelle                                                                                     |
| `starTwinkle`    | no           | decimale, da 0 a 1                 | `0.0`            | Quanto si attenuano le stelle mentre scintillano. `0` le mantiene stabili                              |
| `grassTint`      | no           | colore esadecimale                 | bianco           | Moltiplica il colore di erba, erba alta, felci e canna da zucchero                                     |
| `foliageTint`    | no           | colore esadecimale                 | bianco           | Moltiplica il colore di foglie e rampicanti                                                            |
| `birchTint`      | no           | colore esadecimale                 | `foliageTint`    | Moltiplica il colore delle foglie di betulla                                                           |
| `tintMode`       | no           | `multiply`, `overlay` o `absolute` | `multiply`       | Come le tre tinte della pianta si combinano con il suo colore: moltiplicate, sovrapposte o sostitutive |
| `lightningColor` | no           | colore esadecimale                 | `737380`         | Tinta dei fulmini                                                                                      |

### Skybox, aurora e arcobaleno

*dimensioni*

Anche queste chiavi stanno nel blocco `sky`, e anch'esse sono disegnate solo sul client.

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

`skybox` dipinge sul cielo le tue immagini, dietro il bagliore dell'alba, il sole, la luna e le stelle. Indica tutte e sei le facce di un cubo come percorsi completi di texture, disposte come il cubo spiegato: `up` incontra il bordo superiore di `north`, `down` il suo bordo inferiore, `west` sta alla sua sinistra ed `east` alla sua destra, con `south` oltre `east`. Oppure indica solo `panorama`, un'unica immagine 2:1 avvolta attorno a tutto il cielo: il suo bordo sinistro è rivolto a nord e prosegue in senso orario attraverso est, sud e ovest, la riga in alto è dritta verso l'alto e quella in basso dritta verso il basso. Uno skybox a cui manca una faccia e senza panorama viene scartato, con un errore nel log.

`aurora` stende tende luminose basse sul cielo settentrionale di notte. Ondeggiano lentamente, compaiono con il calare del sole e scompaiono di giorno e con la pioggia. `color` è il colore alla base e `topColor` quello in cui sfumano in alto.

`rainbow` mostra un arcobaleno opposto al sole quando la pioggia smette di giorno. Svanisce nei due minuti dopo la fine della pioggia, e un nuovo acquazzone lo cancella.

Lo skybox, l'aurora e l'arcobaleno possono ciascuno attendere la ricerca, come può fare un [corpo](#il-renderer-del-cielo). Dagli `gate`, il nome di un [varco](#varchi), e si mostra solo quando quel varco è aperto per il giocatore. Per l'arcobaleno, scrivi un oggetto al posto di `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Nessuna chiave vanilla dà a una dimensione immagini del cielo proprie, un'aurora o un arcobaleno, quindi funzionano allo stesso modo su ogni versione.

`skybox.yaw` ruota lo skybox in senso orario visto dall'alto, `skybox.pitch` lo inclina attorno all'asse est-ovest e `skybox.roll` attorno all'asse nord-sud, e `skybox.spin` continua a farlo girare attorno al proprio polo, dopo `pitch` e `roll`, in gradi al secondo di tempo di gioco; un valore positivo lo ruota in senso orario visto dall'alto, come `yaw`. Con `skybox.followsTime` su `true`, gira durante il giorno insieme alle stelle. `aurora.yaw` ruota le cortine in senso orario visto dall'alto. L'arcobaleno, il bagliore dell'alba e le stelle non ruotano.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Chiave               | Obbligatorio | Valore                           | Predefinito | Cosa fa                                                                                                                                                                                                  |
| -------------------- | ------------ | -------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | no           | percorso della texture           | nessuno     | Una faccia del cubo: `up`, `down`, `north`, `east`, `south` o `west`. Indicale tutte e sei                                                                                                               |
| `skybox.panorama`    | no           | percorso della texture           | nessuno     | Un'unica immagine avvolta attorno a tutto il cielo, usata al posto delle facce                                                                                                                           |
| `skybox.yaw`         | no           | decimale, gradi                  | `0`         | Ruota lo skybox in senso orario visto dall'alto                                                                                                                                                          |
| `skybox.pitch`       | no           | decimale, gradi                  | `0`         | Inclina lo skybox attorno all'asse est-ovest                                                                                                                                                             |
| `skybox.roll`        | no           | decimale, gradi                  | `0`         | Inclina lo skybox attorno all'asse nord-sud                                                                                                                                                              |
| `skybox.spin`        | no           | decimale, gradi al secondo       | `0`         | Continua a far girare lo skybox attorno al proprio polo, dopo `pitch` e `roll`, in gradi al secondo di tempo di gioco; un valore positivo lo ruota in senso orario visto dall'alto, come `yaw`           |
| `skybox.flip`        | no           | `horizontal`, `vertical`, `both` | nessuno     | Specchia ogni faccia o il panorama da sinistra a destra, dall'alto in basso o entrambi. Maiuscole e minuscole sono indifferenti. Un valore sconosciuto viene scritto nel log e lascia l'immagine intatta |
| `skybox.followsTime` | no           | booleano                         | `false`     | `true`: lo skybox gira con il sole nel corso della giornata. `false`: non lo fa                                                                                                                          |
| `aurora.color`       | no           | colore esadecimale               | `40FF90`    | Colore alla base delle tende                                                                                                                                                                             |
| `aurora.topColor`    | no           | colore esadecimale               | `8040FF`    | Colore in alto, dove le tende sfumano                                                                                                                                                                    |
| `aurora.yaw`         | no           | decimale, gradi                  | `0`         | Ruota le cortine in senso orario visto dall'alto. `0` è il nord                                                                                                                                          |
| `rainbow`            | no           | booleano o oggetto               | `false`     | `true` o un oggetto: mostra un arcobaleno dopo la pioggia. `false`: nessun arcobaleno                                                                                                                    |
| `skybox.gate`        | no           | nome del varco                   | nessuno     | Nasconde lo skybox a ogni giocatore finché questo varco non è aperto per lui. Un nome che nessun varco ha lo mostra e registra un errore                                                                 |
| `aurora.gate`        | no           | nome del varco                   | nessuno     | Lo stesso per l'aurora                                                                                                                                                                                   |
| `rainbow.gate`       | no           | nome del varco                   | nessuno     | Lo stesso per l'arcobaleno                                                                                                                                                                               |

### Il blocco `physics`

*dimensioni*

| Chiave         | Obbligatorio | Valore            | Predefinito     | Cosa fa                                                                                 |
| -------------- | ------------ | ----------------- | --------------- | --------------------------------------------------------------------------------------- |
| `gravity`      | no           | decimale, sopra 0 | `1.0`           | Accelerazione di caduta qui, come moltiplicatore del vanilla. `0.17` è simile alla Luna |
| `fallDamage`   | no           | decimale, sopra 0 | `1.0`           | Danno da caduta qui, come moltiplicatore                                                |
| `arrowGravity` | no           | decimale, sopra 0 | segue `gravity` | Quanto in fretta le frecce cadono qui, come moltiplicatore                              |

Sono gli stessi moltiplicatori delle chiavi `worldGravity` e `worldFallDamage` del modello di mondo, impostati sulla dimensione. Una riga `dimension=value` di un modello di mondo per questa dimensione vince ancora; un semplice valore di un modello di mondo copre solo le dimensioni che non impostano nulla di proprio.

### Danno da buio

*dimensioni*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Un giocatore fermo dove la luce è pari o inferiore a `brightness` subisce `damage` ogni `interval` tick. Sono risparmiati i giocatori in modalità creativa o spettatore, e con la mod Grue installata sono risparmiati tutti: Grue allora dà la caccia nel buio, quindi aggiungi l'id della dimensione alla whitelist di dimensioni di Grue. `brightness` è la luce in cui sta il giocatore, da 0 a 1: con `ambientLight` a `0`, `0.05` vuol dire circa il livello di luce 2 o inferiore. Il danno ignora l'armatura, e lo calcola solo il server, quindi lo subiscono anche i giocatori senza la mod.

| Chiave                   | Obbligatorio | Valore                                     | Predefinito | Cosa fa                                                                                                                                                                                   |
| ------------------------ | ------------ | ------------------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | no           | decimale, sopra 0                          | `2.0`       | Salute tolta per colpo. `2.0` è un cuore                                                                                                                                                  |
| `darkDamage.interval`    | no           | intero, tick, 1 o più                      | `100`       | Tick tra un colpo e l'altro. `100` sono 5 secondi                                                                                                                                         |
| `darkDamage.brightness`  | no           | decimale, da 0 a 1                         | `0.05`      | Colpisce a questa luce o più buio                                                                                                                                                         |
| `darkDamage.immunity`    | no           | nome di pozione                            | nessuno     | Un giocatore con questo effetto non subisce danni da buio. Come [esposizione](05-creatures-and-hazards.md#esposizioni) `immunity`                                                         |
| `darkDamage.immuneItems` | no           | elenco di nomi di oggetti                  | nessuno     | Un giocatore che indossa o tiene uno qualsiasi di questi oggetti (slot dell'armatura, entrambe le mani e slot di Curios) non subisce danni da buio. Un nome può essere anche `#tag` o `*` |
| `darkDamage.immuneTeams` | no           | elenco di nomi di squadre dello scoreboard | nessuno     | I membri di queste squadre non subiscono danni da buio                                                                                                                                    |

### Eventi del cielo

*dimensioni*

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

Una stella può portare luce con `lightBlock`, come in `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: circa due volte al secondo, finché una stella caduta di questo evento è a terra o sta cadendo nella dimensione, quel blocco viene messo nella cella d'aria in cui si trova, e viene tolto appena la stella si sposta o viene raccolta. Rendi `lightBlock` un blocco invisibile con un livello di `light` e senza collisione (`opaque` e `fullCube` false, `lightOpacity` 0, `bounds` piccoli). Il gioco ricorda le celle illuminate solo mentre è in esecuzione, quindi dopo un riavvio un blocco di luce rimasto resta finché qualcosa non lo toglie; dai al blocco un `randomTick` (una chiave dei blocchi) che lo trasformi in `minecraft:air` (per esempio con `chance` `0.5`) così sparisce da solo. Una meteora non ha bisogno di questa chiave, perché il suo `block` che cade può essere un blocco con un livello di `light`.

`afterVisit` cambia la probabilità dopo che un qualsiasi giocatore è stato nella dimensione indicata, in qualunque momento dall'inizio del mondo: la dimensione è un nome o id come negli elenchi `dimensions`, e la sua `chance` ha le stesse due forme di quella dell'evento (un numero, oppure `day` e `night`); se manca, resta quella dell'evento. Fino ad allora vale la `chance` propria dell'evento.

Ogni minuto, ogni giocatore ha una probabilità `chance` di vedere cadere una stella: un oggetto del tipo `item` compare a 16-48 blocchi di distanza, `height` blocchi sopra di lui, e cade a terra con una scia di particelle, dove chiunque può raccoglierlo. Le stelle sono normali oggetti caduti e la scia è fatta di normali particelle, quindi anche i giocatori senza la mod le vedono. Il tiro viene fatto per ogni giocatore della dimensione, solo mentre la dimensione (o il suo [ambiente](#ambienti)) elenca l'evento. La stella cadente è un oggetto normale, quindi viene salvata con il mondo come qualsiasi altro oggetto caduto; dopo un riavvio si trova ancora dove è caduta, ma non mostra più la scia.

Un meteorite è un blocco che cade in picchiata e colpisce: esplode, lascia una struttura e può portare con sé delle creature. Cade entro `radius` blocchi dal giocatore per cui è stato fatto il tiro. Se quel punto è fuori dal terreno caricato, il meteorite aspetta e colpisce la prima volta che il punto viene caricato, quindi i meteoriti cadono anche dove non c'è nessuno; `locateAs` rende ogni meteorite trovabile con `/rdplserver locate <name>`, anche quelli in attesa. `keepOff` impedisce a un secondo meteorite di cadere vicino a uno recente. Nessun meteorite cade durante i primi `graceDays` giorni del mondo. Un meteorite in aria quando il server si ferma, o quando la sua area si scarica, viene salvato con il mondo e prosegue la caduta, con la sua scia, quando l'area viene caricata di nuovo; ciò che fa all'impatto viene deciso quando viene tirato. I meteoriti sono normali blocchi che cadono, particelle, esplosioni e testo in chat, quindi anche i giocatori senza la mod li vedono, purché `block` sia un blocco vanilla.

| Chiave                              | Obbligatorio | Valore                                                   | Predefinito             | Cosa fa                                                                                                                                          |
| ----------------------------------- | ------------ | -------------------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `skyEvents[].type`                  | sì           | `star`, `meteor`                                         | nessuno                 | Il tipo di evento. Le voci di un altro tipo vengono ignorate                                                                                     |
| `skyEvents[].item`                  | sì           | id di oggetto                                            | nessuno                 | L'oggetto che cade. Solo per le stelle                                                                                                           |
| `skyEvents[].chance`                | no           | float, da 0 a 1, oppure { "day": float, "night": float } | `0.3`                   | Probabilità per giocatore ogni volta. `1` significa sempre. La forma a oggetto dà una probabilità di giorno e una di notte                       |
| `skyEvents[].per`                   | no           | `player_minute`                                          | `player_minute`         | Quante volte viene tirata la probabilità: una volta al minuto per ogni giocatore                                                                 |
| `skyEvents[].night`                 | no           | booleano                                                 | `false`                 | `true` permette all'evento di accadere solo di notte (probabilità di giorno pari a 0)                                                            |
| `skyEvents[].height`                | no           | `[min, max]`, da 1 a 256                                 | `[32, 64]`              | Blocchi sopra il giocatore dove compare una stella, o sopra il suolo dove compare un meteorite                                                   |
| `skyEvents[].sound`                 | no           | id di suono                                              | nessuno                 | Suono riprodotto vicino al giocatore quando cade una stella, o dove colpisce un meteorite                                                        |
| `skyEvents[].trail`                 | no           | nome di particella                                       | nessuno                 | Particella lasciata lungo la caduta, come `firework`                                                                                             |
| `skyEvents[].lightBlock`            | no           | id di blocco                                             | nessuno                 | Solo per le stelle. Un blocco messo, per fare luce, nella cella d'aria in cui una stella giace o cade, e tolto quando si sposta o sparisce       |
| `skyEvents[].afterVisit.dimension`  | no           | nome o id di dimensione                                  | nessuno                 | Dopo che un qualsiasi giocatore ha visitato questa dimensione, `afterVisit.chance` sostituisce `chance`. Obbligatorio se `afterVisit` è indicato |
| `skyEvents[].afterVisit.chance`     | no           | float, da 0 a 1, oppure { "day": float, "night": float } | quella dell'evento      | La probabilità usata dopo la visita. `night` a `true` sull'evento azzera comunque il valore di giorno                                            |
| `skyEvents[].graceDays`             | no           | numero intero, 0 o più                                   | `0`                     | Solo per i meteoriti. Giorni all'inizio del mondo in cui nessun meteorite cade                                                                   |
| `skyEvents[].radius`                | no           | numero intero, da 0 a 100000                             | `128`                   | Solo per i meteoriti. Blocchi dal giocatore dove il meteorite può atterrare                                                                      |
| `skyEvents[].block`                 | no           | id di blocco                                             | `minecraft:magma_block` | Solo per i meteoriti. Il blocco che cade                                                                                                         |
| `skyEvents[].keepOff.chunks`        | no           | numero intero                                            | `0`                     | Solo per i meteoriti. Nessun altro meteorite atterra entro questo numero di chunk da questo. `0` significa disattivato                           |
| `skyEvents[].keepOff.ticks`         | no           | numero intero                                            | `0`                     | Solo per i meteoriti. Per quanti tick resta attivo `keepOff.chunks`                                                                              |
| `skyEvents[].structures`            | no           | array di oggetti                                         | nessuno                 | Solo per i meteoriti. Strutture lasciate all'impatto, una scelta per peso, centrate sul punto d'impatto                                          |
| `skyEvents[].structures[].template` | sì           | id del modello di struttura                              | nessuno                 | La struttura                                                                                                                                     |
| `skyEvents[].structures[].weight`   | no           | numero intero, 1 o più                                   | `1`                     | Quanto è probabile che venga scelta                                                                                                              |
| `skyEvents[].explosion`             | no           | float, da 0 a 16                                         | `0`                     | Solo per i meteoriti. Potenza dell'esplosione all'impatto (il TNT è 4). `0` significa nessuna                                                    |
| `skyEvents[].summons`               | no           | array di oggetti                                         | nessuno                 | Solo per i meteoriti. Creature che compaiono all'impatto                                                                                         |
| `skyEvents[].summons[].entity`      | sì           | id di entità                                             | nessuno                 | La creatura                                                                                                                                      |
| `skyEvents[].summons[].min`         | no           | numero intero, da 0 a 64                                 | `1`                     | Il minimo che compare                                                                                                                            |
| `skyEvents[].summons[].max`         | no           | numero intero, da 0 a 64                                 | `min`                   | Il massimo che compare                                                                                                                           |
| `skyEvents[].message`               | no           | testo                                                    | nessuno                 | Solo per i meteoriti. Riga di chat inviata a ogni giocatore della dimensione all'impatto                                                         |
| `skyEvents[].locateAs`              | no           | nome                                                     | nessuno                 | Solo per i meteoriti. Nome con cui `/rdplserver locate` trova il meteorite                                                                       |

### Il blocco `time`

*dimensioni*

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

`windows` cambia alcune chiavi di `sky` e `weather` per una parte di ogni giorno: qui nebbia di notte, una nebbia più leggera e un sole rosso e velato intorno all'alba, e pioggia soltanto di notte. `from` e `to` sono orari del giorno sulla consueta scala di 24000 tick, dove 0 è l'alba, 6000 mezzogiorno, 12000 il tramonto e 18000 mezzanotte, e si allungano con `dayLength`, quindi 13000 è sempre subito dopo il tramonto. Una finestra il cui `from` è maggiore del suo `to` prosegue oltre la mezzanotte. Dove le finestre si sovrappongono, conta la prima dell'elenco. Con `fixedTime` l'ora del giorno non si muove mai, quindi una finestra vale sempre oppure mai.

Le modifiche a nebbia e sole compaiono e svaniscono gradualmente nell'arco di un secondo o due quando una finestra inizia e finisce. Fuori da tutte le finestre valgono le chiavi della dimensione.

| Chiave                            | Obbligatorio | Valore                        | Predefinito             | Cosa fa                                                                                                      |
| --------------------------------- | ------------ | ----------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------ |
| `dayLength`                       | no           | intero, tick                  | `24000`                 | Quanto dura qui un giorno con la sua notte. La fase lunare continua a girare una volta ogni 24000 tick       |
| `windows[].from`                  | sì           | intero, da 0 a 24000          |                         | Ora del giorno in cui inizia la finestra                                                                     |
| `windows[].to`                    | sì           | intero, da 0 a 24000          |                         | Ora del giorno in cui finisce                                                                                |
| `windows[].sky.fogDensity`        | no           | decimale, da 0 a 1            | quello della dimensione | [`fogDensity`](#il-blocco-sky) durante la finestra                                                           |
| `windows[].sky.fogColor`          | no           | colore esadecimale o `sample` | quello della dimensione | [`fogColor`](#il-blocco-sky) durante la finestra                                                             |
| `windows[].sky.sun.color`         | no           | colore esadecimale            | quello della dimensione | [`sun.color`](#il-renderer-del-cielo) durante la finestra                                                    |
| `windows[].sky.sun.auraColor`     | no           | colore esadecimale            | quello della dimensione | [`sun.auraColor`](#il-renderer-del-cielo) durante la finestra                                                |
| `windows[].weather.precipitation` | no           | `false`                       | quello della dimensione | `false`: pioggia e temporali si spengono e non tornano per tutta la finestra                                 |
| `windows[].weather.alwaysRain`    | no           | booleano                      | quello della dimensione | `true`: [`alwaysRain`](#il-blocco-weather) si applica durante la finestra. `false`: la finestra non lo forza |

Qualsiasi altra chiave in una finestra viene ignorata con un errore nel log, così come `precipitation: true` o `alwaysRain: true` in una dimensione con `precipitation` a `false`.

### Il blocco `weather`

*dimensioni*

| Chiave                  | Obbligatorio | Valore                     | Predefinito              | Cosa fa                                                                                                                                                                                                                                                             |
| ----------------------- | ------------ | -------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | no           | booleano                   | `true`                   | `true`: qui piove, nevica e ci sono temporali. `false`: qui non piove, non nevica e non ci sono temporali                                                                                                                                                           |
| `lightning`             | no           | booleano                   | `true`                   | `true`: pioggia e temporali arrivano con i fulmini. `false`: arrivano senza fulmini                                                                                                                                                                                 |
| `snow`                  | no           | booleano                   | `true`                   | `true`: la neve si deposita. `false`: la neve non si deposita mai                                                                                                                                                                                                   |
| `freeze`                | no           | booleano                   | `true`                   | `true`: l'acqua gela. `false`: l'acqua non gela mai                                                                                                                                                                                                                 |
| `alwaysRain`            | no           | booleano                   | `false`                  | `true`: qui piove sempre senza schiarite, prima di qualsiasi `cycle`. `false`: non piove sempre. Omesso con `precipitation` a `false`                                                                                                                               |
| `cycle.rainTicks`       | no           | intero o `[min, max]`      | `[1000, 4600]`           | Quanto dura un acquazzone                                                                                                                                                                                                                                           |
| `cycle.clearTicks`      | no           | intero o `[min, max]`      | `[1000, 3000]`           | Quanto dura la pausa asciutta tra gli acquazzoni                                                                                                                                                                                                                    |
| `cycle.maxStrength`     | no           | decimale, sopra 0 fino a 1 | `0.6`                    | Il massimo che raggiunge un acquazzone. Ogni acquazzone oscilla tra un quarto di questo valore e il valore intero. Durante un temporale la pioggia ignora questo valore e cresce fino alla piena intensità                                                          |
| `cycle.thunderTicks`    | no           | intero o `[min, max]`      | nessuno                  | Quanto dura un temporale. Senza di esso il ciclo non ha mai temporali                                                                                                                                                                                               |
| `cycle.calmTicks`       | no           | intero o `[min, max]`      | `[12000, 180000]`        | Quanto dura la calma tra un temporale e l'altro                                                                                                                                                                                                                     |
| `cycle.thunderStrength` | no           | decimale, sopra 0 fino a 1 | `1`                      | Quanto si scurisce un temporale. I fulmini cadono solo sopra `0.9`                                                                                                                                                                                                  |
| `rain.particle`         | no           | id della particella        | `minecraft:rain`         | Cosa schizza dove cade la pioggia                                                                                                                                                                                                                                   |
| `rain.sound`            | no           | nome del suono             | `minecraft:weather.rain` | Il suono della pioggia                                                                                                                                                                                                                                              |
| `rain.volume`           | no           | decimale                   | `0.2`                    | Il suo volume, dimezzato quando la pioggia cade sopra di te                                                                                                                                                                                                         |
| `rain.interval`         | no           | intero                     | `3`                      | Quanto raramente il suono viene riprodotto; più è alto, più è rado, `0` lo riproduce a ogni occasione                                                                                                                                                               |
| `rain.color`            | no           | colore esadecimale         | `#FFFFFF`                | Tinta della pioggia che cade                                                                                                                                                                                                                                        |
| `rain.snowColor`        | no           | colore esadecimale         | `#FFFFFF`                | Tinta della neve che cade                                                                                                                                                                                                                                           |
| `rain.colorMode`        | no           | `multiply` o `solid`       | `multiply`               | Come `rain.color` si combina con la texture della pioggia: `multiply` colora le strisce grigio-azzurre, quindi i colori vivaci risultano scuri; `solid` disegna le strisce in `rain.color`, mantenendone forma e trasparenza; la luce notturna le scurisce comunque |
| `rain.angle`            | no           | decimale, da 0 a 180       | `0`                      | Gradi rispetto alla verticale: `90` soffia di lato, `180` sale dritta verso l'alto. Viene disegnata inclinata di 75 gradi al massimo                                                                                                                                |
| `rain.heading`          | no           | decimale, gradi            | `0`                      | Da che parte soffia: `0` sud, `90` ovest, `180` nord, `270` est                                                                                                                                                                                                     |
| `rain.splashColor`      | no           | colore esadecimale         | senza tinta              | Tinta degli spruzzi dove cade la pioggia. Senza, non hanno tinta                                                                                                                                                                                                    |
| `rain.splashUpward`     | no           | booleano                   | `false`                  | `true`: la pioggia che sale (`angle` oltre `90`) schizza comunque a terra e riproduce il suo suono. `false`: non lo fa                                                                                                                                              |
| `wind.gust`             | no           | decimale, da 0 a 90        | `15`                     | Gradi che una raffica aggiunge ad `angle` al suo picco, senza mai superare l'orizzontale                                                                                                                                                                            |
| `wind.every`            | no           | intero o `[min, max]`      | `[200, 600]`             | Tick da una raffica alla successiva                                                                                                                                                                                                                                 |
| `wind.swing`            | no           | decimale, da 0 a 180       | `30`                     | Gradi di cui una raffica sposta `heading` da una parte o dall'altra                                                                                                                                                                                                 |

Un blocco `wind` rende la pioggia a raffiche. Di tanto in tanto una raffica la inclina fino a `gust` gradi in più e sposta la sua direzione fino a `swing` gradi da un lato, salendo e spegnendosi nell'arco di quattro secondi; le raffiche arrivano a distanza di `every` tick. Pioggia e neve si inclinano con essa, e le particelle ambientali della dimensione scorrono nella direzione in cui si inclina la pioggia, con o senza raffiche. Un blocco `wind` senza un blocco `rain` dà alla pioggia i suoi valori predefiniti.

Le altre dimensioni condividono la pioggia dell'overworld. Un `cycle` dà a questa un meteo tutto suo: gli acquazzoni vanno e vengono con i tempi indicati sopra, qualunque cosa faccia l'overworld. Con `thunderTicks` ci sono anche i temporali, con tempi propri; un temporale che incontra un acquazzone porta l'acquazzone alla piena intensità, scurisce il cielo e, con `lightning` su `true`, porta i fulmini. `weatherCeiling` in un [modello di mondo](#modelli-di-mondo) continua a limitare fin dove arriva la pioggia. Una [finestra temporale](#il-blocco-time) con `precipitation: false` limita la pioggia al resto del giorno: un acquazzone già in corso si spegne in pochi secondi e il meteo aspetta che la finestra finisca, mentre una con `alwaysRain` fa diluviare per la sua parte del giorno.

Un blocco `rain` cambia l'aspetto e il suono di pioggia e neve qui, con o senza `cycle`; senza, hanno l'aspetto e il suono di quelli vanilla.

### Il blocco `ambience`

*dimensioni*

| Chiave           | Obbligatorio | Valore                | Predefinito      | Cosa fa                                                                                                                                                                                                                          |
| ---------------- | ------------ | --------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | no           | nome del suono        | nessuno          | Musica riprodotta qui al posto dei brani abituali, anche in creativa. Arrivare interrompe il vecchio brano                                                                                                                       |
| `musicDelay`     | no           | intero o `[min, max]` | `[12000, 24000]` | Tick di silenzio tra due brani                                                                                                                                                                                                   |
| `loopSound`      | no           | nome del suono        | nessuno          | Un suono che si ripete finché sei qui, con dissolvenza in entrata quando arrivi e in uscita quando te ne vai                                                                                                                     |
| `ambientSound`   | no           | nome del suono        | nessuno          | Un suono riprodotto ogni tanto, il suono di aggiunta di un bioma                                                                                                                                                                 |
| `soundChance`    | no           | da 0.0 a 1.0          | `0.0111`         | La probabilità a ogni tick che `ambientSound` venga riprodotto                                                                                                                                                                   |
| `particle`       | no           | id della particella   | nessuno          | Una particella che fluttua nell'aria attorno a te, come `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` o `minecraft:dust`                                                                                     |
| `particleChance` | no           | da 0.0 a 1.0          | `0.00625`        | La sua densità, contata come la contano i biomi moderni: a ogni tick vengono provati circa 667 punti entro 16 blocchi e altri 667 entro 32, e in ognuno che non sia un blocco pieno compare la particella con questa probabilità |
| `particleColor`  | no           | colore esadecimale    | nessuno          | La tinta di una particella che ne prende una: `minecraft:dust` e `minecraft:entity_effect`                                                                                                                                       |

Un blocco `ambience` dà alla dimensione la propria musica, i propri suoni e le proprie particelle fluttuanti. Le chiavi alimentano gli effetti di bioma del gioco (musica, loop ambientale, suono di aggiunta e particella ambientale), quindi suonano e appaiono come quelli di un bioma, e l'impostazione video Particelle li dirada allo stesso modo. Una chiave impostata qui vince su ogni bioma della dimensione; una omessa lascia a ogni bioma la propria, quindi funziona anche il JSON di un bioma vanilla con i suoi effetti.

### Ambienti

*dimensioni*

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

`environments` dà alla dimensione altri aspetti tra cui passare mentre si gioca. Ognuno è un insieme di chiavi `sky` e `ambience` posato sopra quelle della dimensione: una chiave che manca tiene il valore della dimensione, un oggetto come `sun` o `aurora` si unisce a quello della dimensione, e una lista come `cloudLayers` o `bodies` sostituisce la sua. Impostare `sun`, `moon`, `bodies` o `stars` porta in gioco il [renderer del cielo](#il-renderer-del-cielo), e `renderSky`, `renderClouds` e `renderWeather` spengono e riaccendono quelli vanilla. Un ambiente può anche dare [`windows` di tempo](#il-blocco-time), che vengono prima di quelli della dimensione dove si sovrappongono. Non può cambiare `dayLength` lì: un `time.dayLength` in un ambiente viene ignorato con un errore nel log, e `rules.dayLength` qui sotto è la chiave per quello.

`/rdplserver environment <dimension> <name>` porta la dimensione su un ambiente, e `default` le ridà il suo aspetto; `/rdplserver environment` elenca ogni dimensione che ha ambienti e quello che sta usando. Serve il livello di permesso 2, quindi una funzione può eseguirlo: il `runs` di una [regola della carta](08-game-modes.md#carte), un turno o un round del punteggio, un'incursione o un blocco comandi possono cambiare così il cielo, a un'ora del giorno, in un certo giorno, dopo un tempo di gioco o con qualsiasi altro innesco. La dimensione si indica con il suo id, come `minecraft:overworld` o `mypack:mars`. L'ambiente in uso viene salvato con il mondo, quindi un riavvio lo mantiene, e il server lo invia a ogni giocatore che entra e a tutti quando cambia. Le [finestre orarie](#il-blocco-time) continuano ad applicarsi sopra.

Un ambiente con `layered` a `true` non sostituisce l'ambiente dell'intera dimensione in uso, come una stagione: viene attivato accanto, come uno con `biomes`, e copre l'intera dimensione o i suoi `biomes`. Le chiavi che omette vengono dall'ambiente sottostante, quindi una luna di sangue che dà solo uno `skyColor` mantiene la tinta della stagione, e una che dà solo `crops` mantiene i `saplings` della stagione. `fade` è il numero di tick in cui densità della nebbia, colore della nebbia e colore del sole entrano gradualmente quando l'ambiente si attiva ed escono quando si disattiva; il valore predefinito `0` li cambia subito.

Un ambiente con `biomes` vale solo in quei biomi. `/rdplserver environment <dimension> <name>` lo attiva accanto a quello che usa l'intera dimensione, e `/rdplserver environment <dimension> <name> off` lo disattiva di nuovo; `off` sull'ambiente dell'intera dimensione le ridà il suo aspetto. Ne possono essere attivi diversi insieme, e dove i loro biomi si sovrappongono vince l'ultimo attivato. Un giocatore che si trova in uno dei suoi biomi lo vede, e altrove la dimensione resta com'era. Ogni ambiente in uso viene elencato, salvato e inviato allo stesso modo.

Un ambiente può portare anche un blocco `spawning`, che cambia lo spawn naturale nella dimensione finché l'ambiente è attivo. Le sue chiavi di frequenza e di limite hanno i nomi e i significati di [Spawn](09-control-1.md#spawn) e sostituiscono i valori del mondo e dei biomi. `weights` scala la frequenza con cui viene scelto un mob indicato: `10` lo rende dieci volte più probabile e `0` gli impedisce di comparire da solo. Con `biomes` il blocco vale solo lì, e dove più ambienti si sovrappongono decide quello attivato per ultimo, come per il cielo. Un limite conta il tipo di mob in tutta la dimensione, come fa vanilla, ma frena i nuovi spawn solo dove il blocco si applica. Una chiave che il blocco omette mantiene il valore consueto. Disattivando l'ambiente tutto questo finisce subito: i mob già comparsi restano. I tassi si applicano ovunque valgano i tassi di spawn del mondo, mob degli spawner compresi; i limiti e i pesi riguardano solo lo spawn naturale, e uova e comandi non vengono mai toccati.

Un ambiente può portare anche un blocco `growth`, che accelera o rallenta la crescita nella dimensione finché l'ambiente è attivo. `crops` riguarda le colture, i gambi, il cacao, le verruche del Nether, la canna da zucchero, il cactus, i fiori di chorus e qualsiasi pianta di una mod che cresce tramite l'evento delle colture di NeoForge; `saplings` riguarda i germogli che diventano alberi; `animals` riguarda la velocità con cui i cuccioli crescono; `breeding` riguarda quanto presto gli animali che si sono riprodotti sono di nuovo pronti a riprodursi, e a `0` gli animali nutriti non hanno più piccoli. Ognuna è un moltiplicatore da `0` a `100`: `1` è la velocità consueta, `0.5` la metà, `2` il doppio e `0` la ferma. Sopra 1 una pianta ottiene possibilità di crescita extra ogni volta che il gioco la sceglie per crescere, quindi luce, terreno e acqua contano ancora. Farina d'ossa, nutrimento e comandi non vengono mai toccati. Con `biomes` il blocco vale solo lì, e dove più ambienti si sovrappongono decide quello attivato per ultimo, come per il cielo. Una chiave omessa mantiene la velocità consueta. Disattivando l'ambiente la velocità consueta torna subito; ciò che è già cresciuto resta com'è.

Dentro `growth`, `byBlock` imposta la velocità di un singolo blocco di coltura o di germoglio, o di un gruppo, al posto del valore di `crops` o `saplings`: un ID di blocco come `minecraft:wheat`, oppure `#` seguito da un tag di blocco come `#minecraft:saplings`, con un numero da `0` a `100`. Un ID di blocco ha la precedenza su un tag, e se due tag corrispondono vince quello scritto per primo. `tooltip` mostra la velocità su un seme, un germoglio o l'oggetto di una coltura: `here` indica quella dell'ambiente in cui si trova chi lo tiene, `year` aggiunge una riga per ogni stagione della dimensione, e `off`, il valore predefinito, non mostra nulla. Serve la mod sul client, quindi con `vanillaClients` su `true` non viene mostrato nulla. `waiver` alza la velocità delle piante che hanno sopra un blocco elencato, come il vetro sopra una coltura invernale: finché uno dei `blocks` si trova a `within` blocchi o meno dritto sopra la pianta, questa cresce a `scale` invece che alla velocità dell'ambiente, per i `kinds` indicati. Con `clear` su `true`, nessun blocco tra la pianta e il blocco elencato può essere completamente opaco, quindi un tetto di lastre di pietra nel mezzo pone fine all'eccezione. Animali e riproduzione non usano mai `byBlock` né `waiver`.

`water` fa sì che le piante abbiano bisogno di un fluido nelle vicinanze. Una pianta coperta cresce alla sua velocità normale solo finché un fluido elencato si trova entro `within` blocchi in orizzontale e fino a `height` strati sopra o sotto di essa; senza, la sua velocità viene moltiplicata per `scale`, quindi il valore predefinito `0` la ferma e `0.25` la rallenta a un quarto. Senza `blocks` copre colture e steli (tutto ciò che è costruito sui blocchi di coltura e di stelo di vanilla, comprese le colture dei pack) e germogli, mai cactus, canna da zucchero, verruca del Nether, chorus, cacao o le piante di un altro mod, a meno che `blocks` non li nomini; `except` toglie di nuovo blocchi, e `kinds` limita tutto a colture o germogli. La velocità che moltiplica è quella che l'ambiente già dà a quella pianta, incluse `byBlock` o `waiver`, quindi una pianta la cui velocità è già `0` non viene cercata. `fluids` elenca ID di fluido come `minecraft:water`, oppure `#` seguito da un tag di fluido come `#minecraft:water`, e un fluido che scorre conta come la sua sorgente; con `flowing` su `false` contano solo i blocchi sorgente, e un blocco intriso d'acqua conta come sorgente. `shape` sceglie un quadrato o un rombo per la ricerca. Con `farmland` su `true`, la terra coltivata umida sotto la pianta conta come acqua senza ricerca, e con `rain` su `true` conta anche una pianta colpita dalla pioggia. Con `waiver` su `true`, una pianta a cui si applica l'eccezione propria dell'ambiente non ha bisogno di acqua. Con `bonemeal` su `true`, la farina di ossa su una pianta coperta senza acqua viene rifiutata e non consumata; con `false`, la farina di ossa ignora l'acqua, come ignora ogni chiave di crescita. Con `breaks` su `true`, una pianta coperta senza acqua si stacca e lascia cadere il suo bottino al tentativo di crescita successivo, invece di limitarsi a non crescere, e per essa `scale` non conta più; uno stelo perde solo lo stelo, e una pianta con acqua, una pianta coperta da `waiver` e una pianta in un'area non caricata non vengono mai spezzate. Una ricerca che raggiunge un'area non caricata non ferma mai una pianta. RDPL non rende mai le colture vanilla intrise d'acqua, quindi una pianta che sta nell'acqua non è una chiave: conta solo attraverso la ricerca. I germogli di Dynamic Trees crescono con il proprio codice, quindi `water` non cambia mai la loro crescita e `breaks` non li spezza mai; uno elencato in `blocks` è influenzato solo da `bonemeal`. Con `tooltip` su `true`, un seme o un germoglio tenuto in mano mostra se l'acqua è trovata, mancante o non necessaria.

Dentro `growth`, `sneak` fa crescere le piante intorno al giocatore quando questi si accovaccia. Ogni volta che un giocatore inizia ad accovacciarsi a terra, ogni pianta entro `radius` blocchi di lato e `height` blocchi in alto o in basso ha `chance` di crescere, fino a `most` piante, prima le più vicine. Con `mode` `bonemeal` una pianta cresce come se le fosse stata data farina d'ossa, qualunque sia la luce; con `tick` riceve `ticks` tick casuali (uno di default), che seguono ancora la luce e le altre regole di crescita e di solito la fanno avanzare meno. Con `mode` `auto` una pianta che accetta la farina d'ossa cresce in quel modo e ogni altra pianta che riceve tick casuali (canna da zucchero, cactus, un gambo maturo) riceve `ticks` tick casuali, fino a 16, che è anche quanti tick casuali dà la modalità `tick`. Senza `blocks`, le piante sono colture, gambi, cacao, verruche del Nether e germogli, più tutto ciò che è nei tag `minecraft:crops` e `minecraft:saplings` (germogli di Dynamic Trees compresi); `blocks` lo sostituisce con un elenco di ID di blocco o `#name` (un tag di blocco come `#minecraft:saplings`), e `except` elenca i blocchi che non crescono mai, anche quando `blocks` o il valore predefinito li includerebbero. Una pianta la cui velocità di crescita in questo ambiente è `0`, tramite `crops`, `saplings`, `byBlock` o una `waiver`, non cresce per effetto dell'accovacciarsi; le altre velocità non lo cambiano. `hunger` fa sì che ogni accovacciamento che ha fatto crescere qualcosa costi quei punti fame, tolti direttamente dal livello di cibo, e un accovacciamento viene ignorato mentre il livello di cibo del giocatore è inferiore; i giocatori in creativa non pagano nulla. `cooldown` è il minimo numero di tick tra due accovacciamenti dello stesso giocatore che contano, quindi tenere premuto il tasto o premerlo velocemente non fa crescere nulla in più. `particles` mostra le scintille della farina d'ossa su ogni pianta cresciuta, `sound` aggiunge il suono della farina d'ossa, e `gameModes` limita quali modalità di gioco contano; gli spettatori non contano mai. `items` fa sì che un accovacciamento conti solo mentre il giocatore tiene un oggetto corrispondente in una delle due mani, `equipment` solo mentre ogni slot elencato contiene una corrispondenza, e `enchantment` richiede inoltre che ciascuno di quegli oggetti abbia quell'incantesimo; `damage` toglie quella quantità di durabilità a ciascuno di quegli oggetti per ogni pianta cresciuta, e gli oggetti di un giocatore in creativa non ne perdono. `grass` permette a un giocatore che tiene un blocco d'erba nella mano secondaria di trasformare in erba la terra nel raggio, con `chance`. `toggle` permette a ciascun giocatore di attivare e disattivare l'effetto per sé con `/rdplserver sneak off` e `/rdplserver sneak on` (senza parola l'effetto cambia); la scelta viene ricordata, e il comando segnala che è disattivato solo dove `toggle` non è `true`. `radius` può arrivare a 16, e un'area più grande costa di più, quindi `most` limita comunque le piante cresciute per accovacciamento. Funziona solo su un server o su un server integrato, e un finto giocatore (una macchina che agisce come giocatore) non conta mai.

Un ambiente può anche avere un blocco `mobs`, che modifica i mob della dimensione finché l'ambiente è attivo, per esempio per un evento come una luna di sangue. `entities` indica i mob modificati per ID, oppure per tipo con `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`, e se manca riguarda tutti i mostri. `except` indica i mob che il blocco lascia in pace, nella stessa forma, e solo un mob che `entities` copre ne viene toccato. `fireImmune` impostato a `true` impedisce ai mob di bruciare, per il sole, il fuoco o la lava, finché l'ambiente è attivo. `mobs` può anche essere un elenco di questi oggetti, ciascuno con il proprio `entities`; un mob prende il primo oggetto dell'elenco che lo copre. `health`, `damage` e `speed` moltiplicano la salute massima del mob, il suo danno d'attacco in mischia e la sua velocità di camminata; la salute attuale del mob segue il massimo. `equipment` dà a ogni mob un oggetto in uno slot che ha vuoto, con la probabilità che lo lasci cadere alla morte. L'ambiente che un mob riceve si decide dove si trova quando compare o viene caricato, e di nuovo per ogni mob caricato ogni volta che un ambiente viene cambiato; `biomes` e le sovrapposizioni valgono come per il cielo. Un mob mantiene la modifica finché quell'ambiente resta attivo, anche dopo un riavvio. Quando l'ambiente viene disattivato, salute, danno e velocità tornano come prima, e l'equipaggiamento dato dall'ambiente sparisce se il mob lo tiene ancora. `effects` dà a ogni mob effetti di pozione finché l'ambiente è attivo, ciascuno con un `potion` id e un `amplifier` (0 è il livello I), senza particelle; un mob che ha già quella pozione mantiene la sua, e i non morti non prendono rigenerazione o veleno. Gli effetti spariscono quando l'ambiente viene disattivato. `effectPool` funziona come `effects`, ma ogni mob riceve al massimo un effetto, scelto a caso dal pool, e il suo `chance` decide se il mob ne riceve uno affatto. Con `vanish` impostato a `true`, i mob spariscono senza oggetti quando l'ambiente viene disattivato, o quando ne viene caricato uno dopo che è finito, come farebbe una scomparsa: un mob che non scompare mai, come uno chiamato con un cartellino del nome o uno che ha raccolto un oggetto, resta e torna invece alla normalità. `targets` elenca gli id di entità che i mob cacciano mentre l'ambiente è attivo, `minecraft:player` incluso, quindi un lupo con `"targets": ["minecraft:player"]` attacca i giocatori con gli occhi rossi. Solo un mob terrestre con un attacco proprio, come un lupo, un ragno o uno zombie, ne è influenzato, e un mob addomesticato non lo fa mai. Quando l'ambiente viene disattivato il mob rinuncia alla caccia, e un lupo si calma. Frecce, palle di fuoco ed esplosioni mantengono il loro danno, e i giocatori non vengono mai modificati.

Un ambiente può portare anche un blocco `loot`, che sostituisce una loot table con un'altra finché l'ambiente è attivo: ciò che lasciano i mob, la pesca, le ricompense dei progressi e i forzieri e i carrelli con forziere che un mondo genera. Un forziere si riempie la prima volta che viene aperto, quindi è l'ambiente attivo in quel momento a decidere cosa contiene. Una tabella abbinata a `minecraft:empty` non lascia cadere nulla. Un blocco `trades` elenca scambi nella forma di [Scambi](04-crafting-loot-and-trade.md#scambi); un villico di cui nomina la professione offre questi scambi, fino al proprio livello, al posto dei suoi finché l'ambiente è attivo, e riottiene i propri quando viene disattivato. Ogni villico conserva entrambi: gli scambi fatti, le offerte esaurite e i rifornimenti riprendono da dove erano quando l'ambiente torna, anche dopo un riavvio. Per ogni professione elencata servono scambi di livello 1, altrimenti un nuovo villico di quella professione non ha nulla da offrire. I mercanti vaganti non vengono mai modificati. Con `biomes` e le sovrapposizioni, come per il cielo.

Un ambiente può anche contenere un blocco `rules`, che cambia come funziona il mondo finché è attivo. `dayLength` allunga il giorno come fa [`time.dayLength`](#il-blocco-time), `weather` fissa il meteo su `clear`, `rain` o `thunder`, e `weatherSpeed` fa arrivare e passare il meteo della dimensione più in fretta o più lentamente, con `0` che lo lascia com'è; senza un `weather.cycle` accelera il meteo dell'overworld, che le altre dimensioni condividono. `difficulty` sostituisce qui la difficoltà del mondo, prima di `worldDifficulty`, e `localDifficulty` imposta la difficoltà locale, da `0` a `6.75`, che decide quanto spesso i mob compaiono con l'armatura o raccolgono oggetti. Con `sleep` impostato su `false` nessuno può dormire e chi dorme si sveglia; `wakeAt` imposta l'ora del giorno in cui finisce una notte di sonno, e muove l'orologio solo nell'overworld, come fa il salto della vanilla. `sleep`, `localDifficulty` e `snow` seguono `biomes` e le sovrapposizioni come per il cielo; le altre chiavi riguardano l'intera dimensione, quindi un ambiente con `biomes` che ne indica una viene segnalato nel log e la chiave è ignorata. Disattivando l'ambiente tutto torna subito com'era; il meteo svanisce in pochi secondi.

In `rules`, `snow` decide dove la neve si deposita e dove l'acqua si congela finché l'ambiente è attivo. `place` e `freeze` prendono ciascuno uno di quattro valori. `default` mantiene il `weather.snow` o il `weather.freeze` della dimensione e il test dei biomi freddi di vanilla. `biome` mantiene il test dei biomi freddi ma ignora un `false` nel blocco `weather` della dimensione. `any` lascia che ogni bioma riceva neve o ghiaccio, per quanto caldo sia, e ignora anche quel `false`. `never` lo impedisce. La neve cade solo con la pioggia, e l'acqua si congela anche con il tempo sereno, come in vanilla; restano necessari cielo aperto, luce del blocco sotto 10 e un terreno su cui la neve possa posarsi. Con `whenDry`, la neve si deposita anche senza pioggia, attorno a ogni giocatore, nell'area in cui il gioco aggiorna i blocchi, più o meno alla velocità con cui la pioggia ne aggiungerebbe. `melt: always` scioglie i blocchi di `meltBlocks` in cima a ogni colonna in quella stessa area, indipendentemente dalla luce o dal bioma. Uno strato di neve perde uno strato alla volta, e il ghiaccio diventa acqua, o sparisce dove `waterVaporizes` della dimensione è `true`. Ogni altro blocco nell'elenco, come `minecraft:snow_block`, viene rimosso. `meltChance` indica quanto è probabile che una colonna controllata si sciolga: con `1` una colonna vicina a un giocatore si scioglie più o meno tanto spesso quanto la pioggia vi aggiungerebbe uno strato, e il valore predefinito è sedici volte più lento. Con `melt: always`, `whenDry` non fa nulla. Non si salva nulla: quando l'ambiente si spegne, lo scioglimento si ferma dove si trova, e ciò che si è già sciolto o depositato resta così.

Un ambiente può portare anche un blocco `raids`, che modifica le [incursioni](08-game-modes.md#incursioni) della dimensione finché è attivo. Con `every`, ogni giocatore tiene il conteggio dei tick che passa dove l'ambiente è attivo. Quando raggiunge `every`, una delle incursioni indicate in `start` comincia su di lui, come se portasse il suo `omen`: nel villaggio in cui si trova, oppure attorno a lui se l'incursione ha `anywhere`. Se l'incursione non può cominciare lì, il conteggio resta pieno e l'orologio riprova ogni secondo. Ogni incursione che comincia riporta il conteggio a 0 per tutti i giocatori entro il suo `reach`, così `every` è il tempo minimo tra un'incursione e l'altra. `waves` e `points` moltiplicano il numero di ondate e i punti di ogni incursione che comincia sotto l'ambiente, comprese quelle dell'`omen` e di `/rdplserver raid`. Entrambi sono arrotondati, e un'incursione ha sempre almeno un'ondata; oltre la fine dell'elenco proprio dell'incursione, la sua ultima ondata torna di nuovo. Un'incursione conserva le ondate e i punti con cui è cominciata, anche se l'ambiente si disattiva, e vengono salvati con lei. Con `biomes`, l'orologio viene giudicato dove si trova il giocatore, mentre ondate e punti al centro dell'incursione. Dove più ambienti si sovrappongono, decide quello attivato per ultimo. Il conteggio si ferma ovunque nessun ambiente dia `every`, e viene salvato con il giocatore, un conteggio per dimensione.

| Chiave                                                 | Obbligatorio | Valore                                                                                      | Predefinito                           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | ------------------------------------------------------------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | no           | oggetto JSON                                                                                | nessuno                               | Un ambiente. Il nome è una sola parola, qualsiasi tranne `default`                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.biomes`                           | no           | elenco di nomi di biomi                                                                     | ogni bioma                            | Id di biomi come `minecraft:desert`, oppure `#tag` per un tag di bioma come `#minecraft:is_ocean`. L'ambiente vale allora solo in questi biomi                                                                                                                                                                                                                                                                                           |
| `environments.<name>.layered`                          | no           | true o false                                                                                | `false`                               | `true`: una volta attivo, l'ambiente non prende il posto della stagione o di un altro ambiente dell'intera dimensione, ma vi si sovrappone. Una chiave che omette, di `sky` o `ambience`, di `growth` o `spawning`, o un intero blocco `mobs`, `loot`, `trades` o `raids`, mantiene il valore dell'ambiente inferiore. Copre l'intera dimensione o i suoi `biomes`. Le `rules` di un ambiente così seguono le regole di uno con `biomes` |
| `environments.<name>.fade`                             | no           | numero intero di tick, da 0 a 1200                                                          | `0`                                   | Tick che il cielo impiega a entrare quando l'ambiente si attiva e a uscire quando si disattiva (uno sovrapposto o con biomi sfuma quando il giocatore lo vede iniziare o finire). Sfumano densità e colore della nebbia e colore del sole; ogni altra chiave del cielo cambia subito. `0` cambia tutto subito                                                                                                                            |
| `environments.<name>.sky`                              | no           | oggetto JSON                                                                                | nessuno                               | Chiavi del [blocco `sky`](#il-blocco-sky), tranne quelle che il mondo fissa una volta al caricamento: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` e `ambientLight`                                                                                                                                                        |
| `environments.<name>.ambience`                         | no           | oggetto JSON                                                                                | nessuno                               | Chiavi del [blocco `ambience`](#il-blocco-ambience)                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.time.windows`                     | no           | elenco di oggetti                                                                           | nessuno                               | [Finestre di tempo](#il-blocco-time) aggiunte prima di quelle della dimensione. Nessun'altra chiave `time` può essere data qui                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning`                         | no           | oggetto JSON                                                                                | nessuno                               | Le chiavi di tassi e limiti di [Spawn](09-control-1.md#spawn), più `weights`                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.spawning.weights`                 | no           | oggetto da id entità a moltiplicatore                                                       | nessuno                               | Scala il peso di quel mob in ogni elenco di spawn in cui compare; `0` gli impedisce di comparire in modo naturale                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.minDistance`             | no           | numero, da 0 a 128                                                                          | 24 di vanilla                         | La distanza minima alla quale un mob generato dal mondo può comparire vicino a un giocatore, in blocchi                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | no           | oggetto JSON                                                                                | nessuno                               | Velocità per `crops`, `saplings`, `animals` e `breeding`                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.crops`                     | no           | numero da 0 a 100                                                                           | `1`                                   | Velocità di crescita delle colture; `0` la ferma                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.saplings`                  | no           | numero da 0 a 100                                                                           | `1`                                   | Velocità di crescita dei germogli; `0` la ferma                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.mushrooms`                 | no           | numero, da 0 a 100                                                                          | `1`                                   | Quanto velocemente si diffondono i funghi piccoli; `0` lo ferma                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.animals`                   | no           | numero da 0 a 100                                                                           | `1`                                   | Quanto in fretta i cuccioli crescono; `0` li lascia cuccioli                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.breeding`                  | no           | numero da 0 a 100                                                                           | `1`                                   | Quanto in fretta finisce l'attesa dopo la riproduzione; `0` ferma la riproduzione                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.byBlock`                   | no           | oggetto da ID di blocco o `#tag` a numero                                                   | nessuno                               | Velocità di un blocco di coltura o di germoglio, o di un gruppo, al posto di `crops` o `saplings`. Un ID di blocco ha la precedenza su un tag; tra due tag vince il primo scritto                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.tooltip`                   | no           | `"off"`, `"here"`, `"year"`                                                                 | `"off"`                               | Mostra la velocità su semi, germogli e oggetti di coltura: `here` per l'ambiente in cui si trova chi lo tiene, `year` aggiunge una riga per stagione                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.waiver`                    | no           | oggetto                                                                                     | nessuno                               | Sostituisce la velocità di crescita di una pianta finché sopra di essa c'è un blocco elencato                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.blocks`             | con `waiver` | elenco di ID di blocco o `#tag`                                                             | nessuno                               | I blocchi che contano                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver.within`             | no           | numero intero da 1 a 64                                                                     | `8`                                   | Quanti blocchi sopra la pianta vengono controllati                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.scale`              | no           | numero da 0 a 100                                                                           | `1`                                   | La velocità usata al suo posto finché l'eccezione vale                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.kinds`              | no           | elenco di `crops`, `saplings`                                                               | entrambi                              | Quali tipi copre l'eccezione                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.clear`              | no           | `true` o `false`                                                                            | `false`                               | `true`: richiede che nessun blocco tra la pianta e il blocco elencato sia completamente opaco. `false`: conta il blocco qualunque cosa ci sia in mezzo                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water`                     | no           | oggetto                                                                                     | nessuno                               | Piante coperte che hanno bisogno di un fluido elencato nelle vicinanze per crescere a piena velocità                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.within`              | no           | numero intero da 1 a 16                                                                     | `4`                                   | Portata orizzontale della ricerca in blocchi; 4 è la portata della terra coltivata vanilla                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.fluids`              | no           | elenco di ID di fluido o `#tag`                                                             | `["minecraft:water"]`                 | Fluidi che contano; un fluido che scorre conta come la sua sorgente. Un elenco vuoto o inutilizzabile ripiega sull'acqua                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.kinds`               | no           | elenco di `crops`, `saplings`                                                               | entrambi                              | Quali tipi hanno bisogno d'acqua                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.blocks`              | no           | elenco di ID di blocco o `#tag`                                                             | colture e germogli                    | Se indicato, solo questi blocchi hanno bisogno d'acqua, al posto dell'insieme usuale                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.except`              | no           | elenco di ID di blocco o `#tag`                                                             | nessuno                               | Blocchi che non hanno mai bisogno d'acqua                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.scale`               | no           | numero da 0 a 1                                                                             | `0`                                   | Moltiplicatore della velocità finché manca l'acqua; `0` ferma la crescita                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.flowing`             | no           | `true` o `false`                                                                            | `true`                                | `true`: conta anche l'acqua che scorre. `false`: conta solo i blocchi sorgente                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.height`              | no           | numero intero da 0 a 4                                                                      | `1`                                   | Strati sopra e sotto la pianta che vengono cercati                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.shape`               | no           | `"box"` o `"diamond"`                                                                       | `"box"`                               | Un quadrato attorno alla pianta, o un rombo in cui le due distanze orizzontali sommate arrivano a `within`                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.farmland`            | no           | `true` o `false`                                                                            | `false`                               | `true`: la terra coltivata idratata sotto la pianta conta come acqua, quando l'acqua è un fluido elencato. `false`: non conta                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.rain`                | no           | `true` o `false`                                                                            | `false`                               | `true`: la pioggia che cade sulla pianta conta come acqua. `false`: non conta                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.bonemeal`            | no           | `true` o `false`                                                                            | `false`                               | `true`: rifiuta la farina di ossa su una pianta coperta senza acqua, e la farina non viene consumata. `false`: la farina di ossa agisce anche senza acqua, e viene consumata come di consueto                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water.waiver`              | no           | `true` o `false`                                                                            | `false`                               | `true`: toglie anche il bisogno d'acqua dove vale il `waiver` dell'ambiente. `false`: il bisogno d'acqua resta                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.breaks`              | no           | `true` o `false`                                                                            | `false`                               | `true`: fa staccare una pianta coperta senza acqua e far cadere il suo bottino alla prossima prova di crescita. `false`: una pianta coperta senza acqua semplicemente non cresce                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak`                     | no           | oggetto                                                                                     | nessuno                               | Accovacciarsi fa crescere le piante vicine; tutte le chiavi sotto sono facoltative                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.chance`              | no           | numero maggiore di 0, fino a 1                                                              | `0.25`                                | Probabilità che una pianta cresca a ogni accovacciamento                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.radius`              | no           | numero intero da 1 a 16                                                                     | `3`                                   | Blocchi per lato rispetto al giocatore                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.height`              | no           | numero intero da 0 a 2                                                                      | `1`                                   | Blocchi sopra e sotto i piedi del giocatore                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.blocks`              | no           | elenco di ID di blocco o `#name`                                                            | colture e germogli                    | Le piante che crescono (`#name` è un tag di blocco)                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.except`              | no           | elenco di ID di blocco o `#name`                                                            | nessuno                               | Blocchi che non crescono mai                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.mode`                | no           | `"bonemeal"`, `"tick"`, `"auto"`                                                            | `"bonemeal"`                          | Crescita con farina d'ossa, tick casuali, oppure farina d'ossa dove funziona e tick casuali altrove                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.ticks`               | no           | numero intero da 1 a 16                                                                     | `1`                                   | Tick casuali per pianta nelle modalità `tick` e `auto`                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.hunger`              | no           | numero da 0 a 20                                                                            | `0`                                   | Punti fame che costa un accovacciamento che ha fatto crescere qualcosa; sotto questo valore l'accovacciamento viene ignorato                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.cooldown`            | no           | numero intero da 4 a 600                                                                    | `10`                                  | Tick tra due accovacciamenti che contano                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.most`                | no           | numero intero da 1 a 256                                                                    | `64`                                  | Il massimo di piante cresciute per accovacciamento                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.particles`           | no           | `true` o `false`                                                                            | `true`                                | `true`: scintille di farina d'ossa sulle piante cresciute. `false`: nessuna scintilla                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.sound`               | no           | `true` o `false`                                                                            | `false`                               | `true`: suono della farina d'ossa sulle piante cresciute. `false`: nessun suono                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.gameModes`           | no           | elenco di `survival`, `creative`, `adventure`                                               | tutte e tre                           | Modalità di gioco per cui l'accovacciamento conta                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.items`               | no           | elenco di ID di oggetto o `#name`                                                           | nessuno                               | L'accovacciamento conta solo se un oggetto corrispondente è tenuto in una mano (`#name` è un tag di oggetto)                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.equipment`           | no           | oggetto da `head`, `chest`, `legs`, `feet`, `mainhand`, `offhand` a ID di oggetto o `#name` | nessuno                               | Ogni slot elencato deve contenere una corrispondenza                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.enchantment`         | no           | ID di incantesimo                                                                           | nessuno                               | Ogni oggetto corrispondente deve avere questo incantesimo                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.damage`              | no           | numero intero da 0 a 64                                                                     | `0`                                   | Durabilità tolta a ogni oggetto corrispondente per pianta cresciuta                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.grass`               | no           | `true` o `false`                                                                            | `false`                               | `true`: con un blocco d'erba nella mano secondaria, la terra nel raggio diventa erba. `false`: la terra non diventa erba                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.toggle`              | no           | `true` o `false`                                                                            | `false`                               | `true`: i giocatori possono attivare e disattivare l'effetto per sé con `/rdplserver sneak`. `false`: non possono farlo                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs`                             | no           | oggetto JSON                                                                                | nessuno                               | Modifica i mob finché l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.entities`                    | no           | elenco di ID di entità o di tipi                                                            | `["#monster"]`                        | ID come `minecraft:zombie`, oppure `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.except`                      | no           | elenco di ID di entità o di tipi                                                            | nessuno                               | Mob che il blocco non modifica, anche se `entities` li comprende                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.fireImmune`                  | no           | vero o falso                                                                                | `false`                               | `true`: i mob non prendono fuoco mentre l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.health`                      | no           | numero maggiore di 0                                                                        | `1`                                   | Moltiplica la salute massima                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.damage`                      | no           | numero da 0 in su                                                                           | `1`                                   | Moltiplica il danno dell'attacco in mischia                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.speed`                       | no           | numero da 0 in su                                                                           | `1`                                   | Moltiplica la velocità di camminata; `0` tiene fermo il mob                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.equipment`                   | no           | oggetto da slot a oggetto                                                                   | nessuno                               | Slot `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; viene riempito solo uno slot vuoto                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.equipment.<slot>.item`       | sì           | id oggetto                                                                                  | nessuno                               | L'oggetto dato                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | no           | numero da 0 a 1                                                                             | `0.085`                               | Probabilità che l'oggetto cada quando il mob muore                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.effects`                     | no           | elenco di oggetti                                                                           | nessuno                               | Effetti di pozione che i mob portano mentre l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.vanish`                      | no           | vero o falso                                                                                | `false`                               | `true`: i mob scompaiono quando l'ambiente finisce, a meno che non siano esenti dalla scomparsa naturale                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.targets`                     | no           | elenco di ID di entità                                                                      | nessuno                               | Mob, o `minecraft:player`, che cacciano mentre l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.effectPool`                  | no           | oggetto                                                                                     | nessuno                               | Dà a ogni mob al massimo un effetto scelto a caso da `effects`, una volta, quando l'ambiente lo raggiunge per la prima volta; come `effects`, dura quanto l'ambiente, e un mob che ha già quella pozione tiene la sua                                                                                                                                                                                                                    |
| `environments.<name>.mobs.effectPool.chance`           | no           | numero da 0 a 1                                                                             | `1`                                   | La probabilità che un mob riceva un effetto dal gruppo. Con `0.45` il 55 per cento dei mob resta senza                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effectPool.effects`          | sì           | elenco di oggetti                                                                           | nessuno                               | Il gruppo. Ogni voce accetta `potion` (obbligatorio), `amplifier` (da 0 a 255, predefinito `0`) e `weight` (numero intero da 1 in su, predefinito `1`); una voce viene scelta in proporzione al suo peso                                                                                                                                                                                                                                 |
| `environments.<name>.loot`                             | no           | oggetto di id tabella a id tabella                                                          | nessuno                               | Sostituisce ogni tabella indicata con quella data finché l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.trades`                           | no           | elenco di scambi                                                                            | nessuno                               | Voci come in [Scambi](04-crafting-loot-and-trade.md#scambi); i villici di una professione elencata offrono solo questi, fino al loro livello                                                                                                                                                                                                                                                                                             |
| `environments.<name>.trades[].profession`              | sì           | id della professione                                                                        | nessuno                               | Con `career`, `level`, `buy`, `buySecondary`, `sell` e `maxUses` come in [Scambi](04-crafting-loot-and-trade.md#scambi)                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules`                            | no           | oggetto JSON                                                                                | nessuno                               | Regole del mondo finché l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.dayLength`                  | no           | intero maggiore di 0                                                                        | propria                               | Durata di un giorno, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.weather`                    | no           | `clear`, `rain`, `thunder`                                                                  | nessuno                               | Blocca il meteo, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.weatherSpeed`               | no           | numero da 0 a 100                                                                           | `1`                                   | Velocità con cui cambia il meteo, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.thunderSpeed`               | no           | numero, da 0 a 100                                                                          | `1`                                   | Quanto in fretta finisce la calma tra un temporale e l'altro; `0` non ne avvia nessuna; vale per l'intera dimensione, quindi per stagione in un ambiente stagionale senza `biomes`                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.difficulty`                 | no           | `peaceful`…`hard`                                                                           | nessuno                               | Difficoltà, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.localDifficulty`            | no           | numero da 0 a 6.75                                                                          | di vanilla                            | Difficoltà locale                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.sleep`                      | no           | booleano                                                                                    | `true`                                | `true`: i giocatori possono dormire. `false`: nessuno può dormire                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.wakeAt`                     | no           | intero da 0 a 23999                                                                         | `0`                                   | Ora del giorno in cui finisce il sonno, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.gameRules`                  | no           | oggetto da regola di gioco a valore                                                         | nessuno                               | Regole di gioco mentre l'ambiente è attivo, solo per l'intera dimensione; una modifica salvata con `/gamerule` da un op prevale                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.daylight`                   | no           | numero, da 0 a 1                                                                            | `1`                                   | Scala la luminosità del sole come la valuta il server; `0` fa contare il giorno come notte per mob, letti e sensori, solo per l'intera dimensione                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.rain`                       | no           | `default`, `never`, `always`                                                                | `default`                             | Dove piove mentre l'ambiente è attivo; segue `biomes`. `never`: qui non cade pioggia. `always`: quando piove nel mondo piove anche qui, in ogni bioma e mai sotto forma di neve. Il meteo in sé non cambia                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow`                       | no           | oggetto                                                                                     | nessuno                               | Neve e ghiaccio mentre l'ambiente è attivo; segue `biomes`                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow.place`                 | no           | `default`, `biome`, `any`, `never`                                                          | `default`                             | Dove la neve si deposita: come dice la dimensione, solo con il test dei biomi freddi, in ogni bioma o da nessuna parte                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.freeze`                | no           | `default`, `biome`, `any`, `never`                                                          | `default`                             | Lo stesso per l'acqua che si congela                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.whenDry`               | no           | booleano                                                                                    | `false`                               | `true`: la neve si deposita anche senza pioggia, attorno ai giocatori. `false`: la neve si deposita solo con la pioggia                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.melt`                  | no           | `never`, `always`, `warm`                                                                   | `never`                               | `always` scioglie i `meltBlocks` attorno ai giocatori, indipendentemente dalla luce o dal bioma. `warm` li scioglie solo dove la temperatura, contando l'altezza e `chill`, è almeno 0.15, così le cime alte conservano la neve                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.meltChance`            | no           | numero sopra 0, fino a 1                                                                    | `0.0625`                              | Quanto è probabile che una colonna controllata si sciolga                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.meltArea`              | no           | `players`, `loaded`                                                                         | `players`                             | `players` scioglie intorno ai giocatori; `loaded` scioglie in ogni chunk caricato                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.meltBlocks`            | no           | elenco di ID di blocchi                                                                     | `["minecraft:snow", "minecraft:ice"]` | Cosa si scioglie: uno strato di neve perde uno strato, il ghiaccio diventa acqua (nulla con `waterVaporizes`), ogni altro blocco viene rimosso                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids`                            | no           | oggetto JSON                                                                                | nessuno                               | Modifica le incursioni: `every`, `start`, `waves` e `points`                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.every`                      | no           | intero maggiore di 0                                                                        | nessuno                               | Tick che un giocatore passa qui prima che un'incursione cominci su di lui. Richiede `start`                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.raids.start`                      | con `every`  | id di incursione o elenco di id                                                             | nessuno                               | L'incursione che l'orologio avvia, o le incursioni tra cui sceglie a caso                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.waves`                      | no           | numero maggiore di 0, fino a 100                                                            | `1`                                   | Moltiplica quante ondate manda un'incursione                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.points`                     | no           | numero da 0 a 100                                                                           | `1`                                   | Moltiplica i punti che paga un'incursione vinta                                                                                                                                                                                                                                                                                                                                                                                          |

Qualsiasi altra chiave in un ambiente, o una delle chiavi `sky` qui sopra, viene ignorata con un errore nel log. Un mondo salvato con un ambiente che il pack non nomina più torna all'aspetto proprio della dimensione.

### Stagioni

*dimensioni*

Una stagione è un ambiente, e `seasons` attiva e disattiva gli ambienti della dimensione in un ciclo annuale.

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

Ogni voce di `order` indica un ambiente, oppure un elenco di nomi da commutare insieme, e le voci si alternano, ciascuna per `days` giorni, prima che il ciclo ricominci. Un elenco può contenere un solo ambiente che copre l'intera dimensione; gli altri richiedono `biomes`, come `autumnlocal` qui sopra. Il blocco `environments` deve stare nello stesso file della dimensione.

Un giorno equivale a 24000 tick dell'orologio del mondo principale, lo stesso giorno che conta il trigger di carta `day`, in qualunque dimensione si trovino le stagioni. Il giorno 0 inizia la prima stagione. Il server controlla una volta al secondo, che la dimensione sia caricata o no: quando la stagione cambia, disattiva gli ambienti della precedente e attiva quelli della successiva, e scrive nel log `Dimension X enters the season 'name' on day N`, con il primo nome della voce. Tocca solo i nomi elencati in `order`.

Un comando o un letto che sposta l'orologio sposta anche la stagione, e un mondo si carica nella stagione a cui appartiene il suo giorno. Un ambiente commutato a mano resta fino al successivo cambio di stagione. Un ambiente di bioma si sovrappone alle impostazioni proprie della dimensione, non alla stagione, quindi ripete ogni tinta che vuole conservare. `rules.weatherSpeed` agisce solo nel mondo principale o in una dimensione con `weather.cycle`.

Una traccia dà a un gruppo di biomi un ciclo proprio, al posto di `order`:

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

`exclude` elenca i biomi, per nome o `#tag` come fa `biomes`, nei quali gli ambienti stagionali non si applicano alla crescita delle piante né alle tinte di erba, fogliame e betulla: nessuna velocità di crescita da una stagione, che sia la sua, quella di una traccia o quella di un ambiente di bioma, e il colore del bioma semplice. La tinta propria della dimensione e un ambiente che attivi a mano restano attivi, e il cielo segue la stagione come prima. Lo stesso vale per i blocchi `rules`, `spawning` e `raids` della stagione, a meno che `excludeRules` non sia `true`: in tal caso anche i biomi esclusi non ricevono nessuno di questi da una stagione. `exclude` ha la precedenza su una traccia che nomina lo stesso bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Chiave                 | Obbligatorio  | Valore                                          | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------- | ------------- | ----------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | no            | oggetto JSON                                    | nessuno     | Attiva e disattiva gli ambienti della dimensione in un ciclo annuale                                                                                                                                                                                                                                                                                              |
| `seasons.days`         | con `seasons` | intero maggiore di 0                            | nessuno     | Giorni di durata di ogni stagione                                                                                                                                                                                                                                                                                                                                 |
| `seasons.start`        | no            | numero intero                                   | 0           | Giorni di cui il ciclo viene spostato in avanti; un valore negativo lo sposta indietro                                                                                                                                                                                                                                                                            |
| `seasons.clock`        | no            | `worldTime`, `totalTime`, `ownDay`              | `worldTime` | Su cosa contano i giorni le stagioni: il tempo dell'Overworld, i tick eseguiti dal mondo, oppure un contatore dei giorni proprio e salvato                                                                                                                                                                                                                        |
| `seasons.tracks`       | no            | elenco di oggetti traccia                       | nessuno     | Biomi che seguono un ciclo proprio. Ogni traccia ha `biomes` (obbligatorio, un elenco di id di bioma), `days` (sopra 0, predefinito `seasons.days`) e `order` (obbligatorio, come `seasons.order`). Un ambiente che una traccia nomina non può essere anche in `seasons.order` o in un'altra traccia; una traccia che lo viola viene registrata nel log e saltata |
| `seasons.order`        | con `seasons` | elenco di nomi di ambienti o di elenchi di nomi | nessuno     | Le stagioni a turno. Una voce che è un elenco commuta i suoi ambienti insieme                                                                                                                                                                                                                                                                                     |
| `seasons.exclude`      | no            | elenco di nomi di biomi                         | nessuno     | Biomi in cui le stagioni non cambiano la velocità di crescita né la tinta di erba, fogliame e betulle                                                                                                                                                                                                                                                             |
| `seasons.excludeRules` | no            | booleano                                        | `false`     | `true`: i blocchi `rules`, `spawning` e `raids` di una stagione sono esclusi anche nei biomi esclusi. `false`: si applicano                                                                                                                                                                                                                                       |

### Orologio delle stagioni

*oggetti*

Un oggetto con `seasonClock` è un orologio delle stagioni. Il suo modello legge la stagione con due predicati, e un clic destro dice a chi lo regge la stagione e il giorno in corso.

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

E il suo modello, `assets/mypack/models/item/season_clock.json`, con un'immagine per ciascuna di quattro stagioni:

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

| Chiave                  | Obbligatorio | Valore                | Predefinito            | Cosa fa                                                                                             |
| ----------------------- | ------------ | --------------------- | ---------------------- | --------------------------------------------------------------------------------------------------- |
| `seasonClock`           | no           | `true` oppure oggetto | nessuno                | Rende l'oggetto un orologio delle stagioni. `true` legge la dimensione in cui si trova chi lo regge |
| `seasonClock.dimension` | no           | id della dimensione   | quella di chi lo regge | Di quale dimensione mostra le stagioni                                                              |
| `seasonClock.message`   | no           | booleano              | `true`                 | `true`: un clic destro dice a chi lo regge la stagione e il giorno in corso. `false`: non lo dice   |

| Predicato     | Valore                 | Cosa fa                                                                                                                                                            |
| ------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:year`   | decimale da 0 fino a 1 | A che punto è l'anno: il numero della stagione più la parte dei suoi giorni già passata, diviso per il numero di stagioni. 0 dove la dimensione non ha stagioni    |
| `rdpl:season` | intero da 0            | Il numero della stagione, 0 per la prima voce di `order`. Serve a scegliere le immagini per stagione invece che per frazione. 0 dove la dimensione non ha stagioni |

Una sostituzione vale quando il predicato raggiunge il suo valore, e vince l'ultima che vale: si elencano quindi dal più basso al più alto, come fa la bussola di localizzazione con `angle`. Dove la dimensione non ha stagioni, il messaggio lo dice.

### Sensore delle stagioni

*blocchi*

Un blocco di tipo `seasonSensor` emette un segnale redstone in base alla stagione di una dimensione, e un comparatore legge lo stesso numero. Controlla l'orologio ogni 100 tick.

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

E il suo blockstate, `assets/mypack/blockstates/season_sensor.json`, con una voce per ogni potenza da 0 a 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Chiave                   | Obbligatorio  | Valore                                           | Predefinito                           | Cosa fa                                                                                                                                                      |
| ------------------------ | ------------- | ------------------------------------------------ | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasonSensor`           | con quel tipo | oggetto                                          | nessuno                               | Un blocco che emette un segnale redstone in base alla stagione                                                                                               |
| `seasonSensor.dimension` | no            | id della dimensione                              | quella del blocco stesso              | Di quale dimensione legge le stagioni                                                                                                                        |
| `seasonSensor.output`    | no            | oggetto, nome della stagione e potenza da 1 a 15 | ripartizione uniforme tra le stagioni | La potenza di ogni stagione. Una stagione omessa riceve `(indice + 1) * 15 / numero`, arrotondato per difetto: con quattro stagioni si ottiene 3, 7, 11 e 15 |
| `seasonSensor.others`    | no            | intero da 0 a 15                                 | ripartizione uniforme                 | La potenza di ogni stagione che `output` omette. `0` non ne dà nessuna                                                                                       |

La potenza è lo stato del blocco `power`, quindi il blockstate ha bisogno di una variante per ciascuno dei suoi 16 valori. Una dimensione senza stagioni lo lascia a 0. Una stagione in `output` prende il nome del primo ambiente della sua voce in `order`.

### Pianeti di Ad Astra

*dimensioni*

`<namespace>/dimensions/*.json`

Un blocco `adastra` in un file di dimensione fa di quella dimensione un pianeta o una luna sulla schermata dei pianeti di Ad Astra, così un razzo può volarci. Serve Ad Astra installato e senza di lui il blocco non fa nulla: viene saltato e il log lo dice. Lo prende solo una dimensione che il pack crea da sé, non una già esistente come `minecraft:overworld`. Tutto il resto, cielo, fisica, tempo e meteo, resta della dimensione e funziona allo stesso modo con o senza Ad Astra. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) contiene un pack funzionante.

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

| Chiave           | Obbligatoria | Valore                      | Predefinito          | Cosa fa                                                                                                                                                                                                                                                                         |
| ---------------- | ------------ | --------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | no           | `planet`, `moon`, `station` | `planet`             | Cos'è la dimensione. Una [stazione](#stazioni-spaziali-di-ad-astra) ha una sezione propria. `asteroids` viene saltata, perché Ad Astra non ha una dimensione per gli asteroidi                                                                                                  |
| `parent`         | per una luna | nome                        | `sol` per un pianeta | Il sistema stellare di un pianeta: `sol` per il Sistema Solare proprio di Ad Astra, oppure un [sistema stellare del pack](#sistemi-stellari-di-ad-astra) per id (`mypack:ember`) o per percorso nel namespace della dimensione. Per una luna, il suo pianeta, per id o percorso |
| `tier`           | no           | numero intero               | `1`                  | Il tier del razzo che il pianeta richiede                                                                                                                                                                                                                                       |
| `minTier`        | no           | numero intero               | `tier`               | Il tier più basso del razzo che può atterrare. Se sono impostati entrambi, decide questo                                                                                                                                                                                        |
| `reachable`      | no           | vero o falso                | `true`               | `true`: viene scritto un pianeta, quindi compare sulla schermata e un razzo può andarci. `false`: non viene scritto nessun pianeta, quindi non compare sulla schermata e nessun razzo ci va. Occupa comunque il suo posto sulla mappa                                           |
| `launchFrom`     | no           | elenco di id di dimensione  | nessuno              | Altre dimensioni da cui un razzo può partire per raggiungere questo pianeta. Una voce che non è un id viene ignorata con un errore                                                                                                                                              |
| `solarEnergy`    | no           | decimale, 0 o più           | `1.0`                | Resa dei pannelli solari. `1.0` è quella dell'Overworld                                                                                                                                                                                                                         |
| `exitHeight`     | no           | numero intero, sopra 0      | vedi sotto           | L'altezza a cui un razzo che lascia questa dimensione se ne va                                                                                                                                                                                                                  |
| `landingHeight`  | no           | numero intero, sopra 0      | vedi sotto           | L'altezza a cui arriva un giocatore                                                                                                                                                                                                                                             |
| `fuelMultiplier` | no           | decimale, 0 o più           | `1.0`                | Carburante bruciato da un razzo che parte da qui                                                                                                                                                                                                                                |

Il blocco accetta anche le [chiavi della mappa](#chiavi-della-mappa-ad-astra), che collocano il corpo sulla mappa del sistema stellare.

| Chiave di `atmosphere` | Obbligatoria | Valore              | Predefinito | Cosa fa                                                                                                                                                                                                                                                       |
| ---------------------- | ------------ | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`           | no           | vero o falso        | `false`     | `true`: i giocatori respirano senza tuta. `false`: serve una tuta                                                                                                                                                                                             |
| `temperature`          | no           | decimale, da -1 a 1 | `0`         | `0` è 22 gradi Celsius, `1` è 71 e `-1` è -51, con i valori tra questi distribuiti in modo uniforme da ciascun lato. Oltre quell'intervallo resta fermo al limite                                                                                             |
| `corrosive`            | no           | vero o falso        | `false`     | `true`: cade pioggia acida. I biomi della dimensione entrano nel tag `ad_astra:has_acid_rain` di Ad Astra, quindi `biomes.source` deve essere `single` o `list`; con qualsiasi altra sorgente nessuno entra e il log lo dice. `false`: non cade pioggia acida |

La gravità è `physics.gravity` della dimensione per 9.807, e la applica Ad Astra. Ogni pianeta o luna ottiene anche una dimensione di orbita vuota, `<namespace>:<path>_orbit`, che un razzo raggiunge salendo: niente ossigeno, niente gravità, -270 gradi e una potenza solare di 32. Un corpo che non può essere scritto, perché la sua dimensione non è una che il pack genera o la sua orbita non può essere creata, non ottiene un pianeta, e il log dice perché.

**Altezze.** Ad Astra usa un'unica altezza fissa, 600 (la sua impostazione `atmosphereLeave`), per lasciare un pianeta, atterrare, arrivare dall'orbita e cadere fuori dall'orbita. Un `exitHeight` o un `landingHeight` omesso è il maggiore tra 600 e il limite massimo di costruzione della dimensione più 280, che tiene il razzo di una dimensione alta sopra il suo limite di costruzione. Un valore pari o inferiore a 0 viene segnalato nel log e si usa il predefinito. Il nascondimento è solo visivo: con un `exitHeight` sopra 600 il razzo e il suo passeggero non vengono disegnati tra 600 e l'altezza di uscita, e con uno sotto 600 non si nascondono mai.

**Nomi.** Ad Astra mostra un pianeta con la chiave di lingua `planet.<namespace>.<path>`, e la sua orbita con `planet.<namespace>.<path>_orbit`. Un sistema stellare usa `solar_system.<namespace>.<path>`. Mettile nel file di lingua del pack.

### Sistemi stellari di Ad Astra

*dimensioni*

`<namespace>/celestial/*.json`

Un file qui è un sistema stellare, oppure un pianeta, una luna o una cintura di asteroidi che sta sulla mappa di un sistema stellare del pack senza un posto dove atterrare. Serve Ad Astra installato e senza di lui i file vengono ignorati. Un corpo su cui si può atterrare è una dimensione con un [blocco `adastra`](#pianeti-di-ad-astra), che si colloca da sola con le stesse chiavi della mappa. Le aggiunte alla mappa vengono disegnate solo sui sistemi stellari del pack. Intorno a `sol` Ad Astra disegna il proprio Sistema Solare a partire dai dati dei suoi pianeti, quindi un corpo solo mappa lì non viene disegnato.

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

| Chiave     | Obbligatoria | Valore                                  | Predefinito | Cosa fa                                                                                                                                       |
| ---------- | ------------ | --------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`     | sì           | `system`, `planet`, `moon`              |             | Cosa crea il file. `subsystem` e `override` vengono saltate con una nota nel log, e ogni altro valore resta fuori dalla mappa                 |
| `star`     | no           | oggetto                                 |             | La stella di un sistema, disegnata al centro. Prende `icon`, predefinita l'immagine del sole di Ad Astra, e `relativeSize`, predefinito `1.0` |
| `requires` | no           | elenco di id di mod o namespace di pack | nessuno     | Il file viene saltato se non sono presenti tutti                                                                                              |

Un `system` prende anche `name` e `ringColor`. Un pianeta o una luna prende le chiavi della mappa qui sotto. Un corpo il cui sistema stellare non è definito da nessun file di `celestial/` viene lasciato fuori dalla mappa, e il log lo dice. Le chiavi scritte per 1.12.2 che questa versione non legge (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`) vengono saltate con una nota nel log.

### Chiavi della mappa (Ad Astra)

*dimensioni*

Ogni corpo, sia un file di `celestial/` sia un blocco `adastra` di una dimensione, si colloca sulla mappa con queste chiavi.

| Chiave         | Obbligatoria | Valore                 | Predefinito                                                       | Cosa fa                                                                                                                                                                                                                    |
| -------------- | ------------ | ---------------------- | ----------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | no           | testo                  | il nome del file o della dimensione                               | Il nome con cui un `parent` può indicare il corpo, oltre al suo id e al suo percorso. Un nome vuoto lascia il corpo fuori dalla mappa                                                                                      |
| `parent`       | per una luna | nome                   | `sol` per un pianeta                                              | Il sistema stellare intorno a cui gira un pianeta, o il pianeta intorno a cui gira una luna, per id, percorso o `name`. Una luna senza genitore viene lasciata fuori dalla mappa                                           |
| `icon`         | no           | percorso di texture    | l'immagine di Marte di Ad Astra, o quella della luna per una luna | L'immagine sulla mappa                                                                                                                                                                                                     |
| `relativeSize` | no           | decimale               | `1.0`, per una luna `0.2667`                                      | La sua dimensione sulla mappa                                                                                                                                                                                              |
| `distance`     | no           | decimale               | `1.0`, per una luna `13`                                          | Quanto è lontano il suo giro                                                                                                                                                                                               |
| `orbitTime`    | no           | decimale               | `1.0`, per una luna `100`                                         | Quanto dura un'orbita sulla mappa. `0` o meno la tiene ferma                                                                                                                                                               |
| `phaseShift`   | no           | decimale, radianti     | `0`                                                               | Da dove, lungo la sua orbita, parte                                                                                                                                                                                        |
| `ring`         | no           | percorso di texture    | nessuno                                                           | Un'immagine del solo anello, vista di sbieco e più larga che alta, disegnata intorno al corpo sulla mappa, dietro e davanti a lui                                                                                          |
| `ringSize`     | no           | decimale, da 0.1 in su | `2.5`                                                             | La larghezza dell'anello come multiplo della larghezza del corpo sulla mappa                                                                                                                                               |
| `ringFront`    | no           | testo                  | `bottom`                                                          | Quale metà dell'immagine `ring` passa davanti al corpo: `bottom`, `top`, `left` o `right`. Ogni altro valore viene segnalato nel log e si usa `bottom`                                                                     |
| `ringColor`    | no           | colore esadecimale     | `19E599`                                                          | La linea dell'orbita                                                                                                                                                                                                       |
| `beltWidth`    | no           | decimale, da 0 in su   | `0`                                                               | Sopra `0` il corpo è una cintura di asteroidi: una fascia di quella larghezza, nelle unità di `distance`, centrata sulla sua orbita e orlata e riempita con `ringColor`, senza corpo disegnato e nulla che le giri intorno |

**Cinture di asteroidi.** Ad Astra non ha una dimensione per gli asteroidi, quindi una cintura viene disegnata solo sulla mappa. Dai a un file di `celestial/` `beltWidth`, come nell'ultimo esempio della sezione sui sistemi stellari. Una dimensione il cui blocco `adastra` dice `"kind": "asteroids"` viene saltata come pianeta, e la dimensione in sé si carica comunque come dimensione normale.

### Stazioni spaziali di Ad Astra

*dimensioni*

`<namespace>/dimensions/*.json`

Un file di dimensione il cui blocco `adastra` ha `kind: "station"` permette ai giocatori di costruire una stazione spaziale in orbita intorno a un pianeta o una luna del pack, tramite il pulsante "+" sulla schermata dei pianeti di Ad Astra. Serve Ad Astra installato e senza di lui il blocco viene saltato e il log lo dice.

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

| Chiave      | Obbligatoria | Valore                            | Predefinito                                         | Cosa fa                                                                                                          |
| ----------- | ------------ | --------------------------------- | --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `kind`      | sì           | `station`                         |                                                     | Rende il file una stazione                                                                                       |
| `parent`    | sì           | nome                              |                                                     | Il pianeta o la luna che orbita: uno raggiungibile che una dimensione del pack crea, per id o percorso           |
| `tier`      | no           | numero intero                     | quello del pianeta genitore                         | Il tier del razzo che raggiunge la stazione                                                                      |
| `minTier`   | no           | numero intero                     | `tier`                                              | Lo stesso, e decide quando sono impostati entrambi                                                               |
| `recipe`    | no           | oggetto di ingrediente e quantità | la ricetta della stazione `earth_orbit` di Ad Astra | Quanto costa costruire la stazione. Un ingrediente è `namespace:item` o `#namespace:tag`, una quantità è 1 o più |
| `structure` | no           | id di struttura                   | `ad_astra:space_station`                            | La struttura costruita in orbita                                                                                 |

Il mondo della stazione è sempre un mondo di orbita vuoto di RDPL con un intervallo di costruzione da -64 a 320, quindi `terrain` e `biomes` vengono ignorati con un errore nel log. La stazione è un'orbita come quella di un pianeta: niente ossigeno, niente gravità, -270 gradi e una potenza solare di 32. La chiave della dimensione è quella della stazione, e il suo nome viene da `planet.<namespace>.<path>`.

**Che cosa una stazione non fa.**

- Una stazione non compare sulla mappa di Ad Astra. Ad Astra la elenca nella pagina del pianeta.
- Un id di oggetto in una `recipe` viene controllato solo nella forma. Se un oggetto è sconosciuto, Ad Astra rifiuta l'intera ricetta al ricaricamento.
- Un ingrediente con metadati (`namespace:item:meta`) o un nome nudo del dizionario dei minerali viene rifiutato, una chiave alla volta, e il log lo dice.
- `showName` e `checklist` non hanno effetto.
- Una stazione rifiutata, con un `parent` errato o una seconda stazione su un genitore che ne ha già una, si carica comunque come dimensione vuota semplice, senza voce di pianeta.

**Cielo.** Lasciata così, una stazione prende questo cielo da Ad Astra:

| Parte          | Predefinito                                                                                                      |
| -------------- | ---------------------------------------------------------------------------------------------------------------- |
| Sole           | Il sole di Ad Astra, dimensione 9, che attraversa il cielo con l'ora del giorno                                  |
| Corpo genitore | L'`icon` del genitore sulla mappa, o l'immagine della luna di Ad Astra senza una, dimensione 80, fisso nel cielo |
| Stelle         | 13000, a luminosità 0.6                                                                                          |
| Nuvole         | Disegnate                                                                                                        |
| Nebbia, meteo  | Nessuno                                                                                                          |

Quando la dimensione imposta una chiave di aspetto del cielo, viene disegnato il cielo di RDPL e il pack disegna il corpo genitore da sé tramite `sky.bodies`.

## Portali e varchi

*il mondo*

`<namespace>/blocks/*.json`

Un portale è una normale definizione di blocco, quindi vale la stessa regola sul percorso e ogni variante è un blocco portale.

Un blocco `portal` contiene una sezione `portal`:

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

| Chiave            | Obbligatorio | Valore                                         | Predefinito           | Cosa fa                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | ------------ | ---------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | sì           | id di dimensione                               |                       | Dove ti manda                                                                                                                                                                                                                                                                                                                                             |
| `returnDimension` | no           | id di dimensione                               | `minecraft:overworld` | Dove ti rimanda indietro, o il ripiego quando `returnTo` è `origin` e l'origine è sconosciuta o non c'è più                                                                                                                                                                                                                                               |
| `returnTo`        | no           | `fixed` o `origin`                             | `fixed`               | `fixed` ti rimanda sempre a `returnDimension`. `origin` ti rimanda alla dimensione da cui sei venuto, Nether ed End compresi                                                                                                                                                                                                                              |
| `landing`         | no           | `surface` o `same`                             | `surface`             | `surface` arriva sul blocco solido più alto. `same` arriva alla stessa altezza da cui sei partito, scalata come le dimensioni scalano le distanze, in una stanza ricavata attorno al portale con un pavimento sotto                                                                                                                                       |
| `torches`         | no           | booleano                                       | `false`               | `true`: con `landing` `same` e `platform` a `true`, due torce vengono messe negli angoli della stanza di atterraggio. `false`: non viene messa nessuna torcia.                                                                                                                                                                                            |
| `useRange`        | no           | intero, blocchi                                | `0`                   | Se sopra 0, il giocatore deve stare all'altezza del portale e a non più di questo numero di blocchi da esso per usarlo. `0` disattiva la regola                                                                                                                                                                                                           |
| `mounted`         | no           | booleano                                       | `true`                | `true`: un giocatore in sella a qualcosa può usarlo. `false`: non può usarlo                                                                                                                                                                                                                                                                              |
| `entities`        | no           | `players`, `all` o un elenco di nomi di entità | `players`             | Chi può entrare. `players`: solo i giocatori. `all`: ogni entità. Un elenco come `["minecraft:pig"]`: i giocatori e quelle entità. Le entità diverse dai giocatori ignorano `allow`, `gate` e il messaggio di montatura, e attendono `cooldown` prima di passare di nuovo                                                                                 |
| `gate`            | no           | nome del varco                                 | nessuno               | Un varco che deve essere aperto per passare                                                                                                                                                                                                                                                                                                               |
| `cooldown`        | no           | intero, tick                                   | `60`                  | Tempo di attesa prima che lo stesso giocatore possa riusarlo                                                                                                                                                                                                                                                                                              |
| `platform`        | no           | booleano                                       | `true`                | `true`: costruisce una piattaforma di atterraggio all'arrivo. Con `landing` `same` è il pavimento della stanza di atterraggio. `false`: non ne viene costruita nessuna                                                                                                                                                                                    |
| `platformBlock`   | no           | nome del blocco                                | `stone`               | Di cosa è fatta quella piattaforma                                                                                                                                                                                                                                                                                                                        |
| `sound`           | no           | nome del suono                                 | nessuno               | Riprodotto al passaggio. Vedi [nomi dei suoni](11-reference.md#elenchi-di-valori)                                                                                                                                                                                                                                                                         |
| `owned`           | no           | booleano                                       | `true`                | `true`: solo chi lo ha acceso o costruito può romperlo, ed è immune alle esplosioni. `false`: chiunque può romperlo, e non è immune alle esplosioni                                                                                                                                                                                                       |
| `walkIn`          | no           | booleano                                       | `false`               | `true`: camminando dentro il blocco si viaggia, come con un portale del Nether. `false`: si usa a mano                                                                                                                                                                                                                                                    |
| `allow`           | no           | `owner`, `team` o `everyone`                   | `everyone`            | Chi può usarlo. `owner`: solo il giocatore che lo ha acceso o costruito. `team`: il proprietario e i giocatori nella squadra del tabellone del proprietario. `everyone`: qualsiasi giocatore. Un portale senza proprietario registrato, come uno acceso da un fluido, ammette tutti. Un giocatore respinto riceve "This portal belongs to another player" |

### Telai del portale

*portali e varchi*

`<namespace>/portalframes/*.json`

Il percorso del file è il nome di registro del telaio, che una dimensione poi indica in `frames`.

Un telaio è il disegno di ciò che il giocatore deve costruire, e nient'altro: dice quali blocchi formano il bordo e dove si trova il vuoto, e non dice nulla su dove porti il portale. È voluto, perché una dimensione rivendica un telaio invece di possederlo, e due dimensioni possono rivendicare lo stesso.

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

| Chiave      | Obbligatorio | Valore                              | Predefinito      | Cosa fa                                                                                                               |
| ----------- | ------------ | ----------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------- |
| `name`      | no           | stringa                             | il nome del file | Il nome usato nel log                                                                                                 |
| `axis`      | no           | `vertical`, `horizontal` o `both`   | `vertical`       | Se sta in piedi come un portale del Nether, giace in piano come un portale dell'End, oppure può fare entrambe le cose |
| `legend`    | sì           | oggetto da un carattere a un blocco | nessuno          | I blocchi che le righe possono usare. Un nome di blocco con stati viene letto come in ogni altro punto                |
| `rows`      | sì           | elenco di stringhe                  | nessuno          | Il disegno, con la riga in alto per prima                                                                             |
| `maxWidth`  | no           | intero                              | `21`             | Vuoto più largo a cui può estendersi un `*`                                                                           |
| `maxHeight` | no           | intero                              | `21`             | Vuoto più alto a cui può estendersi un `*`                                                                            |

Tre caratteri non sono blocchi. `.` è il vuoto in cui si trova il portale, e un telaio che ne è privo viene rifiutato. Lo spazio è una cella che al telaio non interessa, quindi una cornice a forma di L si disegna lasciando vuoti gli angoli. `*` si ripete: una riga composta solo da `*` ripete la riga sopra tante volte quante ne ha costruite il giocatore, e un `*` dentro una riga ripete allo stesso modo il carattere che lo precede. Può ripetersi anche zero volte, quindi il disegno letto cancellando ogni `*` è la cosa più piccola che si accende, e i massimi indicati sopra sono la più grande. Un disegno senza alcun `*` è esatto, e il giocatore deve costruire quello e nient'altro.

Un telaio verticale viene riconosciuto su entrambi gli assi orizzontali e in entrambi i versi, quindi non importa verso dove fosse rivolto chi lo ha costruito. Uno orizzontale viene riconosciuto in tutte e quattro le rotazioni.

**Quanto può essere grande lo decide il pack.** `maxWidth` e `maxHeight` sono il vuoto più grande a cui si estende un `*`, e qualsiasi misura inferiore fino al minimo viene accettata, quindi un pack decide se il suo varco arriva al massimo a 21, come in vanilla, o a 4. Il minimo è la taglia di un giocatore: un telaio in piedi viene rifiutato se il suo vuoto non può essere almeno 1 di larghezza e 2 di altezza, uno in piano almeno 1 per 1, e un disegno che non può mai arrivarci viene rifiutato al caricamento con una riga nel log, invece di diventare un telaio che nessuno può attraversare.

**Un telaio costa di più da cercare quanto più può estendersi.** Un `*` di riga e un `*` di colonna insieme significano che si provano tutte le combinazioni fino ai due massimi, quindi un telaio che si estende in entrambe le direzioni fino a 21 equivale a 441 disegni. La ricerca si interrompe invece di bloccarsi e lo segnala nel log: è il segnale per abbassare un massimo o eliminare uno degli allungamenti.

**Nulla impedisce che un telaio sia di ossidiana e venga acceso con l'acciarino, ma in quel caso il telaio ha la precedenza.** Un telaio viene cercato prima che l'oggetto faccia il suo lavoro, quindi un telaio simile apre la dimensione del pack dove ci sarebbe stato un portale del Nether. Scegli un altro blocco o un altro accenditore per lasciare in pace il portale di vanilla.

### Aprire una dimensione con un telaio

*portali e varchi*

`<namespace>/dimensions/*.json`

Una dimensione si apre tramite un telaio se contiene una sezione `portal`. Il telaio e ciò che lo accende, insieme, scelgono la dimensione, quindi una stessa forma di telaio può condurre a più luoghi a seconda di cosa lo ha acceso.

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

| Chiave            | Obbligatorio | Valore                                         | Predefinito                 | Cosa fa                                                                                                                                                                                                                                                                                       |
| ----------------- | ------------ | ---------------------------------------------- | --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | sì           | elenco di nomi di telai                        | nessuno                     | I telai che aprono questa dimensione                                                                                                                                                                                                                                                          |
| `ignitedBy`       | no           | nome dell'oggetto                              | `minecraft:flint_and_steel` | Ciò che un giocatore tiene in mano per accenderne uno                                                                                                                                                                                                                                         |
| `ignitedByFluid`  | no           | nome di blocco fluido                          | nessuno                     | Un blocco di fluido che si ferma nell'apertura del telaio o vi scorre dentro accende il portale. Con `ignitedBy` impostato, basta uno dei due per accenderlo. Con `ignitedBy` omesso, accende solo il fluido                                                                                  |
| `lightGate`       | no           | nome del varco                                 | nessuno                     | Un varco che deve essere aperto per il giocatore che accende il telaio, altrimenti il telaio non si accende. Una dimensione con `lightGate` non può essere accesa da `ignitedByFluid`, perché un fluido non ha un giocatore da controllare                                                    |
| `color`           | no           | colore esadecimale                             | bianco                      | Il colore con cui è disegnato il portale                                                                                                                                                                                                                                                      |
| `return`          | no           | `built`, `player` o `none`                     | `built`                     | Se viene fornita una via di ritorno, costruita dal giocatore, o nessuna                                                                                                                                                                                                                       |
| `gate`            | no           | nome del varco                                 | nessuno                     | Un varco che deve essere aperto per passare                                                                                                                                                                                                                                                   |
| `cooldown`        | no           | intero, tick                                   | `60`                        | Tempo di attesa prima che lo stesso giocatore possa passare di nuovo                                                                                                                                                                                                                          |
| `returnDimension` | no           | id di dimensione                               | `minecraft:overworld`       | Dove ti rimanda indietro, o il ripiego quando `returnTo` è `origin` e l'origine è sconosciuta o non c'è più                                                                                                                                                                                   |
| `returnTo`        | no           | `fixed` o `origin`                             | `fixed`                     | `fixed` ti rimanda sempre a `returnDimension`. `origin` ti rimanda a dove eri, Nether ed End compresi                                                                                                                                                                                         |
| `landing`         | no           | `surface` o `same`                             | `surface`                   | `same` arriva all'altezza da cui sei partito, in una stanza con un pavimento                                                                                                                                                                                                                  |
| `sameHeight`      | no           | `absolute` o `window`                          | `absolute`                  | Con `landing` `same`: `absolute` mantiene l'altezza da cui sei partito, trattenuta tra il pavimento e il soffitto del mondo d'arrivo. `window` aggiunge anche lo scarto di terreno del mondo d'arrivo, per un mondo Rubic le cui terre sono più alte o più basse del mondo da cui sei partito |
| `avoidStructures` | no           | booleano                                       | `false`                     | `true`: l'arrivo si allontana da una struttura che rinasce e dal sito di un dungeon. `false`: può atterrare dentro una. In ogni caso un arrivo non sovrascrive mai un baule, uno spawner o un blocco infrangibile, e si sposta di lato quando il suo telaio vi finirebbe dentro               |
| `torches`         | no           | booleano                                       | `false`                     | `true`: con `landing` `same` e `platform` a `true`, due torce nella stanza. `false`: nessuna torcia                                                                                                                                                                                           |
| `useRange`        | no           | intero, blocchi                                | `0`                         | Se sopra 0, il giocatore deve stare vicino all'altezza del portale per usarlo                                                                                                                                                                                                                 |
| `mounted`         | no           | booleano                                       | `true`                      | `true`: un giocatore in sella a qualcosa può usarlo. `false`: non può usarlo                                                                                                                                                                                                                  |
| `entities`        | no           | `players`, `all` o un elenco di nomi di entità | `players`                   | Chi può entrare. `players`: solo i giocatori. `all`: ogni entità. Un elenco come `["minecraft:pig"]`: i giocatori e quelle entità. Le entità diverse dai giocatori ignorano `allow` e `gate`                                                                                                  |
| `platform`        | no           | booleano                                       | `true`                      | `true`: costruisce una piattaforma di atterraggio all'arrivo. Con `landing` `same` è il pavimento della stanza di atterraggio. `false`: non ne viene costruita nessuna                                                                                                                        |
| `platformBlock`   | no           | nome del blocco                                | `stone`                     | Di cosa è fatta quella piattaforma                                                                                                                                                                                                                                                            |
| `sound`           | no           | nome del suono                                 | nessuno                     | Riprodotto al passaggio. Vedi [nomi dei suoni](11-reference.md#elenchi-di-valori)                                                                                                                                                                                                             |
| `owned`           | no           | booleano                                       | `false`                     | `true`: solo chi lo ha acceso può romperlo, ed è immune alle esplosioni. `false`: chiunque può romperlo                                                                                                                                                                                       |
| `allow`           | no           | `owner`, `team` o `everyone`                   | `everyone`                  | Chi può usarlo. `owner`: solo il giocatore che lo ha acceso. `team`: il proprietario e i giocatori nella squadra del tabellone del proprietario. `everyone`: qualsiasi giocatore. Un portale senza proprietario registrato ammette tutti                                                      |

Il blocco che sta nel vuoto del telaio non lo scrive il pack. A una dimensione con una sezione `portal` ne viene dato uno proprio, disegnato con la texture del portale del gioco sotto `color`, in cui si entra camminando invece di usarlo con la mano, e infrangibile. Il colore moltiplica la texture, come fa un `tintindex`, quindi `#C77DFF` mantiene il viola del Nether e `#4CFFB0` lo rende velenoso. Per un portale che non ha affatto la texture vanilla, scrivi un normale blocco `portal` tuo con la sua texture, disegnata come [mappa di pixel](03-blocks-and-items-1.md#texture-scritte-come-mappe-di-pixel) se vuoi, dove `tint` può sfumare fra due colori.

`return` decide cosa succede dall'altra parte. `built` costruisce lo stesso telaio, della dimensione costruita dal giocatore, e lo accende, che è il comportamento di vanilla. `player` non costruisce nulla ma permette di accendere lo stesso telaio là, quindi la via di casa va trovata e realizzata. `none` rifiuta del tutto di accendere il telaio in quella dimensione, e il viaggio è di sola andata.

**Un telaio, più dimensioni.** La coppia formata da un telaio e dall'oggetto che lo accende sceglie la dimensione, quindi lo stesso `standing_gate` acceso con acciarino e acceso con un accenditore del pack apre due luoghi diversi, ciascuno con il proprio colore. Due dimensioni che rivendicano lo stesso telaio *e* lo stesso oggetto sono un errore del pack: la seconda viene rifiutata e lo segnala nel log, invece di lasciare che una delle due vinca in silenzio.

Rompere un qualsiasi blocco del telaio spegne il portale, come in vanilla.

### Varchi

*portali e varchi*

`<namespace>/gates/*.json`

Un varco senza `dimension` può anche nascondere un corpo celeste, vedi [Il renderer del cielo](#il-renderer-del-cielo).

Il percorso del file è il nome di registro del varco, che un portale poi indica in `gate`.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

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

| Chiave            | Obbligatorio | Valore                                  | Predefinito                      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ------------ | --------------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | no           | id di dimensione                        | nessuna                          | La dimensione che protegge. Un varco senza dimensione non ne protegge nessuna e blocca solo i [passaggi](03-blocks-and-items-1.md#passaggi) che lo nominano                                                                                                                                                                                                                                                                                                                                   |
| `name`            | no           | stringa                                 | il nome del file                 | Mostrato al giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `scope`           | no           | `player`, `global`, `team`              | `player`                         | Un giocatore alla volta, l'intero mondo in una volta, o l'intera squadra di chi lo apre (una squadra è uno schieramento della cartella `<namespace>/teams` del pacchetto; i giocatori vi entrano se sono elencati nei suoi `players`, con `/rdplserver team join <nome>` a meno che lo schieramento imposti `joinable` su false, con `/rdplserver team join` da solo nello schieramento più piccolo con `balance`, o con l'estrazione di `picks`, vedi [Squadre](08-game-modes.md#chi-entra)) |
| `teamless`        | no           | `player`, `refuse`                      | `player`                         | Con l'ambito `team`, cosa ottiene un giocatore senza squadra: uno sblocco tutto suo o il rifiuto                                                                                                                                                                                                                                                                                                                                                                                              |
| `open`            | no           | booleano                                | `false`                          | `true`: parte aperto. `false`: parte chiuso                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `unlock`          | no           | oggetto                                 |                                  | Cosa lo apre. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `unlockedMessage` | no           | stringa                                 | `%dim% is now open`              | Mostrato quando si apre                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `blockedMessage`  | no           | stringa                                 | `You need %item% to enter %dim%` | Mostrato quando rifiuta                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `safeReturn`      | no           | booleano                                | `false`                          | `true`: un giocatore rimandato indietro viene messo in un posto sicuro nel mondo che tentava di lasciare: accanto al suo letto o all'ancora della rinascita carica lì se esiste ancora, altrimenti allo spawn di quel mondo. `false`: un giocatore rimandato indietro non viene spostato in un posto sicuro                                                                                                                                                                                   |
| `requires`        | no           | elenco di id di mod o namespace di pack | nessuno                          | Il varco viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `portalBlocks`    | no           | elenco di nomi di blocchi               | ogni portale                     | Limita il varco a questi blocchi portale, così una dimensione può avere una porta sorvegliata e una aperta                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments`    | no           | elenco di nomi di ambienti              | nessuno                          | Il varco respinge a meno che uno di questi [ambienti](#ambienti) non sia attivo dove si trova il giocatore, letto ogni volta che il varco viene controllato. Vuoto o assente: nessun controllo. Letto nella dimensione in cui si trova il giocatore                                                                                                                                                                                                                                           |
| `stayMinutes`     | no           | intero                                  | nessuno                          | Un limite di tempo, in minuti, per la `dimension` del varco. Il tempo scorre mentre il giocatore si trova in quella dimensione, un secondo alla volta, e viene conservato con il giocatore anche attraverso uscite e riavvii. Quando si esaurisce il giocatore viene rispedito fuori e un nuovo ingresso nella dimensione viene respinto finché il limite non torna (vedi `stayReset`). Serve `dimension`: senza, o con un valore di 0 o meno, il log lo dice e il varco non ha alcun limite  |
| `stayReset`       | no           | `never`, `day`, `visit`                 | `never`                          | Quando il tempo usato viene restituito. `never`: non viene mai restituito. `day`: all'inizio di ogni nuovo giorno dell'Overworld. `visit`: ogni volta che il giocatore è stato fuori dalla dimensione, così ogni visita parte con il limite pieno. Qualsiasi altra parola viene registrata nel log e si usa `never`                                                                                                                                                                           |
| `stayMessage`     | no           | stringa                                 | `%dim%: %time% left`             | Mostrato nella barra delle azioni mentre il limite scende. `%dim%` è il `name` del varco e `%time%` il tempo rimasto in minuti e secondi, come `0:30`                                                                                                                                                                                                                                                                                                                                         |
| `stayWarn`        | no           | elenco di interi                        | `[60, 30, 10, 5, 4, 3, 2, 1]`    | I secondi rimasti in cui viene mostrato `stayMessage`. Un elenco vuoto non lo mostra mai. Una voce che non è un numero viene saltata                                                                                                                                                                                                                                                                                                                                                          |
| `onExpire`        | no           | oggetto                                 | nessuno                          | Cosa succede quando il limite si esaurisce. Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seasonsIn`       | no           | nome di dimensione                      | la dimensione del giocatore      | Solo con `seasons`: la dimensione del pack il cui orologio delle stagioni viene letto, come `mypack:ruby_realm`. Gli ambienti si leggono sempre dove si trova il giocatore                                                                                                                                                                                                                                                                                                                    |
| `dropOnLeave`     | no           | `true` o oggetto                        | nessuno                          | Segna ciò che un giocatore ottiene nella dimensione e lo fa cadere quando esce. `true` prende ogni predefinito qui sotto. Serve `dimension`: senza, il log lo dice e non viene segnato nulla                                                                                                                                                                                                                                                                                                  |
| `when`            | no           | oggetto                                 | nessuno                          | Una condizione come il `when` di una carta, verificata quando il giocatore tenta di passare. Il suo membro `script` (`script` o `scriptFile`, con `args` e `include`) respinge il giocatore quando lo script restituisce un valore falso. Uno script che fallisce non respinge nessuno                                                                                                                                                                                                        |

`unlock` accetta `hold` (un oggetto che deve essere tenuto in mano), `holdIn` (`inventory`, il predefinito, oppure `contents`: con `contents` l'oggetto conta anche quando sta dentro una borsa o un altro oggetto contenitore che il giocatore porta, non solo sciolto nell'inventario), `consume` con `consumeCount` (`1`), `craft` (un oggetto che deve essere stato fabbricato), `smelt` (un oggetto estratto da un forno), `advancement` e `killed` (il nome di un'entità: il varco si apre per chiunque ne uccida una, così un boss può custodire la chiave di un mondo) con `killedCount` (`1`) quando una non basta, conteggiate per giocatore o per l'intero mondo a seconda dello scope. `killedRank` (il nome di un rango di mob) conta solo le uccisioni di un mob che ha tirato quel rango. Aggiungendo `killedDrops` (il nome di un oggetto) le uccisioni contate fanno cadere quell'oggetto ai piedi di chi le ha compiute invece di aprire il varco, e il conteggio ricomincia da capo, così una chiave si può guadagnare di nuovo e consegnare a qualcuno che non ha mai combattuto per averla; per farne la chiave, usa `hold` o `consume` dello stesso oggetto sul varco. `%item%`, `%mob%` e `%dim%` vengono compilati al posto tuo. Una chiave lasciata da un mob non richiede nulla di speciale qui: dai al mob il drop e proteggi il varco con `hold` o `consume`. `team`, e `objective` con `scoreAtLeast`, lo aprono per un giocatore di quella squadra del tabellone il cui punteggio in quell'obiettivo arriva almeno a quel valore, le stesse condizioni che accetta `when` in una carta; ciascuna funziona anche da sola. Vengono controllate quando il giocatore lo attraversa, e il varco si apre poi nel suo ambito come per qualsiasi altro sblocco. Con l'ambito `team` lo sblocco appartiene alla squadra di chi l'ha aperto: passano tutti i suoi membri, compresi quelli che si uniscono dopo, e un giocatore senza squadra lo sblocca solo per sé. `teamAndScore` stabilisce come contano queste due: `alone` (predefinito) permette loro di aprire il varco da sole, mentre `with` le rende una condizione in più, così il varco si apre solo quando è soddisfatta un'altra chiave di sblocco e il giocatore è anche in quella squadra con quel punteggio. `killedTally` impostato a `team` somma per `killedCount` tutte le uccisioni della squadra di chi uccide, invece di quelle di ciascun giocatore (`player`, predefinito); chi non ha squadra continua a contare da solo. `teamless` impostato a `refuse` respinge a un varco con ambito `team` un giocatore senza squadra, invece di lasciarglielo sbloccare per sé (`player`, predefinito).

| Chiave         | Tipo                     | Predefinito | Cosa fa                                                                                                                                               |
| -------------- | ------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | id oggetto               | nessuno     | Un oggetto che il giocatore deve tenere in mano                                                                                                       |
| `holdIn`       | `inventory` o `contents` | `inventory` | Dove guarda `hold`: `inventory` solo nell'inventario del giocatore, `contents` anche dentro una borsa o un altro oggetto contenitore che porta con sé |
| `smelt`        | id oggetto               | nessuno     | Un oggetto che il giocatore deve estrarre da un forno                                                                                                 |
| `craft`        | id oggetto               | nessuno     | Un oggetto che il giocatore deve aver fabbricato                                                                                                      |
| `consume`      | id oggetto               | nessuno     | Un oggetto tolto al giocatore per aprire il varco                                                                                                     |
| `consumeCount` | intero, 1 o più          | `1`         | Quanti di `consume` vengono presi                                                                                                                     |
| `advancement`  | id progresso             | nessuno     | Un progresso che il giocatore deve avere                                                                                                              |
| `killed`       | id entità                | nessuno     | Un'entità le cui uccisioni aprono il varco                                                                                                            |
| `killedCount`  | intero, 1 o più          | `1`         | Quante uccisioni di `killed` servono                                                                                                                  |
| `killedRank`   | nome del rango del mob   | nessuno     | Conta solo le uccisioni di un mob che ha tirato questo rango                                                                                          |
| `killedDrops`  | id oggetto               | nessuno     | Fa cadere questo oggetto ai piedi di chi uccide, invece di aprire il varco, per le uccisioni conteggiate                                              |
| `team`         | nome di squadra          | nessuno     | Una squadra dello scoreboard in cui il giocatore deve trovarsi                                                                                        |
| `objective`    | nome dell'obiettivo      | nessuno     | L'obiettivo dello scoreboard che controlla `scoreAtLeast`                                                                                             |
| `scoreAtLeast` | intero                   | nessuno     | Il punteggio minimo in `objective` che il giocatore può avere                                                                                         |

`unlock` accetta anche `worn`, il nome di un oggetto che il giocatore deve indossare: negli quattro slot d'armatura, o in uno slot Curios quando Curios è installato. `worn` accetta un id di oggetto senza metadati, e un oggetto con dati modificati conta solo quando il nome è un oggetto semplice. Finché il giocatore lo indossa, il varco è aperto per lui. Per impostazione predefinita, attraversare un portale o un passaggio indossando l'oggetto sblocca anche il varco in modo definitivo nel suo ambito, come ogni altro sblocco. Impostare `each` a `true` in `unlock` lo disattiva: l'oggetto deve essere indossato ogni volta, non si ricorda nulla, e toglierlo richiude il varco. `%item%` in `blockedMessage` mostra il nome dell'oggetto quando `worn` è l'unica cosa richiesta dal varco. Un nome di oggetto che non esiste viene registrato, e il varco non può allora essere aperto indossandolo. `each` senza `worn` viene registrato e non fa nulla.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` accetta anche `data`, uno controllo o un elenco di controlli come in [Dati sincronizzati](05-creatures-and-hazards.md#dati-sincronizzati). Non apre il varco: è una condizione in più controllata ogni volta che un giocatore prova a passare, quindi un varco aperto, o già sbloccato per il giocatore, rimanda comunque indietro con `blockedMessage` finché un controllo fallisce.

**Budget di tempo.** `onExpire` accetta queste chiavi. Le sue chiavi di script funzionano come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione).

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

| Chiave       | Obbligatorio | Valore                      | Predefinito                | Cosa fa                                                                                                                                                                                                                                                                                                                                                |
| ------------ | ------------ | --------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `exit`       | no           | booleano                    | `true`                     | `true`: riporta il giocatore al suo letto o allo spawn del mondo nell'overworld. Scende prima da ogni veicolo, e gli oggetti nel baule di un veicolo vanno con lui. `false`: il giocatore non viene spostato. Se lo spostamento fallisce il log avvisa                                                                                                 |
| `function`   | no           | id di funzione              | nessuno                    | Esegue questa funzione come il giocatore dopo il messaggio                                                                                                                                                                                                                                                                                             |
| `script`     | no           | testo JavaScript            | nessuno                    | Script inline eseguito come il giocatore quando il budget si esaurisce, prima del messaggio e di `function`. Uno script che restituisce `"cancel"` lascia il giocatore dov'è per il resto di quella permanenza: non viene mandato fuori, e né il messaggio né `function` vengono eseguiti. Uno script che fallisce viene registrato e non cambia nulla |
| `scriptFile` | no           | file `.js` sotto `scripts/` | nessuno                    | Viene eseguito come `script`, da un file del pack. Dare uno tra `script` e `scriptFile`, non entrambi                                                                                                                                                                                                                                                  |
| `args`       | no           | oggetto                     | nessuno                    | Passato allo script come `args`                                                                                                                                                                                                                                                                                                                        |
| `include`    | no           | file o elenco di file       | nessuno                    | File `.js` sotto `scripts/` che vengono eseguiti per primi, nello stesso ambito dello script                                                                                                                                                                                                                                                           |
| `message`    | no           | stringa                     | `Your time in %dim% is up` | Mostrato sulla barra delle azioni quando il budget si esaurisce, e di nuovo ogni volta che un giocatore prova a entrare mentre è esaurito. `%dim%` è il `name` del varco. Vuoto non mostra nulla                                                                                                                                                       |

**Bottino che resta.** Con `dropOnLeave`, un oggetto che il giocatore raccoglie, crea, fonde o estrae da un contenitore mentre è nella dimensione viene marcato. Quando il giocatore lascia la dimensione, ogni oggetto marcato che porta cade dove si trovava, con un breve ritardo prima di poter essere raccolto di nuovo, e viene mostrato `message`. Un oggetto marcato dentro una shulker box o un altro contenitore di oggetti conta, e una barca o un carrello che trasporta oggetti marcati non può partire. Un oggetto marcato porta un tag finché non cade, quindi non si accumula con uno non marcato. Un giocatore che muore con `keepInventory` attivo lascia cadere gli oggetti marcati dove è morto. Ciò che il giocatore porta indica il suo inventario, armatura e mani, un baule sul veicolo su cui è montato, e gli slot che Curios indossa. `dropOnLeave` accetta queste chiavi.

| Chiave       | Obbligatorio | Valore                    | Predefinito                    | Cosa fa                                                                                                                                                                                                  |
| ------------ | ------------ | ------------------------- | ------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | no           | elenco di nomi di oggetti | nessuno                        | Oggetti che non vengono mai marcati, scritti `modid:name`, e che corrispondono all'oggetto qualunque siano i suoi dati. Un nome che non è un oggetto noto, o senza `modid:`, viene registrato e ignorato |
| `enderChest` | no           | booleano                  | `true`                         | `true`: anche gli oggetti marcati nell'ender chest del giocatore vengono lasciati quando esce. `false`: restano dentro. Una morte con `keepInventory` non lascia mai l'ender chest                       |
| `message`    | no           | stringa                   | `Loot from %dim% stays behind` | Mostrato sulla barra delle azioni quando è stato lasciato almeno un oggetto. `%dim%` è il `name` del varco e `%count%` il numero di oggetti. Vuoto non mostra nulla                                      |

I varchi proteggono anche le dimensioni del gioco: un varco la cui `dimension` è `minecraft:the_nether` sta davanti a ogni portale del Nether.

**Varchi per i passaggi.** Un [passaggio](03-blocks-and-items-1.md#passaggi) nomina un varco in `gate` e resta bloccato per un giocatore finché il varco non è aperto per lui, con gli stessi ambiti, le stesse regole di sblocco e gli stessi messaggi di un portale. Indica lo stesso varco su tutti i passaggi di una rete per bloccare la rete come un tutto. Per aprire un varco spendendo un oggetto a un passaggio, inserisci il blocco del passaggio in `portalBlocks` e dai al varco un oggetto `consume`. Questo varco non ha `dimension`, e un blocco passaggio lo nomina con `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` mostra `-` per un varco senza dimensione.

**Ad Astra.** Su 1.20.1 e 1.21.1, un pianeta dietro un varco è nascosto dalla schermata dei pianeti di Ad Astra per un giocatore che il varco blocca, e un atterraggio lì viene rifiutato. Una costruzione di stazione dietro un varco viene rifiutata dal server, anche se il pulsante "+" della stazione resta visibile mentre il suo pianeta è bloccato. Vedi [Pianeti di Ad Astra](#pianeti-di-ad-astra).

## Il mondo profondo

*il mondo*

L'overworld può essere più alto o più profondo di come lo fa il gioco, e lo spazio che si apre sotto il terreno viene riempito con una generazione propria. Lo fanno quattro chiavi `terrain`, nel blocco `settings` di un modello di mondo come le altre; una dimensione del pack fa lo stesso con `minHeight` e `maxHeight` nel proprio `terrain`.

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

| Chiave           | Valore                                                               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | -------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldMinHeight` | intero, multiplo di 16, fino a -2032                                 | `-64`       | Il blocco più basso dell'overworld. Il fondo del gioco è -64; più in basso crea un mondo profondo sotto il terreno vanilla, di pietra piena finché il livello worldgen non la scava o `noiseCaves` porta giù le grotte del gioco. Applicato solo tramite il preset generato, quindi un mondo creato prima del pack mantiene la sua altezza                                                             |
| `worldMaxHeight` | intero, multiplo di 16, fino a 2032 e al massimo 4064 sopra il fondo | `320`       | Il blocco sopra la cima dell'overworld. La cima del gioco è 320; più in alto lascia il cielo aperto sopra il terreno vanilla                                                                                                                                                                                                                                                                           |
| `deepStone`      | nome del blocco                                                      | nessuno     | Il blocco di cui è fatto il mondo sotto il terreno vanilla quando il fondo scende sotto -64, come l'ardesia profonda propria di un pack. Sfuma nell'ardesia profonda lungo gli otto strati sotto -64, come l'ardesia profonda sfuma nella pietra. Vuoto mantiene la pietra                                                                                                                             |
| `noiseCaves`     | `off`, `deep` o `world`                                              | `off`       | Dove le grotte, i tunnel, i noodle e gli acquiferi del gioco continuano quando il fondo scende sotto -64: `off` mantiene il mondo sotto il terreno vanilla di pietra profonda piena perché il livello worldgen la scavi, `deep` le porta giù fino al fondo con i laghi di lava spostati nei dieci strati più bassi, `world` significa lo stesso su questa versione perché il terreno vanilla le ha già |

Il mondo profondo è dove fanno il loro lavoro le voci di worldgen del pack, le regioni di grotte e i gruppi di durezza: `minHeight` e `maxHeight` su una voce arrivano fin dove arriva il fondo. Le feature piazzate del gioco restano nel terreno vanilla: una la cui altezza conta dal fondo del mondo, compresi i diamanti del gioco e la redstone più bassa, conta ancora da -64, e un piazzamento che cadrebbe sotto -64 viene omesso, come in un mondo il cui fondo è -64. Le chiavi di 1.12.2 `deepRavines`, `oreVeins` e il mondo rubic stesso non hanno gemelle qui, dato che la generazione di questo motore arriva già dal fondo al soffitto.

## Terra nel cielo

*il mondo*

Con `worldMaxHeight` sopra 320, il cielo aperto sopra il terreno vanilla può essere riempito con una terra propria. `skyStone` la attiva, e il rumore delle grotte del gioco le dà forma: ciò che sotto sarebbe una grotta in alto è solido, così il cielo si raccoglie in isole fluttuanti. Le chiavi vanno nel blocco `settings` di un modello di mondo; le prende anche una dimensione del pack con un `maxHeight` sopra 320.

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

| Chiave         | Valore                | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                  |
| -------------- | --------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | nome del blocco       | nessuno     | Il blocco di cui è fatto il cielo sopra il terreno vanilla quando `worldMaxHeight` supera 320, modellato in terra fluttuante dal rumore delle grotte del gioco, così ciò che sotto è grotta in alto è isola. Lo strato superficiale e il riempimento sotto vengono dalla regola di superficie di ogni bioma. Vuoto lascia il cielo vuoto |
| `skyShape`     | `islands` o `caves`   | `islands`   | In cosa viene modellato il cielo sopra il terreno vanilla: `islands` per terra fluttuante, oppure `caves` per roccia piena con grotte scavate al suo interno. Usato solo quando `skyStone` nomina un blocco                                                                                                                              |
| `skyIslands`   | numero, da -1.0 a 1.0 | `0.5`       | Con quanta facilità il cielo si raccoglie in isole, da -1 per terra quasi ininterrotta a 1 per cielo vuoto. Più basso distribuisce la terra su una parte maggiore del cielo, più alto lascia meno pezzi e più piccoli. Usato solo quando `skyStone` nomina un blocco e `skyShape` è `islands`                                            |
| `skyThickness` | numero, da 0.0 a 8.0  | `2.0`       | Quanto è solida un'isola nel cielo. Più alto riempie le isole, più basso le svuota e assottiglia i loro bordi fino a farli sparire. Usato solo quando `skyStone` nomina un blocco e `skyShape` è `islands`                                                                                                                               |
| `skyHeights`   | elenco di due numeri  | vuoto       | Il blocco più basso e quello più alto che la terra nel cielo può raggiungere. Vuoto riempie l'intero mondo sopra il terreno vanilla. Usato solo quando `skyStone` nomina un blocco                                                                                                                                                       |
| `skyAnimals`   | booleano              | `true`      | `true`: i mob diversi dai mostri compaiono naturalmente sulla terra nel cielo sopra il terreno vanilla, soprattutto sulle isole nel cielo. `false` tiene animali, pipistrelli e ogni altro mob che non è un mostro sul terreno sottostante. I generatori di mostri non sono toccati. Una chiave del gruppo `spawning`                    |

`skyStone` e `skyShape` accettano anche un elenco, dove un valore semplice copre ogni dimensione e una voce scritta come `dimension=value`, ad esempio `mypack:skylands=caves`, imposta quella dimensione soltanto. `skyStone`, `skyIslands` e `skyThickness` di un file di bioma cambiano la terra nel cielo sopra quel bioma, e quelli di una regione di grotte la cambiano dentro la regione, sopra quelli del bioma; una regione di grotte raggiunge il cielo solo dove il suo `maxHeight` supera 320. La terra nel cielo non comincia mai sotto 320, e la sua cima resta distante dal soffitto del mondo. Le feature a terra del gioco sotto un'isola trovano comunque il terreno sotto di essa, e ogni isola riceve le piante, gli alberi e gli animali del suo bioma.

[Indice](../../HOWTO.md#italiano) · [← Precedente](05-creatures-and-hazards.md) · [Successivo →](06-the-world-2.md)
