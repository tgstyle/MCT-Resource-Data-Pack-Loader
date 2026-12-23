[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-1.md) · [Successivo →](10-other-mods.md)

## Cosa fa ogni gruppo

*controllo*

### Minerali

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Impostazione                     | Tipo                       | Predefinito     | Cosa fa                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | -------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockOres`                      | booleano                   | `false`         | `true`: impedisce a ogni mod e a Minecraft di generare minerali, tranne le mod indicate in `oreWhitelist`. Si può intervenire solo sulla generazione che passa dall'evento di generazione dei minerali di Forge, cioè quella di Minecraft e della maggior parte delle mod, ma non di tutte. `false`: i minerali si generano normalmente e non viene bloccato nulla |
| `oreWhitelist`                   | elenco di id di mod        | `["minecraft"]` | Le mod a cui è ancora consentito generare minerali mentre `blockOres` è `true`                                                                                                                                                                                                                                                                                     |
| `oreTypes`                       | elenco di tipi di minerale | nessuno         | A quali tipi di minerale si applica il blocco, scritti come nomi di Forge, `COAL`, `IRON`. Vuoto significa ogni tipo                                                                                                                                                                                                                                               |
| `oreTypesAreBlacklist`           | booleano                   | `true`          | `true`: i tipi in `oreTypes` sono quelli bloccati. `false`: generano solo quei tipi                                                                                                                                                                                                                                                                                |
| `blockOreDimensions`             | elenco di interi           | nessuno         | Le dimensioni a cui si applica il blocco dei minerali; vuoto significa ogni dimensione. Una dimensione fuori da questo ambito non viene toccata affatto, quindi i minerali di un'altra mod si generano lì mentre l'Overworld resta bloccato                                                                                                                        |
| `blockOreDimensionsAreBlacklist` | booleano                   | `false`         | `true`: le dimensioni elencate sono quelle lasciate in pace. `false`: solo le dimensioni elencate sono interessate                                                                                                                                                                                                                                                 |
| `prospectItems`                  | elenco di `item=entries`   | nessuno         | Gli oggetti con cui si sondano le voci di worldgen di tipo `vein` quando un giocatore accovacciato rompe un blocco tenendone uno in mano. La forma è nel paragrafo qui sotto                                                                                                                                                                                       |
| `prospectItemsAreBlacklist`      | booleano                   | `false`         | `true`: l'elenco di ogni oggetto contiene le voci che non legge. `false`: contiene le voci che legge                                                                                                                                                                                                                                                               |
| `prospectWear`                   | intero                     | `2`             | Quante volte l'usura normale costa allo strumento ogni blocco rotto in prospezione. `2`, il doppio, è il minimo consentito, e un oggetto senza durabilità non paga nulla                                                                                                                                                                                           |
| `prospectSlow`                   | intero                     | `2`             | Quante volte più a lungo impiega un giocatore accovacciato con un oggetto marcato per rompere un blocco. `1` è la velocità normale                                                                                                                                                                                                                                 |
| `prospectDrops`                  | booleano                   | `false`         | `true`: un blocco rotto in modalità prospezione fa comunque cadere i drop e dà esperienza. `false`: il campione viene consumato                                                                                                                                                                                                                                    |

**La lettura.** Una voce di `prospectItems` si scrive `item=entry|entry[,radius in chunks]`, oppure `item=*[,radius]` per ogni voce di filone, con il raggio che per impostazione predefinita è 8. Un giocatore accovacciato che rompe un blocco con un oggetto simile in mano riceve, per ogni voce che quello legge, `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>`: uno degli otto punti cardinali dal blocco rotto al filone seminato più vicino, e mai una posizione; `at this location` quando il blocco rientra già nella portata del filone, e `No sign of anything here` quando nel raggio non c'è nulla di seminato. Il minerale è indicato dal `prospectAs` della voce, altrimenti dal nome del suo file. La lettura rifà gli stessi tiri della generazione, quindi è esatta anche per il terreno non ancora creato, e un oggetto marcato indica nella sua descrizione cosa prospetta.

### Biomi

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Impostazione                       | Tipo                    | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------- | ----------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockBiomes`                      | booleano                | `false`          | `true`: impedisce la generazione di ogni bioma tranne quelli delle mod in `biomeWhitelist`. I biomi bloccati vengono sostituiti sulla mappa dei biomi finita, l'unico modo per raggiungere oceani, isole dei funghi, varianti della mesa, giungla, colline e coste. Blocca tutti i biomi e l'Overworld diventa da solo un mondo vuoto. `false`: i biomi si generano come di consueto |
| `biomeWhitelist`                   | elenco di id di mod     | `minecraft`      | Le mod i cui biomi si generano ancora mentre `blockBiomes` è `true`. Un bioma di un pack usa il namespace del pack                                                                                                                                                                                                                                                                   |
| `biomeNames`                       | elenco di nomi di bioma | nessuno          | I biomi a cui questo si applica per nome, a prescindere da chi li possiede e da cosa dice la whitelist. Un nome comune come `Birch Forest`, un nome di registro completo, un percorso semplice come `mesa`, oppure un tipo `#` del dizionario dei biomi, con qualsiasi combinazione di maiuscole e minuscole                                                                         |
| `biomeNamesAreBlacklist`           | booleano                | `true`           | `true`: i nomi in `biomeNames` vengono bloccati. `false`: si generano solo quei nomi                                                                                                                                                                                                                                                                                                 |
| `blockBiomeDimensions`             | elenco di interi        | `0`, l'Overworld | Le dimensioni a cui si applica il blocco dei biomi. Vuoto significa ogni dimensione                                                                                                                                                                                                                                                                                                  |
| `blockBiomeDimensionsAreBlacklist` | booleano                | `false`          | `true`: il blocco salta le dimensioni elencate. `false`: si applica solo ad esse                                                                                                                                                                                                                                                                                                     |

`blockBiomes` e `biomeWhitelist` agiscono per mod, mentre `biomeNames` con `biomeNamesAreBlacklist` agisce per nome. I biomi bloccati vengono sostituiti sulla mappa dei biomi finita, che è l'unico modo per raggiungere oceani, isole dei funghi, varianti della mesa, giungla, colline e coste, perché vengono scelti fuori dagli elenchi che una mod può modificare. Blocca ogni bioma e l'Overworld diventa da solo un mondo vuoto. `blockBiomeDimensions` limita tutto questo a certe dimensioni, e vuoto significa ogni dimensione, mentre `blockBiomeDimensionsAreBlacklist` trasforma quell'elenco in un'esclusione.

`biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` accettano, oltre ai nomi semplici, anche voci con pattern e voci combinate. Questo esclude il mesa, ogni bioma il cui nome finisce con `ocean`, e ogni bioma con `ocean` nel nome che sia freddo oppure il deep ocean:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Voce                     | Corrisponde a                                                                                                                                                                |
| ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | I biomi il cui nome completo nel registro, come `minecraft:deep_ocean`, corrisponde per intero al pattern. In `biomeWhitelist` la voce verifica il bioma, non l'id della mod |
| `{"and": [<voci>]}`      | I biomi a cui corrispondono tutte le voci contenute                                                                                                                          |
| `{"or": [<voci>]}`       | I biomi a cui corrisponde almeno una voce contenuta                                                                                                                          |

Una voce dentro `and` o `or` è un nome semplice, nelle forme sopra, oppure un altro oggetto. Un pattern che non è una regex valida viene registrato nel log con il file, l'elenco e il pattern, e la sua voce viene ignorata. Anche un pattern che non corrisponde a nessun bioma registrato viene registrato nel log. Vedi la pagina di riferimento per la tabella completa.

#### Caratteristiche e laghi per bioma

*cosa fa ogni gruppo*

**Una voce di bioma può togliere caratteristiche del mondo e aggiungere un lago.** L'oggetto `biomes` dentro `settings` accetta una voce per bioma, indicata con il suo id, un percorso semplice come `plains`, un nome leggibile, oppure un tipo di bioma `#` come `#SANDY`. `remove_features` elenca le caratteristiche che smettono di generarsi nei biomi che la voce nomina. `lakes` aggiunge un lago di un blocco scelto in quei biomi.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Chiave            | Tipo          | Predefinito | Cosa fa                                                                                                                                                                                                               |
| ----------------- | ------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | elenco di id  | nessuno     | Caratteristiche la cui generazione viene annullata nei biomi indicati dalla voce. Un id che non è nella tabella qui sotto viene registrato una volta con gli id noti, e ignorato                                      |
| `lakes`           | oggetto       | nessuno     | Aggiunge un lago di `block` nei biomi indicati dalla voce, piazzato dal generatore di laghi vanilla al termine della popolazione del chunk. Un chunk con un villaggio non ne riceve, come con i laghi d'acqua vanilla |
| `lakes.block`     | id blocco     | nessuno     | Il blocco con cui si riempie il lago, `minecraft:water`, `minecraft:lava` o un altro blocco. Obbligatorio                                                                                                             |
| `lakes.chance`    | numero intero | `4`         | Un chunk su tot riceve un lago, come `waterLakeChance` di vanilla. `1` significa ogni chunk. Ogni lago è un tentativo in un punto casuale, e un tentativo che non trova spazio per il lago non piazza nulla           |

| Id della caratteristica       | Cosa non viene più generato             |
| ----------------------------- | --------------------------------------- |
| `minecraft:tree`              | Alberi                                  |
| `minecraft:flower`            | Fiori                                   |
| `minecraft:grass`             | Erba alta e felci                       |
| `minecraft:dead_bush`         | Cespugli morti                          |
| `minecraft:mushroom`          | Funghi                                  |
| `minecraft:big_mushroom`      | Funghi giganti                          |
| `minecraft:reed`              | Canna da zucchero                       |
| `minecraft:cactus`            | Cactus                                  |
| `minecraft:sand`              | Chiazze di sabbia                       |
| `minecraft:gravel`            | Chiazze di ghiaia                       |
| `minecraft:clay`              | Chiazze di argilla                      |
| `minecraft:lily_pad`          | Ninfee                                  |
| `minecraft:pumpkin`           | Chiazze di zucche                       |
| `minecraft:desert_well`       | Pozzi del deserto                       |
| `minecraft:ice_spike`         | Punte di ghiaccio                       |
| `minecraft:fossil`            | Fossili                                 |
| `minecraft:forest_rock`       | Massi muschiosi                         |
| `minecraft:lake_water`        | Laghi d'acqua                           |
| `minecraft:lake_lava`         | Laghi di lava                           |
| `minecraft:dungeon`           | Dungeon                                 |
| `minecraft:animals`           | Animali generati con il chunk           |
| `minecraft:freeze`            | Strati di ghiaccio e neve in superficie |
| `minecraft:nether_fire`       | Fuoco del Nether                        |
| `minecraft:nether_glowstone`  | Grappoli di pietra luminosa del Nether  |
| `minecraft:nether_lava`       | Lava del Nether                         |
| `minecraft:nether_lava_small` | Piccole sacche di lava del Nether       |
| `minecraft:nether_magma`      | Magma del Nether                        |

Una caratteristica viene giudicata dal bioma in un punto del chunk che si sta popolando, quindi un chunk sul confine di un bioma segue quel bioma per intero. `minecraft:lake_water` e `minecraft:lake_lava` fermano i laghi che il generatore del mondo crea da solo e lasciano quelli che aggiunge `lakes`.

### Generatori

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Impostazione                           | Tipo                                          | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                                                                         |
| -------------------------------------- | --------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                                      | `false`          | `true`: impedisce ad altre mod di generare tramite i propri generatori del mondo, che è il modo in cui le mod aggiungono ciò che gli eventi di Forge non vedono mai: isole di slime, cristalli delle grotte e simili. La generazione dei pack di questa mod non viene mai bloccata. `false`: i generatori del mondo delle altre mod funzionano come di consueto |
| `generatorWhitelist`                   | elenco di id di mod                           | `minecraft`      | Le mod a cui è ancora consentito eseguire i propri generatori                                                                                                                                                                                                                                                                                                   |
| `blockedGenerators`                    | elenco di id di mod o parti di nomi di classe | nessuno          | Singoli generatori bloccati senza condizioni, qualunque cosa dica la whitelist                                                                                                                                                                                                                                                                                  |
| `blockGeneratorDimensions`             | elenco di interi                              | `0`, l'Overworld | Le dimensioni a cui si applica. Vuoto significa ogni dimensione                                                                                                                                                                                                                                                                                                 |
| `blockGeneratorDimensionsAreBlacklist` | booleano                                      | `false`          | `true`: il blocco salta le dimensioni elencate. `false`: si applica solo ad esse                                                                                                                                                                                                                                                                                |
| `generatorTypes`                       | elenco di tipi                                | nessuno          | Blocca in base a ciò che un generatore crea invece che a chi lo possiede: `ores`, `structures`, `flora`, `lakes`, `terrain`, oppure `unknown` per quelli che non corrispondono a nulla                                                                                                                                                                          |
| `generatorTypesAreBlacklist`           | booleano                                      | `true`           | `true`: i tipi in `generatorTypes` sono quelli bloccati. `false`: generano solo quei tipi                                                                                                                                                                                                                                                                       |
| `generatorTypeMap`                     | elenco di `pattern=type`                      | nessuno          | Tipi per i generatori che il nome della classe non descrive; il pattern è un id di mod o una parte del nome della classe di un generatore. Le voci mappate vengono controllate prima delle parole integrate, quindi correggono anche un generatore che le parole interpretano nel modo sbagliato                                                                |
| `logBlockedGenerators`                 | booleano                                      | `true`           | `true`: registra nel log ogni generatore con il tipo che gli è stato assegnato la prima volta che viene bloccato. `/rdplserver generators` mostra i totali correnti per mod e tipo. `false`: non viene registrato nulla                                                                                                                                         |

`blockWorldGenerators` impedisce ad altre mod di generare tramite i propri generatori del mondo, che è il modo in cui le mod aggiungono ciò che gli eventi di Forge non vedono mai, cioè isole di slime, cristalli delle grotte e simili. `generatorWhitelist` mantiene le mod indicate, `blockedGenerators` indica singoli generatori, e la generazione dei pack di questa mod non viene mai bloccata. `blockGeneratorDimensions` la limita a certe dimensioni, con `blockGeneratorDimensionsAreBlacklist` per invertire l'elenco.

`generatorTypes` blocca in base a ciò che un generatore crea invece che alla mod che lo possiede: `ores`, `structures`, `flora`, `lakes`, `terrain`, oppure `unknown` per quelli che non corrispondono a nulla. `generatorTypesAreBlacklist` decide la direzione: `true`, i tipi elencati sono bloccati; `false`, si generano solo i tipi elencati. Un tipo blocca qualunque cosa dica la whitelist, come fa `oreTypes`, quindi puoi impedire a ogni mod di aggiungere minerali lasciando in pace i suoi dungeon e i suoi alberi.

Il tipo deriva dal nome della classe del generatore, confrontato con un elenco integrato di parole per tipo. Questo interpreta correttamente la maggior parte delle mod: `NetherOreGenerator` è minerali, `SlimeIslandGenerator` è strutture, ma un generatore che prende il nome da qualcosa di generico, come `SimpleGenHandler` di ProjectRed o `DEWorldGenHandler` di Draconic Evolution, risulta `unknown`. `generatorTypeMap` li corregge a mano, un `pattern=type` per riga, dove il pattern è un id di mod o una parte del nome della classe di un generatore:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Le voci mappate vengono controllate prima delle parole integrate, quindi correggono anche un generatore che le parole interpretano nel modo sbagliato. Con `logBlockedGenerators` su `true` ogni generatore viene registrato nel log con il tipo che gli è stato assegnato la prima volta che viene bloccato, mentre `/rdplserver generators` mostra i totali correnti per mod e per tipo.

### Sostituzioni

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Impostazione                             | Tipo                    | Predefinito | Cosa fa                                                                                                                                                                                                              |
| ---------------------------------------- | ----------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | elenco di `block=block` | nessuno     | Blocchi sostituiti nei chunk già esistenti, con un meta facoltativo su entrambi i lati. Ogni chunk viene elaborato una volta sola quando si carica e marcato nei propri dati, così non viene mai elaborato due volte |
| `blockReplacementDimensions`             | elenco di interi        | nessuno     | Le dimensioni a cui si applica. Vuoto significa ogni dimensione                                                                                                                                                      |
| `blockReplacementDimensionsAreBlacklist` | booleano                | `false`     | `true`: la sostituzione salta le dimensioni elencate. `false`: si applica solo ad esse                                                                                                                               |
| `blockReplacementMinHeight`              | intero                  | `0`         | La y più bassa che considera                                                                                                                                                                                         |
| `blockReplacementMaxHeight`              | intero                  | `255`       | La y più alta che considera                                                                                                                                                                                          |
| `blockReplacementKey`                    | stringa                 | `0000`      | Cambiala e ogni chunk passa di nuovo dalla sostituzione                                                                                                                                                              |

`blockReplacements` sostituisce i blocchi nei chunk già esistenti, un `block=block` per riga, con un meta facoltativo su entrambi i lati:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Ogni chunk viene elaborato una volta sola, quando si carica dal disco, e marcato nei dati del chunk stesso così non viene mai elaborato due volte. Un chunk generato per la prima volta viene ripulito al caricamento successivo invece che subito, perché i chunk vicini ci stanno ancora scrivendo mentre si genera. Un chunk sul bordo del terreno esplorato viene ripulito ma non marcato, così viene ripulito di nuovo quando esiste il terreno intorno. `blockReplacementDimensions` e `blockReplacementDimensionsAreBlacklist` scelgono dove, `blockReplacementMinHeight` e `blockReplacementMaxHeight` scelgono la fascia del mondo da considerare, e `blockReplacementKey` è una stringa che cambi per far passare di nuovo ogni chunk dalla sostituzione. Funziona con `retrogen` impostato a `true` o meno, perché un mondo che ha bisogno di una ripulita di solito è uno a cui non vuoi aggiungere nuovi filoni. Sostituisce soltanto blocchi: ciò che una mod ha generato come struttura non si può togliere in questo modo, perché il terreno che ha sostituito non è mai stato registrato.

### Villaggi

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Impostazione                | Tipo                             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------- | -------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | elenco di `original=replacement` | nessuno     | I blocchi con cui sono costruiti i pezzi dei villaggi, applicati dopo che ogni altra mod ha detto la sua. Una coppia può portare una probabilità e una condizione, e allora è una regola; i campi sono nella tabella qui sotto                                                                                                                                                     |
| `villagePieces`             | elenco di nomi di pezzi          | nessuno     | Pezzi di villaggio vanilla indicati uno per riga: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Un lotto di un pack ha il nome del proprio modello, e così i pezzi aggiunti da altre mod                                                                                                                                          |
| `villagePiecesAreBlacklist` | booleano                         | `true`      | `true`: i pezzi elencati sono bloccati. `false`: si generano solo quei pezzi, e una whitelist rimuove sempre e soltanto i pezzi propri di vanilla                                                                                                                                                                                                                                  |
| `villagePlotsLeast`         | intero                           | `0`         | Il minimo di lotti costruiti con cui un villaggio si accontenta, contando case, fattorie e lotti dei pack ma mai strade, torce o il pozzo. Un villaggio che si dispone più piccolo viene rigenerato alcune volte e vince la disposizione più grande. `0` mantiene vanilla                                                                                                          |
| `villagePlotsBackRow`       | booleano                         | `true`      | `true`: una volta cresciuto il villaggio, un secondo passaggio dispone un lotto direttamente dietro ogni lotto che si affaccia su una strada, rivolto verso di essa, con lo stesso sorteggio e lo stesso controllo dello spazio, così l'interno di un isolato tra due strade viene edificato e non lasciato spoglio. `false`: l'interno di un isolato tra due strade resta spoglio |
| `villagePlotsMost`          | intero                           | `0`         | Il massimo che può avere; al massimo smette di crescere del tutto, niente più edifici e niente più strade. `0` mantiene vanilla                                                                                                                                                                                                                                                    |
| `villageTieStreets`         | booleano                         | `true`      | `true`: un quartiere che non riesce a far crescere le sue strade fino al villaggio esistente riceve una strada di raccordo diritta fino alla strada più vicina con cui si allinea. `false`: un quartiere simile viene smantellato                                                                                                                                                  |
| `villageCitySpacing`        | intero, da 0 a 256               | `0`         | `1`, con `terrainAdaptation` a `true`, rende città ogni quartiere del mondo, la città continua. Su 1.12.2 solo `1` cambia qualcosa: `0` e ogni altro numero mantengono i villaggi seminati da `structureSpacing`                                                                                                                                                                   |
| `villageBlockSizes`         | elenco di `size=weight`          | nessuno     | Quanto sono profondi gli isolati tra le vie parallele di una città, estratti a sorte una volta per quartiere a partire dalla posizione della sua piazza. Vuoto, ogni isolato ha la dimensione del lotto più grande fornito dal pack                                                                                                                                                |
| `villageLayout`             | stringa                          | vuoto       | Indica una [mappa della disposizione della città](07-generating-the-world.md#mappe-della-disposizione-delle-città), oppure un elenco ponderato di esse, che dispone il villaggio da un piano stradale disegnato invece di farlo crescere                                                                                                                                           |

I villaggi usano gli stessi elenchi `structure=value` di ogni altra struttura, con il nome `villages`, quindi `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` e `structureBiomesAreBlacklist` li raggiungono tutti. Un elenco `structureBiomes` che non è una blacklist aggiunge anche qualsiasi bioma indicato che l'elenco proprio della struttura non conteneva, quindi i villaggi possono essere mandati sulle montagne; per questo indicali con il nome di registro, perché solo i nomi di registro possono aggiungere. La loro distanza ha un minimo di 9, perché vanilla ne sottrae 8. `villagePieces` appartiene allo stesso gruppo, quindi un unico interruttore copre tutto ciò che riguarda dove vanno i villaggi e di cosa sono costruiti, mentre il gruppo `villages` copre soltanto i lotti che aggiunge un pack.

`villageBlocks` sostituisce i blocchi con cui è costruito un villaggio, come coppie `original=replacement`: `minecraft:cobblestone=mypack:ruby_brick`. Viene applicato dopo che ogni altra mod ha detto la sua, quindi un pack vince sempre, anche contro le mod che cambiano i materiali dei villaggi per bioma. Entrambi i lati accettano un semplice nome di blocco o un nome con stati. Le strade hanno impostazioni separate: `villagePathBlock` e le sue affini.

Una coppia può portare dopo di sé una probabilità e una condizione, scritte come campi separati da virgole, e allora è una regola invece di una semplice sostituzione. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` consuma con il muschio un quinto del pietrisco che posa un villaggio; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` cambia il pavimento solo dove una casa sorge sulla sabbia. I campi dopo la coppia possono essere dati in qualsiasi ordine, e una voce che indica un campo che non sa leggere viene rifiutata per intero invece di essere applicata a metà.

| Campo       | Valore             | Predefinito | Cosa fa                                                             |
| ----------- | ------------------ | ----------- | ------------------------------------------------------------------- |
| probabilità | intero, da 1 a 100 | `100`       | Quanto spesso la regola scatta, su cento                            |
| `at=`       | nome del blocco    | nessuno     | Solo dove questo blocco si trova già nel punto in cui si costruisce |
| `under=`    | nome del blocco    | nessuno     | Solo dove questo blocco si trova direttamente sotto il punto        |

Una coppia semplice viene risolta nel momento in cui un pezzo chiede al gioco di cosa dovrebbe costruire, quindi cambia tutte le pareti di quel blocco in una volta. Una regola viene valutata dove il blocco viene effettivamente posato, un punto alla volta, ed è questo che dà un senso a una probabilità e a una condizione; vede il blocco così come sta per essere piazzato, dopo che qualsiasi coppia semplice ha detto la sua. I punti su cui cade una probabilità si calcolano dal seed del mondo e dal punto stesso, quindi lo stesso mondo consuma sempre gli stessi blocchi, per quante volte venga generato.

Le strade non seguono mai le regole, così le pendenze, i ponti e i disegni degli incroci leggono ancora la strada che hanno posato. Un lotto da modello posa il proprio file `.nbt` invece di costruire alla maniera del gioco, quindi le regole non arrivano al suo interno; i suoi blocchi sono quelli del file. Le coppie semplici e le regole funzionano sia con `terrainAdaptation` a `true` che senza.

`villagePieces` indica i pezzi di villaggio vanilla, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` e `field2`, e `villagePiecesAreBlacklist` decide la direzione, così puoi eliminare i campi di grano di vanilla e lasciare le case, oppure elencare soltanto i pezzi che vuoi. Un lotto di un pack ha il nome del proprio modello: il nome completo, `mypack:big_house`, oppure solo `big_house`, oppure il nome del lotto stesso, se preferisci. Così un pack può fornire dieci lotti e un modello di mondo può eliminarne uno senza toccare gli altri nove. Lo stesso vale per i pezzi aggiunti da altre mod, tra cui le case di Tektopia o i lotti di Recurrent Complex: una whitelist rimuove sempre e soltanto i pezzi propri di vanilla, quindi elencare quelli vanilla che vuoi non cancella di nascosto quelli di qualcun altro. Per eliminare un pezzo di una mod, usa una blacklist e indicalo per nome, `tekhouse2` e simili.

`villagePlotsLeast` e `villagePlotsMost` fissano i limiti di quanti lotti compongono un villaggio, contando case, fattorie e lotti dei pack, mai strade, torce o il pozzo. Un villaggio che si dispone sotto il minimo viene rigenerato più grande, con alcuni tentativi, e vince la disposizione più grande, quindi un terreno angusto può comunque non raggiungere la richiesta. Al massimo il villaggio smette di crescere del tutto: niente più edifici e niente più strade. `0` a uno dei due estremi mantiene lì il comportamento di vanilla.

`villageTieStreets`, `true` se non impostato, posa una via di collegamento per un quartiere che non riesce a estendere le sue vie fino al villaggio esistente: una via dritta a tutta larghezza da una delle estremità delle vie del quartiere fino alla via esistente più vicina con cui si allinea, quando quella linea è più lunga della larghezza di una strada, non più lunga di 112 file, libera da ogni pezzo, non accanto a una via parallela, non attraverso un tunnel e abbastanza piana da camminarci. Senza di essa un quartiere simile viene smontato, ed è ciò che tiene una città su terreno accidentato alla sua piazza e a quattro vie; con essa il quartiere si collega e continua a crescere. Una città su terreno pianeggiante ha raramente bisogno di questa impostazione, e per impostazione predefinita è `true` perché un pack che chiede una grande città ne ottenga una; impostala a `false` per tenere piccola una città su terreno accidentato.

`villageBlockSizes` imposta quanto sono profondi gli isolati tra le vie parallele di una città, come voci `size=weight` con peso: `32=3` e `64=1` dispongono tre quartieri su quattro con isolati profondi 32 e gli altri con isolati da 64. Ogni quartiere tira la propria dimensione una volta dalla posizione della sua piazza, quindi lo stesso mondo ottiene sempre la stessa miscela. Le sue vie diramano vie laterali lungo la loro lunghezza ogni due isolati più la larghezza di una strada, quindi un quartiere da 16 è una griglia fine e uno da 64 una griglia grossolana, e due vie parallele mantengono tra loro quel numero di blocchi più quelli del quartiere vicino, così un quartiere da 32 accanto a uno da 64 lascia 96 blocchi tra le due. Lungo le vie di un quartiere si costruiscono solo i lotti che stanno nella profondità, e tra quelli che ci stanno la probabilità di un lotto è il suo peso moltiplicato per la sua larghezza, quindi gli isolati profondi favoriscono gli edifici che li riempiono e un lotto largo 64 non dà mai su un isolato profondo 32. La lunghezza delle vie e la distanza tra le piazze seguono ancora il lotto più grande fornito dal pack, ed è ciò che permette a ogni quartiere di raggiungere la città. Vuoto, ogni isolato ha la dimensione di quel lotto più grande e le vie si diramano solo alle loro estremità, come prima.

`villageLayout` indica una [mappa della disposizione della città](07-generating-the-world.md#mappe-della-disposizione-delle-città) che dispone il villaggio da un piano stradale disegnato invece di farlo crescere; vuoto, cresce come al solito. Un elenco ponderato come `mypack:downtown=3,mypack:harbor` sceglie una mappa per villaggio: una voce senza peso ne pesa 1, estratta dalla posizione del villaggio e dal seed del mondo, così lo stesso mondo assegna sempre la stessa mappa allo stesso posto.

#### Strade dei villaggi

*villaggi*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Tutto ciò che segue funziona solo con `terrainAdaptation` a `true`. Ognuna di queste impostazioni è vuota o zero per impostazione predefinita, il che lascia le strade di vanilla esattamente come erano.

**Miscele di blocchi.** Alcune impostazioni di blocco accettano una miscela invece di un solo blocco: blocchi separati da virgole, ciascuno seguito da uno spazio e da un peso, come in `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Un blocco senza peso conta una volta. Ogni blocco posato tira la miscela dal seed del mondo e dal proprio punto, quindi lo stesso mondo costruisce sempre lo stesso disegno. Le impostazioni che accettano una miscela sono `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` e `villageSewerMossBlock`. Ogni altra impostazione di blocco usa ovunque il primo blocco di una miscela.

| Impostazione                 | Tipo                     | Predefinito         | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | ------------------------ | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | blocco                   | vuoto               | Il fondo stradale. Vuoto mantiene il blocco che userebbe il bioma: arenaria sulla sabbia, argilla indurita sulla mesa, sentiero d'erba sulla terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathVergeBlock`      | blocco                   | vuoto               | Il blocco con cui si riempie il terreno accanto a una strada e sotto un lotto dove il villaggio deve creare terra. Vuoto segue il terreno, posando il riempimento proprio del bioma con l'erba sopra dove sarebbe terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathVergeWaterBlock` | blocco                   | `minecraft:planks`  | In cosa diventa quel riempimento dove si trova sopra l'acqua, così un bordo spinto su un lago non è una colonna di terra. Riveste anche un gradino di pietra rimasto sull'acqua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathCenterBlock`     | blocco                   | vuoto               | Una linea centrale al centro della strada. Vuoto non ne disegna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathCenterDash`      | numero                   | `0`                 | Tratteggia quella linea: N blocchi di linea, poi uno di strada. Ancorato alle coordinate del mondo, così i tratti di un pezzo di strada continuano nel successivo. `0` la lascia continua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLineBlock`       | blocco                   | vuoto               | Linee di margine tra strada e marciapiede. Vuoto non ne disegna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathSidewalkBlock`   | blocco                   | vuoto               | Marciapiedi, posati a livello con la strada all'esterno delle linee di margine. Vuoto non ne posa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathSidewalkWidth`   | numero                   | `2`                 | Quanto è largo ogni marciapiede, una volta impostato `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathExtraWidth`      | numero                   | `0`                 | Blocchi di strada in più per lato oltre i 3 di vanilla. Allarga i pezzi di strada stessi, così le case restano arretrate rispetto a una via larga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathMinimumWidth`    | numero                   | `0`                 | La strada più stretta che vale la pena posare. Un segmento che non riesce a contenere la sua rifinitura completa si riduce a un vicolo nudo largo 3; sotto questa larghezza non viene posato affatto e il villaggio si dispone attorno ad esso. `0` non rifiuta mai                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathAlleyBlock`      | blocco                   | vuoto               | Il fondo di un vicolo, una strada troppo stretta per contenere linee e marciapiedi. Un vicolo passa tra i marciapiedi delle vie che incontra e non ne ha di propri, e dove incontra una via non viene dipinto alcun attraversamento. Vuoto posa i vicoli con il blocco della strada                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathAlleyChance`     | numero                   | `0`                 | La probabilità in percentuale che una strada sia posata come vicolo invece di allargarsi a via completa. `0` posa un vicolo solo dove una via completa non ci sta, il che in pratica accade solo nel primo quartiere, affollato. Alzarla cambia quali strade vengono posate e quindi rimodella l'intero grafo stradale; misurato a 50 ha causato sette incroci divisi in più, quindi alzala e controlla il risultato                                                                                                                                                                                                                                                                                                                    |
| `villagePathFlatRun`         | numero                   | `6`                 | Quanti blocchi una strada mantiene la stessa altezza prima di fare un gradino. Ancorato alle coordinate del mondo così i pezzi vicini concordano. `0` fa un gradino a ogni blocco, come le pendenze di vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathIntersects`      | elenco                   | nessuno             | Disegni dipinti agli incroci, indicati dalla chiave di registro da `<namespace>/pathintersects/` di un pack. Una voce dipinge ogni incrocio allo stesso modo; più voci vengono scelte per incrocio in base al peso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathDeadEnds`        | elenco                   | nessuno             | Come si chiude una strada che finisce in un vicolo cieco, quando non ha sviluppato un cul-de-sac, elencato qui sotto. Una voce chiude ogni vicolo cieco allo stesso modo; più voci ne tirano una per estremità dal seed del mondo. Vuoto lascia aperti i vicoli ciechi                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampBlock`       | blocco o blocco con dati | `minecraft:fence`   | Il blocco con cui è costruito un lampione lungo una strada, impilato sul cordolo. Vuoto non erige lampioni                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathLampHeight`      | numero                   | `3`                 | Quanti blocchi è alto il palo prima della testa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampTopBlock`    | blocco o blocco con dati | `minecraft:wool:15` | La testa in cima al palo. Vuoto la lascia nuda                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLampSideBlock`   | blocco o blocco con dati | `minecraft:torch`   | La luce appesa su ciascun lato della testa, rivolta verso l'esterno. Vuoto non ne appende                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathLampStructure`   | testo                    | vuoto               | Un file di struttura posato come intero lampione invece di impilare i tre blocchi del lampione, indicato come `mypack:street_lamp` e letto dalla cartella `structures` di quel pack. Viene centrato sul punto del lampione con il suo strato più basso sul cordolo, e i blocchi che posa sono protetti perché nient'altro li sovrascriva. Vuoto impila i blocchi                                                                                                                                                                                                                                                                                                                                                                        |
| `villageWellStructure`       | elenco                   | nessuno             | File di struttura posati come ornamento centrale della piazza al posto del pozzo, come voci `name=weight` con peso, ad esempio `mypack:plaza_spire=3`, letti dalla cartella `structures` di quel pack ed estratti a sorte una volta per pozzo dalla sua posizione, così lo stesso pozzo ottiene sempre la stessa. Una voce `empty=weight` mantiene il pozzo per quella quota. Quella scelta viene centrata sull'area del pozzo di sei per sei con il suo strato più basso sul pavimento della piazza, quel pavimento viene lastricato sotto di essa e i blocchi che posa sono protetti, così la rifinitura della piazza li lascia stare. Una struttura più larga si allarga sull'anello della piazza. Senza voci si costruisce il pozzo |

Una strada si rifinisce dal centro verso l'esterno: linea centrale, poi strada, poi linee di margine, poi marciapiedi. Le larghezze che non ci stanno ripiegano invece di debordare, così un segmento stretto perde senza clamore il marciapiede prima di perdere la strada.

`villagePathBlock` e le sue affini hanno la precedenza su `villageBlocks`. Un blocco stradale indicato viene usato così com'è, mentre la mappa tocca solo ciò che la strada avrebbe altrimenti scelto da sé. Lasciale vuote e decide la mappa, ed è così che un pack mantiene la superficie fedele al bioma e la ricolora comunque.

**I blocchi dei lampioni portano dati.** I tre blocchi del lampione accettano un nome semplice, un nome con metadati, oppure un nome con dati dell'entità blocco tra parentesi graffe, `minecraft:skull:1{SkullType:3}`. Le graffe vengono lette come NBT e applicate all'entità blocco dopo che il blocco è stato posato, ed è così che un lampione di un'altra mod mantiene le impostazioni di cui ha bisogno. Un NBT errato viene segnalato e ignorato invece di impedire la costruzione del lampione.

**Vicoli ciechi.** Una strada che finisce in un vicolo cieco senza sviluppare un cul-de-sac viene chiusa da `villagePathDeadEnds`, con uno stile tirato per estremità dal seed del mondo. Uno stile il cui blocco non è impostato esce dal tiro, quindi `barrier` non chiude nulla finché `villagePathBridgeBarrierBlock` non indica un blocco, e l'estremità di un vicolo non prende mai `sidewalk`.

| Valore     | Cosa fa                                                                             |
| ---------- | ----------------------------------------------------------------------------------- |
| `sidewalk` | Lastrica la fila finale con il blocco del marciapiede                               |
| `barrier`  | Posa il blocco barriera lungo la fila finale, alto `villagePathBridgeBarrierHeight` |

**Disegni degli incroci.** `villagePathIntersects` indica file forniti da un pack, ciascuno una piccola immagine di cosa dipingere dove due strade si incontrano, disegnata come righe di singoli caratteri, un carattere per blocco.

`<namespace>/pathintersects/*.json`

Il percorso del file è la chiave di registro del disegno, che `villagePathIntersects` poi indica.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Chiave   | Valore                                   | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                                         |
| -------- | ---------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | stringa                                  | il nome del file | Il nome usato nel log                                                                                                                                                                                                                                                                                           |
| `weight` | intero, da 1 in su                       | `1`              | Quota di incroci che questo disegno si aggiudica quando ne sono elencati più d'uno                                                                                                                                                                                                                              |
| `legend` | oggetto JSON da un carattere a un blocco | nessuno          | I caratteri che le righe possono usare oltre ai ruoli qui sotto. Un carattere che è già un ruolo viene rifiutato con una riga nel log                                                                                                                                                                           |
| `mouth`  | elenco di stringhe                       | nessuno          | Righe dipinte su ogni accesso, fuori dalla strada che attraversa. La prima riga è quella più vicina all'incrocio e le altre procedono verso l'esterno. I caratteri corrono attraverso la strada e si ripetono dove una riga è più corta della larghezza della strada                                            |
| `corner` | elenco di stringhe                       | nessuno          | Righe dipinte all'interno dell'incrocio stesso. La prima riga è quella più vicina al bordo della strada che attraversa e, all'interno di una riga, il primo carattere è quello più vicino al bordo della strada stessa, procedendo verso l'interno. Una cella che l'immagine non raggiunge viene lasciata com'è |

Cinque caratteri sono ruoli e non blocchi, quindi seguono qualunque rifinitura abbia già la strada: `r` è il fondo stradale, `l` la linea di margine, `s` il marciapiede, `.` lascia il blocco esattamente com'era, e `c` è riservato e dipinge il fondo stradale. Un ruolo il cui blocco il pack non ha mai impostato ripiega sul fondo stradale, e qualsiasi altro carattere viene cercato nella `legend`, ripiegando anch'esso sul fondo stradale.

Quale disegno riceve un incrocio si calcola dal seed del mondo e dalla posizione dell'incrocio stesso, quindi lo stesso mondo dipinge sempre gli stessi incroci. Un disegno viene dipinto solo dove si incontrano tre o più vie, a un incrocio o alla piazza di un pozzo; due vie che si incontrano risultano un semplice gomito.

#### Ponti e moli dei villaggi

*villaggi*

| Impostazione                     | Tipo   | Predefinito                                | Cosa fa                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------------- | ------ | ------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | blocco | vuoto                                      | La superficie stessa dove il terreno è roccia nuda, e i piloni e le gambe sotto una strada sull'acqua. Vuoto mantiene la ghiaia di vanilla, arenaria nei villaggi del deserto                                                                                                                                                                               |
| `villagePathBridgeBlock`         | blocco | vuoto                                      | Con cosa una strada attraversa l'acqua. Vuoto mantiene le assi di vanilla                                                                                                                                                                                                                                                                                   |
| `villagePathBridgeBarrierBlock`  | blocco | vuoto                                      | Barriere impilate lungo entrambi i bordi dell'impalcato di un ponte. Vuoto non ne costruisce                                                                                                                                                                                                                                                                |
| `villagePathBridgeBarrierHeight` | numero | `1`                                        | Quanti blocchi sono alte quelle barriere                                                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeSidewalkBlock` | blocco | vuoto                                      | Riveste il marciapiede dove una strada attraversa l'acqua. Vuoto porta sopra l'acqua il normale blocco del marciapiede                                                                                                                                                                                                                                      |
| `villagePathBridgeDrop`          | numero | `0`                                        | Di quanto la quota di una strada deve stare al di sopra del terreno prima che il vuoto sotto di essa venga coperto da un ponte invece di essere riempito di terra. `0` mantiene le strade sul terreno: attraversano con ponti solo l'acqua e nient'altro. `3` è la regola che segue un viadotto ferroviario. Questo sposta la quota, non solo la rifinitura |
| `villagePathBridgeFrameBlock`    | blocco | vuoto                                      | Un telaio sopraelevato su un ponte lungo: un montante su ciascun lato dell'impalcato e una trave in cima. Ogni telaio porta un pilone fino al terreno sotto l'impalcato, e sulla fila in cui sorge non si innalza alcun lampione. Vuoto non ne costruisce                                                                                                   |
| `villagePathBridgeFrameTopBlock` | blocco | vuoto                                      | La trave in cima a quel telaio. Vuoto usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                     |
| `villagePathBridgeFrameHeight`   | numero | `4`                                        | Quanti blocchi di altezza libera lascia il telaio sopra l'impalcato, con la trave un blocco sopra                                                                                                                                                                                                                                                           |
| `villagePathBridgeFrameRun`      | numero | `24`                                       | A quante file di distanza stanno i telai quando un ponte è abbastanza lungo da averne diversi                                                                                                                                                                                                                                                               |
| `villagePathBridgeFrameLeast`    | numero | `24`                                       | Il tratto di ponte più corto che riceve un telaio. Un ponte più corto resta semplice                                                                                                                                                                                                                                                                        |
| `villagePathPiers`               | elenco | nessuno                                    | Stili di molo per una strada che finisce nel nulla sull'acqua, elencati qui sotto. La coda sul ponte diventa un molo; con più voci se ne tira uno stile per molo. Vuoto lascia un simile ponte un semplice ponte                                                                                                                                            |
| `villagePathPierCargo`           | elenco | nessuno                                    | Il carico posato lungo l'interno delle ringhiere di un molo, come voci con peso elencate qui sotto. Una fila su due di ogni molo tira l'elenco su ciascun lato, quindi i pesi decidono quanto sembra affollato un molo. Vuoto lascia i moli spogli                                                                                                          |
| `villagePathPierLoot`            | testo  | `resourcedatapackloader:chests/pier_cargo` | La loot table da cui viene riempito il carico dotato di inventario, tirata la prima volta che viene aperto. Vuoto lascia vuoto quel carico                                                                                                                                                                                                                  |

**Un impalcato a quota costante.** Ogni ponte giace a un'unica altezza da un capo all'altro, comunque stiano le sue due rive; la strada da entrambi i lati sale o scende per raggiungerlo.

**Un dislivello all'asciutto.** Una strada riempie di terra un avvallamento e fa ponti solo sull'acqua, a meno che `villagePathBridgeDrop` non indichi un'altezza: una fila la cui quota sta a più di quei blocchi dal terreno viene allora coperta con un impalcato su gambe, come un viadotto ferroviario attraversa un burrone. Cambia la quota e non la rifinitura, quindi un villaggio disposto con questa impostazione non corrisponde a uno disposto senza.

**Telai sopraelevati.** Un tratto di ponte di `villagePathBridgeFrameLeast` file o più porta telai sopra l'impalcato una volta che `villagePathBridgeFrameBlock` indica un blocco: un montante per lato e una trave in cima, con `villagePathBridgeFrameHeight` blocchi di altezza libera sotto di essa. Su un ponte lungo ne sorgono diversi, a `villagePathBridgeFrameRun` file di distanza e disposti simmetricamente rispetto al centro del tratto, così lo stesso ponte porta sempre gli stessi telai. Una fila in cui un'altra strada attraversa il ponte resta aperta, e un molo non porta alcun telaio: un pontile non è un ponte.

**Moli.** Una strada che si spinge sull'acqua e finisce nel nulla diventa un molo invece di un ponte verso il nulla, una volta che `villagePathPiers` indica almeno uno stile. Con più voci se ne tira uno stile per molo, dal seed del mondo e dall'estremità del molo, così lo stesso mondo costruisce sempre lo stesso molo. Ogni molo poggia su pali del blocco di supporto, piantati fino al fondale su entrambi i bordi dell'impalcato ogni quattro file, qualunque sia il suo stile. L'impalcato è il blocco del ponte, le ringhiere e i montanti sono il blocco barriera e i pali sono il blocco di supporto.

| Valore      | Cosa fa                                                                                                                            |
| ----------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `railed`    | Mantiene l'impalcato completo, semplice, senza linee né fascia di marciapiede, e chiude l'estremità lontana con il blocco barriera |
| `pilings`   | Apre le barriere laterali in montanti ogni quattro file, sopra quegli stessi supporti                                              |
| `boardwalk` | Restringe l'impalcato alla larghezza centrale della strada                                                                         |

**Carico del molo.** `villagePathPierCargo` posa un carico su un molo. Una fila su due tira l'elenco una volta per lato, una colonna all'interno delle ringhiere, il che lascia libero il centro dell'impalcato per camminare, non affolla mai l'ultima fila con la ringhiera e impedisce che due carichi stiano mai affiancati, dato che due bauli posati a contatto si unirebbero in un baule doppio. Una pila viene posata solo dove ci stanno tutti i suoi blocchi, e indicare lo stesso blocco due volte a altezze diverse è il modo per ottenere sul molo pile di dimensioni miste.

| Valore                      | Cosa fa                                                             |
| --------------------------- | ------------------------------------------------------------------- |
| `<block>=<weight>`          | Un blocco e la sua quota dei punti, posato alto uno                 |
| `<block>=<weight>,<height>` | Lo stesso, impilato per quel numero di blocchi in altezza, da 1 a 8 |
| `empty=<weight>`            | La quota di impalcato lasciata libera                               |

Un blocco che porta un inventario di bottino, un baule tra questi, viene riempito da `villagePathPierLoot`, tirato la prima volta che un giocatore lo apre, come un baule vanilla. La tabella integrata è un recupero marino facile da raccogliere. Un pack la sostituisce fornendo il proprio `loot_tables/chests/pier_cargo.json` sotto il namespace `resourcedatapackloader`, oppure indicando una tabella propria.

#### Tunnel dei villaggi

*villaggi*

| Impostazione                  | Tipo   | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------------------- | ------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | blocco | vuoto       | Riveste una strada dove perfora una collina invece di tagliarla a cielo aperto: le pareti ai lati dello scavo e il tetto sopra. Vuoto non scava tunnel, e la strada taglia la collina come prima                                                                                                                                                                                   |
| `villagePathTunnelDepth`      | numero | `10`        | Quanto terreno deve stare sopra il fondo della strada prima che un tratto venga perforato invece che tagliato. Un rilievo sepolto a quella profondità per dodici file o più viene mantenuto in piano e perforato, con gli accessi meno profondi tagliati a cielo aperto; un dosso più corto viene tagliato come prima. Conta solo quando `villagePathTunnelBlock` indica un blocco |
| `villagePathTunnelLightBlock` | blocco | vuoto       | Una luce incassata nel tetto del tunnel lungo la sua linea centrale. Vuoto non illumina                                                                                                                                                                                                                                                                                            |
| `villagePathTunnelLightRun`   | numero | `8`         | A quanti blocchi di distanza stanno quelle luci. Ancorato alle coordinate del mondo, così le luci di un pezzo di strada continuano nel successivo; un tunnel troppo corto per raggiungere uno di quei punti viene illuminato una volta, al centro                                                                                                                                  |

**Tunnel.** Senza un blocco per il tunnel, una strada che incontra una collina la sale, di un blocco a fila al massimo, e non taglia più di due blocchi in profondità in un breve rilievo. Una volta che `villagePathTunnelBlock` indica un blocco, un rilievo che sta `villagePathTunnelDepth` o più sopra la strada per almeno dodici file viene perforato: la strada mantiene la quota del lato più alto per tutto il rilievo, ogni fila con tanto terreno sopra riceve uno scavo alto quattro blocchi con il blocco di rivestimento per pareti e tetto, e le file meno profonde prima degli imbocchi vengono tagliate a cielo aperto come accesso. Anche una strada che incontra la parete di una montagna, e non una collina che può scavalcare, non viene salita: mantiene la quota con cui arriva e cerca l'altro lato, fino a 98 file oltre il punto in cui sarebbe finito il pezzo. Se lo trova entro quella portata, con il terreno in mezzo libero da altri pezzi, il pezzo viene allungato per uscire all'imbocco opposto, così un tunnel attraversa sempre. Se non lo trova, la strada si ferma ai piedi della montagna e non vi entra mai. L'intera via passa attraverso, corsie, linee e marciapiedi compresi, illuminata dal tetto da `villagePathTunnelLightBlock` ogni `villagePathTunnelLightRun` blocchi, mentre lampioni e decorazioni del bordo si fermano agli imbocchi. Un incrocio non viene mai perforato, quindi una via trasversale incontra sempre la strada all'aperto. Nessun lotto viene posizionato lungo un tratto che la strada perforerà e nessuna via si dirama da esso, quindi una casa non dà mai su un tunnel e nessun incrocio viene ricavato in uno; un quartiere che non trova spazio per i suoi lotti altrove dispone lì meno vie.

#### Fogne dei villaggi

*villaggi*

| Impostazione               | Tipo            | Predefinito       | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------- | --------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSewerBlock`        | nome del blocco | nessuno           | Il blocco con cui è rivestita una fogna sotto le vie e i vicoli di un villaggio: pavimento, due pareti e tetto. Vuoto non scava fogne                                                                                                                                                                                                                                                                                    |
| `villageSewerDepth`        | numero          | `8`               | Quanto sotto la superficie della via sta il pavimento della fogna. La fogna segue la via sotto cui corre, quindi una via in salita porta una fogna in salita                                                                                                                                                                                                                                                             |
| `villageSewerHeight`       | numero          | `3`               | Quanti blocchi di altezza libera stanno sopra il passaggio                                                                                                                                                                                                                                                                                                                                                               |
| `villageSewerWidth`        | numero          | `5`               | Quanto è larga la fogna, contata in trasversale comprese le due pareti. Un numero pari viene arrotondato per eccesso così il canale mantiene il centro                                                                                                                                                                                                                                                                   |
| `villageSewerWaterBlock`   | nome del blocco | `minecraft:water` | Cosa riempie il canale al centro. Vuoto lascia il canale asciutto                                                                                                                                                                                                                                                                                                                                                        |
| `villageSewerWalkBlock`    | nome del blocco | nessuno           | Con cosa sono rivestiti i passaggi ai lati del canale. Vuoto cammina sul blocco di rivestimento                                                                                                                                                                                                                                                                                                                          |
| `villageSewerLightBlock`   | nome del blocco | nessuno           | Il blocco incassato nel tetto sopra il canale come luce. Vuoto non illumina                                                                                                                                                                                                                                                                                                                                              |
| `villageSewerLightRun`     | numero          | `8`               | A quanti blocchi di distanza stanno quelle luci. Ancorato alle coordinate del mondo, così le luci di un pezzo di strada continuano nel successivo                                                                                                                                                                                                                                                                        |
| `villageSewerLadderBlock`  | nome del blocco | nessuno           | Il blocco con cui si scala il pozzo di un tombino, posato lungo il pozzo dalla via al passaggio della fogna. Vuoto lascia il pozzo aperto                                                                                                                                                                                                                                                                                |
| `villageSewerCoverBlock`   | nome del blocco | nessuno           | Il blocco che copre un tombino, posato a filo in una via est-ovest dove una via o un vicolo la incontra, e sulla piazza dove quella via attraversa l'anello della fogna. Una botola di legno è la scelta abituale: una di ferro riceve un segnale di redstone e nessun giocatore può aprirla a mano, il che chiude loro la fogna. Vuoto lascia aperta la bocca del pozzo                                                 |
| `villageSewerMossBlock`    | nome del blocco | nessuno           | Un secondo blocco mescolato qua e là nel rivestimento, ad esempio pietra muschiosa tra pietra normale. Vuoto riveste la fogna con un unico blocco ovunque                                                                                                                                                                                                                                                                |
| `villageSewerMossChance`   | da 0 a 100      | `25`              | Che percentuale dei blocchi di rivestimento risulta di quel secondo blocco. Tirato per posizione di blocco dal seed del mondo, quindi la stessa fogna risulta sempre uguale                                                                                                                                                                                                                                              |
| `villageSewerVineBlock`    | nome del blocco | nessuno           | Un blocco appeso qua e là all'interno delle pareti della fogna, ad esempio rampicanti. Si aggrappa a qualunque parete abbia contro. Vuoto non appende nulla                                                                                                                                                                                                                                                              |
| `villageSewerVineChance`   | da 0 a 100      | `20`              | Che percentuale delle celle accanto a una parete lo porta. Tirato per posizione di blocco dal seed del mondo, quindi la stessa fogna ha sempre gli stessi rampicanti                                                                                                                                                                                                                                                     |
| `villageSewerWellEntrance` | booleano        | `true`            | `true`: un anello di fogna sotto l'anello della piazza attorno al pozzo, con la fogna di ogni strada che lo attraversa, e un tombino sulla piazza che scende sull'anello da ogni lato in cui lo attraversa una strada est-ovest, così le fogne sono un unico sistema collegato con un accesso al centro della città. `false`: la fogna di ogni strada termina al pozzo e la piazza non ha alcun passaggio verso il basso |

**Fogne.** Indicare `villageSewerBlock` scava una fogna sotto ogni via e vicolo, a `villageSewerDepth` blocchi sotto la superficie della via stessa. Non è una rete a sé: segue le strade, quindi dovunque vadano le vie va la fogna, gira dove girano loro, sale dove salgono loro, e due fogne si incontrano sotto un incrocio perché le vie sopra di loro si incontrano; dove una via o un vicolo finisce contro un'altra strada, la sua fogna prosegue sotto quella strada per unirsi all'altra. Il bulbo di un cul-de-sac e una fila portata su un ponte non ne hanno. La sezione è un pavimento rivestito, un canale al centro riempito con `villageSewerWaterBlock`, un passaggio per lato rivestito con `villageSewerWalkBlock`, `villageSewerHeight` blocchi di altezza libera e un tetto rivestito, largo `villageSewerWidth` in trasversale comprese le due pareti. `villageSewerLightBlock` incassa una luce nel tetto sopra il canale ogni `villageSewerLightRun` blocchi. Una fogna non sale mai tanto da disturbare la via sopra di essa, e un tratto senza spazio tra la strada e il fondo del mondo viene saltato invece di essere compresso.

#### Ferrovie dei villaggi

*villaggi*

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
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

Una linea ferroviaria è un tratto dritto di binario che attraversa l'intero villaggio su un asse e prosegue oltre l'ultimo pezzo a entrambe le estremità. Viene posata prima della prima via, così la città cresce attorno ad essa: nessuna casa sorge sulla linea, una via può solo attraversarla dritta e nulla si dirama da essa. Come le strade, richiede `terrainAdaptation`. `villageRailLines` è `0` per impostazione predefinita, il che non ne posa nessuna e lascia un villaggio esattamente com'era.

| Impostazione                     | Tipo                | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLines`               | numero              | `0`         | Quante linee attraversano ogni villaggio. `0` non ne posa                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageRailSpacing`             | numero              | `48`        | Il minimo di blocchi di terreno libero tra la massicciata di una linea e quella successiva dello stesso villaggio. `1` le posa a un blocco di distanza, ed è così che un pack costruisce uno scalo di linee parallele                                                                                                                                                                                                                                              |
| `villageRailDirection`           | testo               | `any`       | In che direzione corrono le linee: `ew` da est a ovest, `ns` da nord a sud, `any` la tira per villaggio. `e`, `w`, `n` e `s` si leggono allo stesso modo                                                                                                                                                                                                                                                                                                           |
| `villageRailWidth`               | numero              | `3`         | La larghezza minima della massicciata. `3` porta un binario al centro e `5` ne porta due; una massicciata a cui si chiedono più binari di quanti ne stiano si allarga per contenerli                                                                                                                                                                                                                                                                               |
| `villageRailTracks`              | numero              | `0`         | Quanti binari porta un'unica massicciata, affiancati e a distanza di `villageRailTrackGap`. **La massicciata si allarga per contenerli tutti**, quindi tre binari condividono una massicciata invece di diventare tre linee. `0` posa un binario su una massicciata più stretta di cinque e due su una più larga                                                                                                                                                   |
| `villageRailTrackGap`            | numero              | `2`         | A quanti blocchi di distanza stanno i binari su una massicciata, da centro a centro. `2`, il minimo consentito, lascia un blocco di massicciata tra loro, ed è ciò che impedisce che curvino l'uno nell'altro come fanno le rotaie a contatto                                                                                                                                                                                                                      |
| `villageRailBlock`               | blocco              | vuoto       | Il binario. Vuoto posa le rotaie vanilla, su cui corrono i vagonetti; qualsiasi altro blocco viene posato così com'è                                                                                                                                                                                                                                                                                                                                               |
| `villageRailTrackSeat`           | `auto`, `on` o `in` | `auto`      | Dove poggia il binario. `auto` posa un blocco rotaia sulla massicciata e incassa a filo nella superficie della massicciata qualsiasi altro blocco; `on` lo posa sempre sulla massicciata; `in` lo incassa sempre nella massicciata. Un binario incassato nella massicciata è il modo in cui un pack posa un aspetto da rotaia con blocchi di ferro o lastre invece che con rotaie da vagonetto, e un passaggio a livello scorre allora a filo nella pavimentazione |
| `villageRailBedBlock`            | blocco              | vuoto       | La massicciata sotto il binario. Vuoto posa ghiaia                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageRailTieBlock`            | blocco              | vuoto       | La traversina posata attraverso la massicciata ogni `villageRailTieRun` file. Vuoto posa assi                                                                                                                                                                                                                                                                                                                                                                      |
| `villageRailTieRun`              | numero              | `2`         | A quante file di distanza stanno le traversine                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageRailShoulderBlock`       | blocco              | vuoto       | Riveste le colonne più esterne della massicciata, un sentiero di manutenzione accanto al binario e la risposta della ferrovia al marciapiede stradale. Vuoto non ne posa                                                                                                                                                                                                                                                                                           |
| `villageRailShoulderWidth`       | numero              | `1`         | Quante colonne è larga quella fascia laterale per ciascun lato, aggiunte all'esterno di `villageRailWidth`                                                                                                                                                                                                                                                                                                                                                         |
| `villageRailPowerBlock`          | blocco              | vuoto       | Il binario alimentato inserito nella linea ogni `villageRailPowerRun` file. Vuoto usa una rotaia alimentata vanilla; un blocco che non è una rotaia viene semplicemente posato lì                                                                                                                                                                                                                                                                                  |
| `villageRailPowerBase`           | blocco              | vuoto       | Ciò che sta sotto un binario alimentato per alimentarlo. Vuoto usa un blocco di redstone                                                                                                                                                                                                                                                                                                                                                                           |
| `villageRailPowerRun`            | numero              | `0`         | Ogni tot file una rotaia alimentata su un blocco di redstone viene inserita in un binario di rotaie vanilla, così un vagonetto continua a rotolare. `0` non ne alimenta nessuna, e qualsiasi binario diverso dalle rotaie vanilla la ignora                                                                                                                                                                                                                        |
| `villageRailSupportBlock`        | blocco              | vuoto       | I montanti sotto un viadotto. Vuoto usa tronchi                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageRailDeckBlock`           | blocco              | vuoto       | L'impalcato su cui un viadotto porta la massicciata. Vuoto usa assi                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageRailBarrierBlock`        | blocco              | vuoto       | Barriere lungo entrambi i bordi dell'impalcato di un viadotto. Vuoto non ne posa                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailBridgeFrameBlock`    | blocco              | vuoto       | Un telaio sopraelevato su un viadotto lungo: un montante su ciascun lato dell'impalcato e una trave in cima. Ogni fila che ne porta uno porta anche i suoi montanti di sostegno fino alla massicciata. Vuoto non ne costruisce                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameTopBlock` | blocco              | vuoto       | La trave in cima a quel telaio. Vuoto usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameHeight`   | numero              | `4`         | Quanti blocchi di altezza libera lascia il telaio sopra l'impalcato, con la trave un blocco sopra                                                                                                                                                                                                                                                                                                                                                                  |
| `villageRailBridgeFrameRun`      | numero              | `24`        | A quante file di distanza stanno i telai quando un viadotto è abbastanza lungo da averne diversi                                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailBridgeFrameLeast`    | numero              | `24`        | Il viadotto più corto che riceve un telaio. Un viadotto più corto resta semplice                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailTunnelBlock`         | blocco              | vuoto       | Riveste le pareti e il tetto dove la linea perfora una collina. Vuoto non scava tunnel e taglia ogni collina a cielo aperto                                                                                                                                                                                                                                                                                                                                        |
| `villageRailTunnelDepth`         | numero              | `6`         | Quanto terreno deve stare sopra la massicciata prima che un tratto venga perforato invece che tagliato. Richiede `villageRailTunnelBlock`                                                                                                                                                                                                                                                                                                                          |
| `villageRailTunnelLightBlock`    | blocco              | vuoto       | Una luce incassata nel tetto di un tunnel ferroviario lungo la sua linea centrale. Vuoto non illumina                                                                                                                                                                                                                                                                                                                                                              |
| `villageRailTunnelLightRun`      | numero              | `8`         | A quanti blocchi di distanza stanno le luci del tunnel, ancorate alle coordinate del mondo perché i pezzi concordino                                                                                                                                                                                                                                                                                                                                               |
| `villageRailClimb`               | numero              | `8`         | Per quante file la linea corre in piano per ogni blocco in cui sale o scende. `1` le dà una pendenza ripida come quella di una strada                                                                                                                                                                                                                                                                                                                              |
| `villageRailTail`                | numero              | `48`        | Quanto prosegue la linea oltre l'ultimo pezzo del villaggio a entrambe le estremità                                                                                                                                                                                                                                                                                                                                                                                |

**Dove va una linea.** Le linee corrono parallele, sull'asse indicato da `villageRailDirection`, e vengono distanziate dalla piazza del pozzo a turno, prima da un lato e poi dall'altro, ciascuna mantenendo almeno `villageRailSpacing` blocchi di terreno tra la propria massicciata e quella della linea successiva. Una linea non passa mai per la piazza né per un lotto: viene posata prima della prima via, quindi ogni via e ogni casa del villaggio vengono collocate attorno ad essa, e viene tagliata al villaggio cresciuto più `villageRailTail` a ciascuna estremità una volta che il villaggio è disposto.

**Pendenza.** Una ferrovia non sale come una strada. La sua massicciata segue il terreno livellato su un lungo tratto e cambia quota di un blocco al massimo ogni `villageRailClimb` file. Dove il terreno scende di più di tre blocchi, la linea corre su un viadotto, `villageRailDeckBlock` su montanti `villageRailSupportBlock` ogni quattro file, sull'acqua come su un burrone. Dove il terreno sale, la linea viene tagliata a cielo aperto, oppure perforata con `villageRailTunnelBlock` una volta che il terreno sopra la massicciata raggiunge `villageRailTunnelDepth` di profondità per dodici file o più. Su tutta la linea sopra la massicciata si mantengono liberi quattro blocchi. Un viadotto giace a un'unica quota da un capo all'altro, e la massicciata da entrambi i lati sale o scende per raggiungerla; dove mantenere un viadotto in piano e la velocità di salita sono in disaccordo, vince il piano, e la rampa accanto può fare un gradino prima di quanto dica `villageRailClimb`. Un viadotto di `villageRailBridgeFrameLeast` file o più porta telai sopraelevati una volta che `villageRailBridgeFrameBlock` indica un blocco, a `villageRailBridgeFrameRun` file di distanza e disposti simmetricamente rispetto al centro del viadotto, e ogni fila che ne porta uno porta con sé i suoi montanti di sostegno fino alla massicciata. Una fila in cui una strada attraversa la linea resta aperta.

**Attraversamenti.** Una via attraversa una linea dritta e prosegue oltre entrambi i bordi della massicciata per sette blocchi o più. Una via che finirebbe sulla linea o entro quei sette blocchi viene portata oltre quando la sua pendenza lo permette, altrimenti viene fermata sette blocchi prima della massicciata; una via che inizierebbe sulla linea o correrebbe lungo di essa viene rifiutata. A un attraversamento la via si adegua alla quota della linea, mai il contrario, e sale o scende fino a quel livello con la propria pendenza percorribile su entrambi i lati. La pavimentazione mantiene la superficie e il binario la attraversa un blocco più in alto, così un vagonetto attraversa la strada e un villico attraversa il binario. Una linea perforata attraverso una collina non viene attraversata affatto: la via passa sopra il tunnel.

**Gradini davanti alle porte.** Con `terrainAdaptation` a `true`, nessun edificio del villaggio posa un blocco di scale fuori dal proprio ingombro: le scale davanti alla porta che vanilla posa vengono omesse, perché il fronte stradale e il piazzale del lotto portano da soli il terreno fino alla porta.

**Binario.** Con `villageRailBlock` vuoto il binario è una rotaia vanilla orientata lungo la linea, e `villageRailPowerRun` posa una rotaia alimentata su un blocco di redstone ogni tot file così un vagonetto percorre l'intera linea. Un pack che vuole blocchi di ferro, sbarre o qualsiasi altra cosa li indica al loro posto, e la linea viene rifinita con quel blocco così com'è.

#### Metropolitane dei villaggi

*villaggi*

| Impostazione                    | Tipo    | Predefinito | Cosa fa                                                                                                                                                                                                                                                      |
| ------------------------------- | ------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSubwayLines`            | numero  | `0`         | Quante linee ferroviarie sotterranee scava un villaggio. 0 non ne scava e non tira nulla, quindi il villaggio viene disposto esattamente come sarebbe senza di esse                                                                                          |
| `villageSubwayDepth`            | numero  | `24`        | Quanto sotto la superficie sta la massicciata. La linea ha la pendenza del terreno sopra di essa, quindi segue il terreno a quella profondità invece di correre in piano                                                                                     |
| `villageSubwaySpacing`          | numero  | `64`        | A che distanza l'una dall'altra vengono tenute le linee metropolitane di un villaggio                                                                                                                                                                        |
| `villageSubwayDirection`        | stringa | `any`       | In che direzione corrono le linee metropolitane: `ew` da est a ovest, `ns` da nord a sud, oppure `any` per tirare per villaggio                                                                                                                              |
| `villageSubwayWidth`            | numero  | `3`         | Quanto è larga la massicciata, prima delle fasce laterali                                                                                                                                                                                                    |
| `villageSubwayTracks`           | numero  | `0`         | Quanti binari paralleli porta la massicciata. 0 ne prende quanti ne consente la larghezza                                                                                                                                                                    |
| `villageSubwayTrackGap`         | numero  | `2`         | A che distanza stanno i binari paralleli                                                                                                                                                                                                                     |
| `villageSubwayBlock`            | blocco  | vuoto       | Il blocco del binario. Vuoto posa rotaie vanilla                                                                                                                                                                                                             |
| `villageSubwayTrackSeat`        | stringa | `auto`      | Se il binario poggia sulla massicciata, vi è incassato, oppure `auto` per lasciar decidere al blocco                                                                                                                                                         |
| `villageSubwayBedBlock`         | blocco  | vuoto       | Il blocco di cui è fatta la massicciata. Vuoto usa ghiaia                                                                                                                                                                                                    |
| `villageSubwayTieBlock`         | blocco  | vuoto       | Il blocco posato attraverso la massicciata come traversine. Vuoto usa assi                                                                                                                                                                                   |
| `villageSubwayTieRun`           | numero  | `2`         | A quanti blocchi di distanza stanno le traversine                                                                                                                                                                                                            |
| `villageSubwayShoulderBlock`    | blocco  | vuoto       | Il blocco ai lati della massicciata. Vuoto non lascia fasce laterali                                                                                                                                                                                         |
| `villageSubwayShoulderWidth`    | numero  | `1`         | Quanto è larga quella fascia laterale                                                                                                                                                                                                                        |
| `villageSubwayPowerBlock`       | blocco  | vuoto       | Il blocco del binario alimentato. Vuoto usa la rotaia alimentata vanilla                                                                                                                                                                                     |
| `villageSubwayPowerBase`        | blocco  | vuoto       | Il blocco posato sotto un binario alimentato per alimentarlo. Vuoto usa un blocco di redstone                                                                                                                                                                |
| `villageSubwayPowerRun`         | numero  | `0`         | A quanti blocchi di distanza stanno i binari alimentati. 0 non ne posa                                                                                                                                                                                       |
| `villageSubwayTunnelBlock`      | blocco  | vuoto       | Il blocco con cui è rivestito lo scavo: le pareti ai lati e il tetto sopra. Vuoto scava lo scavo e le sue stazioni senza rivestimento                                                                                                                        |
| `villageSubwayTunnelLightBlock` | blocco  | vuoto       | Il blocco incassato nel tetto del tunnel come luce. Vuoto non illumina                                                                                                                                                                                       |
| `villageSubwayTunnelLightRun`   | numero  | `8`         | A quanti blocchi di distanza stanno quelle luci, ancorate alle coordinate del mondo perché i pezzi concordino                                                                                                                                                |
| `villageSubwayClimb`            | numero  | `8`         | Quanti blocchi corre una linea prima di poter salire o scendere di un blocco                                                                                                                                                                                 |
| `villageSubwayTail`             | numero  | `48`        | Quanto prosegue una linea oltre i pezzi del villaggio prima di fermarsi                                                                                                                                                                                      |
| `villageSubwaySurfaces`         | numero  | `25`        | La probabilità su cento che una linea metropolitana salga in superficie a un'estremità e prosegua da lì come una normale ferrovia, con il tunnel alle spalle e il binario aperto davanti. `0` mantiene ogni metropolitana sepolta per tutta la sua lunghezza |

**Risalire.** `villageSubwaySurfaces` è la probabilità su cento che una linea, invece di restare sepolta da un capo all'altro, salga in superficie a un'estremità e prosegua da lì come una normale ferrovia: tunnel alle spalle, binario aperto davanti. La salita rispetta `villageSubwayClimb`, un blocco ogni tot file, quindi una linea profonda `villageSubwayDepth` impiega profondità per salita file solo per la rampa e ha bisogno di un buon tratto oltre di essa per meritare il nome; una linea senza spazio per entrambi resta semplicemente sottoterra. Su una linea corta che porta una stazione, alzare `villageSubwayClimb` è ciò che fa spazio a entrambe.

#### Stazioni della metropolitana

*villaggi*

| Impostazione                 | Tipo   | Predefinito            | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------------------- | ------ | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | numero | `0`                    | Quanti blocchi è lunga la camera di una stazione, centrata sulla fila in cui la linea passa più vicino al pozzo. 0 non costruisce alcuna stazione                                                                                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayStationRun`    | numero | `0`                    | A quanti blocchi di distanza stanno le altre stazioni lungo la linea, oltre a quella al pozzo. Ognuna scivola per un tratto lungo la linea per trovare terreno che la accolga e viene omessa dove non ce n'è. 0 costruisce solo quella                                                                                                                                                                                                                                                                                                    |
| `villageSubwayStationRepeat` | numero | `12`                   | Quanti strati di una costruzione di stazione si ripetono, così un'unica costruzione serve a qualsiasi profondità: il pozzo cresce di copie intere di questa fascia e il corridoio assorbe ciò che resta. Deve essere un giro intero delle scale, o le rampe non si uniranno. `0` non allunga mai la costruzione                                                                                                                                                                                                                           |
| `villageSubwayStationFoot`   | numero | `4`                    | Quanti strati ai piedi di una costruzione di stazione vengono posati una volta sola, prima della parte che si ripete. Il pavimento e la porta verso la banchina stanno qui                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayPlatformWidth` | numero | `3`                    | Di quanto la camera viene aperta ai lati della massicciata per creare una banchina                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayPlatformBlock` | blocco | vuoto                  | Il blocco con cui è pavimentata la banchina. Vuoto la pavimenta con il rivestimento del tunnel                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayStation`       | testo  | vuoto                  | Il file di struttura da cui è costruita ogni stazione, indicato come `mypack:subway_station` e letto dalla cartella `structures` di quel pack. I suoi blocchi vengono posati come costruiti, con la spugna a rappresentare il rivestimento del tunnel, e le sue celle d'aria vengono scavate, quindi ciò che sorge sottoterra è la costruzione e non una descrizione di essa. Una linea riceve stazioni solo quando questo indica una costruzione che si carica: vuoto, o un nome che non si può caricare, non costruisce alcuna stazione |
| `villageSubwayRailingBlock`  | blocco | `minecraft:iron_bars`  | Il blocco che recinta la testa delle scale di una stazione dove si aprono sulla via, perché nessuno finisca nel pozzo camminando. Vuoto lascia la testa senza ringhiera                                                                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayBenchBlock`    | blocco | `minecraft:oak_stairs` | Il sedile delle panchine poste sulla banchina di una stazione e accanto alla testa delle scale. Un blocco scala voltato in modo da dare le spalle alla linea si legge come una panchina; funziona qualsiasi blocco. Vuoto lascia fuori le panchine                                                                                                                                                                                                                                                                                        |
| `villageSubwayBenchEndBlock` | blocco | `minecraft:log`        | I braccioli a ciascuna estremità di una panchina di stazione. Vuoto lascia il sedile nudo a entrambe le estremità                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villageSubwayBenchLength`   | numero | `5`                    | Quanto è lunga una panchina di stazione, braccioli compresi. `0` lascia fuori le panchine                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

**Stazioni.** Una linea metropolitana riceve una stazione dove passa più vicino al pozzo una volta che `villageSubwayStationLength` è impostato e `villageSubwayStation` indica una costruzione che si carica, e altre ogni `villageSubwayStationRun` blocchi lungo di essa. Ciascuna scivola di alcuni blocchi nell'uno o nell'altro senso per trovare un punto che il terreno accolga, si tiene lontana dalle stazioni già reclamate e viene semplicemente omessa dove nulla di praticabile è vicino, così una linea non porta mai una camera senza accesso. La camera è la massicciata aperta di `villageSubwayPlatformWidth` su ciascun lato, pavimentata con `villageSubwayPlatformBlock`, con pareti e tetto nel rivestimento del tunnel, e illuminata da `villageSubwayTunnelLightBlock` e `villageSubwayTunnelLightRun` del tunnel stesso. Dalla banchina un corridoio porta a un vano scale che sale alla via accanto alla strada, mai sotto di essa, e mai attraverso la piazza del pozzo o una casa; dove la salita è troppo lunga per andare dritta, il corridoio prima torna indietro lungo la camera. Una ringhiera di `villageSubwayRailingBlock` cinge la testa delle scale al livello della via con l'estremità più vicina lasciata aperta come ingresso, e una panchina di `villageSubwayBenchBlock` con braccioli `villageSubwayBenchEndBlock`, lunga `villageSubwayBenchLength`, sta sulla banchina e di nuovo accanto alla testa delle scale.

**Costruire la stazione a mano.** `villageSubwayStation` indica il file di struttura da cui è costruita ogni stazione, e senza di esso non si costruisce alcuna stazione. È il modo in cui un pack fornisce una forma costruita da qualcuno invece di una descritta nelle impostazioni. Costruiscila in un mondo, marca la struttura con un blocco qualsiasi, esportala e posizionala con il pack: i suoi blocchi vengono posati come costruiti, con la spugna a rappresentare il rivestimento del tunnel, e le sue celle d'aria vengono scavate. Una costruzione serve a qualsiasi profondità perché la sua parte centrale si ripete: `villageSubwayStationFoot` strati vengono posati una volta in fondo, con il pavimento e la porta verso la banchina, poi si impilano copie intere dei successivi `villageSubwayStationRepeat` strati finché la costruzione non raggiunge la via. Quella fascia deve essere un giro intero delle scale, altrimenti le rampe non si incontrano dove si uniscono due copie. La costruzione porta con sé la propria apertura sulla via.

#### Collegamenti ferroviari

*villaggi*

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
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

I collegamenti ferroviari uniscono i villaggi vicini in un'unica rete. I villaggi sono fondati uno per cella della griglia dei villaggi (`structureSpacing`), e un collegamento corre lungo la giuntura tra due celle: la prima linea di ogni villaggio prosegue oltre la sua coda come diramazione, dritta fino alla giuntura, e incontra una tratta principale posata lungo la giuntura ad angolo retto. La tratta principale va da una diramazione all'altra e non oltre nessuna delle due. Richiede `villageRailLines`, oppure `villageSubwayLines` su un pack senza linee di superficie, e `villageRailLinks` ha come valore predefinito `false`.

| Impostazione                   | Tipo       | Predefinito | Cosa fa                                                                                                                                                                                                                                       |
| ------------------------------ | ---------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false | `false`     | `true`: collega i villaggi vicini le cui prime linee si fronteggiano attraverso una giuntura. `false`: i villaggi vicini non vengono collegati da binari                                                                                      |
| `villageRailLinkLeast`         | numero     | `128`       | Il collegamento più corto posato, diramazione più tratta principale più diramazione, in blocchi                                                                                                                                               |
| `villageRailLinkMost`          | numero     | `1024`      | Il collegamento più lungo posato, diramazione più tratta principale più diramazione, in blocchi                                                                                                                                               |
| `villageRailLinkBridgeMost`    | numero     | `96`        | Il ponte più lungo di cui un collegamento può aver bisogno. Un collegamento su acqua più larga o su un dislivello più profondo non viene posato                                                                                               |
| `villageRailLinkTunnelMost`    | numero     | `192`       | Il tunnel più lungo di cui un collegamento può aver bisogno dove `villageRailTunnelBlock` scava tunnel. Un collegamento che dovrebbe scavare più a fondo non viene posato                                                                     |
| `villageRailLinkStation`       | testo      | `both`      | La stazione su ciascuna diramazione subito prima della tratta principale: `both` posa una banchina su ciascun lato della linea, `one` una singola banchina a sinistra di un treno che arriva alla tratta principale, `none` non ne costruisce |
| `villageRailLinkStationLength` | numero     | `16`        | Quante file sono lunghe le banchine della stazione. `0` non costruisce stazioni                                                                                                                                                               |
| `villageRailLinkPlatformWidth` | numero     | `3`         | Quanti blocchi è larga ogni banchina                                                                                                                                                                                                          |
| `villageRailLinkPlatformBlock` | blocco     | vuoto       | Il blocco di cui sono fatte le banchine. Vuoto usa mattoni di pietra                                                                                                                                                                          |

**Quali villaggi si collegano.** Due villaggi si collegano solo quando stanno in celle vicine, le loro prime linee corrono sull'asse che attraversa la giuntura tra loro, e l'intero collegamento, misurato da pozzo a pozzo lungo il binario, sta tra `villageRailLinkLeast` e `villageRailLinkMost` blocchi. Ogni parte della decisione si calcola dal seed e dai due siti dei villaggi, quindi il risultato è lo stesso a prescindere da quale villaggio o chunk viene creato per primo. Un collegamento che non si può costruire per intero non viene posato affatto, mai costruito a metà: uno che richiederebbe un ponte o un tunnel più lungo di quanto consentano le impostazioni, uscirebbe oltre il bordo del mondo, finirebbe in una dimora della foresta, porrebbe due villaggi più vicini di quanto consenta `structureSeparation`, o porterebbe una giunzione troppo vicina a un angolo delle celle. Una tratta principale viene posata solo verso un villaggio effettivamente fondato: quando un limite come `structureMost` ferma il vicino, o questo cresce troppo piccolo per essere mantenuto, né metà della tratta principale né la diramazione oltre la coda del villaggio vengono costruite. I villaggi fissati si collegano allo stesso modo, uno per cella; una cella che contiene due fissaggi non ne collega nessuno. Gli altri villaggi, crescendo, si tengono lontani dalla diramazione e dalla tratta principale di un collegamento, come si tengono lontani l'uno dall'altro.

**Pendenza.** Le diramazioni e le tratte principali sono linee ferroviarie e hanno pendenza, ponti, tunnel e attraversamenti esattamente come una linea di villaggio, con `villageRailClimb` e le impostazioni di viadotto e tunnel qui sopra. Dove una diramazione incontra la tratta principale, entrambe giacciono in piano, e così la stazione accanto.

**L'incrocio.** Una diramazione si unisce solo al binario più vicino della tratta principale. Quel binario è interrotto dove lo incontra il centro della diramazione, il binario sinistro della diramazione curva a sinistra al suo interno e il suo binario destro curva a destra, mentre il binario lontano prosegue dritto. Con due binari, la tratta principale in alto e la diramazione che sale dal basso:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` è massicciata e `o` è binario. Dove due diramazioni arriverebbero a pochi blocchi l'una dall'altra, la prima linea del secondo villaggio si sposta per allinearsi con la prima, e le due si incontrano invece in un incrocio a croce: ogni diramazione si fonde solo nel proprio binario più vicino esattamente come sopra, entrambi i binari della tratta principale sono interrotti al centro della diramazione, e nessuna rotaia ne attraversa un'altra:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Una tratta principale a binario singolo non ha un secondo binario da dare all'altra diramazione, quindi un collegamento le cui diramazioni si incontrerebbero di fronte su un binario singolo non viene posato. Con un binario singolo, il binario della diramazione curva verso sinistra nel binario della tratta principale, e il binario della tratta principale oltre quella curva termina contro di essa. Le curve sono posate con la forma fissata, così le rotaie vanilla girano dove è disegnato l'incrocio e in nessun altro punto.

**Stazioni.** Le ultime file di una diramazione prima dell'incrocio sono una stazione: banchine di `villageRailLinkPlatformBlock` a livello della rotaia, recintate lungo il bordo esterno con `villageSubwayRailingBlock`, con una panchina di `villageSubwayBenchBlock` a metà di ogni banchina.

**Metropolitane.** Su un pack con solo linee metropolitane, il collegamento porta la prima linea metropolitana di un villaggio. La linea esce dal terreno verso la tratta principale, con una rampa lunga `villageSubwayDepth` per `villageSubwayClimb` file, e raggiunge la stazione e l'incrocio in superficie; un villaggio di questo tipo si collega da un lato solo, quello con il collegamento più corto, e la tratta principale è una ferrovia di superficie costruita dalle impostazioni `villageRail`. Dove una diramazione non ha spazio per quella rampa e per la sua stazione, la tratta principale scende invece alla metropolitana: l'intero collegamento, diramazioni e tratta principale, resta sotterraneo a `villageSubwayDepth`, è costruito dalle impostazioni `villageSubway` e si incontra nello stesso incrocio senza stazione.

#### Decorazioni dei villaggi

*villaggi*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Impostazione          | Tipo                    | Predefinito | Cosa fa                                                                                                                                                                                                                         |
| --------------------- | ----------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | elenco di `name=weight` | nessuno     | Sparge il worldgen proprio di questo pack lungo i bordi delle strade del villaggio. Il nome è una chiave di registro di worldgen, il peso è la quota di punti di quella voce e `empty=weight` è la quota di punti lasciati nudi |
| `villageDecorSpacing` | intero, da 1 a 16       | `3`         | Il passo tra i punti di decorazione lungo ogni lato di una strada del villaggio, in blocchi. Limitato da 1 a 16. Un modello più largo della distanza può ingombrare il vicino                                                   |

`villageDecor` sparge il worldgen proprio di un pack lungo i bordi delle strade del villaggio, ed è ciò che impedisce a un villaggio di sembrare case isolate nell'erba nuda. Ogni voce è `name=weight`: il nome è una chiave di registro di worldgen, `mypack:street_flowers`, e il peso è la quota di punti di quella voce. Il nome `empty` è la quota di punti lasciati nudi, ed è quello da impostare bene, perché un elenco che non lo contiene riempie ogni punto di ogni bordo e il villaggio diventa un vivaio invece di una via.

I punti stanno lungo ciascun lato di una strada con un passo di `villageDecorSpacing` blocchi, tre per impostazione predefinita, contati dalle coordinate del mondo così la distanza continua da un pezzo di strada al successivo. Un modello più largo della distanza può ingombrare il vicino. Un punto viene saltato dove cade dentro un qualsiasi pezzo del villaggio, sulla strada stessa, davanti a una porta, o dove il terreno non è aria aperta su qualcosa di solido. Ciò che cresce in un punto si calcola dal seed del mondo e dal punto stesso, quindi lo stesso mondo sparge sempre allo stesso modo.

Il nome punta a una normale voce di worldgen da `<namespace>/worldgen/*.json`, quindi vanno bene una `decoration`, un `tree` o un `imprint`, e ciascuno mantiene i propri blocchi, dimensioni e dispersione. Qui si usa solo la forma di quella voce: i suoi biomi, dimensioni, altezze e rarità sono il modo in cui si semina in tutto il mondo, e il villaggio non li consulta, quindi una voce pensata per il bordo è meglio che non sia scritta per nient'altro. Un bordo è aria aperta su terreno, quindi una voce simile vuole `replace` impostato su `minecraft:air`; una che non indica mai `replace` riceve il solito valore predefinito `minecraft:stone` e qui non posa nulla, senza darlo a vedere.

Con `terrainAdaptation` a `true`, tutto ciò che cresce in un punto è protetto dalla ripulita del villaggio, quindi un albero che sorge su un bordo non viene abbattuto di nuovo quando si rifinisce il chunk successivo. Con esso a `false` non c'è nessuna ripulita da cui proteggerlo, e la dispersione è la stessa.

#### Impostazioni dei villaggi per bioma

*villaggi*

**Un bioma può costruire in modo diverso.** Un oggetto JSON `biomes` dentro `settings` contiene impostazioni di villaggio proprie per un bioma indicato, così un villaggio del deserto posa vie di arenaria dove uno delle pianure posa cemento, senza che nessuno dei due sia un pack separato. Indica un bioma con il suo id, `minecraft:desert`, oppure con un tipo di bioma di Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` e gli altri; un id esatto viene considerato prima dei tipi, quindi una regola generale può essere sovrascritta per un solo bioma. Tutto ciò che non è indicato in una sezione ripiega sull'impostazione semplice sopra di essa.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

A questo rispondono tutte le impostazioni di blocco che una strada, un ponte, una ferrovia, una metropolitana, una stazione o una fogna accetta, e la sintassi delle miscele con peso funziona dentro una sezione come fuori. Il bioma viene letto mentre un pezzo viene costruito, e i blocchi vengono ripresi ovunque il terreno cambi bioma, quindi una strada o una ferrovia che esce da un deserto cambia materiale proprio al confine. Una riga nel log al caricamento del mondo dice quante sezioni ha fornito un pack e le nomina, e con il debug impostato a `true` ogni bioma dice quale sezione ha preso, oppure che non ne ha presa nessuna e a cosa avrebbe risposto.

### Blast Plaster

*cosa fa ogni gruppo*

Cosa succede dopo un'esplosione, da `<namespace>/blastplaster/*.json`. `default` lascia decidere ai pack, `global` ignora i file dei pack e lascia i valori predefiniti di questa mod sopra la configurazione di Blast Plaster, e `off` restituisce Blast Plaster interamente alla sua configurazione.

### Strutture

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Impostazione                    | Tipo                                           | Predefinito | Cosa fa                                                                                                                                                                                                                                                           |
| ------------------------------- | ---------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | elenco di `structure=chunks`                   | vanilla     | A che distanza l'una dall'altra viene seminata una struttura. Raggiunge templi, monumenti, dimore, città dell'End e fortezze; per `mineshafts` il numero indica un chunk ogni tanti, perché è così che li posiziona vanilla                                       |
| `structureSeparation`           | elenco di `structure=chunks`                   | vanilla     | La distanza minima tra due strutture dello stesso tipo. Raggiunge monumenti, dimore, città dell'End, fortezze e villaggi, per i quali è il minimo di chunk tra un villaggio e il successivo, qualunque cosa consentirebbe la griglia                              |
| `structureMinDistanceFromSpawn` | elenco di `structure=blocks`                   | vanilla     | A che distanza dallo spawn del mondo una struttura inizia a generarsi                                                                                                                                                                                             |
| `structureBiomes`               | elenco di `structure=biome,biome`              | vanilla     | In quali biomi si genera una struttura, per nome di registro o tipo del dizionario dei biomi. Raggiunge ogni struttura tranne le città dell'End, dato che in questa versione l'End è un solo bioma                                                                |
| `structureBiomesAreBlacklist`   | elenco di `structure=true` o `structure=false` | `false`     | La direzione dell'elenco di biomi di ciascuna struttura                                                                                                                                                                                                           |
| `structureSpawns`               | elenco di `structure=entity:weight:least:most` | vanilla     | I mob che una struttura fa comparire a prescindere da cosa dice il bioma intorno. Solo templi, monumenti e fortezze del Nether mantengono un simile elenco; una riga vuota dopo il segno uguale impedisce a quella struttura di far comparire alcunché di proprio |
| `structureSpawners`             | elenco di `structure=entity`                   | vanilla     | Cosa genera il generatore di mob dentro una struttura vanilla, separato da virgole per una scelta casuale per generatore. I quattro che ne posano uno sono dungeon, miniere abbandonate, fortezze del Nether e fortezze sotterranee                               |
| `structureAt`                   | elenco di `structure=x,z`                      | nessuno     | Fissa una struttura in un punto esatto. Vedi [Strutture in punti precisi](07-generating-the-world.md#strutture-in-punti-precisi)                                                                                                                                  |
| `structureMost`                 | elenco di `structure=count`                    | nessuno     | Il massimo di una struttura che una dimensione può contenere. Lo leggono solo i villaggi, e uno fissato con `structureAt` viene fondato comunque                                                                                                                  |

Puoi disattivare le strutture vanilla per nome, per dimensione. Il posizionamento si controlla con quattro elenchi scritti come `structure=value`, uno per riga: `structureSpacing` per la distanza a cui vengono seminate, `structureSeparation` per la distanza minima tra due, `structureMinDistanceFromSpawn` per quanto lontano iniziano, e `structureBiomes` con `structureBiomesAreBlacklist` per dove sono consentite.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Non tutte le strutture accettano tutte le impostazioni. La distanza vale per templi, monumenti, dimore, città dell'End e fortezze; per `mineshafts` il numero indica un chunk ogni tanti invece di una griglia, perché è così che li posiziona vanilla. La separazione vale per monumenti, dimore, città dell'End, fortezze e villaggi, per i quali è il minimo di chunk tra un villaggio e il successivo, qualunque cosa consentirebbe la griglia. `structureMost` limita quante strutture di un tipo può contenere una dimensione, `villages=100`: una volta fondati tanti villaggi, non ne viene fondato nessun altro, dovunque la griglia lo metterebbe, mentre un villaggio fissato con `structureAt` viene fondato comunque. Lo leggono solo i villaggi. I biomi raggiungono ogni struttura tranne le città dell'End, perché in questa versione l'End è un solo bioma e non c'è nulla da scegliere. Le città dell'End scelgono comunque il proprio punto all'interno della griglia: sorgono solo su un'isola esterna la cui superficie raggiunge y60, quindi aumentare la loro distanza le dirada ma non può metterne una sul vuoto. Le fortezze del Nether stanno su una griglia fissa che vanilla non espone, quindi le raggiungono solo gli elenchi dei biomi e della distanza dallo spawn. I villaggi mantengono i propri `villageSpacing`, `villageBiomes` e il resto.

`structureSpawns` sostituisce i mob che una struttura fa comparire a prescindere da cosa dice il bioma intorno, scritto come `structure=namespace:entity:weight:least:most`, separati da virgole:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

In questa versione solo templi, monumenti e fortezze del Nether mantengono un simile elenco; i villaggi posano i loro villici dai pezzi stessi, e miniere abbandonate, fortezze sotterranee e città dell'End usano generatori e mob posati. Lasciare vuota la riga dopo il segno uguale, come per i monumenti qui sopra, impedisce a quella struttura di far comparire alcunché di proprio.

`structureSpawners` indica cosa genera il generatore di mob dentro una struttura vanilla, scritto come `structure=namespace:entity`, separato da virgole per una scelta casuale per generatore:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Quattro strutture vanilla posano un generatore: la stanza del dungeon, il corridoio della miniera abbandonata, il trono della fortezza del Nether e la stanza del portale della fortezza sotterranea. Ciascuno viene raggiunto separatamente, quindi i generatori posati da altre mod non vengono mai toccati. I dungeon normalmente scelgono dall'elenco a cui le mod aggiungono tramite Forge, quindi indicarli qui prende il controllo anche di quella scelta.

La distanza decide dove viene seminata una struttura, quindi cambiarla in un mondo già esistente lascia ciò che c'è e mette quelle nuove su una griglia diversa.

### Spawn

*cosa fa ogni gruppo*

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
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Impostazione                  | Tipo                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                |
| ----------------------------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `surfaceDayMonsterRate`       | decimale                     | `1.0`       | Moltiplicatore dello spawn ostile in superficie di giorno, dove `1.0` è vanilla, così lo spawn in superficie alla luce del giorno si può disattivare senza toccare le grotte                                                                           |
| `surfaceNightMonsterRate`     | decimale                     | `1.0`       | Lo stesso per la superficie di notte                                                                                                                                                                                                                   |
| `undergroundDayMonsterRate`   | decimale                     | `1.0`       | Lo stesso sottoterra di giorno                                                                                                                                                                                                                         |
| `undergroundNightMonsterRate` | decimale                     | `1.0`       | Lo stesso sottoterra di notte                                                                                                                                                                                                                          |
| `monsterCap`                  | intero                       | `-1`        | Quanti ostili possono essere caricati contemporaneamente. Vanilla è 70, e `-1` lo lascia com'è                                                                                                                                                         |
| `creatureCap`                 | intero                       | `-1`        | Lo stesso per gli animali passivi. Vanilla è 10                                                                                                                                                                                                        |
| `ambientCap`                  | intero                       | `-1`        | Lo stesso per i pipistrelli e simili. Vanilla è 15                                                                                                                                                                                                     |
| `waterCreatureCap`            | intero                       | `-1`        | Lo stesso per i calamari. Vanilla è 5                                                                                                                                                                                                                  |
| `monsterSpawnLight`           | intero                       | `-1`        | La luce di blocco massima che uno spawn ostile tollera, in aggiunta ai controlli di vanilla. `0` è la regola moderna, in cui una torcia protegge del tutto una grotta; `-1` mantiene il tiro casuale di vanilla                                        |
| `skyAnimals`                  | booleano                     | `true`      | `true`: i mob passivi si insediano sul terreno che un mondo rubic genera sopra la sua finestra di terreno, le isole nel cielo prima di tutto. `false`: animali e pipistrelli restano sul terreno sottostante. I generatori di mostri ignorano entrambi |
| `threatItems`                 | elenco di `item=level,count` | nessuno     | Gli oggetti che aumentano il punteggio di minaccia di chi li porta, con un `,each` o `,batch` facoltativo: `each`, il predefinito, aggiunge il livello per ognuno tenuto fino a `count`; `batch` lo aggiunge una volta per ogni `count` interi tenuti  |
| `threatLevels`                | elenco di interi             | nessuno     | I punteggi da cui inizia ciascuna fascia, in ordine crescente, così `10, 25, 50` crea tre fasce. Vuoto disattiva il livello di minaccia                                                                                                                |
| `threatMost`                  | intero                       | `-1`        | Limita il punteggio. `-1` lo lascia senza limite                                                                                                                                                                                                       |
| `threatSpawnRate`             | decimale                     | `1.0`       | Moltiplica lo spawn ostile entro 128 blocchi da chi porta oggetti nella fascia più alta, in aggiunta agli altri tassi, con le fasce inferiori che prendono una quota proporzionale                                                                     |
| `threatNotice`                | decimale, blocchi            | `0.0`       | Di quanti blocchi più lontano i mob ostili, compresi quelli vanilla, vedono chi porta oggetti nella fascia più alta, anch'esso ripartito sulle fasce inferiori                                                                                         |
| `threatSays`                  | elenco di `band=message`     | nessuno     | Le righe mostrate in giallo quando cambia la fascia di un giocatore, dove la fascia `0` è la riga per il ritorno sotto la prima fascia                                                                                                                 |

Tassi e limiti di spawn dei mob, per bioma. Lo spawn ostile è moltiplicato per `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` e `undergroundNightMonsterRate`, ciascuno un moltiplicatore in cui `1.0` è vanilla, così lo spawn in superficie alla luce del giorno si può disattivare senza toccare le grotte. I limiti sono `monsterCap`, `creatureCap` per gli animali passivi, `ambientCap` per i pipistrelli e simili e `waterCreatureCap` per i calamari; quelli di vanilla sono 70, 10, 15 e 5, e `-1` ne lascia uno com'è. `monsterSpawnLight` limita la luce di blocco che uno spawn ostile tollera, in aggiunta ai controlli di vanilla: `0` è la regola moderna, in cui una torcia protegge del tutto una grotta, e `-1`, il predefinito, mantiene il tiro casuale di vanilla. `skyAnimals` decide se i mob passivi si insediano sul terreno che un mondo rubic genera sopra la sua finestra di terreno, le isole nel cielo prima di tutto: `true`, il predefinito, lascia le mandrie di vanilla dovunque si trovi il blocco più alto, e `false` mantiene animali e pipistrelli sul terreno sottostante. I generatori di mostri ignorano entrambi.

Il livello di minaccia assegna un punteggio a ciò che ogni giocatore porta e lascia che il mondo risponda. `threatItems` elenca gli oggetti che contano, come voci `item=level,count` con un `,each` o `,batch` facoltativo in fondo: `each`, il predefinito, aggiunge il livello per ognuno tenuto, contandone non più di `count`, e `batch` aggiunge il livello una volta ogni `count` tenuti, solo per lotti interi. Un conteggio superiore alla dimensione della pila dell'oggetto viene ridotto a quella dimensione, quindi una pila piena è il massimo che una voce può contare, e l'oggetto può portare metadati come `minecraft:dye:4`. Ogni entità caricata che tiene oggetti è un portatore, non solo i giocatori: l'inventario principale, l'armatura e la mano secondaria di un giocatore, una pila lasciata cadere, qualsiasi cosa con un inventario di oggetti come un mulo con baule o un vagonetto con baule, e gli oggetti tenuti e l'armatura di qualsiasi altro mob, così una zona resta pericolosa attorno a ciò che vi giace, cavalca o cammina. I giocatori in creativa e in spettatore non totalizzano nulla. `threatLevels` sono i punteggi da cui inizia ciascuna fascia, in ordine crescente, così `[10, 25, 50]` crea tre fasce, e `threatMost` limita il punteggio, e `-1` lo lascia senza limite. Il punteggio viene preso ogni cinque secondi. `threatSpawnRate` moltiplica lo spawn ostile entro 128 blocchi da chi porta oggetti nella fascia più alta, in aggiunta agli altri tassi, e le fasce inferiori prendono una quota proporzionale della variazione: `2.0` lo raddoppia in cima e ne aggiunge un terzo alla fascia uno di tre. `threatNotice` è di quanti blocchi più lontano i mob ostili, compresi quelli vanilla, vedono chi porta oggetti nella fascia più alta, ancora ripartito proporzionalmente sulle fasce inferiori. `threatSays` sono le righe mostrate in giallo quando cambia la fascia di un giocatore, come voci `band=message`, dove la fascia `0` è la riga per il ritorno sotto la prima fascia. Una variante di entità può impostare `threatLeast` per generarsi naturalmente solo mentre un portatore entro 128 blocchi si trova in quella fascia o in una superiore. Se uno dei due elenchi viene lasciato vuoto, il livello di minaccia è disattivato.

### Strutture con posti a sedere

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Impostazione          | Tipo                       | Predefinito                                     | Cosa fa                                                                                                                                                                                      |
| --------------------- | -------------------------- | ----------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | elenco di `structure=mode` | villaggi e dimore `beard_thin`, il resto `none` | A quali strutture il terreno si adatta e in che modo, tra villaggi, fortezze, miniere abbandonate, monumenti e dimore. I modi sono `none`, `bury`, `beard_thin`, `beard_box` e `encapsulate` |

`structureAdaptation` stabilisce a quali strutture il terreno si adatta e in che modo, con voci `structure=mode`, come `"mansions=bury"` e `"monuments=none"`, tra villaggi, fortezze, miniere abbandonate, monumenti e dimore, con i cinque modi usati dalle versioni moderne: `none`, `bury`, `beard_thin`, `beard_box` e `encapsulate`. Villaggi e dimore sono `beard_thin` salvo diversa indicazione, e tutto il resto è `none` se non viene nominato. I templi non si possono ancora indicare, perché si piazzano da soli solo mentre vengono costruiti, quindi non c'è nulla a cui il terreno possa adattarsi in tempo.

### Villaggi con posti a sedere

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Impostazione        | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                          |
| ------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `terrainAdaptation` | booleano | `false`     | `true`: rielabora il modo in cui i villaggi scelgono il terreno e vi si posano: strade livellate, edifici assestati, anelli sopraelevati e tutto il resto di ciò che descrive questa sezione. Ciò che posa è permanente. `false`: i villaggi scelgono il terreno e vi si posano come di consueto |

**Ciò che posa è permanente.** Rimodella il terreno mentre il mondo viene creato, quindi tutto ciò che mette in un salvataggio resta lì. Un villaggio creato da una build precedente non viene mai riesaminato né riparato da una più recente, per cui due mondi generati dallo stesso seed con due versioni diverse della mod non coincideranno, e i villaggi di un mondo sono un'istantanea del giorno in cui quei chunk sono stati generati.

`terrainAdaptation` rielabora il modo in cui i villaggi scelgono il terreno e vi si posano, portato avanti nello spirito di come le versioni moderne posano le loro strutture, e poi spinto oltre. Un villaggio si fonda solo su un chunk il cui terreno varia al massimo di dieci blocchi, e mai entro otto chunk da un altro villaggio; le regioni che non offrono un chunk simile non fondano nulla. Il pozzo si posa sul terreno più basso toccato dalla propria impronta, e l'intero villaggio si sposta con lui, così tutto il resto si livella a partire da lì.

Le strade vengono livellate man mano che vengono tracciate: la superficie segue il terreno naturale più basso lungo la larghezza della strada, i dossi vengono tagliati, gli avvallamenti riempiti, la pendenza non supera mai un blocco per gradino e i brevi burroni vengono scavalcati con assi di legno. La superficie della strada segue il terreno che attraversa: sentieri d'erba sulla terra, arenaria sulla sabbia, argilla indurita sulla mesa, ghiaia sulla pietra e sulla ghiaia, assi sull'acqua, così un villaggio nel deserto ha strade di arenaria invece di un sentiero sterrato e le strade non spariscono più dove il terreno non è erboso. Dove due strade si incrociano si incontrano alla più bassa delle due quote, perché un livello raggiungibile da entrambe è l'unico che non lascia alcun gradino tra loro.

Ogni edificio si posa un blocco sopra la strada su cui si affaccia, letta dalla strada già tracciata oppure prevista dal terreno su cui la strada verrà livellata quando non è stata ancora costruita, così i gradini della soglia poggiano sulla superficie della strada e la porta si trova dietro di essi. Un edificio la cui impronta richiederebbe più di due blocchi di terreno riportato sotto una qualsiasi sua parte non viene costruito lì: scivola fino a dodici blocchi lungo la propria strada alla ricerca dell'appoggio meno profondo, e viene scartato del tutto se non ne trova nessuno, quindi i villaggi su terreno accidentato risultano più radi invece che appollaiati. L'anello attorno a un edificio è rialzato sul lato a valle e tagliato sul lato a monte, un blocco più basso a ogni anello più esterno.

Le fattorie mantengono il livello del terreno di vanilla. I lampioni stanno alla quota della strada che illuminano e non della banchina accanto, con terreno riempito sotto di essi dove la strada corre sopra il margine, e i pali delle torce di vanilla vengono esclusi dal tracciato perché questi li sostituiscono. Sotto ogni edificio il terreno viene riempito fino alla più vicina superficie d'appoggio con lo stesso materiale su cui poggia, pareti e porte vengono aperte nei pendii, la terra viene tolta dai tetti e ogni albero dentro una struttura viene abbattuto per intero, con le foglie che se ne vanno insieme al legno mentre ogni foglia che un ramo ancora in piedi possiede viene lasciata stare. Dimore e strutture sparse (templi, capanne, igloo) devono rispettare lo stesso standard di terreno piano prima di potersi piazzare.

Rimodella il terreno stesso mentre viene creato, quindi un mondo generato con `terrainAdaptation` a `true` differisce da uno generato con `false`, lo stesso avviso che riportano le versioni moderne, ed è `false` a meno che lo chieda un pack.

### Roccia di fondo

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Impostazione                        | Tipo                          | Predefinito                           | Cosa fa                                                                                                                                                                                                                                                                           |
| ----------------------------------- | ----------------------------- | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                      | `false`                               | `true`: sostituisce la roccia di fondo irregolare in fondo al mondo con strati piatti. Solo chunk nuovi, a meno che `flatBedrockRetrogen` sia `true`. `false`: la roccia di fondo resta irregolare                                                                                |
| `flatBedrockRetrogen`               | booleano                      | `false`                               | `true`: appiattisce la roccia di fondo anche nei chunk già esistenti. Ogni chunk viene trattato una sola volta e lo ricorda, e non si può annullare: lo schema originale non viene registrato da nessuna parte. `false`: i chunk già esistenti mantengono la loro roccia di fondo |
| `flatBedrockRetrogenKey`            | testo                         | `0000`                                | Cambialo per rendere di nuovo ogni chunk idoneo all'appiattimento. I chunk già esistenti vengono toccati solo con `flatBedrockRetrogen` a `true`                                                                                                                                  |
| `bedrockLayers`                     | intero                        | `1`                                   | Quanti strati di roccia di fondo restano                                                                                                                                                                                                                                          |
| `flatBedrockRoof`                   | booleano                      | `false`                               | `true`: appiattisce anche il soffitto di roccia di fondo, dove una dimensione ne ha uno, come il tetto del Nether. `false`: il soffitto resta com'è                                                                                                                               |
| `flatBedrockFiller`                 | blocco                        | vuoto                                 | Cosa sostituisce la roccia di fondo rimossa. Se vuoto sceglie per dimensione: pietra, netherrack, pietra dell'End                                                                                                                                                                 |
| `flatBedrockFillers`                | elenco di `dimension=block`   | i valori predefiniti di Nether ed End | Un riempimento per dimensione, che sostituisce `flatBedrockFiller` per le dimensioni indicate                                                                                                                                                                                     |
| `flatBedrockDimensions`             | elenco di interi              | `0`, l'Overworld                      | Le dimensioni in cui appiattire. Vuoto significa tutte                                                                                                                                                                                                                            |
| `flatBedrockDimensionsAreBlacklist` | booleano                      | `false`                               | `true`: l'appiattimento salta le dimensioni elencate. `false`: si applica solo a quelle                                                                                                                                                                                           |
| `flatBedrockBiomes`                 | elenco di nomi di biomi       | nessuno                               | I biomi in cui appiattire, per nome comune, nome di registro completo, percorso semplice o tipo `#` del dizionario dei biomi, con qualsiasi combinazione di maiuscole e minuscole. Vuoto significa ogni bioma                                                                     |
| `flatBedrockBiomeTypes`             | elenco di tipi del dizionario | nessuno                               | I tipi del dizionario dei biomi in cui appiattire, insieme a `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` e gli altri                                                                                                                                                        |
| `flatBedrockBiomesAreBlacklist`     | booleano                      | `false`                               | `true`: l'appiattimento salta i biomi elencati. `false`: si applica solo a quelli                                                                                                                                                                                                 |

`flatBedrock` sostituisce lo strato irregolare con strati piatti, per dimensione e per bioma, con un blocco di riempimento a tua scelta. `flatBedrockRetrogen` lo fa anche ai chunk già esistenti. Non si può annullare, lo schema originale non è registrato da nessuna parte. `bedrockLayers` imposta quanti strati restano, `flatBedrockRoof` tratta anche il soffitto dove una dimensione ce l'ha, e `flatBedrockFiller` è ciò che sostituisce la roccia di fondo rimossa, lasciato vuoto per scegliere per dimensione, mentre `flatBedrockFillers` ne indica invece uno per ciascuna dimensione. Le dimensioni e i biomi coinvolti si stabiliscono con `flatBedrockDimensions`, `flatBedrockBiomes` e `flatBedrockBiomeTypes`, e `flatBedrockDimensionsAreBlacklist` e `flatBedrockBiomesAreBlacklist` trasformano quegli elenchi in esclusioni.

### Tick rallentati a distanza

*cosa fa ogni gruppo*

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

Le entità pesano su un server più di qualsiasi altra cosa, e la maggior parte si trova lontana da qualunque giocatore. `slowDistantEntities` assegna a un chunk senza giocatori entro `slowDistance` blocchi un tick ogni `slowRate`, così ciò che contiene continua a muoversi, galleggiare, bruciare e sparire, solo più lentamente. Niente resta mai senza tick.

| Chiave                | Obbligatorio | Valore                                         | Predefinito           | Cosa fa                                                                                                                                                           |
| --------------------- | ------------ | ---------------------------------------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | no           | booleano                                       | `true`                | `true`: qualunque cosa viene rallentata. `false`: nulla viene rallentato                                                                                          |
| `slowedKinds`         | no           | elenco di `items`, `experience`, `projectiles` | `{items, experience}` | Quali tipi ricevono meno tick. Tutto ciò che ragiona da sé viene sempre rallentato in un altro modo e non va indicato qui. Le macchine non vengono mai rallentate |
| `slowDistance`        | no           | intero, da 64 in su                            | `192`                 | A quale distanza dal giocatore più vicino un chunk viene rallentato                                                                                               |
| `slowRate`            | no           | intero, da 1 a 20                              | `4`                   | A un chunk rallentato viene dato un tick ogni tanti. `1` non rallenta nulla                                                                                       |
| `neverSlowed`         | no           | elenco di nomi di entità                       | nessuno               | Vengono lasciate stare, per quanto siano lontane                                                                                                                  |
| `slowRecheck`         | no           | intero, da 1 a 100                             | `20`                  | Ogni quanto viene ricalcolata la distanza dal giocatore più vicino                                                                                                |

Tutto ciò che ragiona da sé, ogni mob, animale, villico e golem, di qualunque mod provenga, viene trattato in modo diverso dal resto e non è affatto indicato in `slowedKinds`. Non riceve mai meno tick, perché un giocatore può vederlo camminare. Resta invece a un tick a ogni tick e viene fatto ragionare meno spesso: la parte della sua mente che decide cosa fare dopo, che è anche la più costosa, viene interpellata una volta ogni `slowRate` invece che ogni tre tick. Continua a muoversi, cadere, annegare, bruciare e trovare la strada esattamente come farebbe, e semplicemente cambia idea meno spesso finché nessuno è vicino. Non c'è nulla da vedere, né scatti né recuperi, e uno su cui un giocatore si avvicina torna normale prima ancora di essere in vista. Dato che non si nota, non è una scelta: succede ovunque il rallentamento sia attivo.

Ciò che riceve meno tick invecchia comunque al ritmo normale. Un oggetto lasciato cadere e una sfera di esperienza hanno ciascuno un proprio contatore che decide quando scompaiono, e in un tick che un chunk rallentato non esegue quel contatore viene comunque fatto avanzare. Quindi un oggetto resta a terra cinque minuti e non venti. Viene ridotto solo ciò che fa a ogni tick, mai la sua durata.

Un chunk che qualcosa tiene deliberatamente caricato non viene mai rallentato, per quanto sia lontano. Sono i chunk che un chunk loader mantiene, e lo scopo di mantenerne uno è che ciò che contiene continui a funzionare, così una fattoria lasciata in funzione mentre il suo proprietario è altrove lavora al ritmo per cui è stata costruita. I chunk attorno allo spawn di un mondo non rientrano tra questi, dato che nessuno li ha richiesti, quindi vengono rallentati come tutti gli altri.

Un intero chunk viene rallentato o non rallentato in blocco, così ciò che contiene si comporta comunque come dovrebbe: gli oggetti finiscono nello stesso mucchio, un mob segue ancora quello accanto. Ogni giocatore conta per sé, quindi chi si trova per conto proprio ha comunque uno spazio tranquillo attorno a sé ovunque sia. Qualcosa che è cavalcato, ha un nome, è addomesticato, al guinzaglio, luminoso, protetto dal despawn, sotto un effetto o già all'inseguimento di un giocatore viene lasciato stare per quanto sia lontano, come tutte le macchine. Si applica a ogni mondo, compresi quelli aggiunti da una mod.

### Osservare il lavoro sui chunk

*cosa fa ogni gruppo*

Con `worldgenDebug` impostato a `true`, ogni cento round una riga dice come il mondo sta spendendo il proprio lavoro sui chunk: quanti chunk sono stati creati ex novo, quanti hanno dovuto essere recuperati dopo essere stati rilasciati, quanti di questi sono arrivati dal disco invece che dalla coda ancora in attesa di scrittura, quanti file di regione sono stati aperti e quanto spesso sono stati chiusi tutti insieme, e il massimo di chunk trattenuti e di scritture in sospeso in un dato momento. Serve a capire se generare il terreno costa tempo nella generazione o nel recuperare lo stesso terreno, quindi conviene impostarlo a `true` prima di una grande pregenerazione e a `false` dopo.

Seguono altre tre righe: una per la scrittura dei chunk nell'archivio, una per la loro illuminazione e una che divide la creazione del terreno stesso in suolo, rifinitura applicata dal gioco e rifinitura applicata da ciascuna mod, con le cinque peggiori indicate per nome. Un mondo lento si può così leggere come quattro costi distinti invece che uno solo, e la mod responsabile viene indicata invece di essere ipotizzata.

### Creare il terreno in anticipo

*cosa fa ogni gruppo*

È abbastanza ampio da avere una sezione propria, vedi [Pregenerazione](07-generating-the-world.md#pregenerazione).

### Blocchi in attesa del proprio turno

*cosa fa ogni gruppo*

L'acqua che si diffonde, la lava che si raffredda e le colture che crescono sono tutti blocchi che aspettano un po' prima di fare qualcosa, e il gioco li tiene tutti in un unico mucchio. Ogni volta che un chunk viene scritto, scorre quell'intero mucchio da un capo all'altro in cerca dei pochi che gli appartengono, quindi più ce ne sono in un mondo, più ogni scrittura rallenta, che il chunk scritto ne abbia o no. Vengono ordinati in base al chunk in cui si trovano, e l'ordinamento viene buttato e rifatto nel momento in cui il mucchio cambia o il round avanza, così scrivere un chunk guarda solo la manciata che lo riguarda.

### Più spazio per i blocchi in un chunk

*cosa fa ogni gruppo*

Un chunk è conservato a sezioni, e ogni sezione contiene un elenco dei tipi di blocco presenti, partendo con spazio per sedici. Superare sedici significa creare un elenco più grande e copiarvi ciascuno dei quattromila blocchi della sezione, e poi di nuovo a trentadue, e di nuovo a sessantaquattro. Il terreno con qualche tipo di pietra e minerale li supera tutti, quindi l'operazione si ripete quattro volte per un po' di spazio. Ora salta direttamente alla più grande di quelle dimensioni la prima volta che lo spazio finisce, cioè una copia invece di quattro, al prezzo di qualche kilobyte per una sezione che comunque viene usata nel giro di pochi istanti.

### Preparare i chunk alla scrittura

*cosa fa ogni gruppo*

Prima che un chunk possa essere scritto viene convertito nella forma che va su disco, il che scorre ciascuno dei suoi blocchi e lo cerca in una tabella per nome. Il terreno è fatto di lunghe sequenze della stessa cosa, quindi la stessa ricerca viene ripetuta migliaia di volte per la stessa pietra, e la risposta dell'ultima viene semplicemente conservata e riusata quando il blocco successivo è uguale. Non si può disattivare, dato che non c'è nulla da valutare: la risposta è la stessa in entrambi i casi.

### Scrittura dei chunk

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Impostazione       | Tipo          | Predefinito | Cosa fa                                                                                                                                                                                                                                         |
| ------------------ | ------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | intero, chunk | `100`       | Quanti chunk completati possono restare in attesa di scrittura prima che chi scrive smetta di riposare un centesimo di secondo dopo ciascuno e scriva semplicemente il più in fretta possibile. `0` lo lascia sempre a riposo, come fa il gioco |

Il gioco scrive i chunk completati su un thread tutto suo, uno alla volta, riposando un centesimo di secondo dopo ciascuno. Questo lo limita a circa cento chunk al secondo, per quanto sia veloce il disco, il che basta e avanza mentre qualcuno gioca ma è ben lontano dall'essere sufficiente mentre il terreno viene creato in massa, e i chunk non scritti si accumulano quindi in memoria. `hurryWritesAbove` dice quanti possono restare in attesa prima che smetta di riposare e scriva semplicemente il più in fretta possibile. `100` è il valore predefinito e corrisponde al punto in cui il gioco stesso comincia a frenare la generazione; `0` lo lascia sempre a riposo, come fa il gioco. Non cambia nulla finché il numero in attesa è piccolo, cioè in ogni normale momento di gioco.

Ogni volta che la pulizia viene eseguita ne viene scritta una riga in tempo reale, che indica quale spazzino è passato, quanto ha impiegato, cosa era trattenuto prima e dopo e quanto spazio aveva il gioco in quel momento. Se quello spazio cambia, viene segnalato, perché la crescita dello spazio è essa stessa la causa delle più lunghe di queste pause: un gioco avviato con meno spazio di quanto gliene serve finisce per fermarsi a ingrandirlo, ripetutamente, in momenti che non c'entrano nulla con ciò che sta facendo. Avviarlo con tutto lo spazio che gli è consentito lo evita del tutto.

Un'ultima riga dice quanti scarti di lavoro sono stati buttati dall'ultima occhiata, quanto è durata la loro pulizia e quanti passaggi sono stati, e quanto dello spazio concesso al gioco sta tenendo in questo momento. Creare il terreno butta via moltissimo per sua natura, dato che ogni chunk viene trasformato in array nuovi prima di essere scritto, e quella pulizia avviene tra un round e l'altro e non durante, quindi si manifesta come uno scatto e non come tempo in uno qualsiasi dei conteggi qui sopra.

### Chunk di spawn

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Impostazione       | Tipo                         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------ | ---------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | intero, blocchi              | `128`       | A quale distanza dal punto di spawn di un mondo, in blocchi, i chunk restano caricati che ci sia qualcuno o no. B blocchi trattengono `r = (B + 8) / 16` chunk in ogni direzione dal chunk di spawn, `(2r+1)²` in tutto, e il mondo ne prepara `(2r+9)²` attorno a esso all'avvio. `128` è ciò che fa il gioco, con 289 trattenuti e 625 preparati, e `0` non ne trattiene né prepara nessuno |
| `spawnChunkRadii`  | elenco di `dimension=blocks` | nessuno     | Un raggio per una dimensione alla volta, che sostituisce `spawnChunkRadius` per le dimensioni indicate                                                                                                                                                                                                                                                                                        |

Il gioco tiene caricati i chunk attorno al punto di spawn di un mondo che ci sia qualcuno o no, così le mod hanno un posto che esegue sempre i tick. Sono 128 blocchi in ogni direzione, circa 289 chunk, e nel gioco non è regolabile. `spawnChunkRadius` imposta quella distanza. `128` è ciò che fa il gioco ed è il valore predefinito, un numero più piccolo mantiene un ancoraggio più piccolo e `0` non ne trattiene alcuno, così l'area di spawn si scarica come qualsiasi altra. `spawnChunkRadii` imposta un raggio per una dimensione alla volta, scritto come `dimension=blocks`, uno per riga, e sostituisce `spawnChunkRadius` per le dimensioni indicate.

Ne mantiene uno solo la dimensione che è stata registrata per trattenere il proprio spawn, che nel gioco stesso è soltanto l'Overworld: Nether ed End non ne hanno mai avuto uno, quindi impostarlo per loro non cambia nulla. Una dimensione aggiunta da una mod ne trattiene uno solo se quella mod lo ha chiesto, e una mod che lo ha fatto porta spesso con sé altri 289 chunk che un pack non ha mai voluto. Se un mondo resti caricato in assoluto è un'altra questione, su cui questa impostazione non interviene: una dimensione che una mod ha segnato come sempre caricata resta caricata anche con `0`, semplicemente smette di trattenere chunk. La maggior parte delle mod che usano lo spawn come ancoraggio vuole qualcosa lì e non 289 chunk, quindi un numero piccolo di solito le fa funzionare, mentre `0` no.

### Mondo vuoto

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Impostazione                      | Tipo             | Predefinito       | Cosa fa                                                                                                                                                                                                   |
| --------------------------------- | ---------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booleano         | `false`           | `true`: genera un mondo vuoto con una piattaforma nel punto di spawn, e impedisce mob, animali, strutture e tutto ciò che una mod genererebbe altrimenti lì. `false`: il mondo si genera come di consueto |
| `voidPlatformBlock`               | blocco           | `minecraft:stone` | Di cosa è fatta la piattaforma                                                                                                                                                                            |
| `voidPlatformSize`                | intero, blocchi  | `9`               | Quanto è larga la piattaforma, arrotondata per difetto a un numero dispari così da stare centrata sullo spawn                                                                                             |
| `voidPlatformHeight`              | intero           | `64`              | A che altezza dal fondo del mondo si trova la piattaforma                                                                                                                                                 |
| `voidWorldDimensions`             | elenco di interi | `0`, l'Overworld  | Quali dimensioni vengono svuotate. Solo l'Overworld riceve una piattaforma                                                                                                                                |
| `voidWorldDimensionsAreBlacklist` | booleano         | `false`           | `true`: le dimensioni elencate sono quelle lasciate stare. `false`: solo le dimensioni elencate sono interessate                                                                                          |

`voidWorld` genera un mondo vuoto con una piattaforma nel punto di spawn, e impedisce mob, animali, strutture e tutto ciò che una mod genererebbe altrimenti lì. Blocco, dimensione e altezza della piattaforma sono `voidPlatformBlock`, `voidPlatformSize` e `voidPlatformHeight`; la dimensione viene arrotondata per difetto a un numero dispari di blocchi in modo che la piattaforma stia centrata sullo spawn. `voidWorldDimensions` sceglie quali mondi vengono svuotati, per impostazione predefinita solo l'Overworld, e `voidWorldDimensionsAreBlacklist` trasforma quell'elenco in quelli da lasciare stare. Nether ed End vengono svuotati allo stesso modo dell'Overworld, che siano quelli costruiti da questa versione o quelli con cui una mod li ha sostituiti. Solo l'Overworld riceve una piattaforma, quindi un modo per entrare in un Nether o in un End svuotati lo fornisce il pack stesso. Un End svuotato non ha nemmeno il drago, i cristalli né la fontana di roccia di fondo, dato che lo scontro che li costruisce non viene avviato.

### Il drago

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Impostazione  | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                            |
| ------------- | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booleano | `true`      | `true`: l'intera faccenda avviene: il drago, la sua barra, i cristalli, la fontana su cui si trova e la rinascita che un giocatore avvierebbe con i cristalli dell'End. Appartiene al gruppo `structures`. `false`: non avviene nulla di tutto ciò |

`dragonFight` appartiene al gruppo `structures` e stabilisce se l'intera faccenda avviene in assoluto: il drago, la sua barra, i cristalli, la fontana su cui si trova e la rinascita che un giocatore avvierebbe con i cristalli dell'End. Un End svuotato lo esclude a meno che lo chieda un pack, e un End normale lo ha a meno che un pack dica il contrario, quindi vale la pena impostare `dragonFight` in entrambi i casi.

### Terreno

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Impostazione                    | Tipo                    | Predefinito                      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------------- | ----------------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | stringa                 | vuoto                            | Il tipo di mondo con cui viene creato ogni nuovo mondo, qualunque sia stato scelto nella schermata in cui è stato creato: `default`, `largebiomes`, `amplified`, `customized`, oppure uno aggiunto da una mod. Un server dedicato lo scrive in `server.properties` come `level-type` prima che i mondi si carichino, a meno che `level-type` indichi già uno dei `worldTypeExceptions`. Se vuoto, la scelta spetta a chi crea il mondo |
| `worldTypeExceptions`           | elenco di tipi di mondo | `flat`, `debug_all_block_states` | Le scelte che `worldType` lascia valere                                                                                                                                                                                                                                                                                                                                                                                                |
| `worldSeed`                     | stringa                 | vuoto                            | Il seed con cui viene creato ogni nuovo mondo, scritto come lo si digiterebbe: un numero viene usato così com'è, e qualsiasi altra cosa viene trasformata in un numero come fa il gioco. Un server dedicato lo scrive in `server.properties` come `level-seed` prima che i mondi si carichino                                                                                                                                          |
| `terrainWorldTypes`             | elenco di tipi di mondo | nessuno                          | A quali tipi di mondo vengono date le impostazioni del terreno in assoluto. Vuoto significa tutti                                                                                                                                                                                                                                                                                                                                      |
| `terrainWorldTypesAreBlacklist` | booleano                | `false`                          | `true`: i tipi di mondo elencati sono quelli lasciati stare. `false`: vale solo per i tipi di mondo elencati                                                                                                                                                                                                                                                                                                                           |

`worldType` decide che tipo di mondo è un mondo nuovo, qualunque sia stato scelto nella schermata in cui è stato creato, `default`, `largebiomes`, `amplified`, `customized`, oppure uno aggiunto da una mod come `biomesop` o `realistic`. Un pack costruito attorno a un solo tipo di mondo lo indica qui e ogni nuovo mondo viene creato in quel modo. Se vuoto, il valore predefinito, la scelta spetta a chi crea il mondo. Un mondo già esistente mantiene il tipo con cui è stato creato, e un nome che nulla fornisce viene registrato nel log e ignorato. `worldTypeExceptions` indica le scelte lasciate valere, a cominciare da superpiatto e dal mondo di debug, dato che un pack che vuole un solo tipo di mondo raramente intende togliere il superpiatto a chi sta facendo dei test, e a chi crea un mondo viene detto in chat, una volta dentro, che il pack ha scelto il suo tipo. Quel messaggio lo decide il file di configurazione con `tellWorldType`, non un pack, così chi gioca può disattivarlo per sé e nessun pack può riattivarlo. Le impostazioni con cui il mondo è stato creato vengono scartate quando il tipo cambia, dato che erano state scritte per il tipo che era stato scelto.

`worldSeed` decide il seed con cui viene creato ogni nuovo mondo, qualunque cosa sia stata digitata nella schermata in cui è stato creato. Si scrive come lo si digiterebbe: un numero viene usato così com'è, e qualsiasi altra cosa viene trasformata in un numero come fa il gioco con una parola, quindi `Hollow Ridge` e `-4172144997902289642` sono entrambi ammessi e danno sempre lo stesso mondo. Se vuoto, il valore predefinito, la scelta spetta a chi crea il mondo. Un mondo già esistente mantiene il seed con cui è stato creato, quindi questo decide soltanto cosa ottiene uno nuovo. Un pack costruito attorno a una sola mappa indica qui il proprio seed e ogni mondo creato con quel pack è quella mappa.

`generatorOptions` plasma l'Overworld stesso, livello del mare, oceani di lava e ogni rumore del terreno, nello stesso formato scritto dal tipo di mondo customized. Viene applicato a un mondo quando viene creato e mai dopo, quindi un mondo già esistente resta esattamente com'era. Un mondo che porta già opzioni proprie le mantiene, e il log indica la stringa usata. Un server dedicato le scrive in `server.properties` come `generator-settings` prima che i mondi si carichino.

Un tipo di mondo che porta con sé le proprie impostazioni e non guarda mai quelle del mondo, come quello realistic di Quark, riceve le impostazioni del pack fuse con le proprie, così la forma per cui è stato costruito resta a meno che un pack chieda qualcos'altro.

`terrainWorldTypes` indica i tipi di mondo a cui le impostazioni vengono date in assoluto, `default`, `customized`, `biomesop`, `realistic` e così via, e `terrainWorldTypesAreBlacklist` lo trasforma nell'elenco da lasciare stare. Se vuoto, il valore predefinito, significa ogni tipo di mondo. Un pack che plasma il mondo ordinario ma vuole che il tipo di mondo di una mod resti esattamente come l'ha fatto quella mod lo indica qui e ha finito: nulla viene fuso, nulla viene consegnato, e la schermata di personalizzazione della mod resta aperta. I nomi vengono confrontati con il tipo di mondo con cui è stato creato un mondo, quindi indicarne uno che qui nessuno fornisce semplicemente non corrisponde mai e non costa nulla.

Tutto quanto segue su Biomes O' Plenty avviene solo quando quella mod è installata, dato che il lavoro lo svolge una compatibilità che si carica solo quando è presente. Senza di essa non esiste un tipo di mondo `biomesop` da scegliere, e un pack che ne indica uno resta con il tipo di mondo con cui il mondo è stato effettivamente creato.

In un mondo Biomes O' Plenty le stesse impostazioni vengono trasformate nelle parole che quella mod legge, così un pack non ha bisogno di una seconda copia. `biomeSize` diventa una delle sue cinque dimensioni, le impostazioni di rumore e scala passano così come sono, e tutto ciò che non legge viene escluso con una riga nel log che lo dice. Quella mod legge molto meno del tipo di mondo customized, e non legge mai dalle sue impostazioni livello del mare, grotte, laghi o interruttori delle strutture, quindi questi le vengono passati direttamente, e un pack li imposta nello stesso modo in cui lo farebbe per qualsiasi altro mondo.

Due cose le decide da sé. I fiumi nascono dai suoi strati e non hanno impostazioni, quindi `riverSize` lì non significa nulla. E il punto in cui oceani, montagne e regioni si trovano davvero dipende anch'esso dai suoi strati, raggiungibili solo tramite `landScheme`, `tempScheme`, `rainScheme` e `biomeSize`, per cui un pack plasma quel mondo nei termini di quella mod e non in quelli del tipo di mondo customized. Un mondo di un solo bioma resta comunque realizzabile da un pack: blocca ogni bioma e indica quello che vuoi come `default` del modello, cosa che funziona sul suo tipo di mondo come su qualsiasi altro.

Tutto il resto che fa un pack, bloccare biomi e minerali, sostituire blocchi, roccia di fondo piatta, posizionamento delle strutture, il proprio worldgen, non è mai passato da quella stringa, e funziona allo stesso modo su qualsiasi tipo di mondo.

#### Le chiavi di generatorOptions

*ogni chiave e il suo valore predefinito*

`generatorOptions` per l'Overworld è un oggetto JSON scritto come stringa con escape. Una chiave omessa mantiene il valore predefinito elencato qui. Si applica al tipo di terreno `overworld` di una dimensione e al tipo di mondo `customized`, mentre un preset superpiatto mantiene il proprio formato, che questa tabella non copre.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Le stesse chiavi scritte come JSON semplice, ciascuna con il suo valore predefinito:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Chiave                    | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------------- | -------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | decimale | `684.412`   | Scala orizzontale del rumore principale del terreno                                                                                                                                                                                                                                                                                                                                                             |
| `heightScale`             | decimale | `684.412`   | Scala verticale del rumore principale del terreno                                                                                                                                                                                                                                                                                                                                                               |
| `upperLimitScale`         | decimale | `512.0`     | Scala del rumore che limita il terreno dall'alto                                                                                                                                                                                                                                                                                                                                                                |
| `lowerLimitScale`         | decimale | `512.0`     | Scala del rumore che limita il terreno dal basso                                                                                                                                                                                                                                                                                                                                                                |
| `depthNoiseScaleX`        | decimale | `200.0`     | Scala del rumore di profondità lungo x                                                                                                                                                                                                                                                                                                                                                                          |
| `depthNoiseScaleZ`        | decimale | `200.0`     | Scala del rumore di profondità lungo z                                                                                                                                                                                                                                                                                                                                                                          |
| `depthNoiseScaleExponent` | decimale | `0.5`       | Nessun effetto: il rumore di profondità del gioco lo ignora, quindi cambiarlo non cambia nulla. Resta perché una stringa di mondo personalizzata che lo contiene venga letta com'è scritta                                                                                                                                                                                                                      |
| `mainNoiseScaleX`         | decimale | `80.0`      | Quanto viene allungato il rumore principale lungo x                                                                                                                                                                                                                                                                                                                                                             |
| `mainNoiseScaleY`         | decimale | `160.0`     | Quanto viene allungato il rumore principale lungo y                                                                                                                                                                                                                                                                                                                                                             |
| `mainNoiseScaleZ`         | decimale | `80.0`      | Quanto viene allungato il rumore principale lungo z                                                                                                                                                                                                                                                                                                                                                             |
| `baseSize`                | decimale | `8.5`       | Altezza di base del terreno                                                                                                                                                                                                                                                                                                                                                                                     |
| `stretchY`                | decimale | `12.0`      | Quanto viene allungato il terreno in verticale                                                                                                                                                                                                                                                                                                                                                                  |
| `seaLevel`                | intero   | `63`        | Il livello y fino a cui si riempiono gli oceani                                                                                                                                                                                                                                                                                                                                                                 |
| `useLavaOceans`           | booleano | `false`     | `true`: riempie gli oceani di lava invece che d'acqua. `false`: gli oceani si riempiono d'acqua                                                                                                                                                                                                                                                                                                                 |
| `oceanFluid`              | stringa  | vuoto       | Il fluido di cui sono fatti oceani, fiumi e il riempimento sotto il livello del mare: qualsiasi id di fluido, come `minecraft:lava` o un fluido di un pack come `mypack:molten_ruby`; deve avere un blocco di fluido. Se è vuoto usa l'acqua, o la lava quando `useLavaOceans` è true; questa chiave ha la precedenza su `useLavaOceans`. Un fluido non caricato viene scritto nel log e decide `useLavaOceans` |
| `useWaterLakes`           | booleano | `true`      | `true`: si generano laghi d'acqua. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                     |
| `waterLakeChance`         | intero   | `4`         | Probabilità dei laghi d'acqua, una su tante; più alto è, più sono rari                                                                                                                                                                                                                                                                                                                                          |
| `useLavaLakes`            | booleano | `true`      | `true`: si generano laghi di lava. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                     |
| `lavaLakeChance`          | intero   | `80`        | Probabilità dei laghi di lava, una su tante; più alto è, più sono rari                                                                                                                                                                                                                                                                                                                                          |
| `useCaves`                | booleano | `true`      | `true`: si generano grotte. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                            |
| `useRavines`              | booleano | `true`      | `true`: si generano forre. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                             |
| `useDungeons`             | booleano | `true`      | `true`: si generano sotterranei. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                       |
| `dungeonChance`           | intero   | `8`         | Tentativi di sotterraneo per chunk                                                                                                                                                                                                                                                                                                                                                                              |
| `useStrongholds`          | booleano | `true`      | `true`: si generano fortezze. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                          |
| `useVillages`             | booleano | `true`      | `true`: si generano villaggi. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                          |
| `useMineShafts`           | booleano | `true`      | `true`: si generano miniere abbandonate. `false`: non si generano                                                                                                                                                                                                                                                                                                                                               |
| `useTemples`              | booleano | `true`      | `true`: si generano templi, igloo e capanne delle streghe. `false`: non si generano                                                                                                                                                                                                                                                                                                                             |
| `useMonuments`            | booleano | `true`      | `true`: si generano monumenti oceanici. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                |
| `useMansions`             | booleano | `true`      | `true`: si generano dimore. `false`: non si generano                                                                                                                                                                                                                                                                                                                                                            |
| `biomeDepthWeight`        | decimale | `1.0`       | Peso dell'altezza di base propria di ogni bioma                                                                                                                                                                                                                                                                                                                                                                 |
| `biomeDepthOffset`        | decimale | `0.0`       | Scostamento aggiunto all'altezza di base di ogni bioma                                                                                                                                                                                                                                                                                                                                                          |
| `biomeScaleWeight`        | decimale | `1.0`       | Peso della variazione di altezza propria di ogni bioma                                                                                                                                                                                                                                                                                                                                                          |
| `biomeScaleOffset`        | decimale | `0.0`       | Scostamento aggiunto alla variazione di altezza di ogni bioma                                                                                                                                                                                                                                                                                                                                                   |
| `fixedBiome`              | intero   | `-1`        | L'id numerico del bioma assegnato a ogni colonna; -1 significa nessuno                                                                                                                                                                                                                                                                                                                                          |
| `biomeSize`               | intero   | `4`         | Dimensione dei biomi in passi di zoom, 4 normalmente e 6 per biomi grandi                                                                                                                                                                                                                                                                                                                                       |
| `riverSize`               | intero   | `4`         | Dimensione dei fiumi in passi di zoom                                                                                                                                                                                                                                                                                                                                                                           |
| `dirtSize`                | intero   | `33`        | Terra: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                         |
| `dirtCount`               | intero   | `10`        | Terra: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                         |
| `dirtMinHeight`           | intero   | `0`         | Terra: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                         |
| `dirtMaxHeight`           | intero   | `256`       | Terra: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelSize`              | intero   | `33`        | Ghiaia: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelCount`             | intero   | `8`         | Ghiaia: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelMinHeight`         | intero   | `0`         | Ghiaia: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelMaxHeight`         | intero   | `256`       | Ghiaia: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                       |
| `graniteSize`             | intero   | `33`        | Granito: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                       |
| `graniteCount`            | intero   | `10`        | Granito: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                       |
| `graniteMinHeight`        | intero   | `0`         | Granito: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                       |
| `graniteMaxHeight`        | intero   | `80`        | Granito: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                      |
| `dioriteSize`             | intero   | `33`        | Diorite: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                       |
| `dioriteCount`            | intero   | `10`        | Diorite: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                       |
| `dioriteMinHeight`        | intero   | `0`         | Diorite: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                       |
| `dioriteMaxHeight`        | intero   | `80`        | Diorite: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                      |
| `andesiteSize`            | intero   | `33`        | Andesite: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                      |
| `andesiteCount`           | intero   | `10`        | Andesite: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                      |
| `andesiteMinHeight`       | intero   | `0`         | Andesite: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                      |
| `andesiteMaxHeight`       | intero   | `80`        | Andesite: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                     |
| `coalSize`                | intero   | `17`        | Carbone: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                       |
| `coalCount`               | intero   | `20`        | Carbone: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                       |
| `coalMinHeight`           | intero   | `0`         | Carbone: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                       |
| `coalMaxHeight`           | intero   | `128`       | Carbone: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                      |
| `ironSize`                | intero   | `9`         | Ferro: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                         |
| `ironCount`               | intero   | `20`        | Ferro: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                         |
| `ironMinHeight`           | intero   | `0`         | Ferro: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                         |
| `ironMaxHeight`           | intero   | `64`        | Ferro: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                        |
| `goldSize`                | intero   | `9`         | Oro: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                           |
| `goldCount`               | intero   | `2`         | Oro: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                           |
| `goldMinHeight`           | intero   | `0`         | Oro: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                           |
| `goldMaxHeight`           | intero   | `32`        | Oro: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                          |
| `redstoneSize`            | intero   | `8`         | Redstone: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                      |
| `redstoneCount`           | intero   | `8`         | Redstone: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                      |
| `redstoneMinHeight`       | intero   | `0`         | Redstone: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                      |
| `redstoneMaxHeight`       | intero   | `16`        | Redstone: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                     |
| `diamondSize`             | intero   | `8`         | Diamante: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                      |
| `diamondCount`            | intero   | `1`         | Diamante: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                      |
| `diamondMinHeight`        | intero   | `0`         | Diamante: livello y minimo                                                                                                                                                                                                                                                                                                                                                                                      |
| `diamondMaxHeight`        | intero   | `16`        | Diamante: livello y massimo                                                                                                                                                                                                                                                                                                                                                                                     |
| `lapisSize`               | intero   | `7`         | Lapislazzuli: dimensione del filone in blocchi                                                                                                                                                                                                                                                                                                                                                                  |
| `lapisCount`              | intero   | `1`         | Lapislazzuli: filoni per chunk                                                                                                                                                                                                                                                                                                                                                                                  |
| `lapisCenterHeight`       | intero   | `16`        | Il livello y su cui sono centrati i filoni di lapislazzuli                                                                                                                                                                                                                                                                                                                                                      |
| `lapisSpread`             | intero   | `16`        | Quanto si estendono sopra e sotto il centro i filoni di lapislazzuli                                                                                                                                                                                                                                                                                                                                            |

### Server

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` decide questo gruppo: le righe di `server.properties` che un pack può impostare, con la modalità di gioco, la difficoltà e i comandi in un mondo aperto alla LAN. Su un server dedicato ogni valore che un pack imposta qui viene scritto in `server.properties` all'avvio del server, così il file indica cosa è in vigore, e vengono impostati anche quelli che il server ha già letto. Un mondo in giocatore singolo prende ciò che ha un server integrato, come indica ogni riga. Se vuoto, o `-1` per un numero, resta il valore proprio del server, e con `control.server` su `off` ogni riga resta come l'ha il server.

| Impostazione           | Tipo                                                          | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------- | ------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` o `spectator` | vuoto       | La modalità in cui parte ogni nuovo mondo, applicata solo alla creazione in giocatore singolo. Un server dedicato imposta ogni mondo sulla modalità del proprio `server.properties` a ogni avvio, quindi lì la modalità del pack viene scritta in `server.properties` (`gamemode` e `hardcore`) prima che i mondi si carichino. `hardcore` è survival più il flag hardcore valido per l'intero salvataggio, e `creative` abilita anche i trucchi |
| `worldLanCommands`     | booleano                                                      | `true`      | `true`: un giocatore che apre un mondo in giocatore singolo alla LAN può attivare i comandi per tutti quelli che si uniscono. `false`: rende grigio il pulsante Permetti cheat della schermata Apri in LAN e lo tiene su `false`, e il mondo viene aperto senza comandi comunque venga richiesto, `/publish` compreso                                                                                                                            |
| `worldDifficulty`      | elenco                                                        | nessuno     | Blocca la difficoltà su `peaceful`, `easy`, `normal` o `hard`. Una difficoltà da sola copre ogni dimensione, e una riga `dimension=difficulty` la sostituisce per quella soltanto. Un server dedicato scrive la difficoltà dell'Overworld in `server.properties` come `difficulty`                                                                                                                                                               |
| `worldForceGameMode`   | booleano                                                      | vuoto       | `true`: un giocatore che entra viene rimesso nella modalità di gioco del server ogni volta, la riga `force-gamemode`. Lo prende anche un mondo in giocatore singolo aperto alla LAN. `false`: un giocatore che entra non viene rimesso nella modalità di gioco del server                                                                                                                                                                        |
| `worldPvp`             | booleano                                                      | vuoto       | `true`: i giocatori possono farsi male a vicenda, la riga `pvp`. Lo prende anche un mondo in giocatore singolo. `false`: non possono farsi male a vicenda                                                                                                                                                                                                                                                                                        |
| `worldFlight`          | booleano                                                      | vuoto       | `true`: un giocatore che vola in survival viene lasciato in pace invece di essere espulso, la riga `allow-flight`. Lo prende anche un mondo in giocatore singolo. `false`: un giocatore che vola in survival viene espulso                                                                                                                                                                                                                       |
| `worldSpawnProtection` | intero, -1 o più                                              | `-1`        | Quanti blocchi attorno al punto di spawn in cui solo gli operatori possono costruire, la riga `spawn-protection`, 0 per nessuno. Solo un server dedicato protegge il proprio spawn                                                                                                                                                                                                                                                               |
| `worldNether`          | booleano                                                      | vuoto       | `true`: si può entrare nel Nether, la riga `allow-nether`. `false` lo chiude anche in un mondo in giocatore singolo                                                                                                                                                                                                                                                                                                                              |
| `worldCommandBlocks`   | booleano                                                      | vuoto       | `true`: i blocchi comandi funzionano, la riga `enable-command-block`. Un mondo in giocatore singolo li esegue già, e `false` li ferma anche lì                                                                                                                                                                                                                                                                                                   |
| `worldIdleTimeout`     | intero, -1 o più                                              | `-1`        | Quanti minuti un giocatore può restare inattivo prima di essere espulso, la riga `player-idle-timeout`, 0 per mai. Lo prende anche un mondo in giocatore singolo                                                                                                                                                                                                                                                                                 |
| `worldMotd`            | testo                                                         | vuoto       | La riga mostrata sotto il nome del server nell'elenco dei server, la riga `motd`. Un mondo in giocatore singolo aperto alla LAN la mostra al posto del proprietario e del nome del mondo                                                                                                                                                                                                                                                         |
| `worldMaxSize`         | intero, da -1 a 29999984                                      | `-1`        | La distanza massima, in blocchi dal centro, che un bordo del mondo può raggiungere, la riga `max-world-size`. Lo prende anche un mondo in giocatore singolo                                                                                                                                                                                                                                                                                      |
| `worldStructures`      | booleano                                                      | vuoto       | `true`: un nuovo mondo genera strutture, la riga `generate-structures` e la scelta Genera strutture nella schermata del mondo. Applicato a un mondo solo quando viene creato. `false`: un nuovo mondo non genera strutture                                                                                                                                                                                                                       |
| `worldSpawnMonsters`   | booleano                                                      | vuoto       | `true`: i mob ostili si generano, la riga `spawn-monsters`. `false` li ferma anche in un mondo in giocatore singolo                                                                                                                                                                                                                                                                                                                              |
| `worldSpawnAnimals`    | booleano                                                      | vuoto       | `true`: gli animali si generano, la riga `spawn-animals`. `false` li ferma anche in un mondo in giocatore singolo                                                                                                                                                                                                                                                                                                                                |
| `worldSpawnNpcs`       | booleano                                                      | vuoto       | `true`: i villici si generano, la riga `spawn-npcs`. `false` li ferma anche in un mondo in giocatore singolo                                                                                                                                                                                                                                                                                                                                     |
| `worldViewDistance`    | intero, da -1 a 32                                            | `-1`        | A quanti chunk di distanza un server dedicato invia il mondo a ciascun giocatore, la riga `view-distance`. Un mondo in giocatore singolo segue invece la distanza di rendering                                                                                                                                                                                                                                                                   |
| `worldBuildHeight`     | intero, da -1 a 256                                           | `-1`        | La y più alta a cui si può piazzare un blocco, la riga `max-build-height`, arrotondata a un multiplo di 16 tra 64 e 256. Lo prende anche un mondo in giocatore singolo                                                                                                                                                                                                                                                                           |

**`worldGameMode`** (gruppo `server`): `survival`, `hardcore`, `creative`, `adventure` o `spectator`. Applicato solo alla creazione del mondo; i mondi esistenti non vengono toccati, e un cambio di modalità successivo viene lasciato stare. `hardcore` è survival più il flag hardcore di vanilla valido per l'intero salvataggio; `creative` abilita anche i trucchi, come farebbe la casella della schermata di creazione. La schermata di creazione si apre con la modalità (e il seed del pack) già selezionati; un giocatore può cambiarla lì, ma il pack la reimposta alla creazione. `adventure` e `spectator` non sono offerte in quella schermata e vengono applicate mentre il mondo viene creato.

**`worldLanCommands`** (gruppo `server`): `true` (predefinito) lascia la schermata Apri alla LAN com'è in vanilla. `false` disabilita il suo pulsante Consenti trucchi e lo tiene su no, così un giocatore che apre il mondo alla LAN non può dare i comandi a tutti quelli che entrano. Il mondo viene aperto senza comandi anche lato server, qualunque cosa li richieda, `/publish` compreso. Regola solo l'apertura alla LAN; un server dedicato non ne è toccato.

**`worldDifficulty`** (gruppo `server`): `peaceful`, `easy`, `normal` o `hard`. Un valore da solo copre ogni dimensione; le righe `dimension=difficulty` (`-1=hard`) lo sostituiscono per dimensione. Il blocco resiste al menu di pausa. Se vuoto (predefinito) la difficoltà è lasciata al giocatore.

### Registrazione dei log

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Impostazione           | Tipo     | Predefinito | Cosa fa                                                                                                                                                      |
| ---------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `logBlockedOres`       | booleano | `true`      | `true`: registra nel log la prima volta che ogni mod e tipo di minerale viene respinto. `false`: non registra nulla                                          |
| `logBlockedBiomes`     | booleano | `true`      | `true`: registra nel log un conteggio per mod di quali biomi sono stati bloccati. `false`: non viene registrato nulla                                        |
| `logBlockedGenerators` | booleano | `true`      | `true`: registra la prima volta che ogni mod e generatore viene bloccato. `false`: non viene registrato nulla                                                |
| `logBlockedRecipes`    | booleano | `true`      | `true`: registra nel log un conteggio per mod di ciò che è stato bloccato. `false`: non viene registrato nulla                                               |
| `logBlockReplacements` | booleano | `true`      | `true`: registra nel log la prima volta che viene fatta ogni sostituzione, e un totale quando un mondo si mette in pari. `false`: non viene registrato nulla |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` e `logBlockReplacements` registrano ciascuno la prima volta che qualcosa viene respinto, così puoi vedere cosa ha davvero intercettato una regola di blocco invece di indovinarlo da ciò che manca. Sono la prima cosa da attivare quando una regola sembra non fare nulla, o fare troppo.

Gli operatori vengono avvisati in chat quando un pack registra errori. La configurazione della mod può farli avvisare anche degli avvisi:

| Opzione           | Categoria | Predefinito | Cosa fa                                                                                                                                                                                            |
| ----------------- | --------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tellOpsWarnings` | `packs`   | `false`     | `true`: gli operatori vengono avvisati anche, una volta, di quali pack hanno registrato avvisi, quando entrano o non appena l'avviso viene registrato. `false`: vengono avvisati solo degli errori |

### Ricette

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Impostazione          | Tipo                        | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockRecipes`        | booleano                    | `false`     | `true`: rimuove ogni ricetta di crafting tranne quelle delle mod in `recipeWhitelist`. La whitelist per impostazione predefinita contiene solo `minecraft`, quindi le ricette vanilla restano e quelle di ogni altra mod spariscono; elenca il namespace del tuo pack per mantenerne le ricette. Le aggiunte di CraftTweaker e GroovyScript sopravvivono sempre. `false`: le ricette di crafting restano come sono |
| `recipeWhitelist`     | elenco di id di mod         | `minecraft` | Le mod le cui ricette di crafting sopravvivono                                                                                                                                                                                                                                                                                                                                                                     |
| `blockedRecipeMods`   | elenco di id di mod         | nessuno     | Mod le cui ricette di crafting vengono rimosse del tutto, qualunque cosa dica la whitelist                                                                                                                                                                                                                                                                                                                         |
| `blockFurnaceRecipes` | booleano                    | `false`     | `true`: lo stesso per le ricette di fornace, con la mod letta dall'oggetto prodotto. `false`: nessuna ricetta di fornace viene rimossa                                                                                                                                                                                                                                                                             |
| `furnaceWhitelist`    | elenco di id di mod         | `minecraft` | Le mod le cui ricette della fornace sopravvivono                                                                                                                                                                                                                                                                                                                                                                   |
| `blockedFurnaceMods`  | elenco di id di mod         | nessuno     | Mod le cui ricette della fornace vengono rimosse del tutto                                                                                                                                                                                                                                                                                                                                                         |
| `recipeMatch`         | `recipe`, `output` o `both` | `recipe`    | Da dove viene letto l'id della mod quando le ricette di crafting vengono bloccate: il nome stesso della ricetta, l'oggetto che produce, oppure uno dei due, che blocca quando uno dei due corrisponde ed esenta quando uno dei due è nella whitelist                                                                                                                                                               |

`blockRecipes` e `blockFurnaceRecipes` rimuovono tutto tranne le mod nelle rispettive whitelist. Entrambe le whitelist per impostazione predefinita contengono solo `minecraft`, quindi le ricette vanilla restano e quelle di ogni altra mod spariscono; elenca il namespace del tuo pack per mantenerne le ricette. Le aggiunte di CraftTweaker e GroovyScript sopravvivono sempre, qualunque cosa dica la whitelist. Le whitelist sono `recipeWhitelist` e `furnaceWhitelist`; `blockedRecipeMods` e `blockedFurnaceMods` vanno nel senso opposto e rimuovono le ricette di una mod indicata qualunque cosa dica la whitelist. `recipeMatch` decide da dove viene letto l'id della mod quando le ricette di crafting vengono bloccate: `recipe`, il valore predefinito, usa il nome stesso della ricetta, `output` usa l'oggetto che produce, e `both` blocca quando uno dei due corrisponde ed esenta quando uno dei due è nella whitelist.

#### Ricaricare le ricette

*cosa fa ogni gruppo*

Le ricette vengono normalmente lette una volta, all'avvio. Un'impostazione nella configurazione della mod permette a `/rdplserver reload` di rieseguirle:

| Opzione   | Categoria | Predefinito | Cosa fa                                                                                                                                                                                                                                                                |
| --------- | --------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload`  | `false`     | `true`: `/rdplserver reload` riesegue anche le modifiche alle ricette di crafting, alla fornace e al dizionario dei minerali. Le ricette aggiunte da un'altra mod o da uno script non vengono toccate. `false`: serve un riavvio per una qualsiasi di queste modifiche |

Un file che sostituisce un'intera ricetta richiede ancora un riavvio, e il log ne indica il nome. I giocatori devono rientrare per vedere le ricette cambiate nel libro delle ricette e in JEI.

Alcune altre cose richiedono anch'esse un riavvio: un tipo di entità con un `kind`, e una definizione di blocco o oggetto con un `container`. Il log indica ciascuna che è stata aggiunta, cambiata o rimossa. I generatori vengono eseguiti di nuovo subito dopo la scansione dei pack, e i giocatori su un server che hanno la mod aggiornano il proprio lato da soli. Con `vanillaClients` attivo, non lo fanno.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](09-control-1.md) · [Successivo →](10-other-mods.md)
