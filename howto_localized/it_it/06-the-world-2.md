[Indice](../../HOWTO.md#italiano) · [← Precedente](06-the-world-1.md) · [Successivo →](07-generating-the-world.md)

## Regioni di grotte

*il mondo*

`<namespace>/caveregions/*.json`

Il percorso del file è il nome della regione, che una voce di worldgen poi indica in `caveRegions`. Un nome semplice lì prende il namespace della voce stessa.

Dipinge regioni con nome sul sottosuolo, la controparte da pack dei biomi di grotta del gioco. Il sottosuolo è diviso in celle arrotondate, larghe `caveRegionCells` blocchi e alte `caveRegionCellsY`, entrambe chiavi `terrain`, e ogni cella estrae una regione, o nessuna, in base al peso. Tutto ciò che una regione fa viene in modo deterministico dal seed, così i chunk concordano tra loro senza mai scrivere oltre un confine.

### File di regione

*regioni di grotte*

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Chiave              | Valore                                  | Predefinito                                                                                                | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------- | --------------------------------------- | ---------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | intero                                  | `1`                                                                                                        | Quota di celle che questa regione vince. `0` la disattiva                                                                                                                                                                                                                                                                                                                                                                                                              |
| `minHeight`         | intero                                  | il pavimento del mondo                                                                                     | Fondo della fascia in cui esiste la regione                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `maxHeight`         | intero                                  | `48`                                                                                                       | Cima di quella fascia. Una cella il cui centro sta fuori dalla fascia non sceglie mai la regione                                                                                                                                                                                                                                                                                                                                                                       |
| `waterLevel`        | intero                                  | nessuno                                                                                                    | Fissa la falda acquifera dentro la regione a questa altezza, al posto degli acquiferi di lì. Resta sotto il livello del mare e almeno due blocchi sopra la lava profonda                                                                                                                                                                                                                                                                                               |
| `skyStone`          | blocco                                  | nessuno                                                                                                    | Il blocco della terra nel cielo dentro la regione, al posto di `skyStone` del bioma e del mondo                                                                                                                                                                                                                                                                                                                                                                        |
| `skyIslands`        | da -1.0 a 1.0                           | quello del bioma                                                                                           | Con quanta facilità la terra nel cielo dentro la regione si raccoglie in isole, sopra `skyIslands` del bioma e del mondo                                                                                                                                                                                                                                                                                                                                               |
| `skyThickness`      | da 0.0 a 8.0                            | quello del bioma                                                                                           | Quanto sono solide le isole nel cielo dentro la regione, sopra `skyThickness` del bioma e del mondo                                                                                                                                                                                                                                                                                                                                                                    |
| `dimensions`        | elenco di id di dimensioni              | tutte                                                                                                      | In quali dimensioni compare la regione, comprese quelle di un pack. Una regione con un `biome` lo mostra solo dove i biomi sono piazzati dal clima: l'overworld, il Nether e una dimensione del pack che eredita i biomi dell'overworld                                                                                                                                                                                                                                |
| `floorCover`        | blocco                                  | nessuno                                                                                                    | Sostituisce il blocco superiore dei pavimenti delle grotte dentro la regione                                                                                                                                                                                                                                                                                                                                                                                           |
| `floorChance`       | da 0.0 a 1.0                            | `1.0`                                                                                                      | Quanta parte del pavimento viene coperta                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ceilingCover`      | blocco                                  | nessuno                                                                                                    | Sostituisce i blocchi del soffitto delle grotte dentro la regione                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ceilingChance`     | da 0.0 a 1.0                            | `1.0`                                                                                                      | Quanta parte del soffitto                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `coverReplace`      | elenco di blocchi                       | i blocchi di pietra base, minerale, pietrisco, arenaria, terracotta, pietra dell'End e ossidiana del gioco | Cosa possono sostituire i rivestimenti. Un blocco elencato corrisponde solo a se stesso: `minecraft:stone` non copre anche andesite, ardesia profonda o tufo, quindi elenca ogni pietra che il pavimento può essere                                                                                                                                                                                                                                                    |
| `spawns`            | elenco                                  | nessuno                                                                                                    | Mob che compaiono dentro la regione, le stesse voci che accetta `spawns` di un bioma: `entity`, `type` (monster, creature, ambient o water), `weight` (`8`), `min` (`1`) e `max` (`4`) per la dimensione del gruppo. Un punto che vede il cielo è lasciato al bioma, come i rivestimenti                                                                                                                                                                               |
| `keepDefaultSpawns` | booleano                                | `false`                                                                                                    | `true`: mantiene l'elenco di spawn del bioma accanto a quello della regione. `false`: l'elenco della regione lo sostituisce interamente dentro la regione                                                                                                                                                                                                                                                                                                              |
| `structures`        | elenco                                  | nessuno                                                                                                    | Una struttura piazzata una volta per cella di regione, al centro della cella, agganciata al pavimento di una grotta, come il gioco dà a un bioma di grotta il suo punto di riferimento. Le voci sono modelli `namespace:name`, oppure `{ "structure": "...", "weight": 3 }` per scegliere fra diversi                                                                                                                                                                  |
| `structureChance`   | da 0.0 a 1.0                            | `1.0`                                                                                                      | La probabilità che ogni cella della regione ottenga davvero la sua struttura                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureLoot`     | `namespace:path`                        | nessuno                                                                                                    | La loot table da cui viene riempito ogni baule dentro una struttura piazzata la prima volta che viene aperto                                                                                                                                                                                                                                                                                                                                                           |
| `respawn`           | oggetto                                 | nessuno                                                                                                    | Riporta la struttura piazzata dopo che i giocatori l'hanno ripulita. [Strutture che ricompaiono](07-generating-the-world.md#strutture-che-ricompaiono)                                                                                                                                                                                                                                                                                                                 |
| `biome`             | nome del bioma                          | nessuno                                                                                                    | Il bioma che la regione riporta dentro il suo volume, scritto come bioma 3D. Dà alla regione i propri colori di fogliame, erba e acqua, la propria musica e i propri suoni ambientali, e permette alla ponderazione dello spawn vanilla di leggerlo. La superficie sopra non viene toccata, dato che si scrivono solo le celle che la regione occupa. Se omesso, la regione mantiene il bioma che la circonda e posa comunque i propri rivestimenti, strutture e spawn |
| `requires`          | elenco di id di mod o namespace di pack | nessuno                                                                                                    | La regione viene saltata a meno che siano presenti tutti                                                                                                                                                                                                                                                                                                                                                                                                               |
| `ambientSound`      | nome del suono                          | nessuno                                                                                                    | Un suono riprodotto ogni tanto per un giocatore dentro la regione, come i biomi del gioco aggiungono i propri suoni di grotta. Inviato dal server a quel solo giocatore                                                                                                                                                                                                                                                                                                |
| `soundChance`       | da 0.0 a 1.0                            | `0.0111`                                                                                                   | La probabilità a ogni tick che `ambientSound` venga riprodotto                                                                                                                                                                                                                                                                                                                                                                                                         |
| `particle`          | nome della particella                   | nessuno                                                                                                    | Una particella mostrata attorno a un giocatore dentro la regione, una delle particelle del gioco che non richiedono impostazioni proprie, come `minecraft:dripping_water`, `minecraft:happy_villager` o `minecraft:underwater`. Un nome di 1.12.2 come `dripWater` viene convertito insieme al suo pack. La mostra solo l'aria dentro la regione                                                                                                                       |
| `particleChance`    | da 0.0 a 1.0                            | `0.00625`                                                                                                  | La densità di particelle dei biomi moderni: circa 667 punti entro 16 blocchi per tick, contati a ogni passo di 10 tick, e questa quota mostra la particella. Il conteggio è limitato a 200 punti ogni 10 tick, quindi i valori sopra circa 0,03 non cambiano nulla                                                                                                                                                                                                     |

### Celle

*regioni di grotte*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Impostazione            | Tipo            | Predefinito | Cosa fa                                                                                                                                                                                                  |
| ----------------------- | --------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | intero, blocchi | `128`       | Quanto è larga una cella di regione                                                                                                                                                                      |
| `caveRegionCellsY`      | intero, blocchi | `64`        | Quanto è alta una cella di regione                                                                                                                                                                       |
| `caveRegionPlainWeight` | intero          | `4`         | Il peso del sottosuolo semplice, senza regione, nel sorteggio di ogni cella. Più alto lascia più sottosuolo senza alcuna regione: con una sola regione di peso 1, circa un quinto delle celle la ottiene |

Quanto sottosuolo resta semplice lo decide la chiave `terrain` `caveRegionPlainWeight`, valore predefinito `4`: con una sola regione di peso 1, circa un quinto delle celle ottiene la regione. I rivestimenti si applicano sotto un tetto, quindi una regione che arriva sopra terra non si vede mai in superficie. I rivestimenti funzionano in ogni grotta, qualunque generatore l'abbia scavata.

### Feature in una regione

*regioni di grotte*

Le feature si collegano tramite due chiavi sulle normali [voci di worldgen](07-generating-the-world.md#voci-di-worldgen). `caveRegions` elenca le regioni in cui una voce può generarsi, controllate nella posizione piazzata, quindi funghi, cristalli o qualsiasi altra cosa compaiono solo dentro la loro regione. `snap` sposta prima ogni tentativo in verticale fino alla superficie di grotta più vicina: `floor` per ciò che sta in piedi, `ceiling` per ciò che pende. Una regione simile alla dripstone non richiede forme nuove:

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

Il `replace` di `minecraft:air` è importante: ciò su cui una forma piazzata scrive viene controllato rispetto a `replace`, il cui valore predefinito è la pietra, quindi tutto ciò che viene costruito nello spazio aperto di una grotta richiede l'aria nell'elenco. La stessa voce con `"snap": "floor"` e senza `hanging` fa crescere le stalagmiti corrispondenti. Il filtro della regione funziona con ogni forma piazzata; `belt` e `field` piazzano con regole proprie e lo ignorano.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](06-the-world-1.md) · [Successivo →](07-generating-the-world.md)
