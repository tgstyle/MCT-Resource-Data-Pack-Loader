[Indice](../../HOWTO.md#italiano) · [← Precedente](02-how-packs-work.md) · [Successivo →](03-blocks-and-items-2.md)

# Blocchi e oggetti

## Blocchi

*blocchi e oggetti*

`<namespace>/blocks/*.json`

Ogni chiave dentro `variants` è un blocco, registrato sotto il namespace del pack: un file che contiene `ruby_ore` e `deep_ruby_ore` registra `mypack:ruby_ore` e `mypack:deep_ruby_ore`, condividendo ogni impostazione che il file scrive fuori da `variants`. Il nome del file è solo un raggruppamento.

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Tipi

*blocchi*

| Tipo         | Cosa ottieni                                                                                                                                                                                                                                                                                         |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Un blocco semplice. Usato quando `type` manca                                                                                                                                                                                                                                                        |
| `ore`        | Rilascia qualcosa di diverso da sé, con Fortuna e Tocco di velluto                                                                                                                                                                                                                                   |
| `falling`    | Cade come sabbia o ghiaia                                                                                                                                                                                                                                                                            |
| `slab`       | Inferiore, superiore e doppio, e due si uniscono in mano                                                                                                                                                                                                                                             |
| `stairs`     | Angoli e pendenze gestiti al posto tuo                                                                                                                                                                                                                                                               |
| `fence`      | Si collega ai vicini e alle recinzioni di altre mod                                                                                                                                                                                                                                                  |
| `pane`       | Si collega come i pannelli di vetro                                                                                                                                                                                                                                                                  |
| `wall`       | Si collega come i muretti di pietrisco, con la forma a pilastro                                                                                                                                                                                                                                      |
| `door`       | Alta due blocchi, si apre a mano e risponde alla redstone                                                                                                                                                                                                                                            |
| `trapdoor`   | Un'anta incernierata nella parte alta o bassa di un blocco, aperta a mano o con la redstone                                                                                                                                                                                                          |
| `fence_gate` | Un cancello in una linea di recinzione, aperto a mano o con la redstone, e abbassato dove incontra un muretto                                                                                                                                                                                        |
| `banner`     | Uno stendardo su un palo o contro un muro, sedici rotazioni in piedi, con un disegno tuo                                                                                                                                                                                                             |
| `ladder`     | Scalabile, piazzata contro un muro                                                                                                                                                                                                                                                                   |
| `torch`      | Posizionamento a muro e a terra, con una particella. Emette la `light` della variante così com'è scritta, quindi una torcia a `0` non ne dà                                                                                                                                                          |
| `portway`    | Si aggiunge all'elenco delle tappe di chiunque lo usi e apre un menu per raggiungerne una qualsiasi, con limiti, costi e varchi opzionali. Alto uno o due blocchi, e può voltarsi verso il giocatore. Ha un'entità blocco                                                                            |
| `bell`       | Una campana come quella dei villaggi del gioco: suona quando la si usa sul lato, con la redstone o quando un proiettile la colpisce, oscilla nel proprio telaio e fa brillare i predoni vicini. Il suo blockstate porta l'orientamento e come è appesa                                               |
| `log`        | Ruota in base alla faccia contro cui lo piazzi e porta il tag `minecraft:logs`, così l'abbattimento degli alberi e Blast Plaster lo trattano come un tronco                                                                                                                                          |
| `pillar`     | Ruota in base alla faccia contro cui lo piazzi, come `log`, ma non porta il tag `minecraft:logs`, così l'abbattimento degli alberi e Blast Plaster lo lasciano stare                                                                                                                                 |
| `carpet`     | Uno strato sottile alto un sedicesimo di blocco, come il tappeto del gioco. Non si può piazzare sopra l'aria, e si rompe e lascia cadere il suo oggetto quando sparisce il blocco sotto                                                                                                              |
| `leaves`     | Marcisce, si cesoia, si colora e rilascia un arboscello, e porta il tag `minecraft:leaves`. Se lasciata `opaque`, si disegna piena, come le foglie veloci; imposta `"opaque": false` per vederci attraverso                                                                                          |
| `sapling`    | Cresce in un albero o in una delle tue strutture                                                                                                                                                                                                                                                     |
| `crop`       | Cresce per stadi, rilascia un seme e un prodotto, semi di grano e grano per quello che il file omette; con `tall`, alta più blocchi                                                                                                                                                                  |
| `flower`     | Una pianta di un blocco che sta sul terreno; con `tall`, alta più blocchi, piazzata tutta insieme                                                                                                                                                                                                    |
| `cane`       | Cresce verso l'alto in colonna, come le canne o il cactus                                                                                                                                                                                                                                            |
| `vine`       | Si arrampica e pende ai lati dei blocchi. Con `growth` cresce verso il basso fino a `maxHeight` e, con `spread`, si estende lateralmente sulle pareti vicine; senza, resta com'è stata piazzata                                                                                                      |
| `portal`     | Manda ciò che vi entra in un'altra dimensione                                                                                                                                                                                                                                                        |
| `container`  | Contiene un inventario che un giocatore può aprire, di qualsiasi dimensione, e può riempirsi da sé da una loot table la prima volta che viene aperto. Si disegna come un normale blocco o come un baule, a seconda di ciò che chiede il pack. Senza un oggetto `container` contiene tre file da nove |

### Chiavi del file

*blocchi*

| Chiave                          | Obbligatorio                                   | Valore                                                             | Predefinito                                                                                                      | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | sì, a meno che `compressable` non indichi `of` | oggetto JSON da nome della variante a variante                     |                                                                                                                  | Un blocco per voce. La chiave è il suo nome di registro, e dà il nome al suo blockstate, ai suoi modelli, alle sue texture e alla sua chiave lang                                                                                                                                                                                                                                                                                                                                                                 |
| `type`                          | no                                             | uno dei tipi qui sopra                                             | `basic`                                                                                                          | Quale forma assume il blocco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `material`                      | no                                             | uno dei [materiali dei blocchi](11-reference.md#elenchi-di-valori) | `rock`; `banner`: `wood`                                                                                         | Il blocco si comporta come si comportava quel materiale in 1.12.2: se lascia cadere qualcosa quando viene rotto a mano, come lo trattano i pistoni, se la lava lo incendia, se un liquido che scorre lo porta via e se un blocco piazzato lo sostituisce. Un `log` è sempre `wood`, `leaves` sempre `leaves`, una `vine` `vine`, una `torch` o `ladder` `circuits`, un `crop` `plants`, e `stairs` e un `wall` si comportano come il loro `modelBlock`                                                            |
| `soundType`                     | no                                             | uno dei [tipi di suono](11-reference.md#elenchi-di-valori)         | `stone`; `wood` per un `log`, `plant` per `leaves` e un `crop`, quello del `modelBlock` per `stairs` e un `wall` | Passi, rottura e posa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `mapColor`                      | no                                             | uno dei [colori della mappa](11-reference.md#elenchi-di-valori)    | dal materiale                                                                                                    | Come appare su una mappa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `harvestTool`                   | no                                             | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                         | `pickaxe`                                                                                                        | Quale strumento lo raccoglie, scritto per te nei tag `mineable` del gioco; `sword` va in `resourcedatapackloader:mineable/sword`, che gli strumenti `sword` di un pack estraggono. Per i drop conta solo su un materiale che richiede uno strumento. Come in 1.12.2, un piccone estrae anche `rock`, `iron` e `anvil` a piena velocità, e un'ascia `wood`, `plants` e `vine`. Qualsiasi altro nome, come `shears`, viene registrato nel log e lasciato fuori                                                      |
| `harvestToolLevel`              | no                                             | da 0 a 4                                                           | `0`                                                                                                              | 0 legno, 1 pietra, 2 ferro, 3 diamante, 4 netherite, scritto per te nei tag `needs_*_tool`. Un blocco `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` o `wall` lo ignora e prende il `harvestLevel` della variante, come in 1.12.2                                                                                                                                                                                                                                               |
| `silkHarvest`                   | no                                             | booleano                                                           | `true`                                                                                                           | `true`: il Tocco di velluto restituisce il blocco stesso. `false`: non lo restituisce, e il blocco cade come senza Tocco di velluto                                                                                                                                                                                                                                                                                                                                                                               |
| `opensWith`                     | no                                             | id di oggetto                                                      | nessuno                                                                                                          | Rende il blocco uno scrigno chiuso a chiave: romperlo lascia cadere il blocco stesso, e fare clic destro con l'oggetto indicato ne consuma uno, riproduce il suono di rottura del blocco, paga l'elenco `drops` della variante e rimuove il blocco. Qualsiasi altro clic mostra sulla barra delle azioni la riga `block.<pack>.<block>.locked` dai file lang                                                                                                                                                      |
| `openSound`                     | no                                             | nome di suono                                                      | il suono di rottura                                                                                              | Ciò che uno scrigno chiuso riproduce quando viene aperto al posto del suo suono di rottura. Un nome di 1.12.2 viene ancora letto, vedi [nomi dei suoni](11-reference.md#elenchi-di-valori)                                                                                                                                                                                                                                                                                                                        |
| `expDrop`                       | no                                             | oggetto JSON con `min` e `max`                                     | nessuno                                                                                                          | Esperienza lasciata cadere quando un giocatore rompe il blocco, o quando un mob del pack che raccoglie esperienza lo scava; pistoni, acqua ed esplosioni non ne fanno cadere. Il Tocco di velluto la toglie solo quando `silkHarvest` è `true`                                                                                                                                                                                                                                                                    |
| `creativeTab`                   | no                                             | nome di scheda                                                     | nessuno                                                                                                          | La scheda in cui compare, vedi [Schede creative](03-blocks-and-items-2.md#schede-creative)                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `renderLayer`                   | no                                             | `solid`, `cutout`, `cutout_mipped`, `translucent`                  | adatto al tipo                                                                                                   | Come viene disegnato. Per impostazione predefinita, `cutout_mipped` per `pane` e per `leaves`, `cutout` per `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` e `bell`, `translucent` per `portal`, altrimenti `solid` (oppure `cutout` se `opaque` è false). Vale anche per un modello che fornisci tu; un valore che imposti ha la precedenza                                                                                                                                  |
| `opaque`                        | no                                             | booleano                                                           | `true`                                                                                                           | `true`: blocca interamente vista e luce. `false`: non lo fa. Il valore predefinito è `false` per un contenitore con modello di baule; lo stesso vale per `sapling`, `flower`, `crop`, `cane` e `vine`                                                                                                                                                                                                                                                                                                             |
| `fullCube`                      | no                                             | booleano                                                           | uguale a `opaque`                                                                                                | `true`: riempie tutto il suo spazio. `false`: non lo riempie                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lightOpacity`                  | no                                             | da 0 a 255                                                         | `255` quando opaco, altrimenti `0`                                                                               | Quanta luce assorbe: 15 o più la ferma tutta, e `0` lascia passare direttamente la luce del sole. Una `slab` mantiene quella del gioco, e un contenitore con modello di baule lascia passare la luce                                                                                                                                                                                                                                                                                                              |
| `slipperiness`                  | no                                             | decimale                                                           | `0.6`                                                                                                            | Il ghiaccio è `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `flammability`                  | no                                             | intero                                                             | `0`                                                                                                              | Con quanta facilità il fuoco lo consuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `fireSpread`                    | no                                             | intero                                                             | `0`                                                                                                              | Con quanta facilità il fuoco si propaga da esso                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantPower`                  | no                                             | numero da 0 a 15                                                   | `0`                                                                                                              | Quanta potenza questo blocco aggiunge al tavolo per incantesimi quando sta nell'anello attorno al tavolo, come fanno le librerie. Una libreria vale `1`, e il tavolo legge al massimo 15 di potenza in tutto.                                                                                                                                                                                                                                                                                                     |
| `explosionResistanceDivisor`    | no                                             | decimale                                                           | `1.0`                                                                                                            | Divide la `resistance` di ogni variante contro le esplosioni                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `modelBlock`                    | no                                             | nome di blocco                                                     | `minecraft:stone`                                                                                                | Blocco di cui si prende in prestito il modello quando il tuo non include né texture né modello propri                                                                                                                                                                                                                                                                                                                                                                                                             |
| `itemModel`                     | no                                             | `state`, `item`                                                    | `state`                                                                                                          | `state` segue il blockstate, `item` cerca un file proprio, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `tint`                          | no                                             | `biome`, `none` o un colore esadecimale                            | nessuno                                                                                                          | Per mostrarsi serve un `tintindex` nel modello                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `plantTypes`                    | no                                             | elenco di [tipi di pianta](11-reference.md#elenchi-di-valori)      | nessuno                                                                                                          | Cosa si può piantare su di esso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `needsOxygen`                   | no                                             | `true`, `false`                                                    | `true`                                                                                                           | `true` per impostazione predefinita; `false` mantiene il blocco vivo sui pianeti di Ad Astra senza ossigeno                                                                                                                                                                                                                                                                                                                                                                                                       |
| `behavesAs`                     | no                                             | elenco di `till`, `path`, `bush`, `animals`                        | nessuno                                                                                                          | Comportamenti vanilla da assumere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `blocksSpawns`                  | no                                             | oggetto con `radius`, `mobs`, `entities`                           | nessuno                                                                                                          | Gli spawn naturali di mob entro `radius` da questo blocco vengono bloccati. Vedi [Schermi contro spawn e meteo](#schermi-contro-spawn-e-meteo)                                                                                                                                                                                                                                                                                                                                                                    |
| `blocksWeather`                 | no                                             | oggetto con `radius`                                               | nessuno                                                                                                          | Pioggia e neve si fermano nelle colonne entro `radius` da questo blocco. Vedi [Schermi contro spawn e meteo](#schermi-contro-spawn-e-meteo)                                                                                                                                                                                                                                                                                                                                                                       |
| `bounds`                        | no                                             | elenco di sei numeri, da 0 a 1                                     | blocco intero                                                                                                    | La sagoma su cui miri, come `[x1, y1, z1, x2, y2, z2]`, e anche la scatola di collisione, a meno che `collision` non ne imposti una propria                                                                                                                                                                                                                                                                                                                                                                       |
| `collision`                     | no                                             | `false`, o una lista di sei numeri da 0 a 1                        | quella del blocco                                                                                                | Ciò contro cui urtano le entità e su cui stanno in piedi, come `[x1, y1, z1, x2, y2, z2]`. `false`: le attraversano senza ostacoli. Una scatola o un valore non valido viene scritto nel log e ignorato                                                                                                                                                                                                                                                                                                           |
| `speedFactor`                   | no                                             | numero, 0 o più                                                    | `1`                                                                                                              | A ogni tick in cui un'entità sta sul blocco, la sua velocità viene moltiplicata per questo valore. Sotto `1` la rallenta, sopra `1` la accelera                                                                                                                                                                                                                                                                                                                                                                   |
| `jumpFactor`                    | no                                             | numero, 0 o più                                                    | `1`                                                                                                              | Moltiplica il salto di un mob o di un giocatore che salta dal blocco. `0` impedisce di saltare                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `requires`                      | no                                             | elenco di id di mod o namespace di pack                            | nessuno                                                                                                          | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `particle`                      | solo torch                                     | `none`, `flame`, `colored`                                         | `flame`                                                                                                          | La particella sopra una torcia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `particleColor`                 | solo torch                                     | colore esadecimale                                                 | `FFFFFF`                                                                                                         | Usato quando `particle` è `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `smoke`                         | solo torch                                     | booleano                                                           | `true`                                                                                                           | `true`: fa fumo. `false`: non fa fumo                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `leafSapling`                   | solo leaves                                    | nome di blocco                                                     | nessuno                                                                                                          | L'arboscello che lasciano cadere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `leafSaplingChance`             | solo leaves                                    | intero                                                             | `5`                                                                                                              | Probabilità in percentuale, da 0 a 100, che una foglia rotta lasci cadere il germoglio. Più è alta, più spesso cade, e ogni livello di fortuna ne aggiunge 2.                                                                                                                                                                                                                                                                                                                                                     |
| `seed`                          | solo crop                                      | nome di oggetto                                                    | `minecraft:wheat_seeds`                                                                                          | L'oggetto che la pianta, e ciò che lascia cadere una coltura non matura                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `produce`                       | solo crop                                      | nome di oggetto                                                    | `minecraft:wheat`                                                                                                | Ciò che dà il raccolto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `maxAge`                        | solo crop                                      | intero                                                             | `7`                                                                                                              | Quante fasi di crescita                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `growth`                        | solo piante                                    | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Crescita](#crescita)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `tall`                          | crop, flower                                   | oggetto JSON                                                       | nessuno                                                                                                          | Alta più blocchi. Vedi [Piante alte](#piante-alte)                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sapling`                       | solo sapling                                   | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Arboscelli](#arboscelli)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `portal`                        | solo portal                                    | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Portali e varchi](06-the-world-1.md#portali-e-varchi)                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `container`                     | solo container                                 | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Contenitori](#contenitori)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway`                       | solo portway                                   | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Passaggi](#passaggi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bell`                          | solo bell                                      | oggetto JSON                                                       | nessuno                                                                                                          | Vedi [Campane](#campane)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `tagged`                        | no                                             | `true` o `false`                                                   | `true`                                                                                                           | Solo per `log`: `false` lascia il blocco fuori dal tag `minecraft:logs`, ed è ciò che fa `pillar`                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `weight`                        | no                                             | numero da 0 in su                                                  | nessuno                                                                                                          | Peso portato dell'oggetto del blocco, nell'unità dei file dei pesi. Prevale su ogni voce dei file dei pesi. Vedi [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                                                                                                                                                                                                                           |
| `contactDamage`                 | no                                             | oggetto JSON                                                       | nessuno                                                                                                          | Ferisce le creature viventi che stanno sul blocco, come fa il magma in vanilla: `amount` danni (`1.0`, da 0 in su) di `damageType` (`hot_floor`) ogni `every` tick (`20`, almeno 1). I fluidi usano invece le loro chiavi `creatures`.                                                                                                                                                                                                                                                                            |
| `contactDamage.skipsFireImmune` | no                                             | booleano                                                           | `true`                                                                                                           | `true` risparmia il danno a una creatura immune al fuoco. `false` lo infligge anche a lei.                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `contactDamage.sneakSafe`       | no                                             | booleano                                                           | `false`                                                                                                          | `true` risparmia il danno a un giocatore che si accovaccia. `false` lo infligge anche a lui.                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `randomTick`                    | no                                             | oggetto                                                            | nessuno                                                                                                          | Il blocco diventa un altro blocco al proprio tick casuale. `becomes` è lo stato di blocco che diventa (obbligatorio), `chance` la probabilità per tick casuale (da `0` a `1`, predefinito `1`) e `sound` un suono riprodotto al blocco quando cambia (predefinito nessuno). Il `randomTickSpeed` del mondo deve essere sopra 0. Vale per i blocchi semplici e i tipi costruiti su di essi, non per piante, fluidi o altri tipi con un proprio tick. Un blocco con `spreadsOnto` continua a diffondersi come prima |
| `detector`                      | no                                             | nome, come `gate_sensor`                                           | nessuno                                                                                                          | Fa segnalare al blocco le variazioni di redstone. Riceve uno stato di blocco `powered`, che si accende e si spegne quando il segnale di redstone lo raggiunge e lo lascia, e fa scattare un evento `detector_change`. Funziona solo sui blocchi `basic`, `ore` e `container`. Altrimenti RDPL registra un errore e ignora `detector`                                                                                                                                                                              |
| `detectorOnPlace`               | no                                             | booleano                                                           | `false`                                                                                                          | Solo con `detector`. `true`: piazzare il blocco fa scattare anche `detector_change`, che sia alimentato o no. `false`: scatta solo quando la sua energia cambia più avanti                                                                                                                                                                                                                                                                                                                                        |

Un blocco con `detector` segnala le variazioni di redstone agli script, come [evento `detector_change`](09-control-1.md#eventi-di-script). Il suo stato `powered` viene salvato con il mondo, quindi un riavvio non fa perdere nulla. Entrambi gli stati si disegnano con la variante che il file blockstate già indica, e il modello è lo stesso per ciascuno, quindi il blockstate non ha bisogno di varianti `powered`. Un rilevatore posto accanto a una fonte di energia la registra come alimentata senza far scattare l'evento, a meno che `detectorOnPlace` non sia `true`. Aggiungere `detector` a blocchi già piazzati li carica non alimentati, e segnalano al loro prossimo aggiornamento di vicinato. Rimuovere `detector` da un pacchetto carica ogni rilevatore come blocco semplice, senza lo stato `powered`.

### Strati compressi

*blocchi*

`compressable` impila strati sulla prima variante di un file di blocco. Quella variante è lo strato 0, e per ogni file si crea un solo insieme di strati. Lo strato n è un blocco proprio, `<name>_compressed_<n>`, con n da 1 a 20. Durezza e resistenza crescono con ogni strato, ogni strato rilascia se stesso, e strumento e suono vengono dalla base.

Ogni strato riceve anche il tag di oggetto e blocco `c:compressed/<name>/<n>x`, e una texture più scura di quella sotto, con una cornice che cresce. Una base che brucia dà a ogni strato dieci volte il tempo di combustione dello strato sottostante. Il tempo di combustione si ferma a 2147483647.

Un blocco `container` o un blocco con `detector` non può fare da base, perché gli strati sono blocchi semplici senza nessuno dei due. RDPL registra un errore e non crea strati per esso.

Un file senza un blocco proprio può comprimere invece un oggetto, con `item`. Lo strato 0 è allora un blocco che RDPL crea, `<name>_compressed_0`: nove dell'oggetto lo creano, e lui torna a nove. La sua texture è quella dell'oggetto stesso su uno sfondo del colore dell'oggetto, scurita. Come in Additional Compression, lo strato 0 ha durezza 6 e brucia dieci volte più a lungo di un oggetto, e i tag partono da `1x` per lo strato 0.

Per disegnare tu stesso gli strati, inserisci un PNG dove RDPL ne disegnerebbe uno: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, dove `<namespace>` è il namespace del file e `<n>` è il numero dello strato. RDPL disegna solo gli strati che i tuoi pacchetti non forniscono, quindi puoi sostituire uno strato o tutti. Per mantenere l'oscuramento e la cornice di RDPL ma partire da un'immagine diversa, assegna invece al file una `texture`: ogni strato viene costruito a partire da essa.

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| Chiave    | Obbligatorio                   | Valore                            | Predefinito        | Cosa fa                                                                                                                                                                                                                                                                                                    |
| --------- | ------------------------------ | --------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sì                             | da 1 a 20                         |                    | Quanti strati costruire sopra lo strato 0. Abbassarlo più tardi lascia i blocchi piazzati; gli ID degli strati rimossi vengono letti come lo strato più alto rimasto                                                                                                                                       |
| `of`      | solo senza `variants` e `item` | `id`, es. `minecraft:cobblestone` | nessuno            | Il blocco da comprimere in un file senza `variants`: un blocco di un altro mod, un blocco vanilla o un blocco definito da un pack                                                                                                                                                                          |
| `item`    | solo senza `variants` e `of`   | `id`, es. `minecraft:flint`       | nessuno            | L'oggetto da comprimere in un file senza `variants`: un oggetto di un altro mod o un oggetto vanilla. Lo strato 0 è un blocco che RDPL crea da nove di essi                                                                                                                                                |
| `texture` | no                             | percorso della texture            | modello della base | La texture di base da cui sono costruiti gli strati, al posto di quella che RDPL legge dal modello della base o dell'oggetto                                                                                                                                                                               |
| `recipes` | no                             | booleano                          | `true`             | `true` aggiunge le ricette `<name>_compress_<n>` e `<name>_decompress_<n>`: nove dello strato n-1 in una griglia 3x3 diventano uno dello strato n, e uno torna a nove. Per un `item`, `_compress_0` e `_decompress_0` trasformano nove oggetti nello strato 0 e viceversa. `false` non ne aggiunge nessuna |

### Chiavi delle varianti

*blocchi*

| Chiave          | Obbligatorio | Valore                               | Predefinito             | Cosa fa                                                                                                                                                                                                             |
| --------------- | ------------ | ------------------------------------ | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | no           | decimale                             | `1.0`                   | Quanto ci vuole a romperlo. L'ossidiana è `50`, `-1` è infrangibile                                                                                                                                                 |
| `resistance`    | no           | decimale                             | `5.0`                   | Resistenza alle esplosioni come la legge 1.12.2: il blocco mantiene tre quinti della cifra, quindi `10` dà il `6` della pietra                                                                                      |
| `light`         | no           | da 0 a 15                            | `0`                     | Luce emessa                                                                                                                                                                                                         |
| `harvestLevel`  | no           | da 0 a 4                             | `0`                     | Il livello di strumento di un blocco `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` o `wall`, al posto del `harvestToolLevel` del file. Gli altri tipi seguono il valore del file |
| `rarity`        | no           | `common`, `uncommon`, `rare`, `epic` | `common`                | Colore del nome nel tooltip                                                                                                                                                                                         |
| `maxSize`       | no           | da 1 a 64                            | `64`                    | Dimensione della pila                                                                                                                                                                                               |
| `tags`          | no           | elenco di id di tag                  | nessuno                 | Tag di blocchi e oggetti in cui viene scritta questa variante, come `forge:ores/ruby` in 1.20.1 o `c:ores/ruby` in 1.21.1. I file dei tag vengono generati per te                                                   |
| `drops`         | no           | elenco di drop                       | lascia cadere sé stesso | Cosa si ottiene rompendolo                                                                                                                                                                                          |
| `contactDamage` | no           | oggetto JSON                         | quello del file         | Sostituisce il `contactDamage` del file per questa variante; `{ "amount": 0 }` lo disattiva                                                                                                                         |
| `container`     | no           | oggetto con `rows` e `columns`       | quello del file         | Su un blocco contenitore, la dimensione propria di questa variante. Vedi [Contenitori](#contenitori)                                                                                                                |
| `portal`        | solo portale | oggetto JSON                         | quello del file         | Il portale proprio di questa variante al posto di quello del file, scritto come in [Portali e varchi](06-the-world-1.md#portali-e-varchi). Il file ne ha comunque bisogno di uno proprio                            |

**I nomi sono permanenti.** La chiave di una variante viene scritta in ogni mondo salvato che la contiene. Rinominarla in seguito trasforma i blocchi piazzati in aria, a meno che una [rinomina del registro](02-how-packs-work.md#ridenominazioni-nel-registro) non mappi il vecchio nome sul nuovo. Un file può contenere quante varianti vuole; ognuna è un blocco a sé, e una chiave `meta` da un pack 1.12.2 viene ignorata con una nota nel log.

### Drop

*blocchi*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Chiave        | Obbligatorio | Valore                   | Predefinito                                     | Cosa fa                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------------ | ------------------------ | ----------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | uno dei due  | nome di blocco o oggetto |                                                 | Ciò che viene lasciato cadere                                                                                                                                                                                                                                                                                                      |
| `entity`      | uno dei due  | nome di entità           |                                                 | Un'entità liberata quando il blocco si rompe, al posto di un oggetto                                                                                                                                                                                                                                                               |
| `amount`      | no           | intero o intervallo      | `1`                                             | Quanti                                                                                                                                                                                                                                                                                                                             |
| `chance`      | no           | da 0 a 100               | `100`, oppure `0` quando `guaranteed` è `false` | Con che frequenza avviene il drop                                                                                                                                                                                                                                                                                                  |
| `weight`      | no           | intero                   | `0`                                             | Sopra zero, la voce entra in un insieme che produce esattamente un drop. Vedi sotto                                                                                                                                                                                                                                                |
| `bonusChance` | no           | elenco di interi         | nessuno                                         | Elenco di probabilità in percentuale, una per livello di fortuna a partire da nessuna fortuna. Ognuna è la probabilità che il drop esca ancora una volta, la stessa quantità di nuovo, tirata con gli stessi dadi di `chance`, così non aggiunge mai più di uno in più. L'ultima voce vale anche per i livelli di fortuna più alti |
| `guaranteed`  | no           | booleano                 | `true`                                          | Scorciatoia legacy per `chance`. `true` vale `100`, `false` vale `0`                                                                                                                                                                                                                                                               |

Ogni voce senza `weight` viene decisa per conto proprio, quindi un blocco con tre voci può lasciar cadere tutte e tre, oppure nessuna. Dai un `weight` alle voci e smettono di essere indipendenti: formano un unico insieme, di cui ogni volta che il blocco si rompe ne viene scelta esattamente una, con probabilità proporzionali ai pesi. Qui sopra, diamante e smeraldo condividono un insieme con peso da uno a quattro, quindi ne esce sempre uno dei due e lo smeraldo esce quattro volte su cinque, mentre il rubino e il carbone sono decisi separatamente e il pesciolino d'argento è un caso a sé. Oggetti ed entità formano insiemi separati, quindi un oggetto con peso e un'entità con peso non competono tra loro.

Una voce che nomina un'`entity` ne libera una dove stava il blocco, rivolta in una direzione casuale, e a un mob viene dato il trattamento di spawn consueto per la difficoltà locale, così arriva con l'equipaggiamento e gli effetti che avrebbe avuto. `amount` decide quanti, `chance` quanto spesso, `weight` la mette nell'insieme delle entità. Avviene nel momento in cui il blocco si rompe, comunque si sia rotto, quindi un'esplosione o un pistone le libera esattamente come fa un piccone. `bonusChance` e la fortuna non significano nulla per un'entità e vengono ignorati.

Un drop che indica sia un `block` sia un'`entity` usa l'entità e lo segnala nel log.

I drop vengono scritti in una loot table generata, `loot_tables/blocks/<name>.json` sotto il namespace del pack, a meno che il pack non ne includa una propria in quel percorso: in tal caso è il file del pack che il blocco usa e `drops` non viene letto.

### Crescita

*blocchi*

Per `crop`, `flower`, `cane` e `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Chiave            | Obbligatorio | Valore                                  | Predefinito              | Cosa fa                                                                                                                                                                                                                                                                                                                                        |
| ----------------- | ------------ | --------------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | no           | intero, oppure `{ "min": 0, "max": 2 }` | `1`                      | Solo colture. Quanti oggetti da raccolto dà una coltura completamente cresciuta, tirati a ogni raccolto. Un `min` di 0 può non dare nulla. I semi non cambiano. Con `tall` e `produceFrom: all`, anche ogni parte matura tira il dado.                                                                                                         |
| `stages`          | no           | intero                                  | `16`                     | Fasi di crescita prima di essere completo. Una vite prova a crescere a uno ogni tanti tick casuali                                                                                                                                                                                                                                             |
| `spread`          | no           | intero                                  | `0`                      | Solo vite. `0` o `1` disattiva la diffusione laterale. Oltre, una vite si diffonde di un blocco di lato solo finché meno di questo numero della stessa vite, lei compresa, si trovano entro due blocchi di lato e uno sopra o sotto di essa, quindi un numero più alto la lascia crescere più fitta. Non arriva mai oltre il blocco successivo |
| `maxHeight`       | no           | intero                                  | `3`                      | Cane e vine. Quanto cresce alta la colonna, o quanto in basso pende una vite; una vite a `1` non cresce né si diffonde                                                                                                                                                                                                                         |
| `soil`            | no           | elenco di nomi di blocco                | quello consueto del tipo | Su cosa sta                                                                                                                                                                                                                                                                                                                                    |
| `drop`            | no           | nome di oggetto                         | nessuno                  | Cane e vine. Ciò che lascia cadere quando viene rotto; un fiore lascia cadere sé stesso                                                                                                                                                                                                                                                        |
| `dropCount`       | no           | intero                                  | `1`                      | Cane e vine. Quanti                                                                                                                                                                                                                                                                                                                            |
| `needsSky`        | no           | booleano                                | `false`                  | `true`: cresce solo dove il cielo è visibile. `false`: non ha bisogno del cielo                                                                                                                                                                                                                                                                |
| `needsWater`      | no           | booleano                                | `false`                  | `true`: cresce solo vicino all'acqua. `false`: non ha bisogno dell'acqua                                                                                                                                                                                                                                                                       |
| `waterRange`      | no           | intero                                  | `1`                      | Quanto può essere lontana quell'acqua                                                                                                                                                                                                                                                                                                          |
| `damage`          | no           | booleano                                | `false`                  | `true`: ferisce ciò che lo tocca. `false`: non lo fa                                                                                                                                                                                                                                                                                           |
| `damageAmount`    | no           | decimale, mezzi cuori                   | `1.0`                    | Quanto fa male                                                                                                                                                                                                                                                                                                                                 |
| `breaksNeighbors` | no           | booleano                                | `false`                  | `true`: rompe i blocchi piazzati accanto a sé, come il cactus. `false`: non lo fa                                                                                                                                                                                                                                                              |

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

**Riquadro e aspetto.** Nessuna parte ha collisione. La base mantiene il riquadro della coltura vanilla per età fino alla sua prima età di `rise`, poi è un blocco pieno, e una parte è un blocco pieno rientrato di due pixel per lato. Prendi blocco su una parte dà il seme, o l'oggetto della base su un fiore. Le parti sono blocchi a sé, e i loro blockstate e modelli sono generati dalle texture indicate in [Modelli, blockstate e texture](#modelli-blockstate-e-texture): `<name>_part<n>_stage<age>` per una coltura, disegnata in base a `age`, e `<name>_part<n>` per un fiore, ciascuna con la texture della base come ripiego. Disegna lo stelo sulla base e sulle parti di mezzo, e la spiga in cima.

### Diffusione

*blocchi*

Per i blocchi `basic` e `ore`. Un blocco che indica i blocchi su cui si diffonde si comporta come l'erba che si diffonde sulla terra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Chiave        | Obbligatorio | Valore                   | Predefinito | Cosa fa                                                                |
| ------------- | ------------ | ------------------------ | ----------- | ---------------------------------------------------------------------- |
| `spreadsOnto` | no           | elenco di nomi di blocco | nessuno     | Blocchi su cui si diffonde. Il primo è ciò in cui torna a trasformarsi |

Il blocco riceve random tick e segue l'erba vanilla. Dove la luce sopra di esso è 9 o più, fa quattro tentativi per tick in un punto casuale fino a un blocco per lato e da tre blocchi sotto a uno sopra. Il punto si trasforma in questo blocco se è un blocco elencato, la luce sopra il punto è 4 o più e il blocco sopra di esso blocca al massimo 2 di luce. Dove la luce sopra di esso è inferiore a 4 e il blocco sopra di esso blocca più di 2 di luce, torna a trasformarsi nel primo blocco elencato. `minecraft:dirt` è solo la terra semplice, e `minecraft:coarse_dirt` è la terra grezza.

### Arboscelli

*blocchi*

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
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
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| Chiave       | Obbligatorio | Valore                   | Predefinito            | Cosa fa                                                                                                                                                                                        |
| ------------ | ------------ | ------------------------ | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | no           | elenco di nomi di blocco | nessuno                | Su cosa crescerà                                                                                                                                                                               |
| `stages`     | no           | intero                   | `2`                    | Fasi di crescita prima di diventare un albero                                                                                                                                                  |
| `chance`     | no           | intero                   | `7`                    | Una su N per random tick                                                                                                                                                                       |
| `light`      | no           | da 0 a 15                | `9`                    | Livello di luce necessario                                                                                                                                                                     |
| `log`        | no           | nome di blocco           | `minecraft:oak_log`    | Blocco del tronco                                                                                                                                                                              |
| `leaves`     | no           | nome di blocco           | `minecraft:oak_leaves` | Blocco delle foglie                                                                                                                                                                            |
| `height`     | no           | intero                   | `4`                    | Altezza del tronco                                                                                                                                                                             |
| `vines`      | no           | booleano                 | `false`                | `true`: fa pendere viti dalle foglie. `false`: non ne fa                                                                                                                                       |
| `structure`  | no           | `namespace:name`         | nessuno                | Cresce in questo modello invece che in un albero generato                                                                                                                                      |
| `structures` | no           | elenco                   | nessuno                | Più modelli in cui crescere, uno scelto a ogni crescita. Ogni voce è `{ "structure": "namespace:name", "weight": 3 }`, oppure un nome semplice per probabilità uguali. Sostituisce `structure` |

**Crescita degli alberi.** Dai all'arboscello una lista `trees` e non fa più cadere il suo albero in un pezzo solo. Dopo le proprie fasi inizia un albero che cresce di pochi blocchi alla volta, fino alla forma finale che elenchi. Ogni chiave qui sotto è facoltativa, e senza `trees` nessuna di esse viene letta, quindi l'arboscello funziona come sopra. Con `trees` presente, `structure` e `structures` vengono ignorate e il caricamento scrive un avviso.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
| `bonemealChecks` | no                  | booleano                 | `false`                                                             | `true`: un passo di farina d'ossa richiede anche le condizioni, e lo spazio viene sempre controllato. `false`: richiede solo lo spazio                                                                                                                                                                                                                             |
| `biomes`         | no                  | elenco di id di bioma    | qualsiasi bioma                                                     | L'albero cresce solo in questi biomi                                                                                                                                                                                                                                                                                                                               |
| `needsSky`       | no                  | booleano                 | `false`                                                             | Come per le piante. `true`: la punta in crescita deve vedere il cielo. `false`: non ha bisogno del cielo                                                                                                                                                                                                                                                           |
| `needsWater`     | no                  | booleano                 | `false`                                                             | Come per le piante. `true`: l'acqua deve essere vicina alla base. `false`: non ha bisogno dell'acqua                                                                                                                                                                                                                                                               |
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valore                                                | Predefinito                                                                                                                    | Cosa fa                                                                                                                                                                                                  |
| ------------------ | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` di un modello                        | nessuno                                                                                                                        | La forma finale è il modello, centrato sull'arboscello come una `structure` sopra, poi specchiato e ruotato attorno alla sua colonna centrale. Il tronco deve stare su quella colonna                    |
| `turns`, `mirrors` | liste, come per `turns` e `mirrors` di una `impronta` | solo `none`                                                                                                                    | Scelte una volta quando l'albero inizia. Solo una voce `structure` le legge; altrove scrivono un avviso                                                                                                  |
| `vanilla`          | `minecraft:<name>_sapling`                            | nessuno                                                                                                                        | La forma finale è l'albero che quell'arboscello vanilla farebbe crescere in questo punto, con le sue probabilità vanilla e la sua regola 2x2. Un id di un altro mod è un errore e la voce viene scartata |
| `own`              | `true`                                                | nessuno                                                                                                                        | La forma finale è l'albero che l'arboscello abbinato cresce da sé. Un blocco tuo usa il suo albero generato; un arboscello vanilla usa il proprio, come con `vanilla`                                    |
| `inSteps`          | booleano                                              | `true` per `structure`, `vanilla`, e `own` su un arboscello vanilla o RDPL; `false` per `own` su un arboscello di un altro mod | `true` fa crescere l'albero a passi. `false` piazza la forma intera quando l'albero inizia, così un albero di mod cresce come il suo mod l'ha disegnato a meno che tu non scelga di attivarlo            |
| `weight`           | intero, 1 o più                                       | `1`                                                                                                                            | La sua quota nella scelta                                                                                                                                                                                |

## Contenitori

*blocchi e oggetti*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Impostazione      | Tipo             | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------- | ---------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | intero           | `3`         | Quante file di slot, da 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `columns`         | intero           | `9`         | Quanti slot per fila, da 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `lootTable`       | testo            | vuoto       | Una loot table assegnata al blocco la prima volta che qualcosa ne raggiunge il contenuto: un giocatore che lo apre, una tramoggia, un comparatore o la rottura, esattamente come si riempie un baule di un dungeon. Un contenitore piazzato da un giocatore non la assegna mai. Vuoto lo lascia vuoto all'inizio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `chestModel`      | booleano o testo | `false`     | `true` lo disegna come un baule con un coperchio che si apre, con la grafica del baule vanilla. `false` lo disegna come un normale blocco dalla tua texture; un nome di texture come `mypack:entity/chest/strongbox` usa invece il tuo foglio del baule, sia per il blocco piazzato sia per l'oggetto. Un blocco con modello di baule imposta inoltre `opaque` su `false` per impostazione predefinita, come fa un baule vanilla, così la luce non viene bloccata dal blocco e il baule non viene disegnato scuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `facing`          | booleano         | `false`     | `true`: il blocco piazzato rivolge il fronte, il lato nord del modello, verso il giocatore. Su 1.12.2 il tuo file blockstate deve nominare le varianti, per esempio `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; nelle versioni successive il blockstate generato ruota il modello, e anche il tuo file può nominare `facing`. Lo ruotano anche le strutture. Solo per i blocchi; su un oggetto, o insieme a `chestModel` o `shulkerModel`, viene registrato un errore                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `shulkerModel`    | booleano o testo | `false`     | `true` lo disegna come una scatola di shulker il cui coperchio si alza e ruota mentre si apre, con i suoni di apertura e chiusura della scatola vanilla e la grafica viola vanilla. Un nome di texture come `minecraft:entity/shulker/shulker_red`, oppure un tuo foglio disposto come quello vanilla, disegna invece quello, sia per il blocco piazzato sia per l'oggetto. La scatola guarda verso il lato del blocco contro cui è stata piazzata, come una scatola di shulker vanilla, quindi sta in piedi su un pavimento, pende da un soffitto e giace di fianco contro un muro. Imposta `opaque` su `false` per impostazione predefinita, come fa `chestModel`. Se si impostano entrambi, viene disegnato un baule e `shulkerModel` viene ignorato, con una riga di errore che lo dice. `false` disegna come impostato da `chestModel`                                                                                                                                         |
| `guiTexture`      | testo            | vuoto       | Un'immagine di sfondo tua per la schermata. Vuoto ne disegna una dalla schermata del baule vanilla, delle dimensioni che righe e colonne richiedono                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `guiWidth`        | intero           | nessuno     | Quanto è larga la schermata, disegnata dall'angolo in alto a sinistra di quell'immagine letta come un foglio 256 per 256, obbligatorio con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `guiHeight`       | intero           | nessuno     | Quanto è alta la schermata, obbligatorio con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `keepContents`    | booleano         | `false`     | `true`: rompendo il blocco, cade come un unico oggetto che conserva tutto ciò che contiene, come una scatola di shulker, e piazzando quell'oggetto tutto torna al suo posto. Cade come sé stesso al posto di qualsiasi lista `drops`, con qualunque attrezzo e anche in un'esplosione, mantiene il nome dato con l'incudine e non si impila; un giocatore in modalità creativa che ne rompe uno vuoto non ottiene nulla. Il tooltip dell'oggetto indica quante pile contiene. Non può entrare in un altro contenitore del pack né in uno portato addosso, e una tramoggia non può inserirlo in un blocco con `keepContents`, quindi nulla viene annidato; un oggetto contenitore che si trovava già dentro cade quando il blocco si rompe. Solo per i blocchi. `false`: il contenuto si sparge come prima                                                                                                                                                                           |
| `ender`           | booleano         | `false`     | `true` apre il deposito personale del giocatore al posto degli slot del contenitore, come fa un baule dell'Ender. Ogni contenitore con `ender` a `true`, blocco o oggetto, tenuto in mano o indossato in uno slot Curios, apre quello stesso deposito, e ciò che ogni giocatore vi mette è solo suo, a meno che `enderOwner` non scelga un altro deposito. Il deposito viene salvato con il mondo, uno per giocatore in tutte le dimensioni, e si conserva alla morte; contiene fino a 108 slot, e un contenitore mostra i primi `rows` × `columns`, quindi uno più piccolo lascia gli altri fuori vista senza perderli. `lootTable` e `keepContents` vi sono ignorati, con una riga di errore che lo dice. Una tramoggia o un tubo può inserire oggetti al suo interno solo se `enderAutomation` è `true`. `false`: il contenitore mantiene i propri slot                                                                                                                          |
| `enderAutomation` | booleano         | `false`     | Solo su un blocco con `ender`. `true`: le tramogge, i tubi e i comparatori lavorano allora con il deposito del giocatore che ha piazzato il blocco, che sia online o no: vi inseriscono oggetti, ne prelevano e leggono quanto è pieno, sui primi `rows` × `columns` slot. Chi apre il blocco vede comunque il proprio deposito. Un blocco piazzato da qualcosa che non è un giocatore, o piazzato prima che questa opzione fosse impostata a `true` in una versione precedente, non ha proprietario e resta chiuso all'automazione finché non viene rotto e piazzato di nuovo. Senza `ender`, viene ignorato con una riga di errore. `false`: tramogge, tubi e comparatori non raggiungono il deposito                                                                                                                                                                                                                                                                             |
| `contentsLine`    | booleano         | `false`     | Solo per un oggetto: `true` aggiunge al tooltip dell'oggetto una riga, `Contiene 3 pile`, che conta le pile che contiene, come fa già un blocco con `keepContents`. `false` non mostra nessuna riga sull'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `enderChest`      | boolean          | `false`     | `true`, su un contenitore con `ender`, al massimo 27 slot, `enderOwner` `player` e senza `enderAutomation`: apre la cassa dell'Ender vanilla del proprietario al posto del deposito del giocatore, finché il proprietario è online. Su ogni altro contenitore viene segnalato nel log e ignorato. `false`: apre il deposito del giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `enderOwner`      | testo            | `player`    | Su un contenitore `ender`, di chi si apre il deposito. `player`: quello di chi lo apre. `team`: un deposito condiviso dalla squadra di chi apre. `placer`: il deposito del giocatore che ha piazzato il blocco, per tutti. Senza squadra, o senza piazzatore come un oggetto portato in mano, si apre il deposito personale di chi apre. Su un contenitore senza `ender` viene segnalato nel log e ignorato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `tooltip`         | booleano         | `false`     | `true`: l'oggetto riceve righe grigie di descrizione sul contenitore: di quale archivio dell'Ender apre, cosa piazza come o in cosa si lava, gli usi rimasti e lo slot di Curios, ciascuna solo dove vale. Con `vanillaClients` attivo non ne viene mostrata nessuna. `false`: nessuna riga del genere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `blacklist`       | elenco di testi  | nessuno     | Oggetti che non possono essere inseriti, come id di oggetto o tag di oggetti con `#`. Clic, clic con shift e tramogge li rifiutano. Gli oggetti contenitore e le scatole in stile shulker che conservano il contenuto vengono sempre rifiutati già di base                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `uses`            | intero           | `0`         | Su un oggetto contenitore trasportato, quante volte può essere aperto. Ogni apertura ne usa una; al limite resta nell'inventario e rifiuta di aprirsi. Una barra mostra quanto resta. `0` è illimitato. Un blocco lo ignora, con una riga di errore che lo dice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornOut`         | testo            | `keep`      | Cosa fa un contenitore portato addosso quando finiscono i suoi `uses`: `keep` resta e rifiuta di aprirsi, `break` si consuma all'ultima apertura. Il contenuto dell'archivio dell'Ender non va mai perso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `washesTo`        | testo            | vuoto       | Cliccando con destro un calderone che contiene acqua con questo oggetto, si trasforma nell'oggetto indicato qui, `modid:item`, mantenendo il contenuto, il nome e tutto il resto salvato su di esso. L'acqua del calderone scende di un livello, come accade per un'armatura di cuoio, anche in creativa. Entrambi gli oggetti devono avere gli stessi `rows`, `columns` e `ender`, altrimenti una riga di errore lo dice e non si lava nulla. Accovacciarsi lo salta. Vuoto: il calderone non fa nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `placesAs`        | testo            | vuoto       | Accovacciati e fai clic destro su un blocco con questo oggetto: viene posato come blocco contenitore qui indicato, `modid:block`, con tutto il contenuto e il nome, e l'oggetto si consuma. Il meta della pila stessa sceglie la variante di blocco con lo stesso numero. Il blocco richiede `keepContents` (oppure `ender`, e allora anche l'oggetto richiede `ender`) e gli stessi `rows` e `columns`, altrimenti una riga di errore lo dice e l'oggetto non viene piazzato. Rompere quel blocco fa cadere di nuovo questo oggetto con il contenuto, al posto dell'oggetto del blocco. L'usura dell'oggetto (`uses`) resta nel blocco piazzato e torna con l'oggetto lasciato cadere: ogni apertura del blocco consuma un uso, nessuno in modalità creativa, e al limite vale `wornOut`, dove `break` rimuove il blocco senza lasciare alcun oggetto, solo il contenuto che custodiva. Senza accovacciarsi l'oggetto si apre come prima. Vuoto: l'oggetto non può essere piazzato |
| `rename`          | booleano         | `false`     | `true`: la schermata dell'oggetto ottiene un piccolo pulsante `Aa` nella barra del titolo. Apre una schermata di testo; Fine dà il nome all'oggetto (fino a 35 caratteri, come fa un'incudine) e riapre la schermata con il nuovo nome nel titolo, e un nome vuoto lo cancella. Funziona per un oggetto tenuto in mano, indossato in uno slot di Curios o `ender`. Serve questa mod sul client; un client senza non vede mai il pulsante. `false`: nessun pulsante                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `wornModel`       | booleano         | `false`     | `true`, con `curioSlot` impostato: mentre l'oggetto è indossato in uno slot di Curios viene disegnato sulla schiena di chi lo porta con il proprio modello di oggetto, per ogni giocatore, anche per te in terza persona. Viene disegnato solo il primo oggetto del genere indossato, e non si disegna nulla mentre chi lo porta è invisibile. Serve questa mod sul client; un client senza non vede nulla sulla schiena e il resto non cambia. `false`: non si disegna nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `curioSlot`       | testo            | vuoto       | Solo per un oggetto: lo slot Curios in cui può essere indossato, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` o qualsiasi slot aggiunto da un'altra mod. Uno zaino di solito prende `back`. Ignorato, con tutto il resto dell'oggetto che continua a funzionare, quando Curios non è installato. La chiave 1.12.2 `bauble` viene letta come questa e prende i nomi di Baubles: `amulet` diventa `necklace`, `ring` dà due slot per anelli, `belt`, `head`, `body` e `charm` mantengono i loro nomi, e `trinket` si adatta a ognuno di quegli slot. Qualsiasi altro nome lascia l'oggetto non indossato con una riga di errore                                                                                                                                                                                                                                                                                                                                        |

Un blocco contenitore piazzato può cambiare dimensione in base alla variante. Qui il blocco è 3 per 9, la variante `big` è 6 per 9 e la variante `wide` è 3 per 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Chiave    | Tipo | Predefinito       | Cosa fa                                                                                                                    |
| --------- | ---- | ----------------- | -------------------------------------------------------------------------------------------------------------------------- |
| `rows`    | int  | quello del blocco | Righe di questa variante una volta piazzata, da 1 a 9; gli altri valori vengono ridotti a questi con una riga di errore    |
| `columns` | int  | quello del blocco | Colonne di questa variante una volta piazzata, da 1 a 12; gli altri valori vengono ridotti a questi con una riga di errore |

In una variante di blocco può cambiare solo la dimensione; ogni altra chiave viene segnalata come sconosciuta. Una variante senza `container` mantiene la dimensione del blocco, e un blocco senza `container` la ignora con una riga di errore. La dimensione viene letta quando il contenitore è piazzato, aperto, potenziato o posato da un oggetto trasportato, quindi il `placesAs` di un contenitore trasportato richiede la stessa dimensione di almeno una variante del blocco, e una variante viene piazzata con quell'oggetto solo se la dimensione corrisponde. Un potenziamento verso una variante viene rifiutato se questa è più piccola del contenitore da potenziare.

**Nove file per dodici è il massimo**, il più che una schermata possa portare. Un pack che ne chiede di più viene limitato a questo con una riga di errore che lo dice. Un avvertimento sulla più alta: una schermata a nove file è alta 276 pixel, e un display 1080 con scala dell'interfaccia `auto` ne dà 270, quindi la parte superiore e inferiore vengono tagliate di tre pixel ciascuna; con scala 3 si vede intera.

**La schermata viene disegnata, non fornita.** Un contenitore di nove colonne o meno e sei file o meno usa la schermata del baule vanilla così com'è, quindi appare esattamente come un baule di quella dimensione. Qualsiasi cosa più grande viene assemblata dalla stessa immagine al momento del disegno: il bordo superiore, una fila di slot ripetuta quanto serve e la parte inferiore con l'inventario del giocatore, così un pack può chiedere dimensioni che nessuna schermata vanilla copre senza fornire un'immagine propria. `guiTexture` sostituisce tutto questo dove un pack vuole un aspetto proprio, e allora `guiWidth` e `guiHeight` devono dire quanto è grande, altrimenti viene usata quella disegnata e una riga di errore lo dice.

**Cosa fa il blocco.** Mantiene il proprio contenuto attraverso un salvataggio e un ricaricamento, lo lascia cadere quando viene rotto, risponde a un comparatore in base a quanto è pieno e mantiene le file e le colonne con cui è stato creato, quindi cambiarle più tardi nel pack lascia com'erano i contenitori già presenti in un mondo. Un oggetto contenitore o un blocco contenitore non può essere messo dentro un contenitore. `chestModel` gli dà anche il suono di apertura del baule e l'animazione del coperchio; lasciato disattivato, il blocco si disegna dalla propria texture come qualsiasi altro blocco, quindi una cassa, una botte o un armadietto funzionano tutti.

**Un contenitore dell'Ender ha un solo deposito per giocatore.** Impostare `ender` a `true` su un contenitore che contiene già oggetti lascia quegli oggetti dove sono: un oggetto li tiene fuori vista, e ricompaiono se `ender` è `false`, mentre un blocco li lascia cadere quando viene rotto. Nulla del deposito viaggia con l'oggetto, quindi uno zaino dell'Ender può essere lasciato cadere, perso o scambiato senza che il suo contenuto lo segua. Senza `enderAutomation`, una tramoggia può ancora prelevare ciò che il blocco conteneva prima che `ender` fosse impostato a `true`, e un comparatore legge quei residui, non il deposito. Con l'opzione, il blocco ricorda chi lo ha piazzato, e tutto ciò che una tramoggia o un tubo sposta entra o esce dal deposito di quel giocatore, lo stesso che aprono i suoi sacchetti e gli altri blocchi dell'Ender.

**Colorare un baule.** Il foglio del baule è una normale texture, quindi una mappa di pixel può ricolorare quello vanilla senza disegnare un pixel: `extends` di esso e dagli una `tint`, poi nomina quella mappa in `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Un oggetto contenitore è una sacca**, un oggetto di tipo `container` che porta lo stesso blocco `container` con `rows` e `columns`; si apre con un clic destro e mantiene il proprio contenuto quando passa di mano. Senza l'oggetto `container` contiene una sola fila di nove. Dagli `curioSlot` e, dove Curios è installato, va in quello slot e un tasto lo apre senza toglierlo, `V` per impostazione predefinita, riassegnabile sotto Resource Data Pack Loader nei controlli. Premerlo di nuovo, con un contenitore indossato già aperto, passa al successivo che stai indossando e ricomincia da capo, così quelli indossati insieme sono tutti raggiungibili. Il tasto compare solo quando Curios c'è, e tutto il resto dell'oggetto, il clic destro e il suo inventario, funziona che ci sia o no. L'indossabilità della sacca viene scritta per te nel tag Curios di quello slot.

**La loot table si riempie al primo uso**, non quando il blocco viene piazzato, ed è ciò che lo rende utile in una struttura: chi lo apre per primo ottiene il tiro, e una tramoggia o un comparatore che lo raggiunge per primo lo tira allo stesso modo. La stessa tabella può essere usata da `lootTable` in una forma imprint o in un lotto di villaggio, quindi un pack può piazzare questi contenitori tramite worldgen e rifornirli allo stesso modo.

**Qualsiasi oggetto può essere indossato.** `curioSlot` è anche una chiave dell'oggetto, non solo del contenitore, quindi un anello, una collana o un talismano non ha bisogno di un contenitore. L'oggetto va in quello slot Curios e, finché è lì, `wornEffects` e `wornAttributes` si applicano a chi lo indossa. La chiave `bauble` di 1.12.2 viene letta come `curioSlot`.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

Una voce di `wornEffects` accetta `potion`, `amplifier`, `ambient` e `showParticles`, che qui è `false`. Non ha `duration`: l'effetto viene mantenuto finché l'oggetto è indossato e svanisce da uno a due secondi dopo che lo si toglie. Una voce di `wornAttributes` accetta `attribute`, `amount` e `operation`, dove `0` somma, `1` moltiplica la base e `2` moltiplica il totale, e la modifica viene rimossa insieme all'oggetto. Non c'è `uuid`: la modifica prende il nome dell'oggetto, quindi due oggetti uguali indossati insieme condividono una sola modifica e non si sommano. Entrambi vengono letti una volta al secondo e non vengono mai salvati con il giocatore.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Impostazione   | Tipo              | Predefinito | Cosa fa                                                                                                                                                                                                                                 |
| -------------- | ----------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | elenco di oggetti | nessuno     | Le modifiche che questo oggetto può fare, ciascuna con un `fromBlock` e un `toBlock`. Si usa la prima voce il cui `fromBlock` corrisponde                                                                                               |
| `fromBlock`    | testo             | nessuno     | Il blocco contenitore su cui agisce l'oggetto                                                                                                                                                                                           |
| `fromItem`     | testo             | nessuno     | L'oggetto contenitore portato su cui agisce il percorso, come id di oggetto, ad esempio `mypack:backpack`. Si usa con `toItem`, al posto di `fromBlock` e `toBlock`                                                                     |
| `toItem`       | testo             | nessuno     | L'oggetto contenitore in cui si trasforma, scritto allo stesso modo. Deve avere almeno altrettanti slot                                                                                                                                 |
| `toBlock`      | testo             | nessuno     | Il blocco contenitore in cui si trasforma. Deve avere almeno altrettanti slot                                                                                                                                                           |
| `consume`      | booleano          | `true`      | `true`: consuma un oggetto per ogni potenziamento. Un giocatore in modalità creativa non ne consuma mai. `false`: non viene consumato alcun oggetto                                                                                     |
| `unopenedLoot` | testo             | `refuse`    | Cosa fare con un contenitore la cui loot table non è ancora stata assegnata. `refuse` chiede al giocatore di aprirlo prima; `carry` sposta la loot table in attesa, così viene assegnata alla prima apertura del contenitore più grande |

Ogni voce di `paths` può impostare anche questi valori, che decidono come si sposta il contenuto.

| Impostazione del percorso | Tipo         | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------- | ------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`                | testo        | `container` | Cosa sposta il percorso. `container` è il passaggio tra due contenitori di questo loader; `slots` sposta gli oggetti attraverso l'inventario, quindi funziona con qualsiasi blocco di stoccaggio di qualsiasi mod; `nbt` mantiene intatti i dati salvati dell'entità del blocco, per due blocchi che salvano allo stesso modo. La regola sugli slot di `toBlock` vale per `container` e per `slots`, a meno che `fewerSlots` sia `fit` |
| `linked`                  | testo        | `refuse`    | Su un percorso `slots`, cosa fare con una cassa doppia o con qualsiasi blocco che condivide il proprio spazio con un altro. `refuse` lo rifiuta; `half` potenzia solo il blocco cliccato. Un percorso `nbt` lo rifiuta sempre                                                                                                                                                                                                          |
| `fewerSlots`              | testo        | `refuse`    | Su un percorso `slots`, se è ammessa una destinazione con meno slot di quelli mostrati dal vecchio blocco. `refuse` la rifiuta; `fit` sistema gli oggetti negli slot disponibili e rifiuta comunque se non entrano tutti                                                                                                                                                                                                               |
| `strict`                  | booleano     | `true`      | `true`: su un percorso `slots`, rifiuta ciò che non può spostare con esattezza: un fluido, compreso il combustibile che un blocco tiene solo nei dati salvati, e un blocco i cui slot mostrano oggetti diversi da quelli che salva. `false`: sposta ciò che mostrano gli slot                                                                                                                                                          |
| `state`                   | testo        | `carry`     | Su un percorso `slots` o `nbt`, lo stato del nuovo blocco. `carry` mantiene orientamento, asse, rotazione e allagamento del vecchio dove il nuovo li ha; `named` gli dà lo stato scritto in `toBlock`, dove le parentesi quadre dopo il nome contengono le sue proprietà, come in `mypack:iron_chest[facing=north]`. Un `toBlock` con parentesi quadre è sempre preso come scritto                                                     |
| `advancement`             | testo        | vuoto       | Un progresso che il giocatore deve aver ottenuto per usare questo percorso. Senza di esso la barra delle azioni lo dice e l'oggetto viene trattenuto                                                                                                                                                                                                                                                                                   |
| `gate`                    | nome di gate | vuoto       | Un [varco](06-the-world-1.md#varchi) che deve essere aperto perché il giocatore possa usare questo percorso. Un varco chiuso lo respinge e trattiene l'oggetto                                                                                                                                                                                                                                                                         |

**Cosa si sposta.** Ogni oggetto resta nel proprio numero di slot, insieme a orientamento, nome personalizzato e serratura. Una destinazione con più colonne mostra gli stessi oggetti in una disposizione diversa, perché gli slot si contano da sinistra a destra e dall'alto in basso. Una loot table impostata sulla destinazione viene ignorata per un contenitore che ha già un contenuto. Un percorso corrisponde solo all'ID del blocco, senza metadati. La destinazione assume il suo stato predefinito, con l'orientamento copiato.

**Come tenerlo.** Tieni l'oggetto nella mano principale e fai clic destro sul contenitore. Un oggetto nella mano secondaria funziona solo restando accovacciati con la mano principale vuota. In modalità avventura si apre la schermata del contenitore, il kit viene conservato e non avviene alcuno scambio.

**Quando rifiuta.** L'oggetto viene conservato e la barra delle azioni ne dice il motivo: il contenitore sbagliato, una destinazione più piccola, qualcun altro lo ha aperto, la loot table non è ancora stata assegnata, oppure un terreno che il giocatore non può modificare. I bauli vanilla e i depositi di altre mod si aprono come al solito.

**Altri contenitori.** Un percorso `slots` estrae gli oggetti attraverso l'inventario e li mette nel nuovo blocco, quindi il vecchio blocco può essere una cassa vanilla, un barile o lo stoccaggio di un'altra mod, e lo stesso vale per il nuovo. Un percorso `nbt` copia i dati salvati così come sono. È sicuro solo tra due blocchi che salvano allo stesso modo, perciò il potenziamento prova prima il nuovo blocco e rifiuta se non conserverebbe ciò che gli viene dato. Le chiavi che su un percorso non hanno effetto vengono nominate nel log: `linked`, `fewerSlots`, `strict` e `state` su un percorso `container`, `linked` e `fewerSlots` su un percorso `nbt`.

**Cosa vede il giocatore.** Un rifiuto compare nella barra delle azioni e l'oggetto viene conservato: «Qualcuno ha aperto quel contenitore», «Due blocchi condividono questo contenitore» per una cassa doppia senza `linked: half`, e «Qualcosa all'interno non può essere spostato». L'ultimo vale per un percorso rigoroso che incontra un fluido, per un blocco il cui contenuto non può essere tolto o rimesso per intero e per una destinazione che non può tenere ciò che c'era dentro. Un contenitore la cui loot table non è ancora stata assegnata viene rifiutato su ogni percorso, a meno che `unopenedLoot` sia `carry`. Portare con sé una tabella in attesa richiede una destinazione che conservi anch'essa una loot table e, su un percorso `slots`, un blocco che non contenga ancora oggetti.

**Cosa dice il log.** Al caricamento degli oggetti il log nomina un percorso che non può mai funzionare: un `fromBlock` o un `toBlock` che non è un contenitore (su un percorso `container`), un blocco che si trasforma in se stesso, un `toBlock` con meno slot (tra i contenitori di questo loader), un blocco che non contiene nulla, un blocco fatto di due blocchi che quindi non funziona mai, e un blocco sconosciuto, che fa saltare la voce. Un percorso senza `fromBlock` o senza `toBlock` viene saltato.

## Tipi di slot Curios

*oggetti*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

Un file qui aggiunge un tipo di slot Curios, o rimodella uno che Curios ha già, e un oggetto lo nomina in `curioSlot`. Il nome del file è l'id dello slot, quindi `gem.json` è lo slot `gem`. I giocatori vedono il suo nome dalla chiave lang `curios.identifier.gem`, e l'icona della casella vuota è la texture in `assets/<namespace>/textures/slot/<name>.png`. La versione per 1.12.2 non ha questa cartella, perché gli slot di Baubles sono fissi.

| Chiave         | Obbligatorio | Valore                                             | Predefinito        | Cosa fa                                                                                           |
| -------------- | ------------ | -------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------- |
| `size`         | no           | intero                                             | `1`                | Quante caselle ha lo slot                                                                         |
| `order`        | no           | intero                                             | quello di Curios   | Dove si trova lo slot nella schermata di Curios, il più basso per primo                           |
| `icon`         | no           | `namespace:name`                                   | nessuno            | L'icona della casella vuota, da `textures/slot/<name>.png` in quel namespace                      |
| `cosmetic`     | no           | booleano                                           | `false`            | `true`: aggiunge una casella estetica per ogni casella dello slot. `false`: non ne aggiunge       |
| `dropRule`     | no           | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | quello di Curios   | Cosa succede agli oggetti al suo interno quando chi li indossa muore                              |
| `renderToggle` | no           | booleano                                           | quello di Curios   | `true`: lo slot ha il pulsante che nasconde ciò che vi è indossato. `false`: non ha tale pulsante |
| `entities`     | no           | elenco di id di entità                             | `minecraft:player` | Quali entità ricevono lo slot                                                                     |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

E il suo blockstate, `assets/mypack/blockstates/village_bell.json`, con chiave `attachment` e `facing`:

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Impostazione    | Tipo          | Predefinito                        | Cosa fa                                                                                                                                                                                        |
| --------------- | ------------- | ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano      | `true`                             | `true`: disegna la parte oscillante da un file modello proprio e la fa oscillare quando la campana suona. `false`: disegna l'intera campana dai modelli del blockstate, senza nulla di animato |
| `sound`         | nome di suono | `minecraft:block.note_block.bell`  | Riprodotto quando la campana suona. Vuoto suona in silenzio                                                                                                                                    |
| `resonateSound` | nome di suono | `minecraft:block.note_block.chime` | Riprodotto quando la campana risuona perché dei predoni sono vicini. Vuoto risuona in silenzio                                                                                                 |

**Pende come la campana del gioco.** Piazzata sopra un blocco sta sul pavimento, rivolta come guardi; sotto un blocco pende dal soffitto; contro un muro pende da quel muro, e tra due muri quando anche il lato opposto è pieno. Cade quando ciò che la sostiene sparisce, e una campana tra due muri diventa una campana a muro singolo quando uno dei due sparisce. La sua hit box segue quella di vanilla per ciascuna delle quattro, quindi `bounds` non viene letto.

**Cosa la fa suonare.** Usare il lato del corpo, sotto la trave: una campana a pavimento sulle due facce attraversate dalla trave, una campana a muro sulle due facce accanto al muro, una campana a soffitto su qualsiasi lato. Il lato superiore, quello inferiore e tutto ciò che sta sopra il corpo non fanno nulla. Un segnale di redstone la fa suonare una volta quando si attiva, e una freccia, una palla di neve o qualsiasi altro proiettile la fa suonare quando colpisce un lato che una mano potrebbe raggiungere. Il corpo oscilla in direzione opposta al lato colpito per due secondi e mezzo; la redstone lo fa oscillare lungo la direzione verso cui è rivolta la campana.

**Cosa fa un rintocco.** I villici entro 32 blocchi lo sentono e corrono a casa a nascondersi per quindici secondi, come fa la campana del gioco. Quando un predone è entro 32 blocchi, la campana risuona un quarto di secondo dopo il rintocco, e due secondi dopo ogni predone entro 48 blocchi brilla per tre secondi, con particelle colorate accanto alla campana dal lato in cui ciascuno si trova. Un predone è tutto ciò che una [incursione](08-game-modes.md#incursioni) ha mandato, più gli illager e le streghe del gioco. Una campana di questo tipo è una campana di villaggio per ogni incursione: suona all'arrivo di ogni ondata senza essere nominata nel `bell` dell'incursione.

**I modelli.** Una campana ha come chiave `attachment` e `facing`, sedici stati in tutto, e `powered` è lasciato fuori dalle chiavi. Con `swing` impostato a `true` quei modelli disegnano solo il telaio, e la parte oscillante è un file modello a sé, `<namespace>:block/<name>_body`: la mod lo carica da quel percorso e il renderer lo disegna, quindi il nome non lo scegli tu e non compare mai nel blockstate. È modellato nello spazio del blocco dove il corpo riposa, e si inclina attorno al punto a mezzo blocco dentro e tre quarti di blocco in alto, come quello di vanilla. Con `swing` impostato a `false` non c'è alcun modello del corpo, e i sedici modelli del telaio disegnano la campana intera. Il modello dell'oggetto scritto per la mano disegna insieme il telaio e il corpo, così la campana si vede intera in mano; includi `models/item/<name>.json` per disegnarla in qualsiasi altro modo.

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Impostazione       | Tipo                       | Predefinito                       | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------ | -------------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | nome di suono              | `minecraft:block.beacon.activate` | Riprodotto presso il passaggio quando un giocatore lo aggiunge al suo elenco. Vuoto non riproduce nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `travelSound`      | nome di suono              | `minecraft:block.portal.travel`   | Riprodotto a entrambe le estremità quando un giocatore viaggia. Vuoto non riproduce nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `names`            | elenco di testi            | vuoto                             | Nomi per i passaggi piazzati. Ognuno prende un nome dall'elenco in base alla sua posizione, sempre lo stesso, a meno che non sia stato nominato in altro modo. Con un solo nome, tutti lo hanno                                                                                                                                                                                                                                                                                                                                                                                                   |
| `allow`            | elenco di id di dimensione | vuoto                             | Le sole dimensioni in cui questo passaggio funziona e di cui elenca i passaggi. Vuoto consente ogni dimensione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `deny`             | elenco di id di dimensione | vuoto                             | Dimensioni in cui questo passaggio non funziona e di cui non elenca i passaggi. Ha la precedenza su `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `crossDimension`   | vero o falso               | `true`                            | `true`: il menu elenca i passaggi di ogni dimensione. `false`: il menu elenca solo i passaggi della stessa dimensione                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `gate`             | nome di varco              | vuoto                             | Un [varco](06-the-world-1.md#varchi) che il giocatore deve aver aperto per attivare questo passaggio, aprirne il menu e raggiungerlo. Senza, la tappa appare bloccata. Indica lo stesso varco su tutti i passaggi di una rete per bloccare l'intera rete. Vuoto non ne richiede nessuno                                                                                                                                                                                                                                                                                                           |
| `network`          | testo                      | vuoto                             | Il gruppo a cui appartiene questo passaggio. Un passaggio elenca e raggiunge solo i passaggi della propria rete, e il menu omette gli altri. Vuoto è la rete predefinita condivisa                                                                                                                                                                                                                                                                                                                                                                                                                |
| `global`           | vero, falso o testo        | `false`                           | Con `true` ogni giocatore vede questo passaggio nel menu senza averlo attivato. Con `"toggle"` mantiene il proprio `scope`, e chi l'ha piazzato o un operatore può portarlo a globale e di nuovo indietro dal menu, vedi Cambiare l'ambito. Altrimenti un giocatore vede solo quelli che ha attivato                                                                                                                                                                                                                                                                                              |
| `scope`            | testo                      | `player`                          | Chi condivide le tappe: `player` tiene un elenco per giocatore, `team` condivide ciò che attiva un membro con tutta la squadra (una squadra è uno schieramento della cartella `<namespace>/teams` del pacchetto; i giocatori vi entrano se sono elencati nei suoi `players`, con `/rdplserver team join <nome>` a meno che lo schieramento imposti `joinable` su false, con `/rdplserver team join` da solo nello schieramento più piccolo con `balance`, o con l'estrazione di `picks`, vedi [Squadre](08-game-modes.md#chi-entra)), `global` come sopra. Senza squadra vale un elenco personale |
| `tall`             | vero o falso               | `false`                           | `true`: alto due blocchi, come una porta. `false`: alto un blocco. Vedi [Alto e orientato](#alto-e-orientato)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `facing`           | vero o falso               | `false`                           | `true`: si volta verso il giocatore che lo piazza, e i viaggiatori arrivano da quel lato. `false`: non si volta verso chi lo piazza, e i viaggiatori non arrivano da un lato verso cui è rivolto. Vedi [Alto e orientato](#alto-e-orientato)                                                                                                                                                                                                                                                                                                                                                      |
| `activateParticle` | nome di particella         | vuoto                             | Particelle mostrate al passaggio quando un giocatore lo aggiunge al proprio elenco, come `minecraft:portal`. Vuoto non ne mostra                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `travelParticle`   | nome di particella         | vuoto                             | Particelle mostrate dove il giocatore parte e dove arriva. Vuoto non ne mostra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `carry`            | oggetto                    | nessuno                           | Ciò che accompagna il giocatore. Vedi [Portare con sé](#portare-con-sé)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `cost`             | oggetto                    | gratis                            | Quanto costa un viaggio, vedi le tabelle sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `menu`             | oggetto                    | vedi [Menu](#menu)                | L'ordine iniziale del menu di viaggio e le icone dei suoi pulsanti, vedi la tabella del menu più sotto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Costi

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| Chiave      | Tipo            | Predefinito | Cosa fa                                                                                                                                         |
| ----------- | --------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | numero intero   | `0`         | Prezzo fisso di ogni viaggio                                                                                                                    |
| `perBlocks` | numero intero   | `0`         | Aggiunge uno per ogni `perBlocks` blocchi di distanza iniziati. `0` non aggiunge nulla. In un viaggio tra dimensioni la distanza conta come `0` |
| `dimension` | numero intero   | `0`         | Aggiunto quando il viaggio attraversa le dimensioni                                                                                             |
| `max`       | numero intero   | `0`         | Prezzo massimo di questa parte. `0` significa nessun limite                                                                                     |
| `points`    | vero o falso    | `false`     | Solo per `xp`. `true`: il prezzo è in punti esperienza. `false`: il prezzo è in livelli                                                         |
| `id`        | nome di oggetto | vuoto       | Solo per `item`. Nome di registro dell'oggetto con cui si paga                                                                                  |

**Attesa.** L'attesa comincia quando il giocatore arriva. Viene salvata sul giocatore come il momento di gioco in cui il viaggio successivo è consentito, quindi sopravvive a un riavvio, e la descrizione comando di ogni tappa mostra i secondi rimasti. `/rdplserver portway cooldown` la imposta o la cancella.

### Usare un passaggio

**Uso.** Cliccando con il tasto destro su un passaggio, la tappa (dimensione e posizione) viene aggiunta all'elenco personale di quel giocatore, salvato sul giocatore. Una tappa già nota lo segnala. Poi si apre il menu di viaggio. Un giocatore che non ha aperto il `gate` del passaggio, o che si trova in una dimensione esclusa dal passaggio, viene avvisato e il menu resta chiuso.

**Cambiare l'ambito.** Su un passaggio con `"global": "toggle"` il pulsante di ambito in fondo al menu cambia quel solo passaggio tra il proprio `scope` (`player` o `team`) e globale. Vedono il pulsante solo il giocatore che ha piazzato il passaggio e gli operatori; un passaggio che nessun giocatore ha piazzato, come uno della generazione del mondo, un template di struttura o `/setblock`, risponde solo agli operatori. Il server controlla ogni clic. Il cambio è gratuito e non ha tempi di attesa. Gli elenchi conservano ciò che hanno appreso, non vengono copiati né svuotati, e tornare indietro toglie il passaggio dall'elenco globale. I limiti `allow`, `deny` e `crossDimension`, la `network`, il varco e il costo valgono per la tappa come prima. La scelta viene salvata con l'entità blocco del passaggio e non viene portata dall'oggetto quando cade. `"toggle"` viene ignorato con un avviso su un oggetto passaggio e su un passaggio il cui `scope` è già `global`.

### Nomi delle tappe

**Nomi.** Un passaggio mostra il primo di questi che possiede: un nome proprio, un nome da `names`, oppure la sua dimensione e posizione. Ha un nome proprio quando l'oggetto è stato rinominato su un'incudine prima di essere piazzato, oppure quando un template di struttura o `/setblock` assegna alla sua entità blocco la stringa `Name`. Un nome preso da `names` non viene mai salvato, quindi modificare l'elenco rinomina i passaggi già piazzati. Non esiste una schermata per rinominare.

**Segnaposto e gemelle.** Un nome da `names` può contenere `{biome}`, che diventa il nome del bioma in cui si trova il passaggio, come `Dark Forest`. Quando due tappe nel menu di un giocatore hanno lo stesso nome, ognuna mostra dopo di esso la propria posizione, come in `Porta Nord (12, 64, -30)`, e anche la dimensione se sono in dimensioni diverse.

### Menu

**Il menu.** Elenca le tappe del giocatore, le sue, quelle globali e quelle di squadra come un'unica lista, nell'ordine scelto dal giocatore con il pulsante di ordinamento: per vicinanza (prima quelle della dimensione attuale, dalla più vicina, poi le altre dimensioni per id), per nome dalla A alla Z (tappe senza nome in fondo, per posizione) o per le più recenti trovate (tappe trovate prima di questa versione in fondo). Le tappe escluse da `allow`, `deny` o `crossDimension` non compaiono, e nemmeno quelle di un'altra `network`. Una tappa il cui `gate`, o la cui dimensione, è chiuso da un [varco](06-the-world-1.md#varchi) che il giocatore non ha aperto, appare come una barriera contrassegnata come bloccata, e sceglierla mostra il rifiuto. La descrizione comando di ogni tappa indica quanto costerebbe il viaggio a quel giocatore e i secondi di attesa rimasti.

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
| `crossDimension` | vero o falso | `true`      | `true`: le cose portate seguono il giocatore in un'altra dimensione. `false`: non si porta nulla da una dimensione all'altra                 |

Ogni viaggio fa scendere il giocatore dalla cavalcatura, e tutto ciò che altro lo cavalca resta indietro.

### Alto e orientato

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` rende il passaggio alto due blocchi, come una porta. Per piazzarlo serve spazio sopra, vengono piazzate entrambe le metà, e rompere una delle due le toglie entrambe e fa cadere un solo passaggio. La tappa è la metà inferiore, e usare quella superiore equivale a usare quella inferiore. `facing` lo volta verso il giocatore che lo piazza, lo ruota e lo specchia con un template di struttura, e fa arrivare i viaggiatori dal lato verso cui guarda, con lo sguardo in quella direzione.

Il blockstate è indicizzato da `facing` (`north`, `east`, `south`, `west`) dove è orientato e da `half` (`lower`, `upper`) dove è alto, uniti in quest'ordine, come in `facing=north,half=lower`. RDPL scrive questo blockstate per te quando il pack non ne ha uno. Un template di struttura contiene entrambe le metà di un passaggio alto, proprio come per una porta. Un pack che include un proprio blockstate per un passaggio alto deve includere anche `models/item/<name>.json` per l'oggetto, perché RDPL non ricava alcun modello oggetto dal blockstate di un pack.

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

Definire un blocco o un oggetto lo registra. Il suo *aspetto* è un insieme di file di asset nelle stesse cartelle e nello stesso formato che usa il gioco, sotto il tuo namespace, e in questa versione la maggior parte vengono scritti per te.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Includi una texture e il resto viene generato.** Per ogni blocco il cui blockstate il pack non include, la mod scrive il blockstate e i modelli di cui il tipo ha bisogno, puntando a `textures/block/<name>.png` dove `<name>` è la chiave della variante, e per ogni oggetto che non ha `models/item/<name>.json`, un modello di oggetto che punta a `textures/item/<name>.png`. Un blocco senza né texture né modello propri prende in prestito l'aspetto di `modelBlock`, la pietra per impostazione predefinita, così nulla viene mai disegnato come il quadrato viola e nero. Includi un tuo `blockstates/<name>.json` e la mod non genera nulla per quel blocco e usa il tuo; lo stesso vale per `models/item/<name>.json`.

| Tipo                                                           | File di texture che cerca                                                                                | Generato da                                                                                                                                                                                                                      |
| -------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                           | `<name>`, con `<name>_top` e `<name>_bottom` per le facce superiore e inferiore dove il pack li fornisce | `cube_all`, oppure `cube_bottom_top` quando c'è una texture superiore o inferiore                                                                                                                                                |
| `flower`, `sapling`, `cane`, `leaves`, `container` senza baule | `<name>`                                                                                                 | `cube_all`, `cross` o `leaves`                                                                                                                                                                                                   |
| `log`, `pillar`                                                | `<name>` per il lato, `<name>_top` per le estremità                                                      | `cube_column`                                                                                                                                                                                                                    |
| `carpet`                                                       | `<name>`                                                                                                 | il `carpet` del gioco, con la texture come `wool`, mai un cubo pieno                                                                                                                                                             |
| `slab`                                                         | `<name>`                                                                                                 | `slab`, `slab_top` e un doppio `cube_all`                                                                                                                                                                                        |
| `stairs`                                                       | `<name>`                                                                                                 | `stairs`, `inner_stairs`, `outer_stairs`, tutti i quaranta stati scritti per intero                                                                                                                                              |
| `fence`                                                        | `<name>`                                                                                                 | `fence_post` e `fence_side` come multipart, e `fence_inventory` per la mano                                                                                                                                                      |
| `wall`                                                         | `<name>`                                                                                                 | i modelli del pilastro e del lato del muretto come multipart, e `wall_inventory` per la mano                                                                                                                                     |
| `pane`                                                         | `<name>` per il pannello, `<name>_top` per il bordo                                                      | i cinque modelli dei pannelli di vetro come multipart                                                                                                                                                                            |
| `door`                                                         | `<name>_top` e `<name>_bottom`, oppure `<name>` per entrambi                                             | gli otto modelli della porta e i suoi trentadue stati                                                                                                                                                                            |
| `trapdoor`                                                     | `<name>`                                                                                                 | i tre modelli orientabili della botola                                                                                                                                                                                           |
| `fence_gate`                                                   | `<name>`                                                                                                 | i quattro modelli del cancello, chiuso e aperto, in un muro e fuori                                                                                                                                                              |
| `ladder`, `vine`, `torch`                                      | `<name>`                                                                                                 | il modello del gioco per ciascuno                                                                                                                                                                                                |
| `bell`                                                         | `<name>`                                                                                                 | i telai di campana del gioco come `<name>_floor`, `<name>_ceiling`, `<name>_wall` e `<name>_between_walls`, il `pack_bell_body` della mod come `<name>_body`, e un blockstate di sedici stati `attachment` e `facing` su di essi |
| `crop`                                                         | `<name>_stage0` fino a `<name>_stage<maxAge>`, oppure `<name>` per tutti                                 | un modello `crop` per fase, con `age=0` fino a `7` mappati su di essi                                                                                                                                                            |
| `crop` con `tall`                                              | per ogni parte `<name>_part<n>_stage0` fino a `<name>_part<n>_stage7`, oppure le texture della base      | un modello `crop` per età su ogni blocco di parte, con `age=0` fino a `7` mappati su di essi                                                                                                                                     |
| `flower` con `tall`                                            | `<name>_part<n>`, oppure la texture della base                                                           | un modello `cross` su ogni blocco di parte                                                                                                                                                                                       |
| `portal`                                                       | `<name>`, oppure quella del portale del Nether                                                           | `cube_all` per un blocco `fullCube`, come è un blocco portale in 1.12.2; tre lastre di portale, una per asse, per uno che non lo è, come il portale a telaio di una dimensione                                                   |
| `banner`                                                       | il suo foglio proprio, vedi [Stendardi](#stendardi)                                                      | il modello di stendardo del gioco                                                                                                                                                                                                |
| `container` con `chestModel`                                   | il foglio del baule indicato in `chestModel`                                                             | il modello `pack_chest` della mod                                                                                                                                                                                                |

Ogni texture viene cercata sotto `textures/block/`, e il nome è la chiave della variante, quindi un blocco registrato come `ruby_ore` vuole `textures/block/ruby_ore.png` e non serve scrivere altro. Un blocco il cui oggetto è disegnato piatto, una porta, una scala a pioli, una torcia, un arboscello, un fiore, una canna, una vite o un pannello, prende `textures/item/<name>.png` per la mano quando esiste e la sua texture del blocco quando non esiste.

**Gli oggetti** prendono `textures/item/<name>.png` e un modello `item/generated` generato, o `item/handheld` per uno strumento. Includi `models/item/<name>.json` per disegnarlo in qualsiasi altro modo.

**I fluidi** non hanno bisogno di alcun modello; ne viene generato uno dalle texture `still` e `flow`.

**Un blocco con più varianti sono più blocchi.** Ogni chiave sotto `variants` viene registrata per conto proprio, quindi ognuna ha il proprio blockstate, i propri modelli e le proprie texture, con il nome preso dalla chiave. Non esiste un blockstate condiviso con una proprietà `blocks`, e nulla in un blockstate deve dire di quale variante si tratti: `blockstates/ruby_ore.json` è quello del minerale di rubino, e `blockstates/deep_ruby_ore.json` quello del minerale profondo.

### Scrivere i propri

*modelli, blockstate e texture*

Tutto ciò che viene generato può essere sostituito. Un blockstate incluso dal pack viene usato com'è, nel formato del gioco: i `variants` vanilla con chiave le proprietà del blocco, oppure `multipart`. Le proprietà sono quelle del gioco per ciascun tipo: `axis` su un tronco, `type` su una lastra, `facing`, `half` e `shape` sulle scale, `facing`, `half`, `hinge` e `open` su una porta, `facing`, `half` e `open` su una botola, `facing`, `in_wall` e `open` su un cancello, `age` su una coltura e una canna, `stage` su un arboscello, `north`, `east`, `south`, `west` su una recinzione o un pannello con `up` aggiunto su un muretto e una vite, `rotation` su uno stendardo in piedi e `facing` su uno a muro, `axis` su un portale, `facing` su un portway che imposta `facing`, e `half` su uno che imposta `tall`, `attachment` e `facing` su una campana con `powered` lasciato fuori dalle chiavi. Un blocco `basic`, `ore`, `falling`, `leaves`, `flower` o `container`, o un portway che non imposta nessuno dei due, ha un solo stato, con chiave `""`.

Punta i modelli ai genitori che accettano texture, non a quelli vanilla finiti: `cube_all` prende un `all`; `cube_column` un `end` e un `side`; `cross` un `cross`; i genitori delle scale `bottom`, `top` e `side`; `fence_post` e `fence_side` una `texture`; `template_wall_post` e `template_wall_side` un `wall`; i modelli dei pannelli di vetro un `pane` e un `edge`; i genitori della porta un `top` e un `bottom`; `template_orientable_trapdoor_*` e `template_fence_gate*` una `texture`; `template_torch` un `torch`; `crop` un `crop`; `vine` e `ladder` il proprio nome. Un modello che nomina un modello vanilla finito come `oak_door_bottom_left` eredita con sé le texture vanilla, qualunque cosa dica il blockstate.

### Stendardi

*modelli, blockstate e texture*

Uno stendardo è l'unico tipo in cui la forma del blocco e la forma del modello si separano, quindi vale la pena descriverlo per intero.

**Registra due blocchi.** Una definizione ti dà lo stendardo in piedi con il tuo nome e un secondo blocco chiamato `<name>_wall` per quello appeso. Entrambi richiedono un blockstate; solo quello in piedi riceve un oggetto, e quell'oggetto decide quale dei due piazza: in piedi quando clicchi la parte superiore di un blocco e a muro quando ne clicchi un lato. Non piazzi mai direttamente il blocco a muro e non ha bisogno di un oggetto proprio.

**Quello in piedi gira in sedicesimi.** La sua proprietà è `rotation`, da `0` a `15`, perché uno stendardo gira in sedicesimi e non in quarti. La `y` di un blockstate accetta solo 0, 90, 180 e 270, quindi ogni rotazione punta a un piccolo modello proprio che prende il tuo modello di stendardo come genitore e lo ruota con una `transform`:

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

…e così via fino a `15`, ognuno `-22.5` gradi più in là. Il segno corrisponde agli stendardi del gioco, che girano di meno la rotazione. Costruisci il modello rivolto a sud, dato che è lì che finisce rivolto uno stendardo piazzato da un giocatore che guarda a sud. Il blocco a muro è un normale blockstate con le solite quattro voci `facing` a 0, 90, 180 e 270, dato che non ha nulla di frazionario. Il blockstate Forge di un pack 1.12.2 viene trasformato esattamente in questo quando il pack viene convertito.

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

**Senza un blockstate viene disegnato da un foglio.** Uno stendardo il cui pack non include alcun blockstate ne riceve uno generato, e il renderer degli stendardi del gioco lo disegna nella forma dello stendardo vanilla dal foglio in `textures/entity/banner/<name>.png`, organizzato come quello dello stendardo vanilla. È un'aggiunta di questa versione; il blocco in piedi e quello a muro la decidono ciascuno con il proprio blockstate.

**Non ha colori né motivi.** Uno stendardo di pack non porta un elenco di strati come gli stendardi vanilla. Il disegno è la texture, allo stesso modo in cui l'aspetto di una porta è la sua texture, e una definizione è uno stendardo. Tingerlo e impilarvi motivi non è qualcosa a cui un pack possa arrivare.

**Prende il `material` che gli dai.** Uno stendardo di pietra si estrae con un piccone come la pietra che dice di essere.

### Texture scritte come mappe di pixel

*modelli, blockstate e texture*

Una texture può essere un file JSON invece di un PNG. Mettila dove sarebbe andato il PNG con `.json` in fondo all'intero nome, così `textures/block/panel.png.json` risponde a ogni richiesta di `textures/block/panel.png`. Nient'altro cambia: i modelli puntano a `mypack:block/panel` come sempre, e l'atlante, le mipmap e un `.mcmeta` di animazione funzionano tutti, perché ciò che il gioco riceve è ancora un PNG. Il pack di esempio non include nemmeno un PNG; ogni texture al suo interno è una mappa. Gli strati compressi sono mappe di pixel che RDPL costruisce in memoria dalla texture di base, e un PNG nel pacchetto al percorso di texture dello strato sostituisce quello generato.

```json
{
  "extends": "mypack:textures/block/panel_template",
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

**Non c'è nessun nome da dichiarare.** Il percorso del file è il suo nome, esattamente come quello di un PNG, quindi una mappa in `assets/mypack/textures/block/panel.png.json` è `mypack:block/panel` in un modello e una mappa in `assets/mypack/textures/item/gem.png.json` è `mypack:item/gem` in un modello di oggetto. Nulla punta a una mappa di pixel in modo speciale; un blocco o un oggetto nomina la sua texture come ha sempre fatto e non scopre mai quale delle due ha ricevuto. Ciò significa anche che le cartelle dei blocchi e degli oggetti restano separate, come per i PNG: `textures/block/gem.png.json` e `textures/item/gem.png.json` sono due texture diverse e vengono messe in cache come due file diversi.

**Qualsiasi dimensione tu voglia**, fino a 4096 per lato, e i due lati non devono coincidere. `16x16` è una normale faccia di blocco, `16x32` è il tipo di striscia alta che serve a metà porta o a un'animazione. La dimensione viene verificata, non indovinata: indica una riga per ogni riga di pixel e un carattere per ogni pixel in orizzontale, altrimenti la mappa viene rifiutata e il log indica la riga e cosa ha trovato. Un carattere senza colore nella palette resta trasparente, quindi `.` o uno spazio è un buco.

**I modelli sono lo scopo di tutto questo.** `extends` indica un'altra mappa di pixel, come `namespace:path` o un percorso semplice nello stesso pack, e il file che la estende eredita `size`, `rows` e `palette`. Tutto ciò che indica da sé ha la precedenza, e non deve indicare tutto, quindi un'intera variante può ridursi a una manciata di colori:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Questa è una seconda texture completa: la stessa forma in purpur, e se la forma viene mai ridisegnata nel modello ogni variante la segue. Una variante può invece dare le proprie `rows` e mantenere la palette del modello, che è il caso opposto: gli stessi colori con un disegno diverso. L'ereditarietà arriva fino a otto livelli, un ciclo viene individuato e segnalato, e una mappa che indica un modello che nessuno fornisce viene segnalata invece di essere disegnata vuota.

**Quale tra due texture sia il modello** si decide in base a quale contiene più distinzioni, non a quale è stata disegnata per prima. Una variante dà un solo colore a ogni carattere, quindi ogni pixel che il modello chiama con lo stesso carattere esce dello stesso colore nella variante. Un minerale disegnato sulla pietra non può quindi ereditare le `rows` della pietra: la pietra chiama pietra semplice le posizioni dei puntini, e nulla di ciò che una variante può scrivere divide un carattere in due. Rovescia la cosa e funziona. Fai del minerale il modello, così i toni della pietra e quelli del minerale hanno ciascuno caratteri propri, e un secondo minerale costa quattro colori:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Una variante che vuole davvero un disegno diverso dà le proprie `rows`, come sopra, ed eredita solo la palette. Vale la pena farlo quando i colori sono il punto e la forma è marginale; quando il punto è la forma, metti la forma nel modello e lascia che le varianti indichino i colori.

**Un modello non deve per forza essere una texture.** Una mappa viene servita al gioco solo quando il suo percorso termina in `.png`, quindi un modello in `textures/block/ore_template.json` è invisibile al gioco ed esiste solo per essere esteso, mentre uno in `textures/block/ore_template.png.json` risponderebbe anche alle richieste di `ore_template.png`. Dai un nome a una forma condivisa senza il `.png` e nulla può chiederla per sbaglio.

**Un modello può essere un'immagine vera invece di una mappa.** Punta `extends` a un PNG fornito da un qualsiasi pack o dal gioco stesso e la palette cambia significato: le chiavi diventano i colori già presenti in quell'immagine, i valori i colori da mettere al loro posto. Nulla viene tracciato e non si scrive alcuna `rows`, quindi un pack può ricolorare una texture vanilla o di una mod direttamente dov'è:

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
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
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` può essere omesso, e in tal caso è nero e la tinta diventa una normale moltiplicazione, la stessa forma di un `tintindex` al momento del rendering. La differenza è che questa viene disegnata una volta nel PNG e salvata in cache, quindi non costa nulla per frame e raggiunge una texture che nulla tinge, ma non può nemmeno seguire un bioma come possono fare `grass` o `foliage`.

Il modello resta una normale mappa: aprilo, guardalo, e viene disegnato come il grigio che è. Entrambi i colori accettano `#RRGGBB`, `#AARRGGBB` o uno `0x` iniziale, e un valore che non è nessuno dei tre lascia la mappa non disegnata invece di disegnarla nel colore sbagliato. Una tinta viene ereditata come tutto il resto e vince la prima lungo la catena, quindi la tinta di una variante batte quella che estende. Funziona anche su un modello di tipo immagine, dove viene eseguita dopo gli scambi di colore della palette.

**Una tinta è una rampa tra due colori**, quindi si adatta solo a una texture i cui toni stanno su una rampa. Una forma con due regioni slegate, la pietra di un minerale rispetto ai suoi puntini, non è così, e richiede invece una palette scritta per intero.

**Sapere cosa significano i caratteri di un modello** è la parte scomoda dell'estenderlo, ed è a questo che serve il blocco `notes` qui sopra: da un carattere a una breve riga, ereditata come la palette e mai disegnata. Etichetta i caratteri di un modello e chi lo estende sa quali sovrascrivere.

`/rdpl pixelmap <namespace:path>` riporta poi com'è effettivamente venuta fuori una mappa, ed è il modo affidabile di scrivere una variante senza aprire ogni file della catena:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Ogni carattere è elencato con il suo colore, quanti pixel copre, quale file della catena lo ha impostato e a cosa dice quel file che serve. Il percorso può essere dato in forma breve, `mypack:block/panel`, o per intero. Un carattere che mostra 0 pixel è uno che la palette nomina e le righe non usano mai, di solito un errore di battitura in una riga.

**Le immagini disegnate vengono conservate su disco** in `rdploader/pixelmap-cache`, in una cartella per namespace e con il nome della texture seguito da un hash della sua sorgente. L'hash copre l'intera catena, la mappa stessa e ogni modello sopra di essa, quindi modificare un modello cambia il marchio di ogni variante che ne eredita e tutte vengono ridisegnate. Quando una mappa viene ridisegnata, i suoi file più vecchi vengono eliminati.

La cartella viene inoltre ripulita a ogni scansione dei pack, e ogni immagine la cui mappa non è più fornita da alcun pack viene eliminata, insieme a ogni cartella rimasta vuota. Rinomina una texture, togli un pack, elimina una mappa, e la sua immagine in cache se ne va con essa invece di restare lì per sempre. Eliminare l'intera cartella non costa nulla se non il tempo di disegnarle di nuovo, e viene saltata durante la scansione dei pack, quindi non viene mai scambiata per un pack.

Un PNG vince sempre. Se esistono sia `panel.png` sia `panel.png.json`, viene servito il PNG e la mappa non viene mai disegnata, così una texture generata può essere sostituita in seguito da una dipinta senza cambiare nulla di ciò che vi punta.

**Nessuno deve scrivere questi file a mano.** Il repository include script per l'intero giro in `pixelmap/`: `png_to_pixelmap.py` trasforma un PNG in una mappa, `convert_pack.py` lo fa per ogni texture che un pack contiene, e `verify_pack.py` disegna le mappe di un pack convertito e le confronta con i PNG da cui provengono, così puoi fidarti di una conversione prima di mettere da parte gli originali.

### Trappole da conoscere

*modelli, blockstate e texture*

**Un modello che nomina un modello vanilla finito eredita anche le texture vanilla.** `torch`, `ladder`, `oak_door_bottom_left` e `wheat_stage0` portano tutti le proprie texture, quindi un modello che punta a uno di essi ottiene l'aspetto vanilla qualunque cosa tu metta accanto. I modelli genitore come `cube_all`, `cross` e `crop` prendono le texture dal modello che li nomina e si comportano bene, e lo stesso vale per i modelli di porta, botola e cancello.

**I nomi vengono dal file di lingua.** Un blocco o un oggetto mostra una chiave grezza finché `lang/en_us.json` non gliene dà uno, e le chiavi sono quelle del gioco: `block.mypack.ruby_ore` per un blocco e per l'oggetto che lo piazza, `item.mypack.ruby` per un oggetto, `itemGroup.mypack.tab` per una scheda creativa, `fluid_type.mypack.molten_ruby` e `fluid.mypack.molten_ruby` per un fluido, `effect.mypack.ruby_sight` per un effetto di pozione, `entity.mypack.angry_cow` per una variante di entità, `biome.mypack.ruby_forest` per un bioma. Un nome ciascuno; in questa versione nulla richiede una chiave scritta due volte.

## Far sì che vanilla gestisca correttamente il tuo blocco

*blocchi e oggetti*

Vanilla controlla i propri blocchi per identità in una dozzina di punti, quindi un blocco di un pack che dovrebbe ovviamente funzionare spesso non funziona. Due chiavi risolvono il problema.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** elenca i tipi di pianta che il tuo blocco supporta, così arboscelli, colture e fiori possono essere piantati su di esso: `plains`, `desert`, `beach`, `cave`, `water`, `nether` e `crop`. **1.21.1** non ha affatto tipi di pianta; lì `bush` in `behavesAs` fa ciò che faceva `plains`, l'elenco di suoli proprio di una pianta decide il resto, e la chiave viene letta e ignorata.

**`behavesAs`** fa sì che vanilla tratti il tuo blocco come uno dei suoi:

| Valore    | Cosa fa                                                                                                                   |
| --------- | ------------------------------------------------------------------------------------------------------------------------- |
| `till`    | Una zappa lo trasforma in terra zappata, o in ciò che nomina `hoeTillsInto` nella configurazione                          |
| `path`    | Una pala lo trasforma in un sentiero sterrato, o in ciò che nomina `shovelPathBecomes`                                    |
| `bush`    | Fiori, erba e arboscelli possono essere piantati su di esso e vi restano, come sulla terra. Come `plains` in `plantTypes` |
| `animals` | Gli animali vi compaiono alla luce, come sull'erba                                                                        |

### Schermi contro spawn e meteo

Un blocco può impedire ai mob di spawnare intorno a sé, tenere il meteo lontano dal terreno intorno a sé, o entrambe le cose.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** blocca lo spawn naturale in un cubo attorno al blocco, `radius` blocchi in ogni direzione, anche in alto e in basso. Spawner, uova di spawn, comandi e riproduzione continuano a funzionare. Agisce appena il blocco viene piazzato e si ferma quando viene rotto.

| Chiave     | Valore                          | Predefinito | Cosa fa                                                                                                                                             |
| ---------- | ------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `radius`   | da 1 a 128                      | 32          | Quanto arriva lontano il blocco                                                                                                                     |
| `mobs`     | `hostile`, `passive`, `all`     | `hostile`   | Quali mob vengono bloccati: i mostri, tutto il resto, o entrambi                                                                                    |
| `entities` | elenco di id di entità o `#tag` | nessuno     | Blocca solo questi, sempre entro `mobs`. Un id sconosciuto viene registrato nel log e lasciato fuori. Un `#tag` blocca tutte le entità di quel tag. |

**`blocksWeather`** tiene pioggia e neve lontane da ogni colonna entro `radius` blocchi in larghezza, a qualsiasi altezza. Lì non si deposita neve, nemmeno quella stagionale, l'acqua non ghiaccia, i calderoni non si riempiono e i fulmini non colpiscono. I giocatori con RDPL non vedono cadere pioggia o neve e non sentono la pioggia. La neve già a terra continua a sciogliersi. Una dimensione con un proprio renderer meteo disegna comunque lì la sua pioggia.

| Chiave   | Valore     | Predefinito | Cosa fa                            |
| -------- | ---------- | ----------- | ---------------------------------- |
| `radius` | da 1 a 128 | 32          | Quanti blocchi in larghezza arriva |

## Oggetti

*blocchi e oggetti*

`<namespace>/items/*.json`

Ogni chiave dentro `variants` è un oggetto, registrato sotto il namespace del pack, quindi un file che contiene `ruby_apple` e `dried_ruby_apple` registra `mypack:ruby_apple` e `mypack:dried_ruby_apple`; il nome del file è solo un raggruppamento. Il modello di ciascuno viene generato da `textures/item/<name>.png` a meno che il pack non includa `models/item/<name>.json`.

Tutte le chiavi, mostrate insieme. Un file reale scrive solo quelle che gli servono. Una chiave contrassegnata per un tipo viene letta solo da quel tipo.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Tipi di oggetto

*oggetti*

| Tipo            | Cosa ottieni                                                                                                                                                                   |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`         | Un oggetto semplice. Usato quando `type` manca                                                                                                                                 |
| `food`          | Si mangia, con fame e saturazione                                                                                                                                              |
| `drink`         | Si beve invece di mangiare, restituendo un contenitore vuoto                                                                                                                   |
| `tool`          | Piccone, ascia, pala, zappa o spada da un materiale                                                                                                                            |
| `armor`         | Elmo, corazza, gambali o stivali da un materiale                                                                                                                               |
| `seed`          | Pianta una delle tue colture                                                                                                                                                   |
| `potion`        | Applica i tuoi effetti di pozione quando viene usato                                                                                                                           |
| `potion_bottle` | Contiene i tuoi tipi di pozione e li mostra in una scheda creativa                                                                                                             |
| `portway`       | Viaggia verso un passaggio: apre il menu di tutte le tappe o va a quello a cui è legato. Vedi [Passaggi](#passaggi)                                                            |
| `container`     | Una sacca: un inventario portato in mano, o indossato, vedi [Contenitori](#contenitori)                                                                                        |
| `bow`           | Un arco con una propria durabilità, oggetto di riparazione, danno delle frecce, velocità delle frecce, tempo di tensione e dispersione. Le sue chiavi sono descritte più sotto |

Un `potion_bottle` elenca ciò che può contenere con `potionTypes`, un array di nomi di tipi di pozione come `["mypack:ruby_tonic"]`. Uno con un elenco vuoto non registra nulla, e il log lo segnala.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Chiave      | Significato                                                                                                                                                               |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Un nome di oggetto, come un altro `potion_bottle` o `minecraft:splash_potion`. La polvere da sparo nell'alambicco trasforma questa bottiglia in essa. Predefinito nessuno |
| `lingering` | Un nome di oggetto in cui il respiro di drago trasforma la forma `splash`, quindi richiede `splash`. Predefinito nessuno                                                  |

Un oggetto semplice con `locates` è una bussola localizzatrice. Un clic destro cerca il luogo più vicino con quel nome e punta l'oggetto verso di esso, e chi lo tiene in mano viene informato di dove si è fermato l'ago. Il nome è una struttura vanilla come `Village`, l'id di un bioma come `minecraft:river` o un nome registrato con `locateAs`. L'oggetto si impila a 1, e `cooldown` stabilisce per quanto tempo rifiuta un'altra ricerca.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Un nome di `locates` che inizia con `#` è un tag di strutture: l'oggetto trova la struttura più vicina in quel tag.

La destinazione è conservata nella pila, quindi l'oggetto continua a indicarla fino al clic destro successivo e gira su sé stesso in qualsiasi altra dimensione. L'ago è disegnato dal modello proprio dell'oggetto, che usa lo stesso override `angle` della bussola vanilla, una voce per fotogramma:

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Un oggetto semplice con `sleepingBag` è un sacco a pelo. Con un clic destro sulla faccia superiore di un blocco solido, di notte, chi lo tiene si sdraia sul blocco sopra. Servono le stesse condizioni di un letto: notte, una dimensione in cui si può dormire e nessuna creatura ostile entro otto blocchi. La notte viene saltata quando tutti i giocatori dormono, come con i letti. Svegliarsi non cambia il punto di rigenerazione e il sacco resta nell'inventario. `cooldown` impedisce di riusarlo subito.

### Dischi musicali

*oggetti*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Chiave               | Tipo               | Predefinito | Cosa fa                                                                                                    |
| -------------------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------------- |
| `jukebox`            | oggetto            | nessuno     | Obbligatorio per un oggetto `record`. Senza di esso, o senza `jukebox.sound`, l'oggetto non registra nulla |
| `jukebox.sound`      | nome di suono      | nessuno     | La canzone che riproduce un jukebox                                                                        |
| `jukebox.ticks`      | intero, da 1 in su | nessuno     | La durata della canzone in tick. Se omesso, la canzone non finisce da sola                                 |
| `jukebox.comparator` | intero, da -1 a 15 | `-1`        | Il livello di redstone che dà un jukebox mentre il disco suona. `-1` dà il livello 1                       |

### Chiavi del file degli oggetti

*oggetti*

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ],
  "variants": {
    "commlink": {}
  }
}
```

| Chiave                | Obbligatorio  | Valore                                                      | Predefinito                        | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| --------------------- | ------------- | ----------------------------------------------------------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sì            | oggetto JSON da nome della variante a variante              |                                    | Un oggetto per voce. La chiave è il suo nome di registro, e dà il nome al suo modello, alla sua texture e alla sua chiave lang                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `type`                | no            | uno dei tipi qui sopra                                      | `basic`                            | Quale tipo assume l'oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `creativeTab`         | no            | nome di scheda                                              | nessuno                            | La scheda in cui compare, vedi [Schede creative](03-blocks-and-items-2.md#schede-creative)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `material`            | tool, armor   | nome del materiale                                          | nessuno                            | Da quale dei tuoi materiali è fatto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                         | nessuno                            | Quale strumento è. Una `sword` è uno strumento 1.12.2 e non una spada vanilla: colpisce per 3 più il `damage` del materiale, estrae i blocchi il cui `harvestTool` è `sword`, accetta gli incantamenti di estrazione e non fa attacchi ad area né taglia le ragnatele                                                                                                                                                                                                                                                                                                                   |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                             | nessuno                            | Dove si indossa. Funzionano anche `helmet`, `chestplate`, `leggings` e `boots`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `eat`                 | food          | booleano                                                    | `false`                            | `true`: usa l'animazione del mangiare. `false`: nessuna animazione del mangiare                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `alwaysEdible`        | food          | booleano                                                    | `false`                            | `true`: può essere mangiato a barra della fame piena. `false`: solo quando si ha fame, come in vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `useDuration`         | drink, potion | intero, tick                                                | `32`                               | Per `drink` e `potion`: quanto ci vuole a berlo, in tick (20 tick = 1 secondo). Gli altri tipi lo ignorano                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `attackReach`         | no            | decimale, blocchi                                           | `3.0`                              | Fin dove arriva un colpo con l'oggetto nella mano principale. Vale anche per il clic destro sulle creature. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `sweep`               | no            | oggetto JSON                                                | nessuno                            | Ferisce anche altre creature intorno a un colpo a piena forza. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `combo`               | no            | oggetto JSON                                                | nessuno                            | I colpi a non più di `window` tick l'uno dall'altro percorrono `steps`. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `fireSeconds`         | no            | intero, 0 o più                                             | `0`                                | Dà fuoco alla creatura colpita per tanti secondi. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `fireSkips`           | no            | elenco di id o tipi di entità                               | nessuno                            | Creature che un colpo andato a segno non incendia mai, come quelle che `finisher` gestisce già. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `finisher`            | no            | oggetto                                                     | nessuno                            | Un colpo di grazia contro i mob elencati, inferto dopo il colpo del gioco. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `chargeLeap`          | no            | oggetto JSON                                                | nessuno                            | Tieni premuto l'uso e rilascia per lanciare il giocatore. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `landingSlam`         | no            | oggetto JSON                                                | nessuno                            | L'atterraggio dopo abbastanza tempo in aria fa danno e colpisce tutto ciò che è vicino. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `onHit`               | no            | array di oggetti JSON                                       | nessuno                            | Ogni voce applica un effetto di pozione e/o danno ad area quando un colpo va a segno. Vedi [Armi](#armi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `unbreakable`         | no            | `true` o `false`                                            | `false`                            | L'oggetto non subisce usura e non mostra la barra di danno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `noBlockBreak`        | no            | booleano                                                    | `false`                            | Un colpo con l'oggetto nella mano principale non rompe alcun blocco, come fa una spada creativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `attackSpeed`         | no            | decimale                                                    | adatto alla classe dello strumento | Per `tool`, l'attributo velocità d'attacco, come per una spada `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cooldown`            | no            | intero, tick                                                | `0`                                | Per `food`, `drink` e `potion`, quanto l'oggetto rifiuta un nuovo uso dopo essere stato consumato; per un oggetto con `rolls`, quanto tempo passa tra un tiro e l'altro; per un oggetto con `runs`, quanto tempo passa prima del clic destro successivo, mostrato come il tempo di ricarica vanilla dell'oggetto                                                                                                                                                                                                                                                                        |
| `container`           | drink         | nome di oggetto                                             | nessuno                            | Ciò che resta, come una bottiglia. Su un oggetto `container` questa chiave contiene invece le impostazioni proprie della sacca, vedi [Contenitori](#contenitori)                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `crop`                | seed          | nome di blocco                                              | nessuno                            | La coltura che pianta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `soil`                | seed          | nome di blocco                                              | `minecraft:farmland`               | Su cosa può essere piantato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `rolls`               | no            | `coin`, `d6`, `2d6+1`, un dado o un mazzo                   | nessuno                            | Per un oggetto semplice, un clic destro lo tira come farebbe `/rdplserver game` e lo comunica al pubblico predefinito del pack. Vedi [Dadi e mazzi](08-game-modes.md#dadi-e-mazzi)                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rollStore`           | no            | nome di un obiettivo                                        | nessuno                            | Per un oggetto con `rolls`, l'obiettivo del tabellone che riceve il totale del lancio come punteggio di chi lo impugna a ogni utilizzo. Un obiettivo che non esiste fa rifiutare il lancio con una riga in chat                                                                                                                                                                                                                                                                                                                                                                         |
| `portway`             | portway       | oggetto                                                     | nessuno                            | Le impostazioni di un oggetto da viaggio: le [chiavi del passaggio](#passaggi) che valgono per un viaggio, più `consume` e `bind`. Vedi [Oggetti da viaggio](#oggetti-da-viaggio)                                                                                                                                                                                                                                                                                                                                                                                                       |
| `locatesEye`          | no            | booleano                                                    | `false`                            | `true`: per un oggetto che ha `locates`, un clic destro che trova il luogo lancia anche un occhio di ender da chi lo tiene verso di esso, che vola come un occhio di ender vanilla                                                                                                                                                                                                                                                                                                                                                                                                      |
| `locatesSound`        | no            | id di evento sonoro                                         | nessuno                            | Per un oggetto che ha `locates`, un suono riprodotto a chi lo tiene a ogni clic destro, come `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locatesRange`        | no            | intero, blocchi                                             | `0`                                | Per un oggetto che ha `locates`, quanto può essere lontano il luogo, misurato in piano da chi lo tiene. Un luogo più lontano conta come non trovato. `0` non pone alcun limite                                                                                                                                                                                                                                                                                                                                                                                                          |
| `curioSlot`           | no            | nome di uno slot Curios                                     | nessuno                            | Lo slot Curios in cui l'oggetto può essere indossato, per qualsiasi tipo di oggetto. Viene ignorato se Curios non è installato                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornEffects`         | no            | elenco di effetti                                           | nessuno                            | Effetti di pozione mantenuti su chi lo indossa finché l'oggetto è nel suo slot Curios, come `potion`, `amplifier`, `ambient` e `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornAttributes`      | no            | elenco di modifiche agli attributi                          | nessuno                            | Modifiche agli attributi mantenute su chi lo indossa finché l'oggetto è nel suo slot Curios, come `attribute`, `amount` e `operation`                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `firework`            | no            | oggetto JSON                                                | nessuno                            | Un clic destro lancia o fa esplodere un fuoco d'artificio, per qualsiasi tipo di oggetto. Vedi [Fuochi d'artificio](#fuochi-dartificio)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `locates`             | no            | `Village`, `minecraft:river`                                | nessuno                            | Su un oggetto semplice, un clic destro cerca il luogo più vicino con quel nome e punta l'oggetto verso di esso, come una bussola. Il nome è una struttura o un bioma vanilla, oppure uno registrato con `locateAs`. L'oggetto si impila a 1. Vedi il paragrafo sulla bussola localizzatrice qui sopra                                                                                                                                                                                                                                                                                   |
| `passesTurn`          | no            | booleano                                                    | `false`                            | `true`: per un oggetto semplice, un clic destro passa il turno di chi lo tiene come fa `/rdplserver game pass`. `false`: un clic destro non passa il turno. Vedi [A turno](08-game-modes.md#a-turno)                                                                                                                                                                                                                                                                                                                                                                                    |
| `needs`               | no            | oggetto JSON                                                | nessuno                            | Ciò che un giocatore deve soddisfare per usare l'oggetto del tutto. Un giocatore che non lo soddisfa non può fare clic destro né colpire con l'oggetto, e gli viene detto che non può ancora usarlo. Le chiavi sono `advancement` e le chiavi di stato del `unlock` di un varco: `team`, `notTeam`, `anyTeam`, `tag`, `objective` con `scoreAtLeast`, e `scoreOf`                                                                                                                                                                                                                       |
| `fallImmune`          | no            | booleano                                                    | `false`                            | Solo armatura. `true` su un pezzo `feet`: chi lo indossa non subisce danni da caduta. Un altro slot o un altro tipo registra un errore e la chiave viene ignorata                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `explosionResistance` | no            | decimale, da 0 a 1                                          | `0`                                | Solo armatura. La quota di danno da esplosione che viene tolta: `0.1` è il dieci per cento. Sommata sui pezzi indossati e limitata a `1`. Viene tolta prima che contino i punti armatura                                                                                                                                                                                                                                                                                                                                                                                                |
| `knockbackResistance` | no            | decimale, da 0 a 1                                          | `0`                                | Solo armatura. Resistenza al contraccolpo aggiunta mentre il pezzo è indossato nel suo slot, `0.6` è il sessanta per cento, e `1` è nessuna resistenza. Si somma alla resistenza generica al contraccolpo di chi lo indossa e sparisce quando il pezzo viene tolto                                                                                                                                                                                                                                                                                                                      |
| `attractItems`        | no            | oggetto JSON                                                | nessuno                            | Attira verso chi lo porta gli oggetti lasciati cadere, a ogni tick: su un'armatura mentre viene indossata, su qualsiasi altro oggetto mentre è nella mano principale                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `heldSound`           | no            | nome di suono                                               | nessuno                            | Un suono in loop per il giocatore che tiene l'oggetto in una delle due mani, come il ronzio di una spada laser, che si ferma appena l'oggetto viene cambiato o messo via. Lo sente solo chi lo tiene, a volume pieno e senza direzione. Il suono non richiede altre voci in `sounds.json` oltre a quella che nomina il file                                                                                                                                                                                                                                                             |
| `sleepingBag`         | no            | booleano                                                    | `false`                            | `true`: per un oggetto semplice, un clic destro sulla faccia superiore di un blocco fa sdraiare chi lo tiene per dormire e salta la notte come un letto. Non cambia mai il punto di rigenerazione e non si consuma. Funziona solo dove si può dormire. Ignorato con `locates`, `rolls` o `passesTurn`. `false`: un clic destro non fa sdraiare chi lo tiene                                                                                                                                                                                                                             |
| `runs`                | no            | id di funzione                                              | nessuno                            | Un clic destro, in aria o su un blocco, esegue la funzione come e presso il possessore, sul server. Esegue dopo l'uso fisso di `rolls`, `locates`, `passesTurn` o `sleepingBag` quando l'oggetto ne ha uno. Una funzione che nessun pack fornisce viene registrata nel log e non esegue nulla. Senza di essa, un clic destro fa ciò che faceva prima                                                                                                                                                                                                                                    |
| `script`              | no            | testo                                                       | nessuno                            | Uno script da eseguire al clic destro, vedi [Script](09-control-1.md#script). Può essere impostato insieme a `runs`. Uno script il cui risultato è `"cancel"` salta il cooldown dell'oggetto                                                                                                                                                                                                                                                                                                                                                                                            |
| `scriptFile`          | no            | percorso                                                    | nessuno                            | Lo stesso, come percorso sotto `scripts/` che termina in `.js`, vedi [Script](09-control-1.md#script)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `requires`            | no            | elenco di id di mod o namespace di pack                     | nessuno                            | Il file viene saltato a meno che tutti siano presenti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `weight`              | no            | numero da 0 in su                                           | nessuno                            | Peso portato di un oggetto (per un blocco, del suo oggetto), nell'unità dei file dei pesi. Prevale su ogni voce dei file dei pesi. Vedi [Pesi degli oggetti](04-crafting-loot-and-trade.md#pesi-degli-oggetti)                                                                                                                                                                                                                                                                                                                                                                          |
| `fireResistant`       | no            | booleano                                                    | `false`                            | `true`: l'oggetto lasciato cadere non brucia nel fuoco o nella lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rarity`              | no            | `common`, `uncommon`, `rare`, `epic` o un colore della chat | `common`                           | Imposta la rarità dell'oggetto, che colora il suo nome. Vale anche un colore come `gold` o `dark_purple`. Batte la `rarity` propria di ogni variante. Un nome sconosciuto registra un errore e l'oggetto diventa `common`                                                                                                                                                                                                                                                                                                                                                               |
| `rarityWhen`          | no            | elenco di oggetti                                           | nessuno                            | Una rarità che dipende dallo stack. Ogni voce ha un `rarity`, scritto come sopra, e `nbt` (SNBT che il `minecraft:custom_data` dello stack deve contenere), `damage` (il valore di danno dello stack), o entrambi. Vince la prima voce che corrisponde, su `rarity`. Uno stack con un suo componente `minecraft:rarity` lo mantiene                                                                                                                                                                                                                                                     |
| `glint`               | no            | booleano                                                    | invariato                          | `true`: l'oggetto mostra sempre il luccichio dell'incantesimo. `false`: non lo mostra mai, anche se incantato                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `enchantability`      | no            | int, 0 o più                                                | invariato                          | Quanto sono buoni gli incantesimi che un tavolo dà all'oggetto, su qualunque tipo di oggetto. L'oro è 22. `0` impedisce a un tavolo di incantarlo. Il tavolo offre solo incantesimi adatti all'oggetto                                                                                                                                                                                                                                                                                                                                                                                  |
| `full3d`              | no            | booleano                                                    | per `type`                         | `true`: tenuto come uno strumento o una spada. `false`: tenuto come un oggetto semplice. Sceglie il genitore del modello generato, quindi non fa nulla quando il pack fornisce un proprio modello di oggetto                                                                                                                                                                                                                                                                                                                                                                            |
| `attributes`          | no            | oggetto                                                     | nessuno                            | Modificatori di attributo aggiunti a quelli dell'oggetto, come `{"attackDamage": 4}`. La forma lunga, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, imposta anche `operation` (`0` somma, `1` moltiplica la base, `2` moltiplica il totale) e lo `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`. Senza slot si usa lo slot naturale dell'oggetto: il suo slot di armatura per le armature, altrimenti `mainhand`. I modificatori si sommano a quelli dell'oggetto, e una pila che porta modificatori di attributo propri viene lasciata com'è |
| `repair`              | no            | `false`, o un id di oggetto, `#tag` o `*`                   | nessuno                            | `false` rifiuta la riparazione all'incudine, anche se due oggetti uguali si combinano ancora. Una stringa è ciò che ripara l'oggetto, al costo vanilla. `true` o una stringa vuota registrano un errore e lasciano la riparazione com'è. La `repair` propria dell'oggetto batte ogni regola del file delle incudini. Su un `bow` una stringa resta il materiale di riparazione proprio dell'arco, come prima                                                                                                                                                                            |

### Fuochi d'artificio

*oggetti*

Un oggetto `firework` su qualsiasi oggetto, qualunque sia il suo `type`, fa lanciare un razzo con il clic destro. Il razzo è un razzo vanilla, quindi volo, esplosione vanilla e danni funzionano come al solito, e le esplosioni di particelle proprie dell'oggetto si aggiungono sopra.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Chiave       | Richiesta | Valore                      | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | --------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `firework`   | no        | oggetto                     | nessuno     | Un clic destro con l'oggetto lancia o fa esplodere un fuoco d'artificio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `replaceUse` | no        | booleano                    | `false`     | `false`: un oggetto che ha già un clic destro suo (cibo, bevanda, strumento, `rolls`, `locates` e così via) lo mantiene, e il fuoco d'artificio parte solo stando accovacciati. Un oggetto senza un uso proprio spara con un clic normale. `true`: un clic normale spara sempre e l'uso proprio dell'oggetto va perso                                                                                                                                                                                                                                              |
| `mode`       | no        | `launch` o `burst`          | `launch`    | `launch`: un razzo sale per `flight` ed esplode. `burst`: il razzo esplode subito sul bersaglio                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `on`         | no        | `block`, `air` o `both`     | `block`     | `block`: clic destro su un blocco, e il razzo si pianta sulla faccia cliccata come uno vanilla. `air`: clic destro in aria, e parte 2 blocchi avanti nella direzione dello sguardo. `both`: l'uno o l'altro                                                                                                                                                                                                                                                                                                                                                        |
| `flight`     | no        | intero da `0` a `3`         | `1`         | Tempo di volo come in vanilla, dove `1` è circa un secondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `consume`    | no        | booleano                    | `true`      | `true`: un oggetto viene usato a ogni lancio. In Creativa non se ne usa mai nessuno. `false`: non viene usato alcun oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `dispense`   | no        | booleano                    | `true`      | `true`: un distributore spara l'oggetto come un razzo: `launch` dal lato verso cui è rivolto, `burst` sul blocco davanti. `false`: il distributore lascia cadere l'oggetto come fa senza `firework`                                                                                                                                                                                                                                                                                                                                                                |
| `explosions` | no        | elenco                      | nessuno     | Le esplosioni vanilla, ciascuna con le chiavi qui sotto. Un elenco vuoto significa nessuna esplosione vanilla e nessun danno vanilla                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | no        | id di funzione o oggetto    | nessuno     | Una funzione eseguita nella posizione del razzo a ogni detonazione, sul server. L'evento di script `firework_burst` scatta nello stesso momento. Una funzione che nessun pack fornisce viene registrata nel log e non parte nulla. La forma a oggetto accetta `runs`, `script` o `scriptFile`, `args` e `include`, tutti facoltativi, come in [Script in qualsiasi definizione](09-control-1.md#script-in-qualsiasi-definizione). Prima parte la funzione, poi lo script, con `pos` associato. Uno script che fallisce viene registrato nel log e non cambia nulla |
| `burst`      | no        | oggetto o elenco di oggetti | nessuno     | Le esplosioni proprie dell'oggetto: particelle dell'oggetto lanciate dalla posizione del razzo quando detona. Un singolo oggetto vale come un elenco di uno                                                                                                                                                                                                                                                                                                                                                                                                        |

**Chiavi di una voce di `explosions`**

| Chiave             | Richiesta | Valore                                                  | Predefinito                     | Cosa fa                                                                  |
| ------------------ | --------- | ------------------------------------------------------- | ------------------------------- | ------------------------------------------------------------------------ |
| `shape`            | no        | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | `small_ball`                    | La forma vanilla di quell'esplosione                                     |
| `colors`, `fade`   | no        | elenco di colori esadecimali                            | `colors` bianco, `fade` nessuno | I colori e i colori verso cui sfumano, come le tinture vanilla           |
| `trail`, `twinkle` | no        | booleano                                                | `false`                         | `true`: la scia e lo scintillio di vanilla. `false`: né l'una né l'altro |

**Chiavi di una voce di `burst`**

| Chiave     | Richiesta             | Valore                                  | Predefinito                                                  | Cosa fa                                                                                                                                                                                                                                                                                      |
| ---------- | --------------------- | --------------------------------------- | ------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sì                    | nome di oggetto                         | nessuno                                                      | L'oggetto la cui icona mostrano le particelle. Senza di esso la voce viene scartata con un errore nel log                                                                                                                                                                                    |
| `texture`  | no                    | percorso di texture                     | nessuno                                                      | Una particella disegnata da una texture invece che da un oggetto: `mypack:particle/popcorn` è `assets/mypack/textures/particle/popcorn.png`. Richiede RDPL sul client; un client senza di esso non vede alcuna particella da questa voce. Con sia `particle` sia `texture`, si usa `texture` |
| `count`    | no                    | intero da `1` a `200`                   | `40`                                                         | Quante particelle                                                                                                                                                                                                                                                                            |
| `speed`    | no                    | decimale                                | `0.3`                                                        | Velocità delle particelle, in blocchi per tick                                                                                                                                                                                                                                               |
| `pattern`  | no                    | `sphere`, `ring`, `fountain` o `points` | `sphere`                                                     | `sphere`: in ogni direzione. `ring`: un cerchio orizzontale piatto. `fountain`: un cono verso l'alto. `points`: l'elenco `points`                                                                                                                                                            |
| `points`   | con `pattern: points` | elenco di `[x, y, z]`                   | nessuno                                                      | Una particella per punto, lanciata in quella direzione scalata a `speed`. `count` viene ignorato. Senza un punto utilizzabile la voce viene scartata                                                                                                                                         |
| `spread`   | no                    | decimale da `0` a `1`                   | `0`                                                          | Variazione casuale aggiunta a ogni direzione                                                                                                                                                                                                                                                 |
| `delay`    | no                    | intero da `0` a `40`                    | `0`                                                          | Tick dopo la detonazione a cui parte questa voce, dal punto in cui il razzo è esploso                                                                                                                                                                                                        |
| `sound`    | no                    | nome di suono                           | l'esplosione quando `explosions` è vuoto, altrimenti nessuno | Un suono che il server riproduce alla detonazione. L'esplosione vanilla riproduce il proprio                                                                                                                                                                                                 |

**Qualsiasi forma è un dato.** Uno schema `points` prende le direzioni che scrivi, quindi un cuore, una lettera o un anello di chicchi non richiede alcun codice. Dagli tante voci quante ne servono alla forma, e usa `delay` per disegnarne una dopo l'altra.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Creare un fuoco d'artificio**

Un pack può creare un razzo e una stella come ricette proprie. Le ricette sono dinamiche, quindi nessuna delle due compare nel libro delle ricette né in JEI. Un razzo creato parte con il volo e gli scoppi vanilla dalla sua griglia, non con `flight` ed `explosions` dell'oggetto `firework`, e le sue voci `burst` provengono comunque da quell'oggetto. Un razzo creato senza stella non ha scoppi vanilla e non si aggiungono le `explosions`, come in vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Chiavi di una ricetta di razzo di fuochi d'artificio**

| Chiave      | Obbligatorio | Valore                                   | Predefinito                            | Cosa fa                                                                                                                                                    |
| ----------- | ------------ | ---------------------------------------- | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | sì           | `resourcedatapackloader:firework_rocket` | nessuno                                | Il tipo di ricetta                                                                                                                                         |
| `result`    | no           | oggetto con `id` e `count`               | `minecraft:firework_rocket`, count `3` | Il razzo creato                                                                                                                                            |
| `paper`     | no           | oggetto                                  | `minecraft:paper`                      | L'unica carta che la griglia accetta                                                                                                                       |
| `powder`    | no           | oggetto                                  | `minecraft:gunpowder`                  | Il volo: il numero di polvere nella griglia, da `1` a `maxPowder`                                                                                          |
| `star`      | no           | oggetto                                  | `minecraft:firework_star`              | Ogni stella nella griglia aggiunge il suo scoppio vanilla, dal suo `Explosion`. Una stella senza nessuno non aggiunge nulla. Un numero qualsiasi di stelle |
| `maxPowder` | no           | intero da `1` a `3`                      | `3`                                    | La polvere massima che la griglia accetta                                                                                                                  |

**Chiavi di una ricetta di stella di fuochi d'artificio**

| Chiave                | Obbligatorio | Valore                                                  | Predefinito                                                                      | Cosa fa                                                                                                                                                          |
| --------------------- | ------------ | ------------------------------------------------------- | -------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | sì           | `resourcedatapackloader:firework_star`                  | nessuno                                                                          | Il tipo di ricetta                                                                                                                                               |
| `result`              | no           | oggetto con `id` e `count`                              | `minecraft:firework_star`, count `1`                                             | La stella creata                                                                                                                                                 |
| `powder`              | no           | oggetto                                                 | `minecraft:gunpowder`                                                            | Esattamente una nella griglia crea una nuova stella. Senza, la griglia sfuma una stella dell'oggetto risultato: i suoi coloranti diventano i colori di sfumatura |
| `shapes`              | no           | elenco di oggetti con `ingredient` e `shape`            | palla di fuoco `large_ball`, pepita d'oro `star`, testa `creeper`, piuma `burst` | Le forme. Un `shapes` elencato sostituisce la lista vanilla. Al massimo un oggetto forma nella griglia                                                           |
| `shapes[].ingredient` | sì           | oggetto                                                 | nessuno                                                                          | L'oggetto che dà la forma                                                                                                                                        |
| `shapes[].shape`      | sì           | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | nessuno                                                                          | La forma vanilla che dà                                                                                                                                          |
| `flicker`             | no           | oggetto                                                 | `minecraft:glowstone_dust`                                                       | Aggiunge lo scintillio vanilla. Al massimo uno nella griglia                                                                                                     |
| `trail`               | no           | oggetto                                                 | `minecraft:diamond`                                                              | Aggiunge la scia vanilla. Al massimo una nella griglia                                                                                                           |

I coloranti nella griglia danno i colori, come in vanilla. Un oggetto stella del pack mostra gli stessi colori e la stessa descrizione della forma di una stella vanilla. Un ingrediente che corrisponde a due chiavi, come una polvere che è anche una stella, corrisponde alla prima chiave controllata, quindi polveri e stelle sovrapposte non sono supportate.

**L'innesco è un clic destro.** Lanciare e colpire non sono inneschi, perché nessuna chiave dell'oggetto li descrive. `cooldown` è la normale chiave dell'oggetto e si applica dopo un lancio. Un razzo con `explosions` ferisce le creature vicine esattamente come un razzo vanilla, e con un elenco vuoto non fa alcun danno. La spinta dell'elitra non è coperta.

### Chiavi delle varianti degli oggetti

*oggetti*

| Chiave       | Obbligatorio  | Valore                               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                          |
| ------------ | ------------- | ------------------------------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | no            | da 1 a 64                            | `64`        | Dimensione della pila                                                                                                                                                                                                                                                            |
| `rarity`     | no            | `common`, `uncommon`, `rare`, `epic` | `common`    | Colore del nome nel tooltip                                                                                                                                                                                                                                                      |
| `healAmount` | food          | intero, mezzi cosciotti              | `0`         | Fame ripristinata                                                                                                                                                                                                                                                                |
| `saturation` | food          | decimale                             | `0.0`       | Saturazione ripristinata                                                                                                                                                                                                                                                         |
| `tags`       | no            | elenco di id di tag                  | nessuno     | Tag di oggetti in cui viene scritta questa variante; i file dei tag vengono generati per te                                                                                                                                                                                      |
| `potion`     | food, drink   | `potion,duration,amplifier`          | nessuno     | Un effetto applicato quando la variante viene mangiata o bevuta. Una quarta parte, `true`, lo rende ambientale. Un effetto benefico viene nominato in verde nel tooltip, seguito dall'amplificatore in numeri romani quando è sopra 0, e nessun effetto che dà mostra particelle |
| `potions`    | cibo, bevanda | elenco di oggetti                    | nessuno     | Più effetti applicati quando la variante viene mangiata o bevuta, ciascuno con `potion` (un nome di effetto), `duration` (tick, `200`), `amplifier` (`0`) e `chance` (percentuale, `100`; ogni voce tira per conto proprio)                                                      |

### Armi

*oggetti*

Un oggetto può arrivare più lontano dei `3.0` blocchi del gioco, ferire le creature intorno al suo bersaglio o percorrere una catena di colpi. Le chiavi vanno nel file dell'oggetto, accanto a `attackSpeed`. L'esempio omette le altre chiavi.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` è la distanza a cui arriva un colpo con l'oggetto nella mano principale, in blocchi, sopra `0` e al massimo `64`. Vale anche per il clic destro sulle creature. La modalità creativa mantiene la sua portata extra in più, e un blocco si raggiunge solo fin dove il gioco lo consente.

`sweep` ferisce le altre creature intorno al bersaglio quando un colpo va a segno a piena forza, cioè oltre il 90% del ricarico dell'attacco. Accetta queste chiavi:

| Chiave   | Obbligatorio | Valore                         | Predefinito | Cosa fa                                                |
| -------- | ------------ | ------------------------------ | ----------- | ------------------------------------------------------ |
| `shape`  | no           | `box`, `arc`, `line`, `circle` | `box`       | La forma che sceglie le creature. Vedi sotto           |
| `reach`  | no           | decimale, da 0.1 a 64          | `3.0`       | Fin dove arriva la forma, in blocchi                   |
| `angle`  | no           | decimale, da 1 a 360           | `90.0`      | Per `arc`, l'ampiezza del ventaglio in gradi           |
| `width`  | no           | decimale, da 0.1 a 64          | `1.0`       | Per `line`, la larghezza della striscia in blocchi     |
| `damage` | no           | decimale, da 0 a 10            | `0.5`       | La parte del danno del colpo che subisce ogni creatura |

- `box` è il colpo ad area del gioco stesso: le creature accanto al bersaglio, a non più di `attackReach` blocchi dal giocatore, quello dell'oggetto (`3.0` senza). Le altre chiavi vengono ignorate.
- `arc` è un ventaglio davanti al giocatore, largo `angle` gradi e lungo `reach` blocchi, per le creature all'incirca all'altezza del giocatore.
- `line` è una striscia larga `width` blocchi lungo la linea di vista del giocatore, lunga `reach` blocchi.
- `circle` sono tutte le creature a non più di `reach` blocchi dal giocatore, all'incirca alla sua altezza, davanti o dietro.

`combo` fa percorrere `steps` ai colpi dati a non più di `window` tick l'uno dall'altro, un passo per colpo, e ricomincia dopo l'ultimo:

| Chiave   | Obbligatorio | Valore                 | Predefinito | Cosa fa                                                         |
| -------- | ------------ | ---------------------- | ----------- | --------------------------------------------------------------- |
| `window` | no           | intero, tick, almeno 1 | `30`        | L'intervallo massimo tra due colpi che conta ancora come catena |
| `steps`  | sì           | elenco di passi        |             | Un passo per colpo. Almeno uno                                  |

Ogni passo accetta queste chiavi:

| Chiave   | Obbligatorio | Valore               | Predefinito             | Cosa fa                                                                             |
| -------- | ------------ | -------------------- | ----------------------- | ----------------------------------------------------------------------------------- |
| `damage` | no           | decimale, da 0 a 100 | `1.0`                   | Moltiplica il danno del colpo prima dell'armatura                                   |
| `sweep`  | no           | oggetto JSON         | lo `sweep` dell'oggetto | Sostituisce lo `sweep` dell'oggetto per questo colpo, con le stesse chiavi di sopra |

Solo un colpo a piena forza fa avanzare un combo o colpisce ad area. Un colpo più debole azzera il combo e non riceve né il danno del passo né un colpo ad area. L'avanzamento è tenuto per giocatore in memoria e non viene mai salvato. Uscire dal gioco, passare a un altro oggetto o lasciar scadere `window` lo azzera. Un colpo ad area non ferisce mai il giocatore, il bersaglio, gli alleati, gli spettatori né i supporti per armatura marcatori, e ogni creatura subisce `damage` volte il colpo dopo il moltiplicatore del passo. Un colpo il cui danno base non supera l'ultimo danno del bersaglio viene scartato dalla resistenza al danno prima che si applichi il moltiplicatore del passo, quindi un passo non può aumentarlo; riguarda solo velocità d'attacco pari o superiori a 2.

`fireSeconds` dà fuoco al bersaglio per tanti secondi a ogni colpo dell'oggetto che va a segno, in secondi interi, `0` o più. `fireSkips` elenca le creature che non vengono mai incendiate, per id o per tipo (`"fireSkips": ["#skeleton"]` con un `finisher` sugli scheletri), scritto come `finisher.targets`; senza `fireSeconds` non fa nulla e il log lo dice.

`finisher` assesta un secondo colpo alla fine dello stesso tick, dopo che il colpo del gioco è andato a segno per intero, con il suo rinculo, lo spazzata e l'usura. Agisce solo su un bersaglio ancora vivo in quel momento, e su un mob che la sua lista `targets` nomina:

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Chiave       | Obbligatorio | Valore                               | Predefinito | Cosa fa                                                                                                                                              |
| ------------ | ------------ | ------------------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sì           | lista di id di entità                |             | I mob che ricevono il colpo di grazia. Elenca ogni mob per id; funzionano anche le categorie `#monster`, `#creature`, `#ambient` e `#water_creature` |
| `health`     | no           | float maggiore di 0                  | nessuno     | Prima imposta la salute del bersaglio a questo valore                                                                                                |
| `damage`     | no           | float maggiore di 0                  | nessuno     | Poi infligge questo danno, senza attaccante                                                                                                          |
| `damageType` | no           | nome di tipo di danno                | `generic`   | Il tipo di danno di quel danno. Un nome senza namespace significa `minecraft:`, quindi funzionano anche i tipi di danno propri di un pack            |
| `push`       | no           | `{ "horizontal": 0, "vertical": 0 }` | nessuno     | Una spinta laterale casuale fino a `horizontal` in entrambe le direzioni, e una spinta verso l'alto fino a `vertical`, entrambe da 0 a 100           |

Il colpo del giocatore resta com'è, quindi un'uccisione del colpo di grazia conta come del giocatore: dà esperienza e drop da uccisione da giocatore, e una voce `damageTypes` dei [drop dei mob](04-crafting-loot-and-trade.md#drop-dei-mob) vede il tipo di danno del colpo di grazia. Un bersaglio che muore o lascia il mondo prima della fine del tick viene saltato.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` elenca gli effetti che vengono tirati a ogni colpo andato a segno. Ogni voce tira la propria `chance` una volta per colpo. La pozione va al bersaglio; con un `radius` sopra 0 va anche a ogni creatura entro quel numero di blocchi dal bersaglio, mai al giocatore, ai compagni di squadra, agli spettatori o ai supporti per armatura marcatori. `extraDamage` si aggiunge al colpo sul bersaglio e viene inflitto separatamente a ciascuna di quelle creature, così il bersaglio non viene colpito due volte. Il danno ad area non fa scattare di nuovo l'oggetto. `swept` dà la pozione anche a ogni creatura che un `sweep` ha ferito.

| Chiave        | Obbligatorio | Valore                | Predefinito | Cosa fa                                                                                                           |
| ------------- | ------------ | --------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------- |
| `potion`      | no           | id di pozione         | nessuno     | L'effetto da applicare. Lascialo fuori per il solo danno; una voce con né `potion` né `extraDamage` viene saltata |
| `duration`    | no           | intero, tick, 1 o più | `100`       | Quanto dura l'effetto                                                                                             |
| `amplifier`   | no           | intero, 0 o più       | `0`         | Il livello dell'effetto meno uno                                                                                  |
| `chance`      | no           | decimale, da 0 a 1    | `1.0`       | Probabilità per colpo andato a segno                                                                              |
| `radius`      | no           | decimale, da 0 a 16   | `0`         | `0` significa solo il bersaglio                                                                                   |
| `extraDamage` | no           | decimale, da 0 a 100  | `0`         | Si aggiunge al colpo, e viene inflitto a ogni creatura nel raggio                                                 |
| `swept`       | no           | `true` o `false`      | `false`     | Applica la pozione anche alle creature che un `sweep` ha ferito                                                   |
| `particles`   | no           | nome di particella    | nessuno     | Particelle su ogni creatura colpita, visibili a tutti i client                                                    |
| `sound`       | no           | id di suono           | nessuno     | Riprodotto una volta sul bersaglio                                                                                |

`unbreakable` rimuove la durabilità dell'oggetto, quindi non si consuma mai e non mostra alcuna barra. `noBlockBreak` impedisce che un blocco si rompa mentre l'oggetto è tenuto nella mano principale, in sopravvivenza e in creativa. Entrambe funzionano sugli oggetti RDPL e sugli oggetti derivati.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funziona sugli oggetti `tool`. Tenendo premuto l'uso l'oggetto si carica, e rilasciando lancia il giocatore nella direzione in cui guarda, in proporzione a quanto a lungo ha tenuto premuto (fino a `maxTicks`); rilasciando prima di `minTicks` non succede nulla. Caricare rallenta il passo, come succede con l'arco. `landingSlam` funziona su ogni oggetto con chiavi di arma: mentre l'oggetto è tenuto nella mano principale si conta il tempo passato in aria, e atterrando dopo almeno `minAirTicks` ogni creatura entro `radius` blocchi, esclusi il giocatore, i compagni di squadra, gli spettatori e i supporti per armatura marcatori, subisce un danno pari a `damage` volte il tempo in aria diviso `fullAirTicks` (al massimo 1), riceve la pozione, viene spinta via e sollevata. Un semplice salto dura circa 12 tick in aria, quindi tieni `minAirTicks` sopra questo valore a meno che ogni salto debba essere uno schianto. Le due chiavi sono indipendenti.

| Chiave                     | Obbligatorio | Valore                | Predefinito | Cosa fa                                                                           |
| -------------------------- | ------------ | --------------------- | ----------- | --------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | no           | intero, tick, 0 o più | `10`        | Tick di pressione prima che un rilascio lanci                                     |
| `chargeLeap.maxTicks`      | no           | intero, tick, 1 o più | `40`        | Tick di pressione per il lancio pieno; sotto `minTicks` viene alzato a `minTicks` |
| `chargeLeap.upward`        | no           | decimale, da 0 a 8    | `1.25`      | Velocità verso l'alto a carica piena                                              |
| `chargeLeap.forward`       | no           | decimale, da 0 a 8    | `1.0`       | Velocità in avanti a carica piena                                                 |
| `chargeLeap.cooldown`      | no           | intero, tick, 0 o più | `0`         | Attesa sull'oggetto dopo un lancio                                                |
| `chargeLeap.onGround`      | no           | `true` o `false`      | `true`      | La carica inizia e il lancio avviene solo stando a terra                          |
| `landingSlam.radius`       | no           | decimale, da 0.5 a 32 | `6`         | Blocchi intorno al giocatore                                                      |
| `landingSlam.damage`       | no           | decimale, da 0 a 1000 | `0`         | Danno a piena aria                                                                |
| `landingSlam.minAirTicks`  | no           | intero, 1 o più       | `5`         | Tempo in aria necessario per uno schianto                                         |
| `landingSlam.fullAirTicks` | no           | intero, 1 o più       | `35`        | Tempo in aria per il danno pieno; sotto `minAirTicks` viene alzato a quello       |
| `landingSlam.potion`       | no           | id di pozione         | nessuno     | Effetto dato a ogni creatura colpita                                              |
| `landingSlam.duration`     | no           | intero, tick, 1 o più | `100`       | Durata dell'effetto                                                               |
| `landingSlam.amplifier`    | no           | intero, 0 o più       | `0`         | Il livello dell'effetto meno uno                                                  |
| `landingSlam.knockback`    | no           | decimale, da 0 a 16   | `0`         | Spinta via dal giocatore; la resistenza al contraccolpo la riduce                 |
| `landingSlam.lift`         | no           | decimale, da 0 a 4    | `0`         | Spinta verso l'alto su ogni creatura                                              |
| `landingSlam.particles`    | no           | nome di particella    | nessuno     | Particelle ai piedi del giocatore, visibili a tutti i client                      |
| `landingSlam.sound`        | no           | id di suono           | nessuno     | Riprodotto una volta ai piedi del giocatore                                       |

Un `bow` è un arco tutto tuo. Ogni chiave è facoltativa, e un arco senza nessuna di esse è l'arco vanilla.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Chiave       | Obbligatorio | Valore                         | Predefinito       | Cosa fa                                                                                                                                                          |
| ------------ | ------------ | ------------------------------ | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | no           | intero, 0 o più                | `384`             | Colpi prima che si rompa. `0` non si consuma mai                                                                                                                 |
| `repair`     | no           | id di oggetto, o `#` e un nome | nessuno           | Ciò che lo ripara nell'incudine. Un nome di minerale come `#gemRuby` accetta qualsiasi oggetto con quel nome nel dizionario dei minerali                         |
| `damage`     | no           | decimale, 0 o più              | `1.0`             | Moltiplica il danno base della freccia. La forza si somma sopra, come nel vanilla                                                                                |
| `velocity`   | no           | decimale, 0 o più              | `1.0`             | Moltiplica la velocità della freccia. Una freccia più veloce colpisce anche più forte, come nel vanilla                                                          |
| `drawTime`   | no           | decimale, 0.05 o più           | `1.0`             | Scala i 20 tick che richiede una tensione piena. `0.5` tende in 10 tick. L'animazione di tensione la segue, quindi i valori `pull` del modello restano tra 0 e 1 |
| `inaccuracy` | no           | decimale, 0 o più              | `1.0`             | Quanto le frecce deviano. `0` vola dritto                                                                                                                        |
| `ammo`       | no           | elenco di id di oggetti        | qualsiasi freccia | Solo questi oggetti caricano l'arco. Uno che non è un oggetto freccia spara una freccia semplice, e viene raccolto come freccia semplice                         |

Le chiavi dell'arco su un oggetto di un altro tipo vengono registrate nel log e ignorate. Il modello è tuo: dagli le solite sostituzioni `pull` e `pulling`, come fa il modello dell'arco vanilla.

### Oggetti derivati

*oggetti*

`<namespace>/items/*.json`

Un oggetto derivato è un oggetto vero e proprio, con un nome suo, che funziona secondo il comportamento di un altro oggetto. Indica la base con `item`, come una variante di entità indica la sua `entity`, e il file ottiene una copia della classe e dei campi di quell'oggetto sotto il proprio nome di registro. L'oggetto base resta invariato. Da lì cambi le statistiche dei componenti dell'oggetto con `components`, i suoi campi con `set`, fai restituire valori fissi ai metodi con `returns` e inserisci l'oggetto nella collezione di una mod con `addTo`. Funziona solo sugli oggetti: un oggetto blocco come base viene registrato nel log e lasciato fuori, e non esistono oggetti derivati di blocchi. L'oggetto prende il suo modello da `assets/<ns>/models/item/<name>.json` come ogni altro oggetto.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| Chiave        | Obbligatorio | Valore                                          | Predefinito | Cosa fa                                                                                                                                                |
| ------------- | ------------ | ----------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sì           | `<mod>:<item>`                                  |             | L'oggetto da copiare. Deve essere registrato quando l'oggetto derivato viene caricato, quindi usa `requires` per una mod che lo fornisce               |
| `components`  | no           | oggetto da nome di componente a valore          | nessuno     | Cambia le statistiche dei componenti dell'oggetto. Vedi `components` più sotto                                                                         |
| `set`         | no           | oggetto da percorso di campo con punti a valore | nessuno     | Scrive i campi veri della copia. Vedi `set` più sotto                                                                                                  |
| `returns`     | no           | oggetto da nome di metodo a costante            | nessuno     | Fa restituire una costante ai metodi della copia. Vedi `returns` più sotto                                                                             |
| `calls`       | no           | oggetto da nome di metodo a script              | nessuno     | Esegue uno script quando un metodo viene chiamato. Vedi `calls` sotto                                                                                  |
| `addTo`       | no           | `<fully.qualified.Class>.<member>`              | nessuno     | Aggiunge il nuovo oggetto a una collezione statica di un'altra classe. Vedi `addTo` più sotto                                                          |
| `name`        | no           | testo                                           | nessuno     | Il nome visualizzato, impostato come componente `minecraft:item_name` dell'oggetto. Una voce `returns` per `getName` ha la precedenza, e il log avvisa |
| `creativeTab` | no           | nome della scheda                               | nessuno     | La scheda in cui compare                                                                                                                               |
| `requires`    | no           | elenco di id di mod                             | nessuno     | Lascia fuori l'oggetto quando una mod elencata non è caricata                                                                                          |
| `inherits`    | no           | il file dell'oggetto padre                      | nessuno     | Prende le chiavi del padre. `components`, `set` o `returns` del figlio sostituiscono per intero quelli del padre, non vengono uniti                    |

Queste chiavi mantengono il loro significato abituale su un oggetto derivato: `curioSlot` (e `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` e `needs`. Un oggetto derivato con `cooldown`, `firework`, `runs`, `script`, `scriptFile` o `needs` le esegue con un clic destro, in aria o su un blocco, dopo l'uso proprio dell'oggetto base, e uno script che restituisce `"cancel"` salta il tempo di ricarica.

Queste chiavi non fanno nulla su un oggetto derivato, perché appartengono a una classe di oggetto RDPL che la copia non ha. Ognuna presente viene registrata nel log una volta e ignorata: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` e `holds`. Il loro effetto, dove c'è, è già nell'oggetto base, oppure lo scrivi con `components`, `set` e `returns`.

#### Nominare campi e metodi

I campi e i metodi si scrivono con i nomi vanilla: `tier`, `isFoil`, `getEnchantmentValue`. Il nome viene cercato prima nella classe dell'oggetto base, poi in ogni superclasse sopra di essa, e si usa la prima corrispondenza. Per un metodo, i metodi default delle interfacce vengono cercati per ultimi.

Un metodo che esiste con più liste di parametri va indicato con i tipi dei parametri tra parentesi, usando i nomi semplici delle classi e senza spazi: `getName(ItemStack)`, oppure `name(type,type)` per due parametri. Un nome semplice basta quando un solo metodo lo ha. Se il nome è ambiguo, il log elenca le scelte. Un nome che non corrisponde a niente viene registrato nel log e quella voce viene saltata.

Questi nomi vecchi sono accettati come alias, così un pack scritto per un'altra versione viene ancora letto:

| Dove      | Alias                   | Letto come                            |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`, dentro un tier    |
| `set`     | `maxUses`               | `uses`, dentro un tier                |
| `set`     | `efficiency`            | `speed`, dentro un tier               |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

La maggior parte delle statistiche di un oggetto 1.21.1 non sono campi ma componenti di dati: quanto danno subisce, la sua rarità, se brilla, se si può incantare, cosa estrae uno strumento. `components` è un oggetto da nome di componente a valore. Ogni valore viene letto dal codec di quel componente, quindi si scrive esattamente come il componente sta in un comando `/give` o in un oggetto di un datapack, in JSON. `"minecraft:max_damage": 2000` imposta il danno che subisce uno strumento, e `"minecraft:tool": { ... }` scrive un intero componente strumento con le sue regole. I nomi sono i nomi di componente registrati, anche quelli di una mod.

I componenti partono da quelli dell'oggetto base, e ogni voce qui ne sostituisce uno. Un valore `null` rimuove quel componente dalla copia, per esempio `"minecraft:tool": null` per avere un piccone che non scava più veloce di una mano nuda. Un nome che non è un componente con un codec, o un valore che il suo codec rifiuta, viene registrato nel log con il messaggio del codec e quella voce viene lasciata fuori. Le altre voci si applicano lo stesso.

Le statistiche di strumenti e armature vengono lette nei componenti quando l'oggetto viene costruito, quindi cambiare l'oggetto `tier` non le cambia. Scrivi invece `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` e simili in `components`.

#### `set`

`set` serve solo per i campi veri: un oggetto di percorsi di campi con punti che portano a valori. `"tier": ...` scrive il campo `tier` sulla copia. `"tier.enchantmentValue": 30` entra nell'oggetto contenuto in `tier` e scrive lì. I campi statici non vengono mai scritti, perché ogni oggetto condividerebbe la modifica. Tutto ciò che è un componente va in `components`, non qui.

| Valore JSON         | Tipo del campo                                      | Note                                                                                                        |
| ------------------- | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------- |
| numero              | `int`, `long`, `short`, `byte`, `float`, `double`   | Solo numeri interi per i tipi interi, e il valore deve rientrare nel tipo                                   |
| `true`, `false`     | `boolean`                                           |                                                                                                             |
| testo               | `String`, `char`                                    | Un `char` accetta un testo di un solo carattere                                                             |
| testo               | un enum                                             | Un nome di costante, maiuscolo o minuscolo                                                                  |
| testo               | un tier                                             | Un nome di tier vanilla senza due punti: `wood`, `stone`, `iron`, `gold`, `diamond` o `netherite`           |
| testo               | `ResourceLocation`                                  | `mod:name`                                                                                                  |
| testo               | `Component`                                         | Testo semplice, mostrato come scritto                                                                       |
| testo               | `ItemStack`                                         | Uno stack scritto come i file dei pack lo scrivono altrove. Non deve risultare vuoto                        |
| testo               | una voce di registro come `Item`, `Block`, `Potion` | Il nome di registro. Deve essere registrata. Anche i campi `Holder<T>` e `Supplier<T>` di questi funzionano |
| array               | un array, o una `List`, `Set` o `Collection`        | Ogni elemento segue questa tabella. Un campo collezione viene sostituito per intero, mai aggiunto           |
| oggetto             | qualsiasi altro oggetto                             | Un oggetto annidato, vedi sotto                                                                             |
| testo `<ns>:<item>` | qualsiasi altro oggetto                             | Riutilizza l'oggetto che quell'oggetto derivato ha costruito nello stesso percorso, vedi sotto              |
| testo `#<ns>:<tag>` | un campo `TagKey`                                   | Un tag del registro del campo, come `#c:ingots/iron` per un tag di oggetti                                  |

I registri che una stringa può nominare sono oggetti, blocchi, fluidi, tipi di entità, effetti dei mob, pozioni, suoni, attributi, materiali di armatura, strumenti musicali, tipi di particelle e incantesimi. Un incantesimo viene cercato quando il mondo è in esecuzione.

**Oggetti annidati.** Un oggetto JSON sotto `set` ha le stesse tre chiavi del file: `set`, `returns` e `addTo`. Cambia una copia dell'oggetto che il campo contiene, così l'oggetto base e tutto il resto che condivide quell'oggetto mantengono l'originale. È la copia alla scrittura: vengono copiati solo gli oggetti lungo un percorso che scrivi, e ogni altro campo continua a puntare allo stesso oggetto della base.

Un tier viene copiato come nuovo tier con l'ingrediente di riparazione mantenuto. I suoi campi sono `uses`, `speed`, `attackDamageBonus` e `enchantmentValue`. Un campo tier accetta anche il nome semplice di un tier, quindi `"tier": "netherite"` lo imposta senza copiarne uno. Scrivi un tier come oggetto solo quando vuoi nuovi valori. Qualsiasi altro enum come oggetto annidato viene rifiutato, come un oggetto di un pacchetto `java.`. Array e collezioni non vengono attraversati: un percorso non può passarci attraverso, e un campo collezione viene sostituito per intero da un array JSON.

Un record non viene copiato come oggetto, ma un percorso con punti può passarci attraverso: il record viene ricostruito con il nuovo valore e rimesso al suo posto. `"set": { "someRecord.size": 3 }` fa questo. Un nome che non è uno dei campi del record viene registrato nel log.

Un testo `"<ns>:<item>"` al posto di un oggetto riutilizza l'oggetto di quell'oggetto derivato nello stesso percorso. Due oggetti derivati possono così condividere un tier, e quello nominato viene costruito per primo.

#### `returns`

`returns` è un oggetto da nome di metodo alla costante che il metodo ora restituisce. La copia sovrascrive il metodo e restituisce quel valore. Numeri, booleani e testi si scrivono direttamente. Un `Component` prende testo semplice, un enum prende il nome della sua costante, mentre uno stack di oggetti o una voce di registro prende il suo nome come testo, e vengono cercati dopo che tutti gli oggetti si sono registrati, quindi possono nominare un oggetto che si carica più tardi. Un nome che alla fine non risulta ancora registrato viene registrato nel log e resta il comportamento base.

Un metodo viene rifiutato, e la voce lasciata fuori, quando è statico, final, private, package-private fuori dal pacchetto della base, o non ha un valore di ritorno. Anche una costante del tipo sbagliato viene rifiutata. Un oggetto annidato sotto `returns` funziona solo per i metodi senza argomenti: è una copia di ciò che il metodo restituisce, corretta come un oggetto `set` annidato, e la copia è ciò che il metodo restituisce.

#### `calls`

`calls` esegue uno script quando il gioco chiama un metodo, invece di restituire una costante. Le chiavi indicano i metodi come fa `returns`, con i tipi dei parametri quando il nome è sovraccaricato. Ogni valore è uno script scritto come ogni altro script RDPL: `script` per il codice in linea o `scriptFile` per un file sotto `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nome   | Cosa riceve lo script                                                                                                                 |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | L'oggetto stesso                                                                                                                      |
| `args` | Un array JavaScript degli argomenti del metodo, in ordine                                                                             |
| `rdpl` | L'API degli script. Il suo mondo è il mondo tra gli argomenti se c'è, altrimenti l'overworld, e il suo giocatore è quello tra di essi |

Il valore con cui termina lo script diventa il risultato del metodo, convertito nel tipo di ritorno: un numero per un tipo numerico, `true` o `false` per un booleano, un oggetto della classe giusta, oppure un testo per una pila di oggetti, un enum o una voce di registro, come li legge `returns`. Uno script che termina senza valore (`undefined`), che fallisce, o che restituisce un valore del tipo sbagliato lascia girare il metodo base, e il log lo dice una volta per metodo. Un metodo senza valore di ritorno è ammesso qui: lo script gira al suo posto, e il metodo base gira solo se lo script fallisce.

Lo script gira solo sul server logico. Dove un metodo viene chiamato su un client, gira il metodo base. Un metodo viene rifiutato, e la voce lasciata fuori, quando è statico, final, private, o package-private fuori dal pacchetto della base. Quando un metodo è nominato sia in `returns` sia in `calls`, vince `calls` e il log lo dice.

#### `addTo`

`addTo` è `<fully.qualified.Class>.<member>`. Il membro è un campo statico `Collection`, oppure un getter statico senza argomenti scritto con le parentesi vuote, come `com.example.Registry.items()`. Quando tutto si è registrato, il nuovo oggetto viene aggiunto a quella collezione se non ci è già, e solo se il tipo degli elementi della collezione accetta l'oggetto. Usalo per una mod che tiene una propria lista di oggetti, così la copia viene trattata come l'originale. Dentro un oggetto annidato in `set` la stessa chiave aggiunge quell'oggetto, come un tier, a una collezione.

#### Cosa non riceve una copia

Una copia è un oggetto separato con i campi della base copiati, quindi questi non passano:

- Controlli di identità come `== Items.IRON_PICKAXE`, e confronti `getClass`. Il codice che verifica l'oggetto base non riconosce la copia.
- Registrazioni legate all'oggetto base: il suo modello, il suo color handler, i suoi tag, le sue voci JEI e le sue ricette. Dai alla copia le proprie.
- Effetti collaterali del costruttore, come una registrazione fatta dal costruttore della base.
- Campi non nominati in `set`. Quelli mutabili restano condivisi con la base, quindi una lista o una mappa in uno è la stessa lista o mappa nell'altro.

#### Ordine e requires

Un oggetto derivato la cui base è un altro oggetto derivato, o che riutilizza l'oggetto di un altro, viene costruito dopo di esso. Se gli oggetti derivati dipendono l'uno dall'altro in un ciclo, vengono tutti registrati nel log e lasciati fuori. Un oggetto derivato il cui `requires` non è soddisfatto viene saltato, quindi una base di un'altra mod ha bisogno dello stesso `requires`. Un nome di oggetto già registrato viene saltato.

Tre cose lasciano fuori l'intero oggetto: la base manca, la base è un oggetto blocco, oppure la classe base è final.

#### Esempio: una testa di trapano personalizzata

Immersive Engineering tiene i numeri di ogni testa di trapano in un unico oggetto, `perms`, che possiede l'oggetto della testa. Un oggetto derivato copia quell'oggetto prima di scriverci, quindi una testa propria non richiede codice né script. Copia la testa d'acciaio di IE e imposta i numeri che vuoi. Il trapano accetta qualsiasi oggetto che sia una testa di trapano, quindi la nuova testa entra in un trapano come quelle di IE.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

Il pack ha bisogno di due file di texture oltre al file dell'oggetto. Entrambi ricolorano una texture di IE, quindi il pack non include nessun PNG.

`assets/mypack/textures/item/drillhead_tungsten.png.json` è l'icona della testa. L'oggetto prende il suo modello da questa texture, come ogni oggetto di un pack.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` è la texture che il trapano disegna sulla testa.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

Cosa fa ogni voce:

| Voce                   | Cosa cambia                                                                                                            |
| ---------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `perms.drillSize`      | La larghezza e l'altezza dell'area che il trapano scava, in blocchi                                                    |
| `perms.drillDepth`     | Quanti blocchi in profondità scava                                                                                     |
| `perms.drillSpeed`     | La velocità di estrazione                                                                                              |
| `perms.drillAttack`    | Il danno dell'attacco                                                                                                  |
| `perms.maxDamage`      | Quanta usura sopporta la testa prima di rompersi                                                                       |
| `perms.texture`        | La texture che il trapano disegna per questa testa: un `mod:percorso` sotto `textures/`, senza la cartella e il `.png` |
| `perms.repairMaterial` | Gli oggetti che riparano la testa. Una stringa che inizia con `#` è un tag di oggetti                                  |
| `perms.drillLevel`     | Il livello di estrazione, un nome di tier vanilla: `wood`, `stone`, `iron`, `gold`, `diamond` o `netherite`            |

`perms` è un campo dell'oggetto testa, quindi `set` ci entra e ne copia prima il contenuto. La testa d'acciaio di IE mantiene i suoi numeri.

La descrizione della testa mostra 5x5x2, Netherite, velocità 14, attacco 9 e durabilità 20000, e il trapano disegna la nuova texture. Per cambiare il livello stesso, scrivi il nome semplice del tier. Un oggetto sotto `perms.drillLevel` crea una copia del tier con i tuoi numeri, e la descrizione mostra ancora il nome del tier da cui deriva, come Diamond.

Per ottenere la testa e un trapano che la contiene:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

Una copia non eredita nessuna delle ricette di IE per la testa d'acciaio, quindi dai alla nuova testa una ricetta propria.

#### Blocchi derivati

`<namespace>/blocks/*.json`

Un blocco derivato è un blocco vero e proprio che gira sul comportamento di un altro blocco. Funziona come un oggetto derivato, con `block` al posto di `item`: il file riceve una copia della classe e dei campi del blocco base sotto il proprio nome di registro, e il blocco base resta invariato. Un file in `blocks/` con una chiave `block` viene letto come blocco derivato. La copia ha stati di blocco propri, con le stesse proprietà e lo stesso stato predefinito della base, e un proprio nome di tabella di bottino a meno che la base ne nomini uno, più il blockstate generato, il modello dell'oggetto e la tabella di bottino, così il blocco si disegna come la sua base e lascia cadere se stesso.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Chiave        | Obbligatoria | Valore                                        | Predefinito | Cosa fa                                                                                                                                                                                                             |
| ------------- | ------------ | --------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | sì           | `<mod>:<block>`                               |             | Il blocco da copiare. Deve essere registrato quando il blocco derivato si carica, quindi usa `requires` per una mod che lo fornisce                                                                                 |
| `set`         | no           | oggetto da percorso di campo puntato a valore | nessuno     | Scrive campi della copia, scritti come `set` su un oggetto derivato. Viene applicato prima che gli stati del blocco siano costruiti                                                                                 |
| `returns`     | no           | oggetto da nome di metodo a costante          | nessuno     | Fa restituire una costante ai metodi della copia, scritto come `returns` su un oggetto derivato                                                                                                                     |
| `calls`       | no           | oggetto da nome di metodo a script            | nessuno     | Esegue uno script quando il gioco chiama un metodo della copia, scritto come `calls` su un oggetto derivato, per esempio `useWithoutItem`. Uno script che non restituisce nulla lascia girare il comportamento base |
| `name`        | no           | testo                                         | nessuno     | Il nome visualizzato del blocco e del suo oggetto. Una voce `getName` in `returns` vince per il blocco                                                                                                              |
| `creativeTab` | no           | nome di scheda                                | nessuno     | La scheda creativa che elenca l'oggetto del blocco                                                                                                                                                                  |
| `addTo`       | no           | `<fully.qualified.Class>.<member>`            | nessuno     | Aggiunge il nuovo blocco a una collezione statica di un'altra classe, scritto come `addTo` su un oggetto derivato                                                                                                   |
| `requires`    | no           | elenco di array di id di mod                  | nessuno     | Lascia fuori il blocco quando una mod elencata non è caricata                                                                                                                                                       |
| `inherits`    | no           | il file del blocco padre                      | nessuno     | Prende le chiavi del padre. Un `set` figlio sostituisce per intero quello del padre, non viene unito                                                                                                                |

I nomi di campi e metodi, gli oggetti annidati e le regole su ciò che una copia non riceve sono quelli di un oggetto derivato sopra. Un nome di blocco già registrato viene saltato. Per un blocco derivato le righe del log che dicono `Derived item {}` dicono invece `Derived block {}`.

Una copia di un blocco `container` o rilevatore del pack si comporta come la sua base, ma i collegamenti del contenitore non vengono riportati: restano sulla base. Una copia del rilevatore fa scattare il nome del rilevatore della base. Il log avvisa per entrambi.

#### Messaggi del log

`{}` indica un nome o un valore che il log inserisce al suo posto.

| Messaggio                                                                                                                 | Cosa significa                                                                                      |
| ------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` manca o non è un nome di oggetto                                                             |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` o `components` non è un oggetto                                           |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Una chiave dell'elenco sopra è su un oggetto derivato                                               |
| `An item named {} is already registered, skipping the pack definition`                                                    | Il nome di registro è già preso                                                                     |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | L'oggetto base non esiste, aggiungi `requires` per la sua mod                                       |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | La base è un oggetto blocco                                                                         |
| `A block named {} is already registered, skipping the pack definition`                                                    | Il nome di registro di un blocco derivato è già preso                                               |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Il nome di registro dell'oggetto del blocco è già preso, quindi il blocco non ha un oggetto         |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Il blocco base non ha un oggetto da copiare, quindi il blocco derivato non ne ha uno                |
| `Derived block {} could not make its item, leaving it out`                                                                | Un errore ha fermato l'oggetto del blocco, segue lo stack trace                                     |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | Il file blockstate del blocco base non si è potuto leggere                                          |
| `Registered {} derived block(s) from packs`                                                                               | La riga di riepilogo, con il numero di blocchi derivati creati                                      |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | La classe base è final                                                                              |
| `Could not make a class for derived item {}`                                                                              | La classe della copia non si è definita, segue lo stack trace                                       |
| `Derived item {} could not be made, leaving it out`                                                                       | Un altro errore ha fermato l'oggetto, segue lo stack trace                                          |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Un ciclo tra basi o oggetti riutilizzati, ogni oggetto del ciclo viene lasciato fuori               |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` e una voce `getName` in `returns` sono entrambi impostati                                    |
| `Derived item {} could not take its components, the base components stay: {}`                                             | Applicare i `components` dell'oggetto non è riuscito, segue la causa                                |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | Un nome in `components` non è un componente registrato, o il componente non ha un codec             |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | Il codec del componente ha rifiutato il valore, segue il suo messaggio                              |
| `{} has no field named {}`                                                                                                | Un percorso in `set` non nomina nessun campo                                                        |
| `{} has no method named {}`                                                                                               | Un nome in `returns` o `calls` non corrisponde a nessun metodo                                      |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Un metodo sovraccaricato richiede `name(type,type)`                                                 |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Due chiavi `returns` nominano lo stesso metodo                                                      |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | Il metodo è rifiutato: è statico, final, private o package-private                                  |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | Il valore di `calls` non è un oggetto con un solo `script` o `scriptFile`                           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Un metodo è nominato in entrambe le chiavi, e gira solo lo script                                   |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Due chiavi `calls` nominano lo stesso metodo                                                        |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Lo script non si è compilato o ha lanciato un errore, registrato una volta per metodo               |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | Il valore non può essere convertito nel tipo di ritorno del metodo, registrato una volta per metodo |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | Il metodo è rifiutato: è statico, final, private, package-private, o non restituisce nulla          |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | La costante è del tipo sbagliato per il metodo                                                      |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Uno stack o una voce di registro in `returns` nomina qualcosa che non è mai stato registrato        |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Un oggetto annidato su un metodo con parametri                                                      |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Non c'è un oggetto sorgente da copiare                                                              |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | Il metodo ha restituito null sulla base                                                             |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | La chiamata del metodo sulla base non è riuscita                                                    |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | La scrittura di un campo non è riuscita, segue la causa                                             |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Un percorso passa per un campo null                                                                 |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Il percorso termina su un campo statico                                                             |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Un oggetto annidato su un campo null                                                                |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | Il valore non rientra nel tipo del campo, vedi la tabella dei valori                                |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Un oggetto riutilizzato non esiste a quel percorso                                                  |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Un percorso o un oggetto annidato entra in un array o in una collezione                             |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Un enum, un record come oggetto annidato, o un oggetto `java.`                                      |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | Un percorso attraverso un record nomina un campo che il record non ha                               |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | Un percorso entra in un campo di record che non contiene un record                                  |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Un oggetto annidato ha una chiave diversa da `set`, `returns` e `addTo`                             |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Un `set` o `returns` annidato non è un oggetto                                                      |
| `Could not make a material named {} for derived item {}`                                                                  | La copia del tier non è riuscita                                                                    |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` non ha classe e membro                                                                      |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Il membro non è stato trovato                                                                       |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Il membro non è una collezione                                                                      |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Il tipo degli elementi della collezione non accetta l'oggetto                                       |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` non è riuscito, per esempio la classe non esiste                                            |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Un `#` su un campo tag non indica nessun tag che il registro può costruire                          |
| `Registered {} derived item(s) from packs`                                                                                | La riga di riepilogo, con il numero di oggetti creati                                               |

[Indice](../../HOWTO.md#italiano) · [← Precedente](02-how-packs-work.md) · [Successivo →](03-blocks-and-items-2.md)
