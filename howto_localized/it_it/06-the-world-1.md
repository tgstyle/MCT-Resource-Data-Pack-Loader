[Indice](../../HOWTO.md#italiano) · [← Precedente](05-creatures-and-hazards-2.md) · [Successivo →](06-the-world-2.md)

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

| Chiave       | Obbligatorio | Valore                                                                               | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------ | ------------ | ------------------------------------------------------------------------------------ | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no           | stringa                                                                              | il nome del file | Mostrato nel log e nei report                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `default`    | no           | nome del bioma o `void`                                                              | `void`           | Cosa riempie un bioma rimosso dal blocco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `roles`      | no           | oggetto JSON di ruolo e bioma                                                        | nessuno          | Biomi che riempiono ruoli particolari, come oceano o fiume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `structures` | no           | oggetto JSON di [nome della struttura](11-reference.md#elenchi-di-valori) e booleano | nessuno          | Strutture vanilla impostate a `true` o `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `settings`   | no           | oggetto JSON                                                                         | nessuno          | Le impostazioni che il modello dà a questa mod, come `oreWhitelist` o `pregenOnNewWorld`. `pregenRuns` viene eseguito quando un pregen finisce e `resetRuns` quando viene eseguito un reset. Ciascuno accetta un id di funzione, oppure un oggetto con `runs`, `script` o `scriptFile`, `args` e `include`, tutti facoltativi. La funzione viene eseguita per prima, poi lo script, come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione); uno script che fallisce viene registrato e non cambia nulla |
| `dimensions` | no           | elenco di id o nomi                                                                  | ogni dimensione  | A quali dimensioni si applica, per id o `namespace:name` di un file dimensione del pack                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `gameRules`  | no           | oggetto da id di dimensione a regole                                                 | nessuno          | Regole di gioco per id di dimensione, come in [Regole di gioco](#regole-di-gioco), disposte sotto i file `gamerules`. Contano solo le dimensioni che copre l'elenco `dimensions` del modello                                                                                                                                                                                                                                                                                                                                                |

Un'impostazione che va in `settings` esiste solo lì: la configurazione non ha una chiave per essa. Una chiave al livello superiore che non è nella tabella, e un nome in `settings` che non è un'impostazione, vengono registrati come avviso, per ogni modello che un pack fornisce e non solo per quello attivo, così un errore di battitura si vede subito. Quando un gruppo `control` è `global` o `off`, il log dice che le impostazioni del modello attivo non vengono lette per esso.

Quale modello è attivo lo decide l'opzione di configurazione `worldTemplate`. Lasciata su `auto`, vince il pack con la priorità più alta che ne distribuisce uno, nello stesso ordine seguito da tutto il resto. Indicare qui un modello lo sceglie direttamente.

## Regole di gioco

*il mondo*

`<namespace>/gamerules/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano.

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

Ogni chiave è l'id del mondo a cui appartengono le regole: `0` per l'overworld, `-1` per il Nether, `1` per l'End, e quello che una mod usa per i suoi. I valori sono stringhe, come nel comando `/gamerule`, quindi `"false"` e non `false`. Vengono applicate ai nuovi mondi. Un file di dimensione riporta le stesse regole in un blocco `gameRules`, che si applica sempre e solo a quel mondo. Una regola cambiata in gioco, con il `/gamerule` di un operatore o da un'altra mod, viene salvata con il mondo e prevale sul valore del pack dopo un riavvio; riportarla al valore del pack cancella la modifica salvata. Il `gameRules` di un modello di mondo sta sotto questi file, e il `gameRules` di un file dimensione sopra di essi. Il `rules.gameRules` di un ambiente viene sovrapposto a tutti questi mentre è attivo; una modifica con `/gamerule` di un operatore prevale su ogni valore del pack e resta attraverso i cambi di ambiente, anche se riportata al valore del pack, finché il pack non smette di sovrapporre quella regola alla dimensione.

## Biomi

*il mondo*

`<namespace>/biomes/*.json`

Il percorso del file è il nome del bioma nel registro, quindi `mypack/biomes/ruby_forest.json` registra `mypack:ruby_forest`. `name` è solo ciò che viene mostrato al giocatore.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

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

### Il bioma

*biomi*

| Chiave      | Obbligatorio | Valore                                     | Predefinito             | Cosa fa                                                                                                                                                                                                                                                         |
| ----------- | ------------ | ------------------------------------------ | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no           | stringa                                    | il nome del file        | Nome mostrato al giocatore                                                                                                                                                                                                                                      |
| `id`        | no           | intero                                     | assegnato in automatico | id fisso del bioma. Impostalo solo se ti serve stabile                                                                                                                                                                                                          |
| `inherits`  | no           | nome del file (`ns:percorso` o `percorso`) | nessuno                 | Parte da un altro file di bioma e sovrascrive ciò che cambia. I biomi vanilla si nominano invece con `baseBiome`                                                                                                                                                |
| `types`     | no           | elenco di tipi del dizionario              | dedotti                 | Registra il bioma sotto questi tipi, come `FOREST`, `COLD`, `WET` o `NETHER`, così le altre mod lo trovano. Se omessi, Forge li deduce al meglio dal numero di alberi, dall'altezza, dalla temperatura, dalle precipitazioni e dal blocco del terreno del bioma |
| `baseBiome` | no           | nome del bioma                             | nessuno                 | Un bioma esistente da cui copiare le impostazioni                                                                                                                                                                                                               |
| `requires`  | no           | elenco di id di mod o namespace di pack    | nessuno                 | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                           |

### Clima

*biomi*

| Chiave        | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                    |
| ------------- | ------------ | ------------------ | ----------- | -------------------------------------------------------------------------- |
| `temperature` | no           | decimale           | `0.5`       | Sotto 0.15 nevica, sopra 1.0 fa caldo da deserto                           |
| `rainfall`    | no           | decimale, da 0 a 1 | `0.5`       | Quanto è umido                                                             |
| `rain`        | no           | booleano           | `true`      | Se il meteo si verifica del tutto: `true` lo fa, `false` non c'è mai meteo |
| `snow`        | no           | booleano           | `false`     | `true`: la pioggia cade come neve. `false`: non nevica                     |

### Terreno e colori

*biomi*

| Chiave            | Obbligatorio | Valore             | Predefinito             | Cosa fa                                                                         |
| ----------------- | ------------ | ------------------ | ----------------------- | ------------------------------------------------------------------------------- |
| `baseHeight`      | no           | decimale           | `0.1`                   | Altezza del terreno. Il livello del mare è 0, le pianure 0.125                  |
| `heightVariation` | no           | decimale           | `0.2`                   | Quanto è collinoso                                                              |
| `topBlock`        | no           | nome del blocco    | erba                    | Il blocco in superficie                                                         |
| `fillerBlock`     | no           | nome del blocco    | terra                   | Subito sotto la superficie                                                      |
| `stoneBlock`      | no           | nome del blocco    | pietra                  | La massa del terreno                                                            |
| `waterColor`      | no           | colore esadecimale | `FFFFFF`                | Tinta dell'acqua                                                                |
| `grassColor`      | no           | colore esadecimale | dal clima               | Tinta dell'erba, al posto del colore che darebbero temperatura e precipitazioni |
| `foliageColor`    | no           | colore esadecimale | dal clima               | Tinta delle foglie, allo stesso modo                                            |
| `snowColor`       | no           | colore esadecimale | quello della dimensione | Tinta della neve sul terreno, al posto di `snowColor` della dimensione          |

### Decorazioni e spawn

*biomi*

| Chiave              | Obbligatorio | Valore                                                                                                               | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | no           | oggetto JSON                                                                                                         | conteggi vanilla | Conteggi per chunk. I nomi che legge sono `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` e `waterlily`, più `falls`, dove un valore sopra zero significa che si generano laghi e sorgenti, ed `extratreechance`, la probabilità in percentuale di un albero in più. Qualsiasi altro nome viene registrato nel log e ignorato |
| `spawns`            | no           | elenco di oggetti JSON                                                                                               | elenco vanilla   | Vedi sotto                                                                                                                                                                                                                                                                                                                                                                                     |
| `keepDefaultSpawns` | no           | booleano                                                                                                             | `false`          | `true`: mantiene l'elenco vanilla accanto al tuo. `false`: vale solo il tuo elenco                                                                                                                                                                                                                                                                                                             |
| `spawnChance`       | no           | decimale, sotto 1                                                                                                    | `0.1`            | Quanto è probabile che venga piazzata un'altra mandria quando la terra viene creata per la prima volta. Il gioco continua a tirare finché ha successo, quindi con 1 non si ferma mai e riempie il mondo finché non finisce lo spazio. Qualsiasi valore pari o superiore a 0.99 viene rifiutato e si usa 0.99                                                                                   |
| `spawnRates`        | no           | oggetto JSON con `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` e un moltiplicatore per ciascuno | nessuno          | Con che frequenza compaiono qui i mob ostili, al posto delle impostazioni globali. Vedi sotto                                                                                                                                                                                                                                                                                                  |

Una voce di spawn accetta `entity` (obbligatorio), `type` (`creature`, uno dei [tipi di creatura](11-reference.md#elenchi-di-valori)), `weight` (`10`), `min` (`1`) e `max` (`min`).

`spawnRates` riguarda solo i mob ostili e nient'altro. Accetta quattro chiavi e nessun'altra: `surfaceDay` e `surfaceNight` per dove si vede il cielo, `undergroundDay` e `undergroundNight` per dove non si vede. Ognuna è un moltiplicatore della frequenza con cui un mob ostile può comparire: `1` è la frequenza normale, `0` li ferma del tutto, sotto 1 scarta una parte dei tentativi e sopra 1 lascia passare tentativi che il gioco avrebbe altrimenti rifiutato, quindi `2` ne dà il doppio. Una chiave omessa significa che il bioma non decide, e si usa invece l'impostazione globale per quel momento e quel luogo. Qualsiasi altra cosa scritta qui non è una chiave e viene ignorata, quindi una frequenza con il nome di un tipo di creatura non fa assolutamente nulla.

### Modificare un bioma esistente

*biomi*

Un file di bioma con il nome di un bioma già registrato, come `minecraft/biomes/plains.json` per `minecraft:plains`, non definisce un bioma nuovo. Modifica quello esistente. Ogni bioma registrato si può modificare, anche quello di un'altra mod. Un file il cui nome non corrisponde a nessun bioma registrato di `minecraft` o di una mod caricata viene registrato nel log e ignorato.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Chiave       | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                                                                                                                                                                                      |
| ------------ | ------------ | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `spawns`     | no           | elenco di oggetti | nessuno     | Voci aggiunte alle liste di spawn del bioma. Gli spawn già presenti nel bioma restano, e `keepDefaultSpawns` qui non ha effetto                                                                                                                              |
| `decoration` | no           | oggetto           | invariato   | Imposta i conteggi per chunk indicati, con gli stessi nomi di un bioma nuovo. Un conteggio non indicato mantiene il suo valore. `pumpkins`, `desertwells`, `ice`, `fossils` e `rocks` servono per un bioma nuovo e qui vengono registrati nel log e ignorati |

Ogni altra chiave serve per un bioma nuovo e qui viene registrata nel log e ignorata.

### Dove si genera

*biomi*

| Chiave        | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                            |
| ------------- | ------------ | --------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------ |
| `placement`   | no           | oggetto JSON                            | nessuno     | Dove si genera. Vedi sotto                                                                                         |
| `villageType` | no           | `oak`, `sandstone`, `acacia` o `spruce` | nessuno     | Con cosa è costruito un villaggio che sorge qui. Se vuoto, costruisce con la quercia, come farebbe senza la chiave |

`placement`:

| Chiave         | Obbligatorio | Valore   | Predefinito | Cosa fa                                                                       |
| -------------- | ------------ | -------- | ----------- | ----------------------------------------------------------------------------- |
| `climate`      | no           | stringa  | nessuno     | A quale gruppo climatico vanilla si unisce                                    |
| `weight`       | no           | intero   | `10`        | Quanto spesso viene scelto rispetto ai vicini                                 |
| `villages`     | no           | booleano | `false`     | `true`: i villaggi possono generarsi. `false`: non si generano                |
| `villageSpawn` | no           | booleano | `true`      | `true`: i villici possono comparire nei villaggi. `false`: non compaiono      |
| `strongholds`  | no           | booleano | `false`     | `true`: le fortezze possono generarsi. `false`: non si generano               |
| `playerSpawn`  | no           | booleano | `false`     | `true`: il punto di spawn del mondo può essere piazzato qui. `false`: non può |

### Fasce di altezza e isole nel cielo

*biomi*

| Chiave         | Obbligatorio | Valore                  | Predefinito              | Cosa fa                                                                                                                                                                                                                                                                                                                                                               |
| -------------- | ------------ | ----------------------- | ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | no           | intero                  | nessuno                  | La y più bassa da cui questo bioma subentra come bioma 3D. Impostare una delle due altezze trasforma il bioma in una fascia: la colonna mantiene il proprio bioma fuori dalla fascia, e al suo interno ogni cella di 4 per 4 per 4 del mondo indica questo bioma. Solo mondi rubic, e applicato mentre la terra viene creata, quindi la terra esistente resta com'era |
| `maxHeight`    | no           | intero                  | nessuno                  | La y più alta di quella fascia                                                                                                                                                                                                                                                                                                                                        |
| `replaces`     | no           | elenco di nomi di biomi | ogni bioma               | Limita la fascia alle colonne il cui bioma è nominato qui, così una fascia alpina può stare sopra le montagne e nient'altro                                                                                                                                                                                                                                           |
| `skyStone`     | no           | nome del blocco         | l'impostazione del mondo | Il blocco di cui sono fatte le isole nel cielo sotto la superficie dove si applica questo bioma. Su una fascia, `topBlock` e `fillerBlock` dipingono con esso la superficie dell'isola, quindi una fascia è il modo di dare a un tratto di cielo isole tutte sue                                                                                                      |
| `skyIslands`   | no           | decimale, da `-1` a `1` | l'impostazione del mondo | La soglia delle isole dove si applica questo bioma. Più è bassa, più terra si raccoglie                                                                                                                                                                                                                                                                               |
| `skyThickness` | no           | decimale, da `0` a `8`  | l'impostazione del mondo | Quanto sono solide le isole dove si applica questo bioma                                                                                                                                                                                                                                                                                                              |

### Crateri

*biomi*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Un oggetto `craters` scava conche rotonde nel terreno ovunque si trovi questo bioma, come la Luna è piena di crateri. Senza di esso il bioma non ne ha. I crateri fanno parte del terreno così come viene generato la prima volta, sono collocati a partire dal seed del mondo, e il terreno che esiste già mantiene ciò che aveva. Un cratere è intero o assente, mai tagliato al confine di un chunk: se se ne formi uno vicino a un villaggio si decide la prima volta che viene generato uno dei suoi chunk e viene conservato nel salvataggio, così ogni chunk successivo si adegua, anche dopo un riavvio. Funzionano in ogni dimensione in cui compare il bioma, che sia una dimensione di tipo overworld, il Nether, l'End o un mondo piatto, sia nelle dimensioni proprie di un pack sia in quelle di vanilla, e non richiedono nessun'altra mod.

Il bioma al centro di un cratere decide se si forma e quanto è grande, quindi un cratere vicino al bordo del bioma si spinge un poco nel bioma accanto. La conca è scavata dalla superficie del terreno verso il basso, più profonda al centro e con una salita ripida fino al bordo, poi il passaggio di superficie del terreno ripassa sul fondo. Dove quel passaggio stende il terreno del bioma, come in una dimensione di tipo overworld, lo coprono il `topBlock` e il `fillerBlock` del bioma; il Nether, l'End e una dimensione piatta non ne stendono, quindi lì il fondo è la pietra o lo strato sottostante. Sott'acqua o sotto la lava la conca si riempie di quel liquido. Un cratere non scava mai attraverso l'ultimo blocco solido di una colonna.

Un cratere non si forma mai entro 12 blocchi da un villaggio, dalle sue strade, dalle vie della città e dai collegamenti ferroviari, compresi quelli che deve ancora posare, né da una [mappa delle strutture](07-generating-the-world.md#mappe-delle-strutture), così che stiano sul terreno per cui sono stati pianificati. Vale per i villaggi dei generatori di vanilla, Biomes O' Plenty e Realistic Terrain Generation.

| Chiave      | Obbligatorio | Valore                 | Predefinito | Cosa fa                                                                                              |
| ----------- | ------------ | ---------------------- | ----------- | ---------------------------------------------------------------------------------------------------- |
| `chance`    | no           | decimale, da `0` a `1` | `0.1`       | Quanto è probabile che ogni chunk contenga il centro di un cratere. `0` disattiva i crateri          |
| `minRadius` | no           | intero, da `2` a `64`  | `8`         | Il raggio minimo di un cratere, in blocchi                                                           |
| `maxRadius` | no           | intero, da `2` a `64`  | `16`        | Il massimo, mai sotto `minRadius`. Ogni cratere sceglie il proprio raggio in modo uniforme fra i due |
| `depth`     | no           | intero, da `1` a `32`  | `6`         | Quanti blocchi è profondo il centro della conca. Verso il bordo diventa meno profonda                |

### Temperatura in base all'altezza

*biomi*

**Temperatura in base all'altezza.** Un bioma si raffredda man mano che sale, ed è questo che mette la neve sulle cime dei monti e ferma la pioggia oltre una certa quota. Tre chiavi di `terrain` spostano quella curva, il che conta in un mondo rubic dove il terreno può stare molto sopra o sotto l'altezza che il gioco presuppone. I valori predefiniti sono quelli del gioco, quindi un pack che li lascia stare non cambia nulla.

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

| Chiave                         | Valore   | Predefinito | Cosa fa                                                                                                                                                                       |
| ------------------------------ | -------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | intero   | `64`        | L'altezza da cui si misura la curva. A questa quota o sotto, un bioma riporta la propria `temperature` invariata                                                              |
| `biomeTemperatureHeightFactor` | decimale | `-0.001667` | Di quanto cambia la temperatura per ogni blocco sopra quell'altezza, ovvero lo 0.05 su 30 blocchi del gioco. Un valore negativo raffredda con la quota, uno positivo riscalda |
| `biomeTemperatureScaleMaxY`    | intero   | `256`       | L'altezza a cui la curva si ferma, così un mondo più alto di quello del gioco non continua a raffreddarsi fino al suo tetto                                                   |

## Dimensioni

*il mondo*

`<namespace>/dimensions/*.json`

Il percorso del file dà il nome alla dimensione per `suffix`, il cui valore predefinito è `DIM_<name>`. La dimensione stessa si trova tramite il suo `id`, quindi è quel numero a cui si riferisce tutto il resto.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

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

### Livello principale

*dimensioni*

| Chiave       | Obbligatorio | Valore                                     | Predefinito  | Cosa fa                                                                                                   |
| ------------ | ------------ | ------------------------------------------ | ------------ | --------------------------------------------------------------------------------------------------------- |
| `id`         | sì           | intero                                     |              | L'id della dimensione. Non deve entrare in conflitto con un'altra mod                                     |
| `suffix`     | no           | stringa                                    | `DIM_<name>` | La cartella di salvataggio                                                                                |
| `inherits`   | no           | nome del file (`ns:percorso` o `percorso`) | nessuno      | Parte da un altro file di dimensione e sovrascrive ciò che cambia                                         |
| `keepLoaded` | no           | booleano                                   | `false`      | `true`: la mantiene caricata quando non c'è nessuno al suo interno. `false`: non viene mantenuta caricata |
| `gameRules`  | no           | oggetto JSON                               | nessuno      | Regole che valgono solo qui                                                                               |
| `darkDamage` | no           | oggetto JSON                               | nessuno      | Danneggia i giocatori che stanno al buio. Vedi [Danno da buio](#danno-da-buio)                            |
| `skyEvents`  | no           | array di oggetti                           | nessuno      | Stelle cadenti e meteoriti. Vedi [Eventi del cielo](#eventi-del-cielo)                                    |
| `requires`   | no           | elenco di id di mod o namespace di pack    | nessuno      | Il file viene saltato a meno che tutti siano presenti                                                     |

### Dimensioni esistenti

*dimensioni*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Un file il cui `id` è una dimensione già esistente, come `0` per l'overworld, `-1` per il Nether, `1` per l'End o una dimensione registrata da un'altra mod, modifica quella dimensione invece di aggiungerne una. Ogni chiave scritta nel file vale lì, e ogni chiave omessa mantiene il comportamento proprio della dimensione, quindi i suoi dati di livello e i suoi chunk restano come sono e un salvataggio esistente continua a caricarsi.

Con Galacticraft caricato, anche i pianeti e le lune che Galacticraft e i suoi addon inseriscono nella mappa contano come esistenti, anche se Galacticraft li registra solo all'avvio del mondo, quindi `-28` cambia la Luna. Il tipo di dimensione di una stazione spaziale cambia ogni stazione di quel tipo e nessun'altra: `-27` copre le stazioni dell'Overworld, e le stazioni tenute caricate sono `-26`, che richiede un file tutto suo. L'id di una singola stazione viene scelto per ogni mondo, quindi non può essere indicato, e `keepLoaded` in un file di tipo stazione non fa nulla.

`terrain.type` sostituisce il generatore, quindi i chunk generati da quel momento in poi provengono da esso, e `generatorOptions` e `structures` si applicano insieme (per `overworld`, `generatorOptions` è l'oggetto JSON delle [chiavi di generatorOptions](09-control-2.md#le-chiavi-di-generatoroptions); un preset superflat mantiene il proprio formato); senza `terrain.type` queste due vengono omesse e il log lo segnala. Un blocco `biomes` cambia i biomi dei chunk generati da quel momento in poi. `suffix` viene ignorato, dato che la cartella di salvataggio resta quella propria della dimensione. La riga `dimensions.existing` del riepilogo elenca ogni file applicato in questo modo.

Un `sun` o `moon` che imposta soltanto una `texture` sostituisce l'immagine nel cielo proprio della dimensione, e la luna mantiene le sue fasi. Impostare `bodies`, `stars`, `sun.size`, `moon.size` o `moon.phases` a `false` sostituisce l'intero cielo con [quello di RDPL](#il-renderer-del-cielo).

### Il blocco `terrain`

*dimensioni*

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

| Chiave             | Obbligatorio | Valore                                               | Predefinito       | Cosa fa                                                                                                                                                      |
| ------------------ | ------------ | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`             | no           | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Quale generatore la costruisce                                                                                                                               |
| `generatorOptions` | no           | stringa                                              | nessuno           | La stringa del generatore: per `overworld` il JSON di [queste chiavi](09-control-2.md#le-chiavi-di-generatoroptions), per `flat` un preset superflat         |
| `structures`       | no           | booleano                                             | `true`            | `true`: le strutture vanilla si generano. `false`: non si generano                                                                                           |
| `fillBlock`        | no           | id di blocco                                         | `minecraft:stone` | Per `cave`, la roccia di cui è fatto il mondo. I minerali vanilla sostituiscono solo la pietra, quindi un altro blocco non ne riceve nessuno                 |
| `seaLevel`         | no           | intero, da 0 a 255                                   | `32`              | Per `cave`, ogni spazio aperto sotto questo livello è mare. `0` non lascia mare                                                                              |
| `seaFluid`         | no           | id di fluido                                         | `minecraft:water` | Per `cave`, il fluido di cui è fatto il mare                                                                                                                 |
| `waterLakeChance`  | no           | intero, 0 o più                                      | `0`               | Per `cave`, le probabilità di un lago d'acqua in ogni chunk: `10` è 1 su 10, `1` è uno in ogni chunk. `0` non ne crea                                        |
| `lavaLakeChance`   | no           | intero, 0 o più                                      | `0`               | Per `cave`, lo stesso per un lago di lava. Un semplice 1 su N, a differenza di `lavaLakeChance` di `generatorOptions`                                        |
| `dungeonAttempts`  | no           | intero, 0 o più                                      | `0`               | Per `cave`, quante volte per chunk si tenta un dungeon vanilla. La maggior parte dei tentativi non trova spazio e non piazza nulla; l'overworld ne tenta `8` |

`cave` costruisce un mondo chiuso alto 256 blocchi: la bedrock chiude il pavimento e il soffitto, ciascuno spesso da uno a cinque blocchi a caso, e tutto ciò che sta in mezzo è `fillBlock`, aperto dalle caverne e dai tunnel propri di RDPL. `generatorOptions` non fa nulla per esso. Con `structures` impostato a `true`, le miniere attraversano la roccia.

Laghi e dungeon vengono piazzati prima della decorazione propria del bioma, e le [impostazioni di struttura](#modelli-di-mondo) `waterlakes`, `lavalakes` e `dungeons` di un modello di mondo li disattivano comunque. Stalattiti e stalagmiti non richiedono alcuna chiave di terreno: due voci [worldgen](07-generating-the-world.md#voci-di-worldgen) di tipo `spire` i cui `dimensions` indicano la grotta, una con `"snap": "ceiling"` e `"hanging": true`, una con `"snap": "floor"`, entrambe con `"replace": ["minecraft:air"]` e `attempts` come conteggio per chunk, come nell'[esempio di dripstone](06-the-world-2.md#regioni-di-grotte).

### Il blocco `biomes`

*dimensioni*

| Chiave      | Obbligatorio | Valore                      | Predefinito        | Cosa fa                                                                                                                                                                      |
| ----------- | ------------ | --------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | no           | `inherit`, `single`, `list` | `inherit`          | `inherit` usa la normale mappa dei biomi, `single` usa un solo bioma ovunque, `list` distribuisce nella dimensione i biomi di `biomeList` come fa la normale mappa dei biomi |
| `biome`     | con `single` | nome del bioma              | `minecraft:plains` | Quale bioma è                                                                                                                                                                |
| `biomeList` | con `list`   | elenco di nomi di biomi     | nessuno            | I soli biomi che usa `list`, in regioni di dimensioni e varietà paragonabili alla mappa normale                                                                              |

### Il blocco `sky`

*dimensioni*

| Chiave             | Obbligatorio | Valore                        | Predefinito | Cosa fa                                                                                                                                                                                                                                                                   |
| ------------------ | ------------ | ----------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | no           | booleano                      | `true`      | `true`: la luce del giorno la raggiunge. `false`: non la raggiunge                                                                                                                                                                                                        |
| `surfaceWorld`     | no           | booleano                      | `true`      | Se mappe e bussole si comportano come nell'overworld: `true` lo fanno, `false` non lo fanno                                                                                                                                                                               |
| `respawn`          | no           | booleano                      | `true`      | Se i giocatori rinascono qui: `true` rinascono, `false` non rinascono                                                                                                                                                                                                     |
| `respawnDimension` | no           | intero                        | nessuno     | Dove rinascono invece                                                                                                                                                                                                                                                     |
| `spawning`         | no           | booleano                      | `true`      | `true`: i mob compaiono. `false`: non compaiono                                                                                                                                                                                                                           |
| `nether`           | no           | booleano                      | `false`     | `true`: trattata come il Nether per portali e soffitti. `false`: non lo è                                                                                                                                                                                                 |
| `beds`             | no           | booleano                      | `true`      | `true`: i letti funzionano come di consueto. `false`: i letti esplodono                                                                                                                                                                                                   |
| `waterVaporizes`   | no           | booleano                      | `false`     | `true`: l'acqua piazzata evapora: secchi e distributori producono vapore invece di acqua, il ghiaccio rotto o sciolto non lascia nulla e la lava scorre come nel Nether. L'acqua già presente nel mondo o creata dal terreno resta. `false`: l'acqua piazzata non evapora |
| `cloudHeight`      | no           | intero                        | `128`       | Dove stanno le nuvole                                                                                                                                                                                                                                                     |
| `cloudColor`       | no           | colore esadecimale            | nessuno     | Tinta delle nuvole                                                                                                                                                                                                                                                        |
| `cloudSpeed`       | no           | decimale                      | `1.0`       | Quanto veloci scorrono le nuvole. `0` le tiene ferme, un valore negativo le inverte                                                                                                                                                                                       |
| `cloudLayers`      | no           | elenco di oggetti JSON        | nessuno     | Più strati di nuvole. Vedi [Nebbia, luce, nuvole e calore](#nebbia-luce-nuvole-e-calore)                                                                                                                                                                                  |
| `groundLevel`      | no           | intero                        | `63`        | Livello del mare, usato per l'orizzonte e per la ricerca dello spawn                                                                                                                                                                                                      |
| `movementFactor`   | no           | decimale                      | `1.0`       | Rapporto di distanza con l'overworld. Il Nether usa 8                                                                                                                                                                                                                     |
| `fogColor`         | no           | colore esadecimale o `sample` | nessuno     | Tinta della nebbia a mezzogiorno. Di notte si scurisce come la nebbia vanilla. `sample` fonde il cielo con il terreno attorno al giocatore                                                                                                                                |
| `showFog`          | no           | booleano                      | `false`     | `true`: nebbia fitta, come nel Nether. `false`: non c'è nebbia fitta                                                                                                                                                                                                      |
| `fogDensity`       | no           | decimale, da 0 a 1            | `0.0`       | Quanto è fitta la nebbia. `0` mantiene la distanza vanilla, `1` la chiude a 8 blocchi                                                                                                                                                                                     |
| `fogGroundWeight`  | no           | decimale, da 0 a 1            | `0.5`       | Con `fogColor: sample`, quanto conta il terreno rispetto al cielo                                                                                                                                                                                                         |
| `skyColor`         | no           | colore esadecimale            | nessuno     | Tinta del cielo a mezzogiorno. Di notte si scurisce e con pioggia e temporale si fa grigia come il cielo vanilla                                                                                                                                                          |
| `fixedTime`        | no           | intero, tick                  | nessuno     | Blocca l'ora del giorno                                                                                                                                                                                                                                                   |
| `sunriseColors`    | no           | booleano                      | `true`      | Se alba e tramonto sono colorati: `true` lo sono, `false` non lo sono                                                                                                                                                                                                     |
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

Un corpo o il sole può attendere la ricerca. Dagli `gate`, il nome di un [varco](06-the-world-2.md#varchi), e resta fuori dal cielo del giocatore finché quel varco non è aperto per lui. Il varco non richiede `dimension`. Un elenco dato da un ambiente sostituisce quello della dimensione, varchi compresi.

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

`roll` fa ruotare il sole, la luna o un corpo attorno al centro della propria immagine, in senso orario come lo si guarda, e `spin` continua a farla girare di quei gradi al secondo di tempo di gioco, sommati a `roll`. L'immagine mantiene il proprio angolo rispetto al percorso che segue. `tilt` sposta il sole o la luna vanilla fuori dal percorso del sole, verso nord se positivo, come fa `bodies[].tilt` per un corpo. L'anello di un corpo non ruota con la sua immagine, e il sole del cielo proprio di AsmodeusCore non viene ruotato. Le chiavi `moon` vengono ignorate quando `bodies` è impostato.

`sun.color` tinge il sole e `sun.auraColor` stende attorno a esso un bagliore morbido, una foschia solare. Entrambi si attenuano con la pioggia e con `sunBrightness`, come il sole. Funzionano nel cielo vanilla di una [dimensione esistente](#dimensioni-esistenti), nel cielo dell'Overworld di AsmodeusCore e su un [corpo celeste di Galacticraft](#corpi-celesti-di-galacticraft), oltre che nel cielo proprio di RDPL, e una [finestra temporale](#il-blocco-time) può cambiarli per una parte della giornata. Un corpo pensato come stella riceve lo stesso bagliore e le stesse linee del sole.

| Chiave                 | Obbligatorio | Valore                            | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                |
| ---------------------- | ------------ | --------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | no           | percorso della texture            | il sole vanilla  | L'immagine del sole                                                                                                                                                                                                                                                                                                    |
| `sun.size`             | no           | decimale                          | `30`             | Metà della larghezza del sole a una distanza di 100. `0` lo nasconde                                                                                                                                                                                                                                                   |
| `sun.color`            | no           | colore esadecimale                | bianco           | Tinta del sole                                                                                                                                                                                                                                                                                                         |
| `sun.gate`             | no           | nome del varco                    | nessuno          | Nasconde il sole a ogni giocatore finché questo varco non è aperto per lui. Un nome che nessun varco ha mostra il sole e registra un errore                                                                                                                                                                            |
| `sun.auraColor`        | no           | colore esadecimale                | nessuno          | Colore del bagliore attorno al sole. Senza di esso non c'è bagliore                                                                                                                                                                                                                                                    |
| `sun.auraSize`         | no           | decimale                          | `1.5`            | Raggio del bagliore come multiplo di `sun.size`. `0` lo nasconde. Senza `sun.auraColor` non ha effetto                                                                                                                                                                                                                 |
| `sun.auraHorizon`      | no           | decimale, gradi                   | `0`              | Se impostato, il bagliore sfuma con l'altezza del sole: pieno all'orizzonte, assente a questi gradi sopra di esso. `0` mantiene il bagliore costante                                                                                                                                                                   |
| `sun.lineCount`        | no           | intero, 0 a 64                    | `0`              | Numero di linee sottili che si irradiano dal sole, distribuite in modo uniforme a partire dal punto medio dei suoi bordi. Con `8` ne esce una da ogni angolo e da ogni punto medio dei bordi. `0` non ne disegna nessuna                                                                                               |
| `sun.lineStart`        | no           | decimale, 0 a 1000                | `0.25`           | Dove iniziano le linee, come multiplo di `sun.size`, misurato fino al bordo del quadrato. `0.25` è il bordo visibile della texture del sole vanilla, `1` il bordo completo del quad della texture                                                                                                                      |
| `sun.lineLength`       | no           | decimale, 0 a 1000                | `3`              | Quanto si estende ogni linea oltre il suo inizio, come multiplo di `sun.size`. La linea sfuma fino a sparire alla fine. Le linee seguono l'inclinazione e la rotazione del sole e sfumano con la pioggia, ma non all'orizzonte: le linee lunghe possono quindi alzarsi sopra l'orizzonte mentre il sole è appena sotto |
| `sun.lineWidth`        | no           | decimale, 0 a 10                  | `0.02`           | Larghezza piena della linea come frazione di `sun.size`                                                                                                                                                                                                                                                                |
| `sun.lineColor`        | no           | colore esadecimale                | `#40C0C0C0`      | Colore delle linee. Con 8 cifre è ARGB, con 6 cifre è completamente opaco. L'alfa determina l'intensità all'inizio della linea                                                                                                                                                                                         |
| `moon.texture`         | no           | percorso della texture            | la luna vanilla  | L'immagine della luna: una tavola delle sue otto fasi, quattro in orizzontale e due in verticale, come `moon_phases.png` vanilla, a meno che `moon.phases` sia `false`                                                                                                                                                 |
| `moon.phases`          | no           | booleano                          | `true`           | `true` legge l'immagine della luna come una tavola di otto fasi, quattro in orizzontale e due in verticale. `false` disegna l'intera immagine come una sola luna ogni notte, e sposta la dimensione sul cielo proprio di RDPL                                                                                          |
| `moon.size`            | no           | decimale                          | `20`             | Metà della larghezza della luna a una distanza di 100. `0` la nasconde. Omesso con `bodies`                                                                                                                                                                                                                            |
| `bodies[].texture`     | sì           | percorso della texture            |                  | L'immagine del corpo                                                                                                                                                                                                                                                                                                   |
| `bodies[].size`        | no           | decimale                          | `20`             | Metà della sua larghezza a una distanza di 100. La luna vanilla è `20`                                                                                                                                                                                                                                                 |
| `bodies[].angle`       | no           | decimale, gradi                   | `180`            | A che distanza lungo il percorso del sole si trova dietro il sole. `180` è dove sta la luna vanilla. Con `followsTime` a `false` si misura dallo zenit, quindi `0` è lo zenit e `90` l'orizzonte                                                                                                                       |
| `bodies[].tilt`        | no           | decimale, gradi                   | `0`              | Di quanto si trova fuori dal percorso del sole, a nord o a sud. `angle` corre lungo il percorso, `tilt` di traverso                                                                                                                                                                                                    |
| `bodies[].body`        | no           | nome                              | nessuno          | Un corpo celeste del pack, per nome o per nome del file. Se imposta un `ring`, lo stesso anello viene disegnato attorno a questo corpo, dietro e davanti a esso                                                                                                                                                        |
| `sun.tilt`             | no           | decimale, gradi                   | `0`              | Di quanto il sole si trova fuori dal suo percorso, a nord o a sud, come `bodies[].tilt` per un corpo                                                                                                                                                                                                                   |
| `sun.roll`             | no           | decimale, gradi                   | `0`              | Ruota l'immagine del sole attorno al proprio centro, in senso orario                                                                                                                                                                                                                                                   |
| `sun.spin`             | no           | decimale, gradi al secondo        | `0`              | Continua a far girare l'immagine, si somma a `roll`. Un valore negativo la fa girare al contrario                                                                                                                                                                                                                      |
| `sun.flip`             | no           | `horizontal`, `vertical` o `both` | nessuno          | Specchia l'immagine: `horizontal` da sinistra a destra, `vertical` dall'alto al basso, `both` in entrambi i sensi. Maiuscole e minuscole non contano. Qualsiasi altro valore registra un avviso e l'immagine resta senza specchio                                                                                      |
| `moon.tilt`            | no           | decimale, gradi                   | `0`              | Di quanto la luna vanilla si trova fuori dal suo percorso, come `sun.tilt`. Ignorato con `bodies`                                                                                                                                                                                                                      |
| `moon.roll`            | no           | decimale, gradi                   | `0`              | Ruota l'immagine della luna attorno al proprio centro, in senso orario. Ignorato con `bodies`                                                                                                                                                                                                                          |
| `moon.spin`            | no           | decimale, gradi al secondo        | `0`              | Continua a far girare l'immagine della luna, come `sun.spin`. Ignorato con `bodies`                                                                                                                                                                                                                                    |
| `moon.flip`            | no           | `horizontal`, `vertical` o `both` | nessuno          | Specchia l'immagine della luna, come `sun.flip`. Omesso con `bodies`                                                                                                                                                                                                                                                   |
| `bodies[].roll`        | no           | decimale, gradi                   | `0`              | Ruota la sua immagine attorno al proprio centro, in senso orario. Un anello di `body` resta com'è                                                                                                                                                                                                                      |
| `bodies[].spin`        | no           | decimale, gradi al secondo        | `0`              | Continua a far girare l'immagine, si somma a `roll`. Un valore negativo la fa girare al contrario                                                                                                                                                                                                                      |
| `bodies[].flip`        | no           | `horizontal`, `vertical` o `both` | nessuno          | Specchia la sua immagine, come `sun.flip`. Un anello da `body` resta com'è                                                                                                                                                                                                                                             |
| `bodies[].followsTime` | no           | booleano                          | `true`           | `true`: gira con il sole. `false`: resta fermo nel cielo invece di farlo                                                                                                                                                                                                                                               |
| `bodies[].gate`        | no           | nome di varco                     | nessuno          | Nasconde il corpo a ogni giocatore finché questo varco non è aperto per lui. Un nome che nessun varco ha mostra il corpo e registra un errore                                                                                                                                                                          |
| `bodies[].brightness`  | no           | decimale, 0 a 1                   | `moonBrightness` | Quanto è luminoso questo corpo quando viene disegnato, al posto di `moonBrightness` e non moltiplicato per esso. Se omesso, il corpo usa `moonBrightness`                                                                                                                                                              |
| `bodies[].auraColor`   | no           | colore esadecimale                | nessuno          | Colore di un bagliore attorno al corpo, come [`sun.auraColor`](#il-renderer-del-cielo). Senza di esso non c'è bagliore                                                                                                                                                                                                 |
| `bodies[].auraSize`    | no           | decimale                          | `1.5`            | Raggio del bagliore come multiplo di `bodies[].size`, come `sun.auraSize`. `0` lo nasconde. Senza `bodies[].auraColor` non ha effetto                                                                                                                                                                                  |
| `bodies[].auraHorizon` | no           | decimale, gradi                   | `0`              | Se impostato, il bagliore sfuma con l'altezza del corpo, come `sun.auraHorizon`. `0` mantiene il bagliore costante                                                                                                                                                                                                     |
| `bodies[].lineCount`   | no           | intero, 0 a 64                    | `0`              | Numero di linee sottili che si irradiano dal corpo, come `sun.lineCount`. `0` non ne disegna nessuna                                                                                                                                                                                                                   |
| `bodies[].lineStart`   | no           | decimale, 0 a 1000                | `0.25`           | Dove iniziano le linee, come multiplo di `bodies[].size`, come `sun.lineStart`                                                                                                                                                                                                                                         |
| `bodies[].lineLength`  | no           | decimale, 0 a 1000                | `3`              | Quanto si estende ogni linea oltre il suo inizio, come multiplo di `bodies[].size`, come `sun.lineLength`. La linea sfuma fino a sparire alla fine                                                                                                                                                                     |
| `bodies[].lineWidth`   | no           | decimale, 0 a 10                  | `0.02`           | Larghezza piena della linea come frazione di `bodies[].size`, come `sun.lineWidth`                                                                                                                                                                                                                                     |
| `bodies[].lineColor`   | no           | colore esadecimale                | `#40C0C0C0`      | Colore delle linee, come `sun.lineColor`. Con 8 cifre è ARGB, con 6 cifre è completamente opaco                                                                                                                                                                                                                        |
| `stars.count`          | no           | intero                            | `1500`           | Quante stelle                                                                                                                                                                                                                                                                                                          |
| `stars.size`           | no           | decimale                          | `0.15`           | La stella più piccola; la più grande è due terzi più grande ancora                                                                                                                                                                                                                                                     |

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

`fogDimsSky` lascia che la nebbia spessa nasconda il cielo. Il sole, la luna, i corpi e le stelle del [tuo cielo](#il-renderer-del-cielo), la [skybox e l'aurora](#skybox-aurora-e-arcobaleno) sfumano di `fogDimsSky` per la densità della nebbia in vigore, compresa quella di una [finestra oraria](#il-blocco-time), e la skybox prende il colore della nebbia mentre sfuma. L'arcobaleno non sfuma con essa.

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

| Chiave               | Obbligatorio | Valore                        | Predefinito                      | Cosa fa                                                                                                               |
| -------------------- | ------------ | ----------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | no           | stringa                       | `full`                           | `full`, `block` o `moon`, come sopra                                                                                  |
| `darkness.moonLight` | no           | lista di 5 decimali, da 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | In modalità `moon`, la luce notturna del cielo con lo 0, 25, 50, 75 e 100% di luna                                    |
| `darkness.grayNight` | no           | booleano                      | `false`                          | `true`: luce notturna del cielo grigia in modalità `block` e `moon`. `false`: la luce del cielo non è grigia di notte |
| `darkness.endGlow`   | no           | booleano                      | `true`                           | `true`: nell'End mantiene il bagliore uniforme; `false` lo toglie                                                     |
| `darkness.gamma`     | no           | decimale, da 0 a 1            | nessuno                          | Blocca l'impostazione della luminosità in questa dimensione                                                           |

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
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` moltiplica a parte il colore delle foglie di betulla. Se manca, le foglie di betulla usano `foliageTint` come tutte le altre.

`grassTint` moltiplica il colore di erba, erba alta, felci e canna da zucchero, e `foliageTint` quello di foglie e rampicanti. Con il `tintMode` predefinito il colore proprio del bioma resta visibile. Entrambe le chiavi funzionano anche dentro il `sky` di un ambiente, ed è così che una stagione cambia le piante. Gli oggetti in mano e nei menu mantengono i loro colori.

`tintMode` stabilisce come `grassTint`, `foliageTint` e `birchTint` si combinano con il colore proprio della pianta. `multiply`, il predefinito, le moltiplica, quindi il colore del bioma resta visibile. `overlay` mantiene le zone chiare e scure del bioma ma le attira verso la tinta, e un grigio medio `#808080` lo lascia più o meno com'era. `absolute` dipinge il colore della tinta stessa in ogni bioma, a parte l'ombreggiatura della texture; anche le foglie di betulla e di abete, che vanilla disegna in un colore fisso, lo prendono, quindi un `birchTint` assoluto dà alla betulla un colore proprio. Una tinta non impostata mantiene il colore proprio della pianta in ogni modalità.

`snowColor` colora gli strati di neve e i blocchi di neve sul terreno. Il `snowColor` proprio di un bioma ha la precedenza su quello della dimensione, e i colori sfumano al confine tra biomi come fa l'erba.

`waterFogColor` e `lavaFogColor` sostituiscono il colore della nebbia che la telecamera vede sott'acqua o nella lava. Notte, profondità e visione notturna continuano a scurirlo o schiarirlo come fanno con il colore vanilla.

`starColor` colora le stelle, nel cielo vanilla come nel tuo, descritto in [Il renderer del cielo](#il-renderer-del-cielo). `starTwinkle` le fa scintillare: le stelle si dividono in otto gruppi che si attenuano e si illuminano ciascuno al proprio ritmo, e il valore indica quanto si attenuano, quindi con `1` un gruppo svanisce del tutto nel suo punto più basso.

`lightningColor` colora i fulmini.

| Chiave           | Obbligatorio | Valore                             | Predefinito   | Cosa fa                                                                                                |
| ---------------- | ------------ | ---------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------ |
| `snowColor`      | no           | colore esadecimale                 | bianco        | Tinta di strati e blocchi di neve                                                                      |
| `waterFogColor`  | no           | colore esadecimale                 | `050533`      | Colore della nebbia sott'acqua                                                                         |
| `lavaFogColor`   | no           | colore esadecimale                 | `991A00`      | Colore della nebbia nella lava                                                                         |
| `starColor`      | no           | colore esadecimale                 | bianco        | Tinta delle stelle                                                                                     |
| `starTwinkle`    | no           | decimale, da 0 a 1                 | `0.0`         | Quanto si attenuano le stelle mentre scintillano. `0` le mantiene stabili                              |
| `grassTint`      | no           | colore esadecimale                 | bianco        | Moltiplica il colore di erba, erba alta, felci e canna da zucchero, secondo `tintMode`                 |
| `foliageTint`    | no           | colore esadecimale                 | bianco        | Moltiplica il colore di foglie e rampicanti, secondo `tintMode`                                        |
| `birchTint`      | no           | colore esadecimale                 | `foliageTint` | Moltiplica il colore delle foglie di betulla, secondo `tintMode`                                       |
| `tintMode`       | no           | `multiply`, `overlay` o `absolute` | `multiply`    | Come le tre tinte della pianta si combinano con il suo colore: moltiplicate, sovrapposte o sostitutive |
| `lightningColor` | no           | colore esadecimale                 | `737380`      | Tinta dei fulmini                                                                                      |

### Skybox, aurora e arcobaleno

*dimensioni*

Anche queste chiavi stanno nel blocco `sky`, e anch'esse sono disegnate solo sul client.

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

`skybox.yaw` ruota lo skybox in senso orario visto dall'alto, `skybox.pitch` lo inclina attorno all'asse est-ovest e `skybox.roll` attorno all'asse nord-sud, e `skybox.spin` continua a farlo girare attorno al proprio polo, dopo `pitch` e `roll`, in gradi al secondo di tempo di gioco; un valore positivo lo ruota in senso orario visto dall'alto, come `yaw`. Con `skybox.followsTime` impostato a `true`, gira durante il giorno insieme alle stelle. `aurora.yaw` ruota le cortine in senso orario visto dall'alto. L'arcobaleno, il bagliore dell'alba e le stelle non ruotano.

Una sola immagine avvolta attorno a tutto il cielo al posto delle sei facce:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` dipinge sul cielo le tue immagini, dietro il bagliore dell'alba, il sole, la luna e le stelle. Indica tutte e sei le facce di un cubo come percorsi completi di texture, disposte come il cubo spiegato: `up` incontra il bordo superiore di `north`, `down` il suo bordo inferiore, `west` sta alla sua sinistra ed `east` alla sua destra, con `south` oltre `east`. Oppure indica solo `panorama`, un'unica immagine 2:1 avvolta attorno a tutto il cielo: il suo bordo sinistro è rivolto a nord e prosegue in senso orario attraverso est, sud e ovest, la riga in alto è dritta verso l'alto e quella in basso dritta verso il basso. Uno skybox a cui manca una faccia e senza panorama viene scartato, con un errore nel log.

`aurora` stende tende luminose basse sul cielo settentrionale di notte. Ondeggiano lentamente, compaiono con il calare del sole e scompaiono di giorno e con la pioggia. `color` è il colore alla base e `topColor` quello in cui sfumano in alto.

`rainbow` mostra un arcobaleno opposto al sole quando la pioggia smette di giorno. Svanisce nei due minuti dopo la fine della pioggia, e un nuovo acquazzone lo cancella.

Lo skybox, l'aurora e l'arcobaleno possono ciascuno attendere la ricerca, come può fare un [corpo](#il-renderer-del-cielo). Dagli `gate`, il nome di un [varco](06-the-world-2.md#varchi), e si mostra solo quando quel varco è aperto per il giocatore. Per l'arcobaleno, scrivi un oggetto al posto di `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Nessuna chiave vanilla dà a una dimensione immagini del cielo proprie, un'aurora o un arcobaleno, quindi funzionano allo stesso modo su ogni versione.

| Chiave               | Obbligatorio | Valore                            | Predefinito | Cosa fa                                                                                                                                                                                                             |
| -------------------- | ------------ | --------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | no           | percorso della texture            | nessuno     | Una faccia del cubo: `up`, `down`, `north`, `east`, `south` o `west`. Indicale tutte e sei                                                                                                                          |
| `skybox.panorama`    | no           | percorso della texture            | nessuno     | Un'unica immagine avvolta attorno a tutto il cielo, usata al posto delle facce                                                                                                                                      |
| `skybox.yaw`         | no           | decimale, gradi                   | `0`         | Ruota lo skybox in senso orario visto dall'alto                                                                                                                                                                     |
| `skybox.pitch`       | no           | decimale, gradi                   | `0`         | Inclina lo skybox attorno all'asse est-ovest                                                                                                                                                                        |
| `skybox.roll`        | no           | decimale, gradi                   | `0`         | Inclina lo skybox attorno all'asse nord-sud                                                                                                                                                                         |
| `skybox.spin`        | no           | decimale, gradi al secondo        | `0`         | Continua a far girare lo skybox attorno al proprio polo, dopo `pitch` e `roll`                                                                                                                                      |
| `skybox.flip`        | no           | `horizontal`, `vertical` o `both` | nessuno     | Specchia l'intero skybox allo stesso modo: `horizontal` da sinistra a destra, `vertical` dall'alto al basso, `both` in entrambi i sensi. Qualsiasi altro valore registra un avviso e lo skybox resta senza specchio |
| `skybox.followsTime` | no           | booleano                          | `false`     | `true`: lo skybox gira con il sole nel corso della giornata. `false`: non lo fa                                                                                                                                     |
| `aurora.color`       | no           | colore esadecimale                | `40FF90`    | Colore alla base delle tende                                                                                                                                                                                        |
| `aurora.topColor`    | no           | colore esadecimale                | `8040FF`    | Colore in alto, dove le tende sfumano                                                                                                                                                                               |
| `aurora.yaw`         | no           | decimale, gradi                   | `0`         | Ruota le cortine in senso orario visto dall'alto. `0` è il nord                                                                                                                                                     |
| `rainbow`            | no           | booleano o oggetto                | `false`     | `true` o un oggetto: mostra un arcobaleno dopo la pioggia. `false`: nessun arcobaleno                                                                                                                               |
| `skybox.gate`        | no           | nome del varco                    | nessuno     | Nasconde lo skybox a ogni giocatore finché questo varco non è aperto per lui. Un nome che nessun varco ha lo mostra e registra un errore                                                                            |
| `aurora.gate`        | no           | nome del varco                    | nessuno     | Lo stesso per l'aurora                                                                                                                                                                                              |
| `rainbow.gate`       | no           | nome del varco                    | nessuno     | Lo stesso per l'arcobaleno                                                                                                                                                                                          |

### Il blocco `physics`

*dimensioni*

| Chiave         | Obbligatorio | Valore            | Predefinito     | Cosa fa                                                                                 |
| -------------- | ------------ | ----------------- | --------------- | --------------------------------------------------------------------------------------- |
| `gravity`      | no           | decimale, sopra 0 | `1.0`           | Accelerazione di caduta qui, come moltiplicatore del vanilla. `0.17` è simile alla Luna |
| `fallDamage`   | no           | decimale, sopra 0 | `1.0`           | Danno da caduta qui, come moltiplicatore                                                |
| `arrowGravity` | no           | decimale, sopra 0 | segue `gravity` | Quanto in fretta le frecce cadono qui, come moltiplicatore                              |

Sono gli stessi moltiplicatori di [Fisica del mondo](11-reference.md#fisica-del-mondo), impostati sulla dimensione. La riga `dimension=value` di un modello di mondo per questa dimensione ha comunque la precedenza; un valore nudo di un modello di mondo copre solo le dimensioni che non impostano nulla di proprio. Su un [corpo celeste di Galacticraft](#corpi-celesti-di-galacticraft) sono applicati da Galacticraft.

### Danno da buio

*dimensioni*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Un giocatore fermo dove la luce è pari o inferiore a `brightness` subisce `damage` ogni `interval` tick. Sono risparmiati i giocatori in modalità creativa o spettatore, e con la mod Grue installata sono risparmiati tutti: Grue allora dà la caccia nel buio, quindi aggiungi l'id della dimensione alla whitelist di dimensioni di Grue. `brightness` è la luce in cui sta il giocatore, da 0 a 1: con `ambientLight` a `0`, `0.05` vuol dire circa il livello di luce 2 o inferiore. Il danno ignora l'armatura, e lo calcola solo il server, quindi lo subiscono anche i giocatori senza la mod.

| Chiave                   | Obbligatorio | Valore                                     | Predefinito | Cosa fa                                                                                                                                                                                    |
| ------------------------ | ------------ | ------------------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `darkDamage.damage`      | no           | decimale, sopra 0                          | `2.0`       | Salute tolta per colpo. `2.0` è un cuore                                                                                                                                                   |
| `darkDamage.interval`    | no           | intero, tick, 1 o più                      | `100`       | Tick tra un colpo e l'altro. `100` sono 5 secondi                                                                                                                                          |
| `darkDamage.brightness`  | no           | decimale, da 0 a 1                         | `0.05`      | Colpisce a questa luce o più buio                                                                                                                                                          |
| `darkDamage.immunity`    | no           | nome di pozione                            | nessuno     | Un giocatore con questo effetto non subisce danni da buio. Come [esposizione](05-creatures-and-hazards-2.md#esposizioni) `immunity`                                                        |
| `darkDamage.immuneItems` | no           | elenco di nomi di oggetti                  | nessuno     | Un giocatore che indossa o tiene uno qualsiasi di questi oggetti (slot dell'armatura, entrambe le mani e slot di Baubles) non subisce danni da buio. Un nome può essere anche `#ore` o `*` |
| `darkDamage.immuneTeams` | no           | elenco di nomi di squadre dello scoreboard | nessuno     | I membri di queste squadre non subiscono danni da buio                                                                                                                                     |

### Eventi del cielo

*dimensioni*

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

Una stella può portare luce con `lightBlock`, come in `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: circa due volte al secondo, finché una stella caduta di questo evento è a terra o sta cadendo nella dimensione, quel blocco viene messo nella cella d'aria in cui si trova, e viene tolto appena la stella si sposta o viene raccolta. Rendi `lightBlock` un blocco invisibile con un livello di `light` e senza collisione (`opaque` e `fullCube` false, `lightOpacity` 0, `bounds` piccoli). Il gioco ricorda le celle illuminate solo mentre è in esecuzione, quindi dopo un riavvio un blocco di luce rimasto resta finché qualcosa non lo toglie; dai al blocco un `randomTick` (una chiave dei blocchi) che lo trasformi in `minecraft:air` (per esempio con `chance` `0.5`) così sparisce da solo. Una meteora non ha bisogno di questa chiave, perché il suo `block` che cade può essere un blocco con un livello di `light`.

`afterVisit` cambia la probabilità dopo che un qualsiasi giocatore è stato nella dimensione indicata, in qualunque momento dall'inizio del mondo: la dimensione è un nome o id come negli elenchi `dimensions`, e la sua `chance` ha le stesse due forme di quella dell'evento (un numero, oppure `day` e `night`); se manca, resta quella dell'evento. Fino ad allora vale la `chance` propria dell'evento.

Ogni minuto, ogni giocatore ha una probabilità `chance` di vedere cadere una stella: un oggetto del tipo `item` compare a 16-48 blocchi di distanza, `height` blocchi sopra di lui, e cade a terra con una scia di particelle, dove chiunque può raccoglierlo. Le stelle sono normali oggetti caduti e la scia è fatta di normali particelle, quindi anche i giocatori senza la mod le vedono. Il tiro viene fatto per ogni giocatore della dimensione, solo mentre la dimensione (o il suo [ambiente](#ambienti)) elenca l'evento. La stella cadente è un oggetto normale, quindi viene salvata con il mondo come qualsiasi altro oggetto caduto; dopo un riavvio si trova ancora dove è caduta, ma non mostra più la scia.

Un meteorite è un blocco che cade in picchiata e colpisce: esplode, lascia una struttura e può portare con sé delle creature. Cade entro `radius` blocchi dal giocatore per cui è stato fatto il tiro. Se quel punto è fuori dal terreno caricato, il meteorite aspetta e colpisce la prima volta che il punto viene caricato, quindi i meteoriti cadono anche dove non c'è nessuno; `locateAs` rende ogni meteorite trovabile con `/locate <name>`, anche quelli in attesa. `keepOff` impedisce a un secondo meteorite di cadere vicino a uno recente. Nessun meteorite cade durante i primi `graceDays` giorni del mondo. Un meteorite in aria quando il server si ferma, o quando la sua area si scarica, viene salvato con il mondo e prosegue la caduta, con la sua scia, quando l'area viene caricata di nuovo; ciò che fa all'impatto viene deciso quando viene tirato. I meteoriti sono normali blocchi che cadono, particelle, esplosioni e testo in chat, quindi anche i giocatori senza la mod li vedono, purché `block` sia un blocco vanilla.

| Chiave                              | Obbligatorio | Valore                                                   | Predefinito        | Cosa fa                                                                                                                                          |
| ----------------------------------- | ------------ | -------------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `skyEvents[].type`                  | sì           | `star`, `meteor`                                         | nessuno            | Il tipo di evento. Le voci di un altro tipo vengono ignorate                                                                                     |
| `skyEvents[].item`                  | sì           | id di oggetto                                            | nessuno            | L'oggetto che cade. Solo per le stelle                                                                                                           |
| `skyEvents[].chance`                | no           | float, da 0 a 1, oppure { "day": float, "night": float } | `0.3`              | Probabilità per giocatore ogni volta. `1` significa sempre. La forma a oggetto dà una probabilità di giorno e una di notte                       |
| `skyEvents[].per`                   | no           | `player_minute`                                          | `player_minute`    | Quante volte viene tirata la probabilità: una volta al minuto per ogni giocatore                                                                 |
| `skyEvents[].night`                 | no           | booleano                                                 | `false`            | `true` permette all'evento di accadere solo di notte (probabilità di giorno pari a 0)                                                            |
| `skyEvents[].height`                | no           | `[min, max]`, da 1 a 256                                 | `[32, 64]`         | Blocchi sopra il giocatore dove compare una stella, o sopra il suolo dove compare un meteorite                                                   |
| `skyEvents[].sound`                 | no           | id di suono                                              | nessuno            | Suono riprodotto vicino al giocatore quando cade una stella, o dove colpisce un meteorite                                                        |
| `skyEvents[].trail`                 | no           | nome di particella                                       | nessuno            | Particella lasciata lungo la caduta, come `fireworksSpark`                                                                                       |
| `skyEvents[].lightBlock`            | no           | id di blocco                                             | nessuno            | Solo per le stelle. Un blocco messo, per fare luce, nella cella d'aria in cui una stella giace o cade, e tolto quando si sposta o sparisce       |
| `skyEvents[].afterVisit.dimension`  | no           | nome o id di dimensione                                  | nessuno            | Dopo che un qualsiasi giocatore ha visitato questa dimensione, `afterVisit.chance` sostituisce `chance`. Obbligatorio se `afterVisit` è indicato |
| `skyEvents[].afterVisit.chance`     | no           | float, da 0 a 1, oppure { "day": float, "night": float } | quella dell'evento | La probabilità usata dopo la visita. `night` a `true` sull'evento azzera comunque il valore di giorno                                            |
| `skyEvents[].graceDays`             | no           | numero intero, 0 o più                                   | `0`                | Solo per i meteoriti. Giorni all'inizio del mondo in cui nessun meteorite cade                                                                   |
| `skyEvents[].radius`                | no           | numero intero, da 0 a 100000                             | `128`              | Solo per i meteoriti. Blocchi dal giocatore dove il meteorite può atterrare                                                                      |
| `skyEvents[].block`                 | no           | id di blocco                                             | `minecraft:magma`  | Solo per i meteoriti. Il blocco che cade                                                                                                         |
| `skyEvents[].keepOff.chunks`        | no           | numero intero                                            | `0`                | Solo per i meteoriti. Nessun altro meteorite atterra entro questo numero di chunk da questo. `0` significa disattivato                           |
| `skyEvents[].keepOff.ticks`         | no           | numero intero                                            | `0`                | Solo per i meteoriti. Per quanti tick resta attivo `keepOff.chunks`                                                                              |
| `skyEvents[].structures`            | no           | array di oggetti                                         | nessuno            | Solo per i meteoriti. Strutture lasciate all'impatto, una scelta per peso, centrate sul punto d'impatto                                          |
| `skyEvents[].structures[].template` | sì           | id del modello di struttura                              | nessuno            | La struttura                                                                                                                                     |
| `skyEvents[].structures[].weight`   | no           | numero intero, 1 o più                                   | `1`                | Quanto è probabile che venga scelta                                                                                                              |
| `skyEvents[].explosion`             | no           | float, da 0 a 16                                         | `0`                | Solo per i meteoriti. Potenza dell'esplosione all'impatto (il TNT è 4). `0` significa nessuna                                                    |
| `skyEvents[].summons`               | no           | array di oggetti                                         | nessuno            | Solo per i meteoriti. Creature che compaiono all'impatto                                                                                         |
| `skyEvents[].summons[].entity`      | sì           | id di entità                                             | nessuno            | La creatura                                                                                                                                      |
| `skyEvents[].summons[].min`         | no           | numero intero, da 0 a 64                                 | `1`                | Il minimo che compare                                                                                                                            |
| `skyEvents[].summons[].max`         | no           | numero intero, da 0 a 64                                 | `min`              | Il massimo che compare                                                                                                                           |
| `skyEvents[].message`               | no           | testo                                                    | nessuno            | Solo per i meteoriti. Riga di chat inviata a ogni giocatore della dimensione all'impatto                                                         |
| `skyEvents[].locateAs`              | no           | nome                                                     | nessuno            | Solo per i meteoriti. Nome con cui `/locate` trova il meteorite                                                                                  |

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

`windows` cambia alcune chiavi di `sky` e `weather` per una parte di ogni giornata: qui nebbia di notte, una nebbia più leggera e un sole rosso e velato intorno all'alba, e pioggia solo di notte. `from` e `to` sono orari del giorno sulla consueta scala di 24000 tick, dove 0 è l'alba, 6000 mezzogiorno, 12000 il tramonto e 18000 mezzanotte, e si allungano con `dayLength`, quindi 13000 cade sempre subito dopo il tramonto. Una finestra con `from` maggiore di `to` prosegue oltre la mezzanotte. Dove le finestre si sovrappongono, vale la prima dell'elenco. Con `fixedTime` l'ora del giorno non si muove mai, quindi una finestra o vale sempre o non vale mai.

I cambiamenti di nebbia e di sole sfumano in uno o due secondi quando una finestra inizia e finisce. Fuori da tutte le finestre valgono le chiavi proprie della dimensione.

| Chiave                            | Obbligatorio | Valore                        | Predefinito             | Cosa fa                                                                                                         |
| --------------------------------- | ------------ | ----------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | no           | intero, tick                  | `24000`                 | Quanto dura qui un giorno con la sua notte. La fase lunare continua a girare una volta ogni 24000 tick          |
| `windows[].from`                  | sì           | intero, da 0 a 24000          |                         | Ora del giorno in cui la finestra inizia                                                                        |
| `windows[].to`                    | sì           | intero, da 0 a 24000          |                         | Ora del giorno in cui finisce                                                                                   |
| `windows[].sky.fogDensity`        | no           | decimale, da 0 a 1            | quello della dimensione | [`fogDensity`](#il-blocco-sky) durante la finestra                                                              |
| `windows[].sky.fogColor`          | no           | colore esadecimale o `sample` | quello della dimensione | [`fogColor`](#il-blocco-sky) durante la finestra                                                                |
| `windows[].sky.sun.color`         | no           | colore esadecimale            | quello della dimensione | [`sun.color`](#il-renderer-del-cielo) durante la finestra                                                       |
| `windows[].sky.sun.auraColor`     | no           | colore esadecimale            | quello della dimensione | [`sun.auraColor`](#il-renderer-del-cielo) durante la finestra                                                   |
| `windows[].weather.precipitation` | no           | `false`                       | quello della dimensione | `false`: pioggia e temporali si spengono e non tornano per tutta la finestra                                    |
| `windows[].weather.alwaysRain`    | no           | booleano                      | quello della dimensione | `true`: [`alwaysRain`](#il-blocco-weather) è `true` durante la finestra. `false`: è `false` durante la finestra |

Qualsiasi altra chiave in una finestra viene ignorata con un errore nel log, così come `precipitation: true` o `alwaysRain: true` in una dimensione con `precipitation` a `false`.

### Il blocco `weather`

*dimensioni*

| Chiave                  | Obbligatorio | Valore                     | Predefinito              | Cosa fa                                                                                                                                                                                                                                                             |
| ----------------------- | ------------ | -------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | no           | booleano                   | `true`                   | `true`: il meteo segue il ciclo. `false`: qui non piove, non nevica e non ci sono temporali                                                                                                                                                                         |
| `lightning`             | no           | booleano                   | `true`                   | `true`: pioggia e temporali arrivano con i fulmini. `false`: arrivano senza fulmini                                                                                                                                                                                 |
| `snow`                  | no           | booleano                   | `true`                   | `true`: la neve si deposita. `false`: la neve non si deposita mai                                                                                                                                                                                                   |
| `freeze`                | no           | booleano                   | `true`                   | `true`: l'acqua gela negli ambienti freddi. `false`: l'acqua non gela mai                                                                                                                                                                                           |
| `alwaysRain`            | no           | booleano                   | `false`                  | `true`: qui piove sempre senza schiarite, prima di qualsiasi `cycle`. `false`: il `cycle` imposta il meteo come di consueto. Omesso con `precipitation` a `false`                                                                                                   |
| `cycle.rainTicks`       | no           | intero o `[min, max]`      | `[1000, 4600]`           | Quanto dura un acquazzone                                                                                                                                                                                                                                           |
| `cycle.clearTicks`      | no           | intero o `[min, max]`      | `[1000, 3000]`           | Quanto dura la pausa asciutta tra gli acquazzoni                                                                                                                                                                                                                    |
| `cycle.maxStrength`     | no           | decimale, sopra 0 fino a 1 | `0.6`                    | Il massimo che raggiunge un acquazzone. Ogni acquazzone oscilla tra un quarto di questo valore e il valore intero. Durante un temporale la pioggia ignora questo valore e arriva a piena intensità                                                                  |
| `cycle.thunderTicks`    | no           | intero o `[min, max]`      | nessuno                  | Quanto dura un temporale. Senza di esso il ciclo non ha mai temporali                                                                                                                                                                                               |
| `cycle.calmTicks`       | no           | intero o `[min, max]`      | `[12000, 180000]`        | Quanto dura la calma tra un temporale e l'altro                                                                                                                                                                                                                     |
| `cycle.thunderStrength` | no           | decimale, sopra 0 fino a 1 | `1`                      | Quanto si scurisce un temporale. I fulmini cadono solo sopra `0.9`                                                                                                                                                                                                  |
| `rain.particle`         | no           | nome della particella      | `droplet`                | Cosa schizza dove cade la pioggia                                                                                                                                                                                                                                   |
| `rain.sound`            | no           | nome del suono             | `minecraft:weather.rain` | Il suono della pioggia                                                                                                                                                                                                                                              |
| `rain.volume`           | no           | decimale                   | `0.2`                    | Il suo volume, dimezzato quando la pioggia cade sopra di te                                                                                                                                                                                                         |
| `rain.interval`         | no           | intero                     | `3`                      | Quanto raramente il suono viene riprodotto; più è alto, più è rado, `0` lo riproduce a ogni occasione                                                                                                                                                               |
| `rain.color`            | no           | colore esadecimale         | `#FFFFFF`                | Tinta della pioggia che cade                                                                                                                                                                                                                                        |
| `rain.snowColor`        | no           | colore esadecimale         | `#FFFFFF`                | Tinta della neve che cade                                                                                                                                                                                                                                           |
| `rain.colorMode`        | no           | `multiply` o `solid`       | `multiply`               | Come `rain.color` si combina con la texture della pioggia: `multiply` colora le strisce grigio-azzurre, quindi i colori vivaci risultano scuri; `solid` disegna le strisce in `rain.color`, mantenendone forma e trasparenza; la luce notturna le scurisce comunque |
| `rain.angle`            | no           | decimale, da 0 a 180       | `0`                      | Gradi rispetto alla verticale: `90` soffia di lato, `180` sale dritta verso l'alto. Viene disegnata inclinata di 75 gradi al massimo                                                                                                                                |
| `rain.heading`          | no           | decimale, gradi            | `0`                      | Da che parte soffia: `0` sud, `90` ovest, `180` nord, `270` est                                                                                                                                                                                                     |
| `rain.splashColor`      | no           | colore esadecimale         | senza tinta              | Tinta degli spruzzi dove cade la pioggia. Senza, non hanno tinta                                                                                                                                                                                                    |
| `rain.splashUpward`     | no           | booleano                   | `false`                  | `true`: la pioggia che sale (`angle` oltre `90`) schizza comunque a terra e riproduce il suo suono. `false`: la pioggia che sale non schizza né riproduce il suo suono                                                                                              |
| `wind.gust`             | no           | decimale, da 0 a 90        | `15`                     | Gradi che una raffica aggiunge ad `angle` al suo picco, senza mai superare l'orizzontale                                                                                                                                                                            |
| `wind.every`            | no           | intero o `[min, max]`      | `[200, 600]`             | Tick da una raffica alla successiva                                                                                                                                                                                                                                 |
| `wind.swing`            | no           | decimale, da 0 a 180       | `30`                     | Gradi di cui una raffica sposta `heading` da una parte o dall'altra                                                                                                                                                                                                 |

Un blocco `wind` rende la pioggia a raffiche. Di tanto in tanto una raffica la inclina fino a `gust` gradi in più e sposta la sua direzione fino a `swing` gradi da un lato, salendo e spegnendosi nell'arco di quattro secondi; le raffiche arrivano a distanza di `every` tick. Pioggia e neve si inclinano con essa, e le particelle ambientali della dimensione scorrono nella direzione in cui si inclina la pioggia, con o senza raffiche. Un blocco `wind` senza un blocco `rain` dà alla pioggia i suoi valori predefiniti.

Le altre dimensioni condividono la pioggia dell'overworld. Un `cycle` dà a questa un meteo tutto suo: gli acquazzoni vanno e vengono con i tempi indicati sopra, qualunque cosa faccia l'overworld. Con `thunderTicks` ci sono anche i temporali, con tempi propri; un temporale che incontra un acquazzone porta l'acquazzone alla piena intensità, scurisce il cielo e, con `lightning` impostato a `true`, porta i fulmini. `weatherCeiling` in un [modello di mondo](#modelli-di-mondo) continua a limitare fin dove arriva la pioggia. Una [finestra temporale](#il-blocco-time) con `precipitation: false` tiene la pioggia al resto della giornata: un acquazzone già in corso si spegne in pochi secondi e il tempo aspetta che la finestra finisca; una con `alwaysRain` fa piovere a dirotto per la sua parte della giornata.

Un blocco `rain` cambia aspetto e suono di pioggia e neve qui, con o senza `cycle`; senza di esso hanno l'aspetto e il suono vanilla. Funziona allo stesso modo su un pianeta o una luna di Galacticraft.

### Il blocco `ambience`

*dimensioni*

| Chiave           | Obbligatorio | Valore                | Predefinito      | Cosa fa                                                                                                                                                                                                                          |
| ---------------- | ------------ | --------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | no           | nome del suono        | nessuno          | Musica riprodotta qui al posto dei brani abituali, anche in creativa. Arrivare interrompe il vecchio brano                                                                                                                       |
| `musicDelay`     | no           | intero o `[min, max]` | `[12000, 24000]` | Tick di silenzio tra due brani                                                                                                                                                                                                   |
| `loopSound`      | no           | nome del suono        | nessuno          | Un suono che si ripete finché sei qui, con dissolvenza in entrata quando arrivi e in uscita quando te ne vai                                                                                                                     |
| `ambientSound`   | no           | nome del suono        | nessuno          | Un suono riprodotto di tanto in tanto, come fanno i biomi moderni con i propri. Inviato dal server solo a quel giocatore                                                                                                         |
| `soundChance`    | no           | da 0.0 a 1.0          | `0.0111`         | La probabilità a ogni tick che `ambientSound` venga riprodotto                                                                                                                                                                   |
| `particle`       | no           | nome della particella | nessuno          | Una particella che fluttua nell'aria attorno a te, uno dei nomi di particella del gioco come `depthsuspend`, `townaura`, `reddust` o `mobSpellAmbient`                                                                           |
| `particleChance` | no           | da 0.0 a 1.0          | `0.00625`        | La sua densità, contata come la contano i biomi moderni: a ogni tick vengono provati circa 667 punti entro 16 blocchi e altri 667 entro 32, e in ognuno che non sia un blocco pieno compare la particella con questa probabilità |
| `particleColor`  | no           | colore esadecimale    | nessuno          | La tinta di una particella che ne accetta una: `reddust`, `mobSpell` e `mobSpellAmbient`                                                                                                                                         |

Un blocco `ambience` dà alla dimensione musica, suoni e particelle fluttuanti propri, come li ha un bioma moderno. L'impostazione video Particelle riduce le particelle come fa con quelle vanilla, e i suoni delle grotte del gioco continuano a essere riprodotti.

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

`environments` dà alla dimensione altri aspetti tra cui passare mentre si gioca. Ognuno è un insieme di chiavi `sky` e `ambience` posato sopra quelle della dimensione: una chiave che manca tiene il valore della dimensione, un oggetto come `sun` o `aurora` si unisce a quello della dimensione, e una lista come `cloudLayers` o `bodies` sostituisce la sua. Impostare `sun`, `moon`, `bodies` o `stars` porta in gioco il [renderer del cielo](#il-renderer-del-cielo), e `renderSky`, `renderClouds` e `renderWeather` spengono e riaccendono quelli vanilla. Un ambiente può anche dare [`windows` di tempo](#il-blocco-time), che vengono prima di quelli della dimensione dove si sovrappongono. Non può cambiare `dayLength` lì: un `time.dayLength` in un ambiente viene ignorato con un errore nel log, e `rules.dayLength` qui sotto è la chiave per quello.

`/rdplserver environment <dimension> <name>` porta la dimensione su un ambiente, e `default` le ridà il suo aspetto; `/rdplserver environment` elenca ogni dimensione che ha ambienti e quello che sta usando. Serve il livello di permesso 2, quindi una funzione può eseguirlo: il `runs` di una [regola della carta](08-game-modes.md#carte), un turno o un round del punteggio, un'incursione o un blocco comandi possono cambiare così il cielo, a un'ora del giorno, in un certo giorno, dopo un tempo di gioco o con qualsiasi altro innesco. La dimensione è il numero del suo `id`. L'ambiente in uso viene salvato con il mondo, quindi un riavvio lo mantiene, e il server lo invia a ogni giocatore che entra e a tutti quando cambia. Le [finestre orarie](#il-blocco-time) continuano ad applicarsi sopra.

Un ambiente con `layered` a `true` non sostituisce l'ambiente dell'intera dimensione in uso, come una stagione: viene attivato accanto, come uno con `biomes`, e copre l'intera dimensione o i suoi `biomes`. Le chiavi che omette vengono dall'ambiente sottostante, quindi una luna di sangue che dà solo uno `skyColor` mantiene la tinta della stagione, e una che dà solo `crops` mantiene i `saplings` della stagione. `fade` è il numero di tick in cui densità della nebbia, colore della nebbia e colore del sole entrano gradualmente quando l'ambiente si attiva ed escono quando si disattiva; il valore predefinito `0` li cambia subito.

Un ambiente con `biomes` vale solo in quei biomi. `/rdplserver environment <dimension> <name>` lo attiva accanto a quello che usa l'intera dimensione, e `/rdplserver environment <dimension> <name> off` lo disattiva di nuovo; `off` sull'ambiente dell'intera dimensione le ridà il suo aspetto. Ne possono essere attivi diversi insieme, e dove i loro biomi si sovrappongono vince l'ultimo attivato. Un giocatore che si trova in uno dei suoi biomi lo vede, e altrove la dimensione resta com'era. Ogni ambiente in uso viene elencato, salvato e inviato allo stesso modo.

Un ambiente può anche indicare `structures`, accanto o al posto di `biomes`, con le stesse voci di `structures` di una [regola di carta](08-game-modes.md#carte): `Village`, `Temple` e le altre strutture di gioco, il nome di una struttura propria del pack, oppure `plot:<id>` per un appezzamento di villaggio del pack. Copre allora solo i luoghi dentro una di quelle strutture, e con sia `biomes` sia `structures` solo i luoghi che soddisfano entrambi. La risposta per un blocco viene calcolata una volta e mantenuta finché cambiano i villaggi del mondo o il server si riavvia. Solo le chiavi lato server (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` e `raids`) seguono `structures`; `sky` e `ambience` di un ambiente del genere non vengono mostrati per luogo, perché il client non conosce le strutture.

Un ambiente può portare anche un blocco `spawning`, che cambia lo spawn naturale nella dimensione finché l'ambiente è attivo. Le sue chiavi di frequenza e di limite hanno i nomi e i significati di [Spawn](09-control-2.md#spawn) e sostituiscono i valori del mondo e dei biomi. `weights` scala la frequenza con cui viene scelto un mob indicato: `10` lo rende dieci volte più probabile e `0` gli impedisce di comparire da solo. Con `biomes` il blocco vale solo lì, e dove più ambienti si sovrappongono decide quello attivato per ultimo, come per il cielo. Un limite conta il tipo di mob in tutta la dimensione, come fa vanilla, ma frena i nuovi spawn solo dove il blocco si applica. Una chiave che il blocco omette mantiene il valore consueto. Disattivando l'ambiente tutto questo finisce subito: i mob già comparsi restano. I tassi si applicano ovunque valgano i tassi di spawn del mondo, mob degli spawner compresi; i limiti e i pesi riguardano solo lo spawn naturale, e uova e comandi non vengono mai toccati.

Un ambiente può portare anche un blocco `growth`, che accelera o rallenta la crescita nella dimensione finché l'ambiente è attivo. `crops` riguarda le colture, i gambi, il cacao, le verruche del Nether, la canna da zucchero, i cactus, i fiori di chorus e ogni pianta delle mod che cresce tramite l'evento delle colture di Forge; `saplings` riguarda i germogli che crescono fino a diventare alberi; `animals` regola la velocità con cui i cuccioli diventano adulti; `breeding` regola quanto presto gli animali che si sono accoppiati possono farlo di nuovo, e con `0` gli animali nutriti non hanno più piccoli. Ognuna è un moltiplicatore da `0` a `100`: `1` è la velocità consueta, `0.5` la metà, `2` il doppio e `0` la ferma. Sopra 1 una pianta ottiene probabilità di crescita extra ogni volta che il gioco la sceglie per crescere, quindi luce, terreno e acqua contano ancora. Farina d'ossa, nutrimento e comandi non vengono mai toccati. Con `biomes` il blocco vale solo lì, e dove più ambienti si sovrappongono decide quello attivato per ultimo, come per il cielo. Una chiave che il blocco omette mantiene la velocità consueta. Disattivando l'ambiente la velocità consueta torna subito; ciò che è già cresciuto resta.

Dentro `growth`, `byBlock` imposta la velocità di un singolo blocco di coltura o di germoglio, o di un gruppo, al posto del valore di `crops` o `saplings`: un ID di blocco come `minecraft:wheat`, oppure `#nome` per un nome dell'ore dictionary come `#treeSapling`, con un numero da `0` a `100`. Un ID di blocco ha la precedenza su un `#nome`, e se due `#nome` corrispondono vince quello scritto per primo. Un `#nome` viene cercato la prima volta che serve e riguarda i blocchi degli oggetti di quella voce dell'ore dictionary; il nome di un seme, come `#cropWheat`, raggiunge la coltura che pianta. `tooltip` mostra la velocità su un seme, un germoglio o l'oggetto di una coltura: `here` indica quella dell'ambiente in cui si trova chi lo tiene, `year` aggiunge una riga per ogni stagione della dimensione, e `off`, il valore predefinito, non mostra nulla. `waiver` alza la velocità delle piante che hanno sopra un blocco elencato, come il vetro sopra una coltura invernale: finché uno dei `blocks` si trova a `within` blocchi o meno dritto sopra la pianta, questa cresce a `scale` invece che alla velocità dell'ambiente, per i `kinds` indicati. Con `clear` a `true`, nessun blocco tra la pianta e il blocco elencato può essere completamente opaco, quindi un tetto di lastre di pietra nel mezzo pone fine all'eccezione. Animali e riproduzione non usano mai `byBlock` né `waiver`.

`water` fa sì che le piante che copre abbiano bisogno di un fluido elencato nelle vicinanze. Senza `blocks`, copre ogni blocco di coltura e di stelo, comprese le colture dei pack, e ogni blocco di germoglio, compresi i germogli dei pack; cactus, canna da zucchero, verruca del Nether, chorus, cacao e le piante degli altri mod sono coperti solo quando `blocks` li nomina, e `except` ne toglie di nuovo. Una pianta risulta irrigata quando un blocco di uno dei `fluids` si trova entro `within` blocchi in orizzontale e `height` strati sopra o sotto di essa, cercato per nome di fluido Forge, quindi `mymod:molten` cerca il fluido `molten`; l'acqua che scorre conta come la sua sorgente, e `flowing: false` conta solo i blocchi sorgente. `shape` è `box` o `diamond`. Finché non si trova acqua, la velocità della pianta, quella dell'ambiente, di `byBlock` o di `waiver`, viene moltiplicata per `scale`: `0`, il valore predefinito, la ferma, e `0.25` la fa crescere a un quarto. `farmland` conta un blocco di terra coltivata idratata sotto la pianta come acqua, e `rain` conta la pioggia che cade sulla pianta; con `waiver` a `true`, una pianta coperta dal `waiver` dell'ambiente non ha bisogno di acqua. Con `bonemeal` a `true`, la farina di ossa su una pianta coperta senza acqua viene rifiutata e non viene consumata. Con `breaks` a `true`, una pianta coperta senza acqua si stacca e lascia cadere il suo bottino alla prossima volta che il gioco la sceglie per crescere, invece di limitarsi a non crescere. Le piante in chunk non caricati non vengono mai trattenute né spezzate. RDPL non rende mai le colture vanilla intrise d'acqua, quindi una pianta che sta nell'acqua non conta. I germogli di Dynamic Trees crescono con il proprio codice, quindi `water` non cambia mai la loro crescita e non li spezza mai; uno elencato in `blocks` è influenzato solo da `bonemeal`. Con `tooltip` a `true`, un seme o un germoglio tenuto in mano mostra se l'acqua viene trovata dove si trova chi lo tiene.

Dentro `growth`, `sneak` fa crescere le piante intorno al giocatore quando questi si accovaccia. Ogni volta che un giocatore inizia ad accovacciarsi a terra, ogni pianta entro `radius` blocchi di lato e `height` blocchi in alto o in basso ha `chance` di crescere, fino a `most` piante, prima le più vicine. Con `mode` `bonemeal` una pianta cresce come se le fosse stata data farina d'ossa, qualunque sia la luce; con `tick` riceve `ticks` tick casuali (uno di default), che seguono ancora la luce e le altre regole di crescita e di solito la fanno avanzare meno. Con `mode` `auto` una pianta che accetta la farina d'ossa cresce in quel modo e ogni altra pianta che riceve tick casuali (canna da zucchero, cactus, un gambo maturo) riceve `ticks` tick casuali, fino a 16, che è anche quanti tick casuali dà la modalità `tick`. Senza `blocks`, le piante sono colture, gambi, cacao, verruche del Nether e germogli (inclusi quelli di Dynamic Trees); `blocks` lo sostituisce con un elenco di ID di blocco o `#name` (un nome del dizionario dei minerali come `#treeSapling`), e `except` elenca i blocchi che non crescono mai, anche quando `blocks` o il valore predefinito li includerebbero. Una pianta la cui velocità di crescita in questo ambiente è `0`, tramite `crops`, `saplings`, `byBlock` o una `waiver`, non cresce per effetto dell'accovacciarsi; le altre velocità non lo cambiano. `hunger` fa sì che ogni accovacciamento che ha fatto crescere qualcosa costi quei punti fame, tolti direttamente dal livello di cibo, e un accovacciamento viene ignorato mentre il livello di cibo del giocatore è inferiore; i giocatori in creativa non pagano nulla. `cooldown` è il minimo numero di tick tra due accovacciamenti dello stesso giocatore che contano, quindi tenere premuto il tasto o premerlo velocemente non fa crescere nulla in più. `particles` mostra le scintille della farina d'ossa su ogni pianta cresciuta, `sound` aggiunge un suono d'erba (1.12.2 non ha un suono della farina d'ossa), e `gameModes` limita quali modalità di gioco contano; gli spettatori non contano mai. `items` fa sì che un accovacciamento conti solo mentre il giocatore tiene un oggetto corrispondente in una delle due mani, `equipment` solo mentre ogni slot elencato contiene una corrispondenza, e `enchantment` richiede inoltre che ciascuno di quegli oggetti abbia quell'incantesimo; `damage` toglie quella quantità di durabilità a ciascuno di quegli oggetti per ogni pianta cresciuta, e gli oggetti di un giocatore in creativa non ne perdono. `grass` permette a un giocatore che tiene un blocco d'erba nella mano secondaria di trasformare in erba la terra nel raggio, con `chance`. `toggle` permette a ciascun giocatore di attivare e disattivare l'effetto per sé con `/rdplserver sneak off` e `/rdplserver sneak on` (senza parola l'effetto cambia); la scelta viene ricordata, e il comando segnala che è disattivato solo dove `toggle` non è `true`. `radius` può arrivare a 16, e un'area più grande costa di più, quindi `most` limita comunque le piante cresciute per accovacciamento. Funziona solo su un server o su un server integrato, e un finto giocatore (una macchina che agisce come giocatore) non conta mai.

Un ambiente può anche avere un blocco `mobs`, che modifica i mob della dimensione finché l'ambiente è attivo, per esempio per un evento come una luna di sangue. `entities` indica i mob modificati per ID, oppure per tipo con `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`, e se manca riguarda tutti i mostri. `except` indica i mob che il blocco lascia in pace, nella stessa forma, e solo un mob che `entities` copre ne viene toccato. `fireImmune` impostato a `true` impedisce ai mob di bruciare, per il sole, il fuoco o la lava, finché l'ambiente è attivo. `mobs` può anche essere un elenco di questi oggetti, ciascuno con il proprio `entities`; un mob prende il primo oggetto dell'elenco che lo copre. `health`, `damage` e `speed` moltiplicano la salute massima del mob, il suo danno d'attacco in mischia e la sua velocità di camminata; la salute attuale del mob segue il massimo. `equipment` dà a ogni mob un oggetto in uno slot che ha vuoto, con la probabilità che lo lasci cadere alla morte. L'ambiente che un mob riceve si decide dove si trova quando compare o viene caricato, e di nuovo per ogni mob caricato ogni volta che un ambiente viene cambiato; `biomes` e le sovrapposizioni valgono come per il cielo. Un mob mantiene la modifica finché quell'ambiente resta attivo, anche dopo un riavvio. Quando l'ambiente viene disattivato, salute, danno e velocità tornano come prima, e l'equipaggiamento dato dall'ambiente sparisce se il mob lo tiene ancora. `effects` dà a ogni mob effetti di pozione finché l'ambiente è attivo, ciascuno con un `potion` id e un `amplifier` (0 è il livello I), senza particelle; un mob che ha già quella pozione mantiene la sua, e i non morti non prendono rigenerazione o veleno. Gli effetti spariscono quando l'ambiente viene disattivato. `effectPool` funziona come `effects`, ma ogni mob riceve al massimo un effetto, scelto a caso dal pool, e il suo `chance` decide se il mob ne riceve uno affatto. Con `vanish` impostato a `true`, i mob spariscono senza oggetti quando l'ambiente viene disattivato, o quando ne viene caricato uno dopo che è finito, come farebbe una scomparsa: un mob che non scompare mai, come uno chiamato con un cartellino del nome o uno che ha raccolto un oggetto, resta e torna invece alla normalità. `targets` elenca gli id di entità che i mob cacciano mentre l'ambiente è attivo, `minecraft:player` incluso, quindi un lupo con `"targets": ["minecraft:player"]` attacca i giocatori con gli occhi rossi. Solo un mob terrestre con un attacco proprio, come un lupo, un ragno o uno zombie, ne è influenzato, e un mob addomesticato non lo fa mai. Quando l'ambiente viene disattivato il mob rinuncia alla caccia, e un lupo si calma. Frecce, palle di fuoco ed esplosioni mantengono il loro danno, e i giocatori non vengono mai modificati.

Un ambiente può portare anche un blocco `loot`, che sostituisce una loot table con un'altra finché l'ambiente è attivo: ciò che lasciano i mob, la pesca, le ricompense dei progressi e i forzieri e i carrelli con forziere che un mondo genera. Un forziere si riempie la prima volta che viene aperto, quindi è l'ambiente attivo in quel momento a decidere cosa contiene. Una tabella abbinata a `minecraft:empty` non lascia cadere nulla. Un blocco `trades` elenca scambi nella forma di [Scambi](04-crafting-loot-and-trade.md#scambi); un villico di cui nomina la professione offre questi scambi, fino al proprio livello, al posto dei suoi finché l'ambiente è attivo, e riottiene i propri quando viene disattivato. Ogni villico conserva entrambi: gli scambi fatti, le offerte esaurite e i rifornimenti riprendono da dove erano quando l'ambiente torna, anche dopo un riavvio. Per ogni professione elencata servono scambi di livello 1, altrimenti un nuovo villico di quella professione non ha nulla da offrire. I mercanti vaganti non vengono mai modificati. Con `biomes` e le sovrapposizioni, come per il cielo.

Un ambiente può anche avere un blocco `rules`, che cambia il funzionamento del mondo finché è attivo. `dayLength` allunga il giorno come fa [`time.dayLength`](#il-blocco-time), `weather` mantiene il meteo su `clear`, `rain` o `thunder`, e `weatherSpeed` fa arrivare e passare il meteo della dimensione più in fretta o più lentamente, con `0` che lo lascia com'è; `thunderSpeed` fa lo stesso solo per la calma tra i temporali, quindi `2` porta i temporali circa due volte più spesso e `0` non ne lascia iniziare nessuno, mentre un temporale già in corso porta a termine il suo corso. Mettilo nell'ambiente di ogni stagione per dare a ogni stagione il suo tuono: un ambiente di stagione che copre l'intera dimensione lo imposta per quella stagione, mentre uno limitato da `biomes` non può contenerlo; senza un `weather.cycle` accelera il meteo dell'Overworld, che le altre dimensioni condividono. `difficulty` sostituisce qui la difficoltà del mondo, prima di `worldDifficulty`, e `localDifficulty` imposta la difficoltà locale, da `0` a `6.75`, che decide quanto spesso i mob compaiono con un'armatura o raccolgono oggetti. Con `sleep` a `false` nessuno può dormire e chi dorme si sveglia; `wakeAt` imposta l'ora del giorno in cui finisce una notte di sonno e sposta l'orologio solo nell'Overworld, come il salto di vanilla. `daylight` scala quanto il server considera luminoso il sole, da `0` a `1`: a `0` il server tratta il giorno come notte, quindi i non morti smettono di bruciare, i mostri compaiono in superficie, i letti si possono usare e i sensori di luce solare scendono al loro output notturno. Imposta `sleep` a `false` nello stesso `rules` per tenere chiusi i letti. Il cielo che vedono i giocatori non cambia; oscuralo con le chiavi `sky` dell'ambiente. `sleep`, `localDifficulty` e `snow` seguono `biomes` e le sovrapposizioni, come per il cielo; le altre chiavi riguardano l'intera dimensione, quindi un ambiente con `biomes` che ne indica una viene registrato nel log e la chiave ignorata. Un `weather` di `rain` o `thunder` in una dimensione con `precipitation` a `false` viene registrato nel log e ignorato anche lui. Disattivare l'ambiente ripristina tutto subito; il meteo torna in dissolvenza nel giro di qualche secondo.

In `rules`, `snow` decide dove la neve si deposita e dove l'acqua si congela finché l'ambiente è attivo. `place` e `freeze` prendono ciascuno uno di quattro valori. `default` mantiene il `weather.snow` o il `weather.freeze` della dimensione e il test dei biomi freddi di vanilla. `biome` mantiene il test dei biomi freddi ma ignora un `false` nel blocco `weather` della dimensione. `any` lascia che ogni bioma riceva neve o ghiaccio, per quanto caldo sia, e ignora anche quel `false`. `never` lo impedisce. `chill` abbassa la temperatura di ogni bioma di quanto indicato per neve e ghiaccio, dopo che l'altezza l'ha abbassata come in vanilla, così un bioma modificato nevica in inverno senza essere elencato. Vanilla nevica sotto 0.15: le pianure sono a 0.8, una foresta a 0.7, una taiga a 0.25, quindi un `chill` di 0.7 fa nevicare sulle pianure, mentre 0.5 fa nevicare solo in alto. I fiocchi cadono quindi al posto della pioggia. Un `chill` grande fa nevicare anche nei deserti e negli altri biomi aridi. La neve si posa solo mentre piove, e l'acqua si congela anche con il tempo sereno, come in vanilla; restano necessari cielo aperto, luce del blocco sotto 10 e un terreno su cui la neve possa posarsi. Con `whenDry`, la neve si deposita anche senza pioggia, attorno a ogni giocatore, nell'area in cui il gioco aggiorna i blocchi, più o meno alla velocità con cui la pioggia ne aggiungerebbe. `melt: always` scioglie i blocchi di `meltBlocks` in cima a ogni colonna in quella stessa area, indipendentemente dalla luce o dal bioma. Uno strato di neve perde uno strato alla volta, e il ghiaccio diventa acqua, o sparisce dove `waterVaporizes` della dimensione è `true`. Ogni altro blocco nell'elenco, come `minecraft:snow`, viene rimosso. Con `meltArea: loaded` lo scioglimento copre ogni chunk caricato della dimensione, con o senza un giocatore vicino, al posto dell'area attorno ai giocatori; non scioglie mai una colonna accanto a un chunk non caricato. `meltChance` indica quanto è veloce lo scioglimento di una colonna: con `1` si scioglie più o meno tanto spesso quanto la pioggia vi aggiungerebbe uno strato, fino a `16` per sedici volte tanto, e il valore predefinito è sedici volte più lento. Con `melt: always`, `whenDry` non fa nulla. Non si salva nulla: quando l'ambiente si spegne, lo scioglimento si ferma dove si trova, e ciò che si è già sciolto o depositato resta così.

Un ambiente può anche avere un elenco `skyEvents`, che sostituisce gli [eventi del cielo](#eventi-del-cielo) della dimensione mentre l'ambiente è attivo; un elenco vuoto li disattiva.

Un ambiente può portare anche un blocco `raids`, che modifica le [incursioni](08-game-modes.md#incursioni) della dimensione finché è attivo. Con `every`, ogni giocatore tiene il conteggio dei tick che passa dove l'ambiente è attivo. Quando raggiunge `every`, una delle incursioni indicate in `start` comincia su di lui, come se portasse il suo `omen`: nel villaggio in cui si trova, oppure attorno a lui se l'incursione ha `anywhere`. Se l'incursione non può cominciare lì, il conteggio resta pieno e l'orologio riprova ogni secondo. Ogni incursione che comincia riporta il conteggio a 0 per tutti i giocatori entro il suo `reach`, così `every` è il tempo minimo tra un'incursione e l'altra. `waves` e `points` moltiplicano il numero di ondate e i punti di ogni incursione che comincia sotto l'ambiente, comprese quelle dell'`omen` e di `/rdplserver raid`. Entrambi sono arrotondati, e un'incursione ha sempre almeno un'ondata; oltre la fine dell'elenco proprio dell'incursione, la sua ultima ondata torna di nuovo. Un'incursione conserva le ondate e i punti con cui è cominciata, anche se l'ambiente si disattiva, e vengono salvati con lei. Con `biomes`, l'orologio viene giudicato dove si trova il giocatore, mentre ondate e punti al centro dell'incursione. Dove più ambienti si sovrappongono, decide quello attivato per ultimo. Il conteggio si ferma ovunque nessun ambiente dia `every`, e viene salvato con il giocatore, un conteggio per dimensione.

| Chiave                                                 | Obbligatorio | Valore                                        | Predefinito                                 | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | --------------------------------------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | no           | oggetto JSON                                  | nessuno                                     | Un ambiente. Il nome è una sola parola, qualsiasi tranne `default`                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.biomes`                           | no           | elenco di nomi di biomi                       | ogni bioma                                  | Nomi di bioma come `minecraft:desert`, oppure `#TYPE` per un tipo di bioma Forge come `#SNOWY`. L'ambiente vale allora solo in questi biomi                                                                                                                                                                                                                                                                                              |
| `environments.<name>.layered`                          | no           | true o false                                  | `false`                                     | `true`: una volta attivo, l'ambiente non prende il posto della stagione o di un altro ambiente dell'intera dimensione, ma vi si sovrappone. Una chiave che omette, di `sky` o `ambience`, di `growth` o `spawning`, o un intero blocco `mobs`, `loot`, `trades` o `raids`, mantiene il valore dell'ambiente inferiore. Copre l'intera dimensione o i suoi `biomes`. Le `rules` di un ambiente così seguono le regole di uno con `biomes` |
| `environments.<name>.fade`                             | no           | numero intero di tick, da 0 a 1200            | `0`                                         | Tick che il cielo impiega a entrare quando l'ambiente si attiva e a uscire quando si disattiva (uno sovrapposto o con biomi sfuma quando il giocatore lo vede iniziare o finire). Sfumano densità e colore della nebbia e colore del sole; ogni altra chiave del cielo cambia subito. `0` cambia tutto subito                                                                                                                            |
| `environments.<name>.sky`                              | no           | oggetto JSON                                  | nessuno                                     | Chiavi del [blocco `sky`](#il-blocco-sky), tranne quelle che il mondo fissa una volta al caricamento: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` e `ambientLight`                                                                                                                                                        |
| `environments.<name>.ambience`                         | no           | oggetto JSON                                  | nessuno                                     | Chiavi del [blocco `ambience`](#il-blocco-ambience)                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.time.windows`                     | no           | elenco di oggetti                             | nessuno                                     | [Finestre di tempo](#il-blocco-time) aggiunte prima di quelle della dimensione. Nessun'altra chiave `time` può essere data qui                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning`                         | no           | oggetto JSON                                  | nessuno                                     | Le chiavi di frequenza e di limite di [Spawn](09-control-2.md#spawn), più `weights` e `minDistance`                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning.weights`                 | no           | oggetto da ID entità a moltiplicatore         | nessuno                                     | Scala il peso di quel mob in ogni elenco di spawn in cui compare; `0` gli impedisce di comparire in modo naturale                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.spawning.minDistance`             | no           | numero, da 0 a 128                            | 24 di vanilla                               | La distanza minima alla quale un mob generato dal mondo può comparire vicino a un giocatore, in blocchi                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | no           | oggetto JSON                                  | nessuno                                     | Velocità per `crops`, `saplings`, `mushrooms`, `grass`, `animals` e `breeding`                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.crops`                     | no           | numero da 0 a 100                             | `1`                                         | Velocità di crescita delle colture; `0` la ferma                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.saplings`                  | no           | numero da 0 a 100                             | `1`                                         | Velocità di crescita dei germogli; `0` la ferma                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.mushrooms`                 | no           | numero, da 0 a 100                            | `1`                                         | Quanto velocemente si diffondono i funghi piccoli; `0` lo ferma                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.grass`                     | no           | numero, da 0 a 100                            | `1`                                         | Quanto velocemente i blocchi d'erba si diffondono sulla terra; `0` lo ferma. L'erba al buio si trasforma comunque in terra. L'erba alta non ha una crescita propria: si diffonde solo con la polvere d'osso, quindi `grass` la copre                                                                                                                                                                                                     |
| `environments.<name>.growth.animals`                   | no           | numero da 0 a 100                             | `1`                                         | Velocità con cui i cuccioli crescono; `0` li lascia cuccioli                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.breeding`                  | no           | numero da 0 a 100                             | `1`                                         | Velocità con cui finisce l'attesa dopo l'accoppiamento; `0` blocca la riproduzione                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.byBlock`                   | no           | oggetto da ID di blocco o `#nome` a numero    | nessuno                                     | Velocità di un blocco di coltura o di germoglio, o di un gruppo, al posto di `crops` o `saplings`. Un ID di blocco ha la precedenza su un `#nome`; tra due `#nome` vince il primo scritto; un `#nome` è un nome dell'ore dictionary                                                                                                                                                                                                      |
| `environments.<name>.growth.tooltip`                   | no           | `"off"`, `"here"`, `"year"`                   | `"off"`                                     | Mostra la velocità su semi, germogli e oggetti di coltura: `here` per l'ambiente in cui si trova chi lo tiene, `year` aggiunge una riga per stagione                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.waiver`                    | no           | oggetto                                       | nessuno                                     | Sostituisce la velocità di crescita di una pianta finché sopra di essa c'è un blocco elencato                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.blocks`             | con `waiver` | elenco di ID di blocco o `#nome`              | nessuno                                     | I blocchi che contano                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver.within`             | no           | numero intero da 1 a 64                       | `8`                                         | Quanti blocchi sopra la pianta vengono controllati                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.scale`              | no           | numero da 0 a 100                             | `1`                                         | La velocità usata al suo posto finché l'eccezione vale                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.kinds`              | no           | elenco di `crops`, `saplings`                 | entrambi                                    | Quali tipi copre l'eccezione                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.clear`              | no           | `true` o `false`                              | `false`                                     | `true` richiede che nessun blocco tra la pianta e il blocco elencato sia completamente opaco; `false` conta il blocco qualunque cosa ci sia in mezzo                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak`                     | no           | oggetto                                       | nessuno                                     | Accovacciarsi fa crescere le piante vicine; tutte le chiavi sotto sono facoltative                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.chance`              | no           | numero maggiore di 0, fino a 1                | `0.25`                                      | Probabilità che una pianta cresca a ogni accovacciamento                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.radius`              | no           | numero intero da 1 a 16                       | `3`                                         | Blocchi per lato rispetto al giocatore                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.height`              | no           | numero intero da 0 a 2                        | `1`                                         | Blocchi sopra e sotto i piedi del giocatore                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.blocks`              | no           | elenco di ID di blocco o `#name`              | colture e germogli                          | Le piante che crescono (`#name` è un nome del dizionario dei minerali)                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.except`              | no           | elenco di ID di blocco o `#name`              | nessuno                                     | Blocchi che non crescono mai                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.mode`                | no           | `"bonemeal"`, `"tick"`, `"auto"`              | `"bonemeal"`                                | Crescita con farina d'ossa, tick casuali, oppure farina d'ossa dove funziona e tick casuali altrove                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.ticks`               | no           | numero intero da 1 a 16                       | `1`                                         | Tick casuali per pianta nelle modalità `tick` e `auto`                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.hunger`              | no           | numero da 0 a 20                              | `0`                                         | Punti fame che costa un accovacciamento che ha fatto crescere qualcosa; sotto questo valore l'accovacciamento viene ignorato                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.cooldown`            | no           | numero intero da 4 a 600                      | `10`                                        | Tick tra due accovacciamenti che contano                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.most`                | no           | numero intero da 1 a 256                      | `64`                                        | Il massimo di piante cresciute per accovacciamento                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.particles`           | no           | `true` o `false`                              | `true`                                      | `true`: scintille di farina d'ossa sulle piante cresciute. `false`: nessuna scintilla                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.sound`               | no           | `true` o `false`                              | `false`                                     | `true`: suono d'erba sulle piante cresciute (1.12.2 non ha un suono della farina d'ossa). `false`: nessun suono                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.gameModes`           | no           | elenco di `survival`, `creative`, `adventure` | tutte e tre                                 | Modalità di gioco per cui l'accovacciamento conta                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.items`               | no           | elenco di ID di oggetto o `#name`             | nessuno                                     | L'accovacciamento conta solo se un oggetto corrispondente è tenuto in una mano (`#name` è un nome del dizionario dei minerali)                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.equipment`           | no           | oggetto da slot a ID di oggetto o `#name`     | nessuno                                     | Ogni slot elencato (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) deve contenere una corrispondenza                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.enchantment`         | no           | ID di incantesimo                             | nessuno                                     | Ogni oggetto corrispondente deve avere questo incantesimo                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.damage`              | no           | numero intero da 0 a 64                       | `0`                                         | Durabilità tolta a ogni oggetto corrispondente per pianta cresciuta                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.grass`               | no           | `true` o `false`                              | `false`                                     | `true`: con un blocco d'erba nella mano secondaria, la terra nel raggio diventa erba. `false`: non succede                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.toggle`              | no           | `true` o `false`                              | `false`                                     | `true`: i giocatori possono attivare e disattivare l'effetto per sé con `/rdplserver sneak`. `false`: non possono farlo                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water`                     | no           | oggetto                                       | nessuno                                     | Fa sì che colture e germogli abbiano bisogno di un fluido elencato nelle vicinanze; senza di esso non cambia nulla                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.within`              | no           | numero intero da 1 a 16                       | `4`                                         | Quanti blocchi in orizzontale viene cercato il fluido                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.fluids`              | no           | elenco di ID di fluido                        | `["minecraft:water"]`                       | I fluidi che contano, per nome di fluido Forge; l'acqua che scorre conta come la sua sorgente. Senza un fluido utilizzabile si ripiega sull'acqua                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.kinds`               | no           | elenco di `crops`, `saplings`                 | entrambi                                    | Quali tipi hanno bisogno d'acqua                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.blocks`              | no           | elenco di ID di blocco o `#nome`              | colture, steli e germogli                   | Se indicato, solo questi blocchi hanno bisogno d'acqua, al posto delle colture, degli steli e dei germogli usuali                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.except`              | no           | elenco di ID di blocco o `#nome`              | nessuno                                     | Blocchi che non hanno mai bisogno d'acqua                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.scale`               | no           | numero da 0 a 1                               | `0`                                         | Moltiplicatore della velocità finché non si trova acqua; `0` ferma la crescita                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.flowing`             | no           | `true` o `false`                              | `true`                                      | `true`: contano anche i blocchi del fluido che scorrono. `false`: conta solo i blocchi sorgente del fluido                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.height`              | no           | numero intero da 0 a 4                        | `1`                                         | Quanti strati sopra e sotto la pianta vengono cercati                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.shape`               | no           | `"box"`, `"diamond"`                          | `"box"`                                     | `box` cerca in un quadrato attorno alla pianta, `diamond` in un rombo                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.farmland`            | no           | `true` o `false`                              | `false`                                     | `true` conta la terra coltivata idratata sotto la pianta come acqua, quando l'acqua è uno dei `fluids`. `false`: la terra coltivata idratata non conta                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.rain`                | no           | `true` o `false`                              | `false`                                     | `true` conta la pioggia che cade sulla pianta come acqua. `false`: la pioggia non conta                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.bonemeal`            | no           | `true` o `false`                              | `false`                                     | `true`: rifiuta la farina di ossa su una pianta coperta senza acqua, e la farina non viene consumata. `false`: la farina di ossa si usa sulla pianta come di consueto                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.water.waiver`              | no           | `true` o `false`                              | `false`                                     | `true`: toglie il bisogno d'acqua finché il `waiver` dell'ambiente vale per la pianta. `false`: il bisogno d'acqua resta                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.breaks`              | no           | `true` o `false`                              | `false`                                     | `true` fa staccare una pianta coperta senza acqua, con il suo bottino, quando il gioco la sceglie per crescere. `false`: una pianta coperta senza acqua viene lasciata stare                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs`                             | no           | oggetto JSON o elenco di oggetti              | nessuno                                     | Modifica i mob finché l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.entities`                    | no           | elenco di ID di entità o di tipi              | `["#monster"]`                              | ID come `minecraft:zombie`, oppure `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.except`                      | no           | elenco di ID di entità o di tipi              | nessuno                                     | Mob che il blocco non modifica, anche se `entities` li comprende                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.fireImmune`                  | no           | vero o falso                                  | `false`                                     | `true`: i mob non prendono fuoco mentre l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.health`                      | no           | numero maggiore di 0                          | `1`                                         | Moltiplica la salute massima                                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.damage`                      | no           | numero da 0 in su                             | `1`                                         | Moltiplica il danno d'attacco in mischia                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.speed`                       | no           | numero da 0 in su                             | `1`                                         | Moltiplica la velocità di camminata; `0` tiene il mob fermo                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.equipment`                   | no           | oggetto da slot a oggetto                     | nessuno                                     | Slot `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; solo uno slot vuoto viene riempito                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.equipment.<slot>.item`       | sì           | ID oggetto                                    | nessuno                                     | L'oggetto dato                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | no           | numero da 0 a 1                               | `0.085`                                     | Probabilità che l'oggetto cada quando il mob muore                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.effects`                     | no           | elenco di oggetti                             | nessuno                                     | Effetti di pozione che i mob portano mentre l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effects[].potion`            | sì           | ID di pozione                                 | nessuno                                     | L'effetto, come `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effects[].amplifier`         | no           | numero intero da 0 a 255                      | `0`                                         | Il livello dell'effetto meno uno                                                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.effectPool`                  | no           | oggetto                                       | nessuno                                     | Dà a ogni mob al massimo un effetto scelto a caso da `effects`, una volta, quando l'ambiente lo raggiunge per la prima volta; come `effects`, dura quanto l'ambiente, e un mob che ha già quella pozione tiene la sua                                                                                                                                                                                                                    |
| `environments.<name>.mobs.effectPool.chance`           | no           | numero da 0 a 1                               | `1`                                         | La probabilità che un mob riceva un effetto dal gruppo. Con `0.45` il 55 per cento dei mob resta senza                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effectPool.effects`          | sì           | elenco di oggetti                             | nessuno                                     | Il gruppo. Ogni voce accetta `potion` (obbligatorio), `amplifier` (da 0 a 255, predefinito `0`) e `weight` (numero intero da 1 in su, predefinito `1`); una voce viene scelta in proporzione al suo peso                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.vanish`                      | no           | vero o falso                                  | `false`                                     | `true`: i mob scompaiono quando l'ambiente finisce, a meno che non siano esenti dalla scomparsa naturale                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs.targets`                     | no           | elenco di ID di entità                        | nessuno                                     | Mob, o `minecraft:player`, che cacciano mentre l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.loot`                             | no           | oggetto di id tabella a id tabella            | nessuno                                     | Sostituisce ogni tabella indicata con quella data finché l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.trades`                           | no           | elenco di scambi                              | nessuno                                     | Voci come in [Scambi](04-crafting-loot-and-trade.md#scambi); i villici di una professione elencata offrono solo questi, fino al loro livello                                                                                                                                                                                                                                                                                             |
| `environments.<name>.trades[].profession`              | sì           | id della professione                          | nessuno                                     | Con `career`, `level`, `buy`, `buySecondary`, `sell` e `maxUses` come in [Scambi](04-crafting-loot-and-trade.md#scambi)                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules`                            | no           | oggetto JSON                                  | nessuno                                     | Regole del mondo finché l'ambiente è attivo                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.dayLength`                  | no           | intero maggiore di 0                          | propria                                     | Durata di un giorno, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.weather`                    | no           | `clear`, `rain`, `thunder`                    | nessuno                                     | Blocca il meteo, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.weatherSpeed`               | no           | numero da 0 a 100                             | `1`                                         | Velocità con cui cambia il meteo, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.thunderSpeed`               | no           | numero, da 0 a 100                            | `1`                                         | Quanto in fretta finisce la calma tra un temporale e l'altro; `0` non ne avvia nessuna; vale per l'intera dimensione, quindi per stagione in un ambiente stagionale senza `biomes`                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.difficulty`                 | no           | `peaceful`…`hard`                             | nessuno                                     | Difficoltà, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.localDifficulty`            | no           | numero da 0 a 6.75                            | di vanilla                                  | Difficoltà locale                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.sleep`                      | no           | booleano                                      | `true`                                      | `true`: i giocatori possono dormire. `false`: nessuno può dormire                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.wakeAt`                     | no           | intero da 0 a 23999                           | `0`                                         | Ora del giorno in cui finisce il sonno, solo per l'intera dimensione                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.gameRules`                  | no           | oggetto da regola di gioco a valore           | nessuno                                     | Regole di gioco mentre l'ambiente è attivo, solo per l'intera dimensione; una modifica salvata con `/gamerule` da un op prevale                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.daylight`                   | no           | numero, da 0 a 1                              | `1`                                         | Scala la luminosità del sole come la valuta il server; `0` fa contare il giorno come notte per mob, letti e sensori, solo per l'intera dimensione                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.rain`                       | no           | `default`, `never`, `always`                  | `default`                                   | Dove piove mentre l'ambiente è attivo; segue `biomes`. `never`: qui non cade pioggia. `always`: quando piove nel mondo piove anche qui, in ogni bioma e mai sotto forma di neve. Il meteo in sé non cambia                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow`                       | no           | oggetto                                       | nessuno                                     | Neve e ghiaccio mentre l'ambiente è attivo; segue `biomes`                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.snow.place`                 | no           | `default`, `biome`, `any`, `never`            | `default`                                   | Dove la neve si deposita: come dice la dimensione, solo con il test dei biomi freddi, in ogni bioma o da nessuna parte                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow.freeze`                | no           | `default`, `biome`, `any`, `never`            | `default`                                   | Lo stesso per l'acqua che si congela                                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.whenDry`               | no           | booleano                                      | `false`                                     | `true`: la neve si deposita anche senza pioggia, attorno ai giocatori. `false`: la neve si deposita solo con la pioggia                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.melt`                  | no           | `never`, `always`, `warm`                     | `never`                                     | `always` scioglie i `meltBlocks` attorno ai giocatori, indipendentemente dalla luce o dal bioma. `warm` li scioglie solo dove la temperatura, contando l'altezza e `chill`, è almeno 0.15, così le cime alte conservano la neve                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.meltChance`            | no           | numero sopra 0, fino a 16                     | `0.0625`                                    | Quanto in fretta si scioglie una colonna; `1` è la velocità con cui la pioggia deposita la neve                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.snow.meltArea`              | no           | `players`, `loaded`                           | `players`                                   | `players` scioglie intorno ai giocatori; `loaded` scioglie in ogni chunk caricato                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.chill`                 | no           | numero, da 0 a 2,5                            | `0`                                         | Abbassa la temperatura di ogni bioma per neve e ghiaccio, con l'altezza calcolata come in vanilla                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.meltBlocks`            | no           | elenco di ID di blocchi                       | `["minecraft:snow_layer", "minecraft:ice"]` | Cosa si scioglie: uno strato di neve perde uno strato, il ghiaccio diventa acqua (nulla con `waterVaporizes`), ogni altro blocco viene rimosso                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids`                            | no           | oggetto JSON                                  | nessuno                                     | Modifica le incursioni: `every`, `start`, `waves` e `points`                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.every`                      | no           | intero maggiore di 0                          | nessuno                                     | Tick che un giocatore passa qui prima che un'incursione cominci su di lui. Richiede `start`                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.raids.start`                      | con `every`  | id di incursione o elenco di id               | nessuno                                     | L'incursione che l'orologio avvia, o le incursioni tra cui sceglie a caso                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.waves`                      | no           | numero maggiore di 0, fino a 100              | `1`                                         | Moltiplica quante ondate manda un'incursione                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.points`                     | no           | numero da 0 a 100                             | `1`                                         | Moltiplica i punti che paga un'incursione vinta                                                                                                                                                                                                                                                                                                                                                                                          |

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
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

I biomi possono seguire un ciclo proprio con `tracks`, e `exclude` tiene le stagioni fuori da alcuni biomi:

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

Ogni voce di `order` indica un ambiente, oppure un elenco di nomi da commutare insieme, e le voci si alternano, ciascuna per `days` giorni, prima che il ciclo ricominci. Un elenco può contenere un solo ambiente che copre l'intera dimensione; gli altri richiedono `biomes`, come `autumnlocal` qui sopra. Il blocco `environments` deve stare nello stesso file della dimensione.

`start` è un numero intero di giorni, `0` per impostazione predefinita, di cui il ciclo viene spostato in avanti: con `"start": 2` e `"days": 2` il giorno 0 del mondo cade già nella seconda voce di `order`, e l'avanzamento dell'anno si sposta con esso. Un numero negativo lo sposta indietro.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` sceglie su cosa contano i giorni le stagioni. `worldTime`, il predefinito, è l'orologio dell'Overworld, quindi un comando o un letto che sposta il tempo sposta anche la stagione. `totalTime` conta i tick eseguiti dal mondo, che `/time set` e il dormire non modificano mai. `ownDay` conta i giorni con un contatore proprio che RDPL salva con il mondo, uno per dimensione: avanza di uno ogni volta che il giorno dell'Overworld cambia, e un salto di `/time set` o `/time add` su più giorni non lo sposta, mentre una notte dormita conta come un giorno. Un mondo che non ha ancora un contatore lo fa partire dal giorno corrente.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Un giorno equivale a 24000 tick dell'orologio del mondo principale, lo stesso giorno che conta il trigger di carta `day`, in qualunque dimensione si trovino le stagioni. Il giorno 0 inizia la prima stagione. Il server controlla una volta al secondo, che la dimensione sia caricata o no: quando la stagione cambia, disattiva gli ambienti della precedente e attiva quelli della successiva, e scrive nel log `Dimension X enters the season 'name' on day N`, con il primo nome della voce. Tocca solo i nomi elencati in `order`.

Con l'orologio predefinito, un comando o un letto che sposta il tempo sposta anche la stagione, e un mondo si carica nella stagione a cui appartiene il suo giorno. Con ownDay, la stagione è quella indicata dal contatore salvato, e il mondo si carica in essa. Un ambiente attivato a mano resta attivo fino al prossimo cambio di stagione. Un ambiente di bioma si sovrappone alle impostazioni proprie della dimensione, non alla stagione, quindi ripete ogni tinta che vuole conservare. `rules.weatherSpeed` agisce solo nell'Overworld o in una dimensione con `weather.cycle`.

| Chiave                    | Obbligatorio  | Valore                                           | Predefinito    | Cosa fa                                                                                                                                    |
| ------------------------- | ------------- | ------------------------------------------------ | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasons`                 | no            | oggetto JSON                                     | nessuno        | Attiva e disattiva gli ambienti della dimensione in un ciclo annuale                                                                       |
| `seasons.days`            | con `seasons` | intero maggiore di 0                             | nessuno        | Giorni di durata di ogni stagione                                                                                                          |
| `seasons.start`           | no            | numero intero                                    | 0              | Giorni di cui il ciclo viene spostato in avanti; un valore negativo lo sposta indietro                                                     |
| `seasons.clock`           | no            | `worldTime`, `totalTime`, `ownDay`               | `worldTime`    | Su cosa contano i giorni le stagioni: il tempo dell'Overworld, i tick eseguiti dal mondo, oppure un contatore dei giorni proprio e salvato |
| `seasons.order`           | con `seasons` | elenco di nomi di ambienti o di elenchi di nomi  | nessuno        | Le stagioni a turno. Una voce che è un elenco commuta i suoi ambienti insieme                                                              |
| `seasons.tracks`          | no            | elenco di oggetti                                | nessuno        | Biomi con un ciclo proprio, al posto di `order`                                                                                            |
| `seasons.tracks[].biomes` | con un track  | elenco di nomi di biomi                          | nessuno        | Nomi di biomi come `minecraft:desert`, oppure `#TYPE` per un tipo di bioma Forge. Il track copre solo questi biomi                         |
| `seasons.tracks[].days`   | no            | numero intero sopra 0                            | `seasons.days` | Giorni che dura ciascuna stagione del track                                                                                                |
| `seasons.tracks[].order`  | con un track  | elenco di nomi di ambienti, o di elenchi di nomi | nessuno        | Le stagioni del track a turno. Ogni nome è un ambiente senza `biomes` che nessun altro `order` o track nomina                              |
| `seasons.exclude`         | no            | elenco di nomi di biomi                          | nessuno        | Biomi in cui le stagioni non cambiano la velocità di crescita né la tinta di erba, fogliame e betulle                                      |
| `seasons.excludeRules`    | no            | booleano                                         | `false`        | `true`: i blocchi `rules`, `spawning` e `raids` di una stagione sono esclusi anche nei biomi esclusi. `false`: si applicano                |

Un track dà ai biomi che nomina un ciclo proprio, al posto dell'`order` principale: le voci del track si alternano, ciascuna per i `days` del track, qualunque cosa faccia il ciclo principale, e un ambiente di track copre solo i biomi del track. I suoi nomi devono essere ambienti della stessa dimensione senza `biomes` propri, e nessun nome può comparire nell'`order` principale o in un altro track. Un ambiente di track lascia intatti gli altri blocchi d'ambiente della dimensione solo dove non ne ha di propri: nei suoi biomi sostituisce per intero `growth`, `rules`, `sky` e il resto della stagione, quindi un ambiente di track senza `rules` non porta neve stagionale lì, e uno con `growth` limita le colture alle piante che elenca, come fa `byBlock` qui sopra. Dove due ambienti coprono lo stesso bioma vince quello attivato per ultimo, come per il cielo. I track seguono lo stesso orologio di `order`; l'orologio delle stagioni, il sensore, il tooltip `year` e l'impostazione `season` della carta leggono solo `order`.

`exclude` elenca biomi, per nome o `#TYPE` come fa `biomes`, in cui gli ambienti stagionali non si applicano alla crescita delle piante né alla tinta di erba, fogliame e betulle: nessuna velocità di crescita dalla stagione, sia quella propria, quella di un track o quella di un ambiente di bioma, e il colore semplice del bioma. La tinta propria della dimensione e un ambiente attivato a mano valgono ancora, e il cielo segue la stagione come prima. Lo stesso vale per i blocchi `rules`, `spawning` e `raids` della stagione, a meno che `excludeRules` non sia `true`: allora i biomi esclusi non ricevono nemmeno quelli dalla stagione. `exclude` prevale su un track che nomina lo stesso bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Orologio delle stagioni

*oggetti*

Un oggetto con `seasonClock` è un orologio delle stagioni. Il suo modello legge la stagione con due predicati, e un clic destro dice a chi lo regge la stagione e il giorno in corso.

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

E il suo modello, `assets/mypack/models/item/season_clock.json`, con un'immagine per ciascuna di quattro stagioni:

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

| Chiave                  | Obbligatorio | Valore                            | Predefinito            | Cosa fa                                                                                             |
| ----------------------- | ------------ | --------------------------------- | ---------------------- | --------------------------------------------------------------------------------------------------- |
| `seasonClock`           | no           | `true` oppure oggetto             | nessuno                | Rende l'oggetto un orologio delle stagioni. `true` legge la dimensione in cui si trova chi lo regge |
| `seasonClock.dimension` | no           | nome di registro della dimensione | quella di chi lo regge | Di quale dimensione mostra le stagioni                                                              |
| `seasonClock.message`   | no           | booleano                          | `true`                 | `true`: un clic destro dice a chi lo regge la stagione e il giorno in corso. `false`: non lo dice   |

| Predicato     | Valore            | Cosa fa                                                                                                                                                            |
| ------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:year`   | decimale da 0 a 1 | A che punto è l'anno: il numero della stagione più la parte dei suoi giorni trascorsa, diviso per il numero di stagioni. 0 dove la dimensione non ha stagioni      |
| `rdpl:season` | intero da 0       | Il numero della stagione, 0 per la prima voce di `order`. Serve a scegliere le immagini per stagione invece che per frazione. 0 dove la dimensione non ha stagioni |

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
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

Un sensore che dà 15 in inverno e 0 in ogni altra stagione, uno dei quattro che un pacchetto può costruire per le quattro stagioni:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

E il suo blockstate, `assets/mypack/blockstates/season_sensor.json`, con una voce per ogni potenza da 0 a 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Chiave                   | Obbligatorio  | Valore                                           | Predefinito                           | Cosa fa                                                                                                                                                                                       |
| ------------------------ | ------------- | ------------------------------------------------ | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | con quel tipo | oggetto                                          | nessuno                               | Un blocco che emette un segnale redstone in base alla stagione                                                                                                                                |
| `seasonSensor.dimension` | no            | nome di registro della dimensione                | quella del blocco stesso              | Di quale dimensione legge le stagioni                                                                                                                                                         |
| `seasonSensor.output`    | no            | oggetto, da nome di stagione a potenza da 1 a 15 | ripartizione uniforme tra le stagioni | La potenza di ogni stagione. Una stagione omessa riceve `others`, oppure, senza di esso, `(indice + 1) * 15 / numero`, arrotondato per difetto: con quattro stagioni si ottiene 3, 7, 11 e 15 |
| `seasonSensor.others`    | no            | numero, da 0 a 15                                | ripartizione uniforme tra le stagioni | La potenza per ogni stagione che `output` omette. `0` crea un sensore acceso solo nelle stagioni che elenca                                                                                   |

La potenza è lo stato del blocco `power`, quindi il blockstate ha bisogno di una variante per ciascuno dei suoi 16 valori. I nomi delle varianti sono esattamente da `power=0` a `power=15`: il blocco non ha altre proprietà, quindi non c'è nessuna parte `blocks=` o `variant=`. Una dimensione senza stagioni lo lascia a 0. Una stagione in `output` prende il nome del primo ambiente della sua voce in `order`.

## Corpi celesti di Galacticraft

*il mondo*

`<namespace>/celestial/*.json` e il blocco `galacticraft` di `<namespace>/dimensions/*.json`

Con Galacticraft installato, un pack può mettere sulla mappa stellare di Galacticraft i propri sistemi stellari, pianeti, lune, fasce di asteroidi e stazioni spaziali, e fare di una dimensione del pack un luogo raggiunto da un razzo. Senza Galacticraft tutto questo viene saltato: i file di `celestial/` vengono ignorati, una dimensione con un blocco `galacticraft` non viene registrata, e il log lo segnala.

Il nome di un corpo sulla mappa viene dal file lang del pack, sotto la chiave usata da Galacticraft: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` o, per una stazione, `satellite.<name>`. Un sottosistema usa `planet.<name>`, e una fascia di asteroidi usa `planet.<name>` attorno a una stella e `moon.<name>` attorno a un pianeta, un sottosistema o una luna. Una galassia usa `galaxy.<name>`, mostrata nell'elenco delle galassie e sopra i suoi sistemi.

### Sistemi stellari e corpi presenti solo sulla mappa

*corpi celesti di Galacticraft*

`<namespace>/celestial/*.json`

Un file qui è un sistema stellare, un sottosistema, oppure un pianeta o una luna che sta sulla mappa senza un luogo dove atterrare.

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

| Chiave        | Obbligatorio   | Valore                                                    | Predefinito                 | Cosa fa                                                                                                                                                                                       |
| ------------- | -------------- | --------------------------------------------------------- | --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sì             | `system`, `planet`, `subsystem`, `moon`                   |                             | Cosa crea il file                                                                                                                                                                             |
| `galaxy`      | no             | stringa, `a-z`, `0-9` e `_`                               | `milky_way`                 | La galassia di un sistema. Un nome che nessun sistema ha ancora usato avvia una nuova galassia, con una propria mappa                                                                         |
| `galaxyImage` | no             | percorso della texture                                    | l'immagine della Via Lattea | Il riquadro della galassia nell'elenco delle galassie. Lo imposta il primo sistema di una galassia; letto solo con GalaxySpace                                                                |
| `mapPosition` | per un sistema | `[x, y]` o `[x, y, z]`                                    |                             | Dove sta il sistema sulla mappa della galassia. Galacticraft moltiplica il valore per 500, e l'orbita esterna di Sol raggiunge circa 0,33, quindi un sistema vicino usa valori inferiori a 1. |
| `star`        | no             | oggetto JSON di [chiavi della mappa](#chiavi-della-mappa) |                             | La stella del sistema, disegnata al suo centro                                                                                                                                                |
| `requires`    | no             | elenco di id di mod o namespace di pack                   | nessuno                     | Il file viene saltato a meno che tutti siano presenti                                                                                                                                         |

Un pianeta, sottosistema o luna qui accetta le [chiavi della mappa](#chiavi-della-mappa) con un `tier` predefinito di `0`. Vanno sulla mappa dopo ogni sistema, prima i sottosistemi, poi i pianeti, poi le lune, così ciascuno può girare attorno a un corpo dello stesso pack.

Con GalaxySpace, la mappa galattica di AsmodeusCore elenca ogni galassia che contiene un sistema e passa dall'una all'altra, disegnando una galassia alla volta, quindi un `mapPosition` vale all'interno della sua galassia. Un corpo in una galassia diversa da quella da cui parte il suo razzo richiede il razzo del livello più alto. La mappa di Galacticraft non ha alcun cambio di galassia: disegna tutti i sistemi insieme qualunque sia la loro galassia, e la galassia compare solo come nome sopra il sistema.

Una luna, o una fascia di asteroidi, può indicare un'altra luna come `parent`. Gira attorno a quella luna sulla mappa della galassia, con il suo anello orbitale centrato sulla luna, e compare quando quella luna è selezionata, come le lune di un pianeta compaiono quando il pianeta è selezionato. La luna indicata può provenire da qualsiasi file `celestial/` o dimensione, in qualsiasi ordine.

Un sottosistema è una seconda stella che gira attorno alla stella del sistema. Galacticraft lo tratta come un pianeta, quindi orbita come tale, ma la mappa lo disegna con l'icona del Sole, il suo tier è sempre `-1` e non ha una dimensione, quindi nessun razzo ci arriva. Solo una luna o una fascia di asteroidi può indicarlo come `parent`; un pianeta o una stazione spaziale che lo fa viene lasciato fuori dalla mappa, e il log ne spiega il motivo. Con GalaxySpace, la mappa di AsmodeusCore lo tratta come una stella e disegna attorno a esso il bagliore del suo `starColor` in `galaxyspace`.

### Chiavi della mappa

*corpi celesti di Galacticraft*

Ogni corpo, che sia un file di `celestial/`, la `star` di un sistema o il blocco `galacticraft` di una dimensione, si colloca sulla mappa con queste chiavi.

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

| Chiave           | Obbligatorio                | Valore                     | Predefinito                                                                             | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------- | --------------------------- | -------------------------- | --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`           | no                          | stringa                    | il nome del file                                                                        | Il nome del corpo, che usano la sua chiave lang e ogni `parent`                                                                                                                                                                                                                                                                                                                          |
| `parent`         | per una luna o una stazione | nome                       | `sol` per un pianeta, un sottosistema o una fascia                                      | Il sistema attorno a cui gira un pianeta o un sottosistema, il pianeta, il sottosistema o la luna attorno a cui gira una luna, il pianeta o la luna attorno a cui gira una stazione, oppure un sistema, pianeta, sottosistema o luna per una fascia di asteroidi                                                                                                                         |
| `icon`           | no                          | percorso della texture     | l'icona di Marte, della Luna, del Sole, dell'asteroide o della stazione di Galacticraft | L'immagine sulla mappa                                                                                                                                                                                                                                                                                                                                                                   |
| `relativeSize`   | no                          | decimale                   | `1.0`, una luna o una stazione `0.2667`                                                 | La sua dimensione sulla mappa                                                                                                                                                                                                                                                                                                                                                            |
| `distance`       | no                          | decimale                   | `1.0`, una luna `13`, una stazione `9`                                                  | A che distanza gira                                                                                                                                                                                                                                                                                                                                                                      |
| `scaledDistance` | no                          | decimale                   | `distance`                                                                              | Non cambia nulla di visibile sui corpi di RDPL. La mappa di Galacticraft colloca e ordina i corpi solo in base a `distance`. L'unico a leggerlo è AsmodeusCore, che usa la differenza tra i due per disegnare una fascia di anelli attorno a un corpo il cui colore dell'anello è uno dei suoi valori marcatore, e un `ringColor` esadecimale non può mai essere uno di quelli           |
| `orbitTime`      | no                          | decimale, anni             | `1.0`, una luna `100`, una stazione `20`                                                | Quanto dura un'orbita sulla mappa. Un valore negativo va all'indietro                                                                                                                                                                                                                                                                                                                    |
| `phaseShift`     | no                          | decimale, radianti         | `0`, una stazione distanziata                                                           | Da che punto dell'orbita parte. Una stazione senza di esso parte 2.4 radianti oltre l'ultima stazione attorno allo stesso pianeta, comprese le stazioni delle sue lune, così due non condividono mai lo stesso punto                                                                                                                                                                     |
| `spin`           | no                          | decimale, gradi al secondo | `0`                                                                                     | Fa ruotare l'icona attorno al suo centro sulla mappa, in senso orario, come fa lo `spin` di un corpo del cielo. Un valore negativo la fa ruotare nell'altro senso. Il `ring` non ruota insieme a essa                                                                                                                                                                                    |
| `ring`           | no                          | percorso della texture     | nessuno                                                                                 | Solo per un pianeta o una luna. Un'immagine del solo anello, visto di sbieco e più largo che alto, disegnato attorno al corpo sulla mappa dietro e davanti a esso, come GalaxySpace fa con Saturno. Un anello incorporato in `icon` schiaccerebbe il pianeta nel quadrato dell'icona. Un [corpo del cielo](#il-blocco-sky) che nomina questo corpo mostra lo stesso anello               |
| `ringSize`       | no                          | decimale                   | `2.5`                                                                                   | La larghezza dell'anello come multiplo della larghezza del corpo sulla mappa                                                                                                                                                                                                                                                                                                             |
| `ringFront`      | no                          | testo                      | `bottom`                                                                                | Quale metà dell'immagine `ring` passa davanti al corpo: `bottom`, `top`, `left` o `right`. La metà opposta viene disegnata dietro. Il valore predefinito si adatta a un anello inclinato più largo che alto; un anello quasi verticale, più alto che largo, vuole `left` o `right`, così l'immagine viene disegnata intera. Ogni altro valore viene registrato nel log e si usa `bottom` |
| `ringColor`      | no                          | colore esadecimale         | `19E599`                                                                                | La linea dell'orbita, dove la mappa ne disegna una                                                                                                                                                                                                                                                                                                                                       |
| `tier`           | no                          | intero                     | `1` per una dimensione, quello del suo genitore per una stazione, `0` negli altri casi  | Il livello di razzo che la mappa mostra come necessario. Con GalaxySpace, la mappa di AsmodeusCore ricava il livello dalla distanza, e un corpo attorno a un'altra stella richiede il livello massimo, a meno che `enableNewTierSystem` sia `false` in `config/AsmodeusCore/core.conf`                                                                                                   |

### Il blocco `galacticraft`

*corpi celesti di Galacticraft*

`<namespace>/dimensions/*.json`

Un blocco `galacticraft` in un file di dimensione fa di quella dimensione un pianeta o una luna a sé, oppure una [fascia di asteroidi](#fasce-di-asteroidi) o una [stazione spaziale](#stazioni-spaziali). Tutto ciò che sta fuori dal blocco, cioè cielo, fisica, tempo e meteo, resta della dimensione e funziona allo stesso modo con o senza Galacticraft; il blocco contiene solo ciò che legge Galacticraft.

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

Il blocco accetta le [chiavi della mappa](#chiavi-della-mappa), più:

| Chiave            | Obbligatorio | Valore                                   | Predefinito                           | Cosa fa                                                                                                                                                                            |
| ----------------- | ------------ | ---------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`            | no           | `planet`, `moon`, `asteroids`, `station` | `planet`                              | Cosa è la dimensione                                                                                                                                                               |
| `reachable`       | no           | booleano                                 | `true`                                | `true`: i razzi possono raggiungerlo. `false`: è sulla mappa ma nessun razzo ci va                                                                                                 |
| `minTier`         | no           | intero                                   | `tier`                                | Il livello di razzo più basso che può atterrare                                                                                                                                    |
| `landing`         | no           | `lander`, `parachute`, `balloons`        | `lander`                              | Come scende un giocatore. `balloons` richiede Galacticraft Planets e senza di esso è un lander. `disableLander` di Galacticraft impone `parachute`                                 |
| `landingHeight`   | no           | decimale                                 | `900`, con il paracadute `250`        | L'altezza a cui arriva un giocatore                                                                                                                                                |
| `arrival`         | no           | `departure`, `spawn`                     | `departure`                           | Atterra sopra il punto in cui il razzo è partito, oppure sopra lo spawn di questa dimensione                                                                                       |
| `exitHeight`      | no           | decimale                                 | `-1`                                  | L'altezza a cui un razzo che lascia questa dimensione la lascia. Sopra `0` imposta l'altezza; `-1` mantiene il valore standard `1200`, oppure il tetto di un mondo rubic più `944` |
| `rocketGui`       | no           | percorso della texture                   | quella dell'overworld di Galacticraft | La schermata di volo                                                                                                                                                               |
| `checklist`       | no           | elenco di stringhe                       | nessuno                               | Chiavi della lista di controllo di Galacticraft mostrate prima del lancio                                                                                                          |
| `meteorFrequency` | no           | decimale                                 | da `density`                          | Quanto raramente cadono i meteoriti: vicino a ogni giocatore circa una volta ogni tanti multipli di 750 tick. `0` li ferma                                                         |
| `fuelMultiplier`  | no           | decimale                                 | `1.0`                                 | Carburante che brucia un razzo in partenza da qui                                                                                                                                  |
| `soundReduction`  | no           | decimale                                 | da `density`                          | Di quanto è più silenzioso il suono in quest'aria                                                                                                                                  |
| `solarEnergy`     | no           | decimale                                 | `1.0`                                 | Resa dei pannelli solari qui                                                                                                                                                       |
| `netherPortals`   | no           | booleano                                 | `false`                               | `true`: i portali del Nether si accendono qui. `false`: non si accendono qui                                                                                                       |

| Chiave di `atmosphere` | Obbligatorio | Valore                                                                                   | Predefinito                | Cosa fa                                                                                                 |
| ---------------------- | ------------ | ---------------------------------------------------------------------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------- |
| `gases`                | no           | elenco di `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | nessuno                    | L'aria. Nessuno è il vuoto, e il fuoco richiede `OXYGEN`                                                |
| `breathable`           | no           | booleano                                                                                 | ossigeno e niente CO2      | `true`: i giocatori respirano senza tuta. `false`: serve una tuta                                       |
| `corrosive`            | no           | booleano                                                                                 | `false`                    | `true`: consuma l'armatura senza un controller dello scudo. `false`: non consuma l'armatura             |
| `temperature`          | no           | decimale                                                                                 | `0`                        | Il livello termico di Galacticraft. Sotto 0 è freddo e sopra è caldo; l'imbottitura termica vi risponde |
| `wind`                 | no           | decimale                                                                                 | `1.0` con i gas, `0` senza | Muove le bandiere e alimenta l'energia eolica                                                           |
| `density`              | no           | decimale                                                                                 | `1.0`                      | Quanto è densa l'aria. Determina i valori predefiniti di meteoriti e suono                              |

| Chiave di `dungeon` | Obbligatorio | Valore          | Predefinito | Cosa fa                                                       |
| ------------------- | ------------ | --------------- | ----------- | ------------------------------------------------------------- |
| `spacing`           | no           | intero, blocchi | `0`         | Distanza tra i dungeon di Galacticraft. `0` significa nessuno |
| `chest`             | no           | tabella di loot | nessuno     | Il bottino nei loro bauli                                     |

Galacticraft costruisce i suoi dungeon solo nel proprio terreno, quindi `dungeon` conta solo dove qualcosa esegue il generatore di dungeon di Galacticraft; il terreno di RDPL no.

L'aspetto e il suono della pioggia su un pianeta sono il blocco [`weather.rain`](#il-blocco-weather) della dimensione stessa, come nell'esempio qui sopra.

**Chi registra la dimensione.** La dimensione di un corpo raggiungibile è registrata da Galacticraft, così razzi e client multigiocatore la vedono; una con `reachable: false` è registrata da RDPL. Se il corpo non può essere collocato, perché il suo genitore è sconosciuto o il suo nome è già preso, la dimensione non viene registrata e il log ne spiega il motivo.

### Fasce di asteroidi

*corpi celesti di Galacticraft*

`<namespace>/dimensions/*.json`

Una dimensione il cui blocco `galacticraft` ha `kind: "asteroids"` è una fascia di asteroidi: il campo di asteroidi di Galacticraft, generato in un vuoto. Richiede Galacticraft Planets e un `terrain` di tipo `void`; se manca uno dei due la dimensione non viene registrata, e il log ne spiega il motivo.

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

Il `parent` di una fascia è un sistema stellare, un pianeta, un sottosistema o una luna. Attorno a un sistema sta sulla mappa come un pianeta, e attorno a un pianeta, un sottosistema o una luna come una luna. Accetta ogni chiave del [blocco `galacticraft`](#il-blocco-galacticraft) tranne queste, che una fascia ignora:

| Chiave          | In una fascia                                                                                              |
| --------------- | ---------------------------------------------------------------------------------------------------------- |
| `landing`       | Un giocatore arriva in una capsula d'ingresso sull'asteroide più vicino, come nella fascia di Galacticraft |
| `landingHeight` | La capsula d'ingresso imposta da sé la propria altezza                                                     |
| `arrival`       | La capsula d'ingresso sceglie l'asteroide                                                                  |
| `dungeon`       | Una fascia del pack non ha basi abbandonate                                                                |

Una fascia accetta anche una chiave propria, che disegnano sia la mappa di Galacticraft sia quella di AsmodeusCore:

| Chiave      | Obbligatorio | Valore   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                  |
| ----------- | ------------ | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `beltWidth` | no           | decimale | `0`         | Quanto è larga la zona della fascia disegnata sulla mappa, nelle unità di `distance` e centrata sulla sua orbita, con bordo e riempimento in `ringColor`. `0` disegna la semplice linea dell'orbita. La fascia di Galacticraft è disegnata larga 0.08 volte la sua distanza. La mappa di AsmodeusCore mostra la zona solo mentre le sue zone sono attive |

Cielo, gravità, tempo e meteo sono chiavi proprie della dimensione, come su qualsiasi pianeta del pack. Cinque di esse hanno in una fascia valori predefiniti diversi, per coincidere con quelli di Galacticraft:

| Chiave                               | Senza di essa                                                                                                          |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, quindi nebbia e orizzonte sono neri                                                                          |
| `sky.renderClouds`                   | `false`                                                                                                                |
| `sky.sunriseColors`                  | `false`, una fascia non ha tramonto                                                                                    |
| `sky.sun`, `sky.bodies`, `sky.stars` | Viene disegnato il cielo da asteroidi di Galacticraft: un piccolo sole bianco, nessuna luna e un denso campo di stelle |
| `time.dayLength`                     | Nessun giorno: il sole resta fermo all'orizzonte ed è sempre giorno                                                    |

Impostare uno qualsiasi tra `sun`, `bodies` o `stars` disegna invece il cielo del pack, e `sky.renderSky` a `false` continua a non disegnarne nessuno. Impostare `time.dayLength`, anche a `24000`, o `sky.fixedTime` dà alla fascia un giorno proprio.

### Stazioni spaziali

*corpi celesti di Galacticraft*

`<namespace>/dimensions/*.json`

Un file di dimensione il cui blocco `galacticraft` ha `kind: "station"` permette ai giocatori di costruire una stazione spaziale in orbita attorno a qualsiasi pianeta o luna raggiunto da un razzo, anche di un altro mod, a meno che non abbia già una stazione spaziale propria, tramite il pulsante della mappa di Galacticraft e la sua dimensione orbitale. Il file è il tipo di stazione, non una stazione: ogni stazione costruita da un giocatore è una dimensione a sé, che Galacticraft crea e conserva.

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

| Chiave      | Obbligatorio | Valore                                 | Predefinito                            | Cosa fa                                                                                                                                                                                                                                                                                                                             |
| ----------- | ------------ | -------------------------------------- | -------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`      | sì           | `station`                              |                                        | Fa del file una stazione                                                                                                                                                                                                                                                                                                            |
| `parent`    | sì           | nome                                   |                                        | Il pianeta o la luna che orbita: qualsiasi corpo raggiungibile, anche di un altro mod, che non abbia una stazione spaziale propria. La stazione di una luna gira attorno alla luna sulla mappa e compare quando la luna è selezionata                                                                                               |
| `tier`      | no           | intero                                 | quello del genitore                    | Il livello di razzo che raggiunge la stazione                                                                                                                                                                                                                                                                                       |
| `showName`  | no           | booleano                               | `false`                                | `true`: la mappa elenca ogni stazione sotto il `name` di questo file dove Galacticraft scrive `Station: <owner>`; la riga del proprietario resta. Una stazione rinominata dal proprietario mantiene il nome scelto da lui. `false`: la mappa mostra solo la riga `Station: <owner>` di Galacticraft, senza il `name` di questo file |
| `recipe`    | no           | oggetto JSON di ingrediente e quantità | la ricetta di stazione di Galacticraft | Quanto costa costruirne una. Un ingrediente è un nome del dizionario dei minerali, `modid:item` o `modid:item:meta`                                                                                                                                                                                                                 |
| `checklist` | no           | elenco di stringhe                     | nessuno                                | Chiavi della lista di controllo di Galacticraft mostrate prima del lancio                                                                                                                                                                                                                                                           |

Le altre [chiavi della mappa](#chiavi-della-mappa) collocano la stazione sulla mappa. Nient'altro nel blocco `galacticraft` si applica: una stazione ha l'aria, la gravità e l'arrivo propri di Galacticraft.

Fuori dal blocco una stazione legge queste chiavi di dimensione e nessun'altra, tranne `physics`:

| Chiave                                                          | Senza di essa                                                |
| --------------------------------------------------------------- | ------------------------------------------------------------ |
| `id`                                                            | Obbligatorio. La stazione prende questo id e il successivo   |
| `sky.skyColor`, `sky.fogColor`                                  | I colori orbitali di Galacticraft                            |
| `sky.starBrightness`                                            | Le stelle orbitali di Galacticraft                           |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | Il cielo orbitale di Galacticraft, con il suo genitore sotto |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                       |
| `time.dayLength`                                                | `24000`                                                      |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Applicato a ogni stazione del file, vedi sotto               |

La riga `physics` è l'unica eccezione a "nessun'altra": il codice della fisica cerca la dimensione di una stazione tramite il file della stazione, quindi ogni stazione costruita dal file riceve i suoi valori `physics`.

**Id.** `id` e `id + 1` sono id di tipo di dimensione, non la dimensione della stazione; entrambi devono essere liberi. Ogni stazione costruita riceve il successivo id di dimensione libero nel momento in cui viene costruita, e Galacticraft conserva quell'id, il proprietario e il nome della stazione nel salvataggio del mondo, così la stazione ritorna con lo stesso id dopo un riavvio. La sua cartella di salvataggio è quella di Galacticraft, `DIM_SPACESTATION<id>`.

**Un solo tipo di stazione per corpo.** Un pianeta o una luna che ha già una stazione, di un altro pack o di un'altra mod, la mantiene: la seconda non viene registrata, e il log lo segnala.

### GalaxySpace ed ExtraPlanets

*corpi celesti di Galacticraft*

`<namespace>/celestial/*.json` e il blocco `galacticraft` di `<namespace>/dimensions/*.json`

Due add-on di Galacticraft leggono di un corpo più di quanto faccia Galacticraft. Un oggetto `galaxyspace`, in un pianeta o una luna di `celestial/`, nella `star` di un sistema o nel blocco `galacticraft` di una dimensione, ha effetto quando GalaxySpace è installato. Un oggetto `extraplanets`, solo nel blocco `galacticraft` di una dimensione, ha effetto quando ExtraPlanets è installato. Senza l'add-on il suo oggetto non fa nulla e il log lo segnala una sola volta per quel corpo, che viene comunque creato come semplice corpo di Galacticraft. Un pianeta può girare attorno a un sistema di GalaxySpace, come `tauceti`, `barnards`, `acentauri` o `proxima`, con o senza questi oggetti.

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

`gravity` e `dayLength` di una dimensione sono anche ciò che GalaxySpace mostra per il corpo e usa per esso; non servono chiavi apposite.

| Chiave di `galaxyspace` | Obbligatorio | Valore                                                                                           | Predefinito                               | Cosa fa                                                                                                                                                                                                                                        |
| ----------------------- | ------------ | ------------------------------------------------------------------------------------------------ | ----------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`              | no           | decimale                                                                                         | `0`                                       | Pressione dell'aria. Sopra `10` provoca nausea, sopra `25` lentezza, sopra `35` cecità e sopra `45` danni, a meno che l'armatura di GalaxySpace o la sua configurazione non lo impediscano                                                     |
| `radiation`             | no           | booleano                                                                                         | `false`                                   | `true`: la radiazione solare si accumula in un giocatore sotto il sole a cielo aperto, a meno che la sua armatura la protegga. `false`: non si accumula radiazione solare                                                                      |
| `class`                 | no           | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | nessuno                                   | La classe di pianeta mostrata dalla mappa e dal libro guida di GalaxySpace                                                                                                                                                                     |
| `orbitEccentricity`     | no           | `[x, y]`                                                                                         | `[0, 0]`                                  | Allunga l'orbita disegnata dalla mappa di GalaxySpace lungo ciascun asse. `0` o meno lascia quell'asse circolare                                                                                                                               |
| `orbitOffset`           | no           | `[x, y]`                                                                                         | `[0, 0]`                                  | Sposta il centro di quell'orbita                                                                                                                                                                                                               |
| `freezeBlocks`          | no           | booleano                                                                                         | `true`                                    | `true`: il metano liquido e l'elio-idrogeno liquido di GalaxySpace piazzati fuori da aria sigillata si trasformano in fuoco con il caldo intenso o svaniscono con il freddo intenso; l'acqua non cambia mai. `false`: quei fluidi non cambiano |
| `thermalVariation`      | no           | decimale                                                                                         | `0`                                       | Di quanto oscilla il livello termico tra mezzogiorno e mezzanotte, come frazione di `atmosphere.temperature`, oppure di questa quantità quando è `0`. Richiede il sistema termico avanzato di GalaxySpace                                      |
| `solarWind`             | no           | decimale                                                                                         | il quadrato della dimensione della stella | Resa qui dei pannelli a vento solare di GalaxySpace                                                                                                                                                                                            |
| `weather`               | no           | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | nessuno                                   | Una tempesta che va e viene. Una tempesta di polvere ferisce chi sta a cielo aperto, la pioggia meteorica fa cadere meteoriti, una tempesta di fulmini scaglia fulmini                                                                         |
| `weatherFrequency`      | no           | decimale                                                                                         | `1`                                       | Rarità della tempesta di fulmini: circa un fulmine ogni (valore × 100) controlli, quindi più alto è il valore, più è rara; sotto 0,01 non ce n'è nessuna. Solo con `weather` `LIGHTNING_STORM`                                                 |
| `starType`              | no           | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | nessuno                                   | Il tipo di una stella, mostrato sulla mappa di GalaxySpace                                                                                                                                                                                     |
| `starColor`             | no           | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, o una classe da `M1` a `O3`    | nessuno                                   | La classe di colore di una stella, mostrata sulla mappa di GalaxySpace                                                                                                                                                                         |
| `auraColor`             | no           | colore esadecimale                                                                               | il colore di `starColor`                  | Il colore del bagliore attorno a una stella sulla mappa di GalaxySpace, al posto del colore di `starColor`                                                                                                                                     |
| `habitableZone`         | no           | `[distance, width]`                                                                              | `[0, 0]`                                  | La fascia attorno a una stella che la mappa di GalaxySpace segna come abitabile                                                                                                                                                                |

`starType`, `starColor`, `auraColor` e `habitableZone` vengono letti solo nella `star` di un sistema o in un sottosistema, e `orbitEccentricity` e `orbitOffset` anche in un sottosistema; gli altri solo in un pianeta o in una luna. GalaxySpace disegna le sue tempeste per pianeta, quindi la tempesta di un pack agisce ma non mostra un cielo proprio.

| Chiave di `extraplanets` | Obbligatorio | Valore                                                         | Predefinito                                                | Cosa fa                                                                                                                                                                   |
| ------------------------ | ------------ | -------------------------------------------------------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`               | no           | intero, da `0` a `100`                                         | nessuno                                                    | Pressione di ExtraPlanets. Sopra `0` ferisce un giocatore senza tuta spaziale di ExtraPlanets, e compare sul suo HUD                                                      |
| `radiation`              | no           | intero, da `0` a `100`                                         | il valore predefinito di ExtraPlanets per gli altri add-on | Radiazione di ExtraPlanets, che si accumula in un giocatore la cui tuta non arriva a coprirla                                                                             |
| `temperatureDay`         | no           | decimale                                                       | `atmosphere.temperature`                                   | Il livello termico di giorno, sulla scala di ExtraPlanets, che va da circa `-140` a `100`. Richiede l'opzione di ExtraPlanets per l'imbottitura termica dei livelli 3 e 4 |
| `temperatureNight`       | no           | decimale                                                       | `temperatureDay`                                           | Il livello termico di notte                                                                                                                                               |
| `lander`                 | no           | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | il lander di Galacticraft                                  | Il lander di ExtraPlanets su cui scende un giocatore, dove `landing` è `lander`                                                                                           |

### Modificare i corpi di un altro mod

*corpi celesti di Galacticraft*

`<namespace>/celestial/*.json`

Un file con `kind` `override` cambia l'aspetto sulla mappa di un corpo che Galacticraft o un altro mod ha già registrato, invece di aggiungerne uno. Si applica quando tutti i mod sono stati caricati, quindi raggiunge anche i pianeti propri di Galacticraft, che completano la configurazione tardi. Senza Galacticraft il file viene saltato.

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

| Chiave        | Obbligatorio | Valore                                  | Predefinito                    | Cosa fa                                                                                                                                                                             |
| ------------- | ------------ | --------------------------------------- | ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sì           | `override`                              |                                | Fa del file una modifica a un corpo che esiste già                                                                                                                                  |
| `body`        | sì           | chiave di traduzione                    |                                | Il corpo da modificare, nella forma di chiave di Galacticraft, come `star.sol` o `planet.saturn`                                                                                    |
| `icon`        | no           | percorso della texture                  | quella del corpo               | L'immagine sulla mappa                                                                                                                                                              |
| `ring`        | no           | percorso della texture                  | quello del corpo, se ne ha uno | Solo per un pianeta o una luna. Un'immagine del solo anello, nella forma che accetta la chiave di mappa `ring`. Viene disegnata al posto di un eventuale anello che il corpo ha già |
| `ringSize`    | no           | decimale                                | `2.5`                          | La larghezza dell'anello come multiplo della larghezza del corpo sulla mappa                                                                                                        |
| `ringFront`   | no           | testo                                   | `bottom`                       | Quale metà dell'immagine `ring` passa davanti al corpo, come nella chiave di mappa `ringFront`                                                                                      |
| `galaxyspace` | no           | oggetto                                 |                                | `starType`, `starColor` e `auraColor`, letti come in [GalaxySpace ed ExtraPlanets](#galaxyspace-ed-extraplanets). Richiedono GalaxySpace                                            |
| `requires`    | no           | elenco di id di mod o namespace di pack | nessuno                        | Il file viene saltato a meno che non siano presenti tutti                                                                                                                           |

Il `body` è la chiave del nome del corpo: `star.<name>` per la stella principale di un sistema, `planet.<name>`, `moon.<name>` o `satellite.<name>`. I corpi propri di Galacticraft sono `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (modulo Asteroids), `moon.moon` e `satellite.spacestation.overworld`. Maiuscole e minuscole non contano, quindi `planet.saturn` trova anche il `Saturn` di ExtraPlanets. Ogni corpo con quella chiave viene modificato, e una chiave che non corrisponde a nessuno viene registrata come errore. `starType` e `starColor` di una stella sostituiscono solo quei valori e mantengono il resto di ciò che GalaxySpace conserva per essa, come la zona abitabile.

Il nome di un corpo e il testo del suo pannello informativo non si impostano qui. Vengono dalle chiavi lang `<type>.<name>` e `gui.message.<name>.<line>.<0 or 1>.name`, dove la riga è `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` o `meansurfacetemp`. Un file lang nel pack le sovrascrive come qualsiasi altra. A differenza di `body`, una chiave lang mantiene le maiuscole e minuscole con cui la mod ha registrato il corpo: il Mercury di ExtraPlanets è `planet.Mercury`.

Cosa si vede e dove:

| Modifica | Mappa di Galacticraft | Mappa di GalaxySpace                                                | Mappa di ExtraPlanets                             |
| -------- | --------------------- | ------------------------------------------------------------------- | ------------------------------------------------- |
| `icon`   | sì                    | sì, e l'elenco delle galassie legge l'icona della stella principale | sì                                                |
| aura     | no                    | sì                                                                  | no                                                |
| anello   | sì                    | sì, al posto dell'anello che disegna GalaxySpace                    | sì, al posto dell'anello che disegna ExtraPlanets |

Un override lascia alcune cose come sono: la descrizione di un corpo sulle mappe di GalaxySpace ed ExtraPlanets, che ricavano dai propri dati, l'aura di un buco nero, che resta invisibile, e il colore della linea dell'orbita. Un anello non si può togliere, solo sostituire. Il cielo che un giocatore vede dentro la dimensione di un altro mod è disegnato da quel mod, quindi lo raggiunge solo un file del pack allo stesso percorso di asset della texture del mod.

[Indice](../../HOWTO.md#italiano) · [← Precedente](05-creatures-and-hazards-2.md) · [Successivo →](06-the-world-2.md)
