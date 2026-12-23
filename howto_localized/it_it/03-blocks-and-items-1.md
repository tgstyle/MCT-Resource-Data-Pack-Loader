[Indice](../../HOWTO.md#italiano) · [← Precedente](02-how-packs-work.md) · [Successivo →](03-blocks-and-items-2.md)

# Blocchi e oggetti

## Blocchi

*blocchi e oggetti*

`<namespace>/blocks/*.json`

Il percorso del file è il nome di registro del blocco, quindi `mypack/blocks/ruby_ore.json` registra `mypack:ruby_ore`. Le chiavi dentro `variants` nominano i valori di metadati di quel singolo blocco; non sono blocchi a sé.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono. Una chiave contrassegnata per un tipo viene letta solo da quel tipo.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Tipi

*blocchi*

| Tipo         | Cosa ottieni                                                                                                                                                                                                                                                                    |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Un blocco semplice. Usato quando `type` manca                                                                                                                                                                                                                                   |
| `ore`        | Rilascia qualcosa di diverso da sé, con fortuna e tocco di velluto                                                                                                                                                                                                              |
| `falling`    | Cade come sabbia o ghiaia                                                                                                                                                                                                                                                       |
| `slab`       | Inferiore, superiore e doppio, e due si uniscono in mano                                                                                                                                                                                                                        |
| `stairs`     | Angoli e pendenze gestiti al posto tuo                                                                                                                                                                                                                                          |
| `fence`      | Si collega ai vicini e alle recinzioni di altre mod                                                                                                                                                                                                                             |
| `pane`       | Si collega come i pannelli di vetro                                                                                                                                                                                                                                             |
| `wall`       | Si collega come i muretti di pietrisco, con la forma a pilastro                                                                                                                                                                                                                 |
| `door`       | Alta due blocchi, si apre a mano e risponde alla redstone. Usa una sola variante, perché il resto dei metadati contiene la cerniera, l'orientamento e se è aperta                                                                                                               |
| `trapdoor`   | Un'anta incernierata nella parte alta o bassa di un blocco, aperta a mano o con la redstone. Una sola variante: i metadati contengono l'orientamento, la metà e se è aperta                                                                                                     |
| `fence_gate` | Un cancello in una linea di recinzione, aperto a mano o con la redstone, e abbassato dove incontra un muretto. Una sola variante                                                                                                                                                |
| `banner`     | Uno stendardo su un palo o contro un muro, sedici rotazioni in piedi, con un disegno tuo. Registra un secondo blocco di nome `<name>_wall` per quello appeso                                                                                                                    |
| `ladder`     | Scalabile, piazzata contro un muro                                                                                                                                                                                                                                              |
| `torch`      | Posizionamento a muro e a terra, con una particella                                                                                                                                                                                                                             |
| `portway`    | Si aggiunge all'elenco delle tappe di chiunque lo usi e apre un menu per raggiungerne una qualsiasi, anche tra dimensioni diverse. La sua entità blocco conserva solo un nome                                                                                                   |
| `bell`       | Una campana come quella dei villaggi dalla 1.14 in poi: suona quando la si usa sul lato, con la redstone o quando un proiettile la colpisce, oscilla nel proprio telaio e fa brillare i predoni vicini. Una sola variante: i metadati contengono l'orientamento e come è appesa |
| `log`        | Ruota verso la faccia contro cui la piazzi ed è registrato come `logWood` nel dizionario dei minerali, così l'abbattimento degli alberi e Blast Plaster lo trattano come un tronco                                                                                              |
| `pillar`     | Ruota verso la faccia contro cui lo piazzi, come `log`, ma non viene registrato nel dizionario dei minerali, quindi l'abbattimento degli alberi e Blast Plaster lo ignorano                                                                                                     |
| `carpet`     | Uno strato sottile alto un sedicesimo di blocco, come il tappeto di vanilla. Non si può piazzare sopra l'aria e si rompe rilasciando il suo oggetto quando sparisce il blocco sotto                                                                                             |
| `leaves`     | Marcisce, si cesoia, si colora e rilascia un arboscello, ed è registrato come `treeLeaves` nel dizionario dei minerali                                                                                                                                                          |
| `sapling`    | Cresce in un albero o in una delle tue strutture                                                                                                                                                                                                                                |
| `crop`       | Cresce per stadi, rilascia un seme e un prodotto; con `tall`, alta più blocchi                                                                                                                                                                                                  |
| `flower`     | Una pianta di un blocco che sta sul terreno; con `tall`, alta più blocchi, piazzata tutta insieme                                                                                                                                                                               |
| `cane`       | Cresce verso l'alto in colonna, come le canne o il cactus                                                                                                                                                                                                                       |
| `vine`       | Si arrampica e pende ai lati dei blocchi                                                                                                                                                                                                                                        |
| `portal`     | Manda ciò che vi entra in un'altra dimensione                                                                                                                                                                                                                                   |
| `container`  | Contiene un inventario che un giocatore può aprire, di qualsiasi dimensione, e può riempirsi da sé da una loot table la prima volta che viene aperto. Si disegna come un normale blocco o come un baule, a seconda di ciò che chiede il pack                                    |

### Chiavi del file

*blocchi*

| Chiave                       | Obbligatorio                                   | Valore                                                             | Predefinito                                                                                                      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------------------- | ---------------------------------------------- | ------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | sì, a meno che `compressable` non indichi `of` | oggetto JSON da nome della variante a variante                     |                                                                                                                  | Una voce per ogni valore di metadati. La chiave dà il nome a quel valore nel blockstate, nel percorso del modello e nella chiave di lingua. Il nome di registro deriva dal percorso del file stesso                                                                                                                                                                                                                                                                                                               |
| `type`                       | no                                             | uno dei tipi qui sopra                                             | `basic`                                                                                                          | Quale forma assume il blocco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `material`                   | no                                             | uno dei [materiali dei blocchi](11-reference.md#elenchi-di-valori) | `rock`; `banner`: `wood`                                                                                         | Comportamento di estrazione, pistoni, fuoco e liquidi                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `soundType`                  | no                                             | uno dei [tipi di suono](11-reference.md#elenchi-di-valori)         | `stone`; `wood` per un `log`, `plant` per `leaves` e un `crop`, quello del `modelBlock` per `stairs` e un `wall` | Passi, rottura e posa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `mapColor`                   | no                                             | uno dei [colori della mappa](11-reference.md#elenchi-di-valori)    | dal materiale                                                                                                    | Come appare su una mappa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `harvestTool`                | no                                             | `pickaxe`, `axe`, `shovel`                                         | `pickaxe`                                                                                                        | Quale strumento lo raccoglie                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `harvestToolLevel`           | no                                             | intero, 0 o più                                                    | `0`                                                                                                              | 0 legno, 1 pietra, 2 ferro, 3 diamante, e più alto per gli strumenti di un materiale con `harvestLevel` più alto                                                                                                                                                                                                                                                                                                                                                                                                  |
| `silkHarvest`                | no                                             | booleano                                                           | `true`                                                                                                           | `true`: il tocco di velluto restituisce il blocco stesso. `false`: non lo restituisce                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `opensWith`                  | no                                             | id dell'oggetto                                                    | nessuno                                                                                                          | Rende il blocco una cassaforte: rompendolo rilascia il blocco stesso, e un clic destro con l'oggetto indicato ne consuma uno, riproduce il suono di rottura del blocco, paga l'elenco `drops` della variante e rimuove il blocco. Qualsiasi altro clic mostra nella barra delle azioni la riga `tile.<pack>:<block>.<variant>.locked` dai file di lingua                                                                                                                                                          |
| `openSound`                  | no                                             | nome del suono                                                     | il suono di rottura                                                                                              | Cosa riproduce una cassaforte quando viene aperta al posto del suo suono di rottura                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `expDrop`                    | no                                             | oggetto JSON con `min` e `max`                                     | nessuno                                                                                                          | Esperienza rilasciata alla rottura senza tocco di velluto                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creativeTab`                | no                                             | nome della scheda                                                  | nessuno                                                                                                          | La scheda in cui compare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `renderLayer`                | no                                             | `solid`, `cutout`, `cutout_mipped`, `translucent`                  | adatto al tipo                                                                                                   | Come viene disegnato. Per impostazione predefinita, `cutout_mipped` per `pane` e per `leaves`, `cutout` per `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` e `bell`, `translucent` per `portal`, altrimenti `solid` (oppure `cutout` se `opaque` è false). Vale anche per un modello che fornisci tu; un valore che imposti ha la precedenza                                                                                                                                          |
| `opaque`                     | no                                             | booleano                                                           | `true`                                                                                                           | `true`: blocca del tutto vista e luce. `false`: vista e luce lo attraversano; il valore predefinito è `false` per `sapling`, `flower`, `crop`, `cane` e `vine`                                                                                                                                                                                                                                                                                                                                                    |
| `fullCube`                   | no                                             | booleano                                                           | uguale a `opaque`                                                                                                | `true`: riempie l'intero spazio. `false`: non lo riempie                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lightOpacity`               | no                                             | da 0 a 255                                                         | `255` se opaco, altrimenti `0`                                                                                   | Quanta luce assorbe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `slipperiness`               | no                                             | decimale                                                           | `0.6`                                                                                                            | Il ghiaccio è `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `flammability`               | no                                             | intero                                                             | `0`                                                                                                              | Con quanta facilità il fuoco lo consuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `fireSpread`                 | no                                             | intero                                                             | `0`                                                                                                              | Con quanta facilità il fuoco si propaga da esso                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantPower`               | no                                             | numero da 0 a 15                                                   | `0`                                                                                                              | Quanta potenza questo blocco aggiunge al tavolo per incantesimi quando sta nell'anello attorno al tavolo, come fanno le librerie. Una libreria vale `1`, e il tavolo legge al massimo 15 di potenza in tutto.                                                                                                                                                                                                                                                                                                     |
| `explosionResistanceDivisor` | no                                             | decimale                                                           | `1.0`                                                                                                            | Divide la `resistance` di ogni variante contro le esplosioni                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `modelBlock`                 | no                                             | nome del blocco                                                    | `minecraft:stone`                                                                                                | Blocco di cui si prende in prestito il modello quando il tuo non ne ha uno                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `modelMeta`                  | no                                             | intero                                                             | `0`                                                                                                              | Quale variante di quel modello                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `itemModel`                  | no                                             | `state`, `item`                                                    | `state`                                                                                                          | `state` segue il blockstate, `item` cerca un proprio file                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `tint`                       | no                                             | `biome`, `none`, oppure un colore esadecimale                      | nessuno                                                                                                          | Per essere visibile serve un `tintindex` nel modello                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `plantTypes`                 | no                                             | elenco di [tipi di pianta](11-reference.md#elenchi-di-valori)      | nessuno                                                                                                          | Cosa può essere piantato su di esso                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `behavesAs`                  | no                                             | elenco di `till`, `path`, `bush`, `animals`                        | nessuno                                                                                                          | Comportamenti vanilla da assumere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `blocksSpawns`               | no                                             | oggetto con `radius`, `mobs`, `entities`                           | nessuno                                                                                                          | Gli spawn naturali di mob entro `radius` da questo blocco vengono bloccati. Vedi [Schermi contro spawn e meteo](#schermi-contro-spawn-e-meteo)                                                                                                                                                                                                                                                                                                                                                                    |
| `blocksWeather`              | no                                             | oggetto con `radius`                                               | nessuno                                                                                                          | Pioggia e neve si fermano nelle colonne entro `radius` da questo blocco. Vedi [Schermi contro spawn e meteo](#schermi-contro-spawn-e-meteo)                                                                                                                                                                                                                                                                                                                                                                       |
| `bounds`                     | no                                             | elenco di sei numeri, da 0 a 1                                     | blocco intero                                                                                                    | Il contorno su cui miri, come `[x1, y1, z1, x2, y2, z2]`, e anche il riquadro di collisione, a meno che `collision` non ne imposti uno proprio                                                                                                                                                                                                                                                                                                                                                                    |
| `collision`                  | no                                             | `false`, oppure un elenco di sei numeri, da 0 a 1                  | quello del blocco                                                                                                | Ciò contro cui urtano e su cui stanno in piedi le entità, come `[x1, y1, z1, x2, y2, z2]`. `false`: le attraversano. Un riquadro o un valore non valido viene registrato nel log e ignorato                                                                                                                                                                                                                                                                                                                       |
| `speedFactor`                | no                                             | numero, 0 o più                                                    | `1`                                                                                                              | A ogni tick in cui un'entità si trova sul blocco, la sua velocità viene moltiplicata per questo valore. Sotto `1` la rallenta, sopra `1` la accelera                                                                                                                                                                                                                                                                                                                                                              |
| `jumpFactor`                 | no                                             | numero, 0 o più                                                    | `1`                                                                                                              | Moltiplica il salto di un mob o di un giocatore che salta dal blocco. `0` impedisce di saltare. Slime e cavalli montati lo ignorano                                                                                                                                                                                                                                                                                                                                                                               |
| `requires`                   | no                                             | elenco di id di mod o namespace di pack                            | nessuno                                                                                                          | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `particle`                   | solo torcia                                    | `none`, `flame`, `colored`                                         | `flame`                                                                                                          | La particella sopra una torcia; per le particelle su qualsiasi blocco vedi `particles`                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `particleColor`              | solo torch                                     | colore esadecimale                                                 | `FFFFFF`                                                                                                         | Usato quando `particle` è `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `smoke`                      | solo torch                                     | booleano                                                           | `true`                                                                                                           | `true`: fa fumo. `false`: non ne fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `contactDamage`              | no                                             | oggetto                                                            | nessuno                                                                                                          | Danneggia ciò che sta sul blocco. Vedi [Danno da contatto e particelle](#danno-da-contatto-e-particelle)                                                                                                                                                                                                                                                                                                                                                                                                          |
| `particles`                  | no                                             | elenco di oggetti                                                  | nessuno                                                                                                          | Particelle che il blocco emette da solo, per qualsiasi tipo. Vedi [Danno da contatto e particelle](#danno-da-contatto-e-particelle)                                                                                                                                                                                                                                                                                                                                                                               |
| `randomTick`                 | no                                             | oggetto                                                            | nessuno                                                                                                          | Il blocco diventa un altro blocco al proprio tick casuale. `becomes` è lo stato di blocco che diventa (obbligatorio), `chance` la probabilità per tick casuale (da `0` a `1`, predefinito `1`) e `sound` un suono riprodotto al blocco quando cambia (predefinito nessuno). Il `randomTickSpeed` del mondo deve essere sopra 0. Vale per i blocchi semplici e i tipi costruiti su di essi, non per piante, fluidi o altri tipi con un proprio tick. Un blocco con `spreadsOnto` continua a diffondersi come prima |
| `detector`                   | no                                             | nome, come `gate_sensor`                                           | nessuno                                                                                                          | Fa segnalare al blocco le variazioni di redstone. Riceve uno stato di blocco `powered`, che si accende e si spegne quando il segnale di redstone lo raggiunge e lo lascia, e fa scattare un evento `detector_change`. Funziona solo sui blocchi `basic`, `ore` e `container`, con al massimo 8 varianti (meta da 0 a 7). Altrimenti RDPL registra un errore e ignora `detector`, mantenendo le varianti                                                                                                           |
| `detectorOnPlace`            | no                                             | booleano                                                           | `false`                                                                                                          | Solo con `detector`. `true`: piazzare il blocco fa scattare anche `detector_change`, che sia alimentato o no. `false`: scatta solo quando la sua energia cambia più avanti                                                                                                                                                                                                                                                                                                                                        |
| `leafSapling`                | solo leaves                                    | nome del blocco                                                    | nessuno                                                                                                          | L'arboscello che rilasciano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `leafSaplingChance`          | solo leaves                                    | intero                                                             | `5`                                                                                                              | Probabilità in percentuale, da 0 a 100, che una foglia rotta rilasci l'arboscello. Più è alta, più spesso lo rilascia, e ogni livello di fortuna ne aggiunge 2                                                                                                                                                                                                                                                                                                                                                    |
| `seed`                       | solo crop                                      | nome dell'oggetto                                                  | `minecraft:wheat_seeds`                                                                                          | L'oggetto che lo pianta e ciò che rilascia una coltura non matura                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `produce`                    | solo crop                                      | nome dell'oggetto                                                  | `minecraft:wheat`                                                                                                | Cosa produce la raccolta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `maxAge`                     | solo crop                                      | intero                                                             | `7`                                                                                                              | Quanti stadi di crescita                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `growth`                     | solo plants                                    | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Crescita](#crescita)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `tall`                       | crop, flower                                   | oggetto                                                            | nessuno                                                                                                          | Alta più blocchi. Vedi [Piante alte](#piante-alte)                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sapling`                    | solo sapling                                   | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Arboscelli](#arboscelli)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `needsOxygen`                | crop, flower, sapling, leaves                  | booleano                                                           | `true`                                                                                                           | `true`: con GalaxySpace, un `crop`, `flower`, `sapling` o `leaves` appassisce dove non c'è ossigeno. `false`: non appassisce per mancanza di ossigeno. Vedi [Ossigeno](#ossigeno)                                                                                                                                                                                                                                                                                                                                 |
| `portal`                     | solo portal                                    | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Portali e varchi](06-the-world-2.md#portali-e-varchi)                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `container`                  | solo container                                 | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Contenitori](#contenitori)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway`                    | solo portway                                   | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Passaggi](#passaggi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bell`                       | solo bell                                      | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Campane](#campane)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `tagged`                     | no                                             | `true` o `false`                                                   | `true`                                                                                                           | Solo per `log`: `false` lascia il blocco fuori dal nome `logWood` del dizionario dei minerali, cosa che fa già `pillar`                                                                                                                                                                                                                                                                                                                                                                                           |
| `weight`                     | no                                             | numero da 0 in su                                                  | nessuno                                                                                                          | Peso portato dell'oggetto del blocco, nell'unità dei file dei pesi. Prevale su ogni voce dei file dei pesi. Vedi [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                                                                                                                                                                                                                           |

Un blocco con `detector` segnala le variazioni di redstone agli script, come [evento `detector_change`](09-control-1.md#eventi-di-script). Il suo stato `powered` viene salvato con il mondo, quindi un riavvio non fa perdere nulla. Entrambi gli stati si disegnano con la variante che il file blockstate già indica, e il modello è lo stesso per ciascuno, quindi il blockstate non ha bisogno di varianti `powered`. Un rilevatore posto accanto a una fonte di energia la registra come alimentata senza far scattare l'evento, a meno che `detectorOnPlace` non sia `true`. Aggiungere `detector` a blocchi già piazzati li carica non alimentati, e segnalano al loro prossimo aggiornamento di vicinato. Rimuovere `detector` da un pacchetto mentre un rilevatore è alimentato carica quel blocco come segnaposto senza variante con nome, quindi spegni i rilevatori prima di rimuovere la chiave.

### Danno da contatto e particelle

*blocchi*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Ogni tipo di blocco accetta entrambe le chiavi, tranne i fluidi (usa le loro chiavi `creatures`). `contactDamage` danneggia le creature viventi che stanno sul blocco, come fa la magma vanilla: ogni `every` tick ciascuna subisce `amount` di `damageType`. Anche un giocatore accovacciato viene danneggiato, a meno che `sneakSafe` non sia `true`, come avviene per la magma. Oggetti e altre entità non viventi non vengono danneggiati. `particles` disegna ogni voce su ogni client vicino al blocco, qualche volta al secondo: con la `chance` indicata, `count` particelle di `type` in un punto casuale entro `spread` blocchi dal centro del blocco, sopra la sua faccia superiore. `contactDamage` o `particles` propri di una variante sostituiscono quelli del file. I livelli compressi non copiano nessuno dei due.

| Chiave                          | Obbligatoria | Valori                  | Predefinito | Significato                                                                                                                |
| ------------------------------- | ------------ | ----------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | no           | decimale, da 0 a 1000   | `1.0`       | Danno per colpo; `0` significa nessuno                                                                                     |
| `contactDamage.damageType`      | no           | testo                   | `hot_floor` | Fonte del danno: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, oppure un nome tuo      |
| `contactDamage.every`           | no           | intero in tick, 1 o più | `20`        | Tick tra i colpi                                                                                                           |
| `contactDamage.skipsFireImmune` | no           | `true` o `false`        | `true`      | `true`: le creature immuni al fuoco non vengono danneggiate                                                                |
| `contactDamage.sneakSafe`       | no           | `true` o `false`        | `false`     | `true`: un giocatore accovacciato non viene danneggiato                                                                    |
| `particles[].type`              | sì           | nome di particella      |             | La particella, con i nomi che la chiave `particle` di uno stile di cuore accetta; una che richiede argomenti viene saltata |
| `particles[].chance`            | no           | decimale, da 0 a 1      | `0.2`       | Probabilità di una nuvola a ogni animazione del blocco da parte del gioco                                                  |
| `particles[].count`             | no           | intero, da 1 a 16       | `1`         | Particelle per nuvola                                                                                                      |
| `particles[].spread`            | no           | decimale, da 0 a 4      | `0.5`       | Quanto lontano dal centro, e quanto sopra la faccia superiore, compaiono                                                   |

### Strati compressi

*blocchi*

`compressable` impila strati sulla variante con il valore di metadati più basso di un file di blocco. Quella variante è lo strato 0, e per ogni file si crea un solo insieme di strati. Gli strati da 1 a 16 prendono i metadati da 0 a 15 di `<name>_compressed`, mentre gli strati da 17 a 20 prendono metadati di `<name>_compressed_2`. Durezza e resistenza crescono con ogni strato, ogni strato rilascia se stesso, e strumento e suono vengono dalla base.

Ogni strato riceve anche un nome nel dizionario dei minerali, `compressed<Name><n>x`, e una texture più scura di quella sotto, con una cornice che cresce. Una base che brucia dà a ogni strato dieci volte il tempo di combustione dello strato sottostante.

Un blocco `container` o un blocco con `detector` non può fare da base, perché gli strati sono blocchi semplici senza nessuno dei due. RDPL registra un errore e non crea strati per esso.

Un file senza un blocco proprio può comprimere un oggetto, con `item`. Lo strato 0 è allora un blocco che RDPL crea: nove oggetti lo creano con la craftatura, e da lui si ottengono di nuovo nove. Prende i metadati 0 di `<name>_compressed`, quindi quel blocco contiene gli strati da 0 a 15 e `<name>_compressed_2` il resto. La sua texture è quella dell'oggetto stesso su uno sfondo del colore dell'oggetto, scurita. Come in Additional Compression, lo strato 0 ha durezza 6 e brucia dieci volte più a lungo di un oggetto, e i nomi nel dizionario dei minerali partono da `compressed<Name>1x` per lo strato 0, così un file con il nome dell'oggetto riceve gli stessi nomi usati da Additional Compression.

Per disegnare tu stesso gli strati, inserisci un PNG dove RDPL ne disegnerebbe uno: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, dove `<namespace>` è il namespace del file e `<n>` è il numero dello strato. RDPL disegna solo gli strati che i tuoi pacchetti non forniscono, quindi puoi sostituire uno strato o tutti. Per mantenere l'oscuramento e la cornice di RDPL ma partire da un'immagine diversa, assegna invece al file una `texture`: ogni strato viene costruito a partire da essa.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Chiave    | Obbligatorio                   | Valore                              | Predefinito        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------- | ------------------------------ | ----------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sì, facoltativo con `item`     | da 1 a 20                           |                    | Quanti strati costruire sopra lo strato 0. Con `item`, ometterlo dà solo il blocco di X. Abbassarlo più tardi lascia i blocchi piazzati; i loro metadati scendono allo strato più alto rimasto                                                                                                                                                                                                                    |
| `of`      | solo senza `variants` e `item` | `id` o `id:meta`, meta da 0 a 15    | nessuno            | Il blocco da comprimere in un file senza `variants`: un blocco di un altro mod, un blocco vanilla o un blocco definito da un pack                                                                                                                                                                                                                                                                                 |
| `item`    | solo senza `variants` e `of`   | `id` o `id:meta`, meta da 0 a 32766 | nessuno            | L'oggetto da comprimere in un file senza `variants`: un oggetto di un altro mod o un oggetto vanilla. Lo strato 0, il blocco di X, è un blocco semplice che RDPL crea con nove di essi; è la base su cui si costruiscono gli strati compressi, come il ciottolo per `of`, e non viene contato in `layers`                                                                                                         |
| `texture` | no                             | percorso della texture              | modello della base | La texture di base da cui sono costruiti gli strati, al posto di quella che RDPL legge dal modello della base o dell'oggetto. Necessaria per un `item` con una meta diversa da 0                                                                                                                                                                                                                                  |
| `recipes` | no                             | booleano                            | `true`             | Aggiunge le ricette `<name>_compress_<n>` e `<name>_decompress_<n>`: nove dello strato n-1 in una griglia 3x3 diventano uno dello strato n, e uno torna a nove. Per un `item`, `_compress_0` e `_decompress_0` trasformano nove oggetti nello strato 0 e viceversa. `false` non aggiunge nessuna delle due                                                                                                        |
| `weight`  | no                             | `none` o `scaled`                   | `none`             | `scaled` dà a ogni strato il peso della base moltiplicato per nove per ogni livello di compressione, cioè il peso dei nove oggetti che rappresenta, poi nove volte quello per lo strato successivo. Il peso base è quello che il [sistema dei pesi](04-crafting-loot-and-trade.md#pesi-degli-oggetti) assegna al blocco o oggetto base, incluso il peso predefinito. `none` lascia gli strati al peso predefinito |

### Chiavi delle varianti

*blocchi*

| Chiave          | Obbligatorio | Valore                                     | Predefinito        | Cosa fa                                                                                                                                                 |
| --------------- | ------------ | ------------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | sì           | da 0 a 15                                  |                    | Il valore di metadati che questa variante rivendica                                                                                                     |
| `hardness`      | no           | decimale                                   | `1.0`              | Quanto ci vuole a romperlo. L'ossidiana è `50`, `-1` è infrangibile                                                                                     |
| `resistance`    | no           | decimale                                   | `5.0`              | Resistenza alle esplosioni                                                                                                                              |
| `light`         | no           | da 0 a 15                                  | `0`                | Luce emessa                                                                                                                                             |
| `harvestLevel`  | no           | intero, 0 o più                            | `0`                | Sovrascrive il livello dello strumento per questa variante. Sopra 3 lo estrae solo uno strumento il cui `harvestLevel` del materiale è altrettanto alto |
| `rarity`        | no           | `common`, `uncommon`, `rare`, `epic`       | `common`           | Colore del nome nel tooltip                                                                                                                             |
| `maxSize`       | no           | da 1 a 64                                  | `64`               | Dimensione della pila                                                                                                                                   |
| `oreDict`       | no           | elenco di nomi del dizionario dei minerali | nessuno            | Nomi del dizionario dei minerali con cui è registrata questa variante                                                                                   |
| `drops`         | no           | elenco di drop                             | rilascia se stesso | Cosa si ottiene rompendolo                                                                                                                              |
| `contactDamage` | no           | oggetto                                    | quello del file    | Sostituisce `contactDamage` del file per questa variante; `{ "amount": 0 }` lo disattiva                                                                |
| `particles`     | no           | elenco di oggetti                          | quello del file    | Sostituisce `particles` del file per questa variante; `[]` le disattiva                                                                                 |
| `container`     | no           | oggetto con `rows` e `columns`             | quello del file    | Su un blocco contenitore, la dimensione propria di questa variante. Vedi [Contenitori](#contenitori)                                                    |

**I metadati sono permanenti.** Il numero che una variante rivendica viene scritto in ogni mondo salvato che la contiene. Rinumerare o riordinare le varianti in seguito trasforma i blocchi piazzati in qualcos'altro. Aggiungi le nuove varianti in fondo e non riutilizzare mai un numero.

Un blocco `basic` può contenere sedici varianti; uno `slab` otto; `log` e `leaves` quattro, perché i flag dell'asse e del decadimento richiedono bit propri; i tipi a stato singolo ne contengono una.

### Drop

*blocchi*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Chiave        | Obbligatorio | Valore                   | Predefinito                                     | Cosa fa                                                                                                                                                                                                                                                                                                                      |
| ------------- | ------------ | ------------------------ | ----------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | uno dei due  | nome di blocco o oggetto |                                                 | Ciò che viene lasciato cadere                                                                                                                                                                                                                                                                                                |
| `entity`      | uno dei due  | nome di entità           |                                                 | Un'entità liberata quando il blocco si rompe, al posto di un oggetto                                                                                                                                                                                                                                                         |
| `meta`        | no           | intero                   | `0`                                             | Quale variante                                                                                                                                                                                                                                                                                                               |
| `amount`      | no           | intero o intervallo      | `1`                                             | Quanti                                                                                                                                                                                                                                                                                                                       |
| `chance`      | no           | da 0 a 100               | `100`, oppure `0` quando `guaranteed` è `false` | Con che frequenza avviene il drop                                                                                                                                                                                                                                                                                            |
| `weight`      | no           | intero                   | `0`                                             | Sopra zero, la voce entra in un insieme che produce esattamente un drop. Vedi sotto                                                                                                                                                                                                                                          |
| `bonusChance` | no           | elenco di interi         | nessuno                                         | Elenco di probabilità in percentuale, una per livello di fortuna a partire da nessuna fortuna. Ognuna è la probabilità che il drop esca ancora una volta, nella stessa quantità, tirata con gli stessi dadi di `chance`, così non aggiunge mai più di uno in più. L'ultima voce vale anche per i livelli di fortuna più alti |
| `guaranteed`  | no           | booleano                 | `true`                                          | Scorciatoia legacy per `chance`. `true` vale `100`, `false` vale `0`                                                                                                                                                                                                                                                         |

Ogni voce senza `weight` viene decisa per conto proprio, quindi un blocco con tre voci può lasciar cadere tutte e tre, oppure nessuna. Dai un `weight` alle voci e smettono di essere indipendenti: formano un unico insieme, di cui ogni volta che il blocco si rompe ne viene scelta esattamente una, con probabilità proporzionali ai pesi. Qui sopra, diamante e smeraldo condividono un insieme con peso da uno a quattro, quindi ne esce sempre uno dei due e lo smeraldo esce quattro volte su cinque, mentre il rubino e il carbone sono decisi separatamente e il pesciolino d'argento è un caso a sé. Oggetti ed entità formano insiemi separati, quindi un oggetto con peso e un'entità con peso non competono tra loro.

Una voce che indica un'`entity` ne libera una nel punto in cui si trovava il blocco, orientata in una direzione casuale, e un mob riceve il suo normale trattamento di spawn per la difficoltà locale, quindi arriva con l'equipaggiamento e gli effetti che avrebbe avuto. `amount` decide quanti, `chance` con che frequenza, `weight` la inserisce nell'insieme delle entità. Succede nel momento in cui il blocco si rompe, in qualunque modo si sia rotto, quindi un'esplosione o un pistone le liberano proprio come un piccone. `meta`, `bonusChance` e la fortuna non significano nulla per un'entità e vengono ignorati.

Un drop che indica sia un `block` sia un'`entity` usa l'entità e lo segnala nel log.

### Crescita

*blocchi*

Per `crop`, `flower`, `cane` e `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Chiave            | Obbligatorio | Valore                                  | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                |
| ----------------- | ------------ | --------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | no           | intero                                  | `16`        | Fasi di crescita prima di essere completo                                                                                                                                                                                                                                                                                              |
| `spread`          | no           | intero                                  | `0`         | Solo `vine`. `0` o `1` disattiva la diffusione laterale. Oltre, una liana si diffonde di un blocco di lato solo finché ce ne sono meno di questo numero della stessa liana, lei compresa, entro due blocchi di lato e uno sopra o sotto; un numero più alto la fa quindi crescere più fitta. Non arriva mai oltre il blocco successivo |
| `maxHeight`       | no           | intero                                  | `3`         | Solo canna. Quanto diventa alta la colonna                                                                                                                                                                                                                                                                                             |
| `drop`            | no           | nome di oggetto                         | nessuno     | Cosa lascia cadere quando viene rotto                                                                                                                                                                                                                                                                                                  |
| `dropCount`       | no           | intero                                  | `1`         | Quanti                                                                                                                                                                                                                                                                                                                                 |
| `chance`          | no           | intero, 1 o più                         | `1`         | Solo colture. Un tick casuale passa al tiro di crescita vanilla solo una volta su questo numero, quindi lo moltiplica, non lo sostituisce. `4` fa crescere la coltura a circa un quarto della velocità che avrebbe senza la chiave. I valori sotto 1 valgono 1. Il concime d'osso lo ignora                                            |
| `produceCount`    | no           | intero, oppure `{ "min": 0, "max": 2 }` | `1`         | Solo colture. Quanti oggetti da raccolto dà una coltura completamente cresciuta, tirati a ogni raccolto. Un `min` di 0 può non dare nulla. I semi non cambiano. Con `tall` e `produceFrom: all`, anche ogni parte matura tira il dado.                                                                                                 |
| `needsSky`        | no           | booleano                                | `false`     | `true`: cresce solo dove il cielo è visibile. `false`: non serve il cielo                                                                                                                                                                                                                                                              |
| `needsWater`      | no           | booleano                                | `false`     | `true`: cresce solo vicino all'acqua. `false`: l'acqua non conta                                                                                                                                                                                                                                                                       |
| `waterRange`      | no           | intero                                  | `1`         | A che distanza può trovarsi quell'acqua                                                                                                                                                                                                                                                                                                |
| `damage`          | no           | booleano                                | `false`     | `true`: ferisce ciò che lo tocca. `false`: non lo fa                                                                                                                                                                                                                                                                                   |
| `damageAmount`    | no           | decimale, mezzi cuori                   | `1.0`       | Quanto fa male                                                                                                                                                                                                                                                                                                                         |
| `breaksNeighbors` | no           | booleano                                | `false`     | `true`: rompe i blocchi piazzati accanto a sé, come il cactus. `false`: non lo fa                                                                                                                                                                                                                                                      |

### Piante alte

*blocchi*

Un oggetto `tall` rende una coltura o un fiore una pianta alta più blocchi. Una coltura cresce salendo attraverso le sue parti man mano che invecchia, e un fiore viene piazzato tutto insieme, come una pianta doppia vanilla.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Chiave        | Richiesta | Valore                                                                           | Predefinito                                 | Cosa fa                                                                                                                                                                                                                                                                                                                     |
| ------------- | --------- | -------------------------------------------------------------------------------- | ------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | no        | oggetto                                                                          | nessuno                                     | Presente: la pianta è alta `parts` blocchi da adulta. Assente: è un solo blocco                                                                                                                                                                                                                                             |
| `parts`       | no        | intero da `2` a `4`                                                              | `3`                                         | Altezza in blocchi. Registra `<name>_part1` fino a `<name>_part<parts - 1>` accanto alla base. Un valore fuori dall'intervallo viene riportato ai suoi estremi                                                                                                                                                              |
| `rise`        | no        | elenco di `parts - 1` interi, ciascuno da `1` a `maxAge`, strettamente crescenti | `ceil(maxAge * n / parts)` per la parte `n` | Solo coltura. L'età della base a cui compare la parte `n`. Un elenco errato è un errore nel log e si usa il valore predefinito                                                                                                                                                                                              |
| `produceFrom` | no        | `base` o `all`                                                                   | `base`                                      | Solo coltura. `base`: solo la base rilascia prodotto e semi, le parti non rilasciano nulla. `all`: ogni parte del tutto cresciuta rilascia anche un prodotto                                                                                                                                                                |
| `regrow`      | no        | booleano                                                                         | `false`                                     | Solo coltura. `false`: rompere una parte qualsiasi distrugge tutta la pianta. `true`: rompere la parte `n` sopra la base rimuove le parti da `n` in su e porta l'età della base a `rise[n-1] - 1`, così ricrescono. Un taglio non rompe mai la base, quindi abbinalo a `produceFrom: all` o il taglio non dà alcun prodotto |

`opaque: false` è obbligatorio, dato che una coltura di contenuto senza di esso si stacca da sola, e le parti leggono lo stesso file di blocco. `seed` e `produce` mantengono il loro significato, e `growth.soil` e il `soil` dell'oggetto seme decidono ancora su cosa sta la base. Le parti non hanno bisogno né di terreno né di luce.

**Ogni tipo reagisce a `tall` a modo suo.**

| Tipo                      | Con `tall`                                                                                                                                                                                                                                                          |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | Le parti salgono con l'età della base, alle età di `rise`                                                                                                                                                                                                           |
| `flower`                  | Ogni parte viene piazzata subito, e `rise`, `regrow` e `produceFrom` vengono ignorati con un avviso nel log. Il piazzamento richiede blocchi liberi sopra, come per una pianta doppia vanilla, altrimenti fallisce. L'oggetto della base viene rilasciato una volta |
| `cane`, `vine`, `sapling` | Non supportato: `tall` viene ignorato con un avviso. Una canna e una liana fanno già crescere una colonna fino a `growth.maxHeight`, e un sapling diventa un albero                                                                                                 |

**Come cresce una coltura.** Solo la base riceve i tick e prende luce, terreno e crescita dall'ambiente come senza `tall`. Quando la sua età cambia, per un tick o con la farina d'ossa, si ferma sotto la prima parte il cui blocco sopra è occupato, e riprova ai tick successivi. Ogni parte viene poi impostata o piazzata con l'età della base appena questa raggiunge la sua età di `rise`. Una parte persa al bordo di un chunk o per un comando torna al tick successivo della base. Una base piazzata dalla generazione del mondo o da un comando a un'età adulta riceve le sue parti allo stesso modo.

**Come si rompe.** Una parte sta in piedi solo sulla base o sulla parte sotto di essa. Rompere qualsiasi cosa sotto una parte la fa cadere, per qualunque causa, e ogni parte rilascia il suo bottino secondo la propria regola, una volta. Con `regrow` impostato a `false`, un giocatore che rompe una parte rompe anche la base; una parte persa in altro modo viene rifatta dalla base. Rompere in Creativa non rilascia nulla. La farina d'ossa usata su una parte qualsiasi agisce sulla base.

**Riquadro e aspetto.** Nessuna parte ha collisione. La base mantiene il riquadro della coltura vanilla per età fino alla sua prima età di `rise`, poi è un blocco pieno, e una parte è un blocco pieno rientrato di due pixel per lato. Prendi blocco su una parte dà il seme, o l'oggetto della base su un fiore. Ogni parte ha il proprio blockstate e i propri modelli, vedi [Blockstate per tipo](#blockstate-per-tipo); disegna lo stelo sulla base e sulle parti di mezzo, e la spiga in cima.

### Diffusione

*blocchi*

Per i blocchi `basic` e `ore`. Un blocco che indica i blocchi su cui si diffonde si comporta come l'erba che si diffonde sulla terra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Chiave        | Obbligatorio | Valore                   | Predefinito | Cosa fa                                                                |
| ------------- | ------------ | ------------------------ | ----------- | ---------------------------------------------------------------------- |
| `spreadsOnto` | no           | elenco di nomi di blocco | nessuno     | Blocchi su cui si diffonde. Il primo è ciò in cui torna a trasformarsi |

Il blocco riceve random tick e segue l'erba vanilla. Dove la luce sopra di esso è 9 o più, fa quattro tentativi per tick in un punto casuale fino a un blocco per lato e da tre blocchi sotto a uno sopra. Il punto si trasforma in questo blocco se è un blocco elencato, la luce sopra il punto è 4 o più e il blocco sopra di esso blocca al massimo 2 di luce. Dove la luce sopra di esso è inferiore a 4 e il blocco sopra di esso blocca più di 2 di luce, torna a trasformarsi nel primo blocco elencato. `minecraft:dirt` è solo la terra semplice; i metadati vanno in una terza parte, quindi `minecraft:dirt:1` è terra grezza.

### Arboscelli

*blocchi*

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

Una `structure` sostituisce l'albero generato con uno dei tuoi modelli, ed è il modo per costruire qualcosa che un generatore non può, e nel blocco non serve scrivere nient'altro. Indica invece più strutture sotto `structures` e l'arboscello ne sceglie una a ogni crescita, così un bosco non è lo stesso albero ripetuto all'infinito:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Chiave       | Obbligatorio | Valore                   | Predefinito        | Cosa fa                                                                                                                                                                                        |
| ------------ | ------------ | ------------------------ | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | no           | elenco di nomi di blocco | nessuno            | Su cosa può crescere                                                                                                                                                                           |
| `stages`     | no           | intero                   | `2`                | Fasi di crescita prima di diventare un albero                                                                                                                                                  |
| `chance`     | no           | intero                   | `7`                | Una su N per random tick                                                                                                                                                                       |
| `light`      | no           | da 0 a 15                | `9`                | Livello di luce necessario                                                                                                                                                                     |
| `log`        | no           | nome di blocco           | `minecraft:log`    | Blocco del tronco                                                                                                                                                                              |
| `leaves`     | no           | nome di blocco           | `minecraft:leaves` | Blocco delle foglie                                                                                                                                                                            |
| `height`     | no           | intero                   | `4`                | Altezza del tronco                                                                                                                                                                             |
| `structure`  | no           | `namespace:name`         | nessuno            | Cresce in questo modello invece che in un albero generato                                                                                                                                      |
| `structures` | no           | elenco                   | nessuno            | Più modelli in cui crescere, uno scelto a ogni crescita. Ogni voce è `{ "structure": "namespace:name", "weight": 3 }`, oppure un nome semplice per probabilità uguali. Sovrascrive `structure` |

**Crescita degli alberi.** Dai all'arboscello una lista `trees` e non fa più cadere il suo albero in un pezzo solo. Dopo le proprie fasi inizia un albero che cresce di pochi blocchi alla volta, fino alla forma finale che elenchi. Ogni chiave qui sotto è facoltativa, e senza `trees` nessuna di esse viene letta, quindi l'arboscello funziona come sopra. Con `trees` presente, `structure` e `structures` vengono ignorate e il caricamento scrive un avviso.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Chiave           | Obbligatorio        | Valore                   | Predefinito                                                         | Cosa fa                                                                                                                                                                                                                                                                                                                                                            |
| ---------------- | ------------------- | ------------------------ | ------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `trees`          | no                  | elenco di voci di albero | nessuno                                                             | Le forme finali in cui l'arboscello può crescere, ciascuna con un `weight` facoltativo (un intero, 1 o più, predefinito 1). Una viene scelta quando l'albero inizia. Vedi Voci dell'albero più sotto                                                                                                                                                               |
| `steps`          | no                  | `0`, oppure da 4 a 64    | `0`                                                                 | Quanti passi fa l'albero dall'inizio alla dimensione piena. `0` lo calcola dall'altezza e dalla larghezza della forma scelta, entro 4 e 64. Un altro valore fuori da 4 a 64 viene portato a quel limite e scrive un avviso. `stages` sono le fasi proprie dell'arboscello prima che l'albero inizi; `steps` è la crescita dell'albero dopo                         |
| `blocked`        | no                  | `wait`, `reset`, `drop`  | `wait`                                                              | Cosa succede quando un passo non ha spazio per i suoi tronchi. `wait` riprova alla prossima occasione. `reset` toglie tutto ciò che l'albero ha piazzato e riporta l'arboscello alla fase 0. `drop` toglie tutto e fa cadere l'arboscello come oggetto                                                                                                             |
| `growBy`         | no                  | `chance`, `time`         | `chance`                                                            | `chance` fa un passo ogni volta che un tick di crescita supera `chance` e le condizioni valgono. `time` fa un passo ogni `stepTicks` tick di gioco finché valgono le condizioni                                                                                                                                                                                    |
| `stepTicks`      | con `growBy` `time` | intero, 1 o più          | nessuno                                                             | Tick per passo in modalità a tempo. Contano anche le fasi proprie dell'arboscello, quindi dalla piantagione all'albero completo servono `stepTicks` volte le fasi più `steps`. Se manca con `growBy` `time`, l'arboscello cresce per probabilità e il caricamento scrive un errore                                                                                 |
| `catchUp`        | no                  | `world`, `pause`         | `world`                                                             | Modalità a tempo mentre il chunk è scaricato. `world` accredita quel tempo quando il chunk viene ricaricato, giudicato con le condizioni così come sono al momento del caricamento. `pause` non lo accredita                                                                                                                                                       |
| `catchUpLimit`   | no                  | intero, 0 o più          | `0` (nessun limite)                                                 | Il massimo di passi che un caricamento del chunk può recuperare. Il resto del tempo guadagnato viene perso                                                                                                                                                                                                                                                         |
| `bonemeal`       | no                  | `step`, `time`, `off`    | arboscello: una fase per uso come prima; albero in crescita: `step` | `step` dà un passo per uso, una fase dell'arboscello o un passo di crescita, senza tiro di probabilità. `time` aggiunge `bonemealTicks` all'orologio; in modalità a probabilità agisce come `step`. `off` fa sì che la farina d'ossa non faccia nulla e non si consumi, sull'arboscello e sull'albero. La modalità farina d'ossa di Sneak grow segue questa chiave |
| `bonemealTicks`  | no                  | intero, 0 o più          | `0`                                                                 | Tick che un uso aggiunge con `bonemeal` `time`                                                                                                                                                                                                                                                                                                                     |
| `bonemealChecks` | no                  | booleano                 | `false`                                                             | `true`: un passo di farina d'ossa richiede anche le condizioni. `false`: non le richiede. Lo spazio viene sempre controllato                                                                                                                                                                                                                                       |
| `biomes`         | no                  | elenco di id di bioma    | qualsiasi bioma                                                     | L'albero cresce solo in questi biomi                                                                                                                                                                                                                                                                                                                               |
| `needsSky`       | no                  | booleano                 | `false`                                                             | `true`: come per le piante, la punta in crescita deve vedere il cielo. `false`: non serve                                                                                                                                                                                                                                                                          |
| `needsWater`     | no                  | booleano                 | `false`                                                             | `true`: come per le piante, l'acqua deve essere vicina alla base. `false`: non serve                                                                                                                                                                                                                                                                               |
| `waterRange`     | no                  | intero                   | `1`                                                                 | Quanto lontano dalla base cercare l'acqua                                                                                                                                                                                                                                                                                                                          |

`light`, `biomes`, `needsSky` e `needsWater` sono le condizioni, in entrambe le modalità. `chance` si legge solo quando `growBy` è `chance`; su un arboscello mantiene il significato di uno su N, e ogni passo di crescita supera le stesse probabilità di una fase, uno su N. Acqua e bioma vengono controllati alla base dell'albero. Luce e cielo vengono letti alla punta in crescita, così la chioma dell'albero non lo ombreggia mai. Le regole sull'acqua che un blocco arboscello già ha valgono ancora finché è un arboscello.

In modalità a tempo un albero scaricato riceve il tempo perso quando il suo chunk viene caricato, giudicato con le condizioni così come sono in quel momento. Una notte o un periodo di siccità caduti nel tempo scaricato non vengono sottratti a parte. Un albero cresciuto in modalità `time` continua a crescere con randomTickSpeed 0, ma un arboscello piazzato dalla worldgen o da una struttura parte solo da un random tick, quindi con randomTickSpeed 0 aspetta.

Il tronco di un modello `structure` deve stare sulla sua colonna centrale, cioè il centro della larghezza e della profondità del modello, arrotondato per difetto. L'albero gira e si specchia attorno a quella colonna, così il tronco resta dove stava l'arboscello a ogni rotazione. Un modello senza tronchi entro un blocco dalla colonna viene piazzato intero subito, e così uno senza tronchi affatto.

La farina d'ossa funziona su ogni tronco del fusto, su ogni colonna di un fusto 2x2 e su ogni tronco sopra di essi, non solo sulla base. Segue `bonemeal`, e l'albero cresce di un passo.

Un 2x2 di arboscelli a tempo fa un solo albero: il primo arboscello del quadrato che raggiunge il suo tempo fa crescere l'albero gigante, e gli altri tre vengono consumati da esso.

Se modifichi un modello o la lista `trees`, o rimuovi l'arboscello, gli alberi già in crescita da esso smettono di crescere; i blocchi restano dove sono e il log dice perché. Un blocco del tipo dell'albero che un comando come `/setblock` mette al posto di un albero tra due controlli conta come parte dell'albero.

Una forma oltre 4096 blocchi, oppure fuori da un box di 48 blocchi di larghezza, 64 di altezza e 48 di profondità attorno all'inizio, cresce intera in un colpo solo con una riga di log. Quel box arriva a 24 blocchi per lato in orizzontale, 16 sotto e 47 sopra.

Ogni voce di albero è una tra `structure`, `vanilla` o `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valore                                                | Predefinito                                                                                                                    | Cosa fa                                                                                                                                                                                                  |
| ------------------ | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` di un modello                        | nessuno                                                                                                                        | La forma finale è il modello, centrato sull'arboscello come una `structure` sopra, poi specchiato e ruotato attorno alla sua colonna centrale. Il tronco deve stare su quella colonna                    |
| `turns`, `mirrors` | liste, come per `turns` e `mirrors` di una `impronta` | solo `none`                                                                                                                    | Scelte una volta quando l'albero inizia. Solo una voce `structure` le legge; altrove scrivono un avviso                                                                                                  |
| `vanilla`          | `minecraft:sapling:<meta>`                            | nessuno                                                                                                                        | La forma finale è l'albero che quell'arboscello vanilla farebbe crescere in questo punto, con le sue probabilità vanilla e la sua regola 2x2. Un id di un altro mod è un errore e la voce viene scartata |
| `own`              | `true`                                                | nessuno                                                                                                                        | La forma finale è l'albero che l'arboscello abbinato cresce da sé. Un blocco tuo usa il suo albero generato; un arboscello vanilla usa il proprio, come con `vanilla`                                    |
| `inSteps`          | booleano                                              | `true` per `structure`, `vanilla`, e `own` su un arboscello vanilla o RDPL; `false` per `own` su un arboscello di un altro mod | `true` fa crescere l'albero a passi. `false` piazza la forma intera quando l'albero inizia, così un albero di mod cresce come il suo mod l'ha disegnato a meno che tu non scelga di attivarlo            |
| `weight`           | intero, 1 o più                                       | `1`                                                                                                                            | La sua quota nella scelta                                                                                                                                                                                |

### Ossigeno

*blocchi*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Con `enableOxygenForPlantsAndFoods` di GalaxySpace impostato a `true`, un `crop`, `flower` o `sapling` in un mondo senza ossigeno appassisce in un cespuglio secco o scompare, e le `leaves` si seccano, ovunque nessuna stanza sigillata o bolla di ossigeno trattenga aria attorno a loro, e in un mondo molto caldo o freddo anche ovunque manchi il controllo termico; `"needsOxygen": false` risparmia il blocco, che vive lì come nell'Overworld.

## Contenitori

*blocchi e oggetti*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

Un oggetto contenitore trasportato può cambiare dimensione in base alla sua variante, con l'oggetto `container` proprio della variante:

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

Un pack può tenere oggetti fuori da un contenitore con `blacklist`, e impostare quante volte un contenitore trasportato si apre con `uses`:

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Impostazione      | Tipo             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | intero           | `3`         | Quante file di slot, da 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `columns`         | intero           | `9`         | Quanti slot in una fila, da 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `lootTable`       | testo            | vuoto       | Una loot table assegnata al blocco la prima volta che qualcosa ne raggiunge il contenuto: un giocatore che lo apre, una tramoggia, un comparatore o la rottura, esattamente come si riempie un baule di un dungeon. Un contenitore piazzato da un giocatore non la assegna mai. Vuoto lo lascia vuoto all'inizio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `chestModel`      | booleano o testo | `false`     | `true`: viene disegnato come un baule con un coperchio che si apre, con la grafica del baule vanilla; un nome di texture come `mypack:blocks/strongbox_chest` usa invece il tuo foglio del baule, sia per il blocco piazzato sia per l'oggetto. Dai al blockstate il modello `resourcedatapackloader:pack_chest`, con lo stesso nome sotto `texture`, così anche l'oggetto che hai in mano ha la forma di un baule. Un blocco con modello di baule imposta inoltre `opaque` su `false` per impostazione predefinita, come fa un baule vanilla, così la luce non viene bloccata dal blocco e il baule non viene disegnato scuro. `false`: viene disegnato come un normale blocco dal tuo modello.                                                                                                                                                                                                                                                                                                                                                                 |
| `facing`          | booleano         | `false`     | `true`: il blocco piazzato rivolge il fronte, il lato nord del modello, verso il giocatore. Su 1.12.2 il tuo file blockstate deve nominare le varianti, per esempio `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; nelle versioni successive il blockstate generato ruota il modello, e anche il tuo file può nominare `facing`. Lo ruotano anche le strutture. Solo per i blocchi; su un oggetto, o insieme a `chestModel` o `shulkerModel`, viene registrato un errore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `shulkerModel`    | booleano o testo | `false`     | `true`: disegna una cassa di shulker il cui coperchio si solleva e gira mentre si apre, con i suoni di apertura e chiusura della cassa di shulker vanilla e la grafica viola vanilla; un nome di texture come `minecraft:entity/shulker/shulker_red`, oppure un tuo foglio disposto come quello vanilla, disegna invece quella, sia per il blocco piazzato sia per l'oggetto. La cassa è rivolta verso il lato del blocco contro cui è stata piazzata, come una cassa di shulker vanilla, quindi sta in piedi su un pavimento, pende capovolta da un soffitto e giace di lato contro un muro; una posata in altro modo, da un comando o da una struttura, sta in piedi. Dai al blockstate il modello `resourcedatapackloader:pack_shulker`, con lo stesso nome sotto `texture`, così anche l'oggetto in mano ha la forma di una cassa. Per impostazione predefinita `opaque` è `false`, come per `chestModel`. Impostarli entrambi disegna un baule e ignora `shulkerModel`, con una riga di errore che lo dice. `false`: disegna come impostato da `chestModel` |
| `guiTexture`      | testo            | vuoto       | La tua immagine di sfondo per la schermata. Vuoto ne disegna una a partire dalla schermata del baule vanilla, della dimensione necessaria a righe e colonne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `guiWidth`        | intero           | nessuno     | Quanto è larga quell'immagine, obbligatorio con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `guiHeight`       | intero           | nessuno     | Quanto è alta quell'immagine, obbligatorio con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `keepContents`    | booleano         | `false`     | `true`: rompendo il blocco, cade come un unico oggetto che conserva tutto ciò che contiene, come una scatola di shulker, e piazzando quell'oggetto tutto torna al suo posto. Cade come sé stesso al posto di qualsiasi lista `drops`, con qualunque attrezzo e anche in un'esplosione, mantiene il nome dato con l'incudine e non si impila; un giocatore in modalità creativa che ne rompe uno vuoto non ottiene nulla. Il tooltip dell'oggetto indica quante pile contiene. Non può entrare in un altro contenitore del pack né in uno portato addosso, e una tramoggia non può inserirlo in un blocco con `keepContents`, quindi nulla viene annidato; un oggetto contenitore che si trovava già dentro cade quando il blocco si rompe. Solo per i blocchi. `false`: il contenuto si sparge come prima                                                                                                                                                                                                                                                        |
| `ender`           | booleano         | `false`     | `true`: apre il deposito personale del giocatore al posto degli slot del contenitore, come un baule dell'End. Ogni contenitore con `ender` a `true`, blocco o oggetto, tenuto in mano o indossato in uno slot di Baubles, apre questo stesso deposito, e ciò che ogni giocatore vi mette è solo suo, a meno che `enderOwner` non scelga un altro deposito. Il deposito viene salvato con il mondo, uno per giocatore in tutte le dimensioni, e si conserva dopo la morte; contiene fino a 108 slot, e un contenitore mostra i primi `rows` × `columns`, quindi uno più piccolo lascia gli altri fuori vista senza perderli. `lootTable` e `keepContents` vengono ignorati su di esso, con una riga di errore che lo segnala. Una tramoggia o un tubo non possono inserirvi oggetti se `enderAutomation` non è `true`. `false`: il contenitore usa i propri slot                                                                                                                                                                                                  |
| `contentsLine`    | booleano         | `false`     | Solo per un oggetto: `true` aggiunge al tooltip dell'oggetto una riga, `Contiene 3 pile`, che conta le pile che contiene, come fa già un blocco con `keepContents`. `false` non mostra nessuna riga sull'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enderChest`      | booleano         | `false`     | `true`, su un contenitore con `ender`, al massimo 27 slot, `enderOwner` `player` e senza `enderAutomation`: apre la cassa dell'Ender vanilla del proprietario al posto del deposito del giocatore, finché il proprietario è online. Su ogni altro contenitore viene segnalato nel log e ignorato. `false`: apre il deposito del giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `enderAutomation` | booleano         | `false`     | `true`, solo su un blocco con `ender`: tramoggie, tubi e comparatori lavorano sul deposito del giocatore che ha piazzato il blocco, che sia online o no: vi inseriscono oggetti, ne tolgono e leggono quanto è pieno, sui primi `rows` × `columns` slot. Chi apre il blocco vede sempre il proprio deposito. Un blocco piazzato da qualcosa che non è un giocatore, o piazzato prima che questa opzione fosse impostata a `true` in una versione precedente, non ha proprietario e resta chiuso all'automazione finché non viene rotto e piazzato di nuovo. Senza `ender`, `true` viene ignorato con una riga di errore. `false`: tramoggie, tubi e comparatori non raggiungono il deposito                                                                                                                                                                                                                                                                                                                                                                      |
| `enderOwner`      | testo            | `player`    | Su un contenitore `ender`, di chi si apre il deposito. `player`: quello di chi lo apre. `team`: un deposito condiviso dalla squadra di chi apre. `placer`: il deposito del giocatore che ha piazzato il blocco, per tutti. Senza squadra, o senza piazzatore come un oggetto portato in mano, si apre il deposito personale di chi apre. Su un contenitore senza `ender` viene segnalato nel log e ignorato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `tooltip`         | booleano         | `false`     | `true`: l'oggetto ottiene righe di tooltip grigie sul contenitore: di chi è il deposito ender che apre, cosa piazza o in cosa lava, gli usi rimasti e lo slot di Baubles, ciascuno solo dove si applica. `false`: nessuna riga del genere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bauble`          | testo            | vuoto       | Solo per un oggetto: lo slot di Baubles in cui può essere indossato: `amulet`, `ring`, `belt`, `trinket`, `head`, `body` o `charm`. Uno zaino di solito usa `body` o `charm`. Ignorato, mentre tutto il resto dell'oggetto continua a funzionare, quando Baubles non è installato. Ogni nome è un singolo riquadro nella scheda di Baubles, quindi un oggetto che chiede `body` entra in quel riquadro e in nessun altro; `ring` sono i due riquadri degli anelli e `trinket` entra in ogni riquadro. Baubles è una dipendenza facoltativa: questa mod si carica dopo di esso quando c'è e funziona senza quando non c'è, quindi un pack che indica uno slot è sicuro su un server che non ha mai sentito parlare di Baubles.                                                                                                                                                                                                                                                                                                                                    |
| `blacklist`       | elenco di testo  | nessuno     | Oggetti che non possono essere messi dentro, come nomi di oggetti con un meta facoltativo o nomi `#` del dizionario dei minerali. Clic, clic con shift e tramogge li rifiutano. Gli oggetti contenitore e le casse in stile shulker che conservano il loro contenuto sono già sempre rifiutati.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `uses`            | intero           | `0`         | Su un oggetto contenitore trasportato, quante volte può essere aperto. Ogni apertura ne usa una; al limite resta nell'inventario e rifiuta di aprirsi. Una barra mostra quanto resta. `0` è illimitato. Un blocco lo ignora, con una riga di errore che lo dice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `wornOut`         | testo            | `keep`      | Cosa fa un contenitore portato addosso quando finiscono i suoi `uses`: `keep` resta e rifiuta di aprirsi, `break` si consuma all'ultima apertura. Il contenuto dell'archivio dell'Ender non va mai perso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

Su un oggetto, una variante può avere un proprio oggetto `container`. Le chiavi della variante sostituiscono quelle dell'oggetto; tutto ciò che lascia fuori resta come l'oggetto lo imposta. Dimensione, modelli, `ender` e il resto vengono letti per pila dalla sua variante, quindi un oggetto può essere venduto in più dimensioni. Una variante senza `container` usa quello dell'oggetto. Gli oggetti conservati vivono nei dati della pila per numero di slot, quindi una pila cambiata in una variante più grande mantiene il suo contenuto.

Un blocco contenitore piazzato può cambiare dimensione in base alla variante. Qui il blocco è 3 per 9, la variante `big` è 6 per 9 e la variante `wide` è 3 per 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Chiave    | Tipo | Predefinito       | Cosa fa                                                                                                                    |
| --------- | ---- | ----------------- | -------------------------------------------------------------------------------------------------------------------------- |
| `rows`    | int  | quello del blocco | Righe di questa variante una volta piazzata, da 1 a 9; gli altri valori vengono ridotti a questi con una riga di errore    |
| `columns` | int  | quello del blocco | Colonne di questa variante una volta piazzata, da 1 a 12; gli altri valori vengono ridotti a questi con una riga di errore |

In una variante di blocco può cambiare solo la dimensione; ogni altra chiave viene segnalata come sconosciuta. Una variante senza `container` mantiene la dimensione del blocco, e un blocco senza `container` la ignora con una riga di errore. La dimensione viene letta quando il contenitore è piazzato, aperto, potenziato o posato da un oggetto trasportato, quindi il `placesAs` di un contenitore trasportato richiede la stessa dimensione di almeno una variante del blocco, e una variante viene piazzata con quell'oggetto solo se la dimensione corrisponde. Un potenziamento verso una variante viene rifiutato se questa è più piccola del contenitore da potenziare.

**Nove file per dodici è il massimo**, che è il più grande offerto da Iron Chest e il massimo che una schermata può contenere. Un pack che ne chiede di più viene ridotto a questo limite, con una riga di errore che lo segnala. Un avvertimento sul più alto: una schermata a nove file è alta 276 pixel, e un display 1080 con scala dell'interfaccia `auto` ne dà 270, quindi la parte alta e quella bassa vengono tagliate di tre pixel ciascuna: con scala 3 si vede per intero. Iron Chest ci sta con nove file perché include una grafica più compatta propria; un pack che vuole lo stesso può impostare `guiTexture` e disegnare la propria.

**La schermata viene disegnata, non fornita.** Un contenitore di nove colonne o meno e sei file o meno usa la schermata del baule vanilla così com'è, quindi appare esattamente come un baule di quella dimensione. Qualsiasi cosa più grande viene assemblata dalla stessa immagine al momento del disegno (il bordo superiore, una fila di slot ripetuta quanto serve e la parte inferiore con l'inventario del giocatore), quindi un pack può chiedere dimensioni che nessuna schermata vanilla copre senza fornire un'immagine propria. `guiTexture` sovrascrive tutto questo dove un pack vuole un aspetto proprio, e allora `guiWidth` e `guiHeight` devono indicare quanto è grande, altrimenti viene usata quella disegnata e una riga di errore lo segnala.

**Cosa fa il blocco.** Conserva il contenuto attraverso un salvataggio e un ricaricamento, lo lascia cadere quando viene rotto, risponde a un comparatore in base a quanto è pieno e può essere rinominato in un'incudine come un baule. `chestModel` gli dà anche il suono di apertura del baule e l'animazione del coperchio, e `shulkerModel` i suoni della cassa di shulker e il suo coperchio sollevabile; con entrambi disattivati, il blocco viene disegnato dal modello che il tuo `modelBlock` indica, quindi una cassa, un barile o un armadietto funzionano tutti.

**Un contenitore dell'Ender ha un solo deposito per giocatore.** Impostare `ender` a `true` su un contenitore che contiene già oggetti lascia quegli oggetti dove sono: un oggetto li tiene fuori vista, e ricompaiono se `ender` è `false`, mentre un blocco li lascia cadere quando viene rotto. Nulla del deposito viaggia con l'oggetto, quindi uno zaino dell'Ender può essere lasciato cadere, perso o scambiato senza che il suo contenuto lo segua. Senza `enderAutomation`, una tramoggia può ancora prelevare ciò che il blocco conteneva prima che `ender` fosse impostato a `true`, e un comparatore legge quei residui, non il deposito. Con l'opzione, il blocco ricorda chi lo ha piazzato, e tutto ciò che una tramoggia o un tubo sposta entra o esce dal deposito di quel giocatore, lo stesso che aprono i suoi sacchetti e gli altri blocchi dell'Ender.

**Colorare un baule.** Il foglio del baule è una normale texture, quindi una mappa di pixel può ricolorare quella vanilla senza disegnare un pixel: usa `extends` su di essa e dalle un `tint`, poi indica quella mappa in `chestModel` e come `texture` del modello.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

Il blocco piazzato e l'oggetto che hai in mano leggono quell'unico nome, quindi coincidono. Indicarlo in uno solo dei due lascia l'altro del marrone vanilla.

**Colorare una cassa di shulker.** Ogni colore vanilla è già un foglio, `minecraft:entity/shulker/shulker_<color>` con i sedici nomi dei coloranti (`light_blue`, `silver` per il grigio chiaro), quindi sedici colori sono sedici file contenitore, ognuno che indica il proprio foglio in `shulkerModel` e come `texture` del modello. Un colore che il vanilla non ha è una mappa di pixel che `extends` `minecraft:textures/entity/shulker/shulker_white` con un `tint`, nello stesso modo in cui si ricolora un baule. Il foglio appartiene a tutto il blocco, non a una delle sue `variants`. Una cassa di shulker mantiene il lato verso cui è rivolta attraverso un salvataggio, un ricaricamento e un potenziamento del contenitore; romperla e piazzarla di nuovo la rivolge nel nuovo modo, come nel vanilla.

**Un oggetto contenitore può essere indossato.** Dagli `bauble` e, dove Baubles è installato, va in quello slot e un tasto lo apre senza toglierlo: `V` per impostazione predefinita, riassegnabile sotto Resource Data Pack Loader nei controlli. `B` è ciò che Baubles assegna alla propria scheda, quindi i due non condividono un tasto. Premerlo di nuovo, con un contenitore indossato già aperto, passa al successivo che stai indossando e riparte dall'inizio, quindi si possono raggiungere tutti quelli indossati insieme. Il tasto compare solo quando Baubles è presente, e tutto il resto dell'oggetto, il clic destro e il suo inventario, funziona che ci sia o no. Baubles non ha uno slot zaino proprio; `body` e `charm` sono i due che uno zaino di solito usa.

**Extra dell'oggetto trasportato.** Un oggetto con `container` può anche essere lavato, posato come blocco, rinominato e disegnato su chi lo indossa. Ogni impostazione è facoltativa e un oggetto senza di esse si comporta come prima. Tutte e quattro sono per gli oggetti; su un blocco vengono ignorate con una riga di errore.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Impostazione | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | -------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`   | testo    | vuoto       | Clic destro su un calderone con acqua con questo oggetto e questo si trasforma nell'oggetto qui indicato, `modid:item` o `modid:item:meta`, mantenendo il suo contenuto, il nome e tutto il resto salvato su di esso. L'acqua del calderone scende di un livello, come avviene per un'armatura di cuoio, anche in creativa. Entrambi gli oggetti richiedono gli stessi `rows`, `columns` e `ender`, altrimenti una riga di errore lo dice e non viene lavato nulla. Accovacciarsi lo salta. Vuoto: un calderone non fa nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `placesAs`   | testo    | vuoto       | Accovacciati e fai clic destro su un blocco con questo oggetto: viene posato come blocco contenitore qui indicato, `modid:block`, con tutto il contenuto e il nome, e l'oggetto si consuma. Il meta della pila stessa sceglie la variante di blocco con lo stesso numero. Il blocco richiede `keepContents` (oppure `ender`, e allora anche l'oggetto richiede `ender`) e gli stessi `rows` e `columns`, altrimenti una riga di errore lo dice e l'oggetto non viene piazzato. Rompere quel blocco fa cadere di nuovo questo oggetto con il contenuto, al posto dell'oggetto del blocco. L'usura dell'oggetto (`uses`) resta nel blocco piazzato e torna con l'oggetto lasciato cadere: ogni apertura del blocco consuma un uso, nessuno in modalità creativa, e al limite vale `wornOut`, dove `break` rimuove il blocco senza lasciare alcun oggetto, solo il contenuto che custodiva. Senza accovacciarsi l'oggetto si apre come prima. Vuoto: l'oggetto non può essere piazzato |
| `rename`     | booleano | `false`     | `true`: la schermata dell'oggetto ottiene un piccolo pulsante `Aa` nella barra del titolo. Apre una schermata di testo; Fine assegna il nome all'oggetto (fino a 35 caratteri, come fa un'incudine) e riapre la schermata con il nuovo nome nel titolo, e un nome vuoto lo cancella. Funziona per un oggetto in mano, indossato in uno slot Baubles o in `ender`. Richiede questa mod sul client; un client senza di essa non vede mai il pulsante. `false`: nessun pulsante                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `wornModel`  | booleano | `false`     | `true`, con `bauble` impostato: mentre l'oggetto è indossato in uno slot Baubles viene disegnato sulla schiena di chi lo indossa con il proprio modello oggetto, per ogni giocatore, te in terza persona compreso. Viene disegnato solo il primo oggetto così indossato, e non viene disegnato nulla mentre chi lo indossa è invisibile. Richiede questa mod sul client; un client senza di essa non vede nulla sulla schiena e non cambia altro. `false`: non viene disegnato nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

**La loot table si riempie al primo uso**, non quando il blocco viene piazzato, ed è ciò che lo rende utile in una struttura: chi lo apre per primo ottiene il tiro, e una tramoggia o un comparatore che lo raggiunge per primo lo tira allo stesso modo. La stessa tabella può essere usata da `lootTable` in una forma imprint o in un lotto di villaggio, quindi un pack può piazzare questi contenitori tramite worldgen e rifornirli allo stesso modo.

**Qualsiasi oggetto può essere indossato.** `bauble` è una chiave dell'oggetto oltre che del contenitore, quindi un anello, un amuleto o un talismano non ha bisogno di un contenitore. L'oggetto va in quello slot Baubles, e mentre è lì `wornEffects` e `wornAttributes` si applicano a chi lo indossa. Un oggetto armatura non ha bisogno di alcun `bauble`: le stesse due chiavi si applicano mentre viene indossato nel suo slot armatura, e questo funziona anche senza Baubles installato.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

Una voce di `wornEffects` accetta `potion`, `amplifier`, `ambient` e `showParticles`, che qui è `false`. Non ha `duration`: l'effetto resta attivo finché l'oggetto è indossato e svanisce da uno a due secondi dopo che viene tolto. Una voce di `wornAttributes` accetta `attribute`, `amount` e `operation`, dove `0` somma, `1` moltiplica la base e `2` moltiplica il totale, e la modifica viene tolta insieme all'oggetto. Non c'è `uuid`: la modifica prende il nome dell'oggetto, quindi due oggetti uguali indossati insieme condividono una modifica e non si sommano. Gli effetti vengono letti una volta al secondo, e gli attributi anche da uno slot Baubles; un attributo su un oggetto `armor` viene applicato nel momento in cui viene indossato e tolto nel momento in cui viene tolto, e compare nella descrizione come qualsiasi attributo di armatura. Nessuno dei due viene salvato con il giocatore. Un oggetto armatura tenuto in mano o messo nello slot sbagliato con un comando non fa nulla. Un mob che indossa l'armatura riceve gli attributi ma non gli effetti. Togliere un bonus di salute riporta la salute di chi lo indossa al nuovo massimo. I tipi di slot Curios che un pack moderno può aggiungere non hanno un equivalente qui, perché gli slot Baubles sono fissi, quindi la cartella `curioslots` non viene letta in questa versione.

### Potenziare un contenitore

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Un oggetto contenitore trasportato si potenzia con un percorso di nomi di oggetti:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Impostazione   | Tipo              | Predefinito | Cosa fa                                                                                                                                                                                                                                 |
| -------------- | ----------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | elenco di oggetti | nessuno     | Le modifiche che questo oggetto può fare, ciascuna con un `fromBlock` e un `toBlock`. Si usa la prima voce il cui `fromBlock` corrisponde                                                                                               |
| `fromBlock`    | testo             | nessuno     | Il blocco contenitore su cui agisce l'oggetto                                                                                                                                                                                           |
| `toBlock`      | testo             | nessuno     | Il blocco contenitore in cui si trasforma. Deve avere almeno altrettanti slot                                                                                                                                                           |
| `fromItem`     | testo             | nessuno     | L'oggetto contenitore trasportato su cui lavora il percorso, come nome di oggetto con un meta facoltativo, ad esempio `mypack:backpack:0`. Usalo con `toItem`, al posto di `fromBlock` e `toBlock`                                      |
| `toItem`       | testo             | nessuno     | L'oggetto contenitore in cui si trasforma, scritto allo stesso modo. Deve avere almeno altrettanti slot                                                                                                                                 |
| `consume`      | booleano          | `true`      | `true` consuma un oggetto per ogni potenziamento, `false` non ne consuma nessuno. Un giocatore in modalità creativa non ne consuma mai                                                                                                  |
| `unopenedLoot` | testo             | `refuse`    | Cosa fare con un contenitore la cui loot table non è ancora stata assegnata. `refuse` chiede al giocatore di aprirlo prima; `carry` sposta la loot table in attesa, così viene assegnata alla prima apertura del contenitore più grande |

Ogni voce di `paths` può impostare anche questi valori, che decidono come si sposta il contenuto.

| Impostazione del percorso | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------- | ------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`             | testo        | vuoto       | Un progresso che il giocatore deve aver ottenuto per usare questo percorso. Senza di esso la barra delle azioni lo dice e l'oggetto viene trattenuto                                                                                                                                                                                                                                                                                   |
| `gate`                    | nome di gate | vuoto       | Un [varco](06-the-world-2.md#varchi) che deve essere aperto perché il giocatore possa usare questo percorso. Un varco chiuso lo respinge e trattiene l'oggetto                                                                                                                                                                                                                                                                         |
| `contents`                | testo        | `container` | Cosa sposta il percorso. `container` è il passaggio tra due contenitori di questo loader; `slots` sposta gli oggetti attraverso l'inventario, quindi funziona con qualsiasi blocco di stoccaggio di qualsiasi mod; `nbt` mantiene intatti i dati salvati dell'entità del blocco, per due blocchi che salvano allo stesso modo. La regola sugli slot di `toBlock` vale per `container` e per `slots`, a meno che `fewerSlots` sia `fit` |
| `linked`                  | testo        | `refuse`    | Su un percorso `slots`, cosa fare con una cassa doppia o con qualsiasi blocco che condivide il proprio spazio con un altro. `refuse` lo rifiuta; `half` potenzia solo il blocco cliccato. Un percorso `nbt` lo rifiuta sempre                                                                                                                                                                                                          |
| `fewerSlots`              | testo        | `refuse`    | Su un percorso `slots`, se è ammessa una destinazione con meno slot di quelli mostrati dal vecchio blocco. `refuse` la rifiuta; `fit` sistema gli oggetti negli slot disponibili e rifiuta comunque se non entrano tutti                                                                                                                                                                                                               |
| `strict`                  | booleano     | `true`      | Su un percorso `slots`, `true` rifiuta ciò che non può spostare con esattezza: un fluido, compreso il combustibile che un blocco tiene solo nei dati salvati, e un blocco i cui slot mostrano oggetti diversi da quelli che salva. Con `false` sposta ciò che mostrano gli slot                                                                                                                                                        |
| `state`                   | testo        | `carry`     | Su un percorso `slots` o `nbt`, lo stato del nuovo blocco. `carry` mantiene orientamento, asse, rotazione e allagamento del vecchio dove il nuovo li ha; `named` gli dà lo stato scritto in `toBlock`, dove un numero dopo il nome è il metadato, come in `mypack:iron_chest:2`. Un `toBlock` con un numero è sempre preso come scritto                                                                                                |

**Cosa si sposta.** Ogni oggetto resta nel proprio numero di slot, insieme a orientamento, nome personalizzato e serratura. Una destinazione con più colonne mostra gli stessi oggetti in una disposizione diversa, perché gli slot si contano da sinistra a destra e dall'alto in basso. Una loot table impostata sulla destinazione viene ignorata per un contenitore che ha già un contenuto.

**Come tenerlo.** Tieni l'oggetto nella mano principale e fai clic destro sul contenitore. Un oggetto nella mano secondaria funziona solo restando accovacciati con la mano principale vuota.

**Potenziare un contenitore trasportato.** `fromItem` e `toItem` creano un percorso per un oggetto contenitore trasportato invece che per un blocco piazzato, scritto come nome di oggetto e un meta facoltativo, per esempio `mypack:backpack:1`. Tieni il potenziamento nella mano principale e il contenitore nella mano secondaria, oppure indossalo in uno slot Baubles, e fai clic destro. Mira lontano da qualsiasi blocco contenitore, che prende il clic per sé. Mentre il potenziamento è in ricarica, si apre invece il contenitore nella mano secondaria. L'oggetto cambia sul posto e mantiene il suo contenuto, il nome e gli incantesimi. Rifiuta se il bersaglio ha meno slot o se il contenitore è aperto. Un percorso imposta `fromBlock` e `toBlock`, oppure `fromItem` e `toItem`.

Una griglia di crafting può fare lo stesso potenziamento senza codice: una ricetta a forma del contenitore vecchio e del kit dà quello nuovo, e un trasferimento su quella ricetta mantiene i dati dello stack vecchio, contenuto incluso, sul risultato:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Quando rifiuta.** L'oggetto viene conservato e la barra delle azioni ne dice il motivo: il contenitore sbagliato, una destinazione più piccola, qualcun altro lo ha aperto, la loot table non è ancora stata assegnata, oppure un terreno che il giocatore non può modificare. I bauli vanilla e i depositi di altre mod si aprono come al solito.

**Altri contenitori.** Un percorso `slots` estrae gli oggetti attraverso l'inventario e li mette nel nuovo blocco, quindi il vecchio blocco può essere una cassa vanilla, un barile o lo stoccaggio di un'altra mod, e lo stesso vale per il nuovo. Un percorso `nbt` copia i dati salvati così come sono. È sicuro solo tra due blocchi che salvano allo stesso modo, perciò il potenziamento prova prima il nuovo blocco e rifiuta se non conserverebbe ciò che gli viene dato. Le chiavi che su un percorso non hanno effetto vengono nominate nel log: `linked`, `fewerSlots`, `strict` e `state` su un percorso `container`, `linked` e `fewerSlots` su un percorso `nbt`.

**Cosa vede il giocatore.** Un rifiuto compare nella barra delle azioni e l'oggetto viene conservato: «Qualcuno ha aperto quel contenitore», «Due blocchi condividono questo contenitore» per una cassa doppia senza `linked: half`, e «Qualcosa all'interno non può essere spostato». L'ultimo vale per un percorso rigoroso che incontra un fluido, per un blocco il cui contenuto non può essere tolto o rimesso per intero e per una destinazione che non può tenere ciò che c'era dentro. Un contenitore la cui loot table non è ancora stata assegnata viene rifiutato su ogni percorso, a meno che `unopenedLoot` sia `carry`. Portare con sé una tabella in attesa richiede una destinazione che conservi anch'essa una loot table e, su un percorso `slots`, un blocco che non contenga ancora oggetti.

**Cosa dice il log.** Al caricamento degli oggetti il log nomina un percorso che non può mai funzionare: un `fromBlock` o un `toBlock` che non è un contenitore (su un percorso `container`), un blocco che si trasforma in se stesso, un `toBlock` con meno slot (tra i contenitori di questo loader), un blocco che non contiene nulla, un blocco fatto di due blocchi che quindi non funziona mai, e un blocco sconosciuto, che fa saltare la voce. Un percorso senza `fromBlock` o senza `toBlock` viene saltato.

## Campane

*blocchi*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

E il suo blockstate, `assets/mypack/blockstates/village_bell.json`:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Impostazione    | Tipo          | Predefinito                  | Cosa fa                                                                                                                                                                                      |
| --------------- | ------------- | ---------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano      | `true`                       | `true` disegna la parte oscillante da un file modello proprio e la fa oscillare quando la campana suona. `false` disegna l'intera campana dai modelli del blockstate, senza nulla di animato |
| `sound`         | nome di suono | `minecraft:block.note.bell`  | Riprodotto quando la campana suona. Vuoto suona in silenzio                                                                                                                                  |
| `resonateSound` | nome di suono | `minecraft:block.note.chime` | Riprodotto quando la campana risuona perché ci sono predoni vicini. Vuoto risuona in silenzio                                                                                                |

**Pende come la campana del gioco dalla 1.14 in poi.** Piazzata sopra un blocco sta sul pavimento, girata nel verso in cui guardi; sotto un blocco pende dal soffitto; contro un muro pende da quel muro, e tra due muri quando anche il lato opposto è solido. Cade quando ciò che la regge sparisce, e una campana tra due muri diventa una campana a muro singolo quando uno dei due viene meno. La sua hitbox segue quella vanilla per ciascuno dei quattro casi, quindi `bounds` non viene letto.

**Cosa la fa suonare.** Usare il lato del corpo, sotto la trave: una campana a pavimento sulle due facce attraversate dalla trave, una campana a muro sulle due facce accanto al muro, una campana a soffitto su qualsiasi lato. Il lato superiore, quello inferiore e tutto ciò che sta sopra il corpo non fanno nulla. Un segnale di redstone la fa suonare una volta quando si attiva, e una freccia, una palla di neve o qualsiasi altro proiettile la fa suonare quando colpisce un lato che una mano potrebbe raggiungere. Il corpo oscilla in direzione opposta al lato colpito per due secondi e mezzo; la redstone lo fa oscillare lungo la direzione verso cui è rivolta la campana.

**Cosa fa un rintocco.** I villici entro 32 blocchi lo sentono e vanno al chiuso per quindici secondi, verso la porta più vicina che il loro villaggio conosca. Quando un predone si trova entro 32 blocchi, la campana risuona un quarto di secondo dopo il suono, e due secondi più tardi ogni predone entro 48 blocchi brilla per tre secondi, con particelle colorate accanto alla campana dal lato in cui si trova ciascuno. Un predone è chiunque una [incursione](08-game-modes.md#incursioni) abbia mandato, più gli illusionisti e le streghe del gioco. Una campana di questo tipo è una campana del villaggio per ogni incursione: suona all'arrivo di ogni ondata senza bisogno di essere indicata nel `bell` dell'incursione.

**I modelli.** Una campana non ha una proprietà `blocks`, quindi il suo blockstate è indicizzato da `facing` e `attachment`. Con `swing` impostato su `true`, quei modelli disegnano solo il telaio, e la parte oscillante è un'altra voce chiamata `body`, modellata nello spazio del blocco dove riposa; si inclina attorno al punto a mezzo blocco all'interno e tre quarti di blocco in alto, come quella vanilla. La voce `inventory` è l'oggetto, telaio e corpo insieme. Con `swing` su `false` non c'è alcuna voce `body`, e anche i quattro modelli del telaio disegnano la campana.

**L'oscillazione è disegnata dal client.** Un suono arriva ai giocatori come evento del blocco, quindi un server dedicato fa oscillare la campana per tutti quelli che hanno questa mod, mentre un giocatore che non ce l'ha sente soltanto la campana. Suoni, risonanza e bagliore avvengono tutti sul server.

## Passaggi

*blocchi*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Porta Nord", "Vecchio Mulino", "Valle delle Felci"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Impostazione       | Tipo                       | Predefinito                       | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------ | -------------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | nome di suono              | `minecraft:block.beacon.activate` | Riprodotto presso il passaggio quando un giocatore lo aggiunge al suo elenco. Vuoto non riproduce nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `travelSound`      | nome di suono              | `minecraft:block.portal.travel`   | Riprodotto a entrambe le estremità quando un giocatore viaggia. Vuoto non riproduce nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `names`            | elenco di testi            | vuoto                             | Nomi per i passaggi piazzati. Ognuno prende un nome dall'elenco in base alla sua posizione, sempre lo stesso, a meno che non sia stato nominato in altro modo. Con un solo nome, tutti lo hanno                                                                                                                                                                                                                                                                                                                                                                                       |
| `allow`            | elenco di id di dimensione | vuoto                             | Le sole dimensioni in cui questo passaggio funziona e di cui elenca i passaggi. Vuoto consente ogni dimensione                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `deny`             | elenco di id di dimensione | vuoto                             | Dimensioni in cui questo passaggio non funziona e di cui non elenca i passaggi. Ha la precedenza su `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `crossDimension`   | vero o falso               | `true`                            | `true`: il menu elenca i passaggi di ogni dimensione. `false`: il menu elenca solo i passaggi della stessa dimensione                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `gate`             | nome di varco              | vuoto                             | Un [varco](06-the-world-2.md#varchi) che il giocatore deve aver aperto per attivare questo passaggio, aprirne il menu e raggiungerlo. Senza, la tappa appare bloccata. Indica lo stesso varco su tutti i passaggi di una rete per bloccare l'intera rete. Vuoto non ne richiede nessuno                                                                                                                                                                                                                                                                                               |
| `network`          | testo                      | vuoto                             | Il gruppo a cui appartiene questo passaggio. Un passaggio elenca e raggiunge solo i passaggi della propria rete, e il menu omette gli altri. Vuoto è la rete predefinita condivisa                                                                                                                                                                                                                                                                                                                                                                                                    |
| `global`           | vero, falso o testo        | `false`                           | Con `true` ogni giocatore vede questo passaggio nel menu senza averlo attivato. Con `"toggle"` mantiene il proprio `scope`, e chi l'ha piazzato o un operatore può portarlo a globale e di nuovo indietro dal menu, vedi Cambiare l'ambito. Altrimenti un giocatore vede solo quelli che ha attivato                                                                                                                                                                                                                                                                                  |
| `scope`            | testo                      | `player`                          | Chi condivide le tappe: `player` tiene un elenco per giocatore, `team` condivide ciò che attiva un membro con tutta la squadra (una squadra è uno schieramento della cartella `<namespace>/teams` del pacchetto; i giocatori vi entrano se sono elencati nei suoi `players`, con `/rdpl team join <nome>` a meno che lo schieramento imposti `joinable` su false, con `/rdpl team join` da solo nello schieramento più piccolo con `balance`, o con l'estrazione di `picks`, vedi [Squadre](08-game-modes.md#chi-entra)), `global` come sopra. Senza squadra vale un elenco personale |
| `tall`             | vero o falso               | `false`                           | `true`: alto due blocchi, come una porta. `false`: alto un blocco. Vedi [Alto e orientato](#alto-e-orientato)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `facing`           | vero o falso               | `false`                           | `true`: si volta verso il giocatore che lo piazza, e i viaggiatori arrivano da quel lato. `false`: non ruota, e i viaggiatori arrivano senza riguardo al suo lato. Vedi [Alto e orientato](#alto-e-orientato)                                                                                                                                                                                                                                                                                                                                                                         |
| `activateParticle` | nome di particella         | vuoto                             | Particelle mostrate al passaggio quando un giocatore lo aggiunge al proprio elenco, come `minecraft:portal`. Vuoto non ne mostra                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `travelParticle`   | nome di particella         | vuoto                             | Particelle mostrate dove il giocatore parte e dove arriva. Vuoto non ne mostra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `carry`            | oggetto                    | nessuno                           | Ciò che accompagna il giocatore. Vedi [Portare con sé](#portare-con-sé)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `cost`             | oggetto                    | gratis                            | Quanto costa un viaggio, vedi le tabelle sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `menu`             | oggetto                    | vedi [Menu](#menu)                | L'ordine iniziale del menu di viaggio e le icone dei suoi pulsanti, vedi la tabella del menu più sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

### Costi

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

L'oggetto `cost` contiene una voce per ogni tipo di prezzo, tutte facoltative. Se mancano tutte, il viaggio è gratuito.

| Parte      | Prende                                                                | Se al giocatore manca qualcosa                           |
| ---------- | --------------------------------------------------------------------- | -------------------------------------------------------- |
| `xp`       | Livelli di esperienza, o punti con `points`                           | Il viaggio viene rifiutato                               |
| `item`     | Oggetti indicati da `id`, dall'inventario principale                  | Il viaggio viene rifiutato                               |
| `health`   | Mezzi cuori, senza mai portare il giocatore sotto uno                 | Prende quel che resta, non rifiuta mai                   |
| `hunger`   | Punti fame                                                            | Prende quel che resta, non rifiuta mai                   |
| `cooldown` | Un semplice numero di secondi tra un viaggio e l'altro, per giocatore | Il viaggio viene rifiutato finché il tempo non è passato |

| Chiave      | Tipo            | Predefinito | Cosa fa                                                                                                                                                                |
| ----------- | --------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | numero intero   | `0`         | Prezzo fisso di ogni viaggio                                                                                                                                           |
| `perBlocks` | numero intero   | `0`         | Aggiunge uno per ogni `perBlocks` blocchi di distanza iniziati. `0` non aggiunge nulla. In un viaggio tra dimensioni la distanza conta come `0`                        |
| `dimension` | numero intero   | `0`         | Aggiunto quando il viaggio attraversa le dimensioni                                                                                                                    |
| `max`       | numero intero   | `0`         | Prezzo massimo di questa parte. `0` significa nessun limite                                                                                                            |
| `points`    | vero o falso    | `false`     | Solo per `xp`. `true`: il prezzo è in punti esperienza. `false`: il prezzo è in livelli                                                                                |
| `id`        | nome di oggetto | vuoto       | Solo per `item`. Nome di registro dell'oggetto con cui si paga                                                                                                         |
| `from`      | testo           | `inventory` | Solo `item`. `inventory` prende dall'inventario principale. `ender` prende anche dal baule dell'End del giocatore e dai blocchi di archiviazione dell'End che possiede |

**Attesa.** L'attesa comincia quando il giocatore arriva. Viene salvata sul giocatore come il momento di gioco in cui il viaggio successivo è consentito, quindi sopravvive a un riavvio, e la descrizione comando di ogni tappa mostra i secondi rimasti. `/rdplserver portway cooldown` la imposta o la cancella.

### Usare un passaggio

**Uso.** Cliccando con il tasto destro su un passaggio, la tappa (dimensione e posizione) viene aggiunta all'elenco personale di quel giocatore, salvato sul giocatore. Una tappa già nota lo segnala. Poi si apre il menu di viaggio. Un giocatore che non ha aperto il `gate` del passaggio, o che si trova in una dimensione esclusa dal passaggio, viene avvisato e il menu resta chiuso.

**Cambiare l'ambito.** Su un passaggio con `"global": "toggle"` il pulsante di ambito in fondo al menu cambia quel solo passaggio tra il proprio `scope` (`player` o `team`) e globale. Vedono il pulsante solo il giocatore che ha piazzato il passaggio e gli operatori; un passaggio che nessun giocatore ha piazzato, come uno della generazione del mondo, un template di struttura o `/setblock`, risponde solo agli operatori. Il server controlla ogni clic. Il cambio è gratuito e non ha tempi di attesa. Gli elenchi conservano ciò che hanno appreso, non vengono copiati né svuotati, e tornare indietro toglie il passaggio dall'elenco globale. I limiti `allow`, `deny` e `crossDimension`, la `network`, il varco e il costo valgono per la tappa come prima. La scelta viene salvata con l'entità blocco del passaggio e non viene portata dall'oggetto quando cade. `"toggle"` viene ignorato con un avviso su un oggetto passaggio e su un passaggio il cui `scope` è già `global`.

### Nomi delle tappe

**Nomi.** Un passaggio mostra il primo di questi che possiede: un nome proprio, un nome da `names`, oppure la sua dimensione e posizione. Ha un nome proprio quando l'oggetto è stato rinominato su un'incudine prima di essere piazzato, oppure quando un template di struttura o `/setblock` assegna alla sua entità blocco la stringa `Name`. Un nome preso da `names` non viene mai salvato, quindi modificare l'elenco rinomina i passaggi già piazzati. Non esiste una schermata per rinominare.

**Segnaposto e gemelle.** Un nome da `names` può contenere `{biome}`, che diventa il nome del bioma in cui si trova il passaggio, come `Dark Forest`. Quando due tappe nel menu di un giocatore hanno lo stesso nome, ognuna mostra dopo di esso la propria posizione, come in `Porta Nord (12, 64, -30)`, e anche la dimensione se sono in dimensioni diverse.

### Menu

**Il menu.** Elenca le tappe del giocatore, le sue, quelle globali e quelle di squadra come un'unica lista, nell'ordine scelto dal giocatore con il pulsante di ordinamento: per vicinanza (prima quelle della dimensione attuale, dalla più vicina, poi le altre dimensioni per id), per nome dalla A alla Z (tappe senza nome in fondo, per posizione) o per le più recenti trovate (tappe trovate prima di questa versione in fondo). Le tappe escluse da `allow`, `deny` o `crossDimension` non compaiono, e nemmeno quelle di un'altra `network`. Una tappa il cui `gate`, o la cui dimensione, è chiuso da un [varco](06-the-world-2.md#varchi) che il giocatore non ha aperto, appare come una barriera contrassegnata come bloccata, e sceglierla mostra il rifiuto. La descrizione comando di ogni tappa indica quanto costerebbe il viaggio a quel giocatore e i secondi di attesa rimasti.

**Pagine e oblio.** Ogni pagina mostra 45 tappe. La riga in basso ha la freccia della pagina precedente, il pulsante di ordinamento, il numero di pagina, la freccia della pagina successiva e, su un passaggio con `"global": "toggle"`, il pulsante di ambito, nelle colonne che gli assegna `slots`. Cliccando il pulsante di ordinamento si passa all'ordine successivo; la sua descrizione comando mostra l'ordine attuale e quello che sceglierebbe un clic. La scelta del giocatore viene salvata sul giocatore e resta anche dopo una riconnessione, una morte o un cambio di dimensione; finché non ne sceglie una, decide il `order` del menu. Cliccando con Maiusc su una tappa propria del giocatore, questi la dimentica. Le tappe globali e il passaggio su cui si trova il giocatore lo ignorano. Il numero di tappe non ha limite; il menu aggiunge pagine quando servono.

**Ricerca.** La casella in alto a destra del menu filtra l'elenco mentre il giocatore scrive, per nome della tappa o, per una tappa senza nome, per dimensione e posizione, senza distinguere maiuscole e minuscole. Una casella vuota mostra tutte le tappe. Una nuova ricerca torna alla prima pagina e mantiene l'ordine scelto. Cliccando con il tasto destro sulla casella la si svuota. La ricerca non viene salvata.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Chiave   | Tipo            | Predefinito           | Cosa fa                                                                                                                                                           |
| -------- | --------------- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | testo           | `nearest`             | Ordine che vede il giocatore finché non ne sceglie uno: `nearest`, `name` o `newest`                                                                              |
| previous | nome di oggetto | `minecraft:arrow`     | Icona del pulsante della pagina precedente                                                                                                                        |
| next     | nome di oggetto | `minecraft:arrow`     | Icona del pulsante della pagina successiva                                                                                                                        |
| page     | nome di oggetto | `minecraft:paper`     | Icona del numero di pagina                                                                                                                                        |
| sort     | nome di oggetto | `minecraft:compass`   | Icona del pulsante di ordinamento                                                                                                                                 |
| locked   | nome di oggetto | `minecraft:barrier`   | Icona di una tappa che il giocatore non ha sbloccato                                                                                                              |
| scope    | nome di oggetto | `minecraft:ender_eye` | Icona del pulsante di ambito, mostrata solo su un passaggio con `"global": "toggle"`                                                                              |
| slots    | oggetto         | vedi sotto            | Colonna della riga in basso, da 0 a 8, di ogni pulsante, secondo le chiavi `previous`, `sort`, `page`, `next` e `scope`. I valori predefiniti sono 0, 2, 4, 8 e 6 |

Funziona qualsiasi oggetto, compresi quelli del pacchetto. Un id che non è un oggetto viene registrato una volta e si mostra il predefinito. Il menu li prende dal passaggio o dall'oggetto da viaggio che lo ha aperto.

**Slot.** Ogni pulsante mantiene la propria colonna su ogni pagina, e uno che in quel momento non è utilizzabile, come la freccia della pagina precedente sulla prima pagina, lascia vuota la sua colonna. Una colonna che non è un numero intero da 0 a 8 viene registrata e si usa il valore predefinito del pulsante. I pulsanti occupano le colonne nell'ordine previous, sort, page, next, scope. Quando la colonna di un pulsante è già occupata, si sposta sulla sua colonna predefinita se è libera, altrimenti sulla prima colonna libera da sinistra, e lo spostamento viene registrato. Il pulsante di ambito conta solo su un passaggio con `"global": "toggle"`.

**Il viaggio.** Scegliendo una tappa, il giocatore viene teletrasportato in uno spazio libero alto due blocchi accanto al passaggio di destinazione: prima sul lato verso cui guarda, se ha `facing`, poi sugli altri lati, poi sopra (due blocchi più su per uno `tall`), infine nel punto libero più vicino. Chi cavalca viene fatto smontare, e il giocatore arriva senza distanza di caduta né slancio. Il suono di viaggio e `travelParticle` si sentono e si vedono a entrambe le estremità. Il prezzo viene controllato prima del viaggio e prelevato solo quando il giocatore è arrivato. I giocatori in modalità creativa o spettatore non pagano nulla e non aspettano nulla. Se il blocco di destinazione non c'è più, non è più un passaggio o la sua dimensione non esiste più, la tappa viene rimossa dall'elenco e il giocatore ne viene informato.

**Nelle strutture.** Un passaggio ha un'entità blocco che conserva il suo nome e, per un passaggio `"toggle"`, l'ambito cambiato (`Global`) e chi lo ha piazzato (`Placer`), quindi uno salvato in un template di struttura `.nbt` (mappe di strutture, pezzi di villaggio, strutture piazzate) funziona come quello piazzato da un giocatore. Un passaggio piazzato da un modello conserva il proprio ambito salvato ma non chi lo ha piazzato, quindi solo gli operatori possono cambiarlo. Un passaggio globale entra nell'elenco condiviso quando viene caricato o attivato e ne esce quando viene rotto.

### Portare con sé

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Chiave           | Tipo         | Predefinito | Cosa fa                                                                                                                                      |
| ---------------- | ------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | vero o falso | `false`     | `true`: la cavalcatura che il giocatore guida viaggia con lui, e il giocatore viene rimesso in sella. `false`: la cavalcatura resta indietro |
| `leashed`        | vero o falso | `false`     | `true`: i mob entro 10 blocchi legati al giocatore viaggiano con lui e vengono legati di nuovo. `false`: i mob legati restano indietro       |
| `pets`           | vero o falso | `false`     | `true`: gli animali domestici addomesticati del giocatore, non seduti né legati, viaggiano con lui. `false`: restano indietro                |
| `crossDimension` | vero o falso | `true`      | `true`: ciò che si porta va con sé anche tra le dimensioni. `false`: non si porta nulla da una dimensione all'altra                          |

Ogni viaggio fa scendere il giocatore dalla cavalcatura, e tutto ciò che altro lo cavalca resta indietro.

### Alto e orientato

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` rende il passaggio alto due blocchi, come una porta. Per piazzarlo serve spazio sopra, vengono piazzate entrambe le metà, e rompere una delle due le toglie entrambe e fa cadere un solo passaggio. La tappa è la metà inferiore, e usare quella superiore equivale a usare quella inferiore. `facing` lo volta verso il giocatore che lo piazza, lo ruota e lo specchia con un template di struttura, e fa arrivare i viaggiatori dal lato verso cui guarda, con lo sguardo in quella direzione.

Il blocco conserva orientamento e metà nei metadati, quindi con una delle due opzioni occupa una sola variante e le altre in `variants` vengono ignorate. Il suo blockstate è indicizzato da `blocks` come sempre, più `facing` (`north`, `east`, `south`, `west`) dove è orientato e `half` (`lower`, `upper`) dove è alto. Un template di struttura contiene entrambe le metà di un passaggio alto, proprio come per una porta. Un pack che include un proprio blockstate per un passaggio alto deve aggiungervi anche una variante `inventory` per l'oggetto, perché l'oggetto usa quella variante e RDPL non ricava alcun modello oggetto dal blockstate di un pack.

### Oggetti da viaggio

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Chiave    | Tipo         | Predefinito | Cosa fa                                                                                                                         |
| --------- | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `consume` | vero o falso | `false`     | `true`: un oggetto viene consumato quando il giocatore è arrivato. La creativa lo conserva. `false`: l'oggetto viene conservato |
| `bind`    | vero o falso | `false`     | `true`: l'oggetto viene legato a un passaggio invece di aprire il menu. `false`: l'oggetto apre il menu                         |

L'oggetto `portway` accetta anche le chiavi di un blocco passaggio che valgono per un viaggio: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` e `travelParticle`. Senza `bind`, usare l'oggetto apre il menu con tutte le tappe della sua rete. Non c'è alcun passaggio su cui stare, quindi nulla risulta come qui, e le distanze si contano dal giocatore. Il menu si chiude se l'oggetto lascia quella mano. Con `bind`, usare l'oggetto da accovacciati su un passaggio della sua rete che il giocatore conosce, o su uno globale, e di cui ha aperto il `gate`, lo lega, e la descrizione comando ne mostra il nome. Usarlo poi in aria porta al passaggio legato con tutti i controlli del menu. Un oggetto non legato lo dice. Se il passaggio legato non c'è più, il legame viene cancellato e la tappa dimenticata.

## Modelli, blockstate e texture

*blocchi e oggetti*

Definire un blocco o un oggetto lo registra. Il suo *aspetto* resta un normale insieme di file di asset, nelle stesse cartelle e nello stesso formato che Minecraft usa già, sotto il tuo namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Dare un nome alle varianti

*modelli, blockstate e texture*

Ogni blocco con più di una variante riceve una proprietà chiamata `blocks`, i cui valori sono i nomi delle varianti della definizione. Quindi un file di blocco che registra `ruby_ore` e `deep_ruby_ore` richiede un blockstate con quelle due varianti:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Un blocco con una sola variante mantiene comunque la proprietà `blocks`, quindi la sua chiave è ancora `blocks=<name>`, ma solo sui tipi che hanno quella proprietà. Dodici tipi spendono tutti i loro metadati per la forma, contengono una sola variante e non hanno alcuna proprietà `blocks`, quindi si indicizzano solo con le proprie proprietà. [Blockstate per tipo](#blockstate-per-tipo) dice quale è quale.

Dove il blocco ha proprietà proprie, vengono unite con virgole nell'ordine in cui le elenca lo stato: `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Un blocco scala non ha una proprietà `blocks`, quindi è indicizzato da `facing=east,half=bottom,shape=straight` e nient'altro. Due proprietà sono lasciate fuori di proposito: la proprietà di variante propria di un muro, e `check_decay` e `decayable` di un blocco di foglie, quindi le foglie richiedono solo `blocks=ruby_leaves`. Uno stendardo non ha alcuna proprietà di variante ed è indicizzato da `rotation=0` fino a `15` se in piedi o da `facing=north` su un muro, cosa che [Stendardi](#stendardi) approfondisce.

### Blockstate per tipo

*modelli, blockstate e texture*

Due cose decidono cosa deve contenere un file di blockstate: se il tipo ha la proprietà `blocks` e quali proprietà ha di suo.

| Tipo                      | Registra                                            | Proprietà del blockstate                                                                                                           | Varianti |
| ------------------------- | --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- | -------- |
| `basic`, `ore`, `falling` | un blocco                                           | `blocks`                                                                                                                           | 16       |
| `container`               | un blocco                                           | `blocks`                                                                                                                           | 16       |
| `flower`                  | un blocco                                           | `blocks`                                                                                                                           | 16       |
| `portal`                  | un blocco                                           | `blocks`                                                                                                                           | 16       |
| `portway`                 | un blocco                                           | `blocks`, più `facing` se il blocco imposta `facing`, e `half` (`lower`, `upper`) se imposta `tall`                                | 1        |
| `fence`, `pane`           | un blocco                                           | `blocks`, `north`, `east`, `south`, `west`                                                                                         | 16       |
| `wall`                    | un blocco                                           | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                   | 16       |
| `slab`                    | due, `<name>` e `<name>_double`                     | la mezza lastra `blocks` e `half`; la doppia solo `blocks`                                                                         | 8        |
| `log`, `pillar`           | un blocco                                           | `blocks`, `axis`, che è `x`, `y`, `z` oppure `none`                                                                                | 4        |
| `carpet`                  | un blocco                                           | `blocks`; il modello è il `block/carpet` di vanilla, con la texture chiamata `wool`                                                | 16       |
| `leaves`                  | un blocco                                           | `blocks`                                                                                                                           | 4        |
| `stairs`                  | un blocco                                           | `facing`, `half`, `shape`                                                                                                          | 1        |
| `door`                    | un blocco                                           | `facing`, `half`, `hinge`, `open`                                                                                                  | 1        |
| `trapdoor`                | un blocco                                           | `facing`, `half`, `open`                                                                                                           | 1        |
| `fence_gate`              | un blocco                                           | `facing`, `in_wall`, `open`                                                                                                        | 1        |
| `banner`                  | due, `<name>` e `<name>_wall`                       | `rotation` da in piedi, da `0` a `15`; quello a muro `facing`                                                                      | 1        |
| `ladder`, `torch`         | un blocco                                           | `facing`, e una torcia aggiunge `up` ai quattro muri                                                                               | 1        |
| `bell`                    | un blocco                                           | `facing` e `attachment`, che è `floor`, `ceiling`, `single_wall` oppure `double_wall`, più una voce `body` per la parte oscillante | 1        |
| `crop`                    | un blocco                                           | `age`, sempre da `0` a `7`, qualunque cosa dica `maxAge`                                                                           | 1        |
| `crop` con `tall`         | `<name>` e `<name>_part1` fino a `_part<parts - 1>` | `age`, sempre da `0` a `7`, su ogni blocco                                                                                         | 1        |
| `flower` con `tall`       | `<name>` e `<name>_part1` fino a `_part<parts - 1>` | `blocks` su ogni blocco                                                                                                            | 16       |
| `cane`                    | un blocco                                           | `age`, da `0` a `15`                                                                                                               | 1        |
| `sapling`                 | un blocco                                           | `stage`, da `0` a uno in meno di `stages`                                                                                          | 1        |
| `vine`                    | un blocco                                           | `up`, `north`, `east`, `south`, `west`, e solo multipart                                                                           | 1        |

Quattro proprietà vengono eliminate per te, quindi scrivi le chiavi senza di esse: `powered` su porte e cancelli, `variant` sui muri, e `check_decay` e `decayable` sulle foglie.

Una coltura mantiene gli otto valori `age` vanilla qualunque sia `maxAge`, dato che `maxAge` decide solo fino a dove cresce, quindi il suo blockstate scrive sempre da `age=0` a `age=7`. I blocchi parte di una coltura alta seguono la stessa regola: ogni `<name>_part1`, `<name>_part2` e così via ha un blockstate proprio, con da `age=0` a `age=7`, e modelli chiamati `<name>_part<n>_stage<age>`. Vedi [Piante alte](#piante-alte).

Due tipi registrano un secondo blocco. Il `<name>_double` di una lastra richiede un blockstate proprio, indicizzato da `blocks` senza `half`, e non riceve mai un oggetto proprio. Il `<name>_wall` di uno stendardo è trattato sotto [Stendardi](#stendardi).

**Vine è l'unico tipo che non può usare il formato Forge**, dato che `forge_marker` non supporta il multipart, quindi il suo blockstate è un semplice elenco `multipart` vanilla con la texture inclusa nel modello.

**Il formato Forge è più corto, ed è quello che usa il pack di esempio.** Un blockstate vanilla scrive ogni combinazione come chiave a sé, il che per le scale significa quaranta chiavi. Con `"forge_marker": 1` il file elenca ogni proprietà una volta sola e il gioco le combina, quindi gli stessi quaranta stati diventano undici voci:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` viene unito a ogni voce, un semplice nome di modello come `stairs` significa `minecraft:block/stairs`, e `inventory` è il modello usato dall'oggetto che hai in mano. I tre modelli genitore delle scale, `stairs`, `inner_stairs` e `outer_stairs`, accettano le texture `bottom`, `top` e `side`.

**I tipi che si collegano aggiungono un sottomodello per lato.** Una recinzione, un pannello o un muro ha un booleano per direzione, e un `true` incolla un altro modello sul montante invece di sostituirlo:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

I genitori sono `fence_post` e `fence_side` con una `texture`; `wall_post` e `wall_side` con un `wall`, più `block` per il caso senza montante; e `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` e `pane_noside_alt` con un `pane` e un `edge`. Ognuno di essi richiede `"uvlock": true`.

Gli altri accettano un unico genitore. `cube_all` accetta un `all`, ed è quello che vuole un blocco `basic`, `ore`, `falling` o `leaves`. `cube_column` accetta un `end` e un `side`, ed è quello di un `log`, ruotato da `axis`. `cross` accetta un `cross` ed è quello che vuole un `flower`, `cane` o `sapling`; un `crop` usa i propri modelli per fase. Una lastra ha bisogno di due modelli propri, una metà inferiore e una metà superiore, dato che viene disegnata come una forma e non come un cubo.

**Il pack di esempio è il riferimento pratico.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) include una definizione, un blockstate e dei modelli per ogni tipo della tabella qui sopra, sia nel formato vanilla sia in quello Forge, quindi una forma poco ovvia è più rapida da copiare che da ricavare.

### Modelli degli oggetti

*modelli, blockstate e texture*

Per impostazione predefinita l'oggetto usa ciò che il blockstate assegna a quella variante, quindi non serve altro. Impostando `"itemModel": "item"` sul blocco, invece, cerca un file proprio in `models/item/<block>/<variant>.json`.

Gli oggetti seguono sempre questo secondo modo, perché ogni oggetto di un pack ha dei sottotipi:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

Il percorso è il nome di registro dell'oggetto, poi il nome della variante.

I fluidi non richiedono alcun modello: ne viene generato uno a partire dalle texture `still` e `flow`.

### Porte, botole e cancelli

*modelli, blockstate e texture*

Tutti e tre spendono tutti i loro metadati per la forma che assumono, quindi ciascuno è una variante singola, e ciascuno ha alcune cose da sapere prima di scrivere i file.

**Non hanno la proprietà `blocks`**, quindi i loro blockstate sono indicizzati dalla sola forma: `facing=east,half=lower,hinge=left,open=false` per una porta, `facing=north,half=bottom,open=false` per una botola, `facing=south,in_wall=false,open=false` per un cancello. Sono 32 chiavi, 16 e 16.

**`powered` è escluso da porte e cancelli.** Entrambi lo hanno davvero, ed entrambi altrimenti raddoppierebbero i loro blockstate per un asse che non cambia nulla di visibile. Viene eliminato per te, esattamente come il gioco lo elimina dalle proprie porte e cancelli, quindi scrivi le chiavi senza. Le botole non l'hanno mai avuto.

**Punta i modelli ai genitori che accettano texture**, non a quelli vanilla già finiti:

| Tipo         | Genitori                                                                                             |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Una porta accetta due texture, `bottom` e `top`; le altre due ne accettano una, `texture`. Entrambi i modelli superiori della porta usano `bottom` per il loro bordo superiore, quindi dichiara entrambe in tutti e quattro i file anche se quelli superiori sembrano averne bisogno di una sola. Le varianti del cancello richiedono `"uvlock": true`, come quelle del gioco.

**Le loro texture usano ogni pixel, ed è quello che fa inciampare le persone.** Le facce larghe di una porta sono mappate su `[0, 0, 16, 16]`, l'intera immagine, e i bordi stretti, la parte superiore e quella inferiore vengono ricavati dallo stesso quadrato: le colonne da 0 a 3 per i lati, da 13 a 16 per la parte superiore e inferiore. Una botola è uguale: le facce piatte sono l'intera immagine e i suoi quattro bordi sono presi dalle righe da 13 a 16.

Quindi non lasciare alcun margine vuoto. Se liberi qualche colonna a un bordo, pensando che la forma sia più stretta del file, tagli una fessura in mezzo alla faccia e perdi del tutto la parte superiore e quella inferiore. Disegna invece il telaio o i montanti in quei pixel di bordo, e si leggeranno come rifiniture sui bordi del blocco.

**I loro oggetti cambiano in base al tipo.** Quello di una porta è uno sprite piatto, `item/generated` sopra la sua `textures/items/<name>.png`, dato che una porta in mano viene disegnata come un'immagine e non come una forma. Quelli di una botola e di un cancello hanno invece come genitore un modello di blocco, la metà inferiore e il cancello chiuso, che è ciò che fa il gioco con i propri.

Tutti e tre accettano il `material` che indichi. Un cancello è costruito su un blocco che si fissa al legno, quindi questa mod reimposta il materiale sul tuo mentre lo registra, e un cancello di pietra si estrae con un piccone come la pietra che dichiara di essere.

### Stendardi

*modelli, blockstate e texture*

Uno stendardo è l'unico tipo in cui la forma del blocco e la forma del modello si separano, quindi vale la pena descriverlo per intero.

**Registra due blocchi.** Una definizione ti dà lo stendardo in piedi con il tuo nome e un secondo blocco chiamato `<name>_wall` per quello appeso. Entrambi richiedono un blockstate; solo quello in piedi riceve un oggetto, e quell'oggetto decide quale dei due piazza: in piedi quando clicchi la parte superiore di un blocco e a muro quando ne clicchi un lato. Non piazzi mai direttamente il blocco a muro e non ha bisogno di un oggetto proprio.

**Quello in piedi richiede un blockstate Forge.** La sua proprietà è `rotation`, da `0` a `15`, perché uno stendardo ruota in sedicesimi e non in quarti. Un blockstate vanilla non può esprimerlo: la sua `y` passa per `ModelRotation`, che accetta solo 0, 90, 180 e 270 e genera un'eccezione con qualsiasi altro valore. Il formato Forge accetta qualsiasi angolo, quindi le sedici voci si scrivono come una trasformazione:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

…e così via fino a `15`, ciascuna con altri `-22.5` gradi di rotazione. Il segno corrisponde agli stendardi del gioco, che ruotano di meno la rotazione. Costruisci il modello rivolto a sud, dato che è lì che finisce rivolto uno stendardo piazzato da un giocatore che guarda a sud. Il blocco a muro è un normale blockstate vanilla con le solite quattro voci `facing` a 0, 90, 180 e 270, dato che non ha nulla di frazionario.

**Un pack portato dalla linea moderna riceve questi file scritti per lui.** Quando uno stendardo della linea moderna non ha un blockstate 1.12.2, il port genera quello in piedi con le sedici voci `rotation` mostrate sopra, un blockstate `<name>_wall` con le quattro voci `facing`, e un modello di oggetto piatto dalla texture dello stendardo, e lo annota nel log del port. Un blockstate che fornisci tu viene lasciato com'è.

**Il modello è alto quasi due blocchi.** Uno stendardo occupa un blocco per piazzamento e collisione, ma viene disegnato ben oltre, e un modello che si ferma alla sommità del proprio blocco sembra tozzo. Le proporzioni vanilla, in sedicesimi di blocco, conviene copiarle esattamente:

| Parte                  | Da     | A       |
| ---------------------- | ------ | ------- |
| Palo                   | `0`    | `28`    |
| Traversa               | `28`   | `29.33` |
| Stoffa                 | `2.67` | `29.33` |
| Larghezza della stoffa | `1.33` | `14.67` |
| Stoffa a muro          | `-13`  | `13.67` |

Quindi uno stendardo in piedi arriva a `29.33`, quasi due blocchi, e uno stendardo a muro pende tredici sedicesimi *sotto* il blocco che lo regge. Gli elementi del modello possono andare da `-16` a `32`, quindi entrambi ci stanno. La forma a muro non ha palo né traversa, solo la stoffa.

**La stoffa è alta il doppio di quanto è larga, e deve esserlo anche la tua texture.** Quella faccia è `13.33` per `26.67`. Se mappi una texture quadrata su di essa, il disegno viene schiacciato a metà altezza. Le texture dei blocchi non possono essere alte il doppio della larghezza, dato che tutto ciò che non è quadrato viene letto come animazione, quindi la soluzione è un foglio quadrato più grande con la stoffa in una parte: un file 32×32 che contiene la stoffa come regione 16×32, indicata con `"uv": [0, 0, 8, 16]`, con le strisce del palo e della traversa nello spazio accanto. Le coordinate UV vanno sempre da 0 a 16 qualunque sia la risoluzione del file, quindi gli stessi numeri funzionano a qualsiasi dimensione.

**Il suo oggetto richiede un modello proprio.** Un oggetto che eredita un modello così alto uscirà dal suo slot alla scala normale dei blocchi, quindi dai a `models/item/<name>.json` un blocco `display` proprio, con la scala ridotta e il tutto traslato di nuovo nell'inquadratura.

**Non ha colori né motivi.** Uno stendardo di un pack non ha una tile entity, quindi nulla porta l'elenco degli strati che gli stendardi vanilla conservano nella propria. Il disegno è la texture, proprio come l'aspetto di una porta è la sua texture, e una definizione è uno stendardo. Tingerlo e sovrapporgli motivi non è qualcosa che un pack possa raggiungere.

**Accetta il `material` che gli dai.** Il blocco su cui è costruito si fissa al legno, quindi questa mod reimposta il materiale sul tuo mentre lo registra, e uno stendardo di pietra si estrae con un piccone come la pietra che dichiara di essere.

### Texture scritte come mappe di pixel

*modelli, blockstate e texture*

Una texture può essere un file JSON invece di un PNG. Mettilo dove sarebbe andato il PNG con `.json` in fondo al nome completo, così `textures/blocks/panel.png.json` risponde a ogni richiesta di `textures/blocks/panel.png`. Nient'altro cambia: i modelli puntano a `mypack:blocks/panel` come hanno sempre fatto, e atlas, mipmap e un `.mcmeta` di animazione funzionano tutti, perché ciò che il gioco riceve è ancora un PNG. Gli strati compressi sono mappe di pixel che RDPL costruisce in memoria dalla texture di base, e un PNG nel pacchetto al percorso di texture dello strato sostituisce quello generato.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Chiave    | Obbligatorio    | Valore                         | Predefinito | Cosa fa                                                                         |
| --------- | --------------- | ------------------------------ | ----------- | ------------------------------------------------------------------------------- |
| `size`    | sì, o ereditato | `widthxheight`                 |             | Quanti pixel in larghezza e in altezza                                          |
| `rows`    | sì, o ereditato | elenco di testo                |             | Una stringa per riga di pixel, un carattere per pixel, dall'alto verso il basso |
| `palette` | sì, o ereditato | oggetto JSON                   |             | Da un carattere a un colore, `#RRGGBB` o `#AARRGGBB`                            |
| `extends` | no              | un'altra mappa di pixel        |             | La mappa da cui parte questa                                                    |
| `tint`    | no              | oggetto JSON con `from` e `to` |             | Ricolora tutto ciò che è ereditato lungo una rampa tra due colori               |
| `notes`   | no              | oggetto JSON                   |             | Da un carattere a una riga che dice a cosa serve, ereditata e mai disegnata     |

**Non c'è alcun nome da dichiarare.** Il percorso del file è il suo nome, esattamente come per un PNG, quindi una mappa in `assets/mypack/textures/blocks/panel.png.json` è `mypack:blocks/panel` in un modello e una mappa in `assets/mypack/textures/items/gem.png.json` è `mypack:items/gem` in un modello di oggetto. Nulla punta a una mappa di pixel in modo speciale; un blocco o un oggetto indica la propria texture come ha sempre fatto e non scopre mai quale delle due ha ricevuto. Ciò significa anche che le cartelle di blocchi e oggetti restano separate, come per i PNG: `textures/blocks/gem.png.json` e `textures/items/gem.png.json` sono due texture diverse e vengono salvate in cache come due file diversi.

**Qualsiasi dimensione tu voglia**, fino a 4096 per lato, e i due lati non devono coincidere. `16x16` è una normale faccia di blocco, `16x32` è il tipo di striscia alta che serve a metà porta o a un'animazione. La dimensione viene verificata, non indovinata: indica una riga per ogni riga di pixel e un carattere per ogni pixel in orizzontale, altrimenti la mappa viene rifiutata e il log indica la riga e cosa ha trovato. Un carattere senza colore nella palette resta trasparente, quindi `.` o uno spazio è un buco.

**I modelli sono lo scopo di tutto questo.** `extends` indica un'altra mappa di pixel, come `namespace:path` o un percorso semplice nello stesso pack, e il file che la estende eredita `size`, `rows` e `palette`. Tutto ciò che indica da sé ha la precedenza, e non deve indicare tutto, quindi un'intera variante può ridursi a una manciata di colori:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Questa è una seconda texture completa: la stessa forma in purpur, e se la forma viene mai ridisegnata nel modello ogni variante la segue. Una variante può invece dare le proprie `rows` e mantenere la palette del modello, che è il caso opposto: gli stessi colori con un disegno diverso. L'ereditarietà arriva fino a otto livelli, un ciclo viene individuato e segnalato, e una mappa che indica un modello che nessuno fornisce viene segnalata invece di essere disegnata vuota.

**Quale tra due texture sia il modello** si decide in base a quale contiene più distinzioni, non a quale è stata disegnata per prima. Una variante dà un solo colore a ogni carattere, quindi ogni pixel che il modello chiama con lo stesso carattere esce dello stesso colore nella variante. Un minerale disegnato sulla pietra non può quindi ereditare le `rows` della pietra: la pietra chiama pietra semplice le posizioni dei puntini, e nulla di ciò che una variante può scrivere divide un carattere in due. Rovescia la cosa e funziona. Fai del minerale il modello, così i toni della pietra e quelli del minerale hanno ciascuno caratteri propri, e un secondo minerale costa quattro colori:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Una variante che vuole davvero un disegno diverso dà le proprie `rows`, come sopra, ed eredita solo la palette. Vale la pena farlo quando i colori sono il punto e la forma è marginale; quando il punto è la forma, metti la forma nel modello e lascia che le varianti indichino i colori.

**Un modello non deve per forza essere una texture.** Una mappa viene servita al gioco solo quando il suo percorso termina in `.png`, quindi un modello in `textures/blocks/ore_template.json` è invisibile al gioco ed esiste solo per essere esteso, mentre uno in `textures/blocks/ore_template.png.json` risponderebbe anche alle richieste di `ore_template.png`. Dai a una forma condivisa un nome senza `.png` e nulla potrà richiederla per caso.

**Un modello può essere un'immagine vera invece di una mappa.** Punta `extends` a un PNG fornito da un qualsiasi pack o dal gioco stesso e la palette cambia significato: le chiavi diventano i colori già presenti in quell'immagine, i valori i colori da mettere al loro posto. Nulla viene tracciato e non si scrive alcuna `rows`, quindi un pack può ricolorare una texture vanilla o di una mod direttamente dov'è:

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Questo è un minerale di rubino nella pietra vanilla: i quattro toni dei puntini vengono scambiati e ogni altro pixel resta com'era. Un colore che l'immagine non contiene semplicemente non corrisponde mai, e la dimensione viene dall'immagine a meno che tu non ne indichi una, che deve allora coincidere.

`extends` preferisce una mappa di pixel: cerca prima la mappa in quel percorso e ripiega sull'immagine solo quando nessun pack ne fornisce una. Un nome che non è né l'una né l'altra viene segnalato invece di essere disegnato vuoto. Costruire a partire da un'immagine è un lavoro lato client, dato che si leggono le risorse del gioco stesso, quindi un server dedicato non lo fa mai.

**Un modello può essere tinto invece che ridipinto.** `tint` indica due colori e ricolora tutto ciò che la mappa eredita lungo la rampa tra di essi. La luminosità di ogni colore ereditato è la sua posizione su quella rampa, quindi il nero cade su `from`, il bianco cade su `to`, e ogni tono intermedio viene mescolato in proporzione. La trasparenza non viene toccata. Questo fa di un modello in scala di grigi più due colori una variante completa:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` può essere omesso, e in tal caso è nero e la tinta diventa una normale moltiplicazione, la stessa forma di un `tintindex` al momento del rendering. La differenza è che questa viene disegnata una volta nel PNG e salvata in cache, quindi non costa nulla per frame e raggiunge una texture che nulla tinge, ma non può nemmeno seguire un bioma come possono fare `grass` o `foliage`.

Il modello resta una normale mappa: aprilo, guardalo, e viene disegnato come il grigio che è. Entrambi i colori accettano `#RRGGBB`, `#AARRGGBB` o uno `0x` iniziale, e un valore che non è nessuno dei tre lascia la mappa non disegnata invece di disegnarla nel colore sbagliato. Una tinta viene ereditata come tutto il resto e vince la prima lungo la catena, quindi la tinta di una variante batte quella che estende. Funziona anche su un modello di tipo immagine, dove viene eseguita dopo gli scambi di colore della palette.

**Una tinta è una rampa tra due colori**, quindi si adatta solo a una texture i cui toni stanno su una rampa. Una forma con due regioni slegate, la pietra di un minerale rispetto ai suoi puntini, non è così, e richiede invece una palette scritta per intero.

**Sapere cosa significano i caratteri di un modello** è la parte scomoda dell'estenderlo, ed è a questo che serve il blocco `notes` qui sopra: da un carattere a una breve riga, ereditata come la palette e mai disegnata. Etichetta i caratteri di un modello e chi lo estende sa quali sovrascrivere.

`/rdpl pixelmap <namespace:path>` riporta poi com'è effettivamente venuta fuori una mappa, ed è il modo affidabile di scrivere una variante senza aprire ogni file della catena:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Ogni carattere è elencato con il suo colore, quanti pixel copre, quale file della catena lo ha impostato e a cosa serve secondo quel file. Il percorso può essere dato in forma breve, `mypack:blocks/panel`, o per intero. Un carattere con 0 pixel è uno che la palette nomina e che le righe non usano mai, il che di solito è un errore di battitura in una riga.

**Le immagini disegnate vengono conservate su disco** in `rdploader/pixelmap-cache`, in una cartella per namespace e con il nome della texture seguito da un hash della sua sorgente. L'hash copre l'intera catena, la mappa stessa e ogni modello sopra di essa, quindi modificare un modello cambia il marchio di ogni variante che ne eredita e tutte vengono ridisegnate. Quando una mappa viene ridisegnata, i suoi file più vecchi vengono eliminati.

La cartella viene inoltre ripulita a ogni scansione dei pack, e ogni immagine la cui mappa non è più fornita da alcun pack viene eliminata, insieme a ogni cartella rimasta vuota. Rinomina una texture, togli un pack, elimina una mappa, e la sua immagine in cache se ne va con essa invece di restare lì per sempre. Eliminare l'intera cartella non costa nulla se non il tempo di disegnarle di nuovo, e viene saltata durante la scansione dei pack, quindi non viene mai scambiata per un pack.

Un PNG vince sempre. Se esistono sia `panel.png` sia `panel.png.json`, viene servito il PNG e la mappa non viene mai disegnata, così una texture generata può essere sostituita in seguito da una dipinta senza cambiare nulla di ciò che vi punta.

**Nessuno deve scrivere questi file a mano.** Il repository include script per l'intero percorso di andata e ritorno in [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap): `png_to_pixelmap.py` trasforma un PNG in una mappa, `convert_pack.py` lo fa per ogni texture contenuta in un pack, e `verify_pack.py` disegna le mappe di un pack convertito e le confronta con i PNG da cui provengono, così una conversione può essere considerata affidabile prima di mettere da parte gli originali.

### Trappole da conoscere

*modelli, blockstate e texture*

**Un blockstate che indica un modello vanilla puro eredita anche le texture vanilla.** `normal_torch`, `ladder`, `wooden_door_*` e `wheat_stage*` portano tutti le proprie texture, quindi un blocco che punta a uno di essi ottiene l'aspetto vanilla qualunque cosa scriva nel blockstate. I modelli genitore come `cube_all`, `cross` e `block/crop` prendono le texture dal blockstate e si comportano bene, come i genitori di porte, botole e cancelli elencati sotto [Porte, botole e cancelli](#porte-botole-e-cancelli).

**`forge_marker: 1` non supporta il multipart.** Un blockstate di vine deve essere un multipart vanilla semplice, con le texture incluse nel modello invece di essere passate dall'esterno.

**I nomi vengono dal file di lingua, e un blocco ne vuole DUE.** Un blocco o un oggetto mostra una chiave grezza finché `lang/en_us.lang` non gliene dà una. L'oggetto che tieni in mano e piazzi ha come chiave il nome di registro del blocco seguito dalla variante, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, ed è quella che la maggior parte dei pack ricorda. Il BLOCCO stesso ha come chiave il solo nome di registro, `tile.mypack:ruby_ore.name=Ruby Ore`, ed è ciò che legge qualsiasi cosa chieda il nome al blocco piazzato, tra cui il titolo della schermata di un contenitore. Scrivile entrambe, o l'oggetto si leggerà correttamente in mano mentre la schermata che apre avrà un titolo vuoto.

**I tipi a variante singola si nominano due volte.** Un blocco che può contenere più varianti ha come chiave il solo nome di registro, come sopra. Un blocco i cui metadati vanno tutti nella forma aggiunge dopo di esso il nome della variante, quindi una porta definita in `blocks/my_door.json` con una variante chiamata `my_door` è `tile.mypack:my_door.my_door.name=My Door`. Vale per `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` e `vine`. Dove un tipo del genere ha un oggetto proprio, come una porta e uno stendardo, richiede di nuovo la stessa chiave sotto `item.` invece che `tile.`.

## Far sì che vanilla gestisca correttamente il tuo blocco

*blocchi e oggetti*

Vanilla controlla i propri blocchi per identità in una dozzina di punti, quindi un blocco di un pack che dovrebbe ovviamente funzionare spesso non funziona. Due chiavi risolvono il problema.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** elenca i tipi di pianta Forge che il tuo blocco supporta, così arboscelli, colture e fiori possono essere piantati su di esso.

**`behavesAs`** fa sì che vanilla tratti il tuo blocco come uno dei suoi:

| Valore    | Cosa fa                                                                                                                   |
| --------- | ------------------------------------------------------------------------------------------------------------------------- |
| `till`    | Una zappa lo trasforma in terra zappata                                                                                   |
| `path`    | Una pala lo trasforma in un sentiero d'erba                                                                               |
| `bush`    | Fiori, erba e arboscelli possono essere piantati su di esso e vi restano, come sulla terra. Come `plains` in `plantTypes` |
| `animals` | Gli animali vi compaiono alla luce, come sull'erba                                                                        |

### Schermi contro spawn e meteo

Un blocco può impedire ai mob di spawnare intorno a sé, tenere il meteo lontano dal terreno intorno a sé, o entrambe le cose.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** blocca lo spawn naturale in un cubo attorno al blocco, `radius` blocchi in ogni direzione, anche in alto e in basso. Spawner, uova di spawn, comandi e riproduzione continuano a funzionare. Agisce appena il blocco viene piazzato e si ferma quando viene rotto.

| Chiave     | Valore                      | Predefinito | Cosa fa                                                                                              |
| ---------- | --------------------------- | ----------- | ---------------------------------------------------------------------------------------------------- |
| `radius`   | da 1 a 128                  | 32          | Quanto arriva lontano il blocco                                                                      |
| `mobs`     | `hostile`, `passive`, `all` | `hostile`   | Quali mob vengono bloccati: i mostri, tutto il resto, o entrambi                                     |
| `entities` | elenco di id di entità      | nessuno     | Blocca solo questi, sempre entro `mobs`. Un id sconosciuto viene registrato nel log e lasciato fuori |

**`blocksWeather`** tiene pioggia e neve lontane da ogni colonna entro `radius` blocchi in larghezza, a qualsiasi altezza. Lì non si deposita neve, nemmeno quella stagionale, l'acqua non ghiaccia, i calderoni non si riempiono e i fulmini non colpiscono. I giocatori con RDPL non vedono cadere pioggia o neve e non sentono la pioggia. La neve già a terra continua a sciogliersi. Una dimensione con un proprio renderer meteo disegna comunque lì la sua pioggia.

| Chiave   | Valore     | Predefinito | Cosa fa                            |
| -------- | ---------- | ----------- | ---------------------------------- |
| `radius` | da 1 a 128 | 32          | Quanti blocchi in larghezza arriva |

[Indice](../../HOWTO.md#italiano) · [← Precedente](02-how-packs-work.md) · [Successivo →](03-blocks-and-items-2.md)
