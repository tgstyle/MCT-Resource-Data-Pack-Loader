[Indice](../../HOWTO.md#italiano) · [← Precedente](08-game-modes.md) · [Successivo →](09-control-2.md)

# Controllo

## Scripting

Uno script viene eseguito quando un JSON del pack ne indica uno, con `scriptFile` (un file `.js` nel pack) o `script` (JavaScript scritto in linea nel JSON). Un file `.js` che nessun JSON indica non viene mai eseguito. Gli script sono JavaScript a un livello di circa ES6. RDPL li esegue con il motore Rhino integrato nella mod, come codice interpretato. Le sezioni qui sotto partono da un percorso guidato di uno script funzionante, poi danno il riferimento: gli eventi, l'oggetto `rdpl`, i valori che uno script riceve, quale JavaScript funziona e dove vanno gli errori.

### Attivare gli script

Un pack che ha un file `scripts/events/*.json` con una voce valida esegue i suoi script appena il pack si carica, e `/rdplserver reload` li carica di nuovo. Nessun file di configurazione del gioco spegne gli script di evento, gli script degli oggetti o `rdpl`, e il log non contiene nessuna riga che dica che uno script è stato saltato perché gli script sono spenti o non consentiti.

Gli script di registro fanno eccezione. Girano mentre il gioco si carica, quindi richiedono che la categoria `content` abbia `load` attivo (il valore predefinito) e `vanillaClients` disattivo (il valore predefinito). Con una delle due cose cambiata, gli script di registro non girano mai e nessuna riga lo dice. Con `load` attivo e `vanillaClients` disattivo, una voce il cui registro non è fornito da nessuna mod viene registrata nel log come `no mod provides the registry '<name>', ignoring it`.

Uno script installato che non fa nulla non viene mai spento: controlla invece il JSON del pack e il log (vedi [Dove vanno gli errori](#dove-vanno-gli-errori)).

### Il tuo primo script

Questo pack riferisce cosa conteneva una cassa. Quando un giocatore rompe una cassa, la barra delle azioni mostra quanti lingotti d'oro c'erano dentro. Il pack è uno zip in `rdploader/`, con questa struttura:

```
ShrineScripts.zip
  pack.mcmeta
  assets/shrine/scripts/events/break_chest.json
  assets/shrine/scripts/chest_broken.js
```

`pack.mcmeta` è quello usuale:

```json
{
  "pack": {
    "pack_format": 3,
    "description": "My first script"
  }
}
```

`assets/shrine/scripts/events/break_chest.json` dà il nome all'evento, lo filtra alle casse e punta al file dello script:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`assets/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Lo script riceve `pos` (la posizione del blocco rotto) e `rdpl` perché `block_break` li consegna, come elenca la tabella dei tipi di evento. `rdpl.world.scanAt` conta i lingotti d'oro nel contenitore in quella posizione, e `rdpl.actionbar` mostra il testo al giocatore che ha rotto il blocco.

Per provarlo:

1. Metti lo zip in `rdploader/` e avvia un mondo, oppure esegui `/rdplserver reload` in un mondo già in funzione.
2. Piazza una cassa, mettici qualche lingotto d'oro e rompila.
3. La barra delle azioni mostra `Chest held 3 gold ingots, item handler: true`, con il tuo conteggio.

Se non succede nulla, apri `logs/rdpl.log` nella cartella del gioco. Una voce con un errore di battitura in una chiave, un evento sconosciuto o un `scriptFile` che non inizia con `scripts/` e non finisce con `.js` viene registrata lì con il nome del file, e la voce viene saltata. Uno script che fallisce viene registrato come `Script shrine:scripts/chest_broken.js failed: ...` con il numero di riga.

### Altri esempi

Tutti questi esempi sono nel pack RDPLExampleScripts, sotto `assets/shrine/`, tranne gli ultimi due.

Un `script` in linea tiene uno script breve nel JSON, senza un file `.js`. Conta il valore finale dello script: se termina con il testo `'cancel'`, annulla l'evento. Questa voce respinge un colpo a una pecora quando il giocatore tiene un bastone, e mette il bastone in cooldown per due secondi:

```json
{
  "event": "entity_hurt",
  "filter": { "entity": "minecraft:sheep", "item": "minecraft:stick" },
  "script": "rdpl.cooldown('minecraft:stick', 40); rdpl.actionbar('Sheep are sacred at the shrine'); 'cancel';"
}
```

Ogni esecuzione parte con variabili nuove, quindi uno script che deve ricordare qualcosa lo salva con `rdpl.data()`. `scripts/login.js`, eseguito da una voce `player_login`, conta le visite di un giocatore:

```json
{
  "event": "player_login",
  "scriptFile": "scripts/login.js"
}
```

```js
rdpl.runCommand("scoreboard objectives add shrine dummy");
var seen = rdpl.data(rdpl.player);
var visits = (seen.has("visits") ? seen.get("visits") : 0) + 1;
seen.set("visits", visits);
rdpl.actionbar("Shrine pack: visit " + visits + (rdpl.hasStage("shrine_blessed") ? ", blessed" : ", not blessed"));
```

`rdpl.memory()` è l'altro posto dove tenere qualcosa tra un'esecuzione e l'altra, e l'unico in cui gli script condividono dati. Restituisce una mappa unica per tutto il server che ogni script legge e scrive con `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` e `keys()`. A differenza di `rdpl.data()`, conserva qualsiasi valore così com'è, anche una funzione: uno script può quindi memorizzare una funzione di supporto e un altro richiamarla. Non viene mai salvata: `/rdplserver reload` e l'arresto del server la svuotano, quindi uno script che trova una chiave mancante la imposta di nuovo.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName()));
```

Un pack che vuole soltanto consegnare degli oggetti a un giocatore che entra non ha bisogno di una voce di evento. Un file in `starting_items/` consegna i suoi oggetti a un giocatore quando accede:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Chiave  | Tipo     | Predefinito | Significato                                                                                                                                   |
| ------- | -------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `items` | elenco   | nessuno     | Le pile da consegnare. Ogni voce ha un `item` (come `minecraft:bread`, con un meta o NBT come altrove) e un `count` da 1 in su, predefinito 1 |
| `once`  | booleano | `true`      | `true`: ogni giocatore riceve gli oggetti al primo accesso dopo la comparsa del file, e mai più. `false`: ogni accesso li dà                  |

Lo stato di `once` viene memorizzato per ogni giocatore, in base al nome del pack e del file: un file aggiunto più tardi consegna i suoi oggetti anche ai giocatori che sono già entrati. Ciò che non entra nell'inventario cade ai piedi del giocatore. Una voce senza `item` o con un `item` sconosciuto viene registrata nel log con il nome del file e la voce, e saltata.

`rdpl.schedule` esegue una funzione più tardi. `scripts/altar_placed.js` viene eseguito quando un giocatore piazza un blocco d'oro nell'overworld, legge e scrive i dati del mondo, i dati del giocatore e quelli di una squadra, fa comparire una pecora e mostra un secondo messaggio sulla barra delle azioni cinque secondi dopo:

```json
{
  "event": "block_place",
  "filter": { "dimension": "overworld", "block": "minecraft:gold_block" },
  "scriptFile": "scripts/altar_placed.js"
}
```

```js
if (rdpl.player) {
  var store = rdpl.data();
  var altars = (store.has("altars") ? store.get("altars") : 0) + 1;
  store.set("altars", altars);
  rdpl.data(rdpl.player).set("last_altar", pos.getX() + "," + pos.getY() + "," + pos.getZ());
  rdpl.teamData("shrine").set("founded", true);
  rdpl.addStage("shrine_builder");
  rdpl.world.summon("minecraft:sheep", pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, "{Color:11b}");
  rdpl.world.placeStructure("minecraft:igloo/igloo_top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Uno script `loot_drop` cambia ciò che un mob fa cadere tramite `drops`. Questo toglie la carne marcia dai drop di uno zombie e aggiunge uno smeraldo:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (String(drops.stack(i).getItem().getRegistryName()) === "minecraft:rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Il ciclo conta alla rovescia, così che rimuovere una pila non sposti quelle che devono ancora essere controllate.

Uno script `loot_roll` agisce sul risultato di qualsiasi loot table, non solo su quella di un mob. Questo script aggiunge uno smeraldo a ogni tiro della tabella dei bauli di un pacchetto:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "script": "drops.add('minecraft:emerald', 1);"
}
```

Uno script di registro aggiunge un oggetto mentre il gioco si carica. La sua voce sta in `scripts/registries/`, non in `scripts/events/`:

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("shrine:script_food", new Food(4, 0.3, false));
```

Il nome deve stare nel namespace del pack, qui `shrine`. L'oggetto ha ancora bisogno di un modello, di una texture e di voci lang per apparire bene nel gioco.

### Quale JavaScript funziona

Il motore è Rhino, impostato al livello di linguaggio ES6 e in modalità interpretata. Funzionano questi:

- `var`, `let` e `const`, con `let` e `const` limitati al loro blocco
- funzioni freccia, parametri predefiniti, e spread e rest `...`
- template literal, come `` `Visit ${visits}` ``
- destrutturazione di array e oggetti, nelle dichiarazioni e nei parametri
- `for...of`, generatori con `function*` e `Symbol`
- `Map`, `Set`, `WeakMap` e `WeakSet`
- `JSON.parse` e `JSON.stringify`, e `Math`, incluso l'operatore `**`
- `??`, `??=` e `?.`
- metodi di stringa come `includes`, `startsWith`, `repeat` e `at`, metodi di array come `includes`, `at` e `flatMap`, e `Object.assign` e `Object.fromEntries`

Non funzionano questi:

- `class`. È una parola riservata che il parser rifiuta, quindi uno script che la usa non si compila. Usa invece una funzione e un oggetto.
- `async` e `await`, e `import` ed `export`.
- `Packages` in qualsiasi script. Usa `java(className)` al suo posto (vedi [Cosa raggiunge uno script](#cosa-raggiunge-uno-script)).
- Nomi di browser e Node come `console`, `setTimeout` e `require`. Uno script non li riceve. Usa `rdpl.schedule` per attendere, e il log per segnalare.

Ogni esecuzione parte con un insieme nuovo di variabili: una `var` impostata in un'esecuzione sparisce in quella successiva. Conserva ciò che deve durare in `rdpl.data()`. Un'esecuzione si ferma dopo circa 50 ms (vedi [Limiti](#limiti)), e una pila di chiamate più profonda di 200 livelli fallisce.

### I valori che uno script riceve

Ogni evento consegna a uno script i propri valori (vedi la tabella dei tipi di evento). Sono gli oggetti del gioco stesso, quindi uno script chiama i nomi dei metodi MCP di 1.12.2, come `pos.getX()` e `player.getName()`. RDPL associa i nomi leggibili ai membri offuscati del gioco; un metodo che la tabella sotto non elenca è utilizzabile quando ha un nome MCP leggibile. Un metodo che richiede come argomento un tipo di gioco, come un `DamageSource`, non può essere chiamato da uno script di evento, perché uno script non può costruirlo.

```js
var below = pos.down();
var id = String(state.getBlock().getRegistryName());
if (id === "minecraft:gold_block" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (una posizione di blocco):

| Membro                                   | Cosa restituisce                     |
| ---------------------------------------- | ------------------------------------ |
| `getX()`, `getY()`, `getZ()`             | Le coordinate, come numeri           |
| `up()`, `down()`                         | La posizione un blocco sopra o sotto |
| `north()`, `south()`, `east()`, `west()` | La posizione un blocco di lato       |
| `add(x, y, z)`                           | La posizione spostata di tanto       |

`state` (uno stato di blocco):

| Membro                         | Cosa restituisce                             |
| ------------------------------ | -------------------------------------------- |
| `getBlock()`                   | Il blocco                                    |
| `getBlock().getRegistryName()` | L'id del blocco, come `minecraft:gold_block` |
| `getMaterial()`                | Il materiale del blocco                      |
| `isFullCube()`                 | Vero per un cubo pieno                       |

`entity` e `player` (un giocatore è un'entità con altro):

| Membro                                       | Cosa restituisce                                           |
| -------------------------------------------- | ---------------------------------------------------------- |
| `getName()`                                  | Il nome; il nome di un giocatore, o del mob                |
| `getEntityId()`, `getUniqueID()`             | L'id numerico, e l'UUID (chiama `toString()` su di esso)   |
| `getPosition()`                              | La posizione di blocco in cui si trova                     |
| `posX`, `posY`, `posZ`                       | La sua posizione esatta, come campi                        |
| `isDead`                                     | Vero quando è stata rimossa                                |
| `isBurning()`, `isSneaking()`, `isInWater()` | Vero mentre è in fiamme, si accovaccia o è in acqua        |
| `getHealth()`, `getMaxHealth()`              | Salute di un'entità viva, di un mob o di un giocatore      |
| `setHealth(value)`                           | Imposta la salute di un'entità viva                        |
| `getHeldItemMainhand()`                      | La pila nella mano principale                              |
| `getEntityWorld()`                           | Il mondo in cui si trova                                   |
| `getDisplayName()` (giocatore)               | Il nome come viene mostrato in chat                        |
| `getFoodStats().getFoodLevel()` (giocatore)  | Il livello di fame del giocatore                           |
| `isCreative()` (giocatore)                   | Vero in modalità creativa                                  |
| `addExperienceLevel(n)` (giocatore)          | Dà al giocatore n livelli di esperienza                    |
| `getTags()` (giocatore)                      | I tag del giocatore, inclusi quelli che `addStage` imposta |

Una pila di oggetti, come `player.getHeldItemMainhand()` o `drops.stack(0)`, ha questi metodi: `getCount()` dice quanti oggetti contiene, `isEmpty()` è vero per una pila vuota, `getItem().getRegistryName()` restituisce l'id dell'oggetto, e `getDisplayName()` restituisce il suo nome.

Valori semplici:

| Nome         | Negli eventi                                          | Cos'è                                                                                                                                                               |
| ------------ | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`                            | L'entità che ha inflitto il danno, o `null` per caduta, fuoco e simili. Controllala per `null` prima dell'uso                                                       |
| `damageType` | `entity_hurt`, `loot_drop`                            | Testo, come `player`, `mob`, `fall`, `lava` o `drown`                                                                                                               |
| `amount`     | `entity_hurt`                                         | Il danno, come numero                                                                                                                                               |
| `from`, `to` | `dimension_change`, `entity_travel`, `portway_travel` | Numeri di dimensione, `0` per l'overworld, `-1` per il Nether, `1` per l'End. Per `portway_travel` sono gli id dei blocchi portway, e `from` è vuoto per un oggetto |
| `from`, `to` | `entity_phase`                                        | Numeri di fase, `0` per la base e `1` per la prima fase                                                                                                             |
| `tick`       | `server_tick`, `entity_tick`                          | Il tempo del mondo: quello dell'overworld per `server_tick`                                                                                                         |
| `event`      | `mod_event`                                           | L'oggetto evento della classe indicata in `class`; i suoi metodi leggibili funzionano                                                                               |
| `drops`      | `loot_drop`, `loot_roll`, `block_break`               | La lista dei drop, vedi sotto la tabella dei tipi di evento                                                                                                         |
| `hurt`       | `entity_hurt`                                         | L'oggetto del danno, vedi sotto la tabella dei tipi di evento                                                                                                       |
| `swept`      | `map_reset`                                           | Il numero di entità rimosse dal reset                                                                                                                               |
| `gate`       | `gate_open`, `gate_unlock`, `gate_refused`            | La chiave del cancello                                                                                                                                              |
| `portal`     | `portal_lit`, `portal_travel`                         | L'id del blocco portale                                                                                                                                             |
| `portway`    | `portway_activate`, `portway_travel`                  | L'id del blocco portway                                                                                                                                             |
| `network`    | `portway_activate`, `portway_travel`                  | La rete del portway                                                                                                                                                 |
| `container`  | `container_open`                                      | L'id del blocco contenitore                                                                                                                                         |
| `board`      | `board_move`, `board_end`                             | Il nome della scacchiera, come l'ha impostato `game board start`                                                                                                    |
| `game`       | `board_move`, `board_end`                             | Il nome del file di gioco, come `chess`                                                                                                                             |
| `side`       | `board_move`                                          | Il nome del lato che si è mosso                                                                                                                                     |
| `piece`      | `board_move`                                          | Il nome del pezzo che si è mosso                                                                                                                                    |
| `winner`     | `board_end`                                           | Il nome del lato vincente, oppure `draw`                                                                                                                            |
| `reason`     | `board_end`                                           | Come è finita la partita, come `checkmate`, `resign` o `time`                                                                                                       |
| `card`       | `card_show`                                           | La chiave della regola della carta                                                                                                                                  |
| `facing`     | `block_interact`, script di oggetti                   | La faccia come testo: `down`, `up`, `north`, `south`, `west` o `east`                                                                                               |
| `table`      | `loot_roll`                                           | L'id della loot table del tiro, come `minecraft:chests/simple_dungeon`                                                                                              |
| `targetType` | `loot_roll`                                           | A cosa serve la tabella: `chest`, `block`, `entity`, `fishing` o `other`, ricavato dall'inizio del suo percorso                                                     |
| `dimension`  | `entity_tick`                                         | Il numero di dimensione in cui si trova l'entità, `0` per l'overworld                                                                                               |
| `shooter`    | `projectile_hit`                                      | L'entità che ha sparato il proiettile, oppure `null` quando non ne ha                                                                                               |
| `target`     | `projectile_hit`                                      | L'entità colpita dal proiettile, oppure `null` quando ha colpito un blocco                                                                                          |
| `hit`        | `projectile_hit`                                      | `"entity"` oppure `"block"`, ciò che ha colpito il proiettile                                                                                                       |

`rdpl.level` è il mondo del server. `rdpl.level.getBlockState(pos)` restituisce uno stato di blocco, `rdpl.level.getTotalWorldTime()` restituisce il tempo del mondo, e `rdpl.level.getMoonPhase()` restituisce la fase lunare da 0 a 7, `0` la luna piena e `4` la luna nuova, gli stessi numeri che `moonPhases` usa nelle condizioni di spawn.

### Dove vanno gli errori

Ogni messaggio di script va in `logs/rdpl.log` nella cartella del gioco. Uno script che fallisce non fa mai crashare il gioco e non ferma gli altri script. I nomi nelle righe sono `<namespace>:<path>` per un file, come `shrine:scripts/chest_broken.js`, e `<entry file id>#<number>` per uno script in linea.

| Caso                                            | Riga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| File indicato ma mancante                       | `Script <name> not found`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Errore di compilazione (un refuso, `class`)     | `Script <name> did not compile: <message>`, e lo script viene saltato fino al prossimo ricaricamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Errore di esecuzione                            | `Script <name> failed: <message>`, poi lo stack dello script con i numeri di riga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Oltre il limite di tempo                        | `Script <name> took longer than 50 ms, stopped`, con 50 ms a meno che `timeLimitMs` non indichi altro, e 5 ms per uno script client                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Spento                                          | `Script <name> (<side> side) is turned off until the next reload after <n> failures in a row; entry <id>; last error: <text>`, scritto quando uno script fallisce o supera il tempo limite tre volte di seguito. Una corsa pulita riparte il conteggio. `<side>` è `server` o `client`. Sul server, l'impostazione `disableOnError` stabilisce quali tipi lo fanno: vuota significa tutti i tipi tranne `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. Uno script client si spegne sempre, e il fatto viene solo registrato |
| Classe Java mancante                            | `Script <name> failed: The class <name> was not found`, quando `java(className)` nomina una classe che non esiste                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Classe non utilizzabile su questo lato          | `Script <name> failed: The class <name> cannot be used on this side, it needs <class>, which is not here`, quando la classe nomina un'altra classe che un server dedicato non ha, come il codice solo client                                                                                                                                                                                                                                                                                                                                                                 |
| Non è un'interfaccia                            | `Script <name> failed: rdpl.implement: <interface> is not an interface`, quando `rdpl.implement` nomina una classe che non è un'interfaccia                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Interfaccia mancante                            | `Script <name> failed: rdpl.implement: the interface <interface> was not found`, quando `rdpl.implement` nomina una classe che non esiste                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Metodo implementato senza funzione              | `Script <name>: the implemented method <interface>.<method> has no function in the table, so it returns <zero value>`, quando una chiamata raggiunge un metodo che la tabella non ha e l'interfaccia non ha un default per esso                                                                                                                                                                                                                                                                                                                                              |
| Metodo implementato fuori dal thread del server | `Script <name>: the implemented method <interface>.<method> was called off the server thread, so it did not run`, e la chiamata restituisce il valore zero                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Metodo implementato con tipo errato             | `Script <name>: the implemented method <interface>.<method> returned a value that is not a <type>: <message>`, e la chiamata restituisce il valore zero                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Una funzione programmata fallisce               | `Script scheduled function of <name> took longer than 50 ms, stopped`, oppure `Script scheduled function of <name> failed: <message>`                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Troppe funzioni programmate                     | `Script scheduler: too many scheduled script functions, dropped`, registrato una sola volta. Dopo, `rdpl.schedule` scarta le funzioni successive senza riga nel log, finché la coda non si svuota                                                                                                                                                                                                                                                                                                                                                                            |
| Uno script ha troppe funzioni programmate       | `Script scheduler: <name> has <N> scheduled functions waiting, dropped one`, registrato una volta per script finché la coda non si svuota. `N` è `maxScheduledPerScript`, e le successive vengono scartate senza riga nel log                                                                                                                                                                                                                                                                                                                                                |
| Oltre il budget del tick                        | `Scripts used the <N> ms budget of this tick, the rest wait for the next tick`, registrato una volta per tick. `N` è `tickBudgetMs`. Un'esecuzione di script che partirebbe dopo quel punto viene saltata fino al tick successivo, e le funzioni programmate scadute restano in coda ad aspettare                                                                                                                                                                                                                                                                            |
| Oltre `errorLogLimit`                           | `Script <name> has logged <N> errors, its later errors are not logged until the next reload`, una volta per script, al primo errore dopo `N`. `N` è `errorLogLimit`                                                                                                                                                                                                                                                                                                                                                                                                          |
| Uno script `when` fallisce o va in timeout      | `Entry <id> is held back: its when script <name> failed` per le regole di ricetta, o `The when script <name> failed, so the entry it gates is held back` per carte, zone ed eventi. La voce viene saltata e il resto del pacchetto continua a girare                                                                                                                                                                                                                                                                                                                         |
| La voce non si carica                           | `<file id>: <reason>, ignoring it`, con i motivi elencati sotto le tabelle di eventi e di registro                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Uno script che non si è compilato resta in errore fino a `/rdplserver reload`; correggi il file e ricarica. `Packages` in uno script non è un rifiuto: il nome semplicemente non esiste, e il log dice `Script <name> failed:` con un errore di riferimento su di esso.

### Eventi di script

`<namespace>/scripts/events/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file è una voce: l'evento da ascoltare, un filtro facoltativo, e lo script da eseguire quando scatta l'evento.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
}
```

```json
{
  "event": "raid_wave",
  "filter": { "raid": "mypack:night_raid" },
  "script": "rdpl.runCommand('say Wave ' + wave + ' of ' + waves + ' is coming');"
}
```

```json
{
  "event": "board_end",
  "filter": { "game": "chess" },
  "script": "rdpl.runCommand('say ' + board + ' ended, ' + winner + ' won');"
}
```

```json
{
  "event": "item_use",
  "filter": { "item": "minecraft:clock" },
  "when": { "advancement": "mypack:timekeeper", "dimension": "minecraft:overworld" },
  "runs": "mypack:clock/tell_time",
  "cancel": true,
  "deny": "You do not know how to read this yet"
}
```

| Chiave       | Obbligatorio     | Valore             | Predefinito                                 | Cosa fa                                                                                                                                                                                                                                                                                                                       |
| ------------ | ---------------- | ------------------ | ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no               | elenco di stringhe | nessuno                                     | ID di mod, namespace dei pack o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                                                                                        |
| `event`      | sì               | un tipo di evento  | nessuno                                     | L'evento da ascoltare, dalla tabella sotto                                                                                                                                                                                                                                                                                    |
| `every`      | no               | intero, tick       | `1`; `20` per `player_tick` e `server_tick` | Esegue solo sui tick in cui il tempo del mondo è un multiplo di questo. Controllato prima che lo script venga eseguito. Sotto 1 viene registrato nel log e la voce saltata                                                                                                                                                    |
| `filter`     | no               | oggetto            | tutti                                       | Restringe l'evento a quelli che corrispondono. Controllato prima che lo script venga eseguito, vedi le chiavi del filtro sotto                                                                                                                                                                                                |
| `script`     | no               | testo              | nessuno                                     | JavaScript in linea da eseguire                                                                                                                                                                                                                                                                                               |
| `scriptFile` | no               | percorso           | nessuno                                     | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                                                                                                                                                                                                                                     |
| `class`      | solo `mod_event` | testo              | nessuno                                     | Il nome completo della classe di evento che una voce `mod_event` ascolta. Vedi sotto                                                                                                                                                                                                                                          |
| `bus`        | solo `mod_event` | testo              | `forge`                                     | Il bus di eventi su cui viene pubblicata la classe: `forge`, `terrain_gen` o `ore_gen`. Vedi sotto                                                                                                                                                                                                                            |
| `subclasses` | solo `mod_event` | booleano           | `false`                                     | `true` fa girare la voce anche per ogni classe di evento che estende `class`                                                                                                                                                                                                                                                  |
| `hook`       | solo `mod_event` | oggetto            | nessuno                                     | Ascolta tramite un metodo di un'altra mod invece di un evento Forge. Prende il posto di `class`; vedi Hook fuori dal bus del caricatore più sotto                                                                                                                                                                             |
| `when`       | no               | oggetto            | nessuno                                     | Le condizioni che ogni altro file accetta, come il `when` di un dialogo: `advancement`, `dimension`, `scoreAtLeast` con `objective`, `team`, `data`, `gate` e le altre. Controllato per il giocatore dell'evento; un evento senza giocatore non supera mai un `when`                                                          |
| `runs`       | no               | testo              | nessuno                                     | Avviato per il giocatore: `mypack:name` esegue una funzione, `card:<id>` mostra una carta, `dialog:<id>` apre un dialogo, `command:<linea>` esegue un comando, anche un comando del pacchetto. Senza giocatore una funzione viene eseguita nella posizione dell'evento; una carta o un dialogo viene rifiutato al caricamento |
| `cancel`     | no               | booleano           | `false`                                     | Ferma l'evento dove può essere fermato. Indicato per ogni evento nella tabella qui sotto; su uno che non può essere fermato viene registrato nel log e ignorato                                                                                                                                                               |
| `deny`       | no               | testo              | nessuno                                     | Mostrato al giocatore quando `when` fallisce, come riga della barra dei messaggi, oppure come carta con `card:<id>`. Mostrato al massimo ogni due secondi per voce                                                                                                                                                            |

Una voce con `script` e `scriptFile` insieme viene saltata e registrata nel log come errore. Una voce deve avere almeno uno tra `runs`, `cancel` e uno script, altrimenti viene saltata e registrata. Quando `when` fallisce, `runs`, `cancel` e lo script vengono tutti saltati. Uno script `when` che fallisce, va in timeout o non si compila vale come falso, quindi la voce viene saltata allo stesso modo e il log ne riporta il nome.

Una voce `detector_change`, in `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Chiavi del filtro:

| Chiave        | Valore                                            | Corrisponde a                                                                                                                                       |
| ------------- | ------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id di dimensione, o un elenco di questi           | La dimensione in cui avviene l'evento                                                                                                               |
| `block`       | id di blocco, o una forma `#`                     | Il blocco piazzato o rotto                                                                                                                          |
| `detector`    | nome del rilevatore, o un elenco di essi          | Il nome `detector` del blocco che è cambiato                                                                                                        |
| `entity`      | id di entità                                      | L'entità a cui si riferisce l'evento                                                                                                                |
| `item`        | id di oggetto, o una forma `#`                    | L'oggetto in mano del giocatore, dell'attaccante o di chi piazza, vedi sotto                                                                        |
| `biomes`      | nome di bioma, o un elenco di essi                | Il bioma nella posizione dell'evento, con il nome come in `biomes` di una regola di carta                                                           |
| `raid`        | id di raid, o un elenco di essi                   | Il raid a cui si riferisce l'evento, per `raid_start`, `raid_wave` e `raid_end`. Un nome senza namespace prende il namespace del file del pacchetto |
| `caveRegions` | chiave di regione di caverna, o un elenco di esse | La regione di caverna nella posizione dell'evento. Una chiave senza namespace prende il namespace del file del pacchetto                            |
| `game`        | nome del file di gioco, o un elenco di nomi       | Il gioco da tavolo a cui si riferisce l'evento, per `board_move` e `board_end`, scritto come il file del gioco, come `chess`                        |
| `command`     | nome del comando                                  | Il nome del comando, per `command_run`                                                                                                              |
| `advancement` | id di progresso                                   | L'id del progresso, per `advancement`                                                                                                               |
| `button`      | `left` o `right`                                  | Il tasto del mouse, per `block_click`                                                                                                               |
| `keybind`     | id del tasto, come `mypack:board`                 | Il tasto premuto, per `key_press`. Vedi File dei tasti                                                                                              |
| `stage`       | nome di fase, o un elenco di nomi                 | La fase che è cambiata, per `stage_change`                                                                                                          |
| `change`      | `added` o `removed`                               | Se la fase è stata aggiunta o rimossa, per `stage_change`                                                                                           |

Un evento che non ha un blocco non corrisponde mai a un filtro `block`, quindi una voce `entity_hurt`, `entity_spawn`, `entity_despawn` o `player_login` con una chiave `block` non gira mai.

Il filtro `item` controlla queste mani:

- `entity_hurt`: la mano principale dell'attaccante, che può essere un mob.
- `block_break` e `player_login`: la mano principale del giocatore.
- `block_place`: la mano con cui il giocatore ha piazzato il blocco. Quando chi piazza non è un giocatore, la mano principale di chi piazza.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` e `trade`: lo stack a cui si riferisce l'evento, quello usato, creato, raccolto, lasciato cadere o ricevuto nello scambio. `block_harvest` e `weight_tier`: la mano principale del giocatore.

Ogni tipo di evento riceve `pos`, `entity`, `player` e `item` oltre ai valori qui sotto, quindi uno script non deve mai sapere per quale evento viene eseguito. `pos` è la posizione dell'evento (l'origine del mondo per `server_tick` e `map_reset`). `entity` è l'entità a cui si riferisce l'evento, o `null`. `player` è quell'entità quando è un giocatore, altrimenti il giocatore dietro l'evento, come l'attaccante o chi ha ucciso, o `null`. `item` è lo stack che controlla il filtro `item`, vuoto quando non c'è. I valori qui sotto sono quelli che un evento aggiunge o nomina per sé. Un `mod_event` riceve gli stessi quattro dal suo evento.

Tipi di evento:

| Evento               | Quando scatta                                                                                                                                                                                                                                                                                                | Valori che lo script riceve                                                                                                                                  | `"cancel"` funziona                      |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------- |
| `block_place`        | Un blocco viene piazzato                                                                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity` (chi piazza)                                                                                                                | Sì                                       |
| `block_break`        | Un giocatore rompe un blocco                                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                             | Sì                                       |
| `entity_hurt`        | Un'entità viva, giocatori compresi, sta per subire danni. Non scatta per un'entità invulnerabile a quel danno, già morta, o resistente al fuoco contro danni da fuoco                                                                                                                                        | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                         | Sì                                       |
| `entity_spawn`       | Un mob entra nel mondo per la prima volta (non i giocatori)                                                                                                                                                                                                                                                  | `rdpl`, `entity`                                                                                                                                             | Sì, e l'entità non compare mai           |
| `entity_despawn`     | Un mob scompare, o la rimozione a tempo di una variante di entità la fa sparire                                                                                                                                                                                                                              | `rdpl`, `entity`                                                                                                                                             | No                                       |
| `player_login`       | Un giocatore entra                                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                             | No                                       |
| `player_tick`        | Ogni `every` tick, per ogni giocatore, dopo il tick                                                                                                                                                                                                                                                          | `rdpl`, `player`, `pos`                                                                                                                                      | No                                       |
| `server_tick`        | Ogni `every` tick, una volta, dopo il tick                                                                                                                                                                                                                                                                   | `rdpl` (l'overworld), `tick` (il tempo del mondo)                                                                                                            | No                                       |
| `dimension_change`   | Un giocatore è arrivato in un'altra dimensione                                                                                                                                                                                                                                                               | `rdpl`, `player`, `from`, `to` (numeri di dimensione)                                                                                                        | No                                       |
| `loot_drop`          | Un mob è morto e i suoi drop stanno per comparire (`"cancel"` li cancella)                                                                                                                                                                                                                                   | `rdpl`, `entity`, `attacker`, `damageType`, `drops`                                                                                                          | No                                       |
| `entity_travel`      | Un'entità sta per andare in un'altra dimensione                                                                                                                                                                                                                                                              | `rdpl`, `entity`, `from`, `to` (numeri di dimensione)                                                                                                        | Sì, e l'entità resta dov'è               |
| `rocket_launch`      | Un razzo (Galacticraft, Extra Planets o GalaxySpace) decolla verso lo spazio: da un controller di lancio dopo che i cancelli e il controllo di livello sono passati (`"cancel"` lo fa tornare indietro), oppure verso la mappa dei pianeti (`to` è la sua dimensione attuale, cancel ignorato)               | `rdpl`, `entity` (il razzo), `rocket` (lo stesso), `player` (un passeggero, vuoto per un razzo senza equipaggio), `from`, `to`                               | Sì, e il razzo torna indietro            |
| `rocket_land`        | Un razzo (Galacticraft, ExtraPlanets o GalaxySpace) è atterrato su una piazzola dopo un volo                                                                                                                                                                                                                 | `rdpl`, `entity` (il razzo), `player` (un passeggero, vuoto se senza equipaggio), `to` (la dimensione in cui è atterrato)                                    | No                                       |
| `mod_event`          | L'evento indicato da `class` scatta sul server                                                                                                                                                                                                                                                               | `rdpl`, `event`, `player`                                                                                                                                    | Sì, quando quell'evento si può annullare |
| `pregen_done`        | Una pregenerazione è terminata. Una pregenerazione fermata non lo attiva                                                                                                                                                                                                                                     | `rdpl`                                                                                                                                                       | No                                       |
| `map_reset`          | Un reset della mappa è terminato                                                                                                                                                                                                                                                                             | `rdpl`, `swept`                                                                                                                                              | No                                       |
| `firework_burst`     | Un razzo di un oggetto con un `firework` esplode                                                                                                                                                                                                                                                             | `rdpl`, `firework`, `pos`                                                                                                                                    | No                                       |
| `bell_ring`          | Un blocco campana di un pacchetto sta per suonare, da un clic, un proiettile o la redstone (`"cancel"` ferma il suono)                                                                                                                                                                                       | `rdpl`, `pos`, `state`, `player` (assente quando nessun giocatore l'ha fatta suonare)                                                                        | Sì, e la campana resta muta              |
| `portal_lit`         | Una cornice di portale di dimensione viene accesa, dal suo accenditore o da un fluido                                                                                                                                                                                                                        | `rdpl`, `pos` (il primo blocco del portale), `player` (assente per un fluido), `portal`                                                                      | No                                       |
| `portal_travel`      | Un giocatore attraversa un blocco portale di dimensione                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `portal`                                                                                                                            | No                                       |
| `gate_unlock`        | Un cancello si apre per un giocatore, nello stesso momento di `gate_open`                                                                                                                                                                                                                                    | `rdpl`, `player`, `gate`                                                                                                                                     | No                                       |
| `gate_refused`       | Un cancello respinge un giocatore                                                                                                                                                                                                                                                                            | `rdpl`, `player`, `gate`                                                                                                                                     | No                                       |
| `portway_activate`   | Un giocatore attiva un portway con un clic destro su di esso                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `player`, `portway`, `network`                                                                                                                | No                                       |
| `portway_travel`     | Un viaggio con portway ha superato ogni controllo e sta per avvenire                                                                                                                                                                                                                                         | `rdpl`, `player`, `from` (il portway da cui parte, vuoto per un oggetto), `to` (la destinazione), `portway` (la destinazione), `network`                     | Sì, il viaggio viene rifiutato           |
| `board_move`         | È stata giocata una mossa in una partita da tavolo, da un giocatore o dal computer                                                                                                                                                                                                                           | `rdpl`, `pos`, `player` (il primo detentore online del lato che ha mosso, vuoto quando ha mosso il computer), `board`, `game`, `side`, `from`, `to`, `piece` | No                                       |
| `board_end`          | Una partita da tavolo è finita, per risultato, resa, accordo o orologio. Chiudere una scacchiera con `game board end` non la fa scattare                                                                                                                                                                     | `rdpl`, `pos`, `board`, `game`, `winner` (il nome di un lato, oppure `draw`), `reason`                                                                       | No                                       |
| `container_open`     | Un giocatore apre un blocco contenitore del pacchetto                                                                                                                                                                                                                                                        | `rdpl`, `pos`, `player`, `container`                                                                                                                         | No                                       |
| `gate_open`          | Un cancello si apre per un giocatore                                                                                                                                                                                                                                                                         | `rdpl`, `player`, `gate`                                                                                                                                     | No                                       |
| `card_show`          | Una regola delle carte ha mostrato la sua carta a un giocatore                                                                                                                                                                                                                                               | `rdpl`, `player`, `card`                                                                                                                                     | No                                       |
| `hearts_change`      | Una ricompensa o una perdita di cuori è stata assegnata a un giocatore                                                                                                                                                                                                                                       | `rdpl`, `player`, `reward` (l'`id` della voce), `loss`                                                                                                       | No                                       |
| `player_downed`      | Un giocatore cade a terra invece di morire, vedi Cadere a terra                                                                                                                                                                                                                                              | `rdpl`, `player`, `by` (l'entità che ha inflitto il colpo, o vuoto)                                                                                          | No                                       |
| `player_revived`     | Un giocatore caduto viene rianimato da un compagno di squadra                                                                                                                                                                                                                                                | `rdpl`, `player`, `by` (chi lo rianima)                                                                                                                      | No                                       |
| `exposure_level`     | Il livello di un giocatore in un pericolo cambia, in su o in giù                                                                                                                                                                                                                                             | `rdpl`, `player`, `hazard`, `from`, `to`                                                                                                                     | No                                       |
| `order_done`         | Un ordine di lavoro è stato evaso, una volta per ogni giocatore che ne riceve la ricompensa                                                                                                                                                                                                                  | `rdpl`, `player`, `sign` (la parola `sign` dell'ordine)                                                                                                      | No                                       |
| `round_start`        | Un round si apre, dopo che le squadre sono state sistemate                                                                                                                                                                                                                                                   | `rdpl`                                                                                                                                                       | No                                       |
| `round_end`          | Un round finisce, per tempo, punteggio, un vincitore o un ripristino                                                                                                                                                                                                                                         | `rdpl`, `objective` (l'obiettivo concluso), `winner` (la squadra vincente o il nome mostrato del giocatore, vuoto quando non c'è)                            | No                                       |
| `team_join`          | Un giocatore entra in una squadra, con un comando, una carta, una scelta o un sorteggio                                                                                                                                                                                                                      | `rdpl`, `player`, `team` (il nome della squadra), `teamName` (il nome mostrato)                                                                              | No                                       |
| `team_leave`         | Un giocatore lascia una squadra, anche passando a un'altra                                                                                                                                                                                                                                                   | `rdpl`, `player`, `team` (il nome della squadra), `teamName` (il nome mostrato)                                                                              | No                                       |
| `intro_done`         | Un giocatore ha finito l'introduzione del mondo                                                                                                                                                                                                                                                              | `rdpl`, `player`                                                                                                                                             | No                                       |
| `player_logout`      | Un giocatore esce dal server                                                                                                                                                                                                                                                                                 | `rdpl`, `player`                                                                                                                                             | No                                       |
| `player_respawn`     | Un giocatore è rinato                                                                                                                                                                                                                                                                                        | `rdpl`, `player`                                                                                                                                             | No                                       |
| `player_death`       | Un giocatore sta morendo                                                                                                                                                                                                                                                                                     | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                   | No                                       |
| `entity_death`       | Un'entità viva diversa da un giocatore sta morendo                                                                                                                                                                                                                                                           | `rdpl`, `entity`, `attacker`, `damageType`                                                                                                                   | No                                       |
| `entity_phase`       | Una variante di entità passa a un'altra fase di salute o torna alla base, vedi Fasi. Non scatta per un giocatore                                                                                                                                                                                             | `rdpl`, `entity`, `from`, `to` (numeri di fase, `0` per la base)                                                                                             | No                                       |
| `entity_tick`        | Ogni `every` tick (20) per ogni entità caricata che non è un giocatore. Filtri: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                                               | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                 | No                                       |
| `projectile_hit`     | Una freccia, una palla di fuoco o un oggetto lanciato colpisce un'entità o un blocco. `entity` è il proiettile, quindi il filtro `entity` lo indica, come `minecraft:arrow`. Filtri: `entity`, `dimension`, `biomes`                                                                                         | `rdpl`, `entity` (il proiettile), `shooter`, `target`, `hit` (`"entity"` o `"block"`), `pos`, `player` (quando un giocatore lo ha sparato)                   | Sì, e l'impatto si ferma                 |
| `block_interact`     | Un giocatore fa clic destro su un blocco                                                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `player`, `facing`, `hand`                                                                                                           | Sì                                       |
| `item_use`           | Un giocatore fa clic destro con un oggetto, in aria o su un blocco. Un clic su un blocco può farlo scattare sia per il blocco sia di nuovo per l'oggetto                                                                                                                                                     | `rdpl`, `pos` (nullo per un clic in aria), `player`, `item`, `hand`, e `state` quando è stato cliccato un blocco                                             | Sì                                       |
| `block_click`        | Un giocatore fa clic sinistro o destro su un blocco (`"cancel"` lo ferma)                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `player`, `hand`, `button`                                                                                                           | Sì                                       |
| `entity_interact`    | Un giocatore fa clic destro su un'entità (`"cancel"` la ferma)                                                                                                                                                                                                                                               | `rdpl`, `entity`, `player`, `hand`                                                                                                                           | Sì                                       |
| `chat`               | Un giocatore invia un messaggio in chat. Uno script che restituisce il testo `"cancel"` annulla il messaggio; qualsiasi altro testo restituito sostituisce il messaggio                                                                                                                                      | `rdpl`, `player`, `message`                                                                                                                                  | Sì                                       |
| `command_run`        | Un comando sta per essere eseguito (`"cancel"` lo ferma)                                                                                                                                                                                                                                                     | `rdpl`, `command`, `args`, `sender`, `player` (quando un giocatore l'ha inviato)                                                                             | Sì                                       |
| `explosion`          | Un'esplosione sta per rompere dei blocchi. `"cancel"` mantiene i blocchi; le entità subiscono comunque danni                                                                                                                                                                                                 | `rdpl`, `pos`, `blocks`, `entity`                                                                                                                            | Sì                                       |
| `advancement`        | Un giocatore ottiene un progresso                                                                                                                                                                                                                                                                            | `rdpl`, `player`, `id`                                                                                                                                       | No                                       |
| `container_close`    | Un giocatore chiude un blocco contenitore del pacchetto                                                                                                                                                                                                                                                      | `rdpl`, `pos`, `player`, `container`                                                                                                                         | No                                       |
| `inventory_change`   | Uno slot dell'inventario di un giocatore cambia. Mentre una finestra come una cassa è aperta, il cambiamento viene segnalato quando si chiude                                                                                                                                                                | `rdpl`, `player`, `slot`, `item`                                                                                                                             | No                                       |
| `server_started`     | Il server è avviato                                                                                                                                                                                                                                                                                          | `rdpl` (l'overworld)                                                                                                                                         | No                                       |
| `server_stopping`    | Il server sta per fermarsi                                                                                                                                                                                                                                                                                   | `rdpl` (l'overworld)                                                                                                                                         | No                                       |
| `level_tick`         | Ogni `every` tick (20), in ogni dimensione                                                                                                                                                                                                                                                                   | `rdpl`, `tick`, `dimension`                                                                                                                                  | No                                       |
| `block_random_tick`  | Un blocco riceve un tick casuale                                                                                                                                                                                                                                                                             | `rdpl`, `pos`, `state`                                                                                                                                       | No                                       |
| `detector_change`    | Un blocco con una chiave `detector` vede la sua energia redstone accendersi o spegnersi. Filtri: `detector`, `dimension`, `block`, `biomes`, `caveRegions`                                                                                                                                                   | `rdpl`, `pos`, `state`, `detector`, `powered`                                                                                                                | No                                       |
| `block_fall_start`   | Un blocco inizia a cadere                                                                                                                                                                                                                                                                                    | `rdpl`, `pos`, `state`, `entity`                                                                                                                             | No                                       |
| `block_fall_end`     | Un blocco che cade atterra e viene piazzato nel punto di atterraggio. Non scatta se invece il blocco si rompe                                                                                                                                                                                                | `rdpl`, `pos`, `state`, `entity`                                                                                                                             | No                                       |
| `block_pick`         | Un giocatore in modalità creativa prende un blocco con il tasto centrale                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                     | No                                       |
| `loot_roll`          | Viene eseguito il tiro di una loot table e i suoi drop stanno per comparire: quella di un baule, di un blocco, di un mob o della pesca. `"cancel"` li cancella                                                                                                                                               | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                            | Sì, e cancella i drop                    |
| `item_consume`       | Un giocatore finisce di usare un oggetto, come mangiare o bere                                                                                                                                                                                                                                               | `rdpl`, `player`, `item`                                                                                                                                     | No                                       |
| `item_craft`         | Un giocatore prende un oggetto creato o fuso da una griglia di crafting o da un forno                                                                                                                                                                                                                        | `rdpl`, `player`, `item`, `source` (`"craft"` o `"smelt"`)                                                                                                   | No                                       |
| `item_pickup`        | Un giocatore raccoglie un oggetto caduto                                                                                                                                                                                                                                                                     | `rdpl`, `player`, `item`                                                                                                                                     | No                                       |
| `item_toss`          | Un giocatore lascia cadere un oggetto                                                                                                                                                                                                                                                                        | `rdpl`, `player`, `item`                                                                                                                                     | No                                       |
| `block_harvest`      | Un giocatore raccoglie un raccolto maturo con il clic destro, vedi Raccolta con clic destro                                                                                                                                                                                                                  | `rdpl`, `pos`, `state` (il raccolto prima di essere raccolto), `player`, `fortune`, `replant`                                                                | No                                       |
| `trade`              | Un giocatore completa uno scambio con un abitante                                                                                                                                                                                                                                                            | `rdpl`, `entity` (l'abitante), `player`, `item` (ciò che ha ottenuto il giocatore), `bought`, `boughtSecond`, `sold` (pile di oggetti dello scambio)         | No                                       |
| `weight_tier`        | Il peso trasportato da un giocatore passa in un altro livello della regola dei pesi degli oggetti, o esce da ogni livello                                                                                                                                                                                    | `rdpl`, `player`, `from`, `to` (numeri di livello contati da `0`, `-1` per nessun livello)                                                                   | No                                       |
| `structure_place`    | Una struttura di un pacchetto viene scritta nel mondo: una mappa di struttura, un dungeon o un lotto di villaggio. Scatta una volta per ogni struttura, nel chunk che contiene la sua origine, ed esegue mentre il mondo si genera                                                                           | `rdpl`, `pos` (l'origine della struttura), `id` (la chiave della struttura), `dimension`                                                                     | No                                       |
| `structure_respawn`  | Una struttura che rinasce è stata ripristinata (la sua regola `respawn` è stata eseguita)                                                                                                                                                                                                                    | `rdpl`, `pos` (l'origine della struttura), `id` (la chiave della struttura), `dimension`                                                                     | No                                       |
| `raid_start`         | Un assalto inizia, senza giocatore                                                                                                                                                                                                                                                                           | `rdpl`, `raid` (l'id dell'assalto), `waves` (quante ondate ha)                                                                                               | No                                       |
| `raid_wave`          | Arriva un'ondata di un assalto, senza giocatore                                                                                                                                                                                                                                                              | `rdpl`, `raid`, `wave` (l'ondata arrivata), `waves`                                                                                                          | No                                       |
| `raid_end`           | Un assalto finisce, vinto o perso, senza giocatore                                                                                                                                                                                                                                                           | `rdpl`, `raid`, `wave`, `waves`, `won` (`true` per una vittoria)                                                                                             | No                                       |
| `dialog_pick`        | Un giocatore sceglie una risposta, dopo i suoi `sets`, `runs`, `card` e `loot`, prima che il dialogo passi al nodo successivo                                                                                                                                                                                | `rdpl`, `dialog`, `node`, `reply` (il numero scelto), `text` (il testo della risposta)                                                                       | No                                       |
| `dialog_end`         | Un dialogo finisce, dopo che viene eseguita la sua funzione `closes`                                                                                                                                                                                                                                         | `rdpl`, `dialog`, `node`                                                                                                                                     | No                                       |
| `environment_change` | Un ambiente si accende o si spegne in una dimensione, per un comando o una stagione. Caricare un mondo salvato non lo fa mai scattare                                                                                                                                                                        | `rdpl`, `dimension`, `environment` (il primo ambiente acceso, o vuoto), `entered` e `left` (liste di nomi), `pos` (il punto di spawn della dimensione)       | No                                       |
| `dice_roll`          | Un tiro di `/rdplserver game` o di un oggetto che ha `rolls` viene annunciato, dopo le sue regole delle carte                                                                                                                                                                                                | `rdpl`, `pos`, `player` (nessuno per la console o un blocco comando), `what`, `total`                                                                        | No                                       |
| `key_press`          | Un giocatore preme un tasto di un pacchetto, dopo che è partito il `runs` del tasto. Il `cooldown` del tasto si applica prima, quindi una pressione durante il cooldown non fa scattare nulla. Vedi File dei tasti                                                                                           | `rdpl`, `player`, `keybind` (l'id del tasto)                                                                                                                 | No                                       |
| `stage_change`       | A un giocatore viene aggiunta o tolta una fase, per un comando, uno script o un'altra mod, sui tag di fase di un pacchetto o su GameStages quando è presente. Scatta a ogni cambiamento reale: aggiungere una fase che il giocatore ha già non fa scattare nulla                                             | `rdpl`, `player`, `stage` (il nome della fase), `change` (`"added"` o `"removed"`), `added` (`true` per una fase aggiunta)                                   | No                                       |
| `air_click`          | Un giocatore clicca con il tasto sinistro nel vuoto: il braccio oscilla senza blocco e senza entità colpita. Scatta solo per la mano principale, mai quando nello stesso tick è stata colpita un'entità o un blocco, mai quando il server trova un blocco nel raggio del giocatore, e mai per uno spettatore | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                | No                                       |

Uno script il cui valore finale è il testo `"cancel"` annulla l'evento dove la tabella dice che funziona. Un evento che una regola di zona o un'altra mod ha già annullato non arriva mai a uno script. `entity_despawn` non scatta per le uccisioni, lo scaricamento dei chunk o `/kill`.

`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel` e `mod_event` leggono solo alcune chiavi di filtro:

- `player_tick` e `dimension_change` leggono `dimension` e `item`.
- `loot_drop`, `entity_travel`, `map_reset`, `card_show`, `order_done`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier` e `dice_roll` leggono `dimension`, `entity`, `item` e `rank`.
- `loot_roll` legge `dimension`, `entity`, `table` e `targetType`.
- `block_interact` e `block_harvest` leggono ogni chiave.
- `bell_ring` legge `dimension` e `block`.
- `entity_tick` legge `dimension`, `entity`, `biomes` e `caveRegions`; `projectile_hit` legge `dimension`, `entity` e `biomes`, dove `entity` indica il proiettile.
- `structure_place` e `structure_respawn` leggono `dimension`, `biomes` e `caveRegions`; `environment_change` legge `dimension`.
- `biomes` e `caveRegions` sono letti anche da ogni tipo sopra che legge `dimension`, tranne `mod_event`.
- `mod_event` legge `dimension` e `rank`.
- `server_tick` non legge nulla.
- `key_press` legge `dimension` e `keybind`.
- `stage_change` legge `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` e `change`.
- `air_click` legge `dimension`, `item`, `biomes` e `caveRegions`.
- `rocket_launch` e `rocket_land` leggono `dimension` e `entity`.

`rank` accetta la chiave di una definizione di rango, o una lista di chiavi, e corrisponde quando l'entità a cui si riferisce l'evento porta uno di quei ranghi. Una chiave senza namespace prende il namespace del file del pacchetto in cui si trova il filtro. Gli eventi la cui entità non ha un rango non corrispondono mai a un filtro con `rank`. `rdpl.rank(entity)` dà allo script la stessa chiave come testo, o una stringa vuota per un'entità senza rango. Il rango di un mob viene sorteggiato quando entra nel mondo, e `entity_spawn` gira dopo, quindi `rdpl.rank(entity)` risponde già in uno script di `entity_spawn`.

Se il filtro ha una chiave che l'evento non legge, la voce viene saltata e il log dice `the <event> event does not read the filter key '<key>', skipping the entry`.

Altre note su questi eventi:

- `entity` accetta id e le categorie `#monster`, `#creature`, `#ambient`, `#water_creature` e `#skeleton`.
- In `loot_drop`, `entity` è il mob morto e `item` è ciò che tiene il suo uccisore. In `entity_travel`, `entity` è l'entità che viaggia.
- `loot_roll` si attiva una volta per ogni tiro di una loot table, dopo che sono stati tolti i drop degli oggetti disattivati. Si attiva per ogni loot table, compresa quella di morte di un mob, quindi la morte di un mob attiva sia `loot_drop` sia `loot_roll`. `entity` è il mob a cui appartiene la tabella, ed è vuoto per un baule. `player` è il giocatore che ha ucciso il mob o aperto il baule, ed è vuoto quando nessun giocatore ha causato il tiro, come con una tramoggia o un comando. `pos` è la posizione del mob, altrimenti quella del giocatore, altrimenti l'origine del mondo.
- `table` e `targetType` accettano un valore o un elenco. `table` corrisponde all'id completo (`shrine:chests/vault`) o all'id senza namespace (`chests/vault`). `targetType` è `chest` per un percorso che inizia con `chests/`, `block` per `blocks/`, `entity` per `entities/`, `fishing` per `gameplay/fishing` e `other` per ogni altro percorso.
- Uno script `loot_roll` non si attiva di nuovo per un tiro causato dai suoi stessi comandi.
- `player_tick` e `server_tick` girano ogni 20 tick, salvo che `every` dica altrimenti.
- `server_tick` gira una volta per il server, sull'orologio dell'overworld, e non ha un giocatore.
- `detector_change` scatta alla fine del tick del mondo, dopo che lo stato `powered` del blocco è cambiato. `state` è lo stato del rilevatore dopo il cambio e `powered` è il nuovo valore. Non ha giocatore e non può essere annullato, quindi un `runs` che richiede un giocatore viene rifiutato. Un rilevatore posto accanto a una fonte di energia non scatta per l'energia che già aveva.

Uno script per uno dei nuovi tipi di evento che fallisce o supera il limite di tempo viene spento fino al prossimo ricaricamento, e il log dice `Script <name> is turned off until the next reload`. Gli script degli altri eventi continuano a girare.

I nuovi tipi:

```json
{
  "event": "entity_death",
  "filter": { "entity": "#monster", "dimension": "0" },
  "script": "rdpl.actionbar('A monster died at ' + pos.getX() + ' ' + pos.getZ());"
}
```

```json
{
  "event": "rocket_launch",
  "filter": { "dimension": "0", "entity": "galacticraftcore:rocket_t1" },
  "script": "to == 5 ? 'cancel' : 'go';"
}
```

- `map_reset` scatta una volta, nell'overworld, quando un ripristino della mappa finisce; `swept` è il numero di entità rimosse dal ripristino. Non ha `entity` né `player`.
- `gate_open` scatta quando un cancello si apre per un giocatore, cosa che accade anche quando una carta o un comando lo apre; `gate` è la chiave del cancello. `gate_unlock` scatta nello stesso momento; `gate_refused` scatta ogni volta che un cancello rimanda indietro un giocatore, da un portale, da un portway o da un potenziamento di contenitore.
- `portal_lit` e `portal_travel` indicano il blocco portale in `portal`, `portway_activate` e `portway_travel` il blocco portway in `portway` e la sua `network`; `portway_travel` imposta anche `from` al portway da cui parte, vuoto per un oggetto, e `to` a quello verso cui viaggia, e `container_open` indica il blocco contenitore in `container`. Ognuno legge i filtri `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`, più la chiave del proprio nome: `gate` per `gate_open`, `gate_unlock` e `gate_refused`, `portal`, `portway` o `container`. Il valore è un id, un percorso semplice come `ember_portal`, o una lista di essi.

```json
{
  "event": "container_open",
  "filter": { "container": "mypack:vault" },
  "script": "if (!rdpl.gate('mypack:ember').open()) { rdpl.actionbar('The vault is sealed'); 'cancel'; }"
}
```

- `firework_burst` scatta quando un razzo di un oggetto con `firework` esplode; `firework` è il nome dell'oggetto e `pos` la posizione del blocco dell'esplosione. Non ha `player`.
- `card_show` scatta dopo che una regola delle carte ha mostrato la sua carta a un giocatore; `card` è la chiave della regola.
- `board_move` scatta dopo che una mossa è stata giocata, prima che una partita che termina con essa venga chiusa; `from` e `to` sono le caselle come testo, come `e2`, `player` è il primo giocatore online che detiene il lato che ha mosso, ed è vuoto quando ha mosso il computer. `board_end` scatta quando viene impostato il risultato; non ha `player`. Entrambi collocano `pos` nella posizione di partenza della scacchiera.
- `bell_ring` scatta sul server poco prima che la campana di un blocco di un pacchetto suoni, sia che un giocatore l'abbia cliccata, che un proiettile l'abbia colpita o che la redstone l'abbia alimentata. `pos` e `state` sono quelli della campana, `player` è il giocatore che l'ha cliccata ed è vuoto per un proiettile o la redstone, e `"cancel"` la lascia muta. Legge anche il filtro `block` oltre a `dimension`.
- Un `projectile_hit` annullato lascia il proiettile in volo: non viene rimosso, non infligge danni e non si conficca. La voce viene eseguita una volta per ogni entità o blocco che il proiettile attraversa, e i tick successivi dentro lo stesso bersaglio vengono annullati senza eseguirla di nuovo. Un muro spesso la esegue una volta per ogni blocco che il proiettile attraversa.

```json
{
  "event": "bell_ring",
  "filter": { "block": "mypack:town_bell" },
  "script": "'cancel';"
}
```

- `hearts_change` scatta dopo che una ricompensa o una perdita di cuori è stata assegnata e i cuori sono stati applicati; `reward` è l'`id` della voce e `loss` è `true` per una perdita. Legge i filtri `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`, come fanno `player_downed`, `player_revived` e `exposure_level`.
- `player_downed` scatta dopo le regole delle carte per un giocatore caduto; `by` è l'entità che ha inflitto il colpo, vuoto quando non ce n'era una. `player_revived` scatta dopo che un compagno di squadra ha rianimato un giocatore; `by` è chi l'ha rianimato.
- `exposure_level` scatta dopo le carte quando il livello di un giocatore in un pericolo cambia; `hazard` è il nome del file del pericolo, `from` e `to` sono i livelli vecchio e nuovo, e `0` significa non esposto. Non scatta per la prima lettura dopo che un giocatore entra.
- `round_start` scatta una volta, nell'overworld, quando un round si apre, prima delle carte `round_start`. `round_end` scatta una volta, nell'overworld, quando l'obiettivo di un round finisce, prima delle carte `round_end`; `objective` è il nome dell'obiettivo e `winner` il nome mostrato del vincitore, vuoto quando il round non ne ha. Nessuno dei due ha `entity` o `player`, e nessuno dei due legge una chiave di filtro.
- `team_join` e `team_leave` scattano dopo le carte `team_joined` e `team_left`, per un giocatore online; `team` è il nome della squadra e `teamName` il nome con cui viene mostrata. Passare da una squadra a un'altra fa scattare prima `team_leave` e poi `team_join`. `intro_done` scatta dopo che un giocatore finisce l'introduzione del mondo, una volta per ogni visualizzazione. Tutti e tre leggono le chiavi di filtro `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`.

```json
{
  "event": "hearts_change",
  "script": "if (reward == 'brave' && !loss) { rdpl.actionbar('Hearts now ' + rdpl.hearts()); }"
}
```

- `dice_roll` scatta per ogni tiro che nomina ciò che è stato tirato: `coin`, una notazione come `2d6`, un dado del pacchetto o un mazzo. `what` è quel nome, con la notazione scritta per esteso come la legge la chiave della carta `roll`, e `total` è il numero a cui è arrivato il tiro (un mazzo dà la posizione della carta pescata nel mazzo, contata da 1). I tiri che scelgono un giocatore, una squadra o il vincitore di uno spareggio non fanno scattare nulla. Legge `dimension`, `entity`, `item` e `rank`.
- `order_done` scatta quando un ordine di lavoro viene evaso, una volta per ogni giocatore che ne riceve la ricompensa, dopo le ricompense proprie dell'ordine; `sign` è la parola `sign` dell'ordine, vuota quando non ne ha una.
- `player_logout` scatta quando un giocatore lascia il server. `player_respawn` scatta dopo che un giocatore è rinato o è tornato dall'End.
- `player_death` scatta quando un giocatore muore e `entity_death` quando muore qualsiasi altra entità viva, entrambi prima dei drop. Hanno `attacker` e `damageType` come `entity_hurt`, e `"cancel"` non fa nulla per loro. `entity` è quella che è morta.
- `block_interact` scatta sul server quando un giocatore fa clic destro su un blocco, una volta per mano. Ha `state`, `facing` (la faccia cliccata come testo) e `hand`, e `"cancel"` ferma il clic. Legge il filtro `block` oltre a `dimension`, `entity` e `item`.
- `entity_hurt` riceve anche `hurt`. `hurt.getAmount()` è il danno e `hurt.setAmount(value)` lo sostituisce con un numero pari o superiore a zero. Entrambi sono il danno prima dell'armatura, quindi armatura e incantesimi riducono ancora ciò che l'entità alla fine subisce; zero annulla il danno del colpo.
- `loot_drop` svuota tutti i drop del mob quando lo script restituisce `"cancel"`.
- `block_break` riceve `drops`, un oggetto con `drops.clear()`, che rimuove ogni drop del blocco, e `drops.add(item, count)`, che aggiunge una pila di al massimo 32 per rottura. Cambia i drop solo quando il blocco fa cadere oggetti e la rottura non viene annullata.

`drops`, in `loot_drop`, è la lista di ciò che il mob fa cadere. `drops.size()` le conta, `drops.stack(index)` è la pila di oggetti a un indice, `drops.remove(index)` ne toglie una, `drops.clear()` le toglie tutte, e `drops.add(item, count)` aggiunge una pila che compare dove il mob è morto. Uno script può aggiungere al massimo 32 pile per morte. Aggiungerne di più ferma lo script con `A loot_drop script can add at most 32 stacks`, e un oggetto sconosciuto o un conteggio sotto 1 lo fermano con `Unknown item`, come ogni errore di script.

`drops`, in `loot_roll`, è la lista prodotta dal tiro della tabella, e ha gli stessi metodi. Il limite di 32 pile vale per ogni tiro, e l'errore recita `A loot_roll script can add at most 32 stacks`.

`mod_event` permette a uno script di ascoltare un evento di un'altra mod, o uno del gioco stesso, tramite il nome della sua classe. Metti la classe in `class`, per nome completo. La voce viene registrata nel log e ignorata in questi casi:

- `class` manca: `a mod_event needs a class`.
- Non esiste nessuna classe così: `the class <name> was not found`.
- La classe non è una classe di evento che si può ascoltare: `the class <name> is not a Forge event`.
- `bus` non indica nessun bus noto: `the bus <bus> is not known, use one of forge, terrain_gen, ore_gen, ignoring it`.
- La classe è astratta e `subclasses` non è `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Forge pubblica la maggior parte degli eventi sul bus `forge`, quello predefinito. Alcuni eventi di generazione del mondo nel pacchetto `net.minecraftforge.event.terraingen` hanno un bus proprio. Su `terrain_gen`: `InitNoiseGensEvent`, `InitMapGenEvent`, `PopulateChunkEvent$Populate`, `DecorateBiomeEvent$Decorate`, `SaplingGrowTreeEvent`, `WorldTypeEvent$BiomeSize`, `WorldTypeEvent$InitBiomeGens`, `BiomeEvent$GetVillageBlockID` e `BiomeEvent$CreateDecorator`. Su `ore_gen`: `OreGenEvent$Pre`, `OreGenEvent$Post` e `OreGenEvent$GenerateMinable`. Gli altri eventi di quel pacchetto, come `PopulateChunkEvent$Pre` e `DecorateBiomeEvent$Post`, restano su `forge`. Una voce la cui classe viene pubblicata su un bus diverso da quello indicato in `bus` viene mantenuta, e il log avvisa `<name> is posted on the <its bus> bus, never on the <bus> bus, so this entry never runs; set "bus": "<its bus>"`. Ogni voce mantenuta scrive nel log la riga `mod_event hears <name> on the <bus> bus`, così il log mostra cosa ascolta ogni voce.

Conta solo quella classe esatta, a meno che `subclasses` non sia `true`. Con `subclasses` a `true`, anche un evento di una classe che estende `class` fa scattare lo script, e la riga di log finisce con `, and every event that extends it`. Lo script gira solo sul thread del server, nel mondo dell'entità o dell'evento, o nell'overworld quando l'evento non ha nessuno dei due, e un evento della stessa classe che lo script stesso causa non lo fa girare di nuovo. Lo script riceve `rdpl`, `event` (l'oggetto evento) e `player` (il giocatore a cui si riferisce l'evento, o `null`). Per un aggiornamento dell'incudine (`net.minecraftforge.event.AnvilUpdateEvent`) è il giocatore all'incudine, e lo script gira nella dimensione di quel giocatore. Per un evento di livello di incantamento (`net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent`) lo script gira nella dimensione del tavolo, `pos` è il tavolo, e `player` è il giocatore più vicino entro 8 blocchi da esso, o `null`. Il `filter` di un `mod_event` accetta `dimension`, e `rank` per l'entità a cui si riferisce l'evento. `every` e le altre chiavi funzionano come per ogni evento. Un risultato `"cancel"` annulla l'evento se l'evento si può annullare.

#### Hook fuori dal bus del caricatore

Alcune mod tengono un proprio bus di eventi e non pubblicano mai su Forge. Una voce `mod_event` con un `hook` al posto di `class` registra un solo listener su quel bus, tramite un metodo che la mod offre per questo, ed esegue lo script ogni volta che la mod chiama il listener.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Chiave   | Obbligatoria | Valore | Cosa fa                                                                                                                                                                                    |
| -------- | ------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `class`  | sì           | testo  | Il nome completo della classe che contiene il metodo, o della classe che contiene `field`                                                                                                  |
| `field`  | no           | testo  | Un campo statico di `class` il cui valore è l'oggetto su cui chiamare il metodo. Omettilo quando il metodo è statico                                                                       |
| `method` | sì           | testo  | Il metodo che riceve il listener. Deve prendere esattamente un parametro, e quel parametro deve essere un'interfaccia. Se ci sono più overload, indica quello voluto come `register(Type)` |

La voce accetta `hook` oppure `class`, mai entrambi, e `hook` viene letto solo per un `mod_event`. `every`, `filter` con `dimension` e `rank`, e le altre chiavi funzionano come per ogni `mod_event`. Lo script riceve `args`, la lista degli argomenti che la mod ha passato al listener, e `rdpl`. Riceve anche `player` quando uno degli argomenti è un giocatore. Un risultato `"cancel"` torna alla mod solo quando il metodo del listener restituisce un booleano.

Quando la mod chiama il listener sul thread del server, lo script gira subito. Una chiamata dal thread principale del client viene scartata. Una chiamata da qualsiasi altro thread mentre un server è in esecuzione entra in una coda di 256, che il tick successivo del server svuota eseguendo le chiamate, e la mod riceve subito il valore zero. Quando la coda è piena, le nuove chiamate vengono scartate. Senza un server in esecuzione, la chiamata viene scartata.

Una classe non ancora caricata, o un campo che non ha ancora un valore prima dell'avvio del server, non è un errore: la voce aspetta e viene riprovata una volta quando il server è partito. A un ricaricamento dopo l'avvio del server, lo stesso caso viene rifiutato subito. Un ricaricamento non registra un secondo listener per un hook che ne ha già uno.

| Caso                                          | Riga                                                                                                              |
| --------------------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| Non ancora pronto prima dell'avvio del server | `<id>: mod_event hook <key> is not ready yet, trying again when the server has started`                           |
| Listener registrato, solo la prima volta      | `<id>: mod_event hook registered one listener through <key>`                                                      |
| Voce caricata, a ogni caricamento             | `<id>: mod_event hook <key> runs its script when the mod calls the listener`                                      |
| Classe mancante                               | `<id>: hook class <class> was not found, ignoring it`                                                             |
| Campo mancante                                | `<id>: hook field <field> was not found in <class>, ignoring it`                                                  |
| Campo illeggibile                             | `<id>: hook field <field> could not be read: <error>, ignoring it`                                                |
| Campo vuoto                                   | `<id>: hook field <field> of <class> has no value, ignoring it`                                                   |
| Metodo mancante                               | `<id>: hook method <method> was not found in <class>, ignoring it`                                                |
| Più overload                                  | `<id>: hook method <method> has <n> overloads in <class>, name one as <method>(Type), ignoring it`                |
| Non statico, senza campo                      | `<id>: hook method <method> is not static and the hook names no field, ignoring it`                               |
| Numero di parametri errato                    | `<id>: hook method <method> must take exactly one parameter, it takes <n>, ignoring it`                           |
| Il parametro non è un'interfaccia             | `<id>: hook refused: <class>.<method> takes <type>, which is not an interface, ignoring it`                       |
| La chiamata della mod è fallita               | `<id>: the mod_event hook call <key> failed: <error>`                                                             |
| `hook` su un altro tipo di evento             | `<id>: hook is only read for a mod_event, ignoring the entry`                                                     |
| `hook` e `class` insieme                      | `<id>: a mod_event takes a class or a hook, not both, ignoring it`                                                |
| `class` o `method` mancante                   | `<id>: a hook needs a class and a method, ignoring it`                                                            |
| Coda piena                                    | `Script hooks: 256 calls are already waiting for the server thread, dropping the new ones`, una volta per raffica |

In queste righe `<id>` è il namespace del pack e il file della voce, e `<key>` è la classe, il campo se c'è, e il metodo scritto come `class.field#method`, come `mymod.api.MyBus.INSTANCE#register`.

#### Messaggi da un client

Uno script client invia al server un messaggio con `rdpl.send(nome, valori)`, e una voce di evento di script di nome `pack:<nome>` con `"from": "client"` lo riceve. Il server ascolta solo ciò che la voce accetta.

```json
{
  "event": "pack:mypack:cast",
  "from": "client",
  "accepts": { "spell": ["fire", "ice"], "power": { "min": 1, "max": 5 }, "note": { "length": 40 } },
  "every": 10,
  "script": "rdpl.actionbar(player.getName() + ' cast ' + message.spell + ' at ' + message.power);"
}
```

Sul client, `rdpl.send("mypack:cast", { spell: "fire", power: 3, note: "go" })` lo invia. Il nome è `<namespace>:<path>` in minuscolo, e `event` della voce è `pack:` seguito da quel nome.

| Chiave    | Obbligatorio    | Valore              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------- | --------------- | ------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`    | no              | `server` o `client` | `server`    | `client` fa ricevere alla voce i messaggi dei client, e solo quelli: un evento `pack:` emesso da uno script server non la raggiunge mai. Letto solo per un evento `pack:`. Ogni altro valore viene registrato e la voce ignorata                                                                                                                                                                                |
| `accepts` | `from` `client` | oggetto             | nessuno     | I valori che il messaggio può contenere, una regola per nome. Un elenco sono i testi o i numeri ammessi. `{ "min": 1, "max": 5 }` è un numero in quell'intervallo. `{ "length": 40 }` è un testo di al massimo quel numero di caratteri. Ogni valore nominato deve esserci, e qualsiasi altro valore scarta l'intero messaggio. Letto solo per una voce `from` `client`, e senza di esso la voce viene ignorata |
| `every`   | no              | intero, tick        | `1`         | Per una voce `from` `client`, il tempo minimo tra due messaggi di quel nome da uno stesso giocatore. Un messaggio prima di quel tempo viene scartato, senza alcuna riga nel log                                                                                                                                                                                                                                 |

Lo script della voce gira sul server per il giocatore mittente. Riceve `rdpl`, `player`, `pos` (il blocco in cui sta il giocatore) e `message`, un oggetto con i valori controllati. Non vengono mai distribuiti negli altri nomi, così un client non può sovrascrivere `rdpl` o `player`. `runs`, `when`, `cancel` e `deny` della voce funzionano come per ogni altra voce.

Un messaggio contiene un oggetto piatto di testi, numeri e `true` o `false`, al massimo 2048 byte di JSON, sotto un nome di al massimo 96 caratteri. `rdpl.send` rifiuta un nome non valido, un valore annidato o un testo troppo lungo come errore di script e non invia nulla. Il server scarta un messaggio senza una voce corrispondente, uno che non supera le regole di `accepts`, o uno malformato o troppo grande. Uno scarto viene registrato una volta per nome e motivo fino al prossimo ricaricamento:

`Client message '<name>' from <player> dropped: <reason>`

dove il motivo è `no entry`, `not accepted` o `malformed`. Una voce con un `from` sconosciuto, una `from` `client` senza `accepts` o con un nome che non è `pack:`, oppure un `accepts` su una voce che non è `from` `client`, viene registrata e ignorata. Una regola errata in `accepts` ignora anche la voce.

### File dei tasti

`<namespace>/keybinds/*.json` (client RDPL)

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file dichiara un tasto. Il client lo aggiunge alla schermata dei comandi sotto la sua `category`.

```json
{ "key": "key.keyboard.g", "name": "Apri la bacheca della gilda", "category": "Il mio pacchetto", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quando il giocatore preme il tasto, il client manda al server solo l'id del tasto. Il server poi avvia `runs` per quel giocatore, se c'è, e fa scattare ogni voce `key_press` dello script per il tasto. Entrambi aspettano `cooldown`, contato in tick e controllato sia sul client sia sul server. Il client può dire solo quale tasto dichiarato è stato premuto, quindi un tasto non ha bisogno di uno script sul client né di un elenco di valori accettati.

L'id del tasto è il suo namespace e il nome del file senza `.json`, come `mypack:board`. Una voce `key_press` lo indica con la chiave di filtro `keybind`.

`command` dà ai client vanilla la stessa azione tramite un comando del pacchetto: eseguirlo fa ciò che fa una pressione, con lo stesso cooldown, la stessa funzione e la stessa voce `key_press`.

Un tasto è una funzionalità del client RDPL, come una texture, quindi un client vanilla non lo riceve. Su 1.12.2 un tasto aggiunto da un ricaricamento delle risorse compare senza riavviare il gioco.

| Chiave     | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                                                                                                                                                                                         |
| ---------- | ------------ | ------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sì           | nome del tasto     | nessuno     | Un tasto che il gioco conosce, come `key.keyboard.g`. Un nome sconosciuto viene registrato nel log e il tasto non viene registrato                                                                                                                              |
| `name`     | sì           | testo              | nessuno     | L'etichetta nella schermata dei comandi. Una chiave di lingua come `key.mypack.board` viene tradotta lì, il testo semplice si mostra come scritto. Un nome con i due punti, o uno che un altro tasto usa già, viene registrato nel log e il file viene ignorato |
| `category` | no           | testo              | `RDPL`      | Il gruppo in cui il tasto sta nella schermata dei comandi                                                                                                                                                                                                       |
| `runs`     | no           | testo              | nessuno     | Avviato per il giocatore alla pressione, nelle forme che prende `runs` di un evento di script: una funzione, `card:<id>`, `dialog:<id>` o `command:<riga>`                                                                                                      |
| `cooldown` | no           | tick interi        | `0`         | Il tempo minimo tra due pressioni di questo tasto. Un valore sotto `0` vale `0`                                                                                                                                                                                 |
| `command`  | no           | nome minuscolo     | nessuno     | Un comando del pacchetto con questo nome, fatto di lettere minuscole, cifre e trattini bassi. Richiede un `runs` che sia una funzione. Altrimenti il comando viene registrato e scartato, e il tasto funziona comunque                                          |
| `requires` | no           | elenco di stringhe | nessuno     | Id di mod, namespace del pacchetto o opzioni `config:` che devono essere presenti, come in ogni definizione                                                                                                                                                     |

Un file senza `key` o senza `name` viene registrato nel log e ignorato.

### File dei nomi mod

`<namespace>/mod_names/*.json` (client RDPL)

Il nome del file è a tua scelta, viene letta solo la cartella, e più file si sommano. Ogni file rinomina un mod caricato: la sua voce nell'elenco dei mod di Forge e la riga del nome mod che JEI e HWYLA mostrano nei tooltip degli oggetti. Tutti e due mostrano lo stesso nome.

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Chiave        | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                                     |
| ------------- | ------------ | ------------------ | ----------- | ----------------------------------------------------------------------------------------------------------- |
| `mod`         | sì           | id di mod          | nessuno     | Il mod da rinominare. Un file senza `mod` viene registrato nel log e ignorato                               |
| `name`        | uno dei due  | testo              | nessuno     | Il nuovo nome del mod                                                                                       |
| `description` | uno dei due  | testo              | nessuno     | La nuova descrizione del mod nell'elenco dei mod                                                            |
| `requires`    | no           | elenco di stringhe | nessuno     | Id di mod, namespace del pacchetto o opzioni `config:` che devono essere presenti, come in ogni definizione |

Un file ha bisogno di almeno uno tra `name` e `description`. Un mod non caricato viene ignorato con una riga di log, e quando due file nominano lo stesso mod, quello successivo sostituisce il precedente. I file dei nomi mod sono una funzione del client RDPL, quindi sono disattivati quando l'opzione `vanillaClients` della configurazione del server è attiva.

### File HUD

`<namespace>/hud/*.json` (client RDPL)

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file disegna una riga di parti sull'HUD in gioco. Il client la disegna in base ai valori sincronizzati che riceve dal server, quindi uno script del server che imposta un valore sincronizzato sposta la barra. Per questo non gira alcuno script sul client, a meno che una parte sia di tipo `script`, vedi [Script HUD](#script-hud).

```json
{
  "anchor": "top_right", "offset": [-8, 8],
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "icon", "texture": "mypack:textures/gui/mana.png" },
    { "type": "bar", "value": "{mana}", "max": "{mana_max}", "color": "#3366FF", "width": 80 },
    { "type": "text", "text": "{mana} / {mana_max}" }
  ]
}
```

Le parti stanno in una riga, da sinistra a destra, con un piccolo spazio tra l'una e l'altra. Una `line` non occupa spazio nella riga. Le chiavi `x` e `y` di ogni parte la spostano dalla sua posizione. L'`offset` del file sposta tutta la riga dal suo ancoraggio. Una parte non valida viene registrata nel log e saltata, e un file senza parti valide viene registrato nel log e ignorato.

In `value` e `max`, un `{nome}` che è l'intero valore legge il numero sincronizzato di quel nome. In `text`, `{nome}` viene sostituito dal valore sincronizzato, e `{nome|fallback}` mostra il fallback finché non è impostato nulla.

Quattro valori sono integrati, e una parte li legge per nome in `value`, `max` e `text` come un valore sincronizzato. I controlli `show` del file non li vedono:

| Nome            | Valore                                                                                                                               |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `screen_width`  | La larghezza dello schermo in pixel scalati dalla GUI                                                                                |
| `screen_height` | L'altezza dello schermo in pixel scalati dalla GUI                                                                                   |
| `mouse_x`       | La posizione orizzontale del mouse in pixel scalati dalla GUI. Senza schermata aperta il mouse legge il centro dello schermo         |
| `mouse_y`       | La posizione verticale del mouse in pixel scalati dalla GUI, contata dall'alto. Senza schermata aperta legge il centro dello schermo |

Un valore sincronizzato con lo stesso nome non emerge mai: vince quello integrato.

Chiavi del file:

| Chiave     | Obbligatorio | Valore                                                                                              | Predefinito | Cosa fa                                                                                                                |
| ---------- | ------------ | --------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------- |
| `requires` | no           | elenco di stringhe                                                                                  | nessuno     | Id di mod, namespace del pacchetto o opzioni `config:` che devono essere presenti                                      |
| `anchor`   | no           | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right` | `top_left`  | Dove sta la riga sullo schermo. Ogni altro valore viene registrato nel log e il file è ignorato                        |
| `offset`   | no           | `[x, y]`, due numeri interi                                                                         | `[0, 0]`    | Sposta la riga dal suo ancoraggio, in pixel. Un numero diverso di valori viene registrato nel log e il file è ignorato |
| `show`     | no           | oggetto                                                                                             | sempre      | Quando la riga si mostra, con le chiavi di `show` qui sotto                                                            |
| `parts`    | sì           | elenco di oggetti                                                                                   | nessuno     | Le parti, disegnate da sinistra a destra. Vedi le chiavi delle parti più sotto                                         |

Chiavi di `show`. Senza `show` la riga è sempre mostrata, e ogni chiave viene verificata quando la riga viene disegnata:

| Chiave     | Obbligatorio | Valore                                          | Predefinito | Cosa fa                                                                                                                                                                                              |
| ---------- | ------------ | ----------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | no           | nome di valore sincronizzato                    | nessuno     | Il valore sincronizzato che le chiavi qui sotto verificano. Senza `synced` non verificano nulla                                                                                                      |
| `is`       | no           | testo, numero o vero/falso                      | nessuno     | Con `synced`: il valore deve essere uguale a questo                                                                                                                                                  |
| `isNot`    | no           | testo, numero o vero/falso                      | nessuno     | Con `synced`: il valore non deve essere uguale a questo                                                                                                                                              |
| `atLeast`  | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero, uguale o superiore a questo                                                                                                                           |
| `atMost`   | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero, uguale o inferiore a questo                                                                                                                           |
| `above`    | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero strettamente superiore a questo                                                                                                                        |
| `below`    | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero strettamente inferiore a questo                                                                                                                        |
| `set`      | no           | booleano                                        | `true`      | Con `synced`: `true` richiede che il valore sia impostato, anche da un predefinito. `false` mostra la riga solo mentre il valore non è impostato                                                     |
| `data`     | no           | una verifica o un elenco di verifiche           | nessuno     | Verifiche come nella sezione dei dati sincronizzati, ciascuna deve valere                                                                                                                            |
| `stage`    | no           | nome di fase, o un elenco                       | nessuno     | Mostrata solo mentre il client ha tutte le fasi elencate                                                                                                                                             |
| `notStage` | no           | nome di fase, o un elenco                       | nessuno     | Nascosta mentre il client ha una qualsiasi delle fasi elencate                                                                                                                                       |
| `holds`    | no           | id di oggetto, tag `#`, o `*`                   | nessuno     | Mostrata solo mentre la mano principale o quella secondaria tiene un oggetto che corrisponde                                                                                                         |
| `screen`   | no           | `none`, `any`, o un nome di classe di schermata | any         | `none` mostra solo con nessuna schermata aperta, `any` solo mentre ce n'è una aperta. Un nome di classe, come `GuiInventory`, corrisponde a quella schermata senza distinguere maiuscole e minuscole |

Chiavi delle parti. Ogni parte accetta `type` (obbligatorio), `x`, `y` (numeri interi, predefinito `0`) e `alpha` (da 0 a 1, predefinito `1`):

| Chiave      | Usata da                                     | Valore                                                                    | Predefinito                                                       | Cosa fa                                                                                                                                                 |
| ----------- | -------------------------------------------- | ------------------------------------------------------------------------- | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | ogni parte                                   | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line` o `script` | nessuno                                                           | Quale parte disegnare. Ogni altro valore viene registrato nel log e la parte è saltata. Una parte `script` accetta anche `script` o `scriptFile`        |
| `text`      | `text`                                       | testo con `{nome}` o `{nome\|fallback}`                                   | vuoto                                                             | Il testo disegnato. La sua larghezza è misurata dal testo                                                                                               |
| `texture`   | `icon` obbligatoria, `rectangle` facoltativa | percorso di texture, `namespace:percorso`                                 | nessuno                                                           | L'immagine disegnata. Un'icona senza texture viene registrata nel log e saltata. Un rettangolo con una texture disegna l'immagine invece del suo colore |
| `item`      | `item` obbligatoria                          | id di oggetto                                                             | nessuno                                                           | L'oggetto disegnato. Una parte `item` senza oggetto viene registrata nel log e saltata                                                                  |
| `value`     | `bar`                                        | numero, o `{nome}` per un numero sincronizzato                            | `0`                                                               | Quanto è piena la barra, rispetto a `max`                                                                                                               |
| `max`       | `bar`                                        | numero, o `{nome}` per un numero sincronizzato                            | `100`                                                             | Il valore che riempie la barra                                                                                                                          |
| `color`     | `bar`, `rectangle`, `line`                   | colore esadecimale                                                        | `#FFFFFF`                                                         | Il riempimento di una barra, il colore di un rettangolo o di una linea                                                                                  |
| `back`      | `bar`                                        | colore esadecimale                                                        | `#000000`                                                         | Lo sfondo dietro una barra                                                                                                                              |
| `from`      | `gradient`                                   | colore esadecimale                                                        | `#FFFFFF`                                                         | Il colore iniziale di un gradiente                                                                                                                      |
| `to`        | `gradient`; `line` obbligatoria              | colore esadecimale per un gradiente; `[x, y]` per una linea               | `#000000` per un gradiente                                        | Per una linea, il punto finale, relativo al posto della parte                                                                                           |
| `direction` | `gradient`                                   | `vertical` o `horizontal`                                                 | `vertical`                                                        | Il verso del gradiente. Ogni altro valore viene letto come `vertical`                                                                                   |
| `width`     | ogni parte tranne `text`                     | numero intero di pixel                                                    | barra `80`; icona, oggetto, rettangolo, gradiente `16`; linea `1` | La larghezza della parte                                                                                                                                |
| `height`    | ogni parte tranne `text` e `line`            | numero intero di pixel                                                    | barra `8`; le altre `16`                                          | L'altezza della parte                                                                                                                                   |

Un colore esadecimale si scrive come in ogni altro punto di una definizione, con o senza `#` iniziale.

### Eventi client

`assets/<namespace>/scripts/client/*.json` (client RDPL)

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Un evento client gira sul client. Ogni voce indica un tipo di evento e almeno un'azione: mostrare o nascondere elementi HUD, riprodurre un suono, aggiungere una riga di debug, impostare il colore di evidenziazione di un blocco, o eseguire uno script. Una voce senza nessuna di queste viene registrata nel log e ignorata. Un evento client non ha `runs` né `cooldown` e non invia nulla al server da solo: per una pressione usa un tasto, e per un messaggio il `rdpl.send` di uno script client.

```json
{ "event": "client_tick", "every": 10, "when": { "dimension": "minecraft:overworld" }, "hide": ["mypack:mana"] }
```

```json
{ "event": "debug_text", "line": "Mana {mana} / {mana_max}", "side": "right" }
```

```json
{ "event": "tooltip", "filter": { "item": "minecraft:clock" }, "scriptFile": "scripts/clock_tip.js" }
```

```json
{ "event": "client_event", "class": "net.minecraftforge.client.event.GuiScreenEvent$InitGuiEvent$Post", "script": "rdpl.actionbar('Opened ' + event.getGui().getClass().getSimpleName());" }
```

| Tipo              | Scatta                                                                                                                                                         |
| ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `client_start`    | Una volta, al primo tick del client dopo l'avvio del gioco. Non ha giocatore, quindi una voce con `when` non gira mai                                          |
| `client_login`    | Ogni volta che il client entra in un mondo                                                                                                                     |
| `client_logout`   | Quando il client esce da un mondo. Non ha giocatore, quindi una voce con `when` non gira mai                                                                   |
| `client_tick`     | Ogni `every` tick del client, per il giocatore. `every` vale `20` se non è indicato e deve essere almeno `1`                                                   |
| `debug_text`      | Ogni volta che viene costruita la schermata F3, mentre le info di debug sono mostrate. La sua `line` viene aggiunta a sinistra, o a destra con `side`          |
| `block_highlight` | Ogni volta che sta per essere disegnato il contorno di un blocco. La voce disegna una scatola del suo `color` con il suo `alpha` al posto del contorno vanilla |
| `tooltip`         | Ogni volta che viene costruito il tooltip di un oggetto, dopo le righe del pacchetto. Gira solo il suo script                                                  |
| `screen_open`     | Prima che si apra una schermata, mai per una schermata che si chiude. `"cancel"` impedisce l'apertura della schermata                                          |
| `key_press`       | Quando viene premuto il tasto di un file dei tasti, come lo sente il server. La voce indica il tasto in `key`                                                  |
| `client_event`    | Quando un evento Forge della classe in `class` viene pubblicato sul client, mentre c'è un giocatore                                                            |

`hud_draw` non è un tipo a sé: è una parte `script` di un file HUD, vedi [Script HUD](#script-hud). `screen_close` viene rifiutato al caricamento con `not available on this version yet`.

Un evento client accetta un `filter` con `dimension`, `item` per `tooltip`, e `block` e `item` per `block_highlight`. `every` conta solo su `client_tick`; su ogni altro tipo viene registrato nel log e ignorato.

Chiavi dell'evento client:

| Chiave       | Obbligatorio                | Valore                             | Predefinito | Cosa fa                                                                                                                              |
| ------------ | --------------------------- | ---------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | no                          | elenco di stringhe                 | nessuno     | Id di mod, namespace del pacchetto o opzioni `config:` che devono essere presenti                                                    |
| `event`      | sì                          | uno dei tipi qui sopra             | nessuno     | Il tipo di evento. Un tipo sconosciuto o mancante viene registrato nel log e la voce è ignorata                                      |
| `every`      | no                          | tick interi, almeno 1              | `20`        | Tick del client tra un'esecuzione e l'altra, solo per `client_tick`                                                                  |
| `filter`     | no                          | oggetto                            | tutti       | Le chiavi di filtro qui sopra                                                                                                        |
| `when`       | no                          | oggetto                            | nessuno     | Condizioni che il client può verificare. Una chiave che non riesce a leggere rifiuta la voce, e il log indica la chiave (vedi sotto) |
| `show`       | no                          | elenco di id di file HUD           | nessuno     | Mostra di nuovo questi elementi HUD, come `mypack:mana`                                                                              |
| `hide`       | no                          | elenco di id di file HUD           | nessuno     | Nasconde questi elementi HUD finché non parte uno `show` per lo stesso id                                                            |
| `sound`      | no                          | id di evento sonoro                | nessuno     | Riproduce questo suono. Un id non registrato viene registrato nel log una volta e non riproduce nulla                                |
| `volume`     | no                          | numero                             | `1.0`       | Il volume del suono                                                                                                                  |
| `pitch`      | no                          | numero                             | `1.0`       | L'intonazione del suono                                                                                                              |
| `line`       | `debug_text` obbligatoria   | testo con segnaposto `{nome}`      | nessuno     | La riga F3 aggiunta. Ammessa solo su `debug_text`, e obbligatoria lì                                                                 |
| `side`       | no                          | `left` o `right`                   | `left`      | In quale colonna F3 va la riga. Solo per `debug_text`                                                                                |
| `color`      | no                          | colore esadecimale                 | `#000000`   | Il colore della scatola. Solo per `block_highlight`                                                                                  |
| `alpha`      | no                          | numero da 0 a 1                    | `0.4`       | Il livello di trasparenza della scatola. Solo per `block_highlight`                                                                  |
| `script`     | no                          | testo                              | nessuno     | JavaScript inline da eseguire, vedi [Script client](#script-client). Non con `scriptFile`                                            |
| `scriptFile` | no                          | percorso                           | nessuno     | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                                            |
| `key`        | `key_press` obbligatoria    | id di tasto                        | nessuno     | Il tasto a cui la voce si mette in ascolto, come `mypack:board`. Solo per `key_press`                                                |
| `class`      | `client_event` obbligatoria | testo                              | nessuno     | Il nome completo della classe di evento da ascoltare, come in un `mod_event`. Solo per `client_event`                                |
| `bus`        | no                          | `forge`, `terrain_gen` o `ore_gen` | `forge`     | Il bus di eventi su cui viene pubblicata la classe. Solo per `client_event`                                                          |
| `subclasses` | no                          | booleano                           | `false`     | `true` esegue la voce anche per ogni classe di evento che estende `class`. Solo per `client_event`                                   |

Ogni chiave di `when` che il client non riesce a leggere rende la voce rifiutata, e il log la indica: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e le chiavi di squadra, punteggio e dieta. Una voce del genere viene registrata nel log come `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Le altre chiavi di `when` si usano come sul server. Un `when` con un `script` viene rifiutato anche lui: `a client event cannot use a when script, ignoring the entry`.

#### Script client

Una voce client con `script` o `scriptFile` lo esegue sul thread del client ogni volta che l'evento scatta, dopo che passano il `filter` e il `when` della voce. Lo script riceve l'oggetto [rdpl del client](#loggetto-rdpl-client), `player` (anche `null` dove indicato) e i valori del suo tipo:

| Tipo                                                           | Lo script riceve anche                                                                                                                                                  | Un risultato `"cancel"`                                                        |
| -------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------ |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nient'altro. `client_start` e `client_logout` non hanno giocatore, quindi `player` è `null`                                                                             | Salta `show`, `hide` e `sound` della voce                                      |
| `tooltip`                                                      | `item` (lo stack), `lines` (le righe del tooltip come elenco che lo script modifica sul posto), `advanced` (vero con F3+H attivo). `filter.item` sceglie l'oggetto      | Niente                                                                         |
| `screen_open`                                                  | `screen` (il nome semplice della classe della nuova schermata, come `GuiInventory`) e `title` (il nome del contenitore per una schermata contenitore, altrimenti vuoto) | La schermata non si apre, e le voci successive non girano                      |
| `key_press`                                                    | `key` (l'id del tasto)                                                                                                                                                  | Salta `show`, `hide` e `sound` della voce                                      |
| `debug_text`                                                   | `left` e `right`, gli elenchi di righe che il pacchetto aggiunge alle colonne F3. Contengono solo le righe del pacchetto, prima quelle `line`, anche con BetterF3       | Niente                                                                         |
| `block_highlight`                                              | `pos` e `state` del blocco guardato                                                                                                                                     | Nasconde la scatola. Senza, resta la scatola che la voce disegnerebbe comunque |
| `client_event`                                                 | `event`, l'oggetto evento. La voce viene saltata finché non c'è un giocatore                                                                                            | Annulla l'evento quando può essere annullato                                   |

Uno script di una voce con `show`, `hide` o `sound` gira per primo, e quelle azioni seguono a meno che non abbia restituito `"cancel"`.

#### Script HUD

Una parte di tipo `script` di un file HUD disegna con il codice. Il `show` della riga decide ancora se viene disegnata, e una parte `script` non occupa spazio nella riga.

```json
{
  "anchor": "top_left",
  "show": { "synced": "mana", "above": 0 },
  "parts": [
    { "type": "script", "script": "draw.bar(4, 4, width, 6, rdpl.synced('mana'), rdpl.synced('mana_max'), '#3366FF', '#000000'); draw.text('Mana', 4, 14, '#FFFFFF');" }
  ]
}
```

Una parte `script` accetta `script` o `scriptFile`. Una voce `hud_draw` in `scripts/client` viene rifiutata al caricamento. Lo script riceve `width` e `height` (la dimensione dello schermo) e `draw`, che funziona solo durante quella esecuzione ed è un errore di script dopo di essa:

| Chiamata                                                 | Cosa disegna                                                          |
| -------------------------------------------------------- | --------------------------------------------------------------------- |
| `draw.text(text, x, y, color)`                           | Il testo in quel punto, in un colore esadecimale                      |
| `draw.bar(x, y, width, height, value, max, color, back)` | Una barra riempita `value` su `max` con `color`, su uno sfondo `back` |
| `draw.icon(texture, x, y, width, height)`                | L'immagine di un percorso di texture, `namespace:path`                |
| `draw.item(item, x, y)`                                  | L'oggetto di quell'id, 16 pixel                                       |
| `draw.rect(x, y, width, height, color, alpha)`           | Un rettangolo pieno, con `alpha` da 0 a 1                             |

Le chiamate sono in ordine, quindi una successiva disegna sopra una precedente. `x` e `y` sono pixel dall'angolo in alto a sinistra dello schermo, non dall'`anchor` del file.

### Script dei registri

`<namespace>/scripts/registries/*.json`

Il nome del file lo scegli tu, viene letta solo la cartella e più file si sommano. Uno script di registro aggiunge oggetti a un registro del gioco mentre il gioco si carica, cosa che un pack non può fare altrimenti. Richiede che la categoria `content` abbia `load` attivo e `vanillaClients` disattivo, come per blocchi e oggetti.

```json
{
  "registry": "minecraft:items",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Food = java("net.minecraft.item.ItemFood");
registry.register("mypack:script_food", new Food(4, 0.3, false));
```

| Chiave       | Obbligatorio  | Valore             | Predefinito | Cosa fa                                                                                                  |
| ------------ | ------------- | ------------------ | ----------- | -------------------------------------------------------------------------------------------------------- |
| `requires`   | no            | elenco di stringhe | nessuno     | ID di mod, namespace dei pack o opzioni `config:` che devono essere presenti, come in ogni definizione   |
| `registry`   | sì            | nome del registro  | nessuno     | Il registro a cui aggiungere, indicato come lo chiama Forge, come `minecraft:items` o `minecraft:blocks` |
| `script`     | una delle due | testo              | nessuno     | JavaScript inline da eseguire                                                                            |
| `scriptFile` | una delle due | percorso           | nessuno     | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                |

Lo script gira una volta, quando quel registro si apre per la registrazione, dopo che ogni mod ha registrato i propri oggetti. Riceve due valori:

- `registry` ha un solo metodo, `register(name, object)`, che aggiunge `object` sotto `name`.
- `java(className)` restituisce una classe Java per nome completo, così lo script può costruire l'oggetto. Ogni tipo di script lo riceve, non solo gli script di registro. Una classe che non esiste fallisce con `The class <name> was not found`.

Lo script non riceve `rdpl`, perché nessun mondo esiste ancora.

`register` registra un messaggio nel log e non registra l'oggetto, e lo script prosegue, nei casi seguenti:

- L'oggetto non è il tipo che il registro contiene: `is not a <type>, not registering it`.
- Il nome non è nel namespace del pack: `is not in the pack namespace <namespace>, not registering it`.
- Il nome è già preso: `is already registered in <registry>, skipping it`.
- Il registro stesso rifiuta l'oggetto: `could not be registered`.

Un successo registra `Script <name> registered <id> in <registry>`.

La voce stessa viene registrata nel log e ignorata nei casi seguenti:

- `registry` manca: `needs a registry`.
- Non ha uno script: `needs script or scriptFile`.
- Nessuna mod fornisce il registro: `no mod provides the registry '<name>', ignoring it`.

Uno script di registro che fallisce o supera il limite di tempo viene spento fino al prossimo ricaricamento. Un oggetto registrato così ha solo ciò che lo script gli ha dato, quindi un blocco o un oggetto ha ancora bisogno del proprio modello, della texture e delle voci lang.

### Script in qualsiasi definizione

Molte definizioni accettano uno script accanto alla propria chiave di funzione, sempre con le stesse quattro chiavi di script:

- `script`: lo script come testo, scritto in linea.
- `scriptFile`: il percorso di un file `.js` sotto `scripts/`, come `"scriptFile": "scripts/greet.js"`. Indica `script` oppure `scriptFile`, non entrambi.
- `args`: un oggetto di valori che lo script legge come `args`. Uno stesso script può servire molte voci, ciascuna con i propri valori.
- `include`: un elenco di percorsi `.js` eseguiti per primi, nello stesso ambito, così le loro funzioni sono disponibili allo script. Uno mancante registra `Script <id> not found` una volta sola.

Le chiavi si presentano in due forme. Nella forma a oggetto, una chiave che accetta un id di funzione accetta anche un oggetto con `runs` e le chiavi di script:

```json
{
  "wins": {
    "runs": "mypack:give_reward",
    "scriptFile": "scripts/reward.js",
    "args": { "tier": 2 },
    "include": ["scripts/common.js"]
  }
}
```

Nella forma piatta, l'oggetto ha già la sua chiave di funzione, `runs` (per la scadenza di un cancello, `function`), e le quattro chiavi di script stanno accanto ad essa nello stesso oggetto:

```json
{
  "runs": "mypack:greet",
  "scriptFile": "scripts/greet.js",
  "args": { "tier": 2 }
}
```

| Dove                              | Chiavi                                        | Forma   |
| --------------------------------- | --------------------------------------------- | ------- |
| Dialogo                           | `opens`, `closes`                             | Oggetto |
| Ordine di lavoro                  | `wins`                                        | Oggetto |
| Impostazioni del modello di mondo | `pregenRuns`, `resetRuns`                     | Oggetto |
| Incursione                        | `starts`, `onWave`, `wins`, `loses`           | Oggetto |
| Squadra                           | `leadRuns`                                    | Oggetto |
| Esito del gioco da tavolo         | `wins`, `loses`, `draws`                      | Oggetto |
| Mazzo, una voce per carta         | `runs`                                        | Oggetto |
| Esposizione                       | `onClear`, e `onEnter` di un livello          | Oggetto |
| Reazione di fluido                | `function`                                    | Oggetto |
| Regola di zona                    | `enter`, `leave`                              | Oggetto |
| Razzo                             | `detonate`                                    | Oggetto |
| File di grado dei mob             | `runs`                                        | Piatta  |
| File di regola di danno           | `runs`                                        | Piatta  |
| File di scambio di spawn          | `runs`                                        | Piatta  |
| File di pianificazione            | `runs`                                        | Piatta  |
| Livello di varietà del cibo       | `runs`                                        | Piatta  |
| Voce di fase di entità            | `runs` e `leaveRuns`, uno script per entrambi | Piatta  |
| Carta                             | `runs`                                        | Piatta  |
| Risposta di dialogo               | `runs`                                        | Piatta  |
| Regola di drop di blocco          | `runs`                                        | Piatta  |
| Voce di drop di mob               | `runs`                                        | Piatta  |
| Scadenza di cancello              | `function`, dentro `onExpire`                 | Piatta  |
| Comando del pacchetto             | `runs`                                        | Piatta  |

Quando sono indicate sia una funzione sia uno script, prima parte la funzione, poi lo script. Una carta, una risposta di dialogo e una scadenza di cancello fanno eccezione: lì lo script parte per primo, e quando restituisce `"cancel"` la funzione non parte.

Un `when` di una carta, di un cancello, di una zona, di una regola di craft, dell'inizio o di una risposta di dialogo, di un drop di blocco, di un drop di mob o del loot di un giocatore accetta anche un membro `script`, accanto alle sue chiavi JSON. Lo script restituisce true o false, e la condizione vale solo quando restituisce true. Per un drop di mob, `when` giudica il mob, che lo script vede come `entity`.

Uno script che restituisce `"cancel"` annulla l'evento dove il suo innesco può essere annullato: una regola di danno (nessun danno), una scadenza di cancello (il giocatore resta per il resto di quella permanenza), una carta, una risposta di dialogo (rifiutata, e il nodo viene disegnato di nuovo), uno script di drop di blocco o di mob (i drop vengono cancellati) e una regola di craft (il craft viene rifiutato).

Uno script che fallisce vale come nessuna modifica, così uno script rotto non rompe la definizione intorno a sé. Ogni fallimento registra un errore con la traccia dello stack dello script, fino al `errorLogLimit` impostato nella config della mod; dopo, gli errori dello script non vengono più registrati fino al ricaricamento successivo. Un ricaricamento azzera insieme `memory`, le funzioni pianificate e gli script compilati.

### Dove vanno i file degli script

Tutto ciò che riguarda gli script sta sotto la cartella `scripts/` del pack. Le voci di evento vanno in `scripts/events/`. Un file `.js` può stare ovunque sotto `scripts/`, e si indica con il suo percorso nel pack, quindi `"scriptFile": "scripts/trophy_altar.js"` legge `<namespace>/scripts/trophy_altar.js`. Un oggetto indica il suo script allo stesso modo, con `script` o `scriptFile` (vedi [Oggetti](03-blocks-and-items-2.md#oggetti)), e lo stesso vale per un comando del pack (vedi [Comandi del pacchetto](11-reference.md#comandi-del-pacchetto)).

Uno script di oggetto viene eseguito sul server quando un giocatore fa clic destro con l'oggetto. Riceve `rdpl`, `item` (la pila nella mano che ha fatto clic), `hand` (la stringa `MAIN_HAND` o `OFF_HAND`), `player`, `pos` (il blocco cliccato, o il blocco in cui sta il giocatore per un clic in aria) e `facing` (la faccia cliccata, o la direzione in cui guarda il giocatore per un clic in aria, come testo come `north` o `up`). Un risultato `"cancel"` salta solo il `cooldown` dell'oggetto. Il clic destro avviene comunque.

Uno script di comando riceve `rdpl`, `sender` (vedi [Comandi del pacchetto](11-reference.md#comandi-del-pacchetto) per i suoi metodi) e una variabile per ogni argomento.

Le voci degli script client vanno in `scripts/client/`, e i loro file `.js` stanno sotto `scripts/` come gli altri, indicati da `scriptFile` allo stesso modo. Li legge il client, non il server, e fanno parte degli [Eventi client](#eventi-client). Un file HUD può indicare anche uno script per una parte, vedi [Script HUD](#script-hud). F3+T li ricarica: riscansiona i pack, svuota gli script compilati, i conteggi dei fallimenti, la `memory()` del client e le funzioni programmate, e rilegge i file.

### L'oggetto rdpl

Uno script raggiunge il gioco tramite `rdpl`. I suoi membri:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
if (rdpl.world.biome(pos.getX(), pos.getY(), pos.getZ()) == "minecraft:desert" && rdpl.season(0) == "summer") { rdpl.actionbar("The sand burns"); }
rdpl.actionbar("Carrying " + rdpl.weight(player) + " of " + rdpl.weightLimit(player));
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membro                                                           | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                                         | Il giocatore, o `null` quando l'evento non ne ha uno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `level`                                                          | Il mondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `runCommand(command)`                                            | Esegue un comando come il giocatore, o alla spawn del mondo quando non c'è un giocatore, al livello di permesso `scriptLevel` impostato nella configurazione (2 per impostazione predefinita). Restituisce `true` in caso di successo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `give(item, count)`                                              | Dà al giocatore una quantità di un oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `actionbar(text)`                                                | Mostra un testo sulla barra delle azioni del giocatore. Non fa nulla quando non c'è un giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `cooldown(item, time)`                                           | Mette l'oggetto in cooldown per il giocatore, per quel tempo: un numero di tick, o un testo come `"500ms"` o `"1.5s"` (vedi `schedule`). Non fa nulla quando non c'è un giocatore. Un oggetto sconosciuto, o un tempo che non è un numero né un testo del genere, genera un errore di script, con o senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `card(id, "key=value", ...)`                                     | Mostra una carta con gli argomenti dati. Restituisce false per un id di carta sconosciuto o quando non c'è un giocatore, true altrimenti. Un argomento che non è `key=value` viene ignorato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `schedule(time, function)`                                       | Esegue la funzione dopo quel tempo, e mai prima di 1 tick. Il tempo è un numero di tick, o un testo con un numero e `ms` o `s`, come `"500ms"` o `"0.3s"`, che può avere decimali. Il testo conta 20 tick al secondo e arrotonda per eccesso, quindi `"3s"` vale 60 tick, `"500ms"` vale 10, `"0.3s"` vale 6 e `"1ms"` vale 1. Qualsiasi altro testo, come `"junk"`, è un errore di script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, e non viene programmato nulla. Al massimo 1000 funzioni possono attendere alla volta, e le altre vengono scartate. Un ricaricamento o lo scaricamento dell'overworld svuota la coda. Una funzione programmata da un evento con un giocatore viene scartata se quel giocatore non è online quando scade                                                                                                                |
| `data()`, `data(player)`, `teamData(name)`                       | Un archivio salvato con `get`, `set`, `has` e `remove`. Contiene testi, numeri, `true`/`false`, oggetti, array, pile di oggetti e compound NBT, ed è conservato nel salvataggio del mondo. `get` restituisce un oggetto o un array come copia nuova, quindi modificalo e richiama di nuovo `set` per mantenere la modifica; una pila torna come pila di oggetto. `set` genera un errore di script, indica la chiave e mantiene il vecchio valore quando il valore contiene una funzione o un altro oggetto Java, un oggetto con la chiave `rdpl_type`, un oggetto che contiene se stesso, più di 16 livelli di annidamento, o più di 64 KB una volta salvato. Un numero viene salvato come numero, mai come byte. `data()` è quello del mondo, `data(player)` del giocatore, `teamData(name)` di una squadra. `data()` e `teamData` restituiscono `null` quando il mondo non ha uno storage, e `data(player)` genera un errore di script quando non c'è un giocatore |
| `stack(item, count)`, `stack(item, count, meta)`, `stack(saved)` | Crea una pila di oggetti da un id come `minecraft:diamond` e una quantità, con un valore di metadati come terzo argomento, oppure da un compound che il `save()` di una pila ha restituito. Un oggetto sconosciuto, una quantità sotto 1 o un compound salvato vuoto genera un errore di script. La pila ha tutti i metodi di una pila di oggetti, e il suo `save()` restituisce il suo compound NBT, che `stack(saved)` riporta alla stessa pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `clearData(scope)`                                               | Svuota un archivio salvato. L'ambito è `"world"`, `"player"` per il giocatore per cui gira lo script, o `"team:<name>"`. Qualsiasi altro ambito genera un errore di script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `sync(name, value)`                                              | Imposta un valore sincronizzato per il giocatore, o per il mondo quando l'evento non ha un giocatore. Il valore è un testo, un numero o true/false. Restituisce true quando viene impostato e false quando le regole di sincronizzazione lo rifiutano, con il motivo nel log. Qualsiasi altro valore genera un errore di script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncTo(player, name, value)`                                    | Lo stesso per un altro giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `syncAll(name, value)`                                           | Lo stesso per il mondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unsync(name)`                                                   | Rimuove il valore del giocatore, o quello del mondo quando l'evento non ha un giocatore. Restituisce true quando ce n'era uno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `unsyncFor(player, name)`                                        | Uguale a `unsync`, per un altro giocatore. Restituisce `true` quando c'era un valore da rimuovere                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `unsyncAll(name)`                                                | Uguale a `unsync`, per il mondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `syncedFor(player, name)`                                        | Uguale a `synced`, per un altro giocatore: il suo valore proprio, poi quello della sua squadra, poi quello del mondo, poi il predefinito. Restituisce `null` quando non ne è impostato nessuno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `synced(name)`                                                   | Restituisce il valore come lo vede una lettura: il valore proprio del giocatore, poi quello della sua squadra, poi quello del mondo, poi il predefinito. Quando l'evento non ha un giocatore, il valore del mondo, poi il predefinito. Restituisce `null` quando non ne è impostato nessuno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)`             | Controlla, aggiunge o rimuove uno stage: uno stage di GameStages oppure un tag sul giocatore, a seconda del provider di stage scelto dal pack (vedi [Opzioni del pack](02-how-packs-work.md#opzioni-del-pack)). Senza un giocatore, `hasStage` restituisce false e gli altri due non fanno nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `score(objective)`, `setScore(objective, value)`                 | Legge o imposta il punteggio del giocatore su un obiettivo dello scoreboard. Senza un giocatore, `score` restituisce 0 e `setScore` non fa nulla. `setScore` genera un errore di script per un obiettivo sconosciuto, con o senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `team()`                                                         | Il nome della squadra del giocatore, o una stringa vuota quando il giocatore non ne ha una o non c'è un giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `joinTeam(name)`                                                 | Mette il giocatore nella squadra con quel nome del pacchetto, come fa l'entrata nella squadra stessa, così le carte `team_joined` e `team_left` e gli eventi `team_join` e `team_leave` scattano. Restituisce `false` per un nome che nessun pacchetto definisce o quando non c'è un giocatore, altrimenti `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `teamScore(objective)`                                           | Il punteggio della squadra del giocatore su un obiettivo della scoreboard. Restituisce 0 per un obiettivo sconosciuto, un giocatore senza squadra o senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `addScore(objective, points)`                                    | Accredita punti al giocatore su un obiettivo di punteggio del file `scores` di un pacchetto, come fa un'uccisione o una carta, così si applicano `individuals`, `teamTotals`, `ends` e le dimensioni della regola, e un round che raggiunge il suo punteggio finisce. Non fa nulla per un obiettivo che nessun pacchetto segna, a round concluso o senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `roundRunning()`                                                 | `true` mentre un round è in corso che finisce e blocca le sue squadre; `false` tra un round e l'altro e quando nessun round lo fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rank(entity)`                                                   | La chiave del rango mob che l'entità ha sorteggiato, come `mypack:elite`, o una stringa vuota quando non ne ha uno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `dialog(id)`                                                     | Apre per il giocatore il dialogo con quell'id, senza parlante. Restituisce `false` per un id di dialogo sconosciuto o quando non c'è un giocatore, altrimenti `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `run(kind, id, args)`                                            | Avvia per il giocatore una carta, un dialogo, un cancello, un comando, un round o una zona. `args` è un oggetto di coppie `key` e `value` che una carta riceve; gli altri tipi lo ignorano. Restituisce `false`, e registra il motivo, quando il pack non conserva quell'id o quando serve un giocatore che manca. Ogni altro tipo registra `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `loot(table)`                                                    | Tira la loot table con quell'id, come `minecraft:chests/simple_dungeon`, nella posizione del giocatore (lo spawn del mondo senza giocatore), e restituisce le pile come elenco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `def(kind, id)`                                                  | Il JSON caricato di una definizione di quel tipo, come `cards` o `dialogs`, in sola lettura. L'oggetto è congelato, quindi si cambia una copia. Dà `undefined`, e registra il motivo, per un tipo sconosciuto, un file mancante o non valido, o quando nessuno script è in esecuzione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `emit(name, values)`                                             | Lancia l'evento di script `pack:<name>` per le voci in `scripts/events` che lo nominano, con `values` come loro associazioni. Restituisce `true` quando una di esse annulla, `false` altrimenti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `isDisabled(itemId)`                                             | `true` quando [Blocchi e oggetti disabilitati](04-crafting-loot-and-trade.md#blocchi-e-oggetti-disattivati) disabilita l'oggetto nella dimensione in cui gira lo script. Accetta un id come `minecraft:wool` o `minecraft:wool:5`; un id che nessun oggetto ha viene registrato nel log e dà `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hearts()`                                                       | I cuori del giocatore secondo le regole dei cuori, come `10`, `0` senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `grantHearts(id)`                                                | Concede al giocatore la ricompensa o la perdita di cuori con quell'`id`, ignorando il suo `when`. Restituisce true quando è stata concessa, false quando non esiste una voce così, quando è una voce `while_met` o quando è raggiunto il suo limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gate(name)`                                                     | Il cancello con quella chiave o nome di file, oppure un errore di script se non ce n'è. Il suo `open()` è true quando il cancello ammette il giocatore dell'evento; `grant(player)` lo apre per un giocatore e `revoke(player)` lo richiude, come fanno `/rdplserver gate grant` e `revoke`. `grant` restituisce false per un cancello di squadra quando il giocatore non ha una squadra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hasAdvancement(id)`                                             | Vero quando il giocatore ha il progresso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `weight(player)`                                                 | Il peso trasportato dal giocatore secondo la regola dei pesi degli oggetti, come lo conta la barra del peso. 0 quando non sono definiti pesi, o per un giocatore che la regola non conta, come uno in modalità creativa a meno che `creative` non sia impostato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `weightLimit(player)`                                            | Il limite di peso del giocatore, bonus inclusi. 0 quando non sono definiti pesi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.scan(player, match)`                                      | Conta gli oggetti corrispondenti nell'inventario del giocatore e nelle shulker box che contiene. `match` è un id di oggetto, una forma `#`, o una funzione che riceve ogni pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.scanAt(x, y, z, match)`                                   | Lo stesso conteggio, per il blocco contenitore in quella posizione. 0 in un claim in cui il giocatore non può costruire, mentre `respectClaims` è attivo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `world.capability(x, y, z, type)`                                | Restituisce il gestore del blocco in quella posizione per `type`, che è `"items"`, `"fluids"` o `"energy"`. Chiede prima al blocco senza lato, poi con ciascuno dei sei lati. `"items"` accetta anche qualsiasi blocco con inventario semplice. Restituisce `null` quando il blocco non è caricato, non ha quel gestore, si trova in un claim in cui il giocatore non può costruire mentre `respectClaims` è attivo, o `type` è altro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `world.scanAt(who, match)`                                       | Lo stesso conteggio, per l'archivio di oggetti di un'entità. `who` è l'entità o il suo UUID come testo. Restituisce 0 quando l'entità non è caricata o non ha un archivio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.capability(who, type)`                                    | Come la forma con posizione, per l'archivio di un'entità: `who` è l'entità o il suo UUID come testo, e `type` è `"items"`, `"fluids"` o `"energy"`. Restituisce `null` quando l'entità non è caricata o non ha un archivio di quel tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.biome(x, y, z)`                                           | L'id del bioma nella posizione, come `minecraft:plains`. Restituisce `null` quando la posizione non è caricata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `world.caveRegion(x, y, z)`                                      | La chiave della regione di caverna nella posizione, come `mypack:crystal`. Restituisce `null` fuori da ogni regione di caverna o quando la posizione non è caricata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `world.nearest(kind, x, y, z)`                                   | La struttura più vicina di quel tipo, come oggetto con `x`, `y` e `z`, oppure `null`. `kind` è il nome di una struttura piazzata da RDPL, gli stessi nomi che accetta `/rdpl goto`. Legge solo i luoghi che RDPL ha già registrato, quindi non cerca mai nel mondo; le strutture vanilla si trovano con `/locate`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.inStructure(x, y, z, id)`                                 | `true` quando la posizione è dentro la struttura, o entro 32 blocchi da una piazzata. `id` è il nome di una struttura vanilla o il nome di una struttura piazzata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `world.dimension()`                                              | Una vista di sola lettura dei tratti della dimensione del mondo con `beds`, `respawn`, `respawnDimension`, `spawning`, `nether`, `dayLength`, `environments` (i nomi degli ambienti attivi) e `season` (il nome della stagione, o `null`). Una dimensione senza definizione riporta i valori vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `playIntro()`                                                    | Riproduce l'introduzione al mondo per il giocatore, con i file la cui `when` e `requires` valgono per lui, anche uno con `once` che ha già visto. Restituisce `true` quando parte. Restituisce `false` senza giocatore, quando il giocatore sta già leggendo un'introduzione, su un client vanilla, o quando nessun file si applica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environment(dimension)`                                         | I nomi degli ambienti attivi della dimensione con quell'id, come `["default", "storm"]`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `season(dimension)`                                              | Il nome della stagione attuale della dimensione con quell'id, oppure `null` quando non ha stagioni                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `world.placeStructure(template, x, y, z)`                        | Piazza un modello di struttura nella posizione. Restituisce false quando non esiste quel modello, oppure, con `respectClaims` attivo, quando una parte di esso si trova in un claim in cui il giocatore non può costruire                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.summon(id, x, y, z, nbt)`                                 | Fa comparire un'entità nella posizione, con NBT facoltativo. Un NBT non valido genera un errore di script (`Bad entity NBT`), e la chiamata restituisce false quando l'entità non può essere creata oppure, con `respectClaims` attivo, quando la posizione si trova in un claim in cui il giocatore non può costruire. Con NBT vuoto, un mob riceve anche la stessa preparazione iniziale di uno spawn naturale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

#### L'oggetto rdpl client

Uno script client riceve un `rdpl` più piccolo. I membri del server `data`, `runCommand`, `give`, `summon` e `sync`, e il resto della tabella sopra, non esistono lì, e chiamarne uno è un errore di script che lo nomina.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note.pling"); });
```

| Membro                              | Cosa fa                                                                                                                                                                               |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`, `level`                   | Il giocatore e il mondo del client, solo in lettura. `player` è `null` per `client_start` e `client_logout`                                                                           |
| `synced(name)`                      | Il valore sincronizzato che il server ha inviato a questo client, o `null` se non è impostato                                                                                         |
| `memory()`                          | Una mappa tenuta per tutto il client, condivisa da ogni script client. Un ricaricamento e l'uscita da un mondo la svuotano                                                            |
| `keyDown(key)`                      | Vero mentre quel tasto è tenuto premuto, col nome che usa un file dei tasti, come `key.keyboard.left.shift`. Un nome sconosciuto dà falso                                             |
| `actionbar(text)`                   | Mostra il testo nella barra delle azioni                                                                                                                                              |
| `toast(title, text)`                | Mostra un toast con quel titolo e quel testo                                                                                                                                          |
| `sound(id)`                         | Riproduce l'evento sonoro a volume pieno e intonazione normale. Un id non registrato viene registrato nel log e non riproduce nulla                                                   |
| `send(name, values)`                | Invia un messaggio al server, vedi [Messaggi da un client](#messaggi-da-un-client)                                                                                                    |
| `schedule(ticks, function)`         | Esegue la funzione dopo quel numero di tick del client, e mai prima di 1. Accetta gli stessi tempi di `schedule` del server. Un ricaricamento e l'uscita da un mondo svuotano la coda |
| `implement(interfaceName, methods)` | Uguale al server, per una classe Java che si aspetta un listener. La chiamata gira sul thread del client, sotto il limite di 5 ms                                                     |

`java(className)` c'è anche, come sul server. Le chiamate di disegno non sono su `rdpl`: uno script HUD le riceve come `draw`, vedi [Script HUD](#script-hud).

### Cosa raggiunge uno script

Ogni script riceve `java(className)`: uno script di evento, di oggetto, di funzione di comando, una funzione programmata, uno script di registro e uno script `calls`. Restituisce la classe con quel nome completo, come `net.minecraft.item.ItemFood`, così lo script può chiamarne i metodi statici o costruire un oggetto con `new`. Può caricare qualsiasi classe del classpath del gioco, senza lista di consenso, e nessuna classe viene rifiutata, `java.lang.Runtime` e gli oggetti di riflessione compresi. Se la classe non è ancora caricata, la chiamata la carica e la inizializza. Un nome che non è una classe fallisce con `The class <name> was not found`. Una classe che dipende da una classe non presente su questo lato, come una classe i cui metodi citano tipi solo client caricata su un server, fallisce con `The class <name> cannot be used on this side`, indicando la classe mancante, e il server continua a girare. `Packages` non esiste in nessuno script.

`rdpl.implement(interfaceName, methods)` restituisce un oggetto Java che implementa l'interfaccia con quel nome completo, così uno script può passare un listener a una classe Java che ne richiede uno. `methods` è un oggetto le cui proprietà funzione sono i metodi dell'interfaccia, come `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Una chiamata all'oggetto esegue la funzione corrispondente sul thread del server, con lo stesso limite di tempo e budget di tick di ogni altra esecuzione di script. Gli argomenti arrivano alla funzione come valori di script, e il suo risultato viene convertito nel tipo di ritorno del metodo. Un metodo che l'oggetto non ha esegue il metodo predefinito dell'interfaccia quando ne ha uno, altrimenti restituisce il valore zero del suo tipo di ritorno (0, false o null) e scrive una riga nel log. `equals`, `hashCode` e `toString` agiscono sull'oggetto stesso. Una chiamata da un thread diverso da quello del server non esegue lo script, restituisce il valore zero e scrive una riga nel log. Una funzione che lancia un'eccezione viene registrata come qualsiasi errore di script, e la chiamata restituisce il valore zero.

### Limiti

- Un'esecuzione si ferma dopo 50 ms, e l'errore nel log indica lo script. Il motore controlla l'orologio ogni 10000 istruzioni, quindi un'esecuzione può superare il limite di poco.
- Un `try`/`catch` non può tenere in vita un'esecuzione oltre questo limite.
- Gli errori vengono registrati con il percorso nel pack dello script. Non fanno mai crashare il gioco.
- `every` e i filtri vengono controllati prima che uno script venga eseguito, quindi gli eventi che non corrispondono costano quasi nulla.
- Gli script vengono compilati una volta e tenuti in cache fino a `/rdplserver reload`.
- Uno script client si ferma dopo 5 ms per esecuzione. Non c'è un'impostazione per questo, e vale lo stesso controllo dell'orologio ogni 10000 istruzioni, quindi può superare il limite di poco.
- Uno script che fallisce o supera il tempo limite tre volte di seguito viene spento fino al prossimo ricaricamento. Una corsa pulita riparte il conteggio, e i fallimenti contano contro lo script, quindi uno script `tooltip` che fallisce a ogni passaggio del mouse si spegne dopo tre passaggi. Sul server, `disableOnError` stabilisce quali tipi lo fanno.
- Uno script client che viene spento, o che fallisce, viene solo registrato in `logs/rdpl.log` della cartella di esecuzione del client. Nessuno viene avvisato in chat.
- Un messaggio inviato con `rdpl.send` è al massimo di 2048 byte di JSON sotto un nome di al massimo 96 caratteri, e il server ne accetta uno per giocatore ogni `every` tick. Vedi [Messaggi da un client](#messaggi-da-un-client).

### Impostazioni dello script

*scripts*

Questi si trovano nella categoria `scripts` del config, e `scriptLevel` in `commands`. `commandLevels` non è nella configurazione: va nei `settings` di un [modello di mondo](06-the-world-1.md#modelli-di-mondo).

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  },
  "commands": {
    "scriptLevel": 2
  }
}
```

| Chiave                  | Valore                               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------------- | ------------------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | elenco di tipi di evento, o `none`   | vuoto       | I tipi che disattivano uno script fino al prossimo ricaricamento quando fallisce o dura troppo. Vuoto mantiene il predefinito: ogni tipo tranne `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. `none` non disattiva nessuno script. Un elenco sostituisce l'insieme predefinito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `errorLogLimit`         | numero intero, `0` per nessun limite | `0`         | Quanti errori il log riporta per uno script. Al limite una riga dice che lo script ha registrato quel numero, e i suoi errori successivi non vengono registrati fino al prossimo ricaricamento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `timeLimitMs`           | millisecondi, almeno 1               | `50`        | Quanto può durare una singola esecuzione di uno script prima che venga fermata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tickBudgetMs`          | millisecondi, `0` per nessun limite  | `0`         | Il massimo che tutti gli script insieme possono usare in un tick del server. Un'esecuzione che partirebbe oltre quel punto attende il tick successivo, e le funzioni pianificate in scadenza aspettano in coda                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxScheduledPerScript` | numero intero, `0` per nessun limite | `0`         | Quante funzioni pianificate uno script può avere in attesa alla volta. Quelle in più vengono scartate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `respectClaims`         | `true` o `false`                     | `false`     | `true`: `placeStructure`, `summon`, la forma con posizione di `capability` e di `scanAt` rifiutano un punto dentro un claim in cui il giocatore dello script non può costruire. Senza giocatore, qualsiasi claim rifiuta. `false` ignora i claim                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `commands.scriptLevel`  | da `0` a `4`                         | `2`         | Il livello di permesso con cui `rdpl.runCommand` esegue il suo comando. `2` lascia eseguire ciò che può eseguire un blocco di comando, `4` qualsiasi cosa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `commandLevels`         | elenco di `name=level`               | vuoto       | Si imposta nei `settings` di un modello di mondo, come `["gate=3", "weight own=0", "talk open=2"]`. Il livello di permesso di ciascuna parte di `/rdplserver`, una voce `name=level` per parte, sulla scala che usa `goto`: `4` chiude una parte a tutti, `3` a un operatore, `2` anche a un blocco di comando, `0` a chiunque. Una parte non elencata mantiene il proprio livello: `2` per `card`, `data`, `portway`, `environment`, `season`, `portal` e `talk open`, `0` per `intro`, `team`, `round`, `game`, `sneak`, `talk` e `weight own`, cioè il semplice `/rdplserver weight` che legge il proprio peso, l'impostazione `commandLevel` dei claim per `claim`, `unclaim` e `claims`, e `3` per ogni altra. `goto` e `game` mantengono `gotoLevel` e `gameLevels`. Il completamento con Tab offre solo le parti che un mittente può eseguire |

## Il livello di controllo

*controllo*

Tutto ciò che ferma o modifica la generazione è raggruppato, e ogni gruppo ha una chiave nella categoria `control` della configurazione, con tre valori:

| Valore    | Cosa significa                                                                            |
| --------- | ----------------------------------------------------------------------------------------- |
| `default` | Decide il pack. I valori predefiniti di questa mod riempiono ciò che il pack lascia fuori |
| `global`  | Le impostazioni del pack vengono ignorate e si usano i valori predefiniti di questa mod   |
| `off`     | Il gruppo è disattivato del tutto e nessun pack può attivarlo                             |

I gruppi sono `ores`, `biomes`, `generators`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` e `server`.

Le impostazioni si risolvono **bioma → modello di mondo → predefinito**. La configurazione decide solo chi vince; le impostazioni vanno nel blocco `settings` di un modello di mondo. Le versioni precedenti le leggevano anche dalla configurazione: un valore lasciato lì viene ignorato, quindi spostalo in un modello di mondo:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "monsterCap": 40,
    "flatBedrock": true,
    "worldGameMode": "creative",
    "oreWhitelist": ["minecraft", "mypack"],
    "pregenOnNewWorld": 63
  }
}
```

Con il controllo di un gruppo su `default` queste hanno la precedenza, su `global` vengono ignorate e si usano i valori predefiniti, e su `off` l'intero gruppo non fa nulla, qualunque cosa dica un pack.

[Indice](../../HOWTO.md#italiano) · [← Precedente](08-game-modes.md) · [Successivo →](09-control-2.md)
