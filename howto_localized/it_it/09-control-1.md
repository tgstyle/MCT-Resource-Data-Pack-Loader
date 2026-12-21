[Indice](../../HOWTO.md#italiano) · [← Precedente](08-game-modes.md) · [Successivo →](09-control-2.md)

# Controllo

## Scripting

Uno script viene eseguito quando un JSON del pack ne indica uno, con `scriptFile` (un file `.js` nel pack) o `script` (JavaScript scritto in linea nel JSON). Un file `.js` che nessun JSON indica non viene mai eseguito.

Gli script sono JavaScript a un livello di circa ES6. RDPL li esegue con il motore Rhino integrato nella mod, come codice interpretato.

Questa sezione inizia con un esempio passo passo di uno script funzionante. Segue il riferimento: gli eventi, l'oggetto `rdpl`, i valori che uno script riceve, quale JavaScript funziona e dove finiscono gli errori.

### Attivare gli script

Un pack che ha un file `scripts/events/*.json` con una voce valida esegue i suoi script appena il pack si carica, e `/rdplserver reload` li carica di nuovo.

Nessuna opzione di configurazione spegne gli script di evento, gli script degli oggetti o `rdpl`, e il log non dice mai che uno script è stato saltato perché gli script sono spenti.

Gli script di registro sono l'unica eccezione. Girano mentre il gioco si carica, quindi la categoria `content` deve avere `load` attivo (il predefinito) e `vanillaClients` disattivo (il predefinito). Se ne cambi una, gli script di registro non girano mai e il log non dice nulla. Con entrambe ai valori predefiniti, una voce il cui registro non è fornito da nessuna mod viene registrata nel log come `no mod provides the registry '<name>', ignoring it`.

Uno script installato che non fa nulla non viene quindi mai spento: controlla il JSON del pack e il log (vedi [Dove finiscono gli errori](#dove-finiscono-gli-errori)).

### Il primo script

Questo pack riferisce cosa contiene un baule. Quando un giocatore rompe un baule, la barra delle azioni mostra quanti lingotti d'oro c'erano dentro. Il pack è uno zip in `rdploader/`, con questa struttura:

```
ShrineScripts.zip
  pack.mcmeta
  data/shrine/scripts/events/break_chest.json
  data/shrine/scripts/chest_broken.js
```

`pack.mcmeta` è quello solito:

```json
{
  "pack": {
    "pack_format": 15,
    "description": "My first script"
  }
}
```

`data/shrine/scripts/events/break_chest.json` indica l'evento, lo filtra ai bauli e punta al file dello script:

```json
{
  "event": "block_break",
  "filter": { "block": "minecraft:chest" },
  "scriptFile": "scripts/chest_broken.js"
}
```

`data/shrine/scripts/chest_broken.js`:

```js
var x = pos.getX();
var y = pos.getY();
var z = pos.getZ();
var gold = rdpl.world.scanAt(x, y, z, "minecraft:gold_ingot");
var handler = rdpl.world.capability(x, y, z, "items");
rdpl.actionbar("Chest held " + gold + " gold ingots, item handler: " + (handler !== null));
```

Lo script riceve `pos` (la posizione del blocco rotto) e `rdpl` perché `block_break` li consegna, come dice la tabella dei tipi di evento. `rdpl.world.scanAt` conta i lingotti d'oro nel contenitore a quella posizione, e `rdpl.actionbar` mostra il testo al giocatore che ha rotto il blocco.

Per provarlo:

1. Metti lo zip in `rdploader/` e avvia un mondo, oppure esegui `/rdplserver reload` in un mondo già avviato.
2. Piazza un baule, mettici qualche lingotto d'oro e rompilo.
3. La barra delle azioni mostra `Chest held 3 gold ingots, item handler: true`, con il tuo conteggio.

Se non succede nulla, apri `logs/rdpl.log` nella cartella del gioco. Una voce con un errore di battitura in una chiave, un evento sconosciuto o un `scriptFile` che non inizia con `scripts/` e non termina in `.js` viene registrata lì con il nome del file, e la voce viene saltata. Uno script che fallisce viene registrato come `Script shrine:scripts/chest_broken.js failed: ...` con il numero di riga.

### Altri esempi

Tutti questi sono nel pack RDPLExampleScripts, sotto `data/shrine/`, tranne gli ultimi due.

Un `script` in linea tiene uno script breve nel JSON, senza file `.js`. Conta il valore finale dello script: se termina con il testo `'cancel'`, annulla l'evento. Questa voce rifiuta un colpo a una pecora quando il giocatore tiene un bastone, e mette il bastone in cooldown per due secondi:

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

`rdpl.memory()` è l'altro posto dove tenere qualcosa tra un'esecuzione e l'altra, e l'unico in cui gli script condividono dati. Restituisce una mappa unica per tutto il server che ogni script legge e scrive con `get(key)`, `set(key, value)`, `has(key)`, `remove(key)` e `keys()`. A differenza di `rdpl.data()`, contiene qualsiasi valore così com'è, una funzione compresa, così uno script può memorizzare una funzione di supporto e un altro può richiamarla. Non viene mai salvata: `/rdplserver reload` e l'arresto del server la svuotano, quindi uno script che trova una chiave mancante la imposta di nuovo.

```js
if (!rdpl.memory().has("greet")) { rdpl.memory().set("greet", function (name) { return "Welcome, " + name; }); }
rdpl.actionbar(rdpl.memory().get("greet")(player.getName().getString()));
```

Un pack che vuole soltanto dare degli oggetti a un giocatore quando entra non ha bisogno di una voce di evento. Un file in `starting_items/` dà i suoi oggetti quando un giocatore entra:

```json
{
  "items": [
    { "item": "minecraft:bread", "count": 4 }
  ],
  "once": true
}
```

| Chiave  | Tipo     | Predefinito | Cosa fa                                                                                                                              |
| ------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `items` | elenco   | nessuno     | Le pile da dare. Ogni voce ha un `item` (come `minecraft:bread`, con dati extra come altrove) e un `count` di 1 o più, predefinito 1 |
| `once`  | booleano | `true`      | `true`: ogni giocatore riceve gli oggetti al primo accesso dopo che il file compare, e mai più. `false`: ogni accesso li dà          |

Il valore di `once` viene memorizzato per ogni giocatore, in base al nome del pack e del file, quindi un file aggiunto più tardi dà i suoi oggetti anche a chi è già entrato. Ciò che non entra nell'inventario cade ai piedi del giocatore. Una voce senza oggetto o con un oggetto sconosciuto viene registrata nel log con il nome del file e la voce, e saltata.

`rdpl.schedule` esegue una funzione più tardi. `scripts/altar_placed.js` gira quando un giocatore piazza un blocco d'oro nell'Overworld, usa i dati del mondo, i dati del giocatore e i dati di una squadra, fa comparire una pecora e mostra un secondo messaggio sulla barra delle azioni cinque secondi dopo:

```json
{
  "event": "block_place",
  "filter": { "dimension": "minecraft:overworld", "block": "minecraft:gold_block" },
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
  rdpl.world.placeStructure("minecraft:igloo/top", pos.getX() + 3, pos.getY(), pos.getZ());
  rdpl.runCommand("playsound minecraft:entity.player.levelup master @s");
  rdpl.card("shrine:altar", "count=" + altars);
  rdpl.schedule(100, function () { rdpl.actionbar("The altar glows"); });
}
```

Un script `loot_drop` cambia ciò che un mob fa cadere tramite `drops`. Questo toglie la carne marcia dalla caduta di uno zombie e aggiunge uno smeraldo:

```json
{
  "event": "loot_drop",
  "filter": { "entity": "minecraft:zombie" },
  "scriptFile": "scripts/zombie_drops.js"
}
```

```js
for (var i = drops.size() - 1; i >= 0; i--) {
  if (drops.stack(i).getItem().getDescriptionId() === "item.minecraft.rotten_flesh") {
    drops.remove(i);
  }
}
drops.add("minecraft:emerald", 1);
```

Uno script `loot_roll` lavora sul risultato di qualsiasi tabella di bottino, non solo su quella di un mob. Questo aggiunge uno smeraldo a ogni tiro della tabella delle casse del pack, `data/shrine/loot_tables/chests/vault.json`, dallo script `data/shrine/scripts/vault_roll.js`:

```json
{
  "event": "loot_roll",
  "filter": { "table": "shrine:chests/vault" },
  "scriptFile": "scripts/vault_roll.js"
}
```

```js
drops.add("minecraft:emerald", 1);
```

Il ciclo conta alla rovescia, così che togliere una pila non sposta quelle che restano da controllare.

Uno script di registro aggiunge un oggetto mentre il gioco si carica. La sua voce sta in `scripts/registries/`, non in `scripts/events/`:

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("shrine:script_food", new Item(new Properties().food(food)));
```

Il nome deve stare nel namespace del pack, qui `shrine`. L'oggetto ha comunque bisogno di un modello, di una texture e di una voce di lingua per apparire bene nel gioco.

### Quale JavaScript funziona

Il motore è Rhino, impostato al livello di linguaggio ES6, eseguito in modalità interpretata. Questi funzionano:

- `var`, `let` e `const`, con `let` e `const` limitati al loro blocco
- funzioni freccia, parametri predefiniti, e spread e rest `...`
- template literal, come `` `Visit ${visits}` ``
- destrutturazione di array e oggetti, nelle dichiarazioni e nei parametri
- `for...of`, generatori con `function*`, e `Symbol`
- `Map`, `Set`, `WeakMap` e `WeakSet`
- `JSON.parse` e `JSON.stringify`, e `Math`, incluso l'operatore `**`
- `??`, `??=` e `?.`
- metodi di stringa come `includes`, `startsWith`, `repeat` e `at`, metodi di array come `includes`, `at` e `flatMap`, e `Object.assign` e `Object.fromEntries`

Questi non funzionano:

- `class`. È una parola riservata che il parser rifiuta, quindi uno script che la usa non compila. Usa una funzione e un oggetto.
- `async` e `await`, e `import` ed `export`.
- `Packages` in qualsiasi script. Usa `java(className)` al suo posto (vedi [Cosa raggiunge uno script](#cosa-raggiunge-uno-script)).
- Nomi di browser e Node come `console`, `setTimeout` e `require`: in uno script non esistono. Usa `rdpl.schedule` per aspettare, invece di `setTimeout`.

Ogni esecuzione parte con variabili nuove: una `var` impostata in un'esecuzione sparisce in quella successiva. Tieni ciò che deve durare in `rdpl.data()`.

Un'esecuzione si ferma dopo circa 50 ms (vedi [Limiti](#limiti)). Una call stack più profonda di 200 fallisce.

### I valori che uno script riceve

Ogni evento consegna a uno script i suoi valori (vedi la tabella dei tipi di evento). Sono oggetti propri del gioco, quindi uno script li chiama con i nomi di metodo Mojang, come `pos.getX()` e `player.getScoreboardName()`. RDPL mappa quei nomi sui membri offuscati del gioco.

Le tabelle qui sotto elencano i metodi più comuni, ma funziona ogni metodo con un nome Mojang. Fa eccezione un metodo che riceve come argomento un tipo di gioco, come un `DamageSource`: uno script di evento non può chiamarlo, perché uno script non può costruirne uno.

```js
var below = pos.below();
var id = String(state.getBlock());
if (id === "Block{minecraft:gold_block}" && player.isCreative()) { rdpl.actionbar("Creative break at " + below.getY()); }
```

`pos` (una posizione di blocco):

| Membro                                   | Cosa dà                                  |
| ---------------------------------------- | ---------------------------------------- |
| `getX()`, `getY()`, `getZ()`             | Le coordinate, come numeri               |
| `above()`, `below()`                     | La posizione un blocco sopra o sotto     |
| `north()`, `south()`, `east()`, `west()` | La posizione un blocco più in là         |
| `offset(x, y, z)`                        | La posizione spostata di quanto indicato |

`state` (uno stato di blocco):

| Membro                          | Cosa dà                                                                 |
| ------------------------------- | ----------------------------------------------------------------------- |
| `getBlock()`                    | Il blocco                                                               |
| `String(state.getBlock())`      | L'id del blocco dentro `Block{...}`, come `Block{minecraft:gold_block}` |
| `getBlock().getDescriptionId()` | La chiave di traduzione del blocco, come `block.minecraft.gold_block`   |
| `isAir()`                       | Vero per un blocco d'aria                                               |

`entity` e `player` (un giocatore è un'entità con in più):

| Membro                                          | Cosa dà                                                                                 |
| ----------------------------------------------- | --------------------------------------------------------------------------------------- |
| `getName()`                                     | Il nome come componente di testo; chiama `getString()` su di esso per il testo semplice |
| `getScoreboardName()`                           | Il nome di un giocatore come testo semplice, il nome che usano gli scoreboard           |
| `getId()`, `getUUID()`                          | L'id numerico, e l'UUID (chiama `toString()` su di esso)                                |
| `blockPosition()`                               | La posizione di blocco in cui si trova                                                  |
| `getX()`, `getY()`, `getZ()`                    | La sua posizione esatta, come numeri                                                    |
| `isRemoved()`                                   | Vero quando è stata rimossa                                                             |
| `isOnFire()`, `isShiftKeyDown()`, `isInWater()` | Il suo stato                                                                            |
| `getHealth()`, `getMaxHealth()`                 | La vita di un'entità viva, un mob o un giocatore                                        |
| `setHealth(value)`                              | Imposta la vita di un'entità viva                                                       |
| `getMainHandItem()`                             | La pila nella mano principale                                                           |
| `level()`                                       | Il mondo in cui si trova                                                                |
| `getDisplayName()`                              | Il nome come appare in chat, come componente di testo                                   |
| `getFoodData().getFoodLevel()` (giocatore)      | Il valore di fame del giocatore                                                         |
| `isCreative()` (giocatore)                      | Vero in modalità creativa                                                               |
| `giveExperienceLevels(n)` (giocatore)           | Dà livelli                                                                              |
| `getTags()`                                     | I tag sull'entità, inclusi quelli che `addStage` imposta su un giocatore                |

Una pila di oggetti, come `player.getMainHandItem()` o `drops.stack(0)`, ha questi metodi:

- `getCount()` restituisce il numero di oggetti nella pila.
- `isEmpty()` restituisce vero quando la pila non contiene oggetti.
- `getItem().getDescriptionId()` restituisce la chiave di traduzione dell'oggetto, come `item.minecraft.rotten_flesh`.
- `getHoverName()` restituisce il nome della pila come componente di testo.

Valori semplici:

| Nome         | In quali eventi                     | Cos'è                                                                                               |
| ------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------- |
| `attacker`   | `entity_hurt`, `loot_drop`          | L'entità che ha inflitto il danno, o `null` per caduta, fuoco e simili. Controllalo prima di usarlo |
| `damageType` | `entity_hurt`, `loot_drop`          | Testo, l'id del messaggio del tipo di danno, come `player`, `mob`, `fall`, `lava` o `drown`         |
| `amount`     | `entity_hurt`                       | Il danno, come numero                                                                               |
| `from`, `to` | `dimension_change`, `entity_travel` | Nomi di dimensione, come `minecraft:overworld` e `minecraft:the_nether`                             |
| `tick`       | `server_tick`, `entity_tick`        | Il tempo del mondo: quello dell'overworld per `server_tick`                                         |
| `event`      | `mod_event`                         | L'oggetto evento della classe indicata in `class`; i suoi metodi leggibili funzionano               |
| `drops`      | `loot_drop`, `loot_roll`            | La lista delle cadute, vedi sotto la tabella dei tipi di evento                                     |
| `dimension`  | `entity_tick`                       | L'id della dimensione in cui si trova l'entità, come `minecraft:overworld`                          |
| `shooter`    | `projectile_hit`                    | L'entità che ha sparato il proiettile, oppure `null` quando non ne ha                               |
| `target`     | `projectile_hit`                    | L'entità colpita dal proiettile, oppure `null` quando ha colpito un blocco                          |
| `hit`        | `projectile_hit`                    | `"entity"` oppure `"block"`, ciò che ha colpito il proiettile                                       |
| `table`      | `loot_roll`                         | L'id della tabella di bottino estratta, come `minecraft:chests/simple_dungeon`                      |
| `targetType` | `loot_roll`                         | A cosa serve la tabella, preso dall'inizio del suo percorso, vedi sotto                             |

`rdpl.level` è il mondo del server. `rdpl.level.getBlockState(pos)` dà uno stato di blocco, e `rdpl.level.getGameTime()` dà il tempo di gioco.

### Dove finiscono gli errori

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

Uno script che non ha compilato resta in errore fino a `/rdplserver reload`. Correggi il file, poi ricarica.

Usare `java` o `Packages` in uno script di evento non è un accesso rifiutato: il nome lì non esiste, quindi il log mostra `Script <name> failed:` con un errore di riferimento.

### Eventi di script

`data/<namespace>/scripts/events/*.json`

Il nome del file lo scegli tu. RDPL legge ogni file JSON della cartella, e le voci di più file si applicano tutte. Ogni file è una voce: l'evento da ascoltare, un filtro facoltativo e lo script da eseguire quando scatta l'evento.

```json
{
  "event": "block_place",
  "filter": { "block": "#ftb:trophies" },
  "scriptFile": "scripts/trophy_altar.js"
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
| `bus`        | solo `mod_event` | testo              | `forge`                                     | Il bus di eventi su cui viene pubblicata la classe. Su questa versione è accettato solo `forge`                                                                                                                                                                                                                               |
| `subclasses` | solo `mod_event` | booleano           | `false`                                     | `true` fa girare la voce anche per ogni classe di evento che estende `class`                                                                                                                                                                                                                                                  |
| `hook`       | solo `mod_event` | oggetto            | nessuno                                     | Ascolta tramite un metodo di un'altra mod invece di un evento Forge. Prende il posto di `class`; vedi Hook fuori dal bus del caricatore più sotto                                                                                                                                                                             |
| `when`       | no               | oggetto            | nessuno                                     | Le condizioni che ogni altro file accetta, come il `when` di un dialogo: `advancement`, `dimension`, `scoreAtLeast` con `objective`, `team`, `data`, `gate` e le altre. Controllato per il giocatore dell'evento; un evento senza giocatore non supera mai un `when`                                                          |
| `runs`       | no               | testo              | nessuno                                     | Avviato per il giocatore: `mypack:name` esegue una funzione, `card:<id>` mostra una carta, `dialog:<id>` apre un dialogo, `command:<linea>` esegue un comando, anche un comando del pacchetto. Senza giocatore una funzione viene eseguita nella posizione dell'evento; una carta o un dialogo viene rifiutato al caricamento |
| `cancel`     | no               | booleano           | `false`                                     | Ferma l'evento dove può essere fermato. Elencato per ogni evento qui sotto; su uno che non può essere fermato viene registrato nel log e ignorato                                                                                                                                                                             |
| `deny`       | no               | testo              | nessuno                                     | Mostrato al giocatore quando `when` fallisce, come riga della barra dei messaggi, oppure come carta con `card:<id>`. Mostrato al massimo ogni due secondi per voce                                                                                                                                                            |

Una voce con `script` e `scriptFile` insieme viene saltata e registrata nel log come errore. Una voce deve avere almeno uno tra `runs`, `cancel` e uno script, altrimenti viene saltata e registrata. Quando `when` fallisce, `runs`, `cancel` e lo script vengono tutti saltati.

Una voce `detector_change`, in `assets/<namespace>/scripts/events/`:

```json
{
  "event": "detector_change",
  "filter": { "detector": "gate_sensor", "dimension": "overworld" },
  "runs": "function mypack:gate_toggled"
}
```

Chiavi del filtro:

| Chiave        | Valore                                             | Corrisponde a                                                                                                                                       |
| ------------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`   | id di dimensione, o un elenco di questi            | La dimensione in cui avviene l'evento                                                                                                               |
| `block`       | id di blocco, o una forma `#`                      | Il blocco piazzato o rotto                                                                                                                          |
| `detector`    | nome del rilevatore, o un elenco di essi           | Il nome `detector` del blocco che è cambiato                                                                                                        |
| `entity`      | id di entità                                       | L'entità a cui si riferisce l'evento                                                                                                                |
| `item`        | id di oggetto, o una forma `#`                     | L'oggetto nella mano principale del giocatore, dell'attaccante o di chi piazza, vedi sotto                                                          |
| `biomes`      | nome di bioma, o un elenco di questi               | Il bioma nella posizione dell'evento, scritto come nel `biomes` di una regola di carta                                                              |
| `raid`        | id di raid, o un elenco di questi                  | Il raid a cui si riferisce l'evento, per `raid_start`, `raid_wave` e `raid_end`. Un nome senza namespace prende il namespace del file del pacchetto |
| `caveRegions` | chiave di regione di grotta, o un elenco di queste | La regione di grotta nella posizione dell'evento. Una chiave senza namespace prende il namespace del file del pacchetto                             |
| `rank`        | chiave di grado, o un elenco di queste             | Il grado che l'entità dell'evento porta, vedi sotto. Una chiave senza namespace prende il namespace del file del pacchetto                          |
| `gate`        | nome di cancello, o un elenco di questi            | Il cancello a cui si riferisce l'evento, per `gate_open`, `gate_unlock` e `gate_refused`                                                            |
| `portal`      | nome di portale, o un elenco di questi             | Il portale a cui si riferisce l'evento, per `portal_lit` e `portal_travel`                                                                          |
| `portway`     | nome di portway, o un elenco di questi             | La portway a cui si riferisce l'evento, per `portway_activate` e `portway_travel`                                                                   |
| `container`   | nome di contenitore, o un elenco di questi         | Il contenitore del pacchetto a cui si riferisce l'evento, per `container_open` e `container_close`                                                  |
| `game`        | nome del file di gioco, o un elenco di nomi        | Il gioco da tavolo a cui si riferisce l'evento, per `board_move` e `board_end`, scritto come il file del gioco, come `chess`                        |
| `command`     | nome del comando                                   | Il nome del comando, per `command_run`                                                                                                              |
| `advancement` | id di progresso                                    | L'id del progresso, per `advancement`                                                                                                               |
| `button`      | `left` o `right`                                   | Il tasto del mouse, per `block_click`                                                                                                               |
| `keybind`     | id del tasto, come `mypack:board`                  | Il tasto premuto, per `key_press`. Vedi File dei tasti                                                                                              |
| `stage`       | nome di fase, o un elenco di nomi                  | La fase che è cambiata, per `stage_change`                                                                                                          |
| `change`      | `added` o `removed`                                | Se la fase è stata aggiunta o rimossa, per `stage_change`                                                                                           |

Un evento senza blocco non corrisponde mai a un filtro `block`. Una voce `entity_hurt`, `entity_spawn`, `entity_despawn` o `player_login` con una chiave `block` quindi non gira mai.

Il filtro `item` controlla queste mani:

- `entity_hurt` e `loot_drop`: la mano principale dell'attaccante, che può essere un mob.
- `block_break`, `player_login`, `block_harvest` e `weight_tier`: la mano principale del giocatore.
- `block_place`: la mano con cui il giocatore ha piazzato il blocco. Quando chi piazza non è un giocatore, la mano principale di chi piazza.
- `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss` e `trade`: la pila a cui si riferisce l'evento, quella usata, creata, raccolta, lasciata cadere o ricevuta nello scambio.

Ogni tipo di evento riceve `pos`, `entity`, `player` e `item` oltre ai valori sotto, quindi uno script non deve sapere per quale evento gira. `pos` è la posizione dell'evento (l'origine del mondo per `server_tick` e `map_reset`). `entity` è l'entità a cui si riferisce l'evento, o `null`. `player` è quell'entità quando è un giocatore, altrimenti il giocatore dietro l'evento, come l'attaccante o l'uccisore, o `null`. `item` è la pila che controlla il filtro `item`, vuota quando non ce n'è una. I valori sotto sono quelli che un evento aggiunge o si dà da sé. Un `mod_event` riceve gli stessi quattro dal suo evento.

Tipi di evento:

| Evento               | Quando scatta                                                                                                                                                                                                                                                                                                | Valori che lo script riceve                                                                                                                                  | `"cancel"` funziona                      |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------- |
| `block_place`        | Un blocco viene piazzato                                                                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `entity` (chi piazza)                                                                                                                | Sì                                       |
| `block_break`        | Un giocatore rompe un blocco                                                                                                                                                                                                                                                                                 | `rdpl`, `pos`, `state`, `player`                                                                                                                             | Sì                                       |
| `entity_hurt`        | Un'entità viva, giocatori compresi, sta per subire danno; non conta un'entità invulnerabile a quel danno, già morta o resistente al fuoco contro il danno da fuoco                                                                                                                                           | `rdpl`, `entity`, `attacker`, `damageType`, `amount`                                                                                                         | Sì                                       |
| `entity_spawn`       | Un mob entra nel mondo per la prima volta (non i giocatori)                                                                                                                                                                                                                                                  | `rdpl`, `entity`                                                                                                                                             | Sì, e l'entità non compare mai           |
| `entity_despawn`     | Un mob scompare, o la rimozione a tempo di una variante di entità la fa sparire                                                                                                                                                                                                                              | `rdpl`, `entity`                                                                                                                                             | No                                       |
| `entity_tick`        | Ogni `every` tick (20) per ogni entità caricata che non è un giocatore. Filtri: `entity`, `dimension`, `biomes`, `caveRegions`                                                                                                                                                                               | `rdpl`, `entity`, `pos`, `tick`, `dimension`                                                                                                                 | No                                       |
| `projectile_hit`     | Una freccia, una palla di fuoco o un oggetto lanciato colpisce un'entità o un blocco. `entity` è il proiettile, quindi il filtro `entity` lo indica, come `minecraft:arrow`. Filtri: `entity`, `dimension`, `biomes`                                                                                         | `rdpl`, `entity` (il proiettile), `shooter`, `target`, `hit` (`"entity"` o `"block"`), `pos`, `player` (quando un giocatore lo ha sparato)                   | Sì, e l'impatto si ferma                 |
| `player_login`       | Un giocatore entra                                                                                                                                                                                                                                                                                           | `rdpl`, `player`                                                                                                                                             | No                                       |
| `player_tick`        | Ogni `every` tick, per ogni giocatore, dopo il tick                                                                                                                                                                                                                                                          | `rdpl`, `player`, `pos`                                                                                                                                      | No                                       |
| `server_tick`        | Ogni `every` tick, una volta, dopo il tick                                                                                                                                                                                                                                                                   | `rdpl` (l'overworld), `tick` (il tempo del mondo)                                                                                                            | No                                       |
| `dimension_change`   | Un giocatore è arrivato in un'altra dimensione                                                                                                                                                                                                                                                               | `rdpl`, `player`, `from`, `to` (nomi di dimensione come `minecraft:the_nether`)                                                                              | No                                       |
| `loot_roll`          | Una tabella di bottino viene estratta e le sue cadute stanno per comparire, per una cassa, un blocco, un mob, una pesca, un regalo, un baratto o uno scavo. `"cancel"` le elimina                                                                                                                            | `rdpl`, `pos`, `entity`, `player`, `drops`, `table`, `targetType`                                                                                            | Sì, e le elimina                         |
| `loot_drop`          | Un mob è morto e il suo bottino sta per apparire                                                                                                                                                                                                                                                             | `rdpl`, `entity`, `attacker`, `damageType` (l'id del messaggio del tipo di danno), `drops`                                                                   | No                                       |
| `entity_travel`      | Un'entità sta per andare in un'altra dimensione                                                                                                                                                                                                                                                              | `rdpl`, `entity`, `from`, `to` (nomi di dimensione come `minecraft:the_nether`)                                                                              | Sì, e l'entità resta dov'è               |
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
| `block_fall_end`     | Un blocco che cade atterra e viene piazzato nel punto di atterraggio. Non scatta quando il blocco si rompe invece                                                                                                                                                                                            | `rdpl`, `pos`, `state`, `entity`                                                                                                                             | No                                       |
| `block_pick`         | Un giocatore in modalità creativa prende un blocco con il tasto centrale                                                                                                                                                                                                                                     | `rdpl`, `pos`, `state`, `item`, `player`                                                                                                                     | No                                       |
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
| `key_press`          | Un giocatore preme un tasto di un pacchetto, dopo che è partito il `runs` del tasto. Il `cooldown` del tasto si applica prima, quindi una pressione dentro di esso non fa scattare nulla. Vedi File dei tasti                                                                                                | `rdpl`, `player`, `keybind` (l'id del tasto)                                                                                                                 | No                                       |
| `stage_change`       | A un giocatore viene aggiunta o tolta una fase, per un comando, uno script o un'altra mod, sui tag di fase di un pacchetto o su GameStages quando è presente. Scatta a ogni cambiamento reale: aggiungere una fase che il giocatore ha già non fa scattare nulla                                             | `rdpl`, `player`, `stage` (il nome della fase), `change` (`"added"` o `"removed"`), `added` (`true` per una fase aggiunta)                                   | No                                       |
| `air_click`          | Un giocatore clicca con il tasto sinistro nel vuoto: il braccio oscilla senza blocco e senza entità colpita. Scatta solo per la mano principale, mai quando nello stesso tick è stata colpita un'entità o un blocco, mai quando il server trova un blocco nel raggio del giocatore, e mai per uno spettatore | `rdpl`, `player`, `hand`, `button` (`"left"`)                                                                                                                | No                                       |

Uno script il cui valore finale è il testo `"cancel"` annulla l'evento dove la tabella dice che funziona. Un evento che una regola di zona o un'altra mod ha già annullato non arriva mai a uno script. `entity_despawn` non scatta per le uccisioni, lo scaricamento dei chunk o `/kill`.

I nuovi tipi leggono solo alcune chiavi di filtro:

- `player_tick`, `dimension_change`, `chat` e `inventory_change` leggono `dimension`, `item`, `biomes` e `caveRegions`.
- `loot_drop`, `entity_travel`, `map_reset`, `pregen_done`, `card_show`, `order_done`, `dialog_pick`, `dialog_end`, `hearts_change`, `player_downed`, `player_revived`, `exposure_level`, `player_logout`, `player_respawn`, `player_death`, `entity_death`, `entity_phase`, `entity_interact`, `item_use`, `item_consume`, `item_craft`, `item_pickup`, `item_toss`, `trade`, `weight_tier`, `team_join`, `team_leave`, `intro_done` e `dice_roll` leggono `dimension`, `entity`, `item`, `rank`, `biomes` e `caveRegions`.
- `loot_roll` legge `dimension`, `entity`, `table` e `targetType`.
- `block_interact`, `block_harvest`, `block_place`, `block_break`, `entity_hurt`, `entity_spawn` e `entity_despawn` leggono tutte le chiavi.
- `block_click` legge `dimension`, `block`, `item`, `biomes`, `caveRegions` e `button`.
- `block_random_tick`, `block_fall_start` e `block_fall_end` leggono `dimension`, `block`, `biomes` e `caveRegions`; `block_pick` legge `dimension`, `block`, `item` e `biomes`.
- `bell_ring` legge `dimension` e `block`.
- `entity_tick` e `explosion` leggono `dimension`, `entity`, `biomes` e `caveRegions`; `projectile_hit` legge `dimension`, `entity` e `biomes`, dove `entity` indica il proiettile.
- `structure_place`, `structure_respawn` e `firework_burst` leggono `dimension`, `biomes` e `caveRegions`; `environment_change` e `level_tick` leggono `dimension`.
- `raid_start`, `raid_wave` e `raid_end` leggono `dimension` e `raid`.
- `gate_open`, `gate_unlock` e `gate_refused` leggono `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions` e `gate`. `portal_lit` e `portal_travel` leggono le stesse chiavi con `portal`, `portway_activate` e `portway_travel` con `portway`, e `container_open` con `container`. `container_close` legge solo `container`.
- `board_move` e `board_end` leggono `dimension` e `game`; `command_run` legge `dimension` e `command`; `advancement` legge `dimension` e `advancement`.
- `mod_event` legge `dimension` e `rank`.
- `server_tick`, `server_started`, `server_stopping`, `round_start`, `round_end` e gli eventi di script che un pacchetto nomina da sé non leggono nessuna chiave di filtro.
- `key_press` legge `dimension` e `keybind`.
- `stage_change` legge `dimension`, `entity`, `item`, `rank`, `biomes`, `caveRegions`, `stage` e `change`.
- `air_click` legge `dimension`, `item`, `biomes` e `caveRegions`.

`rank` accetta una chiave di definizione di grado, o un elenco di chiavi, e corrisponde quando l'entità a cui si riferisce l'evento porta uno di quei gradi. Una chiave senza namespace prende il namespace del file del pacchetto in cui si trova il filtro. Gli eventi la cui entità non ha un grado non corrispondono mai a un filtro con `rank`. `rdpl.rank(entity)` dà a uno script la stessa chiave come testo, o una stringa vuota per un'entità senza grado.

Se il filtro ha una chiave che l'evento non legge, la voce viene saltata e il log dice `the <event> event does not read the filter key '<key>', skipping the entry`.

Note su chiavi di filtro e tempi:

- `entity` accetta id di entità, i tipi `#monster`, `#creature`, `#ambient` e `#water_creature`, e i tag di tipo di entità con uno spazio dei nomi, come `#minecraft:skeletons`.
- In `loot_drop`, `entity` è il mob morto e `item` è ciò che tiene il suo uccisore. In `entity_travel`, `entity` è il viaggiatore.
- `loot_roll` scatta una volta per ogni estrazione di una tabella di bottino, dopo che sono state tolte le cadute degli oggetti disattivati e le voci eliminate da una rimozione di bottino. Scatta per ogni tabella estratta dal gioco, compresa quella della morte di un mob, quindi la morte di un mob fa scattare sia `loot_drop` sia `loot_roll`. `entity` è il mob a cui appartiene la tabella, ed è vuoto per una cassa. `player` è il giocatore che ha ucciso il mob o aperto la cassa, ed è vuoto quando nessun giocatore ha causato l'estrazione. `pos` è la posizione del mob, altrimenti quella del giocatore, altrimenti l'origine del mondo.
- `table` e `targetType` accettano un valore o un elenco. `table` corrisponde all'id completo (`shrine:chests/vault`) o all'id senza il suo namespace (`chests/vault`).
- Uno script `loot_roll` non scatta di nuovo per un tiro che i suoi stessi comandi causano.
- `player_tick` e `server_tick` girano ogni 20 tick, salvo diversa indicazione di `every`.
- Un `projectile_hit` annullato lascia il proiettile in volo: non viene rimosso, non infligge danni e non si conficca. La voce viene eseguita una volta per ogni entità o blocco che il proiettile attraversa, e i tick successivi dentro lo stesso bersaglio vengono annullati senza eseguirla di nuovo. Un muro spesso la esegue una volta per ogni blocco che il proiettile attraversa.
- `server_tick` gira una volta per intervallo per tutto il server, sull'orologio dell'Overworld, e non ha un giocatore.
- `detector_change` scatta alla fine del tick del mondo, dopo che lo stato `powered` del blocco è cambiato. `state` è lo stato del rilevatore dopo il cambio e `powered` è il nuovo valore. Non ha giocatore e non può essere annullato, quindi un `runs` che richiede un giocatore viene rifiutato. Un rilevatore posto accanto a una fonte di energia non scatta per l'energia che già aveva.

Uno script di un tipo nuovo (`player_tick`, `server_tick`, `dimension_change`, `loot_drop`, `entity_travel`, `mod_event`) che fallisce o supera il limite di tempo viene spento fino al prossimo ricaricamento, e il log dice `Script <name> is turned off until the next reload`. Gli script dei tipi più vecchi continuano a girare.

In uno script `loot_drop`, `drops` è la lista di ciò che il mob fa cadere:

- `drops.size()` restituisce il numero di pile.
- `drops.stack(index)` restituisce la pila di oggetti a quell'indice.
- `drops.remove(index)` toglie la pila a quell'indice.
- `drops.clear()` toglie tutte le pile.
- `drops.add(item, count)` aggiunge una pila che compare dove il mob è morto.

Uno script può aggiungere al massimo 32 pile per morte. Aggiungerne di più lancia un errore con il messaggio `A loot_drop script can add at most 32 stacks`. Un oggetto sconosciuto o un conteggio sotto 1 lancia un errore con il messaggio `Unknown item`. Entrambi fermano lo script come ogni altro errore di script.

In `loot_roll`, `drops` è l'elenco che la tabella ha tirato, e ha gli stessi metodi. Il limite di 32 pile vale per ogni tiro, e l'errore dice `A loot_roll script can add at most 32 stacks`.

`targetType` è `chest`, `block`, `entity`, `fishing`, `gift`, `barter` o `archaeology`, preso dall'inizio del percorso della tabella tirata. Una tabella con un altro percorso ha il tipo `other`.

`mod_event` permette a uno script di ascoltare un evento di un'altra mod, o uno del gioco stesso, tramite il nome della sua classe. Metti il nome completo della classe in `class`. RDPL registra il problema e ignora la voce in questi casi:

- manca `class`: `a mod_event needs a class`
- non esiste nessuna classe così: `the class <name> was not found`
- la classe non è una classe di evento che si può ascoltare: `the class <name> is not a Forge event`
- `bus` non indica nessun bus noto: `the bus <bus> is not known, use one of forge, ignoring it`.
- La classe è astratta e `subclasses` non è `true`: `the class <name> is abstract, so Forge never posts it; add "subclasses": true, ignoring it`.

Ogni evento che uno script può ascoltare è pubblicato sul bus `forge`. Una classe pubblicata sul bus della mod (quella che implementa `IModBusEvent`, come `ModConfigEvent$Loading`) scatta mentre il gioco si carica, prima che i pacchetti vengano letti, quindi il log avvisa `<name> is posted on the mod bus, never on the forge bus, so this entry never runs`. Ogni voce caricata scrive nel log la riga `mod_event hears <name> on the forge bus`, così il log mostra cosa ascolta ogni voce.

Conta solo quella classe esatta, a meno che `subclasses` non sia `true`. Con `subclasses` a `true`, anche un evento di una classe che estende `class` fa scattare lo script, e la riga di log finisce con `, and every event that extends it`.

Lo script gira solo sul thread del server, nel mondo dell'entità o del mondo dell'evento, o nell'overworld quando l'evento non ha nessuno dei due. Se lo script stesso causa un altro evento della stessa classe, quell'evento non lo fa girare di nuovo.

Lo script riceve `rdpl`, `event` (l'oggetto evento) e `player` (il giocatore a cui si riferisce l'evento, o `null`). `every` e le altre chiavi funzionano come per ogni evento. Un risultato `"cancel"` annulla l'evento quando l'evento si può annullare.

#### Hook fuori dal bus del caricatore

Alcune mod tengono un proprio bus di eventi e non pubblicano mai su Forge. Una voce `mod_event` con un `hook` al posto di `class` registra un solo listener su quel bus, tramite un metodo che la mod offre per questo, ed esegue lo script ogni volta che la mod chiama il listener.

```json
{
  "event": "mod_event",
  "hook": { "class": "mymod.api.MyBus", "field": "INSTANCE", "method": "register" },
  "script": "rdpl.runCommand('say ' + args[0]);"
}
```

| Chiave   | Obbligatoria | Valore | Cosa fa                                                                                                                                                                 |
| -------- | ------------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `class`  | sì           | testo  | Il nome completo della classe che contiene il metodo, o della classe che contiene `field`                                                                               |
| `field`  | no           | testo  | Un campo statico di `class` il cui valore è l'oggetto su cui chiamare il metodo. Omettilo quando il metodo è statico                                                    |
| `method` | sì           | testo  | Il metodo che riceve il listener. Deve prendere esattamente un parametro, e quel parametro deve essere un'interfaccia. Indica uno di più overload come `register(Type)` |

La voce accetta `hook` oppure `class`, mai entrambi, e `hook` viene letto solo per un `mod_event`. `every`, `filter` con `dimension` e `rank`, e le altre chiavi funzionano come per ogni `mod_event`. Lo script riceve `args`, la lista degli argomenti che la mod ha passato al listener, e `rdpl`. Riceve anche `player` quando uno degli argomenti è un giocatore. Un risultato `"cancel"` torna alla mod solo quando il metodo del listener restituisce un booleano.

Quando la mod chiama il listener sul thread del server, lo script gira subito. Una chiamata dal thread principale del client viene scartata. Una chiamata da qualsiasi altro thread mentre un server è in esecuzione entra in una coda di 256, che il tick successivo del server avvia eseguendola, e la mod riceve subito il valore zero. Quando la coda è piena, le nuove chiamate vengono scartate. Senza un server in esecuzione, la chiamata viene scartata.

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

`data/<namespace>/keybinds/*.json` (client RDPL)

Il nome del file lo scegli tu, viene letta solo la cartella, e più file si sommano. Ogni file dichiara un tasto. Il client lo aggiunge alla schermata dei comandi sotto la sua `category`.

```json
{ "key": "key.keyboard.g", "name": "Apri la bacheca della gilda", "category": "Il mio pacchetto", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

Quando il giocatore preme il tasto, il client manda al server solo l'id del tasto. Il server poi avvia `runs` per quel giocatore, se c'è, e fa scattare ogni voce `key_press` dello script per il tasto. Entrambi aspettano `cooldown`, contato in tick e controllato sia sul client sia sul server. Il client può dire solo quale tasto dichiarato è stato premuto, quindi un tasto non ha bisogno di uno script sul client né di un elenco di valori accettati.

L'id del tasto è il suo namespace e il nome del file senza `.json`, come `mypack:board`. Una voce `key_press` lo indica con la chiave di filtro `keybind`.

`command` dà ai client vanilla la stessa azione tramite un comando del pacchetto: eseguirlo fa ciò che fa una pressione, con lo stesso cooldown, la stessa funzione e la stessa voce `key_press`. Il comando compare dopo `/reload` o un riavvio, non dopo il solo `/rdplserver reload`.

Un tasto è una funzione del client RDPL, come una texture, quindi un client vanilla non riceve il tasto. Un file di tasti aggiunto o rimosso mentre il gioco è in esecuzione richiede un riavvio.

| Chiave     | Obbligatorio | Valore             | Predefinito | Cosa fa                                                                                                                                                                                                                                                         |
| ---------- | ------------ | ------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `key`      | sì           | nome del tasto     | nessuno     | Un nome di tasto vanilla, come `key.keyboard.g` o `key.mouse.left`; anche i tasti del mouse funzionano. Un nome sconosciuto viene registrato nel log e il tasto non viene registrato                                                                            |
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

`data/<namespace>/hud/*.json` (client RDPL)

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

Le parti stanno in una riga, da sinistra a destra, con un piccolo spazio tra l'una e l'altra. Una `line` non occupa spazio nella riga. Le chiavi `x` e `y` di ogni parte la spostano dalla sua posizione. L'`offset` del file sposta tutta la riga dal suo ancoraggio. Una parte non utilizzabile viene registrata nel log e saltata, e un file senza parti utilizzabili viene registrato nel log e ignorato.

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

| Chiave     | Obbligatorio | Valore                                          | Predefinito | Cosa fa                                                                                                                                                                                                 |
| ---------- | ------------ | ----------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `synced`   | no           | nome di valore sincronizzato                    | nessuno     | Il valore sincronizzato che le chiavi qui sotto verificano. Senza `synced` non verificano nulla                                                                                                         |
| `is`       | no           | testo, numero o vero/falso                      | nessuno     | Con `synced`: il valore deve essere uguale a questo                                                                                                                                                     |
| `isNot`    | no           | testo, numero o vero/falso                      | nessuno     | Con `synced`: il valore non deve essere uguale a questo                                                                                                                                                 |
| `atLeast`  | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero, uguale o superiore a questo                                                                                                                              |
| `atMost`   | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero, uguale o inferiore a questo                                                                                                                              |
| `above`    | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero strettamente superiore a questo                                                                                                                           |
| `below`    | no           | numero                                          | nessuno     | Con `synced`: il valore deve essere un numero strettamente inferiore a questo                                                                                                                           |
| `set`      | no           | booleano                                        | `true`      | Con `synced`: `true` richiede che il valore sia impostato, anche da un predefinito. `false` mostra la riga solo mentre il valore non è impostato                                                        |
| `data`     | no           | una verifica o un elenco di verifiche           | nessuno     | Verifiche come nella sezione dei dati sincronizzati, ciascuna deve valere                                                                                                                               |
| `stage`    | no           | nome di fase, o un elenco                       | nessuno     | Mostrata solo mentre il client ha tutte le fasi elencate                                                                                                                                                |
| `notStage` | no           | nome di fase, o un elenco                       | nessuno     | Nascosta mentre il client ha una qualsiasi delle fasi elencate                                                                                                                                          |
| `holds`    | no           | id di oggetto, tag `#`, o `*`                   | nessuno     | Mostrata solo mentre la mano principale o quella secondaria tiene un oggetto che corrisponde                                                                                                            |
| `screen`   | no           | `none`, `any`, o un nome di classe di schermata | any         | `none` mostra solo con nessuna schermata aperta, `any` solo mentre ce n'è una aperta. Un nome di classe, come `InventoryScreen`, corrisponde a quella schermata senza distinguere maiuscole e minuscole |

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

`data/<namespace>/scripts/client/*.json` (client RDPL)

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
{ "event": "client_event", "class": "net.minecraftforge.client.event.ScreenEvent$Init$Post", "script": "rdpl.actionbar('Opened ' + event.getScreen().getClass().getSimpleName());" }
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

| Chiave       | Obbligatorio                | Valore                        | Predefinito | Cosa fa                                                                                                                                                         |
| ------------ | --------------------------- | ----------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                          | elenco di stringhe            | nessuno     | Id di mod, namespace del pacchetto o opzioni `config:` che devono essere presenti                                                                               |
| `event`      | sì                          | uno dei tipi qui sopra        | nessuno     | Il tipo di evento. Un tipo sconosciuto o mancante viene registrato nel log e la voce è ignorata                                                                 |
| `every`      | no                          | tick interi, almeno 1         | `20`        | Tick del client tra un'esecuzione e l'altra, solo per `client_tick`                                                                                             |
| `filter`     | no                          | oggetto                       | tutti       | Le chiavi di filtro qui sopra                                                                                                                                   |
| `when`       | no                          | oggetto                       | nessuno     | Condizioni che il client può verificare. Una chiave che non riesce a leggere rifiuta la voce, e il log indica la chiave (vedi sotto)                            |
| `show`       | no                          | elenco di id di file HUD      | nessuno     | Mostra di nuovo questi elementi HUD, come `mypack:mana`                                                                                                         |
| `hide`       | no                          | elenco di id di file HUD      | nessuno     | Nasconde questi elementi HUD finché non parte uno `show` per lo stesso id                                                                                       |
| `sound`      | no                          | id di evento sonoro           | nessuno     | Riproduce questo suono nella categoria UI, senza posizione. Un id non registrato viene registrato nel log una volta e non riproduce nulla                       |
| `volume`     | no                          | numero                        | `1.0`       | Il volume del suono                                                                                                                                             |
| `pitch`      | no                          | numero                        | `1.0`       | L'intonazione del suono                                                                                                                                         |
| `line`       | `debug_text` obbligatoria   | testo con segnaposto `{nome}` | nessuno     | La riga F3 aggiunta. Ammessa solo su `debug_text`, e obbligatoria lì                                                                                            |
| `side`       | no                          | `left` o `right`              | `left`      | In quale colonna F3 va la riga. Solo per `debug_text`                                                                                                           |
| `color`      | no                          | colore esadecimale            | `#000000`   | Il colore della scatola. Solo per `block_highlight`                                                                                                             |
| `alpha`      | no                          | numero da 0 a 1               | `0.4`       | Il livello di trasparenza della scatola. Solo per `block_highlight`                                                                                             |
| `script`     | no                          | testo                         | nessuno     | JavaScript inline da eseguire, vedi [Script client](#script-client). Non con `scriptFile`                                                                       |
| `scriptFile` | no                          | percorso                      | nessuno     | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                                                                       |
| `key`        | `key_press` obbligatoria    | id di tasto                   | nessuno     | Il tasto a cui la voce si mette in ascolto, come `mypack:board`. Solo per `key_press`                                                                           |
| `class`      | `client_event` obbligatoria | testo                         | nessuno     | Il nome completo della classe di evento da ascoltare, come in un `mod_event`. Solo per `client_event`                                                           |
| `bus`        | no                          | `forge`                       | `forge`     | Il bus di eventi su cui viene pubblicata la classe. Solo `forge` è accettato: un altro bus viene registrato nel log e la voce ignorata. Solo per `client_event` |
| `subclasses` | no                          | booleano                      | `false`     | `true` esegue la voce anche per ogni classe di evento che estende `class`. Solo per `client_event`                                                              |

Ogni chiave di `when` che il client non riesce a leggere rende la voce rifiutata, e il log la indica: `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, e le chiavi di squadra, punteggio e dieta. Una voce del genere viene registrata nel log come `when keys ... are only testable on the server, so a client event cannot use them; ignoring the entry`. Le altre chiavi di `when` si usano come sul server. Un `when` con un `script` viene rifiutato anche lui: `a client event cannot use a when script, ignoring the entry`.

#### Script client

Una voce client con `script` o `scriptFile` lo esegue sul thread del client ogni volta che l'evento scatta, dopo che passano il `filter` e il `when` della voce. Lo script riceve l'oggetto [rdpl del client](#loggetto-rdpl-client), `player` (anche `null` dove indicato) e i valori del suo tipo:

| Tipo                                                           | Lo script riceve anche                                                                                                                                                       | Un risultato `"cancel"`                                                        |
| -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------ |
| `client_start`, `client_login`, `client_logout`, `client_tick` | Nient'altro. `client_start` e `client_logout` non hanno giocatore, quindi `player` è `null`                                                                                  | Salta `show`, `hide` e `sound` della voce                                      |
| `tooltip`                                                      | `item` (lo stack), `lines` (le righe del tooltip come elenco che lo script modifica sul posto), `advanced` (vero con F3+H attivo). `filter.item` sceglie l'oggetto           | Niente                                                                         |
| `screen_open`                                                  | `screen` (il nome semplice della classe della nuova schermata, come `InventoryScreen`) e `title` (il titolo della schermata, il testo di `getTitle()`, che può essere vuoto) | La schermata non si apre, e le voci successive non girano                      |
| `key_press`                                                    | `key` (l'id del tasto)                                                                                                                                                       | Salta `show`, `hide` e `sound` della voce                                      |
| `debug_text`                                                   | `left` e `right`, gli elenchi di righe che il pacchetto aggiunge alle colonne F3. Contengono solo le righe del pacchetto, prima quelle `line`, anche con BetterF3            | Niente                                                                         |
| `block_highlight`                                              | `pos` e `state` del blocco guardato                                                                                                                                          | Nasconde la scatola. Senza, resta la scatola che la voce disegnerebbe comunque |
| `client_event`                                                 | `event`, l'oggetto evento. La voce viene saltata finché non c'è un giocatore                                                                                                 | Annulla l'evento quando può essere annullato                                   |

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

`data/<namespace>/scripts/registries/*.json`

Il nome del file lo scegli tu. RDPL legge ogni file JSON della cartella, e le voci di più file si applicano tutte. Uno script di registro aggiunge oggetti a uno dei registri integrati del gioco mentre il gioco si carica, cosa che un pacchetto altrimenti non può fare. Come blocchi e oggetti, richiede che la categoria `content` abbia `load` attivo e `vanillaClients` disattivo.

```json
{
  "registry": "minecraft:item",
  "scriptFile": "scripts/my_items.js"
}
```

```js
var Item = java("net.minecraft.world.item.Item");
var Properties = java("net.minecraft.world.item.Item$Properties");
var Food = java("net.minecraft.world.food.FoodProperties$Builder");
var food = new Food().nutrition(4).saturationMod(0.3).build();
registry.register("mypack:script_food", new Item(new Properties().food(food)));
```

| Chiave       | Obbligatorio  | Valore           | Predefinito | Cosa fa                                                                                                                         |
| ------------ | ------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `registry`   | sì            | nome di registro | nessuno     | Il registro a cui aggiungere, come `minecraft:item` o `minecraft:block`. Si può aggiungere solo ai registri integrati del gioco |
| `script`     | una delle due | testo            | nessuno     | JavaScript inline da eseguire                                                                                                   |
| `scriptFile` | una delle due | percorso         | nessuno     | Un percorso sotto `scripts/` nello stesso namespace, che termina in `.js`                                                       |

Lo script gira una volta, quando quel registro si apre per la registrazione, dopo che ogni mod ha registrato i propri. Riceve due cose:

- `registry` ha un solo metodo, `register(name, object)`, che aggiunge `object` sotto `name`.
- `java(className)` restituisce una classe Java per nome completo, così lo script può costruire l'oggetto. Ogni tipo di script lo riceve, non solo gli script di registro. Una classe che non esiste fallisce con `The class <name> was not found`.

Lo script non riceve `rdpl`, perché nessun mondo esiste ancora.

`register` scrive un messaggio nel log e salta l'oggetto, e lo script prosegue, nei casi seguenti:

- l'oggetto non è del tipo che il registro contiene: `is not a <type>, not registering it`
- il nome non è un id valido: `could not be registered: not a valid name`
- il nome non sta nel namespace del pack: `is not in the pack namespace <namespace>, not registering it`
- il nome è già preso: `is already registered in <registry>, skipping it`
- il registro stesso rifiuta l'oggetto: `could not be registered`

Un successo scrive nel log `Script <name> registered <id> in <registry>`.

RDPL scrive nel log la voce e la ignora nei casi seguenti:

- manca `registry`: `needs a registry`
- la voce non ha uno script: `needs script or scriptFile`
- agli script non è consentito aggiungere a quel registro: `the registry '<name>' is not a registry that scripts can add to, ignoring it`
- nessuna mod fornisce il registro: `no mod provides the registry '<name>', ignoring it`

Uno script che fallisce o supera il limite di tempo viene spento fino al prossimo ricaricamento.

Un oggetto registrato così ha solo ciò che gli ha dato lo script. Un blocco o un oggetto ha ancora bisogno del proprio modello, della propria texture e delle proprie voci di lingua.

### Script in qualsiasi definizione

Molte definizioni accettano uno script accanto alla propria chiave di funzione, con sempre le stesse quattro chiavi di script:

- `script`: lo script come testo, scritto in linea.
- `scriptFile`: il percorso di un file `.js` sotto `scripts/`, come `"scriptFile": "scripts/greet.js"`. Dai `script` o `scriptFile`, non entrambi.
- `args`: un oggetto di valori che lo script legge come `args`. Uno script può servire molte voci, ciascuna con i propri valori.
- `include`: un elenco di percorsi `.js` eseguiti per primi, nello stesso ambito, così le loro funzioni sono disponibili allo script. Uno mancante scrive nel log `Script <id> not found` una volta.

Le chiavi arrivano in due forme. Nella forma a oggetto, una chiave che accetta un id di funzione accetta anche un oggetto con `runs` e le chiavi di script:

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

| Posto                         | Chiavi                                        | Forma   |
| ----------------------------- | --------------------------------------------- | ------- |
| Dialogo                       | `opens`, `closes`                             | Oggetto |
| Ordine di lavoro              | `wins`                                        | Oggetto |
| Impostazioni modello mondo    | `pregenRuns`, `resetRuns`                     | Oggetto |
| Raid                          | `starts`, `onWave`, `wins`, `loses`           | Oggetto |
| Squadra                       | `leadRuns`                                    | Oggetto |
| Risultato gioco da tavolo     | `wins`, `loses`, `draws`                      | Oggetto |
| Mazzo, una voce per carta     | `runs`                                        | Oggetto |
| Esposizione                   | `onClear`, e `onEnter` di un livello          | Oggetto |
| Reazione di fluidi            | `function`                                    | Oggetto |
| Regola di zona                | `enter`, `leave`                              | Oggetto |
| Fuoco d'artificio             | `detonate`                                    | Oggetto |
| File di rango del mob         | `runs`                                        | Piatta  |
| File di regola di danno       | `runs`                                        | Piatta  |
| File di sostituzione di spawn | `runs`                                        | Piatta  |
| File di pianificazione        | `runs`                                        | Piatta  |
| Livello di varietà del cibo   | `runs`                                        | Piatta  |
| Ingresso di fase dell'entità  | `runs` e `leaveRuns`, uno script per entrambi | Piatta  |
| Carta                         | `runs`                                        | Piatta  |
| Risposta di dialogo           | `runs`                                        | Piatta  |
| Regola di drop di blocco      | `runs`                                        | Piatta  |
| Voce di drop del mob          | `runs`                                        | Piatta  |
| Scadenza del cancello         | `function`, dentro `onExpire`                 | Piatta  |
| Comando del pacchetto         | `runs`                                        | Piatta  |

Quando sono dati una funzione e uno script, prima viene eseguita la funzione, poi lo script. Una carta, una risposta di dialogo e la scadenza di un cancello fanno eccezione: lì lo script viene eseguito per primo, e quando restituisce `"cancel"` la funzione non viene eseguita.

Un `when` di una carta, di un cancello, di una zona, di una regola di artigianato, dell'inizio o di una risposta di dialogo, di un drop di blocco, di un drop di mob o del bottino di un giocatore accetta anche un membro `script`, accanto alle sue chiavi JSON. Lo script restituisce true o false, e la condizione vale solo quando restituisce true. Per un drop di mob, `when` giudica il mob, che lo script vede come `entity`.

Uno script che restituisce `"cancel"` annulla l'evento dove il suo innesco può essere annullato: una regola di danno (nessun danno), la scadenza di un cancello (il giocatore resta per il resto di quella permanenza), una carta, una risposta di dialogo (rifiutata, e il nodo viene disegnato di nuovo), uno script di drop di blocco o di mob (i drop vengono cancellati) e una regola di artigianato (la creazione viene rifiutata).

Uno script che fallisce non conta come nessuna modifica, quindi uno script rotto non rompe mai la definizione intorno a sé. Ogni fallimento scrive nel log un errore con lo stack trace dello script, fino al `errorLogLimit` impostato nella configurazione della mod; dopo, gli errori dello script non vengono più registrati fino al prossimo ricaricamento. Un ricaricamento svuota insieme `memory`, le funzioni pianificate e gli script compilati.

### Dove vanno i file degli script

Tutto ciò che riguarda gli script sta sotto la cartella `scripts/` del pack. Le voci di evento vanno in `scripts/events/`. Un file `.js` può stare ovunque sotto `scripts/`, e il valore di `scriptFile` è il suo percorso dentro la cartella del namespace: `"scriptFile": "scripts/trophy_altar.js"` legge `<namespace>/scripts/trophy_altar.js`.

Anche questi indicano uno script con `script` o `scriptFile`, allo stesso modo:

- un oggetto (vedi [Oggetti](03-blocks-and-items-1.md#oggetti))
- un file di riscrittura delle ricette (vedi [Scambi di ricette](04-crafting-loot-and-trade.md#scambi-di-ricette))
- un comando del pacchetto (vedi [Comandi del pacchetto](11-reference.md#comandi-del-pacchetto))

Uno script di oggetto gira sul server quando un giocatore fa clic destro con l'oggetto. Riceve `rdpl`, `item` (la pila in quella mano) e `hand` (il testo `MAIN_HAND` o `OFF_HAND`). Un risultato `"cancel"` salta soltanto il `cooldown` dell'oggetto. Il clic destro in sé non viene annullato.

Uno script di comando riceve `rdpl`, `sender` (vedi [Comandi del pacchetto](11-reference.md#comandi-del-pacchetto) per i suoi metodi) e una variabile per ogni argomento.

Le voci degli script client vanno in `scripts/client/`, e i loro file `.js` stanno sotto `scripts/` come gli altri, indicati da `scriptFile` allo stesso modo. Li legge il client, non il server, e fanno parte degli [Eventi client](#eventi-client). Un file HUD può indicare anche uno script per una parte, vedi [Script HUD](#script-hud). F3+T li ricarica: riscansiona i pack, svuota gli script compilati, i conteggi dei fallimenti, la `memory()` del client e le funzioni programmate, e rilegge i file.

### L'oggetto rdpl

Uno script raggiunge il gioco tramite `rdpl`. I suoi membri:

```js
if (rdpl.score("altar") < 3) { rdpl.setScore("altar", rdpl.score("altar") + 1); rdpl.actionbar("The altar hums"); } else { "cancel"; }
rdpl.data().set("reward", { name: "Vault", loot: [rdpl.stack("minecraft:diamond", 3)], tries: [1, 2] });
```

| Membro                                               | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `player`                                             | Il giocatore, o `null` quando l'evento non ne ha uno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `level`                                              | Il mondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `runCommand(command)`                                | Esegue un comando come il giocatore, o alla spawn del mondo se non c'è, al livello di permesso 2. Restituisce `true` in caso di successo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `give(item, count)`                                  | Dà al giocatore una quantità di un oggetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `actionbar(text)`                                    | Mostra un testo sulla barra delle azioni del giocatore. Non fa nulla se non c'è nessun giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `cooldown(item, time)`                               | Mette l'oggetto in cooldown per il giocatore, per quel tempo: un numero di tick, o un testo come `"500ms"` o `"1.5s"` (vedi `schedule`). Non fa nulla quando non c'è un giocatore. Un oggetto sconosciuto, o un tempo che non è un numero né un testo del genere, genera un errore di script, con o senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `card(id, "key=value", ...)`                         | Mostra una carta al giocatore, con i suoi argomenti. Restituisce false per un id di carta sconosciuto o quando non c'è nessun giocatore, altrimenti true. Un argomento che non è `key=value` viene ignorato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `schedule(time, function)`                           | Esegue la funzione dopo quel tempo, e mai prima di 1 tick. Il tempo è un numero di tick, o un testo con un numero e `ms` o `s`, come `"500ms"` o `"0.3s"`, che può avere decimali. Il testo conta 20 tick al secondo e arrotonda per eccesso, quindi `"3s"` vale 60 tick, `"500ms"` vale 10, `"0.3s"` vale 6 e `"1ms"` vale 1. Qualsiasi altro testo, come `"junk"`, è un errore di script, `Script <name> failed: A script gives the time "junk", which is neither a number of ticks nor text such as "500ms" or "1.5s", so nothing is done`, e non viene programmato nulla. Al massimo 1000 funzioni possono attendere alla volta; le altre vengono scartate. Un ricaricamento o l'arresto del server svuota la coda. Una funzione pianificata da un evento con un giocatore viene scartata se quel giocatore è offline quando scade                                                                                                                                        |
| `data()`, `data(player)`, `teamData(name)`           | Un archivio salvato con `get`, `set`, `has` e `remove`. Contiene testi, numeri, `true`/`false`, oggetti, array, pile di oggetti e compound NBT, ed è conservato nel salvataggio del mondo. `get` restituisce un oggetto o un array come copia nuova, quindi modificalo e rifallo `set` per mantenere la modifica; una pila torna come pila di oggetto. `set` genera un errore di script, indica la chiave e mantiene il vecchio valore quando il valore contiene una funzione o un altro oggetto Java, un oggetto con la chiave `rdpl_type`, un oggetto che contiene se stesso, più di 16 livelli di annidamento, o più di 64 KB una volta salvato. Un numero viene salvato come numero, mai come byte. `data()` è quello del mondo, `data(player)` del giocatore e `teamData(name)` di una squadra. `data()` e `teamData` restituiscono `null` quando il mondo non ha uno spazio di archiviazione. `data(player)` genera un errore di script quando non c'è nessun giocatore |
| `stack(item, count)`, `stack(saved)`                 | Crea una pila di oggetti da un id come `minecraft:diamond` e una quantità, oppure da un compound di pila di oggetti salvato, come un compound NBT salvato con `data()`. Un oggetto sconosciuto, una quantità sotto 1 o un compound salvato vuoto genera un errore di script. Non esiste `stack(item, count, meta)` su questa versione, perché gli oggetti non hanno metadati: indica l'oggetto stesso, come `minecraft:white_wool`. La pila ha tutti i metodi di una pila di oggetti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `clearData(scope)`                                   | Svuota un archivio salvato. L'ambito è `"world"`, `"player"` per il giocatore per cui gira lo script, o `"team:<name>"`. Qualsiasi altro ambito genera un errore di script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `sync(name, value)`                                  | Imposta un valore sincronizzato per il giocatore, o per il mondo quando l'evento non ha un giocatore. Il valore deve essere un testo, un numero o true/false; ogni altro valore genera un errore di script. Restituisce true quando il valore viene impostato, e false quando le regole di sincronizzazione lo rifiutano (il log dice perché)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `syncTo(player, name, value)`                        | Lo stesso per un altro giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `syncAll(name, value)`                               | Lo stesso per il mondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `unsync(name)`                                       | Rimuove il valore del giocatore, o quello del mondo quando l'evento non ha un giocatore. Restituisce true quando un valore è stato rimosso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `synced(name)`                                       | Legge un valore sincronizzato: quello proprio del giocatore, poi quello del mondo, poi il predefinito. Quando l'evento non ha un giocatore, controlla solo il valore del mondo, poi il predefinito. Restituisce `null` quando non ne è impostato nessuno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hasStage(tag)`, `addStage(tag)`, `removeStage(tag)` | Controlla, aggiunge o rimuove uno stage: uno stage di GameStages oppure un tag sul giocatore, a seconda del provider di stage scelto dal pack (vedi [Opzioni del pack](02-how-packs-work.md#opzioni-del-pack)). Senza giocatore, `hasStage` restituisce false e gli altri due non fanno nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `score(objective)`, `setScore(objective, value)`     | Legge o imposta il punteggio del giocatore su un obiettivo dello scoreboard. Senza giocatore, `score` restituisce 0 e `setScore` non fa nulla. `setScore` genera un errore di script per un obiettivo sconosciuto, con o senza giocatore                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hasAdvancement(id)`                                 | Vero quando il giocatore ha il progresso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.scan(player, match)`                          | Conta gli oggetti corrispondenti nell'inventario del giocatore e nelle shulker box che contiene. `match` è un id di oggetto, una forma `#`, o una funzione che riceve ogni pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `world.scanAt(x, y, z, match)`                       | Lo stesso, per un blocco contenitore in quella posizione                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `world.capability(x, y, z, type)`                    | Il gestore del blocco in quella posizione per `"items"`, `"fluids"` o `"energy"`. Chiede prima al blocco senza lato, poi a ciascuno dei sei lati. `"items"` funziona anche per ogni blocco inventario semplice. Restituisce `null` quando il chunk non è caricato, il blocco non ha quel gestore, o `type` è altro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `world.placeStructure(template, x, y, z)`            | Piazza un modello di struttura nella posizione. Restituisce false quando quel modello non esiste                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `world.summon(id, x, y, z, nbt)`                     | Fa comparire un'entità nella posizione, con NBT facoltativo. Un NBT non valido genera un errore di script (`Bad entity NBT`). Restituisce false quando l'entità non può essere creata. Con NBT vuoto, un mob riceve anche la stessa preparazione alla comparsa del comando `/summon`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `run(kind, id, args)`                                | Avvia per il giocatore una carta, un dialogo, un cancello, un comando, un round o una zona. `args` è un oggetto di coppie `key` e `value` che una carta riceve; gli altri tipi lo ignorano. Restituisce false, e scrive nel log il motivo, quando il pack non conserva un id del genere o manca un giocatore che serve. Qualsiasi altro tipo scrive nel log `A script runs the kind <kind>, which is not card, dialog, gate, command, round or zone, so nothing is started`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `loot(table)`                                        | Tira la tabella di bottino con quell'id, come `minecraft:chests/simple_dungeon`, nella posizione del giocatore (la spawn del mondo senza giocatore), e restituisce le pile come lista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `def(kind, id)`                                      | Il JSON caricato di una definizione di quel tipo, come `cards` o `dialogs`, in sola lettura. L'oggetto è congelato, quindi modifica una copia. Restituisce `undefined`, e scrive nel log il motivo, per un tipo sconosciuto, un file mancante o non valido, o quando non gira nessuno script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `emit(name, values)`                                 | Lancia l'evento di script `pack:<name>` per le voci di `scripts/events` che lo nominano, con `values` come loro binding. Restituisce true quando una di esse annulla, altrimenti false                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |

#### L'oggetto rdpl client

Uno script client riceve un `rdpl` più piccolo. I membri del server `data`, `runCommand`, `give`, `summon` e `sync`, e il resto della tabella sopra, non esistono lì, e chiamarne uno è un errore di script che lo nomina.

```js
if (rdpl.keyDown("key.keyboard.left.shift") && rdpl.synced("mana") < 5) { rdpl.actionbar("Low on mana"); }
rdpl.send("mypack:cast", { spell: "fire", power: 3 });
rdpl.schedule(40, function () { rdpl.sound("minecraft:block.note_block.pling"); });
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

Uno script di evento, uno script di oggetto e una funzione pianificata ricevono questi, oltre a `java`:

- l'oggetto `rdpl`
- i valori che l'evento fornisce (vedi la tabella dei tipi di evento)
- ciò che restituiscono i metodi di quegli oggetti

Ogni tipo di script riceve `java(className)`. Restituisce la classe con quel nome completo, come `net.minecraft.world.item.Item`, così lo script può chiamarne i metodi statici o costruire un oggetto con `new`. Può caricare qualsiasi classe del classpath del gioco, senza lista di consenso, e nessuna classe viene rifiutata, `java.lang.Runtime` e gli oggetti di riflessione compresi. Se la classe non è ancora caricata, la chiamata la carica e la inizializza. Un nome che non è una classe fallisce con `The class <name> was not found`. Una classe che richiede una classe che da questo lato non c'è, come un server che usa una classe i cui metodi nominano tipi solo client, fallisce con `The class <name> cannot be used on this side`, indicando la classe mancante, e il server continua a girare. `Packages` non esiste in nessuno script.

`rdpl.implement(interfaceName, methods)` restituisce un oggetto Java che implementa l'interfaccia con quel nome completo, così uno script può passare un listener a una classe Java che ne richiede uno. `methods` è un oggetto le cui proprietà funzione sono i metodi dell'interfaccia, come `rdpl.implement("some.mod.Listener", { onDone: function (source) { rdpl.setScore("done", 1); } })`. Una chiamata all'oggetto esegue la funzione corrispondente sul thread del server, con lo stesso limite di tempo e budget di tick di ogni altra esecuzione di script. Gli argomenti arrivano alla funzione come valori di script, e il suo risultato viene convertito nel tipo di ritorno del metodo. Un metodo che l'oggetto non ha esegue il metodo predefinito dell'interfaccia quando ne ha uno, altrimenti restituisce il valore zero del suo tipo di ritorno (0, false o null) e scrive una riga nel log. `equals`, `hashCode` e `toString` agiscono sull'oggetto stesso. Una chiamata da un thread diverso da quello del server non esegue lo script, restituisce il valore zero e scrive una riga nel log. Una funzione che lancia un'eccezione viene registrata come qualsiasi errore di script, e la chiamata restituisce il valore zero.

### Limiti

- Un'esecuzione si ferma dopo 50 ms, e l'errore nel log indica lo script. Il motore controlla l'orologio ogni 10000 istruzioni, quindi un'esecuzione può superare il limite di poco.
- Un `try`/`catch` non può tenere in vita un'esecuzione oltre questo limite.
- Gli errori vengono registrati con il percorso nel pack dello script. Non fanno mai crashare il gioco.
- `every` e i filtri vengono controllati prima che uno script venga eseguito, quindi una voce che non corrisponde costa quasi nulla.
- Gli script vengono compilati una volta e tenuti in cache fino a `/rdplserver reload`.
- Uno script client si ferma dopo 5 ms per esecuzione. Non c'è un'impostazione per questo, e vale lo stesso controllo dell'orologio ogni 10000 istruzioni, quindi può superare il limite di poco.
- Uno script che fallisce o supera il tempo limite tre volte di seguito viene spento fino al prossimo ricaricamento. Una corsa pulita riparte il conteggio, e i fallimenti contano contro lo script, quindi uno script `tooltip` che fallisce a ogni passaggio del mouse si spegne dopo tre passaggi. Sul server, `disableOnError` stabilisce quali tipi lo fanno.
- Uno script client che viene spento, o che fallisce, viene solo registrato in `logs/rdpl.log` della cartella di esecuzione del client. Nessuno viene avvisato in chat.
- Un messaggio inviato con `rdpl.send` è al massimo di 2048 byte di JSON sotto un nome di al massimo 96 caratteri, e il server ne accetta uno per giocatore ogni `every` tick. Vedi [Messaggi da un client](#messaggi-da-un-client).

Questi limiti si impostano nella categoria `scripts` della configurazione:

```json
{
  "scripts": {
    "disableOnError": ["player_tick", "item_use"],
    "errorLogLimit": 20,
    "timeLimitMs": 50,
    "tickBudgetMs": 10,
    "maxScheduledPerScript": 200,
    "respectClaims": true
  }
}
```

| Impostazione            | Tipo                                 | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                          |
| ----------------------- | ------------------------------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disableOnError`        | elenco di tipi di evento, o `none`   | vuoto       | I tipi che disattivano uno script fino al prossimo ricaricamento quando fallisce o dura troppo. Vuoto mantiene il predefinito: ogni tipo tranne `block_place`, `block_break`, `entity_hurt`, `entity_spawn`, `entity_despawn` e `player_login`. `none` non disattiva nessuno script. Un elenco sostituisce l'insieme predefinito |
| `errorLogLimit`         | numero intero, `0` per nessun limite | `0`         | Quanti errori il log riporta per uno script. Al limite una riga dice che lo script ha registrato quel numero, e i suoi errori successivi non vengono registrati fino al prossimo ricaricamento                                                                                                                                   |
| `timeLimitMs`           | millisecondi, almeno 1               | `50`        | Quanto può durare una singola esecuzione di uno script prima che venga fermata                                                                                                                                                                                                                                                   |
| `tickBudgetMs`          | millisecondi, `0` per nessun limite  | `0`         | Il massimo che tutti gli script insieme possono usare in un tick del server. Un'esecuzione che partirebbe oltre quel punto attende il tick successivo, e le funzioni pianificate in scadenza aspettano in coda                                                                                                                   |
| `maxScheduledPerScript` | numero intero, `0` per nessun limite | `0`         | Quante funzioni pianificate uno script può avere in attesa alla volta. Quelle in più vengono scartate                                                                                                                                                                                                                            |
| `respectClaims`         | `true` o `false`                     | `false`     | `true`: `placeStructure`, `summon`, la forma con posizione di `capability` e di `scanAt` rifiutano un punto dentro un claim in cui il giocatore dello script non può costruire. Senza giocatore, qualsiasi claim rifiuta. `false` ignora i claim                                                                                 |

## Il livello di controllo

*controllo*

Tutto ciò che ferma o modifica la generazione è raggruppato, e ogni gruppo ha una chiave nella categoria `control` della configurazione, con tre valori:

| Valore    | Cosa significa                                                                            |
| --------- | ----------------------------------------------------------------------------------------- |
| `default` | Decide il pack. I valori predefiniti di questa mod riempiono ciò che il pack lascia fuori |
| `global`  | Le impostazioni del pack vengono ignorate e si usano i valori predefiniti di questa mod   |
| `off`     | Il gruppo è disattivato del tutto e nessun pack può attivarlo                             |

I gruppi sono `ores`, `generators`, `biomes`, `structures`, `spawning`, `bedrock`, `voidWorld`, `recipes`, `terrain`, `replacements`, `villages`, `entities`, `chunks`, `blastPlaster`, `ownership`, `claims`, `commands` e `server`.

Le impostazioni si risolvono **sezione del bioma → modello di mondo → predefinito**. La configurazione decide solo chi vince; le impostazioni vanno nel blocco `settings` di un modello di mondo. Le versioni precedenti le leggevano anche dalla configurazione: un valore lasciato lì viene ignorato, quindi spostalo in un modello di mondo:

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

Con il `control` di un gruppo su `default` questi prevalgono, su `global` vengono ignorati e si usano i valori predefiniti, e su `off` l'intero gruppo non fa nulla qualunque cosa dica un pack. Una chiave che un modello indica e che nulla legge viene segnalata una volta nel log, e lo stesso vale per una chiave in una sezione `biomes` che non è un'impostazione dei villaggi.

Il file di configurazione è `config/resourcedatapackloader-common.toml`. Ogni chiave qui sotto marcata **solo configurazione** ha lo stesso nome lì, sotto la sua categoria, e un elenco si scrive come l'elenco TOML che usa il formato di configurazione del gioco.

## Cosa fa ogni gruppo

*controllo*

Ogni impostazione qui sotto viene letta tramite il suo gruppo, quindi la chiave `control` del gruppo decide se il valore di un pack viene letto. Un'impostazione che un pack può impostare compare nel blocco `settings` di un modello di mondo con lo stesso nome; una contrassegnata **solo configurazione** viene letta solo dalla configurazione, e un pack che la scrive riceve un avviso e viene ignorato.

### Minerali

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "logBlockedOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectDrops": false,
    "prospectSlow": 2,
    "prospectWear": 2,
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "blockOreDimensionsAreBlacklist": false
  }
}
```

`control.ores` decide questo gruppo. Blocca la generazione dei minerali per mod e per tipo di minerale.

| Impostazione                     | Tipo                | Predefinito     | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | ------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano            | `false`         | `true`: impedisce a ogni mod, e a Minecraft stesso, di generare minerali. Generano ancora solo le mod in oreWhitelist. Un minerale è una feature piazzata costruita sulla feature di minerale del gioco o su quella di minerale sparso, quelle per cui 1.12.2 sollevava il proprio evento dei minerali, il che copre i minerali di Minecraft e della maggior parte delle mod, terra, ghiaia e i tipi di pietra. Le voci di worldgen di un pack non vengono mai bloccate, né da questa né da oreTypes. `false`: nessun minerale viene bloccato |
| `logBlockedOres`                 | booleano            | `true`          | `true`: registra nel log la prima volta che ogni mod e tipo di minerale viene respinto. `false`: non registra nulla                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `oreWhitelist`                   | elenco di id di mod | `["minecraft"]` | Le mod a cui è ancora consentito generare minerali mentre `blockOres` è `true`                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `prospectItems`                  | elenco              | vuoto           | Oggetti con cui si sondano le voci di worldgen a forma di filone quando un giocatore accovacciato rompe un blocco con uno di essi, come item=entry\|entry[,radius in chunks] o item=*[,radius], ad es. minecraft:compass=iron_vein\|coal_seam o mypack:rod=*,12. La lettura indica il minerale e una direzione della bussola                                                                                                                                                                                                                  |
| `prospectItemsAreBlacklist`      | booleano            | `false`         | `true`: l'elenco di ogni oggetto contiene le voci che non legge. `false`: contiene le voci che legge                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `prospectDrops`                  | booleano            | `false`         | `true`: un blocco rotto in modalità prospezione fa comunque cadere i drop e dà esperienza. `false`: il campione viene consumato                                                                                                                                                                                                                                                                                                                                                                                                               |
| `prospectSlow`                   | intero, da 1 a 100  | `2`             | Quante volte più a lungo un giocatore accovacciato con un oggetto contrassegnato impiega a rompere un blocco. `1` è la velocità normale                                                                                                                                                                                                                                                                                                                                                                                                       |
| `prospectWear`                   | intero, da 2 a 1000 | `2`             | Quante volte l'usura normale costa allo strumento ogni blocco rotto in prospezione. `2`, il doppio, è il minimo consentito, e un oggetto senza durabilità non paga nulla                                                                                                                                                                                                                                                                                                                                                                      |
| `oreTypes`                       | elenco              | vuoto           | Tipi di minerale a cui si applica, chiunque li generi e qualunque cosa dica la whitelist. Tipi noti: COAL, IRON, COPPER, GOLD, REDSTONE, DIAMOND, LAPIS, EMERALD, QUARTZ, DIRT, GRAVEL, DIORITE, GRANITE, ANDESITE, TUFF, CLAY, SILVERFISH, CUSTOM per qualsiasi altro minerale                                                                                                                                                                                                                                                               |
| `oreTypesAreBlacklist`           | booleano            | `true`          | `true`: i tipi in `oreTypes` sono quelli bloccati. `false`: generano solo quei tipi                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `blockOreDimensions`             | elenco              | vuoto           | Le dimensioni a cui si applica il blocco dei minerali, vuoto significa tutte. Una dimensione fuori dall'ambito non viene toccata affatto, quindi i minerali di un'altra mod vi si generano mentre l'Overworld resta bloccato                                                                                                                                                                                                                                                                                                                  |
| `blockOreDimensionsAreBlacklist` | booleano            | `false`         | `true`: le dimensioni elencate sono quelle lasciate in pace. `false`: solo le dimensioni elencate sono interessate                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Biomi

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedBiomes": true,
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:badlands", "minecraft:wooded_badlands"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": ["minecraft:overworld"],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

`control.biomes` decide questo gruppo. Blocca i biomi per mod e per nome, e stabilisce cosa li sostituisce.

| Impostazione                       | Tipo                | Predefinito               | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------------------------- | ------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedBiomes`                 | booleano            | `true`                    | `true`: registra nel log un conteggio per mod di quali biomi sono stati bloccati. `false`: non viene registrato nulla                                                                                                                                                                                                                                                                     |
| `blockBiomes`                      | booleano            | `false`                   | `true`: impedisce la generazione di ogni bioma tranne quelli delle mod in biomeWhitelist. I biomi bloccati diventano il bioma vuoto, oppure ciò che indicano i ruoli e il ripiego del modello di mondo. Bloccare ogni bioma mentre il modello di mondo è vuoto, senza ruoli e con un predefinito vuoto, rende le voidWorldDimensions un mondo vuoto. `false`: nessun bioma viene bloccato |
| `biomeWhitelist`                   | elenco di id di mod | `["minecraft"]`           | Le mod i cui biomi si generano ancora mentre `blockBiomes` è `true`. Un bioma di un pack usa il namespace del pack                                                                                                                                                                                                                                                                        |
| `biomeNames`                       | elenco              | vuoto                     | Biomi a cui si applica, per id come minecraft:birch_forest o per il nome che mostra il gioco, come Foresta di betulle. Come blacklist vengono bloccati chiunque li possieda. Come whitelist, un bioma elencato ha comunque bisogno della sua mod in biomeWhitelist mentre blockBiomes è `true`                                                                                            |
| `biomeNamesAreBlacklist`           | booleano            | `true`                    | `true`: i nomi in `biomeNames` vengono bloccati. `false`: si generano solo quei nomi                                                                                                                                                                                                                                                                                                      |
| `blockBiomeDimensions`             | elenco              | `["minecraft:overworld"]` | Le dimensioni a cui si applica il blocco dei biomi. Vuoto significa tutte                                                                                                                                                                                                                                                                                                                 |
| `blockBiomeDimensionsAreBlacklist` | booleano            | `false`                   | `true`: il blocco salta le dimensioni elencate. `false`: si applica solo ad esse                                                                                                                                                                                                                                                                                                          |

`biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` accettano anche voci con pattern e combinate, oltre ai nomi semplici. Questo blocca i badlands e ogni bioma il cui nome nel registro finisce con `ocean`, e ogni bioma con `ocean` nel nome che sia l'oceano profondo o l'oceano freddo:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:badlands",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["minecraft:deep_ocean", "minecraft:cold_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Voce                     | Corrisponde a                                                                                                                                                             |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"name"`                 | Un nome semplice o un nome completo del registro, senza distinguere maiuscole e minuscole                                                                                 |
| `"#tag"`                 | Biomi in un tag di bioma come `#minecraft:is_ocean`, o una parola di tipo di bioma come `#ocean`. Non in `biomeWhitelist`                                                 |
| `{"regex": "<pattern>"}` | Biomi il cui nome completo nel registro, come `minecraft:deep_ocean`, corrisponde a tutto il pattern. In `biomeWhitelist` la voce verifica il bioma, non il suo id di mod |
| `{"and": [<entries>]}`   | Biomi che corrispondono a ogni voce al loro interno                                                                                                                       |
| `{"or": [<entries>]}`    | Biomi che corrispondono ad almeno una voce al loro interno                                                                                                                |

Una voce dentro `and` o `or` è un nome semplice o un altro oggetto. Un pattern che non è una regex valida viene registrato nel log con il file, la lista e il pattern, e la sua voce viene ignorata. Anche un pattern che non corrisponde a nessun bioma registrato viene registrato nel log. Vedi la pagina di riferimento per la tabella completa.

#### Caratteristiche e laghi per bioma

*cosa fa ogni gruppo*

**Una voce di bioma può togliere caratteristiche del mondo e aggiungere un lago.** L'oggetto `biomes` dentro `settings` accetta una voce per bioma, indicata per id o per nome semplice. `remove_features` elenca le caratteristiche che smettono di generarsi nei biomi nominati dalla voce. `lakes` aggiunge un lago di un blocco scelto in essi.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:trees_plains", "minecraft:flower_plains"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      }
    }
  }
}
```

| Chiave            | Tipo          | Predefinito | Cosa fa                                                                                                                                                                                                                                                           |
| ----------------- | ------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | elenco di id  | nessuno     | Caratteristiche piazzate che smettono di generarsi nei biomi nominati dalla voce, per id come `minecraft:trees_plains`. Un id a cui non risponde nessuna caratteristica piazzata del gioco, di una mod o di un pack viene registrato nel log una volta e ignorato |
| `lakes`           | oggetto       | nessuno     | Aggiunge un lago di `block` nei biomi nominati dalla voce, come caratteristica piazzata a sé. Un lago di lava sta sottoterra, un lago di qualunque altro blocco in superficie                                                                                     |
| `lakes.block`     | id di blocco  | nessuno     | Il blocco con cui è riempito il lago, `minecraft:water`, `minecraft:lava` o qualsiasi altro blocco. Obbligatorio                                                                                                                                                  |
| `lakes.chance`    | numero intero | `4`         | Un chunk su questo numero riceve un lago. `1` è ogni chunk. Un valore che non è un numero intero di 1 o più viene registrato nel log e si usa `4`                                                                                                                 |

### Generatori

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": ["minecraft:overworld"],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mymod=ores", "sky_island=structures"],
    "logBlockedGenerators": true
  }
}
```

`control.generators` decide questo gruppo. Blocca la generazione del mondo di altre mod per mod e per ciò che crea. Un generatore è una feature piazzata, appartenente al namespace del suo id; le feature di Minecraft stesso, quelle di questa mod e le voci di worldgen di un pack non vengono mai bloccate.

| Impostazione                           | Tipo                              | Predefinito               | Cosa fa                                                                                                                                                                                                                                                                                                               |
| -------------------------------------- | --------------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                          | `false`                   | `true`: impedisce a ogni mod di generare tramite le proprie feature piazzate, ed è così che le mod aggiungono isole di slime, cristalli delle grotte e simili. Generano ancora solo le mod in generatorWhitelist. `false`: nessun generatore viene bloccato                                                           |
| `generatorWhitelist`                   | elenco di id di mod               | `["minecraft"]`           | Le mod a cui è ancora consentito generare mentre `blockWorldGenerators` è `true`                                                                                                                                                                                                                                      |
| `blockedGenerators`                    | elenco di id di mod o parti di id | vuoto                     | Singoli generatori bloccati senza appello, qualunque cosa dica la whitelist, per id di mod o per parte dell'id di una feature piazzata                                                                                                                                                                                |
| `blockGeneratorDimensions`             | elenco                            | `["minecraft:overworld"]` | Le dimensioni a cui si applica il blocco dei generatori. Vuoto significa tutte                                                                                                                                                                                                                                        |
| `blockGeneratorDimensionsAreBlacklist` | booleano                          | `false`                   | `true`: il blocco salta le dimensioni elencate. `false`: si applica solo ad esse                                                                                                                                                                                                                                      |
| `generatorTypes`                       | elenco                            | vuoto                     | Tipi a cui si applica, chiunque possieda il generatore e qualunque cosa dica la whitelist: `ores`, `structures`, `flora`, `lakes`, `terrain`, oppure `unknown` per quelli che non corrispondono a nulla. Il tipo deriva dalle parole nell'id della feature, quindi `crystal_ore` è ores e `slime_island` è structures |
| `generatorTypesAreBlacklist`           | booleano                          | `true`                    | `true`: i tipi in `generatorTypes` sono quelli bloccati. `false`: generano solo quei tipi                                                                                                                                                                                                                             |
| `generatorTypeMap`                     | elenco di `pattern=type`          | vuoto                     | Tipi per i generatori che l'id non descrive, dove il pattern è un id di mod o parte dell'id di una feature, ad es. mymod=ores. Le voci mappate vengono controllate prima delle parole integrate, quindi correggono anche un tipo che le parole leggono nel modo sbagliato                                             |
| `logBlockedGenerators`                 | booleano                          | `true`                    | `true`: registra nel log ogni generatore con il tipo che gli è stato assegnato la prima volta che viene bloccato. `/rdplserver generators` mostra i totali correnti per mod e tipo. `false`: non viene registrato nulla                                                                                               |

### Sostituzioni

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": ["minecraft:andesite=minecraft:stone", "minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]"],
    "blockReplacementDimensions": ["minecraft:overworld"],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": -64,
    "blockReplacementMaxHeight": 128,
    "blockReplacementKey": "cleanup_v1",
    "logBlockReplacements": true
  }
}
```

`control.replacements` decide questo gruppo. Sostituzione dei blocchi nei chunk che esistono già.

| Impostazione                             | Tipo                    | Predefinito | Cosa fa                                                                                                                                                                                                                                                                           |
| ---------------------------------------- | ----------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | elenco                  | vuoto       | Blocchi scambiati nei chunk mentre si caricano, scritti come block=block con uno stato facoltativo su ciascun lato, come minecraft:andesite=minecraft:stone o minecraft:oak_log[axis=y]=minecraft:spruce_log[axis=y]. Ogni chunk viene elaborato una volta, compresi quelli nuovi |
| `blockReplacementDimensions`             | elenco                  | vuoto       | Le dimensioni a cui si applica. Vuoto significa tutte                                                                                                                                                                                                                             |
| `blockReplacementDimensionsAreBlacklist` | booleano                | `false`     | `true`: la sostituzione salta le dimensioni elencate. `false`: si applica solo ad esse                                                                                                                                                                                            |
| `blockReplacementMinHeight`              | intero, da -2032 a 2031 | `-64`       | La y più bassa che prende in esame                                                                                                                                                                                                                                                |
| `blockReplacementMaxHeight`              | intero, da -2032 a 2031 | `319`       | La y più alta che prende in esame                                                                                                                                                                                                                                                 |
| `blockReplacementKey`                    | stringa                 | `0000`      | Cambiala e ogni chunk passa di nuovo per la sostituzione                                                                                                                                                                                                                          |
| `logBlockReplacements`                   | booleano                | `true`      | `true`: registra nel log la prima volta che viene fatta ogni sostituzione, e un totale quando un mondo si mette in pari. `false`: non viene registrato nulla                                                                                                                      |

### Villaggi e città

*cosa fa ogni gruppo*

`control.villages` decide questo gruppo. Le strade di città e villaggi che un pack dispone: forma, rifinitura, ponti, tunnel, binari, lotti e piazza.

#### Strade dei villaggi

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stone_bricks",
    "villagePathExtraWidth": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageCitySpacing": 4,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathMinimumWidth": 0,
    "villagePathFlatRun": 6,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageLayout": "mypack:downtown",
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:smooth_stone_slab",
    "villagePathSidewalkBlock": "minecraft:stone_bricks",
    "villagePathSidewalkWidth": 2,
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:player_head",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathIntersects": ["mypack:crosswalk"]
  }
}
```

**Mescolare i blocchi.** Alcune impostazioni di blocchi accettano un mix invece di un solo blocco: blocchi separati da virgole, ciascuno seguito da uno spazio e da un peso, come in `"minecraft:stone_bricks 3, minecraft:cobblestone 1"`. Un blocco senza peso conta una volta. Ogni blocco piazzato sorteggia dal mix a partire dal seed del mondo e dal proprio punto, quindi lo stesso mondo costruisce sempre lo stesso schema. Le impostazioni che accettano un mix sono `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` e `villageSewerMossBlock`. Ogni altra impostazione di blocco usa ovunque il primo blocco di un mix.

| Impostazione               | Tipo                    | Predefinito            | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------------------- | ----------------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`         | testo                   | vuoto                  | La superficie stradale quando terrainAdaptation dispone le strade di città. Vuoto mantiene il blocco che userebbe il bioma, arenaria sulla sabbia, terracotta nei calanchi, sentiero sterrato sulla terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathExtraWidth`    | intero, da 0 in su      | `0`                    | Blocchi di larghezza stradale in più per lato oltre i 3 consueti, quando terrainAdaptation dispone le strade. Allarga le strade stesse, così gli isolati tra di esse si tengono indietro dalle strade larghe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageBlockSizes`        | elenco di `size=weight` | vuoto                  | Quanto sono profondi gli isolati tra le strade parallele di una città, sorteggiato una volta per quartiere dalla posizione della sua piazza. Vuoto dimensiona ogni isolato sul lotto più grande distribuito dal pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageCitySpacing`       | intero, da 0 a 256      | `16`                   | A che distanza l'uno dall'altro vengono seminati i quartieri di città, in quartieri dimensionati sui lotti (il doppio del lotto più grande, più una piazza e una strada per lato, arrotondato a 16 blocchi, almeno 96): un quartiere in ogni quadrato di questa dimensione porta una città, e con 1 lo è ogni quartiere, una piazza con il pozzo al centro e strade che ne partono e si uniscono a quelle del quartiere successivo. 0 non ne semina nessuno. Quando il pack non lo imposta, lo imposta `structureSpacing` villages=chunk, almeno 9 chunk. Un quadrato fonda la propria città sul suo quartiere più piatto, con non più di 10 blocchi di dislivello, in un bioma da villaggio (lo scelgono `structureBiomes` villages=), e non dove potrebbe iniziare una villa del bosco; `structureSeparation`, `structureMinDistanceFromSpawn` e `structureMost` villages= tengono distanti le città come tenevano distanti i villaggi, e `structureAt` villages=x,z fonda città solo dove le fissa. Una città cresce solo sui quartieri a portata del suo primo pozzo il cui terreno sale di non più di 6 blocchi e resta sopra il livello dell'acqua, e una città di due o meno lotti e pozzi non viene costruita |
| `villagePathAlleyBlock`    | blocco                  | vuoto                  | La superficie di un vicolo, una strada troppo stretta per portare linee e marciapiedi. Un vicolo corre tra i marciapiedi delle strade che incontra e non ne porta di propri, e nessun attraversamento viene dipinto dove incontra una strada. Vuoto dispone i vicoli con il blocco stradale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathAlleyChance`   | intero, da 0 in su      | `0`                    | La percentuale di probabilità che una strada venga disposta come vicolo invece che a larghezza piena. 0 non dispone vicoli                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathMinimumWidth`  | intero, da 0 in su      | `0`                    | La strada più stretta consentita. Una strada che verrebbe disposta più stretta di così non viene disposta affatto, e il quartiere si organizza attorno al vuoto. 0 non rifiuta mai                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathFlatRun`       | intero, da 0 in su      | `6`                    | Le strade mantengono ogni pendenza per almeno questo numero di blocchi prima di scalare, ancorate alle coordinate del mondo così i segmenti concordano tra un pezzo e l'altro. 0 o 1 lascia scalare una strada a ogni blocco                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePlotsLeast`        | intero, da 0 in su      | `0`                    | A quanti lotti cresce una città: i quartieri vengono aggiunti anello dopo anello attorno al suo centro finché ne contengono almeno questo numero, mai più di villagePlotsMost. 0 dispone solo il quartiere centrale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePlotsMost`         | intero, da 0 in su      | `0`                    | Il massimo di lotti che una città può contenere: la crescita si ferma prima del quartiere che lo supererebbe e nessun quartiere ne dispone di più, e un quartiere che lo raggiunge omette i vicoli su cui non si affaccia alcun lotto. 0 non fissa alcun tetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePlotsBackRow`      | booleano                | `true`                 | `true`: una volta cresciuto il villaggio, un secondo passaggio dispone un lotto direttamente dietro ogni lotto che si affaccia su una strada, rivolto verso di essa, con lo stesso sorteggio e lo stesso controllo dello spazio, così l'interno di un isolato tra due strade viene edificato e non lasciato spoglio. `false`: l'interno di un isolato tra due strade resta spoglio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageTieStreets`        | booleano                | `true`                 | `true`: un quartiere che non riesce a far crescere le sue strade fino al villaggio esistente riceve una strada di raccordo diritta fino alla strada più vicina con cui si allinea. `false`: un quartiere simile viene smantellato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageLayout`            | testo                   | vuoto                  | Una mappa della città disposta invece di pianificare il quartiere, indicata come mypack:downtown e letta dalla cartella citymaps di quel pack. Vuoto pianifica il quartiere come al solito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathCenterBlock`   | blocco                  | vuoto                  | Una linea centrale lungo la mezzeria della strada. Vuoto non ne disegna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathCenterDash`    | intero, da 0 in su      | `0`                    | Tratteggia quella linea: N blocchi di linea, poi uno di strada. Ancorato alle coordinate del mondo, così i tratti di un pezzo di strada proseguono nel successivo. `0` la mantiene continua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLineBlock`     | blocco                  | vuoto                  | Linee di margine tra strada e marciapiede. Vuoto non ne disegna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathSidewalkBlock` | blocco                  | vuoto                  | Marciapiedi, posati a filo con la strada fuori dalle linee di margine. Vuoto non ne posa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathSidewalkWidth` | intero, da 0 in su      | `2`                    | Quanto è largo ogni marciapiede, una volta impostato `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampBlock`     | testo                   | `minecraft:oak_fence`  | Il blocco con cui è costruito il lampione lungo una strada, impilato per villagePathLampHeight di altezza sul cordolo. Una strada o un vicolo ne ha uno a ciascuna estremità, uno dove un'altra strada lo incontra e uno ogni 7-12 blocchi nel mezzo, sul lato più basso e sull'altro solo dove lì c'è spazio, e un vicolo cieco ne fa una corona lungo il bordo. Nessuno sorge su un ponte, in un tunnel o entro due blocchi da una porta. Vuoto non erige lampioni                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampHeight`    | intero, da 1 in su      | `3`                    | Quanto è alto, in blocchi, il palo prima della testa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampTopBlock`  | blocco                  | `minecraft:black_wool` | La testa in cima al palo. Vuoto la lascia nuda                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathLampSideBlock` | blocco                  | `minecraft:torch`      | La luce appesa su ciascun lato della testa, rivolta verso l'esterno. Vuoto non ne appende                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampStructure` | testo                   | vuoto                  | Un file di struttura piazzato come intero lampione invece di impilare i tre blocchi del lampione, indicato come `mypack:street_lamp` e letto dalla cartella `structures` di quel pack. È centrato sul punto del lampione con lo strato più basso sul cordolo, e i blocchi che posa vengono protetti così nulla altro li sovrascrive. Vuoto impila i blocchi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villageWellStructure`     | elenco                  | vuoto                  | File di struttura piazzati come fulcro di ogni piazza, una voce con peso per riga scritta name=weight come mypack:plaza_spire=3, sorteggiata una volta per piazza. È centrato su un quadrato di sei blocchi sgombrato e pavimentato con villagePathBlock, con lo strato più basso su quel pavimento. Vuoto, la quota vuota, o una struttura che non si può caricare costruiscono lì il pozzo del gioco. Una voce non scritta name=weight viene scartata                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathDeadEnds`      | elenco                  | vuoto                  | Come viene chiusa una strada senza uscita, una voce per riga, sorteggiata per ogni estremità: sidewalk pavimenta la fila terminale con il blocco del marciapiede e barrier erige villagePathBridgeBarrierBlock lungo di essa per villagePathBridgeBarrierHeight di altezza; qualsiasi altra voce viene ignorata. Chiudono solo un'estremità che non ha sviluppato un vicolo cieco, uno stile il cui blocco non è impostato esce dal sorteggio, e l'estremità di un vicolo accetta solo barrier. Vuoto lascia aperte tali estremità                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathIntersects`    | elenco                  | vuoto                  | Disegni dipinti agli incroci, indicati per chiave di registro da `<namespace>/pathintersects/` di un pack. Una voce dipinge ogni incrocio allo stesso modo; più voci vengono scelte per incrocio in base al peso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

**Disegni degli incroci.** `villagePathIntersects` indica file distribuiti da un pack, ciascuno un piccolo disegno di cosa dipingere dove le strade si incontrano, tracciato come righe di singoli caratteri, un carattere per blocco.

`<namespace>/pathintersects/*.json`

Il percorso del file è la chiave di registro del disegno, che `villagePathIntersects` poi indica.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:yellow_wool" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Chiave   | Valore                              | Predefinito      | Cosa fa                                                                                                                                                                                                                                                                                              |
| -------- | ----------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | stringa                             | il nome del file | Un'etichetta per il disegno. Non cambia il modo in cui il disegno viene dipinto                                                                                                                                                                                                                      |
| `weight` | intero, da 1 in su                  | `1`              | Quota di incroci che questo disegno si aggiudica quando ne sono elencati più d'uno                                                                                                                                                                                                                   |
| `legend` | oggetto da un carattere a un blocco | nessuno          | I caratteri che le righe possono usare oltre ai ruoli qui sotto. Un carattere che è già un ruolo viene rifiutato con una riga nel log                                                                                                                                                                |
| `mouth`  | elenco di stringhe                  | nessuno          | Righe dipinte su ogni accesso, fuori dalla strada che incrocia. La prima riga è la più vicina all'incrocio e le altre procedono verso l'esterno. I caratteri corrono lungo la larghezza della strada e si ripetono dove una riga è più corta della larghezza della strada                            |
| `corner` | elenco di stringhe                  | nessuno          | Righe dipinte all'interno dell'incrocio stesso. La prima riga è la più vicina al bordo della strada che incrocia, e all'interno di una riga il primo carattere è il più vicino al bordo della strada stessa, procedendo verso l'interno. Una cella che il disegno non raggiunge viene lasciata com'è |

Cinque caratteri sono ruoli e non blocchi, quindi seguono ciò di cui la strada è già rivestita: `r` è la superficie stradale, `l` la linea di margine, `s` il marciapiede, `.` lascia il blocco esattamente com'era, e `c` è riservato e dipinge la superficie stradale. Un ruolo il cui blocco il pack non ha mai impostato ripiega sulla superficie stradale, e qualsiasi altro carattere viene cercato nella `legend`, ripiegando anch'esso sulla superficie stradale. Un disegno senza né `mouth` né `corner` viene scartato con una riga nel log.

Quale disegno riceve un incrocio si calcola dal seed del mondo e dalla posizione dell'incrocio stesso, quindi lo stesso mondo dipinge sempre gli stessi incroci. Un disegno viene dipinto solo dove si incontrano tre o più vie, a un incrocio o alla piazza di un pozzo; due vie che si incontrano risultano un semplice gomito.

#### Ponti e moli dei villaggi

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:oak_planks",
    "villagePathBridgeSidewalkBlock": "minecraft:oak_planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeDrop": 3,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:oak_planks",
    "villagePathBridgeFrameBlock": "minecraft:stone_bricks",
    "villagePathBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

| Impostazione                     | Tipo               | Predefinito                                | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | ------------------ | ------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | testo              | vuoto                                      | La superficie stessa dove il terreno è roccia nuda, e i moli e i sostegni sotto una strada sull'acqua. Vuoto mantiene la ghiaia vanilla, arenaria nelle città del deserto                                                                                                                                                                                                                                                          |
| `villagePathBridgeBlock`         | testo              | vuoto                                      | Il blocco con cui una strada o un molo attraversa l'acqua. Vuoto la riveste con assi del legno del villaggio: acacia in un villaggio della savana, abete in un villaggio della taiga, quercia altrove                                                                                                                                                                                                                              |
| `villagePathBridgeSidewalkBlock` | blocco             | vuoto                                      | Riveste il marciapiede dove una strada attraversa l'acqua. Vuoto porta sopra il normale blocco del marciapiede                                                                                                                                                                                                                                                                                                                     |
| `villagePathBridgeBarrierBlock`  | blocco             | vuoto                                      | Barriere impilate lungo entrambi i bordi dell'impalcato di un ponte. Nessuna sorge dove l'impalcato poggia sul terreno. Vuoto non ne costruisce                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeBarrierHeight` | intero, da 1 in su | `1`                                        | Quanto sono alte, in blocchi, quelle barriere                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathBridgeDrop`          | intero, da 0 in su | `0`                                        | Quanto la pendenza di una strada deve stare sopra il terreno prima che il dislivello sotto di essa venga coperto da un ponte invece di essere riempito di materiale pieno. `0` tiene le strade a terra: scavalcano l'acqua e nient'altro. `3` è la regola che segue un viadotto ferroviario. Questo sposta la pendenza, non solo la rifinitura                                                                                     |
| `villagePathVergeBlock`          | testo              | vuoto                                      | Il blocco con cui viene riempito il terreno accanto a una strada e sotto un lotto dove la città deve creare terra: i solchi tra i lotti e il riempimento fino a una strada oltre un vuoto, che invece è rivestito con villagePathBridgeBlock dove lì la strada è un ponte. Vuoto segue il terreno su cui sorge, sabbia, terracotta, ghiaia o terra con erba in cima dove sarebbe terra                                             |
| `villagePathVergeWaterBlock`     | blocco             | `minecraft:oak_planks`                     | In cosa si trasforma quel riempimento dove sorge sopra l'acqua, così una banchina portata su un lago non è una colonna di terra. Riveste anche un gradino di pietra lasciato sull'acqua                                                                                                                                                                                                                                            |
| `villagePathBridgeFrameBlock`    | blocco             | vuoto                                      | Un telaio sopraelevato su un ponte lungo: un montante su ciascun lato dell'impalcato e una trave in cima. Ogni telaio porta un molo fino al terreno sotto l'impalcato, e nessun lampione viene eretto sulla fila in cui sorge. Vuoto non ne costruisce                                                                                                                                                                             |
| `villagePathBridgeFrameTopBlock` | blocco             | vuoto                                      | La trave in cima a quel telaio. Vuoto usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathBridgeFrameHeight`   | intero, da 1 in su | `4`                                        | Quanti blocchi di altezza libera il telaio lascia sopra l'impalcato, con la trave un blocco più in alto                                                                                                                                                                                                                                                                                                                            |
| `villagePathBridgeFrameRun`      | intero, da 1 in su | `24`                                       | A quante file di distanza stanno i telai quando un ponte è abbastanza lungo per averne diversi. Sono distribuiti in modo simmetrico attorno alla metà del tratto a ponte                                                                                                                                                                                                                                                           |
| `villagePathBridgeFrameLeast`    | intero, da 1 in su | `24`                                       | Il tratto a ponte più corto che riceve un telaio. Un ponte più corto resta semplice                                                                                                                                                                                                                                                                                                                                                |
| `villagePathPiers`               | elenco             | vuoto                                      | Stili di molo per una strada senza uscita sull'acqua: la coda sul ponte diventa un molo invece di un ponte verso il nulla. Gli stili sono railed, pilings e boardwalk; più voci ne sorteggiano una per molo. Vuoto lascia tale coda un semplice ponte                                                                                                                                                                              |
| `villagePathPierCargo`           | elenco             | vuoto                                      | Carico posto lungo l'interno delle ringhiere di un molo, come voci block=weight, block=weight,height per impilarlo, oppure empty=weight per la quota lasciata libera. Un blocco può portare il proprio stato tra parentesi quadre, e uno con un orientamento si volge verso il centro del molo. Un'altezza che non è da 1 a 8 mette un blocco solo. Ogni altra fila sorteggia l'elenco su ciascun lato. Vuoto lascia i moli spogli |
| `villagePathPierLoot`            | testo              | `resourcedatapackloader:chests/pier_cargo` | La loot table da cui vengono riempiti i blocchi di carico con un inventario, sorteggiata la prima volta che uno viene aperto. Un pack può sostituire la tabella integrata distribuendo la propria loot table con quel nome. Vuoto li lascia vuoti                                                                                                                                                                                  |

#### Tunnel dei villaggi

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathTunnelBlock": "minecraft:stone_bricks",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8
  }
}
```

| Impostazione                  | Tipo               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------- | ------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | testo              | vuoto       | Il blocco di cui è rivestita una strada dove perfora una collina invece di tagliarla a cielo aperto: le pareti ai lati del traforo e il tetto sopra di esso. Vuoto non scava tunnel e lascia che la strada salga sulla collina                                                                                                                                                          |
| `villagePathTunnelDepth`      | intero, da 1 in su | `10`        | Quanto terreno deve stare sopra la superficie stradale prima che un tratto venga perforato invece che tagliato. Un rilievo sepolto a quella profondità per dodici file o più viene tenuto in piano e perforato, con gli accessi meno profondi tagliati a cielo aperto; un dosso più corto viene tagliato come prima. Conta solo una volta che `villagePathTunnelBlock` indica un blocco |
| `villagePathTunnelLightBlock` | blocco             | vuoto       | Una luce incassata nel tetto del tunnel lungo la sua linea centrale. Vuoto non ne illumina                                                                                                                                                                                                                                                                                              |
| `villagePathTunnelLightRun`   | intero, da 1 in su | `8`         | A quanti blocchi di distanza stanno quelle luci. Ancorato alle coordinate del mondo, così le luci di un pezzo di strada proseguono nel successivo; un tunnel troppo corto per raggiungere uno di quei punti viene illuminato una sola volta, a metà                                                                                                                                     |

#### Fogne dei villaggi

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSewerBlock": "minecraft:stone_bricks",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:chiseled_stone_bricks",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true
  }
}
```

| Impostazione               | Tipo               | Predefinito       | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------- | ------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageSewerBlock`        | nome del blocco    | vuoto             | Il blocco di cui è rivestita una fogna sotto le strade e i vicoli di un villaggio: pavimento, due pareti e tetto. Vuoto non scava fogne                                                                                                                                                                                                                                                                                  |
| `villageSewerDepth`        | intero, da 4 in su | `8`               | A che profondità sotto la superficie della strada stessa si trova il pavimento della fogna. La fogna segue la strada sotto cui corre, quindi una strada in salita porta una fogna in salita. Richiede `villageSewerBlock`                                                                                                                                                                                                |
| `villageSewerHeight`       | intero, da 2 in su | `3`               | Quanti blocchi di altezza libera stanno sopra il camminamento                                                                                                                                                                                                                                                                                                                                                            |
| `villageSewerWidth`        | intero, da 3 in su | `5`               | Quanto è larga la fogna, contando in trasversale le sue due pareti. Un numero pari viene arrotondato per eccesso così il canale mantiene il centro                                                                                                                                                                                                                                                                       |
| `villageSewerWaterBlock`   | nome del blocco    | `minecraft:water` | Cosa riempie il canale nel mezzo. Vuoto lascia il canale asciutto                                                                                                                                                                                                                                                                                                                                                        |
| `villageSewerWalkBlock`    | nome del blocco    | vuoto             | Con cosa sono rivestiti i camminamenti ai lati del canale. Vuoto si cammina sul rivestimento                                                                                                                                                                                                                                                                                                                             |
| `villageSewerLightBlock`   | nome del blocco    | vuoto             | Il blocco incassato nel tetto sopra il canale come luce. Vuoto non ne illumina                                                                                                                                                                                                                                                                                                                                           |
| `villageSewerLightRun`     | intero, da 1 in su | `8`               | A quanti blocchi di distanza stanno quelle luci. Ancorato alle coordinate del mondo, così le luci di un pezzo di strada proseguono nel successivo                                                                                                                                                                                                                                                                        |
| `villageSewerLadderBlock`  | testo              | vuoto             | Il blocco con cui si sale lungo un pozzo di tombino, posato lungo il pozzo dalla strada al tetto della fogna. Vuoto lascia il pozzo aperto                                                                                                                                                                                                                                                                               |
| `villageSewerCoverBlock`   | nome del blocco    | vuoto             | Il blocco che copre un tombino, posato a filo in una strada est-ovest dove una strada o un vicolo la incontra, e sulla piazza dove quella strada attraversa l'anello della fogna. Una botola di legno è la scelta abituale: una di ferro prende un segnale di redstone e nessun giocatore può aprirla a mano, il che gli chiude la fogna. Vuoto lascia aperta la bocca del pozzo                                         |
| `villageSewerMossBlock`    | nome del blocco    | vuoto             | Un secondo blocco mescolato qua e là nel rivestimento, ad esempio pietra muschiosa tra la pietra liscia. Vuoto riveste la fogna con un solo blocco                                                                                                                                                                                                                                                                       |
| `villageSewerMossChance`   | da 0 a 100         | `25`              | Quale percentuale di blocchi del rivestimento esce come quel secondo blocco. Sorteggiata per posizione di blocco dal seed del mondo, quindi la stessa fogna esce sempre uguale                                                                                                                                                                                                                                           |
| `villageSewerVineBlock`    | nome del blocco    | vuoto             | Un blocco appeso all'interno delle pareti della fogna qua e là, ad esempio rampicanti. Si aggrappa a qualunque parete abbia accanto. Vuoto non appende nulla                                                                                                                                                                                                                                                             |
| `villageSewerVineChance`   | da 0 a 100         | `20`              | Quale percentuale delle celle accanto a una parete lo porta. Sorteggiata per posizione di blocco dal seed del mondo, quindi la stessa fogna appende sempre allo stesso modo                                                                                                                                                                                                                                              |
| `villageSewerWellEntrance` | booleano           | `true`            | `true`: un anello di fogna sotto l'anello della piazza attorno al pozzo, con la fogna di ogni strada che lo attraversa, e un tombino sulla piazza che scende sull'anello da ogni lato in cui lo attraversa una strada est-ovest, così le fogne sono un unico sistema collegato con un accesso al centro della città. `false`: la fogna di ogni strada termina al pozzo e la piazza non ha alcun passaggio verso il basso |

**Fogne.** Indicare `villageSewerBlock` scava una fogna sotto ogni strada e vicolo, `villageSewerDepth` blocchi sotto la superficie di quella strada. Non è una rete a sé: segue le strade, quindi ovunque vadano loro va la fogna, sale dove loro salgono, e due fogne si incontrano sotto un incrocio perché le strade sopra di esse si incontrano; dove una strada o un vicolo termina contro un'altra, la sua fogna prosegue sotto quella per unirsi. Un vicolo cieco e un tratto portato su un ponte non ne hanno. La sezione è un pavimento rivestito, un canale nel mezzo riempito con `villageSewerWaterBlock`, un camminamento per lato rivestito con `villageSewerWalkBlock`, `villageSewerHeight` blocchi di altezza libera e un tetto rivestito, largo `villageSewerWidth` in trasversale comprese le due pareti, e `villageSewerLightBlock` incassa una luce nel tetto sopra il canale ogni `villageSewerLightRun` blocchi. Dove un traforo di metropolitana attraversa la profondità della fogna, sotto la strada o accanto ad essa, la fogna è murata a pieno lungo l'attraversamento e ogni binario lì viene lasciato com'è. La fogna di una strada si ferma all'anello attorno al pozzo quando `villageSewerWellEntrance` è `true`, e al pozzo stesso quando è `false`. Una fogna non sale mai abbastanza da disturbare la strada sopra di essa, e un tratto senza spazio tra la strada e il fondo del mondo viene saltato invece di essere compresso.

#### Ferrovie dei villaggi

*villaggi e città*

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
    "villageRailTieBlock": "minecraft:spruce_planks",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:powered_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailPowerRun": 16,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageRailSupportBlock": "minecraft:oak_log",
    "villageRailDeckBlock": "minecraft:oak_planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stone_bricks",
    "villageRailBridgeFrameTopBlock": "minecraft:smooth_stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stone_bricks",
    "villageRailTunnelDepth": 6,
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8
  }
}
```

| Impostazione                     | Tipo                | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLines`               | intero, da 0 in su  | `0`         | Quante linee ferroviarie attraversano una città, disposte prima di qualsiasi strada così la città cresce attorno ad esse, ciascuna lungo l'intera lunghezza della città. Con villageCitySpacing 1 ogni quartiere è una città e porta la propria. 0 non ne dispone                                                                                                                                                                                                  |
| `villageRailSpacing`             | intero, da 1 in su  | `48`        | Il minimo di blocchi di terreno libero tra la massicciata di una linea ferroviaria e la successiva della stessa città. 1 le dispone a un blocco di distanza, ed è così che un pack costruisce uno scalo di linee parallele                                                                                                                                                                                                                                         |
| `villageRailDirection`           | testo               | `any`       | In che direzione corrono le linee: `ew` da est a ovest, `ns` da nord a sud, `any` la sorteggia per città. Anche `e`, `w`, `n` e `s` vengono lette allo stesso modo                                                                                                                                                                                                                                                                                                 |
| `villageRailWidth`               | intero, da 3 in su  | `3`         | Il minimo della massicciata. `3` porta un binario nel mezzo e `5` ne porta due; una massicciata che richiede più binari di quanti ne stiano si allarga per contenerli                                                                                                                                                                                                                                                                                              |
| `villageRailBlock`               | blocco              | vuoto       | Il binario. Vuoto posa le rotaie vanilla, su cui corrono i vagonetti; qualsiasi altro blocco viene posato così com'è                                                                                                                                                                                                                                                                                                                                               |
| `villageRailTrackSeat`           | `auto`, `on` o `in` | `auto`      | Dove poggia il binario. `auto` posa un blocco rotaia sulla massicciata e incassa a filo nella superficie della massicciata qualsiasi altro blocco; `on` lo posa sempre sulla massicciata; `in` lo incassa sempre nella massicciata. Un binario incassato nella massicciata è il modo in cui un pack posa un aspetto da rotaia con blocchi di ferro o lastre invece che con rotaie da vagonetto, e un passaggio a livello scorre allora a filo nella pavimentazione |
| `villageRailBedBlock`            | blocco              | vuoto       | La massicciata sotto il binario. Vuoto posa ghiaia                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageRailTieBlock`            | testo               | vuoto       | La traversina posata attraverso la massicciata ogni villageRailTieRun file. Vuoto posa assi di quercia                                                                                                                                                                                                                                                                                                                                                             |
| `villageRailTieRun`              | intero, da 1 in su  | `2`         | A quante file di distanza stanno le traversine                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageRailTracks`              | intero, da 0 in su  | `0`         | Quanti binari porta la stessa massicciata, affiancati e a distanza di `villageRailTrackGap`. **La massicciata si allarga per contenerli tutti**, quindi tre binari condividono un'unica massicciata invece di diventare tre linee. `0` posa un binario su una massicciata larga meno di cinque e due su una più larga                                                                                                                                              |
| `villageRailTrackGap`            | intero, da 2 in su  | `2`         | A quanti blocchi di distanza stanno i binari su una massicciata, da centro a centro. `2`, il minimo consentito, lascia un blocco di massicciata tra di loro, ed è ciò che impedisce loro di curvare l'uno nell'altro come fanno le rotaie che si toccano                                                                                                                                                                                                           |
| `villageRailShoulderBlock`       | blocco              | vuoto       | Riveste le colonne più esterne della massicciata, un sentiero di manutenzione accanto al binario e la risposta della ferrovia al marciapiede stradale. Vuoto non ne posa                                                                                                                                                                                                                                                                                           |
| `villageRailShoulderWidth`       | intero, da 0 in su  | `1`         | Quante colonne è larga quella banchina per lato, aggiunte all'esterno di `villageRailWidth`. Richiede `villageRailShoulderBlock`                                                                                                                                                                                                                                                                                                                                   |
| `villageRailPowerBlock`          | blocco              | vuoto       | Il binario alimentato inserito nella linea ogni `villageRailPowerRun` file. Vuoto usa una rotaia alimentata vanilla; un blocco che non è una rotaia viene semplicemente posato lì                                                                                                                                                                                                                                                                                  |
| `villageRailPowerBase`           | blocco              | vuoto       | Ciò che sta sotto un binario alimentato per alimentarlo. Vuoto usa un blocco di redstone                                                                                                                                                                                                                                                                                                                                                                           |
| `villageRailPowerRun`            | intero, da 0 in su  | `0`         | Ogni tot file una rotaia alimentata su un blocco di redstone viene inserita in un binario di rotaie vanilla, così un vagonetto continua a rotolare. `0` non ne alimenta nessuna, e qualsiasi binario che non sia di rotaie vanilla la ignora                                                                                                                                                                                                                       |
| `villageRailClimb`               | intero, da 1 in su  | `8`         | Per quante file la linea corre in piano per ogni blocco in cui sale o scende. `1` la pendenza come una strada                                                                                                                                                                                                                                                                                                                                                      |
| `villageRailTail`                | intero, da 0 in su  | `48`        | Quanto prosegue una linea ferroviaria oltre l'ultimo quartiere della città a ciascuna estremità                                                                                                                                                                                                                                                                                                                                                                    |
| `villageRailSupportBlock`        | testo               | vuoto       | Il blocco dei montanti sotto un viadotto, dove la linea corre sull'acqua o su un dislivello. Vuoto usa tronchi di quercia                                                                                                                                                                                                                                                                                                                                          |
| `villageRailDeckBlock`           | testo               | vuoto       | L'impalcato su cui un viadotto porta la massicciata. Vuoto usa assi di quercia                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageRailBarrierBlock`        | blocco              | vuoto       | Barriere lungo entrambi i bordi dell'impalcato di un viadotto. Vuoto non ne posa                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailBridgeFrameBlock`    | blocco              | vuoto       | Un telaio sopraelevato su un viadotto lungo: un montante su ciascun lato dell'impalcato e una trave in cima. Ogni fila che ne porta uno porta anche i suoi montanti di sostegno fino alla massicciata. Vuoto non ne costruisce                                                                                                                                                                                                                                     |
| `villageRailBridgeFrameTopBlock` | blocco              | vuoto       | La trave in cima a quel telaio. Vuoto usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameHeight`   | intero, da 2 in su  | `4`         | Quanti blocchi di altezza libera il telaio lascia sopra l'impalcato, con la trave un blocco più in alto                                                                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameRun`      | intero, da 2 in su  | `24`        | A quante file di distanza stanno i telai quando un viadotto è abbastanza lungo per averne diversi                                                                                                                                                                                                                                                                                                                                                                  |
| `villageRailBridgeFrameLeast`    | intero, da 2 in su  | `24`        | Il viadotto più corto che riceve un telaio. Un viadotto più corto resta semplice                                                                                                                                                                                                                                                                                                                                                                                   |
| `villageRailTunnelBlock`         | testo               | vuoto       | Il blocco di cui è rivestita una linea ferroviaria dove perfora una collina invece di salirvi. Vuoto non scava tunnel                                                                                                                                                                                                                                                                                                                                              |
| `villageRailTunnelDepth`         | intero, da 1 in su  | `6`         | Quanto terreno deve stare sopra la massicciata prima che un tratto venga perforato invece che tagliato. Richiede `villageRailTunnelBlock`                                                                                                                                                                                                                                                                                                                          |
| `villageRailTunnelLightBlock`    | blocco              | vuoto       | Una luce incassata nel tetto di un tunnel ferroviario lungo la sua linea centrale. Vuoto non illumina                                                                                                                                                                                                                                                                                                                                                              |
| `villageRailTunnelLightRun`      | intero, da 1 in su  | `8`         | A quanti blocchi di distanza stanno quelle luci del tunnel, ancorate alle coordinate del mondo così i pezzi concordano                                                                                                                                                                                                                                                                                                                                             |

**Dove passa una linea.** Le linee corrono parallele, sull'asse indicato da `villageRailDirection`, e si distanziano a turno dal primo pozzo della città, prima da un lato poi dall'altro, ciascuna mantenendo almeno `villageRailSpacing` blocchi di terreno tra la propria massicciata e quella della linea successiva. Una ferrovia parte libera dalla piazza e dai lotti attorno e si sposta di lato ovunque starebbe lungo una strada; una metropolitana parte sulla fila del pozzo e si sposta sulla strada più vicina entro `villageSubwaySpacing`, così corre sotto una strada. Una linea viene disposta prima dei lotti, quindi nessun lotto sorge sul binario aperto, e corre per tutta la lunghezza della città e prosegue per `villageRailTail` oltre il suo ultimo quartiere a ciascuna estremità, fermandosi sette blocchi prima di qualsiasi altra città sul suo cammino. Ogni quartiere che attraversa dispone il proprio tratto, che la città sia cresciuta lì o no.

**Pendenza.** Una ferrovia non sale come una strada. La sua massicciata segue il terreno livellato su un lungo tratto e cambia livello di un blocco al massimo ogni `villageRailClimb` file; una metropolitana segue il terreno `villageSubwayDepth` più in basso, e una linea che non riesce a mantenere quella profondità in nessun punto, con i sei blocchi di spazio che il suo rivestimento richiede sopra il fondo del mondo, non viene disposta affatto. Dove il terreno cala di più di tre blocchi, o è coperto dall'acqua, la linea corre su un viadotto: un impalcato di `villageRailDeckBlock` con il binario sopra o dentro e senza traversine né banchina, su montanti `villageRailSupportBlock` sotto entrambi i bordi ogni quattro file, ciascun montante scende fino al terreno solido per al massimo 24 blocchi. Dove il terreno sale la linea viene tagliata a cielo aperto, oppure perforata con `villageRailTunnelBlock` una volta che il terreno sopra la massicciata raggiunge `villageRailTunnelDepth` di spessore per dodici file o più; il traforo prosegue finché un blocco di terreno lo copre ancora. Un taglio aperto con acqua a meno di tre blocchi viene murato con il rivestimento del tunnel fino all'acqua, e il terreno accanto alla massicciata viene rialzato dove cala. Quattro blocchi vengono tenuti liberi sopra la massicciata lungo tutta la linea. Un viadotto sta a un'unica altezza da un capo all'altro, e la massicciata ai due lati sale in rampa per raggiungere quell'altezza; dove tenere un viadotto in piano e la velocità di salita sono in disaccordo, vince il piano e la rampa accanto può scalare prima di quanto dica `villageRailClimb`. Un viadotto di `villageRailBridgeFrameLeast` file o più porta telai sopraelevati una volta che `villageRailBridgeFrameBlock` indica un blocco, a `villageRailBridgeFrameRun` file di distanza e distribuiti in modo simmetrico attorno alla metà del viadotto, e ogni fila che ne porta uno porta anche i suoi montanti di sostegno. Una fila in cui una strada attraversa la linea resta senza telaio.

**Attraversamenti.** Una strada attraversa una linea in linea retta. A un attraversamento la linea viene tenuta in piano attraverso la strada e per una fila oltre su entrambi i lati, e la strada viene livellata sulla linea, mai il contrario, salendo in rampa fino a quel livello con la propria pendenza. La pavimentazione mantiene la superficie e il binario le corre sopra un blocco più in alto, o a filo quando `villageRailTrackSeat` incassa il binario nella massicciata, così un vagonetto attraversa la strada e un villico attraversa il binario. Una linea perforata sotto una strada che sta sei blocchi o più sopra di essa non viene attraversata affatto: la strada mantiene la propria pendenza e passa sopra il tunnel. Quell'altezza si legge dal terreno della strada livellato in modo da salire al massimo di un blocco per fila, prima che un attraversamento, un pozzo o una ferrovia lo tengano fermo.

**Gradini d'ingresso.** Il gradino davanti a ogni porta di un lotto viene rialzato con del terreno dove il terreno cala, e un gradino di pietra lasciato sull'acqua viene rivestito con `villagePathVergeWaterBlock`.

**Binario.** Con `villageRailBlock` vuoto il binario è una rotaia vanilla orientata lungo la linea, e `villageRailPowerRun` imposta una rotaia alimentata, accesa, sopra un blocco di redstone ogni tot file così un vagonetto percorre l'intera linea; un binario incassato nella massicciata non porta rotaie alimentate. Un pack che vuole blocchi di ferro, sbarre o qualsiasi altra cosa li indica invece: un blocco con un asse, un tronco ad esempio, viene orientato lungo la linea, e ogni altro viene posato com'è. Ogni blocco di ferrovia, metropolitana, stazione e fogna può portare il proprio stato tra parentesi quadre, e Mescolare i blocchi sopra indica le impostazioni da cui si estrae un mix con peso blocco per blocco.

#### Metropolitane dei villaggi

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:spruce_planks",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25
  }
}
```

| Impostazione                    | Tipo               | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------- | ------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | intero, da 0 in su | `0`         | Quante linee ferroviarie sotterranee scava una città. 0 non ne scava e non sorteggia nulla, quindi la città è disposta esattamente come lo sarebbe senza di esse                                                                                                                                                                                                        |
| `villageSubwayDepth`            | intero, da 6 in su | `24`        | A che profondità sotto la superficie sta la massicciata. La linea è livellata a partire dal terreno sopra di essa, quindi segue il terreno a quella profondità invece di correre in piano                                                                                                                                                                               |
| `villageSubwaySpacing`          | intero, da 1 in su | `64`        | A che distanza l'una dall'altra vengono tenute le linee metropolitane di una città                                                                                                                                                                                                                                                                                      |
| `villageSubwayDirection`        | testo              | `any`       | In che direzione corrono le linee metropolitane: ew da est a ovest, ns da nord a sud, oppure any per sorteggiare per città                                                                                                                                                                                                                                              |
| `villageSubwayWidth`            | intero, da 3 in su | `3`         | Quanto è larga la massicciata, prima delle banchine                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayBlock`            | blocco             | vuoto       | Il blocco del binario. Vuoto posa rotaie vanilla                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayTrackSeat`        | stringa            | `auto`      | Se il binario poggia sulla massicciata, vi è incassato, oppure `auto` per lasciar decidere il blocco                                                                                                                                                                                                                                                                    |
| `villageSubwayBedBlock`         | blocco             | vuoto       | Il blocco di cui è fatta la massicciata. Vuoto usa ghiaia                                                                                                                                                                                                                                                                                                               |
| `villageSubwayTieBlock`         | blocco             | vuoto       | Il blocco posato attraverso la massicciata come traversine. Vuoto usa assi                                                                                                                                                                                                                                                                                              |
| `villageSubwayTieRun`           | intero, da 1 in su | `2`         | A quanti blocchi di distanza stanno le traversine                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayTracks`           | intero, da 0 in su | `0`         | Quanti binari paralleli porta la massicciata. 0 ne prende quanti ne consente la larghezza                                                                                                                                                                                                                                                                               |
| `villageSubwayTrackGap`         | intero, da 2 in su | `2`         | A che distanza stanno i binari paralleli                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayShoulderBlock`    | blocco             | vuoto       | Il blocco ai lati della massicciata. Vuoto non lascia banchina                                                                                                                                                                                                                                                                                                          |
| `villageSubwayShoulderWidth`    | intero, da 0 in su | `1`         | Quanto è larga quella banchina                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayPowerBlock`       | blocco             | vuoto       | Il blocco del binario alimentato. Vuoto usa la rotaia alimentata vanilla                                                                                                                                                                                                                                                                                                |
| `villageSubwayPowerBase`        | blocco             | vuoto       | Il blocco posto sotto un binario alimentato per azionarlo. Vuoto usa un blocco di redstone                                                                                                                                                                                                                                                                              |
| `villageSubwayPowerRun`         | intero, da 0 in su | `0`         | A quanti blocchi di distanza stanno i binari alimentati. 0 non ne posa                                                                                                                                                                                                                                                                                                  |
| `villageSubwayTunnelBlock`      | testo              | vuoto       | Il blocco di cui è rivestito il traforo: le pareti ai lati e il tetto sopra di esso. Vuoto scava il traforo e le sue stazioni senza rivestimento                                                                                                                                                                                                                        |
| `villageSubwayTunnelLightBlock` | blocco             | vuoto       | Il blocco incassato nel tetto del tunnel come luce. Vuoto non ne illumina                                                                                                                                                                                                                                                                                               |
| `villageSubwayTunnelLightRun`   | intero, da 1 in su | `8`         | A quanti blocchi di distanza stanno quelle luci, ancorate alle coordinate del mondo così i pezzi concordano                                                                                                                                                                                                                                                             |
| `villageSubwayClimb`            | intero, da 1 in su | `8`         | Quanti blocchi corre una linea prima di poter salire o scendere di un blocco                                                                                                                                                                                                                                                                                            |
| `villageSubwayTail`             | intero, da 0 in su | `48`        | Quanto oltre i pezzi della città stessa corre una linea prima di fermarsi                                                                                                                                                                                                                                                                                               |
| `villageSubwaySurfaces`         | intero, da 0 a 100 | `25`        | La probabilità su cento che una linea metropolitana salga in superficie a un'estremità e prosegua da lì come una normale ferrovia, tunnel alle spalle e binario aperto davanti. La salita richiede villageSubwayClimb file per blocco, quindi una linea profonda impiega un lungo tratto per risalire. 0 mantiene ogni metropolitana sepolta per tutta la sua lunghezza |

**Risalita in superficie.** `villageSubwaySurfaces` è la probabilità su cento che una linea, invece di restare sepolta da un capo all'altro, salga in superficie a un'estremità e prosegua da lì come una normale ferrovia: tunnel alle spalle, binario aperto davanti. La salita rispetta `villageSubwayClimb`, un blocco ogni tot file, quindi una linea profonda `villageSubwayDepth` impiega profondità per salita file solo per la rampa e ha bisogno di un bel tratto oltre di essa per meritare il nome; una linea senza spazio per entrambe resta semplicemente sotterranea. La salita non parte più vicino della fine delle strade sotto cui corre la linea, quindi emerge oltre le strade della città e non attraverso di esse, e un lotto che sorge sul tratto che risale gli fa spazio. Le stazioni vengono assegnate una volta decisa la salita e restano lontane dalla rampa. Con `villageSubwayTunnelBlock` vuoto il traforo, le sue stazioni e le sue scale vengono scavati senza rivestimento.

#### Stazioni della metropolitana

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:mossy_stone_bricks",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:oak_log",
    "villageSubwayBenchLength": 5,
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12
  }
}
```

| Impostazione                 | Tipo              | Predefinito            | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------- | ----------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | intero, 0 o più   | `0`                    | Quanti blocchi è lunga la camera di una stazione, centrata sulla fila in cui la linea passa più vicina al pozzo. 0 non costruisce alcuna stazione                                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayStationRun`    | intero, 0 o più   | `0`                    | A quanti blocchi di distanza stanno le stazioni successive lungo una linea, oltre quella più vicina al primo pozzo della città. 0 costruisce solo quella al pozzo                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayPlatformWidth` | intero, 0 o più   | `3`                    | Di quanto si allarga la camera su ciascun lato del fondo per ricavarne una banchina                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayPlatformBlock` | blocco            | vuoto                  | Il blocco con cui è pavimentata la banchina. Se vuoto, la pavimenta con il rivestimento del tunnel                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageSubwayRailingBlock`  | blocco            | `minecraft:iron_bars`  | Il blocco con cui si recinta la testa delle scale di una stazione dove sbucano in strada, perché nessuno finisca nel pozzo. Se vuoto, la testa resta senza recinzione                                                                                                                                                                                                                                                                                                               |
| `villageSubwayBenchBlock`    | blocco            | `minecraft:oak_stairs` | Il sedile delle panchine posate sulla banchina di una stazione e accanto alla testa delle sue scale. Un blocco di scale viene girato in modo da dare le spalle alla linea e si legge come panchina; va bene qualsiasi blocco. Se vuoto, le panchine non vengono posate                                                                                                                                                                                                              |
| `villageSubwayBenchEndBlock` | blocco            | `minecraft:oak_log`    | I braccioli a ciascuna estremità di una panchina di stazione. Se vuoto, il sedile resta nudo a entrambe le estremità                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayBenchLength`   | intero, da 0 a 32 | `5`                    | Quanto è lunga una panchina di stazione, braccioli compresi. `0` omette le panchine                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayStation`       | testo             | vuoto                  | Una struttura dalla cartella delle strutture di un pack usata come stazione: il pozzo, le scale e l'accesso dalla strada. Costruiscine una a mano in un mondo, salvala con un blocco strutture e copia il file nel pack: le sue celle piene vengono posate e le sue celle d'aria scavate, così la forma è la costruzione e non una sua descrizione. Se vuoto, non costruisce alcuna stazione, e un nome che non si riesce a caricare registra un errore e non ne costruisce nessuna |
| `villageSubwayStationFoot`   | intero, da 0 a 64 | `4`                    | Quanti strati ai piedi di una stazione vengono posati una sola volta, prima della parte che si ripete. Qui stanno il pavimento e la porta che dà sulla banchina                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayStationRepeat` | intero, da 0 a 64 | `12`                   | Quanti strati di una stazione si ripetono, così una sola costruzione serve a qualsiasi profondità: il pozzo cresce per copie intere di questa fascia e il corridoio assorbe ciò che avanza. Deve essere un giro intero delle scale, altrimenti le rampe non si uniscono. `0` non allunga mai la costruzione                                                                                                                                                                         |

**Stazioni.** Una linea della metropolitana ha stazioni solo quando `villageSubwayStation` indica una costruzione che si carica: se è vuoto non ci sono camera, scale né accesso, e un nome che non si riesce a caricare registra un errore e non ne costruisce nessuna. Con una costruzione indicata, una linea ottiene una stazione alla fila del primo pozzo della città una volta impostati `villageSubwayStationLength` e `villageSubwayPlatformWidth`, e altre ogni `villageSubwayStationRun` blocchi lungo di essa. Ognuna scorre fino a 48 blocchi in entrambe le direzioni per trovare un posto alla propria costruzione accanto a una via che corra lungo la linea per l'intera lunghezza di quel posto, fuori da ogni via, pozzo e piazza, e a una distanza di almeno la lunghezza della stazione più sette da una stazione già assegnata; un lotto che sorge su quel posto cede il passo, e una stazione senza un posto simile viene omessa. Una linea che non tiene alcuna stazione non apre alcuna camera, così non ne porta mai una senza accesso. La camera è mantenuta in piano per tutta la sua lunghezza: il fondo allargato di `villageSubwayPlatformWidth` su ciascun lato, pavimentato con `villageSubwayPlatformBlock`, con pareti e soffitto nel rivestimento del tunnel, illuminato da `villageSubwayTunnelLightBlock` e `villageSubwayTunnelLightRun` del tunnel stesso, e chiuso da una parete attraverso la galleria a entrambe le estremità. Dalla banchina un corridoio porta alla costruzione della stazione, che sale in strada accanto alla via, mai sotto di essa; la costruzione emerge alla quota della via più vicina entro otto blocchi, cioè la quota che quella via mantiene a terra e non quella di un impalcato o di una rampa sopraelevati su di essa, oppure all'altezza del terreno dove non c'è alcuna via, e viene omessa quando la città è costruita dove questa quota sta meno di tre blocchi sopra la banchina, dove la costruzione non riesce a compiere la salita nemmeno allungata, o dove il suo corridoio verso la banchina supererebbe i 32 blocchi; il log dice quale caso. Il terreno tra quella via e la costruzione viene portato alla stessa altezza, riempito dove cala e liberato in alto, così nella stazione si entra dalla strada. Sulla banchina si trova una panchina di `villageSubwayBenchBlock` con braccioli di `villageSubwayBenchEndBlock`, lunga `villageSubwayBenchLength`.

**Costruire la stazione a mano.** `villageSubwayStation` indica un file di struttura usato come stazione, ed è così che un pack distribuisce una forma costruita da qualcuno anziché descritta nelle impostazioni. Costruiscila in un mondo, salvala con un blocco strutture (di una dimensione che copra l'intera stazione, aria compresa, con l'opzione «Entità» attiva), copia il file dalla cartella `generated/<namespace>/structures/` del mondo nella cartella `<namespace>/structures/` del pack e distribuiscila con il pack. Usa aria, non vuoto strutturale, dove la stazione è aperta: i suoi blocchi vengono posati come costruiti, le celle di spugna diventano il rivestimento del tunnel, le sue celle d'aria vengono scavate e tutto ciò che vi sta dentro, un vagonetto o un supporto per armature, la accompagna. Viene posizionata a partire dall'angolo del posto della stazione. Una sola costruzione serve a qualsiasi profondità perché la sua parte centrale si ripete: `villageSubwayStationFoot` strati vengono posati una sola volta in basso, con il pavimento e la porta verso la banchina, poi copie intere dei successivi `villageSubwayStationRepeat` strati si impilano finché la costruzione raggiunge la strada. Quella fascia deve essere un giro intero delle scale, altrimenti le rampe non si incontrano dove si uniscono due copie. Un corridoio alto due blocchi scende dalla porta alla banchina, tornando indietro lungo la camera dove il dislivello è troppo lungo per andare dritti; il terreno sopra la costruzione viene liberato per otto blocchi in alto, una recinzione di `villageSubwayRailingBlock` circonda l'apertura a livello della strada e accanto c'è una panchina. Una costruzione che non si riesce a caricare non produce alcuna stazione da nessuna parte e registra un errore; una stazione che la sua costruzione non riesce a portare fino alla strada viene omessa quando la città viene pianificata, senza camera, e registra il motivo. La costruzione porta con sé la propria apertura sulla strada.

#### Collegamenti ferroviari

*villaggi e città*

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
    "villageRailLinkPlatformBlock": "minecraft:stone_bricks"
  }
}
```

| Impostazione                   | Tipo            | Predefinito | Cosa fa                                                                                                                                                                                                                                                           |
| ------------------------------ | --------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false      | `false`     | `true`: collega le città vicine le cui prime linee si fronteggiano attraverso una giunzione. Richiede `villageRailLines`, oppure `villageSubwayLines` in un pack senza linee in superficie. `false`: non viene fatto nessun collegamento attraverso una giunzione |
| `villageRailLinkLeast`         | intero, 0 o più | `128`       | Il collegamento più corto che viene posato, diramazione più tratta principale più diramazione, in blocchi                                                                                                                                                         |
| `villageRailLinkMost`          | intero, 0 o più | `1024`      | Il collegamento più lungo che viene posato, diramazione più tratta principale più diramazione, in blocchi                                                                                                                                                         |
| `villageRailLinkBridgeMost`    | intero, 0 o più | `96`        | Il ponte più lungo che un collegamento può richiedere. Un collegamento su acqua più larga o su un dislivello più profondo non viene posato                                                                                                                        |
| `villageRailLinkTunnelMost`    | intero, 0 o più | `192`       | Il tunnel più lungo che un collegamento può richiedere dove `villageRailTunnelBlock` scava tunnel. Un collegamento che dovrebbe scavare più a fondo non viene posato                                                                                              |
| `villageRailLinkStation`       | testo           | `both`      | La stazione su ogni diramazione appena prima della tratta principale: `both` posa una banchina su ciascun lato della linea, `one` una sola banchina a sinistra di un treno che arriva sulla tratta principale, `none` non ne costruisce                           |
| `villageRailLinkStationLength` | intero, 0 o più | `16`        | Quante file sono lunghe le banchine delle stazioni. `0` non costruisce stazioni                                                                                                                                                                                   |
| `villageRailLinkPlatformWidth` | intero, 0 o più | `3`         | Quanti blocchi è larga ogni banchina                                                                                                                                                                                                                              |
| `villageRailLinkPlatformBlock` | blocco          | vuoto       | Il blocco di cui sono fatte le banchine. Se vuoto, usa i mattoni di pietra                                                                                                                                                                                        |

**Cos'è un collegamento.** I collegamenti ferroviari uniscono le città vicine in un'unica rete. Le città sorgono una per cella della griglia delle città (`villageCitySpacing`), e un collegamento corre lungo la giunzione tra due celle: la prima linea di ogni città prosegue oltre la sua coda come diramazione, dritta fino alla giunzione, e incontra ad angolo retto una tratta principale posata lungo la giunzione. La tratta principale va da una diramazione all'altra e mai oltre. Richiede `villageRailLines`, oppure `villageSubwayLines` in un pack senza linee in superficie, ed è `false` per impostazione predefinita.

**Quali città si collegano.** Due città si collegano solo quando stanno in celle vicine, le loro prime linee corrono sull'asse che attraversa la giunzione tra loro, e l'intero collegamento, misurato da pozzo a pozzo lungo il binario, è compreso tra `villageRailLinkLeast` e `villageRailLinkMost` blocchi. Ogni parte della decisione si ricava dal seed e dai due siti delle città, quindi il risultato è lo stesso qualunque città o chunk venga creato per primo. Un collegamento che non si può costruire per intero non viene posato affatto, mai a metà: uno che richiederebbe un ponte o un tunnel più lungo di quanto consentano le impostazioni, uscirebbe dal bordo del mondo, urterebbe una villa nel bosco, metterebbe due città più vicine di quanto consenta `structureSeparation`, o porterebbe un'unione troppo vicina all'angolo delle celle. Una tratta principale viene posata solo verso una città che è stata effettivamente fondata: quando un limite come `structureMost` ferma la vicina, o questa diventa troppo piccola per restare, non viene costruita né nessuna delle due metà della tratta principale né la diramazione oltre la coda della città stessa. Le città fissate si collegano allo stesso modo, una per cella; una cella con due punti fissati non collega nessuna delle due. Le altre città stanno lontane dalla diramazione e dalla tratta principale di un collegamento man mano che crescono, come stanno lontane l'una dall'altra.

**Pendenza.** Le diramazioni e le tratte principali sono linee ferroviarie e vengono livellate, portate su ponti, in tunnel e incrociate esattamente come una linea della città, con `villageRailClimb` e le impostazioni di cavalletti e tunnel qui sopra. Dove una diramazione incontra la tratta principale entrambe sono in piano, e lo è anche la stazione accanto.

**L'incrocio.** Una diramazione si unisce solo al binario più vicino della tratta principale. Quel binario è interrotto dove lo incontra il centro della diramazione, il binario sinistro della diramazione curva a sinistra al suo interno e il suo binario destro curva a destra, mentre il binario lontano prosegue dritto. Con due binari, la tratta principale in alto e la diramazione che sale dal basso:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` è il sottofondo e `o` il binario. Dove due diramazioni arriverebbero a pochi blocchi l'una dall'altra, la prima linea della seconda città si sposta per allinearsi con la prima, e le due si incontrano invece in un incrocio a croce: ogni diramazione si unisce solo al proprio binario più vicino esattamente come sopra, entrambi i binari della tratta principale sono interrotti al centro della diramazione e nessuna rotaia ne attraversa un'altra:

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

**Metropolitane.** In un pack con sole linee della metropolitana, il collegamento porta la prima linea della metropolitana di una città. La linea esce dal terreno verso la tratta principale, con una rampa lunga `villageSubwayDepth` volte `villageSubwayClimb` file, e raggiunge in superficie la stazione e l'incrocio; una città di questo tipo si collega da un lato solo, quello con il collegamento più breve, e la tratta principale è una ferrovia di superficie costruita con le impostazioni `villageRail`. Dove una diramazione non ha spazio per quella rampa e la sua stazione, la tratta principale scende invece alla metropolitana: l'intero collegamento, diramazioni e tratta principale, resta sottoterra a `villageSubwayDepth`, è costruito con le impostazioni `villageSubway` e si incontra nello stesso incrocio senza stazione.

#### Decorazioni dei villaggi

*villaggi e città*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Impostazione          | Tipo              | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------- | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageDecor`        | elenco            | vuoto       | Decorazioni sparse lungo le vie della città, come coppie nome=peso che indicano worldgen di un pack, mypack:street_flowers=2. Il nome empty è la quota di punti lasciati nudi, e una voce non scritta come nome=peso viene omessa. Ogni villageDecorSpacing blocchi di margine su ciascun lato di una via, tre per impostazione predefinita, estrae dall'elenco, sul terreno che c'è lì per quanto in alto si trovi, ma non in un tunnel, sotto un lotto, su una piazza o entro due blocchi da una porta. Se vuoto, non sparge nulla |
| `villageDecorSpacing` | intero, da 1 a 16 | `3`         | Il passo tra i punti di decorazione lungo ciascun lato di una via, in blocchi. Limitato da 1 a 16. Un template più largo del passo può affollare il vicino                                                                                                                                                                                                                                                                                                                                                                           |

### Strutture

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMost": ["villages=100"],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": ["temples=false"],
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureAt": ["villages=1000,-500"],
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"],
    "terrainAdaptation": true,
    "villagePieces": ["mypack:smithy", "minecraft:village/plains/houses/plains_small_house_1"],
    "villagePiecesAreBlacklist": true,
    "villageBlocks": ["minecraft:cobblestone=mypack:ruby_brick", "minecraft:cobblestone=minecraft:mossy_cobblestone,20", "minecraft:oak_planks=minecraft:sandstone,100,under=minecraft:sand"]
  }
}
```

`control.structures` decide questo gruppo. Strutture vanilla disattivate, la loro spaziatura, separazione, distanza dallo spawn, biomi, spawn, punti fissati e adattamento del terreno.

| Impostazione                    | Tipo                                           | Predefinito                                                                         | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------- | ---------------------------------------------- | ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | elenco                                         | vuoto                                                                               | A che distanza vengono seminate le strutture vanilla, in chunk, come voci struttura=chunk: i nomi 1.12.2 temples, monuments, mansions, mineshafts, strongholds, netherbridges, endcities e villages, oppure qualsiasi id di insieme di strutture come pillager_outposts. Per mineshafts il numero indica un chunk ogni tanti; per strongholds è la distanza tra gli anelli. Le fortezze del Nether mantengono la propria griglia, che la spaziatura di netherbridges non raggiunge                                                                                                                                                                                                                                                                                                                                                                             |
| `structureSeparation`           | elenco                                         | vuoto                                                                               | La distanza minima tra due strutture dello stesso tipo, in chunk, come voci struttura=chunk; per strongholds è la dispersione degli anelli. Temples, mineshafts e netherbridges mantengono la propria separazione, che questa non raggiunge. Per monuments, una separazione grande quanto la spaziatura viene ridotta a uno in meno della spaziatura, e il log lo segnala                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `structureMost`                 | elenco                                         | vuoto                                                                               | Il massimo di villaggi che una dimensione può contenere, come villages=numero (ad esempio villages=100); le altre strutture non hanno limite: una volta fondati tanti villaggi, nessun chunk ne fonda un altro, tranne i chunk fissati con structureAt. 0 o una voce assente non imposta alcun tetto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureSpawners`             | elenco di `structure=entity`                   | vuoto                                                                               | Cosa genera il generatore di mostri dentro una struttura vanilla, separato da virgole per una scelta casuale per ogni generatore di mostri. I quattro che ne posano uno sono dungeons, mineshafts, nether fortresses e strongholds                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `structureMinDistanceFromSpawn` | elenco                                         | vuoto                                                                               | A che distanza dallo spawn del mondo inizia una struttura, in blocchi, come voci struttura=blocchi. Misurata dal punto di spawn del mondo; mentre un nuovo mondo ne sta ancora scegliendo uno, da worldSpawn del pack se impostato, altrimenti dall'origine del mondo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `structureBiomes`               | elenco                                         | vuoto                                                                               | Dove può generarsi una struttura, come voci struttura=bioma,bioma con id di bioma, i nomi che mostra il gioco come Foresta di betulle, nomi vanilla semplici come desert, o tipi di bioma come SANDY                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureBiomesAreBlacklist`   | elenco di `structure=true` o `structure=false` | vuoto                                                                               | Il verso dell'elenco dei biomi di ciascuna struttura                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureSpawns`               | elenco                                         | vuoto                                                                               | I mob che una struttura genera qualunque sia il bioma, come voci struttura=namespace:entità:peso:minimo:massimo, separate da virgole. L'elenco sostituisce per intero l'elenco di mob della struttura, di qualsiasi tipo sia ciascun mob; un elenco vuoto dopo il = non genera nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `structureAt`                   | elenco di `structure=x,z`                      | vuoto                                                                               | Fissa una struttura in un punto preciso. Vedi [Strutture in punti precisi](07-generating-the-world.md#strutture-in-punti-precisi)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `structureAdaptation`           | elenco                                         | le ville `beard_thin`; ogni altra struttura mantiene il proprio adattamento vanilla | Come il terreno si adatta a una struttura, come voci struttura=modalità con le modalità none, bury, beard_thin, beard_box ed encapsulate                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `terrainAdaptation`             | booleano                                       | `false`                                                                             | `true`: posa le vie cittadine proprie di RDPL, incassate nel terreno anziché su palafitte sopra ogni avvallamento, e con esse legge le opzioni villagePath e villageRail. Cambia il terreno, quindi un mondo creato con questa attiva differisce da uno creato senza. Le città vengono seminate come stabilisce villageCitySpacing, e con 0 non ce n'è nessuna. `false`: RDPL non posa le proprie vie cittadine                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePieces`                 | elenco                                         | vuoto                                                                               | I lotti del villaggio indicati qui, uno per riga, con l'id completo di un file villages come mypack:smithy, con il nome semplice, o con il nome della struttura che costruisce un lotto template. Finché villagePiecesAreBlacklist è `true`, una struttura indicata qui viene lasciata vuota ovunque il gioco la carichi, comprese le case del villaggio del gioco, come minecraft:village/plains/houses/plains_small_house_1                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePiecesAreBlacklist`     | booleano                                       | `true`                                                                              | `true`: i lotti in villagePieces sono bloccati. `false`: vengono costruiti solo quei lotti                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villageBlocks`                 | elenco                                         | vuoto                                                                               | I blocchi con cui sono costruiti i lotti del villaggio, come coppie originale=sostituto, minecraft:cobblestone=mypack:ruby_brick. Ciascun lato può portare uno stato tra parentesi quadre, che l'originale deve allora corrispondere esattamente. Una coppia può aggiungere una probabilità su 100, minecraft:cobblestone=minecraft:mossy_cobblestone,20, valutata dal seed del mondo dove il blocco viene posato, at=blocco per agire solo dove sta quel blocco, e under=blocco solo sopra di esso. Le coppie senza probabilità né condizione si applicano per prime, così una coppia condizionata può far invecchiare il loro risultato. Agisce sulle fattorie e sulle case del villaggio del gioco che una città costruisce; vie, pozzi, lampioni e le strutture dei tuoi lotti template non vengono mai toccati. Se vuoto, lascia ogni blocco com'è posato |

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
    "skyAnimals": true,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

`control.spawning` decide questo gruppo. I limiti di spawn dei mob, le frequenze di spawn ostile e il limite di luce.

| Impostazione                  | Tipo                     | Predefinito | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | numero, da 0.0 a 4.0     | `1.0`       | Moltiplicatore dello spawn ostile in superficie di giorno, dove `1.0` è vanilla, così lo spawn diurno in superficie si può disattivare senza toccare le grotte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `surfaceNightMonsterRate`     | numero, da 0.0 a 4.0     | `1.0`       | Lo stesso per la superficie di notte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `undergroundDayMonsterRate`   | numero, da 0.0 a 4.0     | `1.0`       | Lo stesso sottoterra di giorno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `undergroundNightMonsterRate` | numero, da 0.0 a 4.0     | `1.0`       | Lo stesso sottoterra di notte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `monsterCap`                  | intero, da -1 a 1000     | `-1`        | Quanti ostili possono essere caricati contemporaneamente. In vanilla è 70, e `-1` lo lascia com'è                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `creatureCap`                 | intero, da -1 a 1000     | `-1`        | Lo stesso per gli animali passivi. In vanilla è 10                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ambientCap`                  | intero, da -1 a 1000     | `-1`        | Lo stesso per i pipistrelli e simili. In vanilla è 15                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `waterCreatureCap`            | intero, da -1 a 1000     | `-1`        | Lo stesso per i calamari. In vanilla è 5                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `monsterSpawnLight`           | intero, da -1 a 15       | `-1`        | La luce di blocco più intensa in cui un mob ostile può ancora generarsi, in aggiunta ai controlli vanilla. -1 mantiene la sola regola vanilla. I generatori di mostri non sono interessati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `skyAnimals`                  | booleano                 | `true`      | `true`: i mob diversi dai mostri si generano naturalmente sulla terra del cielo sopra il terreno vanilla, le isole nel cielo soprattutto. `false`: tiene animali, pipistrelli e ogni altro mob che non sia un mostro sul terreno sottostante. I generatori di mostri non sono interessati                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `threatItems`                 | elenco                   | vuoto       | Oggetti che alzano il livello di minaccia di un giocatore, come voci oggetto=livello,quantità con un ,each o ,batch facoltativo in fondo, ad es. minecraft:diamond_sword=5,1 o minecraft:diamond=1,16,batch. Each, il valore predefinito, aggiunge il livello per ogni oggetto posseduto, contandone non più della quantità; batch aggiunge il livello una volta ogni quantità posseduta. Una quantità superiore alla dimensione della pila dell'oggetto viene ridotta a quella dimensione. Ogni entità caricata che porta oggetti è un portatore: l'inventario principale, l'armatura e la mano secondaria di un giocatore, una pila lasciata cadere, qualsiasi cosa con un inventario di oggetti come un mulo con baule o un vagonetto con baule, e gli oggetti in mano e l'armatura degli altri mob. Se vuoto, il livello di minaccia è disattivato. |
| `threatLevels`                | elenco                   | vuoto       | I punteggi che fanno entrare in ciascuna fascia, in ordine crescente, quindi `10, 25, 50` crea tre fasce. Se vuoto, il livello di minaccia è disattivato                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `threatMost`                  | intero, da -1 a 100000   | `-1`        | Limita il punteggio. `-1` lo lascia senza limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `threatSpawnRate`             | numero, da 0.0 a 8.0     | `1.0`       | Moltiplica lo spawn ostile entro 128 blocchi da un portatore nella fascia più alta, in aggiunta alle altre frequenze, con le fasce più basse che ricevono una quota proporzionale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `threatNotice`                | numero, da 0.0 a 64.0    | `0.0`       | Di quanti blocchi più lontano i mob ostili, compresi quelli vanilla, vedono un portatore nella fascia più alta, anche qui ripartiti sulle fasce più basse                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `threatSays`                  | elenco di `band=message` | vuoto       | Le righe mostrate in giallo quando cambia la fascia di un giocatore, dove la fascia `0` è la riga per il ritorno sotto la prima fascia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

### Roccia di fondo

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "flatBedrockDimensionsAreBlacklist": false,
    "bedrockLayers": 1,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomesAreBlacklist": true,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:cobblestone",
    "flatBedrockFillers": ["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"],
    "flatBedrockBiomeTypes": ["minecraft:is_ocean"],
    "flatBedrockRetrogen": true,
    "flatBedrockRetrogenKey": "0001"
  }
}
```

`control.bedrock` decide questo gruppo. Roccia di fondo piatta e i suoi elenchi di dimensioni e biomi.

| Impostazione                        | Tipo                        | Predefinito                                                                              | Cosa fa                                                                                                                                                                                                                                                                           |
| ----------------------------------- | --------------------------- | ---------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                    | `false`                                                                                  | `true`: sostituisce la roccia di fondo irregolare in fondo al mondo con strati piatti. Solo nei chunk nuovi, a meno che `flatBedrockRetrogen` sia `true`. `false`: la roccia di fondo resta irregolare                                                                            |
| `flatBedrockDimensions`             | elenco                      | `["minecraft:overworld"]`                                                                | Le dimensioni in cui appiattire, per id. Se vuoto, tutte. Una dimensione che un'altra mod definisce in un file di dimensione funziona anch'essa per id; una creata nel codice registra un avviso e viene lasciata stare                                                           |
| `flatBedrockDimensionsAreBlacklist` | booleano                    | `false`                                                                                  | `true`: l'appiattimento salta le dimensioni elencate. `false`: si applica solo a quelle                                                                                                                                                                                           |
| `bedrockLayers`                     | intero, da 1 a 5            | `1`                                                                                      | Quanti strati di roccia di fondo restano                                                                                                                                                                                                                                          |
| `flatBedrockBiomes`                 | elenco di nomi di bioma     | vuoto                                                                                    | I biomi in cui appiattire, per nome comune o di registro. Se vuoto, tutti i biomi                                                                                                                                                                                                 |
| `flatBedrockBiomesAreBlacklist`     | booleano                    | `false`                                                                                  | `true`: l'appiattimento salta i biomi elencati. `false`: si applica solo a quelli                                                                                                                                                                                                 |
| `flatBedrockRoof`                   | booleano                    | `false`                                                                                  | `true`: appiattisce anche il soffitto di roccia di fondo, dove una dimensione ne ha uno, come il tetto del Nether. `false`: il soffitto resta com'è                                                                                                                               |
| `flatBedrockFiller`                 | blocco                      | vuoto                                                                                    | Cosa sostituisce la roccia di fondo asportata. Se vuoto, sceglie per dimensione: pietra, netherrack, pietra dell'End                                                                                                                                                              |
| `flatBedrockFillers`                | elenco di `dimension=block` | `["minecraft:the_nether=minecraft:netherrack", "minecraft:the_end=minecraft:end_stone"]` | Un riempitivo per dimensione, che prevale su `flatBedrockFiller` per le dimensioni indicate                                                                                                                                                                                       |
| `flatBedrockBiomeTypes`             | elenco                      | vuoto                                                                                    | Tipi di bioma in cui appiattire la roccia di fondo, insieme a flatBedrockBiomes, per tag di bioma come minecraft:is_ocean o per nome di tipo 1.12.2 come OCEAN. flatBedrockBiomesAreBlacklist li riguarda anch'esso                                                               |
| `flatBedrockRetrogen`               | booleano                    | `false`                                                                                  | `true`: appiattisce la roccia di fondo anche nei chunk già esistenti. Ogni chunk viene trattato una sola volta e lo ricorda, e non si può annullare: lo schema originale non viene registrato da nessuna parte. `false`: i chunk già esistenti mantengono la loro roccia di fondo |
| `flatBedrockRetrogenKey`            | testo                       | `0000`                                                                                   | Cambialo per rendere di nuovo ogni chunk idoneo all'appiattimento della roccia di fondo                                                                                                                                                                                           |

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

`control.entities` decide questo gruppo. Il ritmo più lento delle entità lontane da ogni giocatore.

| Impostazione          | Tipo                 | Predefinito               | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------------- | -------------------- | ------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | booleano             | `true`                    | `true`: fa avanzare di tick meno spesso le entità lontane da ogni giocatore. Nulla resta mai senza tick, viene solo fatto avanzare più lentamente. `false`: ogni entità avanza di tick alla velocità piena                                                                                                                                                                                                 |
| `slowedKinds`         | elenco               | `["items", "experience"]` | Quali tipi ricevono meno tick: items, experience, projectiles, l'ultimo comprendente frecce, tridenti, palle di neve, uova, pozioni, ampolle di esperienza e perle di Ender lanciate, e lo sputo di lama. Tutto ciò che pensa da solo viene sempre rallentato, senza bisogno di nominarlo qui: sceglie cosa fare dopo meno spesso, e si muove comunque a ogni tick. Le macchine non vengono mai rallentate |
| `slowDistance`        | intero, da 64 a 4096 | `192`                     | A che distanza dal giocatore più vicino, in blocchi, un chunk viene rallentato. Il gioco smette di informare un giocatore della maggior parte delle entità oltre 64, quindi nulla al di sotto                                                                                                                                                                                                              |
| `slowRate`            | intero, da 1 a 20    | `4`                       | Un tick ogni tanti viene dato a un chunk rallentato. 1 è nessun rallentamento, 20 è una volta al secondo                                                                                                                                                                                                                                                                                                   |
| `neverSlowed`         | elenco               | vuoto                     | Entità lasciate stare per quanto siano lontane, come namespace:nome                                                                                                                                                                                                                                                                                                                                        |
| `slowRecheck`         | intero, da 1 a 100   | `20`                      | Ogni quanti tick viene ricalcolata la distanza dal giocatore più vicino. Ogni giocatore conta per sé, quindi chi è solo e lontano ha comunque il proprio spazio tranquillo intorno                                                                                                                                                                                                                         |

### Terra, attese e ciò che dice la mod

*cosa fa ogni gruppo*

`control.chunks` decide questo gruppo. Il raggio dei chunk dello spawn, la pregenerazione, il retrogen e il ripristino, le righe di benvenuto, la scheda dei messaggi e i toast del gioco.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": false,
    "adoptExistingChunks": false,
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": true,
    "hiddenToasts": ["periodic_notification"],
    "pregenOnNewWorld": 63,
    "pregenToBorder": false,
    "pregenAllDimensions": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenBackup": false,
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": false,
    "resetClearsExperience": false,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "rubyworld:rebuild_arena"
  }
}
```

`config/resourcedatapackloader-common.toml`

```toml
[worldgen]
retrogen = false
adoptExistingChunks = false

[chunks]
saysCard = true
saysIcon = "minecraft:compass"
saysColor = "1E2630"
saysImage = "rubyworld:textures/gui/card.png"
saysBackground = true
saysFont = "rubyworld:runes"
toasts = true
hiddenToasts = ["periodic_notification"]
pregenOnNewWorld = 63
pregenToBorder = false
pregenAllDimensions = false
pregenResume = true
pregenChunksInFlight = 32
pregenBackup = false
resetClearsEntities = true
resetClearsScores = true
resetClearsInventory = false
resetClearsExperience = false
spawnChunkRadius = 128
spawnChunkRadii = ["minecraft:overworld=64"]
welcomeSays = ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"]
pregenBorderLimit = 8192
pregenDimensions = ["minecraft:overworld", "minecraft:the_nether"]
pregenDimensionsWhenEntered = ["minecraft:the_end"]
pregenRunningSays = "Building your world, %d%% done"
pregenFinishedSays = "Your world is ready"
pregenStoppedSays = "World building stopped"
pregenSpectatingSays = "Spectating until the world is ready"
pregenLogo = "center"
pregenBackupSays = "Pack requested world backup"
resetSays = "Pack requested map reset"
resetSendsTo = "spawn"
resetRuns = "rubyworld:rebuild_arena"
```

| Impostazione                  | Tipo                   | Predefinito                              | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------------------- | ---------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`                    | booleano               | `false`                                  | `true`: aggiorna i chunk esistenti alle voci worldgen con \"retrogen\": true. `false`: i chunk già esistenti vengono lasciati stare. I chunk vengono comunque segnati mentre si generano, quindi attivarlo in seguito tocca solo i chunk più vecchi del pack                                                                                                                                                                                                                                                                                                                    |
| `adoptExistingChunks`         | booleano               | `false`                                  | `true`: tratta i chunk già esistenti come se li avesse generati questo pack, segnandoli invece di lasciarli al retrogen. Impostalo a `true` quando sostituisci una mod che ha già generato lo stesso minerale, così il retrogen non lo raddoppia. Le voci worldgen aggiunte in seguito fanno comunque retrogen al loro interno. `false`: i chunk già esistenti vengono lasciati al retrogen                                                                                                                                                                                     |
| `saysCard`                    | booleano               | `false`                                  | `true`: mostra le righe che dice questa mod, il benvenuto, la nota sulla creazione della terra che riceve un giocatore che entra a esecuzione avviata e la fine dell'esecuzione (l'avanzamento in corso resta sulla barra delle azioni), e le righe di minaccia, come una scheda nell'angolo in basso a destra anziché in chat. La scheda scorre dentro, resta otto secondi e svanisce, e compare anche sopra una schermata aperta. `false`: le righe vanno in chat                                                                                                             |
| `saysIcon`                    | testo                  | vuoto                                    | Un oggetto disegnato sulla scheda, ad es. minecraft:compass. Se vuoto, non ne disegna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `saysColor`                   | testo                  | vuoto                                    | Il colore di sfondo della scheda in esadecimale, ad es. 1E2630. Se vuoto, usa un grigio ardesia scuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `saysImage`                   | testo                  | vuoto                                    | Un PNG dalle risorse client del pack, steso sulla scheda come sfondo, ad es. rubyworld:textures/gui/card.png, disegnato sopra il colore. Se vuoto, non ne disegna                                                                                                                                                                                                                                                                                                                                                                                                               |
| `saysBackground`              | booleano               | `true`                                   | `true`: disegna il pannello, il bordo e la striscia di colore della scheda, e lo sfondo scuro dietro il benvenuto e le note di attesa. `false`: resta solo il testo, che mantiene la sua ombra, e saysImage se ne è impostata una                                                                                                                                                                                                                                                                                                                                               |
| `saysFont`                    | testo                  | vuoto                                    | Un font per il testo della scheda, indicato come namespace:nome, ad es. rubyworld:runes per assets/rubyworld/font/runes.json del pack. Se vuoto, usa il font di RDPL                                                                                                                                                                                                                                                                                                                                                                                                            |
| `toasts`                      | booleano               | `false`                                  | `true`: mostra i toast del gioco, i riquadri nell'angolo in alto a destra per progressi, ricette sbloccate, suggerimenti del tutorial e avvisi di sistema, compresi i toast delle altre mod. `false`: non ne mostra nessuno. Ha effetto al prossimo mondo o server a cui ti unisci. Un template del mondo può invece elencare i tipi da mostrare                                                                                                                                                                                                                                |
| `hiddenToasts`                | elenco                 | `["unsecure_server_warning"]`            | Toast che non compaiono mai, anche quando `toasts` mostra il loro tipo. Un toast di sistema si indica con il suo id in minuscolo e ogni altro toast con il suo nome di classe completo, anche quelli delle altre mod. L'elenco del server arriva a ogni giocatore quando entra, e `unsecure_server_warning` compare prima che arrivi, quindi per quello decide l'elenco di ciascun giocatore. Ha effetto al prossimo mondo o server a cui ti unisci. Un template del mondo imposta lo stesso elenco come `hiddenToasts`                                                         |
| `pregenOnNewWorld`            | intero, da 0 a 8192    | `0`                                      | Fin dove attorno allo spawn, in chunk, un mondo ha la sua terra creata prima che qualcuno ci giochi. Il gioco ne crea 12 chunk attorno allo spawn da solo, quindi 12 è il minimo e 0 indica quel minimo anziché niente: il terreno che il gioco avrebbe comunque creato viene adottato e illuminato in un unico passaggio ordinato anziché arrivare a rilento. Alzalo per arrivare più lontano di quanto faccia il gioco                                                                                                                                                        |
| `pregenToBorder`              | booleano               | `false`                                  | `true`: un nuovo mondo ha la sua terra creata fino al bordo del mondo anziché per un numero stabilito di chunk, centrata sul bordo anziché sullo spawn. Un mondo il cui bordo non è mai stato stretto non ha un bordo da raggiungere e viene saltato. `false`: la terra viene creata per un numero stabilito di chunk attorno allo spawn                                                                                                                                                                                                                                        |
| `pregenAllDimensions`         | booleano               | `false`                                  | `true`: crea la terra di ogni dimensione che il server contiene, comprese quelle delle mod, prima l'overworld e le altre in ordine di id, anziché solo quelle in pregenDimensions. Quelle indicate in pregenDimensionsWhenEntered restano comunque per il loro primo visitatore. `false`: si creano solo le dimensioni in pregenDimensions                                                                                                                                                                                                                                      |
| `pregenResume`                | booleano               | `false`                                  | `true`: un'esecuzione fermata o interrotta riprende da dove era arrivata alla prossima apertura del mondo, anziché ricominciare. `false`: ricomincia da capo                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `pregenChunksInFlight`        | intero, da 1 a 512     | `32`                                     | Quanti chunk chiede al gioco in una volta un'esecuzione di creazione della terra. Di più tiene più occupati i thread di generazione e rende il server meno reattivo per chi viene trattenuto a guardare                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenBackup`                | booleano               | `false`                                  | `true`: copia il mondo in un backup intatto quando la pregenerazione termina, mentre i giocatori sono ancora trattenuti. La copia è ciò che un ripristino rimetterebbe, e una copia i cui pack non corrispondono più viene buttata e rifatta. `false`: nessun backup viene copiato                                                                                                                                                                                                                                                                                              |
| `resetClearsEntities`         | booleano               | `true`                                   | `true`: rimuove ogni entità che non sia un giocatore quando la mappa viene ripristinata. `false`: le entità restano dove sono                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `resetClearsScores`           | booleano               | `true`                                   | `true`: riporta a zero ogni obiettivo che il pack tiene quando la mappa viene ripristinata, così una nuova partita parte da zero. Le squadre stesse restano. `false`: i punteggi restano come sono                                                                                                                                                                                                                                                                                                                                                                              |
| `resetClearsInventory`        | booleano               | `false`                                  | `true`: svuota l'inventario di ogni giocatore, armatura e mano secondaria comprese, quando la mappa viene ripristinata. `false`: gli inventari restano invariati                                                                                                                                                                                                                                                                                                                                                                                                                |
| `resetClearsExperience`       | booleano               | `false`                                  | `true`: riporta l'esperienza di ogni giocatore al livello zero quando la mappa viene ripristinata. `false`: l'esperienza resta invariata                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `spawnChunkRadius`            | intero, da 0 a 1024    | `128`                                    | A che distanza dal punto di spawn, in blocchi, i chunk restano caricati con o senza un giocatore, arrotondata a chunk interi come (blocchi + 8) / 16 per lato, quindi 128 tiene 8 chunk per lato. All'avvio di un mondo l'overworld prepara un quadrato più largo di 4 chunk per lato prima che il server sia pronto, 25 per 25 chunk con 128. 0 non ne prepara né tiene nessuno, quindi l'area di spawn si scarica come ogni altra. RDPL tiene i chunk con i propri ticket, quindi in 1.21.1 la regola di gioco spawnChunkRadius non fa nulla finché questa chiave è in vigore |
| `spawnChunkRadii`             | elenco                 | vuoto                                    | Un raggio per l'overworld scritto come dimensione=blocchi, come in minecraft:overworld=64, che prevale su spawnChunkRadius. Solo l'overworld ha chunk di spawn, quindi una voce per qualsiasi altra dimensione non cambia nulla                                                                                                                                                                                                                                                                                                                                                 |
| `welcomeSays`                 | elenco                 | `[WELCOME]`                              | Righe di benvenuto, mostrate in verde a ogni accesso e dopo la pregenerazione. Una voce semplice è la riga valida ovunque; una voce dimensione=messaggio la sostituisce per quella dimensione e accoglie anche ogni arrivo lì, ad es. minecraft:the_nether=Benvenuto nel Nether!. Un messaggio vuoto dopo il = silenzia quella dimensione; un elenco vuoto non mostra nulla. Lasciato a questo valore predefinito, parla la lingua di ciascun giocatore                                                                                                                         |
| `pregenBorderLimit`           | intero, da 1 a 1875000 | `8192`                                   | Il massimo a cui un bordo può arrivare, in chunk per lato, prima che la creazione della terra fino ad esso venga rifiutata. Serve a fermare un errore che andrebbe avanti per settimane, non ad essere alzato, e un pack non può impostarlo. Un quadrato di 8192 contiene 268 milioni di chunk **Solo configurazione.**                                                                                                                                                                                                                                                         |
| `pregenDimensions`            | elenco                 | `["minecraft:overworld"]`                | In quali dimensioni un nuovo mondo ha la sua terra creata, per id, nell'ordine indicato, una dopo l'altra                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenDimensionsWhenEntered` | elenco                 | vuoto                                    | Dimensioni la cui terra viene creata non in anticipo ma la prima volta che qualcuno ci mette piede, con la stessa portata, trattenendo tutti allo stesso modo finché non è finita. Una indicata qui e in pregenDimensions viene semplicemente creata in anticipo                                                                                                                                                                                                                                                                                                                |
| `pregenRunningSays`           | testo                  | `World pregeneration running, %d%% done` | Il messaggio di avanzamento che i giocatori vedono mentre il mondo si genera, dove %d è la percentuale e un secondo %s la dimensione. Se vuoto, non dice nulla. Lasciato a questo valore predefinito, parla la lingua di ciascun giocatore                                                                                                                                                                                                                                                                                                                                      |
| `pregenFinishedSays`          | testo                  | `World pregeneration finished`           | Il messaggio che i giocatori vedono quando la generazione finisce. Se vuoto, non dice nulla. Lasciato a questo valore predefinito, parla la lingua di ciascun giocatore                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pregenStoppedSays`           | testo                  | `World pregeneration stopped`            | Il messaggio che i giocatori vedono quando la generazione viene fermata in anticipo. Se vuoto, non dice nulla. Lasciato a questo valore predefinito, parla la lingua di ciascun giocatore                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenSpectatingSays`        | testo                  | `Spectating until the world is ready`    | Il messaggio a metà schermo che i giocatori vedono mentre sono trattenuti in spettatore durante la generazione del mondo. Se vuoto, non mostra nulla. Lasciato a questo valore predefinito, parla la lingua di ciascun giocatore                                                                                                                                                                                                                                                                                                                                                |
| `pregenLogo`                  | testo                  | `center`                                 | Dove sta il logo quando la pregenerazione termina: left, center o right, sopra il testo a metà schermo. È sempre mostrato; una parola sconosciuta viene letta come center                                                                                                                                                                                                                                                                                                                                                                                                       |
| `pregenBackupSays`            | testo                  | `Pack requested world backup`            | Il messaggio a metà schermo che i giocatori vedono mentre quel backup viene copiato. Se vuoto, non mostra nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `resetSays`                   | testo                  | `Pack requested map reset`               | La riga a metà schermo mostrata ai giocatori mentre /rdpl reset rimette a posto la mappa. Se vuoto, il ripristino è silenzioso                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `resetSendsTo`                | testo                  | `spawn`                                  | Dove vengono messi i giocatori da un ripristino: spawn, una posizione come x,y,z, o dimensione:x,y,z per mandarli in un altro mondo                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `resetRuns`                   | testo                  | vuoto                                    | Una funzione eseguita dopo che un ripristino ha svuotato la mappa, indicata come namespace:percorso. Se vuoto, non esegue nulla                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

### Mondo vuoto

*cosa fa ogni gruppo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidWorldDimensions": ["minecraft:overworld"],
    "voidWorldDimensionsAreBlacklist": false,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformHeight": 64,
    "voidPlatformSize": 5
  }
}
```

`control.voidWorld` decide questo gruppo. La generazione del mondo vuoto e la sua piattaforma.

| Impostazione                      | Tipo                    | Predefinito               | Cosa fa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------------------------- | ----------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booleano                | `false`                   | `true`: genera le dimensioni elencate come spazio vuoto con una piattaforma nel punto di spawn e nulla di vivo, tramite il preset generato per le tre dimensioni vanilla e tramite i file di dimensione di un pack; ogni altra dimensione elencata viene svuotata mentre la sua terra viene creata. La scelta viene conservata con il mondo quando viene creato, quindi attivarla o disattivarla in seguito lascia un mondo esistente com'era. `false`: le dimensioni elencate vengono generate normalmente |
| `voidWorldDimensions`             | elenco                  | `["minecraft:overworld"]` | Quali dimensioni diventano vuote, per id. Se vuoto, nessuna, oppure ogni dimensione quando voidWorldDimensionsAreBlacklist è `true`. Una dimensione che un'altra mod definisce in un file di dimensione funziona anch'essa per id, tramite un override generato di quel file; una creata nel codice registra un avviso e viene lasciata stare                                                                                                                                                               |
| `voidWorldDimensionsAreBlacklist` | booleano                | `false`                   | `true`: le dimensioni elencate sono quelle lasciate stare. `false`: solo le dimensioni elencate sono interessate                                                                                                                                                                                                                                                                                                                                                                                            |
| `voidPlatformBlock`               | blocco                  | `minecraft:stone`         | Di cosa è fatta la piattaforma                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `voidPlatformHeight`              | intero, da -2032 a 2031 | `64`                      | La y a cui sta la piattaforma del mondo vuoto                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `voidPlatformSize`                | intero, 1 o più         | `9`                       | Quanto è larga la piattaforma, arrotondata per difetto a un numero dispari così sta centrata sullo spawn                                                                                                                                                                                                                                                                                                                                                                                                    |
| `voidWorld`                       | testo                   | `default`                 | La generazione del mondo vuoto e la sua piattaforma [default\|global\|off]                                                                                                                                                                                                                                                                                                                                                                                                                                  |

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

| Impostazione  | Tipo     | Predefinito | Cosa fa                                                                                                                                                                                                                                                           |
| ------------- | -------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booleano | `true`      | `true`: l'intera faccenda avviene in assoluto: il drago, la sua barra, i cristalli, la fontana su cui si trova e la rinascita che un giocatore avvierebbe con i cristalli dell'End. `false`: non avviene nulla di tutto questo. Appartiene al gruppo `structures` |

`dragonFight` appartiene al gruppo `structures` e stabilisce se l'intera faccenda avviene in assoluto: il drago, la sua barra, i cristalli, la fontana su cui si trova e la rinascita che un giocatore avvierebbe con i cristalli dell'End. Un End svuotato lo esclude a meno che lo chieda un pack, e un End normale lo ha a meno che un pack dica il contrario, quindi vale la pena impostare `dragonFight` in entrambi i casi.

[Indice](../../HOWTO.md#italiano) · [← Precedente](08-game-modes.md) · [Successivo →](09-control-2.md)
