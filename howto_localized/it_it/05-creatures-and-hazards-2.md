[Indice](../../HOWTO.md#italiano) · [← Precedente](05-creatures-and-hazards-1.md) · [Successivo →](06-the-world-1.md)

## Ordini di lavoro

*creature e pericoli*

`<namespace>/orders/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Un file contiene un elenco `orders` e, accanto, tre impostazioni valide per l'intero pack; vale la prima che le imposta.

Un ordine è un lavoro che le varianti di entità indicate come suoi esecutori svolgono per un giocatore: scavano i blocchi che indica entro la sua area, oppure trasportano i suoi oggetti da altri bauli, e portano ciò che ottengono al suo baule. Ogni modo di aprirne uno funziona da un client vanilla:

- **Un cartello.** Piazza un cartello sopra o accanto a un baule e scrivi sulla prima riga la parola `sign` dell'ordine. L'ordine si apre in quel baule, e la seconda riga del cartello mostra quanti oggetti sono ancora richiesti. Rompere il cartello, o il baule, lo annulla.
- **Uno strumento.** Fai clic destro su un lavoratore, senza accovacciarti, con uno strumento del tipo `tool` dell'ordine. Il lavoratore prende lo strumento, quello che teneva ti torna indietro, e svolge l'ordine nel baule più vicino entro la sua area.
- **Un baule scorta.** Rinomina un baule in `stockName` su un'incudine e piazzalo. Ogni oggetto della sua prima fila viene tenuto rifornito fino a una pila intera: i lavoratori lo prelevano da altri bauli entro l'area del primo ordine `haul` del pack, con gli esecutori, la priorità e l'area di quell'ordine.
- **Un lotto del villaggio.** Un lotto che indica un `orderSign` erige da sé il cartello. Il baule deve stare subito sotto il cartello o accanto, e il modello del lotto deve contenerlo. Qualsiasi lavoratore libero che i `takers` dell'ordine nominano (uno che nessun giocatore ha assunto e che non è in nessuna squadra) può svolgerlo, e l'ordine genera lavoratori liberi come ogni ordine. Non paga punti, bottino né funzione, perché nessun giocatore l'ha aperto; dagli `standing` per tenerlo aperto. Un cartello la cui parola non corrisponde ad alcun ordine registra un errore quando il suo chunk viene caricato. Su un lotto con mappa di strutture ruotato, il cartello si trova rispetto all'ingombro dell'intera mappa, quindi con un pezzo più piccolo della sua cella risulta spostato della dimensione della cella meno la larghezza del pezzo.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Altri due ordini. Il primo tiene i suoi lavoratori lontani dai terreni che il giocatore che lo ha aperto non può scavare. Il secondo si apre solo per i giocatori che hanno ottenuto un progresso e appartengono a una squadra, e solo in inverno e nell'overworld. Un giocatore che non ne ha diritto vede "You cannot open that order yet" e l'ordine resta chiuso.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Impostazioni accanto a `orders`:

| Chiave      | Obbligatorio | Valore            | Predefinito | Cosa fa                                                                                                                                                                                                                                                  |
| ----------- | ------------ | ----------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | no           | stringa           | `Stock`     | Il nome che trasforma un baule piazzato in un baule scorta, confrontato senza distinguere maiuscole e minuscole. Vuoto disattiva i bauli scorta                                                                                                          |
| `hire`      | no           | nome dell'oggetto | nessuno     | Assume un lavoratore libero: fai clic destro su di esso con questo oggetto, senza accovacciarti, e diventa tuo e l'oggetto viene consumato. Un lavoratore libero non appartiene a nessun giocatore né a nessuna squadra. Metadati come `minecraft:dye:4` |
| `spawnCap`  | no           | intero            | `1`         | Quanti lavoratori un ordine può generare nel suo baule quando non ne arriva nessuno. `0` non ne genera                                                                                                                                                   |

Chiavi dell'ordine:

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Chiave                                                                                                        | Obbligatorio          | Valore                            | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------------- | --------------------- | --------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                         | sì                    | `gather`, `mine`, `farm` o `haul` |             | `gather` e `mine` scavano i blocchi che `blocks` indica, come blocco in sé o come ciò che lascia, ovunque un lato sia aperto sull'aria o su un blocco che non è un cubo pieno. `farm` raccoglie i raccolti completamente cresciuti e ripianta ciascuno con i propri semi. `haul` trasporta gli oggetti che `blocks` indica da altri bauli e contenitori al baule dell'ordine                                                                |
| `blocks`                                                                                                      | sì, tranne con `farm` | nome del dizionario dei minerali  | nessuno     | Ciò che l'ordine vuole, come `oreIron`, `logWood` o `cropWheat`, confrontato senza distinguere maiuscole e minuscole. In un ordine `farm` limita i raccolti a quelli che lo lasciano                                                                                                                                                                                                                                                        |
| `area`                                                                                                        | no                    | intero                            | `16`        | Fin dove arriva il lavoro dal baule, in blocchi lungo ogni asse                                                                                                                                                                                                                                                                                                                                                                             |
| `areaByTier`                                                                                                  | no                    | elenco di interi                  | nessuno     | La portata in base al livello di raccolta dello strumento del lavoratore: la prima voce senza strumento o con livello 0, poi una voce per livello, e l'ultima voce per ogni livello oltre la fine. Sostituisce `area`                                                                                                                                                                                                                       |
| `deliver`                                                                                                     | no                    | `chest` o `self`                  | `chest`     | `chest` porta ciò che raccoglie al baule dell'ordine. `self` lo tiene nell'archiviazione propria del lavoratore, e l'ordine lo conta man mano che viene raccolto                                                                                                                                                                                                                                                                            |
| `limit`                                                                                                       | no                    | intero                            | `64`        | Quanti oggetti l'ordine vuole prima di chiudersi                                                                                                                                                                                                                                                                                                                                                                                            |
| `standing`                                                                                                    | no                    | intero                            | `0`         | Sopra `0` l'ordine non si chiude mai: tiene quel numero di suoi oggetti nel baule e lavora ogni volta che ce ne sono meno. `limit` allora non viene letto                                                                                                                                                                                                                                                                                   |
| `wins`                                                                                                        | no                    | id di funzione o oggetto          | nessuno     | Viene eseguita come ogni giocatore premiato quando l'ordine è completato: il giocatore che l'ha aperto, o ogni membro online della squadra per cui è stato aperto. Accetta un id di funzione o la forma a oggetto mostrata sopra questa tabella, vedi Script in qualsiasi definizione nel capitolo Controllo                                                                                                                                |
| `points`                                                                                                      | no                    | intero                            | `0`         | Punti accreditati a ogni giocatore premiato quando l'ordine è completato, in ogni obiettivo con `points.order` impostato a `true`. Un ordine che non viene mai completato non paga nulla                                                                                                                                                                                                                                                    |
| `loot`                                                                                                        | no                    | tabella di loot                   | nessuno     | Una loot table estratta una volta per ogni giocatore premiato quando l'ordine è completato. Gli oggetti vanno nel suo inventario, o cadono ai suoi piedi se è pieno                                                                                                                                                                                                                                                                         |
| `workers`                                                                                                     | no                    | intero                            | `1`         | Il numero massimo di lavoratori contemporaneamente sull'ordine                                                                                                                                                                                                                                                                                                                                                                              |
| `priority`                                                                                                    | no                    | intero                            | `0`         | Un lavoratore inattivo prende per primo l'ordine aperto con la priorità più alta, poi il più vicino                                                                                                                                                                                                                                                                                                                                         |
| `takers`                                                                                                      | sì                    | elenco                            |             | Chi può svolgerlo: il nome di una variante, `team:<team>` per qualsiasi membro di una squadra dello scoreboard, o `tag:<tag>` per qualsiasi entità con quel tag                                                                                                                                                                                                                                                                             |
| `sign`                                                                                                        | no                    | stringa                           | nessuno     | La parola sulla prima riga di un cartello che apre l'ordine, confrontata senza distinguere maiuscole e minuscole                                                                                                                                                                                                                                                                                                                            |
| `speed`                                                                                                       | no                    | numero                            | `1`         | Moltiplica la velocità di scavo del lavoratore. `2` scava due volte più in fretta di un giocatore con lo stesso strumento                                                                                                                                                                                                                                                                                                                   |
| `claims`                                                                                                      | no                    | `ignore` o `owner`                | `ignore`    | `owner` fa sì che i lavoratori saltino ogni blocco o cassa che il giocatore che ha aperto l'ordine non può rompere: dentro un claim di cui quel giocatore non è membro, o dove una regola `break` di una zona rifiuta il blocco. Un claim il cui apritore è offline conta come chiuso, e un ordine aperto da un appezzamento di villaggio non ha apritore, quindi salta ogni blocco reclamato. `ignore` funziona ovunque ci siano i blocchi |
| `advancement`                                                                                                 | no                    | nome di progresso                 | nessuno     | Un giocatore apre l'ordine (cartello, strumento o cassa di scorte) solo quando ha questo progresso                                                                                                                                                                                                                                                                                                                                          |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | no                    | come in un vincolo di ricetta     | nessuno     | La posizione che il giocatore che apre deve avere, controllata come per il vincolo di una ricetta                                                                                                                                                                                                                                                                                                                                           |
| `gate`                                                                                                        | no                    | chiave di varco                   | nessuno     | Il giocatore che apre deve aver sbloccato questo varco                                                                                                                                                                                                                                                                                                                                                                                      |
| `data`                                                                                                        | no                    | controlli sui dati                | nessuno     | Dati del giocatore che il giocatore che apre deve soddisfare, scritti come il `data` di un varco di spawn                                                                                                                                                                                                                                                                                                                                   |
| `seasons` e `dimensions`                                                                                      | no                    | elenchi                           | nessuno     | L'ordine si apre solo in queste stagioni e in queste dimensioni                                                                                                                                                                                                                                                                                                                                                                             |
| `tool`                                                                                                        | no                    | tipo di strumento                 | nessuno     | Il tipo di strumento, come `pickaxe`, `axe`, `shovel` o `hoe`, che assegna questo ordine a un lavoratore con il clic destro. Un lavoratore il cui strumento non può raccogliere un blocco torna al baule a prenderne uno di questo tipo                                                                                                                                                                                                     |

**Come lavora un lavoratore.** Una variante indicata da un esecutore, o ogni variante quando un qualsiasi esecutore è una squadra o un tag, cerca lavoro una volta al secondo mentre è inattiva. Prende il miglior ordine aperto il cui baule è entro la sua area più 32 blocchi, lo tiene con un contratto che scade quando smette di lavorare, e mantiene il contratto attraverso un salvataggio e un ricaricamento. Scavare richiede il tempo che richiederebbe a un giocatore che tiene lo strumento del lavoratore, Efficienza inclusa, e Fortuna conta per i drop; Tocco di velluto no. Ciò che scava finisce nei suoi oggetti `storage` quando la variante li ha, altrimenti nella mano secondaria, mai a terra. Quando non può portare altro, cammina fino al baule e mette tutto dentro. Ogni blocco usura lo strumento, e un lavoratore il cui strumento si rompe torna al baule a prenderne un altro dello stesso tipo, oppure riposa per un minuto se non ce n'è. Un lavoratore lascia cadere lo strumento e ciò che ha in mano quando muore, e la sua archiviazione si spande una volta, come fa sempre l'archiviazione. `mobGriefing` non lo ferma, dato che è stato un giocatore a chiedere il lavoro.

**Chi lavora per chi.** Quando il giocatore che apre un ordine è in una squadra dello scoreboard, solo i lavoratori di quella squadra lo prendono. Altrimenti l'ordine appartiene a quel giocatore, e un lavoratore appartiene al primo giocatore che gli dà un lavoro, con uno strumento, con `hire` o prendendo l'ordine di quel giocatore; da quel momento lavora solo per gli ordini di quel giocatore. Un lavoratore libero assunto o a cui viene dato uno strumento da un giocatore in una squadra entra in quella squadra.

**Spawn al baule.** Un ordine che non ha avuto alcun lavoratore per dieci secondi genera uno dei suoi esecutori di variante accanto al suo baule, fino a `spawnCap` per quell'ordine. Il lavoratore generato appartiene alla squadra o al giocatore dell'ordine.

## Esposizioni

*creature e pericoli*

`<namespace>/exposures/*.json`

Il percorso del file è il nome del pericolo, e il suo messaggio di morte viene dalla chiave lang `death.attack.rdpl.<file name>`.

Un pericolo definito dal pack: blocchi, oggetti, dimensioni, biomi, strutture, regioni di grotte, altezze e stagioni indicati espongono i giocatori che stanno vicino a quei blocchi, portano con sé quegli oggetti o si trovano in quelle dimensioni, a livelli diversi, e ogni livello applica effetti e danni periodici. Un pericolo può anche essere contratto da mob e giocatori vicini, o cadere con la pioggia ([Contagio e meteo](#contagio-e-meteo)). Un file definisce un solo pericolo; più file funzionano in parallelo. I valori predefiniti di ogni chiave sono i numeri usati dalla radiazione di Immersive World.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` e l'`onEnter` di ogni livello accettano anche la forma a oggetto, mostrata qui con entrambe:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Chiave                | Obbligatorio     | Valore                                        | Predefinito          | Cosa fa                                                                                                                                                                                                                                                                                                                                                     |
| --------------------- | ---------------- | --------------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | uno degli undici | elenco di `block` o `block=level`             |                      | Blocchi che espongono un giocatore che sta vicino a loro. Senza livello vale 1                                                                                                                                                                                                                                                                              |
| `items`               | uno degli undici | elenco di `item` o `item=level`               |                      | Oggetti che espongono un giocatore che li porta con sé o li indossa nell'inventario, nella mano secondaria, negli slot dell'armatura e negli slot di Baubles. Un nome può essere anche `#ore`, `*` o una qualsiasi forma che il nome di un oggetto assume altrove                                                                                           |
| `dimensions`          | uno degli undici | elenco di `dim` o `dim=level`                 |                      | Id di dimensione o `namespace:name` di un file dimensione del pack che espongono qualsiasi giocatore al loro interno                                                                                                                                                                                                                                        |
| `biomes`              | uno degli undici | elenco di `biome` o `biome=level`             |                      | Biomi che espongono qualsiasi giocatore che si trovi al loro interno. `#` indica un tipo BiomeDictionary                                                                                                                                                                                                                                                    |
| `environments`        | uno degli undici | elenco di `environment` o `environment=level` |                      | Ambienti che espongono qualsiasi giocatore nella dimensione finché sono attivi, con il nome che dà loro il file della dimensione. Conta anche `default`. Senza livello vale 1                                                                                                                                                                               |
| `structures`          | uno degli undici | elenco di `structure` o `structure=level`     |                      | Strutture che espongono un giocatore al loro interno. Una struttura del pack conta entro `range` blocchi                                                                                                                                                                                                                                                    |
| `caveRegions`         | uno degli undici | elenco di `region` o `region=level`           |                      | Regioni di grotte che espongono un giocatore al loro interno. Un nome senza namespace usa quello di questo file                                                                                                                                                                                                                                             |
| `heights`             | uno degli undici | elenco di `from:to=level`                     |                      | Fasce di Y che espongono un giocatore al loro interno. Lascia vuoto un lato per non porre limiti                                                                                                                                                                                                                                                            |
| `seasons`             | uno degli undici | elenco di `season` o `season=level`           |                      | Stagioni del ciclo stagionale di una dimensione del pack che espongono qualsiasi giocatore finché sono in vigore, con il nome che dà loro `seasons.order` della dimensione. Senza livello vale 1. Una dimensione senza stagioni non corrisponde mai                                                                                                         |
| `seasonDimension`     | no               | id di dimensione o `namespace:name`           | quella del giocatore | La dimensione il cui ciclo delle stagioni legge `seasons`. Ometterlo per leggere la dimensione in cui si trova il giocatore                                                                                                                                                                                                                                 |
| `levels`              | sì               | elenco di livelli                             |                      | La scala di gravità, la prima voce è il livello 1. Il giocatore riceve il livello più alto raggiunto da una qualsiasi fonte                                                                                                                                                                                                                                 |
| `immunity`            | no               | nome della pozione                            | nessuno              | Un effetto il cui portatore non è esposto affatto                                                                                                                                                                                                                                                                                                           |
| `immuneItems`         | no               | elenco di nomi di oggetti                     | nessuno              | Un'entità che indossa o tiene uno qualsiasi di questi oggetti (slot dell'armatura, entrambe le mani e slot di Baubles) non è esposta affatto, come con `immunity`. Un nome può essere anche `#ore` o `*`. Indica un pezzo per ogni parte dell'equipaggiamento; basta un solo pezzo. Un nome di oggetto sconosciuto viene registrato come errore e ignorato. |
| `immuneTeams`         | no               | elenco di nomi di squadra dello scoreboard    | nessuno              | I membri di queste squadre (file delle squadre del pacchetto o `/scoreboard teams`) non sono esposti. Un nome di squadra sconosciuto non corrisponde mai.                                                                                                                                                                                                   |
| `onClear`             | no               | id di funzione o oggetto                      | nessuno              | Viene eseguita come giocatore quando il suo livello scende a 0, anche passando in creativa. Accetta un id di funzione o la forma a oggetto mostrata sopra questa tabella, vedi Script in qualsiasi definizione nel capitolo Controllo.                                                                                                                      |
| `scanInterval`        | no               | tick                                          | `20`                 | Ogni quanto vengono controllati i dintorni e l'inventario                                                                                                                                                                                                                                                                                                   |
| `range`               | no               | blocchi                                       | `10`                 | Fin dove arriva l'esposizione di un blocco, a forma di sfera                                                                                                                                                                                                                                                                                                |
| `sourcesForNextLevel` | no               | intero                                        | `0`                  | Questo numero di fonti vicine dello stesso livello lo fa salire di un livello. `0` disattiva la funzione                                                                                                                                                                                                                                                    |
| `skipsCreative`       | no               | booleano                                      | `true`               | `true`: i giocatori in creativa e in spettatore vengono lasciati in pace. `false`: vengono colpiti anche loro                                                                                                                                                                                                                                               |

### Livelli

*esposizioni*

Ogni livello:

| Chiave           | Obbligatorio | Valore                   | Predefinito | Cosa fa                                                                                                                                                                                                                                           |
| ---------------- | ------------ | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | sì           | nome della pozione       |             | L'effetto che segna il livello sul giocatore. La sua presenza determina il danno, quindi dovrebbe essere uno definito dal pack per questo scopo                                                                                                   |
| `damage`         | no           | mezzi cuori              | `0`         | Danno inflitto ogni `damageInterval` tick finché il livello è attivo. Ignora l'armatura                                                                                                                                                           |
| `damageInterval` | no           | tick                     | `160`       | Ogni quanto arriva quel danno                                                                                                                                                                                                                     |
| `effects`        | no           | elenco di effetti        | nessuno     | Effetti aggiuntivi applicati insieme, nella stessa forma dei tipi di pozione. Senza `duration` seguono la finestra di scansione                                                                                                                   |
| `onEnter`        | no           | id di funzione o oggetto | nessuno     | Viene eseguita come giocatore ogni volta che il livello cambia in questo livello, in salita o in discesa. Accetta un id di funzione o la forma a oggetto mostrata sotto Esposizioni, vedi Script in qualsiasi definizione nel capitolo Controllo. |

Il primo controllo dopo che un giocatore entra non mostra alcuna carta: un giocatore trovato al livello 0 viene lasciato in pace, quindi `onClear` non viene eseguito, e uno trovato sopra 0 esegue l'`onEnter` di quel livello.

L'immunità ha tre forme, e ognuna di esse lascia il portatore non esposto: la pozione `immunity`, uno degli `immuneItems` indossati o tenuti in mano, oppure l'appartenenza a uno dei `immuneTeams`. Un cambio di livello esegue l'`onEnter` del nuovo livello (un id di funzione o la forma a oggetto), o `onClear` quando il livello scende a 0. Le funzioni vengono eseguite con livello di permesso 2 e @s è il giocatore, dopo che è stato applicato l'effetto marcatore del livello. Il primo controllo dopo l'accesso imposta il livello iniziale senza attivarsi, quindi un giocatore che entra già esposto non esegue nulla finché il livello non cambia, e il respawn mantiene il livello. Lo stesso cambio attiva anche il trigger di carta `exposure_level`.

Gli effetti del livello durano poco oltre la scansione successiva, quindi allontanandosi si esauriscono da soli. La morte per danno da esposizione legge il suo messaggio da `death.attack.rdpl.<file name>`, che forniscono i file lang del pack.

Una fonte che vale ai piedi del giocatore viene controllata a ogni scansione, quindi cessa nel momento in cui il giocatore la lascia.

### Contagio e meteo

*esposizioni*

Altre due fonti, scritte nello stesso file. Portatori ed esposti trasmettono il pericolo ai soggetti vicini che possono contrarlo, e pioggia o temporale espongono i giocatori su cui cadono.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Chiave              | Obbligatorio     | Valore                              | Predefinito        | Cosa fa                                                                                                                                  |
| ------------------- | ---------------- | ----------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | uno degli undici | elenco di `entity` o `entity=level` |                    | Mob, o `minecraft:player`, che trasmettono sempre il pericolo a quel livello. Senza livello vale 1                                       |
| `contagious`        | no               | booleano                            | `false`            | `true`: chiunque sia esposto trasmette il pericolo al livello che ha. `false`: non si diffonde                                           |
| `catchers`          | no               | elenco di nomi di entità            | `minecraft:player` | Chi può contrarlo. Un mob lo contrae solo da portatori ed esposti, mai da blocchi, oggetti o meteo                                       |
| `contagionRange`    | no               | blocchi                             | `4`                | Fin dove arriva un portatore o un esposto, a forma di sfera                                                                              |
| `contagionChance`   | no               | da `0` a `1`                        | `0.1`              | La probabilità, a ogni scansione del portatore o dell'esposto, che ogni soggetto a portata lo contragga                                  |
| `contagionDuration` | no               | tick                                | `1200`             | Per quanto tempo un pericolo contratto mantiene il livello preso. Contrarlo di nuovo fa ripartire il conteggio                           |
| `weather`           | uno degli undici | elenco di `kind` o `kind=level`     |                    | `rain` espone un giocatore su cui cade la pioggia: cielo aperto sopra di lui in un bioma dove piove. `thunder` vale durante un temporale |
| `weatherDimensions` | no               | elenco di `dim`                     | ogni dimensione    | Id di dimensione o `namespace:name` di un file dimensione del pack in cui il meteo espone                                                |
| `inDimensions`      | no               | elenco di `dim`                     | ogni dimensione    | Id di dimensione o `namespace:name` di un file dimensione del pack. Se impostato, il file espone i giocatori solo in queste dimensioni   |

Un pericolo contratto conta come una fonte in più nella scansione, vince il livello più alto come per ogni altra, e anche `immunity` protegge da esso. Nulla si diffonde se `contagionRange` e `contagionChance` non sono sopra `0` e il file non nomina `carriers` o imposta `contagious`, e i mob vengono controllati solo quando almeno un file lo prevede.

---

[Indice](../../HOWTO.md#italiano) · [← Precedente](05-creatures-and-hazards-1.md) · [Successivo →](06-the-world-1.md)
